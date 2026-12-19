.class public final Lcom/anthropic/claude/wear/phonecompanion/WatchSignInService;
.super Lo10/z;
.source "SourceFile"

# interfaces
.implements Lg16/p;


# static fields
.field public static final JX:J

.field public static final synthetic JZ:I


# instance fields
.field public final CP:Lp51/p;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    sget-wide v0, Lk83/f;->B:J

    sget-object v2, Lp80/j;->CG:Lp80/h;

    const/16 v2, 0x8

    sget-object v3, Lp80/m;->CK:Lp80/m;

    invoke-static {v2, v3}, Lp80/l;->W(ILp80/m;)J

    move-result-wide v2

    invoke-static {v0, v1, v2, v3}, Lp80/j;->B1(JJ)J

    move-result-wide v0

    sput-wide v0, Lcom/anthropic/claude/wear/phonecompanion/WatchSignInService;->JX:J

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Lo10/z;-><init>()V

    new-instance v0, Lk81/s;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lk81/s;-><init>(B)V

    invoke-static {v0}, Lp51/j;->D(Lp69/b;)Lp51/p;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/wear/phonecompanion/WatchSignInService;->CP:Lp51/p;

    return-void
.end method


# virtual methods
.method public final B9(Ljava/lang/String;Lj83/xc;)Ljava/lang/Object;
    .locals 3

    iget-object v0, p2, Lj83/xc;->CG:Ljava/lang/Object;

    invoke-static {v0}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v1, p2, Lj83/xc;->CH:Z

    const/4 v2, 0x1

    if-eqz v1, :cond_0

    iget-object p0, p2, Lj83/xc;->CJ:Ljava/lang/Object;

    move-object p1, p0

    check-cast p1, Ljava/lang/String;

    goto :goto_0

    :cond_0
    invoke-static {p0}, Lo10/x;->D(Landroid/content/Context;)Lo10/v;

    move-result-object p0

    invoke-virtual {p0}, Lo10/v;->BP()Lo09/m;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p2, Lj83/xc;->CJ:Ljava/lang/Object;

    iput-boolean v2, p2, Lj83/xc;->CH:Z

    const/4 v0, 0x0

    invoke-static {p0, v0, p2}, Lm90/jk;->BK(Lo09/m;Lo09/c;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    sget-object p0, Lp59/b;->CF:Lp59/b;

    if-ne v0, p0, :cond_1

    return-object p0

    :cond_1
    :goto_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    check-cast v0, Ljava/lang/Iterable;

    instance-of p0, v0, Ljava/util/Collection;

    const/4 p2, 0x0

    if-eqz p0, :cond_3

    move-object p0, v0

    check-cast p0, Ljava/util/Collection;

    invoke-interface {p0}, Ljava/util/Collection;->isEmpty()Z

    move-result p0

    if-eqz p0, :cond_3

    :cond_2
    move v2, p2

    goto :goto_1

    :cond_3
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_4
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lo10/s;

    invoke-interface {v0}, Lo10/s;->getId()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, p1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_4

    invoke-interface {v0}, Lo10/s;->F()Z

    move-result v0

    if-eqz v0, :cond_4

    :goto_1
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p0

    return-object p0
.end method

.method public final G()Landroid/os/Looper;
    .locals 0

    iget-object p0, p0, Lcom/anthropic/claude/wear/phonecompanion/WatchSignInService;->CP:Lp51/p;

    invoke-virtual {p0}, Lp51/p;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Landroid/os/HandlerThread;

    invoke-virtual {p0}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-object p0
.end method
