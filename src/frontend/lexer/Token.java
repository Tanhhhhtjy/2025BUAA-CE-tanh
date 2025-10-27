package frontend.lexer;

/**
 * Token类
 * 代表词法分析器识别的单个单词/符号
 * 参考：D:\编译\课程组编译器示例\src\frontend\lexer\Token.java
 */
public class Token {
    private final TokenType tokenType;
    private final String stringValue;
    private final int lineNumber;

    /**
     * 构造函数
     * @param tokenType Token的类型
     * @param stringValue Token的字符串形式（原样保留）
     * @param lineNumber Token所在的行号
     */
    public Token(TokenType tokenType, String stringValue, int lineNumber) {
        this.tokenType = tokenType;
        this.stringValue = stringValue;
        this.lineNumber = lineNumber;
    }

    /**
     * 获取Token的类型
     * @return Token的类型
     */
    public TokenType getTokenType() {
        return this.tokenType;
    }

    /**
     * 获取Token的字符串内容（原样保留的形式）
     * @return Token的字符串形式
     */
    public String getStringValue() {
        return this.stringValue;
    }

    /**
     * 获取Token所在的行号
     * @return 行号
     */
    public int getLineNumber() {
        return this.lineNumber;
    }

    /**
     * 返回Token的字符串值
     * 注意：完整的输出格式（类型+值）应在IOHandler中组装
     */
    @Override
    public String toString() {
        return this.stringValue;
    }
}
