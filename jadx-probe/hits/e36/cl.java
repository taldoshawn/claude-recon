package e36;

import d54.ss;
import d89.hr;
import d98.qd;
import e00.fs;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class cl {
    public static final long B;
    public static final long C;
    public static final b0 D;
    public static final c26.b5 F;

    static {
        p80.h hVar = p80.j.CG;
        B = p80.l.W(2, p80.m.SECONDS);
        C = p80.l.W(500, p80.m.MILLISECONDS);
        D = new b0((byte) 11);
        F = new c26.b5((byte) 13);
    }

    public static final void B(cc ccVar, g98.d dVar, boolean z, j6.w wVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1949168722);
        int iBT = g51.d.BT(bfVar, wVar, i, g51.d.BC(bfVar, z, i, g51.d.V(bfVar, dVar, i, g51.d.F(bfVar, ccVar, i, i))));
        if (g51.d.JC(bfVar, iBT)) {
            bm bmVar = (bm) bfVar.Q(bp.B);
            h9.c6 c6VarBS = h9.j.BS(ccVar.H, bfVar);
            h9.j.L(bfVar, p51.b2.B, (p69.j) g51.r.C(bfVar, bfVar.N(bmVar) | bfVar.L(c6VarBS), new cg(bmVar, c6VarBS, (byte) 0)));
            String str = ccVar.C;
            if (str == null) {
                str = "";
            }
            d5 d5VarBJ = dm.BJ(ccVar.M, bfVar);
            bfVar.CD(545413375);
            long jDR = d5VarBJ.C;
            if (jDR == 16) {
                j93.b3 b3Var = j93.b4.B;
                jDR = j93.b4.B(bfVar).B.DR();
            }
            bfVar.Z(false);
            j77.b8.D(n1.x.C(wVar, false, (p69.g) g51.r.C(bfVar, g51.r.D(iBT, 256) | bfVar.L(str), new d56.b3(z, str, (byte) 5))), d5VarBJ.B, i9.k.G(-2099835915, new cd(dVar, ccVar, jDR, str, d5VarBJ, (byte) 0), bfVar), bfVar, 384, 0);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d62.bf((Object) ccVar, (Object) dVar, z, wVar, i, (byte) 15);
        }
    }

    public static final void C(cc ccVar, j6.w wVar, h9.m mVar, int i) {
        h9.ct ctVarB5;
        p69.j b1Var;
        Object obj = ccVar.X;
        Object obj2 = ccVar.B;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-632439454);
        int iB5 = g51.d.B5(bfVar, wVar, i, 2, g51.d.F(bfVar, ccVar, i, i));
        if (g51.d.J6(bfVar, iB5)) {
            if (ccVar.B0) {
                bfVar.CD(1017872697);
                bm bmVar = (bm) bfVar.Q(bp.B);
                h9.c6 c6VarBS = h9.j.BS(ccVar.H, bfVar);
                h9.j.L(bfVar, obj2, (p69.j) g51.r.C(bfVar, bfVar.N(bmVar) | bfVar.L(c6VarBS), new cg(bmVar, c6VarBS, (byte) 1)));
                bfVar.Z(false);
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                } else {
                    b1Var = new fs(ccVar, i);
                }
            } else {
                bfVar.CD(1018094688);
                bfVar.Z(false);
                bfVar.C8(2111054295, obj2);
                boolean zL = bfVar.L(obj);
                Object objBV = bfVar.BV();
                h9.bs bsVar = h9.l.B;
                if (zL || objBV == bsVar) {
                    objBV = (Boolean) ccVar.J.invoke();
                    objBV.getClass();
                    bfVar.CQ(objBV);
                }
                boolean zBooleanValue = ((Boolean) objBV).booleanValue();
                bm bmVar2 = (bm) bfVar.Q(bp.B);
                boolean zL2 = bfVar.L(bmVar2);
                Object objBV2 = bfVar.BV();
                if (zL2 || objBV2 == bsVar) {
                    objBV2 = h9.dl.C(new qd(bmVar2, (byte) 1));
                    bfVar.CQ(objBV2);
                }
                h9.dq dqVar = (h9.dq) objBV2;
                boolean z = false;
                if (ccVar.S && !((Boolean) dqVar.getValue()).booleanValue()) {
                    z = true;
                }
                p69.g gVar = ccVar.W;
                if (gVar == null) {
                    bfVar.CD(1018423473);
                    bfVar.Z(false);
                } else {
                    bfVar.CD(1018423474);
                    h9.j.H(gVar, Boolean.valueOf(z), (p69.g) g51.r.C(bfVar, bfVar.L(gVar) | bfVar.M(z), new hr(gVar, z, (byte) 2)), bfVar);
                    bfVar.Z(false);
                }
                Object objBV3 = bfVar.BV();
                if (objBV3 == bsVar) {
                    objBV3 = ss.R(bfVar);
                }
                k61.cp cpVar = (k61.cp) objBV3;
                p69.b bVar = ccVar.K;
                if (bVar != null) {
                    bfVar.CD(1018738775);
                    k61.h hVarBJ = k26.h.BJ(bfVar);
                    boolean z8 = false;
                    if (ccVar.T && hVarBJ.BD()) {
                        z8 = true;
                    }
                    z9.x lifecycle = ((z9.b4) bfVar.Q(b00.b1.B)).getLifecycle();
                    h9.j.N(Boolean.valueOf(z), obj, Boolean.valueOf(z8), (p69.j) g51.r.C(bfVar, bfVar.M(z) | bfVar.N(bmVar2) | bfVar.N(lifecycle) | bfVar.M(z8) | bfVar.L(hVarBJ) | bfVar.N(cpVar) | bfVar.L(bVar), new cj(z, bmVar2, lifecycle, z8, hVarBJ, cpVar, bVar)), bfVar);
                    bfVar.Z(false);
                } else {
                    bfVar.CD(1019516224);
                    bfVar.Z(false);
                }
                g98.d dVar = ccVar.L;
                wVar = j6.s.CF;
                if (dVar != null) {
                    bfVar.CD(1019558632);
                    B(ccVar, ccVar.L, zBooleanValue, wVar, bfVar, ((iB5 << 6) & 7168) | (iB5 & 14));
                    bfVar.Z(false);
                } else {
                    bfVar.CD(1019687747);
                    String str = ccVar.C;
                    String str2 = ccVar.D;
                    boolean z10 = ccVar.R;
                    List list = ccVar.P;
                    p69.b bVar2 = ccVar.H;
                    p69.b bVar3 = ccVar.G;
                    p69.b bVar4 = bVar3;
                    if (bVar3 == null) {
                        bVar4 = D;
                    }
                    boolean z11 = bVar3 != null;
                    String str3 = ccVar.Q;
                    dm.B5(str, bVar2, bVar4, k61.cn.B(wVar, cpVar), null, str2, z10, list, ccVar.Z, p52.b2.CZ(p52.v.V(ccVar.F), ccVar.N), 0, z11, str3, false, null, ccVar.M, zBooleanValue, ccVar.V, bfVar, 0, 0, 25616);
                    bfVar.Z(false);
                }
                bfVar.Z(false);
            }
            ctVarB5.F = b1Var;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            b1Var = new e00.b1(ccVar, wVar, i, (byte) 26);
            ctVarB5.F = b1Var;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002f  */
    /* JADX WARN: Code duplicated, block: B:15:0x004b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:17:0x004e  */
    /* JADX WARN: Code duplicated, block: B:20:0x0059  */
    /* JADX WARN: Code duplicated, block: B:22:0x005f  */
    /* JADX WARN: Code duplicated, block: B:8:0x002c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0049 -> B:16:0x004c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:8:0x002c
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static java.lang.Object F(k61.cc r8, k61.cp r9, e36.ck r10) {
        /*
            java.lang.Object r0 = r10.CJ
            p51.j.F(r0)
            boolean r0 = r10.CK
            long r6 = e36.cl.C
            if (r0 == 0) goto L1c
            int r5 = r10.CH
            long r3 = r10.CG
            java.lang.Object r2 = r10.CN
            k61.cm r2 = (k61.cm) r2
            java.lang.Object r9 = r10.CM
            k61.cp r9 = (k61.cp) r9
            java.lang.Object r8 = r10.CL
            k61.cc r8 = (k61.cc) r8
            goto L4c
        L1c:
            k61.cm r2 = r8.B9(r9)
            p80.h r0 = p80.j.CG
            r3 = 0
        L24:
            long r0 = e36.cl.B
            int r0 = p80.j.J(r3, r0)
            if (r0 >= 0) goto L64
            r5 = 0
            if (r2 == 0) goto L36
            boolean r0 = r8.N(r2)
            if (r0 == 0) goto L36
            r5 = 1
        L36:
            r10.CL = r8
            r10.CM = r9
            r10.CN = r2
            r10.CG = r3
            r10.CH = r5
            r0 = 1
            r10.CK = r0
            java.lang.Object r0 = p90.b9.W(r6, r10)
            p59.b r1 = p59.b.CF
            if (r0 != r1) goto L4c
            return r1
        L4c:
            if (r5 == 0) goto L59
            boolean r0 = r8.N(r2)
            if (r0 == 0) goto L59
            long r3 = p80.j.B2(r3, r6)
            goto L5d
        L59:
            p80.h r0 = p80.j.CG
            r3 = 0
        L5d:
            if (r2 != 0) goto L24
            k61.cm r2 = r8.B9(r9)
            goto L24
        L64:
            p51.b2 r0 = p51.b2.B
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: e36.cl.F(k61.cc, k61.cp, e36.ck):java.lang.Object");
    }
}
