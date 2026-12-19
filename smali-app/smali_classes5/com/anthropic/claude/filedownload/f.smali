.class public final Lcom/anthropic/claude/filedownload/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lg92/w;


# instance fields
.field public final B:Lh34/h6;

.field public final synthetic B0:Lh34/m4;

.field public final C:Lp92/p;

.field public final D:Lg92/r;

.field public final F:Lp69/g;

.field public final G:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public final H:Z

.field public final J:J

.field public final K:I

.field public final L:Lh34/d3;

.field public final M:J

.field public volatile N:Lg92/s;

.field public volatile P:Le98/bk;

.field public volatile Q:Z

.field public volatile R:Lh34/cp;

.field public volatile S:Lp90/cx;

.field public volatile T:Z

.field public volatile V:Lb05/dh;

.field public volatile W:Ljava/lang/Long;

.field public volatile X:Lp51/q;

.field public Z:Z


# direct methods
.method public synthetic constructor <init>(Lh34/m4;Lh34/h6;Lp92/p;Lg92/r;Lp69/g;)V
    .locals 7

    .line 80
    new-instance v6, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v0, 0x0

    invoke-direct {v6, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    move-object v5, p5

    invoke-direct/range {v0 .. v6}, Lcom/anthropic/claude/filedownload/f;-><init>(Lh34/m4;Lh34/h6;Lp92/p;Lg92/r;Lp69/g;Ljava/util/concurrent/atomic/AtomicBoolean;)V

    return-void
.end method

.method public constructor <init>(Lh34/m4;Lh34/h6;Lp92/p;Lg92/r;Lp69/g;Ljava/util/concurrent/atomic/AtomicBoolean;)V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/filedownload/f;->B0:Lh34/m4;

    iput-object p2, p0, Lcom/anthropic/claude/filedownload/f;->B:Lh34/h6;

    iput-object p3, p0, Lcom/anthropic/claude/filedownload/f;->C:Lp92/p;

    iput-object p4, p0, Lcom/anthropic/claude/filedownload/f;->D:Lg92/r;

    iput-object p5, p0, Lcom/anthropic/claude/filedownload/f;->F:Lp69/g;

    iput-object p6, p0, Lcom/anthropic/claude/filedownload/f;->G:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {p0}, Lcom/anthropic/claude/filedownload/f;->P()Z

    move-result v0

    const/4 v2, 0x0

    if-nez v0, :cond_0

    iget-object v0, p1, Lh34/m4;->N:Lh34/f7;

    iget-object v0, v0, Lh34/f7;->B:Lg21/k;

    sget-object v1, Lh34/g1;->C:Lh34/g1;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lh34/g1;->M()Lg21/n;

    move-result-object v1

    invoke-static {v0, v1}, Lg21/p;->C(Lg21/r;Lg21/n;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v2, 0x1

    :cond_0
    iput-boolean v2, p0, Lcom/anthropic/claude/filedownload/f;->H:Z

    iget-object v0, p1, Lh34/m4;->Q:Lh34/bq;

    invoke-virtual {v0}, Lh34/bq;->B()J

    move-result-wide v0

    iput-wide v0, p0, Lcom/anthropic/claude/filedownload/f;->J:J

    const v0, 0x7f1411ae

    iput v0, p0, Lcom/anthropic/claude/filedownload/f;->K:I

    new-instance v0, Lh34/d3;

    const/16 v1, 0x8

    invoke-direct {v0, v1}, Lh34/d3;-><init>(I)V

    iput-object v0, p0, Lcom/anthropic/claude/filedownload/f;->L:Lh34/d3;

    iget-object p1, p1, Lh34/m4;->J:Lg62/c;

    invoke-interface {p1}, Lg62/c;->B()J

    move-result-wide v0

    iput-wide v0, p0, Lcom/anthropic/claude/filedownload/f;->M:J

    return-void
.end method


# virtual methods
.method public final B()V
    .locals 1

    const/4 v0, 0x0

    :try_start_0
    invoke-virtual {p0, v0}, Lcom/anthropic/claude/filedownload/f;->V(Ljava/lang/Long;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {p0}, Lcom/anthropic/claude/filedownload/f;->L()V

    return-void

    :catchall_0
    move-exception v0

    invoke-virtual {p0}, Lcom/anthropic/claude/filedownload/f;->L()V

    throw v0
.end method

.method public final C()Lg92/s;
    .locals 3

    iget-object v2, p0, Lcom/anthropic/claude/filedownload/f;->N:Lg92/s;

    const/4 v1, 0x0

    if-nez v2, :cond_2

    iget-object v0, p0, Lcom/anthropic/claude/filedownload/f;->P:Le98/bk;

    if-eqz v0, :cond_0

    iget-object v2, v0, Le98/bk;->CF:Ljava/lang/Object;

    check-cast v2, Lg92/s;

    iget-object v0, p0, Lcom/anthropic/claude/filedownload/f;->V:Lb05/dh;

    if-eqz v0, :cond_1

    :cond_0
    const/4 v2, 0x0

    :cond_1
    if-eqz v2, :cond_3

    :cond_2
    iget-boolean v0, p0, Lcom/anthropic/claude/filedownload/f;->T:Z

    if-eqz v0, :cond_4

    :cond_3
    return-object v1

    :cond_4
    invoke-virtual {p0}, Lcom/anthropic/claude/filedownload/f;->T()Z

    move-result v0

    if-eqz v0, :cond_5

    sget-object v0, Lh34/d5;->CH:Lh34/d5;

    invoke-virtual {p0, v0, v1}, Lcom/anthropic/claude/filedownload/f;->G(Lh34/d8;Lg35/h;)V

    invoke-virtual {p0}, Lcom/anthropic/claude/filedownload/f;->L()V

    return-object v1

    :cond_5
    return-object v2
.end method

.method public final F()V
    .locals 8

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/anthropic/claude/filedownload/f;->Q:Z

    iget-object v5, p0, Lcom/anthropic/claude/filedownload/f;->X:Lp51/q;

    if-eqz v5, :cond_1

    iget-object v0, p0, Lcom/anthropic/claude/filedownload/f;->B0:Lh34/m4;

    iget-object v3, v0, Lh34/m4;->V:Ljava/util/concurrent/atomic/AtomicReference;

    :goto_0
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v4

    move-object v0, v4

    check-cast v0, Ljava/util/Map;

    invoke-static {v0, v5}, Lp52/bk;->BF(Ljava/util/Map;Ljava/lang/Object;)Ljava/util/Map;

    move-result-object v0

    :cond_0
    invoke-virtual {v3, v4, v0}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v1

    if-eq v1, v4, :cond_0

    goto :goto_0

    :cond_1
    iget-object v0, p0, Lcom/anthropic/claude/filedownload/f;->B0:Lh34/m4;

    iget-object v0, v0, Lh34/m4;->J:Lg62/c;

    invoke-interface {v0}, Lg62/c;->B()J

    move-result-wide v3

    iget-object v1, p0, Lcom/anthropic/claude/filedownload/f;->S:Lp90/cx;

    if-eqz v1, :cond_3

    iget-object v0, p0, Lcom/anthropic/claude/filedownload/f;->N:Lg92/s;

    if-eqz v0, :cond_2

    const/4 v1, 0x0

    :cond_2
    if-eqz v1, :cond_3

    iget-object v0, p0, Lcom/anthropic/claude/filedownload/f;->B0:Lh34/m4;

    iget-object v6, v0, Lh34/m4;->G:Lg12/z;

    iget-object v0, v0, Lh34/m4;->H:Lg12/j;

    invoke-interface {v0}, Lg12/j;->B()Lp90/b4;

    move-result-object v7

    new-instance v0, Lc86/r;

    move-object v2, p0

    const/16 v5, 0xb

    invoke-direct/range {v0 .. v5}, Lc86/r;-><init>(Ljava/lang/Object;Ljava/lang/Object;JB)V

    const/4 v1, 0x0

    const/4 v2, 0x2

    invoke-static {v6, v7, v1, v0, v2}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    return-void

    :cond_3
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/anthropic/claude/filedownload/f;->V(Ljava/lang/Long;)V

    return-void
.end method

.method public final G(Lh34/d8;Lg35/h;)V
    .locals 4

    new-instance v0, Lb05/dh;

    iget-object v1, p0, Lcom/anthropic/claude/filedownload/f;->B0:Lh34/m4;

    iget-object v1, v1, Lh34/m4;->J:Lg62/c;

    invoke-interface {v1}, Lg62/c;->B()J

    move-result-wide v1

    const/16 v3, 0xd

    invoke-direct {v0, p1, v1, v2, v3}, Lb05/dh;-><init>(Ljava/lang/Object;JB)V

    iput-object v0, p0, Lcom/anthropic/claude/filedownload/f;->V:Lb05/dh;

    return-void
.end method

.method public final H(Lp69/b;)V
    .locals 3

    new-instance v0, Lh14/bp;

    const/16 v1, 0xc

    invoke-direct {v0, p1, v1}, Lh14/bp;-><init>(Lp69/b;B)V

    new-instance v1, Lc67/bh;

    iget-object v2, p0, Lcom/anthropic/claude/filedownload/f;->B0:Lh34/m4;

    invoke-direct {v1, v0, p0, v2}, Lc67/bh;-><init>(Lp69/b;Lcom/anthropic/claude/filedownload/f;Lh34/m4;)V

    invoke-virtual {p0, v1}, Lcom/anthropic/claude/filedownload/f;->R(Lp69/j;)V

    return-void
.end method

.method public final J()Z
    .locals 1

    iget-boolean v0, p0, Lcom/anthropic/claude/filedownload/f;->H:Z

    return v0
.end method

.method public final K()Z
    .locals 5

    iget-object v0, p0, Lcom/anthropic/claude/filedownload/f;->S:Lp90/cx;

    const/4 v4, 0x1

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lp90/cm;->F()Z

    move-result v0

    if-eq v0, v4, :cond_1

    :cond_0
    iget-object v0, p0, Lcom/anthropic/claude/filedownload/f;->W:Ljava/lang/Long;

    if-eqz v0, :cond_2

    iget-object p0, p0, Lcom/anthropic/claude/filedownload/f;->B0:Lh34/m4;

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v0

    iget-object v2, p0, Lh34/m4;->J:Lg62/c;

    invoke-interface {v2}, Lg62/c;->B()J

    move-result-wide v2

    sub-long/2addr v2, v0

    const-wide/32 v0, 0x493e0

    cmp-long v0, v2, v0

    if-gez v0, :cond_2

    :cond_1
    return v4

    :cond_2
    const/4 v0, 0x0

    return v0
.end method

.method public final L()V
    .locals 7

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/anthropic/claude/filedownload/f;->T:Z

    iget-object v3, p0, Lcom/anthropic/claude/filedownload/f;->S:Lp90/cx;

    if-nez v3, :cond_0

    return-void

    :cond_0
    const/4 v5, 0x0

    invoke-virtual {v3, v5}, Lp90/cm;->J(Ljava/util/concurrent/CancellationException;)V

    iget-object v0, p0, Lcom/anthropic/claude/filedownload/f;->B0:Lh34/m4;

    iget-object v1, v0, Lh34/m4;->G:Lg12/z;

    iget-object v0, v0, Lh34/m4;->H:Lg12/j;

    invoke-interface {v0}, Lg12/j;->C()Lp90/b4;

    move-result-object v0

    new-instance v2, Lg82/fh;

    iget-object v4, p0, Lcom/anthropic/claude/filedownload/f;->B0:Lh34/m4;

    const/16 v6, 0x11

    invoke-direct {v2, v3, p0, v4, v6}, Lg82/fh;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    const/4 v3, 0x2

    invoke-static {v1, v0, v5, v2, v3}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    return-void
.end method

.method public final M(Lh34/lv;Lp69/g;)Lg35/h;
    .locals 4

    instance-of v0, p1, Lh34/lt;

    if-eqz v0, :cond_2

    check-cast p1, Lh34/lt;

    iget-boolean v0, p1, Lh34/lt;->CF:Z

    if-eqz v0, :cond_1

    new-instance v0, Lf45/m;

    const/16 v1, 0x1c

    invoke-direct {v0, p2, v1}, Lf45/m;-><init>(Lp69/g;B)V

    invoke-virtual {p0, v0}, Lcom/anthropic/claude/filedownload/f;->N(Lp69/g;)Lg35/h;

    move-result-object p0

    if-nez p0, :cond_0

    sget-object v0, Lg59/b1;->B:Lg59/b1;

    const-string v0, "drag_out.document_text_readied_as_txt"

    invoke-static {v0}, Lg59/b1;->W(Ljava/lang/String;)V

    :cond_0
    return-object p0

    :cond_1
    invoke-virtual {p0, p2}, Lcom/anthropic/claude/filedownload/f;->N(Lp69/g;)Lg35/h;

    move-result-object p0

    return-object p0

    :cond_2
    instance-of v0, p1, Lh34/lq;

    if-eqz v0, :cond_3

    check-cast p1, Lh34/lq;

    iget-object v0, p1, Lh34/lq;->CG:Lh34/d8;

    iget v1, p1, Lh34/lq;->CF:I

    new-instance v2, Lg35/h;

    invoke-direct {v2, v1}, Lg35/h;-><init>(I)V

    invoke-virtual {p0, v0, v2}, Lcom/anthropic/claude/filedownload/f;->G(Lh34/d8;Lg35/h;)V

    return-object v2

    :cond_3
    sget-object v0, Lh34/lr;->CH:Lh34/lr;

    invoke-static {p1, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_5

    sget-object v3, Lh34/d5;->CH:Lh34/d5;

    iget v0, p0, Lcom/anthropic/claude/filedownload/f;->K:I

    new-instance v1, Lg35/h;

    invoke-direct {v1, v0}, Lg35/h;-><init>(I)V

    iget-boolean v0, p0, Lcom/anthropic/claude/filedownload/f;->Q:Z

    if-nez v0, :cond_4

    const/4 v1, 0x0

    :cond_4
    invoke-virtual {p0, v3, v1}, Lcom/anthropic/claude/filedownload/f;->G(Lh34/d8;Lg35/h;)V

    return-object v1

    :cond_5
    sget-object v0, Lh34/ls;->CH:Lh34/ls;

    invoke-static {p1, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    const/4 v0, 0x0

    if-eqz p1, :cond_6

    return-object v0

    :cond_6
    invoke-static {}, Lo80/k;->X()V

    return-object v0
.end method

.method public final N(Lp69/g;)Lg35/h;
    .locals 5

    iget-object v4, p0, Lcom/anthropic/claude/filedownload/f;->R:Lh34/cp;

    if-nez v4, :cond_0

    iget-object v0, p0, Lcom/anthropic/claude/filedownload/f;->L:Lh34/d3;

    iget v1, p0, Lcom/anthropic/claude/filedownload/f;->K:I

    new-instance v2, Lg35/h;

    invoke-direct {v2, v1}, Lg35/h;-><init>(I)V

    invoke-virtual {p0, v0, v2}, Lcom/anthropic/claude/filedownload/f;->G(Lh34/d8;Lg35/h;)V

    return-object v2

    :cond_0
    invoke-virtual {p0}, Lcom/anthropic/claude/filedownload/f;->T()Z

    move-result v0

    if-eqz v0, :cond_1

    sget-object v0, Lh34/d5;->CH:Lh34/d5;

    iget v1, p0, Lcom/anthropic/claude/filedownload/f;->K:I

    new-instance v2, Lg35/h;

    invoke-direct {v2, v1}, Lg35/h;-><init>(I)V

    invoke-virtual {p0, v0, v2}, Lcom/anthropic/claude/filedownload/f;->G(Lh34/d8;Lg35/h;)V

    return-object v2

    :cond_1
    iget-object v0, p0, Lcom/anthropic/claude/filedownload/f;->P:Le98/bk;

    const/4 v3, 0x0

    if-eqz v0, :cond_2

    iget-object v0, p0, Lcom/anthropic/claude/filedownload/f;->B0:Lh34/m4;

    iget-object v1, v0, Lh34/m4;->C:Lg25/cc;

    iget-object v2, v4, Lh34/cp;->H:Lq41/bf;

    check-cast v1, Lg25/n;

    invoke-virtual {v1, v2}, Lg25/n;->B(Lq41/bf;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v4, v1, p1}, Lh34/m4;->J(Lh34/cp;Ljava/lang/String;Lp69/g;)Lg92/s;

    move-result-object v3

    if-nez v3, :cond_2

    iget-object v0, p0, Lcom/anthropic/claude/filedownload/f;->L:Lh34/d3;

    iget v1, p0, Lcom/anthropic/claude/filedownload/f;->K:I

    new-instance v2, Lg35/h;

    invoke-direct {v2, v1}, Lg35/h;-><init>(I)V

    invoke-virtual {p0, v0, v2}, Lcom/anthropic/claude/filedownload/f;->G(Lh34/d8;Lg35/h;)V

    return-object v2

    :cond_2
    :try_start_0
    invoke-virtual {v4}, Lh34/cp;->N()Ljava/lang/String;

    move-result-object v0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    if-nez v3, :cond_3

    iget-object v1, p0, Lcom/anthropic/claude/filedownload/f;->B0:Lh34/m4;

    invoke-virtual {v1, v4, v0, p1}, Lh34/m4;->J(Lh34/cp;Ljava/lang/String;Lp69/g;)Lg92/s;

    move-result-object v3

    if-nez v3, :cond_3

    iget-object v0, p0, Lcom/anthropic/claude/filedownload/f;->L:Lh34/d3;

    iget v1, p0, Lcom/anthropic/claude/filedownload/f;->K:I

    new-instance v2, Lg35/h;

    invoke-direct {v2, v1}, Lg35/h;-><init>(I)V

    invoke-virtual {p0, v0, v2}, Lcom/anthropic/claude/filedownload/f;->G(Lh34/d8;Lg35/h;)V

    return-object v2

    :cond_3
    iput-object v3, p0, Lcom/anthropic/claude/filedownload/f;->N:Lg92/s;

    iget-object v0, p0, Lcom/anthropic/claude/filedownload/f;->B0:Lh34/m4;

    iget-object v0, v0, Lh34/m4;->J:Lg62/c;

    invoke-interface {v0}, Lg62/c;->B()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/filedownload/f;->W:Ljava/lang/Long;

    const/4 v0, 0x0

    return-object v0

    :catch_0
    move-exception v3

    iget-object v0, p0, Lcom/anthropic/claude/filedownload/f;->B0:Lh34/m4;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v0, Lg59/b1;->B:Lg59/b1;

    sget-object v0, Lg59/z;->CG:Lg59/z;

    const-string v1, "Drag-out copy failed"

    const/16 v2, 0x8

    invoke-static {v3, v1, v0, v2}, Lg59/b1;->L(Ljava/lang/Throwable;Ljava/lang/String;Lg59/z;I)V

    invoke-static {v3}, Lh34/j1;->B9(Ljava/lang/Throwable;)Lh34/bn;

    move-result-object v0

    new-instance v3, Lh34/d3;

    invoke-static {v0}, Lh34/j1;->J(Lh34/bn;)I

    move-result v1

    invoke-direct {v3, v1}, Lh34/d3;-><init>(I)V

    iget v1, p0, Lcom/anthropic/claude/filedownload/f;->K:I

    invoke-static {v0, v1}, Lh34/j1;->R(Lh34/bn;I)I

    move-result v0

    new-instance v1, Lg35/h;

    invoke-direct {v1, v0}, Lg35/h;-><init>(I)V

    invoke-virtual {p0, v3, v1}, Lcom/anthropic/claude/filedownload/f;->G(Lh34/d8;Lg35/h;)V

    return-object v1
.end method

.method public final P()Z
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/filedownload/f;->D:Lg92/r;

    if-nez v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final Q(Ld39/b2;Lh34/jl;)Ljava/lang/Object;
    .locals 5

    iget-object v0, p2, Lh34/jl;->CG:Ljava/lang/Object;

    sget-object v1, Lp59/b;->CF:Lp59/b;

    iget-byte v2, p2, Lh34/jl;->CH:B

    const/4 v3, 0x1

    if-eqz v2, :cond_1

    iget-object p1, p2, Lh34/jl;->CK:Ljava/lang/Object;

    check-cast p1, Lp70/b2;

    if-eq v2, v3, :cond_0

    :try_start_0
    invoke-static {v0}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception p2

    goto :goto_3

    :cond_0
    iget-object v2, p2, Lh34/jl;->CJ:Ljava/lang/Object;

    check-cast v2, Ld39/b2;

    :try_start_1
    invoke-static {v0}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    :cond_1
    invoke-static {v0}, Ld98/fq;->S(Ljava/lang/Object;)Lp70/b2;

    move-result-object v0

    :try_start_2
    iget-object v2, p0, Lcom/anthropic/claude/filedownload/f;->S:Lp90/cx;

    if-eqz v2, :cond_2

    iput-object p1, p2, Lh34/jl;->CJ:Ljava/lang/Object;

    iput-object v0, p2, Lh34/jl;->CK:Ljava/lang/Object;

    iput-byte v3, p2, Lh34/jl;->CH:B

    invoke-virtual {v2, p2}, Lp90/cm;->C6(Lp58/f;)Ljava/lang/Object;

    move-result-object v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    if-ne v2, v1, :cond_2

    goto :goto_1

    :catchall_1
    move-exception p2

    move-object p1, v0

    goto :goto_3

    :cond_2
    move-object v2, p1

    move-object p1, v0

    :goto_0
    :try_start_3
    invoke-virtual {p0}, Lcom/anthropic/claude/filedownload/f;->C()Lg92/s;

    move-result-object v0

    if-eqz v0, :cond_3

    sget-object v3, Lp90/cr;->CG:Lp90/cr;

    new-instance v4, Lh34/l8;

    invoke-direct {v4, p1, v2, v0}, Lh34/l8;-><init>(Lp70/b2;Lp69/j;Lg92/s;)V

    const/4 v0, 0x0

    iput-object v0, p2, Lh34/jl;->CJ:Ljava/lang/Object;

    iput-object p1, p2, Lh34/jl;->CK:Ljava/lang/Object;

    const/4 v0, 0x2

    iput-byte v0, p2, Lh34/jl;->CH:B

    invoke-static {v3, v4, p2}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_3

    :goto_1
    return-object v1

    :cond_3
    :goto_2
    iget-boolean p2, p1, Lp70/b2;->CF:Z

    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    iget-boolean p1, p1, Lp70/b2;->CF:Z

    if-nez p1, :cond_4

    invoke-virtual {p0}, Lcom/anthropic/claude/filedownload/f;->L()V

    :cond_4
    return-object p2

    :goto_3
    iget-boolean p1, p1, Lp70/b2;->CF:Z

    if-nez p1, :cond_5

    invoke-virtual {p0}, Lcom/anthropic/claude/filedownload/f;->L()V

    :cond_5
    throw p2
.end method

.method public final R(Lp69/j;)V
    .locals 5

    iget-object v0, p0, Lcom/anthropic/claude/filedownload/f;->B0:Lh34/m4;

    iget-object v0, v0, Lh34/m4;->L:Lg33/n;

    invoke-interface {v0}, Lg33/n;->D()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Lcom/anthropic/claude/filedownload/f;->B0:Lh34/m4;

    iget-object v1, v0, Lh34/m4;->G:Lg12/z;

    iget-object v0, v0, Lh34/m4;->H:Lg12/j;

    invoke-interface {v0}, Lg12/j;->C()Lp90/b4;

    move-result-object v0

    new-instance v2, Lh34/km;

    iget-object v3, p0, Lcom/anthropic/claude/filedownload/f;->B0:Lh34/m4;

    const/4 v4, 0x1

    invoke-direct {v2, p0, p1, v3, v4}, Lh34/km;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    const/4 v3, 0x0

    const/4 v4, 0x2

    invoke-static {v1, v0, v3, v2, v4}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    move-result-object v0

    new-instance v1, Lh14/h6;

    const/16 v2, 0x13

    invoke-direct {v1, p0, v2}, Lh14/h6;-><init>(Ljava/lang/Object;B)V

    invoke-virtual {v0, v1}, Lp90/cm;->BM(Lp69/g;)Lp90/bp;

    iput-object v0, p0, Lcom/anthropic/claude/filedownload/f;->S:Lp90/cx;

    return-void
.end method

.method public final S(Ljava/lang/String;Lp69/g;Ljava/lang/Object;)V
    .locals 6

    iget-object v0, p0, Lcom/anthropic/claude/filedownload/f;->B0:Lh34/m4;

    iget-boolean v1, p0, Lcom/anthropic/claude/filedownload/f;->H:Z

    if-eqz v1, :cond_1

    iget-object v0, v0, Lh34/m4;->T:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Set;

    invoke-interface {v0, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    iget-object v0, p0, Lcom/anthropic/claude/filedownload/f;->B0:Lh34/m4;

    iget-object v0, v0, Lh34/m4;->B:Lh34/dc;

    invoke-virtual {p0, p1}, Lcom/anthropic/claude/filedownload/f;->W(Ljava/lang/String;)Lh34/cp;

    move-result-object v3

    const/4 v2, 0x0

    if-eqz v3, :cond_0

    iget-object v0, p0, Lcom/anthropic/claude/filedownload/f;->B0:Lh34/m4;

    iget-object v5, v0, Lh34/m4;->B:Lh34/dc;

    new-instance v4, Lh02/w;

    const/16 v1, 0x15

    invoke-direct {v4, p0, p1, p3, v1}, Lh02/w;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    check-cast v5, Lh34/k;

    iget-object v0, v0, Lh34/m4;->C:Lg25/cc;

    iget-object v1, v3, Lh34/cp;->H:Lq41/bf;

    check-cast v0, Lg25/n;

    invoke-virtual {v0, v1}, Lg25/n;->B(Lq41/bf;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v5, v0, p2}, Lh34/k;->B(Ljava/lang/String;Lp69/g;)Lg92/s;

    move-result-object p2

    if-eqz p2, :cond_0

    new-instance v0, Lh34/fq;

    iget-object v1, p2, Lg92/s;->B:Landroid/net/Uri;

    invoke-direct {v0, v1, v4}, Lh34/fq;-><init>(Landroid/net/Uri;Lh02/w;)V

    new-instance v2, Le98/bk;

    invoke-direct {v2, p2, v0}, Le98/bk;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    :cond_0
    iput-object v2, p0, Lcom/anthropic/claude/filedownload/f;->P:Le98/bk;

    return-void

    :cond_1
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :cond_2
    return-void
.end method

.method public final T()Z
    .locals 5

    iget-object v3, p0, Lcom/anthropic/claude/filedownload/f;->B0:Lh34/m4;

    const/4 v4, 0x1

    :try_start_0
    iget-object v0, v3, Lh34/m4;->L:Lg33/n;

    invoke-interface {v0}, Lg33/n;->D()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, v3, Lh34/m4;->M:Lg66/bg;

    invoke-virtual {v0}, Lg66/bg;->M()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object p0, p0, Lcom/anthropic/claude/filedownload/f;->B:Lh34/h6;

    invoke-interface {p0}, Lh34/h6;->B()Z

    move-result v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    return v0

    :catch_0
    move-exception v0

    goto :goto_0

    :cond_0
    return v4

    :goto_0
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v1, Lg59/b1;->B:Lg59/b1;

    sget-object v1, Lg59/z;->CG:Lg59/z;

    const-string v2, "Drag-out copy failed"

    const/16 v3, 0x8

    invoke-static {v0, v2, v1, v3}, Lg59/b1;->L(Ljava/lang/Throwable;Ljava/lang/String;Lg59/z;I)V

    return v4
.end method

.method public final V(Ljava/lang/Long;)V
    .locals 8

    iget-object v0, p0, Lcom/anthropic/claude/filedownload/f;->D:Lg92/r;

    if-eqz v0, :cond_7

    iget-boolean v0, p0, Lcom/anthropic/claude/filedownload/f;->Z:Z

    if-nez v0, :cond_7

    iget-object v0, p0, Lcom/anthropic/claude/filedownload/f;->B0:Lh34/m4;

    iget-object v0, v0, Lh34/m4;->L:Lg33/n;

    invoke-interface {v0}, Lg33/n;->D()Z

    move-result v0

    if-nez v0, :cond_7

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/anthropic/claude/filedownload/f;->Z:Z

    iget-object v0, p0, Lcom/anthropic/claude/filedownload/f;->B0:Lh34/m4;

    iget-object v0, v0, Lh34/m4;->J:Lg62/c;

    invoke-interface {v0}, Lg62/c;->B()J

    move-result-wide v5

    iget-object v4, p0, Lcom/anthropic/claude/filedownload/f;->V:Lb05/dh;

    if-eqz p1, :cond_0

    if-nez v4, :cond_0

    sget-object v3, Lh34/d6;->CH:Lh34/d6;

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Lcom/anthropic/claude/filedownload/f;->T()Z

    move-result v0

    if-eqz v0, :cond_1

    sget-object v3, Lh34/d5;->CH:Lh34/d5;

    goto :goto_0

    :cond_1
    if-eqz v4, :cond_2

    iget-object v3, v4, Lb05/dh;->CH:Ljava/lang/Object;

    check-cast v3, Lh34/d8;

    goto :goto_0

    :cond_2
    iget-object v0, p0, Lcom/anthropic/claude/filedownload/f;->N:Lg92/s;

    if-eqz v0, :cond_3

    sget-object v3, Lh34/d4;->CH:Lh34/d4;

    goto :goto_0

    :cond_3
    sget-object v3, Lh34/d2;->CH:Lh34/d2;

    :goto_0
    if-eqz v4, :cond_5

    instance-of v0, v3, Lh34/d3;

    if-nez v0, :cond_4

    sget-object v0, Lh34/d7;->CH:Lh34/d7;

    invoke-static {v3, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_4

    const/4 v4, 0x0

    :cond_4
    if-eqz v4, :cond_5

    iget-wide v5, v4, Lb05/dh;->CG:J

    goto :goto_1

    :cond_5
    if-eqz p1, :cond_6

    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    move-result-wide v5

    :cond_6
    :goto_1
    :try_start_0
    iget-object v7, p0, Lcom/anthropic/claude/filedownload/f;->F:Lp69/g;

    new-instance v4, Lh34/d9;

    iget-object v0, p0, Lcom/anthropic/claude/filedownload/f;->D:Lg92/r;

    iget-wide p0, p0, Lcom/anthropic/claude/filedownload/f;->M:J

    sub-long/2addr v5, p0

    invoke-direct {v4, v3, v0, v5, v6}, Lh34/d9;-><init>(Lh34/d8;Lg92/r;J)V

    invoke-interface {v7, v4}, Lp69/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception v0

    sget-object v1, Lg59/b1;->B:Lg59/b1;

    const-string v1, "Drag-out report failed"

    const/4 v2, 0x0

    const/16 v3, 0xc

    invoke-static {v0, v1, v2, v3}, Lg59/b1;->L(Ljava/lang/Throwable;Ljava/lang/String;Lg59/z;I)V

    :cond_7
    return-void
.end method

.method public final W(Ljava/lang/String;)Lh34/cp;
    .locals 7

    iget-object v3, p0, Lcom/anthropic/claude/filedownload/f;->B0:Lh34/m4;

    iget-object v0, v3, Lh34/m4;->F:Lg25/m;

    const-string v5, "dragout"

    invoke-virtual {v0, v5}, Lg25/m;->C(Ljava/lang/String;)Lq41/bf;

    move-result-object v0

    invoke-virtual {v3, v0}, Lh34/m4;->G(Lq41/bf;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v4, v3, Lh34/m4;->P:Lh34/cq;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-wide v0, p0, Lcom/anthropic/claude/filedownload/f;->J:J

    invoke-static {v0, v1}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object v2

    new-instance v6, Lh34/bp;

    invoke-direct {v6, v0, v1}, Lh34/bp;-><init>(J)V

    invoke-virtual {v4}, Lh34/cq;->H()Lg25/l;

    move-result-object v0

    invoke-virtual {v4, v2, p1, v6, v0}, Lh34/cq;->M(Ljava/lang/String;Ljava/lang/String;Lh34/bp;Lg25/l;)Lh34/cp;

    move-result-object p1

    iget-object v0, p1, Lh34/cp;->H:Lq41/bf;

    invoke-virtual {v3, v0, v5}, Lh34/m4;->H(Lq41/bf;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    return-object p1

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public final X(I)V
    .locals 7

    invoke-virtual {p0}, Lcom/anthropic/claude/filedownload/f;->P()Z

    move-result v0

    if-nez v0, :cond_1

    iget-boolean v0, p0, Lcom/anthropic/claude/filedownload/f;->T:Z

    if-nez v0, :cond_1

    iget-boolean v0, p0, Lcom/anthropic/claude/filedownload/f;->Q:Z

    if-nez v0, :cond_0

    invoke-virtual {p0}, Lcom/anthropic/claude/filedownload/f;->T()Z

    move-result v0

    if-nez v0, :cond_1

    :cond_0
    iget-object v0, p0, Lcom/anthropic/claude/filedownload/f;->G:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->getAndSet(Z)Z

    move-result v0

    if-nez v0, :cond_1

    iget-object p0, p0, Lcom/anthropic/claude/filedownload/f;->C:Lp92/p;

    new-instance v0, Lk42/g;

    new-instance v1, Lg35/h;

    invoke-direct {v1, p1}, Lg35/h;-><init>(I)V

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/16 v6, 0x1e

    invoke-direct/range {v0 .. v6}, Lk42/g;-><init>(Lg35/m;Lk42/p;Lp69/b;Lk42/b0;II)V

    invoke-interface {p0, v0}, Lp92/b2;->G(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1
    return-void
.end method

.method public final Z(Ljava/lang/String;ILp90/c7;Lq41/n;ZZ)Lh34/lv;
    .locals 6

    iget-object v0, p0, Lcom/anthropic/claude/filedownload/f;->B0:Lh34/m4;

    iget-object v0, v0, Lh34/m4;->B:Lh34/dc;

    invoke-virtual {p0, p1}, Lcom/anthropic/claude/filedownload/f;->W(Ljava/lang/String;)Lh34/cp;

    move-result-object p1

    if-nez p1, :cond_0

    new-instance v0, Lh34/lq;

    iget v1, p0, Lcom/anthropic/claude/filedownload/f;->K:I

    iget-object p0, p0, Lcom/anthropic/claude/filedownload/f;->L:Lh34/d3;

    invoke-direct {v0, v1, p0}, Lh34/lq;-><init>(ILh34/d8;)V

    return-object v0

    :cond_0
    :try_start_0
    sget-object v3, Lq41/w;->CF:Lq41/b7;

    iget-object v0, p1, Lh34/cp;->H:Lq41/bf;

    invoke-virtual {v0}, Lq41/bf;->J()Lq41/bf;

    move-result-object v0

    if-eqz v0, :cond_9

    const/4 v1, 0x1

    invoke-virtual {v3, v0, v1}, Lq41/b7;->W(Lq41/bf;Z)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1

    iget-object v0, p0, Lcom/anthropic/claude/filedownload/f;->B0:Lh34/m4;

    iget-object v3, v0, Lh34/m4;->S:Lo88/f;

    monitor-enter v3

    :try_start_1
    iget-object v0, v0, Lh34/m4;->R:Ljava/util/LinkedHashSet;

    invoke-interface {v0, p1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    monitor-exit v3

    iput-object p1, p0, Lcom/anthropic/claude/filedownload/f;->R:Lh34/cp;

    if-eqz p6, :cond_1

    :try_start_2
    iget-object v0, p0, Lcom/anthropic/claude/filedownload/f;->B0:Lh34/m4;

    iget-object v0, v0, Lh34/m4;->B:Lh34/dc;

    goto :goto_0

    :catchall_0
    move-exception v0

    goto/16 :goto_3

    :cond_1
    :goto_0
    new-instance v3, Lcom/anthropic/claude/filedownload/d;

    invoke-direct {v3, p3}, Lcom/anthropic/claude/filedownload/d;-><init>(Lp90/c7;)V

    new-instance v0, Lh34/cn;

    const/4 v1, 0x0

    invoke-direct {v0, p1, v1}, Lh34/cn;-><init>(Ljava/lang/Object;B)V

    const-wide/32 v1, 0x1e00000

    invoke-static {p4, v0, v1, v2, v3}, Lh02/bn;->Z(Lq41/n;Lp69/b;JLp69/g;)Li22/t;

    move-result-object v3

    move-object v0, v3

    check-cast v0, Lg51/c;

    instance-of v1, v0, Li22/s;

    const/4 v2, 0x0

    if-nez v1, :cond_2

    instance-of v0, v0, Li22/r;

    const/4 v2, -0x2

    if-eqz v0, :cond_2

    const/4 v2, 0x1

    :cond_2
    const/4 v0, -0x1

    if-eq v2, v0, :cond_8

    if-eqz v2, :cond_4

    move-object v0, v3

    check-cast v0, Li22/r;

    iget-object v0, v0, Li22/r;->JX:Ljava/io/IOException;

    instance-of v0, v0, Lcom/anthropic/claude/networking/http/BodyOverLimit;

    if-eqz v0, :cond_3

    new-instance v3, Lh34/lq;

    sget-object v0, Lh34/d7;->CH:Lh34/d7;

    invoke-direct {v3, p2, v0}, Lh34/lq;-><init>(ILh34/d8;)V

    goto :goto_1

    :cond_3
    check-cast v3, Li22/r;

    iget-object v0, v3, Li22/r;->JX:Ljava/io/IOException;

    invoke-static {v0}, Lh34/j1;->B9(Ljava/lang/Throwable;)Lh34/bn;

    move-result-object v4

    new-instance v3, Lh34/lq;

    iget v0, p0, Lcom/anthropic/claude/filedownload/f;->K:I

    invoke-static {v4, v0}, Lh34/j1;->R(Lh34/bn;I)I

    move-result v5

    new-instance v0, Lh34/d3;

    invoke-static {v4}, Lh34/j1;->J(Lh34/bn;)I

    move-result v1

    invoke-direct {v0, v1}, Lh34/d3;-><init>(I)V

    invoke-direct {v3, v5, v0}, Lh34/lq;-><init>(ILh34/d8;)V

    :goto_1
    const/4 v0, 0x0

    goto :goto_2

    :cond_4
    invoke-interface {p3}, Lp90/c7;->F()Z

    move-result p3

    if-nez p3, :cond_5

    sget-object v3, Lh34/ls;->CH:Lh34/ls;

    goto :goto_1

    :cond_5
    invoke-virtual {p0}, Lcom/anthropic/claude/filedownload/f;->T()Z

    move-result v0

    if-eqz v0, :cond_6

    sget-object v3, Lh34/lr;->CH:Lh34/lr;

    goto :goto_1

    :cond_6
    new-instance v3, Lh34/lt;

    invoke-direct {v3, p5}, Lh34/lt;-><init>(Z)V
    :try_end_2
    .catch Lcom/anthropic/claude/filedownload/SharedDragOutStore$PressLetGo; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    const/4 v0, 0x1

    :goto_2
    if-nez v0, :cond_7

    iget-object p0, p0, Lcom/anthropic/claude/filedownload/f;->B0:Lh34/m4;

    invoke-virtual {p0, p1}, Lh34/m4;->D(Lh34/cp;)V

    :cond_7
    return-object v3

    :cond_8
    :try_start_3
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    throw v0
    :try_end_3
    .catch Lcom/anthropic/claude/filedownload/SharedDragOutStore$PressLetGo; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :catch_0
    :try_start_4
    sget-object v0, Lh34/ls;->CH:Lh34/ls;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    iget-object p0, p0, Lcom/anthropic/claude/filedownload/f;->B0:Lh34/m4;

    invoke-virtual {p0, p1}, Lh34/m4;->D(Lh34/cp;)V

    return-object v0

    :goto_3
    iget-object p0, p0, Lcom/anthropic/claude/filedownload/f;->B0:Lh34/m4;

    invoke-virtual {p0, p1}, Lh34/m4;->D(Lh34/cp;)V

    throw v0

    :catchall_1
    move-exception v0

    monitor-exit v3

    throw v0

    :cond_9
    :try_start_5
    const-string v0, "Required value was null."

    new-instance v1, Ljava/lang/IllegalStateException;

    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_1

    :catch_1
    new-instance v0, Lh34/lq;

    iget v1, p0, Lcom/anthropic/claude/filedownload/f;->K:I

    iget-object p0, p0, Lcom/anthropic/claude/filedownload/f;->L:Lh34/d3;

    invoke-direct {v0, v1, p0}, Lh34/lq;-><init>(ILh34/d8;)V

    return-object v0
.end method
