.class public final Lcom/anthropic/claude/notification/HubPermissionActionWorker;
.super Landroidx/work/CoroutineWorker;
.source "SourceFile"


# static fields
.field public static final K3:Li34/j;


# instance fields
.field public final CM:Li34/k;

.field public final CN:Lg53/m;

.field public final CP:Lc68/b1;

.field public final JX:Lg62/c;

.field public final JZ:Lg39/g;

.field public final K0:Lg56/g;

.field public final K1:Lg56/d;

.field public final K2:Lg33/m;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Li34/j;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lcom/anthropic/claude/notification/HubPermissionActionWorker;->K3:Li34/j;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroidx/work/WorkerParameters;Li34/k;Lg53/m;Lc68/b1;Lg62/c;Lg39/g;Lg56/g;Lg56/d;Lg33/m;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Landroidx/work/CoroutineWorker;-><init>(Landroid/content/Context;Landroidx/work/WorkerParameters;)V

    iput-object p3, p0, Lcom/anthropic/claude/notification/HubPermissionActionWorker;->CM:Li34/k;

    iput-object p4, p0, Lcom/anthropic/claude/notification/HubPermissionActionWorker;->CN:Lg53/m;

    iput-object p5, p0, Lcom/anthropic/claude/notification/HubPermissionActionWorker;->CP:Lc68/b1;

    iput-object p6, p0, Lcom/anthropic/claude/notification/HubPermissionActionWorker;->JX:Lg62/c;

    iput-object p7, p0, Lcom/anthropic/claude/notification/HubPermissionActionWorker;->JZ:Lg39/g;

    iput-object p8, p0, Lcom/anthropic/claude/notification/HubPermissionActionWorker;->K0:Lg56/g;

    iput-object p9, p0, Lcom/anthropic/claude/notification/HubPermissionActionWorker;->K1:Lg56/d;

    iput-object p10, p0, Lcom/anthropic/claude/notification/HubPermissionActionWorker;->K2:Lg33/m;

    return-void
.end method


