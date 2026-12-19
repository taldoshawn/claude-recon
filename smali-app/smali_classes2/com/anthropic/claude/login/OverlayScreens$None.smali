.class public final Lcom/anthropic/claude/login/OverlayScreens$None;
.super Lg51/b;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/login/OverlayScreens;
.implements Lcom/anthropic/claude/core/logging/EmptyDestination;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/login/OverlayScreens;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "None"
.end annotation


# static fields
.field public static final INSTANCE:Lcom/anthropic/claude/login/OverlayScreens$None;

.field public static final a:Ljava/lang/String; = "com.anthropic.claude.login.OverlayScreens.None\no"


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/anthropic/claude/login/OverlayScreens$None;

    const v1, -0x6071ffd7

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lg51/b;-><init>(ILjava/lang/String;)V

    sput-object v0, Lcom/anthropic/claude/login/OverlayScreens$None;->INSTANCE:Lcom/anthropic/claude/login/OverlayScreens$None;

    return-void
.end method


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 1

    const-string v0, "None"

    return-object v0
.end method
