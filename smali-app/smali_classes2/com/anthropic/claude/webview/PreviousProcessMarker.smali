.class public final Lcom/anthropic/claude/webview/PreviousProcessMarker;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final N:Ljava/util/concurrent/ConcurrentHashMap$KeySetView;


# instance fields
.field public final B:Lk61/b;

.field public final C:Lg12/j;

.field public final D:Li36/df;

.field public final F:I

.field public final G:Lk61/b;

.field public final H:Lp93/d1;

.field public final J:Lp93/cf;

.field public final K:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public volatile L:Z

.field public volatile M:Z

.field private heldChannel:Ljava/nio/channels/FileChannel;

.field private heldLock:Ljava/nio/channels/FileLock;

.field private heldOwners:Ljava/util/List;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    invoke-static {}, Ljava/util/concurrent/ConcurrentHashMap;->newKeySet()Ljava/util/concurrent/ConcurrentHashMap$KeySetView;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sput-object v0, Lcom/anthropic/claude/webview/PreviousProcessMarker;->N:Ljava/util/concurrent/ConcurrentHashMap$KeySetView;

    return-void
.end method

.method public constructor <init>(Lk61/b;Lg12/j;Li36/df;ILk61/b;)V
    .locals 2

    sget-object v0, Lk84/gj;->CF:Lk84/gj;

    sget-object v0, Lk84/gk;->CF:Lk84/gk;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/webview/PreviousProcessMarker;->B:Lk61/b;

    iput-object p2, p0, Lcom/anthropic/claude/webview/PreviousProcessMarker;->C:Lg12/j;

    iput-object p3, p0, Lcom/anthropic/claude/webview/PreviousProcessMarker;->D:Li36/df;

    iput p4, p0, Lcom/anthropic/claude/webview/PreviousProcessMarker;->F:I

    iput-object p5, p0, Lcom/anthropic/claude/webview/PreviousProcessMarker;->G:Lk61/b;

    sget-object v0, Lk84/cw;->CF:Lk84/cw;

    invoke-static {v0}, Lp93/v;->D(Ljava/lang/Object;)Lp93/d1;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/webview/PreviousProcessMarker;->H:Lp93/d1;

    invoke-static {v0}, Lp93/v;->G(Lp93/cc;)Lp93/cf;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/webview/PreviousProcessMarker;->J:Lp93/cf;

    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object v0, p0, Lcom/anthropic/claude/webview/PreviousProcessMarker;->K:Ljava/util/concurrent/atomic/AtomicBoolean;

    sget-object v0, Lp52/b9;->CF:Lp52/b9;

    iput-object v0, p0, Lcom/anthropic/claude/webview/PreviousProcessMarker;->heldOwners:Ljava/util/List;

    return-void
.end method

