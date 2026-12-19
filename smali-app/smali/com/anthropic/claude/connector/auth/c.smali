.class public final Lcom/anthropic/claude/connector/auth/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lf52/bp;


# instance fields
.field public final B:Lc68/b1;

.field public final B0:Lp93/cf;

.field public final B1:Lp92/k;

.field public final B2:Lp93/d1;

.field public final B3:Lp93/cf;

.field public final B4:Lp93/d1;

.field public B5:Lb06/f;

.field public B6:Lf52/c0;

.field public B7:Z

.field public B8:Lp51/k;

.field public B9:Z

.field public BB:Lp90/cx;

.field public BC:Lp90/cx;

.field public BD:Lf52/c0;

.field public BF:Ljava/lang/String;

.field public BG:Lp51/k;

.field public final C:Lc72/bb;

.field public final D:Ld08/bb;

.field public final F:Lk08/bk;

.field public final G:Lg66/bg;

.field public final H:Lg12/z;

.field public final J:Lf52/h;

.field public final K:Lf52/b7;

.field public final L:Lf52/bb;

.field public final M:Lf49/j;

.field public final N:Lg62/c;

.field public final P:Lg73/b;

.field public final Q:Lg12/j;

.field public final R:Lf52/bn;

.field public final S:Ld08/bq;

.field public final T:Lf49/p;

.field public final V:Lf52/c2;

.field public final W:Lq00/d;

.field public final X:Lp93/d1;

.field public final Z:Lp93/d1;


