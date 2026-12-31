package com.paoding;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * 内置词句库的中英文互译工具，离线可用。
 *
 * <p>优先匹配完整常用句，再进行词组长短匹配和后缀回退，以尽量保留原文中的
 * 数字、专有名词和标点。它不依赖外部翻译服务，也不会访问网络。</p>
 */
public final class Translator {

    public static final String AUTO = "auto";
    public static final String ZH_EN = "zh-en";
    public static final String EN_ZH = "en-zh";

    private static final Pattern TRAILING_PUNCTUATION = Pattern.compile("([.!?。！？]+)$");
    private static final Pattern WHITESPACE = Pattern.compile("\\s+");
    private static final Pattern ENGLISH_TOKEN = Pattern.compile(
            "[A-Za-z]+(?:['’][A-Za-z]+)?|\\d+(?:\\.\\d+)?|[^\\p{L}\\p{N}\\s]");

    /** 完整常用句，中文在前、英文在后。同一个中文可以有多个英文示例。 */
    private static final String[][] PHRASES = {
            {"你好，世界", "Hello, world"},
            {"你好世界", "Hello, world"},
            {"你好", "Hello"},
            {"你好", "Hi"},
            {"您好", "Hello"},
            {"早上好", "Good morning"},
            {"上午好", "Good morning"},
            {"下午好", "Good afternoon"},
            {"晚上好", "Good evening"},
            {"晚安", "Good night"},
            {"谢谢", "Thank you"},
            {"谢谢", "Thanks"},
            {"谢谢你", "Thank you"},
            {"非常感谢", "Thank you very much"},
            {"不客气", "You're welcome"},
            {"不用谢", "You're welcome"},
            {"再见", "Goodbye"},
            {"再见", "Bye"},
            {"回头见", "See you later"},
            {"明天见", "See you tomorrow"},
            {"欢迎回来", "Welcome back"},
            {"祝你好运", "Good luck"},
            {"干得好", "Well done"},
            {"没问题", "No problem"},
            {"当然", "Of course"},
            {"小心", "Be careful"},
            {"我同意", "I agree"},
            {"我不同意", "I disagree"},
            {"让我想想", "Let me think"},
            {"对不起", "I'm sorry"},
            {"抱歉", "I'm sorry"},
            {"没关系", "That's all right"},
            {"请问", "Excuse me"},
            {"打扰一下", "Excuse me"},
            {"你好吗", "How are you?"},
            {"我很好", "I'm fine"},
            {"我很好", "I am fine"},
            {"我很好，谢谢", "I'm fine, thank you"},
            {"我很好，你呢", "I'm fine, and you?"},
            {"你叫什么名字", "What is your name?"},
            {"你来自哪里", "Where are you from?"},
            {"我来自中国", "I am from China"},
            {"很高兴认识你", "Nice to meet you"},
            {"今天天气怎么样", "How is the weather today?"},
            {"明天天气怎么样", "How is the weather tomorrow?"},
            {"今天天气很好", "The weather is nice today"},
            {"今天天气不好", "The weather is bad today"},
            {"今天很冷", "It is cold today"},
            {"今天很热", "It is hot today"},
            {"今天下雨", "It is raining today"},
            {"请稍等", "Please wait a moment"},
            {"稍等一下", "Please wait a moment"},
            {"请说慢一点", "Please speak more slowly"},
            {"你能重复一遍吗", "Could you repeat that?"},
            {"现在几点", "What time is it?"},
            {"正在加载", "Loading"},
            {"加载完成", "Loading complete"},
            {"已完成", "Completed"},
            {"未找到", "Not found"},
            {"请求成功", "Request succeeded"},
            {"请求失败", "Request failed"},
            {"处理成功", "Successfully processed"},
            {"处理失败", "Processing failed"},
            {"翻译成功", "Translation succeeded"},
            {"翻译失败", "Translation failed"},
            {"翻译结果", "Translation result"},
            {"欢迎使用翻译服务", "Welcome to the translation service"},
            {"欢迎使用这个接口", "Welcome to this API"},
            {"欢迎使用", "Welcome"},
            {"我可以帮你", "I can help you"},
            {"我可以帮助你", "I can help you"},
            {"你能帮我吗", "Can you help me?"},
            {"你能帮助我吗", "Can you help me?"},
            {"有什么可以帮您", "How can I help you?"},
            {"我需要帮助", "I need help"},
            {"请告诉我", "Please tell me"},
            {"我不知道", "I don't know"},
            {"我明白了", "I understand"},
            {"我不明白", "I don't understand"},
            {"这是什么意思", "What does this mean?"},
            {"多少钱", "How much is it?"},
            {"我喜欢编程", "I like programming"},
            {"我喜欢学习英语", "I like learning English"},
            {"我正在学习中文", "I am learning Chinese"},
            {"我正在学习英语", "I am learning English"},
            {"我在学习编程", "I am learning programming"},
            {"我在使用这个接口", "I am using this API"},
            {"我会说英语", "I can speak English"},
            {"我会说中文", "I can speak Chinese"},
            {"你会说中文吗", "Do you speak Chinese?"},
            {"这是一个翻译功能", "This is a translation feature"},
            {"这是一个好主意", "This is a good idea"},
            {"中英文互相翻译", "Chinese-English translation"},
            {"这个接口返回翻译结果", "This API returns the translation result"},
            {"请打开这个文件", "Please open this file"},
            {"请关闭这个文件", "Please close this file"},
            {"中文翻译成英文", "Translate Chinese into English"},
            {"英文翻译成中文", "Translate English into Chinese"},
            {"中译英", "Chinese to English"},
            {"英译中", "English to Chinese"},
            {"请翻译这句话", "Please translate this sentence"},
            {"请翻译这段文字", "Please translate this text"},
            {"请把这句话翻译成英文", "Please translate this sentence into English"},
            {"请把这句话翻译成中文", "Please translate this sentence into Chinese"},
            {"我是一名程序员", "I am a programmer"},
            {"我是一名开发者", "I am a developer"},
            {"我是一名学生", "I am a student"},
            {"今天工作很忙", "I am busy at work today"},
            {"这是测试文本", "This is a test text"},
            {"测试成功", "Test succeeded"},
            {"测试失败", "Test failed"},
            {"生日快乐", "Happy birthday"},
            {"新年快乐", "Happy New Year"},
            {"祝你今天愉快", "Have a nice day"}
    };

