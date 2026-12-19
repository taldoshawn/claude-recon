.class public abstract Lcom/anthropic/claude/chat/bottomsheet/ck;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final B:Ld99/c;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Ld99/c;

    const/16 v1, 0x1c

    invoke-direct {v0, v1}, Ld99/c;-><init>(B)V

    sput-object v0, Lcom/anthropic/claude/chat/bottomsheet/ck;->B:Ld99/c;

    return-void
.end method

.method public static final B(Ljava/util/List;Lp69/b;Le00/gj;Ljava/lang/String;Lp69/j;Le65/c6;ZLp69/g;Lp69/g;Lp69/g;Lp69/b;Lp69/b;Lp69/g;Lp69/b;Lp25/bd;Lp23/b8;ZLp69/j;Lp69/b;Le00/l8;Le00/lf;Lcom/anthropic/claude/chat/bottomsheet/fc;Lh9/m;IIII)V
    .locals 68

    move-object/from16 v8, p22

    check-cast v8, Lh9/bf;

    const v0, -0x30c7bac2    # -3.0915456E9f

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    move-object/from16 v0, p0

    move/from16 v3, p23

    invoke-static {v8, v0, v3, v3}, Lg51/d;->H4(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p1

    invoke-static {v8, v1, v3, v0}, Lg51/d;->G7(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p2

    invoke-static {v8, v1, v3, v0}, Lg51/d;->HB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p3

    invoke-static {v8, v1, v3, v0}, Lg51/d;->BT(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p4

    invoke-static {v8, v1, v3, v0}, Lg51/d;->GJ(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p5

    move/from16 v13, p26

    invoke-static {v8, v1, v3, v13, v0}, Lg51/d;->D5(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v0

    move/from16 v1, p6

    invoke-static {v8, v1, v3, v13, v0}, Lg51/d;->DN(Ljava/lang/Object;ZIII)I

    move-result v0

    move-object/from16 v1, p7

    invoke-static {v8, v1, v3, v13, v0}, Lg51/d;->GW(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v0

    move-object/from16 v1, p8

    invoke-static {v8, v1, v3, v13, v0}, Lg51/d;->H0(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v0

    move-object/from16 v1, p9

    invoke-static {v8, v1, v3, v13, v0}, Lg51/d;->H3(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v66

    and-int/lit16 v3, v13, 0x400

    if-eqz v3, :cond_0

    or-int/lit8 v15, p24, 0x6

    goto :goto_0

    :cond_0
    and-int/lit8 v0, p24, 0x6

    move/from16 v15, p24

    if-nez v0, :cond_2

    move-object/from16 v0, p10

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/4 v15, 0x2

    if-eqz v0, :cond_1

    const/4 v15, 0x4

    :cond_1
    or-int v15, p24, v15

    :cond_2
    :goto_0
    and-int/lit16 v4, v13, 0x800

    if-eqz v4, :cond_3

    or-int/lit8 v15, v15, 0x30

    goto :goto_1

    :cond_3
    and-int/lit8 v0, p24, 0x30

    if-nez v0, :cond_5

    move-object/from16 v0, p11

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x10

    if-eqz v0, :cond_4

    const/16 v1, 0x20

    :cond_4
    or-int/2addr v15, v1

    :cond_5
    :goto_1
    and-int/lit16 v5, v13, 0x1000

    move/from16 v7, p24

    if-eqz v5, :cond_6

    or-int/lit16 v15, v15, 0x180

    goto :goto_2

    :cond_6
    and-int/lit16 v0, v7, 0x180

    if-nez v0, :cond_8

    move-object/from16 v0, p12

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x80

    if-eqz v0, :cond_7

    const/16 v1, 0x100

    :cond_7
    or-int/2addr v15, v1

    :cond_8
    :goto_2
    and-int/lit16 v6, v13, 0x2000

    if-eqz v6, :cond_9

    or-int/lit16 v15, v15, 0xc00

    goto :goto_3

    :cond_9
    and-int/lit16 v0, v7, 0xc00

    if-nez v0, :cond_b

    move-object/from16 v0, p13

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x400

    if-eqz v0, :cond_a

    const/16 v1, 0x800

    :cond_a
    or-int/2addr v15, v1

    :cond_b
    :goto_3
    and-int/lit16 v0, v7, 0x6000

    if-nez v0, :cond_e

    and-int/lit16 v0, v13, 0x4000

    const/16 v1, 0x2000

    if-nez v0, :cond_d

    const v0, 0x8000

    and-int/2addr v0, v7

    move-object/from16 v2, p14

    if-nez v0, :cond_c

    invoke-virtual {v8, v2}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_4

    :cond_c
    invoke-virtual {v8, v2}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    :goto_4
    if-eqz v0, :cond_d

    const/16 v1, 0x4000

    :cond_d
    or-int/2addr v15, v1

    :cond_e
    const/high16 v0, 0x30000

    and-int/2addr v0, v7

    if-nez v0, :cond_10

    invoke-virtual/range {p15 .. p15}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    invoke-virtual {v8, v0}, Lh9/bf;->J(I)Z

    move-result v0

    const/high16 v1, 0x10000

    if-eqz v0, :cond_f

    const/high16 v1, 0x20000

    :cond_f
    or-int/2addr v15, v1

    :cond_10
    const/high16 v7, 0x10000

    and-int/2addr v7, v13

    const/high16 v0, 0x180000

    if-eqz v7, :cond_11

    or-int/2addr v15, v0

    goto :goto_5

    :cond_11
    and-int v0, p24, v0

    if-nez v0, :cond_13

    move/from16 v0, p16

    invoke-virtual {v8, v0}, Lh9/bf;->M(Z)Z

    move-result v0

    const/high16 v1, 0x80000

    if-eqz v0, :cond_12

    const/high16 v1, 0x100000

    :cond_12
    or-int/2addr v15, v1

    :cond_13
    :goto_5
    const/high16 v9, 0x20000

    and-int/2addr v9, v13

    const/high16 v0, 0xc00000

    if-eqz v9, :cond_14

    or-int/2addr v15, v0

    goto :goto_6

    :cond_14
    and-int v0, p24, v0

    if-nez v0, :cond_16

    move-object/from16 v0, p17

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x400000

    if-eqz v0, :cond_15

    const/high16 v1, 0x800000

    :cond_15
    or-int/2addr v15, v1

    :cond_16
    :goto_6
    const/high16 v10, 0x40000

    and-int/2addr v10, v13

    const/high16 v0, 0x6000000

    if-eqz v10, :cond_17

    or-int/2addr v15, v0

    goto :goto_7

    :cond_17
    and-int v0, p24, v0

    if-nez v0, :cond_19

    move-object/from16 v0, p18

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x2000000

    if-eqz v0, :cond_18

    const/high16 v1, 0x4000000

    :cond_18
    or-int/2addr v15, v1

    :cond_19
    :goto_7
    const/high16 v11, 0x80000

    and-int/2addr v11, v13

    const/high16 v0, 0x30000000

    const/high16 v39, 0x40000000    # 2.0f

    if-eqz v11, :cond_1b

    :cond_1a
    :goto_8
    or-int/2addr v15, v0

    goto :goto_a

    :cond_1b
    and-int v0, p24, v0

    if-nez v0, :cond_1d

    and-int v0, p24, v39

    move-object/from16 v1, p19

    if-nez v0, :cond_1c

    invoke-virtual {v8, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    goto :goto_9

    :cond_1c
    invoke-virtual {v8, v1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    :goto_9
    const/high16 v0, 0x10000000

    if-eqz v1, :cond_1a

    const/high16 v0, 0x20000000

    goto :goto_8

    :cond_1d
    :goto_a
    const/high16 v14, 0x100000

    and-int/2addr v14, v13

    if-eqz v14, :cond_1e

    or-int/lit8 v36, p25, 0x6

    goto :goto_b

    :cond_1e
    and-int/lit8 v0, p25, 0x6

    move/from16 v36, p25

    if-nez v0, :cond_20

    move-object/from16 v0, p20

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x2

    if-eqz v0, :cond_1f

    const/4 v1, 0x4

    :cond_1f
    or-int v36, p25, v1

    :cond_20
    :goto_b
    const/high16 v2, 0x200000

    and-int v16, p26, v2

    if-eqz v16, :cond_21

    or-int/lit8 v36, v36, 0x30

    goto :goto_c

    :cond_21
    and-int/lit8 v0, p25, 0x30

    if-nez v0, :cond_23

    move-object/from16 v0, p21

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x10

    if-eqz v0, :cond_22

    const/16 v1, 0x20

    :cond_22
    or-int v36, v36, v1

    :cond_23
    :goto_c
    const v1, 0x12492493

    and-int v0, v66, v1

    const v12, 0x12492492

    if-ne v0, v12, :cond_24

    and-int v0, v15, v1

    if-ne v0, v12, :cond_24

    and-int/lit8 v0, v36, 0x13

    const/4 v1, 0x0

    const/16 v2, 0x12

    if-eq v0, v2, :cond_25

    :cond_24
    const/4 v1, 0x1

    :cond_25
    and-int/lit8 v0, v66, 0x1

    invoke-virtual {v8, v1, v0}, Lh9/bf;->C1(ZI)Z

    move-result v0

    if-eqz v0, :cond_8f

    invoke-virtual {v8}, Lh9/bf;->C6()V

    and-int/lit8 v0, p23, 0x1

    const v1, -0xe001

    const/4 v12, 0x0

    if-eqz v0, :cond_26

    invoke-virtual {v8}, Lh9/bf;->BC()Z

    move-result v0

    if-nez v0, :cond_26

    invoke-virtual {v8}, Lh9/bf;->C4()V

    and-int/lit16 v0, v13, 0x4000

    if-eqz v0, :cond_34

    and-int/2addr v15, v1

    goto/16 :goto_d

    :cond_26
    and-int/lit8 v0, p26, 0x20

    if-eqz v0, :cond_27

    const/16 p5, 0x0

    :cond_27
    and-int/lit8 v0, p26, 0x40

    if-eqz v0, :cond_28

    const/16 p6, 0x0

    :cond_28
    and-int/lit16 v0, v13, 0x200

    if-eqz v0, :cond_29

    new-instance v0, Ld99/c;

    const/16 v2, 0x19

    invoke-direct {v0, v2}, Ld99/c;-><init>(B)V

    invoke-static {v8, v12, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object p9

    check-cast p9, Lp69/g;

    :cond_29
    if-eqz v3, :cond_2a

    new-instance v0, Ld98/cj1;

    const/16 v2, 0x1c

    invoke-direct {v0, v2}, Ld98/cj1;-><init>(B)V

    invoke-static {v8, v12, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object p10

    check-cast p10, Lp69/b;

    :cond_2a
    if-eqz v4, :cond_2b

    new-instance v0, Ld98/cj1;

    const/16 v2, 0x1d

    invoke-direct {v0, v2}, Ld98/cj1;-><init>(B)V

    invoke-static {v8, v12, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object p11

    check-cast p11, Lp69/b;

    :cond_2b
    if-eqz v5, :cond_2c

    new-instance v0, Ld99/c;

    const/16 v2, 0x1a

    invoke-direct {v0, v2}, Ld99/c;-><init>(B)V

    invoke-static {v8, v12, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object p12

    check-cast p12, Lp69/g;

    :cond_2c
    if-eqz v6, :cond_2d

    new-instance v0, Le00/fw;

    invoke-direct {v0, v12}, Le00/fw;-><init>(B)V

    invoke-static {v8, v12, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object p13

    check-cast p13, Lp69/b;

    :cond_2d
    and-int/lit16 v0, v13, 0x4000

    if-eqz v0, :cond_2e

    sget-object v0, Lp25/bf;->C:Lh9/b7;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object p14

    check-cast p14, Lp25/bd;

    and-int/2addr v15, v1

    :cond_2e
    if-eqz v7, :cond_2f

    const/16 p16, 0x0

    :cond_2f
    if-eqz v9, :cond_30

    sget-object p17, Le00/h2;->B:Li9/d;

    if-nez p17, :cond_30

    new-instance v0, Le00/h1;

    const/4 v1, 0x3

    invoke-direct {v0, v1}, Le00/h1;-><init>(B)V

    new-instance p17, Li9/d;

    move-object/from16 v1, p17

    const v2, 0x7d6b0a28

    invoke-direct {v1, v2, v0, v12}, Li9/d;-><init>(ILjava/lang/Object;Z)V

    sput-object p17, Le00/h2;->B:Li9/d;

    :cond_30
    if-eqz v10, :cond_31

    const/16 p18, 0x0

    :cond_31
    if-eqz v11, :cond_32

    const/16 p19, 0x0

    :cond_32
    if-eqz v14, :cond_33

    const/16 p20, 0x0

    :cond_33
    if-eqz v16, :cond_34

    const/16 p21, 0x0

    :cond_34
    :goto_d
    invoke-virtual {v8}, Lh9/bf;->B0()V

    move-object/from16 v4, p21

    const/4 v0, 0x0

    if-eqz p21, :cond_35

    iget-object v0, v4, Lcom/anthropic/claude/chat/bottomsheet/fc;->B:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination;

    :cond_35
    const/16 v37, 0x1

    if-eqz v0, :cond_36

    const/16 v37, 0x0

    :cond_36
    const/4 v0, 0x0

    if-eqz p21, :cond_37

    iget-object v0, v4, Lcom/anthropic/claude/chat/bottomsheet/fc;->B:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination;

    :cond_37
    sget-object v3, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$SessionDetails;->INSTANCE:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$SessionDetails;

    invoke-static {v0, v3}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v40

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v65

    sget-object v9, Lh9/l;->B:Lh9/bs;

    move-object/from16 v0, v65

    if-ne v0, v9, :cond_38

    invoke-static {v8}, Lh0/ct;->B0(Lh9/bf;)Lm3/cf;

    move-result-object v65

    :cond_38
    check-cast v65, Lm3/cf;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v9, :cond_39

    invoke-static {v8}, Lh0/ct;->B0(Lh9/bf;)Lm3/cf;

    move-result-object v2

    :cond_39
    check-cast v2, Lm3/cf;

    sget-object v0, Lh14/h8;->B:Lh9/b7;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lp69/b;

    sget-object v11, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$Dismissed;->INSTANCE:Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$Dismissed;

    if-eqz v40, :cond_3a

    sget-object v23, Lh14/g1;->G:Lh14/h9;

    goto :goto_e

    :cond_3a
    sget-object v23, Lh14/h9;->CF:Lh14/h9;

    :goto_e
    move/from16 v13, v66

    and-int/lit16 v0, v13, 0x380

    move-object/from16 v6, p2

    move/from16 v38, v0

    const/16 v1, 0x100

    if-eq v0, v1, :cond_3b

    and-int/lit16 v0, v13, 0x200

    const/4 v1, 0x0

    if-eqz v0, :cond_3c

    invoke-virtual {v8, v6}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3c

    :cond_3b
    const/4 v1, 0x1

    :cond_3c
    invoke-virtual {v8, v2}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    or-int/2addr v0, v1

    new-instance v1, Le00/fg;

    const/4 v7, 0x1

    invoke-direct {v1, v6, v2, v7}, Le00/fg;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v26

    check-cast v26, Lp69/g;

    if-nez v37, :cond_3d

    iget-object v0, v4, Lcom/anthropic/claude/chat/bottomsheet/fc;->B:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination;

    invoke-static {v0, v3}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    const/16 v27, 0x0

    if-eqz v0, :cond_3e

    :cond_3d
    const/16 v27, 0x1

    :cond_3e
    new-instance v0, Ld65/b1;

    move-object/from16 v1, v65

    move-object v3, v4

    move-object/from16 v4, p19

    const/16 v6, 0x8

    invoke-direct/range {v0 .. v6}, Ld65/b1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    new-instance v14, Le00/fm;

    move-object/from16 v1, p20

    move-object/from16 v3, p1

    invoke-direct {v14, v3, v1, v7}, Le00/fm;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    sget-object v25, Lh14/gz;->CG:Lh14/gz;

    const-class v1, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination;

    invoke-static {v1}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v1

    invoke-static {v1}, Ll01/b;->L(Lp70/h;)Ljava/lang/String;

    move-result-object v16

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v5

    if-ne v5, v9, :cond_3f

    sget-object v5, Le00/bk;->CL:Le00/bk;

    invoke-virtual {v8, v5}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_3f
    check-cast v5, Lp69/b;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v9, :cond_40

    sget-object v3, Le00/bk;->CM:Le00/bk;

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_40
    check-cast v3, Lp69/b;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v9, :cond_41

    new-instance v1, Ld98/bf4;

    const/4 v4, 0x5

    invoke-direct {v1, v11, v4}, Ld98/bf4;-><init>(Ljava/lang/Object;B)V

    invoke-virtual {v8, v1}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_41
    check-cast v1, Lp69/b;

    move-object/from16 v18, v3

    move-object/from16 v20, v11

    move-object/from16 v21, v1

    move-object/from16 v22, v8

    const/16 v17, 0x1

    const/16 v19, 0x0

    invoke-static/range {v16 .. v22}, Lk28/b;->BK(Ljava/lang/Object;ZLp69/b;Lp69/b;Ljava/lang/Object;Lp69/b;Lh9/m;)Ll08/j;

    move-result-object v6

    const/16 v1, 0x8

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v0, v6, v8, v1}, Ld65/b1;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object/from16 v0, v16

    invoke-static {v0, v8}, Lg04/b;->BM(Ljava/lang/String;Lh9/m;)Lh14/b4;

    move-result-object v7

    invoke-virtual {v8, v7}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v6}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v10

    if-nez v0, :cond_42

    if-ne v10, v9, :cond_43

    :cond_42
    new-instance v10, Ld99/bc_;

    const/4 v0, 0x3

    invoke-direct {v10, v7, v6, v11, v0}, Ld99/bc_;-><init>(Lh14/b4;Ll08/j;Ljava/lang/Object;B)V

    invoke-virtual {v8, v10}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_43
    check-cast v10, Lp69/b;

    const v0, -0x28de18e5

    invoke-static {v0, v12, v8}, Le8/l;->M(IZLh9/bf;)Ljava/lang/Object;

    move-result-object v22

    move-object/from16 v0, v22

    if-ne v0, v9, :cond_44

    invoke-static {v12, v8}, Lh0/ct;->M(ILh9/bf;)Lh9/cf;

    move-result-object v22

    :cond_44
    check-cast v22, Lh9/cf;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v9, :cond_45

    invoke-static {v12}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v3

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_45
    check-cast v3, Lh9/c6;

    invoke-virtual {v8, v10}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v12}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v4

    if-nez v0, :cond_46

    if-ne v4, v9, :cond_47

    :cond_46
    new-instance v4, Ld37/b8;

    const/4 v0, 0x5

    invoke-direct {v4, v10, v0}, Ld37/b8;-><init>(Lp69/b;B)V

    invoke-virtual {v8, v4}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_47
    check-cast v4, Lp69/b;

    new-instance v32, Ld38/gf;

    move-object/from16 v0, v32

    const/16 v1, 0x12

    invoke-direct {v0, v10, v14, v1}, Ld38/gf;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    move-object/from16 v19, v3

    move-object/from16 v20, v16

    move-object/from16 v21, v6

    move-object/from16 v28, v5

    move-object/from16 v30, v7

    move-object/from16 v31, v4

    move-object/from16 v33, v8

    const/16 v24, 0x0

    const/16 v29, 0x0

    const/16 v34, 0xe06

    const/16 v35, 0x0

    invoke-static/range {v19 .. v35}, Lg04/b;->J(Lh9/c6;Ljava/lang/String;Ll08/j;Lh9/bm;Lh14/h9;Lp69/g;Lh14/gz;Lp69/g;ZLp69/b;Lp69/b;Lh14/b4;Lp69/b;Lp69/b;Lh9/m;II)V

    invoke-virtual {v8, v6}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v11

    if-nez v0, :cond_48

    if-ne v11, v9, :cond_49

    :cond_48
    new-instance v11, Lh14/h3;

    move-object/from16 v19, v11

    move-object/from16 v20, v6

    move-object/from16 v21, v3

    move-object/from16 v23, v7

    move-object/from16 v24, v10

    invoke-direct/range {v19 .. v24}, Lh14/h3;-><init>(Ll08/j;Lh9/c6;Lh9/cf;Lh14/b4;Lp69/b;)V

    invoke-virtual {v8, v11}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_49
    check-cast v11, Lh14/h3;

    iget-object v14, v2, Lm3/cf;->B:Ljava/lang/Object;

    check-cast v14, Le00/ld;

    move-object/from16 v6, p2

    instance-of v0, v6, Le00/gg;

    if-eqz v0, :cond_51

    const v0, 0x65830f9f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    const/4 v3, 0x0

    if-eqz v14, :cond_4a

    iget v3, v14, Le00/ld;->JZ:I

    :cond_4a
    const/4 v4, 0x0

    if-eqz v14, :cond_4b

    iget-object v0, v14, Le00/ld;->JX:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v4

    :cond_4b
    move/from16 v0, v38

    const/16 v1, 0x100

    if-eq v0, v1, :cond_4c

    and-int/lit16 v0, v13, 0x200

    const/4 v1, 0x0

    if-eqz v0, :cond_4d

    invoke-virtual {v8, v6}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4d

    :cond_4c
    const/4 v1, 0x1

    :cond_4d
    const/4 v0, -0x1

    if-eqz v3, :cond_4e

    invoke-static {v3}, Ld2/fn;->X(I)I

    move-result v0

    :cond_4e
    invoke-virtual {v8, v0}, Lh9/bf;->J(I)Z

    move-result v0

    or-int/2addr v0, v1

    invoke-virtual {v8, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v10

    if-nez v0, :cond_4f

    if-ne v10, v9, :cond_50

    :cond_4f
    move-object v0, v6

    check-cast v0, Le00/gg;

    invoke-static {v0, v14}, Lcom/anthropic/claude/chat/bottomsheet/ck;->J(Le00/gg;Le00/ld;)Le00/gg;

    move-result-object v10

    invoke-virtual {v8, v10}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_50
    check-cast v10, Le00/gg;

    invoke-virtual {v8, v12}, Lh9/bf;->Z(Z)V

    goto :goto_f

    :cond_51
    sget-object v0, Le00/gh;->CH:Le00/gh;

    invoke-virtual {v6, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_8e

    const v0, 0x658535bf

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v12}, Lh9/bf;->Z(Z)V

    const/4 v10, 0x0

    :goto_f
    const/4 v5, 0x1

    if-eqz v10, :cond_52

    iget-boolean v0, v10, Le00/gg;->K4:Z

    const/16 v46, 0x1

    if-eq v0, v5, :cond_53

    :cond_52
    const/16 v46, 0x0

    :cond_53
    const/4 v0, 0x0

    if-eqz v10, :cond_54

    iget-object v0, v10, Le00/gg;->KF:Lp69/j;

    :cond_54
    if-nez v0, :cond_55

    const v0, 0x6587b2b4

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    new-instance v0, Ld81/q;

    const/16 v1, 0x17

    invoke-direct {v0, v1}, Ld81/q;-><init>(B)V

    invoke-static {v8, v12, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    :goto_10
    invoke-virtual {v8, v12}, Lh9/bf;->Z(Z)V

    goto :goto_11

    :cond_55
    const v1, -0x1dc1d510

    invoke-virtual {v8, v1}, Lh9/bf;->CD(I)V

    goto :goto_10

    :goto_11
    const/16 v42, 0x0

    if-eqz v10, :cond_56

    iget-object v1, v10, Le00/gg;->KG:Lp69/g;

    move-object/from16 v42, v1

    :cond_56
    const/16 v2, 0x1b

    if-nez v42, :cond_57

    const v1, 0x6588dffc

    invoke-virtual {v8, v1}, Lh9/bf;->CD(I)V

    new-instance v1, Ld99/c;

    invoke-direct {v1, v2}, Ld99/c;-><init>(B)V

    invoke-static {v8, v12, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v42

    check-cast v42, Lp69/g;

    :goto_12
    invoke-virtual {v8, v12}, Lh9/bf;->Z(Z)V

    goto :goto_13

    :cond_57
    const v1, -0x1dc1cadc

    invoke-virtual {v8, v1}, Lh9/bf;->CD(I)V

    goto :goto_12

    :goto_13
    const/16 v43, 0x0

    if-eqz v10, :cond_58

    iget-object v1, v10, Le00/gg;->KH:Lp69/g;

    move-object/from16 v43, v1

    :cond_58
    if-nez v43, :cond_59

    const v1, 0x6589ef3c

    invoke-virtual {v8, v1}, Lh9/bf;->CD(I)V

    new-instance v1, Ld99/c;

    invoke-direct {v1, v2}, Ld99/c;-><init>(B)V

    invoke-static {v8, v12, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v43

    check-cast v43, Lp69/g;

    :goto_14
    invoke-virtual {v8, v12}, Lh9/bf;->Z(Z)V

    goto :goto_15

    :cond_59
    const v1, -0x1dc1c21c

    invoke-virtual {v8, v1}, Lh9/bf;->CD(I)V

    goto :goto_14

    :goto_15
    const/4 v1, 0x0

    if-eqz v10, :cond_5a

    iget-object v1, v10, Le00/gg;->KJ:Lp69/g;

    :cond_5a
    const/16 v52, 0x1

    if-nez v1, :cond_5b

    const/16 v52, 0x0

    :cond_5b
    const/4 v1, 0x0

    if-eqz v10, :cond_5c

    iget-object v1, v10, Le00/gg;->KR:Le89/sb;

    :cond_5c
    const/16 v56, 0x1

    if-nez v1, :cond_5d

    const/16 v56, 0x0

    :cond_5d
    const/16 v1, 0x4000

    invoke-static {v13, v1}, Lg51/r;->D(II)Z

    move-result v1

    new-instance v2, Ld71/mj;

    move-object/from16 v3, p4

    const/4 v7, 0x4

    invoke-direct {v2, v3, v7}, Ld71/mj;-><init>(Lp69/j;B)V

    invoke-static {v8, v1, v2}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v60

    check-cast v60, Lp69/j;

    move-object/from16 v6, p20

    if-nez p19, :cond_63

    const v1, -0x1dc180ae

    invoke-virtual {v8, v1}, Lh9/bf;->CD(I)V

    if-eqz p16, :cond_62

    const v1, -0x1dc17bd7

    invoke-virtual {v8, v1}, Lh9/bf;->CD(I)V

    if-eqz p16, :cond_61

    if-eqz p20, :cond_5e

    iget-object v1, v6, Le00/lf;->B:Lh14/j5;

    invoke-virtual {v1}, Lh14/j5;->J()Z

    move-result v1

    if-eq v1, v5, :cond_60

    :cond_5e
    if-eqz p21, :cond_61

    move-object/from16 v1, p21

    iget-object v1, v1, Lcom/anthropic/claude/chat/bottomsheet/fc;->G:Ll08/j;

    if-eqz v1, :cond_61

    iget-object v1, v1, Ll08/j;->CG:Lh9/cj;

    invoke-virtual {v1}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ll51/b;

    if-eqz v1, :cond_61

    iget-object v1, v1, Ll51/b;->D:Lj06/j;

    invoke-virtual {v1}, Lp52/b;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_61

    new-instance v5, Lp52/d;

    invoke-direct {v5, v1, v12}, Lp52/d;-><init>(Ljava/lang/Object;B)V

    :cond_5f
    invoke-virtual {v5}, Lp52/d;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_61

    invoke-virtual {v5}, Lp52/d;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ll39/b;

    iget-object v1, v1, Ll39/b;->B:Ljava/lang/Object;

    instance-of v1, v1, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$HostPage;

    if-eqz v1, :cond_5f

    :cond_60
    const/4 v1, 0x1

    goto :goto_16

    :cond_61
    const/4 v1, 0x0

    :goto_16
    invoke-static {v1, v8}, Lk67/bc_;->BD(ZLh9/m;)Z

    move-result v1

    xor-int/lit8 v1, v1, 0x1

    invoke-virtual {v8, v12}, Lh9/bf;->Z(Z)V

    goto :goto_17

    :cond_62
    const v1, 0x659205cc

    invoke-virtual {v8, v1}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v12}, Lh9/bf;->Z(Z)V

    const/4 v1, 0x0

    :goto_17
    invoke-static {v11, v1, v8, v12}, Lcom/anthropic/claude/chat/bottomsheet/ck;->G(Lh14/h3;ZLh9/m;I)V

    :goto_18
    invoke-virtual {v8, v12}, Lh9/bf;->Z(Z)V

    goto :goto_19

    :cond_63
    const v1, 0x65939684

    invoke-virtual {v8, v1}, Lh9/bf;->CD(I)V

    goto :goto_18

    :goto_19
    if-nez p20, :cond_64

    const v1, 0x6593e539

    invoke-virtual {v8, v1}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v12}, Lh9/bf;->Z(Z)V

    goto :goto_1a

    :cond_64
    const v1, 0x6593e53a

    invoke-virtual {v8, v1}, Lh9/bf;->CD(I)V

    iget-object v1, v6, Le00/lf;->B:Lh14/j5;

    move-object/from16 v28, v1

    sget-object v30, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$Viewer;->INSTANCE:Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$Viewer;

    iget-object v1, v6, Le00/lf;->C:Ld98/dk;

    move-object/from16 v31, v1

    shl-int/lit8 v1, v66, 0x6

    and-int/lit16 v1, v1, 0x1c00

    or-int/lit8 v34, v1, 0x30

    move-object/from16 v29, v11

    move-object/from16 v32, p1

    invoke-virtual/range {v28 .. v34}, Lh14/j5;->B(Lh14/h3;Ljava/lang/Object;Lp69/b;Lp69/b;Lh9/m;I)V

    invoke-virtual {v8, v12}, Lh9/bf;->Z(Z)V

    :goto_1a
    const/high16 v1, 0x70000000

    and-int/2addr v1, v15

    move-object/from16 v3, p19

    const/high16 v2, 0x20000000

    if-eq v1, v2, :cond_65

    and-int v1, v15, v39

    const/4 v2, 0x0

    if-eqz v1, :cond_66

    invoke-virtual {v8, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_66

    :cond_65
    const/4 v2, 0x1

    :cond_66
    invoke-virtual {v8, v11}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v2, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v1

    if-nez v2, :cond_67

    if-ne v1, v9, :cond_69

    :cond_67
    if-eqz p19, :cond_68

    iget-object v1, v3, Le00/l8;->B:Ld37/bf;

    goto :goto_1b

    :cond_68
    new-instance v1, Le00/g1;

    invoke-direct {v1, v11, v12}, Le00/g1;-><init>(Lh14/h3;B)V

    :goto_1b
    invoke-virtual {v8, v1}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_69
    check-cast v1, Lp69/b;

    invoke-virtual {v8, v10}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v5

    or-int/2addr v2, v5

    new-instance v5, Le00/cc;

    invoke-direct {v5, v10, v0, v7}, Le00/cc;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v8, v2, v5}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v45

    check-cast v45, Lp69/j;

    const/4 v5, 0x0

    if-eqz v10, :cond_6a

    iget-object v5, v10, Le00/gg;->KD:Le00/lg;

    :cond_6a
    if-nez v5, :cond_6b

    const v2, 0x65a0a6c2

    invoke-virtual {v8, v2}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v12}, Lh9/bf;->Z(Z)V

    const/16 v51, 0x0

    goto :goto_1c

    :cond_6b
    const v2, 0x65a0a6c3    # 9.483186E22f

    invoke-virtual {v8, v2}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v5}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v6

    if-nez v2, :cond_6c

    if-ne v6, v9, :cond_6d

    :cond_6c
    new-instance v2, Le00/g6;

    invoke-direct {v2, v5, v12}, Le00/g6;-><init>(Ljava/lang/Object;B)V

    invoke-static {v2}, Lh9/dl;->C(Lp69/b;)Lh9/b3;

    move-result-object v6

    invoke-virtual {v8, v6}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_6d
    check-cast v6, Lh9/dq;

    invoke-interface {v6}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v51

    check-cast v51, Lp83/g;

    invoke-virtual {v8, v12}, Lh9/bf;->Z(Z)V

    :goto_1c
    if-nez v51, :cond_6e

    sget-object v51, Lp88/c;->CJ:Lp88/c;

    :cond_6e
    move-object/from16 v3, v45

    invoke-virtual {v8, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v2

    new-instance v6, Ld71/mj;

    const/4 v4, 0x5

    invoke-direct {v6, v3, v4}, Ld71/mj;-><init>(Lp69/j;B)V

    invoke-static {v8, v2, v6}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lp69/j;

    move/from16 v2, v52

    invoke-virtual {v8, v2}, Lh9/bf;->M(Z)Z

    move-result v2

    move/from16 v3, v56

    invoke-virtual {v8, v3}, Lh9/bf;->M(Z)Z

    move-result v7

    or-int/2addr v2, v7

    move-object/from16 v3, v51

    invoke-virtual {v8, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v7

    or-int/2addr v2, v7

    invoke-virtual {v8, v6}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v7

    or-int v16, v2, v7

    new-instance v2, Ld71/p7;

    move/from16 v3, v52

    move/from16 v4, v56

    move-object/from16 v5, v51

    const/4 v7, 0x1

    invoke-direct/range {v2 .. v7}, Ld71/p7;-><init>(ZZLjava/lang/Object;Ljava/lang/Object;B)V

    move/from16 v3, v16

    invoke-static {v8, v3, v2}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v22

    check-cast v22, Lp69/g;

    move/from16 v4, v36

    const/16 v3, 0x20

    if-eqz p21, :cond_6f

    const v2, 0x65ba7f91

    invoke-virtual {v8, v2}, Lh9/bf;->CD(I)V

    invoke-static {v4, v3}, Lg51/r;->D(II)Z

    move-result v2

    move-object/from16 v5, v65

    invoke-virtual {v8, v5}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v7

    or-int/2addr v2, v7

    invoke-virtual {v8, v6}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v7

    or-int/2addr v2, v7

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v7

    or-int/2addr v2, v7

    new-instance v30, Le00/gd;

    move-object/from16 v31, p21

    move-object/from16 v32, v65

    move-object/from16 v33, v6

    move-object/from16 v34, v0

    invoke-direct/range {v30 .. v35}, Le00/gd;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    move-object/from16 v5, v30

    invoke-static {v8, v2, v5}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lp69/b;

    invoke-static {v2, v8}, Lh9/j;->R(Lp69/b;Lh9/m;)V

    invoke-virtual {v8, v12}, Lh9/bf;->Z(Z)V

    goto :goto_1d

    :cond_6f
    const v2, 0x65bd1f84

    invoke-virtual {v8, v2}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v12}, Lh9/bf;->Z(Z)V

    :goto_1d
    const/4 v7, 0x0

    if-eqz v14, :cond_70

    iget-object v7, v14, Le00/ld;->JX:Ljava/util/ArrayList;

    :cond_70
    and-int/lit8 v2, v66, 0xe

    move-object/from16 v5, p0

    const/4 v13, 0x4

    if-eq v2, v13, :cond_72

    and-int/lit8 v16, v66, 0x8

    if-eqz v16, :cond_71

    invoke-virtual {v8, v5}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v16

    if-nez v16, :cond_72

    :cond_71
    const/16 v16, 0x0

    goto :goto_1e

    :cond_72
    const/16 v16, 0x1

    :goto_1e
    invoke-virtual {v8, v7}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v7

    or-int v7, v16, v7

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v41

    if-nez v7, :cond_73

    move-object/from16 v7, v41

    if-ne v7, v9, :cond_76

    :cond_73
    const/4 v7, 0x0

    if-eqz v14, :cond_74

    iget-object v7, v14, Le00/ld;->JX:Ljava/util/ArrayList;

    :cond_74
    if-nez v7, :cond_75

    sget-object v7, Lp52/b9;->CF:Lp52/b9;

    :cond_75
    invoke-static {v5, v7}, Lp52/b2;->CZ(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/ArrayList;

    move-result-object v41

    move-object/from16 v7, v41

    invoke-virtual {v8, v7}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_76
    check-cast v41, Ljava/util/List;

    invoke-virtual {v8, v11}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v7

    invoke-static {v4, v3}, Lg51/r;->D(II)Z

    move-result v16

    or-int v7, v7, v16

    if-eq v2, v13, :cond_77

    and-int/lit8 v16, v66, 0x8

    const/16 v17, 0x0

    if-eqz v16, :cond_78

    invoke-virtual {v8, v5}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v16

    if-eqz v16, :cond_78

    :cond_77
    const/16 v17, 0x1

    :cond_78
    or-int v7, v7, v17

    invoke-virtual {v8, v10}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v16

    or-int v17, v7, v16

    move/from16 v7, v66

    const/high16 v3, 0x20000

    invoke-static {v7, v3}, Lg51/r;->D(II)Z

    move-result v16

    or-int v7, v17, v16

    move-object/from16 v3, v22

    invoke-virtual {v8, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v16

    or-int v17, v7, v16

    move/from16 v7, v66

    const/high16 v3, 0x100000

    invoke-static {v7, v3}, Lg51/r;->D(II)Z

    move-result v16

    or-int v7, v17, v16

    invoke-virtual {v8, v6}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v16

    or-int v7, v7, v16

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v16

    or-int v7, v7, v16

    new-instance v16, Lcom/anthropic/claude/chat/bottomsheet/cg;

    move-object/from16 v17, v11

    move-object/from16 v18, p21

    move-object/from16 v19, p0

    move-object/from16 v20, v10

    move-object/from16 v21, p5

    move/from16 v23, p6

    move-object/from16 v24, v6

    move-object/from16 v25, v0

    invoke-direct/range {v16 .. v25}, Lcom/anthropic/claude/chat/bottomsheet/cg;-><init>(Lh14/h3;Lcom/anthropic/claude/chat/bottomsheet/fc;Ljava/util/List;Le00/gg;Le65/c6;Lp69/g;ZLp69/j;Lp69/j;)V

    move-object/from16 v3, v16

    invoke-static {v8, v7, v3}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lp69/g;

    invoke-static {v6, v8, v12}, Ll01/b;->D(Lp69/g;Lh9/m;I)V

    invoke-virtual {v11}, Lh14/h3;->M()Ljava/lang/Object;

    move-result-object v6

    sget-object v7, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$Summary;->INSTANCE:Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$Summary;

    invoke-static {v6, v7}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_79

    const v3, -0x1dbf5a12

    invoke-virtual {v8, v3}, Lh9/bf;->CD(I)V

    shr-int/lit8 v6, v15, 0x15

    and-int/lit8 v6, v6, 0xe

    move-object/from16 v3, p17

    invoke-static {v6, v3, v8, v12}, Lh0/ct;->B1(ILp69/j;Lh9/bf;Z)V

    goto :goto_1f

    :cond_79
    const v3, 0x65d453e4

    invoke-virtual {v8, v3}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v12}, Lh9/bf;->Z(Z)V

    :goto_1f
    invoke-static {v8}, Lg35/k;->B(Lh9/m;)Lg35/j;

    move-result-object v44

    move-object/from16 v29, v8

    const-wide/16 v25, 0x0

    const-wide/16 v27, 0x0

    const/16 v30, 0x6000

    if-eqz v37, :cond_7a

    const v3, -0x1dbf4d70

    invoke-virtual {v8, v3}, Lh9/bf;->CD(I)V

    sget-object v6, Lh14/g1;->B:Lh14/g1;

    invoke-static {v8}, Lj93/b4;->B(Lh9/m;)Lj93/x;

    move-result-object v6

    iget-object v6, v6, Lj93/x;->B:Lj93/s;

    invoke-interface {v6}, Lj93/s;->BK()J

    move-result-wide v23

    const/16 v31, 0xe

    invoke-static/range {v23 .. v31}, Lh14/g1;->G(JJJLh9/m;II)Lh14/f7;

    move-result-object v55

    invoke-virtual {v8, v12}, Lh9/bf;->Z(Z)V

    goto :goto_20

    :cond_7a
    const v3, -0x1dbf48ba

    invoke-virtual {v8, v3}, Lh9/bf;->CD(I)V

    sget-object v6, Lh14/g1;->B:Lh14/g1;

    const-wide/16 v23, 0x0

    const/16 v31, 0xf

    invoke-static/range {v23 .. v31}, Lh14/g1;->G(JJJLh9/m;II)Lh14/f7;

    move-result-object v55

    invoke-virtual {v8, v12}, Lh9/bf;->Z(Z)V

    :goto_20
    sget-object v6, Ld98/bx7;->B:Lh9/b7;

    invoke-virtual {v8, v6}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v23

    check-cast v23, Ld98/bx6;

    if-nez v10, :cond_7b

    const v1, 0x65dcf13f

    invoke-virtual {v8, v1}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v12}, Lh9/bf;->Z(Z)V

    const/16 v49, 0x0

    goto :goto_21

    :cond_7b
    const v3, 0x65ddef10

    invoke-virtual {v8, v3}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v11}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v6

    invoke-virtual {v8, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v7

    or-int/2addr v6, v7

    invoke-static {v4, v13}, Lg51/r;->D(II)Z

    move-result v7

    or-int/2addr v6, v7

    invoke-virtual {v8, v10}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v7

    or-int/2addr v6, v7

    move/from16 v3, v52

    invoke-virtual {v8, v3}, Lh9/bf;->M(Z)Z

    move-result v7

    or-int/2addr v6, v7

    move/from16 v3, v56

    invoke-virtual {v8, v3}, Lh9/bf;->M(Z)Z

    move-result v7

    or-int/2addr v6, v7

    move-object/from16 v3, v51

    invoke-virtual {v8, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v7

    or-int/2addr v6, v7

    move-object/from16 v3, v23

    invoke-virtual {v8, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v7

    or-int/2addr v6, v7

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v49

    if-nez v6, :cond_7c

    move-object/from16 v3, v49

    if-ne v3, v9, :cond_7d

    :cond_7c
    new-instance v49, Le00/gf;

    move-object/from16 v18, v49

    move/from16 v19, v52

    move/from16 v20, v56

    move-object/from16 v21, v51

    move-object/from16 v24, p20

    move-object/from16 v25, v1

    move-object/from16 v26, v10

    move-object/from16 v27, v11

    invoke-direct/range {v18 .. v27}, Le00/gf;-><init>(ZZLp83/g;Lp69/g;Ld98/bx6;Le00/lf;Lp69/b;Le00/gg;Lh14/h3;)V

    move-object/from16 v1, v49

    invoke-virtual {v8, v1}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_7d
    check-cast v49, Lp69/g;

    invoke-virtual {v8, v12}, Lh9/bf;->Z(Z)V

    :goto_21
    sget-object v1, Ld98/bw4;->B:Lh9/b7;

    invoke-virtual {v8, v1}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ld98/bw3;

    if-nez v10, :cond_7e

    const v1, -0x1dbdfc39

    invoke-virtual {v8, v1}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v12}, Lh9/bf;->Z(Z)V

    sget-object v6, Lcom/anthropic/claude/chat/bottomsheet/ck;->B:Ld99/c;

    goto :goto_22

    :cond_7e
    const v3, 0x65fed658

    invoke-virtual {v8, v3}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v7

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v6

    if-nez v7, :cond_7f

    if-ne v6, v9, :cond_80

    :cond_7f
    new-instance v6, Ld98/dq8;

    const/16 v3, 0x9

    invoke-direct {v6, v1, v3}, Ld98/dq8;-><init>(Ljava/lang/Object;B)V

    invoke-virtual {v8, v6}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_80
    check-cast v6, Lp69/g;

    invoke-virtual {v8, v12}, Lh9/bf;->Z(Z)V

    :goto_22
    if-eq v2, v13, :cond_81

    and-int/lit8 v1, v66, 0x8

    const/4 v2, 0x0

    if-eqz v1, :cond_82

    invoke-virtual {v8, v5}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_82

    :cond_81
    const/4 v2, 0x1

    :cond_82
    move-object/from16 v1, v44

    invoke-virtual {v8, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v1, v2

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v2

    const/16 v21, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    if-nez v1, :cond_83

    if-ne v2, v9, :cond_89

    :cond_83
    new-instance v2, Ljava/util/ArrayList;

    const/16 v3, 0xa

    invoke-static {v5, v3}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    move-result v1

    invoke-direct {v2, v1}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface/range {p0 .. p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v47

    :goto_23
    invoke-interface/range {v47 .. v47}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_88

    invoke-interface/range {v47 .. v47}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/List;

    new-instance v7, Ljava/util/ArrayList;

    invoke-static {v1, v3}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    move-result v9

    invoke-direct {v7, v9}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v48

    :goto_24
    invoke-interface/range {v48 .. v48}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_87

    invoke-interface/range {v48 .. v48}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v16

    check-cast v16, Le55/b7;

    move-object/from16 v1, v16

    instance-of v1, v1, Le55/b6;

    if-eqz v1, :cond_86

    move-object/from16 v50, v16

    check-cast v50, Le55/b6;

    move-object/from16 v4, v50

    iget-object v1, v4, Le55/b6;->CF:Le65/ch;

    instance-of v9, v1, Le65/bm;

    if-eqz v9, :cond_84

    check-cast v1, Le65/bm;

    goto :goto_25

    :cond_84
    const/4 v1, 0x0

    :goto_25
    if-eqz v1, :cond_86

    iget-object v5, v4, Le55/b6;->CJ:Ljava/lang/String;

    if-eqz v5, :cond_86

    iget-object v9, v1, Le65/bm;->CK:Ljava/lang/String;

    if-eqz v9, :cond_85

    filled-new-array {v9, v5}, [Ljava/lang/Object;

    move-result-object v5

    move-object/from16 v9, v44

    check-cast v9, Lg35/b;

    const v4, 0x7f140f7a

    invoke-virtual {v9, v4, v5}, Lg35/b;->D(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v5

    :cond_85
    move-object/from16 v16, v1

    move-object/from16 v19, v5

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v20, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v26, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const/16 v36, 0x0

    const/16 v37, 0x0

    const/16 v38, 0x0

    const v39, 0x3fffffef    # 1.999998f

    invoke-static/range {v16 .. v39}, Le65/bm;->B(Le65/bm;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc91/c1;Lc91/c1;Lc91/c1;Lf88/qs;Lf88/sm;Lf88/rw;Le65/c6;ZZZZLf88/b3;Le65/b8;Le65/bz;Ljava/lang/String;ZI)Le65/bm;

    move-result-object v19

    move-object/from16 v18, v50

    const/16 v23, 0xe

    invoke-static/range {v18 .. v23}, Le55/b6;->B(Le55/b6;Le65/bm;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/lang/String;I)Le55/b6;

    move-result-object v16

    :cond_86
    move-object/from16 v1, v16

    invoke-virtual {v7, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_24

    :cond_87
    invoke-virtual {v2, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto/16 :goto_23

    :cond_88
    invoke-virtual {v8, v2}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_89
    check-cast v2, Ljava/util/List;

    new-instance v31, Le00/ft;

    move-object/from16 v32, v14

    move-object/from16 v33, p20

    move-object/from16 v34, v11

    move-object/from16 v35, p21

    move-object/from16 v36, v10

    move-object/from16 v37, p3

    move-object/from16 v38, v0

    move-object/from16 v39, v41

    move-object/from16 v41, v45

    move-object/from16 v45, p9

    move-object/from16 v47, p19

    move-object/from16 v48, v2

    move/from16 v50, v52

    move-object/from16 v52, v6

    move-object/from16 v53, p12

    move-object/from16 v54, p11

    move-object/from16 v57, p7

    move-object/from16 v58, p8

    move-object/from16 v59, p13

    move-object/from16 v61, p15

    move-object/from16 v62, p14

    move-object/from16 v63, p10

    move-object/from16 v64, p4

    invoke-direct/range {v31 .. v64}, Le00/ft;-><init>(Le00/ld;Le00/lf;Lh14/h3;Lcom/anthropic/claude/chat/bottomsheet/fc;Le00/gg;Ljava/lang/String;Lp69/j;Ljava/util/List;ZLp69/j;Lp69/g;Lp69/g;Lg35/j;Lp69/g;ZLe00/l8;Ljava/util/List;Lp69/g;ZLp83/g;Lp69/g;Lp69/g;Lp69/b;Lh14/f7;ZLp69/g;Lp69/g;Lp69/b;Lp69/j;Lp23/b8;Lp25/bd;Lp69/b;Lp69/j;)V

    if-nez p19, :cond_8c

    const v0, 0x68a088c9

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v11}, Lh14/h3;->G()Ljava/lang/Object;

    move-result-object v0

    sget-object v1, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$Viewer;->INSTANCE:Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$Viewer;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_8a

    const v0, -0x1da827da

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    sget-object v0, Lh14/g1;->B:Lh14/g1;

    const-wide/16 v2, 0x0

    move-wide v4, v2

    move-wide v6, v2

    const/16 v9, 0x6000

    const/16 v10, 0xf

    invoke-static/range {v2 .. v10}, Lh14/g1;->G(JJJLh9/m;II)Lh14/f7;

    move-result-object v55

    :goto_26
    invoke-virtual {v8, v12}, Lh9/bf;->Z(Z)V

    goto :goto_27

    :cond_8a
    const v0, -0x1da82617

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    goto :goto_26

    :goto_27
    const/16 v29, 0x0

    if-eqz p20, :cond_8b

    move-object/from16 v0, p20

    iget-object v0, v0, Le00/lf;->B:Lh14/j5;

    invoke-virtual {v0}, Lh14/j5;->G()Lh14/c9;

    move-result-object v0

    if-eqz v0, :cond_8b

    invoke-virtual {v0}, Lh14/c9;->B()Lh14/j7;

    move-result-object v0

    if-eqz v0, :cond_8b

    invoke-virtual {v0}, Lh14/j7;->J()Lh0/jh;

    move-result-object v29

    :cond_8b
    shr-int/lit8 v33, v15, 0x6

    const/high16 v0, 0x380000

    and-int v33, v33, v0

    move-object/from16 v20, v11

    move-object/from16 v22, v55

    move-object/from16 v26, p18

    move/from16 v30, v40

    move-object/from16 v32, v8

    const/16 v23, 0x0

    const/16 v34, 0x0

    const/16 v35, 0x1ba

    invoke-static/range {v20 .. v35}, Lh14/dq;->G(Lh14/h3;Lj6/w;Lh14/f7;ZZFLp69/b;Lp92/p;Lp69/g;Lh0/jh;ZLp69/k;Lh9/m;III)V

    invoke-virtual {v8, v12}, Lh9/bf;->Z(Z)V

    goto :goto_28

    :cond_8c
    const v0, 0x68a6b1ab

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    move-object/from16 v0, v65

    iget-object v4, v0, Lm3/cf;->B:Ljava/lang/Object;

    if-eqz v4, :cond_8d

    check-cast v4, Ll08/j;

    shr-int/lit8 v0, v15, 0x18

    and-int/lit8 v9, v0, 0x70

    shl-int/lit8 v0, v66, 0x3

    and-int/lit16 v0, v0, 0x380

    or-int/2addr v9, v0

    move-object/from16 v5, p19

    move-object/from16 v6, p1

    move-object/from16 v7, v31

    invoke-static/range {v4 .. v9}, Lcom/anthropic/claude/chat/bottomsheet/fb;->B(Ll08/j;Le00/l8;Lp69/b;Le00/ft;Lh9/m;I)V

    invoke-virtual {v8, v12}, Lh9/bf;->Z(Z)V

    goto :goto_28

    :cond_8d
    const-string v0, "Required value was null."

    invoke-static {v0}, Lp99/d;->Q(Ljava/lang/String;)V

    return-void

    :cond_8e
    const v0, -0x1dc1fd53

    invoke-static {v0, v12, v8}, Ld37/b5;->W(IZLh9/bf;)Lkotlin/NoWhenBranchMatchedException;

    move-result-object v0

    throw v0

    :cond_8f
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_28
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_90

    new-instance v67, Le00/fv;

    move/from16 p22, p23

    move/from16 p23, p24

    move/from16 p24, p25

    move/from16 p25, p26

    invoke-direct/range {v67 .. v93}, Le00/fv;-><init>(Ljava/util/List;Lp69/b;Le00/gj;Ljava/lang/String;Lp69/j;Le65/c6;ZLp69/g;Lp69/g;Lp69/g;Lp69/b;Lp69/b;Lp69/g;Lp69/b;Lp25/bd;Lp23/b8;ZLp69/j;Lp69/b;Le00/l8;Le00/lf;Lcom/anthropic/claude/chat/bottomsheet/fc;IIII)V

    move-object/from16 v1, v67

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_90
    return-void
.end method

.method public static final C(Le00/ld;Le00/lf;Lh14/h3;Lcom/anthropic/claude/chat/bottomsheet/fc;Le00/gg;Ljava/lang/String;Lp69/j;Ljava/util/List;ZLp69/j;Lp69/g;Lp69/g;Lg35/j;Lp69/g;ZLe00/l8;Ljava/util/List;Lp69/g;ZLp83/g;Lp69/g;Lp69/g;Lp69/b;Lh14/f7;ZLp69/g;Lp69/g;Lp69/b;Lp69/j;Lp23/b8;Lp25/bd;Lp69/b;Lp69/j;Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination;Lh9/m;I)Lh14/fz;
    .locals 41

    move-object/from16 v9, p33

    const/4 v1, 0x0

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    check-cast p34, Lh9/bf;

    move-object/from16 v2, p34

    const v0, -0x691b81ac

    invoke-virtual {v2, v0}, Lh9/bf;->CD(I)V

    if-eqz p0, :cond_0

    move-object/from16 v0, p0

    iget-boolean v0, v0, Le00/ld;->K0:Z

    if-nez v0, :cond_0

    instance-of v0, v9, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$HostPage;

    if-nez v0, :cond_0

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    return-object v1

    :cond_0
    and-int/lit8 v0, p35, 0xe

    xor-int/lit8 v12, v0, 0x6

    const/4 v1, 0x1

    const/4 v6, 0x4

    if-le v12, v6, :cond_1

    invoke-virtual {v2, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    :cond_1
    and-int/lit8 v0, p35, 0x6

    if-eq v0, v6, :cond_2

    const/4 v1, 0x0

    :cond_2
    invoke-virtual/range {p34 .. p34}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    sget-object v11, Lh9/l;->B:Lh9/bs;

    move-object/from16 v10, p4

    if-nez v1, :cond_3

    if-ne v3, v11, :cond_6

    :cond_3
    if-eqz p8, :cond_4

    if-eqz p4, :cond_4

    iget v0, v10, Le00/gg;->L1:I

    const/4 v1, 0x1

    if-ne v0, v6, :cond_5

    :cond_4
    const/4 v1, 0x0

    :cond_5
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v3

    invoke-virtual {v2, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_6
    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v19

    sget-object v0, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$Dismissed;->INSTANCE:Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$Dismissed;

    invoke-static {v9, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_7

    const v0, -0x77ec4f17

    invoke-virtual {v2, v0}, Lh9/bf;->CD(I)V

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    const/4 v1, 0x0

    goto/16 :goto_21

    :cond_7
    sget-object v0, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$Viewer;->INSTANCE:Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$Viewer;

    invoke-static {v9, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    move-object/from16 v13, p2

    if-eqz v0, :cond_9

    const v0, -0x77eb5a1d

    invoke-virtual {v2, v0}, Lh9/bf;->CD(I)V

    if-nez p1, :cond_8

    const v0, 0x6fbea06d

    invoke-virtual {v2, v0}, Lh9/bf;->CD(I)V

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    new-instance v0, Lh14/fx;

    invoke-direct {v0}, Lh14/fx;-><init>()V

    goto :goto_0

    :cond_8
    const v0, 0x6fbea659

    invoke-virtual {v2, v0}, Lh9/bf;->CD(I)V

    move-object/from16 v0, p1

    iget-object v0, v0, Le00/lf;->B:Lh14/j5;

    shl-int/lit8 v1, p35, 0x3

    and-int/lit8 v1, v1, 0x70

    invoke-virtual {v0, v13, v9, v2, v1}, Lh14/j5;->F(Lh14/h3;Ljava/lang/Object;Lh9/m;I)Lh14/d9;

    move-result-object v0

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    :goto_0
    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    return-object v0

    :cond_9
    instance-of v0, v9, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$HostPage;

    if-eqz v0, :cond_b

    const v0, -0x77e85833

    invoke-virtual {v2, v0}, Lh9/bf;->CD(I)V

    if-nez p3, :cond_a

    const v0, 0x6fbeb92d

    invoke-virtual {v2, v0}, Lh9/bf;->CD(I)V

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    new-instance v16, Lh14/fx;

    invoke-direct/range {v16 .. v16}, Lh14/fx;-><init>()V

    goto :goto_1

    :cond_a
    const v0, 0x6fbebe56

    invoke-virtual {v2, v0}, Lh9/bf;->CD(I)V

    move-object/from16 v3, p3

    iget-object v0, v3, Lcom/anthropic/claude/chat/bottomsheet/fc;->D:Ld71/h7;

    check-cast v9, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$HostPage;

    iget-object v1, v9, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$HostPage;->B:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination;

    invoke-virtual {v0, v3, v1, v2, v7}, Ld71/h7;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v16

    check-cast v16, Lh14/fz;

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    :goto_1
    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    return-object v16

    :cond_b
    instance-of v0, v9, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$ProductPage;

    if-eqz v0, :cond_f

    const v0, -0x77e55fda

    invoke-virtual {v2, v0}, Lh9/bf;->CD(I)V

    const/4 v3, 0x0

    if-eqz p3, :cond_c

    invoke-virtual/range {p3 .. p3}, Lcom/anthropic/claude/chat/bottomsheet/fc;->B()Lf16/bh6;

    move-result-object v3

    :cond_c
    if-nez v3, :cond_d

    const v0, 0x6fbed7cd

    invoke-virtual {v2, v0}, Lh9/bf;->CD(I)V

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    new-instance v0, Lh14/fx;

    invoke-direct {v0}, Lh14/fx;-><init>()V

    goto :goto_2

    :cond_d
    const v0, 0x6fbedfe4

    invoke-virtual {v2, v0}, Lh9/bf;->CD(I)V

    check-cast v9, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$ProductPage;

    iget-object v4, v9, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$ProductPage;->B:Ljava/lang/String;

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v11, :cond_e

    sget-object v0, Lcom/anthropic/claude/chat/bottomsheet/ch;->CF:Lcom/anthropic/claude/chat/bottomsheet/ch;

    invoke-virtual {v2, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_e
    check-cast v0, Lp70/m;

    check-cast v0, Lp69/g;

    invoke-virtual {v3, v4, v0, v13, v2}, Lf16/bh6;->C(Ljava/lang/String;Lp69/g;Lh14/h3;Lh9/m;)Lh14/d9;

    move-result-object v0

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    :goto_2
    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    return-object v0

    :cond_f
    sget-object v0, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$Summary;->INSTANCE:Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$Summary;

    invoke-static {v9, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v8, 0x0

    if-eqz v0, :cond_16

    const v0, -0x77df858f

    invoke-virtual {v2, v0}, Lh9/bf;->CD(I)V

    invoke-static/range {p34 .. p34}, Lk67/bc_;->B7(Lh9/m;)Lh9/cj;

    move-result-object v0

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz p4, :cond_10

    if-nez v0, :cond_10

    iget-object v0, v10, Le00/gg;->K7:Lp69/b;

    invoke-interface {v0}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    const/4 v11, 0x1

    if-nez v0, :cond_11

    :cond_10
    const/4 v11, 0x0

    :cond_11
    new-instance v1, Lh14/d9;

    move-object v7, v2

    if-nez p5, :cond_12

    const v0, -0x77dae27b

    invoke-virtual {v2, v0}, Lh9/bf;->CD(I)V

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    const/4 v2, 0x0

    goto :goto_3

    :cond_12
    const v0, 0x6fbf21fc

    invoke-virtual {v2, v0}, Lh9/bf;->CD(I)V

    if-eqz p4, :cond_13

    iget-boolean v0, v10, Le00/gg;->K2:Z

    const/4 v2, 0x1

    if-eq v0, v2, :cond_14

    :cond_13
    const/4 v2, 0x0

    :cond_14
    move-object/from16 v0, p5

    invoke-static {v0, v2, v7, v3}, Le94/t;->V(Ljava/lang/String;ZLh9/m;I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    :goto_3
    if-nez v2, :cond_15

    const v0, 0x6fbf278c

    const v9, 0x7f140f7b

    invoke-static {v7, v0, v9, v7}, Ld54/ss;->M(Lh9/bf;IILh9/bf;)Ljava/lang/String;

    move-result-object v2

    goto :goto_4

    :cond_15
    const v0, 0x6fbf215f

    invoke-virtual {v7, v0}, Lh9/bf;->CD(I)V

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    :goto_4
    new-instance v10, Ld71/p8;

    move-object/from16 v12, p15

    move-object/from16 v13, p4

    move-object/from16 v14, p16

    move-object/from16 v15, p17

    move/from16 v16, p18

    move-object/from16 v17, p19

    move-object/from16 v18, p20

    const/16 v19, 0x3

    invoke-direct/range {v10 .. v19}, Ld71/p8;-><init>(ZLjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ZLjava/lang/Object;Ljava/lang/Object;B)V

    const v0, 0x6c4e7fc7

    invoke-static {v0, v10, v7}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v17

    const/4 v7, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const v18, 0x3ff7e

    invoke-direct/range {v1 .. v18}, Lh14/d9;-><init>(Ljava/lang/String;ILh14/hn;Lg82/p;Lp69/j;Lg82/p;Lp69/l;ZZZLp69/b;ZLe0/fl;Li9/d;ZLi9/d;I)V

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    goto/16 :goto_21

    :cond_16
    instance-of v0, v9, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$ToolContent;

    if-eqz v0, :cond_66

    const v0, -0x77af749e

    invoke-virtual {v2, v0}, Lh9/bf;->CD(I)V

    move-object v8, v9

    check-cast v8, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$ToolContent;

    iget-object v0, v8, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$ToolContent;->B:Le65/c6;

    iget-object v1, v8, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$ToolContent;->C:Ljava/lang/String;

    move-object/from16 v3, p6

    invoke-interface {v3, v0, v1}, Lp69/j;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Le65/bm;

    if-nez v14, :cond_17

    new-instance v0, Lh14/fx;

    invoke-direct {v0}, Lh14/fx;-><init>()V

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    return-object v0

    :cond_17
    invoke-virtual {v14}, Le65/bm;->M()Ljava/util/List;

    move-result-object v0

    invoke-virtual {v2, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v2, v10}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v16

    if-nez v0, :cond_18

    move-object/from16 v0, v16

    if-ne v0, v11, :cond_1b

    :cond_18
    if-eqz p4, :cond_19

    iget-object v0, v10, Le00/gg;->KP:Lp69/g;

    invoke-interface {v0, v14}, Lp69/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v16

    check-cast v16, Lp83/f;

    if-nez v16, :cond_1a

    :cond_19
    sget-object v16, Lp84/k;->CG:Lp84/k;

    :cond_1a
    move-object/from16 v0, v16

    invoke-virtual {v2, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_1b
    check-cast v16, Lp83/f;

    iget-object v15, v14, Le65/bm;->KF:Le65/bz;

    if-eqz v15, :cond_1c

    iget-boolean v0, v15, Le65/bz;->D:Z

    if-eqz v0, :cond_1d

    :cond_1c
    const/4 v15, 0x0

    :cond_1d
    invoke-virtual {v14}, Le65/bm;->N()Ljava/lang/String;

    move-result-object v0

    const/16 v17, 0x0

    if-eqz v0, :cond_20

    invoke-static {v0}, Lk32/fm;->B(Ljava/lang/String;)Lk32/fm;

    move-result-object v0

    if-eqz v15, :cond_1e

    const/4 v0, 0x0

    :cond_1e
    const/4 v1, 0x0

    if-eqz v0, :cond_1f

    iget-object v1, v0, Lk32/fm;->B:Ljava/lang/String;

    :cond_1f
    if-eqz v1, :cond_20

    invoke-static {v1}, Lk32/fm;->B(Ljava/lang/String;)Lk32/fm;

    move-result-object v0

    iget-object v0, v0, Lk32/fm;->B:Ljava/lang/String;

    if-eqz p4, :cond_20

    iget-object v1, v10, Le00/gg;->KW:Lp69/g;

    if-eqz v1, :cond_20

    invoke-static {v0}, Lk32/fm;->B(Ljava/lang/String;)Lk32/fm;

    move-result-object v0

    invoke-interface {v1, v0}, Lp69/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v17

    check-cast v17, Le71/dq;

    :cond_20
    invoke-virtual {v14}, Le65/bm;->D()Ljava/util/List;

    move-result-object v30

    invoke-virtual {v14}, Le65/bm;->N()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_24

    invoke-static {v0}, Lk32/fm;->B(Ljava/lang/String;)Lk32/fm;

    move-result-object v3

    const/4 v0, 0x0

    if-eqz p4, :cond_21

    iget-object v0, v10, Le00/gg;->K9:Lf41/g8;

    :cond_21
    if-eqz v0, :cond_22

    invoke-virtual {v14}, Le65/bm;->Q()Z

    move-result v0

    if-nez v0, :cond_23

    :cond_22
    const/4 v3, 0x0

    :cond_23
    if-eqz v3, :cond_24

    iget-object v5, v3, Lk32/fm;->B:Ljava/lang/String;

    :cond_24
    const/16 v18, 0x0

    if-nez v5, :cond_25

    const v0, -0x77afa683

    invoke-virtual {v2, v0}, Lh9/bf;->CD(I)V

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    goto :goto_6

    :cond_25
    const v0, -0x77afa682

    invoke-virtual {v2, v0}, Lh9/bf;->CD(I)V

    invoke-static {v14}, Ld74/bm;->C4(Le65/bm;)Lc70/g6;

    move-result-object v2

    move-object/from16 v4, p34

    if-nez v2, :cond_26

    const v0, 0x5260903a

    invoke-virtual {v4, v0}, Lh9/bf;->CD(I)V

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    goto :goto_5

    :cond_26
    const v0, 0x5260903b

    invoke-virtual {v4, v0}, Lh9/bf;->CD(I)V

    move-object/from16 v0, p21

    invoke-virtual {v4, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    invoke-virtual {v4, v1}, Lh9/bf;->J(I)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v4, v13}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v3, v0

    const/4 v6, 0x4

    if-le v12, v6, :cond_27

    invoke-virtual {v4, v9}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_28

    :cond_27
    and-int/lit8 v0, p35, 0x6

    const/4 v1, 0x0

    if-ne v0, v6, :cond_29

    :cond_28
    const/4 v1, 0x1

    :cond_29
    or-int/2addr v1, v3

    invoke-virtual {v4, v5}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    or-int v18, v1, v0

    new-instance v0, Ld77/bd;

    move-object/from16 v1, p21

    move-object v3, v13

    move-object v4, v9

    const/16 v6, 0x10

    invoke-direct/range {v0 .. v6}, Ld77/bd;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    move/from16 v1, v18

    move-object/from16 v2, p34

    invoke-static {v2, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v18

    check-cast v18, Lp69/b;

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    :goto_5
    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    :goto_6
    move-object/from16 v2, p34

    if-nez v18, :cond_30

    const v1, -0x77a95284

    invoke-virtual {v2, v1}, Lh9/bf;->CD(I)V

    invoke-static {v14}, Le00/m4;->F(Le65/bm;)Lio/sentry/internal/debugmeta/d;

    move-result-object v3

    if-eqz v3, :cond_2b

    const/4 v0, 0x0

    if-eqz p4, :cond_2a

    iget-object v0, v10, Le00/gg;->KB:Lf60/d1;

    :cond_2a
    if-nez v0, :cond_2c

    :cond_2b
    const/4 v3, 0x0

    :cond_2c
    if-nez v3, :cond_2d

    const v0, -0x77a95285

    invoke-virtual {v2, v0}, Lh9/bf;->CD(I)V

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    const/16 v18, 0x0

    goto :goto_7

    :cond_2d
    invoke-virtual {v2, v1}, Lh9/bf;->CD(I)V

    invoke-virtual {v2, v13}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v3

    const/4 v1, 0x1

    const/4 v6, 0x4

    if-le v12, v6, :cond_2e

    invoke-virtual {v2, v9}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2f

    :cond_2e
    and-int/lit8 v0, p35, 0x6

    if-eq v0, v6, :cond_2f

    const/4 v1, 0x0

    :cond_2f
    or-int/2addr v1, v3

    new-instance v0, Le00/g0;

    const/4 v3, 0x2

    invoke-direct {v0, v13, v9, v3}, Le00/g0;-><init>(Lh14/h3;Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination;B)V

    invoke-static {v2, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v18

    check-cast v18, Lp69/b;

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    :goto_7
    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    goto :goto_8

    :cond_30
    const v0, 0x6fc07d08

    invoke-virtual {v2, v0}, Lh9/bf;->CD(I)V

    goto :goto_7

    :goto_8
    invoke-virtual {v14}, Le65/bm;->getId()Le65/c6;

    move-result-object v0

    move-object/from16 v1, p7

    invoke-virtual {v2, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual {v2, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    or-int/2addr v0, v1

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v12

    if-nez v0, :cond_31

    if-ne v12, v11, :cond_37

    :cond_31
    invoke-interface/range {p7 .. p7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v20

    :cond_32
    invoke-interface/range {v20 .. v20}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    const/4 v12, 0x0

    if-eqz v0, :cond_35

    invoke-interface/range {v20 .. v20}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v21

    :cond_33
    invoke-interface/range {v21 .. v21}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    const/4 v12, 0x0

    if-eqz v0, :cond_34

    invoke-interface/range {v21 .. v21}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v12

    move-object v0, v12

    check-cast v0, Le55/b7;

    invoke-interface {v0}, Le55/b7;->getId()Le65/c6;

    move-result-object v0

    invoke-virtual {v14}, Le65/bm;->getId()Le65/c6;

    move-result-object v1

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_33

    :cond_34
    check-cast v12, Le55/b7;

    if-eqz v12, :cond_32

    :cond_35
    instance-of v0, v12, Le55/b6;

    nop

    if-eqz v0, :cond_36

    check-cast v12, Le55/b6;

    goto :goto_9

    :cond_36
    const/4 v12, 0x0

    :goto_9
    invoke-virtual {v2, v12}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_37
    check-cast v12, Le55/b6;

    invoke-virtual {v2, v12}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    sget-object v1, Lp52/b9;->CF:Lp52/b9;

    if-nez v0, :cond_38

    if-ne v3, v11, :cond_3b

    :cond_38
    const/4 v0, 0x0

    if-eqz v12, :cond_39

    iget-object v0, v12, Le55/b6;->CG:Ljava/util/List;

    :cond_39
    if-nez v0, :cond_3a

    move-object v0, v1

    :cond_3a
    invoke-static {v0}, Lp52/v;->S(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v3

    invoke-virtual {v2, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_3b
    check-cast v3, Ljava/util/List;

    const/4 v4, 0x0

    if-eqz v12, :cond_3c

    iget-object v4, v12, Le55/b6;->CJ:Ljava/lang/String;

    :cond_3c
    const/4 v5, 0x0

    const/4 v6, 0x1

    if-nez v4, :cond_3d

    const v0, -0x779f4a9b

    invoke-virtual {v2, v0}, Lh9/bf;->CD(I)V

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    const/16 v28, 0x0

    goto :goto_a

    :cond_3d
    const v0, 0x6fc10e1c

    invoke-virtual {v2, v0}, Lh9/bf;->CD(I)V

    if-eqz p4, :cond_3e

    iget-boolean v0, v10, Le00/gg;->K2:Z

    const/4 v2, 0x1

    if-eq v0, v6, :cond_3f

    :cond_3e
    const/4 v2, 0x0

    :cond_3f
    move-object/from16 v0, p34

    invoke-static {v4, v2, v0, v5}, Le94/t;->V(Ljava/lang/String;ZLh9/m;I)Ljava/lang/String;

    move-result-object v28

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    :goto_a
    if-eqz p4, :cond_40

    invoke-virtual/range {p4 .. p4}, Le00/gg;->B38()Z

    move-result v0

    if-ne v0, v6, :cond_40

    invoke-virtual {v14}, Le65/bm;->Q()Z

    move-result v0

    const/4 v2, 0x1

    if-eqz v0, :cond_41

    :cond_40
    const/4 v2, 0x0

    :cond_41
    move-object/from16 v4, p34

    const/16 v0, 0x180

    invoke-static {v3, v2, v5, v4, v0}, Le94/t;->Q(Ljava/util/List;ZZLh9/m;I)Ljava/util/List;

    move-result-object v29

    move-object/from16 v0, v29

    invoke-static {v0, v4, v5}, Le94/t;->P(Ljava/util/List;Lh9/m;I)Ljava/util/HashSet;

    move-result-object v22

    invoke-virtual {v14}, Le65/bm;->N()Ljava/lang/String;

    move-result-object v20

    const/4 v13, 0x0

    if-nez v20, :cond_42

    const v0, -0x7799cec4

    invoke-virtual {v4, v0}, Lh9/bf;->CD(I)V

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    goto :goto_c

    :cond_42
    const v0, -0x7799cec3

    invoke-virtual {v4, v0}, Lh9/bf;->CD(I)V

    const/4 v2, 0x0

    if-eqz p4, :cond_43

    iget-object v2, v10, Le00/gg;->KX:Lp69/m;

    :cond_43
    if-nez v2, :cond_44

    const v0, -0x5e21c2e8

    invoke-virtual {v4, v0}, Lh9/bf;->CD(I)V

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    goto :goto_b

    :cond_44
    const v0, -0x3495bbf7    # -1.5352841E7f

    invoke-virtual {v4, v0}, Lh9/bf;->CD(I)V

    invoke-static/range {v20 .. v20}, Lk32/fm;->B(Ljava/lang/String;)Lk32/fm;

    move-result-object v3

    iget-object v0, v14, Le65/bm;->KB:Lf88/b3;

    const/4 v4, 0x0

    if-eqz v0, :cond_45

    iget-object v4, v0, Lf88/b3;->R:Ljava/lang/String;

    :cond_45
    if-nez p15, :cond_46

    invoke-virtual/range {p2 .. p2}, Lh14/h3;->J()Lh14/g6;

    move-result-object v0

    iget-boolean v5, v0, Lh14/g6;->G:Z

    if-nez v5, :cond_46

    invoke-virtual {v0}, Lh14/g6;->F()Lh14/c1;

    iget-object v0, v0, Lh14/g6;->Q:Lh14/c1;

    const/4 v5, 0x0

    if-eqz v0, :cond_47

    invoke-virtual {v0}, Lh14/c1;->F()Z

    move-result v0

    if-nez v0, :cond_47

    :cond_46
    const/4 v5, 0x1

    :cond_47
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v5

    move-object/from16 v6, p34

    invoke-interface/range {v2 .. v7}, Lp69/m;->X5(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Le89/r;

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    :goto_b
    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    :goto_c
    const/4 v0, 0x0

    if-eqz v13, :cond_48

    iget-object v0, v13, Le89/r;->C:Ljava/util/List;

    :cond_48
    move-object/from16 v4, p34

    invoke-virtual {v4, v12}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {v4, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    or-int/2addr v0, v2

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v6

    if-nez v0, :cond_49

    if-ne v6, v11, :cond_4e

    :cond_49
    const/4 v3, 0x0

    if-eqz v12, :cond_4a

    iget-object v3, v12, Le55/b6;->CH:Ljava/util/List;

    :cond_4a
    if-nez v3, :cond_4b

    move-object v3, v1

    :cond_4b
    const/4 v0, 0x0

    if-eqz v13, :cond_4c

    iget-object v0, v13, Le89/r;->C:Ljava/util/List;

    :cond_4c
    if-eqz v0, :cond_4d

    move-object v1, v0

    :cond_4d
    invoke-interface/range {v29 .. v29}, Ljava/util/List;->size()I

    move-result v0

    invoke-static {v3, v1, v0}, Le00/b6;->B(Ljava/util/List;Ljava/util/List;I)Ljava/util/ArrayList;

    move-result-object v6

    invoke-virtual {v4, v6}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_4e
    check-cast v6, Ljava/util/List;

    const v0, 0x6fc17a77

    invoke-virtual {v4, v0}, Lh9/bf;->CD(I)V

    const/4 v12, 0x0

    if-eqz v13, :cond_4f

    iget-object v0, v13, Le89/r;->D:Lb59/bl;

    iget-object v12, v0, Lb59/bl;->CF:Ljava/lang/Object;

    check-cast v12, Li9/d;

    :cond_4f
    const/4 v5, 0x1

    if-eqz v13, :cond_50

    iget-boolean v0, v13, Le89/r;->B:Z

    if-eq v0, v5, :cond_51

    :cond_50
    invoke-interface {v6}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_52

    :cond_51
    const/4 v1, 0x1

    :cond_52
    invoke-static {v1, v4}, Lk67/bc_;->BD(ZLh9/m;)Z

    move-result v0

    if-nez v0, :cond_53

    const/4 v12, 0x0

    :cond_53
    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    const/4 v3, 0x0

    if-eqz p4, :cond_54

    iget-object v3, v10, Le00/gg;->K3:Lp69/k;

    :cond_54
    if-nez v3, :cond_55

    const v0, -0x778e51a4

    invoke-virtual {v4, v0}, Lh9/bf;->CD(I)V

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    const/4 v2, 0x0

    goto :goto_d

    :cond_55
    const v0, -0x778e51a3

    invoke-virtual {v4, v0}, Lh9/bf;->CD(I)V

    iget-object v0, v8, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$ToolContent;->B:Le65/c6;

    const v1, 0x21e79707

    invoke-virtual {v4, v1, v0}, Lh9/bf;->C8(ILjava/lang/Object;)V

    invoke-static {v14}, Le16/h;->K(Le65/bm;)Le89/v1;

    move-result-object v0

    invoke-interface {v3, v0, v4, v7}, Lp69/k;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B1()V

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    :goto_d
    invoke-virtual {v8}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v3

    move-object v7, v4

    invoke-static {v14, v4}, Ld72/nw;->C0(Le65/bm;Lh9/m;)Ljava/lang/String;

    move-result-object v4

    if-eqz p4, :cond_56

    iget-boolean v0, v10, Le00/gg;->K2:Z

    const/4 v1, 0x1

    if-eq v0, v5, :cond_57

    :cond_56
    const/4 v1, 0x0

    :cond_57
    const/4 v0, 0x0

    invoke-static {v3, v4, v1, v7, v0}, Lf44/ll;->BW(Ljava/lang/String;Ljava/lang/String;ZLh9/m;I)Lf16/db4;

    move-result-object v10

    iget-object v8, v10, Lf16/db4;->CF:Ljava/lang/Object;

    check-cast v8, Lf44/lk;

    if-nez v2, :cond_58

    const v0, -0x7789e50d

    invoke-virtual {v7, v0}, Lh9/bf;->CD(I)V

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    const/4 v2, 0x0

    goto :goto_f

    :cond_58
    const v0, -0x7789e50c

    invoke-virtual {v7, v0}, Lh9/bf;->CD(I)V

    if-nez v8, :cond_59

    const v0, 0x49fc82cd

    invoke-virtual {v7, v0}, Lh9/bf;->CD(I)V

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    goto :goto_e

    :cond_59
    const v0, 0x49fc84d2    # 2068634.2f

    invoke-virtual {v7, v0}, Lh9/bf;->CD(I)V

    new-instance v0, Ld81/q;

    const/16 v1, 0x1b

    invoke-direct {v0, v1}, Ld81/q;-><init>(B)V

    invoke-static {v7, v0}, Lg51/r;->B(Lh9/m;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lp69/j;

    const-string v1, "status"

    move-object v0, v8

    move-object v4, v7

    const/16 v5, 0x186

    invoke-virtual/range {v0 .. v5}, Lf44/lk;->C(Ljava/lang/String;Ljava/lang/Object;Lp69/j;Lh9/m;I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    :goto_e
    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    :goto_f
    invoke-static/range {p34 .. p34}, Lk26/h;->BJ(Lh9/m;)Lk61/h;

    move-result-object v0

    invoke-virtual {v0}, Lk61/h;->BD()Z

    move-result v32

    iget-object v0, v14, Le65/bm;->K0:Lc91/c1;

    if-eqz v0, :cond_5a

    invoke-virtual {v14}, Le65/bm;->SS()Le65/c6;

    move-result-object v0

    const/16 v34, 0x1

    if-eqz v0, :cond_5b

    :cond_5a
    const/16 v34, 0x0

    :cond_5b
    move/from16 v0, v34

    invoke-static {v0, v7}, Lk67/bc_;->BD(ZLh9/m;)Z

    move-result v33

    invoke-static/range {p34 .. p34}, Lk51/c0;->K(Lh9/m;)Lk51/bz;

    move-result-object v20

    iget-object v0, v10, Lf16/db4;->CG:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    move-object v4, v7

    if-nez v0, :cond_5c

    const v1, -0x777cc0d3

    invoke-virtual {v7, v1}, Lh9/bf;->CD(I)V

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    const/16 v36, 0x0

    goto :goto_10

    :cond_5c
    const v1, -0x777cc0d2

    invoke-virtual {v7, v1}, Lh9/bf;->CD(I)V

    new-instance v36, Lg82/s;

    sget-object v5, Lj6/s;->CF:Lj6/s;

    const/4 v1, 0x0

    new-array v3, v1, [Lk51/bz;

    move-object/from16 v7, v20

    const/4 v1, 0x6

    invoke-static {v5, v7, v3, v4, v1}, Lk51/c0;->D(Lj6/w;Lk51/bz;[Lk51/bz;Lh9/m;I)Lj6/w;

    move-result-object v7

    move-object/from16 v3, v36

    const/4 v1, 0x0

    const/16 v5, 0xc

    invoke-direct {v3, v5, v1, v7, v0}, Lg82/s;-><init>(ILi9/d;Lj6/w;Ljava/lang/String;)V

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    :goto_10
    iget-object v1, v10, Lf16/db4;->CH:Ljava/lang/Object;

    check-cast v1, Lp69/j;

    const/16 v37, 0x0

    if-eqz v1, :cond_5d

    new-instance v37, Lg82/m;

    move-object/from16 v3, v37

    const/4 v5, 0x3

    const/4 v10, 0x0

    invoke-direct {v3, v5, v10, v1}, Lg82/m;-><init>(ILjava/lang/Object;Lp69/j;)V

    :cond_5d
    invoke-virtual/range {p34 .. p34}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v11, :cond_60

    if-eqz v34, :cond_5e

    const/4 v1, 0x1

    if-eqz v32, :cond_5f

    :cond_5e
    const/4 v1, 0x0

    :cond_5f
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    invoke-virtual {v4, v1}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_60
    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-nez v1, :cond_61

    const/16 v39, 0x0

    if-eqz v19, :cond_62

    :cond_61
    const/16 v39, 0x1

    :cond_62
    if-nez v2, :cond_63

    const v1, -0x77774e30

    invoke-virtual {v4, v1}, Lh9/bf;->CD(I)V

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    const/16 v38, 0x0

    goto :goto_11

    :cond_63
    const v1, -0x77774e2f

    invoke-virtual {v4, v1}, Lh9/bf;->CD(I)V

    new-instance v1, Ld52/b6;

    const/16 v3, 0x1d

    invoke-direct {v1, v2, v3}, Ld52/b6;-><init>(Ljava/lang/String;B)V

    const v2, 0x77ef1bab

    invoke-static {v2, v1, v4}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v38

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    :goto_11
    const/4 v1, 0x0

    if-eqz v13, :cond_64

    iget-object v1, v13, Le89/r;->D:Lb59/bl;

    iget-object v1, v1, Lb59/bl;->CG:Ljava/lang/Object;

    check-cast v1, Lp69/k;

    :cond_64
    if-nez v1, :cond_65

    const v1, -0x77739a63

    invoke-virtual {v4, v1}, Lh9/bf;->CD(I)V

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    const/16 v40, 0x0

    goto :goto_12

    :cond_65
    const v3, -0x77739a62

    invoke-virtual {v4, v3}, Lh9/bf;->CD(I)V

    new-instance v2, Ld98/bm0;

    const/4 v3, 0x1

    invoke-direct {v2, v1, v3}, Ld98/bm0;-><init>(Lp69/k;B)V

    const v1, -0x50212003

    invoke-static {v1, v2, v4}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v40

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    :goto_12
    new-instance v1, Lh14/d9;

    new-instance v2, Le00/g2;

    move-object v3, v8

    move-object v4, v14

    move-object v5, v6

    move-object/from16 v6, v17

    move-object/from16 v7, v20

    move-object/from16 v8, p22

    move-object/from16 v10, p23

    move/from16 v11, p14

    move-object v14, v15

    move-object v15, v9

    move-object/from16 v9, p4

    move-object/from16 v17, p15

    move-object/from16 v19, p25

    move-object/from16 v20, p26

    move-object/from16 v21, p27

    move-object/from16 v23, p17

    move/from16 v24, p18

    move-object/from16 v25, p19

    move-object/from16 v26, p20

    move-object/from16 v27, p28

    move-object/from16 v31, v13

    move-object/from16 v13, v16

    move/from16 v16, p24

    move/from16 v35, p8

    invoke-direct/range {v2 .. v35}, Le00/g2;-><init>(Lf44/lk;Le65/bm;Ljava/util/List;Le71/dq;Lk51/bz;Lp69/b;Le00/gg;Lh14/f7;ZLp69/l;Lp83/f;Le65/bz;Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination;ZLe00/l8;Lp69/b;Lp69/g;Lp69/g;Lp69/b;Ljava/util/HashSet;Lp69/g;ZLp83/g;Lp69/g;Lp69/j;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Le89/r;ZZZZ)V

    move-object/from16 v4, p34

    const v3, -0x55f5499a

    invoke-static {v3, v2, v4}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v17

    move-object v2, v0

    move-object/from16 v5, v36

    move-object/from16 v6, v38

    move-object/from16 v7, v37

    move/from16 v10, v39

    move-object/from16 v15, v40

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/16 v16, 0x0

    const v18, 0x2fe46

    invoke-direct/range {v1 .. v18}, Lh14/d9;-><init>(Ljava/lang/String;ILh14/hn;Lg82/p;Lp69/j;Lg82/p;Lp69/l;ZZZLp69/b;ZLe0/fl;Li9/d;ZLi9/d;I)V

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    goto/16 :goto_21

    :cond_66
    instance-of v0, v9, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$WholeStep;

    move-object/from16 v1, p7

    const/4 v14, 0x4

    const/4 v15, 0x0

    const/16 v16, 0x0

    const v18, 0x3fe5e

    if-eqz v0, :cond_71

    const v0, -0x763b32dd

    invoke-virtual {v2, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v2, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v7

    const/4 v1, 0x1

    if-le v12, v14, :cond_67

    invoke-virtual {v2, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_68

    :cond_67
    and-int/lit8 v0, p35, 0x6

    if-eq v0, v14, :cond_68

    const/4 v1, 0x0

    :cond_68
    or-int/2addr v1, v7

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v7

    move-object v12, v2

    if-nez v1, :cond_69

    if-ne v7, v11, :cond_6a

    :cond_69
    invoke-static/range {p7 .. p7}, Lp52/b3;->B6(Ljava/lang/Iterable;)Ljava/util/ArrayList;

    move-result-object v0

    move-object v1, v9

    check-cast v1, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$WholeStep;

    iget-object v2, v1, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$WholeStep;->B:Le65/c6;

    iget-object v1, v1, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$WholeStep;->D:Ljava/lang/String;

    invoke-static {v0, v2, v1}, Ld74/x;->B7(Ljava/util/List;Le65/c6;Ljava/lang/String;)Le65/br;

    move-result-object v7

    invoke-virtual {v12, v7}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_6a
    check-cast v7, Le65/br;

    check-cast v9, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$WholeStep;

    iget-object v0, v9, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$WholeStep;->B:Le65/c6;

    iget-object v1, v9, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$WholeStep;->D:Ljava/lang/String;

    move-object/from16 v2, p6

    invoke-interface {v2, v0, v1}, Lp69/j;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Le65/bm;

    if-nez v0, :cond_6b

    const v0, -0x7637f95f

    invoke-virtual {v12, v0}, Lh9/bf;->CD(I)V

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    const/4 v11, 0x0

    goto :goto_13

    :cond_6b
    const v1, 0x6fcca560

    invoke-virtual {v12, v1}, Lh9/bf;->CD(I)V

    invoke-static {v0, v12}, Ld72/nw;->C0(Le65/bm;Lh9/m;)Ljava/lang/String;

    move-result-object v11

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    :goto_13
    if-nez v11, :cond_6d

    const v0, -0x76379c9c

    invoke-virtual {v12, v0}, Lh9/bf;->CD(I)V

    if-nez v7, :cond_6c

    const v0, -0x76379c9d

    invoke-virtual {v12, v0}, Lh9/bf;->CD(I)V

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    const/4 v11, 0x0

    goto :goto_14

    :cond_6c
    const v0, 0x6fcca85e

    invoke-virtual {v12, v0}, Lh9/bf;->CD(I)V

    invoke-static {v7, v12}, Le55/cp;->Q(Le65/br;Lh9/m;)Ljava/lang/String;

    move-result-object v11

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    :goto_14
    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    goto :goto_15

    :cond_6d
    const v0, 0x6fcc9d59

    invoke-virtual {v12, v0}, Lh9/bf;->CD(I)V

    goto :goto_14

    :goto_15
    const/4 v0, 0x0

    if-eqz p4, :cond_6e

    iget-object v0, v10, Le00/gg;->K9:Lf41/g8;

    :cond_6e
    if-eqz v11, :cond_70

    if-eqz v0, :cond_70

    iget-object v1, v9, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$WholeStep;->C:Ljava/lang/String;

    invoke-virtual {v0, v1, v11, v12}, Lf41/g8;->B(Ljava/lang/String;Ljava/lang/String;Lh9/m;)Ld79/bs;

    move-result-object v9

    iget-object v2, v9, Ld79/bs;->CF:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    iget-object v0, v9, Ld79/bs;->CG:Ljava/lang/Object;

    check-cast v0, Lp69/j;

    const/4 v7, 0x0

    if-eqz v0, :cond_6f

    new-instance v7, Lg82/m;

    const/4 v1, 0x3

    invoke-direct {v7, v1, v3, v0}, Lg82/m;-><init>(ILjava/lang/Object;Lp69/j;)V

    :cond_6f
    new-instance v0, Ld48/f;

    const/16 v1, 0x1a

    invoke-direct {v0, v9, v1}, Ld48/f;-><init>(Ljava/lang/Object;B)V

    const v1, -0x183912fb

    invoke-static {v1, v0, v12}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v17

    new-instance v1, Lh14/d9;

    move/from16 v10, p8

    const/4 v9, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    invoke-direct/range {v1 .. v18}, Lh14/d9;-><init>(Ljava/lang/String;ILh14/hn;Lg82/p;Lp69/j;Lg82/p;Lp69/l;ZZZLp69/b;ZLe0/fl;Li9/d;ZLi9/d;I)V

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    goto/16 :goto_21

    :cond_70
    new-instance v0, Lh14/fx;

    invoke-direct {v0}, Lh14/fx;-><init>()V

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    return-object v0

    :cond_71
    instance-of v0, v9, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$WholeFile;

    if-eqz v0, :cond_75

    const v0, -0x762bb831

    invoke-virtual {v2, v0}, Lh9/bf;->CD(I)V

    check-cast v9, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$WholeFile;

    iget-object v0, v9, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$WholeFile;->B:Le65/c6;

    iget-object v1, v9, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$WholeFile;->C:Ljava/lang/String;

    move-object/from16 v7, p6

    invoke-interface {v7, v0, v1}, Lp69/j;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Le65/bm;

    const/4 v9, 0x0

    if-eqz v7, :cond_72

    invoke-static {v7}, Le00/m4;->F(Le65/bm;)Lio/sentry/internal/debugmeta/d;

    move-result-object v9

    :cond_72
    const/4 v0, 0x0

    if-eqz p4, :cond_73

    iget-object v0, v10, Le00/gg;->KB:Lf60/d1;

    :cond_73
    if-eqz v9, :cond_74

    if-eqz v0, :cond_74

    iget-object v1, v9, Lio/sentry/internal/debugmeta/d;->CG:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    invoke-static {v1, v0, v2}, Le00/m4;->G(Ljava/lang/String;Lf60/d1;Lh9/m;)Le00/m2;

    move-result-object v0

    new-instance v1, Lh14/d9;

    invoke-static {v7, v2}, Ld72/nw;->C0(Le65/bm;Lh9/m;)Ljava/lang/String;

    move-result-object v2

    new-instance v7, Ld98/bs7;

    const/16 v10, 0xc

    invoke-direct {v7, v0, v9, v10}, Ld98/bs7;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    move-object/from16 v9, p34

    const v0, 0x258323a4

    invoke-static {v0, v7, v9}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v17

    const/4 v7, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const v18, 0x3ff7e

    invoke-direct/range {v1 .. v18}, Lh14/d9;-><init>(Ljava/lang/String;ILh14/hn;Lg82/p;Lp69/j;Lg82/p;Lp69/l;ZZZLp69/b;ZLe0/fl;Li9/d;ZLi9/d;I)V

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    goto/16 :goto_21

    :cond_74
    new-instance v0, Lh14/fx;

    invoke-direct {v0}, Lh14/fx;-><init>()V

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    return-object v0

    :cond_75
    instance-of v0, v9, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$StepTask;

    move-object/from16 v7, p9

    const/4 v8, 0x3

    if-eqz v0, :cond_7c

    const v0, -0x7620a61d

    invoke-virtual {v2, v0}, Lh9/bf;->CD(I)V

    if-eqz p4, :cond_76

    iget-object v3, v10, Le00/gg;->KD:Le00/lg;

    :cond_76
    move-object v0, v9

    check-cast v0, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$StepTask;

    iget-object v1, v0, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$StepTask;->B:Le65/c6;

    iget-object v0, v0, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$StepTask;->C:Ljava/lang/String;

    invoke-interface {v7, v1, v0}, Lp69/j;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lf88/jz;

    if-eqz v3, :cond_7b

    if-eqz v4, :cond_7b

    iget-object v0, v3, Le00/lg;->D:Ld98/b14;

    invoke-virtual {v0}, Ld98/b14;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v5

    iget-object v6, v3, Le00/lg;->B:Lf34/g;

    invoke-virtual {v2, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v3

    invoke-virtual {v2, v5}, Lh9/bf;->M(Z)Z

    move-result v0

    or-int/2addr v3, v0

    const/4 v1, 0x1

    if-le v12, v14, :cond_77

    invoke-virtual {v2, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_78

    :cond_77
    and-int/lit8 v0, p35, 0x6

    if-eq v0, v14, :cond_78

    const/4 v1, 0x0

    :cond_78
    or-int/2addr v1, v3

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v1, :cond_79

    if-ne v3, v11, :cond_7a

    :cond_79
    new-instance v3, Le89/v6;

    new-instance v0, Le00/g0;

    invoke-direct {v0, v13, v9, v8}, Le00/g0;-><init>(Lh14/h3;Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination;B)V

    invoke-direct {v3, v4, v5, v0}, Le89/v6;-><init>(Lf88/jz;ZLp69/b;)V

    invoke-virtual {v2, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_7a
    check-cast v3, Le89/v6;

    invoke-virtual {v6, v3, v2}, Lf34/g;->BS(Le89/v6;Lh9/m;)Le89/v5;

    move-result-object v0

    invoke-static {v0, v2}, Lcom/anthropic/claude/chat/bottomsheet/ck;->H(Le89/v5;Lh9/m;)Lh14/d9;

    move-result-object v1

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    goto/16 :goto_21

    :cond_7b
    new-instance v0, Lh14/fx;

    invoke-direct {v0}, Lh14/fx;-><init>()V

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    return-object v0

    :cond_7c
    instance-of v0, v9, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$TaskList;

    const/4 v6, 0x4

    if-eqz v0, :cond_84

    const v0, -0x76148a5b

    invoke-virtual {v2, v0}, Lh9/bf;->CD(I)V

    if-eqz p4, :cond_7d

    iget-object v4, v10, Le00/gg;->KD:Le00/lg;

    :cond_7d
    move-object v0, v9

    check-cast v0, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$TaskList;

    iget-object v1, v0, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$TaskList;->B:Le65/c6;

    iget-object v0, v0, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$TaskList;->C:Ljava/lang/String;

    invoke-interface {v7, v1, v0}, Lp69/j;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lf88/jz;

    if-eqz v4, :cond_83

    if-eqz v7, :cond_83

    iget-object v0, v4, Le00/lg;->C:Ld98/b14;

    invoke-virtual {v0}, Ld98/b14;->invoke()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lp83/f;

    iget-object v0, v4, Le00/lg;->D:Ld98/b14;

    invoke-virtual {v0}, Ld98/b14;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    iget-object v13, v4, Le00/lg;->B:Lf34/g;

    invoke-virtual {v2, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v2, v7}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v0, v2

    move-object/from16 v14, p34

    invoke-virtual {v14, v3}, Lh9/bf;->M(Z)Z

    move-result v4

    or-int/2addr v4, v0

    const/4 v2, 0x1

    if-le v12, v6, :cond_7e

    invoke-virtual {v14, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_7f

    :cond_7e
    and-int/lit8 v0, p35, 0x6

    if-eq v0, v6, :cond_7f

    const/4 v2, 0x0

    :cond_7f
    or-int/2addr v2, v4

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v0

    if-nez v2, :cond_80

    if-ne v0, v11, :cond_82

    :cond_80
    invoke-static {v1}, Lf04/f0;->D8(Ljava/util/List;)Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v4

    check-cast v4, Ljava/lang/Iterable;

    const/16 v0, 0xa

    invoke-static {v4, v0}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    move-result v0

    invoke-static {v0}, Lp52/bl;->B7(I)I

    move-result v0

    const/16 v2, 0x10

    invoke-static {v0, v2}, Lp76/v;->B(II)I

    move-result v0

    new-instance v6, Ljava/util/LinkedHashMap;

    invoke-direct {v6, v0}, Ljava/util/LinkedHashMap;-><init>(I)V

    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v16

    :goto_16
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_81

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map$Entry;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lk32/fm;

    iget-object v2, v2, Lk32/fm;->B:Ljava/lang/String;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lf88/jz;

    invoke-static {v2}, Lk32/fm;->B(Ljava/lang/String;)Lk32/fm;

    move-result-object v2

    invoke-static {v0, v2}, Lp51/j;->G(Ljava/lang/Object;Ljava/lang/Object;)Lp51/k;

    move-result-object v0

    iget-object v2, v0, Lp51/k;->CF:Ljava/lang/Object;

    iget-object v0, v0, Lp51/k;->CG:Ljava/lang/Object;

    invoke-interface {v6, v2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_16

    :cond_81
    new-instance v10, Ld99/c;

    const/16 v0, 0x1d

    invoke-direct {v10, v0}, Ld99/c;-><init>(B)V

    new-instance v0, Le89/v4;

    new-instance v4, Le00/fg;

    invoke-direct {v4, v7, v6, v8}, Le00/fg;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    new-instance v5, Ld25/p;

    move-object/from16 v8, p2

    const/16 v11, 0x19

    invoke-direct/range {v5 .. v11}, Ld25/p;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    move-object v2, v7

    invoke-direct/range {v0 .. v5}, Le89/v4;-><init>(Lp83/f;Lf88/jz;ZLe00/fg;Ld25/p;)V

    invoke-virtual {v14, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_82
    check-cast v0, Le89/v4;

    invoke-virtual {v13, v0, v14}, Lf34/g;->BR(Le89/v4;Lh9/m;)Le89/v5;

    move-result-object v0

    invoke-static {v0, v14}, Lcom/anthropic/claude/chat/bottomsheet/ck;->H(Le89/v5;Lh9/m;)Lh14/d9;

    move-result-object v1

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    goto/16 :goto_21

    :cond_83
    new-instance v0, Lh14/fx;

    invoke-direct {v0}, Lh14/fx;-><init>()V

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    return-object v0

    :cond_84
    instance-of v0, v9, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$ListedTaskPage;

    if-eqz v0, :cond_8d

    const v0, -0x75ee7b46

    invoke-virtual {v2, v0}, Lh9/bf;->CD(I)V

    if-eqz p4, :cond_85

    iget-object v3, v10, Le00/gg;->KD:Le00/lg;

    :cond_85
    if-eqz v3, :cond_87

    move-object v5, v9

    check-cast v5, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$ListedTaskPage;

    iget-object v0, v5, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$ListedTaskPage;->B:Le65/c6;

    iget-object v1, v5, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$ListedTaskPage;->D:Ljava/lang/String;

    invoke-interface {v7, v0, v1}, Lp69/j;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    move-object v1, v3

    if-nez v0, :cond_86

    const/4 v1, 0x0

    :cond_86
    if-eqz v1, :cond_87

    iget-object v0, v1, Le00/lg;->C:Ld98/b14;

    invoke-virtual {v0}, Ld98/b14;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp83/f;

    if-eqz v0, :cond_87

    invoke-static {v0}, Lf04/f0;->D8(Ljava/util/List;)Ljava/util/Map;

    move-result-object v0

    iget-object v1, v5, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$ListedTaskPage;->C:Ljava/lang/String;

    invoke-static {v1}, Lk32/fm;->B(Ljava/lang/String;)Lk32/fm;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lf88/jz;

    :cond_87
    if-eqz v3, :cond_8c

    if-eqz v4, :cond_8c

    iget-object v0, v3, Le00/lg;->D:Ld98/b14;

    invoke-virtual {v0}, Ld98/b14;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v5

    iget-object v6, v3, Le00/lg;->B:Lf34/g;

    invoke-virtual {v2, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v3

    invoke-virtual {v2, v5}, Lh9/bf;->M(Z)Z

    move-result v0

    or-int/2addr v3, v0

    const/4 v1, 0x1

    if-le v12, v14, :cond_88

    invoke-virtual {v2, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_89

    :cond_88
    and-int/lit8 v0, p35, 0x6

    if-eq v0, v14, :cond_89

    const/4 v1, 0x0

    :cond_89
    or-int/2addr v1, v3

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v1, :cond_8a

    if-ne v3, v11, :cond_8b

    :cond_8a
    new-instance v3, Le89/v6;

    new-instance v0, Le00/g0;

    invoke-direct {v0, v13, v9, v15}, Le00/g0;-><init>(Lh14/h3;Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination;B)V

    invoke-direct {v3, v4, v5, v0}, Le89/v6;-><init>(Lf88/jz;ZLp69/b;)V

    invoke-virtual {v2, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_8b
    check-cast v3, Le89/v6;

    invoke-virtual {v6, v3, v2}, Lf34/g;->BS(Le89/v6;Lh9/m;)Le89/v5;

    move-result-object v0

    invoke-static {v0, v2}, Lcom/anthropic/claude/chat/bottomsheet/ck;->H(Le89/v5;Lh9/m;)Lh14/d9;

    move-result-object v1

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    goto/16 :goto_21

    :cond_8c
    new-instance v0, Lh14/fx;

    invoke-direct {v0}, Lh14/fx;-><init>()V

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    return-object v0

    :cond_8d
    instance-of v0, v9, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$ListedTaskPageById;

    if-eqz v0, :cond_9b

    const v0, -0x75e2c273

    invoke-virtual {v2, v0}, Lh9/bf;->CD(I)V

    const/4 v8, 0x0

    if-eqz p4, :cond_8e

    iget-object v8, v10, Le00/gg;->KD:Le00/lg;

    :cond_8e
    if-eqz v8, :cond_94

    move-object v10, v9

    check-cast v10, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$ListedTaskPageById;

    iget-object v0, v10, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$ListedTaskPageById;->B:Le65/c6;

    iget-object v1, v10, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$ListedTaskPageById;->F:Ljava/lang/String;

    invoke-interface {v7, v0, v1}, Lp69/j;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    move-object v1, v8

    if-nez v0, :cond_8f

    const/4 v1, 0x0

    :cond_8f
    if-eqz v1, :cond_94

    iget-object v0, v1, Le00/lg;->C:Ld98/b14;

    invoke-virtual {v0}, Ld98/b14;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp83/f;

    if-eqz v0, :cond_94

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v16

    :cond_90
    :goto_17
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_93

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v17

    move-object/from16 v0, v17

    check-cast v0, Lf88/jz;

    iget-object v0, v0, Lf88/jz;->K3:Ljava/lang/String;

    iget-object v1, v10, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$ListedTaskPageById;->C:Ljava/lang/String;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_90

    move-object/from16 v3, v17

    if-eqz v4, :cond_92

    :cond_91
    const/4 v3, 0x0

    goto :goto_18

    :cond_92
    const/4 v4, 0x1

    goto :goto_17

    :cond_93
    if-eqz v4, :cond_91

    :goto_18
    check-cast v3, Lf88/jz;

    if-eqz v3, :cond_94

    iget-object v0, v3, Lf88/jz;->JX:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v0

    iget v1, v10, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$ListedTaskPageById;->D:I

    if-eq v0, v1, :cond_95

    :cond_94
    const/4 v3, 0x0

    :cond_95
    if-eqz v8, :cond_9a

    if-eqz v3, :cond_9a

    iget-object v0, v8, Le00/lg;->D:Ld98/b14;

    invoke-virtual {v0}, Ld98/b14;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v5

    iget-object v6, v8, Le00/lg;->B:Lf34/g;

    invoke-virtual {v2, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v4

    invoke-virtual {v2, v5}, Lh9/bf;->M(Z)Z

    move-result v0

    or-int/2addr v4, v0

    const/4 v1, 0x1

    if-le v12, v14, :cond_96

    invoke-virtual {v2, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_97

    :cond_96
    and-int/lit8 v0, p35, 0x6

    if-eq v0, v14, :cond_97

    const/4 v1, 0x0

    :cond_97
    or-int/2addr v1, v4

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v4

    if-nez v1, :cond_98

    if-ne v4, v11, :cond_99

    :cond_98
    new-instance v4, Le89/v6;

    new-instance v0, Le00/g0;

    const/4 v1, 0x1

    invoke-direct {v0, v13, v9, v1}, Le00/g0;-><init>(Lh14/h3;Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination;B)V

    invoke-direct {v4, v3, v5, v0}, Le89/v6;-><init>(Lf88/jz;ZLp69/b;)V

    invoke-virtual {v2, v4}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_99
    check-cast v4, Le89/v6;

    invoke-virtual {v6, v4, v2}, Lf34/g;->BS(Le89/v6;Lh9/m;)Le89/v5;

    move-result-object v0

    invoke-static {v0, v2}, Lcom/anthropic/claude/chat/bottomsheet/ck;->H(Le89/v5;Lh9/m;)Lh14/d9;

    move-result-object v1

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    goto/16 :goto_21

    :cond_9a
    new-instance v0, Lh14/fx;

    invoke-direct {v0}, Lh14/fx;-><init>()V

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    return-object v0

    :cond_9b
    instance-of v0, v9, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$Thinking;

    move-object v4, v2

    move-object v7, v2

    move-object/from16 v8, p23

    const/16 v5, 0x186

    if-eqz v0, :cond_a2

    const v0, -0x75d136d7

    invoke-virtual {v2, v0}, Lh9/bf;->CD(I)V

    const/4 v0, 0x0

    if-eqz p4, :cond_9c

    iget-object v0, v10, Le00/gg;->L0:Le92/kd;

    :cond_9c
    const/4 v11, 0x0

    if-nez v0, :cond_9d

    const v0, -0x75d15db7

    invoke-virtual {v2, v0}, Lh9/bf;->CD(I)V

    :goto_19
    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    goto :goto_1a

    :cond_9d
    const v1, 0x6fcff4b8

    invoke-virtual {v2, v1}, Lh9/bf;->CD(I)V

    move-object v1, v9

    check-cast v1, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$Thinking;

    iget-object v1, v1, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$Thinking;->B:Le65/c6;

    invoke-virtual {v0, v1, v2, v3}, Le92/kd;->C(Le65/c6;Lh9/m;I)V

    goto :goto_19

    :goto_1a
    move-object v0, v9

    check-cast v0, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$Thinking;

    iget-object v1, v0, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$Thinking;->B:Le65/c6;

    move-object/from16 v2, p10

    invoke-interface {v2, v1}, Lp69/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Le65/c1;

    if-nez v2, :cond_9e

    new-instance v0, Lh14/fx;

    invoke-direct {v0}, Lh14/fx;-><init>()V

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    return-object v0

    :cond_9e
    const v1, 0x7f140d10

    invoke-static {v1, v4}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v3

    if-eqz p4, :cond_9f

    iget-boolean v0, v10, Le00/gg;->K2:Z

    const/4 v1, 0x1

    if-eq v0, v1, :cond_a0

    :cond_9f
    const/4 v1, 0x0

    :cond_a0
    invoke-static {v3, v6, v1, v4, v15}, Lf44/ll;->BW(Ljava/lang/String;Ljava/lang/String;ZLh9/m;I)Lf16/db4;

    move-result-object v0

    iget-object v0, v0, Lf16/db4;->CF:Ljava/lang/Object;

    check-cast v0, Lf44/lk;

    if-nez v0, :cond_a1

    const v1, 0x6fd02c1b

    invoke-virtual {v4, v1}, Lh9/bf;->CD(I)V

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    goto :goto_1b

    :cond_a1
    const v1, 0x6fd02e84

    invoke-virtual {v4, v1}, Lh9/bf;->CD(I)V

    new-instance v1, Ld81/q;

    const/16 v3, 0x18

    invoke-direct {v1, v3}, Ld81/q;-><init>(B)V

    invoke-static {v4, v1}, Lg51/r;->B(Lh9/m;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lp69/j;

    const-string v1, "thought"

    invoke-virtual/range {v0 .. v5}, Lf44/lk;->C(Ljava/lang/String;Ljava/lang/Object;Lp69/j;Lh9/m;I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Le65/c1;

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    :goto_1b
    new-instance v1, Lh14/d9;

    new-instance v3, Ld48/c;

    move-object/from16 v4, p4

    move-object v5, v9

    move-object v7, v2

    const/16 v9, 0x13

    invoke-direct/range {v3 .. v9}, Ld48/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    move-object/from16 v4, p34

    const v5, -0x309ffc12

    invoke-static {v5, v3, v4}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v3

    invoke-static {v0, v3}, Lcom/anthropic/claude/chat/bottomsheet/ck;->K(Lf44/lk;Li9/d;)Lg82/m;

    move-result-object v7

    new-instance v0, Ld98/bs7;

    move-object/from16 v5, p29

    const/16 v3, 0xb

    invoke-direct {v0, v2, v5, v3}, Ld98/bs7;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    const v2, 0x4a2d1230    # 2835596.0f

    invoke-static {v2, v0, v4}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v17

    move-object v2, v6

    move/from16 v10, v19

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    invoke-direct/range {v1 .. v18}, Lh14/d9;-><init>(Ljava/lang/String;ILh14/hn;Lg82/p;Lp69/j;Lg82/p;Lp69/l;ZZZLp69/b;ZLe0/fl;Li9/d;ZLi9/d;I)V

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    goto/16 :goto_21

    :cond_a2
    instance-of v0, v9, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$Narration;

    if-eqz v0, :cond_aa

    const v0, -0x75baca45

    invoke-virtual {v2, v0}, Lh9/bf;->CD(I)V

    move-object v3, v9

    check-cast v3, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$Narration;

    iget-object v0, v3, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$Narration;->B:Le65/c6;

    move-object/from16 v1, p11

    invoke-interface {v1, v0}, Lp69/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Le65/c0;

    if-nez v2, :cond_a3

    new-instance v0, Lh14/fx;

    invoke-direct {v0}, Lh14/fx;-><init>()V

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    return-object v0

    :cond_a3
    invoke-virtual {v4, v10}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v5

    const/4 v1, 0x1

    if-le v12, v14, :cond_a4

    invoke-virtual {v4, v9}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_a5

    :cond_a4
    and-int/lit8 v0, p35, 0x6

    if-eq v0, v14, :cond_a5

    const/4 v1, 0x0

    :cond_a5
    or-int/2addr v1, v5

    invoke-virtual {v4, v2}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    or-int/2addr v0, v1

    new-instance v1, Lcom/anthropic/claude/chat/bottomsheet/cj;

    invoke-direct {v1, v10, v9, v2}, Lcom/anthropic/claude/chat/bottomsheet/cj;-><init>(Le00/gg;Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination;Le65/c0;)V

    invoke-static {v4, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/g;

    const-string v1, "narration_opened"

    const/4 v12, 0x6

    invoke-static {v1, v0, v4, v12}, Ll01/b;->C(Ljava/lang/String;Lp69/g;Lh9/m;I)V

    const v0, 0x7f140f77

    invoke-static {v0, v4}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v3

    if-eqz p4, :cond_a6

    iget-boolean v0, v10, Le00/gg;->K2:Z

    const/4 v1, 0x1

    if-eq v0, v1, :cond_a7

    :cond_a6
    const/4 v1, 0x0

    :cond_a7
    invoke-static {v3, v6, v1, v4, v15}, Lf44/ll;->BW(Ljava/lang/String;Ljava/lang/String;ZLh9/m;I)Lf16/db4;

    move-result-object v0

    iget-object v0, v0, Lf16/db4;->CF:Ljava/lang/Object;

    check-cast v0, Lf44/lk;

    if-nez v0, :cond_a8

    const v1, 0x6fd0ee5b

    invoke-virtual {v4, v1}, Lh9/bf;->CD(I)V

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    goto :goto_1c

    :cond_a8
    const v1, -0x75b1c02b

    invoke-virtual {v4, v1}, Lh9/bf;->CD(I)V

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v11, :cond_a9

    new-instance v3, Lh95/b9;

    new-instance v1, Ld98/zk;

    new-instance v5, Lh95/c;

    invoke-direct {v5}, Lh95/c;-><init>()V

    const/16 v11, 0x1c

    invoke-direct {v1, v5, v11}, Ld98/zk;-><init>(Ljava/lang/Object;B)V

    invoke-direct {v3, v1, v15, v12}, Lh95/b9;-><init>(Lp69/g;Lh25/q;I)V

    invoke-virtual {v4, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_a9
    check-cast v3, Lh95/b9;

    invoke-virtual {v4, v3}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    new-instance v5, Ld98/c40;

    invoke-direct {v5, v3, v14}, Ld98/c40;-><init>(Ljava/lang/Object;B)V

    invoke-static {v4, v1, v5}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lp69/j;

    const-string v1, "note"

    const/4 v5, 0x6

    invoke-virtual/range {v0 .. v5}, Lf44/lk;->C(Ljava/lang/String;Ljava/lang/Object;Lp69/j;Lh9/m;I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Le65/c0;

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    :goto_1c
    new-instance v1, Lh14/d9;

    new-instance v3, Ld48/c;

    move-object/from16 v4, p4

    move-object v5, v9

    move-object v7, v2

    const/16 v9, 0x14

    invoke-direct/range {v3 .. v9}, Ld48/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    move-object/from16 v4, p34

    const v5, 0xd1c3a8d

    invoke-static {v5, v3, v4}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v3

    invoke-static {v0, v3}, Lcom/anthropic/claude/chat/bottomsheet/ck;->K(Lf44/lk;Li9/d;)Lg82/m;

    move-result-object v7

    new-instance v0, Le00/c1;

    move-object/from16 v3, p30

    move-object/from16 v5, p29

    invoke-direct {v0, v2, v3, v5, v12}, Le00/c1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    const v2, -0x7816b731

    invoke-static {v2, v0, v4}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v17

    move-object v2, v6

    move/from16 v10, v19

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    invoke-direct/range {v1 .. v18}, Lh14/d9;-><init>(Ljava/lang/String;ILh14/hn;Lg82/p;Lp69/j;Lg82/p;Lp69/l;ZZZLp69/b;ZLe0/fl;Li9/d;ZLi9/d;I)V

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    goto/16 :goto_21

    :cond_aa
    instance-of v0, v9, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$Sources;

    if-eqz v0, :cond_c1

    const v0, -0x759fb5c6

    invoke-virtual {v2, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v2, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v3

    const/4 v1, 0x1

    if-le v12, v14, :cond_ab

    invoke-virtual {v2, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_ac

    :cond_ab
    and-int/lit8 v0, p35, 0x6

    if-eq v0, v14, :cond_ac

    const/4 v1, 0x0

    :cond_ac
    or-int/2addr v1, v3

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v17

    if-nez v1, :cond_ad

    move-object/from16 v0, v17

    if-ne v0, v11, :cond_ae

    :cond_ad
    invoke-static/range {p7 .. p7}, Lp52/b3;->B6(Ljava/lang/Iterable;)Ljava/util/ArrayList;

    move-result-object v0

    move-object v1, v9

    check-cast v1, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$Sources;

    iget-object v2, v1, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$Sources;->B:Le65/c6;

    iget-object v1, v1, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$Sources;->C:Ljava/lang/String;

    invoke-static {v0, v2, v1}, Ld74/x;->B7(Ljava/util/List;Le65/c6;Ljava/lang/String;)Le65/br;

    move-result-object v17

    move-object/from16 v0, v17

    invoke-virtual {v4, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_ae
    check-cast v17, Le65/br;

    if-nez v17, :cond_af

    new-instance v0, Lh14/fx;

    invoke-direct {v0}, Lh14/fx;-><init>()V

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    return-object v0

    :cond_af
    move-object/from16 v8, v17

    iget-object v0, v8, Le65/br;->CK:Ljava/util/List;

    invoke-virtual {v4, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    move-object/from16 v1, p12

    invoke-virtual {v4, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v2

    if-nez v0, :cond_b0

    if-ne v2, v11, :cond_b1

    :cond_b0
    invoke-static/range {v17 .. v17}, Ld74/x;->BF(Le65/br;)Ljava/util/ArrayList;

    move-result-object v0

    invoke-static/range {p12 .. p12}, Lf89/p;->Q(Lg35/j;)Li13/cb;

    move-result-object v1

    invoke-static {v0, v1}, Lk09/cc;->Z(Ljava/util/ArrayList;Li13/cb;)Ljava/util/ArrayList;

    move-result-object v2

    invoke-virtual {v4, v2}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_b1
    check-cast v2, Ljava/util/List;

    move-object v0, v9

    check-cast v0, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$Sources;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v8, v4}, Le55/cp;->Q(Le65/br;Lh9/m;)Ljava/lang/String;

    move-result-object v6

    if-eqz p4, :cond_b2

    iget-boolean v0, v10, Le00/gg;->K2:Z

    const/4 v1, 0x1

    if-eq v0, v1, :cond_b3

    :cond_b2
    const/4 v1, 0x0

    :cond_b3
    invoke-static {v3, v6, v1, v4, v15}, Lf44/ll;->BW(Ljava/lang/String;Ljava/lang/String;ZLh9/m;I)Lf16/db4;

    move-result-object v20

    move-object/from16 v0, v20

    iget-object v0, v0, Lf16/db4;->CF:Ljava/lang/Object;

    check-cast v0, Lf44/lk;

    if-nez v0, :cond_b4

    const v1, 0x6fd1de1b

    invoke-virtual {v4, v1}, Lh9/bf;->CD(I)V

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    move-object v1, v2

    goto :goto_1d

    :cond_b4
    const v1, 0x6fd1e097

    invoke-virtual {v4, v1}, Lh9/bf;->CD(I)V

    new-instance v1, Ld81/q;

    const/16 v3, 0x19

    invoke-direct {v1, v3}, Ld81/q;-><init>(B)V

    invoke-static {v4, v1}, Lg51/r;->B(Lh9/m;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lp69/j;

    const-string v1, "sources"

    invoke-virtual/range {v0 .. v5}, Lf44/lk;->C(Ljava/lang/String;Ljava/lang/Object;Lp69/j;Lh9/m;I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/List;

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    :goto_1d
    iget-object v5, v8, Le65/br;->JX:Ljava/lang/String;

    if-nez v5, :cond_b5

    const v0, -0x7592670c

    invoke-virtual {v4, v0}, Lh9/bf;->CD(I)V

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    const/4 v5, 0x0

    goto :goto_1f

    :cond_b5
    const v3, -0x7592670b

    invoke-virtual {v4, v3}, Lh9/bf;->CD(I)V

    if-nez v0, :cond_b6

    const v0, 0x30c52e8d

    invoke-virtual {v4, v0}, Lh9/bf;->CD(I)V

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    goto :goto_1e

    :cond_b6
    const v3, 0x30c53091

    invoke-virtual {v4, v3}, Lh9/bf;->CD(I)V

    new-instance v3, Ld81/q;

    const/16 v4, 0x1a

    invoke-direct {v3, v4}, Ld81/q;-><init>(B)V

    invoke-static {v7, v3}, Lg51/r;->B(Lh9/m;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lp69/j;

    const-string v4, "query"

    move-object v3, v0

    const/16 v8, 0x186

    invoke-virtual/range {v3 .. v8}, Lf44/lk;->C(Ljava/lang/String;Ljava/lang/Object;Lp69/j;Lh9/m;I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    :goto_1e
    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    :goto_1f
    move-object/from16 v4, p13

    invoke-virtual {v7, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v7, v2}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v0, v3

    new-instance v3, Ld50/dq;

    const/16 v6, 0x10

    invoke-direct {v3, v4, v2, v6}, Ld50/dq;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v7, v0, v3}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/g;

    invoke-static {v0, v7, v15}, Ll01/b;->D(Lp69/g;Lh9/m;I)V

    invoke-virtual/range {v17 .. v17}, Le65/br;->D()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_ba

    invoke-static {v0}, Lk32/fm;->B(Ljava/lang/String;)Lk32/fm;

    move-result-object v3

    const/4 v0, 0x0

    if-eqz p4, :cond_b7

    iget-object v0, v10, Le00/gg;->K9:Lf41/g8;

    :cond_b7
    if-eqz v0, :cond_b8

    invoke-virtual/range {v17 .. v17}, Le65/br;->Q()Z

    move-result v0

    if-eqz v0, :cond_b8

    invoke-virtual/range {v17 .. v17}, Le65/br;->MM()Z

    move-result v0

    if-nez v0, :cond_b8

    invoke-interface/range {v17 .. v17}, Le65/l;->VK()Z

    move-result v0

    if-eqz v0, :cond_b9

    :cond_b8
    const/4 v3, 0x0

    :cond_b9
    if-eqz v3, :cond_ba

    iget-object v15, v3, Lk32/fm;->B:Ljava/lang/String;

    :cond_ba
    if-nez v15, :cond_bb

    const v0, -0x758ab7a3

    invoke-virtual {v7, v0}, Lh9/bf;->CD(I)V

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    const/4 v7, 0x0

    goto :goto_20

    :cond_bb
    const v0, -0x758ab7a2

    invoke-virtual {v7, v0}, Lh9/bf;->CD(I)V

    move-object/from16 v0, p21

    invoke-virtual {v7, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v3

    invoke-virtual {v7, v13}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    or-int/2addr v3, v0

    const/4 v2, 0x1

    if-le v12, v14, :cond_bc

    invoke-virtual {v7, v9}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_bd

    :cond_bc
    and-int/lit8 v0, p35, 0x6

    if-eq v0, v14, :cond_bd

    const/4 v2, 0x0

    :cond_bd
    or-int/2addr v2, v3

    invoke-virtual {v7, v15}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    or-int/2addr v0, v2

    new-instance v11, Ld71/rk;

    move-object/from16 v12, p21

    move-object v14, v9

    const/16 v16, 0x1d

    invoke-direct/range {v11 .. v16}, Ld71/rk;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v7, v0, v11}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lp69/b;

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    :goto_20
    move-object/from16 v0, v20

    iget-object v11, v0, Lf16/db4;->CG:Ljava/lang/Object;

    check-cast v11, Ljava/lang/String;

    iget-object v0, v0, Lf16/db4;->CH:Ljava/lang/Object;

    check-cast v0, Lp69/j;

    const/4 v12, 0x0

    if-eqz v0, :cond_be

    new-instance v12, Lg82/m;

    const/4 v2, 0x0

    const/4 v3, 0x3

    invoke-direct {v12, v3, v2, v0}, Lg82/m;-><init>(ILjava/lang/Object;Lp69/j;)V

    :cond_be
    new-instance v0, Ld98/x7;

    move-object/from16 v2, p31

    move-object/from16 v3, p26

    move-object/from16 v4, p25

    move-object v6, v5

    move-object/from16 v5, p32

    move-object/from16 v8, v17

    move-object v9, v10

    move-object/from16 v10, p28

    invoke-direct/range {v0 .. v10}, Ld98/x7;-><init>(Ljava/util/List;Lp69/b;Lp69/g;Lp69/g;Lp69/j;Ljava/lang/String;Lp69/b;Le65/br;Le00/gg;Lp69/j;)V

    move-object/from16 v2, p34

    const v1, -0x3a5a8092

    invoke-static {v1, v0, v2}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v17

    new-instance v1, Lh14/d9;

    move-object v2, v11

    move-object v7, v12

    move/from16 v10, v19

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    invoke-direct/range {v1 .. v18}, Lh14/d9;-><init>(Ljava/lang/String;ILh14/hn;Lg82/p;Lp69/j;Lg82/p;Lp69/l;ZZZLp69/b;ZLe0/fl;Li9/d;ZLi9/d;I)V

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    :goto_21
    move-object/from16 v2, p34

    if-nez v1, :cond_bf

    const v0, -0x756234af

    invoke-virtual {v2, v0}, Lh9/bf;->CD(I)V

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    const/4 v0, 0x0

    goto :goto_22

    :cond_bf
    const v0, 0x6fd38ab0    # 1.30938E29f

    invoke-virtual {v2, v0}, Lh9/bf;->CD(I)V

    move/from16 v0, p14

    invoke-static {v1, v0, v2}, Le00/bc_;->G(Lh14/d9;ZLh9/m;)Lh14/d9;

    move-result-object v0

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    :goto_22
    if-nez v0, :cond_c0

    const v0, -0x7561486e

    invoke-virtual {v2, v0}, Lh9/bf;->CD(I)V

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    const/4 v0, 0x0

    goto :goto_23

    :cond_c0
    const v1, 0x6fd3924f

    invoke-virtual {v2, v1}, Lh9/bf;->CD(I)V

    invoke-static {v0, v2}, Lf44/lv;->CN(Lh14/d9;Lh9/m;)Lh14/d9;

    move-result-object v0

    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    :goto_23
    invoke-virtual/range {p34 .. p34}, Lh9/bf;->B4()V

    return-object v0

    :cond_c1
    const v0, 0x6fbf3082

    invoke-static {v0, v2}, Ld98/fq;->R(ILh9/bf;)Lkotlin/NoWhenBranchMatchedException;

    move-result-object v0

    throw v0
.end method

.method public static final D(Le6/b1;Lp70/b5;Ljava/util/List;Lp69/j;Ljava/lang/String;Le89/q;Ljava/util/Set;Lp69/g;ZLp83/g;Le00/gg;Lp69/g;Lp69/l;Lh14/fw;Ljava/util/List;I)V
    .locals 20

    invoke-interface/range {p14 .. p14}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v19

    :cond_0
    :goto_0
    invoke-interface/range {v19 .. v19}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface/range {v19 .. v19}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Le00/k7;

    iget-object v5, v0, Le00/k7;->B:Le89/q;

    iget v0, v0, Le00/k7;->C:I

    move-object/from16 v6, p1

    move-object/from16 v7, p2

    move-object/from16 v8, p3

    move-object/from16 v9, p4

    move-object/from16 v10, p5

    move-object/from16 v11, p0

    move-object/from16 v12, p6

    move-object/from16 v13, p7

    move/from16 v14, p8

    move-object/from16 v15, p9

    move-object/from16 v16, p10

    move-object/from16 v17, p11

    move/from16 v18, v0

    invoke-static/range {v6 .. v18}, Lcom/anthropic/claude/chat/bottomsheet/ck;->F(Lp70/b5;Ljava/util/List;Lp69/j;Ljava/lang/String;Le89/q;Le6/b1;Ljava/util/Set;Lp69/g;ZLp83/g;Le00/gg;Lp69/g;I)V

    if-eqz v5, :cond_0

    iget-object v0, v5, Le89/q;->JX:Ljava/lang/String;

    new-instance v1, Le00/c1;

    move-object/from16 v2, p12

    move-object/from16 v3, p13

    const/16 v4, 0xc

    invoke-direct {v1, v2, v5, v3, v4}, Le00/c1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    new-instance v2, Li9/d;

    const v3, 0x752a5c3a

    const/4 v4, 0x1

    invoke-direct {v2, v3, v1, v4}, Li9/d;-><init>(ILjava/lang/Object;Z)V

    const/4 v3, 0x0

    const/4 v4, 0x2

    invoke-static {v11, v0, v3, v2, v4}, Le6/b1;->D(Le6/b1;Ljava/lang/Object;Ljava/lang/Object;Lp69/k;I)V

    goto :goto_0

    :cond_1
    move/from16 p12, p15

    move-object/from16 v0, p0

    move-object/from16 p0, p1

    move-object/from16 p1, p2

    move-object/from16 p2, p3

    move-object/from16 p3, p4

    move-object/from16 p4, p5

    move-object/from16 p5, v0

    invoke-static/range {p0 .. p12}, Lcom/anthropic/claude/chat/bottomsheet/ck;->F(Lp70/b5;Ljava/util/List;Lp69/j;Ljava/lang/String;Le89/q;Le6/b1;Ljava/util/Set;Lp69/g;ZLp83/g;Le00/gg;Lp69/g;I)V

    return-void
.end method

.method public static final F(Lp70/b5;Ljava/util/List;Lp69/j;Ljava/lang/String;Le89/q;Le6/b1;Ljava/util/Set;Lp69/g;ZLp83/g;Le00/gg;Lp69/g;I)V
    .locals 7

    move-object v3, p7

    move v4, p8

    move-object p7, p0

    iget v0, p0, Lp70/b5;->CF:I

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v1

    move/from16 v2, p12

    invoke-static {v2, v0, v1}, Lp76/v;->K(III)I

    move-result p8

    iget v0, p0, Lp70/b5;->CF:I

    invoke-interface {p1, v0, p8}, Ljava/util/List;->subList(II)Ljava/util/List;

    move-result-object v1

    iget v0, p0, Lp70/b5;->CF:I

    const/4 v5, 0x0

    if-nez v0, :cond_0

    if-eqz p2, :cond_0

    if-nez p3, :cond_0

    if-nez p4, :cond_0

    const/high16 v5, 0x41400000    # 12.0f

    :cond_0
    move-object/from16 p2, p10

    const/4 v6, 0x0

    if-eqz p10, :cond_1

    iget-object v6, p2, Le00/gg;->K5:Lp69/l;

    :cond_1
    const/4 p0, 0x0

    if-eqz p10, :cond_2

    iget-object p0, p2, Le00/gg;->K6:Lp69/l;

    :cond_2
    const/4 p1, 0x0

    if-eqz p10, :cond_3

    iget-object p1, p2, Le00/gg;->KC:Lp69/l;

    :cond_3
    const/4 p3, 0x0

    if-eqz p10, :cond_4

    iget-object p3, p2, Le00/gg;->KR:Le89/sb;

    :cond_4
    const/4 p4, 0x0

    if-eqz p10, :cond_5

    iget-object p4, p2, Le00/gg;->KZ:Le89/vn;

    :cond_5
    if-eqz p10, :cond_6

    iget-boolean v0, p2, Le00/gg;->K2:Z

    const/4 v2, 0x1

    if-eq v0, v2, :cond_7

    :cond_6
    const/4 v2, 0x0

    :cond_7
    move-object v0, p5

    move-object/from16 p2, p11

    move p5, v2

    move-object v2, p6

    move p6, v5

    move-object/from16 v5, p9

    invoke-static/range {v0 .. v13}, Le94/t;->T(Le6/b1;Ljava/util/List;Ljava/util/Set;Lp69/g;ZLp83/g;Lp69/l;Lp69/l;Lp69/l;Lp69/g;Le89/sb;Le89/vn;ZF)V

    iput p8, p7, Lp70/b5;->CF:I

    return-void
.end method

.method public static final G(Lh14/h3;ZLh9/m;I)V
    .locals 4

    check-cast p2, Lh9/bf;

    const v0, -0x2cfa4dd

    invoke-virtual {p2, v0}, Lh9/bf;->CG(I)Lh9/m;

    invoke-static {p2, p0, p3, p3}, Lg51/d;->H4(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {p2, p1, p3, v0}, Lg51/d;->W(Ljava/lang/Object;ZII)I

    move-result v3

    invoke-static {p2, v3}, Lg51/d;->J6(Ljava/lang/Object;I)Z

    move-result v0

    const/4 v2, 0x0

    if-eqz v0, :cond_1

    if-eqz p1, :cond_0

    const v0, 0x72862add

    invoke-virtual {p2, v0}, Lh9/bf;->CD(I)V

    sget-object v0, Ll01/n;->C:Lh9/b7;

    invoke-virtual {p2, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    xor-int/lit8 v0, v0, 0x1

    invoke-virtual {p2, v2}, Lh9/bf;->Z(Z)V

    goto :goto_0

    :cond_0
    const v0, -0x21c0ca68

    invoke-virtual {p2, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {p2, v2}, Lh9/bf;->Z(Z)V

    const/4 v0, 0x0

    :goto_0
    shl-int/lit8 v1, v3, 0x3

    and-int/lit8 v1, v1, 0x70

    invoke-virtual {p0, v0, p2, v1}, Lh14/h3;->C(ZLh9/m;I)V

    goto :goto_1

    :cond_1
    invoke-virtual {p2}, Lh9/bf;->C4()V

    :goto_1
    invoke-virtual {p2}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_2

    new-instance v1, Le00/fz;

    invoke-direct {v1, p0, p1, p3, v2}, Le00/fz;-><init>(Lh14/h3;ZIB)V

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_2
    return-void
.end method

.method public static final H(Le89/v5;Lh9/m;)Lh14/d9;
    .locals 18

    move-object/from16 v3, p0

    iget-object v1, v3, Le89/v5;->B:Ljava/lang/String;

    iget-object v0, v3, Le89/v5;->C:Lp69/j;

    const/4 v6, 0x0

    if-eqz v0, :cond_0

    new-instance v6, Lg82/m;

    const/4 v2, 0x3

    const/4 v4, 0x0

    invoke-direct {v6, v2, v4, v0}, Lg82/m;-><init>(ILjava/lang/Object;Lp69/j;)V

    :cond_0
    new-instance v0, Ld48/f;

    const/16 v2, 0x1b

    invoke-direct {v0, v3, v2}, Ld48/f;-><init>(Ljava/lang/Object;B)V

    move-object/from16 v2, p1

    const v3, -0x45524a1e

    invoke-static {v3, v0, v2}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v16

    new-instance v0, Lh14/d9;

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x1

    const v17, 0x1ff5e

    invoke-direct/range {v0 .. v17}, Lh14/d9;-><init>(Ljava/lang/String;ILh14/hn;Lg82/p;Lp69/j;Lg82/p;Lp69/l;ZZZLp69/b;ZLe0/fl;Li9/d;ZLi9/d;I)V

    return-object v0
.end method

.method public static final J(Le00/gg;Le00/ld;)Le00/gg;
    .locals 36

    if-eqz p1, :cond_0

    move-object/from16 v1, p1

    iget-object v0, v1, Le00/ld;->JX:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_0

    iget v2, v1, Le00/ld;->JZ:I

    move-object/from16 v0, p0

    iget-object v1, v0, Le00/gg;->JX:Lp69/k;

    move-object/from16 v35, v1

    iget-object v3, v0, Le00/gg;->JZ:Lp69/k;

    iget-boolean v4, v0, Le00/gg;->K0:Z

    iget-boolean v5, v0, Le00/gg;->K1:Z

    iget-boolean v6, v0, Le00/gg;->K2:Z

    iget-object v7, v0, Le00/gg;->K3:Lp69/k;

    iget-boolean v8, v0, Le00/gg;->K4:Z

    iget-object v9, v0, Le00/gg;->K5:Lp69/l;

    iget-object v10, v0, Le00/gg;->K6:Lp69/l;

    iget-object v11, v0, Le00/gg;->K7:Lp69/b;

    iget-object v12, v0, Le00/gg;->K8:Lp69/b;

    iget-object v13, v0, Le00/gg;->K9:Lf41/g8;

    iget-object v14, v0, Le00/gg;->KB:Lf60/d1;

    iget-object v15, v0, Le00/gg;->KC:Lp69/l;

    iget-object v1, v0, Le00/gg;->KD:Le00/lg;

    move-object/from16 v16, v1

    iget-object v1, v0, Le00/gg;->KF:Lp69/j;

    move-object/from16 v17, v1

    iget-object v1, v0, Le00/gg;->KG:Lp69/g;

    move-object/from16 v18, v1

    iget-object v1, v0, Le00/gg;->KH:Lp69/g;

    move-object/from16 v19, v1

    iget-object v1, v0, Le00/gg;->KJ:Lp69/g;

    move-object/from16 v20, v1

    iget-object v1, v0, Le00/gg;->KK:Lp69/g;

    move-object/from16 v21, v1

    iget-object v1, v0, Le00/gg;->KL:Lp69/g;

    move-object/from16 v22, v1

    iget-object v1, v0, Le00/gg;->KM:Lp69/g;

    move-object/from16 v23, v1

    iget-object v1, v0, Le00/gg;->KN:Lp69/k;

    move-object/from16 v24, v1

    iget-object v1, v0, Le00/gg;->KP:Lp69/g;

    move-object/from16 v25, v1

    iget-object v1, v0, Le00/gg;->KQ:Lp69/g;

    move-object/from16 v26, v1

    iget-object v1, v0, Le00/gg;->KR:Le89/sb;

    move-object/from16 v27, v1

    iget-object v1, v0, Le00/gg;->KS:Lp69/j;

    move-object/from16 v28, v1

    iget-object v1, v0, Le00/gg;->KT:Lp69/g;

    move-object/from16 v29, v1

    iget-object v1, v0, Le00/gg;->KV:Lp69/j;

    move-object/from16 v30, v1

    iget-object v1, v0, Le00/gg;->KW:Lp69/g;

    move-object/from16 v31, v1

    iget-object v1, v0, Le00/gg;->KX:Lp69/m;

    move-object/from16 v32, v1

    iget-object v1, v0, Le00/gg;->KZ:Le89/vn;

    move-object/from16 v33, v1

    iget-object v0, v0, Le00/gg;->L0:Le92/kd;

    move-object/from16 v34, v0

    new-instance v0, Le00/gg;

    move-object/from16 v1, v35

    invoke-direct/range {v0 .. v34}, Le00/gg;-><init>(Lp69/k;ILp69/k;ZZZLp69/k;ZLp69/l;Lp69/l;Lp69/b;Lp69/b;Lf41/g8;Lf60/d1;Lp69/l;Le00/lg;Lp69/j;Lp69/g;Lp69/g;Lp69/g;Lp69/g;Lp69/g;Lp69/g;Lp69/k;Lp69/g;Lp69/g;Le89/sb;Lp69/j;Lp69/g;Lp69/j;Lp69/g;Lp69/m;Le89/vn;Le92/kd;)V

    return-object v0

    :cond_0
    return-object p0
.end method

.method public static final K(Lf44/lk;Li9/d;)Lg82/m;
    .locals 7

    const/4 v3, 0x3

    const/4 v4, 0x0

    if-nez p0, :cond_0

    new-instance v0, Lg82/m;

    invoke-direct {v0, v3, v4, p1}, Lg82/m;-><init>(ILjava/lang/Object;Lp69/j;)V

    return-object v0

    :cond_0
    new-instance v0, Lg82/m;

    new-instance v1, Le00/cc;

    invoke-direct {v1, p0, p1}, Le00/cc;-><init>(Lf44/lk;Li9/d;)V

    new-instance v2, Li9/d;

    const v5, -0x744da1f9

    const/4 v6, 0x1

    invoke-direct {v2, v5, v1, v6}, Li9/d;-><init>(ILjava/lang/Object;Z)V

    invoke-direct {v0, v3, v4, v2}, Lg82/m;-><init>(ILjava/lang/Object;Lp69/j;)V

    return-object v0
.end method
