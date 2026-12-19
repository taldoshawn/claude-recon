package j83;

import d98.ct8;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class qd implements xl {
    public final j81.p1 B;
    public final d54.cf C;
    public final j80.bb D;
    public final g12.z F;
    public final p51.p G;
    public final p51.p H;
    public final h9.cj J;
    public final h9.cj K;
    public final HashSet L;
    public final h9.cj M;
    public p90.cx N;
    public final HashSet P;
    public final HashSet Q;

    public qd(p51.p pVar, p51.p pVar2, j81.p1 p1Var, d54.cf cfVar, j80.bb bbVar, g12.z zVar) {
        this.B = p1Var;
        this.C = cfVar;
        this.D = bbVar;
        this.F = zVar;
        this.G = pVar;
        this.H = pVar2;
        p52.b9 b9Var = p52.b9.CF;
        this.J = h9.j.BH(b9Var);
        this.K = h9.j.BH(b9Var);
        this.L = new HashSet();
        this.M = h9.j.BH(null);
        this.P = new HashSet();
        this.Q = new HashSet();
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0068 A[PHI: r3 r11 r12
      0x0068: PHI (r3v3 java.lang.Object) = (r3v2 java.lang.Object), (r3v0 java.lang.Object) binds: [B:19:0x0066, B:8:0x001c] A[DONT_GENERATE, DONT_INLINE]
      0x0068: PHI (r11v3 j83.q9) = (r11v2 j83.q9), (r11v11 j83.q9) binds: [B:19:0x0066, B:8:0x001c] A[DONT_GENERATE, DONT_INLINE]
      0x0068: PHI (r12v3 java.lang.String) = (r12v2 java.lang.String), (r12v9 java.lang.String) binds: [B:19:0x0066, B:8:0x001c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:22:0x0072  */
    /* JADX WARN: Code duplicated, block: B:24:0x0080 A[PHI: r11 r12
      0x0080: PHI (r11v4 j83.q9) = (r11v3 j83.q9), (r11v11 j83.q9) binds: [B:23:0x007e, B:9:0x001e] A[DONT_GENERATE, DONT_INLINE]
      0x0080: PHI (r12v4 java.lang.String) = (r12v3 java.lang.String), (r12v9 java.lang.String) binds: [B:23:0x007e, B:9:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:26:0x008e A[PHI: r11 r12
      0x008e: PHI (r11v5 j83.q9) = (r11v4 j83.q9), (r11v11 j83.q9) binds: [B:25:0x008c, B:10:0x0020] A[DONT_GENERATE, DONT_INLINE]
      0x008e: PHI (r12v5 java.lang.String) = (r12v4 java.lang.String), (r12v9 java.lang.String) binds: [B:25:0x008c, B:10:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:34:0x00b5  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00a1, code lost:
    
        if (r3 == r4) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object H(j83.q9 r11, java.lang.String r12, j83.qb r13) {
        /*
            java.lang.Object r3 = r13.CG
            p51.j.F(r3)
            byte r5 = r13.CH
            p59.b r4 = p59.b.CF
            r6 = 5
            r7 = 4
            r8 = 3
            r9 = 2
            r10 = 1
            if (r5 == 0) goto L32
            if (r5 == r10) goto L29
            java.lang.Object r12 = r13.CK
            java.lang.String r12 = (java.lang.String) r12
            if (r5 == r9) goto L24
            java.lang.Object r11 = r13.CJ
            j83.q9 r11 = (j83.q9) r11
            if (r5 == r8) goto L68
            if (r5 == r7) goto L80
            if (r5 == r6) goto L8e
            goto La4
        L24:
            java.lang.Object r11 = r13.CJ
            j83.q9 r11 = (j83.q9) r11
            goto L55
        L29:
            java.lang.Object r12 = r13.CK
            java.lang.String r12 = (java.lang.String) r12
            java.lang.Object r11 = r13.CJ
            j83.q9 r11 = (j83.q9) r11
            goto L47
        L32:
            long r0 = j83.qf.C
            j50.q r2 = new j50.q
            r3 = 24
            r2.<init>(r11, r3)
            r13.CJ = r11
            r13.CK = r12
            r13.CH = r10
            java.lang.Object r0 = p90.b9.C2(r0, r2, r13)
            if (r0 == r4) goto La3
        L47:
            g36.r r0 = r11.C
            r13.CJ = r11
            r13.CK = r12
            r13.CH = r9
            java.lang.Object r0 = g36.r.B(r0, r13)
            if (r0 == r4) goto La3
        L55:
            j29.bf r0 = r11.D
            k32.bp r1 = new k32.bp
            r1.<init>(r12)
            r13.CJ = r11
            r13.CK = r12
            r13.CH = r8
            java.lang.Object r3 = r0.invoke(r1, r13)
            if (r3 == r4) goto La3
        L68:
            e81.kp r3 = (e81.kp) r3
            int r0 = j83.qf.D
            int r0 = r3.ordinal()
            if (r0 == 0) goto Lb5
            long r0 = j83.qf.B
            r13.CJ = r11
            r13.CK = r12
            r13.CH = r7
            java.lang.Object r0 = p90.b9.W(r0, r13)
            if (r0 == r4) goto La3
        L80:
            g36.r r0 = r11.C
            r13.CJ = r11
            r13.CK = r12
            r13.CH = r6
            java.lang.Object r0 = g36.r.B(r0, r13)
            if (r0 == r4) goto La3
        L8e:
            j29.bf r0 = r11.D
            k32.bp r1 = new k32.bp
            r1.<init>(r12)
            r2 = 0
            r13.CJ = r2
            r13.CK = r2
            r2 = 6
            r13.CH = r2
            java.lang.Object r3 = r0.invoke(r1, r13)
            if (r3 != r4) goto La4
        La3:
            return r4
        La4:
            e81.kp r3 = (e81.kp) r3
            int r0 = j83.qf.D
            int r0 = r3.ordinal()
            r1 = 0
            if (r0 != 0) goto Lb0
            r1 = 1
        Lb0:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            return r0
        Lb5:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: j83.qd.H(j83.q9, java.lang.String, j83.qb):java.lang.Object");
    }

    public static boolean T(q7 q7Var, e37.j jVar) {
        wf wfVar;
        if (qf.B(jVar)) {
            return !q7Var.B(jVar.D);
        }
        if (!qf.B(e37.j.B(jVar, null, null, null, null, null, null, null, null, null, null, false, false, false, null, null, false, false, null, null, false, null, 536869887)) || (wfVar = q7Var.C) == null) {
            return false;
        }
        if ((wfVar instanceof wd) || (wfVar instanceof wc)) {
            String str = jVar.N;
            return str != null && q7Var.H.containsKey(new k32.d5(str));
        }
        String str2 = jVar.N;
        String str3 = ((w9) wfVar).CF;
        if (str2 == null) {
            return false;
        }
        return str2.equals(str3);
    }

    public static final String V(q7 q7Var, String str) {
        String strC9 = p52.b2.C9(p52.b2.CZ(q7Var.H.values(), p52.v.V(str)), "\n\n", null, null, null, 62);
        if (strC9.length() == 0) {
            return null;
        }
        return strC9;
    }

    /* JADX WARN: Code duplicated, block: B:173:0x0115 A[EXC_TOP_SPLITTER, PHI: r2 r3 r4 r5 r6 r9 r12 r14 r29
      0x0115: PHI (r2v0 e37.bp) = (r2v1 e37.bp), (r2v3 e37.bp) binds: [B:41:0x0113, B:7:0x0052] A[DONT_GENERATE, DONT_INLINE]
      0x0115: PHI (r3v1 j83.q7) = (r3v5 j83.q7), (r3v8 j83.q7) binds: [B:41:0x0113, B:7:0x0052] A[DONT_GENERATE, DONT_INLINE]
      0x0115: PHI (r4v0 j83.q6) = (r4v1 j83.q6), (r4v5 j83.q6) binds: [B:41:0x0113, B:7:0x0052] A[DONT_GENERATE, DONT_INLINE]
      0x0115: PHI (r5v1 java.lang.Object) = (r5v13 java.lang.Object), (r5v0 java.lang.Object) binds: [B:41:0x0113, B:7:0x0052] A[DONT_GENERATE, DONT_INLINE]
      0x0115: PHI (r6v0 p70.b7) = (r6v1 p70.b7), (r6v3 p70.b7) binds: [B:41:0x0113, B:7:0x0052] A[DONT_GENERATE, DONT_INLINE]
      0x0115: PHI (r9v1 j83.q8) = (r9v2 j83.q8), (r9v5 j83.q8) binds: [B:41:0x0113, B:7:0x0052] A[DONT_GENERATE, DONT_INLINE]
      0x0115: PHI (r12v1 j83.xk) = (r12v2 j83.xk), (r12v5 j83.xk) binds: [B:41:0x0113, B:7:0x0052] A[DONT_GENERATE, DONT_INLINE]
      0x0115: PHI (r14v1 p69.k) = (r14v2 p69.k), (r14v5 p69.k) binds: [B:41:0x0113, B:7:0x0052] A[DONT_GENERATE, DONT_INLINE]
      0x0115: PHI (r29v1 ??) = (r29v10 ??), (r29v11 ??) binds: [B:41:0x0113, B:7:0x0052] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:178:0x00cf A[EDGE_INSN: B:178:0x00cf->B:36:0x00cf BREAK  A[LOOP:0: B:18:0x008a->B:183:0x008a], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:179:0x009e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:180:0x00cf A[ADDED_TO_REGION, EDGE_INSN: B:180:0x00cf->B:36:0x00cf BREAK  A[LOOP:0: B:18:0x008a->B:183:0x008a], REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:184:0x008a A[EDGE_INSN: B:184:0x008a->B:183:0x008a BREAK  A[LOOP:4: B:29:0x00b2->B:192:0x00b2], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x0091  */
    /* JADX WARN: Code duplicated, block: B:24:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:38:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:45:0x012d  */
    /* JADX WARN: Code duplicated, block: B:47:0x013c  */
    /* JADX WARN: Code duplicated, block: B:49:0x0146  */
    /* JADX WARN: Code duplicated, block: B:50:0x0148  */
    /* JADX WARN: Code duplicated, block: B:51:0x0156  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v19, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v78, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r29v0, types: [h85.d0] */
    /* JADX WARN: Type inference failed for: r29v1, types: [p69.b] */
    /* JADX WARN: Type inference failed for: r29v10 */
    /* JADX WARN: Type inference failed for: r29v11 */
    /* JADX WARN: Type inference failed for: r29v2 */
    /* JADX WARN: Type inference failed for: r29v3 */
    /* JADX WARN: Type inference failed for: r29v8 */
    /* JADX WARN: Type inference failed for: r29v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:160:0x0342 -> B:162:0x0345). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x0156 -> B:17:0x007e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object B(j83.xk r28, h85.d0 r29, d51.cf r30, e32.bt r31) {
        /*
            Method dump skipped, instruction units count: 850
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j83.qd.B(j83.xk, h85.d0, d51.cf, e32.bt):java.lang.Object");
    }

    public final List C() {
        return (List) this.J.getValue();
    }

    public final List D() {
        return (List) this.K.getValue();
    }

    public final q8 F() {
        return (q8) this.G.getValue();
    }

    public final boolean G(String str) {
        List listC = C();
        if (listC == null || !listC.isEmpty()) {
            Iterator it = listC.iterator();
            while (it.hasNext()) {
                if (p70.q.H(((q6) it.next()).B, str)) {
                    return true;
                }
            }
        }
        List listD = D();
        if (listD != null && listD.isEmpty()) {
            return false;
        }
        Iterator it2 = listD.iterator();
        while (it2.hasNext()) {
            if (p70.q.H(((q7) it2.next()).B.B, str)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01d5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:104:0x01de A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:109:0x0135 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:111:0x0133 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x00af A[PHI: r3 r4 r12 r14
      0x00af: PHI (r3v7 java.lang.Object) = (r3v5 java.lang.Object), (r3v0 java.lang.Object) binds: [B:32:0x00ad, B:11:0x002c] A[DONT_GENERATE, DONT_INLINE]
      0x00af: PHI (r4v4 java.util.List) = (r4v2 java.util.List), (r4v13 java.util.List) binds: [B:32:0x00ad, B:11:0x002c] A[DONT_GENERATE, DONT_INLINE]
      0x00af: PHI (r12v2 java.lang.String) = (r12v1 java.lang.String), (r12v8 java.lang.String) binds: [B:32:0x00ad, B:11:0x002c] A[DONT_GENERATE, DONT_INLINE]
      0x00af: PHI (r14v2 j83.q9) = (r14v1 j83.q9), (r14v6 j83.q9) binds: [B:32:0x00ad, B:11:0x002c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:35:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:46:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:52:0x00da  */
    /* JADX WARN: Code duplicated, block: B:54:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:60:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:62:0x0102  */
    /* JADX WARN: Code duplicated, block: B:64:0x0108  */
    /* JADX WARN: Code duplicated, block: B:66:0x0110  */
    /* JADX WARN: Code duplicated, block: B:76:0x0130  */
    /* JADX WARN: Code duplicated, block: B:82:0x0147  */
    /* JADX WARN: Code duplicated, block: B:85:0x0154 A[LOOP:1: B:84:0x0152->B:85:0x0154, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:88:0x0170 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:99:0x01bf A[PHI: r12
      0x01bf: PHI (r12v3 java.lang.String) = 
      (r12v2 java.lang.String)
      (r12v2 java.lang.String)
      (r12v2 java.lang.String)
      (r12v4 java.lang.String)
      (r12v4 java.lang.String)
     binds: [B:87:0x016e, B:88:0x0170, B:90:0x0176, B:94:0x0199, B:96:0x019f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0191, code lost:
    
        if (r3 != r5) goto L93;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object J(java.lang.String r12, j83.q8 r13, j83.q9 r14, j10.bg r15) {
        /*
            Method dump skipped, instruction units count: 483
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j83.qd.J(java.lang.String, j83.q8, j83.q9, j10.bg):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:84:0x01d9  */
    public final void K(xk xkVar, boolean z) {
        List list;
        q8 q8VarF;
        final jj jhVar;
        d54.cf cfVar;
        Object obj;
        q7 q7Var;
        if (((Boolean) this.D.invoke()).booleanValue()) {
            p90.cx cxVar = this.N;
            g12.z zVar = this.F;
            if ((cxVar == null || !cxVar.F()) && ((list = (List) this.M.getValue()) == null || !list.isEmpty())) {
                this.N = p90.b9.BF(zVar, null, 0, new i54.z(this), 3);
            }
            if (C().isEmpty() || (q8VarF = F()) == null) {
                return;
            }
            e59.h hVar = q8VarF.D;
            Iterator it = C().iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                jhVar = jg.CH;
                cfVar = this.C;
                if (!zHasNext) {
                    break;
                }
                q6 q6Var = (q6) it.next();
                ct8 ct8Var = q8VarF.H;
                String str = q6Var.B;
                HashSet hashSet = q6Var.G;
                if (ct8Var.D(str)) {
                    f60.db dbVar = (f60.db) cfVar.invoke(new k32.bp(q6Var.B));
                    if (dbVar != null) {
                        String str2 = q6Var.C;
                        if (str2 != null) {
                            jhVar = new jh(str2);
                        }
                        int i = jd.F;
                        final byte b = 2;
                        if (((Boolean) f60.dc.S(dbVar, new p69.g() { // from class: j83.jb
                            /* JADX WARN: Code duplicated, block: B:182:0x00b2 A[SYNTHETIC] */
                            /* JADX WARN: Code duplicated, block: B:189:0x00a0 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
                            /* JADX WARN: Code duplicated, block: B:38:0x0084  */
                            /* JADX WARN: Code duplicated, block: B:42:0x009c  */
                            /* JADX WARN: Code duplicated, block: B:45:0x00a6  */
                            /* JADX WARN: Code duplicated, block: B:57:0x00c8  */
                            @Override // p69.g
                            public final Object invoke(Object obj2) {
                                f88.k7 k7Var;
                                String str3;
                                f88.k7 k7Var2;
                                boolean z8;
                                int iOrdinal;
                                Collection<f88.tp> collectionValues;
                                f60.d8 d8Var;
                                f60.d8 d8Var2;
                                byte b44 = b;
                                jj jjVar = jhVar;
                                f60.db dbVar2 = (f60.db) obj2;
                                switch (b44) {
                                    case 0:
                                        String strH = jd.H(dbVar2, jjVar);
                                        if (strH == null) {
                                            return null;
                                        }
                                        f88.tp tpVar = (f88.tp) d98.fq.H(dbVar2.BC(), strH);
                                        f88.ts tsVar = tpVar != null ? tpVar.B : null;
                                        f88.tq tqVar = tsVar instanceof f88.tq ? (f88.tq) tsVar : null;
                                        if (tqVar == null || (k7Var = tqVar.B) == null) {
                                            return null;
                                        }
                                        String str4 = k7Var.KK;
                                        f88.k2 k2VarJ = jd.J(dbVar2, str4, str4);
                                        Object wcVar = null;
                                        if (!((Boolean) f60.dc.S(dbVar2, new j81.q1((byte) 9))).booleanValue()) {
                                            Collection collectionValues2 = dbVar2.BC().values();
                                            ArrayList arrayList = new ArrayList();
                                            Iterator it2 = collectionValues2.iterator();
                                            while (it2.hasNext()) {
                                                f88.ts tsVar2 = ((f88.tp) it2.next()).B;
                                                f88.tq tqVar2 = tsVar2 instanceof f88.tq ? (f88.tq) tsVar2 : null;
                                                if (tqVar2 != null) {
                                                    arrayList.add(tqVar2);
                                                }
                                            }
                                            ArrayList arrayList2 = new ArrayList();
                                            int size = arrayList.size();
                                            int i24 = 0;
                                            while (i24 < size) {
                                                Object obj3 = arrayList.get(i24);
                                                i24++;
                                                f88.k7 k7Var3 = ((f88.tq) obj3).B;
                                                if (!k7Var3.K2 && k7Var3.K9 == null) {
                                                    arrayList2.add(obj3);
                                                }
                                            }
                                            List<f88.tq> listDD = p52.b2.DD(arrayList2, new fs((byte) 3));
                                            ArrayList arrayList3 = new ArrayList();
                                            for (f88.tq tqVar3 : listDD) {
                                                f88.k2 k2VarJ2 = jd.J(dbVar2, str4, tqVar3.B.KK);
                                                p51.k kVar = k2VarJ2 != null ? new p51.k(new k32.d5(tqVar3.B.KK), k2VarJ2) : null;
                                                if (kVar != null) {
                                                    arrayList3.add(kVar);
                                                }
                                            }
                                            Map mapBQ = p52.bk.BQ(arrayList3);
                                            if (mapBQ.isEmpty()) {
                                                mapBQ = null;
                                            }
                                            if (mapBQ != null) {
                                                wcVar = new wd(mapBQ);
                                            }
                                        } else if (k2VarJ != null) {
                                            Collection collectionValues3 = dbVar2.BC().values();
                                            if ((collectionValues3 instanceof Collection) && collectionValues3.isEmpty()) {
                                                wcVar = new wc(str4, k2VarJ);
                                            } else {
                                                Iterator it3 = collectionValues3.iterator();
                                                while (true) {
                                                    if (it3.hasNext()) {
                                                        f88.tp tpVar2 = (f88.tp) it3.next();
                                                        if (jd.G(dbVar2, tpVar2, str4) && tpVar2.H != null) {
                                                            wcVar = wb.CH;
                                                        }
                                                    } else {
                                                        wcVar = new wc(str4, k2VarJ);
                                                    }
                                                }
                                            }
                                        }
                                        if (wcVar != null) {
                                            return wcVar;
                                        }
                                        f60.d4 d4VarDZ = dbVar2.DZ();
                                        if (d4VarDZ == null) {
                                            return null;
                                        }
                                        if (d4VarDZ.H) {
                                            d4VarDZ = null;
                                        }
                                        if (d4VarDZ == null || (str3 = d4VarDZ.B) == null) {
                                            return null;
                                        }
                                        k32.d5 d5Var = new k32.d5(str3);
                                        String str5 = d5Var.B;
                                        Collection collectionValues4 = dbVar2.BC().values();
                                        if ((collectionValues4 instanceof Collection) && collectionValues4.isEmpty()) {
                                            d5Var = null;
                                        } else {
                                            Iterator it4 = collectionValues4.iterator();
                                            while (true) {
                                                if (it4.hasNext()) {
                                                    f88.ts tsVar3 = ((f88.tp) it4.next()).B;
                                                    f88.tq tqVar4 = tsVar3 instanceof f88.tq ? (f88.tq) tsVar3 : null;
                                                    if (tqVar4 == null || (k7Var2 = tqVar4.B) == null || !k7Var2.B52() || k7Var2.K2 || k7Var2.K9 != null || !p70.q.H(k7Var2.KK, str5)) {
                                                    }
                                                } else {
                                                    d5Var = null;
                                                }
                                            }
                                        }
                                        String str6 = d5Var != null ? d5Var.B : null;
                                        if (str6 != null) {
                                            return new w9(str6);
                                        }
                                        return null;
                                    case 1:
                                        boolean z10 = false;
                                        if (!q33.k.BB(q33.k.B6(dbVar2))) {
                                            String strH2 = jd.H(dbVar2, jjVar);
                                            if ((strH2 != null ? jd.B(dbVar2, strH2) : null) == j9.CH) {
                                                z10 = true;
                                            }
                                        }
                                        return Boolean.valueOf(z10);
                                    case 2:
                                        String strH3 = jd.H(dbVar2, jjVar);
                                        j9 j9VarB = strH3 != null ? jd.B(dbVar2, strH3) : null;
                                        if (j9VarB == null || (iOrdinal = j9VarB.ordinal()) == 1) {
                                            z8 = false;
                                        } else if (iOrdinal == 2) {
                                            f87.k kVarB6 = q33.k.B6(dbVar2);
                                            if (!q33.k.BB(kVarB6) || (kVarB6 instanceof f87.h)) {
                                                z8 = false;
                                            } else {
                                                collectionValues = dbVar2.BC().values();
                                                z8 = true;
                                                if ((collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
                                                    for (f88.tp tpVar3 : collectionValues) {
                                                        if (tpVar3.J() && tpVar3.B7 == null && tpVar3.B8 == null && ((d8Var = tpVar3.BJ) == null || (d8Var instanceof f60.d5))) {
                                                            if (tpVar3.D()) {
                                                                z8 = false;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            collectionValues = dbVar2.BC().values();
                                            z8 = true;
                                            if (collectionValues instanceof Collection) {
                                                while (r4.hasNext()) {
                                                    if (tpVar3.J()) {
                                                    }
                                                }
                                            } else {
                                                while (r4.hasNext()) {
                                                    if (tpVar3.J()) {
                                                    }
                                                }
                                            }
                                        }
                                        return Boolean.valueOf(z8);
                                    default:
                                        String strH4 = jd.H(dbVar2, jjVar);
                                        p83.l lVarBC = dbVar2.BC();
                                        boolean z11 = true;
                                        if (!lVarBC.isEmpty()) {
                                            for (Map.Entry entry : lVarBC.entrySet()) {
                                                String str7 = ((k32.d5) entry.getKey()).B;
                                                f88.tp tpVar4 = (f88.tp) entry.getValue();
                                                if (!(strH4 != null ? p70.q.H(str7, strH4) : false) && (tpVar4.B instanceof f88.tq) && tpVar4.B8 == null && tpVar4.B7 == null && ((d8Var2 = tpVar4.BJ) == null || (d8Var2 instanceof f60.d5))) {
                                                    z11 = false;
                                                }
                                            }
                                        }
                                        return Boolean.valueOf(z11);
                                }
                            }
                        })).booleanValue()) {
                            hashSet.add(xkVar);
                        }
                    }
                } else {
                    hashSet.clear();
                }
            }
            List listC = C();
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : listC) {
                q6 q6Var2 = (q6) obj2;
                boolean z8 = q6Var2.F;
                String str3 = q6Var2.B;
                if (z8 || hVar.T(str3)) {
                    if (!q8VarF.C.B(str3)) {
                        arrayList.add(obj2);
                    }
                }
            }
            if (arrayList.isEmpty()) {
                return;
            }
            N(p52.b2.CX(C(), arrayList));
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i24 = 0;
            while (i24 < size) {
                Object obj3 = arrayList.get(i24);
                i24++;
                q6 q6Var3 = (q6) obj3;
                q6Var3.H = z;
                String str4 = q6Var3.B;
                if (hVar.T(str4)) {
                    String str5 = q6Var3.C;
                    final jj jhVar2 = jhVar;
                    if (str5 != null) {
                        jhVar2 = new jh(str5);
                    }
                    f60.db dbVar2 = (f60.db) cfVar.invoke(new k32.bp(str4));
                    if (dbVar2 != null) {
                        int i39 = jd.F;
                        final byte b44 = 1;
                        if (!((Boolean) f60.dc.S(dbVar2, new p69.g() { // from class: j83.jb
                            /* JADX WARN: Code duplicated, block: B:182:0x00b2 A[SYNTHETIC] */
                            /* JADX WARN: Code duplicated, block: B:189:0x00a0 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
                            /* JADX WARN: Code duplicated, block: B:38:0x0084  */
                            /* JADX WARN: Code duplicated, block: B:42:0x009c  */
                            /* JADX WARN: Code duplicated, block: B:45:0x00a6  */
                            /* JADX WARN: Code duplicated, block: B:57:0x00c8  */
                            @Override // p69.g
                            public final Object invoke(Object obj4) {
                                f88.k7 k7Var;
                                String str6;
                                f88.k7 k7Var2;
                                boolean z10;
                                int iOrdinal;
                                Collection<f88.tp> collectionValues;
                                f60.d8 d8Var;
                                f60.d8 d8Var2;
                                byte b410 = b44;
                                jj jjVar = jhVar2;
                                f60.db dbVar3 = (f60.db) obj4;
                                switch (b410) {
                                    case 0:
                                        String strH = jd.H(dbVar3, jjVar);
                                        if (strH == null) {
                                            return null;
                                        }
                                        f88.tp tpVar = (f88.tp) d98.fq.H(dbVar3.BC(), strH);
                                        f88.ts tsVar = tpVar != null ? tpVar.B : null;
                                        f88.tq tqVar = tsVar instanceof f88.tq ? (f88.tq) tsVar : null;
                                        if (tqVar == null || (k7Var = tqVar.B) == null) {
                                            return null;
                                        }
                                        String str7 = k7Var.KK;
                                        f88.k2 k2VarJ = jd.J(dbVar3, str7, str7);
                                        Object wcVar = null;
                                        if (!((Boolean) f60.dc.S(dbVar3, new j81.q1((byte) 9))).booleanValue()) {
                                            Collection collectionValues2 = dbVar3.BC().values();
                                            ArrayList arrayList3 = new ArrayList();
                                            Iterator it2 = collectionValues2.iterator();
                                            while (it2.hasNext()) {
                                                f88.ts tsVar2 = ((f88.tp) it2.next()).B;
                                                f88.tq tqVar2 = tsVar2 instanceof f88.tq ? (f88.tq) tsVar2 : null;
                                                if (tqVar2 != null) {
                                                    arrayList3.add(tqVar2);
                                                }
                                            }
                                            ArrayList arrayList4 = new ArrayList();
                                            int size2 = arrayList3.size();
                                            int i210 = 0;
                                            while (i210 < size2) {
                                                Object obj5 = arrayList3.get(i210);
                                                i210++;
                                                f88.k7 k7Var3 = ((f88.tq) obj5).B;
                                                if (!k7Var3.K2 && k7Var3.K9 == null) {
                                                    arrayList4.add(obj5);
                                                }
                                            }
                                            List<f88.tq> listDD = p52.b2.DD(arrayList4, new fs((byte) 3));
                                            ArrayList arrayList5 = new ArrayList();
                                            for (f88.tq tqVar3 : listDD) {
                                                f88.k2 k2VarJ2 = jd.J(dbVar3, str7, tqVar3.B.KK);
                                                p51.k kVar = k2VarJ2 != null ? new p51.k(new k32.d5(tqVar3.B.KK), k2VarJ2) : null;
                                                if (kVar != null) {
                                                    arrayList5.add(kVar);
                                                }
                                            }
                                            Map mapBQ = p52.bk.BQ(arrayList5);
                                            if (mapBQ.isEmpty()) {
                                                mapBQ = null;
                                            }
                                            if (mapBQ != null) {
                                                wcVar = new wd(mapBQ);
                                            }
                                        } else if (k2VarJ != null) {
                                            Collection collectionValues3 = dbVar3.BC().values();
                                            if ((collectionValues3 instanceof Collection) && collectionValues3.isEmpty()) {
                                                wcVar = new wc(str7, k2VarJ);
                                            } else {
                                                Iterator it3 = collectionValues3.iterator();
                                                while (true) {
                                                    if (it3.hasNext()) {
                                                        f88.tp tpVar2 = (f88.tp) it3.next();
                                                        if (jd.G(dbVar3, tpVar2, str7) && tpVar2.H != null) {
                                                            wcVar = wb.CH;
                                                        }
                                                    } else {
                                                        wcVar = new wc(str7, k2VarJ);
                                                    }
                                                }
                                            }
                                        }
                                        if (wcVar != null) {
                                            return wcVar;
                                        }
                                        f60.d4 d4VarDZ = dbVar3.DZ();
                                        if (d4VarDZ == null) {
                                            return null;
                                        }
                                        if (d4VarDZ.H) {
                                            d4VarDZ = null;
                                        }
                                        if (d4VarDZ == null || (str6 = d4VarDZ.B) == null) {
                                            return null;
                                        }
                                        k32.d5 d5Var = new k32.d5(str6);
                                        String str8 = d5Var.B;
                                        Collection collectionValues4 = dbVar3.BC().values();
                                        if ((collectionValues4 instanceof Collection) && collectionValues4.isEmpty()) {
                                            d5Var = null;
                                        } else {
                                            Iterator it4 = collectionValues4.iterator();
                                            while (true) {
                                                if (it4.hasNext()) {
                                                    f88.ts tsVar3 = ((f88.tp) it4.next()).B;
                                                    f88.tq tqVar4 = tsVar3 instanceof f88.tq ? (f88.tq) tsVar3 : null;
                                                    if (tqVar4 == null || (k7Var2 = tqVar4.B) == null || !k7Var2.B52() || k7Var2.K2 || k7Var2.K9 != null || !p70.q.H(k7Var2.KK, str8)) {
                                                    }
                                                } else {
                                                    d5Var = null;
                                                }
                                            }
                                        }
                                        String str9 = d5Var != null ? d5Var.B : null;
                                        if (str9 != null) {
                                            return new w9(str9);
                                        }
                                        return null;
                                    case 1:
                                        boolean z11 = false;
                                        if (!q33.k.BB(q33.k.B6(dbVar3))) {
                                            String strH2 = jd.H(dbVar3, jjVar);
                                            if ((strH2 != null ? jd.B(dbVar3, strH2) : null) == j9.CH) {
                                                z11 = true;
                                            }
                                        }
                                        return Boolean.valueOf(z11);
                                    case 2:
                                        String strH3 = jd.H(dbVar3, jjVar);
                                        j9 j9VarB = strH3 != null ? jd.B(dbVar3, strH3) : null;
                                        if (j9VarB == null || (iOrdinal = j9VarB.ordinal()) == 1) {
                                            z10 = false;
                                        } else if (iOrdinal == 2) {
                                            f87.k kVarB6 = q33.k.B6(dbVar3);
                                            if (!q33.k.BB(kVarB6) || (kVarB6 instanceof f87.h)) {
                                                z10 = false;
                                            } else {
                                                collectionValues = dbVar3.BC().values();
                                                z10 = true;
                                                if ((collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
                                                    for (f88.tp tpVar3 : collectionValues) {
                                                        if (tpVar3.J() && tpVar3.B7 == null && tpVar3.B8 == null && ((d8Var = tpVar3.BJ) == null || (d8Var instanceof f60.d5))) {
                                                            if (tpVar3.D()) {
                                                                z10 = false;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            collectionValues = dbVar3.BC().values();
                                            z10 = true;
                                            if (collectionValues instanceof Collection) {
                                                while (r4.hasNext()) {
                                                    if (tpVar3.J()) {
                                                    }
                                                }
                                            } else {
                                                while (r4.hasNext()) {
                                                    if (tpVar3.J()) {
                                                    }
                                                }
                                            }
                                        }
                                        return Boolean.valueOf(z10);
                                    default:
                                        String strH4 = jd.H(dbVar3, jjVar);
                                        p83.l lVarBC = dbVar3.BC();
                                        boolean z12 = true;
                                        if (!lVarBC.isEmpty()) {
                                            for (Map.Entry entry : lVarBC.entrySet()) {
                                                String str10 = ((k32.d5) entry.getKey()).B;
                                                f88.tp tpVar4 = (f88.tp) entry.getValue();
                                                if (!(strH4 != null ? p70.q.H(str10, strH4) : false) && (tpVar4.B instanceof f88.tq) && tpVar4.B8 == null && tpVar4.B7 == null && ((d8Var2 = tpVar4.BJ) == null || (d8Var2 instanceof f60.d5))) {
                                                    z12 = false;
                                                }
                                            }
                                        }
                                        return Boolean.valueOf(z12);
                                }
                            }
                        })).booleanValue() || R(str4)) {
                            dbVar2 = null;
                        }
                        if (dbVar2 != null) {
                            k32.fc fcVarBR = dbVar2.BR();
                            q6Var3.J = k26.h.B6(fcVarBR != null ? fcVarBR.B : null);
                            final byte b56 = 3;
                            if (!((Boolean) f60.dc.S(dbVar2, new p69.g() { // from class: j83.jb
                                /* JADX WARN: Code duplicated, block: B:182:0x00b2 A[SYNTHETIC] */
                                /* JADX WARN: Code duplicated, block: B:189:0x00a0 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
                                /* JADX WARN: Code duplicated, block: B:38:0x0084  */
                                /* JADX WARN: Code duplicated, block: B:42:0x009c  */
                                /* JADX WARN: Code duplicated, block: B:45:0x00a6  */
                                /* JADX WARN: Code duplicated, block: B:57:0x00c8  */
                                @Override // p69.g
                                public final Object invoke(Object obj4) {
                                    f88.k7 k7Var;
                                    String str6;
                                    f88.k7 k7Var2;
                                    boolean z10;
                                    int iOrdinal;
                                    Collection<f88.tp> collectionValues;
                                    f60.d8 d8Var;
                                    f60.d8 d8Var2;
                                    byte b410 = b56;
                                    jj jjVar = jhVar2;
                                    f60.db dbVar3 = (f60.db) obj4;
                                    switch (b410) {
                                        case 0:
                                            String strH = jd.H(dbVar3, jjVar);
                                            if (strH == null) {
                                                return null;
                                            }
                                            f88.tp tpVar = (f88.tp) d98.fq.H(dbVar3.BC(), strH);
                                            f88.ts tsVar = tpVar != null ? tpVar.B : null;
                                            f88.tq tqVar = tsVar instanceof f88.tq ? (f88.tq) tsVar : null;
                                            if (tqVar == null || (k7Var = tqVar.B) == null) {
                                                return null;
                                            }
                                            String str7 = k7Var.KK;
                                            f88.k2 k2VarJ = jd.J(dbVar3, str7, str7);
                                            Object wcVar = null;
                                            if (!((Boolean) f60.dc.S(dbVar3, new j81.q1((byte) 9))).booleanValue()) {
                                                Collection collectionValues2 = dbVar3.BC().values();
                                                ArrayList arrayList3 = new ArrayList();
                                                Iterator it2 = collectionValues2.iterator();
                                                while (it2.hasNext()) {
                                                    f88.ts tsVar2 = ((f88.tp) it2.next()).B;
                                                    f88.tq tqVar2 = tsVar2 instanceof f88.tq ? (f88.tq) tsVar2 : null;
                                                    if (tqVar2 != null) {
                                                        arrayList3.add(tqVar2);
                                                    }
                                                }
                                                ArrayList arrayList4 = new ArrayList();
                                                int size2 = arrayList3.size();
                                                int i210 = 0;
                                                while (i210 < size2) {
                                                    Object obj5 = arrayList3.get(i210);
                                                    i210++;
                                                    f88.k7 k7Var3 = ((f88.tq) obj5).B;
                                                    if (!k7Var3.K2 && k7Var3.K9 == null) {
                                                        arrayList4.add(obj5);
                                                    }
                                                }
                                                List<f88.tq> listDD = p52.b2.DD(arrayList4, new fs((byte) 3));
                                                ArrayList arrayList5 = new ArrayList();
                                                for (f88.tq tqVar3 : listDD) {
                                                    f88.k2 k2VarJ2 = jd.J(dbVar3, str7, tqVar3.B.KK);
                                                    p51.k kVar = k2VarJ2 != null ? new p51.k(new k32.d5(tqVar3.B.KK), k2VarJ2) : null;
                                                    if (kVar != null) {
                                                        arrayList5.add(kVar);
                                                    }
                                                }
                                                Map mapBQ = p52.bk.BQ(arrayList5);
                                                if (mapBQ.isEmpty()) {
                                                    mapBQ = null;
                                                }
                                                if (mapBQ != null) {
                                                    wcVar = new wd(mapBQ);
                                                }
                                            } else if (k2VarJ != null) {
                                                Collection collectionValues3 = dbVar3.BC().values();
                                                if ((collectionValues3 instanceof Collection) && collectionValues3.isEmpty()) {
                                                    wcVar = new wc(str7, k2VarJ);
                                                } else {
                                                    Iterator it3 = collectionValues3.iterator();
                                                    while (true) {
                                                        if (it3.hasNext()) {
                                                            f88.tp tpVar2 = (f88.tp) it3.next();
                                                            if (jd.G(dbVar3, tpVar2, str7) && tpVar2.H != null) {
                                                                wcVar = wb.CH;
                                                            }
                                                        } else {
                                                            wcVar = new wc(str7, k2VarJ);
                                                        }
                                                    }
                                                }
                                            }
                                            if (wcVar != null) {
                                                return wcVar;
                                            }
                                            f60.d4 d4VarDZ = dbVar3.DZ();
                                            if (d4VarDZ == null) {
                                                return null;
                                            }
                                            if (d4VarDZ.H) {
                                                d4VarDZ = null;
                                            }
                                            if (d4VarDZ == null || (str6 = d4VarDZ.B) == null) {
                                                return null;
                                            }
                                            k32.d5 d5Var = new k32.d5(str6);
                                            String str8 = d5Var.B;
                                            Collection collectionValues4 = dbVar3.BC().values();
                                            if ((collectionValues4 instanceof Collection) && collectionValues4.isEmpty()) {
                                                d5Var = null;
                                            } else {
                                                Iterator it4 = collectionValues4.iterator();
                                                while (true) {
                                                    if (it4.hasNext()) {
                                                        f88.ts tsVar3 = ((f88.tp) it4.next()).B;
                                                        f88.tq tqVar4 = tsVar3 instanceof f88.tq ? (f88.tq) tsVar3 : null;
                                                        if (tqVar4 == null || (k7Var2 = tqVar4.B) == null || !k7Var2.B52() || k7Var2.K2 || k7Var2.K9 != null || !p70.q.H(k7Var2.KK, str8)) {
                                                        }
                                                    } else {
                                                        d5Var = null;
                                                    }
                                                }
                                            }
                                            String str9 = d5Var != null ? d5Var.B : null;
                                            if (str9 != null) {
                                                return new w9(str9);
                                            }
                                            return null;
                                        case 1:
                                            boolean z11 = false;
                                            if (!q33.k.BB(q33.k.B6(dbVar3))) {
                                                String strH2 = jd.H(dbVar3, jjVar);
                                                if ((strH2 != null ? jd.B(dbVar3, strH2) : null) == j9.CH) {
                                                    z11 = true;
                                                }
                                            }
                                            return Boolean.valueOf(z11);
                                        case 2:
                                            String strH3 = jd.H(dbVar3, jjVar);
                                            j9 j9VarB = strH3 != null ? jd.B(dbVar3, strH3) : null;
                                            if (j9VarB == null || (iOrdinal = j9VarB.ordinal()) == 1) {
                                                z10 = false;
                                            } else if (iOrdinal == 2) {
                                                f87.k kVarB6 = q33.k.B6(dbVar3);
                                                if (!q33.k.BB(kVarB6) || (kVarB6 instanceof f87.h)) {
                                                    z10 = false;
                                                } else {
                                                    collectionValues = dbVar3.BC().values();
                                                    z10 = true;
                                                    if ((collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
                                                        for (f88.tp tpVar3 : collectionValues) {
                                                            if (tpVar3.J() && tpVar3.B7 == null && tpVar3.B8 == null && ((d8Var = tpVar3.BJ) == null || (d8Var instanceof f60.d5))) {
                                                                if (tpVar3.D()) {
                                                                    z10 = false;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            } else {
                                                collectionValues = dbVar3.BC().values();
                                                z10 = true;
                                                if (collectionValues instanceof Collection) {
                                                    while (r4.hasNext()) {
                                                        if (tpVar3.J()) {
                                                        }
                                                    }
                                                } else {
                                                    while (r4.hasNext()) {
                                                        if (tpVar3.J()) {
                                                        }
                                                    }
                                                }
                                            }
                                            return Boolean.valueOf(z10);
                                        default:
                                            String strH4 = jd.H(dbVar3, jjVar);
                                            p83.l lVarBC = dbVar3.BC();
                                            boolean z12 = true;
                                            if (!lVarBC.isEmpty()) {
                                                for (Map.Entry entry : lVarBC.entrySet()) {
                                                    String str10 = ((k32.d5) entry.getKey()).B;
                                                    f88.tp tpVar4 = (f88.tp) entry.getValue();
                                                    if (!(strH4 != null ? p70.q.H(str10, strH4) : false) && (tpVar4.B instanceof f88.tq) && tpVar4.B8 == null && tpVar4.B7 == null && ((d8Var2 = tpVar4.BJ) == null || (d8Var2 instanceof f60.d5))) {
                                                        z12 = false;
                                                    }
                                                }
                                            }
                                            return Boolean.valueOf(z12);
                                    }
                                }
                            })).booleanValue()) {
                                q6Var3.G.clear();
                            }
                            final byte b78 = 0;
                            wg wgVar = (wg) f60.dc.S(dbVar2, new p69.g() { // from class: j83.jb
                                /* JADX WARN: Code duplicated, block: B:182:0x00b2 A[SYNTHETIC] */
                                /* JADX WARN: Code duplicated, block: B:189:0x00a0 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
                                /* JADX WARN: Code duplicated, block: B:38:0x0084  */
                                /* JADX WARN: Code duplicated, block: B:42:0x009c  */
                                /* JADX WARN: Code duplicated, block: B:45:0x00a6  */
                                /* JADX WARN: Code duplicated, block: B:57:0x00c8  */
                                @Override // p69.g
                                public final Object invoke(Object obj4) {
                                    f88.k7 k7Var;
                                    String str6;
                                    f88.k7 k7Var2;
                                    boolean z10;
                                    int iOrdinal;
                                    Collection<f88.tp> collectionValues;
                                    f60.d8 d8Var;
                                    f60.d8 d8Var2;
                                    byte b410 = b78;
                                    jj jjVar = jhVar2;
                                    f60.db dbVar3 = (f60.db) obj4;
                                    switch (b410) {
                                        case 0:
                                            String strH = jd.H(dbVar3, jjVar);
                                            if (strH == null) {
                                                return null;
                                            }
                                            f88.tp tpVar = (f88.tp) d98.fq.H(dbVar3.BC(), strH);
                                            f88.ts tsVar = tpVar != null ? tpVar.B : null;
                                            f88.tq tqVar = tsVar instanceof f88.tq ? (f88.tq) tsVar : null;
                                            if (tqVar == null || (k7Var = tqVar.B) == null) {
                                                return null;
                                            }
                                            String str7 = k7Var.KK;
                                            f88.k2 k2VarJ = jd.J(dbVar3, str7, str7);
                                            Object wcVar = null;
                                            if (!((Boolean) f60.dc.S(dbVar3, new j81.q1((byte) 9))).booleanValue()) {
                                                Collection collectionValues2 = dbVar3.BC().values();
                                                ArrayList arrayList3 = new ArrayList();
                                                Iterator it2 = collectionValues2.iterator();
                                                while (it2.hasNext()) {
                                                    f88.ts tsVar2 = ((f88.tp) it2.next()).B;
                                                    f88.tq tqVar2 = tsVar2 instanceof f88.tq ? (f88.tq) tsVar2 : null;
                                                    if (tqVar2 != null) {
                                                        arrayList3.add(tqVar2);
                                                    }
                                                }
                                                ArrayList arrayList4 = new ArrayList();
                                                int size2 = arrayList3.size();
                                                int i210 = 0;
                                                while (i210 < size2) {
                                                    Object obj5 = arrayList3.get(i210);
                                                    i210++;
                                                    f88.k7 k7Var3 = ((f88.tq) obj5).B;
                                                    if (!k7Var3.K2 && k7Var3.K9 == null) {
                                                        arrayList4.add(obj5);
                                                    }
                                                }
                                                List<f88.tq> listDD = p52.b2.DD(arrayList4, new fs((byte) 3));
                                                ArrayList arrayList5 = new ArrayList();
                                                for (f88.tq tqVar3 : listDD) {
                                                    f88.k2 k2VarJ2 = jd.J(dbVar3, str7, tqVar3.B.KK);
                                                    p51.k kVar = k2VarJ2 != null ? new p51.k(new k32.d5(tqVar3.B.KK), k2VarJ2) : null;
                                                    if (kVar != null) {
                                                        arrayList5.add(kVar);
                                                    }
                                                }
                                                Map mapBQ = p52.bk.BQ(arrayList5);
                                                if (mapBQ.isEmpty()) {
                                                    mapBQ = null;
                                                }
                                                if (mapBQ != null) {
                                                    wcVar = new wd(mapBQ);
                                                }
                                            } else if (k2VarJ != null) {
                                                Collection collectionValues3 = dbVar3.BC().values();
                                                if ((collectionValues3 instanceof Collection) && collectionValues3.isEmpty()) {
                                                    wcVar = new wc(str7, k2VarJ);
                                                } else {
                                                    Iterator it3 = collectionValues3.iterator();
                                                    while (true) {
                                                        if (it3.hasNext()) {
                                                            f88.tp tpVar2 = (f88.tp) it3.next();
                                                            if (jd.G(dbVar3, tpVar2, str7) && tpVar2.H != null) {
                                                                wcVar = wb.CH;
                                                            }
                                                        } else {
                                                            wcVar = new wc(str7, k2VarJ);
                                                        }
                                                    }
                                                }
                                            }
                                            if (wcVar != null) {
                                                return wcVar;
                                            }
                                            f60.d4 d4VarDZ = dbVar3.DZ();
                                            if (d4VarDZ == null) {
                                                return null;
                                            }
                                            if (d4VarDZ.H) {
                                                d4VarDZ = null;
                                            }
                                            if (d4VarDZ == null || (str6 = d4VarDZ.B) == null) {
                                                return null;
                                            }
                                            k32.d5 d5Var = new k32.d5(str6);
                                            String str8 = d5Var.B;
                                            Collection collectionValues4 = dbVar3.BC().values();
                                            if ((collectionValues4 instanceof Collection) && collectionValues4.isEmpty()) {
                                                d5Var = null;
                                            } else {
                                                Iterator it4 = collectionValues4.iterator();
                                                while (true) {
                                                    if (it4.hasNext()) {
                                                        f88.ts tsVar3 = ((f88.tp) it4.next()).B;
                                                        f88.tq tqVar4 = tsVar3 instanceof f88.tq ? (f88.tq) tsVar3 : null;
                                                        if (tqVar4 == null || (k7Var2 = tqVar4.B) == null || !k7Var2.B52() || k7Var2.K2 || k7Var2.K9 != null || !p70.q.H(k7Var2.KK, str8)) {
                                                        }
                                                    } else {
                                                        d5Var = null;
                                                    }
                                                }
                                            }
                                            String str9 = d5Var != null ? d5Var.B : null;
                                            if (str9 != null) {
                                                return new w9(str9);
                                            }
                                            return null;
                                        case 1:
                                            boolean z11 = false;
                                            if (!q33.k.BB(q33.k.B6(dbVar3))) {
                                                String strH2 = jd.H(dbVar3, jjVar);
                                                if ((strH2 != null ? jd.B(dbVar3, strH2) : null) == j9.CH) {
                                                    z11 = true;
                                                }
                                            }
                                            return Boolean.valueOf(z11);
                                        case 2:
                                            String strH3 = jd.H(dbVar3, jjVar);
                                            j9 j9VarB = strH3 != null ? jd.B(dbVar3, strH3) : null;
                                            if (j9VarB == null || (iOrdinal = j9VarB.ordinal()) == 1) {
                                                z10 = false;
                                            } else if (iOrdinal == 2) {
                                                f87.k kVarB6 = q33.k.B6(dbVar3);
                                                if (!q33.k.BB(kVarB6) || (kVarB6 instanceof f87.h)) {
                                                    z10 = false;
                                                } else {
                                                    collectionValues = dbVar3.BC().values();
                                                    z10 = true;
                                                    if ((collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
                                                        for (f88.tp tpVar3 : collectionValues) {
                                                            if (tpVar3.J() && tpVar3.B7 == null && tpVar3.B8 == null && ((d8Var = tpVar3.BJ) == null || (d8Var instanceof f60.d5))) {
                                                                if (tpVar3.D()) {
                                                                    z10 = false;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            } else {
                                                collectionValues = dbVar3.BC().values();
                                                z10 = true;
                                                if (collectionValues instanceof Collection) {
                                                    while (r4.hasNext()) {
                                                        if (tpVar3.J()) {
                                                        }
                                                    }
                                                } else {
                                                    while (r4.hasNext()) {
                                                        if (tpVar3.J()) {
                                                        }
                                                    }
                                                }
                                            }
                                            return Boolean.valueOf(z10);
                                        default:
                                            String strH4 = jd.H(dbVar3, jjVar);
                                            p83.l lVarBC = dbVar3.BC();
                                            boolean z12 = true;
                                            if (!lVarBC.isEmpty()) {
                                                for (Map.Entry entry : lVarBC.entrySet()) {
                                                    String str10 = ((k32.d5) entry.getKey()).B;
                                                    f88.tp tpVar4 = (f88.tp) entry.getValue();
                                                    if (!(strH4 != null ? p70.q.H(str10, strH4) : false) && (tpVar4.B instanceof f88.tq) && tpVar4.B8 == null && tpVar4.B7 == null && ((d8Var2 = tpVar4.BJ) == null || (d8Var2 instanceof f60.d5))) {
                                                        z12 = false;
                                                    }
                                                }
                                            }
                                            return Boolean.valueOf(z12);
                                    }
                                }
                            });
                            if (p70.q.H(wgVar, wb.CH)) {
                                q7Var = null;
                            } else if (wgVar instanceof wd) {
                                q7Var = new q7(q6Var3, (wf) wgVar, false, 28);
                            } else if ((wgVar instanceof wc) || (wgVar instanceof w9)) {
                                if (!q6Var3.D && !jhVar2.equals(jhVar)) {
                                    wgVar = null;
                                }
                                q7Var = new q7(q6Var3, (wf) wgVar, ((Boolean) f60.dc.S(dbVar2, new j81.q1((byte) 9))).booleanValue(), 24);
                            } else {
                                if (wgVar != null) {
                                    o80.k.X();
                                    return;
                                }
                                q7Var = new q7(q6Var3, null, ((Boolean) f60.dc.S(dbVar2, new j81.q1((byte) 9))).booleanValue(), 24);
                            }
                        } else {
                            q7Var = null;
                        }
                    } else {
                        q7Var = null;
                    }
                } else {
                    q7Var = new q7(q6Var3, null, false, 12);
                }
                if (q7Var != null) {
                    arrayList2.add(q7Var);
                }
            }
            P(p52.b2.CZ(D(), arrayList2));
            int size2 = arrayList.size();
            int i100 = 0;
            while (i100 < size2) {
                Object obj4 = arrayList.get(i100);
                i100++;
                q6 q6Var4 = (q6) obj4;
                if (cfVar.invoke(new k32.bp(q6Var4.B)) != null) {
                    if (!arrayList2.isEmpty()) {
                        int size3 = arrayList2.size();
                        int i101 = 0;
                        do {
                            if (i101 < size3) {
                                obj = arrayList2.get(i101);
                                i101++;
                            }
                        } while (((q7) obj).B != q6Var4);
                    }
                    p90.b9.BF(zVar, null, 0, new j80.d7(this, q6Var4, (byte) 19), 3);
                    break;
                }
            }
        }
    }

    public final Object L(String str, qc qcVar) {
        e59.h hVar;
        p51.j.F(qcVar.CJ);
        byte b = qcVar.CL;
        p51.b2 b2Var = p51.b2.B;
        p59.b bVar = p59.b.CF;
        int i = 2;
        p58.f fVar = null;
        if (b == 0) {
            q8 q8VarF = F();
            if (q8VarF != null) {
                hVar = q8VarF.D;
                p93.b5 b5Var = new p93.b5(hVar.BV, new d54.hq((byte) 27, i, fVar));
                i98.dq dqVar = new i98.dq(this, str, hVar, (byte) 21);
                qcVar.CG = str;
                qcVar.CH = hVar;
                qcVar.CL = (byte) 1;
                if (p93.v.B7(b5Var, dqVar, qcVar) != bVar) {
                }
            }
        }
        hVar = qcVar.CH;
        str = qcVar.CG;
        if (b != 1) {
            return b2Var;
        }
        if (!hVar.Z(str) && !hVar.R(str)) {
            return b2Var;
        }
        qcVar.CG = null;
        qcVar.CH = null;
        qcVar.CL = (byte) 2;
        return this.B.J(str, qcVar) == bVar ? bVar : b2Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x006c, code lost:
    
        if (r8.B(r9, new f16.bn4(r8, r10, 5)) == r4) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object M(java.lang.String r9, j83.qc r10) {
        /*
            r8 = this;
            java.lang.Object r0 = r10.CJ
            p51.j.F(r0)
            byte r0 = r10.CL
            p59.b r4 = p59.b.CF
            r2 = 2
            r5 = 1
            if (r0 == 0) goto L14
            e59.h r3 = r10.CH
            java.lang.String r9 = r10.CG
            if (r0 == r5) goto L3b
            goto L6f
        L14:
            j83.q8 r0 = r8.F()
            if (r0 == 0) goto L78
            e59.h r3 = r0.D
            j49.d3 r0 = new j49.d3
            r1 = 28
            r0.<init>(r8, r9, r3, r1)
            p93.cg r0 = h9.j.BX(r0)
            j46.z r1 = new j46.z
            r6 = 23
            r7 = 0
            r1.<init>(r6, r2, r7)
            r10.CG = r9
            r10.CH = r3
            r10.CL = r5
            java.lang.Object r0 = p93.v.B7(r0, r1, r10)
            if (r0 == r4) goto L6e
        L3b:
            boolean r0 = r8.G(r9)
            if (r0 == 0) goto L6f
            boolean r0 = r3.X(r9)
            if (r0 == 0) goto L6f
            boolean r0 = r3.R(r9)
            if (r0 != 0) goto L6f
            k32.bp r0 = new k32.bp
            r0.<init>(r9)
            java.util.HashSet r1 = r8.P
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto L6f
            r10.CG = r9
            r10.CH = r3
            r10.CL = r2
            f16.bn4 r0 = new f16.bn4
            j81.p1 r8 = r8.B
            r1 = 5
            r0.<init>(r8, r10, r1)
            java.lang.Object r0 = r8.B(r9, r0)
            if (r0 != r4) goto L6f
        L6e:
            return r4
        L6f:
            boolean r0 = r3.T(r9)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L78:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: j83.qd.M(java.lang.String, j83.qc):java.lang.Object");
    }

    public final void N(List list) {
        this.J.setValue(list);
    }

    public final void P(List list) {
        this.K.setValue(list);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x006f  */
    public final void Q(String str) {
        Object next;
        Object next2;
        boolean z;
        if (((Boolean) this.D.invoke()).booleanValue()) {
            Iterator it = D().iterator();
            while (true) {
                next = null;
                if (!it.hasNext()) {
                    break;
                }
                next = it.next();
                q7 q7Var = (q7) next;
                if (p70.q.H(q7Var.B.B, str) && !this.L.contains(q7Var)) {
                    break;
                }
            }
            q7 q7Var2 = (q7) next;
            if (q7Var2 != null) {
                P(p52.b2.CW(D(), q7Var2));
                N(p52.b2.D0(C(), q7Var2.B));
                return;
            }
            if (!G(str)) {
                List listC = C();
                q8 q8VarF = F();
                if (q8VarF != null) {
                    z = q8VarF.C.B(str);
                }
                N(p52.b2.D0(listC, new q6(str, null, false, z)));
                p90.b9.BF(this.F, null, 0, new j03.b6(this, str, (byte) 18), 3);
                return;
            }
            Iterator it2 = C().iterator();
            while (true) {
                next2 = null;
                if (!it2.hasNext()) {
                    break;
                }
                next2 = it2.next();
                q6 q6Var = (q6) next2;
                if (p70.q.H(q6Var.B, str) && !q6Var.F) {
                    break;
                }
            }
            q6 q6Var2 = (q6) next2;
            if (q6Var2 != null) {
                q8 q8VarF2 = F();
                if (q8VarF2 == null || !q8VarF2.C.B(str)) {
                    q6Var2 = null;
                }
                if (q6Var2 != null) {
                    N(p52.b2.D0(p52.b2.CW(C(), q6Var2), new q6(str, q6Var2.C, q6Var2.D, true)));
                }
            }
        }
    }

    public final boolean R(String str) {
        f60.db dbVar = (f60.db) this.C.invoke(new k32.bp(str));
        return dbVar != null && ((Boolean) f60.dc.S(dbVar, new j81.q1((byte) 12))).booleanValue();
    }

    public final void S(xk xkVar) {
        Iterator it = C().iterator();
        while (it.hasNext()) {
            ((q6) it.next()).G.remove(xkVar);
        }
        Iterator it2 = D().iterator();
        while (it2.hasNext()) {
            ((q7) it2.next()).B.G.remove(xkVar);
        }
    }
}
