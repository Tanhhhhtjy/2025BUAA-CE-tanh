package frontend.lexer;

import java.util.ArrayList;
import java.util.Stack;

/**
 * Token流管理类
 * 管理Token序列的读取和回溯
 */
public class TokenStream {
    private final ArrayList<Token> tokenList;
    private int readPoint;
    private final Stack<Integer> backPointStack;

    /**
     * 构造函数
     * @param tokenList 完整的Token列表
     */
    public TokenStream(ArrayList<Token> tokenList) {
        this.tokenList = tokenList;
        this.readPoint = 0;
        this.backPointStack = new Stack<>();
    }

    /**
     * 移动指针到下一个Token
     */
    public void read() {
        if (this.readPoint < this.tokenList.size()) {
            this.readPoint++;
        }
    }

    /**
     * 查看指定偏移位置的Token
     * @param peekStep 偏移量（0表示当前，1表示下一个）
     * @return 指定位置的Token，超出范围返回EOF Token
     */
    public Token peek(int peekStep) {
        if (this.readPoint + peekStep >= this.tokenList.size()) {
            return new Token(TokenType.EOF, "EOF", -1);
        }
        return this.tokenList.get(this.readPoint + peekStep);
    }

    /**
     * 查看当前Token
     */
    public Token peek() {
        return peek(0);
    }

    /**
     * 设置回溯点
     */
    public void setBackPoint() {
        this.backPointStack.push(this.readPoint);
    }

    /**
     * 回到上一个回溯点
     */
    public void goToBackPoint() {
        if (!this.backPointStack.isEmpty()) {
            this.readPoint = this.backPointStack.pop();
        }
    }

    /**
     * 获取当前读取位置
     */
    public int getCurrentIndex() {
        return readPoint;
    }

    /**
     * 获取所有Token列表
     */
    public ArrayList<Token> getAllTokens() {
        return new ArrayList<>(tokenList);
    }

    /**
     * 获取Token总数
     */
    public int size() {
        return tokenList.size();
    }

    /**
     * 检查是否到达末尾
     */
    public boolean isEOF() {
        return readPoint >= tokenList.size();
    }

    /**
     * 重置读取位置
     */
    public void reset() {
        readPoint = 0;
        backPointStack.clear();
    }
}
