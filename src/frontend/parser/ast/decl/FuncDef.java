package frontend.parser.ast.decl;

import frontend.parser.Node;
import frontend.parser.SyntaxType;
import frontend.parser.Leaf;
import frontend.parser.ast.block.Block;
import frontend.lexer.TokenType;

/**
 * 函数定义节点
 * 文法规则：FuncDef → FuncType Ident '(' [FuncFParams] ')' Block
 * 错误类型：j (缺少右小括号)
 *
 * 前置条件：当前指针指向FuncType的第一个Token
 * 后置条件：返回时，指针已预先读取下一个Token
 */
public class FuncDef extends Node {
    public FuncDef() {
        super(SyntaxType.FUNC_DEF);
    }

    @Override
    public void parse() {
        // FuncType
        addNode(new FuncType());

        // Ident
        addNode(new Leaf());

        // '('
        addNode(new Leaf());

        // [FuncFParams]
        if (getCurrentTokenType() != TokenType.RPARENT) {
            addNode(new FuncFParams());
        }

        // ')'
        if (getCurrentTokenType() == TokenType.RPARENT) {
            addNode(new Leaf());
        } else {
            addMissRParentError();
        }

        // Block
        addNode(new Block());
    }
}