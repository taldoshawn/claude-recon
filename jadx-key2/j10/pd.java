package j10;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public final class pd extends g51.c {
    public final Map B;
    public final p80.n C;

    public pd(Map map, p80.n nVar) {
        this.B = map;
        this.C = nVar;
    }

    public static pd B38(pd pdVar, Map map) {
        return new pd(map, pdVar.C);
    }

    public final Map B39() {
        return this.B;
    }

    public final p80.n B40() {
        return this.C;
    }

    public final pd B41(String str, p80.n nVar, p80.n nVar2) {
        pc pcVar = (pc) this.B.get(str);
        if (pcVar != null) {
            p80.n nVar3 = pcVar.B;
            nVar = nVar3 == null ? null : nVar == null ? nVar3 : (p80.n) p55.c.H(nVar3, nVar);
        }
        Map mapBF = p52.bk.BF(this.B, str);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : mapBF.entrySet()) {
            p80.n nVar4 = ((pc) entry.getValue()).B;
            if (nVar4 == null || nVar2.compareTo(nVar4.J(pf.D)) < 0) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            pc pcVar2 = (pc) entry2.getValue();
            if (pcVar2.B == null && nVar2.compareTo(pcVar2.C.J(pf.F)) >= 0) {
                linkedHashMap2.put(entry2.getKey(), entry2.getValue());
            }
        }
        Set setKeySet = linkedHashMap2.keySet();
        int size = linkedHashMap.size() - 255;
        if (size < 0) {
            size = 0;
        }
        Map mapBD = p52.bk.BD(linkedHashMap, p52.b2.DZ(p52.b2.DJ(setKeySet, size)));
        if (mapBD.size() < 256) {
            return new pd(p52.bk.BL(mapBD, new p51.k(str, new pc(nVar, nVar2))), this.C);
        }
        return new pd(mapBD, (p80.n) p52.b2.CL(p52.t.C0(new p80.n[]{this.C, nVar2.J(pf.F), nVar != null ? nVar.J(pf.D) : null})));
    }

    public /* synthetic */ pd() {
        this(p52.bb.CF, null);
    }
}
