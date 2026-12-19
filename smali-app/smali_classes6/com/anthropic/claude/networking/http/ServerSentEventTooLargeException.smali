.class public final Lcom/anthropic/claude/networking/http/ServerSentEventTooLargeException;
.super Ljava/lang/Exception;
.source "SourceFile"


# direct methods
.method public constructor <init>(J)V
    .locals 2

    const-string v0, "Event stream stopped: a line or event was larger than the "

    const-string v1, "-byte limit"

    invoke-static {p1, p2, v0, v1}, Ld98/fq;->K(JLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    return-void
.end method
