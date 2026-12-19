.class public final Lcom/anthropic/claude/chat/bottomsheet/g;
.super Lg51/f;
.source "SourceFile"

# interfaces
.implements Lp69/g;


# instance fields
.field public final synthetic CH:Ld98/mm;

.field public final synthetic CJ:Lf88/hn;

.field public final synthetic CK:Ljava/util/ArrayList;


# direct methods
.method public constructor <init>(Ld98/mm;Lf88/hn;Ljava/util/ArrayList;)V
    .locals 2

    iput-object p1, p0, Lcom/anthropic/claude/chat/bottomsheet/g;->CH:Ld98/mm;

    iput-object p2, p0, Lcom/anthropic/claude/chat/bottomsheet/g;->CJ:Lf88/hn;

    iput-object p3, p0, Lcom/anthropic/claude/chat/bottomsheet/g;->CK:Ljava/util/ArrayList;

    const/4 v0, 0x1

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/g;->CH:Ld98/mm;

    iget-object v4, v0, Ld98/mm;->B54:Ld98/bd1;

    iget-object p1, p0, Lcom/anthropic/claude/chat/bottomsheet/g;->CK:Ljava/util/ArrayList;

    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    sget-object v7, Lk09/pz;->B:Lk09/p2;

    if-eqz v0, :cond_1

    :cond_0
    const/4 v6, 0x0

    goto :goto_0

    :cond_1
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result v5

    const/4 v3, 0x0

    :cond_2
    if-ge v3, v5, :cond_0

    invoke-virtual {p1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    add-int/lit8 v3, v3, 0x1

    check-cast v0, Lf88/gq;

    iget-object v0, v0, Lf88/gq;->B:Lk09/p5;

    invoke-static {v0, v7}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    const/4 v6, 0x1

    if-eqz v0, :cond_2

    :goto_0
    iget-object v0, v4, Ld98/bd1;->B8:Ld98/bc4;

    iget-object p0, p0, Lcom/anthropic/claude/chat/bottomsheet/g;->CJ:Lf88/hn;

    iget-object v1, p0, Lf88/hn;->B:Ljava/lang/String;

    invoke-virtual {v4, p0}, Ld98/bd1;->W(Lf88/hn;)Lk09/nf;

    move-result-object v2

    invoke-static {v2}, Ld98/zv;->W(Lk09/nf;)I

    move-result v2

    iget-object v3, p0, Lf88/hn;->H:Ljava/util/List;

    if-eqz v3, :cond_4

    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    move-result v4

    if-eqz v4, :cond_4

    :cond_3
    const/4 v5, 0x0

    goto :goto_1

    :cond_4
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_5
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_3

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lf88/gq;

    iget-object v3, v3, Lf88/gq;->B:Lk09/p5;

    invoke-static {v3, v7}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    const/4 v5, 0x1

    if-eqz v3, :cond_5

    :goto_1
    const/4 v3, 0x1

    const/4 v4, 0x0

    invoke-virtual/range {v0 .. v6}, Ld98/bc4;->C(Ljava/lang/String;IZLf88/gn;ZZ)V

    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method
