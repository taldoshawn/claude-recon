.class public final Lcom/anthropic/claude/observability/EventFlushJob;
.super Landroid/app/job/JobService;
.source "SourceFile"

# interfaces
.implements Lg16/p;


# instance fields
.field public CF:Lp90/cx;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Landroid/app/job/JobService;-><init>()V

    return-void
.end method


# virtual methods
.method public final onStartJob(Landroid/app/job/JobParameters;)Z
    .locals 5

    invoke-virtual {p0}, Landroid/app/Service;->getApplication()Landroid/app/Application;

    move-result-object v0

    instance-of v0, v0, Lg16/p;

    const/4 v2, 0x0

    if-nez v0, :cond_0

    return v2

    :cond_0
    const-class v0, Li36/b3;

    invoke-static {v0, v2}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Li36/b3;

    const/4 v4, 0x1

    iput-boolean v4, v3, Li36/b3;->D:Z

    const-class v0, Lg12/j;

    invoke-static {v0, v2}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg12/j;

    invoke-interface {v0}, Lg12/j;->C()Lp90/b4;

    move-result-object v0

    invoke-static {v0}, Lp90/b9;->D(Lp58/k;)Lp96/f;

    move-result-object v0

    new-instance v1, Lf16/dc1;

    invoke-direct {v1, p1, v3, p0, v4}, Lf16/dc1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    const/4 v3, 0x3

    invoke-static {v0, v2, v2, v1, v3}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/observability/EventFlushJob;->CF:Lp90/cx;

    return v4
.end method

.method public final onStopJob(Landroid/app/job/JobParameters;)Z
    .locals 5

    iget-object p0, p0, Lcom/anthropic/claude/observability/EventFlushJob;->CF:Lp90/cx;

    const/4 v4, 0x0

    if-eqz p0, :cond_0

    invoke-virtual {p0, v4}, Lp90/cm;->J(Ljava/util/concurrent/CancellationException;)V

    :cond_0
    const-class v0, Li36/b3;

    invoke-static {v0, v4}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Li36/b3;

    new-instance v0, Ljava/io/File;

    iget-object v1, v3, Li36/b3;->B:Landroid/content/Context;

    invoke-virtual {v1}, Landroid/content/Context;->getNoBackupFilesDir()Ljava/io/File;

    move-result-object v1

    const-string v2, "event-flush-job-run"

    invoke-direct {v0, v1, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/io/File;->delete()Z

    iput-boolean v4, v3, Li36/b3;->D:Z

    const/4 v0, 0x1

    return v0
.end method
