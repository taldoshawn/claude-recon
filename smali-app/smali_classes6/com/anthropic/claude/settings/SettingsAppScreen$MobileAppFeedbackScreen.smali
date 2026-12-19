.class public final Lcom/anthropic/claude/settings/SettingsAppScreen$MobileAppFeedbackScreen;
.super Lg51/b;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/settings/SettingsAppScreen;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/settings/SettingsAppScreen;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "MobileAppFeedbackScreen"
.end annotation


# static fields
.field public static final INSTANCE:Lcom/anthropic/claude/settings/SettingsAppScreen$MobileAppFeedbackScreen;

.field public static final a:Ljava/lang/String; = "com.anthropic.claude.settings.SettingsAppScreen.MobileAppFeedbackScreen\no"


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/anthropic/claude/settings/SettingsAppScreen$MobileAppFeedbackScreen;

    const-string v1, "MobileAppFeedbackScreen"

    const v2, -0x1bcef27e

    invoke-direct {v0, v2, v1}, Lg51/b;-><init>(ILjava/lang/String;)V

    sput-object v0, Lcom/anthropic/claude/settings/SettingsAppScreen$MobileAppFeedbackScreen;->INSTANCE:Lcom/anthropic/claude/settings/SettingsAppScreen$MobileAppFeedbackScreen;

    return-void
.end method
