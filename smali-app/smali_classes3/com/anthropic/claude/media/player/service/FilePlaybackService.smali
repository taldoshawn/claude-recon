.class public final Lcom/anthropic/claude/media/player/service/FilePlaybackService;
.super Landroidx/media3/session/MediaSessionService;
.source "SourceFile"

# interfaces
.implements Lg16/p;


# static fields
.field public static final synthetic KF:I


# instance fields
.field public JZ:Lb14/bc_;

.field public K0:Lb58/cz;

.field public K1:Z

.field public K2:I

.field public final K3:Lp51/p;

.field public K4:Lg02/cr;

.field public K5:Lp90/cx;

.field public final K6:Li06/h;

.field public final K7:Landroid/os/Handler;

.field public K8:Z

.field public K9:Z

.field public KB:I

.field public KC:Li06/g;

.field public final KD:Li06/c;


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Landroidx/media3/session/MediaSessionService;-><init>()V

    new-instance v0, Lh98/v;

    invoke-direct {v0, p0}, Lh98/v;-><init>(Lcom/anthropic/claude/media/player/service/FilePlaybackService;)V

    invoke-static {v0}, Lp51/j;->D(Lp69/b;)Lp51/p;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->K3:Lp51/p;

    new-instance v0, Li06/h;

    invoke-direct {v0, p0}, Li06/h;-><init>(Lcom/anthropic/claude/media/player/service/FilePlaybackService;)V

    iput-object v0, p0, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->K6:Li06/h;

    new-instance v0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object v0, p0, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->K7:Landroid/os/Handler;

    new-instance v0, Li06/c;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Li06/c;-><init>(Lcom/anthropic/claude/media/player/service/FilePlaybackService;B)V

    iput-object v0, p0, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->KD:Li06/c;

    return-void
.end method


# virtual methods
.method public final B0(Li06/b0;Ljava/lang/Object;Lp69/g;Lp69/g;Lp69/g;Lp69/j;)I
    .locals 18

    move-object/from16 v12, p1

    iget-object v11, v12, Li06/b0;->JX:Ljava/lang/String;

    move-object/from16 v8, p0

    iget-object v9, v8, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->K4:Lg02/cr;

    sget-object v1, Li05/f0;->CF:Li05/f0;

    iget-object v0, v8, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->K3:Lp51/p;

    move-object/from16 v17, v0

    const-string v16, "player"

    const/4 v7, 0x1

    const/4 v15, 0x0

    if-eqz v9, :cond_d

    iget-object v0, v9, Lg02/cr;->C:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    invoke-static {v0, v11}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_d

    iget-object v0, v8, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->JZ:Lb14/bc_;

    if-eqz v0, :cond_c

    invoke-virtual {v0}, Lb14/bc_;->C5()Lb05/f8;

    move-result-object v0

    invoke-virtual {v0}, Lb05/f8;->S()I

    move-result v0

    if-lez v0, :cond_d

    iget-object v0, v8, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->JZ:Lb14/bc_;

    if-eqz v0, :cond_b

    invoke-virtual {v0}, Lb14/bc_;->FM()V

    iget-object v0, v0, Lb14/bc_;->CH:Lb14/cb;

    iget-object v13, v0, Lb14/cb;->H:Landroidx/media3/exoplayer/ExoPlaybackException;

    if-eqz v13, :cond_8

    iget-object v10, v9, Lg02/cr;->L:Ljava/lang/Object;

    check-cast v10, Li05/dm;

    if-eqz v10, :cond_3

    iget-object v0, v8, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->JZ:Lb14/bc_;

    if-eqz v0, :cond_2

    invoke-static {v0}, Li05/cs;->R(Lb05/cp;)Z

    move-result v2

    iget-object v0, v8, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->JZ:Lb14/bc_;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Lb14/bc_;->DS()J

    move-result-wide v3

    iget-object v0, v8, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->JZ:Lb14/bc_;

    if-eqz v0, :cond_0

    invoke-static {v0}, Li05/cs;->N(Lb05/cp;)Ljava/lang/Long;

    move-result-object v5

    iget-boolean v0, v10, Li05/dm;->C:Z

    if-nez v0, :cond_3

    iget-object v0, v10, Li05/dm;->B:Li05/f2;

    iget-object v6, v10, Li05/dm;->J:Li05/ct;

    invoke-virtual {v0, v15}, Li05/f2;->B(Z)V

    invoke-virtual/range {v0 .. v6}, Li05/f2;->D(Li05/f0;ZJLjava/lang/Long;Li05/ct;)V

    iput-boolean v7, v10, Li05/dm;->C:Z

    goto :goto_0

    :cond_0
    invoke-static/range {v16 .. v16}, Lp70/q;->M(Ljava/lang/String;)V

    throw v15

    :cond_1
    invoke-static/range {v16 .. v16}, Lp70/q;->M(Ljava/lang/String;)V

    throw v15

    :cond_2
    invoke-static/range {v16 .. v16}, Lp70/q;->M(Ljava/lang/String;)V

    throw v15

    :cond_3
    :goto_0
    iput-object v15, v9, Lg02/cr;->L:Ljava/lang/Object;

    iput-object v15, v9, Lg02/cr;->H:Ljava/lang/Object;

    iput-object v15, v9, Lg02/cr;->J:Ljava/lang/Object;

    iget v0, v13, Landroidx/media3/common/PlaybackException;->CF:I

    const/16 v1, 0x7d1

    if-eq v0, v1, :cond_4

    const/16 v1, 0x7d2

    if-eq v0, v1, :cond_4

    iget-object v0, v12, Li06/b0;->JZ:Ljava/lang/String;

    iget-object v1, v12, Li06/b0;->K0:Lq20/k;

    new-instance v2, Li06/b0;

    invoke-direct {v2, v11, v0, v1, v15}, Li06/b0;-><init>(Ljava/lang/String;Ljava/lang/String;Lq20/k;Ljava/lang/Long;)V

    invoke-virtual {v8, v2}, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->Z(Li06/b0;)V

    goto :goto_1

    :cond_4
    iget-object v0, v8, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->JZ:Lb14/bc_;

    if-eqz v0, :cond_7

    invoke-virtual {v0, v15}, Lb14/bc_;->BR(Z)V

    iget-object v0, v8, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->JZ:Lb14/bc_;

    if-eqz v0, :cond_6

    invoke-virtual {v0}, Lb14/bc_;->T()V

    :goto_1
    iget-object v0, v8, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->K5:Lp90/cx;

    if-eqz v0, :cond_5

    invoke-virtual {v0, v15}, Lp90/cm;->J(Ljava/util/concurrent/CancellationException;)V

    :cond_5
    invoke-virtual/range {v17 .. v17}, Lp51/p;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp90/b8;

    new-instance v1, Lh93/c4;

    const/16 v2, 0x8

    invoke-direct {v1, v8, v9, v2}, Lh93/c4;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    const/4 v2, 0x3

    invoke-static {v0, v15, v15, v1, v2}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    move-result-object v0

    iput-object v0, v8, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->K5:Lp90/cx;

    goto :goto_2

    :cond_6
    invoke-static/range {v16 .. v16}, Lp70/q;->M(Ljava/lang/String;)V

    throw v15

    :cond_7
    invoke-static/range {v16 .. v16}, Lp70/q;->M(Ljava/lang/String;)V

    throw v15

    :cond_8
    :goto_2
    move-object/from16 v4, p4

    iput-object v4, v9, Lg02/cr;->D:Ljava/lang/Object;

    move-object/from16 v3, p5

    iput-object v3, v9, Lg02/cr;->F:Ljava/lang/Object;

    move-object/from16 v0, p6

    iput-object v0, v9, Lg02/cr;->G:Ljava/lang/Object;

    iget-object v0, v9, Lg02/cr;->K:Ljava/lang/Object;

    check-cast v0, Ljava/util/LinkedHashMap;

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    move-object/from16 v2, p2

    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    check-cast p3, Li05/n;

    invoke-virtual/range {v17 .. v17}, Lp51/p;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp90/b8;

    new-instance v1, Lh34/km;

    move-object/from16 v2, p3

    const/16 v5, 0xc

    invoke-direct {v1, v2, v9, v8, v5}, Lh34/km;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    const/4 v2, 0x2

    invoke-static {v0, v15, v2, v1, v7}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    move-result-object v0

    iget-object v1, v9, Lg02/cr;->M:Ljava/io/Serializable;

    check-cast v1, Ljava/util/LinkedHashSet;

    invoke-interface {v1, v0}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    invoke-virtual {v0}, Lp90/cm;->C4()Z

    iget-object v0, v9, Lg02/cr;->H:Ljava/lang/Object;

    check-cast v0, Li05/cp;

    if-eqz v0, :cond_9

    invoke-interface {v4, v0}, Lp69/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_3

    :cond_9
    iget-object v0, v9, Lg02/cr;->J:Ljava/lang/Object;

    check-cast v0, Li05/cv;

    if-eqz v0, :cond_a

    invoke-interface {v3, v0}, Lp69/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_a
    :goto_3
    iget v0, v9, Lg02/cr;->B:I

    return v0

    :cond_b
    invoke-static/range {v16 .. v16}, Lp70/q;->M(Ljava/lang/String;)V

    throw v15

    :cond_c
    invoke-static/range {v16 .. v16}, Lp70/q;->M(Ljava/lang/String;)V

    throw v15

    :cond_d
    if-eqz v9, :cond_11

    iget-object v10, v9, Lg02/cr;->L:Ljava/lang/Object;

    check-cast v10, Li05/dm;

    if-eqz v10, :cond_11

    iget-object v0, v8, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->JZ:Lb14/bc_;

    if-eqz v0, :cond_10

    invoke-static {v0}, Li05/cs;->R(Lb05/cp;)Z

    move-result v2

    iget-object v0, v8, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->JZ:Lb14/bc_;

    if-eqz v0, :cond_f

    invoke-virtual {v0}, Lb14/bc_;->DS()J

    move-result-wide v3

    iget-object v0, v8, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->JZ:Lb14/bc_;

    if-eqz v0, :cond_e

    invoke-static {v0}, Li05/cs;->N(Lb05/cp;)Ljava/lang/Long;

    move-result-object v5

    iget-boolean v0, v10, Li05/dm;->C:Z

    if-nez v0, :cond_11

    iget-object v0, v10, Li05/dm;->B:Li05/f2;

    iget-object v6, v10, Li05/dm;->J:Li05/ct;

    invoke-virtual {v0, v15}, Li05/f2;->B(Z)V

    invoke-virtual/range {v0 .. v6}, Li05/f2;->D(Li05/f0;ZJLjava/lang/Long;Li05/ct;)V

    iput-boolean v7, v10, Li05/dm;->C:Z

    goto :goto_4

    :cond_e
    invoke-static/range {v16 .. v16}, Lp70/q;->M(Ljava/lang/String;)V

    throw v15

    :cond_f
    invoke-static/range {v16 .. v16}, Lp70/q;->M(Ljava/lang/String;)V

    throw v15

    :cond_10
    invoke-static/range {v16 .. v16}, Lp70/q;->M(Ljava/lang/String;)V

    throw v15

    :cond_11
    :goto_4
    invoke-virtual/range {p0 .. p1}, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->Z(Li06/b0;)V

    if-eqz v9, :cond_12

    iget-object v0, v9, Lg02/cr;->M:Ljava/io/Serializable;

    check-cast v0, Ljava/util/LinkedHashSet;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v16

    :goto_5
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_12

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp90/c7;

    invoke-interface {v0, v15}, Lp90/c7;->J(Ljava/util/concurrent/CancellationException;)V

    goto :goto_5

    :cond_12
    new-instance v9, Lg02/cr;

    iget v10, v8, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->K2:I

    iget-object v11, v12, Li06/b0;->JX:Ljava/lang/String;

    move-object/from16 v12, p4

    move-object/from16 v13, p5

    move-object/from16 v14, p6

    invoke-direct/range {v9 .. v14}, Lg02/cr;-><init>(ILjava/lang/String;Lp69/g;Lp69/g;Lp69/j;)V

    iget-object v0, v9, Lg02/cr;->K:Ljava/lang/Object;

    check-cast v0, Ljava/util/LinkedHashMap;

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    move-object/from16 v2, p2

    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iput-object v9, v8, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->K4:Lg02/cr;

    iget-object v0, v8, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->K5:Lp90/cx;

    if-eqz v0, :cond_13

    invoke-virtual {v0, v15}, Lp90/cm;->J(Ljava/util/concurrent/CancellationException;)V

    :cond_13
    invoke-virtual/range {v17 .. v17}, Lp51/p;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp90/b8;

    new-instance v1, Lh93/c4;

    const/16 v2, 0x8

    invoke-direct {v1, v8, v9, v2}, Lh93/c4;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    const/4 v2, 0x3

    invoke-static {v0, v15, v15, v1, v2}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    move-result-object v0

    iput-object v0, v8, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->K5:Lp90/cx;

    check-cast p3, Li05/n;

    invoke-virtual/range {v17 .. v17}, Lp51/p;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp90/b8;

    new-instance v1, Lh34/km;

    move-object/from16 v2, p3

    const/16 v3, 0xc

    invoke-direct {v1, v2, v9, v8, v3}, Lh34/km;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    const/4 v2, 0x2

    invoke-static {v0, v15, v2, v1, v7}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    move-result-object v0

    iget-object v1, v9, Lg02/cr;->M:Ljava/io/Serializable;

    check-cast v1, Ljava/util/LinkedHashSet;

    invoke-interface {v1, v0}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    invoke-virtual {v0}, Lp90/cm;->C4()Z

    return v10
