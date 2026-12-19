.class public final Lcom/anthropic/voice/internal/parts/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ll33/w;
.implements Ll33/v;


# static fields
.field public static final M:J

.field public static final N:J


# instance fields
.field public final B:Ll33/b1;

.field public final C:Ll24/j;

.field public D:Lp90/cx;

.field public final F:Lp92/k;

.field public final G:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public final H:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public volatile J:Z

.field public volatile K:Z

.field public final L:Ll24/l;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    sget-object v0, Lp80/j;->CG:Lp80/h;

    sget-object v0, Lp80/m;->CJ:Lp80/m;

    const/16 v1, 0xfa

    invoke-static {v1, v0}, Lp80/l;->W(ILp80/m;)J

    move-result-wide v0

    sput-wide v0, Lcom/anthropic/voice/internal/parts/d;->M:J

    sget-object v0, Lp80/m;->CK:Lp80/m;

    const/16 v1, 0x3c

    invoke-static {v1, v0}, Lp80/l;->W(ILp80/m;)J

    move-result-wide v0

    sput-wide v0, Lcom/anthropic/voice/internal/parts/d;->N:J

    return-void
.end method

.method public constructor <init>(Ll33/b1;Ll24/j;)V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/voice/internal/parts/d;->B:Ll33/b1;

    iput-object p2, p0, Lcom/anthropic/voice/internal/parts/d;->C:Ll24/j;

    const v0, 0x7fffffff

    const/4 v1, 0x0

    const/4 v2, 0x6

    invoke-static {v0, v1, v1, v2}, Lm90/jm;->B(IILp69/g;I)Lp92/k;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/voice/internal/parts/d;->F:Lp92/k;

    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object v0, p0, Lcom/anthropic/voice/internal/parts/d;->G:Ljava/util/concurrent/atomic/AtomicBoolean;

    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object v0, p0, Lcom/anthropic/voice/internal/parts/d;->H:Ljava/util/concurrent/atomic/AtomicBoolean;

    new-instance v0, Ll24/l;

    invoke-direct {v0, v1}, Ll24/l;-><init>(B)V

    iput-object v0, p0, Lcom/anthropic/voice/internal/parts/d;->L:Ll24/l;

    return-void
.end method


