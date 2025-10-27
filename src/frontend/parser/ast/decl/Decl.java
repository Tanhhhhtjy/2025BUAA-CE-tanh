package frontend.parser.ast.decl;

import frontend.parser.Node;
import frontend.lexer.TokenType;

/**
 * 声明节点
 * 文法规则：Decl → ConstDecl | VarDecl
 * 注：Decl不输出（根据CLAUDE.md要求）
 *
 * 前置条件：当前指针指向声明的第一个Token
 * 后置条件：返回时，指针已预先读取下一个Token
 */
public class Decl extends Node {
    public Decl() {
        // Decl不输出，传null作为SyntaxType
        super(null);
        this.printSelf = false;
    }

    @Override
    public void parse() {
        // 判断是ConstDecl还是VarDecl
        if (getCurrentTokenType() == TokenType.CONSTTK) {
            // ConstDecl
            addNode(new ConstDecl());
        } else {
            // VarDecl
            addNode(new VarDecl());
        }
    }
}