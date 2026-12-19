.class public final Lcom/anthropic/claude/firebase/fcm/PushTokenDeleteWorker;
.super Landroidx/work/CoroutineWorker;
.source "SourceFile"

# interfaces
.implements Lg16/p;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroidx/work/WorkerParameters;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Landroidx/work/CoroutineWorker;-><init>(Landroid/content/Context;Landroidx/work/WorkerParameters;)V

    return-void
.end method


# virtual methods
.method public final H(Lp58/f;)Ljava/lang/Object;
    .locals 2

    new-instance v0, Lh43/bh;

    check-cast p1, Lb70/j;

    const/4 v1, 0x2

    invoke-direct {v0, p0, p1, v1}, Lh43/bh;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {p0, v0}, Lcom/anthropic/claude/firebase/fcm/PushTokenDeleteWorker;->L(Lh43/bh;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final L(Lh43/bh;)Ljava/lang/Object;
    .locals 5

    iget-object v0, p0, Lc08/b0;->CG:Landroidx/work/WorkerParameters;

    iget v0, v0, Landroidx/work/WorkerParameters;->F:I

    iget-object v1, p1, Lh43/bh;->CG:Ljava/lang/Object;

    iget-boolean v2, p1, Lh43/bh;->CH:Z

    const/4 v3, 0x0

    if-eqz v2, :cond_0

    :try_start_0
    invoke-static {v1}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p0

    goto/16 :goto_1

    :cond_0
    invoke-static {v1}, Lp51/j;->F(Ljava/lang/Object;)V

    :try_start_1
    invoke-virtual {p0}, Lcom/anthropic/claude/firebase/fcm/PushTokenDeleteWorker;->M()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-static {}, Lc08/z;->C()Lc08/x;

    move-result-object p0

    return-object p0

    :cond_1
    invoke-static {}, Lg16/p;->J()Lg16/m;

    move-result-object v1

    invoke-virtual {v1}, Lg16/m;->J()Lg16/b2;

    move-result-object v1

    const-class v2, Lg29/d;

    invoke-virtual {v1, v2, v3}, Lg16/b2;->G(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lg29/d;

    invoke-virtual {v1}, Lg29/d;->C()Lg29/b;

    move-result-object v1

    iget-boolean v1, v1, Lg29/b;->B:Z

    if-eqz v1, :cond_2

    iget-object p0, p0, Lc08/b0;->CF:Landroid/content/Context;

    invoke-static {p0}, Lh02/g;->C1(Landroid/content/Context;)V

    invoke-static {}, Lc08/z;->C()Lc08/x;

    move-result-object p0

    return-object p0

    :cond_2
    invoke-static {}, Lg16/p;->J()Lg16/m;

    move-result-object v1

    invoke-virtual {v1}, Lg16/m;->J()Lg16/b2;

    move-result-object v1

    const-class v2, Lh45/w;

    invoke-virtual {v1, v2, v3}, Lg16/b2;->G(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lh45/w;

    invoke-interface {v1}, Lh45/w;->B()Lo09/m;

    move-result-object v1

    const/4 v2, 0x1

    iput-boolean v2, p1, Lh43/bh;->CH:Z

    invoke-static {v1, v3, p1}, Lm90/jk;->BK(Lo09/m;Lo09/c;Lp58/f;)Ljava/lang/Object;

    move-result-object v1
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    sget-object v2, Lp59/b;->CF:Lp59/b;

    if-ne v1, v2, :cond_3

    return-object v2

    :cond_3
    :goto_0
    :try_start_2
    sget-object v1, Lg59/b1;->B:Lg59/b1;

    const-string v1, "push_token_delete.retry_succeeded"

    const-string v2, "attempt"

    new-instance v4, Ljava/lang/Integer;

    invoke-direct {v4, v0}, Ljava/lang/Integer;-><init>(I)V

    invoke-static {v2, v4}, Ljava/util/Collections;->singletonMap(Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/Map;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v1, v2}, Lg59/b1;->V(Ljava/lang/String;Ljava/util/Map;)V

    invoke-virtual {p0}, Lcom/anthropic/claude/firebase/fcm/PushTokenDeleteWorker;->M()Z

    move-result p0

    if-eqz p0, :cond_4

    invoke-static {}, Lg16/p;->J()Lg16/m;

    move-result-object p0

    invoke-virtual {p0}, Lg16/m;->J()Lg16/b2;

    move-result-object p0

    const-class v1, Li92/d;

    invoke-virtual {p0, v1, v3}, Lg16/b2;->G(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Li92/d;

    check-cast p0, Lh44/t;

    invoke-virtual {p0}, Lh44/t;->G()V

    :cond_4
    invoke-static {}, Lc08/z;->C()Lc08/x;

    move-result-object p0
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    return-object p0

    :goto_1
    invoke-interface {p1}, Lp58/f;->getContext()Lp58/k;

    move-result-object p1

    invoke-static {p1}, Lp90/b9;->X(Lp58/k;)V

    const/16 p1, 0x9

    if-ge v0, p1, :cond_5

    new-instance p0, Lc08/w;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    goto :goto_2

    :cond_5
    new-instance p1, Lcom/anthropic/claude/core/telemetry/SilentException;

    invoke-static {p0}, Li3/b;->B4(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p0

    const-string v0, "FCM token deletion failed on every retry ("

    const-string v1, "); the signed-out account\'s pushes may still arrive"

    invoke-static {v0, p0, v1}, Ld54/ss;->N(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    const-string p0, "fcm_token_deletion_given_up"

    invoke-static {p0}, Lp52/v;->S(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p0

    const/4 v0, 0x2

    sget-object v1, Lg59/z;->CG:Lg59/z;

    invoke-static {p1, v1, p0, v0}, Lcom/anthropic/claude/core/telemetry/SilentException;->B(Lcom/anthropic/claude/core/telemetry/SilentException;Lg59/z;Ljava/util/List;I)V

    new-instance p0, Lc08/v;

    invoke-direct {p0}, Lc08/v;-><init>()V

    :goto_2
    return-object p0
.end method

.method public final M()Z
    .locals 5

    .line 1
    const-class v0, Lg56/g;

    .line 2
    .line 3
    const/4 v2, 0x0

    .line 4
    invoke-static {v0, v2}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object v3

    .line 8
    check-cast v3, Lg56/g;

    .line 9
    .line 10
    const-string v0, "PushAccountVeto could not be built or threw in the FCM token delete job; a saved account counted as refused, so it may get no pushes until the app is opened"

    .line 11
    .line 12
    invoke-static {p0, v0}, Lh01/bz;->BM(Lg16/p;Ljava/lang/String;)Lh45/b1;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    check-cast v3, Lg56/b9;

    .line 17
    .line 18
    invoke-virtual {v3}, Lg56/b9;->W()Ljava/util/LinkedHashSet;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-interface {v0}, Ljava/util/Set;->isEmpty()Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    const/4 v4, 0x1

    .line 27
    if-eqz v1, :cond_0

    .line 28
    .line 29
    if-nez p0, :cond_3

    .line 30
    .line 31
    const-string v0, ""

    .line 32
    .line 33
    invoke-virtual {v3, v0}, Lg56/b9;->B5(Ljava/lang/String;)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_3

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    if-nez v1, :cond_3

    .line 45
    .line 46
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    :cond_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    if-eqz v0, :cond_3

    .line 55
    .line 56
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    check-cast v0, Lk32/c;

    .line 61
    .line 62
    iget-object v0, v0, Lk32/c;->B:Ljava/lang/String;

    .line 63
    .line 64
    if-eqz p0, :cond_2

    .line 65
    .line 66
    invoke-virtual {p0}, Lh45/b1;->B()Z

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    if-eq v0, v4, :cond_1

    .line 71
    .line 72
    :cond_2
    :goto_0
    return v4

    .line 73
    :cond_3
    return v2
.end method
