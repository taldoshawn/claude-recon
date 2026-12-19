package d56;

import c84.cc;
import com.anthropic.claude.app.verification.VerificationScreens;
import com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination;
import com.anthropic.claude.chat.dialogs.ChatScreenDialog;
import com.anthropic.claude.chat.share.SharedChatModalBottomSheetDestination;
import com.anthropic.claude.settings.internal.InternalSettingsAppScreen;
import d2.fs;
import d98.b75;
import d98.cr;
import d98.w0;
import e00.df;
import e54.cf;
import e86.c5;
import e86.c7;
import e86.ct;
import e89.xd;
import f88.fd;
import f88.pk;
import h94.ck;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class br implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ l08.j CG;

    public /* synthetic */ br(l08.j jVar, byte b) {
        this.CF = b;
        this.CG = jVar;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        String strD6;
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        l08.j jVar = this.CG;
        switch (b) {
            case 0:
                b1 b1Var = (b1) obj;
                jVar.H(new bz((byte) 0), new fs(new VerificationScreens.VerifyPhoneCodeStep(b1Var.B, b1Var.C), (byte) 10));
                break;
            case 1:
                xd xdVar = (xd) obj;
                jVar.H(new cr((byte) 15), new w0(new ChatScreenModalBottomSheetDestination.Usage(xdVar == xd.CG, xdVar == xd.CH), (byte) 0));
                break;
            case 2:
                jVar.H(new e00.bl((byte) 1), new b75(new ChatScreenDialog[]{new ChatScreenDialog.ShareArtifact((d77.s) obj)}, (byte) 16));
                break;
            case 3:
                jVar.H(new e00.bl((byte) 5), new b75(new ChatScreenDialog[]{new ChatScreenDialog.ShareArtifact((d77.s) obj)}, (byte) 19));
                break;
            case 4:
                e38.bq bqVar = ((e32.bn) obj).B;
                e38.bh bhVar = bqVar instanceof e38.bh ? (e38.bh) bqVar : null;
                if (bhVar != null && (strD6 = bhVar.D6()) != null) {
                    com.anthropic.claude.chat.bottomsheet.bp.K(jVar, new ChatScreenModalBottomSheetDestination.PreviewLocalImage(0, 2, p52.v.S(new ChatScreenModalBottomSheetDestination.PreviewLocalImage.b(strD6, bhVar.BM(), null, null, false))));
                }
                break;
            case 5:
                com.anthropic.claude.chat.bottomsheet.bp.H(jVar, (String) obj);
                break;
            case 6:
                fd fdVar = (fd) obj;
                com.anthropic.claude.chat.bottomsheet.bp.K(jVar, new ChatScreenModalBottomSheetDestination.PreviewImage(new cc(fdVar.B, null, null, null, 14), fdVar.C, (df) null, (String) null, 20));
                break;
            case 7:
                com.anthropic.claude.chat.dialogs.c.D(jVar);
                break;
            case 8:
                com.anthropic.claude.chat.bottomsheet.bp.H(jVar, (String) obj);
                break;
            case 9:
                String str = ((e65.bq) obj).JZ;
                if (str != null) {
                    jVar.H(new e54.c1((byte) 7), new cf(new ChatScreenModalBottomSheetDestination.ViewResearchDetails(str), (byte) 1));
                }
                break;
            case 10:
                jVar.H(new e54.c1((byte) 8), new cf(new ChatScreenModalBottomSheetDestination.ChannelEvents((List) obj), (byte) 2));
                break;
            case 11:
                jVar.H(new e54.c1((byte) 9), new cf(new ChatScreenModalBottomSheetDestination.StartupChecklist((pk) obj), (byte) 3));
                break;
            case 12:
                jVar.H(new e54.c1((byte) 11), new cf(new ChatScreenModalBottomSheetDestination.ReplyLabelHelp((String) obj), (byte) 5));
                break;
            case 13:
                jVar.H(new ct((byte) 20), new cf(new SharedChatModalBottomSheetDestination.ViewSources((String) obj), (byte) 9));
                break;
            case 14:
                List list = (List) obj;
                ArrayList arrayList = new ArrayList(p52.b3.B5(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((e55.b7) it.next()).getId());
                }
                jVar.H(new ct((byte) 23), new c5(new SharedChatModalBottomSheetDestination.ViewCollapsedTools(arrayList), (byte) 1));
                break;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                jVar.H(new ct((byte) 25), new c7(new SharedChatModalBottomSheetDestination.ReplyLabelHelp((String) obj), (byte) 1));
                break;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                jVar.H(new ct((byte) 28), new e86.c3(new SharedChatModalBottomSheetDestination.ViewEvents((List) obj), (byte) 1));
                break;
            default:
                jVar.H(new j32.f((byte) 4), new ck(new InternalSettingsAppScreen.GrowthBookFeatureJsonEditor((String) obj), (byte) 12));
                break;
        }
        return b2Var;
    }
}
