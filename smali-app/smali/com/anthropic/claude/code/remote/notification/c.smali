.class public final Lcom/anthropic/claude/code/remote/notification/c;
.super Lc08/bj;
.source "SourceFile"


# instance fields
.field public final B:Lg16/m;

.field public final C:Lp69/l;


# direct methods
.method public constructor <init>(Lg16/m;)V
    .locals 8

    new-instance v0, Ld51/t;

    sget-object v2, Ld38/gv;->B:Ld38/gv;

    const-string v4, ""

    const-string v5, "6a6ff751def0"

    const/4 v1, 0x4

    const/4 v3, 0x0

    const/4 v6, 0x0

    const/16 v7, 0xa

    invoke-direct/range {v0 .. v7}, Ld51/t;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/code/remote/notification/c;->B:Lg16/m;

    iput-object v0, p0, Lcom/anthropic/claude/code/remote/notification/c;->C:Lp69/l;

    return-void
.end method


# virtual methods
.method public final B(Landroid/content/Context;Ljava/lang/String;Landroidx/work/WorkerParameters;)Lc08/b0;
    .locals 11

    .line 1
    iget-object v3, p0, Lcom/anthropic/claude/code/remote/notification/c;->B:Lg16/m;

    .line 2
    .line 3
    sget-object v0, Lg59/z;->CG:Lg59/z;

    .line 4
    .line 5
    iget-object v4, p3, Landroidx/work/WorkerParameters;->C:Lc08/h;

    .line 6
    .line 7
    const-class v1, Lcom/anthropic/claude/code/remote/notification/SessionReplyActionWorker;

    .line 8
    .line 9
    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {p2, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result p2

    .line 17
    const/4 v10, 0x0

    .line 18
    if-nez p2, :cond_0

    .line 19
    .line 20
    return-object v10

    .line 21
    :cond_0
    const-string v1, "notificationId"

    .line 22
    .line 23
    invoke-virtual {v4, v1, v10}, Lc08/h;->D(Ljava/lang/String;I)I

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 28
    .line 29
    .line 30
    move-result-object v9

    .line 31
    if-nez v1, :cond_1

    .line 32
    .line 33
    const/4 v9, 0x0

    .line 34
    :cond_1
    :try_start_0
    invoke-static {v4}, Lf07/b5;->C3(Lc08/h;)Lf24/x;

    .line 35
    .line 36
    .line 37
    move-result-object v4

    .line 38
    if-nez v4, :cond_2

    .line 39
    .line 40
    sget-object v1, Lg59/b1;->B:Lg59/b1;

    .line 41
    .line 42
    const-string v1, "SessionReplyActionWorker args failed to parse"

    .line 43
    .line 44
    new-array v2, v10, [Lg59/b2;

    .line 45
    .line 46
    const/4 v3, 0x0

    .line 47
    const/4 v4, 0x0

    .line 48
    const/16 v5, 0x38

    .line 49
    .line 50
    invoke-static/range {v0 .. v5}, Lg59/b1;->K(Lg59/z;Ljava/lang/String;[Lg59/b2;Ljava/lang/Enum;Ljava/util/List;I)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    .line 51
    .line 52
    .line 53
    :try_start_1
    new-instance v3, Lcom/anthropic/claude/code/remote/notification/SessionReplyActionWorker$DroppedEntryWorker;

    .line 54
    .line 55
    const-string v1, "malformed args"

    .line 56
    .line 57
    new-instance v2, Lg59/m;

    .line 58
    .line 59
    invoke-direct {v2, v1}, Lg59/m;-><init>(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    invoke-direct {v3, p1, p3, v2, v9}, Lcom/anthropic/claude/code/remote/notification/SessionReplyActionWorker$DroppedEntryWorker;-><init>(Landroid/content/Context;Landroidx/work/WorkerParameters;Lg59/m;Ljava/lang/Integer;)V
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_2
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 63
    .line 64
    .line 65
    return-object v3

    .line 66
    :catch_0
    move-exception v1

    .line 67
    goto :goto_0

    .line 68
    :catch_1
    move-exception v1

    .line 69
    goto :goto_0

    .line 70
    :cond_2
    :try_start_2
    new-instance v1, Lcom/anthropic/claude/code/remote/notification/SessionReplyActionWorker;

    .line 71
    .line 72
    invoke-virtual {v3}, Lg16/m;->J()Lg16/b2;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    const-class v5, Lg53/m;

    .line 77
    .line 78
    invoke-virtual {v2, v5, v10}, Lg16/b2;->G(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v5

    .line 82
    check-cast v5, Lg53/m;

    .line 83
    .line 84
    invoke-virtual {v3}, Lg16/m;->J()Lg16/b2;

    .line 85
    .line 86
    .line 87
    move-result-object v2

    .line 88
    const-class v3, Lc68/b1;

    .line 89
    .line 90
    invoke-virtual {v2, v3, v10}, Lg16/b2;->G(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object v6

    .line 94
    check-cast v6, Lc68/b1;

    .line 95
    .line 96
    iget-object v8, p0, Lcom/anthropic/claude/code/remote/notification/c;->C:Lp69/l;

    .line 97
    .line 98
    move-object v2, p1

    .line 99
    move-object v3, p3

    .line 100
    const/4 v7, 0x1

    .line 101
    invoke-direct/range {v1 .. v8}, Lcom/anthropic/claude/code/remote/notification/SessionReplyActionWorker;-><init>(Landroid/content/Context;Landroidx/work/WorkerParameters;Lf24/x;Lg53/m;Lc68/b1;ZLp69/l;)V
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 102
    .line 103
    .line 104
    return-object v1

    .line 105
    :goto_0
    :try_start_3
    new-instance v2, Lcom/anthropic/claude/core/telemetry/SilentException;

    .line 106
    .line 107
    const-string v3, "SessionReplyActionWorker factory failed"

    .line 108
    .line 109
    invoke-direct {v2, v3, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 110
    .line 111
    .line 112
    const/4 v1, 0x6

    .line 113
    invoke-static {v2, v0, v10, v1}, Lcom/anthropic/claude/core/telemetry/SilentException;->B(Lcom/anthropic/claude/core/telemetry/SilentException;Lg59/z;Ljava/util/List;I)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 114
    .line 115
    .line 116
    :catchall_0
    new-instance v0, Lcom/anthropic/claude/code/remote/notification/SessionReplyActionWorker$DroppedEntryWorker;

    .line 117
    .line 118
    new-instance v1, Lg59/m;

    .line 119
    .line 120
    const-string v2, "factory failure"

    .line 121
    .line 122
    invoke-direct {v1, v2}, Lg59/m;-><init>(Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    invoke-direct {v0, p1, p3, v1, v9}, Lcom/anthropic/claude/code/remote/notification/SessionReplyActionWorker$DroppedEntryWorker;-><init>(Landroid/content/Context;Landroidx/work/WorkerParameters;Lg59/m;Ljava/lang/Integer;)V

    .line 126
    .line 127
    .line 128
    return-object v0

    .line 129
    :catch_2
    move-exception v0

    .line 130
    throw v0
.end method
