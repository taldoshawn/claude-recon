package e32;

import android.content.ClipData;
import android.net.Uri;
import android.os.Trace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b7 implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;
    public final /* synthetic */ Object CH;

    public /* synthetic */ b7(List list, d08.bg bgVar, e48.c1 c1Var) {
        this.CF = (byte) 24;
        this.CG = list;
        this.CH = bgVar;
    }

    /* JADX WARN: Code duplicated, block: B:125:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:162:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:187:0x0415  */
    /* JADX WARN: Code duplicated, block: B:189:0x041c  */
    /* JADX WARN: Code duplicated, block: B:64:0x01c1  */
    /* JADX WARN: Instruction removed from duplicated block: B:187:0x0415, please report this as an issue */
    @Override // p69.g
    public final Object invoke(Object obj) {
        long jLongValue;
        boolean z;
        boolean z8;
        Object lVar;
        boolean z10;
        rn rnVar;
        boolean z11;
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        Object obj2 = this.CH;
        Object obj3 = this.CG;
        byte b44 = 0;
        byte b56 = 1;
        switch (b) {
            case 0:
                p70.b6 b6Var = (p70.b6) obj3;
                p70.b7 b7Var = (p70.b7) obj2;
                Long l = (Long) obj;
                long jLongValue2 = l.longValue();
                Long l52 = (Long) b7Var.CF;
                if (l52 != null) {
                    jLongValue = l52.longValue();
                } else {
                    b7Var.CF = l;
                    jLongValue = jLongValue2;
                }
                b6Var.CF = jLongValue2 - jLongValue;
                return b2Var;
            case 1:
                ((Boolean) obj).getClass();
                ((p69.b) obj3).invoke();
                ((c) obj2).D.invoke();
                return b2Var;
            case 2:
                k0 k0Var = (k0) obj2;
                r4 r4Var = (r4) obj;
                if (((k53.f) obj3).G(r4Var, false)) {
                    k0Var.B98(r4Var);
                }
                return b2Var;
            case 3:
                e37.j jVar = (e37.j) obj3;
                p70.b2 b2Var2 = (p70.b2) obj2;
                e37.j jVar2 = (e37.j) obj;
                String str = jVar2.N;
                if (str != null) {
                    String str2 = jVar.N;
                    if (str2 != null ? str.equals(str2) : false) {
                        z = d72.rt.BF(jVar2, jVar);
                    }
                } else if (d72.rt.BF(jVar2, jVar)) {
                }
                b2Var2.CF = z;
                return Boolean.valueOf(z);
            case 4:
                k0 k0Var2 = (k0) obj3;
                k0.PB(k0Var2, false, new e04.q(k0Var2, (Boolean) obj2, (String) obj, (byte) 21), 3);
                k0Var2.PH(k0.PN(k0Var2, k0Var2.V6(), 2));
                return b2Var;
            case 5:
                e37.j jVar3 = (e37.j) obj3;
                String str3 = ((e37.j) obj).N;
                if (str3 != null ? str3.equals(((hn) ((b09.t) obj2).CF).C) : false) {
                    return jVar3;
                }
                return null;
            case 6:
                String str4 = (String) obj3;
                p70.b7 b7Var2 = (p70.b7) obj2;
                String str5 = ((e37.j) obj).N;
                boolean zEquals = str5 != null ? str5.equals(str4) : false;
                if (b7Var2.CF == null) {
                    b7Var2.CF = Boolean.valueOf(zEquals);
                }
                return Boolean.valueOf(zEquals);
            case 7:
                e37.j jVar4 = (e37.j) obj2;
                e37.j jVar5 = (e37.j) obj;
                if (((e37.j) obj3) == null && jVar5.N == null) {
                    z8 = p70.q.H(jVar5.D, jVar4.D);
                }
                return Boolean.valueOf(z8);
            case 8:
                k0 k0Var3 = (k0) obj3;
                j63.b1 b1Var = (j63.b1) obj2;
                List list = (List) obj;
                k0Var3.getClass();
                String strD = j63.z.D(list);
                if (strD != null) {
                    k0Var3.RB();
                    k0Var3.RX.D(new d52.cn((Object) k0Var3, (Object) new g9(k0Var3, strD, (byte) 1), (Object) new e00.cj((Object) k0Var3, (Object) strD, (Object) list, (Object) b1Var, (byte) 18), false, (byte) 21));
                    if (!(k0Var3.RK instanceof j63.c1)) {
                        k0Var3.NX = p79.x.FG(k0Var3.BC6()).toString();
                    }
                }
                return b2Var;
            case 9:
                rb rbVar = (rb) obj3;
                h9.cf cfVar = rbVar.B;
                cfVar.P(cfVar.N() + 1);
                kc kcVar = new kc((k53.f) obj2, (byte) 0);
                rbVar.C.add(kcVar);
                return new d71.n4((Object) rbVar, (Object) new gf(rbVar, kcVar, (byte) 5), (byte) 15);
            case 10:
                e33.bj bjVar = (e33.bj) obj3;
                e33.bh bhVar = (e33.bh) obj2;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                if (bjVar.M()) {
                    bjVar.P(false);
                    if (!zBooleanValue) {
                        bhVar.C.invoke();
                    }
                }
                return b2Var;
            case 11:
                k61.h hVar = (k61.h) obj3;
                ((Long) obj).getClass();
                k61.cm cmVarB9 = hVar.B9(((e33.j) obj2).C);
                if (cmVarB9 != null) {
                    if (!hVar.B7(cmVarB9)) {
                        cmVarB9 = null;
                    }
                    if (cmVarB9 != null) {
                        hVar.L(cmVarB9);
                        return cmVarB9;
                    }
                }
                return null;
            case 12:
                e33.bm bmVar = (e33.bm) obj3;
                k61.cw cwVar = (k61.cw) obj2;
                e33.bj bjVar2 = bmVar.K3;
                if (!((Boolean) bjVar2.K.getValue()).booleanValue()) {
                    try {
                        lVar = m3.d.V(bmVar);
                    } catch (Throwable th) {
                        lVar = new p51.l(th);
                    }
                    if (lVar instanceof p51.l) {
                        lVar = null;
                    }
                    m1.bh bhVar2 = (m1.bh) lVar;
                    z10 = cwVar.B.B8(bhVar2 != null ? m1.x.H(bhVar2, true) : null);
                    break;
                }
                bjVar2.L = z10;
                e33.bj bjVar3 = bmVar.K3;
                if (bjVar3.L) {
                    bjVar3.N(true);
                    p90.cx cxVar = bmVar.K5;
                    if (cxVar != null) {
                        cxVar.J(null);
                    }
                    bmVar.K5 = p90.b9.BF(bmVar.F5(), null, 0, new e33.bl(bmVar, b44), 3);
                }
                return b2Var;
            case 13:
                m4.dm dmVar = (m4.dm) obj2;
                String str6 = (String) obj;
                if (((z9.x) obj3).C() != z9.w.CF) {
                    dmVar.B(str6);
                }
                return b2Var;
            case 14:
                e38.hl hlVar = (e38.hl) obj3;
                e38.bj bjVar4 = (e38.bj) obj2;
                Float f = (Float) obj;
                if (f == null && hlVar != null) {
                    hlVar.F();
                }
                if (f == null || f.floatValue() >= 1.0f) {
                    f = null;
                }
                bjVar4.RX(f);
                return b2Var;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                Float f22 = (Float) obj;
                f22.getClass();
                e38.gh ghVar = (e38.gh) ((Map) ((e38.gn) obj3).T.get()).get(((h43.h) obj2).B);
                if (ghVar != null) {
                    ghVar.C.invoke(f22);
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                Integer num = (Integer) obj3;
                rp rpVar = (rp) obj2;
                c42.g gVar = (c42.g) obj;
                if (num != null) {
                    gVar.P(num.intValue());
                }
                if (rpVar != null && (rnVar = rpVar.W) != null) {
                    rnVar.invoke(gVar);
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                n1.b9 b9Var = (n1.b9) obj;
                n1.b6.B4((String) obj3, b9Var);
                Float fSV = ((e38.bf) ((e38.bh) obj2)).SV();
                n1.b6.BJ(b9Var, fSV != null ? new n1.q(fSV.floatValue(), 0, new p76.f(0.0f, 1.0f)) : n1.q.F);
                return b2Var;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                ((e39.b1) obj3).CF.getMainExecutor().execute(new b16.v((e36.d0) obj2, ((Boolean) obj).booleanValue(), b56));
                return b2Var;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                g92.ck ckVar = (g92.ck) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                Uri uri = ((ClipData.Item) obj).getUri();
                if (uri != null) {
                    Uri uriB = ckVar.B(uri);
                    if (uriB == null) {
                        uriB = null;
                    } else {
                        arrayList.add(uriB);
                    }
                    z11 = true;
                    if (uriB == null && ckVar.D(uri) && ckVar.D(g72.l.Q(uri))) {
                        z11 = false;
                    }
                } else {
                    z11 = false;
                }
                return Boolean.valueOf(z11);
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                m1.bh bhVar3 = (m1.bh) obj;
                ((e40.l) obj3).B.put(new k32.d7((String) obj2), Float.valueOf(Float.intBitsToFloat((int) (m1.x.W(bhVar3) & 4294967295L)) + (((int) (bhVar3.P() & 4294967295L)) / 2.0f)));
                return b2Var;
            case 21:
                e41.c cVar = (e41.c) obj3;
                p69.b bVar = (p69.b) obj2;
                p69.b bVar2 = (p69.b) obj;
                h9.cj cjVar = cVar.F;
                boolean z12 = false;
                if (((e41.x) cjVar.getValue()) == e41.x.CF) {
                    cjVar.setValue(e41.x.CG);
                    p90.b9.BF(cVar.D, null, 0, new e28.w((Object) cVar, (Object) bVar2, (byte) 25), 3);
                    z12 = true;
                }
                if (z12) {
                    bVar.invoke();
                }
                return Boolean.valueOf(z12);
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                Integer num2 = (Integer) obj;
                int iIntValue = num2.intValue();
                ((p69.g) obj3).invoke(num2);
                ((e28.b7) obj2).B(iIntValue);
                return b2Var;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                m1.d1 d1Var = (m1.d1) obj;
                m1.d1.B5(d1Var, (m1.d2) obj3, 0, d1Var.BX(e46.p.K), new d52.cb((h9.dq) obj2, (byte) 11), 4);
                return b2Var;
            case 24:
                d08.bg bgVar = (d08.bg) obj2;
                return d08.bx.BD((List) obj3, (String) obj, bgVar.JZ, bgVar.B38(), bgVar.KJ, e48.c1.W(bgVar));
            case 25:
                e48.c1 c1Var = (e48.c1) obj3;
                String str7 = (String) obj2;
                c22.bk bkVar = (c22.bk) obj;
                e48.z zVar = c1Var.H;
                String str8 = c1Var.B;
                e48.c0 c0Var = c1Var.C5;
                List list2 = (List) d98.fq.D(str8, zVar.B);
                List list3 = p52.b9.CF;
                if (list2 == null) {
                    list2 = list3;
                }
                if (!list2.isEmpty()) {
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        if (((e48.c0) it.next()) == c0Var) {
                            AtomicReference atomicReference = zVar.D;
                            while (true) {
                                Object obj4 = atomicReference.get();
                                Map mapBL = p52.bk.BL((Map) obj4, new p51.k(new k32.bp(str8), bkVar));
                                do {
                                    if (atomicReference.compareAndSet(obj4, mapBL)) {
                                        LinkedHashMap linkedHashMap = zVar.C;
                                        k32.bp bpVar = new k32.bp(str8);
                                        List list4 = (List) d98.fq.D(str8, linkedHashMap);
                                        if (list4 != null) {
                                            list3 = list4;
                                        }
                                        ArrayList arrayList2 = new ArrayList();
                                        for (Object obj5 : list3) {
                                            e48.w wVar = (e48.w) obj5;
                                            if (wVar.B != c0Var || !p70.q.H(wVar.C, str7)) {
                                                arrayList2.add(obj5);
                                            }
                                        }
                                        linkedHashMap.put(bpVar, p52.b2.D0(arrayList2, new e48.w(c0Var, str7, bkVar.C)));
                                    }
                                } while (atomicReference.get() == obj4);
                            }
                        }
                    }
                }
                return b2Var;
            case 26:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                ((e00.dz) obj3).invoke((e81.gr) obj2, bool);
                return b2Var;
            case 27:
                g16.b2 b2Var3 = (g16.b2) obj3;
                return new e50.c0((e81.f7) b2Var3.G(e81.f7.class, null), (g12.j) b2Var3.G(g12.j.class, null), (k61.c) obj2);
            case 28:
                e52.b2 b2Var4 = (e52.b2) obj3;
                k6.f fVar = (k6.f) obj;
                e52.bz bzVar = b2Var4.C;
                float fFloatValue = ((Number) ((p69.b) obj2).invoke()).floatValue();
                e52.p pVar = b2Var4.D;
                boolean z13 = b2Var4.F;
                float f59 = b2Var4.G;
                bzVar.getClass();
                Trace.beginSection("com.anthropic.claude.chat.replyFills.draw");
                try {
                    bzVar.C(fVar, fFloatValue, pVar, z13, f59);
                    return b2Var;
                } finally {
                    Trace.endSection();
                }
            default:
                d2.cc ccVar = e52.cx.B;
                ((h9.c6) obj2).setValue(Boolean.FALSE);
                ((m1.d1) obj).Q((m1.d2) obj3, 0, 0, 0.0f);
                return b2Var;
        }
    }

    public /* synthetic */ b7(Object obj, Object obj2, byte b) {
        this.CF = b;
        this.CG = obj;
        this.CH = obj2;
    }
}
