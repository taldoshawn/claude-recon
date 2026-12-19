.class public final Lcom/anthropic/voice/internal/dictation/SpeechToTextServerClosedException;
.super Ljava/lang/RuntimeException;
.source "SourceFile"


# instance fields
.field public final CF:I

.field public final CG:Ljava/lang/String;

.field public final CH:Lcom/anthropic/voice/internal/dictation/SpeechToTextTranscriptErrorException;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/String;I)V
    .locals 1

    .line 64
    and-int/lit8 v0, p3, 0x2

    if-eqz v0, :cond_0

    .line 65
    const-string p2, ""

    :cond_0
    const/4 v0, 0x0

    .line 66
    invoke-direct {p0, p1, p2, v0}, Lcom/anthropic/voice/internal/dictation/SpeechToTextServerClosedException;-><init>(ILjava/lang/String;Lcom/anthropic/voice/internal/dictation/SpeechToTextTranscriptErrorException;)V

    return-void
.end method

.method public constructor <init>(ILjava/lang/String;Lcom/anthropic/voice/internal/dictation/SpeechToTextTranscriptErrorException;)V
    .locals 1

    const-string v0, "Speech-to-text stream closed by the server with code "

    invoke-static {v0, p1}, Lz7/d;->R(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    iput p1, p0, Lcom/anthropic/voice/internal/dictation/SpeechToTextServerClosedException;->CF:I

    iput-object p2, p0, Lcom/anthropic/voice/internal/dictation/SpeechToTextServerClosedException;->CG:Ljava/lang/String;

    iput-object p3, p0, Lcom/anthropic/voice/internal/dictation/SpeechToTextServerClosedException;->CH:Lcom/anthropic/voice/internal/dictation/SpeechToTextTranscriptErrorException;

    return-void
.end method
