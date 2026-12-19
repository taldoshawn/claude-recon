.class public final Lcom/anthropic/claude/code/remote/notification/SessionReplyActionWorker$DroppedEntryWorker;
.super Landroidx/work/CoroutineWorker;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/code/remote/notification/SessionReplyActionWorker;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "DroppedEntryWorker"
.end annotation


# instance fields
.field public final CM:Lg59/m;

.field public final CN:Ljava/lang/Integer;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroidx/work/WorkerParameters;Lg59/m;Ljava/lang/Integer;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Landroidx/work/CoroutineWorker;-><init>(Landroid/content/Context;Landroidx/work/WorkerParameters;)V

    iput-object p3, p0, Lcom/anthropic/claude/code/remote/notification/SessionReplyActionWorker$DroppedEntryWorker;->CM:Lg59/m;

    iput-object p4, p0, Lcom/anthropic/claude/code/remote/notification/SessionReplyActionWorker$DroppedEntryWorker;->CN:Ljava/lang/Integer;

    return-void
.end method


# virtual methods
.method public final H(Lp58/f;)Ljava/lang/Object;
    .locals 4

    :try_start_0
    iget-object v0, p0, Lcom/anthropic/claude/code/remote/notification/SessionReplyActionWorker$DroppedEntryWorker;->CN:Ljava/lang/Integer;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    move-result v0

    sget-object v1, Lg42/bd;->B:Ljava/lang/Object;

    iget-object v1, p0, Lc08/b0;->CF:Landroid/content/Context;

    const/4 v2, 0x0

    const/16 v3, 0xc

    invoke-static {v1, v0, v2, v3}, Lg42/bd;->F(Landroid/content/Context;ILg42/c2;I)Z

    :cond_0
    sget-object v0, Lg59/b1;->B:Lg59/b1;

    const-string v3, "SessionReplyAction: dropped work entry"

    const-string v0, "reason"

    iget-object p0, p0, Lcom/anthropic/claude/code/remote/notification/SessionReplyActionWorker$DroppedEntryWorker;->CM:Lg59/m;

    invoke-static {v0, p0}, Lg04/b;->BC(Ljava/lang/String;Lg59/m;)Lg59/b2;

    move-result-object v0

    filled-new-array {v0}, [Lg59/b2;

    move-result-object v0

    const-string v1, "Log"

    invoke-static {v3, v0, v1}, Lg59/b1;->C(Ljava/lang/String;[Lg59/b2;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    invoke-static {}, Lc08/z;->C()Lc08/x;

    move-result-object v0

    return-object v0

    :catch_1
    move-exception v0

    throw v0
.end method
