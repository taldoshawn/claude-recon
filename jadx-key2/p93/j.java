package p93;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes2.dex */
public final class j extends p94.f {
    public static final /* synthetic */ AtomicIntegerFieldUpdater CL = AtomicIntegerFieldUpdater.newUpdater(j.class, "consumed$volatile");
    public final p92.p CJ;
    public final boolean CK;
    private volatile /* synthetic */ int consumed$volatile;

    public /* synthetic */ j(p92.p pVar, boolean z) {
        this(pVar, z, p58.l.CF, -3, 1);
    }

    @Override // p94.f, p93.p
    public final Object B(q qVar, p58.f fVar) {
        int i = this.CG;
        p59.b bVar = p59.b.CF;
        if (i == -3) {
            boolean z = this.CK;
            if (z && CL.getAndSet(this, 1) == 1) {
                p99.d.Q("ReceiveChannel.consumeAsFlow can be collected just once");
                return null;
            }
            Object objB5 = v.B5(qVar, this.CJ, z, fVar);
            if (objB5 == bVar) {
                return objB5;
            }
        } else {
            Object objB = super.B(qVar, fVar);
            if (objB == bVar) {
                return objB;
            }
        }
        return p51.b2.B;
    }

    @Override // p94.f
    public final String J() {
        return "channel=" + this.CJ;
    }

    @Override // p94.f
    public final Object K(p92.b0 b0Var, p58.f fVar) throws Throwable {
        Object objB5 = v.B5(new p94.b1(b0Var), this.CJ, this.CK, fVar);
        return objB5 == p59.b.CF ? objB5 : p51.b2.B;
    }

    @Override // p94.f
    public final p94.f L(p58.k kVar, int i, int i24) {
        return new j(this.CJ, this.CK, kVar, i, i24);
    }

    @Override // p94.f
    public final p M() {
        return new j(this.CJ, this.CK);
    }

    @Override // p94.f
    public final p92.p N(p90.b8 b8Var) {
        if (!this.CK || CL.getAndSet(this, 1) != 1) {
            return this.CG == -3 ? this.CJ : super.N(b8Var);
        }
        p99.d.Q("ReceiveChannel.consumeAsFlow can be collected just once");
        return null;
    }

    public j(p92.p pVar, boolean z, p58.k kVar, int i, int i24) {
        super(kVar, i, i24);
        this.CJ = pVar;
        this.CK = z;
    }
}
