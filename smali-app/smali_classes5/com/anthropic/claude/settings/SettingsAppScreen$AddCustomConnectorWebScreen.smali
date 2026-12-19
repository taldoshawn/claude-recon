.class public final Lcom/anthropic/claude/settings/SettingsAppScreen$AddCustomConnectorWebScreen;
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
    name = "AddCustomConnectorWebScreen"
.end annotation


# static fields
.field public static final a:Ljava/lang/String; = "com.anthropic.claude.settings.SettingsAppScreen.AddCustomConnectorWebScreen\nsource\nC:M"


# instance fields
.field public final B:Lf52/b8;

.field public JX:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lf52/b8;)V
    .locals 1

    .line 64
    const/4 v0, 0x0

    .line 65
    invoke-direct {p0, p1, v0}, Lcom/anthropic/claude/settings/SettingsAppScreen$AddCustomConnectorWebScreen;-><init>(Lf52/b8;Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Lf52/b8;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/settings/SettingsAppScreen$AddCustomConnectorWebScreen;->B:Lf52/b8;

    iput-object p2, p0, Lcom/anthropic/claude/settings/SettingsAppScreen$AddCustomConnectorWebScreen;->JX:Ljava/lang/String;

    return-void
.end method

.method public static a(ILjava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, Lcom/anthropic/claude/settings/SettingsAppScreen$AddCustomConnectorWebScreen;

    const/4 v0, 0x0

    iput-object v0, p1, Lcom/anthropic/claude/settings/SettingsAppScreen$AddCustomConnectorWebScreen;->JX:Ljava/lang/String;

    return-object v0
.end method


# virtual methods
.method public final B37()Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, Lcom/anthropic/claude/settings/SettingsAppScreen$AddCustomConnectorWebScreen;->B:Lf52/b8;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    add-int/lit8 v0, v0, 0x1

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    :cond_0
    iget-object p0, p0, Lcom/anthropic/claude/settings/SettingsAppScreen$AddCustomConnectorWebScreen;->JX:Ljava/lang/String;

    filled-new-array {v1, p0}, [Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 4

    iget-object v3, p0, Lcom/anthropic/claude/settings/SettingsAppScreen$AddCustomConnectorWebScreen;->B:Lf52/b8;

    iget-object p0, p0, Lcom/anthropic/claude/settings/SettingsAppScreen$AddCustomConnectorWebScreen;->JX:Ljava/lang/String;

    const/4 v2, 0x0

    if-eqz p0, :cond_0

    const-string v2, "\u2588\u2588"

    :cond_0
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v0, "AddCustomConnectorWebScreen(source="

    invoke-direct {v1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", formQuery="

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ")"

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