.method public static F(Ljava/lang/Integer;Ljava/lang/Exception;)[Lg59/b2;
    .locals 10

    const-string v6, ""

    const-string v7, "/proc/"

    const/4 v3, 0x0

    const/16 v9, 0x29

    if-eqz p0, :cond_1

    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    move-result v0

    new-instance v1, Ljava/io/File;

    const-string v2, "/task"

    invoke-static {v0, v7, v2}, Le8/l;->P(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1}, Ljava/io/File;->listFiles()[Ljava/io/File;

    move-result-object v5

    if-eqz v5, :cond_1

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    array-length v8, v5

    const/4 v4, 0x0

    :goto_0
    if-ge v4, v8, :cond_1

    aget-object v0, v5, v4

    new-instance v1, Ljava/io/File;

    const-string v2, "stat"

    invoke-direct {v1, v0, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    :try_start_0
    invoke-static {v1}, Lp65/n;->N(Ljava/io/File;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v9, v6}, Lp79/x;->F0(Ljava/lang/String;CLjava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lp79/x;->FM(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lp79/x;->CN(Ljava/lang/CharSequence;)Ljava/lang/Character;

    move-result-object v0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    const/4 v0, 0x0

    :goto_1
    if-eqz v0, :cond_0

    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_0
    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_1
    new-instance v8, Lg59/b2;

    const-string v0, "holder_pid"

    invoke-direct {v8, v0, p0}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    const/4 v2, 0x0

    if-eqz p0, :cond_2

    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    move-result p0

    new-instance v0, Ljava/io/File;

    const-string v1, "/stat"

    invoke-static {p0, v7, v1}, Le8/l;->P(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    :try_start_1
    invoke-static {v0}, Lp65/n;->N(Ljava/io/File;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v9, v6}, Lp79/x;->F0(Ljava/lang/String;CLjava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lp79/x;->FM(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lp79/x;->CN(Ljava/lang/CharSequence;)Ljava/lang/Character;

    move-result-object v0
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_2

    :catch_1
    const/4 v0, 0x0

    :goto_2
    if-eqz v0, :cond_2

    invoke-virtual {v0}, Ljava/lang/Character;->charValue()C

    move-result v0

    invoke-static {v0}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    move-result-object v2

    :cond_2
    const/4 v4, 0x0

    if-eqz v2, :cond_3

    new-instance v4, Lg59/m;

    invoke-direct {v4, v2}, Lg59/m;-><init>(Ljava/lang/String;)V

    :cond_3
    if-nez v4, :cond_4

    new-instance v4, Lg59/m;

    const-string v0, "unreadable"

    invoke-direct {v4, v0}, Lg59/m;-><init>(Ljava/lang/String;)V

    :cond_4
    const-string v0, "holder_proc_state"

    invoke-static {v0, v4}, Lg04/b;->BC(Ljava/lang/String;Lg59/m;)Lg59/b2;

    move-result-object v6

    const/4 v0, 0x0

    if-eqz v3, :cond_5

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    :cond_5
    new-instance p0, Lg59/b2;

    const-string v1, "holder_tasks"

    invoke-direct {p0, v1, v0}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    const/4 v0, 0x0

    if-eqz v3, :cond_8

    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    const/4 v4, 0x0

    if-nez v0, :cond_7

    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v7

    const/4 v5, 0x0

    :cond_6
    if-ge v5, v7, :cond_7

    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    add-int/lit8 v5, v5, 0x1

    check-cast v0, Ljava/lang/Character;

    invoke-virtual {v0}, Ljava/lang/Character;->charValue()C

    move-result v0

    const/16 v1, 0x44

    if-ne v0, v1, :cond_6

    add-int/lit8 v4, v4, 0x1

    if-gez v4, :cond_6

    invoke-static {}, Lp52/v;->B2()V

    const/4 v0, 0x0

    throw v0

    :cond_7
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    :cond_8
    new-instance v3, Lg59/b2;

    const-string v1, "holder_tasks_d"

    invoke-direct {v3, v1, v0}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    const/4 v0, 0x0

    if-eqz p1, :cond_9

    const-string v0, "lock_error"

    invoke-static {v0, p1}, Lg04/b;->BH(Ljava/lang/String;Ljava/lang/Throwable;)Lg59/b2;

    move-result-object v0

    :cond_9
    filled-new-array {v8, v6, p0, v3, v0}, [Lg59/b2;

    move-result-object v0

    return-object v0
.end method

.method public static H(Ljava/lang/String;Ljava/lang/Exception;Lg59/z;Ljava/util/List;)V
    .locals 3

    const/4 v0, 0x0

    if-eqz p1, :cond_0

    invoke-static {p1}, Li3/b;->B4(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p1

    const-string v0, ": "

    invoke-virtual {v0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    :cond_0
    if-nez v0, :cond_1

    const-string v0, ""

    :cond_1
    new-instance v1, Lcom/anthropic/claude/core/telemetry/SilentException;

    const-string v2, "PreviousProcessMarker: "

    invoke-static {v2, p0, v0}, Ld54/ss;->N(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-direct {v1, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    const/4 v0, 0x2

    invoke-static {v1, p2, p3, v0}, Lcom/anthropic/claude/core/telemetry/SilentException;->B(Lcom/anthropic/claude/core/telemetry/SilentException;Lg59/z;Ljava/util/List;I)V

    return-void
.end method

.method public static J(Lcom/anthropic/claude/webview/PreviousProcessMarker;Ljava/lang/String;Ljava/lang/RuntimeException;I)V
    .locals 2

    and-int/lit8 v0, p3, 0x2

    if-eqz v0, :cond_0

    const/4 p2, 0x0

    :cond_0
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v0, Lg59/z;->CH:Lg59/z;

    const/4 v1, 0x0

    invoke-static {p1, p2, v0, v1}, Lcom/anthropic/claude/webview/PreviousProcessMarker;->H(Ljava/lang/String;Ljava/lang/Exception;Lg59/z;Ljava/util/List;)V

    return-void
.end method


# virtual methods
.method public final B(Lj84/bs2;)Ljava/lang/Object;
    .locals 3

    iget-object v0, p1, Lj84/bs2;->CG:Ljava/lang/Object;

    invoke-static {v0}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-byte v0, p1, Lj84/bs2;->CH:B

    sget-object v2, Lp59/b;->CF:Lp59/b;

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    if-eq v0, v1, :cond_1

    goto :goto_0

    :cond_0
    iput-byte v1, p1, Lj84/bs2;->CH:B

    new-instance v0, Lk47/dj;

    const/16 v1, 0x19

    invoke-direct {v0, p0, p1, v1}, Lk47/dj;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {p0, v0}, Lcom/anthropic/claude/webview/PreviousProcessMarker;->C(Lk47/dj;)Ljava/lang/Object;

    move-result-object v0

    if-eq v0, v2, :cond_2

    :cond_1
    new-instance v0, Lj88/r;

    const/16 v1, 0x10

    invoke-direct {v0, v1}, Lj88/r;-><init>(B)V

    const/4 v1, 0x2

    iput-byte v1, p1, Lj84/bs2;->CH:B

    iget-object p0, p0, Lcom/anthropic/claude/webview/PreviousProcessMarker;->J:Lp93/cf;

    invoke-static {p0, v0, p1}, Lp93/v;->B7(Lp93/p;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v2, :cond_3

    :cond_2
    return-object v2

    :cond_3
    :goto_0
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method

.method public final C(Lk47/dj;)Ljava/lang/Object;
    .locals 5

    iget-object v0, p1, Lk47/dj;->CG:Ljava/lang/Object;

    invoke-static {v0}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p1, Lk47/dj;->CH:Z

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/anthropic/claude/webview/PreviousProcessMarker;->K:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v2, 0x1

    const/4 v3, 0x0

    invoke-virtual {v0, v3, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    move-result v0

    if-eqz v0, :cond_0

    sget-object v0, Lp90/cr;->CG:Lp90/cr;

    iget-object v1, p0, Lcom/anthropic/claude/webview/PreviousProcessMarker;->C:Lg12/j;

    invoke-interface {v1}, Lg12/j;->C()Lp90/b4;

    move-result-object v1

    invoke-static {v0, v1}, Lm90/jk;->C9(Lp58/k;Lp58/k;)Lp58/k;

    move-result-object v0

    new-instance v1, Le38/f1;

    const/16 v4, 0x18

    invoke-direct {v1, p0, v3, v4}, Le38/f1;-><init>(Ljava/lang/Object;Lp58/f;B)V

    iput-boolean v2, p1, Lk47/dj;->CH:Z

    invoke-static {v0, v1, p1}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    sget-object v1, Lp59/b;->CF:Lp59/b;

    if-ne v0, v1, :cond_0

    return-object v1

    :cond_0
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method

.method public final D()Ljava/nio/channels/FileChannel;
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/webview/PreviousProcessMarker;->heldChannel:Ljava/nio/channels/FileChannel;

    if-eqz p0, :cond_0

    return-object p0

    :cond_0
    const-string v0, "marker used before it was opened"

    invoke-static {v0}, Lp99/d;->Q(Ljava/lang/String;)V

    const/4 v0, 0x0

    return-object v0
.end method

.method public final G(Ljava/nio/channels/FileLock;)V
    .locals 5

    iput-object p1, p0, Lcom/anthropic/claude/webview/PreviousProcessMarker;->heldLock:Ljava/nio/channels/FileLock;

    const/4 v1, 0x0

    :try_start_0
    invoke-virtual {p0}, Lcom/anthropic/claude/webview/PreviousProcessMarker;->D()Ljava/nio/channels/FileChannel;

    move-result-object v2

    const/4 v0, 0x4

    invoke-static {v0}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    move-result-object v3

    sget-object v0, Lk84/gj;->CF:Lk84/gj;

    invoke-virtual {v0}, Lk84/gj;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    move-result v0

    invoke-virtual {v3, v1, v0}, Ljava/nio/ByteBuffer;->putInt(II)Ljava/nio/ByteBuffer;

    move-result-object v0

    const-wide/16 v3, 0x0

    invoke-virtual {v2, v0, v3, v4}, Ljava/nio/channels/FileChannel;->write(Ljava/nio/ByteBuffer;J)I
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    sget-object v0, Lk84/cw;->CJ:Lk84/cw;

    iget-object p0, p0, Lcom/anthropic/claude/webview/PreviousProcessMarker;->H:Lp93/d1;

    invoke-virtual {p0, v1, v0}, Lp93/d1;->R(Ljava/lang/Object;Ljava/lang/Object;)Z

    return-void
.end method

.method public final K()V
    .locals 19

    .line 1
    const-string v8, "previous-process-wait"

    .line 2
    .line 3
    sget-object v17, Lg59/z;->CH:Lg59/z;

    .line 4
    .line 5
    const-string v18, "Log"

    .line 6
    .line 7
    const-string v11, "own_marker_fd_high"

    .line 8
    .line 9
    sget-object v7, Lk84/cw;->CF:Lk84/cw;

    .line 10
    .line 11
    move-object/from16 v10, p0

    .line 12
    .line 13
    iget-object v0, v10, Lcom/anthropic/claude/webview/PreviousProcessMarker;->B:Lk61/b;

    .line 14
    .line 15
    invoke-virtual {v0}, Lk61/b;->invoke()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v6

    .line 19
    check-cast v6, Ljava/io/File;

    .line 20
    .line 21
    sget-object v0, Lcom/anthropic/claude/webview/PreviousProcessMarker;->N:Ljava/util/concurrent/ConcurrentHashMap$KeySetView;

    .line 22
    .line 23
    invoke-virtual {v6}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/util/concurrent/ConcurrentHashMap$KeySetView;->add(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    const/4 v9, 0x0

    .line 35
    if-nez v0, :cond_0

    .line 36
    .line 37
    iget-object v0, v10, Lcom/anthropic/claude/webview/PreviousProcessMarker;->H:Lp93/d1;

    .line 38
    .line 39
    sget-object v1, Lk84/cw;->CH:Lk84/cw;

    .line 40
    .line 41
    invoke-virtual {v0, v7, v1}, Lp93/d1;->P(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    const-string v0, "a second PreviousProcessMarker was created in this process; anything waiting on this second one will never start WebView in the background"

    .line 45
    .line 46
    const/4 v1, 0x6

    .line 47
    invoke-static {v10, v0, v9, v1}, Lcom/anthropic/claude/webview/PreviousProcessMarker;->J(Lcom/anthropic/claude/webview/PreviousProcessMarker;Ljava/lang/String;Ljava/lang/RuntimeException;I)V

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :cond_0
    :try_start_0
    new-instance v3, Ljava/io/RandomAccessFile;

    .line 52
    .line 53
    const-string v0, "rw"

    .line 54
    .line 55
    invoke-direct {v3, v6, v0}, Ljava/io/RandomAccessFile;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    invoke-static {v3}, Lp52/v;->S(Ljava/lang/Object;)Ljava/util/List;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    iput-object v0, v10, Lcom/anthropic/claude/webview/PreviousProcessMarker;->heldOwners:Ljava/util/List;

    .line 63
    .line 64
    invoke-virtual {v3}, Ljava/io/RandomAccessFile;->getChannel()Ljava/nio/channels/FileChannel;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    iput-object v0, v10, Lcom/anthropic/claude/webview/PreviousProcessMarker;->heldChannel:Ljava/nio/channels/FileChannel;
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_4

    .line 69
    .line 70
    const/4 v2, 0x4

    .line 71
    :try_start_1
    invoke-static {v2}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    .line 72
    .line 73
    .line 74
    move-result-object v4

    .line 75
    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/webview/PreviousProcessMarker;->D()Ljava/nio/channels/FileChannel;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    const-wide/16 v12, 0x0

    .line 80
    .line 81
    invoke-virtual {v0, v4, v12, v13}, Ljava/nio/channels/FileChannel;->read(Ljava/nio/ByteBuffer;J)I

    .line 82
    .line 83
    .line 84
    move-result v0

    .line 85
    if-eq v0, v2, :cond_1

    .line 86
    .line 87
    const/4 v4, 0x0

    .line 88
    :cond_1
    if-eqz v4, :cond_2

    .line 89
    .line 90
    invoke-virtual {v4, v9}, Ljava/nio/ByteBuffer;->getInt(I)I

    .line 91
    .line 92
    .line 93
    move-result v0

    .line 94
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 95
    .line 96
    .line 97
    move-result-object v4
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    .line 98
    goto :goto_0

    .line 99
    :catch_0
    :cond_2
    const/4 v4, 0x0

    .line 100
    :goto_0
    :try_start_2
    sget-object v0, Lk84/gk;->CF:Lk84/gk;

    .line 101
    .line 102
    invoke-virtual {v3}, Ljava/io/RandomAccessFile;->getFD()Ljava/io/FileDescriptor;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 107
    .line 108
    .line 109
    invoke-virtual {v0, v1}, Lk84/gk;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object v5

    .line 113
    check-cast v5, Lk12/f;

    .line 114
    .line 115
    const/4 v12, 0x0

    .line 116
    if-eqz v5, :cond_3

    .line 117
    .line 118
    iget-object v0, v5, Lk12/f;->CH:Ljava/lang/Object;

    .line 119
    .line 120
    check-cast v0, Ljava/util/List;

    .line 121
    .line 122
    invoke-static {v0}, Lp52/v;->S(Ljava/lang/Object;)Ljava/util/List;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    iput-object v0, v10, Lcom/anthropic/claude/webview/PreviousProcessMarker;->heldOwners:Ljava/util/List;

    .line 127
    .line 128
    iget-object v0, v5, Lk12/f;->CG:Ljava/lang/Object;

    .line 129
    .line 130
    check-cast v0, Ljava/nio/channels/FileChannel;

    .line 131
    .line 132
    iput-object v0, v10, Lcom/anthropic/claude/webview/PreviousProcessMarker;->heldChannel:Ljava/nio/channels/FileChannel;

    .line 133
    .line 134
    invoke-virtual {v3}, Ljava/io/RandomAccessFile;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_4

    .line 135
    .line 136
    .line 137
    const/4 v12, 0x1

    .line 138
    :cond_3
    :try_start_3
    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/webview/PreviousProcessMarker;->D()Ljava/nio/channels/FileChannel;

    .line 139
    .line 140
    .line 141
    move-result-object v0

    .line 142
    invoke-virtual {v0}, Ljava/nio/channels/FileChannel;->tryLock()Ljava/nio/channels/FileLock;

    .line 143
    .line 144
    .line 145
    move-result-object v0
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_2
    .catch Ljava/nio/channels/OverlappingFileLockException; {:try_start_3 .. :try_end_3} :catch_1

    .line 146
    const/4 v3, 0x0

    .line 147
    goto/16 :goto_5

    .line 148
    .line 149
    :catch_1
    move-exception v8

    .line 150
    goto :goto_1

    .line 151
    :catch_2
    move-exception v3

    .line 152
    goto/16 :goto_4

    .line 153
    .line 154
    :goto_1
    const-string v13, "lock-refused-in-process"

    .line 155
    .line 156
    const-string v14, "previous-process-marker"

    .line 157
    .line 158
    const-string v15, "something else in this process already holds or awaits a lock on the marker file; that says nothing about the previous process, which reads as gone for this run"

    .line 159
    .line 160
    iget-object v0, v10, Lcom/anthropic/claude/webview/PreviousProcessMarker;->H:Lp93/d1;

    .line 161
    .line 162
    sget-object v1, Lk84/cw;->CJ:Lk84/cw;

    .line 163
    .line 164
    invoke-virtual {v0, v7, v1}, Lp93/d1;->P(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 165
    .line 166
    .line 167
    if-nez v4, :cond_4

    .line 168
    .line 169
    new-instance v3, Lg59/m;

    .line 170
    .line 171
    const-string v0, "none"

    .line 172
    .line 173
    invoke-direct {v3, v0}, Lg59/m;-><init>(Ljava/lang/String;)V

    .line 174
    .line 175
    .line 176
    goto :goto_2

    .line 177
    :cond_4
    sget-object v0, Lk84/gj;->CF:Lk84/gj;

    .line 178
    .line 179
    invoke-virtual {v0}, Lk84/gj;->invoke()Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    move-result-object v0

    .line 183
    check-cast v0, Ljava/lang/Number;

    .line 184
    .line 185
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 186
    .line 187
    .line 188
    move-result v0

    .line 189
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 190
    .line 191
    .line 192
    move-result v1

    .line 193
    if-ne v1, v0, :cond_5

    .line 194
    .line 195
    new-instance v3, Lg59/m;

    .line 196
    .line 197
    const-string v0, "this process"

    .line 198
    .line 199
    invoke-direct {v3, v0}, Lg59/m;-><init>(Ljava/lang/String;)V

    .line 200
    .line 201
    .line 202
    goto :goto_2

    .line 203
    :cond_5
    new-instance v3, Lg59/m;

    .line 204
    .line 205
    const-string v0, "another process"

    .line 206
    .line 207
    invoke-direct {v3, v0}, Lg59/m;-><init>(Ljava/lang/String;)V

    .line 208
    .line 209
    .line 210
    :goto_2
    move-object/from16 v10, v17

    .line 211
    .line 212
    :try_start_4
    sget-object v0, Lg59/b1;->B:Lg59/b1;

    .line 213
    .line 214
    const-string v1, "marker lock refused inside this process"

    .line 215
    .line 216
    new-instance v5, Lc13/q;

    .line 217
    .line 218
    invoke-direct {v5, v2}, Lc13/q;-><init>(I)V

    .line 219
    .line 220
    .line 221
    iget-object v2, v5, Lc13/q;->B:Ljava/util/ArrayList;

    .line 222
    .line 223
    invoke-static {v4, v8}, Lcom/anthropic/claude/webview/PreviousProcessMarker;->F(Ljava/lang/Integer;Ljava/lang/Exception;)[Lg59/b2;

    .line 224
    .line 225
    .line 226
    move-result-object v0

    .line 227
    invoke-virtual {v5, v0}, Lc13/q;->C(Ljava/lang/Object;)V

    .line 228
    .line 229
    .line 230
    invoke-static {v12}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 231
    .line 232
    .line 233
    move-result-object v0

    .line 234
    new-instance v4, Lg59/b2;

    .line 235
    .line 236
    invoke-direct {v4, v11, v0}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    .line 237
    .line 238
    .line 239
    invoke-virtual {v5, v4}, Lc13/q;->B(Ljava/lang/Object;)V

    .line 240
    .line 241
    .line 242
    const-string v11, "own_marker_fd_count"
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 243
    .line 244
    :try_start_5
    invoke-virtual {v6}, Ljava/io/File;->getCanonicalPath()Ljava/lang/String;

    .line 245
    .line 246
    .line 247
    move-result-object v12

    .line 248
    invoke-static {}, Lk84/gn;->J()Ljava/util/ArrayList;

    .line 249
    .line 250
    .line 251
    move-result-object v6

    .line 252
    const/4 v0, 0x0

    .line 253
    if-eqz v6, :cond_8

    .line 254
    .line 255
    invoke-virtual {v6}, Ljava/util/ArrayList;->isEmpty()Z

    .line 256
    .line 257
    .line 258
    move-result v0

    .line 259
    const/4 v4, 0x0

    .line 260
    if-nez v0, :cond_7

    .line 261
    .line 262
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 263
    .line 264
    .line 265
    move-result v16

    .line 266
    const/4 v7, 0x0

    .line 267
    :cond_6
    move/from16 v0, v16

    .line 268
    .line 269
    if-ge v7, v0, :cond_7

    .line 270
    .line 271
    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 272
    .line 273
    .line 274
    move-result-object v0

    .line 275
    add-int/lit8 v7, v7, 0x1

    .line 276
    .line 277
    check-cast v0, Ljava/lang/String;

    .line 278
    .line 279
    invoke-static {v0, v12}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 280
    .line 281
    .line 282
    move-result v0

    .line 283
    if-eqz v0, :cond_6

    .line 284
    .line 285
    add-int/lit8 v4, v4, 0x1

    .line 286
    .line 287
    if-gez v4, :cond_6

    .line 288
    .line 289
    invoke-static {}, Lp52/v;->B2()V

    .line 290
    .line 291
    .line 292
    throw v9

    .line 293
    :cond_7
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 294
    .line 295
    .line 296
    move-result-object v0
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_3
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 297
    goto :goto_3

    .line 298
    :catch_3
    const/4 v0, 0x0

    .line 299
    :cond_8
    :goto_3
    :try_start_6
    new-instance v4, Lg59/b2;

    .line 300
    .line 301
    invoke-direct {v4, v11, v0}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    .line 302
    .line 303
    .line 304
    invoke-virtual {v5, v4}, Lc13/q;->B(Ljava/lang/Object;)V

    .line 305
    .line 306
    .line 307
    const-string v0, "marker_pid_is"

    .line 308
    .line 309
    invoke-static {v0, v3}, Lg04/b;->BC(Ljava/lang/String;Lg59/m;)Lg59/b2;

    .line 310
    .line 311
    .line 312
    move-result-object v0

    .line 313
    invoke-virtual {v5, v0}, Lc13/q;->B(Ljava/lang/Object;)V

    .line 314
    .line 315
    .line 316
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 317
    .line 318
    .line 319
    move-result v0

    .line 320
    new-array v0, v0, [Lg59/b2;

    .line 321
    .line 322
    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 323
    .line 324
    .line 325
    move-result-object v0

    .line 326
    check-cast v0, [Lg59/b2;

    .line 327
    .line 328
    move-object/from16 v2, v18

    .line 329
    .line 330
    invoke-static {v1, v0, v2}, Lg59/b1;->C(Ljava/lang/String;[Lg59/b2;Ljava/lang/String;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 331
    .line 332
    .line 333
    filled-new-array {v14, v13}, [Ljava/lang/String;

    .line 334
    .line 335
    .line 336
    move-result-object v0

    .line 337
    invoke-static {v0}, Lp52/v;->T([Ljava/lang/Object;)Ljava/util/List;

    .line 338
    .line 339
    .line 340
    move-result-object v0

    .line 341
    invoke-static {v15, v8, v10, v0}, Lcom/anthropic/claude/webview/PreviousProcessMarker;->H(Ljava/lang/String;Ljava/lang/Exception;Lg59/z;Ljava/util/List;)V

    .line 342
    .line 343
    .line 344
    return-void

    .line 345
    :catchall_0
    move-exception v0

    .line 346
    filled-new-array {v14, v13}, [Ljava/lang/String;

    .line 347
    .line 348
    .line 349
    move-result-object v1

    .line 350
    invoke-static {v1}, Lp52/v;->T([Ljava/lang/Object;)Ljava/util/List;

    .line 351
    .line 352
    .line 353
    move-result-object v1

    .line 354
    invoke-static {v15, v8, v10, v1}, Lcom/anthropic/claude/webview/PreviousProcessMarker;->H(Ljava/lang/String;Ljava/lang/Exception;Lg59/z;Ljava/util/List;)V

    .line 355
    .line 356
    .line 357
    throw v0

    .line 358
    :goto_4
    const/4 v0, 0x0

    .line 359
    :goto_5
    const/4 v1, 0x1

    .line 360
    if-eqz v0, :cond_9

    .line 361
    .line 362
    invoke-virtual {v10, v0}, Lcom/anthropic/claude/webview/PreviousProcessMarker;->G(Ljava/nio/channels/FileLock;)V

    .line 363
    .line 364
    .line 365
    iput-boolean v1, v10, Lcom/anthropic/claude/webview/PreviousProcessMarker;->L:Z

    .line 366
    .line 367
    return-void

    .line 368
    :cond_9
    iput-boolean v1, v10, Lcom/anthropic/claude/webview/PreviousProcessMarker;->M:Z

    .line 369
    .line 370
    iget-object v0, v10, Lcom/anthropic/claude/webview/PreviousProcessMarker;->H:Lp93/d1;

    .line 371
    .line 372
    sget-object v1, Lk84/cw;->CG:Lk84/cw;

    .line 373
    .line 374
    invoke-virtual {v0, v7, v1}, Lp93/d1;->P(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 375
    .line 376
    .line 377
    new-array v6, v9, [Lg59/b2;

    .line 378
    .line 379
    move-object v1, v10

    .line 380
    const/16 v5, 0xa

    .line 381
    .line 382
    const/16 v7, 0x15

    .line 383
    .line 384
    :try_start_7
    invoke-static {v4, v3}, Lcom/anthropic/claude/webview/PreviousProcessMarker;->F(Ljava/lang/Integer;Ljava/lang/Exception;)[Lg59/b2;

    .line 385
    .line 386
    .line 387
    move-result-object v3

    .line 388
    invoke-static {v12}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 389
    .line 390
    .line 391
    move-result-object v0

    .line 392
    new-instance v2, Lg59/b2;

    .line 393
    .line 394
    invoke-direct {v2, v11, v0}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    .line 395
    .line 396
    .line 397
    invoke-static {v3, v2}, Lp52/t;->CV([Ljava/lang/Object;Ljava/lang/Object;)[Ljava/lang/Object;

    .line 398
    .line 399
    .line 400
    move-result-object v2

    .line 401
    check-cast v2, [Lg59/b2;
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    .line 402
    .line 403
    :try_start_8
    sget-object v0, Lg59/b1;->B:Lg59/b1;

    .line 404
    .line 405
    const-string v3, "previous process still alive"

    .line 406
    .line 407
    array-length v0, v2

    .line 408
    invoke-static {v2, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 409
    .line 410
    .line 411
    move-result-object v0

    .line 412
    check-cast v0, [Lg59/b2;

    .line 413
    .line 414
    move-object/from16 v4, v18

    .line 415
    .line 416
    invoke-static {v3, v0, v4}, Lg59/b1;->C(Ljava/lang/String;[Lg59/b2;Ljava/lang/String;)V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_1

    .line 417
    .line 418
    .line 419
    iget-object v0, v10, Lcom/anthropic/claude/webview/PreviousProcessMarker;->D:Li36/df;

    .line 420
    .line 421
    invoke-virtual {v0}, Li36/df;->invoke()Ljava/lang/Object;

    .line 422
    .line 423
    .line 424
    move-result-object v0

    .line 425
    check-cast v0, Ljava/lang/Number;

    .line 426
    .line 427
    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    .line 428
    .line 429
    .line 430
    move-result-wide v3

    .line 431
    new-instance v0, Ld57/g;

    .line 432
    .line 433
    invoke-direct/range {v0 .. v5}, Ld57/g;-><init>(Ljava/lang/Object;Ljava/lang/Object;JB)V

    .line 434
    .line 435
    .line 436
    invoke-static {v8, v0, v7}, Lm90/kq;->BJ(Ljava/lang/String;Lp69/b;I)Ln22/f;

    .line 437
    .line 438
    .line 439
    return-void

    .line 440
    :catchall_1
    move-exception v16

    .line 441
    goto :goto_6

    .line 442
    :catchall_2
    move-exception v16

    .line 443
    move-object v2, v6

    .line 444
    :goto_6
    iget-object v0, v10, Lcom/anthropic/claude/webview/PreviousProcessMarker;->D:Li36/df;

    .line 445
    .line 446
    invoke-virtual {v0}, Li36/df;->invoke()Ljava/lang/Object;

    .line 447
    .line 448
    .line 449
    move-result-object v0

    .line 450
    check-cast v0, Ljava/lang/Number;

    .line 451
    .line 452
    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    .line 453
    .line 454
    .line 455
    move-result-wide v3

    .line 456
    new-instance v0, Ld57/g;

    .line 457
    .line 458
    invoke-direct/range {v0 .. v5}, Ld57/g;-><init>(Ljava/lang/Object;Ljava/lang/Object;JB)V

    .line 459
    .line 460
    .line 461
    invoke-static {v8, v0, v7}, Lm90/kq;->BJ(Ljava/lang/String;Lp69/b;I)Ln22/f;

    .line 462
    .line 463
    .line 464
    throw v16

    .line 465
    :catch_4
    move-exception v0

    .line 466
    const-string v1, "could not open its lock file or move it onto a high descriptor, so background WebView starts will not wait for an old process"

    .line 467
    .line 468
    sget-object v2, Lg59/z;->CG:Lg59/z;

    .line 469
    .line 470
    invoke-static {v1, v0, v2, v9}, Lcom/anthropic/claude/webview/PreviousProcessMarker;->H(Ljava/lang/String;Ljava/lang/Exception;Lg59/z;Ljava/util/List;)V

    .line 471
    .line 472
    .line 473
    return-void
.end method
