package utils;

/**
 * 编译器配置类
 * 用于控制编译器的各种输出开关
 *
 * 设计原则：
 * - 所有配置项都是public static final
 * - 集中管理所有开关，便于维护
 * - 可以轻松地打开/关闭各个输出
 */
public class Setting {
    /**
     * 是否输出词法分析结果到lexer.txt
     * true: 输出词法分析的Token列表
     * false: 跳过词法分析结果的输出
     */
    public static final boolean OUTPUT_LEXER = true;

    /**
     * 是否输出语法分析结果到parser.txt
     * true: 输出语法分析生成的AST
     * false: 跳过语法分析结果的输出
     */
    public static final boolean OUTPUT_PARSER = true;

    /**
     * 是否输出错误信息到error.txt
     * true: 输出所有编译错误
     * false: 即使有错误也不输出
     */
    public static final boolean OUTPUT_ERROR = true;

    /**
     * 是否输出调试信息到控制台
     * true: 输出编译过程的调试信息
     * false: 不输出调试信息
     */
    public static final boolean DEBUG = false;
}