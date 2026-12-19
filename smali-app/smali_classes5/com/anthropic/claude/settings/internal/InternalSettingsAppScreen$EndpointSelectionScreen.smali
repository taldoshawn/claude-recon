.class public final Lcom/anthropic/claude/settings/internal/InternalSettingsAppScreen$EndpointSelectionScreen;
.super Lg51/b;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/settings/internal/InternalSettingsAppScreen$PlatformPage;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/settings/internal/InternalSettingsAppScreen;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "EndpointSelectionScreen"
.end annotation


# static fields
.field public static final INSTANCE:Lcom/anthropic/claude/settings/internal/InternalSettingsAppScreen$EndpointSelectionScreen;

.field public static final a:Ljava/lang/String; = "com.anthropic.claude.settings.internal.InternalSettingsAppScreen.EndpointSelectionScreen\no"


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/anthropic/claude/settings/internal/InternalSettingsAppScreen$EndpointSelectionScreen;

    const-string v1, "EndpointSelectionScreen"

    const v2, 0x5ee60adb

    invoke-direct {v0, v2, v1}, Lg51/b;-><init>(ILjava/lang/String;)V

    sput-object v0, Lcom/anthropic/claude/settings/internal/InternalSettingsAppScreen$EndpointSelectionScreen;->INSTANCE:Lcom/anthropic/claude/settings/internal/InternalSettingsAppScreen$EndpointSelectionScreen;

    return-void
.end method
