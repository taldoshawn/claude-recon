.class public abstract Lcom/anthropic/claude/chat/bottomsheet/dq;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ll55/c;


# instance fields
.field public final CF:Lg51/n;

.field public final CG:Ljava/lang/String;

.field public final CH:Lp69/g;

.field public final CJ:Lh9/cj;

.field public final CK:Ljava/util/ArrayList;

.field public final CL:Lh9/cj;

.field public final CM:Lh9/cj;

.field public final CN:Lh9/cj;


# direct methods
.method public constructor <init>(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$OpenFile;Lg51/n;Ljava/lang/String;Lp69/g;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lcom/anthropic/claude/chat/bottomsheet/dq;->CF:Lg51/n;

    iput-object p3, p0, Lcom/anthropic/claude/chat/bottomsheet/dq;->CG:Ljava/lang/String;

    iput-object p4, p0, Lcom/anthropic/claude/chat/bottomsheet/dq;->CH:Lp69/g;

    invoke-static {p1}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/dq;->CJ:Lh9/cj;

    const/4 v0, 0x1

    new-array v0, v0, [Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$OpenFile;

    const/4 v1, 0x0

    aput-object p1, v0, v1

    invoke-static {v0}, Lp52/v;->X([Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/dq;->CK:Ljava/util/ArrayList;

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v0}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/dq;->CL:Lh9/cj;

    invoke-static {v1}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/dq;->CM:Lh9/cj;

    invoke-static {p1}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/dq;->CN:Lh9/cj;

    return-void
.end method


# virtual methods
.method public final B()Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$OpenFile;
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/chat/bottomsheet/dq;->CN:Lh9/cj;

    invoke-virtual {p0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$OpenFile;

    return-object v0
.end method

.method public final C()Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$OpenFile;
    .locals 1

    invoke-virtual {p0}, Lcom/anthropic/claude/chat/bottomsheet/dq;->F()Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$OpenFile;

    move-result-object v0

    return-object v0
.end method

.method public final D()Z
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/chat/bottomsheet/dq;->CL:Lh9/cj;

    invoke-virtual {p0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0
.end method

.method public final F()Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$OpenFile;
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/chat/bottomsheet/dq;->CJ:Lh9/cj;

    invoke-virtual {p0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$OpenFile;

    return-object v0
.end method

.method public final G()Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$OpenFile;
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/chat/bottomsheet/dq;->CM:Lh9/cj;

    invoke-virtual {p0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$OpenFile;

    return-object v0
.end method

.method public final H(Lk26/bb;)V
    .locals 5

    iget-object v2, p0, Lcom/anthropic/claude/chat/bottomsheet/dq;->CK:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v0

    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->listIterator(I)Ljava/util/ListIterator;

    move-result-object v3

    :cond_0
    invoke-interface {v3}, Ljava/util/ListIterator;->hasPrevious()Z

    move-result v0

    const/4 v1, -0x1

    if-eqz v0, :cond_1

    invoke-interface {v3}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$OpenFile;

    invoke-interface {v0}, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$OpenFile;->BW()Lk26/bb;

    move-result-object v0

    invoke-static {v0, p1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {v3}, Ljava/util/ListIterator;->nextIndex()I

    move-result v1

    :cond_1
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    if-gez v1, :cond_2

    const/4 v0, 0x0

    :cond_2
    if-eqz v0, :cond_3

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v3

    goto :goto_0

    :cond_3
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v0

    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->listIterator(I)Ljava/util/ListIterator;

    move-result-object v4

    :cond_4
    invoke-interface {v4}, Ljava/util/ListIterator;->hasPrevious()Z

    move-result v0

    const/4 v3, -0x1

    if-eqz v0, :cond_5

    invoke-interface {v4}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$OpenFile;

    invoke-interface {v0}, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$OpenFile;->BW()Lk26/bb;

    move-result-object v0

    invoke-virtual {v0, p1}, Lk26/bb;->B40(Lk26/bb;)Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-interface {v4}, Ljava/util/ListIterator;->nextIndex()I

    move-result v3

    :cond_5
    :goto_0
    if-gez v3, :cond_6

    return-void

    :cond_6
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$OpenFile;

    iget-object p0, p0, Lcom/anthropic/claude/chat/bottomsheet/dq;->CN:Lh9/cj;

    invoke-virtual {p0, v0}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    const/4 v0, 0x0

    invoke-virtual {v2, v0, v3}, Ljava/util/ArrayList;->subList(II)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->clear()V

    return-void
.end method

.method public final J(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$OpenFile;Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$OpenFile;)V
    .locals 2

    invoke-interface {p1}, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$OpenFile;->BW()Lk26/bb;

    move-result-object v0

    invoke-virtual {p0}, Lcom/anthropic/claude/chat/bottomsheet/dq;->F()Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$OpenFile;

    move-result-object v1

    invoke-interface {v1}, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$OpenFile;->BW()Lk26/bb;

    move-result-object v1

    invoke-virtual {v0, v1}, Lk26/bb;->B40(Lk26/bb;)Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/dq;->CH:Lp69/g;

    invoke-interface {v0, p1}, Lp69/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/dq;->CJ:Lh9/cj;

    invoke-virtual {v0, p1}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/dq;->CK:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_0
    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/dq;->CL:Lh9/cj;

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {v0, v1}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    invoke-interface {p1}, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$OpenFile;->BW()Lk26/bb;

    move-result-object v0

    invoke-interface {p2}, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$OpenFile;->BW()Lk26/bb;

    move-result-object p2

    invoke-virtual {v0, p2}, Lk26/bb;->B40(Lk26/bb;)Z

    move-result v0

    if-nez v0, :cond_1

    iget-object p0, p0, Lcom/anthropic/claude/chat/bottomsheet/dq;->CM:Lh9/cj;

    invoke-virtual {p0, p1}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    :cond_1
    return-void
.end method
