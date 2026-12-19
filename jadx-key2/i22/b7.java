package i22;

import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public final class b7 implements bl {
    public final /* synthetic */ i13.b9 B;
    public final q41.bj C;

    public b7(i13.b9 b9Var, p90.c8 c8Var) {
        this.B = b9Var;
        this.C = new q41.bj(new c29.c((Object) c8Var, b9Var.D, (byte) 4));
    }

    @Override // i22.bl
    public final Long B() {
        return this.B.B();
    }

    @Override // i22.bm
    public final String C() {
        return this.B.C();
    }

    @Override // i22.bm
    public final String D(String str) {
        return q20.bx.F((q20.bx) this.B.C, str);
    }

    @Override // i22.bl
    public final Set F() {
        return this.B.F();
    }

    @Override // i22.bl
    public final q41.n F2() {
        return this.C;
    }

    @Override // i22.bm
    public final List G(String str) {
        return this.B.G(str);
    }

    @Override // i22.bm
    public final int T() {
        return ((q20.bx) this.B.C).CJ;
    }

    @Override // i22.bm
    public final String getProtocol() {
        return this.B.getProtocol();
    }
}
