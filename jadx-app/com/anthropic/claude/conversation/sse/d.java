package com.anthropic.claude.conversation.sse;

import c84.fk;
import c84.g3;
import c89.b6;
import c89.bg;
import c89.bj;
import c89.bl;
import c89.bn;
import c89.c3;
import c89.c6;
import c89.c8;
import c89.ch;
import c89.ck;
import c89.cp;
import c89.cq;
import c89.d8;
import c89.df;
import c89.dk;
import c89.dr;
import c89.dv;
import c89.f0;
import c89.f2;
import c89.f4;
import c89.f8;
import c89.fp;
import c89.s;
import c89.w;
import c91.c1;
import c91.c4;
import c91.cm;
import c91.cn;
import c92.bb;
import c92.bv;
import c92.bz;
import d98.b43;
import d98.dk0;
import e68.l;
import e68.m;
import e68.p;
import e92.hm;
import f04.dp;
import f60.dm;
import f60.dn;
import f60.hb;
import f60.hf;
import f72.x;
import f88.dh;
import f88.n5;
import f94.bc_;
import f94.bd;
import f96.h;
import f96.n;
import f97.r;
import g04.t;
import g59.z;
import h9.cj;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import k32.d5;
import k32.dx;
import o80.k;
import p51.j;
import p52.b3;
import p52.b9;
import p52.bk;
import p52.v;
import p70.b2;
import p70.b7;
import p70.b8;
import p79.b5;
import p93.q;

/* JADX INFO: loaded from: classes5.dex */
public final class d implements q {
    public final /* synthetic */ bc_ CF;
    public final /* synthetic */ hf CG;
    public final /* synthetic */ b2 CH;
    public final /* synthetic */ b7 CJ;
    public final /* synthetic */ f94.d CK;
    public final /* synthetic */ g CL;
    public final /* synthetic */ hb CM;

    public d(bc_ bc_Var, hf hfVar, b2 b2Var, b7 b7Var, f94.d dVar, g gVar, hb hbVar) {
        this.CF = bc_Var;
        this.CG = hfVar;
        this.CH = b2Var;
        this.CJ = b7Var;
        this.CK = dVar;
        this.CL = gVar;
        this.CM = hbVar;
    }

    @Override // p93.q
    public final Object emit(Object obj, p58.f fVar) {
        return B((df) obj, new x(this, fVar, (byte) 19));
    }

