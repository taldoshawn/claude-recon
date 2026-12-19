.class public final Lcom/anthropic/claude/settings/SettingsAppScreen$CalendarPermissionScreen;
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
    name = "CalendarPermissionScreen"
.end annotation


# static fields
.field public static final INSTANCE:Lcom/anthropic/claude/settings/SettingsAppScreen$CalendarPermissionScreen;

.field public static final a:Ljava/lang/String; = "com.anthropic.claude.settings.SettingsAppScreen.CalendarPermissionScreen\no"


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/anthropic/claude/settings/SettingsAppScreen$CalendarPermissionScreen;

    const-string v1, "CalendarPermissionScreen"

    const v2, 0x62f99787

    invoke-direct {v0, v2, v1}, Lg51/b;-><init>(ILjava/lang/String;)V

    sput-object v0, Lcom/anthropic/claude/settings/SettingsAppScreen$CalendarPermissionScreen;->INSTANCE:Lcom/anthropic/claude/settings/SettingsAppScreen$CalendarPermissionScreen;

    return-void
.end method