    /** 常用词汇和短语，供完整句子未命中时做贪心匹配。空英文表示中文虚词不单独输出。 */
    private static final String[][] TERMS = {
            {"我们", "we"}, {"你们", "you"}, {"他们", "they"}, {"她们", "they"},
            {"它们", "they"}, {"我的", "my"}, {"你的", "your"}, {"您的", "your"},
            {"他的", "his"}, {"她的", "her"}, {"我们的", "our"}, {"你们的", "your"},
            {"他们的", "their"}, {"我", "I"}, {"你", "you"}, {"您", "you"},
            {"他", "he"}, {"她", "she"}, {"它", "it"},

            {"什么时候", "when"}, {"为什么", "why"}, {"怎么", "how"}, {"什么", "what"},
            {"哪里", "where"}, {"哪儿", "where"}, {"哪个", "which"}, {"谁", "who"},
            {"多少", "how many"},

            {"没有", "do not have"}, {"不是", "is not"}, {"喜欢", "like"}, {"爱", "love"},
            {"想要", "want"}, {"希望", "hope"}, {"需要", "need"}, {"可以", "can"},
            {"能够", "can"}, {"能", "can"}, {"会", "can"}, {"是", "is"}, {"有", "have"},
            {"学习", "learn"}, {"学", "learn"}, {"说", "speak"}, {"讲", "speak"},
            {"听", "listen"}, {"读", "read"}, {"写", "write"}, {"看", "see"},
            {"做", "do"}, {"去", "go"}, {"来", "come"}, {"使用", "use"}, {"用", "use"},
            {"打开", "open"}, {"关闭", "close"}, {"返回", "return"}, {"帮助", "help"},
            {"帮", "help"}, {"翻译", "translate"}, {"认识", "know"}, {"明白", "understand"},
            {"知道", "know"}, {"告诉", "tell"}, {"找到", "find"}, {"开始", "start"},
            {"完成", "complete"}, {"处理", "process"}, {"加载", "load"}, {"欢迎", "welcome"},
            {"支持", "support"}, {"提供", "provide"}, {"调用", "call"}, {"测试", "test"},
            {"运行", "run"}, {"启动", "start"}, {"请求", "request"}, {"工作", "work"},
            {"生活", "live"}, {"吃", "eat"}, {"喝", "drink"}, {"买", "buy"}, {"卖", "sell"},

            {"人工智能", "artificial intelligence"}, {"机器学习", "machine learning"},
            {"互联网", "internet"}, {"中文", "Chinese"}, {"英文", "English"},
            {"英语", "English"}, {"语言", "language"}, {"翻译", "translation"},
            {"服务", "service"}, {"接口", "API"}, {"功能", "feature"},
            {"开发者", "developer"}, {"程序员", "programmer"}, {"编程", "programming"},
            {"代码", "code"}, {"软件", "software"}, {"系统", "system"}, {"用户", "user"},
            {"文件", "file"}, {"项目", "project"}, {"结果", "result"}, {"数据", "data"},
            {"信息", "information"}, {"问题", "question"}, {"答案", "answer"},
            {"世界", "world"}, {"中国", "China"}, {"美国", "America"}, {"今天", "today"},
            {"明天", "tomorrow"}, {"昨天", "yesterday"}, {"现在", "now"}, {"时间", "time"},
            {"天气", "weather"}, {"朋友", "friend"}, {"老师", "teacher"},
            {"学生", "student"}, {"公司", "company"}, {"家", "home"}, {"名字", "name"},
            {"猫", "cat"}, {"狗", "dog"}, {"书", "book"}, {"咖啡", "coffee"},
            {"茶", "tea"}, {"水", "water"}, {"苹果", "apple"}, {"手机", "phone"},
            {"电脑", "computer"}, {"网络", "network"}, {"应用", "application"},

            {"非常", "very"}, {"很", "very"}, {"不好", "bad"}, {"很好", "very good"},
            {"漂亮", "beautiful"}, {"高兴", "happy"}, {"开心", "happy"}, {"容易", "easy"},
            {"困难", "difficult"}, {"重要", "important"}, {"有趣", "interesting"},
            {"好", "good"}, {"大", "big"}, {"小", "small"}, {"新", "new"}, {"旧", "old"},
            {"快", "fast"}, {"慢", "slow"}, {"热", "hot"}, {"冷", "cold"}, {"忙", "busy"},
            {"再次", "again"}, {"已经", "already"}, {"一起", "together"}, {"这里", "here"},
            {"那里", "there"}, {"也", "also"}, {"都", "all"}, {"不", "not"},

            {"星期一", "Monday"}, {"星期二", "Tuesday"}, {"星期三", "Wednesday"},
            {"星期四", "Thursday"}, {"星期五", "Friday"}, {"星期六", "Saturday"},
            {"星期日", "Sunday"}, {"星期天", "Sunday"},

            {"和", "and"}, {"与", "and"}, {"或者", "or"}, {"但是", "but"},
            {"因为", "because"}, {"所以", "so"}, {"如果", "if"}, {"然后", "then"},
            {"这些", "these"}, {"那些", "those"}, {"这个", "this"}, {"那个", "that"},
            {"一个", "a"}, {"请", "please"},

            {"零", "zero"}, {"一", "one"}, {"二", "two"}, {"两", "two"},
            {"三", "three"}, {"四", "four"}, {"五", "five"}, {"六", "six"},
            {"七", "seven"}, {"八", "eight"}, {"九", "nine"}, {"十", "ten"},
            {"百", "hundred"}, {"千", "thousand"}, {"万", "ten thousand"},

            {"吗", ""}, {"呢", ""}, {"的", ""}, {"了", ""}
    };

