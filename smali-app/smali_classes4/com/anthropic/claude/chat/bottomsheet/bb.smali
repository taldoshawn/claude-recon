.class public final Lcom/anthropic/claude/chat/bottomsheet/bb;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Le64/b3;


# instance fields
.field public final synthetic B:Lcom/anthropic/claude/chat/bottomsheet/dr;

.field public final synthetic C:Ld98/bg6;

.field public final synthetic D:Lp69/b;

.field public final synthetic F:Lm4/dt;

.field public final synthetic G:Lh35/c3;

.field public final synthetic H:Lp69/b;

.field public final synthetic J:Lk51/bk;

.field public final synthetic K:Lh9/c6;

.field public final synthetic L:Lh9/c6;

.field public final synthetic M:Lh9/c6;

.field public final synthetic N:Lh9/c6;

.field public final synthetic P:Le81/jh;

.field public final synthetic Q:Ld98/bb2;

.field public final synthetic R:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination;

.field public final synthetic S:Lp69/g;


# direct methods
.method public constructor <init>(Lcom/anthropic/claude/chat/bottomsheet/dr;Ld98/bg6;Lp69/b;Lm4/dt;Lh35/c3;Lp69/b;Lk51/bk;Lh9/c6;Lh9/c6;Lh9/c6;Lh9/c6;Le81/jh;Ld98/bb2;Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination;Lp69/g;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/chat/bottomsheet/bb;->B:Lcom/anthropic/claude/chat/bottomsheet/dr;

    iput-object p2, p0, Lcom/anthropic/claude/chat/bottomsheet/bb;->C:Ld98/bg6;

    iput-object p3, p0, Lcom/anthropic/claude/chat/bottomsheet/bb;->D:Lp69/b;

    iput-object p4, p0, Lcom/anthropic/claude/chat/bottomsheet/bb;->F:Lm4/dt;

    iput-object p5, p0, Lcom/anthropic/claude/chat/bottomsheet/bb;->G:Lh35/c3;

    iput-object p6, p0, Lcom/anthropic/claude/chat/bottomsheet/bb;->H:Lp69/b;

    iput-object p7, p0, Lcom/anthropic/claude/chat/bottomsheet/bb;->J:Lk51/bk;

    iput-object p8, p0, Lcom/anthropic/claude/chat/bottomsheet/bb;->K:Lh9/c6;

    iput-object p9, p0, Lcom/anthropic/claude/chat/bottomsheet/bb;->L:Lh9/c6;

    iput-object p10, p0, Lcom/anthropic/claude/chat/bottomsheet/bb;->M:Lh9/c6;

    iput-object p11, p0, Lcom/anthropic/claude/chat/bottomsheet/bb;->N:Lh9/c6;

    iput-object p12, p0, Lcom/anthropic/claude/chat/bottomsheet/bb;->P:Le81/jh;

    iput-object p13, p0, Lcom/anthropic/claude/chat/bottomsheet/bb;->Q:Ld98/bb2;

    iput-object p14, p0, Lcom/anthropic/claude/chat/bottomsheet/bb;->R:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination;

    iput-object p15, p0, Lcom/anthropic/claude/chat/bottomsheet/bb;->S:Lp69/g;

    return-void
.end method


# virtual methods
.method public final B(Ljava/lang/Object;Lp58/f;)Ljava/lang/Enum;
    .locals 1

    check-cast p1, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$OfficeFile;

    new-instance v0, Lcom/anthropic/claude/chat/bottomsheet/b9;

    invoke-direct {v0, p0, p2}, Lcom/anthropic/claude/chat/bottomsheet/b9;-><init>(Lcom/anthropic/claude/chat/bottomsheet/bb;Lp58/f;)V

    invoke-virtual {p0, p1, v0}, Lcom/anthropic/claude/chat/bottomsheet/bb;->J(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$OfficeFile;Lcom/anthropic/claude/chat/bottomsheet/b9;)Ljava/lang/Enum;

    move-result-object v0

    return-object v0
.end method

.method public final C()Ld73/h;
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/chat/bottomsheet/bb;->B:Lcom/anthropic/claude/chat/bottomsheet/dr;

    invoke-virtual {p0}, Lcom/anthropic/claude/chat/bottomsheet/dq;->B()Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$OpenFile;

    move-result-object v0

    check-cast v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$OfficeFile;

    iget-object v0, v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$OfficeFile;->G:Ld73/h;

    return-object v0
.end method

.method public final D(Ld98/br7;)Z
    .locals 3

    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/bb;->B:Lcom/anthropic/claude/chat/bottomsheet/dr;

    invoke-virtual {v0}, Lcom/anthropic/claude/chat/bottomsheet/dq;->F()Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$OpenFile;

    move-result-object v0

    check-cast v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$OfficeFile;

    iget-object v2, v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$OfficeFile;->G:Ld73/h;

    if-eqz v2, :cond_0

    iget-object p0, p0, Lcom/anthropic/claude/chat/bottomsheet/bb;->C:Ld98/bg6;

    iget-object v0, p0, Ld98/bg6;->B:Lc09/b6;

    iget-object v0, v0, Lc09/b6;->CM:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    invoke-virtual {p1, v0}, Ld98/br7;->B51(Ljava/lang/String;)Ld73/h;

    move-result-object p1

    invoke-static {v2, p1}, Ld74/x;->BD(Ld73/h;Ld73/h;)Z

    move-result v0

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    return v1

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final F()Z
    .locals 4

    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/bb;->K:Lh9/c6;

    invoke-interface {v0}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/bb;->L:Lh9/c6;

    invoke-interface {v0}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/b;

    invoke-interface {v0}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    const/4 v3, 0x0

    if-eqz v0, :cond_1

    :cond_0
    const/4 v3, 0x1

    :cond_1
    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/bb;->M:Lh9/c6;

    invoke-interface {v0}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    const/4 v2, 0x1

    if-nez v0, :cond_2

    if-eqz v3, :cond_3

    :cond_2
    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/bb;->D:Lp69/b;

    invoke-interface {v0}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_6

    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/bb;->F:Lm4/dt;

    invoke-interface {v0}, Lm4/dt;->C()Z

    move-result v0

    if-eqz v0, :cond_6

    :cond_3
    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/bb;->G:Lh35/c3;

    invoke-virtual {v0}, Lh35/c3;->C()Z

    move-result v0

    if-eqz v0, :cond_4

    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/bb;->H:Lp69/b;

    invoke-interface {v0}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_6

    :cond_4
    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/bb;->N:Lh9/c6;

    invoke-interface {v0}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/g;

    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    invoke-interface {v0, v1}, Lp69/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_6

    iget-object p0, p0, Lcom/anthropic/claude/chat/bottomsheet/bb;->J:Lk51/bk;

    if-eqz p0, :cond_5

    invoke-virtual {p0}, Lk51/bk;->B()Z

    move-result v0

    if-eq v0, v2, :cond_6

    :cond_5
    const/4 v0, 0x0

    return v0

    :cond_6
    return v2
.end method

.method public final G(Ld98/br7;)Ljava/lang/Object;
    .locals 9

    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/bb;->B:Lcom/anthropic/claude/chat/bottomsheet/dr;

    invoke-virtual {v0}, Lcom/anthropic/claude/chat/bottomsheet/dq;->F()Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$OpenFile;

    move-result-object v6

    check-cast v6, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$OfficeFile;

    iget-object p0, p0, Lcom/anthropic/claude/chat/bottomsheet/bb;->C:Ld98/bg6;

    invoke-static {p0, p1}, Ld98/dm;->S(Ld98/bg6;Ld98/br7;)Lp51/k;

    move-result-object p1

    iget-object v5, p1, Lp51/k;->CF:Ljava/lang/Object;

    check-cast v5, Ld73/h;

    iget-object v3, p1, Lp51/k;->CG:Ljava/lang/Object;

    check-cast v3, Ld98/bx2;

    instance-of v0, v3, Ld98/bx1;

    if-eqz v0, :cond_0

    check-cast v3, Ld98/bx1;

    goto :goto_0

    :cond_0
    const/4 v3, 0x0

    :goto_0
    const/4 v0, 0x0

    if-eqz v3, :cond_2

    iget v1, v3, Ld98/bx1;->JZ:I

    const/4 v2, 0x2

    if-eq v1, v2, :cond_1

    const/4 v3, 0x0

    :cond_1
    if-eqz v3, :cond_2

    iget-object v1, v3, Ld98/bx1;->JX:Lk26/bb;

    invoke-static {p0, v1}, Ld98/dm;->F(Ld98/bg6;Lk26/bb;)Lh34/w;

    move-result-object v2

    invoke-virtual {v1}, Lk26/bb;->getName()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v1}, Lk26/bb;->B39()Ljava/lang/Long;

    move-result-object v7

    iget-boolean v8, p0, Ld98/bg6;->H:Z

    invoke-static {v4, v7, v8}, Lh36/b;->BD(Ljava/lang/String;Ljava/lang/Long;Z)Lh34/hl;

    move-result-object v4

    if-eqz v4, :cond_2

    invoke-static {v4, v2}, Lh36/b;->BB(Lh34/hl;Lh34/w;)Z

    move-result v4

    const/4 v7, 0x1

    if-ne v4, v7, :cond_2

    iget-object v4, v3, Ld98/bx1;->K0:Ljava/lang/String;

    iget-boolean v3, v6, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$OfficeFile;->D:Z

    iget-object v6, v6, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$OfficeFile;->H:Ljava/lang/String;

    new-instance v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$OfficeFile;

    invoke-direct/range {v0 .. v6}, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$OfficeFile;-><init>(Lk26/bb;Lh34/w;ZLjava/lang/String;Ld73/h;Ljava/lang/String;)V

    :cond_2
    return-object v0
