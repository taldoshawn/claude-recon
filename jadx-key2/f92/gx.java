package f92;

import f88.mb;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public abstract class gx {
    public static final void B(br brVar, List list) {
        ArrayList arrayList = brVar.C;
        if (!list.isEmpty() || brVar.G) {
            brVar.G = true;
            int size = arrayList.size();
            int i = 0;
            int i24 = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                obj.getClass();
                f88.v vVar = (f88.v) obj;
                p52.bf bfVar = (p52.bf) p52.b2.C4(list, i24);
                int i39 = i24;
                mb mbVar = null;
                if (bfVar != null && bfVar.B == i) {
                    i39 = i24 + 1;
                    mbVar = (mb) ((p52.bf) list.get(i24)).C;
                }
                arrayList.set(i, C(vVar, mbVar));
                i++;
                i24 = i39;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0009  */
    public static final f88.v C(f88.v vVar, mb mbVar) {
        boolean z;
        if (!(mbVar instanceof mb.c)) {
            z = mbVar instanceof mb.h;
        }
        f88.bb bbVar = vVar.B.F;
        f88.bb bbVarB = null;
        if (bbVar != null) {
            if (bbVar instanceof f88.z) {
                if (!z) {
                    mbVar = null;
                }
                f88.z zVar = (f88.z) bbVar;
                if (!p70.q.H(mbVar, zVar.H)) {
                    bbVarB = f88.z.B(zVar, mbVar, 95);
                }
            } else if (bbVar instanceof f88.b3) {
                if (z) {
                    mbVar = null;
                }
                f88.b3 b3Var = (f88.b3) bbVar;
                if (!p70.q.H(mbVar, b3Var.BC)) {
                    bbVarB = f88.b3.B(b3Var, null, null, null, null, null, null, mbVar, -1, 125);
                }
            }
        }
        return bbVarB == null ? vVar : new f88.v(f88.bc_.B(vVar.B, null, 0, bbVarB, false, false, 119), vVar.C);
    }
}
