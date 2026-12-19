.class public final Lcom/anthropic/claude/ui/composeactivity/c;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final B:Ljava/lang/ThreadLocal;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/lang/ThreadLocal;

    invoke-direct {v0}, Ljava/lang/ThreadLocal;-><init>()V

    iput-object v0, p0, Lcom/anthropic/claude/ui/composeactivity/c;->B:Ljava/lang/ThreadLocal;

    return-void
.end method

.method public static B(Ljava/lang/RuntimeException;Landroid/app/Activity;[Ljava/lang/String;I)V
    .locals 8

    instance-of v0, p0, Lcom/anthropic/claude/ui/composeactivity/AnotherPromptIsOpen;

    const/4 v2, 0x0

    if-eqz v0, :cond_0

    new-array v0, v2, [Ljava/lang/String;

    new-array v1, v2, [I

    invoke-virtual {p1, p3, v0, v1}, Landroid/app/Activity;->onRequestPermissionsResult(I[Ljava/lang/String;[I)V

    return-void

    :cond_0
    instance-of v0, p0, Ljava/lang/NullPointerException;

    if-eqz v0, :cond_1

    instance-of v0, p1, Lcom/anthropic/claude/mainactivity/MainActivity;

    if-eqz v0, :cond_1

    move-object v0, p1

    check-cast v0, Lcom/anthropic/claude/mainactivity/MainActivity;

    move-object v1, p0

    check-cast v1, Ljava/lang/NullPointerException;

    invoke-virtual {v0, v1}, Lcom/anthropic/claude/mainactivity/MainActivity;->B9(Ljava/lang/NullPointerException;)Z

    move-result v0

    if-eqz v0, :cond_1

    return-void

    :cond_1
    instance-of v0, p0, Landroid/content/ActivityNotFoundException;

    if-eqz v0, :cond_3

    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_2

    const-string v0, ""

    :cond_2
    const-string v1, "android.content.pm.action.REQUEST_PERMISSIONS"

    invoke-static {v0, v1, v2}, Lp79/x;->CF(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v0

    if-nez v0, :cond_4

    :cond_3
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    const-string v1, "PermissionController is not found"

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_5

    invoke-static {p1}, Lm90/kq;->B0(Landroid/content/Context;)Ljava/util/concurrent/Executor;

    move-result-object v0

    new-instance v1, Lb08/x;

    const/4 v2, 0x4

    invoke-direct {v1, p1, p3, p2, v2}, Lb08/x;-><init>(Ljava/lang/Object;ILjava/lang/Object;B)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    :cond_4
    const-string v0, "permission_prompt_not_opened"

    invoke-static {v0}, Lp52/v;->S(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-static {p0}, Li3/b;->B4(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "Android did not open its permission prompt ("

    const-string v3, ")"

    invoke-static {v2, v1, v3}, Ld54/ss;->N(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    sget-object v1, Lg59/z;->CG:Lg59/z;

    move-object v3, p0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/16 v7, 0xe8

    invoke-static/range {v0 .. v7}, Lf04/dp;->C8(Ljava/util/List;Lg59/z;Ljava/lang/String;Ljava/lang/Throwable;ZLjava/util/Map;Ljava/lang/Throwable;I)V

    return-void

    :cond_5
    throw p0
.end method
