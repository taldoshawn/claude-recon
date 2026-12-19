.class public final Lcom/anthropic/claude/chat/share/ChatShareDestination$Settings;
.super Lg51/b;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/chat/share/ChatShareDestination;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/chat/share/ChatShareDestination;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Settings"
.end annotation


# static fields
.field public static final INSTANCE:Lcom/anthropic/claude/chat/share/ChatShareDestination$Settings;

.field public static final a:Ljava/lang/String; = "com.anthropic.claude.chat.share.ChatShareDestination.Settings\no"


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/anthropic/claude/chat/share/ChatShareDestination$Settings;

    const-string v1, "Settings"

    const v2, 0x22829646

    invoke-direct {v0, v2, v1}, Lg51/b;-><init>(ILjava/lang/String;)V

    sput-object v0, Lcom/anthropic/claude/chat/share/ChatShareDestination$Settings;->INSTANCE:Lcom/anthropic/claude/chat/share/ChatShareDestination$Settings;

    return-void
.end method
