package f3;

import k3.bm;
import k3.bq;
import k3.c1;
import k3.p;
import o6.r;

/* JADX INFO: loaded from: classes.dex */
public final class h implements c1 {
    public final p69.k CF;

    public h(p69.k kVar) {
        this.CF = kVar;
    }

    @Override // k3.c1
    public final bq K3(long j, r rVar, o6.d dVar) {
        k3.l lVarB = p.B();
        this.CF.invoke(lVarB, new k2.h(j), rVar);
        lVarB.H();
        return new bm(lVarB);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        h hVar = obj instanceof h ? (h) obj : null;
        return (hVar != null ? hVar.CF : null) == this.CF;
    }

    public final int hashCode() {
        return this.CF.hashCode();
    }
}
