.class public abstract Lcom/anthropic/voice/VoiceError;
.super Ljava/lang/Exception;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/anthropic/voice/VoiceError$AccessDenied;,
        Lcom/anthropic/voice/VoiceError$AudioFocusDenied;,
        Lcom/anthropic/voice/VoiceError$AudioOutputUnavailable;,
        Lcom/anthropic/voice/VoiceError$AuthFailed;,
        Lcom/anthropic/voice/VoiceError$Busy;,
        Lcom/anthropic/voice/VoiceError$CodecUnavailable;,
        Lcom/anthropic/voice/VoiceError$ConnectionLost;,
        Lcom/anthropic/voice/VoiceError$ContextTooLong;,
        Lcom/anthropic/voice/VoiceError$MediaUnavailable;,
        Lcom/anthropic/voice/VoiceError$MicrophoneBusy;,
        Lcom/anthropic/voice/VoiceError$MicrophoneDenied;,
        Lcom/anthropic/voice/VoiceError$MicrophoneLost;,
        Lcom/anthropic/voice/VoiceError$Offline;,
        Lcom/anthropic/voice/VoiceError$RateLimited;,
        Lcom/anthropic/voice/VoiceError$Server;,
        Lcom/anthropic/voice/VoiceError$Unsupported;
    }
.end annotation


# instance fields
.field public final CF:Ljava/lang/String;

.field public final CG:Z

.field public CH:Ljava/lang/Throwable;


# direct methods
.method public constructor <init>(Ljava/lang/String;Z)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Exception;-><init>()V

    iput-object p1, p0, Lcom/anthropic/voice/VoiceError;->CF:Ljava/lang/String;

    iput-boolean p2, p0, Lcom/anthropic/voice/VoiceError;->CG:Z

    return-void
.end method


# virtual methods
.method public final getCause()Ljava/lang/Throwable;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/voice/VoiceError;->CH:Ljava/lang/Throwable;

    if-nez v0, :cond_0

    invoke-super {p0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v0

    return-object v0

    :cond_0
    return-object v0
.end method

.method public final getMessage()Ljava/lang/String;
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
