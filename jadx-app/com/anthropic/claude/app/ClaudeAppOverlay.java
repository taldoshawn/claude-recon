package com.anthropic.claude.app;

import c70.kq;
import c70.ml;
import c70.s9;
import c70.vc;
import c70.vh;
import com.anthropic.claude.code.remote.navigation.CodeSharedSession;
import com.anthropic.claude.code.remote.navigation.SessionRouterLoadingPage;
import com.anthropic.claude.core.logging.EmptyDestination;
import com.anthropic.claude.core.logging.UntrackedDestination;
import com.anthropic.claude.project.navigation.ProjectDetails;
import com.anthropic.claude.tandem.contract.PageOpening;
import com.anthropic.router.model.Destination;
import com.anthropic.router.model.Overlay;
import d68.gl;
import i70.d4;
import java.util.List;
import k32.bp;
import k32.bt;
import k32.bv;
import k32.d7;
import k32.d8;
import k32.d9;
import k58.dn;
import k65.c1;
import l04.fj;
import l04.fk;

/* JADX INFO: loaded from: classes.dex */
public interface ClaudeAppOverlay extends Overlay {
    public static final ArtifactInvitationPage B = null;
    public static final PlanSheetAtARefusedSend B0 = null;
    public static final QuietHoursNotice B1 = null;
    public static final ShareTargetChooser B2 = null;
    public static final UpgradeToProBottomSheet B3 = null;
    public static final ViewerAlone B4 = null;
    public static final ViewerCover B5 = null;
    public static final ZazzyCanyon B6 = null;
    public static final AuthenticatedWeb C = null;
    public static final ExperienceSpotlightSheet D = null;
    public static final ImageGalleryFullScreen F = null;
    public static final MemoryManageWeb G = null;
    public static final MemoryPreview H = null;
    public static final None J = null;
    public static final ProvidedPage K = null;
    public static final RipplingGarden L = null;
    public static final SharedChatFullScreen M = null;
    public static final ArtifactLinkViewer N = null;
    public static final CodeArtifactViewer P = null;
    public static final h Q = null;
    public static final BreakSuggestionSheet R = null;
    public static final BuyCreditsBottomSheet S = null;
    public static final CodeSessionFeedback T = null;
    public static final CreateEnvironment V = null;
    public static final FeedbackSheet W = null;
    public static final GroveNoticeBottomSheet X = null;
    public static final LeftPurchase Z = null;
    public static final String a = "com.anthropic.claude.app.ClaudeAppOverlay\nsm0m1m2m3m4m5m6m7m8m9m:m;=m<m=m>m?m@mAmBmCmDmEmFmGmHmImJ";

    public static final class ArtifactInvitationPage extends g51.c implements ClaudeAppOverlay {
        public static final k32.b5 C = null;
        public static final String a = "com.anthropic.claude.app.ClaudeAppOverlay.ArtifactInvitationPage\ninvite\nc:Vm1#0";
        public final String B;

        public ArtifactInvitationPage(String str) {
            this.B = str;
        }

        public static Object a(int i, Object obj) {
            return k32.b4.H;
        }

        @Override // com.anthropic.router.model.Overlay
        public final boolean C4() {
            return false;
        }

        @Override // com.anthropic.router.model.Overlay
        public final boolean JT() {
            return true;
        }
    }

    public static final class ArtifactLinkViewer extends g51.c implements ShellPlacedViewer {
        public static final String a = "ClaudeAppOverlay.ArtifactLinkViewer\nparams\nc:M";
        public final d66.f B;

        public ArtifactLinkViewer(d66.f fVar) {
            this.B = fVar;
        }

        @Override // com.anthropic.claude.app.ClaudeAppOverlay, com.anthropic.router.model.Overlay
        public final boolean DW() {
            return CH();
        }
    }

    public static final class BreakSuggestionSheet extends g51.b implements StaysUpOverLinks, UntrackedDestination {
        public static final BreakSuggestionSheet INSTANCE = new BreakSuggestionSheet(-1893517489, null);
        public static final String a = "com.anthropic.claude.app.ClaudeAppOverlay.BreakSuggestionSheet\no";

        @Override // g51.b
        public final String toString() {
            return "BreakSuggestionSheet";
        }
    }

