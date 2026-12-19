package o43;

import android.os.RemoteException;
import com.google.android.play.core.integrity.StandardIntegrityException;
import java.util.Objects;

/* JADX INFO: loaded from: classes7.dex */
final class bl extends bs {
    final /* synthetic */ int CH;
    final /* synthetic */ long CJ;
    final /* synthetic */ o09.n CK;
    final /* synthetic */ bt CL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bl(bt btVar, o09.n nVar, int i, long j, o09.n nVar2) {
        super(btVar, nVar);
        this.CH = i;
        this.CJ = j;
        this.CK = nVar2;
        Objects.requireNonNull(btVar);
        this.CL = btVar;
    }

    @Override // o49.br
    public final void C() {
        bt btVar = this.CL;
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
            ((o49.bg) btVar.H.G()).JT(bt.C(btVar, this.CJ, i), new br(btVar, this.CK));
        } catch (RemoteException e) {
            this.CL.B.C(e, "warmUpIntegrityToken(%s)", Long.valueOf(this.CJ));
            this.CK.F(new StandardIntegrityException(-100, false, e));
        }
    }
}
