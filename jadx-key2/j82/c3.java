package j82;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public final class c3 {
    public static final long F;
    public static final /* synthetic */ int G = 0;
    public final g12.z B;
    public final h9.cj C = h9.j.BH(Boolean.FALSE);
    public final ArrayList D = new ArrayList();

    static {
        p80.h hVar = p80.j.CG;
        F = p80.l.W(150, p80.m.SECONDS);
    }

    public c3(g12.z zVar) {
        this.B = zVar;
    }

    public final void B(c2 c2Var) {
        ArrayList arrayList;
        ArrayList arrayList2 = c2Var.B;
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList2.size();
        int i = 0;
        while (true) {
            arrayList = this.D;
            if (i >= size) {
                break;
            }
            Object obj = arrayList2.get(i);
            i++;
            if (arrayList.remove((c1) obj)) {
                arrayList3.add(obj);
            }
        }
        int size2 = arrayList3.size();
        int i24 = 0;
        while (i24 < size2) {
            Object obj2 = arrayList3.get(i24);
            i24++;
            c1 c1Var = (c1) obj2;
            p90.cx cxVar = c1Var.D;
            if (cxVar != null) {
                cxVar.J(null);
            }
            c1Var.C.invoke();
        }
        if (!arrayList.isEmpty()) {
            int size3 = arrayList.size();
            int i39 = 0;
            while (i39 < size3) {
                Object obj3 = arrayList.get(i39);
                i39++;
                if (((c1) obj3).B.D()) {
                    return;
                }
            }
        }
        this.C.setValue(Boolean.FALSE);
    }

    public final void C(p80.t tVar, p69.b bVar) {
        c1 c1Var = new c1(tVar, bVar);
        this.D.add(c1Var);
        c1Var.D = p90.b9.BF(this.B, null, 0, new j80.d7(tVar, this, (byte) 6), 3);
    }

    public final c2 F() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.D;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            if (((c1) obj).B.D()) {
                arrayList.add(obj);
            }
        }
        return new c2(arrayList);
    }
}
