package q13;

import d54.ss;
import java.util.List;
import m90.l2;

/* JADX INFO: loaded from: classes2.dex */
public final class bx implements q11.g {
    public final String B;
    public final q11.f C;

    public bx(String str, q11.f fVar) {
        this.B = str;
        this.C = fVar;
    }

    public final void B() {
        throw new IllegalStateException(ss.P(new StringBuilder("Primitive descriptor "), this.B, " does not have elements"));
    }

    @Override // q11.g
    public final l2 D() {
        return this.C;
    }

    @Override // q11.g
    public final String DG() {
        return this.B;
    }

    @Override // q11.g
    public final int F(String str) {
        B();
        throw null;
    }

    @Override // q11.g
    public final int G() {
        return 0;
    }

    @Override // q11.g
    public final String H(int i) {
        B();
        throw null;
    }

    @Override // q11.g
    public final List J(int i) {
        B();
        throw null;
    }

    @Override // q11.g
    public final q11.g K(int i) {
        B();
        throw null;
    }

    @Override // q11.g
    public final boolean M(int i) {
        B();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bx)) {
            return false;
        }
        bx bxVar = (bx) obj;
        return this.B.equals(bxVar.B) && p70.q.H(this.C, bxVar.C);
    }

    public final int hashCode() {
        return this.B.hashCode() + (this.C.hashCode() * 31);
    }

    public final String toString() {
        return q68.c.F(new StringBuilder("PrimitiveDescriptor("), this.B, ')');
    }
}
