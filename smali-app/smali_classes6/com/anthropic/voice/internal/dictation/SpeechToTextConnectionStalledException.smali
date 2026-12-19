.class public final Lcom/anthropic/voice/internal/dictation/SpeechToTextConnectionStalledException;
.super Ljava/lang/RuntimeException;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 1

    const-string v0, "Speech-to-text server sent nothing for too long, so the connection was given up"

    invoke-direct {p0, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    return-void
.end method
