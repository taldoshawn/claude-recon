.class public final synthetic Lcom/anthropic/claude/sunnypuddle/link/c;
.super Lp70/n;
.source "SourceFile"

# interfaces
.implements Lp69/l;


# virtual methods
.method public final B(Ljava/lang/String;Ljava/lang/String;Lp80/j;Z)Ljava/lang/Boolean;
    .locals 7

    iget-object p0, p0, Lp70/f;->receiver:Ljava/lang/Object;

    check-cast p0, Lj82/d2;

    iget-object v0, p0, Lj82/d2;->CK:Ljava/lang/String;

    iget-object v1, p0, Lj82/d2;->CL:Ljava/lang/String;

    iput-object p2, p0, Lj82/d2;->CK:Ljava/lang/String;

    const/4 v2, 0x0

    iput-object v2, p0, Lj82/d2;->CL:Ljava/lang/String;

    iget-object v3, p0, Lj82/d2;->CG:Ljava/util/Set;

    check-cast v3, Ljava/util/Collection;

    invoke-interface {v3, p2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    iget-object v4, p0, Lj82/d2;->CH:Li52/f;

    new-instance v5, Ll79/k;

    const/16 v6, 0x18

    invoke-direct {v5, p2, p3, p4, v6}, Ll79/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;ZB)V

    iput-object v5, v4, Li52/f;->Q:Ll79/k;

    const/4 p3, 0x1

    const/4 p4, 0x0

    :try_start_0
    iget-object v4, p0, Lj82/d2;->CN:Ljava/util/ArrayList;

    invoke-static {v4}, Lp52/b2;->CC(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lj82/d0;

    iget-object v4, v4, Lj82/d0;->G:Lc0/j;

    if-eqz v4, :cond_0

    new-instance v5, Ld09/sg;

    invoke-direct {v5, p1}, Ld09/sg;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v5, v2}, Lc0/j;->B(Ljava/lang/Object;Lp4/c;)V

    goto :goto_2

    :catch_0
    move-exception p1

    goto :goto_0

    :cond_0
    const-string p1, "launcher"

    invoke-static {p1}, Lp70/q;->M(Ljava/lang/String;)V

    throw v2
    :try_end_0
    .catch Landroid/content/ActivityNotFoundException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Lcom/anthropic/claude/sunnypuddle/link/NotSent; {:try_start_0 .. :try_end_0} :catch_0

    :goto_0
    iget p3, p1, Lcom/anthropic/claude/sunnypuddle/link/NotSent;->CF:I

    iget-object p1, p1, Lcom/anthropic/claude/sunnypuddle/link/NotSent;->CG:Ljava/lang/Throwable;

    invoke-static {p3, p1}, Lj82/d2;->B(ILjava/lang/Throwable;)V

    :goto_1
    move p3, p4

    goto :goto_2

    :catch_1
    invoke-static {p3, v2}, Lj82/d2;->B(ILjava/lang/Throwable;)V

    goto :goto_1

    :goto_2
    if-eqz p3, :cond_1

    iget-object p1, p0, Lj82/d2;->CF:Lj18/b34;

    iget-object p1, p1, Lj18/b34;->CG:Ljava/lang/Object;

    check-cast p1, Lj82/fp;

    iget-boolean p2, p1, Lj82/fp;->J:Z

    if-eqz p2, :cond_2

    iput-object p0, p1, Lj82/fp;->K:Lj82/d2;

    goto :goto_3

    :cond_1
    invoke-interface {v3, p2}, Ljava/util/Collection;->remove(Ljava/lang/Object;)Z

    iput-object v0, p0, Lj82/d2;->CK:Ljava/lang/String;

    iput-object v1, p0, Lj82/d2;->CL:Ljava/lang/String;

    :cond_2
    :goto_3
    invoke-static {p3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p0

    return-object p0
.end method

.method public final synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    check-cast p1, Ld09/sg;

    iget-object v0, p1, Ld09/sg;->B:Ljava/lang/String;

    check-cast p2, Lj82/g8;

    iget-object v1, p2, Lj82/g8;->B:Ljava/lang/String;

    check-cast p3, Lp80/j;

    check-cast p4, Ljava/lang/Boolean;

    invoke-virtual {p4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    invoke-virtual {p0, v0, v1, p3, v2}, Lcom/anthropic/claude/sunnypuddle/link/c;->B(Ljava/lang/String;Ljava/lang/String;Lp80/j;Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method
