.class public final Lcom/anthropic/claude/settings/internal/InternalSettingsAppScreen$MapsFromPlaceIdsScreen;
.super Lg51/b;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/settings/internal/InternalSettingsAppScreen$AppPage;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/settings/internal/InternalSettingsAppScreen;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "MapsFromPlaceIdsScreen"
.end annotation


# static fields
.field public static final INSTANCE:Lcom/anthropic/claude/settings/internal/InternalSettingsAppScreen$MapsFromPlaceIdsScreen;

.field public static final a:Ljava/lang/String; = "com.anthropic.claude.settings.internal.InternalSettingsAppScreen.MapsFromPlaceIdsScreen\no"


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/anthropic/claude/settings/internal/InternalSettingsAppScreen$MapsFromPlaceIdsScreen;

    const-string v1, "MapsFromPlaceIdsScreen"

    const v2, 0x4016a26

    invoke-direct {v0, v2, v1}, Lg51/b;-><init>(ILjava/lang/String;)V

    sput-object v0, Lcom/anthropic/claude/settings/internal/InternalSettingsAppScreen$MapsFromPlaceIdsScreen;->INSTANCE:Lcom/anthropic/claude/settings/internal/InternalSettingsAppScreen$MapsFromPlaceIdsScreen;

    return-void
.end method
