.class public final Lcom/anthropic/claude/code/remote/bottomsheet/q;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final B:Lf19/k;

.field public final C:Lf33/m5;

.field public final D:Lf19/c1;

.field public final F:Lf19/c1;

.field public final G:Lf19/c1;

.field public final H:Lh9/cj;

.field public final J:Lh9/cf;

.field public final K:Lp92/k;

.field public final L:Lh9/cj;

.field public final M:Lh23/cm;


# direct methods
.method public constructor <init>(Lf19/k;Lf33/m5;Lf19/c1;Lf19/c1;Lf19/c1;)V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/code/remote/bottomsheet/q;->B:Lf19/k;

    iput-object p2, p0, Lcom/anthropic/claude/code/remote/bottomsheet/q;->C:Lf33/m5;

    iput-object p3, p0, Lcom/anthropic/claude/code/remote/bottomsheet/q;->D:Lf19/c1;

    iput-object p4, p0, Lcom/anthropic/claude/code/remote/bottomsheet/q;->F:Lf19/c1;

    iput-object p5, p0, Lcom/anthropic/claude/code/remote/bottomsheet/q;->G:Lf19/c1;

    sget-object v0, Lf19/d0;->CH:Lf19/d0;

    invoke-static {v0}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/q;->H:Lh9/cj;

    new-instance v0, Lh9/cf;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lh9/cf;-><init>(I)V

    iput-object v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/q;->J:Lh9/cf;

    const/4 v0, -0x2

    const/4 v2, 0x6

    invoke-static {v0, v1, v1, v2}, Lm90/jm;->B(IILp69/g;I)Lp92/k;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/q;->K:Lp92/k;

    invoke-static {v1}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/q;->L:Lh9/cj;

    new-instance v0, Lh23/cm;

    invoke-direct {v0}, Lh23/cm;-><init>()V

    iput-object v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/q;->M:Lh23/cm;

    return-void
.end method


# virtual methods
.method public final B()V
    .locals 2

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/bottomsheet/q;->C()Lf19/d1;

    move-result-object v0

    sget-object v1, Lf19/d0;->CH:Lf19/d0;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/q;->H:Lh9/cj;

    invoke-virtual {v0, v1}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    iget-object p0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/q;->C:Lf33/m5;

    invoke-virtual {p0}, Lf33/m5;->D()V

    return-void
.end method

.method public final C()Lf19/d1;
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/q;->H:Lh9/cj;

    invoke-virtual {p0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lf19/d1;

    return-object v0
.end method

.method public final D()Z
    .locals 1

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/bottomsheet/q;->C()Lf19/d1;

    move-result-object v0

    instance-of v0, v0, Lcom/anthropic/claude/code/remote/bottomsheet/p;

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/q;->L:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lh14/h3;

    if-nez v0, :cond_0

    iget-object p0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/q;->F:Lf19/c1;

    invoke-virtual {p0}, Lf19/c1;->invoke()Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_1

    :cond_0
    const/4 v0, 0x1

    return v0

    :cond_1
    const/4 v0, 0x0

    return v0
.end method

.method public final F(Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$DiffView;Z)Z
    .locals 7

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/bottomsheet/q;->C()Lf19/d1;

    move-result-object v3

    instance-of v4, v3, Lcom/anthropic/claude/code/remote/bottomsheet/p;

    if-nez v4, :cond_1

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/q;->B:Lf19/k;

    iget-object v0, v0, Lf19/k;->D:Lh9/dq;

    invoke-interface {v0}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v0

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/q;->D:Lf19/c1;

    invoke-virtual {v0}, Lf19/c1;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_1

    :cond_0
    const/4 v0, 0x0

    return v0

    :cond_1
    iget-object v0, p1, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$DiffView;->B:Lf36/lf;

    if-nez v0, :cond_2

    if-eqz p2, :cond_3

    :cond_2
    iget-object v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/q;->G:Lf19/c1;

    invoke-virtual {v0}, Lf19/c1;->invoke()Ljava/lang/Object;

    :cond_3
    iget-object v5, p0, Lcom/anthropic/claude/code/remote/bottomsheet/q;->H:Lh9/cj;

    const/4 v6, 0x1

    if-nez v4, :cond_4

    new-instance v0, Lcom/anthropic/claude/code/remote/bottomsheet/p;

    new-instance v1, Lf19/df;

    invoke-direct {v1}, Lf19/df;-><init>()V

    invoke-direct {v0, p1, v1}, Lcom/anthropic/claude/code/remote/bottomsheet/p;-><init>(Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$DiffView;Lf19/df;)V

    invoke-virtual {v5, v0}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    return v6

    :cond_4
    iget-object v0, p1, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$DiffView;->B:Lf36/lf;

    if-nez v0, :cond_5

    iget-object p0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/q;->J:Lh9/cf;

    invoke-virtual {p0}, Lh9/cf;->N()I

    move-result v0

    add-int/2addr v0, v6

    invoke-virtual {p0, v0}, Lh9/cf;->P(I)V

    return v6

    :cond_5
    check-cast v3, Lcom/anthropic/claude/code/remote/bottomsheet/p;

    iget-object v0, v3, Lcom/anthropic/claude/code/remote/bottomsheet/p;->CG:Lf19/df;

    new-instance v1, Ljava/lang/Object;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    iget-object v2, v0, Lf19/df;->D:Lh9/cj;

    invoke-virtual {v2, v1}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    new-instance v1, Lcom/anthropic/claude/code/remote/bottomsheet/p;

    invoke-direct {v1, p1, v0}, Lcom/anthropic/claude/code/remote/bottomsheet/p;-><init>(Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$DiffView;Lf19/df;)V

    invoke-virtual {v5, v1}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    return v6
.end method
