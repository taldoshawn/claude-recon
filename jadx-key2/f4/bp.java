package f4;

import c84.g4;
import com.anthropic.claude.mainactivity.AssistantOverlayActivity;
import d2.fn;
import d44.h9;
import d5.dl;
import d54.ss;
import d68.jv;
import f04.fs;
import f41.l6;
import f44.dp;
import f44.ff;
import f44.fp;
import f44.hc;
import f44.hk;
import f44.k5;
import f44.l0;
import f44.l2;
import f88.ml;
import f88.mm;
import f88.mv;
import h0.jh;
import i97.xr;
import j10.l7;
import j18.b34;
import j78.gk;
import j78.kt;
import j78.kx;
import j78.kz;
import j78.m2;
import j78.m3;
import j81.m5;
import j83.p3;
import j83.xh;
import j84.b48;
import j84.b49;
import j84.bc8;
import j84.np;
import j84.p1;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import k07.dh;

/* JADX INFO: loaded from: classes2.dex */
public final class bp implements p93.q {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;
    public final /* synthetic */ Object CH;
    public final /* synthetic */ Object CJ;
    public final /* synthetic */ Object CK;

    public /* synthetic */ bp(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.CF = b;
        this.CG = obj;
        this.CH = obj2;
        this.CJ = obj3;
        this.CK = obj4;
    }

