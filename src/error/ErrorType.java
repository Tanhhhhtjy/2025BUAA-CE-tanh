package error;

/**
 * 错误类型枚举
 * 定义所有可能的错误类型及其对应的错误码
 */
public enum ErrorType {
    // 词法错误
    ILLEGAL_SYMBOL("a"),      // 非法符号 ('&' 或 '|')

    // 语法错误
    MISS_SEMICN("i"),   // 缺少分号
    MISS_RPARENT("j"),      // 缺少右小括号 ')'
    MISS_RBRACK("k");      // 缺少右中括号 ']'

    private final String code;

    ErrorType(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }
}