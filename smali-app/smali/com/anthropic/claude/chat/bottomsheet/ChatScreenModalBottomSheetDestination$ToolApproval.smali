.class public final Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ToolApproval;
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
    name = "ToolApproval"
.end annotation


# static fields
.field public static final L:Lk32/d1; = null

.field public static final a:Ljava/lang/String; = "com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination.ToolApproval\ntoolName\ndisplayContent\nattribution\ntoolUseId\napprovalKey\nhasAllowAlways\nnotices\noffersAllowDuringCall\nc:T:?M:M:V\u00e9\u00ea:Vm8?#0:Zl[T:Z"


# instance fields
.field public final B:Ljava/lang/String;

.field public final C:Lc91/c1;

.field public final D:Lk09/nf;

.field public final F:Ljava/lang/String;

.field public final G:Ljava/lang/String;

.field public final H:Z

.field public final J:Ljava/util/List;

.field public final K:Z


# direct methods
.method public constructor <init>(Lc91/c1;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lk09/nf;ZZ)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ToolApproval;->B:Ljava/lang/String;

    iput-object p1, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ToolApproval;->C:Lc91/c1;

    iput-object p6, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ToolApproval;->D:Lk09/nf;

    iput-object p3, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ToolApproval;->F:Ljava/lang/String;

    iput-object p4, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ToolApproval;->G:Ljava/lang/String;

    iput-boolean p7, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ToolApproval;->H:Z

    iput-object p5, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ToolApproval;->J:Ljava/util/List;

    iput-boolean p8, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ToolApproval;->K:Z

    return-void
.end method

.method public static a(ILjava/lang/Object;)Ljava/lang/Object;
    .locals 1

    sget-object v0, Lk32/d0;->B:Lk32/d0;

    return-object v0
.end method
