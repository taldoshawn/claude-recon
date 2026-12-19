package d71;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes3.dex */
public abstract class z {
    public static final h9.b7 B = new h9.b7(new d65.b4((byte) 23), (byte) 1);

    /* JADX WARN: Code duplicated, block: B:19:0x0050  */
    public static final void B(b0 b0Var, h9.m mVar, int i) {
        boolean z;
        String strP;
        j6.w wVarJ;
        j6.w wVarF;
        String strS;
        String str;
        String strS2;
        j6.w wVarB;
        b1 b1Var;
        Boolean bool = b0Var.K4;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(422582631);
        if (g51.d.J9(bfVar, g51.d.F(bfVar, b0Var, i, i))) {
            boolean z8 = bfVar.Q(d68.t.B) != null;
            int i24 = b0Var.K7;
            Integer numValueOf = Integer.valueOf(i24);
            if (i24 <= 0 || (z8 && p70.q.H(bool, Boolean.TRUE))) {
                numValueOf = null;
            }
            j93.b3 b3Var = j93.b4.B;
            long jDT = j93.b4.B(bfVar).B.DT();
            if (bool == null && (b1Var = b0Var.JX) != b1.CF) {
                z = b1Var == b1.CG;
            }
            g98.d dVar = b0Var.JZ;
            if (numValueOf == null) {
                bfVar.CD(-1919963741);
                strP = g35.f.S(b0Var.K0, bfVar);
            } else {
                bfVar.CD(-1919962606);
                strP = g35.f.P(R.plurals._0_resource_name_obfuscated_res_0x7f12001d, numValueOf.intValue(), new Object[]{numValueOf}, bfVar);
            }
            bfVar.Z(false);
            j6.w wVar = j6.s.CF;
            if (numValueOf == null || !z8) {
                bfVar.CD(-1919958449);
                bfVar.Z(false);
                wVarJ = wVar;
            } else {
                bfVar.CD(-1919957606);
                wVarJ = k0.l.J(wVar, (p69.g) g51.r.C(bfVar, bfVar.K(jDT), new c17.bc_(jDT, (byte) 3)));
                bfVar.Z(false);
            }
            j6.w wVarC = k56.h7.C(wVarJ, null, bfVar, 0, 1);
            if (z) {
                bfVar.CD(-1919952101);
                wVarF = k67.d6.F(wVar, bfVar);
                bfVar.Z(false);
            } else {
                bfVar.CD(-1919951281);
                bfVar.Z(false);
                wVarF = wVar;
            }
            j6.w wVarTS = wVarC.TS(wVarF);
            boolean zH = p70.q.H(bool, Boolean.TRUE);
            g35.h hVar = b0Var.K6;
            if (hVar == null) {
                bfVar.CD(611142272);
                bfVar.Z(false);
                strS = null;
            } else {
                bfVar.CD(611142273);
                strS = g35.f.S(hVar.B, bfVar);
                bfVar.Z(false);
            }
            j6.w wVarC2 = n1.x.C(wVarTS, false, new d56.b3(zH, strS, (byte) 2));
            k61.cp cpVar = b0Var.K8;
            if (cpVar != null && (wVarB = k61.cn.B(wVar, cpVar)) != null) {
                wVar = wVarB;
            }
            j6.w wVarTS2 = wVarC2.TS(wVar);
            if (numValueOf == null || z8) {
                numValueOf = null;
            }
            if (numValueOf == null) {
                bfVar.CD(611298109);
                bfVar.Z(false);
                str = null;
            } else {
                bfVar.CD(611298110);
                str = g3.BP(g35.k.B(bfVar), numValueOf.intValue()).B;
                bfVar.Z(false);
            }
            g35.h hVar2 = b0Var.K3;
            if (hVar2 == null) {
                bfVar.CD(611552960);
                bfVar.Z(false);
                strS2 = null;
            } else {
                bfVar.CD(611552961);
                strS2 = g35.f.S(hVar2.B, bfVar);
                bfVar.Z(false);
            }
            if (strS2 == null) {
                strS2 = null;
                if (!b0Var.K2) {
                    strS2 = "";
                }
            }
            h14.f4.B.F(dVar, strP, wVarTS2, null, false, str, strS2, null, null, null, null, b0Var.K9, bfVar, 0, 384, 1944);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d45.c0(b0Var, i, (byte) 9);
        }
    }

    public static final void C(List list, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1643264398);
        if (g51.d.J9(bfVar, g51.d.H4(bfVar, list, i, i))) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                b0 b0Var = (b0) it.next();
                bfVar.C8(1842925783, b0Var.JX);
                B(b0Var, bfVar, 0);
                bfVar.Z(false);
            }
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new x(list, i, (byte) 0);
        }
    }

    public static v D(ArrayList arrayList, boolean z, i9.d dVar, int i) {
        if ((i & 2) != 0) {
            z = false;
        }
        w wVar = (i & 4) != 0 ? w.CJ : w.CK;
        if (arrayList.isEmpty()) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList(p52.b3.B5(arrayList, 10));
        int size = arrayList.size();
        int i24 = 0;
        while (i24 < size) {
            Object obj = arrayList.get(i24);
            i24++;
            d68.bd bdVar = (d68.bd) obj;
            arrayList2.add(new b0(bdVar.F ? b1.CJ : b1.K7, bdVar.B, z ? bdVar.G : bdVar.C, 0, false, bdVar.D, (Boolean) null, (g35.h) null, 0, (k61.cp) null, bdVar.J, 2008));
        }
        return z ? new r(wVar, arrayList2, false, dVar, 28) : new s(wVar, 2, arrayList2, dVar);
    }
}
