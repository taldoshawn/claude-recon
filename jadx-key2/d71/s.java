package d71;

import e89.sm;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class s implements v {
    public final w B;
    public final Integer C;
    public final List D;
    public final p69.j F;

    public s(w wVar, Integer num, List list, i9.d dVar) {
        this.B = wVar;
        this.C = num;
        this.D = list;
        this.F = dVar;
        if (list.isEmpty()) {
            sm.J(wVar, " has no control");
            throw null;
        }
    }

    @Override // d71.v
    public final p69.j B() {
        return this.F;
    }

    @Override // d71.v
    public final w getId() {
        return this.B;
    }
}
