.class public abstract Lcom/anthropic/claude/chat/bottomsheet/cf;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final B:Lh14/fx;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lh14/fx;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lcom/anthropic/claude/chat/bottomsheet/cf;->B:Lh14/fx;

    return-void
.end method

.method public static final B(Lb16/b9;Ld98/mm;Lp69/b;Lh14/h9;Lh9/m;II)V
    .locals 19

    move-object/from16 v14, p4

    check-cast v14, Lh9/bf;

    const v0, 0xf8ef35c

    invoke-virtual {v14, v0}, Lh9/bf;->CG(I)Lh9/m;

    move/from16 v1, p5

    move-object/from16 v5, p0

    invoke-static {v14, v5, v1, v1}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v2, p1

    invoke-static {v14, v2, v1, v0}, Lg51/d;->V(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v2, p2

    invoke-static {v14, v2, v1, v0}, Lg51/d;->GB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v3

    and-int/lit16 v0, v1, 0xc00

    if-nez v0, :cond_2

    and-int/lit8 v0, p6, 0x8

    const/16 v1, 0x400

    if-nez v0, :cond_1

    const/4 v0, -0x1

    if-eqz p3, :cond_0

    invoke-virtual/range {p3 .. p3}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    :cond_0
    invoke-virtual {v14, v0}, Lh9/bf;->J(I)Z

    move-result v0

    if-eqz v0, :cond_1

    const/16 v1, 0x800

    :cond_1
    or-int/2addr v3, v1

    :cond_2
    invoke-static {v14, v3}, Lg51/d;->JC(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_6

    invoke-virtual {v14}, Lh9/bf;->C6()V

    and-int/lit8 v0, p5, 0x1

    if-eqz v0, :cond_3

    invoke-virtual {v14}, Lh9/bf;->BC()Z

    move-result v0

    if-nez v0, :cond_3

    invoke-virtual {v14}, Lh9/bf;->C4()V

    and-int/lit8 v0, p6, 0x8

    if-eqz v0, :cond_4

    and-int/lit16 v3, v3, -0x1c01

    goto :goto_0

    :cond_3
    and-int/lit8 v0, p6, 0x8

    if-eqz v0, :cond_4

    sget-object p3, Lh14/g1;->G:Lh14/h9;

    and-int/lit16 v3, v3, -0x1c01

    :cond_4
    :goto_0
    invoke-virtual {v14}, Lh9/bf;->B0()V

    iget-object v0, v5, Lb16/b9;->CG:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    invoke-virtual/range {p1 .. p1}, Ld98/mm;->F3()Z

    move-result v2

    iget-object v1, v5, Lb16/b9;->CH:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    const/4 v6, 0x0

    if-nez v1, :cond_5

    const v1, -0x73a89408

    invoke-virtual {v14, v1}, Lh9/bf;->CD(I)V

    invoke-virtual {v14, v6}, Lh9/bf;->Z(Z)V

    const/4 v7, 0x0

    goto :goto_1

    :cond_5
    const v4, -0x73a89407

    invoke-virtual {v14, v4}, Lh9/bf;->CD(I)V

    new-instance v4, Ld52/b6;

    const/16 v7, 0x1b

    invoke-direct {v4, v1, v7}, Ld52/b6;-><init>(Ljava/lang/String;B)V

    const v1, 0x22f9a924

    invoke-static {v1, v4, v14}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v7

    invoke-virtual {v14, v6}, Lh9/bf;->Z(Z)V

    :goto_1
    iget-object v8, v5, Lb16/b9;->CJ:Ljava/lang/Object;

    check-cast v8, Lp83/f;

    iget-object v11, v5, Lb16/b9;->CK:Ljava/lang/Object;

    check-cast v11, Lp69/j;

    iget-boolean v10, v5, Lb16/b9;->CF:Z

    iget-object v13, v5, Lb16/b9;->CL:Ljava/lang/Object;

    check-cast v13, Li9/d;

    shr-int/lit8 v1, v3, 0x3

    and-int/lit8 v15, v1, 0x70

    shl-int/lit8 v1, v3, 0x3

    const v3, 0xe000

    and-int/2addr v1, v3

    or-int/2addr v15, v1

    move-object/from16 v1, p2

    move-object/from16 v4, p3

    const/4 v3, 0x0

    const/4 v5, 0x0

    const/4 v9, 0x0

    const/4 v12, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x1268

    invoke-static/range {v0 .. v17}, Ld72/nw;->J(Ljava/lang/String;Lp69/b;ZZLh14/h9;Lh14/f6;ZLp69/j;Lp83/f;Lp69/j;ZLp69/j;Lp69/b;Li9/d;Lh9/m;III)V

    goto :goto_2

    :cond_6
    invoke-virtual {v14}, Lh9/bf;->C4()V

    :goto_2
    invoke-virtual {v14}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_7

    new-instance v18, Ld56/bn;

    move/from16 p4, p5

    move/from16 p5, p6

    const/16 p6, 0x7

    invoke-direct/range {v18 .. v25}, Ld56/bn;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IIB)V

    move-object/from16 v1, v18

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_7
    return-void
.end method

.method public static final C(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ChannelEvent;Ld98/mm;Ll08/j;Lp69/b;Lh9/bf;)V
    .locals 11

    iget-object v8, p1, Ld98/mm;->XB:Le89/gj;

    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ChannelEvent;->B:Ljava/lang/String;

    const/4 v10, 0x0

    invoke-static {p1, v0, p4, v10}, Ld72/nh;->BZ(Ld98/mm;Ljava/lang/String;Lh9/m;I)Ld98/d07;

    move-result-object v7

    iget-boolean p0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ChannelEvent;->C:Z

    if-eqz p0, :cond_0

    const v0, -0x5f6e58c3

    invoke-virtual {p4, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {p4, v10}, Lh9/bf;->Z(Z)V

    goto :goto_0

    :cond_0
    const v0, 0x71a37b3f

    invoke-virtual {p4, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {p4, p2}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v9

    new-instance v0, Lcom/anthropic/claude/chat/bottomsheet/bx;

    const-string v5, "c1bebb4ca5f4"

    const-string v4, ""

    move-object v2, p2

    const/4 v1, 0x0

    const/4 v3, 0x0

    const/4 v6, 0x1

    invoke-direct/range {v0 .. v6}, Lp70/m;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    invoke-static {p4, v9, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Lp70/m;

    invoke-virtual {p4, v10}, Lh9/bf;->Z(Z)V

    check-cast p3, Lp69/b;

    :goto_0
    invoke-static {p1, v7, p3, p4, v10}, Ld72/nh;->J(Ld98/mm;Ljava/lang/Object;Lp69/b;Lh9/m;I)V

    iget-object v2, v8, Le89/gj;->BB:Le89/p4;

    if-eqz v2, :cond_5

    instance-of v0, v7, Ld98/d05;

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    move-object v1, v7

    check-cast v1, Ld98/d05;

    :cond_1
    const/4 v0, 0x0

    if-eqz v1, :cond_2

    iget-object v0, v1, Ld98/d05;->BG:Ljava/lang/String;

    :cond_2
    if-eqz v0, :cond_5

    const v0, 0x71a74136

    invoke-virtual {p4, v0}, Lh9/bf;->CD(I)V

    check-cast v7, Ld98/d05;

    iget-object v0, v7, Ld98/d05;->J:Ljava/lang/String;

    invoke-virtual {p4, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {p4}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v1

    if-nez v0, :cond_3

    sget-object v0, Lh9/l;->B:Lh9/bs;

    if-ne v1, v0, :cond_4

    :cond_3
    new-instance v1, Lf60/bw;

    iget-object v0, v7, Ld98/d05;->J:Ljava/lang/String;

    invoke-direct {v1, v0, v10, v10, v10}, Lf60/bw;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    invoke-virtual {p4, v1}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_4
    check-cast v1, Lf60/bw;

    new-instance v0, Lf88/ld;

    const-string v3, ""

    invoke-direct {v0, v3, v10, v10}, Lf88/ld;-><init>(Ljava/lang/String;ZZ)V

    new-instance v3, Ld98/cj1;

    const/16 v4, 0x1b

    invoke-direct {v3, v4}, Ld98/cj1;-><init>(B)V

    invoke-static {p4, v10, v3}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lp69/b;

    move-object v4, p3

    move-object v5, p4

    const/16 v6, 0xc06

    invoke-static/range {v0 .. v6}, Ld73/l;->B3(Lf88/ld;Lf60/bx;Le89/p4;Lp69/b;Lp69/b;Lh9/m;I)V

    invoke-virtual {p4, v10}, Lh9/bf;->Z(Z)V

    return-void

    :cond_5
    const v0, 0x71ad5eb6

    invoke-virtual {p4, v0}, Lh9/bf;->CD(I)V

    iget-object v0, v8, Le89/gj;->V:Le89/hw;

    invoke-static {v7, v0, p3, p4, v10}, Ld73/l;->P(Ld98/d07;Le89/hw;Lp69/b;Lh9/m;I)V

    invoke-virtual {p4, v10}, Lh9/bf;->Z(Z)V

    return-void
.end method

.method public static final D(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ChannelEvents;Ld98/mm;Ll08/j;Lp69/b;Lh9/m;I)V
    .locals 10

    check-cast p4, Lh9/bf;

    const v0, 0x1b7bfbd4

    invoke-virtual {p4, v0}, Lh9/bf;->CG(I)Lh9/m;

    invoke-static {p4, p0, p5, p5}, Lg51/d;->H4(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {p4, p1, p5, v0}, Lg51/d;->V(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {p4, p2, p5, v0}, Lg51/d;->HB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {p4, p3, p5, v0}, Lg51/d;->GF(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v4

    invoke-static {p4, v4}, Lg51/d;->JC(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_9

    iget-object v5, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ChannelEvents;->B:Ljava/util/List;

    shr-int/lit8 v7, v4, 0x3

    invoke-virtual {p4, v5}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {p4}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    sget-object v6, Lh9/l;->B:Lh9/bs;

    const/4 v8, 0x0

    if-nez v0, :cond_0

    if-ne v3, v6, :cond_1

    :cond_0
    invoke-static {v5}, Lp52/b2;->DZ(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v0

    sget-object v1, Lh9/bs;->CL:Lh9/bs;

    new-instance v2, Le00/fm;

    invoke-direct {v2, p1, v0, v8}, Le00/fm;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    sget-object v0, Lh9/dl;->B:Lf75/q;

    new-instance v3, Lh9/b3;

    invoke-direct {v3, v1, v2}, Lh9/b3;-><init>(Lh9/dk;Lp69/b;)V

    invoke-virtual {p4, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_1
    check-cast v3, Lh9/dq;

    invoke-interface {v3}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    move-object v2, v0

    if-eqz v1, :cond_2

    const/4 v2, 0x0

    :cond_2
    and-int/lit16 v1, v7, 0x38e

    invoke-static {p1, v2, p3, p4, v1}, Ld72/nh;->J(Ld98/mm;Ljava/lang/Object;Lp69/b;Lh9/m;I)V

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v1

    iget-object v2, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ChannelEvents;->B:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v2

    if-ge v1, v2, :cond_3

    iget-object v1, p1, Ld98/mm;->Q2:Le92/dl;

    invoke-virtual {v1}, Le92/dl;->K()Z

    move-result v1

    if-nez v1, :cond_3

    invoke-virtual {p4}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_a

    new-instance v9, Le00/fl;

    move p4, p5

    const/4 p5, 0x0

    invoke-direct/range {v9 .. v15}, Le00/fl;-><init>(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ChannelEvents;Ld98/mm;Ll08/j;Lp69/b;IB)V

    iput-object v9, v0, Lh9/ct;->F:Lp69/j;

    return-void

    :cond_3
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_8

    const v1, 0x612a85a5

    invoke-virtual {p4, v1}, Lh9/bf;->CD(I)V

    iget-object v1, p1, Ld98/mm;->XB:Le89/gj;

    iget-object v1, v1, Le89/gj;->V:Le89/hw;

    and-int/lit16 v2, v4, 0x380

    const/16 v3, 0x100

    if-eq v2, v3, :cond_4

    and-int/lit16 v2, v4, 0x200

    const/4 v3, 0x0

    if-eqz v2, :cond_5

    invoke-virtual {p4, p2}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_5

    :cond_4
    const/4 v3, 0x1

    :cond_5
    invoke-virtual {p4}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v2

    if-nez v3, :cond_6

    if-ne v2, v6, :cond_7

    :cond_6
    new-instance v2, Lcom/anthropic/claude/chat/bottomsheet/bz;

    invoke-direct {v2, p2}, Lcom/anthropic/claude/chat/bottomsheet/bz;-><init>(Ll08/j;)V

    invoke-virtual {p4, v2}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_7
    check-cast v2, Lp69/g;

    and-int/lit16 v5, v4, 0x1c00

    move-object v3, p3

    move-object v4, p4

    invoke-static/range {v0 .. v5}, Ld73/l;->Q(Ljava/util/List;Le89/hw;Lp69/g;Lp69/b;Lh9/m;I)V

    invoke-virtual {p4, v8}, Lh9/bf;->Z(Z)V

    goto :goto_0

    :cond_8
    const v0, 0x612c87ee

    invoke-virtual {p4, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {p4, v8}, Lh9/bf;->Z(Z)V

    goto :goto_0

    :cond_9
    invoke-virtual {p4}, Lh9/bf;->C4()V

    :goto_0
    invoke-virtual {p4}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_a

    new-instance v9, Le00/fl;

    move p4, p5

    const/4 p5, 0x1

    invoke-direct/range {v9 .. v15}, Le00/fl;-><init>(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ChannelEvents;Ld98/mm;Ll08/j;Lp69/b;IB)V

    iput-object v9, v0, Lh9/ct;->F:Lp69/j;

    :cond_a
    return-void
.end method

.method public static final F(Ld98/mm;Ll08/j;Lh9/bf;)V
    .locals 27

    move-object/from16 v4, p0

    iget-object v9, v4, Ld98/mm;->B04:Le89/h0;

    sget-object v3, Lp51/b2;->B:Lp51/b2;

    move-object/from16 v8, p2

    const/4 v12, 0x0

    if-nez v9, :cond_0

    const v0, -0x18a3b897

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    move-object/from16 v2, p1

    invoke-virtual {v8, v2}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Ld98/bf9;

    const/4 v4, 0x2

    invoke-direct {v1, v2, v4}, Ld98/bf9;-><init>(Ll08/j;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    invoke-static {v8, v3, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    invoke-virtual {v8, v12}, Lh9/bf;->Z(Z)V

    return-void

    :cond_0
    const v0, -0x18a05532

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual/range {p2 .. p2}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v11

    sget-object v10, Lh9/l;->B:Lh9/bs;

    if-nez v0, :cond_1

    if-ne v11, v10, :cond_2

    :cond_1
    new-instance v11, Le89/h1;

    new-instance v0, Ld98/qg;

    const/16 v1, 0xe

    invoke-direct {v0, v4, v1}, Ld98/qg;-><init>(Ld98/mm;B)V

    invoke-direct {v11, v0}, Le89/h1;-><init>(Ld98/qg;)V

    invoke-virtual {v8, v11}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_2
    check-cast v11, Le89/h1;

    check-cast v9, Lf19/cn;

    const v0, 0x3a594a86

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    iget-object v0, v9, Lf19/cn;->B:Lf34/kp;

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    new-instance v2, Lf19/cm;

    invoke-direct {v2, v0, v12}, Lf19/cm;-><init>(Ljava/lang/Object;B)V

    invoke-static {v8, v1, v2}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    invoke-static {v8, v3, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    invoke-virtual {v8, v11}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v20

    iget-object v14, v9, Lf19/cn;->C:Lf17/f;

    iget-object v15, v9, Lf19/cn;->D:Ljava/lang/String;

    iget-object v0, v9, Lf19/cn;->F:Lf33/c31;

    move-object/from16 v16, v0

    iget-object v0, v9, Lf19/cn;->G:Lf17/f;

    move-object/from16 v17, v0

    iget-object v0, v9, Lf19/cn;->H:Lf41/bq;

    move-object/from16 v18, v0

    iget-object v0, v9, Lf19/cn;->J:Lf41/bq;

    move-object/from16 v19, v0

    invoke-virtual/range {p2 .. p2}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v13

    if-nez v20, :cond_3

    if-ne v13, v10, :cond_4

    :cond_3
    new-instance v12, Ld54/sl;

    move-object v13, v11

    const/16 v20, 0xd

    invoke-direct/range {v12 .. v20}, Ld54/sl;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v12}, Lh9/dl;->C(Lp69/b;)Lh9/b3;

    move-result-object v13

    invoke-virtual {v8, v13}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_4
    check-cast v13, Lh9/dq;

    const-class v0, Lq14/c;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lq14/c;

    invoke-virtual/range {p2 .. p2}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v12

    if-ne v12, v10, :cond_5

    new-instance v12, Lf19/h8;

    invoke-direct {v12}, Lf19/h8;-><init>()V

    invoke-virtual {v8, v12}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_5
    check-cast v12, Lf19/h8;

    sget-object v0, Lm4/cm;->F:Lh9/b0;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v24

    check-cast v24, Lm4/cg;

    sget-object v0, Lk43/b;->B:Lh9/b7;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lp92/p;

    invoke-virtual/range {p2 .. p2}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v14

    if-ne v14, v10, :cond_6

    invoke-static/range {p2 .. p2}, Lh9/j;->B0(Lh9/m;)Lp90/b8;

    move-result-object v14

    invoke-virtual {v8, v14}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_6
    check-cast v14, Lp90/b8;

    invoke-static {v6, v8}, Lk26/b0;->BK(Lp92/p;Lh9/m;)Lp69/g;

    move-result-object v7

    const v0, 0x7f1412fb

    invoke-static {v0, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v17

    const v0, 0x7f1412cb

    invoke-static {v0, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v25

    invoke-virtual {v8, v11}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v2}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8, v12}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    move-object/from16 v1, v24

    invoke-virtual {v8, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8, v6}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8, v14}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8, v7}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    move-object/from16 v1, v17

    invoke-virtual {v8, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    move-object/from16 v1, v25

    invoke-virtual {v8, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    iget-object v3, v9, Lf19/cn;->K:Lf36/b35;

    invoke-virtual/range {p2 .. p2}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v9

    if-nez v0, :cond_7

    if-ne v9, v10, :cond_9

    :cond_7
    new-instance v0, Lf16/bh8;

    move-object v1, v12

    move-object v4, v13

    const/16 v5, 0xc

    invoke-direct/range {v0 .. v5}, Lf16/bh8;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    const/4 v15, 0x0

    if-eqz v7, :cond_8

    new-instance v15, Le89/wc;

    sget-object v1, Lg98/d;->F:Lg98/c;

    iget-object v1, v1, Lg98/c;->JK:Lg98/d;

    move-object/from16 v16, v1

    new-instance v22, Lf19/bg;

    move-object/from16 v1, v22

    const/4 v3, 0x5

    invoke-direct {v1, v7, v0, v3}, Lf19/bg;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v23, 0x3c

    invoke-direct/range {v15 .. v23}, Le89/wc;-><init>(Lg98/d;Ljava/lang/String;ZLjava/lang/String;Li9/d;Li9/d;Lp69/b;I)V

    :cond_8
    new-instance v1, Le89/wc;

    sget-object v3, Lg98/d;->F:Lg98/c;

    iget-object v3, v3, Lg98/c;->D6:Lg98/d;

    new-instance v16, Lf16/bh8;

    move-object/from16 v17, v14

    move-object/from16 v18, v24

    move-object/from16 v19, v0

    move-object/from16 v20, v6

    const/16 v21, 0xd

    invoke-direct/range {v16 .. v21}, Lf16/bh8;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    move-object/from16 v17, v3

    move-object/from16 v18, v25

    move-object/from16 v23, v16

    move-object/from16 v16, v1

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v24, 0x3c

    invoke-direct/range {v16 .. v24}, Le89/wc;-><init>(Lg98/d;Ljava/lang/String;ZLjava/lang/String;Li9/d;Li9/d;Lp69/b;I)V

    filled-new-array {v15, v1}, [Le89/wc;

    move-result-object v0

    invoke-static {v0}, Lp52/t;->C0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-static {v0}, Lp83/b;->J(Ljava/lang/Iterable;)Lp83/j;

    move-result-object v0

    new-instance v1, Lf19/bp;

    const/4 v3, 0x2

    invoke-direct {v1, v12, v2, v13, v3}, Lf19/bp;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    new-instance v2, Li9/d;

    const v3, 0x2f80fb81

    const/4 v4, 0x1

    invoke-direct {v2, v3, v1, v4}, Li9/d;-><init>(ILjava/lang/Object;Z)V

    new-instance v9, Le89/h2;

    invoke-direct {v9, v0, v2}, Le89/h2;-><init>(Lp83/j;Li9/d;)V

    invoke-virtual {v8, v9}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_9
    check-cast v9, Le89/h2;

    const/4 v12, 0x0

    invoke-virtual {v8, v12}, Lh9/bf;->Z(Z)V

    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-object/from16 v0, p1

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v10

    new-instance v0, Ld98/c56;

    const-string v4, ""

    const-string v5, "c1bebb4ca5f4"

    move-object/from16 v2, p1

    const/4 v1, 0x0

    const/4 v3, 0x0

    const/4 v6, 0x1

    const/16 v7, 0x1c

    invoke-direct/range {v0 .. v7}, Ld98/c56;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    invoke-static {v8, v10, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lp70/m;

    check-cast v10, Lp69/b;

    sget-object v14, Lh14/f6;->CK:Lh14/f6;

    iget-object v0, v9, Le89/h2;->B:Lp83/f;

    move-object/from16 v17, v0

    iget-object v0, v9, Le89/h2;->C:Li9/d;

    move-object/from16 v22, v0

    const-string v9, "Debug"

    sget-object v13, Lh14/h9;->CG:Lh14/h9;

    move-object/from16 v23, p2

    const/4 v11, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x1

    const/16 v20, 0x0

    const/16 v21, 0x0

    const v24, 0x36180

    const/16 v25, 0x6

    const/16 v26, 0x1ac8

    invoke-static/range {v9 .. v26}, Ld72/nw;->J(Ljava/lang/String;Lp69/b;ZZLh14/h9;Lh14/f6;ZLp69/j;Lp83/f;Lp69/j;ZLp69/j;Lp69/b;Li9/d;Lh9/m;III)V

    invoke-virtual {v8, v12}, Lh9/bf;->Z(Z)V

    return-void
.end method

.method public static final G(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ReceivedMessage;Ld98/mm;Ll08/j;Lh9/bf;)V
    .locals 12

    .line 1
    const-class v0, Lg12/j;

    .line 2
    .line 3
    invoke-static {v0, p3}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v3

    .line 7
    check-cast v3, Lg12/j;

    .line 8
    .line 9
    iget-object v0, p1, Ld98/mm;->XB:Le89/gj;

    .line 10
    .line 11
    iget-object v4, v0, Le89/gj;->BB:Le89/p4;

    .line 12
    .line 13
    invoke-virtual {p3, p1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    invoke-virtual {p3, p0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    or-int/2addr v0, v1

    .line 22
    invoke-virtual {p3, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    or-int/2addr v0, v1

    .line 27
    invoke-virtual {p3, v3}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    or-int v6, v0, v1

    .line 32
    .line 33
    new-instance v0, Le00/cj;

    .line 34
    .line 35
    move-object v1, p1

    .line 36
    move-object v2, p0

    .line 37
    const/4 v5, 0x3

    .line 38
    invoke-direct/range {v0 .. v5}, Le00/cj;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 39
    .line 40
    .line 41
    invoke-static {p3, v6, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v8

    .line 45
    check-cast v8, Lp69/g;

    .line 46
    .line 47
    const-class v0, Le00/kd;

    .line 48
    .line 49
    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-static {v1}, Ll01/b;->L(Lp70/h;)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v6

    .line 57
    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    .line 58
    .line 59
    .line 60
    move-result-object v5

    .line 61
    move-object v9, p3

    .line 62
    const/4 v7, 0x0

    .line 63
    const/4 v10, 0x4

    .line 64
    invoke-static/range {v5 .. v10}, Ll01/b;->Q(Lp77/c;Ljava/lang/Object;Ll01/bd;Lp69/g;Lh9/m;I)Ll55/c;

    .line 65
    .line 66
    .line 67
    move-result-object v8

    .line 68
    check-cast v8, Le00/kd;

    .line 69
    .line 70
    iget-object v2, v8, Le00/kd;->CG:Lf88/ld;

    .line 71
    .line 72
    if-eqz v2, :cond_0

    .line 73
    .line 74
    if-eqz v4, :cond_0

    .line 75
    .line 76
    const v0, 0x338a1504

    .line 77
    .line 78
    .line 79
    invoke-virtual {p3, v0}, Lh9/bf;->CD(I)V

    .line 80
    .line 81
    .line 82
    iget-object v0, v8, Le00/kd;->CJ:Lh9/cj;

    .line 83
    .line 84
    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v3

    .line 88
    check-cast v3, Lf60/bx;

    .line 89
    .line 90
    invoke-virtual {p3, v8}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result v0

    .line 94
    new-instance v6, Lcom/anthropic/claude/chat/bottomsheet/c1;

    .line 95
    .line 96
    const-string v11, "f98e4fc3808f"

    .line 97
    .line 98
    const-string v10, ""

    .line 99
    .line 100
    const/4 v9, 0x0

    .line 101
    const/4 p0, 0x0

    .line 102
    invoke-direct/range {v6 .. v12}, Lp70/m;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 103
    .line 104
    .line 105
    invoke-static {p3, v0, v6}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v5

    .line 109
    check-cast v5, Lp70/m;

    .line 110
    .line 111
    check-cast v5, Lp69/b;

    .line 112
    .line 113
    invoke-virtual {p3, p2}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 114
    .line 115
    .line 116
    move-result v0

    .line 117
    new-instance v6, Lcom/anthropic/claude/chat/bottomsheet/c2;

    .line 118
    .line 119
    const-string v11, "c1bebb4ca5f4"

    .line 120
    .line 121
    const-string v10, ""

    .line 122
    .line 123
    move-object v8, p2

    .line 124
    const/4 p0, 0x1

    .line 125
    invoke-direct/range {v6 .. v12}, Lp70/m;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 126
    .line 127
    .line 128
    invoke-static {p3, v0, v6}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object v6

    .line 132
    check-cast v6, Lp70/m;

    .line 133
    .line 134
    check-cast v6, Lp69/b;

    .line 135
    .line 136
    move-object v7, p3

    .line 137
    const/4 v8, 0x0

    .line 138
    invoke-static/range {v2 .. v8}, Ld73/l;->B3(Lf88/ld;Lf60/bx;Le89/p4;Lp69/b;Lp69/b;Lh9/m;I)V

    .line 139
    .line 140
    .line 141
    :goto_0
    const/4 v0, 0x0

    .line 142
    invoke-virtual {p3, v0}, Lh9/bf;->Z(Z)V

    .line 143
    .line 144
    .line 145
    return-void

    .line 146
    :cond_0
    const v0, 0x338a0ee9

    .line 147
    .line 148
    .line 149
    invoke-virtual {p3, v0}, Lh9/bf;->CD(I)V

    .line 150
    .line 151
    .line 152
    invoke-virtual {p3, p2}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 153
    .line 154
    .line 155
    move-result v0

    .line 156
    new-instance v1, Lcom/anthropic/claude/chat/bottomsheet/c0;

    .line 157
    .line 158
    invoke-direct {v1, p2}, Lcom/anthropic/claude/chat/bottomsheet/c0;-><init>(Ll08/j;)V

    .line 159
    .line 160
    .line 161
    invoke-static {p3, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 162
    .line 163
    .line 164
    move-result-object v0

    .line 165
    check-cast v0, Lp69/j;

    .line 166
    .line 167
    sget-object v1, Lp51/b2;->B:Lp51/b2;

    .line 168
    .line 169
    invoke-static {p3, v1, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    .line 170
    .line 171
    .line 172
    goto :goto_0
.end method

.method public static final H(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$SessionEdits;Ld98/mm;Lp69/b;Le89/rq;Lp69/b;Le00/kw;Lh9/m;II)V
    .locals 10

    move-object v1, p0

    move-object v3, p1

    move-object v5, p4

    move-object v6, p3

    move-object v9, p2

    move-object p2, p5

    move/from16 p3, p7

    move-object/from16 p5, p6

    iget-object v4, p1, Ld98/mm;->B00:Le89/rs;

    and-int/lit8 v0, p8, 0x8

    if-eqz v0, :cond_0

    const/4 v6, 0x0

    :cond_0
    and-int/lit8 v0, p8, 0x20

    if-eqz v0, :cond_1

    const/4 p2, 0x0

    :cond_1
    if-nez v4, :cond_4

    check-cast p5, Lh9/bf;

    const v0, 0x53e605c2

    invoke-virtual {p5, v0}, Lh9/bf;->CD(I)V

    and-int/lit16 v0, p3, 0x380

    xor-int/lit16 v0, v0, 0x180

    const/4 v1, 0x1

    const/16 v4, 0x100

    if-le v0, v4, :cond_2

    invoke-virtual {p5, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    :cond_2
    and-int/lit16 v0, p3, 0x180

    if-eq v0, v4, :cond_3

    const/4 v1, 0x0

    :cond_3
    new-instance v0, Lcom/anthropic/claude/chat/bottomsheet/c3;

    invoke-direct {v0, v9}, Lcom/anthropic/claude/chat/bottomsheet/c3;-><init>(Lp69/b;)V

    invoke-static {p5, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    sget-object v1, Lp51/b2;->B:Lp51/b2;

    invoke-static {p5, v1, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    const/4 v0, 0x0

    invoke-virtual {p5, v0}, Lh9/bf;->Z(Z)V

    return-void

    :cond_4
    check-cast p5, Lh9/bf;

    const v0, 0x53e98a93

    invoke-virtual {p5, v0}, Lh9/bf;->CD(I)V

    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$SessionEdits;->C:Ljava/lang/String;

    const/4 v2, 0x0

    if-eqz v0, :cond_5

    new-instance v2, Le89/rr;

    iget-object v7, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$SessionEdits;->D:Ljava/lang/Integer;

    iget-object v8, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$SessionEdits;->F:Ljava/lang/String;

    invoke-direct {v2, v7, v0, v8}, Le89/rr;-><init>(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V

    :cond_5
    new-instance v8, Le00/cc;

    const/4 v0, 0x2

    invoke-direct {v8, v4, v2, v0}, Le00/cc;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-virtual {p1}, Ld98/mm;->R5()Ld98/dg4;

    move-result-object p8

    invoke-virtual {p1}, Ld98/mm;->R4()Z

    move-result p4

    iget-object v0, p1, Ld98/mm;->Q2:Le92/dl;

    invoke-virtual {v0}, Le92/dl;->K()Z

    move-result v0

    if-eqz v0, :cond_7

    const/4 v0, 0x0

    if-eqz v4, :cond_6

    invoke-interface {v4}, Le89/rs;->C1()Le89/s5;

    move-result-object v0

    :cond_6
    sget-object v7, Le89/s3;->CH:Le89/s3;

    invoke-static {v0, v7}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    const/4 p1, 0x1

    if-eqz v0, :cond_8

    :cond_7
    const/4 p1, 0x0

    :cond_8
    invoke-virtual {v3}, Ld98/mm;->R7()Z

    move-result p6

    invoke-virtual {v3}, Ld98/mm;->F3()Z

    move-result p7

    const/4 p0, 0x1

    if-nez v6, :cond_9

    const/4 p0, 0x0

    :cond_9
    new-instance v0, Lc27/b0;

    const/16 v7, 0xd

    invoke-direct/range {v0 .. v7}, Lc27/b0;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    const v1, 0x53f0b145

    invoke-static {v1, v0, p5}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v3

    shl-int/lit8 v0, p3, 0x9

    const/high16 v1, 0x70000

    and-int/2addr v0, v1

    shl-int/lit8 v1, p3, 0x6

    const/high16 v2, 0x380000

    and-int/2addr v1, v2

    or-int/2addr v0, v1

    shl-int/lit8 v1, p3, 0xc

    const/high16 v2, 0x70000000

    and-int/2addr v1, v2

    or-int p3, v0, v1

    move-object v1, v8

    move-object/from16 v2, p8

    move v4, p1

    move-object v6, v9

    move-object v7, v5

    move/from16 v5, p6

    move/from16 v8, p7

    move v9, p0

    move-object p0, p2

    move-object p1, v3

    move v3, p4

    move-object p2, p5

    const/4 p4, 0x6

    invoke-static/range {v1 .. v14}, Ld72/n5;->BF(Le00/cc;Ld98/dg4;ZZZLp69/b;Lp69/b;ZZLe00/kw;Li9/d;Lh9/m;II)V

    const/4 v0, 0x0

    invoke-virtual {p5, v0}, Lh9/bf;->Z(Z)V

    return-void
.end method

.method public static final J(Ld98/mm;Ll08/j;Lh9/bf;)V
    .locals 15

    move-object/from16 v14, p2

    iget-object v9, p0, Ld98/mm;->B06:Le89/sk;

    move-object/from16 v10, p1

    const/4 v8, 0x0

    if-nez v9, :cond_0

    const v0, -0x539fafd3

    invoke-virtual {v14, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v14, v10}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Ld98/bf9;

    const/4 v2, 0x3

    invoke-direct {v1, v10, v2}, Ld98/bf9;-><init>(Ll08/j;B)V

    invoke-static {v14, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    sget-object v1, Lp51/b2;->B:Lp51/b2;

    invoke-static {v14, v1, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    invoke-virtual {v14, v8}, Lh9/bf;->Z(Z)V

    return-void

    :cond_0
    const v0, -0x539c4c8d

    invoke-virtual {v14, v0}, Lh9/bf;->CD(I)V

    invoke-interface {v9, v14}, Le89/sk;->B(Lh9/bf;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v14, v10}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v11

    new-instance v0, Le00/fr;

    const-string v4, ""

    const-string v5, "c1bebb4ca5f4"

    move-object v2, v10

    const/4 v1, 0x0

    const/4 v3, 0x0

    const/4 v6, 0x1

    const/4 v7, 0x2

    invoke-direct/range {v0 .. v7}, Le00/fr;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    invoke-static {v14, v11, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lp70/m;

    check-cast v7, Lp69/b;

    new-instance v0, Ld72/kq;

    const-class v2, Le89/sk;

    const-string v3, "canClose"

    const-string v4, "getCanClose()Z"

    move-object v1, v9

    const/4 v5, 0x0

    const/16 v6, 0xe

    invoke-direct/range {v0 .. v6}, Ld72/kq;-><init>(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    new-instance v1, Ld98/bs7;

    const/16 v2, 0x8

    invoke-direct {v1, v9, v10, v2}, Ld98/bs7;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    const v2, -0x27448bca

    invoke-static {v2, v1, v14}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v13

    move-object v1, v7

    move-object v12, v0

    move-object v0, p0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x1

    const/4 v11, 0x0

    const/16 p0, 0x180

    const/16 p1, 0xc06

    const/16 p2, 0xbf8

    invoke-static/range {v0 .. v17}, Ld72/nw;->J(Ljava/lang/String;Lp69/b;ZZLh14/h9;Lh14/f6;ZLp69/j;Lp83/f;Lp69/j;ZLp69/j;Lp69/b;Li9/d;Lh9/m;III)V

    invoke-virtual {v14, v8}, Lh9/bf;->Z(Z)V

    return-void
.end method

.method public static final K(Ld98/mm;Ll08/j;Lh9/bf;)V
    .locals 27

    move-object/from16 v4, p0

    move-object/from16 v8, p2

    invoke-virtual {v8, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual/range {p2 .. p2}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    sget-object v7, Lh9/l;->B:Lh9/bs;

    if-nez v0, :cond_0

    if-ne v3, v7, :cond_1

    :cond_0
    new-instance v3, Le89/ss;

    new-instance v0, Ld98/qg;

    const/16 v1, 0x16

    invoke-direct {v0, v4, v1}, Ld98/qg;-><init>(Ld98/mm;B)V

    new-instance v1, Ld98/qg;

    const/16 v2, 0x17

    invoke-direct {v1, v4, v2}, Ld98/qg;-><init>(Ld98/mm;B)V

    new-instance v2, Ld98/qg;

    const/16 v5, 0x18

    invoke-direct {v2, v4, v5}, Ld98/qg;-><init>(Ld98/mm;B)V

    invoke-direct {v3, v0, v1, v2}, Le89/ss;-><init>(Ld98/qg;Ld98/qg;Ld98/qg;)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_1
    check-cast v3, Le89/ss;

    iget-object v0, v4, Ld98/mm;->XB:Le89/gj;

    iget-object v6, v0, Le89/gj;->BX:Le89/sv;

    const/4 v9, 0x0

    const/4 v15, 0x0

    if-nez v6, :cond_2

    const v0, 0x42d569b8

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    :goto_0
    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    goto :goto_1

    :cond_2
    const v0, -0x7174fc97

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    check-cast v6, Lf41/fj;

    iget-object v5, v6, Lf41/fj;->CF:Lf41/l9;

    const v0, 0x6c4330f4

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v5}, Lf41/l9;->D()Lj18/d59;

    move-result-object v2

    if-eqz v2, :cond_6

    iget-object v0, v6, Lf41/fj;->CG:Lf41/kz;

    invoke-virtual {v0}, Lf41/kz;->B()Z

    move-result v0

    if-nez v0, :cond_3

    const/4 v2, 0x0

    :cond_3
    if-eqz v2, :cond_6

    const v0, 0x7f1422a3

    invoke-static {v0, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v8, v2}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v10}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    iget-object v1, v6, Lf41/fj;->CH:Ld98/bp6;

    iget-object v4, v6, Lf41/fj;->CJ:Lf41/k8;

    iget-object v6, v6, Lf41/fj;->CK:Lf16/xp;

    invoke-virtual/range {p2 .. p2}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v9

    if-nez v0, :cond_4

    if-ne v9, v7, :cond_5

    :cond_4
    new-instance v9, Le89/sr;

    new-instance v0, Lf13/c2;

    const/16 v7, 0xc

    invoke-direct/range {v0 .. v7}, Lf13/c2;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    new-instance v1, Li9/d;

    const v2, -0x524df059

    const/4 v3, 0x1

    invoke-direct {v1, v2, v0, v3}, Li9/d;-><init>(ILjava/lang/Object;Z)V

    invoke-direct {v9, v1, v10}, Le89/sr;-><init>(Li9/d;Ljava/lang/String;)V

    invoke-virtual {v8, v9}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_5
    check-cast v9, Le89/sr;

    :cond_6
    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    goto :goto_0

    :goto_1
    move-object/from16 v0, p1

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v10

    new-instance v0, Le00/fr;

    const-string v4, ""

    const-string v5, "c1bebb4ca5f4"

    move-object/from16 v2, p1

    const/4 v1, 0x0

    const/4 v3, 0x0

    const/4 v6, 0x1

    const/4 v7, 0x4

    invoke-direct/range {v0 .. v7}, Le00/fr;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    invoke-static {v8, v10, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Lp70/m;

    check-cast v12, Lp69/b;

    move-object v13, v8

    const/4 v10, 0x1

    const/4 v11, 0x0

    const/16 v14, 0x1b0

    invoke-static/range {v9 .. v14}, Ld72/nt;->F(Ljava/lang/Object;ZZLp69/b;Lh9/m;I)V

    if-eqz v9, :cond_7

    const v0, -0x7174e855

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    iget-object v12, v9, Le89/sr;->B:Ljava/lang/String;

    invoke-virtual {v8, v2}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v10

    new-instance v0, Le00/fr;

    const-string v4, ""

    const-string v5, "c1bebb4ca5f4"

    const/4 v7, 0x5

    invoke-direct/range {v0 .. v7}, Le00/fr;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    invoke-static {v8, v10, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lp70/m;

    check-cast v10, Lp69/b;

    iget-object v0, v9, Le89/sr;->C:Li9/d;

    move-object v9, v12

    move-object/from16 v22, v0

    move-object/from16 v23, p2

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x1

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v24, 0x180

    const/16 v25, 0x6

    const/16 v26, 0x1bf8

    invoke-static/range {v9 .. v26}, Ld72/nw;->J(Ljava/lang/String;Lp69/b;ZZLh14/h9;Lh14/f6;ZLp69/j;Lp83/f;Lp69/j;ZLp69/j;Lp69/b;Li9/d;Lh9/m;III)V

    :goto_2
    invoke-virtual {v8, v1}, Lh9/bf;->Z(Z)V

    return-void

    :cond_7
    const v0, 0x42d9f686

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    goto :goto_2
.end method

.method public static final L(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$Usage;Ld98/mm;Ll08/j;Lp69/g;Lh9/bf;)V
    .locals 34

    move-object/from16 v15, p4

    const v0, -0x73865ced

    invoke-virtual {v15, v0}, Lh9/bf;->CD(I)V

    move-object/from16 v0, p1

    iget-object v0, v0, Ld98/mm;->B05:Le89/xb;

    move-object/from16 v33, v0

    sget-object v32, Lp51/b2;->B:Lp51/b2;

    const/4 v13, 0x0

    if-nez v0, :cond_0

    const v0, 0x3f0ce205

    invoke-virtual {v15, v0}, Lh9/bf;->CD(I)V

    move-object/from16 v2, p2

    invoke-virtual {v15, v2}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Lcom/anthropic/claude/chat/bottomsheet/c6;

    invoke-direct {v1, v2}, Lcom/anthropic/claude/chat/bottomsheet/c6;-><init>(Ll08/j;)V

    invoke-static {v15, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    move-object/from16 v1, v32

    invoke-static {v15, v1, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    invoke-virtual {v15, v13}, Lh9/bf;->Z(Z)V

    goto/16 :goto_a

    :cond_0
    const v0, 0x3f113adf

    invoke-virtual {v15, v0}, Lh9/bf;->CD(I)V

    sget-object v0, Li62/cv;->C:Lh9/b7;

    invoke-virtual {v15, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v31

    check-cast v31, Li62/cs;

    new-array v0, v13, [Ljava/lang/Object;

    move-object/from16 v3, v31

    invoke-virtual {v15, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    new-instance v2, Ld92/x;

    const/16 v4, 0x1d

    invoke-direct {v2, v3, v4}, Ld92/x;-><init>(Ljava/lang/Object;B)V

    invoke-static {v15, v1, v2}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lp69/b;

    invoke-static {v0, v1, v15, v13}, Lj3/b;->H([Ljava/lang/Object;Lp69/b;Lh9/m;I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    sget-object v9, Lh9/l;->B:Lh9/bs;

    const/16 v19, 0x0

    const/16 v22, 0x0

    if-eqz v0, :cond_d

    const v0, 0x3f127959

    invoke-virtual {v15, v0}, Lh9/bf;->CD(I)V

    sget-object v12, Le00/lj;->INSTANCE:Le00/lj;

    new-instance v0, Lcom/anthropic/claude/chat/bottomsheet/cb;

    const-string v5, "c1bebb4ca5f4"

    const-string v4, ""

    move-object/from16 v2, p2

    const/4 v1, 0x0

    const/4 v3, 0x0

    const/4 v6, 0x1

    invoke-direct/range {v0 .. v6}, Lp70/m;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    const-class v1, Le00/ll;

    invoke-static {v1}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v1

    invoke-static {v1}, Ll01/b;->L(Lp70/h;)Ljava/lang/String;

    move-result-object v1

    sget-object v18, Lh14/g1;->G:Lh14/h9;

    invoke-virtual/range {p4 .. p4}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v8

    if-ne v8, v9, :cond_1

    sget-object v8, Le00/bn;->CM:Le00/bn;

    invoke-virtual {v15, v8}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_1
    check-cast v8, Lp69/g;

    invoke-virtual/range {p4 .. p4}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v10

    if-ne v10, v9, :cond_2

    sget-object v10, Le00/bk;->CJ:Le00/bk;

    invoke-virtual {v15, v10}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_2
    check-cast v10, Lp69/b;

    invoke-virtual/range {p4 .. p4}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v9, :cond_3

    sget-object v3, Le00/bk;->CK:Le00/bk;

    invoke-virtual {v15, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_3
    check-cast v3, Lp69/b;

    invoke-virtual/range {p4 .. p4}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v6

    if-ne v6, v9, :cond_4

    new-instance v6, Ld98/bf4;

    const/4 v2, 0x4

    invoke-direct {v6, v12, v2}, Ld98/bf4;-><init>(Ljava/lang/Object;B)V

    invoke-virtual {v15, v6}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_4
    check-cast v6, Lp69/b;

    move-object v5, v12

    move-object v7, v15

    const/4 v2, 0x1

    const/4 v4, 0x0

    invoke-static/range {v1 .. v7}, Lk28/b;->BK(Ljava/lang/Object;ZLp69/b;Lp69/b;Ljava/lang/Object;Lp69/b;Lh9/m;)Ll08/j;

    move-result-object v2

    const v3, 0x1c7feaa3

    invoke-virtual {v15, v3}, Lh9/bf;->CD(I)V

    invoke-virtual {v15, v13}, Lh9/bf;->Z(Z)V

    invoke-static {v1, v15}, Lg04/b;->BM(Ljava/lang/String;Lh9/m;)Lh14/b4;

    move-result-object v5

    invoke-virtual {v15, v5}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v3

    invoke-virtual {v15, v2}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v3, v4

    invoke-virtual/range {p4 .. p4}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v11

    if-nez v3, :cond_5

    if-ne v11, v9, :cond_6

    :cond_5
    new-instance v11, Ld99/bc_;

    const/4 v3, 0x2

    invoke-direct {v11, v5, v2, v12, v3}, Ld99/bc_;-><init>(Lh14/b4;Ll08/j;Ljava/lang/Object;B)V

    invoke-virtual {v15, v11}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_6
    check-cast v11, Lp69/b;

    const v3, -0x28de18e5

    invoke-static {v3, v13, v15}, Le8/l;->M(IZLh9/bf;)Ljava/lang/Object;

    move-result-object v17

    move-object/from16 v3, v17

    if-ne v3, v9, :cond_7

    invoke-static {v13, v15}, Lh0/ct;->M(ILh9/bf;)Lh9/cf;

    move-result-object v17

    :cond_7
    check-cast v17, Lh9/cf;

    invoke-virtual/range {p4 .. p4}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v14

    if-ne v14, v9, :cond_8

    invoke-static {v13}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v14

    invoke-virtual {v15, v14}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_8
    check-cast v14, Lh9/c6;

    invoke-virtual {v15, v11}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v3

    invoke-virtual {v15, v13}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v4, v3

    invoke-virtual/range {p4 .. p4}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v4, :cond_9

    if-ne v3, v9, :cond_a

    :cond_9
    new-instance v3, Ld37/b8;

    const/4 v4, 0x4

    invoke-direct {v3, v11, v4}, Ld37/b8;-><init>(Lp69/b;B)V

    invoke-virtual {v15, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_a
    check-cast v3, Lp69/b;

    new-instance v27, Ld38/gf;

    move-object/from16 v4, v27

    const/16 v6, 0x11

    invoke-direct {v4, v11, v0, v6}, Ld38/gf;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    sget-object v20, Lh14/gz;->CG:Lh14/gz;

    move-object v15, v1

    move-object/from16 v16, v2

    move-object/from16 v21, v8

    move-object/from16 v23, v10

    move-object/from16 v25, v5

    move-object/from16 v26, v3

    move-object/from16 v28, p4

    const/16 v24, 0x0

    const/16 v29, 0xe06

    const/16 v30, 0x0

    invoke-static/range {v14 .. v30}, Lg04/b;->J(Lh9/c6;Ljava/lang/String;Ll08/j;Lh9/bm;Lh14/h9;Lp69/g;Lh14/gz;Lp69/g;ZLp69/b;Lp69/b;Lh14/b4;Lp69/b;Lp69/b;Lh9/m;II)V

    move-object v15, v7

    invoke-virtual {v7, v2}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual/range {p4 .. p4}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v10

    if-nez v0, :cond_b

    if-ne v10, v9, :cond_c

    :cond_b
    new-instance v10, Lh14/h3;

    move-object v1, v10

    move-object v3, v14

    move-object/from16 v4, v17

    move-object v6, v11

    invoke-direct/range {v1 .. v6}, Lh14/h3;-><init>(Ll08/j;Lh9/c6;Lh9/cf;Lh14/b4;Lp69/b;)V

    invoke-virtual {v7, v10}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_c
    check-cast v10, Lh14/h3;

    invoke-virtual {v7, v13}, Lh9/bf;->Z(Z)V

    goto :goto_0

    :cond_d
    const v0, 0x3f144ef3

    invoke-virtual {v15, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v15, v13}, Lh9/bf;->Z(Z)V

    const/4 v10, 0x0

    :goto_0
    move-object/from16 v4, p0

    invoke-virtual {v15, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    move-object/from16 v1, p3

    invoke-virtual {v15, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v15, v10}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    move-object/from16 v1, p2

    invoke-virtual {v15, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    move-object/from16 v11, p1

    invoke-virtual {v15, v11}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual/range {p4 .. p4}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v12

    sget-object v8, Le89/xd;->CH:Le89/xd;

    const/4 v3, 0x0

    if-nez v0, :cond_e

    if-ne v12, v9, :cond_12

    :cond_e
    iget-boolean v0, v4, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$Usage;->C:Z

    move-object v7, v8

    if-nez v0, :cond_10

    iget-boolean v0, v4, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$Usage;->B:Z

    if-eqz v0, :cond_f

    sget-object v7, Le89/xd;->CG:Le89/xd;

    goto :goto_1

    :cond_f
    sget-object v7, Le89/xd;->CF:Le89/xd;

    :cond_10
    :goto_1
    new-instance v12, Le89/xc;

    if-eqz v10, :cond_11

    new-instance p3, Le00/fc;

    move-object/from16 v0, p3

    invoke-direct {v0, v10, v13}, Le00/fc;-><init>(Lh14/h3;B)V

    :cond_11
    new-instance v0, Lcom/anthropic/claude/chat/bottomsheet/cc;

    const-string v5, "c1bebb4ca5f4"

    const-string v4, ""

    move-object/from16 v2, p2

    const/4 v1, 0x0

    const/4 v6, 0x1

    invoke-direct/range {v0 .. v6}, Lp70/m;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    new-instance v1, Ld98/j4;

    const/4 v2, 0x6

    invoke-direct {v1, v11, v2}, Ld98/j4;-><init>(Ld98/mm;B)V

    move-object/from16 v2, p3

    invoke-direct {v12, v7, v2, v0, v1}, Le89/xc;-><init>(Le89/xd;Lp69/g;Lcom/anthropic/claude/chat/bottomsheet/cc;Ld98/j4;)V

    invoke-virtual {v15, v12}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_12
    check-cast v12, Le89/xc;

    check-cast v33, Lf41/g7;

    iget-object v6, v12, Le89/xc;->B:Le89/xd;

    const v0, -0x3c3c6615

    invoke-virtual {v15, v0}, Lh9/bf;->CD(I)V

    move-object/from16 v1, v33

    iget-object v11, v1, Lf41/g7;->B:Lf41/jt;

    iget-object v14, v1, Lf41/g7;->C:Lp69/b;

    invoke-virtual/range {p4 .. p4}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v4

    if-ne v4, v9, :cond_18

    const/4 v5, 0x0

    if-eqz v11, :cond_13

    invoke-virtual {v11}, Lf41/jt;->P1()Lf33/jg;

    move-result-object v0

    if-eqz v0, :cond_13

    iget-object v0, v0, Lf33/jg;->K2:Lk73/b0;

    if-eqz v0, :cond_13

    iget v0, v0, Lk73/b0;->JX:I

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    :cond_13
    invoke-virtual {v6}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    if-eqz v0, :cond_17

    sget-object v7, Lc70/tn;->CG:Lc70/tn;

    const/4 v2, 0x1

    if-eq v0, v2, :cond_14

    new-instance v4, Lk73/f3;

    invoke-direct {v4, v5, v7}, Lk73/f3;-><init>(Ljava/lang/Integer;Lc70/tn;)V

    goto :goto_2

    :cond_14
    new-instance v4, Lk73/f5;

    invoke-interface {v14}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lk73/ff;

    if-eqz v0, :cond_15

    iget-object v0, v0, Lk73/ff;->C:Lk73/fj;

    if-nez v0, :cond_16

    :cond_15
    sget-object v0, Lk73/fg;->CH:Lk73/fg;

    :cond_16
    invoke-direct {v4, v0, v5, v7}, Lk73/f5;-><init>(Lk73/fj;Ljava/lang/Integer;Lc70/tn;)V

    goto :goto_2

    :cond_17
    new-instance v4, Lk73/f8;

    invoke-direct {v4, v5}, Lk73/f8;-><init>(Ljava/lang/Integer;)V

    :goto_2
    invoke-virtual {v15, v4}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_18
    check-cast v4, Lk73/f7;

    const/4 v5, 0x1

    if-eq v6, v8, :cond_19

    const/4 v5, 0x0

    :cond_19
    invoke-virtual/range {p4 .. p4}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v9, :cond_1a

    const v0, 0x7fffffff

    const/4 v2, 0x6

    invoke-static {v0, v13, v13, v2}, Lm90/jm;->B(IILp69/g;I)Lp92/k;

    move-result-object v2

    invoke-virtual {v15, v2}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_1a
    check-cast v2, Lp92/p;

    if-eqz v5, :cond_1b

    const v0, -0x1eba9248

    invoke-virtual {v15, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v15, v13}, Lh9/bf;->Z(Z)V

    move-object v0, v2

    goto :goto_3

    :cond_1b
    const v0, -0x1eba8d4e

    invoke-virtual {v15, v0}, Lh9/bf;->CD(I)V

    sget-object v0, Lk43/b;->B:Lh9/b7;

    invoke-virtual {v15, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp92/p;

    invoke-virtual {v15, v13}, Lh9/bf;->Z(Z)V

    :goto_3
    const/4 v6, 0x4

    invoke-static {v4, v0, v13, v15, v6}, Lj78/c0;->C2(Lk73/f7;Lp92/p;Lp69/b;Lh9/m;I)Lk73/bh;

    move-result-object v14

    if-eqz v5, :cond_1c

    const v0, 0x4769d126

    invoke-virtual {v15, v0}, Lh9/bf;->CD(I)V

    sget-object v0, Lk43/b;->B:Lh9/b7;

    invoke-virtual {v15, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lp92/p;

    new-instance v9, Lb08/c1;

    const v0, 0x7f14279d

    invoke-static {v0, v15}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v7

    iget-object v4, v1, Lf41/g7;->D:Lp69/b;

    new-instance v0, Lf16/cn8;

    move-object v1, v14

    move-object v3, v12

    const/16 v6, 0x1b

    invoke-direct/range {v0 .. v6}, Lf16/cn8;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    const v1, 0x5f3dc1a6

    invoke-static {v1, v0, v15}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v0

    const/16 v1, 0xc

    invoke-direct {v9, v7, v13, v0, v1}, Lb08/c1;-><init>(Ljava/lang/String;Li9/d;Li9/d;I)V

    invoke-virtual {v15, v13}, Lh9/bf;->Z(Z)V

    :goto_4
    invoke-virtual {v15, v13}, Lh9/bf;->Z(Z)V

    goto/16 :goto_9

    :cond_1c
    const v0, 0x477914f7

    invoke-virtual {v15, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v15, v13}, Lh9/bf;->Z(Z)V

    if-nez v11, :cond_1d

    const v0, 0x4779bf76

    invoke-virtual {v15, v0}, Lh9/bf;->CD(I)V

    const/4 v4, 0x0

    :goto_5
    invoke-virtual {v15, v13}, Lh9/bf;->Z(Z)V

    goto :goto_6

    :cond_1d
    const v0, 0x4779bf77

    invoke-virtual {v15, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v15, v11}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v8

    new-instance v0, Lf36/bf7;

    const-string v4, ""

    const-string v5, "4973089149ac"

    move-object v2, v11

    const/4 v1, 0x1

    const/4 v6, 0x0

    const/16 v7, 0x10

    invoke-direct/range {v0 .. v7}, Lf36/bf7;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    invoke-static {v15, v8, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp70/m;

    check-cast v0, Lp69/g;

    invoke-static {v11, v0, v15}, Lf07/bv;->C0(Lf33/jf;Lp69/g;Lh9/m;)Lf19/gc;

    move-result-object v4

    goto :goto_5

    :goto_6
    if-eqz v11, :cond_1e

    const v0, -0x1eb9f151

    invoke-virtual {v15, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v15, v11}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Lf33/bq6;

    const/16 v2, 0x19

    invoke-direct {v1, v11, v2}, Lf33/bq6;-><init>(Ljava/lang/Object;B)V

    invoke-static {v15, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    invoke-static {v15, v11, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    :goto_7
    invoke-virtual {v15, v13}, Lh9/bf;->Z(Z)V

    goto :goto_8

    :cond_1e
    const v0, 0x477cc677

    invoke-virtual {v15, v0}, Lh9/bf;->CD(I)V

    goto :goto_7

    :goto_8
    invoke-virtual {v15, v14}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v15, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual/range {p4 .. p4}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_1f

    if-ne v3, v9, :cond_20

    :cond_1f
    new-instance v3, Lf19/cb;

    const/4 v0, 0x1

    invoke-direct {v3, v14, v4, v0}, Lf19/cb;-><init>(Lk73/bh;Lf19/gc;B)V

    invoke-virtual {v15, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_20
    check-cast v3, Lp69/b;

    new-instance v9, Lb08/c1;

    const v0, 0x7f1427c5

    invoke-static {v0, v15}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v5

    new-instance v0, Lf36/b83;

    const/4 v1, 0x7

    invoke-direct {v0, v14, v3, v1}, Lf36/b83;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    const v1, 0x38fb7b8a

    invoke-static {v1, v0, v15}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v0

    new-instance v1, Lf36/rf;

    const/16 v2, 0xc

    invoke-direct {v1, v12, v4, v14, v2}, Lf36/rf;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    const v2, 0x13fd894b

    invoke-static {v2, v1, v15}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v1

    const/4 v2, 0x2

    invoke-direct {v9, v5, v0, v1, v2}, Lb08/c1;-><init>(Ljava/lang/String;Li9/d;Li9/d;I)V

    goto/16 :goto_4

    :goto_9
    const/16 v17, 0x0

    if-eqz v10, :cond_21

    const v0, 0x3f24b42e

    invoke-virtual {v15, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v15, v10}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Lcom/anthropic/claude/chat/bottomsheet/c7;

    invoke-direct {v1, v10}, Lcom/anthropic/claude/chat/bottomsheet/c7;-><init>(Lh14/h3;)V

    invoke-static {v15, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    move-object/from16 v1, v32

    invoke-static {v15, v1, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    new-instance v20, Le00/c1;

    move-object/from16 v0, v20

    move-object/from16 v2, v31

    const/4 v1, 0x5

    invoke-direct {v0, v9, v2, v10, v1}, Le00/c1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    move-object v9, v10

    move-object/from16 v21, p4

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v18, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x7fe

    invoke-static/range {v9 .. v24}, Lh14/dq;->G(Lh14/h3;Lj6/w;Lh14/f7;ZZFLp69/b;Lp92/p;Lp69/g;Lh0/jh;ZLp69/k;Lh9/m;III)V

    move-object/from16 v0, p4

    invoke-static {v0, v13, v13, v13}, Lh0/ct;->B5(Lh9/bf;ZZZ)V

    return-void

    :cond_21
    const v0, 0x3f32cbaf

    invoke-virtual {v15, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v15, v13}, Lh9/bf;->Z(Z)V

    iget-object v7, v9, Lb08/c1;->H:Ljava/lang/Object;

    check-cast v7, Ljava/lang/String;

    move-object/from16 v0, p2

    invoke-virtual {v15, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v8

    new-instance v0, Lcom/anthropic/claude/chat/bottomsheet/c9;

    const-string v5, "c1bebb4ca5f4"

    const-string v4, ""

    move-object/from16 v2, p2

    const/4 v1, 0x0

    const/4 v3, 0x0

    const/4 v6, 0x1

    invoke-direct/range {v0 .. v6}, Lp70/m;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    invoke-static {v15, v8, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lp70/m;

    iget-boolean v4, v9, Lb08/c1;->F:Z

    iget-object v12, v9, Lb08/c1;->C:Ljava/lang/Object;

    check-cast v12, Lp69/j;

    iget-boolean v11, v9, Lb08/c1;->G:Z

    iget-object v14, v9, Lb08/c1;->D:Ljava/lang/Object;

    check-cast v14, Li9/d;

    check-cast v2, Lp69/b;

    move-object v1, v7

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/16 v16, 0x180

    const/16 v18, 0x13f0

    invoke-static/range {v1 .. v18}, Ld72/nw;->J(Ljava/lang/String;Lp69/b;ZZLh14/h9;Lh14/f6;ZLp69/j;Lp83/f;Lp69/j;ZLp69/j;Lp69/b;Li9/d;Lh9/m;III)V

    invoke-virtual {v15, v13}, Lh9/bf;->Z(Z)V

    :goto_a
    invoke-virtual {v15, v13}, Lh9/bf;->Z(Z)V

    return-void
.end method

.method public static final M(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$SessionEdits;Le89/rr;Ld98/mm;Le89/rs;Lh14/fw;Lp69/b;ZLe89/rq;Lh9/m;II)V
    .locals 13

    move-object v2, p1

    move-object/from16 v12, p8

    check-cast v12, Lh9/bf;

    const v0, -0x4a7b14f4

    invoke-virtual {v12, v0}, Lh9/bf;->CG(I)Lh9/m;

    move/from16 v4, p9

    invoke-static {v12, p0, v4, v4}, Lg51/d;->H4(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {v12, p1, v4, v0}, Lg51/d;->V(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {v12, p2, v4, v0}, Lg51/d;->BB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p3

    invoke-static {v12, v1, v4, v0}, Lg51/d;->HF(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p4

    invoke-static {v12, v1, v4, v0}, Lg51/d;->CB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v3, p5

    invoke-static {v12, v3, v4, v0}, Lg51/d;->GM(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move/from16 v1, p6

    invoke-static {v12, v1, v4, v0}, Lg51/d;->DC(Ljava/lang/Object;ZII)I

    move-result v0

    move/from16 v1, p10

    move-object/from16 v5, p7

    invoke-static {v12, v5, v4, v1, v0}, Lg51/d;->F4(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result p1

    invoke-static {v12, p1}, Lg51/d;->JB(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_4

    and-int/lit16 v0, v1, 0x80

    if-eqz v0, :cond_0

    const/16 p7, 0x0

    :cond_0
    invoke-static {v3, v12}, Lh9/j;->BS(Ljava/lang/Object;Lh9/m;)Lh9/c6;

    move-result-object v8

    iget-object v0, p2, Ld98/mm;->ZX:Lb64/q;

    iget-object v1, v0, Lb64/q;->CH:Ljava/lang/Object;

    check-cast v1, Lh9/b3;

    invoke-virtual {v1}, Lh9/b3;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ld98/dg4;

    if-eqz v1, :cond_1

    iget-object v0, v0, Lb64/q;->CG:Ljava/lang/Object;

    check-cast v0, Ld98/hh;

    invoke-virtual {v0}, Ld98/hh;->invoke()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/List;

    goto :goto_0

    :cond_1
    sget-object v1, Lp52/b9;->CF:Lp52/b9;

    :goto_0
    iget-object v0, p2, Ld98/mm;->W6:Le92/l4;

    invoke-virtual {v0}, Le92/l4;->F()Le32/p2;

    move-result-object v0

    invoke-static {v0}, Le32/k7;->W(Le32/p2;)Z

    move-result v0

    xor-int/lit8 v4, v0, 0x1

    const-class v0, Lj73/b9;

    invoke-static {v0, v12}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lj73/b9;

    iget-object v5, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$SessionEdits;->B:Lk26/bj;

    const/16 v0, 0x100

    invoke-static {p1, v0}, Lg51/r;->D(II)Z

    move-result v0

    invoke-virtual {v12, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v6

    or-int/2addr v0, v6

    const/16 v6, 0x4020

    invoke-static {p1, v6}, Lg51/r;->D(II)Z

    move-result v6

    or-int/2addr v0, v6

    invoke-virtual {v12, v4}, Lh9/bf;->M(Z)Z

    move-result v6

    or-int/2addr v0, v6

    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    move-result v5

    invoke-virtual {v12, v5}, Lh9/bf;->J(I)Z

    move-result v5

    or-int/2addr v0, v5

    const/high16 v5, 0x800000

    invoke-static {p1, v5}, Lg51/r;->D(II)Z

    move-result v5

    or-int/2addr v0, v5

    invoke-virtual {v12, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v5

    or-int/2addr v5, v0

    invoke-virtual {v12}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v0

    if-nez v5, :cond_2

    sget-object v5, Lh9/l;->B:Lh9/bs;

    if-ne v0, v5, :cond_3

    :cond_2
    new-instance v0, Le89/rt;

    iget-object v5, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$SessionEdits;->B:Lk26/bj;

    new-instance v6, Ld98/qg;

    const/16 v7, 0x14

    invoke-direct {v6, p2, v7}, Ld98/qg;-><init>(Ld98/mm;B)V

    new-instance v7, Ld98/qg;

    const/16 v9, 0x15

    invoke-direct {v7, p2, v9}, Ld98/qg;-><init>(Ld98/mm;B)V

    new-instance v9, Le00/fn;

    const/4 v10, 0x0

    invoke-direct {v9, p2, v3, v10}, Le00/fn;-><init>(Ld98/mm;Lj73/b9;B)V

    new-instance v11, Le00/fp;

    invoke-direct {v11, p2, v8}, Le00/fp;-><init>(Ld98/mm;Lh9/c6;)V

    move-object/from16 v3, p4

    move/from16 v8, p6

    move-object/from16 v10, p7

    invoke-direct/range {v0 .. v11}, Le89/rt;-><init>(Ljava/util/List;Le89/rr;Lh14/fw;ZLk26/bj;Ld98/qg;Ld98/qg;ZLe00/fn;Le89/rq;Le00/fp;)V

    invoke-virtual {v12, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_3
    check-cast v0, Le89/rt;

    shr-int/lit8 v1, p1, 0x6

    and-int/lit8 v1, v1, 0x70

    move-object/from16 v3, p3

    invoke-interface {v3, v0, v12, v1}, Le89/rs;->C4(Le89/rt;Lh9/m;I)V

    goto :goto_1

    :cond_4
    invoke-virtual {v12}, Lh9/bf;->C4()V

    :goto_1
    invoke-virtual {v12}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_5

    new-instance v12, Le00/fq;

    move-object p1, v2

    move/from16 p8, p9

    move/from16 p9, p10

    invoke-direct/range {v12 .. v22}, Le00/fq;-><init>(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$SessionEdits;Le89/rr;Ld98/mm;Le89/rs;Lh14/fw;Lp69/b;ZLe89/rq;II)V

    iput-object v12, v0, Lh9/ct;->F:Lp69/j;

    :cond_5
    return-void
.end method

.method public static final N(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$SessionEdits;Ld98/mm;Lp69/b;Lp69/b;Lp69/b;Lh9/m;I)V
    .locals 14

    move-object/from16 v8, p5

    check-cast v8, Lh9/bf;

    const v0, -0x8125399

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    move/from16 v2, p6

    invoke-static {v8, p0, v2, v2}, Lg51/d;->H4(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {v8, p1, v2, v0}, Lg51/d;->V(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v6, p2

    invoke-static {v8, v6, v2, v0}, Lg51/d;->GB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p3

    invoke-static {v8, v1, v2, v0}, Lg51/d;->GF(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v3, p4

    invoke-static {v8, v3, v2, v0}, Lg51/d;->GJ(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v7

    invoke-static {v8, v7}, Lg51/d;->J8(Ljava/lang/Object;I)Z

    move-result v0

    move/from16 p5, p6

    if-eqz v0, :cond_a

    invoke-static {v1, v8}, Lh9/j;->BS(Ljava/lang/Object;Lh9/m;)Lh9/c6;

    move-result-object v3

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v9

    sget-object v10, Lh9/l;->B:Lh9/bs;

    if-ne v9, v10, :cond_1

    iget-object v0, p1, Ld98/mm;->B00:Le89/rs;

    const/4 v9, 0x0

    if-eqz v0, :cond_0

    invoke-interface {v0}, Le89/rs;->C3()Lp69/g;

    move-result-object v0

    if-eqz v0, :cond_0

    new-instance v9, Le00/kw;

    new-instance v1, Ld98/ds6;

    const/16 v2, 0xd

    invoke-direct {v1, v3, v2}, Ld98/ds6;-><init>(Lh9/c6;B)V

    invoke-direct {v9, v1, v0}, Le00/kw;-><init>(Ld98/ds6;Lp69/g;)V

    :cond_0
    invoke-virtual {v8, v9}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_1
    check-cast v9, Le00/kw;

    sget-object v0, Lh14/h8;->B:Lh9/b7;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/b;

    invoke-interface {v0}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v0

    const/4 v4, 0x1

    if-nez v0, :cond_2

    const/4 v4, 0x0

    :cond_2
    if-nez v4, :cond_3

    const/4 v5, 0x1

    if-eqz v9, :cond_4

    iget-object v0, v9, Le00/kw;->D:Lh23/cm;

    invoke-virtual {v0}, Lh23/cm;->B()Z

    move-result v0

    if-ne v0, v5, :cond_4

    :cond_3
    const/4 v5, 0x0

    :cond_4
    invoke-virtual {v8, v5}, Lh9/bf;->M(Z)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_5

    if-ne v3, v10, :cond_6

    :cond_5
    new-instance v3, Lm3/cf;

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    iput-object v0, v3, Lm3/cf;->B:Ljava/lang/Object;

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_6
    check-cast v3, Lm3/cf;

    iget-object v0, v3, Lm3/cf;->B:Ljava/lang/Object;

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_7

    invoke-interface/range {p2 .. p2}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_7

    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v3

    if-eqz v3, :cond_b

    new-instance v13, Le00/fd;

    const/16 p6, 0x0

    invoke-direct/range {v13 .. v20}, Le00/fd;-><init>(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$SessionEdits;Ld98/mm;Lp69/b;Lp69/b;Lp69/b;IB)V

    :goto_0
    iput-object v13, v3, Lh9/ct;->F:Lp69/j;

    return-void

    :cond_7
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    iput-object v0, v3, Lm3/cf;->B:Ljava/lang/Object;

    shr-int/lit8 v11, v7, 0x6

    invoke-static {v6, v8}, Lh9/j;->BS(Ljava/lang/Object;Lh9/m;)Lh9/c6;

    move-result-object v12

    sget-object v0, Lk58/f6;->B:Lh9/b7;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lk58/f5;

    const/4 v1, 0x0

    if-eqz v4, :cond_8

    if-eqz v2, :cond_8

    const v0, -0x4ca0111a

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v2}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v13

    new-instance v0, Lcom/anthropic/claude/chat/bottomsheet/cd;

    const-string v5, "64f29a7bc382"

    const-string v4, ""

    const/4 v3, 0x0

    const/4 v6, 0x0

    invoke-direct/range {v0 .. v6}, Lp70/m;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    invoke-static {v8, v13, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lp70/m;

    invoke-virtual {v8, v1}, Lh9/bf;->Z(Z)V

    check-cast v6, Lp69/b;

    goto :goto_1

    :cond_8
    const v0, -0x4ccb5814

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v1}, Lh9/bf;->Z(Z)V

    move-object/from16 v6, p4

    :goto_1
    iget-object v2, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$SessionEdits;->B:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$SessionEdits;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v5

    if-ne v5, v10, :cond_9

    new-instance v5, Le89/rq;

    new-instance v0, Ld98/ds6;

    const/16 v1, 0xe

    invoke-direct {v0, v12, v1}, Ld98/ds6;-><init>(Lh9/c6;B)V

    invoke-direct {v5, v0}, Le89/rq;-><init>(Ld98/ds6;)V

    invoke-virtual {v8, v5}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_9
    check-cast v5, Le89/rq;

    and-int/lit8 v0, v7, 0x70

    or-int/lit16 v0, v0, 0xc00

    and-int/lit16 v1, v11, 0x380

    or-int/2addr v0, v1

    move-object v3, p1

    move-object/from16 v4, p4

    move-object v7, v9

    move v9, v0

    const/4 v10, 0x0

    invoke-static/range {v2 .. v10}, Lcom/anthropic/claude/chat/bottomsheet/cf;->H(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$SessionEdits;Ld98/mm;Lp69/b;Le89/rq;Lp69/b;Le00/kw;Lh9/m;II)V

    goto :goto_2

    :cond_a
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_2
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v3

    if-eqz v3, :cond_b

    new-instance v13, Le00/fd;

    const/16 p6, 0x1

    invoke-direct/range {v13 .. v20}, Le00/fd;-><init>(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$SessionEdits;Ld98/mm;Lp69/b;Lp69/b;Lp69/b;IB)V

    goto :goto_0

    :cond_b
    return-void
.end method

.method public static final P(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$BackgroundTask;Ld98/mm;Lh9/bf;)Lb16/b9;
    .locals 30

    .line 1
    invoke-virtual/range {p1 .. p1}, Ld98/mm;->SG()Lp83/f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object v16

    .line 9
    :cond_0
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    move-object/from16 v8, p0

    .line 14
    .line 15
    const/4 v9, 0x0

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v9

    .line 22
    move-object v0, v9

    .line 23
    check-cast v0, Lf88/jt;

    .line 24
    .line 25
    iget-object v0, v0, Lf88/jt;->JX:Ljava/lang/String;

    .line 26
    .line 27
    iget-object v1, v8, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$BackgroundTask;->B:Ljava/lang/String;

    .line 28
    .line 29
    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_0

    .line 34
    .line 35
    :cond_1
    check-cast v9, Lf88/jt;

    .line 36
    .line 37
    new-instance v0, Ld99/c;

    .line 38
    .line 39
    const/16 v1, 0x18

    .line 40
    .line 41
    invoke-direct {v0, v1}, Ld99/c;-><init>(B)V

    .line 42
    .line 43
    .line 44
    move-object/from16 v6, p2

    .line 45
    .line 46
    const/4 v2, 0x0

    .line 47
    invoke-static {v6, v2, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    check-cast v3, Lp69/g;

    .line 52
    .line 53
    const-class v0, Le00/j8;

    .line 54
    .line 55
    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    invoke-static {v1}, Ll01/b;->L(Lp70/h;)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    move-object v4, v6

    .line 68
    const/4 v5, 0x4

    .line 69
    invoke-static/range {v0 .. v5}, Ll01/b;->Q(Lp77/c;Ljava/lang/Object;Ll01/bd;Lp69/g;Lh9/m;I)Ll55/c;

    .line 70
    .line 71
    .line 72
    move-result-object v5

    .line 73
    check-cast v5, Le00/j8;

    .line 74
    .line 75
    move-object/from16 v7, p1

    .line 76
    .line 77
    iget-object v0, v7, Ld98/mm;->XF:Lh9/b3;

    .line 78
    .line 79
    invoke-virtual {v0}, Lh9/b3;->getValue()Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    check-cast v0, Lp83/f;

    .line 84
    .line 85
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 86
    .line 87
    .line 88
    move-result-object v16

    .line 89
    :cond_2
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    .line 90
    .line 91
    .line 92
    move-result v0

    .line 93
    const/4 v3, 0x0

    .line 94
    if-eqz v0, :cond_3

    .line 95
    .line 96
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v3

    .line 100
    move-object v0, v3

    .line 101
    check-cast v0, Lf88/j9;

    .line 102
    .line 103
    iget-object v0, v0, Lf88/j9;->B:Ljava/lang/String;

    .line 104
    .line 105
    iget-object v1, v8, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$BackgroundTask;->B:Ljava/lang/String;

    .line 106
    .line 107
    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    move-result v0

    .line 111
    if-eqz v0, :cond_2

    .line 112
    .line 113
    :cond_3
    check-cast v3, Lf88/j9;

    .line 114
    .line 115
    if-eqz v3, :cond_5

    .line 116
    .line 117
    iget-object v0, v3, Lf88/j9;->F:Lf88/t;

    .line 118
    .line 119
    sget-object v1, Lf88/t;->CJ:Lf88/t;

    .line 120
    .line 121
    if-ne v0, v1, :cond_6

    .line 122
    .line 123
    iget-object v0, v5, Le00/j8;->CF:Lh9/cj;

    .line 124
    .line 125
    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    check-cast v0, Lf88/jt;

    .line 130
    .line 131
    const/4 v1, 0x0

    .line 132
    if-eqz v0, :cond_4

    .line 133
    .line 134
    iget-object v1, v0, Lf88/jt;->JZ:Lf88/jr;

    .line 135
    .line 136
    :cond_4
    sget-object v0, Lf88/jr;->CF:Lf88/jr;

    .line 137
    .line 138
    if-ne v1, v0, :cond_6

    .line 139
    .line 140
    :cond_5
    const/4 v3, 0x0

    .line 141
    :cond_6
    if-eqz v9, :cond_7

    .line 142
    .line 143
    new-instance v4, Le89/b5;

    .line 144
    .line 145
    invoke-direct {v4, v9}, Le89/b5;-><init>(Lf88/jt;)V

    .line 146
    .line 147
    .line 148
    goto :goto_0

    .line 149
    :cond_7
    const/4 v4, 0x0

    .line 150
    if-eqz v3, :cond_8

    .line 151
    .line 152
    new-instance v4, Le89/b4;

    .line 153
    .line 154
    invoke-direct {v4, v3}, Le89/b4;-><init>(Lf88/j9;)V

    .line 155
    .line 156
    .line 157
    :cond_8
    :goto_0
    if-eqz v4, :cond_9

    .line 158
    .line 159
    const v0, 0x5c769590

    .line 160
    .line 161
    .line 162
    invoke-virtual {v6, v0}, Lh9/bf;->CD(I)V

    .line 163
    .line 164
    .line 165
    invoke-virtual {v6, v5}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 166
    .line 167
    .line 168
    move-result v0

    .line 169
    invoke-virtual {v6, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 170
    .line 171
    .line 172
    move-result v1

    .line 173
    or-int/2addr v0, v1

    .line 174
    new-instance v1, Ld98/df5;

    .line 175
    .line 176
    const/16 v3, 0x19

    .line 177
    .line 178
    invoke-direct {v1, v5, v9, v3}, Ld98/df5;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 179
    .line 180
    .line 181
    invoke-static {v6, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 182
    .line 183
    .line 184
    move-result-object v0

    .line 185
    check-cast v0, Lp69/b;

    .line 186
    .line 187
    invoke-static {v0, v6}, Lh9/j;->R(Lp69/b;Lh9/m;)V

    .line 188
    .line 189
    .line 190
    :goto_1
    invoke-virtual {v6, v2}, Lh9/bf;->Z(Z)V

    .line 191
    .line 192
    .line 193
    goto :goto_2

    .line 194
    :cond_9
    const v0, 0x325cb65b

    .line 195
    .line 196
    .line 197
    invoke-virtual {v6, v0}, Lh9/bf;->CD(I)V

    .line 198
    .line 199
    .line 200
    goto :goto_1

    .line 201
    :goto_2
    if-nez v4, :cond_a

    .line 202
    .line 203
    iget-object v0, v5, Le00/j8;->CF:Lh9/cj;

    .line 204
    .line 205
    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    .line 206
    .line 207
    .line 208
    move-result-object v0

    .line 209
    check-cast v0, Lf88/jt;

    .line 210
    .line 211
    const/4 v4, 0x0

    .line 212
    if-eqz v0, :cond_a

    .line 213
    .line 214
    new-instance v4, Le89/b6;

    .line 215
    .line 216
    invoke-direct {v4, v0}, Le89/b6;-><init>(Lf88/jt;)V

    .line 217
    .line 218
    .line 219
    :cond_a
    if-nez v4, :cond_b

    .line 220
    .line 221
    const v0, 0x325e5367

    .line 222
    .line 223
    .line 224
    invoke-virtual {v6, v0}, Lh9/bf;->CD(I)V

    .line 225
    .line 226
    .line 227
    invoke-virtual {v6, v2}, Lh9/bf;->Z(Z)V

    .line 228
    .line 229
    .line 230
    return-object v2

    .line 231
    :cond_b
    const v0, 0x325e5368

    .line 232
    .line 233
    .line 234
    invoke-virtual {v6, v0}, Lh9/bf;->CD(I)V

    .line 235
    .line 236
    .line 237
    iget-object v10, v7, Ld98/mm;->B02:Le89/b8;

    .line 238
    .line 239
    const/16 v23, 0x0

    .line 240
    .line 241
    if-nez v10, :cond_c

    .line 242
    .line 243
    const v0, 0x784458d4

    .line 244
    .line 245
    .line 246
    invoke-virtual {v6, v0}, Lh9/bf;->CD(I)V

    .line 247
    .line 248
    .line 249
    invoke-virtual {v6, v2}, Lh9/bf;->Z(Z)V

    .line 250
    .line 251
    .line 252
    goto/16 :goto_c

    .line 253
    .line 254
    :cond_c
    const v0, 0x4e33c0cd    # 7.5393926E8f

    .line 255
    .line 256
    .line 257
    invoke-virtual {v6, v0}, Lh9/bf;->CD(I)V

    .line 258
    .line 259
    .line 260
    check-cast v10, Lf41/b2;

    .line 261
    .line 262
    iget-object v14, v10, Lf41/b2;->CG:Lf41/j7;

    .line 263
    .line 264
    const v0, 0x11700c00

    .line 265
    .line 266
    .line 267
    invoke-virtual {v6, v0}, Lh9/bf;->CD(I)V

    .line 268
    .line 269
    .line 270
    invoke-virtual {v6, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 271
    .line 272
    .line 273
    move-result v0

    .line 274
    invoke-virtual/range {p2 .. p2}, Lh9/bf;->BV()Ljava/lang/Object;

    .line 275
    .line 276
    .line 277
    move-result-object v9

    .line 278
    sget-object v12, Lh9/l;->B:Lh9/bs;

    .line 279
    .line 280
    if-nez v0, :cond_d

    .line 281
    .line 282
    if-ne v9, v12, :cond_10

    .line 283
    .line 284
    :cond_d
    instance-of v0, v4, Le89/b5;

    .line 285
    .line 286
    nop

    .line 287
    if-eqz v0, :cond_e

    .line 288
    .line 289
    move-object v0, v4

    .line 290
    check-cast v0, Le89/b5;

    .line 291
    .line 292
    iget-object v0, v0, Le89/b5;->B:Lf88/jt;

    .line 293
    .line 294
    invoke-static {v0}, Lf41/b4;->G(Lf88/jt;)Lj18/ch;

    .line 295
    .line 296
    .line 297
    move-result-object v9

    .line 298
    goto :goto_3

    .line 299
    :cond_e
    instance-of v0, v4, Le89/b4;

    .line 300
    .line 301
    nop

    .line 302
    if-eqz v0, :cond_f

    .line 303
    .line 304
    move-object v0, v4

    .line 305
    check-cast v0, Le89/b4;

    .line 306
    .line 307
    iget-object v0, v0, Le89/b4;->B:Lf88/j9;

    .line 308
    .line 309
    invoke-static {v0}, Lf41/b4;->F(Lf88/j9;)Lj18/ch;

    .line 310
    .line 311
    .line 312
    move-result-object v9

    .line 313
    goto :goto_3

    .line 314
    :cond_f
    move-object v0, v4

    .line 315
    check-cast v0, Le89/b6;

    .line 316
    .line 317
    iget-object v0, v0, Le89/b6;->B:Lf88/jt;

    .line 318
    .line 319
    invoke-static {v0}, Lf41/b4;->G(Lf88/jt;)Lj18/ch;

    .line 320
    .line 321
    .line 322
    move-result-object v9

    .line 323
    :goto_3
    invoke-virtual {v6, v9}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    .line 324
    .line 325
    .line 326
    :cond_10
    check-cast v9, Lj18/ch;

    .line 327
    .line 328
    invoke-virtual {v9}, Lj18/ch;->B39()Lj18/cj;

    .line 329
    .line 330
    .line 331
    move-result-object v0

    .line 332
    iget-object v13, v9, Lj18/ch;->JX:Ljava/lang/String;

    .line 333
    .line 334
    iget-object v15, v9, Lj18/ch;->K3:Lj18/cn;

    .line 335
    .line 336
    sget-object v1, Lj18/cj;->CF:Lj18/cj;

    .line 337
    .line 338
    sget-object v26, Lp84/k;->CG:Lp84/k;

    .line 339
    .line 340
    if-ne v0, v1, :cond_24

    .line 341
    .line 342
    const v0, 0x3e0a16b8

    .line 343
    .line 344
    .line 345
    invoke-virtual {v6, v0}, Lh9/bf;->CD(I)V

    .line 346
    .line 347
    .line 348
    iget-object v11, v10, Lf41/b2;->CF:Lf41/fs;

    .line 349
    .line 350
    instance-of v0, v4, Le89/b6;

    .line 351
    .line 352
    move/from16 v16, v0

    .line 353
    .line 354
    const v0, -0x611eb2f5

    .line 355
    .line 356
    .line 357
    invoke-virtual {v6, v0}, Lh9/bf;->CD(I)V

    .line 358
    .line 359
    .line 360
    invoke-virtual {v6, v11}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 361
    .line 362
    .line 363
    move-result v0

    .line 364
    invoke-virtual {v6, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 365
    .line 366
    .line 367
    move-result v1

    .line 368
    or-int/2addr v0, v1

    .line 369
    invoke-virtual/range {p2 .. p2}, Lh9/bf;->BV()Ljava/lang/Object;

    .line 370
    .line 371
    .line 372
    move-result-object v1

    .line 373
    if-nez v0, :cond_11

    .line 374
    .line 375
    if-ne v1, v12, :cond_12

    .line 376
    .line 377
    :cond_11
    new-instance v0, Lf41/bs;

    .line 378
    .line 379
    const/16 v1, 0x15

    .line 380
    .line 381
    invoke-direct {v0, v11, v9, v1}, Lf41/bs;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 382
    .line 383
    .line 384
    invoke-static {v0}, Lh9/dl;->C(Lp69/b;)Lh9/b3;

    .line 385
    .line 386
    .line 387
    move-result-object v1

    .line 388
    invoke-virtual {v6, v1}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    .line 389
    .line 390
    .line 391
    :cond_12
    check-cast v1, Lh9/dq;

    .line 392
    .line 393
    invoke-interface {v1}, Lh9/dq;->getValue()Ljava/lang/Object;

    .line 394
    .line 395
    .line 396
    move-result-object v0

    .line 397
    check-cast v0, Lp51/k;

    .line 398
    .line 399
    if-nez v0, :cond_13

    .line 400
    .line 401
    invoke-virtual {v6, v2}, Lh9/bf;->Z(Z)V

    .line 402
    .line 403
    .line 404
    goto/16 :goto_8

    .line 405
    .line 406
    :cond_13
    iget-object v1, v0, Lp51/k;->CF:Ljava/lang/Object;

    .line 407
    .line 408
    check-cast v1, Lk32/f5;

    .line 409
    .line 410
    iget-object v8, v1, Lk32/f5;->B:Ljava/lang/String;

    .line 411
    .line 412
    iget-object v0, v0, Lp51/k;->CG:Ljava/lang/Object;

    .line 413
    .line 414
    check-cast v0, Lk32/fm;

    .line 415
    .line 416
    iget-object v4, v0, Lk32/fm;->B:Ljava/lang/String;

    .line 417
    .line 418
    const-class v0, Lj11/cd;

    .line 419
    .line 420
    invoke-static {v0, v6}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    .line 421
    .line 422
    .line 423
    move-result-object v5

    .line 424
    check-cast v5, Lj11/cd;

    .line 425
    .line 426
    const-class v0, Lg12/z;

    .line 427
    .line 428
    invoke-static {v0, v6}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    .line 429
    .line 430
    .line 431
    move-result-object v6

    .line 432
    check-cast v6, Lg12/z;

    .line 433
    .line 434
    const-class v0, Lg12/j;

    .line 435
    .line 436
    move-object/from16 v2, p2

    .line 437
    .line 438
    invoke-static {v0, v2}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    .line 439
    .line 440
    .line 441
    move-result-object v7

    .line 442
    check-cast v7, Lg12/j;

    .line 443
    .line 444
    new-instance v10, Lk32/f5;

    .line 445
    .line 446
    invoke-direct {v10, v8}, Lk32/f5;-><init>(Ljava/lang/String;)V

    .line 447
    .line 448
    .line 449
    new-instance v14, Lk32/fm;

    .line 450
    .line 451
    invoke-direct {v14, v4}, Lk32/fm;-><init>(Ljava/lang/String;)V

    .line 452
    .line 453
    .line 454
    invoke-virtual {v2, v11}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 455
    .line 456
    .line 457
    move-result v0

    .line 458
    invoke-virtual {v2, v8}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 459
    .line 460
    .line 461
    move-result v1

    .line 462
    or-int/2addr v0, v1

    .line 463
    invoke-virtual {v2, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 464
    .line 465
    .line 466
    move-result v1

    .line 467
    or-int/2addr v0, v1

    .line 468
    invoke-virtual {v2, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 469
    .line 470
    .line 471
    move-result v1

    .line 472
    or-int/2addr v0, v1

    .line 473
    invoke-virtual {v2, v5}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 474
    .line 475
    .line 476
    move-result v1

    .line 477
    or-int/2addr v0, v1

    .line 478
    invoke-virtual {v2, v6}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 479
    .line 480
    .line 481
    move-result v1

    .line 482
    or-int/2addr v0, v1

    .line 483
    invoke-virtual {v2, v7}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 484
    .line 485
    .line 486
    move-result v1

    .line 487
    or-int v17, v0, v1

    .line 488
    .line 489
    new-instance v0, Ld54/xz;

    .line 490
    .line 491
    move-object v2, v11

    .line 492
    move-object v3, v9

    .line 493
    const/16 v1, 0x14

    .line 494
    .line 495
    invoke-direct/range {v0 .. v8}, Ld54/xz;-><init>(BLjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/String;)V

    .line 496
    .line 497
    .line 498
    move/from16 v1, v17

    .line 499
    .line 500
    move-object/from16 v6, p2

    .line 501
    .line 502
    invoke-static {v6, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 503
    .line 504
    .line 505
    move-result-object v3

    .line 506
    check-cast v3, Lp69/g;

    .line 507
    .line 508
    const-class v0, Lf33/cm3;

    .line 509
    .line 510
    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    .line 511
    .line 512
    .line 513
    move-result-object v1

    .line 514
    invoke-static {v1}, Ll01/b;->L(Lp70/h;)Ljava/lang/String;

    .line 515
    .line 516
    .line 517
    move-result-object v1

    .line 518
    filled-new-array {v1, v10, v13, v14}, [Ljava/lang/Object;

    .line 519
    .line 520
    .line 521
    move-result-object v1

    .line 522
    invoke-static {v1}, Lp52/v;->T([Ljava/lang/Object;)Ljava/util/List;

    .line 523
    .line 524
    .line 525
    move-result-object v1

    .line 526
    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    .line 527
    .line 528
    .line 529
    move-result-object v0

    .line 530
    move-object v4, v6

    .line 531
    const/4 v2, 0x0

    .line 532
    const/4 v5, 0x4

    .line 533
    invoke-static/range {v0 .. v5}, Ll01/b;->Q(Lp77/c;Ljava/lang/Object;Ll01/bd;Lp69/g;Lh9/m;I)Ll55/c;

    .line 534
    .line 535
    .line 536
    move-result-object v10

    .line 537
    check-cast v10, Lf33/cm3;

    .line 538
    .line 539
    iget-object v0, v10, Lf33/cm3;->K1:Lf33/cl4;

    .line 540
    .line 541
    iget-object v1, v11, Lf41/fs;->H:Lg66/bg;

    .line 542
    .line 543
    if-eqz v0, :cond_14

    .line 544
    .line 545
    invoke-virtual {v1}, Lg66/bg;->R()Z

    .line 546
    .line 547
    .line 548
    move-result v0

    .line 549
    goto :goto_4

    .line 550
    :cond_14
    sget-object v0, Lg66/bf;->CG:Lg66/bf;

    .line 551
    .line 552
    invoke-virtual {v1, v0}, Lg66/bg;->Q(Lp69/g;)Z

    .line 553
    .line 554
    .line 555
    move-result v1

    .line 556
    const/4 v0, 0x1

    .line 557
    if-eqz v1, :cond_15

    .line 558
    .line 559
    const/4 v0, 0x0

    .line 560
    :cond_15
    :goto_4
    if-eqz v0, :cond_16

    .line 561
    .line 562
    invoke-virtual {v6, v2}, Lh9/bf;->Z(Z)V

    .line 563
    .line 564
    .line 565
    goto/16 :goto_8

    .line 566
    .line 567
    :cond_16
    invoke-virtual {v15}, Lj18/cn;->B()Z

    .line 568
    .line 569
    .line 570
    move-result v0

    .line 571
    if-eqz v0, :cond_17

    .line 572
    .line 573
    sget-object v3, Lf33/cl4;->CH:Lf33/cl4;

    .line 574
    .line 575
    goto :goto_5

    .line 576
    :cond_17
    if-eqz v16, :cond_18

    .line 577
    .line 578
    sget-object v3, Lf33/cl4;->CG:Lf33/cl4;

    .line 579
    .line 580
    goto :goto_5

    .line 581
    :cond_18
    sget-object v3, Lf33/cl4;->CF:Lf33/cl4;

    .line 582
    .line 583
    :goto_5
    invoke-virtual {v6, v10}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 584
    .line 585
    .line 586
    move-result v0

    .line 587
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 588
    .line 589
    .line 590
    move-result v1

    .line 591
    invoke-virtual {v6, v1}, Lh9/bf;->J(I)Z

    .line 592
    .line 593
    .line 594
    move-result v1

    .line 595
    or-int/2addr v0, v1

    .line 596
    new-instance v1, Lf41/cd;

    .line 597
    .line 598
    invoke-direct {v1, v10, v3, v5}, Lf41/cd;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 599
    .line 600
    .line 601
    invoke-static {v6, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 602
    .line 603
    .line 604
    move-result-object v0

    .line 605
    check-cast v0, Lp69/j;

    .line 606
    .line 607
    invoke-static {v10, v3, v0, v6}, Lh9/j;->P(Ljava/lang/Object;Ljava/lang/Object;Lp69/j;Lh9/m;)V

    .line 608
    .line 609
    .line 610
    iget-object v0, v10, Lf33/cm3;->CM:Lh9/cj;

    .line 611
    .line 612
    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    .line 613
    .line 614
    .line 615
    move-result-object v28

    .line 616
    check-cast v28, Lf33/cm0;

    .line 617
    .line 618
    invoke-virtual {v6, v13}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 619
    .line 620
    .line 621
    move-result v0

    .line 622
    invoke-virtual/range {p2 .. p2}, Lh9/bf;->BV()Ljava/lang/Object;

    .line 623
    .line 624
    .line 625
    move-result-object v14

    .line 626
    if-nez v0, :cond_19

    .line 627
    .line 628
    if-ne v14, v12, :cond_1a

    .line 629
    .line 630
    :cond_19
    new-instance v14, Lf44/lk;

    .line 631
    .line 632
    invoke-direct {v14}, Lf44/lk;-><init>()V

    .line 633
    .line 634
    .line 635
    invoke-virtual {v6, v14}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    .line 636
    .line 637
    .line 638
    :cond_1a
    check-cast v14, Lf44/lk;

    .line 639
    .line 640
    move-object/from16 v0, v28

    .line 641
    .line 642
    instance-of v0, v0, Lf33/cl7;

    .line 643
    .line 644
    const/4 v1, 0x0

    .line 645
    if-eqz v0, :cond_1b

    .line 646
    .line 647
    move-object/from16 v1, v28

    .line 648
    .line 649
    check-cast v1, Lf33/cl7;

    .line 650
    .line 651
    :cond_1b
    if-eqz v1, :cond_1c

    .line 652
    .line 653
    iget-object v1, v1, Lf33/cl7;->B:Lj10/fw;

    .line 654
    .line 655
    if-eqz v1, :cond_1c

    .line 656
    .line 657
    iget-object v1, v1, Lj10/fw;->B:Lj18/ch;

    .line 658
    .line 659
    if-eqz v1, :cond_1c

    .line 660
    .line 661
    invoke-static {v1, v9}, Lf41/fv;->C(Lj18/ch;Lj18/ch;)Lj18/ch;

    .line 662
    .line 663
    .line 664
    move-result-object v1

    .line 665
    iget-object v1, v1, Lj18/ch;->K3:Lj18/cn;

    .line 666
    .line 667
    if-eqz v1, :cond_1c

    .line 668
    .line 669
    move-object v15, v1

    .line 670
    :cond_1c
    invoke-virtual {v6, v10}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 671
    .line 672
    .line 673
    move-result v1

    .line 674
    invoke-virtual/range {p2 .. p2}, Lh9/bf;->BV()Ljava/lang/Object;

    .line 675
    .line 676
    .line 677
    move-result-object v13

    .line 678
    if-nez v1, :cond_1d

    .line 679
    .line 680
    if-ne v13, v12, :cond_1e

    .line 681
    .line 682
    :cond_1d
    new-instance v13, Lf19/jk;

    .line 683
    .line 684
    new-instance v1, Lf41/ch;

    .line 685
    .line 686
    const-string v5, ""

    .line 687
    .line 688
    const-string v6, "b832d4d32b70"

    .line 689
    .line 690
    move-object v3, v10

    .line 691
    const/4 v4, 0x0

    .line 692
    const/4 v7, 0x0

    .line 693
    const/16 v8, 0x8

    .line 694
    .line 695
    invoke-direct/range {v1 .. v8}, Lf41/ch;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    .line 696
    .line 697
    .line 698
    invoke-direct {v13, v1}, Lf19/jk;-><init>(Lf41/ch;)V

    .line 699
    .line 700
    .line 701
    move-object/from16 v1, p2

    .line 702
    .line 703
    invoke-virtual {v1, v13}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    .line 704
    .line 705
    .line 706
    :cond_1e
    check-cast v13, Lf19/jk;

    .line 707
    .line 708
    move-object/from16 v6, p2

    .line 709
    .line 710
    const v1, 0x7f1403da

    .line 711
    .line 712
    .line 713
    invoke-static {v1, v6}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    .line 714
    .line 715
    .line 716
    move-result-object v24

    .line 717
    invoke-static {v15, v6}, Lf36/rh;->CN(Lj18/cn;Lh9/m;)Ljava/lang/String;

    .line 718
    .line 719
    .line 720
    move-result-object v25

    .line 721
    invoke-virtual {v15}, Lj18/cn;->B()Z

    .line 722
    .line 723
    .line 724
    move-result v1

    .line 725
    if-nez v1, :cond_1f

    .line 726
    .line 727
    iget-object v1, v10, Lf33/cm3;->CP:Lh9/cj;

    .line 728
    .line 729
    invoke-virtual {v1}, Lh9/cj;->getValue()Ljava/lang/Object;

    .line 730
    .line 731
    .line 732
    move-result-object v1

    .line 733
    check-cast v1, Ljava/lang/Boolean;

    .line 734
    .line 735
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 736
    .line 737
    .line 738
    move-result v1

    .line 739
    if-eqz v1, :cond_1f

    .line 740
    .line 741
    const/16 v25, 0x0

    .line 742
    .line 743
    :cond_1f
    invoke-virtual {v15}, Lj18/cn;->B()Z

    .line 744
    .line 745
    .line 746
    move-result v1

    .line 747
    if-eqz v1, :cond_22

    .line 748
    .line 749
    const/4 v1, 0x0

    .line 750
    if-eqz v0, :cond_20

    .line 751
    .line 752
    move-object/from16 v1, v28

    .line 753
    .line 754
    check-cast v1, Lf33/cl7;

    .line 755
    .line 756
    :cond_20
    const/4 v0, 0x0

    .line 757
    if-eqz v1, :cond_21

    .line 758
    .line 759
    iget-object v0, v1, Lf33/cl7;->C:Lf33/bl;

    .line 760
    .line 761
    :cond_21
    instance-of v0, v0, Lf33/bf;

    .line 762
    .line 763
    if-eqz v0, :cond_22

    .line 764
    .line 765
    const v0, 0xca211c5

    .line 766
    .line 767
    .line 768
    invoke-virtual {v6, v0}, Lh9/bf;->CD(I)V

    .line 769
    .line 770
    .line 771
    :goto_6
    move-object/from16 v6, p2

    .line 772
    .line 773
    const/4 v2, 0x0

    .line 774
    invoke-virtual {v6, v2}, Lh9/bf;->Z(Z)V

    .line 775
    .line 776
    .line 777
    goto :goto_7

    .line 778
    :cond_22
    const v0, 0xca2fec0

    .line 779
    .line 780
    .line 781
    invoke-virtual {v6, v0}, Lh9/bf;->CD(I)V

    .line 782
    .line 783
    .line 784
    sget-object v16, Lf19/l7;->B:Lg98/d;

    .line 785
    .line 786
    sget v0, Lf19/l7;->C:I

    .line 787
    .line 788
    invoke-static {v0, v6}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    .line 789
    .line 790
    .line 791
    move-result-object v17

    .line 792
    iget-object v0, v10, Lf33/cm3;->CN:Lh9/cj;

    .line 793
    .line 794
    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    .line 795
    .line 796
    .line 797
    move-result-object v0

    .line 798
    check-cast v0, Ljava/lang/Boolean;

    .line 799
    .line 800
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 801
    .line 802
    .line 803
    move-result v18

    .line 804
    invoke-virtual {v6, v13}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 805
    .line 806
    .line 807
    move-result v8

    .line 808
    new-instance v0, Lf41/ch;

    .line 809
    .line 810
    const-string v4, ""

    .line 811
    .line 812
    const-string v5, "fd84a014de00"

    .line 813
    .line 814
    move-object v2, v13

    .line 815
    const/4 v1, 0x0

    .line 816
    const/4 v3, 0x0

    .line 817
    const/4 v6, 0x0

    .line 818
    const/4 v7, 0x6

    .line 819
    invoke-direct/range {v0 .. v7}, Lf41/ch;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    .line 820
    .line 821
    .line 822
    move-object/from16 v1, p2

    .line 823
    .line 824
    invoke-static {v1, v8, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 825
    .line 826
    .line 827
    move-result-object v22

    .line 828
    check-cast v22, Lp70/m;

    .line 829
    .line 830
    check-cast v22, Lp69/b;

    .line 831
    .line 832
    new-instance v15, Le89/wc;

    .line 833
    .line 834
    const/16 v19, 0x0

    .line 835
    .line 836
    const/16 v20, 0x0

    .line 837
    .line 838
    const/16 v21, 0x0

    .line 839
    .line 840
    const/16 v23, 0x38

    .line 841
    .line 842
    invoke-direct/range {v15 .. v23}, Le89/wc;-><init>(Lg98/d;Ljava/lang/String;ZLjava/lang/String;Li9/d;Li9/d;Lp69/b;I)V

    .line 843
    .line 844
    .line 845
    filled-new-array {v15}, [Le89/wc;

    .line 846
    .line 847
    .line 848
    move-result-object v0

    .line 849
    invoke-static {v0}, Lp83/b;->B([Ljava/lang/Object;)Lp83/j;

    .line 850
    .line 851
    .line 852
    move-result-object v26

    .line 853
    goto :goto_6

    .line 854
    :goto_7
    invoke-virtual {v14}, Lf44/lk;->F()Li9/d;

    .line 855
    .line 856
    .line 857
    move-result-object v27

    .line 858
    iget-object v0, v11, Lf41/fs;->F:Lf16/dl6;

    .line 859
    .line 860
    invoke-virtual {v0}, Lf16/dl6;->B()Z

    .line 861
    .line 862
    .line 863
    move-result v0

    .line 864
    if-nez v0, :cond_23

    .line 865
    .line 866
    const/16 v27, 0x0

    .line 867
    .line 868
    :cond_23
    new-instance v7, Lf16/cn8;

    .line 869
    .line 870
    move-object v8, v9

    .line 871
    move-object/from16 v9, v28

    .line 872
    .line 873
    move-object v11, v13

    .line 874
    move-object v12, v14

    .line 875
    const/16 v13, 0x1a

    .line 876
    .line 877
    invoke-direct/range {v7 .. v13}, Lf16/cn8;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 878
    .line 879
    .line 880
    const v0, 0x11fabb2c

    .line 881
    .line 882
    .line 883
    invoke-static {v0, v7, v6}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    .line 884
    .line 885
    .line 886
    move-result-object v28

    .line 887
    new-instance v23, Lb16/b9;

    .line 888
    .line 889
    const/16 v29, 0x10

    .line 890
    .line 891
    invoke-direct/range {v23 .. v29}, Lb16/b9;-><init>(Ljava/lang/String;Ljava/lang/String;Lp83/j;Li9/d;Li9/d;I)V

    .line 892
    .line 893
    .line 894
    invoke-virtual {v6, v2}, Lh9/bf;->Z(Z)V

    .line 895
    .line 896
    .line 897
    :goto_8
    invoke-virtual {v6, v2}, Lh9/bf;->Z(Z)V

    .line 898
    .line 899
    .line 900
    invoke-virtual {v6, v2}, Lh9/bf;->Z(Z)V

    .line 901
    .line 902
    .line 903
    goto/16 :goto_b

    .line 904
    .line 905
    :cond_24
    const v0, 0x3e0ba4a2

    .line 906
    .line 907
    .line 908
    invoke-virtual {v6, v0}, Lh9/bf;->CD(I)V

    .line 909
    .line 910
    .line 911
    invoke-virtual {v6, v2}, Lh9/bf;->Z(Z)V

    .line 912
    .line 913
    .line 914
    invoke-virtual {v9}, Lj18/ch;->B43()Z

    .line 915
    .line 916
    .line 917
    move-result v0

    .line 918
    if-eqz v0, :cond_2a

    .line 919
    .line 920
    instance-of v0, v4, Le89/b6;

    .line 921
    .line 922
    nop

    .line 923
    if-nez v0, :cond_2a

    .line 924
    .line 925
    invoke-virtual {v14}, Lf41/j7;->NZ()Ljava/util/Set;

    .line 926
    .line 927
    .line 928
    move-result-object v0

    .line 929
    invoke-interface {v0, v13}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 930
    .line 931
    .line 932
    move-result v0

    .line 933
    if-nez v0, :cond_26

    .line 934
    .line 935
    instance-of v0, v4, Le89/b5;

    .line 936
    .line 937
    nop

    .line 938
    if-eqz v0, :cond_25

    .line 939
    .line 940
    check-cast v4, Le89/b5;

    .line 941
    .line 942
    goto :goto_9

    .line 943
    :cond_25
    const/4 v4, 0x0

    .line 944
    :goto_9
    const/4 v3, 0x0

    .line 945
    if-eqz v4, :cond_27

    .line 946
    .line 947
    iget-object v0, v4, Le89/b5;->B:Lf88/jt;

    .line 948
    .line 949
    if-eqz v0, :cond_27

    .line 950
    .line 951
    iget-boolean v0, v0, Lf88/jt;->K7:Z

    .line 952
    .line 953
    const/4 v1, 0x1

    .line 954
    if-ne v0, v1, :cond_27

    .line 955
    .line 956
    :cond_26
    const/4 v3, 0x1

    .line 957
    :cond_27
    filled-new-array {v15}, [Ljava/lang/Object;

    .line 958
    .line 959
    .line 960
    move-result-object v0

    .line 961
    new-instance v1, Lf39/b4;

    .line 962
    .line 963
    const/16 v4, 0x9

    .line 964
    .line 965
    invoke-direct {v1, v4}, Lf39/b4;-><init>(B)V

    .line 966
    .line 967
    .line 968
    invoke-static {v6, v2, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 969
    .line 970
    .line 971
    move-result-object v1

    .line 972
    check-cast v1, Lp69/b;

    .line 973
    .line 974
    const/16 v4, 0x30

    .line 975
    .line 976
    invoke-static {v0, v1, v6, v4}, Lj3/b;->H([Ljava/lang/Object;Lp69/b;Lh9/m;I)Ljava/lang/Object;

    .line 977
    .line 978
    .line 979
    move-result-object v12

    .line 980
    check-cast v12, Lh9/c6;

    .line 981
    .line 982
    const v0, 0x7f140a72

    .line 983
    .line 984
    .line 985
    invoke-static {v0, v6}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    .line 986
    .line 987
    .line 988
    move-result-object v24

    .line 989
    iget-object v0, v14, Lf41/j7;->CG:Ld98/bm7;

    .line 990
    .line 991
    check-cast v0, Ld98/nq;

    .line 992
    .line 993
    iget-object v1, v0, Ld98/nq;->B:Ld98/bn1;

    .line 994
    .line 995
    iget-object v0, v0, Ld98/nq;->C:Ljava/lang/String;

    .line 996
    .line 997
    invoke-virtual {v1, v0}, Ld98/bn1;->K(Ljava/lang/String;)Ld98/ct4;

    .line 998
    .line 999
    .line 1000
    move-result-object v0

    .line 1001
    const/4 v1, 0x0

    .line 1002
    if-eqz v0, :cond_28

    .line 1003
    .line 1004
    iget-object v0, v0, Ld98/ct4;->CF:Lf60/d2;

    .line 1005
    .line 1006
    invoke-interface {v0}, Lf60/d2;->CG()Lf60/b8;

    .line 1007
    .line 1008
    .line 1009
    move-result-object v1

    .line 1010
    :cond_28
    const/4 v15, 0x0

    .line 1011
    if-eqz v1, :cond_29

    .line 1012
    .line 1013
    iget-object v0, v10, Lf41/b2;->CH:Lf41/j5;

    .line 1014
    .line 1015
    iget-object v0, v0, Lf41/j5;->B:Lh9/b3;

    .line 1016
    .line 1017
    invoke-virtual {v0}, Lh9/b3;->getValue()Ljava/lang/Object;

    .line 1018
    .line 1019
    .line 1020
    move-result-object v0

    .line 1021
    check-cast v0, Ljava/lang/Boolean;

    .line 1022
    .line 1023
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1024
    .line 1025
    .line 1026
    move-result v0

    .line 1027
    invoke-static {v9, v0}, Lf36/rh;->D0(Lj18/ch;Z)Z

    .line 1028
    .line 1029
    .line 1030
    move-result v0

    .line 1031
    if-eqz v0, :cond_29

    .line 1032
    .line 1033
    const v0, 0x3e138d90

    .line 1034
    .line 1035
    .line 1036
    invoke-virtual {v6, v0}, Lh9/bf;->CD(I)V

    .line 1037
    .line 1038
    .line 1039
    sget-object v0, Lg98/d;->F:Lg98/c;

    .line 1040
    .line 1041
    iget-object v1, v0, Lg98/c;->K5:Lg98/d;

    .line 1042
    .line 1043
    const v0, 0x7f1403d3

    .line 1044
    .line 1045
    .line 1046
    invoke-static {v0, v6}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    .line 1047
    .line 1048
    .line 1049
    move-result-object v2

    .line 1050
    const v0, 0x7f1403d6

    .line 1051
    .line 1052
    .line 1053
    invoke-static {v0, v6}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    .line 1054
    .line 1055
    .line 1056
    move-result-object v4

    .line 1057
    invoke-virtual {v6, v12}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 1058
    .line 1059
    .line 1060
    move-result v0

    .line 1061
    new-instance v5, Lf36/xq;

    .line 1062
    .line 1063
    const/16 v7, 0x1a

    .line 1064
    .line 1065
    invoke-direct {v5, v12, v7}, Lf36/xq;-><init>(Lh9/c6;B)V

    .line 1066
    .line 1067
    .line 1068
    invoke-static {v6, v0, v5}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 1069
    .line 1070
    .line 1071
    move-result-object v7

    .line 1072
    check-cast v7, Lp69/b;

    .line 1073
    .line 1074
    new-instance v0, Le89/wc;

    .line 1075
    .line 1076
    const/4 v5, 0x0

    .line 1077
    const/4 v6, 0x0

    .line 1078
    const/16 v8, 0x30

    .line 1079
    .line 1080
    invoke-direct/range {v0 .. v8}, Le89/wc;-><init>(Lg98/d;Ljava/lang/String;ZLjava/lang/String;Li9/d;Li9/d;Lp69/b;I)V

    .line 1081
    .line 1082
    .line 1083
    filled-new-array {v0}, [Le89/wc;

    .line 1084
    .line 1085
    .line 1086
    move-result-object v0

    .line 1087
    invoke-static {v0}, Lp83/b;->B([Ljava/lang/Object;)Lp83/j;

    .line 1088
    .line 1089
    .line 1090
    move-result-object v26

    .line 1091
    move-object/from16 v0, p2

    .line 1092
    .line 1093
    invoke-virtual {v0, v15}, Lh9/bf;->Z(Z)V

    .line 1094
    .line 1095
    .line 1096
    goto :goto_a

    .line 1097
    :cond_29
    const v0, 0x3e17ae78

    .line 1098
    .line 1099
    .line 1100
    invoke-virtual {v6, v0}, Lh9/bf;->CD(I)V

    .line 1101
    .line 1102
    .line 1103
    invoke-virtual {v6, v2}, Lh9/bf;->Z(Z)V

    .line 1104
    .line 1105
    .line 1106
    :goto_a
    iget-object v11, v10, Lf41/b2;->CJ:Lg62/c;

    .line 1107
    .line 1108
    new-instance v8, Lf36/tg;

    .line 1109
    .line 1110
    move v10, v3

    .line 1111
    move-object v13, v14

    .line 1112
    const/4 v14, 0x4

    .line 1113
    invoke-direct/range {v8 .. v14}, Lf36/tg;-><init>(Ljava/lang/Object;ZLjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 1114
    .line 1115
    .line 1116
    move-object/from16 v6, p2

    .line 1117
    .line 1118
    const v0, -0x7f069481

    .line 1119
    .line 1120
    .line 1121
    invoke-static {v0, v8, v6}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    .line 1122
    .line 1123
    .line 1124
    move-result-object v28

    .line 1125
    new-instance v23, Lb16/b9;

    .line 1126
    .line 1127
    const/16 v25, 0x0

    .line 1128
    .line 1129
    const/16 v27, 0x0

    .line 1130
    .line 1131
    const/16 v29, 0xa

    .line 1132
    .line 1133
    invoke-direct/range {v23 .. v29}, Lb16/b9;-><init>(Ljava/lang/String;Ljava/lang/String;Lp83/j;Li9/d;Li9/d;I)V

    .line 1134
    .line 1135
    .line 1136
    invoke-virtual {v6, v15}, Lh9/bf;->Z(Z)V

    .line 1137
    .line 1138
    .line 1139
    goto :goto_b

    .line 1140
    :cond_2a
    invoke-virtual {v6, v2}, Lh9/bf;->Z(Z)V

    .line 1141
    .line 1142
    .line 1143
    :goto_b
    const/4 v0, 0x0

    .line 1144
    invoke-virtual {v6, v0}, Lh9/bf;->Z(Z)V

    .line 1145
    .line 1146
    .line 1147
    :goto_c
    const/4 v0, 0x0

    .line 1148
    invoke-virtual {v6, v0}, Lh9/bf;->Z(Z)V

    .line 1149
    .line 1150
    .line 1151
    return-object v23
.end method

.method public static final Q(Ld98/mm;Le89/b9;Lp69/g;Lp69/g;Lh9/bf;I)Li9/d;
    .locals 9

    sget-object v4, Lh9/bs;->CL:Lh9/bs;

    invoke-virtual {p0}, Ld98/mm;->SG()Lp83/f;

    move-result-object v2

    iget-object v0, p0, Ld98/mm;->XF:Lh9/b3;

    invoke-virtual {v0}, Lh9/b3;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lp83/f;

    invoke-virtual {p4, v2}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {p4, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {p4}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v5

    sget-object v7, Lh9/l;->B:Lh9/bs;

    if-nez v0, :cond_0

    if-ne v5, v7, :cond_1

    :cond_0
    new-instance v0, Ld98/ws;

    const/16 v1, 0x1a

    invoke-direct {v0, v2, v3, p0, v1}, Ld98/ws;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    sget-object v1, Lh9/dl;->B:Lf75/q;

    new-instance v5, Lh9/b3;

    invoke-direct {v5, v4, v0}, Lh9/b3;-><init>(Lh9/dk;Lp69/b;)V

    invoke-virtual {p4, v5}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_1
    check-cast v5, Lh9/dq;

    invoke-virtual {p4, v2}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {p4}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v6

    if-nez v0, :cond_2

    if-ne v6, v7, :cond_3

    :cond_2
    new-instance v0, Ld98/df5;

    const/16 v1, 0x18

    invoke-direct {v0, p0, v2, v1}, Ld98/df5;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    sget-object v1, Lh9/dl;->B:Lf75/q;

    new-instance v6, Lh9/b3;

    invoke-direct {v6, v4, v0}, Lh9/b3;-><init>(Lh9/dk;Lp69/b;)V

    invoke-virtual {p4, v6}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_3
    check-cast v6, Lh9/dq;

    and-int/lit16 v0, p5, 0x380

    xor-int/lit16 v0, v0, 0x180

    const/16 v1, 0x100

    if-le v0, v1, :cond_4

    invoke-virtual {p4, p2}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_5

    :cond_4
    and-int/lit16 v0, p5, 0x180

    const/4 v4, 0x0

    if-ne v0, v1, :cond_6

    :cond_5
    const/4 v4, 0x1

    :cond_6
    and-int/lit8 v0, p5, 0xe

    xor-int/lit8 v0, v0, 0x6

    const/4 v8, 0x4

    if-le v0, v8, :cond_7

    invoke-virtual {p4, p0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_8

    :cond_7
    and-int/lit8 v0, p5, 0x6

    const/4 v1, 0x0

    if-ne v0, v8, :cond_9

    :cond_8
    const/4 v1, 0x1

    :cond_9
    or-int/2addr v1, v4

    invoke-virtual {p4}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v4

    if-nez v1, :cond_a

    if-ne v4, v7, :cond_c

    :cond_a
    iget-object p0, p0, Ld98/mm;->B02:Le89/b8;

    const/4 v4, 0x0

    if-eqz p0, :cond_b

    new-instance v4, Ld98/xj;

    const/4 v0, 0x3

    invoke-direct {v4, p2, v0}, Ld98/xj;-><init>(Lp69/g;B)V

    :cond_b
    invoke-virtual {p4, v4}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_c
    check-cast v4, Lp69/g;

    new-instance v0, Ld55/g0;

    move-object v1, p1

    move-object v7, p3

    invoke-direct/range {v0 .. v7}, Ld55/g0;-><init>(Le89/b9;Lp83/f;Lp83/f;Lp69/g;Lh9/dq;Lh9/dq;Lp69/g;)V

    const v1, -0x11ed406f

    invoke-static {v1, v0, p4}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v0

    return-object v0
.end method

.method public static final R(Ld98/mm;)Z
    .locals 1

    iget-object v0, p0, Ld98/mm;->B01:Le89/b9;

    if-eqz v0, :cond_1

    invoke-virtual {p0}, Ld98/mm;->SG()Lp83/f;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object p0, p0, Ld98/mm;->XF:Lh9/b3;

    invoke-virtual {p0}, Lh9/b3;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp83/f;

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_1

    :cond_0
    const/4 v0, 0x1

    return v0

    :cond_1
    const/4 v0, 0x0

    return v0
.end method

.method public static final S(Ld98/mm;Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$SessionEdits;Ll08/j;Ld98/bb2;)V
    .locals 2

    invoke-static {p0, p1, p3}, Lcom/anthropic/claude/chat/bottomsheet/cf;->T(Ld98/mm;Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$SessionEdits;Ld98/bb2;)Z

    move-result p0

    if-nez p0, :cond_0

    new-instance v0, Ld99/c;

    const/16 v1, 0x13

    invoke-direct {v0, v1}, Ld99/c;-><init>(B)V

    invoke-static {p2, p1, v0}, Lcom/anthropic/claude/chat/bottomsheet/bp;->J(Ll08/j;Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination;Lp69/g;)Z

    :cond_0
    return-void
.end method

.method public static final T(Ld98/mm;Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$SessionEdits;Ld98/bb2;)Z
    .locals 6

    invoke-virtual {p2}, Ld98/bb2;->L()Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination;

    move-result-object v0

    instance-of v0, v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$SessionEdits;

    const/4 v5, 0x1

    if-eqz v0, :cond_1

    iget-object p0, p0, Ld98/mm;->B00:Le89/rs;

    if-eqz p0, :cond_1

    iget-object v3, p1, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$SessionEdits;->B:Lk26/bj;

    iget-object v0, p1, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$SessionEdits;->C:Ljava/lang/String;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    new-instance v1, Le89/rr;

    iget-object v2, p1, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$SessionEdits;->D:Ljava/lang/Integer;

    iget-object v4, p1, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$SessionEdits;->F:Ljava/lang/String;

    invoke-direct {v1, v2, v0, v4}, Le89/rr;-><init>(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V

    :cond_0
    invoke-interface {p0, v3, v1}, Le89/rs;->C2(Lk26/bj;Le89/rr;)Z

    move-result v0

    if-ne v0, v5, :cond_1

    return v5

    :cond_1
    iget-object v3, p2, Ld98/bb2;->C:Ll08/j;

    invoke-virtual {p2}, Ld98/bb2;->L()Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination;

    move-result-object v0

    instance-of v0, v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$SessionEdits;

    const/4 v4, 0x0

    if-nez v0, :cond_3

    invoke-virtual {p2}, Ld98/bb2;->S()Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p2, Ld98/bb2;->B4:Lp69/b;

    invoke-interface {v0}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_3

    :cond_2
    return v4

    :cond_3
    invoke-virtual {p2}, Ld98/bb2;->T()V

    invoke-static {v3}, Lcom/anthropic/claude/chat/bottomsheet/b8;->B(Ll08/j;)V

    new-instance v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$SessionEdits;

    invoke-direct {v0, p1}, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$SessionEdits;-><init>(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$SessionEdits;)V

    const/4 v1, 0x2

    new-array v1, v1, [Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination;

    sget-object v2, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$Closed;->INSTANCE:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$Closed;

    aput-object v2, v1, v4

    aput-object v0, v1, v5

    new-instance v0, Ld98/b75;

    const/16 v2, 0xc

    invoke-direct {v0, v1, v2}, Ld98/b75;-><init>([Ljava/lang/Object;B)V

    new-instance v1, Ld98/b76;

    const/16 v2, 0x8

    invoke-direct {v1, v2}, Ld98/b76;-><init>(B)V

    invoke-virtual {v3, v1, v0}, Ll08/j;->H(Lp69/j;Lp69/g;)V

    return v5
.end method

.method public static final V(Ld98/mm;Le00/kv;Lp69/g;Le00/ff;Lp69/g;)Le89/rm;
    .locals 11

    .line 1
    new-instance v5, Ld98/ws;

    .line 2
    .line 3
    const/16 v9, 0x1b

    .line 4
    .line 5
    invoke-direct {v5, p0, p1, p2, v9}, Ld98/ws;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 6
    .line 7
    .line 8
    new-instance v6, Le00/fh;

    .line 9
    .line 10
    invoke-direct {v6, p0, p4}, Le00/fh;-><init>(Ld98/mm;Lp69/g;)V

    .line 11
    .line 12
    .line 13
    new-instance v8, Ld98/st;

    .line 14
    .line 15
    const/16 p4, 0x11

    .line 16
    .line 17
    invoke-direct {v8, p2, p4}, Ld98/st;-><init>(Lp69/g;B)V

    .line 18
    .line 19
    .line 20
    new-instance v0, Ld98/df5;

    .line 21
    .line 22
    const/16 v1, 0x1a

    .line 23
    .line 24
    invoke-direct {v0, p0, p1, v1}, Ld98/df5;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 25
    .line 26
    .line 27
    invoke-static {v0}, Lh9/dl;->C(Lp69/b;)Lh9/b3;

    .line 28
    .line 29
    .line 30
    move-result-object v7

    .line 31
    new-instance v1, Ld98/ch7;

    .line 32
    .line 33
    const/4 v0, 0x1

    .line 34
    invoke-direct {v1, p0, v0}, Ld98/ch7;-><init>(Ld98/mm;B)V

    .line 35
    .line 36
    .line 37
    new-instance v2, Ld98/qg;

    .line 38
    .line 39
    const/16 v0, 0x12

    .line 40
    .line 41
    invoke-direct {v2, p0, v0}, Ld98/qg;-><init>(Ld98/mm;B)V

    .line 42
    .line 43
    .line 44
    new-instance v3, Ld98/qg;

    .line 45
    .line 46
    const/16 v0, 0x13

    .line 47
    .line 48
    invoke-direct {v3, p0, v0}, Ld98/qg;-><init>(Ld98/mm;B)V

    .line 49
    .line 50
    .line 51
    new-instance v4, Ld98/df5;

    .line 52
    .line 53
    invoke-direct {v4, p0, v5, v9}, Ld98/df5;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 54
    .line 55
    .line 56
    new-instance v5, Ld98/df5;

    .line 57
    .line 58
    const/16 v0, 0x1c

    .line 59
    .line 60
    invoke-direct {v5, v6, p0, v0}, Ld98/df5;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 61
    .line 62
    .line 63
    new-instance v6, Le00/fj;

    .line 64
    .line 65
    const/4 p2, 0x0

    .line 66
    invoke-direct {v6, v7, p2}, Le00/fj;-><init>(Lh9/b3;B)V

    .line 67
    .line 68
    .line 69
    new-instance v7, Ld98/df5;

    .line 70
    .line 71
    const/16 v0, 0x1d

    .line 72
    .line 73
    invoke-direct {v7, v8, p0, v0}, Ld98/df5;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 74
    .line 75
    .line 76
    new-instance v8, Ld98/qg;

    .line 77
    .line 78
    const/16 v0, 0xf

    .line 79
    .line 80
    invoke-direct {v8, p0, v0}, Ld98/qg;-><init>(Ld98/mm;B)V

    .line 81
    .line 82
    .line 83
    new-instance v9, Ld98/qg;

    .line 84
    .line 85
    const/16 v0, 0x10

    .line 86
    .line 87
    invoke-direct {v9, p0, v0}, Ld98/qg;-><init>(Ld98/mm;B)V

    .line 88
    .line 89
    .line 90
    new-instance v10, Ld98/qg;

    .line 91
    .line 92
    invoke-direct {v10, p0, p4}, Ld98/qg;-><init>(Ld98/mm;B)V

    .line 93
    .line 94
    .line 95
    iget-object v0, p1, Le00/kv;->C:Lp69/g;

    .line 96
    .line 97
    const/4 p0, 0x0

    .line 98
    if-eqz v0, :cond_0

    .line 99
    .line 100
    new-instance p0, Le00/fg;

    .line 101
    .line 102
    invoke-direct {p0, v0, p1, p2}, Le00/fg;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 103
    .line 104
    .line 105
    :cond_0
    new-instance v0, Le89/rm;

    .line 106
    .line 107
    move-object p1, p3

    .line 108
    invoke-direct/range {v0 .. v12}, Le89/rm;-><init>(Ld98/ch7;Ld98/qg;Ld98/qg;Ld98/df5;Ld98/df5;Le00/fj;Ld98/df5;Ld98/qg;Ld98/qg;Ld98/qg;Le00/fg;Lp69/g;)V

    .line 109
    .line 110
    .line 111
    return-object v0
.end method
