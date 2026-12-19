.class public final Lcom/anthropic/voice/internal/dictation/offline/b;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final B:Ll21/bk;

.field public B0:J

.field public B1:I

.field public volatile B2:Ll23/j;

.field public B3:Ll23/g;

.field public B4:Ljava/lang/String;

.field public B5:Ljava/lang/String;

.field public B6:Ll23/b6;

.field public B7:Ljava/lang/Integer;

.field public B8:Lb16/p;

.field public B9:J

.field public volatile BB:Ll23/h;

.field public BC:Ljava/lang/Long;

.field public BD:Z

.field public BF:J

.field public BG:Z

.field public volatile BH:Z

.field public volatile BJ:Z

.field public volatile BK:Z

.field public BL:I

.field public BM:Z

.field public final synthetic BN:Ll23/r;

.field public final C:Ll23/h;

.field public final D:I

.field public final F:Ll28/m;

.field public volatile G:Ll23/q;

.field public final H:Lp52/s;

.field public J:I

.field public volatile K:I

.field public L:Z

.field public M:J

.field public volatile N:I

.field public P:I

.field public Q:J

.field public R:I

.field public S:I

.field public T:Ljava/lang/Long;

.field public V:I

.field public W:Ljava/lang/Long;

.field public X:Lp90/cx;

.field public volatile Z:Lp90/b8;


