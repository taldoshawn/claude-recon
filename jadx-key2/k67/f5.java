package k67;

import j83.xc;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class f5 {
    public k61.h B0;
    public Boolean G;
    public Object J;
    public j82.fw K;
    public k63.cl L;
    public boolean M;
    public k2.f N;
    public boolean P;
    public k61.d6 Q;
    public bf T;
    public Object V;
    public boolean W;
    public boolean X;
    public e0.fl Z;
    public final h9.cf B = new h9.cf(0);
    public final k57.b C = new k57.b(3, false);
    public final HashMap D = new HashMap();
    public final HashSet F = new HashSet();
    public boolean H = true;
    public final h9.cj R = h9.j.BH(null);
    public final k61.cp S = new k61.cp();

    public final List B(List list, p69.g gVar) {
        this.B.N();
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.C.CG;
        return linkedHashMap != null ? f6.D(list, gVar, linkedHashMap, false) : list;
    }

    public final Object C(Object obj, long j, xc xcVar) {
        p51.j.F(xcVar.CJ);
        if (xcVar.CH) {
            obj = xcVar.CG;
        } else {
            k61.h hVar = this.B0;
            if (hVar != null && hVar.F()) {
                xcVar.CG = obj;
                xcVar.CH = true;
                Object objW = p90.b9.W(j, xcVar);
                p59.b bVar = p59.b.CF;
                if (objW == bVar) {
                    return bVar;
                }
            }
        }
        k61.h hVar2 = this.B0;
        if (hVar2 != null) {
            K(hVar2);
        }
        boolean z = false;
        if (p70.q.H(this.J, obj) && !this.P) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public final void D(f2 f2Var) {
        Object obj = f2Var.K3;
        HashMap map = this.D;
        if (map.get(obj) != f2Var) {
            return;
        }
        map.remove(obj);
        if (p70.q.H(this.V, obj)) {
            this.V = null;
        }
        if (p70.q.H(this.J, obj)) {
            this.J = null;
        }
        F();
    }

    public final void F() {
        if (this.J == null && this.K == null && this.T == null) {
            if (!this.W || (this.V == null && this.L == null)) {
                boolean z = this.X;
                k57.b bVar = this.C;
                if ((!z || ((LinkedHashMap) bVar.CG) == null) && ((LinkedHashMap) bVar.CG) != null) {
                    h9.cf cfVar = this.B;
                    cfVar.P(cfVar.N() + 1);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006f A[Catch: all -> 0x0012, TryCatch #0 {all -> 0x0012, blocks: (B:5:0x000e, B:14:0x0034, B:16:0x0046, B:17:0x004a, B:19:0x0050, B:21:0x005a, B:24:0x0065, B:26:0x006f, B:28:0x0076, B:30:0x0083, B:10:0x0018), top: B:42:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x0076 A[Catch: all -> 0x0012, TryCatch #0 {all -> 0x0012, blocks: (B:5:0x000e, B:14:0x0034, B:16:0x0046, B:17:0x004a, B:19:0x0050, B:21:0x005a, B:24:0x0065, B:26:0x006f, B:28:0x0076, B:30:0x0083, B:10:0x0018), top: B:42:0x0008 }] */
    public final Object G(k63.cl clVar, xc xcVar) {
        ArrayList arrayList;
        int size;
        int i;
        f2 f2Var;
        HashMap map = this.D;
        Object obj = xcVar.CG;
        try {
            if (xcVar.CH) {
                clVar = (k63.cl) xcVar.CJ;
                p51.j.F(obj);
            } else {
                p51.j.F(obj);
                k63.ct ctVar = new k63.ct((byte) 18);
                xcVar.CJ = clVar;
                xcVar.CH = true;
                Object objBT = h9.j.B7(xcVar.getContext()).BT(ctVar, xcVar);
                p59.b bVar = p59.b.CF;
                if (objBT == bVar) {
                    return bVar;
                }
            }
            Collection collectionValues = map.values();
            collectionValues.getClass();
            Collection collection = collectionValues;
            if (!collection.isEmpty()) {
                Iterator it = collection.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        arrayList = (ArrayList) clVar.CH;
                        if (!arrayList.isEmpty()) {
                            size = arrayList.size();
                            i = 0;
                            while (i < size) {
                                Object obj2 = arrayList.get(i);
                                i++;
                                f2Var = (f2) map.get(obj2);
                                if (f2Var == null && j78.bx.CJ(f2Var)) {
                                    break;
                                }
                            }
                        }
                    } else {
                        f2 f2Var2 = (f2) it.next();
                        if (!f2Var2.K5 || p70.q.H(f2Var2.K3, clVar.CG)) {
                        }
                    }
                }
            } else {
                arrayList = (ArrayList) clVar.CH;
                if (!arrayList.isEmpty()) {
                    size = arrayList.size();
                    i = 0;
                    while (i < size) {
                        Object obj3 = arrayList.get(i);
                        i++;
                        f2Var = (f2) map.get(obj3);
                        if (f2Var == null) {
                        }
                    }
                }
            }
            if (this.L == clVar) {
                this.L = null;
            }
            F();
            return p51.b2.B;
        } catch (Throwable th) {
            if (this.L == clVar) {
                this.L = null;
            }
            F();
            throw th;
        }
    }

    public final j6.w H(Object obj) {
        f1 f1Var = new f1(obj, this);
        return obj.equals(this.R.getValue()) ? k61.cn.B(f1Var, this.S) : f1Var;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:112:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:122:0x01a7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x0114 A[Catch: all -> 0x0035, TryCatch #0 {all -> 0x0035, blocks: (B:8:0x0030, B:79:0x0131, B:83:0x015d, B:85:0x0161, B:87:0x0165, B:89:0x0171, B:91:0x0177, B:71:0x010e, B:73:0x0114, B:75:0x0120, B:77:0x012a, B:93:0x017f, B:95:0x0185, B:99:0x018e, B:13:0x0044, B:47:0x00d1, B:54:0x00e0, B:61:0x00f0, B:63:0x00f6, B:70:0x0106, B:16:0x0055, B:38:0x00b5, B:45:0x00c3, B:19:0x0065, B:29:0x008c, B:36:0x009e, B:27:0x007e), top: B:120:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:77:0x012a A[Catch: all -> 0x0035, TryCatch #0 {all -> 0x0035, blocks: (B:8:0x0030, B:79:0x0131, B:83:0x015d, B:85:0x0161, B:87:0x0165, B:89:0x0171, B:91:0x0177, B:71:0x010e, B:73:0x0114, B:75:0x0120, B:77:0x012a, B:93:0x017f, B:95:0x0185, B:99:0x018e, B:13:0x0044, B:47:0x00d1, B:54:0x00e0, B:61:0x00f0, B:63:0x00f6, B:70:0x0106, B:16:0x0055, B:38:0x00b5, B:45:0x00c3, B:19:0x0065, B:29:0x008c, B:36:0x009e, B:27:0x007e), top: B:120:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:79:0x0131 A[Catch: all -> 0x0035, TRY_LEAVE, TryCatch #0 {all -> 0x0035, blocks: (B:8:0x0030, B:79:0x0131, B:83:0x015d, B:85:0x0161, B:87:0x0165, B:89:0x0171, B:91:0x0177, B:71:0x010e, B:73:0x0114, B:75:0x0120, B:77:0x012a, B:93:0x017f, B:95:0x0185, B:99:0x018e, B:13:0x0044, B:47:0x00d1, B:54:0x00e0, B:61:0x00f0, B:63:0x00f6, B:70:0x0106, B:16:0x0055, B:38:0x00b5, B:45:0x00c3, B:19:0x0065, B:29:0x008c, B:36:0x009e, B:27:0x007e), top: B:120:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:83:0x015d A[Catch: all -> 0x0035, PHI: r3 r5 r6 r7 r13 r14
      0x015d: PHI (r3v7 ??) = (r3v6 ??), (r3v8 ??) binds: [B:76:0x0128, B:78:0x012f] A[DONT_GENERATE, DONT_INLINE]
      0x015d: PHI (r5v4 k61.cm) = (r5v3 k61.cm), (r5v5 k61.cm) binds: [B:76:0x0128, B:78:0x012f] A[DONT_GENERATE, DONT_INLINE]
      0x015d: PHI (r6v2 java.util.Iterator) = (r6v1 java.util.Iterator), (r6v3 java.util.Iterator) binds: [B:76:0x0128, B:78:0x012f] A[DONT_GENERATE, DONT_INLINE]
      0x015d: PHI (r7v2 java.lang.Object) = (r7v1 java.lang.Object), (r7v3 java.lang.Object) binds: [B:76:0x0128, B:78:0x012f] A[DONT_GENERATE, DONT_INLINE]
      0x015d: PHI (r13v5 k61.cc) = (r13v4 k61.cc), (r13v6 k61.cc) binds: [B:76:0x0128, B:78:0x012f] A[DONT_GENERATE, DONT_INLINE]
      0x015d: PHI (r14v5 p69.b) = (r14v4 p69.b), (r14v6 p69.b) binds: [B:76:0x0128, B:78:0x012f] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #0 {all -> 0x0035, blocks: (B:8:0x0030, B:79:0x0131, B:83:0x015d, B:85:0x0161, B:87:0x0165, B:89:0x0171, B:91:0x0177, B:71:0x010e, B:73:0x0114, B:75:0x0120, B:77:0x012a, B:93:0x017f, B:95:0x0185, B:99:0x018e, B:13:0x0044, B:47:0x00d1, B:54:0x00e0, B:61:0x00f0, B:63:0x00f6, B:70:0x0106, B:16:0x0055, B:38:0x00b5, B:45:0x00c3, B:19:0x0065, B:29:0x008c, B:36:0x009e, B:27:0x007e), top: B:120:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:85:0x0161 A[Catch: all -> 0x0035, TryCatch #0 {all -> 0x0035, blocks: (B:8:0x0030, B:79:0x0131, B:83:0x015d, B:85:0x0161, B:87:0x0165, B:89:0x0171, B:91:0x0177, B:71:0x010e, B:73:0x0114, B:75:0x0120, B:77:0x012a, B:93:0x017f, B:95:0x0185, B:99:0x018e, B:13:0x0044, B:47:0x00d1, B:54:0x00e0, B:61:0x00f0, B:63:0x00f6, B:70:0x0106, B:16:0x0055, B:38:0x00b5, B:45:0x00c3, B:19:0x0065, B:29:0x008c, B:36:0x009e, B:27:0x007e), top: B:120:0x000e }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [byte] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v5, types: [j82.fw] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:76:0x0128 -> B:83:0x015d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:77:0x012a -> B:78:0x012f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:80:0x0157 -> B:82:0x015a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:122:0x01a7
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object J(k61.h r13, k59.gj r14, d98.ck6 r15) {
        /*
            Method dump skipped, instruction units count: 443
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: k67.f5.J(k61.h, k59.gj, d98.ck6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0056  */
    /* JADX WARN: Code duplicated, block: B:76:0x0174  */
    public final k2.f K(k61.cc ccVar) {
        HashSet hashSet;
        boolean z;
        Object next;
        e0.fl flVar = this.Z;
        if (flVar == null) {
            hashSet = null;
        } else if (flVar instanceof e6.b8) {
            List listM = ((e6.b8) flVar).Z().M();
            hashSet = new HashSet();
            Iterator it = listM.iterator();
            while (it.hasNext()) {
                hashSet.add(((e6.n) it.next()).getKey());
            }
        } else if (flVar instanceof e7.b9) {
            List list = ((e7.b9) flVar).W().T;
            hashSet = new HashSet();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                hashSet.add(((e7.w) it2.next()).C);
            }
        } else {
            hashSet = null;
        }
        Collection collectionValues = this.D.values();
        collectionValues.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            Object obj2 = ((f2) obj).K3;
            if (hashSet == null || hashSet.contains(obj2)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj3 = arrayList.get(i);
            i++;
            f2 f2Var = (f2) obj3;
            f2Var.getClass();
            k2.f fVarB = f6.B(f2Var);
            p51.k kVar = fVarB != null ? new p51.k(f2Var.K3, fVarB) : null;
            if (kVar != null) {
                arrayList2.add(kVar);
            }
        }
        if (!arrayList2.isEmpty()) {
            int size2 = arrayList2.size();
            int i24 = 0;
            while (i24 < size2) {
                Object obj4 = arrayList2.get(i24);
                i24++;
                if (!((k2.f) ((p51.k) obj4).CG).R()) {
                    e0.fl flVar2 = this.Z;
                    if (flVar2 == null || !flVar2.G()) {
                        k2.f fVarBF = ccVar.BF();
                        if (fVarBF == null) {
                            if (!this.M) {
                                this.P = false;
                            }
                            this.M = true;
                            return null;
                        }
                        ArrayList arrayList3 = new ArrayList();
                        int size3 = arrayList2.size();
                        int i39 = 0;
                        while (i39 < size3) {
                            Object obj5 = arrayList2.get(i39);
                            i39++;
                            if (f6.C(fVarBF, (k2.f) ((p51.k) obj5).CG)) {
                                arrayList3.add(obj5);
                            }
                        }
                        Iterator it3 = arrayList3.iterator();
                        Object next2 = null;
                        if (it3.hasNext()) {
                            next2 = it3.next();
                            if (it3.hasNext()) {
                                k2.f fVar = (k2.f) ((p51.k) next2).CG;
                                float f = (fVar.F - fVar.C) * (fVar.D - fVar.B);
                                do {
                                    Object next3 = it3.next();
                                    k2.f fVar2 = (k2.f) ((p51.k) next3).CG;
                                    float f22 = (fVar2.D - fVar2.B) * (fVar2.F - fVar2.C);
                                    if (Float.compare(f, f22) > 0) {
                                        next2 = next3;
                                        f = f22;
                                    }
                                } while (it3.hasNext());
                            }
                        }
                        p51.k kVar2 = (p51.k) next2;
                        Object obj6 = kVar2 != null ? kVar2.CF : null;
                        if (obj6 == null && this.J != null) {
                            k2.f fVar3 = this.N;
                            z = fVar3 != null ? fVar3.equals(fVarBF) : this.M;
                        }
                        this.M = false;
                        k2.f fVar4 = fVarBF;
                        if (!z) {
                            fVar4 = null;
                        }
                        this.N = fVar4;
                        if (!z) {
                            this.J = obj6;
                            bf bfVar = null;
                            if (obj6 == null) {
                                Iterator it4 = this.F.iterator();
                                while (true) {
                                    next = null;
                                    if (!it4.hasNext()) {
                                        break;
                                    }
                                    next = it4.next();
                                    bf bfVar2 = (bf) next;
                                    Object obj7 = bfVar2.K3;
                                    if (hashSet == null || hashSet.contains(obj7)) {
                                        k2.f fVarB2 = f6.B(bfVar2);
                                        if (fVarB2 != null && f6.C(fVarBF, fVarB2)) {
                                            break;
                                        }
                                    }
                                }
                                bfVar = (bf) next;
                            }
                            this.T = bfVar;
                            F();
                            if (this.J == null && this.T == null) {
                                return fVarBF;
                            }
                        }
                    }
                    return null;
                }
            }
        }
        this.J = null;
        this.K = null;
        this.T = null;
        F();
        return null;
    }

    public final j6.w L(Object obj) {
        return new bd(obj, this);
    }
}
