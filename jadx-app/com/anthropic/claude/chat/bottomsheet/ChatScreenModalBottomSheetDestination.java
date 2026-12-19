package com.anthropic.claude.chat.bottomsheet;

import c70.pk;
import c70.wq;
import com.anthropic.claude.core.logging.EmptyDestination;
import com.anthropic.claude.core.logging.UntrackedDestination;
import f88.mz;
import java.util.List;
import k09.lq;
import k09.m7;
import k09.nf;

/* JADX INFO: loaded from: classes.dex */
public interface ChatScreenModalBottomSheetDestination extends g32.j {
    public static final ApprovalDiffDetail B = null;
    public static final PreviewDocument B0 = null;
    public static final PreviewImage B1 = null;
    public static final PreviewImages B2 = null;
    public static final PreviewLink B3 = null;
    public static final PreviewLocalImage B4 = null;
    public static final PreviewMedia B5 = null;
    public static final PreviewPdf B6 = null;
    public static final PreviewProjectDocument B7 = null;
    public static final PreviewReplyFiles B8 = null;
    public static final PreviewSentAttachment B9 = null;
    public static final PreviewUnknownFile BB = null;
    public static final PrivacySettings BC = null;
    public static final PublishedPages BD = null;
    public static final ReceivedMessage BF = null;
    public static final ReplyFeedback BG = null;
    public static final ReplyLabelHelp BH = null;
    public static final SelectText BJ = null;
    public static final ServerToolApproval BK = null;
    public static final SessionDetails BL = null;
    public static final SessionEdits BM = null;
    public static final SessionGitPills BN = null;
    public static final SessionPictures BP = null;
    public static final SessionShare BQ = null;
    public static final SessionStatus BR = null;
    public static final Share BS = null;
    public static final SideChat BT = null;
    public static final SshHelplines BV = null;
    public static final StartupChecklist BW = null;
    public static final TitleSheet BX = null;
    public static final ToolApproval BZ = null;
    public static final BackgroundTask C = null;
    public static final Usage C0 = null;
    public static final ViewAllOutputs C1 = null;
    public static final ViewCode C2 = null;
    public static final ViewCollapsedTools C3 = null;
    public static final ViewCombinedSources C4 = null;
    public static final ViewResearchDetails C5 = null;
    public static final ViewSkillInstructions C6 = null;
    public static final ViewSources C7 = null;
    public static final VoiceFeedback C8 = null;
    public static final bn C9 = null;
    public static final VoiceSettings CB = null;
    public static final VoiceWidgetMessage CC = null;
    public static final WaitingMessages CD = null;
    public static final BackgroundTasks D = null;
    public static final CalendarsForCard F = null;
    public static final ChannelEvent G = null;
    public static final ChannelEvents H = null;
    public static final Closed J = null;
    public static final ConversationOutline K = null;
    public static final DebugDetails L = null;
    public static final Feedback M = null;
    public static final Jobs N = null;
    public static final KoreanMerchantNotice P = null;
    public static final LinkedComputer Q = null;
    public static final LinkedFile R = null;
    public static final LocalToolApproval S = null;
    public static final MarkupImage T = null;
    public static final NotDelivered V = null;
    public static final PendingUploadNotDelivered W = null;
    public static final PreviewAttachment X = null;
    public static final PreviewBlob Z = null;
    public static final String a = "com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination\nsm0m1m2m3m4m5m6m7m8m9m:m;m<m=m>m?m@mAmBmCmDmEmFmGmHmImJmKmLmMmNmOmPmQmRmSmTmUmVmWmXmYmZm[m\\m]m^m_m`mambmcmdmemfmgmhmimj=mkmlmmmn";

    public static final class ApprovalDiffDetail extends g51.c implements ChatScreenModalBottomSheetDestination {
        public static final k32.cj C = null;
        public static final String a = "com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination.ApprovalDiffDetail\nid\nc:Vm1#0";
        public final String B;

        public ApprovalDiffDetail(String str) {
            this.B = str;
        }

