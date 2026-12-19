package o43;

import android.os.RemoteException;
import com.google.android.play.core.integrity.StandardIntegrityException;
import java.util.Objects;

/* JADX INFO: loaded from: classes7.dex */
final class bm extends bs {
    final /* synthetic */ int CH;
    final /* synthetic */ g.f CJ;
    final /* synthetic */ long CK;
    final /* synthetic */ long CL;
    final /* synthetic */ o09.n CM;
    final /* synthetic */ bt CN;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bm(bt btVar, o09.n nVar, int i, g.f fVar, long j, long j30, o09.n nVar2) {
        super(btVar, nVar);
        this.CH = i;
        this.CJ = fVar;
        this.CK = j;
        this.CL = j30;
        this.CM = nVar2;
        Objects.requireNonNull(btVar);
        this.CN = btVar;
    }

    @Override // o49.br
    public final void C() {
        bt btVar = this.CN;
        if (bt.M(btVar)) {
            B(new StandardIntegrityException(-2, false, null));
            return;
        }
        int i = this.CH;
        if (bt.L(btVar, i)) {
            B(new StandardIntegrityException(-14, false, null));
            return;
        }
        try {
            o49.bg bgVar = (o49.bg) btVar.H.G();
            g.f fVar = this.CJ;
            long j = this.CK;
            bgVar.JF(bt.B(btVar, fVar, j, this.CL, i), new bq(btVar, this.CM, j));
        } catch (RemoteException e) {
            bt btVar2 = this.CN;
            g.f fVar2 = this.CJ;
            btVar2.B.C(e, "requestExpressIntegrityToken(%s, %s, %s)", fVar2.C(), fVar2.D(), Long.valueOf(this.CK));
            this.CM.F(new StandardIntegrityException(-100, false, e));
        }
    }
}
