.class public final Lcom/anthropic/opus/OpusDecoder;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/AutoCloseable;


# instance fields
.field public CF:J

.field public final CG:I

.field public final CH:I


# direct methods
.method public constructor <init>(II)V
    .locals 5

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-boolean v0, Lk99/b;->B:Z

    const/4 v2, 0x0

    if-eqz v0, :cond_2

    const/4 v0, 0x1

    if-eq p2, v0, :cond_0

    const/4 v0, 0x2

    if-eq p2, v0, :cond_0

    const-string v0, "channels must be 1 or 2"

    invoke-static {v0}, Lp99/d;->B3(Ljava/lang/String;)V

    throw v2

    :cond_0
    iput p2, p0, Lcom/anthropic/opus/OpusDecoder;->CG:I

    iput p1, p0, Lcom/anthropic/opus/OpusDecoder;->CH:I

    invoke-static {p1, p2, v2}, Lcom/anthropic/opus/OpusDecoder;->nativeCreate(III)J

    move-result-wide v0

    iput-wide v0, p0, Lcom/anthropic/opus/OpusDecoder;->CF:J

    const-wide/16 v3, 0x0

    cmp-long v0, v0, v3

    if-eqz v0, :cond_1

    return-void

    :cond_1
    const-string v0, "opus_decoder_create rejected sampleRate="

    const-string v1, " channels="

    invoke-static {p1, v0, v1, p2}, Le8/l;->Q(ILjava/lang/String;Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lp99/d;->B3(Ljava/lang/String;)V

    throw v2

    :cond_2
    const-string v0, "libanthropic_opus not loaded"

    sget-object v1, Lk99/b;->C:Ljava/lang/Throwable;

    invoke-static {v0, v1}, Lio/sentry/hl;->J(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v2
.end method

.method public static F()J
    .locals 3

    sget-boolean v0, Lk99/b;->B:Z

    const-wide/16 v1, 0x0

    if-nez v0, :cond_0

    return-wide v1

    :cond_0
    :try_start_0
    invoke-static {}, Lcom/anthropic/opus/OpusDecoder;->nativeDecoderApi()J

    move-result-wide v0
    :try_end_0
    .catch Ljava/lang/UnsatisfiedLinkError; {:try_start_0 .. :try_end_0} :catch_0

    return-wide v0

    :catch_0
    return-wide v1
.end method

.method private static native nativeCreate(III)J
.end method

.method private static native nativeDecode(J[BI[SIIZ)I
.end method

.method private static native nativeDecoderApi()J
.end method

.method private static native nativeDestroy(J)V
.end method

.method private static native nativeReset(J)V
.end method


# virtual methods
.method public final B([BI[SIZ)I
    .locals 7

    iget-wide v5, p0, Lcom/anthropic/opus/OpusDecoder;->CF:J

    const-wide/16 v0, 0x0

    cmp-long v0, v5, v0

    const/4 v4, 0x0

    if-eqz v0, :cond_7

    if-eqz p1, :cond_1

    if-ltz p2, :cond_0

    array-length v0, p1

    if-le p2, v0, :cond_1

    :cond_0
    invoke-static {}, Lf62/bs;->D()V

    return v4

    :cond_1
    if-lez p4, :cond_6

    int-to-long v0, p4

    iget v2, p0, Lcom/anthropic/opus/OpusDecoder;->CG:I

    int-to-long v2, v2

    mul-long/2addr v0, v2

    array-length v2, p3

    int-to-long v2, v2

    cmp-long v0, v0, v2

    if-gtz v0, :cond_6

    if-eqz p1, :cond_2

    if-eqz p2, :cond_2

    if-eqz p5, :cond_3

    :cond_2
    iget p0, p0, Lcom/anthropic/opus/OpusDecoder;->CH:I

    div-int/lit16 v0, p0, 0x190

    rem-int v1, p4, v0

    if-nez v1, :cond_5

    :cond_3
    move-object p0, p1

    move p1, p2

    move-object p2, p3

    const/4 p3, 0x0

    invoke-static/range {v5 .. v12}, Lcom/anthropic/opus/OpusDecoder;->nativeDecode(J[BI[SIIZ)I

    move-result p2

    if-ltz p2, :cond_4

    return p2

    :cond_4
    const-string v0, "opus_decode failed: "

    invoke-static {v0, p2}, Lz7/d;->R(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lp99/d;->Q(Ljava/lang/String;)V

    return v4

    :cond_5
    const-string v1, "a concealed or FEC-recovered frame must be a multiple of 2.5 ms ("

    const-string v2, " samples), got "

    invoke-static {v0, v1, v2, p4}, Le8/l;->Q(ILjava/lang/String;Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lp99/d;->B3(Ljava/lang/String;)V

    return v4

    :cond_6
    invoke-static {}, Lf62/bs;->D()V

    return v4

    :cond_7
    const-string v0, "closed"

    invoke-static {v0}, Lp99/d;->Q(Ljava/lang/String;)V

    return v4
.end method

.method public final close()V
    .locals 5

    iget-wide v0, p0, Lcom/anthropic/opus/OpusDecoder;->CF:J

    const-wide/16 v3, 0x0

    cmp-long v2, v0, v3

    if-eqz v2, :cond_0

    invoke-static {v0, v1}, Lcom/anthropic/opus/OpusDecoder;->nativeDestroy(J)V

    iput-wide v3, p0, Lcom/anthropic/opus/OpusDecoder;->CF:J

    :cond_0
    return-void
.end method

.method public final reset()V
    .locals 4

    iget-wide v0, p0, Lcom/anthropic/opus/OpusDecoder;->CF:J

    const-wide/16 v2, 0x0

    cmp-long v2, v0, v2

    if-eqz v2, :cond_0

    invoke-static {v0, v1}, Lcom/anthropic/opus/OpusDecoder;->nativeReset(J)V

    return-void

    :cond_0
    const-string v0, "closed"

    invoke-static {v0}, Lp99/d;->Q(Ljava/lang/String;)V

    return-void
.end method
