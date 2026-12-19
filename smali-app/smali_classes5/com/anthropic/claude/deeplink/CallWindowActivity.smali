.class public final Lcom/anthropic/claude/deeplink/CallWindowActivity;
.super Lb6/s;
.source "SourceFile"

# interfaces
.implements Lg16/p;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/anthropic/claude/deeplink/CallWindowActivity$b;
    }
.end annotation


# static fields
.field public static final synthetic CH:I


# instance fields
.field public final CF:Lz9/c7;

.field public CG:Lp90/cx;


# direct methods
.method public constructor <init>()V
    .locals 6

    invoke-direct {p0}, Lb6/s;-><init>()V

    new-instance v3, Lg81/d;

    const/4 v0, 0x0

    invoke-direct {v3, p0, v0}, Lg81/d;-><init>(Lcom/anthropic/claude/deeplink/CallWindowActivity;B)V

    new-instance v4, Lz9/c7;

    const-class v0, Lcom/anthropic/claude/deeplink/CallWindowActivity$b;

    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v0

    new-instance v1, Lg81/d;

    const/4 v2, 0x1

    invoke-direct {v1, p0, v2}, Lg81/d;-><init>(Lcom/anthropic/claude/deeplink/CallWindowActivity;B)V

    new-instance v2, Lg81/d;

    const/4 v5, 0x2

    invoke-direct {v2, p0, v5}, Lg81/d;-><init>(Lcom/anthropic/claude/deeplink/CallWindowActivity;B)V

    invoke-direct {v4, v0, v1, v3, v2}, Lz9/c7;-><init>(Lp77/c;Lp69/b;Lp69/b;Lp69/b;)V

    iput-object v4, p0, Lcom/anthropic/claude/deeplink/CallWindowActivity;->CF:Lz9/c7;

    return-void
.end method

