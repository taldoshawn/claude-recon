.class public final Lcom/anthropic/claude/audio/input/MicrophoneAudioException;
.super Ljava/lang/RuntimeException;
.source "SourceFile"


# instance fields
.field public final CF:Z


# direct methods
.method public constructor <init>(Ljava/lang/Exception;Z)V
    .locals 0

    invoke-direct {p0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    iput-boolean p2, p0, Lcom/anthropic/claude/audio/input/MicrophoneAudioException;->CF:Z

    return-void
.end method