    public Object B(int i, l7 l7Var) {
        p51.j.F(l7Var.CG);
        if (!l7Var.CH) {
            h9.c6 c6Var = (h9.c6) this.CK;
            Set set = j24.d3.B;
            c6Var.setValue(null);
            xr xrVar = (xr) this.CG;
            if (xrVar != null) {
                xrVar.B();
            }
            jh jhVar = (jh) this.CH;
            String str = (String) this.CJ;
            l7Var.CH = true;
            Object objD = jh.D(jhVar, str, null, null, l7Var, 14);
            p59.b bVar = p59.b.CF;
            if (objD == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0079, code lost:
    
        if (h95.cn.H(r5, r3, new h92.r(r15, (byte) 2)) == r8) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object D(e6.s r14, h92.r r15) {
        /*
            Method dump skipped, instruction units count: 221
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f4.bp.D(e6.s, h92.r):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00ab  */
    public Object F(l2 l2Var, dp dpVar) {
        boolean z;
        boolean z8;
        ff ffVar;
        l2 l2VarB;
        List listM;
        e6.b8 b8Var = (e6.b8) this.CH;
        k5 k5Var = (k5) this.CG;
        Object obj = dpVar.CG;
        try {
            if (!dpVar.CH) {
                p51.j.F(obj);
                k5Var.N.setValue(null);
                boolean zR = k5Var.R(l2Var);
                h9.c6 c6Var = (h9.c6) this.CK;
                h9.b7 b7Var = l0.B;
                hc hcVarP = k5Var.P(l2Var, (hk) c6Var.getValue());
                z8 = false;
                if (hcVarP != null) {
                    if (!zR && ((listM = b8Var.Z().M()) == null || !listM.isEmpty())) {
                        Iterator it = listM.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (((e6.n) it.next()).getIndex() == hcVarP.B) {
                                }
                            }
                        }
                    }
                    int i = hcVarP.B;
                    Integer num = new Integer(hcVarP.C);
                    dpVar.CJ = l2Var;
                    dpVar.CH = true;
                    Object objCW = fp.CW(b8Var, i, num, false, new e81.d(dpVar, (byte) 1));
                    p59.b bVar = p59.b.CF;
                    if (objCW == bVar) {
                        return bVar;
                    }
                }
                l2Var.J(null);
                fn.Q(1, l2Var.N);
                if (((k61.h) this.CJ).BD() && !z8) {
                    String str = l2Var.B;
                    ffVar = new ff(l2Var, (byte) 5);
                    l2VarB = k5Var.B(str);
                    if (l2VarB != null) {
                        k5Var.P.setValue(new p51.k(l2VarB, ffVar));
                    }
                }
                return p51.b2.B;
            }
            l2Var = (l2) dpVar.CJ;
            p51.j.F(obj);
            z = true;
        } catch (CancellationException unused) {
            p90.b9.X(dpVar.getContext());
            z = false;
        }
        z8 = !z;
        l2Var.J(null);
        fn.Q(1, l2Var.N);
        if (((k61.h) this.CJ).BD()) {
            String str2 = l2Var.B;
            ffVar = new ff(l2Var, (byte) 5);
            l2VarB = k5Var.B(str2);
            if (l2VarB != null) {
                k5Var.P.setValue(new p51.k(l2VarB, ffVar));
            }
        }
        return p51.b2.B;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x003e  */
    public Object H(Object obj, h83.c5 c5Var) {
        boolean z;
        Object obj2 = c5Var.CG;
        p59.b bVar = p59.b.CF;
        p51.j.F(obj2);
        if (!c5Var.CH) {
            p93.q qVar = (p93.q) this.CG;
            i14.f fVar = (i14.f) this.CH;
            Integer numC = ((i14.j) obj).C();
            int i = fVar.V;
            if (numC != null && numC.intValue() == i) {
                AssistantOverlayActivity assistantOverlayActivity = (AssistantOverlayActivity) this.CJ;
                int i24 = AssistantOverlayActivity.KS;
                z = ((g56.b9) assistantOverlayActivity.K5.getValue()).B4(((g66.bg) this.CK).D) ? false : true;
            }
            Boolean boolValueOf = Boolean.valueOf(z);
            c5Var.CH = true;
            if (qVar.emit(boolValueOf, c5Var) == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object J(p51.k kVar, m5 m5Var) {
        int i;
        p70.b5 b5Var = (p70.b5) this.CG;
        dl dlVar = (dl) this.CK;
        p51.j.F(m5Var.CH);
        if (!m5Var.CJ) {
            int iIntValue = ((Number) kVar.CF).intValue();
            int iIntValue2 = ((Number) kVar.CG).intValue();
            i = b5Var.CF;
            p70.b5 b5Var2 = (p70.b5) this.CH;
            boolean z = iIntValue != b5Var2.CF;
            b5Var2.CF = iIntValue;
            b5Var.CF = iIntValue2;
            if (z) {
                Integer num = ((bc8) this.CJ).G;
                if (i <= (num != null ? num.intValue() : 0)) {
                    p1 p1Var = new p1((byte) 20);
                    m5Var.CG = i;
                    m5Var.CJ = true;
                    Object objBT = h9.j.B7(m5Var.getContext()).BT(p1Var, m5Var);
                    p59.b bVar = p59.b.CF;
                    if (objBT == bVar) {
                        return bVar;
                    }
                }
            }
            return p51.b2.B;
        }
        i = m5Var.CG;
        h9.cf cfVar = dlVar.H;
        h9.cf cfVar2 = dlVar.B;
        dlVar.Q((cfVar.N() - i) - cfVar2.N());
        b5Var.CF = dlVar.H.N() - cfVar2.N();
        return p51.b2.B;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object K(p51.k kVar, p58.f fVar) {
        p34.m mVar;
        if (fVar instanceof p34.m) {
            mVar = (p34.m) fVar;
            int i = mVar.CH;
            if ((i & Integer.MIN_VALUE) != 0) {
                mVar.CH = i - Integer.MIN_VALUE;
            } else {
                mVar = new p34.m(this, fVar);
            }
        } else {
            mVar = new p34.m(this, fVar);
        }
        Object obj = mVar.CF;
        int i24 = mVar.CH;
        if (i24 == 0) {
            p51.j.F(obj);
            p34.w wVar = (p34.w) kVar.CF;
            float fFloatValue = ((Number) kVar.CG).floatValue();
            p34.b2 b2Var = (p34.b2) this.CG;
            mVar.CH = 1;
            Object objF = b2Var.F(wVar, fFloatValue, mVar);
            p59.b bVar = p59.b.CF;
            if (objF == bVar) {
                return bVar;
            }
        } else {
            if (i24 != 1) {
                p99.d.Q("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            p51.j.F(obj);
        }
        p34.p.D((h9.c6) this.CH, (p34.h) this.CJ, (p69.g) this.CK);
        return p51.b2.B;
    }

    public Object L(p51.q qVar, jv jvVar) {
        long jLongValue;
        p93.q qVar2;
        Iterator it;
        p70.b7 b7Var = (p70.b7) this.CH;
        l6 l6Var = (l6) this.CG;
        p51.j.F(jvVar.CH);
        if (!jvVar.CJ) {
            Map map = (Map) qVar.CF;
            jLongValue = ((Number) qVar.CG).longValue();
            Map map2 = (Map) qVar.CH;
            l6Var.CN.setValue(map);
            l6Var.JX.setValue(map2);
            ArrayList arrayListB6 = p52.b3.B6(map.values());
            ArrayList arrayList = new ArrayList();
            int size = arrayListB6.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayListB6.get(i);
                i++;
                fs fsVar = ((mv) obj).JZ;
                mm mmVar = fsVar instanceof mm ? (mm) fsVar : null;
                List list = mmVar != null ? mmVar.N : null;
                if (list == null) {
                    list = p52.b9.CF;
                }
                p52.b7.BB(arrayList, list);
            }
            HashSet hashSet = (HashSet) this.CJ;
            ArrayList arrayList2 = new ArrayList();
            int size2 = arrayList.size();
            int i24 = 0;
            while (i24 < size2) {
                Object obj2 = arrayList.get(i24);
                i24++;
                ml mlVar = (ml) obj2;
                if (hashSet.add(mlVar.JX) && mlVar.K0 == 2) {
                    arrayList2.add(obj2);
                }
            }
            Long l = (Long) b7Var.CF;
            if (l != null && jLongValue == l.longValue()) {
                qVar2 = (p93.q) this.CK;
                it = arrayList2.iterator();
            }
            b7Var.CF = new Long(jLongValue);
            return p51.b2.B;
        }
        jLongValue = jvVar.CG;
        it = (Iterator) jvVar.CL;
        qVar2 = (p93.q) jvVar.CK;
        while (it.hasNext()) {
            ml mlVar2 = (ml) it.next();
            String str = mlVar2.JZ;
            String str2 = mlVar2.K4;
            if (str2.length() == 0) {
                str2 = null;
            }
            f44.k kVar = new f44.k(str, str2);
            jvVar.CK = qVar2;
            jvVar.CL = it;
            jvVar.CG = jLongValue;
            jvVar.CJ = true;
            Object objEmit = qVar2.emit(kVar, jvVar);
            p59.b bVar = p59.b.CF;
            if (objEmit == bVar) {
                return bVar;
            }
        }
        b7Var.CF = new Long(jLongValue);
        return p51.b2.B;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0058  */
    /* JADX WARN: Code duplicated, block: B:24:0x008a  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b8  */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0079, code lost:
    
        if (h9.j.B7(r15.getContext()).BT(r4, r15) != r14) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00da, code lost:
    
        if (d3.h.N(r0, r1, r2, false, r4, r15, 4) == r14) goto L37;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0079 -> B:19:0x007b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object M(p51.q r14, h11.cb r15) {
        /*
            Method dump skipped, instruction units count: 227
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f4.bp.M(p51.q, h11.cb):java.lang.Object");
    }

    public Object N(p51.q qVar, dh dhVar) {
        k50.k kVarK;
        k50.l lVar = (k50.l) this.CH;
        h9.cf cfVar = lVar.P;
        Object objBX = dhVar.CG;
        p51.j.F(objBX);
        if (!dhVar.CH) {
            Object obj = qVar.CF;
            String str = (String) qVar.CG;
            int iIntValue = ((Number) qVar.CH).intValue();
            p58.k kVar = (p58.k) this.CG;
            h9 h9Var = new h9((p70.b7) this.CJ, obj, (p69.g) this.CK, str, iIntValue);
            dhVar.CH = true;
            objBX = p90.b9.BX(kVar, h9Var, dhVar);
            p59.b bVar = p59.b.CF;
            if (objBX == bVar) {
                return bVar;
            }
        }
        k50.j jVar = (k50.j) objBX;
        if (lVar.isOpen()) {
            if (lVar.B && (kVarK = lVar.K()) != null && (!p70.q.H(lVar.M().B(kVarK), jVar.B(kVarK)))) {
                cfVar.P(cfVar.N() + 1);
            }
            lVar.Q.setValue(jVar);
        }
        return p51.b2.B;
    }

    /* JADX WARN: Code duplicated, block: B:168:0x0330  */
    @Override // p93.q
    public final Object emit(Object obj, p58.f fVar) {
        f61.t tVar;
        f61.t tVar2;
        byte b = this.CF;
        Object obj2 = this.CK;
        Object obj3 = this.CJ;
        Object obj4 = this.CH;
        Object obj5 = this.CG;
        p51.b2 b2Var = p51.b2.B;
        byte b44 = 12;
        switch (b) {
            case 0:
                g8.cq cqVar = (g8.cq) obj3;
                cf cfVar = (cf) obj5;
                if (((Boolean) obj).booleanValue() && cfVar.D()) {
                    c6.B4((n9.b5) obj4, cfVar, cqVar.X(), (n9.n) obj2, cqVar.C);
                } else {
                    c6.N(cfVar);
                }
                return b2Var;
            case 1:
                return L((p51.q) obj, new jv(this, fVar, (byte) 4));
            case 2:
                return F((l2) obj, new dp(this, fVar, (byte) 1));
            case 3:
                f61.b2 b2Var2 = (f61.b2) obj;
                f61.x xVar = (f61.x) obj5;
                String str = (String) obj4;
                boolean z = b2Var2.K1;
                boolean z8 = b2Var2.K5;
                if (z && (tVar2 = (f61.t) ss.B9(str, (Map) xVar.K.get())) != null) {
                    tVar2.P();
                }
                boolean z10 = b2Var2.K2;
                c72.c2 btVar = c72.c1.CH;
                if (z10 && (tVar = (f61.t) ss.B9(str, (Map) xVar.K.get())) != null) {
                    xVar.D(tVar, btVar);
                }
                if (z8) {
                    xVar.K(str);
                }
                e92.d5 d5Var = (e92.d5) obj3;
                int i = b2Var2.K3;
                String str2 = b2Var2.K4;
                if (z8) {
                    d5Var.D = true;
                }
                if (d5Var.D) {
                    btVar = new c72.bt("user_stop");
                }
                int iOrdinal = b2Var2.JX.ordinal();
                c72.c2 bvVar = null;
                if (iOrdinal != 0) {
                    if (iOrdinal == 1 || iOrdinal == 2) {
                        d5Var.C = true;
                        if (b2Var2.K6) {
                            bvVar = btVar;
                        }
                    } else if (iOrdinal == 4) {
                        f60.d6 d6Var = b2Var2.K0;
                        if (d6Var == null || d6Var.CG) {
                            if (!d5Var.D) {
                                btVar = null;
                            }
                            d5Var.C = false;
                            d5Var.F = i;
                            bvVar = btVar;
                        } else {
                            bvVar = f61.r.D(d6Var.CF);
                        }
                    }
                } else if (b2Var2.JZ && (d5Var.C || i > d5Var.F || (!p70.q.H(str2, "error") && g4.D(str2)))) {
                    if (!p70.q.H(str2, "error") || d5Var.D) {
                        bvVar = btVar;
                    } else {
                        bvVar = new c72.bv(12, "server_error", false, (String) null);
                    }
                }
                if (bvVar != null) {
                    ((f61.q) obj2).S(str, bvVar);
                }
                return b2Var;
            case 4:
                ((Number) obj).intValue();
                e6.b8 b8Var = (e6.b8) obj5;
                int iN = ((h9.cf) b8Var.G.C).N() / 12;
                int iN2 = (((h9.cf) b8Var.G.C).N() % 12) + 1;
                h4.t tVar3 = (h4.t) obj3;
                int i24 = ((p76.n) obj2).CF + iN;
                tVar3.getClass();
                ((p69.g) obj4).invoke(new Long(tVar3.D(LocalDate.of(i24, iN2, 1)).G));
                return b2Var;
            case 5:
                return M((p51.q) obj, new h11.cb(this, fVar));
            case 6:
                return H(obj, new h83.c5(this, fVar, (byte) 16));
            case 7:
                return D((e6.s) obj, new h92.r(this, fVar, (byte) 1));
            case 8:
                m3 m3Var = (m3) obj3;
                if (((Boolean) obj).booleanValue()) {
                    h9.cj cjVar = ((i44.p) obj5).B;
                    boolean z11 = ((i44.n) cjVar.getValue()) == i44.n.CG;
                    if (z11) {
                        cjVar.setValue(null);
                    }
                    if (z11) {
                        ((gk) obj4).P0();
                        kz kzVarRH = m3Var.RH();
                        f80.d dVar = m3Var.MJ;
                        if (kzVarRH != null) {
                            if (!((k61.cc) obj2).BD()) {
                                boolean z12 = kzVarRH instanceof kx;
                                p3 p3Var = p3.CH;
                                if (z12 && ((kx) kzVarRH).B == null) {
                                    ((b34) dVar.CG).N(p3Var);
                                } else if (kzVarRH instanceof kt) {
                                    ((b34) dVar.CH).N(p3Var);
                                } else {
                                    ((b34) dVar.CF).N(p3Var);
                                }
                            }
                            m3Var.PP();
                        }
                    }
                }
                return b2Var;
            case 9:
                return B(((Number) obj).intValue(), new l7(this, fVar, (byte) 23));
            case 10:
                if (!((Boolean) obj).booleanValue()) {
                    ((j59.bm) obj5).B();
                } else if (((j59.b4) obj4).L && !((Boolean) ((p69.b) obj3).invoke()).booleanValue()) {
                    ((p69.g) obj2).invoke(new g59.m("the file picker opened over a recording"));
                }
                return b2Var;
            case 11:
                p51.q qVar = (p51.q) obj;
                p70.b2 b2Var3 = (p70.b2) obj2;
                p70.b2 b2Var4 = (p70.b2) obj3;
                p70.b2 b2Var5 = (p70.b2) obj5;
                m3 m3Var2 = (m3) obj4;
                boolean zBooleanValue = ((Boolean) qVar.CF).booleanValue();
                boolean zBooleanValue2 = ((Boolean) qVar.CG).booleanValue();
                boolean zBooleanValue3 = ((Boolean) qVar.CH).booleanValue();
                if (zBooleanValue3 && !b2Var5.CF) {
                    m3Var2.SV = true;
                }
                b2Var5.CF = zBooleanValue3;
                if (b2Var4.CF && !zBooleanValue) {
                    m3Var2.QX.F.invoke();
                    m3Var2.N6.B8();
                }
                if (zBooleanValue2 && !b2Var3.CF) {
                    h39.b0 b0Var = m3Var2.K5;
                    if (b0Var != null) {
                        b0Var.BB();
                    }
                    m3Var2.WH(true);
                }
                b2Var4.CF = zBooleanValue;
                b2Var3.CF = zBooleanValue2;
                return b2Var;
            case 12:
                Set set = (Set) obj;
                HashMap map = (HashMap) obj4;
                Map map2 = (Map) obj5;
                Set setKeySet = map2.keySet();
                HashSet hashSet = new HashSet();
                xh xhVar = (xh) obj3;
                for (Object obj6 : setKeySet) {
                    String str3 = (String) obj6;
                    if (set.contains(str3) && !xhVar.B.containsKey(str3)) {
                        hashSet.add(obj6);
                    }
                }
                Set setKeySet2 = map.keySet();
                setKeySet2.getClass();
                ArrayList arrayList = new ArrayList();
                for (Object obj7 : setKeySet2) {
                    if (!hashSet.contains((String) obj7)) {
                        arrayList.add(obj7);
                    }
                }
                int size = arrayList.size();
                int i39 = 0;
                while (i39 < size) {
                    Object obj8 = arrayList.get(i39);
                    i39++;
                    p90.c7 c7Var = (p90.c7) map.remove((String) obj8);
                    if (c7Var != null) {
                        c7Var.J(null);
                    }
                }
                Iterator it = hashSet.iterator();
                it.getClass();
                while (it.hasNext()) {
                    Object next = it.next();
                    next.getClass();
                    String str4 = (String) next;
                    p90.b8 b8Var2 = (p90.b8) obj2;
                    if (map.get(str4) == null) {
                        map.put(str4, p90.b9.BF(b8Var2, null, 0, new m2(xhVar, str4, map2, b44), 3));
                    }
                }
                return b2Var;
            case 13:
                return J((p51.k) obj, new m5(this, fVar, (byte) 1));
            case 14:
                if (((Boolean) obj).booleanValue()) {
                    b49 b49Var = (b49) obj5;
                    boolean zBD = ((k61.cc) obj4).BD();
                    int iB = ((l4.c) obj3).B();
                    np npVar = np.ForAScreenReadersCursor;
                    np npVar2 = null;
                    if (iB == 2) {
                        if (!zBD) {
                            npVar2 = np.ForTheKeyboard;
                        }
                    } else if (zBD) {
                        npVar2 = npVar;
                    }
                    p69.b bVar = (p69.b) obj2;
                    if (b49Var.D() == b48.CH) {
                        b49Var.G(null);
                        if (npVar2 == npVar && b49Var.H) {
                            bVar.invoke();
                        }
                        if (npVar2 == npVar && !b49Var.H) {
                            b49Var.K.setValue(npVar2);
                            b49Var.G.D(k51.c1.CG);
                        }
                    }
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                return N((p51.q) obj, new dh(this, fVar, (byte) 13));
            default:
                return K((p51.k) obj, fVar);
        }
    }
}
