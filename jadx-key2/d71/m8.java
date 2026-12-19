package d71;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class m8 implements m1.c7 {
    public final /* synthetic */ float B;
    public final /* synthetic */ o6.h C;
    public final /* synthetic */ boolean D;
    public final /* synthetic */ l4 F;

    public m8(float f, o6.h hVar, boolean z, l4 l4Var) {
        this.B = f;
        this.C = hVar;
        this.D = z;
        this.F = l4Var;
    }

    @Override // m1.c7
    public final m1.c8 C(final m1.cc ccVar, List list, long j) {
        final int iBX = ccVar.BX(this.B);
        int i = 0;
        long jC = o6.b.C(j, 0, 0, 0, 0, 14);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            m1.c6 c6Var = (m1.c6) it.next();
            if (p70.q.H(m1.x.N(c6Var), "more")) {
                m1.d2 d2VarBM = c6Var.BM(jC);
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (m1.x.N((m1.c6) obj) instanceof mx) {
                        arrayList.add(obj);
                    }
                }
                final ArrayList arrayList2 = new ArrayList(p52.b3.B5(arrayList, 10));
                int size = arrayList.size();
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    Object objN = m1.x.N((m1.c6) obj2);
                    objN.getClass();
                    arrayList2.add((mx) objN);
                }
                ArrayList arrayList3 = new ArrayList(p52.b3.B5(arrayList, 10));
                int size2 = arrayList.size();
                int i24 = 0;
                while (i24 < size2) {
                    Object obj3 = arrayList.get(i24);
                    i24++;
                    arrayList3.add(((m1.c6) obj3).BM(jC));
                }
                int iM = o6.b.M(j);
                o6.h hVar = this.C;
                int iBX2 = iM - (hVar != null ? ccVar.BX(hVar.CF) + iBX : 0);
                ArrayList arrayList4 = new ArrayList(p52.b3.B5(arrayList3, 10));
                int size3 = arrayList3.size();
                int i39 = 0;
                while (i39 < size3) {
                    Object obj4 = arrayList3.get(i39);
                    i39++;
                    arrayList4.add(Integer.valueOf(((m1.d2) obj4).CF));
                }
                ArrayList arrayList5 = new ArrayList(p52.b3.B5(arrayList2, 10));
                int size4 = arrayList2.size();
                int i100 = 0;
                while (i100 < size4) {
                    Object obj5 = arrayList2.get(i100);
                    i100++;
                    arrayList5.add(((mx) obj5).JZ);
                }
                final h23.v vVarS = h23.cl.S(arrayList4, arrayList5, d2VarBM.CF, this.D, iBX, iBX2);
                ArrayList arrayList6 = new ArrayList();
                int size5 = arrayList3.size();
                int i101 = 0;
                int i102 = 0;
                while (i101 < size5) {
                    Object obj6 = arrayList3.get(i101);
                    i101++;
                    int i103 = i102 + 1;
                    if (i102 < 0) {
                        p52.v.B3();
                        throw null;
                    }
                    if (vVarS.B.contains(Integer.valueOf(i102))) {
                        arrayList6.add(obj6);
                    }
                    i102 = i103;
                }
                if (!vVarS.C) {
                    d2VarBM = null;
                }
                final ArrayList arrayListCZ = p52.b2.CZ(arrayList6, p52.v.V(d2VarBM));
                int size6 = arrayListCZ.size();
                int i104 = 0;
                int i105 = 0;
                while (i104 < size6) {
                    Object obj7 = arrayListCZ.get(i104);
                    i104++;
                    i105 += ((m1.d2) obj7).CF;
                }
                int size7 = arrayListCZ.size() - 1;
                if (size7 < 0) {
                    size7 = 0;
                }
                final int i106 = i105 + (size7 * iBX);
                final int iK = p76.v.K(i106, o6.b.P(j), o6.b.M(j));
                Iterator it2 = arrayListCZ.iterator();
                Integer numValueOf = null;
                if (it2.hasNext()) {
                    numValueOf = Integer.valueOf(((m1.d2) it2.next()).CG);
                    while (it2.hasNext()) {
                        Integer numValueOf2 = Integer.valueOf(((m1.d2) it2.next()).CG);
                        if (numValueOf.compareTo(numValueOf2) < 0) {
                            numValueOf = numValueOf2;
                        }
                    }
                }
                int iIntValue = numValueOf != null ? numValueOf.intValue() : 0;
                final l4 l4Var = this.F;
                final o6.h hVar2 = this.C;
                return ccVar.C7(iK, iIntValue, p52.bb.CF, new p69.g() { // from class: d71.m7
                    @Override // p69.g
                    public final Object invoke(Object obj8) {
                        m1.d1 d1Var = (m1.d1) obj8;
                        if (!ccVar.BP()) {
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = arrayList2;
                            int size8 = arrayList8.size();
                            int i107 = 0;
                            int i108 = 0;
                            while (i107 < size8) {
                                Object obj9 = arrayList8.get(i107);
                                i107++;
                                int i109 = i108 + 1;
                                if (i108 < 0) {
                                    p52.v.B3();
                                    throw null;
                                }
                                if (!vVarS.B.contains(Integer.valueOf(i108))) {
                                    arrayList7.add(obj9);
                                }
                                i108 = i109;
                            }
                            ArrayList arrayList9 = new ArrayList(p52.b3.B5(arrayList7, 10));
                            int size9 = arrayList7.size();
                            int i110 = 0;
                            while (i110 < size9) {
                                Object obj10 = arrayList7.get(i110);
                                i110++;
                                arrayList9.add(((mx) obj10).JX);
                            }
                            l4Var.invoke(p52.b2.DZ(arrayList9));
                        }
                        int iMin = hVar2 == null ? Math.min(0, iK - i106) : 0;
                        ArrayList arrayList10 = arrayListCZ;
                        int size10 = arrayList10.size();
                        int i111 = 0;
                        while (i111 < size10) {
                            Object obj11 = arrayList10.get(i111);
                            i111++;
                            m1.d2 d2Var = (m1.d2) obj11;
                            d1Var.Q(d2Var, iMin, 0, 0.0f);
                            iMin += d2Var.CF + iBX;
                        }
                        return p51.b2.B;
                    }
                });
            }
        }
        o80.k.B0("Collection contains no element matching the predicate.");
        return null;
    }
}
