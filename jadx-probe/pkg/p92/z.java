package p92;

import java.util.concurrent.CancellationException;
import kotlinx.coroutines.JobCancellationException;
import p90.b9;

/* JADX INFO: loaded from: classes2.dex */
public final class z extends p90.b implements b0, p {
    public final k CK;

    public z(p58.k kVar, p pVar) {
        super(kVar, true);
        this.CK = (k) pVar;
    }

    @Override // p90.cm
    public final void B1(Throwable th) throws Throwable {
        CancellationException cancellationException = (CancellationException) th;
        this.CK.D(cancellationException, true);
        B0(cancellationException);
    }

    @Override // p92.p
    public final Object C(p58.f fVar) {
        k kVar = this.CK;
        kVar.getClass();
        return k.BH(kVar, fVar);
    }

    @Override // p90.b
    public final void CP(Throwable th, boolean z) {
        if (this.CK.D(th, false) || z) {
            return;
        }
        b9.B7(th, this.CJ);
    }

    @Override // p90.b
    public final void CQ(Object obj) {
        this.CK.M(null);
    }

    @Override // p92.b2
    public final Object G(Object obj) {
        return this.CK.G(obj);
    }

    @Override // p92.p
    public final g12.s H() {
        return this.CK.H();
    }

    @Override // p90.cm, p90.c7
    public final void J(CancellationException cancellationException) throws Throwable {
        if (isCancelled()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new JobCancellationException(B3(), null, this);
        }
        B1(cancellationException);
    }

    @Override // p92.p
    public final g12.s K() {
        return this.CK.K();
    }

    @Override // p92.p
    public final Object L() {
        return this.CK.L();
    }

    @Override // p92.b2
    public final boolean M(Throwable th) {
        return this.CK.D(th, false);
    }

    @Override // p92.b2
    public final Object N(Object obj, p58.f fVar) {
        return this.CK.N(obj, fVar);
    }

    @Override // p92.p
    public final Object P(p58.f fVar) {
        return this.CK.P(fVar);
    }

    @Override // p92.p
    public final q iterator() {
        k kVar = this.CK;
        return z7.d.Z(kVar, kVar);
    }
}
