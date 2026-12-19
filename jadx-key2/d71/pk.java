package d71;

import java.util.List;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes3.dex */
public abstract class pk {
    public static final p79.v B = new p79.v("[A-Za-z0-9]*[^A-Za-z0-9]|[A-Za-z0-9]+");

    public static final void B(String str, n4.bs bsVar, String str2, h9.m mVar, int i, int i24) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-2075231419);
        int iBN = g51.d.BN(bfVar, str2, i, i24, g51.d.V(bfVar, bsVar, i, g51.d.F(bfVar, str, i, i)));
        if (g51.d.JF(bfVar, iBN)) {
            if ((i24 & 4) != 0) {
                str2 = null;
            }
            j93.b3 b3Var = j93.b4.B;
            j93.x xVarB = j93.b4.B(bfVar);
            D(str, p52.b2.C9(p52.t.C0(new String[]{g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f1401f9, new Object[]{str}, bfVar), str2}), null, null, null, null, 63), bsVar, xVarB.B.DR(), null, null, new d68.gc(str2, str, xVarB, (byte) 2), bfVar, (iBN & 14) | ((iBN << 3) & 896), 48);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new pj((Object) str, bsVar, (Object) str2, i, i24, (byte) 0);
        }
    }

    public static final void C(int i, String str, n4.bs bsVar, long j, j6.w wVar, o5.m mVar, h9.m mVar2, int i24, int i39) {
        j6.w wVar2 = wVar;
        h9.bf bfVar = (h9.bf) mVar2;
        bfVar.CG(-486097625);
        int iD5 = g51.d.D5(bfVar, mVar, i24, i39, g51.d.CN(bfVar, wVar2, i24, i39, g51.d.BS(bfVar, j, i24, g51.d.BB(bfVar, bsVar, i24, g51.d.V(bfVar, str, i24, g51.d.C(bfVar, i, i24, i24))))));
        if (g51.d.J5(bfVar, iD5)) {
            if ((i39 & 16) != 0) {
                wVar2 = j6.s.CF;
            }
            D(str, g35.f.T(i, new Object[]{str}, bfVar), bsVar, j, wVar2, mVar, new pc(i, (byte) 0), bfVar, (iD5 & 458752) | ((iD5 >> 3) & 14) | (iD5 & 896) | (iD5 & 7168) | (57344 & iD5), 0);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new pd(i, str, bsVar, j, wVar2, mVar, i24, i39);
        }
    }

    public static final void D(String str, String str2, n4.bs bsVar, long j, j6.w wVar, o5.m mVar, p69.l lVar, h9.m mVar2, int i, int i24) {
        j6.w wVar2 = wVar;
        o5.m mVar3 = mVar;
        h9.bf bfVar = (h9.bf) mVar2;
        bfVar.CG(274514859);
        int iGQ = g51.d.GQ(bfVar, lVar, i, g51.d.D5(bfVar, mVar3, i, i24, g51.d.CN(bfVar, wVar2, i, i24, g51.d.BS(bfVar, j, i, g51.d.BB(bfVar, bsVar, i, g51.d.V(bfVar, str2, i, g51.d.F(bfVar, str, i, i)))))));
        if (g51.d.JD(bfVar, iGQ)) {
            if ((i24 & 16) != 0) {
                wVar2 = j6.s.CF;
            }
            if ((i24 & 32) != 0) {
                mVar3 = null;
            }
            n4.bq bqVarM = n4.bg.M(0, bfVar, 6, 0);
            Object objBV = bfVar.BV();
            if (objBV == h9.l.B) {
                objBV = h0.ct.B0(bfVar);
            }
            e4.q.B(wVar2, null, false, i9.k.G(-1892283775, new pf(bsVar, bqVarM, str, lVar, str2, (m3.cf) objBV, j, mVar3), bfVar), bfVar, ((iGQ >> 12) & 14) | 3072, 6);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new pg(str, str2, bsVar, j, wVar2, mVar3, lVar, i, i24);
        }
    }

    public static final boolean F(List list, int i) {
        return i > 0 && !p79.x.CG(".@", p79.x.D2((CharSequence) list.get(i - 1)));
    }

    public static final String G(List list, int i) {
        return (F(list, i) ? p79.x.FB((String) list.get(i - 1), 1).concat("\u2060") : "").concat(p52.b2.C9(p52.b2.BT(list, i), "\u2060", null, null, null, 62));
    }
}
