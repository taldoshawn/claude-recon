package d38;

import android.content.ContentResolver;
import android.content.Context;
import android.graphics.drawable.Icon;
import d54.ss;
import d55.hz;
import d72.nx;
import d89.lg;
import d98.ch4;
import d98.mm;
import d98.qn;
import d98.qz;
import d98.r7;
import d98.rl;
import e32.k0;
import e32.pp;
import f16.ng;
import f16.p6;
import f34.j5;
import f34.t3;
import j18.b01;
import j18.d15;
import j18.m8;
import j18.mf;
import j18.xn;
import j83.s6;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import m90.jk;
import okhttp3.OkHttpClient;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes3.dex */
public final class l extends g51.g implements p69.j {
    public final /* synthetic */ byte CJ;
    public final /* synthetic */ Object CK;
    public final /* synthetic */ Object CL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(String str, d79.m mVar) {
        super(2, null);
        this.CJ = (byte) 7;
        this.CK = str;
        this.CL = mVar;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x020d  */
    /* JADX WARN: Code duplicated, block: B:107:0x0234  */
    /* JADX WARN: Code duplicated, block: B:110:0x0246  */
    /* JADX WARN: Code duplicated, block: B:111:0x024e  */
    /* JADX WARN: Code duplicated, block: B:113:0x025c  */
    /* JADX WARN: Code duplicated, block: B:115:0x0281  */
    /* JADX WARN: Code duplicated, block: B:116:0x0282  */
    /* JADX WARN: Code duplicated, block: B:119:0x0290  */
    /* JADX WARN: Code duplicated, block: B:120:0x0293  */
    /* JADX WARN: Code duplicated, block: B:127:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:131:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:133:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:138:0x0309  */
    /* JADX WARN: Code duplicated, block: B:141:0x032a A[LOOP:6: B:139:0x0324->B:141:0x032a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:152:0x00b5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:157:0x010a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:0x00fc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:162:0x0183 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:164:0x0175 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:167:0x0227 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:168:0x021a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:169:0x01b9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:175:0x02f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:21:0x0064  */
    /* JADX WARN: Code duplicated, block: B:23:0x0070  */
    /* JADX WARN: Code duplicated, block: B:26:0x007c  */
    /* JADX WARN: Code duplicated, block: B:28:0x0085  */
    /* JADX WARN: Code duplicated, block: B:30:0x008a  */
    /* JADX WARN: Code duplicated, block: B:32:0x008f  */
    /* JADX WARN: Code duplicated, block: B:35:0x0093 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x0095  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:61:0x0102  */
    /* JADX WARN: Code duplicated, block: B:67:0x017b  */
    /* JADX WARN: Code duplicated, block: B:73:0x019c  */
    /* JADX WARN: Code duplicated, block: B:75:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:77:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:79:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:82:0x01b7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:90:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:93:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:95:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:97:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:99:0x020a  */
    /* JADX WARN: Instruction removed from duplicated block: B:113:0x025c, please report this as an issue */
    private final Object K(Object obj) throws Throwable {
        b15.n nVar;
        e48.b bVar;
        long j;
        LinkedHashMap linkedHashMap;
        Object it;
        Iterator it2;
        Iterator it3;
        Boolean boolValueOf;
        Object arrayList;
        long j30;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayListCZ;
        int size;
        long length;
        int i;
        long j60;
        long j68;
        int iMin;
        i03.z zVar;
        byte b;
        String str;
        Object lVar;
        p51.k kVar;
        long length2;
        Object obj2;
        Number number;
        Number number2;
        e48.r rVar;
        q41.bh bhVar;
        byte b44;
        long length3;
        i03.bc_ bc_Var = (i03.bc_) this.CH;
        p51.j.F(obj);
        e48.c1 c1Var = (e48.c1) this.CL;
        d08.bg bgVar = (d08.bg) this.CK;
        String str2 = bgVar.JZ;
        String str3 = bgVar.K0;
        List<i03.z> list = bc_Var.B;
        int i24 = c1Var.C9;
        boolean z = true;
        if (i24 != 1) {
            z = false;
            if (i24 != 2 && i24 != 3 && i24 != 4) {
                throw null;
            }
        }
        if (z && !c1Var.BW.contains(new k32.fm(str3))) {
            e48.h hVar = c1Var.BV;
            hVar.getClass();
            e48.d dVar = new e48.d(str2, str3);
            j4.b1 b1Var = hVar.D;
            e48.f fVar = (e48.f) b1Var.get(dVar);
            e32.fm fmVar = hVar.B;
            if (!((Boolean) fmVar.invoke()).booleanValue()) {
                if (((Boolean) fmVar.invoke()).booleanValue()) {
                    j30 = 0;
                    while (r16.hasNext()) {
                        b44 = -1;
                        if (zVar != null) {
                            b44 = 0;
                            if (!(zVar instanceof i03.z.c)) {
                                b44 = -2;
                                if (zVar instanceof i03.z.b) {
                                    b44 = 1;
                                }
                            }
                        }
                        if (b44 != -1) {
                            o80.k.X();
                            return null;
                        }
                        if (b44 != 0) {
                            i03.z.b bVar2 = (i03.z.b) zVar;
                            length3 = ((long) bVar2.B.length()) + ((long) bVar2.C.length());
                        } else {
                            length3 = ((i03.z.c) zVar).B.length();
                        }
                        j30 += length3 + 25;
                    }
                    if (j30 <= 917504) {
                        rVar = new e48.r();
                        bhVar = new q41.bh(rVar);
                        q14.w wVar = e48.h.H;
                        c84.g8 g8VarB = e48.j.B(str2, list, str3);
                        b64.q qVar = wVar.C;
                        jk.BP(wVar, g51.p.B(c84.g8.class), g8VarB, bhVar);
                        bhVar.close();
                        th = null;
                        if (th == null) {
                            throw th;
                        }
                        j30 = rVar.CF;
                    }
                    if (j30 <= 917504) {
                        throw new IllegalArgumentException(("Refused model context for tool call " + str3 + ": at least " + j30 + " bytes as JSON, over the 917504-byte limit for one view; its earlier report is kept.").toString());
                    }
                    arrayList2 = new ArrayList();
                    while (r16.hasNext()) {
                        if (obj instanceof i03.z.c) {
                            arrayList2.add(obj);
                        }
                    }
                    String strC9 = p52.b2.C9(arrayList2, "\n", null, null, new e38.dv((byte) 23), 30);
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    i03.z.c cVar = new i03.z.c(p79.b5.C1(p79.b5.C1(new q14.b4(linkedHashMap2).toString(), "\u2028", "\\u2028", false), "\u2029", "\\u2029", false));
                    i02.c4 c4Var = i02.c5.B;
                    List listS = p52.v.S(cVar);
                    arrayList3 = new ArrayList();
                    while (r16.hasNext()) {
                        if (obj instanceof i03.z.b) {
                            arrayList3.add(obj);
                        }
                    }
                    arrayListCZ = p52.b2.CZ(listS, arrayList3);
                    size = arrayListCZ.size();
                    length = 0;
                    i = 0;
                    j60 = 0;
                    while (i < size) {
                        Object obj3 = arrayListCZ.get(i);
                        i++;
                        zVar = (i03.z) obj3;
                        b = -1;
                        if (zVar != null) {
                            b = 0;
                            if (!(zVar instanceof i03.z.c)) {
                                b = -2;
                                if (zVar instanceof i03.z.b) {
                                    b = 1;
                                }
                            }
                        }
                        if (b != -1) {
                            o80.k.X();
                            return null;
                        }
                        if (b != 0) {
                            str = ((i03.z.b) zVar).B;
                            lVar = (p51.k) i02.c5.B.invoke(str);
                            if (lVar instanceof p51.l) {
                                lVar = null;
                            }
                            kVar = (p51.k) lVar;
                            if (kVar != null) {
                                obj2 = kVar.CG;
                                number = (Number) kVar.CF;
                                if (number.intValue() > 0) {
                                    number2 = (Number) obj2;
                                    if (number2.intValue() > 0) {
                                        length2 = (((long) Math.ceil(number.doubleValue() / 28.0d)) * ((long) Math.ceil(number2.doubleValue() / 28.0d))) + 2;
                                        if (length2 > 2147483647L) {
                                            length2 = 2147483647L;
                                        }
                                    } else {
                                        length2 = ((long) (((double) str.length()) / 4.5d)) + 2;
                                    }
                                } else {
                                    length2 = ((long) (((double) str.length()) / 4.5d)) + 2;
                                }
                            } else {
                                length2 = ((long) (((double) str.length()) / 4.5d)) + 2;
                            }
                            j60 += length2;
                        } else {
                            length += (long) p79.b5.BT(((i03.z.c) zVar).B).length;
                        }
                    }
                    j68 = ((long) (length / 4.5d)) + j60;
                    if (j68 > 2147483647L) {
                        j68 = 2147483647L;
                    }
                    iMin = Math.min((int) j68, 2147483631) + 16;
                    i02.c4 c4Var2 = i02.c5.B;
                    if (iMin <= 17600) {
                        p99.d.B5(j7.b.T(iMin, "Model context for tool call ", str3, " is ~", " tokens as Claude reads it, over the limit of 17600 tokens."));
                        return null;
                    }
                    nVar = new b15.n(iMin, (int) j30, (byte) 2);
                } else {
                    nVar = new b15.n(0, 0, (byte) 2);
                }
                long j90 = hVar.F + 1;
                hVar.F = j90;
                if (fVar == null) {
                    bVar = e48.b.CF;
                } else {
                    bVar = fVar.K3;
                    if (bVar == e48.b.CH) {
                        bVar = e48.b.CG;
                    }
                }
                int i39 = nVar.C;
                int i100 = nVar.D;
                j = j90;
                if (fVar != null) {
                    j = fVar.K2;
                }
                b1Var.put(dVar, new e48.f(list, i39, i100, j90, j, bVar));
                j4.t tVar = b1Var.CG;
                linkedHashMap = new LinkedHashMap();
                it = tVar.iterator();
                while (((j4.bb) it).hasNext()) {
                    Object next = ((j4.b9) it).next();
                    boolValueOf = Boolean.valueOf(((e48.f) ((Map.Entry) next).getValue()).JX.isEmpty());
                    arrayList = linkedHashMap.get(boolValueOf);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        linkedHashMap.put(boolValueOf, arrayList);
                    }
                    ((List) arrayList).add(next);
                }
                it2 = linkedHashMap.values().iterator();
                while (it2.hasNext()) {
                    it3 = p52.b2.BT(p52.b2.DD((List) it2.next(), new b69.t((byte) 27)), 64).iterator();
                    while (it3.hasNext()) {
                        b1Var.remove(((Map.Entry) it3.next()).getKey());
                    }
                }
            } else if (!p70.q.H(fVar != null ? fVar.JX : null, list)) {
                if (((Boolean) fmVar.invoke()).booleanValue()) {
                    j30 = 0;
                    for (i03.z zVar2 : list) {
                        b44 = -1;
                        if (zVar2 != null) {
                            b44 = 0;
                            if (!(zVar2 instanceof i03.z.c)) {
                                b44 = -2;
                                if (zVar2 instanceof i03.z.b) {
                                    b44 = 1;
                                }
                            }
                        }
                        if (b44 != -1) {
                            o80.k.X();
                            return null;
                        }
                        if (b44 != 0) {
                            i03.z.b bVar3 = (i03.z.b) zVar2;
                            length3 = ((long) bVar3.B.length()) + ((long) bVar3.C.length());
                        } else {
                            length3 = ((i03.z.c) zVar2).B.length();
                        }
                        j30 += length3 + 25;
                    }
                    if (j30 <= 917504) {
                        rVar = new e48.r();
                        bhVar = new q41.bh(rVar);
                        try {
                            q14.w wVar2 = e48.h.H;
                            c84.g8 g8VarB2 = e48.j.B(str2, list, str3);
                            b64.q qVar2 = wVar2.C;
                            jk.BP(wVar2, g51.p.B(c84.g8.class), g8VarB2, bhVar);
                            try {
                                bhVar.close();
                                th = null;
                            } catch (Throwable th) {
                                th = th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            try {
                                bhVar.close();
                            } catch (Throwable th3) {
                                l58.b.C(th, th3);
                            }
                        }
                        if (th == null) {
                            throw th;
                        }
                        j30 = rVar.CF;
                    }
                    if (j30 <= 917504) {
                        throw new IllegalArgumentException(("Refused model context for tool call " + str3 + ": at least " + j30 + " bytes as JSON, over the 917504-byte limit for one view; its earlier report is kept.").toString());
                    }
                    arrayList2 = new ArrayList();
                    for (Object obj4 : list) {
                        if (obj4 instanceof i03.z.c) {
                            arrayList2.add(obj4);
                        }
                    }
                    String strC10 = p52.b2.C9(arrayList2, "\n", null, null, new e38.dv((byte) 23), 30);
                    LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                    i03.z.c cVar2 = new i03.z.c(p79.b5.C1(p79.b5.C1(new q14.b4(linkedHashMap3).toString(), "\u2028", "\\u2028", false), "\u2029", "\\u2029", false));
                    i02.c4 c4Var3 = i02.c5.B;
                    List listS2 = p52.v.S(cVar2);
                    arrayList3 = new ArrayList();
                    for (Object obj5 : list) {
                        if (obj5 instanceof i03.z.b) {
                            arrayList3.add(obj5);
                        }
                    }
                    arrayListCZ = p52.b2.CZ(listS2, arrayList3);
                    size = arrayListCZ.size();
                    length = 0;
                    i = 0;
                    j60 = 0;
                    while (i < size) {
                        Object obj6 = arrayListCZ.get(i);
                        i++;
                        zVar = (i03.z) obj6;
                        b = -1;
                        if (zVar != null) {
                            b = 0;
                            if (!(zVar instanceof i03.z.c)) {
                                b = -2;
                                if (zVar instanceof i03.z.b) {
                                    b = 1;
                                }
                            }
                        }
                        if (b != -1) {
                            o80.k.X();
                            return null;
                        }
                        if (b != 0) {
                            str = ((i03.z.b) zVar).B;
                            try {
                                lVar = (p51.k) i02.c5.B.invoke(str);
                            } catch (Throwable th4) {
                                lVar = new p51.l(th4);
                            }
                            if (lVar instanceof p51.l) {
                                lVar = null;
                            }
                            kVar = (p51.k) lVar;
                            if (kVar != null) {
                                obj2 = kVar.CG;
                                number = (Number) kVar.CF;
                                if (number.intValue() > 0) {
                                    number2 = (Number) obj2;
                                    if (number2.intValue() > 0) {
                                        length2 = (((long) Math.ceil(number.doubleValue() / 28.0d)) * ((long) Math.ceil(number2.doubleValue() / 28.0d))) + 2;
                                        if (length2 > 2147483647L) {
                                            length2 = 2147483647L;
                                        }
                                    } else {
                                        length2 = ((long) (((double) str.length()) / 4.5d)) + 2;
                                    }
                                } else {
                                    length2 = ((long) (((double) str.length()) / 4.5d)) + 2;
                                }
                            } else {
                                length2 = ((long) (((double) str.length()) / 4.5d)) + 2;
                            }
                            j60 += length2;
                        } else {
                            length += (long) p79.b5.BT(((i03.z.c) zVar).B).length;
                        }
                    }
                    j68 = ((long) (length / 4.5d)) + j60;
                    if (j68 > 2147483647L) {
                        j68 = 2147483647L;
                    }
                    iMin = Math.min((int) j68, 2147483631) + 16;
                    i02.c4 c4Var4 = i02.c5.B;
                    if (iMin <= 17600) {
                        p99.d.B5(j7.b.T(iMin, "Model context for tool call ", str3, " is ~", " tokens as Claude reads it, over the limit of 17600 tokens."));
                        return null;
                    }
                    nVar = new b15.n(iMin, (int) j30, (byte) 2);
                } else {
                    nVar = new b15.n(0, 0, (byte) 2);
                }
                long j910 = hVar.F + 1;
                hVar.F = j910;
                if (fVar == null) {
                    bVar = e48.b.CF;
                } else {
                    bVar = fVar.K3;
                    if (bVar == e48.b.CH && !list.equals(fVar.JX)) {
                        bVar = e48.b.CG;
                    }
                }
                int i310 = nVar.C;
                int i101 = nVar.D;
                j = j910;
                if (fVar != null) {
                    j = fVar.K2;
                }
                b1Var.put(dVar, new e48.f(list, i310, i101, j910, j, bVar));
                j4.t tVar2 = b1Var.CG;
                linkedHashMap = new LinkedHashMap();
                it = tVar2.iterator();
                while (((j4.bb) it).hasNext()) {
                    Object next2 = ((j4.b9) it).next();
                    boolValueOf = Boolean.valueOf(((e48.f) ((Map.Entry) next2).getValue()).JX.isEmpty());
                    arrayList = linkedHashMap.get(boolValueOf);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        linkedHashMap.put(boolValueOf, arrayList);
                    }
                    ((List) arrayList).add(next2);
                }
                it2 = linkedHashMap.values().iterator();
                while (it2.hasNext()) {
                    it3 = p52.b2.BT(p52.b2.DD((List) it2.next(), new b69.t((byte) 27)), 64).iterator();
                    while (it3.hasNext()) {
                        b1Var.remove(((Map.Entry) it3.next()).getKey());
                    }
                }
            }
        }
        return p51.b2.B;
    }

