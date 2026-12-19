.class public final Lcom/anthropic/claude/code/remote/notification/SessionReplyActionWorker;
.super Landroidx/work/CoroutineWorker;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/anthropic/claude/code/remote/notification/SessionReplyActionWorker$DroppedEntryWorker;
    }
.end annotation


# instance fields
.field public final CM:Lf24/x;

.field public final CN:Lg53/m;

.field public final CP:Lc68/b1;

.field public final JX:Z

.field public final JZ:Lp69/l;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroidx/work/WorkerParameters;Lf24/x;Lg53/m;Lc68/b1;ZLp69/l;)V
    .locals 0

    .line 64
    invoke-direct {p0, p1, p2}, Landroidx/work/CoroutineWorker;-><init>(Landroid/content/Context;Landroidx/work/WorkerParameters;)V

    .line 65
    iput-object p3, p0, Lcom/anthropic/claude/code/remote/notification/SessionReplyActionWorker;->CM:Lf24/x;

    .line 66
    iput-object p4, p0, Lcom/anthropic/claude/code/remote/notification/SessionReplyActionWorker;->CN:Lg53/m;

    .line 67
    iput-object p5, p0, Lcom/anthropic/claude/code/remote/notification/SessionReplyActionWorker;->CP:Lc68/b1;

    .line 68
    iput-boolean p6, p0, Lcom/anthropic/claude/code/remote/notification/SessionReplyActionWorker;->JX:Z

    .line 69
    iput-object p7, p0, Lcom/anthropic/claude/code/remote/notification/SessionReplyActionWorker;->JZ:Lp69/l;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroidx/work/WorkerParameters;Lf24/x;Lg53/m;Lc68/b1;ZLp69/l;ILp70/j;)V
    .locals 8

    and-int/lit8 v0, p8, 0x40

    if-eqz v0, :cond_0

    new-instance p7, Ld51/t;

    sget-object v2, Ld38/gv;->B:Ld38/gv;

    const-string v4, ""

    const-string v5, "6a6ff751def0"

    move-object v0, p7

    const/4 v1, 0x4

    const/4 v3, 0x0

    const/4 v6, 0x0

    const/16 v7, 0x9

    invoke-direct/range {v0 .. v7}, Ld51/t;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    :cond_0
    invoke-direct/range {p0 .. p7}, Lcom/anthropic/claude/code/remote/notification/SessionReplyActionWorker;-><init>(Landroid/content/Context;Landroidx/work/WorkerParameters;Lf24/x;Lg53/m;Lc68/b1;ZLp69/l;)V

    return-void
.end method


# virtual methods
.method public final H(Lp58/f;)Ljava/lang/Object;
    .locals 2

    new-instance v0, Lf16/p2;

    check-cast p1, Lb70/j;

    const/16 v1, 0x8

    invoke-direct {v0, p0, p1, v1}, Lf16/p2;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {p0, v0}, Lcom/anthropic/claude/code/remote/notification/SessionReplyActionWorker;->L(Lf16/p2;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final L(Lf16/p2;)Ljava/lang/Object;
    .locals 10

    iget-object v3, p1, Lf16/p2;->CG:Ljava/lang/Object;

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-byte v0, p1, Lf16/p2;->CH:B

    sget-object v9, Lp59/b;->CF:Lp59/b;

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

    if-eq v0, v9, :cond_2

    :cond_1
    new-instance v0, Lf24/b0;

    new-instance v4, Lc6/k;

    const/16 v1, 0x1a

    invoke-direct {v4, p0, v1}, Lc6/k;-><init>(Ljava/lang/Object;B)V

    iget-object v1, p0, Lc08/b0;->CG:Landroidx/work/WorkerParameters;

    iget v5, v1, Landroidx/work/WorkerParameters;->F:I

    new-instance v6, Lf24/t;

    const/4 v1, 0x0

    invoke-direct {v6, p0, v1}, Lf24/t;-><init>(Lcom/anthropic/claude/code/remote/notification/SessionReplyActionWorker;B)V

    iget-object v7, p0, Lcom/anthropic/claude/code/remote/notification/SessionReplyActionWorker;->JZ:Lp69/l;

    iget-boolean v8, p0, Lcom/anthropic/claude/code/remote/notification/SessionReplyActionWorker;->JX:Z

    iget-object v1, p0, Lcom/anthropic/claude/code/remote/notification/SessionReplyActionWorker;->CM:Lf24/x;

    iget-object v2, p0, Lcom/anthropic/claude/code/remote/notification/SessionReplyActionWorker;->CN:Lg53/m;

    iget-object v3, p0, Lcom/anthropic/claude/code/remote/notification/SessionReplyActionWorker;->CP:Lc68/b1;

    invoke-direct/range {v0 .. v8}, Lf24/b0;-><init>(Lf24/x;Lg53/m;Lc68/b1;Lc6/k;ILf24/t;Lp69/l;Z)V

    const/4 v1, 0x2

    iput-byte v1, p1, Lf16/p2;->CH:B

    new-instance v1, Lf16/p2;

    const/16 v2, 0x9

    invoke-direct {v1, v0, p1, v2}, Lf16/p2;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {v0, v1}, Lf24/b0;->J(Lf16/p2;)Ljava/lang/Enum;

    move-result-object v3

    if-ne v3, v9, :cond_3

    :cond_2
    return-object v9

    :cond_3
    :goto_0
    check-cast v3, Lf24/z;

    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    if-eqz v0, :cond_4

    new-instance v0, Lc08/w;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    return-object v0

    :cond_4
    invoke-static {}, Lc08/z;->C()Lc08/x;

    move-result-object v0

    return-object v0
.end method
