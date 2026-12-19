package f60;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class fd implements b6 {
    public final /* synthetic */ fj CF;
    public final /* synthetic */ b6 CG;

    public fd(fj fjVar, b6 b6Var) {
        this.CF = fjVar;
        this.CG = b6Var;
    }

    @Override // f60.b6
    public final Object B(boolean z, p58.f fVar) {
        return C(z, new d20.k(this, fVar, (byte) 11));
    }

    public final Object C(boolean z, d20.k kVar) {
        Object objB = kVar.CH;
        p51.j.F(objB);
        boolean z8 = kVar.CJ;
        fj fjVar = this.CF;
        if (z8) {
            z = kVar.CG;
        } else {
            if (z) {
                fjVar.B2("intent archive", new g59.b2[0]);
            } else {
                fjVar.B2("intent unarchive", new g59.b2[0]);
            }
            kVar.CG = z;
            kVar.CJ = true;
            objB = this.CG.B(z, kVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        dj djVar = (dj) objB;
        if (z) {
            g59.b2[] b2VarArrS = fj.S(djVar);
            fjVar.B2("archive ended", (g59.b2[]) Arrays.copyOf(b2VarArrS, b2VarArrS.length));
            return objB;
        }
        g59.b2[] b2VarArrS2 = fj.S(djVar);
        fjVar.B2("unarchive ended", (g59.b2[]) Arrays.copyOf(b2VarArrS2, b2VarArrS2.length));
        return objB;
    }
}
