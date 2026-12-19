.class public final synthetic Lcom/anthropic/claude/code/remote/bottomsheet/b1;
.super Lp70/n;
.source "SourceFile"

# interfaces
.implements Lp69/b;


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    iget-object v2, p0, Lp70/f;->receiver:Ljava/lang/Object;

    check-cast v2, Lf33/cs8;

    invoke-virtual {v2}, Lf33/cs8;->B()Ljava/util/List;

    move-result-object v0

    iget-object v3, v2, Lf33/cs8;->C:Lh9/cf;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    const/4 v1, 0x2

    if-lt v0, v1, :cond_0

    invoke-virtual {v2}, Lf33/cs8;->B()Ljava/util/List;

    move-result-object v0

    const/4 v1, 0x1

    invoke-static {v0, v1}, Lp52/b2;->BV(Ljava/util/List;I)Ljava/util/List;

    move-result-object v0

    iget-object v1, v2, Lf33/cs8;->B:Lh9/cj;

    invoke-virtual {v1, v0}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    invoke-virtual {v3}, Lh9/cf;->N()I

    move-result v0

    add-int/lit8 v0, v0, 0x1

    invoke-virtual {v3, v0}, Lh9/cf;->P(I)V

    :cond_0
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method
