.class public final Lcom/anthropic/claude/personalfinance/plaidscreens/PlaidScreensLockActivity;
.super Lcom/anthropic/claude/ui/composeactivity/b;
.source "SourceFile"

# interfaces
.implements Lg16/p;


# static fields
.field public static final synthetic K5:I


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lcom/anthropic/claude/ui/composeactivity/b;-><init>()V

    return-void
.end method


# virtual methods
.method public final K()V
    .locals 2

    .line 1
    const-class v0, Ld57/b3;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, v1}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Ld57/b3;

    .line 9
    .line 10
    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 6

    sget-object v0, Lg16/q;->C:Lg16/m;

    const/4 v2, 0x0

    if-nez v0, :cond_3

    invoke-super {p0, v2}, Lcom/anthropic/claude/ui/composeactivity/b;->onCreate(Landroid/os/Bundle;)V

    :try_start_0
    invoke-virtual {p0}, Landroid/app/Activity;->getTaskId()I

    move-result v5

    const-class v0, Landroid/app/ActivityManager;

    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/ActivityManager;

    invoke-virtual {v0}, Landroid/app/ActivityManager;->getAppTasks()Ljava/util/List;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    move-object v0, v4

    check-cast v0, Landroid/app/ActivityManager$AppTask;
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    :try_start_1
    invoke-virtual {v0}, Landroid/app/ActivityManager$AppTask;->getTaskInfo()Landroid/app/ActivityManager$RecentTaskInfo;

    move-result-object v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    :try_start_2
    new-instance v3, Lp51/l;

    invoke-direct {v3, v0}, Lp51/l;-><init>(Ljava/lang/Throwable;)V

    :goto_0
    instance-of v0, v3, Lp51/l;

    if-eqz v0, :cond_1

    const/4 v3, 0x0

    :cond_1
    check-cast v3, Landroid/app/ActivityManager$RecentTaskInfo;

    if-eqz v3, :cond_0

    invoke-static {v3}, Lg28/c;->G(Landroid/app/ActivityManager$RecentTaskInfo;)I

    move-result v0

    if-ne v0, v5, :cond_0

    check-cast v4, Landroid/app/ActivityManager$AppTask;

    invoke-virtual {v4}, Landroid/app/ActivityManager$AppTask;->finishAndRemoveTask()V

    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    goto :goto_1

    :cond_2
    new-instance v0, Ljava/util/NoSuchElementException;

    const-string v1, "Collection contains no element matching the predicate."

    invoke-direct {v0, v1}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_2
    .catch Ljava/lang/RuntimeException; {:try_start_2 .. :try_end_2} :catch_0

    :catch_0
    invoke-virtual {p0}, Landroid/app/Activity;->finishAffinity()V

    :goto_1
    return-void

    :cond_3
    invoke-super {p0, p1}, Lcom/anthropic/claude/ui/composeactivity/b;->onCreate(Landroid/os/Bundle;)V

    sget-object v0, Lk56/n4;->P:Lk56/c2;

    invoke-static {p0}, Lk56/c2;->K(Landroid/app/Activity;)V

    invoke-virtual {p0}, Lb6/s;->getOnBackPressedDispatcher()Lb6/bl;

    move-result-object v0

    new-instance v1, Li05/cl;

    const/16 v3, 0x12

    invoke-direct {v1, p0, v3}, Li05/cl;-><init>(Ljava/lang/Object;B)V

    const/4 v3, 0x2

    invoke-static {v0, p0, v1, v3}, Lc00/h;->F(Lb6/bl;Lz9/b4;Lp69/g;I)Lb6/bm;

    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v0

    iget v0, v0, Landroid/content/res/Configuration;->uiMode:I

    and-int/lit8 v0, v0, 0x30

    const/4 v1, 0x1

    const/16 v3, 0x20

    if-eq v0, v3, :cond_4

    const/4 v1, 0x0

    :cond_4
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v3

    if-eqz v1, :cond_5

    invoke-static {}, Lj93/bd;->K()Lj93/x;

    move-result-object v0

    goto :goto_2

    :cond_5
    invoke-static {}, Lj93/bd;->L()Lj93/x;

    move-result-object v0

    :goto_2
    iget-wide v0, v0, Lj93/x;->D3:J

    invoke-static {v0, v1}, Lk3/k;->B7(J)I

    move-result v0

    new-instance v1, Landroid/graphics/drawable/ColorDrawable;

    invoke-direct {v1, v0}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    invoke-virtual {v3, v1}, Landroid/view/Window;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    invoke-static {}, Lg16/p;->J()Lg16/m;

    move-result-object v0

    invoke-virtual {v0}, Lg16/m;->J()Lg16/b2;

    move-result-object v0

    const-class v1, Lk62/b;

    invoke-virtual {v0, v1, v2}, Lg16/b2;->G(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lk62/b;

    new-instance v1, Lh40/c2;

    const/16 v2, 0x19

    invoke-direct {v1, p0, v2}, Lh40/c2;-><init>(Ljava/lang/Object;B)V

    new-instance v2, Li9/d;

    const/4 v3, 0x1

    const v4, -0x6cbed086

    invoke-direct {v2, v4, v1, v3}, Li9/d;-><init>(ILjava/lang/Object;Z)V

    invoke-static {p0, v0, v2}, Lk30/b;->B9(Lcom/anthropic/claude/ui/composeactivity/b;Lk62/b;Li9/d;)V

    return-void
.end method
