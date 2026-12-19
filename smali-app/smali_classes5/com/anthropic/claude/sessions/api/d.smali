.class public final Lcom/anthropic/claude/sessions/api/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lj10/j9;


# instance fields
.field public final B:Lj10/j9;


# direct methods
.method public constructor <init>(Lj10/j9;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/sessions/api/d;->B:Lj10/j9;

    return-void
.end method


# virtual methods
.method public final C(Ljava/lang/String;Li97/l1;)Ljava/lang/Object;
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/sessions/api/d;->B:Lj10/j9;

    invoke-interface {p0, p1, p2}, Lj10/j9;->C(Ljava/lang/String;Li97/l1;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final D(Ljava/lang/String;Ljava/lang/String;Li97/l3;)Ljava/lang/Object;
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/sessions/api/d;->B:Lj10/j9;

    invoke-interface {p0, p1, p2, p3}, Lj10/j9;->D(Ljava/lang/String;Ljava/lang/String;Li97/l3;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final F(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lp58/f;)Ljava/lang/Object;
    .locals 6

    invoke-interface {p2}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_5

    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_5

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj18/dm5;

    instance-of v1, v0, Lj18/dm2;

    if-eqz v1, :cond_0

    check-cast v0, Lj18/dm2;

    goto :goto_1

    :cond_0
    const/4 v0, 0x0

    :goto_1
    const/4 v3, 0x0

    if-eqz v0, :cond_1

    iget-object v3, v0, Lj18/dm2;->F:Lj18/q8;

    :cond_1
    instance-of v0, v3, Lj18/pq;

    nop

    if-nez v0, :cond_2

    const/4 v3, 0x0

    goto :goto_2

    :cond_2
    check-cast v3, Lj18/pq;

    :goto_2
    if-eqz v3, :cond_4

    sget-object v0, Lj18/pl;->CH:Lp61/c;

    invoke-virtual {v0}, Lp52/b;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_4

    invoke-virtual {v0}, Lp52/h;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :cond_3
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj18/pl;

    iget-object v0, v0, Lj18/pl;->CF:Ljava/lang/String;

    iget-object v1, v3, Lj18/pq;->B:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    goto :goto_0

    :cond_4
    new-instance v0, Ld27/c;

    new-instance v1, Lcom/anthropic/claude/sessions/api/FeedWriteRefusedException;

    const-string v2, "Refused: this stream may send only ui_* requests to the session\'s worker"

    invoke-direct {v1, v2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    invoke-direct {v0, v1}, Ld27/c;-><init>(Ljava/lang/Throwable;)V

    return-object v0

    :cond_5
    iget-object p0, p0, Lcom/anthropic/claude/sessions/api/d;->B:Lj10/j9;

    invoke-interface {p0, p1, p2, p3, p4}, Lj10/j9;->F(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method