.method public static L()Z
    .locals 4

    sget-object v0, Lg16/q;->C:Lg16/m;

    if-eqz v0, :cond_2

    :try_start_0
    invoke-static {}, Lg16/p;->J()Lg16/m;

    move-result-object v0

    invoke-virtual {v0}, Lg16/m;->J()Lg16/b2;

    move-result-object v0

    const-class v1, Ld89/ln;

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Lg16/b2;->G(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ld89/ln;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    new-instance v3, Lp51/l;

    invoke-direct {v3, v0}, Lp51/l;-><init>(Ljava/lang/Throwable;)V

    :goto_0
    instance-of v0, v3, Lp51/l;

    if-eqz v0, :cond_0

    const/4 v3, 0x0

    :cond_0
    check-cast v3, Ld89/ln;

    if-eqz v3, :cond_2

    iget-object v0, v3, Ld89/ln;->N:Ld89/lf;

    if-eqz v0, :cond_1

    iget-object v0, v0, Ld89/lf;->C:Ld89/fk;

    iget-boolean v0, v0, Ld89/fk;->B:Z

    if-eqz v0, :cond_2

    :cond_1
    iget-object v0, v3, Ld89/ln;->X:Lh94/f;

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Lh94/f;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    const/4 v1, 0x1

    if-eq v0, v1, :cond_3

    :cond_2
    const/4 v1, 0x0

    :cond_3
    return v1
.end method


# virtual methods
.method public final H(Landroid/content/Intent;Landroid/app/ActivityManager$AppTask;)V
    .locals 11

    sget-object v4, Lp51/b2;->B:Lp51/b2;

    sget-object v0, Lg16/q;->C:Lg16/m;

    const/4 v10, 0x0

    if-eqz v0, :cond_0

    const-class v0, Ld54/m5;

    invoke-static {v0, v10}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ld54/m5;

    iget-object v0, v0, Ld54/m5;->CF:Lc09/b6;

    invoke-virtual {v0}, Lc09/b6;->B7()V

    :cond_0
    new-instance v0, Landroid/content/ComponentName;

    const-string v1, "com.anthropic.claude.mainactivity.AppOnlyMainActivity"

    invoke-direct {v0, p0, v1}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    invoke-static {p1, v0}, Lg04/b;->BB(Landroid/content/Intent;Landroid/content/ComponentName;)Landroid/content/Intent;

    move-result-object p1

    if-eqz p2, :cond_7

    :try_start_0
    invoke-virtual {p2}, Landroid/app/ActivityManager$AppTask;->moveToFront()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    move-object v3, v4

    goto :goto_0

    :catchall_0
    move-exception v0

    new-instance v3, Lp51/l;

    invoke-direct {v3, v0}, Lp51/l;-><init>(Ljava/lang/Throwable;)V

    :goto_0
    invoke-static {v3}, Lp51/m;->B(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object v7

    const-string v8, "CallWindow: couldn\'t use the call\'s window; letting Android pick the window"

    const-string v5, "Log"

    const-string v9, "step"

    const-string v6, "error"

    if-eqz v7, :cond_1

    sget-object v0, Lg59/b1;->B:Lg59/b1;

    new-instance v0, Lg59/b2;

    const-string v1, "bring it up"

    invoke-direct {v0, v9, v1}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v6, v7}, Lg04/b;->BH(Ljava/lang/String;Ljava/lang/Throwable;)Lg59/b2;

    move-result-object v1

    filled-new-array {v0, v1}, [Lg59/b2;

    move-result-object v0

    invoke-static {v8, v0, v5}, Lg59/b1;->C(Ljava/lang/String;[Lg59/b2;Ljava/lang/String;)V

    :cond_1
    instance-of v7, v3, Lp51/l;

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1e

    if-lt v0, v1, :cond_4

    :try_start_1
    invoke-static {}, Lg16/p;->J()Lg16/m;

    move-result-object v0

    invoke-virtual {v0}, Lg16/m;->J()Lg16/b2;

    move-result-object v0

    const-class v1, Ld44/d7;

    invoke-virtual {v0, v1, v10}, Lg16/b2;->G(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ld44/d7;

    iget-boolean v0, v0, Ld44/d7;->B:Z

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_1

    :catchall_1
    move-exception v0

    new-instance v3, Lp51/l;

    invoke-direct {v3, v0}, Lp51/l;-><init>(Ljava/lang/Throwable;)V

    :goto_1
    invoke-static {v3}, Lp51/m;->B(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object v0

    if-eqz v0, :cond_2

    sget-object v1, Lg59/b1;->B:Lg59/b1;

    invoke-static {v6, v0}, Lg04/b;->BH(Ljava/lang/String;Ljava/lang/Throwable;)Lg59/b2;

    move-result-object v0

    filled-new-array {v0}, [Lg59/b2;

    move-result-object v0

    const-string v1, "CallWindow: couldn\'t read link routing; starting the tap plainly"

    invoke-static {v1, v0, v5}, Lg59/b1;->C(Ljava/lang/String;[Lg59/b2;Ljava/lang/String;)V

    :cond_2
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    instance-of v1, v3, Lp51/l;

    if-eqz v1, :cond_3

    move-object v3, v0

    :cond_3
    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    const/4 v1, 0x1

    if-nez v0, :cond_5

    :cond_4
    const/4 v1, 0x0

    :cond_5
    if-nez v7, :cond_7

    if-eqz v1, :cond_7

    :try_start_2
    invoke-virtual {p2, p0, p1, v10}, Landroid/app/ActivityManager$AppTask;->startActivity(Landroid/content/Context;Landroid/content/Intent;Landroid/os/Bundle;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    goto :goto_2

    :catchall_2
    move-exception v0

    new-instance v4, Lp51/l;

    invoke-direct {v4, v0}, Lp51/l;-><init>(Ljava/lang/Throwable;)V

    :goto_2
    invoke-static {v4}, Lp51/m;->B(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object v0

    if-eqz v0, :cond_6

    sget-object v1, Lg59/b1;->B:Lg59/b1;

    new-instance v1, Lg59/b2;

    const-string v2, "start in it"

    invoke-direct {v1, v9, v2}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v6, v0}, Lg04/b;->BH(Ljava/lang/String;Ljava/lang/Throwable;)Lg59/b2;

    move-result-object v0

    filled-new-array {v1, v0}, [Lg59/b2;

    move-result-object v0

    invoke-static {v8, v0, v5}, Lg59/b1;->C(Ljava/lang/String;[Lg59/b2;Ljava/lang/String;)V

    :cond_6
    instance-of v0, v4, Lp51/l;

    if-nez v0, :cond_7

    return-void

    :cond_7
    invoke-virtual {p0, p1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    return-void
.end method

.method public final K(Lg36/q;)Ljava/lang/Object;
    .locals 6

    iget-object v0, p1, Lg36/q;->CG:Ljava/lang/Object;

    sget-object v1, Lp59/b;->CF:Lp59/b;

    iget-boolean v2, p1, Lg36/q;->CH:Z

    const/4 v3, 0x0

    if-eqz v2, :cond_0

    :try_start_0
    invoke-static {v0}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto/16 :goto_2

    :cond_0
    invoke-static {v0}, Lp51/j;->F(Ljava/lang/Object;)V

    sget-object v0, Lg16/q;->C:Lg16/m;

    if-nez v0, :cond_1

    move-object v0, v3

    goto :goto_1

    :cond_1
    :try_start_1
    invoke-static {}, Lg16/p;->J()Lg16/m;

    move-result-object v0

    invoke-virtual {v0}, Lg16/m;->J()Lg16/b2;

    move-result-object v0

    const-class v2, Ld89/ln;

    invoke-virtual {v0, v2, v3}, Lg16/b2;->G(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ld89/ln;

    iget-object v0, v0, Ld89/ln;->N:Ld89/lf;

    if-eqz v0, :cond_2

    iget-object v0, v0, Ld89/lf;->C:Ld89/fk;

    iget-object v0, v0, Ld89/fk;->K:Ljava/lang/Object;

    check-cast v0, Lg74/b1;

    if-eqz v0, :cond_2

    invoke-static {}, Lg16/p;->J()Lg16/m;

    move-result-object v2

    invoke-virtual {v2}, Lg16/m;->J()Lg16/b2;

    move-result-object v2

    const-class v4, Lg74/n;

    invoke-virtual {v2, v4, v3}, Lg16/b2;->G(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lg74/n;

    iget v4, v0, Lg74/b1;->B:I

    invoke-virtual {v2, v4}, Lg74/n;->S(I)Z

    move-result v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-eqz v2, :cond_2

    goto :goto_0

    :cond_2
    move-object v0, v3

    goto :goto_0

    :catchall_0
    move-exception v0

    new-instance v2, Lp51/l;

    invoke-direct {v2, v0}, Lp51/l;-><init>(Ljava/lang/Throwable;)V

    move-object v0, v2

    :goto_0
    nop

    instance-of v2, v0, Lp51/l;

    if-eqz v2, :cond_3

    move-object v0, v3

    :cond_3
    check-cast v0, Lg74/b1;

    :goto_1
    if-eqz v0, :cond_5

    iget v0, v0, Lg74/b1;->B:I

    :try_start_2
    invoke-static {}, Lg16/p;->J()Lg16/m;

    move-result-object v2

    invoke-virtual {v2}, Lg16/m;->J()Lg16/b2;

    move-result-object v2

    const-class v4, Lg12/j;

    invoke-virtual {v2, v4, v3}, Lg16/b2;->G(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lg12/j;

    invoke-interface {v2}, Lg12/j;->C()Lp90/b4;

    move-result-object v2

    new-instance v4, Ld71/m4;

    const/4 v5, 0x4

    invoke-direct {v4, p0, v0, v5}, Ld71/m4;-><init>(Ljava/lang/Object;IB)V

    const/4 p0, 0x1

    iput-boolean p0, p1, Lg36/q;->CH:Z

    invoke-static {v2, v4, p1}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v1, :cond_4

    return-object v1

    :cond_4
    :goto_2
    check-cast v0, Landroid/app/ActivityManager$AppTask;
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    move-object v3, v0

    :catch_0
    return-object v3

    :catch_1
    move-exception p0

    throw p0

    :cond_5
    return-object v3
.end method

.method public final onResume()V
    .locals 4

    invoke-super {p0}, Landroid/app/Activity;->onResume()V

    iget-object v0, p0, Lcom/anthropic/claude/deeplink/CallWindowActivity;->CG:Lp90/cx;

    if-eqz v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Lcom/anthropic/claude/deeplink/CallWindowActivity;->CF:Lz9/c7;

    invoke-virtual {v0}, Lz9/c7;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/anthropic/claude/deeplink/CallWindowActivity$b;

    iget-boolean v0, v0, Lcom/anthropic/claude/deeplink/CallWindowActivity$b;->C:Z

    if-eqz v0, :cond_1

    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    return-void

    :cond_1
    invoke-static {p0}, Lz9/c0;->G(Lz9/b4;)Lz9/z;

    move-result-object v0

    new-instance v1, Lcom/anthropic/claude/deeplink/b;

    invoke-direct {v1, p0}, Lcom/anthropic/claude/deeplink/b;-><init>(Lcom/anthropic/claude/deeplink/CallWindowActivity;)V

    const/4 v2, 0x0

    const/4 v3, 0x3

    invoke-static {v0, v2, v2, v1, v3}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/deeplink/CallWindowActivity;->CG:Lp90/cx;

    return-void
.end method

.method public final onStop()V
    .locals 2

    invoke-super {p0}, Landroid/app/Activity;->onStop()V

    iget-object v0, p0, Lcom/anthropic/claude/deeplink/CallWindowActivity;->CG:Lp90/cx;

    if-eqz v0, :cond_0

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lp90/cm;->J(Ljava/util/concurrent/CancellationException;)V

    :cond_0
    invoke-virtual {p0}, Landroid/app/Activity;->isChangingConfigurations()Z

    move-result v0

    if-nez v0, :cond_1

    invoke-virtual {p0}, Landroid/app/Activity;->isFinishing()Z

    move-result v0

    if-nez v0, :cond_1

    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    :cond_1
    return-void
.end method
