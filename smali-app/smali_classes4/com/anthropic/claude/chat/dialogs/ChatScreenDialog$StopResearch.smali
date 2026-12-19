.class public final Lcom/anthropic/claude/chat/dialogs/ChatScreenDialog$StopResearch;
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
    name = "StopResearch"
.end annotation


# static fields
.field public static final INSTANCE:Lcom/anthropic/claude/chat/dialogs/ChatScreenDialog$StopResearch;

.field public static final a:Ljava/lang/String; = "com.anthropic.claude.chat.dialogs.ChatScreenDialog.StopResearch\no"


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/anthropic/claude/chat/dialogs/ChatScreenDialog$StopResearch;

    const-string v1, "StopResearch"

    const v2, 0x383e0ce7

    invoke-direct {v0, v2, v1}, Lg51/b;-><init>(ILjava/lang/String;)V

    sput-object v0, Lcom/anthropic/claude/chat/dialogs/ChatScreenDialog$StopResearch;->INSTANCE:Lcom/anthropic/claude/chat/dialogs/ChatScreenDialog$StopResearch;

    return-void
.end method
