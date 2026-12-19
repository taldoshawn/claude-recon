.class public final Lcom/anthropic/claude/chat/dialogs/ChatScreenDialog$EndIncognitoChat;
.super Lg51/c;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/chat/dialogs/ChatScreenDialog;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/chat/dialogs/ChatScreenDialog;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "EndIncognitoChat"
.end annotation


# static fields
.field public static final a:Ljava/lang/String; = "com.anthropic.claude.chat.dialogs.ChatScreenDialog.EndIncognitoChat\nvia\nswitch\nmore\nc:Mn?MzI"


# instance fields
.field public final B:Lcom/anthropic/claude/chat/dialogs/b;

.field public final C:Lk26/bl;

.field public final D:I


# direct methods
.method public synthetic constructor <init>(Lcom/anthropic/claude/chat/dialogs/b;)V
    .locals 1

    .line 64
    const/4 v0, 0x0

    .line 65
    invoke-direct {p0, p1, v0, v0}, Lcom/anthropic/claude/chat/dialogs/ChatScreenDialog$EndIncognitoChat;-><init>(Lcom/anthropic/claude/chat/dialogs/b;Lk26/bl;I)V

    return-void
.end method

.method public constructor <init>(Lcom/anthropic/claude/chat/dialogs/b;Lk26/bl;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/chat/dialogs/ChatScreenDialog$EndIncognitoChat;->B:Lcom/anthropic/claude/chat/dialogs/b;

    iput-object p2, p0, Lcom/anthropic/claude/chat/dialogs/ChatScreenDialog$EndIncognitoChat;->C:Lk26/bl;

    iput p3, p0, Lcom/anthropic/claude/chat/dialogs/ChatScreenDialog$EndIncognitoChat;->D:I

    return-void
.end method


# virtual methods
.method public final B38()I
    .locals 1

    iget v0, p0, Lcom/anthropic/claude/chat/dialogs/ChatScreenDialog$EndIncognitoChat;->D:I

    return v0
.end method

.method public final B39()Lk26/bl;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/chat/dialogs/ChatScreenDialog$EndIncognitoChat;->C:Lk26/bl;

    return-object v0
.end method

.method public final B40()Lcom/anthropic/claude/chat/dialogs/b;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/chat/dialogs/ChatScreenDialog$EndIncognitoChat;->B:Lcom/anthropic/claude/chat/dialogs/b;

    return-object v0
.end method
