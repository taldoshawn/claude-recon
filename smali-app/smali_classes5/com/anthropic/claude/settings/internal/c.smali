.class public abstract Lcom/anthropic/claude/settings/internal/c;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final B(Lp69/b;Lh9/m;I)V
    .locals 9

    sget-object v0, Lj35/d;->B:Lj35/d;

    check-cast p1, Lh9/bf;

    const v1, 0x612e854e

    invoke-virtual {p1, v1}, Lh9/bf;->CG(I)Lh9/m;

    invoke-static {p1, p0, p2, p2}, Lg51/d;->G5(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v1

    invoke-static {p1, v0, p2, v1}, Lg51/d;->H7(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v7

    invoke-static {p1, v7}, Lg51/d;->J6(Ljava/lang/Object;I)Z

    move-result v0

    const/16 v8, 0x18

    if-eqz v0, :cond_1

    new-instance v0, Lj24/bb;

    invoke-direct {v0, v8}, Lj24/bb;-><init>(B)V

    const/4 v4, 0x0

    invoke-static {p1, v4, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lp69/b;

    const-class v0, Lcom/anthropic/claude/settings/internal/InternalSettingsAppScreen;

    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v0

    invoke-static {v0}, Ll01/b;->L(Lp70/h;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v2

    sget-object v1, Lh9/l;->B:Lh9/bs;

    if-ne v2, v1, :cond_0

    sget-object v2, Lj32/x;->CF:Lj32/x;

    invoke-virtual {p1, v2}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_0
    check-cast v2, Lp69/b;

    move-object v6, p1

    const/4 v1, 0x1

    const/4 v3, 0x0

    invoke-static/range {v0 .. v6}, Lk28/b;->BK(Ljava/lang/Object;ZLp69/b;Lp69/b;Ljava/lang/Object;Lp69/b;Lh9/m;)Ll08/j;

    move-result-object v3

    const/4 v0, 0x3

    invoke-static {v3, v4, p1, v4, v0}, Li36/bj;->V(Ll08/j;Lp69/g;Lh9/m;II)V

    shl-int/lit8 v0, v7, 0x3

    and-int/lit8 v1, v0, 0x70

    or-int/lit16 v1, v1, 0x200

    and-int/lit16 v0, v0, 0x380

    or-int/2addr v0, v1

    invoke-static {v3, p0, p1, v0}, Lcom/anthropic/claude/settings/internal/c;->C(Ll08/j;Lp69/b;Lh9/m;I)V

    goto :goto_0

    :cond_1
    invoke-virtual {p1}, Lh9/bf;->C4()V

    :goto_0
    invoke-virtual {p1}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_2

    new-instance v1, Lg45/t;

    invoke-direct {v1, v8, p2, p0}, Lg45/t;-><init>(BILp69/b;)V

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_2
    return-void
.end method

.method public static final C(Ll08/j;Lp69/b;Lh9/m;I)V
    .locals 7

    sget-object v0, Lj35/d;->B:Lj35/d;

    check-cast p2, Lh9/bf;

    const v1, -0x3bace286

    invoke-virtual {p2, v1}, Lh9/bf;->CG(I)Lh9/m;

    invoke-static {p2, p0, p3, p3}, Lg51/d;->H4(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v1

    invoke-static {p2, p1, p3, v1}, Lg51/d;->G7(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v1

    invoke-static {p2, v0, p3, v1}, Lg51/d;->HB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {p2, v0}, Lg51/d;->JF(Ljava/lang/Object;I)Z

    move-result v1

    if-eqz v1, :cond_0

    and-int/lit8 v0, v0, 0xe

    or-int/lit16 v1, v0, 0x180

    invoke-static {p0, p2, v1}, Lg06/x;->B(Ll08/j;Lh9/m;I)Ll43/q;

    move-result-object v2

    new-instance v1, Lf38/d;

    invoke-direct {v1, p0, p1}, Lf38/d;-><init>(Ll08/j;Lp69/b;)V

    const v3, -0x3c27ef7e

    invoke-static {v3, v1, p2}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v3

    or-int/lit16 v5, v0, 0xc00

    move-object v0, p0

    move-object v4, p2

    const/4 v1, 0x0

    const/4 v6, 0x2

    invoke-static/range {v0 .. v6}, Lk26/b4;->F(Ll08/j;Lj6/w;Ll43/b0;Li9/d;Lh9/m;II)V

    goto :goto_0

    :cond_0
    invoke-virtual {p2}, Lh9/bf;->C4()V

    :goto_0
    invoke-virtual {p2}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_1

    new-instance v1, Lj20/c8;

    invoke-direct {v1, p0, p1, p3}, Lj20/c8;-><init>(Ll08/j;Lp69/b;I)V

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_1
    return-void
.end method
