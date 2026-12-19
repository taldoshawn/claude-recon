.class public final Lcom/anthropic/claude/sessions/store/f;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final B:Lj10/k3;

.field public B0:Z

.field public final B1:Lh9/cj;

.field public final B2:Ljava/util/LinkedHashMap;

.field public B3:Ljava/lang/String;

.field public final B4:Ljava/util/ArrayList;

.field public B5:Lj18/mc;

.field public final C:Lp90/b8;

.field public final D:Lj16/b3;

.field public final F:Lj11/w;

.field public final G:Lp90/b8;

.field public final H:Lp93/cf;

.field public final J:Lp69/b;

.field public final K:Lh9/cj;

.field public final L:Lp93/d1;

.field public final M:Lp93/cf;

.field public final N:Lp93/d1;

.field public P:Ljava/lang/String;

.field public final Q:Lp93/cf;

.field public final R:Lp93/d1;

.field public S:Ljava/lang/String;

.field public final T:Lp93/cf;

.field public final V:Lp93/d1;

.field public final W:Lp93/cf;

.field public X:Lp90/cx;

.field public Z:Lj16/b2;


# direct methods
.method public constructor <init>(Lj10/k3;Lp90/b8;Lj16/b3;Lj11/w;Lp90/b8;Lp93/p;Lp93/cf;Lp69/b;)V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/sessions/store/f;->B:Lj10/k3;

    iput-object p2, p0, Lcom/anthropic/claude/sessions/store/f;->C:Lp90/b8;

    iput-object p3, p0, Lcom/anthropic/claude/sessions/store/f;->D:Lj16/b3;

    iput-object p4, p0, Lcom/anthropic/claude/sessions/store/f;->F:Lj11/w;

    iput-object p5, p0, Lcom/anthropic/claude/sessions/store/f;->G:Lp90/b8;

    iput-object p7, p0, Lcom/anthropic/claude/sessions/store/f;->H:Lp93/cf;

    iput-object p8, p0, Lcom/anthropic/claude/sessions/store/f;->J:Lp69/b;

    sget-object v0, Lp85/f;->CK:Lp85/f;

    invoke-static {v0}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/sessions/store/f;->K:Lh9/cj;

    sget-object v0, Lj18/mb;->CH:Lj18/mb;

    invoke-static {v0}, Lp93/v;->D(Ljava/lang/Object;)Lp93/d1;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/sessions/store/f;->L:Lp93/d1;

    invoke-static {v0}, Lp93/v;->G(Lp93/cc;)Lp93/cf;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/sessions/store/f;->M:Lp93/cf;

    const/4 v1, 0x0

    invoke-static {v1}, Lp93/v;->D(Ljava/lang/Object;)Lp93/d1;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/sessions/store/f;->N:Lp93/d1;

    invoke-static {v0}, Lp93/v;->G(Lp93/cc;)Lp93/cf;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/sessions/store/f;->Q:Lp93/cf;

    invoke-static {v1}, Lp93/v;->D(Ljava/lang/Object;)Lp93/d1;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/sessions/store/f;->R:Lp93/d1;

    invoke-static {v0}, Lp93/v;->G(Lp93/cc;)Lp93/cf;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/sessions/store/f;->T:Lp93/cf;

    new-instance v0, Lj18/d93;

    invoke-direct {v0, v1, v1, v1}, Lj18/d93;-><init>(ZZLj18/d92;)V

    invoke-static {v0}, Lp93/v;->D(Ljava/lang/Object;)Lp93/d1;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/sessions/store/f;->V:Lp93/d1;

    invoke-static {v0}, Lp93/v;->G(Lp93/cc;)Lp93/cf;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/sessions/store/f;->W:Lp93/cf;

    new-instance v0, Lj11/cq;

    const/4 v2, 0x1

    invoke-direct {v0, p6, p0, v2}, Lj11/cq;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    const/4 v2, 0x3

    invoke-static {p2, v1, v1, v0, v2}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    sget-object v0, Lp52/b9;->CF:Lp52/b9;

    invoke-static {v0}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/sessions/store/f;->B1:Lh9/cj;

    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object v0, p0, Lcom/anthropic/claude/sessions/store/f;->B2:Ljava/util/LinkedHashMap;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/anthropic/claude/sessions/store/f;->B4:Ljava/util/ArrayList;

    return-void
.end method

.method public static B1()V
    .locals 2

    sget-object v0, Lj4/s;->C:Lf75/q;

    invoke-virtual {v0}, Lf75/q;->Z()Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    :goto_0
    invoke-static {}, Lj4/s;->K()Lj4/l;

    move-result-object v0

    invoke-virtual {v0}, Lj4/l;->M()Z

    move-result v0

    if-eqz v0, :cond_1

    sget-object v1, Lj4/s;->F:Ljava/lang/Object;

    monitor-enter v1

    :try_start_0
    sget-object v0, Lj4/s;->N:Lj4/b;

    invoke-virtual {v0}, Lj4/f;->M()Z

    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v1

    if-eqz v0, :cond_0

    invoke-static {}, Lj4/s;->D()V

    goto :goto_0

    :catchall_0
    move-exception v0

    monitor-exit v1

    throw v0

    :cond_1
    return-void
.end method

