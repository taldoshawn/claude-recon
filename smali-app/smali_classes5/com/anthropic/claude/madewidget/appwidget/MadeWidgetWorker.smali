.class public final Lcom/anthropic/claude/madewidget/appwidget/MadeWidgetWorker;
.super Landroidx/work/CoroutineWorker;
.source "SourceFile"


# instance fields
.field public final CM:Lh82/f;

.field public final CN:Lh82/dj;

.field public final CP:Lh82/fc;

.field public final JX:Lg36/r;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroidx/work/WorkerParameters;Lh82/f;Lh82/dj;Lh82/fc;Lg36/r;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Landroidx/work/CoroutineWorker;-><init>(Landroid/content/Context;Landroidx/work/WorkerParameters;)V

    iput-object p3, p0, Lcom/anthropic/claude/madewidget/appwidget/MadeWidgetWorker;->CM:Lh82/f;

    iput-object p4, p0, Lcom/anthropic/claude/madewidget/appwidget/MadeWidgetWorker;->CN:Lh82/dj;

    iput-object p5, p0, Lcom/anthropic/claude/madewidget/appwidget/MadeWidgetWorker;->CP:Lh82/fc;

    iput-object p6, p0, Lcom/anthropic/claude/madewidget/appwidget/MadeWidgetWorker;->JX:Lg36/r;

    return-void
.end method


# virtual methods
.method public final H(Lp58/f;)Ljava/lang/Object;
    .locals 2

    new-instance v0, Ld37/hj;

    check-cast p1, Lb70/j;

    const/16 v1, 0xb

    invoke-direct {v0, p0, p1, v1}, Ld37/hj;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {p0, v0}, Lcom/anthropic/claude/madewidget/appwidget/MadeWidgetWorker;->L(Ld37/hj;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final L(Ld37/hj;)Ljava/lang/Object;
    .locals 13

    .line 1
    iget-object v0, p1, Ld37/hj;->CH:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-static {v0}, Lp51/j;->F(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-byte v3, p1, Ld37/hj;->CJ:B

    .line 7
    .line 8
    iget-object v9, p0, Lcom/anthropic/claude/madewidget/appwidget/MadeWidgetWorker;->CM:Lh82/f;

    .line 9
    .line 10
    sget-object v10, Lp59/b;->CF:Lp59/b;

    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    const/4 v4, 0x2

    .line 14
    const/16 v11, 0x13

    .line 15
    .line 16
    const/4 v12, 0x3

    .line 17
    if-eqz v3, :cond_0

    .line 18
    .line 19
    if-eq v3, v0, :cond_1

    .line 20
    .line 21
    iget-boolean v8, p1, Ld37/hj;->CG:Z

    .line 22
    .line 23
    if-eq v3, v4, :cond_2

    .line 24
    .line 25
    if-eq v3, v12, :cond_3

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    iput-byte v0, p1, Ld37/hj;->CJ:B

    .line 29
    .line 30
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    .line 32
    .line 33
    new-instance v0, Lh43/bh;

    .line 34
    .line 35
    invoke-direct {v0, v9, p1, v11}, Lh43/bh;-><init>(Ljava/lang/Object;Lp58/f;B)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v9, v0}, Lh82/f;->B(Lh43/bh;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    if-eq v0, v10, :cond_4

    .line 43
    .line 44
    :cond_1
    iget-object v0, p0, Lc08/b0;->CG:Landroidx/work/WorkerParameters;

    .line 45
    .line 46
    iget-object v0, v0, Landroidx/work/WorkerParameters;->C:Lc08/h;

    .line 47
    .line 48
    const-string v1, "is_online"

    .line 49
    .line 50
    invoke-virtual {v0, v1}, Lc08/h;->B(Ljava/lang/String;)Z

    .line 51
    .line 52
    .line 53
    move-result v8

    .line 54
    if-eqz v8, :cond_3

    .line 55
    .line 56
    sget-object v0, Lp80/j;->CG:Lp80/h;

    .line 57
    .line 58
    sget-object v0, Lp80/m;->CK:Lp80/m;

    .line 59
    .line 60
    const/4 v3, 0x5

    .line 61
    invoke-static {v3, v0}, Lp80/l;->W(ILp80/m;)J

    .line 62
    .line 63
    .line 64
    move-result-wide v0

    .line 65
    new-instance v2, Lh80/b7;

    .line 66
    .line 67
    invoke-direct {v2, p0, v3}, Lh80/b7;-><init>(Ljava/lang/Object;B)V

    .line 68
    .line 69
    .line 70
    iput-boolean v8, p1, Ld37/hj;->CG:Z

    .line 71
    .line 72
    iput-byte v4, p1, Ld37/hj;->CJ:B

    .line 73
    .line 74
    invoke-static {v0, v1, v2, p1}, Lp90/b9;->C2(JLp69/j;Lp58/f;)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    if-eq v0, v10, :cond_4

    .line 79
    .line 80
    :cond_2
    new-instance v0, Lh75/hb;

    .line 81
    .line 82
    iget-object v2, p0, Lcom/anthropic/claude/madewidget/appwidget/MadeWidgetWorker;->CP:Lh82/fc;

    .line 83
    .line 84
    const-string v4, ""

    .line 85
    .line 86
    const-string v5, "a50ef98015be"

    .line 87
    .line 88
    const/4 v1, 0x1

    .line 89
    const/4 v3, 0x0

    .line 90
    const/4 v6, 0x0

    .line 91
    const/16 v7, 0x9

    .line 92
    .line 93
    invoke-direct/range {v0 .. v7}, Lh75/hb;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {v9, v0}, Lh82/f;->K(Lp69/g;)Lp90/cx;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    iput-boolean v8, p1, Ld37/hj;->CG:Z

    .line 101
    .line 102
    iput-byte v12, p1, Ld37/hj;->CJ:B

    .line 103
    .line 104
    invoke-virtual {v0, p1}, Lp90/cm;->C6(Lp58/f;)Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    if-eq v0, v10, :cond_4

    .line 109
    .line 110
    :cond_3
    new-instance v0, Ld54/bd8;

    .line 111
    .line 112
    const/4 v1, 0x6

    .line 113
    invoke-direct {v0, p0, v8, v1}, Ld54/bd8;-><init>(Ljava/lang/Object;ZB)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {v9, v0}, Lh82/f;->K(Lp69/g;)Lp90/cx;

    .line 117
    .line 118
    .line 119
    iput-boolean v8, p1, Ld37/hj;->CG:Z

    .line 120
    .line 121
    const/4 v0, 0x4

    .line 122
    iput-byte v0, p1, Ld37/hj;->CJ:B

    .line 123
    .line 124
    new-instance v0, Lh43/bh;

    .line 125
    .line 126
    invoke-direct {v0, v9, p1, v11}, Lh43/bh;-><init>(Ljava/lang/Object;Lp58/f;B)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {v9, v0}, Lh82/f;->B(Lh43/bh;)Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    if-ne v0, v10, :cond_5

    .line 134
    .line 135
    :cond_4
    return-object v10

    .line 136
    :cond_5
    :goto_0
    invoke-static {}, Lc08/z;->C()Lc08/x;

    .line 137
    .line 138
    .line 139
    move-result-object v0

    .line 140
    return-object v0
.end method
