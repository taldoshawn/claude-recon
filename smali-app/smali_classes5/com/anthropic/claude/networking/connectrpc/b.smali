.class public abstract Lcom/anthropic/claude/networking/connectrpc/b;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final B(Lq14/b4;Li28/b;Ljava/util/Map;I)Lcom/anthropic/claude/networking/rpc/contract/ConnectException;
    .locals 8

    const-string v0, "code"

    invoke-static {p0, v0}, Lcom/anthropic/claude/networking/connectrpc/b;->J(Lq14/b4;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    new-instance v4, Lp52/d;

    sget-object v0, Li28/b;->K4:Lp61/c;

    const/4 v1, 0x0

    invoke-direct {v4, v0, v1}, Lp52/d;-><init>(Ljava/lang/Object;B)V

    :cond_0
    invoke-virtual {v4}, Lp52/d;->hasNext()Z

    move-result v0

    const/4 v3, 0x0

    if-eqz v0, :cond_1

    invoke-virtual {v4}, Lp52/d;->next()Ljava/lang/Object;

    move-result-object v3

    move-object v0, v3

    check-cast v0, Li28/b;

    iget-object v0, v0, Li28/b;->CF:Ljava/lang/String;

    invoke-virtual {v0, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    :cond_1
    check-cast v3, Li28/b;

    if-eqz v3, :cond_2

    move-object p1, v3

    :cond_2
    const-string v0, "message"

    invoke-static {p0, v0}, Lcom/anthropic/claude/networking/connectrpc/b;->J(Lq14/b4;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const-string v0, "details"

    invoke-virtual {p0, v0}, Lq14/b4;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lq14/n;

    if-eqz v3, :cond_9

    sget-object v0, Lq14/b1;->INSTANCE:Lq14/b1;

    invoke-virtual {v3, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_9

    instance-of v0, v3, Lq14/f;

    if-eqz v0, :cond_8

    check-cast v3, Lq14/f;

    iget-object v0, v3, Lq14/f;->CF:Ljava/util/List;

    new-instance v5, Ljava/util/ArrayList;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v1

    invoke-direct {v5, v1}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_3
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_a

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lq14/n;

    instance-of v0, v3, Lq14/b4;

    if-eqz v0, :cond_7

    check-cast v3, Lq14/b4;

    const-string v0, "value"

    invoke-static {v3, v0}, Lcom/anthropic/claude/networking/connectrpc/b;->J(Lq14/b4;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "type"

    invoke-static {v3, v1}, Lcom/anthropic/claude/networking/connectrpc/b;->J(Lq14/b4;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_3

    if-eqz v0, :cond_5

    invoke-static {v0}, Lq41/b;->B(Ljava/lang/String;)[B

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_4

    new-instance v1, Lq41/p;

    invoke-direct {v1, v0}, Lq41/p;-><init>([B)V

    :cond_4
    if-nez v1, :cond_6

    :cond_5
    sget-object v1, Lq41/p;->CJ:Lq41/p;

    :cond_6
    new-instance v0, Li28/c;

    invoke-direct {v0, v3, v1}, Li28/c;-><init>(Ljava/lang/String;Lq41/p;)V

    invoke-virtual {v5, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_7
    invoke-static {v3}, Lcom/anthropic/claude/networking/connectrpc/b;->M(Lq14/n;)Lcom/anthropic/claude/networking/connectrpc/UnreadableError;

    move-result-object v0

    throw v0

    :cond_8
    invoke-static {v3}, Lcom/anthropic/claude/networking/connectrpc/b;->M(Lq14/n;)Lcom/anthropic/claude/networking/connectrpc/UnreadableError;

    move-result-object v0

    throw v0

    :cond_9
    sget-object v5, Lp52/b9;->CF:Lp52/b9;

    :cond_a
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    new-instance v0, Lcom/anthropic/claude/networking/rpc/contract/ConnectException;

    move-object v1, p1

    move-object v4, p2

    const/4 v3, 0x0

    const/4 v7, 0x4

    invoke-direct/range {v0 .. v7}, Lcom/anthropic/claude/networking/rpc/contract/ConnectException;-><init>(Li28/b;Ljava/lang/String;Ljava/lang/Throwable;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;I)V

    return-object v0
.end method

.method public static final C(I)Li28/b;
    .locals 1

    const/16 v0, 0x190

    if-eq p0, v0, :cond_4

    const/16 v0, 0x191

    if-eq p0, v0, :cond_3

    const/16 v0, 0x193

    if-eq p0, v0, :cond_2

    const/16 v0, 0x194

    if-eq p0, v0, :cond_1

    const/16 v0, 0x1ad

    if-eq p0, v0, :cond_0

    packed-switch p0, :pswitch_data_0

    sget-object v0, Li28/b;->CH:Li28/b;

    return-object v0

    :cond_0
    :pswitch_0
    sget-object v0, Li28/b;->K1:Li28/b;

    return-object v0

    :cond_1
    sget-object v0, Li28/b;->JZ:Li28/b;

    return-object v0

    :cond_2
    sget-object v0, Li28/b;->CM:Li28/b;

    return-object v0

    :cond_3
    sget-object v0, Li28/b;->K2:Li28/b;

    return-object v0

    :cond_4
    sget-object v0, Li28/b;->K0:Li28/b;

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x1f6
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public static final D(Lq41/l;Ljava/util/Map;Lp69/g;)Lcom/anthropic/claude/networking/rpc/contract/ConnectException;
    .locals 8

    sget-object v1, Li28/b;->CH:Li28/b;

    const/16 v2, 0xc8

    :try_start_0
    invoke-static {p0}, Lcom/anthropic/claude/networking/connectrpc/b;->H(Lq41/l;)Lq14/b4;

    move-result-object p0

    const-string v0, "error"

    invoke-virtual {p0, v0}, Lq14/b4;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lq14/n;

    if-eqz v0, :cond_2

    sget-object v3, Lq14/b1;->INSTANCE:Lq14/b1;

    invoke-virtual {v0, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_0

    goto :goto_0

    :cond_0
    instance-of p2, v0, Lq14/b4;

    if-eqz p2, :cond_1

    check-cast v0, Lq14/b4;

    invoke-static {p0}, Lcom/anthropic/claude/networking/connectrpc/b;->K(Lq14/b4;)Ljava/util/Map;

    move-result-object p0

    invoke-static {p1, p0}, Lp52/bk;->BJ(Ljava/util/Map;Ljava/util/Map;)Ljava/util/LinkedHashMap;

    move-result-object p0

    invoke-static {v0, v1, p0, v2}, Lcom/anthropic/claude/networking/connectrpc/b;->B(Lq14/b4;Li28/b;Ljava/util/Map;I)Lcom/anthropic/claude/networking/rpc/contract/ConnectException;

    move-result-object p0

    return-object p0

    :catch_0
    move-exception v0

    move-object p0, v0

    goto :goto_1

    :cond_1
    invoke-static {v0}, Lcom/anthropic/claude/networking/connectrpc/b;->M(Lq14/n;)Lcom/anthropic/claude/networking/connectrpc/UnreadableError;

    move-result-object p0

    throw p0

    :cond_2
    :goto_0
    invoke-static {p0}, Lcom/anthropic/claude/networking/connectrpc/b;->K(Lq14/b4;)Ljava/util/Map;

    move-result-object p0

    invoke-interface {p2, p0}, Lp69/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Lcom/anthropic/claude/networking/connectrpc/UnreadableError; {:try_start_0 .. :try_end_0} :catch_0

    const/4 p0, 0x0

    return-object p0

    :goto_1
    new-instance v0, Lcom/anthropic/claude/networking/rpc/contract/ConnectException;

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    const/16 v7, 0x1a

    const/4 v2, 0x0

    iget-object v3, p0, Lcom/anthropic/claude/networking/connectrpc/UnreadableError;->CF:Ljava/lang/Exception;

    const/4 v4, 0x0

    const/4 v5, 0x0

    invoke-direct/range {v0 .. v7}, Lcom/anthropic/claude/networking/rpc/contract/ConnectException;-><init>(Li28/b;Ljava/lang/String;Ljava/lang/Throwable;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;I)V

    return-object v0
.end method

.method public static final F(Lq14/n;)Z
    .locals 2

    instance-of v0, p0, Lq14/b9;

    if-eqz v0, :cond_0

    move-object v1, p0

    check-cast v1, Lq14/b9;

    invoke-virtual {v1}, Lq14/b9;->D()Z

    move-result v0

    if-nez v0, :cond_0

    instance-of p0, p0, Lq14/b1;

    if-nez p0, :cond_0

    invoke-static {v1}, Lq14/p;->H(Lq14/b9;)Ljava/lang/Boolean;

    move-result-object v0

    if-nez v0, :cond_0

    invoke-static {v1}, Lq14/p;->K(Lq14/b9;)Ljava/lang/Double;

    move-result-object v0

    if-nez v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public static final G(Ljava/lang/String;)Z
    .locals 2

    const/16 v0, 0x3b

    invoke-static {p0, v0, p0}, Lp79/x;->F2(Ljava/lang/String;CLjava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lp79/x;->FG(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "application/json"

    invoke-static {v0, v1}, Lp79/b5;->BX(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    return v0
.end method

.method public static final H(Lq41/l;)Lq14/b4;
    .locals 4

    invoke-virtual {p0}, Lq41/l;->GC()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lp79/x;->D1(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_2

    :try_start_0
    sget-object v0, Lq14/c;->F:Lq14/b;

    invoke-virtual {v0, p0}, Lq14/c;->D(Ljava/lang/String;)Lq14/n;

    move-result-object v3
    :try_end_0
    .catch Lkotlinx/serialization/SerializationException; {:try_start_0 .. :try_end_0} :catch_0

    instance-of v0, v3, Lq14/b4;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    move-object v1, v3

    check-cast v1, Lq14/b4;

    :cond_0
    if-eqz v1, :cond_1

    return-object v1

    :cond_1
    invoke-static {v3}, Lcom/anthropic/claude/networking/connectrpc/b;->M(Lq14/n;)Lcom/anthropic/claude/networking/connectrpc/UnreadableError;

    move-result-object v0

    throw v0

    :catch_0
    new-instance v0, Lcom/anthropic/claude/networking/connectrpc/UnreadableError;

    new-instance v1, Ljava/io/IOException;

    const-string v2, "the error or end-of-stream body is not JSON"

    invoke-direct {v1, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    invoke-direct {v0, v1}, Lcom/anthropic/claude/networking/connectrpc/UnreadableError;-><init>(Ljava/lang/Exception;)V

    throw v0

    :cond_2
    new-instance v0, Lcom/anthropic/claude/networking/connectrpc/UnreadableError;

    new-instance v1, Ljava/io/EOFException;

    const-string v2, "the error or end-of-stream body is empty"

    invoke-direct {v1, v2}, Ljava/io/EOFException;-><init>(Ljava/lang/String;)V

    invoke-direct {v0, v1}, Lcom/anthropic/claude/networking/connectrpc/UnreadableError;-><init>(Ljava/lang/Exception;)V

    throw v0
.end method

.method public static final J(Lq14/b4;Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    invoke-virtual {p0, p1}, Lq14/b4;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lq14/n;

    if-eqz v2, :cond_2

    instance-of v0, v2, Lq14/b1;

    if-nez v0, :cond_2

    instance-of v0, v2, Lq14/b9;

    if-eqz v0, :cond_1

    invoke-static {v2}, Lcom/anthropic/claude/networking/connectrpc/b;->F(Lq14/n;)Z

    move-result v0

    if-nez v0, :cond_1

    move-object v0, v2

    check-cast v0, Lq14/b9;

    invoke-virtual {v0}, Lq14/b9;->D()Z

    move-result v1

    if-nez v1, :cond_0

    invoke-static {v0}, Lq14/p;->H(Lq14/b9;)Ljava/lang/Boolean;

    move-result-object v1

    if-nez v1, :cond_1

    :cond_0
    invoke-virtual {v0}, Lq14/b9;->B()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :cond_1
    invoke-static {v2}, Lcom/anthropic/claude/networking/connectrpc/b;->M(Lq14/n;)Lcom/anthropic/claude/networking/connectrpc/UnreadableError;

    move-result-object v0

    throw v0

    :cond_2
    const/4 v0, 0x0

    return-object v0
.end method

.method public static final K(Lq14/b4;)Ljava/util/Map;
    .locals 6

    const-string v0, "metadata"

    invoke-virtual {p0, v0}, Lq14/b4;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    instance-of v0, v2, Lq14/b4;

    if-eqz v0, :cond_0

    check-cast v2, Lq14/b4;

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :goto_0
    if-nez v2, :cond_1

    sget-object v2, Lp52/bb;->CF:Lp52/bb;

    :cond_1
    new-instance p0, Ljava/util/ArrayList;

    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v2}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_2
    :goto_1
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_9

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map$Entry;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lq14/n;

    instance-of v0, v2, Lq14/f;

    if-eqz v0, :cond_3

    check-cast v2, Lq14/f;

    goto :goto_2

    :cond_3
    const/4 v2, 0x0

    :goto_2
    const/4 v0, 0x0

    if-eqz v2, :cond_8

    sget-object v0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v3, v0}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    iget-object v0, v2, Lq14/f;->CF:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_4
    :goto_3
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_7

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lq14/n;

    instance-of v1, v0, Lq14/b9;

    if-eqz v1, :cond_5

    check-cast v0, Lq14/b9;

    goto :goto_4

    :cond_5
    const/4 v0, 0x0

    :goto_4
    const/4 v1, 0x0

    if-eqz v0, :cond_6

    invoke-static {v0}, Lq14/p;->J(Lq14/b9;)Ljava/lang/String;

    move-result-object v1

    :cond_6
    if-eqz v1, :cond_4

    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_3

    :cond_7
    new-instance v0, Lp51/k;

    invoke-direct {v0, v5, v3}, Lp51/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    :cond_8
    if-eqz v0, :cond_2

    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_9
    invoke-static {p0}, Lp52/bk;->BQ(Ljava/lang/Iterable;)Ljava/util/Map;

    move-result-object v0

    const-string v1, "set-cookie"

    invoke-static {v0, v1}, Lp52/bk;->BF(Ljava/util/Map;Ljava/lang/Object;)Ljava/util/Map;

    move-result-object v0

    return-object v0
.end method

.method public static final L(ILq41/l;Ljava/util/Map;)Lcom/anthropic/claude/networking/rpc/contract/ConnectException;
    .locals 8

    invoke-static {p0}, Lcom/anthropic/claude/networking/connectrpc/b;->C(I)Li28/b;

    move-result-object v1

    :try_start_0
    invoke-static {p1}, Lcom/anthropic/claude/networking/connectrpc/b;->H(Lq41/l;)Lq14/b4;

    move-result-object p1

    invoke-static {p1, v1, p2, p0}, Lcom/anthropic/claude/networking/connectrpc/b;->B(Lq14/b4;Li28/b;Ljava/util/Map;I)Lcom/anthropic/claude/networking/rpc/contract/ConnectException;

    move-result-object p2
    :try_end_0
    .catch Lcom/anthropic/claude/networking/connectrpc/UnreadableError; {:try_start_0 .. :try_end_0} :catch_0

    return-object p2

    :catch_0
    move-exception v2

    new-instance v0, Lcom/anthropic/claude/networking/rpc/contract/ConnectException;

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    iget-object v3, v2, Lcom/anthropic/claude/networking/connectrpc/UnreadableError;->CF:Ljava/lang/Exception;

    move-object v4, p2

    const/4 v2, 0x0

    const/4 v5, 0x0

    const/16 v7, 0x12

    invoke-direct/range {v0 .. v7}, Lcom/anthropic/claude/networking/rpc/contract/ConnectException;-><init>(Li28/b;Ljava/lang/String;Ljava/lang/Throwable;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;I)V

    return-object v0
.end method

.method public static final M(Lq14/n;)Lcom/anthropic/claude/networking/connectrpc/UnreadableError;
    .locals 3

    invoke-static {p0}, Lcom/anthropic/claude/networking/connectrpc/b;->F(Lq14/n;)Z

    move-result p0

    if-eqz p0, :cond_0

    new-instance v0, Lcom/anthropic/claude/networking/connectrpc/UnreadableError;

    new-instance v1, Ljava/io/IOException;

    const-string v2, "the error or end-of-stream body is not JSON"

    invoke-direct {v1, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    invoke-direct {v0, v1}, Lcom/anthropic/claude/networking/connectrpc/UnreadableError;-><init>(Ljava/lang/Exception;)V

    return-object v0

    :cond_0
    new-instance v0, Lcom/anthropic/claude/networking/connectrpc/UnreadableError;

    new-instance v1, Ljava/lang/IllegalArgumentException;

    const-string v2, "the error or end-of-stream body is JSON, but not in the Connect protocol\'s form"

    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    invoke-direct {v0, v1}, Lcom/anthropic/claude/networking/connectrpc/UnreadableError;-><init>(Ljava/lang/Exception;)V

    return-object v0
.end method
