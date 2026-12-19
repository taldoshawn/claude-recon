.class public abstract Lcom/anthropic/claude/chat/navigation/d;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final B(Lk58/bb;Lh9/m;)Ld98/gd;
    .locals 7

    iget-object p0, p0, Lk58/bb;->B:Ll04/b6;

    sget-object v3, Lk58/b0;->C:Lh9/b7;

    check-cast p1, Lh9/bf;

    invoke-virtual {p1, v3}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ll04/bf;

    const-class v1, Lcom/anthropic/claude/chat/navigation/ChatArtifactHint;

    invoke-static {v1}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v1

    invoke-static {p0, v1, v0, p1}, Lk58/dm;->M(Ll04/b6;Lp70/h;Ll04/bf;Lh9/m;)Lk58/w;

    move-result-object v2

    invoke-virtual {p1}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v0

    sget-object v4, Lh9/l;->B:Lh9/bs;

    if-ne v0, v4, :cond_0

    sget-object v0, Le58/cd;->CG:Le58/cd;

    invoke-virtual {p1, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_0
    check-cast v0, Lp69/g;

    invoke-static {v2, v0, p1}, Lk58/dm;->B(Lk58/w;Lp69/g;Lh9/m;)Lk58/c6;

    move-result-object v5

    invoke-virtual {p1, v3}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ll04/bf;

    if-nez v2, :cond_1

    const v0, 0x6dec87ea

    invoke-virtual {p1, v0}, Lh9/bf;->CD(I)V

    sget-object v0, Lk58/b0;->D:Lh9/b7;

    invoke-virtual {p1, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ll04/bf;

    :goto_0
    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Lh9/bf;->Z(Z)V

    goto :goto_1

    :cond_1
    const v0, 0x6dec82f3

    invoke-virtual {p1, v0}, Lh9/bf;->CD(I)V

    goto :goto_0

    :goto_1
    const-class v0, Lcom/anthropic/claude/chat/navigation/ChatOpenedForTyping;

    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v0

    invoke-static {p0, v0, v2, p1}, Lk58/dm;->M(Ll04/b6;Lp70/h;Ll04/bf;Lh9/m;)Lk58/w;

    move-result-object v2

    invoke-virtual {p1}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v4, :cond_2

    new-instance v0, Le58/c7;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Le58/c7;-><init>(B)V

    invoke-virtual {p1, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_2
    check-cast v0, Lp69/g;

    invoke-static {v2, v0, p1}, Lk58/dm;->B(Lk58/w;Lp69/g;Lh9/m;)Lk58/c6;

    move-result-object v2

    invoke-virtual {p1, v3}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ll04/bf;

    const-class v1, Lcom/anthropic/claude/chat/navigation/ChatMessageHint;

    invoke-static {v1}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v1

    invoke-static {p0, v1, v0, p1}, Lk58/dm;->M(Ll04/b6;Lp70/h;Ll04/bf;Lh9/m;)Lk58/w;

    move-result-object v6

    invoke-virtual {p1}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v4, :cond_3

    sget-object v0, Le58/cd;->CH:Le58/cd;

    invoke-virtual {p1, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_3
    check-cast v0, Lp69/g;

    invoke-static {v6, v0, p1}, Lk58/dm;->B(Lk58/w;Lp69/g;Lh9/m;)Lk58/c6;

    move-result-object v6

    invoke-virtual {p1, v3}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ll04/bf;

    const-class v1, Lcom/anthropic/claude/chat/navigation/ChatNamedAgain;

    invoke-static {v1}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v1

    invoke-static {p0, v1, v0, p1}, Lk58/dm;->M(Ll04/b6;Lp70/h;Ll04/bf;Lh9/m;)Lk58/w;

    move-result-object v3

    invoke-virtual {p1}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v4, :cond_4

    new-instance v0, Le58/c7;

    const/4 v1, 0x2

    invoke-direct {v0, v1}, Le58/c7;-><init>(B)V

    invoke-virtual {p1, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_4
    check-cast v0, Lp69/g;

    invoke-static {v3, v0, p1}, Lk58/dm;->B(Lk58/w;Lp69/g;Lh9/m;)Lk58/c6;

    move-result-object v0

    new-instance v1, Ld98/gd;

    invoke-direct {v1, v5, v2, v6, v0}, Ld98/gd;-><init>(Ll01/z;Ll01/z;Ll01/z;Ll01/z;)V

    return-object v1
.end method
