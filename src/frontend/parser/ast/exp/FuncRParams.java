package frontend.parser.ast.exp;

import frontend.parser.Node;
import frontend.parser.SyntaxType;
import frontend.parser.Leaf;
import frontend.lexer.TokenType;

/**
 * 函数实参表节点
 * 文法规则：FuncRParams → Exp { ',' Exp }
 *
 * 前置条件：当前指针指向表达式的第一个Token（或结束标记）
 * 后置条件：返回时，指针已预先读取下一个Token
 */
public class FuncRParams extends Node {
    public FuncRParams() {
        super(SyntaxType.FUNC_R_PARAMS);
    }

    @Override
    public void parse() {
        // Exp
        addNode(new Exp());

        // { ',' Exp }
        while (getCurrentTokenType() == TokenType.COMMA) {
            addNode(new Leaf());  // ','，自动后移
            addNode(new Exp());
        }
    }
}