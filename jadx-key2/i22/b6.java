package i22;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public interface b6 {
    static /* synthetic */ Object B(b6 b6Var, String str, String str2, Map map, p80.j jVar, p69.j jVar2, p58.f fVar, int i) {
        if ((i & 4) != 0) {
            map = p52.bb.CF;
        }
        if ((i & 8) != 0) {
            jVar = null;
        }
        return ((i23.k) b6Var).D(str, str2, map, jVar, (i & 16) == 0, jVar2, fVar);
    }
}
