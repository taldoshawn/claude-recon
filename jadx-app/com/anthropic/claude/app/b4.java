package com.anthropic.claude.app;

import android.app.Activity;
import android.os.Build;
import android.view.WindowManager;
import d37.gd;
import d37.jh;
import d54.dk;
import g66.bg;
import h9.bf;
import h9.bs;
import h9.c6;
import h9.ct;
import i97.w7;
import j29.bh;
import m4.cm;
import m4.dt;
import m90.jm;

/* JADX INFO: loaded from: classes.dex */
public abstract class b4 {
    /* JADX WARN: Code duplicated, block: B:107:0x026c  */
    /* JADX WARN: Code duplicated, block: B:126:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:133:0x02fb  */
    public static final void B(p69.b bVar, p69.b bVar2, p69.b bVar3, p69.g gVar, p93.p pVar, p93.p pVar2, p92.p pVar3, j29.c cVar, p69.j jVar, h9.m mVar, int i) {
        int i24;
        boolean z;
        boolean z8;
        boolean z10;
        j29.c cVarC = cVar;
        bf bfVar = (bf) mVar;
        bfVar.CG(-489898652);
        int i39 = i;
        if ((i & 6) == 0) {
            i39 = (bfVar.N(bVar) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i39 |= bfVar.N(bVar2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i39 |= bfVar.N(bVar3) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i39 |= bfVar.N(gVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i39 |= (32768 & i) == 0 ? bfVar.L(pVar) : bfVar.N(pVar) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i39 |= 65536;
        }
        if ((1572864 & i) == 0) {
            i39 |= 524288;
        }
        if ((12582912 & i) == 0) {
            i39 |= 4194304;
        }
        if ((i & 100663296) == 0) {
            i39 |= (134217728 & i) == 0 ? bfVar.L(jVar) : bfVar.N(jVar) ? 67108864 : 33554432;
        }
        if (bfVar.C1((38347923 & i39) != 38347922, i39 & 1)) {
            bfVar.C6();
            int i100 = i & 1;
            bs bsVar = h9.l.B;
            final byte b = 0;
            if (i100 == 0 || bfVar.BC()) {
                Boolean bool = (Boolean) ((g56.b9) g17.b.C(g56.b9.class, bfVar)).R.getValue();
                boolean zBooleanValue = bool.booleanValue();
                bh bhVar = (bh) g17.b.C(bh.class, bfVar);
                boolean zM = bfVar.M(zBooleanValue) | bfVar.N(bhVar);
                Object objBV = bfVar.BV();
                Object obj = objBV;
                if (zM || objBV == bsVar) {
                    b7.b1 b1Var = new b7.b1(zBooleanValue, (Object) bhVar, (byte) 19);
                    bfVar.CQ(b1Var);
                    obj = b1Var;
                }
                h47.d.P(bhVar, bool, null, (p69.g) obj, bfVar, 8);
                pVar2 = bhVar.F.J;
                boolean z11 = false;
                gd gdVar = new gd(g17.b.C(e59.j.class, bfVar), e59.j.class, "byAnyAccountInThisRunOrTheOneRestored", "getByAnyAccountInThisRunOrTheOneRestored()Z", 0, (byte) 2);
                bfVar.CD(418184203);
                final j29.b6 b6Var = (j29.b6) g17.b.C(j29.b6.class, bfVar);
                final Activity activity = (Activity) bfVar.Q(b7.s.B);
                if (activity == null) {
                    bfVar.Z(false);
                    pVar3 = null;
                } else {
                    boolean zN = bfVar.N(b6Var) | bfVar.N(activity);
                    Object objBV2 = bfVar.BV();
                    Object obj2 = objBV2;
                    if (zN || objBV2 == bsVar) {
                        p69.g gVar2 = new p69.g() { // from class: j29.bb
                            @Override // p69.g
                            public final Object invoke(Object obj3) {
                                p69.b bbVar;
                                byte b44 = b;
                                Activity activity2 = activity;
                                b6 b6Var2 = b6Var;
                                switch (b44) {
                                    case 0:
                                        boolean z12 = b6Var2.D;
                                        p51.p pVar4 = b6Var2.G;
                                        if (z12 && b6Var2.B.B()) {
                                            if (b6Var2.D) {
                                                Activity activity3 = b6Var2.F;
                                                if (activity3 != null) {
                                                    activity3.unregisterScreenCaptureCallback(c12.b.D(pVar4.getValue()));
                                                }
                                                b6Var2.F = null;
                                            }
                                            activity2.registerScreenCaptureCallback(activity2.getMainExecutor(), c12.b.D(pVar4.getValue()));
                                            b6Var2.F = activity2;
                                        }
                                        return new b7.f(b6Var2, (byte) 28);
                                    default:
                                        if (Build.VERSION.SDK_INT >= 35) {
                                            if (b6Var2.D && b6Var2.B.B()) {
                                                WindowManager windowManager = activity2.getWindowManager();
                                                b98.x xVar = new b98.x(b6Var2, (byte) 4);
                                                xVar.accept(Integer.valueOf(windowManager.addScreenRecordingCallback(activity2.getMainExecutor(), xVar)));
                                                b6Var2.L++;
                                                bbVar = new j20.b7(windowManager, xVar, b6Var2, (byte) 15);
                                            }
                                            return new dk(bbVar, (byte) 16);
                                        }
                                        b6Var2.getClass();
                                        bbVar = new j24.bb((byte) 22);
                                        return new dk(bbVar, (byte) 16);
                                }
                            }
                        };
                        bfVar.CQ(gVar2);
                        obj2 = gVar2;
                    }
                    h9.j.H(activity, b6Var, (p69.g) obj2, bfVar);
                    Object objBV3 = bfVar.BV();
                    Object obj3 = objBV3;
                    if (objBV3 == bsVar) {
                        p92.k kVarB = jm.B(0, 0, null, 6);
                        bfVar.CQ(kVarB);
                        obj3 = kVarB;
                    }
                    pVar3 = (p92.p) obj3;
                    boolean zN2 = bfVar.N(b6Var) | bfVar.N(pVar3);
                    Object objBV4 = bfVar.BV();
                    Object obj4 = objBV4;
                    if (zN2 || objBV4 == bsVar) {
                        g63.d dVar = new g63.d((Object) b6Var, (Object) pVar3, false, (p58.f) (z11 ? 1 : 0), (byte) 21);
                        bfVar.CQ(dVar);
                        obj4 = dVar;
                    }
                    h9.j.L(bfVar, b6Var, (p69.j) obj4);
                    if (((bg) g17.b.C(bg.class, bfVar)).K()) {
                        bfVar.CD(-1573848618);
                        boolean zN3 = bfVar.N(b6Var) | bfVar.N(activity);
                        Object objBV5 = bfVar.BV();
                        Object obj5 = objBV5;
                        if (zN3 || objBV5 == bsVar) {
                            final byte b44 = 1;
                            p69.g gVar3 = new p69.g() { // from class: j29.bb
                                @Override // p69.g
                                public final Object invoke(Object obj6) {
                                    p69.b bbVar;
                                    byte b410 = b44;
                                    Activity activity2 = activity;
                                    b6 b6Var2 = b6Var;
                                    switch (b410) {
                                        case 0:
                                            boolean z12 = b6Var2.D;
                                            p51.p pVar4 = b6Var2.G;
                                            if (z12 && b6Var2.B.B()) {
                                                if (b6Var2.D) {
                                                    Activity activity3 = b6Var2.F;
                                                    if (activity3 != null) {
                                                        activity3.unregisterScreenCaptureCallback(c12.b.D(pVar4.getValue()));
                                                    }
                                                    b6Var2.F = null;
                                                }
                                                activity2.registerScreenCaptureCallback(activity2.getMainExecutor(), c12.b.D(pVar4.getValue()));
                                                b6Var2.F = activity2;
                                            }
                                            return new b7.f(b6Var2, (byte) 28);
                                        default:
                                            if (Build.VERSION.SDK_INT >= 35) {
                                                if (b6Var2.D && b6Var2.B.B()) {
                                                    WindowManager windowManager = activity2.getWindowManager();
                                                    b98.x xVar = new b98.x(b6Var2, (byte) 4);
                                                    xVar.accept(Integer.valueOf(windowManager.addScreenRecordingCallback(activity2.getMainExecutor(), xVar)));
                                                    b6Var2.L++;
                                                    bbVar = new j20.b7(windowManager, xVar, b6Var2, (byte) 15);
                                                }
                                                return new dk(bbVar, (byte) 16);
                                            }
                                            b6Var2.getClass();
                                            bbVar = new j24.bb((byte) 22);
                                            return new dk(bbVar, (byte) 16);
                                    }
                                }
                            };
                            bfVar.CQ(gVar3);
                            obj5 = gVar3;
                        }
                        h9.j.H(activity, b6Var, (p69.g) obj5, bfVar);
                        dt dtVar = (dt) bfVar.Q(cm.X);
                        boolean zN4 = bfVar.N(b6Var) | bfVar.L(dtVar) | bfVar.L(gdVar) | bfVar.N(pVar3);
                        Object objBV6 = bfVar.BV();
                        Object obj6 = objBV6;
                        if (zN4 || objBV6 == bsVar) {
                            w7 w7Var = new w7((Object) b6Var, (Object) dtVar, (Object) gdVar, (Object) pVar3, (byte) 16);
                            bfVar.CQ(w7Var);
                            obj6 = w7Var;
                        }
                        h9.j.P(b6Var, dtVar, (p69.j) obj6, bfVar);
                        bfVar.Z(false);
                    } else {
                        bfVar.CD(-1573048105);
                        bfVar.Z(false);
                    }
                    bfVar.Z(false);
                }
                cVarC = j29.q.C(bfVar);
                i24 = i39 & (-33488897);
            } else {
                bfVar.C4();
                i24 = i39 & (-33488897);
            }
            bfVar.B0();
            c6 c6VarBS = h9.j.BS(bVar2, bfVar);
            c6 c6VarBS2 = h9.j.BS(bVar3, bfVar);
            c6 c6VarBS3 = h9.j.BS(gVar, bfVar);
            boolean zL = bfVar.L(c6VarBS);
            Object objBV7 = bfVar.BV();
            Object obj7 = objBV7;
            if (zL || objBV7 == bsVar) {
                d37.r rVar = new d37.r(c6VarBS, (byte) 6);
                bfVar.CQ(rVar);
                obj7 = rVar;
            }
            p69.b bVar4 = (p69.b) obj7;
            boolean zL2 = bfVar.L(c6VarBS2) | bfVar.N(cVarC);
            int i101 = (234881024 & i24) ^ 100663296;
            if (i101 <= 67108864 || !bfVar.N(jVar)) {
                z = (i24 & 100663296) == 67108864;
            }
            boolean z12 = z | zL2;
            Object objBV8 = bfVar.BV();
            Object obj8 = objBV8;
            if (z12 || objBV8 == bsVar) {
                x xVar = new x(cVarC, c6VarBS2, jVar);
                bfVar.CQ(xVar);
                obj8 = xVar;
            }
            p69.j jVar2 = (p69.j) obj8;
            boolean zL3 = bfVar.L(c6VarBS3);
            Object objBV9 = bfVar.BV();
            Object obj9 = objBV9;
            if (zL3 || objBV9 == bsVar) {
                z zVar = new z(c6VarBS3);
                bfVar.CQ(zVar);
                obj9 = zVar;
            }
            p69.j jVar3 = (p69.j) obj9;
            boolean zN5 = bfVar.N(cVarC);
            Object objBV10 = bfVar.BV();
            Object obj10 = objBV10;
            if (zN5 || objBV10 == bsVar) {
                b0 b0Var = new b0(cVarC, null);
                bfVar.CQ(b0Var);
                obj10 = b0Var;
            }
            j29.q.B(pVar2, pVar3, bVar, bVar4, jVar2, jVar3, (p69.j) obj10, bfVar, (i24 << 6) & 896);
            if (((57344 & i24) ^ 24576) <= 16384 || !bfVar.N(pVar)) {
                z8 = (i24 & 24576) == 16384;
            }
            boolean zL4 = bfVar.L(c6VarBS2) | bfVar.L(c6VarBS) | z8 | bfVar.N(cVarC);
            if (i101 <= 67108864 || !bfVar.N(jVar)) {
                z10 = (i24 & 100663296) == 67108864;
            }
            boolean zL5 = bfVar.L(c6VarBS3) | z10 | zL4;
            Object objBV11 = bfVar.BV();
            Object obj11 = objBV11;
            if (zL5 || objBV11 == bsVar) {
                b2 b2Var = new b2(pVar, c6VarBS, cVarC, c6VarBS2, jVar, c6VarBS3, null);
                bfVar.CQ(b2Var);
                obj11 = b2Var;
            }
            h9.j.L(bfVar, pVar, (p69.j) obj11);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new jh(bVar, bVar2, bVar3, gVar, pVar, pVar2, pVar3, cVarC, jVar, i);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0077, code lost:
    
        if (r2 == r4) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object C(j29.c r7, h9.c6 r8, p69.j r9, c67.bg r10) throws java.lang.Throwable {
        /*
            java.lang.Object r2 = r10.CG
            p51.j.F(r2)
            byte r0 = r10.CH
            p59.b r4 = p59.b.CF
            r1 = 1
            r6 = 0
            if (r0 == 0) goto L2f
            if (r0 == r1) goto L20
            java.lang.Object r3 = r10.CM
            com.anthropic.claude.app.ClaudeAppOverlay$FeedbackSheet r3 = (com.anthropic.claude.app.ClaudeAppOverlay.FeedbackSheet) r3
            java.lang.Object r0 = r10.CL
            p69.g r0 = (p69.g) r0
            com.anthropic.claude.app.ClaudeAppOverlay$FeedbackSheet r0 = (com.anthropic.claude.app.ClaudeAppOverlay.FeedbackSheet) r0
            java.lang.Object r0 = r10.CK
            p69.j r0 = (p69.j) r0
            p69.j r0 = (p69.j) r0
            goto L7a
        L20:
            java.lang.Object r3 = r10.CL
            p69.g r3 = (p69.g) r3
            java.lang.Object r9 = r10.CK
            p69.j r9 = (p69.j) r9
            p69.j r9 = (p69.j) r9
            java.lang.Object r7 = r10.CJ
            j29.c r7 = (j29.c) r7
            goto L56
        L2f:
            java.lang.Object r0 = r8.getValue()
            p69.b r0 = (p69.b) r0
            java.lang.Object r3 = r0.invoke()
            p69.g r3 = (p69.g) r3
            r10.CJ = r7
            r0 = r9
            p69.j r0 = (p69.j) r0
            r10.CK = r0
            r10.CL = r3
            r10.CH = r1
            r7.getClass()
            j25.cj r0 = new j25.cj
            r1 = 13
            r0.<init>(r7, r10, r1)
            java.lang.Object r2 = r7.C(r0)
            if (r2 == r4) goto L79
        L56:
            java.lang.Object r3 = r3.invoke(r2)
            com.anthropic.claude.app.ClaudeAppOverlay$FeedbackSheet r3 = (com.anthropic.claude.app.ClaudeAppOverlay.FeedbackSheet) r3
            java.lang.String r5 = r3.B
            com.anthropic.claude.app.b3 r2 = new com.anthropic.claude.app.b3
            r2.<init>(r9, r3, r6)
            r10.CJ = r6
            r10.CK = r6
            r10.CL = r6
            r10.CM = r3
            r0 = 2
            r10.CH = r0
            d37.gz r0 = new d37.gz
            r0.<init>(r10)
            java.lang.Object r2 = d37.gm.BB(r7, r5, r2, r0)
            if (r2 != r4) goto L7a
        L79:
            return r4
        L7a:
            java.lang.String r2 = (java.lang.String) r2
            r0 = 254(0xfe, float:3.56E-43)
            com.anthropic.claude.app.ClaudeAppOverlay$FeedbackSheet r0 = com.anthropic.claude.app.ClaudeAppOverlay.FeedbackSheet.B38(r3, r2, r6, r6, r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.app.b4.C(j29.c, h9.c6, p69.j, c67.bg):java.lang.Object");
    }
}
