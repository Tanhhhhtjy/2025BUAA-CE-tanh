package frontend.parser.ast.block;

import frontend.parser.Node;
import frontend.parser.SyntaxType;
import frontend.parser.ast.decl.Decl;
import frontend.parser.ast.stmt.Stmt;
import frontend.lexer.TokenType;

/**
 * 语句块项节点
 * 文法规则：BlockItem → Decl | Stmt
 * 注：BlockItem不输出（根据CLAUDE.md要求）
 *
 * 前置条件：当前指针指向BlockItem的第一个Token
 * 后置条件：返回时，指针已预先读取下一个Token
 */
public class BlockItem extends Node {
    public BlockItem() {
        // BlockItem不输出，传null作为SyntaxType
        super(null);
        this.printSelf = false;
    }

    @Override
    public void parse() {
        // 判断是Decl还是Stmt
        // Decl以 const | int | static 开头
        TokenType currentType = getCurrentTokenType();

        if (currentType == TokenType.CONSTTK ||
            currentType == TokenType.INTTK ||
            currentType == TokenType.STATICTK) {
            // Decl
            addNode(new Decl());
        } else {
            // Stmt
            addNode(new Stmt());
        }
    }
}