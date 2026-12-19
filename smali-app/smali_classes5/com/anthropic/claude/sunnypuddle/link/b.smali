.class public final Lcom/anthropic/claude/sunnypuddle/link/b;
.super Lc1/c;
.source "SourceFile"


# instance fields
.field public final B:Li52/f;


# direct methods
.method public constructor <init>(Li52/f;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/sunnypuddle/link/b;->B:Li52/f;

    return-void
.end method


# virtual methods
.method public final createIntent(Landroid/content/Context;Ljava/lang/Object;)Landroid/content/Intent;
    .locals 4

    check-cast p2, Ld09/sg;

    iget-object v0, p2, Ld09/sg;->B:Ljava/lang/String;

    :try_start_0
    iget-object p0, p0, Lcom/anthropic/claude/sunnypuddle/link/b;->B:Li52/f;

    invoke-virtual {p0, p1, p2}, Li52/f;->createIntent(Landroid/content/Context;Ljava/lang/Object;)Landroid/content/Intent;

    move-result-object v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v3}, Landroid/content/Intent;->getComponent()Landroid/content/ComponentName;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/content/ComponentName;->getPackageName()Ljava/lang/String;

    move-result-object v1

    :cond_0
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object p1

    invoke-static {v1, p1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {v3}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_1

    return-object v3

    :cond_1
    new-instance v0, Lcom/anthropic/claude/sunnypuddle/link/NotSent;

    const/4 v1, 0x0

    const/4 v2, 0x2

    invoke-direct {v0, v2, v1}, Lcom/anthropic/claude/sunnypuddle/link/NotSent;-><init>(ILjava/lang/Throwable;)V

    throw v0

    :catchall_0
    move-exception v0

    new-instance v1, Lcom/anthropic/claude/sunnypuddle/link/NotSent;

    const/4 v2, 0x3

    invoke-direct {v1, v2, v0}, Lcom/anthropic/claude/sunnypuddle/link/NotSent;-><init>(ILjava/lang/Throwable;)V

    throw v1
.end method

.method public final getSynchronousResult(Landroid/content/Context;Ljava/lang/Object;)Lc1/b;
    .locals 3

    check-cast p2, Ld09/sg;

    iget-object v0, p2, Ld09/sg;->B:Ljava/lang/String;

    :try_start_0
    iget-object p0, p0, Lcom/anthropic/claude/sunnypuddle/link/b;->B:Li52/f;

    invoke-virtual {p0, p1, p2}, Lc1/c;->getSynchronousResult(Landroid/content/Context;Ljava/lang/Object;)Lc1/b;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-object p1

    :catchall_0
    move-exception v0

    new-instance v1, Lcom/anthropic/claude/sunnypuddle/link/NotSent;

    const/4 v2, 0x3

    invoke-direct {v1, v2, v0}, Lcom/anthropic/claude/sunnypuddle/link/NotSent;-><init>(ILjava/lang/Throwable;)V

    throw v1
.end method

.method public final parseResult(ILandroid/content/Intent;)Ljava/lang/Object;
    .locals 3

    :try_start_0
    iget-object p0, p0, Lcom/anthropic/claude/sunnypuddle/link/b;->B:Li52/f;

    invoke-virtual {p0, p1, p2}, Li52/f;->parseResult(ILandroid/content/Intent;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj82/g7;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-object v0

    :catchall_0
    move-exception v0

    new-instance v1, Lj6/n;

    const/16 v2, 0x10

    invoke-direct {v1, v2}, Lj6/n;-><init>(B)V

    invoke-static {v0, v1}, Lf04/f0;->BW(Ljava/lang/Throwable;Lp69/j;)Ljava/lang/Throwable;

    move-result-object v0

    throw v0
.end method
