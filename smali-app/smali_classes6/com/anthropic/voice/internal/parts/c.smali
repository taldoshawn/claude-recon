.class public final Lcom/anthropic/voice/internal/parts/c;
.super Lg51/g;
.source "SourceFile"

# interfaces
.implements Lp69/j;


# instance fields
.field public CJ:Z

.field public final synthetic CK:Lp69/b;

.field public final synthetic CL:Ljava/lang/String;

.field public final synthetic CM:Lp92/b0;


# direct methods
.method public constructor <init>(Lp69/b;Ljava/lang/String;Lp92/b0;)V
    .locals 2

    iput-object p1, p0, Lcom/anthropic/voice/internal/parts/c;->CK:Lp69/b;

    iput-object p2, p0, Lcom/anthropic/voice/internal/parts/c;->CL:Ljava/lang/String;

    iput-object p3, p0, Lcom/anthropic/voice/internal/parts/c;->CM:Lp92/b0;

    const/4 v0, 0x2

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    iget-object v3, p0, Lg51/g;->CH:Ljava/lang/Object;

    check-cast v3, Lp90/b8;

    iget-boolean v0, p0, Lcom/anthropic/voice/internal/parts/c;->CJ:Z

    iget-object v6, p0, Lcom/anthropic/voice/internal/parts/c;->CM:Lp92/b0;

    if-eqz v0, :cond_0

    :try_start_0
    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catch Lcom/anthropic/voice/internal/parts/CollectorGone; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception v0

    goto :goto_0

    :cond_0
    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    :try_start_1
    iget-object v0, p0, Lcom/anthropic/voice/internal/parts/c;->CK:Lp69/b;

    invoke-interface {v0}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lp93/p;

    new-instance v5, Lcom/anthropic/voice/internal/parts/b;

    invoke-direct {v5, v6}, Lcom/anthropic/voice/internal/parts/b;-><init>(Lp92/b0;)V

    iput-object v3, p0, Lg51/g;->CH:Ljava/lang/Object;

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/anthropic/voice/internal/parts/c;->CJ:Z

    invoke-interface {v4, v5, p0}, Lp93/p;->B(Lp93/q;Lp58/f;)Ljava/lang/Object;

    move-result-object p0
    :try_end_1
    .catch Lcom/anthropic/voice/internal/parts/CollectorGone; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    sget-object v0, Lp59/b;->CF:Lp59/b;

    if-ne p0, v0, :cond_1

    return-object v0

    :goto_0
    invoke-static {v3}, Lp90/b9;->Z(Lp90/b8;)V

    iget-object v1, p0, Lcom/anthropic/voice/internal/parts/c;->CL:Ljava/lang/String;

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/16 v5, 0x7c

    invoke-static/range {v0 .. v5}, Lj77/f5;->C5(Ljava/lang/Throwable;Ljava/lang/String;ILjava/util/Map;Ljava/util/List;I)V

    :catch_0
    :cond_1
    :goto_1
    check-cast v6, Lp92/z;

    const/4 v0, 0x0

    invoke-virtual {v6, v0}, Lp92/z;->M(Ljava/lang/Throwable;)Z

    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method
