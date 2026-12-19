package d71;

import android.os.Build;
import d54.z7;
import d72.s4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes3.dex */
public final class n6 {
    public final d68.fc B;
    public final nn B0;
    public final d69.c B1;
    public final h0.jh B2;
    public final h9.dq B3;
    public final h9.c6 B4;
    public final h9.c6 B5;
    public final k3.b1 B6;
    public final q4 B7;
    public final boolean B8;
    public final boolean B9;
    public final b2 BB;
    public final s4 BC;
    public final p69.b BD;
    public final k61.cp BF;
    public final hf BG;
    public final d68.c8 C;
    public final q D;
    public final p69.b F;
    public final p69.b G;
    public final p69.b H;
    public final p69.b J;
    public final int K;
    public final p69.b L;
    public final p69.g M;
    public final d69.db N;
    public final d69.fq P;
    public final p69.g Q;
    public final List R;
    public final d69.f8 S;
    public final b09.t T;
    public final l88.cr V;
    public final d69.f7 W;
    public final p69.b X;
    public final b2 Z;

    public n6(d68.fc fcVar, d68.c8 c8Var, q qVar, p69.b bVar, p69.b bVar2, p69.b bVar3, p69.b bVar4, int i, p69.b bVar5, p69.g gVar, d69.db dbVar, d69.fq fqVar, p69.g gVar2, List list, d69.f8 f8Var, b09.t tVar, l88.cr crVar, d69.f7 f7Var, p69.b bVar6, b2 b2Var, nn nnVar, d69.c cVar, h0.jh jhVar, h9.c6 c6Var, h9.c6 c6Var2, h9.c6 c6Var3, k3.b1 b1Var, q4 q4Var, boolean z, boolean z8, b2 b2Var2, s4 s4Var, p69.b bVar7, k61.cp cpVar) {
        this.B = fcVar;
        this.C = c8Var;
        this.D = qVar;
        this.F = bVar;
        this.G = bVar2;
        this.H = bVar3;
        this.J = bVar4;
        this.K = i;
        this.L = bVar5;
        this.M = gVar;
        this.N = dbVar;
        this.P = fqVar;
        this.Q = gVar2;
        this.R = list;
        this.S = f8Var;
        this.T = tVar;
        this.V = crVar;
        this.W = f7Var;
        this.X = bVar6;
        this.Z = b2Var;
        this.B0 = nnVar;
        this.B1 = cVar;
        this.B2 = jhVar;
        this.B3 = c6Var;
        this.B4 = c6Var2;
        this.B5 = c6Var3;
        this.B6 = b1Var;
        this.B7 = q4Var;
        this.B8 = z;
        this.B9 = z8;
        this.BB = b2Var2;
        this.BC = s4Var;
        this.BD = bVar7;
        this.BF = cpVar;
        this.BG = qVar.C.contains(d68.bg.SheetScrim) ? new hf(qVar) : null;
    }

