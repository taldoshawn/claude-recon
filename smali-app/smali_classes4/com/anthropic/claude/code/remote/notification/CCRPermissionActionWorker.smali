.class public final Lcom/anthropic/claude/code/remote/notification/CCRPermissionActionWorker;
.super Landroidx/work/CoroutineWorker;
.source "SourceFile"


# instance fields
.field public final CM:Lf24/l;

.field public final CN:Lg53/m;

.field public final CP:Lc68/b1;

.field public final JX:Lg12/b;

.field public final JZ:Lg12/j;

.field public K0:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroidx/work/WorkerParameters;Lf24/l;Lg53/m;Lc68/b1;Lg12/b;Lg12/j;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Landroidx/work/CoroutineWorker;-><init>(Landroid/content/Context;Landroidx/work/WorkerParameters;)V

    iput-object p3, p0, Lcom/anthropic/claude/code/remote/notification/CCRPermissionActionWorker;->CM:Lf24/l;

    iput-object p4, p0, Lcom/anthropic/claude/code/remote/notification/CCRPermissionActionWorker;->CN:Lg53/m;

    iput-object p5, p0, Lcom/anthropic/claude/code/remote/notification/CCRPermissionActionWorker;->CP:Lc68/b1;

    iput-object p6, p0, Lcom/anthropic/claude/code/remote/notification/CCRPermissionActionWorker;->JX:Lg12/b;

    iput-object p7, p0, Lcom/anthropic/claude/code/remote/notification/CCRPermissionActionWorker;->JZ:Lg12/j;

    return-void
.end method


# virtual methods
.method public final H(Lp58/f;)Ljava/lang/Object;
    .locals 2

    new-instance v0, Lf16/p2;

    check-cast p1, Lb70/j;

    const/4 v1, 0x6

    invoke-direct {v0, p0, p1, v1}, Lf16/p2;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {p0, v0}, Lcom/anthropic/claude/code/remote/notification/CCRPermissionActionWorker;->L(Lf16/p2;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final L(Lf16/p2;)Ljava/lang/Object;
    .locals 10

    iget-object v3, p1, Lf16/p2;->CG:Ljava/lang/Object;

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-byte v0, p1, Lf16/p2;->CH:B

    sget-object v8, Lp59/b;->CF:Lp59/b;

    const/4 v1, 0x1

    const/4 v9, 0x0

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

    if-eq v0, v8, :cond_2

    :cond_1
    new-instance v0, Ll88/cr;

    new-instance v4, Lf24/j;

    invoke-direct {v4, p0}, Lf24/j;-><init>(Lcom/anthropic/claude/code/remote/notification/CCRPermissionActionWorker;)V

    new-instance v5, Lf24/h;

    invoke-direct {v5, p0}, Lf24/h;-><init>(Lcom/anthropic/claude/code/remote/notification/CCRPermissionActionWorker;)V

    new-instance v6, Lf24/f;

    invoke-direct {v6, p0, v9}, Lf24/f;-><init>(Lcom/anthropic/claude/code/remote/notification/CCRPermissionActionWorker;B)V

    iget-object v1, p0, Lcom/anthropic/claude/code/remote/notification/CCRPermissionActionWorker;->CM:Lf24/l;

    iget-object v2, p0, Lcom/anthropic/claude/code/remote/notification/CCRPermissionActionWorker;->CN:Lg53/m;

    iget-object v3, p0, Lcom/anthropic/claude/code/remote/notification/CCRPermissionActionWorker;->CP:Lc68/b1;

    const/16 v7, 0xa

    invoke-direct/range {v0 .. v7}, Ll88/cr;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    const/4 v1, 0x2

    iput-byte v1, p1, Lf16/p2;->CH:B

    new-instance v1, Ld70/v;

    const/16 v2, 0x13

    invoke-direct {v1, v0, p1, v2}, Ld70/v;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {v0, v1}, Ll88/cr;->D7(Ld70/v;)Ljava/lang/Enum;

    move-result-object v3

    if-ne v3, v8, :cond_3

    :cond_2
    return-object v8

    :cond_3
    :goto_0
    check-cast v3, Lf24/m;

    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    iget-object v1, p0, Lcom/anthropic/claude/code/remote/notification/CCRPermissionActionWorker;->CM:Lf24/l;

    if-eqz v0, :cond_5

    new-instance v3, Lc08/v;

    invoke-direct {v3}, Lc08/v;-><init>()V

    iget-object v0, v1, Lf24/l;->P:Ljava/lang/Integer;

    if-eqz v0, :cond_4

    iget-boolean v0, p0, Lcom/anthropic/claude/code/remote/notification/CCRPermissionActionWorker;->K0:Z

    if-nez v0, :cond_4

    invoke-virtual {p0, v9}, Lcom/anthropic/claude/code/remote/notification/CCRPermissionActionWorker;->M(Z)V

    :cond_4
    return-object v3

    :cond_5
    invoke-static {}, Lc08/z;->C()Lc08/x;

    move-result-object v3

    iget-boolean v0, v1, Lf24/l;->H:Z

    if-nez v0, :cond_6

    new-instance v0, Ld37/j7;

    const/16 v1, 0x1b

    invoke-direct {v0, p0, v1}, Ld37/j7;-><init>(Ljava/lang/Object;B)V

    iget-object p0, p0, Lcom/anthropic/claude/code/remote/notification/CCRPermissionActionWorker;->JX:Lg12/b;

    const/4 v1, 0x3

    invoke-static {p0, v9, v9, v0, v1}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    :cond_6
    return-object v3
.end method

.method public final M(Z)V
    .locals 12

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/notification/CCRPermissionActionWorker;->CM:Lf24/l;

    iget-object v1, v0, Lf24/l;->F:Ljava/lang/String;

    iget-object v2, v0, Lf24/l;->G:Ljava/lang/String;

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/notification/CCRPermissionActionWorker;->CP:Lc68/b1;

    invoke-interface {v0, v2}, Lc68/b1;->F(Ljava/lang/String;)Z

    move-result v0

    xor-int/lit8 v5, v0, 0x1

    new-instance v10, Lf24/f;

    const/4 v0, 0x1

    invoke-direct {v10, p0, v0}, Lf24/f;-><init>(Lcom/anthropic/claude/code/remote/notification/CCRPermissionActionWorker;B)V

    iget-object v0, p0, Lc08/b0;->CF:Landroid/content/Context;

    sget-object v3, Lg39/s;->CK:Lg39/s;

    move v4, p1

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/16 v11, 0x3c0

    invoke-static/range {v0 .. v11}, Lg39/d;->D(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lg39/s;ZZLjava/lang/String;ZZZLp69/b;I)V

    return-void
.end method
