.class public final synthetic Lcom/anthropic/claude/chat/bottomsheet/cw;
.super Lp70/n;
.source "SourceFile"

# interfaces
.implements Lp69/g;


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, Le65/c6;

    iget-object v0, p0, Lp70/f;->receiver:Ljava/lang/Object;

    check-cast v0, Le92/jc;

    invoke-virtual {v0}, Le92/jc;->C()Le92/jb;

    move-result-object v0

    iget-object v0, v0, Le92/jb;->D:Ljava/util/LinkedHashMap;

    invoke-virtual {v0, p1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Le65/c1;

    return-object v0
.end method
