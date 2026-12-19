.class public final Lcom/anthropic/claude/bell/tts/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ll09/dz;


# instance fields
.field public final B:Ld92/c5;

.field public final C:Ld94/w;

.field public final D:Lp51/p;

.field public F:Lb08/bs;

.field public final G:Ljava/util/HashMap;

.field public H:Ljava/io/IOException;

.field public J:Z


# direct methods
.method public constructor <init>(Ld89/c1;Ld92/c5;Ld94/w;)V
    .locals 1

    sget-object v0, Ld94/bc_;->CF:Ld94/bc_;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lcom/anthropic/claude/bell/tts/b;->B:Ld92/c5;

    iput-object p3, p0, Lcom/anthropic/claude/bell/tts/b;->C:Ld94/w;

    invoke-static {p1}, Lp51/j;->D(Lp69/b;)Lp51/p;

    move-result-object p1

    iput-object p1, p0, Lcom/anthropic/claude/bell/tts/b;->D:Lp51/p;

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lcom/anthropic/claude/bell/tts/b;->G:Ljava/util/HashMap;

    return-void
.end method


# virtual methods
.method public final C()V
    .locals 2

    iget-object v0, p0, Lcom/anthropic/claude/bell/tts/b;->F:Lb08/bs;

    if-eqz v0, :cond_0

    const/4 v1, 0x0

    iput-object v1, p0, Lcom/anthropic/claude/bell/tts/b;->F:Lb08/bs;

    iget-object v0, v0, Lb08/bs;->F:Ljava/lang/Object;

    check-cast v0, Ld94/cb;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ld94/cb;->B()V

    :cond_0
    return-void
.end method

