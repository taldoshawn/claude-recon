package f60;

import d54.ss;
import f88.k3;
import f88.k4;
import f88.k8;
import f88.kc;
import f88.kt;
import f88.kv;
import f88.lb;
import f88.lw;
import f88.m3;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class dc {
    public static final kv B(db dbVar, k26.s sVar) {
        kv kvVarG = G(dbVar);
        if (kvVarG == null) {
            return null;
        }
        if (!(dbVar instanceof jc) || p70.q.H(kvVarG.N, sVar)) {
            return kvVarG;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x012c  */
    /* JADX WARN: Code duplicated, block: B:50:0x0136  */
    /* JADX WARN: Code duplicated, block: B:84:0x0144 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:? A[LOOP:5: B:48:0x0130->B:85:?, LOOP_END, SYNTHETIC] */
    public static final f88.k2 C(db dbVar, k3 k3Var, boolean z, boolean z8) {
        List listC;
        Iterator it;
        f88.f7 text = dbVar.getText();
        String str = k3Var.B;
        p83.j<kc> jVarB = text.B(str);
        byte b = 10;
        ArrayList arrayList = new ArrayList(p52.b3.B5(jVarB, 10));
        for (kc kcVar : jVarB) {
            arrayList.add(f07.l.C4(kcVar.B().D(), kcVar.C().H()));
        }
        f88.k2 k2VarR = R(k3Var, p52.b2.C9(arrayList, "", null, null, new f53.r(b), 30), z);
        List listC2 = k2VarR.C();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            List list = (List) ((p51.k) obj).CG;
            ArrayList arrayList3 = new ArrayList(p52.b3.B5(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList3.add(c84.g6.B38((c84.g6) it2.next(), null, null, null, null, false, 95));
            }
            p52.b7.BB(arrayList2, arrayList3);
        }
        ArrayList arrayListCZ = p52.b2.CZ(listC2, arrayList2);
        f88.k2.b bVarB38 = null;
        ArrayList arrayList4 = null;
        f88.k2 k2VarB = f88.k2.B(k2VarR, null, arrayListCZ, null, null, null, 4091);
        if (z8) {
            int size2 = f88.f8.K(dbVar.getText(), str).size();
            boolean z10 = k3Var.BW;
            p83.f<k4> fVar = k3Var.BV;
            c84.cd cdVar = c84.cd.JZ;
            if (!z10) {
                if (!k3Var.BX && (fVar == null || !fVar.isEmpty())) {
                    for (k4 k4Var : fVar) {
                        if (!(k4Var.B39() instanceof lb) || k4Var.B40() != null) {
                            String strL = k2VarB.L();
                            if (size2 > 1) {
                                strL = null;
                                break;
                            }
                            List listF = k2VarB.F();
                            if (listF == null || !listF.isEmpty()) {
                                Iterator it3 = listF.iterator();
                                while (true) {
                                    if (!it3.hasNext()) {
                                        listC = k2VarB.C();
                                        if (listC == null || !listC.isEmpty()) {
                                            it = listC.iterator();
                                            while (it.hasNext()) {
                                                if (l60.f.B0(((c84.g6) it.next()).C)) {
                                                }
                                            }
                                        }
                                    } else if (b96.b.B4((c84.cq) it3.next())) {
                                    }
                                    strL = null;
                                    break;
                                }
                            }
                            listC = k2VarB.C();
                            if (listC == null) {
                                it = listC.iterator();
                                while (it.hasNext()) {
                                    if (l60.f.B0(((c84.g6) it.next()).C)) {
                                        strL = null;
                                        break;
                                    }
                                }
                            } else {
                                it = listC.iterator();
                                while (it.hasNext()) {
                                    if (l60.f.B0(((c84.g6) it.next()).C)) {
                                        strL = null;
                                        break;
                                    }
                                }
                            }
                            String strCX = strL != null ? f04.f2.CX(fVar, strL) : null;
                            int i24 = 4087;
                            if (strCX != null) {
                                arrayList4 = new ArrayList(p52.b3.B5(fVar, 10));
                                Iterator<E> it4 = fVar.iterator();
                                while (true) {
                                    cdVar = null;
                                    i24 = 4030;
                                    if (!it4.hasNext()) {
                                        break;
                                    }
                                    arrayList4.add(k4.B38((k4) it4.next()));
                                }
                            } else {
                                strCX = null;
                            }
                            k2VarB = f88.k2.B(k2VarB, strCX, null, cdVar, null, arrayList4, i24);
                            break;
                        }
                    }
                }
            } else {
                k2VarB = f88.k2.B(k2VarB, null, null, cdVar, null, null, 4087);
            }
        }
        f88.k2.b bVarD = k2VarB.D();
        if (bVarD != null) {
            String strB39 = k2VarB.D().B39();
            String str2 = null;
            if (strB39 != null) {
                k32.d5 d5Var = new k32.d5(strB39);
                if (p70.q.H(d5Var.B, "00000000-0000-4000-8000-000000000000")) {
                    d5Var = null;
                }
                if (d5Var != null) {
                    str2 = d5Var.B;
                }
            }
            bVarB38 = f88.k2.b.B38(bVarD, str2);
        }
        return f88.k2.B(k2VarB, null, null, null, bVarB38, null, 4079);
    }

    public static final boolean D(db dbVar) {
        p83.f fVarC5 = dbVar.C5();
        if (fVarC5 != null && fVarC5.isEmpty()) {
            return false;
        }
        Iterator<E> it = fVarC5.iterator();
        while (it.hasNext()) {
            if (f07.bv.B6((f88.hr) it.next())) {
                return true;
            }
        }
        return false;
    }

    public static final String F(db dbVar) {
        String strCJ = dbVar.CJ();
        return strCJ == null ? dbVar.DK() : strCJ;
    }

    public static final kv G(db dbVar) {
        kv kvVarDS = dbVar.DS();
        if (kvVarDS == null || !kvVarDS.J) {
            return null;
        }
        return kvVarDS;
    }

    public static final boolean H(db dbVar) {
        m3 m3Var;
        f88.f1 f1VarM = dbVar.M();
        Set setH = null;
        if (f1VarM != null && (m3Var = f1VarM.B2) != null) {
            setH = m3Var.H();
        }
        Set set = p52.bc_.CF;
        if (setH == null) {
            setH = set;
        }
        f88.dx dxVarBL = dbVar.BL();
        String str = dxVarBL.C;
        LinkedHashSet linkedHashSetD = null;
        if (str != null) {
            k3 k3Var = (k3) d98.fq.H(dxVarBL.B, new k32.d5(str).B);
            if (k3Var != null) {
                linkedHashSetD = c89.cv.D(k3Var.CC);
            }
        }
        if (linkedHashSetD != null) {
            set = linkedHashSetD;
        }
        LinkedHashSet linkedHashSetB8 = p52.bs.B8(setH, set);
        if (linkedHashSetB8.isEmpty()) {
            return false;
        }
        Iterator it = linkedHashSetB8.iterator();
        while (it.hasNext()) {
            if (((c89.cd) it.next()).C()) {
                return true;
            }
        }
        return false;
    }

    public static final ArrayList J(db dbVar) {
        return p52.b2.CZ(dbVar.BN(), dbVar.C5());
    }

    public static final boolean K(db dbVar) {
        List listL = dbVar.L();
        if (listL != null && listL.isEmpty()) {
            return false;
        }
        Iterator it = listL.iterator();
        while (it.hasNext()) {
            if (p70.q.H(((kt) it.next()).KB, lw.CH)) {
                return true;
            }
        }
        return false;
    }

    public static final HashSet L(db dbVar) {
        List listL = dbVar.L();
        HashSet hashSet = new HashSet();
        Iterator it = listL.iterator();
        while (it.hasNext()) {
            ss.B0(((kt) it.next()).CG.B, hashSet);
        }
        return hashSet;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x005a  */
    public static final HashSet M(db dbVar) {
        String str;
        p83.f<f88.hr> fVarC5 = dbVar.C5();
        HashSet hashSet = new HashSet();
        for (f88.hr hrVar : fVarC5) {
            int iB1 = f52.f.B1(hrVar);
            if (iB1 == -1) {
                o80.k.X();
                return null;
            }
            if (iB1 == 0) {
                str = ((f88.hq) hrVar).C;
            } else if (iB1 == 1) {
                str = ((f88.g8) hrVar).B;
            } else if (iB1 == 2) {
                str = null;
            } else if (iB1 == 3) {
                f88.hn hnVar = (f88.hn) hrVar;
                str = hnVar.B;
                if (!hnVar.B4 || hnVar.B2) {
                    str = null;
                }
            } else if (iB1 != 4) {
                f88.gl glVar = (f88.gl) hrVar;
                str = glVar.B;
                if (glVar.G != null || dbVar.J().B()) {
                    str = null;
                }
            } else {
                f88.fm fmVar = (f88.fm) hrVar;
                str = fmVar.JX;
                if (!fmVar.K5 || fmVar.K7) {
                    str = null;
                }
            }
            if (str != null) {
                hashSet.add(str);
            }
        }
        return hashSet;
    }

    public static final LinkedHashSet N(db dbVar) {
        m3 m3Var;
        f88.f0 f0VarC;
        p83.g gVarBQ = dbVar.BQ();
        Iterable iterableCQ = dbVar.CQ();
        if (iterableCQ == null) {
            f88.f1 f1VarM = dbVar.M();
            iterableCQ = null;
            if (f1VarM != null && (m3Var = f1VarM.B2) != null && (f0VarC = m3Var.C()) != null) {
                iterableCQ = f0VarC.B;
            }
            if (iterableCQ == null) {
                iterableCQ = p52.bc_.CF;
            }
        }
        return p52.bs.B8(gVarBQ, iterableCQ);
    }

    public static final boolean P(db dbVar) {
        return dbVar.B2().JZ && dbVar.J().B();
    }

    public static final boolean Q(db dbVar) {
        return (!P(dbVar) || D(dbVar) || dbVar.BB() || dbVar.FD()) ? false : true;
    }

    public static final f88.k2 R(k3 k3Var, String str, boolean z) {
        List list = k3Var.B0;
        List list2 = p52.b9.CF;
        if (list == null) {
            list = list2;
        }
        p83.f fVar = k3Var.Z;
        c84.cd cdVar = k3Var.P;
        f88.k2.b bVar = z ? new f88.k2.b(0, k3Var.C, k3Var.W, k3Var.X) : null;
        k8 k8Var = k3Var.BP;
        if (k3Var.BX) {
            list2 = k3Var.BV;
        }
        return new f88.k2(str, list, fVar, cdVar, bVar, k8Var, list2, k3Var.Q, k3Var.BG, k3Var.V, k3Var.R, k3Var.S);
    }

    public static final Object S(db dbVar, p69.g gVar) {
        j4.l lVarB1 = j4.s.K().B1(null);
        try {
            j4.l lVarN = lVarB1.N();
            try {
                Object objInvoke = gVar.invoke(dbVar);
                j4.l.W(lVarN);
                lVarB1.D();
                return objInvoke;
            } catch (Throwable th) {
                j4.l.W(lVarN);
                throw th;
            }
        } catch (Throwable th2) {
            lVarB1.D();
            throw th2;
        }
    }

    public static final String T(db dbVar, f88.dz dzVar) {
        m3 m3Var;
        p83.l lVarB5;
        String str;
        f88.f1 f1VarM = dbVar.M();
        if (f1VarM == null || (m3Var = f1VarM.B2) == null || (lVarB5 = m3Var.B5()) == null || (str = (String) lVarB5.get(dzVar)) == null || !N(dbVar).contains(dzVar) || dbVar.BQ().contains(dzVar)) {
            return null;
        }
        return str;
    }

    public static final Boolean V(Boolean bool, boolean z) {
        if (bool == null) {
            return null;
        }
        if (bool.booleanValue() || z) {
            return bool;
        }
        return null;
    }
}
