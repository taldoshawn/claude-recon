.class public final synthetic Lcom/anthropic/claude/chat/bottomsheet/cp;
.super Lp70/n;
.source "SourceFile"

# interfaces
.implements Lp69/g;


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    check-cast p1, Lc70/g6;

    .line 2
    .line 3
    iget-object v1, p0, Lp70/f;->receiver:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v1, Le92/jx;

    .line 6
    .line 7
    iget-object v6, v1, Le92/jx;->C:Lc68/b1;

    .line 8
    .line 9
    new-instance v0, Lc70/bp;

    .line 10
    .line 11
    iget-object v3, v1, Le92/jx;->B:Lc09/b6;

    .line 12
    .line 13
    iget-object v1, v3, Lc09/b6;->CM:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v1, Ljava/lang/String;

    .line 16
    .line 17
    iget-object v2, v3, Lc09/b6;->CN:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v2, Lk26/g;

    .line 20
    .line 21
    invoke-static {v2}, Ld98/b97;->BK(Lk26/g;)Lc70/sm;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    iget-object v3, v3, Lc09/b6;->CH:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast v3, Le92/bk;

    .line 28
    .line 29
    invoke-virtual {v3}, Le92/bk;->B()Z

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    move-object v4, p1

    .line 38
    const/4 v5, 0x4

    .line 39
    invoke-direct/range {v0 .. v5}, Lc70/bp;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 40
    .line 41
    .line 42
    invoke-static {v6, v0}, Lc68/m;->H(Lc68/b1;Lc70/p;)V

    .line 43
    .line 44
    .line 45
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    .line 46
    .line 47
    return-object v0
.end method
