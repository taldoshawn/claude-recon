.class public final Lcom/anthropic/claude/notification/AccountCheckWorker;
.super Landroidx/work/CoroutineWorker;
.source "SourceFile"


# static fields
.field public static final CN:Lg16/v;


# instance fields
.field public final CM:Lp69/j;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Li22/bj;

    const/16 v1, 0x12

    invoke-direct {v0, v1}, Li22/bj;-><init>(B)V

    new-instance v1, Lg16/v;

    invoke-direct {v1, v0}, Lg16/v;-><init>(Lp69/g;)V

    sput-object v1, Lcom/anthropic/claude/notification/AccountCheckWorker;->CN:Lg16/v;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroidx/work/WorkerParameters;Lp69/j;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Landroidx/work/CoroutineWorker;-><init>(Landroid/content/Context;Landroidx/work/WorkerParameters;)V

    iput-object p3, p0, Lcom/anthropic/claude/notification/AccountCheckWorker;->CM:Lp69/j;

    return-void
.end method


# virtual methods
.method public final H(Lp58/f;)Ljava/lang/Object;
    .locals 2

    new-instance v0, Ld54/bp4;

    check-cast p1, Lb70/j;

    const/16 v1, 0x15

    invoke-direct {v0, p0, p1, v1}, Ld54/bp4;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {p0, v0}, Lcom/anthropic/claude/notification/AccountCheckWorker;->L(Ld54/bp4;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final L(Ld54/bp4;)Ljava/lang/Object;
    .locals 7

    iget-object v0, p0, Lc08/b0;->CG:Landroidx/work/WorkerParameters;

    iget-object v5, v0, Landroidx/work/WorkerParameters;->C:Lc08/h;

    iget-object v3, p1, Ld54/bp4;->CH:Ljava/lang/Object;

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p1, Ld54/bp4;->CJ:Z

    const/4 v6, 0x1

    if-eqz v0, :cond_0

    iget v5, p1, Ld54/bp4;->CG:I

    iget-object v4, p1, Ld54/bp4;->CK:Ljava/lang/Object;

    check-cast v4, Ljava/lang/String;

    goto :goto_0

    :cond_0
    const-string v0, "account"

    invoke-virtual {v5, v0}, Lc08/h;->G(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    if-nez v4, :cond_1

    new-instance v0, Lc08/v;

    invoke-direct {v0}, Lc08/v;-><init>()V

    return-object v0

    :cond_1
    const-string v0, "earlier_runs"

    const/4 v1, 0x0

    invoke-virtual {v5, v0, v1}, Lc08/h;->D(Ljava/lang/String;I)I

    move-result v5

    new-instance v0, Lk32/c;

    invoke-direct {v0, v4}, Lk32/c;-><init>(Ljava/lang/String;)V

    iput-object v4, p1, Ld54/bp4;->CK:Ljava/lang/Object;

    iput v5, p1, Ld54/bp4;->CG:I

    iput-boolean v6, p1, Ld54/bp4;->CJ:Z

    iget-object v1, p0, Lcom/anthropic/claude/notification/AccountCheckWorker;->CM:Lp69/j;

    invoke-interface {v1, v0, p1}, Lp69/j;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    sget-object v0, Lp59/b;->CF:Lp59/b;

    if-ne v3, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    check-cast v3, Lp80/j;

    if-eqz v3, :cond_4

    const/4 v0, 0x2

    if-lt v5, v0, :cond_3

    const/4 v3, 0x0

    :cond_3
    if-eqz v3, :cond_4

    iget-wide v0, v3, Lp80/j;->CF:J

    add-int/lit8 v2, v5, 0x1

    invoke-static {v4, v2}, Lf89/t;->BM(Ljava/lang/String;I)Lc08/b2;

    move-result-object v2

    invoke-static {v0, v1}, Lp80/j;->P(J)J

    move-result-wide v0

    sget-object v3, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {v2, v0, v1, v3}, Lc08/bg;->L(JLjava/util/concurrent/TimeUnit;)Lc08/bg;

    move-result-object v0

    check-cast v0, Lc08/b2;

    invoke-virtual {v0}, Lc08/bg;->C()Lc08/bh;

    move-result-object v3

    check-cast v3, Lc08/b3;

    iget-object p0, p0, Lc08/b0;->CF:Landroid/content/Context;

    invoke-static {p0}, Lc09/b0;->J(Landroid/content/Context;)Lc09/b0;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "account-check-"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v5, v0, v6, v3}, Lc09/b0;->H(Ljava/lang/String;ILc08/b3;)Lc08/b6;

    :cond_4
    invoke-static {}, Lc08/z;->C()Lc08/x;

    move-result-object v0

    return-object v0
.end method
