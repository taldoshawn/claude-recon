.class public final Lcom/anthropic/claude/media/player/b;
.super Lg51/f;
.source "SourceFile"

# interfaces
.implements Lp69/j;


# instance fields
.field public final synthetic CH:Li05/d6;

.field public final synthetic CJ:Lb14/bc_;

.field public final synthetic CK:Lh9/c6;


# direct methods
.method public constructor <init>(Li05/d6;Lb14/bc_;Lh9/c6;)V
    .locals 2

    iput-object p1, p0, Lcom/anthropic/claude/media/player/b;->CH:Li05/d6;

    iput-object p2, p0, Lcom/anthropic/claude/media/player/b;->CJ:Lb14/bc_;

    iput-object p3, p0, Lcom/anthropic/claude/media/player/b;->CK:Lh9/c6;

    const/4 v0, 0x2

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-object v0, p0, Lcom/anthropic/claude/media/player/b;->CH:Li05/d6;

    iget-object v0, v0, Li05/d6;->H:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_2

    sget-object v3, Lg31/j;->CG:Lg31/j;

    sget-object v0, Lg31/l;->B:Lc48/m;

    if-eqz v0, :cond_0

    invoke-virtual {v0, v3}, Lc48/m;->H(Lg31/k;)Z

    move-result v1

    if-eqz v1, :cond_0

    const-string v1, "no playable video track"

    const-string v2, "LoopingVideo"

    invoke-virtual {v0, v3, v2, v1}, Lc48/m;->J(Lg31/k;Ljava/lang/String;Ljava/lang/String;)V

    :cond_0
    iget-object v0, p0, Lcom/anthropic/claude/media/player/b;->CH:Li05/d6;

    invoke-virtual {v0}, Li05/d6;->B()Li05/ct;

    move-result-object v0

    sget-object v1, Li05/ct;->CG:Li05/ct;

    if-ne v0, v1, :cond_1

    new-instance v3, Lcom/anthropic/claude/media/player/NoVideoTrackException;

    const-string v0, "the clip has no video track"

    invoke-direct {v3, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    goto :goto_0

    :cond_1
    new-instance v3, Lcom/anthropic/claude/media/player/UndecodableVideoException;

    const-string v0, "the device can decode none of the clip\'s tracks"

    invoke-direct {v3, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    :goto_0
    iget-object v0, p0, Lcom/anthropic/claude/media/player/b;->CJ:Lb14/bc_;

    invoke-virtual {v0}, Lb14/bc_;->stop()V

    iget-object p0, p0, Lcom/anthropic/claude/media/player/b;->CK:Lh9/c6;

    invoke-interface {p0}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/g;

    invoke-interface {v0, v3}, Lp69/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_2
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method
