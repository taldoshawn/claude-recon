.class public final Lcom/anthropic/claude/artifact/frame/state/c;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final B:Ld54/b70;

.field public final C:Ld71/j0;

.field public final D:Lp96/f;

.field public final F:Lp90/b4;

.field public final G:Ld54/vc;

.field public final H:Lio/sentry/internal/debugmeta/d;

.field public final J:Ld71/j1;

.field public final K:Lg33/n;

.field public final L:Lp69/g;

.field public final M:Ljava/util/LinkedHashMap;

.field public N:I

.field public final P:Lq00/d;

.field public final Q:Ljava/util/LinkedHashMap;

.field public R:Ld69/bb;

.field public final S:Lp52/s;


# direct methods
.method public constructor <init>(Ld69/bg;Ld54/b70;Ld71/j0;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lcom/anthropic/claude/artifact/frame/state/c;->B:Ld54/b70;

    iput-object p3, p0, Lcom/anthropic/claude/artifact/frame/state/c;->C:Ld71/j0;

    iget-object v0, p1, Ld69/bg;->B:Lp96/f;

    iput-object v0, p0, Lcom/anthropic/claude/artifact/frame/state/c;->D:Lp96/f;

    iget-object v0, p1, Ld69/bg;->C:Lp90/b4;

    iput-object v0, p0, Lcom/anthropic/claude/artifact/frame/state/c;->F:Lp90/b4;

    iget-object v0, p1, Ld69/bg;->D:Ld54/vc;

    iput-object v0, p0, Lcom/anthropic/claude/artifact/frame/state/c;->G:Ld54/vc;

    iget-object v0, p1, Ld69/bg;->F:Lio/sentry/internal/debugmeta/d;

    iput-object v0, p0, Lcom/anthropic/claude/artifact/frame/state/c;->H:Lio/sentry/internal/debugmeta/d;

    iget-object v0, p1, Ld69/bg;->G:Ld71/j1;

    iput-object v0, p0, Lcom/anthropic/claude/artifact/frame/state/c;->J:Ld71/j1;

    iget-object v0, p1, Ld69/bg;->H:Lg33/n;

    iput-object v0, p0, Lcom/anthropic/claude/artifact/frame/state/c;->K:Lg33/n;

    iget-object p1, p1, Ld69/bg;->J:Lp69/g;

    iput-object p1, p0, Lcom/anthropic/claude/artifact/frame/state/c;->L:Lp69/g;

    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object v0, p0, Lcom/anthropic/claude/artifact/frame/state/c;->M:Ljava/util/LinkedHashMap;

    new-instance v0, Lq00/d;

    invoke-direct {v0}, Lq00/d;-><init>()V

    iput-object v0, p0, Lcom/anthropic/claude/artifact/frame/state/c;->P:Lq00/d;

    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object v0, p0, Lcom/anthropic/claude/artifact/frame/state/c;->Q:Ljava/util/LinkedHashMap;

    new-instance v0, Lp52/s;

    invoke-direct {v0}, Lp52/s;-><init>()V

    iput-object v0, p0, Lcom/anthropic/claude/artifact/frame/state/c;->S:Lp52/s;

    return-void
.end method


# virtual methods
.method public final B()V
    .locals 3

    iget-object v0, p0, Lcom/anthropic/claude/artifact/frame/state/c;->M:Ljava/util/LinkedHashMap;

    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    invoke-static {v0}, Lp52/b2;->DT(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ld69/b9;

    iget-object v0, v0, Ld69/b9;->D:Lp90/c8;

    invoke-virtual {v0}, Lp90/c8;->CP()Z

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lcom/anthropic/claude/artifact/frame/state/c;->R:Ld69/bb;

    if-eqz v0, :cond_1

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, Lcom/anthropic/claude/artifact/frame/state/c;->F(Ld69/bb;Z)V

    :cond_1
    return-void
.end method

.method public final C(Ld69/bb;Ld69/dd;)V
    .locals 7

    iget-object v0, p1, Ld69/bb;->M:Ljava/util/concurrent/atomic/AtomicLong;

    iget-object v3, p1, Ld69/bb;->L:Lp92/k;

    iget-object v1, p2, Ld69/dd;->K:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v1

    int-to-long v1, v1

    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicLong;->addAndGet(J)J

    move-result-wide v0

    const-wide/32 v4, 0x2000000

    cmp-long v0, v0, v4

    if-lez v0, :cond_0

    const-string v0, "storage could not keep up with the page"

    invoke-virtual {p0, p1, v0}, Lcom/anthropic/claude/artifact/frame/state/c;->G(Ld69/bb;Ljava/lang/String;)V

    return-void

    :cond_0
    iget-object p2, p2, Ld69/dd;->K:Ljava/lang/String;

    invoke-interface {v3, p2}, Lp92/b2;->G(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v0, v0, Lp92/s;

    if-eqz v0, :cond_1

    const-string v0, "a chunk arrived after the save was closed"

    invoke-virtual {p0, p1, v0}, Lcom/anthropic/claude/artifact/frame/state/c;->G(Ld69/bb;Ljava/lang/String;)V

    return-void

    :cond_1
    iget v0, p1, Ld69/bb;->K:I

    add-int/lit8 v0, v0, 0x1

    iput v0, p1, Ld69/bb;->K:I

    iget-object v0, p1, Ld69/bb;->Q:Lp90/cx;

    const/4 v2, 0x0

    if-eqz v0, :cond_2

    invoke-virtual {v0, v2}, Lp90/cm;->J(Ljava/util/concurrent/CancellationException;)V

    :cond_2
    iget v0, p1, Ld69/bb;->K:I

    iget v1, p1, Ld69/bb;->J:I

    iget-object v4, p0, Lcom/anthropic/claude/artifact/frame/state/c;->D:Lp96/f;

    const/4 v5, 0x3

    if-ne v0, v1, :cond_3

    iget-object v0, p1, Ld69/bb;->R:Lp90/bf;

    new-instance v1, Ld51/b7;

    const/4 v6, 0x2

    invoke-direct {v1, v0, v6}, Ld51/b7;-><init>(Lp90/bd;B)V

    invoke-static {v4, v2, v2, v1, v5}, Lp90/b9;->M(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/bf;

    move-result-object v0

    iput-object v0, p1, Ld69/bb;->S:Lp90/bf;

    invoke-virtual {v3, v2}, Lp92/k;->M(Ljava/lang/Throwable;)Z

    iput-object v2, p0, Lcom/anthropic/claude/artifact/frame/state/c;->R:Ld69/bb;

    return-void

    :cond_3
    new-instance v0, Ld69/bc_;

    invoke-direct {v0, p0, p1, v2}, Ld69/bc_;-><init>(Lcom/anthropic/claude/artifact/frame/state/c;Ld69/bb;B)V

    invoke-static {v4, v2, v2, v0, v5}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    move-result-object v0

    iput-object v0, p1, Ld69/bb;->Q:Lp90/cx;

    return-void
.end method

.method public final D(Ljava/lang/String;Ld69/dp;)V
    .locals 3

    new-instance v0, Ld69/gj;

    invoke-direct {v0, p1}, Ld69/gj;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Lcom/anthropic/claude/artifact/frame/state/c;->S:Lp52/s;

    invoke-virtual {v1, v0}, Lp52/s;->addLast(Ljava/lang/Object;)V

    iget v0, v1, Lp52/s;->CH:I

    const/16 v2, 0x8

    if-le v0, v2, :cond_0

    invoke-virtual {v1}, Lp52/s;->removeFirst()Ljava/lang/Object;

    :cond_0
    new-instance v0, Ld69/gj;

    invoke-direct {v0, p1}, Ld69/gj;-><init>(Ljava/lang/String;)V

    iget-object p0, p0, Lcom/anthropic/claude/artifact/frame/state/c;->B:Ld54/b70;

    invoke-virtual {p0, v0, p2}, Ld54/b70;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public final F(Ld69/bb;Z)V
    .locals 3

    iget-boolean v0, p1, Ld69/bb;->T:Z

    iget-object v2, p1, Ld69/bb;->C:Ljava/lang/String;

    if-nez v0, :cond_6

    const/4 v0, 0x1

    iput-boolean v0, p1, Ld69/bb;->T:Z

    new-instance v0, Ld69/gj;

    invoke-direct {v0, v2}, Ld69/gj;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Lcom/anthropic/claude/artifact/frame/state/c;->Q:Ljava/util/LinkedHashMap;

    invoke-interface {v1, v0}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, Lcom/anthropic/claude/artifact/frame/state/c;->R:Ld69/bb;

    const/4 v1, 0x0

    if-ne v0, p1, :cond_0

    iput-object v1, p0, Lcom/anthropic/claude/artifact/frame/state/c;->R:Ld69/bb;

    :cond_0
    iget-object v0, p1, Ld69/bb;->B:Ld69/b9;

    if-eqz v0, :cond_1

    invoke-virtual {v0, v1}, Ld69/b9;->B(Z)V

    :cond_1
    iget-object v0, p1, Ld69/bb;->Q:Lp90/cx;

    if-eqz v0, :cond_2

    invoke-virtual {v0, v1}, Lp90/cm;->J(Ljava/util/concurrent/CancellationException;)V

    :cond_2
    iget-object v0, p1, Ld69/bb;->L:Lp92/k;

    invoke-virtual {v0, v1}, Lp92/k;->J(Ljava/util/concurrent/CancellationException;)V

    iget-object v0, p1, Ld69/bb;->P:Lp90/cx;

    if-eqz v0, :cond_3

    invoke-virtual {v0, v1}, Lp90/cm;->J(Ljava/util/concurrent/CancellationException;)V

    :cond_3
    iget-object v0, p1, Ld69/bb;->R:Lp90/bf;

    if-eqz v0, :cond_4

    invoke-virtual {v0, v1}, Lp90/cm;->J(Ljava/util/concurrent/CancellationException;)V

    :cond_4
    iget-object p1, p1, Ld69/bb;->S:Lp90/bf;

    if-eqz p1, :cond_5

    invoke-virtual {p1, v1}, Lp90/cm;->J(Ljava/util/concurrent/CancellationException;)V

    :cond_5
    if-eqz p2, :cond_6

    sget-object v0, Ld69/dn;->CH:Ld69/dn;

    invoke-virtual {p0, v2, v0}, Lcom/anthropic/claude/artifact/frame/state/c;->D(Ljava/lang/String;Ld69/dp;)V

    :cond_6
    return-void
.end method

.method public final G(Ld69/bb;Ljava/lang/String;)V
    .locals 1

    iget-boolean v0, p1, Ld69/bb;->T:Z

    if-nez v0, :cond_0

    const/4 v0, 0x1

    invoke-virtual {p0, p1, v0}, Lcom/anthropic/claude/artifact/frame/state/c;->F(Ld69/bb;Z)V

    iget-object p1, p1, Ld69/bb;->B:Ld69/b9;

    if-nez p1, :cond_0

    iget-object p0, p0, Lcom/anthropic/claude/artifact/frame/state/c;->C:Ld71/j0;

    invoke-virtual {p0, p2}, Ld71/j0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    return-void
.end method

.method public final H(Ljava/lang/String;)V
    .locals 2

    new-instance v0, Ld69/gj;

    invoke-direct {v0, p1}, Ld69/gj;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Lcom/anthropic/claude/artifact/frame/state/c;->S:Lp52/s;

    invoke-virtual {v1, v0}, Lp52/s;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    new-instance v0, Ld69/gj;

    invoke-direct {v0, p1}, Ld69/gj;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Lcom/anthropic/claude/artifact/frame/state/c;->Q:Ljava/util/LinkedHashMap;

    invoke-interface {v1, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    sget-object v0, Ld69/dn;->CH:Ld69/dn;

    invoke-virtual {p0, p1, v0}, Lcom/anthropic/claude/artifact/frame/state/c;->D(Ljava/lang/String;Ld69/dp;)V

    :cond_0
    return-void
.end method

.method public final J(Ld69/bb;Ld51/bb;)Ljava/lang/Object;
    .locals 11

    .line 1
    iget-object v8, p2, Ld51/bb;->CG:Ljava/lang/Object;

    .line 2
    .line 3
    iget-byte v0, p2, Ld51/bb;->CH:B

    .line 4
    .line 5
    iget-object v7, p0, Lcom/anthropic/claude/artifact/frame/state/c;->F:Lp90/b4;

    .line 6
    .line 7
    sget-object v6, Lp59/b;->CF:Lp59/b;

    .line 8
    .line 9
    const/4 v9, 0x0

    .line 10
    const/4 v10, 0x1

    .line 11
    packed-switch v0, :pswitch_data_0

    .line 12
    .line 13
    .line 14
    iget-object v3, p2, Ld51/bb;->CN:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v3, Ljava/lang/Throwable;

    .line 17
    .line 18
    invoke-static {v8}, Lp51/j;->F(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    goto/16 :goto_9

    .line 22
    .line 23
    :pswitch_0
    invoke-static {v8}, Lp51/j;->F(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    goto/16 :goto_5

    .line 27
    .line 28
    :pswitch_1
    iget-object v4, p2, Ld51/bb;->CM:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast v4, Lp70/b2;

    .line 31
    .line 32
    iget-object v5, p2, Ld51/bb;->CL:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast v5, Lp70/b7;

    .line 35
    .line 36
    iget-object v2, p2, Ld51/bb;->CK:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast v2, Lp70/b7;

    .line 39
    .line 40
    iget-object p1, p2, Ld51/bb;->CJ:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast p1, Ld69/bb;

    .line 43
    .line 44
    :try_start_0
    invoke-static {v8}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Lcom/anthropic/claude/artifact/frame/state/ArtifactFileSaver$SaveRejectedException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Lcom/anthropic/claude/artifact/frame/state/ArtifactFileSaver$NotAllowedException; {:try_start_0 .. :try_end_0} :catch_9
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :catchall_0
    move-exception v3

    .line 49
    goto/16 :goto_7

    .line 50
    .line 51
    :catch_0
    move-exception v0

    .line 52
    goto/16 :goto_2

    .line 53
    .line 54
    :catch_1
    move-exception v3

    .line 55
    goto/16 :goto_3

    .line 56
    .line 57
    :catch_2
    move-exception v0

    .line 58
    goto/16 :goto_6

    .line 59
    .line 60
    :pswitch_2
    invoke-static {v8}, Ld98/fq;->T(Ljava/lang/Object;)Lp70/b7;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    new-instance v5, Lp70/b7;

    .line 65
    .line 66
    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    .line 67
    .line 68
    .line 69
    new-instance v4, Lp70/b2;

    .line 70
    .line 71
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 72
    .line 73
    .line 74
    :try_start_1
    new-instance v0, Lcom/anthropic/claude/artifact/frame/state/b;
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_c
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_b
    .catch Lcom/anthropic/claude/artifact/frame/state/ArtifactFileSaver$SaveRejectedException; {:try_start_1 .. :try_end_1} :catch_a
    .catch Lcom/anthropic/claude/artifact/frame/state/ArtifactFileSaver$NotAllowedException; {:try_start_1 .. :try_end_1} :catch_9
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 75
    .line 76
    move-object v1, p0

    .line 77
    move-object v3, p1

    .line 78
    :try_start_2
    invoke-direct/range {v0 .. v5}, Lcom/anthropic/claude/artifact/frame/state/b;-><init>(Lcom/anthropic/claude/artifact/frame/state/c;Lp70/b7;Ld69/bb;Lp70/b2;Lp70/b7;)V

    .line 79
    .line 80
    .line 81
    iput-object p1, p2, Ld51/bb;->CJ:Ljava/lang/Object;

    .line 82
    .line 83
    iput-object v2, p2, Ld51/bb;->CK:Ljava/lang/Object;

    .line 84
    .line 85
    iput-object v5, p2, Ld51/bb;->CL:Ljava/lang/Object;

    .line 86
    .line 87
    iput-object v4, p2, Ld51/bb;->CM:Ljava/lang/Object;

    .line 88
    .line 89
    iput-byte v10, p2, Ld51/bb;->CH:B

    .line 90
    .line 91
    invoke-static {v7, v0, p2}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v0
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_8
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_7
    .catch Lcom/anthropic/claude/artifact/frame/state/ArtifactFileSaver$SaveRejectedException; {:try_start_2 .. :try_end_2} :catch_6
    .catch Lcom/anthropic/claude/artifact/frame/state/ArtifactFileSaver$NotAllowedException; {:try_start_2 .. :try_end_2} :catch_9
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 95
    if-eq v0, v6, :cond_3

    .line 96
    .line 97
    :goto_0
    :try_start_3
    iget-object v3, v5, Lp70/b7;->CF:Ljava/lang/Object;

    .line 98
    .line 99
    check-cast v3, Ld69/dp;

    .line 100
    .line 101
    if-eqz v3, :cond_0

    .line 102
    .line 103
    iput-boolean v10, p1, Ld69/bb;->T:Z

    .line 104
    .line 105
    iget-object v5, p1, Ld69/bb;->C:Ljava/lang/String;

    .line 106
    .line 107
    iget-object v0, p0, Lcom/anthropic/claude/artifact/frame/state/c;->Q:Ljava/util/LinkedHashMap;

    .line 108
    .line 109
    new-instance v1, Ld69/gj;

    .line 110
    .line 111
    invoke-direct {v1, v5}, Ld69/gj;-><init>(Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    invoke-interface {v0, v1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    invoke-virtual {p0, v5, v3}, Lcom/anthropic/claude/artifact/frame/state/c;->D(Ljava/lang/String;Ld69/dp;)V
    :try_end_3
    .catch Ljava/util/concurrent/CancellationException; {:try_start_3 .. :try_end_3} :catch_5
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_4
    .catch Lcom/anthropic/claude/artifact/frame/state/ArtifactFileSaver$SaveRejectedException; {:try_start_3 .. :try_end_3} :catch_3
    .catch Lcom/anthropic/claude/artifact/frame/state/ArtifactFileSaver$NotAllowedException; {:try_start_3 .. :try_end_3} :catch_9
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 118
    .line 119
    .line 120
    goto :goto_1

    .line 121
    :catch_3
    move-exception v0

    .line 122
    goto :goto_2

    .line 123
    :catch_4
    move-exception v3

    .line 124
    goto :goto_3

    .line 125
    :catch_5
    move-exception v0

    .line 126
    goto/16 :goto_6

    .line 127
    .line 128
    :cond_0
    :try_start_4
    invoke-virtual {p0, p1, v10}, Lcom/anthropic/claude/artifact/frame/state/c;->F(Ld69/bb;Z)V
    :try_end_4
    .catch Ljava/util/concurrent/CancellationException; {:try_start_4 .. :try_end_4} :catch_5
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_4
    .catch Lcom/anthropic/claude/artifact/frame/state/ArtifactFileSaver$SaveRejectedException; {:try_start_4 .. :try_end_4} :catch_3
    .catch Lcom/anthropic/claude/artifact/frame/state/ArtifactFileSaver$NotAllowedException; {:try_start_4 .. :try_end_4} :catch_9
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 129
    .line 130
    .line 131
    :goto_1
    sget-object v0, Lp90/cr;->CG:Lp90/cr;

    .line 132
    .line 133
    invoke-static {v0, v7}, Lm90/jk;->C9(Lp58/k;Lp58/k;)Lp58/k;

    .line 134
    .line 135
    .line 136
    move-result-object v4

    .line 137
    new-instance v3, Ld69/bd;

    .line 138
    .line 139
    invoke-direct {v3, v2, v9}, Ld69/bd;-><init>(Lp70/b7;B)V

    .line 140
    .line 141
    .line 142
    iput-object v9, p2, Ld51/bb;->CJ:Ljava/lang/Object;

    .line 143
    .line 144
    iput-object v9, p2, Ld51/bb;->CK:Ljava/lang/Object;

    .line 145
    .line 146
    iput-object v9, p2, Ld51/bb;->CL:Ljava/lang/Object;

    .line 147
    .line 148
    iput-object v9, p2, Ld51/bb;->CM:Ljava/lang/Object;

    .line 149
    .line 150
    const/4 v0, 0x2

    .line 151
    iput-byte v0, p2, Ld51/bb;->CH:B

    .line 152
    .line 153
    invoke-static {v4, v3, p2}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object p2

    .line 157
    if-ne p2, v6, :cond_2

    .line 158
    .line 159
    goto/16 :goto_8

    .line 160
    .line 161
    :catchall_1
    move-exception v3

    .line 162
    goto/16 :goto_7

    .line 163
    .line 164
    :catch_6
    move-exception v0

    .line 165
    goto :goto_2

    .line 166
    :catch_7
    move-exception v3

    .line 167
    goto :goto_3

    .line 168
    :catch_8
    move-exception v0

    .line 169
    goto :goto_6

    .line 170
    :catch_9
    :try_start_5
    invoke-virtual {p0, p1, v10}, Lcom/anthropic/claude/artifact/frame/state/c;->F(Ld69/bb;Z)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 171
    .line 172
    .line 173
    sget-object v0, Lp90/cr;->CG:Lp90/cr;

    .line 174
    .line 175
    invoke-static {v0, v7}, Lm90/jk;->C9(Lp58/k;Lp58/k;)Lp58/k;

    .line 176
    .line 177
    .line 178
    move-result-object v4

    .line 179
    new-instance v3, Ld69/bd;

    .line 180
    .line 181
    invoke-direct {v3, v2, v9}, Ld69/bd;-><init>(Lp70/b7;B)V

    .line 182
    .line 183
    .line 184
    iput-object v9, p2, Ld51/bb;->CJ:Ljava/lang/Object;

    .line 185
    .line 186
    iput-object v9, p2, Ld51/bb;->CK:Ljava/lang/Object;

    .line 187
    .line 188
    iput-object v9, p2, Ld51/bb;->CL:Ljava/lang/Object;

    .line 189
    .line 190
    iput-object v9, p2, Ld51/bb;->CM:Ljava/lang/Object;

    .line 191
    .line 192
    const/4 v0, 0x6

    .line 193
    iput-byte v0, p2, Ld51/bb;->CH:B

    .line 194
    .line 195
    invoke-static {v4, v3, p2}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    .line 196
    .line 197
    .line 198
    move-result-object p2

    .line 199
    if-ne p2, v6, :cond_2

    .line 200
    .line 201
    goto :goto_8

    .line 202
    :catch_a
    move-exception v0

    .line 203
    :goto_2
    :try_start_6
    iget-object v0, v0, Lcom/anthropic/claude/artifact/frame/state/ArtifactFileSaver$SaveRejectedException;->CF:Ljava/lang/String;

    .line 204
    .line 205
    invoke-virtual {p0, p1, v0}, Lcom/anthropic/claude/artifact/frame/state/c;->G(Ld69/bb;Ljava/lang/String;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 206
    .line 207
    .line 208
    sget-object v0, Lp90/cr;->CG:Lp90/cr;

    .line 209
    .line 210
    invoke-static {v0, v7}, Lm90/jk;->C9(Lp58/k;Lp58/k;)Lp58/k;

    .line 211
    .line 212
    .line 213
    move-result-object v4

    .line 214
    new-instance v3, Ld69/bd;

    .line 215
    .line 216
    invoke-direct {v3, v2, v9}, Ld69/bd;-><init>(Lp70/b7;B)V

    .line 217
    .line 218
    .line 219
    iput-object v9, p2, Ld51/bb;->CJ:Ljava/lang/Object;

    .line 220
    .line 221
    iput-object v9, p2, Ld51/bb;->CK:Ljava/lang/Object;

    .line 222
    .line 223
    iput-object v9, p2, Ld51/bb;->CL:Ljava/lang/Object;

    .line 224
    .line 225
    iput-object v9, p2, Ld51/bb;->CM:Ljava/lang/Object;

    .line 226
    .line 227
    const/4 v0, 0x5

    .line 228
    iput-byte v0, p2, Ld51/bb;->CH:B

    .line 229
    .line 230
    invoke-static {v4, v3, p2}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    .line 231
    .line 232
    .line 233
    move-result-object p2

    .line 234
    if-ne p2, v6, :cond_2

    .line 235
    .line 236
    goto :goto_8

    .line 237
    :catch_b
    move-exception v3

    .line 238
    :goto_3
    :try_start_7
    iget-object v0, p0, Lcom/anthropic/claude/artifact/frame/state/c;->K:Lg33/n;

    .line 239
    .line 240
    invoke-interface {v0}, Lg33/n;->D()Z

    .line 241
    .line 242
    .line 243
    move-result v0

    .line 244
    if-eqz v0, :cond_1

    .line 245
    .line 246
    invoke-virtual {p0, p1, v9}, Lcom/anthropic/claude/artifact/frame/state/c;->F(Ld69/bb;Z)V

    .line 247
    .line 248
    .line 249
    goto :goto_4

    .line 250
    :cond_1
    iget-boolean v0, v4, Lp70/b2;->CF:Z

    .line 251
    .line 252
    invoke-static {v3, v0}, Ld69/bf;->B(Ljava/io/IOException;Z)Ljava/lang/String;

    .line 253
    .line 254
    .line 255
    move-result-object v0

    .line 256
    invoke-virtual {p0, p1, v0}, Lcom/anthropic/claude/artifact/frame/state/c;->G(Ld69/bb;Ljava/lang/String;)V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 257
    .line 258
    .line 259
    :goto_4
    sget-object v0, Lp90/cr;->CG:Lp90/cr;

    .line 260
    .line 261
    invoke-static {v0, v7}, Lm90/jk;->C9(Lp58/k;Lp58/k;)Lp58/k;

    .line 262
    .line 263
    .line 264
    move-result-object v4

    .line 265
    new-instance v3, Ld69/bd;

    .line 266
    .line 267
    invoke-direct {v3, v2, v9}, Ld69/bd;-><init>(Lp70/b7;B)V

    .line 268
    .line 269
    .line 270
    iput-object v9, p2, Ld51/bb;->CJ:Ljava/lang/Object;

    .line 271
    .line 272
    iput-object v9, p2, Ld51/bb;->CK:Ljava/lang/Object;

    .line 273
    .line 274
    iput-object v9, p2, Ld51/bb;->CL:Ljava/lang/Object;

    .line 275
    .line 276
    iput-object v9, p2, Ld51/bb;->CM:Ljava/lang/Object;

    .line 277
    .line 278
    const/4 v0, 0x4

    .line 279
    iput-byte v0, p2, Ld51/bb;->CH:B

    .line 280
    .line 281
    invoke-static {v4, v3, p2}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    .line 282
    .line 283
    .line 284
    move-result-object p2

    .line 285
    if-eq p2, v6, :cond_3

    .line 286
    .line 287
    :cond_2
    :goto_5
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    .line 288
    .line 289
    return-object v0

    .line 290
    :catch_c
    move-exception v0

    .line 291
    :goto_6
    :try_start_8
    invoke-virtual {p0, p1, v9}, Lcom/anthropic/claude/artifact/frame/state/c;->F(Ld69/bb;Z)V

    .line 292
    .line 293
    .line 294
    throw v0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 295
    :goto_7
    sget-object v0, Lp90/cr;->CG:Lp90/cr;

    .line 296
    .line 297
    invoke-static {v0, v7}, Lm90/jk;->C9(Lp58/k;Lp58/k;)Lp58/k;

    .line 298
    .line 299
    .line 300
    move-result-object v5

    .line 301
    new-instance v4, Ld69/bd;

    .line 302
    .line 303
    invoke-direct {v4, v2, v9}, Ld69/bd;-><init>(Lp70/b7;B)V

    .line 304
    .line 305
    .line 306
    iput-object v9, p2, Ld51/bb;->CJ:Ljava/lang/Object;

    .line 307
    .line 308
    iput-object v9, p2, Ld51/bb;->CK:Ljava/lang/Object;

    .line 309
    .line 310
    iput-object v9, p2, Ld51/bb;->CL:Ljava/lang/Object;

    .line 311
    .line 312
    iput-object v9, p2, Ld51/bb;->CM:Ljava/lang/Object;

    .line 313
    .line 314
    iput-object v3, p2, Ld51/bb;->CN:Ljava/lang/Object;

    .line 315
    .line 316
    const/4 v0, 0x7

    .line 317
    iput-byte v0, p2, Ld51/bb;->CH:B

    .line 318
    .line 319
    invoke-static {v5, v4, p2}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    .line 320
    .line 321
    .line 322
    move-result-object v0

    .line 323
    if-ne v0, v6, :cond_4

    .line 324
    .line 325
    :cond_3
    :goto_8
    return-object v6

    .line 326
    :cond_4
    :goto_9
    throw v3

    .line 327
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method
