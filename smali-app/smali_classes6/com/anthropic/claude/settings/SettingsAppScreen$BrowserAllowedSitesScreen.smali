.class public final Lcom/anthropic/claude/settings/SettingsAppScreen$BrowserAllowedSitesScreen;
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
    name = "BrowserAllowedSitesScreen"
.end annotation


# static fields
.field public static final INSTANCE:Lcom/anthropic/claude/settings/SettingsAppScreen$BrowserAllowedSitesScreen;

.field public static final a:Ljava/lang/String; = "com.anthropic.claude.settings.SettingsAppScreen.BrowserAllowedSitesScreen\no"


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/anthropic/claude/settings/SettingsAppScreen$BrowserAllowedSitesScreen;

    const v1, 0x6ed820ca

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lg51/b;-><init>(ILjava/lang/String;)V

    sput-object v0, Lcom/anthropic/claude/settings/SettingsAppScreen$BrowserAllowedSitesScreen;->INSTANCE:Lcom/anthropic/claude/settings/SettingsAppScreen$BrowserAllowedSitesScreen;

    return-void
.end method


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 1

    const-string v0, "BrowserAllowedSitesScreen"

    return-object v0
.end method
