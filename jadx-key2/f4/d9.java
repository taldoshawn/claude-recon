package f4;

import e19.dz;
import f34.qb;
import java.util.ArrayList;
import java.util.List;
import m4.dm;

/* JADX INFO: loaded from: classes.dex */
public final class d9 {
    public final h9.cj B = h9.j.BH(null);
    public n4.l C;
    public final j4.x D;

    public d9(n4.l lVar) {
        qb qbVar = new qb((byte) 19);
        lVar.getClass();
        n4.h hVar = new n4.h(lVar);
        ArrayList arrayList = hVar.CH;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            List list = (List) qbVar.invoke(((n4.g) arrayList.get(i)).B(Integer.MIN_VALUE));
            ArrayList arrayList3 = new ArrayList(list.size());
            int size2 = list.size();
            for (int i24 = 0; i24 < size2; i24++) {
                n4.j jVar = (n4.j) list.get(i24);
                arrayList3.add(new n4.g(jVar.C, jVar.D, jVar.B, jVar.F));
            }
            p52.b7.BB(arrayList2, arrayList3);
        }
        arrayList.clear();
        arrayList.addAll(arrayList2);
        this.C = hVar.T();
        this.D = new j4.x();
    }

    public static n4.j D(n4.j jVar, n4.bn bnVar) {
        n4.w wVar = bnVar.C;
        int iD = wVar.D(wVar.H - 1, false);
        if (jVar.C < iD) {
            return n4.j.B(jVar, null, 0, Math.min(jVar.D, iD), 11);
        }
        return null;
    }

    public final void B(h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1154651354);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.N(this) ? 4 : 2) | i;
        }
        byte b = 2;
        if (bfVar.C1((i24 & 3) != 2, i24 & 1)) {
            dm dmVar = (dm) bfVar.Q(m4.cm.V);
            n4.l lVar = this.C;
            List listB = lVar.B(lVar.CG.length());
            int size = listB.size();
            for (int i39 = 0; i39 < size; i39++) {
                n4.j jVar = (n4.j) listB.get(i39);
                int i100 = jVar.C;
                Object obj = jVar.B;
                p58.f fVar = null;
                if (i100 != jVar.D) {
                    bfVar.CD(725516538);
                    Object objBV = bfVar.BV();
                    h9.bs bsVar = h9.l.B;
                    if (objBV == bsVar) {
                        objBV = d37.b5.D(bfVar);
                    }
                    e2.s sVar = (e2.s) objBV;
                    e8.l.B5(bfVar, 727333386, 6, i9.k.G(1731209863, new dz((Object) this, (Object) jVar, (Object) sVar, (Object) dmVar, (byte) 11), bfVar), bfVar);
                    bfVar.Z(false);
                    n4.t tVar = (n4.t) obj;
                    n4.bp bpVarC = tVar.C();
                    if (bpVarC == null || (bpVarC.B == null && bpVarC.C == null && bpVarC.D == null && bpVarC.F == null)) {
                        bfVar.CD(729535006);
                        bfVar.Z(false);
                    } else {
                        bfVar.CD(727506335);
                        Object objBV2 = bfVar.BV();
                        if (objBV2 == bsVar) {
                            objBV2 = new cg(sVar);
                            bfVar.CQ(objBV2);
                        }
                        cg cgVar = (cg) objBV2;
                        boolean zN = bfVar.N(cgVar);
                        Object objBV3 = bfVar.BV();
                        if (zN || objBV3 == bsVar) {
                            objBV3 = new b70.j(cgVar, fVar, (byte) 5);
                            bfVar.CQ(objBV3);
                        }
                        h9.j.L(bfVar, p51.b2.B, (p69.j) objBV3);
                        h9.cf cfVar = cgVar.C;
                        h9.cf cfVar2 = cgVar.C;
                        Boolean boolValueOf = Boolean.valueOf((cfVar.N() & 2) != 0);
                        Boolean boolValueOf2 = Boolean.valueOf((cfVar2.N() & 1) != 0);
                        Boolean boolValueOf3 = Boolean.valueOf((cfVar2.N() & 4) != 0);
                        n4.bp bpVarC2 = tVar.C();
                        n4.bh bhVar = bpVarC2 != null ? bpVarC2.B : null;
                        n4.bp bpVarC3 = tVar.C();
                        n4.bh bhVar2 = bpVarC3 != null ? bpVarC3.C : null;
                        n4.bp bpVarC4 = tVar.C();
                        n4.bh bhVar3 = bpVarC4 != null ? bpVarC4.D : null;
                        n4.bp bpVarC5 = tVar.C();
                        Object[] objArr = {boolValueOf, boolValueOf2, boolValueOf3, bhVar, bhVar2, bhVar3, bpVarC5 != null ? bpVarC5.F : null};
                        boolean zN2 = bfVar.N(this) | bfVar.L(jVar) | bfVar.N(cgVar);
                        Object objBV4 = bfVar.BV();
                        if (zN2 || objBV4 == bsVar) {
                            objBV4 = new e4.cp(this, jVar, cgVar);
                            bfVar.CQ(objBV4);
                        }
                        C(objArr, (p69.g) objBV4, bfVar, (i24 << 6) & 896);
                        bfVar.Z(false);
                    }
                    bfVar.Z(false);
                } else {
                    bfVar.CD(729548894);
                    bfVar.Z(false);
                }
            }
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new e96.b1(this, i, b);
        }
    }

    public final void C(Object[] objArr, p69.g gVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-2083052099);
        int i24 = i;
        if ((i & 48) == 0) {
            i24 = (bfVar.N(gVar) ? 32 : 16) | i;
        }
        if ((i & 384) == 0) {
            i24 |= bfVar.N(this) ? 256 : 128;
        }
        bfVar.C8(-358306546, Integer.valueOf(objArr.length));
        int i39 = i24 | (bfVar.J(objArr.length) ? 4 : 0);
        for (Object obj : objArr) {
            int i100 = 0;
            if (bfVar.N(obj)) {
                i100 = 4;
            }
            i39 |= i100;
        }
        bfVar.Z(false);
        if ((i39 & 14) == 0) {
            i39 |= 2;
        }
        if (bfVar.C1((i39 & 147) != 146, i39 & 1)) {
            c13.q qVar = new c13.q(2);
            qVar.B(gVar);
            qVar.C(objArr);
            ArrayList arrayList = qVar.B;
            Object[] array = arrayList.toArray(new Object[arrayList.size()]);
            boolean zN = bfVar.N(this) | ((i39 & 112) == 32);
            Object objBV = bfVar.BV();
            if (zN || objBV == h9.l.B) {
                objBV = new b0(this, gVar, (byte) 1);
                bfVar.CQ(objBV);
            }
            h9.j.K(array, (p69.g) objBV, bfVar);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new e54.dg(this, objArr, gVar, i, (byte) 4);
        }
    }
}
