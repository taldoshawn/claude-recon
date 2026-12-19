.class public abstract Lcom/anthropic/claude/chat/bottomsheet/fb;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final B(Ll08/j;Le00/l8;Lp69/b;Le00/ft;Lh9/m;I)V
    .locals 10

    move-object v5, p0

    check-cast p4, Lh9/bf;

    const v0, 0x60ef6a07

    invoke-virtual {p4, v0}, Lh9/bf;->CG(I)Lh9/m;

    invoke-static {p4, p0, p5, p5}, Lg51/d;->H4(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {p4, p1, p5, v0}, Lg51/d;->V(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {p4, p2, p5, v0}, Lg51/d;->GB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {p4, p3, p5, v0}, Lg51/d;->GF(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v4

    invoke-static {p4, v4}, Lg51/d;->JC(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_9

    iget-object v0, p0, Ll08/j;->CG:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ll51/b;

    iget-object v1, v3, Ll51/b;->B:Ll39/b;

    sget-object v0, Lh14/h8;->B:Lh9/b7;

    invoke-virtual {p4, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/b;

    invoke-interface {v0}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v0

    const/4 v7, 0x0

    if-nez v0, :cond_0

    const/4 v7, 0x1

    :cond_0
    invoke-virtual {p4}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v8

    sget-object v9, Lh9/l;->B:Lh9/bs;

    if-ne v8, v9, :cond_1

    new-instance v8, Lh23/cm;

    invoke-direct {v8}, Lh23/cm;-><init>()V

    invoke-virtual {p4, v8}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_1
    check-cast v8, Lh23/cm;

    invoke-virtual {p4}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object p0

    if-ne p0, v9, :cond_2

    invoke-static {p4}, Ld37/b5;->F(Lh9/bf;)Lh0/jh;

    move-result-object p0

    :cond_2
    check-cast p0, Lh0/jh;

    invoke-virtual {p4}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v6

    if-ne v6, v9, :cond_3

    invoke-static {p4}, Lh0/ct;->B0(Lh9/bf;)Lm3/cf;

    move-result-object v6

    :cond_3
    check-cast v6, Lm3/cf;

    iget-object v0, v1, Ll39/b;->B:Ljava/lang/Object;

    sget-object v2, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$Dismissed;->INSTANCE:Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$Dismissed;

    invoke-static {v0, v2}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    const/4 v2, 0x0

    if-eqz v0, :cond_5

    const v0, 0x74ebce0c

    invoke-virtual {p4, v0}, Lh9/bf;->CD(I)V

    iget-object v0, v6, Lm3/cf;->B:Ljava/lang/Object;

    if-eqz v0, :cond_4

    const v0, -0x1d42a899

    invoke-virtual {p4, v0}, Lh9/bf;->CD(I)V

    const/16 v0, 0x100

    invoke-static {v4, v0}, Lg51/r;->D(II)Z

    move-result v0

    new-instance v1, Le00/jg;

    const/4 v3, 0x2

    invoke-direct {v1, p2, v3}, Le00/jg;-><init>(Lp69/b;B)V

    invoke-static {p4, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    sget-object v1, Lp51/b2;->B:Lp51/b2;

    invoke-static {p4, v1, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    :goto_0
    invoke-virtual {p4, v2}, Lh9/bf;->Z(Z)V

    goto :goto_1

    :cond_4
    const v0, 0x74ee0d9b

    invoke-virtual {p4, v0}, Lh9/bf;->CD(I)V

    goto :goto_0

    :goto_1
    invoke-virtual {p4, v2}, Lh9/bf;->Z(Z)V

    invoke-virtual {p4}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v3

    if-eqz v3, :cond_a

    new-instance v9, Le00/l9;

    move-object p0, v5

    move p4, p5

    const/4 p5, 0x0

    invoke-direct/range {v9 .. v15}, Le00/l9;-><init>(Ll08/j;Le00/l8;Lp69/b;Le00/ft;IB)V

    :goto_2
    iput-object v9, v3, Lh9/ct;->F:Lp69/j;

    return-void

    :cond_5
    const v0, 0x74ee5efb

    invoke-static {v0, v2, p4}, Le8/l;->M(IZLh9/bf;)Ljava/lang/Object;

    move-result-object v4

    if-ne v4, v9, :cond_6

    const/4 v0, 0x1

    new-array v4, v0, [I

    invoke-virtual {p4, v4}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_6
    check-cast v4, [I

    iget-object v0, v1, Ll39/b;->D:Ljava/lang/String;

    invoke-virtual {p4, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {p4}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v2

    if-nez v0, :cond_7

    if-ne v2, v9, :cond_8

    :cond_7
    const/4 v9, 0x0

    aget v0, v4, v9

    add-int/lit8 v2, v0, 0x1

    aput v2, v4, v9

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {p4, v2}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_8
    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v9

    new-instance v0, Ld98/x1;

    move-object v2, p3

    move-object v4, p2

    invoke-direct/range {v0 .. v11}, Ld98/x1;-><init>(Ll39/b;Le00/ft;Ll51/b;Lp69/b;Ll08/j;Lm3/cf;ZLh23/cm;ILh0/jh;Le00/l8;)V

    const v2, 0x7bc9b185

    invoke-static {v2, v0, p4}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v0

    const/16 v2, 0x30

    invoke-static {v1, v0, p4, v2}, Ll01/b;->F(Ll39/b;Li9/d;Lh9/m;I)V

    goto :goto_3

    :cond_9
    invoke-virtual {p4}, Lh9/bf;->C4()V

    :goto_3
    invoke-virtual {p4}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v3

    if-eqz v3, :cond_a

    new-instance v9, Le00/l9;

    move-object p0, v5

    move p4, p5

    const/4 p5, 0x1

    invoke-direct/range {v9 .. v15}, Le00/l9;-><init>(Ll08/j;Le00/l8;Lp69/b;Le00/ft;IB)V

    goto :goto_2

    :cond_a
    return-void
.end method
