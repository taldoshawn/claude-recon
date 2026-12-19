package d71;

import d54.ss;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public abstract class q0 {
    public static final long B;
    public static final long C;
    public static final long D;
    public static final long F;
    public static final long G;
    public static final /* synthetic */ int H = 0;

    static {
        p80.h hVar = p80.j.CG;
        p80.m mVar = p80.m.SECONDS;
        B = p80.l.W(5, mVar);
        C = p80.l.W(15, mVar);
        D = p80.l.W(3, p80.m.MINUTES);
        F = p80.l.W(1, mVar);
        G = p80.l.W(250, p80.m.MILLISECONDS);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:33:0x0131  */
    public static final void B(final q qVar, final d68.bm bmVar, h9.m mVar, final int i) {
        h9.ct ctVarB5;
        p69.j jVar;
        boolean z;
        boolean z8;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(250967315);
        int iV = g51.d.V(bfVar, bmVar, i, g51.d.H4(bfVar, qVar, i, i));
        if (g51.d.J6(bfVar, iV)) {
            d69.g1 g1Var = qVar.B;
            Object value = g1Var.K3.getValue();
            final byte b = 0;
            if (value != null) {
                if (!g1Var.M0.contains(d68.bg.DeviceMicrophone)) {
                    value = null;
                }
                if (value != null) {
                    h9.c6 c6VarW = f81.b9.W(((z9.b4) bfVar.Q(b00.b1.B)).getLifecycle(), bfVar);
                    h9.c6 c6VarBS = h9.j.BS(bfVar.Q(d68.g3.B), bfVar);
                    p69.b bVar = (p69.b) bfVar.Q(k67.gg.C);
                    p93.p pVar = (p93.p) bfVar.Q(rm.B);
                    p69.j jVarBT = g3.BT(bfVar);
                    h9.c6 c6VarBS2 = h9.j.BS(bfVar.Q(k43.b.B), bfVar);
                    Object objBV = bfVar.BV();
                    h9.bs bsVar = h9.l.B;
                    if (objBV == bsVar) {
                        objBV = d37.b5.M(bfVar);
                    }
                    Object objBV2 = bfVar.BV();
                    if (objBV2 == bsVar) {
                        objBV2 = h9.j.BH(Boolean.FALSE);
                        bfVar.CQ(objBV2);
                    }
                    h9.c6 c6Var = (h9.c6) objBV2;
                    if (g1Var.MQ.contains(objBV)) {
                        bfVar.CD(-969661046);
                        g90.fq.B(6, (p69.b) g51.r.C(bfVar, false, new gq(c6Var, (byte) 14)), bfVar, 0);
                        if ((iV & 14) != 4) {
                            z8 = false;
                            if ((iV & 8) != 0 && bfVar.L(qVar)) {
                                z8 = true;
                            }
                        } else {
                            z8 = true;
                        }
                        k56.p7.B((p69.g) g51.r.C(bfVar, bfVar.L(value) | z8 | g51.r.D(iV, 32), new d37.km(qVar, value, bmVar)), bfVar, 0);
                        bfVar.Z(false);
                    } else {
                        bfVar.CD(-969410225);
                        bfVar.Z(false);
                    }
                    h9.j.N(g1Var, bVar, pVar, (p69.j) g51.r.C(bfVar, bfVar.L(c6VarW) | bfVar.L(c6VarBS) | bfVar.L(bVar) | bfVar.N(pVar) | bfVar.L(g1Var) | bfVar.N(objBV), new d54.j8(pVar, g1Var, objBV, bVar, c6VarW, c6VarBS)), bfVar);
                    boolean zL = bfVar.L(c6VarW) | bfVar.L(g1Var) | bfVar.N(objBV);
                    if ((iV & 14) != 4) {
                        z = false;
                        if ((iV & 8) != 0 && bfVar.N(qVar)) {
                            z = true;
                        }
                    } else {
                        z = true;
                    }
                    h9.j.N(qVar, value, jVarBT, (p69.j) g51.r.C(bfVar, bfVar.N(value) | z | zL | g51.r.D(iV, 32) | bfVar.N(jVarBT) | bfVar.L(c6VarBS2), new d37.gb(bmVar, g1Var, qVar, c6Var, c6VarW, c6VarBS2, objBV, value, jVarBT)), bfVar);
                }
                ctVarB5.F = jVar;
            }
            ctVarB5 = bfVar.B5();
            if (ctVarB5 != null) {
                jVar = new p69.j() { // from class: d71.ps
                    @Override // p69.j
                    public final Object invoke(Object obj, Object obj2) {
                        byte b44 = b;
                        p51.b2 b2Var = p51.b2.B;
                        int i24 = i;
                        d68.bm bmVar2 = bmVar;
                        q qVar2 = qVar;
                        h9.m mVar2 = (h9.m) obj;
                        ((Integer) obj2).getClass();
                        switch (b44) {
                            case 0:
                                q0.B(qVar2, bmVar2, mVar2, h9.j.C2(i24 | 1));
                                break;
                            default:
                                q0.B(qVar2, bmVar2, mVar2, h9.j.C2(i24 | 1));
                                break;
                        }
                        return b2Var;
                    }
                };
                ctVarB5.F = jVar;
            }
            return;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final byte b44 = 1;
            jVar = new p69.j() { // from class: d71.ps
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b410 = b44;
                    p51.b2 b2Var = p51.b2.B;
                    int i24 = i;
                    d68.bm bmVar2 = bmVar;
                    q qVar2 = qVar;
                    h9.m mVar2 = (h9.m) obj;
                    ((Integer) obj2).getClass();
                    switch (b410) {
                        case 0:
                            q0.B(qVar2, bmVar2, mVar2, h9.j.C2(i24 | 1));
                            break;
                        default:
                            q0.B(qVar2, bmVar2, mVar2, h9.j.C2(i24 | 1));
                            break;
                    }
                    return b2Var;
                }
            };
            ctVarB5.F = jVar;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0048 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:6:0x0022 A[PHI: r4 r6 r7 r8
      0x0022: PHI (r4v3 java.util.Iterator) = (r4v0 java.util.Iterator), (r4v4 java.util.Iterator) binds: [B:5:0x001e, B:12:0x004f] A[DONT_GENERATE, DONT_INLINE]
      0x0022: PHI (r6v1 p69.j) = (r6v0 p69.j), (r6v2 p69.j) binds: [B:5:0x001e, B:12:0x004f] A[DONT_GENERATE, DONT_INLINE]
      0x0022: PHI (r7v2 h9.dq) = (r7v8 h9.dq), (r7v9 h9.dq) binds: [B:5:0x001e, B:12:0x004f] A[DONT_GENERATE, DONT_INLINE]
      0x0022: PHI (r8v2 d69.g1) = (r8v0 d69.g1), (r8v3 d69.g1) binds: [B:5:0x001e, B:12:0x004f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:8:0x0029  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:9:0x0046 -> B:11:0x0049). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static java.lang.Object C(p69.j r6, h9.c6 r7, d69.g1 r8, java.util.LinkedHashSet r9, d38.d9 r10) {
        /*
            java.lang.Object r5 = r10.CN
            p51.j.F(r5)
            boolean r0 = r10.CH
            if (r0 == 0) goto L1e
            java.lang.Object r3 = r10.CG
            java.lang.Object r4 = r10.CL
            java.util.Iterator r4 = (java.util.Iterator) r4
            java.lang.Object r8 = r10.CM
            d69.g1 r8 = (d69.g1) r8
            java.lang.Object r7 = r10.CK
            h9.dq r7 = (h9.dq) r7
            java.lang.Object r6 = r10.CJ
            p69.j r6 = (p69.j) r6
            p69.j r6 = (p69.j) r6
            goto L49
        L1e:
            java.util.Iterator r4 = r9.iterator()
        L22:
            boolean r0 = r4.hasNext()
            r3 = 0
            if (r0 == 0) goto L51
            java.lang.Object r3 = r4.next()
            r5 = r3
            d69.gf r5 = (d69.gf) r5
            r0 = r6
            p69.j r0 = (p69.j) r0
            r10.CJ = r0
            r10.CK = r7
            r10.CM = r8
            r10.CL = r4
            r10.CG = r3
            r0 = 1
            r10.CH = r0
            java.lang.Object r5 = r6.invoke(r5, r10)
            p59.b r0 = p59.b.CF
            if (r5 != r0) goto L49
            return r0
        L49:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r0 = r5.booleanValue()
            if (r0 != 0) goto L22
        L51:
            d69.gf r3 = (d69.gf) r3
            if (r3 != 0) goto L58
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            return r0
        L58:
            java.lang.Object r4 = r7.getValue()
            p92.p r4 = (p92.p) r4
            if (r4 == 0) goto L7c
            java.util.LinkedHashSet r0 = r8.MP
            boolean r0 = r0.add(r3)
            if (r0 == 0) goto L7c
            k42.f r0 = new k42.f
            int r1 = r3.ordinal()
            r2 = 2132017800(0x7f140288, float:1.9673889E38)
            if (r1 == 0) goto L76
            r2 = 2132017830(0x7f1402a6, float:1.967395E38)
        L76:
            r0.<init>(r2)
            r4.G(r0)
        L7c:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: d71.q0.C(p69.j, h9.c6, d69.g1, java.util.LinkedHashSet, d38.d9):java.lang.Object");
    }

    public static final String D(d68.bm bmVar) {
        return ss.N("[...document.querySelectorAll(\"iframe\")].filter(f => f.src.startsWith(\"https://", d68.f9.K(bmVar), "/\") && (!f.hasAttribute(\"sandbox\") || f.sandbox.contains(\"allow-same-origin\"))).map(f => f.allow.split(/; */))");
    }

    public static Object F(q qVar, Object obj, d68.bm bmVar, Set set, c67.bq bqVar) {
        Object objC2 = bqVar.CG;
        p51.j.F(objC2);
        if (!bqVar.CH) {
            String strV = j7.b.V(D(bmVar), ".map(a => ", p52.b2.C9(set, " && ", null, null, new fb((byte) 23), 30), ")");
            d38.c cVar = new d38.c(qVar, obj, d98.fq.B5("location.origin === \"https://", bmVar.K0, "\" && ", strV, ".includes(true)"), strV, (byte) 3);
            bqVar.CH = true;
            objC2 = p90.b9.C2(C, cVar, bqVar);
            p59.b bVar = p59.b.CF;
            if (objC2 == bVar) {
                return bVar;
            }
        }
        return Boolean.valueOf(p70.q.H(objC2, Boolean.TRUE));
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0059 A[DONT_INVERT, PHI: r4 r6 r11 r12 r14
      0x0059: PHI (r4v2 java.lang.String) = (r4v3 java.lang.String), (r4v7 java.lang.String) binds: [B:10:0x0057, B:7:0x001f] A[DONT_GENERATE, DONT_INLINE]
      0x0059: PHI (r6v1 d69.g1) = (r6v2 d69.g1), (r6v5 d69.g1) binds: [B:10:0x0057, B:7:0x001f] A[DONT_GENERATE, DONT_INLINE]
      0x0059: PHI (r11v1 d71.q) = (r11v2 d71.q), (r11v6 d71.q) binds: [B:10:0x0057, B:7:0x001f] A[DONT_GENERATE, DONT_INLINE]
      0x0059: PHI (r12v1 java.lang.Object) = (r12v2 java.lang.Object), (r12v5 java.lang.Object) binds: [B:10:0x0057, B:7:0x001f] A[DONT_GENERATE, DONT_INLINE]
      0x0059: PHI (r14v1 boolean) = (r14v2 boolean), (r14v4 boolean) binds: [B:10:0x0057, B:7:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:12:0x005b  */
    /* JADX WARN: Code duplicated, block: B:13:0x005e  */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0079, code lost:
    
        if (r3 == r7) goto L16;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0079 -> B:17:0x007c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object G(d71.q r11, java.lang.Object r12, d68.bm r13, boolean r14, d38.gw r15) {
        /*
            Method dump skipped, instruction units count: 203
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d71.q0.G(d71.q, java.lang.Object, d68.bm, boolean, d38.gw):java.lang.Object");
    }
}
