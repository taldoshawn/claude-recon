.class public abstract Lcom/anthropic/claude/chat/bottomsheet/br;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final B(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$SessionPictures;Le89/sj;Lp69/b;Lp69/j;Lp69/b;Lp69/b;Lp69/g;Lh9/m;I)V
    .locals 10

    move-object v8, p3

    move-object/from16 p3, p7

    check-cast p3, Lh9/bf;

    const v0, -0x13a80b3

    invoke-virtual {p3, v0}, Lh9/bf;->CG(I)Lh9/m;

    move/from16 v3, p8

    invoke-static {p3, p0, v3, v3}, Lg51/d;->H4(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {p3, p1, v3, v0}, Lg51/d;->H7(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {p3, p2, v3, v0}, Lg51/d;->GB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {p3, v8, v3, v0}, Lg51/d;->GF(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {p3, p4, v3, v0}, Lg51/d;->GJ(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {p3, p5, v3, v0}, Lg51/d;->GM(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p6

    invoke-static {p3, v1, v3, v0}, Lg51/d;->GQ(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v9

    invoke-static {p3, v9}, Lg51/d;->JD(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_5

    shr-int/lit8 v0, v9, 0x3

    and-int/lit8 v0, v0, 0xe

    or-int/lit16 v5, v0, 0x1b0

    shr-int/lit8 v0, v9, 0x6

    and-int/lit16 v0, v0, 0x1c00

    or-int/2addr v5, v0

    move-object v0, p1

    move-object v3, p5

    move-object v4, p3

    const/4 v1, 0x1

    const/4 v2, 0x0

    invoke-static/range {v0 .. v5}, Ld72/nt;->F(Ljava/lang/Object;ZZLp69/b;Lh9/m;I)V

    and-int/lit8 v0, v9, 0xe

    const/4 v1, 0x4

    if-eq v0, v1, :cond_0

    and-int/lit8 v0, v9, 0x8

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    invoke-virtual {p3, p0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    :cond_0
    const/4 v1, 0x1

    :cond_1
    const/16 v0, 0x900

    invoke-static {v9, v0}, Lg51/r;->D(II)Z

    move-result v0

    or-int/2addr v0, v1

    const v1, 0x24000

    invoke-static {v9, v1}, Lg51/r;->D(II)Z

    move-result v1

    or-int/2addr v0, v1

    const/high16 v1, 0x100000

    invoke-static {v9, v1}, Lg51/r;->D(II)Z

    move-result v1

    or-int/2addr v1, v0

    invoke-virtual {p3}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v0

    if-nez v1, :cond_2

    sget-object v1, Lh9/l;->B:Lh9/bs;

    if-ne v0, v1, :cond_3

    :cond_2
    new-instance v0, Le89/sf;

    iget-object v1, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$SessionPictures;->B:Ljava/util/List;

    iget v2, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$SessionPictures;->C:I

    iget-boolean v3, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$SessionPictures;->D:Z

    new-instance v4, Ld98/df5;

    const/16 v5, 0x14

    invoke-direct {v4, p0, p2, v5}, Ld98/df5;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    move-object v5, p4

    move-object v6, p5

    move-object/from16 v7, p6

    invoke-direct/range {v0 .. v8}, Le89/sf;-><init>(Ljava/util/List;IZLd98/df5;Lp69/b;Lp69/b;Lp69/g;Lp69/j;)V

    invoke-virtual {p3, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_3
    check-cast v0, Le89/sf;

    if-nez p1, :cond_4

    const v0, 0x907af26

    invoke-virtual {p3, v0}, Lh9/bf;->CD(I)V

    :goto_0
    const/4 v0, 0x0

    invoke-virtual {p3, v0}, Lh9/bf;->Z(Z)V

    goto :goto_1

    :cond_4
    const v1, 0x6363583b

    invoke-virtual {p3, v1}, Lh9/bf;->CD(I)V

    and-int/lit8 v1, v9, 0x70

    invoke-interface {p1, v0, p3, v1}, Le89/sj;->NL(Le89/sf;Lh9/m;I)V

    goto :goto_0

    :cond_5
    invoke-virtual {p3}, Lh9/bf;->C4()V

    :goto_1
    invoke-virtual {p3}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_6

    new-instance v7, Ld2/bb;

    move/from16 v9, p8

    move-object p3, v8

    const/16 v8, 0xf

    invoke-direct/range {v7 .. v16}, Ld2/bb;-><init>(BILjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    iput-object v7, v0, Lh9/ct;->F:Lp69/j;

    :cond_6
    return-void
.end method
