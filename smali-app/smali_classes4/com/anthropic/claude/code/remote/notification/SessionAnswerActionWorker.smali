.class public final Lcom/anthropic/claude/code/remote/notification/SessionAnswerActionWorker;
.super Landroidx/work/CoroutineWorker;
.source "SourceFile"


# instance fields
.field public final CM:Lf24/q;

.field public final CN:Lg53/m;

.field public final CP:Lc68/b1;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroidx/work/WorkerParameters;Lf24/q;Lg53/m;Lc68/b1;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Landroidx/work/CoroutineWorker;-><init>(Landroid/content/Context;Landroidx/work/WorkerParameters;)V

    iput-object p3, p0, Lcom/anthropic/claude/code/remote/notification/SessionAnswerActionWorker;->CM:Lf24/q;

    iput-object p4, p0, Lcom/anthropic/claude/code/remote/notification/SessionAnswerActionWorker;->CN:Lg53/m;

    iput-object p5, p0, Lcom/anthropic/claude/code/remote/notification/SessionAnswerActionWorker;->CP:Lc68/b1;

    return-void
.end method


# virtual methods
.method public final H(Lp58/f;)Ljava/lang/Object;
    .locals 2

    new-instance v0, Lf16/p2;

    check-cast p1, Lb70/j;

    const/4 v1, 0x7

    invoke-direct {v0, p0, p1, v1}, Lf16/p2;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {p0, v0}, Lcom/anthropic/claude/code/remote/notification/SessionAnswerActionWorker;->L(Lf16/p2;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final L(Lf16/p2;)Ljava/lang/Object;
    .locals 7

    iget-object v0, p1, Lf16/p2;->CG:Ljava/lang/Object;

    invoke-static {v0}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-byte v0, p1, Lf16/p2;->CH:B

    sget-object v6, Lp59/b;->CF:Lp59/b;

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    if-eq v0, v1, :cond_1

    goto :goto_0

    :cond_0
    iput-byte v1, p1, Lf16/p2;->CH:B

    new-instance v0, Ld98/n9;

    const/16 v1, 0x12

    invoke-direct {v0, p1, v1}, Ld98/n9;-><init>(Lp58/f;B)V

    iget-object v1, p0, Lc08/b0;->CF:Landroid/content/Context;

    invoke-static {v1, v0}, Lf07/l;->P(Landroid/content/Context;Ld98/n9;)Ljava/lang/Object;

    move-result-object v0

    if-eq v0, v6, :cond_2

    :cond_1
    new-instance v0, Lf24/r;

    new-instance v4, Lc6/k;

    const/16 v1, 0x19

    invoke-direct {v4, p0, v1}, Lc6/k;-><init>(Ljava/lang/Object;B)V

    new-instance v5, Lf24/p;

    const/4 v1, 0x0

    invoke-direct {v5, p0, v1}, Lf24/p;-><init>(Lcom/anthropic/claude/code/remote/notification/SessionAnswerActionWorker;B)V

    iget-object v1, p0, Lcom/anthropic/claude/code/remote/notification/SessionAnswerActionWorker;->CM:Lf24/q;

    iget-object v2, p0, Lcom/anthropic/claude/code/remote/notification/SessionAnswerActionWorker;->CN:Lg53/m;

    iget-object v3, p0, Lcom/anthropic/claude/code/remote/notification/SessionAnswerActionWorker;->CP:Lc68/b1;

    invoke-direct/range {v0 .. v5}, Lf24/r;-><init>(Lf24/q;Lg53/m;Lc68/b1;Lc6/k;Lf24/p;)V

    const/4 v1, 0x2

    iput-byte v1, p1, Lf16/p2;->CH:B

    new-instance v1, Lf19/c3;

    const/16 v2, 0xb

    invoke-direct {v1, v0, p1, v2}, Lf19/c3;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {v0, v1}, Lf24/r;->C(Lf19/c3;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v6, :cond_3

    :cond_2
    return-object v6

    :cond_3
    :goto_0
    invoke-static {}, Lc08/z;->C()Lc08/x;

    move-result-object v0

    return-object v0
.end method

.method public final M(Ljava/lang/String;ZZZ)V
    .locals 11

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/notification/SessionAnswerActionWorker;->CM:Lf24/q;

    iget-object v1, v0, Lf24/q;->C:Ljava/lang/String;

    iget-object v2, v0, Lf24/q;->D:Ljava/lang/String;

    iget-object v3, p0, Lcom/anthropic/claude/code/remote/notification/SessionAnswerActionWorker;->CP:Lc68/b1;

    invoke-interface {v3, v2}, Lc68/b1;->F(Ljava/lang/String;)Z

    move-result v3

    xor-int/lit8 v5, v3, 0x1

    iget-boolean v8, v0, Lf24/q;->Q:Z

    new-instance v10, Lf24/p;

    const/4 v0, 0x1

    invoke-direct {v10, p0, v0}, Lf24/p;-><init>(Lcom/anthropic/claude/code/remote/notification/SessionAnswerActionWorker;B)V

    iget-object v0, p0, Lc08/b0;->CF:Landroid/content/Context;

    sget-object v3, Lg39/s;->CK:Lg39/s;

    move v4, p2

    move-object v6, p1

    move v7, p3

    move v9, p4

    invoke-static/range {v0 .. v10}, Lg39/d;->C(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lg39/s;ZZLjava/lang/String;ZZZLp69/b;)V

    return-void
.end method
