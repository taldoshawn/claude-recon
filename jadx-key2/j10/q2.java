package j10;

import com.anthropic.claude.networking.http.ServerSentEventOutOfMemoryException;
import com.anthropic.claude.networking.http.ServerSentEventTooLargeException;
import com.anthropic.claude.sessions.api.SessionEventsTooLarge;
import com.anthropic.claude.sessions.api.SessionSseClosedException;
import i97.vk;
import j18.bm3;
import j18.cb8;
import j18.cb9;
import j18.cc0;
import j18.cc3;
import j18.cd2;
import j18.cf6;
import j18.d89;
import j18.d92;
import j18.d93;
import j18.dc4;
import j18.dm2;
import j18.x3;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class q2 {
    public final p92.b0 B;
    public String B0;
    public boolean B1;
    public boolean B2;
    public boolean B3;
    public boolean B4;
    public boolean B5;
    public long B6;
    public long B7;
    public int B8;
    public boolean B9;
    public int BB;
    public boolean BC;
    public p90.cx BD;
    public boolean BF;
    public boolean BG;
    public final mm BH;
    public final /* synthetic */ q5 BJ;
    public final b14.k C;
    public final qd D;
    public final String F;
    public final boolean G;
    public g3 H;
    public boolean J;
    public ft K;
    public boolean L;
    public boolean M;
    public int N;
    public boolean P;
    public Throwable Q;
    public long R;
    public m6 S;
    public final ArrayList T;
    public final LinkedHashSet V;
    public final LinkedHashSet W;
    public final LinkedHashSet X;
    public long Z;

    public q2(q5 q5Var, p92.b0 b0Var, b14.k kVar, qd qdVar) {
        this.BJ = q5Var;
        this.B = b0Var;
        this.C = kVar;
        this.D = qdVar;
        String str = (String) kVar.CH;
        this.F = str;
        this.G = kVar.CF;
        g3 g3Var = (g3) kVar.CJ;
        kVar.CJ = null;
        this.H = g3Var;
        ft ftVar = (ft) kVar.CK;
        kVar.CK = null;
        this.K = ftVar;
        ArrayList arrayList = new ArrayList();
        this.T = arrayList;
        this.V = new LinkedHashSet();
        this.W = new LinkedHashSet();
        this.X = new LinkedHashSet();
        this.BB = 500;
        this.BF = true;
        this.BH = new mm(str, q5Var.H, q5Var.F, qdVar, arrayList, new q1(this, (byte) 1), new px(this, (byte) 0), new px(this, (byte) 1), new px(this, (byte) 2), new px(this, (byte) 3));
    }

    public static final boolean B4(List list) {
        if (list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (!i93.p.C8((cc3) it.next()).isEmpty()) {
                return true;
            }
        }
        return false;
    }

    public static final boolean Q(p70.b2 b2Var, p70.b7 b7Var, q5 q5Var) {
        if (b2Var.CF) {
            return false;
        }
        b2Var.CF = true;
        long j = ((w) b7Var.CF).C;
        q5Var.Q.invoke();
        long jLongValue = (((Number) q5Var.N.invoke()).longValue() - (((Number) q5Var.P.invoke()).longValue() / 4)) / 3;
        if (jLongValue < 0) {
            jLongValue = 0;
        }
        b7Var.CF = new w(jLongValue <= 33554432 ? jLongValue : 33554432L, jLongValue);
        return jLongValue >= j + 8388608;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0175 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:104:0x0167 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x010c  */
    /* JADX WARN: Code duplicated, block: B:51:0x0116  */
    /* JADX WARN: Code duplicated, block: B:54:0x0120  */
    /* JADX WARN: Code duplicated, block: B:57:0x0132  */
    /* JADX WARN: Code duplicated, block: B:62:0x0150 A[LOOP:1: B:61:0x014e->B:62:0x0150, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:66:0x016d  */
    /* JADX WARN: Code duplicated, block: B:71:0x0189 A[LOOP:3: B:70:0x0187->B:71:0x0189, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:75:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:85:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:96:0x013a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x012c A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00f1, code lost:
    
        if (r4.B(null, r15) != r6) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x01b5, code lost:
    
        if (((p92.z) r8).CK.N(r5, r15) == r6) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01cf, code lost:
    
        if (((p92.z) r8).CK.N(r13, r15) != r6) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x01fd, code lost:
    
        if (B8(r9, r15) == r6) goto L87;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [boolean, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4, types: [boolean, java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:73:0x01b5 -> B:77:0x01d1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:76:0x01cf -> B:77:0x01d1). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object B(j10.pv r13, boolean r14, d54.f0 r15) {
        /*
            Method dump skipped, instruction units count: 520
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j10.q2.B(j10.pv, boolean, d54.f0):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0070  */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00b3, code lost:
    
        if (B1(r3, new j10.q0(r9, r10, (byte) 5)) == r4) goto L42;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object B0(j10.q0 r10) {
        /*
            r9 = this;
            java.lang.Object r3 = r10.CG
            p51.j.F(r3)
            byte r0 = r10.CJ
            p59.b r4 = p59.b.CF
            r2 = 1
            r6 = 2
            r7 = 100
            if (r0 == 0) goto L15
            if (r0 == r2) goto L28
            if (r0 == r6) goto L89
            goto Lb6
        L15:
            i97.l1 r0 = new i97.l1
            j10.q5 r1 = r9.BJ
            r3 = 26
            r0.<init>(r1, r9, r3)
            r10.CJ = r2
            r1 = 5000(0x1388, double:2.4703E-320)
            java.lang.Object r3 = p90.b9.C1(r1, r0, r10)
            if (r3 == r4) goto Lb5
        L28:
            d27.g r3 = (d27.g) r3
            boolean r0 = r3 instanceof d27.f
            if (r0 == 0) goto L31
            d27.f r3 = (d27.f) r3
            goto L32
        L31:
            r3 = 0
        L32:
            if (r3 == 0) goto L70
            java.lang.Object r0 = r3.CG
            j18.zb r0 = (j18.zb) r0
            if (r0 == 0) goto L70
            java.util.List r0 = r0.B
            if (r0 == 0) goto L70
            java.util.Iterator r5 = r0.iterator()
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L70
            java.lang.Object r0 = r5.next()
            j18.lq r0 = (j18.lq) r0
            long r0 = r0.C
            java.lang.Long r3 = new java.lang.Long
            r3.<init>(r0)
        L55:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L71
            java.lang.Object r0 = r5.next()
            j18.lq r0 = (j18.lq) r0
            long r0 = r0.C
            java.lang.Long r2 = new java.lang.Long
            r2.<init>(r0)
            int r0 = r3.compareTo(r2)
            if (r0 >= 0) goto L55
            r3 = r2
            goto L55
        L70:
            r3 = 0
        L71:
            if (r3 == 0) goto Lbc
            long r0 = r3.longValue()
            long r2 = r9.Z
            long r0 = r0 - r2
            int r0 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r0 <= 0) goto Lbc
            r10.CJ = r6
            j10.pp r0 = j10.pp.CG
            r1 = 0
            java.lang.Object r3 = r9.M(r0, r1, r1, r10)
            if (r3 == r4) goto Lb5
        L89:
            j10.pv r3 = (j10.pv) r3
            d27.d r0 = r3.G
            if (r0 != 0) goto Lb9
            java.util.List r0 = r3.B
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto Lb9
            java.lang.Long r0 = r3.C
            if (r0 == 0) goto Lb9
            long r0 = r0.longValue()
            long r5 = r9.Z
            long r0 = r0 - r5
            int r0 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r0 <= 0) goto Lb9
            r0 = 3
            r10.CJ = r0
            j10.q0 r0 = new j10.q0
            r1 = 5
            r0.<init>(r9, r10, r1)
            java.lang.Object r0 = r9.B1(r3, r0)
            if (r0 != r4) goto Lb6
        Lb5:
            return r4
        Lb6:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            return r0
        Lb9:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            return r0
        Lbc:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: j10.q2.B0(j10.q0):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0033, code lost:
    
        if (r0.G(r1, new i82.z(r0, r12, 15)) == r3) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object B1(j10.pv r11, j10.q0 r12) {
        /*
            Method dump skipped, instruction units count: 333
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j10.q2.B1(j10.pv, j10.q0):java.lang.Object");
    }

    public final Object B2(vk vkVar) {
        String strB;
        cc0.b bVar;
        Object obj = vkVar.CG;
        p59.b bVar2 = p59.b.CF;
        p51.j.F(obj);
        Iterator it = vkVar.CH ? (Iterator) vkVar.CJ : m.K(this.T, this.V).iterator();
        while (it.hasNext()) {
            cb9 cb9Var = (cb9) it.next();
            d65.p pVar = this.D.B0;
            k32.f5 f5Var = new k32.f5(this.F);
            vkVar.CJ = it;
            vkVar.CH = true;
            if (pVar.invoke(cb9Var, f5Var, vkVar) == bVar2) {
                return bVar2;
            }
        }
        ArrayList arrayList = this.T;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            if (!this.W.contains((cc3) obj2)) {
                arrayList2.add(obj2);
            }
        }
        hl hlVar = this.D.B3;
        LinkedHashSet linkedHashSet = this.V;
        LinkedHashSet linkedHashSet2 = hlVar.F;
        if (hlVar.B) {
            p52.b7.BB(linkedHashSet2, (HashSet) m.B7(arrayList2).F);
            p52.bn bnVarK = m.K(arrayList2, linkedHashSet);
            ArrayList arrayList3 = new ArrayList();
            Iterator it2 = bnVarK.iterator();
            while (true) {
                p52.bm bmVar = (p52.bm) it2;
                if (!bmVar.CG.hasPrevious()) {
                    break;
                }
                bm3 bm3VarB = hlVar.B((cb9) bmVar.CG.previous(), true);
                if (bm3VarB != null) {
                    arrayList3.add(bm3VarB);
                }
            }
            HashSet hashSet = new HashSet();
            ArrayList arrayList4 = new ArrayList();
            int size2 = arrayList3.size();
            int i24 = 0;
            while (i24 < size2) {
                Object obj3 = arrayList3.get(i24);
                i24++;
                if (hashSet.add(((bm3) obj3).B)) {
                    arrayList4.add(obj3);
                }
            }
            List listBV = p52.b2.BV(arrayList4, 1);
            ArrayList arrayList5 = new ArrayList(p52.b3.B5(listBV, 10));
            Iterator it3 = listBV.iterator();
            while (it3.hasNext()) {
                arrayList5.add(((bm3) it3.next()).B);
            }
            p52.b7.BB(linkedHashSet2, arrayList5);
            bm3 bm3Var = (bm3) p52.b2.CF(arrayList4);
            hlVar.D = bm3Var;
            hlVar.C.invoke(bm3Var);
        }
        dn dnVar = this.D.B4;
        if (dnVar.B) {
            Set set = dnVar.F;
            ArrayList arrayList6 = new ArrayList();
            int size3 = arrayList2.size();
            int i39 = 0;
            while (i39 < size3) {
                Object obj4 = arrayList2.get(i39);
                i39++;
                cc3 cc3Var = (cc3) obj4;
                cb8 cb8Var = cc3Var instanceof cb8 ? (cb8) cc3Var : null;
                if (cb8Var == null || (strB = cb8Var.C) == null) {
                    cc0 cc0Var = cc3Var instanceof cc0 ? (cc0) cc3Var : null;
                    strB = null;
                    if (cc0Var != null && (bVar = cc0Var.D) != null) {
                        strB = dp.B(bVar);
                    }
                }
                if (strB != null) {
                    arrayList6.add(strB);
                }
            }
            dnVar.F = p52.bs.B8(set, arrayList6);
            dnVar.D.keySet().removeAll(dnVar.F);
            dnVar.D();
        }
        return p51.b2.B;
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0111  */
    public final Object B3(g3 g3Var, vk vkVar) {
        String str;
        Object objC = vkVar.CG;
        p51.j.F(objC);
        if (!vkVar.CH) {
            if (!B4(g3Var.C)) {
                int i = g3Var.N ? 400 : 800;
                q5 q5Var = this.BJ;
                int i24 = ((j11.bk) q5Var.G).D() ? 400 : 200;
                long j = g3Var.D;
                fq fqVarX = X(false);
                vkVar.CJ = g3Var;
                vkVar.CH = true;
                objC = q5Var.C(this.F, j, fqVarX, i, i24, new q3(q5Var, vkVar));
                p59.b bVar = p59.b.CF;
                if (objC == bVar) {
                    return bVar;
                }
            }
            return null;
        }
        g3Var = (g3) vkVar.CJ;
        List list = (List) objC;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                p52.b7.BB(arrayList, ((pn) it.next()).B);
            }
            List listBX = p52.b2.BX(arrayList);
            if (!B4(listBX) && (!g3Var.N || !i94.cs.BF(g3Var, listBX))) {
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    p51.k kVar = ((pn) it2.next()).G;
                    if (kVar != null) {
                        arrayList2.add(kVar);
                    }
                }
                Iterator it3 = arrayList2.iterator();
                Object next = null;
                if (it3.hasNext()) {
                    next = it3.next();
                    if (it3.hasNext()) {
                        long jLongValue = ((Number) ((p51.k) next).CF).longValue();
                        do {
                            Object next2 = it3.next();
                            long jLongValue2 = ((Number) ((p51.k) next2).CF).longValue();
                            if (jLongValue < jLongValue2) {
                                next = next2;
                                jLongValue = jLongValue2;
                            }
                        } while (it3.hasNext());
                    }
                }
                p51.k kVar2 = (p51.k) next;
                ArrayList arrayListCZ = p52.b2.CZ(g3Var.C, listBX);
                Long l = new Long(Math.max(g3Var.D, kVar2 != null ? ((Number) kVar2.CF).longValue() : 0L));
                if (l.longValue() <= 0) {
                    l = null;
                }
                if (kVar2 == null || (str = (String) kVar2.CG) == null) {
                    str = g3Var.M;
                } else {
                    if (p79.x.D1(str)) {
                        str = null;
                    }
                    if (str == null) {
                        str = g3Var.M;
                    }
                }
                String str2 = g3Var.J;
                pt psVar = str2 != null ? new ps(str2) : pq.CH;
                Set set = g3Var.F;
                ArrayList arrayList3 = new ArrayList();
                Iterator it4 = list.iterator();
                while (it4.hasNext()) {
                    p52.b7.BB(arrayList3, ((pn) it4.next()).C);
                }
                LinkedHashSet linkedHashSetB8 = p52.bs.B8(set, arrayList3);
                LinkedHashSet linkedHashSet = g3Var.H;
                ArrayList arrayList4 = new ArrayList();
                Iterator it5 = list.iterator();
                while (it5.hasNext()) {
                    p52.b7.BB(arrayList4, ((pn) it5.next()).D);
                }
                LinkedHashSet linkedHashSetB9 = p52.bs.B8(linkedHashSet, arrayList4);
                Set set2 = g3Var.G;
                ArrayList arrayList5 = new ArrayList();
                Iterator it6 = list.iterator();
                while (it6.hasNext()) {
                    p52.b7.BB(arrayList5, ((pn) it6.next()).F);
                }
                return new pv(arrayListCZ, l, str, psVar, null, linkedHashSetB8, linkedHashSetB9, p52.bs.B8(set2, arrayList5), false, g3Var.K, g3Var.L);
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005b  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:45:0x00da  */
    /* JADX WARN: Code duplicated, block: B:46:0x00df  */
    /* JADX WARN: Code duplicated, block: B:53:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:56:0x012c A[PHI: r0 r4 r7 r9
      0x012c: PHI (r0v16 j10.q2) = (r0v32 j10.q2), (r0v40 j10.q2) binds: [B:55:0x012a, B:9:0x0017] A[DONT_GENERATE, DONT_INLINE]
      0x012c: PHI (r4v3 java.lang.Object) = (r4v8 java.lang.Object), (r4v0 java.lang.Object) binds: [B:55:0x012a, B:9:0x0017] A[DONT_GENERATE, DONT_INLINE]
      0x012c: PHI (r7v1 long) = (r7v3 long), (r7v5 long) binds: [B:55:0x012a, B:9:0x0017] A[DONT_GENERATE, DONT_INLINE]
      0x012c: PHI (r9v1 int) = (r9v3 int), (r9v5 int) binds: [B:55:0x012a, B:9:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:58:0x0130  */
    /* JADX WARN: Code duplicated, block: B:60:0x013a  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x007b, code lost:
    
        if (r4 != r10) goto L26;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:59:0x0138 -> B:23:0x005b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:61:0x0150 -> B:23:0x005b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object B5(e38.cz r15) {
        /*
            Method dump skipped, instruction units count: 351
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j10.q2.B5(e38.cz):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0081  */
    /* JADX WARN: Code duplicated, block: B:17:0x0085 A[PHI: r13 r14
      0x0085: PHI (r13v4 p92.p) = (r13v1 p92.p), (r13v6 p92.p) binds: [B:16:0x0083, B:9:0x003e] A[DONT_GENERATE, DONT_INLINE]
      0x0085: PHI (r14v4 p92.p) = (r14v1 p92.p), (r14v6 p92.p) binds: [B:16:0x0083, B:9:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:19:0x0089  */
    /* JADX WARN: Code duplicated, block: B:23:0x00a4 A[PHI: r13 r14
      0x00a4: PHI (r13v8 p92.p) = (r13v32 p92.p), (r13v33 p92.p) binds: [B:18:0x0087, B:22:0x00a2] A[DONT_GENERATE, DONT_INLINE]
      0x00a4: PHI (r14v8 p92.p) = (r14v32 p92.p), (r14v33 p92.p) binds: [B:18:0x0087, B:22:0x00a2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:26:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c9 A[PHI: r7 r13 r14
      0x00c9: PHI (r7v3 int) = (r7v0 int), (r7v4 int) binds: [B:25:0x00a7, B:29:0x00c4] A[DONT_GENERATE, DONT_INLINE]
      0x00c9: PHI (r13v12 p92.p) = (r13v28 p92.p), (r13v29 p92.p) binds: [B:25:0x00a7, B:29:0x00c4] A[DONT_GENERATE, DONT_INLINE]
      0x00c9: PHI (r14v12 p92.p) = (r14v28 p92.p), (r14v29 p92.p) binds: [B:25:0x00a7, B:29:0x00c4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:34:0x00de A[PHI: r7 r13 r14
      0x00de: PHI (r7v6 int) = (r7v3 int), (r7v7 int) binds: [B:33:0x00dc, B:6:0x001d] A[DONT_GENERATE, DONT_INLINE]
      0x00de: PHI (r13v16 p92.p) = (r13v24 p92.p), (r13v25 p92.p) binds: [B:33:0x00dc, B:6:0x001d] A[DONT_GENERATE, DONT_INLINE]
      0x00de: PHI (r14v16 p92.p) = (r14v24 p92.p), (r14v25 p92.p) binds: [B:33:0x00dc, B:6:0x001d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:36:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:39:0x00fa A[PHI: r7 r13 r14
      0x00fa: PHI (r7v8 int) = (r7v6 int), (r7v9 int) binds: [B:38:0x00f8, B:5:0x0011] A[DONT_GENERATE, DONT_INLINE]
      0x00fa: PHI (r13v19 p92.p) = (r13v22 p92.p), (r13v23 p92.p) binds: [B:38:0x00f8, B:5:0x0011] A[DONT_GENERATE, DONT_INLINE]
      0x00fa: PHI (r14v19 p92.p) = (r14v22 p92.p), (r14v23 p92.p) binds: [B:38:0x00f8, B:5:0x0011] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:41:0x011e  */
    /* JADX WARN: Code duplicated, block: B:45:0x0136 A[RETURN] */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0099, code lost:
    
        if (r3 != r8) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00bc, code lost:
    
        if (r3 != r8) goto L28;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:34:0x00de, please report this as an issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object B6(p92.k r13, p92.k r14, d38.g1 r15) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 330
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j10.q2.B6(p92.k, p92.k, d38.g1):java.lang.Object");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:13:0x00bb A[PHI: r3 r13 r14
      0x00bb: PHI (r3v3 java.lang.Object) = (r3v2 java.lang.Object), (r3v0 java.lang.Object) binds: [B:12:0x00b9, B:10:0x0047] A[DONT_GENERATE, DONT_INLINE]
      0x00bb: PHI (r13v2 ??) = (r13v27 ??), (r13v28 ??) binds: [B:12:0x00b9, B:10:0x0047] A[DONT_GENERATE, DONT_INLINE]
      0x00bb: PHI (r14v2 p92.p) = (r14v1 p92.p), (r14v4 p92.p) binds: [B:12:0x00b9, B:10:0x0047] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:18:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:37:0x014d  */
    /* JADX WARN: Code duplicated, block: B:39:0x0151  */
    /* JADX WARN: Code duplicated, block: B:43:0x0166 A[Catch: all -> 0x016a, TRY_LEAVE, TryCatch #1 {, blocks: (B:41:0x015e, B:43:0x0166, B:48:0x016c), top: B:92:0x015e }] */
    /* JADX WARN: Code duplicated, block: B:48:0x016c A[Catch: all -> 0x016a, TRY_ENTER, TRY_LEAVE, TryCatch #1 {, blocks: (B:41:0x015e, B:43:0x0166, B:48:0x016c), top: B:92:0x015e }] */
    /* JADX WARN: Code duplicated, block: B:53:0x0187  */
    /* JADX WARN: Code duplicated, block: B:58:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:60:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:62:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:66:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:67:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:70:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:72:0x01ea A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:73:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:79:0x0209  */
    /* JADX WARN: Code duplicated, block: B:81:0x020d  */
    /* JADX WARN: Code duplicated, block: B:88:0x022f  */
    /* JADX WARN: Code duplicated, block: B:92:0x015e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x0223 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:? A[LOOP:0: B:51:0x0181->B:97:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [p92.k] */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.lang.Object, p92.p] */
    /* JADX WARN: Type inference failed for: r13v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v19 */
    /* JADX WARN: Type inference failed for: r13v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v20 */
    /* JADX WARN: Type inference failed for: r13v21 */
    /* JADX WARN: Type inference failed for: r13v22 */
    /* JADX WARN: Type inference failed for: r13v23 */
    /* JADX WARN: Type inference failed for: r13v24 */
    /* JADX WARN: Type inference failed for: r13v25 */
    /* JADX WARN: Type inference failed for: r13v26 */
    /* JADX WARN: Type inference failed for: r13v27 */
    /* JADX WARN: Type inference failed for: r13v28 */
    /* JADX WARN: Type inference failed for: r13v6, types: [p92.p] */
    /* JADX WARN: Type inference failed for: r13v7, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x00d8 -> B:11:0x0050). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x012c -> B:11:0x0050). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x0185 -> B:11:0x0050). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:76:0x0204 -> B:11:0x0050). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:82:0x0221 -> B:84:0x0224). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object B7(p92.k r13, p92.p r14, j08.r r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 582
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j10.q2.B7(p92.k, p92.p, j08.r):java.lang.Object");
    }

    public final Object B8(boolean z, p58.f fVar) {
        d92 d92Var;
        if (z) {
            d92Var = d92.CF;
        } else {
            d92Var = null;
            if (H()) {
                d92Var = this.B4 ? d92.CH : d92.CG;
            }
        }
        Object objN = ((p92.z) this.B).CK.N(new d93(this.B1, false, d92Var), fVar);
        return objN == p59.b.CF ? objN : p51.b2.B;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0041  */
    /* JADX WARN: Code duplicated, block: B:5:0x000f  */
    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0052 -> B:5:0x000f). Please report as a decompilation issue!!! */
    public final Object C(q0 q0Var) {
        qd qdVar;
        j01.c3 c3Var;
        p51.j.F(q0Var.CG);
        byte b = q0Var.CJ;
        p59.b bVar = p59.b.CF;
        if (b == 0 || b != 1) {
            qdVar = this.D;
            if (!((Boolean) qdVar.Z.getValue()).booleanValue() || !((Map) qdVar.P.B.get()).isEmpty()) {
                return p51.b2.B;
            }
            p93.d1 d1Var = qdVar.Z;
            i67.v vVar = new i67.v((byte) 21, 2, null);
            q0Var.CJ = (byte) 1;
            if (p93.v.B7(d1Var, vVar, q0Var) != bVar) {
                c3Var = new j01.c3((Object) this.BJ, (byte) 3);
                q0Var.CJ = (byte) 2;
                if (p90.b9.C1(60000L, c3Var, q0Var) != bVar) {
                    qdVar = this.D;
                    if (!((Boolean) qdVar.Z.getValue()).booleanValue()) {
                    }
                    return p51.b2.B;
                }
            }
        } else {
            c3Var = new j01.c3((Object) this.BJ, (byte) 3);
            q0Var.CJ = (byte) 2;
            if (p90.b9.C1(60000L, c3Var, q0Var) != bVar) {
                qdVar = this.D;
                if (!((Boolean) qdVar.Z.getValue()).booleanValue()) {
                }
                return p51.b2.B;
            }
        }
        return bVar;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x024c  */
    /* JADX WARN: Code duplicated, block: B:107:0x0260  */
    /* JADX WARN: Code duplicated, block: B:109:0x0273 A[PHI: r3 r4
      0x0273: PHI (r3v24 java.util.List) = (r3v35 java.util.List), (r3v36 java.util.List), (r3v37 java.util.List), (r3v38 java.util.List) binds: [B:37:0x00fa, B:106:0x025e, B:108:0x0271, B:6:0x0026] A[DONT_GENERATE, DONT_INLINE]
      0x0273: PHI (r4v30 j18.d96) = (r4v8 j18.d96), (r4v27 j18.d96), (r4v27 j18.d96), (r4v32 j18.d96) binds: [B:37:0x00fa, B:106:0x025e, B:108:0x0271, B:6:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:112:0x0282  */
    /* JADX WARN: Code duplicated, block: B:117:0x0296  */
    /* JADX WARN: Code duplicated, block: B:119:0x02a8 A[PHI: r3 r4
      0x02a8: PHI (r3v27 java.util.List) = (r3v32 java.util.List), (r3v33 java.util.List), (r3v34 java.util.List) binds: [B:116:0x0294, B:118:0x02a6, B:5:0x001c] A[DONT_GENERATE, DONT_INLINE]
      0x02a8: PHI (r4v33 j18.d96) = (r4v30 j18.d96), (r4v30 j18.d96), (r4v35 j18.d96) binds: [B:116:0x0294, B:118:0x02a6, B:5:0x001c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:122:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:139:0x02c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:141:0x02b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:143:0x028a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:146:0x027c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:149:0x0254 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:151:0x0246 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:154:0x021e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:156:0x0210 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:0x01e9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:161:0x01db A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:164:0x01b4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:166:0x01a6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:169:0x017f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:171:0x0171 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:174:0x014a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:176:0x013c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:179:0x0113 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:181:0x0105 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:183:0x00d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:184:0x00d7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:186:0x00c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:188:0x00b9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:189:0x00b5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:190:? A[LOOP:10: B:23:0x00a2->B:190:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x009e  */
    /* JADX WARN: Code duplicated, block: B:25:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:31:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:36:0x00f8 A[PHI: r3 r4
      0x00f8: PHI (r3v2 java.util.List) = (r3v58 java.util.List), (r3v59 java.util.List) binds: [B:35:0x00f6, B:13:0x006c] A[DONT_GENERATE, DONT_INLINE]
      0x00f8: PHI (r4v8 j18.d96) = (r4v5 j18.d96), (r4v10 j18.d96) binds: [B:35:0x00f6, B:13:0x006c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:38:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:41:0x010b  */
    /* JADX WARN: Code duplicated, block: B:46:0x011f  */
    /* JADX WARN: Code duplicated, block: B:49:0x0133 A[PHI: r3 r4
      0x0133: PHI (r3v5 java.util.List) = (r3v56 java.util.List), (r3v57 java.util.List) binds: [B:45:0x011d, B:48:0x0131] A[DONT_GENERATE, DONT_INLINE]
      0x0133: PHI (r4v11 j18.d96) = (r4v8 j18.d96), (r4v12 j18.d96) binds: [B:45:0x011d, B:48:0x0131] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:52:0x0142  */
    /* JADX WARN: Code duplicated, block: B:57:0x0156  */
    /* JADX WARN: Code duplicated, block: B:59:0x0168 A[PHI: r3 r4
      0x0168: PHI (r3v9 java.util.List) = (r3v51 java.util.List), (r3v52 java.util.List), (r3v53 java.util.List) binds: [B:56:0x0154, B:58:0x0166, B:11:0x0058] A[DONT_GENERATE, DONT_INLINE]
      0x0168: PHI (r4v15 j18.d96) = (r4v11 j18.d96), (r4v11 j18.d96), (r4v17 j18.d96) binds: [B:56:0x0154, B:58:0x0166, B:11:0x0058] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:62:0x0177  */
    /* JADX WARN: Code duplicated, block: B:67:0x018b  */
    /* JADX WARN: Code duplicated, block: B:69:0x019d A[PHI: r3 r4
      0x019d: PHI (r3v12 java.util.List) = (r3v48 java.util.List), (r3v49 java.util.List), (r3v50 java.util.List) binds: [B:66:0x0189, B:68:0x019b, B:10:0x004e] A[DONT_GENERATE, DONT_INLINE]
      0x019d: PHI (r4v18 j18.d96) = (r4v15 j18.d96), (r4v15 j18.d96), (r4v20 j18.d96) binds: [B:66:0x0189, B:68:0x019b, B:10:0x004e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:72:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:77:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:79:0x01d2 A[PHI: r3 r4
      0x01d2: PHI (r3v15 java.util.List) = (r3v45 java.util.List), (r3v46 java.util.List), (r3v47 java.util.List) binds: [B:76:0x01be, B:78:0x01d0, B:9:0x0044] A[DONT_GENERATE, DONT_INLINE]
      0x01d2: PHI (r4v21 j18.d96) = (r4v18 j18.d96), (r4v18 j18.d96), (r4v23 j18.d96) binds: [B:76:0x01be, B:78:0x01d0, B:9:0x0044] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:82:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:87:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:89:0x0207 A[PHI: r3 r4
      0x0207: PHI (r3v18 java.util.List) = (r3v42 java.util.List), (r3v43 java.util.List), (r3v44 java.util.List) binds: [B:86:0x01f3, B:88:0x0205, B:8:0x003a] A[DONT_GENERATE, DONT_INLINE]
      0x0207: PHI (r4v24 j18.d96) = (r4v21 j18.d96), (r4v21 j18.d96), (r4v26 j18.d96) binds: [B:86:0x01f3, B:88:0x0205, B:8:0x003a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:92:0x0216  */
    /* JADX WARN: Code duplicated, block: B:97:0x022a  */
    /* JADX WARN: Code duplicated, block: B:99:0x023d A[PHI: r3 r4
      0x023d: PHI (r3v21 java.util.List) = (r3v39 java.util.List), (r3v40 java.util.List), (r3v41 java.util.List) binds: [B:96:0x0228, B:98:0x023b, B:7:0x0030] A[DONT_GENERATE, DONT_INLINE]
      0x023d: PHI (r4v27 j18.d96) = (r4v24 j18.d96), (r4v24 j18.d96), (r4v29 j18.d96) binds: [B:96:0x0228, B:98:0x023b, B:7:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x02dc, code lost:
    
        if (i94.cs.B9(r6, r3, new i97.vk(r12)) == r5) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x012f, code lost:
    
        if (((p92.z) r6).CK.N(r7, r12) != r5) goto L48;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object D(i97.vh r12) {
        /*
            Method dump skipped, instruction units count: 780
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j10.q2.D(i97.vh):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00a2  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x006d, code lost:
    
        if (((p92.z) r12.B).CK.N(r3, r14) != r8) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00c4, code lost:
    
        if (r0.invoke(r12.T, r1, r14) != r8) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x011b, code lost:
    
        if (B8(false, r14) == r8) goto L49;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object F(j18.dm8 r13, i97.k2 r14) {
        /*
            Method dump skipped, instruction units count: 289
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j10.q2.F(j18.dm8, i97.k2):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:64:0x0132 A[LOOP:5: B:63:0x0130->B:64:0x0132, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:68:0x0151  */
    public final void G(List list, Set set, LinkedHashSet linkedHashSet, LinkedHashSet linkedHashSet2, int i) {
        HashSet hashSet;
        int size;
        int i24;
        x3 x3Var;
        String str;
        Map map;
        j18.q8 q8Var;
        int iX = d2.fn.X(i);
        LinkedHashSet linkedHashSet3 = this.X;
        LinkedHashSet linkedHashSet4 = this.W;
        LinkedHashSet linkedHashSet5 = this.V;
        ArrayList arrayList = this.T;
        if (iX != 1) {
            ArrayList arrayList2 = new ArrayList();
            g1.C(arrayList2, p52.b2.CZ(list, arrayList));
            arrayList.addAll(0, p52.b2.DJ(arrayList2, list.size()));
        } else {
            arrayList.clear();
            linkedHashSet5.clear();
            linkedHashSet4.clear();
            linkedHashSet3.clear();
            this.M = false;
            g1.C(arrayList, list);
        }
        p52.b7.BB(linkedHashSet5, set);
        p52.b7.BB(linkedHashSet4, linkedHashSet);
        if (this.C.CG) {
            for (Object obj : linkedHashSet2) {
                cc0 cc0Var = (cc0) obj;
                if (g1.D(cc0Var) == cc0Var) {
                    linkedHashSet3.add(obj);
                }
            }
        }
        qd qdVar = this.D;
        gn gnVar = qdVar.P;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            cc3 cc3Var = (cc3) it.next();
            if (cc3Var != null) {
                if (cc3Var instanceof cc0) {
                    cc0.b bVar = ((cc0) cc3Var).D;
                    if (bVar != null) {
                        if (!linkedHashSet2.contains(cc3Var)) {
                            bVar = null;
                        }
                        if (bVar != null && (str = bVar.B) != null) {
                            AtomicReference atomicReference = gnVar.B;
                            while (true) {
                                Object obj2 = atomicReference.get();
                                map = (Map) obj2;
                                p51.k kVar = (p51.k) map.get(str);
                                Map mapBF = map;
                                if (kVar != null && (q8Var = (j18.q8) kVar.CF) != null && i93.p.BK(q8Var)) {
                                    mapBF = p52.bk.BF(map, str);
                                }
                                while (true) {
                                    if (atomicReference.compareAndSet(obj2, mapBF)) {
                                        break;
                                    } else if (atomicReference.get() != obj2) {
                                    }
                                }
                            }
                            p51.k kVar2 = (p51.k) map.get(str);
                            if (kVar2 != null) {
                                if (!i93.p.BK((j18.q8) kVar2.CF)) {
                                    kVar2 = null;
                                }
                                if (kVar2 != null) {
                                    ((p90.b0) ((p90.z) kVar2.CG)).C5(bVar);
                                }
                            }
                        }
                    }
                } else if (cc3Var instanceof cb8) {
                    gnVar.B(((cb8) cc3Var).C);
                }
            }
        }
        HashSet hashSetBB = m.BB(list);
        if (!hashSetBB.isEmpty()) {
            qdVar.L.invoke(hashSetBB);
        }
        p93.d1 d1Var = qdVar.B9;
        List list2 = ((qc) d1Var.getValue()).B;
        ArrayList arrayListBD = i94.cs.BD(arrayList);
        if (arrayList.isEmpty()) {
            hashSet = new HashSet();
            size = arrayListBD.size();
            i24 = 0;
            while (i24 < size) {
                Object obj3 = arrayListBD.get(i24);
                i24++;
                hashSet.add(((x3) obj3).B.C);
            }
            ArrayList arrayList3 = new ArrayList();
            while (r3.hasNext()) {
                x3Var = (x3) obj;
                if (hashSet.contains(x3Var.B.C)) {
                }
            }
            arrayListBD = p52.b2.CZ(p52.b2.DK(arrayList3, 3000), arrayListBD);
        } else {
            int size2 = arrayList.size();
            int i39 = 0;
            while (i39 < size2) {
                Object obj4 = arrayList.get(i39);
                i39++;
                if (i94.cs.BZ((cc3) obj4)) {
                }
            }
            hashSet = new HashSet();
            size = arrayListBD.size();
            i24 = 0;
            while (i24 < size) {
                Object obj5 = arrayListBD.get(i24);
                i24++;
                hashSet.add(((x3) obj5).B.C);
            }
            ArrayList arrayList4 = new ArrayList();
            for (Object obj6 : list2) {
                x3Var = (x3) obj6;
                if (hashSet.contains(x3Var.B.C) && !x3Var.C.isEmpty()) {
                    arrayList4.add(obj6);
                }
            }
            arrayListBD = p52.b2.CZ(p52.b2.DK(arrayList4, 3000), arrayListBD);
        }
        d1Var.R(null, new qc(arrayListBD));
    }

    public final boolean H() {
        if (!this.B1) {
            return false;
        }
        if (this.B5) {
            return true;
        }
        ((Number) this.BJ.P.invoke()).longValue();
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:66:0x014c  */
    /* JADX WARN: Multi-variable type inference failed */
    public final g3 J() {
        Object objPrevious;
        Object objPrevious2;
        Object obj;
        Object obj2;
        if (this.C.CG && !this.L) {
            if (this.BF) {
                return this.H;
            }
            if (!this.M && (this.B1 || this.B0 == null)) {
                HashSet hashSet = new HashSet();
                ArrayList arrayList = this.T;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj3 = arrayList.get(i);
                    i++;
                    cc3 cc3Var = (cc3) obj3;
                    cb9 cb9Var = cc3Var instanceof cb9 ? (cb9) cc3Var : null;
                    String str = null;
                    if (cb9Var != null) {
                        if (!p70.q.H(cd2.B2(cb9Var), "initialize")) {
                            cb9Var = null;
                        }
                        if (cb9Var != null) {
                            str = cb9Var.C;
                        }
                    }
                    if (str != null) {
                        hashSet.add(str);
                    }
                }
                boolean[] zArr = new boolean[arrayList.size()];
                p76.n nVarQ = p52.v.Q(arrayList);
                ArrayList arrayList2 = new ArrayList();
                Iterator it = nVarQ.iterator();
                while (((p76.m) it).CH) {
                    Object next = ((p52.bh) it).next();
                    if (g1.G((cc3) arrayList.get(((Number) next).intValue()), hashSet)) {
                        arrayList2.add(next);
                    }
                }
                Integer num = (Integer) p52.b2.CF(arrayList2);
                if (num != null) {
                    Integer[] numArr = new Integer[3];
                    numArr[0] = num;
                    ListIterator listIterator = arrayList2.listIterator(arrayList2.size());
                    do {
                        objPrevious = null;
                        if (!listIterator.hasPrevious()) {
                            break;
                        }
                        objPrevious = listIterator.previous();
                        obj2 = arrayList.get(((Number) objPrevious).intValue());
                        obj2.getClass();
                    } while (jt.D((cc0) obj2) == null);
                    numArr[1] = objPrevious;
                    ListIterator listIterator2 = arrayList2.listIterator(arrayList2.size());
                    do {
                        objPrevious2 = null;
                        if (!listIterator2.hasPrevious()) {
                            break;
                        }
                        objPrevious2 = listIterator2.previous();
                        obj = arrayList.get(((Number) objPrevious2).intValue());
                        obj.getClass();
                    } while (jt.G((cc0) obj) == null);
                    numArr[2] = objPrevious2;
                    Set setBD = p52.bs.BD(numArr);
                    HashSet hashSet2 = new HashSet();
                    Iterator it2 = setBD.iterator();
                    while (it2.hasNext()) {
                        Object obj4 = arrayList.get(((Number) it2.next()).intValue());
                        obj4.getClass();
                        cc0.b bVar = ((cc0) obj4).D;
                        String str2 = bVar != null ? bVar.B : null;
                        if (str2 != null) {
                            hashSet2.add(str2);
                        }
                    }
                    int iIntValue = num.intValue();
                    for (int i24 = 0; i24 < iIntValue; i24++) {
                        cc3 cc3Var2 = (cc3) arrayList.get(i24);
                        boolean z = false;
                        if (cc3Var2 instanceof cb9) {
                            cb9 cb9Var2 = (cb9) cc3Var2;
                            if (p70.q.H(cd2.B2(cb9Var2), "initialize") && !hashSet2.contains(cb9Var2.C)) {
                                z = true;
                            }
                        } else if (!setBD.contains(Integer.valueOf(i24)) && g1.G(cc3Var2, hashSet)) {
                            z = true;
                        }
                        zArr[i24] = z;
                    }
                }
                int size2 = arrayList.size();
                LinkedHashMap linkedHashMap = null;
                int i39 = 0;
                boolean z8 = false;
                int i100 = 0;
                while (i39 < size2) {
                    Object obj5 = arrayList.get(i39);
                    i39++;
                    int i101 = i100 + 1;
                    if (i100 < 0) {
                        p52.v.B3();
                        throw null;
                    }
                    cc3 cc3Var3 = (cc3) obj5;
                    cf6 cf6Var = cc3Var3 instanceof cf6 ? (cf6) cc3Var3 : null;
                    LinkedHashMap linkedHashMapC = cf6Var != null ? cd2.C(cf6Var) : null;
                    if (linkedHashMapC != null) {
                        if (z8 && linkedHashMapC.equals(linkedHashMap)) {
                            zArr[i100] = true;
                        } else {
                            linkedHashMap = linkedHashMapC;
                        }
                        z8 = true;
                    } else if (!g1.G(cc3Var3, hashSet) && (!(cc3Var3 instanceof cb9) || !p70.q.H(cd2.B2((cb9) cc3Var3), "initialize"))) {
                        z8 = false;
                    }
                    i100 = i101;
                }
                ArrayList arrayList3 = new ArrayList();
                int size3 = arrayList.size();
                int i102 = 0;
                int i103 = 0;
                while (i102 < size3) {
                    Object obj6 = arrayList.get(i102);
                    i102++;
                    int i104 = i103 + 1;
                    if (i103 < 0) {
                        p52.v.B3();
                        throw null;
                    }
                    if (!zArr[i103]) {
                        arrayList3.add(obj6);
                    }
                    i103 = i104;
                }
                if (arrayList3.size() <= 2000) {
                    long j = this.Z;
                    Set setDZ = p52.b2.DZ(this.V);
                    Set setDZ2 = p52.b2.DZ(this.W);
                    ArrayList arrayList4 = new ArrayList();
                    int size4 = arrayList3.size();
                    int i105 = 0;
                    while (i105 < size4) {
                        Object obj7 = arrayList3.get(i105);
                        i105++;
                        if (obj7 instanceof cc0) {
                            arrayList4.add(obj7);
                        }
                    }
                    LinkedHashSet linkedHashSetC6 = p52.b2.C6(this.X, p52.b2.DZ(arrayList4));
                    String str3 = this.B0;
                    long j30 = this.B6;
                    long j60 = this.B7;
                    gh ghVar = (gh) this.D.X.CF.getValue();
                    String str4 = null;
                    if (ghVar != null) {
                        if (!p70.q.H(ghVar.B, this.F)) {
                            ghVar = null;
                        }
                        if (ghVar != null) {
                            str4 = ghVar.C;
                        }
                    }
                    return new g3(this.F, arrayList3, j, setDZ, setDZ2, linkedHashSetC6, str3, j30, j60, str4);
                }
            }
        }
        return null;
    }

    public final void K() {
        q5 q5Var = this.BJ;
        g73.b bVar = q5Var.J;
        p90.cx cxVar = this.BD;
        if (cxVar != null) {
            cxVar.J(null);
        }
        String strD = bVar.B().D();
        String strD2 = bVar.B().D();
        AtomicReference atomicReference = this.D.B6;
        loop0: while (true) {
            Object obj = atomicReference.get();
            LinkedHashSet linkedHashSetB9 = p52.bs.B9((Set) obj, strD2);
            do {
                if (atomicReference.compareAndSet(obj, linkedHashSetB9)) {
                    break loop0;
                }
            } while (atomicReference.get() == obj);
        }
        Boolean bool = Boolean.TRUE;
        if (!this.G) {
            bool = null;
        }
        this.BD = p90.b9.BF(this.B, null, 0, new h34.km((Object) q5Var, (Object) this, (Object) new dm2(strD, strD2, new j18.pw(bool)), (byte) 20), 3);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01da  */
    /* JADX WARN: Code duplicated, block: B:102:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x006e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0091  */
    /* JADX WARN: Code duplicated, block: B:32:0x0099  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:55:0x0113 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x0115  */
    /* JADX WARN: Code duplicated, block: B:58:0x013a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:63:0x0160  */
    /* JADX WARN: Code duplicated, block: B:65:0x0165  */
    /* JADX WARN: Code duplicated, block: B:67:0x016a  */
    /* JADX WARN: Code duplicated, block: B:75:0x017a  */
    /* JADX WARN: Code duplicated, block: B:77:0x017d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:87:0x01b0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:88:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:90:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:91:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:93:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:95:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:98:0x01d0  */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0205, code lost:
    
        if (r10.F(r14.T, new j10.l7(r10, r15, (byte) 7)) == r8) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0060, code lost:
    
        if (r6 != r8) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0087, code lost:
    
        if (r6 != r8) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00ab, code lost:
    
        if (((p92.z) r9).CK.N(r1, r15) != r8) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x010e, code lost:
    
        if (((p92.z) r9).CK.N(r6, r15) != r8) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x015b, code lost:
    
        if (((p92.z) r9).CK.N(r6, r15) != r8) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01a9, code lost:
    
        if (((p92.z) r9).CK.N(r6, r15) != r8) goto L84;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:36:0x00b0, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:63:0x0160, please report this as an issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object L(i97.k2 r15) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 562
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j10.q2.L(i97.k2):java.lang.Object");
    }

    public final Object M(pp ppVar, boolean z, ft ftVar, p58.f fVar) {
        fq fqVarX = X(false);
        q5 q5Var = this.BJ;
        return q5Var.D(this.F, null, fqVarX, z, ppVar, ftVar, new q4(q5Var, fVar));
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0221 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x00cf A[PHI: r3 r8 r14
      0x00cf: PHI (r3v3 java.lang.Object) = (r3v2 java.lang.Object), (r3v0 java.lang.Object) binds: [B:42:0x00cd, B:20:0x0066] A[DONT_GENERATE, DONT_INLINE]
      0x00cf: PHI (r8v4 j10.w) = (r8v1 j10.w), (r8v7 j10.w) binds: [B:42:0x00cd, B:20:0x0066] A[DONT_GENERATE, DONT_INLINE]
      0x00cf: PHI (r14v4 boolean) = (r14v2 boolean), (r14v5 boolean) binds: [B:42:0x00cd, B:20:0x0066] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:46:0x00d5 A[Catch: all -> 0x0122, TryCatch #0 {all -> 0x0122, blocks: (B:44:0x00d0, B:46:0x00d5, B:48:0x00da, B:54:0x00e5, B:56:0x00ee, B:64:0x0125, B:66:0x012b, B:68:0x0131, B:71:0x0155, B:74:0x015a, B:76:0x0160, B:78:0x0166, B:80:0x016e, B:81:0x0171, B:83:0x0195, B:97:0x0204, B:98:0x0209), top: B:106:0x00d0 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00da A[Catch: all -> 0x0122, TryCatch #0 {all -> 0x0122, blocks: (B:44:0x00d0, B:46:0x00d5, B:48:0x00da, B:54:0x00e5, B:56:0x00ee, B:64:0x0125, B:66:0x012b, B:68:0x0131, B:71:0x0155, B:74:0x015a, B:76:0x0160, B:78:0x0166, B:80:0x016e, B:81:0x0171, B:83:0x0195, B:97:0x0204, B:98:0x0209), top: B:106:0x00d0 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00df  */
    /* JADX WARN: Code duplicated, block: B:53:0x00e3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x00e5 A[Catch: all -> 0x0122, TryCatch #0 {all -> 0x0122, blocks: (B:44:0x00d0, B:46:0x00d5, B:48:0x00da, B:54:0x00e5, B:56:0x00ee, B:64:0x0125, B:66:0x012b, B:68:0x0131, B:71:0x0155, B:74:0x015a, B:76:0x0160, B:78:0x0166, B:80:0x016e, B:81:0x0171, B:83:0x0195, B:97:0x0204, B:98:0x0209), top: B:106:0x00d0 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x00ee A[Catch: all -> 0x0122, TRY_LEAVE, TryCatch #0 {all -> 0x0122, blocks: (B:44:0x00d0, B:46:0x00d5, B:48:0x00da, B:54:0x00e5, B:56:0x00ee, B:64:0x0125, B:66:0x012b, B:68:0x0131, B:71:0x0155, B:74:0x015a, B:76:0x0160, B:78:0x0166, B:80:0x016e, B:81:0x0171, B:83:0x0195, B:97:0x0204, B:98:0x0209), top: B:106:0x00d0 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x010a A[Catch: all -> 0x003b, PHI: r14
      0x010a: PHI (r14v10 boolean) = (r14v4 boolean), (r14v11 boolean) binds: [B:57:0x0108, B:9:0x0036] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x003b, blocks: (B:9:0x0036, B:58:0x010a, B:14:0x004a, B:17:0x005b, B:85:0x01b2, B:87:0x01ca, B:88:0x01cd, B:91:0x01d3), top: B:111:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0121 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:64:0x0125 A[Catch: all -> 0x0122, TRY_ENTER, TryCatch #0 {all -> 0x0122, blocks: (B:44:0x00d0, B:46:0x00d5, B:48:0x00da, B:54:0x00e5, B:56:0x00ee, B:64:0x0125, B:66:0x012b, B:68:0x0131, B:71:0x0155, B:74:0x015a, B:76:0x0160, B:78:0x0166, B:80:0x016e, B:81:0x0171, B:83:0x0195, B:97:0x0204, B:98:0x0209), top: B:106:0x00d0 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x012b A[Catch: all -> 0x0122, TryCatch #0 {all -> 0x0122, blocks: (B:44:0x00d0, B:46:0x00d5, B:48:0x00da, B:54:0x00e5, B:56:0x00ee, B:64:0x0125, B:66:0x012b, B:68:0x0131, B:71:0x0155, B:74:0x015a, B:76:0x0160, B:78:0x0166, B:80:0x016e, B:81:0x0171, B:83:0x0195, B:97:0x0204, B:98:0x0209), top: B:106:0x00d0 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0155 A[Catch: all -> 0x0122, TryCatch #0 {all -> 0x0122, blocks: (B:44:0x00d0, B:46:0x00d5, B:48:0x00da, B:54:0x00e5, B:56:0x00ee, B:64:0x0125, B:66:0x012b, B:68:0x0131, B:71:0x0155, B:74:0x015a, B:76:0x0160, B:78:0x0166, B:80:0x016e, B:81:0x0171, B:83:0x0195, B:97:0x0204, B:98:0x0209), top: B:106:0x00d0 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0160 A[Catch: all -> 0x0122, TryCatch #0 {all -> 0x0122, blocks: (B:44:0x00d0, B:46:0x00d5, B:48:0x00da, B:54:0x00e5, B:56:0x00ee, B:64:0x0125, B:66:0x012b, B:68:0x0131, B:71:0x0155, B:74:0x015a, B:76:0x0160, B:78:0x0166, B:80:0x016e, B:81:0x0171, B:83:0x0195, B:97:0x0204, B:98:0x0209), top: B:106:0x00d0 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x016e A[Catch: all -> 0x0122, TryCatch #0 {all -> 0x0122, blocks: (B:44:0x00d0, B:46:0x00d5, B:48:0x00da, B:54:0x00e5, B:56:0x00ee, B:64:0x0125, B:66:0x012b, B:68:0x0131, B:71:0x0155, B:74:0x015a, B:76:0x0160, B:78:0x0166, B:80:0x016e, B:81:0x0171, B:83:0x0195, B:97:0x0204, B:98:0x0209), top: B:106:0x00d0 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x0171 A[Catch: all -> 0x0122, TryCatch #0 {all -> 0x0122, blocks: (B:44:0x00d0, B:46:0x00d5, B:48:0x00da, B:54:0x00e5, B:56:0x00ee, B:64:0x0125, B:66:0x012b, B:68:0x0131, B:71:0x0155, B:74:0x015a, B:76:0x0160, B:78:0x0166, B:80:0x016e, B:81:0x0171, B:83:0x0195, B:97:0x0204, B:98:0x0209), top: B:106:0x00d0 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x0195 A[Catch: all -> 0x0122, TRY_LEAVE, TryCatch #0 {all -> 0x0122, blocks: (B:44:0x00d0, B:46:0x00d5, B:48:0x00da, B:54:0x00e5, B:56:0x00ee, B:64:0x0125, B:66:0x012b, B:68:0x0131, B:71:0x0155, B:74:0x015a, B:76:0x0160, B:78:0x0166, B:80:0x016e, B:81:0x0171, B:83:0x0195, B:97:0x0204, B:98:0x0209), top: B:106:0x00d0 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x01b2 A[Catch: all -> 0x003b, PHI: r6 r14
      0x01b2: PHI (r6v4 d27.g) = (r6v1 d27.g), (r6v1 d27.g), (r6v7 d27.g) binds: [B:82:0x0193, B:84:0x01b0, B:17:0x005b] A[DONT_GENERATE, DONT_INLINE]
      0x01b2: PHI (r14v6 boolean) = (r14v4 boolean), (r14v4 boolean), (r14v7 boolean) binds: [B:82:0x0193, B:84:0x01b0, B:17:0x005b] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #3 {all -> 0x003b, blocks: (B:9:0x0036, B:58:0x010a, B:14:0x004a, B:17:0x005b, B:85:0x01b2, B:87:0x01ca, B:88:0x01cd, B:91:0x01d3), top: B:111:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:87:0x01ca A[Catch: all -> 0x003b, TryCatch #3 {all -> 0x003b, blocks: (B:9:0x0036, B:58:0x010a, B:14:0x004a, B:17:0x005b, B:85:0x01b2, B:87:0x01ca, B:88:0x01cd, B:91:0x01d3), top: B:111:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:90:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:93:0x01ed A[PHI: r14
      0x01ed: PHI (r14v8 boolean) = (r14v4 boolean), (r14v4 boolean), (r14v4 boolean), (r14v4 boolean), (r14v6 boolean), (r14v9 boolean) binds: [B:75:0x015e, B:77:0x0164, B:79:0x016c, B:80:0x016e, B:92:0x01eb, B:14:0x004a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:97:0x0204 A[Catch: all -> 0x0122, TRY_ENTER, TryCatch #0 {all -> 0x0122, blocks: (B:44:0x00d0, B:46:0x00d5, B:48:0x00da, B:54:0x00e5, B:56:0x00ee, B:64:0x0125, B:66:0x012b, B:68:0x0131, B:71:0x0155, B:74:0x015a, B:76:0x0160, B:78:0x0166, B:80:0x016e, B:81:0x0171, B:83:0x0195, B:97:0x0204, B:98:0x0209), top: B:106:0x00d0 }] */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x009a, code lost:
    
        if (B8(false, r15) != r7) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01ff, code lost:
    
        if (B8(r0, r15) != r7) goto L95;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object N(boolean r14, i88.cf r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 572
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j10.q2.N(boolean, i88.cf):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:100:0x008c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:102:0x007d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:104:? A[LOOP:0: B:18:0x0069->B:104:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x0077  */
    /* JADX WARN: Code duplicated, block: B:94:0x009d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x0096 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00bf -> B:88:0x00c2). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x00ce -> B:49:0x00d3). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:20:0x0077
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object P(j10.w r27, boolean r28, e27.l r29) {
        /*
            Method dump skipped, instruction units count: 363
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j10.q2.P(j10.w, boolean, e27.l):java.lang.Object");
    }

    public final void R(int i, int i24, boolean z) {
        boolean z8 = false;
        if (i > 1 && !z) {
            z8 = true;
        }
        this.B1 = z8;
        this.B3 = !z8;
        if (i > 1) {
            this.B5 = true;
            this.M = true;
            this.BB = i;
        } else if (this.BG && i == 1) {
            this.B0 = null;
            this.M = true;
        }
        q5.L(2, i, i24, pp.CH);
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x001d, code lost:
    
        if (r0 != 2) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object S(j10.m9 r14, i97.k2 r15) {
        /*
            Method dump skipped, instruction units count: 445
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j10.q2.S(j10.m9, i97.k2):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:77:0x0116  */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0130, code lost:
    
        if (((p92.z) r13.B).CK.N(r4, r15) == r5) goto L79;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:78:0x0130 -> B:80:0x0133). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object T(j10.mc r14, j08.r r15) {
        /*
            Method dump skipped, instruction units count: 315
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j10.q2.T(j10.mc, j08.r):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0066  */
    /* JADX WARN: Code duplicated, block: B:34:0x006d  */
    /* JADX WARN: Code duplicated, block: B:80:0x0121 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:81:0x0122 A[RETURN] */
    public final Enum V(Throwable th, q0 q0Var) {
        Throwable th2;
        Integer num;
        Integer num2;
        Integer num3;
        d32.b bVarN;
        SessionSseClosedException sessionSseClosedException;
        Throwable th3;
        pw pwVar = pw.CF;
        pw pwVar2 = pw.CG;
        Object obj = q0Var.CG;
        p59.b bVar = p59.b.CF;
        p51.j.F(obj);
        if (q0Var.CJ != 0) {
            return pwVar2;
        }
        SessionSseClosedException sessionSseClosedException2 = th instanceof SessionSseClosedException ? (SessionSseClosedException) th : null;
        if (sessionSseClosedException2 != null && (th3 = sessionSseClosedException2.CH) != null) {
            if (!(th3 instanceof ServerSentEventTooLargeException) && !(th3 instanceof ServerSentEventOutOfMemoryException) && !(th3 instanceof OutOfMemoryError)) {
                th3 = null;
            }
            if (th3 != null) {
                p92.b0 b0Var = this.B;
                dc4 dc4Var = new dc4(new j18.mc(new SessionEventsTooLarge(th3), this.P, null, null, 12));
                q0Var.CJ = (byte) 1;
                if (((p92.z) b0Var).CK.N(dc4Var, q0Var) == bVar) {
                    return bVar;
                }
                return pwVar2;
            }
        }
        if (sessionSseClosedException2 == null) {
            th2 = th;
        } else {
            Integer num4 = sessionSseClosedException2.CF;
            if (num4 != null) {
                int iIntValue = num4.intValue();
                sessionSseClosedException = null;
                if (200 <= iIntValue && iIntValue < 300) {
                    sessionSseClosedException = sessionSseClosedException2;
                }
            } else {
                sessionSseClosedException = sessionSseClosedException2;
            }
            if (sessionSseClosedException == null || (th2 = sessionSseClosedException.CH) == null) {
                th2 = th;
            }
        }
        if (th2 != null) {
            this.Q = th2;
        }
        if (sessionSseClosedException2 != null && (num3 = sessionSseClosedException2.CF) != null && num3.intValue() == 403) {
            com.anthropic.claude.api.errors.b bVarB = sessionSseClosedException2.CJ;
            if (bVarB == null) {
                String str = sessionSseClosedException2.CG;
                c98.k kVar = this.BJ.L;
                if (str == null || p79.x.D1(str)) {
                    bVarB = null;
                } else {
                    try {
                        bVarB = c98.k.B(kVar, 403, str);
                    } catch (Exception e) {
                        g31.j jVar = g31.j.CG;
                        c48.m mVar = g31.l.B;
                        if (mVar != null && mVar.H(jVar)) {
                            mVar.J(jVar, "SseSessionTransport", h0.ct.Q(str.length(), "SSE 403 body undecodable (len=", "): ", c68.p.N(e)));
                        }
                        c92.h hVar = c92.k.B;
                        z7.d.B1(e, c92.j.CJ, "SessionStream403Body");
                        bVarB = null;
                    }
                }
            }
            if (bVarB == null || (bVarN = j69.h.N(bVarB)) == null) {
                if (bVarB == null || !c98.l.F(bVarB)) {
                }
                return pwVar;
            }
            p92.b0 b0Var2 = this.B;
            d89 d89Var = new d89(bVarN);
            q0Var.CJ = (byte) 2;
            if (((p92.z) b0Var2).CK.N(d89Var, q0Var) == bVar) {
                return bVar;
            }
            return pwVar2;
        }
        if ((sessionSseClosedException2 != null && (num2 = sessionSseClosedException2.CF) != null && num2.intValue() == 403) || (sessionSseClosedException2 != null && (num = sessionSseClosedException2.CF) != null && num.intValue() == 401)) {
            p92.b0 b0Var3 = this.B;
            dc4 dc4Var2 = new dc4(new j18.mc(th, this.P, null, null, 12));
            q0Var.CJ = (byte) 3;
            if (((p92.z) b0Var3).CK.N(dc4Var2, q0Var) == bVar) {
                return bVar;
            }
            return pwVar2;
        }
        return pwVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0058, code lost:
    
        if (B8(false, r8) == r3) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object W(j10.q0 r8) {
        /*
            r7 = this;
            java.lang.Object r0 = r8.CG
            p51.j.F(r0)
            byte r0 = r8.CJ
            p92.b0 r4 = r7.B
            p59.b r3 = p59.b.CF
            r2 = 0
            r5 = 1
            r6 = 2
            if (r0 == 0) goto L15
            if (r0 == r5) goto L2d
            if (r0 == r6) goto L42
            goto L5b
        L15:
            r7.P = r5
            r7.Q = r2
            j18.dc4 r0 = new j18.dc4
            j18.m8 r1 = j18.m8.CH
            r0.<init>(r1)
            r8.CJ = r5
            r1 = r4
            p92.z r1 = (p92.z) r1
            p92.k r1 = r1.CK
            java.lang.Object r0 = r1.N(r0, r8)
            if (r0 == r3) goto L5a
        L2d:
            boolean r0 = r7.BG
            if (r0 == 0) goto L40
            r8.CJ = r6
            p92.z r4 = (p92.z) r4
            p92.k r0 = r4.CK
            j18.db8 r1 = j18.db8.CH
            java.lang.Object r0 = r0.N(r1, r8)
            if (r0 != r3) goto L42
            goto L5a
        L40:
            r7.BG = r5
        L42:
            r7.B8 = r2
            r7.K()
            boolean r0 = r7.B1
            if (r0 != 0) goto L5b
            java.lang.String r0 = r7.B0
            if (r0 == 0) goto L5b
            r7.B1 = r5
            r0 = 3
            r8.CJ = r0
            java.lang.Object r0 = r7.B8(r2, r8)
            if (r0 != r3) goto L5b
        L5a:
            return r3
        L5b:
            p51.b2 r0 = p51.b2.B
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: j10.q2.W(j10.q0):java.lang.Object");
    }

    public final fq X(boolean z) {
        j03.bw bwVar = new j03.bw(this, (byte) 3);
        q5 q5Var = this.BJ;
        q14.c cVar = q5Var.F;
        j11.c7 c7Var = q5Var.G;
        if (!((j11.bk) c7Var).D()) {
            bwVar = null;
        }
        g21.k kVar = ((j11.bk) c7Var).B;
        j09.b.C.getClass();
        return new fq(cVar, bwVar, z, g21.p.N(kVar, j09.b.W()), (List) null, 48);
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00e1  */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x003b, code lost:
    
        if (S((j10.m9) r10, new i97.k2(r9, r11, (byte) 14)) == r3) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0051, code lost:
    
        if (T((j10.mc) r10, new j08.r(r9, r11, (byte) 4)) == r3) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0095, code lost:
    
        if (((p92.z) r4).CK.N(r5, r11) == r3) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00ac, code lost:
    
        if (((p92.z) r4).CK.N(r5, r11) == r3) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x010e, code lost:
    
        if (r0 == r3) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0024, code lost:
    
        if (W(new j10.q0(r9, r11, (byte) 2)) == r3) goto L64;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object Z(j10.mg r10, j10.q0 r11) {
        /*
            Method dump skipped, instruction units count: 280
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j10.q2.Z(j10.mg, j10.q0):java.lang.Object");
    }
}
