.class public abstract Lcom/anthropic/claude/chat/bottomsheet/bp;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final B(Lc84/cl;Ljava/lang/String;Z)Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewBlob;
    .locals 8

    invoke-static {p0}, Ld74/bm;->C7(Lc84/cl;)Z

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x0

    return-object v0

    :cond_0
    invoke-static {p0, p2}, Ld74/bm;->CH(Lc84/cl;Z)Lh34/w;

    move-result-object v7

    iget-object v4, p0, Lc84/cl;->C:Ljava/lang/String;

    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_1

    const-string v0, ".txt"

    invoke-virtual {p1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    :cond_1
    iget-object v3, p0, Lc84/cl;->B:Ljava/lang/String;

    iget-object v2, p0, Lc84/cl;->H:Ljava/lang/Long;

    sget-object v0, Lh34/w;->CF:Lh34/w;

    if-eq v7, v0, :cond_2

    const/4 v2, 0x0

    :cond_2
    invoke-virtual {p0}, Lc84/cl;->HM()Ljava/lang/String;

    move-result-object v5

    iget-object v6, p0, Lc84/cl;->G:Ljava/lang/String;

    if-nez v6, :cond_3

    move-object v6, v4

    :cond_3
    new-instance v0, Lk26/bb;

    const/4 v1, 0x0

    invoke-direct/range {v0 .. v6}, Lk26/bb;-><init>(ILjava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    invoke-static {p0}, Ld74/bm;->C3(Lc84/cl;)Ljava/lang/String;

    move-result-object p0

    new-instance v1, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewBlob;

    invoke-direct {v1, v0, v7, p0}, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewBlob;-><init>(Lk26/bb;Lh34/w;Ljava/lang/String;)V

    return-object v1
.end method

.method public static final C(Ll08/j;)V
    .locals 3

    const/4 v0, 0x1

    new-array v0, v0, [Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination;

    sget-object v1, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$Closed;->INSTANCE:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$Closed;

    const/4 v2, 0x0

    aput-object v1, v0, v2

    new-instance v1, Ld98/b75;

    const/16 v2, 0x15

    invoke-direct {v1, v0, v2}, Ld98/b75;-><init>([Ljava/lang/Object;B)V

    new-instance v0, Le00/bl;

    const/16 v2, 0x9

    invoke-direct {v0, v2}, Le00/bl;-><init>(B)V

    invoke-virtual {p0, v0, v1}, Ll08/j;->H(Lp69/j;Lp69/g;)V

    return-void
.end method

.method public static final D(Le00/df;)Ld73/h;
    .locals 2

    invoke-static {p0}, Ld98/zs;->W(Le00/df;)I

    move-result v0

    if-eqz v0, :cond_1

    const/4 v1, 0x1

    if-eq v0, v1, :cond_0

    const/4 v0, 0x0

    return-object v0

    :cond_0
    check-cast p0, Le00/dc;

    invoke-virtual {p0}, Le00/dc;->B()Ld73/h;

    move-result-object v0

    return-object v0

    :cond_1
    check-cast p0, Le00/db;

    invoke-virtual {p0}, Le00/db;->BW()Ld73/h;

    move-result-object v0

    return-object v0
.end method

.method public static final F(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination;)I
    .locals 1

    instance-of v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewImage;

    if-nez v0, :cond_2

    instance-of v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewImages;

    if-nez v0, :cond_2

    instance-of v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewReplyFiles;

    if-nez v0, :cond_2

    instance-of v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewLocalImage;

    if-nez v0, :cond_2

    instance-of v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewDocument;

    if-nez v0, :cond_2

    instance-of v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewBlob;

    if-nez v0, :cond_2

    instance-of v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewUnknownFile;

    if-nez v0, :cond_2

    instance-of v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewAttachment;

    if-nez v0, :cond_2

    instance-of v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewSentAttachment;

    if-nez v0, :cond_2

    instance-of v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewProjectDocument;

    if-nez v0, :cond_2

    instance-of v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewPdf;

    if-nez v0, :cond_2

    instance-of v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewMedia;

    if-nez v0, :cond_2

    instance-of v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ViewCode;

    if-nez v0, :cond_2

    instance-of v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$SessionPictures;

    if-nez v0, :cond_2

    sget-object v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$LinkedFile;->INSTANCE:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$LinkedFile;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    instance-of v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ToolApproval;

    if-nez v0, :cond_1

    instance-of v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$LocalToolApproval;

    if-nez v0, :cond_1

    instance-of v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$CalendarsForCard;

    if-nez v0, :cond_1

    instance-of v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ServerToolApproval;

    if-nez v0, :cond_1

    instance-of v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ApprovalDiffDetail;

    if-nez v0, :cond_1

    sget-object v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$Closed;->INSTANCE:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$Closed;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    instance-of v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$SelectText;

    if-nez v0, :cond_0

    instance-of v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$NotDelivered;

    if-nez v0, :cond_0

    sget-object v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$WaitingMessages;->INSTANCE:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$WaitingMessages;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    instance-of v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$SessionEdits;

    if-nez v0, :cond_0

    instance-of v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ChannelEvent;

    if-nez v0, :cond_0

    instance-of v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ChannelEvents;

    if-nez v0, :cond_0

    instance-of v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ReceivedMessage;

    if-nez v0, :cond_0

    instance-of v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$StartupChecklist;

    if-nez v0, :cond_0

    sget-object v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$SessionGitPills;->INSTANCE:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$SessionGitPills;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    sget-object v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$TitleSheet;->INSTANCE:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$TitleSheet;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    sget-object v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$SessionDetails;->INSTANCE:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$SessionDetails;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    sget-object v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$SessionStatus;->INSTANCE:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$SessionStatus;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    sget-object v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$DebugDetails;->INSTANCE:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$DebugDetails;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    sget-object v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$BackgroundTasks;->INSTANCE:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$BackgroundTasks;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    instance-of v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$BackgroundTask;

    if-nez v0, :cond_0

    instance-of v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$Usage;

    if-nez v0, :cond_0

    sget-object v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$SessionShare;->INSTANCE:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$SessionShare;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    sget-object v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$SideChat;->INSTANCE:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$SideChat;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    sget-object v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PendingUploadNotDelivered;->INSTANCE:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PendingUploadNotDelivered;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    instance-of v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$MarkupImage;

    if-nez v0, :cond_0

    instance-of v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewLink;

    if-nez v0, :cond_0

    instance-of v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$Feedback;

    if-nez v0, :cond_0

    instance-of v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$VoiceFeedback;

    if-nez v0, :cond_0

    instance-of v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ReplyFeedback;

    if-nez v0, :cond_0

    sget-object v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$VoiceSettings;->INSTANCE:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$VoiceSettings;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    sget-object v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PrivacySettings;->INSTANCE:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PrivacySettings;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    sget-object v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ConversationOutline;->INSTANCE:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ConversationOutline;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    instance-of v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ViewSources;

    if-nez v0, :cond_0

    instance-of v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ReplyLabelHelp;

    if-nez v0, :cond_0

    instance-of v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ViewSkillInstructions;

    if-nez v0, :cond_0

    instance-of v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ViewCombinedSources;

    if-nez v0, :cond_0

    instance-of v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ViewResearchDetails;

    if-nez v0, :cond_0

    instance-of v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ViewAllOutputs;

    if-nez v0, :cond_0

    sget-object v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PublishedPages;->INSTANCE:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PublishedPages;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    sget-object v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$LinkedComputer;->INSTANCE:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$LinkedComputer;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    instance-of v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$Jobs;

    if-nez v0, :cond_0

    sget-object v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$KoreanMerchantNotice;->INSTANCE:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$KoreanMerchantNotice;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    instance-of v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$Share;

    if-nez v0, :cond_0

    instance-of v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$VoiceWidgetMessage;

    if-nez v0, :cond_0

    instance-of v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ViewCollapsedTools;

    if-nez v0, :cond_0

    instance-of p0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$SshHelplines;

    if-nez p0, :cond_0

    invoke-static {}, Lo80/k;->X()V

    const/4 v0, 0x0

    return v0

    :cond_0
    const/4 v0, 0x3

    return v0

    :cond_1
    const/4 v0, 0x2

    return v0

    :cond_2
    const/4 v0, 0x1

    return v0
.end method

.method public static final G(Ll08/j;)Z
    .locals 1

    invoke-static {p0}, Ll01/b;->K(Ll08/j;)Ljava/lang/Object;

    move-result-object p0

    sget-object v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$Closed;->INSTANCE:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$Closed;

    invoke-static {p0, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    return v0
.end method

.method public static final H(Ll08/j;Ljava/lang/String;)V
    .locals 3

    new-instance v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$BackgroundTask;

    invoke-direct {v0, p1}, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$BackgroundTask;-><init>(Ljava/lang/String;)V

    new-instance v1, Ld99/c;

    const/16 v2, 0x14

    invoke-direct {v1, v2}, Ld99/c;-><init>(B)V

    invoke-static {p0, v0, v1}, Lcom/anthropic/claude/chat/bottomsheet/bp;->J(Ll08/j;Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination;Lp69/g;)Z

    return-void
.end method

.method public static final J(Ll08/j;Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination;Lp69/g;)Z
    .locals 3

    new-instance v0, Lp70/b2;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    new-instance v1, Le0/cv;

    const/16 v2, 0xb

    invoke-direct {v1, v0, p1, p2, v2}, Le0/cv;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {p0, v1}, Ll51/h;->B9(Ll51/g;Lp69/g;)V

    iget-boolean v0, v0, Lp70/b2;->CF:Z

    return v0
.end method

.method public static final K(Ll08/j;Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination;)V
    .locals 2

    new-instance v0, Le00/dn;

    const/4 v1, 0x0

    invoke-direct {v0, p1, v1}, Le00/dn;-><init>(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination;B)V

    invoke-static {p0, v0}, Ll51/h;->B9(Ll51/g;Lp69/g;)V

    return-void
.end method