.end method

.method public final H(Ljava/lang/Object;)Z
    .locals 3

    check-cast p1, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$OfficeFile;

    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/bb;->Q:Ld98/bb2;

    invoke-virtual {v0}, Ld98/bb2;->L()Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination;

    move-result-object v0

    instance-of v1, v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$OfficeFile;

    if-eqz v1, :cond_0

    check-cast v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$OfficeFile;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    iget-object v1, p0, Lcom/anthropic/claude/chat/bottomsheet/bb;->R:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    const/4 v0, 0x0

    return v0

    :cond_1
    iget-object v2, p0, Lcom/anthropic/claude/chat/bottomsheet/bb;->B:Lcom/anthropic/claude/chat/bottomsheet/dr;

    iget-object v0, v2, Lcom/anthropic/claude/chat/bottomsheet/dq;->CH:Lp69/g;

    invoke-interface {v0, p1}, Lp69/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, v2, Lcom/anthropic/claude/chat/bottomsheet/dq;->CJ:Lh9/cj;

    invoke-virtual {v0, p1}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    iget-object v0, v2, Lcom/anthropic/claude/chat/bottomsheet/dq;->CK:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v0, v2, Lcom/anthropic/claude/chat/bottomsheet/dq;->CL:Lh9/cj;

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v0, v1}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    iget-object v0, p1, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$OfficeFile;->B:Lk26/bb;

    iget-object v0, v0, Lk26/bb;->C:Ljava/lang/String;

    iget-object p0, p0, Lcom/anthropic/claude/chat/bottomsheet/bb;->S:Lp69/g;

    invoke-interface {p0, v0}, Lp69/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v0, 0x1

    return v0
