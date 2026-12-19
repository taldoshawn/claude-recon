.class public final synthetic Lcom/anthropic/claude/project/navigation/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lp69/m;


# virtual methods
.method public final X5(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    check-cast p1, Lk58/bb;

    check-cast p2, Lcom/anthropic/claude/project/navigation/ProjectKnowledge;

    check-cast p3, Lj6/w;

    check-cast p4, Lh9/m;

    check-cast p5, Ljava/lang/Integer;

    invoke-virtual {p5}, Ljava/lang/Integer;->intValue()I

    move-result v0

    invoke-static {p4, p1, v0, v0}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v1

    invoke-static {p4, p2, v0, v1}, Lg51/d;->H7(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v1

    invoke-static {p4, p3, v0, v1}, Lg51/d;->BB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v3

    invoke-static {p4, v3}, Lg51/d;->JC(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p2, Lcom/anthropic/claude/project/navigation/ProjectKnowledge;->B:Li79/cl;

    invoke-virtual {v0}, Li79/cl;->N1()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v0, p4, v1}, Li86/p;->C(Ljava/lang/String;Lh9/m;I)V

    iget-object v5, p2, Lcom/anthropic/claude/project/navigation/ProjectKnowledge;->B:Li79/cl;

    iget-object v6, p1, Lk58/bb;->G:Lp69/b;

    iget-object v4, p1, Lk58/bb;->B:Ll04/b6;

    sget-object v0, Lk58/b0;->C:Lh9/b7;

    check-cast p4, Lh9/bf;

    invoke-virtual {p4, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ll04/bf;

    const-class v1, Lcom/anthropic/claude/project/navigation/AddContentAsked;

    invoke-static {v1}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v1

    invoke-static {v4, v1, v0, p4}, Lk58/dm;->M(Ll04/b6;Lp70/h;Ll04/bf;Lh9/m;)Lk58/w;

    move-result-object v0

    new-instance v1, Lcom/anthropic/claude/project/navigation/b;

    invoke-direct {v1}, Lcom/anthropic/claude/project/navigation/b;-><init>()V

    invoke-static {p4, v1}, Lg51/r;->B(Lh9/m;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lp69/g;

    invoke-static {v0, v1, p4}, Lk58/dm;->B(Lk58/w;Lp69/g;Lh9/m;)Lk58/c6;

    move-result-object p0

    const/4 v0, 0x4

    invoke-static {v3, v0}, Lg51/r;->D(II)Z

    move-result v4

    and-int/lit8 v0, v3, 0x70

    const/4 v1, 0x1

    const/16 v2, 0x20

    if-eq v0, v2, :cond_1

    and-int/lit8 v0, v3, 0x40

    if-eqz v0, :cond_0

    invoke-virtual {p4, p2}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    :cond_0
    const/4 v1, 0x0

    :cond_1
    or-int/2addr v1, v4

    new-instance v0, Li75/c9;

    const/16 v2, 0x13

    invoke-direct {v0, p1, p2, v2}, Li75/c9;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {p4, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lp69/b;

    and-int/lit16 p5, v3, 0x380

    move-object v7, p3

    const/4 p2, 0x0

    const/4 p3, 0x0

    invoke-static/range {v5 .. v13}, Lcom/anthropic/claude/project/knowledge/t;->C(Li79/cl;Lp69/b;Lj6/w;Ll01/z;Lp69/b;Li79/c7;Lc68/b1;Lh9/m;I)V

    goto :goto_0

    :cond_2
    check-cast p4, Lh9/bf;

    invoke-virtual {p4}, Lh9/bf;->C4()V

    :goto_0
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method
