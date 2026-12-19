.class public final Lcom/anthropic/voice/VoiceError$Offline;
.super Lcom/anthropic/voice/VoiceError;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/voice/VoiceError;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Offline"
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 2

    const-string v0, "The server could not be reached."

    const/4 v1, 0x1

    invoke-direct {p0, v0, v1}, Lcom/anthropic/voice/VoiceError;-><init>(Ljava/lang/String;Z)V

    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 3

    instance-of v0, p1, Lcom/anthropic/voice/VoiceError$Offline;

    if-eqz v0, :cond_0

    iget-boolean v0, p0, Lcom/anthropic/voice/VoiceError;->CG:Z

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    iget-object p0, p0, Lcom/anthropic/voice/VoiceError;->CF:Ljava/lang/String;

    filled-new-array {p0, v0}, [Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Lp52/v;->T([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v2

    check-cast p1, Lcom/anthropic/voice/VoiceError$Offline;

    iget-object v0, p1, Lcom/anthropic/voice/VoiceError;->CF:Ljava/lang/String;

    iget-boolean v1, p1, Lcom/anthropic/voice/VoiceError;->CG:Z

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    filled-new-array {v0, v1}, [Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Lp52/v;->T([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-virtual {v2, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final hashCode()I
    .locals 1

    iget-boolean v0, p0, Lcom/anthropic/voice/VoiceError;->CG:Z

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    iget-object p0, p0, Lcom/anthropic/voice/VoiceError;->CF:Ljava/lang/String;

    filled-new-array {p0, v0}, [Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Lp52/v;->T([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    const-string v0, "VoiceError.Offline(retryable="

    const-string v1, ")"

    iget-boolean p0, p0, Lcom/anthropic/voice/VoiceError;->CG:Z

    invoke-static {v0, v1, p0}, Lc70/wq;->M(Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
