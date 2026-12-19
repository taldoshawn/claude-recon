package f4;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class cw {
    public final cf B;
    public final g8.cq C;
    public final n9.b4 D;
    public final boolean F;
    public final boolean G;
    public final g8.ct H;
    public final n9.w J;
    public final dd K;
    public final bw L;
    public final p69.g M;
    public final int N;

    public cw(cf cfVar, g8.cq cqVar, n9.b4 b4Var, boolean z, boolean z8, g8.ct ctVar, n9.w wVar, dd ddVar, bw bwVar, p69.g gVar, int i) {
        this.B = cfVar;
        this.C = cqVar;
        this.D = b4Var;
        this.F = z;
        this.G = z8;
        this.H = ctVar;
        this.J = wVar;
        this.K = ddVar;
        this.L = bwVar;
        this.M = gVar;
        this.N = i;
    }

    public final void B(List list) {
        m71.c cVar = this.B.F;
        ArrayList arrayList = new ArrayList(list);
        arrayList.add(0, new n9.l());
        this.M.invoke(cVar.J(arrayList));
    }
}
