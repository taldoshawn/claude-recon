package q13;

import java.util.List;
import java.util.Set;
import m90.l2;

/* JADX INFO: loaded from: classes2.dex */
public final class c1 implements q11.g, p {
    public final q11.g B;
    public final String C;
    public final Set D;

    public c1(q11.g gVar) {
        this.B = gVar;
        this.C = gVar.DG() + '?';
        this.D = bq.C(gVar);
    }

    @Override // q13.p
    public final Set B() {
        return this.D;
    }

    @Override // q11.g
    public final boolean C() {
        return true;
    }

    @Override // q11.g
    public final l2 D() {
        return this.B.D();
    }

    @Override // q11.g
    public final String DG() {
        return this.C;
    }

    @Override // q11.g
    public final int F(String str) {
        return this.B.F(str);
    }

    @Override // q11.g
    public final int G() {
        return this.B.G();
    }

    @Override // q11.g
    public final String H(int i) {
        return this.B.H(i);
    }

    @Override // q11.g
    public final List J(int i) {
        return this.B.J(i);
    }

    @Override // q11.g
    public final q11.g K(int i) {
        return this.B.K(i);
    }

    @Override // q11.g
    public final boolean L() {
        return this.B.L();
    }

    @Override // q11.g
    public final boolean M(int i) {
        return this.B.M(i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c1) {
            return p70.q.H(this.B, ((c1) obj).B);
        }
        return false;
    }

    @Override // q11.g
    public final List getAnnotations() {
        return this.B.getAnnotations();
    }

    public final int hashCode() {
        return this.B.hashCode() * 31;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.B);
        sb.append('?');
        return sb.toString();
    }
}
