package frontend.parser.ast.decl;

import frontend.parser.Node;
import frontend.parser.SyntaxType;
import frontend.parser.Leaf;
import frontend.lexer.TokenType;

/**
 * 函数形参节点
 * 文法规则：FuncFParam → BType Ident ['[' ']']
 * 错误类型：k (缺少右中括号)
 *
 * 前置条件：当前指针指向BType的第一个Token
 * 后置条件：返回时，指针已预先读取下一个Token
 */
public class FuncFParam extends Node {
    public FuncFParam() {
        super(SyntaxType.FUNC_F_PARAM);
    }

    @Override
    public void parse() {
        // BType
        addNode(new BType());

        // Ident
        addNode(new Leaf());

        // ['[' ']']
        if (getCurrentTokenType() == TokenType.LBRACK) {
            addNode(new Leaf());  // '['

            if (getCurrentTokenType() == TokenType.RBRACK) {
                addNode(new Leaf());  // ']'
            } else {
                addMissRBrackError();
            }
        }
    }
}