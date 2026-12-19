package e32;

import d98.bb8;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ls implements p69.g {
    public final /* synthetic */ byte CF = 2;
    public final /* synthetic */ Object CG;
    public final /* synthetic */ int CH;
    public final /* synthetic */ int CJ;
    public final /* synthetic */ Object CK;
    public final /* synthetic */ Object CL;
    public final /* synthetic */ Object CM;
    public final /* synthetic */ Object CN;

    public /* synthetic */ ls(int i, m1.d2 d2Var, m1.d2 d2Var2, int i24, h9.c6 c6Var, e52.h3 h3Var, h9.c6 c6Var2) {
        this.CH = i;
        this.CK = d2Var;
        this.CL = d2Var2;
        this.CJ = i24;
        this.CM = c6Var;
        this.CN = h3Var;
        this.CG = c6Var2;
    }

    /* JADX WARN: Code duplicated, block: B:124:0x0241 A[Catch: all -> 0x0222, TryCatch #1 {all -> 0x0222, blocks: (B:104:0x0212, B:106:0x021a, B:111:0x0225, B:113:0x022d, B:124:0x0241, B:127:0x024f, B:131:0x025b, B:135:0x0263, B:137:0x0268, B:138:0x026c, B:139:0x026f, B:142:0x027e, B:146:0x0286, B:148:0x028e, B:150:0x0294, B:151:0x0299, B:152:0x029c, B:156:0x02a6, B:162:0x02b3, B:165:0x02b9, B:167:0x02bd, B:169:0x02c5, B:171:0x02cb, B:172:0x02ce, B:177:0x02dd, B:179:0x02e3, B:180:0x02e7, B:182:0x02ee, B:183:0x02f0, B:187:0x02fb, B:189:0x0303, B:190:0x0305, B:191:0x030a, B:194:0x0314, B:158:0x02aa, B:160:0x02ae), top: B:446:0x0212 }] */
    /* JADX WARN: Code duplicated, block: B:164:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:209:0x0342  */
    /* JADX WARN: Code duplicated, block: B:242:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:297:0x04e5  */
    /* JADX WARN: Code duplicated, block: B:319:0x053e  */
    /* JADX WARN: Code duplicated, block: B:375:0x067e  */
    /* JADX WARN: Code duplicated, block: B:381:0x068e  */
    /* JADX WARN: Code duplicated, block: B:383:0x0695  */
    /* JADX WARN: Code duplicated, block: B:64:0x0176  */
    /* JADX WARN: Code duplicated, block: B:70:0x0198  */
    /* JADX WARN: Instruction removed from duplicated block: B:381:0x068e, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0, types: [p52.b9] */
    /* JADX WARN: Type inference failed for: r17v1, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r17v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v43, types: [java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r8v0, types: [e52.bz, java.lang.Object] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p69.g
    public final Object invoke(Object obj) {
        boolean z;
        e52.t tVar;
        j4.l lVarB;
        p69.g gVarG;
        j4.l lVarC;
        e52.bt btVar;
        int i;
        int i24;
        float fFloatValue;
        k2.f fVar;
        k2.f fVar2;
        e52.t tVar2;
        e52.t tVar3;
        e52.t tVar4;
        e52.bn bnVar;
        e52.bt btVar2;
        Float fT;
        e52.gs gsVar;
        byte b = this.CF;
        int i39 = this.CJ;
        p51.b2 b2Var = p51.b2.B;
        Object obj2 = this.CG;
        Object obj3 = this.CN;
        Object obj4 = this.CM;
        Object obj5 = this.CL;
        Object obj6 = this.CK;
        int i100 = this.CH;
        byte b44 = 0;
        boolean z8 = true;
        switch (b) {
            case 0:
                p70.b5 b5Var = (p70.b5) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                m1.d1 d1Var = (m1.d1) obj;
                ArrayList arrayListCZ = p52.b2.CZ(p52.b2.CZ((List) obj6, (List) obj5), (List) obj4);
                int size = arrayListCZ.size();
                int i101 = 0;
                int i102 = 0;
                while (i101 < size) {
                    Object obj7 = arrayListCZ.get(i101);
                    i101++;
                    m1.d2 d2Var = (m1.d2) obj7;
                    d1Var.Q(d2Var, 0, i102, 0.0f);
                    i102 += d2Var.CG;
                }
                int i103 = (b5Var.CF - i100) + i39;
                int size2 = arrayList.size();
                int i104 = 0;
                while (i104 < size2) {
                    Object obj8 = arrayList.get(i104);
                    i104++;
                    m1.d2 d2Var2 = (m1.d2) obj8;
                    d1Var.Q(d2Var2, 0, i103, 0.0f);
                    i103 += d2Var2.CG;
                }
                return b2Var;
            case 1:
                e52.b2 b2Var2 = (e52.b2) obj5;
                List list = b2Var2.B;
                ?? r10 = b2Var2.C;
                m1.d2[] d2VarArr = (m1.d2[]) obj4;
                ArrayList arrayList2 = (ArrayList) obj2;
                int[] iArr = (int[]) obj3;
                m1.d1 d1Var2 = (m1.d1) obj;
                if (!((m1.cc) obj6).BP()) {
                    e52.v vVar = b2Var2.H;
                    HashMap map = r10.KG;
                    h9.cf cfVar = r10.KD;
                    h9.cj cjVar = r10.KF;
                    h9.cj cjVar2 = r10.JX;
                    p90.b8 b8Var = r10.CF;
                    boolean z10 = r10.CG;
                    HashMap map2 = r10.K0;
                    HashMap map3 = r10.JZ;
                    j4.l lVarB2 = j4.k.B();
                    p69.g gVarG2 = lVarB2 != null ? lVarB2.G() : null;
                    j4.l lVarC2 = j4.k.C(lVarB2);
                    try {
                        List list2 = (List) cjVar2.getValue();
                        j4.k.F(lVarB2, lVarC2, gVarG2);
                        if (vVar == null) {
                            z8 = false;
                        } else {
                            e52.bt btVar3 = (e52.bt) p52.b2.C3(arrayList2);
                            if (btVar3 != null) {
                                e52.bt btVar4 = (e52.bt) p52.b2.CC(arrayList2);
                                e52.gs gsVar2 = r10.K4;
                                if (gsVar2 == null && r10.K5 == null) {
                                    if (!btVar3.B38() && !btVar4.B39()) {
                                        z8 = false;
                                    }
                                } else if (!btVar3.L && ((gsVar2 == null || !gsVar2.K) && (((gsVar = r10.K5) == null || !gsVar.K) && vVar.C == r10.K6))) {
                                    if (btVar3.B38()) {
                                        e52.t tVar5 = vVar.B;
                                        if ((tVar5 != null ? (e52.gs) tVar5.C.getValue() : null) == r10.K4) {
                                            if (arrayList2.size() == list2.size() && e52.bz.R(btVar3, (e52.bt) p52.b2.C1(list2)) && e52.bz.R(btVar4, (e52.bt) p52.b2.CC(list2))) {
                                                z8 = false;
                                            }
                                        }
                                    } else if (arrayList2.size() == list2.size()) {
                                        z8 = false;
                                    }
                                }
                            }
                        }
                        ?? arrayList3 = p52.b9.CF;
                        ?? r7 = arrayList3;
                        if (z8) {
                            j4.l lVarB3 = j4.k.B();
                            p69.g gVarG3 = lVarB3 != null ? lVarB3.G() : null;
                            j4.l lVarC3 = j4.k.C(lVarB3);
                            try {
                                ArrayList arrayList4 = new ArrayList(p52.b3.B5(list2, 10));
                                Iterator it = list2.iterator();
                                while (it.hasNext()) {
                                    arrayList4.add(Float.valueOf(r10.H((e52.bt) it.next())));
                                }
                                j4.k.F(lVarB3, lVarC3, gVarG3);
                                r7 = arrayList4;
                            } catch (Throwable th) {
                                j4.k.F(lVarB3, lVarC3, gVarG3);
                                throw th;
                            }
                        }
                        int i105 = r10.K3;
                        boolean z11 = false;
                        if (i100 != i105 && i105 != -1) {
                            z11 = true;
                        }
                        if (z8) {
                            boolean z12 = false;
                            if (b8Var != null && !z11) {
                                z12 = true;
                            }
                            e52.t tVar6 = vVar.B;
                            e52.gs gsVar3 = tVar6 != null ? (e52.gs) tVar6.C.getValue() : null;
                            j4.l lVarB4 = j4.k.B();
                            p69.g gVarG4 = lVarB4 != null ? lVarB4.G() : null;
                            j4.l lVarC4 = j4.k.C(lVarB4);
                            try {
                                e52.bt btVar5 = (e52.bt) p52.b2.C3(arrayList2);
                                if (btVar5 == null || !btVar5.B38()) {
                                    btVar5 = null;
                                }
                                e52.bt btVar6 = (e52.bt) p52.b2.CF(arrayList2);
                                if (btVar6 == null || !btVar6.B39()) {
                                    btVar6 = null;
                                }
                                e52.gs gsVar4 = gsVar3;
                                if (btVar5 == null) {
                                    gsVar4 = null;
                                }
                                e52.gs gsVar5 = null;
                                if (btVar6 != null) {
                                    if (btVar6 == btVar5) {
                                        gsVar5 = gsVar4;
                                        if (gsVar4 == null) {
                                            gsVar5 = (e52.gs) vVar.C.B.getValue();
                                        }
                                    } else {
                                        gsVar5 = (e52.gs) vVar.C.B.getValue();
                                    }
                                }
                                if (gsVar5 != null && gsVar5 != gsVar4 && gsVar5.C.isEmpty()) {
                                    Float fT2 = btVar6 != null ? e52.bz.T(r7, list2, btVar6) : null;
                                    gsVar5.H = fT2 != null;
                                    gsVar5.F(fT2 != null ? fT2.floatValue() : 0.0f);
                                }
                                e52.gs[] gsVarArr = {r10.K4, r10.K5};
                                for (int i106 = 0; i106 < 2; i106++) {
                                    e52.gs gsVar6 = gsVarArr[i106];
                                    if (gsVar6 != gsVar4 && gsVar6 != gsVar5 && gsVar6 != null) {
                                        ?? r2 = gsVar6.C;
                                        if (r2.remove(r10) != null && !r2.isEmpty()) {
                                            gsVar6.C(0.0f, z12);
                                        }
                                    }
                                }
                                boolean z13 = gsVar4 != r10.K4;
                                if ((z13 || gsVar5 != r10.K5) && (bnVar = r10.K7) != null) {
                                    m3.d.L(bnVar);
                                }
                                if (btVar5 != null) {
                                    btVar2 = btVar5;
                                    if (!btVar5.L) {
                                        btVar2 = null;
                                    }
                                } else {
                                    btVar2 = null;
                                }
                                e52.t tVar7 = vVar.B;
                                if (tVar7 != null && !p70.q.H(tVar7.D, btVar2)) {
                                    vVar.B.D = btVar2;
                                    if (gsVar3 != null) {
                                        gsVar3.B();
                                    }
                                }
                                r10.K6 = vVar.C;
                                r10.K4 = gsVar4;
                                r10.K5 = gsVar5;
                                if (btVar5 != null && gsVar4 != null) {
                                    float fFloatValue2 = 0.0f;
                                    if (z13 && (fT = e52.bz.T(r7, list2, btVar5)) != null) {
                                        fFloatValue2 = fT.floatValue();
                                    }
                                    gsVar4.C.put(r10, btVar5);
                                    if (!z12) {
                                        fFloatValue2 = btVar5.F;
                                    }
                                    gsVar4.C(fFloatValue2, z12);
                                }
                                if (btVar6 != null && gsVar5 != gsVar4 && gsVar5 != null) {
                                    gsVar5.C.put(r10, btVar6);
                                    gsVar5.C(z12 ? 0.0f : btVar6.F, z12);
                                }
                                e52.t tVar8 = vVar.C;
                                if (arrayList2.isEmpty()) {
                                    gsVar5 = gsVar3;
                                }
                                tVar8.C.setValue(gsVar5);
                                j4.k.F(lVarB4, lVarC4, gVarG4);
                            } catch (Throwable th2) {
                                j4.k.F(lVarB4, lVarC4, gVarG4);
                                throw th2;
                            }
                        }
                        if (b8Var != null) {
                            if (z10 || r10.K3 != -1) {
                                z = true;
                            } else {
                                z = false;
                                if (vVar != null && (tVar4 = vVar.B) != null && tVar4.F) {
                                    z = true;
                                }
                            }
                            r10.KB = z;
                            if (vVar != null && (tVar3 = vVar.B) != null) {
                                tVar3.F = false;
                            }
                            if (iArr.length > list.size()) {
                                if (vVar != null && (tVar2 = vVar.C) != null) {
                                    tVar2.F = true;
                                }
                            } else if (list.size() != r10.K1.size() && vVar != null && (tVar = vVar.C) != null) {
                                tVar.F = false;
                            }
                            b59.bl blVar = r10.CJ;
                            if (blVar != null && z10 && r10.K3 == -1) {
                                r10.KH = (e52.bz) blVar.CG;
                                blVar.CG = r10;
                                p90.b9.B5(b8Var.CG()).BM(new e52.bv(r10, (byte) 1));
                            }
                            e52.bz bzVar = r10.KH;
                            if (bzVar != null) {
                                j4.l lVarB5 = j4.k.B();
                                p69.g gVarG5 = lVarB5 != null ? lVarB5.G() : null;
                                j4.l lVarC5 = j4.k.C(lVarB5);
                                try {
                                    float fJ = bzVar.J();
                                    j4.k.F(lVarB5, lVarC5, gVarG5);
                                    if (fJ == 0.0f) {
                                        bzVar = null;
                                    }
                                } catch (Throwable th3) {
                                    j4.k.F(lVarB5, lVarC5, gVarG5);
                                    throw th3;
                                }
                            } else {
                                bzVar = null;
                            }
                            r10.KH = bzVar;
                            if (z11) {
                                if (map3.isEmpty()) {
                                    lVarB = j4.k.B();
                                    if (lVarB != null) {
                                    }
                                    lVarC = j4.k.C(lVarB);
                                    cfVar.P(cfVar.N() + 1);
                                    j4.k.F(lVarB, lVarC, gVarG);
                                } else {
                                    lVarB = j4.k.B();
                                    if (lVarB != null) {
                                    }
                                    lVarC = j4.k.C(lVarB);
                                    cfVar.P(cfVar.N() + 1);
                                    j4.k.F(lVarB, lVarC, gVarG);
                                }
                                p90.b9.S(b8Var.CG());
                                map3.clear();
                                map2.clear();
                                map.clear();
                                r10.K9 = false;
                            } else {
                                e50.z zVar = r10.CM;
                                j4.l lVarB6 = j4.k.B();
                                p69.g gVarG6 = lVarB6 != null ? lVarB6.G() : null;
                                j4.l lVarC6 = j4.k.C(lVarB6);
                                try {
                                    Object objInvoke = zVar.invoke();
                                    j4.k.F(lVarB6, lVarC6, gVarG6);
                                    if (((Boolean) objInvoke).booleanValue()) {
                                        e52.bt btVar7 = (e52.bt) p52.b2.CF(arrayList2);
                                        float f = 0.0f;
                                        if (btVar7 != null && (fVar2 = btVar7.D) != null) {
                                            f = fVar2.F;
                                        }
                                        e52.bt btVar8 = (e52.bt) p52.b2.CF(list2);
                                        float f22 = 0.0f;
                                        if (btVar8 != null && (fVar = btVar8.D) != null) {
                                            f22 = fVar.F;
                                        }
                                        float fMax = Math.max(0.0f, f - f22);
                                        j4.l lVarB7 = j4.k.B();
                                        p69.g gVarG7 = lVarB7 != null ? lVarB7.G() : null;
                                        j4.l lVarC7 = j4.k.C(lVarB7);
                                        try {
                                            m1.bh bhVar = r10.CN;
                                            float fB = Float.POSITIVE_INFINITY;
                                            if (bhVar != null) {
                                                if (!bhVar.H()) {
                                                    bhVar = null;
                                                }
                                                if (bhVar != null) {
                                                    float fB2 = (int) (r10.CL.B() & 4294967295L);
                                                    d3.dc dcVar = e52.g8.B;
                                                    fB = (fB2 + (d1Var2.B() * 150.0f)) - Float.intBitsToFloat((int) (bhVar.B5(0L) & 4294967295L));
                                                }
                                            }
                                            float f59 = fB + fMax;
                                            List list3 = (List) cjVar.getValue();
                                            int size3 = list3.size();
                                            int iCeil = 0;
                                            for (int i107 = 0; i107 < size3; i107++) {
                                                iCeil += (int) Math.ceil(r10.N((e52.bt) ((p51.k) list3.get(i107)).CF));
                                            }
                                            float f83 = f59 + iCeil;
                                            j4.k.F(lVarB7, lVarC7, gVarG7);
                                            Collection collectionValues = map2.values();
                                            collectionValues.getClass();
                                            Iterator it2 = collectionValues.iterator();
                                            while (it2.hasNext()) {
                                                if (((p90.c7) ((p51.k) it2.next()).CG).S()) {
                                                    it2.remove();
                                                }
                                            }
                                            int iMin = Math.min(r10.K1.size(), list.size());
                                            boolean z14 = false;
                                            for (int i108 = 0; i108 < iMin; i108++) {
                                                if (!z14 && ((e52.q) r10.K1.get(i108)).K1 == ((e52.q) list.get(i108)).K1) {
                                                    z14 = ((e52.q) r10.K1.get(i108)).JX != ((e52.q) list.get(i108)).JX;
                                                }
                                                if (z14 && (i = r10.K2[i108]) != (i24 = iArr[i108]) && Math.min(i, i24) < f83) {
                                                    int i109 = r10.K2[i108] - iArr[i108];
                                                    p51.k kVar = (p51.k) map2.get(Integer.valueOf(i108));
                                                    if (kVar != null) {
                                                        ((p90.c7) kVar.CG).J(null);
                                                    } else {
                                                        kVar = null;
                                                    }
                                                    j4.l lVarB8 = j4.k.B();
                                                    p69.g gVarG8 = lVarB8 != null ? lVarB8.G() : null;
                                                    j4.l lVarC8 = j4.k.C(lVarB8);
                                                    if (kVar != null) {
                                                        try {
                                                            d3.g gVar = (d3.g) kVar.CF;
                                                            if (gVar != null) {
                                                                fFloatValue = ((Number) gVar.G()).floatValue();
                                                            } else {
                                                                fFloatValue = 0.0f;
                                                            }
                                                        } catch (Throwable th4) {
                                                            j4.k.F(lVarB8, lVarC8, gVarG8);
                                                            throw th4;
                                                        }
                                                    } else {
                                                        fFloatValue = 0.0f;
                                                    }
                                                    j4.k.F(lVarB8, lVarC8, gVarG8);
                                                    d3.g gVarB = d3.h.B(i109 + fFloatValue);
                                                    map2.put(Integer.valueOf(i108), new p51.k(gVarB, p90.b9.BF(b8Var, null, 0, new e29.c9(gVarB, (byte) 2), 3)));
                                                    break;
                                                }
                                            }
                                            boolean zEquals = list.equals(r10.K1);
                                            boolean z15 = !zEquals;
                                            j4.l lVarB9 = j4.k.B();
                                            p69.g gVarG9 = lVarB9 != null ? lVarB9.G() : null;
                                            j4.l lVarC9 = j4.k.C(lVarB9);
                                            try {
                                                int size4 = arrayList2.size();
                                                for (int i110 = 0; i110 < size4; i110++) {
                                                    e52.bt btVar9 = (e52.bt) arrayList2.get(i110);
                                                    e52.bt btVar10 = (e52.bt) p52.b2.C4(list2, i110);
                                                    e52.bs bsVar = (e52.bs) map3.get(Integer.valueOf(btVar9.B));
                                                    if (bsVar != null && r10.L(btVar9) != null) {
                                                        bsVar.N = r10.L(btVar9);
                                                    }
                                                    if (btVar9.equals(btVar10)) {
                                                        e52.bs bsVar2 = (e52.bs) map3.get(Integer.valueOf(btVar9.B));
                                                        if (bsVar2 != null && bsVar2.C(btVar9)) {
                                                            map3.remove(Integer.valueOf(btVar9.B));
                                                        }
                                                    } else if (r10.B(d1Var2, btVar10, btVar9) >= f83) {
                                                        e52.bs bsVar3 = (e52.bs) map3.remove(Integer.valueOf(btVar9.B));
                                                        if (bsVar3 != null) {
                                                            p90.b9.BF(b8Var, null, 0, new e52.bw(bsVar3, (byte) 3), 3);
                                                        }
                                                    } else {
                                                        r10.D(d1Var2, b8Var, btVar9, list2, arrayList2, z15, r7);
                                                    }
                                                }
                                                j4.k.F(lVarB9, lVarC9, gVarG9);
                                                if (list2.isEmpty() && (btVar = (e52.bt) p52.b2.C3(arrayList2)) != null && (!btVar.C || (r10.CH != null && r10.K4 != null))) {
                                                    r10.K9 = true;
                                                    p90.b9.BF(b8Var, null, 0, new bb8((Object) r10, (byte) 20), 3);
                                                }
                                                if (!zEquals || arrayList2.size() != list2.size()) {
                                                    Set setKeySet = map3.keySet();
                                                    HashSet hashSet = new HashSet();
                                                    int size5 = arrayList2.size();
                                                    int i111 = 0;
                                                    while (i111 < size5) {
                                                        Object obj9 = arrayList2.get(i111);
                                                        i111++;
                                                        hashSet.add(Integer.valueOf(((e52.bt) obj9).B));
                                                    }
                                                    setKeySet.retainAll(hashSet);
                                                }
                                            } catch (Throwable th5) {
                                                j4.k.F(lVarB9, lVarC9, gVarG9);
                                                throw th5;
                                            }
                                        } catch (Throwable th6) {
                                            j4.k.F(lVarB7, lVarC7, gVarG7);
                                            throw th6;
                                        }
                                    } else {
                                        if (map3.isEmpty() || !map2.isEmpty() || r10.K9) {
                                            lVarB = j4.k.B();
                                            gVarG = lVarB != null ? lVarB.G() : null;
                                            lVarC = j4.k.C(lVarB);
                                            try {
                                                cfVar.P(cfVar.N() + 1);
                                                j4.k.F(lVarB, lVarC, gVarG);
                                            } catch (Throwable th7) {
                                                j4.k.F(lVarB, lVarC, gVarG);
                                                throw th7;
                                            }
                                        }
                                        p90.b9.S(b8Var.CG());
                                        map3.clear();
                                        map2.clear();
                                        map.clear();
                                        r10.K9 = false;
                                    }
                                } catch (Throwable th8) {
                                    j4.k.F(lVarB6, lVarC6, gVarG6);
                                    throw th8;
                                }
                            }
                            j4.l lVarB10 = j4.k.B();
                            p69.g gVarG10 = lVarB10 != null ? lVarB10.G() : null;
                            j4.l lVarC10 = j4.k.C(lVarB10);
                            try {
                                Iterator it3 = arrayList2.iterator();
                                if (it3.hasNext()) {
                                    arrayList3 = new ArrayList();
                                    Object next = it3.next();
                                    while (it3.hasNext()) {
                                        Object next2 = it3.next();
                                        e52.bt btVar11 = (e52.bt) next;
                                        p51.k kVar2 = new p51.k(btVar11, Integer.valueOf(((e52.bt) next2).B));
                                        if (r10.N(btVar11) <= 0.0f) {
                                            kVar2 = null;
                                        }
                                        arrayList3.add(kVar2);
                                        next = next2;
                                    }
                                }
                                List listBX = p52.b2.BX(arrayList3);
                                j4.k.F(lVarB10, lVarC10, gVarG10);
                                cjVar.setValue(listBX);
                                if (!list.equals(r10.K1) || !Arrays.equals(iArr, r10.K2)) {
                                    map.clear();
                                }
                                r10.K1 = list;
                                r10.K2 = iArr;
                                r10.K3 = i100;
                            } catch (Throwable th9) {
                                j4.k.F(lVarB10, lVarC10, gVarG10);
                                throw th9;
                            }
                        }
                        cjVar2.setValue(arrayList2);
                    } catch (Throwable th10) {
                        j4.k.F(lVarB2, lVarC2, gVarG2);
                        throw th10;
                    }
                }
                int iBX = d1Var2.BX(d98.h4.B);
                int length = d2VarArr.length;
                int i112 = 0;
                int i113 = 0;
                while (i113 < length) {
                    m1.d2 d2Var3 = d2VarArr[i113];
                    int i114 = i112 + 1;
                    int i115 = 0;
                    if (d2Var3 != null && d72.ns.BS(((e52.q) list.get(i112)).JX)) {
                        i115 = i39;
                    }
                    int i116 = i115 + iBX;
                    if (r10.CF != null) {
                        if (d2Var3 != null) {
                            int i117 = iArr[i112];
                            HashMap map4 = r10.KG;
                            Integer numValueOf = Integer.valueOf(i112);
                            Object gqVar = map4.get(numValueOf);
                            if (gqVar == null) {
                                gqVar = new d68.gq((Object) r10, i112, (byte) 5);
                                map4.put(numValueOf, gqVar);
                            }
                            m1.d1.Z(d1Var2, d2Var3, i116, i117, (p69.g) gqVar, 4);
                        }
                    } else if (d2Var3 != null) {
                        d1Var2.Q(d2Var3, i116, iArr[i112], 0.0f);
                    }
                    i113++;
                    i112 = i114;
                }
                return b2Var;
            case 2:
                m1.d2 d2Var4 = (m1.d2) obj6;
                m1.d2 d2Var5 = (m1.d2) obj5;
                h9.c6 c6Var = (h9.c6) obj4;
                e52.h3 h3Var = (e52.h3) obj3;
                h9.c6 c6Var2 = (h9.c6) obj2;
                m1.d1 d1Var3 = (m1.d1) obj;
                boolean z16 = i100 < d2Var4.CG;
                d2.cc ccVar = e52.cx.B;
                c6Var.setValue(Boolean.valueOf(z16));
                m1.d1.Z(d1Var3, d2Var4, 0, 0, new e52.cr(h3Var, c6Var2, b44), 4);
                d1Var3.Q(d2Var5, -i39, i100, 0.0f);
                return b2Var;
            case 3:
                int[] iArr2 = (int[]) obj4;
                ArrayList arrayList5 = (ArrayList) obj2;
                m1.cc ccVar2 = (m1.cc) obj3;
                m1.d1 d1Var4 = (m1.d1) obj;
                d1Var4.K((m1.d2) obj5, 0, 0, 0.0f);
                int i118 = 0;
                for (Object obj10 : (List) obj6) {
                    int i119 = i118 + 1;
                    if (i118 < 0) {
                        p52.v.B3();
                        throw null;
                    }
                    int iIntValue = ((Number) obj10).intValue();
                    if (iArr2[iIntValue] != -1) {
                        d1Var4.K((m1.d2) arrayList5.get(i118), j84.kl.W(iArr2[iIntValue], ((m1.d2) arrayList5.get(i118)).CF, i100, ccVar2.getLayoutDirection() == o6.r.CG), d1Var4.BX(j84.ll.Q) + i39, 0.0f);
                    }
                    i118 = i119;
                }
                return b2Var;
            default:
                e6.b1.G((e6.b1) obj, i100, null, new i9.d(1508968869, new e71.bs((p69.k) obj6, this.CJ, (j6.w) obj5, (p69.g) obj4, (p90.b8) obj3, (e6.b8) obj2), true), 6);
                return b2Var;
        }
    }

    public /* synthetic */ ls(int i, p69.k kVar, int i24, j6.w wVar, p69.g gVar, p90.b8 b8Var, e6.b8 b8Var2) {
        this.CH = i;
        this.CK = kVar;
        this.CJ = i24;
        this.CL = wVar;
        this.CM = gVar;
        this.CN = b8Var;
        this.CG = b8Var2;
    }

    public /* synthetic */ ls(List list, List list2, List list3, p70.b5 b5Var, int i, int i24, ArrayList arrayList) {
        this.CK = list;
        this.CL = list2;
        this.CM = list3;
        this.CN = b5Var;
        this.CH = i;
        this.CJ = i24;
        this.CG = arrayList;
    }

    public /* synthetic */ ls(m1.cc ccVar, e52.b2 b2Var, m1.d2[] d2VarArr, ArrayList arrayList, int[] iArr, int i, int i24) {
        this.CK = ccVar;
        this.CL = b2Var;
        this.CM = d2VarArr;
        this.CG = arrayList;
        this.CN = iArr;
        this.CH = i;
        this.CJ = i24;
    }

    public /* synthetic */ ls(m1.d2 d2Var, List list, int[] iArr, ArrayList arrayList, int i, m1.cc ccVar, int i24) {
        this.CL = d2Var;
        this.CK = list;
        this.CM = iArr;
        this.CG = arrayList;
        this.CH = i;
        this.CN = ccVar;
        this.CJ = i24;
    }
}
