.class public abstract Lcom/anthropic/claude/code/remote/bottomsheet/c;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final B(Lj18/lz;Lf16/dh6;Ljava/util/List;)Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination;
    .locals 4

    iget-object v0, p0, Lj18/lz;->K1:Ljava/util/List;

    invoke-static {v0}, Lf16/cq3;->DH(Ljava/util/List;)Ljava/util/ArrayList;

    move-result-object v0

    invoke-static {v0}, Lp52/b2;->D9(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lf16/dr0;

    if-eqz v3, :cond_4

    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lj18/lz;->K4:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_1

    :cond_0
    const/4 v3, 0x0

    :cond_1
    if-eqz v3, :cond_4

    instance-of v0, v3, Lf16/dq9;

    nop

    if-eqz v0, :cond_3

    check-cast v3, Lf16/dq9;

    iget-object v3, v3, Lf16/dq9;->JX:Lj18/dv3;

    iget-object p1, p1, Lf16/dh6;->JZ:Ljava/util/Map;

    iget-object v0, v3, Lj18/dv3;->CF:Ljava/lang/String;

    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    if-eqz v1, :cond_2

    new-instance v2, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$TaskDetail;

    const/4 v3, 0x0

    invoke-direct {v2, v1, v3, v0}, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$TaskDetail;-><init>(Ljava/lang/String;ZLjava/lang/String;)V

    return-object v2

    :cond_2
    new-instance v0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ToolCallDetail;

    invoke-direct {v0, v3}, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ToolCallDetail;-><init>(Lj18/dv3;)V

    return-object v0

    :cond_3
    new-instance v0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ToolCallRunDetail;

    check-cast v3, Lf16/dp8;

    invoke-direct {v0, v3}, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ToolCallRunDetail;-><init>(Lf16/dp8;)V

    return-object v0

    :cond_4
    new-instance v0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$CollapsedToolCalls;

    invoke-direct {v0, p0, p2}, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$CollapsedToolCalls;-><init>(Lj18/lz;Ljava/util/List;)V

    return-object v0
.end method
