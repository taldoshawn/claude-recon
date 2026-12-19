.class public final Lcom/anthropic/claude/app/b5;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final B:Lj63/bb;

.field public final C:Ld37/jp;

.field public final D:Lg20/b;

.field public final F:Lg56/b9;

.field public final G:Lc68/b1;

.field public final H:Ld37/jq;

.field public final J:Ld37/js;


# direct methods
.method public constructor <init>(Lj63/bb;Ld37/jp;Lg20/b;Lg56/b9;Lc68/b1;Ld37/jq;Ld37/js;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/app/b5;->B:Lj63/bb;

    iput-object p2, p0, Lcom/anthropic/claude/app/b5;->C:Ld37/jp;

    iput-object p3, p0, Lcom/anthropic/claude/app/b5;->D:Lg20/b;

    iput-object p4, p0, Lcom/anthropic/claude/app/b5;->F:Lg56/b9;

    iput-object p5, p0, Lcom/anthropic/claude/app/b5;->G:Lc68/b1;

    iput-object p6, p0, Lcom/anthropic/claude/app/b5;->H:Ld37/jq;

    iput-object p7, p0, Lcom/anthropic/claude/app/b5;->J:Ld37/js;

    return-void
.end method


# virtual methods
.method public final B(Lj63/b9;Lc09/b6;)V
    .locals 6

    iget-object p0, p0, Lcom/anthropic/claude/app/b5;->B:Lj63/bb;

    iget-object v3, p0, Lj63/bb;->D:Lo88/f;

    monitor-enter v3

    :try_start_0
    iget-object v4, p0, Lj63/bb;->G:Lj4/x;

    invoke-virtual {v4}, Lj4/x;->size()I

    move-result v5

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v5, :cond_1

    invoke-virtual {v4, v2}, Lj4/x;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lj63/b3;

    invoke-virtual {p0, v1, p1}, Lj63/bb;->Z(Lj63/b3;Lj63/b9;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {v1}, Lj63/b3;->B47()Lj63/bv;

    move-result-object v0

    instance-of v0, v0, Lj63/bm;

    if-nez v0, :cond_0

    invoke-static {v1}, Lj63/bb;->J(Lj63/b3;)Lj63/b3;

    move-result-object v1

    goto :goto_1

    :catchall_0
    move-exception v0

    goto :goto_2

    :cond_0
    :goto_1
    invoke-virtual {v4, v2, v1}, Lj4/x;->set(ILjava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    monitor-exit v3

    iget-object v0, p2, Lc09/b6;->CL:Ljava/lang/Object;

    check-cast v0, Lb6/bd;

    invoke-virtual {v0}, Lb6/bd;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-virtual {p2}, Lc09/b6;->N()Z

    move-result v0

    if-nez v0, :cond_2

    iget-object v0, p2, Lc09/b6;->CM:Ljava/lang/Object;

    check-cast v0, Lp69/b;

    invoke-interface {v0}, Lp69/b;->invoke()Ljava/lang/Object;

    :cond_2
    return-void

    :goto_2
    monitor-exit v3

    throw v0
.end method

.method public final C()Z
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/app/b5;->D:Lg20/b;

    iget-object v0, p0, Lg20/b;->F:Lh9/b3;

    invoke-virtual {v0}, Lh9/b3;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    xor-int/lit8 v0, v0, 0x1

    return v0
.end method

.method public final D(Lc09/b6;Lj63/b9;Lc72/b9;)Ljava/lang/Object;
    .locals 14

    move-object/from16 v9, p3

    iget-object v3, v9, Lc72/b9;->CH:Ljava/lang/Object;

    sget-object v6, Lp59/b;->CF:Lp59/b;

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, v9, Lc72/b9;->CJ:Z

    if-eqz v0, :cond_0

    iget-object v12, v9, Lc72/b9;->CK:Ljava/lang/Object;

    check-cast v12, Lj63/b9;

    iget-object p1, v9, Lc72/b9;->CG:Ljava/lang/Object;

    check-cast p1, Lc09/b6;

    goto/16 :goto_7

    :cond_0
    iget-object v0, p0, Lcom/anthropic/claude/app/b5;->B:Lj63/bb;

    iget-object v1, p1, Lc09/b6;->CG:Ljava/lang/Object;

    check-cast v1, Lg74/b0;

    invoke-virtual {v0, v1}, Lj63/bb;->L(Lg74/b0;)V

    iget-object v0, p0, Lcom/anthropic/claude/app/b5;->B:Lj63/bb;

    iget-object v1, p1, Lc09/b6;->CG:Ljava/lang/Object;

    check-cast v1, Lg74/b0;

    invoke-virtual {v0, v1}, Lj63/bb;->BP(Lg74/b0;)Lj63/b9;

    move-result-object v12

    iget-object v0, v12, Lj63/b9;->F:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_1

    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0

    :cond_1
    iget-object v3, p0, Lcom/anthropic/claude/app/b5;->B:Lj63/bb;

    iget v5, v3, Lj63/bb;->W:I

    iget-object v0, v3, Lj63/bb;->G:Lj4/x;

    new-instance v4, Ljava/util/ArrayList;

    const/16 v2, 0xa

    invoke-static {v0, v2}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    move-result v1

    invoke-direct {v4, v1}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v0}, Lj4/x;->listIterator()Ljava/util/ListIterator;

    move-result-object v7

    :goto_0
    move-object v0, v7

    check-cast v0, Lj4/b6;

    invoke-virtual {v0}, Lj4/b6;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-virtual {v0}, Lj4/b6;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj63/b3;

    invoke-virtual {v0}, Lj63/b3;->B42()Lj63/x;

    move-result-object v0

    invoke-virtual {v4, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_2
    invoke-virtual {v3, v4}, Lj63/bb;->B6(Ljava/util/List;)Z

    move-result v8

    iget-object v4, v3, Lj63/bb;->D:Lo88/f;

    monitor-enter v4

    :try_start_0
    iget v0, v3, Lj63/bb;->W:I

    if-ne v5, v0, :cond_4

    iget-object v7, v3, Lj63/bb;->G:Lj4/x;

    new-instance v5, Ljava/util/ArrayList;

    invoke-static {v7, v2}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    move-result v0

    invoke-direct {v5, v0}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v7}, Lj4/x;->listIterator()Ljava/util/ListIterator;

    move-result-object v7

    :goto_1
    move-object v0, v7

    check-cast v0, Lj4/b6;

    invoke-virtual {v0}, Lj4/b6;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-virtual {v0}, Lj4/b6;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj63/b3;

    invoke-virtual {v0}, Lj63/b3;->B42()Lj63/x;

    move-result-object v0

    invoke-virtual {v5, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :catchall_0
    move-exception v0

    goto/16 :goto_9

    :cond_3
    invoke-virtual {v3, v5, v8}, Lj63/bb;->S(Ljava/util/List;Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_4
    monitor-exit v4

    invoke-virtual {p0}, Lcom/anthropic/claude/app/b5;->C()Z

    move-result v0

    if-eqz v0, :cond_8

    iget-object v0, v12, Lj63/b9;->F:Ljava/util/List;

    if-eqz v0, :cond_5

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_7

    :cond_5
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_6
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_7

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj63/x;

    instance-of v0, v0, Lj63/m;

    if-eqz v0, :cond_6

    goto :goto_2

    :cond_7
    iget-object v0, p0, Lcom/anthropic/claude/app/b5;->C:Ld37/jp;

    iget-object v1, v0, Ld37/jp;->F:Ld37/n;

    iget-object v0, v0, Ld37/jp;->G:Ld37/d6;

    invoke-static {v1, v0}, Ld37/k9;->F(Ld37/n;Ld37/d6;)Z

    move-result v0

    if-nez v0, :cond_8

    :goto_2
    iget-object p0, p0, Lcom/anthropic/claude/app/b5;->B:Lj63/bb;

    invoke-virtual {p0, v12}, Lj63/bb;->BF(Lj63/b9;)V

    goto/16 :goto_8

    :cond_8
    iget-object v0, p1, Lc09/b6;->CL:Ljava/lang/Object;

    check-cast v0, Lb6/bd;

    invoke-virtual {v0}, Lb6/bd;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_1d

    iget-object v0, p1, Lc09/b6;->CJ:Ljava/lang/Object;

    check-cast v0, Lp69/b;

    invoke-interface {v0}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    invoke-static {v0}, Lp52/b2;->CF(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    sget-object v1, Lcom/anthropic/claude/app/ClaudeAppOverlay$ShareTargetChooser;->INSTANCE:Lcom/anthropic/claude/app/ClaudeAppOverlay$ShareTargetChooser;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1d

    invoke-virtual {p0}, Lcom/anthropic/claude/app/b5;->C()Z

    move-result v0

    if-nez v0, :cond_1c

    iget-boolean v0, v12, Lj63/b9;->G:Z

    if-nez v0, :cond_1c

    iget-object v0, p0, Lcom/anthropic/claude/app/b5;->F:Lg56/b9;

    invoke-virtual {v0}, Lg56/b9;->B3()Z

    move-result v0

    if-eqz v0, :cond_9

    invoke-virtual {p1}, Lc09/b6;->N()Z

    move-result p1

    if-nez p1, :cond_1d

    iget-object v0, p0, Lcom/anthropic/claude/app/b5;->G:Lc68/b1;

    new-instance v1, Lc70/m1;

    const/16 v2, 0xd

    invoke-direct {v1, v2}, Lc70/m1;-><init>(B)V

    invoke-static {v0, v1}, Lc68/m;->H(Lc68/b1;Lc70/p;)V

    iget-object p0, p0, Lcom/anthropic/claude/app/b5;->B:Lj63/bb;

    const/4 v0, 0x0

    invoke-virtual {p0, v12, v0}, Lj63/bb;->B4(Lj63/b9;Z)V

    goto/16 :goto_8

    :cond_9
    iget-boolean v0, v12, Lj63/b9;->H:Z

    const/4 v5, 0x1

    if-nez v0, :cond_19

    iget-object v0, p0, Lcom/anthropic/claude/app/b5;->B:Lj63/bb;

    iget-object v1, p1, Lc09/b6;->CG:Ljava/lang/Object;

    check-cast v1, Lg74/b0;

    invoke-virtual {v0, v1}, Lj63/bb;->B9(Lg74/b0;)Lj63/c0;

    move-result-object v0

    if-nez v0, :cond_19

    invoke-virtual {p1}, Lc09/b6;->N()Z

    move-result v0

    if-nez v0, :cond_19

    iget-object v0, p1, Lc09/b6;->CJ:Ljava/lang/Object;

    check-cast v0, Lp69/b;

    invoke-interface {v0}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Collection;

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_a

    iget-object v0, p1, Lc09/b6;->CK:Ljava/lang/Object;

    check-cast v0, Lp69/b;

    invoke-interface {v0}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_19

    :cond_a
    iget-object v4, p0, Lcom/anthropic/claude/app/b5;->C:Ld37/jp;

    iget-object v0, p1, Lc09/b6;->CG:Ljava/lang/Object;

    check-cast v0, Lg74/b0;

    const/4 v3, 0x0

    if-eqz v0, :cond_b

    iget v0, v0, Lg74/b0;->B:I

    new-instance v3, Lg74/b1;

    invoke-direct {v3, v0}, Lg74/b1;-><init>(I)V

    :cond_b
    iget-object v4, v4, Ld37/jp;->K:Ld89/ln;

    iget-object v0, v4, Ld89/ln;->D:Lp93/cf;

    iget-object v0, v0, Lp93/cf;->CF:Lp93/cz;

    invoke-interface {v0}, Lp93/cz;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_19

    invoke-virtual {v4, v3}, Ld89/ln;->F(Lg74/b1;)Z

    move-result v0

    if-nez v0, :cond_19

    iget-object v0, p1, Lc09/b6;->CH:Ljava/lang/Object;

    check-cast v0, Lp69/b;

    invoke-interface {v0}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v0

    instance-of v0, v0, Lcom/anthropic/claude/project/navigation/ProjectDetails;

    if-nez v0, :cond_19

    iget-object v0, p0, Lcom/anthropic/claude/app/b5;->H:Ld37/jq;

    invoke-virtual {v0}, Ld37/jq;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_19

    iget-object v3, p0, Lcom/anthropic/claude/app/b5;->B:Lj63/bb;

    iget-object v0, v3, Lj63/bb;->G:Lj4/x;

    invoke-virtual {v0}, Lj4/x;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_d

    :cond_c
    const/4 v1, 0x0

    goto :goto_3

    :cond_d
    invoke-virtual {v0}, Lj4/x;->listIterator()Ljava/util/ListIterator;

    move-result-object p3

    :cond_e
    move-object/from16 v0, p3

    check-cast v0, Lj4/b6;

    invoke-virtual {v0}, Lj4/b6;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_c

    invoke-virtual {v0}, Lj4/b6;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj63/b3;

    move-object/from16 v1, p2

    invoke-virtual {v3, v0, v1}, Lj63/bb;->Z(Lj63/b3;Lj63/b9;)Z

    move-result v0

    const/4 v1, 0x1

    if-eqz v0, :cond_e

    :goto_3
    iget-object v0, p1, Lc09/b6;->CH:Ljava/lang/Object;

    check-cast v0, Lp69/b;

    invoke-interface {v0}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/anthropic/router/model/Destination;

    if-nez v1, :cond_f

    iget-object v0, p1, Lc09/b6;->CJ:Ljava/lang/Object;

    check-cast v0, Lp69/b;

    invoke-interface {v0}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Collection;

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_10

    :cond_f
    iget-object v0, p0, Lcom/anthropic/claude/app/b5;->C:Ld37/jp;

    instance-of v1, v3, Lcom/anthropic/claude/chat/navigation/Chat;

    const/4 v13, 0x0

    if-eqz v1, :cond_11

    move-object v1, v3

    check-cast v1, Lcom/anthropic/claude/chat/navigation/Chat;

    new-instance v2, Lc38/q;

    iget-object v0, v0, Ld37/jp;->C:Le59/h;

    const/4 v4, 0x4

    invoke-direct {v2, v0, v4}, Lc38/q;-><init>(Ljava/lang/Object;B)V

    invoke-static {v1, v2}, Lcom/anthropic/claude/chat/navigation/f;->N(Lcom/anthropic/claude/chat/navigation/Chat;Lp69/g;)Z

    move-result v0

    if-eqz v0, :cond_11

    iget-object v0, v1, Lcom/anthropic/claude/chat/navigation/Chat;->B:Ld98/b50;

    iget-object v0, v0, Ld98/b50;->BW:Le32/rs;

    sget-object v1, Le32/rs;->CG:Le32/rs;

    if-eq v0, v1, :cond_11

    iget-object v0, p1, Lc09/b6;->CK:Ljava/lang/Object;

    check-cast v0, Lp69/b;

    invoke-interface {v0}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_11

    :cond_10
    iget-object v0, p0, Lcom/anthropic/claude/app/b5;->C:Ld37/jp;

    invoke-virtual {v0, v3}, Ld37/jp;->B(Lcom/anthropic/router/model/Destination;)Lj63/c0;

    move-result-object v13

    :cond_11
    iget-object v4, v12, Lj63/b9;->J:Ljava/util/Set;

    check-cast v4, Ljava/lang/Iterable;

    instance-of v0, v4, Ljava/util/Collection;

    if-eqz v0, :cond_12

    move-object v0, v4

    check-cast v0, Ljava/util/Collection;

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_14

    :cond_12
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :cond_13
    invoke-interface/range {p2 .. p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_14

    invoke-interface/range {p2 .. p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj63/c0;

    invoke-static {v0, v13}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_13

    invoke-virtual {p0, v12, p1}, Lcom/anthropic/claude/app/b5;->B(Lj63/b9;Lc09/b6;)V

    goto/16 :goto_8

    :cond_14
    if-eqz v13, :cond_17

    iget-object v0, p1, Lc09/b6;->CN:Ljava/lang/Object;

    check-cast v0, Lp69/b;

    invoke-interface {v0}, Lp69/b;->invoke()Ljava/lang/Object;

    iget-object p0, p0, Lcom/anthropic/claude/app/b5;->B:Lj63/bb;

    iget-object p1, p0, Lj63/bb;->D:Lo88/f;

    monitor-enter p1

    :try_start_1
    iget-object v10, p0, Lj63/bb;->G:Lj4/x;

    invoke-virtual {v10}, Lj4/x;->size()I

    move-result p2

    const/4 v11, 0x0

    :goto_4
    move/from16 v0, p2

    if-ge v11, v0, :cond_16

    invoke-virtual {v10, v11}, Lj4/x;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj63/b3;

    invoke-virtual {p0, v0, v12}, Lj63/bb;->Z(Lj63/b3;Lj63/b9;)Z

    move-result v1

    if-eqz v1, :cond_15

    new-instance v2, Lj63/bn;

    invoke-direct {v2, v13}, Lj63/bn;-><init>(Lj63/c0;)V

    const/4 v1, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const-wide/16 v5, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/16 v9, 0x1fd

    invoke-static/range {v0 .. v9}, Lj63/b3;->B38(Lj63/b3;Lj63/n;Lj63/bv;Lg74/b1;Ljava/lang/String;JLj63/m;Ljava/util/Set;I)Lj63/b3;

    move-result-object v0

    goto :goto_5

    :catchall_1
    move-exception v0

    goto :goto_6

    :cond_15
    :goto_5
    invoke-virtual {v10, v11, v0}, Lj4/x;->set(ILjava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    add-int/lit8 v11, v11, 0x1

    goto :goto_4

    :cond_16
    monitor-exit p1

    goto :goto_8

    :goto_6
    monitor-exit p1

    throw v0

    :cond_17
    iget-object v0, p0, Lcom/anthropic/claude/app/b5;->C:Ld37/jp;

    instance-of v1, v3, Lcom/anthropic/claude/chat/navigation/Chat;

    if-eqz v1, :cond_18

    iget-object v0, v0, Ld37/jp;->C:Le59/h;

    check-cast v3, Lcom/anthropic/claude/chat/navigation/Chat;

    iget-object v1, v3, Lcom/anthropic/claude/chat/navigation/Chat;->B:Ld98/b50;

    invoke-virtual {v1}, Ld98/b50;->C()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Le59/h;->BW(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_18

    invoke-virtual {p0, v12, p1}, Lcom/anthropic/claude/app/b5;->B(Lj63/b9;Lc09/b6;)V

    goto :goto_8

    :cond_18
    iget-object p0, p0, Lcom/anthropic/claude/app/b5;->B:Lj63/bb;

    invoke-virtual {p0, v12, v5}, Lj63/bb;->B4(Lj63/b9;Z)V

    goto :goto_8

    :cond_19
    iget-object v0, p0, Lcom/anthropic/claude/app/b5;->J:Ld37/js;

    iput-object p1, v9, Lc72/b9;->CG:Ljava/lang/Object;

    iput-object v12, v9, Lc72/b9;->CK:Ljava/lang/Object;

    iput-boolean v5, v9, Lc72/b9;->CJ:Z

    invoke-virtual {v0, v9}, Lg51/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v6, :cond_1a

    return-object v6

    :cond_1a
    :goto_7
    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_1b

    iget-object p0, p0, Lcom/anthropic/claude/app/b5;->B:Lj63/bb;

    invoke-virtual {p0, v12}, Lj63/bb;->BF(Lj63/b9;)V

    goto :goto_8

    :cond_1b
    invoke-virtual {p0, v12, p1}, Lcom/anthropic/claude/app/b5;->B(Lj63/b9;Lc09/b6;)V

    goto :goto_8

    :cond_1c
    invoke-virtual {p0, v12, p1}, Lcom/anthropic/claude/app/b5;->B(Lj63/b9;Lc09/b6;)V

    :cond_1d
    :goto_8
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0

    :goto_9
    monitor-exit v4

    throw v0
.end method
