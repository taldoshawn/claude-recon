.class public final Lcom/anthropic/voice/internal/dictation/SpeechToTextUpgradeRejectedException;
.super Ljava/lang/RuntimeException;
.source "SourceFile"


# instance fields
.field public final CF:I

.field public final CG:Z

.field public final CH:Z


# direct methods
.method public constructor <init>(IZLjava/lang/Throwable;Z)V
    .locals 2

    const-string v0, "The server refused the speech-to-text connection (HTTP status "

    const-string v1, ")"

    invoke-static {p1, v0, v1}, Le8/l;->P(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0, p3}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    iput p1, p0, Lcom/anthropic/voice/internal/dictation/SpeechToTextUpgradeRejectedException;->CF:I

    iput-boolean p2, p0, Lcom/anthropic/voice/internal/dictation/SpeechToTextUpgradeRejectedException;->CG:Z

    iput-boolean p4, p0, Lcom/anthropic/voice/internal/dictation/SpeechToTextUpgradeRejectedException;->CH:Z

    return-void
.end method
