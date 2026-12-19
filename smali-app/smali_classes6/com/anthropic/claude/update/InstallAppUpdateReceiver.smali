.class public final Lcom/anthropic/claude/update/InstallAppUpdateReceiver;
.super Landroid/content/BroadcastReceiver;
.source "SourceFile"

# interfaces
.implements Lg16/p;


# static fields
.field public static final synthetic CH:I


# instance fields
.field public final CF:Lp51/h;

.field public final CG:Lp51/h;


# direct methods
.method public constructor <init>()V
    .locals 3

    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    new-instance v0, Lh45/h;

    const/16 v1, 0x1a

    invoke-direct {v0, p0, v1}, Lh45/h;-><init>(Lg16/p;B)V

    const/4 v1, 0x1

    invoke-static {v1, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/update/InstallAppUpdateReceiver;->CF:Lp51/h;

    new-instance v0, Lh45/h;

    const/16 v2, 0x1b

    invoke-direct {v0, p0, v2}, Lh45/h;-><init>(Lg16/p;B)V

    invoke-static {v1, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/update/InstallAppUpdateReceiver;->CG:Lp51/h;

    return-void
.end method


# virtual methods
.method public final onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 6

    iget-object v3, p0, Lcom/anthropic/claude/update/InstallAppUpdateReceiver;->CG:Lp51/h;

    invoke-interface {v3}, Lp51/h;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc68/b1;

    new-instance v1, Lc70/sz;

    const/16 v2, 0x18

    invoke-direct {v1, v2}, Lc70/sz;-><init>(B)V

    invoke-static {v0, v1}, Lc68/m;->H(Lc68/b1;Lc70/p;)V

    invoke-virtual {p0}, Landroid/content/BroadcastReceiver;->goAsync()Landroid/content/BroadcastReceiver$PendingResult;

    move-result-object v0

    new-instance v1, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v2

    invoke-direct {v1, v2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v2, Lio/sentry/android/core/ck;

    const/16 v4, 0xf

    invoke-direct {v2, v0, v4}, Lio/sentry/android/core/ck;-><init>(Ljava/lang/Object;B)V

    const-wide/16 v4, 0xbb8

    invoke-virtual {v1, v2, v4, v5}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    iget-object p0, p0, Lcom/anthropic/claude/update/InstallAppUpdateReceiver;->CF:Lp51/h;

    invoke-interface {p0}, Lp51/h;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg64/k;

    invoke-interface {v3}, Lp51/h;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc68/b1;

    invoke-static {v0, v1}, Lj77/f6;->BV(Lg64/k;Lc68/b1;)V

    return-void
.end method
