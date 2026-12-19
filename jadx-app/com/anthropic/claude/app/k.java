package com.anthropic.claude.app;

import com.anthropic.router.model.Overlay;
import d68.c0;
import d68.c3;
import d68.c8;
import java.util.List;
import k32.bp;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {
    public static final boolean B(Overlay overlay, String str) {
        String strB39;
        int iL = d26.g.L(overlay);
        if (iL != 0) {
            strB39 = null;
            if (iL == 1) {
                c8 c8Var = ((ClaudeAppOverlay.CodeArtifactViewer) overlay).B.C;
                c0 c0Var = c8Var instanceof c0 ? (c0) c8Var : null;
                if (c0Var != null) {
                    strB39 = c0Var.B39();
                }
            }
        } else {
            strB39 = ((ClaudeAppOverlay.ImageGalleryFullScreen) overlay).C;
        }
        if (strB39 == null) {
            return false;
        }
        return strB39.equals(str);
    }

    public static final List C(Overlay overlay) {
        List listBS;
        List listBS2 = null;
        listBS2 = null;
        ClaudeAppOverlay claudeAppOverlay = overlay instanceof ClaudeAppOverlay ? (ClaudeAppOverlay) overlay : null;
        p52.b9 b9Var = p52.b9.CF;
        if (claudeAppOverlay != null) {
            if (claudeAppOverlay instanceof ClaudeAppOverlay.ImageGalleryFullScreen) {
                String str = ((ClaudeAppOverlay.ImageGalleryFullScreen) claudeAppOverlay).C;
                listBS = p52.v.V(str != null ? new bp(str) : null);
            } else if (claudeAppOverlay instanceof ClaudeAppOverlay.ViewerAlone) {
                String str2 = ((ClaudeAppOverlay.ViewerAlone) claudeAppOverlay).D;
                listBS = p52.v.V(str2 != null ? new bp(str2) : null);
            } else {
                if (claudeAppOverlay instanceof ClaudeAppOverlay.CodeArtifactViewer) {
                    c8 c8Var = ((ClaudeAppOverlay.CodeArtifactViewer) claudeAppOverlay).B.C;
                    c0 c0Var = c8Var instanceof c0 ? (c0) c8Var : null;
                    if (c0Var != null) {
                        String strB39 = c0Var.B39();
                        bp bpVar = strB39 != null ? new bp(strB39) : null;
                        String strJ6 = c0Var.J6();
                        listBS2 = p52.b2.BS(p52.t.C0(new bp[]{bpVar, strJ6 != null ? new bp(strJ6) : null}));
                    }
                    if (listBS2 == null) {
                    }
                } else if (claudeAppOverlay instanceof ClaudeAppOverlay.FeedbackSheet) {
                    ClaudeAppOverlay.FeedbackSheet feedbackSheet = (ClaudeAppOverlay.FeedbackSheet) claudeAppOverlay;
                    String str3 = feedbackSheet.C;
                    listBS = p52.b2.BS(p52.b2.CZ(p52.v.V(str3 != null ? new bp(str3) : null), feedbackSheet.G));
                } else if (!(claudeAppOverlay instanceof ClaudeAppOverlay.ProvidedPage) && !claudeAppOverlay.equals(ClaudeAppOverlay.None.INSTANCE) && !(claudeAppOverlay instanceof ClaudeAppOverlay.ArtifactLinkViewer) && !(claudeAppOverlay instanceof ClaudeAppOverlay.SharedChatFullScreen) && !claudeAppOverlay.equals(ClaudeAppOverlay.ViewerCover.INSTANCE) && !(claudeAppOverlay instanceof ClaudeAppOverlay.CodeSessionFeedback) && !(claudeAppOverlay instanceof ClaudeAppOverlay.UpgradeToProBottomSheet) && !(claudeAppOverlay instanceof ClaudeAppOverlay.PlanSheetAtARefusedSend) && !(claudeAppOverlay instanceof ClaudeAppOverlay.BuyCreditsBottomSheet) && !claudeAppOverlay.equals(ClaudeAppOverlay.LeftPurchase.INSTANCE) && !(claudeAppOverlay instanceof ClaudeAppOverlay.GroveNoticeBottomSheet) && !(claudeAppOverlay instanceof ClaudeAppOverlay.ExperienceSpotlightSheet) && !(claudeAppOverlay instanceof ClaudeAppOverlay.MemoryPreview) && !(claudeAppOverlay instanceof ClaudeAppOverlay.MemoryManageWeb) && !(claudeAppOverlay instanceof ClaudeAppOverlay.AuthenticatedWeb) && !(claudeAppOverlay instanceof ClaudeAppOverlay.ArtifactInvitationPage) && !claudeAppOverlay.equals(ClaudeAppOverlay.RipplingGarden.INSTANCE) && !(claudeAppOverlay instanceof ClaudeAppOverlay.ZazzyCanyon) && !(claudeAppOverlay instanceof ClaudeAppOverlay.CreateEnvironment) && !claudeAppOverlay.equals(ClaudeAppOverlay.QuietHoursNotice.INSTANCE) && !claudeAppOverlay.equals(ClaudeAppOverlay.BreakSuggestionSheet.INSTANCE) && !claudeAppOverlay.equals(ClaudeAppOverlay.ShareTargetChooser.INSTANCE)) {
                    o80.k.X();
                    return null;
                }
                listBS2 = b9Var;
            }
            listBS2 = listBS;
        }
        return listBS2 == null ? b9Var : listBS2;
    }

    public static final boolean D(ClaudeAppOverlay.CodeArtifactViewer codeArtifactViewer, String str) {
        String strW2;
        c8 c8Var = codeArtifactViewer.B.C;
        c3 c3Var = c8Var instanceof c3 ? (c3) c8Var : null;
        if (c3Var == null || (strW2 = c3Var.W2()) == null) {
            return false;
        }
        String strC0 = j77.z.C0(strW2);
        String strC1 = str != null ? j77.z.C0(str) : null;
        if (strC1 != null) {
            return strC0.equals(strC1);
        }
        return false;
    }
}
