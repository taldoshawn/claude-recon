.class public final Lcom/anthropic/claude/chat/dialogs/ChatScreenDialog$SaveIncognitoChat;
.super Lg51/b;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/chat/dialogs/ChatScreenDialog;
.implements Lcom/anthropic/claude/core/logging/UntrackedDestination;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/chat/dialogs/ChatScreenDialog;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "SaveIncognitoChat"
.end annotation


# static fields
.field public static final INSTANCE:Lcom/anthropic/claude/chat/dialogs/ChatScreenDialog$SaveIncognitoChat;

.field public static final a:Ljava/lang/String; = "com.anthropic.claude.chat.dialogs.ChatScreenDialog.SaveIncognitoChat\no"


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/anthropic/claude/chat/dialogs/ChatScreenDialog$SaveIncognitoChat;

    const-string v1, "SaveIncognitoChat"

    const v2, -0x6919cf43

    invoke-direct {v0, v2, v1}, Lg51/b;-><init>(ILjava/lang/String;)V

    sput-object v0, Lcom/anthropic/claude/chat/dialogs/ChatScreenDialog$SaveIncognitoChat;->INSTANCE:Lcom/anthropic/claude/chat/dialogs/ChatScreenDialog$SaveIncognitoChat;

    return-void
.end method
