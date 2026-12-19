package e32;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gd implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ k0 CG;

    public /* synthetic */ gd(k0 k0Var, byte b) {
        this.CF = b;
        this.CG = k0Var;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x005f  */
    /* JADX WARN: Code duplicated, block: B:301:? A[RETURN, SYNTHETIC] */
    @Override // p69.b
    public final Object invoke() {
        e37.j jVarPN;
        m7 m7VarW1;
        String string;
        String str;
        byte b = this.CF;
        Object obj = null;
        boolean z = false;
        z = false;
        z = false;
        z = false;
        boolean z8 = false;
        z = false;
        boolean z10 = false;
        z = false;
        z = false;
        boolean z11 = false;
        z = false;
        z = false;
        z = false;
        z = false;
        z = false;
        boolean z12 = false;
        z = false;
        boolean z13 = false;
        z = false;
        z = false;
        z = false;
        boolean z14 = false;
        z = false;
        boolean z15 = false;
        z = false;
        z = false;
        z = false;
        z = false;
        z = false;
        z = false;
        boolean z16 = false;
        z = false;
        z = false;
        z = false;
        boolean z17 = false;
        z = false;
        boolean z18 = false;
        z = false;
        z = false;
        z = false;
        z = false;
        z = false;
        boolean z19 = false;
        z = false;
        z = false;
        z = false;
        z = false;
        z = false;
        boolean z20 = false;
        int i = 0;
        z = false;
        boolean z21 = false;
        z = false;
        k0 k0Var = this.CG;
        switch (b) {
            case 0:
                if ((k0Var.SG() || k0Var.VL() || k0Var.SK() != null) && k0Var.VB() == null) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 1:
                if (k0Var.ZB() && k0Var.Z5()) {
                    z21 = true;
                }
                return Boolean.valueOf(z21);
            case 2:
                g21.k kVar = k0Var.JZ.B;
                k2.C.getClass();
                g21.m mVarP = g21.p.P(kVar, k2.P());
                return Boolean.valueOf(mVarP != null ? mVarP.C.C() : false);
            case 3:
                return (!(k0Var.S5().D2() instanceof r7) || ((Boolean) k0Var.QL.getValue()).booleanValue()) ? (List) k0Var.QJ.getValue() : k0Var.B99(false);
            case 4:
                return k0Var.B99(true);
            case 5:
                r9 r9VarD2 = k0Var.S5().D2();
                return ((r9VarD2 instanceof r7) && k0Var.W6() && k0Var.W1() == null) ? ((r7) r9VarD2).B : p52.b9.CF;
            case 6:
                g3.w wVar = k0Var.N3;
                CharSequence charSequence = wVar.G().CH;
                long j = wVar.G().CJ;
                int i24 = n4.br.D;
                p76.n nVarK = k30.b.K(charSequence, (int) (j & 4294967295L), '/');
                return Boolean.valueOf(nVarK != null ? p79.x.D1(charSequence.subSequence(0, nVarK.CF)) : true);
            case 7:
                List list = (List) k0Var.QK.getValue();
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list) {
                    if (!((r6) obj2).B41()) {
                        arrayList.add(obj2);
                    }
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                int size = arrayList.size();
                while (i < size) {
                    Object obj3 = arrayList.get(i);
                    i++;
                    linkedHashSet.add(((r6) obj3).getName());
                }
                return linkedHashSet;
            case 8:
                List list2 = (List) k0Var.QJ.getValue();
                LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    linkedHashSet2.add(((r4) it.next()).B);
                }
                return p52.bs.B8(linkedHashSet2, k0Var.WC());
            case 9:
                Set<String> set = (Set) k0Var.QN.getValue();
                LinkedHashSet linkedHashSet3 = new LinkedHashSet();
                for (String str2 : set) {
                    p52.b7.BB(linkedHashSet3, p52.v.T(str2, k26.b0.B9(str2, 1)));
                }
                return linkedHashSet3;
            case 10:
                g21.k kVar2 = k0Var.JZ.B;
                d98.gt.C.getClass();
                return Boolean.valueOf(g21.p.N(kVar2, d98.gt.P()));
            case 11:
                if (!k0Var.Z4() && !k0Var.Z8() && ((!k0Var.XF() || k0Var.S5().C3()) && ((!k0Var.XR() || (!k0Var.Z5() && !k0Var.Z3())) && !k0Var.WJ()))) {
                    z20 = true;
                }
                return Boolean.valueOf(z20);
            case 12:
                if (!k0Var.Z4() && !k0Var.Z8() && !k0Var.S5().BH() && ((!k0Var.XR() || (!k0Var.Z5() && !k0Var.Z3())) && !k0Var.WJ())) {
                    z19 = true;
                }
                return Boolean.valueOf(z19);
            case 13:
                if (k0Var.S5().CD() && (k0Var.RN().Z() || !((Boolean) k0Var.RN().T.getValue()).booleanValue())) {
                    z18 = true;
                }
                return Boolean.valueOf(z18);
            case 14:
                if (!k0Var.S5().CT() && k0Var.S5().BT() && (k0Var.RN().Z() || !k0Var.RN().V())) {
                    g21.k kVar3 = k0Var.JZ.B;
                    k2.C.getClass();
                    if (!g21.p.N(kVar3, k2.B3())) {
                        z17 = true;
                    }
                }
                return Boolean.valueOf(z17);
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                if (k0Var.VB() == null && !((Boolean) k0Var.NG.getValue()).booleanValue() && !k0Var.VP() && !k0Var.S5().BS() && k0Var.VS() && ((k0Var.W3() && !k0Var.S5().Q()) || (!k0Var.Z5() && !k0Var.Z3()))) {
                    z16 = true;
                }
                return Boolean.valueOf(z16);
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                if (k0Var.B66(false, k0Var.TX().length() > 0) && !k0Var.TB()) {
                    z15 = true;
                }
                return Boolean.valueOf(z15);
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                if (k0Var.S5().CT() && k0Var.S5().BH() && k0Var.TX().length() > 0 && !k0Var.VQ()) {
                    z14 = true;
                }
                return Boolean.valueOf(z14);
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                if (k0Var.B66(true, k0Var.TX().length() > 0) && !k0Var.TB()) {
                    z13 = true;
                }
                return Boolean.valueOf(z13);
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                pp ppVarVB = k0Var.VB();
                c9 c9VarRN = k0Var.RN();
                if (ppVarVB == null) {
                    return c9VarRN.W();
                }
                List listW = c9VarRN.W();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj4 : listW) {
                    if (!ppVarVB.D.contains(((bn) obj4).B17())) {
                        arrayList2.add(obj4);
                    }
                }
                return arrayList2;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                e37.j jVar = (e37.j) k0Var.KS.getValue();
                if (jVar != null) {
                    e37.j jVar2 = jVar.N != null ? jVar : null;
                    if (jVar2 != null && ((k0Var.TX().length() > 0 || !k0Var.TG().isEmpty()) && (jVarPN = k0.PN(k0Var, k0Var.V6(), 2)) != null && jVarPN.N == null && !d72.rt.BF(jVarPN, jVar2))) {
                        z12 = true;
                    }
                }
                return Boolean.valueOf(z12);
            case 21:
                return new h0(k0Var.XG() ? k0Var.TQ() : null, k0Var.TQ());
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                pp ppVarVB2 = k0Var.VB();
                return Boolean.valueOf(p70.q.H(ppVarVB2 != null ? ppVarVB2.C() : null, pj.CH));
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                return Boolean.valueOf(k0Var.T1());
            case 24:
                return Integer.valueOf(k0Var.RN().B8(k0Var.S0().C));
            case 25:
                return Boolean.valueOf(((Number) k0Var.R5.getValue()).intValue() <= 0);
            case 26:
                if (!k0Var.Z0() && !((Boolean) k0Var.R6.getValue()).booleanValue() && ((m7VarW1 = k0Var.W1()) == null || !m7VarW1.D)) {
                    z11 = true;
                }
                return Boolean.valueOf(z11);
            case 27:
                m7 m7VarW2 = k0Var.W1();
                if (m7VarW2 == null || !m7VarW2.D) {
                    if (((e38.cm) k0Var.RN().B).D3(k0Var.S0().C).B39() != 1) {
                        c9 c9VarRN2 = k0Var.RN();
                        String str3 = k0Var.S0().C;
                        c9VarRN2.getClass();
                        z10 = true;
                    }
                }
                return Boolean.valueOf(z10);
            case 28:
                if (k0Var.RD() && k0Var.RV() && !k0Var.ZD() && !k0Var.XQ()) {
                    z8 = true;
                }
                return Boolean.valueOf(z8);
            default:
                p76.n nVarQ1 = k0Var.Q1();
                if (nVarQ1 == null || (string = p79.x.FJ(k0Var.N3.G().CH.subSequence(nVarQ1.CF + 1, nVarQ1.CG + 1).toString()).toString()) == null) {
                    return null;
                }
                String strB9 = k26.b0.B9(string, 1);
                for (Object obj5 : (Set) k0Var.QN.getValue()) {
                    if (k26.b0.B9((String) obj5, 1).equals(strB9)) {
                        obj = obj5;
                        str = (String) obj;
                        if (str == null) {
                            return string;
                        }
                        return str;
                    }
                }
                str = (String) obj;
                if (str == null) {
                    return string;
                }
                return str;
        }
    }
}
