package j82;

import android.view.View;
import android.view.ViewTreeObserver;
import com.anthropic.router.model.Destination;
import com.anthropic.router.model.Overlay;
import j84.cf2;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import k51.gm;
import k51.gn;
import k51.gp;
import k51.kz;
import k51.l8;
import k56.gx;
import k56.h5;
import k56.ng;
import k56.p8;
import k59.hk;
import k59.hs;
import k59.ht;
import k59.j5;
import k59.jz;
import k59.k0;
import k59.kd;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class br implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;
    public final /* synthetic */ Object CH;

    public /* synthetic */ br(Object obj, Object obj2, byte b) {
        this.CF = b;
        this.CG = obj;
        this.CH = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:107:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:110:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:119:0x0306  */
    /* JADX WARN: Code duplicated, block: B:121:0x031d A[LOOP:10: B:117:0x0302->B:121:0x031d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:124:0x0335 A[LOOP:11: B:123:0x0333->B:124:0x0335, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:190:0x04ff  */
    /* JADX WARN: Code duplicated, block: B:313:0x02a0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:318:0x0211 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:321:0x0210 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:322:? A[LOOP:4: B:66:0x01fe->B:322:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:326:0x0256 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:334:0x02ed A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:335:0x02f2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:336:0x02e9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:338:0x02dd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:342:0x0323 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:361:0x050d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:363:0x04d7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x0155  */
    /* JADX WARN: Code duplicated, block: B:57:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:60:0x01e3 A[LOOP:3: B:58:0x01dd->B:60:0x01e3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:63:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:65:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:68:0x0204  */
    /* JADX WARN: Code duplicated, block: B:70:0x0210  */
    /* JADX WARN: Code duplicated, block: B:75:0x0227  */
    /* JADX WARN: Code duplicated, block: B:77:0x023c  */
    /* JADX WARN: Code duplicated, block: B:79:0x023f  */
    /* JADX WARN: Code duplicated, block: B:82:0x0249  */
    /* JADX WARN: Code duplicated, block: B:85:0x0256  */
    /* JADX WARN: Code duplicated, block: B:90:0x026b  */
    /* JADX WARN: Code duplicated, block: B:92:0x0273  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p69.g
    public final Object invoke(Object obj) {
        Overlay overlay;
        Map linkedHashMap;
        Destination destinationT;
        p51.k kVar;
        int size;
        int i;
        ArrayList arrayList;
        int i24;
        int iB7;
        LinkedHashMap linkedHashMap2;
        int size2;
        int i39;
        l04.bb bbVar;
        ArrayList arrayList2;
        boolean z;
        ArrayList arrayList3;
        int size3;
        int i100;
        ArrayList arrayList4;
        int size4;
        int i101;
        Object obj2;
        int i102;
        Destination destination;
        Destination destinationS;
        Iterator it;
        Destination destinationH;
        Iterator it2;
        Iterator it3;
        boolean z8;
        j7.c cVarDG;
        long jS;
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        Object obj3 = this.CH;
        Object obj4 = this.CG;
        byte b44 = 3;
        byte b56 = 1;
        int i103 = 0;
        Object[] objArr = 0;
        byte b78 = 1;
        byte b88 = 4;
        byte b100 = 2;
        byte b101 = 28;
        switch (b) {
            case 0:
                t5.b bVar = (t5.b) obj;
                ArrayList arrayListG = ((bz) obj3).G(bVar);
                ((p70.b7) obj4).CF = arrayListG;
                ArrayList arrayList5 = new ArrayList(p52.b3.B5(arrayListG, 10));
                int size5 = arrayListG.size();
                while (i103 < size5) {
                    Object obj5 = arrayListG.get(i103);
                    i103++;
                    q14.w wVar = bz.K;
                    arrayList5.add(j77.cm.B9(((bs) obj5).C()));
                }
                Set setKeySet = bVar.B().keySet();
                ArrayList arrayList6 = new ArrayList();
                for (Object obj6 : setKeySet) {
                    if (!p52.b2.BQ(arrayList5, (t5.d) obj6)) {
                        arrayList6.add(obj6);
                    }
                }
                int size6 = arrayList6.size();
                int i104 = 0;
                while (i104 < size6) {
                    Object obj7 = arrayList6.get(i104);
                    i104++;
                    bVar.H((t5.d) obj7);
                }
                return b2Var;
            case 1:
                return j86.x.B39((j86.x) obj, null, j86.cb.B38((j86.cb) obj4, Integer.valueOf(((List) obj3).hashCode())), false, false, 55);
            case 2:
                j9.k kVar2 = (j9.k) obj3;
                if (((Boolean) ((p69.g) obj4).invoke((j9.g) obj)).booleanValue()) {
                    return kVar2;
                }
                return null;
            case 3:
                k0.k kVar3 = (k0.k) obj;
                return kVar3.F(new cf2(((k3.c1) obj4).K3(kVar3.CF.J(), kVar3.CF.getLayoutDirection(), kVar3), (j93.d4) obj3, b101));
            case 4:
                m1.d1.B5((m1.d1) obj, (m1.d2) obj4, 0, 0, ((k3.v) obj3).K3, 4);
                return b2Var;
            case 5:
                m1.d1.B5((m1.d1) obj, (m1.d2) obj4, 0, 0, ((k3.c2) obj3).KM, 4);
                return b2Var;
            case 6:
                k47.br brVar = (k47.br) obj3;
                if (k56.bs.G((k56.br) obj4)) {
                    brVar.C.invoke();
                }
                return b2Var;
            case 7:
                ((k1.t) obj).M(new k45.n(obj4, obj3, (byte) 5));
                return b2Var;
            case 8:
                gn gnVar = (gn) obj4;
                gm gmVar = (gm) obj3;
                gnVar.B.add(gmVar);
                return new e4.f3(gnVar, gmVar, (byte) 24);
            case 9:
                return new d68.fg(((k51.bq) obj4).B(new k47.c1((h9.c6) obj3, (byte) 2)), (byte) 8);
            case 10:
                k51.f9 f9Var = (k51.f9) obj4;
                i9.j jVar = (i9.j) obj;
                if (!((Boolean) ((k51.fb) obj3).B.getValue()).booleanValue() || ((Boolean) h9.j.BQ(jVar, k67.b0.B)).booleanValue()) {
                    return null;
                }
                return f9Var;
            case 11:
                Set set = (Set) obj3;
                n4.j jVar2 = (n4.j) obj;
                ((ArrayList) obj4).add(new n4.j(k51.l.C7(set, jVar2.C), k51.l.C7(set, jVar2.D), jVar2.B, jVar2.F));
                return jVar2;
            case 12:
                View view = (View) obj4;
                kz kzVar = (kz) obj3;
                ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                viewTreeObserver.addOnTouchModeChangeListener(kzVar);
                return new e48.b9(viewTreeObserver, view, kzVar, k56.cr.BF(kzVar.CF, new k19.c(kzVar, (byte) 21)), b78);
            case 13:
                l8 l8Var = (l8) obj4;
                gp gpVar = (gp) obj3;
                l8Var.C.add(gpVar);
                return new e4.f3(l8Var, gpVar, (byte) 27);
            case 14:
                l8 l8Var2 = (l8) obj4;
                p69.b bVar2 = (p69.b) obj3;
                l8Var2.B = bVar2;
                return new e4.f3(l8Var2, bVar2, b101);
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                p51.h hVar = (p51.h) obj3;
                k6.h hVar2 = (k6.h) obj;
                float fFloatValue = ((Number) ((p69.b) obj4).invoke()).floatValue();
                if (fFloatValue > 0.0f) {
                    p8.B((p8) hVar.getValue(), hVar2, fFloatValue, 4);
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                h5 h5Var = (h5) obj4;
                m3.cf cfVar = (m3.cf) obj3;
                h5Var.K.add(cfVar);
                return new gx(h5Var, cfVar, b56);
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                h5 h5Var2 = (h5) obj4;
                ng ngVar = (ng) obj3;
                if (h5Var2 != null) {
                    h5Var2.D = ngVar;
                }
                return new gx(h5Var2, ngVar, b100);
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                k41.j jVar3 = (k41.j) obj4;
                if (((Boolean) ((h9.c6) obj3).getValue()).booleanValue()) {
                    return null;
                }
                return jVar3;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                return new gx((jz) obj4, (k0) obj3, b44);
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                p69.g gVar = (p69.g) obj4;
                k58.b3 b3Var = (k58.b3) obj3;
                List listDK = p52.b2.DK(((l51.b) obj).D, 2);
                if (listDK.isEmpty()) {
                    return gVar;
                }
                Iterator it4 = listDK.iterator();
                while (it4.hasNext()) {
                    Object obj8 = ((l39.b) it4.next()).B;
                    k59.dw dwVar = obj8 instanceof k59.dw ? (k59.dw) obj8 : null;
                    if (dwVar != null && (overlay = dwVar.B) != null && b3Var.K(overlay)) {
                        return g06.x.C;
                    }
                }
                return gVar;
            case 21:
                k59.bx bxVar = (k59.bx) obj4;
                i9.j jVar4 = (i9.j) obj;
                if (((h9.c6) obj3).getValue() == null || ((Boolean) h9.j.BQ(jVar4, k67.b0.B)).booleanValue()) {
                    return null;
                }
                return bxVar;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                k59.fm fmVar = (k59.fm) obj3;
                ((m1.d1) obj).B3((m1.d2) obj4, 0, 0, fmVar.D() ? 1.0f : 0.0f, new k59.fj(fmVar, objArr == true ? 1 : 0));
                return b2Var;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                k59.g7 g7Var = (k59.g7) obj4;
                d48.v vVar = (d48.v) obj3;
                j5 j5VarB38 = (j5) obj;
                hk hkVar = g7Var.B;
                l04.cp cpVar = j5VarB38.JX;
                l04.cp cpVarN = hkVar.N(cpVar);
                boolean zD = g7Var.D();
                if (zD) {
                    List list = hkVar.B;
                    LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                    for (Map.Entry entry : hkVar.B(cpVarN).entrySet()) {
                        String str = ((l04.fk) entry.getKey()).B;
                        List list2 = (List) entry.getValue();
                        ArrayList arrayList7 = new ArrayList();
                        for (Object obj9 : list2) {
                            if (hkVar.L(((l04.bb) obj9).C)) {
                                size = arrayList7.size();
                                i = 0;
                                while (i < size) {
                                    Object obj10 = arrayList7.get(i);
                                    i++;
                                    l04.bb bbVar2 = (l04.bb) obj10;
                                    l04.bf bfVar = new l04.bf(bbVar2.B);
                                    destinationH = bbVar2.C;
                                    it2 = list.iterator();
                                    while (it2.hasNext()) {
                                        destinationH = ((k58.c9) it2.next()).H(destinationH);
                                    }
                                    if (hkVar.D(destinationH)) {
                                        destinationH = null;
                                    }
                                    if (!list.isEmpty()) {
                                        it3 = list.iterator();
                                        while (it3.hasNext()) {
                                            if (((k58.c9) it3.next()).D(destinationH)) {
                                                destinationH = null;
                                            }
                                            break;
                                        }
                                    }
                                    break;
                                    linkedHashMap3.put(bfVar, destinationH);
                                }
                                for (l04.bb bbVar3 : p52.b2.BT(list2, arrayList7.size())) {
                                    l04.bf bfVar2 = new l04.bf(bbVar3.B);
                                    destination = bbVar3.C;
                                    if (hkVar.L(destination)) {
                                        destination = null;
                                    }
                                    if (destination != null) {
                                        destinationS = null;
                                    }
                                    it = list.iterator();
                                    do {
                                        if (it.hasNext()) {
                                            destinationS = null;
                                        }
                                        destinationS = ((k58.c9) it.next()).S(destination);
                                        break;
                                    } while (destinationS == null);
                                    break;
                                    linkedHashMap3.put(bfVar2, destinationS);
                                }
                                arrayList = new ArrayList();
                                i24 = 0;
                                for (Object obj11 : list2) {
                                    i102 = i24 + 1;
                                    if (i24 >= 0) {
                                        p52.v.B3();
                                        throw null;
                                    }
                                    if (linkedHashMap3.get(new l04.bf(((l04.bb) obj11).B)) != null && (i24 == 0 || linkedHashMap3.get(new l04.bf(((l04.bb) list2.get(i24 - 1)).B)) != null)) {
                                        arrayList.add(obj11);
                                    }
                                    i24 = i102;
                                }
                                iB7 = p52.bl.B7(p52.b3.B5(arrayList, 10));
                                if (iB7 < 16) {
                                    iB7 = 16;
                                }
                                linkedHashMap2 = new LinkedHashMap(iB7);
                                size2 = arrayList.size();
                                i39 = 0;
                                while (i39 < size2) {
                                    Object obj12 = arrayList.get(i39);
                                    i39++;
                                    bbVar = (l04.bb) obj12;
                                    l04.bf bfVar3 = new l04.bf(bbVar.B);
                                    arrayList2 = new ArrayList();
                                    z = false;
                                    for (Object obj13 : list2) {
                                        if (z) {
                                            arrayList2.add(obj13);
                                        } else if (((l04.bb) obj13) == bbVar) {
                                            arrayList2.add(obj13);
                                            z = true;
                                        }
                                    }
                                    arrayList3 = new ArrayList();
                                    size3 = arrayList2.size();
                                    i100 = 0;
                                    while (i100 < size3) {
                                        obj2 = arrayList2.get(i100);
                                        i100++;
                                        if (linkedHashMap3.get(new l04.bf(((l04.bb) obj2).B)) == null) {
                                            arrayList3.add(obj2);
                                        } else {
                                            arrayList4 = new ArrayList(p52.b3.B5(arrayList3, 10));
                                            size4 = arrayList3.size();
                                            i101 = 0;
                                            while (i101 < size4) {
                                                Object obj14 = arrayList3.get(i101);
                                                i101++;
                                                arrayList4.add(((l04.bb) obj14).C);
                                            }
                                            linkedHashMap2.put(bfVar3, hkVar.K(str, arrayList4));
                                        }
                                    }
                                    arrayList4 = new ArrayList(p52.b3.B5(arrayList3, 10));
                                    size4 = arrayList3.size();
                                    i101 = 0;
                                    while (i101 < size4) {
                                        Object obj15 = arrayList3.get(i101);
                                        i101++;
                                        arrayList4.add(((l04.bb) obj15).C);
                                    }
                                    linkedHashMap2.put(bfVar3, hkVar.K(str, arrayList4));
                                }
                                linkedHashMap3.putAll(linkedHashMap2);
                            } else {
                                arrayList7.add(obj9);
                            }
                        }
                        size = arrayList7.size();
                        i = 0;
                        while (i < size) {
                            Object obj16 = arrayList7.get(i);
                            i++;
                            l04.bb bbVar4 = (l04.bb) obj16;
                            l04.bf bfVar4 = new l04.bf(bbVar4.B);
                            destinationH = bbVar4.C;
                            it2 = list.iterator();
                            while (it2.hasNext()) {
                                destinationH = ((k58.c9) it2.next()).H(destinationH);
                            }
                            if (hkVar.D(destinationH)) {
                                destinationH = null;
                            }
                            if (!list.isEmpty()) {
                                it3 = list.iterator();
                                while (it3.hasNext()) {
                                    if (((k58.c9) it3.next()).D(destinationH)) {
                                        destinationH = null;
                                    }
                                    break;
                                }
                            }
                            break;
                            linkedHashMap3.put(bfVar4, destinationH);
                        }
                        while (r17.hasNext()) {
                            l04.bf bfVar5 = new l04.bf(bbVar3.B);
                            destination = bbVar3.C;
                            if (hkVar.L(destination)) {
                                destination = null;
                            }
                            if (destination != null) {
                                destinationS = null;
                            }
                            it = list.iterator();
                            do {
                                if (it.hasNext()) {
                                    destinationS = null;
                                }
                                destinationS = ((k58.c9) it.next()).S(destination);
                                break;
                            } while (destinationS == null);
                            break;
                            linkedHashMap3.put(bfVar5, destinationS);
                        }
                        arrayList = new ArrayList();
                        i24 = 0;
                        while (r17.hasNext()) {
                            i102 = i24 + 1;
                            if (i24 >= 0) {
                                p52.v.B3();
                                throw null;
                            }
                            if (linkedHashMap3.get(new l04.bf(((l04.bb) obj11).B)) != null) {
                            }
                            i24 = i102;
                        }
                        iB7 = p52.bl.B7(p52.b3.B5(arrayList, 10));
                        if (iB7 < 16) {
                            iB7 = 16;
                        }
                        linkedHashMap2 = new LinkedHashMap(iB7);
                        size2 = arrayList.size();
                        i39 = 0;
                        while (i39 < size2) {
                            Object obj17 = arrayList.get(i39);
                            i39++;
                            bbVar = (l04.bb) obj17;
                            l04.bf bfVar6 = new l04.bf(bbVar.B);
                            arrayList2 = new ArrayList();
                            z = false;
                            while (r17.hasNext()) {
                                if (z) {
                                    arrayList2.add(obj13);
                                } else if (((l04.bb) obj13) == bbVar) {
                                    arrayList2.add(obj13);
                                    z = true;
                                }
                            }
                            arrayList3 = new ArrayList();
                            size3 = arrayList2.size();
                            i100 = 0;
                            while (i100 < size3) {
                                obj2 = arrayList2.get(i100);
                                i100++;
                                if (linkedHashMap3.get(new l04.bf(((l04.bb) obj2).B)) == null) {
                                    arrayList3.add(obj2);
                                } else {
                                    arrayList4 = new ArrayList(p52.b3.B5(arrayList3, 10));
                                    size4 = arrayList3.size();
                                    i101 = 0;
                                    while (i101 < size4) {
                                        Object obj18 = arrayList3.get(i101);
                                        i101++;
                                        arrayList4.add(((l04.bb) obj18).C);
                                    }
                                    linkedHashMap2.put(bfVar6, hkVar.K(str, arrayList4));
                                }
                            }
                            arrayList4 = new ArrayList(p52.b3.B5(arrayList3, 10));
                            size4 = arrayList3.size();
                            i101 = 0;
                            while (i101 < size4) {
                                Object obj19 = arrayList3.get(i101);
                                i101++;
                                arrayList4.add(((l04.bb) obj19).C);
                            }
                            linkedHashMap2.put(bfVar6, hkVar.K(str, arrayList4));
                        }
                        linkedHashMap3.putAll(linkedHashMap2);
                    }
                    linkedHashMap = p52.bl.B5(linkedHashMap3);
                } else {
                    HashSet hashSetC = hkVar.C(cpVarN);
                    int iB8 = p52.bl.B7(p52.b3.B5(hashSetC, 10));
                    if (iB8 < 16) {
                        iB8 = 16;
                    }
                    linkedHashMap = new LinkedHashMap(iB8);
                    for (Object obj20 : hashSetC) {
                        int i105 = ((l04.bf) obj20).CF;
                        linkedHashMap.put(obj20, null);
                    }
                    if (linkedHashMap.isEmpty()) {
                        linkedHashMap = null;
                    }
                }
                if (linkedHashMap != null) {
                    List<l04.fq> list3 = cpVarN.B;
                    ArrayList arrayList8 = new ArrayList(p52.b3.B5(list3, 10));
                    for (l04.fq fqVar : list3) {
                        int iBD = l04.b7.BD(l04.bz.F, fqVar) - 1;
                        Iterator it5 = fqVar.D.iterator();
                        int i106 = 0;
                        while (true) {
                            if (it5.hasNext()) {
                                l04.bb bbVar5 = (l04.bb) it5.next();
                                if (!linkedHashMap.containsKey(new l04.bf(bbVar5.B)) || linkedHashMap.get(new l04.bf(bbVar5.B)) != null) {
                                    i106++;
                                }
                            } else {
                                i106 = -1;
                            }
                        }
                        HashSet hashSet = new HashSet();
                        List<l04.bb> list4 = fqVar.D;
                        ArrayList arrayList9 = new ArrayList(p52.b3.B5(list4, 10));
                        for (l04.bb bbVarB : list4) {
                            Set set2 = bbVarB.K;
                            int i107 = bbVarB.B;
                            p52.b7.BB(hashSet, set2);
                            if (linkedHashMap.containsKey(new l04.bf(i107))) {
                                l04.bb bbVarC = bbVarB.C(hashSet);
                                Destination destination2 = (Destination) linkedHashMap.get(new l04.bf(i107));
                                if (destination2 == null) {
                                    destination2 = fqVar.C.C;
                                }
                                bbVarB = l04.bb.B(bbVarC, 0, destination2, null, false, false, false, 0, null, 0, false, 1021);
                            }
                            arrayList9.add(bbVarB);
                        }
                        Integer numValueOf = Integer.valueOf(i106);
                        if (i106 < 0 || i106 >= iBD) {
                            numValueOf = null;
                        }
                        arrayList8.add(l04.fq.C(fqVar, null, arrayList9, numValueOf, 3));
                    }
                    l04.cp cpVarB2 = cpVarN.B2(arrayList8);
                    List list5 = cpVarN.K;
                    ArrayList arrayList10 = new ArrayList();
                    for (Object obj21 : list5) {
                        if (!linkedHashMap.containsKey(new l04.bf(((l04.w) obj21).B39()))) {
                            arrayList10.add(obj21);
                        }
                    }
                    cpVarN = l04.cp.D(l04.cp.D(cpVarB2, null, null, null, null, null, 0, 0, arrayList10, null, null, null, null, 3967), null, null, zD ? p52.b9.CF : cpVarN.D, null, null, 0, 0, null, null, null, null, null, 4091);
                }
                ArrayList arrayListH = hkVar.H(cpVar);
                ArrayList arrayList11 = new ArrayList();
                int size7 = arrayListH.size();
                int i108 = 0;
                while (i108 < size7) {
                    Object obj22 = arrayListH.get(i108);
                    i108++;
                    p52.b7.BB(arrayList11, ((l04.fq) obj22).D);
                }
                ArrayList arrayList12 = new ArrayList();
                int size8 = arrayList11.size();
                int i109 = 0;
                while (i109 < size8) {
                    Object obj23 = arrayList11.get(i109);
                    i109++;
                    l04.bb bbVar6 = (l04.bb) obj23;
                    Iterator it6 = hkVar.B.iterator();
                    do {
                        destinationT = null;
                        if (it6.hasNext()) {
                            destinationT = ((k58.c9) it6.next()).T(bbVar6.C);
                        }
                        kVar = destinationT != null ? new p51.k(new l04.bf(bbVar6.B), destinationT) : null;
                        if (kVar != null) {
                            arrayList12.add(kVar);
                        }
                    } while (destinationT == null);
                    if (destinationT != null) {
                    }
                    if (kVar != null) {
                        arrayList12.add(kVar);
                    }
                }
                Map mapBQ = p52.bk.BQ(arrayList12);
                if (!mapBQ.isEmpty()) {
                    cpVarN = l04.b7.BZ(cpVarN, new e90.b0(mapBQ, (byte) 7));
                }
                g7Var.H.CF = cpVarN != cpVar ? (l58.l) vVar.invoke(j5VarB38, cpVar, p52.bc_.CF) : null;
                if (linkedHashMap != null) {
                    String strConcat = j5VarB38.K1;
                    if (g7Var.D()) {
                        strConcat = strConcat.concat("+");
                    }
                    j5VarB38 = j5.B38(j5VarB38, null, null, strConcat, null, null, null, j5VarB38.KB, 119);
                }
                if (linkedHashMap == null) {
                    linkedHashMap = p52.bb.CF;
                }
                LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                    if (((Destination) entry2.getValue()) == null) {
                        linkedHashMap4.put(entry2.getKey(), entry2.getValue());
                    }
                }
                return (l58.l) vVar.invoke(j5VarB38, cpVarN, linkedHashMap4.keySet());
            case 24:
                k59.g8 g8Var = (k59.g8) obj4;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                if (((k59.g9) obj3).CH) {
                    z8 = zBooleanValue;
                }
                g8Var.H(z8);
                return b2Var;
            case 25:
                o6.r rVar = (o6.r) obj3;
                k6.f fVar = (k6.f) obj;
                float fIntBitsToFloat = Float.intBitsToFloat((int) (fVar.J() >> 32)) * 4.0f;
                if (!((Boolean) ((p69.b) obj4).invoke()).booleanValue()) {
                    if (rVar == o6.r.CG) {
                        float f = -fIntBitsToFloat;
                        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (fVar.J() >> 32));
                        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (fVar.J() & 4294967295L));
                        cVarDG = fVar.DG();
                        jS = cVarDG.S();
                        cVarDG.L().B();
                        try {
                            ((k6.d) cVarDG.CG).C(f, 0.0f, fIntBitsToFloat2, fIntBitsToFloat3, 1);
                            fVar.F1();
                        } finally {
                            d37.b5.B1(cVarDG, jS);
                        }
                    } else {
                        float fIntBitsToFloat4 = fIntBitsToFloat + Float.intBitsToFloat((int) (fVar.J() >> 32));
                        float fIntBitsToFloat5 = Float.intBitsToFloat((int) (fVar.J() & 4294967295L));
                        cVarDG = fVar.DG();
                        jS = cVarDG.S();
                        cVarDG.L().B();
                        try {
                            ((k6.d) cVarDG.CG).C(0.0f, 0.0f, fIntBitsToFloat4, fIntBitsToFloat5, 1);
                            fVar.F1();
                        } finally {
                            d37.b5.B1(cVarDG, jS);
                        }
                    }
                    break;
                } else {
                    fVar.F1();
                }
                return b2Var;
            case 26:
                l01.s sVar = (l01.s) obj4;
                l04.b6 b6Var = (l04.b6) obj3;
                Overlay overlay2 = (Overlay) obj;
                if (overlay2.K0() && sVar != null) {
                    sVar.B();
                }
                b6Var.J(new l04.d4(overlay2));
                return b2Var;
            case 27:
                hs hsVar = (hs) obj4;
                kd kdVar = new kd((Set) obj3);
                if (!kdVar.equals(((ht) hsVar.B4.N()).B.K4)) {
                    hsVar.M.CG.B(new k59.fj(kdVar, b88));
                }
                return new k59.c0((byte) 3);
            case 28:
                k65.bl blVar = (k65.bl) obj4;
                ((k3.bx) obj).D(((Number) ((p69.b) blVar.K.getValue()).invoke()).floatValue() * ((Number) ((h9.dq) obj3).getValue()).floatValue() * (1.0f - blVar.G.C()));
                return b2Var;
            default:
                k65.c3 c3Var = (k65.c3) obj4;
                c3Var.B((d2.dq) obj3);
                return new k58.b9(c3Var, (byte) 6);
        }
    }
}
