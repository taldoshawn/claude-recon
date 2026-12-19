.class public abstract Lcom/anthropic/claude/chat/bottomsheet/bq;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final B:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ViewCollapsedTools;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ViewCollapsedTools;

    sget-object v1, Lp52/b9;->CF:Lp52/b9;

    const/4 v2, 0x0

    const/16 v3, 0xe

    invoke-direct {v0, v1, v2, v3}, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ViewCollapsedTools;-><init>(Ljava/util/List;Le65/c6;I)V

    sput-object v0, Lcom/anthropic/claude/chat/bottomsheet/bq;->B:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ViewCollapsedTools;

    return-void
.end method

.method public static final B(Ld98/mm;ZLe32/k0;Ll08/j;Ld98/bb2;Lp69/b;Lp69/b;Ld98/c58;Le52/fd;Le92/gt;Lp69/g;Lp69/l;Lp25/bd;Lp69/k;Lp69/g;Lp69/g;Lp69/b;Lp69/g;Lp69/b;Lp69/b;Lp69/b;ZLh9/m;III)V
    .locals 40

    move-object/from16 v8, p22

    move-object/from16 v5, p0

    iget-object v4, v5, Ld98/mm;->XB:Le89/gj;

    check-cast v8, Lh9/bf;

    const v0, -0x574b332b

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    and-int/lit8 v0, p23, 0x6

    move/from16 v11, p23

    if-nez v0, :cond_1

    invoke-virtual {v8, v5}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/4 v11, 0x2

    if-eqz v0, :cond_0

    const/4 v11, 0x4

    :cond_0
    or-int v11, v11, p23

    :cond_1
    and-int/lit8 v0, p23, 0x30

    if-nez v0, :cond_3

    move/from16 v0, p1

    invoke-virtual {v8, v0}, Lh9/bf;->M(Z)Z

    move-result v0

    const/16 v1, 0x10

    if-eqz v0, :cond_2

    const/16 v1, 0x20

    :cond_2
    or-int/2addr v11, v1

    :cond_3
    move/from16 v3, p23

    and-int/lit16 v0, v3, 0x180

    if-nez v0, :cond_6

    and-int/lit16 v0, v3, 0x200

    move-object/from16 v1, p2

    if-nez v0, :cond_4

    invoke-virtual {v8, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_0

    :cond_4
    invoke-virtual {v8, v1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    :goto_0
    const/16 v1, 0x80

    if-eqz v0, :cond_5

    const/16 v1, 0x100

    :cond_5
    or-int/2addr v11, v1

    :cond_6
    and-int/lit16 v0, v3, 0xc00

    move-object/from16 v10, p3

    if-nez v0, :cond_9

    and-int/lit16 v0, v3, 0x1000

    if-nez v0, :cond_7

    invoke-virtual {v8, v10}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_1

    :cond_7
    invoke-virtual {v8, v10}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    :goto_1
    const/16 v1, 0x400

    if-eqz v0, :cond_8

    const/16 v1, 0x800

    :cond_8
    or-int/2addr v11, v1

    :cond_9
    and-int/lit16 v0, v3, 0x6000

    if-nez v0, :cond_b

    move-object/from16 v0, p4

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x2000

    if-eqz v0, :cond_a

    const/16 v1, 0x4000

    :cond_a
    or-int/2addr v11, v1

    :cond_b
    const/high16 v3, 0x30000

    and-int v0, p23, v3

    if-nez v0, :cond_d

    move-object/from16 v0, p5

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x10000

    if-eqz v0, :cond_c

    const/high16 v1, 0x20000

    :cond_c
    or-int/2addr v11, v1

    :cond_d
    const/high16 v9, 0x180000

    and-int v0, p23, v9

    if-nez v0, :cond_f

    move-object/from16 v0, p6

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x80000

    if-eqz v0, :cond_e

    const/high16 v1, 0x100000

    :cond_e
    or-int/2addr v11, v1

    :cond_f
    const/high16 v12, 0xc00000

    and-int v0, p23, v12

    if-nez v0, :cond_11

    move-object/from16 v0, p7

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x400000

    if-eqz v0, :cond_10

    const/high16 v1, 0x800000

    :cond_10
    or-int/2addr v11, v1

    :cond_11
    const/high16 v13, 0x6000000

    and-int v0, p23, v13

    if-nez v0, :cond_13

    move-object/from16 v0, p8

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x2000000

    if-eqz v0, :cond_12

    const/high16 v1, 0x4000000

    :cond_12
    or-int/2addr v11, v1

    :cond_13
    const/high16 v14, 0x30000000

    and-int v0, p23, v14

    if-nez v0, :cond_15

    move-object/from16 v0, p9

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x10000000

    if-eqz v0, :cond_14

    const/high16 v1, 0x20000000

    :cond_14
    or-int/2addr v11, v1

    :cond_15
    and-int/lit8 v0, p24, 0x6

    move/from16 v7, p24

    if-nez v0, :cond_17

    move-object/from16 v0, p10

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/4 v7, 0x2

    if-eqz v0, :cond_16

    const/4 v7, 0x4

    :cond_16
    or-int v7, p24, v7

    :cond_17
    and-int/lit8 v0, p24, 0x30

    move-object/from16 v6, p11

    if-nez v0, :cond_19

    invoke-virtual {v8, v6}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x10

    if-eqz v0, :cond_18

    const/16 v1, 0x20

    :cond_18
    or-int/2addr v7, v1

    :cond_19
    move/from16 v15, p24

    and-int/lit16 v0, v15, 0x180

    if-nez v0, :cond_1c

    and-int/lit16 v0, v15, 0x200

    move-object/from16 v1, p12

    if-nez v0, :cond_1a

    invoke-virtual {v8, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_2

    :cond_1a
    invoke-virtual {v8, v1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    :goto_2
    const/16 v1, 0x80

    if-eqz v0, :cond_1b

    const/16 v1, 0x100

    :cond_1b
    or-int/2addr v7, v1

    :cond_1c
    and-int/lit16 v0, v15, 0xc00

    if-nez v0, :cond_1e

    move-object/from16 v0, p13

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x400

    if-eqz v0, :cond_1d

    const/16 v1, 0x800

    :cond_1d
    or-int/2addr v7, v1

    :cond_1e
    and-int/lit16 v0, v15, 0x6000

    if-nez v0, :cond_20

    move-object/from16 v0, p14

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x2000

    if-eqz v0, :cond_1f

    const/16 v1, 0x4000

    :cond_1f
    or-int/2addr v7, v1

    :cond_20
    and-int v0, p24, v3

    if-nez v0, :cond_22

    move-object/from16 v0, p15

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x10000

    if-eqz v0, :cond_21

    const/high16 v1, 0x20000

    :cond_21
    or-int/2addr v7, v1

    :cond_22
    and-int v0, p24, v9

    if-nez v0, :cond_24

    move-object/from16 v0, p16

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x80000

    if-eqz v0, :cond_23

    const/high16 v1, 0x100000

    :cond_23
    or-int/2addr v7, v1

    :cond_24
    and-int v0, p24, v12

    if-nez v0, :cond_26

    move-object/from16 v0, p17

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x400000

    if-eqz v0, :cond_25

    const/high16 v1, 0x800000

    :cond_25
    or-int/2addr v7, v1

    :cond_26
    and-int v0, p24, v13

    if-nez v0, :cond_28

    move-object/from16 v0, p18

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x2000000

    if-eqz v0, :cond_27

    const/high16 v1, 0x4000000

    :cond_27
    or-int/2addr v7, v1

    :cond_28
    and-int v0, p24, v14

    if-nez v0, :cond_2a

    move-object/from16 v0, p19

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x10000000

    if-eqz v0, :cond_29

    const/high16 v1, 0x20000000

    :cond_29
    or-int/2addr v7, v1

    :cond_2a
    and-int/lit8 v0, p25, 0x6

    move/from16 v3, p25

    if-nez v0, :cond_2c

    move-object/from16 v0, p20

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/4 v3, 0x2

    if-eqz v0, :cond_2b

    const/4 v3, 0x4

    :cond_2b
    or-int v3, p25, v3

    :cond_2c
    and-int/lit8 v0, p25, 0x30

    if-nez v0, :cond_2e

    move/from16 v0, p21

    invoke-virtual {v8, v0}, Lh9/bf;->M(Z)Z

    move-result v0

    const/16 v1, 0x10

    if-eqz v0, :cond_2d

    const/16 v1, 0x20

    :cond_2d
    or-int/2addr v3, v1

    :cond_2e
    const v1, 0x12492493

    and-int v0, v11, v1

    const v2, 0x12492492

    if-ne v0, v2, :cond_2f

    and-int v0, v7, v1

    if-ne v0, v2, :cond_2f

    and-int/lit8 v0, v3, 0x13

    const/4 v1, 0x0

    const/16 v2, 0x12

    if-eq v0, v2, :cond_30

    :cond_2f
    const/4 v1, 0x1

    :cond_30
    and-int/lit8 v0, v11, 0x1

    invoke-virtual {v8, v1, v0}, Lh9/bf;->C1(ZI)Z

    move-result v0

    move/from16 p22, p23

    if-eqz v0, :cond_4f

    invoke-virtual {v8}, Lh9/bf;->C6()V

    and-int/lit8 v0, p23, 0x1

    if-eqz v0, :cond_31

    invoke-virtual {v8}, Lh9/bf;->BC()Z

    move-result v0

    if-nez v0, :cond_31

    invoke-virtual {v8}, Lh9/bf;->C4()V

    :cond_31
    invoke-virtual {v8}, Lh9/bf;->B0()V

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v35

    sget-object v38, Lh9/l;->B:Lh9/bs;

    move-object/from16 v0, v35

    move-object/from16 v2, v38

    if-ne v0, v2, :cond_32

    invoke-static {v8}, Lh9/j;->B0(Lh9/m;)Lp90/b8;

    move-result-object v35

    move-object/from16 v0, v35

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_32
    check-cast v35, Lp90/b8;

    const-class v0, Lg37/j;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v33

    check-cast v33, Lg37/j;

    and-int/lit8 v0, v7, 0x70

    const/4 v1, 0x1

    const/16 v3, 0x20

    if-eq v0, v3, :cond_33

    const/4 v1, 0x0

    :cond_33
    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v12

    const/4 v9, 0x0

    if-nez v1, :cond_34

    if-ne v12, v2, :cond_36

    :cond_34
    const/4 v12, 0x0

    if-eqz p11, :cond_35

    new-instance v12, Le00/dx;

    invoke-direct {v12, v6, v9}, Le00/dx;-><init>(Ljava/lang/Object;B)V

    :cond_35
    invoke-virtual {v8, v12}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_36
    check-cast v12, Lp69/k;

    iget-object v0, v4, Le89/gj;->CN:Le89/xt;

    if-nez v0, :cond_37

    const v0, -0x77e52f7a

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v9}, Lh9/bf;->Z(Z)V

    const/16 v22, 0x0

    goto :goto_3

    :cond_37
    const v1, 0x4eb68adb

    invoke-virtual {v8, v1}, Lh9/bf;->CD(I)V

    check-cast v0, Lf41/g9;

    invoke-virtual {v0, v8}, Lf41/g9;->F(Lh9/m;)Lf41/g8;

    move-result-object v22

    invoke-virtual {v8, v9}, Lh9/bf;->Z(Z)V

    :goto_3
    iget-object v0, v4, Le89/gj;->C3:Le89/v8;

    if-nez v0, :cond_38

    const v0, -0x77e44abb

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v9}, Lh9/bf;->Z(Z)V

    const/4 v3, 0x0

    goto :goto_4

    :cond_38
    const v1, 0x4eb6923c

    invoke-virtual {v8, v1}, Lh9/bf;->CD(I)V

    check-cast v0, Lf41/fx;

    invoke-virtual {v0, v8}, Lf41/fx;->F(Lh9/m;)Lf34/g;

    move-result-object v3

    invoke-virtual {v8, v9}, Lh9/bf;->Z(Z)V

    :goto_4
    if-nez v3, :cond_39

    const v0, -0x77e40d94

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v9}, Lh9/bf;->Z(Z)V

    const/4 v13, 0x0

    goto :goto_5

    :cond_39
    const v0, -0x77e40d93

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    and-int/lit8 v1, v11, 0xe

    const/4 v2, 0x1

    const/4 v4, 0x4

    if-eq v1, v4, :cond_3a

    const/4 v2, 0x0

    :cond_3a
    or-int/2addr v0, v2

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v13

    if-nez v0, :cond_3b

    move-object/from16 v0, v38

    if-ne v13, v0, :cond_3c

    :cond_3b
    new-instance v13, Le00/lg;

    new-instance v0, Ld98/b14;

    const/16 v1, 0x10

    invoke-direct {v0, v5, v1}, Ld98/b14;-><init>(Ld98/mm;B)V

    new-instance v1, Ld98/b14;

    const/16 v2, 0x11

    invoke-direct {v1, v5, v2}, Ld98/b14;-><init>(Ld98/mm;B)V

    invoke-direct {v13, v3, v0, v1}, Le00/lg;-><init>(Lf34/g;Ld98/b14;Ld98/b14;)V

    invoke-virtual {v8, v13}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_3c
    check-cast v13, Le00/lg;

    invoke-virtual {v8, v9}, Lh9/bf;->Z(Z)V

    :goto_5
    iget-object v0, v5, Ld98/mm;->RP:Ljava/lang/String;

    iget-object v1, v5, Ld98/mm;->NH:Ld98/b50;

    iget-object v1, v1, Ld98/b50;->BT:Lk26/s;

    invoke-static {v0, v1}, Lh47/d;->BK(Ljava/lang/String;Lk26/s;)Ljava/lang/String;

    move-result-object v1

    sget-object v0, Ll01/bf;->B:Lh9/b7;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ll01/bd;

    invoke-static {v0}, Ld98/cz;->B0(Ll01/bd;)Ld98/b96;

    move-result-object v0

    iget-object v2, v0, Ld98/b96;->C:Ld98/b15;

    const-string v0, "chat.modal_bottom_sheet"

    move-object v4, v8

    const/4 v3, 0x0

    const/4 v5, 0x6

    const/16 v6, 0x8

    invoke-static/range {v0 .. v6}, Lf81/b9;->C5(Ljava/lang/String;Ljava/lang/String;Lp69/b;Lp92/k;Lh9/m;II)Ld77/d;

    move-result-object v25

    new-instance v14, Le00/dv;

    move-object/from16 v15, p0

    move-object/from16 v16, p3

    move-object/from16 v17, p4

    move-object/from16 v18, p7

    move-object/from16 v19, p10

    move-object/from16 v20, p17

    move-object/from16 v21, v12

    move-object/from16 v23, v13

    move-object/from16 v24, p12

    move-object/from16 v26, v35

    move-object/from16 v27, p20

    move-object/from16 v28, p18

    move-object/from16 v29, p19

    invoke-direct/range {v14 .. v29}, Le00/dv;-><init>(Ld98/mm;Ll08/j;Ld98/bb2;Ld98/c58;Lp69/g;Lp69/g;Lp69/k;Lf41/g8;Le00/lg;Lp25/bd;Ld77/d;Lp90/b8;Lp69/b;Lp69/b;Lp69/b;)V

    const v0, -0x18fdd0fc

    invoke-static {v0, v14, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v30

    shr-int/lit8 v0, v11, 0xc

    and-int/lit8 v0, v0, 0xe

    or-int/lit16 v0, v0, 0xc00

    shr-int/lit8 v1, v7, 0x15

    and-int/lit8 v2, v1, 0x70

    or-int/2addr v0, v2

    and-int/lit16 v1, v1, 0x380

    or-int v32, v0, v1

    move-object/from16 v27, p4

    move-object/from16 v31, v8

    invoke-static/range {v27 .. v32}, Lcom/anthropic/claude/chat/bottomsheet/bq;->C(Ld98/bb2;Lp69/b;Lp69/b;Li9/d;Lh9/m;I)V

    and-int/lit16 v4, v11, 0x1c00

    const/16 v5, 0x800

    if-eq v4, v5, :cond_3d

    and-int/lit16 v0, v11, 0x1000

    const/4 v1, 0x0

    if-eqz v0, :cond_3e

    invoke-virtual {v8, v10}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3e

    :cond_3d
    const/4 v1, 0x1

    :cond_3e
    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    move-object/from16 v2, v38

    if-nez v1, :cond_3f

    if-ne v3, v2, :cond_40

    :cond_3f
    new-instance v3, Ld47/bx;

    const/16 v0, 0xa

    invoke-direct {v3, v10, v0}, Ld47/bx;-><init>(Ll08/j;B)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_40
    check-cast v3, Lp69/b;

    shr-int/lit8 v0, v11, 0x9

    and-int/lit8 v6, v0, 0xe

    invoke-static {v10, v3, v8}, Lk67/bc_;->N(Ljava/lang/Object;Lp69/b;Lh9/m;)Z

    move-result v0

    if-nez v0, :cond_41

    const v0, -0x77c8cd9b

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    sget-object v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$Closed;->INSTANCE:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$Closed;

    const/4 v1, 0x6

    invoke-static {v0, v8, v1}, Li36/bj;->B(Lcom/anthropic/claude/core/logging/EmptyDestination;Lh9/m;I)V

    invoke-virtual {v8, v9}, Lh9/bf;->Z(Z)V

    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v3

    if-eqz v3, :cond_50

    new-instance v39, Le00/dt;

    move/from16 p23, p24

    move/from16 p24, p25

    const/16 p25, 0x1

    invoke-direct/range {v39 .. v65}, Le00/dt;-><init>(Ld98/mm;ZLe32/k0;Ll08/j;Ld98/bb2;Lp69/b;Lp69/b;Ld98/c58;Le52/fd;Le92/gt;Lp69/g;Lp69/l;Lp25/bd;Lp69/k;Lp69/g;Lp69/g;Lp69/b;Lp69/g;Lp69/b;Lp69/b;Lp69/b;ZIIIB)V

    :goto_6
    move-object/from16 v0, v39

    iput-object v0, v3, Lh9/ct;->F:Lp69/j;

    return-void

    :cond_41
    const v0, -0x77c7bf53

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v9}, Lh9/bf;->Z(Z)V

    if-eq v4, v5, :cond_42

    and-int/lit16 v0, v11, 0x1000

    const/4 v1, 0x0

    if-eqz v0, :cond_43

    invoke-virtual {v8, v10}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_43

    :cond_42
    const/4 v1, 0x1

    :cond_43
    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v15

    if-nez v1, :cond_44

    if-ne v15, v2, :cond_45

    :cond_44
    new-instance v15, Le00/bg;

    invoke-direct {v15}, Le00/bg;-><init>()V

    invoke-virtual {v8, v15}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_45
    check-cast v15, Le00/bg;

    const/4 v1, 0x1

    if-eq v4, v5, :cond_47

    and-int/lit16 v0, v11, 0x1000

    if-eqz v0, :cond_46

    invoke-virtual {v8, v10}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_47

    :cond_46
    const/4 v1, 0x0

    :cond_47
    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v1, :cond_48

    if-ne v3, v2, :cond_49

    :cond_48
    new-instance v0, Ld47/bx;

    const/16 v1, 0xb

    invoke-direct {v0, v10, v1}, Ld47/bx;-><init>(Ll08/j;B)V

    invoke-static {v0}, Lh9/dl;->C(Lp69/b;)Lh9/b3;

    move-result-object v3

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_49
    check-cast v3, Lh9/dq;

    invoke-interface {v3}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Boolean;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v8, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v15}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v4

    if-nez v0, :cond_4a

    if-ne v4, v2, :cond_4b

    :cond_4a
    new-instance v4, Ld38/gp;

    const/16 v0, 0x9

    invoke-direct {v4, v15, v3, v9, v0}, Ld38/gp;-><init>(Ljava/lang/Object;Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {v8, v4}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_4b
    check-cast v4, Lp69/j;

    invoke-static {v8, v5, v4}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    sget-object v0, Lh14/j6;->B:Lh9/b7;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Lh14/j5;

    sget-object v0, Ll01/n;->B:Lh9/b7;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v34

    new-instance v0, Le00/dw;

    move-object v9, v0

    move-object/from16 v12, p4

    move-object/from16 v13, p0

    move/from16 v14, p21

    move-object/from16 v16, p14

    move-object/from16 v17, p11

    move-object/from16 v27, p13

    move-object/from16 v28, p9

    move/from16 v29, p1

    move-object/from16 v30, p2

    move-object/from16 v31, p15

    move-object/from16 v32, p8

    move-object/from16 v35, p16

    move-object/from16 v36, p5

    move-object/from16 v37, p6

    invoke-direct/range {v9 .. v37}, Le00/dw;-><init>(Ll08/j;Lh14/j5;Ld98/bb2;Ld98/mm;ZLe00/bg;Lp69/g;Lp69/l;Ld98/c58;Lp69/g;Lp69/g;Lp69/k;Lf41/g8;Le00/lg;Lp25/bd;Ld77/d;Lp90/b8;Lp69/k;Le92/gt;ZLe32/k0;Lp69/g;Le52/fd;Lg37/j;ZLp69/b;Lp69/b;Lp69/b;)V

    const v1, -0x2027e4f1

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v15

    invoke-virtual {v8, v11}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v5

    if-nez v0, :cond_4c

    if-ne v5, v2, :cond_4d

    :cond_4c
    new-instance v0, Ld71/kg;

    const/16 v1, 0x1d

    invoke-direct {v0, v11, v1}, Ld71/kg;-><init>(Ljava/lang/Object;B)V

    invoke-static {v0}, Lj77/c6;->BC(Ld71/kg;)Ll08/g;

    move-result-object v5

    invoke-virtual {v8, v5}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_4d
    check-cast v5, Ll43/b0;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v10

    if-ne v10, v2, :cond_4e

    new-instance v10, Le00/cq;

    const/4 v0, 0x2

    invoke-direct {v10, v0}, Le00/cq;-><init>(B)V

    invoke-virtual {v8, v10}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_4e
    check-cast v10, Lp69/g;

    new-instance v11, Le00/cp;

    move-object/from16 v14, p3

    const/16 v16, 0x1

    invoke-direct/range {v11 .. v16}, Le00/cp;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    const v0, 0x155e93a2

    invoke-static {v0, v11, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v7

    const v9, 0x36030

    or-int/2addr v9, v6

    const-string v3, "chat.modal_bottom_sheet"

    move-object v2, v14

    move-object v6, v10

    const/4 v4, 0x0

    const/4 v10, 0x4

    invoke-static/range {v2 .. v10}, Li36/bj;->J(Ll08/j;Ljava/lang/String;Lj6/w;Ll43/b0;Lp69/g;Li9/d;Lh9/m;II)V

    goto :goto_7

    :cond_4f
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_7
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v3

    if-eqz v3, :cond_50

    new-instance v39, Le00/dt;

    move/from16 p23, p24

    move/from16 p24, p25

    const/16 p25, 0x0

    invoke-direct/range {v39 .. v65}, Le00/dt;-><init>(Ld98/mm;ZLe32/k0;Ll08/j;Ld98/bb2;Lp69/b;Lp69/b;Ld98/c58;Le52/fd;Le92/gt;Lp69/g;Lp69/l;Lp25/bd;Lp69/k;Lp69/g;Lp69/g;Lp69/b;Lp69/g;Lp69/b;Lp69/b;Lp69/b;ZIIIB)V

    goto/16 :goto_6

    :cond_50
    return-void
.end method

.method public static final C(Ld98/bb2;Lp69/b;Lp69/b;Li9/d;Lh9/m;I)V
    .locals 10

    .line 1
    check-cast p4, Lh9/bf;

    .line 2
    .line 3
    const v0, 0x33bbaf55

    .line 4
    .line 5
    .line 6
    invoke-virtual {p4, v0}, Lh9/bf;->CG(I)Lh9/m;

    .line 7
    .line 8
    .line 9
    and-int/lit8 v0, p5, 0x6

    .line 10
    .line 11
    move v3, p5

    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    invoke-virtual {p4, p0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    const/4 v3, 0x2

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    const/4 v3, 0x4

    .line 22
    :cond_0
    or-int/2addr v3, p5

    .line 23
    :cond_1
    and-int/lit8 v0, p5, 0x30

    .line 24
    .line 25
    if-nez v0, :cond_3

    .line 26
    .line 27
    invoke-virtual {p4, p1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    const/16 v1, 0x10

    .line 32
    .line 33
    if-eqz v0, :cond_2

    .line 34
    .line 35
    const/16 v1, 0x20

    .line 36
    .line 37
    :cond_2
    or-int/2addr v3, v1

    .line 38
    :cond_3
    and-int/lit16 v0, p5, 0x180

    .line 39
    .line 40
    if-nez v0, :cond_5

    .line 41
    .line 42
    invoke-virtual {p4, p2}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    const/16 v1, 0x80

    .line 47
    .line 48
    if-eqz v0, :cond_4

    .line 49
    .line 50
    const/16 v1, 0x100

    .line 51
    .line 52
    :cond_4
    or-int/2addr v3, v1

    .line 53
    :cond_5
    and-int/lit16 v0, p5, 0xc00

    .line 54
    .line 55
    if-nez v0, :cond_7

    .line 56
    .line 57
    invoke-virtual {p4, p3}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    const/16 v1, 0x400

    .line 62
    .line 63
    if-eqz v0, :cond_6

    .line 64
    .line 65
    const/16 v1, 0x800

    .line 66
    .line 67
    :cond_6
    or-int/2addr v3, v1

    .line 68
    :cond_7
    and-int/lit16 v0, v3, 0x493

    .line 69
    .line 70
    const/4 v1, 0x0

    .line 71
    const/16 v2, 0x492

    .line 72
    .line 73
    if-eq v0, v2, :cond_8

    .line 74
    .line 75
    const/4 v1, 0x1

    .line 76
    :cond_8
    and-int/lit8 v0, v3, 0x1

    .line 77
    .line 78
    invoke-virtual {p4, v1, v0}, Lh9/bf;->C1(ZI)Z

    .line 79
    .line 80
    .line 81
    move-result v0

    .line 82
    if-eqz v0, :cond_b

    .line 83
    .line 84
    iget-object v0, p0, Ld98/bb2;->C:Ll08/j;

    .line 85
    .line 86
    iget-object v0, v0, Ll08/j;->CG:Lh9/cj;

    .line 87
    .line 88
    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    check-cast v0, Ll51/b;

    .line 93
    .line 94
    iget-object v7, v0, Ll51/b;->B:Ll39/b;

    .line 95
    .line 96
    iget-object v3, v7, Ll39/b;->B:Ljava/lang/Object;

    .line 97
    .line 98
    instance-of v0, v3, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$SheetBesideTheChat;

    .line 99
    .line 100
    if-eqz v0, :cond_9

    .line 101
    .line 102
    check-cast v3, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$SheetBesideTheChat;

    .line 103
    .line 104
    goto :goto_0

    .line 105
    :cond_9
    const/4 v3, 0x0

    .line 106
    :goto_0
    if-nez v3, :cond_a

    .line 107
    .line 108
    invoke-virtual {p4}, Lh9/bf;->B5()Lh9/ct;

    .line 109
    .line 110
    .line 111
    move-result-object v3

    .line 112
    if-eqz v3, :cond_c

    .line 113
    .line 114
    new-instance v9, Le00/dp;

    .line 115
    .line 116
    move p4, p5

    .line 117
    const/4 p5, 0x0

    .line 118
    invoke-direct/range {v9 .. v15}, Le00/dp;-><init>(Ld98/bb2;Lp69/b;Lp69/b;Li9/d;IB)V

    .line 119
    .line 120
    .line 121
    :goto_1
    iput-object v9, v3, Lh9/ct;->F:Lp69/j;

    .line 122
    .line 123
    return-void

    .line 124
    :cond_a
    invoke-static {p1, p4}, Lh9/j;->BS(Ljava/lang/Object;Lh9/m;)Lh9/c6;

    .line 125
    .line 126
    .line 127
    move-result-object v5

    .line 128
    invoke-static {p2, p4}, Lh9/j;->BS(Ljava/lang/Object;Lh9/m;)Lh9/c6;

    .line 129
    .line 130
    .line 131
    move-result-object v6

    .line 132
    sget-object v0, Lh14/h8;->B:Lh9/b7;

    .line 133
    .line 134
    invoke-virtual {p4, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object v0

    .line 138
    invoke-static {v0, p4}, Lh9/j;->BS(Ljava/lang/Object;Lh9/m;)Lh9/c6;

    .line 139
    .line 140
    .line 141
    move-result-object v4

    .line 142
    iget-object v0, v7, Ll39/b;->D:Ljava/lang/String;

    .line 143
    .line 144
    const v1, 0x338d7bf0

    .line 145
    .line 146
    .line 147
    invoke-virtual {p4, v1, v0}, Lh9/bf;->C8(ILjava/lang/Object;)V

    .line 148
    .line 149
    .line 150
    sget-object v0, Lj6/c;->CF:Lj6/m;

    .line 151
    .line 152
    const/4 v8, 0x0

    .line 153
    invoke-static {v0, v8}, Le4/z;->D(Lj6/g;Z)Lm1/c7;

    .line 154
    .line 155
    .line 156
    move-result-object v0

    .line 157
    sget-object v1, Lj6/s;->CF:Lj6/s;

    .line 158
    .line 159
    invoke-static {p4, v1, v0}, Lg51/h;->B(Lh9/m;Lj6/w;Lm1/c7;)V

    .line 160
    .line 161
    .line 162
    new-instance v0, Ld45/cp;

    .line 163
    .line 164
    move-object v1, p0

    .line 165
    move-object v2, p3

    .line 166
    invoke-direct/range {v0 .. v6}, Ld45/cp;-><init>(Ld98/bb2;Li9/d;Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$SheetBesideTheChat;Lh9/c6;Lh9/c6;Lh9/c6;)V

    .line 167
    .line 168
    .line 169
    const v1, -0xeb4f100

    .line 170
    .line 171
    .line 172
    invoke-static {v1, v0, p4}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    .line 173
    .line 174
    .line 175
    move-result-object v0

    .line 176
    const/16 v1, 0x30

    .line 177
    .line 178
    invoke-static {v7, v0, p4, v1}, Ll01/b;->F(Ll39/b;Li9/d;Lh9/m;I)V

    .line 179
    .line 180
    .line 181
    const/4 v0, 0x1

    .line 182
    invoke-virtual {p4, v0}, Lh9/bf;->Z(Z)V

    .line 183
    .line 184
    .line 185
    invoke-virtual {p4, v8}, Lh9/bf;->Z(Z)V

    .line 186
    .line 187
    .line 188
    goto :goto_2

    .line 189
    :cond_b
    invoke-virtual {p4}, Lh9/bf;->C4()V

    .line 190
    .line 191
    .line 192
    :goto_2
    invoke-virtual {p4}, Lh9/bf;->B5()Lh9/ct;

    .line 193
    .line 194
    .line 195
    move-result-object v3

    .line 196
    if-eqz v3, :cond_c

    .line 197
    .line 198
    new-instance v9, Le00/dp;

    .line 199
    .line 200
    move p4, p5

    .line 201
    const/4 p5, 0x1

    .line 202
    invoke-direct/range {v9 .. v15}, Le00/dp;-><init>(Ld98/bb2;Lp69/b;Lp69/b;Li9/d;IB)V

    .line 203
    .line 204
    .line 205
    goto :goto_1

    .line 206
    :cond_c
    return-void
.end method

.method public static final D(Lm4/cg;Lk09/lq;Lp90/b8;Lp92/k;)V
    .locals 3

    invoke-virtual {p1}, Lk09/lq;->C()Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_0

    new-instance v0, Le00/f0;

    const/4 v1, 0x0

    invoke-direct {v0, p0, p1, p3, v1}, Le00/f0;-><init>(Lm4/cg;Ljava/lang/String;Lp92/p;B)V

    const/4 v2, 0x3

    invoke-static {p2, v1, v1, v0, v2}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    :cond_0
    return-void
.end method

.method public static final F(Ll08/j;Ld98/mm;Lp69/b;Lh9/m;II)Lp69/g;
    .locals 8

    and-int/lit8 v0, p5, 0x4

    if-eqz v0, :cond_3

    and-int/lit8 v0, p4, 0xe

    xor-int/lit8 v0, v0, 0x6

    const/4 v2, 0x4

    if-le v0, v2, :cond_0

    move-object v0, p3

    check-cast v0, Lh9/bf;

    invoke-virtual {v0, p0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    :cond_0
    and-int/lit8 v0, p4, 0x6

    const/4 v1, 0x0

    if-ne v0, v2, :cond_2

    :cond_1
    const/4 v1, 0x1

    :cond_2
    new-instance v0, Ld45/cr;

    const/16 v2, 0xd

    invoke-direct {v0, p0, v2}, Ld45/cr;-><init>(Ll08/j;B)V

    invoke-static {p3, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lp69/b;

    :cond_3
    const-class v0, Lg37/j;

    invoke-static {v0, p3}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lg37/j;

    invoke-static {p3}, Lk54/v;->C(Lh9/m;)Lm4/dm;

    move-result-object v7

    sget-object v0, Lp25/g;->D:Lh9/b7;

    check-cast p3, Lh9/bf;

    invoke-virtual {p3, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lp25/f;

    invoke-virtual {p3, v5}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v3

    and-int/lit16 v0, p4, 0x380

    xor-int/lit16 v0, v0, 0x180

    const/16 v2, 0x100

    if-le v0, v2, :cond_4

    invoke-virtual {p3, p2}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_5

    :cond_4
    and-int/lit16 v0, p4, 0x180

    const/4 v1, 0x0

    if-ne v0, v2, :cond_6

    :cond_5
    const/4 v1, 0x1

    :cond_6
    or-int/2addr v1, v3

    invoke-virtual {p3, v7}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    or-int/2addr v0, v1

    invoke-virtual {p3, p0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v3, v0

    and-int/lit8 v0, p4, 0x70

    xor-int/lit8 v0, v0, 0x30

    const/4 v1, 0x1

    const/16 v2, 0x20

    if-le v0, v2, :cond_7

    invoke-virtual {p3, p1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_8

    :cond_7
    and-int/lit8 v0, p4, 0x30

    if-eq v0, v2, :cond_8

    const/4 v1, 0x0

    :cond_8
    or-int/2addr v1, v3

    new-instance v4, Ld25/p;

    move-object v6, p2

    const/16 p2, 0x18

    invoke-direct/range {v4 .. v10}, Ld25/p;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {p3, v1, v4}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/g;

    return-object v0
.end method
