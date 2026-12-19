.class public final Lcom/anthropic/claude/code/remote/state/c;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final B:I

.field public final B0:Lh9/cj;

.field public final B1:Lh9/cj;

.field public final B2:Lh9/cj;

.field public final B3:Lf33/bc0;

.field public final B4:Lh14/bc_;

.field public final B5:Lh14/bc_;

.field public final C:Lc68/b1;

.field public final D:Ljava/lang/String;

.field public final F:Lp69/j;

.field public final G:Lh9/cj;

.field public final H:Lg3/w;

.field public final J:Lg3/w;

.field public K:Li74/c;

.field public final L:Lh9/cj;

.field public final M:Lh9/b3;

.field public final N:Lg90/d4;

.field public final P:Lh9/cj;

.field public final Q:Lh9/cj;

.field public final R:Lh9/cj;

.field public final S:Lh9/cj;

.field public final T:Lh9/cj;

.field public final V:Lh9/cj;

.field public W:Lf34/ss;

.field public final X:Lh9/cj;

.field public final Z:Lf33/b22;


# direct methods
.method public constructor <init>(ILc68/b1;Lc68/c5;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Li82/dl;Lp69/j;)V
    .locals 10

    move-object v8, p2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lcom/anthropic/claude/code/remote/state/c;->B:I

    iput-object p2, p0, Lcom/anthropic/claude/code/remote/state/c;->C:Lc68/b1;

    move-object/from16 v0, p6

    iput-object v0, p0, Lcom/anthropic/claude/code/remote/state/c;->D:Ljava/lang/String;

    move-object/from16 v0, p8

    iput-object v0, p0, Lcom/anthropic/claude/code/remote/state/c;->F:Lp69/j;

    invoke-static/range {p7 .. p7}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/code/remote/state/c;->G:Lh9/cj;

    new-instance v0, Lg3/w;

    const/4 v1, 0x2

    invoke-direct {v0, p4, v1}, Lg3/w;-><init>(Ljava/lang/String;I)V

    iput-object v0, p0, Lcom/anthropic/claude/code/remote/state/c;->H:Lg3/w;

    new-instance v0, Lg3/w;

    invoke-direct {v0, p5, v1}, Lg3/w;-><init>(Ljava/lang/String;I)V

    iput-object v0, p0, Lcom/anthropic/claude/code/remote/state/c;->J:Lg3/w;

    const/4 p2, 0x0

    invoke-static {p2}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/code/remote/state/c;->L:Lh9/cj;

    sget-object v0, Lh9/bs;->CL:Lh9/bs;

    new-instance v1, Lf16/b54;

    const/4 v3, 0x5

    invoke-direct {v1, p0, v3}, Lf16/b54;-><init>(Lcom/anthropic/claude/code/remote/state/c;B)V

    sget-object v2, Lh9/dl;->B:Lf75/q;

    new-instance v2, Lh9/b3;

    invoke-direct {v2, v0, v1}, Lh9/b3;-><init>(Lh9/dk;Lp69/b;)V

    iput-object v2, p0, Lcom/anthropic/claude/code/remote/state/c;->M:Lh9/b3;

    new-instance v0, Lg90/d4;

    const/4 v1, 0x1

    invoke-direct {v0, p2, v1, p3, v3}, Lg90/d4;-><init>(Lp76/n;ZLp69/g;I)V

    iput-object v0, p0, Lcom/anthropic/claude/code/remote/state/c;->N:Lg90/d4;

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v0}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/code/remote/state/c;->P:Lh9/cj;

    invoke-static {p2}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/code/remote/state/c;->Q:Lh9/cj;

    invoke-static {p2}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/code/remote/state/c;->R:Lh9/cj;

    sget-object v0, Lj18/d22;->CH:Lj18/d22;

    invoke-static {v0}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/code/remote/state/c;->S:Lh9/cj;

    invoke-static {p2}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/code/remote/state/c;->T:Lh9/cj;

    invoke-static {p2}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/code/remote/state/c;->V:Lh9/cj;

    sget-object p6, Lp52/b9;->CF:Lp52/b9;

    invoke-static/range {p6 .. p6}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/code/remote/state/c;->X:Lh9/cj;

    new-instance v0, Lf33/b22;

    new-instance v1, Lf33/qs;

    const/16 v2, 0x8

    invoke-direct {v1, v2}, Lf33/qs;-><init>(B)V

    invoke-direct {v0, v1}, Lf33/b22;-><init>(Lp69/b;)V

    iput-object v0, p0, Lcom/anthropic/claude/code/remote/state/c;->Z:Lf33/b22;

    invoke-static/range {p6 .. p6}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/code/remote/state/c;->B0:Lh9/cj;

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-static {v0}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/code/remote/state/c;->B1:Lh9/cj;

    const-string v0, ""

    invoke-static {v0}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/code/remote/state/c;->B2:Lh9/cj;

    new-instance v0, Lf33/bc0;

    new-instance v1, Lf33/qs;

    const/16 v2, 0xa

    invoke-direct {v1, v2}, Lf33/qs;-><init>(B)V

    sget-object v2, Lcom/anthropic/claude/code/remote/state/ProjectSheetForm$NewProject;->CH:Lcom/anthropic/claude/code/remote/state/ProjectSheetForm$NewProject;

    invoke-direct {v0, v2, v1}, Lf33/bc0;-><init>(Lcom/anthropic/claude/code/remote/state/ProjectSheetForm;Lp69/b;)V

    iput-object v0, p0, Lcom/anthropic/claude/code/remote/state/c;->B3:Lf33/bc0;

    new-instance p3, Lc68/b8;

    invoke-direct {p3, v3, v8, p2}, Lc68/b8;-><init>(ILc68/b1;Ljava/lang/String;)V

    new-instance v9, Lh14/bc_;

    new-instance v0, Lf31/k7;

    const-string v4, ""

    const-string v5, "14ddb7ff8285"

    move-object v2, p0

    const/4 v1, 0x0

    const/4 v3, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x6

    invoke-direct/range {v0 .. v7}, Lf31/k7;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    new-instance v2, Lf33/kr;

    const-string v5, "5c317179136f"

    move-object v4, p3

    const/4 v7, 0x0

    invoke-direct/range {v2 .. v7}, Lf33/kr;-><init>(ILjava/lang/Object;Ljava/lang/String;IB)V

    new-instance p1, Lf31/k7;

    const-string p5, ""

    const-string p6, "52a49c439167"

    const/4 p4, 0x0

    const/16 p7, 0x0

    const/16 p8, 0x7

    invoke-direct/range {p1 .. p8}, Lf31/k7;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    invoke-direct {v9, v0, v2, p1}, Lh14/bc_;-><init>(Lp69/b;Lp69/b;Lp69/b;)V

    iput-object v9, p0, Lcom/anthropic/claude/code/remote/state/c;->B4:Lh14/bc_;

    new-instance v4, Lc68/b8;

    const/4 v0, 0x3

    invoke-direct {v4, v0, v8, p2}, Lc68/b8;-><init>(ILc68/b1;Ljava/lang/String;)V

    new-instance v1, Lh14/bc_;

    new-instance v8, Lf31/k7;

    const-string p2, ""

    const-string p3, "14ddb7ff8285"

    const/4 v9, 0x0

    const/4 p1, 0x0

    const/4 p5, 0x4

    invoke-direct/range {v8 .. v15}, Lf31/k7;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    new-instance v2, Ld54/b49;

    const/16 v7, 0x1d

    invoke-direct/range {v2 .. v7}, Ld54/b49;-><init>(ILjava/lang/Object;Ljava/lang/String;IB)V

    new-instance p1, Lf31/k7;

    const-string p5, ""

    const-string p6, "52a49c439167"

    move-object p3, v4

    const/4 p2, 0x0

    const/16 p8, 0x5

    invoke-direct/range {p1 .. p8}, Lf31/k7;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    invoke-direct {v1, v8, v2, p1}, Lh14/bc_;-><init>(Lp69/b;Lp69/b;Lp69/b;)V

    iput-object v1, p0, Lcom/anthropic/claude/code/remote/state/c;->B5:Lh14/bc_;

    return-void
