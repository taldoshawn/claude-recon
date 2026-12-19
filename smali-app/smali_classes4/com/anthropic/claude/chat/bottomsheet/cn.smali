.class public final synthetic Lcom/anthropic/claude/chat/bottomsheet/cn;
.super Lp70/n;
.source "SourceFile"

# interfaces
.implements Lp69/b;


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 6

    iget-object v0, p0, Lp70/f;->receiver:Ljava/lang/Object;

    check-cast v0, Le92/jx;

    iget-object v5, v0, Le92/jx;->C:Lc68/b1;

    new-instance v3, Lc70/g2;

    iget-object v0, v0, Le92/jx;->B:Lc09/b6;

    iget-object v4, v0, Lc09/b6;->CM:Ljava/lang/Object;

    check-cast v4, Ljava/lang/String;

    iget-object v1, v0, Lc09/b6;->CN:Ljava/lang/Object;

    check-cast v1, Lk26/g;

    invoke-static {v1}, Ld98/b97;->BK(Lk26/g;)Lc70/sm;

    move-result-object v1

    iget-object v0, v0, Lc09/b6;->CH:Ljava/lang/Object;

    check-cast v0, Le92/bk;

    invoke-virtual {v0}, Le92/bk;->B()Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    const/4 v2, 0x2

    invoke-direct {v3, v4, v1, v0, v2}, Lc70/g2;-><init>(Ljava/lang/String;Lc70/sm;Ljava/lang/Boolean;B)V

    invoke-static {v5, v3}, Lc68/m;->H(Lc68/b1;Lc70/p;)V

    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method
