.class public abstract Lcom/anthropic/claude/login/LoginScreens;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lg32/j;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/anthropic/claude/login/LoginScreens$MagicLinkSent;,
        Lcom/anthropic/claude/login/LoginScreens$MinorBlocked;,
        Lcom/anthropic/claude/login/LoginScreens$PlayAgeVerification;,
        Lcom/anthropic/claude/login/LoginScreens$SecondFactor;,
        Lcom/anthropic/claude/login/LoginScreens$Welcome;,
        Lcom/anthropic/claude/login/LoginScreens$WelcomeBack;
    }
.end annotation


# static fields
.field public static final B:Lcom/anthropic/claude/login/LoginScreens$MagicLinkSent; = null

.field public static final C:Lcom/anthropic/claude/login/LoginScreens$MinorBlocked; = null

.field public static final D:Lcom/anthropic/claude/login/LoginScreens$PlayAgeVerification; = null

.field public static final F:Lcom/anthropic/claude/login/LoginScreens$SecondFactor; = null

.field public static final G:Lcom/anthropic/claude/login/LoginScreens$Welcome; = null

.field public static final H:Lcom/anthropic/claude/login/LoginScreens$WelcomeBack; = null

.field public static final a:Ljava/lang/String; = "com.anthropic.claude.login.LoginScreens\nsm0m1m2m3m4m5"


# virtual methods
.method public final B()I
    .locals 1

    const/4 v0, 0x3

    return v0
.end method

.method public C()Lh75/lp;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public final D()Z
    .locals 1

    instance-of v0, p0, Lcom/anthropic/claude/login/LoginScreens$Welcome;

    if-nez v0, :cond_0

    instance-of v0, p0, Lcom/anthropic/claude/login/LoginScreens$WelcomeBack;

    if-nez v0, :cond_0

    const/4 v0, 0x0

    return v0

    :cond_0
    const/4 v0, 0x1

    return v0
.end method
