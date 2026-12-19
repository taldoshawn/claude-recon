package e32;

import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class rd {
    public final LinkedHashMap B = new LinkedHashMap();
    public final k61.cp C;
    public final k61.cp D;
    public final List F;

    public rd() {
        k61.cp cpVar = new k61.cp();
        this.C = cpVar;
        k61.cp cpVar2 = new k61.cp();
        this.D = cpVar2;
        this.F = p52.v.T(cpVar, cpVar2);
    }

    public final k61.cp B(p82.c cVar) {
        LinkedHashMap linkedHashMap = this.B;
        Object cpVar = linkedHashMap.get(cVar);
        if (cpVar == null) {
            cpVar = new k61.cp();
            linkedHashMap.put(cVar, cpVar);
        }
        return (k61.cp) cpVar;
    }
}
