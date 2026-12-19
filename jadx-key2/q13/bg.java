package q13;

import java.util.List;
import m90.l2;

/* JADX INFO: loaded from: classes2.dex */
public abstract class bg implements q11.g {
    public final q11.g B;

    public bg(q11.g gVar) {
        this.B = gVar;
    }

    @Override // q11.g
    public final l2 D() {
        return q11.l.D;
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
        return 1;
    }

    @Override // q11.g
    public final String H(int i) {
        bq.H(i, DG());
        return String.valueOf(i);
    }

    @Override // q11.g
    public final List J(int i) {
        bq.H(i, DG());
        return p52.b9.CF;
    }

    @Override // q11.g
    public final q11.g K(int i) {
        bq.H(i, DG());
        return this.B;
    }

    @Override // q11.g
    public final boolean M(int i) {
        bq.H(i, DG());
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bg)) {
            return false;
        }
        bg bgVar = (bg) obj;
        return p70.q.H(this.B, bgVar.B) && p70.q.H(DG(), bgVar.DG());
    }

    public final int hashCode() {
        return (this.B.hashCode() * 31) + DG().hashCode();
    }

    public final String toString() {
        return DG() + '(' + this.B + ')';
    }
}
