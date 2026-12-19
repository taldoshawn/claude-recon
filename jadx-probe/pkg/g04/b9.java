package g04;

import c84.cd;
import d98.fq;
import f07.bs;
import f60.dc;
import f60.gz;
import f88.f8;
import f88.k2;
import f88.k3;
import f88.kg;
import f88.kj;
import f88.kt;
import f88.kw;
import f88.lt;
import f88.m0;
import f88.tp;
import f88.v2;
import f88.v4;
import f88.v5;
import f88.v7;
import f88.vd;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import k32.d5;

/* JADX INFO: loaded from: classes.dex */
public abstract class b9 {
    public static final void B(h hVar) {
        p83.j<kw> jVarC9 = hVar.C9();
        if (jVarC9 == null || !jVarC9.isEmpty()) {
            for (kw kwVar : jVarC9) {
                if (kwVar instanceof kt) {
                    m0 m0Var = ((kt) kwVar).KB;
                    if (m0Var.isOpen() && (p6.f.BB(m0Var) instanceof v7)) {
                        p84.f fVarBuilder = hVar.C9().builder();
                        int iB = fVarBuilder.B();
                        for (int i = 0; i < iB; i++) {
                            Object obj = fVarBuilder.get(i);
                            kt ktVar = obj instanceof kt ? (kt) obj : null;
                            if (ktVar != null) {
                                m0 m0Var2 = ktVar.KB;
                                lt ltVar = m0Var2 instanceof lt ? (lt) m0Var2 : null;
                                if (ltVar != null) {
                                    kj kjVarB39 = ltVar.B39();
                                    kg kgVar = kjVarB39 instanceof kg ? (kg) kjVarB39 : null;
                                    vd vdVarB38 = kgVar != null ? kgVar.B38() : null;
                                    v7 v7Var = !(vdVarB38 instanceof v7) ? null : (v7) vdVarB38;
                                    if (v7Var != null) {
                                        fVarBuilder.set(i, kt.B(ktVar, null, null, null, false, null, null, true, null, null, false, false, false, false, false, lt.B38(ltVar, new kg(v7Var.B())), 2096127));
                                    }
                                }
                            }
                        }
                        hVar.BZ(fVarBuilder.G());
                        return;
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0071  */
    /* JADX WARN: Code duplicated, block: B:40:0x0094  */
    public static final void C(h hVar, List list) {
        String strB39;
        vd vdVarN;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            v2 v2Var = (v2) it.next();
            String strH = v2Var.H();
            k3 k3Var = (k3) fq.H(hVar.BL().B, strH);
            if (k3Var == null || (!k3Var.M && k3Var.B5 != null)) {
                if (!f89.p.B2(hVar.BL(), strH)) {
                    k2 k2VarC = v2Var.C();
                    k2.b bVarD = k2VarC.D();
                    boolean zBT = bs.BT(v2Var.N(), bVarD != null);
                    String strL = v2Var.L();
                    String str = null;
                    if (strL != null) {
                        d5 d5Var = new d5(strL);
                        if (!zBT) {
                            d5Var = null;
                        }
                        if (d5Var != null) {
                            str = d5Var.B;
                        }
                    }
                    if (bVarD != null) {
                        strB39 = bVarD.B39();
                    } else if (str != null) {
                        strB39 = str;
                        if (!fq.B4(hVar.BL().B, str)) {
                            strB39 = hVar.BL().C;
                        }
                    } else {
                        strB39 = hVar.BL().C;
                    }
                    vd vdVarN2 = v2Var.N();
                    v7 v7Var = vdVarN2 instanceof v7 ? (v7) vdVarN2 : null;
                    if (v7Var == null) {
                        vdVarN = v2Var.N();
                    } else {
                        if (!v2Var.J()) {
                            v7Var = null;
                        }
                        if (v7Var == null || (vdVarN = v7Var.B()) == null) {
                            vdVarN = v2Var.N();
                        }
                    }
                    cd cdVarG = k2VarC.G();
                    List listF = k2VarC.F();
                    List listC = k2VarC.C();
                    if (!zBT) {
                        str = strB39;
                    }
                    f89.p.R(hVar, f89.p.BF(hVar, strH, strB39, cdVarG, listF, listC, str, k2VarC.N(), k2VarC.J(), k2VarC.M(), bVarD != null ? bVarD.B41() : null, bVarD != null ? bVarD.B40() : null, k2VarC.K(), k2VarC.H(), null), p52.v.S(v5.B(f08.b.B4(strH, 0), strH, 0, k2VarC.L(), true, p52.b9.CF, false)), v2Var.B(), null, bVarD != null, v2Var.K(), new lt(new kg(vdVarN), bVarD != null), true, v2Var.J(), v2Var.D(), v2Var.G(), v2Var.F(), v2Var.M());
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0023  */
    /* JADX WARN: Code duplicated, block: B:23:0x005b  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:56:0x00d3  */
    public static final v4 D(h hVar, p69.g gVar) {
        boolean z;
        boolean z8;
        v2 v2Var;
        boolean z10;
        tp tpVar;
        p83.j<kw> jVarC9 = hVar.C9();
        ArrayList arrayList = new ArrayList();
        for (kw kwVar : jVarC9) {
            kt ktVar = kwVar instanceof kt ? (kt) kwVar : null;
            if (ktVar == null) {
                v2Var = null;
            } else {
                boolean z11 = ktVar.CP;
                boolean z12 = ktVar.JZ;
                k3 k3Var = ktVar.CG;
                m0 m0Var = ktVar.KB;
                k3 k3Var2 = ktVar.CF;
                if (k3Var2 != null) {
                    String str = k3Var2.B;
                    if (gz.B0(hVar, str) || gz.B1(hVar, str)) {
                        v2Var = null;
                    } else {
                        if (m0Var.XP() && (tpVar = (tp) fq.H(hVar.BC(), k3Var.B)) != null) {
                            z = tpVar.D();
                        }
                        vd vdVarF = v5.F(m0Var, z12, z);
                        if (vdVarF != null) {
                            j4.l lVarB = j4.k.B();
                            p69.g gVarG = lVarB != null ? lVarB.G() : null;
                            j4.l lVarC = j4.k.C(lVarB);
                            try {
                                String strL = f8.L(hVar.CL(), str);
                                j4.k.F(lVarB, lVarC, gVarG);
                                k2 k2VarR = dc.R(k3Var2, strL, z11);
                                String str2 = k3Var2.M ? k3Var2.N : k3Var2.C;
                                String str3 = null;
                                if (str2 != null) {
                                    d5 d5Var = new d5(str2);
                                    String str4 = d5Var.B;
                                    if (!bs.BT(vdVarF, z11) || p70.q.H(str4, "00000000-0000-4000-8000-000000000000")) {
                                        d5Var = null;
                                    }
                                    if (d5Var != null) {
                                        str3 = d5Var.B;
                                    }
                                }
                                if (z12 && (m0Var instanceof lt)) {
                                    z8 = true;
                                    if (p6.f.BB(m0Var) == null && ktVar.K5) {
                                        z8 = false;
                                    }
                                } else {
                                    z8 = false;
                                }
                                String str5 = k3Var2.B;
                                String str6 = k3Var.B;
                                Set set = ktVar.JX;
                                boolean z13 = ktVar.K5;
                                if (!ktVar.K6) {
                                    z10 = ((Boolean) gVar.invoke(ktVar)).booleanValue();
                                }
                                v2Var = new v2(str5, str6, k2VarR, vdVarF, set, str3, z8, z13, z10, ktVar.K7, ktVar.K8);
                            } catch (Throwable th) {
                                j4.k.F(lVarB, lVarC, gVarG);
                                throw th;
                            }
                        } else {
                            v2Var = null;
                        }
                    }
                } else {
                    v2Var = null;
                }
            }
            if (v2Var != null) {
                arrayList.add(v2Var);
            }
        }
        return new v4(arrayList, 14);
    }
}
