package q13;

import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class bf extends b {
    public final q09.d B;
    public final q09.d C;
    public final bd D;

    @NeverInline
    public bf(q09.d dVar, q09.d dVar2) {
        this.B = dVar;
        this.C = dVar2;
        this.D = new bd(dVar.getDescriptor(), dVar2.getDescriptor());
    }

    @Override // q13.b
    public final Object C(int i) {
        return i == -1 ? new LinkedHashMap() : c6.B(i);
    }

    @Override // q13.b
    public final int D(Object obj) {
        return ((LinkedHashMap) obj).size() * 2;
    }

    @Override // q13.b
    public final Iterator F(Object obj) {
        return ((Map) obj).entrySet().iterator();
    }

    @Override // q13.b
    public final int G(Object obj) {
        throw null;
    }

    @Override // q13.b
    public final void J(q12.c cVar, int i, Object obj) {
        Map map = (Map) obj;
        q09.d dVar = this.B;
        bd bdVar = this.D;
        Object objBF = cVar.BF(bdVar, i, dVar, null);
        int iR = cVar.R(bdVar);
        if (iR != i + 1) {
            p99.d.B5(e8.l.Q(i, "Value must follow key in a map, index for key: ", ", returned index for value: ", iR));
            return;
        }
        boolean zContainsKey = map.containsKey(objBF);
        q09.d dVar2 = this.C;
        map.put(objBF, (!zContainsKey || (dVar2.getDescriptor().D() instanceof q11.f)) ? cVar.BF(bdVar, iR, dVar2, null) : cVar.BF(bdVar, iR, dVar2, p52.bk.B9(map, objBF)));
    }

    @Override // q13.b
    public final Object K(Object obj) {
        return (LinkedHashMap) obj;
    }

    @Override // q09.j, q09.c
    public final q11.g getDescriptor() {
        return this.D;
    }

    @Override // q09.j
    public final void serialize(q12.g gVar, Object obj) {
        int size = ((Map) obj).size();
        bd bdVar = this.D;
        q12.d dVarQ = gVar.Q(bdVar, size);
        Iterator itF = F(obj);
        int i = 0;
        while (itF.hasNext()) {
            Map.Entry entry = (Map.Entry) itF.next();
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i24 = i + 1;
            dVarQ.K(bdVar, i, this.B, key);
            i += 2;
            dVarQ.K(bdVar, i24, this.C, value);
        }
        dVarQ.F();
    }
}
