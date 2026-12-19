package f4;

import e0.fl;
import h9.dl;

/* JADX INFO: loaded from: classes2.dex */
public final class d2 implements fl {
    public final /* synthetic */ fl B;
    public final h9.b3 C;
    public final h9.b3 D;

    public d2(fl flVar, final d3 d3Var) {
        this.B = flVar;
        final byte b = 0;
        this.C = dl.C(new p69.b() { // from class: f4.d1
            @Override // p69.b
            public final Object invoke() {
                byte b44 = b;
                d3 d3Var2 = d3Var;
                switch (b44) {
                    case 0:
                        return Boolean.valueOf(d3Var2.B.C() < d3Var2.C.C());
                    default:
                        return Boolean.valueOf(d3Var2.B.C() > 0.0f);
                }
            }
        });
        final byte b44 = 1;
        this.D = dl.C(new p69.b() { // from class: f4.d1
            @Override // p69.b
            public final Object invoke() {
                byte b410 = b44;
                d3 d3Var2 = d3Var;
                switch (b410) {
                    case 0:
                        return Boolean.valueOf(d3Var2.B.C() < d3Var2.C.C());
                    default:
                        return Boolean.valueOf(d3Var2.B.C() > 0.0f);
                }
            }
        });
    }

    @Override // e0.fl
    public final boolean G() {
        return this.B.G();
    }

    @Override // e0.fl
    public final Object J(d5.cp cpVar, p69.j jVar, p58.f fVar) {
        return this.B.J(cpVar, jVar, fVar);
    }

    @Override // e0.fl
    public final boolean N() {
        return ((Boolean) this.D.getValue()).booleanValue();
    }

    @Override // e0.fl
    public final boolean P() {
        return ((Boolean) this.C.getValue()).booleanValue();
    }

    @Override // e0.fl
    public final float Q(float f) {
        return this.B.Q(f);
    }

    @Override // e0.fl
    public final boolean S() {
        return this.B.S();
    }

    @Override // e0.fl
    public final d5.db T() {
        return this.B.T();
    }
}
