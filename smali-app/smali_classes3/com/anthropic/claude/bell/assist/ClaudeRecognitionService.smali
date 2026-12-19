.class public final Lcom/anthropic/claude/bell/assist/ClaudeRecognitionService;
.super Landroid/app/Service;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Landroid/app/Service;-><init>()V

    return-void
.end method


# virtual methods
.method public final onBind(Landroid/content/Intent;)Landroid/os/IBinder;
    .locals 4

    sget-object v3, Lf04/fs;->D:Landroid/speech/RecognitionService;

    if-nez v3, :cond_0

    new-instance v0, Lg0/d;

    const/16 v1, 0xa

    invoke-direct {v0, p0, v1}, Lg0/d;-><init>(Ljava/lang/Object;B)V

    new-instance v3, Ljava/util/concurrent/FutureTask;

    new-instance v1, Lb97/b;

    const/4 v2, 0x4

    invoke-direct {v1, v0, v2}, Lb97/b;-><init>(Ljava/lang/Object;B)V

    invoke-direct {v3, v1}, Ljava/util/concurrent/FutureTask;-><init>(Ljava/util/concurrent/Callable;)V

    new-instance v0, Lg28/l;

    invoke-direct {v0, v3}, Lg28/l;-><init>(Ljava/util/concurrent/FutureTask;)V

    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    invoke-virtual {v3}, Ljava/util/concurrent/FutureTask;->get()Ljava/lang/Object;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    check-cast v3, Landroid/speech/RecognitionService;

    sput-object v3, Lf04/fs;->D:Landroid/speech/RecognitionService;

    :cond_0
    new-instance v0, Lg28/k;

    invoke-virtual {v3, p1}, Landroid/speech/RecognitionService;->onBind(Landroid/content/Intent;)Landroid/os/IBinder;

    move-result-object p1

    if-eqz p1, :cond_1

    invoke-direct {v0, p1}, Lg28/k;-><init>(Landroid/os/IBinder;)V

    return-object v0

    :cond_1
    const-string v0, "Required value was null."

    invoke-static {v0}, Lp99/d;->Q(Ljava/lang/String;)V

    const/4 v0, 0x0

    return-object v0
.end method
