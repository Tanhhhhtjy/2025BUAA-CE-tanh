package frontend.parser.ast.exp;

import frontend.parser.Node;
import frontend.parser.SyntaxType;
import frontend.parser.Leaf;
import frontend.lexer.TokenType;

/**
 * 基本表达式节点
 * 文法规则：PrimaryExp → '(' Exp ')' | LVal | Number
 * 错误类型：j (缺少右小括号)
 *
 * 前置条件：当前指针指向表达式的第一个Token
 * 后置条件：返回时，指针已预先读取下一个Token
 */
public class PrimaryExp extends Node {
    public PrimaryExp() {
        super(SyntaxType.PRIMARY_EXP);
    }

    @Override
    public void parse() {
        if (getCurrentTokenType() == TokenType.LPARENT) {
            // '(' Exp ')'
            addNode(new Leaf());  // '('，自动后移
            addNode(new Exp());   // Exp返回时指针已后移

            // 检查 ')'
            if (getCurrentTokenType() == TokenType.RPARENT) {
                addNode(new Leaf());  // ')'，自动后移
            } else {
                // 缺少右小括号，错误处理
                addMissRParentError();
            }
        } else if (getCurrentTokenType() == TokenType.IDENFR) {
            // LVal
            addNode(new LVal());
        } else {
            // Number
            addNode(new Number());
        }
    }
}
