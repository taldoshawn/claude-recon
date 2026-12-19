.class public final synthetic Lcom/anthropic/claude/chat/bottomsheet/cm;
.super Lp70/n;
.source "SourceFile"

# interfaces
.implements Lp69/g;


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result v0

    iget-object v1, p0, Lp70/f;->receiver:Ljava/lang/Object;

    check-cast v1, Le92/jx;

    iget-object v1, v1, Le92/jx;->C:Lc68/b1;

    new-instance v2, Lc70/sb;

    const/4 v3, 0x3

    invoke-direct {v2, v0, v3}, Lc70/sb;-><init>(IB)V

    invoke-static {v1, v2}, Lc68/m;->H(Lc68/b1;Lc70/p;)V

    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method
