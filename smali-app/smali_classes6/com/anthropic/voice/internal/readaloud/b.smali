.class public final Lcom/anthropic/voice/internal/readaloud/b;
.super Lg51/f;
.source "SourceFile"

# interfaces
.implements Lp69/j;


# instance fields
.field public CH:Z

.field public final synthetic CJ:Ll25/r;


# direct methods
.method public constructor <init>(Ll25/r;)V
    .locals 2

    iput-object p1, p0, Lcom/anthropic/voice/internal/readaloud/b;->CJ:Ll25/r;

    const/4 v0, 0x2

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    sget-object v4, Lp59/b;->CF:Lp59/b;

    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p0, Lcom/anthropic/voice/internal/readaloud/b;->CH:Z

    if-nez v0, :cond_0

    :goto_0
    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/anthropic/voice/internal/readaloud/b;->CH:Z

    const-wide/16 v0, 0x64

    invoke-static {v0, v1, p0}, Lp90/b9;->V(JLp58/f;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v4, :cond_0

    return-object v4

    :cond_0
    iget-object v3, p0, Lcom/anthropic/voice/internal/readaloud/b;->CJ:Ll25/r;

    monitor-enter v3

    :try_start_0
    iget-object v0, v3, Ll25/r;->CP:Ll25/z;

    iget-boolean v1, v3, Ll25/r;->K1:Z

    invoke-virtual {v0, v1}, Ll25/z;->H2(Z)Ll25/x;

    move-result-object v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v3

    if-eqz v2, :cond_1

    instance-of v0, v2, Ll25/w;

    iget-object v1, p0, Lcom/anthropic/voice/internal/readaloud/b;->CJ:Ll25/r;

    if-eqz v0, :cond_2

    iget-object v0, v1, Ll25/r;->CL:Ll25/dh;

    invoke-virtual {v0, v2}, Ll25/dh;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1
    iget-object v0, p0, Lcom/anthropic/voice/internal/readaloud/b;->CJ:Ll25/r;

    invoke-virtual {v0}, Ll25/r;->H2()V

    goto :goto_0

    :cond_2
    iget-object v0, v1, Ll25/r;->CN:Ll25/dh;

    invoke-virtual {v0, v2}, Ll25/dh;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Lcom/anthropic/voice/internal/readaloud/DecodeAheadGaveUp;

    check-cast v2, Ll25/v;

    invoke-static {v2}, Lj77/f7;->B8(Ll25/v;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :catchall_0
    move-exception v0

    monitor-exit v3

    throw v0
.end method
