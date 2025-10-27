package frontend.parser;

import error.Error;
import error.ErrorRecorder;
import error.ErrorType;
import frontend.lexer.Token;
import frontend.lexer.TokenStream;
import frontend.lexer.TokenType;

import java.util.ArrayList;

/**
 * 抽象语法树基类
 * 所有非终结符和终结符都以树结构表示，继承自此类
 *
 * 设计思想：
 * - 每个语法成分（非终结符）对应一个Node子类
 * - components列表存储所有子节点，形成树结构
 * - parse()方法用递归下降法解析该语法成分
 * - 使用静态tokenStream便于所有节点访问当前Token流
 * - printSelf标志控制是否输出该节点的语法类型标签
 */
public abstract class Node {
    protected final SyntaxType syntaxType;
    protected final ArrayList<Node> components;
    protected boolean printSelf;

    private static TokenStream tokenStream;

    /**
     * 构造函数
     * @param syntaxType 该节点的语法类型
     */
    public Node(SyntaxType syntaxType) {
        this.syntaxType = syntaxType;
        this.components = new ArrayList<>();
        this.printSelf = true;
    }

    /**
     * 设置全局TokenStream
     * 所有Node子类共享同一个TokenStream以便词法分析和语法分析的衔接
     * @param tokenStream Token流管理器
     */
    public static void setTokenStream(TokenStream tokenStream) {
        Node.tokenStream = tokenStream;
    }

    /**
     * 添加子节点并立即解析
     * @param node 要添加的子节点
     */
    protected void addNode(Node node) {
        node.parse();
        this.components.add(node);
    }

    /**
     * 核心解析方法，由各个子类实现
     * 该方法应根据文法规则递归解析该语法成分
     */
    public abstract void parse();

    /**
     * 树遍历方法
     * 递归访问所有子节点
     */
    public void visit() {
        this.components.forEach(Node::visit);
    }

    /**
     * 获取当前Token
     * @return 当前Token（不移动读指针）
     */
    protected Token getCurrentToken() {
        return tokenStream.peek(0);
    }

    /**
     * 获取当前Token的类型
     * @return 当前Token的类型
     */
    protected TokenType getCurrentTokenType() {
        return tokenStream.peek(0).getTokenType();
    }

    /**
     * 获取上一个Token的行号
     * 用于错误处理：缺少分号等错误的行号应为前一个非终结符最后一个Token的行号
     * @return 上一个Token的行号
     */
    protected int getBeforeLineNumber() {
        return peek(-1).getLineNumber();
    }

    /**
     * 获取当前Token的行号
     * @return 当前Token的行号
     */
    protected int getCurrentLineNumber() {
        return getCurrentToken().getLineNumber();
    }

    /**
     * 读取当前Token，指针后移
     */
    protected void read() {
        tokenStream.read();
    }

    /**
     * 查看指定偏移位置的Token
     * @param peekStep 偏移量（0表示当前，-1表示上一个，1表示下一个）
     * @return 指定位置的Token
     */
    protected Token peek(int peekStep) {
        return tokenStream.peek(peekStep);
    }

    /**
     * 设置回溯点
     * 用于试探性解析
     */
    protected void setBackPoint() {
        tokenStream.setBackPoint();
    }

    /**
     * 回到上一个回溯点
     * 用于试探性解析失败时的恢复
     */
    protected void goToBackPoint() {
        tokenStream.goToBackPoint();
    }

    /**
     * 处理缺少分号的错误
     * 错误行号为分号前一个非终结符的行号
     */
    protected void addMissSemicnError() {
        int line = getBeforeLineNumber();
        ErrorRecorder.addError(new Error(line, ErrorType.MISS_SEMICN));
    }

    /**
     * 处理缺少右小括号的错误
     * 错误行号为右小括号前一个非终结符的行号
     */
    protected void addMissRParentError() {
        int line = getBeforeLineNumber();
        ErrorRecorder.addError(new Error(line, ErrorType.MISS_RPARENT));
    }

    /**
     * 处理缺少右中括号的错误
     * 错误行号为右中括号前一个非终结符的行号
     */
    protected void addMissRBrackError() {
        int line = getBeforeLineNumber();
        ErrorRecorder.addError(new Error(line, ErrorType.MISS_RBRACK));
    }

    /**
     * 生成格式化输出
     * 按递归序输出所有子节点，然后输出该节点的语法类型标签
     * @return 格式化后的字符串
     */
    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        for (Node node : this.components) {
            stringBuilder.append(node);
            stringBuilder.append("\n");
        }

        if (printSelf) {
            stringBuilder.append(this.syntaxType);
        } else {
            // 如果不输出自己，则移除末尾的换行符
            if (!stringBuilder.isEmpty() &&
                stringBuilder.charAt(stringBuilder.length() - 1) == '\n') {
                stringBuilder.setLength(stringBuilder.length() - 1);
            }
        }

        return stringBuilder.toString();
    }

    /**
     * 获取简化的字符串表示
     * 用于某些需要纯文本内容的场景
     * @return 简化的字符串
     */
    public String getSimpleName() {
        StringBuilder stringBuilder = new StringBuilder();
        for (Node node : this.components) {
            stringBuilder.append(node.getSimpleName());
        }

        return stringBuilder.toString();
    }
}