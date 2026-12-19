.class public abstract Lcom/anthropic/claude/sunnypuddle/feed/b;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final B(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    invoke-static {p0}, Lcom/anthropic/claude/sunnypuddle/feed/b;->C(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    if-eqz p0, :cond_0

    return-object p0

    :cond_0
    new-instance v0, Lcom/anthropic/claude/sunnypuddle/feed/Undrawable;

    invoke-direct {v0}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw v0
.end method

.method public static final C(Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    invoke-static {p0}, Lk33/t;->V(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    const/4 v1, 0x0

    const/4 v2, 0x0

    if-eqz p0, :cond_1

    :goto_0
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v0

    if-ge v2, v0, :cond_1

    invoke-virtual {p0, v2}, Ljava/lang/String;->charAt(I)C

    move-result v0

    invoke-static {v0}, Ljava/lang/Character;->isLetterOrDigit(C)Z

    move-result v0

    if-eqz v0, :cond_0

    const-string v0, "@i18n:"

    invoke-static {p0, v0, v1}, Lp79/x;->CF(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v0

    if-nez v0, :cond_1

    const/16 v0, 0x7b

    invoke-static {p0, v0}, Lp79/x;->CG(Ljava/lang/CharSequence;C)Z

    move-result v0

    if-nez v0, :cond_1

    const/16 v0, 0x7d

    invoke-static {p0, v0}, Lp79/x;->CG(Ljava/lang/CharSequence;C)Z

    move-result v0

    if-nez v0, :cond_1

    return-object p0

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    return-object v1
.end method

.method public static final D(Lj81/bb;)Lj81/b1;
    .locals 13

    iget-boolean v0, p0, Lj81/bb;->B:Z

    if-nez v0, :cond_0

    const/4 v0, 0x0

    return-object v0

    :cond_0
    new-instance v0, Lj81/b1;

    iget-object v1, p0, Lj81/bb;->C:Lj81/bc_;

    iget-object v1, v1, Lj81/bc_;->B:Ljava/lang/String;

    invoke-static {v1}, Lcom/anthropic/claude/sunnypuddle/feed/b;->B(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    iget-object p0, p0, Lj81/bb;->C:Lj81/bc_;

    iget-object v1, p0, Lj81/bc_;->C:Ljava/lang/String;

    invoke-static {v1}, Lcom/anthropic/claude/sunnypuddle/feed/b;->B(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    sget-object v4, Lp52/b9;->CF:Lp52/b9;

    move-object v6, v4

    const/4 v1, 0x1

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const v12, 0x1f000

    invoke-direct/range {v0 .. v12}, Lj81/b1;-><init>(ZILjava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;I)V

    return-object v0
.end method

.method public static final F(Lj81/v;)Ld08/q;
    .locals 1

    iget-object v0, p0, Lj81/v;->B:Ljava/lang/String;

    invoke-static {v0}, Lcom/anthropic/claude/sunnypuddle/feed/b;->B(Ljava/lang/String;)Ljava/lang/String;

    iget-object v0, p0, Lj81/v;->C:Ljava/lang/String;

    if-eqz v0, :cond_0

    invoke-static {v0}, Lcom/anthropic/claude/sunnypuddle/feed/b;->C(Ljava/lang/String;)Ljava/lang/String;

    :cond_0
    iget-object v0, p0, Lj81/v;->G:Ljava/lang/String;

    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    move-result v0

    if-eqz v0, :cond_5

    iget-object v0, p0, Lj81/v;->H:Lj81/w;

    iget-object v0, v0, Lj81/w;->B:Ljava/lang/String;

    invoke-static {v0}, Lcom/anthropic/claude/sunnypuddle/feed/b;->B(Ljava/lang/String;)Ljava/lang/String;

    iget-object v0, p0, Lj81/v;->H:Lj81/w;

    iget-object v0, v0, Lj81/w;->C:Ljava/lang/String;

    if-eqz v0, :cond_1

    invoke-static {v0}, Lcom/anthropic/claude/sunnypuddle/feed/b;->C(Ljava/lang/String;)Ljava/lang/String;

    :cond_1
    iget-object v0, p0, Lj81/v;->H:Lj81/w;

    iget-object v0, v0, Lj81/w;->D:Ljava/lang/String;

    invoke-static {v0}, Lcom/anthropic/claude/sunnypuddle/feed/b;->B(Ljava/lang/String;)Ljava/lang/String;

    iget-object v0, p0, Lj81/v;->H:Lj81/w;

    iget-object v0, v0, Lj81/w;->F:Ljava/lang/String;

    if-eqz v0, :cond_2

    invoke-static {v0}, Lcom/anthropic/claude/sunnypuddle/feed/b;->C(Ljava/lang/String;)Ljava/lang/String;

    :cond_2
    iget-object v0, p0, Lj81/v;->H:Lj81/w;

    iget-object v0, v0, Lj81/w;->G:Ljava/lang/String;

    if-eqz v0, :cond_3

    invoke-static {v0}, Lcom/anthropic/claude/sunnypuddle/feed/b;->C(Ljava/lang/String;)Ljava/lang/String;

    :cond_3
    iget-object p0, p0, Lj81/v;->H:Lj81/w;

    iget-object v0, p0, Lj81/w;->H:Ljava/lang/String;

    if-eqz v0, :cond_4

    invoke-static {v0}, Lcom/anthropic/claude/sunnypuddle/feed/b;->C(Ljava/lang/String;)Ljava/lang/String;

    :cond_4
    new-instance v0, Ld08/q;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    return-object v0

    :cond_5
    new-instance v0, Lcom/anthropic/claude/sunnypuddle/feed/Undrawable;

    invoke-direct {v0}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw v0
.end method

.method public static final G(Lj81/b7;)Lj81/b1;
    .locals 23

    move-object/from16 v5, p0

    iget-object v0, v5, Lj81/b7;->H:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_c

    iget-object v0, v5, Lj81/b7;->H:Ljava/util/List;

    new-instance v4, Ljava/util/HashSet;

    invoke-direct {v4}, Ljava/util/HashSet;-><init>()V

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v16

    :cond_0
    :goto_0
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Lj81/b0;

    iget-object v1, v1, Lj81/b0;->B:Ljava/lang/String;

    invoke-virtual {v4, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v0

    iget-object v1, v5, Lj81/b7;->H:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    if-ne v0, v1, :cond_c

    iget-object v0, v5, Lj81/b7;->H:Ljava/util/List;

    if-eqz v0, :cond_2

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_c

    :cond_2
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v16

    :cond_3
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_c

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj81/b0;

    iget-object v0, v0, Lj81/b0;->B:Ljava/lang/String;

    iget-object v1, v5, Lj81/b7;->G:Ljava/lang/String;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    iget-object v0, v5, Lj81/b7;->J:Lj81/b8;

    iget-object v0, v0, Lj81/b8;->C:Ljava/util/List;

    new-instance v15, Ljava/util/ArrayList;

    const/16 v6, 0xa

    invoke-static {v0, v6}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    move-result v1

    invoke-direct {v15, v1}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v16

    :goto_1
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-static {v0}, Lcom/anthropic/claude/sunnypuddle/feed/b;->B(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v15, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_4
    iget-boolean v8, v5, Lj81/b7;->B:Z

    iget-boolean v0, v5, Lj81/b7;->C:Z

    if-eqz v0, :cond_5

    iget-object v0, v5, Lj81/b7;->D:Ljava/lang/String;

    if-eqz v0, :cond_5

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    if-eqz v0, :cond_5

    invoke-virtual {v15}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    const/4 v9, 0x1

    if-eqz v0, :cond_6

    :cond_5
    const/4 v9, 0x0

    :cond_6
    iget-object v10, v5, Lj81/b7;->D:Ljava/lang/String;

    iget v11, v5, Lj81/b7;->F:I

    iget-object v12, v5, Lj81/b7;->G:Ljava/lang/String;

    iget-object v0, v5, Lj81/b7;->H:Ljava/util/List;

    new-instance v13, Ljava/util/ArrayList;

    invoke-static {v0, v6}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    move-result v1

    invoke-direct {v13, v1}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v16

    :goto_2
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_8

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj81/b0;

    new-instance v3, Lj81/z;

    iget-object v4, v0, Lj81/b0;->B:Ljava/lang/String;

    iget-object v1, v0, Lj81/b0;->C:Ljava/lang/String;

    invoke-static {v1}, Lcom/anthropic/claude/sunnypuddle/feed/b;->B(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v0, v0, Lj81/b0;->D:Ljava/lang/String;

    const/4 v2, 0x0

    if-eqz v0, :cond_7

    invoke-static {v0}, Lcom/anthropic/claude/sunnypuddle/feed/b;->B(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    :cond_7
    invoke-direct {v3, v4, v1, v2}, Lj81/z;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v13, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_8
    iget-object v0, v5, Lj81/b7;->J:Lj81/b8;

    iget-object v0, v0, Lj81/b8;->B:Ljava/lang/String;

    invoke-static {v0}, Lcom/anthropic/claude/sunnypuddle/feed/b;->B(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v14

    iget-object v0, v5, Lj81/b7;->J:Lj81/b8;

    iget-object v0, v0, Lj81/b8;->D:Ljava/lang/String;

    invoke-static {v0}, Lcom/anthropic/claude/sunnypuddle/feed/b;->B(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v16

    iget-object v0, v5, Lj81/b7;->J:Lj81/b8;

    iget-object v0, v0, Lj81/b8;->F:Ljava/lang/String;

    invoke-static {v0}, Lcom/anthropic/claude/sunnypuddle/feed/b;->B(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v17

    iget-object v0, v5, Lj81/b7;->J:Lj81/b8;

    iget-object v0, v0, Lj81/b8;->G:Ljava/lang/String;

    const/16 v18, 0x0

    if-eqz v0, :cond_9

    invoke-static {v0}, Lcom/anthropic/claude/sunnypuddle/feed/b;->B(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v18

    :cond_9
    iget-boolean v0, v5, Lj81/b7;->B:Z

    const/16 v19, 0x0

    if-eqz v0, :cond_a

    iget-boolean v0, v5, Lj81/b7;->K:Z

    if-eqz v0, :cond_a

    iget-object v0, v5, Lj81/b7;->J:Lj81/b8;

    iget-object v0, v0, Lj81/b8;->H:Ljava/lang/String;

    if-eqz v0, :cond_a

    invoke-static {v0}, Lcom/anthropic/claude/sunnypuddle/feed/b;->B(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v19

    :cond_a
    iget-object v0, v5, Lj81/b7;->J:Lj81/b8;

    iget-object v0, v0, Lj81/b8;->J:Ljava/lang/String;

    invoke-static {v0}, Lcom/anthropic/claude/sunnypuddle/feed/b;->C(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v20

    iget-object v0, v5, Lj81/b7;->J:Lj81/b8;

    iget-object v1, v0, Lj81/b8;->K:Ljava/util/List;

    move-object/from16 v21, v1

    iget-object v0, v0, Lj81/b8;->L:Ljava/lang/String;

    invoke-static {v0}, Lcom/anthropic/claude/sunnypuddle/feed/b;->C(Ljava/lang/String;)Ljava/lang/String;

    iget-object v0, v5, Lj81/b7;->L:Ljava/util/List;

    new-instance v3, Ljava/util/ArrayList;

    invoke-static {v0, v6}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    move-result v1

    invoke-direct {v3, v1}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v22

    :goto_3
    invoke-interface/range {v22 .. v22}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_b

    invoke-interface/range {v22 .. v22}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj81/x;

    new-instance v1, Lj81/qj;

    iget-object v2, v0, Lj81/x;->B:Ljava/lang/String;

    iget-object v0, v0, Lj81/x;->C:Ljava/lang/String;

    invoke-static {v0}, Lcom/anthropic/claude/sunnypuddle/feed/b;->C(Ljava/lang/String;)Ljava/lang/String;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_3

    :cond_b
    new-instance v7, Lj81/b1;

    invoke-direct/range {v7 .. v21}, Lj81/b1;-><init>(ZZLjava/lang/String;ILjava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V

    return-object v7

    :cond_c
    new-instance v0, Lcom/anthropic/claude/sunnypuddle/feed/Undrawable;

    invoke-direct {v0}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw v0
.end method
