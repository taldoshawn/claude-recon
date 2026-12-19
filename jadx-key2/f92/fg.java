package f92;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class fg extends p70.n implements p69.g {
    public static final fg CF = new fg(1, null, "", "a742cd3fe4b7", 1);

    /* JADX WARN: Code duplicated, block: B:23:0x0063 A[PHI: r0
      0x0063: PHI (r0v2 d23.g) = (r0v1 d23.g), (r0v6 d23.g) binds: [B:15:0x004e, B:22:0x0061] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:25:0x0069  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v3, types: [p52.b9] */
    @Override // p69.g
    public final Object invoke(Object obj) {
        ?? arrayList;
        d23.h hVar;
        bl blVar = (bl) obj;
        int iD = blVar.D();
        if (iD == 0) {
            arrayList = p52.b9.CF;
        } else {
            arrayList = new ArrayList(iD);
            do {
                String strL = blVar.L();
                d23.g dVar = null;
                if (blVar.B()) {
                    dVar = new d23.f(strL, blVar.L(), blVar.B(), blVar.L(), blVar.L());
                }
                String strL2 = blVar.L();
                boolean zB = blVar.B();
                p80.n nVarBJ = blVar.B() ? t.BJ(blVar) : null;
                d23.b3 b3VarB3 = blVar.B() ? t.B3(blVar) : null;
                if (dVar != null) {
                    if (p79.x.D1(strL2)) {
                        strL2 = null;
                    }
                    hVar = new d23.h(dVar, strL2, zB, nVarBJ, b3VarB3);
                } else {
                    if (!k32.cw.B.H(strL)) {
                        strL = null;
                    }
                    dVar = strL != null ? new d23.d(strL) : null;
                    if (dVar != null) {
                        if (p79.x.D1(strL2)) {
                            strL2 = null;
                        }
                        hVar = new d23.h(dVar, strL2, zB, nVarBJ, b3VarB3);
                    } else {
                        m.X("RecentArtifact.uuid");
                        hVar = null;
                    }
                }
                if (hVar != null) {
                    arrayList.add(hVar);
                }
                iD--;
            } while (iD > 0);
        }
        boolean zB2 = blVar.B();
        boolean zB3 = blVar.B();
        Integer numH = blVar.H();
        int i = 2;
        if (!zB2) {
            i = 1;
            if (zB3) {
                i = 3;
            }
        }
        p80.j jVar = null;
        if (numH != null) {
            p80.h hVar2 = p80.j.CG;
            jVar = new p80.j(p80.l.W(numH.intValue(), p80.m.SECONDS));
        }
        return new d23.c(arrayList, i, jVar);
    }
}
