.class public abstract Lcom/anthropic/claude/chat/navigation/f;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final B(Le59/h;Lcom/anthropic/claude/chat/navigation/Chat;)Z
    .locals 7

    iget-object v0, p1, Lcom/anthropic/claude/chat/navigation/Chat;->B:Ld98/b50;

    invoke-virtual {v0}, Ld98/b50;->C()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Le59/h;->BB(Ljava/lang/String;)Z

    move-result v0

    const/4 v6, 0x0

    if-nez v0, :cond_1

    iget-object v0, p1, Lcom/anthropic/claude/chat/navigation/Chat;->B:Ld98/b50;

    invoke-virtual {v0}, Ld98/b50;->C()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, Le59/h;->Z:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map;

    new-instance v2, Lk32/bp;

    invoke-direct {v2, v0}, Lk32/bp;-><init>(Ljava/lang/String;)V

    invoke-interface {v1, v2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p1, Lcom/anthropic/claude/chat/navigation/Chat;->B:Ld98/b50;

    invoke-virtual {v0}, Ld98/b50;->C()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Le59/h;->BF(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p1, Lcom/anthropic/claude/chat/navigation/Chat;->B:Ld98/b50;

    invoke-virtual {v0}, Ld98/b50;->C()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Le59/h;->BJ(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_1

    new-instance v0, Le58/c6;

    const/16 v1, 0x9

    invoke-direct {v0, p0, v6, v1}, Le58/c6;-><init>(Ljava/lang/Object;ZB)V

    iget-object v1, p1, Lcom/anthropic/claude/chat/navigation/Chat;->B:Ld98/b50;

    invoke-virtual {v1, v0}, Ld98/b50;->Q(Lp69/g;)Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p1, Lcom/anthropic/claude/chat/navigation/Chat;->B:Ld98/b50;

    iget-object v0, v0, Ld98/b50;->BW:Le32/rs;

    invoke-virtual {v0}, Le32/rs;->B()Z

    move-result v0

    if-eqz v0, :cond_1

    new-instance v1, Le58/c6;

    const/16 v0, 0xa

    invoke-direct {v1, p0, v6, v0}, Le58/c6;-><init>(Ljava/lang/Object;ZB)V

    new-instance v2, Le58/c6;

    const/16 v3, 0xb

    invoke-direct {v2, p0, v3, v6}, Le58/c6;-><init>(Ljava/lang/Object;BC)V

    new-instance v3, Le58/c6;

    const/16 v4, 0xc

    invoke-direct {v3, v6, p0, v4}, Le58/c6;-><init>(ILjava/lang/Object;B)V

    new-instance v4, Lb7/m;

    const/16 v5, 0x1b

    invoke-direct {v4, v5}, Lb7/m;-><init>(B)V

    new-instance v5, Le54/dj;

    invoke-direct {v5, v0}, Le54/dj;-><init>(B)V

    move-object v0, p1

    invoke-static/range {v0 .. v5}, Lcom/anthropic/claude/chat/navigation/f;->Z(Lcom/anthropic/claude/chat/navigation/Chat;Lp69/g;Lp69/g;Lp69/g;Lp69/b;Lp69/g;)Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-static {p0, p1}, Lcom/anthropic/claude/chat/navigation/f;->P(Le59/h;Lcom/anthropic/claude/chat/navigation/Chat;)Z

    move-result v0

    if-nez v0, :cond_1

    :cond_0
    const/4 v0, 0x1

    return v0

    :cond_1
    return v6
.end method

.method public static final B0(Ld98/b55;)Ld98/b50;
    .locals 61

    move-object/from16 v0, p0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x1

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const v20, 0x1fffcf

    invoke-static/range {v0 .. v20}, Ld98/b55;->T(Ld98/b55;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;ZZLjava/lang/String;ZLd98/k;ZLjava/lang/Long;Ljava/util/List;Ljava/util/List;Le32/rs;Ld98/d38;ZLjava/lang/Boolean;ZZI)Ld98/b50;

    move-result-object v0

    const/4 v5, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const/16 v35, 0x0

    const/16 v36, 0x0

    const/16 v37, 0x0

    const/16 v38, 0x0

    const/16 v39, 0x0

    const/16 v40, 0x0

    const/16 v41, 0x0

    const/16 v42, 0x0

    const/16 v43, 0x0

    const/16 v44, 0x0

    const/16 v45, 0x0

    const/16 v46, 0x0

    const/16 v47, 0x0

    const/16 v48, 0x0

    const/16 v49, 0x0

    const/16 v50, 0x0

    const/16 v51, 0x0

    const/16 v52, 0x0

    const/16 v53, 0x0

    const/16 v54, 0x0

    const/16 v55, 0x0

    const/16 v56, 0x0

    const/16 v57, 0x0

    const v58, -0x8001

    const/16 v59, -0x1

    const/16 v60, 0xfff

    invoke-static/range {v0 .. v60}, Ld98/b50;->B(Ld98/b50;Lk26/g;Ljava/lang/String;Ld12/c1;ZLjava/lang/String;ZZZZZZZZLjava/lang/String;Ljava/util/List;ZLh70/b6;ZLh70/p;Ljava/lang/Long;Ld98/cw1;Ld98/h;ZZZLjava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ld98/p;Ld98/c;Lh70/z;Lc84/g6;ZLk26/s;ZLe32/rs;ZZLc09/b6;ZZZZZZZZZZLjava/lang/String;Lk26/b;Ljava/lang/String;Ll04/bf;ZZIII)Ld98/b50;

    move-result-object v0

    return-object v0
.end method

.method public static final C(Ljava/lang/String;Ljava/lang/String;)Lcom/anthropic/claude/chat/navigation/Chat;
    .locals 37

    new-instance v0, Lcom/anthropic/claude/chat/navigation/Chat;

    new-instance v1, Ld98/b50;

    new-instance v2, Lk26/c;

    move-object/from16 v3, p0

    invoke-direct {v2, v3}, Lk26/c;-><init>(Ljava/lang/String;)V

    const/16 v36, 0xfff

    const/16 v26, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v34, -0x8

    const/16 v35, -0x1

    move-object/from16 v3, p1

    invoke-direct/range {v1 .. v36}, Ld98/b50;-><init>(Lk26/g;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;ZZLe37/bc_;ZZZZZLd98/cw1;Ld98/k;ZZLjava/lang/Long;ZLjava/util/List;Ljava/util/List;ILk26/s;Le32/rs;Ljava/lang/String;ZZLk26/b;Lc70/cp;III)V

    invoke-direct {v0, v1}, Lcom/anthropic/claude/chat/navigation/Chat;-><init>(Ld98/b50;)V

    return-object v0
.end method

.method public static final D(Le59/h;Lcom/anthropic/claude/chat/navigation/Chat;)Z
    .locals 3

    invoke-static {p0, p1}, Lcom/anthropic/claude/chat/navigation/f;->B(Le59/h;Lcom/anthropic/claude/chat/navigation/Chat;)Z

    move-result v0

    const/4 v2, 0x0

    if-eqz v0, :cond_1

    new-instance v0, Le58/c6;

    const/16 v1, 0xd

    invoke-direct {v0, p0, v2, v1}, Le58/c6;-><init>(Ljava/lang/Object;ZB)V

    iget-object v1, p1, Lcom/anthropic/claude/chat/navigation/Chat;->B:Ld98/b50;

    invoke-virtual {v1, v0}, Ld98/b50;->Q(Lp69/g;)Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p1, Lcom/anthropic/claude/chat/navigation/Chat;->B:Ld98/b50;

    invoke-virtual {v0}, Ld98/b50;->C()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Le59/h;->BH(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p1, Lcom/anthropic/claude/chat/navigation/Chat;->B:Ld98/b50;

    iget-boolean v0, v0, Ld98/b50;->Z:Z

    if-eqz v0, :cond_1

    :cond_0
    const/4 v0, 0x1

    return v0

    :cond_1
    return v2
.end method

.method public static final F(Le59/h;Lcom/anthropic/claude/chat/navigation/Chat;)Z
    .locals 1

    iget-object v0, p1, Lcom/anthropic/claude/chat/navigation/Chat;->B:Ld98/b50;

    invoke-virtual {v0}, Ld98/b50;->C()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Le59/h;->G(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-static {p0, p1}, Lcom/anthropic/claude/chat/navigation/f;->D(Le59/h;Lcom/anthropic/claude/chat/navigation/Chat;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public static final G(Le59/h;Lcom/anthropic/claude/chat/navigation/Chat;)Z
    .locals 3

    iget-object v0, p1, Lcom/anthropic/claude/chat/navigation/Chat;->B:Ld98/b50;

    invoke-virtual {v0}, Ld98/b50;->C()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Le59/h;->V(Ljava/lang/String;)Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    iget-object v0, p1, Lcom/anthropic/claude/chat/navigation/Chat;->B:Ld98/b50;

    invoke-virtual {v0}, Ld98/b50;->C()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Le59/h;->BD(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    new-instance v0, Le58/c6;

    const/16 v2, 0xe

    invoke-direct {v0, p0, v2, v1}, Le58/c6;-><init>(Ljava/lang/Object;BS)V

    invoke-static {p1, v0}, Lcom/anthropic/claude/chat/navigation/f;->N(Lcom/anthropic/claude/chat/navigation/Chat;Lp69/g;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    return v1
.end method

.method public static final H(Le59/h;Ljava/lang/String;)Z
    .locals 2

    invoke-virtual {p0, p1}, Le59/h;->W(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Le59/h;->BK:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map;

    new-instance v1, Lk32/bp;

    invoke-direct {v1, p1}, Lk32/bp;-><init>(Ljava/lang/String;)V

    invoke-interface {v0, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {p0, p1}, Le59/h;->BB(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {p0, p1}, Le59/h;->B4(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x0

    return v0

    :cond_0
    const/4 v0, 0x1

    return v0
.end method

.method public static final J(Ll04/cp;Ll04/bf;)Z
    .locals 3

    invoke-virtual {p0}, Ll04/cp;->M()Ll04/bb;

    move-result-object v2

    const/4 v1, 0x0

    if-eqz v2, :cond_1

    iget v0, v2, Ll04/bb;->B:I

    invoke-static {v0, p1}, Ll04/bf;->C(ILjava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    const/4 v2, 0x0

    :cond_0
    if-eqz v2, :cond_1

    iget-object v1, v2, Ll04/bb;->C:Lcom/anthropic/router/model/Destination;

    :cond_1
    instance-of v0, v1, Lcom/anthropic/claude/chat/navigation/ChatListOnTop;

    return v0
.end method

.method public static final K(Lcom/anthropic/claude/chat/navigation/Chat;)Z
    .locals 2

    iget-object v0, p0, Lcom/anthropic/claude/chat/navigation/Chat;->B:Ld98/b50;

    iget-boolean v1, v0, Ld98/b50;->D:Z

    if-eqz v1, :cond_0

    iget-object v1, v0, Ld98/b50;->C:Ljava/lang/String;

    if-nez v1, :cond_0

    iget-object v0, v0, Ld98/b50;->B:Lk26/g;

    instance-of v0, v0, Lk26/c;

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public static final L(Lcom/anthropic/claude/chat/navigation/Chat;Lp69/g;Lp69/g;)Z
    .locals 2

    iget-object v0, p0, Lcom/anthropic/claude/chat/navigation/Chat;->B:Ld98/b50;

    invoke-virtual {v0}, Ld98/b50;->C()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, p2}, Ld37/b5;->P(Ljava/lang/String;Lp69/g;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object p0, p0, Lcom/anthropic/claude/chat/navigation/Chat;->B:Ld98/b50;

    invoke-virtual {p0}, Ld98/b50;->C()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, p1}, Ld37/b5;->P(Ljava/lang/String;Lp69/g;)Ljava/lang/Object;

    move-result-object v0

    sget-object v1, Le59/l;->CF:Le59/l;

    if-ne v0, v1, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public static final M(Lcom/anthropic/claude/chat/navigation/Chat;Lp69/g;)Z
    .locals 2
    .annotation build Ldalvik/annotation/optimization/NeverInline;
    .end annotation

    iget-object p0, p0, Lcom/anthropic/claude/chat/navigation/Chat;->B:Ld98/b50;

    invoke-virtual {p0}, Ld98/b50;->C()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, p1}, Ld37/b5;->P(Ljava/lang/String;Lp69/g;)Ljava/lang/Object;

    move-result-object v0

    sget-object v1, Le59/l;->CH:Le59/l;

    if-ne v0, v1, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public static final N(Lcom/anthropic/claude/chat/navigation/Chat;Lp69/g;)Z
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/chat/navigation/Chat;->B:Ld98/b50;

    iget-boolean v0, p0, Ld98/b50;->D:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Ld98/b50;->C()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, p1}, Ld37/b5;->P(Ljava/lang/String;Lp69/g;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public static final P(Le59/h;Lcom/anthropic/claude/chat/navigation/Chat;)Z
    .locals 9

    iget-object v0, p1, Lcom/anthropic/claude/chat/navigation/Chat;->B:Ld98/b50;

    invoke-virtual {v0}, Ld98/b50;->C()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Le59/h;->B3(Ljava/lang/String;)Z

    move-result v0

    const/4 v7, 0x1

    if-nez v0, :cond_e

    iget-object v0, p1, Lcom/anthropic/claude/chat/navigation/Chat;->B:Ld98/b50;

    invoke-virtual {v0}, Ld98/b50;->C()Ljava/lang/String;

    move-result-object v0

    invoke-static {p0, v0}, Lcom/anthropic/claude/chat/navigation/f;->H(Le59/h;Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_e

    new-instance v0, Le58/c6;

    const/16 v1, 0xf

    const/4 v8, 0x0

    invoke-direct {v0, p0, v1, v8}, Le58/c6;-><init>(Ljava/lang/Object;BS)V

    invoke-static {p1, v0}, Lcom/anthropic/claude/chat/navigation/f;->N(Lcom/anthropic/claude/chat/navigation/Chat;Lp69/g;)Z

    move-result v0

    if-eqz v0, :cond_d

    iget-object v0, p1, Lcom/anthropic/claude/chat/navigation/Chat;->B:Ld98/b50;

    invoke-virtual {v0}, Ld98/b50;->C()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Le59/h;->BD(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_e

    iget-object p1, p1, Lcom/anthropic/claude/chat/navigation/Chat;->B:Ld98/b50;

    invoke-virtual {p1}, Ld98/b50;->C()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p0, v3}, Le59/h;->BJ(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_d

    invoke-virtual {p0, v3}, Le59/h;->BG(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_e

    iget-object v0, p0, Le59/h;->H:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map;

    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v4

    check-cast v4, Ljava/lang/Iterable;

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :cond_0
    :goto_0
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Le59/g;

    iget-object v1, v1, Le59/g;->B:Ljava/lang/String;

    invoke-static {v1, v3}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    new-instance v5, Ljava/util/ArrayList;

    const/16 v2, 0xa

    invoke-static {p1, v2}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    move-result v0

    invoke-direct {v5, v0}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result v6

    const/4 v3, 0x0

    :goto_1
    if-ge v3, v6, :cond_3

    invoke-virtual {p1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    add-int/2addr v3, v7

    check-cast v0, Le59/g;

    iget-object v0, v0, Le59/g;->C:Ljava/lang/String;

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    new-instance v1, Lk32/dn;

    invoke-direct {v1, v0}, Lk32/dn;-><init>(Ljava/lang/String;)V

    :cond_2
    invoke-virtual {v5, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_3
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_4
    :goto_2
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_6

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    move-object v0, v6

    check-cast v0, Le59/g;

    iget-object v0, v0, Le59/g;->C:Ljava/lang/String;

    const/4 v1, 0x0

    if-eqz v0, :cond_5

    new-instance v1, Lk32/dn;

    invoke-direct {v1, v0}, Lk32/dn;-><init>(Ljava/lang/String;)V

    :cond_5
    invoke-virtual {v5, v1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_6
    new-instance v5, Ljava/util/ArrayList;

    invoke-static {v3, v2}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    move-result v0

    invoke-direct {v5, v0}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v6

    const/4 v4, 0x0

    :goto_3
    if-ge v4, v6, :cond_7

    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    add-int/2addr v4, v7

    check-cast v0, Le59/g;

    iget-object v0, v0, Le59/g;->B:Ljava/lang/String;

    new-instance v1, Lk32/bp;

    invoke-direct {v1, v0}, Lk32/bp;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_3

    :cond_7
    invoke-static {v5}, Lp52/b2;->BS(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v6

    const/4 v5, 0x0

    :goto_4
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_c

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lk32/bp;

    iget-object v0, v0, Lk32/bp;->B:Ljava/lang/String;

    iget-object v1, p0, Le59/h;->B3:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map;

    invoke-static {v0, v1}, Ld54/ss;->B6(Ljava/lang/String;Ljava/util/Map;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map;

    if-nez v0, :cond_8

    sget-object v0, Lp52/bb;->CF:Lp52/bb;

    :cond_8
    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v4

    check-cast v4, Ljava/lang/Iterable;

    instance-of v0, v4, Ljava/util/Collection;

    const/4 v3, 0x0

    if-eqz v0, :cond_9

    move-object v0, v4

    check-cast v0, Ljava/util/Collection;

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_b

    :cond_9
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_a
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_b

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_a

    add-int/2addr v3, v7

    if-gez v3, :cond_a

    invoke-static {}, Lp52/v;->B2()V

    throw v8

    :cond_b
    add-int/2addr v5, v3

    goto :goto_4

    :cond_c
    if-gt v5, v7, :cond_e

    :cond_d
    return v8

    :cond_e
    return v7
.end method

.method public static final Q(Le59/h;Lh70/b2;Ld98/b55;)Ld03/b0;
    .locals 3

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Lh70/b2;->B39()Z

    move-result p1

    const/4 v0, 0x1

    if-eq p1, v0, :cond_1

    :cond_0
    const/4 v0, 0x0

    :cond_1
    new-instance v1, Ld03/b0;

    const/16 v2, 0xe

    invoke-direct {v1, v0, p2, p0, v2}, Ld03/b0;-><init>(ZLjava/lang/Object;Ljava/lang/Object;B)V

    return-object v1
.end method

.method public static final R(Ll04/cp;Ljava/lang/String;Lp69/g;Lp69/g;)Z
    .locals 3

    invoke-static {p1, p2}, Ld37/b5;->P(Ljava/lang/String;Lp69/g;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_8

    invoke-static {p1, p3}, Ld37/b5;->P(Ljava/lang/String;Lp69/g;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_8

    iget-object p0, p0, Ll04/cp;->B:Ljava/util/List;

    if-eqz p0, :cond_0

    invoke-interface {p0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_7

    :cond_0
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :cond_1
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_7

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ll04/fq;

    iget-object p0, v0, Ll04/fq;->H:Ljava/util/ArrayList;

    if-eqz p0, :cond_2

    invoke-virtual {p0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_1

    :cond_2
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    move-result p3

    const/4 v2, 0x0

    :cond_3
    if-ge v2, p3, :cond_1

    invoke-virtual {p0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    add-int/lit8 v2, v2, 0x1

    check-cast v0, Ll04/bb;

    iget-object v0, v0, Ll04/bb;->C:Lcom/anthropic/router/model/Destination;

    instance-of v1, v0, Lcom/anthropic/claude/chat/navigation/Chat;

    if-eqz v1, :cond_4

    check-cast v0, Lcom/anthropic/claude/chat/navigation/Chat;

    goto :goto_0

    :cond_4
    const/4 v0, 0x0

    :goto_0
    const/4 v1, 0x0

    if-eqz v0, :cond_5

    iget-object v0, v0, Lcom/anthropic/claude/chat/navigation/Chat;->B:Ld98/b50;

    if-eqz v0, :cond_5

    invoke-virtual {v0}, Ld98/b50;->C()Ljava/lang/String;

    move-result-object v1

    :cond_5
    const/4 v0, 0x0

    if-eqz v1, :cond_6

    invoke-virtual {v1, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    :cond_6
    if-eqz v0, :cond_3

    goto :goto_1

    :cond_7
    const/4 v0, 0x0

    return v0

    :cond_8
    :goto_1
    const/4 v0, 0x1

    return v0
.end method

.method public static final S(Le59/h;Ld98/b50;)Z
    .locals 2

    invoke-virtual {p1}, Ld98/b50;->C()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v1}, Le59/h;->B3(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_1

    iget-boolean p1, p1, Ld98/b50;->D:Z

    if-eqz p1, :cond_0

    invoke-virtual {p0, v1}, Le59/h;->Z(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {p0, v1}, Le59/h;->T(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_1

    invoke-virtual {p0, v1}, Le59/h;->BH(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-static {p0, v1}, Lcom/anthropic/claude/chat/navigation/f;->H(Le59/h;Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_1

    invoke-virtual {p0, v1}, Le59/h;->G(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_1

    :cond_0
    const/4 v0, 0x0

    return v0

    :cond_1
    const/4 v0, 0x1

    return v0
.end method

.method public static final T(Le58/bc_;Z)Lcom/anthropic/claude/chat/navigation/ChatOpenedForTyping$Pick;
    .locals 1

    if-eqz p1, :cond_0

    iget-object p0, p0, Le58/bc_;->B:Lg21/k;

    sget-object v0, Le58/bb;->C:Le58/bb;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Le58/bb;->K()Lg21/n;

    move-result-object v0

    invoke-static {p0, v0}, Lg21/p;->C(Lg21/r;Lg21/n;)Z

    move-result v0

    if-eqz v0, :cond_0

    new-instance v0, Lcom/anthropic/claude/chat/navigation/ChatOpenedForTyping$Pick;

    invoke-direct {v0}, Lcom/anthropic/claude/chat/navigation/ChatOpenedForTyping$Pick;-><init>()V

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public static final V(Ll04/cp;)Z
    .locals 2

    const-string v0, "chats"

    invoke-virtual {p0, v0}, Ll04/cp;->V(Ljava/lang/String;)Ll04/fq;

    move-result-object v1

    if-eqz v1, :cond_1

    iget-object p0, p0, Ll04/cp;->C:Ljava/lang/String;

    const/4 v1, 0x0

    if-eqz p0, :cond_0

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    :cond_0
    if-nez v1, :cond_1

    const/4 v0, 0x0

    return v0

    :cond_1
    const/4 v0, 0x1

    return v0
.end method

.method public static final W(Ld98/b55;Ld98/b50;ZLd98/l;)Ld98/b50;
    .locals 61

    move-object/from16 v8, p1

    iget-object v1, v8, Ld98/b50;->B:Lk26/g;

    iget-object v2, v8, Ld98/b50;->C:Ljava/lang/String;

    iget-object v3, v8, Ld98/b50;->BT:Lk26/s;

    iget-boolean v4, v8, Ld98/b50;->K:Z

    move-object/from16 v0, p0

    move/from16 v5, p2

    move-object/from16 v6, p3

    invoke-virtual/range {v0 .. v6}, Ld98/b55;->J(Lk26/g;Ljava/lang/String;Lk26/s;ZZLd98/l;)Ld98/b50;

    move-result-object v0

    invoke-static {v0, v8}, Le58/c8;->L(Ld98/b50;Ld98/b50;)Ld98/b50;

    move-result-object v0

    iget-boolean v6, v8, Ld98/b50;->M:Z

    iget-boolean v7, v8, Ld98/b50;->N:Z

    iget-boolean v1, v8, Ld98/b50;->BV:Z

    move/from16 v37, v1

    iget-object v1, v8, Ld98/b50;->CN:Ljava/lang/String;

    move-object/from16 v54, v1

    iget-boolean v10, v8, Ld98/b50;->R:Z

    move-object/from16 v1, p0

    iget-object v1, v1, Ld98/b55;->M:Ld98/c95;

    iget-object v2, v8, Ld98/b50;->CH:Lk26/b;

    if-eqz v2, :cond_0

    invoke-virtual {v1, v2}, Ld98/c95;->B(Lk26/b;)Z

    move-result v1

    if-nez v1, :cond_1

    :cond_0
    const/4 v2, 0x0

    :cond_1
    iget-boolean v1, v8, Ld98/b50;->BR:Z

    move/from16 v35, v1

    move-object/from16 v53, v2

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const/16 v36, 0x0

    const/16 v38, 0x0

    const/16 v39, 0x0

    const/16 v40, 0x0

    const/16 v41, 0x0

    const/16 v42, 0x0

    const/16 v43, 0x0

    const/16 v44, 0x0

    const/16 v45, 0x0

    const/16 v46, 0x0

    const/16 v47, 0x0

    const/16 v48, 0x0

    const/16 v49, 0x0

    const/16 v50, 0x0

    const/16 v51, 0x0

    const/16 v52, 0x0

    const/16 v55, 0x0

    const/16 v56, 0x0

    const/16 v57, 0x0

    const/16 v58, -0x2601

    const v59, -0x8801

    const/16 v60, 0xf7b

    invoke-static/range {v0 .. v60}, Ld98/b50;->B(Ld98/b50;Lk26/g;Ljava/lang/String;Ld12/c1;ZLjava/lang/String;ZZZZZZZZLjava/lang/String;Ljava/util/List;ZLh70/b6;ZLh70/p;Ljava/lang/Long;Ld98/cw1;Ld98/h;ZZZLjava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ld98/p;Ld98/c;Lh70/z;Lc84/g6;ZLk26/s;ZLe32/rs;ZZLc09/b6;ZZZZZZZZZZLjava/lang/String;Lk26/b;Ljava/lang/String;Ll04/bf;ZZIII)Ld98/b50;

    move-result-object v0

    return-object v0
.end method

.method public static final X(Le59/h;Lcom/anthropic/claude/chat/navigation/Chat;Ljava/lang/String;)Z
    .locals 4

    iget-object v0, p1, Lcom/anthropic/claude/chat/navigation/Chat;->B:Ld98/b50;

    iget-object v1, v0, Ld98/b50;->BW:Le32/rs;

    sget-object v2, Le32/rs;->CF:Le32/rs;

    if-ne v1, v2, :cond_c

    invoke-virtual {v0}, Ld98/b50;->C()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p1, Lcom/anthropic/claude/chat/navigation/Chat;->B:Ld98/b50;

    iget-object v1, v1, Ld98/b50;->C:Ljava/lang/String;

    invoke-virtual {p0, v0}, Le59/h;->B9(Ljava/lang/String;)Le59/d;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Le59/d;->V0()Ljava/lang/String;

    move-result-object v1

    :cond_0
    const/4 v0, 0x0

    if-eqz v1, :cond_1

    new-instance v0, Lk32/dn;

    invoke-direct {v0, v1}, Lk32/dn;-><init>(Ljava/lang/String;)V

    :cond_1
    const/4 v1, 0x0

    if-eqz v0, :cond_2

    iget-object v1, v0, Lk32/dn;->B:Ljava/lang/String;

    :cond_2
    if-nez v1, :cond_4

    const/4 v0, 0x1

    if-eqz p2, :cond_5

    :cond_3
    const/4 v0, 0x0

    goto :goto_0

    :cond_4
    if-eqz p2, :cond_3

    invoke-virtual {v1, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    :cond_5
    :goto_0
    if-nez v0, :cond_b

    iget-object p1, p1, Lcom/anthropic/claude/chat/navigation/Chat;->B:Ld98/b50;

    invoke-virtual {p1}, Ld98/b50;->C()Ljava/lang/String;

    move-result-object p1

    iget-object p0, p0, Le59/h;->H:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map;

    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v3

    check-cast v3, Ljava/lang/Iterable;

    instance-of v0, v3, Ljava/util/Collection;

    if-eqz v0, :cond_6

    move-object v0, v3

    check-cast v0, Ljava/util/Collection;

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_c

    :cond_6
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_7
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_c

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Le59/g;

    iget-object v1, v0, Le59/g;->B:Ljava/lang/String;

    invoke-static {v1, p1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_7

    iget-object v0, v0, Le59/g;->C:Ljava/lang/String;

    if-nez v0, :cond_9

    const/4 v0, 0x1

    if-eqz p2, :cond_a

    :cond_8
    const/4 v0, 0x0

    goto :goto_1

    :cond_9
    if-eqz p2, :cond_8

    invoke-virtual {v0, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    :cond_a
    :goto_1
    if-eqz v0, :cond_7

    :cond_b
    const/4 v0, 0x1

    return v0

    :cond_c
    const/4 v0, 0x0

    return v0
.end method

.method public static final Z(Lcom/anthropic/claude/chat/navigation/Chat;Lp69/g;Lp69/g;Lp69/g;Lp69/b;Lp69/g;)Z
    .locals 3

    iget-object v0, p0, Lcom/anthropic/claude/chat/navigation/Chat;->B:Ld98/b50;

    invoke-virtual {v0}, Ld98/b50;->C()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, p1}, Ld37/b5;->P(Ljava/lang/String;Lp69/g;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Le59/l;

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    const/4 v2, 0x1

    if-eq v0, v2, :cond_1

    const/4 v1, 0x2

    if-eq v0, v1, :cond_0

    invoke-static {p0}, Lcom/anthropic/claude/chat/navigation/f;->K(Lcom/anthropic/claude/chat/navigation/Chat;)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/anthropic/claude/chat/navigation/Chat;->B:Ld98/b50;

    iget-object v1, v0, Ld98/b50;->BQ:Lc84/g6;

    if-nez v1, :cond_1

    invoke-virtual {v0}, Ld98/b50;->C()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, p2}, Ld37/b5;->P(Ljava/lang/String;Lp69/g;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, Lcom/anthropic/claude/chat/navigation/Chat;->B:Ld98/b50;

    invoke-virtual {v0}, Ld98/b50;->C()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, p3}, Ld37/b5;->P(Ljava/lang/String;Lp69/g;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_1

    iget-object p0, p0, Lcom/anthropic/claude/chat/navigation/Chat;->B:Ld98/b50;

    invoke-interface {p5, p0}, Lp69/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_1

    goto :goto_0

    :cond_0
    invoke-interface {p4}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_1

    :goto_0
    return v2

    :cond_1
    const/4 v0, 0x0

    return v0
.end method
