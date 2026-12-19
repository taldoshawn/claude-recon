package q13;

import java.util.List;
import m90.l2;

/* JADX INFO: loaded from: classes2.dex */
public final class bd implements q11.g {
    public final q11.g B;
    public final q11.g C;

    public bd(q11.g gVar, q11.g gVar2) {
        this.B = gVar;
        this.C = gVar2;
    }

    @Override // q11.g
    public final l2 D() {
        return q11.l.F;
    }

    @Override // q11.g
    public final String DG() {
        return "kotlin.collections.LinkedHashMap";
    }

    @Override // q11.g
    public final int F(String str) {
        Integer numC7 = p79.b5.C7(str, 10);
        if (numC7 == null) {
            return -3;
        }
        if (numC7.intValue() < 0) {
            numC7 = null;
        }
        if (numC7 != null) {
            return numC7.intValue();
        }
        return -3;
    }

    @Override // q11.g
    public final int G() {
        return 2;
    }

    @Override // q11.g
    public final String H(int i) {
        bq.H(i, "kotlin.collections.LinkedHashMap");
        return String.valueOf(i);
    }

    @Override // q11.g
    public final List J(int i) {
        bq.H(i, "kotlin.collections.LinkedHashMap");
        return p52.b9.CF;
    }

    @Override // q11.g
    public final q11.g K(int i) {
        bq.H(i, "kotlin.collections.LinkedHashMap");
        int i24 = i % 2;
        if (i24 == 0) {
            return this.B;
        }
        if (i24 == 1) {
            return this.C;
        }
        p99.d.Q("Unreached");
        return null;
    }

    @Override // q11.g
    public final boolean M(int i) {
        bq.H(i, "kotlin.collections.LinkedHashMap");
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bd)) {
            return false;
        }
        bd bdVar = (bd) obj;
        return p70.q.H(this.B, bdVar.B) && p70.q.H(this.C, bdVar.C);
    }

    public final int hashCode() {
        return ((this.B.hashCode() + 710441009) * 31) + this.C.hashCode();
    }

    public final String toString() {
        return "kotlin.collections.LinkedHashMap(" + this.B + ", " + this.C + ')';
    }
}
