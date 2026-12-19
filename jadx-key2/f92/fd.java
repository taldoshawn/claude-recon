package f92;

import com.anthropic.claude.api.errors.ClaudeApiError$InvalidRequestError;
import com.anthropic.claude.api.errors.ClaudeApiError$OtherApiError;
import d54.ss;
import f88.k3;
import f88.kh;
import f88.kj;
import f88.ks;
import f88.kt;
import f88.kw;
import f88.lt;
import f88.m0;
import f88.td;
import f88.tf;
import f88.tg;
import f88.v5;
import f88.vb;
import f88.vd;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public final class fd extends q {
    public List CH;
    public List CJ;
    public Set CK;
    public final HashMap CL;
    public final ArrayList CM;
    public final HashSet CN;
    public Set CP;
    public final HashSet JX;
    public final HashSet JZ;
    public int K0;

    public fd(cj cjVar) {
        super(cjVar);
        p52.b9 b9Var = p52.b9.CF;
        this.CH = b9Var;
        this.CJ = b9Var;
        p52.bc_ bc_Var = p52.bc_.CF;
        this.CK = bc_Var;
        this.CL = new HashMap();
        this.CM = new ArrayList();
        this.CN = new HashSet();
        this.CP = bc_Var;
        this.JX = new HashSet();
        this.JZ = new HashSet();
        this.K0 = 1;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x01da  */
    /* JADX WARN: Code duplicated, block: B:163:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:217:0x0411  */
    @Override // f92.q
    public final void B() {
        boolean zG;
        boolean z;
        f60.dq dqVarF;
        boolean z8;
        Object next;
        Long l;
        String strC;
        com.anthropic.claude.api.errors.b bVar;
        cj cjVar = (cj) this.CF;
        gf gfVar = (gf) this.CG;
        g04.f fVar = gfVar.B;
        boolean zIsEmpty = this.CH.isEmpty();
        ArrayList arrayList = this.CM;
        if (zIsEmpty && this.CJ.isEmpty() && this.CP.isEmpty() && arrayList.isEmpty()) {
            return;
        }
        B2();
        f88.dx dxVarC1 = fVar.C1();
        if (dxVarC1 != null) {
            List list = dxVarC1.F;
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                kt ktVarB0 = B0(((k32.d5) obj).B);
                if (ktVarB0 != null) {
                    arrayList2.add(ktVarB0);
                }
            }
            int size2 = arrayList2.size();
            int i24 = 0;
            while (i24 < size2) {
                Object obj2 = arrayList2.get(i24);
                i24++;
                kt ktVar = (kt) obj2;
                m0 m0Var = ktVar.KB;
                lt ltVar = m0Var instanceof lt ? (lt) m0Var : null;
                if (ltVar == null) {
                    f89.p.D0(gfVar, ktVar, cjVar.K());
                } else {
                    kj kjVar = ltVar.B;
                    f88.ct ctVar = kjVar instanceof f88.ct ? (f88.ct) kjVar : null;
                    String strD = null;
                    if (ctVar != null && (bVar = ctVar.B) != null) {
                        strD = bVar.D();
                    }
                    if (!p70.q.H(strD, "conversation_membership_ended") && (strC = ktVar.C()) != null) {
                        f89.p.B3(gfVar, strC);
                    }
                }
            }
            arrayList.clear();
            List list2 = this.CJ;
            ArrayList arrayList3 = new ArrayList();
            for (Object obj3 : list2) {
                bd bdVar = (bd) obj3;
                boolean z10 = bdVar.G;
                String str = bdVar.B;
                if (!z10 && W(str) == null && !ss.B8(str, this.CK) && !d98.fq.B4(dxVarC1.B, str)) {
                    arrayList3.add(obj3);
                }
            }
            int size3 = arrayList3.size();
            int i39 = 0;
            while (i39 < size3) {
                Object obj4 = arrayList3.get(i39);
                i39++;
                bd bdVar2 = (bd) obj4;
                kt ktVarB1 = B0(bdVar2.B);
                if (ktVarB1 != null) {
                    if (ktVarB1.K0) {
                        f89.p.BM(gfVar, ktVarB1.CG.B);
                    } else {
                        f89.p.B4(gfVar, bdVar2.B, cjVar.K());
                    }
                }
            }
            ArrayList arrayList4 = new ArrayList();
            Iterator it = this.CH.iterator();
            while (true) {
                String str2 = null;
                if (!it.hasNext()) {
                    break;
                }
                bd bdVar3 = (bd) it.next();
                String str3 = bdVar3.B;
                String strB38 = bdVar3.F;
                Boolean bool = bdVar3.J;
                boolean z11 = bdVar3.H;
                boolean z12 = bdVar3.G;
                br brVar = bdVar3.C;
                kt ktVarB2 = B0(str3);
                if (ktVarB2 != null) {
                    boolean z13 = ktVarB2.K0;
                    k3 k3Var = ktVarB2.CG;
                    HashSet hashSet = this.CN;
                    if (z12) {
                        f89.p.BL(gfVar, k3Var.B);
                        m0 m0Var2 = ktVarB2.KB;
                        boolean z14 = m0Var2 instanceof lt;
                        lt ltVar2 = z14 ? (lt) m0Var2 : null;
                        kj kjVar2 = ltVar2 != null ? ltVar2.B : null;
                        if (z14) {
                            zG = ktVarB2.G();
                        } else if (z13) {
                            zG = true;
                        } else {
                            if (!ss.B7(str3, hashSet) && ((Number) gfVar.G.getValue()).intValue() == 0) {
                                List list3 = this.CJ;
                                if (list3 == null || !list3.isEmpty()) {
                                    Iterator it2 = list3.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            bd bdVar4 = (bd) it2.next();
                                            if (!bdVar4.B.equals(str3) || !bdVar4.G) {
                                            }
                                        }
                                    }
                                }
                                zG = true;
                            }
                            zG = false;
                        }
                        if (z14 && !bdVar3.L && !ss.B7(str3, hashSet) && p70.q.H(bool, Boolean.valueOf(!b0.c.B5(new td(kjVar2, 30))))) {
                            f88.ct ctVar2 = kjVar2 instanceof f88.ct ? (f88.ct) kjVar2 : null;
                            z = (ctVar2 != null ? ctVar2.B : null) instanceof ClaudeApiError$InvalidRequestError ? false : true;
                        }
                        if (zG || z) {
                            if (strB38 == null) {
                                vd vdVarD = v5.D(kjVar2);
                                vb vbVar = vdVarD instanceof vb ? (vb) vdVarD : null;
                                strB38 = null;
                                if (vbVar != null) {
                                    strB38 = vbVar.B38();
                                }
                            }
                            ClaudeApiError$OtherApiError claudeApiError$OtherApiErrorH = strB38 != null ? f70.bw.H(strB38, bool, null, 12) : null;
                            f60.d4 d4Var = new f60.d4(ktVarB2.D(), (com.anthropic.claude.api.errors.b) claudeApiError$OtherApiErrorH, claudeApiError$OtherApiErrorH != null ? new f88.ct(claudeApiError$OtherApiErrorH, bdVar3.K, 10) : new f88.cq(new IllegalStateException("the server lists the message as not sent"), bdVar3.J, null, null, 12), (f60.d6) null, false, true, false, false, 434);
                            f07.bv.B0(gfVar, d4Var, cjVar.K(), k3Var.B);
                            if (zG && (dqVarF = f60.gz.F(gfVar, d4Var)) != null) {
                                cjVar.C(dqVarF);
                            }
                        }
                    } else {
                        String str4 = k3Var.B;
                        h4 h4VarBT = gfVar.BT();
                        if (h4VarBT == null || h4VarBT.F) {
                            h4VarBT = null;
                        }
                        hashSet.remove(new k32.d5(str3));
                        f89.p.BL(gfVar, str4);
                        f89.p.BN(gfVar, str4);
                        if (!ktVarB2.K9 && !z13) {
                            String strC3 = gfVar.C3();
                            if (strC3 != null) {
                                k32.d5 d5Var = new k32.d5(strC3);
                                if (h4VarBT == null) {
                                    d5Var = null;
                                }
                                if (d5Var != null) {
                                    str2 = d5Var.B;
                                }
                            }
                            if (str2 == null) {
                                if (bdVar3.M) {
                                    if ((h4VarBT != null ? h4VarBT.B : null) != f60.dd.CH) {
                                        f89.p.BT(gfVar, str4, cjVar.K());
                                    }
                                }
                            } else if (str2.equals(str3) || str2.equals(brVar.B.B)) {
                                f89.p.BT(gfVar, str4, cjVar.K());
                            }
                        }
                        String str5 = bdVar3.F;
                        Integer num = bdVar3.D;
                        boolean z15 = bdVar3.H;
                        if (h4VarBT != null) {
                            z8 = h4VarBT.B.B() ? false : true;
                        }
                        f89.p.BQ(gfVar, str4, str5, num, z15, z8, true);
                    }
                } else if (!ss.B7(str3, this.JX)) {
                    if (z11 && ss.B7(str3, this.JZ)) {
                        if (this.CL.containsKey(new k32.d5(str3))) {
                        }
                    }
                    if (!z12 || !this.CP.contains(str3)) {
                        Iterator it3 = list.iterator();
                        do {
                            next = null;
                            if (!it3.hasNext()) {
                                break;
                            } else {
                                next = it3.next();
                            }
                        } while (!p70.q.H(((k3) next).B, brVar.B.B));
                        k3 k3Var2 = (k3) next;
                        if (k3Var2 == null || !this.CJ.contains(bdVar3)) {
                            fVar.G.Q(brVar.B());
                        }
                        tg tdVar = z12 ? new td(new kh(bool, strB38, z11), 22) : new tf(52, bdVar3.D, strB38, z11);
                        k3 k3Var3 = brVar.B;
                        if (k3Var2 == null || (l = k3Var2.K) == null) {
                            l = k3Var3.K;
                        }
                        arrayList4.add(k3.B(k3Var3, null, null, null, 0, false, null, l, false, null, null, null, null, null, null, tdVar, null, null, false, null, false, null, false, false, null, false, false, null, null, null, null, null, -33554561, Integer.MAX_VALUE));
                    }
                }
            }
            this.CJ = this.CH;
            Set setF3 = gfVar.F3();
            HashSet hashSet2 = new HashSet();
            for (Object obj5 : setF3) {
                if (W(((k32.d5) obj5).B) != null) {
                    hashSet2.add(obj5);
                }
            }
            gfVar.M.setValue(hashSet2);
            if (arrayList4.equals(list)) {
                return;
            }
            f88.dx dxVarB = f88.dx.B(dxVarC1, null, null, null, arrayList4, 7);
            gfVar.CB(dxVarB);
            f88.f7 f7Var = fVar.G;
            HashSet hashSet3 = new HashSet();
            Iterator it4 = list.iterator();
            while (it4.hasNext()) {
                k32.d5 d5Var2 = new k32.d5(((k3) it4.next()).B);
                String str6 = d5Var2.B;
                if (d98.fq.B4(dxVarB.B, str6)) {
                    d5Var2 = null;
                } else if (!arrayList4.isEmpty()) {
                    int size4 = arrayList4.size();
                    int i100 = 0;
                    while (true) {
                        if (i100 < size4) {
                            Object obj6 = arrayList4.get(i100);
                            i100++;
                            if (p70.q.H(((k3) obj6).B, str6)) {
                            }
                        } else if (B0(str6) != null) {
                        }
                        d5Var2 = null;
                    }
                } else if (B0(str6) != null) {
                    d5Var2 = null;
                }
                String str7 = d5Var2 != null ? d5Var2.B : null;
                k32.d5 d5Var3 = str7 != null ? new k32.d5(str7) : null;
                if (d5Var3 != null) {
                    hashSet3.add(d5Var3);
                }
            }
            f7Var.J(hashSet3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final kt B0(String str) {
        Object objPrevious;
        p83.j jVarC9 = ((gf) this.CG).B.C9();
        ListIterator listIterator = jVarC9.listIterator(((p52.b) jVarC9).B());
        while (true) {
            objPrevious = null;
            if (!listIterator.hasPrevious()) {
                break;
            }
            objPrevious = listIterator.previous();
            kw kwVar = (kw) objPrevious;
            if (kwVar instanceof kt) {
                kt ktVar = (kt) kwVar;
                m0 m0Var = ktVar.KB;
                m0Var.getClass();
                if (m0Var instanceof ks) {
                    continue;
                } else {
                    String strC = ktVar.C();
                    if (strC != null ? strC.equals(str) : false) {
                        break;
                    }
                }
            }
        }
        return (kt) objPrevious;
    }

    public final void B1(String str) {
        ss.B0(str, this.JZ);
        cj cjVar = (cj) this.CF;
        bm bmVar = new bm();
        bmVar.M(13);
        bmVar.H(str);
        f88.g6.H(12, 0L, bmVar.L(), cjVar);
    }

    public final void B2() {
        HashSet hashSet;
        HashSet hashSet2;
        bd bdVarW;
        List list = this.CH;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            hashSet = this.JX;
            hashSet2 = this.JZ;
            if (!zHasNext) {
                break;
            }
            Object next = it.next();
            String str = ((bd) next).B;
            if (!ss.B7(str, hashSet2) && (this.CP.contains(str) || ss.B7(str, hashSet))) {
                arrayList.add(next);
            }
        }
        if (!(arrayList.isEmpty() && this.CP.isEmpty()) && Z()) {
            Set set = this.CP;
            HashSet hashSet3 = new HashSet();
            for (Object obj : set) {
                String str2 = (String) obj;
                if (ss.B7(str2, hashSet2) || ((bdVarW = W(str2)) != null && bdVarW.G && bdVarW.H)) {
                    hashSet3.add(obj);
                }
            }
            this.CP = hashSet3;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj2 = arrayList.get(i);
                i++;
                bd bdVar = (bd) obj2;
                String str3 = bdVar.B;
                if ((hashSet.remove(new k32.d5(str3)) && bdVar.H) || this.CP.contains(str3)) {
                    B1(str3);
                }
            }
        }
    }

    public final Object T(String str, f44.dp dpVar) throws Throwable {
        p90.bp bpVarBM;
        cj cjVar = (cj) this.CF;
        Object objV = dpVar.CG;
        if (dpVar.CH) {
            bpVarBM = (p90.bp) dpVar.CJ;
            try {
                p51.j.F(objV);
            } catch (Throwable th) {
                th = th;
                bpVarBM.B();
                throw th;
            }
        } else {
            p51.j.F(objV);
            p90.b0 b0VarC = p90.b9.C();
            bpVarBM = p90.b9.B5(cjVar.P.CF).BM(new d70.c0(b0VarC, (byte) 4));
            cjVar.L(new c9(this, str, b0VarC, (byte) 9));
            try {
                dpVar.CJ = bpVarBM;
                dpVar.CH = true;
                objV = b0VarC.V(dpVar);
                p59.b bVar = p59.b.CF;
                if (objV == bVar) {
                    return bVar;
                }
            } catch (Throwable th2) {
                th = th2;
                bpVarBM.B();
                throw th;
            }
        }
        f60.dj djVar = (f60.dj) objV;
        bpVarBM.B();
        return djVar;
    }

    public final void V(String str) {
        bd bdVarW = W(str);
        if (bdVarW == null) {
            ss.B0(str, this.JX);
        } else if (bdVarW.H) {
            this.CP = p52.bs.B9(this.CP, bdVarW.B);
        }
    }

    public final bd W(String str) {
        Object next;
        bd bdVar;
        Iterator it = this.CH.iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            }
            next = it.next();
            bdVar = (bd) next;
            if (bdVar.B.equals(str)) {
                break;
            }
        } while (!p70.q.H(bdVar.C.B.B, str));
        return (bd) next;
    }

    public final boolean Z() {
        cj cjVar = (cj) this.CF;
        Long lBV = ((gf) this.CG).BV();
        if (lBV == null) {
            return false;
        }
        long jLongValue = lBV.longValue();
        cjVar.M(new s(0L, 59, m.B));
        int i = this.K0;
        if (i != 3) {
            return i == 2 && cjVar.K().F - jLongValue >= 5000;
        }
        return true;
    }
}
