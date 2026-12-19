package l19;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public final class vz {
    public final q B;
    public boolean C;
    public b19.bd D;
    public boolean F;

    public vz(q qVar) {
        this.B = qVar;
    }

    public static boolean B(l20.d0 d0Var) {
        if (D(d0Var, "message_start") || D(d0Var, "content_block_start")) {
            return true;
        }
        return (d0Var instanceof l20.bv) && !p70.q.H(((l20.bv) d0Var).C, "notice");
    }

    public static boolean D(l20.d0 d0Var, String str) {
        return (d0Var instanceof l20.bq) && p70.q.H(((l20.bq) d0Var).B.B, str);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:? A[LOOP:0: B:33:0x009a->B:43:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0090, code lost:
    
        if (r1.P(r5, r12, new f41.bp(r1, r13, (byte) 2)) != r4) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object C(b19.bd r11, boolean r12, k51.hl r13) {
        /*
            r10 = this;
            java.lang.Object r0 = r13.CH
            p51.j.F(r0)
            byte r0 = r13.CJ
            p59.b r4 = p59.b.CF
            r7 = 0
            r8 = 2
            r9 = 1
            if (r0 == 0) goto L1d
            boolean r12 = r13.CG
            if (r0 == r9) goto L18
            java.lang.Object r2 = r13.CL
            java.util.Iterator r2 = (java.util.Iterator) r2
            goto L9a
        L18:
            java.lang.Object r11 = r13.CK
            b19.bd r11 = (b19.bd) r11
            goto L92
        L1d:
            r10.D = r7
            java.util.ArrayList r2 = r11.Z()
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto L5e
            int r5 = r2.size()
            r3 = 0
        L2e:
            if (r3 >= r5) goto L5e
            java.lang.Object r0 = r2.get(r3)
            int r3 = r3 + r9
            l20.d0 r0 = (l20.d0) r0
            java.lang.String r1 = "message_start"
            boolean r0 = D(r0, r1)
            if (r0 == 0) goto L2e
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto L5c
            int r5 = r2.size()
            r3 = 0
        L4a:
            if (r3 >= r5) goto L5c
            java.lang.Object r0 = r2.get(r3)
            int r3 = r3 + r9
            l20.d0 r0 = (l20.d0) r0
            java.lang.String r1 = "message_stop"
            boolean r0 = D(r0, r1)
            if (r0 == 0) goto L4a
            goto L5e
        L5c:
            r0 = 1
            goto L5f
        L5e:
            r0 = 0
        L5f:
            r10.F = r0
            java.util.ArrayList r3 = r11.Z()
            boolean r0 = r3.isEmpty()
            r5 = 0
            if (r0 != 0) goto L7f
            int r6 = r3.size()
            r2 = 0
        L71:
            if (r2 >= r6) goto L7f
            java.lang.Object r0 = r3.get(r2)
            int r2 = r2 + r9
            l20.d0 r0 = (l20.d0) r0
            boolean r0 = r0 instanceof l20.bv
            if (r0 == 0) goto L71
            r5 = 1
        L7f:
            r13.CK = r11
            r13.CG = r12
            r13.CJ = r9
            f41.bp r0 = new f41.bp
            l19.q r1 = r10.B
            r0.<init>(r1, r13, r8)
            java.lang.Object r0 = r1.P(r5, r12, r0)
            if (r0 == r4) goto Lb4
        L92:
            java.util.ArrayList r0 = r11.Z()
            java.util.Iterator r2 = r0.iterator()
        L9a:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Lb5
            java.lang.Object r0 = r2.next()
            l20.d0 r0 = (l20.d0) r0
            r13.CK = r7
            r13.CL = r2
            r13.CG = r12
            r13.CJ = r8
            java.lang.Object r0 = r10.F(r0, r13)
            if (r0 != r4) goto L9a
        Lb4:
            return r4
        Lb5:
            p51.b2 r0 = p51.b2.B
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: l19.vz.C(b19.bd, boolean, k51.hl):java.lang.Object");
    }

    public final Object F(l20.d0 d0Var, p58.f fVar) throws Exception {
        boolean z = d0Var instanceof l20.bq;
        p51.b2 b2Var = p51.b2.B;
        if (z) {
            l20.bq bqVar = (l20.bq) d0Var;
            if (p70.q.H(bqVar.B.B, "message_limit")) {
                r5 r5Var = (r5) ((j9) this.B.CF).LF;
                r5Var.getClass();
                Object objS = r5Var.S(bqVar, new k51.h1(r5Var, fVar, (byte) 2));
                p59.b bVar = p59.b.CF;
                if (objS != bVar) {
                    objS = b2Var;
                }
                if (objS == bVar) {
                    return objS;
                }
            }
        }
        return b2Var;
    }

    public final Object G(p69.j jVar, j97.bd bdVar) {
        Iterator it;
        p51.j.F(bdVar.CG);
        byte b = bdVar.CH;
        p51.b2 b2Var = p51.b2.B;
        p59.b bVar = p59.b.CF;
        if (b == 0) {
            b19.bd bdVar2 = this.D;
            if (bdVar2 != null) {
                this.D = null;
                if (((Long) bdVar2.CH) == null) {
                    it = ((ArrayList) bdVar2.CG).iterator();
                } else {
                    j9 j9Var = (j9) this.B.CF;
                    i79.z zVar = new i79.z(bdVar2, jVar);
                    bdVar.CJ = null;
                    bdVar.CH = (byte) 2;
                    j9Var.M1.H2();
                    b91 b91Var = j9Var.M0;
                    if (b91Var != null) {
                        b91Var.H2();
                    }
                    r5 r5Var = (r5) j9Var.LF;
                    r5Var.getClass();
                    Object objC = r5Var.C(zVar, new px(r5Var, bdVar, (byte) 2));
                    if (objC != bVar) {
                        objC = b2Var;
                    }
                    if (objC == bVar) {
                        return bVar;
                    }
                }
            }
            return b2Var;
        }
        if (b != 1) {
            return b2Var;
        }
        it = (Iterator) bdVar.CK;
        jVar = (p69.j) bdVar.CJ;
        while (it.hasNext()) {
            l20.d5 d5Var = (l20.d5) it.next();
            bdVar.CJ = jVar;
            bdVar.CK = it;
            bdVar.CH = (byte) 1;
            if (jVar.invoke(d5Var, bdVar) == bVar) {
                return bVar;
            }
        }
        return b2Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0047, code lost:
    
        r0 = G(r8, new j97.bd(r7, r9, (byte) 20));
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0052, code lost:
    
        if (r0 != r6) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0054, code lost:
    
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object H(p69.j r8, p58.f r9) {
        /*
            r7 = this;
            b19.bd r3 = r7.D
            if (r3 == 0) goto L55
            java.lang.Object r4 = r3.CH
            java.lang.Long r4 = (java.lang.Long) r4
            int r0 = r3.CF
            l19.q r5 = r7.B
            java.lang.Integer r1 = r5.H()
            p59.b r6 = p59.b.CF
            if (r1 == 0) goto L1a
            int r1 = r1.intValue()
            if (r0 == r1) goto L29
        L1a:
            k51.hl r0 = new k51.hl
            r1 = 9
            r0.<init>(r7, r9, r1)
            r1 = 1
            java.lang.Object r7 = r7.C(r3, r1, r0)
            if (r7 != r6) goto L55
            return r7
        L29:
            if (r4 != 0) goto L32
            boolean r0 = r5.F()
            if (r0 != 0) goto L55
            goto L47
        L32:
            java.lang.Object r0 = r5.CF
            l19.j9 r0 = (l19.j9) r0
            l28.n r0 = r0.KJ
            long r0 = r0.B()
            long r2 = r4.longValue()
            long r0 = r0 - r2
            r2 = 1000(0x3e8, double:4.94E-321)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 < 0) goto L55
        L47:
            j97.bd r0 = new j97.bd
            r1 = 20
            r0.<init>(r7, r9, r1)
            java.lang.Object r0 = r7.G(r8, r0)
            if (r0 != r6) goto L55
            return r0
        L55:
            p51.b2 r0 = p51.b2.B
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: l19.vz.H(p69.j, p58.f):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:108:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:111:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:112:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:115:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:118:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:120:0x0213 A[PHI: r4 r13 r14
      0x0213: PHI (r4v9 int) = (r4v1 int), (r4v10 int) binds: [B:119:0x0211, B:13:0x0062] A[DONT_GENERATE, DONT_INLINE]
      0x0213: PHI (r13v4 l20.d5) = (r13v1 l20.d5), (r13v6 l20.d5) binds: [B:119:0x0211, B:13:0x0062] A[DONT_GENERATE, DONT_INLINE]
      0x0213: PHI (r14v5 p69.j) = (r14v21 p69.j), (r14v22 p69.j) binds: [B:119:0x0211, B:13:0x0062] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:124:0x0227  */
    /* JADX WARN: Code duplicated, block: B:126:0x022d  */
    /* JADX WARN: Code duplicated, block: B:132:0x0253  */
    /* JADX WARN: Code duplicated, block: B:134:0x025b  */
    /* JADX WARN: Code duplicated, block: B:136:0x0260  */
    /* JADX WARN: Code duplicated, block: B:138:0x0269  */
    /* JADX WARN: Code duplicated, block: B:139:0x026c  */
    /* JADX WARN: Code duplicated, block: B:142:0x0270  */
    /* JADX WARN: Code duplicated, block: B:145:0x0275  */
    /* JADX WARN: Code duplicated, block: B:147:0x027b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:149:0x027f  */
    /* JADX WARN: Code duplicated, block: B:151:0x0289  */
    /* JADX WARN: Code duplicated, block: B:153:0x0290  */
    /* JADX WARN: Code duplicated, block: B:160:0x02bb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:161:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:185:0x030d  */
    /* JADX WARN: Code duplicated, block: B:208:0x0393  */
    /* JADX WARN: Code duplicated, block: B:228:0x03ff  */
    /* JADX WARN: Code duplicated, block: B:230:0x041b A[PHI: r4 r13 r14
      0x041b: PHI (r4v13 int) = (r4v1 int), (r4v14 int) binds: [B:229:0x0419, B:7:0x0026] A[DONT_GENERATE, DONT_INLINE]
      0x041b: PHI (r13v10 l20.d5) = (r13v1 l20.d5), (r13v12 l20.d5) binds: [B:229:0x0419, B:7:0x0026] A[DONT_GENERATE, DONT_INLINE]
      0x041b: PHI (r14v13 p69.j) = (r14v17 p69.j), (r14v18 p69.j) binds: [B:229:0x0419, B:7:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:234:0x0430  */
    /* JADX WARN: Code duplicated, block: B:236:0x0449 A[PHI: r4 r13 r14
      0x0449: PHI (r4v11 int) = (r4v1 int), (r4v12 int) binds: [B:235:0x0447, B:10:0x0044] A[DONT_GENERATE, DONT_INLINE]
      0x0449: PHI (r13v7 l20.d5) = (r13v1 l20.d5), (r13v9 l20.d5) binds: [B:235:0x0447, B:10:0x0044] A[DONT_GENERATE, DONT_INLINE]
      0x0449: PHI (r14v9 p69.j) = (r14v19 p69.j), (r14v20 p69.j) binds: [B:235:0x0447, B:10:0x0044] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:247:0x029c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:248:0x02bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:249:? A[LOOP:0: B:152:0x028e->B:249:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x0122  */
    /* JADX WARN: Code duplicated, block: B:62:0x0138  */
    /* JADX WARN: Code duplicated, block: B:66:0x0143  */
    /* JADX WARN: Code duplicated, block: B:74:0x015e  */
    /* JADX WARN: Code duplicated, block: B:76:0x0162  */
    /* JADX WARN: Code duplicated, block: B:86:0x0193  */
    /* JADX WARN: Code duplicated, block: B:90:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:94:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:96:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:98:0x01c5  */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x0222, code lost:
    
        if (r14.invoke(r13, r15) != r6) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x024e, code lost:
    
        if (C(r7, false, new k51.hl(r12, r15, (byte) 9)) != r6) goto L130;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x02b6, code lost:
    
        if (C(r7, false, new k51.hl(r12, r15, (byte) 9)) != r6) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:215:0x03dc, code lost:
    
        if (r0 != r6) goto L216;
     */
    /* JADX WARN: Code restructure failed: missing block: B:223:0x03f6, code lost:
    
        if (r14.invoke(r13, r15) != r6) goto L224;
     */
    /* JADX WARN: Code restructure failed: missing block: B:231:0x042b, code lost:
    
        if (r14.invoke(r13, r15) != r6) goto L232;
     */
    /* JADX WARN: Code restructure failed: missing block: B:237:0x0459, code lost:
    
        if (r14.invoke(r13, r15) == r6) goto L238;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0159, code lost:
    
        if (F(r3, r15) != r6) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01b1, code lost:
    
        if (r14.invoke(r13, r15) != r6) goto L92;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:96:0x01bc, please report this as an issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object J(l20.d5 r13, j84.c40 r14, d98.f7 r15) {
        /*
            Method dump skipped, instruction units count: 1150
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l19.vz.J(l20.d5, j84.c40, d98.f7):java.lang.Object");
    }
}
