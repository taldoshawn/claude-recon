package h48;

import d37.l4;
import f36.ts;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public abstract class ft {
    public static final h9.b7 B = new h9.b7(new cd((byte) 5), (byte) 0);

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
    public static final void B(e6.d dVar, fs fsVar, String str, j6.w wVar, i9.d dVar2, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(464634064);
        int iGJ = g51.d.GJ(bfVar, dVar2, i, g51.d.BT(bfVar, wVar, i, g51.d.BB(bfVar, str, i, g51.d.V(bfVar, fsVar, i, g51.d.F(bfVar, dVar, i, i)))));
        if (g51.d.J8(bfVar, iGJ)) {
            i82.ct ctVar = fsVar.B;
            boolean zContains = ctVar.F().contains(str);
            List listG = ctVar.G(str, bfVar, (iGJ >> 6) & 14);
            boolean zL = bfVar.L(listG);
            Object objBV = bfVar.BV();
            if (zL || objBV == h9.l.B) {
                objBV = f29.k.V(listG);
                bfVar.CQ(objBV);
            }
            i82.cw.B(dVar, ctVar, fsVar.C, str, zContains, wVar, i9.k.G(629535361, new e30.b2(ctVar, str, zContains, (List) objBV, dVar2), bfVar), bfVar, (iGJ & 14) | 1572864 | ((iGJ << 3) & 7168) | ((iGJ << 6) & 458752));
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new ts((Object) dVar, (Object) fsVar, str, wVar, dVar2, i, (byte) 25);
        }
    }

    public static final fs C(c8 c8Var, dj djVar, boolean z, e6.b8 b8Var, e4.c9 c9Var, h9.m mVar, int i) {
        Object next;
        Iterator it = djVar.B.iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            }
            next = it.next();
        } while (((e81.bj) next).D.isEmpty());
        e81.bj bjVar = (e81.bj) next;
        Iterable iterableB = null;
        if (bjVar != null) {
            if (!p70.q.H(bjVar.B, "pinned")) {
                bjVar = null;
            }
            if (bjVar != null) {
                iterableB = djVar.B(bjVar);
            }
        }
        Iterable iterable = p52.b9.CF;
        if (iterableB == null) {
            iterableB = iterable;
        }
        p51.k kVarB7 = p52.b3.B7(iterableB);
        List list = (List) kVarB7.CF;
        List listG = (List) kVarB7.CG;
        if (z) {
            listG = g4.G(list, listG, new HashSet());
        }
        ArrayList arrayListF2 = p52.b2.F2(listG, list);
        ArrayList arrayList = new ArrayList();
        int size = arrayListF2.size();
        int i24 = 0;
        while (i24 < size) {
            Object obj = arrayListF2.get(i24);
            i24++;
            if (c8Var.B.CP.B(c1.B((e81.bf) ((p51.k) obj).CG))) {
                arrayList.add(obj);
            }
        }
        boolean z8 = true;
        if (arrayList.size() <= 1) {
            arrayList = null;
        }
        if (arrayList != null) {
            iterable = arrayList;
        }
        h9.c6 c6VarBS = h9.j.BS(p52.bk.BQ(iterable), mVar);
        h9.c6 c6VarBS2 = h9.j.BS(djVar, mVar);
        if ((((i & 14) ^ 6) <= 4 || !((h9.bf) mVar).L(c8Var)) && (i & 6) != 4) {
            z8 = false;
        }
        h9.bf bfVar = (h9.bf) mVar;
        Object objBV = bfVar.BV();
        Object obj2 = h9.l.B;
        if (z8 || objBV == obj2) {
            objBV = new h29.bl((Object) c8Var, (Object) c6VarBS, (Object) c6VarBS2, (byte) 5);
            bfVar.CQ(objBV);
        }
        p69.k kVar = (p69.k) objBV;
        ArrayList arrayList2 = new ArrayList(p52.b3.B5(iterable, 10));
        Iterator it2 = iterable.iterator();
        while (it2.hasNext()) {
            arrayList2.add((String) ((p51.k) it2.next()).CF);
        }
        i82.ct ctVarD = i82.cw.D(b8Var, arrayList2, kVar, bfVar, (i >> 9) & 14);
        ctVarD.B(false, new l4(c6VarBS, (byte) 8), bfVar, 6);
        q95.bc_ bc_VarC = i82.cw.C(ctVarD, b8Var, c9Var, bfVar, (i >> 6) & 1008);
        boolean zL = bfVar.L(ctVarD) | bfVar.L(bc_VarC);
        Object objBV2 = bfVar.BV();
        if (zL || objBV2 == obj2) {
            objBV2 = new fs(ctVarD, bc_VarC);
            bfVar.CQ(objBV2);
        }
        return (fs) objBV2;
    }

    public static final ArrayList D(List list, c8 c8Var, List list2) {
        ArrayList arrayList = new ArrayList(p52.b3.B5(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(new e81.bb((d21.h) it.next()));
        }
        List<e81.bj> listD = c1.D(list, arrayList);
        ArrayList arrayList2 = new ArrayList(p52.b3.B5(listD, 10));
        for (e81.bj bjVarB : listD) {
            if (p70.q.H(bjVarB.B, "pinned")) {
                bjVarB = e81.bj.B(bjVarB, c8Var.B.CP.P(bjVarB.D, new h39.j((byte) 26)));
            }
            arrayList2.add(bjVarB);
        }
        return arrayList2;
    }
}
