.class public final Lcom/anthropic/claude/project/knowledge/f;
.super Lg51/f;
.source "SourceFile"

# interfaces
.implements Lp69/j;


# instance fields
.field public CH:B

.field public final synthetic CJ:Ll08/j;

.field public final synthetic CK:Lcom/anthropic/claude/project/knowledge/ProjectKnowledgePreviewDestination$Preview;

.field public final synthetic CL:Li88/ck;

.field public final synthetic CM:Ljava/lang/String;

.field public final synthetic CN:Lp69/g;

.field public final synthetic CP:Lp92/p;

.field public final synthetic JX:Lh9/c6;

.field public final synthetic JZ:Lh9/c6;


# direct methods
.method public constructor <init>(Ll08/j;Lcom/anthropic/claude/project/knowledge/ProjectKnowledgePreviewDestination$Preview;Li88/ck;Ljava/lang/String;Lp69/g;Lp92/p;Lh9/c6;Lh9/c6;)V
    .locals 2

    iput-object p1, p0, Lcom/anthropic/claude/project/knowledge/f;->CJ:Ll08/j;

    iput-object p2, p0, Lcom/anthropic/claude/project/knowledge/f;->CK:Lcom/anthropic/claude/project/knowledge/ProjectKnowledgePreviewDestination$Preview;

    iput-object p3, p0, Lcom/anthropic/claude/project/knowledge/f;->CL:Li88/ck;

    iput-object p4, p0, Lcom/anthropic/claude/project/knowledge/f;->CM:Ljava/lang/String;

    iput-object p5, p0, Lcom/anthropic/claude/project/knowledge/f;->CN:Lp69/g;

    iput-object p6, p0, Lcom/anthropic/claude/project/knowledge/f;->CP:Lp92/p;

    iput-object p7, p0, Lcom/anthropic/claude/project/knowledge/f;->JX:Lh9/c6;

    iput-object p8, p0, Lcom/anthropic/claude/project/knowledge/f;->JZ:Lh9/c6;

    const/4 v0, 0x2

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-byte v7, p0, Lcom/anthropic/claude/project/knowledge/f;->CH:B

    sget-object v8, Lp51/b2;->B:Lp51/b2;

    iget-object v9, p0, Lcom/anthropic/claude/project/knowledge/f;->CN:Lp69/g;

    iget-object v10, p0, Lcom/anthropic/claude/project/knowledge/f;->JZ:Lh9/c6;

    iget-object v11, p0, Lcom/anthropic/claude/project/knowledge/f;->CJ:Ll08/j;

    iget-object v4, p0, Lcom/anthropic/claude/project/knowledge/f;->CM:Ljava/lang/String;

    iget-object v3, p0, Lcom/anthropic/claude/project/knowledge/f;->CL:Li88/ck;

    iget-object v5, p0, Lcom/anthropic/claude/project/knowledge/f;->CK:Lcom/anthropic/claude/project/knowledge/ProjectKnowledgePreviewDestination$Preview;

    sget-object v6, Lp59/b;->CF:Lp59/b;

    const/4 v2, 0x0

    const/4 v12, 0x2

    const/4 v13, 0x1

    if-eqz v7, :cond_0

    if-eq v7, v13, :cond_2

    goto :goto_0

    :cond_0
    iget-object v7, p0, Lcom/anthropic/claude/project/knowledge/f;->JX:Lh9/c6;

    invoke-interface {v7}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_1

    new-array v0, v12, [Lcom/anthropic/claude/project/knowledge/ProjectKnowledgePreviewDestination;

    sget-object v1, Lcom/anthropic/claude/project/knowledge/ProjectKnowledgePreviewDestination$Dismissed;->INSTANCE:Lcom/anthropic/claude/project/knowledge/ProjectKnowledgePreviewDestination$Dismissed;

    aput-object v1, v0, v2

    aput-object v5, v0, v13

    new-instance v1, Lf93/b;

    const/16 p1, 0xd

    invoke-direct {v1, v0, p1}, Lf93/b;-><init>([Ljava/lang/Object;B)V

    new-instance v0, Li79/k;

    invoke-direct {v0, v2}, Li79/k;-><init>(B)V

    invoke-virtual {v11, v0, v1}, Ll08/j;->H(Lp69/j;Lp69/g;)V

    :cond_1
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-interface {v7, v0}, Lh9/c6;->setValue(Ljava/lang/Object;)V

    invoke-interface {v10}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_4

    iput-byte v13, p0, Lcom/anthropic/claude/project/knowledge/f;->CH:B

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, Li67/r;

    invoke-direct {v0, v3, v2, v4}, Li67/r;-><init>(Li88/ck;ZLjava/lang/String;)V

    invoke-static {v0, p0}, Lp90/b9;->T(Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object p1

    if-eq p1, v6, :cond_5

    :cond_2
    if-eqz p1, :cond_4

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-interface {v9, v0}, Lp69/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object p0, p0, Lcom/anthropic/claude/project/knowledge/f;->CP:Lp92/p;

    if-eqz p0, :cond_3

    new-instance v0, Lk42/r;

    const/4 v1, 0x3

    invoke-direct {v0, v1, v2, v2}, Lk42/r;-><init>(IZZ)V

    invoke-interface {p0, v0}, Lp92/b2;->G(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_3
    return-object v8

    :cond_4
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-interface {v10, v0}, Lh9/c6;->setValue(Ljava/lang/Object;)V

    new-instance v0, Li75/d;

    const/16 v1, 0xa

    invoke-direct {v0, v11, v1}, Li75/d;-><init>(Ll08/j;B)V

    invoke-static {v0}, Lh9/j;->BX(Lp69/b;)Lp93/cg;

    move-result-object v0

    new-instance v1, Lcom/anthropic/claude/project/knowledge/d;

    invoke-direct {v1, v12, v2}, Lp60/l;-><init>(ILp58/f;)V

    iput-byte v12, p0, Lcom/anthropic/claude/project/knowledge/f;->CH:B

    invoke-static {v0, v1, p0}, Lp93/v;->B7(Lp93/p;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object p0

    if-ne p0, v6, :cond_6

    :cond_5
    return-object v6

    :cond_6
    :goto_0
    invoke-virtual {v3, v4}, Li88/ck;->X(Ljava/lang/String;)Ljava/util/List;

    move-result-object v0

    sget-object p0, Lp52/b9;->CF:Lp52/b9;

    if-nez v0, :cond_7

    move-object v0, p0

    :cond_7
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    const/4 v2, 0x1

    if-nez v1, :cond_9

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :cond_8
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_9

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Li88/bn;

    iget-object v0, v0, Li88/bn;->C:Lc84/cq;

    invoke-interface {v0}, Lc84/cq;->MB()Ljava/lang/String;

    move-result-object v0

    iget-object v1, v5, Lcom/anthropic/claude/project/knowledge/ProjectKnowledgePreviewDestination$Preview;->B:Ljava/lang/String;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_8

    goto :goto_1

    :cond_9
    invoke-virtual {v3, v4}, Li88/ck;->M(Ljava/lang/String;)Ljava/util/List;

    move-result-object v0

    if-eqz v0, :cond_a

    move-object p0, v0

    :cond_a
    invoke-interface {p0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_c

    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_b
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_c

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ld21/b0;

    iget-object v0, v0, Ld21/b0;->B:Ljava/lang/String;

    iget-object v1, v5, Lcom/anthropic/claude/project/knowledge/ProjectKnowledgePreviewDestination$Preview;->B:Ljava/lang/String;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_b

    goto :goto_1

    :cond_c
    const/4 v2, 0x0

    :goto_1
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-interface {v9, v0}, Lp69/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-object v8
.end method
