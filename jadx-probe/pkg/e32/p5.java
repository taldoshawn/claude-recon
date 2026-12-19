package e32;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class p5 {
    public final p3 B;
    public final p90.b8 C;
    public final g12.j D;
    public final qz F;
    public boolean G;
    public final h9.b3 H;

    public p5(p3 p3Var, p90.b8 b8Var, g12.j jVar, qz qzVar) {
        this.B = p3Var;
        this.C = b8Var;
        this.D = jVar;
        this.F = qzVar;
        qzVar.C.add(this);
        this.H = h9.dl.C(new dt(this, (byte) 4));
    }

    public final ml B() {
        return (ml) this.F.B.getValue();
    }

    public final void C(j63.n nVar, Object obj, j63.b1 b1Var) {
        p3 p3Var = this.B;
        if (p3Var.M() != null) {
            ml mlVarB = B();
            List listB4 = p3Var.B4(obj);
            List list = mlVarB.B;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (!((mk) obj2).B().B40().equals(nVar.B40())) {
                    arrayList.add(obj2);
                }
            }
            this.F.B.setValue(new ml(p52.b2.D0(arrayList, new mk(nVar, listB4)), mlVarB.C));
        }
        b1Var.C(nVar);
    }

    public final void D() {
        ml mlVar;
        Object obj;
        qz qzVar = this.F;
        ArrayList arrayList = qzVar.C;
        arrayList.remove(this);
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            p5 p5Var = (p5) obj2;
            ml mlVarG = G(B());
            Collection collectionB = mlVarG != null ? mlVarG.B() : null;
            if (collectionB == null) {
                collectionB = p52.b9.CF;
            }
            if (!collectionB.isEmpty()) {
                Iterator it = collectionB.iterator();
                while (it.hasNext()) {
                    if (!p5Var.H((j63.f) it.next(), B())) {
                        arrayList2.add(obj2);
                        break;
                    }
                }
            }
        }
        int size2 = arrayList2.size();
        int i24 = 0;
        while (i24 < size2) {
            Object obj3 = arrayList2.get(i24);
            i24++;
            ((p5) obj3).G = true;
        }
        p3 p3Var = this.B;
        if (p3Var.M() == null) {
            mlVar = new ml();
        } else if (this.G || !arrayList.isEmpty()) {
            ml mlVarB = B();
            ArrayList arrayListB3 = p3Var.B3();
            ArrayList arrayList3 = new ArrayList(p52.b3.B5(arrayListB3, 10));
            int size3 = arrayListB3.size();
            int i39 = 0;
            while (i39 < size3) {
                Object obj4 = arrayListB3.get(i39);
                i39++;
                arrayList3.add(p3Var.B4(obj4));
            }
            List<mk> list = mlVarB.B;
            ArrayList arrayList4 = new ArrayList(p52.b3.B5(list, 10));
            for (mk mkVar : list) {
                int size4 = arrayList3.size();
                int i100 = 0;
                do {
                    obj = null;
                    if (i100 >= size4) {
                        break;
                    }
                    obj = arrayList3.get(i100);
                    i100++;
                } while (!mkVar.C((List) obj));
                List list2 = (List) obj;
                if (list2 != null) {
                    mkVar = new mk(mkVar.B(), list2);
                }
                arrayList4.add(mkVar);
            }
            mlVar = new ml(arrayList4, mlVarB.C);
        } else {
            mlVar = G(B());
            if (mlVar == null) {
                mlVar = new ml();
            }
        }
        qzVar.B.setValue(mlVar);
    }

    public final void F(List list, String str, String str2, j63.b1 b1Var) {
        if (this.B.M() != null) {
            ml mlVarB = B();
            c63.d dVar = mlVarB.C;
            if (dVar == null || !p70.q.H((String) dVar.CH, str)) {
                dVar = null;
            }
            List list2 = mlVarB.B;
            Collection collection = dVar != null ? (ArrayList) dVar.CF : null;
            if (collection == null) {
                collection = p52.b9.CF;
            }
            ArrayList arrayListCZ = p52.b2.CZ(collection, list);
            if (dVar != null) {
                str = (String) dVar.CG;
            }
            this.F.B.setValue(new ml(list2, new c63.d(arrayListCZ, str, str2)));
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            b1Var.C((j63.f) it.next());
        }
    }

    public final ml G(ml mlVar) {
        Object next;
        List list = mlVar.B;
        c63.d dVar = mlVar.C;
        if (list.isEmpty() && dVar == null) {
            return null;
        }
        p3 p3Var = this.B;
        CharSequence text = p3Var.getText();
        ArrayList arrayListB3 = p3Var.B3();
        ArrayList arrayList = new ArrayList(p52.b3.B5(arrayListB3, 10));
        int size = arrayListB3.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListB3.get(i);
            i++;
            arrayList.add(p3Var.B4(obj));
        }
        ArrayList arrayList2 = new ArrayList();
        int size2 = arrayList.size();
        int i24 = 0;
        while (i24 < size2) {
            Object obj2 = arrayList.get(i24);
            i24++;
            List list2 = (List) obj2;
            Iterator it = mlVar.B.iterator();
            do {
                next = null;
                if (!it.hasNext()) {
                    break;
                }
                next = it.next();
            } while (!((mk) next).C(list2));
            mk mkVar = (mk) next;
            mk mkVar2 = mkVar != null ? new mk(mkVar.B(), list2) : null;
            if (mkVar2 != null) {
                arrayList2.add(mkVar2);
            }
        }
        if (dVar == null || !p79.x.DV(text, (String) dVar.CH)) {
            dVar = null;
        }
        ml mlVar2 = new ml(arrayList2, dVar);
        if (arrayList2.isEmpty() && dVar == null) {
            return null;
        }
        return mlVar2;
    }

    public final boolean H(j63.f fVar, ml mlVar) {
        ml mlVarG = G(mlVar);
        Collection collectionB = mlVarG != null ? mlVarG.B() : null;
        if (collectionB == null) {
            collectionB = p52.b9.CF;
        }
        if (collectionB.isEmpty()) {
            return false;
        }
        Iterator it = collectionB.iterator();
        while (it.hasNext()) {
            if (((j63.f) it.next()) == fVar) {
                return true;
            }
        }
        return false;
    }
}
