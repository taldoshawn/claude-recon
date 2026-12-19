.class public final Lcom/anthropic/voice/internal/dictation/SpeechToTextTranscriptErrorException;
.super Ljava/lang/RuntimeException;
.source "SourceFile"


# instance fields
.field public final CF:Ljava/lang/String;

.field public final CG:Z

.field public final CH:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;ZLjava/lang/String;I)V
    .locals 1

    and-int/lit8 v0, p4, 0x2

    if-eqz v0, :cond_0

    const/4 p2, 0x0

    :cond_0
    and-int/lit8 v0, p4, 0x4

    if-eqz v0, :cond_1

    const/4 p3, 0x0

    :cond_1
    const-string v0, "The speech-to-text server reported a transcription error"

    invoke-direct {p0, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    iput-object p1, p0, Lcom/anthropic/voice/internal/dictation/SpeechToTextTranscriptErrorException;->CF:Ljava/lang/String;

    iput-boolean p2, p0, Lcom/anthropic/voice/internal/dictation/SpeechToTextTranscriptErrorException;->CG:Z

    iput-object p3, p0, Lcom/anthropic/voice/internal/dictation/SpeechToTextTranscriptErrorException;->CH:Ljava/lang/String;

    return-void
.end method