    private static final Map<String, String> ZH_PHRASES;
    private static final Map<String, String> EN_PHRASES;
    private static final Map<String, String> ZH_TERMS;
    private static final Map<String, String> EN_TERMS;
    private static final int MAX_ZH_TERM_LENGTH;
    private static final int MAX_EN_TERM_WORDS;

    static {
        Map<String, String> zhPhrases = new LinkedHashMap<>();
        Map<String, String> enPhrases = new LinkedHashMap<>();
        for (String[] pair : PHRASES) {
            zhPhrases.putIfAbsent(normalizeChineseKey(pair[0]), pair[1]);
            enPhrases.putIfAbsent(normalizeEnglishKey(stripTerminalPunctuation(pair[1])), pair[0]);
        }
        ZH_PHRASES = Collections.unmodifiableMap(zhPhrases);
        EN_PHRASES = Collections.unmodifiableMap(enPhrases);

        Map<String, String> zhTerms = new LinkedHashMap<>();
        Map<String, String> enTerms = new LinkedHashMap<>();
        for (String[] pair : TERMS) {
            zhTerms.putIfAbsent(pair[0], pair[1]);
            String english = pair[1].trim().toLowerCase(Locale.ROOT);
            if (!english.isEmpty()) {
                enTerms.putIfAbsent(english, pair[0]);
            }
        }
        ZH_TERMS = Collections.unmodifiableMap(zhTerms);
        EN_TERMS = Collections.unmodifiableMap(enTerms);

        int maxChineseLength = 1;
        for (String key : zhTerms.keySet()) {
            maxChineseLength = Math.max(maxChineseLength, key.length());
        }
        MAX_ZH_TERM_LENGTH = maxChineseLength;

        int maxEnglishWords = 1;
        for (String key : enTerms.keySet()) {
            maxEnglishWords = Math.max(maxEnglishWords, key.split(" ").length);
        }
        MAX_EN_TERM_WORDS = maxEnglishWords;
    }

