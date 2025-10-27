package frontend.parser.ast.decl;

import frontend.parser.Node;
import frontend.parser.Leaf;

/**
 * 基本类型节点
 * 文法规则：BType → 'int'
 * 注：BType不输出（根据CLAUDE.md要求）
 *
 * 前置条件：当前指针指向 'int'
 * 后置条件：返回时，指针已预先读取下一个Token
 */
public class BType extends Node {
    public BType() {
        // BType不输出，传null作为SyntaxType
        super(null);
        this.printSelf = false;
    }

    @Override
    public void parse() {
        // 'int'
        addNode(new Leaf());  // 自动后移
    }
}