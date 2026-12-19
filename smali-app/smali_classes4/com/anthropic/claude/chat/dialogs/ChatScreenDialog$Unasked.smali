.class public final Lcom/anthropic/claude/chat/dialogs/ChatScreenDialog$Unasked;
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
    name = "Unasked"
.end annotation


# static fields
.field public static final INSTANCE:Lcom/anthropic/claude/chat/dialogs/ChatScreenDialog$Unasked;

.field public static final a:Ljava/lang/String; = "com.anthropic.claude.chat.dialogs.ChatScreenDialog.Unasked\no"


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/anthropic/claude/chat/dialogs/ChatScreenDialog$Unasked;

    const-string v1, "Unasked"

    const v2, 0x49e6275

    invoke-direct {v0, v2, v1}, Lg51/b;-><init>(ILjava/lang/String;)V

    sput-object v0, Lcom/anthropic/claude/chat/dialogs/ChatScreenDialog$Unasked;->INSTANCE:Lcom/anthropic/claude/chat/dialogs/ChatScreenDialog$Unasked;

    return-void
.end method
