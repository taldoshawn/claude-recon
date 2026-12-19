.class public final Lcom/anthropic/voice/internal/dictation/MicrophoneInputLostException;
.super Ljava/lang/RuntimeException;
.source "SourceFile"


# instance fields
.field public final CF:I


# direct methods
.method public constructor <init>(I)V
    .locals 2

    const/4 v0, 0x1

    if-eq p1, v0, :cond_2

    const/4 v0, 0x2

    if-eq p1, v0, :cond_1

    const/4 v0, 0x3

    if-eq p1, v0, :cond_0

    const-string v0, "null"

    goto :goto_0

    :cond_0
    const-string v0, "NEVER_STARTED"

    goto :goto_0

    :cond_1
    const-string v0, "STALLED"

    goto :goto_0

    :cond_2
    const-string v0, "INTERRUPTED"

    :goto_0
    const-string v1, "Microphone input lost: "

    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    iput p1, p0, Lcom/anthropic/voice/internal/dictation/MicrophoneInputLostException;->CF:I

    return-void
.end method
