.class public Lcom/anthropic/claude/application/ClaudeApplication;
.super Landroid/app/Application;
.source "SourceFile"

# interfaces
.implements Lg16/p;


# static fields
.field public static final synthetic CP:I


# instance fields
.field public CF:Lg29/d;

.field public CG:Ld38/dd;

.field public CH:Landroid/content/SharedPreferences;

.field public final CJ:Lp51/h;

.field public final CK:Lp51/p;

.field public final CL:Lp51/p;

.field public final CM:Lp51/h;

.field public final CN:Lp51/h;


# direct methods
.method public constructor <init>()V
    .locals 3

    invoke-direct {p0}, Landroid/app/Application;-><init>()V

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1e

    if-lt v0, v1, :cond_0

    const-string v0, "kotlinx.coroutines.scheduler.keep.alive.sec"

    const-string v1, "31536000"

    invoke-static {v0, v1}, Ljava/lang/System;->setProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    :cond_0
    new-instance v0, Ld57/h;

    const/4 v1, 0x2

    invoke-direct {v0, p0, v1}, Ld57/h;-><init>(Lcom/anthropic/claude/application/ClaudeApplication;B)V

    const/4 v1, 0x3

    invoke-static {v1, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/application/ClaudeApplication;->CJ:Lp51/h;

    new-instance v0, Ld57/h;

    invoke-direct {v0, p0, v1}, Ld57/h;-><init>(Lcom/anthropic/claude/application/ClaudeApplication;B)V

    invoke-static {v0}, Lp51/j;->D(Lp69/b;)Lp51/p;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/application/ClaudeApplication;->CK:Lp51/p;

    new-instance v0, Ld57/h;

    const/4 v2, 0x4

    invoke-direct {v0, p0, v2}, Ld57/h;-><init>(Lcom/anthropic/claude/application/ClaudeApplication;B)V

    invoke-static {v0}, Lp51/j;->D(Lp69/b;)Lp51/p;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/application/ClaudeApplication;->CL:Lp51/p;

    new-instance v0, Ld57/h;

    const/4 v2, 0x5

    invoke-direct {v0, p0, v2}, Ld57/h;-><init>(Lcom/anthropic/claude/application/ClaudeApplication;B)V

    invoke-static {v1, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/application/ClaudeApplication;->CM:Lp51/h;

    new-instance v0, Ld57/h;

    const/4 v2, 0x6

    invoke-direct {v0, p0, v2}, Ld57/h;-><init>(Lcom/anthropic/claude/application/ClaudeApplication;B)V

    invoke-static {v1, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/application/ClaudeApplication;->CN:Lp51/h;

    return-void
.end method


# virtual methods
.method public final B()Lg56/b9;
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/application/ClaudeApplication;->CK:Lp51/p;

    invoke-virtual {p0}, Lp51/p;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg56/b9;

    return-object v0
.end method

.method public final C()V
    .locals 47

    .line 64
    const-string v30, "rust"

    const-string v31, "parser"

    const-string v32, "interface_font"

    const-string v33, "code_read_ahead"

    const-class v34, Lg62/c;

    const-class v35, Li36/dg;

    const-string v36, "telemetry_hold"

    const-string v37, "io_gate"

    const-string v38, "start_up_held"

    const-string v39, "launch_ahead"

    sget-object v40, Lj07/c1;->CF:Lj07/c1;

    const-class v10, Lg12/j;

    const-class v11, Lg12/b;

    const-string v16, "off"

    const-string v24, "own"

    const-string v14, "app_prefs"

    const-string v44, "on"

    .line 65
    sget-object v0, Li36/c5;->CK:Li36/c5;

    move-object/from16 v8, p0

    .line 66
    invoke-virtual {v8, v0}, Lcom/anthropic/claude/application/ClaudeApplication;->registerActivityLifecycleCallbacks(Landroid/app/Application$ActivityLifecycleCallbacks;)V

    .line 67
    invoke-static {}, Landroid/os/Looper;->myQueue()Landroid/os/MessageQueue;

    move-result-object v1

    invoke-virtual {v1, v0}, Landroid/os/MessageQueue;->addIdleHandler(Landroid/os/MessageQueue$IdleHandler;)V

    .line 68
    new-instance v3, Lc48/m;

    invoke-virtual/range {p0 .. p0}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    move-result-object v0

    iget v0, v0, Landroid/content/pm/ApplicationInfo;->flags:I

    and-int/lit8 v0, v0, 0x2

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    const/4 v1, 0x1

    :cond_0
    invoke-direct {v3, v1}, Lc48/m;-><init>(Z)V

    .line 69
    sput-object v3, Lg31/l;->B:Lc48/m;

    .line 70
    const-string v0, "app.onCreate/startupPrefs"

    .line 71
    invoke-static {v0}, Lg45/b9;->F(Ljava/lang/String;)V

    .line 72
    :try_start_0
    new-instance v9, Ld57/s;

    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/application/ClaudeApplication;->B()Lg56/b9;

    move-result-object v18

    move-object/from16 v0, v18

    invoke-direct {v9, v0}, Ld57/s;-><init>(Lg56/b9;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_d

    .line 73
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 74
    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/application/ClaudeApplication;->B()Lg56/b9;

    move-result-object v0

    sget-object v1, Lg56/f;->CF:Lg56/f;

    invoke-virtual {v0, v1}, Lg56/b9;->BB(Lg56/f;)Z

    move-result v41

    .line 75
    sget-boolean v0, Lj93/b;->B:Z

    invoke-virtual/range {p0 .. p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v15, 0x0

    .line 76
    invoke-virtual {v0, v14, v15}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 77
    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/application/ClaudeApplication;->B()Lg56/b9;

    move-result-object v1

    .line 78
    const-string v2, "interface_font_next_launch"

    .line 79
    invoke-interface {v0, v2, v15}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    const/4 v2, 0x0

    if-eqz v0, :cond_1

    .line 80
    invoke-static {v1}, Li3/b;->CP(Lg56/g;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_1

    const/4 v2, 0x1

    .line 81
    :cond_1
    sput-boolean v2, Lj93/b;->B:Z

    .line 82
    sget-object v0, Lj93/b;->C:Lp51/p;

    invoke-virtual {v0}, Lp51/p;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v42

    .line 83
    new-instance v3, Ld37/kd;

    invoke-virtual/range {p0 .. p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 84
    new-instance v1, Li58/q;

    .line 85
    invoke-virtual {v0, v14, v15}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 86
    invoke-direct {v1, v0}, Li58/q;-><init>(Landroid/content/SharedPreferences;)V

    .line 87
    invoke-direct {v3, v1}, Ld37/kd;-><init>(Li58/q;)V

    .line 88
    sget-object v4, Landroidx/lifecycle/ProcessLifecycleOwner;->CP:Landroidx/lifecycle/ProcessLifecycleOwner;

    .line 89
    iget-object v0, v4, Landroidx/lifecycle/ProcessLifecycleOwner;->CL:Lz9/b6;

    .line 90
    invoke-virtual {v3, v0}, Ld37/fq;->F(Lz9/x;)Z

    move-result v0

    if-eqz v0, :cond_2

    const-string v26, "new"

    goto :goto_0

    :cond_2
    const-string v26, "old"

    .line 91
    :goto_0
    new-instance v5, Ld37/j5;

    invoke-virtual/range {p0 .. p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 92
    new-instance v1, Li58/q;

    .line 93
    invoke-virtual {v0, v14, v15}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 94
    invoke-direct {v1, v0}, Li58/q;-><init>(Landroid/content/SharedPreferences;)V

    .line 95
    invoke-direct {v5, v1}, Ld37/j5;-><init>(Li58/q;)V

    .line 96
    iget-object v6, v4, Landroidx/lifecycle/ProcessLifecycleOwner;->CL:Lz9/b6;

    .line 97
    iget-object v7, v5, Ld37/j5;->CG:Ljava/util/ArrayList;

    .line 98
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 99
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    move-result v12

    const/4 v4, 0x0

    :cond_3
    :goto_1
    if-ge v4, v12, :cond_4

    invoke-virtual {v7, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    add-int/lit8 v4, v4, 0x1

    move-object v1, v0

    check-cast v1, Ld37/j4;

    .line 100
    invoke-virtual {v1, v6}, Ld37/fq;->F(Lz9/x;)Z

    move-result v1

    if-eqz v1, :cond_3

    .line 101
    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    .line 102
    :cond_4
    new-instance v0, Ljava/util/ArrayList;

    const/16 v1, 0xa

    invoke-static {v3, v1}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    move-result v1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 103
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v7

    const/4 v4, 0x0

    :goto_2
    if-ge v4, v7, :cond_5

    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    add-int/lit8 v4, v4, 0x1

    .line 104
    check-cast v1, Ld37/j4;

    .line 105
    iget-object v1, v1, Ld37/j4;->CK:Lg08/b;

    .line 106
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    .line 107
    :cond_5
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    const/4 v3, 0x0

    const/4 v13, 0x1

    if-nez v1, :cond_a

    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x1e

    if-lt v1, v2, :cond_a

    .line 108
    new-instance v4, Ljava/util/concurrent/FutureTask;

    new-instance v1, Ld37/j3;

    invoke-direct {v1, v5, v8, v15}, Ld37/j3;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-direct {v4, v1}, Ljava/util/concurrent/FutureTask;-><init>(Ljava/util/concurrent/Callable;)V

    const-string v1, "rust-last-crash"

    new-instance v2, Lb70/b4;

    const/4 v5, 0x7

    invoke-direct {v2, v4, v5}, Lb70/b4;-><init>(Ljava/lang/Object;B)V

    const/16 v5, 0x17

    invoke-static {v1, v2, v5}, Lm90/kq;->BJ(Ljava/lang/String;Lp69/b;I)Ln22/f;

    .line 109
    :try_start_1
    sget-object v5, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    const-wide/16 v1, 0x12c

    invoke-virtual {v4, v1, v2, v5}, Ljava/util/concurrent/FutureTask;->get(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Boolean;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_3

    :catchall_0
    move-exception v1

    .line 110
    new-instance v4, Lp51/l;

    invoke-direct {v4, v1}, Lp51/l;-><init>(Ljava/lang/Throwable;)V

    .line 111
    :goto_3
    invoke-static {v4}, Lp51/m;->B(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object v1

    if-nez v1, :cond_9

    check-cast v4, Ljava/lang/Boolean;

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_6

    const-string v25, "crashed"

    goto :goto_5

    .line 112
    :cond_6
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v7

    const/4 v4, 0x0

    :goto_4
    if-ge v4, v7, :cond_8

    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v5

    add-int/2addr v4, v13

    check-cast v5, Lg08/b;

    .line 113
    sget-object v1, Lg08/b;->CN:Lg08/b;

    if-ne v5, v1, :cond_7

    new-instance v1, Lb83/b;

    const/4 v2, 0x2

    invoke-direct {v1, v5, v2}, Lb83/b;-><init>(Ljava/lang/Object;B)V

    invoke-virtual {v6, v1}, Lz9/b6;->B(Lz9/b3;)V

    goto :goto_4

    .line 114
    :cond_7
    iput-boolean v13, v5, Lg08/b;->CG:Z

    goto :goto_4

    .line 115
    :cond_8
    const-string v1, ","

    new-instance v4, Ld3/dd;

    const/16 v2, 0x13

    invoke-direct {v4, v2}, Ld3/dd;-><init>(B)V

    const/4 v2, 0x0

    const/16 v5, 0x1e

    invoke-static/range {v0 .. v5}, Lp52/b2;->C9(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lp69/g;I)Ljava/lang/String;

    move-result-object v25

    goto :goto_5

    .line 116
    :cond_9
    const-string v25, "unknown"

    goto :goto_5

    .line 117
    :cond_a
    const-string v25, "none"

    .line 118
    :goto_5
    new-instance v43, Ld37/dc;

    invoke-virtual/range {p0 .. p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 119
    new-instance v19, Li58/q;

    .line 120
    invoke-virtual {v0, v14, v15}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v17

    invoke-virtual/range {v17 .. v17}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-object/from16 v0, v17

    move-object/from16 v1, v19

    .line 121
    invoke-direct {v1, v0}, Li58/q;-><init>(Landroid/content/SharedPreferences;)V

    .line 122
    new-instance v0, Lb70/b6;

    sget-object v12, Li36/z;->B:Li36/z;

    const-string v4, ""

    const-string v5, "33751804d2b6"

    move-object v2, v12

    const/4 v1, 0x2

    const/4 v6, 0x0

    const/16 v7, 0x11

    .line 123
    invoke-direct/range {v0 .. v7}, Lb70/b6;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    move-object/from16 v1, v19

    move-object/from16 v7, v43

    .line 124
    invoke-direct {v7, v1, v0}, Ld37/dc;-><init>(Li58/q;Lp69/j;)V

    .line 125
    sget-object v19, Landroidx/lifecycle/ProcessLifecycleOwner;->CP:Landroidx/lifecycle/ProcessLifecycleOwner;

    move-object/from16 v0, v19

    .line 126
    iget-object v3, v0, Landroidx/lifecycle/ProcessLifecycleOwner;->CL:Lz9/b6;

    .line 127
    sput-boolean v15, Ld37/gm;->G:Z

    .line 128
    invoke-virtual {v7, v3}, Ld37/fq;->F(Lz9/x;)Z

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_b

    const-string v0, "compiled_art_answered"

    move-object/from16 v2, v17

    .line 129
    invoke-interface {v2, v0, v15}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    if-eqz v0, :cond_b

    const/4 v1, 0x1

    .line 130
    :cond_b
    iput-boolean v1, v7, Ld37/dc;->CM:Z

    if-eqz v1, :cond_c

    .line 131
    invoke-virtual {v3, v7}, Lz9/b6;->B(Lz9/b3;)V

    .line 132
    :cond_c
    invoke-virtual {v8, v14, v15}, Lcom/anthropic/claude/application/ClaudeApplication;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v0

    const-string v1, "session_load_in_on_create_next_launch"

    invoke-interface {v0, v1, v15}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v27

    if-eqz v27, :cond_d

    .line 133
    const-string v0, "launch-ahead"

    new-instance v1, Ld57/h;

    invoke-direct {v1, v8, v13}, Ld57/h;-><init>(Lcom/anthropic/claude/application/ClaudeApplication;B)V

    const/16 v2, 0x17

    invoke-static {v0, v1, v2}, Lm90/kq;->BJ(Ljava/lang/String;Lp69/b;I)Ln22/f;

    .line 134
    :cond_d
    invoke-virtual/range {p0 .. p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 135
    new-instance v28, Li58/q;

    .line 136
    invoke-virtual {v0, v14, v15}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-object/from16 v2, v28

    .line 137
    invoke-direct {v2, v3}, Li58/q;-><init>(Landroid/content/SharedPreferences;)V

    .line 138
    const-string v0, "io_gate_places_next_launch"

    .line 139
    invoke-interface {v3, v0, v15}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v0

    .line 140
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    const/4 v6, 0x2

    if-gt v6, v0, :cond_e

    const/16 v1, 0x9

    if-ge v0, v1, :cond_e

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1c

    if-ge v0, v1, :cond_f

    :cond_e
    const/4 v4, 0x0

    :cond_f
    if-eqz v4, :cond_11

    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    move-result v5

    .line 141
    new-instance v4, Ld38/f5;

    .line 142
    sget-object v0, Lg12/f;->C:Ld38/f5;

    if-nez v0, :cond_10

    sget-object v0, Lp90/bm;->B:Lp98/f;

    .line 143
    sget-object v0, Lp98/d;->CG:Lp98/d;

    .line 144
    :cond_10
    new-instance v1, Ld57/j;

    invoke-direct {v1, v2, v15}, Ld57/j;-><init>(Li58/q;B)V

    invoke-direct {v4, v0, v5, v1}, Ld38/f5;-><init>(Lp90/b4;ILd57/j;)V

    .line 145
    sput-object v4, Lg12/f;->C:Ld38/f5;

    .line 146
    sput-object v4, Ld57/c;->F:Ld38/f5;

    .line 147
    :cond_11
    const-string v0, "telemetry_awaits_first_screen_next_launch"

    .line 148
    invoke-interface {v3, v0, v15}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    const/16 v45, 0x0

    if-eqz v0, :cond_12

    .line 149
    new-instance v45, Ld54/z9;

    move-object/from16 v0, v45

    .line 150
    invoke-direct {v0, v13}, Ld54/z9;-><init>(B)V

    .line 151
    sput-object v45, Ld54/z9;->CH:Ld54/z9;

    .line 152
    :cond_12
    iget-object v0, v8, Lcom/anthropic/claude/application/ClaudeApplication;->CM:Lp51/h;

    invoke-interface {v0}, Lp51/h;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp51/k;

    .line 153
    iget-object v14, v0, Lp51/k;->CF:Ljava/lang/Object;

    .line 154
    check-cast v14, Ld41/b;

    .line 155
    iget-object v0, v0, Lp51/k;->CG:Ljava/lang/Object;

    move-object/from16 v46, v0

    .line 156
    check-cast v46, Ljava/lang/Boolean;

    invoke-virtual/range {v46 .. v46}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v20

    .line 157
    new-instance v0, Li36/dk;

    .line 158
    sget-object v1, Lg59/bd;->K:Lg59/bd;

    .line 159
    invoke-direct {v0, v1}, Li36/dk;-><init>(Lg59/bd;)V

    invoke-virtual {v8, v0}, Lcom/anthropic/claude/application/ClaudeApplication;->registerActivityLifecycleCallbacks(Landroid/app/Application$ActivityLifecycleCallbacks;)V

    .line 160
    invoke-static {}, Lp90/b9;->G()Lp90/c8;

    move-result-object v29

    .line 161
    const-string v0, "app.onCreate/sentryInit"

    .line 162
    invoke-static {v0}, Lg45/b9;->F(Ljava/lang/String;)V

    .line 163
    :try_start_2
    iget-object v3, v9, Ld57/s;->CF:Lf75/q;

    if-eqz v3, :cond_14

    .line 164
    invoke-virtual/range {p0 .. p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 165
    sget-object v1, Lj07/cf;->B:Ljava/util/Set;

    .line 166
    sget-object v1, Ld57/s;->CH:Lf75/q;

    if-eqz v1, :cond_13

    .line 167
    invoke-virtual {v1}, Lf75/q;->B3()Ljava/util/Map;

    move-result-object v4

    .line 168
    iget-object v1, v3, Lf75/q;->CG:Ljava/lang/Object;

    check-cast v1, Lj07/cj;

    move-object/from16 v2, v29

    .line 169
    invoke-virtual {v3, v2}, Lf75/q;->Q(Lp90/c8;)Ljava/util/ArrayList;

    move-result-object v2

    .line 170
    iput-object v2, v1, Lj07/cj;->CF:Ljava/util/List;

    .line 171
    iget-object v5, v3, Lf75/q;->CH:Ljava/lang/Object;

    check-cast v5, Lj07/ck;

    .line 172
    iget-object v1, v3, Lf75/q;->CF:Ljava/lang/Object;

    check-cast v1, Lj07/br;

    .line 173
    iget-object v2, v1, Lj07/br;->J:Lj07/bp;

    .line 174
    new-instance v17, Lj07/b1;

    .line 175
    invoke-direct/range {v17 .. v17}, Ljava/lang/Object;-><init>()V

    .line 176
    new-array v1, v6, [Lio/sentry/hs;

    aput-object v2, v1, v15

    aput-object v17, v1, v13

    invoke-static {v1}, Lp52/v;->T([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    .line 177
    iput-object v1, v5, Lj07/ck;->CF:Ljava/util/List;

    .line 178
    iget-object v1, v3, Lf75/q;->CG:Ljava/lang/Object;

    check-cast v1, Lj07/cj;

    .line 179
    iget-object v2, v3, Lf75/q;->CH:Ljava/lang/Object;

    check-cast v2, Lj07/ck;

    .line 180
    iget-object v3, v3, Lf75/q;->CF:Ljava/lang/Object;

    check-cast v3, Lj07/br;

    const/4 v5, 0x1

    .line 181
    invoke-static/range {v0 .. v5}, Lj07/c1;->B(Landroid/content/Context;Lj07/cj;Lj07/ck;Lj07/br;Ljava/util/Map;Z)V

    .line 182
    invoke-static {}, Lio/sentry/g7;->G()Lio/sentry/c9;

    move-result-object v0

    invoke-interface {v0}, Lio/sentry/c9;->N()Lio/sentry/SentryOptions;

    move-result-object v3

    .line 183
    sget-object v0, Ld57/q;->B:Ld57/q;

    invoke-static {v0}, Lp52/v;->S(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-virtual {v3, v0}, Lio/sentry/SentryOptions;->setGestureTargetLocators(Ljava/util/List;)V

    .line 184
    invoke-virtual {v3, v15}, Lio/sentry/SentryOptions;->setEnableUserInteractionBreadcrumbs(Z)V

    goto :goto_6

    .line 185
    :cond_13
    invoke-static/range {v24 .. v24}, Lp70/q;->M(Ljava/lang/String;)V

    throw v15

    .line 186
    :cond_14
    :goto_6
    sget-object v0, Ld57/s;->CH:Lf75/q;

    if-eqz v0, :cond_35

    .line 187
    invoke-virtual {v0}, Lf75/q;->B3()Ljava/util/Map;

    move-result-object v3

    new-instance v0, Lb70/b6;

    invoke-direct {v0}, Lb70/b6;-><init>()V

    new-instance v1, Ld57/p;

    invoke-direct {v1, v0}, Ld57/p;-><init>(Lb70/b6;)V

    invoke-interface {v3, v1}, Ljava/util/Map;->forEach(Ljava/util/function/BiConsumer;)V

    .line 188
    sget-object v0, Ld57/s;->CH:Lf75/q;

    if-eqz v0, :cond_34

    .line 189
    iget-object v1, v9, Ld57/s;->CG:Lj07/q;

    move-object/from16 v2, v18

    .line 190
    invoke-virtual {v0, v8, v2, v1}, Lf75/q;->M(Landroid/app/Application;Lg56/b9;Lj07/q;)V

    .line 191
    sget-object v0, Lj07/c4;->C:Li42/b0;

    if-eqz v0, :cond_15

    .line 192
    sget-object v0, Ld57/r;->CF:Ld57/r;

    move-object/from16 v1, v29

    invoke-virtual {v1, v0}, Lp90/cm;->BM(Lp69/g;)Lp90/bp;

    .line 193
    :cond_15
    sget-object v0, Lj07/c5;->B:Lj07/c5;

    .line 194
    iget-object v0, v14, Ld41/b;->CF:Ljava/lang/String;

    .line 195
    const-string v1, "color_set"

    invoke-virtual {v12, v1, v0}, Li36/z;->L(Ljava/lang/String;Ljava/lang/String;)V

    .line 196
    const-string v0, "refreshed_colors"

    invoke-static/range {v20 .. v20}, Ljava/lang/String;->valueOf(Z)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v12, v0, v1}, Li36/z;->L(Ljava/lang/String;Ljava/lang/String;)V

    move-object/from16 v0, v44

    if-nez v27, :cond_16

    move-object/from16 v0, v16

    :cond_16
    move-object/from16 v1, v39

    .line 197
    invoke-virtual {v12, v1, v0}, Li36/z;->L(Ljava/lang/String;Ljava/lang/String;)V

    .line 198
    const-string v3, "push_first"

    .line 199
    iget-object v0, v8, Lcom/anthropic/claude/application/ClaudeApplication;->CJ:Lp51/h;

    invoke-interface {v0}, Lp51/h;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    move-object/from16 v1, v44

    if-nez v0, :cond_17

    move-object/from16 v1, v16

    .line 200
    :cond_17
    invoke-virtual {v12, v3, v1}, Li36/z;->L(Ljava/lang/String;Ljava/lang/String;)V

    .line 201
    sget-boolean v0, Ld57/c;->G:Z

    move-object/from16 v6, v44

    if-eqz v0, :cond_18

    move-object/from16 v0, v38

    .line 202
    invoke-virtual {v12, v0, v6}, Li36/z;->L(Ljava/lang/String;Ljava/lang/String;)V

    .line 203
    :cond_18
    sget-object v0, Ld57/c;->F:Ld38/f5;

    move-object v1, v6

    if-nez v0, :cond_19

    move-object/from16 v1, v16

    :cond_19
    move-object/from16 v0, v37

    .line 204
    invoke-virtual {v12, v0, v1}, Li36/z;->L(Ljava/lang/String;Ljava/lang/String;)V

    if-eqz v45, :cond_1a

    move-object/from16 v16, v44

    :cond_1a
    move-object/from16 v0, v16

    move-object/from16 v1, v36

    .line 205
    invoke-virtual {v12, v1, v0}, Li36/z;->L(Ljava/lang/String;Ljava/lang/String;)V

    .line 206
    invoke-virtual/range {p0 .. p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 207
    new-instance v3, Lc66/d;

    invoke-direct {v3, v0, v13}, Lc66/d;-><init>(Ljava/lang/Object;B)V

    .line 208
    iget-object v0, v9, Ld57/s;->CF:Lf75/q;

    if-eqz v0, :cond_1b

    .line 209
    invoke-static {}, Lio/sentry/g7;->G()Lio/sentry/c9;

    move-result-object v0

    invoke-interface {v0}, Lio/sentry/c9;->N()Lio/sentry/SentryOptions;

    move-result-object v16

    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 210
    invoke-virtual/range {v16 .. v16}, Lio/sentry/SentryOptions;->getExecutorService()Lio/sentry/cf;

    move-result-object v0

    invoke-interface {v0, v3}, Lio/sentry/cf;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    .line 211
    invoke-virtual/range {v16 .. v16}, Lio/sentry/SentryOptions;->getTimerExecutorService()Lio/sentry/cf;

    move-result-object v0

    sget-object v1, Ld57/n;->CF:Ld57/n;

    invoke-interface {v0, v1}, Lio/sentry/cf;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    goto :goto_7

    .line 212
    :cond_1b
    sget-object v0, Ld57/s;->CH:Lf75/q;

    if-eqz v0, :cond_33

    .line 213
    invoke-virtual {v0, v3}, Lf75/q;->BP(Ljava/lang/Runnable;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_c

    .line 214
    :goto_7
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 215
    new-instance v18, Lc66/f;

    invoke-direct/range {v18 .. v18}, Lc66/f;-><init>()V

    .line 216
    const-string v0, "app.onCreate/contextInstalls"

    .line 217
    invoke-static {v0}, Lg45/b9;->F(Ljava/lang/String;)V

    .line 218
    :try_start_3
    invoke-virtual/range {p0 .. p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v16

    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 219
    sget-object v0, Lf89/t;->B:Landroid/content/Context;

    if-nez v0, :cond_32

    .line 220
    sput-object v16, Lf89/t;->B:Landroid/content/Context;

    .line 221
    invoke-virtual/range {p0 .. p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    if-eqz v0, :cond_31

    sput-object v0, Lg35/d;->C:Landroid/content/Context;

    .line 222
    sput-object v15, Lg35/d;->D:Landroid/content/res/Resources;

    .line 223
    sget-object v0, Lg30/r;->CF:Lg30/r;

    move-object/from16 v0, v19

    .line 224
    iget-object v3, v0, Landroidx/lifecycle/ProcessLifecycleOwner;->CL:Lz9/b6;

    .line 225
    new-instance v16, Ld54/b32;

    .line 226
    const-string v20, ""

    const-string v21, "dcf09047c0ef"

    const/16 v17, 0x1

    const/16 v19, 0x0

    const/16 v22, 0x0

    const/16 v23, 0xb

    .line 227
    invoke-direct/range {v16 .. v23}, Ld54/b32;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    move-object/from16 v0, v16

    .line 228
    invoke-static {v8, v3, v0}, Lg30/r;->C(Lcom/anthropic/claude/application/ClaudeApplication;Lz9/x;Ld54/b32;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_b

    .line 229
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 230
    const-string v0, "app.onCreate/startDi"

    .line 231
    invoke-static {v0}, Lg45/b9;->F(Ljava/lang/String;)V

    .line 232
    :try_start_4
    new-instance v0, Ld57/f;

    invoke-direct {v0, v8, v15}, Ld57/f;-><init>(Lcom/anthropic/claude/application/ClaudeApplication;B)V

    invoke-static {v0}, Lg16/c;->L(Ld57/f;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_a

    .line 233
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 234
    const-string v0, "app.onCreate/earlySingletons"

    .line 235
    invoke-static {v0}, Lg45/b9;->F(Ljava/lang/String;)V

    .line 236
    :try_start_5
    invoke-static {}, Lg16/p;->J()Lg16/m;

    move-result-object v0

    invoke-virtual {v0}, Lg16/m;->J()Lg16/b2;

    move-result-object v0

    .line 237
    const-class v1, Ld57/b3;

    .line 238
    invoke-virtual {v0, v1, v15}, Lg16/b2;->G(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ld57/b3;

    .line 239
    invoke-static {}, Lg16/p;->J()Lg16/m;

    move-result-object v0

    invoke-virtual {v0}, Lg16/m;->J()Lg16/b2;

    move-result-object v0

    .line 240
    const-class v1, Lk64/n;

    .line 241
    invoke-virtual {v0, v1, v15}, Lg16/b2;->G(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lk64/n;

    .line 242
    invoke-static {}, Lg16/p;->J()Lg16/m;

    move-result-object v0

    invoke-virtual {v0}, Lg16/m;->J()Lg16/b2;

    move-result-object v0

    .line 243
    const-class v1, Li36/cx;

    .line 244
    invoke-virtual {v0, v1, v15}, Lg16/b2;->G(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Li36/cx;

    .line 245
    invoke-static {}, Lg16/p;->J()Lg16/m;

    move-result-object v0

    invoke-virtual {v0}, Lg16/m;->J()Lg16/b2;

    move-result-object v0

    move-object/from16 v1, v35

    .line 246
    invoke-virtual {v0, v1, v15}, Lg16/b2;->G(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Li36/dg;

    .line 247
    invoke-virtual {v0}, Li36/dg;->B()Ljava/lang/String;

    move-result-object v0

    .line 248
    const-string v1, "event_job"

    invoke-virtual {v12, v1, v0}, Li36/z;->L(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_9

    .line 249
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 250
    const-string v0, "app.onCreate/telemetryInit"

    .line 251
    invoke-static {v0}, Lg45/b9;->F(Ljava/lang/String;)V

    .line 252
    :try_start_6
    invoke-static {}, Lg16/p;->J()Lg16/m;

    move-result-object v0

    .line 253
    invoke-virtual {v0}, Lg16/m;->J()Lg16/b2;

    move-result-object v0

    .line 254
    const-class v1, Lg59/b6;

    .line 255
    invoke-virtual {v0, v1}, Lg16/b2;->H(Ljava/lang/Class;)Ljava/util/List;

    move-result-object v3

    .line 256
    invoke-static {}, Lg16/p;->J()Lg16/m;

    move-result-object v0

    invoke-virtual {v0}, Lg16/m;->J()Lg16/b2;

    move-result-object v0

    move-object/from16 v1, v34

    .line 257
    invoke-virtual {v0, v1, v15}, Lg16/b2;->G(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg62/c;

    .line 258
    invoke-static {v3, v0}, Li36/bj;->S(Ljava/util/List;Lg62/c;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_8

    .line 259
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 260
    new-instance v0, Li36/l;

    .line 261
    sget-object v1, Lg59/bd;->J:Lg59/bd;

    .line 262
    invoke-direct {v0, v1}, Li36/l;-><init>(Lg59/bd;)V

    invoke-virtual {v8, v0}, Lcom/anthropic/claude/application/ClaudeApplication;->registerActivityLifecycleCallbacks(Landroid/app/Application$ActivityLifecycleCallbacks;)V

    .line 263
    const-string v0, "app.onCreate/processStartSteps"

    .line 264
    invoke-static {v0}, Lg45/b9;->F(Ljava/lang/String;)V

    .line 265
    :try_start_7
    invoke-static {}, Lg16/p;->J()Lg16/m;

    move-result-object v0

    .line 266
    invoke-virtual {v0}, Lg16/m;->J()Lg16/b2;

    move-result-object v0

    .line 267
    const-class v1, Lg48/m;

    .line 268
    invoke-virtual {v0, v1}, Lg16/b2;->H(Ljava/lang/Class;)Ljava/util/List;

    move-result-object v0

    .line 269
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v16

    :goto_8
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1c

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg48/m;

    .line 270
    invoke-interface {v0}, Lg48/m;->B()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_7

    goto :goto_8

    .line 271
    :cond_1c
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 272
    invoke-static {}, Lg16/p;->J()Lg16/m;

    move-result-object v0

    invoke-virtual {v0}, Lg16/m;->J()Lg16/b2;

    move-result-object v0

    .line 273
    invoke-virtual {v0, v11, v15}, Lg16/b2;->G(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lg12/b;

    .line 274
    invoke-static {v10, v15}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    .line 275
    check-cast v0, Lg12/j;

    .line 276
    invoke-interface {v0}, Lg12/j;->C()Lp90/b4;

    move-result-object v0

    new-instance v1, Ld38/bg;

    invoke-direct {v1, v8, v15, v13}, Ld38/bg;-><init>(Ljava/lang/Object;Lp58/f;B)V

    const/4 v12, 0x2

    .line 277
    invoke-static {v3, v0, v15, v1, v12}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    if-eqz v27, :cond_1d

    .line 278
    invoke-static {v11, v15}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v3

    .line 279
    check-cast v3, Lg12/b;

    .line 280
    invoke-static {v10, v15}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    .line 281
    check-cast v0, Lg12/j;

    .line 282
    invoke-interface {v0}, Lg12/j;->C()Lp90/b4;

    move-result-object v0

    .line 283
    sget-object v4, Ld58/r;->B:Lc26/b6;

    .line 284
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 285
    invoke-static {v0, v4}, Lm90/jk;->C9(Lp58/k;Lp58/k;)Lp58/k;

    move-result-object v0

    .line 286
    new-instance v1, Ld49/g;

    .line 287
    invoke-direct {v1, v12, v12, v15}, Ld49/g;-><init>(BILp58/f;)V

    .line 288
    invoke-static {v3, v0, v15, v1, v12}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    .line 289
    invoke-static {}, Lg16/p;->J()Lg16/m;

    move-result-object v0

    invoke-virtual {v0}, Lg16/m;->J()Lg16/b2;

    move-result-object v0

    .line 290
    invoke-virtual {v0, v11, v15}, Lg16/b2;->G(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lg12/b;

    .line 291
    invoke-static {}, Lg16/p;->J()Lg16/m;

    move-result-object v5

    .line 292
    invoke-static {v10, v15}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    .line 293
    check-cast v0, Lg12/j;

    .line 294
    invoke-interface {v0}, Lg12/j;->C()Lp90/b4;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 295
    invoke-static {v1, v4}, Lm90/jk;->C9(Lp58/k;Lp58/k;)Lp58/k;

    move-result-object v1

    .line 296
    new-instance v2, Lc63/g;

    const/16 v4, 0x14

    invoke-direct {v2, v5, v0, v15, v4}, Lc63/g;-><init>(Ljava/lang/Object;Ljava/lang/Object;Lp58/f;B)V

    .line 297
    invoke-static {v3, v1, v15, v2, v12}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    .line 298
    :cond_1d
    invoke-static {v11, v15}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v3

    .line 299
    check-cast v3, Lg12/b;

    .line 300
    invoke-static {}, Lg16/p;->J()Lg16/m;

    move-result-object v4

    .line 301
    invoke-static {v10, v15}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    .line 302
    check-cast v0, Lg12/j;

    .line 303
    sget-object v1, Lp74/f;->CG:Lp74/b;

    const/16 v2, 0x64

    .line 304
    invoke-virtual {v1, v2}, Lp74/b;->K(I)I

    move-result v1

    if-nez v1, :cond_1e

    .line 305
    invoke-interface {v0}, Lg12/j;->C()Lp90/b4;

    move-result-object v0

    .line 306
    invoke-virtual {v0, v13, v15}, Lp90/b4;->FJ(ILjava/lang/String;)Lp90/b4;

    move-result-object v0

    .line 307
    sget-object v1, Ld58/r;->B:Lc26/b6;

    .line 308
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 309
    invoke-static {v0, v1}, Lm90/jk;->C9(Lp58/k;Lp58/k;)Lp58/k;

    move-result-object v0

    .line 310
    new-instance v1, Ld58/b1;

    invoke-direct {v1, v4, v15}, Ld58/b1;-><init>(Lg16/m;Lp58/f;)V

    .line 311
    invoke-static {v3, v0, v15, v1, v12}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    .line 312
    :cond_1e
    const-string v0, "app.onCreate/sharedFileGrants"

    .line 313
    invoke-static {v0}, Lg45/b9;->F(Ljava/lang/String;)V

    .line 314
    :try_start_8
    invoke-static {}, Lg16/p;->J()Lg16/m;

    move-result-object v0

    invoke-virtual {v0}, Lg16/m;->J()Lg16/b2;

    move-result-object v0

    .line 315
    const-class v1, Lj63/cd;

    .line 316
    invoke-virtual {v0, v1, v15}, Lg16/b2;->G(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj63/cd;
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_6

    .line 317
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 318
    const-string v0, "app.onCreate/lifecycleCallbacks"

    .line 319
    invoke-static {v0}, Lg45/b9;->F(Ljava/lang/String;)V

    .line 320
    :try_start_9
    invoke-static {}, Lg16/p;->J()Lg16/m;

    move-result-object v0

    invoke-static {v8, v0}, Lj70/l;->D(Lcom/anthropic/claude/application/ClaudeApplication;Lg16/m;)V

    .line 321
    invoke-static {}, Lg16/p;->J()Lg16/m;

    move-result-object v0

    invoke-virtual {v0}, Lg16/m;->J()Lg16/b2;

    move-result-object v0

    .line 322
    const-class v1, Lg29/d;

    .line 323
    invoke-virtual {v0, v1, v15}, Lg16/b2;->G(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg29/d;

    .line 324
    iput-object v0, v8, Lcom/anthropic/claude/application/ClaudeApplication;->CF:Lg29/d;
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_5

    .line 325
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 326
    const-string v0, "app.onCreate/sentryCallbacks"

    .line 327
    invoke-static {v0}, Lg45/b9;->F(Ljava/lang/String;)V

    .line 328
    :try_start_a
    sget-object v3, Ld57/s;->CH:Lf75/q;

    if-eqz v3, :cond_30

    .line 329
    new-instance v0, Ld57/k;

    const/4 v1, 0x3

    invoke-direct {v0, v9, v1}, Ld57/k;-><init>(Lg16/p;B)V

    invoke-static {v13, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v4

    new-instance v0, Ld57/k;

    const/4 v1, 0x4

    invoke-direct {v0, v9, v1}, Ld57/k;-><init>(Lg16/p;B)V

    invoke-static {v13, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v5

    new-instance v0, Ld57/k;

    const/4 v1, 0x5

    invoke-direct {v0, v9, v1}, Ld57/k;-><init>(Lg16/p;B)V

    invoke-static {v13, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    .line 330
    invoke-virtual {v3, v4, v5, v0}, Lf75/q;->B6(Lp51/h;Lp51/h;Lp51/h;)V

    .line 331
    sget-object v3, Ld57/s;->CH:Lf75/q;

    if-eqz v3, :cond_2f

    .line 332
    new-instance v0, Ld57/k;

    const/4 v1, 0x6

    invoke-direct {v0, v9, v1}, Ld57/k;-><init>(Lg16/p;B)V

    invoke-static {v13, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v5
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_4

    .line 333
    :try_start_b
    iget-object v0, v3, Lf75/q;->CG:Ljava/lang/Object;

    check-cast v0, Li38/c;

    if-eqz v0, :cond_1f

    invoke-virtual {v0}, Li38/c;->K()Li38/n;

    move-result-object v3

    if-eqz v3, :cond_1f

    .line 334
    iget-object v4, v3, Li38/n;->K:Ljava/util/ArrayList;

    monitor-enter v4
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_2

    :try_start_c
    iput-object v5, v3, Li38/n;->J:Lp51/h;
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_1

    :try_start_d
    monitor-exit v4

    .line 335
    iget-object v0, v3, Li38/n;->T:Ljava/lang/Throwable;

    if-eqz v0, :cond_1f

    invoke-virtual {v3, v0}, Li38/n;->F(Ljava/lang/Throwable;)V

    goto :goto_9

    :catchall_1
    move-exception v0

    .line 336
    monitor-exit v4

    throw v0
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_2

    .line 337
    :catchall_2
    :cond_1f
    :goto_9
    :try_start_e
    iget-object v3, v9, Ld57/s;->CF:Lf75/q;

    if-eqz v3, :cond_20

    .line 338
    iget-object v4, v3, Lf75/q;->CG:Ljava/lang/Object;

    check-cast v4, Lj07/cj;

    .line 339
    iget-object v5, v3, Lf75/q;->CH:Ljava/lang/Object;

    check-cast v5, Lj07/ck;

    .line 340
    iget-object v0, v3, Lf75/q;->CF:Ljava/lang/Object;

    check-cast v0, Lj07/br;

    move-object/from16 v1, v40

    .line 341
    invoke-virtual {v1, v4, v5, v0}, Lj07/c1;->C(Lj07/cj;Lj07/ck;Lj07/br;)V

    goto :goto_a

    .line 342
    :cond_20
    iget-object v4, v9, Ld57/s;->CG:Lj07/q;

    .line 343
    invoke-static {}, Lg16/p;->J()Lg16/m;

    move-result-object v0

    invoke-virtual {v0}, Lg16/m;->J()Lg16/b2;

    move-result-object v0

    .line 344
    const-class v1, Lc68/cl;

    .line 345
    invoke-virtual {v0, v1, v15}, Lg16/b2;->G(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lc68/cl;

    .line 346
    invoke-static {}, Lg16/p;->J()Lg16/m;

    move-result-object v0

    invoke-virtual {v0}, Lg16/m;->J()Lg16/b2;

    move-result-object v0

    .line 347
    const-class v1, Lg56/b0;

    .line 348
    invoke-virtual {v0, v1, v15}, Lg16/b2;->G(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg56/b0;

    .line 349
    invoke-virtual {v4, v3, v0}, Lj07/q;->B(Lc68/cl;Lg56/b0;)V
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_4

    .line 350
    :goto_a
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 351
    sget-object v0, Lg59/b1;->B:Lg59/b1;

    const-string v0, "event_job"

    move-object/from16 v1, v35

    .line 352
    invoke-static {v1, v15}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v1

    .line 353
    check-cast v1, Li36/dg;

    .line 354
    invoke-virtual {v1}, Li36/dg;->B()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v0}, Lg59/b1;->B(Ljava/lang/Object;Ljava/lang/String;)V

    .line 355
    sget-object v0, Ld41/b;->CJ:Ld41/b;

    if-ne v14, v0, :cond_21

    .line 356
    sget-object v19, Lg59/z;->CH:Lg59/z;

    const-string v20, "A color was read before ClaudeApplication chose the color set, so this process draws the first set although the second was asked for. This stack trace does not show that read: look for it in what runs before chooseColorSetAtStartUp."

    new-array v0, v15, [Lg59/b2;

    move-object/from16 v21, v0

    const/16 v23, 0x0

    const/16 v24, 0x18

    invoke-static/range {v19 .. v24}, Lg59/b1;->K(Lg59/z;Ljava/lang/String;[Lg59/b2;Ljava/lang/Enum;Ljava/util/List;I)V

    .line 357
    :cond_21
    const-string v0, "color_set"

    .line 358
    iget-object v1, v14, Ld41/b;->CF:Ljava/lang/String;

    .line 359
    invoke-static {v1, v0}, Lg59/b1;->B(Ljava/lang/Object;Ljava/lang/String;)V

    .line 360
    const-string v0, "refreshed_colors"

    move-object/from16 v1, v46

    invoke-static {v1, v0}, Lg59/b1;->B(Ljava/lang/Object;Ljava/lang/String;)V

    .line 361
    iget-object v0, v8, Lcom/anthropic/claude/application/ClaudeApplication;->CG:Ld38/dd;

    if-eqz v0, :cond_2e

    .line 362
    iget-object v0, v0, Ld38/dd;->CH:Ljava/lang/String;

    if-eqz v0, :cond_22

    move-object/from16 v2, v33

    .line 363
    invoke-static {v0, v2}, Lg59/b1;->B(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v1, Li36/z;->B:Li36/z;

    invoke-virtual {v1, v2, v0}, Li36/z;->L(Ljava/lang/String;Ljava/lang/String;)V

    :cond_22
    if-eqz v42, :cond_23

    move-object/from16 v1, v32

    .line 364
    invoke-static {v6, v1}, Lg59/b1;->B(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Li36/z;->B:Li36/z;

    invoke-virtual {v0, v1, v6}, Li36/z;->L(Ljava/lang/String;Ljava/lang/String;)V

    :cond_23
    move-object/from16 v0, v26

    move-object/from16 v1, v31

    .line 365
    invoke-static {v0, v1}, Lg59/b1;->B(Ljava/lang/Object;Ljava/lang/String;)V

    .line 366
    sget-object v3, Li36/z;->B:Li36/z;

    invoke-virtual {v3, v1, v0}, Li36/z;->L(Ljava/lang/String;Ljava/lang/String;)V

    move-object/from16 v0, v25

    move-object/from16 v1, v30

    .line 367
    invoke-static {v0, v1}, Lg59/b1;->B(Ljava/lang/Object;Ljava/lang/String;)V

    .line 368
    invoke-virtual {v3, v1, v0}, Li36/z;->L(Ljava/lang/String;Ljava/lang/String;)V

    .line 369
    sget-boolean v0, Lf93/h;->B:Z

    if-eqz v0, :cond_24

    .line 370
    const-string v0, "compiled"

    goto :goto_b

    .line 371
    :cond_24
    iget-boolean v0, v7, Ld37/dc;->CM:Z

    if-eqz v0, :cond_25

    const-string v0, "control"

    goto :goto_b

    .line 372
    :cond_25
    const-string v0, "old"

    .line 373
    :goto_b
    const-string v1, "art"

    invoke-static {v0, v1}, Lg59/b1;->B(Ljava/lang/Object;Ljava/lang/String;)V

    .line 374
    iget-object v2, v7, Ld37/dc;->CL:Lp69/j;

    invoke-interface {v2, v1, v0}, Lp69/j;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 375
    sget-object v0, Lk78/g;->F:Lc70/w8;

    if-eqz v0, :cond_26

    .line 376
    const-string v1, "voice_library"

    .line 377
    iget-object v0, v0, Lc70/w8;->CF:Ljava/lang/String;

    .line 378
    invoke-virtual {v3, v1, v0}, Li36/z;->L(Ljava/lang/String;Ljava/lang/String;)V

    :cond_26
    if-eqz v27, :cond_27

    move-object/from16 v0, v39

    .line 379
    invoke-static {v6, v0}, Lg59/b1;->B(Ljava/lang/Object;Ljava/lang/String;)V

    .line 380
    :cond_27
    sget-boolean v0, Ld57/c;->G:Z

    if-eqz v0, :cond_28

    move-object/from16 v0, v38

    .line 381
    invoke-static {v6, v0}, Lg59/b1;->B(Ljava/lang/Object;Ljava/lang/String;)V

    :cond_28
    if-eqz v45, :cond_29

    move-object/from16 v0, v36

    .line 382
    invoke-static {v6, v0}, Lg59/b1;->B(Ljava/lang/Object;Ljava/lang/String;)V

    .line 383
    :cond_29
    sget-object v3, Ld57/c;->F:Ld38/f5;

    if-eqz v3, :cond_2a

    move-object/from16 v0, v37

    .line 384
    invoke-static {v6, v0}, Lg59/b1;->B(Ljava/lang/Object;Ljava/lang/String;)V

    .line 385
    invoke-static {}, Lg16/p;->J()Lg16/m;

    move-result-object v0

    invoke-virtual {v0}, Lg16/m;->J()Lg16/b2;

    move-result-object v0

    .line 386
    invoke-virtual {v0, v11, v15}, Lg16/b2;->G(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lg12/b;

    .line 387
    invoke-static {v10, v15}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    .line 388
    check-cast v0, Lg12/j;

    .line 389
    invoke-interface {v0}, Lg12/j;->getDefault()Lp90/b4;

    move-result-object v0

    new-instance v1, Lc62/bb;

    const/16 v2, 0x1a

    invoke-direct {v1, v3, v15, v2}, Lc62/bb;-><init>(Ljava/lang/Object;Lp58/f;B)V

    .line 390
    invoke-static {v4, v0, v15, v1, v12}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    .line 391
    :cond_2a
    new-instance v0, Ld57/b2;

    .line 392
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 393
    invoke-virtual {v8, v0}, Lcom/anthropic/claude/application/ClaudeApplication;->registerActivityLifecycleCallbacks(Landroid/app/Application$ActivityLifecycleCallbacks;)V

    .line 394
    new-instance v0, Li36/bx;

    move-object/from16 v1, v34

    .line 395
    invoke-static {v1, v15}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v2

    .line 396
    check-cast v2, Lg62/c;

    .line 397
    sget-object v3, Lg59/bd;->J:Lg59/bd;

    .line 398
    const-class v1, Lg56/b9;

    .line 399
    invoke-static {v1, v15}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v4

    .line 400
    check-cast v4, Lg56/b9;

    .line 401
    new-instance v1, Ld57/k;

    invoke-direct {v1, v8, v15}, Ld57/k;-><init>(Lg16/p;B)V

    invoke-static {v13, v1}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v5

    new-instance v1, Ld57/k;

    invoke-direct {v1, v8, v13}, Ld57/k;-><init>(Lg16/p;B)V

    invoke-static {v13, v1}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v6

    new-instance v1, Ld57/k;

    invoke-direct {v1, v8, v12}, Ld57/k;-><init>(Lg16/p;B)V

    invoke-static {v13, v1}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v7

    move-object v1, v8

    .line 402
    invoke-direct/range {v0 .. v7}, Li36/bx;-><init>(Lcom/anthropic/claude/application/ClaudeApplication;Lg62/c;Lg59/bd;Lg56/b9;Lp51/h;Lp51/h;Lp51/h;)V

    invoke-virtual {v8, v0}, Lcom/anthropic/claude/application/ClaudeApplication;->registerActivityLifecycleCallbacks(Landroid/app/Application$ActivityLifecycleCallbacks;)V

    .line 403
    sget v13, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v0, 0x21

    if-lt v13, v0, :cond_2b

    invoke-static {}, Lg16/p;->J()Lg16/m;

    move-result-object v0

    invoke-virtual {v0}, Lg16/m;->J()Lg16/b2;

    move-result-object v0

    invoke-static {v0}, Ld47/b0;->B(Lg16/b2;)Ld60/v;

    move-result-object v0

    invoke-virtual {v8, v0}, Lcom/anthropic/claude/application/ClaudeApplication;->registerActivityLifecycleCallbacks(Landroid/app/Application$ActivityLifecycleCallbacks;)V

    .line 404
    :cond_2b
    iget-object v9, v8, Lcom/anthropic/claude/application/ClaudeApplication;->CF:Lg29/d;

    if-eqz v9, :cond_2d

    .line 405
    const-class v0, Lc66/h;

    .line 406
    invoke-static {v0, v15}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v12

    .line 407
    check-cast v12, Lc66/h;

    move-object/from16 v0, v18

    .line 408
    invoke-virtual {v8, v0}, Lcom/anthropic/claude/application/ClaudeApplication;->registerActivityLifecycleCallbacks(Landroid/app/Application$ActivityLifecycleCallbacks;)V

    .line 409
    new-instance v0, Lb7/b5;

    .line 410
    const-string v4, ""

    const-string v5, "dcf09047c0ef"

    move-object/from16 v2, v18

    const/4 v1, 0x1

    const/4 v3, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x2

    .line 411
    invoke-direct/range {v0 .. v7}, Lb7/b5;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    .line 412
    iput-object v0, v9, Lg29/d;->CK:Lb7/b5;

    .line 413
    invoke-virtual {v8, v12}, Lcom/anthropic/claude/application/ClaudeApplication;->registerActivityLifecycleCallbacks(Landroid/app/Application$ActivityLifecycleCallbacks;)V

    .line 414
    iget-object v0, v12, Lc66/h;->CG:Lz9/b6;

    .line 415
    invoke-virtual {v0, v9}, Lz9/b6;->B(Lz9/b3;)V

    .line 416
    invoke-static {}, Lg16/p;->J()Lg16/m;

    move-result-object v0

    invoke-virtual {v0}, Lg16/m;->J()Lg16/b2;

    move-result-object v0

    .line 417
    invoke-virtual {v0, v11, v15}, Lg16/b2;->G(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lg12/b;

    .line 418
    invoke-static {v10, v15}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    .line 419
    check-cast v0, Lg12/j;

    .line 420
    invoke-interface {v0}, Lg12/j;->D()Lp90/b4;

    move-result-object v0

    new-instance v1, Ld57/l;

    invoke-direct {v1, v8, v15, v15}, Ld57/l;-><init>(Lcom/anthropic/claude/application/ClaudeApplication;Lp58/f;B)V

    .line 421
    invoke-static {v3, v0, v15, v1, v7}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    .line 422
    const-string v0, "app.onCreate/asyncInitializerLaunch"

    .line 423
    invoke-static {v0}, Lg45/b9;->F(Ljava/lang/String;)V

    .line 424
    :try_start_f
    invoke-static {}, Lg16/p;->J()Lg16/m;

    move-result-object v0

    invoke-virtual {v0}, Lg16/m;->J()Lg16/b2;

    move-result-object v0

    .line 425
    invoke-virtual {v0, v11, v15}, Lg16/b2;->G(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lg12/b;

    .line 426
    invoke-static {}, Lg16/p;->J()Lg16/m;

    move-result-object v3

    .line 427
    invoke-static {}, Lg16/p;->J()Lg16/m;

    move-result-object v0

    invoke-virtual {v0}, Lg16/m;->J()Lg16/b2;

    move-result-object v0

    .line 428
    invoke-virtual {v0, v10, v15}, Lg16/b2;->G(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lg12/j;

    .line 429
    invoke-interface {v4}, Lg12/j;->getDefault()Lp90/b4;

    move-result-object v0

    .line 430
    sget-object v1, Ld58/r;->B:Lc26/b6;

    .line 431
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 432
    invoke-static {v0, v1}, Lm90/jk;->C9(Lp58/k;Lp58/k;)Lp58/k;

    move-result-object v0

    .line 433
    new-instance v1, Ld58/b0;

    move/from16 v5, v41

    invoke-direct/range {v1 .. v6}, Ld58/b0;-><init>(Lg12/b;Lg16/m;Lg12/j;ZLp58/f;)V

    .line 434
    invoke-static {v2, v0, v15, v1, v7}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    move-result-object v9

    .line 435
    invoke-static {}, Lg16/p;->J()Lg16/m;

    move-result-object v0

    invoke-virtual {v0}, Lg16/m;->J()Lg16/b2;

    move-result-object v0

    .line 436
    invoke-virtual {v0, v11, v15}, Lg16/b2;->G(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lg12/b;

    .line 437
    invoke-static {}, Lg16/p;->J()Lg16/m;

    move-result-object v0

    invoke-virtual {v0}, Lg16/m;->J()Lg16/b2;

    move-result-object v0

    .line 438
    invoke-virtual {v0, v10, v15}, Lg16/b2;->G(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg12/j;

    .line 439
    invoke-interface {v0}, Lg12/j;->C()Lp90/b4;

    move-result-object v0

    new-instance v7, Ld37/cc;

    move-object/from16 v10, v29

    const/4 v11, 0x0

    const/16 v12, 0xb

    invoke-direct/range {v7 .. v12}, Ld37/cc;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Lp58/f;B)V

    const/4 v1, 0x2

    .line 440
    invoke-static {v3, v0, v15, v7, v1}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_3

    .line 441
    invoke-static {}, Landroid/os/Trace;->endSection()V

    const/16 v0, 0x1d

    if-lt v13, v0, :cond_2c

    .line 442
    const-string v0, "late_first_screen_reads_code_next_launch"

    move-object/from16 v1, v28

    .line 443
    iget-object v1, v1, Li58/q;->B:Landroid/content/SharedPreferences;

    invoke-interface {v1, v0, v15}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    if-eqz v0, :cond_2c

    .line 444
    const-class v0, Lg62/c;

    .line 445
    invoke-static {v0, v15}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v5

    .line 446
    check-cast v5, Lg62/c;

    .line 447
    invoke-interface {v5}, Lg62/c;->B()J

    move-result-wide v6

    const-wide/16 v0, 0x3e8

    add-long/2addr v6, v0

    .line 448
    new-instance v4, Ld57/g;

    const/4 v9, 0x0

    invoke-direct/range {v4 .. v9}, Ld57/g;-><init>(Ljava/lang/Object;JLjava/lang/Object;B)V

    .line 449
    sput-object v4, Ld57/c;->D:Ld57/g;

    :cond_2c
    return-void

    :catchall_3
    move-exception v0

    .line 450
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 451
    throw v0

    .line 452
    :cond_2d
    const-string v0, "foregroundDetector"

    invoke-static {v0}, Lp70/q;->M(Ljava/lang/String;)V

    throw v15

    .line 453
    :cond_2e
    const-string v0, "codeReadAhead"

    invoke-static {v0}, Lp70/q;->M(Ljava/lang/String;)V

    throw v15

    .line 454
    :cond_2f
    :try_start_10
    invoke-static/range {v24 .. v24}, Lp70/q;->M(Ljava/lang/String;)V

    throw v15

    .line 455
    :cond_30
    invoke-static/range {v24 .. v24}, Lp70/q;->M(Ljava/lang/String;)V

    throw v15
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_4

    :catchall_4
    move-exception v0

    .line 456
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 457
    throw v0

    :catchall_5
    move-exception v0

    .line 458
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 459
    throw v0

    :catchall_6
    move-exception v0

    .line 460
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 461
    throw v0

    :catchall_7
    move-exception v0

    .line 462
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 463
    throw v0

    :catchall_8
    move-exception v0

    .line 464
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 465
    throw v0

    :catchall_9
    move-exception v0

    .line 466
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 467
    throw v0

    :catchall_a
    move-exception v0

    .line 468
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 469
    throw v0

    .line 470
    :cond_31
    :try_start_11
    const-string v0, "install() needs an Application-attached context"

    new-instance v1, Ljava/lang/IllegalArgumentException;

    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1

    .line 471
    :cond_32
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 472
    const-string v1, "Context already initialized"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_b

    :catchall_b
    move-exception v0

    .line 473
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 474
    throw v0

    .line 475
    :cond_33
    :try_start_12
    invoke-static/range {v24 .. v24}, Lp70/q;->M(Ljava/lang/String;)V

    throw v15

    .line 476
    :cond_34
    invoke-static/range {v24 .. v24}, Lp70/q;->M(Ljava/lang/String;)V

    throw v15

    .line 477
    :cond_35
    invoke-static/range {v24 .. v24}, Lp70/q;->M(Ljava/lang/String;)V

    throw v15
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_c

    :catchall_c
    move-exception v0

    .line 478
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 479
    throw v0

    :catchall_d
    move-exception v0

    .line 480
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 481
    throw v0
.end method

.method public final attachBaseContext(Landroid/content/Context;)V
    .locals 5

    sget-object v0, Lj07/k;->M:Lj07/k;

    iget-object v1, v0, Lj07/k;->B:Ljava/lang/Long;

    if-nez v1, :cond_0

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v1

    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    iput-object v1, v0, Lj07/k;->B:Ljava/lang/Long;

    :cond_0
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v3, Ld38/dd;->JZ:Ld38/dd;

    if-nez v3, :cond_2

    new-instance v3, Ld38/dd;

    invoke-direct {v3, v0}, Ld38/dd;-><init>(Landroid/content/pm/ApplicationInfo;)V

    iget-object v0, v3, Ld38/dd;->CH:Ljava/lang/String;

    if-eqz v0, :cond_1

    new-instance v0, Ljava/lang/Thread;

    const-string v1, "code-read-ahead"

    invoke-direct {v0, v3, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    :cond_1
    sput-object v3, Ld38/dd;->JZ:Ld38/dd;

    :cond_2
    iput-object p1, v3, Ld38/dd;->CL:Landroid/content/Context;

    iget-object v0, v3, Ld38/dd;->CM:Ljava/util/concurrent/CountDownLatch;

    invoke-virtual {v0}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    iput-object v3, p0, Lcom/anthropic/claude/application/ClaudeApplication;->CG:Ld38/dd;

    invoke-static {}, Landroid/os/LocaleList;->getDefault()Landroid/os/LocaleList;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Configuration;->getLocales()Landroid/os/LocaleList;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v3}, Landroid/os/LocaleList;->size()I

    move-result v0

    const/4 v1, 0x2

    if-lt v0, v1, :cond_3

    invoke-virtual {v4, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    new-instance v0, Landroid/content/res/Configuration;

    invoke-direct {v0}, Landroid/content/res/Configuration;-><init>()V

    invoke-virtual {v0, v4}, Landroid/content/res/Configuration;->setLocales(Landroid/os/LocaleList;)V

    sput-object v3, Lg30/g;->D:Landroid/os/LocaleList;

    sput-object v0, Lg30/g;->F:Landroid/content/res/Configuration;

    invoke-virtual {p1, v0}, Landroid/content/Context;->createConfigurationContext(Landroid/content/res/Configuration;)Landroid/content/Context;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :cond_3
    invoke-super {p0, p1}, Landroid/content/ContextWrapper;->attachBaseContext(Landroid/content/Context;)V

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1e

    if-lt v0, v1, :cond_4

    sget-object v0, Lh94/br;->K:Lh94/br;

    if-eqz v0, :cond_4

    iget-object v0, v0, Lh94/br;->D:Ljava/util/concurrent/CompletableFuture;

    if-eqz v0, :cond_4

    invoke-virtual {v0, p0}, Ljava/util/concurrent/CompletableFuture;->complete(Ljava/lang/Object;)Z

    :cond_4
    new-instance v3, Lf75/q;

    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v0

    const-string v1, "@1.261211.51+26121151"

    invoke-static {v0, v1}, Le8/l;->B8(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sget-object v1, Lj07/cf;->B:Ljava/util/Set;

    invoke-direct {v3, p0, v0}, Lf75/q;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    sput-object v3, Ld57/s;->CH:Lf75/q;

    invoke-virtual {v3}, Lf75/q;->B7()Z

    move-result v0

    if-nez v0, :cond_5

    const-string v0, "io.sentry.android.ndk.SentryNdk"

    const/4 v1, 0x0

    const/4 v2, 0x1

    invoke-static {v0, v1, v2}, Lio/sentry/util/k;->B2(Ljava/lang/String;Lio/sentry/ILogger;Z)Ljava/lang/Class;

    :cond_5
    return-void
.end method

.method public final getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;
    .locals 1

    const-string v0, "app_prefs"

    invoke-static {p1, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-super {p0, p1, p2}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-object p0

    :cond_0
    iget-object v0, p0, Lcom/anthropic/claude/application/ClaudeApplication;->CH:Landroid/content/SharedPreferences;

    if-nez v0, :cond_1

    invoke-super {p0, p1, p2}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object p1

    iput-object p1, p0, Lcom/anthropic/claude/application/ClaudeApplication;->CH:Landroid/content/SharedPreferences;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-object p1

    :cond_1
    return-object v0
.end method

.method public final onCreate()V
    .locals 10

    sget-object v3, Lj07/k;->M:Lj07/k;

    iget-object v0, v3, Lj07/k;->C:Ljava/lang/Long;

    if-nez v0, :cond_0

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    iput-object v0, v3, Lj07/k;->C:Ljava/lang/Long;

    :cond_0
    sget-object v0, Lio/sentry/android/core/performance/h;->KG:Lio/sentry/android/core/performance/h;

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v0

    invoke-static {}, Lio/sentry/android/core/performance/h;->D()Lio/sentry/android/core/performance/h;

    move-result-object v2

    iget-object v4, v2, Lio/sentry/android/core/performance/h;->CL:Lio/sentry/android/core/performance/j;

    iget-wide v5, v4, Lio/sentry/android/core/performance/j;->CH:J

    const-wide/16 v7, 0x0

    cmp-long v5, v5, v7

    if-nez v5, :cond_1

    invoke-virtual {v4, v0, v1}, Lio/sentry/android/core/performance/j;->L(J)V

    invoke-virtual {v2, p0}, Lio/sentry/android/core/performance/h;->G(Landroid/app/Application;)V

    :cond_1
    const-string v0, "app.onCreate"

    invoke-static {v0}, Lg45/b9;->F(Ljava/lang/String;)V

    :try_start_0
    invoke-super {p0}, Landroid/app/Application;->onCreate()V

    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v0, 0x23

    if-ge v4, v0, :cond_2

    invoke-static {p0}, Lb94/b;->F(Landroid/content/Context;)Lb94/b;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-class v0, Landroidx/lifecycle/ProcessLifecycleInitializer;

    iget-object v1, v5, Lb94/b;->C:Ljava/util/HashSet;

    invoke-virtual {v1, v0}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    const-class v0, Landroidx/emoji2/text/EmojiCompatInitializer;

    invoke-virtual {v5, v0}, Lb94/b;->C(Ljava/lang/Class;)Ljava/lang/Object;

    :cond_2
    new-instance v0, Le19/w;

    const/16 v8, 0x11

    invoke-direct {v0, v8}, Le19/w;-><init>(B)V

    new-instance v1, Lg49/c;

    invoke-direct {v1, v0}, Lg49/c;-><init>(Lp69/j;)V

    sget-object v0, Lm4/dz;->B:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    const/4 v9, 0x0

    sput-boolean v9, Ld5/t;->D:Z

    sput-boolean v9, Ld5/t;->F:Z

    sput-boolean v9, Ld5/t;->G:Z

    sput-boolean v9, Ld5/t;->B:Z

    sput-boolean v9, Lj6/b;->K:Z

    const/4 v0, 0x1

    sput-boolean v0, Lo9/j;->C:Z

    invoke-static {}, Lm4/cr;->B()V

    sput-boolean v0, Lh9/p;->B:Z

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sput-object v0, Lorg/jetbrains/compose/resources/AndroidContextProvider;->CF:Landroid/content/Context;

    new-instance v0, Lcom/anthropic/claude/ui/composeactivity/c;

    invoke-direct {v0}, Lcom/anthropic/claude/ui/composeactivity/c;-><init>()V

    sput-object v0, Lm90/kq;->B:Lcom/anthropic/claude/ui/composeactivity/c;

    new-instance v0, Ld55/j7;

    const/16 v1, 0x14

    invoke-direct {v0, p0, v1}, Ld55/j7;-><init>(Ljava/lang/Object;B)V

    sput-object v0, Lk46/q;->B:Lp69/b;

    const/16 v0, 0x1e

    if-lt v4, v0, :cond_3

    new-instance v5, Ld57/h;

    const/4 v0, 0x7

    invoke-direct {v5, p0, v0}, Ld57/h;-><init>(Lcom/anthropic/claude/application/ClaudeApplication;B)V

    new-instance v0, Ld57/h;

    const/16 v1, 0x8

    invoke-direct {v0, p0, v1}, Ld57/h;-><init>(Lcom/anthropic/claude/application/ClaudeApplication;B)V

    invoke-static {p0, v5, v0}, Lh94/b;->B(Lcom/anthropic/claude/application/ClaudeApplication;Ld57/h;Ld57/h;)Z

    move-result v0

    const/4 v5, 0x1

    if-nez v0, :cond_4

    :cond_3
    const/4 v5, 0x0

    :cond_4
    if-nez v5, :cond_6

    iget-object v0, p0, Lcom/anthropic/claude/application/ClaudeApplication;->CJ:Lp51/h;

    invoke-interface {v0}, Lp51/h;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_5

    invoke-static {}, Ld58/p;->K()Z

    move-result v0

    if-eqz v0, :cond_6

    :cond_5
    invoke-virtual {p0}, Lcom/anthropic/claude/application/ClaudeApplication;->C()V

    goto :goto_0

    :cond_6
    new-instance v0, Ld54/v4;

    const/16 v1, 0x1a

    invoke-direct {v0, p0, v1}, Ld54/v4;-><init>(Ljava/lang/Object;B)V

    sput-object v0, Ld57/c;->C:Ld54/v4;

    sput-boolean v5, Ld57/c;->G:Z

    new-instance v6, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-direct {v6, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    new-instance v7, Ld57/d;

    invoke-direct {v7, v9}, Ld57/d;-><init>(B)V

    const-wide/16 v0, 0x14

    if-nez v5, :cond_7

    const-wide/16 v0, 0x0

    :cond_7
    invoke-virtual {v6, v7, v0, v1}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_0
    invoke-static {}, Landroid/os/Trace;->endSection()V

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v6

    invoke-static {}, Lio/sentry/android/core/performance/h;->D()Lio/sentry/android/core/performance/h;

    move-result-object v0

    iget-object v5, v0, Lio/sentry/android/core/performance/h;->CL:Lio/sentry/android/core/performance/j;

    invoke-virtual {v5}, Lio/sentry/android/core/performance/j;->F()Z

    move-result v0

    if-eqz v0, :cond_8

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v0

    const-string v1, ".onCreate"

    invoke-virtual {v0, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, v5, Lio/sentry/android/core/performance/j;->CF:Ljava/lang/String;

    iput-wide v6, v5, Lio/sentry/android/core/performance/j;->CJ:J

    :cond_8
    iget-object v0, v3, Lj07/k;->D:Ljava/lang/Long;

    if-nez v0, :cond_9

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    iput-object v0, v3, Lj07/k;->D:Ljava/lang/Long;

    invoke-virtual {v3}, Lj07/k;->C()Ld54/mw;

    move-result-object v0

    iput-object v0, v3, Lj07/k;->H:Ld54/mw;

    :cond_9
    iget-object v0, p0, Lcom/anthropic/claude/application/ClaudeApplication;->CG:Ld38/dd;

    const-string v5, "codeReadAhead"

    if-eqz v0, :cond_c

    iget-boolean v0, v0, Ld38/dd;->CK:Z

    if-eqz v0, :cond_b

    iget-object p0, p0, Lcom/anthropic/claude/application/ClaudeApplication;->CG:Ld38/dd;

    if-eqz p0, :cond_a

    new-instance v0, Ld55/gp;

    invoke-direct {v0, v3, v8}, Ld55/gp;-><init>(Ljava/lang/Object;B)V

    const/16 v1, 0x1d

    if-lt v4, v1, :cond_b

    new-instance v1, Lb00/b;

    invoke-direct {v1, p0, v0, v8}, Lb00/b;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    const-string v0, "system-pages"

    const/16 v2, 0x17

    invoke-static {v0, v1, v2}, Lm90/kq;->BJ(Ljava/lang/String;Lp69/b;I)Ln22/f;

    return-void

    :cond_a
    invoke-static {v5}, Lp70/q;->M(Ljava/lang/String;)V

    throw v9

    :cond_b
    return-void

    :cond_c
    invoke-static {v5}, Lp70/q;->M(Ljava/lang/String;)V

    throw v9

    :catchall_0
    move-exception v0

    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw v0
.end method

.method public final registerActivityLifecycleCallbacks(Landroid/app/Application$ActivityLifecycleCallbacks;)V
    .locals 3

    instance-of v0, p1, Lm34/c;

    if-eqz v0, :cond_1

    sget-object v2, Ll89/b;->B:Lk12/f;

    monitor-enter v2

    :try_start_0
    const-string v0, "_dd.sdk_core.default"

    iget-object v1, v2, Lk12/f;->CH:Ljava/lang/Object;

    check-cast v1, Ljava/util/LinkedHashMap;

    invoke-virtual {v1, v0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ll96/b;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    const/4 v1, 0x1

    :cond_0
    monitor-exit v2

    if-nez v1, :cond_1

    return-void

    :catchall_0
    move-exception v0

    monitor-exit v2

    throw v0

    :cond_1
    invoke-super {p0, p1}, Landroid/app/Application;->registerActivityLifecycleCallbacks(Landroid/app/Application$ActivityLifecycleCallbacks;)V

    return-void
.end method
