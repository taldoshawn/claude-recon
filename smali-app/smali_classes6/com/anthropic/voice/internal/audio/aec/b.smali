.class public final synthetic Lcom/anthropic/voice/internal/audio/aec/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lp69/b;


# instance fields
.field public final synthetic CF:Lp90/b8;


# direct methods
.method public synthetic constructor <init>(Lp90/b8;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/voice/internal/audio/aec/b;->CF:Lp90/b8;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    new-instance v0, Lcom/anthropic/voice/internal/audio/aec/NativeCaptureControl$RequestedEnd;

    const-string v1, "the engine was asked to stop"

    invoke-direct {v0, v1}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    iget-object p0, p0, Lcom/anthropic/voice/internal/audio/aec/b;->CF:Lp90/b8;

    invoke-static {p0, v0}, Lp90/b9;->Q(Lp90/b8;Ljava/util/concurrent/CancellationException;)V

    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method
