package j82;

import d09.h7;
import d09.lw;
import f16.bk2;
import j78.hx;
import j78.j9;
import j78.js;
import j78.k3;
import j78.k8;
import j78.ll;
import j78.m3;
import j81.nh;
import j83.gz;
import j83.h3;
import j83.h8;
import j83.h9;
import j83.hl;
import j83.hm;
import j83.jm;
import j83.k9;
import j83.nw;
import j83.sd;
import j83.x6;
import j83.xd;
import j84.b32;
import j84.b33;
import j84.hd;
import j84.jp;
import j84.lm;
import j84.mk;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class d7 implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;
    public final /* synthetic */ Object CH;

    public /* synthetic */ d7(c3 c3Var, fh fhVar) {
        this.CF = (byte) 1;
        this.CH = c3Var;
        this.CG = fhVar;
    }

    /* JADX WARN: Code duplicated, block: B:128:0x027b  */
    /* JADX WARN: Code duplicated, block: B:180:0x0383  */
    /* JADX WARN: Code duplicated, block: B:76:0x019f  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p69.g
    public final Object invoke(Object obj) {
        boolean z;
        j81.g7 g7VarCB;
        String str;
        boolean z8;
        lw lwVarC;
        boolean z10;
        Object next;
        d09.ct ctVar;
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        Object obj2 = this.CH;
        Object obj3 = this.CG;
        byte b44 = 3;
        String str2 = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        int i = 0;
        byte b56 = 14;
        byte b78 = 10;
        switch (b) {
            case 0:
                fh fhVar = (fh) obj3;
                if (fhVar.BD == ((i02.dl) obj2)) {
                    fhVar.BD = null;
                    fhVar.BC();
                }
                return b2Var;
            case 1:
                ((c3) obj2).C(((fh) obj3).N.B().D7(c3.F), new j9(b78));
                return b2Var;
            case 2:
                fh fhVar2 = (fh) obj3;
                p69.b bVar = (p69.b) obj2;
                fhVar2.BK++;
                i02.dl dlVar = fhVar2.BD;
                if (dlVar != null) {
                    fhVar2.BD = null;
                    ((p90.cx) dlVar.CF).J(null);
                    if (p80.j.J(((p80.t) dlVar.CG).B(), fh.BX) >= 0) {
                        fhVar2.BC();
                    }
                }
                return new i63.g(fhVar2, bVar, b56);
            case 3:
                d2 d2Var = (d2) obj3;
                l58.n nVarD = ((l01.bd) obj2).B.D();
                if (d2Var.CM != nVarD) {
                    nVarD.D("ProviderScreensInAnActivity", new q13.g(q13.c5.B, (byte) 0), new ll(d2Var, (byte) 7));
                    d2Var.CM = nVarD;
                }
                return new fn();
            case 4:
                return new d45.c9((b00.w) obj, p90.b9.BF((p90.b8) obj3, null, 0, new h50.cv(obj2, (byte) 13), 3), (byte) 4);
            case 5:
                j83.dh dhVar = (j83.dh) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                hm hmVar = (hm) obj;
                if (!(hmVar instanceof h8)) {
                    dhVar.getClass();
                    return null;
                }
                h8 h8Var = (h8) hmVar;
                if (dhVar.K.contains(h8Var.CB().getKey()) && dhVar.S.contains(h8Var.CB().getKey()) && dhVar.F(hmVar, arrayList)) {
                    return hmVar;
                }
                return null;
            case 6:
                String str3 = (String) obj2;
                j83.dh dhVar2 = (j83.dh) obj;
                String str4 = ((j81.fp) obj3).B;
                List list = dhVar2.B;
                Set set = dhVar2.F;
                HashSet hashSet = dhVar2.S;
                if (hashSet.contains(str4)) {
                    return dhVar2;
                }
                Iterator it = list.iterator();
                int i24 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i24 = -1;
                    } else if (!p70.q.H(((hm) it.next()).CB().getKey(), str4)) {
                        i24++;
                    }
                }
                Object objC4 = p52.b2.C4(list, i24);
                if (!(objC4 instanceof h3)) {
                    objC4 = null;
                }
                h3 h3Var = (h3) objC4;
                if (h3Var == null) {
                    return dhVar2;
                }
                if (h3Var.D) {
                    z = true;
                } else {
                    z = false;
                    if (h3Var.B.M && !str3.equals(h3Var.C)) {
                        z = true;
                    }
                }
                h3 h3VarB38 = h3.B38(h3Var, null, str3, z, 1);
                boolean zEquals = h3VarB38.equals(h3Var);
                Set setB9 = dhVar2.K;
                if (!zEquals) {
                    setB9 = p52.bs.B9(setB9, str4);
                }
                LinkedHashSet linkedHashSetB8 = p52.bs.B8(p52.bs.B6(setB9, dhVar2.L), dhVar2.M);
                ArrayList arrayList2 = new ArrayList(list);
                arrayList2.set(i24, h3VarB38);
                ArrayList arrayList3 = dhVar2.R;
                ArrayList arrayList4 = new ArrayList();
                int size = arrayList3.size();
                int i39 = 0;
                while (i39 < size) {
                    Object obj4 = arrayList3.get(i39);
                    i39++;
                    if (!hashSet.contains(((hm) obj4).CB().getKey())) {
                        arrayList4.add(obj4);
                    }
                }
                ArrayList arrayListB5 = j78.bx.B5(j78.bx.BB(arrayList2, arrayList4, p52.bs.B8(p52.bs.B8(dhVar2.D.keySet(), dhVar2.J), linkedHashSetB8), setB9), linkedHashSetB8, dhVar2.C);
                ArrayList arrayList5 = new ArrayList(p52.b3.B5(arrayListB5, 10));
                int size2 = arrayListB5.size();
                int i100 = 0;
                while (i100 < size2) {
                    Object obj5 = arrayListB5.get(i100);
                    i100++;
                    arrayList5.add(((hm) obj5).CB());
                }
                ArrayList arrayList6 = new ArrayList();
                int size3 = arrayList5.size();
                int i101 = 0;
                while (i101 < size3) {
                    Object obj6 = arrayList5.get(i101);
                    i101++;
                    j81.g7 g7Var = (j81.g7) obj6;
                    if (g7Var instanceof j81.ft) {
                        j81.ft ftVar = (j81.ft) g7Var;
                        if (ftVar.S != null && !linkedHashSetB8.contains(ftVar.B)) {
                            arrayList6.add(obj6);
                        }
                    }
                }
                return new j83.dh(arrayListB5, dhVar2.C, dhVar2.D, set, dhVar2.G, p52.bk.BJ(dhVar2.H, j78.bx.B2(arrayList6)), dhVar2.J, setB9, dhVar2.L, dhVar2.M);
            case 7:
                j83.f4 f4Var = (j83.f4) obj3;
                gz gzVar = f4Var.D;
                j83.f3 f3Var = f4Var.B;
                j83.dh dhVar3 = f4Var.C;
                j83.f3 f3Var2 = (j83.f3) obj2;
                jm jmVar = (jm) obj;
                if (jmVar != null) {
                    j83.dh dhVarG = dhVar3.G(jmVar.B);
                    return f3Var.B39(jmVar).B42(dhVarG).B41(j83.fg.CM, dhVarG, gzVar, null);
                }
                int i102 = f3Var.W + 1;
                hm hmVar2 = (hm) p52.b2.C3(dhVar3.B);
                String key = null;
                if (hmVar2 != null && (g7VarCB = hmVar2.CB()) != null) {
                    key = g7VarCB.getKey();
                }
                return j83.f3.B38(f3Var2, null, null, null, null, 0, false, false, false, key, i102, null, false, null, null, 3997695).B41(j83.ff.CM, dhVar3, gzVar, null);
            case 8:
                ((k9) obj3).D.setValue(((p80.z) obj2).B());
                return b2Var;
            case 9:
                d09.bj bjVar = (d09.bj) obj3;
                d09.bj bjVar2 = (d09.bj) obj2;
                j81.g7 g7Var2 = (j81.g7) obj;
                j81.fp fpVar = g7Var2 instanceof j81.fp ? (j81.fp) g7Var2 : null;
                if (fpVar == null) {
                    return null;
                }
                j81.fp fpVar2 = (j81.fp) g7Var2;
                lw lwVarC2 = bjVar.C(fpVar2.B);
                String strF = lwVarC2 != null ? lwVarC2.F() : null;
                String strF2 = null;
                if (bjVar2 != null && (lwVarC = bjVar2.C(fpVar2.B)) != null) {
                    strF2 = lwVarC.F();
                }
                Iterator it2 = fpVar.F.iterator();
                Object obj7 = null;
                boolean z11 = false;
                while (true) {
                    if (it2.hasNext()) {
                        Object next2 = it2.next();
                        if (!((j81.fw) next2).D) {
                            obj7 = next2;
                            if (!z11) {
                                z11 = true;
                            }
                        }
                    } else if (!z11) {
                    }
                    obj7 = null;
                }
                j81.fw fwVar = (j81.fw) obj7;
                if (fwVar == null || (str = fwVar.B) == null) {
                    return null;
                }
                if (!fpVar.D) {
                    z8 = fpVar.P;
                }
                boolean z12 = true;
                if (fpVar.L.isEmpty() && (!fpVar.R || !fpVar.Q.isEmpty())) {
                    z12 = false;
                }
                if ((fpVar.F.size() > 1 || !fpVar.J.isEmpty()) && p70.q.H(strF, str) && p70.q.H(strF2, str) && !z8 && !z12) {
                    return j81.fp.B38(fpVar, str, false, null, false, null, false, null, 524271);
                }
                return null;
            case 10:
                g16.b2 b2Var2 = (g16.b2) obj3;
                return new nw((g12.j) b2Var2.G(g12.j.class, null), (i11.g) b2Var2.G(i11.g.class, null), (bk2) obj2, new j80.bb(0, (hx) b2Var2.G(hx.class, null), objArr == true ? 1 : 0, "", "c2187965e1d6", i, (byte) 8));
            case 11:
                return new sd((g12.j) ((g16.b2) obj3).G(g12.j.class, null), (p93.p) obj2);
            case 12:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                ((p69.j) obj3).invoke((j81.b1) obj2, bool);
                return b2Var;
            case 13:
                String str5 = (String) obj2;
                n1.b9 b9Var = (n1.b9) obj;
                if (((b33) obj3).D) {
                    n1.b6.BQ(str5, b9Var);
                }
                return b2Var;
            case 14:
                String str6 = (String) obj2;
                n1.b9 b9Var2 = (n1.b9) obj;
                int iOrdinal = ((j84.dz) obj3).ordinal();
                if (iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3) {
                    n1.b6.BQ(str6, b9Var2);
                } else {
                    n1.b6.BD(b9Var2, 0);
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                d09.bz bzVar = (d09.bz) obj2;
                String str7 = (String) obj;
                if (((boolean[]) obj3)[0]) {
                    z10 = p70.q.H(str7, bzVar != null ? bzVar.B : null) ? false : true;
                }
                return Boolean.valueOf(z10);
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                String str8 = (String) obj;
                ((j83.dv) obj3).Z(str8, !((Set) ((h9.c6) obj2).getValue()).contains(str8));
                return b2Var;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                ((j83.dv) obj3).L((j81.g5) obj2, (String) obj);
                return b2Var;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                ((j83.dv) obj3).F(((h9) obj2).B, ((Boolean) obj).booleanValue());
                return b2Var;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                Boolean bool2 = (Boolean) obj;
                bool2.getClass();
                ((p69.j) obj3).invoke(((j81.fw) obj2).B, bool2);
                return b2Var;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                jp jpVar = (jp) obj3;
                h9.c6 c6Var = (h9.c6) obj2;
                k1.b6 b6Var = (k1.b6) obj;
                if (j84.h9.L(c6Var) != b6Var.B()) {
                    jpVar.H.invoke(Boolean.valueOf(b6Var.B()));
                }
                d37.b5.B3(b6Var, c6Var);
                return b2Var;
            case 21:
                n1.b9 b9Var3 = (n1.b9) obj;
                n1.b6.BS(b9Var3, new n4.l((String) obj3));
                n1.b6.K(b9Var3, new hd((b32) obj2, b44));
                return b2Var;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                f0.b8 b8Var = (f0.b8) obj3;
                int iIntValue = ((Integer) obj).intValue();
                boolean z13 = true;
                if (((Boolean) ((h9.c6) obj2).getValue()).booleanValue()) {
                    List list2 = b8Var.B3().B;
                    if (list2 == null || !list2.isEmpty()) {
                        Iterator it3 = list2.iterator();
                        while (it3.hasNext()) {
                            if (((f0.j) it3.next()).B == iIntValue) {
                            }
                        }
                        z13 = false;
                    } else {
                        z13 = false;
                    }
                }
                return Boolean.valueOf(z13);
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                n1.b6.BZ((n1.b9) obj, ((List) obj3).indexOf((h7) obj2));
                return b2Var;
            case 24:
                ((lm) obj3).B.put((q02.s) obj2, (m1.bh) obj);
                return b2Var;
            case 25:
                l4.c[] cVarArr = (l4.c[]) obj3;
                cVarArr[0] = (l4.c) obj2;
                return new i46.q(cVarArr, (byte) 20);
            case 26:
                k6.f fVar = (k6.f) obj;
                fVar.DM(o6.p.B2(fVar.J()), (k7.c) p52.bk.B9(((mk) obj3).B, (nh) obj2), new d2.ct(fVar, (byte) 9));
                return b2Var;
            case 27:
                ((Long) obj).longValue();
                ((j4.x) obj3).add((nh) obj2);
                return b2Var;
            case 28:
                m3 m3Var = (m3) obj3;
                l4.c cVar = (l4.c) obj2;
                String str9 = (String) obj;
                k8 k8VarQW = m3Var.QW();
                k3 k3Var = k8VarQW instanceof k3 ? (k3) k8VarQW : null;
                if (k3Var == null) {
                    return null;
                }
                Iterator it4 = k3Var.KR.iterator();
                do {
                    next = null;
                    if (it4.hasNext()) {
                        next = it4.next();
                    }
                    ctVar = (d09.ct) next;
                    if (ctVar == null && m3Var.L6 != null && k3Var.L9 == js.Enabled && k3Var.B59(ctVar) && k3Var.B58(ctVar) != null) {
                        return new j84.bv((Object) m3Var, (Object) cVar, str9, (byte) 5);
                    }
                    return null;
                } while (!p70.q.H(((d09.ct) next).B, str9));
                ctVar = (d09.ct) next;
                return ctVar == null ? null : null;
            default:
                xd xdVar = (xd) obj;
                xdVar.P.setValue(new x6((d09.fr) obj3, str2, (hl) (objArr2 == true ? 1 : 0), (int) b56));
                xdVar.S.setValue((String) obj2);
                return b2Var;
        }
    }

    public /* synthetic */ d7(Object obj, Object obj2, byte b) {
        this.CF = b;
        this.CG = obj;
        this.CH = obj2;
    }
}
