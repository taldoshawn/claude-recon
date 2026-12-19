.class public final Lcom/anthropic/voiceclient/VoiceVideo;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/AutoCloseable;


# direct methods
.method public static synthetic B(JJ)V
    .locals 0

    invoke-static {p2, p3, p0, p1}, Lcom/anthropic/voiceclient/VoiceVideo;->nativeJoinCall(JJ)V

    return-void
.end method

.method private static native nativeCodec(JI)I
.end method

.method private static native nativeCounts(JI[J)V
.end method

.method private static native nativeCreate([I[IIIII[I[IIIZIIII[I[I)J
.end method

.method private static native nativeDecoded(JIJII)J
.end method

.method private static native nativeEndTheSession(J)V
.end method

.method private static native nativeGrant(JIIIIIIZZ)V
.end method

.method private static native nativeIdOfTheNextName(JI)J
.end method

.method private static native nativeJoinCall(JJ)V
.end method

.method private static native nativeJoinClient(JJ)V
.end method

.method private static native nativeOffer(JIIIIJ[I)I
.end method

.method private static native nativeReceivedCounts(JI[J)V
.end method

.method private static native nativeRefuse(JIJ)Z
.end method

.method private static native nativeSaid(JII)V
.end method

.method private static native nativeSend(JIIILjava/nio/ByteBuffer;IIJI)Z
.end method

.method private static native nativeSendLayers(JI)V
.end method

.method private static native nativeShow(JII)V
.end method

.method private static native nativeShutAndRelease(J)V
.end method

.method private static native nativeStopTaking(J)V
.end method

.method private static native nativeTake(JLjava/nio/ByteBuffer;I[J)Z
.end method

.method private static native nativeWatch(JIZ)V
.end method

.method private static native nativeWordToSay(JI)I
.end method


# virtual methods
.method public final close()V
    .locals 1

    const/4 v0, 0x0

    throw v0
.end method
