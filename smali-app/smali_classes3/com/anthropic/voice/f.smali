.class public abstract Lcom/anthropic/voice/f;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static B(JLjava/lang/String;)I
    .locals 6

    invoke-static {p0, p1}, Lp80/j;->B0(J)Z

    move-result v0

    if-eqz v0, :cond_1

    sget-object v0, Lp80/m;->CJ:Lp80/m;

    invoke-static {p0, p1, v0}, Lp80/j;->B6(JLp80/m;)J

    move-result-wide v0

    const-wide/32 v2, -0x80000000

    const-wide/32 v4, 0x7fffffff

    invoke-static/range {v0 .. v5}, Lp76/v;->M(JJJ)J

    move-result-wide v0

    long-to-int v0, v0

    const/4 v1, 0x1

    if-ge v0, v1, :cond_0

    return v1

    :cond_0
    return v0

    :cond_1
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "WebRtcTransportOptions."

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " must be above zero, or null."

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ll11/r;->C(Ljava/lang/String;)Lcom/anthropic/voice/VoiceError$Unsupported;

    move-result-object v0

    throw v0
.end method
