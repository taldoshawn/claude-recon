.class public final Lcom/anthropic/claude/uploadqueue/UploadQueueWorker;
.super Landroidx/work/CoroutineWorker;
.source "SourceFile"


# instance fields
.field public final CM:Lk70/g;

.field public final CN:Lg12/j;

.field public final CP:Lg62/c;

.field public final JX:Lc72/f;

.field public final JZ:Lc68/b1;

.field public final K0:J


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroidx/work/WorkerParameters;Lk70/g;Lg12/j;Lg62/c;Lc72/f;Lc68/b1;)V
    .locals 2

    invoke-direct {p0, p1, p2}, Landroidx/work/CoroutineWorker;-><init>(Landroid/content/Context;Landroidx/work/WorkerParameters;)V

    iput-object p3, p0, Lcom/anthropic/claude/uploadqueue/UploadQueueWorker;->CM:Lk70/g;

    iput-object p4, p0, Lcom/anthropic/claude/uploadqueue/UploadQueueWorker;->CN:Lg12/j;

    iput-object p5, p0, Lcom/anthropic/claude/uploadqueue/UploadQueueWorker;->CP:Lg62/c;

    iput-object p6, p0, Lcom/anthropic/claude/uploadqueue/UploadQueueWorker;->JX:Lc72/f;

    iput-object p7, p0, Lcom/anthropic/claude/uploadqueue/UploadQueueWorker;->JZ:Lc68/b1;

    invoke-interface {p5}, Lg62/c;->B()J

    move-result-wide v0

    iput-wide v0, p0, Lcom/anthropic/claude/uploadqueue/UploadQueueWorker;->K0:J

    return-void
.end method


