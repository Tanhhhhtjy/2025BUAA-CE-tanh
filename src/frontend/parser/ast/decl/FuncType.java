package frontend.parser.ast.decl;

import frontend.parser.Node;
import frontend.parser.SyntaxType;
import frontend.parser.Leaf;

/**
 * 函数类型节点
 * 文法规则：FuncType → 'void' | 'int'
 *
 * 前置条件：当前指针指向 'void' 或 'int'
 * 后置条件：返回时，指针已预先读取下一个Token
 */
public class FuncType extends Node {
    public FuncType() {
        super(SyntaxType.FUNC_TYPE);
    }

    @Override
    public void parse() {
        // 'void' 或 'int'
        addNode(new Leaf());  // 自动后移
    }
}