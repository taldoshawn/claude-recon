.class public final Lcom/anthropic/opus/OpusEncoder;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/AutoCloseable;


# instance fields
.field public CF:J

.field public final CG:I


# direct methods
.method public constructor <init>(IIIIIIZIII)V
    .locals 5

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-boolean v0, Lk99/b;->B:Z

    const/4 v3, 0x0

    if-eqz v0, :cond_9

    const/4 v0, 0x2

    const/4 v1, 0x1

    if-eq p2, v1, :cond_0

    if-eq p2, v0, :cond_0

    const-string v0, "channels must be 1 or 2"

    invoke-static {v0}, Lp99/d;->B3(Ljava/lang/String;)V

    throw v3

    :cond_0
    if-ltz p6, :cond_8

    if-gt p6, v0, :cond_8

    iput p2, p0, Lcom/anthropic/opus/OpusEncoder;->CG:I

    if-eqz p4, :cond_2

    const/16 v1, 0x1f4

    if-lt p4, v1, :cond_1

    const v1, 0x7d000

    if-le p4, v1, :cond_2

    :cond_1
    const-string v0, "bitrate must be 500-512000 or 0, got "

    invoke-static {v0, p4}, Lz7/d;->R(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lp99/d;->B3(Ljava/lang/String;)V

    throw v3

    :cond_2
    const/4 v1, -0x1

    if-lt p5, v1, :cond_7

    const/16 v1, 0xa

    if-gt p5, v1, :cond_7

    if-eqz p8, :cond_3

    const/16 v1, 0xbb9

    if-eq p8, v1, :cond_3

    const/16 v1, 0xbba

    if-eq p8, v1, :cond_3

    const-string v0, "signal"

    invoke-static {v0}, Lp99/d;->B3(Ljava/lang/String;)V

    throw v3

    :cond_3
    if-ltz p9, :cond_6

    if-gt p9, v0, :cond_6

    if-ltz p10, :cond_5

    const/16 v0, 0x64

    if-gt p10, v0, :cond_5

    invoke-static/range {p1 .. p10}, Lcom/anthropic/opus/OpusEncoder;->nativeCreate(IIIIIIZIII)J

    move-result-wide v0

    iput-wide v0, p0, Lcom/anthropic/opus/OpusEncoder;->CF:J

    const-wide/16 v4, 0x0

    cmp-long v0, v0, v4

    if-eqz v0, :cond_4

    return-void

    :cond_4
    const-string v0, " channels="

    const-string v1, " application="

    const-string v2, "opus_encoder_create rejected sampleRate="

    invoke-static {v2, p1, p2, v0, v1}, Lc68/p;->R(Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, " or a setting"

    invoke-static {v0, v1, p3}, Ld98/fq;->M(Ljava/lang/StringBuilder;Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lp99/d;->B3(Ljava/lang/String;)V

    throw v3

    :cond_5
    const-string v0, "packetLossPercent must be 0-100, got "

    invoke-static {v0, p10}, Lz7/d;->R(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lp99/d;->B3(Ljava/lang/String;)V

    throw v3

    :cond_6
    const-string v0, "inbandFec"

    invoke-static {v0}, Lp99/d;->B3(Ljava/lang/String;)V

    throw v3

    :cond_7
    const-string v0, "complexity must be 0-10 or -1, got "

    invoke-static {v0, p5}, Lz7/d;->R(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lp99/d;->B3(Ljava/lang/String;)V

    throw v3

    :cond_8
    const-string v0, "bitrateMode"

    invoke-static {v0}, Lp99/d;->B3(Ljava/lang/String;)V

    throw v3

    :cond_9
    const-string v0, "libanthropic_opus not loaded"

    sget-object v1, Lk99/b;->C:Ljava/lang/Throwable;

    invoke-static {v0, v1}, Lio/sentry/hl;->J(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v3
.end method

.method public static F()J
    .locals 3

    sget-boolean v0, Lk99/b;->B:Z

    const-wide/16 v1, 0x0

    if-nez v0, :cond_0

    return-wide v1

    :cond_0
    :try_start_0
    invoke-static {}, Lcom/anthropic/opus/OpusEncoder;->nativeEncoderApi()J

    move-result-wide v0
    :try_end_0
    .catch Ljava/lang/UnsatisfiedLinkError; {:try_start_0 .. :try_end_0} :catch_0

    return-wide v0

    :catch_0
    return-wide v1
.end method

.method private static native nativeCreate(IIIIIIZIII)J
.end method

.method private static native nativeDestroy(J)V
.end method

.method private static native nativeEncode(J[SII[B)I
.end method

.method private static native nativeEncoderApi()J
.end method

.method private static native nativeVersion()Ljava/lang/String;
.end method


# virtual methods
.method public final B([SI[B)I
    .locals 7

    iget-wide v5, p0, Lcom/anthropic/opus/OpusEncoder;->CF:J

    const-wide/16 v0, 0x0

    cmp-long v0, v5, v0

    const/4 v4, 0x0

    if-eqz v0, :cond_3

    if-lez p2, :cond_2

    int-to-long v0, p2

    iget p0, p0, Lcom/anthropic/opus/OpusEncoder;->CG:I

    int-to-long v2, p0

    mul-long/2addr v0, v2

    array-length v2, p1

    int-to-long v2, v2

    cmp-long v0, v0, v2

    if-gtz v0, :cond_2

    array-length v0, p3

    const/16 v1, 0xfa0

    if-lt v0, v1, :cond_1

    move-object p0, p1

    const/4 p1, 0x0

    invoke-static/range {v5 .. v10}, Lcom/anthropic/opus/OpusEncoder;->nativeEncode(J[SII[B)I

    move-result p3

    if-ltz p3, :cond_0

    return p3

    :cond_0
    const-string v0, "opus_encode failed: "

    invoke-static {v0, p3}, Lz7/d;->R(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lp99/d;->Q(Ljava/lang/String;)V

    return v4

    :cond_1
    new-instance v3, Ljava/lang/IllegalArgumentException;

    array-length p3, p3

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "out must hold MAX_PACKET_BYTES (4000), got "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v3, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v3

    :cond_2
    invoke-static {}, Lf62/bs;->D()V

    return v4

    :cond_3
    const-string v0, "closed"

    invoke-static {v0}, Lp99/d;->Q(Ljava/lang/String;)V

    return v4
.end method

.method public final close()V
    .locals 5

    iget-wide v0, p0, Lcom/anthropic/opus/OpusEncoder;->CF:J

    const-wide/16 v3, 0x0

    cmp-long v2, v0, v3

    if-eqz v2, :cond_0

    invoke-static {v0, v1}, Lcom/anthropic/opus/OpusEncoder;->nativeDestroy(J)V

    iput-wide v3, p0, Lcom/anthropic/opus/OpusEncoder;->CF:J

    :cond_0
    return-void
.end method