    private Translator() {
    }

    /**
     * 根据输入文本自动判断方向并翻译：包含汉字按中译英，否则按英译中。
     *
     * @param text 待翻译文本
     * @return 译文
     */
    public static String translate(String text) {
        return translate(text, AUTO);
    }

    /**
     * 按指定方向翻译。
     *
     * @param text      待翻译文本
     * @param direction {@code auto}、{@code zh-en} 或 {@code en-zh}
     * @return 译文
     */
    public static String translate(String text, String direction) {
        String resolvedDirection = resolveDirection(text, direction);
        return ZH_EN.equals(resolvedDirection) ? translateZhToEn(text) : translateEnToZh(text);
    }

    /**
     * 中文翻译为英文。
     *
     * @param text 中文文本
     * @return 英文译文
     */
    public static String translateZhToEn(String text) {
        String value = requireText(text).trim();
        TerminalPart parts = splitTerminalPunctuation(value);
        String phrase = ZH_PHRASES.get(normalizeChineseKey(parts.core));
        if (phrase != null) {
            return appendTerminalPunctuation(phrase, parts.terminal, true);
        }
        return capitalizeEnglishSentences(translateChineseLexically(value));
    }

    /**
     * 英文翻译为中文。
     *
     * @param text 英文文本
     * @return 中文译文
     */
    public static String translateEnToZh(String text) {
        String value = requireText(text).trim();
        TerminalPart parts = splitTerminalPunctuation(value);
        String phrase = EN_PHRASES.get(normalizeEnglishKey(parts.core));
        if (phrase != null) {
            return appendTerminalPunctuation(phrase, parts.terminal, false);
        }
        return translateEnglishLexically(value);
    }

    /**
     * 解析并校验翻译方向，同时校验文本非空。
     */
    public static String resolveDirection(String text, String direction) {
        String value = requireText(text).trim();
        String normalized = direction == null ? AUTO : direction.trim().toLowerCase(Locale.ROOT);
        if (normalized.isEmpty() || AUTO.equals(normalized)) {
            return containsHan(value) ? ZH_EN : EN_ZH;
        }
        if (ZH_EN.equals(normalized) || EN_ZH.equals(normalized)) {
            return normalized;
        }
        throw new IllegalArgumentException("direction 只支持 auto / zh-en / en-zh，当前传入 " + direction);
    }

    public static boolean containsHan(String text) {
        for (int i = 0; i < text.length(); ) {
            int codePoint = text.codePointAt(i);
            if (Character.UnicodeScript.of(codePoint) == Character.UnicodeScript.HAN) {
                return true;
            }
            i += Character.charCount(codePoint);
        }
        return false;
    }

    private static String translateChineseLexically(String text) {
        StringBuilder result = new StringBuilder();
        int index = 0;
        while (index < text.length()) {
            int termLength = findChineseTermLength(text, index);
            if (termLength > 0) {
                String english = ZH_TERMS.get(text.substring(index, index + termLength));
                appendEnglishToken(result, english);
                index += termLength;
                continue;
            }

            char current = text.charAt(index);
            if (Character.isWhitespace(current)) {
                index++;
                continue;
            }
            String punctuation = chinesePunctuationToEnglish(current);
            if (punctuation != null) {
                appendEnglishToken(result, punctuation);
                index++;
                continue;
            }
            if (isAsciiTokenCharacter(current)) {
                int end = index + 1;
                while (end < text.length() && isAsciiTokenCharacter(text.charAt(end))) {
                    end++;
                }
                appendEnglishToken(result, text.substring(index, end));
                index = end;
                continue;
            }
            appendEnglishToken(result, String.valueOf(current));
            index++;
        }
        return result.toString().trim();
    }

