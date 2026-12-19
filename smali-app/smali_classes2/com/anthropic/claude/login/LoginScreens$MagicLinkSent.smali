.class public final Lcom/anthropic/claude/login/LoginScreens$MagicLinkSent;
.super Lcom/anthropic/claude/login/LoginScreens;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/login/LoginScreens;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "MagicLinkSent"
.end annotation


# static fields
.field public static final a:Ljava/lang/String; = "com.anthropic.claude.login.LoginScreens.MagicLinkSent\nsentConfig\nc:M"


# instance fields
.field public final B:Lh75/gv;


# direct methods
.method public constructor <init>(Lh75/gv;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/login/LoginScreens$MagicLinkSent;->B:Lh75/gv;

    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 3

    const/4 v1, 0x1

    if-ne p0, p1, :cond_0

    return v1

    :cond_0
    instance-of v0, p1, Lcom/anthropic/claude/login/LoginScreens$MagicLinkSent;

    const/4 v2, 0x0

    if-nez v0, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/anthropic/claude/login/LoginScreens$MagicLinkSent;

    iget-object p0, p0, Lcom/anthropic/claude/login/LoginScreens$MagicLinkSent;->B:Lh75/gv;

    iget-object v0, p1, Lcom/anthropic/claude/login/LoginScreens$MagicLinkSent;->B:Lh75/gv;

    invoke-static {p0, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    return v2

    :cond_2
    return v1
.end method

.method public final hashCode()I
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/login/LoginScreens$MagicLinkSent;->B:Lh75/gv;

    invoke-virtual {p0}, Lg51/c;->hashCode()I

    move-result v0

    return v0
.end method
