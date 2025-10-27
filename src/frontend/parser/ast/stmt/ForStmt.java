package frontend.parser.ast.stmt;

import frontend.parser.Node;
import frontend.parser.SyntaxType;
import frontend.parser.Leaf;
import frontend.lexer.TokenType;
import frontend.parser.ast.exp.Exp;
import frontend.parser.ast.exp.LVal;

/**
 * for循环初始化/迭代语句节点
 * 文法规则：ForStmt → LVal '=' Exp { ',' LVal '=' Exp }
 *
 * 前置条件：当前指针指向LVal
 * 后置条件：返回时，指针已预先读取下一个Token
 */
public class ForStmt extends Node {
    public ForStmt() {
        super(SyntaxType.FOR_STMT);
    }

    @Override
    public void parse() {
        // LVal '=' Exp
        addNode(new LVal());
        addNode(new Leaf());  // '=' 自动后移
        addNode(new Exp());

        // { ',' LVal '=' Exp }
        while (getCurrentTokenType() == TokenType.COMMA) {
            addNode(new Leaf());  // ',' 自动后移
            addNode(new LVal());
            addNode(new Leaf());  // '=' 自动后移
            addNode(new Exp());
        }
    }
}