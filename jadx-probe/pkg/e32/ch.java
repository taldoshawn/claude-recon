package e32;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ch implements p69.g {
    public final /* synthetic */ byte CF = 2;
    public final /* synthetic */ boolean CG;
    public final /* synthetic */ boolean CH;
    public final /* synthetic */ Object CJ;

    public /* synthetic */ ch(List list, boolean z, boolean z8) {
        this.CJ = list;
        this.CG = z;
        this.CH = z8;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0084  */
    /* JADX WARN: Code duplicated, block: B:45:0x0093  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c7  */
    @Override // p69.g
    public final Object invoke(Object obj) {
        boolean z;
        List list;
        List list2;
        byte b = this.CF;
        boolean z8 = this.CH;
        boolean z10 = this.CG;
        Object obj2 = this.CJ;
        switch (b) {
            case 0:
                p69.j jVar = (p69.j) obj2;
                if (z10) {
                    jVar.invoke(Boolean.TRUE, Boolean.valueOf(z8));
                }
                return new d50.d4(z10, jVar, z8, (byte) 1);
            case 1:
                k61.cc ccVar = (k61.cc) obj2;
                d2.x xVar = (d2.x) obj;
                byte b44 = 2;
                if (z10) {
                    return xVar.C(d2.r.B1(d2.cc.C, d2.cd.C), new d2.fg(false, new km(b44)));
                }
                if (z8) {
                    return xVar.C(d2.r.B1(d2.cc.C, d2.cd.C), null);
                }
                if (((Boolean) xVar.F()).booleanValue() || !ccVar.BD()) {
                    return xVar.C(d2.r.B1(d2.c5.W(new fq((byte) 17), 1), d2.c5.B1(new fq((byte) 18), 1)), ((Boolean) xVar.F()).booleanValue() ? null : d2.r.T(null, 2));
                }
                return xVar.C(d2.r.B1(d2.cc.C, d2.cd.C), null);
            default:
                ArrayList arrayList = new ArrayList((List) obj);
                for (d08.c6 c6VarB : (List) obj2) {
                    int size = arrayList.size();
                    int i = 0;
                    int i24 = 0;
                    while (true) {
                        if (i < size) {
                            Object obj3 = arrayList.get(i);
                            i++;
                            if (!p70.q.H(((d08.c6) obj3).B, c6VarB.B)) {
                                i24++;
                            }
                        } else {
                            i24 = -1;
                        }
                    }
                    if (i24 >= 0) {
                        d08.c6 c6Var = (d08.c6) arrayList.get(i24);
                        if (!z10 || c6Var.C() == 4) {
                            arrayList.remove(i24);
                            List list3 = c6VarB.L;
                            if (list3 == null || list3.isEmpty()) {
                                list3 = null;
                            }
                            Boolean bool = c6VarB.G;
                            Boolean bool2 = bool;
                            if (bool == null) {
                                bool2 = c6Var.G;
                            }
                            d08.bj bjVar = bool == null ? c6Var.J : c6VarB.J;
                            List list4 = list3;
                            if (list3 == null) {
                                list4 = c6Var.L;
                            }
                            List list5 = c6VarB.M;
                            if (list5 == null) {
                                list5 = c6Var.M;
                            } else {
                                if (list5.isEmpty()) {
                                    list5 = null;
                                }
                                if (list5 == null) {
                                    list5 = c6Var.M;
                                }
                            }
                            List list6 = c6VarB.N;
                            if (list6 == null) {
                                list6 = c6Var.N;
                            } else {
                                if (list6.isEmpty()) {
                                    list6 = null;
                                }
                                if (list6 == null) {
                                    list6 = c6Var.N;
                                }
                            }
                            List list7 = c6VarB.Q;
                            if (list7 == null) {
                                list7 = c6Var.Q;
                            }
                            boolean z11 = true;
                            if (!c6VarB.BK && (list3 != null || !c6Var.BK || (z8 && ((list2 = c6Var.L) == null || list2.isEmpty())))) {
                                z11 = false;
                            }
                            if (c6VarB.BL) {
                                z = true;
                                if (list3 == null && (list = c6Var.L) != null && !list.isEmpty()) {
                                    z = false;
                                }
                            } else {
                                z = false;
                            }
                            Boolean bool3 = c6Var.BM;
                            d08.c2 c2VarB = c6VarB.BJ;
                            if (list3 == null) {
                                c2VarB = d08.c2.B(c2VarB, c6Var.BJ.C);
                            }
                            c6VarB = d08.c6.B(c6VarB, bool2, bjVar, list4, list5, list6, list7, null, false, null, c2VarB, z11, z, bool3, 2147477679, 0);
                        }
                    }
                    int size2 = arrayList.size();
                    int size3 = 0;
                    int i39 = 0;
                    while (true) {
                        if (i39 < size2) {
                            Object obj4 = arrayList.get(i39);
                            i39++;
                            if (k08.bk.P.compare((d08.c6) obj4, c6VarB) <= 0) {
                                size3++;
                            }
                        } else {
                            size3 = -1;
                        }
                    }
                    if (size3 < 0) {
                        size3 = arrayList.size();
                    }
                    arrayList.add(size3, c6VarB);
                }
                return p52.b2.DT(arrayList);
        }
    }

    public /* synthetic */ ch(p69.j jVar, boolean z, boolean z8) {
        this.CG = z;
        this.CJ = jVar;
        this.CH = z8;
    }

    public /* synthetic */ ch(boolean z, boolean z8, k61.cc ccVar) {
        this.CG = z;
        this.CH = z8;
        this.CJ = ccVar;
    }
}
