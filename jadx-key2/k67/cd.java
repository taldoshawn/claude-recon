package k67;

import f36.b82;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public abstract class cd {
    public static final h9.b7 B = new h9.b7(new k63.c8((byte) 14), (byte) 1);

    public static final int B(fb fbVar) {
        if (fbVar != null) {
            return fbVar instanceof f9 ? ((f9) fbVar).C : ((f8) fbVar).C;
        }
        o80.k.X();
        return 0;
    }

    public static final int C(fb fbVar) {
        if (fbVar != null) {
            return fbVar instanceof f9 ? ((f9) fbVar).B : ((f8) fbVar).B;
        }
        o80.k.X();
        return 0;
    }

    public static final int D(e6.s sVar) {
        return (((int) (sVar.F() & 4294967295L)) - sVar.L()) - sVar.G();
    }

    public static final boolean F(e6.s sVar, e6.s sVar2) {
        return D(sVar) != D(sVar2) || L(sVar, sVar2);
    }

    public static final cg G(cb cbVar, int i, h9.m mVar, int i24, int i39) {
        if ((i39 & 2) != 0) {
            i = 0;
        }
        Object[] objArr = {cbVar};
        j3.n nVarC = j3.b.C(new k51.c7((byte) 7), new h23.f(cbVar, (byte) 1));
        h9.bf bfVar = (h9.bf) mVar;
        boolean zN = bfVar.N(cbVar);
        boolean z = true;
        if ((((i24 & 112) ^ 48) <= 32 || !bfVar.J(i)) && (i24 & 48) != 32) {
            z = false;
        }
        byte b = 18;
        cg cgVar = (cg) j3.b.G(objArr, nVarC, (p69.b) g51.r.C(bfVar, z | zN, new i52.d(cbVar, i, b)), bfVar, 0);
        h9.j.P(cbVar, cgVar, (p69.j) g51.r.C(bfVar, bfVar.N(cbVar) | bfVar.N(cgVar), new k51.b(cbVar, cgVar, (byte) 16)), bfVar);
        h9.j.L(bfVar, cgVar, (p69.j) g51.r.C(bfVar, bfVar.N(cgVar), new k47.bp(cgVar, b)));
        return cgVar;
    }

    public static final e6.b8 H(int i, h9.m mVar, int i24) {
        e6.b8 b8Var;
        if ((i24 & 1) != 0) {
            i = 0;
        }
        h9.bf bfVar = (h9.bf) mVar;
        cb cbVar = (cb) bfVar.Q(B);
        if (cbVar == null) {
            bfVar.CD(-968980558);
            bfVar.Z(false);
            b8Var = null;
        } else {
            bfVar.CD(-968980557);
            b8Var = G(cbVar, i, bfVar, 0, 0).C;
            bfVar.Z(false);
        }
        if (b8Var != null) {
            bfVar.CD(384383819);
            bfVar.Z(false);
            return b8Var;
        }
        bfVar.CD(384386299);
        e6.b8 b8VarB = e6.bc_.B(i, 0, bfVar, 0, 2);
        bfVar.Z(false);
        return b8VarB;
    }

    public static final d5.dl J(h9.m mVar) {
        h9.bf bfVar = (h9.bf) mVar;
        cb cbVar = (cb) bfVar.Q(B);
        d5.dl dlVarB0 = cbVar != null ? cbVar.C : null;
        if (dlVarB0 == null) {
            bfVar.CD(-1161463794);
            dlVarB0 = d5.t.B0(0, bfVar, 0, 1);
        } else {
            bfVar.CD(-1161464879);
        }
        bfVar.Z(false);
        return dlVarB0;
    }

    public static final h9.c6 K(Object obj, Object obj2, h9.m mVar) {
        LinkedHashMap linkedHashMap;
        h9.bf bfVar = (h9.bf) mVar;
        cb cbVar = (cb) bfVar.Q(B);
        boolean zL = bfVar.L(cbVar) | bfVar.L(obj);
        Object objBV = bfVar.BV();
        if (zL || objBV == h9.l.B) {
            if (cbVar == null || (linkedHashMap = cbVar.G) == null) {
                objBV = h9.j.BH(obj2);
            } else {
                Object objBH = linkedHashMap.get(obj);
                if (objBH == null) {
                    objBH = h9.j.BH(obj2);
                    linkedHashMap.put(obj, objBH);
                }
                objBV = (h9.c6) objBH;
            }
            bfVar.CQ(objBV);
        }
        return (h9.c6) objBV;
    }

    public static final boolean L(e6.s sVar, e6.s sVar2) {
        List listM = sVar2.M();
        if (listM == sVar.M() || listM.isEmpty()) {
            return false;
        }
        int index = ((e6.n) p52.b2.C1(listM)).getIndex();
        List<e6.n> listM2 = sVar.M();
        if (listM2 != null && listM2.isEmpty()) {
            return false;
        }
        for (e6.n nVar : listM2) {
            int index2 = nVar.getIndex() - index;
            if (index2 >= 0 && index2 < listM.size() && ((e6.n) listM.get(index2)).getIndex() == nVar.getIndex() && ((e6.n) listM.get(index2)).C() != nVar.C()) {
                return true;
            }
        }
        return false;
    }

    public static Object M(e6.b8 b8Var, b82 b82Var) {
        int iC;
        int iD;
        Object next;
        p51.j.F(b82Var.CJ);
        byte b = b82Var.CK;
        p51.b2 b2Var = p51.b2.B;
        p59.b bVar = p59.b.CF;
        if (b == 0) {
            if (b8Var.P()) {
                iC = b8Var.Z().C() - 1;
                List listM = b8Var.Z().M();
                if (listM == null || !listM.isEmpty()) {
                    Iterator it = listM.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            iD = 1 - D(b8Var.Z());
                            b82Var.CG = b8Var;
                            b82Var.CH = iC;
                            b82Var.CK = (byte) 1;
                            if (b8Var.B1(iC, iD, b82Var) != bVar) {
                            }
                        } else if (((e6.n) it.next()).getIndex() == iC) {
                        }
                    }
                } else {
                    iD = 1 - D(b8Var.Z());
                    b82Var.CG = b8Var;
                    b82Var.CH = iC;
                    b82Var.CK = (byte) 1;
                    if (b8Var.B1(iC, iD, b82Var) != bVar) {
                    }
                }
                return bVar;
            }
            return b2Var;
        }
        iC = b82Var.CH;
        b8Var = b82Var.CG;
        if (b != 1) {
            return b2Var;
        }
        Iterator itS = d37.b5.S(b8Var);
        do {
            next = null;
            if (!itS.hasNext()) {
                break;
            }
            next = itS.next();
        } while (((e6.n) next).getIndex() != iC);
        e6.n nVar = (e6.n) next;
        if (nVar != null) {
            int iC2 = nVar.C() - D(b8Var.Z());
            b82Var.CG = null;
            b82Var.CH = iC;
            b82Var.CK = (byte) 2;
            if (b8Var.B1(iC, iC2, b82Var) == bVar) {
                return bVar;
            }
        }
        return b2Var;
    }

    public static final boolean N(fb fbVar, fb fbVar2) {
        return C(fbVar) == C(fbVar2) && B(fbVar) == B(fbVar2);
    }
}
