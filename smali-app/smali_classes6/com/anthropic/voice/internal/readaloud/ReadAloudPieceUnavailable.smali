.class public final Lcom/anthropic/voice/internal/readaloud/ReadAloudPieceUnavailable;
.super Lcom/anthropic/voice/internal/readaloud/ReadAloudPieceFailure;
.source "SourceFile"


# direct methods
.method public constructor <init>(Ll35/bw;)V
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "a piece of the read could not be fetched ("

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ")"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0, p1}, Lcom/anthropic/voice/internal/readaloud/ReadAloudPieceFailure;-><init>(Ljava/lang/String;Ll35/bw;)V

    return-void
.end method
