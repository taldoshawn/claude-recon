.class public final Lcom/anthropic/claude/app/shell/KeyboardShortcutsList;
.super Lg51/b;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/router/model/Overlay;


# static fields
.field public static final INSTANCE:Lcom/anthropic/claude/app/shell/KeyboardShortcutsList;

.field public static final a:Ljava/lang/String; = "com.anthropic.claude.app.shell.KeyboardShortcutsList\no"


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/anthropic/claude/app/shell/KeyboardShortcutsList;

    const v1, 0x524d3e18

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lg51/b;-><init>(ILjava/lang/String;)V

    sput-object v0, Lcom/anthropic/claude/app/shell/KeyboardShortcutsList;->INSTANCE:Lcom/anthropic/claude/app/shell/KeyboardShortcutsList;

    return-void
.end method


# virtual methods
.method public final B()I
    .locals 1

    const/4 v0, 0x3

    return v0
.end method

.method public final BH()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final C4()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    const-string v0, "KeyboardShortcutsList"

    return-object v0
.end method
