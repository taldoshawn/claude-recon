.class public final Lcom/anthropic/claude/code/remote/work/AnswerSendingService;
.super Landroid/app/Service;
.source "SourceFile"

# interfaces
.implements Lg16/p;


# static fields
.field public static final CJ:J

.field public static final CK:J

.field public static final synthetic CL:I


# instance fields
.field public final CF:Lp51/p;

.field public CG:I

.field public CH:I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    sget-object v0, Lp80/j;->CG:Lp80/h;

    sget-object v0, Lp80/m;->CK:Lp80/m;

    const/16 v1, 0x96

    invoke-static {v1, v0}, Lp80/l;->W(ILp80/m;)J

    move-result-wide v1

    sput-wide v1, Lcom/anthropic/claude/code/remote/work/AnswerSendingService;->CJ:J

    const/4 v1, 0x2

    invoke-static {v1, v0}, Lp80/l;->W(ILp80/m;)J

    move-result-wide v0

    sput-wide v0, Lcom/anthropic/claude/code/remote/work/AnswerSendingService;->CK:J

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Landroid/app/Service;-><init>()V

    new-instance v0, Lf36/v0;

    invoke-direct {v0, p0}, Lf36/v0;-><init>(Lcom/anthropic/claude/code/remote/work/AnswerSendingService;)V

    invoke-static {v0}, Lp51/j;->D(Lp69/b;)Lp51/p;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/code/remote/work/AnswerSendingService;->CF:Lp51/p;

    return-void
.end method


