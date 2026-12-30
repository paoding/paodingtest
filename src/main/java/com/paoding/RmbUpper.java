package com.paoding;

/**
 * 人民币金额的中文大写（财务大写）转换，只处理整数元，结果以“元整”结尾。
 *
 * <pre>
 *   10086      -> 壹万零捌拾陆元整
 *   100000100  -> 壹亿零壹佰元整
 *   0          -> 零元整
 * </pre>
 *
 * 规则遵循财务大写惯例：数字用 零壹贰叁肆伍陆柒捌玖，位权用 拾佰仟万亿；
 * 连续的 0 只读一个“零”，每级（万、亿）末尾的 0 不读，整万整亿也补“元整”。
 */
public final class RmbUpper {

    /** 财务大写数字。 */
    private static final char[] DIGITS = {'零', '壹', '贰', '叁', '肆', '伍', '陆', '柒', '捌', '玖'};

    /** 四位一组的级权：个、万、亿、万亿（int 最大 21 亿多，万亿位实际用不到，留作对齐）。 */
    private static final String[] GROUP_UNITS = {"", "万", "亿", "万亿"};

    private RmbUpper() {
    }

    /**
     * 把整数金额转成人民币大写文字。
     *
     * @param amount 金额（单位：元），必须 &gt;= 0
     * @return 大写文字，如 {@code 壹万零捌拾陆元整}
     * @throws IllegalArgumentException amount 为负数时抛出
     */
    public static String of(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("金额必须 >= 0，当前传入 " + amount);
        }
        if (amount == 0) {
            return "零元整";
        }

        // 按 4 位一组从低位切开：groups[0] 是个级，groups[1] 是万级，groups[2] 是亿级
        int[] groups = new int[GROUP_UNITS.length];
        int groupCount = 0;
        int rest = amount;
        while (rest > 0 && groupCount < groups.length) {
            groups[groupCount++] = rest % 10000;
            rest /= 10000;
        }

        StringBuilder sb = new StringBuilder();
        boolean pendingZero = false;
        for (int i = groupCount - 1; i >= 0; i--) {
            int group = groups[i];
            if (group == 0) {
                // 整级为 0：本级不读，但要记住给后面的低位补一个“零”
                pendingZero = sb.length() > 0;
                continue;
            }
            // 本级不足四位（如 万级为 0860）时，高位缺 0，需补“零”
            if (sb.length() > 0 && (pendingZero || group < 1000)) {
                sb.append(DIGITS[0]);
            }
            sb.append(groupOf(group)).append(GROUP_UNITS[i]);
            pendingZero = false;
        }
        return sb.append("元整").toString();
    }

    /**
     * 转换 1 ~ 9999 之间的一组四位数字，如 3647 -> 叁仟陆佰肆拾柒。
     */
    private static String groupOf(int value) {
        StringBuilder sb = new StringBuilder();
        boolean pendingZero = false;
        for (int divisor = 1000; divisor > 0; divisor /= 10) {
            int digit = value / divisor % 10;
            if (digit == 0) {
                if (sb.length() > 0) {
                    pendingZero = true;
                }
                continue;
            }
            if (pendingZero) {
                sb.append(DIGITS[0]);
                pendingZero = false;
            }
            sb.append(DIGITS[digit]);
            if (divisor == 1000) {
                sb.append('仟');
            } else if (divisor == 100) {
                sb.append('佰');
            } else if (divisor == 10) {
                sb.append('拾');
            }
        }
        return sb.toString();
    }
}
