.class public final Lcom/anthropic/claude/deeplink/b;
.super Lg51/f;
.source "SourceFile"

# interfaces
.implements Lp69/j;


# instance fields
.field public CH:B

.field public final synthetic CJ:Lcom/anthropic/claude/deeplink/CallWindowActivity;


# direct methods
.method public constructor <init>(Lcom/anthropic/claude/deeplink/CallWindowActivity;)V
    .locals 2

    iput-object p1, p0, Lcom/anthropic/claude/deeplink/b;->CJ:Lcom/anthropic/claude/deeplink/CallWindowActivity;

    const/4 v0, 0x2

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    iget-byte v0, p0, Lcom/anthropic/claude/deeplink/b;->CH:B

    iget-object v2, p0, Lcom/anthropic/claude/deeplink/b;->CJ:Lcom/anthropic/claude/deeplink/CallWindowActivity;

    sget-object v3, Lp59/b;->CF:Lp59/b;

    const/4 v4, 0x1

    if-eqz v0, :cond_1

    if-eq v0, v4, :cond_0

    :try_start_0
    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    goto :goto_1

    :catchall_0
    move-exception v3

    goto/16 :goto_2

    :cond_0
    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :cond_1
    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    :try_start_1
    iput-byte v4, p0, Lcom/anthropic/claude/deeplink/b;->CH:B

    sget v0, Lcom/anthropic/claude/deeplink/CallWindowActivity;->CH:I

    new-instance v0, Lg36/q;

    const/4 v1, 0x7

    invoke-direct {v0, v2, p0, v1}, Lg36/q;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {v2, v0}, Lcom/anthropic/claude/deeplink/CallWindowActivity;->K(Lg36/q;)Ljava/lang/Object;

    move-result-object p1

    if-eq p1, v3, :cond_4

    :goto_0
    check-cast p1, Landroid/app/ActivityManager$AppTask;

    invoke-virtual {v2}, Lb6/s;->getLifecycle()Lz9/x;

    move-result-object v5

    sget-object v6, Lz9/w;->CK:Lz9/w;

    sget-object v0, Lp90/bm;->B:Lp98/f;

    sget-object v0, Lp96/q;->B:Lp91/d;

    iget-object v8, v0, Lp91/d;->CK:Lp91/d;

    iget-object v0, p0, Lg51/f;->CG:Lp58/k;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v8, v0}, Lp91/d;->FD(Lp58/k;)Z

    move-result v7

    if-nez v7, :cond_3

    invoke-virtual {v5}, Lz9/x;->C()Lz9/w;

    move-result-object v0

    sget-object v1, Lz9/w;->CF:Lz9/w;

    if-eq v0, v1, :cond_2

    invoke-virtual {v5}, Lz9/x;->C()Lz9/w;

    move-result-object v0

    invoke-virtual {v0, v6}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    move-result v0

    if-ltz v0, :cond_3

    sget v0, Lcom/anthropic/claude/deeplink/CallWindowActivity;->CH:I

    iget-object v0, v2, Lcom/anthropic/claude/deeplink/CallWindowActivity;->CF:Lz9/c7;

    invoke-virtual {v0}, Lz9/c7;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/anthropic/claude/deeplink/CallWindowActivity$b;

    iput-boolean v4, v0, Lcom/anthropic/claude/deeplink/CallWindowActivity$b;->C:Z

    invoke-static {}, Lcom/anthropic/claude/deeplink/CallWindowActivity;->L()Z

    move-result v0

    if-nez v0, :cond_5

    invoke-virtual {v2}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v2, v0, p1}, Lcom/anthropic/claude/deeplink/CallWindowActivity;->H(Landroid/content/Intent;Landroid/app/ActivityManager$AppTask;)V

    goto :goto_1

    :cond_2
    new-instance v0, Landroidx/lifecycle/LifecycleDestroyedException;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_3
    new-instance v9, Lf4/bg;

    const/4 v0, 0x4

    invoke-direct {v9, v2, p1, v0}, Lf4/bg;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    const/4 v0, 0x2

    iput-byte v0, p0, Lcom/anthropic/claude/deeplink/b;->CH:B

    invoke-static/range {v5 .. v10}, Ll58/b;->BZ(Lz9/x;Lz9/w;ZLp90/b4;Lp69/b;Lp58/f;)Ljava/lang/Object;

    move-result-object p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-ne p0, v3, :cond_5

    :cond_4
    return-object v3

    :cond_5
    :goto_1
    sget v0, Lcom/anthropic/claude/deeplink/CallWindowActivity;->CH:I

    invoke-virtual {v2}, Landroid/app/Activity;->isChangingConfigurations()Z

    move-result v0

    if-nez v0, :cond_6

    invoke-virtual {v2}, Landroid/app/Activity;->isFinishing()Z

    move-result v0

    if-nez v0, :cond_6

    invoke-virtual {v2}, Landroid/app/Activity;->finish()V

    :cond_6
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0

    :goto_2
    sget v0, Lcom/anthropic/claude/deeplink/CallWindowActivity;->CH:I

    invoke-virtual {v2}, Landroid/app/Activity;->isChangingConfigurations()Z

    move-result v0

    if-nez v0, :cond_7

    invoke-virtual {v2}, Landroid/app/Activity;->isFinishing()Z

    move-result v0

    if-nez v0, :cond_7

    invoke-virtual {v2}, Landroid/app/Activity;->finish()V

    :cond_7
    throw v3
.end method
