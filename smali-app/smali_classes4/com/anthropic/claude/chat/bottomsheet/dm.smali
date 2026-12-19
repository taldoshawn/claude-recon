.class public abstract Lcom/anthropic/claude/chat/bottomsheet/dm;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static B(Ld54/sm;Le00/fm;Ld98/b31;)Z
    .locals 1

    invoke-virtual {p0}, Ld54/sm;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    if-eqz v0, :cond_0

    :goto_0
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    goto :goto_1

    :cond_0
    invoke-virtual {p1}, Le00/fm;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    goto :goto_0

    :goto_1
    if-eqz v0, :cond_1

    invoke-virtual {p2}, Ld98/b31;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_1

    const/4 v0, 0x1

    return v0

    :cond_1
    const/4 v0, 0x0

    return v0
.end method

.method public static C(Z)Lh14/gz;
    .locals 1

    if-eqz p0, :cond_0

    sget-object v0, Lh14/gz;->CF:Lh14/gz;

    return-object v0

    :cond_0
    sget-object v0, Lh14/gz;->CG:Lh14/gz;

    return-object v0
.end method

.method public static D(Ljava/util/ArrayList;)Ljava/lang/Boolean;
    .locals 3

    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    move-result v0

    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->listIterator(I)Ljava/util/ListIterator;

    move-result-object p0

    :cond_0
    invoke-interface {p0}, Ljava/util/ListIterator;->hasPrevious()Z

    move-result v0

    const/4 v2, 0x0

    if-eqz v0, :cond_1

    invoke-interface {p0}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    move-result-object v2

    move-object v0, v2

    check-cast v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination;

    sget-object v1, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$Closed;->INSTANCE:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$Closed;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    invoke-static {v0}, Lcom/anthropic/claude/chat/bottomsheet/bp;->F(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination;)I

    move-result v0

    const/4 v1, 0x2

    if-eq v0, v1, :cond_0

    :cond_1
    check-cast v2, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination;

    if-eqz v2, :cond_3

    invoke-static {v2}, Lcom/anthropic/claude/chat/bottomsheet/bp;->F(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination;)I

    move-result v0

    const/4 v1, 0x1

    if-eq v0, v1, :cond_2

    const/4 v1, 0x0

    :cond_2
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    :cond_3
    const/4 v0, 0x0

    return-object v0
.end method
