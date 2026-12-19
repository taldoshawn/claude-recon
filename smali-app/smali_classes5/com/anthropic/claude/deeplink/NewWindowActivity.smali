.class public final Lcom/anthropic/claude/deeplink/NewWindowActivity;
.super Landroid/app/Activity;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Landroid/app/Activity;-><init>()V

    return-void
.end method


# virtual methods
.method public final onCreate(Landroid/os/Bundle;)V
    .locals 11

    invoke-super {p0, p1}, Landroid/app/Activity;->onCreate(Landroid/os/Bundle;)V

    sget-object v0, Lk56/n4;->P:Lk56/c2;

    invoke-static {p0}, Lk56/c2;->K(Landroid/app/Activity;)V

    invoke-static {p0}, Lf07/bv;->R(Landroid/app/Activity;)Landroid/content/Intent;

    move-result-object v0

    const/high16 v1, 0x8000000

    invoke-virtual {v0, v1}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    move-result-object v0

    const-string v1, "com.anthropic.claude.intent.extra.NEW_WINDOW"

    const/4 v10, 0x1

    invoke-virtual {v0, v1, v10}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v1, "com.anthropic.claude.intent.extra.NEW_WINDOW_OPENS_ON"

    const-class v2, Landroid/os/Bundle;

    invoke-static {v0, v1, v2}, Lg28/c;->M(Landroid/content/Intent;Ljava/lang/String;Ljava/lang/Class;)Landroid/os/Parcelable;

    move-result-object v3

    check-cast v3, Landroid/os/Bundle;

    if-eqz v3, :cond_0

    new-instance v0, Landroid/content/ComponentName;

    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v1

    const-string v2, "com.anthropic.claude.mainactivity.AppOnlyMainActivity"

    invoke-direct {v0, v1, v2}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v5, v0}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {v0, v3}, Landroid/content/Intent;->putExtras(Landroid/os/Bundle;)Landroid/content/Intent;

    :cond_0
    :try_start_0
    invoke-static {p0}, Lg28/c;->B(Landroid/content/Context;)Lp78/r;

    move-result-object v0

    invoke-virtual {p0}, Landroid/app/Activity;->getTaskId()I

    move-result v1

    invoke-static {v0, v1}, Lg28/c;->B2(Lp78/r;I)Lp51/k;

    move-result-object v4

    const/4 v3, 0x0

    if-eqz v4, :cond_3

    iget-object v0, v4, Lp51/k;->CG:Ljava/lang/Object;

    check-cast v0, Landroid/app/ActivityManager$RecentTaskInfo;

    iget v0, v0, Landroid/app/ActivityManager$RecentTaskInfo;->numActivities:I

    const/4 v1, 0x0

    if-le v0, v10, :cond_1

    const/4 v1, 0x1

    :cond_1
    if-eqz v1, :cond_2

    const/4 v4, 0x0

    :cond_2
    if-eqz v4, :cond_3

    iget-object v3, v4, Lp51/k;->CF:Ljava/lang/Object;

    check-cast v3, Landroid/app/ActivityManager$AppTask;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    new-instance v3, Lp51/l;

    invoke-direct {v3, v0}, Lp51/l;-><init>(Ljava/lang/Throwable;)V

    :cond_3
    :goto_0
    invoke-static {v3}, Lp51/m;->B(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object v9

    const-string v4, "Log"

    const-string v6, "NewWindow: a step failed"

    const-string v7, "error"

    const-string v8, "step"

    if-eqz v9, :cond_4

    sget-object v0, Lg59/b1;->B:Lg59/b1;

    new-instance v0, Lg59/b2;

    const-string v1, "list the app\'s tasks"

    invoke-direct {v0, v8, v1}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v7, v9}, Lg04/b;->BH(Ljava/lang/String;Ljava/lang/Throwable;)Lg59/b2;

    move-result-object v1

    filled-new-array {v0, v1}, [Lg59/b2;

    move-result-object v0

    invoke-static {v6, v0, v4}, Lg59/b1;->C(Ljava/lang/String;[Lg59/b2;Ljava/lang/String;)V

    :cond_4
    instance-of v0, v3, Lp51/l;

    nop

    if-eqz v0, :cond_5

    const/4 v3, 0x0

    :cond_5
    check-cast v3, Landroid/app/ActivityManager$AppTask;

    const/4 v0, 0x0

    if-eqz v3, :cond_6

    :try_start_1
    invoke-virtual {v3, p0, v5, v0}, Landroid/app/ActivityManager$AppTask;->startActivity(Landroid/content/Context;Landroid/content/Intent;Landroid/os/Bundle;)V

    sget-object v0, Lp51/b2;->B:Lp51/b2;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_1

    :catchall_1
    move-exception v1

    new-instance v0, Lp51/l;

    invoke-direct {v0, v1}, Lp51/l;-><init>(Ljava/lang/Throwable;)V

    :cond_6
    :goto_1
    invoke-static {v0}, Lp51/m;->B(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object v0

    if-eqz v0, :cond_7

    sget-object v1, Lg59/b1;->B:Lg59/b1;

    new-instance v1, Lg59/b2;

    const-string v2, "start MainActivity in its own task"

    invoke-direct {v1, v8, v2}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v7, v0}, Lg04/b;->BH(Ljava/lang/String;Ljava/lang/Throwable;)Lg59/b2;

    move-result-object v0

    filled-new-array {v1, v0}, [Lg59/b2;

    move-result-object v0

    invoke-static {v6, v0, v4}, Lg59/b1;->C(Ljava/lang/String;[Lg59/b2;Ljava/lang/String;)V

    :cond_7
    if-eqz v3, :cond_9

    :try_start_2
    invoke-virtual {v3}, Landroid/app/ActivityManager$AppTask;->getTaskInfo()Landroid/app/ActivityManager$RecentTaskInfo;

    move-result-object v0

    if-eqz v0, :cond_9

    iget v0, v0, Landroid/app/ActivityManager$RecentTaskInfo;->numActivities:I

    const/4 v1, 0x0

    if-le v0, v10, :cond_8

    const/4 v1, 0x1

    :cond_8
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    goto :goto_2

    :catchall_2
    move-exception v0

    new-instance v3, Lp51/l;

    invoke-direct {v3, v0}, Lp51/l;-><init>(Ljava/lang/Throwable;)V

    goto :goto_2

    :cond_9
    const/4 v3, 0x0

    :goto_2
    invoke-static {v3}, Lp51/m;->B(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object v0

    if-eqz v0, :cond_a

    sget-object v1, Lg59/b1;->B:Lg59/b1;

    new-instance v1, Lg59/b2;

    const-string v2, "read whether its own task took the start"

    invoke-direct {v1, v8, v2}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v7, v0}, Lg04/b;->BH(Ljava/lang/String;Ljava/lang/Throwable;)Lg59/b2;

    move-result-object v0

    filled-new-array {v1, v0}, [Lg59/b2;

    move-result-object v0

    invoke-static {v6, v0, v4}, Lg59/b1;->C(Ljava/lang/String;[Lg59/b2;Ljava/lang/String;)V

    :cond_a
    instance-of v0, v3, Lp51/l;

    nop

    if-eqz v0, :cond_b

    const/4 v3, 0x0

    :cond_b
    check-cast v3, Ljava/lang/Boolean;

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v3, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_c

    invoke-static {p0, v5}, Lj77/w;->BS(Landroid/app/Activity;Landroid/content/Intent;)V

    :cond_c
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    return-void
.end method
