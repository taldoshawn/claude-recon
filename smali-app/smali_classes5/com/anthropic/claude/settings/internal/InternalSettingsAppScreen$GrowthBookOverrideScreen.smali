.class public final Lcom/anthropic/claude/settings/internal/InternalSettingsAppScreen$GrowthBookOverrideScreen;
.super Lg51/b;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/settings/internal/InternalSettingsAppScreen;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/settings/internal/InternalSettingsAppScreen;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "GrowthBookOverrideScreen"
.end annotation


# static fields
.field public static final INSTANCE:Lcom/anthropic/claude/settings/internal/InternalSettingsAppScreen$GrowthBookOverrideScreen;

.field public static final a:Ljava/lang/String; = "com.anthropic.claude.settings.internal.InternalSettingsAppScreen.GrowthBookOverrideScreen\no"


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/anthropic/claude/settings/internal/InternalSettingsAppScreen$GrowthBookOverrideScreen;

    const-string v1, "GrowthBookOverrideScreen"

    const v2, -0x4dc8d050

    invoke-direct {v0, v2, v1}, Lg51/b;-><init>(ILjava/lang/String;)V

    sput-object v0, Lcom/anthropic/claude/settings/internal/InternalSettingsAppScreen$GrowthBookOverrideScreen;->INSTANCE:Lcom/anthropic/claude/settings/internal/InternalSettingsAppScreen$GrowthBookOverrideScreen;

    return-void
.end method
