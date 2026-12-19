package j10;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public final class dn {
    public final boolean B;
    public final k4 C;
    public final LinkedHashMap D = new LinkedHashMap();
    public volatile Set F = p52.bc_.CF;

    public dn(boolean z, k4 k4Var) {
        this.B = z;
        this.C = k4Var;
    }

    public final boolean B() {
        return this.B;
    }

    public final void C() {
        this.D.clear();
        this.F = p52.bc_.CF;
    }

    public final void D() {
        Collection collectionValues = this.D.values();
        collectionValues.getClass();
        this.C.invoke(p52.b2.DT(collectionValues));
    }
}
