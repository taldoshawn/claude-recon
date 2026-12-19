.class public final Lcom/anthropic/claude/app/onboarding/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ll55/c;


# static fields
.field public static final K5:Ljava/util/Set;

.field public static final K6:Ljava/util/Set;


# instance fields
.field public final CF:Ld51/bl;

.field public final CG:Ld51/d3;

.field public final CH:Lb70/b4;

.field public final CJ:Ld51/t;

.field public final CK:Lb70/b5;

.field public final CL:Ld51/s;

.field public final CM:Ld51/s;

.field public final CN:Ld51/s;

.field public final CP:Ld51/s;

.field public final JX:Z

.field public final JZ:Lb72/g;

.field public final K0:Ld51/s;

.field public final K1:Ld51/s;

.field public final K2:Ld37/g7;

.field public final K3:Lp51/p;

.field public final K4:Lp51/p;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    const-string v0, "permission"

    const-string v1, "grove"

    filled-new-array {v0, v1}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lp52/t;->D9([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v0

    sput-object v0, Lcom/anthropic/claude/app/onboarding/b;->K5:Ljava/util/Set;

    const-string v0, "name"

    const-string v1, "age"

    const-string v2, "intro"

    filled-new-array {v2, v0, v1}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lp52/t;->D9([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v0

    sput-object v0, Lcom/anthropic/claude/app/onboarding/b;->K6:Ljava/util/Set;

    return-void
.end method

.method public constructor <init>(Ld51/n;Ld51/bl;Ld51/d3;Lb70/b4;Ld51/t;Lb70/b5;Ld51/s;Ld51/s;Ld51/s;Ld51/s;Lb70/b4;ZLb72/g;Ld51/s;Ld51/s;Ld37/g7;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lcom/anthropic/claude/app/onboarding/b;->CF:Ld51/bl;

    iput-object p3, p0, Lcom/anthropic/claude/app/onboarding/b;->CG:Ld51/d3;

    iput-object p4, p0, Lcom/anthropic/claude/app/onboarding/b;->CH:Lb70/b4;

    iput-object p5, p0, Lcom/anthropic/claude/app/onboarding/b;->CJ:Ld51/t;

    iput-object p6, p0, Lcom/anthropic/claude/app/onboarding/b;->CK:Lb70/b5;

    iput-object p7, p0, Lcom/anthropic/claude/app/onboarding/b;->CL:Ld51/s;

    iput-object p8, p0, Lcom/anthropic/claude/app/onboarding/b;->CM:Ld51/s;

    iput-object p9, p0, Lcom/anthropic/claude/app/onboarding/b;->CN:Ld51/s;

    iput-object p10, p0, Lcom/anthropic/claude/app/onboarding/b;->CP:Ld51/s;

    iput-boolean p12, p0, Lcom/anthropic/claude/app/onboarding/b;->JX:Z

    iput-object p13, p0, Lcom/anthropic/claude/app/onboarding/b;->JZ:Lb72/g;

    iput-object p14, p0, Lcom/anthropic/claude/app/onboarding/b;->K0:Ld51/s;

    iput-object p15, p0, Lcom/anthropic/claude/app/onboarding/b;->K1:Ld51/s;

    move-object/from16 p2, p16

    iput-object p2, p0, Lcom/anthropic/claude/app/onboarding/b;->K2:Ld37/g7;

    new-instance p2, Ld50/bq;

    const/4 p3, 0x1

    invoke-direct {p2, p0, p1, p3}, Ld50/bq;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {p2}, Lp51/j;->D(Lp69/b;)Lp51/p;

    move-result-object p1

    iput-object p1, p0, Lcom/anthropic/claude/app/onboarding/b;->K3:Lp51/p;

    new-instance p1, Lb72/h;

    const/16 p2, 0x1b

    invoke-direct {p1, p0, p2}, Lb72/h;-><init>(Ljava/lang/Object;B)V

    invoke-static {p1}, Lp51/j;->D(Lp69/b;)Lp51/p;

    move-result-object p1

    iput-object p1, p0, Lcom/anthropic/claude/app/onboarding/b;->K4:Lp51/p;

    if-nez p12, :cond_0

    invoke-virtual {p0}, Lcom/anthropic/claude/app/onboarding/b;->B()Ljava/util/List;

    move-result-object p0

    sget-object p1, Lcom/anthropic/claude/app/onboarding/OnboardingPage$JoinTeam;->INSTANCE:Lcom/anthropic/claude/app/onboarding/OnboardingPage$JoinTeam;

    invoke-interface {p0, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_0

    invoke-virtual {p11}, Lb70/b4;->invoke()Ljava/lang/Object;

    :cond_0
    return-void
.end method


# virtual methods
.method public final B()Ljava/util/List;
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/app/onboarding/b;->K4:Lp51/p;

    invoke-virtual {p0}, Lp51/p;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    return-object v0
.end method

.method public final C(Ljava/util/ArrayList;)Lcom/anthropic/claude/app/onboarding/OnboardingPage;
    .locals 6

    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result v5

    const/4 v3, 0x0

    :cond_0
    const/4 v2, 0x0

    if-ge v3, v5, :cond_2

    invoke-virtual {p1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    add-int/lit8 v3, v3, 0x1

    move-object v4, v2

    check-cast v4, Lcom/anthropic/claude/app/onboarding/OnboardingPage;

    sget-object v0, Lcom/anthropic/claude/app/onboarding/OnboardingPage$Phone;->INSTANCE:Lcom/anthropic/claude/app/onboarding/OnboardingPage$Phone;

    invoke-static {v4, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/anthropic/claude/app/onboarding/b;->CF:Ld51/bl;

    iget-boolean v1, v0, Ld51/bl;->M:Z

    if-eqz v1, :cond_1

    iget-object v0, v0, Ld51/bl;->T:Ljava/lang/Object;

    check-cast v0, Lg66/bg;

    invoke-virtual {v0}, Lg66/bg;->F()Z

    move-result v0

    if-eqz v0, :cond_0

    :cond_1
    sget-object v0, Lcom/anthropic/claude/app/onboarding/OnboardingPage$JoinTeam;->INSTANCE:Lcom/anthropic/claude/app/onboarding/OnboardingPage$JoinTeam;

    invoke-static {v4, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-virtual {p0}, Lcom/anthropic/claude/app/onboarding/b;->D()Z

    move-result v0

    if-eqz v0, :cond_0

    :cond_2
    check-cast v2, Lcom/anthropic/claude/app/onboarding/OnboardingPage;

    if-nez v2, :cond_3

    invoke-static {p1}, Lp52/b2;->C3(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/anthropic/claude/app/onboarding/OnboardingPage;

    return-object v0

    :cond_3
    return-object v2
.end method

.method public final D()Z
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/app/onboarding/b;->CN:Ld51/s;

    invoke-virtual {v0}, Ld51/s;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object p0, p0, Lcom/anthropic/claude/app/onboarding/b;->JZ:Lb72/g;

    invoke-virtual {p0}, Lb72/g;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final F(Lcom/anthropic/claude/app/onboarding/OnboardingPage;Ljava/util/List;)Ljava/util/ArrayList;
    .locals 8

    invoke-virtual {p0}, Lcom/anthropic/claude/app/onboarding/b;->B()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v3

    const/4 v2, 0x0

    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/anthropic/claude/app/onboarding/OnboardingPage;

    invoke-interface {v0}, Lcom/anthropic/claude/app/onboarding/OnboardingPage;->getId()Ljava/lang/String;

    move-result-object v0

    invoke-interface {p1}, Lcom/anthropic/claude/app/onboarding/OnboardingPage;->getId()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_0
    const/4 v2, -0x1

    :cond_1
    sget-object v3, Lcom/anthropic/claude/app/onboarding/OnboardingPage$Grove;->INSTANCE:Lcom/anthropic/claude/app/onboarding/OnboardingPage$Grove;

    iget-object v0, p0, Lcom/anthropic/claude/app/onboarding/b;->CM:Ld51/s;

    invoke-virtual {v0}, Ld51/s;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_2

    const/4 v3, 0x0

    :cond_2
    iget-object v0, p0, Lcom/anthropic/claude/app/onboarding/b;->CP:Ld51/s;

    invoke-virtual {v0}, Ld51/s;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_3

    sget-object v0, Lcom/anthropic/claude/app/onboarding/OnboardingPage$JoinTeam;->INSTANCE:Lcom/anthropic/claude/app/onboarding/OnboardingPage$JoinTeam;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v0, "join_team"

    invoke-interface {p2, v0}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v0

    const/4 v5, 0x1

    if-nez v0, :cond_4

    :cond_3
    const/4 v5, 0x0

    :cond_4
    const/4 v0, -0x1

    if-eq v2, v0, :cond_8

    invoke-virtual {p0}, Lcom/anthropic/claude/app/onboarding/b;->B()Ljava/util/List;

    move-result-object p0

    add-int/lit8 v0, v2, 0x1

    invoke-static {p0, v0}, Lp52/b2;->BT(Ljava/lang/Iterable;I)Ljava/util/List;

    move-result-object v0

    new-instance p0, Ljava/util/ArrayList;

    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_5
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_7

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    move-object v0, v2

    check-cast v0, Lcom/anthropic/claude/app/onboarding/OnboardingPage;

    invoke-virtual {v0, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    if-eqz v5, :cond_6

    instance-of v0, v0, Lcom/anthropic/claude/app/onboarding/OnboardingPage$Subscription;

    if-nez v0, :cond_5

    :cond_6
    invoke-virtual {p0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_7
    return-object p0

    :cond_8
    invoke-virtual {p0}, Lcom/anthropic/claude/app/onboarding/b;->B()Ljava/util/List;

    move-result-object v0

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v6

    const/4 v2, 0x0

    :cond_9
    :goto_2
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_b

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    if-eqz v2, :cond_a

    invoke-virtual {p1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_a
    move-object v0, v4

    check-cast v0, Lcom/anthropic/claude/app/onboarding/OnboardingPage;

    sget-object v1, Lcom/anthropic/claude/app/onboarding/OnboardingPage$JoinTeam;->INSTANCE:Lcom/anthropic/claude/app/onboarding/OnboardingPage$JoinTeam;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_9

    invoke-virtual {p1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    const/4 v2, 0x1

    goto :goto_2

    :cond_b
    const/4 v0, 0x1

    invoke-static {p1, v0}, Lp52/b2;->BT(Ljava/lang/Iterable;I)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    const/4 v7, 0x1

    if-nez v1, :cond_d

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_c
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_d

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/anthropic/claude/app/onboarding/OnboardingPage;

    invoke-interface {v0}, Lcom/anthropic/claude/app/onboarding/OnboardingPage;->getId()Ljava/lang/String;

    move-result-object v0

    invoke-interface {p2, v0}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_c

    const/4 v7, 0x0

    :cond_d
    invoke-virtual {p0}, Lcom/anthropic/claude/app/onboarding/b;->B()Ljava/util/List;

    move-result-object v0

    new-instance p0, Ljava/util/ArrayList;

    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_e
    :goto_3
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_11

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    move-object v2, v6

    check-cast v2, Lcom/anthropic/claude/app/onboarding/OnboardingPage;

    invoke-interface {v2}, Lcom/anthropic/claude/app/onboarding/OnboardingPage;->getId()Ljava/lang/String;

    move-result-object v0

    invoke-interface {p2, v0}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_e

    invoke-virtual {v2, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_e

    if-eqz v5, :cond_f

    instance-of v0, v2, Lcom/anthropic/claude/app/onboarding/OnboardingPage$Subscription;

    if-nez v0, :cond_e

    :cond_f
    sget-object v0, Lcom/anthropic/claude/app/onboarding/OnboardingPage$JoinTeam;->INSTANCE:Lcom/anthropic/claude/app/onboarding/OnboardingPage$JoinTeam;

    invoke-virtual {v2, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_10

    if-eqz v7, :cond_e

    :cond_10
    invoke-virtual {p0, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_3

    :cond_11
    return-object p0
.end method