.end method

.method public final B1()V
    .locals 11

    iget-object v0, p0, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->K0:Lb58/cz;

    const-string v3, "session"

    const/4 v10, 0x0

    if-eqz v0, :cond_b

    invoke-virtual {p0, v0}, Landroidx/media3/session/MediaSessionService;->G(Lb58/cz;)Z

    move-result v0

    if-eqz v0, :cond_a

    invoke-virtual {p0}, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->V()Z

    move-result v0

    if-nez v0, :cond_a

    iget-object v8, p0, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->K7:Landroid/os/Handler;

    iget-object v9, p0, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->KD:Li06/c;

    invoke-virtual {v8, v9}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    iget-object v0, p0, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->K0:Lb58/cz;

    if-eqz v0, :cond_9

    iget-object v4, v0, Lb58/cz;->B:Lb58/d7;

    invoke-virtual {v4}, Lb58/d7;->B2()V

    iget-object v0, v4, Lb58/d7;->J:Lb58/ft;

    iget-object v0, v0, Lb58/ft;->R:Lj83/h0;

    invoke-virtual {v0}, Lj83/h0;->X()Lo51/c0;

    move-result-object v5

    iget-object v0, v4, Lb58/d7;->K:Lb58/dx;

    iget-object v0, v0, Lb58/dx;->H:Lj83/h0;

    invoke-virtual {v0}, Lj83/h0;->X()Lo51/c0;

    move-result-object v6

    invoke-virtual {v5}, Ljava/util/AbstractCollection;->size()I

    move-result v0

    invoke-virtual {v6}, Ljava/util/AbstractCollection;->size()I

    move-result v1

    add-int/2addr v0, v1

    invoke-static {v0}, Lo51/c0;->P(I)Lo51/bw;

    move-result-object v2

    iget-boolean v0, v4, Lb58/d7;->B7:Z

    const/4 v4, 0x0

    if-nez v0, :cond_0

    invoke-virtual {v2, v5}, Lo51/br;->G(Ljava/lang/Iterable;)V

    invoke-virtual {v2, v6}, Lo51/br;->G(Ljava/lang/Iterable;)V

    invoke-virtual {v2}, Lo51/bw;->J()Lo51/dk;

    move-result-object v2

    goto :goto_2

    :cond_0
    :goto_0
    invoke-virtual {v5}, Ljava/util/AbstractCollection;->size()I

    move-result v0

    const/4 v7, 0x0

    if-ge v4, v0, :cond_2

    invoke-interface {v5, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lb58/cw;

    invoke-static {v0}, Lb58/d7;->P(Lb58/cw;)Z

    move-result v1

    if-nez v1, :cond_1

    invoke-virtual {v2, v0}, Lo51/br;->D(Ljava/lang/Object;)V

    :cond_1
    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_2
    :goto_1
    invoke-virtual {v6}, Ljava/util/AbstractCollection;->size()I

    move-result v0

    if-ge v7, v0, :cond_4

    invoke-interface {v6, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lb58/cw;

    invoke-static {v0}, Lb58/d7;->P(Lb58/cw;)Z

    move-result v1

    if-nez v1, :cond_3

    invoke-virtual {v2, v0}, Lo51/br;->D(Ljava/lang/Object;)V

    :cond_3
    add-int/lit8 v7, v7, 0x1

    goto :goto_1

    :cond_4
    invoke-virtual {v2}, Lo51/bw;->J()Lo51/dk;

    move-result-object v2

    :goto_2
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v4, p0, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->K0:Lb58/cz;

    if-eqz v4, :cond_8

    invoke-virtual {v2}, Ljava/util/AbstractCollection;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_7

    invoke-virtual {v2, v10}, Lo51/c0;->V(I)Lo51/bl;

    move-result-object v2

    :cond_5
    invoke-virtual {v2}, Lo51/b;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_7

    invoke-virtual {v2}, Lo51/b;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lb58/cw;

    iget-object v1, v4, Lb58/cz;->B:Lb58/d7;

    invoke-virtual {v1, v0}, Lb58/d7;->M(Lb58/cw;)Z

    move-result v0

    if-eqz v0, :cond_5

    iget-object v0, p0, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->K0:Lb58/cz;

    if-eqz v0, :cond_6

    invoke-virtual {p0, v0}, Landroidx/media3/session/MediaSessionService;->L(Lb58/cz;)V

    return-void

    :cond_6
    invoke-static {v3}, Lp70/q;->M(Ljava/lang/String;)V

    throw v10

    :cond_7
    const-wide/16 v0, 0x32

    invoke-virtual {v8, v9, v0, v1}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    return-void

    :cond_8
    invoke-static {v3}, Lp70/q;->M(Ljava/lang/String;)V

    throw v10

    :cond_9
    invoke-static {v3}, Lp70/q;->M(Ljava/lang/String;)V

    throw v10

    :cond_a
    return-void

    :cond_b
    invoke-static {v3}, Lp70/q;->M(Ljava/lang/String;)V

    throw v10
.end method

.method public final B2(Z)V
    .locals 6

    iget-boolean v0, p0, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->K9:Z

    if-eqz v0, :cond_0

    const/4 v2, 0x0

    iput-boolean v2, p0, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->K9:Z

    if-nez p1, :cond_1

    :cond_0
    return-void

    :cond_1
    new-instance v3, Landroid/content/ComponentName;

    const-class v0, Lcom/anthropic/claude/media/player/service/FilePlaybackService;

    invoke-direct {v3, p0, v0}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-class v0, Landroid/app/ActivityManager;

    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/ActivityManager;

    const v1, 0x7fffffff

    invoke-virtual {v0, v1}, Landroid/app/ActivityManager;->getRunningServices(I)Ljava/util/List;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_3

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_2
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/ActivityManager$RunningServiceInfo;

    iget-object v1, v0, Landroid/app/ActivityManager$RunningServiceInfo;->service:Landroid/content/ComponentName;

    invoke-static {v1, v3}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    iget-boolean v0, v0, Landroid/app/ActivityManager$RunningServiceInfo;->foreground:Z

    if-eqz v0, :cond_2

    goto :goto_1

    :cond_3
    invoke-virtual {p0}, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->P()Landroid/app/Notification;

    move-result-object v3

    :try_start_0
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1c85

    const/4 v4, 0x2

    const/16 v5, 0x22

    if-lt v0, v5, :cond_4

    invoke-static {p0, v1, v3, v4}, Lb18/s;->Z(Landroid/app/Service;ILandroid/app/Notification;I)V

    goto :goto_0

    :cond_4
    const/16 v5, 0x1d

    if-lt v0, v5, :cond_5

    invoke-static {p0, v1, v3, v4}, Lb18/s;->X(Landroid/app/Service;ILandroid/app/Notification;I)V

    goto :goto_0

    :cond_5
    invoke-virtual {p0, v1, v3}, Landroid/app/Service;->startForeground(ILandroid/app/Notification;)V
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    sget-object v0, Lg59/b1;->B:Lg59/b1;

    new-array v2, v2, [Lg59/b2;

    sget-object v0, Lg59/z;->CG:Lg59/z;

    const-string v1, "FilePlaybackService: Android refused the brief foreground start after a media button; none was owed"

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/16 v5, 0x38

    invoke-static/range {v0 .. v5}, Lg59/b1;->K(Lg59/z;Ljava/lang/String;[Lg59/b2;Ljava/lang/Enum;Ljava/util/List;I)V

    :goto_0
    const/4 v0, 0x1

    invoke-virtual {p0, v0}, Landroid/app/Service;->stopForeground(I)V

    :goto_1
    invoke-virtual {p0}, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->B3()V

    return-void
.end method

.method public final B3()V
    .locals 1

    iget-boolean v0, p0, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->K9:Z

    if-nez v0, :cond_1

    iget-object v0, p0, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->JZ:Lb14/bc_;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lb14/bc_;->C5()Lb05/f8;

    move-result-object v0

    invoke-virtual {v0}, Lb05/f8;->S()I

    move-result v0

    if-gtz v0, :cond_1

    iget v0, p0, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->KB:I

    invoke-virtual {p0, v0}, Landroid/app/Service;->stopSelf(I)V

    return-void

    :cond_0
    const-string v0, "player"

    invoke-static {v0}, Lp70/q;->M(Ljava/lang/String;)V

    const/4 v0, 0x0

    throw v0

    :cond_1
    return-void
.end method

.method public final B4()V
    .locals 4

    iget-object v0, p0, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->K0:Lb58/cz;

    const-string v2, "session"

    const/4 v1, 0x0

    if-eqz v0, :cond_3

    invoke-virtual {p0, v0}, Landroidx/media3/session/MediaSessionService;->G(Lb58/cz;)Z

    move-result v3

    invoke-virtual {p0}, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->V()Z

    move-result v0

    if-eqz v0, :cond_1

    if-nez v3, :cond_1

    iget-boolean v0, p0, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->K1:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->K0:Lb58/cz;

    if-eqz v0, :cond_0

    invoke-virtual {p0, v0}, Landroidx/media3/session/MediaSessionService;->B(Lb58/cz;)V

    goto :goto_0

    :cond_0
    invoke-static {v2}, Lp70/q;->M(Ljava/lang/String;)V

    throw v1

    :cond_1
    :goto_0
    invoke-virtual {p0}, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->V()Z

    move-result v0

    if-nez v0, :cond_2

    if-eqz v3, :cond_2

    invoke-virtual {p0}, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->B1()V

    :cond_2
    return-void

    :cond_3
    invoke-static {v2}, Lp70/q;->M(Ljava/lang/String;)V

    throw v1
.end method

.method public final H(Lb58/cw;)Lb58/cz;
    .locals 3

    invoke-virtual {p0, p1}, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->X(Lb58/cw;)Z

    move-result p1

    const/4 v2, 0x0

    if-nez p1, :cond_0

    invoke-virtual {p0}, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->V()Z

    move-result v0

    if-nez v0, :cond_0

    iget-boolean v0, p0, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->K8:Z

    invoke-virtual {p0, v0}, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->B2(Z)V

    return-object v2

    :cond_0
    const/4 v1, 0x1

    iput-boolean v1, p0, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->K1:Z

    invoke-virtual {p0}, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->V()Z

    move-result v0

    if-nez v0, :cond_1

    new-instance v0, Li06/c;

    invoke-direct {v0, p0, v1}, Li06/c;-><init>(Lcom/anthropic/claude/media/player/service/FilePlaybackService;B)V

    iget-object v1, p0, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->K7:Landroid/os/Handler;

    invoke-virtual {v1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :cond_1
    iget-object p0, p0, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->K0:Lb58/cz;

    if-eqz p0, :cond_2

    return-object p0

    :cond_2
    const-string v0, "session"

    invoke-static {v0}, Lp70/q;->M(Ljava/lang/String;)V

    throw v2
.end method

.method public final P()Landroid/app/Notification;
    .locals 3

    new-instance v2, Lp4/q;

    sget-object v0, Lg39/k;->CK:Lg39/k;

    const-string v0, "file_playback"

    invoke-direct {v2, p0, v0}, Lp4/q;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    iget-object v0, v2, Lp4/q;->BF:Landroid/app/Notification;

    const v1, 0x7f080259

    iput v1, v0, Landroid/app/Notification;->icon:I

    const v0, 0x7f141283

    invoke-static {p0, v0}, Lg35/f;->F(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lp4/q;->H(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    iput-object v0, v2, Lp4/q;->G:Ljava/lang/CharSequence;

    invoke-virtual {v2}, Lp4/q;->F()Landroid/app/Notification;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-object v0
.end method

.method public final Q(I)V
    .locals 10

    iget-object v0, p0, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->K4:Lg02/cr;

    if-eqz v0, :cond_8

    iget v1, v0, Lg02/cr;->B:I

    if-ne v1, p1, :cond_8

    iget-object v7, v0, Lg02/cr;->L:Ljava/lang/Object;

    check-cast v7, Li05/dm;

    const-string v8, "player"

    const/4 v9, 0x0

    if-eqz v7, :cond_3

    iget-object v0, p0, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->JZ:Lb14/bc_;

    if-eqz v0, :cond_2

    invoke-static {v0}, Li05/cs;->R(Lb05/cp;)Z

    move-result v2

    iget-object v0, p0, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->JZ:Lb14/bc_;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Lb14/bc_;->DS()J

    move-result-wide v3

    iget-object v0, p0, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->JZ:Lb14/bc_;

    if-eqz v0, :cond_0

    invoke-static {v0}, Li05/cs;->N(Lb05/cp;)Ljava/lang/Long;

    move-result-object v5

    iget-boolean v0, v7, Li05/dm;->C:Z

    if-nez v0, :cond_3

    iget-object v0, v7, Li05/dm;->B:Li05/f2;

    iget-object v6, v7, Li05/dm;->J:Li05/ct;

    invoke-virtual {v0, v9}, Li05/f2;->B(Z)V

    sget-object v1, Li05/f0;->CF:Li05/f0;

    invoke-virtual/range {v0 .. v6}, Li05/f2;->D(Li05/f0;ZJLjava/lang/Long;Li05/ct;)V

    const/4 v0, 0x1

    iput-boolean v0, v7, Li05/dm;->C:Z

    goto :goto_0

    :cond_0
    invoke-static {v8}, Lp70/q;->M(Ljava/lang/String;)V

    throw v9

    :cond_1
    invoke-static {v8}, Lp70/q;->M(Ljava/lang/String;)V

    throw v9

    :cond_2
    invoke-static {v8}, Lp70/q;->M(Ljava/lang/String;)V

    throw v9

    :cond_3
    :goto_0
    iget-object v0, p0, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->K4:Lg02/cr;

    if-eqz v0, :cond_4

    iget-object v0, v0, Lg02/cr;->M:Ljava/io/Serializable;

    check-cast v0, Ljava/util/LinkedHashSet;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp90/c7;

    invoke-interface {v0, v9}, Lp90/c7;->J(Ljava/util/concurrent/CancellationException;)V

    goto :goto_1

    :cond_4
    iput-object v9, p0, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->K4:Lg02/cr;

    iget-object v0, p0, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->K5:Lp90/cx;

    if-eqz v0, :cond_5

    invoke-virtual {v0, v9}, Lp90/cm;->J(Ljava/util/concurrent/CancellationException;)V

    :cond_5
    iget-object v0, p0, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->JZ:Lb14/bc_;

    if-eqz v0, :cond_7

    invoke-virtual {v0}, Lb14/bc_;->stop()V

    iget-object v0, p0, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->JZ:Lb14/bc_;

    if-eqz v0, :cond_6

    invoke-virtual {v0}, Lb05/k;->B()V

    iput-object v9, p0, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->KC:Li06/g;

    invoke-virtual {p0}, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->B3()V

    return-void

    :cond_6
    invoke-static {v8}, Lp70/q;->M(Ljava/lang/String;)V

    throw v9

    :cond_7
    invoke-static {v8}, Lp70/q;->M(Ljava/lang/String;)V

    throw v9

    :cond_8
    return-void
.end method

.method public final R(Ljava/lang/String;)V
    .locals 2

    iget-object v1, p0, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->K4:Lg02/cr;

    if-eqz v1, :cond_2

    iget-object v0, v1, Lg02/cr;->C:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    invoke-static {v0, p1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    iget-object v0, v1, Lg02/cr;->K:Ljava/lang/Object;

    check-cast v0, Ljava/util/LinkedHashMap;

    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_1

    :cond_0
    const/4 v1, 0x0

    :cond_1
    if-eqz v1, :cond_2

    iget v0, v1, Lg02/cr;->B:I

    invoke-virtual {p0, v0}, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->Q(I)V

    :cond_2
    return-void
.end method

.method public final S()V
    .locals 3

    iget-object v2, p0, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->K4:Lg02/cr;

    if-eqz v2, :cond_0

    iget-object v0, v2, Lg02/cr;->L:Ljava/lang/Object;

    check-cast v0, Li05/dm;

    if-eqz v0, :cond_0

    const/4 v1, 0x1

    iput-boolean v1, v0, Li05/dm;->C:Z

    :cond_0
    if-eqz v2, :cond_1

    iget v0, v2, Lg02/cr;->B:I

    invoke-virtual {p0, v0}, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->Q(I)V

    :cond_1
    return-void
.end method

.method public final T(Li05/dm;)V
    .locals 13

    .line 1
    iget-object v0, p0, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->JZ:Lb14/bc_;

    .line 2
    .line 3
    const-string v5, "player"

    .line 4
    .line 5
    const/4 v12, 0x0

    .line 6
    if-eqz v0, :cond_b

    .line 7
    .line 8
    invoke-virtual {v0}, Lb05/k;->D9()Z

    .line 9
    .line 10
    .line 11
    move-result v7

    .line 12
    iget-object v0, p0, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->JZ:Lb14/bc_;

    .line 13
    .line 14
    if-eqz v0, :cond_a

    .line 15
    .line 16
    invoke-static {v0}, Li05/cs;->R(Lb05/cp;)Z

    .line 17
    .line 18
    .line 19
    move-result v8

    .line 20
    iget-object v0, p0, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->JZ:Lb14/bc_;

    .line 21
    .line 22
    if-eqz v0, :cond_9

    .line 23
    .line 24
    invoke-virtual {v0}, Lb14/bc_;->Z()I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    const/4 v1, 0x4

    .line 29
    const/4 v9, 0x0

    .line 30
    if-ne v0, v1, :cond_0

    .line 31
    .line 32
    const/4 v9, 0x1

    .line 33
    :cond_0
    invoke-virtual {p0}, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->V()Z

    .line 34
    .line 35
    .line 36
    move-result v11

    .line 37
    iget-object v0, p0, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->KC:Li06/g;

    .line 38
    .line 39
    if-eqz v0, :cond_1

    .line 40
    .line 41
    instance-of v1, v0, Li06/d;

    .line 42
    .line 43
    if-eqz v1, :cond_1

    .line 44
    .line 45
    check-cast v0, Li06/d;

    .line 46
    .line 47
    iget-boolean v0, v0, Li06/d;->B:Z

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    const/4 v0, 0x0

    .line 51
    :goto_0
    if-eqz v0, :cond_2

    .line 52
    .line 53
    sget-object v6, Li05/ct;->CG:Li05/ct;

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_2
    sget-object v6, Li05/ct;->CF:Li05/ct;

    .line 57
    .line 58
    :goto_1
    iget-object v0, p0, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->JZ:Lb14/bc_;

    .line 59
    .line 60
    if-eqz v0, :cond_8

    .line 61
    .line 62
    invoke-virtual {v0}, Lb14/bc_;->DS()J

    .line 63
    .line 64
    .line 65
    move-result-wide v3

    .line 66
    iget-object p0, p0, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->JZ:Lb14/bc_;

    .line 67
    .line 68
    if-eqz p0, :cond_7

    .line 69
    .line 70
    invoke-static {p0}, Li05/cs;->N(Lb05/cp;)Ljava/lang/Long;

    .line 71
    .line 72
    .line 73
    move-result-object v5

    .line 74
    iget-object v10, p1, Li05/dm;->B:Li05/f2;

    .line 75
    .line 76
    iget-boolean v0, p1, Li05/dm;->C:Z

    .line 77
    .line 78
    if-nez v0, :cond_6

    .line 79
    .line 80
    iput-object v6, p1, Li05/dm;->J:Li05/ct;

    .line 81
    .line 82
    if-eqz v9, :cond_3

    .line 83
    .line 84
    iget-boolean v0, p1, Li05/dm;->H:Z

    .line 85
    .line 86
    if-nez v0, :cond_3

    .line 87
    .line 88
    const/4 v0, 0x1

    .line 89
    iput-boolean v0, v10, Li05/f2;->F:Z

    .line 90
    .line 91
    :cond_3
    iput-boolean v9, p1, Li05/dm;->H:Z

    .line 92
    .line 93
    iget-boolean v0, p1, Li05/dm;->F:Z

    .line 94
    .line 95
    const/4 v1, 0x1

    .line 96
    if-nez v0, :cond_4

    .line 97
    .line 98
    iget-boolean v0, p1, Li05/dm;->G:Z

    .line 99
    .line 100
    if-nez v0, :cond_4

    .line 101
    .line 102
    const/4 v1, 0x0

    .line 103
    :cond_4
    iput-boolean v7, p1, Li05/dm;->F:Z

    .line 104
    .line 105
    invoke-virtual {v10, v6, v5, v7}, Li05/f2;->C(Li05/ct;Ljava/lang/Long;Z)V

    .line 106
    .line 107
    .line 108
    if-eqz v7, :cond_5

    .line 109
    .line 110
    iput-boolean v12, p1, Li05/dm;->G:Z

    .line 111
    .line 112
    return-void

    .line 113
    :cond_5
    if-eqz v1, :cond_6

    .line 114
    .line 115
    iput-boolean v8, p1, Li05/dm;->G:Z

    .line 116
    .line 117
    if-nez v8, :cond_6

    .line 118
    .line 119
    iget-boolean v0, p1, Li05/dm;->D:Z

    .line 120
    .line 121
    if-nez v0, :cond_6

    .line 122
    .line 123
    if-eqz v11, :cond_6

    .line 124
    .line 125
    iget-object v0, p1, Li05/dm;->B:Li05/f2;

    .line 126
    .line 127
    sget-object v1, Li05/f0;->CK:Li05/f0;

    .line 128
    .line 129
    const/4 v2, 0x0

    .line 130
    invoke-virtual/range {v0 .. v6}, Li05/f2;->D(Li05/f0;ZJLjava/lang/Long;Li05/ct;)V

    .line 131
    .line 132
    .line 133
    :cond_6
    return-void

    .line 134
    :cond_7
    invoke-static {v5}, Lp70/q;->M(Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    throw v12

    .line 138
    :cond_8
    invoke-static {v5}, Lp70/q;->M(Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    throw v12

    .line 142
    :cond_9
    invoke-static {v5}, Lp70/q;->M(Ljava/lang/String;)V

    .line 143
    .line 144
    .line 145
    throw v12

    .line 146
    :cond_a
    invoke-static {v5}, Lp70/q;->M(Ljava/lang/String;)V

    .line 147
    .line 148
    .line 149
    throw v12

    .line 150
    :cond_b
    invoke-static {v5}, Lp70/q;->M(Ljava/lang/String;)V

    .line 151
    .line 152
    .line 153
    throw v12
.end method

.method public final V()Z
    .locals 2

    iget-object p0, p0, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->KC:Li06/g;

    if-eqz p0, :cond_0

    invoke-interface {p0}, Li06/g;->LG()Z

    move-result v0

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    return v1

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final W(ILjava/lang/Object;Z)V
    .locals 4

    iget-object v2, p0, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->K4:Lg02/cr;

    if-eqz v2, :cond_2

    iget v0, v2, Lg02/cr;->B:I

    if-ne v0, p1, :cond_0

    iget-object v0, v2, Lg02/cr;->K:Ljava/lang/Object;

    check-cast v0, Ljava/util/LinkedHashMap;

    invoke-interface {v0, p2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    :cond_0
    const/4 v2, 0x0

    :cond_1
    if-eqz v2, :cond_2

    iget-object v0, v2, Lg02/cr;->K:Ljava/lang/Object;

    check-cast v0, Ljava/util/LinkedHashMap;

    invoke-static {p3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    invoke-interface {v0, p2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v3, v2, Lg02/cr;->L:Ljava/lang/Object;

    check-cast v3, Li05/dm;

    if-eqz v3, :cond_2

    invoke-virtual {v2}, Lg02/cr;->D()Z

    move-result v0

    iget-boolean v1, v3, Li05/dm;->C:Z

    if-nez v1, :cond_2

    iput-boolean v0, v3, Li05/dm;->D:Z

    iget-object v1, v3, Li05/dm;->B:Li05/f2;

    invoke-virtual {v1, v0}, Li05/f2;->F(Z)V

    :cond_2
    return-void
.end method

.method public final X(Lb58/cw;)Z
    .locals 2

    iget-object v0, p1, Lb58/cw;->B:Lb59/bm;

    iget-object v0, v0, Lb59/bm;->B:Lb59/bp;

    iget-object v0, v0, Lb59/bp;->B:Ljava/lang/String;

    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object p0

    invoke-static {v0, p0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    new-instance v0, Landroid/os/Bundle;

    iget-object p1, p1, Lb58/cw;->H:Landroid/os/Bundle;

    invoke-direct {v0, p1}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    const-string v1, "com.anthropic.claude.media.player.service.APP_SCREEN"

    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final Z(Li06/b0;)V
    .locals 22

    .line 1
    sget-object v0, Li06/f;->CH:Li06/f;

    .line 2
    .line 3
    move-object/from16 v8, p0

    .line 4
    .line 5
    iput-object v0, v8, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->KC:Li06/g;

    .line 6
    .line 7
    iget-object v0, v8, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->JZ:Lb14/bc_;

    .line 8
    .line 9
    const-string v21, "player"

    .line 10
    .line 11
    const/4 v13, 0x0

    .line 12
    if-eqz v0, :cond_b

    .line 13
    .line 14
    invoke-virtual {v0, v13}, Lb14/bc_;->BR(Z)V

    .line 15
    .line 16
    .line 17
    const/4 v0, 0x2

    .line 18
    invoke-virtual {v8, v0}, Landroidx/media3/session/MediaSessionService;->M(I)V

    .line 19
    .line 20
    .line 21
    new-instance v7, Lb05/br;

    .line 22
    .line 23
    invoke-direct {v7}, Lb05/br;-><init>()V

    .line 24
    .line 25
    .line 26
    new-instance v3, Lb05/bv;

    .line 27
    .line 28
    invoke-direct {v3, v13}, Lb05/bv;-><init>(B)V

    .line 29
    .line 30
    .line 31
    sget-object v16, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 32
    .line 33
    sget-object v0, Lo51/c0;->CG:Lo51/bl;

    .line 34
    .line 35
    sget-object v18, Lo51/dk;->CK:Lo51/dk;

    .line 36
    .line 37
    new-instance v10, Lb05/bx;

    .line 38
    .line 39
    invoke-direct {v10}, Lb05/bx;-><init>()V

    .line 40
    .line 41
    .line 42
    sget-object v6, Lb05/c1;->F:Lb05/c1;

    .line 43
    .line 44
    iget v0, v8, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->K2:I

    .line 45
    .line 46
    add-int/lit8 v0, v0, 0x1

    .line 47
    .line 48
    iput v0, v8, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->K2:I

    .line 49
    .line 50
    const-string v1, "file-"

    .line 51
    .line 52
    invoke-static {v1, v0}, Lz7/d;->R(Ljava/lang/String;I)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    move-object/from16 v9, p1

    .line 57
    .line 58
    iget-object v0, v9, Li06/b0;->JX:Ljava/lang/String;

    .line 59
    .line 60
    const/4 v12, 0x0

    .line 61
    if-eqz v0, :cond_0

    .line 62
    .line 63
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 64
    .line 65
    .line 66
    move-result-object v12

    .line 67
    :cond_0
    new-instance v4, Lb05/c7;

    .line 68
    .line 69
    invoke-direct {v4}, Lb05/c7;-><init>()V

    .line 70
    .line 71
    .line 72
    iget-object v0, v9, Li06/b0;->JZ:Ljava/lang/String;

    .line 73
    .line 74
    if-eqz v0, :cond_2

    .line 75
    .line 76
    invoke-static {v0}, Lp79/x;->D1(Ljava/lang/CharSequence;)Z

    .line 77
    .line 78
    .line 79
    move-result v2

    .line 80
    if-eqz v2, :cond_1

    .line 81
    .line 82
    const/4 v0, 0x0

    .line 83
    :cond_1
    if-nez v0, :cond_3

    .line 84
    .line 85
    :cond_2
    const v0, 0x7f141283

    .line 86
    .line 87
    .line 88
    invoke-static {v8, v0}, Lg35/f;->F(Landroid/content/Context;I)Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    :cond_3
    iput-object v0, v4, Lb05/c7;->B:Ljava/lang/CharSequence;

    .line 93
    .line 94
    new-instance v5, Lb05/c8;

    .line 95
    .line 96
    invoke-direct {v5, v4}, Lb05/c8;-><init>(Lb05/c7;)V

    .line 97
    .line 98
    .line 99
    iget-object v0, v3, Lb05/bv;->G:Ljava/lang/Object;

    .line 100
    .line 101
    check-cast v0, Landroid/net/Uri;

    .line 102
    .line 103
    const/4 v2, 0x1

    .line 104
    if-eqz v0, :cond_4

    .line 105
    .line 106
    iget-object v0, v3, Lb05/bv;->F:Ljava/lang/Object;

    .line 107
    .line 108
    check-cast v0, Ljava/util/UUID;

    .line 109
    .line 110
    if-nez v0, :cond_4

    .line 111
    .line 112
    const/4 v2, 0x0

    .line 113
    :cond_4
    invoke-static {v2}, Ll58/m;->B2(Z)V

    .line 114
    .line 115
    .line 116
    const/4 v11, 0x0

    .line 117
    if-eqz v12, :cond_6

    .line 118
    .line 119
    new-instance v11, Lb05/c0;

    .line 120
    .line 121
    iget-object v0, v3, Lb05/bv;->F:Ljava/lang/Object;

    .line 122
    .line 123
    check-cast v0, Ljava/util/UUID;

    .line 124
    .line 125
    const/4 v14, 0x0

    .line 126
    if-eqz v0, :cond_5

    .line 127
    .line 128
    new-instance v14, Lb05/bw;

    .line 129
    .line 130
    invoke-direct {v14, v3}, Lb05/bw;-><init>(Lb05/bv;)V

    .line 131
    .line 132
    .line 133
    :cond_5
    const/4 v15, 0x0

    .line 134
    const/16 v17, 0x0

    .line 135
    .line 136
    const-wide v19, -0x7fffffffffffffffL    # -4.9E-324

    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    invoke-direct/range {v11 .. v20}, Lb05/c0;-><init>(Landroid/net/Uri;Ljava/lang/String;Lb05/bw;Lb05/bp;Ljava/util/List;Ljava/lang/String;Lo51/c0;J)V

    .line 142
    .line 143
    .line 144
    :cond_6
    new-instance v0, Lb05/c5;

    .line 145
    .line 146
    new-instance v2, Lb05/bt;

    .line 147
    .line 148
    invoke-direct {v2, v7}, Lb05/bs;-><init>(Lb05/br;)V

    .line 149
    .line 150
    .line 151
    new-instance v4, Lb05/bz;

    .line 152
    .line 153
    invoke-direct {v4, v10}, Lb05/bz;-><init>(Lb05/bx;)V

    .line 154
    .line 155
    .line 156
    move-object v3, v11

    .line 157
    invoke-direct/range {v0 .. v6}, Lb05/c5;-><init>(Ljava/lang/String;Lb05/bt;Lb05/c0;Lb05/bz;Lb05/c8;Lb05/c1;)V

    .line 158
    .line 159
    .line 160
    iget-object v1, v9, Li06/b0;->K0:Lq20/k;

    .line 161
    .line 162
    sget-object v2, Li05/bg;->B:Lh9/b7;

    .line 163
    .line 164
    new-instance v2, Lh35/r;

    .line 165
    .line 166
    const/4 v3, 0x1

    .line 167
    invoke-direct {v2, v1, v3}, Lh35/r;-><init>(Ljava/lang/Object;B)V

    .line 168
    .line 169
    .line 170
    new-instance v1, Lio/sentry/internal/debugmeta/d;

    .line 171
    .line 172
    invoke-direct {v1, v2}, Lio/sentry/internal/debugmeta/d;-><init>(Lq20/k;)V

    .line 173
    .line 174
    .line 175
    invoke-static {v8, v1}, Li05/cs;->J(Landroid/content/Context;Lio/sentry/internal/debugmeta/d;)Lz7/l;

    .line 176
    .line 177
    .line 178
    move-result-object v1

    .line 179
    invoke-static {}, Li05/cs;->M()Li05/r;

    .line 180
    .line 181
    .line 182
    move-result-object v2

    .line 183
    invoke-static {v1, v2}, Li05/cs;->S(Lb10/g;Lb24/z;)Lb19/bz;

    .line 184
    .line 185
    .line 186
    move-result-object v1

    .line 187
    invoke-virtual {v1, v0}, Lb19/bz;->B(Lb05/c5;)Lb19/c0;

    .line 188
    .line 189
    .line 190
    move-result-object v16

    .line 191
    iget-object v1, v9, Li06/b0;->K1:Ljava/lang/Long;

    .line 192
    .line 193
    iget-object v0, v8, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->JZ:Lb14/bc_;

    .line 194
    .line 195
    if-nez v1, :cond_8

    .line 196
    .line 197
    if-eqz v0, :cond_7

    .line 198
    .line 199
    invoke-virtual {v0}, Lb14/bc_;->FM()V

    .line 200
    .line 201
    .line 202
    invoke-static/range {v16 .. v16}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 203
    .line 204
    .line 205
    move-result-object v1

    .line 206
    invoke-virtual {v0}, Lb14/bc_;->FM()V

    .line 207
    .line 208
    .line 209
    invoke-virtual {v0}, Lb14/bc_;->FM()V

    .line 210
    .line 211
    .line 212
    const/4 v2, -0x1

    .line 213
    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    const/4 v5, 0x1

    .line 219
    invoke-virtual/range {v0 .. v5}, Lb14/bc_;->FD(Ljava/util/List;IJZ)V

    .line 220
    .line 221
    .line 222
    goto :goto_0

    .line 223
    :cond_7
    invoke-static/range {v21 .. v21}, Lp70/q;->M(Ljava/lang/String;)V

    .line 224
    .line 225
    .line 226
    throw v13

    .line 227
    :cond_8
    if-eqz v0, :cond_a

    .line 228
    .line 229
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 230
    .line 231
    .line 232
    move-result-wide v3

    .line 233
    invoke-virtual {v0}, Lb14/bc_;->FM()V

    .line 234
    .line 235
    .line 236
    invoke-static/range {v16 .. v16}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 237
    .line 238
    .line 239
    move-result-object v1

    .line 240
    invoke-virtual {v0}, Lb14/bc_;->FM()V

    .line 241
    .line 242
    .line 243
    const/4 v2, 0x0

    .line 244
    const/4 v5, 0x0

    .line 245
    invoke-virtual/range {v0 .. v5}, Lb14/bc_;->FD(Ljava/util/List;IJZ)V

    .line 246
    .line 247
    .line 248
    :goto_0
    iget-object v0, v8, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->JZ:Lb14/bc_;

    .line 249
    .line 250
    if-eqz v0, :cond_9

    .line 251
    .line 252
    invoke-virtual {v0}, Lb14/bc_;->T()V

    .line 253
    .line 254
    .line 255
    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->B4()V

    .line 256
    .line 257
    .line 258
    return-void

    .line 259
    :cond_9
    invoke-static/range {v21 .. v21}, Lp70/q;->M(Ljava/lang/String;)V

    .line 260
    .line 261
    .line 262
    throw v13

    .line 263
    :cond_a
    invoke-static/range {v21 .. v21}, Lp70/q;->M(Ljava/lang/String;)V

    .line 264
    .line 265
    .line 266
    throw v13

    .line 267
    :cond_b
    invoke-static/range {v21 .. v21}, Lp70/q;->M(Ljava/lang/String;)V

    .line 268
    .line 269
    .line 270
    throw v13
.end method

.method public final attachBaseContext(Landroid/content/Context;)V
    .locals 3

    sget-object v2, Lg30/g;->F:Landroid/content/res/Configuration;

    if-eqz v2, :cond_0

    invoke-static {}, Landroid/os/LocaleList;->getDefault()Landroid/os/LocaleList;

    move-result-object v0

    sget-object v1, Lg30/g;->D:Landroid/os/LocaleList;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    :cond_0
    const/4 v2, 0x0

    :cond_1
    if-eqz v2, :cond_2

    invoke-virtual {p1, v2}, Landroid/content/Context;->createConfigurationContext(Landroid/content/res/Configuration;)Landroid/content/Context;

    move-result-object v0

    if-eqz v0, :cond_2

    move-object p1, v0

    :cond_2
    invoke-super {p0, p1}, Landroid/content/ContextWrapper;->attachBaseContext(Landroid/content/Context;)V

    return-void
.end method

.method public final onBind(Landroid/content/Intent;)Landroid/os/IBinder;
    .locals 2

    const/4 v0, 0x0

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v0

    :cond_0
    const-string v1, "com.anthropic.claude.media.player.service.OPEN_FROM_THIS_PROCESS"

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object p0, p0, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->K6:Li06/h;

    return-object p0

    :cond_1
    invoke-super {p0, p1}, Landroidx/media3/session/MediaSessionService;->onBind(Landroid/content/Intent;)Landroid/os/IBinder;

    move-result-object v0

    return-object v0
.end method

.method public final onCreate()V
    .locals 14

    .line 1
    invoke-super {p0}, Landroidx/media3/session/MediaSessionService;->onCreate()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/lang/ref/WeakReference;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lh02/g;->D:Ljava/lang/ref/WeakReference;

    .line 10
    .line 11
    new-instance v0, Lp4/bp;

    .line 12
    .line 13
    invoke-direct {v0, p0}, Lp4/bp;-><init>(Landroid/content/Context;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, v0, Lp4/bp;->B:Landroid/app/NotificationManager;

    .line 17
    .line 18
    const/16 v1, 0x3e9

    .line 19
    .line 20
    const/4 v11, 0x0

    .line 21
    invoke-virtual {v0, v11, v1}, Landroid/app/NotificationManager;->cancel(Ljava/lang/String;I)V

    .line 22
    .line 23
    .line 24
    sget-object v0, Lg39/k;->K4:Lg39/k;

    .line 25
    .line 26
    invoke-static {p0, v0}, Lg39/q;->K(Landroid/content/Context;Lg39/k;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    new-instance v3, Lb08/b9;

    .line 30
    .line 31
    const/4 v13, 0x1

    .line 32
    invoke-direct {v3, p0, v13}, Lb08/b9;-><init>(Landroid/content/Context;B)V

    .line 33
    .line 34
    .line 35
    const-string v0, "file_playback"

    .line 36
    .line 37
    iput-object v0, v3, Lb08/b9;->CK:Ljava/lang/Object;

    .line 38
    .line 39
    iget-boolean v0, v3, Lb08/b9;->CG:Z

    .line 40
    .line 41
    xor-int/2addr v0, v13

    .line 42
    invoke-static {v0}, Ll58/m;->B2(Z)V

    .line 43
    .line 44
    .line 45
    new-instance v0, Lb58/r;

    .line 46
    .line 47
    invoke-direct {v0, v3}, Lb58/r;-><init>(Lb08/b9;)V

    .line 48
    .line 49
    .line 50
    iput-boolean v13, v3, Lb08/b9;->CG:Z

    .line 51
    .line 52
    const v1, 0x7f080259

    .line 53
    .line 54
    .line 55
    iput v1, v0, Lb58/r;->H:I

    .line 56
    .line 57
    new-instance v1, Lh24/ch;

    .line 58
    .line 59
    invoke-direct {v1, p0, v0, v11}, Lh24/ch;-><init>(Ljava/lang/Object;Ljava/lang/Object;Z)V

    .line 60
    .line 61
    .line 62
    iget-object v0, p0, Landroidx/media3/session/MediaSessionService;->CH:Landroid/os/Handler;

    .line 63
    .line 64
    new-instance v2, Lb19/bb;

    .line 65
    .line 66
    const/16 v3, 0xd

    .line 67
    .line 68
    invoke-direct {v2, p0, v1, v3}, Lb19/bb;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 69
    .line 70
    .line 71
    invoke-static {v0, v2}, Lb08/bx;->BN(Landroid/os/Handler;Ljava/lang/Runnable;)V

    .line 72
    .line 73
    .line 74
    const/4 v12, 0x2

    .line 75
    invoke-virtual {p0, v12}, Landroidx/media3/session/MediaSessionService;->M(I)V

    .line 76
    .line 77
    .line 78
    new-instance v0, Lg65/f;

    .line 79
    .line 80
    const/16 v1, 0x9

    .line 81
    .line 82
    invoke-direct {v0, v1}, Lg65/f;-><init>(B)V

    .line 83
    .line 84
    .line 85
    iget-object v3, p0, Landroidx/media3/session/MediaSessionService;->CG:Ljava/lang/Object;

    .line 86
    .line 87
    monitor-enter v3

    .line 88
    :try_start_0
    iput-object v0, p0, Landroidx/media3/session/MediaSessionService;->CN:Lg65/f;

    .line 89
    .line 90
    monitor-exit v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 91
    invoke-static {p0, v11}, Li05/bg;->J(Landroid/content/Context;Lb19/bz;)Lb14/bc_;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    iput-object v0, p0, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->JZ:Lb14/bc_;

    .line 96
    .line 97
    iget-object v3, v0, Lb14/bc_;->B6:Lb08/c1;

    .line 98
    .line 99
    iget-object v1, v0, Lb14/bc_;->B5:Lb08/c1;

    .line 100
    .line 101
    invoke-virtual {v0}, Lb14/bc_;->FM()V

    .line 102
    .line 103
    .line 104
    iget-boolean v0, v1, Lb08/c1;->F:Z

    .line 105
    .line 106
    if-eq v0, v13, :cond_0

    .line 107
    .line 108
    iput-boolean v13, v1, Lb08/c1;->F:Z

    .line 109
    .line 110
    iget-boolean v0, v1, Lb08/c1;->G:Z

    .line 111
    .line 112
    invoke-virtual {v1, v13, v0}, Lb08/c1;->K(ZZ)V

    .line 113
    .line 114
    .line 115
    :cond_0
    iget-boolean v0, v3, Lb08/c1;->F:Z

    .line 116
    .line 117
    if-eq v0, v13, :cond_1

    .line 118
    .line 119
    iput-boolean v13, v3, Lb08/c1;->F:Z

    .line 120
    .line 121
    iget-boolean v0, v3, Lb08/c1;->G:Z

    .line 122
    .line 123
    invoke-virtual {v3, v13, v0}, Lb08/c1;->L(ZZ)V

    .line 124
    .line 125
    .line 126
    :cond_1
    new-instance v8, Li06/b2;

    .line 127
    .line 128
    new-instance v9, Li06/b1;

    .line 129
    .line 130
    iget-object v0, p0, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->JZ:Lb14/bc_;

    .line 131
    .line 132
    if-eqz v0, :cond_8

    .line 133
    .line 134
    const v1, 0x7f141282

    .line 135
    .line 136
    .line 137
    invoke-static {p0, v1}, Lg35/f;->F(Landroid/content/Context;I)Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v1

    .line 141
    invoke-direct {v9, v0, v1}, Li06/b1;-><init>(Lb05/cp;Ljava/lang/String;)V

    .line 142
    .line 143
    .line 144
    new-instance v0, Li04/b;

    .line 145
    .line 146
    const-string v4, ""

    .line 147
    .line 148
    const-string v5, "bdfa66af8483"

    .line 149
    .line 150
    move-object v2, p0

    .line 151
    const/4 v1, 0x0

    .line 152
    const/4 v3, 0x0

    .line 153
    const/4 v6, 0x0

    .line 154
    const/4 v7, 0x5

    .line 155
    invoke-direct/range {v0 .. v7}, Li04/b;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    .line 156
    .line 157
    .line 158
    new-instance v1, Li05/cl;

    .line 159
    .line 160
    invoke-direct {v1, p0, v13}, Li05/cl;-><init>(Ljava/lang/Object;B)V

    .line 161
    .line 162
    .line 163
    invoke-direct {v8, v9, v0, v1}, Li06/b2;-><init>(Li06/b1;Li04/b;Li05/cl;)V

    .line 164
    .line 165
    .line 166
    new-instance v10, Lb58/cq;

    .line 167
    .line 168
    invoke-direct {v10, p0, v8}, Lb58/cq;-><init>(Landroid/content/Context;Lb05/cp;)V

    .line 169
    .line 170
    .line 171
    new-instance v0, Lf34/g;

    .line 172
    .line 173
    invoke-direct {v0, p0}, Lf34/g;-><init>(Ljava/lang/Object;)V

    .line 174
    .line 175
    .line 176
    iput-object v0, v10, Lb58/cq;->D:Lb58/cs;

    .line 177
    .line 178
    new-instance v3, Landroid/content/Intent;

    .line 179
    .line 180
    const-string v0, "android.intent.action.VIEW"

    .line 181
    .line 182
    invoke-direct {v3, v0}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 183
    .line 184
    .line 185
    new-instance v0, Landroid/content/ComponentName;

    .line 186
    .line 187
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object v1

    .line 191
    const-string v2, "com.anthropic.claude.deeplink.AppOnlyDeepLinkActivity"

    .line 192
    .line 193
    invoke-direct {v0, v1, v2}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 194
    .line 195
    .line 196
    invoke-virtual {v3, v0}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 197
    .line 198
    .line 199
    move-result-object v0

    .line 200
    const/high16 v1, 0x30000000

    .line 201
    .line 202
    invoke-virtual {v0, v1}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 203
    .line 204
    .line 205
    move-result-object v0

    .line 206
    const/high16 v1, 0xc000000

    .line 207
    .line 208
    invoke-static {p0, v11, v0, v1}, Landroid/app/PendingIntent;->getActivity(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 209
    .line 210
    .line 211
    move-result-object v3

    .line 212
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 213
    .line 214
    .line 215
    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 216
    .line 217
    const/16 v0, 0x1f

    .line 218
    .line 219
    if-lt v5, v0, :cond_2

    .line 220
    .line 221
    invoke-static {v3}, Lb16/b;->T(Landroid/app/PendingIntent;)Z

    .line 222
    .line 223
    .line 224
    move-result v0

    .line 225
    invoke-static {v0}, Ll58/m;->N(Z)V

    .line 226
    .line 227
    .line 228
    :cond_2
    iput-object v3, v10, Lb58/cq;->F:Landroid/app/PendingIntent;

    .line 229
    .line 230
    iget-boolean v0, v10, Lb58/cq;->N:Z

    .line 231
    .line 232
    xor-int/2addr v0, v13

    .line 233
    invoke-static {v0}, Ll58/m;->B2(Z)V

    .line 234
    .line 235
    .line 236
    iput-boolean v13, v10, Lb58/cq;->N:Z

    .line 237
    .line 238
    iget-object v6, v10, Lb58/cq;->B:Landroid/content/Context;

    .line 239
    .line 240
    sget-object v0, Lb58/cz;->D:Ljava/lang/Object;

    .line 241
    .line 242
    sget-object v0, Lb58/d7;->BD:Lo50/b4;

    .line 243
    .line 244
    invoke-interface {v0}, Lo50/b4;->get()Ljava/lang/Object;

    .line 245
    .line 246
    .line 247
    move-result-object v0

    .line 248
    check-cast v0, Ljava/lang/Integer;

    .line 249
    .line 250
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 251
    .line 252
    .line 253
    move-result v3

    .line 254
    const/16 v0, 0x1b

    .line 255
    .line 256
    if-ge v5, v0, :cond_3

    .line 257
    .line 258
    invoke-virtual {v6}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 259
    .line 260
    .line 261
    move-result-object v0

    .line 262
    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 263
    .line 264
    .line 265
    move-result-object v0

    .line 266
    const/high16 v1, 0x43a00000    # 320.0f

    .line 267
    .line 268
    invoke-static {v13, v1, v0}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    .line 269
    .line 270
    .line 271
    move-result v0

    .line 272
    float-to-int v0, v0

    .line 273
    invoke-static {v3, v0}, Ljava/lang/Math;->max(II)I

    .line 274
    .line 275
    .line 276
    move-result v3

    .line 277
    :cond_3
    iget-object v0, v10, Lb58/cq;->J:Lb08/f;

    .line 278
    .line 279
    if-nez v0, :cond_4

    .line 280
    .line 281
    new-instance v1, Lb10/l;

    .line 282
    .line 283
    invoke-direct {v1, v6}, Lb10/l;-><init>(Landroid/content/Context;)V

    .line 284
    .line 285
    .line 286
    mul-int/lit8 v0, v3, 0x2

    .line 287
    .line 288
    sub-int/2addr v0, v13

    .line 289
    iput v0, v1, Lb10/l;->CG:I

    .line 290
    .line 291
    new-instance v0, Lb10/m;

    .line 292
    .line 293
    invoke-direct {v0, v1}, Lb10/m;-><init>(Lb10/l;)V

    .line 294
    .line 295
    .line 296
    iput-object v0, v10, Lb58/cq;->J:Lb08/f;

    .line 297
    .line 298
    :cond_4
    new-instance v4, Lb13/c4;

    .line 299
    .line 300
    const/4 v1, 0x4

    .line 301
    invoke-direct {v4, v0, v3, v1}, Lb13/c4;-><init>(Ljava/lang/Object;IB)V

    .line 302
    .line 303
    .line 304
    iput-object v4, v10, Lb58/cq;->J:Lb08/f;

    .line 305
    .line 306
    const/16 v0, 0x1d

    .line 307
    .line 308
    if-ne v5, v0, :cond_6

    .line 309
    .line 310
    new-instance v5, Lj81/bf;

    .line 311
    .line 312
    sget-object v7, Lb58/cq;->P:Ljava/util/concurrent/atomic/AtomicReference;

    .line 313
    .line 314
    invoke-virtual {v7}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 315
    .line 316
    .line 317
    move-result-object v3

    .line 318
    check-cast v3, Lo55/b;

    .line 319
    .line 320
    if-nez v3, :cond_5

    .line 321
    .line 322
    const-class v0, Landroid/view/WindowManager;

    .line 323
    .line 324
    invoke-virtual {v6, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    .line 325
    .line 326
    .line 327
    move-result-object v0

    .line 328
    check-cast v0, Landroid/view/WindowManager;

    .line 329
    .line 330
    invoke-interface {v0}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    .line 331
    .line 332
    .line 333
    move-result-object v0

    .line 334
    new-instance v3, Landroid/graphics/Point;

    .line 335
    .line 336
    invoke-direct {v3}, Landroid/graphics/Point;-><init>()V

    .line 337
    .line 338
    .line 339
    invoke-virtual {v0, v3}, Landroid/view/Display;->getSize(Landroid/graphics/Point;)V

    .line 340
    .line 341
    .line 342
    new-instance v1, Landroid/graphics/Point;

    .line 343
    .line 344
    invoke-direct {v1}, Landroid/graphics/Point;-><init>()V

    .line 345
    .line 346
    .line 347
    invoke-virtual {v0, v1}, Landroid/view/Display;->getRealSize(Landroid/graphics/Point;)V

    .line 348
    .line 349
    .line 350
    new-instance v6, Landroid/graphics/Point;

    .line 351
    .line 352
    iget v0, v1, Landroid/graphics/Point;->y:I

    .line 353
    .line 354
    iget v1, v1, Landroid/graphics/Point;->x:I

    .line 355
    .line 356
    iget v2, v3, Landroid/graphics/Point;->x:I

    .line 357
    .line 358
    sub-int v2, v1, v2

    .line 359
    .line 360
    sub-int v2, v0, v2

    .line 361
    .line 362
    iget v8, v3, Landroid/graphics/Point;->y:I

    .line 363
    .line 364
    sub-int/2addr v0, v8

    .line 365
    sub-int/2addr v1, v0

    .line 366
    invoke-direct {v6, v2, v1}, Landroid/graphics/Point;-><init>(II)V

    .line 367
    .line 368
    .line 369
    iget v0, v3, Landroid/graphics/Point;->x:I

    .line 370
    .line 371
    div-int/lit8 v0, v0, 0x6

    .line 372
    .line 373
    iget v1, v3, Landroid/graphics/Point;->y:I

    .line 374
    .line 375
    div-int/lit8 v1, v1, 0x6

    .line 376
    .line 377
    invoke-static {v0, v1}, Ljava/lang/Math;->max(II)I

    .line 378
    .line 379
    .line 380
    move-result v8

    .line 381
    iget v0, v6, Landroid/graphics/Point;->x:I

    .line 382
    .line 383
    div-int/lit8 v0, v0, 0x6

    .line 384
    .line 385
    iget v1, v6, Landroid/graphics/Point;->y:I

    .line 386
    .line 387
    div-int/lit8 v1, v1, 0x6

    .line 388
    .line 389
    invoke-static {v0, v1}, Ljava/lang/Math;->max(II)I

    .line 390
    .line 391
    .line 392
    move-result v0

    .line 393
    new-instance v3, Lo55/b;

    .line 394
    .line 395
    filled-new-array {v8, v0}, [I

    .line 396
    .line 397
    .line 398
    move-result-object v0

    .line 399
    invoke-direct {v3, v12, v0}, Lo55/b;-><init>(I[I)V

    .line 400
    .line 401
    .line 402
    invoke-virtual {v7, v3}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 403
    .line 404
    .line 405
    :cond_5
    invoke-direct {v5, v4, v3}, Lj81/bf;-><init>(Lb08/f;Lo55/b;)V

    .line 406
    .line 407
    .line 408
    iput-object v5, v10, Lb58/cq;->J:Lb08/f;

    .line 409
    .line 410
    move-object v4, v5

    .line 411
    :cond_6
    new-instance v0, Lio/sentry/internal/debugmeta/d;

    .line 412
    .line 413
    invoke-direct {v0, v4}, Lio/sentry/internal/debugmeta/d;-><init>(Ljava/lang/Object;)V

    .line 414
    .line 415
    .line 416
    iput-object v0, v10, Lb58/cq;->J:Lb08/f;

    .line 417
    .line 418
    new-instance v0, Lb58/cz;

    .line 419
    .line 420
    iget-object v1, v10, Lb58/cq;->B:Landroid/content/Context;

    .line 421
    .line 422
    iget-object v2, v10, Lb58/cq;->C:Li06/b2;

    .line 423
    .line 424
    iget-object v3, v10, Lb58/cq;->F:Landroid/app/PendingIntent;

    .line 425
    .line 426
    iget-object v4, v10, Lb58/cq;->K:Lo51/dk;

    .line 427
    .line 428
    iget-object v5, v10, Lb58/cq;->L:Lo51/dk;

    .line 429
    .line 430
    iget-object v6, v10, Lb58/cq;->M:Lo51/dk;

    .line 431
    .line 432
    iget-object v7, v10, Lb58/cq;->D:Lb58/cs;

    .line 433
    .line 434
    iget-object v8, v10, Lb58/cq;->G:Landroid/os/Bundle;

    .line 435
    .line 436
    iget-object v9, v10, Lb58/cq;->H:Landroid/os/Bundle;

    .line 437
    .line 438
    iget-object v10, v10, Lb58/cq;->J:Lb08/f;

    .line 439
    .line 440
    invoke-direct/range {v0 .. v10}, Lb58/cz;-><init>(Landroid/content/Context;Lb05/cp;Landroid/app/PendingIntent;Lo51/c0;Lo51/c0;Lo51/c0;Lb58/cs;Landroid/os/Bundle;Landroid/os/Bundle;Lb08/f;)V

    .line 441
    .line 442
    .line 443
    iput-object v0, p0, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->K0:Lb58/cz;

    .line 444
    .line 445
    iget-object v0, p0, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->JZ:Lb14/bc_;

    .line 446
    .line 447
    if-eqz v0, :cond_7

    .line 448
    .line 449
    new-instance v1, Li06/k;

    .line 450
    .line 451
    invoke-direct {v1, p0}, Li06/k;-><init>(Lcom/anthropic/claude/media/player/service/FilePlaybackService;)V

    .line 452
    .line 453
    .line 454
    iget-object v0, v0, Lb14/bc_;->Q:Lb08/b2;

    .line 455
    .line 456
    invoke-virtual {v0, v1}, Lb08/b2;->B(Ljava/lang/Object;)V

    .line 457
    .line 458
    .line 459
    return-void

    .line 460
    :cond_7
    const-string v0, "player"

    .line 461
    .line 462
    invoke-static {v0}, Lp70/q;->M(Ljava/lang/String;)V

    .line 463
    .line 464
    .line 465
    throw v11

    .line 466
    :cond_8
    const-string v0, "player"

    .line 467
    .line 468
    invoke-static {v0}, Lp70/q;->M(Ljava/lang/String;)V

    .line 469
    .line 470
    .line 471
    throw v11

    .line 472
    :catchall_0
    move-exception v0

    .line 473
    :try_start_1
    monitor-exit v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 474
    throw v0
.end method

.method public final onDestroy()V
    .locals 9

    sget-object v0, Lh02/g;->D:Ljava/lang/ref/WeakReference;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/anthropic/claude/media/player/service/FilePlaybackService;

    :cond_0
    const/4 v8, 0x0

    if-ne v1, p0, :cond_1

    sput-object v8, Lh02/g;->D:Ljava/lang/ref/WeakReference;

    :cond_1
    iget-object v0, p0, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->K4:Lg02/cr;

    if-eqz v0, :cond_6

    iget-object v7, v0, Lg02/cr;->L:Ljava/lang/Object;

    check-cast v7, Li05/dm;

    if-eqz v7, :cond_6

    iget-object v0, p0, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->JZ:Lb14/bc_;

    if-eqz v0, :cond_5

    invoke-static {v0}, Li05/cs;->R(Lb05/cp;)Z

    move-result v2

    iget-object v0, p0, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->JZ:Lb14/bc_;

    if-eqz v0, :cond_4

    invoke-virtual {v0}, Lb14/bc_;->DS()J

    move-result-wide v3

    iget-object v0, p0, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->JZ:Lb14/bc_;

    if-eqz v0, :cond_3

    invoke-static {v0}, Li05/cs;->N(Lb05/cp;)Ljava/lang/Long;

    move-result-object v5

    iget-boolean v0, v7, Li05/dm;->D:Z

    if-eqz v0, :cond_2

    sget-object v1, Li05/f0;->CJ:Li05/f0;

    goto :goto_0

    :cond_2
    sget-object v1, Li05/f0;->CK:Li05/f0;

    :goto_0
    iget-boolean v0, v7, Li05/dm;->C:Z

    if-nez v0, :cond_6

    iget-object v0, v7, Li05/dm;->B:Li05/f2;

    iget-object v6, v7, Li05/dm;->J:Li05/ct;

    invoke-virtual {v0, v8}, Li05/f2;->B(Z)V

    invoke-virtual/range {v0 .. v6}, Li05/f2;->D(Li05/f0;ZJLjava/lang/Long;Li05/ct;)V

    const/4 v0, 0x1

    iput-boolean v0, v7, Li05/dm;->C:Z

    goto :goto_1

    :cond_3
    const-string v0, "player"

    invoke-static {v0}, Lp70/q;->M(Ljava/lang/String;)V

    throw v8

    :cond_4
    const-string v0, "player"

    invoke-static {v0}, Lp70/q;->M(Ljava/lang/String;)V

    throw v8

    :cond_5
    const-string v0, "player"

    invoke-static {v0}, Lp70/q;->M(Ljava/lang/String;)V

    throw v8

    :cond_6
    :goto_1
    iget-object v0, p0, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->K7:Landroid/os/Handler;

    invoke-virtual {v0, v8}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    iget-object v0, p0, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->K3:Lp51/p;

    invoke-virtual {v0}, Lp51/p;->C()Z

    move-result v0

    if-eqz v0, :cond_7

    iget-object v0, p0, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->K3:Lp51/p;

    invoke-virtual {v0}, Lp51/p;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp90/b8;

    invoke-static {v0, v8}, Lp90/b9;->Q(Lp90/b8;Ljava/util/concurrent/CancellationException;)V

    :cond_7
    iget-object v3, p0, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->K0:Lb58/cz;

    if-eqz v3, :cond_9

    :try_start_0
    sget-object v4, Lb58/cz;->D:Ljava/lang/Object;

    monitor-enter v4
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :try_start_1
    sget-object v0, Lb58/cz;->F:Ljava/util/HashMap;

    iget-object v1, v3, Lb58/cz;->B:Lb58/d7;

    iget-object v1, v1, Lb58/d7;->L:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    monitor-exit v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    iget-object v0, v3, Lb58/cz;->B:Lb58/d7;

    invoke-virtual {v0}, Lb58/d7;->X()V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    goto :goto_2

    :catchall_0
    move-exception v0

    :try_start_3
    monitor-exit v4
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :try_start_4
    throw v0
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    :catch_0
    :goto_2
    iget-object v0, p0, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->JZ:Lb14/bc_;

    if-eqz v0, :cond_8

    invoke-virtual {v0}, Lb14/bc_;->F8()V

    invoke-super {p0}, Landroidx/media3/session/MediaSessionService;->onDestroy()V

    return-void

    :cond_8
    const-string v0, "player"

    invoke-static {v0}, Lp70/q;->M(Ljava/lang/String;)V

    throw v8

    :cond_9
    const-string v0, "session"

    invoke-static {v0}, Lp70/q;->M(Ljava/lang/String;)V

    throw v8
.end method

.method public final onStartCommand(Landroid/content/Intent;II)I
    .locals 4

    iput p3, p0, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->KB:I

    const/4 v2, 0x1

    if-eqz p1, :cond_0

    const-string v0, "androidx.media3.session.NOTIFICATION_DISMISSED_EVENT_KEY"

    const/4 v1, 0x0

    invoke-static {p1, v0, v1}, Lg28/c;->D(Landroid/content/Intent;Ljava/lang/String;Z)Z

    move-result v0

    const/4 v3, 0x1

    if-eq v0, v2, :cond_1

    :cond_0
    const/4 v3, 0x0

    :cond_1
    const/4 v0, 0x0

    if-eqz p1, :cond_2

    invoke-virtual {p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v0

    :cond_2
    const-string v1, "android.intent.action.MEDIA_BUTTON"

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    if-nez v3, :cond_3

    iput-boolean v2, p0, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->K9:Z

    :cond_3
    invoke-virtual {p0}, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->B3()V

    :try_start_0
    invoke-super {p0, p1, p2, p3}, Landroidx/media3/session/MediaSessionService;->onStartCommand(Landroid/content/Intent;II)I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iput-boolean v2, p0, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->K8:Z

    return v2

    :catchall_0
    move-exception v0

    iput-boolean v2, p0, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->K8:Z

    throw v0
.end method

.method public final onTaskRemoved(Landroid/content/Intent;)V
    .locals 2

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1c

    if-ge v0, v1, :cond_0

    iget v0, p0, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->KB:I

    add-int/lit8 v0, v0, 0x1

    iput v0, p0, Lcom/anthropic/claude/media/player/service/FilePlaybackService;->KB:I

    :cond_0
    const-class v0, Lg74/n;

    const/4 v1, 0x0

    invoke-static {v0, v1}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg74/n;

    invoke-virtual {v0}, Lg74/n;->V()V

    invoke-super {p0, p1}, Landroidx/media3/session/MediaSessionService;->onTaskRemoved(Landroid/content/Intent;)V

    return-void
.end method
