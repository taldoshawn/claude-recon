.class public final Lcom/anthropic/claude/login/g;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final B:Ll08/j;

.field public final C:Ll08/j;


# direct methods
.method public constructor <init>(Ll08/j;Ll08/j;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/login/g;->B:Ll08/j;

    iput-object p2, p0, Lcom/anthropic/claude/login/g;->C:Ll08/j;

    return-void
.end method


# virtual methods
.method public final B()Lp69/b;
    .locals 2

    iget-object v0, p0, Lcom/anthropic/claude/login/g;->C:Ll08/j;

    invoke-static {v0}, Ll01/b;->K(Ll08/j;)Ljava/lang/Object;

    move-result-object v0

    instance-of v0, v0, Lcom/anthropic/claude/login/OverlayScreens$None;

    if-nez v0, :cond_0

    new-instance v0, Lh75/df;

    const/16 v1, 0x9

    invoke-direct {v0, p0, v1}, Lh75/df;-><init>(Lcom/anthropic/claude/login/g;B)V

    return-object v0

    :cond_0
    iget-object v0, p0, Lcom/anthropic/claude/login/g;->B:Ll08/j;

    iget-object v0, v0, Ll08/j;->CG:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ll51/b;

    iget-object v0, v0, Ll51/b;->C:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_1

    new-instance v0, Lh75/df;

    const/16 v1, 0xa

    invoke-direct {v0, p0, v1}, Lh75/df;-><init>(Lcom/anthropic/claude/login/g;B)V

    return-object v0

    :cond_1
    const/4 v0, 0x0

    return-object v0
.end method

.method public final C()Z
    .locals 3

    iget-object p0, p0, Lcom/anthropic/claude/login/g;->B:Ll08/j;

    iget-object v0, p0, Ll08/j;->CG:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ll51/b;

    iget-object v0, v0, Ll51/b;->D:Lj06/j;

    invoke-virtual {v0}, Lp52/b;->isEmpty()Z

    move-result v1

    const/4 v2, 0x0

    if-nez v1, :cond_2

    new-instance p0, Lp52/d;

    invoke-direct {p0, v0, v2}, Lp52/d;-><init>(Ljava/lang/Object;B)V

    :cond_0
    invoke-virtual {p0}, Lp52/d;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-virtual {p0}, Lp52/d;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ll39/b;

    iget-object v0, v0, Ll39/b;->B:Ljava/lang/Object;

    check-cast v0, Lcom/anthropic/claude/login/LoginScreens;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    instance-of v1, v0, Lcom/anthropic/claude/login/LoginScreens$MinorBlocked;

    if-nez v1, :cond_1

    instance-of v0, v0, Lcom/anthropic/claude/login/LoginScreens$PlayAgeVerification;

    if-eqz v0, :cond_0

    :cond_1
    const/4 v0, 0x1

    return v0

    :cond_2
    return v2
.end method

.method public final D()Z
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/login/g;->B:Ll08/j;

    invoke-static {v0}, Ll01/b;->K(Ll08/j;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/anthropic/claude/login/LoginScreens;

    invoke-virtual {v0}, Lcom/anthropic/claude/login/LoginScreens;->D()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object p0, p0, Lcom/anthropic/claude/login/g;->C:Ll08/j;

    invoke-static {p0}, Ll01/b;->K(Ll08/j;)Ljava/lang/Object;

    move-result-object v0

    instance-of v0, v0, Lcom/anthropic/claude/login/OverlayScreens$None;

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final F(Z)V
    .locals 4

    iget-object v3, p0, Lcom/anthropic/claude/login/g;->B:Ll08/j;

    if-nez p1, :cond_1

    iget-object v0, v3, Ll08/j;->CG:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ll51/b;

    iget-object v0, v0, Ll51/b;->D:Lj06/j;

    invoke-virtual {v0}, Lp52/b;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_1

    new-instance p0, Lp52/d;

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lp52/d;-><init>(Ljava/lang/Object;B)V

    :cond_0
    invoke-virtual {p0}, Lp52/d;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {p0}, Lp52/d;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ll39/b;

    iget-object v0, v0, Ll39/b;->B:Ljava/lang/Object;

    instance-of v0, v0, Lcom/anthropic/claude/login/LoginScreens$PlayAgeVerification;

    if-eqz v0, :cond_0

    sget-object v0, Lcom/anthropic/claude/login/LoginScreens$PlayAgeVerification;->INSTANCE:Lcom/anthropic/claude/login/LoginScreens$PlayAgeVerification;

    goto :goto_0

    :cond_1
    sget-object v0, Lcom/anthropic/claude/login/LoginScreens$MinorBlocked;->INSTANCE:Lcom/anthropic/claude/login/LoginScreens$MinorBlocked;

    :goto_0
    filled-new-array {v0}, [Lcom/anthropic/claude/login/LoginScreens;

    move-result-object v0

    new-instance v1, Lf93/b;

    const/4 v2, 0x3

    invoke-direct {v1, v0, v2}, Lf93/b;-><init>([Ljava/lang/Object;B)V

    new-instance v0, Lh75/dx;

    const/4 v2, 0x4

    invoke-direct {v0, v2}, Lh75/dx;-><init>(B)V

    invoke-virtual {v3, v0, v1}, Ll08/j;->H(Lp69/j;Lp69/g;)V

    return-void
.end method
