.class public final Lcom/anthropic/claude/deeplink/PasswordManagerReturnActivity;
.super Landroid/app/Activity;
.source "SourceFile"

# interfaces
.implements Lg16/p;


# static fields
.field public static final synthetic CF:I


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Landroid/app/Activity;-><init>()V

    return-void
.end method


# virtual methods
.method public final B(Landroid/net/Uri;)V
    .locals 8

    const-class v0, Lk54/bc_;

    const/4 v6, 0x0

    invoke-static {v0, v6}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lk54/bc_;

    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0, v1}, Lk54/bd;->B(Lk54/bc_;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_1

    const-class v0, Lk54/bn;

    invoke-static {v0, v6}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lk54/bn;

    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Lg54/b;

    const/16 v3, 0x14

    invoke-direct {v2, v3}, Lg54/b;-><init>(B)V

    invoke-virtual {v0, v1, v2}, Lk54/bn;->B(Ljava/lang/String;Lp69/b;)V

    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v3, Lg70/c;

    const/16 v0, 0xc

    invoke-direct {v3, v0}, Lg70/c;-><init>(B)V

    const-class v0, Lg56/b9;

    invoke-static {v0, v6}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg56/b9;

    invoke-virtual {v0}, Lg56/b9;->R()Ljava/lang/String;

    move-result-object v4

    const-class v5, Li94/cg;

    if-eqz v4, :cond_3

    const-class v0, Lg33/m;

    invoke-static {v0, v6}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg33/m;

    check-cast v0, Lh80/b1;

    invoke-virtual {v0, v4}, Lh80/b1;->D(Ljava/lang/String;)Lh80/b0;

    move-result-object v0

    iget-boolean v0, v0, Lh80/b0;->C:Z

    if-nez v0, :cond_3

    const-class v0, Li94/ck;

    invoke-static {v0, v6}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Li94/ck;

    iget-object v0, v3, Li94/ck;->B:Lp92/k;

    invoke-interface {v0, p1}, Lp92/b2;->G(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v0, v0, Lp92/s;

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    iput-boolean v1, v3, Li94/ck;->G:Z

    :cond_0
    if-eqz v0, :cond_2

    invoke-static {v5, v6}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Li94/cg;

    check-cast v0, Lg81/b;

    invoke-virtual {v0, p1}, Lg81/b;->B(Ljava/lang/String;)V

    iget-boolean v0, v3, Li94/ck;->G:Z

    if-eqz v0, :cond_1

    iget-boolean v0, v3, Li94/ck;->H:Z

    if-nez v0, :cond_1

    iput-boolean v1, v3, Li94/ck;->H:Z

    new-instance v0, Lcom/anthropic/claude/core/telemetry/SilentException;

    const-string v1, "PasswordManagerReturnActivity: the queue of returns was full, so a new one went on to a browser"

    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    sget-object v1, Lg59/z;->CG:Lg59/z;

    const/4 v2, 0x6

    invoke-static {v0, v1, v6, v2}, Lcom/anthropic/claude/core/telemetry/SilentException;->B(Lcom/anthropic/claude/core/telemetry/SilentException;Lg59/z;Ljava/util/List;I)V

    :cond_1
    return-void

    :cond_2
    new-instance v0, Landroid/content/Intent;

    const-class v1, Lcom/anthropic/claude/mainactivity/MainActivity;

    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const/high16 v1, 0x10000000

    invoke-virtual {v0, v1}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {p0, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    return-void

    :cond_3
    const-class v0, Li94/bb;

    invoke-static {v0, v6}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Li94/bb;

    const-class v0, Lg62/c;

    invoke-static {v0, v6}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg62/c;

    invoke-interface {v0}, Lg62/c;->F()Lp80/n;

    move-result-object v0

    const-class v1, Lg12/b;

    invoke-static {v1, v6}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lg12/b;

    new-instance v2, Li50/l;

    const/16 v7, 0x15

    invoke-direct {v2, v4, v0, v3, v7}, Li50/l;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    const/4 v0, 0x3

    invoke-static {v1, v6, v6, v2, v0}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    invoke-static {}, Lg16/p;->J()Lg16/m;

    move-result-object v0

    invoke-virtual {v0}, Lg16/m;->J()Lg16/b2;

    move-result-object v0

    invoke-virtual {v0, v5, v6}, Lg16/b2;->G(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Li94/cg;

    check-cast v0, Lg81/b;

    invoke-virtual {v0, p1}, Lg81/b;->B(Ljava/lang/String;)V

    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 5

    const-string v4, "PasswordManagerReturnActivity: taking a return threw: "

    invoke-super {p0, p1}, Landroid/app/Activity;->onCreate(Landroid/os/Bundle;)V

    :try_start_0
    sget-object v0, Lk56/n4;->P:Lk56/c2;

    invoke-static {p0}, Lk56/c2;->K(Landroid/app/Activity;)V

    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0}, Lg28/c;->S(Landroid/content/Intent;)V

    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0}, Lg28/c;->V(Landroid/content/Intent;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    move-result-object v0

    sget-object v1, Li94/cf;->B:Lp79/v;

    invoke-static {v0, v1}, Li94/cf;->B(Landroid/net/Uri;Lp79/v;)Landroid/net/Uri;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {p0, v0}, Lcom/anthropic/claude/deeplink/PasswordManagerReturnActivity;->B(Landroid/net/Uri;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_2

    :catch_0
    move-exception v0

    goto :goto_1

    :cond_0
    :goto_0
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    return-void

    :goto_1
    :try_start_1
    new-instance v3, Lcom/anthropic/claude/core/telemetry/SilentException;

    invoke-static {v0}, Li3/b;->B4(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v4, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v3, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    sget-object v0, Lg59/z;->CG:Lg59/z;

    const/4 v1, 0x0

    const/4 v2, 0x6

    invoke-static {v3, v0, v1, v2}, Lcom/anthropic/claude/core/telemetry/SilentException;->B(Lcom/anthropic/claude/core/telemetry/SilentException;Lg59/z;Ljava/util/List;I)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    return-void

    :goto_2
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    throw v0
.end method
