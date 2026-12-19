.class public final Lcom/anthropic/claude/app/onboarding/m;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lp93/q;


# instance fields
.field public final synthetic CF:Lcom/anthropic/claude/app/onboarding/b;

.field public final synthetic CG:Lcom/anthropic/claude/app/onboarding/f;

.field public final synthetic CH:Ll08/j;


# direct methods
.method public constructor <init>(Lcom/anthropic/claude/app/onboarding/b;Lcom/anthropic/claude/app/onboarding/f;Ll08/j;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/app/onboarding/m;->CF:Lcom/anthropic/claude/app/onboarding/b;

    iput-object p2, p0, Lcom/anthropic/claude/app/onboarding/m;->CG:Lcom/anthropic/claude/app/onboarding/f;

    iput-object p3, p0, Lcom/anthropic/claude/app/onboarding/m;->CH:Ll08/j;

    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;Lp58/f;)Ljava/lang/Object;
    .locals 10

    check-cast p1, Lcom/anthropic/claude/app/onboarding/OnboardingPage;

    instance-of v0, p1, Lcom/anthropic/claude/app/onboarding/OnboardingPage$Subscription;

    if-eqz v0, :cond_a

    iget-object v0, p0, Lcom/anthropic/claude/app/onboarding/m;->CF:Lcom/anthropic/claude/app/onboarding/b;

    invoke-virtual {v0}, Lcom/anthropic/claude/app/onboarding/b;->B()Ljava/util/List;

    move-result-object v0

    invoke-static {v0}, Lp52/b2;->CF(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/anthropic/claude/app/onboarding/OnboardingPage;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-interface {v0}, Lcom/anthropic/claude/app/onboarding/OnboardingPage;->getId()Ljava/lang/String;

    move-result-object v1

    :cond_0
    const-string v4, "subscription"

    invoke-static {v1, v4}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_a

    iget-object v1, p0, Lcom/anthropic/claude/app/onboarding/m;->CG:Lcom/anthropic/claude/app/onboarding/f;

    iget-object v6, v1, Lg06/t;->CF:Lp90/b8;

    iget-object p0, p0, Lcom/anthropic/claude/app/onboarding/m;->CH:Ll08/j;

    iget-object v0, p0, Ll08/j;->CG:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ll51/b;

    iget-object v0, v0, Ll51/b;->D:Lj06/j;

    new-instance p0, Ljava/util/ArrayList;

    const/16 v2, 0xa

    invoke-static {v0, v2}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    move-result v2

    invoke-direct {p0, v2}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v0}, Lp52/h;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ll39/b;

    iget-object v0, v0, Ll39/b;->B:Ljava/lang/Object;

    check-cast v0, Lcom/anthropic/claude/app/onboarding/OnboardingPage;

    invoke-interface {v0}, Lcom/anthropic/claude/app/onboarding/OnboardingPage;->getId()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    new-instance p2, Ljava/util/ArrayList;

    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    move-result v5

    const/4 v3, 0x0

    :cond_2
    :goto_1
    if-ge v3, v5, :cond_3

    invoke-virtual {p0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    add-int/lit8 v3, v3, 0x1

    move-object v2, v0

    check-cast v2, Ljava/lang/String;

    invoke-static {v2, v4}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_2

    invoke-virtual {p2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_3
    invoke-static {p2}, Lp52/b2;->DZ(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v5

    iget-object v3, v1, Lcom/anthropic/claude/app/onboarding/f;->CG:Ld51/bk;

    iget-boolean v0, v1, Lcom/anthropic/claude/app/onboarding/f;->M0:Z

    const/4 v8, 0x0

    const/4 v9, 0x1

    if-eqz v0, :cond_4

    move-object v0, v5

    check-cast v0, Ljava/util/Collection;

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_4

    new-instance v0, Ld51/w;

    invoke-direct {v0, v5, v8}, Ld51/w;-><init>(Ljava/util/Set;B)V

    new-instance v2, Ld51/b9;

    invoke-direct {v2, v1, v0}, Ld51/b9;-><init>(Lcom/anthropic/claude/app/onboarding/f;Lp69/g;)V

    const/4 v0, 0x4

    invoke-static {v6, v8, v0, v2, v9}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    :cond_4
    iget-object v2, v1, Lcom/anthropic/claude/app/onboarding/f;->LT:Ld51/cz;

    if-eqz v2, :cond_a

    iget-object v0, v1, Lcom/anthropic/claude/app/onboarding/f;->LV:Ld51/d2;

    if-nez v0, :cond_a

    iget-boolean v0, v1, Lcom/anthropic/claude/app/onboarding/f;->LP:Z

    if-nez v0, :cond_a

    invoke-virtual {v3}, Ld51/bk;->G()Z

    move-result v0

    iget-object v4, v3, Ld51/bk;->B:Lg21/k;

    if-eqz v0, :cond_a

    sget-object v7, Ld51/bh;->C:Ld51/bh;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Ld51/bh;->T()Lg21/b1;

    move-result-object v0

    sget-object v3, Lq13/c5;->B:Lq13/c5;

    invoke-static {v4, v0, v3, v8}, Lg21/p;->Q(Lg21/r;Lg21/b1;Lq09/d;Lg59/z;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-static {v0}, Li13/t;->X(Ljava/lang/String;)Ld51/d2;

    move-result-object v3

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Ld51/bh;->T()Lg21/b1;

    move-result-object v0

    invoke-static {v4, v0}, Lg21/p;->P(Lg21/r;Lg21/b1;)Lg21/m;

    move-result-object v0

    if-eqz v0, :cond_5

    invoke-virtual {v0}, Lg21/m;->D()Z

    move-result v0

    if-eq v0, v9, :cond_6

    :cond_5
    invoke-virtual {v3}, Ld51/d2;->B()Z

    move-result v0

    if-eqz v0, :cond_a

    :cond_6
    iput-object v3, v1, Lcom/anthropic/claude/app/onboarding/f;->LV:Ld51/d2;

    iput-boolean v8, v1, Lcom/anthropic/claude/app/onboarding/f;->LZ:Z

    invoke-virtual {v3}, Ld51/d2;->B()Z

    move-result v0

    if-eqz v0, :cond_7

    iget-boolean v0, v1, Lcom/anthropic/claude/app/onboarding/f;->LX:Z

    const/4 v4, 0x1

    if-eqz v0, :cond_8

    :cond_7
    const/4 v4, 0x0

    :cond_8
    if-eqz v4, :cond_9

    invoke-virtual {v1, v9}, Lcom/anthropic/claude/app/onboarding/f;->PV(Z)V

    :cond_9
    new-instance v0, Ld51/b5;

    invoke-direct/range {v0 .. v5}, Ld51/b5;-><init>(Lcom/anthropic/claude/app/onboarding/f;Ld51/cz;Ld51/d2;ZLjava/util/Set;)V

    const/4 v2, 0x3

    invoke-static {v6, v8, v8, v0, v2}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    move-result-object v0

    iput-object v0, v1, Lcom/anthropic/claude/app/onboarding/f;->LW:Lp90/cx;

    :cond_a
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method
