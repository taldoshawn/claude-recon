.class public final synthetic Lcom/anthropic/claude/chat/bottomsheet/dg;
.super Lp70/n;
.source "SourceFile"

# interfaces
.implements Lp69/g;


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    check-cast p1, Lc84/r;

    iget-object v0, p0, Lp70/f;->receiver:Ljava/lang/Object;

    check-cast v0, Le25/m;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    const/16 v2, 0xa

    if-eq v1, v2, :cond_0

    invoke-virtual {v0}, Le25/m;->D()Z

    move-result v0

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Le25/m;->B()Z

    move-result v0

    :goto_0
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method