# direct methods
.method public constructor <init>(Lc68/b1;Lc72/bb;Ld08/bb;Lk08/bk;Lg66/bg;Lg12/z;Lf52/h;Lf52/b7;Lf52/bb;Lf49/j;Lg62/c;Lg73/b;Lg12/j;Lf52/bn;Ld08/bq;Lf49/p;Lf52/c2;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/connector/auth/c;->B:Lc68/b1;

    iput-object p2, p0, Lcom/anthropic/claude/connector/auth/c;->C:Lc72/bb;

    iput-object p3, p0, Lcom/anthropic/claude/connector/auth/c;->D:Ld08/bb;

    iput-object p4, p0, Lcom/anthropic/claude/connector/auth/c;->F:Lk08/bk;

    iput-object p5, p0, Lcom/anthropic/claude/connector/auth/c;->G:Lg66/bg;

    iput-object p6, p0, Lcom/anthropic/claude/connector/auth/c;->H:Lg12/z;

    iput-object p7, p0, Lcom/anthropic/claude/connector/auth/c;->J:Lf52/h;

    iput-object p8, p0, Lcom/anthropic/claude/connector/auth/c;->K:Lf52/b7;

    iput-object p9, p0, Lcom/anthropic/claude/connector/auth/c;->L:Lf52/bb;

    iput-object p10, p0, Lcom/anthropic/claude/connector/auth/c;->M:Lf49/j;

    iput-object p11, p0, Lcom/anthropic/claude/connector/auth/c;->N:Lg62/c;

    iput-object p12, p0, Lcom/anthropic/claude/connector/auth/c;->P:Lg73/b;

    iput-object p13, p0, Lcom/anthropic/claude/connector/auth/c;->Q:Lg12/j;

    iput-object p14, p0, Lcom/anthropic/claude/connector/auth/c;->R:Lf52/bn;

    iput-object p15, p0, Lcom/anthropic/claude/connector/auth/c;->S:Ld08/bq;

    move-object/from16 p1, p16

    iput-object p1, p0, Lcom/anthropic/claude/connector/auth/c;->T:Lf49/p;

    move-object/from16 p1, p17

    iput-object p1, p0, Lcom/anthropic/claude/connector/auth/c;->V:Lf52/c2;

    new-instance p1, Lq00/d;

    invoke-direct {p1}, Lq00/d;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/connector/auth/c;->W:Lq00/d;

    sget-object p1, Lp52/bb;->CF:Lp52/bb;

    invoke-static {p1}, Lp93/v;->D(Ljava/lang/Object;)Lp93/d1;

    move-result-object p1

    iput-object p1, p0, Lcom/anthropic/claude/connector/auth/c;->X:Lp93/d1;

    const/4 p2, 0x0

    invoke-static {p2}, Lp93/v;->D(Ljava/lang/Object;)Lp93/d1;

    move-result-object p1

    iput-object p1, p0, Lcom/anthropic/claude/connector/auth/c;->Z:Lp93/d1;

    invoke-static {p1}, Lp93/v;->G(Lp93/cc;)Lp93/cf;

    move-result-object p1

    iput-object p1, p0, Lcom/anthropic/claude/connector/auth/c;->B0:Lp93/cf;

    const/4 p1, 0x1

    invoke-static {p1}, Lf89/p;->L(I)Lp92/k;

    move-result-object p1

    iput-object p1, p0, Lcom/anthropic/claude/connector/auth/c;->B1:Lp92/k;

    invoke-static {p2}, Lp93/v;->D(Ljava/lang/Object;)Lp93/d1;

    move-result-object p1

    iput-object p1, p0, Lcom/anthropic/claude/connector/auth/c;->B2:Lp93/d1;

    invoke-static {p1}, Lp93/v;->G(Lp93/cc;)Lp93/cf;

    move-result-object p1

    iput-object p1, p0, Lcom/anthropic/claude/connector/auth/c;->B3:Lp93/cf;

    invoke-static {p2}, Lp93/v;->D(Ljava/lang/Object;)Lp93/d1;

    move-result-object p1

    iput-object p1, p0, Lcom/anthropic/claude/connector/auth/c;->B4:Lp93/d1;

    return-void
.end method

.method public static BB(Lcom/anthropic/claude/connector/auth/c;Lk09/c2;Landroid/content/Context;Lf52/b8;Ljava/lang/String;ZLp69/g;Lg74/b1;Lf52/c5;Lp58/f;I)Ljava/lang/Object;
    .locals 1

    and-int/lit8 v0, p10, 0x8

    if-eqz v0, :cond_0

    const/4 p4, 0x0

    :cond_0
    and-int/lit8 v0, p10, 0x10

    if-eqz v0, :cond_1

    const/4 p5, 0x0

    :cond_1
    and-int/lit8 v0, p10, 0x20

    if-eqz v0, :cond_2

    const/4 p6, 0x0

    :cond_2
    and-int/lit16 v0, p10, 0x80

    if-eqz v0, :cond_3

    const/4 p8, 0x0

    :cond_3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, Lf52/b1;

    invoke-direct {v0, p0, p9}, Lf52/b1;-><init>(Lcom/anthropic/claude/connector/auth/c;Lp58/f;)V

    move-object p9, v0

    invoke-virtual/range {p0 .. p9}, Lcom/anthropic/claude/connector/auth/c;->B9(Lk09/c2;Landroid/content/Context;Lf52/b8;Ljava/lang/String;ZLp69/g;Lg74/b1;Lf52/c5;Lf52/b1;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public static BD(Lcom/anthropic/claude/connector/auth/c;Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lf52/b8;Ljava/lang/String;Ljava/lang/String;ZZZZLp69/g;Lg74/b1;Lp69/b;Lp58/f;I)Ljava/lang/Object;
    .locals 2

    and-int/lit8 v0, p16, 0x4

    if-eqz v0, :cond_0

    const/4 p3, 0x0

    :cond_0
    and-int/lit8 v0, p16, 0x8

    if-eqz v0, :cond_1

    const/4 p4, 0x0

    :cond_1
    and-int/lit8 v0, p16, 0x20

    if-eqz v0, :cond_2

    const/4 p6, 0x0

    :cond_2
    and-int/lit8 v0, p16, 0x40

    if-eqz v0, :cond_3

    const/4 p7, 0x0

    :cond_3
    move/from16 v1, p16

    and-int/lit16 v0, v1, 0x80

    if-eqz v0, :cond_4

    const/4 p8, 0x0

    :cond_4
    and-int/lit16 v0, v1, 0x200

    if-eqz v0, :cond_5

    const/4 p10, 0x1

    :cond_5
    and-int/lit16 v0, v1, 0x400

    if-eqz v0, :cond_6

    const/4 p11, 0x0

    :cond_6
    and-int/lit16 v0, v1, 0x800

    if-eqz v0, :cond_7

    const/4 p12, 0x0

    :cond_7
    and-int/lit16 v0, v1, 0x1000

    if-eqz v0, :cond_8

    const/4 p13, 0x0

    :cond_8
    and-int/lit16 v0, v1, 0x2000

    if-eqz v0, :cond_9

    new-instance p14, Lb7/m;

    move-object/from16 v0, p14

    const/16 v1, 0x1b

    invoke-direct {v0, v1}, Lb7/m;-><init>(B)V

    :cond_9
    new-instance v0, Lf52/b2;

    move-object/from16 v1, p15

    invoke-direct {v0, p0, v1}, Lf52/b2;-><init>(Lcom/anthropic/claude/connector/auth/c;Lp58/f;)V

    move-object/from16 p15, v0

    invoke-virtual/range {p0 .. p15}, Lcom/anthropic/claude/connector/auth/c;->BC(Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lf52/b8;Ljava/lang/String;Ljava/lang/String;ZZZZLp69/g;Lg74/b1;Lp69/b;Lf52/b2;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public static synthetic BL(Lcom/anthropic/claude/connector/auth/c;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lc72/c2;I)V
    .locals 1

    and-int/lit8 v0, p6, 0x4

    if-eqz v0, :cond_0

    const/4 p3, 0x0

    :cond_0
    and-int/lit8 v0, p6, 0x8

    if-eqz v0, :cond_1

    const/4 p4, 0x0

    :cond_1
    and-int/lit8 v0, p6, 0x10

    if-eqz v0, :cond_2

    const/4 p5, 0x0

    :cond_2
    invoke-virtual/range {p0 .. p5}, Lcom/anthropic/claude/connector/auth/c;->BK(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lc72/c2;)V

    return-void
.end method

.method public static C(Lcom/anthropic/claude/connector/auth/c;Ljava/lang/String;Landroid/content/Context;Lz9/x;Lf52/b8;Ljava/lang/String;Ljava/lang/String;ZLe32/gf;Le36/b9;Lp58/f;I)Ljava/lang/Object;
    .locals 1

    and-int/lit8 v0, p11, 0x10

    if-eqz v0, :cond_0

    const/4 p5, 0x0

    :cond_0
    and-int/lit8 v0, p11, 0x20

    if-eqz v0, :cond_1

    const/4 p6, 0x0

    :cond_1
    and-int/lit16 v0, p11, 0x100

    if-eqz v0, :cond_2

    new-instance p8, Lc72/c3;

    const/16 v0, 0x10

    invoke-direct {p8, v0}, Lc72/c3;-><init>(B)V

    :cond_2
    and-int/lit16 v0, p11, 0x200

    if-eqz v0, :cond_3

    new-instance p9, Lb7/m;

    const/16 v0, 0x1b

    invoke-direct {p9, v0}, Lb7/m;-><init>(B)V

    :cond_3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance p11, Lf52/t;

    invoke-direct {p11, p0, p10}, Lf52/t;-><init>(Lcom/anthropic/claude/connector/auth/c;Lp58/f;)V

    move-object p10, p9

    move-object p9, p8

    const/4 p8, 0x1

    invoke-virtual/range {p0 .. p11}, Lcom/anthropic/claude/connector/auth/c;->B(Ljava/lang/String;Landroid/content/Context;Lz9/x;Lf52/b8;Ljava/lang/String;Ljava/lang/String;ZZLp69/b;Lp69/b;Lf52/t;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public static L(Lcom/anthropic/claude/connector/auth/c;Ld08/x;Landroid/content/Context;Lf52/b8;Ld55/jz;Lp69/g;Lg74/b1;Lp58/f;I)Ljava/lang/Object;
    .locals 2

    and-int/lit8 v0, p8, 0x4

    if-eqz v0, :cond_0

    sget-object p3, Lf52/b8;->CG:Lf52/b8;

    :cond_0
    and-int/lit8 v0, p8, 0x8

    if-eqz v0, :cond_1

    const/4 p4, 0x0

    :cond_1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, Lf52/w;

    const/4 v1, 0x0

    invoke-direct {v0, p0, p7, v1}, Lf52/w;-><init>(Lcom/anthropic/claude/connector/auth/c;Lp58/f;B)V

    move-object p7, v0

    invoke-virtual/range {p0 .. p7}, Lcom/anthropic/claude/connector/auth/c;->K(Ld08/x;Landroid/content/Context;Lf52/b8;Lp69/g;Lp69/g;Lg74/b1;Lf52/w;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public static T(Ljava/lang/String;Ljava/lang/String;Ld27/b;Lf33/cb2;)Ljava/lang/Object;
    .locals 4

    iget-object v3, p3, Lf33/cb2;->CH:Ljava/lang/Object;

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p3, Lf33/cb2;->CJ:Z

    if-eqz v0, :cond_0

    iget-object p2, p3, Lf33/cb2;->CL:Ljava/lang/Object;

    check-cast p2, Ld27/b;

    iget-object p1, p3, Lf33/cb2;->CK:Ljava/lang/Object;

    check-cast p1, Ljava/lang/String;

    iget-object p0, p3, Lf33/cb2;->CG:Ljava/lang/Object;

    check-cast p0, Ljava/lang/String;

    goto :goto_0

    :cond_0
    iget-object v0, p2, Ld27/b;->CG:Lcom/anthropic/claude/api/errors/b;

    invoke-virtual {v0}, Lcom/anthropic/claude/api/errors/b;->D()Ljava/lang/String;

    move-result-object v0

    const-string v1, "mcp_additional_install_same_account"

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    new-instance v0, Lf52/c;

    invoke-direct {v0, p0, p2}, Lf52/c;-><init>(Ljava/lang/String;Ld27/b;)V

    return-object v0

    :cond_1
    iget-object v0, p2, Ld27/b;->CG:Lcom/anthropic/claude/api/errors/b;

    iput-object p0, p3, Lf33/cb2;->CG:Ljava/lang/Object;

    iput-object p1, p3, Lf33/cb2;->CK:Ljava/lang/Object;

    iput-object p2, p3, Lf33/cb2;->CL:Ljava/lang/Object;

    const/4 v1, 0x1

    iput-boolean v1, p3, Lf33/cb2;->CJ:Z

    invoke-static {v0}, Lf04/f2;->B5(Lcom/anthropic/claude/api/errors/b;)Ljava/lang/String;

    move-result-object v3

    sget-object v0, Lp59/b;->CF:Lp59/b;

    if-ne v3, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    check-cast v3, Ljava/lang/String;

    if-eqz v3, :cond_3

    new-instance v0, Lf52/b;

    const/16 v1, 0x10

    invoke-direct {v0, v1, p0, v3, p1}, Lf52/b;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-object v0

    :cond_3
    iget-object v0, p2, Ld27/b;->CG:Lcom/anthropic/claude/api/errors/b;

    invoke-virtual {v0}, Lcom/anthropic/claude/api/errors/b;->B()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_4

    new-instance v1, Lf52/b;

    const/16 v2, 0x14

    invoke-direct {v1, v2, p0, v0, p1}, Lf52/b;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-object v1

    :cond_4
    const/4 v0, 0x0

    return-object v0
.end method

.method public static V(Lcom/anthropic/claude/connector/auth/McpAuthException;)I
    .locals 2

    invoke-static {p0}, Lf52/f;->W(Lcom/anthropic/claude/connector/auth/McpAuthException;)I

    move-result p0

    const/4 v0, 0x0

    const/4 v1, -0x1

    if-eq p0, v1, :cond_4

    if-eqz p0, :cond_3

    const/4 v1, 0x1

    if-eq p0, v1, :cond_3

    const/4 v0, 0x2

    if-eq p0, v0, :cond_2

    const/4 v0, 0x4

    const/4 v1, 0x3

    if-eq p0, v1, :cond_1

    if-eq p0, v0, :cond_0

    const/4 v0, 0x6

    return v0

    :cond_0
    const/4 v0, 0x5

    return v0

    :cond_1
    return v0

    :cond_2
    return v0

    :cond_3
    return v0

    :cond_4
    invoke-static {}, Lo80/k;->X()V

    return v0
.end method

.method public static W(Lcom/anthropic/claude/connector/auth/McpAuthException;)Ljava/lang/String;
    .locals 1

    invoke-static {p0}, Lf52/f;->F(Lcom/anthropic/claude/connector/auth/McpAuthException;)I

    move-result p0

    const/4 v0, -0x1

    if-eq p0, v0, :cond_2

    if-eqz p0, :cond_1

    const/4 v0, 0x1

    if-eq p0, v0, :cond_0

    const/4 v0, 0x2

    if-eq p0, v0, :cond_0

    const-string v0, "end_error"

    return-object v0

    :cond_0
    const-string v0, "start_error"

    return-object v0

    :cond_1
    const-string v0, "cancelled"

    return-object v0

    :cond_2
    invoke-static {}, Lo80/k;->X()V

    const/4 v0, 0x0

    return-object v0
.end method


# virtual methods
.method public final B(Ljava/lang/String;Landroid/content/Context;Lz9/x;Lf52/b8;Ljava/lang/String;Ljava/lang/String;ZZLp69/b;Lp69/b;Lf52/t;)Ljava/lang/Object;
    .locals 4

    move-object v3, p11

    iget-object p11, p11, Lf52/t;->K0:Ljava/lang/Object;

    iget-byte v0, v3, Lf52/t;->K2:B

    sget-object v1, Lp59/b;->CF:Lp59/b;

    if-eqz v0, :cond_1

    iget-boolean p8, v3, Lf52/t;->JZ:Z

    const/4 v2, 0x1

    if-eq v0, v2, :cond_0

    iget-object v2, v3, Lf52/t;->CP:Lq00/b;

    :try_start_0
    invoke-static {p11}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception v0

    goto :goto_2

    :cond_0
    iget-boolean p7, v3, Lf52/t;->JX:Z

    iget-object v2, v3, Lf52/t;->CP:Lq00/b;

    iget-object p10, v3, Lf52/t;->CN:Lp69/b;

    iget-object p9, v3, Lf52/t;->CM:Lp69/b;

    iget-object p6, v3, Lf52/t;->CL:Ljava/lang/String;

    iget-object p5, v3, Lf52/t;->CK:Ljava/lang/String;

    iget-object p4, v3, Lf52/t;->CJ:Lf52/b8;

    iget-object p3, v3, Lf52/t;->CH:Lz9/x;

    iget-object p2, v3, Lf52/t;->CG:Landroid/content/Context;

    iget-object p1, v3, Lf52/t;->CF:Ljava/lang/String;

    invoke-static {p11}, Lp51/j;->F(Ljava/lang/Object;)V

    goto :goto_0

    :cond_1
    invoke-static {p11}, Lp51/j;->F(Ljava/lang/Object;)V

    iput-object p1, v3, Lf52/t;->CF:Ljava/lang/String;

    iput-object p2, v3, Lf52/t;->CG:Landroid/content/Context;

    iput-object p3, v3, Lf52/t;->CH:Lz9/x;

    iput-object p4, v3, Lf52/t;->CJ:Lf52/b8;

    iput-object p5, v3, Lf52/t;->CK:Ljava/lang/String;

    iput-object p6, v3, Lf52/t;->CL:Ljava/lang/String;

    iput-object p9, v3, Lf52/t;->CM:Lp69/b;

    iput-object p10, v3, Lf52/t;->CN:Lp69/b;

    iget-object v2, p0, Lcom/anthropic/claude/connector/auth/c;->W:Lq00/d;

    iput-object v2, v3, Lf52/t;->CP:Lq00/b;

    iput-boolean p7, v3, Lf52/t;->JX:Z

    iput-boolean p8, v3, Lf52/t;->JZ:Z

    const/4 v0, 0x1

    iput-byte v0, v3, Lf52/t;->K2:B

    const/4 v0, 0x0

    invoke-virtual {v2, v0, v3}, Lq00/d;->B(Ljava/lang/Object;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    if-eq v0, v1, :cond_2

    :goto_0
    :try_start_1
    new-instance v0, Lcom/anthropic/claude/connector/auth/b;

    move-object p11, p9

    move-object p9, p10

    move-object p10, p3

    move-object p3, p2

    move-object p2, p1

    move-object p1, p0

    move-object p0, v0

    invoke-direct/range {p0 .. p11}, Lcom/anthropic/claude/connector/auth/b;-><init>(Lcom/anthropic/claude/connector/auth/c;Ljava/lang/String;Landroid/content/Context;Lf52/b8;Ljava/lang/String;Ljava/lang/String;ZZLp69/b;Lz9/x;Lp69/b;)V

    const/4 p0, 0x0

    iput-object p0, v3, Lf52/t;->CF:Ljava/lang/String;

    iput-object p0, v3, Lf52/t;->CG:Landroid/content/Context;

    iput-object p0, v3, Lf52/t;->CH:Lz9/x;

    iput-object p0, v3, Lf52/t;->CJ:Lf52/b8;

    iput-object p0, v3, Lf52/t;->CK:Ljava/lang/String;

    iput-object p0, v3, Lf52/t;->CL:Ljava/lang/String;

    iput-object p0, v3, Lf52/t;->CM:Lp69/b;

    iput-object p0, v3, Lf52/t;->CN:Lp69/b;

    iput-object v2, v3, Lf52/t;->CP:Lq00/b;

    iput-boolean p7, v3, Lf52/t;->JX:Z

    iput-boolean p8, v3, Lf52/t;->JZ:Z

    const/4 p0, 0x2

    iput-byte p0, v3, Lf52/t;->K2:B

    invoke-static {v0, v3}, Lp90/b9;->T(Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-ne v3, v1, :cond_3

    :cond_2
    return-object v1

    :cond_3
    :goto_1
    :try_start_2
    sget-object v0, Lp51/b2;->B:Lp51/b2;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    const/4 v1, 0x0

    invoke-interface {v2, v1}, Lq00/b;->S(Ljava/lang/Object;)V

    return-object v0

    :goto_2
    const/4 v1, 0x0

    invoke-interface {v2, v1}, Lq00/b;->S(Ljava/lang/Object;)V

    throw v0
.end method

.method public final B0()Z
    .locals 2

    iget-object p0, p0, Lcom/anthropic/claude/connector/auth/c;->M:Lf49/j;

    iget-object v0, p0, Lf49/j;->B:Lg21/k;

    sget-object v1, Lf49/g;->C:Lf49/g;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lf49/g;->S()Lg21/n;

    move-result-object v1

    invoke-static {v0, v1}, Lg21/p;->N(Lg21/r;Lg21/n;)Z

    move-result v0

    xor-int/lit8 v0, v0, 0x1

    return v0
.end method

.method public final B1(Lf52/p;Ljava/lang/String;ZLp69/g;)V
    .locals 7

    instance-of p1, p1, Lf52/l;

    if-eqz p1, :cond_0

    sget-object v5, Lf52/b3;->G:Lc72/bt;

    const-string v2, "cancelled"

    move-object v0, p0

    move-object v1, p2

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/16 v6, 0xc

    invoke-static/range {v0 .. v6}, Lcom/anthropic/claude/connector/auth/c;->BL(Lcom/anthropic/claude/connector/auth/c;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lc72/c2;I)V

    :cond_0
    invoke-virtual {p0}, Lcom/anthropic/claude/connector/auth/c;->F()V

    if-eqz p1, :cond_1

    if-eqz p4, :cond_1

    new-instance v0, Lf52/bk;

    invoke-direct {v0, p3}, Lf52/bk;-><init>(Z)V

    invoke-interface {p4, v0}, Lp69/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1
    return-void
.end method

.method public final B2(Ljava/lang/String;Lp69/g;Lf34/m9;)Ljava/lang/Object;
    .locals 6

    iget-object v3, p3, Lf34/m9;->CH:Ljava/lang/Object;

    iget-byte v0, p3, Lf34/m9;->CJ:B

    sget-object v5, Lf52/bf;->CH:Lf52/bf;

    sget-object v4, Lp59/b;->CF:Lp59/b;

    const/4 v1, 0x1

    if-eqz v0, :cond_1

    iget-object p2, p3, Lf34/m9;->CG:Ljava/lang/Object;

    check-cast p2, Lp69/g;

    if-eq v0, v1, :cond_0

    :try_start_0
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    goto :goto_1

    :catchall_0
    move-exception v0

    goto :goto_2

    :cond_0
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :cond_1
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    :try_start_1
    iput-object p2, p3, Lf34/m9;->CG:Ljava/lang/Object;

    iput-byte v1, p3, Lf34/m9;->CJ:B

    new-instance v0, Ld71/l;

    const/16 v2, 0x8

    invoke-direct {v0, p0, p3, v2}, Ld71/l;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {p0, p1, v1, v0}, Lcom/anthropic/claude/connector/auth/c;->BJ(Ljava/lang/String;ZLd71/l;)Ljava/lang/Object;

    move-result-object v3

    if-eq v3, v4, :cond_2

    :goto_0
    check-cast v3, Lp90/c7;

    iput-object p2, p3, Lf34/m9;->CG:Ljava/lang/Object;

    const/4 v0, 0x2

    iput-byte v0, p3, Lf34/m9;->CJ:B

    invoke-interface {v3, p3}, Lp90/c7;->C6(Lp58/f;)Ljava/lang/Object;

    move-result-object p3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-ne p3, v4, :cond_3

    :cond_2
    return-object v4

    :cond_3
    :goto_1
    if-eqz p2, :cond_4

    invoke-interface {p2, v5}, Lp69/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_4
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0

    :goto_2
    if-eqz p2, :cond_5

    invoke-interface {p2, v5}, Lp69/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_5
    throw v0
.end method

.method public final B3(Lf52/s;Lf52/z;)Ljava/lang/Object;
    .locals 3

    iget-object v0, p2, Lf52/z;->CH:Ljava/lang/Object;

    invoke-static {v0}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p2, Lf52/z;->CK:Z

    const/4 v2, 0x1

    if-eqz v0, :cond_0

    iget-object p1, p2, Lf52/z;->CG:Lf52/s;

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, Lf52/s;->D()Lp90/bd;

    move-result-object v0

    iput-object p1, p2, Lf52/z;->CG:Lf52/s;

    iput-boolean v2, p2, Lf52/z;->CK:Z

    invoke-interface {v0, p2}, Lp90/bd;->B(Lp58/f;)Ljava/lang/Object;

    move-result-object p2

    sget-object v0, Lp59/b;->CF:Lp59/b;

    if-ne p2, v0, :cond_1

    return-object v0

    :cond_1
    :goto_0
    invoke-virtual {p1}, Lf52/s;->K()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    iget-object p0, p0, Lcom/anthropic/claude/connector/auth/c;->F:Lk08/bk;

    invoke-virtual {p1}, Lf52/s;->F()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lk08/bk;->J(Ljava/lang/String;)Ld08/c6;

    move-result-object v0

    if-eqz v0, :cond_2

    invoke-static {v0}, Lf04/fs;->BP(Ld08/c6;)Z

    move-result v0

    if-ne v0, v2, :cond_2

    const/4 v1, 0x1

    :cond_2
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method

.method public final B4(Ljava/lang/String;Ljava/lang/String;ZLp69/g;Lg74/b1;Ld98/d28;)Ljava/lang/Object;
    .locals 8

    .line 1
    iget-object v0, p6, Ld98/d28;->CG:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-static {v0}, Lp51/j;->F(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-boolean v0, p6, Ld98/d28;->CJ:Z

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget-boolean p3, p6, Ld98/d28;->CH:Z

    .line 11
    .line 12
    iget-object v0, p6, Ld98/d28;->CM:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v0, Lf52/c0;

    .line 15
    .line 16
    iget-object p5, p6, Ld98/d28;->CL:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast p5, Lg74/b1;

    .line 19
    .line 20
    iget-object p4, p6, Ld98/d28;->CK:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast p4, Lp69/g;

    .line 23
    .line 24
    goto/16 :goto_0

    .line 25
    .line 26
    :cond_0
    iget-object v7, p0, Lcom/anthropic/claude/connector/auth/c;->B5:Lb06/f;

    .line 27
    .line 28
    if-eqz v7, :cond_2

    .line 29
    .line 30
    invoke-virtual {v7}, Lb06/f;->B7()Lg74/b1;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-static {v0, p5}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-eqz v0, :cond_1

    .line 39
    .line 40
    const/4 v7, 0x0

    .line 41
    :cond_1
    if-eqz v7, :cond_2

    .line 42
    .line 43
    invoke-virtual {v7}, Lb06/f;->B6()Lf52/c0;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-virtual {v0}, Lf52/c0;->B38()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    new-instance v5, Lc72/bt;

    .line 52
    .line 53
    const-string v0, "other_window"

    .line 54
    .line 55
    invoke-direct {v5, v0}, Lc72/bt;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    const-string v2, "cancelled"

    .line 59
    .line 60
    move-object v0, p0

    .line 61
    const/4 v3, 0x0

    .line 62
    const/4 v4, 0x0

    .line 63
    const/16 v6, 0xc

    .line 64
    .line 65
    invoke-static/range {v0 .. v6}, Lcom/anthropic/claude/connector/auth/c;->BL(Lcom/anthropic/claude/connector/auth/c;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lc72/c2;I)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v7}, Lb06/f;->B5()Lp69/g;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    if-eqz v0, :cond_2

    .line 73
    .line 74
    new-instance v1, Lf52/bk;

    .line 75
    .line 76
    invoke-virtual {v7}, Lb06/f;->B2()Z

    .line 77
    .line 78
    .line 79
    move-result v2

    .line 80
    invoke-direct {v1, v2}, Lf52/bk;-><init>(Z)V

    .line 81
    .line 82
    .line 83
    invoke-interface {v0, v1}, Lp69/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    :cond_2
    iget-object v3, p0, Lcom/anthropic/claude/connector/auth/c;->B5:Lb06/f;

    .line 87
    .line 88
    if-eqz v3, :cond_4

    .line 89
    .line 90
    invoke-virtual {v3}, Lb06/f;->B7()Lg74/b1;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    invoke-static {v0, p5}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    move-result v0

    .line 98
    if-eqz v0, :cond_3

    .line 99
    .line 100
    invoke-virtual {p0, v3}, Lcom/anthropic/claude/connector/auth/c;->BM(Lb06/f;)V

    .line 101
    .line 102
    .line 103
    :cond_3
    invoke-virtual {v3}, Lb06/f;->B6()Lf52/c0;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    invoke-virtual {v0}, Lf52/c0;->B40()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    iget-object v1, p0, Lcom/anthropic/claude/connector/auth/c;->V:Lf52/c2;

    .line 112
    .line 113
    invoke-virtual {v1, v0}, Lf52/c2;->B(Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    :cond_4
    new-instance v0, Lf52/c0;

    .line 117
    .line 118
    iget-object v1, p0, Lcom/anthropic/claude/connector/auth/c;->N:Lg62/c;

    .line 119
    .line 120
    invoke-interface {v1}, Lg62/c;->D()J

    .line 121
    .line 122
    .line 123
    move-result-wide v2

    .line 124
    move-object v4, p1

    .line 125
    move-object v5, p2

    .line 126
    const/4 v1, 0x0

    .line 127
    invoke-direct/range {v0 .. v5}, Lf52/c0;-><init>(IJLjava/lang/String;Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    iput-object v1, p0, Lcom/anthropic/claude/connector/auth/c;->B5:Lb06/f;

    .line 131
    .line 132
    iput-object v1, p0, Lcom/anthropic/claude/connector/auth/c;->B6:Lf52/c0;

    .line 133
    .line 134
    const/4 v5, 0x1

    .line 135
    iput-boolean v5, p0, Lcom/anthropic/claude/connector/auth/c;->B7:Z

    .line 136
    .line 137
    sget-object v1, Lp90/cr;->CG:Lp90/cr;

    .line 138
    .line 139
    iget-object v2, p0, Lcom/anthropic/claude/connector/auth/c;->Q:Lg12/j;

    .line 140
    .line 141
    invoke-interface {v2}, Lg12/j;->C()Lp90/b4;

    .line 142
    .line 143
    .line 144
    move-result-object v2

    .line 145
    invoke-static {v1, v2}, Lm90/jk;->C9(Lp58/k;Lp58/k;)Lp58/k;

    .line 146
    .line 147
    .line 148
    move-result-object v4

    .line 149
    new-instance v3, Lf41/cd;

    .line 150
    .line 151
    const/16 v1, 0xa

    .line 152
    .line 153
    invoke-direct {v3, p0, v0, v1}, Lf41/cd;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 154
    .line 155
    .line 156
    iput-object p4, p6, Ld98/d28;->CK:Ljava/lang/Object;

    .line 157
    .line 158
    iput-object p5, p6, Ld98/d28;->CL:Ljava/lang/Object;

    .line 159
    .line 160
    iput-object v0, p6, Ld98/d28;->CM:Ljava/lang/Object;

    .line 161
    .line 162
    iput-boolean p3, p6, Ld98/d28;->CH:Z

    .line 163
    .line 164
    iput-boolean v5, p6, Ld98/d28;->CJ:Z

    .line 165
    .line 166
    invoke-static {v4, v3, p6}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    .line 167
    .line 168
    .line 169
    move-result-object p6

    .line 170
    sget-object v1, Lp59/b;->CF:Lp59/b;

    .line 171
    .line 172
    if-ne p6, v1, :cond_5

    .line 173
    .line 174
    return-object v1

    .line 175
    :cond_5
    :goto_0
    new-instance p1, Lb06/f;

    .line 176
    .line 177
    move p6, p3

    .line 178
    move-object p3, v0

    .line 179
    const/16 p2, 0xc

    .line 180
    .line 181
    invoke-direct/range {p1 .. p6}, Lb06/f;-><init>(BLg51/c;Ljava/lang/Object;Ljava/lang/Object;Z)V

    .line 182
    .line 183
    .line 184
    iput-object p1, p0, Lcom/anthropic/claude/connector/auth/c;->B5:Lb06/f;

    .line 185
    .line 186
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    .line 187
    .line 188
    return-object v0
.end method

.method public final B5(Lf41/d2;)Ljava/lang/Object;
    .locals 8

    iget-object v4, p1, Lf41/d2;->CG:Ljava/lang/Object;

    invoke-static {v4}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-byte v0, p1, Lf41/d2;->CH:B

    sget-object v6, Lp59/b;->CF:Lp59/b;

    const/4 v2, 0x1

    if-eqz v0, :cond_0

    if-eq v0, v2, :cond_1

    iget-object v5, p1, Lf41/d2;->CK:Ljava/lang/Object;

    check-cast v5, Lk32/cz;

    iget-object v3, p1, Lf41/d2;->CJ:Ljava/lang/Object;

    check-cast v3, Lf52/c0;

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lcom/anthropic/claude/connector/auth/c;->Q:Lg12/j;

    invoke-interface {v0}, Lg12/j;->C()Lp90/b4;

    move-result-object v0

    new-instance v1, Lf19/d8;

    const/16 v3, 0x16

    invoke-direct {v1, p0, v3}, Lf19/d8;-><init>(Ljava/lang/Object;B)V

    iput-byte v2, p1, Lf41/d2;->CH:B

    invoke-static {v0, v1, p1}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v4

    if-eq v4, v6, :cond_2

    :cond_1
    move-object v3, v4

    check-cast v3, Lf52/c0;

    const/4 v7, 0x0

    if-eqz v3, :cond_4

    invoke-virtual {v3}, Lf52/c0;->B38()Ljava/lang/String;

    move-result-object v0

    new-instance v5, Lk32/cz;

    invoke-direct {v5, v0}, Lk32/cz;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3}, Lf52/c0;->B40()Ljava/lang/String;

    move-result-object v4

    iput-object v3, p1, Lf41/d2;->CJ:Ljava/lang/Object;

    iput-object v5, p1, Lf41/d2;->CK:Ljava/lang/Object;

    const/4 v0, 0x2

    iput-byte v0, p1, Lf41/d2;->CH:B

    new-instance v0, Lf52/c1;

    iget-object v1, p0, Lcom/anthropic/claude/connector/auth/c;->V:Lf52/c2;

    invoke-direct {v0, v1, p1, v7}, Lf52/c1;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {v1, v4, v0}, Lf52/c2;->D(Ljava/lang/String;Lf52/c1;)Ljava/lang/Object;

    move-result-object v4

    if-ne v4, v6, :cond_3

    :cond_2
    return-object v6

    :cond_3
    :goto_0
    new-instance v7, Lp51/k;

    invoke-direct {v7, v5, v4}, Lp51/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    :cond_4
    iget-boolean v0, p0, Lcom/anthropic/claude/connector/auth/c;->B7:Z

    sget-object v4, Lp51/b2;->B:Lp51/b2;

    if-nez v0, :cond_7

    iput-boolean v2, p0, Lcom/anthropic/claude/connector/auth/c;->B7:Z

    iput-object v7, p0, Lcom/anthropic/claude/connector/auth/c;->B8:Lp51/k;

    if-eqz v3, :cond_5

    invoke-virtual {p0, v3}, Lcom/anthropic/claude/connector/auth/c;->Z(Lf52/c0;)Z

    move-result v0

    move-object v1, v3

    if-eqz v0, :cond_6

    :cond_5
    const/4 v1, 0x0

    :cond_6
    iput-object v1, p0, Lcom/anthropic/claude/connector/auth/c;->B6:Lf52/c0;

    if-eqz v3, :cond_7

    if-nez v1, :cond_7

    iget-object p0, p0, Lcom/anthropic/claude/connector/auth/c;->K:Lf52/b7;

    invoke-virtual {p0}, Lf52/b7;->B()V

    :cond_7
    return-object v4
.end method

.method public final B6(Ljava/lang/String;Ljava/lang/String;Lf41/d2;)Ljava/lang/Object;
    .locals 6

    iget-object v0, p3, Lf41/d2;->CG:Ljava/lang/Object;

    invoke-static {v0}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-byte v4, p3, Lf41/d2;->CH:B

    sget-object v5, Lp51/b2;->B:Lp51/b2;

    sget-object v3, Lp59/b;->CF:Lp59/b;

    const/4 v1, 0x1

    if-eqz v4, :cond_0

    iget-object p2, p3, Lf41/d2;->CJ:Ljava/lang/Object;

    check-cast p2, Ljava/lang/String;

    iget-object p1, p3, Lf41/d2;->CK:Ljava/lang/Object;

    check-cast p1, Ljava/lang/String;

    if-eq v4, v1, :cond_1

    return-object v5

    :cond_0
    invoke-virtual {p0}, Lcom/anthropic/claude/connector/auth/c;->B0()Z

    move-result v0

    if-nez v0, :cond_4

    iget-boolean v0, p0, Lcom/anthropic/claude/connector/auth/c;->B7:Z

    if-nez v0, :cond_1

    iput-object p1, p3, Lf41/d2;->CK:Ljava/lang/Object;

    iput-object p2, p3, Lf41/d2;->CJ:Ljava/lang/Object;

    iput-byte v1, p3, Lf41/d2;->CH:B

    new-instance v0, Lf41/d2;

    const/4 v2, 0x7

    invoke-direct {v0, p0, p3, v2}, Lf41/d2;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {p0, v0}, Lcom/anthropic/claude/connector/auth/c;->B5(Lf41/d2;)Ljava/lang/Object;

    move-result-object v0

    if-eq v0, v3, :cond_3

    :cond_1
    invoke-virtual {p0}, Lcom/anthropic/claude/connector/auth/c;->Q()Lf52/c0;

    move-result-object v0

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Lf52/c0;->B38()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, p1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4

    :cond_2
    iput-boolean v1, p0, Lcom/anthropic/claude/connector/auth/c;->B9:Z

    sget-object v0, Lp90/cr;->CG:Lp90/cr;

    iget-object v1, p0, Lcom/anthropic/claude/connector/auth/c;->Q:Lg12/j;

    invoke-interface {v1}, Lg12/j;->C()Lp90/b4;

    move-result-object v1

    invoke-static {v0, v1}, Lm90/jk;->C9(Lp58/k;Lp58/k;)Lp58/k;

    move-result-object v0

    new-instance v1, Lf41/k7;

    const/4 v2, 0x2

    invoke-direct {v1, p0, p1, p2, v2}, Lf41/k7;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    const/4 v4, 0x0

    iput-object v4, p3, Lf41/d2;->CK:Ljava/lang/Object;

    iput-object v4, p3, Lf41/d2;->CJ:Ljava/lang/Object;

    iput-byte v2, p3, Lf41/d2;->CH:B

    invoke-static {v0, v1, p3}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v3, :cond_4

    :cond_3
    return-object v3

    :cond_4
    return-object v5
.end method

.method public final B7(Lcom/anthropic/claude/connector/auth/McpAuthException;Ljava/lang/String;Ljava/lang/String;Lp69/g;)V
    .locals 3

    instance-of v0, p1, Lcom/anthropic/claude/connector/auth/McpAuthException$Cancelled;

    if-eqz v0, :cond_0

    check-cast p1, Lcom/anthropic/claude/connector/auth/McpAuthException$Cancelled;

    invoke-virtual {p1}, Lcom/anthropic/claude/connector/auth/McpAuthException$Cancelled;->C()Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {p0, p2}, Lcom/anthropic/claude/connector/auth/c;->B8(Ljava/lang/String;)Lf52/s;

    move-result-object p1

    if-eqz p1, :cond_0

    new-instance v2, Lf41/kn;

    move-object p2, p3

    move-object p3, p4

    const/4 p4, 0x7

    invoke-direct/range {v2 .. v7}, Lf41/kn;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;B)V

    iget-object p0, p0, Lcom/anthropic/claude/connector/auth/c;->H:Lg12/z;

    const/4 v0, 0x0

    const/4 v1, 0x3

    invoke-static {p0, v0, v0, v2, v1}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    :cond_0
    return-void
.end method

.method public final B8(Ljava/lang/String;)Lf52/s;
    .locals 3

    iget-object v0, p0, Lcom/anthropic/claude/connector/auth/c;->X:Lp93/d1;

    invoke-virtual {v0}, Lp93/d1;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map;

    new-instance v1, Lk32/cz;

    invoke-direct {v1, p1}, Lk32/cz;-><init>(Ljava/lang/String;)V

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lf52/s;

    if-eqz v2, :cond_2

    iget-object v0, p0, Lcom/anthropic/claude/connector/auth/c;->F:Lk08/bk;

    invoke-virtual {v0, p1}, Lk08/bk;->J(Ljava/lang/String;)Ld08/c6;

    move-result-object p1

    const/4 v0, 0x0

    if-eqz p1, :cond_0

    iget-object v0, p1, Ld08/c6;->G:Ljava/lang/Boolean;

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    :cond_0
    if-nez v0, :cond_2

    if-eqz p1, :cond_1

    iget-boolean v0, p1, Ld08/c6;->B3:Z

    const/4 v1, 0x1

    if-eq v0, v1, :cond_2

    :cond_1
    iget-object p0, p0, Lcom/anthropic/claude/connector/auth/c;->T:Lf49/p;

    iget-object v0, p0, Lf49/p;->C:Ld54/m2;

    if-eqz v0, :cond_2

    iget-object v0, p0, Lf49/p;->B:Lf49/j;

    iget-object v0, v0, Lf49/j;->B:Lg21/k;

    sget-object v1, Lf49/g;->C:Lf49/g;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lf49/g;->X()Lg21/n;

    move-result-object v1

    invoke-static {v0, v1}, Lg21/p;->C(Lg21/r;Lg21/n;)Z

    move-result v0

    if-eqz v0, :cond_2

    return-object v2

    :cond_2
    const/4 v0, 0x0

    return-object v0
.end method

.method public final B9(Lk09/c2;Landroid/content/Context;Lf52/b8;Ljava/lang/String;ZLp69/g;Lg74/b1;Lf52/c5;Lf52/b1;)Ljava/lang/Object;
    .locals 32

    move-object/from16 v4, p1

    move/from16 v7, p5

    move-object/from16 v10, p7

    move-object/from16 v14, p6

    move-object/from16 v8, p9

    iget-object v3, v8, Lf52/b1;->K2:Ljava/lang/Object;

    iget-byte v0, v8, Lf52/b1;->K4:B

    sget-object v6, Lp59/b;->CF:Lp59/b;

    move-object/from16 v15, p0

    const/4 v1, 0x1

    const/4 v2, 0x2

    const/4 v5, 0x0

    if-eqz v0, :cond_2

    iget-boolean v7, v8, Lf52/b1;->K1:Z

    if-eq v0, v1, :cond_1

    if-eq v0, v2, :cond_0

    iget-object v0, v8, Lf52/b1;->K0:Ld27/g;

    move-object/from16 v16, v0

    iget-object v9, v8, Lf52/b1;->JZ:Lq00/b;

    iget-object v10, v8, Lf52/b1;->JX:Lg74/b1;

    iget-object v12, v8, Lf52/b1;->CP:Lcom/anthropic/claude/connector/auth/c;

    iget-object v11, v8, Lf52/b1;->CN:Lp70/b2;

    iget-object v13, v8, Lf52/b1;->CL:Lg74/b1;

    :try_start_0
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_3

    :catchall_0
    move-exception v0

    goto/16 :goto_8

    :catch_0
    move-exception v16

    goto/16 :goto_6

    :cond_0
    iget-object v9, v8, Lf52/b1;->JZ:Lq00/b;

    iget-object v10, v8, Lf52/b1;->JX:Lg74/b1;

    iget-object v12, v8, Lf52/b1;->CP:Lcom/anthropic/claude/connector/auth/c;

    iget-object v11, v8, Lf52/b1;->CN:Lp70/b2;

    iget-object v13, v8, Lf52/b1;->CL:Lg74/b1;

    iget-object v14, v8, Lf52/b1;->CK:Lp69/g;

    iget-object v4, v8, Lf52/b1;->CF:Lk09/c2;

    :try_start_1
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto/16 :goto_2

    :catch_1
    move-exception v16

    goto/16 :goto_6

    :cond_1
    iget-object v9, v8, Lf52/b1;->JZ:Lq00/b;

    iget-object v10, v8, Lf52/b1;->JX:Lg74/b1;

    iget-object v12, v8, Lf52/b1;->CP:Lcom/anthropic/claude/connector/auth/c;

    iget-object v11, v8, Lf52/b1;->CN:Lp70/b2;

    iget-object v0, v8, Lf52/b1;->CM:Lf52/c5;

    move-object/from16 p8, v0

    iget-object v13, v8, Lf52/b1;->CL:Lg74/b1;

    iget-object v14, v8, Lf52/b1;->CK:Lp69/g;

    iget-object v0, v8, Lf52/b1;->CJ:Ljava/lang/String;

    move-object/from16 p4, v0

    iget-object v0, v8, Lf52/b1;->CH:Lf52/b8;

    move-object/from16 p3, v0

    iget-object v0, v8, Lf52/b1;->CG:Landroid/content/Context;

    move-object/from16 p2, v0

    iget-object v4, v8, Lf52/b1;->CF:Lk09/c2;

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    goto :goto_0

    :cond_2
    invoke-static {v3}, Ld98/fq;->S(Ljava/lang/Object;)Lp70/b2;

    move-result-object v11

    iput-object v4, v8, Lf52/b1;->CF:Lk09/c2;

    move-object/from16 v0, p2

    iput-object v0, v8, Lf52/b1;->CG:Landroid/content/Context;

    move-object/from16 v0, p3

    iput-object v0, v8, Lf52/b1;->CH:Lf52/b8;

    move-object/from16 v0, p4

    iput-object v0, v8, Lf52/b1;->CJ:Ljava/lang/String;

    iput-object v14, v8, Lf52/b1;->CK:Lp69/g;

    iput-object v10, v8, Lf52/b1;->CL:Lg74/b1;

    move-object/from16 v0, p8

    iput-object v0, v8, Lf52/b1;->CM:Lf52/c5;

    iput-object v11, v8, Lf52/b1;->CN:Lp70/b2;

    iput-object v15, v8, Lf52/b1;->CP:Lcom/anthropic/claude/connector/auth/c;

    iput-object v10, v8, Lf52/b1;->JX:Lg74/b1;

    iget-object v9, v15, Lcom/anthropic/claude/connector/auth/c;->W:Lq00/d;

    iput-object v9, v8, Lf52/b1;->JZ:Lq00/b;

    iput-boolean v7, v8, Lf52/b1;->K1:Z

    iput-byte v1, v8, Lf52/b1;->K4:B

    invoke-virtual {v9, v5, v8}, Lq00/d;->B(Ljava/lang/Object;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    move-object v12, v15

    move-object v13, v10

    if-eq v0, v6, :cond_7

    :goto_0
    :try_start_2
    iget-object v0, v15, Lcom/anthropic/claude/connector/auth/c;->Z:Lp93/d1;

    invoke-virtual {v0, v4}, Lp93/d1;->Q(Ljava/lang/Object;)V

    if-eqz v4, :cond_e

    invoke-virtual {v4}, Lk09/c2;->B38()Ljava/lang/String;

    move-result-object v16
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_8
    .catchall {:try_start_2 .. :try_end_2} :catchall_4

    const/16 v21, 0x0

    if-eqz p8, :cond_3

    :try_start_3
    invoke-virtual/range {p8 .. p8}, Lf52/c5;->S()Ljava/lang/String;

    move-result-object v21
    :try_end_3
    .catch Ljava/util/concurrent/CancellationException; {:try_start_3 .. :try_end_3} :catch_2
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    goto :goto_1

    :catchall_1
    move-exception v0

    goto/16 :goto_8

    :catch_2
    move-exception v16

    goto/16 :goto_6

    :cond_3
    :goto_1
    const/16 v22, 0x0

    if-eqz p8, :cond_4

    :try_start_4
    invoke-virtual/range {p8 .. p8}, Lf52/c5;->WC()Ljava/lang/String;

    move-result-object v22
    :try_end_4
    .catch Ljava/util/concurrent/CancellationException; {:try_start_4 .. :try_end_4} :catch_2
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    :cond_4
    const/16 v23, 0x0

    if-eqz p8, :cond_5

    const/16 v23, 0x1

    :cond_5
    :try_start_5
    iput-object v4, v8, Lf52/b1;->CF:Lk09/c2;

    iput-object v5, v8, Lf52/b1;->CG:Landroid/content/Context;

    iput-object v5, v8, Lf52/b1;->CH:Lf52/b8;

    iput-object v5, v8, Lf52/b1;->CJ:Ljava/lang/String;

    iput-object v14, v8, Lf52/b1;->CK:Lp69/g;

    iput-object v13, v8, Lf52/b1;->CL:Lg74/b1;

    iput-object v5, v8, Lf52/b1;->CM:Lf52/c5;

    iput-object v11, v8, Lf52/b1;->CN:Lp70/b2;

    iput-object v12, v8, Lf52/b1;->CP:Lcom/anthropic/claude/connector/auth/c;

    iput-object v10, v8, Lf52/b1;->JX:Lg74/b1;

    iput-object v9, v8, Lf52/b1;->JZ:Lq00/b;

    iput-boolean v7, v8, Lf52/b1;->K1:Z

    iput-byte v2, v8, Lf52/b1;->K4:B
    :try_end_5
    .catch Ljava/util/concurrent/CancellationException; {:try_start_5 .. :try_end_5} :catch_8
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    move-object/from16 v17, p2

    move-object/from16 v18, p4

    move-object/from16 v20, p3

    move/from16 v26, v7

    move-object/from16 v27, v14

    move-object/from16 v28, v13

    move-object/from16 v30, p9

    const/16 v19, 0x0

    const/16 v24, 0x1

    const/16 v25, 0x0

    const/16 v29, 0x0

    const/16 v31, 0x2208

    :try_start_6
    invoke-static/range {v15 .. v31}, Lcom/anthropic/claude/connector/auth/c;->BD(Lcom/anthropic/claude/connector/auth/c;Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lf52/b8;Ljava/lang/String;Ljava/lang/String;ZZZZLp69/g;Lg74/b1;Lp69/b;Lp58/f;I)Ljava/lang/Object;

    move-result-object v3
    :try_end_6
    .catch Ljava/util/concurrent/CancellationException; {:try_start_6 .. :try_end_6} :catch_7
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    if-eq v3, v6, :cond_7

    :goto_2
    :try_start_7
    check-cast v3, Lf52/q;

    invoke-interface {v3}, Lf52/q;->B()Ld27/g;

    move-result-object v16

    invoke-static/range {v16 .. v16}, Lc68/p;->B2(Ld27/g;)I

    move-result v0

    const/4 v1, -0x1

    if-eq v0, v1, :cond_d

    if-nez v0, :cond_b

    move-object/from16 v0, v16

    check-cast v0, Ld27/f;

    iget-object v2, v0, Ld27/f;->CG:Ljava/lang/Object;

    check-cast v2, Ld08/cx;

    instance-of v0, v3, Lf52/p;
    :try_end_7
    .catch Ljava/util/concurrent/CancellationException; {:try_start_7 .. :try_end_7} :catch_5
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    if-eqz v0, :cond_6

    :try_start_8
    check-cast v3, Lf52/p;

    invoke-virtual {v4}, Lk09/c2;->B38()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v15, v3, v0, v7, v14}, Lcom/anthropic/claude/connector/auth/c;->B1(Lf52/p;Ljava/lang/String;ZLp69/g;)V
    :try_end_8
    .catch Ljava/util/concurrent/CancellationException; {:try_start_8 .. :try_end_8} :catch_3
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    goto :goto_5

    :catchall_2
    move-exception v0

    goto/16 :goto_8

    :catch_3
    move-exception v16

    goto/16 :goto_6

    :cond_6
    :try_start_9
    invoke-virtual {v2}, Ld08/cx;->B39()Ljava/lang/Boolean;

    move-result-object v0

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_9

    invoke-virtual {v4}, Lk09/c2;->B38()Ljava/lang/String;

    move-result-object v3

    iput-object v5, v8, Lf52/b1;->CF:Lk09/c2;

    iput-object v5, v8, Lf52/b1;->CG:Landroid/content/Context;

    iput-object v5, v8, Lf52/b1;->CH:Lf52/b8;

    iput-object v5, v8, Lf52/b1;->CJ:Ljava/lang/String;

    iput-object v5, v8, Lf52/b1;->CK:Lp69/g;

    iput-object v13, v8, Lf52/b1;->CL:Lg74/b1;

    iput-object v5, v8, Lf52/b1;->CM:Lf52/c5;

    iput-object v11, v8, Lf52/b1;->CN:Lp70/b2;

    iput-object v12, v8, Lf52/b1;->CP:Lcom/anthropic/claude/connector/auth/c;

    iput-object v10, v8, Lf52/b1;->JX:Lg74/b1;

    iput-object v9, v8, Lf52/b1;->JZ:Lq00/b;

    move-object/from16 v0, v16

    iput-object v0, v8, Lf52/b1;->K0:Ld27/g;

    iput-boolean v7, v8, Lf52/b1;->K1:Z

    const/4 v0, 0x3

    iput-byte v0, v8, Lf52/b1;->K4:B

    new-instance v0, Lf34/m9;

    const/16 v1, 0xb

    invoke-direct {v0, v15, v8, v1}, Lf34/m9;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {v15, v3, v14, v0}, Lcom/anthropic/claude/connector/auth/c;->B2(Ljava/lang/String;Lp69/g;Lf34/m9;)Ljava/lang/Object;

    move-result-object v0
    :try_end_9
    .catch Ljava/util/concurrent/CancellationException; {:try_start_9 .. :try_end_9} :catch_5
    .catchall {:try_start_9 .. :try_end_9} :catchall_2

    if-ne v0, v6, :cond_8

    :cond_7
    return-object v6

    :cond_8
    :goto_3
    const/4 v0, 0x1

    :try_start_a
    iput-boolean v0, v11, Lp70/b2;->CF:Z
    :try_end_a
    .catch Ljava/util/concurrent/CancellationException; {:try_start_a .. :try_end_a} :catch_4
    .catchall {:try_start_a .. :try_end_a} :catchall_0

    goto :goto_5

    :catch_4
    move-exception v16

    goto :goto_6

    :catch_5
    move-exception v16

    goto :goto_6

    :cond_9
    :try_start_b
    invoke-virtual {v2}, Ld08/cx;->B38()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_a

    invoke-virtual {v2}, Ld08/cx;->B41()Ljava/lang/String;

    move-result-object v0
    :try_end_b
    .catch Ljava/util/concurrent/CancellationException; {:try_start_b .. :try_end_b} :catch_6
    .catchall {:try_start_b .. :try_end_b} :catchall_2

    if-nez v0, :cond_b

    goto :goto_4

    :catch_6
    move-exception v16

    goto :goto_6

    :cond_a
    :goto_4
    :try_start_c
    invoke-virtual {v15, v13}, Lcom/anthropic/claude/connector/auth/c;->G(Lg74/b1;)V

    if-eqz v14, :cond_b

    new-instance v0, Lf52/bk;

    invoke-direct {v0, v7}, Lf52/bk;-><init>(Z)V

    invoke-interface {v14, v0}, Lp69/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_c
    .catch Ljava/util/concurrent/CancellationException; {:try_start_c .. :try_end_c} :catch_6
    .catchall {:try_start_c .. :try_end_c} :catchall_2

    :cond_b
    :goto_5
    invoke-interface {v9, v5}, Lq00/b;->S(Ljava/lang/Object;)V

    iget-boolean v0, v11, Lp70/b2;->CF:Z

    if-eqz v0, :cond_c

    invoke-virtual {v15, v13}, Lcom/anthropic/claude/connector/auth/c;->G(Lg74/b1;)V

    :cond_c
    return-object v16

    :cond_d
    :try_start_d
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    throw v0
    :try_end_d
    .catch Ljava/util/concurrent/CancellationException; {:try_start_d .. :try_end_d} :catch_6
    .catchall {:try_start_d .. :try_end_d} :catchall_2

    :catchall_3
    move-exception v0

    goto :goto_8

    :catch_7
    move-exception v16

    goto :goto_6

    :catchall_4
    move-exception v0

    goto :goto_8

    :catch_8
    move-exception v16

    goto :goto_6

    :cond_e
    :try_start_e
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    throw v0
    :try_end_e
    .catch Ljava/util/concurrent/CancellationException; {:try_start_e .. :try_end_e} :catch_9
    .catchall {:try_start_e .. :try_end_e} :catchall_3

    :catch_9
    move-exception v16

    :goto_6
    :try_start_f
    iget-object v0, v12, Lcom/anthropic/claude/connector/auth/c;->B5:Lb06/f;

    const/4 v1, 0x0

    if-eqz v0, :cond_f

    invoke-virtual {v0}, Lb06/f;->B7()Lg74/b1;

    move-result-object v0

    invoke-static {v0, v10}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_f

    const/4 v1, 0x1

    :cond_f
    if-nez v1, :cond_10

    iget-object v0, v12, Lcom/anthropic/claude/connector/auth/c;->B5:Lb06/f;

    if-nez v0, :cond_11

    invoke-virtual {v12}, Lcom/anthropic/claude/connector/auth/c;->F()V

    goto :goto_7

    :cond_10
    invoke-virtual {v12}, Lcom/anthropic/claude/connector/auth/c;->BF()V

    :cond_11
    :goto_7
    throw v16
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_0

    :goto_8
    invoke-interface {v9, v5}, Lq00/b;->S(Ljava/lang/Object;)V

    throw v0
.end method

.method public final BC(Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lf52/b8;Ljava/lang/String;Ljava/lang/String;ZZZZLp69/g;Lg74/b1;Lp69/b;Lf52/b2;)Ljava/lang/Object;
    .locals 29

    move/from16 v1, p10

    move-object/from16 v2, p14

    move-object/from16 v3, p2

    move-object/from16 v7, p3

    move-object/from16 v10, p5

    move-object/from16 v11, p1

    move/from16 v23, p9

    move/from16 v24, p8

    move/from16 v28, p11

    move-object/from16 v8, p15

    iget-object v6, v8, Lf52/b2;->KJ:Ljava/lang/Object;

    iget-byte v0, v8, Lf52/b2;->KL:B

    move-object/from16 v9, p0

    iget-object v4, v9, Lcom/anthropic/claude/connector/auth/c;->V:Lf52/c2;

    move-object/from16 v27, v4

    const-string v26, "cancelled"

    sget-object v25, Lp59/b;->CF:Lp59/b;

    const/4 v13, 0x0

    packed-switch v0, :pswitch_data_0

    iget-boolean v4, v8, Lf52/b2;->KH:Z

    iget-boolean v0, v8, Lf52/b2;->KD:Z

    move/from16 v16, v0

    iget-boolean v0, v8, Lf52/b2;->KC:Z

    move/from16 v23, v0

    iget-object v0, v8, Lf52/b2;->K9:Ljava/lang/Object;

    move-object/from16 v21, v0

    check-cast v21, Ljava/lang/String;

    iget-object v10, v8, Lf52/b2;->K8:Ljava/lang/Object;

    check-cast v10, Lf52/b8;

    iget-object v1, v8, Lf52/b2;->K7:Ljava/lang/Object;

    check-cast v1, Lcom/anthropic/claude/connector/auth/c;

    iget-object v0, v8, Lf52/b2;->K6:Ljava/lang/Object;

    move-object/from16 v20, v0

    check-cast v20, Lf52/b6;

    iget-object v2, v8, Lf52/b2;->K5:Ljava/lang/String;

    iget-object v12, v8, Lf52/b2;->K4:Ljava/lang/Object;

    check-cast v12, Ljava/lang/String;

    iget-object v15, v8, Lf52/b2;->K3:Ljava/lang/Object;

    check-cast v15, Ld27/g;

    iget-object v14, v8, Lf52/b2;->K1:Lf52/s;

    iget-object v7, v8, Lf52/b2;->CH:Ljava/lang/String;

    iget-object v3, v8, Lf52/b2;->CG:Landroid/content/Context;

    iget-object v11, v8, Lf52/b2;->CF:Ljava/lang/String;

    :try_start_0
    invoke-static {v6}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0

    goto/16 :goto_b

    :catch_0
    move-exception v16

    goto/16 :goto_11

    :pswitch_0
    iget-boolean v4, v8, Lf52/b2;->KH:Z

    iget-boolean v0, v8, Lf52/b2;->KD:Z

    move/from16 v16, v0

    iget-boolean v0, v8, Lf52/b2;->KC:Z

    move/from16 v23, v0

    iget-object v0, v8, Lf52/b2;->K9:Ljava/lang/Object;

    move-object/from16 v21, v0

    check-cast v21, Ljava/lang/String;

    iget-object v10, v8, Lf52/b2;->K8:Ljava/lang/Object;

    check-cast v10, Lf52/b8;

    iget-object v1, v8, Lf52/b2;->K7:Ljava/lang/Object;

    check-cast v1, Lcom/anthropic/claude/connector/auth/c;

    iget-object v0, v8, Lf52/b2;->K6:Ljava/lang/Object;

    move-object/from16 v20, v0

    check-cast v20, Lf52/b6;

    iget-object v2, v8, Lf52/b2;->K5:Ljava/lang/String;

    iget-object v12, v8, Lf52/b2;->K4:Ljava/lang/Object;

    check-cast v12, Ljava/lang/String;

    iget-object v15, v8, Lf52/b2;->K3:Ljava/lang/Object;

    check-cast v15, Ld27/g;

    iget-object v14, v8, Lf52/b2;->K1:Lf52/s;

    iget-object v7, v8, Lf52/b2;->CH:Ljava/lang/String;

    iget-object v3, v8, Lf52/b2;->CG:Landroid/content/Context;

    iget-object v11, v8, Lf52/b2;->CF:Ljava/lang/String;

    :try_start_1
    invoke-static {v6}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_0

    goto/16 :goto_b

    :pswitch_1
    iget-boolean v4, v8, Lf52/b2;->KH:Z

    iget-boolean v0, v8, Lf52/b2;->KG:Z

    move/from16 v17, v0

    iget-boolean v0, v8, Lf52/b2;->KF:Z

    move/from16 v28, v0

    iget-boolean v0, v8, Lf52/b2;->KD:Z

    move/from16 v16, v0

    iget-boolean v0, v8, Lf52/b2;->KC:Z

    move/from16 v23, v0

    iget-boolean v0, v8, Lf52/b2;->KB:Z

    move/from16 v24, v0

    iget-object v0, v8, Lf52/b2;->K9:Ljava/lang/Object;

    move-object/from16 v21, v0

    check-cast v21, Ljava/lang/String;

    iget-object v10, v8, Lf52/b2;->K8:Ljava/lang/Object;

    check-cast v10, Lf52/b8;

    iget-object v1, v8, Lf52/b2;->K7:Ljava/lang/Object;

    check-cast v1, Lcom/anthropic/claude/connector/auth/c;

    iget-object v0, v8, Lf52/b2;->K6:Ljava/lang/Object;

    move-object/from16 v20, v0

    check-cast v20, Lf52/b6;

    iget-object v2, v8, Lf52/b2;->K5:Ljava/lang/String;

    iget-object v12, v8, Lf52/b2;->K4:Ljava/lang/Object;

    check-cast v12, Ljava/lang/String;

    iget-object v15, v8, Lf52/b2;->K3:Ljava/lang/Object;

    check-cast v15, Ld27/g;

    iget-object v14, v8, Lf52/b2;->K1:Lf52/s;

    iget-object v0, v8, Lf52/b2;->CP:Lg74/b1;

    move-object/from16 p13, v0

    iget-object v0, v8, Lf52/b2;->CN:Lp69/g;

    move-object/from16 p12, v0

    iget-object v7, v8, Lf52/b2;->CH:Ljava/lang/String;

    iget-object v3, v8, Lf52/b2;->CG:Landroid/content/Context;

    iget-object v11, v8, Lf52/b2;->CF:Ljava/lang/String;

    :try_start_2
    invoke-static {v6}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_1

    goto/16 :goto_9

    :catch_1
    move-exception v16

    goto/16 :goto_11

    :pswitch_2
    iget-boolean v4, v8, Lf52/b2;->KH:Z

    iget-boolean v0, v8, Lf52/b2;->KG:Z

    move/from16 v17, v0

    iget-boolean v0, v8, Lf52/b2;->KF:Z

    move/from16 v28, v0

    iget-boolean v0, v8, Lf52/b2;->KD:Z

    move/from16 v16, v0

    iget-boolean v0, v8, Lf52/b2;->KC:Z

    move/from16 v23, v0

    iget-boolean v0, v8, Lf52/b2;->KB:Z

    move/from16 v24, v0

    iget-object v0, v8, Lf52/b2;->K9:Ljava/lang/Object;

    move-object/from16 v21, v0

    check-cast v21, Ljava/lang/String;

    iget-object v10, v8, Lf52/b2;->K8:Ljava/lang/Object;

    check-cast v10, Lf52/b8;

    iget-object v1, v8, Lf52/b2;->K7:Ljava/lang/Object;

    check-cast v1, Lcom/anthropic/claude/connector/auth/c;

    iget-object v0, v8, Lf52/b2;->K6:Ljava/lang/Object;

    move-object/from16 v20, v0

    check-cast v20, Lf52/b6;

    iget-object v2, v8, Lf52/b2;->K5:Ljava/lang/String;

    iget-object v12, v8, Lf52/b2;->K4:Ljava/lang/Object;

    check-cast v12, Ljava/lang/String;

    iget-object v15, v8, Lf52/b2;->K3:Ljava/lang/Object;

    check-cast v15, Ld27/g;

    iget-object v14, v8, Lf52/b2;->K1:Lf52/s;

    iget-object v0, v8, Lf52/b2;->CP:Lg74/b1;

    move-object/from16 p13, v0

    iget-object v0, v8, Lf52/b2;->CN:Lp69/g;

    move-object/from16 p12, v0

    iget-object v0, v8, Lf52/b2;->CK:Lf52/b8;

    move-object/from16 v18, v0

    iget-object v7, v8, Lf52/b2;->CH:Ljava/lang/String;

    iget-object v3, v8, Lf52/b2;->CG:Landroid/content/Context;

    iget-object v11, v8, Lf52/b2;->CF:Ljava/lang/String;

    :try_start_3
    invoke-static {v6}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_3
    .catch Ljava/util/concurrent/CancellationException; {:try_start_3 .. :try_end_3} :catch_1

    goto/16 :goto_7

    :pswitch_3
    iget-boolean v1, v8, Lf52/b2;->KH:Z

    iget-boolean v0, v8, Lf52/b2;->KG:Z

    move/from16 v17, v0

    iget-boolean v0, v8, Lf52/b2;->KF:Z

    move/from16 v28, v0

    iget-boolean v4, v8, Lf52/b2;->KD:Z

    iget-boolean v0, v8, Lf52/b2;->KC:Z

    move/from16 v23, v0

    iget-boolean v0, v8, Lf52/b2;->KB:Z

    move/from16 v24, v0

    iget-object v0, v8, Lf52/b2;->K7:Ljava/lang/Object;

    move-object/from16 v19, v0

    check-cast v19, Lf52/b8;

    iget-object v0, v8, Lf52/b2;->K6:Ljava/lang/Object;

    move-object/from16 v18, v0

    check-cast v18, Lcom/anthropic/claude/connector/auth/c;

    iget-object v0, v8, Lf52/b2;->K5:Ljava/lang/String;

    move-object/from16 v21, v0

    iget-object v12, v8, Lf52/b2;->K4:Ljava/lang/Object;

    check-cast v12, Ljava/lang/String;

    iget-object v15, v8, Lf52/b2;->K3:Ljava/lang/Object;

    check-cast v15, Ld27/g;

    iget-object v14, v8, Lf52/b2;->K1:Lf52/s;

    iget-object v2, v8, Lf52/b2;->JX:Lp69/b;

    iget-object v0, v8, Lf52/b2;->CP:Lg74/b1;

    move-object/from16 p13, v0

    iget-object v0, v8, Lf52/b2;->CN:Lp69/g;

    move-object/from16 p12, v0

    iget-object v10, v8, Lf52/b2;->CK:Lf52/b8;

    iget-object v7, v8, Lf52/b2;->CH:Ljava/lang/String;

    iget-object v3, v8, Lf52/b2;->CG:Landroid/content/Context;

    iget-object v11, v8, Lf52/b2;->CF:Ljava/lang/String;

    :try_start_4
    invoke-static {v6}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_4
    .catch Ljava/util/concurrent/CancellationException; {:try_start_4 .. :try_end_4} :catch_2

    goto/16 :goto_4

    :catch_2
    move-exception v16

    goto/16 :goto_5

    :pswitch_4
    iget-object v0, v8, Lf52/b2;->K8:Ljava/lang/Object;

    check-cast v0, Lf52/q;

    iget-object v0, v8, Lf52/b2;->K7:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    iget-object v0, v8, Lf52/b2;->K6:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    iget-object v0, v8, Lf52/b2;->K4:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    iget-object v7, v8, Lf52/b2;->K3:Ljava/lang/Object;

    check-cast v7, Ld27/g;

    invoke-static {v6}, Lp51/j;->F(Ljava/lang/Object;)V

    goto/16 :goto_0

    :pswitch_5
    iget-boolean v1, v8, Lf52/b2;->KG:Z

    iget-boolean v12, v8, Lf52/b2;->KF:Z

    iget-boolean v0, v8, Lf52/b2;->KD:Z

    move/from16 v18, v0

    iget-boolean v11, v8, Lf52/b2;->KC:Z

    iget-boolean v14, v8, Lf52/b2;->KB:Z

    iget-object v10, v8, Lf52/b2;->K9:Ljava/lang/Object;

    check-cast v10, Lf52/b8;

    iget-object v3, v8, Lf52/b2;->K8:Ljava/lang/Object;

    check-cast v3, Lcom/anthropic/claude/connector/auth/c;

    iget-object v0, v8, Lf52/b2;->K7:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    iget-object v15, v8, Lf52/b2;->K6:Ljava/lang/Object;

    check-cast v15, Ljava/lang/String;

    iget-object v5, v8, Lf52/b2;->K5:Ljava/lang/String;

    iget-object v0, v8, Lf52/b2;->K4:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    iget-object v7, v8, Lf52/b2;->K3:Ljava/lang/Object;

    check-cast v7, Ld27/g;

    iget-object v0, v8, Lf52/b2;->CP:Lg74/b1;

    move-object/from16 v16, v0

    iget-object v0, v8, Lf52/b2;->CN:Lp69/g;

    move-object/from16 v17, v0

    iget-object v4, v8, Lf52/b2;->CF:Ljava/lang/String;

    :try_start_5
    invoke-static {v6}, Lp51/j;->F(Ljava/lang/Object;)V

    check-cast v6, Lf52/q;
    :try_end_5
    .catch Ljava/util/concurrent/CancellationException; {:try_start_5 .. :try_end_5} :catch_3

    if-eqz v15, :cond_1

    instance-of v0, v6, Lf52/m;

    if-eqz v0, :cond_1

    new-instance v0, Lf52/c0;

    iget-object v1, v9, Lcom/anthropic/claude/connector/auth/c;->N:Lg62/c;

    invoke-interface {v1}, Lg62/c;->D()J

    move-result-wide v2

    const/4 v1, 0x0

    invoke-direct/range {v0 .. v5}, Lf52/c0;-><init>(IJLjava/lang/String;Ljava/lang/String;)V

    iput-object v0, v9, Lcom/anthropic/claude/connector/auth/c;->BD:Lf52/c0;

    if-eqz v11, :cond_0

    iput-object v13, v8, Lf52/b2;->CF:Ljava/lang/String;

    iput-object v13, v8, Lf52/b2;->CG:Landroid/content/Context;

    iput-object v13, v8, Lf52/b2;->CH:Ljava/lang/String;

    iput-object v13, v8, Lf52/b2;->CJ:Ljava/lang/String;

    iput-object v13, v8, Lf52/b2;->CK:Lf52/b8;

    iput-object v13, v8, Lf52/b2;->CL:Ljava/lang/String;

    iput-object v13, v8, Lf52/b2;->CM:Ljava/lang/String;

    iput-object v13, v8, Lf52/b2;->CN:Lp69/g;

    iput-object v13, v8, Lf52/b2;->CP:Lg74/b1;

    iput-object v13, v8, Lf52/b2;->JX:Lp69/b;

    iput-object v13, v8, Lf52/b2;->JZ:Ld08/c6;

    iput-object v13, v8, Lf52/b2;->K0:Ljava/lang/String;

    iput-object v13, v8, Lf52/b2;->K1:Lf52/s;

    iput-object v13, v8, Lf52/b2;->K2:Ljava/lang/String;

    iput-object v7, v8, Lf52/b2;->K3:Ljava/lang/Object;

    iput-object v13, v8, Lf52/b2;->K4:Ljava/lang/Object;

    iput-object v13, v8, Lf52/b2;->K5:Ljava/lang/String;

    iput-object v13, v8, Lf52/b2;->K6:Ljava/lang/Object;

    iput-object v13, v8, Lf52/b2;->K7:Ljava/lang/Object;

    iput-object v13, v8, Lf52/b2;->K8:Ljava/lang/Object;

    iput-object v13, v8, Lf52/b2;->K9:Ljava/lang/Object;

    iput-boolean v14, v8, Lf52/b2;->KB:Z

    iput-boolean v11, v8, Lf52/b2;->KC:Z

    move/from16 v0, v18

    iput-boolean v0, v8, Lf52/b2;->KD:Z

    iput-boolean v12, v8, Lf52/b2;->KF:Z

    const/4 v0, 0x4

    iput-byte v0, v8, Lf52/b2;->KL:B

    new-instance v15, Ld98/d28;

    const/4 v0, 0x2

    invoke-direct {v15, v9, v8, v0}, Ld98/d28;-><init>(Ljava/lang/Object;Lp58/f;B)V

    move-object v10, v4

    move-object v11, v5

    move-object/from16 v13, v17

    move-object/from16 v14, v16

    invoke-virtual/range {v9 .. v15}, Lcom/anthropic/claude/connector/auth/c;->B4(Ljava/lang/String;Ljava/lang/String;ZLp69/g;Lg74/b1;Ld98/d28;)Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v1, v25

    if-eq v0, v1, :cond_1c

    :cond_0
    :goto_0
    new-instance v0, Lf52/n;

    invoke-direct {v0, v7}, Lf52/n;-><init>(Ld27/g;)V

    return-object v0

    :cond_1
    return-object v6

    :catch_3
    move-exception v0

    goto/16 :goto_13

    :pswitch_6
    iget-boolean v4, v8, Lf52/b2;->KG:Z

    iget-boolean v0, v8, Lf52/b2;->KF:Z

    move/from16 v28, v0

    iget-boolean v1, v8, Lf52/b2;->KD:Z

    iget-boolean v0, v8, Lf52/b2;->KC:Z

    move/from16 v23, v0

    iget-boolean v0, v8, Lf52/b2;->KB:Z

    move/from16 v24, v0

    iget-object v12, v8, Lf52/b2;->K4:Ljava/lang/Object;

    check-cast v12, Lf52/b8;

    iget-object v5, v8, Lf52/b2;->K3:Ljava/lang/Object;

    check-cast v5, Lcom/anthropic/claude/connector/auth/c;

    iget-object v0, v8, Lf52/b2;->K2:Ljava/lang/String;

    move-object/from16 p10, v0

    iget-object v14, v8, Lf52/b2;->K1:Lf52/s;

    iget-object v2, v8, Lf52/b2;->JX:Lp69/b;

    iget-object v0, v8, Lf52/b2;->CP:Lg74/b1;

    move-object/from16 p13, v0

    iget-object v0, v8, Lf52/b2;->CN:Lp69/g;

    move-object/from16 p12, v0

    iget-object v10, v8, Lf52/b2;->CK:Lf52/b8;

    iget-object v7, v8, Lf52/b2;->CH:Ljava/lang/String;

    iget-object v3, v8, Lf52/b2;->CG:Landroid/content/Context;

    iget-object v11, v8, Lf52/b2;->CF:Ljava/lang/String;

    :try_start_6
    invoke-static {v6}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_6
    .catch Ljava/util/concurrent/CancellationException; {:try_start_6 .. :try_end_6} :catch_4

    goto/16 :goto_2

    :catch_4
    move-exception v16

    goto/16 :goto_15

    :pswitch_7
    iget-boolean v0, v8, Lf52/b2;->KF:Z

    move/from16 v28, v0

    iget-boolean v1, v8, Lf52/b2;->KD:Z

    iget-boolean v0, v8, Lf52/b2;->KC:Z

    move/from16 v23, v0

    iget-boolean v0, v8, Lf52/b2;->KB:Z

    move/from16 v24, v0

    iget-object v14, v8, Lf52/b2;->K1:Lf52/s;

    iget-object v15, v8, Lf52/b2;->K0:Ljava/lang/String;

    iget-object v4, v8, Lf52/b2;->JZ:Ld08/c6;

    iget-object v2, v8, Lf52/b2;->JX:Lp69/b;

    iget-object v0, v8, Lf52/b2;->CP:Lg74/b1;

    move-object/from16 p13, v0

    iget-object v0, v8, Lf52/b2;->CN:Lp69/g;

    move-object/from16 p12, v0

    iget-object v0, v8, Lf52/b2;->CM:Ljava/lang/String;

    move-object/from16 p7, v0

    iget-object v0, v8, Lf52/b2;->CL:Ljava/lang/String;

    move-object/from16 p6, v0

    iget-object v10, v8, Lf52/b2;->CK:Lf52/b8;

    iget-object v0, v8, Lf52/b2;->CJ:Ljava/lang/String;

    move-object/from16 p4, v0

    iget-object v7, v8, Lf52/b2;->CH:Ljava/lang/String;

    iget-object v3, v8, Lf52/b2;->CG:Landroid/content/Context;

    iget-object v11, v8, Lf52/b2;->CF:Ljava/lang/String;

    invoke-static {v6}, Lp51/j;->F(Ljava/lang/Object;)V

    move-object/from16 p10, v6

    check-cast p10, Ljava/lang/String;

    goto/16 :goto_1

    :pswitch_8
    invoke-static {v6}, Lp51/j;->F(Ljava/lang/Object;)V

    invoke-virtual/range {p0 .. p1}, Lcom/anthropic/claude/connector/auth/c;->D(Ljava/lang/String;)V

    :cond_2
    iget-object v4, v9, Lcom/anthropic/claude/connector/auth/c;->B4:Lp93/d1;

    invoke-virtual {v4}, Lp93/d1;->getValue()Ljava/lang/Object;

    move-result-object v5

    move-object v0, v5

    check-cast v0, Lf52/j;

    if-eqz v0, :cond_3

    invoke-virtual {v0}, Lf52/j;->B38()Ljava/lang/String;

    move-result-object v6

    invoke-static {v6, v11}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_4

    :cond_3
    const/4 v0, 0x0

    :cond_4
    invoke-virtual {v4, v5, v0}, Lp93/d1;->P(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v5, v9, Lcom/anthropic/claude/connector/auth/c;->X:Lp93/d1;

    invoke-virtual {v5}, Lp93/d1;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map;

    invoke-static {v11}, Lk32/cz;->B(Ljava/lang/String;)Lk32/cz;

    move-result-object v4

    invoke-interface {v0, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lf52/s;

    if-eqz v0, :cond_5

    invoke-virtual {v0, v13}, Lf52/s;->L(Ljava/lang/String;)V

    :cond_5
    iget-object v0, v9, Lcom/anthropic/claude/connector/auth/c;->F:Lk08/bk;

    invoke-virtual {v0, v11}, Lk08/bk;->J(Ljava/lang/String;)Ld08/c6;

    move-result-object v4

    iget-object v0, v9, Lcom/anthropic/claude/connector/auth/c;->P:Lg73/b;

    invoke-static {v0}, Lf52/c3;->B(Lg73/b;)Ljava/lang/String;

    move-result-object v15

    const/4 v14, 0x0

    if-eqz p10, :cond_8

    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/connector/auth/c;->X()Z

    move-result v0

    if-eqz v0, :cond_8

    new-instance v14, Lf52/s;

    const/4 v6, 0x1

    if-nez p11, :cond_7

    if-eqz v4, :cond_6

    invoke-static {v4}, Lf04/fs;->BQ(Ld08/c6;)Z

    move-result v0

    if-eq v0, v6, :cond_7

    :cond_6
    const/4 v6, 0x0

    :cond_7
    invoke-direct {v14, v9, v11, v10, v6}, Lf52/s;-><init>(Lcom/anthropic/claude/connector/auth/c;Ljava/lang/String;Lf52/b8;Z)V

    :cond_8
    if-eqz v14, :cond_e

    :cond_9
    invoke-virtual {v5}, Lp93/d1;->getValue()Ljava/lang/Object;

    move-result-object v0

    move-object v6, v0

    check-cast v6, Ljava/util/Map;

    invoke-static {v11}, Lk32/cz;->B(Ljava/lang/String;)Lk32/cz;

    move-result-object v12

    invoke-static {v12, v14}, Lp51/j;->G(Ljava/lang/Object;Ljava/lang/Object;)Lp51/k;

    move-result-object v12

    invoke-static {v6, v12}, Lp52/bk;->BL(Ljava/util/Map;Lp51/k;)Ljava/util/Map;

    move-result-object v6

    invoke-virtual {v5, v0, v6}, Lp93/d1;->P(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_9

    if-eqz v4, :cond_a

    invoke-static {v4}, Lio/sentry/config/b;->B2(Ld08/c6;)Ljava/lang/String;

    move-result-object v19

    if-nez v19, :cond_b

    :cond_a
    const/16 v19, 0x0

    if-eqz p3, :cond_b

    invoke-static/range {p3 .. p3}, Ld08/ck;->B(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v19

    :cond_b
    const/16 v18, 0x0

    if-eqz p5, :cond_c

    invoke-virtual/range {p5 .. p5}, Lf52/b8;->B()Ljava/lang/String;

    move-result-object v18

    :cond_c
    const/16 v20, 0x0

    if-eqz v4, :cond_d

    iget-object v0, v4, Ld08/c6;->J:Ld08/bj;

    if-eqz v0, :cond_d

    invoke-virtual {v0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_d

    sget-object v5, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v0, v5}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v20

    invoke-virtual/range {v20 .. v20}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :cond_d
    new-instance v16, Lc70/p8;

    move-object/from16 v17, v11

    move-object/from16 v21, v15

    const/16 v22, 0x0

    invoke-direct/range {v16 .. v22}, Lc70/p8;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;B)V

    iget-object v0, v9, Lcom/anthropic/claude/connector/auth/c;->B:Lc68/b1;

    move-object/from16 v5, v16

    invoke-static {v0, v5}, Lc68/m;->H(Lc68/b1;Lc70/p;)V

    :cond_e
    const/16 p10, 0x0

    :goto_1
    move-object v5, v9

    move-object v12, v10

    :try_start_7
    iget-object v0, v9, Lcom/anthropic/claude/connector/auth/c;->D:Ld08/bb;

    move-object/from16 p2, v0

    iget-object v6, v9, Lcom/anthropic/claude/connector/auth/c;->G:Lg66/bg;

    iget-object v0, v6, Lg66/bg;->F:Ljava/lang/String;

    move-object/from16 p3, v0

    invoke-static/range {v24 .. v24}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p8

    if-nez v24, :cond_f

    const/16 p8, 0x0

    :cond_f
    xor-int/lit8 p9, v1, 0x1

    iput-object v11, v8, Lf52/b2;->CF:Ljava/lang/String;

    iput-object v3, v8, Lf52/b2;->CG:Landroid/content/Context;

    iput-object v7, v8, Lf52/b2;->CH:Ljava/lang/String;

    move-object/from16 v0, p4

    iput-object v0, v8, Lf52/b2;->CJ:Ljava/lang/String;

    iput-object v10, v8, Lf52/b2;->CK:Lf52/b8;

    move-object/from16 v0, p6

    iput-object v0, v8, Lf52/b2;->CL:Ljava/lang/String;

    move-object/from16 v0, p7

    iput-object v0, v8, Lf52/b2;->CM:Ljava/lang/String;

    move-object/from16 v0, p12

    iput-object v0, v8, Lf52/b2;->CN:Lp69/g;

    move-object/from16 v0, p13

    iput-object v0, v8, Lf52/b2;->CP:Lg74/b1;

    iput-object v2, v8, Lf52/b2;->JX:Lp69/b;

    iput-object v4, v8, Lf52/b2;->JZ:Ld08/c6;

    iput-object v15, v8, Lf52/b2;->K0:Ljava/lang/String;

    iput-object v14, v8, Lf52/b2;->K1:Lf52/s;

    move-object/from16 v0, p10

    iput-object v0, v8, Lf52/b2;->K2:Ljava/lang/String;

    iput-object v9, v8, Lf52/b2;->K3:Ljava/lang/Object;

    iput-object v10, v8, Lf52/b2;->K4:Ljava/lang/Object;

    move/from16 v0, v24

    iput-boolean v0, v8, Lf52/b2;->KB:Z

    move/from16 v0, v23

    iput-boolean v0, v8, Lf52/b2;->KC:Z
    :try_end_7
    .catch Ljava/util/concurrent/CancellationException; {:try_start_7 .. :try_end_7} :catch_19

    :try_start_8
    iput-boolean v1, v8, Lf52/b2;->KD:Z

    move/from16 v0, v28

    iput-boolean v0, v8, Lf52/b2;->KF:Z

    iput-boolean v1, v8, Lf52/b2;->KG:Z
    :try_end_8
    .catch Ljava/util/concurrent/CancellationException; {:try_start_8 .. :try_end_8} :catch_18

    const/4 v0, 0x2

    :try_start_9
    iput-byte v0, v8, Lf52/b2;->KL:B

    move-object/from16 p4, v11

    move-object/from16 p5, v15

    move-object/from16 p11, p15

    invoke-static/range {p2 .. p11}, Ld08/bb;->D(Ld08/bb;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;ZLjava/lang/String;Lp58/f;)Ljava/lang/Object;

    move-result-object v6
    :try_end_9
    .catch Ljava/util/concurrent/CancellationException; {:try_start_9 .. :try_end_9} :catch_17

    move-object/from16 v0, v25

    move v4, v1

    if-eq v6, v0, :cond_1c

    :goto_2
    move-object v15, v6

    :try_start_a
    check-cast v15, Ld27/g;
    :try_end_a
    .catch Ljava/util/concurrent/CancellationException; {:try_start_a .. :try_end_a} :catch_16

    invoke-static {v15}, Lc68/p;->B2(Ld27/g;)I

    move-result v5

    const/4 v0, -0x1

    if-eq v5, v0, :cond_32

    if-eqz v5, :cond_11

    if-eqz v1, :cond_10

    invoke-static {v15}, Lc72/b;->R(Ld27/g;)Lc72/c2;

    move-result-object v8

    const-string v5, "start_error"

    move-object v3, v9

    move-object v4, v11

    const/4 v6, 0x2

    invoke-virtual/range {v3 .. v8}, Lcom/anthropic/claude/connector/auth/c;->BK(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lc72/c2;)V

    :cond_10
    new-instance v0, Lf52/n;

    invoke-direct {v0, v15}, Lf52/n;-><init>(Ld27/g;)V

    return-object v0

    :cond_11
    move-object v5, v15

    check-cast v5, Ld27/f;

    iget-object v12, v5, Ld27/f;->CG:Ljava/lang/Object;

    iget-object v4, v5, Ld27/f;->CG:Ljava/lang/Object;

    move-object/from16 v16, v4

    check-cast v12, Ld08/cx;

    invoke-virtual {v12}, Ld08/cx;->B38()Ljava/lang/String;

    move-result-object v12

    move-object v5, v4

    check-cast v5, Ld08/cx;

    invoke-virtual {v5}, Ld08/cx;->B41()Ljava/lang/String;

    move-result-object v21

    move-object/from16 v17, v4

    check-cast v17, Ld08/cx;

    invoke-virtual/range {v17 .. v17}, Ld08/cx;->B39()Ljava/lang/Boolean;

    move-result-object v4

    sget-object v6, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v4, v6}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_12

    new-instance v0, Lf52/n;

    invoke-direct {v0, v15}, Lf52/n;-><init>(Ld27/g;)V

    return-object v0

    :cond_12
    if-eqz v12, :cond_30

    if-eqz v21, :cond_30

    iget-object v6, v9, Lcom/anthropic/claude/connector/auth/c;->R:Lf52/bn;

    invoke-static {v6}, Lf52/f;->S(Ljava/lang/Object;)I

    move-result v4

    if-eq v4, v0, :cond_2f

    if-eqz v4, :cond_2a

    invoke-static {v12, v13}, Lf52/b3;->G(Ljava/lang/String;Z)Z

    move-result v0

    if-eqz v0, :cond_14

    move-object v0, v6

    check-cast v0, Lf52/bm;

    iget-object v0, v0, Lf52/bm;->C:Lk54/bc_;

    invoke-static {v0, v12}, Lk54/bd;->B(Lk54/bc_;Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_14

    if-eqz v1, :cond_13

    const-string v5, "start_error"

    move-object v3, v9

    move-object v4, v11

    const/4 v6, 0x7

    const/4 v8, 0x0

    const/16 v9, 0x10

    invoke-static/range {v3 .. v9}, Lcom/anthropic/claude/connector/auth/c;->BL(Lcom/anthropic/claude/connector/auth/c;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lc72/c2;I)V

    :cond_13
    new-instance v0, Lf52/n;

    new-instance v1, Ld27/c;

    new-instance v2, Lcom/anthropic/claude/connector/auth/ConnectorSignInPageRefused;

    invoke-direct {v2}, Lcom/anthropic/claude/connector/auth/ConnectorSignInPageRefused;-><init>()V

    invoke-direct {v1, v2}, Ld27/c;-><init>(Ljava/lang/Throwable;)V

    invoke-direct {v0, v1}, Lf52/n;-><init>(Ld27/g;)V

    return-object v0

    :cond_14
    iget-object v0, v9, Lcom/anthropic/claude/connector/auth/c;->M:Lf49/j;

    if-eqz v1, :cond_15

    iget-object v0, v0, Lf49/j;->B:Lg21/k;

    sget-object v4, Lf49/g;->C:Lf49/g;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lf49/g;->Z()Lg21/n;

    move-result-object v4

    invoke-static {v0, v4}, Lg21/p;->C(Lg21/r;Lg21/n;)Z

    move-result v17

    goto :goto_3

    :cond_15
    iget-object v0, v0, Lf49/j;->B:Lg21/k;

    sget-object v4, Lf49/g;->C:Lf49/g;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lf49/g;->Z()Lg21/n;

    move-result-object v4

    invoke-static {v0, v4}, Lg21/p;->N(Lg21/r;Lg21/n;)Z

    move-result v17

    :goto_3
    move v4, v1

    if-eqz v17, :cond_17

    move-object/from16 v18, p0

    move-object/from16 v19, v10

    :try_start_b
    check-cast v6, Lf52/bm;

    iget-object v6, v6, Lf52/bm;->B:Lf52/b6;

    iput-object v11, v8, Lf52/b2;->CF:Ljava/lang/String;

    iput-object v3, v8, Lf52/b2;->CG:Landroid/content/Context;

    iput-object v7, v8, Lf52/b2;->CH:Ljava/lang/String;

    iput-object v13, v8, Lf52/b2;->CJ:Ljava/lang/String;

    iput-object v10, v8, Lf52/b2;->CK:Lf52/b8;

    iput-object v13, v8, Lf52/b2;->CL:Ljava/lang/String;

    iput-object v13, v8, Lf52/b2;->CM:Ljava/lang/String;

    move-object/from16 v0, p12

    iput-object v0, v8, Lf52/b2;->CN:Lp69/g;

    move-object/from16 v0, p13

    iput-object v0, v8, Lf52/b2;->CP:Lg74/b1;

    iput-object v2, v8, Lf52/b2;->JX:Lp69/b;

    iput-object v13, v8, Lf52/b2;->JZ:Ld08/c6;

    iput-object v13, v8, Lf52/b2;->K0:Ljava/lang/String;

    iput-object v14, v8, Lf52/b2;->K1:Lf52/s;

    iput-object v13, v8, Lf52/b2;->K2:Ljava/lang/String;

    iput-object v15, v8, Lf52/b2;->K3:Ljava/lang/Object;

    iput-object v12, v8, Lf52/b2;->K4:Ljava/lang/Object;

    move-object/from16 v0, v21

    iput-object v0, v8, Lf52/b2;->K5:Ljava/lang/String;

    iput-object v9, v8, Lf52/b2;->K6:Ljava/lang/Object;

    iput-object v10, v8, Lf52/b2;->K7:Ljava/lang/Object;

    move/from16 v0, v24

    iput-boolean v0, v8, Lf52/b2;->KB:Z

    move/from16 v0, v23

    iput-boolean v0, v8, Lf52/b2;->KC:Z
    :try_end_b
    .catch Ljava/util/concurrent/CancellationException; {:try_start_b .. :try_end_b} :catch_8

    :try_start_c
    iput-boolean v1, v8, Lf52/b2;->KD:Z
    :try_end_c
    .catch Ljava/util/concurrent/CancellationException; {:try_start_c .. :try_end_c} :catch_7

    move/from16 v0, v28

    :try_start_d
    iput-boolean v0, v8, Lf52/b2;->KF:Z

    move/from16 v0, v17

    iput-boolean v0, v8, Lf52/b2;->KG:Z

    iput-boolean v1, v8, Lf52/b2;->KH:Z

    const/4 v0, 0x5

    iput-byte v0, v8, Lf52/b2;->KL:B

    invoke-interface {v6, v3, v8}, Lf52/b6;->D(Landroid/content/Context;Lp58/f;)Ljava/lang/Object;

    move-result-object v6
    :try_end_d
    .catch Ljava/util/concurrent/CancellationException; {:try_start_d .. :try_end_d} :catch_6

    move-object/from16 v0, v25

    if-eq v6, v0, :cond_1c

    :goto_4
    move-object/from16 v20, v6

    :try_start_e
    check-cast v20, Lf52/b6;
    :try_end_e
    .catch Ljava/util/concurrent/CancellationException; {:try_start_e .. :try_end_e} :catch_5

    goto :goto_6

    :catch_5
    move-exception v16

    goto :goto_5

    :catch_6
    move-exception v16

    goto :goto_5

    :catch_7
    move-exception v16

    goto :goto_5

    :catch_8
    move-exception v16

    :goto_5
    if-eqz v1, :cond_16

    move-object/from16 v0, v18

    move-object/from16 v1, v19

    move-object/from16 v2, v26

    invoke-virtual {v0, v1, v2}, Lcom/anthropic/claude/connector/auth/c;->BH(Lf52/b8;Ljava/lang/String;)V

    :cond_16
    invoke-virtual/range {v18 .. v18}, Lcom/anthropic/claude/connector/auth/c;->X()Z

    throw v16

    :cond_17
    check-cast v6, Lf52/bm;

    iget-object v0, v6, Lf52/bm;->B:Lf52/b6;

    move-object/from16 v20, v0

    :goto_6
    invoke-interface {v2}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_29

    :try_start_f
    iget-object v0, v9, Lcom/anthropic/claude/connector/auth/c;->L:Lf52/bb;

    iput-object v11, v8, Lf52/b2;->CF:Ljava/lang/String;

    iput-object v3, v8, Lf52/b2;->CG:Landroid/content/Context;

    iput-object v7, v8, Lf52/b2;->CH:Ljava/lang/String;

    iput-object v13, v8, Lf52/b2;->CJ:Ljava/lang/String;

    iput-object v10, v8, Lf52/b2;->CK:Lf52/b8;

    iput-object v13, v8, Lf52/b2;->CL:Ljava/lang/String;

    iput-object v13, v8, Lf52/b2;->CM:Ljava/lang/String;

    move-object/from16 v1, p12

    iput-object v1, v8, Lf52/b2;->CN:Lp69/g;

    move-object/from16 v1, p13

    iput-object v1, v8, Lf52/b2;->CP:Lg74/b1;

    iput-object v13, v8, Lf52/b2;->JX:Lp69/b;

    iput-object v13, v8, Lf52/b2;->JZ:Ld08/c6;

    iput-object v13, v8, Lf52/b2;->K0:Ljava/lang/String;

    iput-object v14, v8, Lf52/b2;->K1:Lf52/s;

    iput-object v13, v8, Lf52/b2;->K2:Ljava/lang/String;

    iput-object v15, v8, Lf52/b2;->K3:Ljava/lang/Object;

    iput-object v12, v8, Lf52/b2;->K4:Ljava/lang/Object;

    move-object/from16 v5, v21

    iput-object v5, v8, Lf52/b2;->K5:Ljava/lang/String;

    move-object/from16 v1, v20

    iput-object v1, v8, Lf52/b2;->K6:Ljava/lang/Object;

    iput-object v9, v8, Lf52/b2;->K7:Ljava/lang/Object;

    iput-object v10, v8, Lf52/b2;->K8:Ljava/lang/Object;

    iput-object v5, v8, Lf52/b2;->K9:Ljava/lang/Object;

    move/from16 v1, v24

    iput-boolean v1, v8, Lf52/b2;->KB:Z

    move/from16 v1, v23

    iput-boolean v1, v8, Lf52/b2;->KC:Z
    :try_end_f
    .catch Ljava/util/concurrent/CancellationException; {:try_start_f .. :try_end_f} :catch_14

    :try_start_10
    iput-boolean v4, v8, Lf52/b2;->KD:Z

    move/from16 v1, v28

    iput-boolean v1, v8, Lf52/b2;->KF:Z

    move/from16 v1, v17

    iput-boolean v1, v8, Lf52/b2;->KG:Z

    iput-boolean v4, v8, Lf52/b2;->KH:Z

    const/4 v1, 0x6

    iput-byte v1, v8, Lf52/b2;->KL:B
    :try_end_10
    .catch Ljava/util/concurrent/CancellationException; {:try_start_10 .. :try_end_10} :catch_13

    :try_start_11
    invoke-static/range {v21 .. v21}, Lg18/g;->B(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    iget-object v2, v0, Lf52/bb;->C:Lp90/b4;

    new-instance v1, Ld95/d;

    invoke-direct {v1, v0, v4, v6}, Ld95/d;-><init>(Lf52/bb;ZLjava/lang/String;)V

    invoke-static {v2, v1, v8}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v6, v25

    if-eq v0, v6, :cond_18

    sget-object v0, Lp51/b2;->B:Lp51/b2;
    :try_end_11
    .catch Ljava/util/concurrent/CancellationException; {:try_start_11 .. :try_end_11} :catch_12

    :cond_18
    move-object v1, v9

    move-object v2, v5

    move/from16 v16, v4

    move-object/from16 v18, v10

    if-eq v0, v6, :cond_1c

    :goto_7
    if-eqz v16, :cond_1a

    :try_start_12
    sget-object v19, Lc72/h;->LQ:Lc72/h;
    :try_end_12
    .catch Ljava/util/concurrent/CancellationException; {:try_start_12 .. :try_end_12} :catch_c

    const/4 v5, 0x0

    if-eqz v18, :cond_19

    :try_start_13
    invoke-virtual/range {v18 .. v18}, Lf52/b8;->B()Ljava/lang/String;

    move-result-object v5
    :try_end_13
    .catch Ljava/util/concurrent/CancellationException; {:try_start_13 .. :try_end_13} :catch_9

    goto :goto_8

    :catch_9
    move-exception v16

    goto/16 :goto_11

    :cond_19
    :goto_8
    :try_start_14
    iput-object v11, v8, Lf52/b2;->CF:Ljava/lang/String;

    iput-object v3, v8, Lf52/b2;->CG:Landroid/content/Context;

    iput-object v7, v8, Lf52/b2;->CH:Ljava/lang/String;

    iput-object v13, v8, Lf52/b2;->CJ:Ljava/lang/String;

    iput-object v13, v8, Lf52/b2;->CK:Lf52/b8;

    iput-object v13, v8, Lf52/b2;->CL:Ljava/lang/String;

    iput-object v13, v8, Lf52/b2;->CM:Ljava/lang/String;

    move-object/from16 v0, p12

    iput-object v0, v8, Lf52/b2;->CN:Lp69/g;

    move-object/from16 v0, p13

    iput-object v0, v8, Lf52/b2;->CP:Lg74/b1;

    iput-object v13, v8, Lf52/b2;->JX:Lp69/b;

    iput-object v13, v8, Lf52/b2;->JZ:Ld08/c6;

    iput-object v13, v8, Lf52/b2;->K0:Ljava/lang/String;

    iput-object v14, v8, Lf52/b2;->K1:Lf52/s;

    iput-object v13, v8, Lf52/b2;->K2:Ljava/lang/String;

    iput-object v15, v8, Lf52/b2;->K3:Ljava/lang/Object;

    iput-object v12, v8, Lf52/b2;->K4:Ljava/lang/Object;

    iput-object v2, v8, Lf52/b2;->K5:Ljava/lang/String;

    move-object/from16 v0, v20

    iput-object v0, v8, Lf52/b2;->K6:Ljava/lang/Object;

    iput-object v1, v8, Lf52/b2;->K7:Ljava/lang/Object;

    iput-object v10, v8, Lf52/b2;->K8:Ljava/lang/Object;

    move-object/from16 v0, v21

    iput-object v0, v8, Lf52/b2;->K9:Ljava/lang/Object;

    move/from16 v0, v24

    iput-boolean v0, v8, Lf52/b2;->KB:Z

    move/from16 v0, v23

    iput-boolean v0, v8, Lf52/b2;->KC:Z

    move/from16 v0, v16

    iput-boolean v0, v8, Lf52/b2;->KD:Z

    move/from16 v0, v28

    iput-boolean v0, v8, Lf52/b2;->KF:Z

    move/from16 v0, v17

    iput-boolean v0, v8, Lf52/b2;->KG:Z
    :try_end_14
    .catch Ljava/util/concurrent/CancellationException; {:try_start_14 .. :try_end_14} :catch_c

    :try_start_15
    iput-boolean v4, v8, Lf52/b2;->KH:Z

    const/4 v0, 0x7

    iput-byte v0, v8, Lf52/b2;->KL:B
    :try_end_15
    .catch Ljava/util/concurrent/CancellationException; {:try_start_15 .. :try_end_15} :catch_b

    move-object/from16 v0, v19

    move-object/from16 v6, v27

    :try_start_16
    invoke-virtual {v6, v2, v0, v5, v8}, Lf52/c2;->C(Ljava/lang/String;Lc72/h;Ljava/lang/String;Lp58/f;)Ljava/lang/Object;

    move-result-object v0
    :try_end_16
    .catch Ljava/util/concurrent/CancellationException; {:try_start_16 .. :try_end_16} :catch_a

    move-object/from16 v5, v25

    if-ne v0, v5, :cond_1a

    goto/16 :goto_a

    :catch_a
    move-exception v16

    goto/16 :goto_11

    :catch_b
    move-exception v16

    goto/16 :goto_11

    :catch_c
    move-exception v16

    goto/16 :goto_11

    :cond_1a
    :goto_9
    move-object/from16 v0, v20

    move-object/from16 v5, v21

    const/16 v6, 0x8

    if-eqz v23, :cond_1b

    :try_start_17
    iput-object v11, v8, Lf52/b2;->CF:Ljava/lang/String;

    iput-object v3, v8, Lf52/b2;->CG:Landroid/content/Context;

    iput-object v7, v8, Lf52/b2;->CH:Ljava/lang/String;

    iput-object v13, v8, Lf52/b2;->CJ:Ljava/lang/String;

    iput-object v13, v8, Lf52/b2;->CK:Lf52/b8;

    iput-object v13, v8, Lf52/b2;->CL:Ljava/lang/String;

    iput-object v13, v8, Lf52/b2;->CM:Ljava/lang/String;

    iput-object v13, v8, Lf52/b2;->CN:Lp69/g;

    iput-object v13, v8, Lf52/b2;->CP:Lg74/b1;

    iput-object v13, v8, Lf52/b2;->JX:Lp69/b;

    iput-object v13, v8, Lf52/b2;->JZ:Ld08/c6;

    iput-object v13, v8, Lf52/b2;->K0:Ljava/lang/String;

    iput-object v14, v8, Lf52/b2;->K1:Lf52/s;

    iput-object v13, v8, Lf52/b2;->K2:Ljava/lang/String;

    iput-object v15, v8, Lf52/b2;->K3:Ljava/lang/Object;

    iput-object v12, v8, Lf52/b2;->K4:Ljava/lang/Object;

    iput-object v2, v8, Lf52/b2;->K5:Ljava/lang/String;

    iput-object v0, v8, Lf52/b2;->K6:Ljava/lang/Object;

    iput-object v1, v8, Lf52/b2;->K7:Ljava/lang/Object;

    iput-object v10, v8, Lf52/b2;->K8:Ljava/lang/Object;

    iput-object v5, v8, Lf52/b2;->K9:Ljava/lang/Object;

    move/from16 v0, v24

    iput-boolean v0, v8, Lf52/b2;->KB:Z

    move/from16 v0, v23

    iput-boolean v0, v8, Lf52/b2;->KC:Z

    move/from16 v0, v16

    iput-boolean v0, v8, Lf52/b2;->KD:Z

    move/from16 v0, v28

    iput-boolean v0, v8, Lf52/b2;->KF:Z

    move/from16 v0, v17

    iput-boolean v0, v8, Lf52/b2;->KG:Z
    :try_end_17
    .catch Ljava/util/concurrent/CancellationException; {:try_start_17 .. :try_end_17} :catch_e

    :try_start_18
    iput-boolean v4, v8, Lf52/b2;->KH:Z

    iput-byte v6, v8, Lf52/b2;->KL:B

    new-instance p6, Ld98/d28;
    :try_end_18
    .catch Ljava/util/concurrent/CancellationException; {:try_start_18 .. :try_end_18} :catch_d

    move-object/from16 v0, p6

    const/4 v6, 0x2

    :try_start_19
    invoke-direct {v0, v9, v8, v6}, Ld98/d28;-><init>(Ljava/lang/Object;Lp58/f;B)V

    move-object/from16 p1, v11

    move-object/from16 p2, v2

    move/from16 p3, v28

    move-object/from16 p4, p12

    move-object/from16 p5, p13

    invoke-virtual/range {p0 .. p6}, Lcom/anthropic/claude/connector/auth/c;->B4(Ljava/lang/String;Ljava/lang/String;ZLp69/g;Lg74/b1;Ld98/d28;)Ljava/lang/Object;

    move-result-object v0
    :try_end_19
    .catch Ljava/util/concurrent/CancellationException; {:try_start_19 .. :try_end_19} :catch_e

    move-object/from16 v1, v25

    if-ne v0, v1, :cond_1d

    goto :goto_a

    :catch_d
    move-exception v16

    goto/16 :goto_11

    :catch_e
    move-exception v16

    goto/16 :goto_11

    :cond_1b
    if-eqz v16, :cond_1d

    :try_start_1a
    iput-object v11, v8, Lf52/b2;->CF:Ljava/lang/String;

    iput-object v3, v8, Lf52/b2;->CG:Landroid/content/Context;

    iput-object v7, v8, Lf52/b2;->CH:Ljava/lang/String;

    iput-object v13, v8, Lf52/b2;->CJ:Ljava/lang/String;

    iput-object v13, v8, Lf52/b2;->CK:Lf52/b8;

    iput-object v13, v8, Lf52/b2;->CL:Ljava/lang/String;

    iput-object v13, v8, Lf52/b2;->CM:Ljava/lang/String;

    iput-object v13, v8, Lf52/b2;->CN:Lp69/g;

    iput-object v13, v8, Lf52/b2;->CP:Lg74/b1;

    iput-object v13, v8, Lf52/b2;->JX:Lp69/b;

    iput-object v13, v8, Lf52/b2;->JZ:Ld08/c6;

    iput-object v13, v8, Lf52/b2;->K0:Ljava/lang/String;

    iput-object v14, v8, Lf52/b2;->K1:Lf52/s;

    iput-object v13, v8, Lf52/b2;->K2:Ljava/lang/String;

    iput-object v15, v8, Lf52/b2;->K3:Ljava/lang/Object;

    iput-object v12, v8, Lf52/b2;->K4:Ljava/lang/Object;

    iput-object v2, v8, Lf52/b2;->K5:Ljava/lang/String;

    iput-object v0, v8, Lf52/b2;->K6:Ljava/lang/Object;

    iput-object v1, v8, Lf52/b2;->K7:Ljava/lang/Object;

    iput-object v10, v8, Lf52/b2;->K8:Ljava/lang/Object;

    iput-object v5, v8, Lf52/b2;->K9:Ljava/lang/Object;

    move/from16 v0, v24

    iput-boolean v0, v8, Lf52/b2;->KB:Z

    move/from16 v0, v23

    iput-boolean v0, v8, Lf52/b2;->KC:Z

    move/from16 v0, v16

    iput-boolean v0, v8, Lf52/b2;->KD:Z

    move/from16 v0, v28

    iput-boolean v0, v8, Lf52/b2;->KF:Z

    move/from16 v0, v17

    iput-boolean v0, v8, Lf52/b2;->KG:Z
    :try_end_1a
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1a .. :try_end_1a} :catch_10

    :try_start_1b
    iput-boolean v4, v8, Lf52/b2;->KH:Z

    const/16 v0, 0x9

    iput-byte v0, v8, Lf52/b2;->KL:B

    new-instance v0, Lf41/d2;

    invoke-direct {v0, v9, v8, v6}, Lf41/d2;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {v9, v11, v2, v0}, Lcom/anthropic/claude/connector/auth/c;->B6(Ljava/lang/String;Ljava/lang/String;Lf41/d2;)Ljava/lang/Object;

    move-result-object v0
    :try_end_1b
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1b .. :try_end_1b} :catch_f

    move-object/from16 v1, v25

    if-ne v0, v1, :cond_1d

    :cond_1c
    :goto_a
    return-object v25

    :catch_f
    move-exception v16

    goto/16 :goto_11

    :catch_10
    move-exception v16

    goto/16 :goto_11

    :cond_1d
    :goto_b
    move/from16 v0, v16

    invoke-static {v12, v0}, Lf52/b3;->G(Ljava/lang/String;Z)Z

    move-result v17

    if-eqz v17, :cond_21

    move-object/from16 v0, v20

    if-eqz v16, :cond_1e

    :try_start_1c
    invoke-interface {v0, v3, v12}, Lf52/b6;->C(Landroid/content/Context;Ljava/lang/String;)Z

    move-result v0
    :try_end_1c
    .catch Ljava/lang/Exception; {:try_start_1c .. :try_end_1c} :catch_11

    goto :goto_d

    :catch_11
    move-exception v0

    goto :goto_c

    :cond_1e
    :try_start_1d
    invoke-interface {v0, v3, v12}, Lf52/b6;->B(Landroid/content/Context;Ljava/lang/String;)Z

    move-result v0
    :try_end_1d
    .catch Ljava/lang/Exception; {:try_start_1d .. :try_end_1d} :catch_11

    goto :goto_d

    :goto_c
    if-eqz v16, :cond_1f

    new-instance v3, Lcom/anthropic/claude/core/telemetry/SilentException;

    invoke-static {v0}, Li3/b;->B4(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "MCP auth launcher threw: "

    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v3, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    const-string v0, "ConnectorAuthHandler"

    const-string v1, "MCP auth launcher threw"

    filled-new-array {v0, v1}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lp52/v;->T([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    sget-object v1, Lg59/z;->CG:Lg59/z;

    const/4 v4, 0x2

    invoke-static {v3, v1, v0, v4}, Lcom/anthropic/claude/core/telemetry/SilentException;->B(Lcom/anthropic/claude/core/telemetry/SilentException;Lg59/z;Ljava/util/List;I)V

    :cond_1f
    const/4 v0, 0x0

    :goto_d
    if-eqz v0, :cond_21

    if-eqz v14, :cond_20

    invoke-virtual {v14, v2}, Lf52/s;->L(Ljava/lang/String;)V

    :cond_20
    new-instance v0, Lf52/n;

    invoke-direct {v0, v15}, Lf52/n;-><init>(Ld27/g;)V

    return-object v0

    :cond_21
    if-eqz v16, :cond_23

    sget-object v8, Lf52/b3;->H:Lc72/bv;

    if-nez v17, :cond_22

    const/4 v8, 0x0

    :cond_22
    const-string v5, "start_error"

    move-object v3, v9

    move-object v4, v11

    const/4 v6, 0x2

    invoke-virtual/range {v3 .. v8}, Lcom/anthropic/claude/connector/auth/c;->BK(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lc72/c2;)V

    :cond_23
    move-object/from16 v3, v27

    if-eqz v23, :cond_24

    iget-object v0, v9, Lcom/anthropic/claude/connector/auth/c;->B5:Lb06/f;

    if-eqz v0, :cond_25

    iput-object v13, v9, Lcom/anthropic/claude/connector/auth/c;->B5:Lb06/f;

    iget-object v1, v9, Lcom/anthropic/claude/connector/auth/c;->K:Lf52/b7;

    invoke-virtual {v1}, Lf52/b7;->B()V

    invoke-virtual {v0}, Lb06/f;->B6()Lf52/c0;

    move-result-object v0

    invoke-virtual {v0}, Lf52/c0;->B40()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v3, v0}, Lf52/c2;->B(Ljava/lang/String;)V

    goto :goto_e

    :cond_24
    invoke-virtual {v3, v2}, Lf52/c2;->B(Ljava/lang/String;)V

    :cond_25
    :goto_e
    new-instance v3, Lf52/n;

    new-instance v4, Ld27/c;

    if-eqz v17, :cond_26

    if-eqz v16, :cond_26

    new-instance v0, Lcom/anthropic/claude/connector/auth/ConnectorSignInPageNotOpened;

    invoke-direct {v0}, Lcom/anthropic/claude/connector/auth/ConnectorSignInPageNotOpened;-><init>()V

    goto :goto_f

    :cond_26
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Refused to launch MCP auth URL"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    :goto_f
    invoke-direct {v4, v0}, Ld27/c;-><init>(Ljava/lang/Throwable;)V

    invoke-direct {v3, v4}, Lf52/n;-><init>(Ld27/g;)V

    return-object v3

    :catch_12
    move-exception v16

    :goto_10
    move-object v1, v9

    goto :goto_11

    :catch_13
    move-exception v16

    goto :goto_10

    :catch_14
    move-exception v16

    goto :goto_10

    :goto_11
    if-eqz v4, :cond_27

    move-object/from16 v0, v26

    invoke-virtual {v1, v10, v0}, Lcom/anthropic/claude/connector/auth/c;->BH(Lf52/b8;Ljava/lang/String;)V

    :cond_27
    invoke-virtual {v1}, Lcom/anthropic/claude/connector/auth/c;->X()Z

    move-result v0

    if-eqz v0, :cond_28

    if-eqz v21, :cond_28

    iget-object v0, v1, Lcom/anthropic/claude/connector/auth/c;->V:Lf52/c2;

    move-object/from16 v1, v21

    invoke-virtual {v0, v1}, Lf52/c2;->B(Ljava/lang/String;)V

    :cond_28
    throw v16

    :cond_29
    new-instance v0, Lcom/anthropic/claude/connector/auth/McpAuthException$Cancelled;

    invoke-direct {v0}, Lcom/anthropic/claude/connector/auth/McpAuthException$Cancelled;-><init>()V

    throw v0

    :cond_2a
    if-eqz p10, :cond_2b

    check-cast v16, Ld08/cx;

    invoke-virtual/range {v16 .. v16}, Ld08/cx;->B40()Z

    move-result v0

    if-eqz v0, :cond_2b

    invoke-static {v12, v13}, Lf52/b3;->G(Ljava/lang/String;Z)Z

    move-result v0

    if-eqz v0, :cond_2b

    :try_start_1e
    invoke-static {v12}, Lio/sentry/util/k;->B3(Ljava/lang/String;)Lg65/c;

    move-result-object v0
    :try_end_1e
    .catchall {:try_start_1e .. :try_end_1e} :catchall_0

    goto :goto_12

    :catchall_0
    move-exception v0

    invoke-static {v0}, Lp51/j;->B(Ljava/lang/Throwable;)Lp51/l;

    move-result-object v0

    :goto_12
    instance-of v0, v0, Lp51/l;

    if-eqz v0, :cond_2c

    :cond_2b
    const/4 v12, 0x0

    :cond_2c
    if-eqz v12, :cond_2e

    :try_start_1f
    invoke-static {v6}, Lq68/c;->M(Ljava/lang/Object;)V

    throw v13
    :try_end_1f
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1f .. :try_end_1f} :catch_15

    :catch_15
    move-exception v0

    move-object v3, v9

    :goto_13
    if-eqz v1, :cond_2d

    move-object/from16 v1, v26

    invoke-virtual {v3, v10, v1}, Lcom/anthropic/claude/connector/auth/c;->BH(Lf52/b8;Ljava/lang/String;)V

    :cond_2d
    invoke-virtual {v3}, Lcom/anthropic/claude/connector/auth/c;->X()Z

    throw v0

    :cond_2e
    invoke-static {v6}, Lq68/c;->M(Ljava/lang/Object;)V

    throw v13

    :cond_2f
    invoke-static {}, Lo80/k;->X()V

    return-object v13

    :cond_30
    if-eqz v1, :cond_31

    const-string v5, "start_error"

    move-object v3, v9

    move-object v4, v11

    const/4 v6, 0x2

    const/4 v8, 0x0

    invoke-virtual/range {v3 .. v8}, Lcom/anthropic/claude/connector/auth/c;->BK(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lc72/c2;)V

    :cond_31
    new-instance v0, Lf52/n;

    invoke-direct {v0, v15}, Lf52/n;-><init>(Ld27/g;)V

    return-object v0

    :cond_32
    invoke-static {}, Lo80/k;->X()V

    return-object v13

    :catch_16
    move-exception v16

    goto :goto_15

    :catch_17
    move-exception v16

    :goto_14
    move v4, v1

    goto :goto_15

    :catch_18
    move-exception v16

    goto :goto_14

    :catch_19
    move-exception v16

    goto :goto_14

    :goto_15
    if-eqz v4, :cond_33

    move-object/from16 v0, v26

    invoke-virtual {v5, v12, v0}, Lcom/anthropic/claude/connector/auth/c;->BH(Lf52/b8;Ljava/lang/String;)V

    :cond_33
    invoke-virtual {v5}, Lcom/anthropic/claude/connector/auth/c;->X()Z

    throw v16

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final BF()V
    .locals 4

    iget-object v3, p0, Lcom/anthropic/claude/connector/auth/c;->B5:Lb06/f;

    const/4 v1, 0x0

    if-eqz v3, :cond_1

    invoke-virtual {p0}, Lcom/anthropic/claude/connector/auth/c;->B0()Z

    move-result v0

    if-nez v0, :cond_0

    const/4 v3, 0x0

    :cond_0
    if-eqz v3, :cond_1

    new-instance v1, Lk09/c2;

    invoke-virtual {v3}, Lb06/f;->B6()Lf52/c0;

    move-result-object v0

    invoke-virtual {v0}, Lf52/c0;->B38()Ljava/lang/String;

    move-result-object v0

    const/4 v2, 0x0

    invoke-direct {v1, v0, v2}, Lk09/c2;-><init>(Ljava/lang/String;I)V

    :cond_1
    iget-object p0, p0, Lcom/anthropic/claude/connector/auth/c;->Z:Lp93/d1;

    invoke-virtual {p0, v1}, Lp93/d1;->Q(Ljava/lang/Object;)V

    return-void
.end method

.method public final BG(Ljava/lang/String;)Lf52/s;
    .locals 2

    iget-object p0, p0, Lcom/anthropic/claude/connector/auth/c;->X:Lp93/d1;

    invoke-virtual {p0}, Lp93/d1;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map;

    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    move-object v0, v1

    check-cast v0, Lf52/s;

    invoke-virtual {v0}, Lf52/s;->G()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, p1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    :cond_1
    check-cast v1, Lf52/s;

    const/4 v0, 0x0

    if-eqz v1, :cond_2

    invoke-virtual {v1, v0}, Lf52/s;->L(Ljava/lang/String;)V

    return-object v1

    :cond_2
    return-object v0
.end method

.method public final BH(Lf52/b8;Ljava/lang/String;)V
    .locals 7

    iget-object v0, p0, Lcom/anthropic/claude/connector/auth/c;->H:Lg12/z;

    invoke-static {v0}, Lp90/b9;->BC(Lp90/b8;)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/anthropic/claude/connector/auth/c;->C:Lc72/bb;

    sget-object v1, Lc72/h;->LQ:Lc72/h;

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/16 v6, 0x1e

    invoke-static/range {v0 .. v6}, Lc72/bb;->G(Lc72/bb;Lc72/h;Lc72/bn;Lp90/b8;Lp80/t;Lc72/s;I)Lc72/bf;

    move-result-object v3

    const/4 v0, 0x0

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Lf52/b8;->B()Ljava/lang/String;

    move-result-object v0

    :cond_0
    invoke-virtual {v3, v0}, Lc72/bf;->P(Ljava/lang/String;)V

    new-instance v0, Lc72/bt;

    invoke-direct {v0, p2}, Lc72/bt;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v0}, Lc72/bf;->M(Lc72/c2;)V

    :cond_1
    return-void
.end method

.method public final BJ(Ljava/lang/String;ZLd71/l;)Ljava/lang/Object;
    .locals 5

    iget-object v3, p3, Ld71/l;->CH:Ljava/lang/Object;

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p3, Ld71/l;->CJ:Z

    const/4 v2, 0x1

    if-eqz v0, :cond_0

    iget-boolean p2, p3, Ld71/l;->CG:Z

    iget-object p1, p3, Ld71/l;->CK:Ljava/lang/Object;

    check-cast p1, Ljava/lang/String;

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lcom/anthropic/claude/connector/auth/c;->S:Ld08/bq;

    const/4 v1, 0x0

    invoke-virtual {v0, p1, v1}, Ld08/bq;->B(Ljava/lang/String;Z)V

    xor-int/lit8 v3, p2, 0x1

    iput-object p1, p3, Ld71/l;->CK:Ljava/lang/Object;

    iput-boolean p2, p3, Ld71/l;->CG:Z

    iput-boolean v2, p3, Ld71/l;->CJ:Z

    new-instance v0, Ld38/k;

    iget-object v1, p0, Lcom/anthropic/claude/connector/auth/c;->F:Lk08/bk;

    const/4 v4, 0x3

    invoke-direct {v0, v1, p3, v4}, Ld38/k;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {v1, v3, v0}, Lk08/bk;->B1(ZLd38/k;)Ljava/lang/Object;

    move-result-object v3

    sget-object v0, Lp59/b;->CF:Lp59/b;

    if-ne v3, v0, :cond_1

    return-object v0

    :cond_1
    :goto_0
    move-object v0, v3

    check-cast v0, Lp90/c7;

    new-instance v1, Lf44/q2;

    invoke-direct {v1, p0, p1, p2, v2}, Lf44/q2;-><init>(Ljava/lang/Object;Ljava/lang/Object;ZB)V

    invoke-interface {v0, v1}, Lp90/c7;->BM(Lp69/g;)Lp90/bp;

    return-object v3
.end method

.method public final BK(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lc72/c2;)V
    .locals 10

    .line 1
    iget-object v8, p0, Lcom/anthropic/claude/connector/auth/c;->H:Lg12/z;

    .line 2
    .line 3
    invoke-static {v8}, Lp90/b9;->BC(Lp90/b8;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/anthropic/claude/connector/auth/c;->F:Lk08/bk;

    .line 11
    .line 12
    invoke-virtual {v0, p1}, Lk08/bk;->J(Ljava/lang/String;)Ld08/c6;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    new-instance v9, Lc70/cf;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-static {v0}, Lio/sentry/config/b;->B2(Ld08/c6;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    if-nez v3, :cond_2

    .line 25
    .line 26
    :cond_1
    const/4 v3, 0x0

    .line 27
    if-eqz p4, :cond_2

    .line 28
    .line 29
    invoke-static {p4}, Ld08/ck;->B(Ljava/lang/String;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    :cond_2
    move-object v0, v9

    .line 34
    move-object v1, p2

    .line 35
    move-object v2, p1

    .line 36
    move v4, p3

    .line 37
    const/4 v5, 0x3

    .line 38
    invoke-direct/range {v0 .. v5}, Lc70/cf;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IB)V

    .line 39
    .line 40
    .line 41
    iget-object v0, p0, Lcom/anthropic/claude/connector/auth/c;->B:Lc68/b1;

    .line 42
    .line 43
    invoke-static {v0, v9}, Lc68/m;->H(Lc68/b1;Lc70/p;)V

    .line 44
    .line 45
    .line 46
    iget-object v0, p0, Lcom/anthropic/claude/connector/auth/c;->X:Lp93/d1;

    .line 47
    .line 48
    invoke-virtual {v0}, Lp93/d1;->getValue()Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    check-cast v0, Ljava/util/Map;

    .line 53
    .line 54
    new-instance v1, Lk32/cz;

    .line 55
    .line 56
    invoke-direct {v1, p1}, Lk32/cz;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object p4

    .line 63
    check-cast p4, Lf52/s;

    .line 64
    .line 65
    iget-object v0, p0, Lcom/anthropic/claude/connector/auth/c;->C:Lc72/bb;

    .line 66
    .line 67
    sget-object v1, Lc72/h;->LQ:Lc72/h;

    .line 68
    .line 69
    const/4 v2, 0x0

    .line 70
    const/4 v3, 0x0

    .line 71
    const/4 v4, 0x0

    .line 72
    const/4 v5, 0x0

    .line 73
    const/16 v6, 0x1e

    .line 74
    .line 75
    invoke-static/range {v0 .. v6}, Lc72/bb;->G(Lc72/bb;Lc72/h;Lc72/bn;Lp90/b8;Lp80/t;Lc72/s;I)Lc72/bf;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    if-eqz p4, :cond_3

    .line 80
    .line 81
    invoke-virtual {p4}, Lf52/s;->B()Lf52/b8;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    if-eqz v0, :cond_5

    .line 86
    .line 87
    invoke-virtual {v0}, Lf52/b8;->B()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    goto :goto_0

    .line 92
    :cond_3
    iget-object v3, p0, Lcom/anthropic/claude/connector/auth/c;->B8:Lp51/k;

    .line 93
    .line 94
    if-eqz v3, :cond_5

    .line 95
    .line 96
    iget-object v0, v3, Lp51/k;->CF:Ljava/lang/Object;

    .line 97
    .line 98
    check-cast v0, Lk32/cz;

    .line 99
    .line 100
    iget-object v0, v0, Lk32/cz;->B:Ljava/lang/String;

    .line 101
    .line 102
    invoke-static {v0, p1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 103
    .line 104
    .line 105
    move-result p1

    .line 106
    if-nez p1, :cond_4

    .line 107
    .line 108
    const/4 v3, 0x0

    .line 109
    :cond_4
    if-eqz v3, :cond_5

    .line 110
    .line 111
    iget-object v2, v3, Lp51/k;->CG:Ljava/lang/Object;

    .line 112
    .line 113
    check-cast v2, Ljava/lang/String;

    .line 114
    .line 115
    :cond_5
    :goto_0
    invoke-virtual {v1, v2}, Lc72/bf;->P(Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    sget-object v4, Lf52/b3;->B:Lc72/bt;

    .line 119
    .line 120
    invoke-static {p5, v4}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 121
    .line 122
    .line 123
    move-result v0

    .line 124
    const/4 v6, 0x0

    .line 125
    const/4 v7, 0x3

    .line 126
    if-eqz v0, :cond_8

    .line 127
    .line 128
    if-eqz p4, :cond_8

    .line 129
    .line 130
    invoke-virtual {p4}, Lf52/s;->J()Z

    .line 131
    .line 132
    .line 133
    move-result v0

    .line 134
    if-eqz v0, :cond_6

    .line 135
    .line 136
    sget-object v4, Lf52/b3;->C:Lc72/bt;

    .line 137
    .line 138
    :cond_6
    invoke-virtual {p4}, Lf52/s;->H()Z

    .line 139
    .line 140
    .line 141
    move-result v0

    .line 142
    if-nez v0, :cond_7

    .line 143
    .line 144
    invoke-virtual {v1, v4}, Lc72/bf;->M(Lc72/c2;)V

    .line 145
    .line 146
    .line 147
    return-void

    .line 148
    :cond_7
    new-instance v9, Lf29/g;

    .line 149
    .line 150
    move-object v0, v9

    .line 151
    move-object v2, p0

    .line 152
    move-object v3, p4

    .line 153
    const/16 v5, 0x12

    .line 154
    .line 155
    invoke-direct/range {v0 .. v5}, Lf29/g;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 156
    .line 157
    .line 158
    invoke-static {v8, v6, v6, v9, v7}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    .line 159
    .line 160
    .line 161
    return-void

    .line 162
    :cond_8
    if-nez p5, :cond_e

    .line 163
    .line 164
    const-string v0, "success"

    .line 165
    .line 166
    invoke-virtual {p2, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 167
    .line 168
    .line 169
    move-result v0

    .line 170
    if-eqz v0, :cond_9

    .line 171
    .line 172
    sget-object p5, Lc72/c1;->CH:Lc72/c1;

    .line 173
    .line 174
    goto :goto_2

    .line 175
    :cond_9
    const-string v0, "cancelled"

    .line 176
    .line 177
    invoke-virtual {p2, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 178
    .line 179
    .line 180
    move-result p2

    .line 181
    if-eqz p2, :cond_a

    .line 182
    .line 183
    sget-object p5, Lc72/bs;->CH:Lc72/bs;

    .line 184
    .line 185
    goto :goto_2

    .line 186
    :cond_a
    new-instance p5, Lc72/bv;

    .line 187
    .line 188
    if-eqz p3, :cond_c

    .line 189
    .line 190
    invoke-static {p3}, Ld2/fn;->X(I)I

    .line 191
    .line 192
    .line 193
    move-result v0

    .line 194
    if-eq v0, v7, :cond_b

    .line 195
    .line 196
    const/4 v2, 0x5

    .line 197
    if-ne v0, v2, :cond_c

    .line 198
    .line 199
    const-string v0, "api_error"

    .line 200
    .line 201
    goto :goto_1

    .line 202
    :cond_b
    const-string v0, "provider_error"

    .line 203
    .line 204
    goto :goto_1

    .line 205
    :cond_c
    const/4 v0, 0x0

    .line 206
    :goto_1
    const/4 v2, 0x0

    .line 207
    if-eqz p3, :cond_d

    .line 208
    .line 209
    invoke-static {p3}, Lc70/nc;->B(I)Ljava/lang/String;

    .line 210
    .line 211
    .line 212
    move-result-object v2

    .line 213
    :cond_d
    const/16 v3, 0xc

    .line 214
    .line 215
    invoke-direct {p5, v3, v0, v5, v2}, Lc72/bv;-><init>(ILjava/lang/String;ZLjava/lang/String;)V

    .line 216
    .line 217
    .line 218
    :cond_e
    :goto_2
    invoke-virtual {v1, p5}, Lc72/bf;->M(Lc72/c2;)V

    .line 219
    .line 220
    .line 221
    return-void
.end method

.method public final BM(Lb06/f;)V
    .locals 3

    iget-object v0, p0, Lcom/anthropic/claude/connector/auth/c;->X:Lp93/d1;

    invoke-virtual {v0}, Lp93/d1;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map;

    invoke-virtual {p1}, Lb06/f;->B6()Lf52/c0;

    move-result-object p1

    invoke-virtual {p1}, Lf52/c0;->B38()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Lk32/cz;

    invoke-direct {v2, v1}, Lk32/cz;-><init>(Ljava/lang/String;)V

    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lf52/s;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lf52/s;->B()Lf52/b8;

    move-result-object v1

    :cond_0
    const-string v0, "started_again"

    invoke-virtual {p0, v1, v0}, Lcom/anthropic/claude/connector/auth/c;->BH(Lf52/b8;Ljava/lang/String;)V

    return-void
.end method

.method public final BN(Le92/gs;)Ljava/lang/Object;
    .locals 3

    iget-object v0, p1, Le92/gs;->CG:Ljava/lang/Object;

    invoke-static {v0}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p1, Le92/gs;->CH:Z

    if-nez v0, :cond_0

    iget-object p0, p0, Lcom/anthropic/claude/connector/auth/c;->BD:Lf52/c0;

    if-eqz p0, :cond_0

    invoke-static {}, Lf52/b3;->B()J

    move-result-wide v0

    const/4 v2, 0x1

    iput-boolean v2, p1, Le92/gs;->CH:Z

    invoke-static {v0, v1, p1}, Lp90/b9;->W(JLp58/f;)Ljava/lang/Object;

    move-result-object v0

    sget-object v1, Lp59/b;->CF:Lp59/b;

    if-ne v0, v1, :cond_0

    return-object v1

    :cond_0
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method

.method public final D(Ljava/lang/String;)V
    .locals 6

    :cond_0
    iget-object v4, p0, Lcom/anthropic/claude/connector/auth/c;->B2:Lp93/d1;

    invoke-virtual {v4}, Lp93/d1;->getValue()Ljava/lang/Object;

    move-result-object v5

    move-object v0, v5

    check-cast v0, Lk32/cz;

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    iget-object v1, v0, Lk32/cz;->B:Ljava/lang/String;

    :cond_1
    const/4 v2, 0x0

    if-eqz v1, :cond_3

    new-instance v3, Lk32/cz;

    invoke-direct {v3, v1}, Lk32/cz;-><init>(Ljava/lang/String;)V

    iget-object v0, v3, Lk32/cz;->B:Ljava/lang/String;

    invoke-static {v0, p1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    const/4 v3, 0x0

    :cond_2
    if-eqz v3, :cond_3

    iget-object v2, v3, Lk32/cz;->B:Ljava/lang/String;

    :cond_3
    const/4 v0, 0x0

    if-eqz v2, :cond_4

    new-instance v0, Lk32/cz;

    invoke-direct {v0, v2}, Lk32/cz;-><init>(Ljava/lang/String;)V

    :cond_4
    invoke-virtual {v4, v5, v0}, Lp93/d1;->P(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    return-void
.end method

.method public final F()V
    .locals 3

    iget-object v0, p0, Lcom/anthropic/claude/connector/auth/c;->B5:Lb06/f;

    const/4 v2, 0x0

    if-eqz v0, :cond_0

    iput-object v2, p0, Lcom/anthropic/claude/connector/auth/c;->B5:Lb06/f;

    iget-object v1, p0, Lcom/anthropic/claude/connector/auth/c;->K:Lf52/b7;

    invoke-virtual {v1}, Lf52/b7;->B()V

    invoke-virtual {v0}, Lb06/f;->B6()Lf52/c0;

    move-result-object v0

    invoke-virtual {v0}, Lf52/c0;->B40()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, Lcom/anthropic/claude/connector/auth/c;->V:Lf52/c2;

    invoke-virtual {v1, v0}, Lf52/c2;->B(Ljava/lang/String;)V

    :cond_0
    iget-object p0, p0, Lcom/anthropic/claude/connector/auth/c;->Z:Lp93/d1;

    invoke-virtual {p0, v2}, Lp93/d1;->Q(Ljava/lang/Object;)V

    return-void
.end method

.method public final G(Lg74/b1;)V
    .locals 2

    iget-object v0, p0, Lcom/anthropic/claude/connector/auth/c;->B5:Lb06/f;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lb06/f;->B7()Lg74/b1;

    move-result-object v0

    invoke-static {v0, p1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_0

    invoke-virtual {p0}, Lcom/anthropic/claude/connector/auth/c;->BF()V

    return-void

    :cond_0
    iget-object v0, p0, Lcom/anthropic/claude/connector/auth/c;->BC:Lp90/cx;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Lp90/cm;->F()Z

    move-result v0

    const/4 v1, 0x1

    if-eq v0, v1, :cond_2

    :cond_1
    iget-object v0, p0, Lcom/anthropic/claude/connector/auth/c;->B5:Lb06/f;

    if-eqz v0, :cond_2

    invoke-virtual {p0, v0}, Lcom/anthropic/claude/connector/auth/c;->BM(Lb06/f;)V

    :cond_2
    invoke-virtual {p0}, Lcom/anthropic/claude/connector/auth/c;->F()V

    return-void
.end method

.method public final H(Lf52/b4;Ld51/bb;)Ljava/lang/Object;
    .locals 25

    .line 1
    const-string v6, "MCP auth complete failed: "

    .line 2
    .line 3
    move-object/from16 v15, p2

    .line 4
    .line 5
    iget-object v3, v15, Ld51/bb;->CG:Ljava/lang/Object;

    .line 6
    .line 7
    iget-byte v0, v15, Ld51/bb;->CH:B

    .line 8
    .line 9
    move-object/from16 v8, p0

    .line 10
    .line 11
    iget-object v14, v8, Lcom/anthropic/claude/connector/auth/c;->V:Lf52/c2;

    .line 12
    .line 13
    iget-object v1, v8, Lcom/anthropic/claude/connector/auth/c;->K:Lf52/b7;

    .line 14
    .line 15
    move-object/from16 v24, v1

    .line 16
    .line 17
    iget-object v10, v8, Lcom/anthropic/claude/connector/auth/c;->Z:Lp93/d1;

    .line 18
    .line 19
    sget-object v5, Lp59/b;->CF:Lp59/b;

    .line 20
    .line 21
    const/4 v2, 0x1

    .line 22
    const/4 v4, 0x0

    .line 23
    const/4 v7, 0x0

    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    if-eq v0, v2, :cond_0

    .line 27
    .line 28
    iget-object v11, v15, Ld51/bb;->CN:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast v11, Lf52/c0;

    .line 31
    .line 32
    iget-object v12, v15, Ld51/bb;->CM:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast v12, Lp70/b7;

    .line 35
    .line 36
    iget-object v13, v15, Ld51/bb;->CL:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast v13, Lp69/g;

    .line 39
    .line 40
    iget-object v9, v15, Ld51/bb;->CK:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast v9, Lq00/b;

    .line 43
    .line 44
    :try_start_0
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catch Lcom/anthropic/claude/connector/auth/McpAuthException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 45
    .line 46
    .line 47
    goto/16 :goto_2

    .line 48
    .line 49
    :catchall_0
    move-exception v16

    .line 50
    goto/16 :goto_7

    .line 51
    .line 52
    :catch_0
    move-exception v16

    .line 53
    goto/16 :goto_3

    .line 54
    .line 55
    :cond_0
    iget-object v9, v15, Ld51/bb;->CK:Ljava/lang/Object;

    .line 56
    .line 57
    check-cast v9, Lq00/b;

    .line 58
    .line 59
    iget-object v0, v15, Ld51/bb;->CJ:Ljava/lang/Object;

    .line 60
    .line 61
    move-object/from16 p1, v0

    .line 62
    .line 63
    check-cast p1, Lf52/b4;

    .line 64
    .line 65
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_1
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    move-object/from16 v0, p1

    .line 73
    .line 74
    iput-object v0, v15, Ld51/bb;->CJ:Ljava/lang/Object;

    .line 75
    .line 76
    iget-object v9, v8, Lcom/anthropic/claude/connector/auth/c;->W:Lq00/d;

    .line 77
    .line 78
    iput-object v9, v15, Ld51/bb;->CK:Ljava/lang/Object;

    .line 79
    .line 80
    iput-byte v2, v15, Ld51/bb;->CH:B

    .line 81
    .line 82
    invoke-virtual {v9, v4, v15}, Lq00/d;->B(Ljava/lang/Object;Lp58/f;)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    if-eq v0, v5, :cond_5

    .line 87
    .line 88
    :goto_0
    :try_start_1
    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/connector/auth/c;->Q()Lf52/c0;

    .line 89
    .line 90
    .line 91
    move-result-object v11

    .line 92
    if-eqz v11, :cond_10

    .line 93
    .line 94
    invoke-virtual {v11}, Lf52/c0;->B40()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    invoke-virtual/range {p1 .. p1}, Lf52/b4;->B40()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v1

    .line 102
    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 103
    .line 104
    .line 105
    move-result v0

    .line 106
    if-nez v0, :cond_2

    .line 107
    .line 108
    const/4 v11, 0x0

    .line 109
    :cond_2
    if-eqz v11, :cond_10

    .line 110
    .line 111
    iget-object v3, v8, Lcom/anthropic/claude/connector/auth/c;->B5:Lb06/f;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_c

    .line 112
    .line 113
    const/4 v13, 0x0

    .line 114
    if-eqz v3, :cond_4

    .line 115
    .line 116
    :try_start_2
    invoke-virtual {v3}, Lb06/f;->B6()Lf52/c0;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    if-eq v0, v11, :cond_3

    .line 121
    .line 122
    const/4 v3, 0x0

    .line 123
    :cond_3
    if-eqz v3, :cond_4

    .line 124
    .line 125
    invoke-virtual {v3}, Lb06/f;->B5()Lp69/g;

    .line 126
    .line 127
    .line 128
    move-result-object v13
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 129
    goto :goto_1

    .line 130
    :catchall_1
    move-exception v0

    .line 131
    goto/16 :goto_9

    .line 132
    .line 133
    :cond_4
    :goto_1
    :try_start_3
    new-instance v12, Lp70/b7;

    .line 134
    .line 135
    invoke-direct {v12}, Ljava/lang/Object;-><init>()V

    .line 136
    .line 137
    .line 138
    new-instance v3, Lk09/c2;

    .line 139
    .line 140
    invoke-virtual {v11}, Lf52/c0;->B38()Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    invoke-direct {v3, v0, v4}, Lk09/c2;-><init>(Ljava/lang/String;I)V

    .line 145
    .line 146
    .line 147
    invoke-virtual {v10, v4, v3}, Lp93/d1;->R(Ljava/lang/Object;Ljava/lang/Object;)Z
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_c

    .line 148
    .line 149
    .line 150
    :try_start_4
    invoke-virtual/range {p1 .. p1}, Lf52/b4;->B38()Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_b

    .line 154
    if-nez v0, :cond_7

    .line 155
    .line 156
    :try_start_5
    invoke-virtual/range {p1 .. p1}, Lf52/b4;->T()Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object v0

    .line 160
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 161
    .line 162
    .line 163
    move-result v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_5

    .line 164
    if-eqz v0, :cond_7

    .line 165
    .line 166
    :try_start_6
    invoke-virtual {v3}, Lk09/c2;->B38()Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object v16

    .line 170
    invoke-virtual/range {p1 .. p1}, Lf52/b4;->T()Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object v17
    :try_end_6
    .catch Lcom/anthropic/claude/connector/auth/McpAuthException; {:try_start_6 .. :try_end_6} :catch_7
    .catchall {:try_start_6 .. :try_end_6} :catchall_5

    .line 174
    :try_start_7
    invoke-virtual/range {p1 .. p1}, Lf52/b4;->B40()Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object v18

    .line 178
    invoke-virtual/range {p1 .. p1}, Lf52/b4;->B39()Ljava/util/List;

    .line 179
    .line 180
    .line 181
    move-result-object v19

    .line 182
    new-instance v20, Lf47/bp;
    :try_end_7
    .catch Lcom/anthropic/claude/connector/auth/McpAuthException; {:try_start_7 .. :try_end_7} :catch_6
    .catchall {:try_start_7 .. :try_end_7} :catchall_5

    .line 183
    .line 184
    move-object/from16 v0, v20

    .line 185
    .line 186
    :try_start_8
    invoke-direct {v0, v8, v11, v2}, Lf47/bp;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 187
    .line 188
    .line 189
    new-instance v22, Lf36/bg6;

    .line 190
    .line 191
    move-object/from16 v0, v22

    .line 192
    .line 193
    const/16 v1, 0x17

    .line 194
    .line 195
    invoke-direct {v0, v13, v8, v12, v1}, Lf36/bg6;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V
    :try_end_8
    .catch Lcom/anthropic/claude/connector/auth/McpAuthException; {:try_start_8 .. :try_end_8} :catch_4
    .catchall {:try_start_8 .. :try_end_8} :catchall_3

    .line 196
    .line 197
    .line 198
    :try_start_9
    iput-object v4, v15, Ld51/bb;->CJ:Ljava/lang/Object;

    .line 199
    .line 200
    iput-object v9, v15, Ld51/bb;->CK:Ljava/lang/Object;

    .line 201
    .line 202
    iput-object v13, v15, Ld51/bb;->CL:Ljava/lang/Object;

    .line 203
    .line 204
    iput-object v12, v15, Ld51/bb;->CM:Ljava/lang/Object;

    .line 205
    .line 206
    iput-object v11, v15, Ld51/bb;->CN:Ljava/lang/Object;
    :try_end_9
    .catch Lcom/anthropic/claude/connector/auth/McpAuthException; {:try_start_9 .. :try_end_9} :catch_5
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 207
    .line 208
    const/4 v0, 0x2

    .line 209
    :try_start_a
    iput-byte v0, v15, Ld51/bb;->CH:B
    :try_end_a
    .catch Lcom/anthropic/claude/connector/auth/McpAuthException; {:try_start_a .. :try_end_a} :catch_4
    .catchall {:try_start_a .. :try_end_a} :catchall_3

    .line 210
    .line 211
    :try_start_b
    new-instance v23, Ld38/gw;
    :try_end_b
    .catch Lcom/anthropic/claude/connector/auth/McpAuthException; {:try_start_b .. :try_end_b} :catch_3
    .catchall {:try_start_b .. :try_end_b} :catchall_3

    .line 212
    .line 213
    move-object/from16 v0, v23

    .line 214
    .line 215
    const/16 v1, 0xf

    .line 216
    .line 217
    :try_start_c
    invoke-direct {v0, v8, v15, v1}, Ld38/gw;-><init>(Ljava/lang/Object;Lp58/f;B)V
    :try_end_c
    .catch Lcom/anthropic/claude/connector/auth/McpAuthException; {:try_start_c .. :try_end_c} :catch_2
    .catchall {:try_start_c .. :try_end_c} :catchall_3

    .line 218
    .line 219
    .line 220
    move-object v15, v8

    .line 221
    const/16 v21, 0x1

    .line 222
    .line 223
    :try_start_d
    invoke-virtual/range {v15 .. v23}, Lcom/anthropic/claude/connector/auth/c;->J(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lp69/b;ZLp69/g;Ld38/gw;)Ljava/lang/Object;

    .line 224
    .line 225
    .line 226
    move-result-object v0
    :try_end_d
    .catch Lcom/anthropic/claude/connector/auth/McpAuthException; {:try_start_d .. :try_end_d} :catch_1
    .catchall {:try_start_d .. :try_end_d} :catchall_2

    .line 227
    if-ne v0, v5, :cond_6

    .line 228
    .line 229
    :cond_5
    return-object v5

    .line 230
    :cond_6
    :goto_2
    const/4 v4, 0x1

    .line 231
    goto :goto_4

    .line 232
    :catchall_2
    move-exception v16

    .line 233
    goto/16 :goto_7

    .line 234
    .line 235
    :catch_1
    move-exception v16

    .line 236
    goto :goto_3

    .line 237
    :catch_2
    move-exception v16

    .line 238
    goto :goto_3

    .line 239
    :catch_3
    move-exception v16

    .line 240
    goto :goto_3

    .line 241
    :catchall_3
    move-exception v16

    .line 242
    goto/16 :goto_7

    .line 243
    .line 244
    :catch_4
    move-exception v16

    .line 245
    goto :goto_3

    .line 246
    :catchall_4
    move-exception v16

    .line 247
    goto/16 :goto_7

    .line 248
    .line 249
    :catch_5
    move-exception v16

    .line 250
    goto :goto_3

    .line 251
    :catchall_5
    move-exception v16

    .line 252
    goto/16 :goto_7

    .line 253
    .line 254
    :catch_6
    move-exception v16

    .line 255
    goto :goto_3

    .line 256
    :catch_7
    move-exception v16

    .line 257
    :goto_3
    :try_start_e
    invoke-static/range {v16 .. v16}, Lg59/q;->J(Ljava/lang/Throwable;)Z

    .line 258
    .line 259
    .line 260
    move-result v0

    .line 261
    if-nez v0, :cond_a

    .line 262
    .line 263
    new-instance v3, Lcom/anthropic/claude/core/telemetry/SilentException;

    .line 264
    .line 265
    invoke-static/range {v16 .. v16}, Li3/b;->B4(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 266
    .line 267
    .line 268
    move-result-object v0

    .line 269
    invoke-virtual {v6, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 270
    .line 271
    .line 272
    move-result-object v0

    .line 273
    invoke-direct {v3, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 274
    .line 275
    .line 276
    sget-object v5, Lg59/z;->CG:Lg59/z;

    .line 277
    .line 278
    const-string v0, "ConnectorAuthHandler"

    .line 279
    .line 280
    const-string v1, "MCP auth complete failed"

    .line 281
    .line 282
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 283
    .line 284
    .line 285
    move-result-object v0

    .line 286
    invoke-static {v0}, Lp52/v;->T([Ljava/lang/Object;)Ljava/util/List;

    .line 287
    .line 288
    .line 289
    move-result-object v0

    .line 290
    const/4 v1, 0x2

    .line 291
    invoke-static {v3, v5, v0, v1}, Lcom/anthropic/claude/core/telemetry/SilentException;->B(Lcom/anthropic/claude/core/telemetry/SilentException;Lg59/z;Ljava/util/List;I)V
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_6

    .line 292
    .line 293
    .line 294
    goto :goto_4

    .line 295
    :catchall_6
    move-exception v16

    .line 296
    goto :goto_7

    .line 297
    :cond_7
    :try_start_f
    invoke-virtual {v3}, Lk09/c2;->B38()Ljava/lang/String;

    .line 298
    .line 299
    .line 300
    move-result-object v1

    .line 301
    const-string v2, "end_error"

    .line 302
    .line 303
    invoke-virtual/range {p1 .. p1}, Lf52/b4;->B38()Ljava/lang/String;

    .line 304
    .line 305
    .line 306
    move-result-object v0

    .line 307
    const/4 v3, 0x5

    .line 308
    if-eqz v0, :cond_8

    .line 309
    .line 310
    const/4 v3, 0x4

    .line 311
    :cond_8
    sget-object v5, Lf52/b3;->F:Lc72/bt;

    .line 312
    .line 313
    invoke-virtual/range {p1 .. p1}, Lf52/b4;->B38()Ljava/lang/String;

    .line 314
    .line 315
    .line 316
    move-result-object v0

    .line 317
    const-string v6, "access_denied"

    .line 318
    .line 319
    invoke-static {v0, v6}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 320
    .line 321
    .line 322
    move-result v0
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_a

    .line 323
    if-nez v0, :cond_9

    .line 324
    .line 325
    const/4 v5, 0x0

    .line 326
    :cond_9
    move-object v0, v8

    .line 327
    const/16 v6, 0x8

    .line 328
    .line 329
    :try_start_10
    invoke-static/range {v0 .. v6}, Lcom/anthropic/claude/connector/auth/c;->BL(Lcom/anthropic/claude/connector/auth/c;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lc72/c2;I)V
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_9

    .line 330
    .line 331
    .line 332
    :cond_a
    :goto_4
    :try_start_11
    iget-object v0, v8, Lcom/anthropic/claude/connector/auth/c;->B2:Lp93/d1;

    .line 333
    .line 334
    invoke-virtual {v0}, Lp93/d1;->getValue()Ljava/lang/Object;

    .line 335
    .line 336
    .line 337
    move-result-object v0

    .line 338
    check-cast v0, Lk32/cz;

    .line 339
    .line 340
    const/4 v1, 0x0

    .line 341
    if-eqz v0, :cond_b

    .line 342
    .line 343
    iget-object v1, v0, Lk32/cz;->B:Ljava/lang/String;

    .line 344
    .line 345
    goto :goto_5

    .line 346
    :catchall_7
    move-exception v16

    .line 347
    goto :goto_7

    .line 348
    :cond_b
    :goto_5
    invoke-virtual {v11}, Lf52/c0;->B38()Ljava/lang/String;

    .line 349
    .line 350
    .line 351
    move-result-object v0

    .line 352
    const/4 v2, 0x0

    .line 353
    if-eqz v1, :cond_c

    .line 354
    .line 355
    invoke-virtual {v1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 356
    .line 357
    .line 358
    move-result v2

    .line 359
    :cond_c
    if-eqz v2, :cond_d

    .line 360
    .line 361
    sget-object v3, Lf52/bg;->CH:Lf52/bg;

    .line 362
    .line 363
    goto :goto_6

    .line 364
    :cond_d
    sget-object v3, Lf52/bf;->CH:Lf52/bf;

    .line 365
    .line 366
    :goto_6
    if-eqz v13, :cond_f

    .line 367
    .line 368
    if-nez v4, :cond_e

    .line 369
    .line 370
    new-instance v3, Lf52/bh;

    .line 371
    .line 372
    iget-object v0, v12, Lp70/b7;->CF:Ljava/lang/Object;

    .line 373
    .line 374
    check-cast v0, Lf52/d;

    .line 375
    .line 376
    invoke-direct {v3, v0}, Lf52/bh;-><init>(Lf52/d;)V

    .line 377
    .line 378
    .line 379
    :cond_e
    invoke-interface {v13, v3}, Lp69/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_7

    .line 380
    .line 381
    .line 382
    :cond_f
    :try_start_12
    iput-object v7, v8, Lcom/anthropic/claude/connector/auth/c;->B5:Lb06/f;

    .line 383
    .line 384
    iput-object v7, v8, Lcom/anthropic/claude/connector/auth/c;->B6:Lf52/c0;

    .line 385
    .line 386
    invoke-virtual {v10, v7}, Lp93/d1;->Q(Ljava/lang/Object;)V

    .line 387
    .line 388
    .line 389
    invoke-virtual/range {v24 .. v24}, Lf52/b7;->B()V

    .line 390
    .line 391
    .line 392
    invoke-virtual {v11}, Lf52/c0;->B40()Ljava/lang/String;

    .line 393
    .line 394
    .line 395
    move-result-object v0

    .line 396
    invoke-virtual {v14, v0}, Lf52/c2;->B(Ljava/lang/String;)V

    .line 397
    .line 398
    .line 399
    goto :goto_8

    .line 400
    :catchall_8
    move-exception v0

    .line 401
    goto :goto_9

    .line 402
    :catchall_9
    move-exception v16

    .line 403
    goto :goto_7

    .line 404
    :catchall_a
    move-exception v16

    .line 405
    goto :goto_7

    .line 406
    :catchall_b
    move-exception v16

    .line 407
    :goto_7
    iput-object v7, v8, Lcom/anthropic/claude/connector/auth/c;->B5:Lb06/f;

    .line 408
    .line 409
    iput-object v7, v8, Lcom/anthropic/claude/connector/auth/c;->B6:Lf52/c0;

    .line 410
    .line 411
    invoke-virtual {v10, v7}, Lp93/d1;->Q(Ljava/lang/Object;)V

    .line 412
    .line 413
    .line 414
    invoke-virtual/range {v24 .. v24}, Lf52/b7;->B()V

    .line 415
    .line 416
    .line 417
    invoke-virtual {v11}, Lf52/c0;->B40()Ljava/lang/String;

    .line 418
    .line 419
    .line 420
    move-result-object v0

    .line 421
    invoke-virtual {v14, v0}, Lf52/c2;->B(Ljava/lang/String;)V

    .line 422
    .line 423
    .line 424
    throw v16
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_8

    .line 425
    :catchall_c
    move-exception v0

    .line 426
    goto :goto_9

    .line 427
    :cond_10
    :goto_8
    :try_start_13
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 428
    .line 429
    .line 430
    move-result-object v0
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_d

    .line 431
    invoke-interface {v9, v7}, Lq00/b;->S(Ljava/lang/Object;)V

    .line 432
    .line 433
    .line 434
    return-object v0

    .line 435
    :catchall_d
    move-exception v0

    .line 436
    :goto_9
    invoke-interface {v9, v7}, Lq00/b;->S(Ljava/lang/Object;)V

    .line 437
    .line 438
    .line 439
    throw v0
.end method

.method public final J(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lp69/b;ZLp69/g;Ld38/gw;)Ljava/lang/Object;
    .locals 7

    move v3, p6

    move-object v4, p7

    iget-object v5, p8, Ld38/gw;->CJ:Ljava/lang/Object;

    iget-byte v0, p8, Ld38/gw;->CK:B

    sget-object v6, Lp59/b;->CF:Lp59/b;

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-eqz v0, :cond_1

    iget-boolean v3, p8, Ld38/gw;->CG:Z

    if-eq v0, v2, :cond_0

    iget-object p2, p8, Ld38/gw;->CM:Ljava/lang/Object;

    check-cast p2, Ld08/m;

    iget-object p1, p8, Ld38/gw;->CH:Ljava/lang/Object;

    check-cast p1, Ljava/lang/String;

    invoke-static {v5}, Lp51/j;->F(Ljava/lang/Object;)V

    goto :goto_1

    :cond_0
    iget-object v4, p8, Ld38/gw;->CL:Ljava/lang/Object;

    check-cast v4, Lp69/g;

    iget-object p1, p8, Ld38/gw;->CH:Ljava/lang/Object;

    check-cast p1, Ljava/lang/String;

    :try_start_0
    invoke-static {v5}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catch Lcom/anthropic/claude/connector/auth/McpAuthException$ExchangeFailed; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p2

    goto :goto_3

    :cond_1
    invoke-static {v5}, Lp51/j;->F(Ljava/lang/Object;)V

    xor-int/2addr p6, v2

    :try_start_1
    iput-object p1, p8, Ld38/gw;->CH:Ljava/lang/Object;
    :try_end_1
    .catch Lcom/anthropic/claude/connector/auth/McpAuthException$ExchangeFailed; {:try_start_1 .. :try_end_1} :catch_3

    :try_start_2
    iput-object p7, p8, Ld38/gw;->CL:Ljava/lang/Object;

    iput-boolean v3, p8, Ld38/gw;->CG:Z

    iput-byte v2, p8, Ld38/gw;->CK:B

    new-instance p7, Le37/b1;

    const/4 v0, 0x5

    invoke-direct {p7, p0, p8, v0}, Le37/b1;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual/range {p0 .. p7}, Lcom/anthropic/claude/connector/auth/c;->S(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lp69/b;ZLe37/b1;)Ljava/lang/Object;

    move-result-object v5
    :try_end_2
    .catch Lcom/anthropic/claude/connector/auth/McpAuthException$ExchangeFailed; {:try_start_2 .. :try_end_2} :catch_2

    if-eq v5, v6, :cond_2

    :goto_0
    move-object p2, v5

    :try_start_3
    check-cast p2, Ld08/m;
    :try_end_3
    .catch Lcom/anthropic/claude/connector/auth/McpAuthException$ExchangeFailed; {:try_start_3 .. :try_end_3} :catch_1

    iput-object p1, p8, Ld38/gw;->CH:Ljava/lang/Object;

    iput-object v1, p8, Ld38/gw;->CL:Ljava/lang/Object;

    iput-object p2, p8, Ld38/gw;->CM:Ljava/lang/Object;

    iput-boolean v3, p8, Ld38/gw;->CG:Z

    const/4 v0, 0x2

    iput-byte v0, p8, Ld38/gw;->CK:B

    new-instance v0, Ld71/l;

    const/16 v2, 0x8

    invoke-direct {v0, p0, p8, v2}, Ld71/l;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {p0, p1, v3, v0}, Lcom/anthropic/claude/connector/auth/c;->BJ(Ljava/lang/String;ZLd71/l;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v6, :cond_3

    :cond_2
    return-object v6

    :cond_3
    :goto_1
    invoke-virtual {p2}, Ld08/m;->B39()Z

    move-result v0

    sget-object v4, Lp51/b2;->B:Lp51/b2;

    if-nez v0, :cond_4

    invoke-virtual {p0, p1}, Lcom/anthropic/claude/connector/auth/c;->D(Ljava/lang/String;)V

    return-object v4

    :cond_4
    iget-object v0, p0, Lcom/anthropic/claude/connector/auth/c;->M:Lf49/j;

    iget-object v5, v0, Lf49/j;->B:Lg21/k;

    if-eqz v3, :cond_5

    sget-object v0, Lf49/g;->C:Lf49/g;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lf49/g;->B0()Lg21/n;

    move-result-object v0

    invoke-static {v5, v0}, Lg21/p;->C(Lg21/r;Lg21/n;)Z

    move-result v0

    goto :goto_2

    :cond_5
    sget-object v0, Lf49/g;->C:Lf49/g;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lf49/g;->B0()Lg21/n;

    move-result-object v0

    invoke-static {v5, v0}, Lg21/p;->N(Lg21/r;Lg21/n;)Z

    move-result v0

    :goto_2
    if-eqz v0, :cond_6

    new-instance v0, Lk32/cz;

    invoke-direct {v0, p1}, Lk32/cz;-><init>(Ljava/lang/String;)V

    iget-object p0, p0, Lcom/anthropic/claude/connector/auth/c;->B2:Lp93/d1;

    invoke-virtual {p0, v1, v0}, Lp93/d1;->R(Ljava/lang/Object;Ljava/lang/Object;)Z

    :cond_6
    return-object v4

    :catch_1
    move-exception p2

    goto :goto_3

    :catch_2
    move-exception p2

    goto :goto_3

    :catch_3
    move-exception p2

    :goto_3
    iget-object v0, p2, Lcom/anthropic/claude/connector/auth/McpAuthException$ExchangeFailed;->CG:Lf52/d;

    if-eqz v0, :cond_7

    invoke-interface {v4, v0}, Lp69/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_7
    if-eqz v3, :cond_a

    invoke-static {p2}, Lcom/anthropic/claude/connector/auth/c;->W(Lcom/anthropic/claude/connector/auth/McpAuthException;)Ljava/lang/String;

    move-result-object v2

    invoke-static {p2}, Lcom/anthropic/claude/connector/auth/c;->V(Lcom/anthropic/claude/connector/auth/McpAuthException;)I

    move-result v3

    iget-boolean v0, p2, Lcom/anthropic/claude/connector/auth/McpAuthException$ExchangeFailed;->CJ:Z

    if-nez v0, :cond_8

    iget-object v0, p2, Lcom/anthropic/claude/connector/auth/McpAuthException$ExchangeFailed;->CH:Ld27/d;

    const/4 v5, 0x0

    if-eqz v0, :cond_9

    invoke-static {v0}, Lc72/b;->R(Ld27/g;)Lc72/c2;

    move-result-object v5

    goto :goto_4

    :cond_8
    new-instance v5, Lc72/bv;

    const-string v0, "api_error"

    const-string v1, "nothing_granted"

    const/16 v4, 0xc

    const/4 v6, 0x0

    invoke-direct {v5, v4, v0, v6, v1}, Lc72/bv;-><init>(ILjava/lang/String;ZLjava/lang/String;)V

    :cond_9
    :goto_4
    move-object v0, p0

    move-object v1, p1

    const/4 v4, 0x0

    const/16 v6, 0x8

    invoke-static/range {v0 .. v6}, Lcom/anthropic/claude/connector/auth/c;->BL(Lcom/anthropic/claude/connector/auth/c;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lc72/c2;I)V

    :cond_a
    throw p2
.end method

.method public final K(Ld08/x;Landroid/content/Context;Lf52/b8;Lp69/g;Lp69/g;Lg74/b1;Lf52/w;)Ljava/lang/Object;
    .locals 9

    move-object/from16 v4, p7

    move-object v6, p3

    move-object/from16 p7, p6

    move-object p6, p4

    move-object p4, p2

    iget-object v3, v4, Lf52/w;->CG:Ljava/lang/Object;

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-byte v0, v4, Lf52/w;->CJ:B

    const/4 v5, 0x0

    if-eqz v0, :cond_0

    const/4 v1, 0x1

    if-eq v0, v1, :cond_1

    const/4 v1, 0x2

    if-eq v0, v1, :cond_6

    goto/16 :goto_0

    :cond_0
    iget-object v1, p0, Lcom/anthropic/claude/connector/auth/c;->F:Lk08/bk;

    sget-object p2, Lp59/b;->CF:Lp59/b;

    move-object v0, p0

    move-object v3, v6

    move-object/from16 v7, p7

    const/4 v8, 0x0

    if-eqz p5, :cond_3

    invoke-static {p1}, Ld08/z;->G(Ld08/x;)Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-virtual {v1}, Lk08/bk;->Q()Lk08/z;

    move-result-object v1

    iget-object v1, v1, Lk08/z;->B:Ljava/util/List;

    invoke-static {v1, p1}, Lk09/cc;->Q(Ljava/util/List;Ld08/x;)Ljava/util/List;

    move-result-object v1

    invoke-static {v1}, Lp52/b2;->C3(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ld08/c6;

    if-eqz v2, :cond_2

    new-instance v1, Lk09/c2;

    iget-object v2, v2, Ld08/c6;->B:Ljava/lang/String;

    invoke-direct {v1, v2, v5}, Lk09/c2;-><init>(Ljava/lang/String;I)V

    const/4 v2, 0x1

    iput-byte v2, v4, Lf52/w;->CJ:B

    move-object v2, p4

    move-object v6, p6

    move-object p0, v4

    const/4 v4, 0x0

    const/16 p1, 0x98

    invoke-static/range {v0 .. v10}, Lcom/anthropic/claude/connector/auth/c;->BB(Lcom/anthropic/claude/connector/auth/c;Lk09/c2;Landroid/content/Context;Lf52/b8;Ljava/lang/String;ZLp69/g;Lg74/b1;Lf52/c5;Lp58/f;I)Ljava/lang/Object;

    move-result-object v3

    if-eq v3, p2, :cond_9

    :cond_1
    instance-of v0, v3, Ld27/d;

    if-eqz v0, :cond_7

    check-cast v3, Ld27/d;

    return-object v3

    :cond_2
    new-instance v0, Lf51/f;

    invoke-virtual {p1}, Ld08/x;->M0()Ljava/lang/String;

    move-result-object v1

    invoke-static {p1}, Ld08/z;->D(Ld08/x;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, v1, p1, v6}, Lf51/f;-><init>(Ljava/lang/String;Ljava/lang/String;Lf52/b8;)V

    invoke-interface {p5, v0}, Lp69/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-object v5

    :cond_3
    invoke-static {p1}, Ld08/z;->B(Ld08/x;)Ljava/lang/String;

    move-result-object v2

    invoke-static {p1}, Ld08/z;->H(Ld08/x;)Z

    move-result p5

    if-nez p5, :cond_4

    const/4 v2, 0x0

    :cond_4
    if-nez v2, :cond_5

    new-instance v3, Ld27/c;

    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-virtual {p1}, Ld08/x;->M0()Ljava/lang/String;

    move-result-object p1

    const-string v1, "DirectoryServer "

    const-string v2, " is not connectable"

    invoke-static {v1, p1, v2}, Ld54/ss;->N(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    invoke-direct {v3, v0}, Ld27/c;-><init>(Ljava/lang/Throwable;)V

    return-object v3

    :cond_5
    invoke-virtual {v1}, Lk08/bk;->Q()Lk08/z;

    move-result-object v1

    iget-object v1, v1, Lk08/z;->B:Ljava/util/List;

    invoke-static {v1, v2}, Lk09/cc;->G(Ljava/util/List;Ljava/lang/String;)Ld08/c6;

    move-result-object p5

    if-eqz p5, :cond_8

    new-instance v1, Lk09/c2;

    iget-object v2, p5, Ld08/c6;->B:Ljava/lang/String;

    invoke-direct {v1, v2, v5}, Lk09/c2;-><init>(Ljava/lang/String;I)V

    const/4 v2, 0x2

    iput-byte v2, v4, Lf52/w;->CJ:B

    move-object v2, p4

    move-object v6, p6

    move-object p0, v4

    const/4 v4, 0x0

    const/16 p1, 0x98

    invoke-static/range {v0 .. v10}, Lcom/anthropic/claude/connector/auth/c;->BB(Lcom/anthropic/claude/connector/auth/c;Lk09/c2;Landroid/content/Context;Lf52/b8;Ljava/lang/String;ZLp69/g;Lg74/b1;Lf52/c5;Lp58/f;I)Ljava/lang/Object;

    move-result-object v3

    if-eq v3, p2, :cond_9

    :cond_6
    instance-of v0, v3, Ld27/d;

    if-eqz v0, :cond_7

    check-cast v3, Ld27/d;

    return-object v3

    :cond_7
    return-object v5

    :cond_8
    invoke-virtual {p1}, Ld08/x;->getName()Ljava/lang/String;

    move-result-object v1

    new-instance v5, Ld08/bt;

    invoke-virtual {p1}, Ld08/x;->M0()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v5, p1}, Ld08/bt;-><init>(Ljava/lang/String;)V

    const/4 v3, 0x3

    iput-byte v3, v4, Lf52/w;->CJ:B

    new-instance v8, Lf52/x;

    invoke-direct {v8, p0, v4}, Lf52/x;-><init>(Lcom/anthropic/claude/connector/auth/c;Lp58/f;)V

    move-object v3, p4

    move-object v4, v6

    move-object v6, p6

    invoke-virtual/range {v0 .. v8}, Lcom/anthropic/claude/connector/auth/c;->P(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;Lf52/b8;Ld08/bv;Lp69/g;Lg74/b1;Lf52/x;)Ljava/lang/Object;

    move-result-object v3

    if-ne v3, p2, :cond_a

    :cond_9
    return-object p2

    :cond_a
    :goto_0
    check-cast v3, Lf52/bz;

    invoke-interface {v3}, Lf52/bz;->M1()Ld27/d;

    move-result-object v0

    return-object v0
.end method

.method public final M(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;Lf52/b8;Lp69/g;Lg74/b1;Ld38/gt;)Ljava/lang/Object;
    .locals 9

    move-object/from16 v6, p7

    move-object v8, v6

    iget-object v3, v6, Ld38/gt;->CH:Ljava/lang/Object;

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-byte v0, v6, Ld38/gt;->CJ:B

    sget-object p7, Lp59/b;->CF:Lp59/b;

    const/4 v7, 0x1

    if-eqz v0, :cond_1

    iget-object p6, v6, Ld38/gt;->CP:Ljava/lang/Object;

    check-cast p6, Lg74/b1;

    if-eq v0, v7, :cond_0

    return-object v3

    :cond_0
    iget-object p5, v6, Ld38/gt;->CN:Ljava/lang/Object;

    check-cast p5, Lp69/g;

    iget-object p4, v6, Ld38/gt;->CM:Ljava/lang/Object;

    check-cast p4, Lf52/b8;

    iget-object p3, v6, Ld38/gt;->CK:Ljava/lang/Object;

    check-cast p3, Landroid/content/Context;

    iget-object p2, v6, Ld38/gt;->CL:Ljava/lang/Object;

    check-cast p2, Ljava/lang/String;

    iget-object p1, v6, Ld38/gt;->CG:Ljava/lang/Object;

    check-cast p1, Ljava/lang/String;

    goto :goto_1

    :cond_1
    iget-object v0, p0, Lcom/anthropic/claude/connector/auth/c;->M:Lf49/j;

    iget-object v0, v0, Lf49/j;->B:Lg21/k;

    sget-object v1, Lf49/g;->C:Lf49/g;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lf49/g;->K()Lg21/b1;

    move-result-object v1

    sget-object v2, Lg59/z;->CH:Lg59/z;

    invoke-static {}, Lf04/f0;->D2()Lg51/n;

    move-result-object v3

    invoke-static {v0, v1, v3, v2}, Lg21/p;->J(Lg21/r;Lg21/b1;Lq09/d;Lg59/z;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lf49/b;

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    iget-object v1, v0, Lf49/b;->B:Ljava/util/List;

    :cond_2
    if-nez v1, :cond_3

    sget-object v1, Lp52/b9;->CF:Lp52/b9;

    :cond_3
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_4
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_5

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    move-object v2, v1

    check-cast v2, Ljava/lang/String;

    invoke-static {v2}, Lp79/x;->D1(Ljava/lang/CharSequence;)Z

    move-result v2

    if-nez v2, :cond_4

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_5
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_6

    new-instance v0, Ld27/c;

    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "The connector directory is not available to this org"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    invoke-direct {v0, v1}, Ld27/c;-><init>(Ljava/lang/Throwable;)V

    return-object v0

    :cond_6
    const-string v1, ","

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/16 v5, 0x3e

    invoke-static/range {v0 .. v5}, Lp52/b2;->C9(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lp69/g;I)Ljava/lang/String;

    move-result-object v3

    iput-object p1, v6, Ld38/gt;->CG:Ljava/lang/Object;

    iput-object p2, v6, Ld38/gt;->CL:Ljava/lang/Object;

    iput-object p3, v6, Ld38/gt;->CK:Ljava/lang/Object;

    iput-object p4, v6, Ld38/gt;->CM:Ljava/lang/Object;

    iput-object p5, v6, Ld38/gt;->CN:Ljava/lang/Object;

    iput-object p6, v6, Ld38/gt;->CP:Ljava/lang/Object;

    iput-byte v7, v6, Ld38/gt;->CJ:B

    iget-object v0, p0, Lcom/anthropic/claude/connector/auth/c;->D:Ld08/bb;

    invoke-virtual {v0, p1, v3, v6}, Ld08/bb;->C(Ljava/lang/String;Ljava/lang/String;Lp58/f;)Ljava/lang/Object;

    move-result-object v3

    move-object/from16 v0, p7

    if-eq v3, v0, :cond_8

    :goto_1
    check-cast v3, Ld27/g;

    invoke-static {v3}, Lc68/p;->B2(Ld27/g;)I

    move-result v0

    const/4 v1, -0x1

    const/4 v4, 0x0

    if-eq v0, v1, :cond_b

    if-eqz v0, :cond_7

    check-cast v3, Ld27/d;

    return-object v3

    :cond_7
    check-cast v3, Ld27/f;

    iget-object v0, v3, Ld27/f;->CG:Ljava/lang/Object;

    check-cast v0, Ld08/x;

    invoke-static {v0, p2}, Lf52/b3;->C(Ld08/x;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_a

    iget-object v2, v3, Ld27/f;->CG:Ljava/lang/Object;

    check-cast v2, Ld08/x;

    iput-object v4, v6, Ld38/gt;->CG:Ljava/lang/Object;

    iput-object v4, v6, Ld38/gt;->CL:Ljava/lang/Object;

    iput-object v4, v6, Ld38/gt;->CK:Ljava/lang/Object;

    iput-object v4, v6, Ld38/gt;->CM:Ljava/lang/Object;

    iput-object v4, v6, Ld38/gt;->CN:Ljava/lang/Object;

    iput-object v4, v6, Ld38/gt;->CP:Ljava/lang/Object;

    const/4 v0, 0x2

    iput-byte v0, v6, Ld38/gt;->CJ:B

    move-object v1, p0

    move-object v3, p3

    move-object v4, p4

    move-object v7, p6

    move-object v6, p5

    const/4 v5, 0x0

    const/16 p0, 0x8

    invoke-static/range {v1 .. v9}, Lcom/anthropic/claude/connector/auth/c;->L(Lcom/anthropic/claude/connector/auth/c;Ld08/x;Landroid/content/Context;Lf52/b8;Ld55/jz;Lp69/g;Lg74/b1;Lp58/f;I)Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v1, p7

    if-ne v0, v1, :cond_9

    :cond_8
    return-object p7

    :cond_9
    return-object v0

    :cond_a
    new-instance v3, Lcom/anthropic/claude/core/telemetry/SilentException;

    const-string v0, "Refusing to install directory entry "

    const-string v1, ": its name is not the one the card showed"

    invoke-static {v0, p1, v1}, Ld54/ss;->N(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v3, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    sget-object v0, Lg59/z;->CG:Lg59/z;

    const/4 v1, 0x6

    invoke-static {v3, v0, v4, v1}, Lcom/anthropic/claude/core/telemetry/SilentException;->B(Lcom/anthropic/claude/core/telemetry/SilentException;Lg59/z;Ljava/util/List;I)V

    new-instance v0, Ld27/c;

    invoke-direct {v0, v3}, Ld27/c;-><init>(Ljava/lang/Throwable;)V

    return-object v0

    :cond_b
    invoke-static {}, Lo80/k;->X()V

    return-object v4
.end method

.method public final N(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;Lg74/b1;Lf52/c5;Le00/gb;Lf52/w;)Ljava/lang/Object;
    .locals 6

    .line 1
    iget-object v3, p9, Lf52/w;->CG:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-byte v0, p9, Lf52/w;->CJ:B

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    const/4 v2, 0x1

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    if-eq v0, v2, :cond_1

    .line 13
    .line 14
    return-object v3

    .line 15
    :cond_0
    sget-object v3, Lf52/b8;->CJ:Lf52/b8;

    .line 16
    .line 17
    sget-object v4, Lp59/b;->CF:Lp59/b;

    .line 18
    .line 19
    if-eqz p1, :cond_3

    .line 20
    .line 21
    new-instance v0, Lk09/c2;

    .line 22
    .line 23
    invoke-direct {v0, p1, v1}, Lk09/c2;-><init>(Ljava/lang/String;I)V

    .line 24
    .line 25
    .line 26
    iput-byte v2, p9, Lf52/w;->CJ:B

    .line 27
    .line 28
    move-object v5, p0

    .line 29
    move-object p0, v0

    .line 30
    move-object p1, p5

    .line 31
    move-object p2, v3

    .line 32
    move-object p8, p9

    .line 33
    const/4 p4, 0x0

    .line 34
    const/4 p5, 0x0

    .line 35
    const/16 p9, 0x30

    .line 36
    .line 37
    invoke-static/range {v5 .. v15}, Lcom/anthropic/claude/connector/auth/c;->BB(Lcom/anthropic/claude/connector/auth/c;Lk09/c2;Landroid/content/Context;Lf52/b8;Ljava/lang/String;ZLp69/g;Lg74/b1;Lf52/c5;Lp58/f;I)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    if-eq v3, v4, :cond_4

    .line 42
    .line 43
    :cond_1
    instance-of v0, v3, Ld27/d;

    .line 44
    .line 45
    if-eqz v0, :cond_2

    .line 46
    .line 47
    check-cast v3, Ld27/d;

    .line 48
    .line 49
    return-object v3

    .line 50
    :cond_2
    return-object v1

    .line 51
    :cond_3
    const/4 v0, 0x2

    .line 52
    iput-byte v0, p9, Lf52/w;->CJ:B

    .line 53
    .line 54
    new-instance p7, Ld38/gt;

    .line 55
    .line 56
    const/4 v0, 0x6

    .line 57
    invoke-direct {p7, p0, p9, v0}, Ld38/gt;-><init>(Ljava/lang/Object;Lp58/f;B)V

    .line 58
    .line 59
    .line 60
    move-object p1, p2

    .line 61
    move-object p2, p4

    .line 62
    move-object p3, p5

    .line 63
    move-object p4, v3

    .line 64
    move-object p5, p8

    .line 65
    invoke-virtual/range {p0 .. p7}, Lcom/anthropic/claude/connector/auth/c;->M(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;Lf52/b8;Lp69/g;Lg74/b1;Ld38/gt;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    if-ne v0, v4, :cond_5

    .line 70
    .line 71
    :cond_4
    return-object v4

    .line 72
    :cond_5
    return-object v0
.end method

.method public final P(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;Lf52/b8;Ld08/bv;Lp69/g;Lg74/b1;Lf52/x;)Ljava/lang/Object;
    .locals 33

    move-object/from16 v3, p2

    move-object/from16 v7, p6

    move-object/from16 v9, p7

    move-object/from16 v8, p8

    iget-object v4, v8, Lf52/x;->K5:Ljava/lang/Object;

    iget-byte v0, v8, Lf52/x;->K7:B

    move-object/from16 v15, p0

    iget-object v1, v15, Lcom/anthropic/claude/connector/auth/c;->Z:Lp93/d1;

    move-object/from16 v23, v1

    sget-object v32, Lp59/b;->CF:Lp59/b;

    move-object/from16 v1, v32

    const/4 v6, 0x0

    const/16 v21, 0x0

    packed-switch v0, :pswitch_data_0

    iget-object v10, v8, Lf52/x;->K1:Ljava/lang/String;

    iget-object v3, v8, Lf52/x;->JZ:Lq00/b;

    iget-object v14, v8, Lf52/x;->JX:Lg74/b1;

    iget-object v12, v8, Lf52/x;->CP:Lcom/anthropic/claude/connector/auth/c;

    iget-object v11, v8, Lf52/x;->CN:Lp70/b2;

    iget-object v9, v8, Lf52/x;->CM:Lg74/b1;

    move-object v13, v3

    :try_start_0
    invoke-static {v4}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_a

    :catchall_0
    move-exception v16

    goto/16 :goto_10

    :catch_0
    move-exception v16

    goto/16 :goto_e

    :pswitch_0
    iget v5, v8, Lf52/x;->K4:I

    iget-object v10, v8, Lf52/x;->K1:Ljava/lang/String;

    iget-object v3, v8, Lf52/x;->JZ:Lq00/b;

    iget-object v14, v8, Lf52/x;->JX:Lg74/b1;

    iget-object v12, v8, Lf52/x;->CP:Lcom/anthropic/claude/connector/auth/c;

    iget-object v11, v8, Lf52/x;->CN:Lp70/b2;

    iget-object v9, v8, Lf52/x;->CM:Lg74/b1;

    iget-object v7, v8, Lf52/x;->CL:Lp69/g;

    move-object v13, v3

    :try_start_1
    invoke-static {v4}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto/16 :goto_b

    :catchall_1
    move-exception v16

    goto/16 :goto_10

    :catch_1
    move-exception v16

    goto/16 :goto_e

    :pswitch_1
    iget-object v10, v8, Lf52/x;->K1:Ljava/lang/String;

    iget-object v3, v8, Lf52/x;->JZ:Lq00/b;

    iget-object v14, v8, Lf52/x;->JX:Lg74/b1;

    iget-object v12, v8, Lf52/x;->CP:Lcom/anthropic/claude/connector/auth/c;

    iget-object v11, v8, Lf52/x;->CN:Lp70/b2;

    iget-object v9, v8, Lf52/x;->CM:Lg74/b1;

    move-object v13, v3

    :try_start_2
    invoke-static {v4}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto/16 :goto_9

    :pswitch_2
    iget-object v2, v8, Lf52/x;->K3:Ld27/d;

    iget-object v10, v8, Lf52/x;->K1:Ljava/lang/String;

    iget-object v3, v8, Lf52/x;->JZ:Lq00/b;

    iget-object v14, v8, Lf52/x;->JX:Lg74/b1;

    iget-object v12, v8, Lf52/x;->CP:Lcom/anthropic/claude/connector/auth/c;

    iget-object v11, v8, Lf52/x;->CN:Lp70/b2;

    iget-object v9, v8, Lf52/x;->CM:Lg74/b1;

    move-object v13, v3

    :try_start_3
    invoke-static {v4}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_3
    .catch Ljava/util/concurrent/CancellationException; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    goto/16 :goto_8

    :pswitch_3
    iget v5, v8, Lf52/x;->K4:I

    iget-object v3, v8, Lf52/x;->K2:Lf52/q;

    iget-object v10, v8, Lf52/x;->K1:Ljava/lang/String;

    iget-object v13, v8, Lf52/x;->JZ:Lq00/b;

    iget-object v14, v8, Lf52/x;->JX:Lg74/b1;

    iget-object v12, v8, Lf52/x;->CP:Lcom/anthropic/claude/connector/auth/c;

    iget-object v11, v8, Lf52/x;->CN:Lp70/b2;

    iget-object v9, v8, Lf52/x;->CM:Lg74/b1;

    iget-object v7, v8, Lf52/x;->CL:Lp69/g;

    :try_start_4
    invoke-static {v4}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_4
    .catch Ljava/util/concurrent/CancellationException; {:try_start_4 .. :try_end_4} :catch_2
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    goto/16 :goto_7

    :catchall_2
    move-exception v16

    goto/16 :goto_10

    :catch_2
    move-exception v16

    goto/16 :goto_e

    :pswitch_4
    iget v5, v8, Lf52/x;->K4:I

    iget-object v10, v8, Lf52/x;->K1:Ljava/lang/String;

    iget-object v13, v8, Lf52/x;->JZ:Lq00/b;

    iget-object v14, v8, Lf52/x;->JX:Lg74/b1;

    iget-object v12, v8, Lf52/x;->CP:Lcom/anthropic/claude/connector/auth/c;

    iget-object v11, v8, Lf52/x;->CN:Lp70/b2;

    iget-object v9, v8, Lf52/x;->CM:Lg74/b1;

    iget-object v7, v8, Lf52/x;->CL:Lp69/g;

    :try_start_5
    invoke-static {v4}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_5
    .catch Ljava/util/concurrent/CancellationException; {:try_start_5 .. :try_end_5} :catch_3
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    goto/16 :goto_6

    :catchall_3
    move-exception v16

    goto/16 :goto_10

    :catch_3
    move-exception v16

    goto/16 :goto_e

    :pswitch_5
    iget-object v5, v8, Lf52/x;->K0:Lc72/bf;

    iget-object v13, v8, Lf52/x;->JZ:Lq00/b;

    iget-object v14, v8, Lf52/x;->JX:Lg74/b1;

    iget-object v12, v8, Lf52/x;->CP:Lcom/anthropic/claude/connector/auth/c;

    iget-object v11, v8, Lf52/x;->CN:Lp70/b2;

    iget-object v9, v8, Lf52/x;->CM:Lg74/b1;

    iget-object v7, v8, Lf52/x;->CL:Lp69/g;

    iget-object v0, v8, Lf52/x;->CJ:Lf52/b8;

    move-object/from16 p4, v0

    iget-object v0, v8, Lf52/x;->CH:Landroid/content/Context;

    move-object/from16 p3, v0

    iget-object v3, v8, Lf52/x;->CG:Ljava/lang/String;

    iget-object v0, v8, Lf52/x;->CF:Ljava/lang/String;

    move-object/from16 p1, v0

    :try_start_6
    invoke-static {v4}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_6
    .catch Ljava/util/concurrent/CancellationException; {:try_start_6 .. :try_end_6} :catch_4
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    goto/16 :goto_3

    :catch_4
    move-exception v16

    goto/16 :goto_e

    :pswitch_6
    iget-object v13, v8, Lf52/x;->JZ:Lq00/b;

    iget-object v14, v8, Lf52/x;->JX:Lg74/b1;

    iget-object v12, v8, Lf52/x;->CP:Lcom/anthropic/claude/connector/auth/c;

    iget-object v11, v8, Lf52/x;->CN:Lp70/b2;

    iget-object v9, v8, Lf52/x;->CM:Lg74/b1;

    iget-object v7, v8, Lf52/x;->CL:Lp69/g;

    iget-object v0, v8, Lf52/x;->CK:Ld08/bv;

    move-object/from16 p5, v0

    iget-object v0, v8, Lf52/x;->CJ:Lf52/b8;

    move-object/from16 p4, v0

    iget-object v0, v8, Lf52/x;->CH:Landroid/content/Context;

    move-object/from16 p3, v0

    iget-object v3, v8, Lf52/x;->CG:Ljava/lang/String;

    iget-object v0, v8, Lf52/x;->CF:Ljava/lang/String;

    move-object/from16 p1, v0

    invoke-static {v4}, Lp51/j;->F(Ljava/lang/Object;)V

    goto :goto_0

    :pswitch_7
    invoke-static {v4}, Ld98/fq;->S(Ljava/lang/Object;)Lp70/b2;

    move-result-object v11

    move-object/from16 v0, p1

    iput-object v0, v8, Lf52/x;->CF:Ljava/lang/String;

    iput-object v3, v8, Lf52/x;->CG:Ljava/lang/String;

    move-object/from16 v0, p3

    iput-object v0, v8, Lf52/x;->CH:Landroid/content/Context;

    move-object/from16 v0, p4

    iput-object v0, v8, Lf52/x;->CJ:Lf52/b8;

    move-object/from16 v0, p5

    iput-object v0, v8, Lf52/x;->CK:Ld08/bv;

    iput-object v7, v8, Lf52/x;->CL:Lp69/g;

    iput-object v9, v8, Lf52/x;->CM:Lg74/b1;

    iput-object v11, v8, Lf52/x;->CN:Lp70/b2;

    iput-object v15, v8, Lf52/x;->CP:Lcom/anthropic/claude/connector/auth/c;

    iput-object v9, v8, Lf52/x;->JX:Lg74/b1;

    iget-object v13, v15, Lcom/anthropic/claude/connector/auth/c;->W:Lq00/d;

    iput-object v13, v8, Lf52/x;->JZ:Lq00/b;

    const/4 v0, 0x1

    iput-byte v0, v8, Lf52/x;->K7:B

    invoke-virtual {v13, v6, v8}, Lq00/d;->B(Ljava/lang/Object;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    move-object v12, v15

    move-object v14, v9

    if-eq v0, v1, :cond_11

    :goto_0
    :try_start_7
    iget-object v0, v15, Lcom/anthropic/claude/connector/auth/c;->B5:Lb06/f;
    :try_end_7
    .catch Ljava/util/concurrent/CancellationException; {:try_start_7 .. :try_end_7} :catch_11
    .catchall {:try_start_7 .. :try_end_7} :catchall_4

    if-eqz v0, :cond_0

    :try_start_8
    invoke-virtual {v0}, Lb06/f;->B7()Lg74/b1;

    move-result-object v0

    invoke-static {v0, v9}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0
    :try_end_8
    .catch Ljava/util/concurrent/CancellationException; {:try_start_8 .. :try_end_8} :catch_5
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    goto :goto_1

    :catchall_4
    move-exception v16

    goto/16 :goto_10

    :catch_5
    move-exception v16

    goto/16 :goto_e

    :cond_0
    :try_start_9
    invoke-virtual/range {v23 .. v23}, Lp93/d1;->getValue()Ljava/lang/Object;

    move-result-object v4
    :try_end_9
    .catch Ljava/util/concurrent/CancellationException; {:try_start_9 .. :try_end_9} :catch_11
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    const/4 v0, 0x0

    if-eqz v4, :cond_1

    const/4 v0, 0x1

    :cond_1
    :goto_1
    if-eqz v0, :cond_2

    :try_start_a
    sget-object v5, Lf52/bv;->CH:Lf52/bv;
    :try_end_a
    .catch Ljava/util/concurrent/CancellationException; {:try_start_a .. :try_end_a} :catch_5
    .catchall {:try_start_a .. :try_end_a} :catchall_4

    goto/16 :goto_d

    :cond_2
    :try_start_b
    invoke-static/range {p5 .. p5}, Lf52/b3;->F(Ld08/bv;)Z

    move-result v0
    :try_end_b
    .catch Ljava/util/concurrent/CancellationException; {:try_start_b .. :try_end_b} :catch_11
    .catchall {:try_start_b .. :try_end_b} :catchall_4

    if-eqz v0, :cond_3

    :try_start_c
    iget-object v0, v15, Lcom/anthropic/claude/connector/auth/c;->M:Lf49/j;

    iget-object v4, v0, Lf49/j;->B:Lg21/k;

    sget-object v0, Lf49/g;->C:Lf49/g;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lf49/g;->B0()Lg21/n;

    move-result-object v0

    invoke-static {v4, v0}, Lg21/p;->C(Lg21/r;Lg21/n;)Z

    move-result v0

    if-nez v0, :cond_3

    new-instance v5, Lf52/bw;

    new-instance v3, Ld27/c;

    new-instance v0, Lcom/anthropic/claude/connector/auth/AdditionalAccountsOffException;

    invoke-direct {v0}, Lcom/anthropic/claude/connector/auth/AdditionalAccountsOffException;-><init>()V

    invoke-direct {v3, v0}, Ld27/c;-><init>(Ljava/lang/Throwable;)V

    invoke-direct {v5, v3, v6}, Lf52/bw;-><init>(Ld27/d;Ld08/br;)V
    :try_end_c
    .catch Ljava/util/concurrent/CancellationException; {:try_start_c .. :try_end_c} :catch_5
    .catchall {:try_start_c .. :try_end_c} :catchall_4

    goto/16 :goto_d

    :cond_3
    :try_start_d
    iget-object v0, v15, Lcom/anthropic/claude/connector/auth/c;->C:Lc72/bb;

    move-object/from16 v16, v0

    sget-object v17, Lc72/h;->LR:Lc72/h;

    move-object/from16 v0, p5

    instance-of v0, v0, Ld08/bt;
    :try_end_d
    .catch Ljava/util/concurrent/CancellationException; {:try_start_d .. :try_end_d} :catch_11
    .catchall {:try_start_d .. :try_end_d} :catchall_4

    if-eqz v0, :cond_4

    :try_start_e
    sget-object v18, Lc72/bn;->KC:Lc72/bn;
    :try_end_e
    .catch Ljava/util/concurrent/CancellationException; {:try_start_e .. :try_end_e} :catch_5
    .catchall {:try_start_e .. :try_end_e} :catchall_4

    goto :goto_2

    :cond_4
    :try_start_f
    sget-object v18, Lc72/bn;->KD:Lc72/bn;

    :goto_2
    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v22, 0x1c

    invoke-static/range {v16 .. v22}, Lc72/bb;->G(Lc72/bb;Lc72/h;Lc72/bn;Lp90/b8;Lp80/t;Lc72/s;I)Lc72/bf;

    move-result-object v5

    iget-object v4, v15, Lcom/anthropic/claude/connector/auth/c;->D:Ld08/bb;

    iget-object v0, v15, Lcom/anthropic/claude/connector/auth/c;->G:Lg66/bg;

    iget-object v10, v0, Lg66/bg;->F:Ljava/lang/String;

    move-object/from16 v0, p1

    move-object/from16 v2, p5

    invoke-static {v2, v0, v3}, Ld08/bx;->BL(Ld08/bv;Ljava/lang/String;Ljava/lang/String;)Ld08/v;

    move-result-object v16

    iput-object v0, v8, Lf52/x;->CF:Ljava/lang/String;

    iput-object v3, v8, Lf52/x;->CG:Ljava/lang/String;

    move-object/from16 v0, p3

    iput-object v0, v8, Lf52/x;->CH:Landroid/content/Context;

    move-object/from16 v0, p4

    iput-object v0, v8, Lf52/x;->CJ:Lf52/b8;

    iput-object v6, v8, Lf52/x;->CK:Ld08/bv;

    iput-object v7, v8, Lf52/x;->CL:Lp69/g;

    iput-object v9, v8, Lf52/x;->CM:Lg74/b1;

    iput-object v11, v8, Lf52/x;->CN:Lp70/b2;

    iput-object v12, v8, Lf52/x;->CP:Lcom/anthropic/claude/connector/auth/c;

    iput-object v14, v8, Lf52/x;->JX:Lg74/b1;

    iput-object v13, v8, Lf52/x;->JZ:Lq00/b;

    iput-object v5, v8, Lf52/x;->K0:Lc72/bf;

    const/4 v0, 0x2

    iput-byte v0, v8, Lf52/x;->K7:B

    move-object/from16 v0, v16

    invoke-virtual {v4, v10, v0, v8}, Ld08/bb;->B(Ljava/lang/String;Ld08/v;Lp58/f;)Ljava/lang/Object;

    move-result-object v4
    :try_end_f
    .catch Ljava/util/concurrent/CancellationException; {:try_start_f .. :try_end_f} :catch_11
    .catchall {:try_start_f .. :try_end_f} :catchall_4

    if-eq v4, v1, :cond_11

    :goto_3
    :try_start_10
    check-cast v4, Ld27/g;

    invoke-static {v4}, Lf52/b3;->D(Ld27/g;)Lc72/c2;

    move-result-object v0
    :try_end_10
    .catch Ljava/util/concurrent/CancellationException; {:try_start_10 .. :try_end_10} :catch_f
    .catchall {:try_start_10 .. :try_end_10} :catchall_6

    if-eqz v0, :cond_5

    :try_start_11
    invoke-virtual {v5, v0}, Lc72/bf;->C(Lc72/c2;)V
    :try_end_11
    .catch Ljava/util/concurrent/CancellationException; {:try_start_11 .. :try_end_11} :catch_6
    .catchall {:try_start_11 .. :try_end_11} :catchall_0

    goto :goto_4

    :catch_6
    move-exception v16

    goto/16 :goto_e

    :cond_5
    :goto_4
    :try_start_12
    invoke-static {v4}, Lf16/rj;->L(Ld27/g;)I

    move-result v0
    :try_end_12
    .catch Ljava/util/concurrent/CancellationException; {:try_start_12 .. :try_end_12} :catch_f
    .catchall {:try_start_12 .. :try_end_12} :catchall_6

    const/4 v1, -0x1

    if-eq v0, v1, :cond_16

    if-eqz v0, :cond_8

    :try_start_13
    invoke-virtual {v15, v9}, Lcom/anthropic/claude/connector/auth/c;->G(Lg74/b1;)V

    new-instance v5, Lf52/bw;

    move-object v3, v4

    check-cast v3, Ld27/d;

    sget-object v0, Ld08/br;->CG:Ljava/util/LinkedHashMap;

    instance-of v0, v4, Ld27/b;

    if-eqz v0, :cond_6

    check-cast v4, Ld27/b;

    goto :goto_5

    :cond_6
    const/4 v4, 0x0

    :goto_5
    const/4 v1, 0x0

    if-eqz v4, :cond_7

    iget-object v0, v4, Ld27/b;->CG:Lcom/anthropic/claude/api/errors/b;

    if-eqz v0, :cond_7

    invoke-virtual {v0}, Lcom/anthropic/claude/api/errors/b;->D()Ljava/lang/String;

    move-result-object v1

    :cond_7
    invoke-static {v1}, Li13/t;->L(Ljava/lang/String;)Ld08/br;

    move-result-object v0

    invoke-direct {v5, v3, v0}, Lf52/bw;-><init>(Ld27/d;Ld08/br;)V
    :try_end_13
    .catch Ljava/util/concurrent/CancellationException; {:try_start_13 .. :try_end_13} :catch_6
    .catchall {:try_start_13 .. :try_end_13} :catchall_0

    goto/16 :goto_d

    :cond_8
    move-object v0, v4

    :try_start_14
    check-cast v0, Ld27/f;

    iget-object v0, v0, Ld27/f;->CG:Ljava/lang/Object;

    check-cast v0, Ld08/w;

    invoke-virtual {v0}, Ld08/w;->B39()Ljava/lang/Boolean;

    move-result-object v0

    sget-object v16, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    move-object/from16 v1, v16

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0
    :try_end_14
    .catch Ljava/util/concurrent/CancellationException; {:try_start_14 .. :try_end_14} :catch_f
    .catchall {:try_start_14 .. :try_end_14} :catchall_6

    if-nez v0, :cond_9

    :try_start_15
    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/connector/auth/c;->X()Z

    move-result v0

    if-eqz v0, :cond_9

    iget-object v0, v15, Lcom/anthropic/claude/connector/auth/c;->B:Lc68/b1;

    move-object/from16 v19, v0

    new-instance v10, Lc70/j7;

    invoke-virtual/range {p4 .. p4}, Lf52/b8;->B()Ljava/lang/String;

    move-result-object v18

    invoke-static {v3}, Ld08/ck;->B(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v17

    move-object v1, v4

    check-cast v1, Ld27/f;

    iget-object v1, v1, Ld27/f;->CG:Ljava/lang/Object;

    check-cast v1, Ld08/w;

    invoke-virtual {v1}, Ld08/w;->B38()Ljava/lang/Boolean;

    move-result-object v0

    move-object/from16 v1, v17

    move-object/from16 v5, v18

    const/4 v2, 0x1

    invoke-direct {v10, v5, v1, v0, v2}, Lc70/j7;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;B)V

    move-object/from16 v0, v19

    invoke-static {v0, v10}, Lc68/m;->H(Lc68/b1;Lc70/p;)V
    :try_end_15
    .catch Ljava/util/concurrent/CancellationException; {:try_start_15 .. :try_end_15} :catch_6
    .catchall {:try_start_15 .. :try_end_15} :catchall_0

    :cond_9
    move-object v0, v4

    :try_start_16
    check-cast v0, Ld27/f;

    iget-object v0, v0, Ld27/f;->CG:Ljava/lang/Object;

    check-cast v0, Ld08/w;

    invoke-virtual {v0}, Ld08/w;->B40()Ljava/lang/String;

    move-result-object v10

    check-cast v4, Ld27/f;

    iget-object v0, v4, Ld27/f;->CG:Ljava/lang/Object;

    check-cast v0, Ld08/w;

    invoke-virtual {v0}, Ld08/w;->B39()Ljava/lang/Boolean;

    move-result-object v0

    move-object/from16 v1, v16

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0
    :try_end_16
    .catch Ljava/util/concurrent/CancellationException; {:try_start_16 .. :try_end_16} :catch_f
    .catchall {:try_start_16 .. :try_end_16} :catchall_6

    xor-int/lit8 v5, v0, 0x1

    :try_start_17
    new-instance v0, Lk09/c2;

    invoke-direct {v0, v10, v6}, Lk09/c2;-><init>(Ljava/lang/String;I)V

    move-object/from16 v1, v23

    invoke-virtual {v1, v0}, Lp93/d1;->Q(Ljava/lang/Object;)V

    iput-object v6, v8, Lf52/x;->CF:Ljava/lang/String;

    iput-object v6, v8, Lf52/x;->CG:Ljava/lang/String;

    iput-object v6, v8, Lf52/x;->CH:Landroid/content/Context;

    iput-object v6, v8, Lf52/x;->CJ:Lf52/b8;

    iput-object v6, v8, Lf52/x;->CK:Ld08/bv;

    iput-object v7, v8, Lf52/x;->CL:Lp69/g;

    iput-object v9, v8, Lf52/x;->CM:Lg74/b1;

    iput-object v11, v8, Lf52/x;->CN:Lp70/b2;

    iput-object v12, v8, Lf52/x;->CP:Lcom/anthropic/claude/connector/auth/c;

    iput-object v14, v8, Lf52/x;->JX:Lg74/b1;

    iput-object v13, v8, Lf52/x;->JZ:Lq00/b;

    iput-object v6, v8, Lf52/x;->K0:Lc72/bf;

    iput-object v10, v8, Lf52/x;->K1:Ljava/lang/String;

    iput v5, v8, Lf52/x;->K4:I

    const/4 v0, 0x3

    iput-byte v0, v8, Lf52/x;->K7:B
    :try_end_17
    .catch Ljava/util/concurrent/CancellationException; {:try_start_17 .. :try_end_17} :catch_e
    .catchall {:try_start_17 .. :try_end_17} :catchall_6

    move-object/from16 v16, v10

    move-object/from16 v17, p3

    move-object/from16 v18, v3

    move-object/from16 v19, p1

    move-object/from16 v20, p4

    move/from16 v26, v5

    move-object/from16 v27, v7

    move-object/from16 v28, v9

    move-object/from16 v30, p8

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x1

    const/16 v25, 0x0

    const/16 v29, 0x0

    const/16 v31, 0x22e0

    :try_start_18
    invoke-static/range {v15 .. v31}, Lcom/anthropic/claude/connector/auth/c;->BD(Lcom/anthropic/claude/connector/auth/c;Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lf52/b8;Ljava/lang/String;Ljava/lang/String;ZZZZLp69/g;Lg74/b1;Lp69/b;Lp58/f;I)Ljava/lang/Object;

    move-result-object v4
    :try_end_18
    .catch Ljava/util/concurrent/CancellationException; {:try_start_18 .. :try_end_18} :catch_d
    .catchall {:try_start_18 .. :try_end_18} :catchall_5

    move-object/from16 v0, v32

    if-eq v4, v0, :cond_11

    :goto_6
    move-object v3, v4

    :try_start_19
    check-cast v3, Lf52/q;

    invoke-interface {v3}, Lf52/q;->B()Ld27/g;

    move-result-object v2

    instance-of v0, v3, Lf52/p;
    :try_end_19
    .catch Ljava/util/concurrent/CancellationException; {:try_start_19 .. :try_end_19} :catch_a
    .catchall {:try_start_19 .. :try_end_19} :catchall_3

    iget-object v4, v15, Lcom/anthropic/claude/connector/auth/c;->F:Lk08/bk;

    move-object/from16 v1, v32

    if-eqz v0, :cond_d

    :try_start_1a
    iput-object v6, v8, Lf52/x;->CF:Ljava/lang/String;

    iput-object v6, v8, Lf52/x;->CG:Ljava/lang/String;

    iput-object v6, v8, Lf52/x;->CH:Landroid/content/Context;

    iput-object v6, v8, Lf52/x;->CJ:Lf52/b8;

    iput-object v6, v8, Lf52/x;->CK:Ld08/bv;

    iput-object v7, v8, Lf52/x;->CL:Lp69/g;

    iput-object v9, v8, Lf52/x;->CM:Lg74/b1;

    iput-object v11, v8, Lf52/x;->CN:Lp70/b2;

    iput-object v12, v8, Lf52/x;->CP:Lcom/anthropic/claude/connector/auth/c;

    iput-object v14, v8, Lf52/x;->JX:Lg74/b1;

    iput-object v13, v8, Lf52/x;->JZ:Lq00/b;

    iput-object v6, v8, Lf52/x;->K0:Lc72/bf;

    iput-object v10, v8, Lf52/x;->K1:Ljava/lang/String;

    iput-object v3, v8, Lf52/x;->K2:Lf52/q;

    iput-object v6, v8, Lf52/x;->K3:Ld27/d;

    iput v5, v8, Lf52/x;->K4:I

    const/4 v0, 0x4

    iput-byte v0, v8, Lf52/x;->K7:B

    invoke-static {v4, v8}, Lk08/bk;->B2(Lk08/bk;Lp58/f;)Ljava/lang/Object;

    move-result-object v0
    :try_end_1a
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1a .. :try_end_1a} :catch_8
    .catchall {:try_start_1a .. :try_end_1a} :catchall_3

    if-eq v0, v1, :cond_11

    :goto_7
    move-object v0, v3

    :try_start_1b
    check-cast v0, Lf52/p;

    const/4 v1, 0x0

    if-eqz v5, :cond_a

    const/4 v1, 0x1

    :cond_a
    invoke-virtual {v15, v0, v10, v1, v7}, Lcom/anthropic/claude/connector/auth/c;->B1(Lf52/p;Ljava/lang/String;ZLp69/g;)V

    check-cast v3, Lf52/p;

    invoke-static {v3}, Lf52/f;->H(Lf52/p;)I

    move-result v0

    const/4 v1, -0x1

    if-eq v0, v1, :cond_c

    if-eqz v0, :cond_b

    new-instance v5, Lf52/bt;

    invoke-direct {v5, v10}, Lf52/bt;-><init>(Ljava/lang/String;)V
    :try_end_1b
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1b .. :try_end_1b} :catch_7
    .catchall {:try_start_1b .. :try_end_1b} :catchall_2

    goto/16 :goto_d

    :catch_7
    move-exception v16

    goto/16 :goto_e

    :cond_b
    :try_start_1c
    new-instance v5, Lf52/bx;

    invoke-direct {v5, v10}, Lf52/bx;-><init>(Ljava/lang/String;)V

    goto/16 :goto_d

    :cond_c
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    throw v0
    :try_end_1c
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1c .. :try_end_1c} :catch_7
    .catchall {:try_start_1c .. :try_end_1c} :catchall_2

    :catch_8
    move-exception v16

    goto/16 :goto_e

    :cond_d
    :try_start_1d
    instance-of v0, v2, Ld27/d;
    :try_end_1d
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1d .. :try_end_1d} :catch_a
    .catchall {:try_start_1d .. :try_end_1d} :catchall_3

    if-eqz v0, :cond_e

    :try_start_1e
    iput-object v6, v8, Lf52/x;->CF:Ljava/lang/String;

    iput-object v6, v8, Lf52/x;->CG:Ljava/lang/String;

    iput-object v6, v8, Lf52/x;->CH:Landroid/content/Context;

    iput-object v6, v8, Lf52/x;->CJ:Lf52/b8;

    iput-object v6, v8, Lf52/x;->CK:Ld08/bv;

    iput-object v6, v8, Lf52/x;->CL:Lp69/g;

    iput-object v9, v8, Lf52/x;->CM:Lg74/b1;

    iput-object v11, v8, Lf52/x;->CN:Lp70/b2;

    iput-object v12, v8, Lf52/x;->CP:Lcom/anthropic/claude/connector/auth/c;

    iput-object v14, v8, Lf52/x;->JX:Lg74/b1;

    iput-object v13, v8, Lf52/x;->JZ:Lq00/b;

    iput-object v6, v8, Lf52/x;->K0:Lc72/bf;

    iput-object v10, v8, Lf52/x;->K1:Ljava/lang/String;

    iput-object v6, v8, Lf52/x;->K2:Lf52/q;

    move-object v0, v2

    check-cast v0, Ld27/d;

    iput-object v0, v8, Lf52/x;->K3:Ld27/d;

    iput v5, v8, Lf52/x;->K4:I

    const/4 v0, 0x5

    iput-byte v0, v8, Lf52/x;->K7:B

    invoke-static {v4, v8}, Lk08/bk;->B2(Lk08/bk;Lp58/f;)Ljava/lang/Object;

    move-result-object v0
    :try_end_1e
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1e .. :try_end_1e} :catch_8
    .catchall {:try_start_1e .. :try_end_1e} :catchall_3

    if-eq v0, v1, :cond_11

    :goto_8
    :try_start_1f
    invoke-virtual {v15, v9}, Lcom/anthropic/claude/connector/auth/c;->G(Lg74/b1;)V

    new-instance v5, Lf52/bs;

    check-cast v2, Ld27/d;

    invoke-direct {v5, v2, v10}, Lf52/bs;-><init>(Ld27/d;Ljava/lang/String;)V
    :try_end_1f
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1f .. :try_end_1f} :catch_1
    .catchall {:try_start_1f .. :try_end_1f} :catchall_1

    goto/16 :goto_d

    :cond_e
    :try_start_20
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    check-cast v2, Ld27/f;

    iget-object v2, v2, Ld27/f;->CG:Ljava/lang/Object;

    check-cast v2, Ld08/cx;

    invoke-virtual {v2}, Ld08/cx;->B39()Ljava/lang/Boolean;

    move-result-object v0

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    move-object/from16 v1, v32

    if-eqz v0, :cond_f

    iput-object v6, v8, Lf52/x;->CF:Ljava/lang/String;

    iput-object v6, v8, Lf52/x;->CG:Ljava/lang/String;

    iput-object v6, v8, Lf52/x;->CH:Landroid/content/Context;

    iput-object v6, v8, Lf52/x;->CJ:Lf52/b8;

    iput-object v6, v8, Lf52/x;->CK:Ld08/bv;

    iput-object v6, v8, Lf52/x;->CL:Lp69/g;

    iput-object v9, v8, Lf52/x;->CM:Lg74/b1;

    iput-object v11, v8, Lf52/x;->CN:Lp70/b2;

    iput-object v12, v8, Lf52/x;->CP:Lcom/anthropic/claude/connector/auth/c;

    iput-object v14, v8, Lf52/x;->JX:Lg74/b1;

    iput-object v13, v8, Lf52/x;->JZ:Lq00/b;

    iput-object v6, v8, Lf52/x;->K0:Lc72/bf;

    iput-object v10, v8, Lf52/x;->K1:Ljava/lang/String;

    iput-object v6, v8, Lf52/x;->K2:Lf52/q;

    iput-object v6, v8, Lf52/x;->K3:Ld27/d;

    iput v5, v8, Lf52/x;->K4:I

    const/4 v0, 0x6

    iput-byte v0, v8, Lf52/x;->K7:B

    new-instance v0, Lf34/m9;

    const/16 v2, 0xb

    invoke-direct {v0, v15, v8, v2}, Lf34/m9;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {v15, v10, v7, v0}, Lcom/anthropic/claude/connector/auth/c;->B2(Ljava/lang/String;Lp69/g;Lf34/m9;)Ljava/lang/Object;

    move-result-object v0
    :try_end_20
    .catch Ljava/util/concurrent/CancellationException; {:try_start_20 .. :try_end_20} :catch_a
    .catchall {:try_start_20 .. :try_end_20} :catchall_3

    if-eq v0, v1, :cond_11

    :goto_9
    const/4 v0, 0x1

    :try_start_21
    iput-boolean v0, v11, Lp70/b2;->CF:Z

    new-instance v5, Lf52/br;

    invoke-direct {v5, v10}, Lf52/br;-><init>(Ljava/lang/String;)V
    :try_end_21
    .catch Ljava/util/concurrent/CancellationException; {:try_start_21 .. :try_end_21} :catch_9
    .catchall {:try_start_21 .. :try_end_21} :catchall_0

    goto/16 :goto_d

    :catch_9
    move-exception v16

    goto/16 :goto_e

    :catch_a
    move-exception v16

    goto/16 :goto_e

    :cond_f
    :try_start_22
    invoke-virtual {v2}, Ld08/cx;->B38()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_10

    invoke-virtual {v2}, Ld08/cx;->B41()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_10

    iput-object v6, v8, Lf52/x;->CF:Ljava/lang/String;

    iput-object v6, v8, Lf52/x;->CG:Ljava/lang/String;

    iput-object v6, v8, Lf52/x;->CH:Landroid/content/Context;

    iput-object v6, v8, Lf52/x;->CJ:Lf52/b8;

    iput-object v6, v8, Lf52/x;->CK:Ld08/bv;

    iput-object v6, v8, Lf52/x;->CL:Lp69/g;

    iput-object v9, v8, Lf52/x;->CM:Lg74/b1;

    iput-object v11, v8, Lf52/x;->CN:Lp70/b2;

    iput-object v12, v8, Lf52/x;->CP:Lcom/anthropic/claude/connector/auth/c;

    iput-object v14, v8, Lf52/x;->JX:Lg74/b1;

    iput-object v13, v8, Lf52/x;->JZ:Lq00/b;

    iput-object v6, v8, Lf52/x;->K0:Lc72/bf;

    iput-object v10, v8, Lf52/x;->K1:Ljava/lang/String;

    iput-object v6, v8, Lf52/x;->K2:Lf52/q;

    iput-object v6, v8, Lf52/x;->K3:Ld27/d;

    iput v5, v8, Lf52/x;->K4:I

    const/16 v0, 0x8

    iput-byte v0, v8, Lf52/x;->K7:B

    invoke-static {v4, v8}, Lk08/bk;->B2(Lk08/bk;Lp58/f;)Ljava/lang/Object;

    move-result-object v0
    :try_end_22
    .catch Ljava/util/concurrent/CancellationException; {:try_start_22 .. :try_end_22} :catch_b
    .catchall {:try_start_22 .. :try_end_22} :catchall_3

    if-eq v0, v1, :cond_11

    :goto_a
    :try_start_23
    new-instance v5, Lf52/bx;

    invoke-direct {v5, v10}, Lf52/bx;-><init>(Ljava/lang/String;)V
    :try_end_23
    .catch Ljava/util/concurrent/CancellationException; {:try_start_23 .. :try_end_23} :catch_9
    .catchall {:try_start_23 .. :try_end_23} :catchall_0

    goto :goto_d

    :catch_b
    move-exception v16

    goto :goto_e

    :cond_10
    :try_start_24
    iput-object v6, v8, Lf52/x;->CF:Ljava/lang/String;

    iput-object v6, v8, Lf52/x;->CG:Ljava/lang/String;

    iput-object v6, v8, Lf52/x;->CH:Landroid/content/Context;

    iput-object v6, v8, Lf52/x;->CJ:Lf52/b8;

    iput-object v6, v8, Lf52/x;->CK:Ld08/bv;

    iput-object v7, v8, Lf52/x;->CL:Lp69/g;

    iput-object v9, v8, Lf52/x;->CM:Lg74/b1;

    iput-object v11, v8, Lf52/x;->CN:Lp70/b2;

    iput-object v12, v8, Lf52/x;->CP:Lcom/anthropic/claude/connector/auth/c;

    iput-object v14, v8, Lf52/x;->JX:Lg74/b1;

    iput-object v13, v8, Lf52/x;->JZ:Lq00/b;

    iput-object v6, v8, Lf52/x;->K0:Lc72/bf;

    iput-object v10, v8, Lf52/x;->K1:Ljava/lang/String;

    iput-object v6, v8, Lf52/x;->K2:Lf52/q;

    iput-object v6, v8, Lf52/x;->K3:Ld27/d;

    iput v5, v8, Lf52/x;->K4:I

    const/4 v0, 0x7

    iput-byte v0, v8, Lf52/x;->K7:B

    invoke-static {v4, v8}, Lk08/bk;->B2(Lk08/bk;Lp58/f;)Ljava/lang/Object;

    move-result-object v0
    :try_end_24
    .catch Ljava/util/concurrent/CancellationException; {:try_start_24 .. :try_end_24} :catch_b
    .catchall {:try_start_24 .. :try_end_24} :catchall_3

    if-ne v0, v1, :cond_12

    :cond_11
    return-object v32

    :cond_12
    :goto_b
    :try_start_25
    invoke-virtual {v15, v9}, Lcom/anthropic/claude/connector/auth/c;->G(Lg74/b1;)V

    if-eqz v7, :cond_14

    new-instance v3, Lf52/bk;

    const/4 v0, 0x0

    if-eqz v5, :cond_13

    const/4 v0, 0x1

    :cond_13
    invoke-direct {v3, v0}, Lf52/bk;-><init>(Z)V

    invoke-interface {v7, v3}, Lp69/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_25
    .catch Ljava/util/concurrent/CancellationException; {:try_start_25 .. :try_end_25} :catch_c
    .catchall {:try_start_25 .. :try_end_25} :catchall_1

    goto :goto_c

    :catch_c
    move-exception v16

    goto :goto_e

    :cond_14
    :goto_c
    :try_start_26
    new-instance v5, Lf52/bt;

    invoke-direct {v5, v10}, Lf52/bt;-><init>(Ljava/lang/String;)V
    :try_end_26
    .catch Ljava/util/concurrent/CancellationException; {:try_start_26 .. :try_end_26} :catch_c
    .catchall {:try_start_26 .. :try_end_26} :catchall_1

    :goto_d
    invoke-interface {v13, v6}, Lq00/b;->S(Ljava/lang/Object;)V

    iget-boolean v0, v11, Lp70/b2;->CF:Z

    if-eqz v0, :cond_15

    invoke-virtual {v15, v9}, Lcom/anthropic/claude/connector/auth/c;->G(Lg74/b1;)V

    :cond_15
    return-object v5

    :catchall_5
    move-exception v16

    goto :goto_10

    :catch_d
    move-exception v16

    goto :goto_e

    :catchall_6
    move-exception v16

    goto :goto_10

    :catch_e
    move-exception v16

    goto :goto_e

    :catch_f
    move-exception v16

    goto :goto_e

    :cond_16
    :try_start_27
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    throw v0
    :try_end_27
    .catch Ljava/util/concurrent/CancellationException; {:try_start_27 .. :try_end_27} :catch_10
    .catchall {:try_start_27 .. :try_end_27} :catchall_5

    :catch_10
    move-exception v16

    goto :goto_e

    :catch_11
    move-exception v16

    :goto_e
    :try_start_28
    iget-object v0, v12, Lcom/anthropic/claude/connector/auth/c;->B5:Lb06/f;

    const/4 v1, 0x0

    if-eqz v0, :cond_17

    invoke-virtual {v0}, Lb06/f;->B7()Lg74/b1;

    move-result-object v0

    invoke-static {v0, v14}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_17

    const/4 v1, 0x1

    :cond_17
    if-nez v1, :cond_18

    iget-object v0, v12, Lcom/anthropic/claude/connector/auth/c;->B5:Lb06/f;

    if-nez v0, :cond_19

    invoke-virtual {v12}, Lcom/anthropic/claude/connector/auth/c;->F()V

    goto :goto_f

    :cond_18
    invoke-virtual {v12}, Lcom/anthropic/claude/connector/auth/c;->BF()V

    :cond_19
    :goto_f
    throw v16
    :try_end_28
    .catchall {:try_start_28 .. :try_end_28} :catchall_0

    :goto_10
    invoke-interface {v13, v6}, Lq00/b;->S(Ljava/lang/Object;)V

    throw v16

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final Q()Lf52/c0;
    .locals 2

    iget-object v0, p0, Lcom/anthropic/claude/connector/auth/c;->B5:Lb06/f;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lb06/f;->B6()Lf52/c0;

    move-result-object v0

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    iget-object v0, p0, Lcom/anthropic/claude/connector/auth/c;->B6:Lf52/c0;

    if-eqz v0, :cond_1

    invoke-virtual {p0, v0}, Lcom/anthropic/claude/connector/auth/c;->Z(Lf52/c0;)Z

    move-result v1

    if-nez v1, :cond_1

    return-object v0

    :cond_1
    const/4 v0, 0x0

    return-object v0
.end method

.method public final R(Lf52/s;Lf52/z;)Ljava/lang/Object;
    .locals 3

    iget-object v2, p2, Lf52/z;->CH:Ljava/lang/Object;

    invoke-static {v2}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p2, Lf52/z;->CK:Z

    if-eqz v0, :cond_0

    iget-object p1, p2, Lf52/z;->CG:Lf52/s;

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, Lf52/s;->D()Lp90/bd;

    move-result-object v0

    iput-object p1, p2, Lf52/z;->CG:Lf52/s;

    const/4 v1, 0x1

    iput-boolean v1, p2, Lf52/z;->CK:Z

    invoke-interface {v0, p2}, Lp90/bd;->B(Lp58/f;)Ljava/lang/Object;

    move-result-object v2

    sget-object v0, Lp59/b;->CF:Lp59/b;

    if-ne v2, v0, :cond_1

    return-object v0

    :cond_1
    :goto_0
    instance-of v0, v2, Lk08/b7;

    if-eqz v0, :cond_2

    check-cast v2, Lk08/b7;

    goto :goto_1

    :cond_2
    const/4 v2, 0x0

    :goto_1
    const/4 v1, 0x0

    if-nez v2, :cond_3

    return-object v1

    :cond_3
    invoke-virtual {p1}, Lf52/s;->K()Z

    move-result v0

    if-eqz v0, :cond_5

    iget-object v0, p0, Lcom/anthropic/claude/connector/auth/c;->B5:Lb06/f;

    if-nez v0, :cond_5

    iget-object v0, p0, Lcom/anthropic/claude/connector/auth/c;->W:Lq00/d;

    invoke-virtual {v0}, Lq00/d;->J()Z

    move-result v0

    if-nez v0, :cond_5

    invoke-virtual {v2}, Lk08/b7;->B8()Ld08/c6;

    move-result-object v0

    invoke-static {v0}, Lf04/fs;->BP(Ld08/c6;)Z

    move-result v0

    if-nez v0, :cond_4

    sget-object v0, Lf52/bj;->CH:Lf52/bj;

    return-object v0

    :cond_4
    invoke-virtual {p1}, Lf52/s;->F()Ljava/lang/String;

    move-result-object v0

    iget-object p0, p0, Lcom/anthropic/claude/connector/auth/c;->S:Ld08/bq;

    invoke-virtual {p0, v0, v1}, Ld08/bq;->B(Ljava/lang/String;Z)V

    sget-object v0, Lf52/bf;->CH:Lf52/bf;

    return-object v0

    :cond_5
    return-object v1
.end method

.method public final S(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lp69/b;ZLe37/b1;)Ljava/lang/Object;
    .locals 22

    move-object/from16 v9, p1

    move-object/from16 v8, p7

    iget-object v1, v8, Le37/b1;->CJ:Ljava/lang/Object;

    invoke-static {v1}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-byte v0, v8, Le37/b1;->CL:B

    sget-object v21, Lp59/b;->CF:Lp59/b;

    move-object/from16 v11, p0

    const/4 v2, 0x1

    const/4 v6, 0x0

    if-eqz v0, :cond_1

    iget-boolean v3, v8, Le37/b1;->CH:Z

    move/from16 p6, v3

    if-ne v0, v2, :cond_0

    iget-object v10, v8, Le37/b1;->CN:Ljava/lang/Object;

    check-cast v10, Ljava/lang/String;

    iget-object v0, v8, Le37/b1;->CM:Ljava/lang/Object;

    move-object/from16 p5, v0

    check-cast p5, Lp69/b;

    iget-object v9, v8, Le37/b1;->CP:Ljava/lang/Object;

    check-cast v9, Ljava/lang/String;

    goto/16 :goto_0

    :cond_0
    iget-object v3, v8, Le37/b1;->CG:Ljava/lang/Object;

    check-cast v3, Ld27/g;

    goto/16 :goto_1

    :cond_1
    const/4 v10, 0x0

    if-nez p6, :cond_2

    iget-object v0, v11, Lcom/anthropic/claude/connector/auth/c;->F:Lk08/bk;

    invoke-virtual {v0, v9}, Lk08/bk;->J(Ljava/lang/String;)Ld08/c6;

    move-result-object v0

    if-eqz v0, :cond_2

    invoke-static {v0, v6}, Ld08/bx;->BC(Ld08/c6;Z)Ld08/b8;

    move-result-object v0

    invoke-virtual {v0}, Ld08/b8;->B38()Ld08/d;

    move-result-object v0

    if-eqz v0, :cond_2

    invoke-static {v0}, Ld08/bx;->G(Ld08/d;)Ljava/lang/String;

    move-result-object v10

    :cond_2
    iget-object v0, v11, Lcom/anthropic/claude/connector/auth/c;->M:Lf49/j;

    iget-object v0, v0, Lf49/j;->B:Lg21/k;

    sget-object v1, Lf49/g;->C:Lf49/g;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lf49/g;->N()Lg21/n;

    move-result-object v1

    invoke-static {v0, v1}, Lg21/p;->N(Lg21/r;Lg21/n;)Z

    move-result v0

    if-nez v0, :cond_3

    sget-object p4, Lp52/b9;->CF:Lp52/b9;

    :cond_3
    iput-object v9, v8, Le37/b1;->CP:Ljava/lang/Object;

    move-object/from16 v0, p5

    iput-object v0, v8, Le37/b1;->CM:Ljava/lang/Object;

    iput-object v10, v8, Le37/b1;->CN:Ljava/lang/Object;

    move/from16 v0, p6

    iput-boolean v0, v8, Le37/b1;->CH:Z

    iput-byte v2, v8, Le37/b1;->CL:B

    new-instance v7, Lb7/m;

    const/16 v0, 0x1b

    invoke-direct {v7, v0}, Lb7/m;-><init>(B)V

    new-instance v13, Lp70/b7;

    invoke-direct {v13}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ld27/q;

    const/4 v1, 0x6

    const-wide/16 v2, 0x3e8

    const-wide/16 v4, 0x0

    invoke-direct/range {v0 .. v5}, Ld27/q;-><init>(IJJ)V

    new-instance v3, Lc86/v;

    invoke-direct {v3, v7}, Lc86/v;-><init>(Lb7/m;)V

    new-instance v1, Ld08/bc_;

    invoke-direct {v1, v13, v6}, Ld08/bc_;-><init>(Lp70/b7;B)V

    new-instance v12, Ld08/bd;

    iget-object v14, v11, Lcom/anthropic/claude/connector/auth/c;->D:Ld08/bb;

    move-object/from16 v15, p2

    move-object/from16 v16, p3

    move-object/from16 v17, p4

    move/from16 v18, p6

    move-object/from16 v19, v7

    invoke-direct/range {v12 .. v19}, Ld08/bd;-><init>(Lp70/b7;Ld08/bb;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ZLb7/m;)V

    move-object v13, v0

    move-object v14, v3

    move-object/from16 v17, v1

    move-object/from16 v18, v12

    move-object/from16 v19, p7

    const/4 v12, 0x4

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v20, 0x38

    invoke-static/range {v12 .. v20}, Ld27/n;->B2(ILd27/s;Lp69/g;Ljava/lang/Long;Lp74/f;Lp69/j;Lp69/g;Lp58/f;I)Ljava/lang/Object;

    move-result-object v1

    move-object/from16 v0, v21

    if-eq v1, v0, :cond_6

    :goto_0
    move-object v3, v1

    check-cast v3, Ld27/g;

    invoke-static {v3}, Lc68/p;->B2(Ld27/g;)I

    move-result v0

    const/4 v1, -0x1

    if-eq v0, v1, :cond_c

    if-eqz v0, :cond_9

    instance-of v5, v3, Ld27/b;

    if-eqz v5, :cond_4

    invoke-interface/range {p5 .. p5}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_4

    new-instance v0, Lf52/j;

    move-object v1, v3

    check-cast v1, Ld27/b;

    iget-object v1, v1, Ld27/b;->CG:Lcom/anthropic/claude/api/errors/b;

    invoke-virtual {v1}, Lcom/anthropic/claude/api/errors/b;->D()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v9, v1}, Lf52/j;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v1, v11, Lcom/anthropic/claude/connector/auth/c;->B4:Lp93/d1;

    invoke-virtual {v1, v6, v0}, Lp93/d1;->R(Ljava/lang/Object;Ljava/lang/Object;)Z

    :cond_4
    const/4 v4, 0x0

    if-eqz v5, :cond_5

    move-object v4, v3

    check-cast v4, Ld27/b;

    :cond_5
    const/4 v1, 0x0

    if-eqz v4, :cond_8

    iput-object v6, v8, Le37/b1;->CP:Ljava/lang/Object;

    iput-object v6, v8, Le37/b1;->CM:Ljava/lang/Object;

    iput-object v6, v8, Le37/b1;->CN:Ljava/lang/Object;

    iput-object v3, v8, Le37/b1;->CG:Ljava/lang/Object;

    move/from16 v0, p6

    iput-boolean v0, v8, Le37/b1;->CH:Z

    const/4 v0, 0x2

    iput-byte v0, v8, Le37/b1;->CL:B

    new-instance v0, Lf33/cb2;

    invoke-direct {v0, v11, v8}, Lf33/cb2;-><init>(Lcom/anthropic/claude/connector/auth/c;Lp58/f;)V

    invoke-static {v9, v10, v4, v0}, Lcom/anthropic/claude/connector/auth/c;->T(Ljava/lang/String;Ljava/lang/String;Ld27/b;Lf33/cb2;)Ljava/lang/Object;

    move-result-object v1

    move-object/from16 v0, v21

    if-ne v1, v0, :cond_7

    :cond_6
    return-object v21

    :cond_7
    :goto_1
    check-cast v1, Lf52/d;

    :cond_8
    check-cast v3, Ld27/d;

    invoke-static {v3}, Ld27/n;->B0(Ld27/d;)Ljava/lang/Throwable;

    move-result-object v2

    new-instance v0, Lcom/anthropic/claude/connector/auth/McpAuthException$ExchangeFailed;

    const/4 v4, 0x0

    const/16 v5, 0x8

    invoke-direct/range {v0 .. v5}, Lcom/anthropic/claude/connector/auth/McpAuthException$ExchangeFailed;-><init>(Lf52/d;Ljava/lang/Throwable;Ld27/d;ZI)V

    throw v0

    :cond_9
    check-cast v3, Ld27/f;

    iget-object v3, v3, Ld27/f;->CG:Ljava/lang/Object;

    check-cast v3, Ld08/m;

    invoke-virtual {v3}, Ld08/m;->B40()Ljava/lang/Boolean;

    move-result-object v0

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_a

    return-object v3

    :cond_a
    invoke-static {v3}, Ld08/bx;->J(Ld08/m;)Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_b

    new-instance v1, Lf52/b;

    const/16 v2, 0x14

    invoke-direct {v1, v2, v9, v0, v10}, Lf52/b;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    :cond_b
    invoke-virtual {v3}, Ld08/m;->B38()Ljava/lang/String;

    move-result-object v0

    const-string v2, "mcp_oauth_google_no_data_permissions"

    invoke-static {v0, v2}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    new-instance v0, Lcom/anthropic/claude/connector/auth/McpAuthException$ExchangeFailed;

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v5, 0x6

    invoke-direct/range {v0 .. v5}, Lcom/anthropic/claude/connector/auth/McpAuthException$ExchangeFailed;-><init>(Lf52/d;Ljava/lang/Throwable;Ld27/d;ZI)V

    throw v0

    :cond_c
    invoke-static {}, Lo80/k;->X()V

    return-object v6
.end method

.method public final X()Z
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/connector/auth/c;->H:Lg12/z;

    invoke-static {p0}, Lp90/b9;->BC(Lp90/b8;)Z

    move-result v0

    return v0
.end method

.method public final Z(Lf52/c0;)Z
    .locals 4

    iget-object p0, p0, Lcom/anthropic/claude/connector/auth/c;->N:Lg62/c;

    invoke-interface {p0}, Lg62/c;->D()J

    move-result-wide v0

    invoke-virtual {p1}, Lf52/c0;->B39()J

    move-result-wide v2

    sub-long/2addr v0, v2

    const-wide/32 v2, 0x1b7740

    cmp-long v0, v0, v2

    if-lez v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method