    public static final class BuyCreditsBottomSheet extends g51.c implements StaysUpOverLinks {
        public static final String a = "com.anthropic.claude.app.ClaudeAppOverlay.BuyCreditsBottomSheet\nsourceSurface\nmodel\nisFromAnAddedOffer\nrecordsItsDismissal\nC:MnVÚ?ÛzZtZ";
        public final vh B;
        public final String C;
        public boolean D;
        public boolean F = true;
        public p69.b JX;

        public BuyCreditsBottomSheet(vh vhVar, String str) {
            this.B = vhVar;
            this.C = str;
        }

        public static Object a(int i, Object obj) {
            ((BuyCreditsBottomSheet) obj).JX = null;
            return null;
        }

        @Override // g51.c
        public final Object B37() {
            vh vhVar = this.B;
            Integer numValueOf = vhVar != null ? Integer.valueOf(vhVar.ordinal() + 1) : null;
            String str = this.C;
            return new Object[]{numValueOf, str != null ? new d7(str) : null};
        }

        @Override // g32.j
        public final boolean JV() {
            return this.D;
        }
    }

    public static final class CodeArtifactViewer extends g51.c implements ShellPlacedViewer {
        public final gl B;

        public CodeArtifactViewer(gl glVar) {
            this.B = glVar;
        }
    }

    public static final class CodeSessionFeedback extends g51.c implements StaysUpOverLinks {
        public static final String a = "com.anthropic.claude.app.ClaudeAppOverlay.CodeSessionFeedback\nrequest\nc:M";
        public final f21.d B;

        public CodeSessionFeedback(f21.d dVar) {
            this.B = dVar;
        }
    }

    public static final class CreateEnvironment extends g51.c implements StaysUpOverLinks {
        public static final d9 D = null;
        public static final String a = "com.anthropic.claude.app.ClaudeAppOverlay.CreateEnvironment\nentryPoint\nsetUpWithClaudeFor\nck0MnVm2?#1";
        public final kq B;
        public final String C;

        public CreateEnvironment(kq kqVar, String str) {
            this.B = kqVar;
            this.C = str;
        }

        public static Object a(int i, Object obj) {
            if (i != 0) {
                return d8.B;
            }
            return kq.ENVIRONMENT_PICKER;
        }
    }

    public static final class ExperienceSpotlightSheet extends g51.c implements ClaudeAppOverlay {
        public static final String a = "com.anthropic.claude.app.ClaudeAppOverlay.ExperienceSpotlightSheet\nexperienceId\nmustAnswer\nc:TzZ";
        public final String B;
        public final boolean C;

        public ExperienceSpotlightSheet(String str, boolean z) {
            this.B = str;
            this.C = z;
        }

        @Override // com.anthropic.router.model.Overlay
        public final boolean CK() {
            return this.C;
        }
    }

    public static final class FeedbackSheet extends g51.c implements StaysUpOverLinks {
        public static final k32.f L = null;
        public static final String a = "com.anthropic.claude.app.ClaudeAppOverlay.FeedbackSheet\ninitialScreenshotUri\nconversationId\ncodeSessionId\nscreenName\nchatsOnScreen\nafterRecording\nmayKeepWords\nfollowedReportId\ncn?TnVÊ?ÉnVÒ?Ón?Tl[ÉzZzZnVm8?#0";
        public final String B;
        public final String C;
        public final String D;
        public final String F;
        public final List G;
        public final boolean H;
        public final boolean J;
        public final String K;

        public FeedbackSheet(String str, String str2, String str3, String str4, List list, boolean z, boolean z8, String str5) {
            this.B = str;
            this.C = str2;
            this.D = str3;
            this.F = str4;
            this.G = list;
            this.H = z;
            this.J = z8;
            this.K = str5;
        }

        public static FeedbackSheet B38(FeedbackSheet feedbackSheet, String str, boolean z, String str2, int i) {
            if ((i & 1) != 0) {
                str = feedbackSheet.B;
            }
            String str3 = feedbackSheet.C;
            String str4 = feedbackSheet.D;
            String str5 = feedbackSheet.F;
            List list = feedbackSheet.G;
            if ((i & 32) != 0) {
                z = feedbackSheet.H;
            }
            boolean z8 = feedbackSheet.J;
            if ((i & 128) != 0) {
                str2 = feedbackSheet.K;
            }
            feedbackSheet.getClass();
            return new FeedbackSheet(str, str3, str4, str5, list, z, z8, str2);
        }

