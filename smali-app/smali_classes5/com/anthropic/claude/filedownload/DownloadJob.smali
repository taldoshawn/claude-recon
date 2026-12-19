.class public final Lcom/anthropic/claude/filedownload/DownloadJob;
.super Landroid/app/job/JobService;
.source "SourceFile"


# static fields
.field public static final synthetic CG:I


# instance fields
.field public final CF:Lp96/f;


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Landroid/app/job/JobService;-><init>()V

    invoke-static {}, Lp90/b9;->J()Lp90/d0;

    move-result-object v0

    sget-object v1, Lp90/bm;->B:Lp98/f;

    sget-object v1, Lp96/q;->B:Lp91/d;

    invoke-static {v0, v1}, Lm90/jk;->C9(Lp58/k;Lp58/k;)Lp58/k;

    move-result-object v0

    invoke-static {v0}, Lp90/b9;->D(Lp58/k;)Lp96/f;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/filedownload/DownloadJob;->CF:Lp96/f;

    return-void
.end method


# virtual methods
.method public final B(Landroid/app/job/JobParameters;JLjava/lang/String;I)Z
    .locals 6

    const/4 v5, 0x0

    :try_start_0
    invoke-static {p2, p3}, Lh34/j;->J(J)I

    move-result v4

    sget-object v0, Lg39/k;->K3:Lg39/k;

    invoke-static {p0, v0}, Lg39/q;->K(Landroid/content/Context;Lg39/k;)Ljava/lang/String;

    const-string v0, "downloads"

    new-instance v3, Lp4/q;

    invoke-direct {v3, p0, v0}, Lp4/q;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    iget-object v0, v3, Lp4/q;->BF:Landroid/app/Notification;

    const v1, 0x7f080259

    iput v1, v0, Landroid/app/Notification;->icon:I

    invoke-static {p4}, Lp4/q;->H(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object p4

    iput-object p4, v3, Lp4/q;->G:Ljava/lang/CharSequence;

    const/16 v0, 0x8

    const/4 v1, 0x1

    invoke-virtual {v3, v0, v1}, Lp4/q;->S(IZ)V

    invoke-static {p0, p2, p3}, Lh34/j;->F(Landroid/content/Context;J)Landroid/app/PendingIntent;

    move-result-object v0

    invoke-static {v3, p0, v0}, Lh34/j;->G(Lp4/q;Landroid/content/Context;Landroid/app/PendingIntent;)V

    iput-byte v5, v3, Lp4/q;->S:B

    iput v5, v3, Lp4/q;->T:I

    iput-boolean v1, v3, Lp4/q;->V:Z

    invoke-virtual {v3}, Lp4/q;->F()Landroid/app/Notification;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p0, p1, v4, v0, p5}, Lg4/b7;->B0(Lcom/anthropic/claude/filedownload/DownloadJob;Landroid/app/job/JobParameters;ILandroid/app/Notification;I)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return v1

    :catch_0
    move-exception v0

    sget-object v1, Lg59/b1;->B:Lg59/b1;

    const-string v2, "Download job: a call into Android threw"

    sget-object v3, Lg59/z;->CG:Lg59/z;

    sget-object v4, Lh34/x;->CH:Lh34/x;

    invoke-virtual {v1, v0, v2, v3, v4}, Lg59/b1;->J(Ljava/lang/Throwable;Ljava/lang/String;Lg59/z;Ljava/lang/Enum;)V

    return v5
.end method

.method public final onDestroy()V
    .locals 3

    iget-object v0, p0, Lcom/anthropic/claude/filedownload/DownloadJob;->CF:Lp96/f;

    const/4 v2, 0x0

    invoke-static {v0, v2}, Lp90/b9;->Q(Lp90/b8;Ljava/util/concurrent/CancellationException;)V

    sget-object v0, Lh34/br;->C:Lp93/d1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v1, Lp52/bb;->CF:Lp52/bb;

    invoke-virtual {v0, v2, v1}, Lp93/d1;->R(Ljava/lang/Object;Ljava/lang/Object;)Z

    invoke-super {p0}, Landroid/app/Service;->onDestroy()V

    return-void
.end method

.method public final onStartJob(Landroid/app/job/JobParameters;)Z
    .locals 5

    invoke-virtual {p1}, Landroid/app/job/JobParameters;->getJobId()I

    move-result v0

    invoke-static {v0}, Lh34/br;->F(I)Z

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return v1

    :cond_0
    new-instance v0, Le77/t;

    const/16 v2, 0x1d

    invoke-direct {v0, p1, p0, v1, v2}, Le77/t;-><init>(Ljava/lang/Object;Ljava/lang/Object;Lp58/f;B)V

    iget-object p0, p0, Lcom/anthropic/claude/filedownload/DownloadJob;->CF:Lp96/f;

    const/4 v2, 0x3

    invoke-static {p0, v1, v1, v0, v2}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    move-result-object v4

    sget-object p0, Lh34/br;->C:Lp93/d1;

    :cond_1
    invoke-virtual {p0}, Lp93/d1;->getValue()Ljava/lang/Object;

    move-result-object v3

    move-object v0, v3

    check-cast v0, Ljava/util/Map;

    invoke-virtual {p1}, Landroid/app/job/JobParameters;->getJobId()I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    new-instance v2, Lp51/k;

    invoke-direct {v2, v1, v4}, Lp51/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static {v0, v2}, Lp52/bk;->BL(Ljava/util/Map;Lp51/k;)Ljava/util/Map;

    move-result-object v0

    invoke-virtual {p0, v3, v0}, Lp93/d1;->P(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    const/4 v0, 0x1

    return v0
.end method

.method public final onStopJob(Landroid/app/job/JobParameters;)Z
    .locals 3

    sget-object p0, Lh34/br;->C:Lp93/d1;

    :cond_0
    invoke-virtual {p0}, Lp93/d1;->getValue()Ljava/lang/Object;

    move-result-object v0

    move-object v2, v0

    check-cast v2, Ljava/util/Map;

    invoke-virtual {p1}, Landroid/app/job/JobParameters;->getJobId()I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-static {v2, v1}, Lp52/bk;->BF(Ljava/util/Map;Ljava/lang/Object;)Ljava/util/Map;

    move-result-object v1

    invoke-virtual {p0, v0, v1}, Lp93/d1;->P(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p1}, Landroid/app/job/JobParameters;->getJobId()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {v2, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp90/c7;

    if-eqz v0, :cond_1

    const/4 v1, 0x0

    invoke-interface {v0, v1}, Lp90/c7;->J(Ljava/util/concurrent/CancellationException;)V

    :cond_1
    invoke-virtual {p1}, Landroid/app/job/JobParameters;->getJobId()I

    move-result p1

    invoke-static {p1}, Lh34/br;->F(I)Z

    move-result v0

    return v0
.end method
