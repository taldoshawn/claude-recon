.class public abstract Lcom/anthropic/claude/design/draganddrop/b;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final B(Li9/d;Lh9/m;I)V
    .locals 4

    check-cast p1, Lh9/bf;

    const v0, 0x3bb6cdfe

    invoke-virtual {p1, v0}, Lh9/bf;->CG(I)Lh9/m;

    and-int/lit8 v0, p2, 0x6

    move v3, p2

    if-nez v0, :cond_1

    invoke-virtual {p1, p0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/4 v3, 0x2

    if-eqz v0, :cond_0

    const/4 v3, 0x4

    :cond_0
    or-int/2addr v3, p2

    :cond_1
    and-int/lit8 v0, v3, 0x3

    const/4 v1, 0x0

    const/4 v2, 0x2

    if-eq v0, v2, :cond_2

    const/4 v1, 0x1

    :cond_2
    and-int/lit8 v0, v3, 0x1

    invoke-virtual {p1, v1, v0}, Lh9/bf;->C1(ZI)Z

    move-result v0

    if-eqz v0, :cond_3

    and-int/lit8 v0, v3, 0xe

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {p0, p1, v0}, Li9/d;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_3
    invoke-virtual {p1}, Lh9/bf;->C4()V

    :goto_0
    invoke-virtual {p1}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_4

    new-instance v1, Ld2/f1;

    const/16 v2, 0xc

    invoke-direct {v1, p0, p2, v2}, Ld2/f1;-><init>(Li9/d;IB)V

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_4
    return-void
.end method

.method public static final C(Lh9/c6;Lh9/c6;Lh9/c6;Lp70/b2;Landroid/content/Context;Ld6/h;Z)Ld6/h;
    .locals 10

    move/from16 v5, p6

    move-object v6, p4

    move-object p4, p3

    invoke-virtual {p5}, Ld6/h;->D()I

    move-result v0

    invoke-static {v0}, Lcom/anthropic/claude/design/draganddrop/b;->D(I)Lg92/c;

    move-result-object p3

    invoke-interface {p0}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lg92/bn;

    iget-object v0, v3, Lg92/bn;->B:Lp69/b;

    invoke-interface {v0}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    sget-object p6, Lg92/c;->CF:Lg92/c;

    const/4 v2, 0x2

    const/4 v4, 0x0

    if-eqz v0, :cond_2

    sget-object v0, Lg92/h;->B:Lh9/b7;

    invoke-virtual {p3}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    const/4 v1, 0x1

    if-eq v0, v1, :cond_0

    if-eq v0, v2, :cond_0

    iget-object v0, v3, Lg92/bn;->K:Lp69/b;

    invoke-interface {v0}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_2

    :cond_0
    move-object/from16 v0, p6

    const/4 v1, 0x0

    if-ne p3, v0, :cond_1

    iget-object v0, v3, Lg92/bn;->C:Lp69/b;

    invoke-interface {v0}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_1

    const/4 v1, 0x1

    :cond_1
    if-ne v1, v5, :cond_2

    new-instance v4, Ld54/v7;

    invoke-direct {v4, v3, p3, v1}, Ld54/v7;-><init>(Lg92/bn;Lg92/c;Z)V

    :cond_2
    if-nez v4, :cond_3

    return-object p5

    :cond_3
    if-nez v5, :cond_11

    new-instance v0, Lf80/m;

    new-instance v1, Lf44/pw;

    const/16 v2, 0x19

    invoke-direct {v1, p0, v2}, Lf44/pw;-><init>(Lh9/c6;B)V

    invoke-interface {p0}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lg92/bn;

    iget-object v2, v2, Lg92/bn;->D:Lp69/g;

    invoke-interface {p1}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lg92/ck;

    invoke-virtual {v3, p5}, Lg92/ck;->C(Ld6/h;)Lg92/ck;

    move-result-object v3

    new-instance v4, Lf44/pw;

    const/16 v5, 0x1a

    invoke-direct {v4, p0, v5}, Lf44/pw;-><init>(Lh9/c6;B)V

    new-instance v5, Lg90/n;

    const/16 v6, 0xc

    invoke-direct {v5, p0, p3, v6}, Lg90/n;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    const/4 v6, 0x4

    invoke-direct/range {v0 .. v6}, Lf80/m;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-interface {p2}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lcom/anthropic/claude/design/draganddrop/c;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v0}, Lf80/m;->L()Lp69/b;

    move-result-object v1

    check-cast v1, Lf44/pw;

    invoke-virtual {v1}, Lf44/pw;->invoke()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lp69/k;

    invoke-virtual {v0}, Lf80/m;->M()Lp69/b;

    move-result-object v1

    check-cast v1, Lg90/n;

    invoke-virtual {v1}, Lg90/n;->invoke()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lp69/g;

    new-instance v1, Ld69/ft;

    const/4 v2, 0x0

    if-eqz v8, :cond_4

    const/4 v2, 0x1

    :cond_4
    const/4 v3, 0x0

    if-eqz v8, :cond_5

    const/4 v3, 0x1

    :cond_5
    const/4 v4, 0x0

    if-eqz p1, :cond_6

    const/4 v4, 0x1

    :cond_6
    invoke-virtual {v0}, Lf80/m;->P()Lp69/g;

    move-result-object v5

    new-instance v6, Lg0/j;

    invoke-virtual {v0}, Lf80/m;->R()Lg92/ck;

    move-result-object v7

    const/16 v9, 0xe

    invoke-direct {v6, v7, v9}, Lg0/j;-><init>(Ljava/lang/Object;B)V

    new-instance v7, Lg92/c0;

    invoke-direct {v7, p2, v0}, Lg92/c0;-><init>(Lcom/anthropic/claude/design/draganddrop/c;Lf80/m;)V

    invoke-direct/range {v1 .. v7}, Ld69/ft;-><init>(ZZZLp69/g;Lg0/j;Lg92/c0;)V

    invoke-virtual {p5}, Ld6/h;->C()Lm4/cf;

    move-result-object v2

    invoke-virtual {v2}, Lm4/cf;->B()Landroid/content/ClipDescription;

    move-result-object v3

    invoke-virtual {v3}, Landroid/content/ClipDescription;->getMimeTypeCount()I

    move-result v4

    new-instance p0, Ljava/util/ArrayList;

    invoke-direct {p0, v4}, Ljava/util/ArrayList;-><init>(I)V

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v4, :cond_7

    invoke-virtual {v3, v2}, Landroid/content/ClipDescription;->getMimeType(I)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {p0, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_7
    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    new-instance v2, Lf94/v;

    move-object v3, p3

    move-object v4, p0

    move-object v5, v1

    const/16 v7, 0x9

    invoke-direct/range {v2 .. v7}, Lf94/v;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {p5, v2}, Lj69/l;->H(Ld6/h;Lp69/g;)Ld6/h;

    move-result-object v2

    invoke-virtual {p0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v3

    const/4 v9, 0x0

    if-nez v3, :cond_9

    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    move-result v4

    const/4 v3, 0x0

    :cond_8
    if-ge v3, v4, :cond_9

    invoke-virtual {p0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v5

    add-int/lit8 v3, v3, 0x1

    check-cast v5, Ljava/lang/String;

    const-string v7, "vnd.android.document/directory"

    invoke-virtual {v7, v5}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v5

    if-eqz v5, :cond_8

    const/4 v9, 0x1

    :cond_9
    new-instance v3, Lcom/anthropic/claude/design/draganddrop/ReceivedContentLookup$Clip;

    move-object v4, p5

    move-object v5, p3

    move-object v7, v0

    move-object p0, v8

    move-object v8, v1

    invoke-direct/range {v3 .. v11}, Lcom/anthropic/claude/design/draganddrop/ReceivedContentLookup$Clip;-><init>(Ld6/h;Lg92/c;Ljava/util/ArrayList;Lf80/m;Ld69/ft;ZLp69/k;Lp69/g;)V

    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    move-result p5

    const/4 v5, 0x0

    :cond_a
    :goto_1
    if-ge v5, p5, :cond_b

    invoke-virtual {v6, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    add-int/lit8 v5, v5, 0x1

    instance-of v1, v0, Lg92/c2;

    if-eqz v1, :cond_a

    invoke-virtual {v4, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_b
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    move-result v0

    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    move-result v1

    if-ne v0, v1, :cond_d

    new-instance p5, Ljava/util/ArrayList;

    const/16 v0, 0xa

    invoke-static {v4, v0}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    move-result v0

    invoke-direct {p5, v0}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    move-result v6

    const/4 v5, 0x0

    :goto_2
    if-ge v5, v6, :cond_c

    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    add-int/lit8 v5, v5, 0x1

    check-cast v0, Lg92/c2;

    invoke-virtual {v0}, Lg92/c2;->B()Lg92/cf;

    move-result-object v0

    invoke-virtual {p5, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_c
    invoke-virtual {p2, v3, p5}, Lcom/anthropic/claude/design/draganddrop/c;->C(Lcom/anthropic/claude/design/draganddrop/ReceivedContentLookup$Clip;Ljava/util/List;)V

    goto :goto_3

    :cond_d
    iget-object v0, p2, Lcom/anthropic/claude/design/draganddrop/c;->F:Lp92/k;

    invoke-interface {v0, v3}, Lp92/b2;->G(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p2, Lcom/anthropic/claude/design/draganddrop/c;->G:Lp90/cx;

    if-eqz v0, :cond_e

    invoke-virtual {v0}, Lp90/cm;->F()Z

    move-result v0

    const/4 v1, 0x1

    if-eq v0, v1, :cond_f

    :cond_e
    iget-object v0, p2, Lcom/anthropic/claude/design/draganddrop/c;->B:Lp90/b8;

    new-instance v1, Lf43/q;

    const/16 v3, 0x19

    invoke-direct {v1, p2, v3}, Lf43/q;-><init>(Ljava/lang/Object;B)V

    const/4 v3, 0x0

    const/4 v4, 0x3

    invoke-static {v0, v3, v3, v1, v4}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    move-result-object v0

    iput-object v0, p2, Lcom/anthropic/claude/design/draganddrop/c;->G:Lp90/cx;

    :cond_f
    :goto_3
    const/4 v0, 0x0

    if-eqz v2, :cond_10

    move-object/from16 v1, p6

    if-ne p3, v1, :cond_10

    const/4 v0, 0x1

    :cond_10
    iput-boolean v0, p4, Lp70/b2;->CF:Z

    return-object v2

    :cond_11
    new-instance v0, Lg90/bq;

    invoke-direct {v0, v4, v6, p1, v2}, Lg90/bq;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {p5, v0}, Lj69/l;->H(Ld6/h;Lp69/g;)Ld6/h;

    move-result-object p5

    invoke-virtual {v4}, Ld54/v7;->BB()V

    return-object p5
.end method

.method public static final D(I)Lg92/c;
    .locals 1

    const/4 v0, 0x1

    invoke-static {p0, v0}, Lj69/h;->L(II)Z

    move-result v0

    if-eqz v0, :cond_0

    sget-object v0, Lg92/c;->CF:Lg92/c;

    return-object v0

    :cond_0
    const/4 v0, 0x0

    invoke-static {p0, v0}, Lj69/h;->L(II)Z

    move-result v0

    if-eqz v0, :cond_1

    sget-object v0, Lg92/c;->CG:Lg92/c;

    return-object v0

    :cond_1
    const/4 v0, 0x2

    invoke-static {p0, v0}, Lj69/h;->L(II)Z

    move-result v0

    if-eqz v0, :cond_2

    sget-object v0, Lg92/c;->CH:Lg92/c;

    return-object v0

    :cond_2
    sget-object v0, Lg92/c;->CJ:Lg92/c;

    return-object v0
.end method
