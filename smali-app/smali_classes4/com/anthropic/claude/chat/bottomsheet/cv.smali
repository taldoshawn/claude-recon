.class public final synthetic Lcom/anthropic/claude/chat/bottomsheet/cv;
.super Lp70/n;
.source "SourceFile"

# interfaces
.implements Lp69/j;


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    check-cast p1, Le65/c6;

    check-cast p2, Ljava/lang/String;

    iget-object v0, p0, Lp70/f;->receiver:Ljava/lang/Object;

    check-cast v0, Le92/jc;

    if-eqz p2, :cond_0

    invoke-virtual {v0}, Le92/jc;->C()Le92/jb;

    move-result-object v0

    iget-object v0, v0, Le92/jb;->C:Ljava/util/Map;

    iget v1, p1, Le65/c6;->D:I

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    new-instance v2, Lp51/k;

    invoke-direct {v2, p2, v1}, Lp51/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    :goto_0
    check-cast v0, Le65/bm;

    return-object v0

    :cond_0
    invoke-virtual {v0}, Le92/jc;->C()Le92/jb;

    move-result-object v0

    iget-object v0, v0, Le92/jb;->B:Ljava/util/LinkedHashMap;

    invoke-virtual {v0, p1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    goto :goto_0
.end method
