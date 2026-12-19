.class public final Lcom/anthropic/claude/app/main/MainAppScreens$LoggedOut;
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
    name = "LoggedOut"
.end annotation


# static fields
.field public static final a:Ljava/lang/String; = "com.anthropic.claude.app.main.MainAppScreens.LoggedOut\nnotice\nstartedOver\nleft\ncn?MzInV\u00d5?\u00cd"


# instance fields
.field public final B:Lh75/lp;

.field public final C:I

.field public final D:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lh75/lp;ILjava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedOut;->B:Lh75/lp;

    .line 5
    .line 6
    iput p2, p0, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedOut;->C:I

    .line 7
    .line 8
    iput-object p3, p0, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedOut;->D:Ljava/lang/String;

    .line 9
    .line 10
    return-void
.end method

.method public synthetic constructor <init>(Lh75/lp;Ljava/lang/String;I)V
    .locals 1

    .line 64
    and-int/lit8 v0, p3, 0x4

    if-eqz v0, :cond_0

    const/4 p2, 0x0

    :cond_0
    const/4 v0, 0x0

    .line 65
    invoke-direct {p0, p1, v0, p2}, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedOut;-><init>(Lh75/lp;ILjava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v2, 0x1

    if-ne p0, p1, :cond_0

    return v2

    :cond_0
    instance-of v0, p1, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedOut;

    const/4 v3, 0x0

    if-nez v0, :cond_1

    return v3

    :cond_1
    check-cast p1, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedOut;

    iget-object v0, p0, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedOut;->B:Lh75/lp;

    iget-object v1, p1, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedOut;->B:Lh75/lp;

    if-eq v0, v1, :cond_2

    return v3

    :cond_2
    iget v0, p0, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedOut;->C:I

    iget v1, p1, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedOut;->C:I

    if-eq v0, v1, :cond_3

    return v3

    :cond_3
    iget-object p0, p0, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedOut;->D:Ljava/lang/String;

    iget-object v0, p1, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedOut;->D:Ljava/lang/String;

    if-nez p0, :cond_5

    const/4 v1, 0x1

    if-eqz v0, :cond_6

    :cond_4
    const/4 v1, 0x0

    goto :goto_0

    :cond_5
    if-eqz v0, :cond_4

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    :cond_6
    :goto_0
    if-nez v1, :cond_7

    return v3

    :cond_7
    return v2
.end method

.method public final hashCode()I
    .locals 3

    iget-object v0, p0, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedOut;->B:Lh75/lp;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v1

    :cond_0
    mul-int/lit8 v0, v1, 0x1f

    iget v1, p0, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedOut;->C:I

    const/16 v2, 0x1f

    invoke-static {v1, v0, v2}, Lc68/p;->B1(III)I

    move-result v0

    iget-object p0, p0, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedOut;->D:Ljava/lang/String;

    const/4 v1, 0x0

    if-eqz p0, :cond_1

    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    move-result v1

    :cond_1
    add-int/2addr v0, v1

    return v0
.end method
