.class public final Lcom/anthropic/claude/code/remote/bottomsheet/f;
.super Lg51/f;
.source "SourceFile"

# interfaces
.implements Lp69/g;


# instance fields
.field public final synthetic CH:Lh9/c6;

.field public final synthetic CJ:Lh14/h3;

.field public final synthetic CK:Li63/b;

.field public final synthetic CL:Lc70/vh;


# direct methods
.method public constructor <init>(Lh9/c6;Lh14/h3;Li63/b;Lc70/vh;)V
    .locals 2

    iput-object p1, p0, Lcom/anthropic/claude/code/remote/bottomsheet/f;->CH:Lh9/c6;

    iput-object p2, p0, Lcom/anthropic/claude/code/remote/bottomsheet/f;->CJ:Lh14/h3;

    iput-object p3, p0, Lcom/anthropic/claude/code/remote/bottomsheet/f;->CK:Li63/b;

    iput-object p4, p0, Lcom/anthropic/claude/code/remote/bottomsheet/f;->CL:Lc70/vh;

    const/4 v0, 0x1

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/f;->CH:Lh9/c6;

    const/4 v1, 0x0

    invoke-interface {v0, v1}, Lh9/c6;->setValue(Ljava/lang/Object;)V

    iget-object v2, p0, Lcom/anthropic/claude/code/remote/bottomsheet/f;->CJ:Lh14/h3;

    invoke-virtual {v2}, Lh14/h3;->Q()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/f;->CK:Li63/b;

    if-eqz v0, :cond_0

    iget-object v0, v0, Li63/b;->CK:Li62/ck;

    if-eqz v0, :cond_0

    iget-boolean v0, v0, Li62/ck;->G:Z

    const/4 v1, 0x1

    if-eq v0, v1, :cond_1

    :cond_0
    new-instance v0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$BuyCredits;

    iget-object p0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/f;->CL:Lc70/vh;

    invoke-direct {v0, p0}, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$BuyCredits;-><init>(Lc70/vh;)V

    invoke-virtual {v2, v0}, Lh14/h3;->X(Ljava/lang/Object;)V

    :cond_1
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method
