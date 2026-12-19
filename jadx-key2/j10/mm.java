package j10;

import j18.b09;
import j18.cc3;
import j18.cc6;
import j18.cc7;
import j18.cc9;
import j18.cd2;
import j18.cd5;
import j18.cg3;
import j18.d04;
import j18.dc0;
import j18.dd8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public final class mm {
    public final String B;
    public final q14.c C;
    public final qd D;
    public final ArrayList F;
    public final q1 G;
    public final px H;
    public final px J;
    public final px K;
    public final px L;
    public final g9 M;

    public mm(String str, g62.c cVar, q14.c cVar2, qd qdVar, ArrayList arrayList, q1 q1Var, px pxVar, px pxVar2, px pxVar3, px pxVar4) {
        this.B = str;
        this.C = cVar2;
        this.D = qdVar;
        this.F = arrayList;
        this.G = q1Var;
        this.H = pxVar;
        this.J = pxVar2;
        this.K = pxVar3;
        this.L = pxVar4;
        this.M = new g9(cVar, qdVar.V, q1Var);
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0010  */
    public final Object B(cc3 cc3Var, p58.f fVar) {
        Object objC;
        List list;
        p59.b bVar = p59.b.CF;
        g9 g9Var = this.M;
        p51.b2 b2Var = p51.b2.B;
        if (((l6) g9Var.C.CF).C0) {
            if (g9Var.F.J(cc3Var)) {
                ((l6) g9Var.C.CF).C0 = false;
                g9Var.G = true;
                break;
            }
            if (cc3Var instanceof cc9) {
                cc9 cc9Var = (cc9) cc3Var;
                if (!mp.G(cc9Var)) {
                    cc6 cc6Var = cc9Var.H;
                    cd5 cd5Var = cc6Var instanceof cd5 ? (cd5) cc6Var : null;
                    if (cd5Var != null && (list = cd5Var.C) != null && !list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            if (!(((cc7) it.next()) instanceof cg3)) {
                                ((l6) g9Var.C.CF).C0 = false;
                                g9Var.G = true;
                                break;
                            }
                        }
                    }
                }
            }
            if (!g9Var.F.C(true) || (objC = g9Var.C(fVar)) != bVar) {
                objC = b2Var;
            }
        } else {
            objC = b2Var;
        }
        return objC == bVar ? objC : b2Var;
    }

    public final Object C(String str, i82.z zVar) {
        Iterable iterableCZ;
        Iterator it;
        Object obj = zVar.CG;
        p59.b bVar = p59.b.CF;
        p51.j.F(obj);
        if (zVar.CH) {
            it = (Iterator) zVar.CK;
            str = (String) zVar.CJ;
        } else {
            js jsVarB = this.D.B();
            synchronized (jsVarB.X) {
                fk fkVar = (fk) jsVarB.N.get(null);
                if (fkVar == null) {
                    iterableCZ = p52.b9.CF;
                } else {
                    ArrayList arrayList = fkVar.B;
                    LinkedHashMap linkedHashMap = fkVar.C;
                    int size = arrayList.size();
                    int i = 0;
                    int i24 = 0;
                    while (true) {
                        if (i >= size) {
                            i24 = -1;
                            break;
                        }
                        Object obj2 = arrayList.get(i);
                        i++;
                        if (p70.q.H(((d04) obj2).getId(), str)) {
                            break;
                        }
                        i24++;
                    }
                    if (i24 < 0) {
                        iterableCZ = p52.b9.CF;
                    } else {
                        List listSubList = arrayList.subList(i24, arrayList.size());
                        ArrayList arrayList2 = new ArrayList(p52.b3.B5(listSubList, 10));
                        Iterator it2 = listSubList.iterator();
                        while (it2.hasNext()) {
                            arrayList2.add(((d04) it2.next()).getId());
                        }
                        ArrayList arrayList3 = jsVarB.B0;
                        ArrayList arrayList4 = new ArrayList(p52.b3.B5(arrayList3, 10));
                        int size2 = arrayList3.size();
                        int i39 = 0;
                        while (i39 < size2) {
                            Object obj3 = arrayList3.get(i39);
                            i39++;
                            arrayList4.add(((b09) obj3).B.JX);
                        }
                        jsVarB.B0.clear();
                        ArrayList arrayListCZ = p52.b2.CZ(arrayList2, arrayList4);
                        Set setEntrySet = linkedHashMap.entrySet();
                        ArrayList arrayList5 = new ArrayList();
                        for (Object obj4 : setEntrySet) {
                            if (((Number) ((Map.Entry) obj4).getValue()).intValue() >= i24) {
                                arrayList5.add(obj4);
                            }
                        }
                        ArrayList arrayList6 = new ArrayList(p52.b3.B5(arrayList5, 10));
                        int size3 = arrayList5.size();
                        int i100 = 0;
                        while (i100 < size3) {
                            Object obj5 = arrayList5.get(i100);
                            i100++;
                            arrayList6.add((String) ((Map.Entry) obj5).getKey());
                        }
                        listSubList.clear();
                        Set setDZ = p52.b2.DZ(p52.b2.CZ(arrayListCZ, arrayList6));
                        jsVarB.W.keySet().removeAll(setDZ);
                        jsVarB.BD.removeAll(setDZ);
                        jsVarB.BF.removeAll(setDZ);
                        jsVarB.BH.removeAll(setDZ);
                        jsVarB.BJ.keySet().removeAll(setDZ);
                        jsVarB.B5.removeAll(setDZ);
                        jsVarB.V.removeAll(setDZ);
                        Iterator it3 = linkedHashMap.entrySet().iterator();
                        while (it3.hasNext()) {
                            if (((Number) ((Map.Entry) it3.next()).getValue()).intValue() >= i24) {
                                it3.remove();
                            }
                        }
                        g9.f fVar = jsVarB.T;
                        Set set = setDZ;
                        Iterable iterableS = fVar.C.values().removeAll(set) | fVar.B.values().removeAll(set) ? p52.v.S(jsVarB.V()) : p52.b9.CF;
                        ArrayList arrayList7 = new ArrayList(p52.b3.B5(arrayListCZ, 10));
                        int size4 = arrayListCZ.size();
                        int i101 = 0;
                        while (i101 < size4) {
                            Object obj6 = arrayListCZ.get(i101);
                            i101++;
                            arrayList7.add(new dc0((String) obj6, true));
                        }
                        iterableCZ = p52.b2.CZ(p52.b2.CZ(arrayList7, jsVarB.X()), iterableS);
                    }
                }
            }
            it = iterableCZ.iterator();
        }
        while (it.hasNext()) {
            dd8 dd8Var = (dd8) it.next();
            q1 q1Var = this.G;
            zVar.CJ = str;
            zVar.CK = it;
            zVar.CH = true;
            if (q1Var.invoke(dd8Var, zVar) == bVar) {
                return bVar;
            }
        }
        hl hlVar = this.D.B3;
        if (hlVar.D != null) {
            hlVar.D = null;
            hlVar.C.invoke(null);
        }
        ArrayList arrayList8 = this.F;
        int size5 = arrayList8.size();
        int i102 = 0;
        int i103 = 0;
        while (true) {
            if (i103 >= size5) {
                i102 = -1;
                break;
            }
            Object obj7 = arrayList8.get(i103);
            i103++;
            if (p70.q.H(cd2.L((cc3) obj7), str)) {
                break;
            }
            i102++;
        }
        if (i102 >= 0) {
            ArrayList arrayList9 = this.F;
            p52.b7.BG(arrayList9.subList(i102, arrayList9.size()), new l(this, (byte) 11), true);
            this.L.invoke();
        }
        return p51.b2.B;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0302 A[PHI: r3 r4 r15
      0x0302: PHI (r3v10 boolean) = (r3v8 boolean), (r3v8 boolean), (r3v8 boolean), (r3v11 boolean) binds: [B:90:0x02d1, B:98:0x02e8, B:100:0x0300, B:15:0x00d7] A[DONT_GENERATE, DONT_INLINE]
      0x0302: PHI (r4v16 java.util.List) = (r4v13 java.util.List), (r4v13 java.util.List), (r4v13 java.util.List), (r4v18 java.util.List) binds: [B:90:0x02d1, B:98:0x02e8, B:100:0x0300, B:15:0x00d7] A[DONT_GENERATE, DONT_INLINE]
      0x0302: PHI (r15v11 j18.cc3) = (r15v8 j18.cc3), (r15v8 j18.cc3), (r15v8 j18.cc3), (r15v13 j18.cc3) binds: [B:90:0x02d1, B:98:0x02e8, B:100:0x0300, B:15:0x00d7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:103:0x0309  */
    /* JADX WARN: Code duplicated, block: B:105:0x0311  */
    /* JADX WARN: Code duplicated, block: B:107:0x0317  */
    /* JADX WARN: Code duplicated, block: B:109:0x031a  */
    /* JADX WARN: Code duplicated, block: B:113:0x0328  */
    /* JADX WARN: Code duplicated, block: B:116:0x0330  */
    /* JADX WARN: Code duplicated, block: B:118:0x0339  */
    /* JADX WARN: Code duplicated, block: B:120:0x0341  */
    /* JADX WARN: Code duplicated, block: B:124:0x0364  */
    /* JADX WARN: Code duplicated, block: B:126:0x0369  */
    /* JADX WARN: Code duplicated, block: B:132:0x038f  */
    /* JADX WARN: Code duplicated, block: B:134:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:145:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:160:0x0409 A[PHI: r3 r4 r5 r8 r15
      0x0409: PHI (r3v15 boolean) = (r3v12 boolean), (r3v14 boolean), (r3v14 boolean), (r3v14 boolean), (r3v16 boolean) binds: [B:148:0x03ca, B:154:0x03f3, B:156:0x03f9, B:157:0x03fb, B:380:0x0409] A[DONT_GENERATE, DONT_INLINE]
      0x0409: PHI (r4v23 java.util.List) = (r4v19 java.util.List), (r4v22 java.util.List), (r4v22 java.util.List), (r4v22 java.util.List), (r4v24 java.util.List) binds: [B:148:0x03ca, B:154:0x03f3, B:156:0x03f9, B:157:0x03fb, B:380:0x0409] A[DONT_GENERATE, DONT_INLINE]
      0x0409: PHI (r5v21 j18.cc0$b) = (r5v17 j18.cc0$b), (r5v20 j18.cc0$b), (r5v20 j18.cc0$b), (r5v20 j18.cc0$b), (r5v22 j18.cc0$b) binds: [B:148:0x03ca, B:154:0x03f3, B:156:0x03f9, B:157:0x03fb, B:380:0x0409] A[DONT_GENERATE, DONT_INLINE]
      0x0409: PHI (r8v15 p90.z) = (r8v11 p90.z), (r8v14 p90.z), (r8v14 p90.z), (r8v14 p90.z), (r8v17 p90.z) binds: [B:148:0x03ca, B:154:0x03f3, B:156:0x03f9, B:157:0x03fb, B:380:0x0409] A[DONT_GENERATE, DONT_INLINE]
      0x0409: PHI (r15v18 j18.cc3) = (r15v14 j18.cc3), (r15v17 j18.cc3), (r15v17 j18.cc3), (r15v17 j18.cc3), (r15v19 j18.cc3) binds: [B:148:0x03ca, B:154:0x03f3, B:156:0x03f9, B:157:0x03fb, B:380:0x0409] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:173:0x0431  */
    /* JADX WARN: Code duplicated, block: B:178:0x0456  */
    /* JADX WARN: Code duplicated, block: B:201:0x0509  */
    /* JADX WARN: Code duplicated, block: B:204:0x0510  */
    /* JADX WARN: Code duplicated, block: B:207:0x0517  */
    /* JADX WARN: Code duplicated, block: B:210:0x051e  */
    /* JADX WARN: Code duplicated, block: B:229:0x057c  */
    /* JADX WARN: Code duplicated, block: B:231:0x0584  */
    /* JADX WARN: Code duplicated, block: B:238:0x05a1 A[PHI: r3 r4 r15
      0x05a1: PHI (r3v18 boolean) = 
      (r3v0 boolean)
      (r3v0 boolean)
      (r3v0 boolean)
      (r3v0 boolean)
      (r3v0 boolean)
      (r3v0 boolean)
      (r3v0 boolean)
      (r3v0 boolean)
      (r3v0 boolean)
      (r3v0 boolean)
      (r3v0 boolean)
      (r3v0 boolean)
      (r3v10 boolean)
      (r3v10 boolean)
      (r3v12 boolean)
      (r3v15 boolean)
      (r3v19 boolean)
     binds: [B:233:0x058e, B:234:0x0590, B:236:0x0598, B:237:0x059a, B:218:0x054f, B:230:0x0582, B:231:0x0584, B:226:0x0572, B:228:0x057a, B:167:0x0421, B:169:0x0425, B:57:0x0203, B:125:0x0367, B:127:0x036b, B:131:0x038d, B:160:0x0409, B:403:0x05a1] A[DONT_GENERATE, DONT_INLINE]
      0x05a1: PHI (r4v27 java.util.List) = 
      (r4v0 java.util.List)
      (r4v0 java.util.List)
      (r4v0 java.util.List)
      (r4v0 java.util.List)
      (r4v0 java.util.List)
      (r4v0 java.util.List)
      (r4v0 java.util.List)
      (r4v0 java.util.List)
      (r4v0 java.util.List)
      (r4v0 java.util.List)
      (r4v0 java.util.List)
      (r4v0 java.util.List)
      (r4v16 java.util.List)
      (r4v16 java.util.List)
      (r4v19 java.util.List)
      (r4v23 java.util.List)
      (r4v28 java.util.List)
     binds: [B:233:0x058e, B:234:0x0590, B:236:0x0598, B:237:0x059a, B:218:0x054f, B:230:0x0582, B:231:0x0584, B:226:0x0572, B:228:0x057a, B:167:0x0421, B:169:0x0425, B:57:0x0203, B:125:0x0367, B:127:0x036b, B:131:0x038d, B:160:0x0409, B:403:0x05a1] A[DONT_GENERATE, DONT_INLINE]
      0x05a1: PHI (r15v22 j18.cc3) = 
      (r15v0 j18.cc3)
      (r15v0 j18.cc3)
      (r15v0 j18.cc3)
      (r15v0 j18.cc3)
      (r15v0 j18.cc3)
      (r15v0 j18.cc3)
      (r15v0 j18.cc3)
      (r15v0 j18.cc3)
      (r15v0 j18.cc3)
      (r15v0 j18.cc3)
      (r15v0 j18.cc3)
      (r15v0 j18.cc3)
      (r15v11 j18.cc3)
      (r15v11 j18.cc3)
      (r15v14 j18.cc3)
      (r15v18 j18.cc3)
      (r15v23 j18.cc3)
     binds: [B:233:0x058e, B:234:0x0590, B:236:0x0598, B:237:0x059a, B:218:0x054f, B:230:0x0582, B:231:0x0584, B:226:0x0572, B:228:0x057a, B:167:0x0421, B:169:0x0425, B:57:0x0203, B:125:0x0367, B:127:0x036b, B:131:0x038d, B:160:0x0409, B:403:0x05a1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:240:0x05ab  */
    /* JADX WARN: Code duplicated, block: B:244:0x05be A[Catch: all -> 0x05d3, TryCatch #2 {, blocks: (B:242:0x05ba, B:244:0x05be, B:246:0x05c4, B:248:0x05ce, B:253:0x05d6, B:254:0x05e7, B:256:0x05ef, B:258:0x0608, B:260:0x0615, B:262:0x061f, B:263:0x0623, B:265:0x0629, B:268:0x062e, B:270:0x0640, B:271:0x065a, B:272:0x0663, B:274:0x066f, B:275:0x067f, B:276:0x0687, B:278:0x068d, B:280:0x06a4, B:282:0x06ab, B:284:0x06c3, B:286:0x06c7, B:287:0x06ca, B:288:0x06cb, B:289:0x06d4, B:291:0x06e6, B:295:0x06f9), top: B:379:0x05ba }] */
    /* JADX WARN: Code duplicated, block: B:295:0x06f9 A[Catch: all -> 0x05d3, TRY_ENTER, TRY_LEAVE, TryCatch #2 {, blocks: (B:242:0x05ba, B:244:0x05be, B:246:0x05c4, B:248:0x05ce, B:253:0x05d6, B:254:0x05e7, B:256:0x05ef, B:258:0x0608, B:260:0x0615, B:262:0x061f, B:263:0x0623, B:265:0x0629, B:268:0x062e, B:270:0x0640, B:271:0x065a, B:272:0x0663, B:274:0x066f, B:275:0x067f, B:276:0x0687, B:278:0x068d, B:280:0x06a4, B:282:0x06ab, B:284:0x06c3, B:286:0x06c7, B:287:0x06ca, B:288:0x06cb, B:289:0x06d4, B:291:0x06e6, B:295:0x06f9), top: B:379:0x05ba }] */
    /* JADX WARN: Code duplicated, block: B:300:0x0706  */
    /* JADX WARN: Code duplicated, block: B:305:0x072e A[PHI: r3 r4 r15
      0x072e: PHI (r3v21 boolean) = (r3v18 boolean), (r3v22 boolean) binds: [B:239:0x05a9, B:399:0x072e] A[DONT_GENERATE, DONT_INLINE]
      0x072e: PHI (r4v31 java.util.List) = (r4v27 java.util.List), (r4v32 java.util.List) binds: [B:239:0x05a9, B:399:0x072e] A[DONT_GENERATE, DONT_INLINE]
      0x072e: PHI (r15v26 j18.cc3) = (r15v22 j18.cc3), (r15v27 j18.cc3) binds: [B:239:0x05a9, B:399:0x072e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:308:0x0749  */
    /* JADX WARN: Code duplicated, block: B:310:0x0753  */
    /* JADX WARN: Code duplicated, block: B:319:0x0789  */
    /* JADX WARN: Code duplicated, block: B:322:0x0795  */
    /* JADX WARN: Code duplicated, block: B:324:0x07a5  */
    /* JADX WARN: Code duplicated, block: B:326:0x07ab  */
    /* JADX WARN: Code duplicated, block: B:329:0x07b5  */
    /* JADX WARN: Code duplicated, block: B:331:0x07bf  */
    /* JADX WARN: Code duplicated, block: B:333:0x07ca  */
    /* JADX WARN: Code duplicated, block: B:347:0x0833  */
    /* JADX WARN: Code duplicated, block: B:349:0x083d  */
    /* JADX WARN: Code duplicated, block: B:351:0x0844  */
    /* JADX WARN: Code duplicated, block: B:360:0x0860  */
    /* JADX WARN: Code duplicated, block: B:362:0x0863  */
    /* JADX WARN: Code duplicated, block: B:365:0x086a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:366:0x086c  */
    /* JADX WARN: Code duplicated, block: B:375:0x03cc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:379:0x05ba A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:386:0x087d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:388:0x07e8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:390:0x078d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:400:0x087d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:402:? A[LOOP:2: B:298:0x0700->B:402:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:404:0x043b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:405:0x0470 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:406:0x0526 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:407:0x087d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:408:0x048a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:410:0x042b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:411:0x042b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:412:0x042b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:415:0x046c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:418:0x04af A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:419:? A[LOOP:5: B:185:0x049a->B:419:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:420:? A[LOOP:6: B:186:0x04a9->B:420:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:421:0x04c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:422:? A[LOOP:7: B:189:0x04b3->B:422:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:423:? A[LOOP:8: B:190:0x04c2->B:423:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:424:0x04e1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:425:? A[LOOP:9: B:193:0x04cc->B:425:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:426:? A[LOOP:10: B:194:0x04db->B:426:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:427:0x04fa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:428:? A[LOOP:11: B:197:0x04e5->B:428:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:429:? A[LOOP:12: B:198:0x04f4->B:429:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:451:0x087d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:453:? A[LOOP:19: B:50:0x01d9->B:453:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x01df  */
    /* JADX WARN: Code duplicated, block: B:89:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:91:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:97:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:99:0x02ea  */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x03ea, code lost:
    
        if (C(r6, new i82.z(r14, r18, 14)) == r17) goto L372;
     */
    /* JADX WARN: Code restructure failed: missing block: B:312:0x0774, code lost:
    
        if (r6.invoke(r8, r18) != r17) goto L313;
     */
    /* JADX WARN: Code restructure failed: missing block: B:371:0x087b, code lost:
    
        if (r5 == r17) goto L372;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x01c9, code lost:
    
        if (r4.invoke(r15, r1, r18) != r17) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0227, code lost:
    
        if (p51.b2.B != r17) goto L62;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:132:0x038f, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:360:0x0860, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v26, types: [p52.b9] */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v28, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r5v33, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v34, types: [p52.b9] */
    /* JADX WARN: Type inference failed for: r5v35, types: [p52.b9] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:312:0x0774 -> B:313:0x0776). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object D(j18.cc3 r15, java.lang.String r16, boolean r17, i97.nf r18) {
        /*
            Method dump skipped, instruction units count: 2206
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j10.mm.D(j18.cc3, java.lang.String, boolean, i97.nf):java.lang.Object");
    }
}
