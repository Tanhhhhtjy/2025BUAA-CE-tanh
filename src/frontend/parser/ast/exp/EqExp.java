package frontend.parser.ast.exp;

import frontend.parser.Node;
import frontend.parser.SyntaxType;
import frontend.parser.Leaf;
import frontend.lexer.TokenType;

/**
 * 相等性表达式节点
 * 文法规则：EqExp → RelExp | EqExp ('==' | '!=') RelExp
 * 注：左递归转换为循环实现
 *
 * 前置条件：当前指针指向表达式的第一个Token
 * 后置条件：返回时，指针已预先读取下一个Token
 */
public class EqExp extends Node {
    public EqExp() {
        super(SyntaxType.EQ_EXP);
    }

    @Override
    public void parse() {
        // 首先解析 RelExp
        addNode(new RelExp());

        // 循环解析 ('==' | '!=') RelExp
        while (getCurrentTokenType() == TokenType.EQL ||
               getCurrentTokenType() == TokenType.NEQ) {
            addNode(new Leaf());  // 相等性运算符，自动后移
            addNode(new RelExp());
        }
    }
}