package f89;

import java.util.List;
import p52.b9;

/* JADX INFO: loaded from: classes.dex */
public final class s {
    public static final s J;
    public final w B;
    public final List C;
    public final z D;
    public final List F;
    public final p83.l G;
    public final j92.j H;

    static {
        w wVar = w.B2;
        p87.d dVar = p87.d.CL;
        dVar.getClass();
        b9 b9Var = b9.CF;
        J = new s(wVar, b9Var, null, b9Var, dVar, null);
    }

    public s(w wVar, List list, z zVar, List list2, p83.l lVar, j92.j jVar) {
        this.B = wVar;
        this.C = list;
        this.D = zVar;
        this.F = list2;
        this.G = lVar;
        this.H = jVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return p70.q.H(this.B, sVar.B) && p70.q.H(this.C, sVar.C) && p70.q.H(this.D, sVar.D) && p70.q.H(this.F, sVar.F) && p70.q.H(this.G, sVar.G) && p70.q.H(this.H, sVar.H);
    }

    public final int hashCode() {
        int iG = e8.l.G(this.B.hashCode() * 31, 31, this.C);
        z zVar = this.D;
        int iG2 = (e8.l.G((iG + (zVar != null ? zVar.hashCode() : 0)) * 31, 31, this.F) + this.G.hashCode()) * 31;
        j92.j jVar = this.H;
        return iG2 + (jVar != null ? jVar.hashCode() : 0);
    }
}
