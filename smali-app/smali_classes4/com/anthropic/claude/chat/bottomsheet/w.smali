.class public final Lcom/anthropic/claude/chat/bottomsheet/w;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Le64/b3;


# instance fields
.field public final synthetic B:Ld98/bg6;

.field public final synthetic C:Ld77/h;

.field public final synthetic D:Lh9/c6;

.field public final synthetic F:Ll08/j;

.field public final synthetic G:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination$ViewArtifact;

.field public final synthetic H:Lh9/c6;


# direct methods
.method public constructor <init>(Ld98/bg6;Ld77/h;Lh9/c6;Ll08/j;Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination$ViewArtifact;Lh9/c6;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/chat/bottomsheet/w;->B:Ld98/bg6;

    iput-object p2, p0, Lcom/anthropic/claude/chat/bottomsheet/w;->C:Ld77/h;

    iput-object p3, p0, Lcom/anthropic/claude/chat/bottomsheet/w;->D:Lh9/c6;

    iput-object p4, p0, Lcom/anthropic/claude/chat/bottomsheet/w;->F:Ll08/j;

    iput-object p5, p0, Lcom/anthropic/claude/chat/bottomsheet/w;->G:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination$ViewArtifact;

    iput-object p6, p0, Lcom/anthropic/claude/chat/bottomsheet/w;->H:Lh9/c6;

    return-void
.end method


# virtual methods
.method public final B(Ljava/lang/Object;Lp58/f;)Ljava/lang/Enum;
    .locals 4

    check-cast p1, Ld73/h;

    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/w;->B:Ld98/bg6;

    iget-object v0, v0, Ld98/bg6;->D:Le64/w;

    new-instance v1, Ld98/df5;

    const/16 v2, 0x10

    invoke-direct {v1, p0, p1, v2}, Ld98/df5;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v2, Le64/m;

    const/4 v3, 0x0

    invoke-direct {v2, v0, p2, v3}, Le64/m;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {v0, p1, v1, v2}, Le64/w;->W(Ld73/h;Ld98/df5;Le64/m;)Ljava/lang/Enum;

    move-result-object v0

    return-object v0
.end method

.method public final C()Ld73/h;
    .locals 2

    iget-object p0, p0, Lcom/anthropic/claude/chat/bottomsheet/w;->C:Ld77/h;

    invoke-virtual {p0}, Ld77/h;->PF()Ld77/m;

    move-result-object v0

    instance-of v1, v0, Ld77/m$b;

    if-eqz v1, :cond_0

    check-cast v0, Ld77/m$b;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_1

    iget-object v0, v0, Ld77/m$b;->B:Ld73/h;

    return-object v0

    :cond_1
    const/4 v0, 0x0

    return-object v0
.end method

.method public final D(Ld98/br7;)Z
    .locals 4

    invoke-virtual {p0}, Lcom/anthropic/claude/chat/bottomsheet/w;->C()Ld73/h;

    move-result-object v3

    if-eqz v3, :cond_2

    iget-object p0, p0, Lcom/anthropic/claude/chat/bottomsheet/w;->B:Ld98/bg6;

    invoke-static {p0, p1}, Ld98/dm;->S(Ld98/bg6;Ld98/br7;)Lp51/k;

    move-result-object p1

    iget-object v2, p1, Lp51/k;->CF:Ljava/lang/Object;

    check-cast v2, Ld73/h;

    iget-object v0, p1, Lp51/k;->CG:Ljava/lang/Object;

    check-cast v0, Ld98/bx2;

    sget-object v1, Ld98/bw5;->CH:Ld98/bw5;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    const/4 v2, 0x0

    :cond_0
    const/4 v0, 0x0

    if-eqz v2, :cond_1

    invoke-static {v3, v2}, Ld74/x;->BD(Ld73/h;Ld73/h;)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    :cond_1
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    return v0

    :cond_2
    const/4 v0, 0x0

    return v0
.end method

.method public final F()Z
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/w;->D:Lh9/c6;

    invoke-interface {v0}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/b;

    invoke-interface {v0}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object p0, p0, Lcom/anthropic/claude/chat/bottomsheet/w;->C:Ld77/h;

    iget-object v0, p0, Ld77/h;->KG:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    if-nez v0, :cond_0

    const/4 v0, 0x0

    return v0

    :cond_0
    const/4 v0, 0x1

    return v0
.end method

.method public final G(Ld98/br7;)Ljava/lang/Object;
    .locals 3

    iget-object p0, p0, Lcom/anthropic/claude/chat/bottomsheet/w;->B:Ld98/bg6;

    invoke-static {p0, p1}, Ld98/dm;->S(Ld98/bg6;Ld98/br7;)Lp51/k;

    move-result-object p1

    iget-object v2, p1, Lp51/k;->CF:Ljava/lang/Object;

    check-cast v2, Ld73/h;

    iget-object v0, p1, Lp51/k;->CG:Ljava/lang/Object;

    check-cast v0, Ld98/bx2;

    sget-object v1, Ld98/bw5;->CH:Ld98/bw5;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    return-object v2

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public final H(Ljava/lang/Object;)Z
    .locals 3

    check-cast p1, Ld73/h;

    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/w;->F:Ll08/j;

    invoke-static {v0}, Ll01/b;->K(Ll08/j;)Ljava/lang/Object;

    move-result-object v0

    iget-object v1, p0, Lcom/anthropic/claude/chat/bottomsheet/w;->G:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination$ViewArtifact;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x0

    return v0

    :cond_0
    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/w;->C:Ld77/h;

    invoke-virtual {v0, p1}, Ld77/h;->PX(Ld73/h;)V

    const/4 v2, 0x1

    iput-boolean v2, v0, Ld77/h;->L2:Z

    iget-object p0, p0, Lcom/anthropic/claude/chat/bottomsheet/w;->H:Lh9/c6;

    invoke-interface {p0}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/g;

    invoke-interface {p1}, Ld73/h;->getFileName()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1}, Lp69/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return v2
.end method