        public static Object a(int i, Object obj) {
            return k32.d.B;
        }
    }

    public static final class GroveNoticeBottomSheet extends g51.c implements StaysUpOverLinks {
        public static final String a = "com.anthropic.claude.app.ClaudeAppOverlay.GroveNoticeBottomSheet\nlocation\nc:M";
        public final ml B;

        public GroveNoticeBottomSheet(ml mlVar) {
            this.B = mlVar;
        }

        @Override // com.anthropic.router.model.Overlay
        public final boolean C4() {
            return false;
        }
    }

    public static final class ImageGalleryFullScreen extends g51.c implements ClaudeAppOverlay, c1 {
        public static final c91.t D = null;
        public static final String a = "com.anthropic.claude.app.ClaudeAppOverlay.ImageGalleryFullScreen\ninitialSelectedId\nchatId\nc:Vm2#0nVÊ?É";
        public final String B;
        public final String C;

        public ImageGalleryFullScreen(String str, String str2) {
            this.B = str;
            this.C = str2;
        }

        public static Object a(int i, Object obj) {
            return c91.s.B;
        }

        @Override // com.anthropic.router.model.Overlay
        public final boolean C4() {
            return false;
        }
    }

    public static final class LeftPurchase extends g51.b implements StaysUpOverLinks {
        public static final LeftPurchase INSTANCE = new LeftPurchase(-129636933, null);
        public static final String a = "com.anthropic.claude.app.ClaudeAppOverlay.LeftPurchase\no";

        @Override // com.anthropic.router.model.Overlay
        public final boolean C4() {
            return false;
        }

        @Override // g51.b
        public final String toString() {
            return "LeftPurchase";
        }
    }

    public static final class MemoryManageWeb extends g51.c implements ClaudeAppOverlay {
        public static final String a = "com.anthropic.claude.app.ClaudeAppOverlay.MemoryManageWeb\nprojectId\ncnVÏ?Ð";
        public final String B;

        public MemoryManageWeb(String str) {
            this.B = str;
        }
    }

    public static final class MemoryPreview extends g51.c implements ClaudeAppOverlay {
        public static final String a = "com.anthropic.claude.app.ClaudeAppOverlay.MemoryPreview\nmemorySynthesis\nupdatedAt\nprojectId\nc:T:ÆnVÏ?Ð";
        public final String B;
        public final p80.n C;
        public final String D;

        public MemoryPreview(String str, String str2, p80.n nVar) {
            this.B = str;
            this.C = nVar;
            this.D = str2;
        }
    }

    public static final class None extends g51.b implements ClaudeAppOverlay, EmptyDestination {
        public static final None INSTANCE = new None(1903085003, null);
        public static final String a = "com.anthropic.claude.app.ClaudeAppOverlay.None\no";

        @Override // g51.b
        public final String toString() {
            return "None";
        }
    }

    public static final class PlanSheetAtARefusedSend extends g51.c implements StaysUpOverLinks, UntrackedDestination {
        public static final String a = "com.anthropic.claude.app.ClaudeAppOverlay.PlanSheetAtARefusedSend\nusageLimitResetsAt\nc:Æ";
        public final p80.n B;

        public PlanSheetAtARefusedSend(p80.n nVar) {
            this.B = nVar;
        }

        @Override // com.anthropic.router.model.Overlay
        public final boolean C4() {
            return false;
        }
    }

    public static final class ProvidedPage extends g51.c implements ClaudeAppOverlay, PageOpening {
        public static final String a = "com.anthropic.claude.app.ClaudeAppOverlay.ProvidedPage\nchatId\nC:VÊÉ";
        public final String B;
        public j87.d JX;
        public boolean JZ;

        public ProvidedPage(String str) {
            this.B = str;
        }

        public static Object a(int i, Object obj) {
            ProvidedPage providedPage = (ProvidedPage) obj;
            providedPage.JX = null;
            providedPage.JZ = false;
            return null;
        }

        @Override // g51.c
        public final Object B37() {
            return new bp(this.B);
        }

        @Override // com.anthropic.router.model.Overlay
        public final boolean C4() {
            return false;
        }
    }

