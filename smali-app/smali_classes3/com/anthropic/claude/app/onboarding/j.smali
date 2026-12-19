.class public abstract Lcom/anthropic/claude/app/onboarding/j;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final B(Lcom/anthropic/claude/app/onboarding/OnboardingPage;Ld51/d3;)Li9/d;
    .locals 4

    sget-object v0, Lcom/anthropic/claude/app/onboarding/OnboardingPage$Intro;->INSTANCE:Lcom/anthropic/claude/app/onboarding/OnboardingPage$Intro;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    const/4 v3, 0x0

    if-eqz v0, :cond_1

    sget-object v0, Ld89/cn;->B:Li9/d;

    if-nez v0, :cond_0

    new-instance v0, Ld37/cr;

    const/4 v1, 0x7

    invoke-direct {v0, v1}, Ld37/cr;-><init>(B)V

    new-instance v1, Li9/d;

    const v2, 0x52dbd6ee

    invoke-direct {v1, v2, v0, v3}, Li9/d;-><init>(ILjava/lang/Object;Z)V

    sput-object v1, Ld89/cn;->B:Li9/d;

    return-object v1

    :cond_0
    return-object v0

    :cond_1
    sget-object v0, Lcom/anthropic/claude/app/onboarding/OnboardingPage$Name;->INSTANCE:Lcom/anthropic/claude/app/onboarding/OnboardingPage$Name;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    sget-object v0, Ld89/cn;->C:Li9/d;

    if-nez v0, :cond_2

    new-instance v0, Ld37/cr;

    const/4 v1, 0x6

    invoke-direct {v0, v1}, Ld37/cr;-><init>(B)V

    new-instance v1, Li9/d;

    const v2, 0x617eb625

    invoke-direct {v1, v2, v0, v3}, Li9/d;-><init>(ILjava/lang/Object;Z)V

    sput-object v1, Ld89/cn;->C:Li9/d;

    return-object v1

    :cond_2
    return-object v0

    :cond_3
    sget-object v0, Lcom/anthropic/claude/app/onboarding/OnboardingPage$Grove;->INSTANCE:Lcom/anthropic/claude/app/onboarding/OnboardingPage$Grove;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_5

    sget-object v0, Ld89/cn;->D:Li9/d;

    if-nez v0, :cond_4

    new-instance v0, Ld37/cr;

    const/4 v1, 0x3

    invoke-direct {v0, v1}, Ld37/cr;-><init>(B)V

    new-instance v1, Li9/d;

    const v2, -0x64f3f81a

    invoke-direct {v1, v2, v0, v3}, Li9/d;-><init>(ILjava/lang/Object;Z)V

    sput-object v1, Ld89/cn;->D:Li9/d;

    return-object v1

    :cond_4
    return-object v0

    :cond_5
    sget-object v0, Lcom/anthropic/claude/app/onboarding/OnboardingPage$Age;->INSTANCE:Lcom/anthropic/claude/app/onboarding/OnboardingPage$Age;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_7

    sget-object v0, Ld89/cn;->F:Li9/d;

    if-nez v0, :cond_6

    new-instance v0, Ld37/cr;

    const/4 v1, 0x5

    invoke-direct {v0, v1}, Ld37/cr;-><init>(B)V

    new-instance v1, Li9/d;

    const v2, -0x2b66a659

    invoke-direct {v1, v2, v0, v3}, Li9/d;-><init>(ILjava/lang/Object;Z)V

    sput-object v1, Ld89/cn;->F:Li9/d;

    return-object v1

    :cond_6
    return-object v0

    :cond_7
    sget-object v0, Lcom/anthropic/claude/app/onboarding/OnboardingPage$Phone;->INSTANCE:Lcom/anthropic/claude/app/onboarding/OnboardingPage$Phone;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_9

    sget-object v0, Ld89/cn;->G:Li9/d;

    if-nez v0, :cond_8

    new-instance v0, Ld37/cr;

    const/4 v1, 0x2

    invoke-direct {v0, v1}, Ld37/cr;-><init>(B)V

    new-instance v1, Li9/d;

    const v2, 0xe26ab68

    invoke-direct {v1, v2, v0, v3}, Li9/d;-><init>(ILjava/lang/Object;Z)V

    sput-object v1, Ld89/cn;->G:Li9/d;

    return-object v1

    :cond_8
    return-object v0

    :cond_9
    sget-object v0, Lcom/anthropic/claude/app/onboarding/OnboardingPage$JoinTeam;->INSTANCE:Lcom/anthropic/claude/app/onboarding/OnboardingPage$JoinTeam;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_b

    sget-object v0, Ld89/cn;->H:Li9/d;

    if-nez v0, :cond_a

    new-instance v0, Ld37/cr;

    const/4 v1, 0x4

    invoke-direct {v0, v1}, Ld37/cr;-><init>(B)V

    new-instance v1, Li9/d;

    const v2, 0x47b3fd29

    invoke-direct {v1, v2, v0, v3}, Li9/d;-><init>(ILjava/lang/Object;Z)V

    sput-object v1, Ld89/cn;->H:Li9/d;

    return-object v1

    :cond_a
    return-object v0

    :cond_b
    instance-of v0, p0, Lcom/anthropic/claude/app/onboarding/OnboardingPage$Subscription;

    if-eqz v0, :cond_c

    new-instance v0, Ld48/f;

    const/4 v2, 0x1

    invoke-direct {v0, p0, v2}, Ld48/f;-><init>(Ljava/lang/Object;B)V

    new-instance v1, Li9/d;

    const v3, -0x7ebeb116

    invoke-direct {v1, v3, v0, v2}, Li9/d;-><init>(ILjava/lang/Object;Z)V

    return-object v1

    :cond_c
    sget-object v0, Lcom/anthropic/claude/app/onboarding/OnboardingPage$Permission;->INSTANCE:Lcom/anthropic/claude/app/onboarding/OnboardingPage$Permission;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_d

    check-cast p1, Ld51/b;

    iget-object v0, p1, Ld51/b;->B:Li9/d;

    return-object v0

    :cond_d
    sget-object v0, Lcom/anthropic/claude/app/onboarding/OnboardingPage$Connectors;->INSTANCE:Lcom/anthropic/claude/app/onboarding/OnboardingPage$Connectors;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_e

    return-object v3

    :cond_e
    invoke-static {}, Lo80/k;->X()V

    return-object v3
.end method
