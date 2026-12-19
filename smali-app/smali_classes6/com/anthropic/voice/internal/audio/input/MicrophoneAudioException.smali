.class public final Lcom/anthropic/voice/internal/audio/input/MicrophoneAudioException;
.super Ljava/lang/RuntimeException;
.source "SourceFile"

# interfaces
.implements Ll11/t;


# instance fields
.field public final CF:Ll15/h;

.field public final CG:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/Exception;Ll15/g;)V
    .locals 1

    .line 64
    iget-object v0, p2, Ll15/g;->B:Ll15/h;

    .line 65
    iget-object p2, p2, Ll15/g;->C:Ljava/lang/String;

    .line 66
    invoke-direct {p0, p1, v0, p2}, Lcom/anthropic/voice/internal/audio/input/MicrophoneAudioException;-><init>(Ljava/lang/Exception;Ll15/h;Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/Exception;Ll15/h;Ljava/lang/String;)V
    .locals 0

    .line 72
    invoke-direct {p0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 73
    iput-object p2, p0, Lcom/anthropic/voice/internal/audio/input/MicrophoneAudioException;->CF:Ll15/h;

    .line 74
    iput-object p3, p0, Lcom/anthropic/voice/internal/audio/input/MicrophoneAudioException;->CG:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Ljava/lang/IllegalStateException;ZI)V
    .locals 2

    and-int/lit8 v0, p3, 0x2

    if-eqz v0, :cond_0

    const/4 p2, 0x0

    :cond_0
    and-int/lit8 v0, p3, 0x4

    const/4 v1, 0x1

    if-eqz v0, :cond_1

    const/4 v1, 0x0

    :cond_1
    if-eqz p2, :cond_2

    sget-object v0, Ll15/z;->CG:Ll15/z;

    goto :goto_0

    :cond_2
    const/4 v0, 0x0

    if-eqz v1, :cond_3

    sget-object v0, Ll15/z;->CH:Ll15/z;

    :cond_3
    :goto_0
    const/4 v1, 0x0

    invoke-direct {p0, p1, v0, v1}, Lcom/anthropic/voice/internal/audio/input/MicrophoneAudioException;-><init>(Ljava/lang/Exception;Ll15/h;Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final B()Lcom/anthropic/voice/VoiceError;
    .locals 3

    invoke-virtual {p0}, Lcom/anthropic/voice/internal/audio/input/MicrophoneAudioException;->C()Z

    move-result p0

    if-eqz p0, :cond_0

    new-instance v0, Lcom/anthropic/voice/VoiceError$MicrophoneBusy;

    const-string v1, "The system refused to start the microphone."

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, Lcom/anthropic/voice/VoiceError;-><init>(Ljava/lang/String;Z)V

    return-object v0

    :cond_0
    new-instance v0, Lcom/anthropic/voice/VoiceError$MicrophoneLost;

    const-string v1, "The microphone failed."

    sget-object v2, Ll09/fn;->F:Ll09/fn;

    invoke-direct {v0, v1, v2}, Lcom/anthropic/voice/VoiceError$MicrophoneLost;-><init>(Ljava/lang/String;Ll09/fn;)V

    return-object v0
.end method

.method public final C()Z
    .locals 2

    iget-object v0, p0, Lcom/anthropic/voice/internal/audio/input/MicrophoneAudioException;->CF:Ll15/h;

    sget-object v1, Ll15/z;->CH:Ll15/z;

    if-ne v0, v1, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method
