package f4;

import d2.fn;
import d54.ss;

/* JADX INFO: loaded from: classes.dex */
public final class d implements cp {
    public final long CF;
    public final long CG;
    public final long CH;

    public d(long j, long j30, long j60) {
        this.CF = j;
        this.CG = j30;
        this.CH = j60;
        if (o6.t.B(j, o6.p.W(0L, Float.NaN))) {
            p99.d.B3("AutoSize.StepBased: TextUnit.Unspecified is not a valid value for minFontSize. Try using other values e.g. 10.sp");
            throw null;
        }
        if (o6.t.B(j30, o6.p.W(0L, Float.NaN))) {
            p99.d.B3("AutoSize.StepBased: TextUnit.Unspecified is not a valid value for maxFontSize. Try using other values e.g. 100.sp");
            throw null;
        }
        if (o6.t.B(j60, o6.p.W(0L, Float.NaN))) {
            p99.d.B3("AutoSize.StepBased: TextUnit.Unspecified is not a valid value for stepSize. Try using other values e.g. 0.25.sp");
            throw null;
        }
        if (o6.v.B(o6.t.C(j), o6.t.C(j30))) {
            o6.p.J(j, j30);
            if (Float.compare(o6.t.D(j), o6.t.D(j30)) > 0) {
                this.CF = j30;
                j = j30;
            }
        }
        if (o6.v.B(o6.t.C(j60), 4294967296L)) {
            long jW = o6.p.W(4294967296L, 1.0E-4f);
            o6.p.J(j60, jW);
            if (Float.compare(o6.t.D(j60), o6.t.D(jW)) < 0) {
                p99.d.B3("AutoSize.StepBased: stepSize must be greater than or equal to 0.0001f.sp");
                throw null;
            }
        }
        if (o6.t.D(j) < 0.0f) {
            p99.d.B3("AutoSize.StepBased: minFontSize must not be negative");
            throw null;
        }
        if (o6.t.D(j30) >= 0.0f) {
            return;
        }
        p99.d.B3("AutoSize.StepBased: maxFontSize must not be negative");
        throw null;
    }

    public static boolean B(n4.bn bnVar) {
        n4.w wVar = bnVar.C;
        long j = bnVar.D;
        int i = bnVar.B.H;
        if (i == 1 || i == 3) {
            return ((float) ((int) (j >> 32))) < wVar.F || bnVar.F();
        }
        if (i != 4 && i != 5 && i != 2) {
            p99.d.B3(ss.N("TextOverflow type ", o5.x.B(i), " is not supported."));
            return false;
        }
        int i24 = wVar.H;
        if (i24 != 0) {
            if (i24 == 1) {
                return bnVar.R(0);
            }
            if (i == 4 || i == 5) {
                return ((float) ((int) (j >> 32))) < wVar.F || bnVar.F();
            }
            if (i == 2) {
                return bnVar.R(i24 - 1);
            }
        }
        return false;
    }

    @Override // f4.cp
    public final long PN(g7.d dVar, long j, n4.l lVar) {
        float fC4 = dVar.C4(this.CH);
        float fC5 = dVar.C4(this.CF);
        float fC6 = dVar.C4(this.CG);
        float f = (fC5 + fC6) / 2.0f;
        float f22 = fC6;
        float f59 = fC5;
        while (f22 - f59 >= fC4) {
            if (B(dVar.C(j, dVar.BD(f)))) {
                f22 = f;
            } else {
                f59 = f;
            }
            f = (f59 + f22) / 2.0f;
        }
        float fFloor = (((float) Math.floor((f59 - fC5) / fC4)) * fC4) + fC5;
        float f83 = fC4 + fFloor;
        if (f83 <= fC6 && !B(dVar.C(j, dVar.BD(f83)))) {
            fFloor = f83;
        }
        return dVar.BD(fFloor);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return o6.t.B(dVar.CF, this.CF) && o6.t.B(dVar.CG, this.CG) && o6.t.B(dVar.CH, this.CH);
    }

    @Override // f4.cp
    public final int hashCode() {
        return Long.hashCode(this.CH) + fn.H(Long.hashCode(this.CF) * 31, 31, this.CG);
    }
}
