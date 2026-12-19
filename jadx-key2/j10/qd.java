package j10;

import i97.xd;
import j18.cb9;
import j18.cc0;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class qd {
    public final i99.cj B;
    public final d65.p B0;
    public final i82.c1 B1;
    public final xd B2;
    public final hl B3;
    public final dn B4;
    public final q00.d B5 = new q00.d();
    public final AtomicReference B6 = new AtomicReference(p52.bc_.CF);
    public final p93.d1 B7 = p93.v.D(null);
    public final AtomicReference B8 = new AtomicReference(p52.bb.CF);
    public final p93.d1 B9 = p93.v.D(new qc(p52.b9.CF));
    public final p93.cl BB = p93.v.C(0, 1, 2, 1);
    public final AtomicReference C;
    public final AtomicReference D;
    public final AtomicReference F;
    public final AtomicReference G;
    public final AtomicReference H;
    public final AtomicReference J;
    public final AtomicReference K;
    public final xd L;
    public final h95.bc_ M;
    public final i97.c8 N;
    public final gn P;
    public final p92.k Q;
    public final p92.k R;
    public final p92.k S;
    public final p92.k T;
    public final f34.g V;
    public final d55.hc W;
    public final p93.cf X;
    public final p93.d1 Z;

    public qd(i99.cj cjVar, AtomicReference atomicReference, AtomicReference atomicReference2, AtomicReference atomicReference3, AtomicReference atomicReference4, AtomicReference atomicReference5, AtomicReference atomicReference6, AtomicReference atomicReference7, xd xdVar, h95.bc_ bc_Var, i97.c8 c8Var, gn gnVar, p92.k kVar, p92.k kVar2, p92.k kVar3, p92.k kVar4, f34.g gVar, d55.hc hcVar, p93.cf cfVar, p93.d1 d1Var, d65.p pVar, i82.c1 c1Var, xd xdVar2, hl hlVar, dn dnVar) {
        this.B = cjVar;
        this.C = atomicReference;
        this.D = atomicReference2;
        this.F = atomicReference3;
        this.G = atomicReference4;
        this.H = atomicReference5;
        this.J = atomicReference6;
        this.K = atomicReference7;
        this.L = xdVar;
        this.M = bc_Var;
        this.N = c8Var;
        this.P = gnVar;
        this.Q = kVar;
        this.R = kVar2;
        this.S = kVar3;
        this.T = kVar4;
        this.V = gVar;
        this.W = hcVar;
        this.X = cfVar;
        this.Z = d1Var;
        this.B0 = pVar;
        this.B1 = c1Var;
        this.B2 = xdVar2;
        this.B3 = hlVar;
        this.B4 = dnVar;
    }

    public final js B() {
        return (js) this.B.invoke();
    }

    public final q00.d C() {
        return this.B5;
    }

    public final void D(List list) {
        this.B9.R(null, new qc(i94.cs.BD(list)));
        this.BB.C(p51.b2.B);
    }

    public final Object F(ArrayList arrayList, l7 l7Var) {
        p51.j.F(l7Var.CG);
        if (!l7Var.CH) {
            l7Var.CH = true;
            Object objG = G(arrayList, new i82.z(this, l7Var, (byte) 15));
            p59.b bVar = p59.b.CF;
            if (objG == bVar) {
                return bVar;
            }
        }
        AtomicReference atomicReference = this.D;
        p52.bc_ bc_Var = p52.bc_.CF;
        atomicReference.set(bc_Var);
        this.F.set(bc_Var);
        this.G.set(bc_Var);
        AtomicReference atomicReference2 = this.H;
        p52.bb bbVar = p52.bb.CF;
        atomicReference2.set(bbVar);
        this.M.B.set(bbVar);
        return p51.b2.B;
    }

    public final Object G(List list, i82.z zVar) {
        h34.gf gfVarB7;
        Iterator it;
        p51.j.F(zVar.CG);
        if (!zVar.CH) {
            Map map = (Map) this.H.get();
            if (!map.isEmpty()) {
                gfVarB7 = m.B7(list);
                it = map.entrySet().iterator();
            }
            return p51.b2.B;
        }
        it = (Iterator) zVar.CK;
        gfVarB7 = (h34.gf) zVar.CJ;
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            if (((HashSet) gfVarB7.C).contains(str) || ((HashSet) gfVarB7.D).contains(str2)) {
                zVar.CJ = gfVarB7;
                zVar.CK = it;
                zVar.CH = true;
                Object objInvoke = this.B1.invoke(str, zVar);
                p59.b bVar = p59.b.CF;
                if (objInvoke == bVar) {
                    return bVar;
                }
            }
        }
        return p51.b2.B;
    }

    public final Object H(cc0 cc0Var, String str, f67.x xVar) {
        cc0.b bVar;
        Iterator it;
        String str2;
        ArrayList arrayList;
        p51.b2 b2Var = p51.b2.B;
        Object obj = xVar.CG;
        p59.b bVar2 = p59.b.CF;
        p51.j.F(obj);
        if (!xVar.CH) {
            cc0.b bVar3 = cc0Var.D;
            if (bVar3 == null || (str2 = bVar3.B) == null || !((Set) this.B6.get()).contains(str2)) {
                cc0Var = null;
            }
            if (cc0Var != null && (bVar = cc0Var.D) != null) {
                HashSet hashSetBB = m.BB(bVar.H);
                if (!hashSetBB.isEmpty()) {
                    this.L.invoke(hashSetBB);
                }
                it = bVar.H.iterator();
            }
            return b2Var;
        }
        it = (Iterator) xVar.CL;
        bVar = (cc0.b) xVar.CK;
        str = (String) xVar.CJ;
        while (it.hasNext()) {
            cb9 cb9Var = (cb9) it.next();
            cb9 cb9Var2 = new cb9(cb9Var.B, cb9Var.C, cb9Var.D, cb9Var.F, cb9Var.G, 32);
            dz dzVarB3 = m.B3(cb9Var);
            if (p70.q.H(dzVarB3 != null ? dzVarB3.B : null, "can_use_tool")) {
                if (j18.c1.B.H(cb9Var.C)) {
                    continue;
                } else {
                    d65.p pVar = this.B0;
                    k32.f5 f5Var = new k32.f5(str);
                    xVar.CJ = str;
                    xVar.CK = bVar;
                    xVar.CL = it;
                    xVar.CH = true;
                    if (pVar.invoke(cb9Var2, f5Var, xVar) == bVar2) {
                        return bVar2;
                    }
                }
            }
        }
        List list = bVar.J;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list) {
            if (!j18.c1.B.H(((cb9) obj2).C)) {
                arrayList2.add(obj2);
            }
        }
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj3 = arrayList2.get(i);
            i++;
            this.B3.C((cb9) obj3, true);
        }
        if (this.B4.B) {
            p79.v vVar = j18.nk.B;
            q14.n nVar = bVar.K;
            ArrayList arrayList3 = null;
            if (nVar != null) {
                if (nVar instanceof q14.b1) {
                    nVar = null;
                }
                if (nVar != null) {
                    boolean z = nVar instanceof q14.f;
                    c92.j jVar = z ? c92.j.CJ : c92.j.CK;
                    q14.f fVar = z ? (q14.f) nVar : null;
                    if (fVar == null) {
                        arrayList = null;
                        break;
                    }
                    ArrayList arrayList4 = new ArrayList(p52.b3.B5(fVar, 10));
                    Iterator it2 = fVar.CF.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            arrayList = new ArrayList();
                            int size2 = arrayList4.size();
                            int i24 = 0;
                            while (i24 < size2) {
                                Object obj4 = arrayList4.get(i24);
                                i24++;
                                q14.b4 b4Var = (q14.b4) obj4;
                                String strCF = i93.c4.CF(b4Var, "request_id");
                                if (strCF != null) {
                                    Object obj5 = b4Var.get("request");
                                    q14.b4 b4Var2 = obj5 instanceof q14.b4 ? (q14.b4) obj5 : null;
                                    if (b4Var2 != null) {
                                        j18.nh nhVarF = j18.nk.F(new cb9("control_request", strCF, b4Var2, null, null, 56));
                                        if (nhVarF != null) {
                                            arrayList.add(nhVarF);
                                        }
                                    }
                                }
                            }
                            break;
                        }
                        q14.n nVar2 = (q14.n) it2.next();
                        q14.b4 b4Var3 = nVar2 instanceof q14.b4 ? (q14.b4) nVar2 : null;
                        if (b4Var3 != null) {
                            arrayList4.add(b4Var3);
                        }
                        arrayList = null;
                        break;
                    }
                    if (arrayList == null) {
                        c92.h hVar = c92.k.B;
                        c92.k.B(jVar, "SdkControlResponseEvent.Response.pending_elicitation_requests", null);
                    } else {
                        arrayList3 = arrayList;
                    }
                }
            }
            if (arrayList3 != null) {
                ArrayList arrayList5 = new ArrayList();
                int size3 = arrayList3.size();
                int i39 = 0;
                while (i39 < size3) {
                    Object obj6 = arrayList3.get(i39);
                    i39++;
                    if (!j18.c1.B.H(((j18.nh) obj6).B)) {
                        arrayList5.add(obj6);
                    }
                }
                dn dnVar = this.B4;
                if (dnVar.B) {
                    Set set = dnVar.F;
                    Set setKeySet = dnVar.D.keySet();
                    setKeySet.getClass();
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    int size4 = arrayList5.size();
                    int i100 = 0;
                    while (i100 < size4) {
                        Object obj7 = arrayList5.get(i100);
                        i100++;
                        linkedHashSet.add(((j18.nh) obj7).B);
                    }
                    dnVar.F = p52.bs.B8(set, p52.bs.B6(setKeySet, linkedHashSet));
                    dnVar.D.keySet().removeAll(dnVar.F);
                    ArrayList arrayList6 = new ArrayList();
                    int size5 = arrayList5.size();
                    int i101 = 0;
                    while (i101 < size5) {
                        Object obj8 = arrayList5.get(i101);
                        i101++;
                        if (!dnVar.F.contains(((j18.nh) obj8).B)) {
                            arrayList6.add(obj8);
                        }
                    }
                    int size6 = arrayList6.size();
                    int i102 = 0;
                    while (i102 < size6) {
                        Object obj9 = arrayList6.get(i102);
                        i102++;
                        j18.nh nhVar = (j18.nh) obj9;
                        LinkedHashMap linkedHashMap = dnVar.D;
                        String str3 = nhVar.B;
                        if (linkedHashMap.get(str3) == null) {
                            linkedHashMap.put(str3, nhVar);
                        }
                    }
                    dnVar.D();
                }
            }
        }
        return b2Var;
    }
}