.end method

.method public final J(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$OfficeFile;Lcom/anthropic/claude/chat/bottomsheet/b9;)Ljava/lang/Enum;
    .locals 9

    iget-object v3, p2, Lcom/anthropic/claude/chat/bottomsheet/b9;->CF:Ljava/lang/Object;

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p2, Lcom/anthropic/claude/chat/bottomsheet/b9;->CH:Z

    const/4 v7, 0x1

    if-nez v0, :cond_2

    iget-object v0, p1, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$OfficeFile;->B:Lk26/bb;

    invoke-virtual {v0}, Lk26/bb;->getName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0}, Lk26/bb;->B39()Ljava/lang/Long;

    move-result-object v0

    iget-object v2, p0, Lcom/anthropic/claude/chat/bottomsheet/bb;->C:Ld98/bg6;

    iget-boolean v3, v2, Ld98/bg6;->H:Z

    invoke-static {v1, v0, v3}, Lh36/b;->BD(Ljava/lang/String;Ljava/lang/Long;Z)Lh34/hl;

    move-result-object v5

    if-eqz v5, :cond_3

    iget-boolean v0, p1, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$OfficeFile;->D:Z

    iget-object v1, p1, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$OfficeFile;->F:Ljava/lang/String;

    invoke-virtual {v2, v0, v1}, Ld98/bg6;->F(ZLjava/lang/String;)Le81/h3;

    move-result-object v1

    iget-object v2, p1, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$OfficeFile;->B:Lk26/bb;

    invoke-virtual {v5}, Lh34/hl;->D()J

    move-result-wide v3

    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    if-eqz v0, :cond_1

    if-eq v0, v7, :cond_0

    sget-object v5, Le81/hr;->CJ:Le81/hr;

    goto :goto_0

    :cond_0
    sget-object v5, Le81/hr;->CH:Le81/hr;

    goto :goto_0

    :cond_1
    sget-object v5, Le81/hr;->CG:Le81/hr;

    :goto_0
    iput-boolean v7, p2, Lcom/anthropic/claude/chat/bottomsheet/b9;->CH:Z

    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/bb;->P:Le81/jh;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v6, Le39/bc_;

    const/4 v8, 0x5

    invoke-direct {v6, v0, p2, v8}, Le39/bc_;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual/range {v0 .. v6}, Le81/jh;->G(Le81/h3;Lk26/bb;JLe81/hr;Le39/bc_;)Ljava/lang/Enum;

    move-result-object v3

    sget-object v0, Lp59/b;->CF:Lp59/b;

    if-ne v3, v0, :cond_2

    return-object v0

    :cond_2
    check-cast v3, Le81/hs;

    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    if-eqz v0, :cond_5

    if-eq v0, v7, :cond_4

    :cond_3
    sget-object v0, Le64/b6;->CG:Le64/b6;

    return-object v0

    :cond_4
    sget-object v0, Le64/b6;->CH:Le64/b6;

    return-object v0

    :cond_5
    sget-object v0, Le64/b6;->CF:Le64/b6;

    return-object v0
.end method
