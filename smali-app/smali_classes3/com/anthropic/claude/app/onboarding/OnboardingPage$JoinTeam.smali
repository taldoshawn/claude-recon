.class public final Lcom/anthropic/claude/app/onboarding/OnboardingPage$JoinTeam;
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
    name = "JoinTeam"
.end annotation


# static fields
.field public static final INSTANCE:Lcom/anthropic/claude/app/onboarding/OnboardingPage$JoinTeam;

.field public static final a:Ljava/lang/String; = "com.anthropic.claude.app.onboarding.OnboardingPage.JoinTeam\no"


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/anthropic/claude/app/onboarding/OnboardingPage$JoinTeam;

    const-string v1, "JoinTeam"

    const v2, 0x2e1168c6

    invoke-direct {v0, v2, v1}, Lg51/b;-><init>(ILjava/lang/String;)V

    sput-object v0, Lcom/anthropic/claude/app/onboarding/OnboardingPage$JoinTeam;->INSTANCE:Lcom/anthropic/claude/app/onboarding/OnboardingPage$JoinTeam;

    return-void
.end method


# virtual methods
.method public final B18()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final F6()I
    .locals 1

    const/16 v0, 0x9

    return v0
.end method

.method public final getId()Ljava/lang/String;
    .locals 1

    const-string v0, "join_team"

    return-object v0
.end method
