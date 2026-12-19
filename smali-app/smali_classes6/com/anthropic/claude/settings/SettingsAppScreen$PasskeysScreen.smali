.class public final Lcom/anthropic/claude/settings/SettingsAppScreen$PasskeysScreen;
.super Lg51/b;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/settings/SettingsAppScreen;
.implements Lcom/anthropic/claude/core/logging/UntrackedDestination;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/settings/SettingsAppScreen;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "PasskeysScreen"
.end annotation


# static fields
.field public static final INSTANCE:Lcom/anthropic/claude/settings/SettingsAppScreen$PasskeysScreen;

.field public static final a:Ljava/lang/String; = "com.anthropic.claude.settings.SettingsAppScreen.PasskeysScreen\no"


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/anthropic/claude/settings/SettingsAppScreen$PasskeysScreen;

    const-string v1, "PasskeysScreen"

    const v2, -0x2337d721

    invoke-direct {v0, v2, v1}, Lg51/b;-><init>(ILjava/lang/String;)V

    sput-object v0, Lcom/anthropic/claude/settings/SettingsAppScreen$PasskeysScreen;->INSTANCE:Lcom/anthropic/claude/settings/SettingsAppScreen$PasskeysScreen;

    return-void
.end method
