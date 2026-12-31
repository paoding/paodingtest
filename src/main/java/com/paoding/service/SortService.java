package com.paoding.service;

import com.paoding.RmbUpper;
import com.paoding.Sum;
import com.paoding.Subtract;
import com.paoding.Translator;
import org.springframework.stereotype.Service;

import java.util.Arrays;

/**
 * 数组排序、1 到 n 求和、人民币大写、相减与中英互译的逻辑计算层。
 */
@Service
public class SortService {

    public static final String ORDER_ASC = "asc";
    public static final String ORDER_DESC = "desc";

    public static final String TRANSLATION_AUTO = Translator.AUTO;
    public static final String TRANSLATION_ZH_EN = Translator.ZH_EN;
    public static final String TRANSLATION_EN_ZH = Translator.EN_ZH;

    /**
     * 对数组排序，不修改入参数组。
     *
     * @param numbers 待排序数组，不能为 null
     * @param order   排序方向：{@code asc} 升序 / {@code desc} 降序
     * @return 排序后的新数组
     * @throws IllegalArgumentException numbers 为 null 或 order 非法时抛出
     */
    public int[] sort(int[] numbers, String order) {
        if (numbers == null) {
            throw new IllegalArgumentException("numbers 不能为空");
        }
        if (!ORDER_ASC.equals(order) && !ORDER_DESC.equals(order)) {
            throw new IllegalArgumentException("order 只支持 asc / desc，当前传入 " + order);
        }

        int[] sorted = Arrays.copyOf(numbers, numbers.length);
        Arrays.sort(sorted);
        if (ORDER_DESC.equals(order)) {
            for (int i = 0, j = sorted.length - 1; i < j; i++, j--) {
                int tmp = sorted[i];
                sorted[i] = sorted[j];
                sorted[j] = tmp;
            }
        }
        return sorted;
    }

    /**
     * 计算 1 到 n 的和：1 + 2 + ... + n。
     *
     * @param n 上限，必须 &gt;= 0
     * @return 1 到 n 的和（long，避免 int 溢出）
     * @throws IllegalArgumentException n 为负数时抛出
     */
    public long sumToN(int n) {
        return Sum.byFormula(n);
    }

    /**
     * 人民币金额大写转换：把整数金额转成财务大写文字。
     *
     * <pre>
     *   10086 -> 壹万零捌拾陆元整
     *   0     -> 零元整
     * </pre>
     *
     * @param amount 金额（单位：元），必须 &gt;= 0
     * @return 人民币大写文字
     * @throws IllegalArgumentException amount 为负数时抛出
     */
    public String rmbUpper(int amount) {
        return RmbUpper.of(amount);
    }

    /**
     * 计算两个整数的差：a - b。
     *
     * @param a 被减数
     * @param b 减数
     * @return 差值（long，避免 int 相减溢出）
     */
    public long subtract(int a, int b) {
        return Subtract.subtract(a, b);
    }

    /**
     * 统计字符串中的字符数，Unicode 增补字符按一个字符计算。
     *
     * @param text 待统计文本，不能为空
     * @return 字符数
     * @throws IllegalArgumentException 文本为空时抛出
     */
    public int countCharacters(String text) {
        if (text == null || text.isEmpty()) {
            throw new IllegalArgumentException("text 不能为空");
        }
        return text.codePointCount(0, text.length());
    }

    /**
     * 中英文互译，自动根据是否包含汉字判断方向。
     *
     * @param text 待翻译文本，不能为空
     * @return 译文
     * @throws IllegalArgumentException 文本为空时抛出
     */
    public String translate(String text) {
        return Translator.translate(text);
    }

    /**
     * 按指定方向进行中英文翻译。
     *
     * @param text      待翻译文本，不能为空
     * @param direction {@code auto}、{@code zh-en} 或 {@code en-zh}
     * @return 译文
     * @throws IllegalArgumentException 文本为空或方向非法时抛出
     */
    public String translate(String text, String direction) {
        return Translator.translate(text, direction);
    }

    /**
     * 中文翻译为英文。
     *
     * @param text 中文文本，不能为空
     * @return 英文译文
     */
    public String translateZhToEn(String text) {
        return Translator.translateZhToEn(text);
    }

    /**
     * 英文翻译为中文。
     *
     * @param text 英文文本，不能为空
     * @return 中文译文
     */
    public String translateEnToZh(String text) {
        return Translator.translateEnToZh(text);
    }

    /**
     * 解析实际使用的翻译方向，并校验文本和方向。
     *
     * @param text      待翻译文本
     * @param direction {@code auto}、{@code zh-en} 或 {@code en-zh}
     * @return 实际方向：{@code zh-en} 或 {@code en-zh}
     */
    public String resolveTranslationDirection(String text, String direction) {
        return Translator.resolveDirection(text, direction);
    }
}
