.class public final Lcom/anthropic/claude/conversation/channel/b;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final F:Ld27/c;


# instance fields
.field public final B:Ljava/lang/String;

.field public final C:J

.field public final D:Lp90/b0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Ld27/c;

    new-instance v1, Lcom/anthropic/claude/conversation/channel/StopAsk$UnansweredStopException;

    invoke-direct {v1}, Ljava/lang/Exception;-><init>()V

    invoke-direct {v0, v1}, Ld27/c;-><init>(Ljava/lang/Throwable;)V

    sput-object v0, Lcom/anthropic/claude/conversation/channel/b;->F:Ld27/c;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;J)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/conversation/channel/b;->B:Ljava/lang/String;

    iput-wide p2, p0, Lcom/anthropic/claude/conversation/channel/b;->C:J

    invoke-static {}, Lp90/b9;->C()Lp90/b0;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/conversation/channel/b;->D:Lp90/b0;

    return-void
.end method


# virtual methods
.method public final B(Lp96/f;Lf34/kp;Lf44/dp;)Ljava/lang/Object;
    .locals 7

    iget-object v4, p3, Lf44/dp;->CG:Ljava/lang/Object;

    iget-boolean v0, p3, Lf44/dp;->CH:Z

    const/4 v6, 0x0

    if-eqz v0, :cond_0

    iget-object v3, p3, Lf44/dp;->CJ:Ljava/lang/Object;

    check-cast v3, Lp90/cx;

    :try_start_0
    invoke-static {v4}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_0
    invoke-static {v4}, Lp51/j;->F(Ljava/lang/Object;)V

    invoke-static {}, Lp90/b9;->C()Lp90/b0;

    move-result-object v5

    new-instance v0, Lf41/kn;

    invoke-direct {v0, v5, p2}, Lf41/kn;-><init>(Lp90/b0;Lp69/g;)V

    const/4 v1, 0x3

    invoke-static {p1, v6, v6, v0, v1}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    move-result-object v3

    :try_start_1
    new-instance v4, Lp99/h;

    invoke-interface {p3}, Lp58/f;->getContext()Lp58/k;

    move-result-object v0

    invoke-direct {v4, v0}, Lp99/h;-><init>(Lp58/k;)V

    invoke-virtual {v5}, Lp90/cm;->BL()Lg12/s;

    move-result-object v0

    new-instance v1, Le99/q;

    const/4 v2, 0x2

    const/16 v5, 0x18

    invoke-direct {v1, v5, v2, v6}, Le99/q;-><init>(BILp58/f;)V

    invoke-virtual {v4, v0, v1}, Lp99/h;->J(Lg12/s;Lp69/j;)V

    iget-object p0, p0, Lcom/anthropic/claude/conversation/channel/b;->D:Lp90/b0;

    invoke-virtual {p0}, Lp90/cm;->BL()Lg12/s;

    move-result-object v0

    new-instance v1, Ld58/t;

    const/16 v5, 0x1a

    invoke-direct {v1, v5, v2, v6}, Ld58/t;-><init>(BILp58/f;)V

    invoke-virtual {v4, v0, v1}, Lp99/h;->J(Lg12/s;Lp69/j;)V

    iput-object v3, p3, Lf44/dp;->CJ:Ljava/lang/Object;

    const/4 v0, 0x1

    iput-boolean v0, p3, Lf44/dp;->CH:Z

    invoke-static {v4, p3}, Lp99/h;->F(Lp99/h;Lp58/f;)Ljava/lang/Object;

    move-result-object v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    sget-object v0, Lp59/b;->CF:Lp59/b;

    if-ne v4, v0, :cond_1

    return-object v0

    :cond_1
    :goto_0
    :try_start_2
    check-cast v4, Ld27/g;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    invoke-interface {v3, v6}, Lp90/c7;->J(Ljava/util/concurrent/CancellationException;)V

    return-object v4

    :catchall_1
    move-exception v0

    :goto_1
    invoke-interface {v3, v6}, Lp90/c7;->J(Ljava/util/concurrent/CancellationException;)V

    throw v0
.end method
