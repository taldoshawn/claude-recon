package d71;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class r5 {
    public final h9.cj B;
    public final h9.cj C;
    public p69.b D;
    public m1.bh F;
    public m1.bh G;
    public final LinkedHashMap H;
    public final h9.cj J;
    public final h9.cj K;
    public final h9.cd L;
    public final h9.cj M;
    public final k51.fx N;
    public final k1.b2 P;
    public float Q;
    public final j6.w R;

    public r5() {
        Boolean bool = Boolean.FALSE;
        this.B = h9.j.BH(bool);
        this.C = h9.j.BH(bool);
        this.D = new h6((byte) 13);
        this.H = new LinkedHashMap();
        this.J = h9.j.BH(null);
        this.K = h9.j.BH(null);
        this.L = new h9.cd(0.0f);
        this.M = h9.j.BH(new o6.h(0.0f));
        k51.fx fxVar = new k51.fx(14);
        this.N = fxVar;
        k1.b2 b2Var = new k1.b2();
        this.P = b2Var;
        this.R = k51.ft.C(k1.d.H(m1.x.R(j6.s.CF, new qz(this, (byte) 2)), b2Var), fxVar, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Object J(l8.b2 b2Var, p69.g gVar, p69.b bVar, p58.f fVar) {
        Object objH = e0.d2.H(b2Var, new r4(gVar, bVar, null, 0 == true ? 1 : 0), fVar);
        return objH == p59.b.CF ? objH : p51.b2.B;
    }

    public final j6.w B(k3.c1 c1Var, boolean z, h9.m mVar, int i) {
        j6.w wVarC;
        if ((i & 1) != 0) {
            c1Var = null;
        }
        if ((i & 2) != 0) {
            z = false;
        }
        j93.b3 b3Var = j93.b4.B;
        long jF3 = j93.b4.B(mVar).B.F3();
        d3.j jVarC = d3.k.C(D() ? 1.0f : 0.0f, d3.h.B7(100, 0, null, 6), 0.0f, "shareSheetScrim", mVar, 3120, 20);
        h9.j.R((p69.b) g51.r.C(mVar, ((h9.bf) mVar).L(this), new lc(this, (byte) 2)), mVar);
        boolean zF = F();
        j6.s sVar = j6.s.CF;
        if (zF) {
            h9.bf bfVar = (h9.bf) mVar;
            bfVar.CD(461374118);
            boolean zL = bfVar.L(this);
            Object objBV = bfVar.BV();
            if (zL || objBV == h9.l.B) {
                objBV = new r2(this, (byte) 0);
                bfVar.CQ(objBV);
            }
            wVarC = l8.bd.C(sVar, p51.b2.B, (PointerInputEventHandler) objBV);
            bfVar.Z(false);
        } else {
            h9.bf bfVar2 = (h9.bf) mVar;
            bfVar2.CD(461377449);
            bfVar2.Z(false);
            wVarC = sVar;
        }
        h9.bf bfVar3 = (h9.bf) mVar;
        return k0.l.H(m1.x.R(sVar, (p69.g) g51.r.C(mVar, ((h9.bf) mVar).L(this), new qz(this, (byte) 1))).TS(wVarC), (p69.g) g51.r.C(mVar, ((h9.bf) mVar).L(this) | ((h9.bf) mVar).M(z) | ((h9.bf) mVar).L(c1Var) | bfVar3.L(jVarC) | bfVar3.K(jF3), new r0(this, c1Var, z, jF3, jVarC)));
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0038  */
    /* JADX WARN: Code duplicated, block: B:21:0x005a  */
    /* JADX WARN: Code duplicated, block: B:30:0x0087  */
    public final j6.w C(final Object obj, h9.m mVar, int i) {
        boolean z;
        boolean z8;
        j6.w wVarC;
        boolean z10;
        boolean zF = F();
        h9.bf bfVar = (h9.bf) mVar;
        Object objBV = bfVar.BV();
        h9.bs bsVar = h9.l.B;
        if (objBV == bsVar) {
            objBV = new LinkedHashSet();
            bfVar.CQ(objBV);
        }
        Set set = (Set) objBV;
        k1.p pVar = (k1.p) bfVar.Q(m4.cm.J);
        if (!zF) {
            set.clear();
        }
        int i24 = (i & 112) ^ 48;
        if (i24 <= 32 || !bfVar.L(this)) {
            z = (i & 48) == 32;
        }
        final byte b = 0;
        h9.j.J(obj, (p69.g) g51.r.C(bfVar, bfVar.N(obj) | z, new p69.g(this) { // from class: d71.qx
            public final /* synthetic */ r5 CG;

            {
                this.CG = this;
            }

            @Override // p69.g
            public final Object invoke(Object obj2) {
                byte b44 = b;
                Object obj3 = obj;
                r5 r5Var = this.CG;
                switch (b44) {
                    case 0:
                        return new n4(r5Var, obj3, (byte) 1);
                    default:
                        r5Var.H.put(obj3, (m1.bh) obj2);
                        r5Var.H();
                        return p51.b2.B;
                }
            }
        }), bfVar);
        if (i24 <= 32 || !bfVar.L(this)) {
            z8 = (i & 48) == 32;
        }
        final byte b44 = 1;
        p69.g gVar = (p69.g) g51.r.C(bfVar, bfVar.N(obj) | z8, new p69.g(this) { // from class: d71.qx
            public final /* synthetic */ r5 CG;

            {
                this.CG = this;
            }

            @Override // p69.g
            public final Object invoke(Object obj2) {
                byte b410 = b44;
                Object obj3 = obj;
                r5 r5Var = this.CG;
                switch (b410) {
                    case 0:
                        return new n4(r5Var, obj3, (byte) 1);
                    default:
                        r5Var.H.put(obj3, (m1.bh) obj2);
                        r5Var.H();
                        return p51.b2.B;
                }
            }
        });
        j6.w wVarB = j6.s.CF;
        j6.w wVarR = m1.x.R(wVarB, gVar);
        if (zF) {
            bfVar.CD(-312007259);
            if (i24 <= 32 || !bfVar.L(this)) {
                z10 = (i & 48) == 32;
            }
            Object objBV2 = bfVar.BV();
            if (z10 || objBV2 == bsVar) {
                objBV2 = new r2(this, (byte) 1);
                bfVar.CQ(objBV2);
            }
            wVarC = l8.bd.C(wVarB, p51.b2.B, (PointerInputEventHandler) objBV2);
            bfVar.Z(false);
        } else {
            bfVar.CD(-312004827);
            bfVar.Z(false);
            wVarC = wVarB;
        }
        j6.w wVarB2 = k51.ft.B(wVarR.TS(wVarC), this.N, (p69.b) g51.r.C(bfVar, bfVar.M(zF), new d47.dh(b, zF)));
        boolean zM = bfVar.M(zF) | bfVar.N(set);
        boolean z11 = true;
        if ((i24 <= 32 || !bfVar.L(this)) && (i & 48) != 32) {
            z11 = false;
        }
        boolean zN = zM | z11 | bfVar.N(pVar);
        Object objBV3 = bfVar.BV();
        if (zN || objBV3 == bsVar) {
            objBV3 = new r3(zF, set, this, pVar, (byte) 0);
            bfVar.CQ(objBV3);
        }
        j6.w wVarF = l6.j.F(wVarB2, (p69.g) objBV3);
        if (zF) {
            bfVar.CD(-311982540);
            wVarB = n1.x.B(wVarB, (p69.g) g51.r.C(bfVar, false, new d50.v((byte) 19)));
        } else {
            bfVar.CD(-311981627);
        }
        bfVar.Z(false);
        return wVarF.TS(wVarB);
    }

    public final boolean D() {
        return ((Boolean) this.C.getValue()).booleanValue();
    }

    public final boolean F() {
        return ((Boolean) this.B.getValue()).booleanValue();
    }

    public final k2.f G(m1.bh bhVar) {
        m1.bh bhVar2;
        if (bhVar != null) {
            if (!bhVar.H()) {
                bhVar = null;
            }
            if (bhVar != null && (bhVar2 = this.G) != null) {
                if (!bhVar2.H()) {
                    bhVar2 = null;
                }
                if (bhVar2 != null) {
                    return bhVar.BV(bhVar2, false);
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:59:0x0121 A[EDGE_INSN: B:59:0x0121->B:60:0x0122 BREAK  A[LOOP:2: B:37:0x00ad->B:45:0x00df]] */
    public final void H() {
        k2.f fVarBV;
        Integer num;
        if (F() || D() || this.Q != 0.0f) {
            LinkedHashMap linkedHashMap = this.H;
            Iterator it = linkedHashMap.values().iterator();
            while (it.hasNext()) {
                if (!((m1.bh) it.next()).H()) {
                    it.remove();
                }
            }
            this.J.setValue(G(this.F));
            m1.bh bhVar = this.F;
            if (bhVar == null || !bhVar.H()) {
                bhVar = null;
            }
            if (bhVar == null) {
                fVarBV = null;
                break;
            }
            Collection collectionValues = linkedHashMap.values();
            m1.bh bhVar2 = this.G;
            if (bhVar2 == null || !bhVar2.H()) {
                bhVar2 = null;
            }
            ArrayList arrayListCZ = p52.b2.CZ(collectionValues, p52.v.V(bhVar2));
            if (arrayListCZ.size() < 2) {
                fVarBV = null;
                break;
            }
            p78.r rVarBZ = p78.t.BZ(p52.b2.C1(arrayListCZ), new qs((byte) 9));
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            Iterator it2 = rVarBZ.iterator();
            int i = 0;
            while (it2.hasNext()) {
                int i24 = i + 1;
                if (i < 0) {
                    p52.v.B3();
                    throw null;
                }
                linkedHashMap2.put((m1.bh) it2.next(), Integer.valueOf(i));
                i = i24;
            }
            Iterator it3 = p52.b2.BT(arrayListCZ, 1).iterator();
            int iMax = 0;
            while (true) {
                if (it3.hasNext()) {
                    Iterator it4 = p78.t.BZ((m1.bh) it3.next(), new qs((byte) 10)).iterator();
                    do {
                        num = null;
                        if (!it4.hasNext()) {
                            break;
                        } else {
                            num = (Integer) linkedHashMap2.get((m1.bh) it4.next());
                        }
                    } while (num == null);
                    if (num == null) {
                        fVarBV = null;
                        break;
                    }
                    iMax = Math.max(iMax, num.intValue());
                } else {
                    p78.r rVarBZ2 = p78.t.BZ(p52.b2.C1(arrayListCZ), new qs((byte) 8));
                    if (iMax < 0) {
                        p99.d.G(iMax, 46, "Sequence doesn't contain element at index ");
                        return;
                    }
                    Iterator it5 = rVarBZ2.iterator();
                    int i39 = 0;
                    while (true) {
                        if (!it5.hasNext()) {
                            p99.d.G(iMax, 46, "Sequence doesn't contain element at index ");
                            return;
                        }
                        Object next = it5.next();
                        int i100 = i39 + 1;
                        if (iMax == i39) {
                            fVarBV = bhVar.BV((m1.bh) next, false);
                            break;
                        }
                        i39 = i100;
                    }
                }
            }
            this.K.setValue(fVarBV);
            float fFloatValue = 0.0f;
            if (bhVar != null) {
                Iterator it6 = linkedHashMap.values().iterator();
                Float fValueOf = null;
                if (it6.hasNext()) {
                    float fMax = bhVar.BV((m1.bh) it6.next(), false).F;
                    while (it6.hasNext()) {
                        fMax = Math.max(fMax, bhVar.BV((m1.bh) it6.next(), false).F);
                    }
                    fValueOf = Float.valueOf(fMax);
                }
                if (fValueOf != null) {
                    fFloatValue = fValueOf.floatValue();
                }
            }
            this.L.F(fFloatValue);
        }
    }
}
