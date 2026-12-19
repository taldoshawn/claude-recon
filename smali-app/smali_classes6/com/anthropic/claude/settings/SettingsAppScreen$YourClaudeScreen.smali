.class public final Lcom/anthropic/claude/settings/SettingsAppScreen$YourClaudeScreen;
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
    name = "YourClaudeScreen"
.end annotation


# static fields
.field public static final a:Ljava/lang/String; = "com.anthropic.claude.settings.SettingsAppScreen.YourClaudeScreen\nopensAtMemory\nopensAtMemoryApps\nczZzZ"


# instance fields
.field public final B:Z

.field public final C:Z


# direct methods
.method public constructor <init>(I)V
    .locals 3

    and-int/lit8 v0, p1, 0x1

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    const/4 v1, 0x0

    :cond_0
    and-int/lit8 v0, p1, 0x2

    const/4 v2, 0x1

    if-eqz v0, :cond_1

    const/4 v2, 0x0

    :cond_1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean v1, p0, Lcom/anthropic/claude/settings/SettingsAppScreen$YourClaudeScreen;->B:Z

    iput-boolean v2, p0, Lcom/anthropic/claude/settings/SettingsAppScreen$YourClaudeScreen;->C:Z

    return-void
.end method
