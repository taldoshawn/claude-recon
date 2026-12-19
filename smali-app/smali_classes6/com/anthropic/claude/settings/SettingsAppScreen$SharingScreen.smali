.class public final Lcom/anthropic/claude/settings/SettingsAppScreen$SharingScreen;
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
    name = "SharingScreen"
.end annotation


# static fields
.field public static final INSTANCE:Lcom/anthropic/claude/settings/SettingsAppScreen$SharingScreen;

.field public static final a:Ljava/lang/String; = "com.anthropic.claude.settings.SettingsAppScreen.SharingScreen\no"


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/anthropic/claude/settings/SettingsAppScreen$SharingScreen;

    const-string v1, "SharingScreen"

    const v2, -0x2e3253e6

    invoke-direct {v0, v2, v1}, Lg51/b;-><init>(ILjava/lang/String;)V

    sput-object v0, Lcom/anthropic/claude/settings/SettingsAppScreen$SharingScreen;->INSTANCE:Lcom/anthropic/claude/settings/SettingsAppScreen$SharingScreen;

    return-void
.end method
