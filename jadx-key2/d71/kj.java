package d71;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class kj implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;
    public final /* synthetic */ Object CH;

    public /* synthetic */ kj(k84.b9 b9Var, d44.h3 h3Var) {
        this.CF = (byte) 1;
        this.CG = b9Var;
        this.CH = h3Var;
    }

    /* JADX WARN: Code duplicated, block: B:106:0x02af  */
    /* JADX WARN: Code duplicated, block: B:126:0x0339  */
    /* JADX WARN: Code duplicated, block: B:158:0x0421  */
    /* JADX WARN: Code duplicated, block: B:65:0x0188  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1, types: [p52.b9] */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2 */
    @Override // p69.b
    public final Object invoke() {
        jj jjVar;
        boolean z;
        boolean z8;
        boolean z10;
        ?? arrayList;
        boolean z11;
        byte b = 0;
        ?? r10 = 0;
        byte b44 = 3;
        switch (this.CF) {
            case 0:
                q qVar = (q) this.CH;
                boolean z12 = false;
                if (qVar.B.B8((k84.b9) this.CG) && qVar.B.B4() && !qVar.B.LP && !qVar.B.L7 && (((jjVar = qVar.V) == null || !jjVar.B.J()) && !jb.H(qVar.G, qVar.H))) {
                    z12 = true;
                }
                return Boolean.valueOf(z12);
            case 1:
                k84.b9 b9Var = (k84.b9) this.CG;
                d44.h3 h3Var = (d44.h3) this.CH;
                if (b9Var.KR == null) {
                    b9Var.KR = h3Var;
                }
                return p51.b2.B;
            case 2:
                d69.f0 f0Var = (d69.f0) this.CH;
                boolean zBooleanValue = ((Boolean) ((h9.c6) this.CG).getValue()).booleanValue();
                if (((Boolean) f0Var.KT.getValue()).booleanValue()) {
                    z = true;
                    if (!f0Var.B8(d69.n.CL) && (!((Boolean) f0Var.KV.getValue()).booleanValue() || (!zBooleanValue && ((Set) f0Var.CK.get()).contains(d68.bg.CommentComposer)))) {
                        z = false;
                    }
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 3:
                ((q) this.CH).F.L3 = (p69.g) this.CG;
                return p51.b2.B;
            case 4:
                return Boolean.valueOf(jb.H((d69.c7) this.CH, (d69.bp) this.CG));
            case 5:
                d68.fc fcVar = (d68.fc) this.CH;
                d69.g1 g1Var = (d69.g1) this.CG;
                if (fcVar.D == null) {
                    g1Var.BV(true);
                }
                return p51.b2.B;
            case 6:
                ((p69.g) this.CH).invoke(((b0) this.CG).JX);
                return p51.b2.B;
            case 7:
                ((h9.c6) this.CG).setValue((k3.c1) this.CH);
                return p51.b2.B;
            case 8:
                ((p69.g) this.CH).invoke((d69.f7) this.CG);
                return p51.b2.B;
            case 9:
                d68.hb hbVar = (d68.hb) this.CH;
                d69.g1 g1Var2 = (d69.g1) ((h9.c6) this.CG).getValue();
                String str = hbVar.K1.B.C.JX;
                Object value = g1Var2.K3.getValue();
                if (value != null) {
                    p69.j jVar = g1Var2.CM;
                    Set set = d69.g2.B;
                    jVar.invoke(value, "window.postMessage({ __frame_chrome: true, cmd: \"artifact_changed\", uuid: \"" + str + "\" }, location.origin)");
                }
                return p51.b2.B;
            case 10:
                q qVar2 = (q) this.CH;
                if (((p69.b) ((h9.c6) this.CG).getValue()) != null) {
                    z8 = p70.q.H(qVar2.F.B1(), Boolean.FALSE);
                }
                return Boolean.valueOf(z8);
            case 11:
                ((mg) this.CH).K.invoke((Integer) this.CG);
                return p51.b2.B;
            case 12:
                ((mg) this.CH).J.invoke((String) this.CG);
                return p51.b2.B;
            case 13:
                g1.B6((d69.g1) this.CH, (d69.f0) this.CG, true);
                return p51.b2.B;
            case 14:
                d69.b2 b2Var = (d69.b2) this.CH;
                p69.b bVar = (p69.b) this.CG;
                if (b2Var != null) {
                    bVar.invoke();
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                d69.db dbVar = (d69.db) this.CH;
                d69.f0 f0Var2 = ((n6) this.CG).D.F;
                dbVar.getClass();
                dbVar.B(new d69.d8((d69.fj) f0Var2.KR.getValue()));
                dbVar.H.invoke();
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                d69.g1 g1Var3 = (d69.g1) this.CH;
                h9.dq dqVar = (h9.dq) this.CG;
                if (((Boolean) g1Var3.MN.getValue()).booleanValue() && !((Boolean) g1Var3.MM.getValue()).booleanValue()) {
                    int i = q0.H;
                    z10 = ((z9.w) dqVar.getValue()).B(z9.w.CJ) ? false : true;
                }
                return Boolean.valueOf(z10);
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                l07.k kVar = (l07.k) this.CH;
                h9.c6 c6Var = (h9.c6) this.CG;
                kVar.F();
                c6Var.setValue(Boolean.valueOf(kVar.J()));
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                p70.b2 b2Var2 = (p70.b2) this.CH;
                d69.g1 g1Var4 = (d69.g1) this.CG;
                b2Var2.CF = true;
                g1Var4.BJ();
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                p70.b7 b7Var = (p70.b7) this.CH;
                p90.b8 b8Var = (p90.b8) this.CG;
                ((p90.c7) b7Var.CF).J(null);
                b7Var.CF = p90.b9.BF(b8Var, null, 0, new d27.w((byte) 5, 2, r10 == true ? 1 : 0), 3);
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                d72.pb pbVar = (d72.pb) this.CH;
                d72.jg jgVar = (d72.jg) this.CG;
                if (((Boolean) pbVar.C.invoke()).booleanValue()) {
                    List listPR = jgVar.PR();
                    arrayList = new ArrayList();
                    for (Object obj : listPR) {
                        if (obj instanceof d72.g8) {
                            arrayList.add(obj);
                        }
                    }
                } else {
                    arrayList = p52.b9.CF;
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : arrayList) {
                    d72.g8 g8Var = (d72.g8) obj2;
                    if (p70.q.H(g8Var.KQ, "android_widgets") && !g8Var.KK && !((Boolean) pbVar.D.invoke(new k32.c2(g8Var.JZ))).booleanValue()) {
                        arrayList2.add(obj2);
                    }
                }
                int iB7 = p52.bl.B7(p52.b3.B5(arrayList2, 10));
                if (iB7 < 16) {
                    iB7 = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iB7);
                int size = arrayList2.size();
                int i24 = 0;
                while (i24 < size) {
                    Object obj3 = arrayList2.get(i24);
                    i24++;
                    d72.g8 g8Var2 = (d72.g8) obj3;
                    linkedHashMap.put(new k32.c2(g8Var2.JZ), g8Var2.K5);
                }
                return linkedHashMap;
            case 21:
                f86.k kVar2 = (f86.k) this.CH;
                k09.q1 q1Var = (k09.q1) this.CG;
                if (kVar2.H()) {
                    z11 = false;
                } else {
                    z11 = true;
                    if (q1Var.D.B(d01.c.WIGGLE)) {
                        if (q1Var.F.T()) {
                            c78.b8 b8Var2 = q1Var.B.G().K;
                            if (!(b8Var2 != null ? p70.q.H(b8Var2.Q, Boolean.FALSE) : false)) {
                                z11 = false;
                            }
                        } else {
                            z11 = false;
                        }
                    }
                }
                return Boolean.valueOf(z11);
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                d72.jg jgVar2 = (d72.jg) this.CH;
                d72.qz qzVar = (d72.qz) this.CG;
                d72.mz mzVar = jgVar2.MN;
                if (!mzVar.B5) {
                    mzVar.B5 = true;
                    c68.m.H(jgVar2.CL, new c70.c0(Boolean.valueOf(i45.c.V(qzVar.B)), b));
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                ((d72.cz) this.CH).W.setValue((String) this.CG);
                return p51.b2.B;
            case 24:
                ((d72.mz) this.CH).B1.setValue((String) this.CG);
                return p51.b2.B;
            case 25:
                d72.jg jgVar3 = (d72.jg) this.CH;
                p69.b bVar2 = (p69.b) this.CG;
                jgVar3.M3.setValue(Boolean.FALSE);
                if (jgVar3.M5 && jgVar3.PF() == null) {
                    bVar2.invoke();
                }
                return p51.b2.B;
            case 26:
                Boolean bool = (Boolean) this.CH;
                d72.jg jgVar4 = (d72.jg) this.CG;
                if (bool != null) {
                    boolean zBooleanValue2 = bool.booleanValue();
                    h74.c cVar = jgVar4.L7;
                    List listQ1 = jgVar4.Q1();
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    Iterator it = listQ1.iterator();
                    while (it.hasNext()) {
                        linkedHashSet.add(new k32.c2(((d72.g8) it.next()).JZ));
                    }
                    List listQ0 = jgVar4.Q0();
                    LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                    Iterator it2 = listQ0.iterator();
                    while (it2.hasNext()) {
                        linkedHashSet2.add(new k32.w(((d72.d5) it2.next()).JX));
                    }
                    if (!linkedHashSet.isEmpty() || !linkedHashSet2.isEmpty()) {
                        cVar.B(zBooleanValue2 ? c70.r9.PIN : c70.r9.UNPIN, linkedHashSet.size() + linkedHashSet2.size());
                        cVar.F();
                        jgVar4.ML.R(linkedHashSet2, zBooleanValue2);
                        d72.q qVar3 = jgVar4.K7;
                        if (qVar3 != null) {
                            if (linkedHashSet.isEmpty()) {
                                qVar3 = null;
                            }
                            if (qVar3 != null) {
                                p90.b9.BF(jgVar4.CF, null, 4, new d51.c2(qVar3, linkedHashSet, zBooleanValue2, b44), 1);
                            }
                        }
                    }
                }
                return p51.b2.B;
            case 27:
                d72.jg jgVar5 = (d72.jg) this.CH;
                String str2 = (String) this.CG;
                h9.cj cjVar = jgVar5.MD;
                if (p70.q.H((String) cjVar.getValue(), str2)) {
                    cjVar.setValue(null);
                }
                return p51.b2.B;
            case 28:
                e50.cb cbVar = (e50.cb) this.CH;
                d72.jg jgVar6 = (d72.jg) this.CG;
                cbVar.G();
                jgVar6.L7.F();
                return p51.b2.B;
            default:
                return Boolean.valueOf(((d72.jg) this.CH).CH.B3.B5(k32.c2.B(((d72.hb) this.CG).B)));
        }
    }

    public /* synthetic */ kj(Object obj, Object obj2, byte b) {
        this.CF = b;
        this.CH = obj;
        this.CG = obj2;
    }
}
