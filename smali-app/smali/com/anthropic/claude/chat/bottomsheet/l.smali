.class public abstract Lcom/anthropic/claude/chat/bottomsheet/l;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final B(Ll08/j;Le92/g;ILd98/bg6;Ll08/j;Ll08/j;Lp69/b;Lh99/f;Ld77/d;Lp69/j;Lp69/g;Lp69/b;Lp69/j;ZLp69/j;Lp69/g;Lp69/b;Lp69/g;Lp69/b;Lp69/g;Lp69/b;Lp69/j;Lp69/b;Lp69/g;Lp69/g;Lp69/b;Lp69/g;Lc68/b1;Lh9/m;III)V
    .locals 44

    move-object/from16 v8, p28

    check-cast v8, Lh9/bf;

    const v0, -0x8a16d57

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    move/from16 v4, p29

    move-object/from16 v6, p0

    invoke-static {v8, v6, v4, v4}, Lg51/d;->H4(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v3

    and-int/lit8 v0, p29, 0x30

    if-nez v0, :cond_1

    invoke-virtual/range {p1 .. p1}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    invoke-virtual {v8, v0}, Lh9/bf;->J(I)Z

    move-result v0

    const/16 v1, 0x10

    if-eqz v0, :cond_0

    const/16 v1, 0x20

    :cond_0
    or-int/2addr v3, v1

    :cond_1
    move/from16 v0, p2

    invoke-static {v8, v0, v4, v3}, Lg51/d;->B8(Ljava/lang/Object;III)I

    move-result v0

    move-object/from16 v1, p3

    invoke-static {v8, v1, v4, v0}, Lg51/d;->BT(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p4

    invoke-static {v8, v1, v4, v0}, Lg51/d;->HJ(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p5

    invoke-static {v8, v1, v4, v0}, Lg51/d;->HM(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p6

    invoke-static {v8, v1, v4, v0}, Lg51/d;->GQ(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p7

    invoke-static {v8, v1, v4, v0}, Lg51/d;->HT(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p8

    invoke-static {v8, v1, v4, v0}, Lg51/d;->F9(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p9

    invoke-static {v8, v1, v4, v0}, Lg51/d;->H1(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v4

    move-object/from16 v0, p10

    move/from16 v3, p30

    invoke-static {v8, v0, v3, v3}, Lg51/d;->G5(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p11

    invoke-static {v8, v1, v3, v0}, Lg51/d;->G7(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v7, p12

    invoke-static {v8, v7, v3, v0}, Lg51/d;->GB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move/from16 v1, p13

    invoke-static {v8, v1, v3, v0}, Lg51/d;->BV(Ljava/lang/Object;ZII)I

    move-result v0

    move-object/from16 v1, p14

    invoke-static {v8, v1, v3, v0}, Lg51/d;->GJ(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p15

    invoke-static {v8, v1, v3, v0}, Lg51/d;->GM(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p16

    invoke-static {v8, v1, v3, v0}, Lg51/d;->GQ(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p17

    invoke-static {v8, v1, v3, v0}, Lg51/d;->GT(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p18

    invoke-static {v8, v1, v3, v0}, Lg51/d;->GX(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p19

    invoke-static {v8, v1, v3, v0}, Lg51/d;->H1(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v5

    move-object/from16 v0, p20

    move/from16 v3, p31

    invoke-static {v8, v0, v3, v3}, Lg51/d;->G5(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v14, p21

    invoke-static {v8, v14, v3, v0}, Lg51/d;->G7(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p22

    invoke-static {v8, v1, v3, v0}, Lg51/d;->GB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v10, p23

    invoke-static {v8, v10, v3, v0}, Lg51/d;->GF(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v15, p24

    invoke-static {v8, v15, v3, v0}, Lg51/d;->GJ(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p25

    invoke-static {v8, v1, v3, v0}, Lg51/d;->GM(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v13, p26

    invoke-static {v8, v13, v3, v0}, Lg51/d;->GQ(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p27

    invoke-static {v8, v1, v3, v0}, Lg51/d;->HT(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v3

    const v1, 0x12492493

    and-int v0, v4, v1

    const v2, 0x12492492

    if-ne v0, v2, :cond_2

    and-int/2addr v5, v1

    if-ne v5, v2, :cond_2

    const v0, 0x492493

    and-int/2addr v0, v3

    const/4 v1, 0x0

    const v2, 0x492492

    if-eq v0, v2, :cond_3

    :cond_2
    const/4 v1, 0x1

    :cond_3
    and-int/lit8 v0, v4, 0x1

    invoke-virtual {v8, v1, v0}, Lh9/bf;->C1(ZI)Z

    move-result v0

    move/from16 p28, p29

    if-eqz v0, :cond_c

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v9

    sget-object v11, Lh9/l;->B:Lh9/bs;

    if-ne v9, v11, :cond_4

    invoke-static {v8}, Ld37/b5;->M(Lh9/bf;)Ljava/lang/Object;

    move-result-object v9

    :cond_4
    invoke-static {v10, v8}, Lh9/j;->BS(Ljava/lang/Object;Lh9/m;)Lh9/c6;

    move-result-object v0

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual {v8, v9}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v1, v2

    new-instance v2, Ld72/s1;

    invoke-direct {v2, v9, v0}, Ld72/s1;-><init>(Ljava/lang/Object;Lh9/c6;)V

    invoke-static {v8, v1, v2}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/g;

    invoke-static {v9, v0, v8}, Lh9/j;->J(Ljava/lang/Object;Lp69/g;Lh9/m;)V

    iget-object v0, v6, Ll08/j;->CG:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ll51/b;

    iget-object v10, v0, Ll51/b;->B:Ll39/b;

    iget-object v12, v10, Ll39/b;->B:Ljava/lang/Object;

    iget-object v4, v10, Ll39/b;->D:Ljava/lang/String;

    instance-of v0, v12, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination$ViewArtifact;

    if-eqz v0, :cond_5

    check-cast v12, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination$ViewArtifact;

    goto :goto_0

    :cond_5
    const/4 v12, 0x0

    :goto_0
    if-nez v12, :cond_6

    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v3

    if-eqz v3, :cond_d

    new-instance v43, Le00/bt;

    move/from16 p29, p30

    move/from16 p30, p31

    const/16 p31, 0x0

    invoke-direct/range {v43 .. v75}, Le00/bt;-><init>(Ll08/j;Le92/g;ILd98/bg6;Ll08/j;Ll08/j;Lp69/b;Lh99/f;Ld77/d;Lp69/j;Lp69/g;Lp69/b;Lp69/j;ZLp69/j;Lp69/g;Lp69/b;Lp69/g;Lp69/b;Lp69/g;Lp69/b;Lp69/j;Lp69/b;Lp69/g;Lp69/g;Lp69/b;Lp69/g;Lc68/b1;IIIB)V

    :goto_1
    move-object/from16 v0, v43

    iput-object v0, v3, Lh9/ct;->F:Lp69/j;

    return-void

    :cond_6
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    const/4 v2, 0x0

    if-eqz v0, :cond_b

    const/4 v1, 0x2

    const/16 v5, 0x20

    if-eq v0, v1, :cond_8

    const/4 v1, 0x3

    if-eq v0, v1, :cond_7

    const v0, -0x59464697

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-static {v3, v5}, Lg51/r;->D(II)Z

    move-result v0

    invoke-virtual {v8, v9}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v1, Ld98/zr;

    const/16 v3, 0x13

    invoke-direct {v1, v14, v9, v3}, Ld98/zr;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/g;

    invoke-static {v9, v0, v8}, Lh9/j;->J(Ljava/lang/Object;Lp69/g;Lh9/m;)V

    invoke-virtual {v8, v2}, Lh9/bf;->Z(Z)V

    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v3

    if-eqz v3, :cond_d

    new-instance v43, Le00/bt;

    move/from16 p29, p30

    move/from16 p30, p31

    const/16 p31, 0x2

    invoke-direct/range {v43 .. v75}, Le00/bt;-><init>(Ll08/j;Le92/g;ILd98/bg6;Ll08/j;Ll08/j;Lp69/b;Lh99/f;Ld77/d;Lp69/j;Lp69/g;Lp69/b;Lp69/j;ZLp69/j;Lp69/g;Lp69/b;Lp69/g;Lp69/b;Lp69/g;Lp69/b;Lp69/j;Lp69/b;Lp69/g;Lp69/g;Lp69/b;Lp69/g;Lc68/b1;IIIB)V

    goto :goto_1

    :cond_7
    const v0, -0x5947d9f9

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v2}, Lh9/bf;->Z(Z)V

    const/4 v14, 0x0

    goto :goto_2

    :cond_8
    const v0, -0x5948887e

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v2}, Lh9/bf;->Z(Z)V

    const/4 v14, 0x1

    :goto_2
    const/16 v0, 0x4000

    invoke-static {v3, v0}, Lg51/r;->D(II)Z

    move-result v0

    invoke-virtual {v8, v9}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v1, Ld98/zr;

    const/16 v6, 0x14

    invoke-direct {v1, v15, v9, v6}, Ld98/zr;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/g;

    invoke-static {v9, v0, v8}, Lh9/j;->J(Ljava/lang/Object;Lp69/g;Lh9/m;)V

    invoke-static {v12, v4, v8}, Lh05/k;->CH(Lg32/j;Ljava/lang/Object;Lh9/m;)Li36/cb;

    move-result-object v42

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v11, :cond_9

    const/4 v0, 0x1

    new-array v1, v0, [Ljava/lang/String;

    aput-object v4, v1, v2

    invoke-virtual {v8, v1}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_9
    check-cast v1, [Ljava/lang/String;

    invoke-virtual {v8, v1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v10}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v0, v2

    invoke-static {v3, v5}, Lg51/r;->D(II)Z

    move-result v2

    or-int/2addr v0, v2

    invoke-virtual {v8, v9}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v2

    or-int v6, v0, v2

    new-instance v0, Ld71/rk;

    move-object v2, v10

    move-object/from16 v3, p21

    move-object v4, v9

    const/16 v5, 0x1c

    invoke-direct/range {v0 .. v5}, Ld71/rk;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v8, v6, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/b;

    invoke-static {v0, v8}, Lh9/j;->R(Lp69/b;Lh9/m;)V

    invoke-static {v7, v8}, Lh9/j;->BS(Ljava/lang/Object;Lh9/m;)Lh9/c6;

    move-result-object v32

    invoke-static {v13, v8}, Lh9/j;->BS(Ljava/lang/Object;Lh9/m;)Lh9/c6;

    move-result-object v41

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v11, :cond_a

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v0}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v0

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_a
    check-cast v0, Lh9/c6;

    new-instance v11, Le00/bx;

    move-object/from16 v13, p3

    move-object/from16 v15, p14

    move-object/from16 v16, p19

    move-object/from16 v17, p27

    move-object/from16 v18, p0

    move-object/from16 v19, p16

    move-object/from16 v20, p17

    move-object/from16 v21, p25

    move-object/from16 v22, v10

    move/from16 v23, p13

    move/from16 v24, p2

    move-object/from16 v25, p9

    move-object/from16 v26, v0

    move-object/from16 v27, p20

    move-object/from16 v28, p22

    move-object/from16 v29, p15

    move-object/from16 v30, p4

    move-object/from16 v31, p11

    move-object/from16 v33, p6

    move-object/from16 v34, p5

    move-object/from16 v35, p18

    move-object/from16 v36, p7

    move-object/from16 v37, p8

    move-object/from16 v38, p21

    move-object/from16 v39, v9

    move-object/from16 v40, p10

    invoke-direct/range {v11 .. v42}, Le00/bx;-><init>(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination$ViewArtifact;Ld98/bg6;ZLp69/j;Lp69/g;Lc68/b1;Ll08/j;Lp69/b;Lp69/g;Lp69/b;Ll39/b;ZILp69/j;Lh9/c6;Lp69/b;Lp69/b;Lp69/g;Ll08/j;Lp69/b;Lh9/c6;Lp69/b;Ll08/j;Lp69/b;Lh99/f;Ld77/d;Lp69/j;Ljava/lang/Object;Lp69/g;Lh9/c6;Li36/cb;)V

    const v0, 0x1fd325a7

    invoke-static {v0, v11, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v0

    const/16 v1, 0x30

    invoke-static {v10, v0, v8, v1}, Ll01/b;->F(Ll39/b;Li9/d;Lh9/m;I)V

    goto :goto_3

    :cond_b
    const v0, -0x5947304d

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v2}, Lh9/bf;->Z(Z)V

    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v3

    if-eqz v3, :cond_d

    new-instance v43, Le00/bt;

    move/from16 p29, p30

    move/from16 p30, p31

    const/16 p31, 0x1

    invoke-direct/range {v43 .. v75}, Le00/bt;-><init>(Ll08/j;Le92/g;ILd98/bg6;Ll08/j;Ll08/j;Lp69/b;Lh99/f;Ld77/d;Lp69/j;Lp69/g;Lp69/b;Lp69/j;ZLp69/j;Lp69/g;Lp69/b;Lp69/g;Lp69/b;Lp69/g;Lp69/b;Lp69/j;Lp69/b;Lp69/g;Lp69/g;Lp69/b;Lp69/g;Lc68/b1;IIIB)V

    goto/16 :goto_1

    :cond_c
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_3
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v3

    if-eqz v3, :cond_d

    new-instance v43, Le00/bt;

    move/from16 p29, p30

    move/from16 p30, p31

    const/16 p31, 0x3

    invoke-direct/range {v43 .. v75}, Le00/bt;-><init>(Ll08/j;Le92/g;ILd98/bg6;Ll08/j;Ll08/j;Lp69/b;Lh99/f;Ld77/d;Lp69/j;Lp69/g;Lp69/b;Lp69/j;ZLp69/j;Lp69/g;Lp69/b;Lp69/g;Lp69/b;Lp69/g;Lp69/b;Lp69/j;Lp69/b;Lp69/g;Lp69/g;Lp69/b;Lp69/g;Lc68/b1;IIIB)V

    goto/16 :goto_1

    :cond_d
    return-void
.end method

.method public static final C(Ljava/lang/String;Lp69/b;Lp69/b;Lp69/g;Lp69/b;Lh9/m;I)V
    .locals 10

    .line 1
    check-cast p5, Lh9/bf;

    .line 2
    .line 3
    const v0, -0x358507

    .line 4
    .line 5
    .line 6
    invoke-virtual {p5, v0}, Lh9/bf;->CG(I)Lh9/m;

    .line 7
    .line 8
    .line 9
    and-int/lit8 v0, p6, 0x6

    .line 10
    .line 11
    move/from16 v8, p6

    .line 12
    .line 13
    if-nez v0, :cond_1

    .line 14
    .line 15
    invoke-virtual {p5, p0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    const/4 v8, 0x2

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    const/4 v8, 0x4

    .line 23
    :cond_0
    or-int v8, v8, p6

    .line 24
    .line 25
    :cond_1
    and-int/lit8 v0, p6, 0x30

    .line 26
    .line 27
    if-nez v0, :cond_3

    .line 28
    .line 29
    invoke-virtual {p5, p1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    const/16 v1, 0x10

    .line 34
    .line 35
    if-eqz v0, :cond_2

    .line 36
    .line 37
    const/16 v1, 0x20

    .line 38
    .line 39
    :cond_2
    or-int/2addr v8, v1

    .line 40
    :cond_3
    move/from16 v3, p6

    .line 41
    .line 42
    and-int/lit16 v0, v3, 0x180

    .line 43
    .line 44
    if-nez v0, :cond_5

    .line 45
    .line 46
    invoke-virtual {p5, p2}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    const/16 v1, 0x80

    .line 51
    .line 52
    if-eqz v0, :cond_4

    .line 53
    .line 54
    const/16 v1, 0x100

    .line 55
    .line 56
    :cond_4
    or-int/2addr v8, v1

    .line 57
    :cond_5
    and-int/lit16 v0, v3, 0xc00

    .line 58
    .line 59
    if-nez v0, :cond_7

    .line 60
    .line 61
    invoke-virtual {p5, p3}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    const/16 v1, 0x400

    .line 66
    .line 67
    if-eqz v0, :cond_6

    .line 68
    .line 69
    const/16 v1, 0x800

    .line 70
    .line 71
    :cond_6
    or-int/2addr v8, v1

    .line 72
    :cond_7
    and-int/lit16 v0, v3, 0x6000

    .line 73
    .line 74
    if-nez v0, :cond_9

    .line 75
    .line 76
    invoke-virtual {p5, p4}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    move-result v0

    .line 80
    const/16 v1, 0x2000

    .line 81
    .line 82
    if-eqz v0, :cond_8

    .line 83
    .line 84
    const/16 v1, 0x4000

    .line 85
    .line 86
    :cond_8
    or-int/2addr v8, v1

    .line 87
    :cond_9
    and-int/lit16 v0, v8, 0x2493

    .line 88
    .line 89
    const/4 v1, 0x0

    .line 90
    const/16 v2, 0x2492

    .line 91
    .line 92
    if-eq v0, v2, :cond_a

    .line 93
    .line 94
    const/4 v1, 0x1

    .line 95
    :cond_a
    and-int/lit8 v0, v8, 0x1

    .line 96
    .line 97
    invoke-virtual {p5, v1, v0}, Lh9/bf;->C1(ZI)Z

    .line 98
    .line 99
    .line 100
    move-result v0

    .line 101
    if-eqz v0, :cond_13

    .line 102
    .line 103
    sget-object v0, Ld68/hf;->B:Lh9/b7;

    .line 104
    .line 105
    invoke-virtual {p5, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    check-cast v0, Ld68/hc;

    .line 110
    .line 111
    if-eqz v0, :cond_12

    .line 112
    .line 113
    iget-object v0, v0, Ld68/hc;->D:Lj4/x;

    .line 114
    .line 115
    new-instance v1, Lk32/bp;

    .line 116
    .line 117
    invoke-direct {v1, p0}, Lk32/bp;-><init>(Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    move-object v2, p1

    .line 121
    move-object v3, p2

    .line 122
    move-object v4, p3

    .line 123
    move-object v5, p4

    .line 124
    filled-new-array/range {v0 .. v5}, [Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object v9

    .line 128
    and-int/lit8 v1, v8, 0xe

    .line 129
    .line 130
    const/4 v3, 0x0

    .line 131
    const/4 v4, 0x4

    .line 132
    if-ne v1, v4, :cond_b

    .line 133
    .line 134
    const/4 v3, 0x1

    .line 135
    :cond_b
    and-int/lit8 v1, v8, 0x70

    .line 136
    .line 137
    const/4 v4, 0x0

    .line 138
    const/16 v5, 0x20

    .line 139
    .line 140
    if-ne v1, v5, :cond_c

    .line 141
    .line 142
    const/4 v4, 0x1

    .line 143
    :cond_c
    or-int/2addr v3, v4

    .line 144
    and-int/lit16 v1, v8, 0x380

    .line 145
    .line 146
    const/4 v4, 0x0

    .line 147
    const/16 v5, 0x100

    .line 148
    .line 149
    if-ne v1, v5, :cond_d

    .line 150
    .line 151
    const/4 v4, 0x1

    .line 152
    :cond_d
    or-int/2addr v3, v4

    .line 153
    and-int/lit16 v1, v8, 0x1c00

    .line 154
    .line 155
    const/4 v4, 0x0

    .line 156
    const/16 v5, 0x800

    .line 157
    .line 158
    if-ne v1, v5, :cond_e

    .line 159
    .line 160
    const/4 v4, 0x1

    .line 161
    :cond_e
    or-int/2addr v3, v4

    .line 162
    const v1, 0xe000

    .line 163
    .line 164
    .line 165
    and-int/2addr v8, v1

    .line 166
    const/4 v1, 0x0

    .line 167
    const/16 v4, 0x4000

    .line 168
    .line 169
    if-ne v8, v4, :cond_f

    .line 170
    .line 171
    const/4 v1, 0x1

    .line 172
    :cond_f
    or-int/2addr v1, v3

    .line 173
    invoke-virtual {p5, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 174
    .line 175
    .line 176
    move-result v3

    .line 177
    or-int/2addr v1, v3

    .line 178
    invoke-virtual {p5}, Lh9/bf;->BV()Ljava/lang/Object;

    .line 179
    .line 180
    .line 181
    move-result-object v8

    .line 182
    if-nez v1, :cond_10

    .line 183
    .line 184
    sget-object v1, Lh9/l;->B:Lh9/bs;

    .line 185
    .line 186
    if-ne v8, v1, :cond_11

    .line 187
    .line 188
    :cond_10
    new-instance v8, Ld48/d4;

    .line 189
    .line 190
    move-object v1, p0

    .line 191
    move-object v3, p3

    .line 192
    move-object v4, p4

    .line 193
    move-object v5, v0

    .line 194
    move-object v0, v8

    .line 195
    move-object v6, p2

    .line 196
    const/4 v7, 0x3

    .line 197
    invoke-direct/range {v0 .. v7}, Ld48/d4;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 198
    .line 199
    .line 200
    invoke-virtual {p5, v8}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    .line 201
    .line 202
    .line 203
    :cond_11
    check-cast v8, Lp69/g;

    .line 204
    .line 205
    invoke-static {v9, v8, p5}, Lh9/j;->K([Ljava/lang/Object;Lp69/g;Lh9/m;)V

    .line 206
    .line 207
    .line 208
    goto :goto_0

    .line 209
    :cond_12
    invoke-virtual {p5}, Lh9/bf;->B5()Lh9/ct;

    .line 210
    .line 211
    .line 212
    move-result-object v0

    .line 213
    if-eqz v0, :cond_14

    .line 214
    .line 215
    new-instance v9, Le00/bv;

    .line 216
    .line 217
    move p5, v3

    .line 218
    const/16 p6, 0x0

    .line 219
    .line 220
    invoke-direct/range {v9 .. v16}, Le00/bv;-><init>(Ljava/lang/String;Lp69/b;Lp69/b;Lp69/g;Lp69/b;IB)V

    .line 221
    .line 222
    .line 223
    iput-object v9, v0, Lh9/ct;->F:Lp69/j;

    .line 224
    .line 225
    return-void

    .line 226
    :cond_13
    invoke-virtual {p5}, Lh9/bf;->C4()V

    .line 227
    .line 228
    .line 229
    :goto_0
    invoke-virtual {p5}, Lh9/bf;->B5()Lh9/ct;

    .line 230
    .line 231
    .line 232
    move-result-object v0

    .line 233
    if-eqz v0, :cond_14

    .line 234
    .line 235
    new-instance v9, Le00/bv;

    .line 236
    .line 237
    move/from16 p5, p6

    .line 238
    .line 239
    const/16 p6, 0x1

    .line 240
    .line 241
    invoke-direct/range {v9 .. v16}, Le00/bv;-><init>(Ljava/lang/String;Lp69/b;Lp69/b;Lp69/g;Lp69/b;IB)V

    .line 242
    .line 243
    .line 244
    iput-object v9, v0, Lh9/ct;->F:Lp69/j;

    .line 245
    .line 246
    :cond_14
    return-void
.end method

.method public static final D(Lp69/b;Lh9/bf;)Lh23/bl;
    .locals 15

    move-object v6, p0

    move-object/from16 p0, p1

    const v0, 0x7f14281a

    invoke-static {v0, p0}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v2

    const v0, -0x42659a8b

    invoke-virtual {p0, v0}, Lh9/bf;->CD(I)V

    sget-object v0, Lj93/b4;->B:Lj93/b3;

    invoke-static/range {p1 .. p1}, Lj93/b4;->B(Lh9/m;)Lj93/x;

    move-result-object v3

    sget-object v0, Lj93/br;->B:Lh9/b7;

    invoke-virtual {p0, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/b;

    invoke-interface {v0}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, v3, Lj93/x;->B:Lj93/s;

    invoke-interface {v0}, Lj93/s;->BW()J

    move-result-wide v4

    goto :goto_0

    :cond_0
    iget-wide v4, v3, Lj93/x;->B3:J

    :goto_0
    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Lh9/bf;->Z(Z)V

    invoke-virtual {p0, v2}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {p0, v4, v5}, Lh9/bf;->K(J)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {p0, v6}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual/range {p1 .. p1}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object p1

    if-nez v0, :cond_1

    sget-object v0, Lh9/l;->B:Lh9/bs;

    move-object/from16 v1, p1

    if-ne v1, v0, :cond_2

    :cond_1
    new-instance p1, Lh23/bl;

    new-instance v0, Lh23/b9;

    sget-object v1, Lg98/d;->F:Lg98/c;

    iget-object v3, v1, Lg98/c;->FR:Lg98/d;

    new-instance v11, Lk3/b1;

    invoke-direct {v11, v4, v5}, Lk3/b1;-><init>(J)V

    new-instance v13, Ld55/lg;

    const/16 v1, 0x11

    invoke-direct {v13, v6, v1}, Ld55/lg;-><init>(Lp69/b;B)V

    const-string v1, "waiting-ask"

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v12, 0x0

    const/16 v14, 0xbf8

    invoke-direct/range {v0 .. v14}, Lh23/b9;-><init>(Ljava/lang/Object;Ljava/lang/String;Lg98/d;Lh23/bf;Lh23/bg;Lh23/bs;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lk3/b1;ZLp69/g;I)V

    move-object/from16 v3, p1

    move-object v5, v0

    const/16 v8, 0x3c

    invoke-direct/range {v3 .. v8}, Lh23/bl;-><init>(Ljava/lang/Integer;Lh23/b9;Ljava/util/List;Lj6/w;I)V

    invoke-virtual/range {p0 .. p1}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_2
    check-cast p1, Lh23/bl;

    return-object p1
.end method
