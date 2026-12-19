package d71;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes3.dex */
public abstract class q6 {
    public static final h9.b7 B = new h9.b7(new h6((byte) 9), (byte) 0);

    public static final void B(mz mzVar, p69.j jVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(371077809);
        int iH7 = g51.d.H7(bfVar, jVar, i, g51.d.F(bfVar, mzVar, i, i));
        if (g51.d.J6(bfVar, iH7)) {
            WeakHashMap weakHashMap = e4.f4.B4;
            e4.ds dsVar = e4.cx.F(bfVar).P;
            o6.d dVar = (o6.d) bfVar.Q(m4.cm.H);
            d3.j jVarC = d3.k.C(((Boolean) mzVar.F.invoke()).booleanValue() ? 1.0f : 0.0f, d3.h.B7(100, 0, null, 6), 0.0f, "bars over the page", bfVar, 3120, 20);
            boolean zD = g51.r.D(iH7, 4);
            boolean z = true;
            if ((iH7 & 112) != 32 && ((iH7 & 64) == 0 || !bfVar.N(jVar))) {
                z = false;
            }
            byte b = 7;
            h9.j.L(bfVar, mzVar, (p69.j) g51.r.C(bfVar, bfVar.L(dsVar) | z | zD | bfVar.L(dVar), new d47.cf(mzVar, jVar, dsVar, dVar, b)));
            h9.j.J(mzVar, (p69.g) g51.r.C(bfVar, g51.r.D(iH7, 4), new ml(mzVar, (byte) 1)), bfVar);
            j6.w wVarG = k0.l.G(m1.x.P(j6.s.CF, (p69.k) g51.r.C(bfVar, g51.r.D(iH7, 4), new d48.f(mzVar, b))), (p69.g) g51.r.C(bfVar, g51.r.D(iH7, 4) | bfVar.L(jVarC), new hq(mzVar, jVarC, (byte) 14)));
            Object objBV = bfVar.BV();
            if (objBV == h9.l.B) {
                objBV = dz.CL;
                bfVar.CQ(objBV);
            }
            e4.q.F(l8.bd.C(wVarG, p51.b2.B, (PointerInputEventHandler) objBV), bfVar);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d51.bq((Object) mzVar, (Object) jVar, i, (byte) 29);
        }
    }

    public static final void C(boolean z, i9.d dVar, h9.m mVar, int i) {
        j6.w wVarM;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(538999233);
        int iG7 = g51.d.G7(bfVar, dVar, i, g51.d.G(bfVar, z, i, i));
        if (g51.d.J6(bfVar, iG7)) {
            if (z) {
                bfVar.CD(-1712776025);
                j93.b3 b3Var = j93.b4.B;
                wVarM = d5.t.M(j6.s.CF, 0.0f, j93.b4.B(bfVar).DH, h14.f5.B(bfVar));
            } else {
                bfVar.CD(-1712772888);
                wVarM = (j6.w) bfVar.Q(h14.f5.B);
            }
            bfVar.Z(false);
            h9.j.C(h14.f5.B.B(wVarM), dVar, bfVar, (iG7 & 112) | 8);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d54.fz(z, dVar, i, (byte) 3);
        }
    }

    public static final void D(p69.g gVar, p69.j jVar, i9.d dVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1407630953);
        int iGB = g51.d.GB(bfVar, dVar, i, g51.d.H7(bfVar, jVar, i, g51.d.G5(bfVar, gVar, i, i)));
        if (g51.d.JF(bfVar, iGB)) {
            mz mzVar = (mz) bfVar.Q(B);
            j6.w zVar = j6.s.CF;
            j6.w wVarP = m1.x.P(e4.dn.F(zVar, 1.0f), (p69.k) g51.r.C(bfVar, bfVar.L(mzVar) | g51.r.D(iGB, 4), new d47.d6(mzVar, gVar, (byte) 12)));
            j6.m mVar2 = j6.c.CF;
            g51.h.B(bfVar, wVarP, e4.z.D(mVar2, false));
            if (mzVar != null && mzVar.D) {
                zVar = new k0.z(new d55.lg(mzVar.B, (byte) 2));
            }
            g51.h.B(bfVar, zVar, e4.z.D(mVar2, false));
            d98.fq.W((iGB >> 6) & 14, dVar, bfVar, true);
            if (mzVar != null) {
                bfVar.CD(-325386547);
                B(mzVar, jVar, bfVar, iGB & 112);
            } else {
                bfVar.CD(-1497019533);
            }
            bfVar.Z(false);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new b00.q(gVar, jVar, dVar, i);
        }
    }

    public static final boolean F(n6 n6Var, h9.m mVar) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CD(-2025192833);
        q qVar = n6Var.D;
        int iOrdinal = ((d69.cz) qVar.F.KK.getValue()).ordinal();
        if (iOrdinal == 0 || (iOrdinal == 1 && qVar.B.B2() != null)) {
            bfVar.Z(false);
            return false;
        }
        k61.h hVarBJ = k26.h.BJ(bfVar);
        boolean z = false;
        if (n6Var.J()) {
            bfVar.CD(-590121849);
            qk qkVar = (qk) bfVar.Q(qp.B);
            z = (qkVar != null ? qkVar.B() : null) == null;
            bfVar.Z(false);
        } else {
            bfVar.CD(-1113906898);
            bfVar.Z(false);
        }
        boolean z8 = false;
        if (z && !hVarBJ.BD()) {
            z8 = true;
        }
        bfVar.Z(false);
        return z8;
    }
}
