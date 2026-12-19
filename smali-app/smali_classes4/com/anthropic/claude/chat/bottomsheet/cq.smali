.class public final synthetic Lcom/anthropic/claude/chat/bottomsheet/cq;
.super Lp70/n;
.source "SourceFile"

# interfaces
.implements Lp69/b;


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 7

    iget-object v3, p0, Lp70/f;->receiver:Ljava/lang/Object;

    check-cast v3, Le92/jx;

    iget-object v4, v3, Le92/jx;->B:Lc09/b6;

    iget-object v0, v3, Le92/jx;->D:Ld98/hp;

    invoke-virtual {v0}, Ld98/hp;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v6, v3, Le92/jx;->C:Lc68/b1;

    new-instance v3, Lc70/g2;

    iget-object v5, v4, Lc09/b6;->CM:Ljava/lang/Object;

    check-cast v5, Ljava/lang/String;

    iget-object v0, v4, Lc09/b6;->CN:Ljava/lang/Object;

    check-cast v0, Lk26/g;

    invoke-static {v0}, Ld98/b97;->BK(Lk26/g;)Lc70/sm;

    move-result-object v0

    iget-object v1, v4, Lc09/b6;->CH:Ljava/lang/Object;

    check-cast v1, Le92/bk;

    invoke-virtual {v1}, Le92/bk;->B()Z

    move-result v1

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    const/4 v2, 0x3

    invoke-direct {v3, v5, v0, v1, v2}, Lc70/g2;-><init>(Ljava/lang/String;Lc70/sm;Ljava/lang/Boolean;B)V

    invoke-static {v6, v3}, Lc68/m;->H(Lc68/b1;Lc70/p;)V

    :cond_0
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method
