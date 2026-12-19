package j10;

import java.io.EOFException;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class n5 implements q20.bh {
    public final d32.b1 B;
    public final i41.m C;
    public final q20.bf D;

    public n5(d32.b1 b1Var, g37.j jVar, i41.m mVar) {
        this.B = b1Var;
        this.C = mVar;
        String strB = jVar.B();
        q20.bd bdVar = new q20.bd();
        bdVar.H(null, strB);
        this.D = bdVar.C();
    }

    @Override // q20.bh
    public final q20.bx intercept(q20.bg bgVar) throws EOFException {
        byte[] bArrCW;
        String strD;
        q27.j jVar = (q27.j) bgVar;
        q20.br brVar = jVar.G;
        q20.bq bqVarB = brVar.B();
        q20.bf bfVar = brVar.B;
        String str = brVar.C;
        q20.bv bvVar = brVar.F;
        q20.bf bfVarT = g04.b.T(brVar);
        q20.bf bfVar2 = this.D;
        if (i13.bs.D(bfVarT, bfVar2) && (strD = ((j11.ct) this.B).D()) != null) {
            bqVarB.B("X-Trusted-Device-Token", strD);
        }
        boolean z = false;
        if (bvVar != null && bvVar.D()) {
            z = true;
        }
        if (p70.q.H(brVar.D.B("X-Trusted-Device-Signature-Format"), "2")) {
            if (bvVar != null) {
                q41.l lVar = new q41.l();
                bvVar.F(lVar);
                bArrCW = lVar.CW(lVar.CG);
            } else {
                bArrCW = new byte[0];
            }
            if (bvVar != null) {
                q20.bs bsVar = q20.bv.B;
                bqVarB.D(str, q20.q.C(bArrCW, bvVar.C(), 6));
            }
            i41.m mVar = i13.bs.D(g04.b.T(brVar), bfVar2) ? this.C : null;
            Map mapB6 = null;
            if (mVar != null) {
                String strC = bfVar.C();
                String strF = bfVar.F();
                if (strF == null) {
                    strF = "";
                }
                mapB6 = mVar.B6(str, strC, strF, bArrCW);
            }
            if (mapB6 == null) {
                bqVarB.F("X-Trusted-Device-Signature-Format");
            } else {
                mapB6.forEach(new g77.bj(new i82.c1(bqVarB, (byte) 20), (byte) 2));
            }
        }
        q20.br brVar2 = new q20.br(bqVarB);
        if (z) {
            brVar2 = h01.bv.CX(brVar2);
        }
        return jVar.C(brVar2);
    }
}
