.class public final Lcom/anthropic/voice/internal/readaloud/c;
.super Lg51/f;
.source "SourceFile"

# interfaces
.implements Lp69/j;


# instance fields
.field public CH:B

.field public final synthetic CJ:Ll14/d;

.field public final synthetic CK:Lh34/kj;

.field public final synthetic CL:Lf15/dz;


# direct methods
.method public constructor <init>(Ll14/d;Lh34/kj;Lf15/dz;)V
    .locals 2

    iput-object p1, p0, Lcom/anthropic/voice/internal/readaloud/c;->CJ:Ll14/d;

    iput-object p2, p0, Lcom/anthropic/voice/internal/readaloud/c;->CK:Lh34/kj;

    iput-object p3, p0, Lcom/anthropic/voice/internal/readaloud/c;->CL:Lf15/dz;

    const/4 v0, 0x2

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    iget-byte v0, p0, Lcom/anthropic/voice/internal/readaloud/c;->CH:B

    sget-object v3, Lp59/b;->CF:Lp59/b;

    const/4 v1, 0x1

    if-eqz v0, :cond_1

    if-eq v0, v1, :cond_0

    :try_start_0
    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    goto :goto_1

    :cond_0
    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Lcom/anthropic/voice/internal/readaloud/AudioPlaybackException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :cond_1
    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    :try_start_1
    iget-object v0, p0, Lcom/anthropic/voice/internal/readaloud/c;->CJ:Ll14/d;

    invoke-interface {v0}, Ll14/b;->FT()Lp93/p;

    move-result-object v0

    invoke-static {v0}, Lp93/v;->K(Lp93/p;)Lp93/f;

    move-result-object v5

    new-instance v4, Lk92/c9;

    iget-object v0, p0, Lcom/anthropic/voice/internal/readaloud/c;->CL:Lf15/dz;

    const/4 v2, 0x5

    invoke-direct {v4, v0, v2}, Lk92/c9;-><init>(Ljava/lang/Object;B)V

    iput-byte v1, p0, Lcom/anthropic/voice/internal/readaloud/c;->CH:B

    invoke-interface {v5, v4, p0}, Lp93/p;->B(Lp93/q;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    if-eq v0, v3, :cond_2

    :goto_0
    iget-object v0, p0, Lcom/anthropic/voice/internal/readaloud/c;->CK:Lh34/kj;

    const/4 v1, 0x2

    iput-byte v1, p0, Lcom/anthropic/voice/internal/readaloud/c;->CH:B

    invoke-virtual {v0, p0}, Lg51/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_2
    .catch Lcom/anthropic/voice/internal/readaloud/AudioPlaybackException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    if-ne p0, v3, :cond_3

    :cond_2
    return-object v3

    :cond_3
    :goto_1
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0

    :catch_0
    move-exception v0

    new-instance v1, Lcom/anthropic/voice/internal/readaloud/AudioDecoderException;

    invoke-direct {v1, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/Throwable;)V

    throw v1

    :catch_1
    move-exception v0

    throw v0

    :catch_2
    move-exception v0

    throw v0
.end method
