.class public final Lcom/anthropic/claude/login/LoginScreens$WelcomeBack;
.super Lcom/anthropic/claude/login/LoginScreens;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/login/LoginScreens;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "WelcomeBack"
.end annotation


# static fields
.field public static final a:Ljava/lang/String; = "com.anthropic.claude.login.LoginScreens.WelcomeBack\nnotice\ncn?M"


# instance fields
.field public final B:Lh75/lp;


# direct methods
.method public constructor <init>(Lh75/lp;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/login/LoginScreens$WelcomeBack;->B:Lh75/lp;

    return-void
.end method


# virtual methods
.method public final C()Lh75/lp;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/login/LoginScreens$WelcomeBack;->B:Lh75/lp;

    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v2, 0x1

    if-ne p0, p1, :cond_0

    return v2

    :cond_0
    instance-of v0, p1, Lcom/anthropic/claude/login/LoginScreens$WelcomeBack;

    const/4 v3, 0x0

    if-nez v0, :cond_1

    return v3

    :cond_1
    check-cast p1, Lcom/anthropic/claude/login/LoginScreens$WelcomeBack;

    iget-object v0, p0, Lcom/anthropic/claude/login/LoginScreens$WelcomeBack;->B:Lh75/lp;

    iget-object v1, p1, Lcom/anthropic/claude/login/LoginScreens$WelcomeBack;->B:Lh75/lp;

    if-eq v0, v1, :cond_2

    return v3

    :cond_2
    return v2
.end method

.method public final hashCode()I
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/login/LoginScreens$WelcomeBack;->B:Lh75/lp;

    if-nez p0, :cond_0

    const/4 v0, 0x0

    return v0

    :cond_0
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    return v0
.end method