# virtual methods
.method public final H(Lp58/f;)Ljava/lang/Object;
    .locals 2

    new-instance v0, Lj97/bd;

    check-cast p1, Lb70/j;

    const/4 v1, 0x3

    invoke-direct {v0, p0, p1, v1}, Lj97/bd;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {p0, v0}, Lcom/anthropic/claude/uploadqueue/UploadQueueWorker;->L(Lj97/bd;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final L(Lj97/bd;)Ljava/lang/Object;
    .locals 9

    iget-object v0, p0, Lc08/b0;->CG:Landroidx/work/WorkerParameters;

    iget-object v3, v0, Landroidx/work/WorkerParameters;->C:Lc08/h;

    iget-object v5, p1, Lj97/bd;->CG:Ljava/lang/Object;

    iget-byte v0, p1, Lj97/bd;->CH:B

    iget-object v7, p0, Lcom/anthropic/claude/uploadqueue/UploadQueueWorker;->CM:Lk70/g;

    sget-object v6, Lp59/b;->CF:Lp59/b;

    const/4 v2, 0x1

    if-eqz v0, :cond_1

    if-eq v0, v2, :cond_0

    iget-object v4, p1, Lj97/bd;->CK:Ljava/lang/Object;

    check-cast v4, Lp70/b7;

    iget-object v3, p1, Lj97/bd;->CJ:Ljava/lang/Object;

    check-cast v3, Lg53/q;

    :try_start_0
    invoke-static {v5}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception v5

    goto/16 :goto_3

    :cond_0
    iget-object v3, p1, Lj97/bd;->CJ:Ljava/lang/Object;

    check-cast v3, Lg53/q;

    invoke-static {v5}, Lp51/j;->F(Ljava/lang/Object;)V

    goto :goto_0

    :cond_1
    invoke-static {v5}, Lp51/j;->F(Ljava/lang/Object;)V

    const-string v0, "com.anthropic.claude.intent.extra.ACCOUNT_ID"

    invoke-virtual {v3, v0}, Lc08/h;->G(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_2

    new-instance v0, Lc08/v;

    invoke-direct {v0}, Lc08/v;-><init>()V

    return-object v0

    :cond_2
    const-string v1, "com.anthropic.claude.intent.extra.ORGANIZATION_ID"

    invoke-virtual {v3, v1}, Lc08/h;->G(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    if-nez v1, :cond_3

    new-instance v0, Lc08/v;

    invoke-direct {v0}, Lc08/v;-><init>()V

    return-object v0

    :cond_3
    new-instance v3, Lg53/q;

    invoke-direct {v3, v0, v1}, Lg53/q;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    iput-object v3, p1, Lj97/bd;->CJ:Ljava/lang/Object;

    iput-byte v2, p1, Lj97/bd;->CH:B

    new-instance v0, Lk58/bf;

    const/16 v1, 0x14

    invoke-direct {v0, p0, p1, v1}, Lk58/bf;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {p0, v3, v0}, Lcom/anthropic/claude/uploadqueue/UploadQueueWorker;->N(Lg53/q;Lk58/bf;)Ljava/lang/Object;

    move-result-object v5

    if-eq v5, v6, :cond_5

    :goto_0
    check-cast v5, Ljava/lang/Boolean;

    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-static {}, Lc08/z;->C()Lc08/x;

    move-result-object v0

    return-object v0

    :cond_4
    new-instance v4, Lp70/b7;

    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    :try_start_1
    iget-object v0, p0, Lcom/anthropic/claude/uploadqueue/UploadQueueWorker;->CN:Lg12/j;

    invoke-interface {v0}, Lg12/j;->C()Lp90/b4;

    move-result-object v8

    new-instance v5, Lk51/b;

    const/16 v0, 0x15

    invoke-direct {v5, p0, v3, v0}, Lk51/b;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    iput-object v3, p1, Lj97/bd;->CJ:Ljava/lang/Object;

    iput-object v4, p1, Lj97/bd;->CK:Ljava/lang/Object;

    const/4 v0, 0x2

    iput-byte v0, p1, Lj97/bd;->CH:B

    invoke-static {v8, v5, p1}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v5
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-ne v5, v6, :cond_6

    :cond_5
    return-object v6

    :cond_6
    :goto_1
    :try_start_2
    check-cast v5, Ljava/lang/Boolean;

    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_7

    new-instance v5, Lc08/w;

    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    goto :goto_2

    :cond_7
    invoke-static {}, Lc08/z;->C()Lc08/x;

    move-result-object v5

    :goto_2
    iput-object v5, v4, Lp70/b7;->CF:Ljava/lang/Object;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    invoke-virtual {p0}, Lc08/b0;->F()Z

    move-result v0

    if-eqz v0, :cond_8

    invoke-virtual {v7, v3}, Lk70/g;->F(Lg53/q;)V

    :cond_8
    iget-object v0, v4, Lp70/b7;->CF:Ljava/lang/Object;

    check-cast v0, Lc08/z;

    invoke-virtual {p0, v3, v0}, Lcom/anthropic/claude/uploadqueue/UploadQueueWorker;->M(Lg53/q;Lc08/z;)V

    iget-object v0, v4, Lp70/b7;->CF:Ljava/lang/Object;

    check-cast v0, Lc08/z;

    invoke-virtual {p0, v3, v0}, Lcom/anthropic/claude/uploadqueue/UploadQueueWorker;->P(Lg53/q;Lc08/z;)V

    return-object v5

    :catchall_1
    move-exception v5

    :goto_3
    invoke-virtual {p0}, Lc08/b0;->F()Z

    move-result v0

    if-eqz v0, :cond_9

    invoke-virtual {v7, v3}, Lk70/g;->F(Lg53/q;)V

    :cond_9
    iget-object v0, v4, Lp70/b7;->CF:Ljava/lang/Object;

    check-cast v0, Lc08/z;

    invoke-virtual {p0, v3, v0}, Lcom/anthropic/claude/uploadqueue/UploadQueueWorker;->M(Lg53/q;Lc08/z;)V

    iget-object v0, v4, Lp70/b7;->CF:Ljava/lang/Object;

    check-cast v0, Lc08/z;

    invoke-virtual {p0, v3, v0}, Lcom/anthropic/claude/uploadqueue/UploadQueueWorker;->P(Lg53/q;Lc08/z;)V

    throw v5
.end method

.method public final M(Lg53/q;Lc08/z;)V
    .locals 8

    iget-object v4, p0, Lc08/b0;->CG:Landroidx/work/WorkerParameters;

    iget-object v5, v4, Landroidx/work/WorkerParameters;->C:Lc08/h;

    iget-object v0, p1, Lg53/q;->CF:Ljava/lang/String;

    iget-object v1, p1, Lg53/q;->CG:Ljava/lang/String;

    iget-object v2, p0, Lcom/anthropic/claude/uploadqueue/UploadQueueWorker;->JZ:Lc68/b1;

    invoke-static {v2, v0, v1}, Lc68/m;->B(Lc68/b1;Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Lcom/anthropic/claude/uploadqueue/UploadQueueWorker;->CM:Lk70/g;

    invoke-virtual {v0, p1}, Lk70/g;->D(Lg53/q;)Z

    move-result p1

    if-nez p1, :cond_1

    const-string v0, "finished"

    goto :goto_0

    :cond_1
    invoke-virtual {p0}, Lc08/b0;->F()Z

    move-result v0

    if-eqz v0, :cond_2

    const-string v0, "stopped"

    goto :goto_0

    :cond_2
    new-instance v0, Lc08/w;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    invoke-static {p2, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_3

    const-string v0, "retry"

    goto :goto_0

    :cond_3
    const-string v0, "gave_up"

    :goto_0
    new-instance v3, Ljava/util/LinkedHashMap;

    invoke-direct {v3}, Ljava/util/LinkedHashMap;-><init>()V

    const-string v1, "reason"

    invoke-interface {v3, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {p0}, Lc08/b0;->F()Z

    move-result v0

    if-eqz v0, :cond_4

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1f

    if-lt v0, v1, :cond_4

    iget-object v0, p0, Lc08/b0;->CH:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    const-string v1, "stop_reason"

    invoke-interface {v3, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_4
    iget-object v0, p0, Lcom/anthropic/claude/uploadqueue/UploadQueueWorker;->CP:Lg62/c;

    invoke-interface {v0}, Lg62/c;->B()J

    move-result-wide v0

    iget-wide v6, p0, Lcom/anthropic/claude/uploadqueue/UploadQueueWorker;->K0:J

    sub-long/2addr v0, v6

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    const-string v1, "run_ms"

    invoke-interface {v3, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget v0, v4, Landroidx/work/WorkerParameters;->F:I

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    const-string v1, "attempt"

    invoke-interface {v3, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v0, "fresh_starts"

    const/4 v2, 0x0

    invoke-virtual {v5, v0, v2}, Lc08/h;->D(Ljava/lang/String;I)I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-interface {v3, v0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v0, "network_losses"

    invoke-virtual {v5, v0, v2}, Lc08/h;->D(Ljava/lang/String;I)I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-interface {v3, v0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {v3}, Lp52/bl;->B5(Ljava/util/Map;)Ljava/util/Map;

    move-result-object v0

    iget-object p0, p0, Lcom/anthropic/claude/uploadqueue/UploadQueueWorker;->JX:Lc72/f;

    const-string v1, "upload_queue_worker.run_ended"

    invoke-interface {p0, v1, v0}, Lc72/f;->B(Ljava/lang/String;Ljava/util/Map;)V

    return-void
.end method

.method public final N(Lg53/q;Lk58/bf;)Ljava/lang/Object;
    .locals 9

    iget-object v0, p0, Lc08/b0;->CG:Landroidx/work/WorkerParameters;

    iget-object v0, v0, Landroidx/work/WorkerParameters;->C:Lc08/h;

    iget-object v1, p2, Lk58/bf;->CG:Ljava/lang/Object;

    iget-boolean v2, p2, Lk58/bf;->CH:Z

    const/4 v3, 0x1

    const/4 v4, 0x0

    if-eqz v2, :cond_0

    :try_start_0
    invoke-static {v1}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p0

    goto :goto_1

    :cond_0
    invoke-static {v1}, Lp51/j;->F(Ljava/lang/Object;)V

    const-string v1, "fresh_starts"

    invoke-virtual {v0, v1, v4}, Lc08/h;->D(Ljava/lang/String;I)I

    move-result v1

    const-string v2, "enqueuing_process_start"

    const-wide/16 v5, -0x1

    invoke-virtual {v0, v2, v5, v6}, Lc08/h;->F(Ljava/lang/String;J)J

    move-result-wide v5

    invoke-static {}, Landroid/os/Process;->getStartElapsedRealtime()J

    move-result-wide v7

    cmp-long v2, v5, v7

    if-eqz v2, :cond_3

    const/4 v2, 0x3

    if-lt v1, v2, :cond_1

    goto :goto_3

    :cond_1
    :try_start_1
    iget-object p0, p0, Lc08/b0;->CF:Landroid/content/Context;

    invoke-static {p0}, Lc09/b0;->J(Landroid/content/Context;)Lc09/b0;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1}, Lg65/f;->BC(Lg53/q;)Ljava/lang/String;

    move-result-object v2

    add-int/2addr v1, v3

    const-string v5, "network_losses"

    invoke-virtual {v0, v5, v4}, Lc08/h;->D(Ljava/lang/String;I)I

    move-result v0

    invoke-static {p1, v1, v0}, Lg65/f;->B7(Lg53/q;II)Lc08/b3;

    move-result-object p1

    invoke-virtual {p0, v2, v3, p1}, Lc09/b0;->H(Ljava/lang/String;ILc08/b3;)Lc08/b6;

    move-result-object p0

    iget-object p0, p0, Lc08/b6;->B:Lp1/m;

    iput-boolean v3, p2, Lk58/bf;->CH:Z

    invoke-static {p0, p2}, Ll46/f;->J(Lo56/bd;Lp58/f;)Ljava/lang/Object;

    move-result-object v1
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    sget-object p0, Lp59/b;->CF:Lp59/b;

    if-ne v1, p0, :cond_2

    return-object p0

    :cond_2
    :goto_0
    :try_start_2
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    goto :goto_2

    :goto_1
    invoke-interface {p2}, Lp58/f;->getContext()Lp58/k;

    move-result-object p1

    invoke-static {p1}, Lp90/b9;->X(Lp58/k;)V

    invoke-static {p0}, Li3/b;->B4(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p0

    new-instance p1, Ljava/lang/StringBuilder;

    const-string p2, "could not start over as fresh work, so this worker uploads the files and may stall ("

    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p0, ")"

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lj78/bj;->CF(Ljava/lang/String;)V

    move v3, v4

    :goto_2
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p0

    return-object p0

    :cond_3
    :goto_3
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object p0
.end method

.method public final P(Lg53/q;Lc08/z;)V
    .locals 6

    iget-object v0, p0, Lc08/b0;->CG:Landroidx/work/WorkerParameters;

    iget-object v4, v0, Landroidx/work/WorkerParameters;->C:Lc08/h;

    invoke-virtual {p0}, Lc08/b0;->F()Z

    move-result v0

    iget-object v3, p0, Lcom/anthropic/claude/uploadqueue/UploadQueueWorker;->CM:Lk70/g;

    const/4 v1, 0x0

    if-nez v0, :cond_1

    new-instance v0, Lc08/w;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    invoke-static {p2, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_2

    iget-object v0, v3, Lk70/g;->F:Lg36/r;

    invoke-static {v0}, Lg36/s;->C(Lg36/r;)Z

    move-result v0

    if-eqz v0, :cond_2

    :cond_0
    const/4 v1, 0x1

    goto :goto_0

    :cond_1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x1f

    if-lt v0, v2, :cond_2

    iget-object v0, p0, Lc08/b0;->CH:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    move-result v0

    const/4 v2, 0x7

    if-ne v0, v2, :cond_2

    iget-object v0, v3, Lk70/g;->B:Lg53/m;

    invoke-virtual {v0, p1}, Lg53/m;->B1(Lg53/r;)Lg16/b2;

    move-result-object v0

    if-eqz v0, :cond_2

    invoke-virtual {v3, p1}, Lk70/g;->D(Lg53/q;)Z

    move-result v0

    if-nez v0, :cond_0

    :cond_2
    :goto_0
    const-string v0, "network_losses"

    const/4 v2, 0x0

    invoke-virtual {v4, v0, v2}, Lc08/h;->D(Ljava/lang/String;I)I

    move-result v3

    if-eqz v1, :cond_3

    const/16 v0, 0xa

    if-ge v3, v0, :cond_3

    iget-object p0, p0, Lc08/b0;->CF:Landroid/content/Context;

    invoke-static {p0}, Lc09/b0;->J(Landroid/content/Context;)Lc09/b0;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1}, Lg65/f;->BC(Lg53/q;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "fresh_starts"

    invoke-virtual {v4, v1, v2}, Lc08/h;->D(Ljava/lang/String;I)I

    move-result v1

    add-int/lit8 v2, v3, 0x1

    invoke-static {p1, v1, v2}, Lg65/f;->B7(Lg53/q;II)Lc08/b3;

    move-result-object p1

    const/4 v1, 0x1

    invoke-virtual {v5, v0, v1, p1}, Lc09/b0;->H(Ljava/lang/String;ILc08/b3;)Lc08/b6;

    :cond_3
    return-void
.end method
