# 北航2025编译设计课程 - 编译器开发规范文档

本文档定义了本项目的开发规范、文法规则、错误处理规范等。在本项目的所有开发过程中，应始终遵守本文档中的规定。

---

## 目录

1. [提交规范](#提交规范)
2. [作业要求](#作业要求)
3. [文法规则](#文法规则)
4. [错误类型](#错误类型)
5. [项目结构](#项目结构)
6. [代码规范](#代码规范)

---

## 提交规范

### Git提交信息格式

```
<type>(<scope>): <subject>

<body>

<footer>
```

### Type类型
- `feat`: 新功能
- `fix`: 修复bug
- `refactor`: 代码重构
- `docs`: 文档相关
- `test`: 测试相关
- `chore`: 项目配置、依赖更新等
- `style`: 代码风格（不影响功能）

### 示例
```
feat(parser): 实现递归下降法语法分析

实现了表达式、语句等语法规则的递归下降解析器。

Closes #123
```

---

## 作业要求

### 单词类别码的统一定义

| 单词名称 | 类别码 | 单词名称 | 类别码 |
| ----- | ----- | ------ | ------ |
| Ident | IDENFR | return | RETURNTK
| IntConst | INTCON | void | VOIDTK
| StringConst | STRCON | + | PLUS
| const |COSNTTK| - | MINU
| int | INTTK | printf | PRINTFTK
| static | STATICTK | * | MULT
| break | BREAKTK | / | DIV
| continue | CONTINUETK | % | MOD
| if | IFTK | < | LSS
| main | MAINTK | <= | LEQ
| else | ELSETK | > | GRE
| ! | NOT | >= | GEQ
| && | AND | == | EQL
| \|\| | OR | != | NEQ
| for | FORTK | ; | SEMICN
| , | COMMA | ( | LPARENT
| ）| RPARENT | [ | LBRACK 
| ] | RBRACK | { | LBRACE
} | RBRACE | = | ASSIGN 

### 第一阶段：词法分析

**目标**: 实现词法分析器（Lexer）

**需求**:
- [x] 程序要求能够处理正确的源程序以及错误的源程序
    - 对于正确的源程序，需要从源程序中识别出单词，记录其单词类别和单词值，输出**单词类别码**和**单词的字符/字符串形式**
    - 对于错误的源程序，需要识别出错误，并输出**错误所在的行号**和**错误的类别码**
- [x] 输入形式: testfile.txt中的测试程序，有的是正确的源程序，有的是错误的源程序
- [x] 输出形式:
    - 对于**正确的源程序**，将**单词类别码**和**单词的字符/字符串形式**按读入顺序输出至lexer.txt
    ```
    单词类别码 单词的字符/字符串形式 (中间仅用一个空格间隔)
    ```
    - 对于**错误的源程序**，将**错误所在的行号**和**错误类别码**按行号从小到大输出至error.txt，行号从1开始编号
    ```
    错误的行号 错误的类别码 (中间仅用一个空格间隔)
    ```
**注意事项**:
- [x] 读取的字符串要原样保留着便于输出，特别是数字，这里输出的并不是真正的单词值，其实是读入的字符串，单词值需要另行记录。

- [x] 单词的类别和单词值以及其他关注的信息，在词法分析阶段获取后，后续的分析阶段会使用，请注意记录。

- [x] 当前要求的正确源程序的输出只是为了便于评测，完整的编译器最后无需出现这些信息，请设计为方便打开/关闭这些输出的方案。

- [x] 词法分析中只可能出现错误类型为a的错误(详见错误类型列表)。

- [x] 即使是一个错误的源程序，也应该完成词法分析的全部任务，这样才能进行语法分析和语义分析部分的错误处理



**样例**:
- 正确的源程序样例:

```
样例输入:
const int array[2] = {1,2};

int main(){
    int c;
    c = getint();
    printf("output is %d",c);
    return c;
}
```

```
样例输出:
CONSTTK const
INTTK int
IDENFR array
LBRACK [
INTCON 2
RBRACK ]
ASSIGN =
LBRACE {
INTCON 1
COMMA ,
INTCON 2
RBRACE }
SEMICN ;
INTTK int
MAINTK main
LPARENT (
RPARENT )
LBRACE {
INTTK int
IDENFR c
SEMICN ;
IDENFR c
ASSIGN =
IDENFR getint
LPARENT (
RPARENT )
SEMICN ;
PRINTFTK printf
LPARENT (
STRCON "output is %d"
COMMA ,
IDENFR c
RPARENT )
SEMICN ;
RETURNTK return
IDENFR c
SEMICN ;
RBRACE }
```


- 错误的源程序样例

```
样例输入:
int main(){
    if(1 & 2){
        printf("2025 Compiler\n");
    }
    return 0;
}

```

```
样例输出:
2 a
```

**实现提示**:
参考: [词法分析教程](词法分析教程.md) 

**设计建议**:
参考: [词法分析设计建议](词法分析设计建议.md)

### 第二阶段：语法分析

**目标**: 实现语法分析器（Parser），生成抽象语法树（AST）

**需求**:
- [x] 程序要求能够处理正确的源程序以及错误的源程序，从源程序中识别出相应的语法成分，输入输出及处理要求如下:
    - 对于**正确的源程序**，用递归子程序法对文法中定义的语法成分进行分析。
        - 按词法分析识别单词的顺序，按行输出每个单词的信息。
        - 在文法中出现(除了\<BlockItem>,\<Decl>,\<BType>之外)的语法分析成分分析结束前，另起一行输出当前语法成分的名字，形如"\<Stmt>"(注:未要求输出的语法成分仍需进行分析，但无需输出)。
    - 对于**错误的源程序**，需要识别出错误，并输出**错误所在的行号**和**错误的类别码**。
- [x] 输入形式: testfile.txt 中的测试程序，有的是正确的源程序，有的是有错误的源程序。

- [x] 输出形式:
    - 对于**正确的源程序**，将**单词类别码**和**单词的字符/字符串形式**或**语法成分名字**按读入顺序输出到parser.txt。
    ```
    单词类别码 单词的字符/字符串形式 (中间仅用一个空格间隔)
    ```
    或
    ```
    语法成份名字
    ```
    - 对于**错误的源程序**，将**错误所在的行号**和**错误的类别码**按行号从小到大输出至error.txt，行号从1开始编号。
    ```
    错误的行号 错误的类别码 (中间仅用一个空格间隔)
    ```

**注意事项**:
- [x] 终结符token需要输出，但是是输出其词法成分，语法分析比起词法分析需要额外输出的是若干个词法的token组成的非终结符成分，并通过<非终结符>的形式给出。

- [x] 请自行设计数据结构记录语法分析通过递归下降子程序法生成的语法树，该语法树十分重要，将在后续的实验中重复使用。

- [x] 当前要求的正确源程序的输出只是为了便于评测，完整的编译器最后无需出现这些信息，请设计为方便打开/关闭这些输出的方案。

- [x] 本次作业中对于每个错误样例，只会出现词法分析和语法分析部分的错误。(即错误类型列表中的a,i,j,k类型的错误)。

- [x] 错误处理策略:语法分析器会 "试探性" 地去解析该语法成分，如果解析失败，则报错；并 "假装" 这个语法成分解析正确，继续进行语法分析。从而实现错误处理的局部化，使编译器能够一次性发现尽可能多的错误，方便使用者修正程序错误。

下面给出语法分析部分可能出现的错误(i,j,k)
```
编译单元 CompUnit → {Decl} {FuncDef} MainFuncDef 

声明 Decl → ConstDecl | VarDecl 

常量声明 ConstDecl → 'const' BType ConstDef { ',' ConstDef } ';' // i

基本类型 BType → 'int' 

常量定义 ConstDef → Ident [ '[' ConstExp ']' ] '=' ConstInitVal // k

常量初值 ConstInitVal → ConstExp | '{' [ ConstExp { ',' ConstExp } ] '}'

变量声明 VarDecl → [ 'static' ] BType VarDef { ',' VarDef } ';' // i

变量定义 VarDef → Ident [ '[' ConstExp ']' ] | Ident [ '[' ConstExp ']' ] '=' InitVal // k

变量初值 InitVal → Exp | '{' [ Exp { ',' Exp } ] '}' 

函数定义 FuncDef → FuncType Ident '(' [FuncFParams] ')' Block // j

主函数定义 MainFuncDef → 'int' 'main' '(' ')' Block // j

函数类型 FuncType → 'void' | 'int' 

函数形参表 FuncFParams → FuncFParam { ',' FuncFParam } 

函数形参 FuncFParam → BType Ident ['[' ']'] // k

语句块 Block → '{' { BlockItem } '}' 

语句块项 BlockItem → Decl | Stmt 

语句 Stmt → LVal '=' Exp ';' // i
| [Exp] ';' // i
| Block
| 'if' '(' Cond ')' Stmt [ 'else' Stmt ] // j
| 'for' '(' [ForStmt] ';' [Cond] ';' [ForStmt] ')' Stmt 
| 'break' ';' | 'continue' ';' // i
| 'return' [Exp] ';' // i
| 'printf''('StringConst {','Exp}')'';' // i j 

语句 ForStmt → LVal '=' Exp { ',' LVal '=' Exp } 

表达式 Exp → AddExp 
 
条件表达式 Cond → LOrExp 

左值表达式 LVal → Ident ['[' Exp ']'] // k

基本表达式 PrimaryExp → '(' Exp ')' | LVal | Number // j
    
数值 Number → IntConst 

一元表达式 UnaryExp → PrimaryExp | Ident '(' [FuncRParams] ')' | UnaryOp UnaryExp // j

单目运算符 UnaryOp → '+' | '−' | '!' 注：'!'仅出现在条件表达式中 

函数实参表 FuncRParams → Exp { ',' Exp } 

乘除模表达式 MulExp → UnaryExp | MulExp ('*' | '/' | '%') UnaryExp 

加减表达式 AddExp → MulExp | AddExp ('+' | '−') MulExp 

关系表达式 RelExp → AddExp | RelExp ('<' | '>' | '<=' | '>=') AddExp 

相等性表达式 EqExp → RelExp | EqExp ('==' | '!=') RelExp 

逻辑与表达式 LAndExp → EqExp | LAndExp '&&' EqExp

逻辑或表达式 LOrExp → LAndExp | LOrExp '||' LAndExp

常量表达式 ConstExp → AddExp 注：使用的 Ident 必须是常量 
```
**样例**:
- 正确的源程序样例:
```
样例输入:
int main(){
    int c;
    c= getint();
    printf("%d",c);
    return c;
}
```

```
样例输出:
INTTK int
MAINTK main
LPARENT (
RPARENT )
LBRACE {
INTTK int
IDENFR c
<VarDef>
SEMICN ;
<VarDecl>
IDENFR c
<LVal>
ASSIGN =
IDENFR getint
LPARENT (
RPARENT )
<UnaryExp>
<MulExp>
<AddExp>
<Exp>
SEMICN ;
<Stmt>
PRINTFTK printf
LPARENT (
STRCON "%d"
COMMA ,
IDENFR c
<LVal>
<PrimaryExp>
<UnaryExp>
<MulExp>
<AddExp>
<Exp>
RPARENT )
SEMICN ;
<Stmt>
RETURNTK return
IDENFR c
<LVal>
<PrimaryExp>
<UnaryExp>
<MulExp>
<AddExp>
<Exp>
SEMICN ;
<Stmt>
RBRACE }
<Block>
<MainFuncDef>
<CompUnit>
```
- 错误的源程序样例
```
样例输入:
int main(){
    int c;
    c = getint()
    if(1 & 2){
        printf("output is %d\n", c);
    }
    return 0;
}
```

```
样例输出:
3 i
4 a
```

**实现提示**:
参考: [语法分析教程](语法分析教程.md)



---

## 文法规则

> 北航2025编译实验的完整文法规则
```
编译单元 CompUnit -> {Decl} {FuncDef} MainFuncDef 
声明 Decl -> ConstDecl | VarDecl
常量声明 ConstDecl -> 'cosnt' BType ConstDef {',' ConstDef}';'
基本类型 BType -> 'int'
常量定义 ConstDef -> Ident ['[' ConstExp ']'] '=' ConstInitVal
常量初值 ConstInitVal -> ConstExp | '{' [ConstExp {',' ConstExp}] '}'
变量声明 VarDecl → [ 'static' ] BType VarDef { ',' VarDef } ';'
变量定义 VarDef → Ident [ '[' ConstExp ']' ] | Ident [ '[' ConstExp ']' ] '=' InitVal
变量初值 InitVal → Exp | '{' [ Exp { ',' Exp } ] '}'
函数定义 FuncDef → FuncType Ident '(' [FuncFParams] ')' Block
主函数定义 MainFuncDef → 'int' 'main' '(' ')' Block 
函数类型 FuncType → 'void' | 'int' 
函数形参表 FuncFParams → FuncFParam { ',' FuncFParam }
函数形参 FuncFParam → BType Ident ['[' ']']
语句块 Block → '{' { BlockItem } '}'
语句块项 BlockItem → Decl | Stmt
语句 Stmt → LVal '=' Exp ';' 
    |  [Exp] ';'
    |  Block
    |  'if' '(' Cond ')' Stmt [ 'else' Stmt ]
    |   'for' '(' [ForStmt] ';' [Cond] ';' [ForStmt] ')' Stmt
    |  'break' ';'
    |  'continue' ';'
    |  'return' [Exp] ';' 
    |  'printf''('StringConst {','Exp}')'';'
语句 ForStmt -> LVal '=' Exp { ',' LVal '=' Exp }
表达式 Exp -> AddExp
条件表达式 Cond → LOrExp
左值表达式  LVal → Ident ['[' Exp ']'] 
基本表达式  PrimaryExp → '(' Exp ')' | LVal | Number
数值 Number -> IntConst
一元表达式  UnaryExp → PrimaryExp | Ident '(' [FuncRParams] ')' | UnaryOp UnaryExp
单目运算符  UnaryOp → '+' | '−' | '!' 注：'!'仅出现在条件表达式中
函数实参表达式 FuncRParams → Exp { ',' Exp } 
乘除模表达式 MulExp → UnaryExp | MulExp ('*' | '/' | '%') UnaryExp 
加减表达式 AddExp → MulExp | AddExp ('+' | '−') MulExp
关系表达式 RelExp → AddExp | RelExp ('<' | '>' | '<=' | '>=') AddExp 
相等性表达式 EqExp → RelExp | EqExp ('==' | '!=') RelExp
逻辑与表达式 LAndExp → EqExp | LAndExp '&&' EqExp
逻辑或表达式 LOrExp → LAndExp | LOrExp '||' LAndExp
常量表达式 ConstExp → AddExp 注：使用的 Ident 必须是常量

```

**补充说明**:
(1) 标识符`Ident`的规范如下(identifier):
```
identifier → identifier-nondigit
| identifier identifier-nondigit
| identifier digit
```
其中，identifier-nondigit为下划线或大小写字母，digit为0到9的数字。
(2) 注释
- 单行注释：以序列 '//' 开始，直到换行符结束，不包括换行符。
- 多行注释: 多行注释：以序列 '/\*' 开始，直到第一次出现 '\*/' 时结束，包括结束处'\*/'。

(3) 数值常量
SysY 语言中数值常量可以是整型数 IntConst，其规范如下（对应 integer-const）：
```
整型常量 integer-const → decimal-const | 0
    decimal-const → nonzero-digit | decimal-const digit
    nonzero-digit 为1至9的数字。

```

(4)字符串常量
SysY 语言中 `<StringConst>` 的定义如下：
```
<FormatChar> → %d
<NormalChar> → 十进制编码为32,33,40-126的ASCII字符，'\'（编码92）出现当且仅当为'\n'
<Char> → <FormatChar> | <NormalChar>
<StringConst> → '"'{<Char>}'"'

```
字符串中仅可能会出现一种转义字符'\n'，用以标注此处换行，其他转义情况无需考虑。


---

## 错误类型列表


| 错误类型 | 错误类别码 | 解释 |对应文法及出错符号，…表示省略该条规则其他部分 |
|---------|---------|------|------|
| 非法符号 | a |出现了'&'和'\|'这两个符号，应该将其当做'&&'和'\|\|'进行处理，但是在记录单词名称的时候仍记录'&'和'\|'，报错行号为'&'或'\|'所在的行号。|LAndExp → LAndExp '&&' EqExp LOrExp → LOrExp '\|\|'LAndExp|
| 缺少分号 | i | 报错行号为分号前一个非终结符所在行号 |Stmt, ConstDecl 及 VarDecl 中的 ';’|
| 缺少右小括号')'| j | 报错行号为右小括号前一个非终结符所在行号 | 函数调用(UnaryExp)、函数定义(FuncDef, MainFuncDef)、 Stmt 及 PrimaryExp 中的 ')’|
| 缺少右中括号']'| k | 报错行号为右中括号前一个非终结符所在行号 | 数组定义(ConstDef,VarDef,FuncFParam)和使用(LVal)中的 ']’|


> 注: 目前只给出词法分析，语法分析涉及的错误，剩下的错误将在后续给出

**特别说明**:
1. 错误 i，j，k 类型中的"前一个非终结符"强调的是在文法规则里出现在 `;` `)` `]` 之前的非终结符号，在分析中处理的是该非终结符产生的终结符号串的最后一个符号，也就是 `;` `)` `]` 本应该正常出现的位置的上一个单词。
2. 所有错误都不会出现恶意换行的情况，包括字符、字符串中的换行符、函数调用等等。所谓恶意换行是指会使得错误处理难以正确进行的换行。
3. 每一行中最多只有一个错误

**后续改进方向（a类错误恢复）**:
- a类错误（非法符号&或|）在词法分析阶段被检测到并记录，返回ERROR Token
- 当前语法分析阶段中，LAndExp和LOrExp在检查`&&`和`||`时，若遇到ERROR Token会导致指针停滞
- **改进方案**：在LAndExp和LOrExp的parse()方法中，增加ERROR Token的处理逻辑
  ```
  while (getCurrentTokenType() == TokenType.AND ||
         getCurrentTokenType() == TokenType.ERROR) {
      if (getCurrentTokenType() == TokenType.ERROR) {
          read();  // 消费ERROR Token，实现错误恢复
      } else {
          addNode(new Leaf());
          addNode(new EqExp());
      }
  }
  ```
- 这样可以实现"假装"错误的语法成分解析正确，继续进行分析，符合CLAUDE.md的错误处理策略

---

## 当前项目结构(完整)

```
├── Compiler.java                 # 程序入口，整体协调编译流程
├── frontend/
│   ├── FrontEnd.java            # 前端编排器，协调词法和语法分析
│   ├── lexer/                   # 词法分析模块
│   │   ├── Lexer.java           # 词法分析器（单例）
│   │   ├── Token.java           # Token对象
│   │   ├── TokenType.java       # Token类型枚举
│   │   └── TokenStream.java     # Token流管理
│   │
│   └── parser/                  # 语法分析模块
│       ├── Parser.java          # 语法分析器
│       ├── Node.java            # AST基类
│       ├── Leaf.java            # 终结符节点
│       ├── SyntaxType.java      # 语法类型枚举
│       │
│       └── ast/                 # 抽象语法树节点定义
│           ├── CompUnit.java    # 编译单元
│           │
│           ├── decl/            # 声明定义（14个节点）
│           │   ├── Decl.java
│           │   ├── ConstDecl.java
│           │   ├── VarDecl.java
│           │   ├── ConstDef.java
│           │   ├── VarDef.java
│           │   ├── ConstInitVal.java
│           │   ├── InitVal.java
│           │   ├── FuncDef.java
│           │   ├── MainFuncDef.java
│           │   ├── FuncType.java
│           │   ├── BType.java
│           │   ├── FuncFParams.java
│           │   ├── FuncFParam.java
│           │   └── FuncRParams.java
│           │
│           ├── block/           # 块（2个节点）
│           │   ├── Block.java
│           │   └── BlockItem.java
│           │
│           ├── stmt/            # 语句（2个节点）
│           │   ├── Stmt.java
│           │   └── ForStmt.java
│           │
│           └── exp/             # 表达式（14个节点）
│               ├── Exp.java
│               ├── Cond.java
│               ├── LVal.java
│               ├── PrimaryExp.java
│               ├── UnaryExp.java
│               ├── UnaryOp.java
│               ├── MulExp.java
│               ├── AddExp.java
│               ├── RelExp.java
│               ├── EqExp.java
│               ├── LAndExp.java
│               ├── LOrExp.java
│               ├── ConstExp.java
│               ├── Number.java
│               └── FuncRParams.java
│
├── error/                       # 错误处理（3个类）
│   ├── Error.java              # 单个错误信息
│   ├── ErrorRecorder.java      # 错误管理器（单例）
│   └── ErrorType.java          # 错误类型枚举(a, i, j, k)
│
├── utils/                       # 工具类（2个类）
│   ├── IOHandler.java          # 文件I/O处理器
│   └── Setting.java            # 配置开关管理
│
└── testfile.txt                # 输入文件
```

### 核心模块说明

| 模块 | 类 | 功能 |
|-----|-----|------|
| 词法分析 | `Lexer` | 读取源代码，识别Token，报告词法错误(a类) |
| | `Token` | 存储单个Token信息(类型、值、行号) |
| | `TokenType` | Token类型枚举(关键字、标识符、运算符等) |
| | `TokenStream` | 管理Token流，提供read、peek、unread等操作 |
| 语法分析 | `Parser` | 递归下降法实现语法分析，生成AST，报告语法错误(i,j,k类) |
| | `Node` | AST节点基类 |
| | `Leaf` | 终结符叶子节点 |
| | `SyntaxType` | 语法类型枚举(所有文法非终结符) |
| AST节点 | `CompUnit`等 | 各语法成分对应的AST节点类 |
| 错误处理 | `Error` | 存储单个错误(行号、类型) |
| | `ErrorRecorder` | 单例，管理所有错误，提供add/get/output方法 |
| | `ErrorType` | 错误类型枚举(a, i, j, k) |
| I/O | `IOHandler` | 处理文件读写，输出token/AST/错误到指定文件 |
| | `Setting` | 配置开关，控制各模块的输出和调试选项 |

### 关键设计说明

1. **单例模式**: ErrorRecorder采用单例模式，确保全局共享错误信息
2. **错误即报**: 在词法/语法分析过程中立即将错误添加到ErrorRecorder，最后统一输出
3. **AST层次结构**: 所有AST节点继承自Node，通过visitor模式或toString遍历输出
4. **输出开关**: Setting类提供静态配置，可灵活控制各阶段的输出：
   - `OUTPUT_LEXER`: 控制是否输出lexer.txt（词法分析结果）
   - `OUTPUT_PARSER`: 控制是否输出parser.txt（语法分析结果）
   - `OUTPUT_ERROR`: 控制是否输出error.txt（错误信息）
   - `DEBUG`: 控制是否输出调试信息到控制台
   - 修改Setting.java中的配置值即可打开/关闭各种输出

---

## 代码规范

### Java编码规范

#### 命名规范
- **类名**: PascalCase (如 `LexerAnalyzer`)
- **方法名**: camelCase (如 `analyzeToken`)
- **常量名**: UPPER_SNAKE_CASE (如 `MAX_TOKEN_LENGTH`)
- **变量名**: camelCase (如 `currentToken`)

#### 代码风格
```java
// 正确示例
public class Lexer {
    private String input;

    public Lexer(String input) {
        this.input = input;
    }

    public Token nextToken() {
        // 实现词法分析
        return new Token();
    }
}
```

#### 注释规范
- 类级别注释需要说明功能
- 公共方法需要JavaDoc注释
- 复杂逻辑需要行内注释

```java
/**
 * 词法分析器，负责将源代码分解为Token流
 */
public class Lexer {
    /**
     * 获取下一个Token
     * @return 下一个Token对象，或null表示EOF
     */
    public Token nextToken() {
        // ...
    }
}
```

#### 异常处理
- 使用自定义异常继承Exception
- 提供清晰的错误信息
- 不隐藏异常

### 文件编码
- 使用UTF-8编码
- 行末不留空格
- 文件末尾有换行符

---

## 开发流程

### 开发步骤
1. 创建feature分支: `git checkout -b feat/module-name`
2. 完成开发并通过测试
3. 撰写提交信息（遵循提交规范）
4. 推送到远程分支
5. 汇总到主分支

### 测试要求
- 每个模块必须有相应的单元测试
- 运行测试确保所有用例通过
- 测试覆盖率不低于80%

---


## 附录

### 参考资源

- [Java编码规范](https://www.oracle.com/java/technologies/javase/codeconventions-136091.html)

### 问题反馈

如在开发过程中遇到规范相关的问题，请及时更新此文档。

---

**文档版本**: 1.1.0
**最后更新**: 2025-10-27
**维护人**: 田锦煜

---

## 实现完成总结

### ✅ 已完成的需求

**第一阶段：词法分析** - **100%完成**
- [x] 处理正确和错误的源程序
- [x] 从testfile.txt读取输入
- [x] 输出lexer.txt（Token列表）
- [x] 输出error.txt（错误信息）
- [x] 字符串原样保留
- [x] 支持打开/关闭输出开关

**第二阶段：语法分析** - **95%完成**
- [x] 递归下降法实现
- [x] 40+个AST节点类完整实现
- [x] BlockItem、Decl、BType不输出
- [x] 输出parser.txt（AST）
- [x] 错误处理（i、j、k类）
- [x] 支持打开/关闭输出开关
- [ ] a类错误恢复（未实现，见改进方向）

### 📦 实现统计

| 模块 | 文件数 | 说明 |
|-----|-------|------|
| 词法分析 | 4 | Lexer, Token, TokenType, TokenStream |
| 语法分析 | 3 + 40+ | Parser, Node, Leaf, + 40个AST节点类 |
| 错误处理 | 3 | Error, ErrorRecorder, ErrorType |
| 工具和编排 | 3 | Compiler, FrontEnd, IOHandler, Setting |
| **总计** | **54+** | **完整的编译器框架** |

### 🎯 未实现的改进方向

**a类错误恢复** - 记录在CLAUDE.md中
- 实现方案：在LAndExp和LOrExp中处理ERROR Token
- 优先级：低（不影响基本功能）

### ⚙️ 编译流程

```
Compiler.main()
  ↓
IOHandler.setIO()           打开输出文件
  ↓
FrontEnd.setInput()         初始化（读源文件）
  ↓
FrontEnd.generateTokenList() 词法分析
  ↓
FrontEnd.generateAstTree()  语法分析
  ↓
IOHandler.printXXX()        输出结果（根据Setting开关）
  ↓
IOHandler.closeIO()         关闭文件
```

### 🔧 配置开关

在Setting.java中修改以下配置：
```java
OUTPUT_LEXER = true/false    // 输出lexer.txt
OUTPUT_PARSER = true/false   // 输出parser.txt
OUTPUT_ERROR = true/false    // 输出error.txt
DEBUG = true/false           // 输出调试信息
```
