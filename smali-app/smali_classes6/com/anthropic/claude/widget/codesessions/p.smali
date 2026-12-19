.class public abstract Lcom/anthropic/claude/widget/codesessions/p;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final B(Ljava/util/List;)Ljava/util/ArrayList;
    .locals 11

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    move-object v0, v4

    check-cast v0, Lj18/d59;

    invoke-static {v0}, Lj18/df4;->Q(Lj18/d59;)Z

    move-result v1

    if-nez v1, :cond_0

    invoke-static {v0}, Lj18/df4;->B0(Lj18/d59;)Z

    move-result v1

    if-nez v1, :cond_0

    iget-object v0, v0, Lj18/d59;->B2:Ljava/util/List;

    if-nez v0, :cond_1

    sget-object v0, Lp52/b9;->CF:Lp52/b9;

    :cond_1
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_3

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :cond_2
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    const-string v1, "cowork-dispatch-local"

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    const-string v1, "cowork-dispatch-child"

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    goto :goto_0

    :cond_3
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_4
    new-instance v0, Lk89/b6;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    invoke-static {v3, v0}, Lp52/b2;->DD(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    move-result-object v0

    const/4 v10, 0x5

    invoke-static {v0, v10}, Lp52/b2;->DJ(Ljava/lang/Iterable;I)Ljava/util/List;

    move-result-object v0

    new-instance p0, Ljava/util/ArrayList;

    const/16 v1, 0xa

    invoke-static {v0, v1}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    move-result v1

    invoke-direct {p0, v1}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v8

    :goto_1
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_f

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lj18/d59;

    new-instance v0, Lcom/anthropic/claude/widget/codesessions/q$b;

    iget-object v1, v7, Lj18/d59;->C:Ljava/lang/String;

    invoke-static {v7}, Lj18/df4;->B(Lj18/d59;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v7}, Lf16/ck8;->C(Lj18/d59;)Ljava/lang/String;

    move-result-object v4

    const/4 v3, 0x0

    if-eqz v4, :cond_5

    const/16 v3, 0x2f

    invoke-static {v4, v3, v4}, Lp79/x;->F0(Ljava/lang/String;CLjava/lang/String;)Ljava/lang/String;

    move-result-object v3

    :cond_5
    invoke-static {v7}, Lf16/bb2;->B(Lj18/d59;)Lj18/bp0;

    move-result-object v5

    const/4 v4, 0x0

    if-eqz v5, :cond_6

    iget-object v4, v5, Lj18/bp0;->C:Ljava/lang/String;

    :cond_6
    iget-object v5, v7, Lj18/d59;->B1:Lj18/d66;

    if-eqz v5, :cond_7

    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    move-result v5

    if-eqz v5, :cond_b

    const/4 v6, 0x1

    if-eq v5, v6, :cond_a

    const/4 v6, 0x2

    if-eq v5, v6, :cond_b

    const/4 v6, 0x3

    if-eq v5, v6, :cond_9

    if-eq v5, v10, :cond_8

    :cond_7
    sget-object v5, Lk89/b8;->CK:Lk89/b8;

    goto :goto_2

    :cond_8
    sget-object v5, Lk89/b8;->CH:Lk89/b8;

    goto :goto_2

    :cond_9
    sget-object v5, Lk89/b8;->CG:Lk89/b8;

    goto :goto_2

    :cond_a
    sget-object v5, Lk89/b8;->CF:Lk89/b8;

    goto :goto_2

    :cond_b
    sget-object v5, Lk89/b8;->CJ:Lk89/b8;

    :goto_2
    iget-object v6, v7, Lj18/d59;->K:Lp80/n;

    invoke-static {v7}, Lj18/df4;->M(Lj18/d59;)Z

    move-result v9

    if-eqz v9, :cond_d

    const/4 v9, 0x0

    invoke-static {v7, v9, v9}, Lf16/cm;->BX(Lj18/d59;Lj18/tl;Z)Z

    move-result v9

    invoke-static {v7, v9}, Lf16/cm;->C0(Lj18/d59;Z)Z

    move-result v7

    if-eqz v7, :cond_c

    sget-object v7, Lk89/b7;->CJ:Lk89/b7;

    goto :goto_3

    :cond_c
    sget-object v7, Lk89/b7;->CH:Lk89/b7;

    goto :goto_3

    :cond_d
    invoke-static {v7}, Lj18/df4;->N(Lj18/d59;)Z

    move-result v7

    if-eqz v7, :cond_e

    sget-object v7, Lk89/b7;->CG:Lk89/b7;

    goto :goto_3

    :cond_e
    sget-object v7, Lk89/b7;->CF:Lk89/b7;

    :goto_3
    invoke-direct/range {v0 .. v7}, Lcom/anthropic/claude/widget/codesessions/q$b;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lk89/b8;Lp80/n;Lk89/b7;)V

    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_f
    return-object p0
.end method
