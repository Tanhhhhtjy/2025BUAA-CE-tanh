package frontend.parser.ast.exp;

import frontend.parser.Node;
import frontend.parser.SyntaxType;
import frontend.parser.Leaf;
import frontend.lexer.TokenType;

/**
 * 加减表达式节点
 * 文法规则：AddExp → MulExp | AddExp ('+' | '−') MulExp
 * 注：左递归转换为循环实现
 *
 * 前置条件：当前指针指向表达式的第一个Token
 * 后置条件：返回时，指针已预先读取下一个Token
 */
public class AddExp extends Node {
    public AddExp() {
        super(SyntaxType.ADD_EXP);
    }

    @Override
    public void parse() {
        // 首先解析 MulExp
        addNode(new MulExp());

        // 循环解析 ('+' | '−') MulExp
        while (getCurrentTokenType() == TokenType.PLUS ||
               getCurrentTokenType() == TokenType.MINU) {
            addNode(new Leaf());  // 运算符，自动后移
            addNode(new MulExp());
        }
    }
}