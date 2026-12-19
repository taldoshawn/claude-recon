package o43;

import com.google.android.play.core.integrity.StandardIntegrityException;
import com.google.android.play.integrity.internal.af;
import java.util.Objects;

/* JADX INFO: loaded from: classes7.dex */
abstract class bs extends o49.br {
    final /* synthetic */ bt CG;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bs(bt btVar, o09.n nVar) {
        super(nVar);
        Objects.requireNonNull(btVar);
        this.CG = btVar;
    }

    @Override // o49.br
    public final void B(Exception exc) {
        if (!(exc instanceof af)) {
            super.B(exc);
        } else if (bt.M(this.CG)) {
            super.B(new StandardIntegrityException(-2, false, exc));
        } else {
            super.B(new StandardIntegrityException(-9, false, exc));
        }
    }
}
