.class public final Lcom/anthropic/claude/conversation/bardhub/EmptyReadConversationResponse;
.super Ljava/lang/IllegalStateException;
.source "SourceFile"


# direct methods
.method public constructor <init>(Lc61/cr3;)V
    .locals 2

    iget-byte p1, p1, Lc61/cr3;->CF:B

    const-string v0, "ReadConversation returned no conversation state (outcome "

    const-string v1, ")"

    invoke-static {p1, v0, v1}, Le8/l;->P(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    return-void
.end method
