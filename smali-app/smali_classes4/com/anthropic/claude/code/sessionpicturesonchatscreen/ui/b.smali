.class public final Lcom/anthropic/claude/code/sessionpicturesonchatscreen/ui/b;
.super Lg51/f;
.source "SourceFile"

# interfaces
.implements Lp69/j;


# instance fields
.field public CH:Z

.field public final synthetic CJ:Lc27/g;

.field public final synthetic CK:Lf38/k;

.field public final synthetic CL:Lf88/mz;

.field public final synthetic CM:Lc27/l;


# direct methods
.method public constructor <init>(Lc27/g;Lf38/k;Lf88/mz;Lc27/l;)V
    .locals 2

    iput-object p1, p0, Lcom/anthropic/claude/code/sessionpicturesonchatscreen/ui/b;->CJ:Lc27/g;

    iput-object p2, p0, Lcom/anthropic/claude/code/sessionpicturesonchatscreen/ui/b;->CK:Lf38/k;

    iput-object p3, p0, Lcom/anthropic/claude/code/sessionpicturesonchatscreen/ui/b;->CL:Lf88/mz;

    iput-object p4, p0, Lcom/anthropic/claude/code/sessionpicturesonchatscreen/ui/b;->CM:Lc27/l;

    const/4 v0, 0x2

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    iget-object v3, p0, Lcom/anthropic/claude/code/sessionpicturesonchatscreen/ui/b;->CK:Lf38/k;

    iget-object v2, v3, Lf38/k;->CL:Lf38/m;

    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p0, Lcom/anthropic/claude/code/sessionpicturesonchatscreen/ui/b;->CH:Z

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/anthropic/claude/code/sessionpicturesonchatscreen/ui/b;->CJ:Lc27/g;

    iget-object v0, v0, Lc27/g;->C:Lc42/d;

    iget-object v0, v0, Lc42/d;->D:Ljava/lang/Throwable;

    instance-of v1, v0, Lcom/anthropic/claude/code/sessionpicturesonchatscreen/ui/CodeSessionImages$NotRead;

    iget-object p1, p0, Lcom/anthropic/claude/code/sessionpicturesonchatscreen/ui/b;->CL:Lf88/mz;

    if-eqz v1, :cond_1

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/anthropic/claude/code/sessionpicturesonchatscreen/ui/b;->CH:Z

    new-instance v0, Lf16/gk;

    const/16 v1, 0x1b

    invoke-direct {v0, v2, p0, v1}, Lf16/gk;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {v2, p1, v0}, Lf38/m;->B(Lf88/mz;Lf16/gk;)Ljava/lang/Object;

    move-result-object p1

    sget-object v0, Lp59/b;->CF:Lp59/b;

    if-ne p1, v0, :cond_0

    return-object v0

    :cond_0
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_4

    iget-object p0, p0, Lcom/anthropic/claude/code/sessionpicturesonchatscreen/ui/b;->CM:Lc27/l;

    invoke-virtual {p0}, Lc27/l;->P()V

    goto :goto_1

    :cond_1
    instance-of v0, v0, Ljava/lang/Exception;

    if-eqz v0, :cond_4

    iget-object p0, v2, Lf38/m;->H:Ljava/util/concurrent/atomic/AtomicReference;

    :goto_0
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v2

    move-object v0, v2

    check-cast v0, Ljava/util/Set;

    invoke-static {v0, p1}, Lp52/bs;->B9(Ljava/util/Set;Ljava/lang/Object;)Ljava/util/LinkedHashSet;

    move-result-object v0

    :cond_2
    invoke-virtual {p0, v2, v0}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_3

    iget-object v0, v3, Lf38/k;->CM:Lc6/x;

    invoke-virtual {v0, p1}, Ld0/b4;->H(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1

    :cond_3
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v1

    if-eq v1, v2, :cond_2

    goto :goto_0

    :cond_4
    :goto_1
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method