.end method


# virtual methods
.method public final B()Li74/c;
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/code/remote/state/c;->L:Lh9/cj;

    invoke-virtual {p0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Li74/c;

    return-object v0
.end method

.method public final C()Z
    .locals 2

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/state/c;->K()Z

    move-result v0

    if-nez v0, :cond_1

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/state/c;->B()Li74/c;

    move-result-object p0

    if-eqz p0, :cond_0

    iget-object v0, p0, Li74/c;->B:Li74/h;

    invoke-virtual {v0}, Li74/h;->P7()Z

    move-result v1

    if-nez v1, :cond_1

    invoke-virtual {v0}, Li74/h;->P3()Z

    move-result v0

    if-nez v0, :cond_1

    :cond_0
    const/4 v0, 0x0

    return v0

    :cond_1
    const/4 v0, 0x1

    return v0
.end method

.method public final D()Ljava/util/List;
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/code/remote/state/c;->B0:Lh9/cj;

    invoke-virtual {p0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    return-object v0
.end method

.method public final F()Li82/dl;
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/code/remote/state/c;->G:Lh9/cj;

    invoke-virtual {p0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Li82/dl;

    return-object v0
.end method

.method public final G()Ljava/util/List;
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/code/remote/state/c;->X:Lh9/cj;

    invoke-virtual {p0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    return-object v0
.end method

.method public final H()I
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/code/remote/state/c;->B1:Lh9/cj;

    invoke-virtual {p0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    move-result v0

    return v0
.end method

.method public final J()Z
    .locals 4

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/state/c;->C()Z

    move-result v0

    if-nez v0, :cond_3

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/state/c;->H:Lg3/w;

    invoke-virtual {v0}, Lg3/w;->G()Lg3/m;

    move-result-object v0

    iget-object v0, v0, Lg3/m;->CH:Ljava/lang/CharSequence;

    invoke-static {v0}, Ld55/fc;->L(Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, Lcom/anthropic/claude/code/remote/state/c;->D:Ljava/lang/String;

    invoke-static {v1, v0}, Ld98/fq;->B3(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    const/4 v3, 0x1

    if-eqz v0, :cond_2

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/state/c;->J:Lg3/w;

    invoke-virtual {v0}, Lg3/w;->G()Lg3/m;

    move-result-object v0

    iget-object v0, v0, Lg3/m;->CH:Ljava/lang/CharSequence;

    invoke-static {v0}, Lp79/x;->D1(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/state/c;->Q:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    if-nez v0, :cond_2

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/state/c;->R:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    if-nez v0, :cond_2

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/state/c;->S:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj18/d22;

    sget-object v1, Lj18/d22;->CH:Lj18/d22;

    if-ne v0, v1, :cond_2

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/state/c;->V:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    if-nez v0, :cond_2

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/state/c;->G()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/state/c;->Z:Lf33/b22;

    invoke-virtual {v0}, Lf33/b22;->D()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/state/c;->D()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/state/c;->H()I

    move-result v0

    if-gtz v0, :cond_2

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/state/c;->T:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lf34/sv;

    if-eqz v0, :cond_1

    invoke-static {v0}, Lf34/rj;->P(Lf34/sv;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, Lcom/anthropic/claude/code/remote/state/c;->W:Lf34/ss;

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    invoke-static {v1}, Lf34/rj;->P(Lf34/sv;)Ljava/lang/String;

    move-result-object v2

    :cond_0
    invoke-static {v0, v2}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    xor-int/2addr v0, v3

    if-eq v0, v3, :cond_2

    :cond_1
    iget-object p0, p0, Lcom/anthropic/claude/code/remote/state/c;->K:Li74/c;

    if-eqz p0, :cond_3

    iget-object v0, p0, Li74/c;->B:Li74/h;

    invoke-virtual {v0}, Li74/h;->P8()Z

    move-result v0

    xor-int/2addr v0, v3

    if-ne v0, v3, :cond_3

    :cond_2
    return v3

    :cond_3
    const/4 v0, 0x0

    return v0
.end method

.method public final K()Z
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/code/remote/state/c;->P:Lh9/cj;

    invoke-virtual {p0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0
.end method
