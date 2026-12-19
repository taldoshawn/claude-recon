.class public abstract Lcom/anthropic/claude/chat/bottomsheet/bs;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final B(Ljava/lang/String;Lp69/b;Li9/d;Lh9/m;I)V
    .locals 6

    check-cast p3, Lh9/bf;

    const v0, 0x42b5e508

    invoke-virtual {p3, v0}, Lh9/bf;->CG(I)Lh9/m;

    invoke-static {p3, p0, p4, p4}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {p3, p1, p4, v0}, Lg51/d;->G7(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {p3, p2, p4, v0}, Lg51/d;->GB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v3

    invoke-static {p3, v3}, Lg51/d;->JF(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_4

    sget-object v0, Ld68/hf;->B:Lh9/b7;

    invoke-virtual {p3, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ld68/hc;

    invoke-virtual {p3, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x4

    invoke-static {v3, v1}, Lg51/r;->D(II)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {p3}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v2

    if-nez v0, :cond_0

    sget-object v0, Lh9/l;->B:Lh9/bs;

    if-ne v2, v0, :cond_1

    :cond_0
    new-instance v0, Ld98/df5;

    const/16 v1, 0x15

    invoke-direct {v0, v4, p0, v1}, Ld98/df5;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v0}, Lh9/dl;->C(Lp69/b;)Lh9/b3;

    move-result-object v2

    invoke-virtual {p3, v2}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_1
    check-cast v2, Lh9/dq;

    invoke-interface {v2}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_2

    const v0, 0x6cd0e36a

    invoke-virtual {p3, v0}, Lh9/bf;->CD(I)V

    shr-int/lit8 v0, v3, 0x3

    and-int/lit8 v0, v0, 0xe

    invoke-static {p1, p3, v0}, Lh47/d;->B2(Lp69/b;Lh9/m;I)V

    :goto_0
    const/4 v0, 0x0

    invoke-virtual {p3, v0}, Lh9/bf;->Z(Z)V

    goto :goto_1

    :cond_2
    const v0, 0x2d4c097a

    invoke-virtual {p3, v0}, Lh9/bf;->CD(I)V

    goto :goto_0

    :goto_1
    sget-object v4, Ll01/n;->C:Lh9/b7;

    invoke-virtual {p3, v4}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    const/4 v1, 0x1

    if-nez v0, :cond_3

    invoke-interface {v2}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_3

    const/4 v1, 0x0

    :cond_3
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v4, v0}, Lh9/b7;->B(Ljava/lang/Object;)Lh9/cs;

    move-result-object v0

    shr-int/lit8 v1, v3, 0x3

    and-int/lit8 v1, v1, 0x70

    or-int/lit8 v1, v1, 0x8

    invoke-static {v0, p2, p3, v1}, Lh9/j;->C(Lh9/cs;Lp69/j;Lh9/m;I)V

    goto :goto_2

    :cond_4
    invoke-virtual {p3}, Lh9/bf;->C4()V

    :goto_2
    invoke-virtual {p3}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_5

    new-instance v5, Le00/f5;

    move p3, p4

    const/4 p4, 0x0

    invoke-direct/range {v5 .. v10}, Le00/f5;-><init>(Ljava/lang/String;Lp69/b;Li9/d;IB)V

    iput-object v5, v0, Lh9/ct;->F:Lp69/j;

    :cond_5
    return-void
.end method

.method public static final C(Lh14/j5;Ll08/j;Lh9/m;I)V
    .locals 5

    check-cast p2, Lh9/bf;

    const v0, -0x5b396bb4

    invoke-virtual {p2, v0}, Lh9/bf;->CG(I)Lh9/m;

    and-int/lit8 v0, p3, 0x6

    move v3, p3

    if-nez v0, :cond_1

    invoke-virtual {p2, p0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/4 v3, 0x2

    if-eqz v0, :cond_0

    const/4 v3, 0x4

    :cond_0
    or-int/2addr v3, p3

    :cond_1
    and-int/lit8 v0, p3, 0x30

    if-nez v0, :cond_4

    and-int/lit8 v0, p3, 0x40

    if-nez v0, :cond_2

    invoke-virtual {p2, p1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_0

    :cond_2
    invoke-virtual {p2, p1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    :goto_0
    const/16 v1, 0x10

    if-eqz v0, :cond_3

    const/16 v1, 0x20

    :cond_3
    or-int/2addr v3, v1

    :cond_4
    and-int/lit8 v0, v3, 0x13

    const/4 v1, 0x0

    const/16 v2, 0x12

    if-eq v0, v2, :cond_5

    const/4 v1, 0x1

    :cond_5
    and-int/lit8 v0, v3, 0x1

    invoke-virtual {p2, v1, v0}, Lh9/bf;->C1(ZI)Z

    move-result v0

    if-eqz v0, :cond_c

    invoke-virtual {p0}, Lh14/j5;->J()Z

    move-result v0

    const/4 v4, 0x0

    if-eqz v0, :cond_b

    const v0, 0x20e5253f

    invoke-virtual {p2, v0}, Lh9/bf;->CD(I)V

    and-int/lit8 v0, v3, 0x70

    const/16 v1, 0x20

    if-eq v0, v1, :cond_6

    and-int/lit8 v0, v3, 0x40

    const/4 v1, 0x0

    if-eqz v0, :cond_7

    invoke-virtual {p2, p1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_7

    :cond_6
    const/4 v1, 0x1

    :cond_7
    and-int/lit8 v0, v3, 0xe

    const/4 v2, 0x0

    const/4 v3, 0x4

    if-ne v0, v3, :cond_8

    const/4 v2, 0x1

    :cond_8
    or-int/2addr v1, v2

    invoke-virtual {p2}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v1, :cond_9

    sget-object v0, Lh9/l;->B:Lh9/bs;

    if-ne v3, v0, :cond_a

    :cond_9
    new-instance v3, Ld98/mk;

    const/16 v0, 0x15

    invoke-direct {v3, p0, p1, v0}, Ld98/mk;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-virtual {p2, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_a
    check-cast v3, Lp69/j;

    invoke-static {p2, p0, v3}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    invoke-virtual {p2, v4}, Lh9/bf;->Z(Z)V

    goto :goto_1

    :cond_b
    const v0, 0x20ea2cd6

    invoke-virtual {p2, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {p2, v4}, Lh9/bf;->Z(Z)V

    goto :goto_1

    :cond_c
    invoke-virtual {p2}, Lh9/bf;->C4()V

    :goto_1
    invoke-virtual {p2}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_d

    new-instance v1, Ld54/j2;

    const/16 v2, 0x1a

    invoke-direct {v1, p0, p1, p3, v2}, Ld54/j2;-><init>(Ljava/lang/Object;Ljava/lang/Object;IB)V

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_d
    return-void
.end method

.method public static final D(Lh14/j5;Ll08/j;ZLi9/d;Lh9/m;I)V
    .locals 7

    check-cast p4, Lh9/bf;

    const v0, -0x50ff54f8

    invoke-virtual {p4, v0}, Lh9/bf;->CG(I)Lh9/m;

    invoke-static {p4, p0, p5, p5}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {p4, p1, p5, v0}, Lg51/d;->H7(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {p4, p2, p5, v0}, Lg51/d;->BC(Ljava/lang/Object;ZII)I

    move-result v0

    invoke-static {p4, p3, p5, v0}, Lg51/d;->GF(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v2

    invoke-static {p4, v2}, Lg51/d;->JC(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_4

    const/4 v3, 0x0

    if-eqz p0, :cond_0

    invoke-virtual {p0}, Lh14/j5;->J()Z

    move-result v0

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    invoke-static {p1}, Lcom/anthropic/claude/chat/bottomsheet/bs;->F(Ll08/j;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v3, 0x1

    :cond_0
    sget-object v4, Ll01/n;->C:Lh9/b7;

    invoke-virtual {p4, v4}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    if-nez v3, :cond_1

    const/4 v1, 0x1

    :cond_1
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v4, v0}, Lh9/b7;->B(Ljava/lang/Object;)Lh9/cs;

    move-result-object v5

    sget-object v4, Ll01/n;->B:Lh9/b7;

    invoke-virtual {p4, v4}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_2

    const/4 v0, 0x0

    if-eqz v3, :cond_3

    if-eqz p2, :cond_3

    :cond_2
    const/4 v0, 0x1

    :cond_3
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v4, v0}, Lh9/b7;->B(Ljava/lang/Object;)Lh9/cs;

    move-result-object v0

    filled-new-array {v5, v0}, [Lh9/cs;

    move-result-object v0

    shr-int/lit8 v1, v2, 0x6

    and-int/lit8 v1, v1, 0x70

    invoke-static {v0, p3, p4, v1}, Lh9/j;->D([Lh9/cs;Lp69/j;Lh9/m;I)V

    goto :goto_0

    :cond_4
    invoke-virtual {p4}, Lh9/bf;->C4()V

    :goto_0
    invoke-virtual {p4}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_5

    new-instance v6, Ld62/bf;

    move p4, p5

    const/16 p5, 0x9

    invoke-direct/range {v6 .. v12}, Ld62/bf;-><init>(Ljava/lang/Object;Ljava/lang/Object;ZLjava/lang/Object;IB)V

    iput-object v6, v0, Lh9/ct;->F:Lp69/j;

    :cond_5
    return-void
.end method

.method public static final F(Ll08/j;)Z
    .locals 3

    iget-object p0, p0, Ll08/j;->CG:Lh9/cj;

    invoke-virtual {p0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ll51/b;

    iget-object v0, v2, Ll51/b;->B:Ll39/b;

    iget-object v0, v0, Ll39/b;->B:Ljava/lang/Object;

    check-cast v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination;

    invoke-static {v0}, Lcom/anthropic/claude/chat/bottomsheet/bs;->J(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination;)Z

    move-result v0

    const/4 v1, 0x1

    if-nez v0, :cond_1

    iget-object v0, v2, Ll51/b;->B:Ll39/b;

    iget-object v0, v0, Ll39/b;->B:Ljava/lang/Object;

    check-cast v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination;

    invoke-static {v0}, Lcom/anthropic/claude/chat/bottomsheet/bs;->H(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, v2, Ll51/b;->C:Ljava/util/List;

    invoke-static {v0}, Lp52/b2;->CF(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ll39/b;

    if-eqz v0, :cond_0

    iget-object v0, v0, Ll39/b;->B:Ljava/lang/Object;

    check-cast v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination;

    if-eqz v0, :cond_0

    invoke-static {v0}, Lcom/anthropic/claude/chat/bottomsheet/bs;->J(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination;)Z

    move-result v0

    if-eq v0, v1, :cond_1

    :cond_0
    const/4 v0, 0x0

    return v0

    :cond_1
    return v1
.end method

.method public static final G(Ll08/j;Ld98/bb2;)Z
    .locals 1

    invoke-virtual {p1}, Ld98/bb2;->R()Z

    move-result p1

    if-eqz p1, :cond_0

    invoke-static {p0}, Ll01/b;->K(Ll08/j;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination;

    invoke-static {v0}, Lcom/anthropic/claude/chat/bottomsheet/bs;->H(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination;)Z

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x0

    return v0

    :cond_0
    const/4 v0, 0x1

    return v0
.end method

.method public static final H(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination;)Z
    .locals 1

    instance-of v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewDocument;

    if-nez v0, :cond_0

    instance-of v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewBlob;

    if-nez v0, :cond_0

    instance-of v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewSentAttachment;

    if-nez v0, :cond_0

    instance-of v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewPdf;

    if-nez v0, :cond_0

    instance-of v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewMedia;

    if-nez v0, :cond_0

    const/4 v0, 0x0

    return v0

    :cond_0
    const/4 v0, 0x1

    return v0
.end method

.method public static final J(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination;)Z
    .locals 1

    instance-of v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ViewAllOutputs;

    if-nez v0, :cond_1

    instance-of v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ViewCollapsedTools;

    if-eqz v0, :cond_0

    check-cast p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ViewCollapsedTools;

    iget-boolean v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ViewCollapsedTools;->D:Z

    if-eqz v0, :cond_1

    :cond_0
    const/4 v0, 0x0

    return v0

    :cond_1
    const/4 v0, 0x1

    return v0
.end method

.method public static final K(Ll08/j;Lh9/m;)Lh14/j5;
    .locals 8

    move-object v0, p1

    check-cast v0, Lh9/bf;

    invoke-virtual {v0, p0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    check-cast p1, Lh9/bf;

    invoke-virtual {p1}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v0

    if-nez v1, :cond_0

    sget-object v1, Lh9/l;->B:Lh9/bs;

    if-ne v0, v1, :cond_1

    :cond_0
    new-instance v0, Ld98/dj9;

    const-string v4, ""

    const-string v5, "9bdfe4ff5431"

    move-object v2, p0

    const/4 v1, 0x0

    const/4 v3, 0x0

    const/4 v6, 0x1

    const/4 v7, 0x3

    invoke-direct/range {v0 .. v7}, Ld98/dj9;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    invoke-virtual {p1, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_1
    check-cast v0, Lp70/m;

    check-cast v0, Lp69/b;

    invoke-static {v0, p1}, Lh14/j6;->B(Lp69/b;Lh9/m;)Lh14/j5;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v0, p0, p1, v1}, Lcom/anthropic/claude/chat/bottomsheet/bs;->C(Lh14/j5;Ll08/j;Lh9/m;I)V

    return-object v0
.end method
