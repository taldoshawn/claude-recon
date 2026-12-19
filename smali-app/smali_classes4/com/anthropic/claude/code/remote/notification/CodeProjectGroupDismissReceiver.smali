.class public final Lcom/anthropic/claude/code/remote/notification/CodeProjectGroupDismissReceiver;
.super Landroid/content/BroadcastReceiver;
.source "SourceFile"

# interfaces
.implements Lg16/p;


# static fields
.field public static final synthetic CJ:I


# instance fields
.field public final CF:Lp51/h;

.field public final CG:Lp51/h;

.field public final CH:Lp51/h;


# direct methods
.method public constructor <init>()V
    .locals 3

    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    new-instance v0, Lf24/d;

    const/4 v1, 0x4

    invoke-direct {v0, p0, v1}, Lf24/d;-><init>(Ljava/lang/Object;B)V

    const/4 v1, 0x1

    invoke-static {v1, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/code/remote/notification/CodeProjectGroupDismissReceiver;->CF:Lp51/h;

    new-instance v0, Lf24/d;

    const/4 v2, 0x5

    invoke-direct {v0, p0, v2}, Lf24/d;-><init>(Ljava/lang/Object;B)V

    invoke-static {v1, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/code/remote/notification/CodeProjectGroupDismissReceiver;->CG:Lp51/h;

    new-instance v0, Lf24/d;

    const/4 v2, 0x6

    invoke-direct {v0, p0, v2}, Lf24/d;-><init>(Ljava/lang/Object;B)V

    invoke-static {v1, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/code/remote/notification/CodeProjectGroupDismissReceiver;->CH:Lp51/h;

    return-void
.end method


# virtual methods
.method public final onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 6

    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v0

    const-string v1, "com.anthropic.claude.action.CCR_GROUP_CHILD_DISMISSED"

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0}, Landroid/content/BroadcastReceiver;->goAsync()Landroid/content/BroadcastReceiver$PendingResult;

    move-result-object v4

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/notification/CodeProjectGroupDismissReceiver;->CG:Lp51/h;

    invoke-interface {v0}, Lp51/h;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lg12/b;

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/notification/CodeProjectGroupDismissReceiver;->CH:Lp51/h;

    invoke-interface {v0}, Lp51/h;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg12/j;

    invoke-interface {v0}, Lg12/j;->C()Lp90/b4;

    move-result-object v0

    new-instance v1, Le37/b9;

    const/16 v2, 0x18

    invoke-direct {v1, p0, p1, p2, v2}, Le37/b9;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    const/4 v2, 0x0

    const/4 v5, 0x2

    invoke-static {v3, v0, v2, v1, v5}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    move-result-object v0

    new-instance v1, Ld79/v;

    const/4 v2, 0x1

    invoke-direct {v1, v4, v2}, Ld79/v;-><init>(Landroid/content/BroadcastReceiver$PendingResult;B)V

    invoke-virtual {v0, v1}, Lp90/cm;->BM(Lp69/g;)Lp90/bp;

    return-void
.end method