    private static int findChineseTermLength(String text, int start) {
        int maxLength = Math.min(MAX_ZH_TERM_LENGTH, text.length() - start);
        for (int length = maxLength; length >= 1; length--) {
            if (ZH_TERMS.containsKey(text.substring(start, start + length))) {
                return length;
            }
        }
        return 0;
    }

    private static String translateEnglishLexically(String text) {
        List<String> tokens = tokenizeEnglish(text);
        StringBuilder result = new StringBuilder();
        int index = 0;
        while (index < tokens.size()) {
            String punctuation = englishPunctuationToChinese(tokens.get(index));
            if (punctuation != null) {
                appendChineseToken(result, punctuation);
                index++;
                continue;
            }

            TermMatch match = findEnglishTerm(tokens, index);
            if (match != null) {
                appendChineseToken(result, match.translation);
                index += match.tokenCount;
                continue;
            }

            String token = tokens.get(index);
            String singularTranslation = isEnglishWord(token)
                    ? EN_TERMS.get(singularizeEnglish(token.toLowerCase(Locale.ROOT)))
                    : null;
            appendChineseToken(result, singularTranslation != null ? singularTranslation : token);
            index++;
        }
        return result.toString().trim();
    }

    private static List<String> tokenizeEnglish(String text) {
        List<String> tokens = new ArrayList<>();
        Matcher matcher = ENGLISH_TOKEN.matcher(text);
        while (matcher.find()) {
            tokens.add(matcher.group());
        }
        return tokens;
    }

    private static TermMatch findEnglishTerm(List<String> tokens, int start) {
        int maxWords = Math.min(MAX_EN_TERM_WORDS, tokens.size() - start);
        for (int wordCount = maxWords; wordCount >= 1; wordCount--) {
            StringBuilder key = new StringBuilder();
            boolean allWords = true;
            for (int offset = 0; offset < wordCount; offset++) {
                String token = tokens.get(start + offset);
                if (!isEnglishWord(token)) {
                    allWords = false;
                    break;
                }
                if (offset > 0) {
                    key.append(' ');
                }
                key.append(token.toLowerCase(Locale.ROOT));
            }
            if (allWords) {
                String translation = EN_TERMS.get(key.toString());
                if (translation != null) {
                    return new TermMatch(wordCount, translation);
                }
            }
        }
        return null;
    }

    private static String singularizeEnglish(String word) {
        if (word.endsWith("ies") && word.length() > 3) {
            return word.substring(0, word.length() - 3) + "y";
        }
        if (word.endsWith("es") && word.length() > 2) {
            String withoutEs = word.substring(0, word.length() - 2);
            if (EN_TERMS.containsKey(withoutEs)) {
                return withoutEs;
            }
        }
        if (word.endsWith("s") && word.length() > 1) {
            return word.substring(0, word.length() - 1);
        }
        return word;
    }

    private static boolean isEnglishWord(String token) {
        if (token.isEmpty()) {
            return false;
        }
        for (int i = 0; i < token.length(); i++) {
            char c = token.charAt(i);
            if (!Character.isLetter(c) && c != '\'' && c != '’') {
                return false;
            }
        }
        return true;
    }

    private static String chinesePunctuationToEnglish(char value) {
        switch (value) {
            case '，':
            case ',':
            case '、':
                return ",";
            case '。':
            case '.':
                return ".";
            case '！':
            case '!':
                return "!";
            case '？':
            case '?':
                return "?";
            case '；':
            case ';':
                return ";";
            case '：':
            case ':':
                return ":";
            case '（':
            case '(':
                return "(";
            case '）':
            case ')':
                return ")";
            default:
                return null;
        }
    }

    private static String englishPunctuationToChinese(String token) {
        if (token.length() != 1) {
            return null;
        }
        switch (token.charAt(0)) {
            case ',':
            case '，':
                return "，";
            case '.':
            case '。':
                return "。";
            case '!':
            case '！':
                return "！";
            case '?':
            case '？':
                return "？";
            case ';':
            case '；':
                return "；";
            case ':':
            case '：':
                return "：";
            case '(':
            case '（':
                return "（";
            case ')':
            case '）':
                return "）";
            default:
                return null;
        }
    }

    private static void appendEnglishToken(StringBuilder result, String token) {
        if (token == null || token.isEmpty()) {
            return;
        }
        if (result.length() > 0) {
            char previous = result.charAt(result.length() - 1);
            char next = token.charAt(0);
            if (shouldInsertEnglishSpace(previous, next)) {
                result.append(' ');
            }
        }
        result.append(token);
    }

