.class public final synthetic Lcom/anthropic/claude/conversation/bardhub/sessions/b;
.super Lp70/n;
.source "SourceFile"

# interfaces
.implements Lp69/g;


# virtual methods
.method public final B(Li22/bl;)Lf60/hp;
    .locals 7

    iget-object v0, p0, Lp70/f;->receiver:Ljava/lang/Object;

    check-cast v0, Lcom/anthropic/claude/conversation/bardhub/sessions/c;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v0, "Content-Type"

    invoke-interface {p1, v0}, Li22/bm;->D(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const/4 v3, 0x0

    if-eqz v0, :cond_0

    const/16 v1, 0x3b

    invoke-static {v0, v1, v0}, Lp79/x;->F2(Ljava/lang/String;CLjava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lp79/x;->FG(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v3

    :cond_0
    if-nez v3, :cond_1

    const-string v3, ""

    :cond_1
    const-string v0, "image/"

    const/4 v2, 0x0

    invoke-static {v3, v0, v2}, Lp79/b5;->C5(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v0

    sget-object v4, Lf60/hk;->CH:Lf60/hk;

    if-nez v0, :cond_2

    sget-object v0, Lcom/anthropic/claude/conversation/bardhub/sessions/c;->J:Ljava/util/Set;

    invoke-interface {v0, v3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    new-instance v0, Lcom/anthropic/claude/conversation/bardhub/sessions/HubSessionImageReader$NoPictureInAnswer;

    invoke-direct {v0}, Lcom/anthropic/claude/conversation/bardhub/sessions/HubSessionImageReader$NoPictureInAnswer;-><init>()V

    const-string v1, "not an image"

    invoke-static {v0, v1}, Lcom/anthropic/claude/conversation/bardhub/sessions/c;->D(Ljava/lang/Exception;Ljava/lang/String;)V

    return-object v4

    :cond_2
    invoke-interface {p1}, Li22/bl;->F2()Lq41/n;

    move-result-object v0

    const-wide/32 v5, 0x800001

    invoke-interface {v0, v5, v6}, Lq41/n;->CR(J)Z

    move-result v0

    if-eqz v0, :cond_3

    new-instance v0, Lg59/m;

    const-string v1, "too large"

    invoke-direct {v0, v1}, Lg59/m;-><init>(Ljava/lang/String;)V

    invoke-static {v0, v2}, Lcom/anthropic/claude/conversation/bardhub/sessions/c;->C(Lg59/m;Li28/b;)V

    sget-object v0, Lf60/hl;->CH:Lf60/hl;

    return-object v0

    :cond_3
    invoke-interface {p1}, Li22/bl;->F2()Lq41/n;

    move-result-object p1

    invoke-interface {p1}, Lq41/n;->DV()[B

    move-result-object v0

    array-length v1, v0

    if-nez v1, :cond_4

    new-instance v0, Lcom/anthropic/claude/conversation/bardhub/sessions/HubSessionImageReader$NoPictureInAnswer;

    invoke-direct {v0}, Lcom/anthropic/claude/conversation/bardhub/sessions/HubSessionImageReader$NoPictureInAnswer;-><init>()V

    const-string v1, "empty"

    invoke-static {v0, v1}, Lcom/anthropic/claude/conversation/bardhub/sessions/c;->D(Ljava/lang/Exception;Ljava/lang/String;)V

    return-object v4

    :cond_4
    invoke-static {v0, v3}, Lcom/anthropic/claude/conversation/bardhub/sessions/c;->B([BLjava/lang/String;)Lf60/hp;

    move-result-object v0

    return-object v0
.end method

.method public final bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, Li22/bl;

    invoke-virtual {p0, p1}, Lcom/anthropic/claude/conversation/bardhub/sessions/b;->B(Li22/bl;)Lf60/hp;

    move-result-object v0

    return-object v0
.end method
