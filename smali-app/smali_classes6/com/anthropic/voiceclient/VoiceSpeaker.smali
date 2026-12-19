.class public abstract Lcom/anthropic/voiceclient/VoiceSpeaker;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/anthropic/voiceclient/VoiceSpeaker$Refused;
    }
.end annotation


# direct methods
.method public static bridge synthetic B()J
    .locals 2

    invoke-static {}, Lcom/anthropic/voiceclient/VoiceSpeaker;->nativeApi()J

    move-result-wide v0

    return-wide v0
.end method

.method public static bridge synthetic B0(J)V
    .locals 0

    invoke-static {p0, p1}, Lcom/anthropic/voiceclient/VoiceSpeaker;->nativeSoundWasPlayed(J)V

    return-void
.end method

.method public static bridge synthetic B1(J[J)Z
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/anthropic/voiceclient/VoiceSpeaker;->nativeTakeVerdict(J[J)Z

    move-result p0

    return p0
.end method

.method public static B2([SI)V
    .locals 2

    if-ltz p1, :cond_0

    array-length v0, p0

    if-gt p1, v0, :cond_0

    return-void

    :cond_0
    const-string v0, "offset 0, length "

    const-string v1, ", array "

    invoke-static {p1, v0, v1}, Lc68/p;->Q(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    array-length p0, p0

    invoke-static {p0, v0}, Lp99/d;->Z(ILjava/lang/StringBuilder;)V

    return-void
.end method

.method public static B3()Z
    .locals 1

    sget-boolean v0, Ll37/b2;->B:Z

    if-eqz v0, :cond_0

    sget-boolean v0, Ll37/n;->B:Z

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public static B4(J[I)V
    .locals 2

    const-wide/16 v0, 0x0

    cmp-long v0, p0, v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    new-instance v0, Lcom/anthropic/voiceclient/VoiceSpeaker$Refused;

    const/4 v1, 0x0

    aget p2, p2, v1

    invoke-direct {v0, p2}, Lcom/anthropic/voiceclient/VoiceSpeaker$Refused;-><init>(I)V

    throw v0
.end method

.method public static B5(Ljava/lang/String;)I
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    sget-object v1, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    invoke-virtual {v0, v1}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    move-result-object v0

    invoke-static {v0}, Lcom/anthropic/voiceclient/VoiceSpeaker;->nativeMsToSay([B)I

    move-result v0

    return v0
.end method

.method public static bridge synthetic C(JJJ[[B[F[I)I
    .locals 10

    const/4 v9, 0x0

    move-wide v0, p0

    move-wide v2, p2

    move-wide v4, p4

    move-object/from16 v6, p6

    move-object/from16 v7, p7

    move-object/from16 v8, p8

    invoke-static/range {v0 .. v9}, Lcom/anthropic/voiceclient/VoiceSpeaker;->nativeArm(JJJ[[B[F[I[B)I

    move-result p0

    return p0
.end method

.method public static bridge synthetic D(J)I
    .locals 1

    const v0, 0xea60

    invoke-static {p0, p1, v0}, Lcom/anthropic/voiceclient/VoiceSpeaker;->nativeAwait(JI)I

    move-result p0

    return p0
.end method

.method public static bridge synthetic F(J)[J
    .locals 0

    invoke-static {p0, p1}, Lcom/anthropic/voiceclient/VoiceSpeaker;->nativeCounts(J)[J

    move-result-object p0

    return-object p0
.end method

.method public static bridge synthetic G(JII[I)J
    .locals 7

    const/16 v2, 0x3e80

    const/4 v5, 0x1

    move-wide v0, p0

    move v3, p2

    move v4, p3

    move-object v6, p4

    invoke-static/range {v0 .. v6}, Lcom/anthropic/voiceclient/VoiceSpeaker;->nativeCreateEnrolment(JIIIZ[I)J

    move-result-wide p0

    return-wide p0
.end method

.method public static bridge synthetic H(J[I)J
    .locals 1

    const/16 v0, 0x3e80

    invoke-static {p0, p1, v0, p2}, Lcom/anthropic/voiceclient/VoiceSpeaker;->nativeCreateListener(JI[I)J

    move-result-wide p0

    return-wide p0
.end method

.method public static bridge synthetic J([B[I)J
    .locals 0

    invoke-static {p0, p1}, Lcom/anthropic/voiceclient/VoiceSpeaker;->nativeCreateModel([B[I)J

    move-result-wide p0

    return-wide p0
.end method

.method public static bridge synthetic K(J)V
    .locals 0

    invoke-static {p0, p1}, Lcom/anthropic/voiceclient/VoiceSpeaker;->nativeDestroyEnrolment(J)V

    return-void
.end method

.method public static bridge synthetic L(J)V
    .locals 0

    invoke-static {p0, p1}, Lcom/anthropic/voiceclient/VoiceSpeaker;->nativeDestroyModel(J)V

    return-void
.end method

.method public static bridge synthetic M(J[B)V
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/anthropic/voiceclient/VoiceSpeaker;->nativeEncoded(J[B)V

    return-void
.end method

.method public static bridge synthetic N(J[B[I)[B
    .locals 0

    invoke-static {p0, p1, p2, p3}, Lcom/anthropic/voiceclient/VoiceSpeaker;->nativeEnrolVoiceClip(J[B[I)[B

    move-result-object p0

    return-object p0
.end method

.method public static bridge synthetic P(J[SI[I)V
    .locals 6

    const/4 v3, 0x0

    move-wide v0, p0

    move-object v2, p2

    move v4, p3

    move-object v5, p4

    invoke-static/range {v0 .. v5}, Lcom/anthropic/voiceclient/VoiceSpeaker;->nativeFeed(J[SII[I)V

    return-void
.end method

.method public static bridge synthetic Q(J)[B
    .locals 1

    const/4 v0, 0x1

    invoke-static {p0, p1, v0}, Lcom/anthropic/voiceclient/VoiceSpeaker;->nativeFinish(JZ)[B

    move-result-object p0

    return-object p0
.end method

.method public static bridge synthetic R([SIIJ)V
    .locals 6

    const/4 v3, 0x0

    move-object v2, p0

    move v4, p1

    move v5, p2

    move-wide v0, p3

    invoke-static/range {v0 .. v5}, Lcom/anthropic/voiceclient/VoiceSpeaker;->nativeHear(J[SIII)V

    return-void
.end method

.method public static bridge synthetic S(J)J
    .locals 0

    invoke-static {p0, p1}, Lcom/anthropic/voiceclient/VoiceSpeaker;->nativeHeard(J)J

    move-result-wide p0

    return-wide p0
.end method

.method public static bridge synthetic T(IJ)J
    .locals 0

    invoke-static {p1, p2, p0}, Lcom/anthropic/voiceclient/VoiceSpeaker;->nativePlace(JI)J

    move-result-wide p0

    return-wide p0
.end method

.method public static bridge synthetic V(J[J[J)Z
    .locals 0

    invoke-static {p0, p1, p2, p3}, Lcom/anthropic/voiceclient/VoiceSpeaker;->nativeRead(J[J[J)Z

    move-result p0

    return p0
.end method

.method public static bridge synthetic W(J)V
    .locals 0

    invoke-static {p0, p1}, Lcom/anthropic/voiceclient/VoiceSpeaker;->nativeRelease(J)V

    return-void
.end method

.method public static bridge synthetic X(IJ)V
    .locals 0

    invoke-static {p1, p2, p0}, Lcom/anthropic/voiceclient/VoiceSpeaker;->nativeSetRoute(JI)V

    return-void
.end method

.method public static bridge synthetic Z(J)V
    .locals 0

    invoke-static {p0, p1}, Lcom/anthropic/voiceclient/VoiceSpeaker;->nativeShut(J)V

    return-void
.end method

.method private static native nativeApi()J
.end method

.method private static native nativeArm(JJJ[[B[F[I[B)I
.end method

.method private static native nativeAwait(JI)I
.end method

.method private static native nativeCounts(J)[J
.end method

.method private static native nativeCreateEnrolment(JIIIZ[I)J
.end method

.method private static native nativeCreateListener(JI[I)J
.end method

.method private static native nativeCreateModel([B[I)J
.end method

.method private static native nativeDestroyEnrolment(J)V
.end method

.method private static native nativeDestroyModel(J)V
.end method

.method private static native nativeEncoded(J[B)V
.end method

.method private static native nativeEnrolVoiceClip(J[B[I)[B
.end method

.method private static native nativeFeed(J[SII[I)V
.end method

.method private static native nativeFinish(JZ)[B
.end method

.method private static native nativeHear(J[SIII)V
.end method

.method private static native nativeHeard(J)J
.end method

.method private static native nativeMsToSay([B)I
.end method

.method private static native nativePlace(JI)J
.end method

.method private static native nativeRead(J[J[J)Z
.end method

.method private static native nativeRelease(J)V
.end method

.method private static native nativeSetRoute(JI)V
.end method

.method private static native nativeShut(J)V
.end method

.method private static native nativeSoundWasPlayed(J)V
.end method

.method private static native nativeTakeVerdict(J[J)Z
.end method
