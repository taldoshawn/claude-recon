package f3;

import d2.fn;
import k3.bh;
import k3.bn;
import k3.bp;
import k3.bq;
import k3.c1;
import o6.r;

/* JADX INFO: loaded from: classes.dex */
public abstract class c implements c1, bh {
    public final d CF;
    public final d CG;
    public final d CH;
    public final d CJ;

    public c(d dVar, d dVar2, d dVar3, d dVar4) {
        this.CF = dVar;
        this.CG = dVar2;
        this.CH = dVar3;
        this.CJ = dVar4;
    }

    public static /* synthetic */ c D(c cVar, d dVar, d dVar2, d dVar3, d dVar4, int i) {
        if ((i & 1) != 0) {
            dVar = cVar.CF;
        }
        if ((i & 2) != 0) {
            dVar2 = cVar.CG;
        }
        if ((i & 4) != 0) {
            dVar3 = cVar.CH;
        }
        if ((i & 8) != 0) {
            dVar4 = cVar.CJ;
        }
        return cVar.C(dVar, dVar2, dVar3, dVar4);
    }

    public c C(d dVar, d dVar2, d dVar3, d dVar4) {
        return new b(dVar, dVar2, dVar3, dVar4);
    }

    public bq F(long j, float f, float f22, float f59, float f83, r rVar) {
        if (f + f22 + f59 + f83 == 0.0f) {
            return new bn(i3.b.Q(0L, j));
        }
        return new bp(f93.h.P(i3.b.Q(0L, j), (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f)) & 4294967295L), (((long) Float.floatToRawIntBits(f22)) << 32) | (((long) Float.floatToRawIntBits(f22)) & 4294967295L), (((long) Float.floatToRawIntBits(f59)) << 32) | (((long) Float.floatToRawIntBits(f59)) & 4294967295L), (((long) Float.floatToRawIntBits(f83)) << 32) | (((long) Float.floatToRawIntBits(f83)) & 4294967295L)));
    }

    @Override // k3.c1
    public final bq K3(long j, r rVar, o6.d dVar) {
        float F = this.CF.F(j, dVar);
        float F2 = this.CG.F(j, dVar);
        float F3 = this.CH.F(j, dVar);
        float F4 = this.CJ.F(j, dVar);
        float fH = k2.h.H(j);
        float f = F + F4;
        if (f > fH) {
            float f22 = fH / f;
            F *= f22;
            F4 *= f22;
        }
        float f59 = F2 + F3;
        if (f59 > fH) {
            float f83 = fH / f59;
            F2 *= f83;
            F3 *= f83;
        }
        if (F < 0.0f || F2 < 0.0f || F3 < 0.0f || F4 < 0.0f) {
            StringBuilder sbN = fn.N("Corner size in Px can't be negative(topStart = ", F, ", topEnd = ", F2, ", bottomEnd = ");
            sbN.append(F3);
            sbN.append(", bottomStart = ");
            sbN.append(F4);
            sbN.append(")!");
            e3.c.B(sbN.toString());
        }
        return F(j, F, F2, F3, F4, rVar);
    }
}
