.class public final Lcom/anthropic/claude/chat/SseKeepaliveWorker;
.super Landroidx/work/CoroutineWorker;
.source "SourceFile"


# static fields
.field public static final CM:Lp93/d1;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    sget-object v0, Lp52/bc_;->CF:Lp52/bc_;

    invoke-static {v0}, Lp93/v;->D(Ljava/lang/Object;)Lp93/d1;

    move-result-object v0

    sput-object v0, Lcom/anthropic/claude/chat/SseKeepaliveWorker;->CM:Lp93/d1;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroidx/work/WorkerParameters;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Landroidx/work/CoroutineWorker;-><init>(Landroid/content/Context;Landroidx/work/WorkerParameters;)V

    return-void
.end method


# virtual methods
.method public final H(Lp58/f;)Ljava/lang/Object;
    .locals 2

    new-instance v0, Ld98/d89;

    check-cast p1, Lb70/j;

    const/4 v1, 0x2

    invoke-direct {v0, p0, p1, v1}, Ld98/d89;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {p0, v0}, Lcom/anthropic/claude/chat/SseKeepaliveWorker;->L(Ld98/d89;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final L(Ld98/d89;)Ljava/lang/Object;
    .locals 8

    iget-object v3, p1, Ld98/d89;->CG:Ljava/lang/Object;

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p1, Ld98/d89;->CH:Z

    const-string v4, "Log"

    const/4 v7, 0x0

    if-nez v0, :cond_1

    sget-object v0, Lcom/anthropic/claude/chat/SseKeepaliveWorker;->CM:Lp93/d1;

    invoke-virtual {v0}, Lp93/d1;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Set;

    iget-object v1, p0, Lc08/b0;->CG:Landroidx/work/WorkerParameters;

    iget-object v2, v1, Landroidx/work/WorkerParameters;->B:Ljava/util/UUID;

    invoke-interface {v0, v2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    sget-object v0, Lg59/b1;->B:Lg59/b1;

    const-string v0, "SseKeepaliveWorker: turn ended or process restarted since enqueue, bailing"

    new-array v1, v7, [Lg59/b2;

    invoke-static {v0, v1, v4}, Lg59/b1;->C(Ljava/lang/String;[Lg59/b2;Ljava/lang/String;)V

    invoke-static {}, Lc08/z;->C()Lc08/x;

    move-result-object v0

    return-object v0

    :cond_0
    sget-object v0, Lp80/j;->CG:Lp80/h;

    iget-object v0, v1, Landroidx/work/WorkerParameters;->C:Lc08/h;

    const-string v1, "max_hold_sec"

    const/16 v2, 0x12c

    invoke-virtual {v0, v1, v2}, Lc08/h;->D(Ljava/lang/String;I)I

    move-result v0

    sget-object v1, Lp80/m;->CK:Lp80/m;

    invoke-static {v0, v1}, Lp80/l;->W(ILp80/m;)J

    move-result-wide v5

    sget-object v0, Lg59/b1;->B:Lg59/b1;

    invoke-static {v5, v6, v1}, Lp80/j;->B6(JLp80/m;)J

    move-result-wide v0

    new-instance v2, Ljava/lang/Long;

    invoke-direct {v2, v0, v1}, Ljava/lang/Long;-><init>(J)V

    new-instance v0, Lg59/b2;

    const-string v1, "cap_sec"

    invoke-direct {v0, v1, v2}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    filled-new-array {v0}, [Lg59/b2;

    move-result-object v0

    const-string v1, "SseKeepaliveWorker: holding"

    invoke-static {v1, v0, v4}, Lg59/b1;->C(Ljava/lang/String;[Lg59/b2;Ljava/lang/String;)V

    new-instance v0, Ld98/bb8;

    const/4 v1, 0x3

    invoke-direct {v0, p0, v1}, Ld98/bb8;-><init>(Ljava/lang/Object;B)V

    const/4 v1, 0x1

    iput-boolean v1, p1, Ld98/d89;->CH:Z

    invoke-static {v5, v6, v0, p1}, Lp90/b9;->C2(JLp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v3

    sget-object v0, Lp59/b;->CF:Lp59/b;

    if-ne v3, v0, :cond_1

    return-object v0

    :cond_1
    check-cast v3, Ljava/util/Set;

    if-nez v3, :cond_2

    sget-object v0, Lg59/b1;->B:Lg59/b1;

    const-string v0, "SseKeepaliveWorker: hit cap without being released"

    new-array v1, v7, [Lg59/b2;

    invoke-static {v0, v1, v4}, Lg59/b1;->C(Ljava/lang/String;[Lg59/b2;Ljava/lang/String;)V

    :cond_2
    invoke-static {}, Lc08/z;->C()Lc08/x;

    move-result-object v0

    return-object v0
.end method
