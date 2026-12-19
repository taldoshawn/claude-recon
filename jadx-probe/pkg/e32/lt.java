package e32;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class lt implements m1.ch {
    public final /* synthetic */ e4.f2 B;
    public final /* synthetic */ k67.d9 C;
    public final /* synthetic */ e4.cm D;
    public final /* synthetic */ boolean F;
    public final /* synthetic */ e4.f2 G;
    public final /* synthetic */ e4.f2 H;

    public lt(e4.f fVar, k67.d9 d9Var, e4.cm cmVar, boolean z, e4.f fVar2, e4.f2 f2Var) {
        this.B = fVar;
        this.C = d9Var;
        this.D = cmVar;
        this.F = z;
        this.G = fVar2;
        this.H = f2Var;
    }

    @Override // m1.ch
    public final m1.c8 C(m1.cc ccVar, List list, long j) {
        int iMax = Math.max(this.B.B(ccVar) + this.C.B(ccVar), this.D.B(ccVar));
        int iB = 0;
        if (this.F && this.G.B(ccVar) > 0 && (iB = this.H.B(ccVar) - iMax) < 0) {
            iB = 0;
        }
        p70.b5 b5Var = new p70.b5();
        Iterable iterable = (Iterable) p52.b2.C1(list);
        ArrayList arrayList = new ArrayList(p52.b3.B5(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            m1.d2 d2VarBM = ((m1.c6) it.next()).BM(o6.c.M(j, 0, -b5Var.CF, 1));
            b5Var.CF += d2VarBM.CG;
            arrayList.add(d2VarBM);
        }
        int i = b5Var.CF;
        int i24 = i - iB;
        if (i24 < 0) {
            i24 = 0;
        }
        b5Var.CF = i24;
        List<List> listBT = p52.b2.BT(list, 1);
        ArrayList arrayList2 = new ArrayList(p52.b3.B5(listBT, 10));
        for (List list2 : listBT) {
            ArrayList arrayList3 = new ArrayList(p52.b3.B5(list2, 10));
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                m1.d2 d2VarBM2 = ((m1.c6) it2.next()).BM(o6.c.M(j, 0, -b5Var.CF, 1));
                b5Var.CF += d2VarBM2.CG;
                arrayList3.add(d2VarBM2);
            }
            arrayList2.add(arrayList3);
        }
        List list3 = (List) arrayList2.get(0);
        List list4 = (List) arrayList2.get(1);
        List list5 = (List) arrayList2.get(2);
        Iterator it3 = p52.b2.CZ(p52.b2.CZ(p52.b2.CZ(arrayList, list3), list4), list5).iterator();
        Integer numValueOf = null;
        if (it3.hasNext()) {
            numValueOf = Integer.valueOf(((m1.d2) it3.next()).CF);
            while (it3.hasNext()) {
                Integer numValueOf2 = Integer.valueOf(((m1.d2) it3.next()).CF);
                if (numValueOf.compareTo(numValueOf2) < 0) {
                    numValueOf = numValueOf2;
                }
            }
        }
        return ccVar.C7(numValueOf != null ? numValueOf.intValue() : 0, b5Var.CF, p52.bb.CF, new ls(list5, list3, list4, b5Var, i, iB, arrayList));
    }
}
