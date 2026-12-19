.class public final Lcom/anthropic/claude/chat/dialogs/ChatScreenDialog$VoiceShortcut;
.super Lg51/b;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/chat/dialogs/ChatScreenDialog;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/chat/dialogs/ChatScreenDialog;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "VoiceShortcut"
.end annotation


# static fields
.field public static final INSTANCE:Lcom/anthropic/claude/chat/dialogs/ChatScreenDialog$VoiceShortcut;

.field public static final a:Ljava/lang/String; = "com.anthropic.claude.chat.dialogs.ChatScreenDialog.VoiceShortcut\no"


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/anthropic/claude/chat/dialogs/ChatScreenDialog$VoiceShortcut;

    const-string v1, "VoiceShortcut"

    const v2, 0xed8f3ae

    invoke-direct {v0, v2, v1}, Lg51/b;-><init>(ILjava/lang/String;)V

    sput-object v0, Lcom/anthropic/claude/chat/dialogs/ChatScreenDialog$VoiceShortcut;->INSTANCE:Lcom/anthropic/claude/chat/dialogs/ChatScreenDialog$VoiceShortcut;

    return-void
.end method
