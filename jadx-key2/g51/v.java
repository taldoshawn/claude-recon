package g51;

import p48.w;

/* JADX INFO: loaded from: classes2.dex */
public abstract class v extends p48.r {
    @Override // p48.r
    public final void J(w wVar, Object obj) {
        wVar.B.CJ(L(obj));
    }

    @Override // p48.r
    public final int P(Object obj) {
        return L(obj).L();
    }

    @Override // p48.r
    public final String R(Object obj) {
        String str = this.C;
        return str == null ? "" : str;
    }
}
