.class public interface abstract Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lg32/j;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ApprovalDiffDetail;,
        Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$AttachmentMedia;,
        Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$AttachmentOffice;,
        Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$AttachmentOptions;,
        Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$AttachmentPdf;,
        Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$AttachmentText;,
        Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$AttachmentViewer;,
        Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$AttachmentWebPage;,
        Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$BackgroundShellOutput;,
        Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$BackgroundTasksDetail;,
        Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$BackgroundWorkflow;,
        Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$BuyCredits;,
        Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ChannelEvents;,
        Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ChannelMessage;,
        Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$Closed;,
        Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$CollapsedToolCalls;,
        Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ConnectorAccountKind;,
        Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ConnectorDirectory;,
        Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ConnectorDirectoryDetail;,
        Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ConnectorDirectoryDetailById;,
        Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ConnectorDirectoryNames;,
        Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$Connectors;,
        Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$DiffBaseSelection;,
        Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$DiffCommitSelection;,
        Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$DiffView;,
        Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$EffortSelection;,
        Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$FullMessage;,
        Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$InitChecklist;,
        Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$LaunchOption;,
        Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ModelSelection;,
        Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$NextStepRecordDetail;,
        Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$PermissionModeSelection;,
        Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$PlanView;,
        Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ReceivedMessageDetail;,
        Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$RenderedRead;,
        Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ScheduleTaskDetails;,
        Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$SelectText;,
        Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$SessionArtifacts;,
        Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$SessionDebugDetails;,
        Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$SessionDetails;,
        Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$SessionPullRequests;,
        Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$SessionRepositories;,
        Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$SessionStatus;,
        Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ShareSession;,
        Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$SideChat;,
        Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$StepPage;,
        Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$TagValues;,
        Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$Tags;,
        Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$TaskDetail;,
        Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$TaskList;,
        Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ToolCallDetail;,
        Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ToolCallRunDetail;,
        Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$Usage;,
        Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ViewCode;,
        Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ViewThinking;,
        Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$WaitingMessages;,
        Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$WorkspaceFile;
    }
.end annotation


# virtual methods
.method public B()I
    .locals 1

    const/4 v0, 0x2

    return v0
.end method