.method public final J()Z
    .locals 6

    iget-object v0, p0, Lcom/anthropic/claude/bell/tts/b;->F:Lb08/bs;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    iput-object v2, p0, Lcom/anthropic/claude/bell/tts/b;->F:Lb08/bs;

    iget-object v2, v0, Lb08/bs;->F:Ljava/lang/Object;

    check-cast v2, Ld94/cb;

    if-nez v2, :cond_1

    :goto_0
    return v1

    :cond_1
    :try_start_0
    iget-object v3, v0, Lb08/bs;->G:Ljava/lang/Object;

    check-cast v3, Lq41/l;

    iget-wide v4, v3, Lq41/l;->CG:J

    invoke-virtual {v3, v4, v5}, Lq41/l;->CW(J)[B

    move-result-object v3

    iget-object v4, v2, Ld94/cb;->D:Lo88/f;

    monitor-enter v4
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    :try_start_1
    iget-object v5, v2, Ld94/cb;->B:Lc6/k;

    iget-object v5, v5, Lc6/k;->CG:Ljava/lang/Object;

    check-cast v5, Ljava/io/RandomAccessFile;

    invoke-virtual {v5, v3}, Ljava/io/RandomAccessFile;->write([B)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    monitor-exit v4

    iget-object v3, p0, Lcom/anthropic/claude/bell/tts/b;->G:Ljava/util/HashMap;

    iget v4, v0, Lb08/bs;->C:I

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    new-instance v5, Ld94/l;

    iget v0, v0, Lb08/bs;->D:I

    invoke-direct {v5, v0, v2}, Ld94/l;-><init>(ILd94/cb;)V

    invoke-virtual {v3, v4, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/4 p0, 0x1

    return p0

    :catch_0
    move-exception v0

    goto :goto_1

    :catchall_0
    move-exception v0

    monitor-exit v4

    throw v0
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0

    :goto_1
    iput-object v0, p0, Lcom/anthropic/claude/bell/tts/b;->H:Ljava/io/IOException;

    invoke-virtual {v2}, Ld94/cb;->B()V

    return v1
.end method

.method public final K(I)Ljava/util/List;
    .locals 6

    iget-object p0, p0, Lcom/anthropic/claude/bell/tts/b;->G:Ljava/util/HashMap;

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-virtual {p0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ld94/l;

    if-nez p0, :cond_0

    goto :goto_1

    :cond_0
    :try_start_0
    new-instance p1, Lq41/l;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iget-object v0, p0, Ld94/l;->B:Ld94/cb;

    iget-object v1, v0, Ld94/cb;->D:Lo88/f;

    monitor-enter v1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    :try_start_1
    iget-object v0, v0, Ld94/cb;->B:Lc6/k;

    iget-object v0, v0, Lc6/k;->CG:Ljava/lang/Object;

    check-cast v0, Ljava/io/RandomAccessFile;

    const-wide/16 v2, 0x0

    invoke-virtual {v0, v2, v3}, Ljava/io/RandomAccessFile;->seek(J)V

    invoke-virtual {v0}, Ljava/io/RandomAccessFile;->length()J

    move-result-wide v2

    long-to-int v2, v2

    new-array v3, v2, [B

    invoke-virtual {v0, v3}, Ljava/io/RandomAccessFile;->readFully([B)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    monitor-exit v1

    const/4 v0, 0x0

    invoke-virtual {p1, v3, v0, v2}, Lq41/l;->write([BII)V

    iget p0, p0, Ld94/l;->C:I

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1, p0}, Ljava/util/ArrayList;-><init>(I)V

    :goto_0
    if-ge v0, p0, :cond_1

    invoke-virtual {p1}, Lq41/l;->readShort()S

    move-result v2

    int-to-long v2, v2

    const-wide/32 v4, 0xffff

    and-long/2addr v2, v4

    invoke-virtual {p1, v2, v3}, Lq41/l;->CW(J)[B

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_1
    return-object v1

    :catchall_0
    move-exception p0

    monitor-exit v1

    throw p0
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0

    :catch_0
    :goto_1
    const/4 p0, 0x0

    return-object p0
.end method

.method public final L(I)V
    .locals 4

    invoke-virtual {p0}, Lcom/anthropic/claude/bell/tts/b;->C()V

    invoke-virtual {p0, p1}, Lcom/anthropic/claude/bell/tts/b;->remove(I)V

    const/4 v0, 0x0

    iput-object v0, p0, Lcom/anthropic/claude/bell/tts/b;->H:Ljava/io/IOException;

    iget-object v3, p0, Lcom/anthropic/claude/bell/tts/b;->C:Ld94/w;

    :cond_0
    iget-boolean v0, v3, Ld94/w;->CF:Z

    const/4 v1, 0x0

    if-nez v0, :cond_1

    iget-object v0, v3, Ld94/w;->CG:Ljava/lang/Object;

    check-cast v0, Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    move-result v0

    const/16 v2, 0x100

    if-ge v0, v2, :cond_1

    iget-object v1, v3, Ld94/w;->CG:Ljava/lang/Object;

    check-cast v1, Ljava/util/concurrent/atomic/AtomicInteger;

    add-int/lit8 v2, v0, 0x1

    invoke-virtual {v1, v0, v2}, Ljava/util/concurrent/atomic/AtomicInteger;->compareAndSet(II)Z

    move-result v0

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    :cond_1
    xor-int/lit8 v0, v1, 0x1

    iput-boolean v0, p0, Lcom/anthropic/claude/bell/tts/b;->J:Z

    if-nez v1, :cond_2

    return-void

    :cond_2
    const/4 v2, -0x1

    :try_start_0
    iget-object v0, p0, Lcom/anthropic/claude/bell/tts/b;->B:Ld92/c5;

    invoke-virtual {v0}, Ld92/c5;->invoke()Ljava/lang/Object;

    iget-object v3, p0, Lcom/anthropic/claude/bell/tts/b;->C:Ld94/w;

    iget-object v0, p0, Lcom/anthropic/claude/bell/tts/b;->D:Lp51/p;

    invoke-virtual {v0}, Lp51/p;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lq41/bf;

    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lcom/anthropic/claude/bell/tts/c;->B(Lq41/bf;Ljava/lang/String;)Lc6/k;

    move-result-object v0

    invoke-virtual {v3, v0}, Ld94/w;->B(Lc6/k;)Ld94/cb;

    move-result-object v0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :catch_0
    move-exception v0

    :try_start_1
    iput-object v0, p0, Lcom/anthropic/claude/bell/tts/b;->H:Ljava/io/IOException;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    iget-object v0, p0, Lcom/anthropic/claude/bell/tts/b;->C:Ld94/w;

    iget-object v0, v0, Ld94/w;->CG:Ljava/lang/Object;

    check-cast v0, Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {v0, v2}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    const/4 v0, 0x0

    :goto_0
    new-instance v1, Lb08/bs;

    invoke-direct {v1, p1, v0}, Lb08/bs;-><init>(ILd94/cb;)V

    iput-object v1, p0, Lcom/anthropic/claude/bell/tts/b;->F:Lb08/bs;

    return-void

    :goto_1
    iget-object p0, p0, Lcom/anthropic/claude/bell/tts/b;->C:Ld94/w;

    iget-object v1, p0, Ld94/w;->CG:Ljava/lang/Object;

    check-cast v1, Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {v1, v2}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    throw v0
.end method

.method public final clear()V
    .locals 4

    invoke-virtual {p0}, Lcom/anthropic/claude/bell/tts/b;->C()V

    iget-object v2, p0, Lcom/anthropic/claude/bell/tts/b;->G:Ljava/util/HashMap;

    invoke-virtual {v2}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    check-cast v0, Ljava/lang/Iterable;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ld94/l;

    iget-object v0, v0, Ld94/l;->B:Ld94/cb;

    invoke-virtual {v0}, Ld94/cb;->B()V

    goto :goto_0

    :cond_0
    invoke-virtual {v2}, Ljava/util/HashMap;->clear()V

    iget-object p0, p0, Lcom/anthropic/claude/bell/tts/b;->D:Lp51/p;

    invoke-virtual {p0}, Lp51/p;->C()Z

    move-result v0

    if-eqz v0, :cond_1

    sget-object v0, Ld94/bc_;->CF:Ld94/bc_;

    invoke-virtual {p0}, Lp51/p;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lq41/bf;

    invoke-virtual {v0, v1}, Ld94/bc_;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1
    return-void
.end method

.method public final remove(I)V
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/bell/tts/b;->G:Ljava/util/HashMap;

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {p0, v0}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ld94/l;

    if-eqz v0, :cond_0

    iget-object v0, v0, Ld94/l;->B:Ld94/cb;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ld94/cb;->B()V

    :cond_0
    return-void
.end method

.method public final write([B)V
    .locals 7

    iget-object v0, p0, Lcom/anthropic/claude/bell/tts/b;->F:Lb08/bs;

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v1, v0, Lb08/bs;->G:Ljava/lang/Object;

    check-cast v1, Lq41/l;

    iget-object v2, v0, Lb08/bs;->F:Ljava/lang/Object;

    check-cast v2, Ld94/cb;

    if-nez v2, :cond_1

    goto :goto_0

    :cond_1
    :try_start_0
    array-length v3, p1

    const v4, 0xffff

    if-gt v3, v4, :cond_3

    array-length v3, p1

    invoke-virtual {v1, v3}, Lq41/l;->FV(I)V

    invoke-virtual {v1, p1}, Lq41/l;->write([B)V

    iget p1, v0, Lb08/bs;->D:I

    add-int/lit8 p1, p1, 0x1

    iput p1, v0, Lb08/bs;->D:I

    iget-wide v3, v1, Lq41/l;->CG:J

    const-wide/16 v5, 0x2000

    cmp-long p1, v3, v5

    if-ltz p1, :cond_2

    iget-object p1, v0, Lb08/bs;->G:Ljava/lang/Object;

    check-cast p1, Lq41/l;

    iget-wide v3, p1, Lq41/l;->CG:J

    invoke-virtual {p1, v3, v4}, Lq41/l;->CW(J)[B

    move-result-object p1

    iget-object v1, v2, Ld94/cb;->D:Lo88/f;

    monitor-enter v1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    :try_start_1
    iget-object v3, v2, Ld94/cb;->B:Lc6/k;

    iget-object v3, v3, Lc6/k;->CG:Ljava/lang/Object;

    check-cast v3, Ljava/io/RandomAccessFile;

    invoke-virtual {v3, p1}, Ljava/io/RandomAccessFile;->write([B)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    monitor-exit v1

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v1

    throw p1

    :cond_2
    :goto_0
    return-void

    :catch_0
    move-exception p1

    goto :goto_1

    :cond_3
    new-instance p1, Lcom/anthropic/claude/bell/tts/PacketTooLongForFile;

    invoke-direct {p1}, Ljava/io/IOException;-><init>()V

    throw p1
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0

    :goto_1
    iput-object p1, p0, Lcom/anthropic/claude/bell/tts/b;->H:Ljava/io/IOException;

    const/4 p0, 0x0

    iput-object p0, v0, Lb08/bs;->F:Ljava/lang/Object;

    invoke-virtual {v2}, Ld94/cb;->B()V

    return-void
.end method