# direct methods
.method public constructor <init>(Ll23/r;Ll21/bk;Ll23/h;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->BN:Ll23/r;

    iput-object p2, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B:Ll21/bk;

    iput-object p3, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->C:Ll23/h;

    sget-object v0, Ll23/r;->BP:Ljava/util/concurrent/atomic/AtomicInteger;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    move-result v0

    iput v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->D:I

    new-instance v0, Ll28/m;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->F:Ll28/m;

    sget-object v0, Ll23/q;->CF:Ll23/q;

    iput-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->G:Ll23/q;

    new-instance v0, Lp52/s;

    invoke-direct {v0}, Lp52/s;-><init>()V

    iput-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->H:Lp52/s;

    iput-boolean v1, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->L:Z

    const-string v0, ""

    iput-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B4:Ljava/lang/String;

    iput-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B5:Ljava/lang/String;

    const-wide/16 v0, 0x14

    iput-wide v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B9:J

    iput-object p3, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->BB:Ll23/h;

    return-void
.end method

.method public static H(Ljava/lang/Throwable;Z)Z
    .locals 1

    invoke-static {p0}, Lj77/f6;->C2(Ljava/lang/Throwable;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-static {p0}, Lj77/f6;->BZ(Ljava/lang/Throwable;)Z

    move-result v0

    if-nez v0, :cond_1

    invoke-static {p0}, Lj77/f6;->C1(Ljava/lang/Throwable;)Z

    move-result v0

    if-nez v0, :cond_0

    if-eqz p1, :cond_0

    instance-of v0, p0, Lcom/anthropic/voice/internal/dictation/offline/OfflineDictationRepository$ServerFailed;

    if-nez v0, :cond_1

    instance-of v0, p0, Lcom/anthropic/voice/internal/dictation/offline/OfflineDictationRepository$ClosedBeforeCloseStream;

    if-nez v0, :cond_1

    instance-of v0, p0, Lcom/anthropic/voice/internal/dictation/SpeechToTextServerClosedException;

    if-nez v0, :cond_1

    instance-of v0, p0, Lcom/anthropic/voice/internal/dictation/SpeechToTextMalformedMessageException;

    if-nez v0, :cond_1

    :cond_0
    const/4 v0, 0x0

    return v0

    :cond_1
    const/4 v0, 0x1

    return v0
.end method


# virtual methods
.method public final B(Ll23/j;IJLl23/k;)Ljava/lang/Object;
    .locals 19

    move-object/from16 v1, p1

    move-object/from16 v10, p5

    iget-object v0, v10, Ll23/k;->CM:Ljava/lang/Object;

    sget-object v16, Lp59/b;->CF:Lp59/b;

    invoke-static {v0}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-byte v2, v10, Ll23/k;->CP:B

    move-object/from16 v4, p0

    const/4 v5, 0x1

    if-eqz v2, :cond_1

    if-eq v2, v5, :cond_0

    return-object v0

    :cond_0
    iget-wide v8, v10, Ll23/k;->CL:J

    iget-wide v6, v10, Ll23/k;->CK:J

    iget-wide v0, v10, Ll23/k;->CJ:J

    move-wide/from16 v17, v0

    iget-wide v0, v10, Ll23/k;->CH:J

    move-wide/from16 p3, v0

    iget v0, v10, Ll23/k;->CG:I

    move/from16 p2, v0

    iget-object v1, v10, Ll23/k;->CF:Ll23/j;

    goto/16 :goto_3

    :cond_1
    if-nez p1, :cond_2

    sget-object v0, Ll21/bw;->CH:Ll21/bw;

    return-object v0

    :cond_2
    iget-object v0, v4, Lcom/anthropic/voice/internal/dictation/offline/b;->BN:Ll23/r;

    iget-object v0, v0, Ll21/bm;->G:Ll28/n;

    invoke-interface {v0}, Ll28/n;->B()J

    move-result-wide v17

    move-wide/from16 v11, v17

    const-wide/16 v8, 0x0

    :goto_0
    iget-object v3, v4, Lcom/anthropic/voice/internal/dictation/offline/b;->F:Ll28/m;

    monitor-enter v3

    :try_start_0
    iget-object v0, v1, Ll23/j;->T:Ljava/lang/Long;

    const/4 v6, 0x0

    if-nez v0, :cond_3

    iget-object v0, v4, Lcom/anthropic/voice/internal/dictation/offline/b;->G:Ll23/q;

    sget-object v2, Ll23/q;->CL:Ll23/q;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eq v0, v2, :cond_3

    const/4 v6, 0x1

    goto :goto_1

    :catchall_0
    move-exception v0

    goto/16 :goto_4

    :cond_3
    :goto_1
    monitor-exit v3

    if-eqz v6, :cond_b

    iget-object v0, v1, Ll23/j;->B1:Lp90/b0;

    invoke-virtual {v0}, Lp90/cm;->S()Z

    move-result v0

    if-nez v0, :cond_b

    iget-object v0, v4, Lcom/anthropic/voice/internal/dictation/offline/b;->BN:Ll23/r;

    iget-object v0, v0, Ll21/bm;->G:Ll28/n;

    invoke-interface {v0}, Ll28/n;->B()J

    move-result-wide v6

    iget-boolean v0, v1, Ll23/j;->R:Z

    const/4 v3, 0x0

    if-eqz v0, :cond_4

    const-wide/16 v13, 0x7530

    cmp-long v0, v8, v13

    if-gez v0, :cond_4

    const/4 v3, 0x1

    :cond_4
    if-eqz v3, :cond_5

    sub-long v13, v6, v11

    add-long/2addr v8, v13

    :cond_5
    sub-long v11, v6, v11

    const-wide/16 v13, 0x44c

    cmp-long v0, v11, v13

    if-gtz v0, :cond_6

    const/4 v13, 0x0

    if-eqz v3, :cond_7

    :cond_6
    const/4 v13, 0x1

    :cond_7
    iget v0, v1, Ll23/j;->B:I

    if-ne v0, v5, :cond_8

    add-int/lit8 v3, p2, -0x1

    goto :goto_2

    :cond_8
    iget-object v11, v4, Lcom/anthropic/voice/internal/dictation/offline/b;->F:Ll28/m;

    monitor-enter v11

    :try_start_1
    iget v3, v1, Ll23/j;->D:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    monitor-exit v11

    :goto_2
    iget-wide v11, v1, Ll23/j;->L:J

    iget v0, v1, Ll23/j;->P:I

    sub-int v0, v3, v0

    invoke-virtual {v1, v0}, Ll23/j;->C(I)J

    move-result-wide v14

    add-long/2addr v11, v14

    add-int/lit8 v0, p2, -0x1

    sub-int/2addr v0, v3

    int-to-long v2, v0

    iget-wide v14, v4, Lcom/anthropic/voice/internal/dictation/offline/b;->B9:J

    mul-long/2addr v2, v14

    add-long/2addr v2, v11

    const-wide/16 v14, 0x7d0

    if-nez v13, :cond_9

    add-long v11, v2, v14

    cmp-long v0, v6, v11

    if-lez v0, :cond_9

    new-instance v0, Ll21/bt;

    sub-long v6, v6, v17

    invoke-direct {v0, v6, v7}, Ll21/bt;-><init>(J)V

    invoke-virtual {v4, v1, v0}, Lcom/anthropic/voice/internal/dictation/offline/b;->BC(Ll23/j;Ll21/c1;)Ll21/c1;

    move-result-object v0

    return-object v0

    :cond_9
    const-wide/16 v11, 0x64

    if-nez v13, :cond_a

    add-long/2addr v2, v14

    sub-long/2addr v2, v6

    const-wide/16 v13, 0x1

    add-long/2addr v2, v13

    invoke-static {v11, v12, v2, v3}, Ljava/lang/Math;->min(JJ)J

    move-result-wide v11

    cmp-long v0, v11, v13

    if-gez v0, :cond_a

    move-wide v11, v13

    :cond_a
    iput-object v1, v10, Ll23/k;->CF:Ll23/j;

    move/from16 v0, p2

    iput v0, v10, Ll23/k;->CG:I

    move-wide/from16 v2, p3

    iput-wide v2, v10, Ll23/k;->CH:J

    move-wide/from16 v2, v17

    iput-wide v2, v10, Ll23/k;->CJ:J

    iput-wide v6, v10, Ll23/k;->CK:J

    iput-wide v8, v10, Ll23/k;->CL:J

    iput-byte v5, v10, Ll23/k;->CP:B

    invoke-static {v11, v12, v10}, Lp90/b9;->V(JLp58/f;)Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v2, v16

    if-eq v0, v2, :cond_d

    :goto_3
    move-wide v11, v6

    goto/16 :goto_0

    :catchall_1
    move-exception v0

    monitor-exit v11

    throw v0

    :cond_b
    iget-wide v2, v1, Ll23/j;->M:J

    iget-object v0, v1, Ll23/j;->BB:Lcom/anthropic/voice/internal/dictation/offline/b;

    iget-object v0, v0, Lcom/anthropic/voice/internal/dictation/offline/b;->BN:Ll23/r;

    sget-object v6, Ll23/r;->BP:Ljava/util/concurrent/atomic/AtomicInteger;

    iget-object v0, v0, Ll21/bm;->G:Ll28/n;

    invoke-interface {v0}, Ll28/n;->B()J

    move-result-wide v6

    sub-long/2addr v2, v6

    const-wide/16 v5, 0x0

    cmp-long v0, v2, v5

    if-gez v0, :cond_c

    move-wide v2, v5

    :cond_c
    add-long v2, v2, p3

    const/4 v0, 0x0

    iput-object v0, v10, Ll23/k;->CF:Ll23/j;

    move/from16 v0, p2

    iput v0, v10, Ll23/k;->CG:I

    move-wide/from16 v5, p3

    iput-wide v5, v10, Ll23/k;->CH:J

    move-wide/from16 v5, v17

    iput-wide v5, v10, Ll23/k;->CJ:J

    iput-wide v11, v10, Ll23/k;->CK:J

    iput-wide v8, v10, Ll23/k;->CL:J

    const/4 v0, 0x2

    iput-byte v0, v10, Ll23/k;->CP:B

    new-instance v6, Lf81/bw;

    const/4 v0, 0x5

    invoke-direct {v6, v4, v10, v0}, Lf81/bw;-><init>(Ljava/lang/Object;Lp58/f;B)V

    move-object v0, v4

    move-wide/from16 v4, v17

    invoke-virtual/range {v0 .. v6}, Lcom/anthropic/voice/internal/dictation/offline/b;->C(Ll23/j;JJLf81/bw;)Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v1, v16

    if-ne v0, v1, :cond_e

    :cond_d
    return-object v16

    :cond_e
    return-object v0

    :goto_4
    monitor-exit v3

    throw v0
.end method

.method public final B0()I
    .locals 9

    iget-object v2, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->F:Ll28/m;

    iget-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->BN:Ll23/r;

    monitor-enter v2

    :try_start_0
    iget-object v1, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B7:Ljava/lang/Integer;

    if-eqz v1, :cond_0

    iget-wide v3, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->BF:J

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_0
    iget-object v0, v0, Ll21/bm;->G:Ll28/n;

    invoke-interface {v0}, Ll28/n;->B()J

    move-result-wide v3

    :goto_0
    iget-wide v5, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B0:J

    iget-object p0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->T:Ljava/lang/Long;

    const-wide/16 v7, 0x0

    if-eqz p0, :cond_1

    invoke-virtual {p0}, Ljava/lang/Number;->longValue()J

    move-result-wide v0

    sub-long/2addr v3, v0

    cmp-long v0, v3, v7

    if-ltz v0, :cond_1

    move-wide v7, v3

    :cond_1
    add-long/2addr v5, v7

    const-wide/16 v0, 0x3e7

    add-long/2addr v5, v0

    const-wide/16 v0, 0x3e8

    div-long/2addr v5, v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    long-to-int v0, v5

    monitor-exit v2

    return v0

    :goto_1
    monitor-exit v2

    throw v0
.end method

.method public final B1(Ll23/j;IZ)V
    .locals 6

    iget p2, p1, Ll23/j;->B:I

    const/4 v0, 0x1

    if-eq p2, v0, :cond_0

    if-eqz p3, :cond_2

    :cond_0
    iget-wide v1, p1, Ll23/j;->M:J

    iget-object p2, p1, Ll23/j;->BB:Lcom/anthropic/voice/internal/dictation/offline/b;

    iget-object p2, p2, Lcom/anthropic/voice/internal/dictation/offline/b;->BN:Ll23/r;

    sget-object v3, Ll23/r;->BP:Ljava/util/concurrent/atomic/AtomicInteger;

    iget-object p2, p2, Ll21/bm;->G:Ll28/n;

    invoke-interface {p2}, Ll28/n;->B()J

    move-result-wide v3

    sub-long/2addr v1, v3

    const-wide/16 v3, 0x0

    cmp-long p2, v1, v3

    if-gez p2, :cond_1

    move-wide v1, v3

    :cond_1
    iput-wide v1, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->Q:J

    iget p2, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->P:I

    iget v1, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->N:I

    iget-object v2, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->C:Ll23/h;

    iget-wide v2, v2, Ll23/h;->B:J

    iget-wide v4, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B9:J

    div-long/2addr v2, v4

    long-to-int v2, v2

    sub-int/2addr v1, v2

    iget-wide v2, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->Q:J

    div-long/2addr v2, v4

    long-to-int v2, v2

    sub-int/2addr v1, v2

    invoke-static {p2, v1}, Ljava/lang/Math;->max(II)I

    move-result p2

    iput p2, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->P:I

    :cond_2
    iget p2, p1, Ll23/j;->B:I

    if-le p2, v0, :cond_3

    if-eqz p3, :cond_3

    iput-boolean v0, p1, Ll23/j;->V:Z

    :cond_3
    iget-object p1, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->G:Ll23/q;

    sget-object p2, Ll23/q;->CF:Ll23/q;

    if-ne p1, p2, :cond_4

    iget p1, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->P:I

    invoke-virtual {p0, p1}, Lcom/anthropic/voice/internal/dictation/offline/b;->BH(I)V

    :cond_4
    return-void
.end method

.method public final B2(ILk63/cl;Ll23/v;)Ll23/j;
    .locals 15

    move/from16 v1, p1

    iget v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B1:I

    add-int/lit8 v2, v0, 0x1

    iput v2, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B1:I

    new-instance p1, Lp70/b7;

    invoke-direct/range {p1 .. p1}, Ljava/lang/Object;-><init>()V

    iget-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->BN:Ll23/r;

    iget-object v0, v0, Ll23/r;->BD:Lp51/p;

    invoke-virtual {v0}, Lp51/p;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ll22/z;

    iget-object v8, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B8:Lb16/p;

    const/4 v13, 0x0

    if-eqz v8, :cond_4

    iget v4, v8, Lb16/p;->G:I

    iget v5, v8, Lb16/p;->H:I

    iget-object v6, v8, Lb16/p;->B:Ljava/lang/Object;

    check-cast v6, Ll09/k5;

    iget-object v7, v8, Lb16/p;->C:Ljava/lang/Object;

    check-cast v7, Ljava/lang/String;

    iget-boolean v9, v8, Lb16/p;->F:Z

    iget-boolean v0, v8, Lb16/p;->J:Z

    const/4 v10, 0x0

    const/4 v12, 0x1

    if-eqz v0, :cond_0

    if-ne v2, v12, :cond_0

    const/4 v10, 0x1

    :cond_0
    iget-object v11, v8, Lb16/p;->D:Ljava/lang/Object;

    check-cast v11, Ll22/b;

    if-gt v2, v12, :cond_1

    const/4 v11, 0x0

    :cond_1
    new-instance v12, Ll07/c;

    move-object/from16 v8, p1

    const/16 v0, 0x19

    invoke-direct {v12, p0, v8, v0}, Ll07/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    const/4 v8, 0x1

    const/16 v14, 0x1000

    invoke-static/range {v3 .. v14}, Ll22/z;->B(Ll22/z;IILl09/k5;Ljava/lang/String;ZZZLl22/b;Lp69/g;ZI)Ll22/x;

    move-result-object v3

    new-instance v10, Ll23/j;

    iget-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->BN:Ll23/r;

    iget-object v0, v0, Ll21/bm;->G:Ll28/n;

    invoke-interface {v0}, Ll28/n;->B()J

    move-result-wide v5

    move-object v0, v10

    move v4, v1

    move-object v1, p0

    invoke-direct/range {v0 .. v6}, Ll23/j;-><init>(Lcom/anthropic/voice/internal/dictation/offline/b;ILl22/x;IJ)V

    move-object/from16 v2, p1

    iput-object v10, v2, Lp70/b7;->CF:Ljava/lang/Object;

    move-object/from16 v1, p2

    iget-object v0, v1, Lk63/cl;->CH:Ljava/lang/Object;

    check-cast v0, Ll23/bg;

    iput-object v0, v10, Ll23/j;->B4:Ll23/bg;

    iget-object v0, v1, Lk63/cl;->CG:Ljava/lang/Object;

    check-cast v0, Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v0, v10}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    iget-object p0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->BN:Ll23/r;

    iget-object v4, p0, Ll23/r;->BJ:Ll23/w;

    if-eqz p3, :cond_2

    iget-object v5, v4, Ll23/w;->C:Ll28/m;

    monitor-enter v5

    :try_start_0
    iget-object v0, v4, Ll23/w;->D:Ljava/util/HashSet;

    move-object/from16 v1, p3

    invoke-virtual {v0, v1}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z

    iget-object v0, v4, Ll23/w;->D:Ljava/util/HashSet;

    invoke-virtual {v0, v3}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v5

    goto :goto_0

    :catchall_0
    move-exception v0

    monitor-exit v5

    throw v0

    :cond_2
    iget-object v5, v4, Ll23/w;->C:Ll28/m;

    monitor-enter v5

    :try_start_1
    iget-object v0, v4, Ll23/w;->B:Ll28/n;

    invoke-interface {v0}, Ll28/n;->B()J

    move-result-wide v0

    invoke-virtual {v4, v0, v1}, Ll23/w;->C(J)V

    iget-object v0, v4, Ll23/w;->D:Ljava/util/HashSet;

    invoke-virtual {v0, v3}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    monitor-exit v5

    :goto_0
    iget-object v0, v2, Lp70/b7;->CF:Ljava/lang/Object;

    if-eqz v0, :cond_3

    check-cast v0, Ll23/j;

    return-object v0

    :cond_3
    const-string v0, "run"

    invoke-static {v0}, Lp70/q;->M(Ljava/lang/String;)V

    throw v13

    :catchall_1
    move-exception v0

    monitor-exit v5

    throw v0

    :cond_4
    const-string v0, "dial"

    invoke-static {v0}, Lp70/q;->M(Ljava/lang/String;)V

    throw v13
.end method

.method public final B3(Ll23/j;Z)V
    .locals 13

    iget-object v8, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->F:Ll28/m;

    iget-object v4, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->BN:Ll23/r;

    monitor-enter v8

    :try_start_0
    iget-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->G:Ll23/q;

    sget-object v1, Ll23/q;->CL:Ll23/q;

    if-eq v0, v1, :cond_8

    iget-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B2:Ll23/j;

    if-ne v0, p1, :cond_8

    iget-object v5, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B3:Ll23/g;

    if-eqz v5, :cond_8

    iget-object v0, p1, Ll23/j;->B8:Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    iget-object v6, p1, Ll23/j;->B9:Ljava/lang/String;

    invoke-virtual {v7, v6}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p0}, Lcom/anthropic/voice/internal/dictation/offline/b;->B4()Ljava/util/ArrayList;

    move-result-object v10

    iget-boolean v12, v5, Ll23/g;->M:Z

    if-eqz p2, :cond_1

    iget-boolean v0, p1, Ll23/j;->X:Z

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_0

    const/4 v1, 0x1

    goto :goto_0

    :catchall_0
    move-exception v0

    goto/16 :goto_5

    :cond_0
    :goto_0
    invoke-virtual {v5, v3, v1}, Ll23/g;->C(Ljava/lang/String;Z)Ll23/bc_;

    move-result-object v3

    goto :goto_1

    :cond_1
    invoke-virtual {v5, v3}, Ll23/g;->D(Ljava/lang/String;)Ll23/bc_;

    move-result-object v3

    :goto_1
    iget-object v0, v5, Ll23/g;->N:Ljava/lang/String;

    const/4 v2, 0x1

    if-eqz p2, :cond_2

    const-string v1, "short_final"

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    iput-boolean v2, p1, Ll23/j;->Z:Z

    :cond_2
    if-eqz p2, :cond_3

    iget-boolean v0, v5, Ll23/g;->L:Z

    if-eqz v0, :cond_3

    iput-boolean v2, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->BK:Z

    iput-boolean v2, p1, Ll23/j;->B0:Z

    :cond_3
    sget-object v11, Ll23/bb;->CH:Ll23/bb;

    invoke-virtual {v3, v11}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_8

    iget-object v9, v4, Ll21/bm;->L:Ll28/m;

    monitor-enter v9
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    iget-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B:Ll21/bk;

    iget-object v1, v4, Ll21/bm;->B5:Ll21/bk;

    if-ne v0, v1, :cond_7

    iget-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B:Ll21/bk;

    invoke-virtual {v0}, Ll21/bk;->H2()Lp90/c7;

    move-result-object v0

    check-cast v0, Lp90/b;

    invoke-virtual {v0}, Lp90/cm;->F()Z

    move-result v0

    if-eqz v0, :cond_7

    iget-object v0, v4, Ll21/bm;->M:Ljava/lang/StringBuilder;

    const/4 v2, 0x0

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->setLength(I)V

    sget-object v0, Ll23/b9;->CH:Ll23/b9;

    invoke-virtual {v3, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_6

    invoke-virtual {v3, v11}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_6

    instance-of v0, v3, Ll23/b8;

    if-eqz v0, :cond_5

    iget-object v0, v5, Ll23/g;->B:Ljava/lang/String;

    move-object v1, v3

    check-cast v1, Ll23/b8;

    iget v1, v1, Ll23/b8;->B:I

    invoke-virtual {v0, v2, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v11

    move-object v0, v3

    check-cast v0, Ll23/b8;

    iget-object p2, v0, Ll23/b8;->D:Ljava/lang/String;

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v5, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v11

    move-object v0, v3

    check-cast v0, Ll23/b8;

    iget v0, v0, Ll23/b8;->C:I

    invoke-virtual {v7}, Ljava/lang/String;->length()I

    move-result v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    iget-object v5, v4, Ll21/bm;->M:Ljava/lang/StringBuilder;

    if-gt v0, v1, :cond_4

    :try_start_2
    invoke-virtual {v5, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    check-cast v3, Ll23/b8;

    iget v0, v3, Ll23/b8;->C:I

    invoke-virtual {v7, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iput-object v6, v4, Ll21/bm;->N:Ljava/lang/String;

    goto :goto_2

    :catchall_1
    move-exception v0

    goto :goto_3

    :cond_4
    invoke-virtual {v5, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    check-cast v3, Ll23/b8;

    iget v0, v3, Ll23/b8;->C:I

    invoke-virtual {v7}, Ljava/lang/String;->length()I

    move-result v1

    sub-int/2addr v0, v1

    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v1

    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    move-result v0

    invoke-virtual {v6, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v0

    iput-object v0, v4, Ll21/bm;->N:Ljava/lang/String;

    goto :goto_2

    :cond_5
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    throw v0

    :cond_6
    iget-object v0, v4, Ll21/bm;->M:Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B4:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B5:Ljava/lang/String;

    iput-object v0, v4, Ll21/bm;->N:Ljava/lang/String;

    :goto_2
    iput-boolean v2, v4, Ll21/bm;->P:Z

    invoke-virtual {v4}, Ll21/bm;->B5()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    :cond_7
    :try_start_3
    monitor-exit v9

    invoke-virtual {p0}, Lcom/anthropic/voice/internal/dictation/offline/b;->B4()Ljava/util/ArrayList;

    move-result-object v0

    invoke-virtual {v0, v10}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_8

    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    move-result v0

    invoke-virtual {p0, p1, v0, v12}, Lcom/anthropic/voice/internal/dictation/offline/b;->B1(Ll23/j;IZ)V

    goto :goto_4

    :goto_3
    monitor-exit v9

    throw v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :cond_8
    :goto_4
    monitor-exit v8

    return-void

    :goto_5
    monitor-exit v8

    throw v0
.end method

.method public final B4()Ljava/util/ArrayList;
    .locals 6

    iget-object p0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->BN:Ll23/r;

    iget-object v2, p0, Ll21/bm;->L:Ll28/m;

    monitor-enter v2

    :try_start_0
    new-instance v3, Ll23/bk;

    iget-object v0, p0, Ll21/bm;->M:Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    iget-object v5, p0, Ll21/bm;->N:Ljava/lang/String;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v3, v0}, Ll23/bk;-><init>(Ljava/lang/String;)V

    iget-object v0, v3, Ll23/bk;->C:Lp53/d;

    invoke-virtual {v0}, Lp53/d;->B()I

    move-result v5

    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4, v5}, Ljava/util/ArrayList;-><init>(I)V

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v5, :cond_0

    invoke-virtual {v3, v1}, Ll23/bk;->B(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v4, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_0
    monitor-exit v2

    return-object v4

    :goto_1
    monitor-exit v2

    throw v0
.end method

.method public final B5()V
    .locals 8

    iget-object v5, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->F:Ll28/m;

    iget-object v6, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->BN:Ll23/r;

    monitor-enter v5

    :try_start_0
    iget v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->BL:I

    const/4 v3, 0x0

    if-lez v0, :cond_1

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->BM:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_0
    :goto_0
    monitor-exit v5

    goto :goto_1

    :catchall_0
    move-exception v0

    goto/16 :goto_3

    :cond_1
    :try_start_1
    iget-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->H:Lp52/s;

    invoke-virtual {v0}, Lp52/s;->clear()V

    iget v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->K:I

    iput v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->J:I

    const/4 v7, 0x0

    iput-boolean v3, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->L:Z

    iput-object v3, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B3:Ll23/g;

    const-string v0, ""

    iput-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B4:Ljava/lang/String;

    const-string v0, ""

    iput-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B5:Ljava/lang/String;

    iget-object v4, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B2:Ll23/j;

    if-eqz v4, :cond_4

    iget-object v0, v4, Ll23/j;->B2:Lp90/cx;

    if-eqz v0, :cond_2

    invoke-virtual {v0, v3}, Lp90/cm;->J(Ljava/util/concurrent/CancellationException;)V

    :cond_2
    iget-object v0, v4, Ll23/j;->B5:Lp90/cx;

    if-eqz v0, :cond_3

    invoke-virtual {v0, v3}, Lp90/cm;->J(Ljava/util/concurrent/CancellationException;)V

    :cond_3
    iget-object v3, v4, Ll23/j;->C:Ll22/x;

    new-instance v0, Lcom/anthropic/voice/internal/dictation/offline/SocketGivenUp;

    const-string v1, "recording ended"

    invoke-direct {v0, v1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v0}, Ll22/x;->G(Ljava/lang/Exception;)V

    iget-object v0, v6, Ll23/r;->BJ:Ll23/w;

    iget-object v1, v4, Ll23/j;->C:Ll22/x;

    iget-object v2, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->C:Ll23/h;

    invoke-virtual {v0, v1, v2, v7}, Ll23/w;->B(Ll22/x;Ll23/h;Z)V

    iget-object v3, v4, Ll23/j;->B4:Ll23/bg;

    :cond_4
    iput-object v7, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B2:Ll23/j;

    iget-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->G:Ll23/q;

    sget-object v1, Ll23/q;->CL:Ll23/q;

    if-eq v0, v1, :cond_5

    invoke-virtual {p0, v1}, Lcom/anthropic/voice/internal/dictation/offline/b;->L(Ll23/q;)V

    :cond_5
    if-nez v3, :cond_0

    sget-object v3, Ll23/bf;->CF:Ll23/bf;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    :goto_1
    if-eqz v3, :cond_9

    instance-of v0, v3, Ljava/lang/AutoCloseable;

    nop

    if-eqz v0, :cond_6

    invoke-interface {v3}, Ljava/lang/AutoCloseable;->close()V

    return-void

    :cond_6
    instance-of v0, v3, Ljava/util/concurrent/ExecutorService;

    nop

    if-eqz v0, :cond_a

    check-cast v3, Ljava/util/concurrent/ExecutorService;

    invoke-static {}, Ljava/util/concurrent/ForkJoinPool;->commonPool()Ljava/util/concurrent/ForkJoinPool;

    move-result-object v0

    if-eq v3, v0, :cond_9

    invoke-interface {v3}, Ljava/util/concurrent/ExecutorService;->isTerminated()Z

    move-result v4

    if-nez v4, :cond_9

    invoke-interface {v3}, Ljava/util/concurrent/ExecutorService;->shutdown()V

    const/4 v5, 0x0

    :cond_7
    :goto_2
    if-nez v4, :cond_8

    :try_start_2
    sget-object v0, Ljava/util/concurrent/TimeUnit;->DAYS:Ljava/util/concurrent/TimeUnit;

    const-wide/16 v1, 0x1

    invoke-interface {v3, v1, v2, v0}, Ljava/util/concurrent/ExecutorService;->awaitTermination(JLjava/util/concurrent/TimeUnit;)Z

    move-result v4
    :try_end_2
    .catch Ljava/lang/InterruptedException; {:try_start_2 .. :try_end_2} :catch_0

    goto :goto_2

    :catch_0
    if-nez v5, :cond_7

    invoke-interface {v3}, Ljava/util/concurrent/ExecutorService;->shutdownNow()Ljava/util/List;

    const/4 v5, 0x1

    goto :goto_2

    :cond_8
    if-eqz v5, :cond_9

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    :cond_9
    return-void

    :cond_a
    instance-of v0, v3, Landroid/content/res/TypedArray;

    nop

    if-eqz v0, :cond_b

    check-cast v3, Landroid/content/res/TypedArray;

    invoke-virtual {v3}, Landroid/content/res/TypedArray;->recycle()V

    return-void

    :cond_b
    instance-of v0, v3, Landroid/media/MediaMetadataRetriever;

    nop

    if-eqz v0, :cond_c

    check-cast v3, Landroid/media/MediaMetadataRetriever;

    invoke-virtual {v3}, Landroid/media/MediaMetadataRetriever;->release()V

    return-void

    :cond_c
    instance-of v0, v3, Landroid/media/MediaDrm;

    nop

    if-eqz v0, :cond_d

    check-cast v3, Landroid/media/MediaDrm;

    invoke-virtual {v3}, Landroid/media/MediaDrm;->release()V

    return-void

    :cond_d
    invoke-static {}, Lp99/d;->W()V

    return-void

    :goto_3
    monitor-exit v5

    throw v0
.end method

.method public final B6(Ljava/lang/Throwable;)V
    .locals 4

    :try_start_0
    throw p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    move-exception v3

    instance-of v0, v3, Ljava/util/concurrent/CancellationException;

    if-nez v0, :cond_3

    instance-of v0, v3, Lcom/anthropic/voice/internal/dictation/SpeakerHasLeft;

    if-nez v0, :cond_1

    instance-of v0, v3, Lcom/anthropic/voice/internal/dictation/SpeechToTextServerClosedException;

    if-nez v0, :cond_1

    instance-of v0, v3, Lcom/anthropic/voice/internal/dictation/SpeechToTextServerFailuresException;

    if-nez v0, :cond_1

    instance-of v0, v3, Lcom/anthropic/voice/internal/dictation/SpeechToTextConnectionStalledException;

    if-nez v0, :cond_1

    instance-of v0, v3, Lcom/anthropic/voice/VoiceError$MicrophoneBusy;

    if-nez v0, :cond_1

    instance-of v0, v3, Lcom/anthropic/voice/internal/audio/input/MicrophoneAudioException;

    const/4 v2, 0x3

    if-eqz v0, :cond_2

    move-object v0, v3

    check-cast v0, Lcom/anthropic/voice/internal/audio/input/MicrophoneAudioException;

    invoke-virtual {v0}, Lcom/anthropic/voice/internal/audio/input/MicrophoneAudioException;->C()Z

    move-result v0

    if-nez v0, :cond_1

    invoke-virtual {v3}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1

    :cond_0
    const-string v0, "Cannot create AudioRecord"

    invoke-static {v1, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    :cond_1
    const/4 v2, 0x2

    :cond_2
    const-string v0, "STTRepo Error: Transcription results"

    invoke-static {v0, v2, v3}, Ll21/j;->C(Ljava/lang/String;ILjava/lang/Exception;)V

    :cond_3
    throw v3
.end method

.method public final B7(Lp90/b8;Ll21/b;Lk01/t;)Ljava/lang/Object;
    .locals 12

    .line 1
    iget-object v9, p3, Lk01/t;->CG:Ljava/lang/Object;

    .line 2
    .line 3
    sget-object v3, Lp59/b;->CF:Lp59/b;

    .line 4
    .line 5
    invoke-static {v9}, Lp51/j;->F(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    iget-boolean v0, p3, Lk01/t;->CH:Z

    .line 9
    .line 10
    const/4 v10, 0x1

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object p2, p3, Lk01/t;->CK:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast p2, Ll21/b;

    .line 16
    .line 17
    iget-object p1, p3, Lk01/t;->CJ:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast p1, Lp90/b8;

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iput-object p1, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->Z:Lp90/b8;

    .line 23
    .line 24
    iget-object v4, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->BN:Ll23/r;

    .line 25
    .line 26
    iget-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B:Ll21/bk;

    .line 27
    .line 28
    iput-object p1, p3, Lk01/t;->CJ:Ljava/lang/Object;

    .line 29
    .line 30
    iput-object p2, p3, Lk01/t;->CK:Ljava/lang/Object;

    .line 31
    .line 32
    iput-boolean v10, p3, Lk01/t;->CH:Z

    .line 33
    .line 34
    new-instance v1, Lj97/bd;

    .line 35
    .line 36
    const/16 v2, 0x1a

    .line 37
    .line 38
    invoke-direct {v1, v4, p3, v2}, Lj97/bd;-><init>(Ljava/lang/Object;Lp58/f;B)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v4, v0, v1}, Ll21/bm;->B4(Ll21/bk;Lj97/bd;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v9

    .line 45
    if-ne v9, v3, :cond_1

    .line 46
    .line 47
    return-object v3

    .line 48
    :cond_1
    :goto_0
    check-cast v9, Ll14/f;

    .line 49
    .line 50
    iget-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->BN:Ll23/r;

    .line 51
    .line 52
    iget-object v1, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B:Ll21/bk;

    .line 53
    .line 54
    new-instance v2, Ld68/ks;

    .line 55
    .line 56
    const/16 v3, 0x10

    .line 57
    .line 58
    invoke-direct {v2, v0, v1, v9, v3}, Ld68/ks;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 59
    .line 60
    .line 61
    const/4 v11, 0x4

    .line 62
    const/4 p3, 0x0

    .line 63
    invoke-static {p1, p3, v11, v2, v10}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    .line 64
    .line 65
    .line 66
    move-result-object v8

    .line 67
    invoke-interface {v9}, Ll14/f;->CP()Ll14/g;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    if-nez v0, :cond_2

    .line 72
    .line 73
    const/4 v0, 0x0

    .line 74
    :cond_2
    const-wide/16 v1, 0x14

    .line 75
    .line 76
    if-eqz v0, :cond_3

    .line 77
    .line 78
    iget v0, v0, Ll14/g;->F:I

    .line 79
    .line 80
    int-to-long v1, v0

    .line 81
    :cond_3
    iput-wide v1, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B9:J

    .line 82
    .line 83
    new-instance v0, Lb16/p;

    .line 84
    .line 85
    invoke-interface {v9}, Ll14/f;->CP()Ll14/g;

    .line 86
    .line 87
    .line 88
    invoke-interface {v9}, Ll14/f;->CP()Ll14/g;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    iget v1, v1, Ll14/g;->B:I

    .line 93
    .line 94
    invoke-interface {v9}, Ll14/f;->CP()Ll14/g;

    .line 95
    .line 96
    .line 97
    move-result-object v2

    .line 98
    iget v2, v2, Ll14/g;->C:I

    .line 99
    .line 100
    iget-object v3, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B:Ll21/bk;

    .line 101
    .line 102
    iget-object v3, v3, Ll21/bk;->CL:Ll09/k5;

    .line 103
    .line 104
    iget-object v4, p2, Ll21/b;->B:Ljava/lang/String;

    .line 105
    .line 106
    iget-boolean v5, p2, Ll21/b;->C:Z

    .line 107
    .line 108
    iget-boolean v6, p2, Ll21/b;->D:Z

    .line 109
    .line 110
    iget-object v7, p2, Ll21/b;->G:Ll22/b;

    .line 111
    .line 112
    invoke-direct/range {v0 .. v7}, Lb16/p;-><init>(IILl09/k5;Ljava/lang/String;ZZLl22/b;)V

    .line 113
    .line 114
    .line 115
    iput-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B8:Lb16/p;

    .line 116
    .line 117
    new-instance v0, Lk63/cl;

    .line 118
    .line 119
    invoke-direct {v0, p0}, Lk63/cl;-><init>(Lcom/anthropic/voice/internal/dictation/offline/b;)V

    .line 120
    .line 121
    .line 122
    :try_start_0
    invoke-virtual {p0, p3, v0, p3}, Lcom/anthropic/voice/internal/dictation/offline/b;->B2(ILk63/cl;Ll23/v;)Ll23/j;

    .line 123
    .line 124
    .line 125
    move-result-object v4
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 126
    iget-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B:Ll21/bk;

    .line 127
    .line 128
    iget-object v1, v4, Ll23/j;->C:Ll22/x;

    .line 129
    .line 130
    iput-object v1, v0, Ll21/bk;->CP:Ll22/x;

    .line 131
    .line 132
    iput-object v4, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B2:Ll23/j;

    .line 133
    .line 134
    new-instance v0, Ll19/dh;

    .line 135
    .line 136
    iget-object v1, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->BN:Ll23/r;

    .line 137
    .line 138
    const/4 v2, 0x5

    .line 139
    invoke-direct {v0, p0, v4, v1, v2}, Ll19/dh;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 140
    .line 141
    .line 142
    const/4 v2, 0x3

    .line 143
    invoke-static {p1, p3, p3, v0, v2}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    .line 144
    .line 145
    .line 146
    move-result-object v0

    .line 147
    iput-object v0, v4, Ll23/j;->B3:Lp90/cx;

    .line 148
    .line 149
    new-instance v0, Ll23/n;

    .line 150
    .line 151
    iget-object v1, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->BN:Ll23/r;

    .line 152
    .line 153
    invoke-direct {v0, v4, p0, v1}, Ll23/n;-><init>(Ll23/j;Lcom/anthropic/voice/internal/dictation/offline/b;Ll23/r;)V

    .line 154
    .line 155
    .line 156
    invoke-static {p1, p3, p3, v0, v2}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    .line 157
    .line 158
    .line 159
    invoke-static {}, Lp90/b9;->C()Lp90/b0;

    .line 160
    .line 161
    .line 162
    move-result-object v6

    .line 163
    iget-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->BN:Ll23/r;

    .line 164
    .line 165
    iget-object v1, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B:Ll21/bk;

    .line 166
    .line 167
    invoke-virtual {v0, p1, v1, v9, v6}, Ll21/bm;->T(Lp90/b8;Ll21/bk;Ll14/f;Lp90/b0;)V

    .line 168
    .line 169
    .line 170
    iget-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->BN:Ll23/r;

    .line 171
    .line 172
    new-instance v1, Ll19/rw;

    .line 173
    .line 174
    invoke-direct {v1, p0, v11}, Ll19/rw;-><init>(Ljava/lang/Object;B)V

    .line 175
    .line 176
    .line 177
    iget-object v2, v0, Ll21/bm;->F:Ll28/q;

    .line 178
    .line 179
    invoke-interface {v2}, Ll28/q;->C()Lp90/b4;

    .line 180
    .line 181
    .line 182
    move-result-object v2

    .line 183
    new-instance v3, Li68/d;

    .line 184
    .line 185
    invoke-direct {v3, v0, v6, v9, v1}, Li68/d;-><init>(Ll21/bm;Lp90/b0;Ll14/f;Lp69/g;)V

    .line 186
    .line 187
    .line 188
    const/4 p2, 0x2

    .line 189
    invoke-static {p1, v2, p3, v3, p2}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    .line 190
    .line 191
    .line 192
    move-result-object v9

    .line 193
    iget-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->BN:Ll23/r;

    .line 194
    .line 195
    iget-object v1, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B:Ll21/bk;

    .line 196
    .line 197
    new-instance v2, Lk00/b1;

    .line 198
    .line 199
    const/16 v3, 0xa

    .line 200
    .line 201
    invoke-direct {v2, v0, v1, v6, v3}, Lk00/b1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 202
    .line 203
    .line 204
    invoke-static {p1, p3, p2, v2, v10}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    .line 205
    .line 206
    .line 207
    move-result-object v7

    .line 208
    iget-object v11, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B:Ll21/bk;

    .line 209
    .line 210
    iget-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->BN:Ll23/r;

    .line 211
    .line 212
    iget-object v0, v0, Ll21/bm;->F:Ll28/q;

    .line 213
    .line 214
    invoke-interface {v0}, Ll28/q;->getDefault()Lp90/b4;

    .line 215
    .line 216
    .line 217
    move-result-object v0

    .line 218
    new-instance v2, Ld54/j5;

    .line 219
    .line 220
    iget-object v5, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->BN:Ll23/r;

    .line 221
    .line 222
    move-object v3, p0

    .line 223
    const/16 v10, 0x8

    .line 224
    .line 225
    invoke-direct/range {v2 .. v10}, Ld54/j5;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 226
    .line 227
    .line 228
    invoke-static {p1, v0, p3, v2, p2}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    .line 229
    .line 230
    .line 231
    move-result-object v0

    .line 232
    iput-object v0, v11, Ll21/bk;->JZ:Lp90/cx;

    .line 233
    .line 234
    invoke-virtual {v7}, Lp90/cm;->C4()Z

    .line 235
    .line 236
    .line 237
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    .line 238
    .line 239
    return-object v0

    .line 240
    :catch_0
    move-exception p0

    .line 241
    iget-object v3, v0, Lk63/cl;->CH:Ljava/lang/Object;

    .line 242
    .line 243
    check-cast v3, Ll23/bg;

    .line 244
    .line 245
    instance-of v0, v3, Ljava/lang/AutoCloseable;

    .line 246
    .line 247
    if-nez v0, :cond_a

    .line 248
    .line 249
    instance-of v0, v3, Ljava/util/concurrent/ExecutorService;

    .line 250
    .line 251
    if-eqz v0, :cond_6

    .line 252
    .line 253
    check-cast v3, Ljava/util/concurrent/ExecutorService;

    .line 254
    .line 255
    invoke-static {}, Ljava/util/concurrent/ForkJoinPool;->commonPool()Ljava/util/concurrent/ForkJoinPool;

    .line 256
    .line 257
    .line 258
    move-result-object v0

    .line 259
    if-eq v3, v0, :cond_b

    .line 260
    .line 261
    invoke-interface {v3}, Ljava/util/concurrent/ExecutorService;->isTerminated()Z

    .line 262
    .line 263
    .line 264
    move-result v4

    .line 265
    if-nez v4, :cond_b

    .line 266
    .line 267
    invoke-interface {v3}, Ljava/util/concurrent/ExecutorService;->shutdown()V

    .line 268
    .line 269
    .line 270
    const/4 v5, 0x0

    .line 271
    :cond_4
    :goto_1
    if-nez v4, :cond_5

    .line 272
    .line 273
    :try_start_1
    sget-object v0, Ljava/util/concurrent/TimeUnit;->DAYS:Ljava/util/concurrent/TimeUnit;

    .line 274
    .line 275
    const-wide/16 v1, 0x1

    .line 276
    .line 277
    invoke-interface {v3, v1, v2, v0}, Ljava/util/concurrent/ExecutorService;->awaitTermination(JLjava/util/concurrent/TimeUnit;)Z

    .line 278
    .line 279
    .line 280
    move-result v4
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_1

    .line 281
    goto :goto_1

    .line 282
    :catch_1
    if-nez v5, :cond_4

    .line 283
    .line 284
    invoke-interface {v3}, Ljava/util/concurrent/ExecutorService;->shutdownNow()Ljava/util/List;

    .line 285
    .line 286
    .line 287
    const/4 v5, 0x1

    .line 288
    goto :goto_1

    .line 289
    :cond_5
    if-eqz v5, :cond_b

    .line 290
    .line 291
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 292
    .line 293
    .line 294
    move-result-object v0

    .line 295
    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    .line 296
    .line 297
    .line 298
    goto :goto_2

    .line 299
    :cond_6
    instance-of v0, v3, Landroid/content/res/TypedArray;

    .line 300
    .line 301
    if-nez v0, :cond_9

    .line 302
    .line 303
    instance-of v0, v3, Landroid/media/MediaMetadataRetriever;

    .line 304
    .line 305
    if-nez v0, :cond_8

    .line 306
    .line 307
    instance-of v0, v3, Landroid/media/MediaDrm;

    .line 308
    .line 309
    if-nez v0, :cond_7

    .line 310
    .line 311
    invoke-static {}, Lp99/d;->W()V

    .line 312
    .line 313
    .line 314
    return-object p3

    .line 315
    :cond_7
    check-cast v3, Landroid/media/MediaDrm;

    .line 316
    .line 317
    invoke-virtual {v3}, Landroid/media/MediaDrm;->release()V

    .line 318
    .line 319
    .line 320
    goto :goto_2

    .line 321
    :cond_8
    check-cast v3, Landroid/media/MediaMetadataRetriever;

    .line 322
    .line 323
    invoke-virtual {v3}, Landroid/media/MediaMetadataRetriever;->release()V

    .line 324
    .line 325
    .line 326
    goto :goto_2

    .line 327
    :cond_9
    check-cast v3, Landroid/content/res/TypedArray;

    .line 328
    .line 329
    invoke-virtual {v3}, Landroid/content/res/TypedArray;->recycle()V

    .line 330
    .line 331
    .line 332
    goto :goto_2

    .line 333
    :cond_a
    invoke-interface {v3}, Ljava/lang/AutoCloseable;->close()V

    .line 334
    .line 335
    .line 336
    :cond_b
    :goto_2
    throw p0
.end method

.method public final B8(Ll23/j;Lp90/b8;Le32/mx;)Ljava/lang/Object;
    .locals 19

    move-object/from16 v12, p2

    move-object/from16 v11, p3

    iget-object v4, v11, Le32/mx;->CJ:Ljava/lang/Object;

    sget-object v18, Lp59/b;->CF:Lp59/b;

    iget-byte v0, v11, Le32/mx;->CK:B

    move-object/from16 v8, p0

    const/4 v7, 0x0

    const/4 v14, 0x1

    if-eqz v0, :cond_1

    iget v13, v11, Le32/mx;->CH:I

    if-eq v0, v14, :cond_0

    iget-object v9, v11, Le32/mx;->CP:Ljava/lang/Object;

    check-cast v9, Lp70/b7;

    iget-object v0, v11, Le32/mx;->CN:Ljava/lang/Object;

    check-cast v0, Lp70/b7;

    check-cast v0, Ljava/lang/String;

    iget-object v3, v11, Le32/mx;->CL:Ljava/lang/Object;

    check-cast v3, Lp70/b7;

    iget-object v12, v11, Le32/mx;->CG:Ljava/lang/Object;

    check-cast v12, Lp90/b8;

    invoke-static {v4}, Lp51/j;->F(Ljava/lang/Object;)V

    goto/16 :goto_14

    :cond_0
    iget-object v5, v11, Le32/mx;->CP:Ljava/lang/Object;

    check-cast v5, Lp70/b7;

    iget-object v10, v11, Le32/mx;->CM:Ljava/lang/Object;

    check-cast v10, Lp70/b7;

    iget-object v9, v11, Le32/mx;->CL:Ljava/lang/Object;

    check-cast v9, Lp70/b7;

    iget-object v12, v11, Le32/mx;->CG:Ljava/lang/Object;

    check-cast v12, Lp90/b8;

    :try_start_0
    invoke-static {v4}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception v17

    goto/16 :goto_17

    :catch_0
    move-exception v16

    goto/16 :goto_16

    :cond_1
    invoke-static {v4}, Ld98/fq;->T(Ljava/lang/Object;)Lp70/b7;

    move-result-object v9

    move-object/from16 v0, p1

    iput-object v0, v9, Lp70/b7;->CF:Ljava/lang/Object;

    const/4 v13, 0x0

    :goto_0
    new-instance v5, Lp70/b7;

    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    :try_start_1
    iget-object v4, v9, Lp70/b7;->CF:Ljava/lang/Object;

    check-cast v4, Ll23/j;

    iput-object v12, v11, Le32/mx;->CG:Ljava/lang/Object;

    iput-object v9, v11, Le32/mx;->CL:Ljava/lang/Object;

    iput-object v5, v11, Le32/mx;->CM:Ljava/lang/Object;

    iput-object v5, v11, Le32/mx;->CN:Ljava/lang/Object;

    iput-object v5, v11, Le32/mx;->CP:Ljava/lang/Object;

    iput v13, v11, Le32/mx;->CH:I

    iput-byte v14, v11, Le32/mx;->CK:B

    new-instance v0, Ll19/px;

    const/16 v1, 0x10

    invoke-direct {v0, v8, v11, v1}, Ll19/px;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {v8, v4, v0}, Lcom/anthropic/voice/internal/dictation/offline/b;->G(Ll23/j;Ll19/px;)Ljava/io/Serializable;

    move-result-object v4
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    move-object/from16 v0, v18

    move-object v10, v5

    if-eq v4, v0, :cond_40

    :goto_1
    :try_start_2
    check-cast v4, Ljava/lang/Throwable;
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_6

    iget-object v3, v8, Lcom/anthropic/voice/internal/dictation/offline/b;->F:Ll28/m;

    monitor-enter v3

    :try_start_3
    iget-object v6, v9, Lp70/b7;->CF:Ljava/lang/Object;

    move-object v0, v6

    check-cast v0, Ll23/j;

    iput-boolean v14, v0, Ll23/j;->B7:Z

    check-cast v6, Ll23/j;

    iget-object v0, v6, Ll23/j;->B5:Lp90/cx;

    if-eqz v0, :cond_2

    invoke-virtual {v0, v7}, Lp90/cm;->J(Ljava/util/concurrent/CancellationException;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    goto :goto_2

    :catchall_1
    move-exception v0

    goto/16 :goto_15

    :cond_2
    :goto_2
    monitor-exit v3

    iget-object v0, v9, Lp70/b7;->CF:Ljava/lang/Object;

    check-cast v0, Ll23/j;

    iget-object v3, v0, Ll23/j;->B4:Ll23/bg;

    instance-of v0, v3, Ljava/lang/AutoCloseable;

    if-eqz v0, :cond_3

    invoke-interface {v3}, Ljava/lang/AutoCloseable;->close()V

    goto :goto_4

    :cond_3
    instance-of v0, v3, Ljava/util/concurrent/ExecutorService;

    if-eqz v0, :cond_6

    check-cast v3, Ljava/util/concurrent/ExecutorService;

    invoke-static {}, Ljava/util/concurrent/ForkJoinPool;->commonPool()Ljava/util/concurrent/ForkJoinPool;

    move-result-object v0

    if-eq v3, v0, :cond_9

    invoke-interface {v3}, Ljava/util/concurrent/ExecutorService;->isTerminated()Z

    move-result v16

    if-nez v16, :cond_9

    invoke-interface {v3}, Ljava/util/concurrent/ExecutorService;->shutdown()V

    const/4 v6, 0x0

    :cond_4
    :goto_3
    if-nez v16, :cond_5

    :try_start_4
    sget-object v0, Ljava/util/concurrent/TimeUnit;->DAYS:Ljava/util/concurrent/TimeUnit;

    const-wide/16 v1, 0x1

    invoke-interface {v3, v1, v2, v0}, Ljava/util/concurrent/ExecutorService;->awaitTermination(JLjava/util/concurrent/TimeUnit;)Z

    move-result v16
    :try_end_4
    .catch Ljava/lang/InterruptedException; {:try_start_4 .. :try_end_4} :catch_1

    goto :goto_3

    :catch_1
    if-nez v6, :cond_4

    invoke-interface {v3}, Ljava/util/concurrent/ExecutorService;->shutdownNow()Ljava/util/List;

    const/4 v6, 0x1

    goto :goto_3

    :cond_5
    if-eqz v6, :cond_9

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    goto :goto_4

    :cond_6
    instance-of v0, v3, Landroid/content/res/TypedArray;

    if-eqz v0, :cond_7

    check-cast v3, Landroid/content/res/TypedArray;

    invoke-virtual {v3}, Landroid/content/res/TypedArray;->recycle()V

    goto :goto_4

    :cond_7
    instance-of v0, v3, Landroid/media/MediaMetadataRetriever;

    if-eqz v0, :cond_8

    check-cast v3, Landroid/media/MediaMetadataRetriever;

    invoke-virtual {v3}, Landroid/media/MediaMetadataRetriever;->release()V

    goto :goto_4

    :cond_8
    instance-of v0, v3, Landroid/media/MediaDrm;

    if-eqz v0, :cond_46

    check-cast v3, Landroid/media/MediaDrm;

    invoke-virtual {v3}, Landroid/media/MediaDrm;->release()V

    :cond_9
    :goto_4
    iput-object v4, v5, Lp70/b7;->CF:Ljava/lang/Object;

    iget-object v0, v8, Lcom/anthropic/voice/internal/dictation/offline/b;->BN:Ll23/r;

    iget-object v0, v0, Ll21/bm;->G:Ll28/n;

    invoke-interface {v0}, Ll28/n;->B()J

    move-result-wide v2

    iget-object v0, v10, Lp70/b7;->CF:Ljava/lang/Object;

    instance-of v0, v0, Lcom/anthropic/voice/internal/dictation/offline/NetworkMoving;

    move/from16 v17, v0

    if-eqz v0, :cond_a

    iget-object v0, v9, Lp70/b7;->CF:Ljava/lang/Object;

    check-cast v0, Ll23/j;

    iget-object v0, v0, Ll23/j;->C:Ll22/x;

    iget-boolean v0, v0, Ll22/x;->B2:Z

    if-eqz v0, :cond_a

    iget-object v0, v9, Lp70/b7;->CF:Ljava/lang/Object;

    check-cast v0, Ll23/j;

    iget-object v5, v0, Ll23/j;->C:Ll22/x;

    iget v6, v0, Ll23/j;->B:I

    iget-object v0, v8, Lcom/anthropic/voice/internal/dictation/offline/b;->BN:Ll23/r;

    iget-object v15, v0, Ll23/r;->BH:Lp90/b8;

    iget-object v0, v0, Ll21/bm;->F:Ll28/q;

    invoke-interface {v0}, Ll28/q;->getDefault()Lp90/b4;

    move-result-object v16

    new-instance v0, Ll19/df;

    iget-object v1, v8, Lcom/anthropic/voice/internal/dictation/offline/b;->BN:Ll23/r;

    move-object v4, v8

    invoke-direct/range {v0 .. v6}, Ll19/df;-><init>(Ll23/r;JLcom/anthropic/voice/internal/dictation/offline/b;Ll22/x;I)V

    move-object/from16 v1, v16

    const/4 v4, 0x2

    invoke-static {v15, v1, v7, v0, v4}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    move-result-object v0

    iget-object v1, v8, Lcom/anthropic/voice/internal/dictation/offline/b;->BN:Ll23/r;

    new-instance v4, Lk84/bf;

    const/16 v6, 0x17

    invoke-direct {v4, v1, v5, v8, v6}, Lk84/bf;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-virtual {v0, v4}, Lp90/cm;->BM(Lp69/g;)Lp90/bp;

    goto :goto_5

    :cond_a
    iget-object v0, v8, Lcom/anthropic/voice/internal/dictation/offline/b;->BN:Ll23/r;

    iget-object v0, v0, Ll23/r;->BJ:Ll23/w;

    iget-object v1, v9, Lp70/b7;->CF:Ljava/lang/Object;

    check-cast v1, Ll23/j;

    iget-object v1, v1, Ll23/j;->C:Ll22/x;

    iget-object v4, v8, Lcom/anthropic/voice/internal/dictation/offline/b;->C:Ll23/h;

    invoke-virtual {v0, v1, v4, v7}, Ll23/w;->B(Ll22/x;Ll23/h;Z)V

    :goto_5
    iget-object v0, v9, Lp70/b7;->CF:Ljava/lang/Object;

    check-cast v0, Ll23/j;

    iget-object v0, v0, Ll23/j;->C:Ll22/x;

    iget-object v0, v0, Ll22/x;->B0:Ljava/lang/Integer;

    if-eqz v0, :cond_c

    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    move-result v4

    iget-object v0, v10, Lp70/b7;->CF:Ljava/lang/Object;

    const/16 v1, 0x3e8

    if-ne v4, v1, :cond_b

    instance-of v0, v0, Ljava/io/IOException;

    if-eqz v0, :cond_c

    iput-object v7, v10, Lp70/b7;->CF:Ljava/lang/Object;

    goto :goto_6

    :cond_b
    instance-of v1, v0, Lcom/anthropic/voice/internal/dictation/SpeechToTextServerClosedException;

    if-nez v1, :cond_c

    instance-of v0, v0, Lcom/anthropic/voice/internal/dictation/offline/NetworkMoving;

    if-nez v0, :cond_c

    new-instance v0, Lcom/anthropic/voice/internal/dictation/SpeechToTextServerClosedException;

    const/4 v1, 0x6

    invoke-direct {v0, v4, v7, v1}, Lcom/anthropic/voice/internal/dictation/SpeechToTextServerClosedException;-><init>(ILjava/lang/String;I)V

    iput-object v0, v10, Lp70/b7;->CF:Ljava/lang/Object;

    :cond_c
    :goto_6
    iget-object v0, v10, Lp70/b7;->CF:Ljava/lang/Object;

    if-nez v0, :cond_d

    iget-object v0, v9, Lp70/b7;->CF:Ljava/lang/Object;

    check-cast v0, Ll23/j;

    iget-boolean v0, v0, Ll23/j;->W:Z

    if-eqz v0, :cond_d

    new-instance v0, Lcom/anthropic/voice/internal/dictation/offline/OfflineDictationRepository$ServerFailed;

    invoke-direct {v0}, Lcom/anthropic/voice/internal/dictation/offline/OfflineDictationRepository$ServerFailed;-><init>()V

    iput-object v0, v10, Lp70/b7;->CF:Ljava/lang/Object;

    :cond_d
    iget-object v0, v9, Lp70/b7;->CF:Ljava/lang/Object;

    check-cast v0, Ll23/j;

    iget v1, v0, Ll23/j;->B:I

    if-le v1, v14, :cond_f

    iget-object v1, v10, Lp70/b7;->CF:Ljava/lang/Object;

    if-nez v1, :cond_f

    iget-boolean v0, v0, Ll23/j;->J:Z

    if-eqz v0, :cond_e

    iget-object v0, v9, Lp70/b7;->CF:Ljava/lang/Object;

    check-cast v0, Ll23/j;

    invoke-virtual {v8, v0, v14}, Lcom/anthropic/voice/internal/dictation/offline/b;->B3(Ll23/j;Z)V

    goto :goto_7

    :cond_e
    new-instance v0, Lcom/anthropic/voice/internal/dictation/offline/OfflineDictationRepository$ClosedBeforeCloseStream;

    invoke-direct {v0}, Lcom/anthropic/voice/internal/dictation/offline/OfflineDictationRepository$ClosedBeforeCloseStream;-><init>()V

    iput-object v0, v10, Lp70/b7;->CF:Ljava/lang/Object;

    :cond_f
    :goto_7
    iget-object v4, v9, Lp70/b7;->CF:Ljava/lang/Object;

    check-cast v4, Ll23/j;

    iget v0, v4, Ll23/j;->B:I

    if-ne v0, v14, :cond_11

    iget-object v0, v10, Lp70/b7;->CF:Ljava/lang/Object;

    if-nez v0, :cond_11

    iget-boolean v0, v4, Ll23/j;->Q:Z

    if-eqz v0, :cond_10

    iget-boolean v0, v4, Ll23/j;->J:Z

    if-nez v0, :cond_11

    goto :goto_8

    :cond_10
    iget-boolean v0, v8, Lcom/anthropic/voice/internal/dictation/offline/b;->L:Z

    if-eqz v0, :cond_11

    iget-object v0, v8, Lcom/anthropic/voice/internal/dictation/offline/b;->B:Ll21/bk;

    iget-boolean v0, v0, Ll21/bk;->KL:Z

    if-nez v0, :cond_11

    :goto_8
    new-instance v0, Lcom/anthropic/voice/internal/dictation/offline/OfflineDictationRepository$ClosedBeforeCloseStream;

    invoke-direct {v0}, Lcom/anthropic/voice/internal/dictation/offline/OfflineDictationRepository$ClosedBeforeCloseStream;-><init>()V

    iput-object v0, v10, Lp70/b7;->CF:Ljava/lang/Object;

    :cond_11
    if-nez v17, :cond_13

    iget-object v4, v10, Lp70/b7;->CF:Ljava/lang/Object;

    move-object v0, v4

    check-cast v0, Ljava/lang/Throwable;

    if-eqz v0, :cond_12

    instance-of v1, v0, Ljava/io/IOException;

    if-nez v1, :cond_13

    instance-of v0, v0, Lcom/anthropic/voice/internal/dictation/SpeechToTextConnectionStalledException;

    if-nez v0, :cond_13

    :cond_12
    if-eqz v4, :cond_14

    instance-of v0, v4, Lcom/anthropic/voice/internal/dictation/offline/SocketGivenUp;

    if-nez v0, :cond_14

    iget-object v0, v8, Lcom/anthropic/voice/internal/dictation/offline/b;->B:Ll21/bk;

    invoke-static {v0}, Ll21/bm;->Q(Ll21/bk;)V

    goto :goto_9

    :cond_13
    iget-object v0, v8, Lcom/anthropic/voice/internal/dictation/offline/b;->B:Ll21/bk;

    invoke-static {v0}, Ll21/bm;->B0(Ll21/bk;)V

    :cond_14
    :goto_9
    iget-object v0, v9, Lp70/b7;->CF:Ljava/lang/Object;

    check-cast v0, Ll23/j;

    iget-object v0, v0, Ll23/j;->B3:Lp90/cx;

    if-eqz v0, :cond_15

    invoke-virtual {v0, v7}, Lp90/cm;->J(Ljava/util/concurrent/CancellationException;)V

    :cond_15
    iget-object v0, v9, Lp70/b7;->CF:Ljava/lang/Object;

    check-cast v0, Ll23/j;

    iget-object v0, v0, Ll23/j;->B2:Lp90/cx;

    if-eqz v0, :cond_16

    invoke-virtual {v0, v7}, Lp90/cm;->J(Ljava/util/concurrent/CancellationException;)V

    :cond_16
    iget-object v0, v9, Lp70/b7;->CF:Ljava/lang/Object;

    check-cast v0, Ll23/j;

    invoke-virtual {v0}, Ll23/j;->B()Z

    move-result v0

    const/4 v6, 0x0

    if-eqz v0, :cond_18

    iget-object v0, v10, Lp70/b7;->CF:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Throwable;

    if-eqz v0, :cond_18

    invoke-static {v0}, Lj77/f6;->C1(Ljava/lang/Throwable;)Z

    move-result v0

    if-nez v0, :cond_18

    iget-object v0, v9, Lp70/b7;->CF:Ljava/lang/Object;

    check-cast v0, Ll23/j;

    iget-boolean v0, v0, Ll23/j;->W:Z

    if-nez v0, :cond_17

    iget-object v0, v10, Lp70/b7;->CF:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Throwable;

    invoke-static {v0, v14}, Lcom/anthropic/voice/internal/dictation/offline/b;->H(Ljava/lang/Throwable;Z)Z

    move-result v0

    if-eqz v0, :cond_18

    :cond_17
    const/4 v6, 0x1

    :cond_18
    if-nez v6, :cond_19

    iget-object v0, v9, Lp70/b7;->CF:Ljava/lang/Object;

    check-cast v0, Ll23/j;

    invoke-virtual {v0}, Ll23/j;->B()Z

    move-result v0

    if-eqz v0, :cond_1a

    iget-object v0, v10, Lp70/b7;->CF:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Throwable;

    if-eqz v0, :cond_1a

    invoke-static {v0}, Lj77/f6;->BZ(Ljava/lang/Throwable;)Z

    move-result v0

    if-ne v0, v14, :cond_1a

    :cond_19
    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/voice/internal/dictation/offline/b;->BF()V

    :cond_1a
    iget-object v0, v9, Lp70/b7;->CF:Ljava/lang/Object;

    check-cast v0, Ll23/j;

    iget-object v0, v0, Ll23/j;->B1:Lp90/b0;

    iget-object v1, v10, Lp70/b7;->CF:Ljava/lang/Object;

    invoke-virtual {v0, v1}, Lp90/cm;->C5(Ljava/lang/Object;)Z

    iget-object v0, v8, Lcom/anthropic/voice/internal/dictation/offline/b;->B:Ll21/bk;

    invoke-virtual {v0}, Ll21/bk;->H3()Z

    move-result v0

    if-nez v0, :cond_44

    iget-object v0, v8, Lcom/anthropic/voice/internal/dictation/offline/b;->B:Ll21/bk;

    iget-boolean v0, v0, Ll21/bk;->KL:Z

    if-nez v0, :cond_44

    iget-object v0, v10, Lp70/b7;->CF:Ljava/lang/Object;

    instance-of v0, v0, Lcom/anthropic/voice/internal/dictation/offline/SocketGivenUp;

    if-nez v0, :cond_43

    iget-object v0, v8, Lcom/anthropic/voice/internal/dictation/offline/b;->G:Ll23/q;

    sget-object v15, Ll23/q;->CL:Ll23/q;

    if-eq v0, v15, :cond_43

    iget-object v0, v9, Lp70/b7;->CF:Ljava/lang/Object;

    check-cast v0, Ll23/j;

    iget v0, v0, Ll23/j;->B:I

    if-ne v0, v14, :cond_1f

    iget-object v0, v10, Lp70/b7;->CF:Ljava/lang/Object;

    if-eqz v0, :cond_1b

    check-cast v0, Ljava/lang/Throwable;

    invoke-static {v0}, Lj77/f6;->BZ(Ljava/lang/Throwable;)Z

    move-result v0

    if-nez v0, :cond_1b

    iget-boolean v0, v8, Lcom/anthropic/voice/internal/dictation/offline/b;->L:Z

    if-nez v0, :cond_1f

    :cond_1b
    iget-object v0, v10, Lp70/b7;->CF:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Throwable;

    if-eqz v0, :cond_1c

    invoke-static {v0}, Lj77/f6;->C1(Ljava/lang/Throwable;)Z

    :cond_1c
    iget-object v0, v10, Lp70/b7;->CF:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Throwable;

    if-eqz v0, :cond_1e

    instance-of v1, v0, Lcom/anthropic/voice/internal/dictation/offline/OfflineDictationRepository$ServerFailed;

    if-eqz v1, :cond_1d

    const/4 v0, 0x0

    :cond_1d
    if-eqz v0, :cond_1e

    invoke-virtual {v8, v0}, Lcom/anthropic/voice/internal/dictation/offline/b;->T(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    move-result-object v0

    invoke-virtual {v8, v0}, Lcom/anthropic/voice/internal/dictation/offline/b;->B6(Ljava/lang/Throwable;)V

    throw v7

    :cond_1e
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0

    :cond_1f
    iget-object v0, v10, Lp70/b7;->CF:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Throwable;

    const/4 v5, 0x0

    if-eqz v0, :cond_20

    invoke-static {v0}, Lj77/f6;->C1(Ljava/lang/Throwable;)Z

    move-result v0

    if-ne v0, v14, :cond_20

    const/4 v5, 0x1

    :cond_20
    if-nez v17, :cond_22

    if-eqz v5, :cond_21

    iget-object v0, v10, Lp70/b7;->CF:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Throwable;

    invoke-static {v0}, Lj77/f6;->C2(Ljava/lang/Throwable;)Z

    move-result v1

    if-nez v1, :cond_22

    invoke-static {v0}, Lj77/f6;->BZ(Ljava/lang/Throwable;)Z

    goto :goto_a

    :cond_21
    iget-object v0, v9, Lp70/b7;->CF:Ljava/lang/Object;

    check-cast v0, Ll23/j;

    iget-object v0, v0, Ll23/j;->C:Ll22/x;

    :cond_22
    :goto_a
    iget-object v4, v9, Lp70/b7;->CF:Ljava/lang/Object;

    check-cast v4, Ll23/j;

    iget v0, v4, Ll23/j;->B:I

    if-le v0, v14, :cond_2f

    iget-object v0, v10, Lp70/b7;->CF:Ljava/lang/Object;

    if-eqz v0, :cond_2f

    if-nez v6, :cond_2f

    check-cast v0, Ljava/lang/Throwable;

    iget-object v1, v4, Ll23/j;->C:Ll22/x;

    iget-boolean v1, v1, Ll22/x;->B1:Z

    invoke-static {v0, v1}, Lcom/anthropic/voice/internal/dictation/offline/b;->H(Ljava/lang/Throwable;Z)Z

    move-result v0

    if-eqz v0, :cond_2f

    iget-object v4, v8, Lcom/anthropic/voice/internal/dictation/offline/b;->F:Ll28/m;

    monitor-enter v4

    :try_start_5
    iget v0, v8, Lcom/anthropic/voice/internal/dictation/offline/b;->S:I

    add-int/2addr v0, v14

    iput v0, v8, Lcom/anthropic/voice/internal/dictation/offline/b;->S:I
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    monitor-exit v4

    iget-object v1, v8, Lcom/anthropic/voice/internal/dictation/offline/b;->C:Ll23/h;

    iget v1, v1, Ll23/h;->M:I

    if-ge v0, v1, :cond_23

    iget-object v0, v10, Lp70/b7;->CF:Ljava/lang/Object;

    instance-of v0, v0, Lcom/anthropic/voice/internal/dictation/SpeakerHasLeft;

    if-eqz v0, :cond_2f

    :cond_23
    iget-object v0, v10, Lp70/b7;->CF:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Throwable;

    invoke-static {v0}, Lj77/f6;->BZ(Ljava/lang/Throwable;)Z

    move-result v0

    if-nez v0, :cond_24

    sget-object v0, Ll23/bl;->B:Ljava/util/List;

    iget-object v3, v8, Lcom/anthropic/voice/internal/dictation/offline/b;->BN:Ll23/r;

    iget-object v4, v3, Ll21/bm;->L:Ll28/m;

    monitor-enter v4

    :try_start_6
    iget-object v0, v3, Ll21/bm;->M:Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    iget-object v6, v3, Ll21/bm;->N:Ljava/lang/String;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    monitor-exit v4

    invoke-static {v0}, Ll23/bl;->B(Ljava/lang/String;)Z

    move-result v0

    const/4 v4, 0x0

    if-nez v0, :cond_25

    goto :goto_b

    :catchall_2
    move-exception v0

    monitor-exit v4

    throw v0

    :cond_24
    :goto_b
    const/4 v4, 0x1

    :cond_25
    iget-object v3, v8, Lcom/anthropic/voice/internal/dictation/offline/b;->F:Ll28/m;

    monitor-enter v3

    :try_start_7
    iget-object v0, v8, Lcom/anthropic/voice/internal/dictation/offline/b;->G:Ll23/q;

    if-ne v0, v15, :cond_26

    sget-object v0, Lp51/b2;->B:Lp51/b2;
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    monitor-exit v3

    return-object v0

    :catchall_3
    move-exception v0

    goto :goto_e

    :cond_26
    :try_start_8
    iget-object v0, v8, Lcom/anthropic/voice/internal/dictation/offline/b;->B:Ll21/bk;

    invoke-virtual {v0}, Ll21/bk;->H3()Z

    move-result v0

    if-nez v0, :cond_27

    iget-object v0, v8, Lcom/anthropic/voice/internal/dictation/offline/b;->B7:Ljava/lang/Integer;

    const/4 v5, 0x0

    if-eqz v0, :cond_28

    :cond_27
    const/4 v5, 0x1

    :cond_28
    if-nez v5, :cond_2a

    if-eqz v4, :cond_29

    iput-boolean v14, v8, Lcom/anthropic/voice/internal/dictation/offline/b;->BJ:Z

    const-string v0, "server_failures_spent"

    invoke-virtual {v8, v0}, Lcom/anthropic/voice/internal/dictation/offline/b;->J(Ljava/lang/String;)V

    goto :goto_c

    :cond_29
    sget-object v0, Ll23/q;->CG:Ll23/q;

    invoke-virtual {v8, v0}, Lcom/anthropic/voice/internal/dictation/offline/b;->L(Ll23/q;)V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_3

    :cond_2a
    :goto_c
    monitor-exit v3

    if-nez v5, :cond_2b

    if-nez v4, :cond_2c

    :cond_2b
    iget-object v0, v9, Lp70/b7;->CF:Ljava/lang/Object;

    check-cast v0, Ll23/j;

    invoke-virtual {v8, v0}, Lcom/anthropic/voice/internal/dictation/offline/b;->W(Ll23/j;)V

    :cond_2c
    if-eqz v5, :cond_2d

    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/voice/internal/dictation/offline/b;->Q()V

    goto :goto_d

    :cond_2d
    if-nez v4, :cond_2e

    :goto_d
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0

    :cond_2e
    iget-object v0, v10, Lp70/b7;->CF:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Throwable;

    invoke-virtual {v8, v0}, Lcom/anthropic/voice/internal/dictation/offline/b;->T(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    move-result-object v0

    invoke-virtual {v8, v0}, Lcom/anthropic/voice/internal/dictation/offline/b;->B6(Ljava/lang/Throwable;)V

    throw v7

    :goto_e
    monitor-exit v3

    throw v0

    :catchall_4
    move-exception v0

    monitor-exit v4

    throw v0

    :cond_2f
    iget-object v0, v9, Lp70/b7;->CF:Ljava/lang/Object;

    check-cast v0, Ll23/j;

    xor-int/lit8 v1, v17, 0x1

    invoke-virtual {v8, v0, v1}, Lcom/anthropic/voice/internal/dictation/offline/b;->K(Ll23/j;Z)Z

    move-result v0

    iget-object v4, v10, Lp70/b7;->CF:Ljava/lang/Object;

    if-nez v0, :cond_36

    if-eqz v4, :cond_30

    iget-object v3, v9, Lp70/b7;->CF:Ljava/lang/Object;

    check-cast v3, Ll23/j;

    iget v0, v3, Ll23/j;->B:I

    const/4 v1, 0x0

    if-ne v0, v14, :cond_31

    instance-of v0, v4, Lcom/anthropic/voice/internal/dictation/offline/OfflineDictationRepository$ServerFailed;

    if-nez v0, :cond_30

    instance-of v0, v4, Lcom/anthropic/voice/internal/dictation/offline/OfflineDictationRepository$ClosedBeforeCloseStream;

    if-eqz v0, :cond_31

    iget-boolean v0, v3, Ll23/j;->Q:Z

    if-nez v0, :cond_31

    :cond_30
    const/4 v1, 0x1

    :cond_31
    if-nez v1, :cond_32

    iput-boolean v14, v8, Lcom/anthropic/voice/internal/dictation/offline/b;->BJ:Z

    :cond_32
    const-string v0, "unverified_script"

    invoke-virtual {v8, v0}, Lcom/anthropic/voice/internal/dictation/offline/b;->J(Ljava/lang/String;)V

    if-eqz v1, :cond_33

    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0

    :cond_33
    iget-object v3, v10, Lp70/b7;->CF:Ljava/lang/Object;

    instance-of v0, v3, Lcom/anthropic/voice/internal/dictation/offline/OfflineDictationRepository$ServerFailed;

    if-nez v0, :cond_35

    instance-of v0, v3, Lcom/anthropic/voice/internal/dictation/offline/OfflineDictationRepository$ClosedBeforeCloseStream;

    if-eqz v0, :cond_34

    new-instance v0, Lcom/anthropic/voice/internal/dictation/SpeechToTextServerFailuresException;

    iget v1, v8, Lcom/anthropic/voice/internal/dictation/offline/b;->S:I

    check-cast v3, Ljava/lang/Throwable;

    const-string v2, "the server closed the stream before all of its audio was sent, and the words shown are in a script the join is not verified for"

    invoke-direct {v0, v1, v2, v3}, Lcom/anthropic/voice/internal/dictation/SpeechToTextServerFailuresException;-><init>(ILjava/lang/String;Ljava/lang/Throwable;)V

    invoke-virtual {v8, v0}, Lcom/anthropic/voice/internal/dictation/offline/b;->B6(Ljava/lang/Throwable;)V

    throw v7

    :cond_34
    check-cast v3, Ljava/lang/Throwable;

    invoke-virtual {v8, v3}, Lcom/anthropic/voice/internal/dictation/offline/b;->T(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    move-result-object v0

    invoke-virtual {v8, v0}, Lcom/anthropic/voice/internal/dictation/offline/b;->B6(Ljava/lang/Throwable;)V

    throw v7

    :cond_35
    new-instance v0, Lcom/anthropic/voice/internal/dictation/SpeechToTextServerFailuresException;

    iget v1, v8, Lcom/anthropic/voice/internal/dictation/offline/b;->S:I

    check-cast v3, Ljava/lang/Throwable;

    const-string v2, "the server failed the re-send, and the words shown are in a script the join is not verified for"

    invoke-direct {v0, v1, v2, v3}, Lcom/anthropic/voice/internal/dictation/SpeechToTextServerFailuresException;-><init>(ILjava/lang/String;Ljava/lang/Throwable;)V

    invoke-virtual {v8, v0}, Lcom/anthropic/voice/internal/dictation/offline/b;->B6(Ljava/lang/Throwable;)V

    throw v7

    :cond_36
    instance-of v0, v4, Lcom/anthropic/voice/internal/dictation/SpeechToTextUpgradeRejectedException;

    const/4 v6, 0x0

    if-eqz v0, :cond_37

    if-nez v5, :cond_37

    const/4 v6, 0x1

    :cond_37
    if-eqz v6, :cond_38

    add-int/2addr v13, v14

    goto :goto_f

    :cond_38
    iget-object v0, v9, Lp70/b7;->CF:Ljava/lang/Object;

    check-cast v0, Ll23/j;

    iget-object v0, v0, Ll23/j;->C:Ll22/x;

    iget-boolean v0, v0, Ll22/x;->B1:Z

    if-eqz v0, :cond_39

    const/4 v13, 0x0

    :cond_39
    :goto_f
    if-eqz v17, :cond_3c

    iget-object v4, v8, Lcom/anthropic/voice/internal/dictation/offline/b;->F:Ll28/m;

    monitor-enter v4

    :try_start_9
    iget v0, v8, Lcom/anthropic/voice/internal/dictation/offline/b;->V:I

    add-int/lit8 v10, v0, 0x1

    iput v10, v8, Lcom/anthropic/voice/internal/dictation/offline/b;->V:I

    iget-object v0, v8, Lcom/anthropic/voice/internal/dictation/offline/b;->W:Ljava/lang/Long;

    if-nez v0, :cond_3a

    new-instance v0, Ljava/lang/Long;

    invoke-direct {v0, v2, v3}, Ljava/lang/Long;-><init>(J)V

    iput-object v0, v8, Lcom/anthropic/voice/internal/dictation/offline/b;->W:Ljava/lang/Long;

    goto :goto_10

    :catchall_5
    move-exception v0

    goto :goto_11

    :cond_3a
    :goto_10
    iget-object v0, v8, Lcom/anthropic/voice/internal/dictation/offline/b;->X:Lp90/cx;

    if-eqz v0, :cond_3b

    invoke-virtual {v0, v7}, Lp90/cm;->J(Ljava/util/concurrent/CancellationException;)V

    :cond_3b
    new-instance v0, Ld50/b9;

    const/16 v1, 0x18

    invoke-direct {v0, v8, v10, v1}, Ld50/b9;-><init>(Ljava/lang/Object;IB)V

    const/4 v1, 0x3

    invoke-static {v12, v7, v7, v0, v1}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    move-result-object v0

    iput-object v0, v8, Lcom/anthropic/voice/internal/dictation/offline/b;->X:Lp90/cx;
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_5

    monitor-exit v4

    goto :goto_12

    :goto_11
    monitor-exit v4

    throw v0

    :cond_3c
    :goto_12
    const-wide/16 v3, 0x0

    if-nez v17, :cond_3f

    iget-object v0, v8, Lcom/anthropic/voice/internal/dictation/offline/b;->C:Ll23/h;

    if-eqz v5, :cond_3d

    iget-wide v3, v0, Ll23/h;->J:J

    goto :goto_13

    :cond_3d
    if-eqz v6, :cond_3e

    invoke-static {v13, v0}, Lj77/f6;->B2(ILl23/h;)J

    move-result-wide v3

    goto :goto_13

    :cond_3e
    iget-wide v3, v0, Ll23/h;->H:J

    :cond_3f
    :goto_13
    iput-object v12, v11, Le32/mx;->CG:Ljava/lang/Object;

    iput-object v9, v11, Le32/mx;->CL:Ljava/lang/Object;

    iput-object v7, v11, Le32/mx;->CM:Ljava/lang/Object;

    iput-object v7, v11, Le32/mx;->CN:Ljava/lang/Object;

    iput-object v9, v11, Le32/mx;->CP:Ljava/lang/Object;

    iput v13, v11, Le32/mx;->CH:I

    const/4 v0, 0x2

    iput-byte v0, v11, Le32/mx;->CK:B

    new-instance v0, Ll23/l;

    invoke-direct {v0, v8, v11, v7}, Ll23/l;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {v8, v3, v4, v12, v0}, Lcom/anthropic/voice/internal/dictation/offline/b;->Z(JLp90/b8;Ll23/l;)Ljava/lang/Object;

    move-result-object v4

    move-object/from16 v0, v18

    move-object v3, v9

    if-ne v4, v0, :cond_41

    :cond_40
    return-object v18

    :cond_41
    :goto_14
    check-cast v4, Ll23/j;

    if-nez v4, :cond_42

    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0

    :cond_42
    iput-object v4, v9, Lp70/b7;->CF:Ljava/lang/Object;

    move-object v9, v3

    goto/16 :goto_0

    :cond_43
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0

    :cond_44
    iget-object v0, v9, Lp70/b7;->CF:Ljava/lang/Object;

    check-cast v0, Ll23/j;

    iget v0, v0, Ll23/j;->B:I

    if-ne v0, v14, :cond_45

    iget-object v0, v10, Lp70/b7;->CF:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Throwable;

    if-eqz v0, :cond_45

    invoke-static {v0}, Lj77/f6;->BZ(Ljava/lang/Throwable;)Z

    move-result v0

    if-ne v0, v14, :cond_45

    iget-object v0, v10, Lp70/b7;->CF:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Throwable;

    invoke-virtual {v8, v0}, Lcom/anthropic/voice/internal/dictation/offline/b;->B6(Ljava/lang/Throwable;)V

    throw v7

    :cond_45
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0

    :cond_46
    invoke-static {}, Lp99/d;->W()V

    return-object v7

    :goto_15
    monitor-exit v3

    throw v0

    :catchall_6
    move-exception v17

    goto :goto_17

    :catch_2
    move-exception v16

    :goto_16
    :try_start_a
    iget-object v0, v9, Lp70/b7;->CF:Ljava/lang/Object;

    check-cast v0, Ll23/j;

    iget-object v4, v0, Ll23/j;->B1:Lp90/b0;

    new-instance v0, Lcom/anthropic/voice/internal/dictation/offline/SocketGivenUp;

    const-string v1, "recording cancelled"

    invoke-direct {v0, v1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v0}, Lp90/cm;->C5(Ljava/lang/Object;)Z

    iget-object v0, v8, Lcom/anthropic/voice/internal/dictation/offline/b;->BN:Ll23/r;

    iget-object v4, v0, Ll23/r;->BJ:Ll23/w;

    iget-object v0, v9, Lp70/b7;->CF:Ljava/lang/Object;

    check-cast v0, Ll23/j;

    iget-object v0, v0, Ll23/j;->C:Ll22/x;

    iget-object v1, v8, Lcom/anthropic/voice/internal/dictation/offline/b;->C:Ll23/h;
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_0

    :try_start_b
    invoke-virtual {v4, v0, v1, v7}, Ll23/w;->B(Ll22/x;Ll23/h;Z)V

    throw v16
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_7

    :catchall_7
    move-exception v17

    :goto_17
    iget-object v4, v8, Lcom/anthropic/voice/internal/dictation/offline/b;->F:Ll28/m;

    monitor-enter v4

    :try_start_c
    iget-object v5, v9, Lp70/b7;->CF:Ljava/lang/Object;

    move-object v0, v5

    check-cast v0, Ll23/j;

    iput-boolean v14, v0, Ll23/j;->B7:Z

    check-cast v5, Ll23/j;

    iget-object v0, v5, Ll23/j;->B5:Lp90/cx;

    if-eqz v0, :cond_47

    invoke-virtual {v0, v7}, Lp90/cm;->J(Ljava/util/concurrent/CancellationException;)V
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_8

    goto :goto_18

    :catchall_8
    move-exception v0

    goto :goto_1b

    :cond_47
    :goto_18
    monitor-exit v4

    iget-object v0, v9, Lp70/b7;->CF:Ljava/lang/Object;

    check-cast v0, Ll23/j;

    iget-object v4, v0, Ll23/j;->B4:Ll23/bg;

    instance-of v0, v4, Ljava/lang/AutoCloseable;

    if-nez v0, :cond_4e

    instance-of v0, v4, Ljava/util/concurrent/ExecutorService;

    if-eqz v0, :cond_4a

    check-cast v4, Ljava/util/concurrent/ExecutorService;

    invoke-static {}, Ljava/util/concurrent/ForkJoinPool;->commonPool()Ljava/util/concurrent/ForkJoinPool;

    move-result-object v0

    if-eq v4, v0, :cond_4f

    invoke-interface {v4}, Ljava/util/concurrent/ExecutorService;->isTerminated()Z

    move-result v16

    if-nez v16, :cond_4f

    invoke-interface {v4}, Ljava/util/concurrent/ExecutorService;->shutdown()V

    const/4 v3, 0x0

    :cond_48
    :goto_19
    if-nez v16, :cond_49

    :try_start_d
    sget-object v0, Ljava/util/concurrent/TimeUnit;->DAYS:Ljava/util/concurrent/TimeUnit;

    const-wide/16 v1, 0x1

    invoke-interface {v4, v1, v2, v0}, Ljava/util/concurrent/ExecutorService;->awaitTermination(JLjava/util/concurrent/TimeUnit;)Z

    move-result v16
    :try_end_d
    .catch Ljava/lang/InterruptedException; {:try_start_d .. :try_end_d} :catch_3

    goto :goto_19

    :catch_3
    if-nez v3, :cond_48

    invoke-interface {v4}, Ljava/util/concurrent/ExecutorService;->shutdownNow()Ljava/util/List;

    const/4 v3, 0x1

    goto :goto_19

    :cond_49
    if-eqz v3, :cond_4f

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    goto :goto_1a

    :cond_4a
    instance-of v0, v4, Landroid/content/res/TypedArray;

    if-nez v0, :cond_4d

    instance-of v0, v4, Landroid/media/MediaMetadataRetriever;

    if-nez v0, :cond_4c

    instance-of v0, v4, Landroid/media/MediaDrm;

    if-nez v0, :cond_4b

    invoke-static {}, Lp99/d;->W()V

    return-object v7

    :cond_4b
    check-cast v4, Landroid/media/MediaDrm;

    invoke-virtual {v4}, Landroid/media/MediaDrm;->release()V

    goto :goto_1a

    :cond_4c
    check-cast v4, Landroid/media/MediaMetadataRetriever;

    invoke-virtual {v4}, Landroid/media/MediaMetadataRetriever;->release()V

    goto :goto_1a

    :cond_4d
    check-cast v4, Landroid/content/res/TypedArray;

    invoke-virtual {v4}, Landroid/content/res/TypedArray;->recycle()V

    goto :goto_1a

    :cond_4e
    invoke-interface {v4}, Ljava/lang/AutoCloseable;->close()V

    :cond_4f
    :goto_1a
    throw v17

    :goto_1b
    monitor-exit v4

    throw v0
.end method

.method public final B9(Ll23/j;Ll19/h0;)Ljava/lang/Object;
    .locals 12

    .line 1
    iget-object v3, p2, Ll19/h0;->CG:Ljava/lang/Object;

    .line 2
    .line 3
    sget-object v6, Lp59/b;->CF:Lp59/b;

    .line 4
    .line 5
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    iget-byte v0, p2, Ll19/h0;->CJ:B

    .line 9
    .line 10
    const/4 v2, 0x3

    .line 11
    const/4 v4, 0x2

    .line 12
    const/4 v5, 0x1

    .line 13
    const/4 v11, 0x0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    iget-object p1, p2, Ll19/h0;->CK:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast p1, Ll23/j;

    .line 19
    .line 20
    if-eq v0, v5, :cond_1

    .line 21
    .line 22
    if-eq v0, v4, :cond_3

    .line 23
    .line 24
    if-eq v0, v2, :cond_4

    .line 25
    .line 26
    goto/16 :goto_1

    .line 27
    .line 28
    :cond_0
    new-instance v3, Lp99/h;

    .line 29
    .line 30
    invoke-interface {p2}, Lp58/f;->getContext()Lp58/k;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-direct {v3, v0}, Lp99/h;-><init>(Lp58/k;)V

    .line 35
    .line 36
    .line 37
    iget-object v0, p1, Ll23/j;->C:Ll22/x;

    .line 38
    .line 39
    iget-object v0, v0, Ll22/x;->Z:Lp90/b0;

    .line 40
    .line 41
    invoke-virtual {v0}, Lp90/cm;->BL()Lg12/s;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    new-instance v1, Lj10/hd;

    .line 46
    .line 47
    const/16 v7, 0x17

    .line 48
    .line 49
    invoke-direct {v1, v7, v4, v11}, Lj10/hd;-><init>(BILp58/f;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v3, v0, v1}, Lp99/h;->J(Lg12/s;Lp69/j;)V

    .line 53
    .line 54
    .line 55
    iget-object v0, p1, Ll23/j;->B1:Lp90/b0;

    .line 56
    .line 57
    invoke-virtual {v0}, Lp90/cm;->BL()Lg12/s;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    new-instance v1, Lj10/hd;

    .line 62
    .line 63
    const/16 v7, 0x18

    .line 64
    .line 65
    invoke-direct {v1, v7, v4, v11}, Lj10/hd;-><init>(BILp58/f;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v3, v0, v1}, Lp99/h;->J(Lg12/s;Lp69/j;)V

    .line 69
    .line 70
    .line 71
    iput-object p1, p2, Ll19/h0;->CK:Ljava/lang/Object;

    .line 72
    .line 73
    iput-byte v5, p2, Ll19/h0;->CJ:B

    .line 74
    .line 75
    invoke-static {v3, p2}, Lp99/h;->F(Lp99/h;Lp58/f;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    if-eq v0, v6, :cond_b

    .line 80
    .line 81
    :cond_1
    iget-object v0, p1, Ll23/j;->C:Ll22/x;

    .line 82
    .line 83
    iget-object v0, v0, Ll22/x;->Z:Lp90/b0;

    .line 84
    .line 85
    invoke-virtual {v0}, Lp90/cm;->S()Z

    .line 86
    .line 87
    .line 88
    move-result v0

    .line 89
    if-nez v0, :cond_2

    .line 90
    .line 91
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    .line 92
    .line 93
    return-object v0

    .line 94
    :cond_2
    iget-wide v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B9:J

    .line 95
    .line 96
    iput-object p1, p2, Ll19/h0;->CK:Ljava/lang/Object;

    .line 97
    .line 98
    iput-byte v4, p2, Ll19/h0;->CJ:B

    .line 99
    .line 100
    invoke-static {v0, v1, p2}, Lp90/b9;->V(JLp58/f;)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    if-eq v0, v6, :cond_b

    .line 105
    .line 106
    :cond_3
    iget-boolean v0, p1, Ll23/j;->W:Z

    .line 107
    .line 108
    if-eqz v0, :cond_6

    .line 109
    .line 110
    new-instance v0, Ll23/n;

    .line 111
    .line 112
    invoke-direct {v0, p1}, Ll23/n;-><init>(Ll23/j;)V

    .line 113
    .line 114
    .line 115
    iput-object p1, p2, Ll19/h0;->CK:Ljava/lang/Object;

    .line 116
    .line 117
    iput-byte v2, p2, Ll19/h0;->CJ:B

    .line 118
    .line 119
    const-wide/16 v1, 0x7d0

    .line 120
    .line 121
    invoke-static {v1, v2, v0, p2}, Lp90/b9;->C1(JLp69/j;Lp58/f;)Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v3

    .line 125
    if-eq v3, v6, :cond_b

    .line 126
    .line 127
    :cond_4
    if-nez v3, :cond_5

    .line 128
    .line 129
    iget-object v0, p1, Ll23/j;->C:Ll22/x;

    .line 130
    .line 131
    new-instance v1, Lcom/anthropic/voice/internal/dictation/offline/OfflineDictationRepository$ServerFailed;

    .line 132
    .line 133
    invoke-direct {v1}, Lcom/anthropic/voice/internal/dictation/offline/OfflineDictationRepository$ServerFailed;-><init>()V

    .line 134
    .line 135
    .line 136
    invoke-virtual {v0, v1}, Ll22/x;->G(Ljava/lang/Exception;)V

    .line 137
    .line 138
    .line 139
    :cond_5
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    .line 140
    .line 141
    return-object v0

    .line 142
    :cond_6
    iget-object v7, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->F:Ll28/m;

    .line 143
    .line 144
    iget-object v8, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->BN:Ll23/r;

    .line 145
    .line 146
    monitor-enter v7

    .line 147
    :try_start_0
    iget-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B2:Ll23/j;

    .line 148
    .line 149
    if-ne v0, p1, :cond_d

    .line 150
    .line 151
    iget-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->G:Ll23/q;

    .line 152
    .line 153
    sget-object v1, Ll23/q;->CG:Ll23/q;

    .line 154
    .line 155
    if-ne v0, v1, :cond_d

    .line 156
    .line 157
    iget-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B:Ll21/bk;

    .line 158
    .line 159
    invoke-virtual {v0}, Ll21/bk;->H3()Z

    .line 160
    .line 161
    .line 162
    move-result v0

    .line 163
    if-nez v0, :cond_d

    .line 164
    .line 165
    iget-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B:Ll21/bk;

    .line 166
    .line 167
    iget-boolean v0, v0, Ll21/bk;->KL:Z

    .line 168
    .line 169
    if-nez v0, :cond_d

    .line 170
    .line 171
    iget-object v0, p1, Ll23/j;->B1:Lp90/b0;

    .line 172
    .line 173
    invoke-virtual {v0}, Lp90/cm;->S()Z

    .line 174
    .line 175
    .line 176
    move-result v0

    .line 177
    if-nez v0, :cond_d

    .line 178
    .line 179
    iget-boolean v0, p1, Ll23/j;->W:Z

    .line 180
    .line 181
    if-nez v0, :cond_d

    .line 182
    .line 183
    iget-object v0, v8, Ll21/bm;->G:Ll28/n;

    .line 184
    .line 185
    invoke-interface {v0}, Ll28/n;->B()J

    .line 186
    .line 187
    .line 188
    move-result-wide v0

    .line 189
    iput-wide v0, p1, Ll23/j;->L:J

    .line 190
    .line 191
    iget v0, p1, Ll23/j;->F:I

    .line 192
    .line 193
    iput v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->N:I

    .line 194
    .line 195
    iget-object v4, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B4:Ljava/lang/String;

    .line 196
    .line 197
    iget-object v5, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B5:Ljava/lang/String;

    .line 198
    .line 199
    new-instance v3, Ljava/lang/StringBuilder;

    .line 200
    .line 201
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 202
    .line 203
    .line 204
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 205
    .line 206
    .line 207
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 208
    .line 209
    .line 210
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 211
    .line 212
    .line 213
    move-result-object v1

    .line 214
    new-instance v0, Ll23/g;

    .line 215
    .line 216
    iget v3, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->R:I

    .line 217
    .line 218
    const/4 v2, 0x0

    .line 219
    if-nez v3, :cond_7

    .line 220
    .line 221
    invoke-static {v1}, Lp79/x;->D1(Ljava/lang/CharSequence;)Z

    .line 222
    .line 223
    .line 224
    move-result v3

    .line 225
    if-nez v3, :cond_7

    .line 226
    .line 227
    goto :goto_0

    .line 228
    :catchall_0
    move-exception v0

    .line 229
    goto :goto_2

    .line 230
    :goto_0
    const/4 v2, 0x1

    .line 231
    :cond_7
    invoke-virtual {p0}, Lcom/anthropic/voice/internal/dictation/offline/b;->N()Ll23/h;

    .line 232
    .line 233
    .line 234
    move-result-object v3

    .line 235
    invoke-virtual {v3}, Ll23/h;->B39()I

    .line 236
    .line 237
    .line 238
    move-result v3

    .line 239
    iget-object v4, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->C:Ll23/h;

    .line 240
    .line 241
    iget v4, v4, Ll23/h;->G:I

    .line 242
    .line 243
    iget-object v9, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B6:Ll23/b6;

    .line 244
    .line 245
    const/4 v5, 0x0

    .line 246
    if-eqz v9, :cond_8

    .line 247
    .line 248
    iget v9, v9, Ll23/b6;->B:I

    .line 249
    .line 250
    new-instance v5, Ljava/lang/Integer;

    .line 251
    .line 252
    invoke-direct {v5, v9}, Ljava/lang/Integer;-><init>(I)V

    .line 253
    .line 254
    .line 255
    :cond_8
    invoke-direct/range {v0 .. v5}, Ll23/g;-><init>(Ljava/lang/String;ZIILjava/lang/Integer;)V

    .line 256
    .line 257
    .line 258
    iput-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B3:Ll23/g;

    .line 259
    .line 260
    sget-object v0, Ll23/q;->CH:Ll23/q;

    .line 261
    .line 262
    invoke-virtual {p0, v0}, Lcom/anthropic/voice/internal/dictation/offline/b;->L(Ll23/q;)V

    .line 263
    .line 264
    .line 265
    iget-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->T:Ljava/lang/Long;

    .line 266
    .line 267
    if-eqz v0, :cond_9

    .line 268
    .line 269
    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    .line 270
    .line 271
    .line 272
    move-result-wide v3

    .line 273
    iget-wide v9, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B0:J

    .line 274
    .line 275
    iget-object v0, v8, Ll21/bm;->G:Ll28/n;

    .line 276
    .line 277
    invoke-interface {v0}, Ll28/n;->B()J

    .line 278
    .line 279
    .line 280
    move-result-wide v0

    .line 281
    sub-long/2addr v0, v3

    .line 282
    add-long/2addr v0, v9

    .line 283
    iput-wide v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B0:J

    .line 284
    .line 285
    :cond_9
    iput-object v11, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->T:Ljava/lang/Long;

    .line 286
    .line 287
    iput-object v11, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->W:Ljava/lang/Long;

    .line 288
    .line 289
    iget-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->X:Lp90/cx;

    .line 290
    .line 291
    if-eqz v0, :cond_a

    .line 292
    .line 293
    invoke-virtual {v0, v11}, Lp90/cm;->J(Ljava/util/concurrent/CancellationException;)V

    .line 294
    .line 295
    .line 296
    :cond_a
    iget-object v0, v8, Ll21/bm;->B6:Lp93/d1;

    .line 297
    .line 298
    sget-object v1, Ll21/bp;->CF:Ll21/bp;

    .line 299
    .line 300
    invoke-virtual {v0, v11, v1}, Lp93/d1;->R(Ljava/lang/Object;Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 301
    .line 302
    .line 303
    monitor-exit v7

    .line 304
    iget-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->BN:Ll23/r;

    .line 305
    .line 306
    iget-object v1, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B:Ll21/bk;

    .line 307
    .line 308
    invoke-virtual {v0, v1}, Ll21/bm;->R(Ll21/bk;)J

    .line 309
    .line 310
    .line 311
    iput-object v11, p2, Ll19/h0;->CK:Ljava/lang/Object;

    .line 312
    .line 313
    const/4 v0, 0x4

    .line 314
    iput-byte v0, p2, Ll19/h0;->CJ:B

    .line 315
    .line 316
    new-instance v0, Ld67/z;

    .line 317
    .line 318
    const/4 v1, 0x5

    .line 319
    invoke-direct {v0, p0, p2, v1}, Ld67/z;-><init>(Ljava/lang/Object;Lp58/f;B)V

    .line 320
    .line 321
    .line 322
    invoke-virtual {p0, p1, v0}, Lcom/anthropic/voice/internal/dictation/offline/b;->BB(Ll23/j;Ld67/z;)Ljava/lang/Object;

    .line 323
    .line 324
    .line 325
    move-result-object v0

    .line 326
    if-ne v0, v6, :cond_c

    .line 327
    .line 328
    :cond_b
    return-object v6

    .line 329
    :cond_c
    :goto_1
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    .line 330
    .line 331
    return-object v0

    .line 332
    :cond_d
    :try_start_1
    sget-object v0, Lp51/b2;->B:Lp51/b2;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 333
    .line 334
    monitor-exit v7

    .line 335
    return-object v0

    .line 336
    :goto_2
    monitor-exit v7

    .line 337
    throw v0
.end method

.method public final BB(Ll23/j;Ld67/z;)Ljava/lang/Object;
    .locals 13

    .line 1
    iget-object v4, p2, Ld67/z;->CK:Ljava/lang/Object;

    .line 2
    .line 3
    sget-object v7, Lp59/b;->CF:Lp59/b;

    .line 4
    .line 5
    invoke-static {v4}, Lp51/j;->F(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    iget-byte v0, p2, Ld67/z;->CL:B

    .line 9
    .line 10
    if-eqz v0, :cond_2

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    if-eq v0, v1, :cond_1

    .line 14
    .line 15
    const/4 v1, 0x2

    .line 16
    if-eq v0, v1, :cond_0

    .line 17
    .line 18
    iget-wide v5, p2, Ld67/z;->CJ:J

    .line 19
    .line 20
    iget v4, p2, Ld67/z;->CH:I

    .line 21
    .line 22
    iget-object v3, p2, Ld67/z;->CM:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v3, [B

    .line 25
    .line 26
    iget-object p1, p2, Ld67/z;->CG:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast p1, Ll23/j;

    .line 29
    .line 30
    goto/16 :goto_5

    .line 31
    .line 32
    :cond_0
    iget-object v3, p2, Ld67/z;->CM:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast v3, [B

    .line 35
    .line 36
    iget-object p1, p2, Ld67/z;->CG:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast p1, Ll23/j;

    .line 39
    .line 40
    goto/16 :goto_2

    .line 41
    .line 42
    :cond_1
    iget-object p1, p2, Ld67/z;->CG:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast p1, Ll23/j;

    .line 45
    .line 46
    :cond_2
    :goto_0
    iget-object v4, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->F:Ll28/m;

    .line 47
    .line 48
    monitor-enter v4

    .line 49
    :try_start_0
    iget-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->G:Ll23/q;

    .line 50
    .line 51
    sget-object v1, Ll23/q;->CL:Ll23/q;

    .line 52
    .line 53
    if-eq v0, v1, :cond_10

    .line 54
    .line 55
    iget-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B2:Ll23/j;

    .line 56
    .line 57
    if-ne v0, p1, :cond_10

    .line 58
    .line 59
    iget-boolean v0, p1, Ll23/j;->B7:Z

    .line 60
    .line 61
    if-nez v0, :cond_10

    .line 62
    .line 63
    iget-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B7:Ljava/lang/Integer;

    .line 64
    .line 65
    if-eqz v0, :cond_3

    .line 66
    .line 67
    iget v1, p1, Ll23/j;->D:I

    .line 68
    .line 69
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    const/4 v3, 0x0

    .line 74
    if-lt v1, v0, :cond_3

    .line 75
    .line 76
    goto :goto_1

    .line 77
    :catchall_0
    move-exception v0

    .line 78
    goto/16 :goto_8

    .line 79
    .line 80
    :cond_3
    iget-object v3, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->H:Lp52/s;

    .line 81
    .line 82
    iget v0, p1, Ll23/j;->D:I

    .line 83
    .line 84
    iget v1, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->J:I

    .line 85
    .line 86
    sub-int/2addr v0, v1

    .line 87
    invoke-static {v3, v0}, Lp52/b2;->C4(Ljava/util/List;I)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v3

    .line 91
    check-cast v3, [B
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 92
    .line 93
    :goto_1
    monitor-exit v4

    .line 94
    const/4 v2, 0x0

    .line 95
    if-nez v3, :cond_6

    .line 96
    .line 97
    iget-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B7:Ljava/lang/Integer;

    .line 98
    .line 99
    const/4 v4, 0x1

    .line 100
    if-eqz v0, :cond_5

    .line 101
    .line 102
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 103
    .line 104
    .line 105
    move-result v0

    .line 106
    iget v1, p1, Ll23/j;->D:I

    .line 107
    .line 108
    if-lt v1, v0, :cond_5

    .line 109
    .line 110
    iput-boolean v4, p1, Ll23/j;->J:Z

    .line 111
    .line 112
    iget-object v3, p1, Ll23/j;->C:Ll22/x;

    .line 113
    .line 114
    iget v0, p1, Ll23/j;->B:I

    .line 115
    .line 116
    if-ne v0, v4, :cond_4

    .line 117
    .line 118
    iget-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->C:Ll23/h;

    .line 119
    .line 120
    iget-wide v0, v0, Ll23/h;->F:J

    .line 121
    .line 122
    const-wide/16 v4, 0x0

    .line 123
    .line 124
    cmp-long v0, v0, v4

    .line 125
    .line 126
    if-lez v0, :cond_4

    .line 127
    .line 128
    const/4 v2, 0x1

    .line 129
    :cond_4
    invoke-virtual {v3, v2}, Ll22/x;->J(Z)Z

    .line 130
    .line 131
    .line 132
    iget-object p0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->BN:Ll23/r;

    .line 133
    .line 134
    iget-object v0, p0, Ll21/bm;->G:Ll28/n;

    .line 135
    .line 136
    invoke-interface {v0}, Ll28/n;->B()J

    .line 137
    .line 138
    .line 139
    move-result-wide v0

    .line 140
    new-instance v2, Ljava/lang/Long;

    .line 141
    .line 142
    invoke-direct {v2, v0, v1}, Ljava/lang/Long;-><init>(J)V

    .line 143
    .line 144
    .line 145
    iput-object v2, p1, Ll23/j;->T:Ljava/lang/Long;

    .line 146
    .line 147
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    .line 148
    .line 149
    return-object v0

    .line 150
    :cond_5
    iget-wide v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B9:J

    .line 151
    .line 152
    iput-object p1, p2, Ld67/z;->CG:Ljava/lang/Object;

    .line 153
    .line 154
    iput-object v2, p2, Ld67/z;->CM:Ljava/lang/Object;

    .line 155
    .line 156
    iput-byte v4, p2, Ld67/z;->CL:B

    .line 157
    .line 158
    invoke-static {v0, v1, p2}, Lp90/b9;->V(JLp58/f;)Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    if-ne v0, v7, :cond_2

    .line 163
    .line 164
    goto/16 :goto_4

    .line 165
    .line 166
    :cond_6
    iput-object p1, p2, Ld67/z;->CG:Ljava/lang/Object;

    .line 167
    .line 168
    iput-object v3, p2, Ld67/z;->CM:Ljava/lang/Object;

    .line 169
    .line 170
    const/4 v0, 0x2

    .line 171
    iput-byte v0, p2, Ld67/z;->CL:B

    .line 172
    .line 173
    new-instance v0, Lk88/db;

    .line 174
    .line 175
    const/16 v1, 0x19

    .line 176
    .line 177
    invoke-direct {v0, p0, v2, p2, v1}, Lk88/db;-><init>(Ljava/lang/Object;ZLp58/f;B)V

    .line 178
    .line 179
    .line 180
    invoke-virtual {p0, p1, v0}, Lcom/anthropic/voice/internal/dictation/offline/b;->D(Ll23/j;Lk88/db;)Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    move-result-object v4

    .line 184
    if-eq v4, v7, :cond_b

    .line 185
    .line 186
    :goto_2
    check-cast v4, Ljava/lang/Boolean;

    .line 187
    .line 188
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 189
    .line 190
    .line 191
    move-result v0

    .line 192
    if-nez v0, :cond_7

    .line 193
    .line 194
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    .line 195
    .line 196
    return-object v0

    .line 197
    :cond_7
    iget v4, p1, Ll23/j;->D:I

    .line 198
    .line 199
    iget v0, p1, Ll23/j;->P:I

    .line 200
    .line 201
    sub-int/2addr v4, v0

    .line 202
    iget-wide v9, p1, Ll23/j;->L:J

    .line 203
    .line 204
    iget-wide v11, p1, Ll23/j;->M:J

    .line 205
    .line 206
    iget-object v8, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->F:Ll28/m;

    .line 207
    .line 208
    monitor-enter v8

    .line 209
    :try_start_1
    iget v0, p1, Ll23/j;->B:I

    .line 210
    .line 211
    iget-object v1, p1, Ll23/j;->BB:Lcom/anthropic/voice/internal/dictation/offline/b;

    .line 212
    .line 213
    const/4 v2, 0x1

    .line 214
    if-ne v0, v2, :cond_8

    .line 215
    .line 216
    iget-object v0, v1, Lcom/anthropic/voice/internal/dictation/offline/b;->C:Ll23/h;

    .line 217
    .line 218
    iget-wide v0, v0, Ll23/h;->D:J

    .line 219
    .line 220
    const-wide/16 v5, 0x2710

    .line 221
    .line 222
    invoke-static {v0, v1, v5, v6}, Ljava/lang/Math;->max(JJ)J

    .line 223
    .line 224
    .line 225
    move-result-wide v5

    .line 226
    goto :goto_3

    .line 227
    :cond_8
    iget-object v5, v1, Lcom/anthropic/voice/internal/dictation/offline/b;->BB:Ll23/h;

    .line 228
    .line 229
    iget-object v0, p1, Ll23/j;->N:Ljava/lang/Integer;

    .line 230
    .line 231
    const/4 v1, 0x0

    .line 232
    if-eqz v0, :cond_9

    .line 233
    .line 234
    const/4 v1, 0x1

    .line 235
    :cond_9
    iget-wide v5, v5, Ll23/h;->D:J

    .line 236
    .line 237
    if-nez v1, :cond_a

    .line 238
    .line 239
    const-wide/16 v0, 0x3e8

    .line 240
    .line 241
    invoke-static {v5, v6, v0, v1}, Ljava/lang/Math;->min(JJ)J

    .line 242
    .line 243
    .line 244
    move-result-wide v5
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 245
    :cond_a
    :goto_3
    monitor-exit v8

    .line 246
    sub-long/2addr v11, v5

    .line 247
    invoke-virtual {p1, v4}, Ll23/j;->C(I)J

    .line 248
    .line 249
    .line 250
    move-result-wide v0

    .line 251
    sub-long/2addr v11, v0

    .line 252
    invoke-static {v9, v10, v11, v12}, Ljava/lang/Math;->max(JJ)J

    .line 253
    .line 254
    .line 255
    move-result-wide v0

    .line 256
    iput-wide v0, p1, Ll23/j;->L:J

    .line 257
    .line 258
    iget-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->BN:Ll23/r;

    .line 259
    .line 260
    iget-object v0, v0, Ll21/bm;->G:Ll28/n;

    .line 261
    .line 262
    invoke-interface {v0}, Ll28/n;->B()J

    .line 263
    .line 264
    .line 265
    move-result-wide v0

    .line 266
    iget-wide v5, p1, Ll23/j;->L:J

    .line 267
    .line 268
    invoke-virtual {p1, v4}, Ll23/j;->C(I)J

    .line 269
    .line 270
    .line 271
    move-result-wide v8

    .line 272
    add-long/2addr v5, v8

    .line 273
    cmp-long v2, v0, v5

    .line 274
    .line 275
    if-gez v2, :cond_c

    .line 276
    .line 277
    sub-long v0, v5, v0

    .line 278
    .line 279
    iput-object p1, p2, Ld67/z;->CG:Ljava/lang/Object;

    .line 280
    .line 281
    iput-object v3, p2, Ld67/z;->CM:Ljava/lang/Object;

    .line 282
    .line 283
    iput v4, p2, Ld67/z;->CH:I

    .line 284
    .line 285
    iput-wide v5, p2, Ld67/z;->CJ:J

    .line 286
    .line 287
    const/4 v2, 0x3

    .line 288
    iput-byte v2, p2, Ld67/z;->CL:B

    .line 289
    .line 290
    invoke-static {v0, v1, p2}, Lp90/b9;->V(JLp58/f;)Ljava/lang/Object;

    .line 291
    .line 292
    .line 293
    move-result-object v0

    .line 294
    if-ne v0, v7, :cond_c

    .line 295
    .line 296
    :cond_b
    :goto_4
    return-object v7

    .line 297
    :cond_c
    :goto_5
    iget-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->BN:Ll23/r;

    .line 298
    .line 299
    iget-object v0, v0, Ll21/bm;->G:Ll28/n;

    .line 300
    .line 301
    invoke-interface {v0}, Ll28/n;->B()J

    .line 302
    .line 303
    .line 304
    move-result-wide v8

    .line 305
    sub-long v0, v8, v5

    .line 306
    .line 307
    long-to-double v0, v0

    .line 308
    iget-wide v5, p1, Ll23/j;->K:D

    .line 309
    .line 310
    const-wide v10, 0x408f400000000000L    # 1000.0

    .line 311
    .line 312
    .line 313
    .line 314
    .line 315
    div-double v5, v10, v5

    .line 316
    .line 317
    cmpl-double v0, v0, v5

    .line 318
    .line 319
    if-lez v0, :cond_d

    .line 320
    .line 321
    invoke-virtual {p1, v4}, Ll23/j;->C(I)J

    .line 322
    .line 323
    .line 324
    move-result-wide v0

    .line 325
    sub-long v0, v8, v0

    .line 326
    .line 327
    iput-wide v0, p1, Ll23/j;->L:J

    .line 328
    .line 329
    :cond_d
    iget-object v4, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->F:Ll28/m;

    .line 330
    .line 331
    monitor-enter v4

    .line 332
    :try_start_2
    iget-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->G:Ll23/q;

    .line 333
    .line 334
    sget-object v1, Ll23/q;->CL:Ll23/q;

    .line 335
    .line 336
    if-eq v0, v1, :cond_f

    .line 337
    .line 338
    iget-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B2:Ll23/j;

    .line 339
    .line 340
    if-ne v0, p1, :cond_f

    .line 341
    .line 342
    iget-boolean v0, p1, Ll23/j;->B7:Z

    .line 343
    .line 344
    if-nez v0, :cond_f

    .line 345
    .line 346
    iget-object v0, p1, Ll23/j;->C:Ll22/x;

    .line 347
    .line 348
    invoke-virtual {v0, v3}, Ll22/x;->K([B)Z

    .line 349
    .line 350
    .line 351
    iget v0, p1, Ll23/j;->D:I

    .line 352
    .line 353
    add-int/lit8 v0, v0, 0x1

    .line 354
    .line 355
    iput v0, p1, Ll23/j;->D:I

    .line 356
    .line 357
    iput v0, p1, Ll23/j;->G:I

    .line 358
    .line 359
    iget-wide v0, p1, Ll23/j;->K:D

    .line 360
    .line 361
    const-wide/high16 v2, 0x3ff0000000000000L    # 1.0

    .line 362
    .line 363
    cmpl-double v0, v0, v2

    .line 364
    .line 365
    if-lez v0, :cond_e

    .line 366
    .line 367
    iget-wide v0, p1, Ll23/j;->M:J

    .line 368
    .line 369
    invoke-static {v0, v1, v8, v9}, Ljava/lang/Math;->max(JJ)J

    .line 370
    .line 371
    .line 372
    move-result-wide v0

    .line 373
    iget-wide v2, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B9:J

    .line 374
    .line 375
    add-long/2addr v0, v2

    .line 376
    iput-wide v0, p1, Ll23/j;->M:J
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 377
    .line 378
    goto :goto_6

    .line 379
    :catchall_1
    move-exception v0

    .line 380
    goto :goto_7

    .line 381
    :cond_e
    :goto_6
    monitor-exit v4

    .line 382
    goto/16 :goto_0

    .line 383
    .line 384
    :cond_f
    :try_start_3
    sget-object v0, Lp51/b2;->B:Lp51/b2;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 385
    .line 386
    monitor-exit v4

    .line 387
    return-object v0

    .line 388
    :goto_7
    monitor-exit v4

    .line 389
    throw v0

    .line 390
    :catchall_2
    move-exception v0

    .line 391
    monitor-exit v8

    .line 392
    throw v0

    .line 393
    :cond_10
    :try_start_4
    sget-object v0, Lp51/b2;->B:Lp51/b2;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 394
    .line 395
    monitor-exit v4

    .line 396
    return-object v0

    .line 397
    :goto_8
    monitor-exit v4

    .line 398
    throw v0
.end method

.method public final BC(Ll23/j;Ll21/c1;)Ll21/c1;
    .locals 5

    iget-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->G:Ll23/q;

    sget-object v1, Ll23/q;->CL:Ll23/q;

    if-ne v0, v1, :cond_2

    iget-boolean v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->BH:Z

    if-nez v0, :cond_1

    iget-boolean p0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->BJ:Z

    if-nez p0, :cond_1

    instance-of v0, p2, Ll21/bz;

    if-eqz v0, :cond_0

    new-instance v0, Ll21/bx;

    check-cast p2, Ll21/bz;

    iget-wide v1, p2, Ll21/bz;->JX:J

    invoke-direct {v0, v1, v2}, Ll21/bx;-><init>(J)V

    return-object v0

    :cond_0
    return-object p2

    :cond_1
    new-instance v0, Ll21/bz;

    check-cast p2, Ll21/bv;

    invoke-interface {p2}, Ll21/bv;->MX()J

    move-result-wide v1

    invoke-direct {v0, v1, v2}, Ll21/bz;-><init>(J)V

    return-object v0

    :cond_2
    instance-of v0, p2, Ll21/bz;

    const/4 v4, 0x1

    if-eqz v0, :cond_3

    iget-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B:Ll21/bk;

    iput-boolean v4, v0, Ll21/bk;->KN:Z

    :cond_3
    instance-of v3, p2, Ll21/bx;

    if-eqz v3, :cond_4

    iget-boolean v0, p1, Ll23/j;->Z:Z

    if-nez v0, :cond_4

    iget-boolean v0, p1, Ll23/j;->B0:Z

    if-nez v0, :cond_4

    iget-boolean v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->BK:Z

    if-nez v0, :cond_4

    const-string v0, "finished"

    invoke-virtual {p0, v0}, Lcom/anthropic/voice/internal/dictation/offline/b;->J(Ljava/lang/String;)V

    return-object p2

    :cond_4
    if-eqz v3, :cond_5

    new-instance v0, Ll21/bz;

    check-cast p2, Ll21/bx;

    iget-wide v1, p2, Ll21/bx;->B:J

    invoke-direct {v0, v1, v2}, Ll21/bz;-><init>(J)V

    iget-object v1, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B:Ll21/bk;

    iput-boolean v4, v1, Ll21/bk;->KN:Z

    move-object p2, v0

    :cond_5
    const-string v0, "wait failed"

    invoke-virtual {p0, p1, v0}, Lcom/anthropic/voice/internal/dictation/offline/b;->P(Ll23/j;Ljava/lang/String;)V

    iget-object v3, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->F:Ll28/m;

    monitor-enter v3

    :try_start_0
    iget v0, p1, Ll23/j;->B:I

    if-ne v0, v4, :cond_7

    iget-object p1, p1, Ll23/j;->C:Ll22/x;

    iget-boolean v0, p1, Ll22/x;->B1:Z

    const/4 v1, 0x0

    if-eqz v0, :cond_6

    iget v1, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->P:I

    :cond_6
    iput v1, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->R:I

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_7
    iget-boolean p1, p1, Ll23/j;->V:Z

    if-eqz p1, :cond_8

    iget-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B3:Ll23/g;

    if-eqz v0, :cond_8

    iget-boolean v0, v0, Ll23/g;->M:Z

    if-ne v0, v4, :cond_8

    iget v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->P:I

    iput v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->R:I

    const/4 v0, 0x0

    iput-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B3:Ll23/g;

    iput-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B6:Ll23/b6;

    :cond_8
    :goto_0
    iget v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->R:I

    invoke-virtual {p0, v0}, Lcom/anthropic/voice/internal/dictation/offline/b;->BH(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v3

    invoke-virtual {p0}, Lcom/anthropic/voice/internal/dictation/offline/b;->Q()V

    return-object p2

    :goto_1
    monitor-exit v3

    throw v0
.end method

.method public final BD(ILj81/m5;)Ljava/lang/Object;
    .locals 6

    iget-object v0, p2, Lj81/m5;->CH:Ljava/lang/Object;

    sget-object v3, Lp59/b;->CF:Lp59/b;

    invoke-static {v0}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p2, Lj81/m5;->CJ:Z

    if-eqz v0, :cond_0

    iget p1, p2, Lj81/m5;->CG:I

    goto :goto_0

    :cond_0
    iput p1, p2, Lj81/m5;->CG:I

    const/4 v0, 0x1

    iput-boolean v0, p2, Lj81/m5;->CJ:Z

    const-wide/16 v0, 0xbb8

    invoke-static {v0, v1, p2}, Lp90/b9;->V(JLp58/f;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v3, :cond_1

    return-object v3

    :cond_1
    :goto_0
    iget-object v3, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->F:Ll28/m;

    iget-object v5, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->BN:Ll23/r;

    monitor-enter v3

    :try_start_0
    iget-object v4, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->W:Ljava/lang/Long;

    iget v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->V:I

    if-ne v0, p1, :cond_2

    if-eqz v4, :cond_2

    iget-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->G:Ll23/q;

    sget-object v1, Ll23/q;->CG:Ll23/q;

    if-ne v0, v1, :cond_2

    iget-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->T:Ljava/lang/Long;

    if-nez v0, :cond_2

    iget-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B:Ll21/bk;

    invoke-virtual {v0}, Ll21/bk;->H3()Z

    move-result v0

    if-nez v0, :cond_2

    iget-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B:Ll21/bk;

    iget-boolean v0, v0, Ll21/bk;->KL:Z

    if-nez v0, :cond_2

    iput-object v4, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->T:Ljava/lang/Long;

    iget-object v0, v5, Ll21/bm;->B6:Lp93/d1;

    sget-object v1, Ll21/bp;->CH:Ll21/bp;

    const/4 v2, 0x0

    invoke-virtual {v0, v2, v1}, Lp93/d1;->R(Ljava/lang/Object;Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v3

    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_2
    :try_start_1
    sget-object v0, Lp51/b2;->B:Lp51/b2;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit v3

    return-object v0

    :goto_1
    monitor-exit v3

    throw v0
.end method

.method public final BF()V
    .locals 20

    move-object/from16 v1, p0

    iget-object v2, v1, Lcom/anthropic/voice/internal/dictation/offline/b;->C:Ll23/h;

    const-wide/16 v3, 0x0

    move-wide v5, v3

    move-wide v7, v3

    move-wide v9, v3

    move-wide v11, v3

    const/4 v13, 0x0

    move-wide v14, v3

    const-wide/16 v16, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x3ffb

    invoke-static/range {v2 .. v19}, Ll23/h;->B38(Ll23/h;JDJJJIJJLjava/lang/Long;I)Ll23/h;

    move-result-object v0

    iput-object v0, v1, Lcom/anthropic/voice/internal/dictation/offline/b;->BB:Ll23/h;

    return-void
.end method

.method public final BG(Ll21/bs;)Lp51/k;
    .locals 8

    iget-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B:Ll21/bk;

    iget-object v0, v0, Ll21/bk;->JX:Lp90/cx;

    const/4 v7, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0, v7}, Lp90/cm;->J(Ljava/util/concurrent/CancellationException;)V

    :cond_0
    iget-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->BN:Ll23/r;

    iget-object v1, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B:Ll21/bk;

    iget-object v1, v1, Ll21/bk;->K0:Ll15/w;

    if-eqz v1, :cond_1

    new-instance v2, Ll21/c;

    invoke-direct {v2, v1}, Ll21/c;-><init>(Ll15/w;)V

    invoke-virtual {v0, v2}, Ll21/bm;->N(Lp69/b;)V

    :cond_1
    iget-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->BN:Ll23/r;

    iget-object v1, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B:Ll21/bk;

    invoke-virtual {v0, v1}, Ll21/bm;->R(Ll21/bk;)J

    iget-object v4, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->F:Ll28/m;

    iget-object v3, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->BN:Ll23/r;

    monitor-enter v4

    :try_start_0
    iget-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B7:Ljava/lang/Integer;

    if-nez v0, :cond_2

    iget v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->K:I

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B7:Ljava/lang/Integer;

    iget-object v0, v3, Ll21/bm;->G:Ll28/n;

    invoke-interface {v0}, Ll28/n;->B()J

    move-result-wide v0

    iput-wide v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->BF:J

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_2

    :cond_2
    :goto_0
    sget-object v5, Ll21/bq;->CH:Ll21/bq;

    invoke-static {p1, v5}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-virtual {p0}, Lcom/anthropic/voice/internal/dictation/offline/b;->V()Z

    move-result v0

    if-eqz v0, :cond_4

    iget-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B2:Ll23/j;

    const/4 v1, 0x0

    if-eqz v0, :cond_3

    iget-object v0, v0, Ll23/j;->C:Ll22/x;

    iget-boolean v0, v0, Ll22/x;->B1:Z

    const/4 v2, 0x1

    if-ne v0, v2, :cond_3

    iget v1, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->P:I

    :cond_3
    iput v1, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->R:I

    sget-object v0, Ll23/q;->CG:Ll23/q;

    invoke-virtual {p0, v0}, Lcom/anthropic/voice/internal/dictation/offline/b;->L(Ll23/q;)V

    :cond_4
    iget-object v6, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B2:Ll23/j;

    iget-object v3, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->G:Ll23/q;

    invoke-static {p1, v5}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_6

    sget-object v0, Ll23/q;->CF:Ll23/q;

    if-eq v3, v0, :cond_5

    sget-object v0, Ll23/q;->CJ:Ll23/q;

    if-ne v3, v0, :cond_6

    :cond_5
    sget-object v0, Ll23/q;->CL:Ll23/q;

    invoke-virtual {p0, v0}, Lcom/anthropic/voice/internal/dictation/offline/b;->L(Ll23/q;)V

    goto :goto_1

    :cond_6
    instance-of v0, p1, Ll21/br;

    if-eqz v0, :cond_7

    sget-object v0, Ll23/q;->CF:Ll23/q;

    if-ne v3, v0, :cond_7

    sget-object v0, Ll23/q;->CJ:Ll23/q;

    invoke-virtual {p0, v0}, Lcom/anthropic/voice/internal/dictation/offline/b;->L(Ll23/q;)V

    goto :goto_1

    :cond_7
    instance-of p1, p1, Ll21/br;

    if-eqz p1, :cond_8

    sget-object v0, Ll23/q;->CH:Ll23/q;

    if-ne v3, v0, :cond_8

    sget-object v0, Ll23/q;->CK:Ll23/q;

    invoke-virtual {p0, v0}, Lcom/anthropic/voice/internal/dictation/offline/b;->L(Ll23/q;)V

    :cond_8
    :goto_1
    new-instance v5, Lp51/k;

    invoke-direct {v5, v6, v3}, Lp51/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v4

    iget-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B:Ll21/bk;

    iget-object v1, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->BN:Ll23/r;

    iget-object v1, v1, Ll21/bm;->B5:Ll21/bk;

    if-ne v0, v1, :cond_9

    iget-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->BN:Ll23/r;

    iget-object v0, v0, Ll21/bm;->B6:Lp93/d1;

    invoke-virtual {v0}, Lp93/d1;->getValue()Ljava/lang/Object;

    move-result-object v0

    sget-object v1, Ll21/bp;->CF:Ll21/bp;

    if-eq v0, v1, :cond_9

    iget-object p0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->BN:Ll23/r;

    iget-object v0, p0, Ll21/bm;->B6:Lp93/d1;

    invoke-virtual {v0, v7, v1}, Lp93/d1;->R(Ljava/lang/Object;Ljava/lang/Object;)Z

    :cond_9
    return-object v5

    :goto_2
    monitor-exit v4

    throw v0
.end method

.method public final BH(I)V
    .locals 2

    :goto_0
    iget v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->J:I

    if-ge v0, p1, :cond_0

    iget-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->H:Lp52/s;

    invoke-virtual {v0}, Lp52/s;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_0

    invoke-virtual {v0}, Lp52/s;->removeFirst()Ljava/lang/Object;

    iget v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->J:I

    add-int/lit8 v0, v0, 0x1

    iput v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->J:I

    goto :goto_0

    :cond_0
    return-void
.end method

.method public final C(Ll23/j;JJLf81/bw;)Ljava/lang/Object;
    .locals 11

    move-object/from16 v8, p6

    iget-object v3, v8, Lf81/bw;->CJ:Ljava/lang/Object;

    sget-object v10, Lp59/b;->CF:Lp59/b;

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-byte v0, v8, Lf81/bw;->CK:B

    const/4 v1, 0x1

    if-eqz v0, :cond_1

    iget-wide p4, v8, Lf81/bw;->CH:J

    if-eq v0, v1, :cond_0

    iget-object p1, v8, Lf81/bw;->CL:Ljava/lang/Object;

    check-cast p1, Ll23/j;

    goto :goto_1

    :cond_0
    iget-wide p2, v8, Lf81/bw;->CG:J

    iget-object p1, v8, Lf81/bw;->CL:Ljava/lang/Object;

    check-cast p1, Ll23/j;

    goto :goto_0

    :cond_1
    if-nez p1, :cond_2

    sget-object v0, Ll21/bw;->CH:Ll21/bw;

    return-object v0

    :cond_2
    iget-object v9, p1, Ll23/j;->C:Ll22/x;

    new-instance v0, Ll19/m3;

    iget-object v2, p1, Ll23/j;->B1:Lp90/b0;

    const-string v4, ""

    const-string v5, "188ca8aeb99c"

    const/4 v3, 0x0

    const/4 v6, 0x0

    const/16 v7, 0xe

    invoke-direct/range {v0 .. v7}, Ll19/m3;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    iput-object p1, v8, Lf81/bw;->CL:Ljava/lang/Object;

    iput-wide p2, v8, Lf81/bw;->CG:J

    iput-wide p4, v8, Lf81/bw;->CH:J

    iput-byte v1, v8, Lf81/bw;->CK:B

    new-instance v1, Lf81/bw;

    const/4 v2, 0x4

    invoke-direct {v1, v9, v8, v2}, Lf81/bw;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {v9, p2, p3, v0, v1}, Ll22/x;->L(JLp69/g;Lf81/bw;)Ljava/lang/Object;

    move-result-object v3

    if-eq v3, v10, :cond_3

    :goto_0
    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    const/4 v3, 0x0

    if-eqz v0, :cond_5

    iget-object v0, p1, Ll23/j;->B1:Lp90/b0;

    iput-object p1, v8, Lf81/bw;->CL:Ljava/lang/Object;

    iput-wide p2, v8, Lf81/bw;->CG:J

    iput-wide p4, v8, Lf81/bw;->CH:J

    const/4 v1, 0x2

    iput-byte v1, v8, Lf81/bw;->CK:B

    invoke-virtual {v0, v8}, Lp90/cm;->V(Lp58/f;)Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v10, :cond_4

    :cond_3
    return-object v10

    :cond_4
    :goto_1
    check-cast v3, Ljava/lang/Throwable;

    :cond_5
    iget-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->BN:Ll23/r;

    iget-object v0, v0, Ll21/bm;->G:Ll28/n;

    invoke-interface {v0}, Ll28/n;->B()J

    move-result-wide v5

    sub-long/2addr v5, p4

    iget-object v0, p1, Ll23/j;->B1:Lp90/b0;

    invoke-virtual {v0}, Lp90/cm;->S()Z

    move-result v0

    if-nez v0, :cond_6

    new-instance v4, Ll21/bt;

    invoke-direct {v4, v5, v6}, Ll21/bt;-><init>(J)V

    goto :goto_2

    :cond_6
    if-eqz v3, :cond_7

    new-instance v4, Ll21/bz;

    invoke-direct {v4, v5, v6}, Ll21/bz;-><init>(J)V

    goto :goto_2

    :cond_7
    new-instance v4, Ll21/bx;

    invoke-direct {v4, v5, v6}, Ll21/bx;-><init>(J)V

    :goto_2
    iget v0, p1, Ll23/j;->B:I

    const/4 v1, 0x1

    if-ne v0, v1, :cond_8

    if-eqz v3, :cond_8

    invoke-static {v3}, Lj77/f6;->BZ(Ljava/lang/Throwable;)Z

    move-result v0

    if-ne v0, v1, :cond_8

    iget-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B:Ll21/bk;

    iput-boolean v1, v0, Ll21/bk;->KN:Z

    const-string v0, "refused"

    invoke-virtual {p0, v0}, Lcom/anthropic/voice/internal/dictation/offline/b;->J(Ljava/lang/String;)V

    new-instance v0, Ll21/bz;

    invoke-direct {v0, v5, v6, v3}, Ll21/bz;-><init>(JLjava/lang/Throwable;)V

    return-object v0

    :cond_8
    invoke-virtual {p0, p1, v4}, Lcom/anthropic/voice/internal/dictation/offline/b;->BC(Ll23/j;Ll21/c1;)Ll21/c1;

    move-result-object v0

    return-object v0
.end method

.method public final D(Ll23/j;Lk88/db;)Ljava/lang/Object;
    .locals 4

    iget-object v0, p2, Lk88/db;->CG:Ljava/lang/Object;

    sget-object v1, Lp59/b;->CF:Lp59/b;

    iget-boolean v2, p2, Lk88/db;->CH:Z

    const/4 v3, 0x0

    if-eqz v2, :cond_0

    iget-object p0, p2, Lk88/db;->CJ:Ljava/lang/Object;

    move-object p1, p0

    check-cast p1, Ll23/j;

    :try_start_0
    invoke-static {v0}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p0

    goto :goto_1

    :cond_0
    invoke-static {v0}, Lp51/j;->F(Ljava/lang/Object;)V

    :try_start_1
    iput-object p1, p2, Lk88/db;->CJ:Ljava/lang/Object;

    const/4 v0, 0x1

    iput-boolean v0, p2, Lk88/db;->CH:Z

    new-instance v0, Lk01/t;

    const/16 v2, 0x11

    invoke-direct {v0, p0, p2, v2}, Lk01/t;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {p0, p1, v0}, Lcom/anthropic/voice/internal/dictation/offline/b;->F(Ll23/j;Lk01/t;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v1, :cond_1

    return-object v1

    :cond_1
    :goto_0
    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    iput-boolean v3, p1, Ll23/j;->R:Z

    return-object v0

    :goto_1
    iput-boolean v3, p1, Ll23/j;->R:Z

    throw p0
.end method

.method public final F(Ll23/j;Lk01/t;)Ljava/lang/Object;
    .locals 6

    iget-object v0, p2, Lk01/t;->CG:Ljava/lang/Object;

    sget-object v5, Lp59/b;->CF:Lp59/b;

    invoke-static {v0}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p2, Lk01/t;->CH:Z

    const/4 v3, 0x0

    if-eqz v0, :cond_0

    iget-object v3, p2, Lk01/t;->CK:Ljava/lang/Object;

    check-cast v3, Ljava/lang/Long;

    iget-object p1, p2, Lk01/t;->CJ:Ljava/lang/Object;

    check-cast p1, Ll23/j;

    goto :goto_3

    :cond_0
    iget-object v4, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->F:Ll28/m;

    monitor-enter v4

    :try_start_0
    invoke-virtual {p0, p1}, Lcom/anthropic/voice/internal/dictation/offline/b;->S(Ll23/j;)Z

    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    monitor-exit v4

    if-eqz v0, :cond_6

    const/4 v2, 0x1

    iput-boolean v2, p1, Ll23/j;->R:Z

    if-nez v3, :cond_2

    iget-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->BN:Ll23/r;

    iget-object v0, v0, Ll21/bm;->G:Ll28/n;

    invoke-interface {v0}, Ll28/n;->B()J

    move-result-wide v0

    new-instance v3, Ljava/lang/Long;

    invoke-direct {v3, v0, v1}, Ljava/lang/Long;-><init>(J)V

    iget-object v4, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->F:Ll28/m;

    monitor-enter v4

    :try_start_1
    iget-object v0, p1, Ll23/j;->N:Ljava/lang/Integer;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    move-result v0

    iget v1, p1, Ll23/j;->G:I

    sub-int/2addr v1, v0

    new-instance v0, Ljava/lang/Integer;

    invoke-direct {v0, v1}, Ljava/lang/Integer;-><init>(I)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_1
    :goto_0
    monitor-exit v4

    goto :goto_2

    :goto_1
    monitor-exit v4

    throw v0

    :cond_2
    :goto_2
    iget-wide v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B9:J

    iput-object p1, p2, Lk01/t;->CJ:Ljava/lang/Object;

    iput-object v3, p2, Lk01/t;->CK:Ljava/lang/Object;

    iput-boolean v2, p2, Lk01/t;->CH:Z

    invoke-static {v0, v1, p2}, Lp90/b9;->V(JLp58/f;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v5, :cond_3

    return-object v5

    :cond_3
    :goto_3
    iget-object v4, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->F:Ll28/m;

    monitor-enter v4

    :try_start_2
    iget-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->G:Ll23/q;

    sget-object v1, Ll23/q;->CL:Ll23/q;

    if-eq v0, v1, :cond_4

    iget-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B2:Ll23/j;

    if-ne v0, p1, :cond_4

    iget-boolean v0, p1, Ll23/j;->B7:Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    const/4 v1, 0x0

    if-eqz v0, :cond_5

    goto :goto_4

    :catchall_1
    move-exception v0

    goto :goto_5

    :cond_4
    :goto_4
    const/4 v1, 0x1

    :cond_5
    monitor-exit v4

    if-eqz v1, :cond_0

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object v0

    :goto_5
    monitor-exit v4

    throw v0

    :cond_6
    if-eqz v3, :cond_7

    iget-object p0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->BN:Ll23/r;

    iget-object v0, p0, Ll21/bm;->G:Ll28/n;

    invoke-interface {v0}, Ll28/n;->B()J

    move-result-wide v0

    iget v2, p1, Ll23/j;->D:I

    iget v3, p1, Ll23/j;->P:I

    sub-int/2addr v2, v3

    invoke-virtual {p1, v2}, Ll23/j;->C(I)J

    move-result-wide v2

    sub-long/2addr v0, v2

    iput-wide v0, p1, Ll23/j;->L:J

    const/4 v0, 0x0

    iput-boolean v0, p1, Ll23/j;->R:Z

    :cond_7
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    return-object v0

    :catchall_2
    move-exception v0

    monitor-exit v4

    throw v0
.end method

.method public final G(Ll23/j;Ll19/px;)Ljava/io/Serializable;
    .locals 4

    iget-object v0, p2, Ll19/px;->CG:Ljava/lang/Object;

    iget-boolean v1, p2, Ll19/px;->CH:Z

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    :try_start_0
    invoke-static {v0}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object v2

    :cond_0
    invoke-static {v0}, Lp51/j;->F(Ljava/lang/Object;)V

    :try_start_1
    iget-object v0, p1, Ll23/j;->C:Ll22/x;

    iget-object v3, v0, Ll22/x;->N:Lp93/b3;

    new-instance v0, Lk73/fw;

    const/16 v1, 0x12

    invoke-direct {v0, p0, p1, v1}, Lk73/fw;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    const/4 v1, 0x1

    iput-boolean v1, p2, Ll19/px;->CH:Z

    invoke-virtual {v3, v0, p2}, Lp93/b3;->B(Lp93/q;Lp58/f;)Ljava/lang/Object;

    move-result-object v0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    sget-object v1, Lp59/b;->CF:Lp59/b;

    if-ne v0, v1, :cond_1

    return-object v1

    :cond_1
    return-object v2

    :catch_0
    move-exception v0

    instance-of v1, v0, Ljava/util/concurrent/CancellationException;

    if-nez v1, :cond_2

    return-object v0

    :cond_2
    throw v0
.end method

.method public final J(Ljava/lang/String;)V
    .locals 3

    iget-object v2, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->F:Ll28/m;

    monitor-enter v2

    :try_start_0
    iget-boolean v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->L:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->G:Ll23/q;

    sget-object v1, Ll23/q;->CL:Ll23/q;

    if-ne v0, v1, :cond_1

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_0
    :goto_0
    iget-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->H:Lp52/s;

    invoke-virtual {v0}, Lp52/s;->isEmpty()Z

    :cond_1
    iget-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->H:Lp52/s;

    invoke-virtual {v0}, Lp52/s;->clear()V

    iget v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->K:I

    iput v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->J:I

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->L:Z

    iget-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->G:Ll23/q;

    sget-object v1, Ll23/q;->CL:Ll23/q;

    if-eq v0, v1, :cond_2

    invoke-virtual {p0, v1}, Lcom/anthropic/voice/internal/dictation/offline/b;->L(Ll23/q;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_2
    monitor-exit v2

    return-void

    :goto_1
    monitor-exit v2

    throw v0
.end method

.method public final K(Ll23/j;Z)Z
    .locals 11

    iget-object v0, p1, Ll23/j;->B2:Lp90/cx;

    const/4 v10, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0, v10}, Lp90/cm;->J(Ljava/util/concurrent/CancellationException;)V

    :cond_0
    iget-object v0, p1, Ll23/j;->C:Ll22/x;

    new-instance v1, Lcom/anthropic/voice/internal/dictation/offline/SocketGivenUp;

    const-string v2, "dropped"

    invoke-direct {v1, v2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Ll22/x;->G(Ljava/lang/Exception;)V

    iget-object v6, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->F:Ll28/m;

    iget-object v3, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->BN:Ll23/r;

    monitor-enter v6

    :try_start_0
    iget-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->G:Ll23/q;

    sget-object v1, Ll23/q;->CL:Ll23/q;

    const/4 v7, 0x1

    if-eq v0, v1, :cond_d

    iget-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B3:Ll23/g;

    if-eqz v0, :cond_1

    iget-boolean v1, v0, Ll23/g;->L:Z

    if-eqz v1, :cond_1

    iget-boolean v0, v0, Ll23/g;->M:Z

    if-eqz v0, :cond_1

    iput-boolean v7, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->BK:Z

    goto :goto_0

    :catchall_0
    move-exception v0

    goto/16 :goto_3

    :cond_1
    :goto_0
    iget v0, p1, Ll23/j;->B:I

    if-ne v0, v7, :cond_3

    iget-object p1, p1, Ll23/j;->C:Ll22/x;

    iget-boolean v0, p1, Ll22/x;->B1:Z

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    iget v1, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->P:I

    :cond_2
    iput v1, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->R:I

    iput-object v10, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B6:Ll23/b6;

    goto :goto_1

    :cond_3
    iget-boolean p1, p1, Ll23/j;->V:Z

    if-eqz p1, :cond_4

    iget-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B3:Ll23/g;

    if-eqz v0, :cond_4

    iget-boolean v0, v0, Ll23/g;->M:Z

    if-ne v0, v7, :cond_4

    iget v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->P:I

    iput v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->R:I

    iput-object v10, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B6:Ll23/b6;

    goto :goto_1

    :cond_4
    iget-object v5, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B3:Ll23/g;

    if-eqz v5, :cond_7

    iget-object v4, v5, Ll23/g;->K:Ll23/b6;

    if-eqz v4, :cond_5

    iget-boolean v0, v5, Ll23/g;->M:Z

    if-eqz v0, :cond_5

    iget-boolean v0, v5, Ll23/g;->L:Z

    if-nez v0, :cond_5

    iget-boolean v0, v5, Ll23/g;->H:Z

    if-eqz v0, :cond_6

    :cond_5
    const/4 v4, 0x0

    :cond_6
    if-nez v4, :cond_8

    :cond_7
    iget-object v4, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B6:Ll23/b6;

    :cond_8
    iput-object v4, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B6:Ll23/b6;

    :goto_1
    iget-object v5, v3, Ll21/bm;->L:Ll28/m;

    monitor-enter v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    iget-object v0, v3, Ll21/bm;->M:Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    iget-object v9, v3, Ll21/bm;->N:Ljava/lang/String;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    :try_start_2
    monitor-exit v5

    invoke-static {v0}, Ll23/bl;->B(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_9

    const/4 v7, 0x0

    goto :goto_2

    :cond_9
    iget v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->R:I

    invoke-virtual {p0, v0}, Lcom/anthropic/voice/internal/dictation/offline/b;->BH(I)V

    iget-object v4, v3, Ll21/bm;->L:Ll28/m;

    monitor-enter v4
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :try_start_3
    iget-object v0, v3, Ll21/bm;->M:Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B4:Ljava/lang/String;

    iget-object v0, v3, Ll21/bm;->N:Ljava/lang/String;

    iput-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B5:Ljava/lang/String;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :try_start_4
    monitor-exit v4

    iput-object v10, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B3:Ll23/g;

    sget-object v0, Ll23/q;->CG:Ll23/q;

    invoke-virtual {p0, v0}, Lcom/anthropic/voice/internal/dictation/offline/b;->L(Ll23/q;)V

    if-eqz p2, :cond_c

    iget-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->T:Ljava/lang/Long;

    if-nez v0, :cond_b

    iget-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->W:Ljava/lang/Long;

    if-nez v0, :cond_a

    iget-object v0, v3, Ll21/bm;->G:Ll28/n;

    invoke-interface {v0}, Ll28/n;->B()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    :cond_a
    iput-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->T:Ljava/lang/Long;

    :cond_b
    iget-object v0, v3, Ll21/bm;->B6:Lp93/d1;

    sget-object v1, Ll21/bp;->CH:Ll21/bp;

    invoke-virtual {v0, v10, v1}, Lp93/d1;->R(Ljava/lang/Object;Ljava/lang/Object;)Z

    goto :goto_2

    :cond_c
    iget-object v0, v3, Ll21/bm;->B6:Lp93/d1;

    invoke-virtual {v0}, Lp93/d1;->getValue()Ljava/lang/Object;

    move-result-object v0

    sget-object v1, Ll21/bp;->CG:Ll21/bp;

    if-ne v0, v1, :cond_d

    iget-object v0, v3, Ll21/bm;->B6:Lp93/d1;

    sget-object v1, Ll21/bp;->CF:Ll21/bp;

    invoke-virtual {v0, v10, v1}, Lp93/d1;->R(Ljava/lang/Object;Ljava/lang/Object;)Z
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    :cond_d
    :goto_2
    monitor-exit v6

    if-eqz v7, :cond_e

    iget-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->BN:Ll23/r;

    iget-object p0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B:Ll21/bk;

    invoke-virtual {v0, p0}, Ll21/bm;->R(Ll21/bk;)J

    :cond_e
    return v7

    :catchall_1
    move-exception v0

    :try_start_5
    monitor-exit v4

    throw v0

    :catchall_2
    move-exception v0

    monitor-exit v5

    throw v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    :goto_3
    monitor-exit v6

    throw v0
.end method

.method public final L(Ll23/q;)V
    .locals 1

    iget-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->G:Ll23/q;

    if-ne v0, p1, :cond_0

    return-void

    :cond_0
    iput-object p1, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->G:Ll23/q;

    return-void
.end method

.method public final M(Ll21/br;Ll19/h0;)Ljava/lang/Object;
    .locals 13

    .line 1
    iget-object v3, p2, Ll19/h0;->CG:Ljava/lang/Object;

    .line 2
    .line 3
    sget-object v7, Lp59/b;->CF:Lp59/b;

    .line 4
    .line 5
    iget-byte v4, p2, Ll19/h0;->CJ:B

    .line 6
    .line 7
    const/4 v5, 0x4

    .line 8
    const/4 v6, 0x3

    .line 9
    const/4 v8, 0x2

    .line 10
    const/4 v9, 0x1

    .line 11
    const/4 v10, 0x5

    .line 12
    if-eqz v4, :cond_5

    .line 13
    .line 14
    if-eq v4, v9, :cond_4

    .line 15
    .line 16
    if-eq v4, v8, :cond_3

    .line 17
    .line 18
    iget-object p0, p2, Ll19/h0;->CK:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast p0, Lcom/anthropic/voice/internal/dictation/offline/b;

    .line 21
    .line 22
    if-eq v4, v6, :cond_2

    .line 23
    .line 24
    if-eq v4, v5, :cond_1

    .line 25
    .line 26
    if-eq v4, v10, :cond_0

    .line 27
    .line 28
    :try_start_0
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    goto/16 :goto_1

    .line 32
    .line 33
    :catchall_0
    move-exception v3

    .line 34
    goto/16 :goto_11

    .line 35
    .line 36
    :cond_0
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    goto/16 :goto_6

    .line 40
    .line 41
    :cond_1
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    goto/16 :goto_4

    .line 45
    .line 46
    :cond_2
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 47
    .line 48
    .line 49
    goto/16 :goto_8

    .line 50
    .line 51
    :cond_3
    iget-object p0, p2, Ll19/h0;->CK:Ljava/lang/Object;

    .line 52
    .line 53
    check-cast p0, Lcom/anthropic/voice/internal/dictation/offline/b;

    .line 54
    .line 55
    :try_start_1
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 56
    .line 57
    .line 58
    goto/16 :goto_d

    .line 59
    .line 60
    :cond_4
    iget-object p0, p2, Ll19/h0;->CK:Ljava/lang/Object;

    .line 61
    .line 62
    check-cast p0, Lcom/anthropic/voice/internal/dictation/offline/b;

    .line 63
    .line 64
    :try_start_2
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 65
    .line 66
    .line 67
    goto/16 :goto_b

    .line 68
    .line 69
    :cond_5
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    iget-object v3, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->F:Ll28/m;

    .line 73
    .line 74
    monitor-enter v3

    .line 75
    :try_start_3
    iget v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->BL:I

    .line 76
    .line 77
    add-int/2addr v0, v9

    .line 78
    iput v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->BL:I
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_8

    .line 79
    .line 80
    monitor-exit v3

    .line 81
    :try_start_4
    invoke-virtual {p0, p1}, Lcom/anthropic/voice/internal/dictation/offline/b;->BG(Ll21/bs;)Lp51/k;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    iget-object v1, v0, Lp51/k;->CF:Ljava/lang/Object;

    .line 86
    .line 87
    check-cast v1, Ll23/j;

    .line 88
    .line 89
    iget-object v0, v0, Lp51/k;->CG:Ljava/lang/Object;

    .line 90
    .line 91
    check-cast v0, Ll23/q;

    .line 92
    .line 93
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 94
    .line 95
    .line 96
    move-result v2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_6

    .line 97
    move-object v0, p0

    .line 98
    const-wide/16 v11, 0x0

    .line 99
    .line 100
    if-eqz v2, :cond_12

    .line 101
    .line 102
    if-eq v2, v9, :cond_f

    .line 103
    .line 104
    if-eq v2, v8, :cond_c

    .line 105
    .line 106
    if-eq v2, v6, :cond_9

    .line 107
    .line 108
    if-eq v2, v5, :cond_7

    .line 109
    .line 110
    :try_start_5
    iget-boolean v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->BH:Z

    .line 111
    .line 112
    if-nez v0, :cond_6

    .line 113
    .line 114
    iget-boolean v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->BJ:Z

    .line 115
    .line 116
    if-nez v0, :cond_6

    .line 117
    .line 118
    sget-object v3, Ll21/bw;->CH:Ll21/bw;

    .line 119
    .line 120
    goto/16 :goto_e

    .line 121
    .line 122
    :cond_6
    new-instance v3, Ll21/bz;

    .line 123
    .line 124
    invoke-direct {v3, v11, v12}, Ll21/bz;-><init>(J)V

    .line 125
    .line 126
    .line 127
    goto/16 :goto_e

    .line 128
    .line 129
    :cond_7
    iget-object v3, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->F:Ll28/m;

    .line 130
    .line 131
    monitor-enter v3
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 132
    :try_start_6
    iget-object v2, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B7:Ljava/lang/Integer;

    .line 133
    .line 134
    if-eqz v2, :cond_8

    .line 135
    .line 136
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 137
    .line 138
    .line 139
    move-result v2

    .line 140
    goto :goto_0

    .line 141
    :catchall_1
    move-exception v0

    .line 142
    goto :goto_2

    .line 143
    :cond_8
    iget v2, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->K:I
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 144
    .line 145
    :goto_0
    :try_start_7
    monitor-exit v3

    .line 146
    iget-wide v3, p1, Ll21/br;->B:J

    .line 147
    .line 148
    iput-object p0, p2, Ll19/h0;->CK:Ljava/lang/Object;

    .line 149
    .line 150
    const/4 v5, 0x6

    .line 151
    iput-byte v5, p2, Ll19/h0;->CJ:B

    .line 152
    .line 153
    new-instance v5, Ll23/k;

    .line 154
    .line 155
    invoke-direct {v5, p0, p2}, Ll23/k;-><init>(Lcom/anthropic/voice/internal/dictation/offline/b;Lp58/f;)V

    .line 156
    .line 157
    .line 158
    invoke-virtual/range {v0 .. v5}, Lcom/anthropic/voice/internal/dictation/offline/b;->B(Ll23/j;IJLl23/k;)Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    move-result-object v3

    .line 162
    if-eq v3, v7, :cond_18

    .line 163
    .line 164
    :goto_1
    check-cast v3, Ll21/c1;

    .line 165
    .line 166
    goto/16 :goto_e

    .line 167
    .line 168
    :goto_2
    monitor-exit v3

    .line 169
    throw v0

    .line 170
    :cond_9
    if-eqz v1, :cond_b

    .line 171
    .line 172
    iget-boolean v2, v1, Ll23/j;->Q:Z

    .line 173
    .line 174
    if-ne v2, v9, :cond_b

    .line 175
    .line 176
    iget-object v3, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->F:Ll28/m;

    .line 177
    .line 178
    monitor-enter v3
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 179
    :try_start_8
    iget-object v2, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B7:Ljava/lang/Integer;

    .line 180
    .line 181
    if-eqz v2, :cond_a

    .line 182
    .line 183
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 184
    .line 185
    .line 186
    move-result v2

    .line 187
    goto :goto_3

    .line 188
    :catchall_2
    move-exception v0

    .line 189
    goto :goto_5

    .line 190
    :cond_a
    iget v2, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->K:I
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    .line 191
    .line 192
    :goto_3
    :try_start_9
    monitor-exit v3

    .line 193
    iget-wide v3, p1, Ll21/br;->B:J

    .line 194
    .line 195
    iput-object p0, p2, Ll19/h0;->CK:Ljava/lang/Object;

    .line 196
    .line 197
    iput-byte v5, p2, Ll19/h0;->CJ:B

    .line 198
    .line 199
    new-instance v5, Ll23/k;

    .line 200
    .line 201
    invoke-direct {v5, p0, p2}, Ll23/k;-><init>(Lcom/anthropic/voice/internal/dictation/offline/b;Lp58/f;)V

    .line 202
    .line 203
    .line 204
    invoke-virtual/range {v0 .. v5}, Lcom/anthropic/voice/internal/dictation/offline/b;->B(Ll23/j;IJLl23/k;)Ljava/lang/Object;

    .line 205
    .line 206
    .line 207
    move-result-object v3

    .line 208
    if-eq v3, v7, :cond_18

    .line 209
    .line 210
    :goto_4
    check-cast v3, Ll21/c1;

    .line 211
    .line 212
    goto/16 :goto_e

    .line 213
    .line 214
    :goto_5
    monitor-exit v3

    .line 215
    throw v0

    .line 216
    :cond_b
    iget-wide v2, p1, Ll21/br;->B:J

    .line 217
    .line 218
    iput-object p0, p2, Ll19/h0;->CK:Ljava/lang/Object;

    .line 219
    .line 220
    iput-byte v10, p2, Ll19/h0;->CJ:B

    .line 221
    .line 222
    iget-object v4, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->BN:Ll23/r;

    .line 223
    .line 224
    sget-object v5, Ll23/r;->BP:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 225
    .line 226
    iget-object v4, v4, Ll21/bm;->G:Ll28/n;

    .line 227
    .line 228
    invoke-interface {v4}, Ll28/n;->B()J

    .line 229
    .line 230
    .line 231
    move-result-wide v4

    .line 232
    new-instance v6, Lf81/bw;

    .line 233
    .line 234
    invoke-direct {v6, p0, p2, v10}, Lf81/bw;-><init>(Ljava/lang/Object;Lp58/f;B)V

    .line 235
    .line 236
    .line 237
    invoke-virtual/range {v0 .. v6}, Lcom/anthropic/voice/internal/dictation/offline/b;->C(Ll23/j;JJLf81/bw;)Ljava/lang/Object;

    .line 238
    .line 239
    .line 240
    move-result-object v3

    .line 241
    if-eq v3, v7, :cond_18

    .line 242
    .line 243
    :goto_6
    check-cast v3, Ll21/c1;

    .line 244
    .line 245
    goto/16 :goto_e

    .line 246
    .line 247
    :cond_c
    iget-object v4, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->F:Ll28/m;

    .line 248
    .line 249
    monitor-enter v4
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    .line 250
    :try_start_a
    iget-object v2, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B7:Ljava/lang/Integer;

    .line 251
    .line 252
    if-eqz v2, :cond_d

    .line 253
    .line 254
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 255
    .line 256
    .line 257
    move-result v3

    .line 258
    goto :goto_7

    .line 259
    :catchall_3
    move-exception v0

    .line 260
    goto :goto_9

    .line 261
    :cond_d
    iget v3, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->K:I

    .line 262
    .line 263
    :goto_7
    const/4 v2, 0x0

    .line 264
    if-eqz v1, :cond_e

    .line 265
    .line 266
    iget v2, v1, Ll23/j;->D:I

    .line 267
    .line 268
    :cond_e
    sub-int v2, v3, v2

    .line 269
    .line 270
    new-instance v5, Ljava/lang/Integer;

    .line 271
    .line 272
    invoke-direct {v5, v2}, Ljava/lang/Integer;-><init>(I)V

    .line 273
    .line 274
    .line 275
    new-instance v2, Ljava/lang/Integer;

    .line 276
    .line 277
    invoke-direct {v2, v3}, Ljava/lang/Integer;-><init>(I)V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_3

    .line 278
    .line 279
    .line 280
    :try_start_b
    monitor-exit v4

    .line 281
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 282
    .line 283
    .line 284
    move-result v2

    .line 285
    iget-object v3, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B:Ll21/bk;

    .line 286
    .line 287
    iput-boolean v9, v3, Ll21/bk;->KL:Z

    .line 288
    .line 289
    iget-wide v3, p1, Ll21/br;->B:J

    .line 290
    .line 291
    iput-object p0, p2, Ll19/h0;->CK:Ljava/lang/Object;

    .line 292
    .line 293
    iput-byte v6, p2, Ll19/h0;->CJ:B

    .line 294
    .line 295
    new-instance v5, Ll23/k;

    .line 296
    .line 297
    invoke-direct {v5, p0, p2}, Ll23/k;-><init>(Lcom/anthropic/voice/internal/dictation/offline/b;Lp58/f;)V

    .line 298
    .line 299
    .line 300
    invoke-virtual/range {v0 .. v5}, Lcom/anthropic/voice/internal/dictation/offline/b;->B(Ll23/j;IJLl23/k;)Ljava/lang/Object;

    .line 301
    .line 302
    .line 303
    move-result-object v3

    .line 304
    if-eq v3, v7, :cond_18

    .line 305
    .line 306
    :goto_8
    check-cast v3, Ll21/c1;

    .line 307
    .line 308
    goto/16 :goto_e

    .line 309
    .line 310
    :goto_9
    monitor-exit v4

    .line 311
    throw v0

    .line 312
    :cond_f
    if-eqz v1, :cond_11

    .line 313
    .line 314
    iget v0, v1, Ll23/j;->B:I

    .line 315
    .line 316
    if-gt v0, v9, :cond_10

    .line 317
    .line 318
    const/4 v1, 0x0

    .line 319
    :cond_10
    if-eqz v1, :cond_11

    .line 320
    .line 321
    const-string v0, "stopped before an answer"

    .line 322
    .line 323
    invoke-virtual {p0, v1, v0}, Lcom/anthropic/voice/internal/dictation/offline/b;->P(Ll23/j;Ljava/lang/String;)V

    .line 324
    .line 325
    .line 326
    :cond_11
    invoke-virtual {p0}, Lcom/anthropic/voice/internal/dictation/offline/b;->Q()V

    .line 327
    .line 328
    .line 329
    new-instance v3, Ll21/bz;

    .line 330
    .line 331
    invoke-direct {v3, v11, v12}, Ll21/bz;-><init>(J)V

    .line 332
    .line 333
    .line 334
    goto/16 :goto_e

    .line 335
    .line 336
    :cond_12
    if-eqz v1, :cond_14

    .line 337
    .line 338
    iget-boolean v2, v1, Ll23/j;->Q:Z

    .line 339
    .line 340
    if-ne v2, v9, :cond_14

    .line 341
    .line 342
    iget-object v4, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->F:Ll28/m;

    .line 343
    .line 344
    monitor-enter v4
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_0

    .line 345
    :try_start_c
    iget-object v2, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B7:Ljava/lang/Integer;

    .line 346
    .line 347
    if-eqz v2, :cond_13

    .line 348
    .line 349
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 350
    .line 351
    .line 352
    move-result v3

    .line 353
    goto :goto_a

    .line 354
    :catchall_4
    move-exception v0

    .line 355
    goto :goto_c

    .line 356
    :cond_13
    iget v3, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->K:I

    .line 357
    .line 358
    :goto_a
    iget v2, v1, Ll23/j;->D:I

    .line 359
    .line 360
    sub-int v2, v3, v2

    .line 361
    .line 362
    new-instance v5, Ljava/lang/Integer;

    .line 363
    .line 364
    invoke-direct {v5, v2}, Ljava/lang/Integer;-><init>(I)V

    .line 365
    .line 366
    .line 367
    new-instance v2, Ljava/lang/Integer;

    .line 368
    .line 369
    invoke-direct {v2, v3}, Ljava/lang/Integer;-><init>(I)V
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_4

    .line 370
    .line 371
    .line 372
    :try_start_d
    monitor-exit v4

    .line 373
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 374
    .line 375
    .line 376
    move-result v2

    .line 377
    iget-object v3, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B:Ll21/bk;

    .line 378
    .line 379
    iput-boolean v9, v3, Ll21/bk;->KL:Z

    .line 380
    .line 381
    iget-wide v3, p1, Ll21/br;->B:J

    .line 382
    .line 383
    iput-object p0, p2, Ll19/h0;->CK:Ljava/lang/Object;

    .line 384
    .line 385
    iput-byte v9, p2, Ll19/h0;->CJ:B

    .line 386
    .line 387
    new-instance v5, Ll23/k;

    .line 388
    .line 389
    invoke-direct {v5, p0, p2}, Ll23/k;-><init>(Lcom/anthropic/voice/internal/dictation/offline/b;Lp58/f;)V

    .line 390
    .line 391
    .line 392
    invoke-virtual/range {v0 .. v5}, Lcom/anthropic/voice/internal/dictation/offline/b;->B(Ll23/j;IJLl23/k;)Ljava/lang/Object;

    .line 393
    .line 394
    .line 395
    move-result-object v3

    .line 396
    if-eq v3, v7, :cond_18

    .line 397
    .line 398
    :goto_b
    check-cast v3, Ll21/c1;

    .line 399
    .line 400
    goto :goto_e

    .line 401
    :goto_c
    monitor-exit v4

    .line 402
    throw v0
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_0

    .line 403
    :cond_14
    :try_start_e
    iget-object v2, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B:Ll21/bk;

    .line 404
    .line 405
    iget-boolean v2, v2, Ll21/bk;->KL:Z
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_6

    .line 406
    .line 407
    if-nez v2, :cond_17

    .line 408
    .line 409
    :try_start_f
    iget-object v2, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B:Ll21/bk;

    .line 410
    .line 411
    iput-boolean v9, v2, Ll21/bk;->KL:Z

    .line 412
    .line 413
    iget-object v3, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B:Ll21/bk;

    .line 414
    .line 415
    iget-object v4, v3, Ll21/bk;->CP:Ll22/x;

    .line 416
    .line 417
    const/4 v8, 0x0

    .line 418
    if-eqz v4, :cond_16

    .line 419
    .line 420
    iget-object v2, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->C:Ll23/h;

    .line 421
    .line 422
    iget-wide v5, v2, Ll23/h;->F:J

    .line 423
    .line 424
    cmp-long v2, v5, v11

    .line 425
    .line 426
    const/4 v5, 0x0

    .line 427
    if-lez v2, :cond_15

    .line 428
    .line 429
    const/4 v5, 0x1

    .line 430
    :cond_15
    invoke-virtual {v4, v5}, Ll22/x;->J(Z)Z

    .line 431
    .line 432
    .line 433
    move-result v2

    .line 434
    if-ne v2, v9, :cond_16

    .line 435
    .line 436
    const/4 v8, 0x1

    .line 437
    :cond_16
    iput-boolean v8, v3, Ll21/bk;->KR:Z
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_0

    .line 438
    .line 439
    :cond_17
    :try_start_10
    iget-wide v2, p1, Ll21/br;->B:J

    .line 440
    .line 441
    iput-object p0, p2, Ll19/h0;->CK:Ljava/lang/Object;

    .line 442
    .line 443
    const/4 v4, 0x2

    .line 444
    iput-byte v4, p2, Ll19/h0;->CJ:B

    .line 445
    .line 446
    iget-object v4, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->BN:Ll23/r;

    .line 447
    .line 448
    sget-object v5, Ll23/r;->BP:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 449
    .line 450
    iget-object v4, v4, Ll21/bm;->G:Ll28/n;

    .line 451
    .line 452
    invoke-interface {v4}, Ll28/n;->B()J

    .line 453
    .line 454
    .line 455
    move-result-wide v4

    .line 456
    new-instance v6, Lf81/bw;

    .line 457
    .line 458
    invoke-direct {v6, p0, p2, v10}, Lf81/bw;-><init>(Ljava/lang/Object;Lp58/f;B)V

    .line 459
    .line 460
    .line 461
    invoke-virtual/range {v0 .. v6}, Lcom/anthropic/voice/internal/dictation/offline/b;->C(Ll23/j;JJLf81/bw;)Ljava/lang/Object;

    .line 462
    .line 463
    .line 464
    move-result-object v3
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_6

    .line 465
    if-ne v3, v7, :cond_19

    .line 466
    .line 467
    :cond_18
    return-object v7

    .line 468
    :cond_19
    :goto_d
    :try_start_11
    check-cast v3, Ll21/c1;
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_0

    .line 469
    .line 470
    :goto_e
    iget-object v4, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->F:Ll28/m;

    .line 471
    .line 472
    monitor-enter v4

    .line 473
    :try_start_12
    iget v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->BL:I

    .line 474
    .line 475
    sub-int/2addr v0, v9

    .line 476
    iput v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->BL:I

    .line 477
    .line 478
    const/4 v1, 0x0

    .line 479
    if-nez v0, :cond_1a

    .line 480
    .line 481
    iget-boolean v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->BM:Z
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_5

    .line 482
    .line 483
    if-eqz v0, :cond_1a

    .line 484
    .line 485
    const/4 v1, 0x1

    .line 486
    goto :goto_f

    .line 487
    :catchall_5
    move-exception v0

    .line 488
    goto :goto_10

    .line 489
    :cond_1a
    :goto_f
    monitor-exit v4

    .line 490
    if-eqz v1, :cond_1b

    .line 491
    .line 492
    invoke-virtual {p0}, Lcom/anthropic/voice/internal/dictation/offline/b;->B5()V

    .line 493
    .line 494
    .line 495
    :cond_1b
    return-object v3

    .line 496
    :goto_10
    monitor-exit v4

    .line 497
    throw v0

    .line 498
    :catchall_6
    move-exception v3

    .line 499
    :goto_11
    iget-object v4, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->F:Ll28/m;

    .line 500
    .line 501
    monitor-enter v4

    .line 502
    :try_start_13
    iget v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->BL:I

    .line 503
    .line 504
    sub-int/2addr v0, v9

    .line 505
    iput v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->BL:I

    .line 506
    .line 507
    const/4 v1, 0x0

    .line 508
    if-nez v0, :cond_1c

    .line 509
    .line 510
    iget-boolean v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->BM:Z
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_7

    .line 511
    .line 512
    if-eqz v0, :cond_1c

    .line 513
    .line 514
    const/4 v1, 0x1

    .line 515
    goto :goto_12

    .line 516
    :catchall_7
    move-exception v0

    .line 517
    goto :goto_13

    .line 518
    :cond_1c
    :goto_12
    monitor-exit v4

    .line 519
    if-eqz v1, :cond_1d

    .line 520
    .line 521
    invoke-virtual {p0}, Lcom/anthropic/voice/internal/dictation/offline/b;->B5()V

    .line 522
    .line 523
    .line 524
    :cond_1d
    throw v3

    .line 525
    :goto_13
    monitor-exit v4

    .line 526
    throw v0

    .line 527
    :catchall_8
    move-exception v0

    .line 528
    monitor-exit v3

    .line 529
    throw v0
.end method

.method public final N()Ll23/h;
    .locals 18

    move-object/from16 v3, p0

    iget-object v0, v3, Lcom/anthropic/voice/internal/dictation/offline/b;->BB:Ll23/h;

    iget-object v1, v3, Lcom/anthropic/voice/internal/dictation/offline/b;->C:Ll23/h;

    iget-wide v1, v1, Ll23/h;->B:J

    iget-wide v3, v3, Lcom/anthropic/voice/internal/dictation/offline/b;->Q:J

    add-long/2addr v1, v3

    const-wide/16 v3, 0x0

    move-wide v5, v3

    move-wide v7, v3

    move-wide v9, v3

    const/4 v11, 0x0

    move-wide v12, v3

    move-wide v14, v3

    const/16 v16, 0x0

    const/16 v17, 0x3ffe

    invoke-static/range {v0 .. v17}, Ll23/h;->B38(Ll23/h;JDJJJIJJLjava/lang/Long;I)Ll23/h;

    move-result-object v0

    return-object v0
.end method

.method public final P(Ll23/j;Ljava/lang/String;)V
    .locals 3

    iget-object v2, p1, Ll23/j;->C:Ll22/x;

    iget-object p1, p1, Ll23/j;->B2:Lp90/cx;

    const/4 v1, 0x0

    if-eqz p1, :cond_0

    invoke-virtual {p1, v1}, Lp90/cm;->J(Ljava/util/concurrent/CancellationException;)V

    :cond_0
    new-instance v0, Lcom/anthropic/voice/internal/dictation/offline/SocketGivenUp;

    invoke-direct {v0, p2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v0}, Ll22/x;->G(Ljava/lang/Exception;)V

    iget-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->BN:Ll23/r;

    iget-object v0, v0, Ll23/r;->BJ:Ll23/w;

    iget-object p0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->C:Ll23/h;

    invoke-virtual {v0, v2, p0, v1}, Ll23/w;->B(Ll22/x;Ll23/h;Z)V

    return-void
.end method

.method public final Q()V
    .locals 28

    move-object/from16 v7, p0

    iget-object v0, v7, Lcom/anthropic/voice/internal/dictation/offline/b;->BN:Ll23/r;

    iget-object v1, v0, Ll21/bm;->G:Ll28/n;

    move-object/from16 v25, v1

    iget-object v5, v0, Ll23/r;->BD:Lp51/p;

    iget-object v6, v0, Ll23/r;->BF:Lk78/c;

    iget-object v0, v0, Ll21/bm;->F:Ll28/q;

    invoke-interface {v0}, Ll28/q;->getDefault()Lp90/b4;

    move-result-object v27

    iget v0, v7, Lcom/anthropic/voice/internal/dictation/offline/b;->D:I

    move/from16 v26, v0

    iget-object v0, v7, Lcom/anthropic/voice/internal/dictation/offline/b;->BN:Ll23/r;

    iget-object v0, v0, Ll21/bm;->D:Ll21/bb;

    invoke-virtual {v0}, Ll21/bb;->B40()Ljava/lang/Long;

    move-result-object v0

    const-wide/16 v20, 0x7530

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v20

    :cond_0
    iget-object v2, v7, Lcom/anthropic/voice/internal/dictation/offline/b;->F:Ll28/m;

    iget-object v8, v7, Lcom/anthropic/voice/internal/dictation/offline/b;->BN:Ll23/r;

    monitor-enter v2

    :try_start_0
    iget-object v0, v7, Lcom/anthropic/voice/internal/dictation/offline/b;->G:Ll23/q;

    sget-object v1, Ll23/q;->CL:Ll23/q;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-ne v0, v1, :cond_1

    monitor-exit v2

    return-void

    :cond_1
    :try_start_1
    invoke-virtual {v7, v1}, Lcom/anthropic/voice/internal/dictation/offline/b;->L(Ll23/q;)V

    iget v0, v7, Lcom/anthropic/voice/internal/dictation/offline/b;->R:I

    iget v1, v7, Lcom/anthropic/voice/internal/dictation/offline/b;->J:I

    invoke-static {v0, v1}, Ljava/lang/Math;->max(II)I

    move-result v13

    sget-object v0, Ll23/bl;->B:Ljava/util/List;

    iget-object v4, v8, Ll21/bm;->L:Ll28/m;

    monitor-enter v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    iget-object v0, v8, Ll21/bm;->M:Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v9

    iget-object v10, v8, Ll21/bm;->N:Ljava/lang/String;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_3

    :try_start_3
    monitor-exit v4

    invoke-static {v0}, Ll23/bl;->B(Ljava/lang/String;)Z

    move-result v0

    const/4 v10, 0x0

    if-nez v0, :cond_2

    iget-object v0, v7, Lcom/anthropic/voice/internal/dictation/offline/b;->H:Lp52/s;

    invoke-virtual {v0}, Lp52/s;->clear()V

    iget v0, v7, Lcom/anthropic/voice/internal/dictation/offline/b;->K:I

    iput v0, v7, Lcom/anthropic/voice/internal/dictation/offline/b;->J:I

    iput-boolean v10, v7, Lcom/anthropic/voice/internal/dictation/offline/b;->L:Z
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    monitor-exit v2

    return-void

    :catchall_0
    move-exception v0

    goto/16 :goto_4

    :cond_2
    :try_start_4
    iget-object v0, v7, Lcom/anthropic/voice/internal/dictation/offline/b;->B7:Ljava/lang/Integer;

    if-eqz v0, :cond_3

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v3

    goto :goto_0

    :cond_3
    iget v3, v7, Lcom/anthropic/voice/internal/dictation/offline/b;->K:I

    :goto_0
    iget-boolean v0, v7, Lcom/anthropic/voice/internal/dictation/offline/b;->L:Z

    if-eqz v0, :cond_4

    iget-object v4, v7, Lcom/anthropic/voice/internal/dictation/offline/b;->H:Lp52/s;

    iget v0, v7, Lcom/anthropic/voice/internal/dictation/offline/b;->J:I

    sub-int v0, v13, v0

    iget v1, v4, Lp52/s;->CH:I

    invoke-static {v0, v10, v1}, Lp76/v;->K(III)I

    move-result v9

    iget v0, v7, Lcom/anthropic/voice/internal/dictation/offline/b;->J:I

    sub-int/2addr v3, v0

    iget-object v0, v7, Lcom/anthropic/voice/internal/dictation/offline/b;->H:Lp52/s;

    iget v0, v0, Lp52/s;->CH:I

    invoke-static {v3, v10, v0}, Lp76/v;->K(III)I

    move-result v0

    invoke-virtual {v4, v9, v0}, Ljava/util/AbstractList;->subList(II)Ljava/util/List;

    move-result-object v0

    invoke-static {v0}, Lp52/b2;->DT(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v12

    goto :goto_1

    :cond_4
    sget-object v12, Lp52/b9;->CF:Lp52/b9;

    :goto_1
    iget-object v0, v7, Lcom/anthropic/voice/internal/dictation/offline/b;->H:Lp52/s;

    invoke-virtual {v0}, Lp52/s;->clear()V

    iget v0, v7, Lcom/anthropic/voice/internal/dictation/offline/b;->K:I

    iput v0, v7, Lcom/anthropic/voice/internal/dictation/offline/b;->J:I

    iput-boolean v10, v7, Lcom/anthropic/voice/internal/dictation/offline/b;->L:Z

    invoke-interface {v12}, Ljava/util/List;->isEmpty()Z

    move-result v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    if-eqz v0, :cond_5

    monitor-exit v2

    return-void

    :cond_5
    :try_start_5
    iget-object v3, v7, Lcom/anthropic/voice/internal/dictation/offline/b;->B2:Ll23/j;

    if-eqz v3, :cond_7

    invoke-virtual {v3}, Ll23/j;->B()Z

    move-result v0

    if-eqz v0, :cond_7

    iget-boolean v0, v3, Ll23/j;->J:Z

    if-nez v0, :cond_6

    iget-boolean v0, v3, Ll23/j;->W:Z

    if-eqz v0, :cond_7

    :cond_6
    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/voice/internal/dictation/offline/b;->BF()V

    :cond_7
    iget-object v4, v7, Lcom/anthropic/voice/internal/dictation/offline/b;->B8:Lb16/p;

    if-eqz v4, :cond_d

    const/4 v11, 0x1

    iput-boolean v11, v7, Lcom/anthropic/voice/internal/dictation/offline/b;->BH:Z

    iget-object v3, v7, Lcom/anthropic/voice/internal/dictation/offline/b;->B3:Ll23/g;

    if-eqz v3, :cond_a

    iget-object v14, v3, Ll23/g;->K:Ll23/b6;

    if-eqz v14, :cond_8

    iget-boolean v0, v3, Ll23/g;->M:Z

    if-eqz v0, :cond_8

    iget-boolean v0, v3, Ll23/g;->L:Z

    if-nez v0, :cond_8

    iget-boolean v0, v3, Ll23/g;->H:Z

    if-eqz v0, :cond_9

    :cond_8
    const/4 v14, 0x0

    :cond_9
    if-nez v14, :cond_b

    :cond_a
    iget-object v14, v7, Lcom/anthropic/voice/internal/dictation/offline/b;->B6:Ll23/b6;

    :cond_b
    iget-object v0, v8, Ll21/bm;->B2:Lp93/d1;

    invoke-virtual {v0}, Lp93/d1;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ll21/c2;

    iget-object v9, v0, Ll21/c2;->B:Ljava/lang/String;

    iget-object v10, v0, Ll21/c2;->C:Ljava/lang/String;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v15

    iget-object v0, v7, Lcom/anthropic/voice/internal/dictation/offline/b;->C:Ll23/h;

    iget v0, v0, Ll23/h;->M:I

    iget v1, v7, Lcom/anthropic/voice/internal/dictation/offline/b;->S:I

    sub-int/2addr v0, v1

    invoke-static {v11, v0}, Ljava/lang/Math;->max(II)I

    move-result v16

    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/voice/internal/dictation/offline/b;->N()Ll23/h;

    move-result-object v17

    iget-wide v0, v7, Lcom/anthropic/voice/internal/dictation/offline/b;->B9:J

    move-wide/from16 v18, v0

    iget-object v0, v8, Ll23/r;->BJ:Ll23/w;

    move-object/from16 v23, v0

    new-instance v11, Ll23/b5;

    new-instance v22, Ll07/c;

    move-object/from16 v0, v22

    const/16 v1, 0x18

    invoke-direct {v0, v5, v4, v1}, Ll07/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    new-instance v24, Lf04/cj;

    move-object/from16 v0, v24

    const/16 v1, 0x8

    invoke-direct {v0, v6, v1}, Lf04/cj;-><init>(Ljava/lang/Object;B)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    :try_start_6
    invoke-direct/range {v11 .. v27}, Ll23/b5;-><init>(Ljava/util/List;ILl23/b6;Ljava/lang/String;ILl23/h;JJLl07/c;Ll23/w;Lf04/cj;Ll28/n;ILp90/b4;)V

    iget-object v4, v7, Lcom/anthropic/voice/internal/dictation/offline/b;->B:Ll21/bk;

    iget-object v3, v8, Ll21/bm;->L:Ll28/m;

    monitor-enter v3
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    :try_start_7
    iget-object v0, v8, Ll23/r;->BM:Ll23/b5;

    if-eqz v0, :cond_c

    invoke-virtual {v0}, Ll23/b5;->D()V

    goto :goto_2

    :catchall_1
    move-exception v0

    goto :goto_3

    :cond_c
    :goto_2
    iput-object v11, v8, Ll23/r;->BM:Ll23/b5;

    iget-object v0, v4, Ll21/bk;->CJ:Ljava/lang/Object;

    iput-object v0, v8, Ll23/r;->BN:Ljava/lang/Object;
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    :try_start_8
    monitor-exit v3
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    monitor-exit v2

    return-void

    :goto_3
    :try_start_9
    monitor-exit v3

    throw v0

    :catchall_2
    move-exception v0

    goto :goto_4

    :cond_d
    const-string v0, "dial"

    invoke-static {v0}, Lp70/q;->M(Ljava/lang/String;)V

    throw v10

    :catchall_3
    move-exception v0

    monitor-exit v4

    throw v0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_2

    :goto_4
    monitor-exit v2

    throw v0
.end method

.method public final R()Z
    .locals 5

    iget-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->G:Ll23/q;

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    const/4 v4, 0x1

    if-eqz v0, :cond_0

    if-eq v0, v4, :cond_1

    const/4 v1, 0x2

    if-eq v0, v1, :cond_1

    const/4 v1, 0x3

    if-eq v0, v1, :cond_0

    const/4 v1, 0x4

    if-eq v0, v1, :cond_1

    goto :goto_0

    :cond_0
    iget v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->K:I

    iget v1, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->N:I

    sub-int/2addr v0, v1

    int-to-long v0, v0

    iget-wide v2, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B9:J

    mul-long/2addr v0, v2

    const-wide/16 v2, 0xbb8

    cmp-long v0, v0, v2

    if-lez v0, :cond_2

    :cond_1
    return v4

    :cond_2
    :goto_0
    const/4 v0, 0x0

    return v0
.end method

.method public final S(Ll23/j;)Z
    .locals 11

    iget-object v0, p1, Ll23/j;->N:Ljava/lang/Integer;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    move-result v0

    iget v1, p1, Ll23/j;->G:I

    sub-int/2addr v1, v0

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    :cond_0
    const-wide/16 v9, 0xbb8

    if-eqz v1, :cond_1

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v0

    int-to-long v0, v0

    iget-wide v2, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B9:J

    mul-long/2addr v0, v2

    cmp-long v0, v0, v9

    if-gtz v0, :cond_3

    :cond_1
    iget-object p1, p1, Ll23/j;->C:Ll22/x;

    invoke-virtual {p1}, Ll22/x;->F()Ll33/w;

    move-result-object v0

    invoke-interface {v0}, Ll33/w;->B()J

    move-result-wide v3

    iget-wide v5, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B9:J

    iget v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->K:I

    if-nez v0, :cond_2

    const-wide/16 v0, 0x0

    goto :goto_0

    :cond_2
    iget-wide v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->M:J

    iget p0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->K:I

    int-to-long v7, p0

    div-long/2addr v0, v7

    :goto_0
    div-long v5, v9, v5

    const-wide/16 v7, 0xf0

    invoke-static {v7, v8, v0, v1}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v0

    mul-long/2addr v0, v5

    cmp-long v0, v3, v0

    if-lez v0, :cond_4

    :cond_3
    const/4 v0, 0x1

    return v0

    :cond_4
    const/4 v0, 0x0

    return v0
.end method

.method public final T(Ljava/lang/Throwable;)Ljava/lang/Throwable;
    .locals 4

    if-nez p1, :cond_0

    return-object p1

    :cond_0
    instance-of v0, p1, Lcom/anthropic/voice/internal/dictation/offline/OfflineDictationRepository$ServerFailed;

    if-nez v0, :cond_1

    instance-of v0, p1, Lcom/anthropic/voice/internal/dictation/offline/OfflineDictationRepository$ClosedBeforeCloseStream;

    if-eqz v0, :cond_3

    :cond_1
    iget-object v3, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->F:Ll28/m;

    monitor-enter v3

    :try_start_0
    iget p0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->S:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v3

    new-instance v3, Lcom/anthropic/voice/internal/dictation/SpeechToTextServerFailuresException;

    const/4 v0, 0x1

    if-ne p0, v0, :cond_2

    const-string v0, ""

    goto :goto_0

    :cond_2
    const-string v0, "s"

    :goto_0
    const-string v1, "stopped retrying the kept audio after "

    const-string v2, " server failure"

    invoke-static {p0, v1, v2, v0}, Lh0/ct;->Q(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v3, p0, v0, p1}, Lcom/anthropic/voice/internal/dictation/SpeechToTextServerFailuresException;-><init>(ILjava/lang/String;Ljava/lang/Throwable;)V

    return-object v3

    :catchall_0
    move-exception v0

    monitor-exit v3

    throw v0

    :cond_3
    instance-of v0, p1, Lcom/anthropic/voice/internal/dictation/offline/NetworkMoving;

    if-eqz v0, :cond_4

    new-instance v0, Ljava/io/IOException;

    const-string v1, "the connection\'s network was being closed"

    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    return-object v0

    :cond_4
    return-object p1
.end method

.method public final V()Z
    .locals 2

    iget-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->G:Ll23/q;

    sget-object v1, Ll23/q;->CF:Ll23/q;

    if-ne v0, v1, :cond_0

    iget-boolean v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->L:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B2:Ll23/j;

    if-eqz v0, :cond_0

    iget-boolean v0, v0, Ll23/j;->B7:Z

    if-nez v0, :cond_0

    invoke-virtual {p0}, Lcom/anthropic/voice/internal/dictation/offline/b;->R()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final W(Ll23/j;)V
    .locals 3

    iget-object v2, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->F:Ll28/m;

    monitor-enter v2

    :try_start_0
    iget v0, p1, Ll23/j;->B:I

    const/4 v1, 0x1

    if-le v0, v1, :cond_0

    iget-boolean v0, p1, Ll23/j;->V:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B3:Ll23/g;

    if-eqz v0, :cond_0

    iget-boolean v0, v0, Ll23/g;->M:Z

    if-ne v0, v1, :cond_0

    iget v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->P:I

    iput v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->R:I

    const/4 v0, 0x0

    iput-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B6:Ll23/b6;

    iput-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B3:Ll23/g;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit v2

    return-void

    :goto_1
    monitor-exit v2

    throw v0
.end method

.method public final X(Ll23/j;IZ)V
    .locals 7

    if-eqz p3, :cond_0

    const-string v2, "default_again"

    goto/16 :goto_1

    :cond_0
    iget v0, p1, Ll23/j;->B:I

    const/4 v1, 0x1

    if-ne v0, v1, :cond_1

    iget-boolean v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->L:Z

    if-nez v0, :cond_1

    const-string v2, "kept_cap_reached"

    goto/16 :goto_1

    :cond_1
    iget-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->G:Ll23/q;

    sget-object v3, Ll23/q;->CJ:Ll23/q;

    if-ne v0, v3, :cond_2

    iget-boolean v0, p1, Ll23/j;->Q:Z

    if-nez v0, :cond_2

    const-string v2, "awaiting_final"

    goto/16 :goto_1

    :cond_2
    iget-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->G:Ll23/q;

    sget-object v1, Ll23/q;->CK:Ll23/q;

    const/4 v2, 0x0

    if-eq v0, v1, :cond_5

    iget-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->G:Ll23/q;

    if-eq v0, v3, :cond_5

    iget-boolean v0, p1, Ll23/j;->W:Z

    if-eqz v0, :cond_3

    const-string v2, "transcript_error"

    goto/16 :goto_1

    :cond_3
    sget-object v0, Ll23/bl;->B:Ljava/util/List;

    iget-object v3, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->BN:Ll23/r;

    iget-object v4, v3, Ll21/bm;->L:Ll28/m;

    monitor-enter v4

    :try_start_0
    iget-object v0, v3, Ll21/bm;->M:Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    iget-object v6, v3, Ll21/bm;->N:Ljava/lang/String;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    monitor-exit v4

    invoke-static {v0}, Ll23/bl;->B(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_4

    const-string v2, "unverified_script"

    goto :goto_1

    :cond_4
    iget-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->BN:Ll23/r;

    iget-object v3, v0, Ll23/r;->BJ:Ll23/w;

    iget-object v4, v3, Ll23/w;->C:Ll28/m;

    monitor-enter v4

    :try_start_1
    iget-object v0, v3, Ll23/w;->B:Ll28/n;

    invoke-interface {v0}, Ll28/n;->B()J

    move-result-wide v0

    invoke-virtual {v3, v0, v1}, Ll23/w;->C(J)V

    iget-object v0, v3, Ll23/w;->D:Ljava/util/HashSet;

    invoke-virtual {v0}, Ljava/util/HashSet;->size()I

    move-result v0

    iget-object v1, v3, Ll23/w;->F:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    add-int/2addr v0, v1

    monitor-exit v4

    iget-object v1, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->C:Ll23/h;

    iget v1, v1, Ll23/h;->N:I

    if-lt v0, v1, :cond_a

    const-string v2, "no_free_place"

    goto :goto_1

    :catchall_0
    move-exception v0

    monitor-exit v4

    throw v0

    :catchall_1
    move-exception v0

    monitor-exit v4

    throw v0

    :cond_5
    iget-object v0, p1, Ll23/j;->T:Ljava/lang/Long;

    if-eqz v0, :cond_6

    const-string v2, "close_sent"

    goto :goto_1

    :cond_6
    iget-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B7:Ljava/lang/Integer;

    if-eqz v0, :cond_7

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    goto :goto_0

    :cond_7
    iget v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->K:I

    :goto_0
    iget v1, p1, Ll23/j;->D:I

    sub-int/2addr v0, v1

    if-gez v0, :cond_8

    const/4 v0, 0x0

    :cond_8
    int-to-long v0, v0

    iget-wide v3, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B9:J

    mul-long/2addr v0, v3

    int-to-long v3, p2

    const-wide/16 v5, 0x1388

    sub-long/2addr v3, v5

    cmp-long v0, v0, v3

    if-gez v0, :cond_9

    const-string v2, "drain_ends_first"

    goto :goto_1

    :cond_9
    sget-object v0, Ll23/bl;->B:Ljava/util/List;

    iget-object v3, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->BN:Ll23/r;

    iget-object v4, v3, Ll21/bm;->L:Ll28/m;

    monitor-enter v4

    :try_start_2
    iget-object v0, v3, Ll21/bm;->M:Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    iget-object v6, v3, Ll21/bm;->N:Ljava/lang/String;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    monitor-exit v4

    invoke-static {v0}, Ll23/bl;->B(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_a

    const-string v2, "unverified_script"

    :cond_a
    :goto_1
    if-eqz v2, :cond_b

    const-string v0, "stay reason="

    invoke-virtual {v0, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    goto :goto_2

    :cond_b
    iget-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->G:Ll23/q;

    sget-object v1, Ll23/q;->CK:Ll23/q;

    if-eq v0, v1, :cond_c

    iget-object p0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->G:Ll23/q;

    sget-object v0, Ll23/q;->CJ:Ll23/q;

    :cond_c
    :goto_2
    if-nez v2, :cond_d

    iget-object p1, p1, Ll23/j;->C:Ll22/x;

    new-instance v0, Lcom/anthropic/voice/internal/dictation/offline/NetworkMoving;

    const-string v1, "network moving"

    invoke-direct {v0, v1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v0}, Ll22/x;->G(Ljava/lang/Exception;)V

    :cond_d
    return-void

    :catchall_2
    move-exception v0

    monitor-exit v4

    throw v0
.end method

.method public final Z(JLp90/b8;Ll23/l;)Ljava/lang/Object;
    .locals 11

    .line 1
    iget-object v6, p4, Ll23/l;->CJ:Ljava/lang/Object;

    .line 2
    .line 3
    sget-object v8, Lp59/b;->CF:Lp59/b;

    .line 4
    .line 5
    invoke-static {v6}, Lp51/j;->F(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    iget-byte v0, p4, Ll23/l;->CK:B

    .line 9
    .line 10
    const/4 v2, 0x3

    .line 11
    const/4 v10, 0x0

    .line 12
    if-eqz v0, :cond_2

    .line 13
    .line 14
    iget-wide p1, p4, Ll23/l;->CH:J

    .line 15
    .line 16
    iget-wide v4, p4, Ll23/l;->CG:J

    .line 17
    .line 18
    const/4 v1, 0x1

    .line 19
    if-eq v0, v1, :cond_1

    .line 20
    .line 21
    const/4 v1, 0x2

    .line 22
    if-eq v0, v1, :cond_0

    .line 23
    .line 24
    iget-object v3, p4, Ll23/l;->CM:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast v3, Lp70/b7;

    .line 27
    .line 28
    iget-object p3, p4, Ll23/l;->CL:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast p3, Lp90/b8;

    .line 31
    .line 32
    goto :goto_3

    .line 33
    :cond_0
    iget-object v3, p4, Ll23/l;->CM:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast v3, Lp70/b7;

    .line 36
    .line 37
    iget-object p3, p4, Ll23/l;->CL:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast p3, Lp90/b8;

    .line 40
    .line 41
    goto :goto_2

    .line 42
    :cond_1
    iget-object v3, p4, Ll23/l;->CM:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast v3, Lp70/b7;

    .line 45
    .line 46
    iget-object p3, p4, Ll23/l;->CL:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast p3, Lp90/b8;

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_2
    new-instance v3, Lp70/b7;

    .line 52
    .line 53
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 54
    .line 55
    .line 56
    move-wide v4, p1

    .line 57
    :goto_0
    iget-object v6, v3, Lp70/b7;->CF:Ljava/lang/Object;

    .line 58
    .line 59
    if-nez v6, :cond_9

    .line 60
    .line 61
    iput-object p3, p4, Ll23/l;->CL:Ljava/lang/Object;

    .line 62
    .line 63
    iput-object v3, p4, Ll23/l;->CM:Ljava/lang/Object;

    .line 64
    .line 65
    iput-wide v4, p4, Ll23/l;->CG:J

    .line 66
    .line 67
    iput-wide p1, p4, Ll23/l;->CH:J

    .line 68
    .line 69
    const/4 v0, 0x1

    .line 70
    iput-byte v0, p4, Ll23/l;->CK:B

    .line 71
    .line 72
    invoke-static {p1, p2, p4}, Lp90/b9;->V(JLp58/f;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    if-eq v0, v8, :cond_3

    .line 77
    .line 78
    :goto_1
    iget-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->BN:Ll23/r;

    .line 79
    .line 80
    iget-object v0, v0, Ll23/r;->BF:Lk78/c;

    .line 81
    .line 82
    iput-object p3, p4, Ll23/l;->CL:Ljava/lang/Object;

    .line 83
    .line 84
    iput-object v3, p4, Ll23/l;->CM:Ljava/lang/Object;

    .line 85
    .line 86
    iput-wide v4, p4, Ll23/l;->CG:J

    .line 87
    .line 88
    iput-wide p1, p4, Ll23/l;->CH:J

    .line 89
    .line 90
    const/4 v1, 0x2

    .line 91
    iput-byte v1, p4, Ll23/l;->CK:B

    .line 92
    .line 93
    invoke-virtual {v0, p4}, Lk78/c;->Z(Lp58/f;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    if-eq v0, v8, :cond_3

    .line 98
    .line 99
    :goto_2
    iget-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->BN:Ll23/r;

    .line 100
    .line 101
    iget-object v6, v0, Ll23/r;->BJ:Ll23/w;

    .line 102
    .line 103
    iget-object v7, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->C:Ll23/h;

    .line 104
    .line 105
    iput-object p3, p4, Ll23/l;->CL:Ljava/lang/Object;

    .line 106
    .line 107
    iput-object v3, p4, Ll23/l;->CM:Ljava/lang/Object;

    .line 108
    .line 109
    iput-wide v4, p4, Ll23/l;->CG:J

    .line 110
    .line 111
    iput-wide p1, p4, Ll23/l;->CH:J

    .line 112
    .line 113
    iput-byte v2, p4, Ll23/l;->CK:B

    .line 114
    .line 115
    new-instance v0, Lk88/db;

    .line 116
    .line 117
    const/16 v1, 0x1a

    .line 118
    .line 119
    invoke-direct {v0, v6, v10, p4, v1}, Lk88/db;-><init>(Ljava/lang/Object;ZLp58/f;B)V

    .line 120
    .line 121
    .line 122
    invoke-virtual {v6, v7, v0}, Ll23/w;->F(Ll23/h;Lk88/db;)Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object v6

    .line 126
    if-ne v6, v8, :cond_4

    .line 127
    .line 128
    :cond_3
    return-object v8

    .line 129
    :cond_4
    :goto_3
    check-cast v6, Ll23/v;

    .line 130
    .line 131
    :try_start_0
    new-instance v7, Lk63/cl;

    .line 132
    .line 133
    invoke-direct {v7, p0}, Lk63/cl;-><init>(Lcom/anthropic/voice/internal/dictation/offline/b;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 134
    .line 135
    .line 136
    :try_start_1
    iget-object v9, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->F:Ll28/m;

    .line 137
    .line 138
    monitor-enter v9
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_3
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 139
    :try_start_2
    iget-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B:Ll21/bk;

    .line 140
    .line 141
    invoke-virtual {v0}, Ll21/bk;->H3()Z

    .line 142
    .line 143
    .line 144
    move-result v0

    .line 145
    if-nez v0, :cond_5

    .line 146
    .line 147
    iget-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B7:Ljava/lang/Integer;

    .line 148
    .line 149
    if-nez v0, :cond_5

    .line 150
    .line 151
    iget-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->G:Ll23/q;

    .line 152
    .line 153
    sget-object v1, Ll23/q;->CG:Ll23/q;

    .line 154
    .line 155
    if-ne v0, v1, :cond_5

    .line 156
    .line 157
    iget v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->R:I

    .line 158
    .line 159
    invoke-virtual {p0, v0, v7, v6}, Lcom/anthropic/voice/internal/dictation/offline/b;->B2(ILk63/cl;Ll23/v;)Ll23/j;

    .line 160
    .line 161
    .line 162
    move-result-object v0

    .line 163
    iput-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->B2:Ll23/j;

    .line 164
    .line 165
    iput-object v0, v3, Lp70/b7;->CF:Ljava/lang/Object;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 166
    .line 167
    const/4 v0, 0x0

    .line 168
    goto :goto_4

    .line 169
    :catchall_0
    move-exception v0

    .line 170
    goto :goto_6

    .line 171
    :cond_5
    const/4 v0, 0x1

    .line 172
    :goto_4
    :try_start_3
    monitor-exit v9

    .line 173
    if-eqz v0, :cond_6

    .line 174
    .line 175
    iget-object v0, v7, Lk63/cl;->CH:Ljava/lang/Object;

    .line 176
    .line 177
    check-cast v0, Ll23/bg;

    .line 178
    .line 179
    invoke-static {v0}, Ll19/tk;->N(Ll23/bg;)V
    :try_end_3
    .catch Ljava/util/concurrent/CancellationException; {:try_start_3 .. :try_end_3} :catch_0
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 180
    .line 181
    .line 182
    iget-object p0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->BN:Ll23/r;

    .line 183
    .line 184
    iget-object v0, p0, Ll23/r;->BJ:Ll23/w;

    .line 185
    .line 186
    invoke-virtual {v0, v6}, Ll23/w;->D(Ll23/v;)V

    .line 187
    .line 188
    .line 189
    return-object v10

    .line 190
    :catchall_1
    move-exception v0

    .line 191
    goto :goto_9

    .line 192
    :catch_0
    move-exception v3

    .line 193
    goto :goto_8

    .line 194
    :cond_6
    iget-object v7, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->BN:Ll23/r;

    .line 195
    .line 196
    :goto_5
    iget-object v0, v7, Ll23/r;->BJ:Ll23/w;

    .line 197
    .line 198
    invoke-virtual {v0, v6}, Ll23/w;->D(Ll23/v;)V

    .line 199
    .line 200
    .line 201
    goto/16 :goto_0

    .line 202
    .line 203
    :goto_6
    :try_start_4
    monitor-exit v9

    .line 204
    throw v0
    :try_end_4
    .catch Ljava/util/concurrent/CancellationException; {:try_start_4 .. :try_end_4} :catch_0
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_3
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 205
    :catch_1
    const/4 v7, 0x0

    .line 206
    goto :goto_7

    .line 207
    :catch_2
    move-exception v3

    .line 208
    const/4 v7, 0x0

    .line 209
    goto :goto_8

    .line 210
    :catch_3
    :goto_7
    if-eqz v7, :cond_7

    .line 211
    .line 212
    :try_start_5
    iget-object v0, v7, Lk63/cl;->CH:Ljava/lang/Object;

    .line 213
    .line 214
    check-cast v0, Ll23/bg;

    .line 215
    .line 216
    if-eqz v0, :cond_7

    .line 217
    .line 218
    invoke-static {v0}, Ll19/tk;->P(Ll23/bg;)V

    .line 219
    .line 220
    .line 221
    :cond_7
    iget-object v7, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->BN:Ll23/r;

    .line 222
    .line 223
    iget-object v0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->C:Ll23/h;

    .line 224
    .line 225
    iget-wide p1, v0, Ll23/h;->H:J

    .line 226
    .line 227
    goto :goto_5

    .line 228
    :goto_8
    if-eqz v7, :cond_8

    .line 229
    .line 230
    iget-object v0, v7, Lk63/cl;->CH:Ljava/lang/Object;

    .line 231
    .line 232
    check-cast v0, Ll23/bg;

    .line 233
    .line 234
    if-eqz v0, :cond_8

    .line 235
    .line 236
    invoke-static {v0}, Ll19/tk;->P(Ll23/bg;)V

    .line 237
    .line 238
    .line 239
    :cond_8
    throw v3
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 240
    :goto_9
    iget-object p0, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->BN:Ll23/r;

    .line 241
    .line 242
    iget-object v1, p0, Ll23/r;->BJ:Ll23/w;

    .line 243
    .line 244
    invoke-virtual {v1, v6}, Ll23/w;->D(Ll23/v;)V

    .line 245
    .line 246
    .line 247
    throw v0

    .line 248
    :cond_9
    check-cast v6, Ll23/j;

    .line 249
    .line 250
    new-instance v0, Ll19/dh;

    .line 251
    .line 252
    iget-object v1, p0, Lcom/anthropic/voice/internal/dictation/offline/b;->BN:Ll23/r;

    .line 253
    .line 254
    const/4 v3, 0x5

    .line 255
    invoke-direct {v0, p0, v6, v1, v3}, Ll19/dh;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 256
    .line 257
    .line 258
    invoke-static {p3, v10, v10, v0, v2}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    .line 259
    .line 260
    .line 261
    move-result-object v0

    .line 262
    iput-object v0, v6, Ll23/j;->B3:Lp90/cx;

    .line 263
    .line 264
    new-instance v0, Ll23/m;

    .line 265
    .line 266
    invoke-direct {v0, p0, v6, v10}, Ll23/m;-><init>(Lcom/anthropic/voice/internal/dictation/offline/b;Ll23/j;B)V

    .line 267
    .line 268
    .line 269
    invoke-static {p3, v10, v10, v0, v2}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    .line 270
    .line 271
    .line 272
    move-result-object v0

    .line 273
    iput-object v0, v6, Ll23/j;->B2:Lp90/cx;

    .line 274
    .line 275
    return-object v6
.end method
