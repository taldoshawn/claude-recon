.class public final synthetic Lcom/anthropic/claude/project/details/custominstructions/c;
.super Lp70/x;
.source "SourceFile"


# virtual methods
.method public final get()Ljava/lang/Object;
    .locals 4

    iget-object v0, p0, Lp70/f;->receiver:Ljava/lang/Object;

    check-cast v0, Lcom/anthropic/claude/project/details/custominstructions/g;

    invoke-virtual {v0}, Lcom/anthropic/claude/project/details/custominstructions/g;->NZ()Li76/b;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    if-eqz v1, :cond_0

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-ne v1, v3, :cond_1

    :cond_0
    invoke-virtual {v0}, Lcom/anthropic/claude/project/details/custominstructions/g;->P0()Z

    move-result v2

    :cond_1
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method
