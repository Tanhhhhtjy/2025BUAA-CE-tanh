package frontend.parser.ast.decl;

import frontend.parser.Node;
import frontend.parser.SyntaxType;
import frontend.parser.Leaf;
import frontend.parser.ast.block.Block;
import frontend.lexer.TokenType;

/**
 * 主函数定义节点
 * 文法规则：MainFuncDef → 'int' 'main' '(' ')' Block
 * 错误类型：j (缺少右小括号)
 *
 * 前置条件：当前指针指向 'int'
 * 后置条件：返回时，指针已预先读取下一个Token
 */
public class MainFuncDef extends Node {
    public MainFuncDef() {
        super(SyntaxType.MAIN_FUNC_DEF);
    }

    @Override
    public void parse() {
        // 'int'
        addNode(new Leaf());

        // 'main'
        addNode(new Leaf());

        // '('
        addNode(new Leaf());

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