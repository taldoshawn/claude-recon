.class public final Lcom/anthropic/claude/settings/SettingsAppScreen$SettingsScreen;
.super Lg51/c;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/settings/SettingsAppScreen;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/settings/SettingsAppScreen;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "SettingsScreen"
.end annotation


# static fields
.field public static final a:Ljava/lang/String; = "com.anthropic.claude.settings.SettingsAppScreen.SettingsScreen\nshowReferralSheet\nbackLeavesFrom\nczZn?M"


# instance fields
.field public final B:Z

.field public final C:Lcom/anthropic/claude/settings/SettingsAppScreen;


# direct methods
.method public synthetic constructor <init>()V
    .locals 1

    .line 64
    const/4 v0, 0x0

    .line 65
    invoke-direct {p0, v0, v0}, Lcom/anthropic/claude/settings/SettingsAppScreen$SettingsScreen;-><init>(ZLcom/anthropic/claude/settings/SettingsAppScreen;)V

    return-void
.end method

.method public constructor <init>(ZLcom/anthropic/claude/settings/SettingsAppScreen;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, Lcom/anthropic/claude/settings/SettingsAppScreen$SettingsScreen;->B:Z

    iput-object p2, p0, Lcom/anthropic/claude/settings/SettingsAppScreen$SettingsScreen;->C:Lcom/anthropic/claude/settings/SettingsAppScreen;

    return-void
.end method
