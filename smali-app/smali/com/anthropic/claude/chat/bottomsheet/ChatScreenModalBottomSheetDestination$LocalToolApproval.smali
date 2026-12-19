.class public final Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$LocalToolApproval;
.super Lg51/c;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination;
.implements Lcom/anthropic/claude/core/logging/UntrackedDestination;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "LocalToolApproval"
.end annotation


# static fields
.field public static final a:Ljava/lang/String; = "com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination.LocalToolApproval\ntoolName\ntoolInput\ntoolPreviewInfo\ntoolUseId\nmessageId\nfromVoice\nc:T:?T:M:V\u00e9\u00ea:V\u00c8?\u00c7zZ"


# instance fields
.field public final B:Ljava/lang/String;

.field public final C:Ljava/lang/String;

.field public final D:Lk09/m7;

.field public final F:Ljava/lang/String;

.field public final G:Ljava/lang/String;

.field public final H:Z


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Lk09/m7;Ljava/lang/String;Ljava/lang/String;Z)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$LocalToolApproval;->B:Ljava/lang/String;

    iput-object p2, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$LocalToolApproval;->C:Ljava/lang/String;

    iput-object p3, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$LocalToolApproval;->D:Lk09/m7;

    iput-object p4, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$LocalToolApproval;->F:Ljava/lang/String;

    iput-object p5, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$LocalToolApproval;->G:Ljava/lang/String;

    iput-boolean p6, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$LocalToolApproval;->H:Z

    return-void
.end method
