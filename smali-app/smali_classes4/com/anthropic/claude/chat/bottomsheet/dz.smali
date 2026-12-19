.class public final synthetic Lcom/anthropic/claude/chat/bottomsheet/dz;
.super Lp70/n;
.source "SourceFile"

# interfaces
.implements Lp69/g;


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    check-cast p1, Ld73/n;

    iget-object v3, p0, Lp70/f;->receiver:Ljava/lang/Object;

    check-cast v3, Le64/w;

    iget-object v0, v3, Le64/w;->KT:Lh9/b3;

    invoke-virtual {v0}, Lh9/b3;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map;

    invoke-virtual {p1}, Ld73/n;->D()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Lk32/b1;

    invoke-direct {v2, v1}, Lk32/b1;-><init>(Ljava/lang/String;)V

    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    if-eqz v0, :cond_0

    invoke-virtual {v3, p1}, Le64/w;->BB(Ld73/n;)I

    move-result v1

    invoke-static {v0, v1}, Lp52/b2;->C4(Ljava/util/List;I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ld73/b;

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method
