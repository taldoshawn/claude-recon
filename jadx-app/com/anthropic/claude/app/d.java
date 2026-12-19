package com.anthropic.claude.app;

import android.content.Context;
import android.net.Uri;
import com.anthropic.claude.app.ClaudeAppOverlay;
import h9.bf;
import h9.bs;
import h9.ct;
import k54.bc_;
import k54.bd;

/* JADX INFO: loaded from: classes3.dex */
public abstract class d {
    public static final void B(final ClaudeAppOverlay.AuthenticatedWeb authenticatedWeb, final p69.b bVar, h9.m mVar, final int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(647030143);
        int iG7 = g51.d.G7(bfVar, bVar, i, g51.d.H4(bfVar, authenticatedWeb, i, i));
        if (g51.d.J6(bfVar, iG7)) {
            Context context = (Context) bfVar.Q(m4.bf.C);
            bc_ bc_Var = (bc_) bfVar.Q(bd.B);
            k54.k kVarD = k54.l.D(bfVar);
            final byte b = 0;
            if (k26.b8.C(authenticatedWeb.B).equals("/invites")) {
                bfVar.CD(-137976165);
                String strBP = f89.t.BP((g37.j) g17.b.C(g37.j.class, bfVar), authenticatedWeb.B);
                d43.q.B(authenticatedWeb, bVar, (p69.b) g51.r.C(bfVar, bfVar.N(context) | bfVar.L(strBP) | bfVar.N(bc_Var) | g51.r.D(iG7, 32), new c18.t(context, strBP, bc_Var, bVar)), null, null, null, null, bfVar, iG7 & 126);
                bfVar.Z(false);
                ct ctVarB5 = bfVar.B5();
                if (ctVarB5 != null) {
                    ctVarB5.F = new p69.j() { // from class: d37.bc_
                        @Override // p69.j
                        public final Object invoke(Object obj, Object obj2) {
                            byte b44 = b;
                            p51.b2 b2Var = p51.b2.B;
                            int i24 = i;
                            p69.b bVar2 = bVar;
                            ClaudeAppOverlay.AuthenticatedWeb authenticatedWeb2 = authenticatedWeb;
                            h9.m mVar2 = (h9.m) obj;
                            ((Integer) obj2).getClass();
                            switch (b44) {
                                case 0:
                                    com.anthropic.claude.app.d.B(authenticatedWeb2, bVar2, mVar2, h9.j.C2(i24 | 1));
                                    break;
                                default:
                                    com.anthropic.claude.app.d.B(authenticatedWeb2, bVar2, mVar2, h9.j.C2(i24 | 1));
                                    break;
                            }
                            return b2Var;
                        }
                    };
                    return;
                }
                return;
            }
            bfVar.CD(-137753213);
            bfVar.Z(false);
            boolean zN = bfVar.N(kVarD) | bfVar.N(context);
            Object objBV = bfVar.BV();
            bs bsVar = h9.l.B;
            if (zN || objBV == bsVar) {
                objBV = new b(kVarD, context);
                bfVar.CQ(objBV);
            }
            p69.j jVar = (p69.j) objBV;
            boolean zN2 = bfVar.N(bc_Var) | bfVar.N(context);
            Object objBV2 = bfVar.BV();
            if (zN2 || objBV2 == bsVar) {
                objBV2 = new c(context, bc_Var);
                bfVar.CQ(objBV2);
            }
            g.B(authenticatedWeb, bVar, jVar, (p69.j) objBV2, bfVar, iG7 & 126);
        } else {
            bfVar.C4();
        }
        ct ctVarB6 = bfVar.B5();
        if (ctVarB6 != null) {
            final byte b44 = 1;
            ctVarB6.F = new p69.j() { // from class: d37.bc_
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b410 = b44;
                    p51.b2 b2Var = p51.b2.B;
                    int i24 = i;
                    p69.b bVar2 = bVar;
                    ClaudeAppOverlay.AuthenticatedWeb authenticatedWeb2 = authenticatedWeb;
                    h9.m mVar2 = (h9.m) obj;
                    ((Integer) obj2).getClass();
                    switch (b410) {
                        case 0:
                            com.anthropic.claude.app.d.B(authenticatedWeb2, bVar2, mVar2, h9.j.C2(i24 | 1));
                            break;
                        default:
                            com.anthropic.claude.app.d.B(authenticatedWeb2, bVar2, mVar2, h9.j.C2(i24 | 1));
                            break;
                    }
                    return b2Var;
                }
            };
        }
    }

    public static final void C(Context context, Uri uri, bc_ bc_Var, p69.b bVar) {
        Uri.Builder builderBuildUpon;
        Uri.Builder builderFragment;
        Uri uriBuild;
        Uri uri2 = Uri.parse(uri.toString());
        String string = uri2.toString();
        string.getClass();
        if (g28.n.L(string) == null) {
            uri2 = null;
        }
        if (uri2 != null && (builderBuildUpon = uri2.buildUpon()) != null && (builderFragment = builderBuildUpon.fragment("no_universal_links")) != null && (uriBuild = builderFragment.build()) != null) {
            uri = uriBuild;
        }
        String string2 = uri.toString();
        string2.getClass();
        if (bc_Var.F(string2, false) == 1) {
            p70.b2 b2Var = new p70.b2();
            if (k54.g.P(context, uri, "AuthenticatedWebScreen.browserButton", new d37.bd(b2Var, (byte) 0), 8)) {
                if (b2Var.CF) {
                    return;
                }
                bVar.invoke();
            } else {
                String string3 = uri.toString();
                string3.getClass();
                bc_Var.C(string3);
            }
        }
    }
}
