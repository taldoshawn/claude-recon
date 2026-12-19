.class public abstract Lcom/anthropic/claude/chat/bottomsheet/bm;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static B(Le65/c6;)Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ViewCollapsedTools;
    .locals 3

    new-instance v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ViewCollapsedTools;

    invoke-static {p0}, Lp52/v;->S(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    const/16 v2, 0xc

    invoke-direct {v0, v1, p0, v2}, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ViewCollapsedTools;-><init>(Ljava/util/List;Le65/c6;I)V

    return-object v0
.end method
