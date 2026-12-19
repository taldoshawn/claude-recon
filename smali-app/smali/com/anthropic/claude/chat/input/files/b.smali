.class public final Lcom/anthropic/claude/chat/input/files/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Le38/hw;


# instance fields
.field public final C:Landroid/content/Context;

.field public final D:Le38/fk;

.field public final F:Li71/f;

.field public final G:Lq00/d;


# direct methods
.method public constructor <init>(Landroid/content/Context;Le38/fk;Li71/f;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/chat/input/files/b;->C:Landroid/content/Context;

    iput-object p2, p0, Lcom/anthropic/claude/chat/input/files/b;->D:Le38/fk;

    iput-object p3, p0, Lcom/anthropic/claude/chat/input/files/b;->F:Li71/f;

    new-instance v0, Lq00/d;

    invoke-direct {v0}, Lq00/d;-><init>()V

    iput-object v0, p0, Lcom/anthropic/claude/chat/input/files/b;->G:Lq00/d;

    return-void
.end method


# virtual methods
.method public final B(Ljava/lang/String;Ljava/lang/String;ILp69/g;Lp58/f;)Ljava/lang/Object;
    .locals 2

    .line 1
    new-instance v0, Le32/mx;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, p0, p5, v1}, Le32/mx;-><init>(Ljava/lang/Object;Lp58/f;B)V

    .line 5
    .line 6
    .line 7
    move-object p5, v0

    .line 8
    invoke-virtual/range {p0 .. p5}, Lcom/anthropic/claude/chat/input/files/b;->D(Ljava/lang/String;Ljava/lang/String;ILp69/g;Le32/mx;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    return-object v0
.end method

.method public final C(Ljava/lang/String;Lq41/bf;ILp69/g;Le38/fx;)Ljava/lang/Object;
    .locals 14

    move-object/from16 v8, p5

    iget-object v4, v8, Le38/fx;->JX:Ljava/lang/Object;

    iget-byte v0, v8, Le38/fx;->K0:B

    sget-object v6, Lp59/b;->CF:Lp59/b;

    if-eqz v0, :cond_1

    iget v12, v8, Le38/fx;->CP:I

    const/4 v1, 0x1

    if-eq v0, v1, :cond_0

    iget-object v3, v8, Le38/fx;->CH:Landroidx/media3/transformer/bs;

    :try_start_0
    invoke-static {v4}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_3

    :catchall_0
    move-exception v0

    goto/16 :goto_4

    :cond_0
    iget v11, v8, Le38/fx;->CN:I

    iget v13, v8, Le38/fx;->CM:I

    iget v7, v8, Le38/fx;->CL:I

    iget v0, v8, Le38/fx;->CK:I

    move/from16 p3, v0

    iget-object v5, v8, Le38/fx;->CJ:Lb60/n;

    iget-object v3, v8, Le38/fx;->CH:Landroidx/media3/transformer/bs;

    iget-object v9, v8, Le38/fx;->CG:Lp90/z;

    iget-object v0, v8, Le38/fx;->CF:Lp69/g;

    move-object/from16 p4, v0

    :try_start_1
    invoke-static {v4}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto/16 :goto_2

    :catchall_1
    move-exception v0

    goto/16 :goto_4

    :cond_1
    invoke-static {v4}, Lp51/j;->F(Ljava/lang/Object;)V

    invoke-static {}, Lp90/b9;->C()Lp90/b0;

    move-result-object v9

    sget-object v0, Lb60/j;->CV:Lb58/f8;

    const-string v5, "video/avc"

    invoke-virtual {v0, v5}, Lb58/f8;->R(Ljava/lang/String;)Lo51/c0;

    move-result-object v3

    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    const/4 v7, 0x0

    if-nez v0, :cond_3

    invoke-virtual {v3}, Ljava/util/AbstractCollection;->size()I

    move-result v10

    const/4 v4, 0x0

    :cond_2
    if-ge v4, v10, :cond_3

    invoke-interface {v3, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    add-int/lit8 v4, v4, 0x1

    check-cast v0, Landroid/media/MediaCodecInfo;

    const/4 v1, 0x2

    invoke-static {v0, v5, v1}, Lb60/k;->K(Landroid/media/MediaCodecInfo;Ljava/lang/String;I)Z

    move-result v0

    if-eqz v0, :cond_2

    const/4 v7, 0x1

    :cond_3
    if-nez v7, :cond_5

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1f

    if-lt v0, v1, :cond_5

    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_5

    invoke-virtual {v3}, Ljava/util/AbstractCollection;->size()I

    move-result v10

    const/4 v4, 0x0

    :cond_4
    if-ge v4, v10, :cond_5

    invoke-interface {v3, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    add-int/lit8 v4, v4, 0x1

    check-cast v0, Landroid/media/MediaCodecInfo;

    const-string v1, "qp-bounds"

    invoke-static {v0, v5, v1}, Lb60/k;->L(Landroid/media/MediaCodecInfo;Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    const/4 v13, 0x1

    if-nez v0, :cond_4

    goto :goto_0

    :cond_5
    const/4 v13, 0x0

    :goto_0
    move/from16 v11, p3

    if-eqz v13, :cond_6

    mul-int/lit8 v0, p3, 0x5

    div-int/lit8 v11, v0, 0x6

    :cond_6
    const v12, 0x7fffffff

    if-nez v7, :cond_7

    div-int/lit8 v12, v11, 0x3

    :cond_7
    new-instance v3, Landroidx/media3/transformer/v$b;

    iget-object v1, p0, Lcom/anthropic/claude/chat/input/files/b;->C:Landroid/content/Context;

    invoke-direct {v3, v1}, Landroidx/media3/transformer/v$b;-><init>(Landroid/content/Context;)V

    new-instance v4, Landroidx/media3/transformer/c1$b;

    invoke-direct {v4}, Landroidx/media3/transformer/c1$b;-><init>()V

    invoke-virtual {v4, v11}, Landroidx/media3/transformer/c1$b;->C(I)V

    const/4 v0, 0x2

    if-nez v7, :cond_8

    const/4 v0, 0x1

    :cond_8
    invoke-virtual {v4, v0}, Landroidx/media3/transformer/c1$b;->D(I)V

    invoke-virtual {v4}, Landroidx/media3/transformer/c1$b;->B()Landroidx/media3/transformer/c1;

    move-result-object v0

    invoke-virtual {v3, v0}, Landroidx/media3/transformer/v$b;->D(Landroidx/media3/transformer/c1;)V

    new-instance v0, Lb60/b$b;

    invoke-direct {v0}, Lb60/b$b;-><init>()V

    invoke-virtual {v0}, Lb60/b$b;->C()V

    invoke-virtual {v0}, Lb60/b$b;->B()Lb60/b;

    move-result-object v0

    invoke-virtual {v3, v0}, Landroidx/media3/transformer/v$b;->C(Lb60/b;)V

    invoke-virtual {v3}, Landroidx/media3/transformer/v$b;->B()Landroidx/media3/transformer/v;

    move-result-object p0

    new-instance v10, Landroidx/media3/transformer/bs$b;

    invoke-direct {v10, v1}, Landroidx/media3/transformer/bs$b;-><init>(Landroid/content/Context;)V

    invoke-virtual {v10}, Landroidx/media3/transformer/bs$b;->K()V

    invoke-virtual {v10}, Landroidx/media3/transformer/bs$b;->F()V

    new-instance v0, Landroidx/media3/transformer/b6$b;

    new-instance v2, Landroidx/media3/transformer/q$b;

    invoke-direct {v2, v1}, Landroidx/media3/transformer/q$b;-><init>(Landroid/content/Context;)V

    invoke-virtual {v2}, Landroidx/media3/transformer/q$b;->B()Landroidx/media3/transformer/q;

    move-result-object v2

    invoke-static {v1}, Le38/g2;->C(Landroid/content/Context;)Lb19/r;

    move-result-object v3

    new-instance v5, Le38/b1;

    invoke-direct {v5}, Le38/b1;-><init>()V

    const/4 v4, 0x0

    invoke-direct/range {v0 .. v5}, Landroidx/media3/transformer/b6$b;-><init>(Landroid/content/Context;Landroidx/media3/transformer/k$b;Lb19/bh;Landroid/media/metrics/LogSessionId;Lb14/j;)V

    invoke-virtual {v10, v0}, Landroidx/media3/transformer/bs$b;->D(Landroidx/media3/transformer/b$c;)V

    new-instance v0, Le38/b0;

    invoke-direct {v0, p0}, Le38/b0;-><init>(Landroidx/media3/transformer/v;)V

    invoke-virtual {v10, v0}, Landroidx/media3/transformer/bs$b;->G(Landroidx/media3/transformer/k$c;)V

    new-instance v0, Landroidx/media3/transformer/bk$b;

    new-instance v1, Lb58/f8;

    const/16 v2, 0x15

    invoke-direct {v1, v2}, Lb58/f8;-><init>(B)V

    invoke-direct {v0, v1}, Landroidx/media3/transformer/bk$b;-><init>(Landroidx/media3/transformer/bk$c;)V

    invoke-virtual {v10, v0}, Landroidx/media3/transformer/bs$b;->H(Lb57/k;)V

    invoke-virtual {v10}, Landroidx/media3/transformer/bs$b;->J()V

    new-instance v0, Le38/fz;

    invoke-direct {v0, v9}, Le38/fz;-><init>(Lp90/b0;)V

    invoke-virtual {v10, v0}, Landroidx/media3/transformer/bs$b;->B(Landroidx/media3/transformer/bs$d;)V

    invoke-virtual {v10}, Landroidx/media3/transformer/bs$b;->C()Landroidx/media3/transformer/bs;

    move-result-object v3

    new-instance v4, Landroidx/media3/transformer/z$b;

    new-instance v0, Lb05/bq;

    invoke-direct {v0}, Lb05/bq;-><init>()V

    invoke-static {p1}, Lf07/bv;->C7(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object p1

    invoke-virtual {v0, p1}, Lb05/bq;->F(Landroid/net/Uri;)V

    invoke-virtual {v0}, Lb05/bq;->D()V

    invoke-virtual {v0}, Lb05/bq;->B()Lb05/c5;

    move-result-object v0

    invoke-direct {v4, v0}, Landroidx/media3/transformer/z$b;-><init>(Lb05/c5;)V

    invoke-virtual {v4}, Landroidx/media3/transformer/z$b;->D()V

    new-instance v0, Lb60/g;

    new-instance v1, Le38/gw;

    invoke-direct {v1, v12}, Le38/gw;-><init>(I)V

    invoke-static {v1}, Lp52/v;->S(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    sget-object v2, Lp52/b9;->CF:Lp52/b9;

    invoke-direct {v0, v2, v1}, Lb60/g;-><init>(Ljava/util/List;Ljava/util/List;)V

    invoke-virtual {v4, v0}, Landroidx/media3/transformer/z$b;->C(Lb60/g;)V

    invoke-virtual {v4}, Landroidx/media3/transformer/z$b;->B()Landroidx/media3/transformer/z;

    move-result-object v0

    new-instance v1, Landroidx/media3/transformer/b0$b;

    filled-new-array {v0}, [Landroidx/media3/transformer/z;

    move-result-object v0

    invoke-direct {v1, v0}, Landroidx/media3/transformer/b0$b;-><init>([Landroidx/media3/transformer/z;)V

    invoke-virtual {v1}, Landroidx/media3/transformer/b0$b;->B()Landroidx/media3/transformer/b0;

    move-result-object v0

    :try_start_2
    new-instance v4, Landroidx/media3/transformer/l$b;

    const/4 v1, 0x0

    new-array v1, v1, [Landroidx/media3/transformer/b0;

    invoke-direct {v4, v0, v1}, Landroidx/media3/transformer/l$b;-><init>(Landroidx/media3/transformer/b0;[Landroidx/media3/transformer/b0;)V

    invoke-virtual {v4}, Landroidx/media3/transformer/l$b;->C()V

    invoke-virtual {v4}, Landroidx/media3/transformer/l$b;->B()Landroidx/media3/transformer/l;

    move-result-object v0

    move-object/from16 v1, p2

    iget-object v1, v1, Lq41/bf;->CF:Lq41/p;

    invoke-virtual {v1}, Lq41/p;->B3()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v3, v0, v1}, Landroidx/media3/transformer/bs;->H(Landroidx/media3/transformer/l;Ljava/lang/String;)V

    new-instance v5, Lb60/n;

    invoke-direct {v5}, Lb60/n;-><init>()V

    :cond_9
    :goto_1
    invoke-static {}, Le38/g2;->B()J

    move-result-wide p0

    new-instance v4, Ld71/rp;

    const/4 v0, 0x1

    invoke-direct {v4, v9, v0}, Ld71/rp;-><init>(Lp90/z;B)V

    move-object/from16 v1, p4

    iput-object v1, v8, Le38/fx;->CF:Lp69/g;

    iput-object v9, v8, Le38/fx;->CG:Lp90/z;

    iput-object v3, v8, Le38/fx;->CH:Landroidx/media3/transformer/bs;

    iput-object v5, v8, Le38/fx;->CJ:Lb60/n;

    move/from16 v1, p3

    iput v1, v8, Le38/fx;->CK:I

    iput v7, v8, Le38/fx;->CL:I

    iput v13, v8, Le38/fx;->CM:I

    iput v11, v8, Le38/fx;->CN:I

    iput v12, v8, Le38/fx;->CP:I

    iput-byte v0, v8, Le38/fx;->K0:B

    invoke-static {p0, p1, v4, v8}, Lp90/b9;->C2(JLp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v4

    if-eq v4, v6, :cond_b

    :goto_2
    const/4 v1, 0x2

    if-nez v4, :cond_a

    invoke-virtual {v3, v5}, Landroidx/media3/transformer/bs;->D(Lb60/n;)I

    move-result v0

    if-ne v0, v1, :cond_9

    iget v0, v5, Lb60/n;->B:I

    int-to-float v0, v0

    const/high16 v1, 0x42c80000    # 100.0f

    div-float/2addr v0, v1

    new-instance v1, Ljava/lang/Float;

    invoke-direct {v1, v0}, Ljava/lang/Float;-><init>(F)V

    move-object/from16 v0, p4

    invoke-interface {v0, v1}, Lp69/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1

    :catchall_2
    move-exception v0

    goto :goto_4

    :cond_a
    const/4 v0, 0x0

    iput-object v0, v8, Le38/fx;->CF:Lp69/g;

    iput-object v0, v8, Le38/fx;->CG:Lp90/z;

    iput-object v3, v8, Le38/fx;->CH:Landroidx/media3/transformer/bs;

    iput-object v0, v8, Le38/fx;->CJ:Lb60/n;

    move/from16 v0, p3

    iput v0, v8, Le38/fx;->CK:I

    iput v7, v8, Le38/fx;->CL:I

    iput v13, v8, Le38/fx;->CM:I

    iput v11, v8, Le38/fx;->CN:I

    iput v12, v8, Le38/fx;->CP:I

    iput-byte v1, v8, Le38/fx;->K0:B

    check-cast v9, Lp90/b0;

    invoke-virtual {v9, v8}, Lp90/cm;->V(Lp58/f;)Ljava/lang/Object;

    move-result-object v4
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    if-ne v4, v6, :cond_c

    :cond_b
    return-object v6

    :cond_c
    :goto_3
    :try_start_3
    check-cast v4, Landroidx/media3/transformer/b8;

    iget v0, v4, Landroidx/media3/transformer/b8;->P:I
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    if-eqz v0, :cond_d

    :try_start_4
    invoke-virtual {v3}, Landroidx/media3/transformer/bs;->C()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    :catchall_3
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0

    :cond_d
    :try_start_5
    new-instance v0, Lcom/anthropic/claude/chat/input/files/NoVideoTrackException;

    invoke-direct {v0}, Lcom/anthropic/claude/chat/input/files/NoVideoTrackException;-><init>()V

    throw v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    :goto_4
    :try_start_6
    invoke-virtual {v3}, Landroidx/media3/transformer/bs;->C()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    :catchall_4
    throw v0
.end method

.method public final D(Ljava/lang/String;Ljava/lang/String;ILp69/g;Le32/mx;)Ljava/lang/Object;
    .locals 10

    move-object v1, p0

    move-object v2, p2

    move-object v4, p1

    move-object p0, p5

    const-string p2, "Media3VideoShrinker: could not shrink a video: "

    iget-object v3, p0, Le32/mx;->CJ:Ljava/lang/Object;

    iget-byte v0, p0, Le32/mx;->CK:B

    sget-object p5, Lp59/b;->CF:Lp59/b;

    const/4 v5, 0x1

    const/4 v6, 0x0

    if-eqz v0, :cond_1

    iget p3, p0, Le32/mx;->CH:I

    if-eq v0, v5, :cond_0

    iget-object v9, p0, Le32/mx;->CP:Ljava/lang/Object;

    check-cast v9, Landroid/os/HandlerThread;

    iget-object v8, p0, Le32/mx;->CN:Ljava/lang/Object;

    check-cast v8, Lq00/b;

    move-object v7, v8

    :try_start_0
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception v0

    goto/16 :goto_6

    :catch_0
    move-exception v3

    goto/16 :goto_3

    :catch_1
    move-exception v0

    goto/16 :goto_5

    :cond_0
    iget-object v8, p0, Le32/mx;->CN:Ljava/lang/Object;

    check-cast v8, Lq00/b;

    iget-object p4, p0, Le32/mx;->CM:Ljava/lang/Object;

    check-cast p4, Lp69/g;

    iget-object v2, p0, Le32/mx;->CL:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    iget-object v4, p0, Le32/mx;->CG:Ljava/lang/Object;

    check-cast v4, Ljava/lang/String;

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    goto :goto_0

    :cond_1
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    iput-object p1, p0, Le32/mx;->CG:Ljava/lang/Object;

    iput-object v2, p0, Le32/mx;->CL:Ljava/lang/Object;

    iput-object p4, p0, Le32/mx;->CM:Ljava/lang/Object;

    iget-object v8, v1, Lcom/anthropic/claude/chat/input/files/b;->G:Lq00/d;

    iput-object v8, p0, Le32/mx;->CN:Ljava/lang/Object;

    iput p3, p0, Le32/mx;->CH:I

    iput-byte v5, p0, Le32/mx;->CK:B

    invoke-virtual {v8, v6, p0}, Lq00/d;->B(Ljava/lang/Object;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    move-object v3, p5

    if-eq v0, v3, :cond_2

    :goto_0
    :try_start_1
    new-instance v9, Landroid/os/HandlerThread;

    const-string v0, "VideoShrinker"

    invoke-direct {v9, v0}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;)V

    invoke-virtual {v9}, Ljava/lang/Thread;->start()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_3

    :try_start_2
    iget-object v7, v1, Lcom/anthropic/claude/chat/input/files/b;->D:Le38/fk;

    new-instance v3, Landroid/os/Handler;

    invoke-virtual {v9}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-direct {v3, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    sget v0, Lp91/f;->B:I

    new-instance p1, Lp91/d;

    invoke-direct {p1, v3, v6, v6}, Lp91/d;-><init>(Landroid/os/Handler;Ljava/lang/String;Z)V

    new-instance v0, Le38/g1;

    move-object v3, v4

    move v4, p3

    move-object v5, p4

    invoke-direct/range {v0 .. v6}, Le38/g1;-><init>(Lcom/anthropic/claude/chat/input/files/b;Ljava/lang/String;Ljava/lang/String;ILp69/g;Lp58/f;)V

    iput-object v6, p0, Le32/mx;->CG:Ljava/lang/Object;

    iput-object v6, p0, Le32/mx;->CL:Ljava/lang/Object;

    iput-object v6, p0, Le32/mx;->CM:Ljava/lang/Object;

    iput-object v8, p0, Le32/mx;->CN:Ljava/lang/Object;

    iput-object v9, p0, Le32/mx;->CP:Ljava/lang/Object;

    iput p3, p0, Le32/mx;->CH:I

    const/4 v1, 0x2

    iput-byte v1, p0, Le32/mx;->CK:B

    new-instance v1, Le32/jc;

    const/16 v2, 0x9

    invoke-direct {v1, v7, p0, v2}, Le32/jc;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {v7, p1, v0, v1}, Le38/fk;->R(Lp90/b4;Lp69/k;Le32/jc;)Ljava/lang/Object;

    move-result-object v3
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_3
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    move-object v0, p5

    if-ne v3, v0, :cond_3

    :cond_2
    return-object p5

    :cond_3
    :goto_1
    move-object v7, v8

    :try_start_3
    check-cast v3, Le39/r;
    :try_end_3
    .catch Ljava/util/concurrent/CancellationException; {:try_start_3 .. :try_end_3} :catch_1
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :try_start_4
    invoke-virtual {v9}, Landroid/os/HandlerThread;->quitSafely()Z
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    goto :goto_4

    :catchall_1
    move-exception v0

    goto :goto_7

    :goto_2
    move-object v7, v8

    goto :goto_3

    :catchall_2
    move-exception v0

    goto :goto_6

    :catch_2
    move-exception v3

    goto :goto_2

    :catch_3
    move-exception v0

    goto :goto_5

    :goto_3
    :try_start_5
    instance-of v0, v3, Landroidx/media3/transformer/ExportException;

    const/4 v1, 0x0

    if-eqz v0, :cond_4

    move-object v1, v3

    check-cast v1, Landroidx/media3/transformer/ExportException;

    :cond_4
    const/4 v0, 0x0

    if-eqz v1, :cond_5

    invoke-virtual {v1}, Landroidx/media3/transformer/ExportException;->H()Ljava/lang/String;

    move-result-object v0

    :cond_5
    invoke-static {v3}, Li3/b;->B4(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v1

    filled-new-array {v0, v1}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lp52/t;->C0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/16 v5, 0x3f

    invoke-static/range {v0 .. v5}, Lp52/b2;->C9(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lp69/g;I)Ljava/lang/String;

    move-result-object v0

    new-instance v3, Lcom/anthropic/claude/core/telemetry/SilentException;

    invoke-virtual {p2, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v3, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    sget-object v0, Lg59/z;->CG:Lg59/z;

    const/4 v1, 0x6

    invoke-static {v3, v0, v6, v1}, Lcom/anthropic/claude/core/telemetry/SilentException;->B(Lcom/anthropic/claude/core/telemetry/SilentException;Lg59/z;Ljava/util/List;I)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    :try_start_6
    invoke-virtual {v9}, Landroid/os/HandlerThread;->quitSafely()Z
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    const/4 v3, 0x0

    :goto_4
    invoke-interface {v7, v6}, Lq00/b;->S(Ljava/lang/Object;)V

    return-object v3

    :goto_5
    :try_start_7
    throw v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    :goto_6
    :try_start_8
    invoke-virtual {v9}, Landroid/os/HandlerThread;->quitSafely()Z

    throw v0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_1

    :catchall_3
    move-exception v0

    :goto_7
    invoke-interface {v8, v6}, Lq00/b;->S(Ljava/lang/Object;)V

    throw v0
.end method
