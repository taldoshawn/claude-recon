.class public final enum Lcom/anthropic/claude/chat/dialogs/b;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum CF:Lcom/anthropic/claude/chat/dialogs/b;

.field public static final enum CG:Lcom/anthropic/claude/chat/dialogs/b;

.field public static final enum CH:Lcom/anthropic/claude/chat/dialogs/b;

.field public static final enum CJ:Lcom/anthropic/claude/chat/dialogs/b;

.field public static final enum CK:Lcom/anthropic/claude/chat/dialogs/b;

.field public static final enum CL:Lcom/anthropic/claude/chat/dialogs/b;

.field public static final enum CM:Lcom/anthropic/claude/chat/dialogs/b;

.field public static final synthetic CN:[Lcom/anthropic/claude/chat/dialogs/b;

.field public static final a:Ljava/lang/String; = "com.anthropic.claude.chat.dialogs.ChatScreenDialog.EndIncognitoChat.Via\ne"


# direct methods
.method static constructor <clinit>()V
    .locals 9

    new-instance v0, Lcom/anthropic/claude/chat/dialogs/b;

    const-string v1, "Back"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/anthropic/claude/chat/dialogs/b;->CF:Lcom/anthropic/claude/chat/dialogs/b;

    new-instance v1, Lcom/anthropic/claude/chat/dialogs/b;

    const-string v2, "NewChat"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v1, Lcom/anthropic/claude/chat/dialogs/b;->CG:Lcom/anthropic/claude/chat/dialogs/b;

    new-instance v2, Lcom/anthropic/claude/chat/dialogs/b;

    const-string v3, "HostNew"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v2, Lcom/anthropic/claude/chat/dialogs/b;->CH:Lcom/anthropic/claude/chat/dialogs/b;

    new-instance v3, Lcom/anthropic/claude/chat/dialogs/b;

    const-string v4, "StagedNewChat"

    const/4 v5, 0x3

    invoke-direct {v3, v4, v5}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v3, Lcom/anthropic/claude/chat/dialogs/b;->CJ:Lcom/anthropic/claude/chat/dialogs/b;

    new-instance v4, Lcom/anthropic/claude/chat/dialogs/b;

    const-string v5, "Exit"

    const/4 v6, 0x4

    invoke-direct {v4, v5, v6}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v4, Lcom/anthropic/claude/chat/dialogs/b;->CK:Lcom/anthropic/claude/chat/dialogs/b;

    new-instance v5, Lcom/anthropic/claude/chat/dialogs/b;

    const-string v6, "NoticeNewChat"

    const/4 v7, 0x5

    invoke-direct {v5, v6, v7}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v5, Lcom/anthropic/claude/chat/dialogs/b;->CL:Lcom/anthropic/claude/chat/dialogs/b;

    new-instance v6, Lcom/anthropic/claude/chat/dialogs/b;

    const-string v7, "VoiceLimitNewChat"

    const/4 v8, 0x6

    invoke-direct {v6, v7, v8}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v6, Lcom/anthropic/claude/chat/dialogs/b;->CM:Lcom/anthropic/claude/chat/dialogs/b;

    filled-new-array/range {v0 .. v6}, [Lcom/anthropic/claude/chat/dialogs/b;

    move-result-object v0

    sput-object v0, Lcom/anthropic/claude/chat/dialogs/b;->CN:[Lcom/anthropic/claude/chat/dialogs/b;

    return-void
.end method

.method public static values()[Lcom/anthropic/claude/chat/dialogs/b;
    .locals 1

    sget-object v0, Lcom/anthropic/claude/chat/dialogs/b;->CN:[Lcom/anthropic/claude/chat/dialogs/b;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lcom/anthropic/claude/chat/dialogs/b;

    return-object v0
.end method
