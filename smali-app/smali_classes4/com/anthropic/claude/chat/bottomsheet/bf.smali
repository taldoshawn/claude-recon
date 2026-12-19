.class public final Lcom/anthropic/claude/chat/bottomsheet/bf;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Le64/b3;


# instance fields
.field public final synthetic B:Lcom/anthropic/claude/chat/bottomsheet/ds;

.field public final synthetic C:Ld98/bg6;

.field public final synthetic D:Lh35/c3;

.field public final synthetic F:Lp69/b;

.field public final synthetic G:Lk51/bk;

.field public final synthetic H:Lh9/c6;

.field public final synthetic J:Le81/jh;

.field public final synthetic K:Ld98/bb2;

.field public final synthetic L:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination;

.field public final synthetic M:Lp69/g;


# direct methods
.method public constructor <init>(Lcom/anthropic/claude/chat/bottomsheet/ds;Ld98/bg6;Lh35/c3;Lp69/b;Lk51/bk;Lh9/c6;Le81/jh;Ld98/bb2;Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination;Lp69/g;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/chat/bottomsheet/bf;->B:Lcom/anthropic/claude/chat/bottomsheet/ds;

    iput-object p2, p0, Lcom/anthropic/claude/chat/bottomsheet/bf;->C:Ld98/bg6;

    iput-object p3, p0, Lcom/anthropic/claude/chat/bottomsheet/bf;->D:Lh35/c3;

    iput-object p4, p0, Lcom/anthropic/claude/chat/bottomsheet/bf;->F:Lp69/b;

    iput-object p5, p0, Lcom/anthropic/claude/chat/bottomsheet/bf;->G:Lk51/bk;

    iput-object p6, p0, Lcom/anthropic/claude/chat/bottomsheet/bf;->H:Lh9/c6;

    iput-object p7, p0, Lcom/anthropic/claude/chat/bottomsheet/bf;->J:Le81/jh;

    iput-object p8, p0, Lcom/anthropic/claude/chat/bottomsheet/bf;->K:Ld98/bb2;

    iput-object p9, p0, Lcom/anthropic/claude/chat/bottomsheet/bf;->L:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination;

    iput-object p10, p0, Lcom/anthropic/claude/chat/bottomsheet/bf;->M:Lp69/g;

    return-void
.end method


# virtual methods
.method public final B(Ljava/lang/Object;Lp58/f;)Ljava/lang/Enum;
    .locals 1

    check-cast p1, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$TextFile;

    new-instance v0, Lcom/anthropic/claude/chat/bottomsheet/bd;

    invoke-direct {v0, p0, p2}, Lcom/anthropic/claude/chat/bottomsheet/bd;-><init>(Lcom/anthropic/claude/chat/bottomsheet/bf;Lp58/f;)V

    invoke-virtual {p0, p1, v0}, Lcom/anthropic/claude/chat/bottomsheet/bf;->J(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$TextFile;Lcom/anthropic/claude/chat/bottomsheet/bd;)Ljava/lang/Enum;

    move-result-object v0

    return-object v0
.end method

.method public final C()Ld73/h;
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/chat/bottomsheet/bf;->B:Lcom/anthropic/claude/chat/bottomsheet/ds;

    invoke-virtual {p0}, Lcom/anthropic/claude/chat/bottomsheet/dq;->B()Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$OpenFile;

    move-result-object v0

    check-cast v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$TextFile;

    iget-object v0, v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$TextFile;->F:Ld73/h;

    return-object v0
.end method

.method public final D(Ld98/br7;)Z
    .locals 3

    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/bf;->B:Lcom/anthropic/claude/chat/bottomsheet/ds;

    invoke-virtual {v0}, Lcom/anthropic/claude/chat/bottomsheet/dq;->F()Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$OpenFile;

    move-result-object v1

    check-cast v1, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$TextFile;

    iget-object v2, v1, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$TextFile;->F:Ld73/h;

    if-eqz v2, :cond_1

    invoke-virtual {v0}, Lcom/anthropic/claude/chat/bottomsheet/dq;->F()Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$OpenFile;

    move-result-object v0

    check-cast v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$TextFile;

    iget-object p0, p0, Lcom/anthropic/claude/chat/bottomsheet/bf;->C:Ld98/bg6;

    invoke-static {p0, v0, p1}, Ld98/dm;->W(Ld98/bg6;Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$TextFile;Ld98/br7;)Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$TextFile;

    move-result-object p1

    const/4 v1, 0x0

    if-eqz p1, :cond_0

    iget-object v0, p1, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$TextFile;->F:Ld73/h;

    if-eqz v0, :cond_0

    invoke-static {v2, v0}, Ld74/x;->BD(Ld73/h;Ld73/h;)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    :cond_0
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v1, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    return v0

    :cond_1
    const/4 v0, 0x0

    return v0
.end method

.method public final F()Z
    .locals 2

    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/bf;->H:Lh9/c6;

    invoke-interface {v0}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    const/4 v1, 0x1

    if-nez v0, :cond_2

    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/bf;->D:Lh35/c3;

    invoke-virtual {v0}, Lh35/c3;->C()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/bf;->F:Lp69/b;

    invoke-interface {v0}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_2

    :cond_0
    iget-object p0, p0, Lcom/anthropic/claude/chat/bottomsheet/bf;->G:Lk51/bk;

    if-eqz p0, :cond_1

    invoke-virtual {p0}, Lk51/bk;->B()Z

    move-result v0

    if-eq v0, v1, :cond_2

    :cond_1
    const/4 v0, 0x0

    return v0

    :cond_2
    return v1
.end method

.method public final G(Ld98/br7;)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/bf;->B:Lcom/anthropic/claude/chat/bottomsheet/ds;

    invoke-virtual {v0}, Lcom/anthropic/claude/chat/bottomsheet/dq;->F()Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$OpenFile;

    move-result-object v0

    check-cast v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$TextFile;

    iget-object p0, p0, Lcom/anthropic/claude/chat/bottomsheet/bf;->C:Ld98/bg6;

    invoke-static {p0, v0, p1}, Ld98/dm;->W(Ld98/bg6;Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$TextFile;Ld98/br7;)Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$TextFile;

    move-result-object v0

    return-object v0
.end method

.method public final H(Ljava/lang/Object;)Z
    .locals 5

    check-cast p1, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$TextFile;

    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/bf;->K:Ld98/bb2;

    invoke-virtual {v0}, Ld98/bb2;->L()Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination;

    move-result-object v0

    instance-of v1, v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$TextFile;

    if-eqz v1, :cond_0

    check-cast v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$TextFile;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    iget-object v4, p0, Lcom/anthropic/claude/chat/bottomsheet/bf;->L:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination;

    invoke-static {v0, v4}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    const/4 v0, 0x0

    return v0

    :cond_1
    iget-object v2, p0, Lcom/anthropic/claude/chat/bottomsheet/bf;->B:Lcom/anthropic/claude/chat/bottomsheet/ds;

    invoke-virtual {v2}, Lcom/anthropic/claude/chat/bottomsheet/dq;->F()Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$OpenFile;

    move-result-object v0

    check-cast v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$TextFile;

    iget-object v0, v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$TextFile;->B:Lk26/bb;

    iget-object v3, v0, Lk26/bb;->B:Ljava/lang/String;

    iget-object v0, v2, Lcom/anthropic/claude/chat/bottomsheet/dq;->CH:Lp69/g;

    invoke-interface {v0, p1}, Lp69/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, v2, Lcom/anthropic/claude/chat/bottomsheet/dq;->CJ:Lh9/cj;

    invoke-virtual {v0, p1}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    iget-object v0, v2, Lcom/anthropic/claude/chat/bottomsheet/dq;->CK:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v0, v2, Lcom/anthropic/claude/chat/bottomsheet/dq;->CL:Lh9/cj;

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v0, v1}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    if-eqz v3, :cond_3

    check-cast v4, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$TextFile;

    iget-object v0, v4, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$TextFile;->B:Lk26/bb;

    iget-object v0, v0, Lk26/bb;->B:Ljava/lang/String;

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    invoke-virtual {v3, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    :cond_2
    if-nez v1, :cond_3

    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/bf;->J:Le81/jh;

    iget-object v0, v0, Le81/jh;->D:Le81/jg;

    iget-object v0, v0, Le81/jg;->B:Lf75/q;

    new-instance v1, Lk32/cp;

    invoke-direct {v1, v3}, Lk32/cp;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Lf75/q;->BS(Ljava/lang/Object;)V

    :cond_3
    iget-object v0, p1, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$TextFile;->B:Lk26/bb;

    iget-object v0, v0, Lk26/bb;->C:Ljava/lang/String;

    iget-object p0, p0, Lcom/anthropic/claude/chat/bottomsheet/bf;->M:Lp69/g;

    invoke-interface {p0, v0}, Lp69/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v0, 0x1

    return v0
.end method

.method public final J(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$TextFile;Lcom/anthropic/claude/chat/bottomsheet/bd;)Ljava/lang/Enum;
    .locals 5

    iget-object v3, p2, Lcom/anthropic/claude/chat/bottomsheet/bd;->CF:Ljava/lang/Object;

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p2, Lcom/anthropic/claude/chat/bottomsheet/bd;->CH:Z

    const/4 v4, 0x0

    if-nez v0, :cond_0

    invoke-virtual {p1}, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$TextFile;->VZ()Z

    move-result v0

    invoke-virtual {p1}, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$TextFile;->HX()Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, Lcom/anthropic/claude/chat/bottomsheet/bf;->C:Ld98/bg6;

    invoke-virtual {v2, v0, v1}, Ld98/bg6;->F(ZLjava/lang/String;)Le81/h3;

    move-result-object v3

    iget-object p1, p1, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$TextFile;->B:Lk26/bb;

    const/4 v0, 0x1

    iput-boolean v0, p2, Lcom/anthropic/claude/chat/bottomsheet/bd;->CH:Z

    iget-object p0, p0, Lcom/anthropic/claude/chat/bottomsheet/bf;->J:Le81/jh;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, Ld38/gr;

    const/4 v1, 0x6

    invoke-direct {v0, p0, p2, v1}, Ld38/gr;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {p0, v3, p1, v4, v0}, Le81/jh;->D(Le81/h5;Lk26/bb;ZLd38/gr;)Ljava/lang/Object;

    move-result-object v3

    sget-object v0, Lp59/b;->CF:Lp59/b;

    if-ne v3, v0, :cond_0

    return-object v0

    :cond_0
    check-cast v3, Le81/b2;

    instance-of v0, v3, Le81/t;

    if-eqz v0, :cond_1

    sget-object v0, Le64/b6;->CF:Le64/b6;

    return-object v0

    :cond_1
    instance-of v0, v3, Le81/w;

    if-nez v0, :cond_3

    sget-object v0, Le81/z;->CH:Le81/z;

    invoke-static {v3, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    sget-object v0, Le81/b0;->CH:Le81/b0;

    invoke-static {v3, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    sget-object v0, Le81/v;->CH:Le81/v;

    invoke-static {v3, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    sget-object v0, Le81/x;->CH:Le81/x;

    invoke-static {v3, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    invoke-static {}, Lo80/k;->X()V

    return-object v4

    :cond_2
    sget-object v0, Le64/b6;->CG:Le64/b6;

    return-object v0

    :cond_3
    sget-object v0, Le64/b6;->CH:Le64/b6;

    return-object v0
.end method
