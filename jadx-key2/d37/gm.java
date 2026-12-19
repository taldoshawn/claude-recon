package d37;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.graphics.RenderNode;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import d54.b09;
import d54.bd0;
import d54.bn1;
import d54.m5;
import d54.pq;
import d54.rr;
import d54.tp;
import d89.ln;
import d98.cq2;
import d98.dt9;
import d98.dv0;
import f34.pj;
import java.util.ArrayList;
import java.util.ListIterator;
import java.util.Set;
import k56.mn;

/* JADX INFO: loaded from: classes.dex */
public abstract class gm {
    public static final db B = new db(7);
    public static final g16.v C = new g16.v(new d3.dd(22));
    public static volatile i9.d D = null;
    public static volatile i9.d F = null;
    public static volatile boolean G = false;
    public static boolean H = true;
    public static boolean J;

    public static final void B(h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1690671859);
        if (bfVar.C1(i != 0, i & 1)) {
            m5 m5Var = (m5) g17.b.C(m5.class, bfVar);
            boolean zN = bfVar.N(m5Var);
            Object objBV = bfVar.BV();
            if (zN || objBV == h9.l.B) {
                objBV = new c62.bb(m5Var, null, (byte) 4);
                bfVar.CQ(objBV);
            }
            h9.j.L(bfVar, m5Var, (p69.j) objBV);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new b7.b7(i, (byte) 2);
        }
    }

    public static final void B0(final i62.cs csVar, final pq pqVar, final p69.b bVar, h9.m mVar, final int i) {
        boolean zBooleanValue;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1785815273);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.L(csVar) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= bfVar.N(pqVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i24 |= bfVar.N(bVar) ? 256 : 128;
        }
        if (bfVar.C1((i24 & 147) != 146, i24 & 1)) {
            if (csVar.C.CG.isEmpty()) {
                bfVar.CD(-536997581);
                bfVar.Z(false);
                zBooleanValue = true;
            } else {
                bfVar.CD(-1818437135);
                zBooleanValue = ((Boolean) pqVar.invoke(bfVar, Integer.valueOf((i24 >> 3) & 14))).booleanValue();
                bfVar.Z(false);
            }
            if (zBooleanValue) {
                h9.ct ctVarB5 = bfVar.B5();
                if (ctVarB5 != null) {
                    final byte b = 0;
                    ctVarB5.F = new p69.j() { // from class: d37.gl
                        @Override // p69.j
                        public final Object invoke(Object obj, Object obj2) {
                            byte b44 = b;
                            p51.b2 b2Var = p51.b2.B;
                            int i39 = i;
                            p69.b bVar2 = bVar;
                            pq pqVar2 = pqVar;
                            i62.cs csVar2 = csVar;
                            h9.m mVar2 = (h9.m) obj;
                            ((Integer) obj2).getClass();
                            switch (b44) {
                                case 0:
                                    gm.B0(csVar2, pqVar2, bVar2, mVar2, h9.j.C2(i39 | 1));
                                    break;
                                default:
                                    gm.B0(csVar2, pqVar2, bVar2, mVar2, h9.j.C2(i39 | 1));
                                    break;
                            }
                            return b2Var;
                        }
                    };
                    return;
                }
                return;
            }
            boolean z = (i24 & 896) == 256;
            Object objBV = bfVar.BV();
            if (z || objBV == h9.l.B) {
                objBV = new b70.b0(bVar, (byte) 1);
                bfVar.CQ(objBV);
            }
            h47.d.Q(p51.b2.B, null, (p69.g) objBV, bfVar, 6, 2);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB6 = bfVar.B5();
        if (ctVarB6 != null) {
            final byte b44 = 1;
            ctVarB6.F = new p69.j() { // from class: d37.gl
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b410 = b44;
                    p51.b2 b2Var = p51.b2.B;
                    int i39 = i;
                    p69.b bVar2 = bVar;
                    pq pqVar2 = pqVar;
                    i62.cs csVar2 = csVar;
                    h9.m mVar2 = (h9.m) obj;
                    ((Integer) obj2).getClass();
                    switch (b410) {
                        case 0:
                            gm.B0(csVar2, pqVar2, bVar2, mVar2, h9.j.C2(i39 | 1));
                            break;
                        default:
                            gm.B0(csVar2, pqVar2, bVar2, mVar2, h9.j.C2(i39 | 1));
                            break;
                    }
                    return b2Var;
                }
            };
        }
    }

    public static final void B1(e81.fq fqVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1171604381);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = i | 2;
        }
        byte b = 2;
        if (bfVar.C1((i24 & 3) != 2, i24 & 1)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                fqVar = (e81.fq) g17.b.C(e81.fq.class, bfVar);
            } else {
                bfVar.C4();
            }
            bfVar.B0();
            g16.b2 b2VarB = g17.b.B(bfVar);
            boolean zN = bfVar.N(fqVar) | bfVar.N(b2VarB);
            Object objBV = bfVar.BV();
            if (zN || objBV == h9.l.B) {
                objBV = new c69.g(fqVar, b2VarB, null, b);
                bfVar.CQ(objBV);
            }
            h9.j.L(bfVar, fqVar, (p69.j) objBV);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d3.bm(fqVar, i, b);
        }
    }

    public static final void B2(g12.j jVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(427359226);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = i | 2;
        }
        if (bfVar.C1((i24 & 3) != 2, i24 & 1)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                jVar = (g12.j) g17.b.C(g12.j.class, bfVar);
            } else {
                bfVar.C4();
            }
            bfVar.B0();
            g16.b2 b2Var = (g16.b2) bfVar.Q(g17.b.B);
            boolean zN = bfVar.N(b2Var) | bfVar.N(jVar);
            Object objBV = bfVar.BV();
            if (zN || objBV == h9.l.B) {
                objBV = new c62.b9(b2Var, jVar, null, (byte) 3);
                bfVar.CQ(objBV);
            }
            h9.j.L(bfVar, b2Var, (p69.j) objBV);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new c(jVar, i, (byte) 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00fa  */
    public static final void B3(bk bkVar, f43.g gVar, c68.b1 b1Var, e59.h hVar, ln lnVar, g39.b7 b7Var, g74.n nVar, h9.m mVar, int i) {
        int i24;
        boolean z;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1768566091);
        int i39 = i;
        if ((i & 6) == 0) {
            i39 = ((i & 8) == 0 ? bfVar.L(bkVar) : bfVar.N(bkVar) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i39 |= 16;
        }
        if ((i & 384) == 0) {
            i39 |= 128;
        }
        if ((i & 3072) == 0) {
            i39 |= 1024;
        }
        if ((i & 24576) == 0) {
            i39 |= 8192;
        }
        if ((196608 & i) == 0) {
            i39 |= 65536;
        }
        if ((1572864 & i) == 0) {
            i39 |= 524288;
        }
        if (bfVar.C1((599187 & i39) != 599186, i39 & 1)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                gVar = (f43.g) g17.b.C(f43.g.class, bfVar);
                b1Var = (c68.b1) g17.b.C(c68.b1.class, bfVar);
                hVar = (e59.h) g17.b.C(e59.h.class, bfVar);
                lnVar = (ln) g17.b.C(ln.class, bfVar);
                b7Var = (g39.b7) g17.b.C(g39.b7.class, bfVar);
                nVar = (g74.n) g17.b.C(g74.n.class, bfVar);
                i24 = i39 & (-4194289);
            } else {
                bfVar.C4();
                i24 = i39 & (-4194289);
            }
            bfVar.B0();
            i35.f fVarB = i35.l.B(null, bfVar, 1);
            z9.x lifecycle = ((z9.b4) bfVar.Q(b00.b1.B)).getLifecycle();
            Object[] objArr = {bkVar, gVar, b1Var, hVar, lnVar, b7Var, nVar, lifecycle, fVarB};
            boolean zN = bfVar.N(lifecycle) | bfVar.N(gVar) | bfVar.N(hVar) | bfVar.N(lnVar) | bfVar.N(b7Var) | bfVar.N(nVar);
            if ((i24 & 14) != 4) {
                z = false;
                if ((i24 & 8) != 0 && bfVar.N(bkVar)) {
                    z = true;
                }
            } else {
                z = true;
            }
            boolean zL = bfVar.L(fVarB) | z | zN | bfVar.N(b1Var);
            Object objBV = bfVar.BV();
            if (zL || objBV == h9.l.B) {
                objBV = new kp(gVar, hVar, lnVar, b7Var, lifecycle, bkVar, nVar, fVarB, b1Var, null);
                bfVar.CQ(objBV);
            }
            h9.j.Q(objArr, (p69.j) objBV, bfVar);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d2.q((byte) 1, i, bkVar, gVar, b1Var, hVar, lnVar, b7Var, nVar);
        }
    }

    public static final void B4(bk bkVar, i69.g gVar, e59.h hVar, ln lnVar, g39.b7 b7Var, g74.n nVar, h9.m mVar, int i) {
        int i24;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1370418300);
        int i39 = i;
        if ((i & 6) == 0) {
            i39 = ((i & 8) == 0 ? bfVar.L(bkVar) : bfVar.N(bkVar) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i39 |= 16;
        }
        if ((i & 384) == 0) {
            i39 |= 128;
        }
        if ((i & 3072) == 0) {
            i39 |= 1024;
        }
        if ((i & 24576) == 0) {
            i39 |= 8192;
        }
        if ((196608 & i) == 0) {
            i39 |= 65536;
        }
        if (bfVar.C1((74899 & i39) != 74898, i39 & 1)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                gVar = (i69.g) g17.b.C(i69.g.class, bfVar);
                hVar = (e59.h) g17.b.C(e59.h.class, bfVar);
                lnVar = (ln) g17.b.C(ln.class, bfVar);
                b7Var = (g39.b7) g17.b.C(g39.b7.class, bfVar);
                nVar = (g74.n) g17.b.C(g74.n.class, bfVar);
                i24 = i39 & (-524273);
            } else {
                bfVar.C4();
                i24 = i39 & (-524273);
            }
            bfVar.B0();
            g74.b1 b1Var = (g74.b1) bfVar.Q(g74.p.B);
            Object[] objArr = {bkVar, gVar, hVar, lnVar, b7Var, nVar, b1Var};
            boolean zL = bfVar.L(b1Var) | bfVar.N(hVar) | bfVar.N(lnVar) | bfVar.N(b7Var) | bfVar.N(nVar);
            boolean z = true;
            if ((i24 & 14) != 4 && ((i24 & 8) == 0 || !bfVar.N(bkVar))) {
                z = false;
            }
            boolean zN = z | zL | bfVar.N(gVar);
            Object objBV = bfVar.BV();
            if (zN || objBV == h9.l.B) {
                objBV = new l0(hVar, lnVar, b7Var, gVar, nVar, b1Var, bkVar, (byte) 0);
                bfVar.CQ(objBV);
            }
            h9.j.K(objArr, (p69.g) objBV, bfVar);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new kq((byte) 1, i, bkVar, gVar, hVar, lnVar, b7Var, nVar);
        }
    }

    public static final void B5(Object obj, Object obj2, p69.g gVar, h9.m mVar, int i, int i24) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(253752850);
        int i39 = i;
        if ((i & 6) == 0) {
            i39 = (bfVar.N(obj) ? 4 : 2) | i;
        }
        int i100 = i24 & 2;
        if (i100 != 0) {
            i39 |= 48;
        } else if ((i & 48) == 0) {
            i39 |= bfVar.N(obj2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i39 |= bfVar.N(gVar) ? 256 : 128;
        }
        if (bfVar.C1((i39 & 147) != 146, i39 & 1)) {
            if (i100 != 0) {
                obj2 = null;
            }
            if (obj != null) {
                bfVar.CD(-956640602);
                h47.d.P(new j6(obj), obj2, null, gVar, bfVar, (i39 & 112) | ((i39 << 3) & 7168));
            } else {
                bfVar.CD(408993136);
            }
            bfVar.Z(false);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new b00.m(obj, obj2, gVar, i, i24, (byte) 2);
        }
    }

    public static final h59.b B6(h59.c cVar, g20.b bVar, d6 d6Var, i88.bv bvVar, boolean z) {
        int iOrdinal = cVar.ordinal();
        h59.b bVar2 = h59.b.CG;
        h59.b bVar3 = h59.b.CF;
        if (iOrdinal == 0) {
            return ((Boolean) bVar.F.getValue()).booleanValue() ? bVar3 : bVar2;
        }
        if (iOrdinal == 1) {
            return ((Boolean) (z ? bvVar.K : bvVar.J).getValue()).booleanValue() ? bVar3 : bVar2;
        }
        if (iOrdinal == 2) {
            return ((Boolean) bVar.F.getValue()).booleanValue() ? bVar3 : bVar2;
        }
        if (iOrdinal != 3) {
            return (((Boolean) bVar.F.getValue()).booleanValue() && d6Var.F.B()) ? bVar3 : bVar2;
        }
        f16.ct ctVar = d6Var.B;
        return z ? ctVar.D() : ctVar.H() ? bVar3 : bVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Object B7(Context context, g12.j jVar, c72.c7 c7Var) {
        Object objBX = c7Var.CG;
        p51.j.F(objBX);
        byte b = c7Var.CH;
        p51.b2 b2Var = p51.b2.B;
        p59.b bVar = p59.b.CF;
        byte b44 = 0;
        Object[] objArr = 0;
        if (b == 0) {
            p4.bp bpVar = new p4.bp(context);
            p90.b4 b4VarC = jVar.C();
            c73.b bVar2 = new c73.b(bpVar, objArr == true ? 1 : 0, (byte) 3);
            c7Var.CJ = context;
            c7Var.CK = jVar;
            c7Var.CH = (byte) 1;
            objBX = p90.b9.BX(b4VarC, bVar2, c7Var);
            if (objBX != bVar) {
            }
            return bVar;
        }
        jVar = (g12.j) c7Var.CK;
        if (b != 1) {
            return b2Var;
        }
        context = (Context) c7Var.CJ;
        if (((Boolean) objBX).booleanValue()) {
            p90.b4 b4VarB = jVar.B();
            dp dpVar = new dp(context, b44);
            c7Var.CJ = null;
            c7Var.CK = null;
            c7Var.CH = (byte) 2;
            if (p90.b9.BX(b4VarB, dpVar, c7Var) == bVar) {
                return bVar;
            }
        }
        return b2Var;
    }

    public static final h59.c B8(j53.d dVar) {
        j53.b bVarF = dVar.D() ? dVar.F(dVar.C()) : null;
        if (bVarF == null) {
            return null;
        }
        int iOrdinal = bVarF.ordinal();
        if (iOrdinal == 0) {
            return h59.c.CHATS;
        }
        if (iOrdinal != 1) {
            return iOrdinal != 2 ? h59.c.ARTIFACTS : h59.c.CODE;
        }
        return h59.c.PROJECTS;
    }

    public static final Object B9(p69.b bVar, p69.j jVar, g51.l lVar) {
        Object objB = g10.b.F(bVar).B(new j25.bg((p93.q) new f(jVar, (byte) 1), (byte) 21), lVar);
        p51.b2 b2Var = p51.b2.B;
        p59.b bVar2 = p59.b.CF;
        if (objB != bVar2) {
            objB = b2Var;
        }
        return objB == bVar2 ? objB : b2Var;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0081 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x0082 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:0x0088  */
    /* JADX WARN: Code duplicated, block: B:38:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x007b, code lost:
    
        if (p90.b9.BX(r4, r3, r12) != r6) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object BB(j29.c r9, java.lang.String r10, p69.g r11, d37.gz r12) throws java.lang.Throwable {
        /*
            java.lang.Object r4 = r12.CH
            byte r0 = r12.CJ
            p59.b r6 = p59.b.CF
            r1 = 1
            r5 = 2
            r7 = 0
            r8 = 3
            if (r0 == 0) goto L3e
            if (r0 == r1) goto L26
            if (r0 != r5) goto L1c
            java.lang.Object r2 = r12.CL
            p70.b2 r2 = (p70.b2) r2
            java.lang.Object r10 = r12.CG
            java.lang.String r10 = (java.lang.String) r10
            p51.j.F(r4)
            goto L7d
        L1c:
            java.lang.Object r5 = r12.CM
            java.io.Serializable r5 = (java.io.Serializable) r5
            java.lang.Throwable r5 = (java.lang.Throwable) r5
            p51.j.F(r4)
            goto La0
        L26:
            java.lang.Object r3 = r12.CM
            java.io.Serializable r3 = (java.io.Serializable) r3
            p70.b2 r3 = (p70.b2) r3
            java.lang.Object r2 = r12.CL
            p70.b2 r2 = (p70.b2) r2
            java.lang.Object r10 = r12.CG
            java.lang.String r10 = (java.lang.String) r10
            java.lang.Object r9 = r12.CK
            j29.c r9 = (j29.c) r9
            p51.j.F(r4)     // Catch: java.lang.Throwable -> L3c
            goto L59
        L3c:
            r5 = move-exception
            goto L84
        L3e:
            p51.j.F(r4)
            if (r10 == 0) goto L82
            p70.b2 r3 = new p70.b2
            r3.<init>()
            r2 = r3
            r12.CK = r9     // Catch: java.lang.Throwable -> L83
            r12.CG = r10     // Catch: java.lang.Throwable -> L83
            r12.CL = r3     // Catch: java.lang.Throwable -> L83
            r12.CM = r3     // Catch: java.lang.Throwable -> L83
            r12.CJ = r1     // Catch: java.lang.Throwable -> L83
            java.lang.Object r4 = r11.invoke(r12)     // Catch: java.lang.Throwable -> L83
            if (r4 == r6) goto L9f
        L59:
            java.lang.Boolean r4 = (java.lang.Boolean) r4     // Catch: java.lang.Throwable -> L3c
            boolean r0 = r4.booleanValue()     // Catch: java.lang.Throwable -> L3c
            r0 = r0 ^ r1
            r3.CF = r0     // Catch: java.lang.Throwable -> L3c
            boolean r0 = r2.CF
            if (r0 != 0) goto L7d
            p90.cr r4 = p90.cr.CG
            c63.j r3 = new c63.j
            r3.<init>(r9, r10, r7, r8)
            r12.CK = r7
            r12.CG = r10
            r12.CL = r2
            r12.CM = r7
            r12.CJ = r5
            java.lang.Object r12 = p90.b9.BX(r4, r3, r12)
            if (r12 == r6) goto L9f
        L7d:
            boolean r0 = r2.CF
            if (r0 == 0) goto L82
            return r10
        L82:
            return r7
        L83:
            r5 = move-exception
        L84:
            boolean r0 = r2.CF
            if (r0 != 0) goto La0
            p90.cr r3 = p90.cr.CG
            c63.j r2 = new c63.j
            r2.<init>(r9, r10, r7, r8)
            r12.CK = r7
            r12.CG = r7
            r12.CL = r7
            r12.CM = r5
            r12.CJ = r8
            java.lang.Object r0 = p90.b9.BX(r3, r2, r12)
            if (r0 != r6) goto La0
        L9f:
            return r6
        La0:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: d37.gm.BB(j29.c, java.lang.String, p69.g, d37.gz):java.lang.Object");
    }

    public static final boolean BC(j63.c0 c0Var) {
        int iB1 = d26.g.B1(c0Var);
        return iB1 == -1 || iB1 == 0;
    }

    public static final p69.b BD(p69.b bVar, h9.m mVar) {
        h9.bf bfVar = (h9.bf) mVar;
        rr rrVar = (rr) ((g16.b2) bfVar.Q(g17.b.B)).J(rr.class, null);
        h9.c6 c6VarBS = h9.j.BS(bVar, bfVar);
        h9.c6 c6VarBS2 = h9.j.BS(((z9.b4) bfVar.Q(b00.b1.B)).getLifecycle(), bfVar);
        boolean zL = bfVar.L(rrVar);
        Object objBV = bfVar.BV();
        if (zL || objBV == h9.l.B) {
            objBV = rrVar == null ? B : new c72.bg((Object) rrVar, (Object) c6VarBS2, (Object) c6VarBS, (byte) 1);
            bfVar.CQ(objBV);
        }
        return (p69.b) objBV;
    }

    public static final gx BF(h9.m mVar) {
        c84.c cVar = (c84.c) g17.b.C(c84.c.class, mVar);
        g66.bg bgVar = (g66.bg) g17.b.C(g66.bg.class, mVar);
        boolean zL = ((h9.bf) mVar).L(cVar) | ((h9.bf) mVar).L(bgVar);
        h9.bf bfVar = (h9.bf) mVar;
        Object objBV = bfVar.BV();
        if (zL || objBV == h9.l.B) {
            objBV = new gx(cVar, bgVar);
            bfVar.CQ(objBV);
        }
        return (gx) objBV;
    }

    public static final h9.c6 BG(h9.m mVar) {
        j63.bb bbVar = (j63.bb) g17.b.C(j63.bb.class, mVar);
        g74.b0 b0VarD = g74.q.D(mVar);
        boolean zN = ((h9.bf) mVar).N(bbVar) | ((h9.bf) mVar).N(b0VarD);
        h9.bf bfVar = (h9.bf) mVar;
        Object objBV = bfVar.BV();
        byte b = 0;
        if (zN || objBV == h9.l.B) {
            objBV = new f4(bbVar, b0VarD, b);
            bfVar.CQ(objBV);
        }
        return BH((p69.b) objBV, bfVar, 0);
    }

    public static final h9.c6 BH(p69.b bVar, h9.m mVar, int i) {
        h9.c6 c6VarBS = h9.j.BS(bVar, mVar);
        Boolean bool = Boolean.FALSE;
        h9.bf bfVar = (h9.bf) mVar;
        boolean zL = bfVar.L(c6VarBS);
        Object objBV = bfVar.BV();
        if (zL || objBV == h9.l.B) {
            objBV = new c63.j(c6VarBS, null, (byte) 2);
            bfVar.CQ(objBV);
        }
        return h9.j.BP(bool, (p69.j) objBV, bfVar, 6);
    }

    public static final void BJ(Drawable drawable, int[] iArr) {
        if (!J) {
            drawable.setState(iArr);
            return;
        }
        int[] state = drawable.getState();
        state.getClass();
        boolean z = state.length == 0;
        drawable.setState(iArr);
        Drawable.Callback callback = drawable.getCallback();
        View view = callback instanceof View ? (View) callback : null;
        if (view != null) {
            if (iArr.length != 0) {
                view.setTag(null);
                Object parent = view.getParent();
                View view2 = !(parent instanceof View) ? null : (View) parent;
                if (view2 != null) {
                    view2.setImportantForAccessibility(4);
                    return;
                }
                return;
            }
            if (z || !p70.q.H(view.getTag(), h0.B) || !view.isHardwareAccelerated() || Build.VERSION.SDK_INT < 31) {
                return;
            }
            RenderNode renderNodeK = b61.q.K();
            view.draw(renderNodeK.beginRecording());
            renderNodeK.endRecording();
            renderNodeK.discardDisplayList();
        }
    }

    public static Object BK(g16.b2 b2Var, p90.b4 b4Var, kf kfVar) {
        Object objBX = kfVar.CG;
        p51.j.F(objBX);
        if (!kfVar.CH) {
            c73.b bVar = new c73.b(b2Var, null, (byte) 4);
            kfVar.CH = true;
            objBX = p90.b9.BX(b4Var, bVar, kfVar);
            p59.b bVar2 = p59.b.CF;
            if (objBX == bVar2) {
                return bVar2;
            }
        }
        i94.b7 b7Var = (i94.b7) objBX;
        if (b7Var != null) {
            b7Var.Q();
        }
        return p51.b2.B;
    }

    public static final void C(j6.w wVar, p69.b bVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1932220102);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.N(bVar) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= bfVar.L(b.B) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i24 |= bfVar.L(wVar) ? 256 : 128;
        }
        if (bfVar.C1((i24 & 147) != 146, i24 & 1)) {
            bfVar.CD(1749994606);
            g16.b2 b2Var = (g16.b2) bfVar.Q(g17.b.B);
            boolean zN = bfVar.N(b2Var);
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            byte b = 0;
            if (zN || objBV == bsVar) {
                objBV = new d(b2Var, b);
                bfVar.CQ(objBV);
            }
            B2(null, bfVar, 0);
            bfVar.Z(false);
            B1(null, bfVar, 0);
            bfVar.CD(-509230273);
            F(null, bfVar, 0);
            G(null, null, bfVar, 0);
            H(null, null, bfVar, 0);
            J(null, bfVar, 0);
            bd0.F(bfVar, 0);
            bfVar.Z(false);
            bfVar.CD(408127586);
            g16.b2 b2VarB = g17.b.B(bfVar);
            boolean zN2 = bfVar.N(b2VarB);
            Object objBV2 = bfVar.BV();
            if (zN2 || objBV2 == bsVar) {
                objBV2 = new d(b2VarB, (byte) 1);
                bfVar.CQ(objBV2);
            }
            c6 c6Var = (c6) l01.b.Q(p70.b8.B(c6.class), l01.b.L(p70.b8.B(c6.class)), null, (p69.g) objBV2, bfVar, 4);
            bfVar.Z(false);
            j93.d8.B(false, null, i9.k.G(606416168, new bn(c6Var, bVar, wVar, b), bfVar), bfVar, 384, 3);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d3.cw(bVar, wVar, i, (byte) 3);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void D(g74.b1 b1Var, p69.b bVar, dt9 dt9Var, i9.d dVar, h9.m mVar, int i, int i24) {
        c06.j jVar;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(739434558);
        int i39 = i;
        if ((i & 6) == 0) {
            i39 = (bfVar.L(b1Var) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i39 |= bfVar.N(bVar) ? 32 : 16;
        }
        int i100 = i24 & 4;
        if (i100 != 0) {
            i39 |= 384;
        } else if ((i & 384) == 0) {
            i39 |= (i & 512) == 0 ? bfVar.L(dt9Var) : bfVar.N(dt9Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i39 |= bfVar.N(dVar) ? 2048 : 1024;
        }
        if (bfVar.C1((i39 & 1171) != 1170, i39 & 1)) {
            if (i100 != 0) {
                dt9Var = null;
            }
            c13.q qVar = new c13.q(5);
            d57.b3 b3Var = (d57.b3) g17.b.C(d57.b3.class, bfVar);
            g12.j jVar2 = (g12.j) g17.b.C(g12.j.class, bfVar);
            g36.r rVar = (g36.r) g17.b.C(g36.r.class, bfVar);
            h9.c6 c6VarBS = h9.j.BS(bVar, bfVar);
            Object objBV = bfVar.BV();
            Object obj = h9.l.B;
            byte b = 0;
            if (objBV == obj) {
                objBV = new r(c6VarBS, b);
                bfVar.CQ(objBV);
            }
            p69.b bVar2 = (p69.b) objBV;
            h9.b7 b7Var = j93.d8.D;
            b3Var.getClass();
            h9.cs csVarB = b7Var.B(Boolean.FALSE);
            h9.b7 b7Var2 = k51.gc.B;
            Object objBV2 = bfVar.BV();
            if (objBV2 == obj) {
                objBV2 = new k51.g8(true);
                bfVar.CQ(objBV2);
            }
            h9.cs csVarB2 = b7Var2.B((k51.g8) objBV2);
            h9.cs csVarB3 = g74.p.B.B(b1Var);
            h9.b7 b7Var3 = k67.gj.B;
            Object objBV3 = bfVar.BV();
            if (objBV3 == obj) {
                objBV3 = h0.ct.M(0, bfVar);
            }
            h9.cs csVarB4 = b7Var3.B((h9.cf) objBV3);
            h9.cs csVarB5 = g74.p.C.B(bVar2);
            h9.b7 b7Var4 = g90.fh.B;
            boolean zL = bfVar.L(jVar2);
            Object objBV4 = bfVar.BV();
            if (zL || objBV4 == obj) {
                int i101 = t.CF;
                objBV4 = new g90.fx(jVar2);
                bfVar.CQ(objBV4);
            }
            h9.cs csVarB6 = b7Var4.B((g90.fx) objBV4);
            h9.b7 b7Var5 = k42.b1.B;
            boolean zL2 = bfVar.L(rVar);
            Object objBV5 = bfVar.BV();
            if (zL2 || objBV5 == obj) {
                objBV5 = new s(rVar, (byte) 0);
                bfVar.CQ(objBV5);
            }
            qVar.C(new h9.cs[]{csVarB, csVarB2, csVarB3, csVarB4, csVarB5, csVarB6, b7Var5.B((p69.b) objBV5)});
            h9.b0 b0Var = m4.cm.X;
            bfVar.CD(-569039624);
            m4.dt dtVar = (m4.dt) bfVar.Q(b0Var);
            Activity activity = (Activity) bfVar.Q(b7.s.B);
            int i102 = Build.VERSION.SDK_INT;
            if (i102 < 33 && activity != null) {
                boolean zL3 = bfVar.L((Configuration) bfVar.Q(m4.bf.B));
                Object objBV6 = bfVar.BV();
                if (zL3 || objBV6 == obj) {
                    c02.q.B.getClass();
                    c02.r rVar2 = c02.p.C;
                    if (i102 >= 34) {
                        jVar = c06.h.D;
                    } else {
                        jVar = i102 >= 30 ? c06.f.D : c06.d.J;
                    }
                    Rect rectD = jVar.B(activity, rVar2.C).B.D();
                    objBV6 = new o6.q((((long) rectD.width()) << 32) | (((long) rectD.height()) & 4294967295L));
                    bfVar.CQ(objBV6);
                }
                o6.q qVar2 = (o6.q) objBV6;
                long j = qVar2.B;
                h9.c6 c6VarBS2 = h9.j.BS(qVar2, bfVar);
                o6.d dVar2 = (o6.d) bfVar.Q(m4.cm.H);
                boolean zL4 = bfVar.L(dtVar) | bfVar.L(dVar2);
                Object objBV7 = bfVar.BV();
                if (zL4 || objBV7 == obj) {
                    objBV7 = new l1(dtVar, c6VarBS2, dVar2);
                    bfVar.CQ(objBV7);
                }
                dtVar = (l1) objBV7;
            }
            bfVar.Z(false);
            qVar.B(b0Var.B(dtVar));
            qVar.B(e50.bf.B.B(ck.B));
            qVar.B(dv0.B.B(dt9Var));
            qVar.B(g90.fv.B.B(Boolean.TRUE));
            ArrayList arrayList = qVar.B;
            h9.j.D((h9.cs[]) arrayList.toArray(new h9.cs[arrayList.size()]), i9.k.G(446051198, new bl(dVar, b), bfVar), bfVar, 48);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new bm((Object) b1Var, (Object) bVar, (Object) dt9Var, (Object) dVar, i, i24, (byte) 0);
        }
    }

    public static final void F(h69.c cVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(692157046);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = i | 2;
        }
        byte b = 2;
        if (bfVar.C1((i24 & 3) != 2, i24 & 1)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                cVar = (h69.c) g17.b.C(h69.c.class, bfVar);
            } else {
                bfVar.C4();
            }
            bfVar.B0();
            boolean zN = bfVar.N(cVar);
            Object objBV = bfVar.BV();
            if (zN || objBV == h9.l.B) {
                objBV = new c73.b(cVar, null, b);
                bfVar.CQ(objBV);
            }
            h9.j.L(bfVar, cVar, (p69.j) objBV);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d3.bm(cVar, i, (byte) 1);
        }
    }

    public static final void G(e81.f7 f7Var, g41.g gVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(341620868);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = i | 2;
        }
        if ((i & 48) == 0) {
            i24 |= 16;
        }
        byte b = 4;
        if (bfVar.C1((i24 & 19) != 18, i24 & 1)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                f7Var = (e81.f7) g17.b.C(e81.f7.class, bfVar);
                gVar = (g41.g) g17.b.C(g41.g.class, bfVar);
            } else {
                bfVar.C4();
            }
            bfVar.B0();
            boolean zN = bfVar.N(f7Var) | bfVar.N(gVar);
            Object objBV = bfVar.BV();
            if (zN || objBV == h9.l.B) {
                objBV = new c63.j(f7Var, gVar, (p58.f) null, b);
                bfVar.CQ(objBV);
            }
            h9.j.P(f7Var, gVar, (p69.j) objBV, bfVar);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d3.cw(f7Var, gVar, i, b);
        }
    }

    public static final void H(pj pjVar, f31.dr drVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1176580972);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = i | 2;
        }
        if ((i & 48) == 0) {
            i24 |= 16;
        }
        if (bfVar.C1((i24 & 19) != 18, i24 & 1)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                pjVar = (pj) g17.b.C(pj.class, bfVar);
                drVar = (f31.dr) g17.b.C(f31.dr.class, bfVar);
            } else {
                bfVar.C4();
            }
            bfVar.B0();
            Context context = (Context) bfVar.Q(m4.bf.C);
            boolean zN = bfVar.N(context) | bfVar.N(pjVar) | bfVar.N(drVar);
            Object objBV = bfVar.BV();
            if (zN || objBV == h9.l.B) {
                objBV = new c63.g((Object) pjVar, (Object) drVar, (Object) context, (p58.f) null, (byte) 1);
                bfVar.CQ(objBV);
            }
            h9.j.N(pjVar, drVar, context, (p69.j) objBV, bfVar);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d3.cw(pjVar, drVar, i, (byte) 1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void J(g12.j jVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1226300438);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = i | 2;
        }
        byte b = 0;
        Object[] objArr = 0;
        if (bfVar.C1((i24 & 3) != 2, i24 & 1)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                jVar = (g12.j) g17.b.C(g12.j.class, bfVar);
            } else {
                bfVar.C4();
            }
            bfVar.B0();
            Context context = (Context) bfVar.Q(m4.bf.C);
            boolean zN = bfVar.N(jVar) | bfVar.N(context);
            Object objBV = bfVar.BV();
            if (zN || objBV == h9.l.B) {
                objBV = new c63.j((Object) jVar, (Object) context, (p58.f) (objArr == true ? 1 : 0), (byte) 1);
                bfVar.CQ(objBV);
            }
            h9.j.P(jVar, context, (p69.j) objBV, bfVar);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new c(jVar, i, b);
        }
    }

    public static final void K(final e59.h hVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-292721082);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = i | 2;
        }
        if (bfVar.C1((i24 & 3) != 2, i24 & 1)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                hVar = (e59.h) g17.b.C(e59.h.class, bfVar);
            } else {
                bfVar.C4();
            }
            bfVar.B0();
            boolean zN = bfVar.N(hVar);
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            final byte b = 0;
            if (zN || objBV == bsVar) {
                objBV = new p69.j() { // from class: d37.fb
                    @Override // p69.j
                    public final Object invoke(Object obj, Object obj2) {
                        byte b44 = b;
                        e59.h hVar2 = hVar;
                        switch (b44) {
                            case 0:
                                Set setKeySet = hVar2.B5.keySet();
                                ArrayList arrayList = new ArrayList();
                                for (Object obj3 : setKeySet) {
                                    String str = ((k32.bp) obj3).B;
                                    if (hVar2.S(str) && !hVar2.T(str) && !hVar2.BW(str)) {
                                        arrayList.add(obj3);
                                    }
                                }
                                ArrayList arrayList2 = new ArrayList(p52.b3.B5(arrayList, 10));
                                int size = arrayList.size();
                                int i39 = 0;
                                while (i39 < size) {
                                    Object obj4 = arrayList.get(i39);
                                    i39++;
                                    arrayList2.add(g18.g.B(((k32.bp) obj4).B));
                                }
                                return new ArrayList(p52.b2.CZ(arrayList2, hVar2.B6));
                            default:
                                return Boolean.valueOf(hVar2.B7);
                        }
                    }
                };
                bfVar.CQ(objBV);
            }
            p69.j jVar = (p69.j) objBV;
            boolean zN2 = bfVar.N(hVar);
            Object objBV2 = bfVar.BV();
            if (zN2 || objBV2 == bsVar) {
                objBV2 = new b7.b5(1, hVar, null, "", "2d38321da3bf", 0, (byte) 5);
                bfVar.CQ(objBV2);
            }
            j3.n nVar = new j3.n(jVar, (p69.g) ((p70.m) objBV2));
            boolean zN3 = bfVar.N(hVar);
            Object objBV3 = bfVar.BV();
            if (zN3 || objBV3 == bsVar) {
                final byte b44 = 1;
                objBV3 = new p69.j() { // from class: d37.fb
                    @Override // p69.j
                    public final Object invoke(Object obj, Object obj2) {
                        byte b410 = b44;
                        e59.h hVar2 = hVar;
                        switch (b410) {
                            case 0:
                                Set setKeySet = hVar2.B5.keySet();
                                ArrayList arrayList = new ArrayList();
                                for (Object obj3 : setKeySet) {
                                    String str = ((k32.bp) obj3).B;
                                    if (hVar2.S(str) && !hVar2.T(str) && !hVar2.BW(str)) {
                                        arrayList.add(obj3);
                                    }
                                }
                                ArrayList arrayList2 = new ArrayList(p52.b3.B5(arrayList, 10));
                                int size = arrayList.size();
                                int i39 = 0;
                                while (i39 < size) {
                                    Object obj4 = arrayList.get(i39);
                                    i39++;
                                    arrayList2.add(g18.g.B(((k32.bp) obj4).B));
                                }
                                return new ArrayList(p52.b2.CZ(arrayList2, hVar2.B6));
                            default:
                                return Boolean.valueOf(hVar2.B7);
                        }
                    }
                };
                bfVar.CQ(objBV3);
            }
            p69.j jVar2 = (p69.j) objBV3;
            boolean zN4 = bfVar.N(hVar);
            Object objBV4 = bfVar.BV();
            if (zN4 || objBV4 == bsVar) {
                objBV4 = new fc(hVar, b);
                bfVar.CQ(objBV4);
            }
            j3.n nVar2 = new j3.n(jVar2, (p69.g) objBV4);
            Object[] objArr = new Object[0];
            Object objBV5 = bfVar.BV();
            if (objBV5 == bsVar) {
                objBV5 = new db((byte) 4);
                bfVar.CQ(objBV5);
            }
            j3.b.G(objArr, nVar, (p69.b) objBV5, bfVar, 384);
            Object[] objArr2 = new Object[0];
            Object objBV6 = bfVar.BV();
            if (objBV6 == bsVar) {
                objBV6 = new db((byte) 5);
                bfVar.CQ(objBV6);
            }
            j3.b.G(objArr2, nVar2, (p69.b) objBV6, bfVar, 384);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d3.bm(hVar, i, (byte) 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00a1  */
    public static final void L(f51.c cVar, g66.bg bgVar, b09 b09Var, d44.fp fpVar, p69.g gVar, h9.m mVar, int i) {
        int i24;
        boolean z;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1947217669);
        int i39 = i;
        if ((i & 6) == 0) {
            i39 = i | 2;
        }
        if ((i & 48) == 0) {
            i39 |= 16;
        }
        if ((i & 384) == 0) {
            i39 |= 128;
        }
        if ((i & 3072) == 0) {
            i39 |= (i & 4096) == 0 ? bfVar.L(fpVar) : bfVar.N(fpVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i39 |= bfVar.N(gVar) ? 16384 : 8192;
        }
        if (bfVar.C1((i39 & 9363) != 9362, i39 & 1)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                cVar = (f51.c) g17.b.C(f51.c.class, bfVar);
                bgVar = (g66.bg) g17.b.C(g66.bg.class, bfVar);
                b09Var = (b09) g17.b.C(b09.class, bfVar);
                i24 = i39 & (-1023);
            } else {
                bfVar.C4();
                i24 = i39 & (-1023);
            }
            bfVar.B0();
            h9.c6 c6VarBS = h9.j.BS(gVar, bfVar);
            Object objN = cVar.N(fpVar.D);
            boolean zN = bfVar.N(cVar);
            if ((i24 & 7168) != 2048) {
                z = false;
                if ((i24 & 4096) != 0 && bfVar.N(fpVar)) {
                    z = true;
                }
            } else {
                z = true;
            }
            boolean zN2 = bfVar.N(b09Var) | bfVar.L(bgVar) | z | zN | bfVar.L(c6VarBS);
            Object objBV = bfVar.BV();
            if (zN2 || objBV == h9.l.B) {
                objBV = new b7.c((Object) cVar, (Object) fpVar, (Object) bgVar, c6VarBS, (Object) b09Var, (byte) 1);
                bfVar.CQ(objBV);
            }
            B5(objN, null, (p69.g) objBV, bfVar, 0, 2);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new b00.h(i, (Object) cVar, (Object) bgVar, (Object) b09Var, (Object) fpVar, (Object) gVar, (byte) 5);
        }
    }

    public static final void M(h54.b bVar, h44.k kVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1148996700);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = i | 2;
        }
        if ((i & 48) == 0) {
            i24 |= 16;
        }
        if (bfVar.C1((i24 & 19) != 18, i24 & 1)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                bVar = (h54.b) g17.b.C(h54.b.class, bfVar);
                kVar = (h44.k) g17.b.C(h44.k.class, bfVar);
            } else {
                bfVar.C4();
            }
            bfVar.B0();
            if (((String) bVar.B.getValue()) != null) {
                bfVar.CD(1128922984);
                boolean zN = bfVar.N(bVar) | bfVar.N(kVar);
                Object objBV = bfVar.BV();
                if (zN || objBV == h9.l.B) {
                    objBV = new b7.b2(bVar, kVar, (byte) 19);
                    bfVar.CQ(objBV);
                }
                h47.d.Q(p51.b2.B, null, (p69.g) objBV, bfVar, 6, 2);
                bfVar.Z(false);
            } else {
                bfVar.CD(1129159390);
                bfVar.Z(false);
            }
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d3.cw(bVar, kVar, i, (byte) 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:118:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:94:0x0112  */
    public static final void N(final h59.g gVar, final d44.p pVar, final g20.b bVar, final p69.g gVar2, final bn1 bn1Var, final p69.b bVar2, final p69.g gVar3, final p69.j jVar, final p69.g gVar4, final p69.g gVar5, final d9 d9Var, final d44.fp fpVar, final p69.k kVar, h9.m mVar, final int i, final int i24) {
        boolean z;
        int i39;
        boolean z8;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1462617095);
        int i100 = i;
        if ((i & 6) == 0) {
            i100 = i | 2;
        }
        if ((i & 48) == 0) {
            i100 |= 16;
        }
        if ((i & 384) == 0) {
            i100 |= bfVar.L(bVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i100 |= (i & 4096) == 0 ? bfVar.L(gVar2) : bfVar.N(gVar2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i100 |= bfVar.N(bn1Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i100 |= bfVar.N(bVar2) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i100 |= (2097152 & i) == 0 ? bfVar.L(gVar3) : bfVar.N(gVar3) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i100 |= bfVar.N(jVar) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i100 |= bfVar.N(gVar4) ? 67108864 : 33554432;
        }
        if ((805306368 & i) == 0) {
            i100 |= bfVar.N(gVar5) ? 536870912 : 268435456;
        }
        int i101 = i24;
        if ((i24 & 6) == 0) {
            i101 = ((i24 & 8) == 0 ? bfVar.L(d9Var) : bfVar.N(d9Var) ? 4 : 2) | i24;
        }
        if ((i24 & 48) == 0) {
            i101 |= (i24 & 64) == 0 ? bfVar.L(fpVar) : bfVar.N(fpVar) ? 32 : 16;
        }
        if ((i24 & 384) == 0) {
            i101 |= bfVar.N(kVar) ? 256 : 128;
        }
        if ((306783379 & i100) == 306783378) {
            z = (i101 & 147) != 146;
        }
        if (bfVar.C1(z, i100 & 1)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                gVar = (h59.g) g17.b.C(h59.g.class, bfVar);
                pVar = (d44.p) g17.b.C(d44.p.class, bfVar);
                i39 = i100 & (-127);
            } else {
                bfVar.C4();
                i39 = i100 & (-127);
            }
            bfVar.B0();
            h9.c6 c6VarBS = h9.j.BS(kVar, bfVar);
            h9.c6 c6VarBS2 = h9.j.BS(gVar2, bfVar);
            h9.c6 c6VarBS3 = h9.j.BS(bn1Var, bfVar);
            h9.c6 c6VarBS4 = h9.j.BS(bVar2, bfVar);
            h9.c6 c6VarBS5 = h9.j.BS(gVar3, bfVar);
            h9.c6 c6VarBS6 = h9.j.BS(jVar, bfVar);
            h9.c6 c6VarBS7 = h9.j.BS(gVar4, bfVar);
            h9.c6 c6VarBS8 = h9.j.BS(gVar5, bfVar);
            h9.c6 c6VarBS9 = h9.j.BS(d9Var, bfVar);
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (objBV == bsVar) {
                objBV = h9.j.B0(bfVar);
                bfVar.CQ(objBV);
            }
            p90.b8 b8Var = (p90.b8) objBV;
            Object objBV2 = bfVar.BV();
            if (objBV2 == bsVar) {
                objBV2 = h0.ct.M(0, bfVar);
            }
            h9.cf cfVar = (h9.cf) objBV2;
            h59.g gVar6 = gVar;
            Object objN = gVar6.N(fpVar != null ? fpVar.D : null);
            Integer numValueOf = Integer.valueOf(cfVar.N());
            boolean zN = bfVar.N(gVar6);
            if ((i101 & 112) != 32) {
                int i102 = i101 & 64;
                z8 = false;
                if (i102 != 0 && bfVar.N(fpVar)) {
                    z8 = true;
                }
            } else {
                z8 = true;
            }
            boolean zL = bfVar.L(c6VarBS) | bfVar.L(c6VarBS8) | ((((i39 & 896) ^ 384) > 256 && bfVar.L(bVar)) || (i39 & 384) == 256) | bfVar.L(c6VarBS7) | bfVar.L(c6VarBS4) | zN | z8 | bfVar.N(b8Var) | bfVar.L(c6VarBS5) | bfVar.N(pVar) | bfVar.L(c6VarBS6) | bfVar.L(c6VarBS9) | bfVar.L(c6VarBS3) | bfVar.L(c6VarBS2);
            Object objBV3 = bfVar.BV();
            if (zL || objBV3 == bsVar) {
                objBV3 = new g0(gVar, fpVar, c6VarBS4, b8Var, pVar, bVar, c6VarBS8, c6VarBS, c6VarBS5, c6VarBS6, c6VarBS7, cfVar, c6VarBS9, c6VarBS3, c6VarBS2);
                bfVar.CQ(objBV3);
            }
            B5(objN, numValueOf, (p69.g) objBV3, bfVar, 0, 0);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new p69.j() { // from class: d37.g1
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iC2 = h9.j.C2(i | 1);
                    int iC3 = h9.j.C2(i24);
                    gm.N(gVar, pVar, bVar, gVar2, bn1Var, bVar2, gVar3, jVar, gVar4, gVar5, d9Var, fpVar, kVar, (h9.m) obj, iC2, iC3);
                    return p51.b2.B;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00bd  */
    public static final void P(d44.p pVar, d44.fp fpVar, g20.b bVar, final h59.g gVar, h9.c6 c6Var, h9.c6 c6Var2, h9.c6 c6Var3, h9.c6 c6Var4, h9.c6 c6Var5, h9.c6 c6Var6, h9.c6 c6Var7, h9.c6 c6Var8, h9.c6 c6Var9, h9.cf cfVar, p70.b7 b7Var, p90.b8 b8Var, boolean z) {
        boolean z8;
        final h59.d dVar = (h59.d) gVar.N(fpVar != null ? fpVar.D : null);
        if (dVar != null) {
            String str = dVar.K1;
            h59.c cVar = dVar.JX;
            if (gVar.G(fpVar != null ? fpVar.D : null, dVar)) {
                final byte b = 0;
                if (!((Boolean) ((p69.b) c6Var.getValue()).invoke()).booleanValue()) {
                    b7Var.CF = p90.b9.BF(b8Var, null, 0, new g2(pVar, fpVar, bVar, gVar, c6Var4, c6Var, c6Var2, c6Var3, c6Var5, c6Var6, c6Var7, c6Var8, c6Var9, cfVar, b7Var, b8Var, z), 3);
                    return;
                }
                pVar.getClass();
                d44.d dVar2 = new d44.d(pVar, str, 6, b);
                String str2 = dVar.JZ;
                String str3 = dVar.K0;
                g67.k kVarN = d44.ct.N(str);
                b61.g gVar2 = new b61.g((Object) dVar2, (Object) c6Var5, (Object) dVar, (byte) 8);
                p69.b bVar2 = new p69.b() { // from class: d37.fs
                    @Override // p69.b
                    public final Object invoke() {
                        byte b44 = b;
                        h59.d dVar3 = dVar;
                        h59.g gVar3 = gVar;
                        switch (b44) {
                            case 0:
                                gVar3.P(dVar3);
                                return p51.b2.B;
                            default:
                                return Boolean.valueOf(gVar3.M(dVar3));
                        }
                    }
                };
                c09.b3 b3Var = new c09.b3((Object) gVar, (Object) dVar, (Object) c6Var6, (byte) 4);
                final byte b44 = 1;
                p69.b bVar3 = new p69.b() { // from class: d37.fs
                    @Override // p69.b
                    public final Object invoke() {
                        byte b410 = b44;
                        h59.d dVar3 = dVar;
                        h59.g gVar3 = gVar;
                        switch (b410) {
                            case 0:
                                gVar3.P(dVar3);
                                return p51.b2.B;
                            default:
                                return Boolean.valueOf(gVar3.M(dVar3));
                        }
                    }
                };
                g74.b1 b1Var = dVar.K2;
                if (d44.p.G(pVar, str2, str3, kVarN, gVar2, bVar2, b3Var, bVar3, b1Var, new d44.gf(dVar, str, 6, b1Var), new ft(cfVar, b), null, 1024)) {
                    return;
                }
                if (dl.C(bVar)) {
                    boolean zC7 = f04.f0.C7(bVar);
                    int iOrdinal = cVar.ordinal();
                    z8 = true;
                    if (iOrdinal == 1 ? zC7 : iOrdinal == 3) {
                        z8 = false;
                    }
                } else {
                    z8 = false;
                }
                if (z && (z8 || ((Boolean) ((p69.g) c6Var2.getValue()).invoke(cVar)).booleanValue())) {
                    b7Var.CF = p90.b9.BF(b8Var, null, 0, new g5(c6Var7, gVar, dVar, c6Var8, c6Var9, fpVar, c6Var, b7Var, b8Var, pVar, bVar, c6Var2, c6Var3, c6Var4, c6Var5, c6Var6, cfVar), 3);
                    return;
                }
                gVar.P(dVar);
                ((p69.k) c6Var3.getValue()).invoke(cVar, str != null ? new g28.d(str) : null, dVar.K2);
                p69.b bVar4 = dVar.K3;
                if (bVar4 != null) {
                    bVar4.invoke();
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:68:0x012c  */
    public static final void Q(final h61.c cVar, final d44.p pVar, final n nVar, final g21.k kVar, final tp tpVar, final g66.bg bgVar, final d44.fp fpVar, final p69.b bVar, h9.m mVar, final int i) {
        int i24;
        boolean z;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1346907306);
        int i39 = i;
        if ((i & 6) == 0) {
            i39 = i | 2;
        }
        if ((i & 48) == 0) {
            i39 |= 16;
        }
        if ((i & 384) == 0) {
            i39 |= 128;
        }
        if ((i & 3072) == 0) {
            i39 |= 1024;
        }
        if ((i & 24576) == 0) {
            i39 |= 8192;
        }
        if ((196608 & i) == 0) {
            i39 |= 65536;
        }
        if ((1572864 & i) == 0) {
            i39 |= (i & 2097152) == 0 ? bfVar.L(fpVar) : bfVar.N(fpVar) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i39 |= bfVar.N(bVar) ? 8388608 : 4194304;
        }
        if (bfVar.C1((4793491 & i39) != 4793490, i39 & 1)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                cVar = (h61.c) g17.b.C(h61.c.class, bfVar);
                pVar = (d44.p) g17.b.C(d44.p.class, bfVar);
                nVar = (n) g17.b.C(n.class, bfVar);
                kVar = (g21.k) g17.b.C(g21.k.class, bfVar);
                tpVar = (tp) g17.b.C(tp.class, bfVar);
                bgVar = (g66.bg) g17.b.C(g66.bg.class, bfVar);
                i24 = i39 & (-524287);
            } else {
                bfVar.C4();
                i24 = i39 & (-524287);
            }
            bfVar.B0();
            n nVar2 = nVar;
            com.anthropic.claude.app.w.B(nVar2, bfVar, 8);
            h61.c cVar2 = cVar;
            h61.d dVar = (h61.d) cVar2.N(fpVar != null ? fpVar.D : null);
            if (dVar == null) {
                h9.ct ctVarB5 = bfVar.B5();
                if (ctVarB5 != null) {
                    final byte b = 0;
                    ctVarB5.F = new p69.j() { // from class: d37.fw
                        @Override // p69.j
                        public final Object invoke(Object obj, Object obj2) {
                            byte b44 = b;
                            p51.b2 b2Var = p51.b2.B;
                            int i100 = i;
                            switch (b44) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int iC2 = h9.j.C2(i100 | 1);
                                    gm.Q(cVar, pVar, nVar, kVar, tpVar, bgVar, fpVar, bVar, (h9.m) obj, iC2);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int iC3 = h9.j.C2(i100 | 1);
                                    gm.Q(cVar, pVar, nVar, kVar, tpVar, bgVar, fpVar, bVar, (h9.m) obj, iC3);
                                    break;
                            }
                            return b2Var;
                        }
                    };
                    return;
                }
                return;
            }
            h9.c6 c6VarBS = h9.j.BS(bVar, bfVar);
            k54.k kVarD = k54.l.D(bfVar);
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (objBV == bsVar) {
                objBV = h9.j.B0(bfVar);
                bfVar.CQ(objBV);
            }
            p90.b8 b8Var = (p90.b8) objBV;
            Object objBV2 = bfVar.BV();
            if (objBV2 == bsVar) {
                objBV2 = h0.ct.M(0, bfVar);
            }
            h9.cf cfVar = (h9.cf) objBV2;
            Integer numValueOf = Integer.valueOf(cfVar.N());
            boolean zN = bfVar.N(cVar2);
            if ((3670016 & i24) != 1048576) {
                z = false;
                if ((i24 & 2097152) != 0 && bfVar.N(fpVar)) {
                    z = true;
                }
            } else {
                z = true;
            }
            boolean zN2 = bfVar.N(dVar) | z | zN | bfVar.N(pVar) | bfVar.N(b8Var) | bfVar.L(bgVar) | bfVar.N(nVar2) | bfVar.N(tpVar) | bfVar.N(kVar) | bfVar.L(c6VarBS) | bfVar.N(kVarD);
            Object objBV3 = bfVar.BV();
            if (zN2 || objBV3 == bsVar) {
                objBV3 = new fx(cVar, fpVar, dVar, pVar, b8Var, cfVar, nVar, tpVar, kVarD, bgVar, kVar, c6VarBS, (byte) 0);
                bfVar.CQ(objBV3);
            }
            B5(dVar, numValueOf, (p69.g) objBV3, bfVar, 0, 0);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB6 = bfVar.B5();
        if (ctVarB6 != null) {
            final byte b44 = 1;
            ctVarB6.F = new p69.j() { // from class: d37.fw
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b410 = b44;
                    p51.b2 b2Var = p51.b2.B;
                    int i100 = i;
                    switch (b410) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iC2 = h9.j.C2(i100 | 1);
                            gm.Q(cVar, pVar, nVar, kVar, tpVar, bgVar, fpVar, bVar, (h9.m) obj, iC2);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iC3 = h9.j.C2(i100 | 1);
                            gm.Q(cVar, pVar, nVar, kVar, tpVar, bgVar, fpVar, bVar, (h9.m) obj, iC3);
                            break;
                    }
                    return b2Var;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0086  */
    public static final void R(h64.n nVar, d44.fp fpVar, p69.g gVar, h9.m mVar, int i) {
        boolean z;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1046416202);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = i | 2;
        }
        if ((i & 48) == 0) {
            i24 |= (i & 64) == 0 ? bfVar.L(fpVar) : bfVar.N(fpVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i24 |= bfVar.N(gVar) ? 256 : 128;
        }
        if (bfVar.C1((i24 & 147) != 146, i24 & 1)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                nVar = (h64.n) g17.b.C(h64.n.class, bfVar);
            } else {
                bfVar.C4();
            }
            int i39 = i24 & (-15);
            bfVar.B0();
            h9.c6 c6VarBS = h9.j.BS(gVar, bfVar);
            g74.s sVar = (g74.s) nVar.N(fpVar.D);
            boolean zN = bfVar.N(nVar);
            if ((i39 & 112) != 32) {
                z = false;
                if ((i39 & 64) != 0 && bfVar.N(fpVar)) {
                    z = true;
                }
            } else {
                z = true;
            }
            boolean zL = bfVar.L(c6VarBS) | z | zN;
            Object objBV = bfVar.BV();
            if (zL || objBV == h9.l.B) {
                objBV = new b00.j((Object) nVar, (Object) fpVar, (Object) c6VarBS, (byte) 8);
                bfVar.CQ(objBV);
            }
            B5(sVar, null, (p69.g) objBV, bfVar, 0, 2);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new b00.k((Object) nVar, (Object) fpVar, (Object) gVar, i, (byte) 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0095  */
    public static final void S(h66.c cVar, g66.b2 b2Var, d44.fp fpVar, p69.j jVar, h9.m mVar, int i) {
        boolean z;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1028820374);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = i | 2;
        }
        if ((i & 48) == 0) {
            i24 |= 16;
        }
        if ((i & 384) == 0) {
            i24 |= (i & 512) == 0 ? bfVar.L(fpVar) : bfVar.N(fpVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i24 |= bfVar.N(jVar) ? 2048 : 1024;
        }
        if (bfVar.C1((i24 & 1171) != 1170, i24 & 1)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                cVar = (h66.c) g17.b.C(h66.c.class, bfVar);
                b2Var = (g66.b2) g17.b.C(g66.b2.class, bfVar);
            } else {
                bfVar.C4();
            }
            int i39 = i24 & (-127);
            bfVar.B0();
            h9.c6 c6VarBS = h9.j.BS(jVar, bfVar);
            Object objN = cVar.N(fpVar != null ? fpVar.D : null);
            boolean zN = bfVar.N(cVar);
            if ((i39 & 896) != 256) {
                z = false;
                if ((i39 & 512) != 0 && bfVar.N(fpVar)) {
                    z = true;
                }
            } else {
                z = true;
            }
            boolean zN2 = bfVar.N(b2Var) | bfVar.L(c6VarBS) | z | zN;
            Object objBV = bfVar.BV();
            if (zN2 || objBV == h9.l.B) {
                objBV = new d2.c3((Object) cVar, (Object) fpVar, (Object) c6VarBS, (Object) b2Var, (byte) 5);
                bfVar.CQ(objBV);
            }
            B5(objN, null, (p69.g) objBV, bfVar, 0, 2);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new dd((Object) cVar, (Object) b2Var, (Object) fpVar, (Object) jVar, i, (byte) 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:132:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:96:0x0117  */
    public static final void T(j63.bb bbVar, h70.x xVar, g20.b bVar, cq2 cq2Var, p69.g gVar, p69.g gVar2, p69.g gVar3, Set set, Object obj, d44.fp fpVar, p69.j jVar, h9.m mVar, int i, int i24) {
        boolean z;
        boolean z8;
        boolean z10;
        z9.b4 b4VarC;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-955490281);
        int i39 = i;
        if ((i & 6) == 0) {
            i39 = ((i & 8) == 0 ? bfVar.L(bbVar) : bfVar.N(bbVar) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i39 |= (i & 64) == 0 ? bfVar.L(xVar) : bfVar.N(xVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i39 |= bfVar.L(bVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i39 |= (i & 4096) == 0 ? bfVar.L(cq2Var) : bfVar.N(cq2Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i39 |= (32768 & i) == 0 ? bfVar.L(gVar) : bfVar.N(gVar) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i39 |= bfVar.N(gVar2) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i39 |= bfVar.N(gVar3) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i39 |= (16777216 & i) == 0 ? bfVar.L(set) : bfVar.N(set) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i39 |= bfVar.N(obj) ? 67108864 : 33554432;
        }
        if ((805306368 & i) == 0) {
            i39 |= (1073741824 & i) == 0 ? bfVar.L(fpVar) : bfVar.N(fpVar) ? 536870912 : 268435456;
        }
        int i100 = i24;
        if ((i24 & 6) == 0) {
            i100 = i24 | (bfVar.N(jVar) ? 4 : 2);
        }
        if ((306783379 & i39) == 306783378) {
            z = (i100 & 3) != 2;
        }
        if (bfVar.C1(z, i39 & 1)) {
            bfVar.C6();
            if ((i & 1) != 0 && !bfVar.BC()) {
                bfVar.C4();
            }
            bfVar.B0();
            g74.b0 b0Var = fpVar != null ? fpVar.D : null;
            h9.c6 c6VarBS = h9.j.BS(jVar, bfVar);
            h9.c6 c6VarBS2 = h9.j.BS(gVar3, bfVar);
            h9.c6 c6VarBS3 = h9.j.BS(gVar, bfVar);
            h9.c6 c6VarBS4 = h9.j.BS(gVar2, bfVar);
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (objBV == bsVar) {
                objBV = h9.j.B0(bfVar);
                bfVar.CQ(objBV);
            }
            p90.b8 b8Var = (p90.b8) objBV;
            boolean zR = bbVar.R(b0Var);
            boolean zF = xVar.F(b0Var);
            h70.b2 b2Var = (h70.b2) xVar.N(b0Var);
            j63.c0 c0VarB9 = bbVar.B9(b0Var);
            if (b0Var == null || !bbVar.BR(b0Var, c0VarB9)) {
                z8 = false;
            } else {
                j4.x xVar2 = bbVar.G;
                if (!xVar2.isEmpty()) {
                    ListIterator listIterator = xVar2.listIterator();
                    while (true) {
                        j4.b6 b6Var = (j4.b6) listIterator;
                        if (b6Var.hasNext()) {
                            j63.b3 b3Var = (j63.b3) b6Var.next();
                            if (p70.q.H(b3Var.B40(), c0VarB9) && j63.bb.W(b3Var, b0Var) && !j63.bb.B2(b3Var, b0Var)) {
                                z8 = false;
                            }
                        }
                    }
                }
                z8 = true;
            }
            h9.c6 c6VarBS5 = h9.j.BS(Boolean.valueOf(z8), bfVar);
            if (!zR) {
                z10 = zF;
            }
            Object[] objArr = {Boolean.valueOf(z10), c0VarB9, b2Var, set, obj};
            if (zR || b2Var == null || b2Var.JZ != 1 || b2Var.JX != h70.b0.CF) {
                bfVar.CD(896938142);
                b4VarC = (z9.b4) bfVar.Q(b00.b1.B);
            } else {
                bfVar.CD(896936466);
                b4VarC = mn.C(bfVar);
            }
            bfVar.Z(false);
            boolean z11 = true;
            if ((((i39 & 14) ^ 6) <= 4 || !bfVar.N(bbVar)) && (i39 & 6) != 4) {
                z11 = false;
            }
            boolean zM = bfVar.M(zR) | bfVar.N(b0Var) | z11 | bfVar.N(c0VarB9) | bfVar.L(c6VarBS5);
            boolean z12 = true;
            if ((((i39 & 7168) ^ 3072) <= 2048 || !bfVar.N(cq2Var)) && (i39 & 3072) != 2048) {
                z12 = false;
            }
            boolean z13 = zM | z12;
            boolean z14 = true;
            if ((((i39 & 112) ^ 48) <= 32 || !bfVar.N(xVar)) && (i39 & 48) != 32) {
                z14 = false;
            }
            boolean zM2 = bfVar.M(zF) | bfVar.L(c6VarBS) | z14 | z13 | bfVar.L(c6VarBS2);
            boolean z15 = true;
            if ((((i39 & 896) ^ 384) <= 256 || !bfVar.L(bVar)) && (i39 & 384) != 256) {
                z15 = false;
            }
            boolean zL = bfVar.L(c6VarBS4) | bfVar.N(b2Var) | z15 | zM2 | bfVar.N(b8Var) | bfVar.L(c6VarBS3);
            Object objBV2 = bfVar.BV();
            if (zL || objBV2 == bsVar) {
                objBV2 = new fv(bbVar, b0Var, c0VarB9, c6VarBS5, zR, zF, bVar, b2Var, b8Var, cq2Var, c6VarBS, xVar, c6VarBS2, c6VarBS3, c6VarBS4);
                bfVar.CQ(objBV2);
            }
            h47.d.R(objArr, b4VarC, (p69.g) objBV2, bfVar, 0, 0);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new ct(bbVar, xVar, bVar, cq2Var, gVar, gVar2, gVar3, set, obj, fpVar, jVar, i, i24);
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001b  */
    public static final void V(j63.bb bbVar, g74.b0 b0Var, h9.c6 c6Var, h70.x xVar, h70.b2 b2Var, j63.c0 c0Var) {
        boolean z;
        h70.b2 b2Var2 = null;
        if (b2Var != null && (!xVar.M(b2Var) || b0Var == null || xVar.N(b0Var) == b2Var)) {
            b2Var2 = b2Var;
        }
        if (c0Var == null) {
            z = bbVar.R(b0Var);
        }
        if (b2Var == null || b2Var2 != null || z) {
            h70.b2 b2Var3 = b2Var2;
            if (b2Var2 != null && b2Var2.B42() && z) {
                b2Var3 = null;
                if (b2Var2.B42() && xVar.N(b0Var) == b2Var2) {
                    xVar.S(b0Var);
                    g59.b1 b1Var = g59.b1.B;
                    g59.b1.C("staged send dropped", new g59.b2[]{g04.b.BC("reason", g04.b.B1(h70.w.CH))}, "navigation");
                }
            }
            ((p69.j) c6Var.getValue()).invoke(b2Var3, c0Var);
        }
    }

    public static final void W(h70.x xVar, g74.b0 b0Var, j63.bb bbVar, h9.c6 c6Var, h9.c6 c6Var2, int i, j63.c0 c0Var) {
        c72.bf bfVar;
        boolean z = xVar.S(b0Var) != null;
        boolean z8 = false;
        if (BC(c0Var) && !bbVar.BM(b0Var, c0Var, new c72.c3((byte) 16), false).B().isEmpty()) {
            z8 = true;
        }
        if (z8 && (bfVar = bbVar.J) != null) {
            bfVar.C(new c72.bv(12, "user_error", false, "chat_off"));
        }
        if (z || z8) {
            ((p69.g) c6Var.getValue()).invoke(new g35.h(i));
        }
        if (BC(c0Var)) {
            return;
        }
        ((p69.j) c6Var2.getValue()).invoke(null, c0Var);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x002a  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final j63.c0 X(j63.bb bbVar, cq2 cq2Var, j63.c0 c0Var) {
        boolean z;
        boolean z8;
        String str = cq2Var.D;
        if (c0Var == null) {
            return c0Var;
        }
        synchronized (bbVar.D) {
            try {
                if (bbVar.S.containsKey(c0Var)) {
                    k32.dg dgVar = (k32.dg) bbVar.S.get(c0Var);
                    String str2 = dgVar != null ? dgVar.B : null;
                    z = str2 != null ? str2.equals(str) : false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            return c0Var;
        }
        synchronized (bbVar.D) {
            z8 = bbVar.S.get(c0Var) == null;
        }
        j63.c1 c1Var = new j63.c1(z8 ? new k32.bp(cq2Var.B()).B : bbVar.B.B().D());
        synchronized (bbVar.D) {
            if (z8) {
                try {
                    bbVar.S.put(c1Var, new k32.dg(str));
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            j4.x xVar = bbVar.G;
            if (!xVar.isEmpty()) {
                ListIterator listIterator = xVar.listIterator();
                while (true) {
                    j4.b6 b6Var = (j4.b6) listIterator;
                    if (!b6Var.hasNext()) {
                        break;
                    }
                    if (p70.q.H(((j63.b3) b6Var.next()).B40(), c0Var)) {
                        bbVar.T.put(c0Var, c1Var);
                        break;
                    }
                }
            }
            j4.x xVar2 = bbVar.G;
            int size = xVar2.size();
            for (int i = 0; i < size; i++) {
                j63.b3 b3VarB38 = (j63.b3) xVar2.get(i);
                if ((b3VarB38.B47() instanceof j63.bk) && p70.q.H(((j63.bk) b3VarB38.B47()).CX(), c0Var)) {
                    b3VarB38 = j63.b3.B38(b3VarB38, null, i93.cc.T((j63.bk) b3VarB38.B47(), c1Var), null, null, 0L, null, null, 509);
                }
                xVar2.set(i, b3VarB38);
            }
        }
        return c1Var;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0088  */
    /* JADX WARN: Code duplicated, block: B:54:0x009a  */
    public static final void Z(h70.b5 b5Var, d44.fp fpVar, p69.g gVar, h9.m mVar, int i) {
        boolean z;
        boolean z8;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1088178534);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = ((i & 8) == 0 ? bfVar.L(b5Var) : bfVar.N(b5Var) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= (i & 64) == 0 ? bfVar.L(fpVar) : bfVar.N(fpVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i24 |= bfVar.N(gVar) ? 256 : 128;
        }
        if (bfVar.C1((i24 & 147) != 146, i24 & 1)) {
            bfVar.C6();
            if ((i & 1) != 0 && !bfVar.BC()) {
                bfVar.C4();
            }
            bfVar.B0();
            h9.c6 c6VarBS = h9.j.BS(gVar, bfVar);
            Object objN = b5Var.N(fpVar != null ? fpVar.D : null);
            if (((i24 & 14) ^ 6) <= 4 || !bfVar.N(b5Var)) {
                z = (i24 & 6) == 4;
            }
            if ((i24 & 112) != 32) {
                z8 = false;
                if ((i24 & 64) != 0 && bfVar.N(fpVar)) {
                    z8 = true;
                }
            } else {
                z8 = true;
            }
            boolean zL = bfVar.L(c6VarBS) | z8 | z;
            Object objBV = bfVar.BV();
            if (zL || objBV == h9.l.B) {
                objBV = new b00.j((Object) b5Var, (Object) fpVar, (Object) c6VarBS, (byte) 9);
                bfVar.CQ(objBV);
            }
            B5(objN, null, (p69.g) objBV, bfVar, 0, 2);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new b00.k((Object) b5Var, (Object) fpVar, (Object) gVar, i, (byte) 3);
        }
    }
}
