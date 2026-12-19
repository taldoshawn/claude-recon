.class public final synthetic Lcom/anthropic/claude/conversation/channel/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lp69/j;


# instance fields
.field public final synthetic CF:Lcom/anthropic/claude/conversation/channel/f;

.field public final synthetic CG:Lf84/x;

.field public final synthetic CH:Lp69/b;


# direct methods
.method public synthetic constructor <init>(Lcom/anthropic/claude/conversation/channel/f;Lf84/x;Lp69/b;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/conversation/channel/c;->CF:Lcom/anthropic/claude/conversation/channel/f;

    iput-object p2, p0, Lcom/anthropic/claude/conversation/channel/c;->CG:Lf84/x;

    iput-object p3, p0, Lcom/anthropic/claude/conversation/channel/c;->CH:Lp69/b;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    check-cast p1, Lg04/bf;

    check-cast p2, Ld27/d;

    iget-object v0, p0, Lcom/anthropic/claude/conversation/channel/c;->CF:Lcom/anthropic/claude/conversation/channel/f;

    iget-object v3, v0, Lcom/anthropic/claude/conversation/channel/f;->KB:Lf84/b1;

    invoke-virtual {p1}, Lg04/bf;->B()V

    iget-object v8, p1, Lg04/bf;->C:Lf60/db;

    check-cast v8, Lf84/dl;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v9, p0, Lcom/anthropic/claude/conversation/channel/c;->CG:Lf84/x;

    invoke-static {v8, v9}, Lf84/b1;->J(Lf84/dl;Lf84/x;)Lf84/x;

    move-result-object v0

    sget-object v10, Lp51/b2;->B:Lp51/b2;

    if-eqz v0, :cond_b

    invoke-virtual {v3}, Lf84/b1;->D()Lf84/d;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-static {v9}, Lf04/ds;->CD(Lf84/x;)Z

    move-result v0

    if-nez v0, :cond_b

    :cond_0
    iget-object p0, p0, Lcom/anthropic/claude/conversation/channel/c;->CH:Lp69/b;

    invoke-interface {p0}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_8

    instance-of v0, p2, Ld27/b;

    if-eqz v0, :cond_1

    const/16 v0, 0x194

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    const/16 v1, 0x199

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const/16 v2, 0x19a

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    filled-new-array {v0, v1, v2}, [Ljava/lang/Integer;

    move-result-object v0

    invoke-static {v0}, Lp52/t;->D9([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v0

    move-object v1, p2

    check-cast v1, Ld27/b;

    iget-object v3, v1, Ld27/b;->CG:Lcom/anthropic/claude/api/errors/b;

    iget v1, v1, Ld27/b;->CF:I

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-static {v3}, Lc98/n;->G(Lcom/anthropic/claude/api/errors/b;)Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-virtual {v3}, Lcom/anthropic/claude/api/errors/b;->B1()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_2

    invoke-static {v0}, Lp79/x;->D1(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_2

    const-string v1, "unknown"

    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    goto/16 :goto_2

    :cond_1
    move-object v0, p2

    check-cast v0, Ld27/c;

    iget-object v0, v0, Ld27/c;->B:Ljava/lang/Throwable;

    instance-of v1, v0, Lcom/anthropic/claude/conversation/channel/NotTheRequestDrawn;

    if-nez v1, :cond_8

    instance-of v0, v0, Lcom/anthropic/claude/conversation/channel/NotTheChannelsSession;

    if-nez v0, :cond_8

    :cond_2
    invoke-virtual {p1}, Lg04/bf;->B()V

    invoke-static {v8, v9}, Lf84/b1;->J(Lf84/dl;Lf84/x;)Lf84/x;

    move-result-object p0

    if-eqz p0, :cond_8

    invoke-virtual {v8}, Lf84/dl;->FP()Lf84/b0;

    move-result-object v0

    if-eqz v0, :cond_5

    iget-object v0, p0, Lf84/x;->G:Lf84/b0;

    invoke-virtual {v8}, Lf84/dl;->FP()Lf84/b0;

    move-result-object v1

    if-ne v0, v1, :cond_5

    new-instance v0, Lf84/x;

    iget-object v1, p0, Lf84/x;->B:Lf84/z;

    iget-object v2, v9, Lf84/x;->C:Ljava/util/Map;

    iget-object v3, p0, Lf84/x;->D:Lf04/dp;

    invoke-virtual {v3}, Lf04/dp;->C3()Lf04/dp;

    move-result-object v3

    iget-object v4, p0, Lf84/x;->F:Ljava/lang/String;

    iget-object v5, p0, Lf84/x;->G:Lf84/b0;

    const/4 v6, 0x0

    const/16 v7, 0x60

    invoke-direct/range {v0 .. v7}, Lf84/x;-><init>(Lf84/z;Ljava/util/Map;Lf04/dp;Ljava/lang/String;Lf84/b0;Ljava/lang/String;I)V

    invoke-virtual {v8}, Lf84/dl;->FN()Lp83/j;

    move-result-object v1

    new-instance v3, Ljava/util/ArrayList;

    const/16 v2, 0xa

    invoke-static {v1, v2}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    move-result v2

    invoke-direct {v3, v2}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_4

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lf84/x;

    if-ne v1, p0, :cond_3

    move-object v1, v0

    :cond_3
    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_4
    invoke-static {v3}, Lp83/b;->J(Ljava/lang/Iterable;)Lp83/j;

    move-result-object v0

    invoke-virtual {v8, v0}, Lf84/dl;->G4(Lp83/j;)V

    const/4 v3, 0x1

    goto :goto_3

    :cond_5
    invoke-virtual {v8}, Lf84/dl;->FN()Lp83/j;

    move-result-object v0

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_6
    :goto_1
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_7

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Lf84/x;

    if-eq v1, p0, :cond_6

    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_7
    invoke-static {v3}, Lp83/b;->J(Ljava/lang/Iterable;)Lp83/j;

    move-result-object v0

    invoke-virtual {v8, v0}, Lf84/dl;->G4(Lp83/j;)V

    :cond_8
    :goto_2
    const/4 v3, 0x0

    :goto_3
    if-nez v3, :cond_9

    invoke-virtual {p1}, Lg04/bf;->B()V

    invoke-static {v8, v9}, Lf84/b1;->J(Lf84/dl;Lf84/x;)Lf84/x;

    move-result-object v0

    if-eqz v0, :cond_9

    sget-object v1, Lf84/c;->D:Lf84/c;

    invoke-static {v8, v0, v1}, Lf84/b1;->B(Lf84/dl;Lf84/x;Lf84/c;)V

    :cond_9
    if-eqz v3, :cond_a

    iget-object v0, v9, Lf84/x;->D:Lf04/dp;

    instance-of v0, v0, Lf84/v;

    if-nez v0, :cond_a

    return-object v10

    :cond_a
    new-instance v0, Lf84/cq;

    new-instance v1, Lf60/dk;

    invoke-direct {v1, p2}, Lf60/dk;-><init>(Ld27/d;)V

    invoke-direct {v0, v1}, Lf84/cq;-><init>(Lf60/f6;)V

    invoke-virtual {p1, v0}, Lg04/bf;->D(Lg04/b6;)V

    :cond_b
    return-object v10
.end method
