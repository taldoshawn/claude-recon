package d71;

import d54.ss;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes3.dex */
public abstract class fs {
    public static final g86.bh B = new g86.bh(fr.CG, fr.CH, fr.CJ);

    public static final void B(d69.cr crVar, boolean z, p69.b bVar, j6.w wVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1841114786);
        byte b = 0;
        int iC5 = g51.d.C5(bfVar, wVar, i, 0, g51.d.GB(bfVar, bVar, i, g51.d.W(bfVar, z, i, g51.d.H4(bfVar, crVar, i, i))));
        if (g51.d.JC(bfVar, iC5)) {
            int i24 = crVar.B;
            String strP = g35.f.P(R.plurals._0_resource_name_obfuscated_res_0x7f12001f, i24, new Object[]{Integer.valueOf(i24)}, bfVar);
            String str = crVar.C;
            if (str != null) {
                strP = ss.N(str, ", ", strP);
            }
            boolean zF = g86.fk.F(bfVar);
            g86.bb bbVar = !z ? g86.bb.CH : g86.bb.CF;
            g86.b8 b8Var = zF ? g86.b5.H : g86.b7.H;
            float f = 8.0f;
            float f22 = 6.0f;
            if (zF) {
                f = 12.0f;
                f22 = 10.0f;
            }
            g86.r.B(bVar, wVar, bbVar, B, b8Var, e4.q.D(f, 0.0f, f22, 0.0f, 10), null, false, false, false, strP, false, n1.x.C(g86.w.D(k56.h7.C(j6.s.CF, null, bfVar, 6, 1), strP), false, (p69.g) g51.r.C(bfVar, false, new fb((byte) 1))), false, z ? null : "", null, i9.k.G(-96128051, new fp(crVar, z, b), bfVar), bfVar, (iC5 >> 6) & 126, 1572864, 43968);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d62.bf(crVar, z, bVar, wVar, i, (byte) 1);
        }
    }

    public static final void C(long j, h9.m mVar, int i, int i24) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1492142930);
        int iT = g51.d.T(bfVar, j, i24, g51.d.C(bfVar, i, i24, i24));
        if (g51.d.J6(bfVar, iT)) {
            float fJ = k67.bc_.J(20, bfVar);
            j6.m mVar2 = j6.c.CK;
            j6.w wVarBB = e4.q.BB(j6.s.CF, 0.0f, 0.0f, 6.0f, 0.0f, 11);
            j93.b3 b3Var = j93.b4.B;
            g51.h.B(bfVar, e4.q.B8(e4.dn.B(d5.t.K(wVarBB, j93.b4.B(bfVar).B.B3(), f3.n.B), fJ, fJ), 5.0f, 0.0f, 2), e4.z.D(mVar2, false));
            h0.kt.C(j77.b0.BS(bfVar).C(i), null, j, null, 0L, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, j93.b4.D(bfVar).W.B.W, bfVar, (iT << 3) & 896, 24576, 114682);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new fq(i, j, i24, (byte) 0);
        }
    }
}
