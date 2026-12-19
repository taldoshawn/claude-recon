.class public final Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ViewSkillInstructions;
.super Lg51/c;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "ViewSkillInstructions"
.end annotation


# static fields
.field public static final a:Ljava/lang/String; = "com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination.ViewSkillInstructions\nblockId\nproposalIndex\nc:Mn?I"


# instance fields
.field public final B:Le65/c6;

.field public final C:Ljava/lang/Integer;


# direct methods
.method public constructor <init>(Le65/c6;Ljava/lang/Integer;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ViewSkillInstructions;->B:Le65/c6;

    iput-object p2, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ViewSkillInstructions;->C:Ljava/lang/Integer;

    return-void
.end method
