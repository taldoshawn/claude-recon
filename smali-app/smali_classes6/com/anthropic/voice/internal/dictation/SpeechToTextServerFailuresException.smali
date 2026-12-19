.class public final Lcom/anthropic/voice/internal/dictation/SpeechToTextServerFailuresException;
.super Ljava/lang/RuntimeException;
.source "SourceFile"


# instance fields
.field public final CF:I


# direct methods
.method public constructor <init>(ILjava/lang/String;Ljava/lang/Throwable;)V
    .locals 1

    const-string v0, "Offline dictation: "

    invoke-virtual {v0, p2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p0, p2, p3}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    iput p1, p0, Lcom/anthropic/voice/internal/dictation/SpeechToTextServerFailuresException;->CF:I

    return-void
.end method
