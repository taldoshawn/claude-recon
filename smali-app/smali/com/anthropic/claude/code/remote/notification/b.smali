.class public final Lcom/anthropic/claude/code/remote/notification/b;
.super Lc08/bj;
.source "SourceFile"


# instance fields
.field public final B:Lg16/m;


# direct methods
.method public constructor <init>(Lg16/m;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/code/remote/notification/b;->B:Lg16/m;

    return-void
.end method


# virtual methods
.method public final B(Landroid/content/Context;Ljava/lang/String;Landroidx/work/WorkerParameters;)Lc08/b0;
    .locals 9

    iget-object v6, p3, Landroidx/work/WorkerParameters;->C:Lc08/h;

    const-class v0, Lcom/anthropic/claude/code/remote/notification/SessionAnswerActionWorker;

    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p2, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p2

    const/4 v8, 0x0

    if-nez p2, :cond_0

    return-object v8

    :cond_0
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v6}, Lf07/b3;->Q(Lc08/h;)Lf24/q;

    move-result-object v3

    const-class v7, Lc68/b1;

    iget-object p0, p0, Lcom/anthropic/claude/code/remote/notification/b;->B:Lg16/m;

    if-nez v3, :cond_2

    :try_start_0
    sget-object v0, Lg59/b1;->B:Lg59/b1;

    sget-object v0, Lg59/z;->CG:Lg59/z;

    const-string v1, "SessionAnswerActionWorker args failed to parse"

    new-array v2, v8, [Lg59/b2;

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/16 v5, 0x38

    invoke-static/range {v0 .. v5}, Lg59/b1;->K(Lg59/z;Ljava/lang/String;[Lg59/b2;Ljava/lang/Enum;Ljava/util/List;I)V

    invoke-virtual {p0}, Lg16/m;->J()Lg16/b2;

    move-result-object v0

    invoke-virtual {v0, v7, v8}, Lg16/b2;->G(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lc68/b1;

    new-instance v0, Lc70/p5;

    const/16 v1, 0x80

    invoke-direct {v0, v1}, Lc70/p5;-><init>(I)V

    invoke-static {v3, v0}, Lc68/m;->H(Lc68/b1;Lc70/p;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :catchall_0
    new-instance v3, Lg59/m;

    const-string v0, "malformed answer args"

    invoke-direct {v3, v0}, Lg59/m;-><init>(Ljava/lang/String;)V

    const-string v0, "notificationId"

    invoke-virtual {v6, v0, v8}, Lc08/h;->D(Ljava/lang/String;I)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    if-nez v0, :cond_1

    const/4 v1, 0x0

    :cond_1
    new-instance v0, Lcom/anthropic/claude/code/remote/notification/SessionReplyActionWorker$DroppedEntryWorker;

    invoke-direct {v0, p1, p3, v3, v1}, Lcom/anthropic/claude/code/remote/notification/SessionReplyActionWorker$DroppedEntryWorker;-><init>(Landroid/content/Context;Landroidx/work/WorkerParameters;Lg59/m;Ljava/lang/Integer;)V

    return-object v0

    :cond_2
    new-instance v0, Lcom/anthropic/claude/code/remote/notification/SessionAnswerActionWorker;

    invoke-virtual {p0}, Lg16/m;->J()Lg16/b2;

    move-result-object v1

    const-class v2, Lg53/m;

    invoke-virtual {v1, v2, v8}, Lg16/b2;->G(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lg53/m;

    invoke-virtual {p0}, Lg16/m;->J()Lg16/b2;

    move-result-object v1

    invoke-virtual {v1, v7, v8}, Lg16/b2;->G(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lc68/b1;

    move-object v1, p1

    move-object v2, p3

    invoke-direct/range {v0 .. v5}, Lcom/anthropic/claude/code/remote/notification/SessionAnswerActionWorker;-><init>(Landroid/content/Context;Landroidx/work/WorkerParameters;Lf24/q;Lg53/m;Lc68/b1;)V

    return-object v0
.end method
