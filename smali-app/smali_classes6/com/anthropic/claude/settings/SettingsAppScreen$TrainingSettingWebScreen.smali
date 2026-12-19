.class public final Lcom/anthropic/claude/settings/SettingsAppScreen$TrainingSettingWebScreen;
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
    name = "TrainingSettingWebScreen"
.end annotation


# static fields
.field public static final INSTANCE:Lcom/anthropic/claude/settings/SettingsAppScreen$TrainingSettingWebScreen;

.field public static final a:Ljava/lang/String; = "com.anthropic.claude.settings.SettingsAppScreen.TrainingSettingWebScreen\no"


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/anthropic/claude/settings/SettingsAppScreen$TrainingSettingWebScreen;

    const-string v1, "TrainingSettingWebScreen"

    const v2, -0x64d4d988

    invoke-direct {v0, v2, v1}, Lg51/b;-><init>(ILjava/lang/String;)V

    sput-object v0, Lcom/anthropic/claude/settings/SettingsAppScreen$TrainingSettingWebScreen;->INSTANCE:Lcom/anthropic/claude/settings/SettingsAppScreen$TrainingSettingWebScreen;

    return-void
.end method
