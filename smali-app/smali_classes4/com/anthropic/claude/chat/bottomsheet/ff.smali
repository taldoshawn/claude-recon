.class public final Lcom/anthropic/claude/chat/bottomsheet/ff;
.super Lg51/f;
.source "SourceFile"

# interfaces
.implements Lp69/j;


# instance fields
.field public CH:Lh9/c6;

.field public CJ:Z

.field public final synthetic CK:Ld98/mm;

.field public final synthetic CL:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewProjectDocument;

.field public final synthetic CM:Lh9/c6;


# direct methods
.method public constructor <init>(Ld98/mm;Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewProjectDocument;Lh9/c6;)V
    .locals 2

    iput-object p1, p0, Lcom/anthropic/claude/chat/bottomsheet/ff;->CK:Ld98/mm;

    iput-object p2, p0, Lcom/anthropic/claude/chat/bottomsheet/ff;->CL:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewProjectDocument;

    iput-object p3, p0, Lcom/anthropic/claude/chat/bottomsheet/ff;->CM:Lh9/c6;

    const/4 v0, 0x2

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ff;->CJ:Z

    sget-object v5, Lp51/b2;->B:Lp51/b2;

    iget-object v4, p0, Lcom/anthropic/claude/chat/bottomsheet/ff;->CM:Lh9/c6;

    const/4 v7, 0x0

    if-eqz v0, :cond_0

    iget-object v6, p0, Lcom/anthropic/claude/chat/bottomsheet/ff;->CH:Lh9/c6;

    goto :goto_0

    :cond_0
    invoke-interface {v4}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lh36/bn;

    sget-object v1, Lh36/bk;->CH:Lh36/bk;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    return-object v5

    :cond_1
    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ff;->CL:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewProjectDocument;

    iget-object v3, v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewProjectDocument;->B:Ljava/lang/String;

    iget-object v6, v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewProjectDocument;->C:Ljava/lang/String;

    iput-object v4, p0, Lcom/anthropic/claude/chat/bottomsheet/ff;->CH:Lh9/c6;

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ff;->CJ:Z

    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ff;->CK:Ld98/mm;

    iget-object v1, v0, Ld98/mm;->KC:Le62/p;

    iget-object v0, v0, Ld98/mm;->CK:Lg66/bg;

    iget-object v0, v0, Lg66/bg;->F:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v2, Le62/n;

    invoke-direct {v2, v1, p0, v7}, Le62/n;-><init>(Le62/p;Lp58/f;B)V

    invoke-virtual {v1, v0, v3, v6, v2}, Le62/p;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Le62/n;)Ljava/lang/Object;

    move-result-object p1

    sget-object v0, Lp59/b;->CF:Lp59/b;

    move-object v6, v4

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    check-cast p1, Ld27/g;

    if-eqz p1, :cond_6

    instance-of v0, p1, Ld27/f;

    if-eqz v0, :cond_3

    new-instance v3, Lh36/bm;

    check-cast p1, Ld27/f;

    iget-object v0, p1, Ld27/f;->CG:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    invoke-direct {v3, v0}, Lh36/bm;-><init>(Ljava/lang/String;)V

    goto :goto_1

    :cond_3
    check-cast p1, Ld27/d;

    invoke-static {p1}, Ld27/n;->S(Ld27/d;)Z

    move-result v0

    if-nez v0, :cond_5

    invoke-static {p1}, Ld27/n;->N(Ld27/d;)Z

    move-result v0

    if-nez v0, :cond_5

    invoke-static {p1}, Ld27/n;->P(Ld27/d;)Z

    move-result v0

    if-nez v0, :cond_5

    invoke-static {p1}, Ld27/n;->K(Ld27/d;)Z

    move-result v0

    if-eqz v0, :cond_4

    new-instance v3, Lh36/bl;

    invoke-static {p1}, Ld27/n;->G(Ld27/d;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v3, v0}, Lh36/bl;-><init>(Ljava/lang/String;)V

    goto :goto_1

    :cond_4
    new-instance v3, Lh36/bj;

    new-instance v0, Ld98/ds6;

    const/16 v1, 0x15

    invoke-direct {v0, v4, v1}, Ld98/ds6;-><init>(Lh9/c6;B)V

    invoke-direct {v3, v0}, Lh36/bj;-><init>(Lp69/b;)V

    goto :goto_1

    :cond_5
    new-instance v3, Lh36/bl;

    invoke-direct {v3, v7}, Lh36/bl;-><init>(Ljava/lang/String;)V

    :goto_1
    invoke-interface {v6, v3}, Lh9/c6;->setValue(Ljava/lang/Object;)V

    return-object v5

    :cond_6
    invoke-static {}, Lo80/k;->X()V

    return-object v7
.end method
