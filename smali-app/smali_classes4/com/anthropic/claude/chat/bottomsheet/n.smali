.class public abstract Lcom/anthropic/claude/chat/bottomsheet/n;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final B(Lcom/anthropic/claude/chat/bottomsheet/ds;)Ld73/h;
    .locals 2

    invoke-virtual {p0}, Lcom/anthropic/claude/chat/bottomsheet/dq;->B()Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$OpenFile;

    move-result-object v1

    move-object v0, v1

    check-cast v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$TextFile;

    invoke-virtual {p0}, Lcom/anthropic/claude/chat/bottomsheet/dq;->F()Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$OpenFile;

    move-result-object p0

    invoke-static {v0, p0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    const/4 v1, 0x0

    :cond_0
    check-cast v1, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$TextFile;

    if-eqz v1, :cond_1

    iget-object v0, v1, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$TextFile;->F:Ld73/h;

    return-object v0

    :cond_1
    const/4 v0, 0x0

    return-object v0
.end method
