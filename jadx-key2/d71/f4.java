package d71;

import android.net.Uri;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class f4 implements b97.g, o09.g {
    public final /* synthetic */ p90.b0 CF;

    public /* synthetic */ f4(p90.b0 b0Var) {
        this.CF = b0Var;
    }

    @Override // b97.g
    public void N(l79.k kVar, Uri uri, boolean z, b98.g gVar) {
        if (!z || kVar.CG) {
            return;
        }
        this.CF.C5(kVar.T());
    }

    @Override // o09.g
    public void S(o09.m mVar) {
        Exception excP = mVar.P();
        p90.b0 b0Var = this.CF;
        if (excP != null) {
            b0Var.CP(excP);
        } else if (mVar.S()) {
            b0Var.J(null);
        } else {
            b0Var.C5(mVar.Q());
        }
    }
}
