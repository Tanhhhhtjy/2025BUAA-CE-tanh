package frontend.parser;

/**
 * 语法类型枚举
 * 定义所有需要输出的非终结符类型
 * 注意：BlockItem, Decl, BType 不在此列表中（根据CLAUDE.md要求不需要输出）
 */
public enum SyntaxType {
    // 编译单元
    COMP_UNIT("<CompUnit>"),

    // 声明定义
    CONST_DECL("<ConstDecl>"),
    VAR_DECL("<VarDecl>"),
    CONST_DEF("<ConstDef>"),
    VAR_DEF("<VarDef>"),
    CONST_INIT_VAL("<ConstInitVal>"),
    INIT_VAL("<InitVal>"),
    FUNC_DEF("<FuncDef>"),
    MAIN_FUNC_DEF("<MainFuncDef>"),
    FUNC_TYPE("<FuncType>"),
    FUNC_F_PARAMS("<FuncFParams>"),
    FUNC_F_PARAM("<FuncFParam>"),
    FUNC_R_PARAMS("<FuncRParams>"),

    // 块和语句
    BLOCK("<Block>"),
    STMT("<Stmt>"),
    FOR_STMT("<ForStmt>"),

    // 表达式
    EXP("<Exp>"),
    COND("<Cond>"),
    LVAL("<LVal>"),
    PRIMARY_EXP("<PrimaryExp>"),
    UNARY_EXP("<UnaryExp>"),
    UNARY_OP("<UnaryOp>"),
    MUL_EXP("<MulExp>"),
    ADD_EXP("<AddExp>"),
    REL_EXP("<RelExp>"),
    EQ_EXP("<EqExp>"),
    LAND_EXP("<LAndExp>"),
    LOR_EXP("<LOrExp>"),
    CONST_EXP("<ConstExp>"),
    NUMBER("<Number>");

    private final String value;

    SyntaxType(String value) {
        this.value = value;
    }

    @Override
    public String toString() {
        return value;
    }
}
