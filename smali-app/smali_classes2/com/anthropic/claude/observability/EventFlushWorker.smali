.class public final Lcom/anthropic/claude/observability/EventFlushWorker;
.super Landroidx/work/CoroutineWorker;
.source "SourceFile"


# instance fields
.field public final CM:Li36/bc_;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroidx/work/WorkerParameters;Li36/bc_;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Landroidx/work/CoroutineWorker;-><init>(Landroid/content/Context;Landroidx/work/WorkerParameters;)V

    iput-object p3, p0, Lcom/anthropic/claude/observability/EventFlushWorker;->CM:Li36/bc_;

    return-void
.end method


# virtual methods
.method public final H(Lp58/f;)Ljava/lang/Object;
    .locals 2

    new-instance v0, Li36/p;

    check-cast p1, Lb70/j;

    const/4 v1, 0x2

    invoke-direct {v0, p0, p1, v1}, Li36/p;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {p0, v0}, Lcom/anthropic/claude/observability/EventFlushWorker;->L(Li36/p;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final L(Li36/p;)Ljava/lang/Object;
    .locals 4

    iget-object v0, p0, Lc08/b0;->CG:Landroidx/work/WorkerParameters;

    iget v3, v0, Landroidx/work/WorkerParameters;->F:I

    iget-object v2, p1, Li36/p;->CG:Ljava/lang/Object;

    invoke-static {v2}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p1, Li36/p;->CH:Z

    if-nez v0, :cond_0

    new-instance v2, Lh81/b1;

    const/16 v0, 0x16

    invoke-direct {v2, p0, v0}, Lh81/b1;-><init>(Ljava/lang/Object;B)V

    const/4 v1, 0x1

    iput-boolean v1, p1, Li36/p;->CH:Z

    iget-object p0, p0, Lcom/anthropic/claude/observability/EventFlushWorker;->CM:Li36/bc_;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, Lf78/l;

    invoke-direct {v0, p0, p1, v1}, Lf78/l;-><init>(Ljava/lang/Object;Lp58/f;B)V

    sget-object v1, Li36/bs;->CF:Li36/bs;

    invoke-virtual {p0, v1, v3, v2, v0}, Li36/bc_;->G(Li36/bs;ILp69/b;Lf78/l;)Ljava/lang/Object;

    move-result-object v2

    sget-object v0, Lp59/b;->CF:Lp59/b;

    if-ne v2, v0, :cond_0

    return-object v0

    :cond_0
    check-cast v2, Lg19/z;

    iget-boolean v0, v2, Lg19/z;->C:Z

    if-nez v0, :cond_1

    invoke-static {}, Lc08/z;->C()Lc08/x;

    move-result-object v0

    return-object v0

    :cond_1
    const/4 v0, 0x2

    if-ge v3, v0, :cond_2

    new-instance v0, Lc08/w;

    invoke-direct {v0}, Lc08/w;-><init>()V

    return-object v0

    :cond_2
    new-instance v0, Lc08/v;

    invoke-direct {v0}, Lc08/v;-><init>()V

    return-object v0
.end method
