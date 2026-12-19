.class public abstract Lcom/anthropic/claude/app/g;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final B:Lp79/v;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lp79/v;

    const-string v1, "/mobile/anthropic-interviewer/[a-z0-9]([a-z0-9_-]*[a-z0-9])?"

    invoke-direct {v0, v1}, Lp79/v;-><init>(Ljava/lang/String;)V

    sput-object v0, Lcom/anthropic/claude/app/g;->B:Lp79/v;

    return-void
.end method

.method public static final B(Lcom/anthropic/claude/app/ClaudeAppOverlay$AuthenticatedWeb;Lp69/b;Lp69/j;Lp69/j;Lh9/m;I)V
    .locals 15

    move-object/from16 v11, p4

    check-cast v11, Lh9/bf;

    const v0, 0x39db51ab

    invoke-virtual {v11, v0}, Lh9/bf;->CG(I)Lh9/m;

    move/from16 v1, p5

    invoke-static {v11, p0, v1, v1}, Lg51/d;->H4(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v3, p1

    invoke-static {v11, v3, v1, v0}, Lg51/d;->G7(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v8, p2

    invoke-static {v11, v8, v1, v0}, Lg51/d;->GB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v2, p3

    invoke-static {v11, v2, v1, v0}, Lg51/d;->GF(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v9

    invoke-static {v11, v9}, Lg51/d;->JC(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_7

    invoke-virtual {v11}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v4

    sget-object v6, Lh9/l;->B:Lh9/bs;

    if-ne v4, v6, :cond_0

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v0}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v4

    invoke-virtual {v11, v4}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_0
    check-cast v4, Lh9/c6;

    const/16 v0, 0x20

    invoke-static {v9, v0}, Lg51/r;->D(II)Z

    move-result v0

    new-instance v1, Ld37/bf;

    const/4 v12, 0x0

    invoke-direct {v1, v3, v4, v12}, Ld37/bf;-><init>(Lp69/b;Lh9/c6;B)V

    invoke-static {v11, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lp69/b;

    iget-object v2, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$AuthenticatedWeb;->D:Ljava/lang/String;

    if-eqz v2, :cond_2

    invoke-static {v2}, Lg65/b;->B(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_1

    const/4 v2, 0x0

    :cond_1
    if-nez v2, :cond_3

    :cond_2
    const/4 v2, 0x0

    :cond_3
    if-nez v2, :cond_4

    const v0, -0x268f5db7

    invoke-virtual {v11, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v11, v12}, Lh9/bf;->Z(Z)V

    const/4 v4, 0x0

    goto :goto_0

    :cond_4
    const v0, -0x268f5db6

    invoke-virtual {v11, v0}, Lh9/bf;->CD(I)V

    const/16 v0, 0x800

    invoke-static {v9, v0}, Lg51/r;->D(II)Z

    move-result v0

    invoke-virtual {v11, v2}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v11, v10}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int v7, v0, v1

    new-instance v0, Lc18/t;

    move-object/from16 v1, p3

    move-object v3, v10

    const/4 v5, 0x2

    invoke-direct/range {v0 .. v5}, Lc18/t;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v11, v7, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lp69/b;

    invoke-virtual {v11, v12}, Lh9/bf;->Z(Z)V

    :goto_0
    iget-object v0, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$AuthenticatedWeb;->B:Ljava/lang/String;

    iget-object v1, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$AuthenticatedWeb;->C:Ljava/lang/String;

    const/16 v2, 0x100

    invoke-static {v9, v2}, Lg51/r;->D(II)Z

    move-result v2

    invoke-virtual {v11, v10}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v2, v3

    invoke-virtual {v11}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v2, :cond_5

    if-ne v3, v6, :cond_6

    :cond_5
    new-instance v3, Lcom/anthropic/claude/app/f;

    invoke-direct {v3, v10, v8}, Lcom/anthropic/claude/app/f;-><init>(Lp69/b;Lp69/j;)V

    invoke-virtual {v11, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_6
    check-cast v3, Lp69/g;

    iget-boolean v5, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$AuthenticatedWeb;->F:Z

    iget-object v2, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$AuthenticatedWeb;->B:Ljava/lang/String;

    sget-object v6, Lcom/anthropic/claude/app/g;->B:Lp79/v;

    invoke-static {v2}, Lk26/b8;->C(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v6, v2}, Lp79/v;->H(Ljava/lang/CharSequence;)Z

    move-result v6

    move-object v2, v10

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v13, 0x0

    const/16 v14, 0x780

    invoke-static/range {v0 .. v14}, Li94/ch;->F(Ljava/lang/String;Ljava/lang/String;Lp69/b;Lp69/g;Lp69/b;ZZLg37/j;Ld57/b3;Lg30/h;Lg21/k;Lh9/m;III)V

    goto :goto_1

    :cond_7
    invoke-virtual {v11}, Lh9/bf;->C4()V

    :goto_1
    invoke-virtual {v11}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_8

    new-instance v14, Ld37/bg;

    move/from16 p4, p5

    const/16 p5, 0x0

    invoke-direct/range {v14 .. v20}, Ld37/bg;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IB)V

    iput-object v14, v0, Lh9/ct;->F:Lp69/j;

    :cond_8
    return-void
.end method
