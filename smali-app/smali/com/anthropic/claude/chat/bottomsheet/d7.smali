.class public abstract Lcom/anthropic/claude/chat/bottomsheet/d7;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final B(Ll08/j;Ld98/bg6;Le00/hm;Lh9/m;I)V
    .locals 6

    check-cast p3, Lh9/bf;

    const v0, -0x66e1a7bf

    invoke-virtual {p3, v0}, Lh9/bf;->CG(I)Lh9/m;

    and-int/lit8 v0, p4, 0x6

    move v3, p4

    if-nez v0, :cond_2

    and-int/lit8 v0, p4, 0x8

    if-nez v0, :cond_0

    invoke-virtual {p3, p0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_0

    :cond_0
    invoke-virtual {p3, p0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    :goto_0
    const/4 v3, 0x2

    if-eqz v0, :cond_1

    const/4 v3, 0x4

    :cond_1
    or-int/2addr v3, p4

    :cond_2
    and-int/lit8 v0, p4, 0x30

    if-nez v0, :cond_4

    invoke-virtual {p3, p1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x10

    if-eqz v0, :cond_3

    const/16 v1, 0x20

    :cond_3
    or-int/2addr v3, v1

    :cond_4
    and-int/lit16 v0, p4, 0x180

    if-nez v0, :cond_6

    invoke-virtual {p3, p2}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x80

    if-eqz v0, :cond_5

    const/16 v1, 0x100

    :cond_5
    or-int/2addr v3, v1

    :cond_6
    and-int/lit16 v0, v3, 0x93

    const/4 v1, 0x0

    const/16 v2, 0x92

    if-eq v0, v2, :cond_7

    const/4 v1, 0x1

    :cond_7
    and-int/lit8 v0, v3, 0x1

    invoke-virtual {p3, v1, v0}, Lh9/bf;->C1(ZI)Z

    move-result v0

    if-eqz v0, :cond_a

    iget-object v0, p0, Ll08/j;->CG:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ll51/b;

    iget-object v4, v0, Ll51/b;->B:Ll39/b;

    iget-object v3, v4, Ll39/b;->B:Ljava/lang/Object;

    instance-of v0, v3, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination$ViewArtifact;

    if-eqz v0, :cond_8

    check-cast v3, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination$ViewArtifact;

    goto :goto_1

    :cond_8
    const/4 v3, 0x0

    :goto_1
    if-nez v3, :cond_9

    invoke-virtual {p3}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_b

    new-instance v5, Le00/j2;

    move p3, p4

    const/4 p4, 0x0

    invoke-direct/range {v5 .. v10}, Le00/j2;-><init>(Ll08/j;Ld98/bg6;Le00/hm;IB)V

    iput-object v5, v0, Lh9/ct;->F:Lp69/j;

    return-void

    :cond_9
    iget-object v0, v4, Ll39/b;->D:Ljava/lang/String;

    const v1, -0x35168d48    # -7649628.0f

    invoke-virtual {p3, v1, v0}, Lh9/bf;->C8(ILjava/lang/Object;)V

    sget-object v0, Ll01/bf;->B:Lh9/b7;

    iget-object v1, v4, Ll39/b;->C:Ljava/lang/Object;

    invoke-virtual {v0, v1}, Lh9/b7;->B(Ljava/lang/Object;)Lh9/cs;

    move-result-object v0

    new-instance v1, Ld37/bn;

    const/16 v2, 0x11

    invoke-direct {v1, v3, p1, p2, v2}, Ld37/bn;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    const v2, -0x6f5ac34c

    invoke-static {v2, v1, p3}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v1

    const/16 v2, 0x38

    invoke-static {v0, v1, p3, v2}, Lh9/j;->C(Lh9/cs;Lp69/j;Lh9/m;I)V

    const/4 v0, 0x0

    invoke-virtual {p3, v0}, Lh9/bf;->Z(Z)V

    goto :goto_2

    :cond_a
    invoke-virtual {p3}, Lh9/bf;->C4()V

    :goto_2
    invoke-virtual {p3}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_b

    new-instance v5, Le00/j2;

    move p3, p4

    const/4 p4, 0x1

    invoke-direct/range {v5 .. v10}, Le00/j2;-><init>(Ll08/j;Ld98/bg6;Le00/hm;IB)V

    iput-object v5, v0, Lh9/ct;->F:Lp69/j;

    :cond_b
    return-void
.end method

.method public static final C(Le00/j1;Lh37/h;Lh9/m;I)V
    .locals 9

    .line 1
    check-cast p2, Lh9/bf;

    .line 2
    .line 3
    const v0, 0x7636ce13

    .line 4
    .line 5
    .line 6
    invoke-virtual {p2, v0}, Lh9/bf;->CG(I)Lh9/m;

    .line 7
    .line 8
    .line 9
    invoke-static {p2, p0, p3, p3}, Lg51/d;->G5(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-static {p2, p1, p3, v0}, Lg51/d;->V(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 14
    .line 15
    .line 16
    move-result v5

    .line 17
    invoke-static {p2, v5}, Lg51/d;->J6(Ljava/lang/Object;I)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    invoke-virtual {p0}, Le00/j1;->F()Lq41/bf;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {p0}, Le00/j1;->J()Lc70/pr;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-virtual {p0}, Le00/j1;->D()Lp69/b;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    invoke-virtual {p0}, Le00/j1;->C()Lp69/b;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    invoke-virtual {p0}, Le00/j1;->B()Lp69/b;

    .line 40
    .line 41
    .line 42
    move-result-object v4

    .line 43
    shl-int/lit8 v8, v5, 0xf

    .line 44
    .line 45
    const/high16 v5, 0x380000

    .line 46
    .line 47
    and-int/2addr v8, v5

    .line 48
    move-object v6, p1

    .line 49
    move-object v7, p2

    .line 50
    const/4 v5, 0x0

    .line 51
    invoke-static/range {v0 .. v8}, Lh02/c;->R(Lq41/bf;Lc70/pr;Lp69/b;Lp69/b;Lp69/b;Lj6/w;Lh37/h;Lh9/m;I)V

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_0
    invoke-virtual {p2}, Lh9/bf;->C4()V

    .line 56
    .line 57
    .line 58
    :goto_0
    invoke-virtual {p2}, Lh9/bf;->B5()Lh9/ct;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    if-eqz v0, :cond_1

    .line 63
    .line 64
    new-instance v1, Le00/b1;

    .line 65
    .line 66
    const/4 v2, 0x4

    .line 67
    invoke-direct {v1, p0, p1, p3, v2}, Le00/b1;-><init>(Ljava/lang/Object;Ljava/lang/Object;IB)V

    .line 68
    .line 69
    .line 70
    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    .line 71
    .line 72
    :cond_1
    return-void
.end method

.method public static final D(Le00/j1;Le00/j7;Le00/hm;Lp69/b;Ljava/lang/String;Lh14/gw;Ld77/cz;Lp69/b;Lp69/g;Ld77/d1;Lk51/bg;Lk51/bp;Lj6/w;Lh9/m;II)V
    .locals 28

    move-object/from16 v8, p13

    check-cast v8, Lh9/bf;

    const v0, -0x39eaaca9

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    move/from16 v4, p14

    move-object/from16 v9, p0

    invoke-static {v8, v9, v4, v4}, Lg51/d;->G5(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v6, p1

    invoke-static {v8, v6, v4, v0}, Lg51/d;->V(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v11, p2

    invoke-static {v8, v11, v4, v0}, Lg51/d;->BB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v10, p3

    invoke-static {v8, v10, v4, v0}, Lg51/d;->GF(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p4

    invoke-static {v8, v1, v4, v0}, Lg51/d;->CB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v3

    const/high16 v0, 0x30000

    and-int/2addr v0, v4

    if-nez v0, :cond_1

    invoke-virtual/range {p5 .. p5}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    invoke-virtual {v8, v0}, Lh9/bf;->J(I)Z

    move-result v0

    const/high16 v1, 0x10000

    if-eqz v0, :cond_0

    const/high16 v1, 0x20000

    :cond_0
    or-int/2addr v3, v1

    :cond_1
    move-object/from16 v0, p6

    invoke-static {v8, v0, v4, v3}, Lg51/d;->DB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p7

    invoke-static {v8, v1, v4, v0}, Lg51/d;->GT(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p8

    invoke-static {v8, v1, v4, v0}, Lg51/d;->GX(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p9

    invoke-static {v8, v1, v4, v0}, Lg51/d;->J1(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v17

    move-object/from16 v0, p10

    move/from16 v1, p15

    invoke-static {v8, v0, v1, v1}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v2, p11

    invoke-static {v8, v2, v1, v0}, Lg51/d;->V(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v7

    and-int/lit16 v0, v1, 0x180

    if-nez v0, :cond_3

    move-object/from16 v0, p12

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x80

    if-eqz v0, :cond_2

    const/16 v1, 0x100

    :cond_2
    or-int/2addr v7, v1

    :cond_3
    const v0, 0x12492493

    and-int v0, v17, v0

    const v1, 0x12492492

    if-ne v0, v1, :cond_4

    and-int/lit16 v0, v7, 0x93

    const/4 v1, 0x0

    const/16 v2, 0x92

    if-eq v0, v2, :cond_5

    :cond_4
    const/4 v1, 0x1

    :cond_5
    and-int/lit8 v0, v17, 0x1

    invoke-virtual {v8, v1, v0}, Lh9/bf;->C1(ZI)Z

    move-result v0

    if-eqz v0, :cond_c

    invoke-virtual/range {p0 .. p0}, Le00/j1;->F()Lq41/bf;

    move-result-object v0

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v4

    if-nez v0, :cond_6

    sget-object v0, Lh9/l;->B:Lh9/bs;

    if-ne v4, v0, :cond_7

    :cond_6
    invoke-static {v8}, Lh0/ct;->B0(Lh9/bf;)Lm3/cf;

    move-result-object v4

    :cond_7
    check-cast v4, Lm3/cf;

    invoke-virtual/range {p0 .. p0}, Le00/j1;->F()Lq41/bf;

    move-result-object v5

    iget-object v0, v11, Le00/hm;->B:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Le00/hl;

    const/4 v11, 0x0

    if-eqz v3, :cond_a

    invoke-virtual {v3}, Le00/hl;->B()Le00/j7;

    move-result-object v0

    if-ne v0, v6, :cond_8

    invoke-virtual {v3}, Le00/hl;->D()Lq41/bf;

    move-result-object v0

    invoke-virtual {v0, v5}, Lq41/bf;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_9

    :cond_8
    const/4 v3, 0x0

    :cond_9
    if-eqz v3, :cond_a

    invoke-virtual {v3}, Le00/hl;->C()Lh37/h;

    move-result-object v11

    :cond_a
    if-eqz v11, :cond_b

    iput-object v11, v4, Lm3/cf;->B:Ljava/lang/Object;

    goto :goto_0

    :cond_b
    iget-object v11, v4, Lm3/cf;->B:Ljava/lang/Object;

    check-cast v11, Lh37/h;

    :goto_0
    invoke-virtual/range {p0 .. p0}, Le00/j1;->G()Lh35/c1;

    move-result-object v0

    shr-int/lit8 v15, v17, 0x9

    and-int/lit8 v1, v15, 0xe

    invoke-static {v10, v8, v1}, Lh34/h2;->B(Lp69/b;Lh9/m;I)Lp69/b;

    move-result-object v1

    invoke-static {v0, v1}, Lh35/b7;->B8(Lh35/c1;Lp69/b;)Lh35/l;

    move-result-object v3

    invoke-virtual/range {p0 .. p0}, Le00/j1;->H()Lh35/c2;

    move-result-object v0

    invoke-virtual {v0}, Lh35/c2;->B38()Z

    move-result v1

    invoke-virtual {v8, v9}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v0, v2

    new-instance v2, Le00/fm;

    const/4 v13, 0x5

    invoke-direct {v2, v9, v3, v13}, Le00/fm;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v8, v0, v2}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lp69/b;

    shr-int/lit8 v0, v17, 0xc

    and-int/lit8 v5, v0, 0xe

    move-object/from16 v0, p4

    move-object v4, v8

    const/4 v3, 0x0

    const/16 v6, 0x8

    invoke-static/range {v0 .. v6}, Lh35/b7;->BG(Ljava/lang/String;ZLp69/b;ZLh9/m;II)Lh35/br;

    move-result-object v12

    new-instance v0, Ld77/c4;

    const/16 v1, 0x1b

    invoke-direct {v0, v9, v10, v12, v1}, Ld77/c4;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    const v1, -0x6fb2d084

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v16

    new-instance v20, Ld98/c40;

    move-object/from16 v0, v20

    invoke-direct {v0, v9, v13}, Ld98/c40;-><init>(Ljava/lang/Object;B)V

    new-instance v9, Ld47/bd;

    move-object/from16 v10, p1

    move-object/from16 v13, p0

    const/16 v14, 0x17

    invoke-direct/range {v9 .. v14}, Ld47/bd;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    const v0, -0xa6adbc0

    invoke-static {v0, v9, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v23

    shr-int/lit8 v0, v17, 0xf

    and-int/lit8 v1, v0, 0xe

    or-int/lit16 v1, v1, 0x6000

    and-int/lit8 v2, v15, 0x70

    or-int/2addr v1, v2

    and-int/lit16 v0, v0, 0x380

    or-int/2addr v0, v1

    and-int/lit16 v1, v15, 0x1c00

    or-int/2addr v0, v1

    shl-int/lit8 v1, v7, 0x9

    const/high16 v2, 0x70000

    and-int/2addr v1, v2

    or-int/2addr v0, v1

    shr-int/lit8 v1, v17, 0x6

    const/high16 v2, 0x380000

    and-int/2addr v2, v1

    or-int/2addr v0, v2

    const/high16 v2, 0x1c00000

    and-int/2addr v1, v2

    or-int/2addr v0, v1

    shl-int/lit8 v1, v7, 0x1b

    const/high16 v2, 0x70000000

    and-int/2addr v1, v2

    or-int v25, v0, v1

    shr-int/lit8 v0, v7, 0x3

    and-int/lit8 v0, v0, 0xe

    or-int/lit8 v26, v0, 0x30

    move-object/from16 v12, p5

    move-object/from16 v13, p4

    move-object/from16 v14, p7

    move-object/from16 v15, p6

    move-object/from16 v17, p12

    move-object/from16 v18, p8

    move-object/from16 v19, p9

    move-object/from16 v21, p10

    move-object/from16 v22, p11

    move-object/from16 v24, v8

    invoke-static/range {v12 .. v26}, Ld77/dv;->Q(Lh14/gw;Ljava/lang/String;Lp69/b;Ld77/cz;Li9/d;Lj6/w;Lp69/g;Ld77/d1;Lp69/j;Lk51/bg;Lk51/bp;Li9/d;Lh9/m;II)V

    goto :goto_1

    :cond_c
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_1
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_d

    new-instance v27, Le00/j3;

    move/from16 p13, p14

    move/from16 p14, p15

    invoke-direct/range {v27 .. v42}, Le00/j3;-><init>(Le00/j1;Le00/j7;Le00/hm;Lp69/b;Ljava/lang/String;Lh14/gw;Ld77/cz;Lp69/b;Lp69/g;Ld77/d1;Lk51/bg;Lk51/bp;Lj6/w;II)V

    move-object/from16 v1, v27

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_d
    return-void
.end method

.method public static final F(Ld77/m;Ld98/bg6;Lh9/m;)Le00/j7;
    .locals 8

    const-class v0, Lg34/g;

    invoke-static {v0, p2}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lg34/g;

    sget-object v0, Ll07/j;->B:Lh9/b7;

    check-cast p2, Lh9/bf;

    invoke-virtual {p2, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v0

    const/4 v7, 0x0

    if-eqz v0, :cond_0

    const/4 v7, 0x1

    :cond_0
    sget-object v0, Ll01/bf;->B:Lh9/b7;

    invoke-virtual {p2, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ll01/bd;

    const-class v0, Le00/j7;

    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v6

    iget-object v0, v3, Ll01/bd;->C:Ljava/util/HashMap;

    invoke-virtual {v0, v6}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Le00/j7;

    if-nez v0, :cond_3

    instance-of v0, p0, Ld77/m$b;

    const/4 v2, 0x0

    if-eqz v0, :cond_1

    iget-object p1, p1, Ld98/bg6;->D:Le64/w;

    check-cast p0, Ld77/m$b;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p0}, Ld77/m$b;->F()Ld73/h;

    move-result-object v0

    invoke-interface {v0}, Ld73/h;->getFileName()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ld77/dt;->F(Ljava/lang/String;)Ld73/b1;

    move-result-object v0

    sget-object v1, Ld73/t;->INSTANCE:Ld73/t;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    const/4 v2, 0x1

    :cond_1
    new-instance v4, Le00/j7;

    const/4 v0, 0x0

    if-eqz v7, :cond_2

    if-eqz v2, :cond_2

    const/4 v0, 0x1

    :cond_2
    invoke-direct {v4, v0, v5}, Le00/j7;-><init>(ZLg34/g;)V

    iget-object v0, v3, Ll01/bd;->C:Ljava/util/HashMap;

    invoke-virtual {v0, v6, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-object v4

    :cond_3
    return-object v0
.end method
