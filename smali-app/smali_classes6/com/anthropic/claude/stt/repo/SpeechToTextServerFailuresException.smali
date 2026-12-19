.class public final Lcom/anthropic/claude/stt/repo/SpeechToTextServerFailuresException;
.super Ljava/lang/RuntimeException;
.source "SourceFile"


# instance fields
.field public final CF:I


# direct methods
.method public constructor <init>(I)V
    .locals 3

    const/4 v0, 0x1

    if-ne p1, v0, :cond_0

    const-string v0, ""

    goto :goto_0

    :cond_0
    const-string v0, "s"

    :goto_0
    const-string v1, "Offline dictation: stopped retrying the kept audio after "

    const-string v2, " server failure"

    invoke-static {p1, v1, v2, v0}, Lh0/ct;->Q(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    iput p1, p0, Lcom/anthropic/claude/stt/repo/SpeechToTextServerFailuresException;->CF:I

    return-void
.end method