    public static final class QuietHoursNotice extends g51.b implements StaysUpOverLinks, UntrackedDestination {
        public static final QuietHoursNotice INSTANCE = new QuietHoursNotice(-1511412218, null);
        public static final String a = "com.anthropic.claude.app.ClaudeAppOverlay.QuietHoursNotice\no";

        @Override // g51.b
        public final String toString() {
            return "QuietHoursNotice";
        }
    }

    public static final class RipplingGarden extends g51.b implements ClaudeAppOverlay {
        public static final RipplingGarden INSTANCE = new RipplingGarden(-1114182059, null);
        public static final String a = "com.anthropic.claude.app.ClaudeAppOverlay.RipplingGarden\no";

        @Override // g51.b
        public final String toString() {
            return "RipplingGarden";
        }
    }

    public static final class ShareTargetChooser extends g51.b implements StaysUpOverLinks {
        public static final ShareTargetChooser INSTANCE = new ShareTargetChooser(853817886, null);
        public static final String a = "com.anthropic.claude.app.ClaudeAppOverlay.ShareTargetChooser\no";

        @Override // com.anthropic.router.model.Overlay, com.anthropic.router.model.StaysUpOverLinks
        public final boolean CH() {
            return false;
        }

        @Override // g51.b
        public final String toString() {
            return "ShareTargetChooser";
        }
    }

    public static final class SharedChatFullScreen extends g51.c implements ClaudeAppOverlay {
        public static final bv C = null;
        public static final String a = "com.anthropic.claude.app.ClaudeAppOverlay.SharedChatFullScreen\nsnapshotId\nc:Vm1#0";
        public final String B;

        public SharedChatFullScreen(String str) {
            this.B = str;
        }

        public static Object a(int i, Object obj) {
            return bt.B;
        }
    }

    public interface ShellPlacedViewer extends ClaudeAppOverlay {
        public static final ArtifactLinkViewer B = null;
        public static final CodeArtifactViewer C = null;
        public static final h D = null;
        public static final String a = "com.anthropic.claude.app.ClaudeAppOverlay.ShellPlacedViewer\nsm0m1=m2";
    }

    public interface StaysUpOverLinks extends ClaudeAppOverlay, com.anthropic.router.model.StaysUpOverLinks {
        public static final BreakSuggestionSheet B = null;
        public static final BuyCreditsBottomSheet C = null;
        public static final CodeSessionFeedback D = null;
        public static final CreateEnvironment F = null;
        public static final FeedbackSheet G = null;
        public static final GroveNoticeBottomSheet H = null;
        public static final LeftPurchase J = null;
        public static final PlanSheetAtARefusedSend K = null;
        public static final QuietHoursNotice L = null;
        public static final ShareTargetChooser M = null;
        public static final UpgradeToProBottomSheet N = null;
        public static final String a = "com.anthropic.claude.app.ClaudeAppOverlay.StaysUpOverLinks\nsm0m1m2m3m4m5m6m7m8m9m:";
    }

    public static final class ViewerAlone extends g51.c implements ClaudeAppOverlay {
        public static final fk K = null;
        public static final String a = "com.anthropic.claude.app.ClaudeAppOverlay.ViewerAlone\nkind\nshown\nchatId\nkey\nfrom\nneeds\nsession\nc:T:T:VÊ?É:TnVm7?#0n?MnVÒ?Ó";
        public final String B;
        public final String C;
        public final String D;
        public final String F;
        public final String G;
        public final k26.x H;
        public final String J;

        public ViewerAlone(String str, String str2, String str3, String str4, String str5, k26.x xVar, String str6) {
            this.B = str;
            this.C = str2;
            this.D = str3;
            this.F = str4;
            this.G = str5;
            this.H = xVar;
            this.J = str6;
        }

        public static Object a(int i, Object obj) {
            return fj.B;
        }

        @Override // com.anthropic.router.model.Overlay, com.anthropic.router.model.StaysUpOverLinks
        public final boolean CH() {
            return false;
        }

        public final String toString() {
            return "ViewerAlone";
        }
    }

    public static final class ViewerCover extends g51.b implements ClaudeAppOverlay {
        public static final ViewerCover INSTANCE = new ViewerCover(134519506, null);
        public static final String a = "ClaudeAppOverlay.CodeArtifactFullScreen\no";

        @Override // com.anthropic.router.model.Overlay
        public final boolean LZ() {
            return true;
        }

