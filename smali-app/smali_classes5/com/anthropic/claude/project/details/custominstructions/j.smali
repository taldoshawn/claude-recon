.class public abstract Lcom/anthropic/claude/project/details/custominstructions/j;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final B:Lp76/n;

.field public static final C:Lp76/n;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, Lp76/n;

    const/16 v1, 0x8

    const/4 v2, 0x5

    const/4 v3, 0x1

    invoke-direct {v0, v2, v1, v3}, Lp76/l;-><init>(III)V

    sput-object v0, Lcom/anthropic/claude/project/details/custominstructions/j;->B:Lp76/n;

    new-instance v0, Lp76/n;

    sget-object v1, Lg90/cq;->B:Lp76/n;

    sget-object v1, Lg90/cq;->B:Lp76/n;

    iget v1, v1, Lp76/l;->CG:I

    invoke-direct {v0, v2, v1, v3}, Lp76/l;-><init>(III)V

    sput-object v0, Lcom/anthropic/claude/project/details/custominstructions/j;->C:Lp76/n;

    return-void
.end method

.method public static final B(Lcom/anthropic/claude/project/details/custominstructions/CustomInstructionsDialogRoute$EditCustomInstructions;Lh9/bf;I)Lcom/anthropic/claude/project/details/custominstructions/g;
    .locals 9

    sget-object v0, Lg17/b;->B:Lh9/b0;

    invoke-virtual {p1, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lg16/b2;

    const/4 v0, 0x0

    const/4 v1, 0x1

    invoke-static {v0, p1, v1}, Lk67/bc_;->BN(ZLh9/m;I)Z

    move-result v5

    const-class v0, Lcom/anthropic/claude/project/details/custominstructions/g;

    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v0

    sget-object v2, Lq13/c5;->B:Lq13/c5;

    invoke-virtual {p1}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    sget-object v1, Lh9/l;->B:Lh9/bs;

    if-ne v3, v1, :cond_0

    sget-object v3, Lcom/anthropic/claude/project/details/custominstructions/h;->CF:Lcom/anthropic/claude/project/details/custominstructions/h;

    invoke-virtual {p1, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_0
    check-cast v3, Lp70/m;

    check-cast v3, Lp69/g;

    and-int/lit8 v1, p2, 0xe

    xor-int/lit8 v1, v1, 0x6

    const/4 v6, 0x1

    const/4 v7, 0x4

    if-le v1, v7, :cond_1

    invoke-virtual {p1, p0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    :cond_1
    and-int/lit8 v1, p2, 0x6

    if-eq v1, v7, :cond_2

    const/4 v6, 0x0

    :cond_2
    invoke-virtual {p1, v4}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v1, v6

    invoke-virtual {p1, v5}, Lh9/bf;->M(Z)Z

    move-result v6

    or-int/2addr v1, v6

    new-instance v6, Lf44/q2;

    const/16 v7, 0x17

    invoke-direct {v6, p0, v4, v5, v7}, Lf44/q2;-><init>(Ljava/lang/Object;Ljava/lang/Object;ZB)V

    invoke-static {p1, v1, v6}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lp69/g;

    const-string v1, "edit_custom_instructions_typed"

    move-object v6, p1

    const/4 v4, 0x0

    const/16 v7, 0xc30

    const/16 v8, 0x10

    invoke-static/range {v0 .. v8}, Ll01/b;->R(Lp70/h;Ljava/lang/String;Lq09/d;Lp69/g;Ll01/bd;Lp69/g;Lh9/m;II)Ll55/c;

    move-result-object v0

    check-cast v0, Lcom/anthropic/claude/project/details/custominstructions/g;

    return-object v0
.end method