.method public static B5(Lj18/cl3;Ljava/lang/String;)Lj16/s;
    .locals 4

    new-instance v2, Lj16/s;

    iget-object v0, p0, Lj18/cl3;->B:Ljava/lang/Throwable;

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v3

    iget-object v0, p0, Lj18/cl3;->C:Ld27/d;

    if-eqz v0, :cond_0

    invoke-static {v0}, Lc68/c4;->C(Ld27/d;)Ljava/lang/String;

    move-result-object v1

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lj18/cl3;->B:Ljava/lang/Throwable;

    invoke-static {v0}, Lc68/m;->D(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v1

    :goto_0
    iget-object v0, p0, Lj18/cl3;->C:Ld27/d;

    if-nez v0, :cond_1

    new-instance v0, Ld27/c;

    iget-object p0, p0, Lj18/cl3;->B:Ljava/lang/Throwable;

    invoke-direct {v0, p0}, Ld27/c;-><init>(Ljava/lang/Throwable;)V

    :cond_1
    invoke-direct {v2, v0, v3, v1, p1}, Lj16/s;-><init>(Ld27/d;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-object v2
.end method

.method public static final G(Lcom/anthropic/claude/sessions/store/f;Lp70/b5;Lj18/mc;)Z
    .locals 2

    invoke-virtual {p0}, Lcom/anthropic/claude/sessions/store/f;->T()Z

    move-result v0

    if-nez v0, :cond_2

    iget v0, p1, Lp70/b5;->CF:I

    add-int/lit8 v1, v0, -0x1

    iput v1, p1, Lp70/b5;->CF:I

    if-lez v0, :cond_2

    iget-object v0, p0, Lcom/anthropic/claude/sessions/store/f;->B5:Lj18/mc;

    const/4 v1, 0x1

    if-ne v0, p2, :cond_0

    return v1

    :cond_0
    invoke-virtual {p0, v1}, Lcom/anthropic/claude/sessions/store/f;->Z(I)Z

    move-result v0

    if-eqz v0, :cond_1

    iput-object p2, p0, Lcom/anthropic/claude/sessions/store/f;->B5:Lj18/mc;

    :cond_1
    return v0

    :cond_2
    const/4 v0, 0x0

    return v0
.end method

.method public static J(Lcom/anthropic/claude/sessions/store/f;Ljava/lang/String;ZIZI)V
    .locals 4

    and-int/lit8 v0, p5, 0x2

    if-eqz v0, :cond_0

    const/4 p2, 0x0

    :cond_0
    and-int/lit8 v0, p5, 0x4

    if-eqz v0, :cond_1

    const/4 p3, 0x1

    :cond_1
    and-int/lit8 v0, p5, 0x8

    if-eqz v0, :cond_2

    const/4 p4, 0x0

    :cond_2
    iget-object v0, p0, Lcom/anthropic/claude/sessions/store/f;->H:Lp93/cf;

    iget-object v0, v0, Lp93/cf;->CF:Lp93/cz;

    invoke-interface {v0}, Lp93/cz;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-virtual {p0}, Lcom/anthropic/claude/sessions/store/f;->W()Z

    move-result v0

    if-eqz v0, :cond_3

    return-void

    :cond_3
    iget-object v2, p0, Lcom/anthropic/claude/sessions/store/f;->F:Lj11/w;

    iget-object v0, v2, Lj11/w;->F:Lp90/cx;

    const/4 v1, 0x0

    if-eqz v0, :cond_4

    invoke-virtual {v0, v1}, Lp90/cm;->J(Ljava/util/concurrent/CancellationException;)V

    :cond_4
    iput-object v1, v2, Lj11/w;->F:Lp90/cx;

    iput v1, v2, Lj11/w;->G:I

    iput-boolean v1, v2, Lj11/w;->H:Z

    move-object v3, p0

    move p0, p3

    move p3, p4

    const/4 p4, 0x1

    invoke-virtual/range {v3 .. v8}, Lcom/anthropic/claude/sessions/store/f;->K(ILjava/lang/String;ZZI)V

    return-void
.end method

.method public static X(Ljava/lang/String;Ljava/lang/String;Lj18/d04;IILjava/lang/Integer;)V
    .locals 8

    const-string v0, "session_event_store_out_of_step"

    filled-new-array {v0, p0}, [Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lp52/v;->T([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    const-string v1, "Code session transcript out of step (SessionEventStore and SessionEventProcessor, CCM-39): SessionEventStore "

    invoke-virtual {v1, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    new-instance v3, Ljava/util/LinkedHashMap;

    invoke-direct {v3}, Ljava/util/LinkedHashMap;-><init>()V

    const-string v1, "event_type"

    invoke-interface {p2}, Lj18/d04;->getType()Ljava/lang/String;

    move-result-object v4

    invoke-interface {v3, v1, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-interface {p2}, Lj18/d04;->G7()Ljava/lang/String;

    move-result-object p2

    const/4 v1, 0x0

    if-nez p2, :cond_0

    const/4 v1, 0x1

    :cond_0
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    const-string v4, "top_level"

    invoke-interface {v3, v4, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "rows_in_list"

    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-interface {v3, v1, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "index_given"

    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-interface {v3, v1, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    if-eqz p5, :cond_1

    invoke-virtual {p5}, Ljava/lang/Number;->intValue()I

    move-result p5

    const-string v1, "index_in_store"

    invoke-static {p5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-interface {v3, v1, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1
    invoke-static {v3}, Lp52/bl;->B5(Ljava/util/Map;)Ljava/util/Map;

    move-result-object v5

    sget-object v1, Lg59/z;->CG:Lg59/z;

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v6, 0x0

    const/16 v7, 0xb8

    invoke-static/range {v0 .. v7}, Lf04/dp;->C8(Ljava/util/List;Lg59/z;Ljava/lang/String;Ljava/lang/Throwable;ZLjava/util/Map;Ljava/lang/Throwable;I)V

    return-void
.end method


# virtual methods
.method public final B(Ljava/util/List;)V
    .locals 5

    new-instance v3, Ljava/util/LinkedHashMap;

    invoke-direct {v3}, Ljava/util/LinkedHashMap;-><init>()V

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    move-object v0, v4

    check-cast v0, Lj18/d04;

    invoke-interface {v0}, Lj18/d04;->G7()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v3, v0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    if-nez v1, :cond_0

    invoke-static {v0, v3}, Lt6/b8;->F(Ljava/lang/String;Ljava/util/LinkedHashMap;)Ljava/util/ArrayList;

    move-result-object v1

    :cond_0
    check-cast v1, Ljava/util/List;

    invoke-interface {v1, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    invoke-virtual {v3}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map$Entry;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    invoke-virtual {p0, v1}, Lcom/anthropic/claude/sessions/store/f;->H(Ljava/lang/String;)Lj16/b1;

    move-result-object v1

    invoke-virtual {v1}, Lj16/b1;->B()Lp83/j;

    move-result-object v2

    check-cast v2, Lp84/b;

    invoke-interface {v2, v0}, Lp83/j;->addAll(Ljava/util/Collection;)Lp83/j;

    move-result-object v0

    invoke-virtual {v1, v0}, Lj16/b1;->C(Lp83/j;)V

    goto :goto_1

    :cond_2
    return-void
.end method

.method public final B0(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lj18/b03;Lj18/b45;Lj10/hx;Lj18/cj7;ZZZZLj18/tt;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anthropic/claude/sessions/store/f;->N:Lp93/d1;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-virtual {v0, v1, p1}, Lp93/d1;->R(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    iput-object p4, p0, Lcom/anthropic/claude/sessions/store/f;->P:Ljava/lang/String;

    .line 11
    .line 12
    new-instance v1, Lj16/b5;

    .line 13
    .line 14
    invoke-direct/range {v1 .. v15}, Lj16/b5;-><init>(Lcom/anthropic/claude/sessions/store/f;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lj18/b03;Lj18/b45;Lj10/hx;Lj18/cj7;ZZZZLj18/tt;)V

    .line 15
    .line 16
    .line 17
    iget-object p0, p0, Lcom/anthropic/claude/sessions/store/f;->G:Lp90/b8;

    .line 18
    .line 19
    const/4 v0, 0x0

    .line 20
    const/4 p1, 0x3

    .line 21
    invoke-static {p0, v0, v0, v1, p1}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final B2(Lj18/mf;)V
    .locals 5

    iget-object v0, p0, Lcom/anthropic/claude/sessions/store/f;->L:Lp93/d1;

    invoke-virtual {v0, p1}, Lp93/d1;->Q(Ljava/lang/Object;)V

    instance-of v0, p1, Lj18/mc;

    if-eqz v0, :cond_0

    iget-object v3, p0, Lcom/anthropic/claude/sessions/store/f;->V:Lp93/d1;

    invoke-virtual {v3}, Lp93/d1;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj18/d93;

    iget-boolean v1, v0, Lj18/d93;->JX:Z

    iget-object v0, v0, Lj18/d93;->K0:Lj18/d92;

    new-instance v2, Lj18/d93;

    const/4 v4, 0x0

    invoke-direct {v2, v1, v4, v0}, Lj18/d93;-><init>(ZZLj18/d92;)V

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v3, v4, v2}, Lp93/d1;->R(Ljava/lang/Object;Ljava/lang/Object;)Z

    :cond_0
    iget-object p0, p0, Lcom/anthropic/claude/sessions/store/f;->D:Lj16/b3;

    invoke-interface {p0, p1}, Lj16/b3;->K0(Lj18/mf;)V

    return-void
.end method

.method public final B3(Lj16/t;Ljava/lang/String;Z)V
    .locals 2

    invoke-interface {p1}, Lj16/t;->MJ()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, Lcom/anthropic/claude/sessions/store/f;->P:Ljava/lang/String;

    invoke-static {v1, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/anthropic/claude/sessions/store/f;->N:Lp93/d1;

    invoke-virtual {v0, v1}, Lp93/d1;->Q(Ljava/lang/Object;)V

    iput-object v1, p0, Lcom/anthropic/claude/sessions/store/f;->P:Ljava/lang/String;

    const/4 v1, 0x1

    :cond_0
    if-nez v1, :cond_1

    const/4 p2, 0x0

    :cond_1
    iget-object p0, p0, Lcom/anthropic/claude/sessions/store/f;->D:Lj16/b3;

    invoke-interface {p0, p1, p2, p3}, Lj16/b3;->GF(Lj16/t;Ljava/lang/String;Z)V

    return-void
.end method

.method public final B4(Ljava/lang/String;Ljava/lang/String;)Lj18/d04;
    .locals 2

    invoke-virtual {p0, p2}, Lcom/anthropic/claude/sessions/store/f;->P(Ljava/lang/String;)Lp83/j;

    move-result-object p2

    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :cond_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    move-object v0, v1

    check-cast v0, Lj18/d04;

    invoke-interface {v0}, Lj18/d04;->getId()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, p1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    :cond_1
    check-cast v1, Lj18/d04;

    if-nez v1, :cond_5

    invoke-virtual {p0}, Lcom/anthropic/claude/sessions/store/f;->R()Ljava/util/List;

    move-result-object p0

    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_3

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    move-object v0, v1

    check-cast v0, Lj18/b09;

    iget-object v0, v0, Lj18/b09;->B:Lj18/b01;

    iget-object v0, v0, Lj18/b01;->JX:Ljava/lang/String;

    invoke-static {v0, p1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    :cond_3
    check-cast v1, Lj18/b09;

    if-eqz v1, :cond_4

    iget-object v0, v1, Lj18/b09;->B:Lj18/b01;

    return-object v0

    :cond_4
    const/4 v0, 0x0

    return-object v0

    :cond_5
    return-object v1
.end method

.method public final C()Lp83/j;
    .locals 3

    invoke-virtual {p0}, Lcom/anthropic/claude/sessions/store/f;->Q()Lp83/l;

    move-result-object v2

    sget-object v0, Lp84/k;->CG:Lp84/k;

    invoke-virtual {v0}, Lp84/k;->builder()Lp84/f;

    move-result-object p0

    const/4 v0, 0x0

    invoke-interface {v2, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj16/b1;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lj16/b1;->B()Lp83/j;

    move-result-object v0

    invoke-virtual {p0, v0}, Lp84/f;->addAll(Ljava/util/Collection;)Z

    :cond_0
    invoke-interface {v2}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_1
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map$Entry;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj16/b1;

    if-eqz v1, :cond_1

    invoke-virtual {v0}, Lj16/b1;->B()Lp83/j;

    move-result-object v0

    invoke-virtual {p0, v0}, Lp84/f;->addAll(Ljava/util/Collection;)Z

    goto :goto_0

    :cond_2
    invoke-virtual {p0}, Lp84/f;->G()Lp83/j;

    move-result-object v0

    return-object v0
.end method

.method public final D(Lj18/dd8;)V
    .locals 3

    invoke-static {}, Lcom/anthropic/claude/sessions/store/f;->B1()V

    invoke-static {}, Lj4/s;->K()Lj4/l;

    move-result-object v0

    instance-of v1, v0, Lj4/f;

    if-eqz v1, :cond_0

    check-cast v0, Lj4/f;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_1

    const/4 v1, 0x0

    invoke-virtual {v0, v1, v1}, Lj4/f;->B9(Lp69/g;Lp69/g;)Lj4/f;

    move-result-object v2

    if-eqz v2, :cond_1

    :try_start_0
    invoke-virtual {v2}, Lj4/l;->N()Lj4/l;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    invoke-virtual {p0, p1}, Lcom/anthropic/claude/sessions/store/f;->L(Lj18/dd8;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :try_start_2
    invoke-static {v0}, Lj4/l;->W(Lj4/l;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    invoke-static {v2}, Ld98/fq;->Z(Lj4/f;)V

    return-void

    :catchall_0
    move-exception v0

    goto :goto_1

    :catchall_1
    move-exception v1

    :try_start_3
    invoke-static {v0}, Lj4/l;->W(Lj4/l;)V

    throw v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :goto_1
    :try_start_4
    throw v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    :catchall_2
    move-exception v0

    invoke-virtual {v2}, Lj4/f;->D()V

    throw v0

    :cond_1
    const-string v0, "Cannot create a mutable snapshot of a read-only snapshot"

    invoke-static {v0}, Lp99/d;->Q(Ljava/lang/String;)V

    return-void
.end method

.method public final F(Ljava/lang/String;Ljava/util/List;Lp69/b;Lh91/cl;)Ljava/lang/Object;
    .locals 9

    iget-object v3, p4, Lh91/cl;->CH:Ljava/lang/Object;

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-byte v0, p4, Lh91/cl;->CK:B

    const/4 v1, 0x1

    const/4 v8, 0x2

    if-eqz v0, :cond_1

    iget-object v5, p4, Lh91/cl;->CM:Ljava/lang/Object;

    check-cast v5, Lp70/b5;

    if-eq v0, v1, :cond_0

    return-object v3

    :cond_0
    iget-object p3, p4, Lh91/cl;->CJ:Ljava/lang/Object;

    check-cast p3, Lp69/b;

    iget-object p2, p4, Lh91/cl;->CL:Ljava/lang/Object;

    check-cast p2, Ljava/util/List;

    iget-object p1, p4, Lh91/cl;->CG:Ljava/lang/Object;

    check-cast p1, Ljava/lang/String;

    goto :goto_0

    :cond_1
    new-instance v5, Lp70/b5;

    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    iput v8, v5, Lp70/b5;->CF:I

    :cond_2
    :goto_0
    iget-object v4, p0, Lcom/anthropic/claude/sessions/store/f;->M:Lp93/cf;

    iget-object v0, v4, Lp93/cf;->CF:Lp93/cz;

    invoke-interface {v0}, Lp93/cz;->getValue()Ljava/lang/Object;

    move-result-object v3

    instance-of v0, v3, Lj18/mc;

    if-eqz v0, :cond_3

    check-cast v3, Lj18/mc;

    goto :goto_1

    :cond_3
    const/4 v3, 0x0

    :goto_1
    sget-object v6, Lp59/b;->CF:Lp59/b;

    if-nez v3, :cond_4

    invoke-virtual {p0}, Lcom/anthropic/claude/sessions/store/f;->T()Z

    move-result v0

    if-nez v0, :cond_5

    new-instance v0, Lcom/anthropic/claude/sessions/store/d;

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    invoke-direct/range {v0 .. v5}, Lcom/anthropic/claude/sessions/store/d;-><init>(Lcom/anthropic/claude/sessions/store/f;Ljava/lang/String;Ljava/util/List;Lp69/b;Lp70/b5;)V

    const/4 v1, 0x0

    iput-object v1, p4, Lh91/cl;->CG:Ljava/lang/Object;

    iput-object v1, p4, Lh91/cl;->CL:Ljava/lang/Object;

    iput-object v1, p4, Lh91/cl;->CJ:Ljava/lang/Object;

    iput-object v1, p4, Lh91/cl;->CM:Ljava/lang/Object;

    iput-byte v8, p4, Lh91/cl;->CK:B

    invoke-static {v0, p4}, Lp90/b9;->T(Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object p4

    if-eq p4, v6, :cond_7

    return-object p4

    :cond_4
    invoke-static {p0, v5, v3}, Lcom/anthropic/claude/sessions/store/f;->G(Lcom/anthropic/claude/sessions/store/f;Lp70/b5;Lj18/mc;)Z

    move-result v0

    if-nez v0, :cond_6

    :cond_5
    sget-object v0, Lj18/dj5;->CH:Lj18/dj5;

    return-object v0

    :cond_6
    new-instance v7, Li92/h;

    invoke-direct {v7, v3, v1}, Li92/h;-><init>(Ljava/lang/Object;B)V

    iput-object p1, p4, Lh91/cl;->CG:Ljava/lang/Object;

    iput-object p2, p4, Lh91/cl;->CL:Ljava/lang/Object;

    iput-object p3, p4, Lh91/cl;->CJ:Ljava/lang/Object;

    iput-object v5, p4, Lh91/cl;->CM:Ljava/lang/Object;

    iput-byte v1, p4, Lh91/cl;->CK:B

    invoke-static {v4, v7, p4}, Lp93/v;->B7(Lp93/p;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v6, :cond_2

    :cond_7
    return-object v6
.end method

.method public final H(Ljava/lang/String;)Lj16/b1;
    .locals 2

    invoke-virtual {p0}, Lcom/anthropic/claude/sessions/store/f;->Q()Lp83/l;

    move-result-object v0

    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lj16/b1;

    if-nez v1, :cond_0

    new-instance v1, Lj16/b1;

    invoke-direct {v1}, Lj16/b1;-><init>()V

    invoke-virtual {p0}, Lcom/anthropic/claude/sessions/store/f;->Q()Lp83/l;

    move-result-object v0

    invoke-interface {v0, p1, v1}, Lp83/l;->BB(Ljava/lang/Object;Ljava/lang/Object;)Lp83/l;

    move-result-object p1

    iget-object p0, p0, Lcom/anthropic/claude/sessions/store/f;->K:Lh9/cj;

    invoke-virtual {p0, p1}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    :cond_0
    return-object v1
.end method

.method public final K(ILjava/lang/String;ZZI)V
    .locals 8

    new-instance v0, Lj16/b2;

    invoke-direct {v0, p2, p3, p4, p1}, Lj16/b2;-><init>(Ljava/lang/String;ZZI)V

    iput-object v0, p0, Lcom/anthropic/claude/sessions/store/f;->Z:Lj16/b2;

    const/4 v7, 0x0

    iput-boolean v7, p0, Lcom/anthropic/claude/sessions/store/f;->B0:Z

    iget-object v0, p0, Lcom/anthropic/claude/sessions/store/f;->X:Lp90/cx;

    if-eqz v0, :cond_0

    invoke-virtual {v0, v7}, Lp90/cm;->J(Ljava/util/concurrent/CancellationException;)V

    :cond_0
    :try_start_0
    iget-object v0, p0, Lcom/anthropic/claude/sessions/store/f;->B:Lj10/k3;

    invoke-virtual {p0}, Lcom/anthropic/claude/sessions/store/f;->C()Lp83/j;

    move-result-object v6

    check-cast v0, Lj10/l6;

    move-object v1, p2

    move v2, p3

    move v3, p1

    move v4, p4

    move v5, p5

    invoke-virtual/range {v0 .. v6}, Lj10/l6;->P(Ljava/lang/String;ZIZILp83/j;)Lp93/p;

    move-result-object p2
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    new-instance v0, Li55/m;

    const/16 v1, 0x8

    invoke-direct {v0, p2, p0, v1}, Li55/m;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    iget-object v1, p0, Lcom/anthropic/claude/sessions/store/f;->C:Lp90/b8;

    const/4 v2, 0x3

    invoke-static {v1, v7, v7, v0, v2}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/sessions/store/f;->X:Lp90/cx;

    return-void

    :catch_0
    move-exception v1

    new-instance v0, Lj18/mc;

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/16 v5, 0xc

    invoke-direct/range {v0 .. v5}, Lj18/mc;-><init>(Ljava/lang/Throwable;ZLd32/b;Ld27/b;I)V

    invoke-virtual {p0, v0}, Lcom/anthropic/claude/sessions/store/f;->B2(Lj18/mf;)V

    return-void
.end method

.method public final L(Lj18/dd8;)V
    .locals 42

    move-object/from16 v8, p1

    if-eqz p1, :cond_55

    instance-of v0, v8, Lj18/d96;

    move-object/from16 v10, p0

    iget-object v4, v10, Lcom/anthropic/claude/sessions/store/f;->B1:Lh9/cj;

    iget-object v3, v10, Lcom/anthropic/claude/sessions/store/f;->V:Lp93/d1;

    iget-object v11, v10, Lcom/anthropic/claude/sessions/store/f;->F:Lj11/w;

    iget-object v9, v10, Lcom/anthropic/claude/sessions/store/f;->D:Lj16/b3;

    const/4 v7, 0x1

    const/4 v13, 0x0

    const/16 v14, 0x13

    const/16 v15, 0xa

    if-eqz v0, :cond_8

    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/sessions/store/f;->N()V

    check-cast v8, Lj18/d96;

    iget-object v12, v8, Lj18/d96;->JZ:Ld27/d;

    iget-object v5, v8, Lj18/d96;->K6:Ljava/util/List;

    iget-object v6, v8, Lj18/d96;->JX:Ljava/util/List;

    invoke-virtual {v10, v6}, Lcom/anthropic/claude/sessions/store/f;->B(Ljava/util/List;)V

    invoke-virtual {v4, v5}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    iget-object v0, v8, Lj18/d96;->K1:Lj18/d79;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v1, Lj18/d79;->CH:Lj18/d79;

    if-eq v0, v1, :cond_0

    sget-object v1, Lj18/d79;->CJ:Lj18/d79;

    if-ne v0, v1, :cond_1

    :cond_0
    iget v0, v8, Lj18/d96;->K0:I

    if-ne v0, v7, :cond_1

    new-instance v0, Lj18/d93;

    invoke-direct {v0, v13, v13, v13}, Lj18/d93;-><init>(ZZLj18/d92;)V

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v3, v13, v0}, Lp93/d1;->R(Ljava/lang/Object;Ljava/lang/Object;)Z

    :cond_1
    iget-object v0, v8, Lj18/d96;->K5:Ljava/lang/String;

    if-eqz v0, :cond_2

    invoke-interface {v9, v0}, Lj16/b3;->KF(Ljava/lang/String;)V

    :cond_2
    new-instance v3, Ljava/util/ArrayList;

    invoke-static {v5, v15}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    move-result v0

    invoke-direct {v3, v0}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v16

    :goto_0
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj18/b09;

    iget-object v0, v0, Lj18/b09;->B:Lj18/b01;

    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_3
    invoke-static {v6, v3}, Lp52/b2;->CZ(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/ArrayList;

    move-result-object v1

    iget v2, v8, Lj18/d96;->K0:I

    iget-object v3, v8, Lj18/d96;->K1:Lj18/d79;

    const/4 v4, 0x0

    if-eqz v12, :cond_4

    const/4 v4, 0x1

    :cond_4
    iget-boolean v5, v8, Lj18/d96;->K4:Z

    iget-object v6, v8, Lj18/d96;->K7:Ljava/util/List;

    iget-object v7, v8, Lj18/d96;->K8:Ljava/util/List;

    move-object v0, v9

    invoke-interface/range {v0 .. v7}, Lj16/b3;->B3(Ljava/util/ArrayList;ILj18/d79;ZZLjava/util/List;Ljava/util/List;)V

    iget-object v0, v8, Lj18/d96;->K3:Ljava/lang/String;

    iget-object v1, v8, Lj18/d96;->K2:Ljava/lang/String;

    if-eqz v0, :cond_5

    invoke-interface {v9, v0, v1}, Lj16/b3;->NS(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_1

    :cond_5
    if-eqz v1, :cond_6

    invoke-interface {v9, v1}, Lj16/b3;->FT(Ljava/lang/String;)V

    :cond_6
    :goto_1
    if-eqz v12, :cond_28

    invoke-static {v12}, Lj69/h;->P(Ld27/d;)Ld32/b;

    move-result-object v3

    if-eqz v3, :cond_7

    new-instance v0, Lj10/l;

    invoke-direct {v0, v14}, Lj10/l;-><init>(B)V

    new-instance v1, Lj16/z;

    invoke-direct {v1, v10, v13}, Lj16/z;-><init>(Lcom/anthropic/claude/sessions/store/f;B)V

    new-instance v2, Lj10/d;

    const/16 v4, 0x9

    invoke-direct {v2, v10, v12, v4}, Lj10/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-virtual {v11, v3, v0, v1, v2}, Lj11/w;->G(Ld32/b;Lp69/g;Lp69/b;Lp69/g;)V

    return-void

    :cond_7
    invoke-interface {v9, v12}, Lj16/b3;->MH(Ld27/d;)V

    return-void

    :cond_8
    instance-of v0, v8, Lj18/d89;

    if-eqz v0, :cond_9

    iget-boolean v2, v10, Lcom/anthropic/claude/sessions/store/f;->B0:Z

    new-instance v0, Lj18/mc;

    new-instance v1, Lcom/anthropic/claude/sessions/store/ElevatedAuthRequiredException;

    check-cast v8, Lj18/d89;

    iget-object v8, v8, Lj18/d89;->JX:Ld32/b;

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "Elevated auth required: "

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-direct {v1, v3}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    move-object v3, v8

    const/4 v4, 0x0

    const/16 v5, 0x8

    invoke-direct/range {v0 .. v5}, Lj18/mc;-><init>(Ljava/lang/Throwable;ZLd32/b;Ld27/b;I)V

    new-instance v1, Lj10/l;

    invoke-direct {v1, v14}, Lj10/l;-><init>(B)V

    new-instance v2, Lj16/z;

    invoke-direct {v2, v10, v7}, Lj16/z;-><init>(Lcom/anthropic/claude/sessions/store/f;B)V

    new-instance v3, Lj10/d;

    invoke-direct {v3, v10, v0, v15}, Lj10/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-virtual {v11, v8, v1, v2, v3}, Lj11/w;->G(Ld32/b;Lp69/g;Lp69/b;Lp69/g;)V

    return-void

    :cond_9
    instance-of v0, v8, Lj18/d93;

    if-eqz v0, :cond_a

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v3, v13, v8}, Lp93/d1;->R(Ljava/lang/Object;Ljava/lang/Object;)Z

    return-void

    :cond_a
    instance-of v0, v8, Lj18/d99;

    iget-object v5, v10, Lcom/anthropic/claude/sessions/store/f;->N:Lp93/d1;

    if-eqz v0, :cond_f

    check-cast v8, Lj18/d99;

    iget-object v0, v8, Lj18/d99;->B:Lj18/b09;

    iget-object v3, v0, Lj18/b09;->B:Lj18/b01;

    invoke-virtual {v10, v13}, Lcom/anthropic/claude/sessions/store/f;->P(Ljava/lang/String;)Lp83/j;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_c

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v16

    :cond_b
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_c

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj18/d04;

    invoke-interface {v0}, Lj18/d04;->getId()Ljava/lang/String;

    move-result-object v0

    iget-object v1, v3, Lj18/b01;->JX:Ljava/lang/String;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_b

    goto/16 :goto_7

    :cond_c
    invoke-virtual {v5, v13}, Lp93/d1;->Q(Ljava/lang/Object;)V

    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/sessions/store/f;->R()Ljava/util/List;

    move-result-object v0

    new-instance v10, Ljava/util/ArrayList;

    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v16

    :cond_d
    :goto_2
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_e

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    move-object v0, v5

    check-cast v0, Lj18/b09;

    iget-object v0, v0, Lj18/b09;->B:Lj18/b01;

    iget-object v0, v0, Lj18/b01;->JX:Ljava/lang/String;

    iget-object v1, v3, Lj18/b01;->JX:Ljava/lang/String;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_d

    invoke-virtual {v10, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_e
    iget-object v0, v8, Lj18/d99;->B:Lj18/b09;

    invoke-static {v10, v0}, Lp52/b2;->D0(Ljava/util/Collection;Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object v0

    invoke-virtual {v4, v0}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    invoke-interface {v9, v3}, Lj16/b3;->KV(Lj18/d04;)V

    return-void

    :cond_f
    instance-of v0, v8, Lj18/d98;

    if-eqz v0, :cond_17

    check-cast v8, Lj18/d98;

    iget-object v3, v8, Lj18/d98;->C:Lj18/d04;

    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/sessions/store/f;->R()Ljava/util/List;

    move-result-object v0

    if-eqz v0, :cond_10

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_14

    :cond_10
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v16

    :cond_11
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_14

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj18/b09;

    iget-object v0, v0, Lj18/b09;->B:Lj18/b01;

    iget-object v0, v0, Lj18/b01;->JX:Ljava/lang/String;

    invoke-interface {v3}, Lj18/d04;->getId()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_11

    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/sessions/store/f;->R()Ljava/util/List;

    move-result-object v0

    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v16

    :cond_12
    :goto_3
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_13

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    move-object v0, v6

    check-cast v0, Lj18/b09;

    iget-object v0, v0, Lj18/b09;->B:Lj18/b01;

    iget-object v0, v0, Lj18/b01;->JX:Ljava/lang/String;

    invoke-interface {v3}, Lj18/d04;->getId()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_12

    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_3

    :cond_13
    invoke-virtual {v4, v5}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    iget v0, v8, Lj18/d98;->B:I

    invoke-virtual {v10, v0, v3}, Lcom/anthropic/claude/sessions/store/f;->S(ILj18/d04;)V

    return-void

    :cond_14
    instance-of v4, v3, Lj18/b01;

    if-eqz v4, :cond_15

    move-object v0, v3

    check-cast v0, Lj18/b01;

    iget-object v1, v0, Lj18/b01;->K0:Ljava/lang/String;

    const-string v2, "user"

    invoke-static {v1, v2}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_15

    iget-boolean v0, v0, Lj18/b01;->LF:Z

    if-nez v0, :cond_15

    invoke-virtual {v5}, Lp93/d1;->getValue()Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_15

    invoke-virtual {v5, v13}, Lp93/d1;->Q(Ljava/lang/Object;)V

    :cond_15
    if-eqz v4, :cond_16

    move-object v0, v3

    check-cast v0, Lj18/b01;

    iget-boolean v1, v0, Lj18/b01;->K2:Z

    if-eqz v1, :cond_16

    invoke-interface {v9, v0}, Lj16/b3;->B5(Lj18/b01;)V

    :cond_16
    iget v0, v8, Lj18/d98;->B:I

    invoke-virtual {v10, v0, v3}, Lcom/anthropic/claude/sessions/store/f;->S(ILj18/d04;)V

    invoke-interface {v9, v3}, Lj16/b3;->KV(Lj18/d04;)V

    return-void

    :cond_17
    instance-of v0, v8, Lj18/dc1;

    if-eqz v0, :cond_1d

    check-cast v8, Lj18/dc1;

    iget v4, v8, Lj18/dc1;->B:I

    iget-object v2, v8, Lj18/dc1;->C:Lj18/d04;

    invoke-interface {v2}, Lj18/d04;->G7()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v10, v0}, Lcom/anthropic/claude/sessions/store/f;->H(Ljava/lang/String;)Lj16/b1;

    move-result-object v7

    invoke-virtual {v7}, Lj16/b1;->B()Lp83/j;

    move-result-object v6

    invoke-static {v6, v4}, Lp52/b2;->C4(Ljava/util/List;I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj18/d04;

    const/4 v1, 0x0

    if-eqz v0, :cond_18

    invoke-interface {v0}, Lj18/d04;->getId()Ljava/lang/String;

    move-result-object v1

    :cond_18
    invoke-interface {v2}, Lj18/d04;->getId()Ljava/lang/String;

    move-result-object v0

    invoke-static {v1, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    move v10, v4

    if-nez v0, :cond_1a

    move-object v0, v6

    check-cast v0, Lp84/b;

    invoke-virtual {v0, v13}, Lp52/h;->listIterator(I)Ljava/util/ListIterator;

    move-result-object v16

    const/4 v10, 0x0

    :goto_4
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_19

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj18/d04;

    invoke-interface {v0}, Lj18/d04;->getId()Ljava/lang/String;

    move-result-object v0

    invoke-interface {v2}, Lj18/d04;->getId()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1a

    add-int/lit8 v10, v10, 0x1

    goto :goto_4

    :cond_19
    const/4 v10, -0x1

    :cond_1a
    if-gez v10, :cond_1b

    check-cast v6, Lp52/b;

    invoke-virtual {v6}, Lp52/b;->B()I

    move-result v3

    const-string v0, "replace_dropped"

    const-string v1, "dropped an update for a row it does not show; that row (often a tool call waiting for its result) stays missing or out of date until the transcript is next loaded from history"

    const/4 v5, 0x0

    invoke-static/range {v0 .. v5}, Lcom/anthropic/claude/sessions/store/f;->X(Ljava/lang/String;Ljava/lang/String;Lj18/d04;IILjava/lang/Integer;)V

    const/4 v0, 0x0

    goto :goto_5

    :cond_1b
    if-eq v10, v4, :cond_1c

    move-object v0, v6

    check-cast v0, Lp52/b;

    invoke-virtual {v0}, Lp52/b;->B()I

    move-result v3

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    const-string v0, "replace_found_by_id"

    const-string v1, "was asked to update a row at a position that does not hold it, so it found the row by id and updated it there; nothing was lost"

    invoke-static/range {v0 .. v5}, Lcom/anthropic/claude/sessions/store/f;->X(Ljava/lang/String;Ljava/lang/String;Lj18/d04;IILjava/lang/Integer;)V

    :cond_1c
    move-object v0, v6

    check-cast v0, Lp84/b;

    invoke-interface {v0, v10, v2}, Lp83/j;->set(ILjava/lang/Object;)Lp83/j;

    move-result-object v0

    invoke-virtual {v7, v0}, Lj16/b1;->C(Lp83/j;)V

    invoke-interface {v6, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj18/d04;

    :goto_5
    if-eqz v0, :cond_28

    iget-object v1, v8, Lj18/dc1;->C:Lj18/d04;

    invoke-interface {v9, v0, v1}, Lj16/b3;->MX(Lj18/d04;Lj18/d04;)V

    return-void

    :cond_1d
    instance-of v0, v8, Lj18/dc0;

    if-eqz v0, :cond_21

    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/sessions/store/f;->Q()Lp83/l;

    move-result-object v0

    invoke-interface {v0, v13}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lj16/b1;

    if-eqz v3, :cond_1e

    invoke-virtual {v3}, Lj16/b1;->B()Lp83/j;

    move-result-object v0

    new-instance v1, Lj03/bw;

    const/4 v2, 0x6

    invoke-direct {v1, v8, v2}, Lj03/bw;-><init>(Ljava/lang/Object;B)V

    check-cast v0, Lp84/b;

    invoke-interface {v0, v1}, Lp83/j;->BS(Lp69/g;)Lp83/j;

    move-result-object v0

    invoke-virtual {v3, v0}, Lj16/b1;->C(Lp83/j;)V

    :cond_1e
    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/sessions/store/f;->R()Ljava/util/List;

    move-result-object v0

    new-instance v10, Ljava/util/ArrayList;

    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v16

    :cond_1f
    :goto_6
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_20

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    move-object v0, v3

    check-cast v0, Lj18/b09;

    iget-object v0, v0, Lj18/b09;->B:Lj18/b01;

    iget-object v0, v0, Lj18/b01;->JX:Ljava/lang/String;

    move-object v1, v8

    check-cast v1, Lj18/dc0;

    iget-object v1, v1, Lj18/dc0;->B:Ljava/lang/String;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1f

    invoke-virtual {v10, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_6

    :cond_20
    invoke-virtual {v4, v10}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    check-cast v8, Lj18/dc0;

    iget-boolean v0, v8, Lj18/dc0;->C:Z

    if-eqz v0, :cond_28

    invoke-interface {v9}, Lj16/b3;->BZ()V

    return-void

    :cond_21
    instance-of v0, v8, Lj18/dd1;

    if-eqz v0, :cond_22

    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/sessions/store/f;->N()V

    check-cast v8, Lj18/dd1;

    iget-object v0, v8, Lj18/dd1;->B:Ljava/lang/String;

    iget-object v1, v10, Lcom/anthropic/claude/sessions/store/f;->S:Ljava/lang/String;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_28

    iget-object v0, v8, Lj18/dd1;->B:Ljava/lang/String;

    iput-object v0, v10, Lcom/anthropic/claude/sessions/store/f;->S:Ljava/lang/String;

    new-instance v0, Lj18/d93;

    invoke-direct {v0, v13, v13, v13}, Lj18/d93;-><init>(ZZLj18/d92;)V

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v3, v13, v0}, Lp93/d1;->R(Ljava/lang/Object;Ljava/lang/Object;)Z

    iget-object v0, v8, Lj18/dd1;->B:Ljava/lang/String;

    invoke-interface {v9, v0}, Lj16/b3;->M2(Ljava/lang/String;)V

    return-void

    :cond_22
    instance-of v0, v8, Lj18/dc4;

    if-eqz v0, :cond_24

    check-cast v8, Lj18/dc4;

    iget-object v0, v8, Lj18/dc4;->B:Lj18/mf;

    instance-of v1, v0, Lj18/m8;

    if-eqz v1, :cond_23

    iput-boolean v7, v10, Lcom/anthropic/claude/sessions/store/f;->B0:Z

    :cond_23
    invoke-virtual {v10, v0}, Lcom/anthropic/claude/sessions/store/f;->B2(Lj18/mf;)V

    return-void

    :cond_24
    instance-of v0, v8, Lj18/db8;

    if-eqz v0, :cond_25

    invoke-interface {v9}, Lj16/b3;->NN()V

    return-void

    :cond_25
    instance-of v0, v8, Lj18/dc2;

    if-eqz v0, :cond_26

    check-cast v8, Lj18/dc2;

    iget-object v0, v8, Lj18/dc2;->B:Ljava/lang/Boolean;

    iget-object v1, v8, Lj18/dc2;->C:Lj18/f09;

    invoke-interface {v9, v0, v1}, Lj16/b3;->KL(Ljava/lang/Boolean;Lj18/f09;)V

    return-void

    :cond_26
    instance-of v0, v8, Lj18/d86;

    if-eqz v0, :cond_2a

    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/sessions/store/f;->V()Z

    move-result v0

    if-eqz v0, :cond_27

    iget-object v0, v10, Lcom/anthropic/claude/sessions/store/f;->B4:Ljava/util/ArrayList;

    invoke-virtual {v0, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_27
    check-cast v8, Lj18/d86;

    iget-object v0, v8, Lj18/d86;->B:Ljava/lang/String;

    iget-object v1, v10, Lcom/anthropic/claude/sessions/store/f;->B3:Ljava/lang/String;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_29

    :cond_28
    :goto_7
    return-void

    :cond_29
    iput-object v13, v10, Lcom/anthropic/claude/sessions/store/f;->B3:Ljava/lang/String;

    iget-boolean v0, v8, Lj18/d86;->C:Z

    invoke-interface {v9, v0}, Lj16/b3;->J7(Z)V

    return-void

    :cond_2a
    instance-of v0, v8, Lj18/d83;

    if-eqz v0, :cond_2b

    check-cast v8, Lj18/d83;

    iget-boolean v0, v8, Lj18/d83;->B:Z

    invoke-interface {v9, v0}, Lj16/b3;->MK(Z)V

    return-void

    :cond_2b
    instance-of v0, v8, Lj18/d87;

    if-eqz v0, :cond_2c

    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/sessions/store/f;->N()V

    new-instance v0, Lj18/d93;

    invoke-direct {v0, v13, v13, v13}, Lj18/d93;-><init>(ZZLj18/d92;)V

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v3, v13, v0}, Lp93/d1;->R(Ljava/lang/Object;Ljava/lang/Object;)Z

    check-cast v8, Lj18/d87;

    iget-boolean v0, v8, Lj18/d87;->B:Z

    invoke-interface {v9, v0}, Lj16/b3;->KQ(Z)V

    return-void

    :cond_2c
    instance-of v0, v8, Lj18/db3;

    if-eqz v0, :cond_2d

    check-cast v8, Lj18/db3;

    iget-object v0, v8, Lj18/db3;->B:Lj18/b53;

    invoke-interface {v9, v0}, Lj16/b3;->GB(Lj18/b53;)V

    return-void

    :cond_2d
    instance-of v0, v8, Lj18/db4;

    if-eqz v0, :cond_2e

    check-cast v8, Lj18/db4;

    iget-object v0, v8, Lj18/db4;->B:Ljava/lang/String;

    invoke-interface {v9, v0}, Lj16/b3;->H9(Ljava/lang/String;)V

    return-void

    :cond_2e
    instance-of v0, v8, Lj18/db1;

    if-eqz v0, :cond_2f

    check-cast v8, Lj18/db1;

    iget-object v0, v8, Lj18/db1;->B:Lj18/b45;

    invoke-interface {v9, v0}, Lj16/b3;->MN(Lj18/b45;)V

    return-void

    :cond_2f
    instance-of v0, v8, Lj18/db2;

    if-eqz v0, :cond_30

    check-cast v8, Lj18/db2;

    iget-object v0, v8, Lj18/db2;->B:Lj18/b45;

    invoke-interface {v9, v0}, Lj16/b3;->GP(Lj18/b45;)V

    return-void

    :cond_30
    instance-of v0, v8, Lj18/dc3;

    if-eqz v0, :cond_31

    check-cast v8, Lj18/dc3;

    iget-object v0, v8, Lj18/dc3;->B:Ljava/util/List;

    iget-object v1, v8, Lj18/dc3;->C:Ljava/util/Set;

    invoke-interface {v9, v0, v1}, Lj16/b3;->KR(Ljava/util/List;Ljava/util/Set;)V

    return-void

    :cond_31
    instance-of v0, v8, Lj18/d81;

    if-eqz v0, :cond_32

    check-cast v8, Lj18/d81;

    iget-object v0, v8, Lj18/d81;->B:Ljava/lang/String;

    invoke-interface {v9, v0}, Lj16/b3;->D9(Ljava/lang/String;)V

    return-void

    :cond_32
    instance-of v0, v8, Lj18/d97;

    if-eqz v0, :cond_33

    check-cast v8, Lj18/d97;

    iget-object v0, v8, Lj18/d97;->B:Ljava/lang/String;

    invoke-interface {v9, v0}, Lj16/b3;->G4(Ljava/lang/String;)V

    return-void

    :cond_33
    instance-of v0, v8, Lj18/d80;

    if-eqz v0, :cond_34

    check-cast v8, Lj18/d80;

    iget-object v0, v8, Lj18/d80;->B:Ljava/util/Set;

    invoke-interface {v9, v0}, Lj16/b3;->V(Ljava/util/Set;)V

    return-void

    :cond_34
    instance-of v0, v8, Lj18/dd3;

    if-eqz v0, :cond_35

    check-cast v8, Lj18/dd3;

    iget-boolean v0, v8, Lj18/dd3;->B:Z

    invoke-interface {v9, v0}, Lj16/b3;->GC(Z)V

    return-void

    :cond_35
    instance-of v0, v8, Lj18/dc5;

    if-eqz v0, :cond_36

    check-cast v8, Lj18/dc5;

    iget-boolean v0, v8, Lj18/dc5;->B:Z

    invoke-interface {v9, v0}, Lj16/b3;->HZ(Z)V

    return-void

    :cond_36
    instance-of v0, v8, Lj18/d94;

    if-eqz v0, :cond_37

    check-cast v8, Lj18/d94;

    iget-object v0, v8, Lj18/d94;->B:Ljava/lang/String;

    invoke-interface {v9, v0}, Lj16/b3;->G3(Ljava/lang/String;)V

    return-void

    :cond_37
    instance-of v0, v8, Lj18/dd6;

    if-eqz v0, :cond_38

    check-cast v8, Lj18/dd6;

    iget-object v0, v8, Lj18/dd6;->B:Lj18/ll;

    invoke-interface {v9, v0}, Lj16/b3;->LR(Lj18/ll;)V

    return-void

    :cond_38
    instance-of v0, v8, Lj18/d82;

    if-eqz v0, :cond_39

    check-cast v8, Lj18/d82;

    iget-object v0, v8, Lj18/d82;->B:Ljava/util/Map;

    iget-object v1, v8, Lj18/d82;->C:Ljava/util/List;

    invoke-interface {v9, v1, v0}, Lj16/b3;->C8(Ljava/util/List;Ljava/util/Map;)V

    return-void

    :cond_39
    instance-of v0, v8, Lj18/d95;

    if-eqz v0, :cond_3b

    check-cast v8, Lj18/d95;

    iget-boolean v0, v8, Lj18/d95;->C:Z

    iget-object v1, v8, Lj18/d95;->B:Ljava/lang/String;

    if-eqz v0, :cond_3a

    invoke-interface {v9, v1}, Lj16/b3;->FT(Ljava/lang/String;)V

    return-void

    :cond_3a
    invoke-interface {v9, v1, v13}, Lj16/b3;->NS(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_3b
    instance-of v0, v8, Lj18/db6;

    if-eqz v0, :cond_3c

    check-cast v8, Lj18/db6;

    iget-object v0, v8, Lj18/db6;->B:Lc92/b9;

    invoke-interface {v9, v0}, Lj16/b3;->LM(Lc92/b9;)V

    return-void

    :cond_3c
    instance-of v0, v8, Lj18/db7;

    if-eqz v0, :cond_3d

    check-cast v8, Lj18/db7;

    iget-object v0, v8, Lj18/db7;->B:Lc92/bv;

    iget-object v1, v8, Lj18/db7;->C:Lc92/bv;

    iget-object v2, v8, Lj18/db7;->D:Lp80/n;

    invoke-interface {v9, v0, v1, v2}, Lj16/b3;->F6(Lc92/bv;Lc92/bv;Lp80/n;)V

    return-void

    :cond_3d
    instance-of v0, v8, Lj18/d77;

    if-eqz v0, :cond_3e

    check-cast v8, Lj18/d77;

    iget-object v0, v8, Lj18/d77;->B:Lj18/dn3;

    invoke-interface {v9, v0}, Lj16/b3;->HR(Lj18/dn3;)V

    return-void

    :cond_3e
    instance-of v0, v8, Lj18/dd2;

    if-eqz v0, :cond_3f

    invoke-interface {v9}, Lj16/b3;->JS()V

    return-void

    :cond_3f
    instance-of v0, v8, Lj18/d75;

    if-eqz v0, :cond_40

    check-cast v8, Lj18/d75;

    iget-object v0, v8, Lj18/d75;->B:Ljava/lang/String;

    invoke-interface {v9, v0}, Lj16/b3;->BW(Ljava/lang/String;)V

    return-void

    :cond_40
    instance-of v0, v8, Lj18/db0;

    if-eqz v0, :cond_41

    check-cast v8, Lj18/db0;

    iget-wide v0, v8, Lj18/db0;->B:J

    invoke-interface {v9, v0, v1}, Lj16/b3;->M9(J)V

    return-void

    :cond_41
    instance-of v0, v8, Lj18/d74;

    if-eqz v0, :cond_42

    check-cast v8, Lj18/d74;

    iget-object v0, v8, Lj18/d74;->B:Ljava/lang/String;

    invoke-interface {v9, v0}, Lj16/b3;->JQ(Ljava/lang/String;)V

    return-void

    :cond_42
    instance-of v0, v8, Lj18/d76;

    if-eqz v0, :cond_43

    invoke-interface {v9}, Lj16/b3;->GS()V

    return-void

    :cond_43
    instance-of v0, v8, Lj18/d73;

    if-eqz v0, :cond_44

    check-cast v8, Lj18/d73;

    iget-object v0, v8, Lj18/d73;->JX:Lj18/d72;

    invoke-interface {v9, v0}, Lj16/b3;->K9(Lj18/d72;)V

    return-void

    :cond_44
    instance-of v0, v8, Lj18/dd5;

    if-eqz v0, :cond_45

    check-cast v8, Lj18/dd5;

    iget-object v0, v8, Lj18/dd5;->B:Ljava/lang/String;

    invoke-interface {v9, v0}, Lj16/b3;->LH(Ljava/lang/String;)V

    return-void

    :cond_45
    instance-of v0, v8, Lj18/d91;

    if-eqz v0, :cond_46

    check-cast v8, Lj18/d91;

    iget-object v0, v8, Lj18/d91;->B:Ljava/lang/String;

    invoke-interface {v9, v0}, Lj16/b3;->K3(Ljava/lang/String;)V

    return-void

    :cond_46
    instance-of v0, v8, Lj18/d90;

    if-eqz v0, :cond_47

    check-cast v8, Lj18/d90;

    iget-object v0, v8, Lj18/d90;->B:Ljava/lang/String;

    invoke-interface {v9, v0}, Lj16/b3;->FQ(Ljava/lang/String;)V

    return-void

    :cond_47
    instance-of v0, v8, Lj18/dd4;

    if-eqz v0, :cond_48

    check-cast v8, Lj18/dd4;

    iget-object v0, v8, Lj18/dd4;->B:Lj18/cd0;

    invoke-interface {v9, v0}, Lj16/b3;->DG(Lj18/cd0;)V

    return-void

    :cond_48
    instance-of v0, v8, Lj18/db5;

    if-eqz v0, :cond_49

    check-cast v8, Lj18/db5;

    iget-object v0, v8, Lj18/db5;->B:Ljava/lang/String;

    iget-object v1, v8, Lj18/db5;->C:Ljava/lang/String;

    invoke-interface {v9, v0, v1}, Lj16/b3;->DX(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_49
    instance-of v0, v8, Lj18/dc7;

    if-eqz v0, :cond_4a

    check-cast v8, Lj18/dc7;

    iget-object v0, v8, Lj18/dc7;->B:Ljava/lang/Integer;

    iget-boolean v1, v8, Lj18/dc7;->C:Z

    iget-boolean v2, v8, Lj18/dc7;->D:Z

    invoke-interface {v9, v0, v1, v2}, Lj16/b3;->G2(Ljava/lang/Integer;ZZ)V

    return-void

    :cond_4a
    instance-of v0, v8, Lj18/dc6;

    if-eqz v0, :cond_4b

    invoke-interface {v9}, Lj16/b3;->F5()V

    return-void

    :cond_4b
    instance-of v0, v8, Lj18/dd7;

    if-eqz v0, :cond_4c

    check-cast v8, Lj18/dd7;

    iget-object v0, v8, Lj18/dd7;->B:Ljava/lang/String;

    invoke-interface {v9, v0}, Lj16/b3;->DD(Ljava/lang/String;)V

    return-void

    :cond_4c
    instance-of v0, v8, Lj18/d78;

    if-eqz v0, :cond_4d

    check-cast v8, Lj18/d78;

    iget-object v0, v8, Lj18/d78;->B:Ljava/util/Map;

    invoke-interface {v9, v0}, Lj16/b3;->HB(Ljava/util/Map;)V

    return-void

    :cond_4d
    instance-of v0, v8, Lj18/d84;

    if-eqz v0, :cond_4e

    check-cast v8, Lj18/d84;

    iget-object v0, v8, Lj18/d84;->B:Lc86/b3;

    invoke-interface {v9, v0}, Lj16/b3;->B6(Lc86/b3;)V

    return-void

    :cond_4e
    instance-of v0, v8, Lj18/db9;

    if-eqz v0, :cond_4f

    check-cast v8, Lj18/db9;

    iget-object v0, v8, Lj18/db9;->B:Lj18/bm3;

    invoke-interface {v9, v0}, Lj16/b3;->HP(Lj18/bm3;)V

    return-void

    :cond_4f
    instance-of v0, v8, Lj18/d85;

    if-eqz v0, :cond_50

    check-cast v8, Lj18/d85;

    iget-object v0, v8, Lj18/d85;->B:Ljava/util/List;

    invoke-interface {v9, v0}, Lj16/b3;->FR(Ljava/util/List;)V

    return-void

    :cond_50
    instance-of v0, v8, Lj18/d70;

    if-eqz v0, :cond_51

    check-cast v8, Lj18/d70;

    iget-object v0, v8, Lj18/d70;->B:Lj18/b43;

    invoke-interface {v9, v0}, Lj16/b3;->G9(Lj18/b43;)V

    return-void

    :cond_51
    instance-of v0, v8, Lj18/d71;

    if-eqz v0, :cond_52

    check-cast v8, Lj18/d71;

    iget-object v0, v8, Lj18/d71;->B:Ljava/lang/String;

    iget-object v1, v8, Lj18/d71;->C:Ljava/util/Map;

    invoke-interface {v9, v0, v1}, Lj16/b3;->N3(Ljava/lang/String;Ljava/util/Map;)V

    return-void

    :cond_52
    instance-of v0, v8, Lj18/dc8;

    if-eqz v0, :cond_53

    check-cast v8, Lj18/dc8;

    iget-object v1, v8, Lj18/dc8;->B:Ljava/lang/String;

    iget-object v2, v8, Lj18/dc8;->C:Ljava/lang/String;

    iget-object v3, v8, Lj18/dc8;->D:Ljava/lang/String;

    iget-object v4, v8, Lj18/dc8;->F:Ljava/lang/String;

    iget-object v5, v8, Lj18/dc8;->G:Ljava/lang/String;

    iget-object v6, v8, Lj18/dc8;->H:Ljava/lang/String;

    iget-object v7, v8, Lj18/dc8;->J:Ljava/lang/String;

    iget-object v0, v8, Lj18/dc8;->K:Ljava/lang/String;

    move-object/from16 v41, v0

    iget-object v0, v8, Lj18/dc8;->L:Ljava/lang/String;

    move-object/from16 v40, v0

    iget-object v10, v8, Lj18/dc8;->M:Ljava/lang/String;

    iget-object v11, v8, Lj18/dc8;->N:Lj18/rt;

    iget-object v12, v8, Lj18/dc8;->P:Ljava/lang/String;

    iget-object v13, v8, Lj18/dc8;->Q:Ljava/lang/String;

    iget-object v14, v8, Lj18/dc8;->R:Lj18/cq8;

    iget-boolean v15, v8, Lj18/dc8;->S:Z

    iget-object v0, v8, Lj18/dc8;->T:Lj18/dz0;

    move-object/from16 v16, v0

    iget-object v0, v8, Lj18/dc8;->V:Lj18/cx8;

    move-object/from16 v17, v0

    iget-object v0, v8, Lj18/dc8;->W:Ljava/util/List;

    move-object/from16 v18, v0

    iget-object v0, v8, Lj18/dc8;->X:Lj18/cm8;

    move-object/from16 v19, v0

    iget-object v0, v8, Lj18/dc8;->Z:Lj18/cv3;

    move-object/from16 v20, v0

    iget-object v0, v8, Lj18/dc8;->B0:Ljava/lang/String;

    move-object/from16 v21, v0

    iget-object v0, v8, Lj18/dc8;->B1:Ljava/util/Map;

    move-object/from16 v22, v0

    iget-boolean v0, v8, Lj18/dc8;->B2:Z

    move/from16 v23, v0

    iget-object v0, v8, Lj18/dc8;->B3:Ljava/lang/String;

    move-object/from16 v24, v0

    iget-object v0, v8, Lj18/dc8;->B4:Ljava/lang/String;

    move-object/from16 v25, v0

    iget-object v0, v8, Lj18/dc8;->B5:Ljava/lang/String;

    move-object/from16 v26, v0

    iget-object v0, v8, Lj18/dc8;->B6:Ljava/lang/Boolean;

    move-object/from16 v27, v0

    iget-object v0, v8, Lj18/dc8;->B7:Lj18/x6;

    move-object/from16 v28, v0

    iget-boolean v0, v8, Lj18/dc8;->B8:Z

    move/from16 v29, v0

    iget-boolean v0, v8, Lj18/dc8;->B9:Z

    move/from16 v30, v0

    iget-object v0, v8, Lj18/dc8;->BB:Lj18/cx1;

    move-object/from16 v31, v0

    iget-object v0, v8, Lj18/dc8;->BC:Lj18/c91;

    move-object/from16 v32, v0

    iget-object v0, v8, Lj18/dc8;->BD:Lj18/cv8;

    move-object/from16 v33, v0

    iget-object v0, v8, Lj18/dc8;->BF:Lj18/ct4;

    move-object/from16 v34, v0

    iget-object v0, v8, Lj18/dc8;->BG:Lk27/j;

    move-object/from16 v35, v0

    iget-boolean v0, v8, Lj18/dc8;->BH:Z

    move/from16 v36, v0

    iget-object v0, v8, Lj18/dc8;->BJ:Lj18/t4;

    move-object/from16 v37, v0

    iget-object v0, v8, Lj18/dc8;->BK:Lj18/nh;

    move-object/from16 v38, v0

    iget-boolean v0, v8, Lj18/dc8;->BL:Z

    move-object/from16 v8, v41

    move/from16 v39, v0

    move-object v0, v9

    move-object/from16 v9, v40

    invoke-interface/range {v0 .. v39}, Lj16/b3;->JT(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lj18/rt;Ljava/lang/String;Ljava/lang/String;Lj18/cq8;ZLj18/dz0;Lj18/cx8;Ljava/util/List;Lj18/cm8;Lj18/cv3;Ljava/lang/String;Ljava/util/Map;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lj18/x6;ZZLj18/cx1;Lj18/c91;Lj18/cv8;Lj18/ct4;Lk27/j;ZLj18/t4;Lj18/nh;Z)V

    return-void

    :cond_53
    instance-of v0, v8, Lj18/dc9;

    if-eqz v0, :cond_54

    check-cast v8, Lj18/dc9;

    iget-object v0, v8, Lj18/dc9;->B:Ljava/lang/String;

    invoke-interface {v9, v0}, Lj16/b3;->DJ(Ljava/lang/String;)V

    return-void

    :cond_54
    check-cast v8, Lj18/dd0;

    iget-object v0, v8, Lj18/dd0;->B:Ljava/util/Set;

    invoke-interface {v9, v0}, Lj16/b3;->N2(Ljava/util/Set;)V

    return-void

    :cond_55
    invoke-static {}, Lo80/k;->X()V

    return-void
.end method

.method public final M(Lj10/l7;)Ljava/lang/Object;
    .locals 7

    iget-object v3, p1, Lj10/l7;->CG:Ljava/lang/Object;

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p1, Lj10/l7;->CH:Z

    if-nez v0, :cond_0

    const/4 v0, 0x1

    iput-boolean v0, p1, Lj10/l7;->CH:Z

    iget-object v0, p0, Lcom/anthropic/claude/sessions/store/f;->B:Lj10/k3;

    check-cast v0, Lj10/l6;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, Lh91/cl;

    const/16 v2, 0xb

    invoke-direct {v1, v0, p1, v2}, Lh91/cl;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {v0, v1}, Lj10/l6;->BK(Lh91/cl;)Ljava/lang/Object;

    move-result-object v3

    sget-object v0, Lp59/b;->CF:Lp59/b;

    if-ne v3, v0, :cond_0

    return-object v0

    :cond_0
    check-cast v3, Lj18/cl2;

    const/4 v2, 0x0

    if-eqz v3, :cond_4

    instance-of v0, v3, Lj18/cl1;

    iget-object p1, p0, Lcom/anthropic/claude/sessions/store/f;->D:Lj16/b3;

    iget-object v1, p0, Lcom/anthropic/claude/sessions/store/f;->R:Lp93/d1;

    if-eqz v0, :cond_2

    invoke-virtual {v1, v2}, Lp93/d1;->Q(Ljava/lang/Object;)V

    invoke-interface {p1}, Lj16/b3;->FN()V

    check-cast v3, Lj18/cl1;

    iget-object v0, v3, Lj18/cl1;->B:Ljava/lang/String;

    iput-object v0, p0, Lcom/anthropic/claude/sessions/store/f;->B3:Ljava/lang/String;

    iget-object v5, p0, Lcom/anthropic/claude/sessions/store/f;->B4:Ljava/util/ArrayList;

    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    move-result v6

    const/4 v3, 0x0

    :cond_1
    :goto_0
    const/4 v0, 0x1

    if-ge v3, v6, :cond_3

    invoke-virtual {v5, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    add-int/2addr v3, v0

    check-cast v4, Lj18/d86;

    iget-object v0, v4, Lj18/d86;->B:Ljava/lang/String;

    iget-object v1, p0, Lcom/anthropic/claude/sessions/store/f;->B3:Ljava/lang/String;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    iput-object v2, p0, Lcom/anthropic/claude/sessions/store/f;->B3:Ljava/lang/String;

    iget-boolean v0, v4, Lj18/d86;->C:Z

    invoke-interface {p1, v0}, Lj16/b3;->J7(Z)V

    goto :goto_0

    :cond_2
    invoke-virtual {v1, v2}, Lp93/d1;->Q(Ljava/lang/Object;)V

    check-cast v3, Lj18/cl0;

    invoke-interface {p1, v3}, Lj16/b3;->C1(Lj18/cl0;)V

    const/4 v0, 0x0

    :cond_3
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    :cond_4
    invoke-static {}, Lo80/k;->X()V

    return-object v2
.end method

.method public final N()V
    .locals 3

    invoke-virtual {p0}, Lcom/anthropic/claude/sessions/store/f;->Q()Lp83/l;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v0

    check-cast v0, Lp83/c;

    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj16/b1;

    sget-object v1, Lp84/k;->CG:Lp84/k;

    invoke-virtual {v0, v1}, Lj16/b1;->C(Lp83/j;)V

    goto :goto_0

    :cond_0
    sget-object v0, Lp85/f;->CK:Lp85/f;

    iget-object v1, p0, Lcom/anthropic/claude/sessions/store/f;->K:Lh9/cj;

    invoke-virtual {v1, v0}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    sget-object v0, Lp52/b9;->CF:Lp52/b9;

    iget-object p0, p0, Lcom/anthropic/claude/sessions/store/f;->B1:Lh9/cj;

    invoke-virtual {p0, v0}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    return-void
.end method

.method public final P(Ljava/lang/String;)Lp83/j;
    .locals 1

    invoke-virtual {p0}, Lcom/anthropic/claude/sessions/store/f;->Q()Lp83/l;

    move-result-object p0

    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj16/b1;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lj16/b1;->B()Lp83/j;

    move-result-object v0

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    sget-object v0, Lp84/k;->CG:Lp84/k;

    return-object v0
.end method

.method public final Q()Lp83/l;
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/sessions/store/f;->K:Lh9/cj;

    invoke-virtual {p0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp83/l;

    return-object v0
.end method

.method public final R()Ljava/util/List;
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/sessions/store/f;->B1:Lh9/cj;

    invoke-virtual {p0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    return-object v0
.end method

.method public final S(ILj18/d04;)V
    .locals 8

    invoke-interface {p2}, Lj18/d04;->G7()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/anthropic/claude/sessions/store/f;->H(Ljava/lang/String;)Lj16/b1;

    move-result-object v7

    invoke-virtual {v7}, Lj16/b1;->B()Lp83/j;

    move-result-object p0

    move-object v0, p0

    check-cast v0, Lp84/b;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lp52/h;->listIterator(I)Ljava/util/ListIterator;

    move-result-object v3

    const/4 v6, 0x0

    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj18/d04;

    invoke-interface {v0}, Lj18/d04;->getId()Ljava/lang/String;

    move-result-object v0

    invoke-interface {p2}, Lj18/d04;->getId()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    add-int/lit8 v6, v6, 0x1

    goto :goto_0

    :cond_0
    const/4 v6, -0x1

    :cond_1
    if-gez v6, :cond_2

    check-cast p0, Lp84/b;

    invoke-interface {p0, p2}, Lp83/j;->add(Ljava/lang/Object;)Lp83/j;

    move-result-object p2

    invoke-virtual {v7, p2}, Lj16/b1;->C(Lp83/j;)V

    return-void

    :cond_2
    move-object v0, p0

    check-cast v0, Lp52/b;

    invoke-virtual {v0}, Lp52/b;->B()I

    move-result v3

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    const-string v0, "insert_duplicate"

    const-string v1, "was asked to add a row it already shows, so it kept that one row (moving it to the end of the list if the position given was past where it was held) instead of showing it twice"

    move-object v2, p2

    move v4, p1

    invoke-static/range {v0 .. v5}, Lcom/anthropic/claude/sessions/store/f;->X(Ljava/lang/String;Ljava/lang/String;Lj18/d04;IILjava/lang/Integer;)V

    check-cast p0, Lp84/b;

    invoke-interface {p0, v6}, Lp83/j;->C3(I)Lp83/j;

    move-result-object v3

    if-le p1, v6, :cond_3

    move-object v0, v3

    check-cast v0, Lp52/b;

    invoke-virtual {v0}, Lp52/b;->B()I

    move-result v6

    :cond_3
    check-cast v3, Lp84/b;

    invoke-interface {v3, v6, p2}, Lp83/j;->add(ILjava/lang/Object;)Lp83/j;

    move-result-object p2

    invoke-virtual {v7, p2}, Lj16/b1;->C(Lp83/j;)V

    return-void
.end method

.method public final T()Z
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/sessions/store/f;->F:Lj11/w;

    invoke-virtual {v0}, Lj11/w;->F()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/anthropic/claude/sessions/store/f;->H:Lp93/cf;

    iget-object v0, v0, Lp93/cf;->CF:Lp93/cz;

    invoke-interface {v0}, Lp93/cz;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {p0}, Lcom/anthropic/claude/sessions/store/f;->W()Z

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x0

    return v0

    :cond_0
    const/4 v0, 0x1

    return v0
.end method

.method public final V()Z
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/sessions/store/f;->R:Lp93/d1;

    invoke-virtual {p0}, Lp93/d1;->getValue()Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final W()Z
    .locals 2

    iget-object p0, p0, Lcom/anthropic/claude/sessions/store/f;->L:Lp93/d1;

    invoke-virtual {p0}, Lp93/d1;->getValue()Ljava/lang/Object;

    move-result-object v0

    instance-of v1, v0, Lj18/mc;

    if-eqz v1, :cond_0

    check-cast v0, Lj18/mc;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_1

    iget-object v0, v0, Lj18/mc;->K0:Ld32/b;

    if-eqz v0, :cond_1

    const/4 v0, 0x1

    return v0

    :cond_1
    const/4 v0, 0x0

    return v0
.end method

.method public final Z(I)Z
    .locals 6

    iget-object v4, p0, Lcom/anthropic/claude/sessions/store/f;->Z:Lj16/b2;

    if-nez v4, :cond_0

    const/4 v0, 0x0

    return v0

    :cond_0
    iget-object v0, p0, Lcom/anthropic/claude/sessions/store/f;->H:Lp93/cf;

    iget-object v0, v0, Lp93/cf;->CF:Lp93/cz;

    invoke-interface {v0}, Lp93/cz;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {p0}, Lcom/anthropic/claude/sessions/store/f;->W()Z

    move-result v0

    if-nez v0, :cond_2

    :cond_1
    iget-object v2, v4, Lj16/b2;->JX:Ljava/lang/String;

    iget-boolean v3, v4, Lj16/b2;->JZ:Z

    iget v1, v4, Lj16/b2;->K0:I

    iget-boolean v4, v4, Lj16/b2;->K1:Z

    move-object v0, p0

    move v5, p1

    invoke-virtual/range {v0 .. v5}, Lcom/anthropic/claude/sessions/store/f;->K(ILjava/lang/String;ZZI)V

    :cond_2
    const/4 v0, 0x1

    return v0
.end method
