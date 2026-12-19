.class public final Lcom/anthropic/webrtc/apm/AudioProcessor;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/AutoCloseable;


# static fields
.field public static final CF:Z

.field public static final CG:Ljava/lang/Throwable;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    :try_start_0
    const-string v0, "anthropic_apm"

    invoke-static {v0}, Lk77/c;->B(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 v0, 0x0

    const/4 v1, 0x1

    goto :goto_0

    :catchall_0
    move-exception v0

    const/4 v1, 0x0

    :goto_0
    sput-boolean v1, Lcom/anthropic/webrtc/apm/AudioProcessor;->CF:Z

    sput-object v0, Lcom/anthropic/webrtc/apm/AudioProcessor;->CG:Ljava/lang/Throwable;

    return-void
.end method

.method public static B()J
    .locals 3

    sget-boolean v0, Lcom/anthropic/webrtc/apm/AudioProcessor;->CF:Z

    const-wide/16 v1, 0x0

    if-nez v0, :cond_0

    return-wide v1

    :cond_0
    :try_start_0
    invoke-static {}, Lcom/anthropic/webrtc/apm/AudioProcessor;->nativeCInterface()J

    move-result-wide v0
    :try_end_0
    .catch Ljava/lang/UnsatisfiedLinkError; {:try_start_0 .. :try_end_0} :catch_0

    return-wide v0

    :catch_0
    return-wide v1
.end method

.method private static native nativeCInterface()J
.end method

.method private static native nativeCreate(ZZZIZF)J
.end method

.method private static native nativeDestroy(J)V
.end method

.method private static native nativeGetStatistics(J[D)V
.end method

.method private static native nativeProcess(J[SIIZ)I
.end method

.method private static native nativeReinitialize(J)V
.end method

.method private static native nativeSetStreamDelayMs(JI)I
.end method


# virtual methods
.method public final close()V
    .locals 1

    const/4 v0, 0x0

    throw v0
.end method
