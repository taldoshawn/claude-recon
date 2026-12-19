.class public final Lcom/anthropic/voice/internal/conversation/c;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final B:Ljava/lang/Object;

.field public final C:Ljava/lang/Object;

.field public final synthetic D:Ll19/l2;


# direct methods
.method public constructor <init>(Ll19/l2;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/voice/internal/conversation/c;->D:Ll19/l2;

    iput-object p2, p0, Lcom/anthropic/voice/internal/conversation/c;->B:Ljava/lang/Object;

    iput-object p3, p0, Lcom/anthropic/voice/internal/conversation/c;->C:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final B(Ljava/lang/String;Lp69/g;)Ljava/lang/Object;
    .locals 12

    .line 1
    iget-object v6, p0, Lcom/anthropic/voice/internal/conversation/c;->D:Ll19/l2;

    .line 2
    .line 3
    iget-boolean v7, v6, Ll19/l2;->B:Z

    .line 4
    .line 5
    iget-object v0, p0, Lcom/anthropic/voice/internal/conversation/c;->B:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-interface {p2, v0}, Lp69/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v8

    .line 11
    iget-object p0, p0, Lcom/anthropic/voice/internal/conversation/c;->C:Ljava/lang/Object;

    .line 12
    .line 13
    if-eqz p0, :cond_2

    .line 14
    .line 15
    iget-object v4, v6, Ll19/l2;->D:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 16
    .line 17
    invoke-virtual {v4}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    const-string v9, "turn_timing_step"

    .line 22
    .line 23
    const/4 v2, 0x2

    .line 24
    const/4 v11, 0x1

    .line 25
    if-nez v0, :cond_0

    .line 26
    .line 27
    :try_start_0
    new-instance v3, Ll19/q;

    .line 28
    .line 29
    invoke-interface {p2, p0}, Lp69/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    invoke-direct {v3, p2}, Ll19/q;-><init>(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :catchall_0
    move-exception v0

    .line 38
    invoke-virtual {v4, v11}, Ljava/util/concurrent/atomic/AtomicBoolean;->getAndSet(Z)Z

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    if-nez v1, :cond_0

    .line 43
    .line 44
    sget-object v1, Ll28/v;->B:Ljava/util/concurrent/atomic/AtomicReference;

    .line 45
    .line 46
    invoke-static {v2}, Ll28/v;->C(I)Z

    .line 47
    .line 48
    .line 49
    const-string v1, "turn_timing_failed"

    .line 50
    .line 51
    filled-new-array {v1, p1}, [Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    invoke-static {v1}, Lp52/v;->T([Ljava/lang/Object;)Ljava/util/List;

    .line 56
    .line 57
    .line 58
    move-result-object v4

    .line 59
    invoke-static {v9, p1}, Ljava/util/Collections;->singletonMap(Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/Map;

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 64
    .line 65
    .line 66
    const-string v1, "voice: the media library\'s turn timing failed, so the SDK\'s counts for the rest of this call"

    .line 67
    .line 68
    const/16 v5, 0x30

    .line 69
    .line 70
    invoke-static/range {v0 .. v5}, Lj77/f5;->C5(Ljava/lang/Throwable;Ljava/lang/String;ILjava/util/Map;Ljava/util/List;I)V

    .line 71
    .line 72
    .line 73
    :cond_0
    const/4 v3, 0x0

    .line 74
    :goto_0
    if-eqz v3, :cond_2

    .line 75
    .line 76
    iget-object v10, v3, Ll19/q;->CF:Ljava/lang/Object;

    .line 77
    .line 78
    invoke-static {v8, v10}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    move-result v0

    .line 82
    if-nez v0, :cond_1

    .line 83
    .line 84
    iget-object v0, v6, Ll19/l2;->F:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 85
    .line 86
    invoke-virtual {v0, v11}, Ljava/util/concurrent/atomic/AtomicBoolean;->getAndSet(Z)Z

    .line 87
    .line 88
    .line 89
    move-result v0

    .line 90
    if-nez v0, :cond_1

    .line 91
    .line 92
    sget-object v0, Ll28/v;->B:Ljava/util/concurrent/atomic/AtomicReference;

    .line 93
    .line 94
    invoke-static {v2}, Ll28/v;->C(I)Z

    .line 95
    .line 96
    .line 97
    new-instance v0, Lcom/anthropic/voice/internal/conversation/TheTurnTimingsDiffer;

    .line 98
    .line 99
    invoke-direct {v0}, Ljava/lang/Exception;-><init>()V

    .line 100
    .line 101
    .line 102
    new-instance v1, Lp51/k;

    .line 103
    .line 104
    invoke-direct {v1, v9, p1}, Lp51/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 108
    .line 109
    .line 110
    move-result-object v3

    .line 111
    new-instance v4, Lp51/k;

    .line 112
    .line 113
    const-string v5, "library_counts"

    .line 114
    .line 115
    invoke-direct {v4, v5, v3}, Lp51/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 116
    .line 117
    .line 118
    filled-new-array {v1, v4}, [Lp51/k;

    .line 119
    .line 120
    .line 121
    move-result-object v1

    .line 122
    invoke-static {v1}, Lp52/bk;->BC([Lp51/k;)Ljava/util/Map;

    .line 123
    .line 124
    .line 125
    move-result-object v3

    .line 126
    const-string v1, "turn_timing_differs"

    .line 127
    .line 128
    filled-new-array {v1, p1}, [Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object p1

    .line 132
    invoke-static {p1}, Lp52/v;->T([Ljava/lang/Object;)Ljava/util/List;

    .line 133
    .line 134
    .line 135
    move-result-object v4

    .line 136
    const-string v1, "voice: the SDK\'s and the media library\'s turn timing gave different answers. Reported once for each call."

    .line 137
    .line 138
    const/16 v5, 0x20

    .line 139
    .line 140
    invoke-static/range {v0 .. v5}, Lj77/f5;->C5(Ljava/lang/Throwable;Ljava/lang/String;ILjava/util/Map;Ljava/util/List;I)V

    .line 141
    .line 142
    .line 143
    :cond_1
    if-eqz v7, :cond_2

    .line 144
    .line 145
    return-object v10

    .line 146
    :cond_2
    return-object v8
.end method
