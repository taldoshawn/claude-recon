package com.anthropic.claude.app.main.loggedin;

import d48.bm;
import d48.cb;
import g59.b1;
import g59.b2;
import g59.z;
import g66.b4;
import j63.bb;
import k32.dg;
import p70.q;

/* JADX INFO: loaded from: classes.dex */
public final class g implements p69.g {
    public final /* synthetic */ bm CF;
    public final /* synthetic */ BootstrapScreen CG;
    public final /* synthetic */ p69.b CH;
    public final /* synthetic */ bb CJ;
    public final /* synthetic */ l08.j CK;
    public final /* synthetic */ g69.j CL;
    public final /* synthetic */ String CM;
    public final /* synthetic */ g53.m CN;

    public g(bm bmVar, BootstrapScreen bootstrapScreen, p69.b bVar, bb bbVar, l08.j jVar, g69.j jVar2, String str, g53.m mVar) {
        this.CF = bmVar;
        this.CG = bootstrapScreen;
        this.CH = bVar;
        this.CJ = bbVar;
        this.CK = jVar;
        this.CL = jVar2;
        this.CM = str;
        this.CN = mVar;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0075  */
    /* JADX WARN: Code duplicated, block: B:19:0x007f  */
    @Override // p69.g
    public final Object invoke(Object obj) {
        String str = ((dg) obj).B;
        BootstrapScreen.NeedsBootstrap needsBootstrap = (BootstrapScreen.NeedsBootstrap) this.CG;
        String str2 = needsBootstrap.B;
        bm bmVar = this.CF;
        if (str2 != null) {
            bmVar.B.add(new dg(str2));
        } else {
            bmVar.getClass();
        }
        if (bmVar.B.contains(new dg(str))) {
            b1 b1Var = b1.B;
            b1.K(z.CH, "LoadingApp tried to change to an organization that already failed", new b2[0], null, null, 56);
            this.CH.invoke();
        } else {
            b1 b1Var2 = b1.B;
            b1.C("Changing organization", new b2[0], "Log");
            this.CJ.BB();
            c67.p pVar = needsBootstrap.C;
            String str3 = needsBootstrap.B;
            String str4 = needsBootstrap.CF;
            g69.j jVar = this.CL;
            b4 b4VarB = jVar.B();
            if (b4VarB != null) {
                if (str3 != null ? q.H(((dg) b4VarB.C).B, str3) : false) {
                    b4VarB = m.S(str, this.CM, jVar, this.CN);
                } else if (b4VarB != null || !q.H(b4VarB.B, str4)) {
                    b4VarB = null;
                }
            } else if (b4VarB != null) {
                b4VarB = null;
            } else {
                b4VarB = null;
            }
            BootstrapScreen.NeedsBootstrap needsBootstrap2 = new BootstrapScreen.NeedsBootstrap(str, pVar);
            b.B(needsBootstrap2, b4VarB);
            this.CK.H(new cb((byte) 1), new c08.g(new BootstrapScreen[]{needsBootstrap2}, (byte) 14));
        }
        return p51.b2.B;
    }
}
