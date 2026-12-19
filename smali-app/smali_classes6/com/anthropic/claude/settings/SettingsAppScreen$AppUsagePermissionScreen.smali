.class public final Lcom/anthropic/claude/settings/SettingsAppScreen$AppUsagePermissionScreen;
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
    name = "AppUsagePermissionScreen"
.end annotation


# static fields
.field public static final INSTANCE:Lcom/anthropic/claude/settings/SettingsAppScreen$AppUsagePermissionScreen;

.field public static final a:Ljava/lang/String; = "com.anthropic.claude.settings.SettingsAppScreen.AppUsagePermissionScreen\no"


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/anthropic/claude/settings/SettingsAppScreen$AppUsagePermissionScreen;

    const-string v1, "AppUsagePermissionScreen"

    const v2, -0x4ba4e7b7

    invoke-direct {v0, v2, v1}, Lg51/b;-><init>(ILjava/lang/String;)V

    sput-object v0, Lcom/anthropic/claude/settings/SettingsAppScreen$AppUsagePermissionScreen;->INSTANCE:Lcom/anthropic/claude/settings/SettingsAppScreen$AppUsagePermissionScreen;

    return-void
.end method
