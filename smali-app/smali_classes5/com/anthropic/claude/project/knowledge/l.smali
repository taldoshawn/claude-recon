.class public final synthetic Lcom/anthropic/claude/project/knowledge/l;
.super Lp70/n;
.source "SourceFile"

# interfaces
.implements Lp69/b;


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 5

    iget-object v3, p0, Lp70/f;->receiver:Ljava/lang/Object;

    check-cast v3, Li79/b7;

    iget-object v0, v3, Li79/b7;->CK:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Li79/bh;

    instance-of v1, v1, Li79/b8;

    if-eqz v1, :cond_0

    sget-object v1, Li79/bb;->CH:Li79/bb;

    invoke-virtual {v0, v1}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    iget-object v0, v3, Lg06/t;->CF:Lp90/b8;

    new-instance v1, Lf36/g9;

    const/4 v2, 0x1

    const/16 v4, 0x12

    invoke-direct {v1, v3, v2, v4}, Lf36/g9;-><init>(Lg06/t;ZB)V

    const/4 v2, 0x0

    const/4 v4, 0x3

    invoke-static {v0, v2, v2, v1, v4}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    move-result-object v0

    iput-object v0, v3, Li79/b7;->CM:Lp90/cx;

    :cond_0
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method
