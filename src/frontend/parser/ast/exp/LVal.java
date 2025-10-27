package frontend.parser.ast.exp;

import frontend.parser.Node;
import frontend.parser.SyntaxType;
import frontend.parser.Leaf;
import frontend.lexer.TokenType;

/**
 * 左值表达式节点
 * 文法规则：LVal → Ident ['[' Exp ']']
 * 错误类型：k (缺少右中括号)
 *
 * 前置条件：当前指针指向Ident
 * 后置条件：返回时，指针已预先读取下一个Token
 */
public class LVal extends Node {
    public LVal() {
        super(SyntaxType.LVAL);
    }

    @Override
    public void parse() {
        // Ident
        addNode(new Leaf());  // 标识符，自动后移

        // ['[' Exp ']']
        if (getCurrentTokenType() == TokenType.LBRACK) {
            addNode(new Leaf());  // '['，自动后移
            addNode(new Exp());   // Exp返回时指针已后移

            // 检查 ']'
            if (getCurrentTokenType() == TokenType.RBRACK) {
                addNode(new Leaf());  // ']'，自动后移
            } else {
                // 缺少右中括号
                addMissRBrackError();
            }
        }
    }
}