# virtual methods
.method public final H(Lp58/f;)Ljava/lang/Object;
    .locals 2

    new-instance v0, Lh95/c3;

    check-cast p1, Lb70/j;

    const/4 v1, 0x6

    invoke-direct {v0, p0, p1, v1}, Lh95/c3;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {p0, v0}, Lcom/anthropic/claude/notification/HubPermissionActionWorker;->L(Lh95/c3;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final L(Lh95/c3;)Ljava/lang/Object;
    .locals 10

    iget-object v3, p1, Lh95/c3;->CG:Ljava/lang/Object;

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-byte v0, p1, Lh95/c3;->CH:B

    sget-object v7, Lp59/b;->CF:Lp59/b;

    const/4 v8, 0x1

    if-eqz v0, :cond_0

    if-eq v0, v8, :cond_1

    goto :goto_0

    :cond_0
    iput-byte v8, p1, Lh95/c3;->CH:B

    new-instance v0, Ld98/n9;

    const/16 v1, 0x12

    invoke-direct {v0, p1, v1}, Ld98/n9;-><init>(Lp58/f;B)V

    iget-object v1, p0, Lc08/b0;->CF:Landroid/content/Context;

    invoke-static {v1, v0}, Lf07/l;->P(Landroid/content/Context;Ld98/n9;)Ljava/lang/Object;

    move-result-object v0

    if-eq v0, v7, :cond_2

    :cond_1
    new-instance v0, Li34/p;

    new-instance v4, Lf34/g;

    invoke-direct {v4, p0}, Lf34/g;-><init>(Ljava/lang/Object;)V

    iget-object v1, p0, Lc08/b0;->CG:Landroidx/work/WorkerParameters;

    iget v5, v1, Landroidx/work/WorkerParameters;->F:I

    new-instance v6, Li34/h;

    const/4 v9, 0x0

    invoke-direct {v6, p0, v9}, Li34/h;-><init>(Lcom/anthropic/claude/notification/HubPermissionActionWorker;B)V

    iget-object v1, p0, Lcom/anthropic/claude/notification/HubPermissionActionWorker;->CM:Li34/k;

    iget-object v2, p0, Lcom/anthropic/claude/notification/HubPermissionActionWorker;->CN:Lg53/m;

    iget-object v3, p0, Lcom/anthropic/claude/notification/HubPermissionActionWorker;->JX:Lg62/c;

    invoke-direct/range {v0 .. v6}, Li34/p;-><init>(Li34/k;Lg53/m;Lg62/c;Lf34/g;ILi34/h;)V

    const/4 v1, 0x2

    iput-byte v1, p1, Lh95/c3;->CH:B

    new-instance v1, Ld71/kb;

    const/16 v2, 0x8

    invoke-direct {v1, v0, v9, p1, v2}, Ld71/kb;-><init>(Ljava/lang/Object;ZLp58/f;B)V

    invoke-virtual {v0, v1}, Li34/p;->G(Ld71/kb;)Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v7, :cond_3

    :cond_2
    return-object v7

    :cond_3
    :goto_0
    check-cast v3, Li34/l;

    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    if-eqz v0, :cond_5

    if-eq v0, v8, :cond_4

    new-instance v0, Lc08/v;

    invoke-direct {v0}, Lc08/v;-><init>()V

    return-object v0

    :cond_4
    new-instance v0, Lc08/w;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    return-object v0

    :cond_5
    invoke-static {}, Lc08/z;->C()Lc08/x;

    move-result-object v0

    return-object v0
.end method

.method public final M(Ljava/lang/String;Ljava/lang/String;Lg41/k;Lg39/s;Lh34/k7;)Ljava/lang/Object;
    .locals 32

    move-object/from16 v9, p5

    iget-object v4, v9, Lh34/k7;->CH:Ljava/lang/Object;

    invoke-static {v4}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-byte v0, v9, Lh34/k7;->CK:B

    move-object/from16 v8, p0

    iget-object v6, v8, Lcom/anthropic/claude/notification/HubPermissionActionWorker;->JZ:Lg39/g;

    sget-object v5, Lp59/b;->CF:Lp59/b;

    const/4 v7, 0x1

    if-eqz v0, :cond_1

    iget-object v3, v9, Lh34/k7;->CP:Ljava/lang/Object;

    check-cast v3, Lg39/v;

    if-eq v0, v7, :cond_0

    iget-object v0, v9, Lh34/k7;->CN:Ljava/lang/Object;

    move-object/from16 p4, v0

    check-cast p4, Lg39/s;

    iget-object v0, v9, Lh34/k7;->CM:Ljava/lang/Object;

    move-object/from16 p3, v0

    check-cast p3, Lg41/k;

    iget-object v0, v9, Lh34/k7;->CL:Ljava/lang/Object;

    move-object/from16 p2, v0

    check-cast p2, Ljava/lang/String;

    iget-object v0, v9, Lh34/k7;->CG:Ljava/lang/Object;

    move-object/from16 p1, v0

    check-cast p1, Ljava/lang/String;

    goto :goto_1

    :cond_0
    iget-object v0, v9, Lh34/k7;->CN:Ljava/lang/Object;

    move-object/from16 p4, v0

    check-cast p4, Lg39/s;

    iget-object v0, v9, Lh34/k7;->CM:Ljava/lang/Object;

    move-object/from16 p3, v0

    check-cast p3, Lg41/k;

    iget-object v0, v9, Lh34/k7;->CL:Ljava/lang/Object;

    move-object/from16 p2, v0

    check-cast p2, Ljava/lang/String;

    iget-object v0, v9, Lh34/k7;->CG:Ljava/lang/Object;

    move-object/from16 p1, v0

    check-cast p1, Ljava/lang/String;

    goto :goto_0

    :cond_1
    move-object/from16 v0, p1

    iput-object v0, v9, Lh34/k7;->CG:Ljava/lang/Object;

    move-object/from16 v0, p2

    iput-object v0, v9, Lh34/k7;->CL:Ljava/lang/Object;

    move-object/from16 v0, p3

    iput-object v0, v9, Lh34/k7;->CM:Ljava/lang/Object;

    move-object/from16 v0, p4

    iput-object v0, v9, Lh34/k7;->CN:Ljava/lang/Object;

    sget-object v3, Lg39/v;->CG:Lg39/v;

    iput-object v3, v9, Lh34/k7;->CP:Ljava/lang/Object;

    iput-byte v7, v9, Lh34/k7;->CK:B

    sget-object v0, Lg39/g;->H:Lt5/d;

    invoke-virtual {v6, v0, v9}, Lg39/g;->D(Lt5/d;Lp58/f;)Ljava/lang/Object;

    move-result-object v4

    if-eq v4, v5, :cond_3

    :goto_0
    check-cast v4, Ljava/lang/Boolean;

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_2

    const/4 v3, 0x0

    :cond_2
    if-nez v3, :cond_5

    move-object/from16 v0, p1

    iput-object v0, v9, Lh34/k7;->CG:Ljava/lang/Object;

    move-object/from16 v0, p2

    iput-object v0, v9, Lh34/k7;->CL:Ljava/lang/Object;

    move-object/from16 v0, p3

    iput-object v0, v9, Lh34/k7;->CM:Ljava/lang/Object;

    move-object/from16 v0, p4

    iput-object v0, v9, Lh34/k7;->CN:Ljava/lang/Object;

    iput-object v3, v9, Lh34/k7;->CP:Ljava/lang/Object;

    const/4 v0, 0x2

    iput-byte v0, v9, Lh34/k7;->CK:B

    sget-object v0, Lg39/g;->G:Lt5/d;

    invoke-virtual {v6, v0, v9}, Lg39/g;->D(Lt5/d;Lp58/f;)Ljava/lang/Object;

    move-result-object v4

    if-ne v4, v5, :cond_4

    :cond_3
    return-object v5

    :cond_4
    :goto_1
    check-cast v4, Ljava/lang/Boolean;

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    const/16 v25, 0x0

    if-eqz v0, :cond_6

    :cond_5
    const/16 v25, 0x1

    :cond_6
    iget-object v4, v8, Lcom/anthropic/claude/notification/HubPermissionActionWorker;->CM:Li34/k;

    iget-object v6, v4, Li34/k;->R:Ljava/lang/String;

    const/4 v14, 0x0

    const/16 v18, 0x0

    if-eqz v6, :cond_9

    new-instance v5, Lp52/d;

    sget-object v0, Lg39/s;->K5:Lp61/c;

    invoke-direct {v5, v0, v14}, Lp52/d;-><init>(Ljava/lang/Object;B)V

    :cond_7
    invoke-virtual {v5}, Lp52/d;->hasNext()Z

    move-result v0

    const/16 v18, 0x0

    if-eqz v0, :cond_8

    invoke-virtual {v5}, Lp52/d;->next()Ljava/lang/Object;

    move-result-object v18

    move-object/from16 v0, v18

    check-cast v0, Lg39/s;

    iget-object v0, v0, Lg39/s;->CF:Ljava/lang/String;

    invoke-virtual {v0, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_7

    :cond_8
    check-cast v18, Lg39/s;

    :cond_9
    new-instance v10, Lg41/h;

    iget-object v11, v4, Li34/k;->B:Ljava/lang/String;

    iget-object v12, v4, Li34/k;->C:Ljava/lang/String;

    iget-object v13, v4, Li34/k;->D:Ljava/lang/String;

    sget-object v16, Lg39/k;->CM:Lg39/k;

    invoke-virtual/range {v16 .. v16}, Lg39/k;->D()Lg39/k;

    move-result-object v5

    iget-object v9, v8, Lc08/b0;->CF:Landroid/content/Context;

    if-eqz v5, :cond_c

    const-class v0, Landroid/app/NotificationManager;

    invoke-virtual {v9, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/NotificationManager;

    const/4 v1, 0x0

    if-eqz v0, :cond_a

    invoke-static {v0, v5}, Lg39/q;->P(Landroid/app/NotificationManager;Lg39/k;)Landroid/app/NotificationChannel;

    move-result-object v1

    :cond_a
    if-nez v1, :cond_b

    const/4 v5, 0x0

    :cond_b
    if-nez v5, :cond_d

    :cond_c
    move-object/from16 v5, v16

    :cond_d
    invoke-static {v9, v5}, Lg39/q;->C(Landroid/content/Context;Lg39/k;)Z

    move-result v0

    if-nez v0, :cond_e

    const/4 v5, 0x0

    :cond_e
    if-eqz v5, :cond_f

    move-object/from16 v16, v5

    :cond_f
    if-eqz p4, :cond_10

    move-object/from16 v18, p4

    :cond_10
    iget-boolean v0, v4, Li34/k;->Q:Z

    move/from16 v21, v0

    iget-boolean v0, v4, Li34/k;->P:Z

    move/from16 v22, v0

    iget-object v0, v4, Li34/k;->C:Ljava/lang/String;

    iget-object v5, v8, Lcom/anthropic/claude/notification/HubPermissionActionWorker;->K0:Lg56/g;

    move-object v1, v5

    check-cast v1, Lg56/b9;

    invoke-virtual {v1, v0}, Lg56/b9;->H(Ljava/lang/String;)Lg56/b;

    move-result-object v0

    const/16 v27, 0x0

    if-nez v0, :cond_11

    const/16 v27, 0x1

    :cond_11
    new-instance v28, Lg41/k;

    iget-object v0, v4, Li34/k;->F:Ljava/lang/String;

    iget-object v1, v4, Li34/k;->G:Ljava/lang/String;

    iget-boolean v2, v4, Li34/k;->M:Z

    move-object/from16 v4, v28

    invoke-direct {v4, v0, v1, v2, v14}, Lg41/k;-><init>(Ljava/lang/String;Ljava/lang/String;ZZ)V

    const-string v17, "ChatPausedPush"

    move-object/from16 v14, p1

    move-object/from16 v15, p2

    move-object/from16 v19, p3

    move-object/from16 v26, v3

    const/16 v20, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const v31, 0xc3200

    invoke-direct/range {v10 .. v31}, Lg41/h;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lg39/k;Ljava/lang/String;Lg39/s;Lg41/k;ZZZZLjava/lang/String;ZLg39/v;ZLg41/k;Lg41/j;Ljava/lang/String;I)V

    new-instance v0, Li34/h;

    invoke-direct {v0, v8, v7}, Li34/h;-><init>(Lcom/anthropic/claude/notification/HubPermissionActionWorker;B)V

    iget-object v1, v8, Lcom/anthropic/claude/notification/HubPermissionActionWorker;->K1:Lg56/d;

    invoke-static {v9, v10, v5, v1, v0}, Lg41/f;->G(Landroid/content/Context;Lg41/h;Lg56/g;Lg56/d;Lp69/b;)Z

    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method
