.class public interface abstract Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lg32/j;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ApprovalDiffDetail;,
        Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$BackgroundTask;,
        Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$BackgroundTasks;,
        Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$CalendarsForCard;,
        Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ChannelEvent;,
        Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ChannelEvents;,
        Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$Closed;,
        Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ConversationOutline;,
        Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$DebugDetails;,
        Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$Feedback;,
        Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$b;,
        Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$Jobs;,
        Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$KoreanMerchantNotice;,
        Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$LinkedComputer;,
        Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$LinkedFile;,
        Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$LocalToolApproval;,
        Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$MarkupImage;,
        Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$NotDelivered;,
        Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PendingUploadNotDelivered;,
        Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewAttachment;,
        Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewBlob;,
        Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewDocument;,
        Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewImage;,
        Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewImages;,
        Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewLink;,
        Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewLocalImage;,
        Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewMedia;,
        Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewPdf;,
        Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewProjectDocument;,
        Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewReplyFiles;,
        Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewSentAttachment;,
        Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewUnknownFile;,
        Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PrivacySettings;,
        Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PublishedPages;,
        Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ReceivedMessage;,
        Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ReplyFeedback;,
        Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ReplyLabelHelp;,
        Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$SelectText;,
        Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ServerToolApproval;,
        Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$SessionDetails;,
        Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$SessionEdits;,
        Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$SessionGitPills;,
        Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$SessionPictures;,
        Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$SessionShare;,
        Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$SessionStatus;,
        Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$Share;,
        Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$SideChat;,
        Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$SshHelplines;,
        Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$StartupChecklist;,
        Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$TitleSheet;,
        Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ToolApproval;,
        Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$Usage;,
        Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ViewAllOutputs;,
        Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ViewCode;,
        Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ViewCollapsedTools;,
        Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ViewCombinedSources;,
        Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ViewResearchDetails;,
        Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ViewSkillInstructions;,
        Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ViewSources;,
        Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$VoiceFeedback;,
        Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$VoiceSettings;,
        Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$VoiceWidgetMessage;,
        Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$WaitingMessages;
    }
.end annotation


# static fields
.field public static final B:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ApprovalDiffDetail; = null

.field public static final B0:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewDocument; = null

.field public static final B1:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewImage; = null

.field public static final B2:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewImages; = null

.field public static final B3:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewLink; = null

.field public static final B4:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewLocalImage; = null

.field public static final B5:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewMedia; = null

.field public static final B6:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewPdf; = null

.field public static final B7:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewProjectDocument; = null

.field public static final B8:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewReplyFiles; = null

.field public static final B9:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewSentAttachment; = null

.field public static final BB:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewUnknownFile; = null

.field public static final BC:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PrivacySettings; = null

.field public static final BD:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PublishedPages; = null

.field public static final BF:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ReceivedMessage; = null

.field public static final BG:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ReplyFeedback; = null

.field public static final BH:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ReplyLabelHelp; = null

.field public static final BJ:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$SelectText; = null

.field public static final BK:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ServerToolApproval; = null

.field public static final BL:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$SessionDetails; = null

.field public static final BM:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$SessionEdits; = null

.field public static final BN:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$SessionGitPills; = null

.field public static final BP:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$SessionPictures; = null

.field public static final BQ:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$SessionShare; = null

.field public static final BR:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$SessionStatus; = null

.field public static final BS:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$Share; = null

.field public static final BT:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$SideChat; = null

.field public static final BV:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$SshHelplines; = null

.field public static final BW:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$StartupChecklist; = null

.field public static final BX:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$TitleSheet; = null

.field public static final BZ:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ToolApproval; = null

.field public static final C:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$BackgroundTask; = null

.field public static final C0:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$Usage; = null

.field public static final C1:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ViewAllOutputs; = null

.field public static final C2:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ViewCode; = null

.field public static final C3:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ViewCollapsedTools; = null

.field public static final C4:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ViewCombinedSources; = null

.field public static final C5:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ViewResearchDetails; = null

.field public static final C6:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ViewSkillInstructions; = null

.field public static final C7:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ViewSources; = null

.field public static final C8:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$VoiceFeedback; = null

.field public static final C9:Lcom/anthropic/claude/chat/bottomsheet/bn; = null

.field public static final CB:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$VoiceSettings; = null

.field public static final CC:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$VoiceWidgetMessage; = null

.field public static final CD:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$WaitingMessages; = null

.field public static final D:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$BackgroundTasks; = null

.field public static final F:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$CalendarsForCard; = null

.field public static final G:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ChannelEvent; = null

.field public static final H:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ChannelEvents; = null

.field public static final J:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$Closed; = null

.field public static final K:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ConversationOutline; = null

.field public static final L:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$DebugDetails; = null

.field public static final M:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$Feedback; = null

.field public static final N:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$Jobs; = null

.field public static final P:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$KoreanMerchantNotice; = null

.field public static final Q:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$LinkedComputer; = null

.field public static final R:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$LinkedFile; = null

.field public static final S:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$LocalToolApproval; = null

.field public static final T:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$MarkupImage; = null

.field public static final V:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$NotDelivered; = null

.field public static final W:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PendingUploadNotDelivered; = null

.field public static final X:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewAttachment; = null

.field public static final Z:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewBlob; = null

.field public static final a:Ljava/lang/String; = "com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination\nsm0m1m2m3m4m5m6m7m8m9m:m;m<m=m>m?m@mAmBmCmDmEmFmGmHmImJmKmLmMmNmOmPmQmRmSmTmUmVmWmXmYmZm[m\\m]m^m_m`mambmcmdmemfmgmhmimj=mkmlmmmn"


# virtual methods
.method public B()I
    .locals 1

    const/4 v0, 0x1

    return v0
.end method