    private static boolean shouldInsertEnglishSpace(char previous, char next) {
        if (Character.isWhitespace(previous) || Character.isWhitespace(next)) {
            return false;
        }
        if ("([{'\"".indexOf(previous) >= 0 || ")]},.!?;:'\"".indexOf(next) >= 0) {
            return false;
        }
        if (",.!?;:".indexOf(previous) >= 0) {
            return true;
        }
        return isAsciiLetterOrDigit(previous) && isAsciiLetterOrDigit(next);
    }

    private static void appendChineseToken(StringBuilder result, String token) {
        if (token == null || token.isEmpty()) {
            return;
        }
        if (result.length() > 0) {
            char previous = result.charAt(result.length() - 1);
            char next = token.charAt(0);
            if (isAsciiLetterOrDigit(previous) && isAsciiLetterOrDigit(next)) {
                result.append(' ');
            }
        }
        result.append(token);
    }

    private static String capitalizeEnglishSentences(String value) {
        StringBuilder result = new StringBuilder(value);
        boolean capitalizeNext = true;
        for (int i = 0; i < result.length(); i++) {
            char current = result.charAt(i);
            if (capitalizeNext && current >= 'a' && current <= 'z') {
                result.setCharAt(i, Character.toUpperCase(current));
                capitalizeNext = false;
            } else if (Character.isLetter(current)) {
                capitalizeNext = false;
            }
            if (current == '.' || current == '!' || current == '?') {
                capitalizeNext = true;
            }
        }
        return result.toString();
    }

    private static boolean isAsciiTokenCharacter(char value) {
        return isAsciiLetterOrDigit(value) || value == '_' || value == '-' || value == '+' || value == '/'
                || value == '@' || value == '#' || value == '"';
    }

    private static boolean isAsciiLetterOrDigit(char value) {
        return (value >= 'a' && value <= 'z') || (value >= 'A' && value <= 'Z')
                || (value >= '0' && value <= '9');
    }

    private static String appendTerminalPunctuation(String translation, String terminal, boolean englishTarget) {
        String value = translation.trim();
        if (terminal.isEmpty() || endsWithTerminalPunctuation(value)) {
            return value;
        }
        char punctuation = terminal.charAt(terminal.length() - 1);
        if (isQuestionPunctuation(punctuation)) {
            return value + (englishTarget ? "?" : "？");
        }
        if (punctuation == '!' || punctuation == '！') {
            return value + (englishTarget ? "!" : "！");
        }
        if (punctuation == '.' || punctuation == '。') {
            return value + (englishTarget ? "." : "。");
        }
        return value;
    }

    private static boolean isQuestionPunctuation(char punctuation) {
        return punctuation == '?' || punctuation == '？';
    }

    private static boolean endsWithTerminalPunctuation(String value) {
        if (value.isEmpty()) {
            return false;
        }
        char last = value.charAt(value.length() - 1);
        return last == '.' || last == '!' || last == '?' || last == '。' || last == '！' || last == '？';
    }

    private static TerminalPart splitTerminalPunctuation(String value) {
        Matcher matcher = TRAILING_PUNCTUATION.matcher(value);
        if (!matcher.find()) {
            return new TerminalPart(value, "");
        }
        return new TerminalPart(value.substring(0, matcher.start()).trim(), matcher.group(1));
    }

    private static String stripTerminalPunctuation(String value) {
        return splitTerminalPunctuation(value.trim()).core;
    }

    private static String normalizeChineseKey(String value) {
        return WHITESPACE.matcher(value.trim()).replaceAll("")
                .replace('，', ',')
                .replace('。', '.')
                .replace('？', '?')
                .replace('！', '!')
                .replace('：', ':')
                .replace('；', ';');
    }

    private static String normalizeEnglishKey(String value) {
        return WHITESPACE.matcher(value.replace('’', '\'').trim()).replaceAll(" ")
                .replaceAll("\\s*,\\s*", ", ")
                .toLowerCase(Locale.ROOT);
    }

    private static String requireText(String text) {
        if (text == null || text.trim().isEmpty()) {
            throw new IllegalArgumentException("text 不能为空");
        }
        return text;
    }

    private static final class TerminalPart {
        private final String core;
        private final String terminal;

        private TerminalPart(String core, String terminal) {
            this.core = core;
            this.terminal = terminal;
        }
    }

    private static final class TermMatch {
        private final int tokenCount;
        private final String translation;

        private TermMatch(int tokenCount, String translation) {
            this.tokenCount = tokenCount;
            this.translation = translation;
        }
    }
}
