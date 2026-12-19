.class public final Lcom/anthropic/claude/app/onboarding/l;
.super Lg51/f;
.source "SourceFile"

# interfaces
.implements Lp69/j;


# instance fields
.field public final synthetic CH:Lcom/anthropic/claude/app/onboarding/b;

.field public final synthetic CJ:Ll08/j;


# direct methods
.method public constructor <init>(Lcom/anthropic/claude/app/onboarding/b;Ll08/j;)V
    .locals 2

    iput-object p1, p0, Lcom/anthropic/claude/app/onboarding/l;->CH:Lcom/anthropic/claude/app/onboarding/b;

    iput-object p2, p0, Lcom/anthropic/claude/app/onboarding/l;->CJ:Ll08/j;

    const/4 v0, 0x2

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    sget-object v0, Lcom/anthropic/claude/app/onboarding/OnboardingPage$Intro;->INSTANCE:Lcom/anthropic/claude/app/onboarding/OnboardingPage$Intro;

    iget-object v1, p0, Lcom/anthropic/claude/app/onboarding/l;->CH:Lcom/anthropic/claude/app/onboarding/b;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v2, Ld51/p;

    const/4 v3, 0x0

    invoke-direct {v2, v0, v1, v3}, Ld51/p;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    iget-object p0, p0, Lcom/anthropic/claude/app/onboarding/l;->CJ:Ll08/j;

    invoke-static {p0, v2}, Ll51/h;->B9(Ll51/g;Lp69/g;)V

    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method