        @Override // g51.b
        public final String toString() {
            return "ViewerCover";
        }
    }

    public static final class ZazzyCanyon extends g51.c implements ClaudeAppOverlay {
        public static final String a = "com.anthropic.claude.app.ClaudeAppOverlay.ZazzyCanyon\nproject\ntap\ncnVà?ázI";
        public final String B;
        public final int C;

        public ZazzyCanyon(String str, int i) {
            this.B = str;
            this.C = i;
        }
    }

    @Override // g32.j
    default int B() {
        return 3;
    }

    @Override // com.anthropic.router.model.Overlay
    default boolean BH() {
        if (this instanceof GroveNoticeBottomSheet) {
            return true;
        }
        if (this instanceof ExperienceSpotlightSheet) {
            return ((ExperienceSpotlightSheet) this).C;
        }
        boolean z = true;
        if (!(this instanceof UpgradeToProBottomSheet) && !(this instanceof PlanSheetAtARefusedSend) && !(this instanceof BuyCreditsBottomSheet) && !equals(LeftPurchase.INSTANCE) && !(this instanceof AuthenticatedWeb) && !(this instanceof ArtifactInvitationPage) && !(this instanceof CreateEnvironment) && !(this instanceof FeedbackSheet) && !(this instanceof CodeSessionFeedback) && !(this instanceof MemoryManageWeb) && !equals(RipplingGarden.INSTANCE) && !(this instanceof ZazzyCanyon)) {
            if (this instanceof ProvidedPage) {
                return true;
            }
            z = false;
            if (!equals(QuietHoursNotice.INSTANCE) && !equals(BreakSuggestionSheet.INSTANCE) && !equals(ShareTargetChooser.INSTANCE) && !equals(None.INSTANCE) && !(this instanceof SharedChatFullScreen) && !(this instanceof ViewerAlone) && !(this instanceof CodeArtifactViewer) && !(this instanceof ArtifactLinkViewer) && !equals(ViewerCover.INSTANCE) && !(this instanceof ImageGalleryFullScreen) && !(this instanceof MemoryPreview)) {
                o80.k.X();
                return false;
            }
        }
        return z;
    }