    /* JADX WARN: Code duplicated, block: B:243:0x0574  */
    /* JADX WARN: Code duplicated, block: B:246:0x057d  */
    /* JADX WARN: Code duplicated, block: B:247:0x0580  */
    /* JADX WARN: Code duplicated, block: B:249:0x0583  */
    /* JADX WARN: Code duplicated, block: B:251:0x058b  */
    /* JADX WARN: Code duplicated, block: B:253:0x0593  */
    /* JADX WARN: Code duplicated, block: B:259:0x05a2  */
    /* JADX WARN: Code duplicated, block: B:262:0x05bf  */
    /* JADX WARN: Code duplicated, block: B:264:0x05c3  */
    /* JADX WARN: Code duplicated, block: B:318:0x0735 A[PHI: r11
      0x0735: PHI (r11v4 java.util.List) = (r11v2 java.util.List), (r11v5 java.util.List) binds: [B:326:0x0750, B:317:0x0733] A[DONT_GENERATE, DONT_INLINE]] */
    public final Object B(df dfVar, x xVar) {
        Boolean bool;
        g gVar;
        fk fkVar;
        Object next;
        bv bvVar;
        g3 g3Var;
        h hVarC;
        Object lVar;
        f97.q qVar;
        boolean z;
        Object lVar2;
        p53.d dVarP;
        h hVarC2;
        b6 b6Var;
        f2 f2Var;
        String str;
        p pVarG;
        h hVarC3;
        List listV = b9.CF;
        Object objJ = xVar.CG;
        p59.b bVar = p59.b.CF;
        j.F(objJ);
        if (!xVar.CH) {
            if (dfVar != null) {
                if (dfVar instanceof w) {
                    this.CF.KK.C(new dm((w) dfVar));
                } else if (dfVar instanceof cq) {
                    this.CF.KK.C(dn.CH);
                } else if (dfVar instanceof d8) {
                    d8 d8Var = (d8) dfVar;
                    ((cj) this.CF.KF.CJ).setValue(new n5(d8Var.B, d8Var.C, new f88.g(d8Var.F), Long.valueOf(d8Var.D.K()), false));
                } else if ((dfVar instanceof bn) && p70.q.H(((bn) dfVar).B, Boolean.FALSE) && !this.CG.CG().N().Q) {
                    this.CH.CF = true;
                }
            }
            r rVar = (r) this.CJ.CF;
            b43 b43Var = rVar.H;
            m mVar = m.CH;
            l lVar3 = l.CH;
            q14.c cVar = rVar.C;
            hm hmVar = rVar.B;
            LinkedHashMap linkedHashMap = rVar.P;
            HashMap map = rVar.N;
            LinkedHashMap linkedHashMap2 = rVar.M;
            if (dfVar instanceof ck) {
                ck ckVar = (ck) dfVar;
                String str2 = ckVar.B.B;
                rVar.S = str2;
                p53.d dVarJ = null;
                if (str2 != null) {
                    rVar.T = true;
                    linkedHashMap2.clear();
                    map.clear();
                    linkedHashMap.clear();
                    hmVar.getClass();
                    p87.d dVar = p87.d.CL;
                    dVar.getClass();
                    hmVar.CH = dVar;
                    hmVar.CG = str2;
                    p53.d dVarP2 = v.P();
                    String str3 = ckVar.C;
                    if (str3 != null) {
                        dVarP2.add(new n(new d5(str3).B, str2));
                    }
                    dVarP2.add(new f96.c(str2, ckVar.B.C));
                    dVarJ = v.J(dVarP2);
                }
                if (dVarJ != null) {
                    listV = dVarJ;
                }
            } else if (dfVar instanceof bj) {
                p53.d dVarP3 = v.P();
                bj bjVar = (bj) dfVar;
                b6 b6Var2 = bjVar.C;
                LinkedHashMap linkedHashMap3 = rVar.M;
                Collection collectionValues = linkedHashMap3.values();
                collectionValues.getClass();
                ArrayList arrayList = new ArrayList();
                for (Object obj : collectionValues) {
                    if (((f97.q) obj).D instanceof f8) {
                        arrayList.add(obj);
                    }
                }
                boolean z8 = linkedHashMap3.size() > arrayList.size();
                boolean z10 = b6Var2 instanceof f8;
                List list = listV;
                if (!z10 || !z8) {
                    ArrayList arrayList2 = new ArrayList(2);
                    if (!z10 && !arrayList.isEmpty()) {
                        Iterator it = arrayList.iterator();
                        if (it.hasNext()) {
                            Object next2 = it.next();
                            if (it.hasNext()) {
                                int i = ((f97.q) next2).C;
                                do {
                                    Object next3 = it.next();
                                    int i24 = ((f97.q) next3).C;
                                    if (i > i24) {
                                        next2 = next3;
                                        i = i24;
                                    }
                                } while (it.hasNext());
                            }
                            arrayList2.add(new f97.j(((f97.q) next2).B));
                            for (Map.Entry entry : linkedHashMap3.entrySet()) {
                                rVar.P.put(Integer.valueOf(((Number) entry.getKey()).intValue()), ((f97.q) entry.getValue()).D);
                            }
                            linkedHashMap3.clear();
                        } else {
                            k.B1();
                            return null;
                        }
                    }
                    String strB = rVar.B(linkedHashMap3.size());
                    int size = linkedHashMap3.size();
                    linkedHashMap3.put(Integer.valueOf(bjVar.B), new f97.q(strB, size, b6Var2));
                    arrayList2.add(new f97.k(strB, size, b6Var2));
                    list = arrayList2;
                }
                boolean zIsEmpty = list.isEmpty();
                List list2 = list;
                if (zIsEmpty) {
                    list2 = null;
                }
                if (list2 != null && (hVarC3 = rVar.C(list2)) != null) {
                    dVarP3.add(hVarC3);
                }
                if (rVar.Q) {
                    rVar.Q = false;
                    dVarP3.add(new f96.m(g04.m.CH));
                }
                if (rVar.R) {
                    rVar.R = false;
                    dVarP3.add(new f96.m(g04.v.CH));
                }
                listV = v.J(dVarP3);
            } else if (dfVar instanceof c89.bc_) {
                c89.bc_ bc_Var = (c89.bc_) dfVar;
                f97.q qVar2 = (f97.q) linkedHashMap2.get(Integer.valueOf(bc_Var.B));
                h hVarC4 = null;
                if (qVar2 != null) {
                    StringBuilder sb = qVar2.F;
                    String str4 = qVar2.B;
                    c89.b9 b9Var = bc_Var.C;
                    List listS = listV;
                    if (b9Var != null) {
                        if (b9Var instanceof c89.dm) {
                            listS = v.S(new f97.d(str4, ((c89.dm) b9Var).B));
                        } else if (b9Var instanceof dr) {
                            listS = v.S(new f97.d(str4, ((dr) b9Var).B));
                        } else if (b9Var instanceof fp) {
                            listS = v.S(new f97.d(str4, ((fp) b9Var).B));
                        } else if (b9Var instanceof c89.fk) {
                            listS = v.S(new f97.d(str4, ((c89.fk) b9Var).B));
                        } else if (b9Var instanceof c89.bv) {
                            boolean z11 = sb.length() == 0;
                            c89.bv bvVar2 = (c89.bv) b9Var;
                            sb.append(bvVar2.B);
                            b6 b6Var3 = qVar2.D;
                            listS = listV;
                            if (b6Var3 instanceof f2) {
                                listS = listV;
                                if (bvVar2.B.length() != 0) {
                                    String str5 = bvVar2.B;
                                    if (z11) {
                                        listS = v.S(new f97.h(f2.B((f2) b6Var3, new cm(str5), null, null, null, null, null, null, null, null, -17), str4));
                                    } else {
                                        listS = v.S(new f97.d(str4, str5));
                                    }
                                }
                            }
                        } else if (b9Var instanceof c89.m) {
                            listS = v.S(new f97.g(str4, ((c89.m) b9Var).B));
                        } else if (b9Var instanceof c89.k) {
                            listS = v.S(new f97.f(str4, ((c89.k) b9Var).B));
                        } else if (b9Var instanceof dv) {
                            listS = v.S(new f97.c(str4, ((dv) b9Var).B));
                        } else {
                            listS = listV;
                            if (b9Var instanceof f4) {
                                b6 b6Var4 = qVar2.D;
                                listS = listV;
                                if (b6Var4 instanceof f2) {
                                    f2 f2Var2 = (f2) b6Var4;
                                    f4 f4Var = (f4) b9Var;
                                    String str6 = f4Var.B;
                                    if (str6 == null) {
                                        str6 = f2Var2.H;
                                    }
                                    c1 c1Var = f4Var.C;
                                    if (c1Var == null) {
                                        c1Var = f2Var2.J;
                                    }
                                    String str7 = f4Var.D;
                                    if (str7 == null) {
                                        str7 = f2Var2.K;
                                    }
                                    String str8 = f4Var.F;
                                    if (str8 == null) {
                                        str8 = f2Var2.L;
                                    }
                                    String str9 = f4Var.G;
                                    if (str9 == null) {
                                        str9 = f2Var2.P;
                                    }
                                    String str10 = f4Var.H;
                                    if (str10 == null) {
                                        str10 = f2Var2.Q;
                                    }
                                    List list3 = f4Var.J;
                                    if (list3 == null) {
                                        list3 = f2Var2.R;
                                    }
                                    f2 f2VarB = f2.B(f2Var2, null, str6, c1Var, str7, str8, str9, str10, list3, null, -14817);
                                    qVar2.D = f2VarB;
                                    listS = v.S(new f97.m(f2VarB, str4));
                                }
                            }
                        }
                    }
                    boolean zIsEmpty2 = listS.isEmpty();
                    List list4 = listS;
                    if (zIsEmpty2) {
                        list4 = null;
                    }
                    if (list4 != null) {
                        hVarC4 = rVar.C(list4);
                    }
                }
                listV = v.V(hVarC4);
            } else if (dfVar instanceof bl) {
                bl blVar = (bl) dfVar;
                f97.q qVar3 = (f97.q) linkedHashMap2.get(Integer.valueOf(blVar.B));
                if (qVar3 != null) {
                    String str11 = qVar3.B;
                    StringBuilder sb2 = qVar3.F;
                    ArrayList arrayList3 = new ArrayList();
                    b6 b6Var5 = qVar3.D;
                    if (b6Var5 != null) {
                        if (b6Var5 instanceof dk) {
                            if (p70.q.H(blVar.F, Boolean.TRUE)) {
                                dk dkVarB = dk.B((dk) b6Var5, null, null, null, null, 63);
                                qVar3.D = dkVarB;
                                arrayList3.add(new f97.m(dkVarB, str11));
                            }
                        } else if (b6Var5 instanceof f2) {
                            String str12 = rVar.S;
                            rVar.J.invoke(b6Var5, str12 != null ? new d5(str12) : null);
                            if (str12 != null) {
                                f2 f2Var3 = (f2) b6Var5;
                                p pVarG2 = e68.q.G(f2Var3);
                                if (pVarG2.equals(lVar3)) {
                                    z = true;
                                    if (!((Boolean) rVar.F.invoke(f2Var3.D)).booleanValue() && (!p70.q.H(f2Var3.B3, Boolean.TRUE) || !((Boolean) b43Var.invoke(f2Var3.D)).booleanValue())) {
                                    }
                                } else if (!pVarG2.equals(mVar) && !(pVarG2 instanceof e68.n)) {
                                    k.X();
                                    return null;
                                }
                                z = false;
                            } else {
                                z = false;
                            }
                            if (z) {
                                rVar.G.invoke(b6Var5, sb2.toString(), str12 != null ? new d5(str12) : null);
                            }
                            if (sb2.length() == 0) {
                                lVar2 = null;
                            } else {
                                try {
                                    lVar2 = cVar.B(q10.b.C(cn.B), sb2.toString());
                                } catch (Throwable th) {
                                    lVar2 = new p51.l(th);
                                }
                                Throwable thB = p51.m.B(lVar2);
                                if (thB != null) {
                                    try {
                                        String strB4 = i3.b.B4(thB);
                                        List listT = v.T("tool_input_unreadable", strB4);
                                        z zVar = z.CF;
                                        Map mapSingletonMap = Collections.singletonMap("cause", strB4);
                                        mapSingletonMap.getClass();
                                        dp.C8(listT, zVar, "A tool call ended with input that was not valid JSON", null, false, mapSingletonMap, null, 184);
                                    } catch (Throwable unused) {
                                    }
                                    lVar2 = null;
                                }
                                sb2.setLength(0);
                                dVarP = v.P();
                                hVarC2 = rVar.C(arrayList3);
                                if (hVarC2 != null) {
                                    dVarP.add(hVarC2);
                                }
                                b6Var = qVar3.D;
                                if (b6Var instanceof f2) {
                                    f2Var = (f2) b6Var;
                                } else {
                                    f2Var = null;
                                }
                                if (f2Var != null) {
                                    pVarG = e68.q.G(f2Var);
                                    if (!(pVarG instanceof e68.n)) {
                                        if (pVarG.equals(lVar3) && !pVarG.equals(mVar)) {
                                            k.X();
                                            return null;
                                        }
                                        f2Var = null;
                                    }
                                    if (f2Var != null) {
                                        rVar.R = true;
                                        dVarP.add(new f96.m(new g04.w(f2Var)));
                                    }
                                }
                                dx dxVar = (dx) rVar.L.invoke(qVar3.D);
                                str = dxVar != null ? dxVar.B : null;
                                if (str != null) {
                                    dVarP.add(new f96.m(new t(new dx(str).B, qVar3.B, null)));
                                }
                                listV = v.J(dVarP);
                            }
                            cm cmVar = (cm) lVar2;
                            if (cmVar != null) {
                                f2 f2VarB2 = f2.B((f2) b6Var5, cmVar, null, null, null, null, null, null, null, null, -17);
                                qVar3.D = f2VarB2;
                                arrayList3.add(new f97.h(f2VarB2, str11));
                            }
                            f2 f2Var4 = (f2) b6Var5;
                            String str13 = f2Var4.F;
                            if (z && str13 != null && ((Boolean) b43Var.invoke(f2Var4.D)).booleanValue()) {
                                map.put(str13, qVar3);
                            }
                            sb2.setLength(0);
                            dVarP = v.P();
                            hVarC2 = rVar.C(arrayList3);
                            if (hVarC2 != null) {
                                dVarP.add(hVarC2);
                            }
                            b6Var = qVar3.D;
                            if (b6Var instanceof f2) {
                                f2Var = (f2) b6Var;
                            } else {
                                f2Var = null;
                            }
                            if (f2Var != null) {
                                pVarG = e68.q.G(f2Var);
                                if (!(pVarG instanceof e68.n)) {
                                    if (pVarG.equals(lVar3)) {
                                    }
                                    f2Var = null;
                                }
                                if (f2Var != null) {
                                    rVar.R = true;
                                    dVarP.add(new f96.m(new g04.w(f2Var)));
                                }
                            }
                            dx dxVar2 = (dx) rVar.L.invoke(qVar3.D);
                            if (dxVar2 != null) {
                            }
                            if (str != null) {
                                dVarP.add(new f96.m(new t(new dx(str).B, qVar3.B, null)));
                            }
                            listV = v.J(dVarP);
                        } else if (b6Var5 instanceof f0) {
                            dk0 dk0Var = rVar.K;
                            String str14 = rVar.S;
                            dk0Var.invoke(b6Var5, str14 != null ? new d5(str14) : null);
                            if (sb2.length() == 0) {
                                lVar = null;
                            } else {
                                try {
                                    String string = sb2.toString();
                                    c4.D6.getClass();
                                    lVar = cVar.B(q10.b.C(new q13.g(g51.p.C(c4.class), (byte) 0)), string);
                                } catch (Throwable th2) {
                                    lVar = new p51.l(th2);
                                }
                                Throwable thB2 = p51.m.B(lVar);
                                if (thB2 != null) {
                                    try {
                                        c92.h hVar = c92.k.B;
                                        c92.k.B(c92.j.CJ, "ToolResultContent", b8.B(thB2.getClass()).D());
                                    } catch (Throwable unused2) {
                                    }
                                    lVar = null;
                                }
                            }
                            List list5 = (List) lVar;
                            if (list5 != null) {
                                f0 f0VarB = f0.B((f0) b6Var5, list5, null, 2097135);
                                qVar3.D = f0VarB;
                                arrayList3.add(new f97.h(f0VarB, str11));
                            }
                            String str15 = ((f0) b6Var5).F;
                            if (str15 != null && (qVar = (f97.q) map.remove(str15)) != null) {
                                arrayList3.add(new f97.l(qVar.B));
                            }
                        } else if (b6Var5 instanceof c89.dp) {
                            c89.dp dpVarB38 = c89.dp.B38((c89.dp) b6Var5, blVar.C, null, null, blVar.G, 29);
                            qVar3.D = dpVarB38;
                            arrayList3.add(new f97.m(dpVarB38, str11));
                        }
                        arrayList3.add(new f97.l(str11));
                        sb2.setLength(0);
                        dVarP = v.P();
                        hVarC2 = rVar.C(arrayList3);
                        if (hVarC2 != null) {
                            dVarP.add(hVarC2);
                        }
                        b6Var = qVar3.D;
                        if (b6Var instanceof f2) {
                            f2Var = (f2) b6Var;
                        } else {
                            f2Var = null;
                        }
                        if (f2Var != null) {
                            pVarG = e68.q.G(f2Var);
                            if (!(pVarG instanceof e68.n)) {
                                if (pVarG.equals(lVar3)) {
                                }
                                f2Var = null;
                            }
                            if (f2Var != null) {
                                rVar.R = true;
                                dVarP.add(new f96.m(new g04.w(f2Var)));
                            }
                        }
                        dx dxVar3 = (dx) rVar.L.invoke(qVar3.D);
                        if (dxVar3 != null) {
                        }
                        if (str != null) {
                            dVarP.add(new f96.m(new t(new dx(str).B, qVar3.B, null)));
                        }
                        listV = v.J(dVarP);
                    } else {
                        k.X();
                        return null;
                    }
                }
            } else {
                List listS2 = null;
                if (dfVar instanceof bg) {
                    Integer num = ((bg) dfVar).B;
                    if (num != null) {
                        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
                            if (((Number) entry2.getKey()).intValue() >= num.intValue()) {
                                linkedHashMap4.put(entry2.getKey(), entry2.getValue());
                            }
                        }
                        Collection collectionValues2 = linkedHashMap4.values();
                        Set setKeySet = linkedHashMap2.keySet();
                        setKeySet.getClass();
                        Iterator it2 = setKeySet.iterator();
                        while (it2.hasNext()) {
                            if (((Integer) it2.next()).intValue() >= num.intValue()) {
                                it2.remove();
                            }
                        }
                        Collection collection = collectionValues2;
                        map.values().removeAll(p52.b2.DZ(collection));
                        Set setKeySet2 = linkedHashMap.keySet();
                        setKeySet2.getClass();
                        Iterator it3 = setKeySet2.iterator();
                        while (it3.hasNext()) {
                            if (((Integer) it3.next()).intValue() >= num.intValue()) {
                                it3.remove();
                            }
                        }
                        p53.d dVarP4 = v.P();
                        Iterator it4 = collection.iterator();
                        Object next4 = null;
                        if (it4.hasNext()) {
                            next4 = it4.next();
                            if (it4.hasNext()) {
                                int i39 = ((f97.q) next4).C;
                                do {
                                    Object next5 = it4.next();
                                    int i100 = ((f97.q) next5).C;
                                    if (i39 > i100) {
                                        next4 = next5;
                                        i39 = i100;
                                    }
                                } while (it4.hasNext());
                            }
                        }
                        f97.q qVar4 = (f97.q) next4;
                        if (qVar4 != null) {
                            dVarP4.add(new f97.j(qVar4.B));
                        }
                        if (linkedHashMap2.isEmpty()) {
                            List<p51.k> listBP = bk.BP(linkedHashMap);
                            linkedHashMap.clear();
                            ArrayList arrayList4 = new ArrayList(b3.B5(listBP, 10));
                            for (p51.k kVar : listBP) {
                                int iIntValue = ((Number) kVar.CF).intValue();
                                b6 b6Var6 = (b6) kVar.CG;
                                String strB2 = rVar.B(linkedHashMap2.size());
                                int size2 = linkedHashMap2.size();
                                linkedHashMap2.put(Integer.valueOf(iIntValue), new f97.q(strB2, size2, b6Var6));
                                arrayList4.add(new f97.k(strB2, size2, b6Var6));
                            }
                            dVarP4.addAll(arrayList4);
                        }
                        p53.d dVarJ2 = v.J(dVarP4);
                        if (dVarJ2.isEmpty()) {
                            dVarJ2 = null;
                        }
                        if (dVarJ2 != null && (hVarC = rVar.C(dVarJ2)) != null) {
                            listS2 = v.S(hVarC);
                        }
                        if (listS2 != null) {
                            listV = listS2;
                        }
                    }
                } else if (dfVar instanceof c8) {
                    c6 c6Var = ((c8) dfVar).B;
                    if (c6Var != null && (g3Var = c6Var.B) != null) {
                        listS2 = v.S(new f96.d(g3Var));
                    }
                    if (listS2 != null) {
                        listV = listS2;
                    }
                } else if (dfVar instanceof c89.cm) {
                    hmVar.CG = null;
                    if (rVar.T) {
                        listV = v.S(f96.b.CH);
                    }
                } else if (dfVar instanceof ch) {
                    ch chVar = (ch) dfVar;
                    c92.b9 b9Var2 = chVar.B;
                    f96.m mVar2 = new f96.m(new g04.r(b9Var2));
                    bz bzVarTT = b9Var2.TT();
                    f96.k kVar2 = null;
                    if (bzVarTT != null && (bvVar = bzVarTT.B) != null) {
                        kVar2 = new f96.k(bvVar, bb.D(chVar.B));
                    }
                    listV = p52.t.C0(new f96.p[]{mVar2, kVar2});
                } else if (dfVar instanceof c89.bz) {
                    rVar.Q = true;
                    c89.bz bzVar = (c89.bz) dfVar;
                    String str16 = bzVar.C;
                    listV = v.S(new f96.m(new g04.n(new dh(str16, bzVar.B, new f88.df(null), null, null, null, str16))));
                } else if (dfVar instanceof s) {
                    s sVar = (s) dfVar;
                    listV = v.S(new f96.m(new g04.j(new c89.q(sVar.B, sVar.C))));
                } else if (dfVar instanceof cp) {
                    listV = v.S(new f96.m(new g04.q((cp) dfVar, null)));
                } else if (dfVar instanceof bn) {
                    listV = v.S(f96.g.CH);
                } else if (dfVar instanceof c3) {
                    c3 c3Var = (c3) dfVar;
                    String str17 = c3Var.B;
                    f96.f fVar = null;
                    if (str17 != null) {
                        List list6 = c3Var.C;
                        boolean z12 = c3Var.D;
                        String str18 = c3Var.F;
                        if (str18 == null || str18.length() == 0) {
                            fkVar = fk.CF;
                        } else {
                            Iterator it5 = fk.CL.iterator();
                            do {
                                next = null;
                                if (!it5.hasNext()) {
                                    break;
                                }
                                next = it5.next();
                            } while (!b5.BX(((fk) next).name(), str18));
                            fkVar = (fk) next;
                            if (fkVar == null) {
                                fkVar = fk.CJ;
                            }
                        }
                        fVar = new f96.f(str17, list6, z12, fkVar, c3Var.G);
                    }
                    listV = v.V(fVar);
                } else if (!(dfVar instanceof w) && !(dfVar instanceof cq) && !(dfVar instanceof c89.c1)) {
                    boolean z13 = dfVar instanceof d8;
                }
            }
            hf hfVar = this.CG;
            hb hbVar = this.CM;
            ArrayList arrayList5 = new ArrayList();
            for (Object obj2 : listV) {
                f96.p pVar = (f96.p) obj2;
                if (pVar instanceof n) {
                    String str19 = ((n) pVar).B;
                    String strS = bd.S(hfVar, hbVar);
                    if (!(strS != null ? p70.q.H(str19, strS) : false)) {
                    }
                }
                arrayList5.add(obj2);
            }
            if (this.CK.H == 2) {
                String strFJ = this.CG.FJ();
                List list7 = bd.B;
                int size3 = arrayList5.size();
                int i101 = 0;
                boolean z14 = false;
                while (i101 < size3) {
                    Object obj3 = arrayList5.get(i101);
                    i101++;
                    f96.p pVar2 = (f96.p) obj3;
                    if (pVar2 != null) {
                        if (pVar2 instanceof f96.c) {
                            String str20 = ((f96.c) pVar2).C;
                            if (str20 != null && !str20.equals(strFJ)) {
                                throw new SavedMessageNotAnsweredException(strFJ);
                            }
                            z14 = true;
                        } else if ((pVar2 instanceof n) && p70.q.H(((n) pVar2).B, strFJ)) {
                            throw new SavedMessageNotAnsweredException(strFJ);
                        }
                    }
                }
                if (z14) {
                    this.CK.H = 3;
                }
            }
            if (!arrayList5.isEmpty()) {
                bc_ bc_Var2 = this.CF;
                g04.b2 b2Var = bc_Var2.KN;
                f94.v vVar = new f94.v(arrayList5, dfVar, this.CH, bc_Var2);
                xVar.CH = true;
                objJ = b2Var.J(vVar, xVar);
                if (objJ == bVar) {
                    return bVar;
                }
                bool = (Boolean) objJ;
                if (bool != null) {
                    gVar.F = bool.booleanValue();
                }
            }
        } else {
            bool = (Boolean) objJ;
            if (bool != null && (gVar = this.CL) != null) {
                gVar.F = bool.booleanValue();
            }
        }
        return p51.b2.B;
    }
}
