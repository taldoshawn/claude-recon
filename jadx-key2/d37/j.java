package d37;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class j implements d38.v {
    public final Context CF;
    public final g12.b CG;
    public final g12.j CH;

    public j(Context context, g12.b bVar, g12.j jVar) {
        this.CF = context;
        this.CG = bVar;
        this.CH = jVar;
    }

    @Override // d38.v
    public final void C(g21.k kVar) {
        if (kVar.J()) {
            q.C.getClass();
            boolean zC = g21.p.C(kVar, q.J());
            p90.b9.BF(this.CG, this.CH.C(), 0, new c62.bb(this, zC, null, (byte) 2), 2);
        }
    }
}
