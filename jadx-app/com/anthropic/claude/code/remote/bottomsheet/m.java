package com.anthropic.claude.code.remote.bottomsheet;

import f15.r0;
import f16.db3;
import f16.p6;
import f19.bg;
import f19.ck;
import h14.h3;
import h9.bf;
import h9.ct;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class m implements g82.p {
    public final /* synthetic */ p6 CF;
    public final /* synthetic */ h3 CG;
    public final /* synthetic */ CodeRemoteBottomSheetDestination.AttachmentViewer CH;
    public final /* synthetic */ List CJ;
    public final /* synthetic */ String CK;
    public final /* synthetic */ j10.b CL;
    public final /* synthetic */ p69.b CM;

    public m(p6 p6Var, h3 h3Var, CodeRemoteBottomSheetDestination.AttachmentViewer attachmentViewer, List list, String str, j10.b bVar, p69.b bVar2) {
        this.CF = p6Var;
        this.CG = h3Var;
        this.CH = attachmentViewer;
        this.CJ = list;
        this.CK = str;
        this.CL = bVar;
        this.CM = bVar2;
    }

    @Override // g82.p
    public final void WP(h9.m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(19777857);
        if (g51.d.J9(bfVar, g51.d.F(bfVar, this, i, i))) {
            h3 h3Var = this.CG;
            boolean zN = bfVar.N(h3Var);
            CodeRemoteBottomSheetDestination.AttachmentViewer attachmentViewer = this.CH;
            w.C(this.CF, (p69.b) g51.r.C(bfVar, zN | bfVar.N(attachmentViewer), new bg(h3Var, attachmentViewer, (byte) 4)), (p69.j) g51.r.C(bfVar, bfVar.N(attachmentViewer), new r0(attachmentViewer, (byte) 23)), false, this.CJ, i9.k.G(-78195510, new db3(this.CK, (Object) this.CL, (Object) this.CM, (byte) 9), bfVar), bfVar, 196608, 8);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new ck(this, i, (byte) 0);
        }
    }
}
