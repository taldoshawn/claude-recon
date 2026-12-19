.class public final Lcom/anthropic/claude/stt/repo/SpeechToTextServerClosedException;
.super Ljava/lang/RuntimeException;
.source "SourceFile"


# instance fields
.field public final CF:I


# direct methods
.method public constructor <init>(I)V
    .locals 2

    const-string v0, "Speech-to-text stream closed by the server with code "

    invoke-static {v0, p1}, Lz7/d;->R(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    iput p1, p0, Lcom/anthropic/claude/stt/repo/SpeechToTextServerClosedException;->CF:I

    return-void
.end method
