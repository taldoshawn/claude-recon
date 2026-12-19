.class public final Lcom/anthropic/claude/settings/internal/InternalSettingsAppScreen$SwitchPageScreen;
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
    name = "SwitchPageScreen"
.end annotation


# static fields
.field public static final INSTANCE:Lcom/anthropic/claude/settings/internal/InternalSettingsAppScreen$SwitchPageScreen;

.field public static final a:Ljava/lang/String; = "com.anthropic.claude.settings.internal.InternalSettingsAppScreen.SwitchPageScreen\no"


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/anthropic/claude/settings/internal/InternalSettingsAppScreen$SwitchPageScreen;

    const-string v1, "SwitchPageScreen"

    const v2, 0xe750d17

    invoke-direct {v0, v2, v1}, Lg51/b;-><init>(ILjava/lang/String;)V

    sput-object v0, Lcom/anthropic/claude/settings/internal/InternalSettingsAppScreen$SwitchPageScreen;->INSTANCE:Lcom/anthropic/claude/settings/internal/InternalSettingsAppScreen$SwitchPageScreen;

    return-void
.end method
