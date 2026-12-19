package e44;

import d44.dr;
import d56.c3;
import d71.g5;
import d98.c40;
import e00.fs;
import e4.cj;
import e4.dc;
import e4.dn;
import e65.bh;
import f62.bs;
import f88.r0;
import h9.bf;
import h9.c5;
import h9.ct;
import j78.cf;
import j93.d9;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k67.bc_;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes4.dex */
public abstract class b {
    public static final void B(f88.b6 b6Var, h9.m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(1039809502);
        if (g51.d.J9(bfVar, g51.d.H4(bfVar, b6Var, i, i))) {
            f88.b5 b5Var = b6Var instanceof f88.b5 ? (f88.b5) b6Var : null;
            String str = b5Var != null ? b5Var.B : null;
            f88.b4 b4Var = b6Var instanceof f88.b4 ? (f88.b4) b6Var : null;
            f07.bb.G(str, null, null, b4Var != null ? b4Var.B : null, null, 20.0f, 0L, null, 0.0f, null, bfVar, 196656, 980);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new fs(b6Var, i, (byte) 18);
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0055  */
    /* JADX WARN: Code duplicated, block: B:8:0x003c  */
    public static final void C(bh bhVar, p69.g gVar, j6.w wVar, boolean z, j6.w wVar2, h9.m mVar, int i) {
        ArrayList arrayList;
        String str;
        Object obj;
        i9.d dVarG;
        bf bfVar = (bf) mVar;
        bfVar.CG(-1801666752);
        int iCN = g51.d.CN(bfVar, wVar2, i, 0, g51.d.C6(bfVar, z, i, 0, g51.d.BN(bfVar, wVar, i, 0, g51.d.G7(bfVar, gVar, i, g51.d.F(bfVar, bhVar, i, i)))));
        if (g51.d.J8(bfVar, iCN)) {
            boolean zL = bfVar.L(bhVar.D) | g51.r.D(iCN, 32);
            Object objBV = bfVar.BV();
            if (zL) {
                List<r0.b> list = bhVar.D.C;
                arrayList = new ArrayList(p52.b3.B5(list, 10));
                for (r0.b bVar : list) {
                    String str2 = bVar.B;
                    String str3 = bVar.C;
                    List list2 = bVar.D;
                    g5 g5Var = null;
                    if (gVar == null) {
                    }
                    arrayList.add(new k17.j(str2, str3, list2, g5Var));
                }
                bfVar.CQ(arrayList);
                obj = arrayList;
            } else {
                obj = objBV;
                if (objBV == h9.l.B) {
                    List<r0.b> list3 = bhVar.D.C;
                    arrayList = new ArrayList(p52.b3.B5(list3, 10));
                    while (r3.hasNext()) {
                        String str4 = bVar.B;
                        String str5 = bVar.C;
                        List list4 = bVar.D;
                        g5 g5Var2 = null;
                        if (gVar == null && (str = bVar.F) != null) {
                            g5Var2 = new g5(gVar, str, (byte) 12);
                        }
                        arrayList.add(new k17.j(str4, str5, list4, g5Var2));
                    }
                    bfVar.CQ(arrayList);
                    obj = arrayList;
                }
            }
            List list5 = (List) obj;
            g51.h.B(bfVar, wVar, e4.b5.B(new e4.m(16.0f, true, new bs((byte) 9)), j6.c.K1, bfVar, 6));
            String str6 = bhVar.D.F;
            if (str6 == null) {
                bfVar.CD(-764273289);
                bfVar.Z(false);
            } else {
                bfVar.CD(-764273288);
                j77.w.C(str6, null, null, null, bfVar, 0, 14);
                bfVar.Z(false);
            }
            r0 r0Var = bhVar.D;
            String str7 = r0Var.B;
            boolean z8 = r0Var.D.ordinal() == 2;
            f88.b6 b6Var = bhVar.F;
            if (b6Var == null) {
                bfVar.CD(-764071789);
                bfVar.Z(false);
                dVarG = null;
            } else {
                bfVar.CD(-764071788);
                dVarG = i9.k.G(-1088119547, new c40((Object) b6Var, (byte) 23), bfVar);
                bfVar.Z(false);
            }
            cf.S(str7, list5, z8, null, dVarG, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f14144f, bfVar), z, wVar2, bfVar, (iCN << 9) & 33030144);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new dr((Object) bhVar, (Object) gVar, (Object) wVar, z, (Object) wVar2, i, (byte) 12);
        }
    }

    public static final void D(String str, h9.m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(-506032264);
        int iF = g51.d.F(bfVar, str, i, i);
        if (g51.d.J9(bfVar, iF)) {
            j77.w.C(str, null, e28.k.L(bfVar), null, bfVar, iF & 14, 10);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new c3(str, i, (byte) 8);
        }
    }

    public static final void F(c5 c5Var, h9.m mVar, int i) {
        Float fValueOf = Float.valueOf(1.0f);
        bf bfVar = (bf) mVar;
        bfVar.CG(894009094);
        int iF = g51.d.F(bfVar, c5Var, i, i);
        if (g51.d.J9(bfVar, iF)) {
            e4.m mVar2 = new e4.m(8.0f, true, new bs((byte) 9));
            f3.l lVarL = e28.k.L(bfVar);
            j6.s sVar = j6.s.CF;
            g51.h.B(bfVar, j77.w.B5(sVar, lVarL, bfVar), dc.B(mVar2, j6.c.JX, bfVar, 6));
            j93.b3 b3Var = j93.b4.B;
            n4.bs bsVar = j93.b4.D(bfVar).W.B.R;
            g51.h.B(bfVar, dn.M(sVar, d9.B(bsVar, bfVar), 0.0f, 2), e4.z.D(j6.c.CK, false));
            h02.r.C(c5Var, dn.W(sVar, bc_.L(16.0f, bsVar.B.D, bfVar)), 0.0f, f3.n.B, bfVar, iF & 14, 4);
            bfVar.Z(true);
            g51.h.B(bfVar, new cj(1.0f, true), e4.b5.B(e4.q.D, j6.c.K1, bfVar, 0));
            bfVar.CD(1402759959);
            Iterator it = p52.v.T(fValueOf, fValueOf, Float.valueOf(0.7f)).iterator();
            while (it.hasNext()) {
                h02.r.D(bsVar, ((Number) it.next()).floatValue(), (d9.B(bsVar, bfVar) - 6.0f) + 0.0f, c5Var, null, 0.0f, bfVar, (iF << 9) & 7168, 48);
            }
            h0.ct.B5(bfVar, false, true, true);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new e18.j(c5Var, i, (byte) 2);
        }
    }
}
