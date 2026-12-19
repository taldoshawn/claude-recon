package e90;

import d52.cb;
import d68.d9;
import e00.fs;
import e4.dc;
import e4.dn;
import e86.cl;
import f04.fh;
import g86.ds;
import h0.kt;
import h9.ct;
import java.util.ArrayList;
import k3.c0;
import org.chromium.net.R;
import q03.ck;

/* JADX INFO: loaded from: classes4.dex */
public abstract class bd {
    public static final g86.b6 B = g86.b6.H;
    public static final q02.b3 C;
    public static final q03.bv D;
    public static final p79.v F;

    static {
        q02.b3 b3VarCF = fh.CF("America/Los_Angeles");
        if (b3VarCF == null) {
            p99.d.Q("this platform's zone data lacks America/Los_Angeles");
            return;
        }
        C = b3VarCF;
        q02.b1.Companion.getClass();
        q03.bt btVar = new q03.bt(new d9((byte) 24));
        btVar.C(new q05.d(new q03.k(ck.H, 1, null)));
        l58.m.H(btVar, ':');
        q03.b4.N(btVar);
        btVar.C(new q05.d(new q03.m()));
        D = new q03.bv(btVar.build());
        F = new p79.v(" (?=[\\S]+$)");
    }

    public static final void B(boolean z, h9.m mVar, int i) {
        boolean zBH;
        d3.bn bnVarL;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1639501467);
        if (g51.d.J9(bfVar, g51.d.G(bfVar, z, i, i))) {
            k68.s sVarBJ = k26.b4.BJ(bfVar);
            if (z || !sVarBJ.B()) {
                bfVar.CD(20210740);
                bfVar.Z(false);
                zBH = true;
            } else {
                bfVar.CD(-692083583);
                zBH = k26.h.BH(bfVar);
                bfVar.Z(false);
            }
            if (zBH) {
                bfVar.CD(20284531);
                bfVar.Z(false);
                bnVarL = null;
            } else {
                bfVar.CD(20315438);
                bnVarL = d3.h.L(d3.h.B3("live-dot", bfVar, 0), 1.0f, 0.5f, d3.h.B1(d3.h.B7(1000, 0, d3.bb.D, 2), 2, 0L, 4), "live-dot-alpha", bfVar, 29112, 0);
                bfVar.Z(false);
            }
            j6.w wVarS = k3.k.S(dn.W(sVarBJ.C, 8.0f), (p69.g) g51.r.C(bfVar, bfVar.L(bnVarL), new cb(bnVarL, (byte) 15)));
            j93.b3 b3Var = j93.b4.B;
            e4.z.B(d5.t.K(wVarS, j93.b4.B(bfVar).D7, f3.n.B), bfVar, 0);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d50.d9(z, i, (byte) 13);
        }
    }

    public static final void C(b8 b8Var, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1227122825);
        if (g51.d.J9(bfVar, g51.d.F(bfVar, b8Var, i, i))) {
            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1423cb, bfVar);
            StringBuilder sb = new StringBuilder(16);
            ArrayList arrayListX = z7.d.X();
            new ArrayList();
            sb.append(g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f1423cc, new Object[]{strS, F.K(b8Var.C, " ")}, bfVar));
            j93.b3 b3Var = j93.b4.B;
            arrayListX.add(new n4.g(0, strS.length(), 8, new n4.bh(j93.b4.B(bfVar).B.DR(), 0L, (n8.b2) null, (n8.v) null, (n8.w) null, (n8.p) null, (String) null, 0L, (o5.b) null, (o5.s) null, (o1.c) null, 0L, (o5.n) null, (c0) null, 65534), null));
            String string = sb.toString();
            ArrayList arrayList = new ArrayList(arrayListX.size());
            int size = arrayListX.size();
            for (int i24 = 0; i24 < size; i24++) {
                arrayList.add(((n4.g) arrayListX.get(i24)).B(sb.length()));
            }
            n4.l lVar = new n4.l(string, arrayList);
            g51.h.B(bfVar, dn.M(j6.s.CF, B.C(bfVar), 0.0f, 2), dc.B(new e4.m(8.0f, true, new f62.bs((byte) 9)), j6.c.JZ, bfVar, 54));
            B(b8Var.D, bfVar, 0);
            kt.D(lVar, null, j93.b4.B(bfVar).B.BQ(), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, j93.b4.D(bfVar).W.B.R, bfVar, 0, 0, 262138);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new fs(b8Var, i, (byte) 29);
        }
    }

    public static final void D(bc_ bc_Var, boolean z, j6.w wVar, h9.m mVar, int i) {
        h9.bf bfVar;
        h9.bf bfVar2 = (h9.bf) mVar;
        bfVar2.CG(-911550051);
        int iBN = g51.d.BN(bfVar2, wVar, i, 0, g51.d.W(bfVar2, z, i, g51.d.F(bfVar2, bc_Var, i, i)));
        if (g51.d.JF(bfVar2, iBN)) {
            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1423ce, bfVar2);
            boolean z8 = bc_Var.B instanceof b5;
            g86.bp bpVar = g86.bp.CH;
            g86.b6 b6Var = B;
            p69.b bVar = bc_Var.C;
            i9.d dVar = d73.l.J;
            if (dVar == null) {
                i9.d dVar2 = new i9.d(1030452476, new cl((byte) 8), false);
                d73.l.J = dVar2;
                dVar = dVar2;
            }
            bfVar = bfVar2;
            ds.B(strS, z8, wVar, z, dVar, bpVar, b6Var, null, null, null, 0, null, null, false, bVar, bfVar, (iBN & 896) | 1794048 | ((iBN << 6) & 7168), 0, 32640);
        } else {
            bfVar = bfVar2;
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d52.r((Object) bc_Var, z, (Object) wVar, i, (byte) 16);
        }
    }
}