    @Override // com.anthropic.router.model.Overlay
    default boolean DW() {
        if (CH()) {
            if ((this instanceof SharedChatFullScreen) || (this instanceof ViewerAlone) || (this instanceof ImageGalleryFullScreen) || (this instanceof FeedbackSheet) || (this instanceof CodeSessionFeedback) || (this instanceof MemoryManageWeb) || (this instanceof AuthenticatedWeb) || (this instanceof ArtifactInvitationPage) || equals(RipplingGarden.INSTANCE) || (this instanceof ZazzyCanyon) || equals(QuietHoursNotice.INSTANCE) || equals(ViewerCover.INSTANCE) || (this instanceof ProvidedPage)) {
                if (!(this instanceof ImageGalleryFullScreen)) {
                    return true;
                }
            } else if (!equals(None.INSTANCE) && !(this instanceof UpgradeToProBottomSheet) && !(this instanceof PlanSheetAtARefusedSend) && !(this instanceof BuyCreditsBottomSheet) && !equals(LeftPurchase.INSTANCE) && !(this instanceof GroveNoticeBottomSheet) && !(this instanceof ExperienceSpotlightSheet) && !(this instanceof CreateEnvironment) && !(this instanceof MemoryPreview) && !equals(BreakSuggestionSheet.INSTANCE) && !equals(ShareTargetChooser.INSTANCE) && !(this instanceof CodeArtifactViewer) && !(this instanceof ArtifactLinkViewer)) {
                o80.k.X();
                return false;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0067 A[RETURN] */
    @Override // com.anthropic.router.model.Overlay
    default boolean F3(Destination destination) {
        String strB35;
        if (this instanceof CodeArtifactViewer) {
            CodeArtifactViewer codeArtifactViewer = (CodeArtifactViewer) this;
            int iK = d26.g.K(destination);
            if (iK == 0) {
                strB35 = ((dn) destination).B35();
            } else if (iK != 1) {
                strB35 = null;
                if (iK == 2) {
                    strB35 = ((CodeSharedSession) destination).B;
                }
            } else {
                strB35 = ((SessionRouterLoadingPage) destination).B;
            }
            return k.D(codeArtifactViewer, strB35);
        }
        if (this instanceof MemoryPreview) {
            if (destination instanceof ProjectDetails) {
                String strN1 = ((ProjectDetails) destination).B.N1();
                String str = ((MemoryPreview) this).D;
                if (str != null ? p70.q.H(strN1, str) : false) {
                    return true;
                }
            }
            return false;
        }
        if (this instanceof MemoryManageWeb) {
            if (destination instanceof ProjectDetails) {
                String strN2 = ((ProjectDetails) destination).B.N1();
                String str2 = ((MemoryManageWeb) this).B;
                if (str2 != null ? p70.q.H(strN2, str2) : false) {
                    return true;
                }
            }
        } else {
            if ((this instanceof ImageGalleryFullScreen) || equals(None.INSTANCE) || (this instanceof StaysUpOverLinks) || (this instanceof ExperienceSpotlightSheet) || (this instanceof SharedChatFullScreen) || (this instanceof ViewerAlone) || (this instanceof ArtifactLinkViewer) || (this instanceof ArtifactInvitationPage) || equals(ViewerCover.INSTANCE) || (this instanceof AuthenticatedWeb) || equals(RipplingGarden.INSTANCE) || (this instanceof ZazzyCanyon) || (this instanceof ProvidedPage)) {
                return false;
            }
            o80.k.X();
        }
        return false;
    }

    public static final class AuthenticatedWeb extends g51.c implements ClaudeAppOverlay {
        public static final String a = "com.anthropic.claude.app.ClaudeAppOverlay.AuthenticatedWeb\nurlPath\ntitle\nopenInBrowserUrl\ncloseWhenPageLeavesLock\nc:Väæ:?Tn?TzZ";
        public final String B;
        public final String C;
        public final String D;
        public final boolean F;

        public AuthenticatedWeb(String str, String str2, String str3, boolean z) {
            this.B = str;
            this.C = str2;
            this.D = str3;
            this.F = z;
        }

        public /* synthetic */ AuthenticatedWeb(int i, String str, String str2, String str3) {
            this(str, str2, (i & 4) != 0 ? null : str3, false);
        }
    }

    public static final class UpgradeToProBottomSheet extends g51.c implements StaysUpOverLinks {
        public static final String a = "com.anthropic.claude.app.ClaudeAppOverlay.UpgradeToProBottomSheet\nsubtitle\ninitialPromptAfterUpgrade\nmodelIdToSelectAfterUpgrade\nsavesModelAsDefaultAfterUpgrade\nisFromAnAddedOffer\nstartsOn\nrecordsItsDismissal\nreason\nentryPoint\nopensFromCodeTab\nCk0Mn?TnVÚ?ÛzZzZn?MtZn?Mn?MzZ";
        public final d4 B;
        public final String C;
        public final String D;
        public final boolean F;
        public boolean G;
        public k26.b6 H;
        public boolean J;
        public p69.b JX;
        public vc K;
        public s9 L;
        public boolean M;

        public UpgradeToProBottomSheet(d4 d4Var, String str, String str2, boolean z, int i) {
            d4Var = (i & 1) != 0 ? d4.CF : d4Var;
            str = (i & 2) != 0 ? null : str;
            str2 = (i & 4) != 0 ? null : str2;
            z = (i & 8) != 0 ? false : z;
            this.B = d4Var;
            this.C = str;
            this.D = str2;
            this.F = z;
            this.J = true;
        }

        public static Object a(int i, Object obj) {
            if (i != -1) {
                return d4.CF;
            }
            ((UpgradeToProBottomSheet) obj).JX = null;
            return null;
        }

        @Override // g51.c
        public final Object B37() {
            d4 d4Var = this.B;
            Integer numValueOf = d4Var != null ? Integer.valueOf(d4Var.ordinal() + 1) : null;
            String str = this.C;
            String str2 = this.D;
            return new Object[]{numValueOf, str, str2 != null ? new d7(str2) : null, Boolean.valueOf(this.F)};
        }

        @Override // g32.j
        public final boolean JV() {
            return this.G || this.B == d4.CH;
        }

        public UpgradeToProBottomSheet(k26.b6 b6Var) {
            this(null, null, null, false, 15);
            this.H = b6Var;
        }
    }
}
