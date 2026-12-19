.class public final Lcom/anthropic/voice/internal/readaloud/api/TextToSpeechUpgradeRejectedException;
.super Ljava/lang/RuntimeException;
.source "SourceFile"


# instance fields
.field public final CF:I

.field public final CG:Z

.field public final CH:Z


# direct methods
.method public constructor <init>(IZLjava/lang/Throwable;Z)V
    .locals 1

    const-string v0, "Text-to-speech upgrade rejected with status "

    invoke-static {v0, p1}, Lz7/d;->R(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0, p3}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    iput p1, p0, Lcom/anthropic/voice/internal/readaloud/api/TextToSpeechUpgradeRejectedException;->CF:I

    iput-boolean p2, p0, Lcom/anthropic/voice/internal/readaloud/api/TextToSpeechUpgradeRejectedException;->CG:Z

    iput-boolean p4, p0, Lcom/anthropic/voice/internal/readaloud/api/TextToSpeechUpgradeRejectedException;->CH:Z

    return-void
.end method
