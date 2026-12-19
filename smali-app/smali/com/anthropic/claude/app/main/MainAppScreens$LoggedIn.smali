.class public final Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/app/main/MainAppScreens;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/app/main/MainAppScreens;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "LoggedIn"
.end annotation


# static fields
.field public static final a:Ljava/lang/String; = "com.anthropic.claude.app.main.MainAppScreens.LoggedIn\naccountId\ninitialOrganizationId\nageSignalsResult\nrebuilt\nseenSwitch\nC:V\u00d5\u00cd:V\u00de?\u00dd:MzIn?T"


# instance fields
.field public final B:Ljava/lang/String;

.field public final C:Ljava/lang/String;

.field public CF:Lc65/b;

.field public final D:Lc67/p;

.field public final F:I

.field public G:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Lc67/p;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;->B:Ljava/lang/String;

    iput-object p2, p0, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;->C:Ljava/lang/String;

    iput-object p3, p0, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;->D:Lc67/p;

    iput p4, p0, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;->F:I

    return-void
.end method

.method public static a(ILjava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;

    const/4 v0, 0x0

    iput-object v0, p1, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;->CF:Lc65/b;

    return-object v0
.end method


# virtual methods
.method public final C(Lg66/b4;)V
    .locals 1

    const/4 v0, 0x0

    if-eqz p1, :cond_0

    iget-object v0, p1, Lg66/b4;->B:Ljava/lang/String;

    :cond_0
    iput-object v0, p0, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;->G:Ljava/lang/String;

    return-void
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v3, 0x1

    if-ne p0, p1, :cond_0

    return v3

    :cond_0
    instance-of v0, p1, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;

    const/4 v2, 0x0

    if-nez v0, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;

    iget-object v0, p0, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;->B:Ljava/lang/String;

    iget-object v1, p1, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;->B:Ljava/lang/String;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    return v2

    :cond_2
    iget-object v0, p0, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;->C:Ljava/lang/String;

    iget-object v1, p1, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;->C:Ljava/lang/String;

    if-nez v0, :cond_4

    const/4 v0, 0x1

    if-eqz v1, :cond_5

    :cond_3
    const/4 v0, 0x0

    goto :goto_0

    :cond_4
    if-eqz v1, :cond_3

    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    :cond_5
    :goto_0
    if-nez v0, :cond_6

    return v2

    :cond_6
    iget-object v0, p0, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;->D:Lc67/p;

    iget-object v1, p1, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;->D:Lc67/p;

    if-eq v0, v1, :cond_7

    return v2

    :cond_7
    iget v0, p0, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;->F:I

    iget v1, p1, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;->F:I

    if-eq v0, v1, :cond_8

    return v2

    :cond_8
    return v3
.end method

.method public final hashCode()I
    .locals 3

    iget-object v0, p0, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;->B:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;->C:Ljava/lang/String;

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v2

    :cond_0
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;->D:Lc67/p;

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget p0, p0, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;->F:I

    invoke-static {p0}, Ljava/lang/Integer;->hashCode(I)I

    move-result v1

    add-int/2addr v0, v1

    return v0
.end method
