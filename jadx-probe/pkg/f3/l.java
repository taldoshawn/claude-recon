package f3;

import k3.bn;
import k3.bp;
import k3.bq;
import o6.r;
import p70.q;

/* JADX INFO: loaded from: classes.dex */
public final class l extends c {
    @Override // k3.bh
    public final Object B(Object obj, float f) {
        if (q.H(obj, k3.k.C) || obj == null) {
            l lVar = n.B;
            k kVar = new k(0.0f);
            obj = new l(kVar, kVar, kVar, kVar);
        }
        if (!(obj instanceof l)) {
            return null;
        }
        l lVar2 = (l) obj;
        l lVar3 = n.B;
        return new l(new m(this.CF, lVar2.CF, f), new m(this.CG, lVar2.CG, f), new m(this.CH, lVar2.CH, f), new m(this.CJ, lVar2.CJ, f));
    }

    @Override // f3.c
    public final c C(d dVar, d dVar2, d dVar3, d dVar4) {
        return new l(dVar, dVar2, dVar3, dVar4);
    }

    @Override // f3.c
    public final bq F(long j, float f, float f22, float f59, float f83, r rVar) {
        if (f + f22 + f59 + f83 == 0.0f) {
            return new bn(i3.b.Q(0L, j));
        }
        k2.f fVarQ = i3.b.Q(0L, j);
        r rVar2 = r.CF;
        float f100 = f22;
        if (rVar == rVar2) {
            f100 = f;
        }
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f100)) << 32) | (((long) Float.floatToRawIntBits(f100)) & 4294967295L);
        if (rVar != rVar2) {
            f22 = f;
        }
        long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(f22)) << 32) | (((long) Float.floatToRawIntBits(f22)) & 4294967295L);
        float f101 = f83;
        if (rVar == rVar2) {
            f101 = f59;
        }
        long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits(f101)) & 4294967295L) | (Float.floatToRawIntBits(f101) << 32);
        if (rVar != rVar2) {
            f83 = f59;
        }
        return new bp(f93.h.P(fVarQ, jFloatToRawIntBits, jFloatToRawIntBits2, jFloatToRawIntBits3, (((long) Float.floatToRawIntBits(f83)) << 32) | (((long) Float.floatToRawIntBits(f83)) & 4294967295L)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return q.H(this.CF, lVar.CF) && q.H(this.CG, lVar.CG) && q.H(this.CH, lVar.CH) && q.H(this.CJ, lVar.CJ);
    }

    public final int hashCode() {
        return (((((this.CF.hashCode() * 31) + this.CG.hashCode()) * 31) + this.CH.hashCode()) * 31) + this.CJ.hashCode();
    }

    public final String toString() {
        return "RoundedCornerShape(topStart = " + this.CF + ", topEnd = " + this.CG + ", bottomEnd = " + this.CH + ", bottomStart = " + this.CJ + ")";
    }
}