        public static Object a(int i, Object obj) {
            return k32.ch.B;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class BackgroundTask extends g51.c implements ChatScreenModalBottomSheetDestination {
        public static final String a = "com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination.BackgroundTask\ntaskId\nc:T";
        public final String B;

        public BackgroundTask(String str) {
            this.B = str;
        }

        public final String B38() {
            return this.B;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class BackgroundTasks extends g51.b implements ChatScreenModalBottomSheetDestination {
        public static final BackgroundTasks INSTANCE = new BackgroundTasks(-133265082, null);
        public static final String a = "com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination.BackgroundTasks\no";

        @Override // g51.b
        public final String toString() {
            return "BackgroundTasks";
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class CalendarsForCard extends g51.c implements ChatScreenModalBottomSheetDestination, UntrackedDestination {
        public static final String a = "com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination.CalendarsForCard\ntoolUseId\ntoolInput\nallow\nc:Véê:T:?M";
        public final String B;
        public final String C;
        public final d08.c9 D;

        public CalendarsForCard(String str, String str2, d08.c9 c9Var) {
            this.B = str;
            this.C = str2;
            this.D = c9Var;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class ChannelEvent extends g51.c implements ChatScreenModalBottomSheetDestination {
        public static final String a = "com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination.ChannelEvent\nmessageId\nstacked\nc:VÈÇzZ";
        public final String B;
        public final boolean C;

        public ChannelEvent(String str, boolean z) {
            this.B = str;
            this.C = z;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class ChannelEvents extends g51.c implements ChatScreenModalBottomSheetDestination {
        public static final String a = "com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination.ChannelEvents\nmessageIds\nc:[Ç";
        public final List B;

        public ChannelEvents(List list) {
            this.B = list;
        }
    }

    public static final class Closed extends g51.b implements ChatScreenModalBottomSheetDestination, EmptyDestination {
        public static final Closed INSTANCE = new Closed(-450800538, null);
        public static final String a = "com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination.Closed\no";

        @Override // g51.b
        public final String toString() {
            return "Closed";
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class ConversationOutline extends g51.b implements ChatScreenModalBottomSheetDestination {
        public static final ConversationOutline INSTANCE = new ConversationOutline(-1081479803, null);
        public static final String a = "com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination.ConversationOutline\no";

        @Override // g51.b
        public final String toString() {
            return "ConversationOutline";
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class DebugDetails extends g51.b implements ChatScreenModalBottomSheetDestination {
        public static final DebugDetails INSTANCE = new DebugDetails(61968361, null);
        public static final String a = "com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination.DebugDetails\no";

        @Override // g51.b
        public final String toString() {
            return "DebugDetails";
        }
    }

    public static final class Jobs implements ChatScreenModalBottomSheetDestination {
        public static final String a = "com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination.Jobs\njob\nc:?T";
        public final String B;

        public Jobs(String str) {
            this.B = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Jobs) && p70.q.H(this.B, ((Jobs) obj).B);
        }

        public final int hashCode() {
            String str = this.B;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class KoreanMerchantNotice extends g51.b implements ChatScreenModalBottomSheetDestination {
        public static final KoreanMerchantNotice INSTANCE = new KoreanMerchantNotice(-945334690, null);
        public static final String a = "com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination.KoreanMerchantNotice\no";

        @Override // g51.b
        public final String toString() {
            return "KoreanMerchantNotice";
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class LinkedComputer extends g51.b implements ChatScreenModalBottomSheetDestination {
        public static final LinkedComputer INSTANCE = new LinkedComputer(308361550, null);
        public static final String a = "com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination.LinkedComputer\no";

        @Override // g51.b
        public final String toString() {
            return "LinkedComputer";
        }
    }

    public static final class LinkedFile extends g51.b implements ChatScreenModalBottomSheetDestination {
        public static final LinkedFile INSTANCE = new LinkedFile(-590692049, null);
        public static final String a = "com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination.LinkedFile\no";

        @Override // g51.b
        public final String toString() {
            return "LinkedFile";
        }
    }

    public static final class LocalToolApproval extends g51.c implements ChatScreenModalBottomSheetDestination, UntrackedDestination {
        public static final String a = "com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination.LocalToolApproval\ntoolName\ntoolInput\ntoolPreviewInfo\ntoolUseId\nmessageId\nfromVoice\nc:T:?T:M:Véê:VÈ?ÇzZ";
        public final String B;
        public final String C;
        public final m7 D;
        public final String F;
        public final String G;
        public final boolean H;

        public LocalToolApproval(String str, String str2, m7 m7Var, String str3, String str4, boolean z) {
            this.B = str;
            this.C = str2;
            this.D = m7Var;
            this.F = str3;
            this.G = str4;
            this.H = z;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class MarkupImage extends g51.c implements ChatScreenModalBottomSheetDestination {
        public static final String a = "com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination.MarkupImage\nsource\nstacked\nreplacesChip\nreplacesUpload\nheldForSend\nstandInCacheKey\nc:MzZn?TnVÔ?ËzZn?T";
        public final e00.dm B;
        public final boolean C;
        public final String D;
        public final String F;
        public final boolean G;
        public final String H;

        public MarkupImage(e00.dm dmVar, boolean z, String str, String str2, boolean z8, String str3, int i) {
            z = (i & 2) != 0 ? false : z;
            str = (i & 4) != 0 ? null : str;
            str2 = (i & 8) != 0 ? null : str2;
            z8 = (i & 16) != 0 ? false : z8;
            str3 = (i & 32) != 0 ? null : str3;
            this.B = dmVar;
            this.C = z;
            this.D = str;
            this.F = str2;
            this.G = z8;
            this.H = str3;
        }

        public final String toString() {
            return wq.M("MarkupImage(stacked=", ")", this.C);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class NotDelivered extends g51.c implements ChatScreenModalBottomSheetDestination {
        public static final String a = "com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination.NotDelivered\nmessageId\nc:VÈÇ";
        public final String B;

        public NotDelivered(String str) {
            this.B = str;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class PendingUploadNotDelivered extends g51.b implements ChatScreenModalBottomSheetDestination {
        public static final PendingUploadNotDelivered INSTANCE = new PendingUploadNotDelivered(384700495, null);
        public static final String a = "com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination.PendingUploadNotDelivered\no";

        @Override // g51.b
        public final String toString() {
            return "PendingUploadNotDelivered";
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class PreviewAttachment extends g51.c implements ChatScreenModalBottomSheetDestination {
        public static final String a = "com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination.PreviewAttachment\nlocalId\nc:T";
        public final String B;

        public PreviewAttachment(String str) {
            this.B = str;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static final class PreviewDocument extends g51.c implements ChatScreenModalBottomSheetDestination {
        public static final c84.cm C = null;
        public static final String a = "com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination.PreviewDocument\nfile\nc:m1";
        public final c84.cn B;

        public PreviewDocument(c84.cn cnVar) {
            this.B = cnVar;
        }

        public final c84.cn B38() {
            return this.B;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class PreviewImages implements ChatScreenModalBottomSheetDestination {
        public static final b D = null;
        public static final String a = "com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination.PreviewImages\npages\ninitialIndex\nc:[m2:I";
        public final List B;
        public final int C;

        public PreviewImages(int i, List list) {
            this.B = list;
            this.C = i;
        }

        public static PreviewImages C(PreviewImages previewImages, int i) {
            return new PreviewImages(i, previewImages.B);
        }

        public final int D() {
            return this.C;
        }

        public final List F() {
            return this.B;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PreviewImages)) {
                return false;
            }
            PreviewImages previewImages = (PreviewImages) obj;
            return p70.q.H(this.B, previewImages.B) && this.C == previewImages.C;
        }

        public final int hashCode() {
            return (this.B.hashCode() * 31) + Integer.hashCode(this.C);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class PreviewLink extends g51.c implements ChatScreenModalBottomSheetDestination {
        public static final String a = "com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination.PreviewLink\nsource\nurl\nc:Mn?T";
        public final lq B;
        public final String C;

        public PreviewLink(lq lqVar, String str) {
            this.B = lqVar;
            this.C = str;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class PreviewLocalImage extends g51.c implements ChatScreenModalBottomSheetDestination {
        public static final b F = null;
        public static final String a = "com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination.PreviewLocalImage\npages\ninitialIndex\nstacked\nc:[m3zIzZ";
        public final List B;
        public final int C;
        public final boolean D;

        public static final class b extends g51.c {
            public static final c84.cr H = null;
            public static final String a = "com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination.PreviewLocalImage.Page\nuriString\ncacheKey\nlocalId\nupload\nuploadEditable\nc:?T:Tn?Tn?m5zZ";
            public final String B;
            public final String C;
            public final String D;
            public final c84.cs F;
            public final boolean G;

            public b(String str, String str2, String str3, c84.cs csVar, boolean z) {
                this.B = str;
                this.C = str2;
                this.D = str3;
                this.F = csVar;
                this.G = z;
            }
        }

        public PreviewLocalImage(int i, int i24, List list) {
            i = (i24 & 2) != 0 ? 0 : i;
            boolean z = (i24 & 4) == 0;
            this.B = list;
            this.C = i;
            this.D = z;
        }

        public final String toString() {
            int size = this.B.size();
            int i = this.C;
            return e57.j.D(c68.p.R("PreviewLocalImage(pageCount=", size, i, ", initialIndex=", ", stacked="), this.D, ")");
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class PreviewMedia extends g51.c implements ChatScreenModalBottomSheetDestination {
        public static final String a = "com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination.PreviewMedia\nfile\ndownloadSource\ncouldOpenBesideTheChat\nc:M:MzZ";
        public final d73.h B;
        public final pk C;
        public final boolean D;

        public PreviewMedia(d73.h hVar, pk pkVar, boolean z) {
            this.B = hVar;
            this.C = pkVar;
            this.D = z;
        }

        public final boolean B38() {
            return this.D;
        }

        public final d73.h BW() {
            return this.B;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class PreviewPdf extends g51.c implements ChatScreenModalBottomSheetDestination {
        public static final String a = "com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination.PreviewPdf\nallowDownload\nfile\nczZ:M";
        public final boolean B;
        public final d73.h C;

        public PreviewPdf(d73.h hVar, boolean z) {
            this.B = z;
            this.C = hVar;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class PreviewProjectDocument extends g51.c implements ChatScreenModalBottomSheetDestination {
        public static final k32.dl F = null;
        public static final String a = "com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination.PreviewProjectDocument\nprojectId\ndocId\ntitle\nc:VÏÐ:Vm3#0:T";
        public final String B;
        public final String C;
        public final String D;

        public PreviewProjectDocument(String str, String str2, String str3) {
            this.B = str;
            this.C = str2;
            this.D = str3;
        }

        public static Object a(int i, Object obj) {
            return k32.dk.B;
        }

        public final String toString() {
            return g32.k.C(this);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class PreviewReplyFiles extends g51.c implements ChatScreenModalBottomSheetDestination {
        public static final bl D = null;
        public static final String a = "com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination.PreviewReplyFiles\npages\ninitialIndex\nc:[m2:I";
        public final List B;
        public final int C;

        public PreviewReplyFiles(int i, List list) {
            this.B = list;
            this.C = i;
        }

        public static PreviewReplyFiles B38(PreviewReplyFiles previewReplyFiles, int i) {
            return new PreviewReplyFiles(i, previewReplyFiles.B);
        }

        public final String toString() {
            return e8.l.V("PreviewReplyFiles(pageCount=", this.B.size(), this.C, ", initialIndex=", ")");
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class PreviewSentAttachment extends g51.c implements ChatScreenModalBottomSheetDestination {
        public static final String a = "com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination.PreviewSentAttachment\nmessageId\nattachmentIndex\nfileName\nc:VÈÇ:I:?T";
        public final String B;
        public final int C;
        public final String D;

        public PreviewSentAttachment(String str, int i, String str2) {
            this.B = str;
            this.C = i;
            this.D = str2;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class PreviewUnknownFile extends g51.c implements ChatScreenModalBottomSheetDestination {
        public static final c84.d1 C = null;
        public static final String a = "com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination.PreviewUnknownFile\nfile\nc:m1";
        public final c84.d2 B;

        public PreviewUnknownFile(c84.d2 d2Var) {
            this.B = d2Var;
        }
    }

    public static final class PrivacySettings extends g51.b implements ChatScreenModalBottomSheetDestination {
        public static final PrivacySettings INSTANCE = new PrivacySettings(1066631697, null);
        public static final String a = "com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination.PrivacySettings\no";

        @Override // g51.b
        public final String toString() {
            return "PrivacySettings";
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class PublishedPages extends g51.b implements ChatScreenModalBottomSheetDestination {
        public static final PublishedPages INSTANCE = new PublishedPages(1662729072, null);
        public static final String a = "com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination.PublishedPages\no";

        @Override // g51.b
        public final String toString() {
            return "PublishedPages";
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class ReceivedMessage extends g51.c implements ChatScreenModalBottomSheetDestination {
        public static final String a = "com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination.ReceivedMessage\nreplyId\nindex\nc:VÈÇ:I";
        public final String B;
        public final int C;

        public ReceivedMessage(String str, int i) {
            this.B = str;
            this.C = i;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class ReplyFeedback extends g51.c implements ChatScreenModalBottomSheetDestination, UntrackedDestination {
        public static final String a = "com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination.ReplyFeedback\nmessageId\nc:VÈÇ";
        public final String B;

        public ReplyFeedback(String str) {
            this.B = str;
        }

        public final String toString() {
            return g32.k.C(this);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class ReplyLabelHelp extends g51.c implements ChatScreenModalBottomSheetDestination, UntrackedDestination {
        public static final String a = "com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination.ReplyLabelHelp\nversion\nc:T";
        public final String B;

        public ReplyLabelHelp(String str) {
            this.B = str;
        }

        public final String toString() {
            return g32.k.C(this);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class SelectText extends g51.c implements ChatScreenModalBottomSheetDestination {
        public static final String a = "com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination.SelectText\nmessageId\nc:VÈÇ";
        public final String B;

        public SelectText(String str) {
            this.B = str;
        }
    }

    public static final class ServerToolApproval extends g51.c implements ChatScreenModalBottomSheetDestination {
        public static final k32.cj D = null;
        public static final String a = "com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination.ServerToolApproval\nid\nfromVoice\nc:Vm2#0zZ";
        public final String B;
        public final boolean C;

        public ServerToolApproval(String str, boolean z) {
            this.B = str;
            this.C = z;
        }

        public static Object a(int i, Object obj) {
            return k32.ch.B;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class SessionDetails extends g51.b implements ChatScreenModalBottomSheetDestination {
        public static final SessionDetails INSTANCE = new SessionDetails(97053638, null);
        public static final String a = "com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination.SessionDetails\no";

        @Override // g51.b
        public final String toString() {
            return "SessionDetails";
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class SessionGitPills extends g51.b implements ChatScreenModalBottomSheetDestination {
        public static final SessionGitPills INSTANCE = new SessionGitPills(-1113493340, null);
        public static final String a = "com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination.SessionGitPills\no";

        @Override // g51.b
        public final String toString() {
            return "SessionGitPills";
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class SessionPictures extends g51.c implements ChatScreenModalBottomSheetDestination {
        public static final mz F = null;
        public static final String a = "com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination.SessionPictures\npictures\nindex\nstacked\nc:[m3:IzZ";
        public final List B;
        public final int C;
        public final boolean D;

        public SessionPictures(int i, List list, boolean z) {
            this.B = list;
            this.C = i;
            this.D = z;
        }

        public static SessionPictures B38(SessionPictures sessionPictures, int i) {
            return new SessionPictures(i, sessionPictures.B, false);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class SessionShare extends g51.b implements ChatScreenModalBottomSheetDestination {
        public static final SessionShare INSTANCE = new SessionShare(1198381667, null);
        public static final String a = "com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination.SessionShare\no";

        @Override // g51.b
        public final String toString() {
            return "SessionShare";
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class SessionStatus extends g51.b implements ChatScreenModalBottomSheetDestination {
        public static final SessionStatus INSTANCE = new SessionStatus(-1493789202, null);
        public static final String a = "com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination.SessionStatus\no";

        @Override // g51.b
        public final String toString() {
            return "SessionStatus";
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class Share extends g51.c implements ChatScreenModalBottomSheetDestination {
        public static final String a = "com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination.Share\nchatId\nmessageCount\nc:VÊÉ:I";
        public final String B;
        public final int C;

        public Share(String str, int i) {
            this.B = str;
            this.C = i;
        }
    }

    public static final class SideChat extends g51.b implements ChatScreenModalBottomSheetDestination {
        public static final SideChat INSTANCE = new SideChat(-303825463, null);
        public static final String a = "com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination.SideChat\no";

        @Override // g51.b
        public final String toString() {
            return "SideChat";
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class SshHelplines extends g51.c implements ChatScreenModalBottomSheetDestination, UntrackedDestination {
        public static final String a = "com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination.SshHelplines\nmessageId\nhelpline\nsurface\nc:VÈÇ:Mn?T";
        public final String B;
        public final c89.b C;
        public final String D;

        public SshHelplines(String str, c89.b bVar, String str2) {
            this.B = str;
            this.C = bVar;
            this.D = str2;
        }

        public final String toString() {
            return g32.k.C(this);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class StartupChecklist extends g51.c implements ChatScreenModalBottomSheetDestination {
        public static final String a = "com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination.StartupChecklist\nchecklist\nc:M";
        public final f88.pk B;

        public StartupChecklist(f88.pk pkVar) {
            this.B = pkVar;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class TitleSheet extends g51.b implements ChatScreenModalBottomSheetDestination {
        public static final TitleSheet INSTANCE = new TitleSheet(576940001, null);
        public static final String a = "com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination.TitleSheet\no";

        @Override // g51.b
        public final String toString() {
            return "TitleSheet";
        }
    }

    public static final class ToolApproval extends g51.c implements ChatScreenModalBottomSheetDestination {
        public static final k32.d1 L = null;
        public static final String a = "com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination.ToolApproval\ntoolName\ndisplayContent\nattribution\ntoolUseId\napprovalKey\nhasAllowAlways\nnotices\noffersAllowDuringCall\nc:T:?M:M:Véê:Vm8?#0:Zl[T:Z";
        public final String B;
        public final c91.c1 C;
        public final nf D;
        public final String F;
        public final String G;
        public final boolean H;
        public final List J;
        public final boolean K;

        public ToolApproval(c91.c1 c1Var, String str, String str2, String str3, List list, nf nfVar, boolean z, boolean z8) {
            this.B = str;
            this.C = c1Var;
            this.D = nfVar;
            this.F = str2;
            this.G = str3;
            this.H = z;
            this.J = list;
            this.K = z8;
        }

        public static Object a(int i, Object obj) {
            return k32.d0.B;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class ViewCode extends g51.c implements ChatScreenModalBottomSheetDestination {
        public static final String a = "com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination.ViewCode\ncode\nlanguage\nc:T:?T";
        public final String B;
        public final String C;

        public ViewCode(String str, String str2) {
            this.B = str;
            this.C = str2;
        }
    }

    public static final class ViewCollapsedTools extends g51.c implements ChatScreenModalBottomSheetDestination {
        public static final e65.c6 G = null;
        public static final String a = "com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination.ViewCollapsedTools\nblockIds\nopenBlockId\nstacked\nonlyTheseSteps\nc:[m4n?MzZzZ";
        public final List B;
        public final e65.c6 C;
        public final boolean D;
        public final boolean F;

        public ViewCollapsedTools(List list, e65.c6 c6Var, int i) {
            c6Var = (i & 2) != 0 ? null : c6Var;
            boolean z = (i & 4) == 0;
            boolean z8 = (i & 8) == 0;
            this.B = list;
            this.C = c6Var;
            this.D = z;
            this.F = z8;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class ViewCombinedSources extends g51.c implements ChatScreenModalBottomSheetDestination {
        public static final lq D = null;
        public static final String a = "com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination.ViewCombinedSources\ncitations\notherSources\nc:[m2:[m2";
        public final List B;
        public final List C;

        public ViewCombinedSources(List list, List list2) {
            this.B = list;
            this.C = list2;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class ViewResearchDetails extends g51.c implements ChatScreenModalBottomSheetDestination {
        public static final k32.dx C = null;
        public static final String a = "com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination.ViewResearchDetails\nresearchTaskId\nc:Vm1#0";
        public final String B;

        public ViewResearchDetails(String str) {
            this.B = str;
        }

        public static Object a(int i, Object obj) {
            return k32.dw.B;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class ViewSkillInstructions extends g51.c implements ChatScreenModalBottomSheetDestination {
        public static final String a = "com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination.ViewSkillInstructions\nblockId\nproposalIndex\nc:Mn?I";
        public final e65.c6 B;
        public final Integer C;

        public ViewSkillInstructions(e65.c6 c6Var, Integer num) {
            this.B = c6Var;
            this.C = num;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class ViewSources extends g51.c implements ChatScreenModalBottomSheetDestination {
        public static final String a = "com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination.ViewSources\ncitationId\nc:T";
        public final String B;

        public ViewSources(String str) {
            this.B = str;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class VoiceFeedback extends g51.c implements ChatScreenModalBottomSheetDestination {
        public static final byte JX = d89.lq.JZ;
        public final d89.lq B;

        public VoiceFeedback(d89.lq lqVar) {
            this.B = lqVar;
        }

        public final d89.lq B38() {
            return this.B;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class VoiceSettings extends g51.b implements ChatScreenModalBottomSheetDestination {
        public static final VoiceSettings INSTANCE = new VoiceSettings(1483919163, null);
        public static final String a = "com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination.VoiceSettings\no";

        @Override // g51.b
        public final String toString() {
            return "VoiceSettings";
        }
    }

    public static final class VoiceWidgetMessage extends g51.c implements ChatScreenModalBottomSheetDestination {
        public static final String a = "com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination.VoiceWidgetMessage\nid\nc:T";
        public final String B;

        public VoiceWidgetMessage(String str) {
            this.B = str;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class WaitingMessages extends g51.b implements ChatScreenModalBottomSheetDestination {
        public static final WaitingMessages INSTANCE = new WaitingMessages(-303717121, null);
        public static final String a = "com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination.WaitingMessages\no";

        @Override // g51.b
        public final String toString() {
            return "WaitingMessages";
        }
    }

    @Override // g32.j
    default int B() {
        return 1;
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class Feedback extends g51.c implements ChatScreenModalBottomSheetDestination {
        public static final String a = "com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination.Feedback\nmessageId\nfeedbackType\nisFeedbackTypeChangeable\nc:VÈÇ:?#0tZ";
        public final String B;
        public final c84.r C;
        public final boolean D;

        public Feedback(String str, c84.r rVar, boolean z) {
            this.B = str;
            this.C = rVar;
            this.D = z;
        }

        public static Object a(int i, Object obj) {
            return c84.s.F;
        }

        public /* synthetic */ Feedback(String str) {
            this(str, c84.r.FLAG_SAFETY_CLASSIFIER_FALSE_POSITIVE, false);
        }

        public /* synthetic */ Feedback(c84.r rVar, String str) {
            this(str, rVar, true);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class PreviewBlob extends g51.c implements ChatScreenModalBottomSheetDestination {
        public static final String a = "com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination.PreviewBlob\nfile\nbytes\ndownloadableReplyFile\ndownloadPath\nclaudeFile\nc:M:MzZnVä?æn?M";
        public final k26.bb B;
        public final h34.w C;
        public final boolean D;
        public final String F;
        public final d73.h G;

        public PreviewBlob(k26.bb bbVar, h34.w wVar, boolean z, String str, d73.h hVar) {
            this.B = bbVar;
            this.C = wVar;
            this.D = z;
            this.F = str;
            this.G = hVar;
        }

        public final h34.w B38() {
            return this.C;
        }

        public final d73.h B39() {
            return this.G;
        }

        public final k26.bb BW() {
            return this.B;
        }

        public final String HX() {
            return this.F;
        }

        public /* synthetic */ PreviewBlob(k26.bb bbVar, h34.w wVar, String str) {
            this(bbVar, wVar, false, str, null);
        }

        public /* synthetic */ PreviewBlob(k26.bb bbVar, h34.w wVar, boolean z, String str, d73.h hVar, int i) {
            this(bbVar, wVar, z, str, hVar);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class PreviewImage extends g51.c implements ChatScreenModalBottomSheetDestination {
        public static final String a = "com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination.PreviewImage\nimage\ntitle\ndownload\nshowBackButton\ndeliveredFileId\nc:Mn?Tn?MzZnVÔ?Ë";
        public final c84.cc B;
        public final String C;
        public final e00.df D;
        public final boolean F;
        public final String G;

        public /* synthetic */ PreviewImage(c84.cc ccVar, String str, e00.df dfVar, String str2, int i) {
            this(ccVar, str, (i & 4) != 0 ? null : dfVar, (i & 8) == 0, (i & 16) != 0 ? null : str2);
        }

        public static PreviewImage B39(PreviewImage previewImage) {
            return new PreviewImage(previewImage.B, previewImage.C, previewImage.D, false, previewImage.G);
        }

        public final b B38() {
            c84.cc ccVar = this.B;
            String str = this.C;
            e00.df dfVar = this.D;
            String str2 = this.G;
            if (str2 == null) {
                e00.db dbVar = dfVar instanceof e00.db ? (e00.db) dfVar : null;
                str2 = null;
                if (dbVar != null) {
                    d73.h hVar = dbVar.B;
                    d73.b4 b4Var = hVar instanceof d73.b4 ? (d73.b4) hVar : null;
                    if (b4Var != null) {
                        str2 = b4Var.C;
                    }
                }
            }
            return new b(ccVar, str, dfVar, str2, null);
        }

        public PreviewImage(c84.cc ccVar, String str, e00.df dfVar, boolean z, String str2) {
            this.B = ccVar;
            this.C = str;
            this.D = dfVar;
            this.F = z;
            this.G = str2;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class SessionEdits extends g51.c implements ChatScreenModalBottomSheetDestination {
        public static final String a = "com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination.SessionEdits\nentryPoint\nscrollToPath\nscrollToLine\nscrollToHeldId\nc:Mn?Tn?In?T";
        public final k26.bj B;
        public final String C;
        public final Integer D;
        public final String F;

        public /* synthetic */ SessionEdits(k26.bj bjVar, String str, Integer num, int i) {
            this(bjVar, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : num, (String) null);
        }

        public final boolean B38() {
            return this.B == k26.bj.CL;
        }

        public final String toString() {
            return wq.M("SessionEdits(scrolls=", ")", this.C != null);
        }

        public SessionEdits(k26.bj bjVar, String str, Integer num, String str2) {
            this.B = bjVar;
            this.C = str;
            this.D = num;
            this.F = str2;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class Usage extends g51.c implements ChatScreenModalBottomSheetDestination {
        public static final String a = "com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination.Usage\nopenedByMeter\nfromLimitPushOffer\nczZzZ";
        public final boolean B;
        public final boolean C;

        public Usage(boolean z, boolean z8) {
            this.B = z;
            this.C = z8;
        }

        public /* synthetic */ Usage(boolean z) {
            this(z, false);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class ViewAllOutputs implements ChatScreenModalBottomSheetDestination {
        public static final String a = "com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination.ViewAllOutputs\nopenedFromMenu\nreopenedAt\nczZn?M";
        public final boolean B;
        public final e00.b5 C;

        public /* synthetic */ ViewAllOutputs(int i) {
            this((i & 1) == 0, null);
        }

        public final boolean equals(Object obj) {
            return obj instanceof ViewAllOutputs;
        }

        public final int hashCode() {
            return 0;
        }

        public ViewAllOutputs(boolean z, e00.b5 b5Var) {
            this.B = z;
            this.C = b5Var;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class b {
        public static final String a = "com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination.ImagePage\nimage\ntitle\ndownload\nfileUuid\nsizeBytes\nc:Mn?Tn?MnVÔ?Ën?J";
        public final c84.cc B;
        public final String C;
        public final e00.df D;
        public final String F;
        public final Long G;

        public b(c84.cc ccVar, String str, e00.df dfVar, String str2, Long l) {
            this.B = ccVar;
            this.C = str;
            this.D = dfVar;
            this.F = str2;
            this.G = l;
        }

        public final MarkupImage B() {
            d73.h hVarD = bp.D(this.D);
            c84.cc ccVar = this.B;
            return new MarkupImage(hVarD != null ? new e00.dg(hVarD) : new e00.dl(ccVar, this.C), false, null, null, false, ccVar.G, 30);
        }

        /* JADX WARN: Code duplicated, block: B:21:0x0036  */
        public final boolean equals(Object obj) {
            boolean zEquals;
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (!p70.q.H(this.B, bVar.B) || !p70.q.H(this.C, bVar.C) || !p70.q.H(this.D, bVar.D)) {
                return false;
            }
            String str = this.F;
            String str2 = bVar.F;
            if (str == null) {
                zEquals = true;
                if (str2 != null) {
                    zEquals = false;
                }
            } else if (str2 != null) {
                zEquals = str.equals(str2);
            } else {
                zEquals = false;
            }
            return zEquals && p70.q.H(this.G, bVar.G);
        }

        public final int hashCode() {
            int iHashCode = this.B.hashCode() * 31;
            String str = this.C;
            int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
            e00.df dfVar = this.D;
            int iHashCode3 = (iHashCode2 + (dfVar != null ? dfVar.hashCode() : 0)) * 31;
            String str2 = this.F;
            int iHashCode4 = (iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31;
            Long l = this.G;
            return iHashCode4 + (l != null ? l.hashCode() : 0);
        }

        public /* synthetic */ b(c84.cc ccVar, String str, e00.df dfVar, String str2, Long l, int i) {
            this(ccVar, str, dfVar, str2, l);
        }
    }
}
