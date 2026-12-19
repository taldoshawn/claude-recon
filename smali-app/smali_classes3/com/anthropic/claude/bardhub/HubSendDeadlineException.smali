.class public final Lcom/anthropic/claude/bardhub/HubSendDeadlineException;
.super Ljava/io/IOException;
.source "SourceFile"


# direct methods
.method public constructor <init>(J)V
    .locals 2

    const-string v0, "send deadline ("

    const-string v1, "ms) exceeded with no answer"

    invoke-static {p1, p2, v0, v1}, Ld98/fq;->K(JLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    return-void
.end method
