package frontend.parser.ast.decl;

import frontend.parser.Node;
import frontend.parser.SyntaxType;
import frontend.parser.Leaf;
import frontend.parser.ast.exp.ConstExp;
import frontend.lexer.TokenType;

/**
 * 变量定义节点
 * 文法规则：VarDef → Ident [ '[' ConstExp ']' ] | Ident [ '[' ConstExp ']' ] '=' InitVal
 * 错误类型：k (缺少右中括号)
 *
 * 前置条件：当前指针指向Ident
 * 后置条件：返回时，指针已预先读取下一个Token
 */
public class VarDef extends Node {
    public VarDef() {
        super(SyntaxType.VAR_DEF);
    }

    @Override
    public void parse() {
        // Ident
        addNode(new Leaf());

        // [ '[' ConstExp ']' ]
        if (getCurrentTokenType() == TokenType.LBRACK) {
            addNode(new Leaf());  // '['

            addNode(new ConstExp());

            if (getCurrentTokenType() == TokenType.RBRACK) {
                addNode(new Leaf());  // ']'
            } else {
                addMissRBrackError();
            }
        }

        // [ '=' InitVal ]
        if (getCurrentTokenType() == TokenType.ASSIGN) {
            addNode(new Leaf());  // '='
            addNode(new InitVal());
        }
    }
}