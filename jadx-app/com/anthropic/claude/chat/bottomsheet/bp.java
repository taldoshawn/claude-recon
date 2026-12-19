package com.anthropic.claude.chat.bottomsheet;

import d98.b75;
import d98.zs;

/* JADX INFO: loaded from: classes.dex */
public abstract class bp {
    public static final ChatScreenModalBottomSheetDestination.PreviewBlob B(c84.cl clVar, String str, boolean z) {
        if (!d74.bm.C7(clVar)) {
            return null;
        }
        h34.w wVarCH = d74.bm.CH(clVar, z);
        String strConcat = clVar.C;
        if (strConcat.length() == 0) {
            strConcat = str.concat(".txt");
        }
        String str2 = clVar.B;
        Long l = clVar.H;
        if (wVarCH != h34.w.CF) {
            l = null;
        }
        String strHM = clVar.HM();
        String str3 = clVar.G;
        if (str3 == null) {
            str3 = strConcat;
        }
        return new ChatScreenModalBottomSheetDestination.PreviewBlob(new k26.bb(0, l, str2, strConcat, strHM, str3), wVarCH, d74.bm.C3(clVar));
    }

    public static final void C(l08.j jVar) {
        jVar.H(new e00.bl((byte) 9), new b75(new ChatScreenModalBottomSheetDestination[]{ChatScreenModalBottomSheetDestination.Closed.INSTANCE}, (byte) 21));
    }

    public static final d73.h D(e00.df dfVar) {
        int iW = zs.W(dfVar);
        if (iW == 0) {
            return ((e00.db) dfVar).BW();
        }
        if (iW != 1) {
            return null;
        }
        return ((e00.dc) dfVar).B();
    }

    public static final int F(ChatScreenModalBottomSheetDestination chatScreenModalBottomSheetDestination) {
        if ((chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.PreviewImage) || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.PreviewImages) || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.PreviewReplyFiles) || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.PreviewLocalImage) || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.PreviewDocument) || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.PreviewBlob) || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.PreviewUnknownFile) || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.PreviewAttachment) || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.PreviewSentAttachment) || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.PreviewProjectDocument) || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.PreviewPdf) || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.PreviewMedia) || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.ViewCode) || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.SessionPictures) || chatScreenModalBottomSheetDestination.equals(ChatScreenModalBottomSheetDestination.LinkedFile.INSTANCE)) {
            return 1;
        }
        if ((chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.ToolApproval) || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.LocalToolApproval) || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.CalendarsForCard) || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.ServerToolApproval) || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.ApprovalDiffDetail)) {
            return 2;
        }
        if (chatScreenModalBottomSheetDestination.equals(ChatScreenModalBottomSheetDestination.Closed.INSTANCE) || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.SelectText) || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.NotDelivered) || chatScreenModalBottomSheetDestination.equals(ChatScreenModalBottomSheetDestination.WaitingMessages.INSTANCE) || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.SessionEdits) || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.ChannelEvent) || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.ChannelEvents) || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.ReceivedMessage) || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.StartupChecklist) || chatScreenModalBottomSheetDestination.equals(ChatScreenModalBottomSheetDestination.SessionGitPills.INSTANCE) || chatScreenModalBottomSheetDestination.equals(ChatScreenModalBottomSheetDestination.TitleSheet.INSTANCE) || chatScreenModalBottomSheetDestination.equals(ChatScreenModalBottomSheetDestination.SessionDetails.INSTANCE) || chatScreenModalBottomSheetDestination.equals(ChatScreenModalBottomSheetDestination.SessionStatus.INSTANCE) || chatScreenModalBottomSheetDestination.equals(ChatScreenModalBottomSheetDestination.DebugDetails.INSTANCE) || chatScreenModalBottomSheetDestination.equals(ChatScreenModalBottomSheetDestination.BackgroundTasks.INSTANCE) || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.BackgroundTask) || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.Usage) || chatScreenModalBottomSheetDestination.equals(ChatScreenModalBottomSheetDestination.SessionShare.INSTANCE) || chatScreenModalBottomSheetDestination.equals(ChatScreenModalBottomSheetDestination.SideChat.INSTANCE) || chatScreenModalBottomSheetDestination.equals(ChatScreenModalBottomSheetDestination.PendingUploadNotDelivered.INSTANCE) || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.MarkupImage) || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.PreviewLink) || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.Feedback) || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.VoiceFeedback) || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.ReplyFeedback) || chatScreenModalBottomSheetDestination.equals(ChatScreenModalBottomSheetDestination.VoiceSettings.INSTANCE) || chatScreenModalBottomSheetDestination.equals(ChatScreenModalBottomSheetDestination.PrivacySettings.INSTANCE) || chatScreenModalBottomSheetDestination.equals(ChatScreenModalBottomSheetDestination.ConversationOutline.INSTANCE) || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.ViewSources) || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.ReplyLabelHelp) || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.ViewSkillInstructions) || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.ViewCombinedSources) || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.ViewResearchDetails) || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.ViewAllOutputs) || chatScreenModalBottomSheetDestination.equals(ChatScreenModalBottomSheetDestination.PublishedPages.INSTANCE) || chatScreenModalBottomSheetDestination.equals(ChatScreenModalBottomSheetDestination.LinkedComputer.INSTANCE) || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.Jobs) || chatScreenModalBottomSheetDestination.equals(ChatScreenModalBottomSheetDestination.KoreanMerchantNotice.INSTANCE) || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.Share) || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.VoiceWidgetMessage) || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.ViewCollapsedTools) || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.SshHelplines)) {
            return 3;
        }
        o80.k.X();
        return 0;
    }

    public static final boolean G(l08.j jVar) {
        return p70.q.H(l01.b.K(jVar), ChatScreenModalBottomSheetDestination.Closed.INSTANCE);
    }

    public static final void H(l08.j jVar, String str) {
        J(jVar, new ChatScreenModalBottomSheetDestination.BackgroundTask(str), new d99.c((byte) 20));
    }

    public static final boolean J(l08.j jVar, ChatScreenModalBottomSheetDestination chatScreenModalBottomSheetDestination, p69.g gVar) {
        p70.b2 b2Var = new p70.b2();
        l51.h.B9(jVar, new e0.cv(b2Var, chatScreenModalBottomSheetDestination, gVar, (byte) 11));
        return b2Var.CF;
    }

    public static final void K(l08.j jVar, ChatScreenModalBottomSheetDestination chatScreenModalBottomSheetDestination) {
        l51.h.B9(jVar, new e00.dn(chatScreenModalBottomSheetDestination, (byte) 0));
    }
}
