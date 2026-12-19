.class public final Lcom/anthropic/claude/notification/AccessRequestAnswerWorker;
.super Landroidx/work/CoroutineWorker;
.source "SourceFile"


# static fields
.field public static final JX:Ljava/util/Set;


# instance fields
.field public final CM:Lg53/m;

.field public final CN:Lc68/b1;

.field public final CP:Lg62/c;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    const/16 v0, 0x198

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    const/16 v1, 0x199

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const/16 v2, 0x1ad

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    filled-new-array {v0, v1, v2}, [Ljava/lang/Integer;

    move-result-object v0

    invoke-static {v0}, Lp52/t;->D9([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v0

    sput-object v0, Lcom/anthropic/claude/notification/AccessRequestAnswerWorker;->JX:Ljava/util/Set;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroidx/work/WorkerParameters;Lg53/m;Lc68/b1;Lg62/c;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Landroidx/work/CoroutineWorker;-><init>(Landroid/content/Context;Landroidx/work/WorkerParameters;)V

    iput-object p3, p0, Lcom/anthropic/claude/notification/AccessRequestAnswerWorker;->CM:Lg53/m;

    iput-object p4, p0, Lcom/anthropic/claude/notification/AccessRequestAnswerWorker;->CN:Lc68/b1;

    iput-object p5, p0, Lcom/anthropic/claude/notification/AccessRequestAnswerWorker;->CP:Lg62/c;

    return-void
.end method


# virtual methods
.method public final H(Lp58/f;)Ljava/lang/Object;
    .locals 2

    new-instance v0, Ld47/x;

    check-cast p1, Lb70/j;

    const/4 v1, 0x4

    invoke-direct {v0, p0, p1, v1}, Ld47/x;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {p0, v0}, Lcom/anthropic/claude/notification/AccessRequestAnswerWorker;->L(Ld47/x;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final L(Ld47/x;)Ljava/lang/Object;
    .locals 21

    move-object/from16 v14, p0

    iget-object v7, v14, Lc08/b0;->CG:Landroidx/work/WorkerParameters;

    iget v0, v7, Landroidx/work/WorkerParameters;->F:I

    move/from16 v16, v0

    iget-object v4, v7, Landroidx/work/WorkerParameters;->C:Lc08/h;

    move-object/from16 v11, p1

    iget-object v3, v11, Ld47/x;->CJ:Ljava/lang/Object;

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-byte v1, v11, Ld47/x;->CK:B

    const-string v17, "tapped_at"

    iget-object v0, v14, Lcom/anthropic/claude/notification/AccessRequestAnswerWorker;->CP:Lg62/c;

    move-object/from16 v18, v0

    iget-object v0, v14, Lc08/b0;->CF:Landroid/content/Context;

    sget-object v8, Lp59/b;->CF:Lp59/b;

    const-wide/16 v9, 0x0

    const/4 v15, 0x1

    if-eqz v1, :cond_0

    if-eq v1, v15, :cond_1

    iget v5, v11, Ld47/x;->CH:I

    iget v6, v11, Ld47/x;->CG:I

    iget-object v2, v11, Ld47/x;->CM:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    iget-object v1, v11, Ld47/x;->CL:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    goto :goto_0

    :cond_0
    iput-byte v15, v11, Ld47/x;->CK:B

    new-instance v1, Ld98/n9;

    const/16 v2, 0x12

    invoke-direct {v1, v11, v2}, Ld98/n9;-><init>(Lp58/f;B)V

    invoke-static {v0, v1}, Lf07/l;->P(Landroid/content/Context;Ld98/n9;)Ljava/lang/Object;

    move-result-object v1

    if-eq v1, v8, :cond_5

    :cond_1
    const-string v1, "com.anthropic.claude.intent.extra.ACCOUNT_ID"

    invoke-virtual {v4, v1}, Lc08/h;->G(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    if-nez v1, :cond_2

    new-instance v0, Lc08/v;

    invoke-direct {v0}, Lc08/v;-><init>()V

    return-object v0

    :cond_2
    const-string v2, "com.anthropic.claude.intent.extra.ORGANIZATION_ID"

    invoke-virtual {v4, v2}, Lc08/h;->G(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    if-nez v2, :cond_3

    new-instance v0, Lc08/v;

    invoke-direct {v0}, Lc08/v;-><init>()V

    return-object v0

    :cond_3
    const-string v3, "com.anthropic.claude.intent.extra.NOTIFICATION_ID"

    const/4 v5, 0x0

    invoke-virtual {v4, v3, v5}, Lc08/h;->D(Ljava/lang/String;I)I

    move-result v6

    if-lez v16, :cond_4

    const/4 v5, 0x1

    :cond_4
    invoke-interface/range {v18 .. v18}, Lg62/c;->B()J

    move-result-wide v3

    iget-object v12, v7, Landroidx/work/WorkerParameters;->C:Lc08/h;

    move-object/from16 v13, v17

    invoke-virtual {v12, v13, v9, v10}, Lc08/h;->F(Ljava/lang/String;J)J

    move-result-wide v12

    sub-long v12, v3, v12

    cmp-long v4, v9, v12

    const/4 v3, 0x0

    if-gtz v4, :cond_7

    const-wide/32 v19, 0xea61

    cmp-long v4, v12, v19

    if-gez v4, :cond_7

    iput-object v1, v11, Ld47/x;->CL:Ljava/lang/Object;

    iput-object v2, v11, Ld47/x;->CM:Ljava/lang/Object;

    iput v6, v11, Ld47/x;->CG:I

    iput v5, v11, Ld47/x;->CH:I

    const/4 v3, 0x2

    iput-byte v3, v11, Ld47/x;->CK:B

    new-instance v3, Lh91/f3;

    const/16 v4, 0xa

    invoke-direct {v3, v14, v11, v4}, Lh91/f3;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {v14, v1, v2, v3}, Lcom/anthropic/claude/notification/AccessRequestAnswerWorker;->M(Ljava/lang/String;Ljava/lang/String;Lh91/f3;)Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v8, :cond_6

    :cond_5
    return-object v8

    :cond_6
    :goto_0
    check-cast v3, Ld27/g;

    :cond_7
    instance-of v8, v3, Ld27/d;

    const/4 v4, 0x0

    if-eqz v8, :cond_8

    move-object v4, v3

    check-cast v4, Ld27/d;

    :cond_8
    instance-of v3, v3, Ld27/f;

    if-nez v3, :cond_10

    if-eqz v5, :cond_9

    if-eqz v4, :cond_9

    invoke-static {v4}, Ld27/n;->D(Ld27/d;)Ljava/lang/Integer;

    move-result-object v3

    if-eqz v3, :cond_9

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    const/16 v8, 0x194

    if-eq v3, v8, :cond_10

    :cond_9
    if-eqz v4, :cond_a

    invoke-static {v4}, Ld27/n;->D(Ld27/d;)Ljava/lang/Integer;

    move-result-object v3

    if-eqz v3, :cond_a

    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    move-result v3

    const/16 v8, 0x190

    if-gt v8, v3, :cond_b

    const/16 v8, 0x1f4

    if-ge v3, v8, :cond_b

    sget-object v8, Lcom/anthropic/claude/notification/AccessRequestAnswerWorker;->JX:Ljava/util/Set;

    invoke-static {v3, v8}, Lz7/d;->B3(ILjava/util/Set;)Z

    move-result v3

    if-eqz v3, :cond_c

    goto :goto_1

    :cond_a
    instance-of v3, v4, Ld27/c;

    nop

    if-eqz v3, :cond_c

    invoke-static {v4}, Lj69/h;->V(Ld27/d;)Z

    move-result v3

    if-nez v3, :cond_c

    :cond_b
    :goto_1
    invoke-interface/range {v18 .. v18}, Lg62/c;->B()J

    move-result-wide v11

    iget-object v3, v7, Landroidx/work/WorkerParameters;->C:Lc08/h;

    move-object/from16 v7, v17

    invoke-virtual {v3, v7, v9, v10}, Lc08/h;->F(Ljava/lang/String;J)J

    move-result-wide v7

    sub-long/2addr v11, v7

    add-int/lit8 v3, v16, 0x1

    int-to-long v7, v3

    const-wide/16 v9, 0x2710

    mul-long/2addr v7, v9

    add-long/2addr v7, v11

    const-wide/32 v9, 0xea60

    cmp-long v3, v7, v9

    if-gtz v3, :cond_c

    new-instance v0, Lc08/w;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    return-object v0

    :cond_c
    sget-object v3, Lg59/b1;->B:Lg59/b1;

    const/4 v3, 0x0

    new-array v3, v3, [Lg59/b2;

    const-string v7, "Log"

    const-string v8, "AccessRequestAnswerWorker: answer not taken"

    invoke-static {v8, v3, v7}, Lg59/b1;->C(Ljava/lang/String;[Lg59/b2;Ljava/lang/String;)V

    if-nez v5, :cond_d

    const/4 v7, 0x0

    if-eqz v4, :cond_e

    invoke-static {v4}, Lj69/h;->R(Ld27/d;)Z

    move-result v3

    if-ne v3, v15, :cond_e

    :cond_d
    const/4 v7, 0x1

    :cond_e
    sget-object v3, Lg40/c;->B:Ljava/util/HashMap;

    new-instance v3, Lf36/p4;

    const/16 v4, 0x9

    invoke-direct {v3, v0, v7, v4}, Lf36/p4;-><init>(Ljava/lang/Object;ZB)V

    new-instance v4, Lg02/c2;

    invoke-direct {v4, v0, v6, v3, v15}, Lg02/c2;-><init>(Ljava/lang/Object;ILjava/lang/Object;B)V

    invoke-static {v4}, Lg42/bd;->B8(Lp69/b;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    if-nez v3, :cond_f

    iget-object v3, v14, Lcom/anthropic/claude/notification/AccessRequestAnswerWorker;->CN:Lc68/b1;

    invoke-interface {v3, v2}, Lc68/b1;->F(Ljava/lang/String;)Z

    move-result v3

    xor-int/lit8 v5, v3, 0x1

    new-instance v10, Li13/bh;

    const/4 v3, 0x7

    invoke-direct {v10, v14, v1, v3}, Li13/bh;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    sget-object v3, Lg39/s;->K1:Lg39/s;

    const/4 v4, 0x0

    const/4 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/16 v11, 0x340

    invoke-static/range {v0 .. v11}, Lg39/d;->D(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lg39/s;ZZLjava/lang/String;ZZZLp69/b;I)V

    :cond_f
    new-instance v0, Lc08/v;

    invoke-direct {v0}, Lc08/v;-><init>()V

    return-object v0

    :cond_10
    sget-object v1, Lg40/c;->B:Ljava/util/HashMap;

    sget-object v1, Lg42/bd;->B:Ljava/lang/Object;

    invoke-static {v0, v6}, Lg42/bd;->M(Landroid/content/Context;I)Lg42/br;

    invoke-static {}, Lc08/z;->C()Lc08/x;

    move-result-object v0

    return-object v0
.end method

.method public final M(Ljava/lang/String;Ljava/lang/String;Lh91/f3;)Ljava/lang/Object;
    .locals 12

    .line 1
    iget-object v0, p0, Lc08/b0;->CG:Landroidx/work/WorkerParameters;

    .line 2
    .line 3
    iget-object v7, v0, Landroidx/work/WorkerParameters;->C:Lc08/h;

    .line 4
    .line 5
    iget-object v3, p3, Lh91/f3;->CG:Ljava/lang/Object;

    .line 6
    .line 7
    iget-byte v0, p3, Lh91/f3;->CH:B

    .line 8
    .line 9
    sget-object v8, Lp59/b;->CF:Lp59/b;

    .line 10
    .line 11
    const/4 v9, 0x2

    .line 12
    const/4 v10, 0x0

    .line 13
    const/4 v11, 0x1

    .line 14
    if-eqz v0, :cond_2

    .line 15
    .line 16
    if-eq v0, v11, :cond_1

    .line 17
    .line 18
    if-eq v0, v9, :cond_0

    .line 19
    .line 20
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    goto/16 :goto_4

    .line 24
    .line 25
    :cond_0
    iget-object v5, p3, Lh91/f3;->CK:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast v5, Ljava/lang/String;

    .line 28
    .line 29
    iget-object p2, p3, Lh91/f3;->CJ:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast p2, Ljava/lang/String;

    .line 32
    .line 33
    :try_start_0
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 34
    .line 35
    .line 36
    goto :goto_2

    .line 37
    :catchall_0
    move-exception v0

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    iget-object p2, p3, Lh91/f3;->CJ:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast p2, Ljava/lang/String;

    .line 42
    .line 43
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    check-cast v3, Lg53/f;

    .line 47
    .line 48
    const/4 v4, 0x0

    .line 49
    if-eqz v3, :cond_3

    .line 50
    .line 51
    iget-object v4, v3, Lg53/f;->B:Lg16/b2;

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_2
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    iput-object p2, p3, Lh91/f3;->CJ:Ljava/lang/Object;

    .line 58
    .line 59
    iput-byte v11, p3, Lh91/f3;->CH:B

    .line 60
    .line 61
    new-instance v6, Ld38/gt;

    .line 62
    .line 63
    sget-object v0, Ld38/gv;->B:Ld38/gv;

    .line 64
    .line 65
    invoke-direct {v6, v0, p3, v10}, Ld38/gt;-><init>(Ljava/lang/Object;Lp58/f;B)V

    .line 66
    .line 67
    .line 68
    iget-object v1, p0, Lcom/anthropic/claude/notification/AccessRequestAnswerWorker;->CM:Lg53/m;

    .line 69
    .line 70
    const-string v4, "AccessRequestAnswerWorker"

    .line 71
    .line 72
    move-object v2, p1

    .line 73
    move-object v3, p2

    .line 74
    const/4 v5, 0x0

    .line 75
    invoke-virtual/range {v0 .. v6}, Ld38/gv;->W(Lg53/m;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lp69/b;Ld38/gt;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v4

    .line 79
    if-eq v4, v8, :cond_a

    .line 80
    .line 81
    :cond_3
    :goto_0
    check-cast v4, Lg16/b2;

    .line 82
    .line 83
    if-eqz v4, :cond_d

    .line 84
    .line 85
    const-string v5, "AccessRequestAnswerWorker"

    .line 86
    .line 87
    :try_start_1
    const-class v0, Lg12/j;

    .line 88
    .line 89
    invoke-virtual {v4, v0, v10}, Lg16/b2;->G(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    check-cast v0, Lg12/j;

    .line 94
    .line 95
    invoke-interface {v0}, Lg12/j;->B()Lp90/b4;

    .line 96
    .line 97
    .line 98
    move-result-object v6

    .line 99
    new-instance v3, Ld38/g2;

    .line 100
    .line 101
    const/16 v0, 0x1c

    .line 102
    .line 103
    invoke-direct {v3, v4, v0}, Ld38/g2;-><init>(Lg16/b2;B)V

    .line 104
    .line 105
    .line 106
    iput-object p2, p3, Lh91/f3;->CJ:Ljava/lang/Object;

    .line 107
    .line 108
    iput-object v5, p3, Lh91/f3;->CK:Ljava/lang/Object;

    .line 109
    .line 110
    iput-byte v9, p3, Lh91/f3;->CH:B

    .line 111
    .line 112
    invoke-static {v6, v3, p3}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object v3
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 116
    if-ne v3, v8, :cond_5

    .line 117
    .line 118
    goto/16 :goto_3

    .line 119
    .line 120
    :catchall_1
    move-exception v0

    .line 121
    :goto_1
    if-eqz v5, :cond_4

    .line 122
    .line 123
    new-instance v1, Lcom/anthropic/claude/core/telemetry/SilentException;

    .line 124
    .line 125
    invoke-static {v0}, Li3/b;->B4(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    const-string v2, ": DI lookup failed: "

    .line 130
    .line 131
    invoke-static {v5, v2, v0}, Ld54/ss;->N(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    invoke-direct {v1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 136
    .line 137
    .line 138
    sget-object v0, Lg59/z;->CG:Lg59/z;

    .line 139
    .line 140
    const/4 v2, 0x6

    .line 141
    invoke-static {v1, v0, v10, v2}, Lcom/anthropic/claude/core/telemetry/SilentException;->B(Lcom/anthropic/claude/core/telemetry/SilentException;Lg59/z;Ljava/util/List;I)V

    .line 142
    .line 143
    .line 144
    :cond_4
    const/4 v3, 0x0

    .line 145
    :cond_5
    :goto_2
    check-cast v3, Lc79/dd;

    .line 146
    .line 147
    if-eqz v3, :cond_d

    .line 148
    .line 149
    const-string v0, "artifact_id"

    .line 150
    .line 151
    invoke-virtual {v7, v0}, Lc08/h;->G(Ljava/lang/String;)Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v4

    .line 155
    if-eqz v4, :cond_c

    .line 156
    .line 157
    sget-object v0, Lk32/cw;->B:Lp79/v;

    .line 158
    .line 159
    invoke-virtual {v0, v4}, Lp79/v;->H(Ljava/lang/CharSequence;)Z

    .line 160
    .line 161
    .line 162
    move-result v0

    .line 163
    if-nez v0, :cond_6

    .line 164
    .line 165
    const/4 v4, 0x0

    .line 166
    :cond_6
    const/4 v0, 0x0

    .line 167
    if-eqz v4, :cond_7

    .line 168
    .line 169
    new-instance v0, Lk32/c2;

    .line 170
    .line 171
    invoke-direct {v0, v4}, Lk32/c2;-><init>(Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    :cond_7
    const/4 v5, 0x0

    .line 175
    if-eqz v0, :cond_8

    .line 176
    .line 177
    iget-object v5, v0, Lk32/c2;->B:Ljava/lang/String;

    .line 178
    .line 179
    :cond_8
    if-eqz v5, :cond_c

    .line 180
    .line 181
    const-string v0, "artifact_access_requester"

    .line 182
    .line 183
    invoke-virtual {v7, v0}, Lc08/h;->G(Ljava/lang/String;)Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object v6

    .line 187
    if-eqz v6, :cond_c

    .line 188
    .line 189
    const-string v0, "artifact_access_request_id"

    .line 190
    .line 191
    invoke-virtual {v7, v0}, Lc08/h;->G(Ljava/lang/String;)Ljava/lang/String;

    .line 192
    .line 193
    .line 194
    move-result-object v9

    .line 195
    if-eqz v9, :cond_c

    .line 196
    .line 197
    const-string v4, "approve"

    .line 198
    .line 199
    invoke-virtual {v7, v4}, Lc08/h;->B(Ljava/lang/String;)Z

    .line 200
    .line 201
    .line 202
    move-result v7

    .line 203
    iput-object v10, p3, Lh91/f3;->CJ:Ljava/lang/Object;

    .line 204
    .line 205
    iput-object v10, p3, Lh91/f3;->CK:Ljava/lang/Object;

    .line 206
    .line 207
    const/4 v0, 0x3

    .line 208
    iput-byte v0, p3, Lh91/f3;->CH:B

    .line 209
    .line 210
    check-cast v3, Lc79/dg;

    .line 211
    .line 212
    iget-object v10, v3, Lc79/dg;->B:Li22/k;

    .line 213
    .line 214
    new-instance v3, Li22/m;

    .line 215
    .line 216
    sget-object v0, Li22/bh;->CG:Li22/bh;

    .line 217
    .line 218
    const-string v1, "frame/access-request/{id}/{requester}/{answer}"

    .line 219
    .line 220
    invoke-direct {v3, v0, v1}, Li22/m;-><init>(Li22/bh;Ljava/lang/String;)V

    .line 221
    .line 222
    .line 223
    invoke-static {v3}, Lj82/g;->T(Li22/m;)V

    .line 224
    .line 225
    .line 226
    const-string v0, "id"

    .line 227
    .line 228
    invoke-virtual {v3, v0, v5}, Li22/m;->N(Ljava/lang/String;Ljava/lang/String;)V

    .line 229
    .line 230
    .line 231
    const-string v0, "requester"

    .line 232
    .line 233
    invoke-virtual {v3, v0, v6}, Li22/m;->M(Ljava/lang/String;Ljava/lang/String;)V

    .line 234
    .line 235
    .line 236
    if-nez v7, :cond_9

    .line 237
    .line 238
    const-string v4, "dismiss"

    .line 239
    .line 240
    :cond_9
    const-string v0, "answer"

    .line 241
    .line 242
    invoke-virtual {v3, v0, v4}, Li22/m;->N(Ljava/lang/String;Ljava/lang/String;)V

    .line 243
    .line 244
    .line 245
    const-string v0, "org"

    .line 246
    .line 247
    invoke-virtual {v3, v0, p2}, Li22/m;->S(Ljava/lang/String;Ljava/lang/String;)V

    .line 248
    .line 249
    .line 250
    new-instance v0, Lc79/b;

    .line 251
    .line 252
    invoke-direct {v0, v9}, Lc79/b;-><init>(Ljava/lang/String;)V

    .line 253
    .line 254
    .line 255
    const-class v1, Lc79/b;

    .line 256
    .line 257
    invoke-static {v1}, Lg51/p;->B(Ljava/lang/Class;)Lg51/n;

    .line 258
    .line 259
    .line 260
    move-result-object v1

    .line 261
    invoke-virtual {v3, v0, v1}, Li22/m;->K(Ljava/lang/Object;Lq09/j;)V

    .line 262
    .line 263
    .line 264
    iput-boolean v11, v3, Li22/m;->B1:Z

    .line 265
    .line 266
    invoke-virtual {v3}, Li22/m;->C()Li22/n;

    .line 267
    .line 268
    .line 269
    move-result-object v0

    .line 270
    sget-object v1, Lq13/cm;->C:Lq13/cm;

    .line 271
    .line 272
    invoke-virtual {v10, v0, v1, p3}, Li22/k;->C(Li22/n;Lq09/c;Lp58/f;)Ljava/lang/Object;

    .line 273
    .line 274
    .line 275
    move-result-object v3

    .line 276
    if-ne v3, v8, :cond_b

    .line 277
    .line 278
    :cond_a
    :goto_3
    return-object v8

    .line 279
    :cond_b
    :goto_4
    check-cast v3, Ld27/g;

    .line 280
    .line 281
    goto :goto_5

    .line 282
    :cond_c
    return-object v10

    .line 283
    :catch_0
    move-exception v0

    .line 284
    throw v0

    .line 285
    :cond_d
    const/4 v3, 0x0

    .line 286
    :goto_5
    return-object v3
.end method
