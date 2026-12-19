.class public abstract Lcom/anthropic/claude/chat/bottomsheet/j;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final B(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ApprovalDiffDetail;Ld98/mm;Lp69/b;Lh9/bf;)V
    .locals 1

    iget-object p1, p1, Ld98/mm;->B54:Ld98/bd1;

    iget-object p0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ApprovalDiffDetail;->B:Ljava/lang/String;

    invoke-virtual {p1, p0}, Ld98/bd1;->T(Ljava/lang/String;)Lf88/hn;

    move-result-object p0

    const/4 p1, 0x0

    if-eqz p0, :cond_0

    iget-object p0, p0, Lf88/hn;->B5:Lf88/gw;

    goto :goto_0

    :cond_0
    move-object p0, p1

    :goto_0
    instance-of v0, p0, Lf88/gr;

    if-eqz v0, :cond_1

    move-object p1, p0

    check-cast p1, Lf88/gr;

    :cond_1
    const/4 p0, 0x0

    if-nez p1, :cond_2

    const p1, 0x700831e7

    invoke-virtual {p3, p1}, Lh9/bf;->CD(I)V

    invoke-virtual {p3, p2}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result p1

    new-instance v0, Lcom/anthropic/claude/chat/bottomsheet/b;

    invoke-direct {v0, p2}, Lcom/anthropic/claude/chat/bottomsheet/b;-><init>(Lp69/b;)V

    invoke-static {p3, p1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lp69/j;

    sget-object p2, Lp51/b2;->B:Lp51/b2;

    invoke-static {p3, p2, p1}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    invoke-virtual {p3, p0}, Lh9/bf;->Z(Z)V

    return-void

    :cond_2
    const v0, 0x70091570

    invoke-virtual {p3, v0}, Lh9/bf;->CD(I)V

    invoke-static {p1, p2, p3, p0}, Ld72/nt;->C(Lf88/gr;Lp69/b;Lh9/m;I)V

    invoke-virtual {p3, p0}, Lh9/bf;->Z(Z)V

    return-void
.end method

.method public static final C(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$CalendarsForCard;Ld98/mm;ZLp69/b;Lh9/bf;)V
    .locals 8

    const v0, 0x4428b82d

    invoke-virtual {p4, v0}, Lh9/bf;->CD(I)V

    iget-object v0, p1, Ld98/mm;->B54:Ld98/bd1;

    iget-object v1, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$CalendarsForCard;->B:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ld98/bd1;->Q(Ljava/lang/String;)Lf88/hq;

    move-result-object v1

    const/4 v7, 0x0

    if-nez v1, :cond_0

    const v0, -0x416999ae

    invoke-virtual {p4, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {p4, p3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Lcom/anthropic/claude/chat/bottomsheet/c;

    invoke-direct {v1, p3}, Lcom/anthropic/claude/chat/bottomsheet/c;-><init>(Lp69/b;)V

    invoke-static {p4, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    sget-object v1, Lp51/b2;->B:Lp51/b2;

    invoke-static {p4, v1, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    invoke-virtual {p4, v7}, Lh9/bf;->Z(Z)V

    invoke-virtual {p4, v7}, Lh9/bf;->Z(Z)V

    return-void

    :cond_0
    const v0, -0x41689e2b

    invoke-virtual {p4, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {p4, v7}, Lh9/bf;->Z(Z)V

    iget-object v4, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$CalendarsForCard;->D:Ld08/c9;

    if-nez v4, :cond_1

    const v0, -0x41661ead

    invoke-virtual {p4, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {p4, v7}, Lh9/bf;->Z(Z)V

    const/4 v0, 0x0

    goto :goto_0

    :cond_1
    const v0, -0x41661eac

    invoke-virtual {p4, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {p4, v1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {p4, p0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v0, v2

    invoke-virtual {p4, p1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v0, v2

    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    move-result v2

    invoke-virtual {p4, v2}, Lh9/bf;->J(I)Z

    move-result v2

    or-int v6, v0, v2

    new-instance v0, Ld71/rk;

    move-object v2, p0

    move-object v3, p1

    const/16 v5, 0x1a

    invoke-direct/range {v0 .. v5}, Ld71/rk;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {p4, v6, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/b;

    invoke-virtual {p4, v7}, Lh9/bf;->Z(Z)V

    :goto_0
    iget-object v1, p1, Ld98/mm;->WM:Ld98/bg6;

    invoke-static {p0, v1, p2, p4, v7}, Lcom/anthropic/claude/chat/bottomsheet/j;->H(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination;Ld98/bg6;ZLh9/bf;I)Lh14/gz;

    move-result-object v2

    invoke-virtual {p4, p1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    new-instance v3, Ld98/qg;

    const/16 v4, 0xd

    invoke-direct {v3, p1, v4}, Ld98/qg;-><init>(Ld98/mm;B)V

    invoke-static {p4, v1, v3}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lp69/b;

    move-object v1, p3

    move-object v4, p4

    const/4 v5, 0x0

    invoke-static/range {v0 .. v5}, Lcom/anthropic/claude/chat/bottomsheet/tool/approval/appuse/d;->B(Lp69/b;Lp69/b;Lh14/gz;Lp69/b;Lh9/m;I)V

    invoke-virtual {p4, v7}, Lh9/bf;->Z(Z)V

    return-void
.end method

.method public static final D(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$LocalToolApproval;Ld98/mm;ZLp69/b;Lh9/bf;)V
    .locals 11

    const v0, -0x1fa97f19

    invoke-virtual {p4, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {p4, p0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {p4, p1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v1, Le00/b8;

    const/4 v2, 0x0

    invoke-direct {v1, p0, p1, v2}, Le00/b8;-><init>(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$LocalToolApproval;Ld98/mm;B)V

    invoke-static {p4, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lp69/b;

    invoke-interface {v3}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_0

    const v0, 0x728874d9

    invoke-virtual {p4, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {p4, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {p4, p0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {p4, p3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v1, Lcom/anthropic/claude/chat/bottomsheet/d;

    invoke-direct {v1, p0, p3, v3}, Lcom/anthropic/claude/chat/bottomsheet/d;-><init>(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$LocalToolApproval;Lp69/b;Lp69/b;)V

    invoke-static {p4, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    invoke-static {p4, p3, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    invoke-virtual {p4, v2}, Lh9/bf;->Z(Z)V

    :goto_0
    const/4 v0, 0x0

    invoke-virtual {p4, v0}, Lh9/bf;->Z(Z)V

    return-void

    :cond_0
    const v0, 0x728f0e1b

    invoke-virtual {p4, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {p4, v2}, Lh9/bf;->Z(Z)V

    const-class v0, Lg46/d;

    invoke-static {v0, p4}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lg46/d;

    invoke-virtual {p4, p0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {p4, p1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v1, Le00/b8;

    const/4 v9, 0x1

    invoke-direct {v1, p0, p1, v9}, Le00/b8;-><init>(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$LocalToolApproval;Ld98/mm;B)V

    invoke-static {p4, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lp69/b;

    invoke-virtual {p4, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {p4, p1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {p4, p0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v1, Le0/cv;

    const/4 v2, 0x3

    invoke-direct {v1, v4, p1, p0, v2}, Le0/cv;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {p4, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lp69/g;

    invoke-virtual {p4, p1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {p4, p0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {p4, p3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {p4, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int v7, v0, v1

    new-instance v0, Ld44/h3;

    move-object v1, p1

    move-object v2, p0

    move-object v3, p3

    const/16 v5, 0x1c

    invoke-direct/range {v0 .. v5}, Ld44/h3;-><init>(Ljava/lang/Object;Ljava/lang/Object;Lp69/b;Ljava/lang/Object;B)V

    invoke-static {p4, v7, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lp69/g;

    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$LocalToolApproval;->D:Lk09/m7;

    const/4 v2, 0x0

    invoke-static {v2, p4, v9}, Lk67/fq;->C5(ZLh9/m;I)Z

    move-result v9

    iget-object v1, p1, Ld98/mm;->WM:Ld98/bg6;

    invoke-static {p0, v1, p2, p4, v2}, Lcom/anthropic/claude/chat/bottomsheet/j;->H(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination;Ld98/bg6;ZLh9/bf;I)Lh14/gz;

    move-result-object v7

    invoke-virtual {p4, v6}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual {p4, p3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v1, v2

    new-instance v2, Ld89/kh;

    const/4 v3, 0x2

    invoke-direct {v2, v6, p3, v3}, Ld89/kh;-><init>(Lp69/g;Lp69/b;B)V

    invoke-static {p4, v1, v2}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lp69/b;

    invoke-virtual {p4, v6}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual {p4, p3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v1, v3

    new-instance v3, Ld89/kh;

    const/4 v4, 0x3

    invoke-direct {v3, v6, p3, v4}, Ld89/kh;-><init>(Lp69/g;Lp69/b;B)V

    invoke-static {p4, v1, v3}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lp69/b;

    invoke-virtual {p4, v6}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual {p4, p3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v1, v4

    new-instance v4, Ld89/kh;

    const/4 v5, 0x4

    invoke-direct {v4, v6, p3, v5}, Ld89/kh;-><init>(Lp69/g;Lp69/b;B)V

    invoke-static {p4, v1, v4}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lp69/b;

    invoke-virtual {p4, v8}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    new-instance v5, Ld98/st;

    const/16 v6, 0xf

    invoke-direct {v5, v8, v6}, Ld98/st;-><init>(Lp69/g;B)V

    invoke-static {p4, v1, v5}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lp69/b;

    invoke-virtual {p4, v8}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    new-instance v6, Ld98/st;

    const/16 p0, 0x10

    invoke-direct {v6, v8, p0}, Ld98/st;-><init>(Lp69/g;B)V

    invoke-static {p4, v1, v6}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lp69/b;

    invoke-virtual {p4, p1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    new-instance v8, Ld98/qg;

    const/16 p0, 0xc

    invoke-direct {v8, p1, p0}, Ld98/qg;-><init>(Ld98/mm;B)V

    invoke-static {p4, v1, v8}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lp69/b;

    move-object v1, v10

    move-object p0, p4

    const/4 v10, 0x0

    const/4 p1, 0x0

    const/4 p2, 0x6

    invoke-static/range {v0 .. v13}, Lcom/anthropic/claude/chat/bottomsheet/tool/approval/appuse/d;->F(Lk09/m7;Lg46/d;Lp69/b;Lp69/b;Lp69/b;Lp69/b;Lp69/b;Lh14/gz;Lp69/b;ZZLh9/m;II)V

    goto/16 :goto_0
.end method

.method public static final F(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ServerToolApproval;Ld98/mm;Lp69/b;Lp69/b;ZLp69/b;Lh9/bf;)V
    .locals 22

    move-object/from16 v12, p1

    iget-object v6, v12, Ld98/mm;->PZ:Le92/f8;

    iget-object v14, v12, Ld98/mm;->WM:Ld98/bg6;

    iget-object v11, v12, Ld98/mm;->B54:Ld98/bd1;

    move-object/from16 v8, p6

    const v0, -0x24ea89af

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    move-object/from16 v10, p0

    iget-boolean v0, v10, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ServerToolApproval;->C:Z

    sget-object v7, Lh9/l;->B:Lh9/bs;

    const/4 v2, 0x0

    if-eqz v0, :cond_4

    const v0, 0x6b915041

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    iget-object v5, v10, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ServerToolApproval;->B:Ljava/lang/String;

    invoke-virtual {v8, v5}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual/range {p6 .. p6}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_0

    if-ne v3, v7, :cond_1

    :cond_0
    const/4 v0, 0x1

    new-array v3, v0, [Lf88/hn;

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_1
    check-cast v3, [Lf88/hn;

    iget-object v0, v11, Ld98/bd1;->B4:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lf88/hn;

    if-eqz v4, :cond_3

    iget-object v0, v4, Lf88/hn;->B:Ljava/lang/String;

    invoke-static {v0, v5}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    const/4 v4, 0x0

    :cond_2
    if-eqz v4, :cond_3

    aput-object v4, v3, v2

    :cond_3
    aget-object v9, v3, v2

    invoke-virtual {v8, v2}, Lh9/bf;->Z(Z)V

    goto :goto_0

    :cond_4
    const v0, 0x6b915a13

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v2}, Lh9/bf;->Z(Z)V

    iget-object v0, v10, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ServerToolApproval;->B:Ljava/lang/String;

    invoke-virtual {v11, v0}, Ld98/bd1;->T(Ljava/lang/String;)Lf88/hn;

    move-result-object v9

    :goto_0
    move-object/from16 v15, p5

    if-nez v9, :cond_5

    const v0, 0x69ae337

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v10}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v15}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v1, Lcom/anthropic/claude/chat/bottomsheet/f;

    invoke-direct {v1, v10, v15}, Lcom/anthropic/claude/chat/bottomsheet/f;-><init>(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ServerToolApproval;Lp69/b;)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    sget-object v1, Lp51/b2;->B:Lp51/b2;

    invoke-static {v8, v1, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    invoke-virtual {v8, v2}, Lh9/bf;->Z(Z)V

    goto/16 :goto_8

    :cond_5
    const v0, 0x6a19abf

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v10}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v12}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8, v15}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int v13, v0, v1

    new-instance v0, Ld99/d;

    move-object v1, v10

    move-object v2, v12

    move-object v3, v9

    move-object v4, v15

    const/4 v5, 0x1

    invoke-direct/range {v0 .. v5}, Ld99/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v8, v13, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Lp69/j;

    invoke-virtual {v9}, Lf88/hn;->B42()Z

    move-result v0

    if-eqz v0, :cond_6

    const v0, 0x6ae9dac

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v13}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Ld98/c60;

    const/4 v2, 0x5

    invoke-direct {v1, v13, v2}, Ld98/c60;-><init>(Lp69/j;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lp69/b;

    invoke-virtual {v8, v13}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Ld98/c60;

    const/4 v3, 0x6

    invoke-direct {v1, v13, v3}, Ld98/c60;-><init>(Lp69/j;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lp69/b;

    move/from16 v0, p4

    const/4 v7, 0x0

    invoke-static {v10, v14, v0, v8, v7}, Lcom/anthropic/claude/chat/bottomsheet/j;->H(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination;Ld98/bg6;ZLh9/bf;I)Lh14/gz;

    move-result-object v5

    move-object v1, v9

    move-object v6, v8

    invoke-static/range {v1 .. v7}, Lcom/anthropic/claude/chat/approval/c;->B(Lf88/hn;Lp69/b;Lp69/b;Lp69/b;Lh14/gz;Lh9/m;I)V

    invoke-virtual {v8, v7}, Lh9/bf;->Z(Z)V

    goto/16 :goto_7

    :cond_6
    const v0, 0x6b80d40

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    iget-boolean v0, v10, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ServerToolApproval;->C:Z

    const/4 v1, 0x0

    if-nez v0, :cond_9

    iget-object v0, v11, Ld98/bd1;->T:Ld98/j2;

    invoke-virtual {v0}, Ld98/j2;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_7

    invoke-interface/range {p2 .. p2}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_8

    :cond_7
    invoke-virtual {v11, v9}, Ld98/bd1;->B1(Lf88/hn;)Z

    move-result v0

    if-nez v0, :cond_9

    :cond_8
    const/4 v1, 0x1

    :cond_9
    invoke-virtual {v8, v1}, Lh9/bf;->M(Z)Z

    move-result v0

    invoke-virtual {v8, v12}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v0, v4

    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v0, v4

    move-object/from16 v4, p3

    invoke-virtual {v8, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v0, v4

    invoke-virtual {v8, v15}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v4

    or-int v15, v0, v4

    new-instance v0, Ld54/wt;

    move-object/from16 v4, p3

    move-object/from16 v5, p5

    invoke-direct/range {v0 .. v5}, Ld54/wt;-><init>(ZLd98/mm;Lf88/hn;Lp69/b;Lp69/b;)V

    invoke-static {v8, v15, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v19

    check-cast v19, Lp69/b;

    move/from16 v0, p4

    const/4 v2, 0x0

    invoke-static {v10, v14, v0, v8, v2}, Lcom/anthropic/claude/chat/bottomsheet/j;->H(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination;Ld98/bg6;ZLh9/bf;I)Lh14/gz;

    move-result-object v16

    invoke-static {v12, v9, v8}, Le19/cg;->V(Ld98/mm;Lf88/hn;Lh9/bf;)Lb09/t;

    move-result-object v4

    if-eqz v4, :cond_a

    const v0, 0x6c121c4

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    iget-object v5, v4, Lb09/t;->CF:Ljava/lang/Object;

    check-cast v5, Ld99/b0;

    iget-object v2, v4, Lb09/t;->CG:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    iget-object v3, v4, Lb09/t;->CH:Ljava/lang/Object;

    check-cast v3, Ljava/lang/String;

    iget-object v4, v4, Lb09/t;->CJ:Ljava/lang/Object;

    check-cast v4, Ljava/lang/String;

    move-object/from16 v6, v16

    move-object/from16 v7, v19

    move v0, v1

    move-object v1, v5

    move v5, v0

    const/4 v9, 0x0

    invoke-static/range {v1 .. v9}, Ld99/q;->F(Ld99/b0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLh14/gz;Lp69/b;Lh9/m;I)V

    invoke-virtual {v8, v9}, Lh9/bf;->Z(Z)V

    invoke-virtual {v8, v9}, Lh9/bf;->Z(Z)V

    invoke-virtual {v8, v9}, Lh9/bf;->Z(Z)V

    invoke-virtual {v8, v9}, Lh9/bf;->Z(Z)V

    return-void

    :cond_a
    const v0, 0x6c3ab31

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v2}, Lh9/bf;->Z(Z)V

    iget-object v15, v9, Lf88/hn;->B5:Lf88/gw;

    instance-of v2, v15, Lf88/gs;

    if-eqz v2, :cond_b

    check-cast v15, Lf88/gs;

    goto :goto_1

    :cond_b
    const/4 v15, 0x0

    :goto_1
    if-eqz v15, :cond_c

    invoke-virtual {v6}, Le92/f8;->C()Lf60/b4;

    move-result-object v2

    iget-boolean v2, v2, Lf60/b4;->KZ:Z

    if-nez v2, :cond_d

    :cond_c
    const/4 v15, 0x0

    :cond_d
    invoke-virtual {v9}, Lf88/hn;->B38()Lf88/hn;

    move-result-object v2

    invoke-virtual {v2}, Lf88/hn;->B45()Z

    move-result v3

    if-nez v3, :cond_e

    const/4 v2, 0x0

    :cond_e
    invoke-virtual {v8, v2}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual/range {p6 .. p6}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v2, :cond_f

    if-ne v3, v7, :cond_10

    :cond_f
    sget-object v2, Lp74/f;->CG:Lp74/b;

    invoke-virtual {v2}, Lp74/b;->M()J

    move-result-wide v2

    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v3

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_10
    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->longValue()J

    move-result-wide v17

    invoke-virtual {v11, v9}, Ld98/bd1;->X(Lf88/hn;)Ljava/lang/String;

    move-result-object v5

    const v0, 0x6b930bcf

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v11, v9}, Ld98/bd1;->R(Lf88/hn;)Ljava/util/ArrayList;

    move-result-object v3

    invoke-static/range {p6 .. p6}, Lj78/c0;->BX(Lh9/bf;)Z

    move-result v2

    if-nez v2, :cond_13

    new-instance v14, Ljava/util/ArrayList;

    invoke-direct {v14}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v20

    const/4 v4, 0x0

    :cond_11
    :goto_2
    move/from16 v0, v20

    if-ge v4, v0, :cond_12

    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v7

    add-int/lit8 v4, v4, 0x1

    move-object v0, v7

    check-cast v0, Lf88/gq;

    iget-object v0, v0, Lf88/gq;->B:Lk09/p5;

    sget-object v2, Lk09/pz;->B:Lk09/p2;

    invoke-static {v0, v2}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_11

    invoke-virtual {v14, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_12
    move-object v3, v14

    :cond_13
    const/4 v7, 0x0

    invoke-virtual {v8, v7}, Lh9/bf;->Z(Z)V

    iget-boolean v0, v10, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ServerToolApproval;->C:Z

    if-eqz v0, :cond_14

    const v0, 0x6b9320a5

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    iget-object v4, v9, Lf88/hn;->B:Ljava/lang/String;

    invoke-virtual {v8, v12}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v0, v2

    invoke-virtual {v8, v3}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v0, v2

    new-instance v2, Lcom/anthropic/claude/chat/bottomsheet/g;

    invoke-direct {v2, v12, v9, v3}, Lcom/anthropic/claude/chat/bottomsheet/g;-><init>(Ld98/mm;Lf88/hn;Ljava/util/ArrayList;)V

    invoke-static {v8, v0, v2}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/g;

    invoke-static {v4, v0, v8, v7}, Lf07/bs;->D(Ljava/lang/Object;Lp69/g;Lh9/m;I)V

    :goto_3
    invoke-virtual {v8, v7}, Lh9/bf;->Z(Z)V

    goto :goto_4

    :cond_14
    const v0, 0x6d31f91

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    goto :goto_3

    :goto_4
    invoke-virtual {v9}, Lf88/hn;->B45()Z

    move-result v0

    if-eqz v0, :cond_15

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    const-string v2, "#"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-wide/from16 v4, v17

    invoke-virtual {v0, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    :cond_15
    invoke-virtual {v11, v9}, Ld98/bd1;->W(Lf88/hn;)Lk09/nf;

    move-result-object v11

    invoke-virtual {v8, v13}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    new-instance v2, Ld37/hl;

    const/4 v4, 0x3

    invoke-direct {v2, v13, v4}, Ld37/hl;-><init>(Lp69/j;B)V

    invoke-static {v8, v0, v2}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Lp69/g;

    if-nez v15, :cond_16

    const v0, 0x6dae04a

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v7}, Lh9/bf;->Z(Z)V

    const/16 v17, 0x0

    goto :goto_5

    :cond_16
    const v0, 0x6dae04b

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    new-instance v0, Ld48/f;

    const/16 v2, 0x18

    invoke-direct {v0, v15, v2}, Ld48/f;-><init>(Ljava/lang/Object;B)V

    const v2, -0x7931359e

    invoke-static {v2, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v17

    invoke-virtual {v8, v7}, Lh9/bf;->Z(Z)V

    :goto_5
    iget-boolean v0, v10, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ServerToolApproval;->C:Z

    const/16 v18, 0x0

    if-nez v0, :cond_1a

    invoke-virtual {v6}, Le92/f8;->C()Lf60/b4;

    move-result-object v0

    iget v4, v0, Lf60/b4;->M6:I

    invoke-static {v12, v9}, Le19/cg;->W(Ld98/mm;Lf88/hn;)Z

    move-result v0

    if-eqz v0, :cond_17

    const/4 v4, 0x2

    :cond_17
    if-nez v15, :cond_19

    invoke-virtual {v9}, Lf88/hn;->B50()Lf88/hj;

    move-result-object v0

    if-eqz v0, :cond_18

    invoke-virtual {v0}, Lf88/hj;->B40()Z

    move-result v0

    const/4 v2, 0x1

    if-eq v0, v2, :cond_19

    :cond_18
    const/4 v0, 0x0

    goto :goto_6

    :cond_19
    const/4 v0, 0x1

    :goto_6
    invoke-static {v9, v4, v0}, Ld72/rt;->BS(Lf88/hn;IZ)Z

    move-result v0

    if-eqz v0, :cond_1a

    const/16 v18, 0x1

    :cond_1a
    move-object v10, v5

    move-object v12, v3

    move-object/from16 v14, v19

    move v15, v1

    move-object/from16 v19, p6

    const/16 v20, 0x0

    const/16 v21, 0x0

    invoke-static/range {v9 .. v21}, Ld72/rt;->S(Lf88/hn;Ljava/lang/String;Lk09/nf;Ljava/util/ArrayList;Lp69/g;Lp69/b;ZLh14/gz;Lp69/k;ZLh9/m;II)V

    invoke-virtual {v8, v7}, Lh9/bf;->Z(Z)V

    :goto_7
    invoke-virtual {v8, v7}, Lh9/bf;->Z(Z)V

    :goto_8
    const/4 v0, 0x0

    invoke-virtual {v8, v0}, Lh9/bf;->Z(Z)V

    return-void
.end method

.method public static final G(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ToolApproval;Ld98/mm;ZLp69/b;Lh9/bf;)V
    .locals 11

    .line 1
    iget-boolean v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ToolApproval;->K:Z

    .line 2
    .line 3
    const/4 v2, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    const v0, -0x16fde5fd

    .line 7
    .line 8
    .line 9
    invoke-virtual {p4, v0}, Lh9/bf;->CD(I)V

    .line 10
    .line 11
    .line 12
    invoke-static {p4}, Lj78/c0;->BX(Lh9/bf;)Z

    .line 13
    .line 14
    .line 15
    move-result v4

    .line 16
    invoke-virtual {p4, v2}, Lh9/bf;->Z(Z)V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const v0, 0x37412b32

    .line 21
    .line 22
    .line 23
    invoke-virtual {p4, v0}, Lh9/bf;->CD(I)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p4, v2}, Lh9/bf;->Z(Z)V

    .line 27
    .line 28
    .line 29
    const/4 v4, 0x0

    .line 30
    :goto_0
    iget-object v3, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ToolApproval;->F:Ljava/lang/String;

    .line 31
    .line 32
    invoke-virtual {p4, p1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    invoke-virtual {p4, p0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    or-int/2addr v0, v1

    .line 41
    invoke-virtual {p4, v4}, Lh9/bf;->M(Z)Z

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    or-int/2addr v0, v1

    .line 46
    new-instance v1, Lcom/anthropic/claude/chat/bottomsheet/h;

    .line 47
    .line 48
    invoke-direct {v1, p1, p0, v4}, Lcom/anthropic/claude/chat/bottomsheet/h;-><init>(Ld98/mm;Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ToolApproval;Z)V

    .line 49
    .line 50
    .line 51
    invoke-static {p4, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    check-cast v0, Lp69/g;

    .line 56
    .line 57
    invoke-static {v3, v0, p4, v2}, Lf07/bs;->D(Ljava/lang/Object;Lp69/g;Lh9/m;I)V

    .line 58
    .line 59
    .line 60
    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ToolApproval;->F:Ljava/lang/String;

    .line 61
    .line 62
    iget-object v1, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ToolApproval;->D:Lk09/nf;

    .line 63
    .line 64
    iget-object v2, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ToolApproval;->C:Lc91/c1;

    .line 65
    .line 66
    iget-boolean v3, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ToolApproval;->H:Z

    .line 67
    .line 68
    iget-object v5, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ToolApproval;->J:Ljava/util/List;

    .line 69
    .line 70
    invoke-virtual {p4, p1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    move-result v6

    .line 74
    invoke-virtual {p4, p0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v7

    .line 78
    or-int/2addr v6, v7

    .line 79
    invoke-virtual {p4, p3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    move-result v7

    .line 83
    or-int/2addr v6, v7

    .line 84
    new-instance v7, Le0/cv;

    .line 85
    .line 86
    const/4 v8, 0x4

    .line 87
    invoke-direct {v7, p1, p0, p3, v8}, Le0/cv;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 88
    .line 89
    .line 90
    invoke-static {p4, v6, v7}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object v6

    .line 94
    check-cast v6, Lp69/g;

    .line 95
    .line 96
    iget-object p1, p1, Ld98/mm;->WM:Ld98/bg6;

    .line 97
    .line 98
    const/16 v7, 0x8

    .line 99
    .line 100
    invoke-static {p0, p1, p2, p4, v7}, Lcom/anthropic/claude/chat/bottomsheet/j;->H(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination;Ld98/bg6;ZLh9/bf;I)Lh14/gz;

    .line 101
    .line 102
    .line 103
    move-result-object v8

    .line 104
    move-object v7, p3

    .line 105
    move-object v9, p4

    .line 106
    const/4 v10, 0x0

    .line 107
    const/4 p0, 0x0

    .line 108
    invoke-static/range {v0 .. v11}, Lj77/f7;->K(Ljava/lang/String;Lk09/nf;Lc91/c1;ZZLjava/util/List;Lp69/g;Lp69/b;Lh14/gz;Lh9/m;II)V

    .line 109
    .line 110
    .line 111
    return-void
.end method

.method public static final H(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination;Ld98/bg6;ZLh9/bf;I)Lh14/gz;
    .locals 4

    filled-new-array {p0}, [Ljava/lang/Object;

    move-result-object p0

    and-int/lit8 v0, p4, 0x70

    xor-int/lit8 v0, v0, 0x30

    const/16 v1, 0x20

    if-le v0, v1, :cond_0

    invoke-virtual {p3, p1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    :cond_0
    and-int/lit8 v0, p4, 0x30

    const/4 v3, 0x0

    if-ne v0, v1, :cond_2

    :cond_1
    const/4 v3, 0x1

    :cond_2
    and-int/lit16 v0, p4, 0x380

    xor-int/lit16 v0, v0, 0x180

    const/4 v1, 0x1

    const/16 v2, 0x100

    if-le v0, v2, :cond_3

    invoke-virtual {p3, p2}, Lh9/bf;->M(Z)Z

    move-result v0

    if-nez v0, :cond_4

    :cond_3
    and-int/lit16 v0, p4, 0x180

    if-eq v0, v2, :cond_4

    const/4 v1, 0x0

    :cond_4
    or-int/2addr v1, v3

    new-instance v0, Le00/b7;

    const/4 v2, 0x0

    invoke-direct {v0, p1, p2, v2}, Le00/b7;-><init>(Ld98/bg6;ZB)V

    invoke-static {p3, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/b;

    invoke-static {p0, v0, p3, v2}, Lj3/b;->H([Ljava/lang/Object;Lp69/b;Lh9/m;I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lh14/gz;

    return-object v0
.end method
