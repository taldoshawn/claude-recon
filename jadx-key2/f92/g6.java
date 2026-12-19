package f92;

import d54.ss;
import d98.nv;
import f16.db4;
import f88.k3;
import f88.k9;
import f88.kc;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class g6 extends q {
    public final b19.f CH;
    public final db4 CJ;
    public final l88.cr CK;
    public final LinkedHashMap CL;
    public final LinkedHashSet CM;
    public final LinkedHashMap CN;
    public boolean CP;

    public g6(cj cjVar) {
        super(cjVar);
        b19.f fVar = null;
        if (!cjVar.J && (cjVar.D instanceof k26.c)) {
            f62.n nVar = cjVar.F;
            String str = cjVar.H.BD;
            c7 c7Var = new c7(cjVar, (byte) 5);
            fVar = new b19.f();
            fVar.CH = new f70.l(c7Var, nVar.FK(), nVar.LK().contains(f62.dp.K0), false);
            k32.c cVar = nVar.LK().contains(f62.dp.CK) ? str != null ? new k32.c(str) : null : null;
            fVar.CJ = cVar != null ? cVar.B : null;
            fVar.CF = nVar.K7() != f76.bn.CF;
            fVar.CG = nVar.GF();
        }
        this.CH = fVar;
        nv nvVar = (nv) ((b64.q) cjVar.G.H).CF;
        db4 db4Var = new db4();
        db4Var.CF = nvVar;
        db4Var.CG = fVar;
        db4Var.CH = new HashMap();
        this.CJ = db4Var;
        this.CK = new l88.cr(this, db4Var);
        this.CL = new LinkedHashMap();
        this.CM = new LinkedHashSet();
        this.CN = new LinkedHashMap();
    }

    public final void B0(k3 k3Var, boolean z) {
        cj cjVar = (cj) this.CF;
        String str = k3Var.B;
        if (z) {
            return;
        }
        cjVar.B0.B6(k3Var);
        cjVar.B7.JX.remove(new k32.d5(str));
        this.CM.remove(new k32.d5(str));
        this.CL.put(new k32.d5(str), k3Var);
    }

    public final void B1(List list) {
        LinkedHashMap linkedHashMap;
        cj cjVar = (cj) this.CF;
        d8 d8Var = cjVar.B7;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            linkedHashMap = this.CN;
            if (!zHasNext) {
                break;
            }
            Object next = it.next();
            String str = ((k32.d5) next).B;
            if (Z(str) == null && !linkedHashMap.containsKey(new k32.d5(str))) {
                arrayList.add(next);
            }
        }
        if (d8Var.JX.addAll(arrayList)) {
            d8Var.JZ = true;
        }
        HashSet hashSet = new HashSet();
        for (Object obj : list) {
            String str2 = ((k32.d5) obj).B;
            if (Z(str2) != null && !linkedHashMap.containsKey(new k32.d5(str2))) {
                hashSet.add(obj);
            }
        }
        boolean z = true;
        if (!this.CP) {
            if (list.isEmpty()) {
                z = false;
                break;
            }
            Iterator it2 = list.iterator();
            do {
                if (!it2.hasNext()) {
                    z = false;
                    break;
                }
            } while (!linkedHashMap.containsKey(new k32.d5(((k32.d5) it2.next()).B)));
        }
        this.CP = z;
        p52.b7.BH(this.CL.keySet(), p52.b2.DZ(list));
        p52.b7.BB(this.CM, hashSet);
        ((gf) this.CG).B.G.J(hashSet);
        gm gmVar = cjVar.B0;
        if (((gf) gmVar.CG).B.C9().isEmpty()) {
            return;
        }
        p52.b7.BB(gmVar.K5, list);
    }

    public final void B2(br brVar) {
        if (brVar.F) {
            return;
        }
        B5(brVar);
        B0(brVar.B, false);
    }

    public final f88.v B3(f88.v vVar) {
        k3 k3VarZ;
        kc kcVar;
        f88.bc_ bc_VarB;
        f88.bc_ bc_Var = vVar.B;
        return (bc_Var.H || (k3VarZ = Z(bc_Var.C)) == null || k3VarZ.G || (kcVar = (kc) ((gf) this.CG).B.G.C().get(new f88.dl(bc_Var.B))) == null || (bc_VarB = kcVar.B()) == null || !bc_VarB.H) ? vVar : f88.v.B(vVar, f88.bc_.B(bc_Var, null, 0, null, true, false, 95), null, 2);
    }

    public final List B4(List list) {
        b19.f fVar = this.CH;
        if (fVar == null) {
            return list;
        }
        f70.l lVar = (f70.l) fVar.CH;
        ArrayList arrayList = new ArrayList(p52.b3.B5(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(lVar.D((k9) it.next()));
        }
        return arrayList;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void B5(br brVar) {
        ArrayList arrayListV = V(brVar);
        g04.f fVar = ((gf) this.CG).B;
        p83.j jVarB = fVar.G.B(brVar.B.B);
        ArrayList arrayList = new ArrayList(p52.b3.B5(jVarB, 10));
        Iterator<E> it = jVarB.iterator();
        while (it.hasNext()) {
            arrayList.add(new f88.dl(((kc) it.next()).B().B));
        }
        if (!arrayList.isEmpty()) {
            f88.f7 f7Var = fVar.G;
            List listCX = arrayList;
            if (Z(brVar.B.B) != null) {
                HashSet hashSet = new HashSet();
                int size = arrayListV.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayListV.get(i);
                    i++;
                    hashSet.add(new f88.dl(((f88.v) obj).B.B));
                }
                listCX = p52.b2.CX(arrayList, hashSet);
            }
            f7Var.H(listCX);
        }
        fVar.G.Q(arrayListV);
    }

    @Override // f92.q
    public final void C() {
        this.CK.CM = p52.b9.CF;
        this.CL.clear();
        this.CM.clear();
    }

    @Override // f92.q
    public final void Q() {
        if (this.CH != null) {
            cj cjVar = (cj) this.CF;
            String str = cjVar.H.BD;
            String strM = null;
            if (str != null) {
                k32.c cVar = new k32.c(str);
                if (!cjVar.L.contains(f62.dp.CK)) {
                    cVar = null;
                }
                String str2 = cVar != null ? cVar.B : null;
                if (str2 != null) {
                    strM = f89.t.M(str2);
                }
            }
            bm bmVar = new bm();
            bmVar.G(strM);
            f88.g6.H(100, 0L, bmVar.L(), cjVar);
        }
    }

    public final void T(f88.v vVar) {
        ((gf) this.CG).B.G.Q(p52.v.S(B3(vVar)));
    }

    public final ArrayList V(br brVar) {
        if (brVar.B.G) {
            return brVar.B();
        }
        ArrayList arrayListB = brVar.B();
        ArrayList arrayList = new ArrayList(p52.b3.B5(arrayListB, 10));
        int size = arrayListB.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListB.get(i);
            i++;
            arrayList.add(B3((f88.v) obj));
        }
        return arrayList;
    }

    public final void W() {
        String str;
        String str2;
        gf gfVar = (gf) this.CG;
        LinkedHashMap linkedHashMap = this.CL;
        boolean zIsEmpty = linkedHashMap.isEmpty();
        LinkedHashSet linkedHashSet = this.CM;
        if (zIsEmpty && linkedHashSet.isEmpty() && !this.CP) {
            return;
        }
        this.CP = false;
        f88.dx dxVarC1 = gfVar.B.C1();
        k3 k3VarZ = null;
        if (dxVarC1 != null && (str2 = dxVarC1.C) != null) {
            k3VarZ = Z(str2);
        }
        HashSet hashSet = new HashSet();
        while (k3VarZ != null) {
            String str3 = k3VarZ.B;
            if (!linkedHashSet.contains(new k32.d5(str3))) {
                if (!this.CN.containsKey(new k32.d5(str3))) {
                    break;
                }
            }
            k3VarZ = (!ss.B2(str3, hashSet) || (str = k3VarZ.C) == null) ? null : Z(str);
        }
        for (Object obj : linkedHashMap.values()) {
            obj.getClass();
            k3 k3Var = (k3) obj;
            if (k3VarZ != null) {
                String str4 = k3Var.C;
                if ((str4 != null ? str4.equals(k3VarZ.B) : false) || k3Var.F > k3VarZ.F) {
                }
            }
            k3VarZ = k3Var;
        }
        Collection collectionValues = linkedHashMap.values();
        collectionValues.getClass();
        f04.f0.BL(gfVar, p52.b2.DT(collectionValues), p52.b2.DT(linkedHashSet), k3VarZ != null ? k3VarZ.B : null);
        linkedHashMap.clear();
        linkedHashSet.clear();
    }

    public final k3 Z(String str) {
        p83.l lVar;
        k3 k3Var = (k3) d79.c6.D(str, this.CL);
        if (k3Var != null) {
            return k3Var;
        }
        f88.dx dxVarC1 = ((gf) this.CG).B.C1();
        if (dxVarC1 == null || (lVar = dxVarC1.B) == null) {
            return null;
        }
        return (k3) d98.fq.H(lVar, str);
    }
}
