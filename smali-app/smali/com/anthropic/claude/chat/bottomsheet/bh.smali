.class public abstract Lcom/anthropic/claude/chat/bottomsheet/bh;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final B(Ld98/bg6;Ld98/bb2;Lp69/b;Lp69/b;Lp69/b;Lh9/m;I)V
    .locals 26

    move-object/from16 v8, p5

    move-object/from16 v5, p1

    iget-object v2, v5, Ld98/bb2;->C:Ll08/j;

    check-cast v8, Lh9/bf;

    const v0, -0x59a2fcdb

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    and-int/lit8 v0, p6, 0x6

    move/from16 v3, p6

    if-nez v0, :cond_1

    move-object/from16 v0, p0

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/4 v3, 0x2

    if-eqz v0, :cond_0

    const/4 v3, 0x4

    :cond_0
    or-int v3, v3, p6

    :cond_1
    and-int/lit8 v0, p6, 0x30

    if-nez v0, :cond_3

    invoke-virtual {v8, v5}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x10

    if-eqz v0, :cond_2

    const/16 v1, 0x20

    :cond_2
    or-int/2addr v3, v1

    :cond_3
    move/from16 v4, p6

    and-int/lit16 v0, v4, 0x180

    if-nez v0, :cond_5

    move-object/from16 v0, p2

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x80

    if-eqz v0, :cond_4

    const/16 v1, 0x100

    :cond_4
    or-int/2addr v3, v1

    :cond_5
    and-int/lit16 v0, v4, 0xc00

    if-nez v0, :cond_7

    move-object/from16 v0, p3

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x400

    if-eqz v0, :cond_6

    const/16 v1, 0x800

    :cond_6
    or-int/2addr v3, v1

    :cond_7
    and-int/lit16 v0, v4, 0x6000

    if-nez v0, :cond_9

    move-object/from16 v0, p4

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x2000

    if-eqz v0, :cond_8

    const/16 v1, 0x4000

    :cond_8
    or-int/2addr v3, v1

    :cond_9
    and-int/lit16 v0, v3, 0x2493

    const/4 v1, 0x0

    const/16 v4, 0x2492

    if-eq v0, v4, :cond_a

    const/4 v1, 0x1

    :cond_a
    and-int/lit8 v0, v3, 0x1

    invoke-virtual {v8, v1, v0}, Lh9/bf;->C1(ZI)Z

    move-result v0

    move/from16 p5, p6

    if-eqz v0, :cond_10

    and-int/lit8 v0, v3, 0x70

    const/4 v1, 0x0

    const/16 v3, 0x20

    if-ne v0, v3, :cond_b

    const/4 v1, 0x1

    :cond_b
    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    sget-object v4, Lh9/l;->B:Lh9/bs;

    if-nez v1, :cond_c

    if-ne v3, v4, :cond_d

    :cond_c
    new-instance v3, Ld98/v6;

    const/16 v0, 0x8

    invoke-direct {v3, v5, v0}, Ld98/v6;-><init>(Ld98/bb2;B)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_d
    check-cast v3, Lp69/b;

    invoke-static {v2, v3, v8}, Lk67/bc_;->N(Ljava/lang/Object;Lp69/b;Lh9/m;)Z

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_e

    const v0, -0x1e039bc4

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    sget-object v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$Closed;->INSTANCE:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$Closed;

    const/4 v2, 0x6

    invoke-static {v0, v8, v2}, Li36/bj;->B(Lcom/anthropic/claude/core/logging/EmptyDestination;Lh9/m;I)V

    invoke-virtual {v8, v1}, Lh9/bf;->Z(Z)V

    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v3

    if-eqz v3, :cond_11

    new-instance v25, Le00/d5;

    const/16 p6, 0x0

    invoke-direct/range {v25 .. v32}, Le00/d5;-><init>(Ld98/bg6;Ld98/bb2;Lp69/b;Lp69/b;Lp69/b;IB)V

    :goto_0
    move-object/from16 v0, v25

    iput-object v0, v3, Lh9/ct;->F:Lp69/j;

    return-void

    :cond_e
    const v0, -0x1e02a7c3

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v1}, Lh9/bf;->Z(Z)V

    const-class v0, Le81/jh;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v19

    check-cast v19, Le81/jh;

    const-class v0, Lc68/b1;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v21

    check-cast v21, Lc68/b1;

    sget-object v0, Lh14/h8;->B:Lh9/b7;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v17

    check-cast v17, Lp69/b;

    invoke-static {v8}, Lcom/anthropic/claude/chat/bottomsheet/bh;->G(Lh9/m;)Lp69/g;

    move-result-object v20

    sget-object v0, Lk51/bl;->B:Lh9/b7;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v18

    check-cast v18, Lk51/bk;

    sget-object v0, Lm4/cm;->M:Lh9/b0;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Ll4/c;

    invoke-static {v8}, Lk67/bc_;->M(Lh9/m;)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-static {v0, v8}, Lh9/j;->BS(Ljava/lang/Object;Lh9/m;)Lh9/c6;

    move-result-object v14

    sget-object v0, Lm4/cm;->X:Lh9/b0;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v24

    check-cast v24, Lm4/dt;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v9

    if-ne v9, v4, :cond_f

    new-instance v9, Le00/cq;

    const/4 v0, 0x1

    invoke-direct {v9, v0}, Le00/cq;-><init>(B)V

    invoke-virtual {v8, v9}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_f
    check-cast v9, Lp69/g;

    new-instance v11, Le00/d7;

    move-object v12, v5

    move-object/from16 v15, p2

    move-object/from16 v16, p0

    move-object/from16 v22, p3

    move-object/from16 v23, p4

    invoke-direct/range {v11 .. v24}, Le00/d7;-><init>(Ld98/bb2;Ll4/c;Lh9/c6;Lp69/b;Ld98/bg6;Lp69/b;Lk51/bk;Le81/jh;Lp69/g;Lc68/b1;Lp69/b;Lp69/b;Lm4/dt;)V

    const v0, -0x586e2dee

    invoke-static {v0, v11, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v7

    const-string v3, "chat.file_sheet"

    move-object v6, v9

    const/4 v4, 0x0

    const/4 v5, 0x0

    const v9, 0x36030

    const/16 v10, 0xc

    invoke-static/range {v2 .. v10}, Li36/bj;->J(Ll08/j;Ljava/lang/String;Lj6/w;Ll43/b0;Lp69/g;Li9/d;Lh9/m;II)V

    goto :goto_1

    :cond_10
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_1
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v3

    if-eqz v3, :cond_11

    new-instance v25, Le00/d5;

    const/16 p6, 0x1

    invoke-direct/range {v25 .. v32}, Le00/d5;-><init>(Ld98/bg6;Ld98/bb2;Lp69/b;Lp69/b;Lp69/b;IB)V

    goto/16 :goto_0

    :cond_11
    return-void
.end method

.method public static final C(Lcom/anthropic/claude/chat/bottomsheet/dq;Ld98/bg6;Lh9/m;I)V
    .locals 6

    .line 1
    check-cast p2, Lh9/bf;

    .line 2
    .line 3
    const v0, 0x74f8f350

    .line 4
    .line 5
    .line 6
    invoke-virtual {p2, v0}, Lh9/bf;->CG(I)Lh9/m;

    .line 7
    .line 8
    .line 9
    invoke-static {p2, p0, p3, p3}, Lg51/d;->H4(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-static {p2, p1, p3, v0}, Lg51/d;->V(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    invoke-static {p2, v0}, Lg51/d;->J6(Ljava/lang/Object;I)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_2

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/anthropic/claude/chat/bottomsheet/dq;->G()Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$OpenFile;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    if-nez v0, :cond_0

    .line 28
    .line 29
    invoke-virtual {p2}, Lh9/bf;->B5()Lh9/ct;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    if-eqz v3, :cond_3

    .line 34
    .line 35
    new-instance v0, Le00/d6;

    .line 36
    .line 37
    const/4 v1, 0x0

    .line 38
    invoke-direct {v0, p0, p1, p3, v1}, Le00/d6;-><init>(Lcom/anthropic/claude/chat/bottomsheet/dq;Ld98/bg6;IB)V

    .line 39
    .line 40
    .line 41
    :goto_0
    iput-object v0, v3, Lh9/ct;->F:Lp69/j;

    .line 42
    .line 43
    return-void

    .line 44
    :cond_0
    invoke-interface {v0}, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$OpenFile;->BW()Lk26/bb;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    invoke-virtual {v1}, Lk26/bb;->B38()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    if-nez v1, :cond_1

    .line 53
    .line 54
    invoke-virtual {p2}, Lh9/bf;->B5()Lh9/ct;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    if-eqz v3, :cond_3

    .line 59
    .line 60
    new-instance v0, Le00/d6;

    .line 61
    .line 62
    const/4 v1, 0x1

    .line 63
    invoke-direct {v0, p0, p1, p3, v1}, Le00/d6;-><init>(Lcom/anthropic/claude/chat/bottomsheet/dq;Ld98/bg6;IB)V

    .line 64
    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_1
    invoke-interface {v0}, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$OpenFile;->VZ()Z

    .line 68
    .line 69
    .line 70
    move-result v2

    .line 71
    invoke-interface {v0}, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$OpenFile;->HX()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    invoke-virtual {p1, v2, v0}, Ld98/bg6;->F(ZLjava/lang/String;)Le81/h3;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    const-string v2, "blob"

    .line 80
    .line 81
    move-object v4, p2

    .line 82
    const/4 v3, 0x0

    .line 83
    const/16 v5, 0x180

    .line 84
    .line 85
    invoke-static/range {v0 .. v5}, Lh35/b7;->S(Le81/h3;Ljava/lang/String;Ljava/lang/String;Lc68/b1;Lh9/m;I)V

    .line 86
    .line 87
    .line 88
    goto :goto_1

    .line 89
    :cond_2
    invoke-virtual {p2}, Lh9/bf;->C4()V

    .line 90
    .line 91
    .line 92
    :goto_1
    invoke-virtual {p2}, Lh9/bf;->B5()Lh9/ct;

    .line 93
    .line 94
    .line 95
    move-result-object v3

    .line 96
    if-eqz v3, :cond_3

    .line 97
    .line 98
    new-instance v0, Le00/d6;

    .line 99
    .line 100
    const/4 v1, 0x2

    .line 101
    invoke-direct {v0, p0, p1, p3, v1}, Le00/d6;-><init>(Lcom/anthropic/claude/chat/bottomsheet/dq;Ld98/bg6;IB)V

    .line 102
    .line 103
    .line 104
    goto :goto_0

    .line 105
    :cond_3
    return-void
.end method

.method public static final D(Ld98/bg6;Ld73/h;Lh9/m;I)V
    .locals 3

    check-cast p2, Lh9/bf;

    const v0, -0x4d982118

    invoke-virtual {p2, v0}, Lh9/bf;->CG(I)Lh9/m;

    invoke-static {p2, p1, p3, p3}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {p2, p0, p3, v0}, Lg51/d;->V(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {p2, v0}, Lg51/d;->J6(Ljava/lang/Object;I)Z

    move-result v1

    if-eqz v1, :cond_0

    const/16 v1, 0x24

    invoke-static {v0, v1}, Lg51/r;->D(II)Z

    move-result v0

    new-instance v1, Ld98/zr;

    const/16 v2, 0x1c

    invoke-direct {v1, p1, p0, v2}, Ld98/zr;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {p2, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/g;

    invoke-static {p1, v0, p2}, Lh9/j;->J(Ljava/lang/Object;Lp69/g;Lh9/m;)V

    goto :goto_0

    :cond_0
    invoke-virtual {p2}, Lh9/bf;->C4()V

    :goto_0
    invoke-virtual {p2}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_1

    new-instance v1, Le00/b1;

    const/4 v2, 0x1

    invoke-direct {v1, p1, p0, p3, v2}, Le00/b1;-><init>(Ljava/lang/Object;Ljava/lang/Object;IB)V

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_1
    return-void
.end method

.method public static final F(Lh35/bd;Ljava/lang/String;Ll07/f;Ld73/h;Ld98/bg6;Lc68/b1;Lp69/b;Lh35/c3;Lp69/b;Lh9/bf;II)Lh35/bp;
    .locals 4

    move-object v2, p8

    sget-object v3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    and-int/lit16 v0, p11, 0x200

    if-eqz v0, :cond_0

    const/4 v3, 0x0

    :cond_0
    new-instance p8, Lh35/bg;

    const-string v0, "chat"

    invoke-direct {p8, v0, p1}, Lh35/bg;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    iget-object p1, p4, Ld98/bg6;->J:Lc70/sm;

    and-int/lit16 v0, p10, 0x1c00

    xor-int/lit16 v0, v0, 0xc00

    const/4 v1, 0x1

    const/16 p4, 0x800

    if-le v0, p4, :cond_1

    invoke-virtual {p9, p3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    :cond_1
    and-int/lit16 v0, p10, 0xc00

    if-eq v0, p4, :cond_2

    const/4 v1, 0x0

    :cond_2
    new-instance v0, Le00/c7;

    const/4 p4, 0x1

    invoke-direct {v0, p3, p4}, Le00/c7;-><init>(Ld73/h;B)V

    invoke-static {p9, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Lp69/b;

    const/high16 v0, 0x70000

    and-int/2addr v0, p10

    const/high16 p4, 0x30000

    xor-int/2addr v0, p4

    const/4 v1, 0x1

    const/high16 p11, 0x20000

    if-le v0, p11, :cond_3

    invoke-virtual {p9, p5}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_4

    :cond_3
    and-int v0, p10, p4

    if-eq v0, p11, :cond_4

    const/4 v1, 0x0

    :cond_4
    new-instance v0, Ld48/dd;

    const/4 p4, 0x6

    invoke-direct {v0, p5, p4}, Ld48/dd;-><init>(Lc68/b1;B)V

    invoke-static {p9, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object p4

    check-cast p4, Lp69/g;

    and-int/lit8 v0, p10, 0xe

    or-int/lit8 v0, v0, 0x8

    and-int/lit16 v1, p10, 0x380

    or-int/2addr v0, v1

    shl-int/lit8 v1, p10, 0x3

    const/high16 p5, 0x1c00000

    and-int/2addr v1, p5

    or-int/2addr v0, v1

    const/high16 v1, 0x70000000

    and-int/2addr p10, v1

    or-int/2addr p10, v0

    move-object v0, v3

    move-object v3, p0

    move-object p0, p8

    move-object p8, p7

    move-object p7, v0

    move-object v0, p1

    move-object p1, p2

    move-object p2, v0

    const/4 p5, 0x0

    const/16 p11, 0x140

    invoke-static/range {v3 .. v15}, Lh35/b7;->BF(Lh35/bd;Lh35/bg;Ll07/f;Lc70/sm;Lp69/b;Lp69/g;Lp69/b;Lp69/b;Ljava/lang/Boolean;Lh35/c3;Lh9/m;II)Lh35/bk;

    move-result-object v3

    invoke-interface {v2}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/b;

    if-nez v0, :cond_5

    const v0, 0x6863faca

    invoke-virtual {p9, v0}, Lh9/bf;->CD(I)V

    const/4 v0, 0x0

    :goto_0
    invoke-virtual {p9, p5}, Lh9/bf;->Z(Z)V

    goto :goto_1

    :cond_5
    const v1, 0x6863facb

    invoke-virtual {p9, v1}, Lh9/bf;->CD(I)V

    invoke-static {v0, p9}, Lcom/anthropic/claude/chat/bottomsheet/l;->D(Lp69/b;Lh9/bf;)Lh23/bl;

    move-result-object v0

    goto :goto_0

    :goto_1
    invoke-static {v3, v0}, Lh35/b7;->BZ(Lh35/bp;Lh23/bl;)Lh35/bp;

    move-result-object v0

    return-object v0
.end method

.method public static final G(Lh9/m;)Lp69/g;
    .locals 9

    check-cast p0, Lh9/bf;

    invoke-virtual {p0}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    sget-object v5, Lh9/l;->B:Lh9/bs;

    const/4 v2, 0x0

    if-ne v3, v5, :cond_0

    invoke-static {v2}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v3

    invoke-virtual {p0, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_0
    check-cast v3, Lh9/c6;

    invoke-interface {v3}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lp51/k;

    if-nez v4, :cond_1

    const v0, 0x37ffea9f

    invoke-virtual {p0, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {p0, v2}, Lh9/bf;->Z(Z)V

    goto :goto_0

    :cond_1
    const v0, 0x37ffeaa0

    invoke-virtual {p0, v0}, Lh9/bf;->CD(I)V

    iget-object v0, v4, Lp51/k;->CF:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    move-result v0

    iget-object v1, v4, Lp51/k;->CG:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    invoke-static {p0}, Lk26/h;->BJ(Lh9/m;)Lk61/h;

    move-result-object v6

    filled-new-array {v1}, [Ljava/lang/Object;

    move-result-object v1

    const v4, 0x7f141358

    invoke-static {v4, v1, p0}, Lg35/f;->T(I[Ljava/lang/Object;Lh9/m;)Ljava/lang/String;

    move-result-object v7

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {p0, v6}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {p0, v7}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {p0}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v4

    if-nez v0, :cond_2

    if-ne v4, v5, :cond_3

    :cond_2
    new-instance v4, Ld55/lm;

    const/4 v0, 0x1

    invoke-direct {v4, v6, v7, v0}, Ld55/lm;-><init>(Lk61/cc;Ljava/lang/String;B)V

    invoke-virtual {p0, v4}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_3
    check-cast v4, Lp69/j;

    invoke-static {p0, v8, v4}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    invoke-virtual {p0, v2}, Lh9/bf;->Z(Z)V

    :goto_0
    invoke-virtual {p0}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v5, :cond_4

    new-instance v0, Ld37/bq;

    const/16 v1, 0x15

    invoke-direct {v0, v3, v1}, Ld37/bq;-><init>(Lh9/c6;B)V

    invoke-virtual {p0, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_4
    check-cast v0, Lp69/g;

    return-object v0
.end method
