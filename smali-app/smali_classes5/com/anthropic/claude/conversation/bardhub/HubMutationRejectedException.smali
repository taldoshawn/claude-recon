.class public final Lcom/anthropic/claude/conversation/bardhub/HubMutationRejectedException;
.super Ljava/lang/Exception;
.source "SourceFile"


# instance fields
.field public final CF:Lc61/cb8;


# direct methods
.method public constructor <init>(Lc61/cb8;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Exception;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/conversation/bardhub/HubMutationRejectedException;->CF:Lc61/cb8;

    return-void
.end method


# virtual methods
.method public final B()Lc61/cb8;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/conversation/bardhub/HubMutationRejectedException;->CF:Lc61/cb8;

    return-object v0
.end method

.method public final C()Lf63/m;
    .locals 3

    iget-object p0, p0, Lcom/anthropic/claude/conversation/bardhub/HubMutationRejectedException;->CF:Lc61/cb8;

    iget-object v0, p0, Lc61/cb8;->CK:Lc61/dt2;

    const/4 v2, 0x0

    if-eqz v0, :cond_0

    iget-object v2, v0, Lc61/dt2;->CK:Ljava/lang/String;

    :cond_0
    new-instance p0, Lp52/d;

    sget-object v0, Lf63/m;->CK:Lp61/c;

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lp52/d;-><init>(Ljava/lang/Object;B)V

    :cond_1
    invoke-virtual {p0}, Lp52/d;->hasNext()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    invoke-virtual {p0}, Lp52/d;->next()Ljava/lang/Object;

    move-result-object v1

    move-object v0, v1

    check-cast v0, Lf63/m;

    iget-object v0, v0, Lf63/m;->CF:Ljava/lang/String;

    invoke-virtual {v0, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    :cond_2
    check-cast v1, Lf63/m;

    return-object v1
.end method

.method public final D()Z
    .locals 2

    iget-object v0, p0, Lcom/anthropic/claude/conversation/bardhub/HubMutationRejectedException;->CF:Lc61/cb8;

    iget-object v0, v0, Lc61/cb8;->CK:Lc61/dt2;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    iget-object v0, v0, Lc61/dt2;->JZ:Lc61/b7;

    if-eqz v0, :cond_0

    iget-object v1, v0, Lc61/b7;->CK:Lc61/bn0;

    :cond_0
    sget-object v0, Lc61/bn0;->KJ:Lc61/bn0;

    if-ne v1, v0, :cond_1

    const/4 v0, 0x1

    return v0

    :cond_1
    const/4 v0, 0x0

    return v0
.end method

.method public final F()Z
    .locals 2

    iget-object p0, p0, Lcom/anthropic/claude/conversation/bardhub/HubMutationRejectedException;->CF:Lc61/cb8;

    iget-object v0, p0, Lc61/cb8;->CK:Lc61/dt2;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    iget-object v1, v0, Lc61/dt2;->JX:Lc61/bx4;

    :cond_0
    new-instance v0, Lc61/bx4;

    invoke-direct {v0}, Lc61/bx4;-><init>()V

    invoke-static {v1, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    return v0
.end method

.method public final G()Z
    .locals 2

    iget-object v0, p0, Lcom/anthropic/claude/conversation/bardhub/HubMutationRejectedException;->CF:Lc61/cb8;

    iget-object v0, v0, Lc61/cb8;->CK:Lc61/dt2;

    if-eqz v0, :cond_0

    iget-boolean v0, v0, Lc61/dt2;->CN:Z

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    return v1

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final H()Z
    .locals 2

    iget-object p0, p0, Lcom/anthropic/claude/conversation/bardhub/HubMutationRejectedException;->CF:Lc61/cb8;

    iget-object v0, p0, Lc61/cb8;->CK:Lc61/dt2;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    iget-object v1, v0, Lc61/dt2;->CK:Ljava/lang/String;

    :cond_0
    const-string v0, "send_cancelled_by_user"

    invoke-static {v1, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    return v0
.end method

.method public final J()Z
    .locals 3

    iget-object p0, p0, Lcom/anthropic/claude/conversation/bardhub/HubMutationRejectedException;->CF:Lc61/cb8;

    iget-object v2, p0, Lc61/cb8;->CK:Lc61/dt2;

    const/4 v1, 0x0

    if-eqz v2, :cond_0

    iget-object v0, v2, Lc61/dt2;->JZ:Lc61/b7;

    if-eqz v0, :cond_0

    iget-object v1, v0, Lc61/b7;->CK:Lc61/bn0;

    :cond_0
    sget-object v0, Lc61/bn0;->KL:Lc61/bn0;

    if-eq v1, v0, :cond_2

    const/4 v0, 0x0

    if-eqz v2, :cond_1

    iget-object v0, v2, Lc61/dt2;->CK:Ljava/lang/String;

    :cond_1
    const-string v1, "ccrproxy_rewind_cancelled"

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    const/4 v0, 0x0

    return v0

    :cond_2
    const/4 v0, 0x1

    return v0
.end method
