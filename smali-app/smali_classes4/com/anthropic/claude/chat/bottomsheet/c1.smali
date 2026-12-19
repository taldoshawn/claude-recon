.class public final synthetic Lcom/anthropic/claude/chat/bottomsheet/c1;
.super Lp70/n;
.source "SourceFile"

# interfaces
.implements Lp69/b;


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 5

    iget-object v3, p0, Lp70/f;->receiver:Ljava/lang/Object;

    check-cast v3, Le00/kd;

    iget-object v0, v3, Le00/kd;->CG:Lf88/ld;

    if-eqz v0, :cond_0

    iget-object v0, v3, Le00/kd;->CJ:Lh9/cj;

    const/4 v2, 0x0

    invoke-virtual {v0, v2}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    iget-object v0, v3, Lg06/t;->CF:Lp90/b8;

    new-instance v1, Ld98/mk;

    const/16 v4, 0x17

    invoke-direct {v1, v3, v4}, Ld98/mk;-><init>(Lg06/t;B)V

    const/4 v3, 0x3

    invoke-static {v0, v2, v2, v1, v3}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    :cond_0
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method
