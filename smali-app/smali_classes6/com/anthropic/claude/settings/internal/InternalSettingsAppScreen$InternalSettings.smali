.class public final Lcom/anthropic/claude/settings/internal/InternalSettingsAppScreen$InternalSettings;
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
    name = "InternalSettings"
.end annotation


# static fields
.field public static final INSTANCE:Lcom/anthropic/claude/settings/internal/InternalSettingsAppScreen$InternalSettings;

.field public static final a:Ljava/lang/String; = "com.anthropic.claude.settings.internal.InternalSettingsAppScreen.InternalSettings\no"


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/anthropic/claude/settings/internal/InternalSettingsAppScreen$InternalSettings;

    const-string v1, "InternalSettings"

    const v2, 0x75201ce8

    invoke-direct {v0, v2, v1}, Lg51/b;-><init>(ILjava/lang/String;)V

    sput-object v0, Lcom/anthropic/claude/settings/internal/InternalSettingsAppScreen$InternalSettings;->INSTANCE:Lcom/anthropic/claude/settings/internal/InternalSettingsAppScreen$InternalSettings;

    return-void
.end method
