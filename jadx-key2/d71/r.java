package d71;

import e89.sm;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class r implements v {
    public final w B;
    public final List C;
    public final boolean D;
    public final boolean F;
    public final boolean G;
    public final p69.j H;

    public r(w wVar, List list, boolean z, p69.j jVar, int i) {
        z = (i & 4) != 0 ? false : z;
        boolean z8 = (i & 8) == 0;
        boolean z10 = (i & 16) == 0;
        jVar = (i & 32) != 0 ? null : jVar;
        this.B = wVar;
        this.C = list;
        this.D = z;
        this.F = z8;
        this.G = z10;
        this.H = jVar;
        if (list.isEmpty()) {
            sm.J(wVar, " has no control");
            throw null;
        }
    }

    @Override // d71.v
    public final p69.j B() {
        return this.H;
    }

    @Override // d71.v
    public final w getId() {
        return this.B;
    }
}
