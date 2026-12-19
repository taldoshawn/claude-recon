package j82;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public final class b8 extends g51.c {
    public final j JX;
    public final Map JZ;
    public final j.b K0;
    public final Set K1;
    public final int K2;

    /* JADX WARN: Code duplicated, block: B:6:0x0021  */
    public b8(j jVar, Map map) {
        c cVar;
        this.JX = jVar;
        this.JZ = map;
        j.b bVar = (j.b) p52.b2.D9(jVar.C);
        c cVar2 = c.CF;
        if (bVar != null) {
            q14.w wVar = b9.B;
            bVar = p70.q.H(bVar.F, p52.v.S(cVar2)) ? null : bVar;
        }
        this.K0 = bVar;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int i = jVar.B;
        for (c cVar3 : p52.v.T(cVar2, c.CG)) {
            for (j.b bVar2 : this.JX.C) {
                if (B38(bVar2) == cVar3 && i > 0) {
                    linkedHashSet.add(Integer.valueOf(bVar2.B));
                    i--;
                }
            }
        }
        List list = this.JX.C;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            cVar = c.CH;
            if (!zHasNext) {
                break;
            }
            Object next = it.next();
            if (B38((j.b) next) == cVar) {
                arrayList.add(next);
            }
        }
        int size = arrayList.size();
        int i24 = 0;
        while (i24 < size) {
            Object obj = arrayList.get(i24);
            i24++;
            linkedHashSet.add(Integer.valueOf(((j.b) obj).B));
        }
        this.K1 = p52.v.H(linkedHashSet);
        List<j.b> list2 = this.JX.C;
        int i39 = 0;
        if (list2 == null || !list2.isEmpty()) {
            for (j.b bVar3 : list2) {
                if (this.K1.contains(Integer.valueOf(bVar3.B)) && B38(bVar3) != cVar && (i39 = i39 + 1) < 0) {
                    p52.v.B2();
                    throw null;
                }
            }
        }
        this.K2 = i39;
    }

    @Override // g51.c
    public final Object B37() {
        return new Object[]{this.JX, this.JZ};
    }

    public final c B38(j.b bVar) {
        c cVar = (c) this.JZ.get(Integer.valueOf(bVar.B));
        return cVar == null ? bVar.G : cVar;
    }

    public final LinkedHashMap B39() {
        Object next;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : this.JZ.entrySet()) {
            int iIntValue = ((Number) entry.getKey()).intValue();
            c cVar = (c) entry.getValue();
            Iterator it = this.JX.C.iterator();
            do {
                next = null;
                if (!it.hasNext()) {
                    break;
                }
                next = it.next();
            } while (((j.b) next).B != iIntValue);
            j.b bVar = (j.b) next;
            if ((bVar != null ? bVar.G : null) != cVar) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(p52.bl.B7(linkedHashMap.size()));
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            Object key = entry2.getKey();
            c cVar2 = (c) entry2.getValue();
            q14.w wVar = b9.B;
            linkedHashMap2.put(key, g51.p.C(c.class).getDescriptor().H(cVar2.ordinal()));
        }
        return linkedHashMap2;
    }

    public final n B40() {
        if (this.K0 == null) {
            int i = this.K2;
            if (i > 0) {
                return new l(i);
            }
            List list = this.JX.C;
            if (list == null || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (B38((j.b) it.next()) == c.CH) {
                        return m.CH;
                    }
                }
            }
        }
        return k.CH;
    }

    public final boolean B41() {
        List<j.b> list = this.JX.C;
        if (list != null && list.isEmpty()) {
            return false;
        }
        for (j.b bVar : list) {
            q14.w wVar = b9.B;
            if (p70.q.H(bVar.F, p52.v.S(c.CF))) {
                if (!this.K1.contains(Integer.valueOf(bVar.B))) {
                    return true;
                }
            }
        }
        return false;
    }

    public final b7 B42() {
        j.b bVar = this.K0;
        if (bVar != null) {
            String str = bVar.C;
            return str != null ? new b1(str) : b2.CH;
        }
        j jVar = this.JX;
        int size = jVar.C.size();
        int i = this.K2;
        if (i != 0) {
            return i == size ? new b3(size) : new b4(i);
        }
        if (B41()) {
            return b5.CH;
        }
        if (size > 1) {
            List list = jVar.C;
            if (list == null || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    d dVar = ((j.b) it.next()).D;
                    q14.w wVar = b9.B;
                    int iOrdinal = dVar.ordinal();
                    if (iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3 || iOrdinal == 4) {
                    }
                }
            }
            return b0.CH;
        }
        return b6.CH;
    }

    public final List B43(j.b bVar) {
        c cVarB38 = B38(bVar);
        c cVar = c.CG;
        if (cVarB38 == cVar) {
            return bVar.F;
        }
        j jVar = this.JX;
        List<j.b> list = jVar.C;
        int i = 0;
        if (list == null || !list.isEmpty()) {
            for (j.b bVar2 : list) {
                int i24 = bVar2.B;
                if (i24 != bVar.B && this.K1.contains(Integer.valueOf(i24)) && B38(bVar2) != c.CH && (i = i + 1) < 0) {
                    p52.v.B2();
                    throw null;
                }
            }
        }
        int i39 = jVar.B;
        List list2 = bVar.F;
        return i < i39 ? list2 : p52.b2.CW(list2, cVar);
    }

    public final String toString() {
        String strD = p70.b8.B(b8.class).D();
        return strD == null ? "" : strD;
    }
}
