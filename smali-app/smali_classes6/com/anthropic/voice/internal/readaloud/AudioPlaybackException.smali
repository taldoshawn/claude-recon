.class final Lcom/anthropic/voice/internal/readaloud/AudioPlaybackException;
.super Ljava/lang/Exception;
.source "SourceFile"


# instance fields
.field public final CF:Ljava/lang/Integer;

.field public final CG:Ljava/lang/Integer;


# direct methods
.method public constructor <init>(Ljava/lang/Exception;Ljava/lang/Integer;Ljava/lang/Integer;)V
    .locals 0

    invoke-direct {p0, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/Throwable;)V

    iput-object p2, p0, Lcom/anthropic/voice/internal/readaloud/AudioPlaybackException;->CF:Ljava/lang/Integer;

    iput-object p3, p0, Lcom/anthropic/voice/internal/readaloud/AudioPlaybackException;->CG:Ljava/lang/Integer;

    return-void
.end method


# virtual methods
.method public final B()Ljava/lang/Integer;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/voice/internal/readaloud/AudioPlaybackException;->CG:Ljava/lang/Integer;

    return-object v0
.end method

.method public final C()Ljava/lang/Integer;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/voice/internal/readaloud/AudioPlaybackException;->CF:Ljava/lang/Integer;

    return-object v0
.end method
