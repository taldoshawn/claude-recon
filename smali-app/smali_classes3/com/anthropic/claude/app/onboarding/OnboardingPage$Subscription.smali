.class public final Lcom/anthropic/claude/app/onboarding/OnboardingPage$Subscription;
.super Lg51/c;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/app/onboarding/OnboardingPage;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/app/onboarding/OnboardingPage;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Subscription"
.end annotation


# instance fields
.field public final B:Z


# direct methods
.method public constructor <init>(Z)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, Lcom/anthropic/claude/app/onboarding/OnboardingPage$Subscription;->B:Z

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

    const/16 v0, 0x8

    return v0
.end method

.method public final KB(Ld51/bl;)Z
    .locals 1

    iget-boolean v0, p1, Ld51/bl;->Q:Z

    if-eqz v0, :cond_0

    iget-boolean v0, p1, Ld51/bl;->R:Z

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final getId()Ljava/lang/String;
    .locals 1

    const-string v0, "subscription"

    return-object v0
.end method
