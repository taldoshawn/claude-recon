.class public final Lcom/anthropic/claude/stt/repo/MicrophoneInputLostException;
.super Ljava/lang/RuntimeException;
.source "SourceFile"


# instance fields
.field public final CF:I


# direct methods
.method public constructor <init>(I)V
    .locals 2

    invoke-static {p1}, Lj18/bf5;->G(I)Ljava/lang/String;

    move-result-object v0

    const-string v1, "Microphone input lost: "

    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    iput p1, p0, Lcom/anthropic/claude/stt/repo/MicrophoneInputLostException;->CF:I

    return-void
.end method
