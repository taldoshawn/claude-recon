package i22;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public final class c8 implements bl {
    public static final Set F = p52.t.D9(new String[]{"x-should-retry", "retry-after"});
    public final int B;
    public final Map C;
    public final q41.l D;

    public c8(String str, Map map, int i) {
        this.B = i;
        this.C = map;
        q41.l lVar = new q41.l();
        lVar.G4(str);
        this.D = lVar;
    }

    @Override // i22.bl
    public final q41.n F2() {
        return this.D;
    }

    @Override // i22.bm
    public final List G(String str) {
        if (!c68.p.B0(str, Locale.ROOT, F)) {
            return p52.b9.CF;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : this.C.entrySet()) {
            if (p79.b5.BX((String) entry.getKey(), str)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return p52.b2.DT(linkedHashMap.values());
    }

    @Override // i22.bm
    public final int T() {
        return this.B;
    }
}
