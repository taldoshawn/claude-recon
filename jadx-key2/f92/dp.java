package f92;

import d54.ss;
import f88.k3;
import f88.k7;
import f88.kq;
import f88.kt;
import f88.kw;
import f88.tp;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public final class dp extends q {
    public Set CH;
    public String CJ;

    /* JADX WARN: Code duplicated, block: B:100:0x0227  */
    /* JADX WARN: Code duplicated, block: B:158:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:161:0x02f0  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // f92.q
    public final void B() {
        Object objPrevious;
        k3 k3Var;
        Object next;
        boolean zEquals;
        k3 k3Var2;
        gf gfVar = (gf) this.CG;
        g04.f fVar = gfVar.B;
        f88.dx dxVarC1 = fVar.C1();
        if (dxVarC1 != null) {
            String str = dxVarC1.C;
            p83.l lVar = dxVarC1.B;
            if (((p52.b) fVar.C9()).isEmpty()) {
                this.CH = p52.bc_.CF;
            }
            int i = 0;
            for (kw kwVar : fVar.C9()) {
                int i24 = i + 1;
                kt ktVar = kwVar instanceof kt ? (kt) kwVar : null;
                if (ktVar != null) {
                    if (!ktVar.KB.XP() || ktVar.CH != null) {
                        ktVar = null;
                    }
                    if (ktVar != null && (k3Var2 = ktVar.CF) != null) {
                        String str2 = k3Var2.B;
                        if (k3Var2.C != null) {
                            this.CH = p52.bs.B9(this.CH, new k32.d5(str2));
                        } else if (str != null && ss.B8(str2, this.CH)) {
                            f88.dx dxVarC2 = fVar.C1();
                            Map map = dxVarC2 != null ? dxVarC2.B : null;
                            if (map == null) {
                                map = p52.bb.CF;
                            }
                            if (!map.containsKey(new k32.d5(str2))) {
                                gfVar.BZ(((p84.b) fVar.C9()).set(i, (Object) kt.B((kt) kwVar, k3.B(k3Var2, null, str, null, 0, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, false, null, false, false, null, false, false, null, null, null, null, null, -3, Integer.MAX_VALUE), null, null, false, null, null, false, null, null, false, false, false, false, false, null, 4194302)));
                            }
                        }
                    }
                }
                i = i24;
            }
            for (Map.Entry entry : fVar.BC().entrySet()) {
                String str3 = ((k32.d5) entry.getKey()).B;
                tp tpVar = (tp) entry.getValue();
                boolean zJ = tpVar.J();
                Set set = tpVar.F;
                String str4 = tpVar.C;
                if (!zJ || tpVar.BV != 0) {
                    k7 k7VarF = tpVar.F();
                    if (k7VarF != null) {
                        String str5 = k7VarF.JX;
                        boolean z = k7VarF.K2;
                        if (!z && !tpVar.BC && !d98.fq.B4(lVar, str5)) {
                            k3 k3Var3 = (k3) d98.fq.H(lVar, str4);
                            String str6 = k3Var3 != null ? k3Var3.C : null;
                            if (str6 != null ? str6.equals(str5) : false) {
                                gfVar.B3(fVar.BC().BB(new k32.d5(str3), tp.B(tpVar, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0, null, true, false, 0, 0, 0, null, null, null, false, null, null, null, null, null, null, -1, 65534)));
                            }
                        }
                        k3 k3Var4 = (k3) d98.fq.H(lVar, str5);
                        if (k3Var4 != null) {
                            if (k3Var4.B5 != null) {
                                k3Var4 = null;
                            }
                            if (k3Var4 != null) {
                                String str7 = k3Var4.B;
                                p83.j jVarC9 = fVar.C9();
                                ListIterator listIterator = jVarC9.listIterator(((p52.b) jVarC9).B());
                                while (true) {
                                    objPrevious = null;
                                    if (!listIterator.hasPrevious()) {
                                        break;
                                    }
                                    objPrevious = listIterator.previous();
                                    kw kwVar2 = (kw) objPrevious;
                                    if (kwVar2 instanceof kt) {
                                        kt ktVar2 = (kt) kwVar2;
                                        if (p70.q.H(ktVar2.CG.B, str3) && ktVar2.KB.XP()) {
                                            break;
                                        }
                                    }
                                }
                                kt ktVar3 = (kt) objPrevious;
                                if (ktVar3 != null && ktVar3.K9) {
                                    f89.p.BW(gfVar, str3);
                                }
                                if (tpVar.BJ == null && (!d98.fq.B4(lVar, str4) || tpVar.J())) {
                                    if (str != null) {
                                        Iterator it = p78.t.C8(new f88.dw(dxVarC1, str, (byte) 0), 64).iterator();
                                        do {
                                            next = null;
                                            if (!it.hasNext()) {
                                                break;
                                            }
                                            next = it.next();
                                            String str8 = ((k3) next).C;
                                            zEquals = false;
                                            if (str8 != null) {
                                                zEquals = str8.equals(str7);
                                            }
                                        } while (!zEquals);
                                        k3Var = (k3) next;
                                        if (k3Var == null || k3Var.D != c84.d0.CG || ss.B8(k3Var.B, set)) {
                                            k3Var = null;
                                        }
                                    } else {
                                        k3Var = null;
                                    }
                                    if (tpVar.J()) {
                                        p83.l lVarBC = fVar.BC();
                                        if (!lVarBC.isEmpty()) {
                                            Iterator it2 = lVarBC.entrySet().iterator();
                                            while (true) {
                                                if (it2.hasNext()) {
                                                    Map.Entry entry2 = (Map.Entry) it2.next();
                                                    String str9 = ((k32.d5) entry2.getKey()).B;
                                                    tp tpVar2 = (tp) entry2.getValue();
                                                    if (!p70.q.H(str9, str3)) {
                                                        if (tpVar2.BJ != null) {
                                                            String str10 = k3Var != null ? k3Var.B : null;
                                                            if (!(str10 != null ? p70.q.H(str9, str10) : false)) {
                                                                continue;
                                                            }
                                                        }
                                                        k7 k7VarF2 = tpVar2.F();
                                                        if (k7VarF2 == null || !k7VarF2.K2 || !p70.q.H(k7VarF2.JX, str7)) {
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        if (k3Var == null) {
                                            if (!z) {
                                                String strC3 = gfVar.C3();
                                                if (strC3 != null ? strC3.equals(str7) : false) {
                                                    if (ktVar3 != null) {
                                                        f89.p.CR(gfVar, kq.CH, str3);
                                                    }
                                                    T(str3, tpVar, k3Var != null ? k3Var.B : null);
                                                }
                                            }
                                        } else if (p70.q.H(k3Var.B, str3) || !p70.q.H(k3Var.C(), "error")) {
                                            if (ktVar3 != null) {
                                                f89.p.CR(gfVar, kq.CH, str3);
                                            }
                                            T(str3, tpVar, k3Var != null ? k3Var.B : null);
                                        }
                                    } else if (k3Var != null) {
                                        String str11 = k3Var.B;
                                        if (ktVar3 == null || !ktVar3.K9) {
                                            if (z) {
                                                String str12 = this.CJ;
                                                if (!(str12 != null ? p70.q.H(str3, str12) : false) || !set.isEmpty()) {
                                                }
                                            } else if (!p70.q.H(str11, str3)) {
                                                tp tpVar3 = (tp) d98.fq.H(fVar.BC(), str11);
                                                if ((tpVar3 != null ? tpVar3.F() : null) != null) {
                                                }
                                            }
                                        }
                                        if (ktVar3 != null) {
                                            f89.p.CR(gfVar, kq.CH, str3);
                                        }
                                        T(str3, tpVar, k3Var != null ? k3Var.B : null);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final void T(String str, tp tpVar, String str2) {
        int i = tpVar.BW;
        if (i == 0) {
            i = tpVar.BV;
        }
        tp tpVarB = tp.B(tpVar, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0, null, false, false, i, 0, 0, null, null, null, false, null, null, null, null, null, null, -1103101953, 65531);
        gf gfVar = (gf) this.CG;
        p83.l lVarBC = gfVar.B.BC();
        k32.d5 d5Var = new k32.d5(str);
        if (str2 != null) {
            tpVarB = tp.B(tpVarB, null, str2, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0, null, false, false, 0, 0, 0, null, null, null, false, null, null, null, null, null, null, -3, 65535);
        }
        gfVar.B3(lVarBC.BB(d5Var, tpVarB));
    }
}