# virtual methods
.method public final C(Ljava/lang/String;)Z
    .locals 1

    iget-object v0, p0, Lcom/anthropic/voice/internal/parts/d;->G:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v0

    if-nez v0, :cond_0

    new-instance v0, Ll24/b2;

    invoke-direct {v0, p1}, Ll24/b2;-><init>(Ljava/lang/String;)V

    iget-object p0, p0, Lcom/anthropic/voice/internal/parts/d;->F:Lp92/k;

    invoke-interface {p0, v0}, Lp92/b2;->G(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v0, v0, Lp92/s;

    if-nez v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final D([B)Z
    .locals 1

    iget-object v0, p0, Lcom/anthropic/voice/internal/parts/d;->G:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v0

    if-nez v0, :cond_0

    new-instance v0, Ll24/b0;

    invoke-direct {v0, p1}, Ll24/b0;-><init>([B)V

    iget-object p0, p0, Lcom/anthropic/voice/internal/parts/d;->F:Lp92/k;

    invoke-interface {p0, v0}, Lp92/b2;->G(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v0, v0, Lp92/s;

    if-nez v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final F(ILjava/lang/String;)Z
    .locals 4

    iget-object v0, p0, Lcom/anthropic/voice/internal/parts/d;->G:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x1

    const/4 v2, 0x0

    invoke-virtual {v0, v2, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    move-result v0

    if-nez v0, :cond_0

    return v2

    :cond_0
    iget-boolean v3, p0, Lcom/anthropic/voice/internal/parts/d;->K:Z

    if-nez v3, :cond_2

    iget-object v0, p0, Lcom/anthropic/voice/internal/parts/d;->D:Lp90/cx;

    if-eqz v0, :cond_1

    invoke-virtual {v0, v2}, Lp90/cm;->J(Ljava/util/concurrent/CancellationException;)V

    goto :goto_0

    :cond_1
    const-string v0, "job"

    invoke-static {v0}, Lp70/q;->M(Ljava/lang/String;)V

    throw v2

    :cond_2
    :goto_0
    iget-object v0, p0, Lcom/anthropic/voice/internal/parts/d;->F:Lp92/k;

    new-instance v1, Ll24/b1;

    invoke-direct {v1, p1, p2}, Ll24/b1;-><init>(ILjava/lang/String;)V

    invoke-interface {v0, v1}, Lp92/b2;->G(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v0, v0, Lp92/s;

    xor-int/lit8 v0, v0, 0x1

    if-nez v3, :cond_3

    iget-object p0, p0, Lcom/anthropic/voice/internal/parts/d;->F:Lp92/k;

    invoke-virtual {p0, v2}, Lp92/k;->J(Ljava/util/concurrent/CancellationException;)V

    :cond_3
    return v0
.end method

.method public final H()V
    .locals 9

    iget-boolean v0, p0, Lcom/anthropic/voice/internal/parts/d;->J:Z

    if-nez v0, :cond_5

    iget-object v0, p0, Lcom/anthropic/voice/internal/parts/d;->H:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v0

    if-nez v0, :cond_5

    iget-object v4, p0, Lcom/anthropic/voice/internal/parts/d;->L:Ll24/l;

    iget-object v5, p0, Lcom/anthropic/voice/internal/parts/d;->C:Ll24/j;

    invoke-static {}, Ljava/lang/Thread;->interrupted()Z

    move-result v3

    invoke-static {}, Lp80/s;->C()J

    move-result-wide v6

    iget-object v0, v4, Ll24/l;->B:Ljava/util/concurrent/locks/ReentrantLock;

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantLock;->tryLock()Z

    move-result v0

    if-nez v0, :cond_0

    :try_start_0
    iget-object v8, v4, Ll24/l;->B:Ljava/util/concurrent/locks/ReentrantLock;

    invoke-virtual {v5}, Ll24/j;->H2()J

    move-result-wide v0

    new-instance v2, Lp80/j;

    invoke-static {v0, v1}, Lp80/j;->Q(J)J

    move-result-wide v0

    sget-object v2, Ljava/util/concurrent/TimeUnit;->NANOSECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {v8, v0, v1, v2}, Ljava/util/concurrent/locks/ReentrantLock;->tryLock(JLjava/util/concurrent/TimeUnit;)Z

    move-result v0
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    iget-object v0, v4, Ll24/l;->B:Ljava/util/concurrent/locks/ReentrantLock;

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantLock;->tryLock()Z

    move-result v0

    const/4 v3, 0x1

    :goto_0
    invoke-static {v6, v7}, Lp80/v;->K(J)J

    move-result-wide v1

    invoke-virtual {v5, v1, v2}, Ll24/j;->H3(J)V

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    :cond_0
    const/4 v1, 0x1

    :cond_1
    const/4 v0, 0x1

    :try_start_1
    iput-boolean v0, p0, Lcom/anthropic/voice/internal/parts/d;->J:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-eqz v1, :cond_2

    iget-object v0, v4, Ll24/l;->B:Ljava/util/concurrent/locks/ReentrantLock;

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    :cond_2
    if-eqz v3, :cond_5

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    goto :goto_1

    :catchall_0
    move-exception v5

    if-eqz v1, :cond_3

    iget-object v0, v4, Ll24/l;->B:Ljava/util/concurrent/locks/ReentrantLock;

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    :cond_3
    if-eqz v3, :cond_4

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    :cond_4
    throw v5

    :cond_5
    :goto_1
    return-void
.end method

.method public final J()Z
    .locals 1

    iget-object p0, p0, Lcom/anthropic/voice/internal/parts/d;->D:Lp90/cx;

    if-eqz p0, :cond_0

    invoke-virtual {p0}, Lp90/cm;->S()Z

    move-result v0

    return v0

    :cond_0
    const-string v0, "job"

    invoke-static {v0}, Lp70/q;->M(Ljava/lang/String;)V

    const/4 v0, 0x0

    throw v0
.end method

.method public final K(Ll09/ln;Ll09/ct;Lj08/r;)Ljava/lang/Object;
    .locals 11

    sget-object v8, Lp51/b2;->B:Lp51/b2;

    iget-object v5, p3, Lj08/r;->CH:Ljava/lang/Object;

    sget-object v7, Lp59/b;->CF:Lp59/b;

    iget-byte v0, p3, Lj08/r;->CJ:B

    const/4 v1, 0x2

    const/4 v9, 0x0

    const/4 v10, 0x1

    if-eqz v0, :cond_2

    if-eq v0, v10, :cond_1

    iget-object v6, p3, Lj08/r;->CL:Ljava/lang/Object;

    check-cast v6, Ljava/lang/Throwable;

    if-eq v0, v1, :cond_0

    invoke-static {v5}, Lp51/j;->F(Ljava/lang/Object;)V

    goto/16 :goto_3

    :cond_0
    check-cast v6, Ll09/km;

    iget-object v3, p3, Lj08/r;->CK:Ljava/lang/Object;

    check-cast v3, Lp70/b2;

    iget-object v4, p3, Lj08/r;->CG:Ljava/lang/Object;

    check-cast v4, Lp70/b7;

    :try_start_0
    invoke-static {v5}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception v6

    goto :goto_2

    :cond_1
    iget-object v3, p3, Lj08/r;->CK:Ljava/lang/Object;

    check-cast v3, Lp70/b2;

    iget-object v4, p3, Lj08/r;->CG:Ljava/lang/Object;

    check-cast v4, Lp70/b7;

    :try_start_1
    invoke-static {v5}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    :cond_2
    invoke-static {v5}, Ld98/fq;->T(Ljava/lang/Object;)Lp70/b7;

    move-result-object v4

    new-instance v3, Lp70/b2;

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    :try_start_2
    iput-object v4, p3, Lj08/r;->CG:Ljava/lang/Object;

    iput-object v3, p3, Lj08/r;->CK:Ljava/lang/Object;

    iput-byte v10, p3, Lj08/r;->CJ:B

    invoke-interface {p1, p2, p3}, Ll09/ln;->C(Ll09/ct;Lp58/f;)Ljava/lang/Object;

    move-result-object v5
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    if-eq v5, v7, :cond_5

    :goto_0
    move-object v0, v5

    :try_start_3
    check-cast v0, Ll09/km;

    iput-object v0, v4, Lp70/b7;->CF:Ljava/lang/Object;

    check-cast v5, Ll09/km;

    iput-boolean v10, p0, Lcom/anthropic/voice/internal/parts/d;->K:Z

    iget-object v0, p0, Lcom/anthropic/voice/internal/parts/d;->B:Ll33/b1;

    invoke-interface {v0, p0}, Ll33/b1;->B4(Ll33/w;)V

    new-instance v6, Ld37/bd;

    const/16 v0, 0x12

    invoke-direct {v6, v3, v0}, Ld37/bd;-><init>(Lp70/b2;B)V

    iput-object v4, p3, Lj08/r;->CG:Ljava/lang/Object;

    iput-object v3, p3, Lj08/r;->CK:Ljava/lang/Object;

    iput-object v9, p3, Lj08/r;->CL:Ljava/lang/Object;

    iput-byte v1, p3, Lj08/r;->CJ:B

    new-instance v0, Ld54/j5;

    const/16 v1, 0x9

    invoke-direct {v0, v5, p0, v6, v1}, Ld54/j5;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v0, p3}, Lp90/b9;->T(Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v5

    if-eq v5, v7, :cond_5

    :goto_1
    check-cast v5, Ll09/cr;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    iget-object v0, p0, Lcom/anthropic/voice/internal/parts/d;->F:Lp92/k;

    invoke-virtual {v0, v9}, Lp92/k;->J(Ljava/util/concurrent/CancellationException;)V

    const/4 v0, 0x0

    if-eqz v5, :cond_3

    iget-object v0, v5, Ll09/cr;->B:Ljava/lang/Integer;

    :cond_3
    iget-object v3, p0, Lcom/anthropic/voice/internal/parts/d;->B:Ll33/b1;

    if-nez v0, :cond_4

    new-instance v0, Lcom/anthropic/voice/internal/parts/TheLineWasLost;

    const-string v1, "The transport lost its connection."

    invoke-direct {v0, v1}, Ljava/io/EOFException;-><init>(Ljava/lang/String;)V

    invoke-interface {v3, p0, v0, v9}, Ll33/b1;->B2(Ll33/w;Ljava/lang/Throwable;Ll33/b3;)V

    return-object v8

    :cond_4
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    iget-object v1, v5, Ll09/cr;->C:Ljava/lang/String;

    invoke-interface {v3, p0, v0, v1}, Ll33/b1;->P(Ll33/w;ILjava/lang/String;)V

    return-object v8

    :catchall_1
    move-exception v6

    :goto_2
    iget-object v0, p0, Lcom/anthropic/voice/internal/parts/d;->F:Lp92/k;

    invoke-virtual {v0, v9}, Lp92/k;->J(Ljava/util/concurrent/CancellationException;)V

    iget-boolean v0, v3, Lp70/b2;->CF:Z

    if-nez v0, :cond_7

    iget-object v3, v4, Lp70/b7;->CF:Ljava/lang/Object;

    check-cast v3, Ll09/km;

    if-eqz v3, :cond_7

    iput-object v9, p3, Lj08/r;->CG:Ljava/lang/Object;

    iput-object v9, p3, Lj08/r;->CK:Ljava/lang/Object;

    iput-object v6, p3, Lj08/r;->CL:Ljava/lang/Object;

    const/4 v0, 0x3

    iput-byte v0, p3, Lj08/r;->CJ:B

    sget-object v0, Lp90/cr;->CG:Lp90/cr;

    new-instance v1, Ll24/b4;

    invoke-direct {v1, v3, v10}, Ll24/b4;-><init>(Ll09/km;B)V

    invoke-static {v0, v1, p3}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v5

    if-ne v5, v7, :cond_6

    :cond_5
    return-object v7

    :cond_6
    :goto_3
    check-cast v5, Lp51/b2;

    :cond_7
    instance-of v5, v6, Ljava/util/concurrent/CancellationException;

    const/4 v4, 0x0

    if-eqz v5, :cond_8

    invoke-interface {p3}, Lp58/f;->getContext()Lp58/k;

    move-result-object p3

    invoke-static {p3}, Lp90/b9;->BB(Lp58/k;)Z

    move-result v0

    if-nez v0, :cond_8

    const/4 v4, 0x1

    :cond_8
    if-eqz v4, :cond_a

    iget-object v0, p0, Lcom/anthropic/voice/internal/parts/d;->H:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v0

    if-eqz v0, :cond_9

    iget-boolean v0, p0, Lcom/anthropic/voice/internal/parts/d;->K:Z

    if-nez v0, :cond_a

    :cond_9
    throw v6

    :cond_a
    if-eqz v4, :cond_b

    new-instance v3, Ljava/io/IOException;

    const-string v0, "Canceled"

    invoke-direct {v3, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    goto :goto_4

    :cond_b
    move-object v3, v6

    if-eqz v5, :cond_c

    new-instance v3, Ljava/io/IOException;

    const-string v0, "The transport cancelled its own call."

    invoke-direct {v3, v0, v6}, Ljava/io/IOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_c
    :goto_4
    iget-object v7, p0, Lcom/anthropic/voice/internal/parts/d;->B:Ll33/b1;

    iget-boolean v0, p0, Lcom/anthropic/voice/internal/parts/d;->K:Z

    const/4 v1, 0x0

    if-nez v0, :cond_f

    instance-of v0, v6, Lcom/anthropic/voice/VoiceError;

    if-eqz v0, :cond_f

    move-object v5, v6

    check-cast v5, Lcom/anthropic/voice/VoiceError;

    invoke-virtual {v5}, Lcom/anthropic/voice/VoiceError;->getCause()Ljava/lang/Throwable;

    move-result-object v0

    instance-of v1, v0, Lcom/anthropic/voice/internal/wire/RefusedUpgrade;

    if-nez v1, :cond_d

    const/4 v0, 0x0

    goto :goto_5

    :cond_d
    check-cast v0, Lcom/anthropic/voice/internal/wire/RefusedUpgrade;

    :goto_5
    if-eqz v0, :cond_e

    iget-object v0, v0, Lcom/anthropic/voice/internal/wire/RefusedUpgrade;->CF:Ll33/b3;

    if-eqz v0, :cond_e

    new-instance v1, Ll33/b3;

    iget v2, v0, Ll33/b3;->B:I

    iget-object v9, v0, Ll33/b3;->F:Ljava/util/LinkedHashMap;

    iget-boolean v0, v0, Ll33/b3;->D:Z

    invoke-direct {v1, v2, v9, v5, v0}, Ll33/b3;-><init>(ILjava/util/Map;Lcom/anthropic/voice/VoiceError;Z)V

    goto :goto_6

    :cond_e
    sget-object v0, Ll33/b3;->G:Ljava/util/Set;

    invoke-static {v5}, Ll33/b2;->B(Lcom/anthropic/voice/VoiceError;)Ll33/b3;

    move-result-object v1

    :cond_f
    :goto_6
    invoke-interface {v7, p0, v3, v1}, Ll33/b1;->B2(Ll33/w;Ljava/lang/Throwable;Ll33/b3;)V

    if-nez v4, :cond_10

    return-object v8

    :cond_10
    throw v6
.end method

.method public final cancel()V
    .locals 9

    iget-object v5, p0, Lcom/anthropic/voice/internal/parts/d;->H:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v5}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v0

    if-nez v0, :cond_5

    iget-object v6, p0, Lcom/anthropic/voice/internal/parts/d;->C:Ll24/j;

    invoke-static {}, Ljava/lang/Thread;->interrupted()Z

    move-result v3

    invoke-static {}, Lp80/s;->C()J

    move-result-wide v7

    iget-object v0, p0, Lcom/anthropic/voice/internal/parts/d;->L:Ll24/l;

    iget-object v4, v0, Ll24/l;->B:Ljava/util/concurrent/locks/ReentrantLock;

    invoke-virtual {v4}, Ljava/util/concurrent/locks/ReentrantLock;->tryLock()Z

    move-result v0

    if-nez v0, :cond_0

    :try_start_0
    invoke-virtual {v6}, Ll24/j;->H2()J

    move-result-wide v0

    new-instance v2, Lp80/j;

    invoke-static {v0, v1}, Lp80/j;->Q(J)J

    move-result-wide v0

    sget-object v2, Ljava/util/concurrent/TimeUnit;->NANOSECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {v4, v0, v1, v2}, Ljava/util/concurrent/locks/ReentrantLock;->tryLock(JLjava/util/concurrent/TimeUnit;)Z

    move-result v0
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    invoke-virtual {v4}, Ljava/util/concurrent/locks/ReentrantLock;->tryLock()Z

    move-result v0

    const/4 v3, 0x1

    :goto_0
    invoke-static {v7, v8}, Lp80/v;->K(J)J

    move-result-wide v1

    invoke-virtual {v6, v1, v2}, Ll24/j;->H3(J)V

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    :cond_0
    const/4 v1, 0x1

    :cond_1
    const/4 v0, 0x1

    :try_start_1
    invoke-virtual {v5, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-eqz v1, :cond_2

    invoke-virtual {v4}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    :cond_2
    if-eqz v3, :cond_5

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    goto :goto_1

    :catchall_0
    move-exception v5

    if-eqz v1, :cond_3

    invoke-virtual {v4}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    :cond_3
    if-eqz v3, :cond_4

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    :cond_4
    throw v5

    :cond_5
    :goto_1
    iget-object v0, p0, Lcom/anthropic/voice/internal/parts/d;->F:Lp92/k;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lp92/k;->J(Ljava/util/concurrent/CancellationException;)V

    iget-object p0, p0, Lcom/anthropic/voice/internal/parts/d;->D:Lp90/cx;

    if-eqz p0, :cond_6

    invoke-virtual {p0, v1}, Lp90/cm;->J(Ljava/util/concurrent/CancellationException;)V

    return-void

    :cond_6
    const-string v0, "job"

    invoke-static {v0}, Lp70/q;->M(Ljava/lang/String;)V

    throw v1
.end method
