.class public final Lcom/anthropic/claude/settings/SettingsAppScreen$MemoryFilesScreen;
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
    name = "MemoryFilesScreen"
.end annotation


# static fields
.field public static final a:Ljava/lang/String; = "com.anthropic.claude.settings.SettingsAppScreen.MemoryFilesScreen\nsource\nC:M"


# instance fields
.field public final B:Lc70/pf;

.field public JX:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lc70/pf;)V
    .locals 1

    .line 64
    const/4 v0, 0x0

    .line 65
    invoke-direct {p0, p1, v0}, Lcom/anthropic/claude/settings/SettingsAppScreen$MemoryFilesScreen;-><init>(Lc70/pf;Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Lc70/pf;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/settings/SettingsAppScreen$MemoryFilesScreen;->B:Lc70/pf;

    iput-object p2, p0, Lcom/anthropic/claude/settings/SettingsAppScreen$MemoryFilesScreen;->JX:Ljava/lang/String;

    return-void
.end method

.method public static a(ILjava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, Lcom/anthropic/claude/settings/SettingsAppScreen$MemoryFilesScreen;

    const/4 v0, 0x0

    iput-object v0, p1, Lcom/anthropic/claude/settings/SettingsAppScreen$MemoryFilesScreen;->JX:Ljava/lang/String;

    return-object v0
.end method


# virtual methods
.method public final B37()Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, Lcom/anthropic/claude/settings/SettingsAppScreen$MemoryFilesScreen;->B:Lc70/pf;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    add-int/lit8 v0, v0, 0x1

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    :cond_0
    iget-object p0, p0, Lcom/anthropic/claude/settings/SettingsAppScreen$MemoryFilesScreen;->JX:Ljava/lang/String;

    filled-new-array {v1, p0}, [Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method