    public final void B(p69.j jVar, o6.h hVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1509342198);
        int iGB = g51.d.GB(bfVar, this, i, g51.d.V(bfVar, hVar, i, g51.d.G5(bfVar, jVar, i, i)));
        if (g51.d.JF(bfVar, iGB)) {
            List listC = C(jVar, bfVar, (iGB & 14) | ((iGB >> 3) & 112));
            b2 b2Var = this.Z;
            if (b2Var == null) {
                b2Var = b2.F;
            }
            m9.L(listC, hVar, b2Var, bfVar, iGB & 112);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new b00.q((Object) this, (Object) jVar, (Object) hVar, i, (byte) 24);
        }
    }

    /* JADX WARN: Code duplicated, block: B:161:0x04f0  */
    /* JADX WARN: Code duplicated, block: B:196:0x05e0  */
    /* JADX WARN: Code duplicated, block: B:198:0x05e5  */
    /* JADX WARN: Code duplicated, block: B:200:0x05e9  */
    /* JADX WARN: Code duplicated, block: B:202:0x05f0  */
    /* JADX WARN: Code duplicated, block: B:207:0x0602  */
    /* JADX WARN: Code duplicated, block: B:209:0x0607  */
    /* JADX WARN: Code duplicated, block: B:211:0x060b  */
    /* JADX WARN: Code duplicated, block: B:213:0x0612  */
    /* JADX WARN: Code duplicated, block: B:241:0x06cb  */
    /* JADX WARN: Code duplicated, block: B:244:0x06d9  */
    public final List C(p69.j jVar, h9.m mVar, int i) {
        p77.b bVar;
        b0 b0Var;
        p69.b bVar2;
        p77.b bVar3;
        p77.b bVar4;
        r rVar;
        boolean z;
        int i24;
        r rVar2;
        r rVar3;
        r rVar4;
        boolean z8;
        int i39;
        boolean z10;
        int i100;
        boolean z11;
        d69.b bVarF;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CD(81545994);
        int iM = M();
        q qVar = this.D;
        d69.f0 f0Var = qVar.F;
        d69.g1 g1Var = qVar.B;
        final String strN = N(bfVar);
        Object obj = (p92.p) bfVar.Q(k43.b.B);
        Object obj2 = (m4.cg) bfVar.Q(m4.cm.F);
        Object objBV = bfVar.BV();
        if (objBV == h9.l.B) {
            objBV = h9.j.B0(bfVar);
            bfVar.CQ(objBV);
        }
        Object obj3 = (p90.b8) objBV;
        boolean zF = F();
        d69.fs fsVar = d69.fs.CG;
        d68.fc fcVar = this.B;
        Iterable<d68.bf> iterable = this.R;
        if (!zF || g1Var.R() != fsVar) {
            if (!F() && g1Var.B4() && !H() && fcVar.C.K2 == null) {
                ArrayList arrayList = new ArrayList();
                Iterator it = iterable.iterator();
                while (true) {
                    iterable = arrayList;
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (((d68.bf) next).B()) {
                        arrayList.add(next);
                    }
                }
            } else {
                iterable = p52.b9.CF;
            }
        }
        ArrayList arrayListR = d37.b5.R(1858400776, bfVar);
        for (d68.bf bfVar2 : iterable) {
            bfVar.C8(381849281, bfVar2);
            d68.bd bdVarD = bfVar2.D(fcVar.C.JX, strN, bfVar);
            bfVar.Z(false);
            p51.k kVar = bdVarD != null ? new p51.k(bfVar2, bdVarD) : null;
            if (kVar != null) {
                arrayListR.add(kVar);
            }
        }
        bfVar.Z(false);
        final ArrayList arrayList2 = new ArrayList();
        final ArrayList arrayList3 = new ArrayList();
        int size = arrayListR.size();
        int i101 = 0;
        while (i101 < size) {
            Object obj4 = arrayListR.get(i101);
            i101++;
            p51.k kVar2 = (p51.k) obj4;
            if (F() || !((d68.bd) kVar2.CG).H) {
                arrayList3.add(obj4);
            } else {
                arrayList2.add(obj4);
            }
        }
        p69.b bVar5 = f0Var.P() ? this.X : null;
        ArrayList arrayList4 = new ArrayList(p52.b3.B5(arrayList3, 10));
        int size2 = arrayList3.size();
        int i102 = 0;
        while (i102 < size2) {
            Object obj5 = arrayList3.get(i102);
            i102++;
            arrayList4.add((d68.bd) ((p51.k) obj5).CG);
        }
        final byte b = 0;
        v vVarD = z.D(arrayList4, !F(), i9.k.G(-1847298525, new p69.j() { // from class: d71.n0
            @Override // p69.j
            public final Object invoke(Object obj6, Object obj7) {
                byte b44 = b;
                p51.b2 b2Var = p51.b2.B;
                String str = strN;
                n6 n6Var = this;
                List list = arrayList3;
                h9.m mVar2 = (h9.m) obj6;
                int iIntValue = ((Integer) obj7).intValue();
                switch (b44) {
                    case 0:
                        if (!g51.d.J9(mVar2, iIntValue)) {
                            ((h9.bf) mVar2).C4();
                        } else {
                            Iterator it2 = list.iterator();
                            while (it2.hasNext()) {
                                d68.bf bfVar3 = (d68.bf) ((p51.k) it2.next()).CF;
                                h9.bf bfVar4 = (h9.bf) mVar2;
                                bfVar4.C8(1323459202, bfVar3);
                                bfVar3.C(n6Var.B.C.JX, str, bfVar4, 0);
                                bfVar4.Z(false);
                            }
                        }
                        break;
                    default:
                        if (!g51.d.J9(mVar2, iIntValue)) {
                            ((h9.bf) mVar2).C4();
                        } else {
                            Iterator it3 = list.iterator();
                            while (it3.hasNext()) {
                                d68.bf bfVar5 = (d68.bf) ((p51.k) it3.next()).CF;
                                h9.bf bfVar6 = (h9.bf) mVar2;
                                bfVar6.C8(-405631024, bfVar5);
                                bfVar5.C(n6Var.B.C.JX, str, bfVar6, 0);
                                bfVar6.Z(false);
                            }
                        }
                        break;
                }
                return b2Var;
            }
        }, bfVar), 4);
        ArrayList arrayList5 = new ArrayList(p52.b3.B5(arrayList2, 10));
        int size3 = arrayList2.size();
        int i103 = 0;
        while (i103 < size3) {
            Object obj6 = arrayList2.get(i103);
            i103++;
            arrayList5.add((d68.bd) ((p51.k) obj6).CG);
        }
        final byte b44 = 1;
        v vVarD2 = z.D(arrayList5, false, i9.k.G(2055713823, new p69.j() { // from class: d71.n0
            @Override // p69.j
            public final Object invoke(Object obj7, Object obj8) {
                byte b410 = b44;
                p51.b2 b2Var = p51.b2.B;
                String str = strN;
                n6 n6Var = this;
                List list = arrayList2;
                h9.m mVar2 = (h9.m) obj7;
                int iIntValue = ((Integer) obj8).intValue();
                switch (b410) {
                    case 0:
                        if (!g51.d.J9(mVar2, iIntValue)) {
                            ((h9.bf) mVar2).C4();
                        } else {
                            Iterator it2 = list.iterator();
                            while (it2.hasNext()) {
                                d68.bf bfVar3 = (d68.bf) ((p51.k) it2.next()).CF;
                                h9.bf bfVar4 = (h9.bf) mVar2;
                                bfVar4.C8(1323459202, bfVar3);
                                bfVar3.C(n6Var.B.C.JX, str, bfVar4, 0);
                                bfVar4.Z(false);
                            }
                        }
                        break;
                    default:
                        if (!g51.d.J9(mVar2, iIntValue)) {
                            ((h9.bf) mVar2).C4();
                        } else {
                            Iterator it3 = list.iterator();
                            while (it3.hasNext()) {
                                d68.bf bfVar5 = (d68.bf) ((p51.k) it3.next()).CF;
                                h9.bf bfVar6 = (h9.bf) mVar2;
                                bfVar6.C8(-405631024, bfVar5);
                                bfVar5.C(n6Var.B.C.JX, str, bfVar6, 0);
                                bfVar6.Z(false);
                            }
                        }
                        break;
                }
                return b2Var;
            }
        }, bfVar), 2);
        d69.f8 f8Var = this.S;
        if (f8Var == null || !((Boolean) f8Var.J.getValue()).booleanValue() || qVar.B.R() != fsVar) {
            f8Var = null;
        }
        Class cls = null;
        int i104 = 0;
        if (f8Var == null) {
            bfVar.CD(1776808876);
            bfVar.Z(false);
            bVar = null;
        } else {
            bfVar.CD(1776808877);
            bVar = (p70.m) g51.r.C(bfVar, bfVar.L(f8Var), new n5(0, f8Var, cls, "", "c9c04d4775e2", i104, (byte) 2));
            bfVar.Z(false);
        }
        d69.f0 f0Var2 = qVar.F;
        d69.fh fhVar = new d69.fh(f0Var2.B(d69.n.CJ), f0Var2.B(d69.n.CK));
        if (fhVar.B == null && fhVar.C == null) {
            fhVar = null;
        }
        if (H()) {
            fhVar = null;
        }
        Boolean boolB = f0Var.B(d69.n.CM);
        if (H()) {
            boolB = null;
        }
        Boolean boolB2 = qVar.F.B(d69.n.CN);
        if (H()) {
            boolB2 = null;
        }
        p77.b bVar6 = (p70.m) g51.r.C(bfVar, bfVar.L(f0Var), new mb(1, f0Var, cls, "", "9c24716f91ce", i104, (byte) 9));
        d69.b2 b2VarH = qVar.F.H();
        if (b2VarH == null || H()) {
            b2VarH = null;
        }
        Class cls2 = null;
        int i105 = 0;
        if ((g1Var.BX(this.C) || (g1Var.M0.contains(d68.bg.ViewerShare) && p70.q.H(f0Var.B1(), Boolean.TRUE))) && !H()) {
            bfVar.CD(1858450034);
            b0Var = new b0(b1.CL, g98.d.F.JK, R.string._0_resource_name_obfuscated_res_0x7f1412fb, 0, g1.BB(g1Var, f0Var), (g35.h) null, (Boolean) null, (g35.h) null, 0, this.BF, (p69.b) g51.r.C(bfVar, bfVar.N(this), new n3(this, (byte) 7)), 1000);
            bfVar.Z(false);
        } else {
            bfVar.CD(1777548536);
            bfVar.Z(false);
            b0Var = null;
        }
        Object obj7 = this.B1;
        if (obj7 == null || H()) {
            obj7 = null;
        }
        if (obj7 == null) {
            bfVar.CD(1777955597);
            bfVar.Z(false);
            bVar2 = null;
        } else {
            bfVar.CD(1777955598);
            bVar2 = (p69.b) g51.r.C(bfVar, bfVar.N(obj3) | bfVar.N(obj2) | bfVar.N(obj7) | bfVar.N(obj), new c18.t(obj3, obj2, obj7, obj, (byte) 27));
            bfVar.Z(false);
        }
        int i106 = 0;
        if (hw.P(f0Var)) {
            bfVar.CD(1778348709);
            bVar3 = (p70.m) g51.r.C(bfVar, bfVar.L(g1Var), new n5(i106, g1Var, null, "", "b3602cac3904", i104, (byte) 0));
            bfVar.Z(false);
        } else {
            bfVar.CD(1778377848);
            bfVar.Z(false);
            bVar3 = null;
        }
        b2 b2Var = this.BB;
        d52.cn cnVar = null;
        if (b2Var != null) {
            List listL = f0Var.L();
            if (listL != null && !((ArrayList) listL).isEmpty()) {
                b2Var = null;
            }
            if (b2Var != null) {
                int i107 = fd.B;
                cnVar = new d52.cn((Object) f0Var, (Object) g1Var, (Object) b2Var, false, (byte) 11);
                if (!f0Var.N()) {
                    cnVar = null;
                }
            }
        }
        d69.bj bjVarZ = f0Var.Z();
        byte b56 = 1;
        if (bjVarZ == null || !bjVarZ.K0) {
            bfVar.CD(1778731000);
            bfVar.Z(false);
            bVar4 = null;
        } else {
            bfVar.CD(1778704744);
            bVar4 = (p70.m) g51.r.C(bfVar, bfVar.L(g1Var), new n5(0, g1Var, cls2, "", "0729dce998f1", i105, (byte) 1));
            bfVar.Z(false);
        }
        d69.bj bjVarZ2 = f0Var.Z();
        Boolean bool = bjVarZ2 != null ? bjVarZ2.K2 : null;
        p77.b bVar7 = (p70.m) g51.r.C(bfVar, bfVar.L(g1Var), new mb(1, g1Var, cls2, "", "cf5a12df732c", i105, (byte) 8));
        p69.j jVar2 = (p69.j) bfVar.Q(z.B);
        if (jVar2 == null) {
            jVar2 = hw.F;
            if (bVar5 == null || (bVarF = f0Var.F()) == null || !bVarF.KG) {
                jVar2 = null;
            }
        }
        if (this.B9 || this.B8) {
            jVar2 = null;
        }
        Object obj8 = this.N;
        if (obj8 == null) {
            bfVar.CD(1779247708);
            bfVar.Z(false);
            rVar = null;
        } else {
            bfVar.CD(1779247709);
            rVar = new r(w.K7, p52.v.S(new b0(b1.K5, g98.d.F.F3, R.string._0_resource_name_obfuscated_res_0x7f1402a2, 0, f0Var.R(), (g35.h) null, (Boolean) null, (g35.h) null, 0, (k61.cp) null, (p69.b) g51.r.C(bfVar, bfVar.L(obj8) | bfVar.N(this), new kj(obj8, this, (byte) 15)), 2024)), false, null, 52);
            bfVar.Z(false);
        }
        boolean zBooleanValue = ((Boolean) f0Var.L9.getValue()).booleanValue();
        s4 s4Var = this.BC;
        r rVar5 = null;
        if (s4Var != null) {
            d69.b bVarF2 = f0Var.F();
            String str = null;
            if (bVarF2 != null) {
                if (f0Var.B5() || !((Boolean) f0Var.CG.invoke()).booleanValue()) {
                    bVarF2 = null;
                }
                if (bVarF2 != null) {
                    str = bVarF2.KC;
                }
            }
            if (str != null ? str.equals(k32.dg.C(s4Var.B)) : false) {
                rVar5 = new r(w.K6, p52.v.S(new b0(b1.K4, g98.d.F.KV, R.string._0_resource_name_obfuscated_res_0x7f1412ba, 0, false, (g35.h) null, (Boolean) null, (g35.h) null, 0, (k61.cp) null, this.BD, 1912)), false, null, 52);
            }
        }
        p69.g gVar = (p69.g) bVar6;
        p69.b bVar8 = (p69.b) g51.r.C(bfVar, bfVar.N(this), new n3(this, (byte) 8));
        p69.b bVar9 = (p69.b) g51.r.C(bfVar, bfVar.N(this), new n3(this, (byte) 9));
        p69.b bVar10 = (p69.b) bVar;
        Object obj9 = (p69.g) g51.r.C(bfVar, bfVar.N(this), new n1(this, b56));
        p69.b bVar11 = (p69.b) bVar3;
        p69.b bVar12 = (p69.b) bVar4;
        p69.g gVar2 = (p69.g) bVar7;
        h9.b7 b7Var = m9.B;
        bfVar.CD(-678507775);
        g98.c cVar = g98.d.F;
        List listS = p52.v.S(new b0(b1.CM, cVar.S, R.string._0_resource_name_obfuscated_res_0x7f1403b7, 0, false, (g35.h) null, (Boolean) null, (g35.h) null, 0, (k61.cp) null, bVar9, 2040));
        d69.f7 f7Var = this.W;
        if (b0Var == null && f7Var == null && bVar2 == null) {
            z = rVar != null;
        }
        k34.b bVar13 = (k34.b) bfVar.Q(k34.c.C);
        boolean z12 = bfVar.Q(k34.c.D) == k34.b.Session;
        t tVar = jVar != null ? new t(jVar) : null;
        v sVar = null;
        if (fhVar == null) {
            bfVar.CD(-1307067872);
            bfVar.Z(false);
        } else {
            bfVar.CD(-1307067871);
            p69.b bVar14 = (p69.b) g51.r.C(bfVar, bfVar.L(gVar), new d43.g(gVar, (byte) 22));
            p69.b bVar15 = (p69.b) g51.r.C(bfVar, bfVar.L(gVar), new d43.g(gVar, (byte) 23));
            h9.b7 b7Var2 = z.B;
            Boolean bool2 = fhVar.B;
            b0 b0Var2 = bool2 != null ? new b0(b1.CF, cVar.LS, R.string._0_resource_name_obfuscated_res_0x7f1402b5, 0, bool2.booleanValue(), (g35.h) null, (Boolean) null, (g35.h) null, 0, (k61.cp) null, bVar14, 2024) : null;
            Boolean bool3 = fhVar.C;
            List listC0 = p52.t.C0(new b0[]{b0Var2, bool3 != null ? new b0(b1.CG, cVar.LR, R.string._0_resource_name_obfuscated_res_0x7f1402ad, 0, bool3.booleanValue(), (g35.h) null, (Boolean) null, (g35.h) null, 0, (k61.cp) null, bVar15, 2024) : null});
            if (((ArrayList) listC0).isEmpty()) {
                iM = 0;
            }
            if (iM != 0) {
                int iX = d2.fn.X(iM);
                w wVar = w.CG;
                if (iX == 0) {
                    sVar = new s(wVar, 6, listC0, null);
                } else if (iX == 1) {
                    sVar = new r(wVar, listC0, true, null, 56);
                }
            }
            bfVar.Z(false);
        }
        s sVar2 = null;
        if (b2VarH != null) {
            h9.b7 b7Var3 = z.B;
            boolean z13 = b2VarH.B;
            g98.d dVar = z13 ? cVar.PC : cVar.PB;
            if (z13) {
                boolean z14 = b2VarH.C;
                i39 = R.string._0_resource_name_obfuscated_res_0x7f1403b3;
                if (!z14) {
                    i39 = R.string._0_resource_name_obfuscated_res_0x7f1403b2;
                    if (!z13) {
                        if (b2VarH.C) {
                            i39 = R.string._0_resource_name_obfuscated_res_0x7f1403b1;
                        } else {
                            z10 = b2VarH.D;
                            i39 = R.string._0_resource_name_obfuscated_res_0x7f1403b0;
                            if (z10) {
                                i39 = R.string._0_resource_name_obfuscated_res_0x7f1403b1;
                            }
                        }
                    }
                }
            } else {
                i39 = R.string._0_resource_name_obfuscated_res_0x7f1403b2;
                if (!z13) {
                    if (b2VarH.C) {
                        z10 = b2VarH.D;
                        i39 = R.string._0_resource_name_obfuscated_res_0x7f1403b0;
                        if (z10) {
                            i39 = R.string._0_resource_name_obfuscated_res_0x7f1403b1;
                        }
                    } else {
                        i39 = R.string._0_resource_name_obfuscated_res_0x7f1403b1;
                    }
                }
            }
            Boolean boolValueOf = Boolean.valueOf(z13);
            boolean z15 = b2VarH.B;
            if (z15) {
                boolean z16 = b2VarH.C;
                i100 = R.string._0_resource_name_obfuscated_res_0x7f1403af;
                if (!z16) {
                    i100 = R.string._0_resource_name_obfuscated_res_0x7f1403ae;
                    if (!z15) {
                        if (b2VarH.C) {
                            i100 = R.string._0_resource_name_obfuscated_res_0x7f1403ad;
                        } else {
                            z11 = b2VarH.D;
                            i100 = R.string._0_resource_name_obfuscated_res_0x7f1403ac;
                            if (z11) {
                                i100 = R.string._0_resource_name_obfuscated_res_0x7f1403ad;
                            }
                        }
                    }
                }
            } else {
                i100 = R.string._0_resource_name_obfuscated_res_0x7f1403ae;
                if (!z15) {
                    if (b2VarH.C) {
                        z11 = b2VarH.D;
                        i100 = R.string._0_resource_name_obfuscated_res_0x7f1403ac;
                        if (z11) {
                            i100 = R.string._0_resource_name_obfuscated_res_0x7f1403ad;
                        }
                    } else {
                        i100 = R.string._0_resource_name_obfuscated_res_0x7f1403ad;
                    }
                }
            }
            sVar2 = new s(w.CH, 4, p52.v.S(new b0(b1.CH, dVar, R.string._0_resource_name_obfuscated_res_0x7f1403ab, i39, false, (g35.h) null, boolValueOf, new g35.h(i100), b2VarH.G, (k61.cp) null, bVar8, 1200)), null);
        }
        s sVar3 = vVarD instanceof s ? (s) vVarD : null;
        s sVar4 = null;
        r rVar6 = null;
        if (bVar5 != null) {
            h9.b7 b7Var4 = z.B;
            sVar4 = new s(w.CL, 5, p52.v.S(new b0(b1.K6, cVar.C7, R.string._0_resource_name_obfuscated_res_0x7f14028a, 0, false, (g35.h) null, (Boolean) null, (g35.h) null, 0, (k61.cp) null, bVar5, 2040)), null);
        }
        s sVar5 = b0Var != null ? new s(w.CN, 3, p52.v.S(b0Var), null) : null;
        List list = listS;
        if (z) {
            list = null;
        }
        w wVar2 = w.CP;
        s sVar6 = list != null ? new s(wVar2, 3, list, null) : null;
        if (bVar5 != null) {
            f7Var = null;
        }
        if (f7Var == null) {
            bfVar.CD(-1305754061);
            bfVar.Z(false);
            rVar2 = null;
        } else {
            bfVar.CD(-1305754060);
            g98.d dVar2 = cVar.C7;
            if (bVar13.ordinal() == 1) {
                i24 = R.string._0_resource_name_obfuscated_res_0x7f14029c;
            } else {
                d68.dx dxVar = f7Var.C;
                if (dxVar == null) {
                    o80.k.X();
                    return null;
                }
                if (dxVar instanceof d68.dv) {
                    i24 = R.string._0_resource_name_obfuscated_res_0x7f14029b;
                } else if (((d68.dw) dxVar).JZ.ordinal() != 0) {
                    i24 = R.string._0_resource_name_obfuscated_res_0x7f14029c;
                } else {
                    i24 = R.string._0_resource_name_obfuscated_res_0x7f14029d;
                    if (z12) {
                        d68.dt dtVar = f7Var.B;
                        d68.ds dsVar = dtVar instanceof d68.ds ? (d68.ds) dtVar : null;
                        if ((dsVar != null ? dsVar.JZ : null) == k26.bk.CG) {
                            i24 = R.string._0_resource_name_obfuscated_res_0x7f14029c;
                        } else {
                            i24 = R.string._0_resource_name_obfuscated_res_0x7f14029b;
                        }
                    }
                }
            }
            rVar2 = new r(w.JX, p52.v.S(new b0(b1.CN, dVar2, i24, 0, false, (g35.h) null, (Boolean) null, (g35.h) null, 0, (k61.cp) null, (p69.b) g51.r.C(bfVar, bfVar.L(obj9) | bfVar.L(f7Var), new kj(obj9, f7Var, (byte) 8)), 2040)), true, null, 56);
            bfVar.Z(false);
        }
        if (boolB == null) {
            bfVar.CD(-1305430979);
            bfVar.Z(false);
            rVar3 = null;
        } else {
            bfVar.CD(-1305430978);
            boolean zBooleanValue2 = boolB.booleanValue();
            p69.b bVar16 = (p69.b) g51.r.C(bfVar, bfVar.L(gVar), new d43.g(gVar, (byte) 24));
            h9.b7 b7Var5 = z.B;
            rVar3 = new r(w.K0, p52.v.S(new b0(b1.JX, cVar.GJ, R.string._0_resource_name_obfuscated_res_0x7f1402b3, 0, zBooleanValue2, (g35.h) null, (Boolean) null, (g35.h) null, 0, (k61.cp) null, bVar16, 2024)), true, null, 40);
            bfVar.Z(false);
        }
        r rVar7 = bVar12 != null ? new r(w.K4, p52.v.S(new b0(b1.K2, cVar.BX, R.string._0_resource_name_obfuscated_res_0x7f140297, 0, false, (g35.h) null, (Boolean) null, (g35.h) null, 0, (k61.cp) null, bVar12, 2040)), false, null, 60) : null;
        if (bool == null) {
            bfVar.CD(-1304917309);
            bfVar.Z(false);
            rVar4 = null;
        } else {
            bfVar.CD(-1304917308);
            boolean zBooleanValue3 = bool.booleanValue();
            int i108 = R.string._0_resource_name_obfuscated_res_0x7f140298;
            if (zBooleanValue3) {
                i108 = R.string._0_resource_name_obfuscated_res_0x7f14029e;
            }
            rVar4 = new r(w.K5, p52.v.S(new b0(b1.K3, cVar.C7, i108, 0, false, (g35.h) null, (Boolean) null, (g35.h) null, 0, (k61.cp) null, (p69.b) g51.r.C(bfVar, bfVar.L(gVar2) | bfVar.M(zBooleanValue3), new d64.bq(gVar2, zBooleanValue3, (byte) 1)), 2040)), false, null, 60);
            bfVar.Z(false);
        }
        if (!z) {
            listS = null;
        }
        r rVar8 = listS != null ? new r(wVar2, listS, false, null, 60) : null;
        r rVar9 = bVar2 != null ? new r(w.JZ, p52.v.S(new b0(b1.CP, cVar.GG, R.string._0_resource_name_obfuscated_res_0x7f14103e, 0, false, (g35.h) null, (Boolean) null, (g35.h) null, 0, (k61.cp) null, bVar2, 2040)), false, null, 60) : null;
        byte b78 = 21;
        if (boolB2 == null) {
            bfVar.CD(-1304036103);
            bfVar.Z(false);
        } else {
            bfVar.CD(-1304036102);
            boolean zBooleanValue4 = boolB2.booleanValue();
            p69.b bVar17 = (p69.b) g51.r.C(bfVar, bfVar.L(gVar), new d43.g(gVar, b78));
            h9.b7 b7Var6 = z.B;
            rVar6 = new r(w.K1, p52.v.S(new b0(b1.JZ, cVar.FW, R.string._0_resource_name_obfuscated_res_0x7f1402a5, 0, zBooleanValue4, (g35.h) null, (Boolean) null, (g35.h) null, 0, (k61.cp) null, bVar17, 2024)), false, null, 44);
            bfVar.Z(false);
        }
        r rVar10 = bVar11 != null ? new r(w.K2, p52.v.S(new b0(b1.K0, cVar.GP, R.string._0_resource_name_obfuscated_res_0x7f1402a1, 0, false, (g35.h) null, (Boolean) null, (g35.h) null, 0, (k61.cp) null, bVar11, 2040)), false, null, 60) : null;
        r rVar11 = cnVar != null ? new r(w.K3, p52.v.S(new b0(b1.K1, cVar.KW, R.string._0_resource_name_obfuscated_res_0x7f1402a3, 0, false, (g35.h) null, (Boolean) null, (g35.h) null, 0, (k61.cp) null, (p69.b) cnVar, 2040)), false, null, 60) : null;
        r rVar12 = vVarD instanceof r ? (r) vVarD : null;
        r rVar13 = null;
        if (bVar10 != null) {
            h9.b7 b7Var7 = z.B;
            rVar13 = new r(w.CM, p52.v.S(new b0(b1.CK, cVar.J, R.string._0_resource_name_obfuscated_res_0x7f140263, 0, false, (g35.h) null, (Boolean) null, (g35.h) null, 0, (k61.cp) null, bVar10, 2040)), false, null, 60);
        }
        if (zBooleanValue) {
            rVar = null;
        }
        List listC1 = p52.t.C0(new v[]{tVar, sVar, sVar2, sVar3, vVarD2, sVar4, sVar5, sVar6, rVar2, rVar3, rVar7, rVar4, rVar8, rVar9, rVar6, rVar10, rVar11, rVar12, rVar13, rVar, rVar5});
        if (jVar2 != null) {
            ArrayList arrayList6 = new ArrayList();
            ArrayList arrayList7 = (ArrayList) listC1;
            int size4 = arrayList7.size();
            int i109 = 0;
            while (i109 < size4) {
                Object obj10 = arrayList7.get(i109);
                i109++;
                if (obj10 instanceof s) {
                    arrayList6.add(obj10);
                }
            }
            ArrayList arrayList8 = new ArrayList();
            int size5 = arrayList6.size();
            int i110 = 0;
            while (i110 < size5) {
                Object obj11 = arrayList6.get(i110);
                i110++;
                s sVar7 = (s) obj11;
                w wVar3 = sVar7.B;
                List list2 = sVar7.D;
                if (list2 != null && list2.isEmpty()) {
                    z8 = false;
                    break;
                }
                Iterator it2 = list2.iterator();
                do {
                    if (!it2.hasNext()) {
                        z8 = false;
                        break;
                    }
                    z8 = true;
                } while (!p70.q.H(((b0) it2.next()).K4, Boolean.TRUE));
                if (((Boolean) jVar2.invoke(wVar3, Boolean.valueOf(z8))).booleanValue()) {
                    arrayList8.add(obj11);
                }
            }
            if (!arrayList8.isEmpty()) {
                List listCX = p52.b2.CX(listC1, p52.b2.DZ(arrayList8));
                Iterator it3 = listCX.iterator();
                int i111 = 0;
                while (true) {
                    if (!it3.hasNext()) {
                        i111 = -1;
                        break;
                    }
                    v vVar = (v) it3.next();
                    if ((vVar instanceof r) && m9.H.contains(((r) vVar).B)) {
                        break;
                    }
                    i111++;
                }
                Integer numValueOf = Integer.valueOf(i111);
                if (i111 < 0) {
                    numValueOf = null;
                }
                int iIntValue = numValueOf != null ? numValueOf.intValue() : listCX.size();
                List listDJ = p52.b2.DJ(listCX, iIntValue);
                ArrayList arrayList9 = new ArrayList(p52.b3.B5(arrayList8, 10));
                int size6 = arrayList8.size();
                int i112 = 0;
                while (i112 < size6) {
                    Object obj12 = arrayList8.get(i112);
                    i112++;
                    s sVar8 = (s) obj12;
                    arrayList9.add(new r(sVar8.B, sVar8.D, false, sVar8.F, 28));
                }
                listC1 = p52.b2.CZ(p52.b2.CZ(listDJ, arrayList9), p52.b2.BT(listCX, iIntValue));
            }
        }
        bfVar.Z(false);
        bfVar.Z(false);
        return listC1;
    }

    public final j6.w D(h9.bf bfVar, int i) {
        j6.w wVarF;
        bfVar.CD(-1126508250);
        d69.c cVar = this.B1;
        if (cVar == null || H()) {
            cVar = null;
        }
        j6.s sVar = j6.s.CF;
        if (cVar != null) {
            String str = cVar.B;
            hf hfVar = this.BG;
            byte b = 1;
            if (hfVar != null && hfVar.B.F.B6()) {
                str = null;
            }
            if (str != null) {
                g92.t tVar = null;
                if (!((Boolean) bfVar.Q(g92.b2.B)).booleanValue() || Build.VERSION.SDK_INT < 28) {
                    bfVar.CD(1067680247);
                    bfVar.Z(false);
                } else {
                    bfVar.CD(1067609785);
                    q qVar = this.D;
                    String strJ = qVar.F.J();
                    if (strJ == null) {
                        bfVar.CD(1067609784);
                        bfVar.Z(false);
                    } else {
                        bfVar.CD(1067609785);
                        String str2 = this.B.C.JX;
                        String strN = N(bfVar);
                        p79.v vVar = d68.b2.B;
                        bfVar.CD(-1487945863);
                        p92.p pVar = (p92.p) bfVar.Q(k43.b.B);
                        if (pVar == null) {
                            bfVar.Z(false);
                        } else {
                            h34.df dfVar = (h34.df) g17.b.C(h34.df.class, bfVar);
                            Object obj = (c68.b1) g17.b.C(c68.b1.class, bfVar);
                            boolean zL = bfVar.L(dfVar) | bfVar.L(obj) | bfVar.L(qVar) | bfVar.L(str2) | bfVar.L(strN) | bfVar.L(strJ) | bfVar.L(pVar);
                            Object objBV = bfVar.BV();
                            if (zL || objBV == h9.l.B) {
                                objBV = d68.b2.H(dfVar, new z7(qVar, b), str2, strN, strJ, pVar, new f73.j(obj, (Object) c70.ph.CODE_ARTIFACT_TITLE, (byte) 25));
                                bfVar.CQ(objBV);
                            }
                            tVar = (g92.t) objBV;
                            bfVar.Z(false);
                        }
                        bfVar.Z(false);
                    }
                    bfVar.Z(false);
                }
                if (tVar != null) {
                    bfVar.CD(-242651704);
                    wVarF = g92.b2.C(sVar, tVar, true, 0.0f, bfVar, 4);
                } else {
                    bfVar.CD(-242650094);
                    wVarF = g92.b2.F(sVar, 4, true, (p69.b) g51.r.C(bfVar, bfVar.L(str), new d52.w(str, (byte) 2)), bfVar, 438);
                }
                bfVar.Z(false);
                j6.w wVarB6 = e4.dn.B6(k56.b.BL(sVar, 48.0f, 0.0f, 0.0f, 14).TS(wVarF), null, 3);
                bfVar.Z(false);
                return wVarB6;
            }
        }
        bfVar.Z(false);
        return sVar;
    }

    public final boolean F() {
        return this.D.B.BX(this.C) && !H();
    }

    public final k3.b1 G() {
        k3.b1 b1VarS = this.D.F.S();
        if (!((Boolean) this.B4.getValue()).booleanValue()) {
            b1VarS = null;
        }
        if (b1VarS == null && (b1VarS = (k3.b1) this.B5.getValue()) == null) {
            b1VarS = this.B6;
        }
        if (b1VarS == null || !J()) {
            return null;
        }
        return b1VarS;
    }

    public final boolean H() {
        return this.D.F.B5();
    }

    public final boolean J() {
        d69.g1 g1Var = this.D.B;
        if (H()) {
            return false;
        }
        d69.b8 b8Var = (d69.b8) g1Var.LV.getValue();
        if (b8Var == null || b8Var.CG) {
            return g1Var.R() == d69.fs.CF || g1Var.R() == d69.fs.CG;
        }
        return false;
    }

    public final h0.jh K() {
        h0.jh jhVar;
        d69.fq fqVar = this.P;
        if (fqVar != null && (jhVar = fqVar.N) != null) {
            return jhVar;
        }
        if (this.B1 != null) {
            return this.B2;
        }
        return null;
    }

    public final p69.j L() {
        q qVar = this.D;
        d69.f0 f0Var = qVar.F;
        d69.cr crVar = ((d69.p) f0Var.KD.getValue()).J;
        if (f0Var.B(d69.n.CM) == null) {
            crVar = null;
        }
        if (H()) {
            crVar = null;
        }
        b2 b2Var = this.BB;
        i9.d dVarG = b2Var != null ? fd.G(qVar.B, qVar.F, b2Var) : null;
        return crVar == null ? dVarG : new i9.d(1063659582, new d37.fn(crVar, this, dVarG, (byte) 22), true);
    }

    public final int M() {
        d69.f0 f0Var = this.D.F;
        d69.fh fhVar = new d69.fh(f0Var.B(d69.n.CJ), f0Var.B(d69.n.CK));
        if (fhVar.B == null && fhVar.C == null) {
            fhVar = null;
        }
        if (H()) {
            fhVar = null;
        }
        if (fhVar == null) {
            return 3;
        }
        boolean zB = this.B7.B();
        h9.b7 b7Var = z.B;
        if (zB || this.B9) {
            return 1;
        }
        Boolean bool = fhVar.B;
        Boolean bool2 = Boolean.TRUE;
        if (p70.q.H(bool, bool2) || p70.q.H(fhVar.C, bool2)) {
            return !this.B8 ? 2 : 1;
        }
        return 3;
    }

    public final String N(h9.m mVar) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CD(-2004851014);
        String strR = hw.R(this.D.F.B3(), this.B.B, bfVar, 0);
        bfVar.Z(false);
        return strR;
    }
}