    /* JADX WARN: Code duplicated, block: B:114:0x041e  */
    /* JADX WARN: Code duplicated, block: B:119:0x043d  */
    /* JADX WARN: Code duplicated, block: B:124:0x045a  */
    /* JADX WARN: Code duplicated, block: B:126:0x0464  */
    /* JADX WARN: Code duplicated, block: B:129:0x0474  */
    /* JADX WARN: Code duplicated, block: B:134:0x0481  */
    /* JADX WARN: Code duplicated, block: B:138:0x049c  */
    /* JADX WARN: Code duplicated, block: B:149:0x04cf  */
    /* JADX WARN: Code duplicated, block: B:152:0x04dc  */
    /* JADX WARN: Code duplicated, block: B:154:0x04e2  */
    /* JADX WARN: Code duplicated, block: B:156:0x04e6  */
    /* JADX WARN: Code duplicated, block: B:160:0x04f1 A[LOOP:8: B:135:0x0487->B:160:0x04f1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:163:0x04f8  */
    /* JADX WARN: Code duplicated, block: B:165:0x04fc A[LOOP:11: B:162:0x04f6->B:165:0x04fc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:170:0x0507  */
    /* JADX WARN: Code duplicated, block: B:172:0x050b A[LOOP:12: B:168:0x0503->B:172:0x050b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:176:0x0521  */
    /* JADX WARN: Code duplicated, block: B:179:0x0532  */
    /* JADX WARN: Code duplicated, block: B:183:0x054b  */
    /* JADX WARN: Code duplicated, block: B:186:0x0554  */
    /* JADX WARN: Code duplicated, block: B:189:0x0569  */
    /* JADX WARN: Code duplicated, block: B:193:0x0582  */
    /* JADX WARN: Code duplicated, block: B:197:0x05ae  */
    /* JADX WARN: Code duplicated, block: B:203:0x05d5  */
    /* JADX WARN: Code duplicated, block: B:205:0x05e9  */
    /* JADX WARN: Code duplicated, block: B:209:0x0602  */
    /* JADX WARN: Code duplicated, block: B:212:0x0607  */
    /* JADX WARN: Code duplicated, block: B:215:0x0613  */
    /* JADX WARN: Code duplicated, block: B:216:0x061a  */
    /* JADX WARN: Code duplicated, block: B:218:0x062f  */
    /* JADX WARN: Code duplicated, block: B:223:0x064c  */
    /* JADX WARN: Code duplicated, block: B:226:0x065e  */
    /* JADX WARN: Code duplicated, block: B:231:0x0675  */
    /* JADX WARN: Code duplicated, block: B:233:0x0679  */
    /* JADX WARN: Code duplicated, block: B:236:0x0690  */
    /* JADX WARN: Code duplicated, block: B:240:0x069f  */
    /* JADX WARN: Code duplicated, block: B:242:0x06a3  */
    /* JADX WARN: Code duplicated, block: B:244:0x06a7  */
    /* JADX WARN: Code duplicated, block: B:304:0x080c  */
    /* JADX WARN: Code duplicated, block: B:306:0x0812  */
    /* JADX WARN: Code duplicated, block: B:307:0x0814  */
    /* JADX WARN: Code duplicated, block: B:309:0x081a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:311:0x081d  */
    /* JADX WARN: Code duplicated, block: B:313:0x0820  */
    /* JADX WARN: Code duplicated, block: B:315:0x0824  */
    /* JADX WARN: Code duplicated, block: B:317:0x0827  */
    /* JADX WARN: Code duplicated, block: B:318:0x0829 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:319:0x082b  */
    /* JADX WARN: Code duplicated, block: B:34:0x011a  */
    /* JADX WARN: Code duplicated, block: B:367:0x0975  */
    /* JADX WARN: Code duplicated, block: B:448:0x042d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:450:0x041c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:453:0x044b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:455:0x043b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:459:0x04f4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:460:0x04f4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:461:0x04ca A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:474:0x04e8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:475:0x04ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:476:0x0500 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:477:0x050e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:478:0x0510 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:479:0x0547 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:482:0x057e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:486:0x05bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:488:0x05a8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:492:0x05ed A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:493:0x069b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:497:0x063d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:499:0x062d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:502:0x0670 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:504:0x0658 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:152:0x04dc, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:311:0x081d, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [p51.l] */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v20, types: [p51.b2] */
    /* JADX WARN: Type inference failed for: r0v31, types: [p51.l] */
    /* JADX WARN: Type inference failed for: r0v32 */
    /* JADX WARN: Type inference failed for: r0v39, types: [p51.b2] */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v9 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r3v11, types: [p70.m] */
    /* JADX WARN: Type inference failed for: r3v32, types: [int] */
    /* JADX WARN: Type inference failed for: r3v39, types: [int] */
    /* JADX WARN: Type inference failed for: r3v5, types: [p70.m] */
    /* JADX WARN: Type inference failed for: r4v21, types: [java.util.ArrayList] */
    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        ?? lVar;
        ?? lVar2;
        boolean z;
        String str;
        String str2;
        boolean zEquals;
        boolean z8;
        ArrayList arrayList;
        e63.bm bmVar;
        Object obj2;
        e63.bx bxVar;
        String str3;
        String str4;
        ArrayList arrayList2;
        int size;
        int i;
        ArrayList arrayList3;
        int size2;
        int i24;
        Iterator it;
        Object next;
        p76.n nVar;
        c55.k kVar;
        e63.bx bxVar2;
        ArrayList arrayList4;
        int size3;
        int i39;
        Iterator it2;
        Integer numValueOf;
        Integer numValueOf2;
        p76.n nVarB;
        Object obj3;
        e63.c0 c0VarB;
        int iIntValue;
        ListIterator listIterator;
        Object objPrevious;
        e63.bb bbVar;
        int i100;
        int i101;
        int i102;
        Iterator it3;
        Object next2;
        int iIntValue2;
        int[] iArrB;
        int length;
        int i103;
        int length2;
        int i104;
        int iMax;
        int i105;
        int iMin;
        ArrayList arrayList5;
        String strC9;
        ArrayList arrayList6;
        int iB;
        char cCharAt;
        Character ch;
        Iterator it4;
        Object next3;
        Integer num;
        Iterator it5;
        Object next4;
        Integer num2;
        int i106;
        int i107;
        int i108;
        char cCharAt2;
        char cCharAt3;
        int i109;
        Object next5;
        int i110;
        p76.n nVarB2;
        Object obj4;
        Object lVar3;
        boolean z10;
        Object lVar4;
        Object obj5;
        byte b = 1;
        ?? r2 = 0;
        ?? r6 = 0;
        ?? r7 = 0;
        int i111 = 0;
        int i112 = 0;
        byte b44 = 2;
        int i113 = 1;
        Class cls = null;
        byte b56 = 3;
        int i114 = 0;
        ?? r15 = 0;
        ?? r16 = 0;
        switch (this.CJ) {
            case 0:
                p51.j.F(obj);
                r rVar = (r) this.CL;
                List listT = p52.v.T(new c38.q(b, rVar, r7, "", "7e1c50333891", i112, (byte) 7), new c38.q(i113, rVar, cls, "", "7461763833bc", r16 == true ? 1 : 0, (byte) 8), new c38.q(1, rVar, r15 == true ? 1 : 0, "", "0c432d714522", 0, (byte) 9));
                String str5 = (String) this.CK;
                ArrayList arrayList7 = new ArrayList(p52.b3.B5(listT, 10));
                Iterator it6 = listT.iterator();
                while (it6.hasNext()) {
                    try {
                        rVar.G.B5((q41.bf) ((p69.g) ((p70.m) it6.next())).invoke(new k32.dg(str5)));
                        lVar = p51.b2.B;
                    } catch (Throwable th) {
                        lVar = new p51.l(th);
                    }
                    arrayList7.add(Boolean.valueOf(!(lVar instanceof p51.l)));
                }
                boolean z11 = true;
                if (!arrayList7.isEmpty()) {
                    int size4 = arrayList7.size();
                    int i115 = 0;
                    while (i115 < size4) {
                        Object obj6 = arrayList7.get(i115);
                        i115++;
                        if (!((Boolean) obj6).booleanValue()) {
                            z11 = false;
                        }
                    }
                }
                return Boolean.valueOf(z11);
            case 1:
                p51.j.F(obj);
                fn fnVar = (fn) this.CL;
                List listT2 = p52.v.T(new c38.q(b, fnVar, r7, "", "2504a1fb34ac", i112, (byte) 13), new c38.q(i113, fnVar, cls, "", "5d86401fca46", i114, (byte) 14));
                String str6 = (String) this.CK;
                ArrayList arrayList8 = new ArrayList(p52.b3.B5(listT2, 10));
                Iterator it7 = listT2.iterator();
                while (it7.hasNext()) {
                    try {
                        fnVar.G.B5((q41.bf) ((p69.g) ((p70.m) it7.next())).invoke(new k32.dg(str6)));
                        lVar2 = p51.b2.B;
                    } catch (Throwable th2) {
                        lVar2 = new p51.l(th2);
                    }
                    arrayList8.add(Boolean.valueOf(!(lVar2 instanceof p51.l)));
                }
                boolean z12 = true;
                if (!arrayList8.isEmpty()) {
                    int size5 = arrayList8.size();
                    int i116 = 0;
                    while (i116 < size5) {
                        Object obj7 = arrayList8.get(i116);
                        i116++;
                        if (!((Boolean) obj7).booleanValue()) {
                            z12 = false;
                        }
                    }
                }
                return Boolean.valueOf(z12);
            case 2:
                p69.b bVar = (p69.b) this.CL;
                i70.ct ctVar = (i70.ct) this.CH;
                p51.j.F(obj);
                if (ctVar == null) {
                    o80.k.X();
                    return null;
                }
                if (ctVar instanceof i70.ct) {
                    ((h9.c6) this.CK).setValue(Boolean.TRUE);
                    bVar.invoke();
                } else {
                    bVar.invoke();
                }
                return p51.b2.B;
            case 3:
                int i117 = ((l04.bb) this.CL).B;
                l04.cp cpVar = (l04.cp) this.CH;
                p51.j.F(obj);
                l04.bb bbVarM = cpVar.M();
                l04.bf bfVar = bbVarM != null ? new l04.bf(bbVarM.B) : null;
                if (bfVar == null || bfVar.CF != i117) {
                    l04.bb bbVarM2 = ((l04.cp) ((l04.b6) this.CK).D.getValue()).M();
                    l04.bf bfVar2 = bbVarM2 != null ? new l04.bf(bbVarM2.B) : null;
                    if (bfVar2 != null) {
                        z = bfVar2.CF != i117;
                    }
                }
                return Boolean.valueOf(z);
            case 4:
                p51.j.F(obj);
                try {
                    ((d70.c) this.CL).P.B(d68.f9.K((d68.bm) this.CK));
                    break;
                } catch (Throwable unused) {
                }
                return p51.b2.B;
            case 5:
                p51.j.F(obj);
                d68.w wVar = (d68.w) this.CL;
                try {
                    OkHttpClient okHttpClient = (OkHttpClient) ((p51.p) this.CK).getValue();
                    q20.bq bqVar = new q20.bq();
                    bqVar.J("https://thumbs." + wVar.CH + "/cdn-cgi/trace");
                    bqVar.D("HEAD", null);
                    ((q24.q) okHttpClient.B(new q20.br(bqVar))).J().close();
                    break;
                } catch (Throwable unused2) {
                }
                return p51.b2.B;
            case 6:
                t5.b bVar2 = (t5.b) this.CH;
                p51.j.F(obj);
                bVar2.J(((d72.f0) this.CL).D, ((Enum) this.CK).name());
                return p51.b2.B;
            case 7:
                p51.j.F(obj);
                String str7 = (String) this.CK;
                k32.c cVar = new k32.c(str7);
                d79.m mVar = (d79.m) this.CL;
                Context context = mVar.CF;
                if (!mVar.CG.B5(str7)) {
                    cVar = null;
                }
                String str8 = cVar != null ? cVar.B : null;
                d79.p.H(context, new hz(str8, (byte) 23));
                List list = g56.c.K;
                g56.c cVarB = g56.r.B(context, str7);
                if (cVarB.B.B.getBoolean("pinned_pages", false)) {
                    try {
                        d79.p.K(context, (String) this.CK, null, R.string._0_resource_name_obfuscated_res_0x7f14238f, R.string._0_resource_name_obfuscated_res_0x7f142391, cVarB);
                        break;
                    } catch (Throwable unused3) {
                    }
                }
                nx.BK(context, str8);
                return p51.b2.B;
            case 8:
                c89.df dfVar = (c89.df) this.CH;
                p51.j.F(obj);
                ((p70.b2) this.CL).CF = dfVar instanceof c89.cm;
                p70.b2 b2Var = (p70.b2) this.CK;
                c89.bj bjVar = dfVar instanceof c89.bj ? (c89.bj) dfVar : null;
                b2Var.CF = (bjVar != null ? bjVar.C : null) instanceof c89.f2;
                return p51.b2.B;
            case 9:
                mm mmVar = (mm) this.CK;
                p70.b7 b7Var = (p70.b7) this.CL;
                p51.q qVar = (p51.q) this.CH;
                p51.j.F(obj);
                c91.bg bgVar = (c91.bg) qVar.CF;
                boolean zBooleanValue = ((Boolean) qVar.CG).booleanValue();
                boolean zBooleanValue2 = ((Boolean) qVar.CH).booleanValue();
                if (bgVar == null || !zBooleanValue || bgVar.C) {
                    if (bgVar == null || zBooleanValue || !bgVar.C) {
                        str = (String) b7Var.CF;
                        if (str != null) {
                            z8 = zBooleanValue2 ? false : true;
                        } else {
                            str2 = bgVar != null ? bgVar.B : null;
                            if (str2 == null) {
                                zEquals = true;
                                if (str != null) {
                                    zEquals = false;
                                }
                            } else if (str != null) {
                                zEquals = str2.equals(str);
                            } else {
                                zEquals = false;
                            }
                            if (!zEquals) {
                            }
                        }
                    } else {
                        String str9 = bgVar.B;
                        String str10 = (String) b7Var.CF;
                        if (!(str10 != null ? p70.q.H(str9, str10) : false)) {
                            str = (String) b7Var.CF;
                            if (str != null) {
                                if (bgVar != null) {
                                }
                                if (str2 == null) {
                                    zEquals = true;
                                    if (str != null) {
                                        zEquals = false;
                                    }
                                } else if (str != null) {
                                    zEquals = str2.equals(str);
                                } else {
                                    zEquals = false;
                                }
                                if (!zEquals) {
                                }
                            } else if (zBooleanValue2) {
                            }
                        } else if (((c63.d) mmVar.PX.CG).B0()) {
                            c91.b9 b9Var = bgVar.H;
                            if (b9Var != null) {
                                switch (b9Var.ordinal()) {
                                    case 6:
                                    case 7:
                                    case 8:
                                    case 9:
                                        break;
                                    default:
                                        bgVar = null;
                                        break;
                                }
                            } else {
                                bgVar = null;
                            }
                            mmVar.B49.setValue(bgVar);
                        }
                    }
                    return Boolean.valueOf(z8);
                }
                b7Var.CF = bgVar.B;
                return Boolean.valueOf(z8);
            case 10:
                rl rlVar = (rl) this.CH;
                p51.j.F(obj);
                if (rlVar instanceof r7) {
                    ((p69.g) this.CL).invoke(((r7) rlVar).B);
                }
                if (p70.q.H(rlVar, qz.CH) || p70.q.H(rlVar, qn.CH)) {
                    ((p69.g) this.CK).invoke(Boolean.FALSE);
                }
                return p51.b2.B;
            case 11:
                p90.b8 b8Var = (p90.b8) this.CH;
                p51.j.F(obj);
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                k0 k0Var = (k0) this.CL;
                ?? B21 = k0Var.B21((pp) this.CK);
                ArrayList arrayList9 = new ArrayList();
                int size6 = B21.size();
                while (r7 < size6) {
                    Object obj8 = B21.get(r7);
                    r7++;
                    if (obj8 instanceof e38.bj) {
                        arrayList9.add(obj8);
                    }
                }
                ArrayList arrayList10 = new ArrayList();
                int size7 = arrayList9.size();
                int i118 = 0;
                while (i118 < size7) {
                    Object obj9 = arrayList9.get(i118);
                    i118++;
                    if (d75.j.B5((e38.bj) obj9)) {
                        arrayList10.add(obj9);
                    }
                }
                int size8 = arrayList10.size();
                int i119 = 0;
                while (i119 < size8) {
                    Object obj10 = arrayList10.get(i119);
                    i119++;
                    p90.b9.BF(b8Var, null, 0, new ch4((Object) k0Var, obj10, (Object) linkedHashSet, (byte) 16), 3);
                }
                return p51.b2.B;
            case 12:
                p90.b8 b8Var2 = (p90.b8) this.CH;
                p51.j.F(obj);
                ArrayList arrayList11 = (ArrayList) this.CL;
                int size9 = arrayList11.size();
                while (i112 < size9) {
                    Object obj11 = arrayList11.get(i112);
                    i112++;
                    c86.b4 b4Var = (c86.b4) obj11;
                    p80.j jVar = b4Var.B.H;
                    if (jVar != null) {
                        p90.b9.BF(b8Var2, null, 0, new c86.r(jVar.CF, this.CK, (Object) b4Var, (byte) 4), 3);
                    }
                }
                return p51.b2.B;
            case 13:
                t5.b bVar3 = (t5.b) this.CH;
                p51.j.F(obj);
                e39.bd bdVar = (e39.bd) this.CL;
                bVar3.J(new t5.d(bdVar.B), bdVar.C.C(g51.p.B(e39.bb.class), (e39.bb) this.CK));
                return p51.b2.B;
            case 14:
                p90.b8 b8Var3 = (p90.b8) this.CH;
                p51.j.F(obj);
                e63.c cVar2 = (e63.c) ((p51.k) this.CL).CF;
                String str11 = (String) this.CK;
                cVar2.getClass();
                List listDQ = p79.x.DQ((String) new s6(str11, e63.b3.CF).CH, Arrays.copyOf(e63.b4.B, 25), 0, 6);
                ArrayList arrayList12 = new ArrayList();
                for (Object obj12 : listDQ) {
                    if (((String) obj12).length() > 0) {
                        arrayList12.add(obj12);
                    }
                }
                boolean zIsEmpty = arrayList12.isEmpty();
                ArrayList arrayList13 = cVar2.B;
                if (zIsEmpty) {
                    arrayList = new ArrayList(p52.b3.B5(arrayList13, 10));
                    int size10 = arrayList13.size();
                    while (i111 < size10) {
                        Object obj13 = arrayList13.get(i111);
                        i111++;
                        e63.b bVar4 = (e63.b) obj13;
                        arrayList.add(bVar4.B(null, bVar4.B.B));
                    }
                } else {
                    arrayList = new ArrayList();
                    int size11 = arrayList13.size();
                    int i120 = 0;
                    while (true) {
                        int i121 = i120;
                        if (i121 < size11) {
                            i120 = i121 + 1;
                            e63.b bVar5 = (e63.b) arrayList13.get(i121);
                            p90.b9.Z(b8Var3);
                            p51.p pVar = bVar5.F;
                            p51.p pVar2 = bVar5.F;
                            e63.bx bxVar3 = (e63.bx) pVar.getValue();
                            bxVar3.getClass();
                            if (arrayList12.isEmpty()) {
                                bmVar = bVar5.B;
                                obj2 = bmVar.B;
                                bxVar = (e63.bx) pVar2.getValue();
                                String str12 = bVar5.D;
                                str3 = bxVar.B;
                                str4 = (String) new s6(str12, e63.bw.CF).CH;
                                arrayList2 = new ArrayList();
                                size = arrayList12.size();
                                i = 0;
                                while (i < size) {
                                    obj4 = arrayList12.get(i);
                                    i++;
                                    if (!p79.x.CF(str4, (String) obj4, false)) {
                                        arrayList2.add(obj4);
                                    }
                                }
                                arrayList3 = new ArrayList();
                                size2 = arrayList2.size();
                                i24 = 0;
                                while (i24 < size2) {
                                    Object obj14 = arrayList2.get(i24);
                                    i24++;
                                    nVarB2 = bxVar.B((String) obj14);
                                    if (nVarB2 != null) {
                                        arrayList3.add(nVarB2);
                                    }
                                }
                                it = arrayList3.iterator();
                                next = null;
                                if (it.hasNext()) {
                                    next = it.next();
                                    if (it.hasNext()) {
                                        i109 = ((p76.n) next).CF;
                                        do {
                                            next5 = it.next();
                                            i110 = ((p76.n) next5).CF;
                                            if (i109 > i110) {
                                                next = next5;
                                                i109 = i110;
                                            }
                                        } while (it.hasNext());
                                    }
                                }
                                nVar = (p76.n) next;
                                kVar = null;
                                if (nVar != null) {
                                    i100 = nVar.CG;
                                    i101 = nVar.CF;
                                    i102 = 160;
                                    while (true) {
                                        it3 = p76.v.S(i101 - i102, 1).iterator();
                                        while (true) {
                                            next2 = null;
                                            if (((p76.m) it3).CH) {
                                                next2 = ((p52.bh) it3).next();
                                                int iIntValue3 = ((Number) next2).intValue();
                                                i108 = iIntValue3 - 1;
                                                if (str3.charAt(i108) != '\n') {
                                                }
                                            }
                                        }
                                        Integer num3 = (Integer) next2;
                                        if (num3 != null) {
                                        }
                                        iArrB = e63.b4.B(str3, (i100 - iIntValue2) + 62, iIntValue2);
                                        if (iIntValue2 != 0) {
                                            i107 = 0;
                                            for (int i122 : iArrB) {
                                                if (i122 <= i101) {
                                                    i107++;
                                                }
                                            }
                                            if (i107 <= 40) {
                                                i102 *= 8;
                                            }
                                        }
                                    }
                                    length = iArrB.length;
                                    i103 = 0;
                                    while (true) {
                                        if (i103 < length) {
                                            i103 = -1;
                                        } else if (iArrB[i103] <= i101) {
                                            i103++;
                                        }
                                    }
                                    length2 = iArrB.length;
                                    i104 = 0;
                                    while (true) {
                                        if (i104 < length2) {
                                            i104 = -1;
                                        } else if (iArrB[i104] <= i100) {
                                            i104++;
                                        }
                                    }
                                    iMax = Math.max(0, i103 - 40);
                                    i105 = i104 + 1;
                                    iMin = Math.min(iArrB.length, i104 + 61);
                                    if (iMax > 0) {
                                        it5 = p76.v.X(iMax, i103).iterator();
                                        do {
                                            next4 = null;
                                            if (((p76.m) it5).CH) {
                                                next4 = ((p52.bh) it5).next();
                                            }
                                            num2 = (Integer) next4;
                                            if (num2 != null) {
                                                iMax = num2.intValue() + 1;
                                            }
                                        } while (!e63.bx.C(iArrB, bxVar, ((Number) next4).intValue()));
                                        num2 = (Integer) next4;
                                        if (num2 != null) {
                                            iMax = num2.intValue() + 1;
                                        }
                                    }
                                    if (iMin < iArrB.length) {
                                        it4 = p76.v.S(iMin - 1, i105).iterator();
                                        do {
                                            next3 = null;
                                            if (((p76.m) it4).CH) {
                                                next3 = ((p52.bh) it4).next();
                                            }
                                            num = (Integer) next3;
                                            if (num != null) {
                                                iMin = num.intValue();
                                            }
                                        } while (!e63.bx.C(iArrB, bxVar, ((Number) next3).intValue()));
                                        num = (Integer) next3;
                                        if (num != null) {
                                            iMin = num.intValue();
                                        }
                                    }
                                    List listDQ2 = p79.x.DQ(str3.substring(e63.b4.D(iArrB, iMax), e63.b4.D(iArrB, iMin)), Arrays.copyOf(e63.b4.B, 25), 0, 6);
                                    arrayList5 = new ArrayList();
                                    for (Object obj15 : listDQ2) {
                                        if (((String) obj15).length() > 0) {
                                            arrayList5.add(obj15);
                                        }
                                    }
                                    strC9 = p52.b2.C9(arrayList5, " ", null, null, null, 62);
                                    arrayList6 = new ArrayList(strC9.length());
                                    iB = 0;
                                    while (iB < strC9.length()) {
                                        cCharAt = strC9.charAt(iB);
                                        ch = (Character) e63.b4.J.get(Character.valueOf(cCharAt));
                                        if (ch != null) {
                                            cCharAt = ch.charValue();
                                        }
                                        iB = z7.d.B(cCharAt, arrayList6, iB, 1);
                                    }
                                    kVar = new c55.k(ss.N(iMax <= 0 ? "" : "…", p52.b2.C9(arrayList6, "", null, null, null, 62), iMin >= iArrB.length ? "" : "…"), i101, (byte) 2);
                                }
                                if (kVar != null) {
                                    numValueOf = Integer.valueOf(kVar.D);
                                } else {
                                    bxVar2 = (e63.bx) pVar2.getValue();
                                    bxVar2.getClass();
                                    arrayList4 = new ArrayList();
                                    size3 = arrayList12.size();
                                    i39 = 0;
                                    while (i39 < size3) {
                                        Object obj16 = arrayList12.get(i39);
                                        i39++;
                                        nVarB = bxVar2.B((String) obj16);
                                        if (nVarB != null) {
                                            arrayList4.add(nVarB);
                                        }
                                    }
                                    it2 = arrayList4.iterator();
                                    numValueOf = null;
                                    if (it2.hasNext()) {
                                        numValueOf = Integer.valueOf(((p76.n) it2.next()).CF);
                                        while (it2.hasNext()) {
                                            numValueOf2 = Integer.valueOf(((p76.n) it2.next()).CF);
                                            if (numValueOf.compareTo(numValueOf2) > 0) {
                                                numValueOf = numValueOf2;
                                            }
                                        }
                                    }
                                }
                                if (kVar != null) {
                                }
                                if (numValueOf != null) {
                                    iIntValue = numValueOf.intValue();
                                    List list2 = bmVar.J;
                                    listIterator = list2.listIterator(list2.size());
                                    do {
                                        objPrevious = null;
                                        if (listIterator.hasPrevious()) {
                                            objPrevious = listIterator.previous();
                                        }
                                        bbVar = (e63.bb) objPrevious;
                                        if (bbVar != null) {
                                            obj3 = obj2;
                                        } else {
                                            obj3 = obj2;
                                        }
                                        if (obj3 == null) {
                                            obj3 = obj2;
                                        }
                                    } while (((e63.bb) objPrevious).C > iIntValue);
                                    bbVar = (e63.bb) objPrevious;
                                    if (bbVar != null) {
                                        obj3 = obj2;
                                    } else {
                                        obj3 = obj2;
                                    }
                                    if (obj3 == null) {
                                        obj3 = obj2;
                                    }
                                } else {
                                    obj3 = obj2;
                                }
                                c0VarB = bVar5.B(str, obj3);
                            } else {
                                int size12 = arrayList12.size();
                                int i123 = 0;
                                while (true) {
                                    if (i123 < size12) {
                                        Object obj17 = arrayList12.get(i123);
                                        i123++;
                                        c0VarB = null;
                                        if (!p79.x.CF((String) bxVar3.C.CH, (String) obj17, false)) {
                                        }
                                    } else {
                                        bmVar = bVar5.B;
                                        obj2 = bmVar.B;
                                        bxVar = (e63.bx) pVar2.getValue();
                                        String str13 = bVar5.D;
                                        str3 = bxVar.B;
                                        str4 = (String) new s6(str13, e63.bw.CF).CH;
                                        arrayList2 = new ArrayList();
                                        size = arrayList12.size();
                                        i = 0;
                                        while (i < size) {
                                            obj4 = arrayList12.get(i);
                                            i++;
                                            if (!p79.x.CF(str4, (String) obj4, false)) {
                                                arrayList2.add(obj4);
                                            }
                                        }
                                        arrayList3 = new ArrayList();
                                        size2 = arrayList2.size();
                                        i24 = 0;
                                        while (i24 < size2) {
                                            Object obj18 = arrayList2.get(i24);
                                            i24++;
                                            nVarB2 = bxVar.B((String) obj18);
                                            if (nVarB2 != null) {
                                                arrayList3.add(nVarB2);
                                            }
                                        }
                                        it = arrayList3.iterator();
                                        next = null;
                                        if (it.hasNext()) {
                                            next = it.next();
                                            if (it.hasNext()) {
                                                i109 = ((p76.n) next).CF;
                                                do {
                                                    next5 = it.next();
                                                    i110 = ((p76.n) next5).CF;
                                                    if (i109 > i110) {
                                                        next = next5;
                                                        i109 = i110;
                                                    }
                                                } while (it.hasNext());
                                            }
                                        }
                                        nVar = (p76.n) next;
                                        kVar = null;
                                        if (nVar != null) {
                                            i100 = nVar.CG;
                                            i101 = nVar.CF;
                                            i102 = 160;
                                            while (true) {
                                                it3 = p76.v.S(i101 - i102, 1).iterator();
                                                while (true) {
                                                    next2 = null;
                                                    if (((p76.m) it3).CH) {
                                                        next2 = ((p52.bh) it3).next();
                                                        int iIntValue4 = ((Number) next2).intValue();
                                                        i108 = iIntValue4 - 1;
                                                        if (str3.charAt(i108) != '\n' || (' ' <= (cCharAt2 = str3.charAt(i108)) && cCharAt2 < 127 && ' ' <= (cCharAt3 = str3.charAt(iIntValue4)) && cCharAt3 < 127)) {
                                                        }
                                                    }
                                                }
                                                Integer num4 = (Integer) next2;
                                                iIntValue2 = num4 != null ? num4.intValue() : 0;
                                                iArrB = e63.b4.B(str3, (i100 - iIntValue2) + 62, iIntValue2);
                                                if (iIntValue2 != 0) {
                                                    i107 = 0;
                                                    while (i106 < r14) {
                                                        if (i122 <= i101) {
                                                            i107++;
                                                        }
                                                    }
                                                    if (i107 <= 40) {
                                                        i102 *= 8;
                                                    }
                                                }
                                            }
                                            length = iArrB.length;
                                            i103 = 0;
                                            while (true) {
                                                if (i103 < length) {
                                                    i103 = -1;
                                                } else if (iArrB[i103] <= i101) {
                                                    i103++;
                                                }
                                            }
                                            length2 = iArrB.length;
                                            i104 = 0;
                                            while (true) {
                                                if (i104 < length2) {
                                                    i104 = -1;
                                                } else if (iArrB[i104] <= i100) {
                                                    i104++;
                                                }
                                            }
                                            iMax = Math.max(0, i103 - 40);
                                            i105 = i104 + 1;
                                            iMin = Math.min(iArrB.length, i104 + 61);
                                            if (iMax > 0) {
                                                it5 = p76.v.X(iMax, i103).iterator();
                                                do {
                                                    next4 = null;
                                                    if (((p76.m) it5).CH) {
                                                        next4 = ((p52.bh) it5).next();
                                                    }
                                                    num2 = (Integer) next4;
                                                    if (num2 != null) {
                                                        iMax = num2.intValue() + 1;
                                                    }
                                                } while (!e63.bx.C(iArrB, bxVar, ((Number) next4).intValue()));
                                                num2 = (Integer) next4;
                                                if (num2 != null) {
                                                    iMax = num2.intValue() + 1;
                                                }
                                            }
                                            if (iMin < iArrB.length) {
                                                it4 = p76.v.S(iMin - 1, i105).iterator();
                                                do {
                                                    next3 = null;
                                                    if (((p76.m) it4).CH) {
                                                        next3 = ((p52.bh) it4).next();
                                                    }
                                                    num = (Integer) next3;
                                                    if (num != null) {
                                                        iMin = num.intValue();
                                                    }
                                                } while (!e63.bx.C(iArrB, bxVar, ((Number) next3).intValue()));
                                                num = (Integer) next3;
                                                if (num != null) {
                                                    iMin = num.intValue();
                                                }
                                            }
                                            List listDQ3 = p79.x.DQ(str3.substring(e63.b4.D(iArrB, iMax), e63.b4.D(iArrB, iMin)), Arrays.copyOf(e63.b4.B, 25), 0, 6);
                                            arrayList5 = new ArrayList();
                                            while (r16.hasNext()) {
                                                if (((String) obj15).length() > 0) {
                                                    arrayList5.add(obj15);
                                                }
                                            }
                                            strC9 = p52.b2.C9(arrayList5, " ", null, null, null, 62);
                                            arrayList6 = new ArrayList(strC9.length());
                                            iB = 0;
                                            while (iB < strC9.length()) {
                                                cCharAt = strC9.charAt(iB);
                                                ch = (Character) e63.b4.J.get(Character.valueOf(cCharAt));
                                                if (ch != null) {
                                                    cCharAt = ch.charValue();
                                                }
                                                iB = z7.d.B(cCharAt, arrayList6, iB, 1);
                                            }
                                            kVar = new c55.k(ss.N(iMax <= 0 ? "" : "…", p52.b2.C9(arrayList6, "", null, null, null, 62), iMin >= iArrB.length ? "" : "…"), i101, (byte) 2);
                                        }
                                        if (kVar != null) {
                                            numValueOf = Integer.valueOf(kVar.D);
                                        } else {
                                            bxVar2 = (e63.bx) pVar2.getValue();
                                            bxVar2.getClass();
                                            arrayList4 = new ArrayList();
                                            size3 = arrayList12.size();
                                            i39 = 0;
                                            while (i39 < size3) {
                                                Object obj19 = arrayList12.get(i39);
                                                i39++;
                                                nVarB = bxVar2.B((String) obj19);
                                                if (nVarB != null) {
                                                    arrayList4.add(nVarB);
                                                }
                                            }
                                            it2 = arrayList4.iterator();
                                            numValueOf = null;
                                            if (it2.hasNext()) {
                                                numValueOf = Integer.valueOf(((p76.n) it2.next()).CF);
                                                while (it2.hasNext()) {
                                                    numValueOf2 = Integer.valueOf(((p76.n) it2.next()).CF);
                                                    if (numValueOf.compareTo(numValueOf2) > 0) {
                                                        numValueOf = numValueOf2;
                                                    }
                                                }
                                            }
                                        }
                                        String str14 = kVar != null ? kVar.C : null;
                                        if (numValueOf != null) {
                                            iIntValue = numValueOf.intValue();
                                            List list3 = bmVar.J;
                                            listIterator = list3.listIterator(list3.size());
                                            do {
                                                objPrevious = null;
                                                if (listIterator.hasPrevious()) {
                                                    objPrevious = listIterator.previous();
                                                }
                                                bbVar = (e63.bb) objPrevious;
                                                if (bbVar != null || (obj3 = bbVar.B) == null) {
                                                    obj3 = obj2;
                                                }
                                                if (obj3 == null) {
                                                    obj3 = obj2;
                                                }
                                            } while (((e63.bb) objPrevious).C > iIntValue);
                                            bbVar = (e63.bb) objPrevious;
                                            if (bbVar != null) {
                                                obj3 = obj2;
                                            } else {
                                                obj3 = obj2;
                                            }
                                            if (obj3 == null) {
                                                obj3 = obj2;
                                            }
                                        } else {
                                            obj3 = obj2;
                                        }
                                        c0VarB = bVar5.B(str14, obj3);
                                    }
                                }
                            }
                            if (c0VarB != null) {
                                arrayList.add(c0VarB);
                            }
                        }
                    }
                }
                return arrayList;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                return K(obj);
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                t5.b bVar6 = (t5.b) this.CH;
                p51.j.F(obj);
                String str15 = (String) ((p69.b) this.CL).invoke();
                t5.d dVar = (t5.d) this.CK;
                if (str15 != null) {
                    bVar6.J(dVar, str15);
                } else {
                    bVar6.H(dVar);
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                p90.b8 b8Var4 = (p90.b8) this.CH;
                p51.j.F(obj);
                e77.bs bsVar = (e77.bs) this.CL;
                p90.b9.BF(b8Var4, null, 0, new e77.bl(bsVar, b44), 3);
                e77.c7 c7Var = (e77.c7) this.CK;
                p90.b9.BF(b8Var4, null, 0, new e77.cc(c7Var, r2 == true ? 1 : 0), 3);
                p90.b9.BF(b8Var4, null, 0, new e52.f4((Object) c7Var, (Object) bsVar, (byte) 22), 3);
                p90.b9.BF(b8Var4, null, 0, new e77.bl(bsVar, b56), 3);
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                f60.k kVar2 = (f60.k) this.CK;
                t5.b bVar7 = (t5.b) this.CH;
                p51.j.F(obj);
                t5.d dVar2 = (t5.d) this.CL;
                String str16 = (String) bVar7.F(dVar2);
                List listDR = str16 != null ? p79.x.DR(str16, new String[]{","}, 0, 6) : null;
                if (listDR == null) {
                    listDR = p52.b9.CF;
                }
                bVar7.J(dVar2, p52.b2.C9(p52.b2.DJ(p52.b2.CZ(p52.v.S(kVar2.C), p52.b2.CW(listDR, kVar2.C)), 3), ",", null, null, null, 62));
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                p90.b8 b8Var5 = (p90.b8) this.CH;
                p51.j.F(obj);
                f04.bs bsVar2 = (f04.bs) this.CL;
                f04.f8 f8Var = bsVar2.G;
                lg lgVar = (lg) this.CK;
                f8Var.M(lgVar, b8Var5);
                p90.b9.BF(b8Var5, null, 0, new f04.q(lgVar, bsVar2, b44), 3);
                p90.b9.BF(b8Var5, null, 0, new f04.br(lgVar, bsVar2, r6 == true ? 1 : 0), 3);
                p90.b9.BF(b8Var5, null, 0, new f04.br(lgVar, bsVar2, b), 3);
                if (((d92.br) lgVar).L8) {
                    p90.b9.BF(b8Var5, null, 0, new f04.br(bsVar2, lgVar), 3);
                }
                p90.b9.BF(b8Var5, null, 0, new f04.br(lgVar, bsVar2, b56), 3);
                p90.b9.BF(b8Var5, null, 0, new f04.br(lgVar, bsVar2, (byte) 4), 3);
                p90.b9.BF(b8Var5, null, 0, new f04.br(lgVar, bsVar2, (byte) 5), 3);
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                p90.b8 b8Var6 = (p90.b8) this.CH;
                p51.j.F(obj);
                List list4 = (List) this.CL;
                p6 p6Var = (p6) this.CK;
                ArrayList arrayList14 = new ArrayList(p52.b3.B5(list4, 10));
                Iterator it8 = list4.iterator();
                while (it8.hasNext()) {
                    b01 b01Var = (b01) ((p51.k) it8.next()).CF;
                    p90.b9.Z(b8Var6);
                    arrayList14.add(p6Var.BS2.C(b01Var));
                }
                return arrayList14;
            case 21:
                p51.j.F(obj);
                f29.b bVar8 = (f29.b) this.CL;
                d15 d15Var = (d15) this.CK;
                try {
                    Context context2 = bVar8.B;
                    String str17 = d15Var.B;
                    g37.j jVar2 = bVar8.C;
                    p79.v vVar = f16.c5.B;
                    String strConcat = "/code/project/".concat(g65.j.C(str17, ""));
                    k26.b8.B(strConcat);
                    String strBP = f89.t.BP(jVar2, strConcat);
                    g66.bg bgVar2 = bVar8.D;
                    String str18 = bgVar2.D;
                    String str19 = bgVar2.F;
                    String str20 = d15Var.C;
                    Icon iconCreateWithAdaptiveBitmap = Icon.createWithAdaptiveBitmap(f29.k.BF(bVar8.B, d15Var.B45(), d15Var.T));
                    iconCreateWithAdaptiveBitmap.getClass();
                    lVar3 = Boolean.valueOf(h69.p.M(context2, str17, strBP, str18, str19, str20, iconCreateWithAdaptiveBitmap));
                    break;
                } catch (Throwable th3) {
                    lVar3 = new p51.l(th3);
                }
                Throwable thB = p51.m.B(lVar3);
                if (thB == null) {
                    return lVar3;
                }
                g59.b1 b1Var = g59.b1.B;
                g59.b1.L(thB, "Failed to pin a project to the home screen", g59.z.CG, 8);
                return Boolean.FALSE;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                p70.b5 b5Var = (p70.b5) this.CK;
                byte[] bArr = (byte[]) this.CH;
                p51.j.F(obj);
                Object obj20 = ((p70.b7) this.CL).CF;
                if (obj20 == null) {
                    p99.d.Q("Required value was null.");
                    return null;
                }
                p52.t.BJ(bArr, (byte[]) obj20, b5Var.CF, 0, 0, 12);
                b5Var.CF = bArr.length + b5Var.CF;
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                mf mfVar = (mf) this.CH;
                p51.j.F(obj);
                if (mfVar instanceof m8) {
                    ((p70.b7) this.CL).CF = ((ng) this.CK).invoke();
                }
                return p51.b2.B;
            case 24:
                d15 d15Var2 = (d15) this.CH;
                p51.j.F(obj);
                j10.d9 d9VarB = ((e92.cl) ((j10.d8) this.CL)).B(d15Var2);
                ((p70.b2) this.CK).CF = d9VarB == j10.d9.CG;
                return Boolean.valueOf(d9VarB == j10.d9.CF);
            case 25:
                Map map = (Map) this.CH;
                p51.j.F(obj);
                Object objInvoke = ((p69.g) this.CL).invoke(map);
                f34.cf cfVar = (f34.cf) this.CK;
                f34.cf cfVar2 = (f34.cf) objInvoke;
                if (cfVar2 != null) {
                    z10 = cfVar2 != cfVar;
                }
                return Boolean.valueOf(z10);
            case 26:
                t5.b bVar9 = (t5.b) this.CH;
                p51.j.F(obj);
                bVar9.D();
                xn xnVar = (xn) this.CL;
                if (!xnVar.L) {
                    bVar9.G(new t5.f(j5.B, xnVar.B), new t5.f(g79.h.B, ((t3) this.CK).C.invoke()));
                }
                return p51.b2.B;
            case 27:
                p51.j.F(obj);
                try {
                    lVar4 = ((ContentResolver) this.CL).openFileDescriptor(f07.bv.C7((String) this.CK), "r");
                    break;
                } catch (Throwable th4) {
                    lVar4 = new p51.l(th4);
                }
                if (lVar4 instanceof p51.l) {
                    return null;
                }
                return lVar4;
            case 28:
                t5.b bVar10 = (t5.b) this.CH;
                p51.j.F(obj);
                t5.d dVar3 = f52.bc_.B;
                List listF = f52.bb.F((String) bVar10.F(dVar3));
                Iterable iterable = ((f52.bb) this.CL).F;
                if (iterable == null) {
                    iterable = p52.b9.CF;
                }
                bVar10.J(dVar3, p52.b2.C9(p52.b2.DJ(p52.b2.CZ(p52.v.S((String) this.CK), p52.b2.CW(p52.b2.BS(p52.b2.CZ(listF, iterable)), (String) this.CK)), 32), ",", null, null, null, 62));
                return p51.b2.B;
            default:
                t5.b bVar11 = (t5.b) this.CH;
                p51.j.F(obj);
                g23.v vVar2 = (g23.v) this.CL;
                t5.d dVar4 = vVar2.F;
                g23.b1 b1VarF = vVar2.F((String) bVar11.F(dVar4));
                if (b1VarF == null || (obj5 = b1VarF.B) == null) {
                    obj5 = p52.bb.CF;
                }
                bVar11.J(dVar4, vVar2.B.C(g51.p.B(g23.b1.class), new g23.b1((Map) ((p69.g) this.CK).invoke(obj5))));
                return p51.b2.B;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l(Object obj, Object obj2, byte b) {
        super(2, null);
        this.CJ = b;
        this.CL = obj;
        this.CK = obj2;
    }
}
