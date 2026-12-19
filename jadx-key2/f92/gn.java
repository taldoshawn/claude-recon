package f92;

import f16.db4;
import f60.jt;
import f60.jv;
import f60.jw;
import f60.jx;
import f88.kx;
import f88.v4;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class gn {
    public final cj B;
    public final gf C;
    public final h9.cj D = h9.j.BH(null);
    public List F = p52.b9.CF;
    public final db4 G = new db4();
    public final p51.p H = p51.j.D(new f67.v(this, 29));

    public gn(cj cjVar) {
        this.B = cjVar;
        this.C = cjVar.J();
    }

    public final k32.fc B(v4 v4Var) {
        gf gfVar = this.C;
        k32.fc fcVarBR = gfVar.BR();
        if (fcVarBR == null || gfVar.Z() != null) {
            return null;
        }
        if (!v4Var.B.isEmpty() || k26.h.B6(fcVarBR.B)) {
            return fcVarBR;
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0054, code lost:
    
        if (r0 == r3) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object C(f34.m9 r7) {
        /*
            r6 = this;
            java.lang.Object r0 = r7.CH
            byte r1 = r7.CJ
            f92.cj r6 = r6.B
            r2 = 1
            p59.b r3 = p59.b.CF
            if (r1 == 0) goto L1b
            java.lang.Object r4 = r7.CG
            java.lang.String r4 = (java.lang.String) r4
            if (r1 == r2) goto L17
            p51.j.F(r0)     // Catch: java.lang.Exception -> L15
            goto L57
        L15:
            r6 = move-exception
            goto L5a
        L17:
            p51.j.F(r0)     // Catch: java.lang.Exception -> L15
            goto L41
        L1b:
            p51.j.F(r0)
            java.lang.String r4 = "unsent messages"
            f62.n r0 = r6.F     // Catch: java.lang.Exception -> L15
            k26.g r0 = r0.LQ()     // Catch: java.lang.Exception -> L15
            if (r0 == 0) goto L41
            f62.h3 r1 = r6.H     // Catch: java.lang.Exception -> L15
            f60.jz r1 = r1.Q     // Catch: java.lang.Exception -> L15
            java.lang.String r0 = k26.h.B3(r0)     // Catch: java.lang.Exception -> L15
            k26.g r5 = r6.D     // Catch: java.lang.Exception -> L15
            java.lang.String r5 = k26.h.B3(r5)     // Catch: java.lang.Exception -> L15
            r7.CG = r4     // Catch: java.lang.Exception -> L15
            r7.CJ = r2     // Catch: java.lang.Exception -> L15
            java.lang.Object r0 = r1.G(r0, r5, r7)     // Catch: java.lang.Exception -> L15
            if (r0 != r3) goto L41
            goto L56
        L41:
            f62.h3 r0 = r6.H     // Catch: java.lang.Exception -> L15
            f60.jz r0 = r0.Q     // Catch: java.lang.Exception -> L15
            k26.g r6 = r6.D     // Catch: java.lang.Exception -> L15
            java.lang.String r6 = k26.h.B3(r6)     // Catch: java.lang.Exception -> L15
            r7.CG = r4     // Catch: java.lang.Exception -> L15
            r1 = 2
            r7.CJ = r1     // Catch: java.lang.Exception -> L15
            java.lang.Object r0 = r0.C(r6, r7)     // Catch: java.lang.Exception -> L15
            if (r0 != r3) goto L57
        L56:
            return r3
        L57:
            f60.jx r0 = (f60.jx) r0     // Catch: java.lang.Exception -> L15
            goto L5e
        L5a:
            f92.m.F(r6, r4)
            r0 = 0
        L5e:
            if (r0 != 0) goto L62
            f60.jw r0 = f60.jw.CH
        L62:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: f92.gn.C(f34.m9):java.lang.Object");
    }

    public final void D(jx jxVar) {
        v4 v4Var;
        boolean z = jxVar instanceof jv;
        gf gfVar = this.C;
        if (z) {
            kx kxVarR = gfVar.R();
            if (kxVarR == null) {
                kxVarR = ((jv) jxVar).B.D;
            }
            gfVar.B9.setValue(kxVarR);
        }
        if (z) {
            v4Var = ((jv) jxVar).B;
            g04.b9.C(gfVar, v4Var.B);
            gfVar.BJ.setValue(k26.h.R(v4Var.F, gfVar.BR()));
            fd fdVar = this.B.X;
            fdVar.CP = p52.bs.B8(fdVar.CP, v4Var.C);
            f60.b1.C(gfVar, "unsent-messages record loaded", new g59.b2("messages", Integer.valueOf(v4Var.B.size())), new g59.b2("withdrawnRows", Integer.valueOf(v4Var.C.size())));
        } else if (jxVar.equals(jt.CH)) {
            v4Var = v4.G;
        } else {
            v4Var = null;
            if (!jxVar.equals(jw.CH)) {
                o80.k.X();
                return;
            }
        }
        this.D.setValue(v4Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x003f, code lost:
    
        if (p90.b9.V(r3, r10) == r6) goto L13;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:8:0x002a -> B:9:0x002c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object F(f88.v4 r9, d98.c68 r10) {
        /*
            r8 = this;
            java.lang.Object r5 = r10.CH
            p51.j.F(r5)
            byte r0 = r10.CJ
            p59.b r6 = p59.b.CF
            r2 = 28
            r3 = 1000(0x3e8, double:4.94E-321)
            r7 = 1
            if (r0 == 0) goto L19
            long r3 = r10.CG
            java.lang.Object r9 = r10.CK
            f88.v4 r9 = (f88.v4) r9
            if (r0 == r7) goto L2c
            goto L42
        L19:
            p90.cr r0 = p90.cr.CG
            e92.d2 r1 = new e92.d2
            r1.<init>(r9, r8, r2)
            r10.CK = r9
            r10.CG = r3
            r10.CJ = r7
            java.lang.Object r5 = p90.b9.BX(r0, r1, r10)
            if (r5 == r6) goto L41
        L2c:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = p70.q.H(r5, r0)
            if (r0 != 0) goto L4d
            r10.CK = r9
            r10.CG = r3
            r0 = 2
            r10.CJ = r0
            java.lang.Object r0 = p90.b9.V(r3, r10)
            if (r0 != r6) goto L42
        L41:
            return r6
        L42:
            r0 = 2
            long r3 = r3 * r0
            r0 = 60000(0xea60, double:2.9644E-319)
            long r3 = java.lang.Math.min(r3, r0)
            goto L19
        L4d:
            f91.bv r0 = new f91.bv
            r0.<init>(r8, r9, r2)
            f92.cj r8 = r8.B
            r8.L(r0)
            p51.b2 r0 = p51.b2.B
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: f92.gn.F(f88.v4, d98.c68):java.lang.Object");
    }
}
