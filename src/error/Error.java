package error;

/**
 * 单个错误信息类
 * 存储错误的行号和错误类型
 */
public class Error {
    private final int lineNum;
    private final ErrorType errorType;

    /**
     * 构造函数
     * @param lineNum 错误所在的行号
     * @param errorType 错误类型
     */
    public Error(int lineNum, ErrorType errorType) {
        this.lineNum = lineNum;
        this.errorType = errorType;
    }

    /**
     * 获取错误的行号
     * @return 行号
     */
    public int getLineNum() {
        return lineNum;
    }

    /**
     * 获取错误类型
     * @return 错误类型
     */
    public ErrorType getErrorType() {
        return errorType;
    }

    /**
     * 获取错误代码
     * @return 错误代码字符串
     */
    public String getErrorCode() {
        return errorType.getCode();
    }

    @Override
    public String toString() {
        return lineNum + " " + errorType.getCode();
    }
}