.class public abstract Lcom/anthropic/claude/chat/bottomsheet/model/c;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final B(Lh14/h3;ZLp69/b;)V
    .locals 1

    invoke-virtual {p0}, Lh14/h3;->Q()Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    new-instance v0, Lcom/anthropic/claude/chat/bottomsheet/model/ModelSelectorBottomSheetDestination$SelectModel;

    invoke-direct {v0, p1}, Lcom/anthropic/claude/chat/bottomsheet/model/ModelSelectorBottomSheetDestination$SelectModel;-><init>(Z)V

    invoke-virtual {p0, v0}, Lh14/h3;->X(Ljava/lang/Object;)V

    invoke-interface {p2}, Lp69/b;->invoke()Ljava/lang/Object;

    return-void
.end method
