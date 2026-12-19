.class public final Lcom/anthropic/claude/app/onboarding/OnboardingPage$Grove;
.super Lg51/b;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/app/onboarding/OnboardingPage;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/app/onboarding/OnboardingPage;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Grove"
.end annotation


# static fields
.field public static final INSTANCE:Lcom/anthropic/claude/app/onboarding/OnboardingPage$Grove;

.field public static final a:Ljava/lang/String; = "com.anthropic.claude.app.onboarding.OnboardingPage.Grove\no"


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/anthropic/claude/app/onboarding/OnboardingPage$Grove;

    const-string v1, "Grove"

    const v2, 0x17b6c8d4

    invoke-direct {v0, v2, v1}, Lg51/b;-><init>(ILjava/lang/String;)V

    sput-object v0, Lcom/anthropic/claude/app/onboarding/OnboardingPage$Grove;->INSTANCE:Lcom/anthropic/claude/app/onboarding/OnboardingPage$Grove;

    return-void
.end method


# virtual methods
.method public final F6()I
    .locals 1

    const/4 v0, 0x7

    return v0
.end method

.method public final KB(Ld51/bl;)Z
    .locals 1

    iget-boolean v0, p1, Ld51/bl;->N:Z

    if-nez v0, :cond_0

    iget-boolean v0, p1, Ld51/bl;->P:Z

    if-nez v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final getId()Ljava/lang/String;
    .locals 1

    const-string v0, "grove"

    return-object v0
.end method