# virtual methods
.method public final B(Ljava/lang/String;Lf36/lc;)Ljava/lang/Object;
    .locals 9

    iget-object v0, p2, Lf36/lc;->CG:Ljava/lang/Object;

    invoke-static {v0}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p2, Lf36/lc;->CH:Z

    if-nez v0, :cond_2

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p0}, Lc09/b0;->J(Landroid/content/Context;)Lc09/b0;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v0

    const/16 v1, 0x20

    const/4 v7, 0x0

    if-eq v0, v1, :cond_1

    const/16 v1, 0x24

    if-ne v0, v1, :cond_0

    invoke-static {p1}, Lm90/jm;->BN(Ljava/lang/String;)Lp82/c;

    move-result-object v0

    goto :goto_0

    :cond_0
    invoke-static {p1}, Lm90/jm;->BL(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p1

    invoke-static {v0, p1}, Lo58/b4;->L(Ljava/lang/Object;I)V

    return-object v7

    :cond_1
    invoke-static {p1}, Lm90/jm;->BM(Ljava/lang/String;)Lp82/c;

    move-result-object v0

    :goto_0
    iget-wide v1, v0, Lp82/c;->CF:J

    iget-wide v4, v0, Lp82/c;->CG:J

    new-instance v0, Ljava/util/UUID;

    invoke-direct {v0, v1, v2, v4, v5}, Ljava/util/UUID;-><init>(JJ)V

    iget-object v1, v3, Lc09/b0;->D:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v1}, Landroidx/work/impl/WorkDatabase;->B2()Lc17/bd;

    move-result-object v3

    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lp52/v;->S(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v4

    const-string v0, "SELECT id, state, output, run_attempt_count, generation, required_network_type, required_network_request, requires_charging, requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason, worker_class_name FROM workspec WHERE id IN ("

    invoke-static {v0}, Lz7/d;->V(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v1

    invoke-static {v1, v0}, Lh47/d;->BG(ILjava/lang/StringBuilder;)V

    const-string v1, ")"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    iget-object v6, v3, Lc17/bd;->B:Landroidx/work/impl/WorkDatabase;

    const-string v0, "WorkProgress"

    const-string v1, "workspec"

    const-string v2, "WorkTag"

    filled-new-array {v2, v0, v1}, [Ljava/lang/String;

    move-result-object v0

    new-instance v1, Lb61/g;

    const/4 v8, 0x1

    invoke-direct {v1, v5, v4, v3, v8}, Lb61/g;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v6, v8, v0, v1}, Lh47/d;->BP(Landroidx/work/impl/WorkDatabase;Z[Ljava/lang/String;Lp69/g;)Lb72/r;

    move-result-object v0

    new-instance v1, Lc17/b4;

    invoke-direct {v1, v0}, Lc17/b4;-><init>(Lp93/p;)V

    invoke-static {v1}, Lp93/v;->B0(Lp93/p;)Lp93/p;

    move-result-object v0

    new-instance v1, Lf37/b;

    const/4 v2, 0x3

    invoke-direct {v1, v7, v2, v7}, Lf37/b;-><init>(BILp58/f;)V

    new-instance v2, Lp93/b3;

    invoke-direct {v2, v0, v1, v8}, Lp93/b3;-><init>(Lp93/p;Lp69/k;B)V

    new-instance v0, Le99/q;

    const/16 v1, 0xf

    const/4 v3, 0x2

    invoke-direct {v0, v1, v3, v7}, Le99/q;-><init>(BILp58/f;)V

    iput-boolean v8, p2, Lf36/lc;->CH:Z

    invoke-static {v2, v0, p2}, Lp93/v;->B9(Lp93/p;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    sget-object v1, Lp59/b;->CF:Lp59/b;

    if-ne v0, v1, :cond_2

    return-object v1

    :cond_2
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method

.method public final onBind(Landroid/content/Intent;)Landroid/os/IBinder;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public final onDestroy()V
    .locals 2

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/work/AnswerSendingService;->CF:Lp51/p;

    invoke-virtual {v0}, Lp51/p;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp90/b8;

    const/4 v1, 0x0

    invoke-static {v0, v1}, Lp90/b9;->Q(Lp90/b8;Ljava/util/concurrent/CancellationException;)V

    invoke-super {p0}, Landroid/app/Service;->onDestroy()V

    return-void
.end method

.method public final onStartCommand(Landroid/content/Intent;II)I
    .locals 6

    iput p3, p0, Lcom/anthropic/claude/code/remote/work/AnswerSendingService;->CH:I

    const/4 v3, 0x0

    if-eqz p1, :cond_0

    const-string v0, "work_id"

    invoke-static {p1, v0}, Lg28/c;->Q(Landroid/content/Intent;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    :cond_0
    if-eqz v3, :cond_4

    :try_start_0
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x22

    const/16 v5, 0x800

    if-ge v4, v1, :cond_1

    const/4 v5, 0x0

    :cond_1
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0}, Lg39/b5;->G(Landroid/content/Context;)Landroid/app/Notification;

    move-result-object v0

    const/16 v2, 0x1f7

    if-lt v4, v1, :cond_2

    invoke-static {p0, v2, v0, v5}, Lb18/s;->Z(Landroid/app/Service;ILandroid/app/Notification;I)V

    goto :goto_0

    :cond_2
    const/16 v1, 0x1d

    if-lt v4, v1, :cond_3

    invoke-static {p0, v2, v0, v5}, Lb18/s;->X(Landroid/app/Service;ILandroid/app/Notification;I)V

    goto :goto_0

    :cond_3
    invoke-virtual {p0, v2, v0}, Landroid/app/Service;->startForeground(ILandroid/app/Notification;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    invoke-static {v0}, Lf07/l;->BW(Ljava/lang/Exception;)V

    iget v0, p0, Lcom/anthropic/claude/code/remote/work/AnswerSendingService;->CG:I

    if-lez v0, :cond_4

    :goto_0
    iget v0, p0, Lcom/anthropic/claude/code/remote/work/AnswerSendingService;->CG:I

    add-int/lit8 v0, v0, 0x1

    iput v0, p0, Lcom/anthropic/claude/code/remote/work/AnswerSendingService;->CG:I

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/work/AnswerSendingService;->CF:Lp51/p;

    invoke-virtual {v0}, Lp51/p;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp90/b8;

    new-instance v1, Le92/d2;

    const/16 v2, 0x17

    invoke-direct {v1, p0, v3, v2}, Le92/d2;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    const/4 v2, 0x0

    const/4 v3, 0x3

    invoke-static {v0, v2, v2, v1, v3}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    goto :goto_1

    :cond_4
    iget v0, p0, Lcom/anthropic/claude/code/remote/work/AnswerSendingService;->CG:I

    if-nez v0, :cond_5

    iget v0, p0, Lcom/anthropic/claude/code/remote/work/AnswerSendingService;->CH:I

    invoke-virtual {p0, v0}, Landroid/app/Service;->stopSelf(I)V

    :cond_5
    :goto_1
    const/4 v0, 0x2

    return v0
.end method

.method public final onTimeout(I)V
    .locals 0

    invoke-virtual {p0}, Landroid/app/Service;->stopSelf()V

    return-void
.end method
