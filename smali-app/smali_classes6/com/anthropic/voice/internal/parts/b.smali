.class public final Lcom/anthropic/voice/internal/parts/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lp93/q;


# instance fields
.field public final synthetic CF:Lp92/b0;


# direct methods
.method public constructor <init>(Lp92/b0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/voice/internal/parts/b;->CF:Lp92/b0;

    return-void
.end method


# virtual methods
.method public final B(Ljava/lang/Object;Ll19/px;)Ljava/lang/Object;
    .locals 2

    iget-object v0, p2, Ll19/px;->CG:Ljava/lang/Object;

    iget-boolean v1, p2, Ll19/px;->CH:Z

    if-eqz v1, :cond_0

    :try_start_0
    invoke-static {v0}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :cond_0
    invoke-static {v0}, Lp51/j;->F(Ljava/lang/Object;)V

    :try_start_1
    iget-object v0, p0, Lcom/anthropic/voice/internal/parts/b;->CF:Lp92/b0;

    const/4 v1, 0x1

    iput-boolean v1, p2, Ll19/px;->CH:Z

    check-cast v0, Lp92/z;

    iget-object v0, v0, Lp92/z;->CK:Lp92/k;

    invoke-interface {v0, p1, p2}, Lp92/b2;->N(Ljava/lang/Object;Lp58/f;)Ljava/lang/Object;

    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    sget-object v1, Lp59/b;->CF:Lp59/b;

    if-ne v0, v1, :cond_1

    return-object v1

    :cond_1
    :goto_0
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0

    :catchall_0
    sget-object v0, Lcom/anthropic/voice/internal/parts/CollectorGone;->CF:Lcom/anthropic/voice/internal/parts/CollectorGone;

    throw v0
.end method

.method public final emit(Ljava/lang/Object;Lp58/f;)Ljava/lang/Object;
    .locals 2

    new-instance v0, Ll19/px;

    const/16 v1, 0x12

    invoke-direct {v0, p0, p2, v1}, Ll19/px;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {p0, p1, v0}, Lcom/anthropic/voice/internal/parts/b;->B(Ljava/lang/Object;Ll19/px;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method
