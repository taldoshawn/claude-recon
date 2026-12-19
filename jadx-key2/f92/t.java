package f92;

import c61.bm9;
import c61.bn0;
import c61.c68;
import c61.ch6;
import c61.d46;
import c61.kw;
import c61.t8;
import c70.lj;
import c70.qc;
import c70.w7;
import com.anthropic.claude.api.errors.ClaudeApiError$OtherApiError;
import com.anthropic.claude.api.errors.ClaudeApiError$RateLimitApiError;
import com.anthropic.claude.api.result.SpendTagsNotSavedException;
import com.anthropic.claude.core.telemetry.SilentException;
import d54.ss;
import d98.nv;
import f16.bt3;
import f16.db4;
import f60.hc;
import f60.j6;
import f60.j7;
import f60.j8;
import f60.j9;
import f60.jk;
import f60.jl;
import f60.jq;
import f60.k0;
import f62.j5;
import f88.hn;
import f88.hp;
import f88.hr;
import f88.jb;
import f88.jc;
import f88.jd;
import f88.jf;
import f88.jh;
import f88.jj;
import f88.jm;
import f88.jn;
import f88.jp;
import f88.jr;
import f88.js;
import f88.jt;
import f88.jw;
import f88.jx;
import f88.jz;
import f88.k1;
import f88.k3;
import f88.k4;
import f88.k5;
import f88.k7;
import f88.k9;
import f88.kb;
import f88.kf;
import f88.kh;
import f88.kl;
import f88.km;
import f88.kq;
import f88.ks;
import f88.kt;
import f88.kv;
import f88.kx;
import f88.kz;
import f88.l0;
import f88.l1;
import f88.l3;
import f88.l4;
import f88.l6;
import f88.l8;
import f88.l9;
import f88.lb;
import f88.lc;
import f88.ld;
import f88.lh;
import f88.lp;
import f88.lw;
import f88.m0;
import f88.m2;
import f88.m3;
import f88.m4;
import f88.m5;
import f88.m6;
import f88.m7;
import f88.m8;
import f88.m9;
import f88.mb;
import f88.md;
import f88.mf;
import f88.mh;
import f88.mj;
import f88.mk;
import f88.ml;
import f88.mm;
import f88.mn;
import f88.mp;
import f88.mq;
import f88.mr;
import f88.ms;
import f88.mt;
import f88.mv;
import f88.n5;
import f88.n7;
import f88.n8;
import f88.nc;
import f88.ph;
import f88.pj;
import f88.pk;
import f88.pm;
import f88.pn;
import f88.pp;
import f88.pt;
import f88.pw;
import f88.px;
import f88.pz;
import f88.q0;
import f88.q2;
import f88.q3;
import f88.q4;
import f88.q5;
import f88.q6;
import f88.q7;
import f88.q8;
import f88.q9;
import f88.qb;
import f88.qd;
import f88.qf;
import f88.qg;
import f88.qh;
import f88.qj;
import f88.qk;
import f88.ql;
import f88.qm;
import f88.qn;
import f88.qp;
import f88.qr;
import f88.qs;
import f88.qt;
import f88.qv;
import f88.qx;
import f88.qz;
import f88.r0;
import f88.r1;
import f88.r2;
import f88.r3;
import f88.r4;
import f88.r5;
import f88.r6;
import f88.r7;
import f88.r8;
import f88.r9;
import f88.rb;
import f88.rc;
import f88.rd;
import f88.rf;
import f88.rg;
import f88.rh;
import f88.rk;
import f88.rl;
import f88.rm;
import f88.rn;
import f88.rq;
import f88.rr;
import f88.rs;
import f88.rt;
import f88.rv;
import f88.rw;
import f88.rx;
import f88.rz;
import f88.s0;
import f88.s1;
import f88.s2;
import f88.s3;
import f88.s4;
import f88.s5;
import f88.s6;
import f88.s7;
import f88.s8;
import f88.s9;
import f88.sb;
import f88.sc;
import f88.sd;
import f88.sf;
import f88.sg;
import f88.sh;
import f88.sj;
import f88.sk;
import f88.sl;
import f88.sm;
import f88.sn;
import f88.sp;
import f88.sq;
import f88.sr;
import f88.st;
import f88.sv;
import f88.sw;
import f88.sx;
import f88.sz;
import f88.t0;
import f88.t1;
import f88.t2;
import f88.t3;
import f88.t4;
import f88.t5;
import f88.t6;
import f88.t7;
import f88.td;
import f88.tf;
import f88.tg;
import f88.th;
import f88.tj;
import f88.tk;
import f88.tp;
import f88.tq;
import f88.tw;
import f88.tx;
import f88.tz;
import f88.v1;
import f88.vf;
import f88.vg;
import f88.vh;
import f88.vj;
import f88.vk;
import f88.vl;
import f88.vm;
import f88.vn;
import f88.vp;
import f88.vq;
import f88.vv;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public abstract class t {
    public static final void B(bm bmVar, d21.bn bnVar) {
        int i = 1;
        switch (bnVar.ordinal()) {
            case 0:
                break;
            case 1:
                i = 4;
                break;
            case 2:
                i = 2;
                break;
            case 3:
                i = 3;
                break;
            case 4:
                i = 6;
                break;
            case 5:
                i = 5;
                break;
            case 6:
                i = 7;
                break;
            case 7:
                i = 8;
                break;
            case 8:
            default:
                i = 9;
                break;
            case 9:
                i = 0;
                break;
        }
        bmVar.M(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r0v2, types: [p52.b9] */
    public static final mn B0(bl blVar) {
        ?? arrayList;
        String strL = blVar.L();
        String strL2 = blVar.L();
        String strL3 = blVar.L();
        int iD = blVar.D();
        if (iD == 0) {
            arrayList = p52.b9.CF;
        } else {
            arrayList = new ArrayList(iD);
            do {
                arrayList.add(blVar.L());
                iD--;
            } while (iD > 0);
        }
        return new mn(strL, strL2, strL3, p52.b2.C9(arrayList, "", null, null, null, 62), blVar.L());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r10v2, types: [p52.b9] */
    public static final ArrayList B1(bl blVar) {
        ?? arrayList;
        int iD = blVar.D();
        if (iD == 0) {
            arrayList = p52.b9.CF;
        } else {
            arrayList = new ArrayList(iD);
            do {
                arrayList.add(new rf.c(blVar.L(), blVar.K(), blVar.F(), blVar.F(), blVar.K(), blVar.K()));
                iD--;
            } while (iD > 0);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            rf.c cVar = (rf.c) obj;
            if (Math.abs(cVar.C) <= Double.MAX_VALUE && Math.abs(cVar.D) <= Double.MAX_VALUE) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    public static final k16.b6 B2(bl blVar) {
        String strL = blVar.L();
        String strL2 = blVar.L();
        double dF = blVar.F();
        double dF2 = blVar.F();
        String strL3 = blVar.L();
        String strL4 = blVar.L();
        Set set = h9.B;
        if (strL.length() == 0 && (Math.abs(dF) > Double.MAX_VALUE || Math.abs(dF2) > Double.MAX_VALUE)) {
            return null;
        }
        if (strL.length() != 0) {
            if (strL3.length() == 0) {
                strL3 = null;
            }
            if (strL4.length() == 0) {
                strL4 = null;
            }
            return new k16.b3(strL, strL3, strL4);
        }
        if (strL2.length() == 0) {
            strL2 = null;
        }
        if (strL3.length() == 0) {
            strL3 = null;
        }
        if (strL4.length() == 0) {
            strL4 = null;
        }
        return new k16.b5(strL2, dF, dF2, strL3, strL4);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0036  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v2, types: [p52.b9] */
    public static final d23.b3 B3(bl blVar) {
        ?? arrayList;
        String strL = blVar.L();
        int iD = blVar.D();
        if (iD == 0) {
            arrayList = p52.b9.CF;
        } else {
            arrayList = new ArrayList(iD);
            do {
                arrayList.add(p76.v.X((int) blVar.G(), (int) blVar.G()));
                iD--;
            } while (iD > 0);
        }
        String strK = blVar.K();
        if (strK == null) {
            strK = null;
        } else {
            if (p79.x.D1(strK)) {
                strK = null;
            }
            if (strK == null) {
                strK = null;
            }
        }
        return new d23.b3(strL, strK, (List) arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v0, types: [p52.b9] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.util.ArrayList] */
    public static final br B4(bl blVar, db4 db4Var) {
        long jLongValue;
        String strL = blVar.L();
        int iD = blVar.D();
        ?? arrayList = p52.b9.CF;
        ?? arrayList2 = arrayList;
        if (iD != 0) {
            arrayList2 = new ArrayList(iD);
            do {
                arrayList2.add(S(blVar, strL));
                iD--;
            } while (iD > 0);
        }
        int iD2 = blVar.D();
        ?? arrayList3 = arrayList;
        if (iD2 != 0) {
            arrayList3 = new ArrayList(iD2);
            do {
                f88.v vVarS = S(blVar, strL);
                mb mbVarF = blVar.B() ? F(blVar) : null;
                f88.z zVar = f.B;
                arrayList3.add(gx.C(vVarS, mbVarF));
                iD2--;
            } while (iD2 > 0);
        }
        boolean zB = blVar.B();
        Long lJ = blVar.J();
        nv nvVar = (nv) db4Var.CF;
        if (lJ != null) {
            jLongValue = lJ.longValue();
        } else if (zB) {
            jLongValue = ((Number) nvVar.invoke()).longValue();
        } else {
            HashMap map = (HashMap) db4Var.CH;
            k32.d5 d5Var = new k32.d5(strL);
            Object objInvoke = map.get(d5Var);
            if (objInvoke == null) {
                objInvoke = nvVar.invoke();
                map.put(d5Var, objInvoke);
            }
            jLongValue = ((Number) objInvoke).longValue();
        }
        k3 k3VarBQ = BQ(blVar, db4Var, strL, jLongValue);
        int iD3 = blVar.D();
        if (iD3 != 0) {
            arrayList = new ArrayList(iD3);
            do {
                arrayList.add(new p52.bf(blVar.D(), F(blVar)));
                iD3--;
            } while (iD3 > 0);
        }
        ArrayList arrayList4 = !(arrayList2 instanceof ArrayList) ? null : (ArrayList) arrayList2;
        if (arrayList4 == null) {
            arrayList4 = new ArrayList();
        }
        br brVar = new br(k3VarBQ, arrayList4);
        brVar.D = arrayList3;
        brVar.F = zB;
        gx.B(brVar, arrayList);
        if (k3VarBQ.G) {
            h9.B(brVar);
        }
        return brVar;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0023  */
    /* JADX WARN: Code duplicated, block: B:8:0x0017  */
    public static final c84.d3 B5(bl blVar) {
        d12.c1 bxVar;
        String strL = blVar.L();
        String strK = blVar.K();
        String strK2 = blVar.K();
        if (strK == null) {
            strK = null;
        } else {
            if (strK.length() == 0) {
                strK = null;
            }
            if (strK == null) {
                strK = null;
            }
        }
        if (strK2 == null) {
            strK2 = null;
        } else {
            if (strK2.length() == 0) {
                strK2 = null;
            }
            if (strK2 == null) {
                strK2 = null;
            }
        }
        if (strK != null && strK2 != null) {
            bxVar = new d12.bv(strK, strK2);
        } else if (strK != null) {
            bxVar = new d12.bs(strK);
        } else {
            bxVar = null;
            if (strK2 != null) {
                bxVar = new d12.bx(strK2);
            }
        }
        if (strL.length() == 0) {
            return null;
        }
        return new c84.d3(strL, bxVar);
    }

    public static final f60.g1 B6(bl blVar) {
        vf vfVar = new vf(blVar.J(), blVar.J(), blVar.J(), blVar.J());
        Boolean boolBX = BX(blVar);
        f88.f0 f0VarM = M(blVar);
        kx kxVarBB = BB(blVar);
        l6 l3Var = kxVarBB != null ? new l3(kxVarBB) : l4.CH;
        Boolean boolBX2 = BX(blVar);
        int iP = blVar.P();
        int i = 0;
        if (iP != 0) {
            i = 1;
            if (iP != 1) {
                i = 3;
                if (iP == 2) {
                    i = 2;
                }
            }
        }
        return new f60.g1(l3Var, boolBX2, i, boolBX, vfVar, f0VarM, blVar.B(), 64);
    }

    public static final Long B7(bl blVar) {
        Double dValueOf = blVar.B() ? Double.valueOf(blVar.F()) : null;
        if (dValueOf != null) {
            return Long.valueOf((long) Math.floor(((dValueOf.doubleValue() + 9.783072E8d) * 1000.0d) + 5.0E-4d));
        }
        return null;
    }

    public static final p80.n B8(bl blVar) {
        if (!blVar.B()) {
            return null;
        }
        long jG = blVar.G();
        int iG = (int) blVar.G();
        p80.n nVar = p80.n.CH;
        return p80.h.C(jG, iG);
    }

    public static final k26.k B9(bl blVar) {
        String strL = blVar.L();
        String strK = blVar.K();
        k26.j jVar = null;
        switch (blVar.P()) {
            case 0:
                break;
            case 1:
                jVar = k26.j.CF;
                break;
            case 2:
                jVar = k26.j.CG;
                break;
            case 3:
                jVar = k26.j.CH;
                break;
            case 4:
                jVar = k26.j.CJ;
                break;
            case 5:
                jVar = k26.j.CK;
                break;
            case 6:
                jVar = k26.j.CL;
                break;
            case 7:
                jVar = k26.j.CM;
                break;
            case 8:
                jVar = k26.j.CN;
                break;
            default:
                jVar = k26.j.CP;
                break;
        }
        k26.k kVar = new k26.k(g25.b3.J(strL), strK, jVar);
        if (kVar.B.length() > 0) {
            return kVar;
        }
        return null;
    }

    public static final kx BB(bl blVar) {
        int iP = blVar.P();
        if (iP == 0) {
            return kx.CG;
        }
        if (iP == 1) {
            return kx.CH;
        }
        if (iP == 2) {
            return kx.CJ;
        }
        if (iP != 3) {
            return null;
        }
        return kx.CK;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.util.ArrayList] */
    public static final bh BC(bl blVar) {
        f88.fj fgVar;
        int iD = blVar.D();
        List list = p52.b9.CF;
        if (iD != 0) {
            ArrayList arrayList = new ArrayList(iD);
            do {
                String strL = blVar.L();
                String strK = blVar.K();
                String strK2 = blVar.K();
                String strK3 = blVar.K();
                String strK4 = blVar.K();
                int iD2 = blVar.D();
                ?? arrayList2 = list;
                if (iD2 != 0) {
                    arrayList2 = new ArrayList(iD2);
                    do {
                        String strL2 = blVar.L();
                        Set set = h9.B;
                        int iP = blVar.P();
                        if (iP != 0) {
                            fgVar = iP != 1 ? new f88.ff(strL2, blVar.B()) : new f88.fh(strL2, blVar.L());
                        } else {
                            fgVar = new f88.fg(strL2);
                        }
                        arrayList2.add(fgVar);
                        iD2--;
                    } while (iD2 > 0);
                }
                int iD3 = blVar.D();
                ?? arrayList3 = list;
                if (iD3 != 0) {
                    arrayList3 = new ArrayList(iD3);
                    do {
                        arrayList3.add(R(blVar));
                        iD3--;
                    } while (iD3 > 0);
                }
                arrayList.add(new f88.fk(strL, strK, strK3, strK2, strK4, arrayList2, arrayList3));
                iD--;
            } while (iD > 0);
            list = arrayList;
        }
        return new bh(list, blVar.K());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v2, types: [p52.b9] */
    public static final d21.bb BD(bl blVar) {
        ?? arrayList;
        d23.t tVarBK = BK(blVar);
        int iD = blVar.D();
        if (iD == 0) {
            arrayList = p52.b9.CF;
        } else {
            arrayList = new ArrayList(iD);
            do {
                arrayList.add(BH(blVar));
                iD--;
            } while (iD > 0);
        }
        List list = tVarBK.B;
        ArrayList arrayList2 = new ArrayList(p52.b3.B5(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList2.add(f07.bb.DG((d23.b1) it.next()));
        }
        String str = tVarBK.C;
        if (str == null) {
            str = null;
        }
        return new d21.bb(arrayList2, str, arrayList, tVarBK.D, tVarBK.F);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Iterable, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.util.ArrayList] */
    public static final rm BF(bl blVar) {
        String strL = blVar.L();
        int iD = blVar.D();
        List list = p52.b9.CF;
        if (iD != 0) {
            ArrayList arrayList = new ArrayList(iD);
            do {
                String strL2 = blVar.L();
                String strL3 = blVar.L();
                int iD2 = blVar.D();
                ?? arrayList2 = list;
                if (iD2 != 0) {
                    arrayList2 = new ArrayList(iD2);
                    do {
                        arrayList2.add(new bk(blVar.L(), blVar.B()));
                        iD2--;
                    } while (iD2 > 0);
                }
                String strL4 = blVar.L();
                String strK = blVar.K();
                String strK2 = blVar.K();
                String strK3 = blVar.K();
                Set set = h9.B;
                ArrayList arrayList3 = new ArrayList(p52.b3.B5(arrayList2, 10));
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    arrayList3.add(((bk) it.next()).B);
                }
                Iterator it2 = arrayList2.iterator();
                int i = 0;
                while (true) {
                    if (!it2.hasNext()) {
                        i = -1;
                        break;
                    }
                    if (((bk) it2.next()).C) {
                        break;
                    }
                    i++;
                }
                Integer numValueOf = Integer.valueOf(i);
                if (i < 0) {
                    numValueOf = null;
                }
                rm.b bVar = new rm.b(strL3, arrayList3, numValueOf, strL4, strK, strK2, strK3);
                arrayList.add(bVar.B38(strL2, bVar.B));
                iD--;
            } while (iD > 0);
            list = arrayList;
        }
        boolean zB = blVar.B();
        Set set2 = h9.B;
        if (list.isEmpty()) {
            return null;
        }
        return new rm(strL, list, zB, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v0, types: [p52.b9] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.util.ArrayList] */
    public static final f04.f4 BG(bl blVar) {
        c84.ff ffVar;
        c84.bv bvVar;
        int iP = blVar.P();
        d23.l lVar = null;
        if (iP != 0) {
            if (iP == 1) {
                lVar = d23.l.CF;
            } else if (iP != 2) {
                lVar = iP != 3 ? d23.l.CG : d23.l.CJ;
            } else {
                lVar = d23.l.CH;
            }
        }
        String strL = blVar.L();
        p80.n nVarBJ = blVar.B() ? BJ(blVar) : null;
        p80.n nVarBJ2 = blVar.B() ? BJ(blVar) : null;
        boolean zB = blVar.B();
        int iD = blVar.D();
        ?? arrayList = p52.b9.CF;
        ?? arrayList2 = arrayList;
        if (iD != 0) {
            arrayList2 = new ArrayList(iD);
            do {
                int iP2 = blVar.P();
                if (iP2 == 0) {
                    bvVar = c84.bv.CF;
                } else if (iP2 != 1) {
                    bvVar = iP2 != 2 ? c84.bv.CJ : c84.bv.CH;
                } else {
                    bvVar = c84.bv.CG;
                }
                arrayList2.add(bvVar);
                iD--;
            } while (iD > 0);
        }
        boolean zB2 = blVar.B();
        int iD2 = blVar.D();
        if (iD2 != 0) {
            arrayList = new ArrayList(iD2);
            do {
                int iP3 = blVar.P();
                if (iP3 == 0) {
                    ffVar = c84.ff.CF;
                } else if (iP3 != 1) {
                    ffVar = iP3 != 2 ? c84.ff.CJ : c84.ff.CH;
                } else {
                    ffVar = c84.ff.CG;
                }
                arrayList.add(ffVar);
                iD2--;
            } while (iD2 > 0);
        }
        int iP4 = blVar.P();
        d23.b8 b8Var = null;
        if (iP4 != 0) {
            if (iP4 == 1) {
                b8Var = d23.b8.CF;
            } else if (iP4 != 2) {
                b8Var = iP4 != 3 ? d23.b8.CJ : d23.b8.CH;
            } else {
                b8Var = d23.b8.CG;
            }
        }
        return new f04.f4(lVar, strL, nVarBJ, nVarBJ2, zB, (List) arrayList2, zB2, (List) arrayList, b8Var, blVar.B() ? BJ(blVar) : null);
    }

    public static final d21.bn BH(bl blVar) {
        switch (blVar.P()) {
            case 0:
                return d21.bn.JX;
            case 1:
                return d21.bn.CF;
            case 2:
                return d21.bn.CH;
            case 3:
                return d21.bn.CJ;
            case 4:
                return d21.bn.CG;
            case 5:
                return d21.bn.CL;
            case 6:
                return d21.bn.CK;
            case 7:
                return d21.bn.CM;
            default:
                return d21.bn.CN;
        }
    }

    public static final p80.n BJ(bl blVar) {
        long jG = blVar.G();
        p80.n nVar = p80.n.CH;
        return p80.h.B(jG);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.util.ArrayList] */
    public static final d23.t BK(bl blVar) {
        int iD = blVar.D();
        p52.b9 b9Var = p52.b9.CF;
        ?? arrayList = b9Var;
        if (iD != 0) {
            arrayList = new ArrayList(iD);
            do {
                arrayList.add(m.W(blVar));
                iD--;
            } while (iD > 0);
        }
        String strK = blVar.K();
        if (strK == null) {
            strK = null;
        }
        int iD2 = blVar.D();
        ?? arrayList2 = b9Var;
        if (iD2 != 0) {
            arrayList2 = new ArrayList(iD2);
            do {
                arrayList2.add(BH(blVar));
                iD2--;
            } while (iD2 > 0);
        }
        int iD3 = blVar.D();
        ?? arrayList3 = b9Var;
        if (iD3 != 0) {
            arrayList3 = new ArrayList(iD3);
            do {
                arrayList3.add(BH(blVar));
                iD3--;
            } while (iD3 > 0);
        }
        Map linkedHashMap = new LinkedHashMap();
        int iD4 = blVar.D();
        for (int i = 0; i < iD4; i++) {
            k32.bp bpVar = new k32.bp(blVar.L());
            int iD5 = blVar.D();
            ?? arrayList4 = b9Var;
            if (iD5 != 0) {
                arrayList4 = new ArrayList(iD5);
                do {
                    arrayList4.add(p76.v.X((int) blVar.G(), (int) blVar.G()));
                    iD5--;
                } while (iD5 > 0);
            }
            d23.b3 b3VarB3 = null;
            if (blVar.B()) {
                b3VarB3 = B3(blVar);
            }
            linkedHashMap.put(bpVar, new d23.b4(arrayList4, b3VarB3));
        }
        if (linkedHashMap.isEmpty()) {
            linkedHashMap = p52.bb.CF;
        }
        return new d23.t((List) arrayList, strK, (List) arrayList2, (List) arrayList3, linkedHashMap, blVar.K(), blVar.B(), blVar.B(), blVar.H());
    }

    public static final void BL(bm bmVar, Integer num, String str) {
        bmVar.M(num != null ? 1 : 0);
        if (num != null) {
            bmVar.D(num.intValue());
        }
        bmVar.G(str);
    }

    public static final c84.dv BM(bl blVar) {
        int iP = blVar.P();
        if (iP == 0) {
            return c84.dp.INSTANCE;
        }
        if (iP == 1) {
            return c84.ds.INSTANCE;
        }
        if (iP == 2) {
            return c84.dt.INSTANCE;
        }
        if (iP == 3) {
            return c84.dr.INSTANCE;
        }
        String strK = blVar.K();
        int iP2 = blVar.P();
        c84.dx dxVar = null;
        if (iP2 != 0) {
            dxVar = iP2 != 1 ? c84.dx.CG : c84.dx.CF;
        }
        boolean zB = blVar.B();
        if (strK == null) {
            return null;
        }
        if (!g65.b.B(strK)) {
            strK = null;
        }
        if (strK != null) {
            return new c84.dq(strK, dxVar, zB);
        }
        return null;
    }

    public static final t0 BN(bl blVar) {
        String strL = blVar.L();
        String strK = blVar.K();
        Boolean boolValueOf = blVar.B() ? Boolean.valueOf(blVar.B()) : null;
        k26.k kVarB9 = blVar.B() ? B9(blVar) : null;
        boolean zB = blVar.B();
        boolean zB2 = blVar.B();
        boolean zB3 = blVar.B();
        if (!k32.cw.B.H(strL)) {
            strL = null;
        }
        if (strL == null) {
            return null;
        }
        return zB3 ? new rb(strL, strK, boolValueOf) : new rl(boolValueOf, strL, strK, kVarB9, zB, zB2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [p52.b9] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.util.ArrayList] */
    public static final void BP(bl blVar, br brVar, String str) {
        f88.bb bbVarT;
        f88.v vVar;
        f88.bb bbVarC;
        int iD = blVar.D();
        int iD2 = blVar.D();
        ?? arrayList = p52.b9.CF;
        ?? arrayList2 = arrayList;
        if (iD2 != 0) {
            arrayList2 = new ArrayList(iD2);
            do {
                int iD3 = blVar.D();
                int iG = (int) blVar.G();
                String strK = blVar.K();
                boolean zB = blVar.B();
                f88.z zVar = f.B;
                int iP = blVar.P();
                if (iP == 0) {
                    bbVarT = T(blVar);
                } else if (iP != 1) {
                    bbVarT = null;
                    if (iP == 2) {
                        bbVarT = (f88.bb) V(blVar).CF;
                    }
                } else {
                    bbVarT = new f88.b0(blVar.J(), blVar.J());
                }
                if (brVar == null || (vVar = (f88.v) p52.b2.C4(brVar.C, iD3)) == null) {
                    vVar = null;
                } else {
                    f88.bc_ bc_Var = vVar.B;
                    if (bbVarT == null || (bbVarC = f.C(bbVarT, bc_Var.F)) == null) {
                        bbVarC = bc_Var.F;
                    }
                    if (!p70.q.H(bbVarC, bc_Var.F) || iG != bc_Var.D || zB != bc_Var.G) {
                        vVar = new f88.v(f.D(bbVarC, str, iG, strK, zB), vVar.C);
                    }
                }
                if (vVar != null) {
                    arrayList2.add(vVar);
                }
                iD2--;
            } while (iD2 > 0);
        }
        int iD4 = blVar.D();
        if (iD4 != 0) {
            arrayList = new ArrayList(iD4);
            do {
                f88.v vVarS = S(blVar, str);
                mb mbVarF = blVar.B() ? F(blVar) : null;
                f88.z zVar2 = f.B;
                arrayList.add(gx.C(vVarS, mbVarF));
                iD4--;
            } while (iD4 > 0);
        }
        f88.z zVar3 = f.B;
        if (brVar != null) {
            ArrayList arrayList3 = brVar.C;
            if (arrayList3.size() == iD) {
                int size = arrayList2.size();
                for (int i = 0; i < size; i++) {
                    arrayList3.set(i, arrayList2.get(i));
                }
                List list = brVar.D;
                ArrayList arrayList4 = new ArrayList(p52.b3.B5(arrayList, 10));
                int i24 = 0;
                for (Object obj : arrayList) {
                    int i39 = i24 + 1;
                    if (i24 < 0) {
                        p52.v.B3();
                        throw null;
                    }
                    f88.v vVar2 = (f88.v) obj;
                    f88.v vVar3 = (f88.v) p52.b2.C4(list, i24);
                    if (vVar3 != null) {
                        if (!vVar3.equals(vVar2)) {
                            vVar3 = null;
                        }
                        if (vVar3 != null) {
                            vVar2 = vVar3;
                        }
                    }
                    arrayList4.add(vVar2);
                    i24 = i39;
                }
                brVar.D = arrayList4;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0048  */
    /* JADX WARN: Code duplicated, block: B:367:0x07d4  */
    /* JADX WARN: Code duplicated, block: B:372:0x07de  */
    /* JADX WARN: Code duplicated, block: B:93:0x01e9  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r13v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r24v0 */
    /* JADX WARN: Type inference failed for: r24v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r24v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r25v0 */
    /* JADX WARN: Type inference failed for: r25v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r25v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r43v0 */
    /* JADX WARN: Type inference failed for: r43v1, types: [java.lang.Iterable, java.util.List] */
    /* JADX WARN: Type inference failed for: r43v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r46v0, types: [p52.b9] */
    /* JADX WARN: Type inference failed for: r46v2 */
    /* JADX WARN: Type inference failed for: r46v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r4v36 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r72v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r94v0, types: [java.util.List] */
    public static final k3 BQ(bl blVar, db4 db4Var, String str, long j) {
        c84.cd cdVar;
        tw twVar;
        c84.fk fkVar;
        tk thVar;
        ?? r6;
        boolean z;
        boolean z8;
        boolean z10;
        c89.cs csVar;
        mv mvVar;
        boolean zB;
        Object next;
        c84.r rVar;
        Object tzVar;
        String strK = blVar.K();
        if (strK == null) {
            strK = null;
        }
        int iP = blVar.P();
        c84.d0 d0Var = c84.d0.CF;
        c84.d0 d0Var2 = d0Var;
        if (iP == 0) {
            d0Var2 = c84.d0.CG;
        }
        int iG = (int) blVar.G();
        boolean zB2 = blVar.B();
        c84.g3 g3VarC2 = C2(blVar);
        Long lJ = blVar.J();
        int iP2 = blVar.P();
        if (iP2 != 0) {
            cdVar = null;
            if (iP2 != 12) {
                switch (iP2) {
                    case 2:
                    case 3:
                    case 4:
                        break;
                    case 5:
                        cdVar = c84.cd.CK;
                        break;
                    case 6:
                        cdVar = c84.cd.CJ;
                        break;
                    case 7:
                        cdVar = c84.cd.CL;
                        break;
                    case 8:
                        cdVar = c84.cd.CM;
                        break;
                    case 9:
                        cdVar = c84.cd.JZ;
                        break;
                    case 10:
                        cdVar = c84.cd.CP;
                        break;
                    default:
                        cdVar = c84.cd.CN;
                        break;
                }
            }
        } else {
            cdVar = c84.cd.CK;
        }
        boolean zB3 = blVar.B();
        int iD = blVar.D();
        ?? arrayList = p52.b9.CF;
        ?? arrayList2 = arrayList;
        if (iD != 0) {
            arrayList2 = new ArrayList(iD);
            do {
                String strK2 = blVar.K();
                String strK3 = blVar.K();
                String strK4 = blVar.K();
                String strK5 = blVar.K();
                String strK6 = blVar.K();
                String strK7 = blVar.K();
                String strK8 = blVar.K();
                String strL = blVar.L();
                String strL2 = blVar.L();
                String strK9 = blVar.K();
                String strK10 = blVar.K();
                String strK11 = blVar.K();
                long jG = blVar.G();
                int iG2 = (int) blVar.G();
                int iG3 = (int) blVar.G();
                int iP3 = blVar.P();
                char c = 0;
                if (iP3 != 0) {
                    c = 1;
                    if (iP3 != 1) {
                        c = 3;
                        if (iP3 == 2) {
                            c = 2;
                        }
                    }
                }
                int iP4 = blVar.P();
                c84.c1 c1Var = iP4 != 0 ? iP4 != 1 ? c84.c1.CG : c84.c1.CF : null;
                boolean zB4 = blVar.B();
                boolean zB5 = blVar.B();
                boolean zB6 = blVar.B();
                c84.fg fgVar = blVar.B() ? new c84.fg(blVar.G(), (int) blVar.G(), blVar.H()) : null;
                if (strK2 == null) {
                    strK2 = null;
                }
                String strBH = k33.b1.BH(strL2);
                Long lValueOf = Long.valueOf(jG);
                if (jG <= 0) {
                    lValueOf = null;
                }
                if (strK2 == null || zB4) {
                    tzVar = new tz(strL, strK2, strBH, c == 1, lValueOf, strK11, fgVar, strK8, c1Var, strK7);
                } else if (strK3 != null && c == 1) {
                    if (strK4 == null) {
                        strK4 = strK3;
                    }
                    c84.cc ccVar = new c84.cc(strK4, null, null, null, 14);
                    Integer numValueOf = Integer.valueOf(iG2);
                    if (iG2 <= 0) {
                        numValueOf = null;
                    }
                    Integer numValueOf2 = Integer.valueOf(iG3);
                    if (iG3 <= 0) {
                        numValueOf2 = null;
                    }
                    tzVar = new c84.cs(strK2, strL, ccVar, new c84.cc(strK3, numValueOf, numValueOf2, null, 8), lValueOf, strK6, strK8, m.S(strK5), strBH, strK10, 50288);
                } else if (strK3 == null || strK4 == null || c != 3) {
                    if (c != 2) {
                        strK4 = null;
                    }
                    String strS = m.S(strK4);
                    c84.cc ccVar2 = strS != null ? new c84.cc(strS, null, null, null, 14) : null;
                    c84.ck ckVar = c == 2 ? c84.ck.CF : zB5 ? c84.ck.CG : c84.ck.CH;
                    String strS2 = m.S(strK3);
                    Boolean boolValueOf = Boolean.valueOf(zB6);
                    if (!zB6) {
                        boolValueOf = null;
                    }
                    tzVar = new c84.cl(strK2, strL, strK7, lValueOf, ccVar2, ckVar, strK9, strS2, strK6, strK8, c1Var, boolValueOf, strBH, strK10, null, 262484);
                } else {
                    tzVar = new c84.cn(strK2, strL, new c84.cc(strK4, null, null, null, 14), new c84.c7(strK3), lValueOf, strK6, strK8, strBH, strK10, 4208);
                }
                arrayList2.add(tzVar);
                iD--;
            } while (iD > 0);
        }
        c84.p pVar = null;
        if (blVar.B()) {
            String strL3 = blVar.L();
            Iterator it = c84.r.K3.iterator();
            do {
                next = null;
                if (it.hasNext()) {
                    next = it.next();
                }
                rVar = (c84.r) next;
                if (rVar == null) {
                    rVar = c84.r.FLAG;
                }
                pVar = new c84.p(rVar, (String) null, 6);
            } while (!((c84.r) next).CF.equals(strL3));
            rVar = (c84.r) next;
            if (rVar == null) {
                rVar = c84.r.FLAG;
            }
            pVar = new c84.p(rVar, (String) null, 6);
        }
        String strK12 = blVar.K();
        if (strK12 == null) {
            strK12 = null;
        }
        int iP5 = blVar.P();
        tg tdVar = null;
        if (iP5 != 0) {
            tdVar = iP5 != 1 ? new td(new kh(blVar.B() ? Boolean.valueOf(blVar.B()) : null, blVar.K(), blVar.B()), 22) : new tf(48, blVar.H(), blVar.K(), blVar.B());
        }
        int iP6 = blVar.P();
        if (iP6 == 0) {
            twVar = tw.CK;
        } else if (iP6 == 2) {
            twVar = tw.CG;
        } else if (iP6 == 3) {
            twVar = tw.CH;
        } else if (iP6 != 4) {
            twVar = iP6 != 5 ? tw.CF : tw.CJ;
        } else {
            twVar = tw.CL;
        }
        tx txVar = new tx(twVar, blVar.K());
        boolean zB7 = blVar.B();
        String strK13 = blVar.K();
        String strK14 = blVar.K();
        boolean zB8 = blVar.B();
        int iD2 = blVar.D();
        ?? arrayList3 = arrayList;
        if (iD2 != 0) {
            arrayList3 = new ArrayList(iD2);
            do {
                arrayList3.add(blVar.L());
                iD2--;
            } while (iD2 > 0);
        }
        int iP7 = blVar.P();
        if (iP7 == 0) {
            fkVar = c84.fk.CF;
        } else if (iP7 != 1) {
            fkVar = iP7 != 2 ? c84.fk.CJ : c84.fk.CH;
        } else {
            fkVar = c84.fk.CG;
        }
        boolean zB9 = blVar.B();
        km kmVar = blVar.B() ? new km(blVar.K()) : null;
        boolean zB10 = blVar.B();
        int iD3 = blVar.D();
        ?? arrayList4 = arrayList;
        if (iD3 != 0) {
            arrayList4 = new ArrayList(iD3);
            do {
                arrayList4.add(new k32.d5(blVar.L()));
                iD3--;
            } while (iD3 > 0);
        }
        int iD4 = blVar.D();
        ?? arrayList5 = arrayList;
        if (iD4 != 0) {
            arrayList5 = new ArrayList(iD4);
            do {
                arrayList5.add(new f88.k(blVar.L()));
                iD4--;
            } while (iD4 > 0);
        }
        boolean zB11 = blVar.B();
        int iP8 = blVar.P();
        if (iP8 != 0) {
            thVar = null;
            if (iP8 == 1) {
                thVar = tj.CH;
            }
        } else {
            String strK15 = blVar.K();
            if (strK15 == null) {
                strK15 = null;
            }
            thVar = new th(strK15, blVar.B() ? new f88.cn(blVar.H(), blVar.H()) : null);
        }
        int iD5 = blVar.D();
        ?? arrayList6 = arrayList;
        if (iD5 != 0) {
            arrayList6 = new ArrayList(iD5);
            do {
                int iP9 = blVar.P();
                if (iP9 == 0) {
                    mvVar = null;
                    if (blVar.B()) {
                        String strL4 = blVar.L();
                        int i = blVar.P() == 0 ? 1 : 2;
                        Long lJ2 = blVar.J();
                        int iP10 = blVar.P();
                        int i24 = 4;
                        if (iP10 != 0) {
                            i24 = 0;
                            if (iP10 != 1) {
                                i24 = 1;
                                if (iP10 != 2) {
                                    i24 = 3;
                                    if (iP10 == 3) {
                                        i24 = 2;
                                    }
                                }
                            }
                        }
                        boolean zB12 = blVar.B();
                        mr mrVar = blVar.B() ? new mr(BS(blVar), BS(blVar), blVar.B() ? BS(blVar) : null, blVar.K()) : null;
                        int iP11 = blVar.P();
                        int i39 = 0;
                        if (iP11 != 0) {
                            i39 = 1;
                            if (iP11 != 1) {
                                i39 = 3;
                                if (iP11 == 2) {
                                    i39 = 2;
                                }
                            }
                        }
                        mvVar = new mv(strL4, new mp(i24, zB12, mrVar, i39, new mt(blVar.K(), blVar.K(), blVar.K(), blVar.B()), blVar.K()), i, lJ2);
                    }
                    if (mvVar == null) {
                        mvVar = new mv("unread", new mp(4, true, null, null, 60), 1, null);
                    }
                } else if (iP9 == 1) {
                    mvVar = new mv("received", new ld(blVar.L(), blVar.B(), blVar.B()), 1, null);
                } else if (iP9 == 2) {
                    mvVar = new mv(blVar.L(), new mq(B0(blVar), blVar.K()), blVar.P() == 0 ? 1 : 2, null);
                } else if (iP9 == 3) {
                    mvVar = new mv("blocked", new mh(B0(blVar)), 2, null);
                } else if (iP9 != 4) {
                    if (iP9 != 5) {
                        int i100 = blVar.P() == 0 ? 1 : 2;
                        boolean zB13 = blVar.B();
                        zB = blVar.B();
                        String strL5 = blVar.L();
                        String strL6 = blVar.L();
                        int iP12 = blVar.P();
                        int i101 = 2;
                        if (iP12 != 0) {
                            i101 = 1;
                            if (iP12 != 1) {
                                i101 = 4;
                                if (iP12 == 2) {
                                    i101 = 3;
                                }
                            }
                        }
                        mvVar = new mv(strL5, zB13 ? new mj(strL6) : new mm(p52.v.S(new ml(i101, strL5, strL6, blVar.L(), blVar.K(), blVar.K(), blVar.L()))), i100, null);
                    } else {
                        mvVar = new mv("fork", new mk(blVar.M(), blVar.B(), false), 1, null);
                    }
                    arrayList6.add(new p51.k(mvVar, Boolean.valueOf(zB)));
                    iD5--;
                } else {
                    mvVar = new mv(blVar.L(), new ms(blVar.L()), 2, null);
                }
                zB = false;
                arrayList6.add(new p51.k(mvVar, Boolean.valueOf(zB)));
                iD5--;
            } while (iD5 > 0);
        }
        p83.f fVarD = p84.k.CG;
        p83.f fVarAdd = fVarD;
        for (p51.k kVar : arrayList6) {
            mv mvVar2 = (mv) kVar.CF;
            boolean zBooleanValue = ((Boolean) kVar.CG).booleanValue();
            mv mvVar3 = (mv) p52.b2.CF(fVarAdd);
            f04.fs fsVar = mvVar3 != null ? mvVar3.JZ : null;
            f04.fs fsVar2 = mvVar2.JZ;
            fVarAdd = (zBooleanValue && (fsVar2 instanceof mm) && (fsVar instanceof mm)) ? ((p84.b) fVarAdd).set(p52.v.R(fVarAdd), (Object) mv.B38((mv) p52.b2.CC(fVarAdd), new mm(p52.b2.CZ(((mm) fsVar).N, ((mm) fsVar2).N)))) : ((p84.b) fVarAdd).add((Object) mvVar2);
        }
        int iD6 = blVar.D();
        ?? arrayList7 = arrayList;
        if (iD6 != 0) {
            arrayList7 = new ArrayList(iD6);
            do {
                p76.n nVar = new p76.n((int) blVar.G(), (int) blVar.G(), 1);
                f88.b6 b6VarB2 = m.B2(blVar);
                String strK16 = blVar.K();
                boolean zB14 = blVar.B();
                pn pnVar = null;
                if (blVar.B()) {
                    String strL7 = blVar.L();
                    pn.b bVar = blVar.B() ? new pn.b(blVar.L(), blVar.L(), blVar.B()) : null;
                    int iP13 = blVar.P();
                    pm pmVar = null;
                    if (iP13 != 0) {
                        pmVar = iP13 != 1 ? iP13 != 2 ? pm.CH : pm.CG : pm.CF;
                    }
                    pnVar = new pn(strL7, bVar, pmVar);
                }
                arrayList7.add(new pp(nVar, pnVar, b6VarB2, strK16, zB14));
                iD6--;
            } while (iD6 > 0);
        }
        pk pkVarBW = blVar.B() ? BW(blVar) : null;
        int iD7 = blVar.D();
        ?? arrayList8 = arrayList;
        if (iD7 != 0) {
            arrayList8 = new ArrayList(iD7);
            do {
                arrayList8.add(new k4(blVar.P() == 0 ? new l9(blVar.L()) : new lb(blVar.L(), blVar.L()), blVar.K(), blVar.B() ? new l8((int) blVar.G(), (int) blVar.G()) : null));
                iD7--;
            } while (iD7 > 0);
        }
        boolean zB15 = blVar.B();
        String strK17 = blVar.K();
        int iD8 = blVar.D();
        ?? arrayList9 = arrayList;
        if (iD8 != 0) {
            arrayList9 = new ArrayList(iD8);
            do {
                if (blVar.P() == 0) {
                    String strL8 = blVar.L();
                    c89.cd ccVar3 = strL8.equals("self_harm_risk") ? c89.cb.B : strL8.equals("election") ? c89.c9.B : new c89.cc(strL8);
                    c89.b bVar2 = null;
                    if (blVar.B()) {
                        String strL9 = blVar.L();
                        String strL10 = blVar.L();
                        String strK18 = blVar.K();
                        String strK19 = blVar.K();
                        String strK20 = blVar.K();
                        String strK21 = blVar.K();
                        if (strK21 == null) {
                            strK21 = null;
                        }
                        bVar2 = new c89.b(strL9, strL10, strK18, strK19, blVar.K(), strK20, strK21, blVar.K());
                    }
                    csVar = new c89.cs(new c89.d6(ccVar3, bVar2), null);
                } else {
                    csVar = new c89.cs(null, blVar.L());
                }
                arrayList9.add(csVar);
                iD8--;
            } while (iD8 > 0);
        }
        if (arrayList9.isEmpty()) {
            r6 = c89.cv.D;
        } else {
            p51.h[] hVarArr = c89.cv.C;
            r6 = arrayList9;
        }
        l79.k kVar2 = null;
        if (blVar.B()) {
            byte[] bArrC = blVar.C();
            int iD9 = blVar.D();
            if (iD9 != 0) {
                arrayList = new ArrayList(iD9);
                do {
                    arrayList.add(blVar.L());
                    iD9--;
                } while (iD9 > 0);
            }
            kVar2 = new l79.k(bArrC, (Object) arrayList, blVar.B(), (byte) 11);
        }
        if (!arrayList2.isEmpty()) {
            ArrayList arrayList10 = new ArrayList();
            for (Object obj : arrayList2) {
                if (obj instanceof tz) {
                    arrayList10.add(obj);
                }
            }
            fVarD = p83.b.D(arrayList10);
        }
        p83.f fVarD2 = null;
        if (!arrayList2.isEmpty()) {
            ArrayList arrayList11 = new ArrayList();
            for (Object obj2 : arrayList2) {
                if (obj2 instanceof c84.cq) {
                    arrayList11.add(obj2);
                }
            }
            if (arrayList11.isEmpty()) {
                arrayList11 = null;
            }
            if (arrayList11 != null) {
                fVarD2 = p83.b.D(arrayList11);
            }
        }
        p83.f fVarJ = m.J(arrayList5);
        p83.f fVarJ2 = m.J(arrayList4);
        c84.d0 d0Var3 = d0Var2;
        if (d0Var3 != d0Var || ((p52.b) fVarAdd).isEmpty()) {
            z = false;
        } else {
            ListIterator listIterator = ((p84.b) fVarAdd).listIterator(0);
            while (true) {
                if (listIterator.hasNext()) {
                    mv mvVar4 = (mv) listIterator.next();
                    if (mvVar4.K0 != 2) {
                        mp mpVarB40 = mvVar4.B40();
                        z = true;
                        if ((mpVarB40 != null ? mpVarB40.N : 0) == 0) {
                            mp mpVarB41 = mvVar4.B40();
                            if ((mpVarB41 != null ? mpVarB41.Q : null) != null) {
                            }
                        }
                    }
                } else {
                    z = false;
                }
            }
        }
        p83.f fVarJ3 = m.J(arrayList7);
        p83.f fVarJ4 = m.J(arrayList8);
        if (strK17 == null) {
            strK17 = null;
        }
        k3 k3Var = new k3(str, strK, d0Var2, iG, zB2, false, g3VarC2, Long.valueOf(j), lJ, null, cdVar, null, false, false, kmVar, null, null, null, null, fVarD2, fVarD, fVarJ, pVar, strK12, tdVar, txVar, zB7, fVarAdd, strK13, strK14, zB8, arrayList3, fkVar, zB9, fVarJ2, zB11, thVar, pkVarBW, fVarJ3, false, null, false, fVarJ4, zB15, false, false, false, false, null, strK17, null, zB10, z, r6, zB3, 1013280, 117391104);
        if (kVar2 != null) {
            b19.f fVar = (b19.f) db4Var.CG;
            k3 k3VarC = null;
            if (fVar != null) {
                f70.l lVar = (f70.l) fVar.CH;
                byte[] bArr = (byte[]) kVar2.CH;
                List list = (List) kVar2.CJ;
                boolean z11 = kVar2.CG;
                f70.b4 b4Var = f70.b4.B;
                c68 c68Var = (c68) c68.KX.H(bArr);
                String strC9 = lVar.B ? p52.b2.C9(list, "\n\n", null, null, null, 62) : "";
                if (fVar.CF) {
                    z8 = d0Var3 != d0Var;
                }
                boolean z12 = fVar.CG;
                if (z12) {
                    z10 = z11;
                }
                k3VarC = f70.b4.C(k3Var, c68Var, strC9, z8, lVar, new f70.z(z12, z10), (String) fVar.CJ);
            }
            if (k3VarC != null) {
                return k3VarC;
            }
        }
        return k3Var;
    }

    /* JADX WARN: Code duplicated, block: B:57:0x014e  */
    public static final s BR(l88.cr crVar, String str, Integer num, List list, hc hcVar) {
        boolean z;
        int i;
        c84.cd cdVar;
        bm bmVar = new bm();
        m.N(bmVar, crVar);
        bmVar.H(str);
        bmVar.M(num != null ? 1 : 0);
        if (num != null) {
            bmVar.D(num.intValue());
        }
        bmVar.P(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            v vVar = (v) it.next();
            String str2 = vVar.B;
            String str3 = vVar.C;
            String str4 = vVar.D;
            String str5 = vVar.F;
            bmVar.H(str2);
            bmVar.G(str3);
            bmVar.H(str4);
            bmVar.G(str5);
            bmVar.M(0);
        }
        bmVar.M(hcVar != null ? 1 : 0);
        if (hcVar != null) {
            Boolean bool = hcVar.KB;
            List list2 = hcVar.K3;
            jl jlVar = hcVar.JX;
            boolean z8 = jlVar.B instanceof jq;
            List list3 = hcVar.K4;
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list3) {
                if (((c84.g6) obj).H == null || !z8) {
                    arrayList2.add(obj);
                } else {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            int size = arrayList2.size();
            int i24 = 0;
            while (i24 < size) {
                Object obj2 = arrayList2.get(i24);
                i24++;
                if (((c84.g6) obj2).G.length() > 0) {
                    arrayList3.add(obj2);
                } else {
                    arrayList4.add(obj2);
                }
            }
            ArrayList arrayList5 = new ArrayList();
            ArrayList arrayList6 = new ArrayList();
            for (Object obj3 : list2) {
                c84.cq cqVar = (c84.cq) obj3;
                c84.cl clVar = cqVar instanceof c84.cl ? (c84.cl) cqVar : null;
                if ((clVar != null ? clVar.X : null) != null) {
                    arrayList5.add(obj3);
                } else {
                    arrayList6.add(obj3);
                }
            }
            ArrayList arrayList7 = new ArrayList(p52.b3.B5(list2, 10));
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList7.add(Boolean.valueOf(((c84.cq) it2.next()).R6()));
            }
            ArrayList arrayList8 = new ArrayList(p52.b3.B5(arrayList2, 10));
            int size2 = arrayList2.size();
            int i39 = 0;
            while (i39 < size2) {
                Object obj4 = arrayList2.get(i39);
                i39++;
                arrayList8.add(Boolean.valueOf(((c84.g6) obj4).J));
            }
            ArrayList arrayListCZ = p52.b2.CZ(arrayList7, arrayList8);
            if (!z8 && (cdVar = jlVar.C) != c84.cd.CM) {
                z = c00.h.R(cdVar);
            }
            String str6 = hcVar.K0;
            List listS = p52.v.S(hcVar.B48());
            ArrayList arrayList9 = new ArrayList();
            for (Object obj5 : listS) {
                if (((String) obj5).length() > 0) {
                    arrayList9.add(obj5);
                }
            }
            ArrayList arrayList10 = new ArrayList(p52.b3.B5(arrayList, 10));
            int size3 = arrayList.size();
            int i100 = 0;
            while (i100 < size3) {
                Object obj6 = arrayList.get(i100);
                i100++;
                c84.g6 g6Var = (c84.g6) obj6;
                arrayList10.add(g6Var.H + g6Var.G);
            }
            int i101 = 0;
            String strC9 = p52.b2.C9(p52.b2.CZ(arrayList9, arrayList10), "\n\n", null, null, null, 62);
            Collection collectionB8 = z ? k33.b1.B8(hcVar.K2) : p52.b9.CF;
            if (z8 || arrayListCZ.isEmpty()) {
                i = 0;
            } else {
                if (!arrayListCZ.isEmpty()) {
                    int size4 = arrayListCZ.size();
                    while (true) {
                        if (i101 < size4) {
                            Object obj7 = arrayListCZ.get(i101);
                            i101++;
                            if (!((Boolean) obj7).booleanValue()) {
                                i = 0;
                            }
                        }
                    }
                }
                i = 1;
            }
            int i102 = 0;
            if (hcVar.KC && p70.q.H(bool, Boolean.TRUE) && arrayList3.isEmpty()) {
                i102 = 1;
            }
            int i103 = jlVar.C == c84.cd.K0 ? 1 : 0;
            Collection collection = hcVar.K8;
            String str7 = hcVar.KJ;
            if (str7 == null) {
                str7 = null;
            }
            m2 m2Var = hcVar.KF;
            int i104 = 1;
            if (m2Var != null) {
                int iOrdinal = m2Var.ordinal();
                i104 = 2;
                if (iOrdinal != 0) {
                    i104 = 3;
                    if (iOrdinal != 1) {
                        i104 = 5;
                        if (iOrdinal != 2) {
                            i104 = 6;
                        }
                    }
                }
            }
            ArrayList arrayList11 = new ArrayList(p52.b3.B5(arrayList4, 10));
            int size5 = arrayList4.size();
            int i105 = 0;
            while (true) {
                String str8 = "";
                if (i105 >= size5) {
                    break;
                }
                Object obj8 = arrayList4.get(i105);
                i105++;
                c84.g6 g6Var2 = (c84.g6) obj8;
                String str9 = g6Var2.B;
                if (str9 == null) {
                    str9 = null;
                }
                if (str9 != null) {
                    str8 = str9;
                }
                arrayList11.add(new c(g6Var2.D, str8, g6Var2.C, g6Var2.F));
            }
            ArrayList arrayList12 = new ArrayList(p52.b3.B5(arrayList6, 10));
            int size6 = arrayList6.size();
            int i106 = 0;
            while (i106 < size6) {
                Object obj9 = arrayList6.get(i106);
                i106++;
                c84.cq cqVar2 = (c84.cq) obj9;
                String strMB = cqVar2.MB();
                String strW = b96.b.W(cqVar2);
                Long lC = f70.bw.C(cqVar2);
                long jLongValue = lC != null ? lC.longValue() : 0L;
                c84.cl clVar2 = cqVar2 instanceof c84.cl ? (c84.cl) cqVar2 : null;
                String str10 = clVar2 != null ? clVar2.N : null;
                if (str10 == null) {
                    str10 = "";
                }
                arrayList12.add(new c(jLongValue, strMB, strW, str10));
            }
            ArrayList arrayListCZ2 = p52.b2.CZ(arrayList11, arrayList12);
            ArrayList arrayList13 = new ArrayList(p52.b3.B5(arrayList5, 10));
            int size7 = arrayList5.size();
            int i107 = 0;
            while (i107 < size7) {
                Object obj10 = arrayList5.get(i107);
                i107++;
                c84.cq cqVar3 = (c84.cq) obj10;
                cqVar3.getClass();
                c84.cl clVar3 = (c84.cl) cqVar3;
                String str11 = clVar3.X;
                if (str11 == null) {
                    str11 = "";
                }
                arrayList13.add(new h2(clVar3.H, str11));
            }
            k26.b9 b9Var = hcVar.KK;
            List<k4> list4 = hcVar.K9;
            f60.fb fbVar = jlVar.D.P;
            List<f88.bv> list5 = hcVar.KG;
            List list6 = hcVar.KH;
            ArrayList arrayList14 = new ArrayList(p52.b3.B5(list6, 10));
            Iterator it3 = list6.iterator();
            while (it3.hasNext()) {
                arrayList14.add(((k32.c) it3.next()).B);
            }
            jk jkVar = hcVar.K7;
            bmVar.H(str6);
            bmVar.H(strC9);
            bmVar.J(collectionB8);
            bmVar.M(bool != null ? 1 : 0);
            if (bool != null) {
                bmVar.M(bool.booleanValue() ? 1 : 0);
            }
            bmVar.M(i);
            bmVar.M(i102);
            bmVar.M(i103);
            bmVar.J(collection);
            bmVar.G(str7);
            bmVar.M(d2.fn.X(i104));
            bmVar.P(arrayList3.size());
            int size8 = arrayList3.size();
            int i108 = 0;
            while (i108 < size8) {
                Object obj11 = arrayList3.get(i108);
                i108++;
                c84.g6 g6Var3 = (c84.g6) obj11;
                String str12 = g6Var3.C;
                long j = g6Var3.D;
                String str13 = g6Var3.F;
                String str14 = g6Var3.G;
                bmVar.H(str12);
                bmVar.D(j);
                bmVar.H(str13);
                bmVar.H(str14);
            }
            bmVar.P(arrayListCZ2.size());
            int size9 = arrayListCZ2.size();
            int i109 = 0;
            while (i109 < size9) {
                Object obj12 = arrayListCZ2.get(i109);
                i109++;
                c cVar = (c) obj12;
                String str15 = cVar.B;
                String str16 = cVar.C;
                long j30 = cVar.D;
                String str17 = cVar.F;
                bmVar.H(str15);
                bmVar.H(str16);
                bmVar.D(j30);
                bmVar.H(str17);
            }
            bmVar.P(arrayList13.size());
            int size10 = arrayList13.size();
            int i110 = 0;
            while (i110 < size10) {
                Object obj13 = arrayList13.get(i110);
                i110++;
                h2 h2Var = (h2) obj13;
                String str18 = h2Var.B;
                Long l = h2Var.C;
                bmVar.H(str18);
                bmVar.M(l != null ? 1 : 0);
                if (l != null) {
                    bmVar.D(l.longValue());
                }
            }
            bmVar.M(b9Var != null ? 1 : 0);
            if (b9Var != null) {
                String str19 = b9Var.B;
                String str20 = b9Var.C;
                List<p51.k> list7 = b9Var.D;
                ArrayList arrayList15 = new ArrayList(p52.b3.B5(list7, 10));
                for (p51.k kVar : list7) {
                    arrayList15.add(new gv((String) kVar.CF, (String) kVar.CG));
                }
                bmVar.H(str19);
                bmVar.H(str20);
                bmVar.P(arrayList15.size());
                int size11 = arrayList15.size();
                int i111 = 0;
                while (i111 < size11) {
                    Object obj14 = arrayList15.get(i111);
                    i111++;
                    gv gvVar = (gv) obj14;
                    String str21 = gvVar.B;
                    String str22 = gvVar.C;
                    bmVar.H(str21);
                    bmVar.H(str22);
                }
            }
            bmVar.P(list4.size());
            for (k4 k4Var : list4) {
                String str23 = k4Var.C;
                lc lcVar = k4Var.B;
                bmVar.G(str23);
                if (lcVar instanceof l9) {
                    String str24 = ((l9) lcVar).B;
                    bmVar.M(0);
                    bmVar.H(str24);
                } else {
                    String str25 = ((lb) lcVar).B;
                    bmVar.M(1);
                    bmVar.H(str25);
                }
            }
            bmVar.M(fbVar != null ? 1 : 0);
            if (fbVar != null) {
                String str26 = fbVar.B;
                String str27 = fbVar.C;
                bmVar.M(1);
                bmVar.H(str26);
                bmVar.H(str27);
            }
            bmVar.P(list5.size());
            for (f88.bv bvVar : list5) {
                String str28 = bvVar.B;
                int i112 = bvVar.C;
                String str29 = bvVar.D;
                if (str29 == null) {
                    str29 = "";
                }
                String str30 = bvVar.F;
                if (str30 == null) {
                    str30 = "";
                }
                String str31 = bvVar.G;
                boolean z10 = bvVar.H;
                bmVar.H(str28);
                bmVar.D(i112);
                bmVar.H(str29);
                bmVar.H(str30);
                bmVar.H(str31);
                bmVar.M(z10 ? 1 : 0);
            }
            bmVar.J(arrayList14);
            bmVar.M(jkVar != null ? 1 : 0);
            if (jkVar != null) {
                String str32 = jkVar.B;
                String str33 = jkVar.C;
                bmVar.H(str32);
                bmVar.H(str33);
            }
        }
        return new s(0L, 8, bmVar.L());
    }

    public static final k1 BS(bl blVar) {
        String strL = blVar.L();
        String strL2 = blVar.L();
        String strL3 = blVar.L();
        String strB = k33.h.B(strL2);
        String strB2 = strB != null ? k33.b0.B(strB) : null;
        if (strB2 == null) {
            strB2 = "";
        }
        return new k1(strL, strB2, strL3);
    }

    public static final sr BT(bl blVar) {
        switch (blVar.P()) {
            case 0:
                return null;
            case 1:
                return sr.CF;
            case 2:
                return sr.CG;
            case 3:
                return sr.CH;
            case 4:
                return sr.CJ;
            case 5:
                return sr.CK;
            case 6:
                return sr.CL;
            case 7:
                return sr.CM;
            case 8:
                return sr.CN;
            case 9:
                return sr.CP;
            case 10:
                return sr.JX;
            case 11:
                return sr.JZ;
            case 12:
                return sr.K0;
            default:
                return sr.K1;
        }
    }

    public static final void BV(bm bmVar, List list) {
        bmVar.P(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            f60.k kVar = (f60.k) it.next();
            String str = kVar.B;
            String str2 = kVar.C;
            bmVar.H(str);
            bmVar.H(str2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Iterable, java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v2, types: [p52.b9] */
    public static final pk BW(bl blVar) {
        ?? arrayList;
        pj pjVar;
        String strL = blVar.L();
        boolean zB = blVar.B();
        int iD = blVar.D();
        if (iD == 0) {
            arrayList = p52.b9.CF;
        } else {
            arrayList = new ArrayList(iD);
            do {
                String strL2 = blVar.L();
                int iP = blVar.P();
                if (iP == 0) {
                    pjVar = pj.CF;
                } else if (iP == 1) {
                    pjVar = pj.CG;
                } else if (iP != 2) {
                    pjVar = iP != 3 ? pj.CK : pj.CJ;
                } else {
                    pjVar = pj.CH;
                }
                int iP2 = blVar.P();
                ph phVar = null;
                if (iP2 != 0) {
                    if (iP2 == 1) {
                        phVar = ph.CF;
                    } else if (iP2 != 2) {
                        phVar = iP2 != 3 ? ph.CJ : ph.CH;
                    } else {
                        phVar = ph.CG;
                    }
                }
                arrayList.add(new pk.b(strL2, pjVar, phVar));
                iD--;
            } while (iD > 0);
        }
        if (p79.x.D1(strL) || arrayList.isEmpty()) {
            return null;
        }
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (p79.x.D1(((pk.b) it.next()).B)) {
                    return null;
                }
            }
        }
        return new pk(arrayList, strL, zB);
    }

    public static final Boolean BX(bl blVar) {
        if (blVar.B()) {
            return Boolean.valueOf(blVar.B());
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:157:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:336:0x0606  */
    /* JADX WARN: Code duplicated, block: B:436:0x07eb  */
    /* JADX WARN: Code duplicated, block: B:508:0x09b8  */
    /* JADX WARN: Code duplicated, block: B:553:0x0aab  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v12, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r14v13, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r21v0 */
    /* JADX WARN: Type inference failed for: r21v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r21v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r4v44, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v45, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v48, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v10, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r5v11, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v32, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r73v0, types: [p52.b9] */
    /* JADX WARN: Type inference failed for: r73v1, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r73v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Iterable, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.util.ArrayList] */
    public static final h3 BZ(bl blVar) {
        vv vvVar;
        kb kbVar;
        List listF;
        l1 l1VarF;
        kf kfVar;
        m8 m7Var;
        List list;
        List listF2;
        String str;
        String strV;
        kz kzVar;
        vh vhVar;
        int iP;
        f88.f6 f4Var;
        boolean zB = blVar.B();
        Long lB7 = B7(blVar);
        boolean zB2 = blVar.B();
        ?? arrayList = p52.b9.CF;
        n5 n5Var = null;
        if (zB2) {
            String strL = blVar.L();
            String strL2 = blVar.L();
            Long lB8 = B7(blVar);
            f88.g gVar = null;
            if (blVar.B()) {
                String strL3 = blVar.L();
                String strK = blVar.K();
                String strK2 = blVar.K();
                String strL4 = blVar.L();
                String strK3 = blVar.K();
                f88.d dVar = (strL4.length() == 0 || strK3 == null) ? null : new f88.d(strL4, strK3);
                int iD = blVar.D();
                ?? arrayList2 = arrayList;
                if (iD != 0) {
                    arrayList2 = new ArrayList(iD);
                    do {
                        String strL5 = blVar.L();
                        String strL6 = blVar.L();
                        f88.b2 b2Var = blVar.P() == 0 ? f88.b2.CG : f88.b2.CF;
                        int iP2 = blVar.P();
                        f88.b3.b bVar = strL6.length() != 0 ? new f88.b3.b(strL5, strL6, b2Var, iP2 != 0 ? iP2 != 1 ? f88.b1.CH : f88.b1.CG : f88.b1.CF, blVar.B(), blVar.B(), 48) : null;
                        if (bVar != null) {
                            arrayList2.add(bVar);
                        }
                        iD--;
                    } while (iD > 0);
                }
                f88.c cVar = blVar.B() ? new f88.c(blVar.L()) : null;
                String strL7 = blVar.L();
                int iP3 = blVar.P();
                f88.f fVar = iP3 != 0 ? iP3 != 1 ? f88.f.CH : f88.f.CG : f88.f.CF;
                String strK4 = blVar.K();
                if (strK4 == null) {
                    strK4 = null;
                }
                String strK5 = blVar.K();
                if (strK5 == null) {
                    strK5 = null;
                }
                gVar = new f88.g(strL3, strK, strK2, dVar, arrayList2, cVar, strL7, fVar, strK4, strK5);
            }
            boolean zB3 = blVar.B();
            n5Var = null;
            if (gVar != null) {
                n5Var = new n5(strL, strL2, gVar, lB8, zB3);
            }
        }
        boolean zB4 = blVar.B();
        boolean zB5 = blVar.B();
        String strL8 = blVar.B() ? blVar.L() : null;
        boolean zB6 = blVar.B();
        boolean zB7 = blVar.B();
        boolean zB8 = blVar.B();
        m9 m9Var = null;
        if (blVar.B()) {
            String strK6 = blVar.K();
            m9Var = new m9(strK6 != null ? j77.z.C0(strK6) : null);
        }
        int iP4 = blVar.P();
        if (iP4 == 0) {
            vvVar = vv.CF;
        } else if (iP4 == 1) {
            vvVar = vv.CG;
        } else if (iP4 != 2) {
            vvVar = null;
            if (iP4 != 5) {
                vvVar = vv.CJ;
            }
        } else {
            vvVar = vv.CH;
        }
        int iP5 = blVar.P();
        int i = 0;
        if (iP5 != 0) {
            i = 1;
            if (iP5 != 1) {
                i = 3;
                if (iP5 == 2) {
                    i = 2;
                }
            }
        }
        f88.cb cbVar = null;
        f88.d2 czVar = null;
        if (blVar.B()) {
            int iP6 = blVar.P();
            if (iP6 == 0) {
                String strL9 = blVar.L();
                int iP7 = blVar.P();
                f88.d1 d1Var = iP7 != 0 ? iP7 != 1 ? f88.d1.CG : f88.d1.CF : null;
                String strK7 = blVar.K();
                String strK8 = blVar.K();
                boolean zB9 = blVar.B();
                f88.cx cxVarK = blVar.B() ? K(blVar) : null;
                String strK9 = blVar.K();
                Long lJ = blVar.J();
                String string = p79.x.FG(strL9).toString();
                if (string.length() <= 0) {
                    string = null;
                }
                f88.bf bfVar = string != null ? new f88.bf(string, null) : null;
                f88.bf bfVar2 = null;
                if (bfVar != null) {
                    String string2 = p79.x.FG(bfVar.B).toString();
                    if (string2.length() <= 0) {
                        string2 = null;
                    }
                    if (string2 != null) {
                        if (strK9 == null || p79.x.D1(strK9)) {
                            strK9 = null;
                        }
                        bfVar2 = new f88.bf(string2, strK9);
                    }
                }
                if (strK7 == null || p79.x.D1(strK7)) {
                    strK7 = null;
                }
                if (strK8 == null || p79.x.D1(strK8)) {
                    strK8 = null;
                }
                czVar = new f88.cz(bfVar2, d1Var, zB9, strK7, strK8, cxVarK, lJ);
            } else if (iP6 != 1) {
                czVar = new f88.d0(null);
            } else {
                String strL10 = blVar.L();
                String strL11 = blVar.L();
                f88.cx cxVarK2 = blVar.B() ? K(blVar) : null;
                List listT = p52.v.T(strL10, strL11);
                ArrayList arrayList3 = new ArrayList();
                for (Object obj : listT) {
                    if (!p79.x.D1((String) obj)) {
                        arrayList3.add(obj);
                    }
                }
                String str2 = (String) p52.b2.C3(arrayList3);
                czVar = new f88.d0(str2 != null ? new f88.d3(str2, (String) p52.b2.C4(arrayList3, 1), cxVarK2) : null);
            }
        }
        int iD2 = blVar.D();
        ?? arrayList4 = arrayList;
        if (iD2 != 0) {
            arrayList4 = new ArrayList(iD2);
            do {
                int iP8 = blVar.P();
                if (iP8 == 0) {
                    String strL12 = blVar.L();
                    String strK10 = blVar.K();
                    k26.k kVarB9 = blVar.B() ? B9(blVar) : null;
                    if (!k32.cw.B.H(strL12)) {
                        strL12 = null;
                    }
                    if (strL12 != null) {
                        f4Var = new f88.f4(strL12, strK10 != null ? g25.b3.J(strK10) : null, kVarB9);
                    } else {
                        f4Var = null;
                    }
                } else if (iP8 != 2) {
                    boolean zB10 = blVar.B();
                    String strL13 = blVar.L();
                    String strL14 = blVar.L();
                    String strL15 = blVar.L();
                    String strK11 = blVar.K();
                    Long lJ2 = blVar.J();
                    String strK12 = blVar.K();
                    int iP9 = blVar.P();
                    c84.c1 c1Var = iP9 != 0 ? iP9 != 1 ? c84.c1.CG : c84.c1.CF : null;
                    String strK13 = blVar.K();
                    String strK14 = blVar.K();
                    boolean zB11 = blVar.B();
                    String strK15 = blVar.K();
                    String strK16 = blVar.K();
                    String strJ = strK15 != null ? g25.b3.J(strK15) : null;
                    if (zB10) {
                        String strV2 = zB11 ? k33.t.V(strL15) : null;
                        if (strK11 == null || !p79.b5.C5(strK11, "image/", false) || g25.q.D.contains(strK11)) {
                            strK14 = null;
                        }
                        if (strV2 != null) {
                            strJ = strV2;
                        }
                        f4Var = new f88.f5(strL14, strL13, lJ2, strK14, strK13, c1Var, strJ, strK16, strK12);
                    } else if (strK14 != null) {
                        String strD = b0.D(strK14);
                        k26.b8 b8Var = strD != null ? new k26.b8(strD) : null;
                        String str3 = b8Var != null ? b8Var.B : null;
                        if (str3 != null) {
                            f4Var = new f88.f2(new rx(strL13, strJ, str3, false));
                        } else {
                            f4Var = null;
                        }
                    } else {
                        f4Var = null;
                    }
                } else {
                    String strL16 = blVar.L();
                    String strL17 = blVar.L();
                    String strK17 = blVar.K();
                    f4Var = new f88.f3(strL16, strL17, strK17 != null ? g25.b3.J(strK17) : null, g25.b3.J(blVar.L()), blVar.K());
                }
                if (f4Var != null) {
                    arrayList4.add(f4Var);
                }
                iD2--;
            } while (iD2 > 0);
        }
        p83.f fVarJ = m.J(arrayList4);
        int iD3 = blVar.D();
        ?? arrayList5 = arrayList;
        if (iD3 != 0) {
            arrayList5 = new ArrayList(iD3);
            do {
                int iP10 = blVar.P();
                if (iP10 == 0) {
                    vhVar = vh.CF;
                } else if (iP10 == 1) {
                    vhVar = vh.CG;
                } else if (iP10 == 2) {
                    vhVar = vh.CH;
                } else if (iP10 != 3) {
                    vhVar = iP10 != 4 ? vh.CK : vh.CL;
                } else {
                    vhVar = vh.CJ;
                }
                String strL18 = blVar.L();
                int i24 = 0;
                if (blVar.B() && (iP = blVar.P()) != 0) {
                    i24 = 1;
                    if (iP != 1) {
                        i24 = 2;
                        if (iP != 2 && iP != 3) {
                            i24 = 4;
                            if (iP == 4) {
                                i24 = 3;
                            }
                        }
                    }
                }
                arrayList5.add(new vj(vhVar, g25.b3.J(strL18), i24));
                iD3--;
            } while (iD3 > 0);
        }
        p83.f fVarJ2 = m.J(arrayList5);
        int iP11 = blVar.P();
        int i39 = 0;
        if (iP11 != 0) {
            i39 = 1;
            if (iP11 != 1) {
                i39 = 3;
                if (iP11 == 2) {
                    i39 = 2;
                }
            }
        }
        int iP12 = blVar.P();
        if (iP12 != 0) {
            kbVar = null;
            if (iP12 == 1) {
                Set set = d12.b2.C;
                kbVar = new kb("code", null);
            }
        } else {
            boolean zB12 = blVar.B();
            String strK18 = blVar.K();
            String strL19 = blVar.L();
            if (strK18 != null) {
                List listDQ = p79.x.DQ(p79.x.F2(strK18, '-', strK18), new char[]{'.'}, 0, 6);
                ArrayList arrayList6 = new ArrayList(p52.b3.B5(listDQ, 10));
                Iterator it = listDQ.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        int[] iArrDS = p52.b2.DS(arrayList6);
                        listF = k26.t.F(Arrays.copyOf(iArrDS, iArrDS.length));
                        break;
                    }
                    Integer numC7 = p79.b5.C7((String) it.next(), 10);
                    listF = null;
                    if (numC7 == null) {
                        break;
                    }
                    arrayList6.add(numC7);
                }
                k26.t tVar = listF != null ? new k26.t(listF) : null;
                List list2 = tVar != null ? tVar.CF : null;
                if (list2 != null) {
                    if (p79.x.D1(strL19)) {
                        strL19 = null;
                    }
                    cbVar = new f88.cb(strL19, strK18, list2);
                }
            }
            Set set2 = d12.b2.C;
            kbVar = new kb(zB12 ? "code" : "cowork", cbVar);
        }
        Boolean boolBX = BX(blVar);
        Boolean boolBX2 = BX(blVar);
        boolean zB13 = blVar.B();
        String strK19 = blVar.K();
        vf vfVar = new vf(blVar.J(), blVar.J(), blVar.J(), blVar.J());
        f88.f0 f0VarM = M(blVar);
        int iD4 = blVar.D();
        ?? arrayList7 = arrayList;
        if (iD4 != 0) {
            arrayList7 = new ArrayList(iD4);
            do {
                int iP13 = blVar.P();
                if (iP13 == 0) {
                    kzVar = kz.CF;
                } else if (iP13 == 1) {
                    kzVar = kz.CG;
                } else if (iP13 == 2) {
                    kzVar = kz.CH;
                } else if (iP13 != 3) {
                    kzVar = iP13 != 5 ? kz.CK : kz.CL;
                } else {
                    kzVar = kz.CJ;
                }
                String strL20 = blVar.L();
                String strL21 = blVar.L();
                String strK20 = blVar.K();
                boolean zB14 = blVar.B();
                kx kxVarBB = BB(blVar);
                String strJ2 = g25.b3.J(strL20);
                String strJ3 = g25.b3.J(strL21);
                String strJ4 = null;
                if (strK20 != null) {
                    if (p79.x.D1(strK20)) {
                        strK20 = null;
                    }
                    if (strK20 != null) {
                        strJ4 = g25.b3.J(strK20);
                    }
                }
                arrayList7.add(new p51.k(new l0(kzVar, strJ2, strJ3, strJ4, kxVarBB), Boolean.valueOf(zB14)));
                iD4--;
            } while (iD4 > 0);
        }
        if (arrayList7.isEmpty()) {
            l1VarF = null;
        } else {
            l1VarF = f70.bw.F(arrayList7);
            if (l1VarF == null) {
                b0.B(504);
                l1VarF = null;
            }
        }
        Boolean boolBX3 = BX(blVar);
        List<String> listM = blVar.M();
        ArrayList arrayList8 = new ArrayList(p52.b3.B5(listM, 10));
        for (String str4 : listM) {
            arrayList8.add(str4.equals("self_harm_risk") ? c89.cb.B : str4.equals("election") ? c89.c9.B : new c89.cc(str4));
        }
        p83.n nVarL = p83.b.L(arrayList8);
        c84.d7 d7VarB38 = blVar.B() ? new c84.d7(blVar.L(), blVar.L()).B38() : null;
        boolean zB15 = blVar.B();
        boolean zB16 = blVar.B();
        boolean zB17 = blVar.B();
        int iD5 = blVar.D();
        ?? arrayList9 = arrayList;
        if (iD5 != 0) {
            arrayList9 = new ArrayList(iD5);
            do {
                f88.dz dzVarCN = CN(blVar);
                String strK21 = blVar.K();
                p51.k kVar = null;
                if (strK21 != null && (strV = k33.t.V(strK21)) != null) {
                    kVar = new p51.k(dzVarCN, strV);
                }
                if (kVar != null) {
                    arrayList9.add(kVar);
                }
                iD5--;
            } while (iD5 > 0);
        }
        p83.l lVarF = p83.b.F(p52.bk.BQ(arrayList9));
        ?? arrayList10 = 0;
        if (blVar.B()) {
            int iD6 = blVar.D();
            arrayList10 = arrayList;
            if (iD6 != 0) {
                arrayList10 = new ArrayList(iD6);
                do {
                    String strL22 = blVar.L();
                    String strK22 = blVar.K();
                    boolean zB18 = blVar.B();
                    String strB2 = f04.fh.B2(strL22);
                    mf mfVar = strB2 != null ? new mf(strB2, strK22 != null ? g25.b3.J(strK22) : null, zB18) : null;
                    if (mfVar != null) {
                        arrayList10.add(mfVar);
                    }
                    iD6--;
                } while (iD6 > 0);
            }
        }
        if (blVar.B()) {
            String strL23 = blVar.L();
            String strT = k33.t.T(blVar.L());
            if (strT == null) {
                strT = "";
            }
            if (strL23.length() == 0 || p79.x.D1(strT)) {
                kfVar = null;
            } else {
                kfVar = new kf(strL23, strT);
            }
        } else {
            kfVar = null;
        }
        c92.b7 b5Var = null;
        if (blVar.B()) {
            int iP14 = blVar.P();
            char c = 0;
            if (iP14 != 0) {
                c = 1;
                if (iP14 != 1) {
                    c = 3;
                    if (iP14 == 2) {
                        c = 2;
                    }
                }
            }
            p80.n nVarB8 = B8(blVar);
            int iP15 = blVar.P();
            String str5 = null;
            if (iP15 != 0) {
                if (iP15 == 1) {
                    str5 = "five_hour";
                } else if (iP15 == 2) {
                    str5 = "seven_day";
                } else if (iP15 == 3) {
                    str5 = "seven_day_opus";
                } else if (iP15 != 4) {
                    str5 = iP15 != 5 ? "overage" : "seven_day_overage_included";
                } else {
                    str5 = "seven_day_sonnet";
                }
            }
            if (c == 2) {
                b5Var = new c92.b6(nVarB8, Boolean.FALSE, null, null, null, true, null, 380);
            } else if (c != 0 && nVarB8 != null) {
                b5Var = c == 1 ? new c92.b5(nVarB8, null, Boolean.FALSE, null, null, null, str5, 762) : new c92.b6(nVarB8, Boolean.FALSE, null, null, null, false, str5, 252);
            }
        }
        m4 m4Var = null;
        if (blVar.B()) {
            List listM2 = blVar.M();
            ArrayList arrayList11 = new ArrayList();
            for (Object obj2 : listM2) {
                if (!p79.x.D1((String) obj2)) {
                    arrayList11.add(obj2);
                }
            }
            ArrayList arrayList12 = new ArrayList(p52.b3.B5(arrayList11, 10));
            int size = arrayList11.size();
            int i100 = 0;
            while (i100 < size) {
                Object obj3 = arrayList11.get(i100);
                i100++;
                arrayList12.add(g25.b3.J((String) obj3));
            }
            p83.f fVarD = p83.b.D(arrayList12);
            Integer numH = blVar.H();
            String strK23 = blVar.K();
            String strJ5 = strK23 != null ? g25.b3.J(strK23) : null;
            String strK24 = blVar.K();
            String strJ6 = strK24 != null ? g25.b3.J(strK24) : null;
            String strK25 = blVar.K();
            m4Var = new m4(fVarD, numH, strJ5, strJ6, strK25 != null ? g25.b3.J(strK25) : null, blVar.B(), blVar.B(), blVar.B(), blVar.B(), blVar.J(), 416);
        }
        if (m4Var == null) {
            m4Var = new m4(null, null, null, null, null, false, false, false, false, null, 8191);
        }
        m4 m4VarB = m4.B(m4Var, b5Var, arrayList10 != 0 ? p83.b.D(arrayList10) : null, kfVar, 7775);
        int iD7 = blVar.D();
        ?? arrayList13 = arrayList;
        if (iD7 != 0) {
            arrayList13 = new ArrayList(iD7);
            do {
                String strL24 = blVar.L();
                String strK26 = blVar.K();
                Long lJ3 = blVar.J();
                String strK27 = blVar.K();
                String strK28 = blVar.K();
                String strK29 = blVar.K();
                String strK30 = blVar.K();
                String strK31 = blVar.K();
                if (strK26 == null) {
                    strK26 = null;
                }
                if (lJ3 == null || lJ3.longValue() <= 0) {
                    lJ3 = null;
                }
                String strJ7 = g25.b3.J(strL24);
                c84.cq clVar = null;
                if (strK26 != null) {
                    if (strK28 != null && strK27 != null && p79.b5.C5(strK27, "image/", false) && !g25.q.D.contains(strK27)) {
                        if (strK29 == null) {
                            strK29 = strK28;
                        }
                        clVar = new c84.cs(strK26, strJ7, new c84.cc(strK29, null, null, null, 14), new c84.cc(strK28, null, null, null, 14), lJ3, null, null, null, null, null, 65392);
                    } else if (strK28 == null || strK29 == null || !p70.q.H(strK27, "application/pdf")) {
                        if (strK30 == null || !p79.b5.C5(strK30, "/", false)) {
                            strK30 = null;
                        }
                        if (strK28 != null) {
                            String strD2 = b0.D(strK28);
                            k26.b8 b8Var2 = strD2 != null ? new k26.b8(strD2) : null;
                            str = b8Var2 != null ? b8Var2.B : null;
                            if (str == null) {
                                str = null;
                            }
                        } else {
                            str = null;
                        }
                        clVar = new c84.cl(strK26, strJ7, strK30, lJ3, null, c84.ck.CH, strK27, str, null, null, null, null, null, null, null, 520660);
                    } else {
                        clVar = new c84.cn(strK26, strJ7, new c84.cc(strK29, null, null, null, 14), new c84.c7(strK28), lJ3, null, null, null, null, 8048);
                    }
                }
                arrayList13.add(new f88.f9(strJ7, clVar, strK31 != null ? g25.b3.J(strK31) : null));
                iD7--;
            } while (iD7 > 0);
        }
        p83.f fVarJ3 = m.J(arrayList13);
        boolean zB19 = blVar.B();
        boolean zB20 = blVar.B();
        boolean zB21 = blVar.B();
        boolean zB22 = blVar.B();
        boolean zB23 = blVar.B();
        boolean zB24 = blVar.B();
        int iP16 = blVar.P();
        if (iP16 == 0) {
            m7Var = new m7(blVar.L());
        } else if (iP16 != 1) {
            m7Var = null;
            if (iP16 == 2) {
                m7Var = m6.CH;
            }
        } else {
            m7Var = new m5(blVar.L());
        }
        m3 m3Var = new m3(kbVar, vvVar, m9Var, i39, zB21, zB13, new v1(strK19), zB22, false, false, (c84.fj) null, nVarL, czVar, f0VarM, d7VarB38, boolBX3, boolBX, (pk) null, boolBX2, l1VarF, fVarJ, fVarJ3, fVarJ2, i, vfVar, m4VarB, zB8, zB15, zB24, lVarF, zB16, zB17, zB23, zB19, zB20, m7Var, 560656, 0);
        f88.c8 c8Var = null;
        if (blVar.B()) {
            int iD8 = blVar.D();
            ?? arrayList14 = arrayList;
            if (iD8 != 0) {
                arrayList14 = new ArrayList(iD8);
                do {
                    arrayList14.add(H(blVar));
                    iD8--;
                } while (iD8 > 0);
            }
            int iD9 = blVar.D();
            ?? arrayList15 = arrayList;
            if (iD9 != 0) {
                arrayList15 = new ArrayList(iD9);
                do {
                    arrayList15.add(H(blVar));
                    iD9--;
                } while (iD9 > 0);
            }
            c8Var = new f88.c8(arrayList14, arrayList15, blVar.B() ? new f88.c7(H(blVar), blVar.K(), (int) blVar.G(), (int) blVar.G(), blVar.B()) : null);
        }
        String strK32 = blVar.K();
        boolean zB25 = blVar.B();
        Long lJ4 = blVar.J();
        int iD10 = blVar.D();
        ?? arrayList16 = arrayList;
        if (iD10 != 0) {
            arrayList16 = new ArrayList(iD10);
            do {
                String strK33 = blVar.K();
                String strL25 = blVar.L();
                int iP17 = blVar.P();
                jx jxVar = iP17 != 0 ? iP17 != 1 ? jx.CH : jx.CG : jx.CF;
                String strK34 = blVar.K();
                int iD11 = blVar.D();
                ?? arrayList17 = arrayList;
                if (iD11 != 0) {
                    arrayList17 = new ArrayList(iD11);
                    do {
                        String strL26 = blVar.L();
                        p80.n nVarB9 = B8(blVar);
                        String strK35 = blVar.K();
                        if (strK35 == null) {
                            strK35 = null;
                        }
                        arrayList17.add(new jw(strL26, strK35, nVarB9));
                        iD11--;
                    } while (iD11 > 0);
                }
                List listM3 = blVar.M();
                p83.f fVarD2 = p83.b.D(arrayList17);
                ArrayList arrayList18 = new ArrayList(p52.b3.B5(listM3, 10));
                Iterator it2 = listM3.iterator();
                while (it2.hasNext()) {
                    arrayList18.add(new k32.fm((String) it2.next()));
                }
                arrayList16.add(new jz(strL25, jxVar, strK34, fVarD2, p83.b.D(arrayList18), strK33));
                iD10--;
            } while (iD10 > 0);
        }
        ArrayList arrayList19 = new ArrayList(p52.b3.B5(arrayList16, 10));
        for (jz jzVar : arrayList16) {
            String str6 = jzVar.K3;
            if (str6 != null) {
                int i101 = 0;
                if (!arrayList16.isEmpty()) {
                    Iterator it3 = arrayList16.iterator();
                    while (it3.hasNext()) {
                        if (p70.q.H(((jz) it3.next()).K3, str6) && (i101 = i101 + 1) < 0) {
                            p52.v.B2();
                            throw null;
                        }
                    }
                }
                if (i101 != 1) {
                    str6 = null;
                }
            } else {
                str6 = null;
            }
            arrayList19.add(jz.B38(jzVar, null, str6, 31));
        }
        p83.f fVarD3 = p83.b.D(arrayList19);
        Boolean boolBX4 = BX(blVar);
        int iD12 = blVar.D();
        if (iD12 != 0) {
            arrayList = new ArrayList(iD12);
            do {
                String strL27 = blVar.L();
                String strL28 = blVar.L();
                String strL29 = blVar.L();
                int iP18 = blVar.P();
                arrayList.add(new f88.s(strL27, strL28, strL29, iP18 != 0 ? iP18 != 1 ? f88.r.CH : f88.r.CG : f88.r.CF));
                iD12--;
            } while (iD12 > 0);
        }
        p83.f fVarD4 = p83.b.D(arrayList);
        Boolean boolBX5 = BX(blVar);
        Boolean boolBX6 = BX(blVar);
        c84.fj fjVar = null;
        if (blVar.B()) {
            boolean zB26 = blVar.B();
            String strK36 = blVar.K();
            boolean zB27 = blVar.B();
            int iP19 = blVar.P();
            String str7 = iP19 != 0 ? iP19 != 1 ? "GUIDED_STEPS_FILE_PREVIEW_NAMES" : "GUIDED_STEPS_FILE_PREVIEW_PICTURES" : null;
            boolean zB28 = blVar.B();
            if (strK36 == null) {
                strK36 = null;
            }
            fjVar = new c84.fj(strK36, str7, zB26, 96, zB27, zB28);
        }
        vl vlVarCP = blVar.B() ? CP(blVar) : null;
        n7 n7Var = null;
        if (blVar.B()) {
            boolean zB29 = blVar.B();
            String strK37 = blVar.K();
            String strK38 = blVar.K();
            if (strK37 == null) {
                strK37 = null;
            }
            if (strK38 != null) {
                List listDQ2 = p79.x.DQ(p79.x.F2(strK38, '-', strK38), new char[]{'.'}, 0, 6);
                ArrayList arrayList20 = new ArrayList(p52.b3.B5(listDQ2, 10));
                Iterator it4 = listDQ2.iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        int[] iArrDS2 = p52.b2.DS(arrayList20);
                        listF2 = k26.t.F(Arrays.copyOf(iArrDS2, iArrDS2.length));
                        break;
                    }
                    Integer numC8 = p79.b5.C7((String) it4.next(), 10);
                    listF2 = null;
                    if (numC8 == null) {
                        break;
                    }
                    arrayList20.add(numC8);
                }
                k26.t tVar2 = listF2 != null ? new k26.t(listF2) : null;
                if (tVar2 != null) {
                    list = tVar2.CF;
                } else {
                    list = null;
                }
            } else {
                list = null;
            }
            n7Var = new n7(list, strK37, zB29);
            if (strK38 != null && n7Var.D == null) {
                n7Var = null;
            }
        }
        return new h3(zB, lB7, n5Var, zB4, zB5, strL8, zB6, zB7, m3Var, c8Var, strK32, zB25, lJ4, fVarD3, boolBX4, fVarD4, boolBX5, boolBX6, fjVar, vlVarCP, n7Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [p52.b9] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.ArrayList] */
    public static final f88.b3.f C(bl blVar) {
        f88.t tVar;
        String strL = blVar.L();
        jr jrVarD = D(blVar);
        int iP = blVar.P();
        if (iP == 0) {
            tVar = f88.t.CJ;
        } else if (iP != 1) {
            tVar = iP != 2 ? f88.t.CH : f88.t.CG;
        } else {
            tVar = f88.t.CF;
        }
        Long lJ = blVar.J();
        Long lJ2 = blVar.J();
        f88.b3.d dVar = blVar.B() ? new f88.b3.d((int) blVar.G(), blVar.G(), blVar.G()) : null;
        f88.b3.l lVar = null;
        if (blVar.B()) {
            String strK = blVar.K();
            int iG = (int) blVar.G();
            int iD = blVar.D();
            ?? arrayList = p52.b9.CF;
            ?? arrayList2 = arrayList;
            if (iD != 0) {
                arrayList2 = new ArrayList(iD);
                do {
                    arrayList2.add(new vq((int) blVar.G(), blVar.K()));
                    iD--;
                } while (iD > 0);
            }
            p83.f fVarJ = m.J(arrayList2);
            int iD2 = blVar.D();
            if (iD2 != 0) {
                arrayList = new ArrayList(iD2);
                do {
                    arrayList.add(C5(blVar));
                    iD2--;
                } while (iD2 > 0);
            }
            p83.f fVarJ2 = m.J(arrayList);
            Integer numValueOf = Integer.valueOf(iG);
            if (iG <= 0) {
                numValueOf = null;
            }
            lVar = new f88.b3.l(strK, fVarJ2, numValueOf, fVarJ);
        }
        return new f88.b3.f(strL, jrVarD, tVar, lJ, lJ2, dVar, lVar, blVar.K());
    }

    public static final List C0(bl blVar) {
        int iD = blVar.D();
        if (iD == 0) {
            return p52.b9.CF;
        }
        ArrayList arrayList = new ArrayList(iD);
        do {
            arrayList.add(new f60.k(blVar.L(), blVar.L()));
            iD--;
        } while (iD > 0);
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:71:0x011b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v0, types: [p52.b9] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.util.ArrayList] */
    public static final c84.g3 C2(bl blVar) {
        c84.f2 dzVar;
        c84.f0 f0Var;
        c84.f0 f0Var2;
        int iP = blVar.P();
        c84.c8 c8Var = c84.c8.CF;
        c84.c8 c8Var2 = c84.c8.CG;
        c84.c8 c8Var3 = c84.c8.CH;
        c84.c8 c8Var4 = c84.c8.CK;
        c84.c8 c8Var5 = c84.c8.CJ;
        switch (iP) {
            case 0:
            case 2:
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                return null;
            case 1:
            case 4:
                return c84.fp.CH;
            case 3:
                return c84.g2.CH;
            case 5:
                return c84.fz.CH;
            case 6:
                return new c84.fx(blVar.L());
            case 7:
                return c84.fv.CH;
            case 8:
                return c84.ft.CH;
            case 9:
                return c84.fs.CH;
            case 10:
                switch (blVar.P()) {
                    case 0:
                    case 1:
                    case 3:
                    case 7:
                    case 8:
                        break;
                    case 2:
                        c8Var = c8Var2;
                        break;
                    case 4:
                        c8Var = c8Var3;
                        break;
                    case 5:
                        c8Var = c8Var4;
                        break;
                    case 6:
                        c8Var = c8Var5;
                        break;
                    default:
                        c8Var = null;
                        break;
                }
                return new c84.fq(c8Var, blVar.B() ? Boolean.valueOf(blVar.B()) : null, blVar.K());
            case 11:
                return new c84.g0(blVar.K());
            case 12:
                return new c84.fr(blVar.K());
            case 13:
                return new c84.fn(blVar.K());
            case 14:
            default:
                c84.f3 f3Var = null;
                if (blVar.B()) {
                    String strK = blVar.K();
                    String strK2 = blVar.K();
                    c84.d3 d3VarB5 = blVar.B() ? B5(blVar) : null;
                    String strK3 = blVar.K();
                    int iD = blVar.D();
                    ?? arrayList = p52.b9.CF;
                    ?? arrayList2 = arrayList;
                    if (iD != 0) {
                        arrayList2 = new ArrayList(iD);
                        do {
                            String strK4 = blVar.K();
                            String strK5 = blVar.K();
                            c84.f4 f4Var = (strK4 == null || strK5 == null) ? null : new c84.f4(strK4, strK5);
                            if (f4Var != null) {
                                arrayList2.add(f4Var);
                            }
                            iD--;
                        } while (iD > 0);
                    }
                    switch (blVar.P()) {
                        case 0:
                        case 1:
                        case 3:
                        case 7:
                        case 8:
                            break;
                        case 2:
                            c8Var = c8Var2;
                            break;
                        case 4:
                            c8Var = c8Var3;
                            break;
                        case 5:
                            c8Var = c8Var4;
                            break;
                        case 6:
                            c8Var = c8Var5;
                            break;
                        default:
                            c8Var = null;
                            break;
                    }
                    boolean zB = blVar.B();
                    if (blVar.B()) {
                        String strL = blVar.L();
                        int iD2 = blVar.D();
                        ?? arrayList3 = arrayList;
                        if (iD2 != 0) {
                            arrayList3 = new ArrayList(iD2);
                            do {
                                String strL2 = blVar.L();
                                c84.dv dvVarBM = BM(blVar);
                                c84.dw dwVar = dvVarBM != null ? new c84.dw(strL2, dvVarBM) : null;
                                if (dwVar != null) {
                                    arrayList3.add(dwVar);
                                }
                                iD2--;
                            } while (iD2 > 0);
                        }
                        int iD3 = blVar.D();
                        ?? arrayList4 = arrayList;
                        if (iD3 != 0) {
                            arrayList4 = new ArrayList(iD3);
                            do {
                                String strL3 = blVar.L();
                                boolean zB2 = blVar.B();
                                c84.dv dvVarBM2 = blVar.B() ? BM(blVar) : null;
                                if (zB2) {
                                    f0Var2 = dvVarBM2 != null ? new c84.f0(strL3, dvVarBM2) : null;
                                }
                                if (f0Var2 != null) {
                                    arrayList4.add(f0Var2);
                                }
                                iD3--;
                            } while (iD3 > 0);
                        }
                        int iD4 = blVar.D();
                        if (iD4 != 0) {
                            arrayList = new ArrayList(iD4);
                            do {
                                String strL4 = blVar.L();
                                boolean zB3 = blVar.B();
                                c84.dv dvVarBM3 = blVar.B() ? BM(blVar) : null;
                                if (zB3) {
                                    f0Var = dvVarBM3 != null ? new c84.f0(strL4, dvVarBM3) : null;
                                }
                                if (f0Var != null) {
                                    arrayList.add(f0Var);
                                }
                                iD4--;
                            } while (iD4 > 0);
                        }
                        if (arrayList3.size() + arrayList4.size() + arrayList.size() == blVar.D()) {
                            dzVar = new c84.dz(arrayList3, arrayList4, strL, arrayList);
                        } else {
                            dzVar = null;
                        }
                    } else {
                        dzVar = null;
                    }
                    if (strK == null || strK.length() == 0) {
                        strK = null;
                    }
                    if (strK2 == null || strK2.length() == 0) {
                        strK2 = null;
                    }
                    if (strK3 == null || strK3.length() == 0) {
                        strK3 = null;
                    }
                    if (!zB) {
                        dzVar = null;
                    } else if (dzVar == null) {
                        dzVar = c84.f1.INSTANCE;
                    }
                    f3Var = new c84.f3(strK, strK2, d3VarB5, strK3, arrayList2, c8Var, dzVar);
                }
                return new c84.fw(f3Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v2, types: [p52.b9] */
    public static final h6 C3(bl blVar) {
        ?? arrayList;
        String strK = blVar.K();
        String strK2 = blVar.K();
        String strK3 = blVar.K();
        int iD = blVar.D();
        if (iD == 0) {
            arrayList = p52.b9.CF;
        } else {
            arrayList = new ArrayList(iD);
            do {
                String strK4 = blVar.K();
                String strK5 = blVar.K();
                c84.f4 f4Var = (strK4 == null || strK5 == null) ? null : new c84.f4(strK4, strK5);
                if (f4Var != null) {
                    arrayList.add(f4Var);
                }
                iD--;
            } while (iD > 0);
        }
        return new h6(strK, strK2, strK3, (List) arrayList);
    }

    public static final t4.b C4(bl blVar) {
        String strL = blVar.L();
        String strL2 = blVar.L();
        boolean zB = blVar.B();
        boolean zB2 = blVar.B();
        int iP = blVar.P();
        c91.bv bvVar = null;
        if (iP != 0) {
            if (iP != 1) {
                bvVar = iP != 2 ? c91.bv.CH : c91.bv.CG;
            } else {
                bvVar = c91.bv.CF;
            }
        }
        return new t4.b(strL, strL2, zB, zB2, bvVar);
    }

    public static final vp C5(bl blVar) {
        vm vmVar;
        int iG = (int) blVar.G();
        String strK = blVar.K();
        Integer numH = blVar.H();
        Long lValueOf = blVar.B() ? Long.valueOf(C6(blVar)) : null;
        Long lB7 = B7(blVar);
        int iP = blVar.P();
        if (iP == 0) {
            vmVar = vm.CG;
        } else if (iP != 1) {
            vmVar = iP != 2 ? vm.CJ : vm.CH;
        } else {
            vmVar = vm.CF;
        }
        vn vnVar = null;
        if (blVar.B()) {
            vnVar = blVar.P() == 0 ? vn.CG : vn.CF;
        }
        Integer numH2 = blVar.H();
        String strK2 = blVar.K();
        if (strK2 == null || p79.x.D1(strK2)) {
            strK2 = null;
        }
        return new vp(iG, vmVar, strK, numH, numH2, lValueOf, lB7, vnVar, strK2);
    }

    public static final long C6(bl blVar) {
        return (blVar.G() * 1000) + (blVar.G() / 1000000);
    }

    /* JADX WARN: Code duplicated, block: B:112:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:115:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:116:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:120:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:122:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:133:0x0215  */
    /* JADX WARN: Code duplicated, block: B:134:0x0217  */
    /* JADX WARN: Code duplicated, block: B:137:0x0221  */
    /* JADX WARN: Code duplicated, block: B:147:0x024a  */
    /* JADX WARN: Code duplicated, block: B:151:0x0258  */
    /* JADX WARN: Code duplicated, block: B:153:0x025f  */
    /* JADX WARN: Code duplicated, block: B:157:0x0272  */
    /* JADX WARN: Code duplicated, block: B:180:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:261:0x02c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:263:0x02af A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:265:0x0270 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:266:0x026e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:267:? A[LOOP:3: B:152:0x025d->B:267:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:268:0x0215 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:269:0x022b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:274:0x021b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:59:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:64:0x0102 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x0104 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:80:0x0134  */
    /* JADX WARN: Code duplicated, block: B:81:0x0146  */
    /* JADX WARN: Code duplicated, block: B:83:0x014a  */
    /* JADX WARN: Instruction removed from duplicated block: B:120:0x01c4, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r26v0, types: [f92.bz, f92.q] */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v5, types: [p52.b9] */
    public static final boolean C7(bl blVar, int i, bz bzVar, Throwable th) {
        ?? arrayList;
        f63.k kVar;
        f78.bm bmVar;
        f63.m mVar;
        String str;
        jf jcVar;
        bv bvVar;
        String strBH;
        p83.f fVarB5;
        Iterator it;
        hr hrVar;
        f88.gm gmVar;
        boolean z;
        boolean z8;
        bx bxVar;
        ArrayList arrayListB6;
        int size;
        int i24;
        Object obj;
        Object next;
        b58.dv dvVar;
        b58.dv dvVar2;
        p51.k kVar2;
        dl dlVar;
        HashSet hashSet = bzVar.JZ;
        cj cjVar = (cj) bzVar.CF;
        gf gfVar = (gf) bzVar.CG;
        HashMap map = bzVar.JX;
        Object btVar = c72.c1.CH;
        switch (i) {
            case 51200:
                int iD = blVar.D();
                if (iD == 0) {
                    arrayList = p52.b9.CF;
                } else {
                    arrayList = new ArrayList(iD);
                    do {
                        String strL = blVar.L();
                        String strL2 = blVar.L();
                        boolean zB = blVar.B();
                        boolean zB2 = blVar.B();
                        bf bfVar = null;
                        if (blVar.B()) {
                            boolean zB3 = blVar.B();
                            int iP = blVar.P();
                            int i39 = 1;
                            if (iP != 0) {
                                i39 = 3;
                                if (iP == 1) {
                                    i39 = 2;
                                }
                            }
                            bfVar = new bf(zB3, i39, blVar.B(), blVar.C(), blVar.B() ? blVar.C() : null);
                        }
                        arrayList.add(new gw(strL, strL2, zB, zB2, bfVar));
                        iD--;
                    } while (iD > 0);
                }
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                for (gw gwVar : arrayList) {
                    String str2 = gwVar.B;
                    bf bfVar2 = gwVar.G;
                    if (bfVar2 != null) {
                        try {
                            kVar = new f63.k((byte[]) bfVar2.F, (byte[]) bfVar2.G);
                        } catch (Exception e) {
                            f75.h.L("a hub ask could not be decoded", e, p52.v.S("hub_ask_undecodable"));
                            kVar = null;
                        }
                        if (kVar != null) {
                            arrayList3.add(kVar);
                        }
                    }
                    bw bwVar = null;
                    if (bfVar2 != null) {
                        if (gwVar.D) {
                            bfVar2 = null;
                        }
                        if (bfVar2 != null) {
                            bwVar = new bw(str2, gwVar.C, bfVar2.B, bfVar2.C, bfVar2.D);
                        }
                    }
                    if (bwVar != null) {
                        arrayList2.add(bwVar);
                    }
                    if (!gfVar.D1()) {
                        boolean z10 = gwVar.F;
                        Collection collectionValues = map.values();
                        collectionValues.getClass();
                        ArrayList arrayList4 = new ArrayList();
                        for (Object obj2 : collectionValues) {
                            bx bxVar2 = (bx) obj2;
                            if (p70.q.H(bxVar2.B, str2)) {
                                if (!p70.q.H(bxVar2.C, bwVar != null ? bwVar.C : null)) {
                                    arrayList4.add(obj2);
                                }
                            }
                        }
                        int size2 = arrayList4.size();
                        int i100 = 0;
                        while (i100 < size2) {
                            Object obj3 = arrayList4.get(i100);
                            i100++;
                            obj3.getClass();
                            bx bxVar3 = (bx) obj3;
                            Object btVar2 = btVar;
                            if (!z10) {
                                btVar2 = new c72.bt(bwVar != null ? "elicitation_nonce_superseded" : "prompt_closed");
                            }
                            cjVar.B(new b6(bxVar3, btVar2, (byte) 2));
                        }
                    }
                    break;
                }
                bzVar.BN(arrayList2, arrayList3);
                return true;
            case 51201:
                hn hnVar = bzVar.B3().K;
                if (hnVar != null) {
                    String str3 = hnVar.B;
                    if (hashSet.add(p52.v.T("not shown", new k32.cj(str3), bzVar.BH(str3), null))) {
                        f60.b1.C(gfVar, "hub tool approval not shown: stream ended on a terminal error", bz.BB(hnVar.B));
                    }
                }
                bzVar.CM.setValue(Boolean.TRUE);
                return true;
            case 51202:
                long jQ = blVar.Q();
                int iP2 = blVar.P();
                char c = 1;
                if (iP2 != 0) {
                    c = 2;
                    if (iP2 != 1) {
                        c = 3;
                        if (iP2 != 2) {
                            c = 4;
                            if (iP2 != 3) {
                                c = 5;
                            }
                        }
                    }
                }
                String strL3 = blVar.B() ? blVar.L() : null;
                dl dlVarW = blVar.B() ? W(blVar, th) : null;
                Long lValueOf = Long.valueOf(jQ);
                cjVar.BP.remove(Long.valueOf(jQ));
                bx bxVar4 = (bx) map.remove(lValueOf);
                boolean z11 = c == 1;
                if (strL3 != null && bxVar4 != null && (kVar2 = bxVar4.G) != null && (dlVar = (dl) kVar2.CF) != null) {
                    dlVarW = dlVar;
                }
                if (bxVar4 != null) {
                    String str4 = bxVar4.C;
                    String str5 = bxVar4.B;
                    p51.k kVar3 = bxVar4.G;
                    if (kVar3 == null) {
                        ct ctVar = cjVar.B2;
                        bmVar = ctVar.JX;
                        ctVar.JX = null;
                    } else {
                        bmVar = (f78.bm) kVar3.CG;
                    }
                    String str6 = null;
                    if (dlVarW != null && (dvVar2 = dlVarW.D) != null) {
                        str6 = (String) dvVar2.CF;
                    }
                    String str7 = null;
                    if (dlVarW != null && (dvVar = dlVarW.D) != null) {
                        str7 = (String) dvVar.CH;
                    }
                    Iterator it2 = p52.v.T(strL3, str6, str7).iterator();
                    do {
                        mVar = null;
                        if (it2.hasNext()) {
                            String str8 = (String) it2.next();
                            Iterator it3 = f63.m.CK.iterator();
                            do {
                                next = null;
                                if (it3.hasNext()) {
                                    next = it3.next();
                                }
                                mVar = (f63.m) next;
                            } while (!((f63.m) next).CF.equals(str8));
                            mVar = (f63.m) next;
                        }
                        if (!z11) {
                            if (bxVar4.F) {
                                btVar = new c72.bt("answered_again");
                            } else if (mVar != f63.m.NOT_PENDING && p70.q.H(bzVar.BH(str5), str4)) {
                                btVar = new c72.bv(12, "api_error", false, mVar.CF);
                            } else if (mVar != null && dlVarW != null) {
                                if (strL3 != null) {
                                    btVar = new c72.bv(12, "api_error", false, "refused");
                                } else if (bzVar.CH.CG) {
                                    if (!dlVarW.D()) {
                                        LinkedHashSet linkedHashSet = cv.C;
                                        p51.k kVar4 = dlVarW.G;
                                        if (!p52.b2.BQ(linkedHashSet, kVar4 != null ? (String) kVar4.CF : null) || bmVar == f78.bm.CF) {
                                            btVar = new c72.bv(12, c72.b.K(dlVarW.C()), false, m.L(dlVarW));
                                        }
                                    }
                                    btVar = c72.bw.CH;
                                } else {
                                    btVar = new c72.bv(12, c72.b.K(dlVarW.C()), false, m.L(dlVarW));
                                }
                            }
                        }
                        cjVar.B(new b6(bxVar4, btVar, (byte) 2));
                        if (!z11 && !bxVar4.F) {
                            if (dlVarW != null && dlVarW.H() && hashSet.add(p52.v.S("never acked"))) {
                                g59.b1.M(g59.b1.B, new SilentException("hub elicitation answer got no ack within its deadline and was offered again"), null, g59.z.CG, null, null, 58);
                            }
                            if (dlVarW != null || (str = dlVarW.C) == null) {
                                str = null;
                            } else {
                                if (p79.x.D1(str)) {
                                    str = null;
                                }
                                if (str == null || (strL3 == null && (mVar != null || bmVar != null || dlVarW.F == 1 || !dlVarW.N || dlVarW.J()))) {
                                    str = null;
                                }
                            }
                            if (mVar == f63.m.NONCE_SUPERSEDED) {
                                jcVar = new jd();
                            } else if (strL3 != null && mVar == null && str == null) {
                                jcVar = new jb();
                            } else {
                                jcVar = new jc(str, mVar != null);
                            }
                            bzVar.CP.setValue(p52.bk.BF(bzVar.B2(), new k32.cj(str5)));
                            bvVar = new bv(str4, jcVar);
                            strBH = bzVar.BH(str5);
                            if (strBH != null && (strBH.equals(str4) || (jcVar instanceof jc))) {
                                bzVar.CN.setValue(p52.bk.BL(bzVar.B4(), new p51.k(new k32.cj(str5), bvVar)));
                            }
                            fVarB5 = bzVar.B5();
                            if (fVarB5.isEmpty()) {
                                z = false;
                            } else {
                                it = fVarB5.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        hrVar = (hr) it.next();
                                        if (hrVar instanceof f88.gm) {
                                            gmVar = (f88.gm) hrVar;
                                            if (p70.q.H(gmVar.FN(), str5) && gmVar.B00()) {
                                                z = true;
                                                if (gmVar.LX() instanceof jc) {
                                                }
                                            }
                                        }
                                    } else {
                                        z = false;
                                    }
                                }
                            }
                            if (!(jcVar instanceof jc)) {
                                z8 = (mVar == null || bmVar == f78.bm.CH) ? false : true;
                            } else if (str != null || z) {
                                arrayListB6 = bzVar.B6();
                                if (!arrayListB6.isEmpty()) {
                                    size = arrayListB6.size();
                                    i24 = 0;
                                    while (true) {
                                        if (i24 < size) {
                                            obj = arrayListB6.get(i24);
                                            i24++;
                                            if (p70.q.H(((f88.dh) obj).B, str5)) {
                                            }
                                        }
                                    }
                                }
                            }
                            if (dlVarW == null && z8) {
                                cjVar.C(new f60.dk(str == null ? dlVarW.G() : dlVarW.C()));
                            } else if (bxVar4.D != null && bzVar.BH(str5) != null && (bzVar.B8() || !bzVar.BF(str5))) {
                                for (Object obj4 : map.values()) {
                                    obj4.getClass();
                                    bxVar = (bx) obj4;
                                    if (p70.q.H(bxVar.D, bxVar4.D)) {
                                        bxVar.D = null;
                                    }
                                }
                                bzVar.T(p52.v.S(new k32.cj(str5)));
                            }
                            return true;
                        }
                    } while (mVar == null);
                    if (!z11) {
                        if (bxVar4.F) {
                            btVar = new c72.bt("answered_again");
                        } else if (mVar != f63.m.NOT_PENDING) {
                            btVar = mVar != null ? new c72.bt(mVar != null ? mVar.CF : "prompt_closed") : new c72.bt(mVar != null ? mVar.CF : "prompt_closed");
                        } else if (mVar != null) {
                        }
                    }
                    cjVar.B(new b6(bxVar4, btVar, (byte) 2));
                    if (!z11) {
                        if (dlVarW != null) {
                            g59.b1.M(g59.b1.B, new SilentException("hub elicitation answer got no ack within its deadline and was offered again"), null, g59.z.CG, null, null, 58);
                        }
                        if (dlVarW != null) {
                            str = null;
                        } else {
                            str = null;
                        }
                        if (mVar == f63.m.NONCE_SUPERSEDED) {
                            jcVar = new jd();
                        } else if (strL3 != null) {
                            jcVar = new jc(str, mVar != null);
                        } else {
                            jcVar = new jc(str, mVar != null);
                        }
                        bzVar.CP.setValue(p52.bk.BF(bzVar.B2(), new k32.cj(str5)));
                        bvVar = new bv(str4, jcVar);
                        strBH = bzVar.BH(str5);
                        if (strBH != null) {
                            bzVar.CN.setValue(p52.bk.BL(bzVar.B4(), new p51.k(new k32.cj(str5), bvVar)));
                        }
                        fVarB5 = bzVar.B5();
                        if (fVarB5.isEmpty()) {
                            z = false;
                        } else {
                            it = fVarB5.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    hrVar = (hr) it.next();
                                    if (hrVar instanceof f88.gm) {
                                        gmVar = (f88.gm) hrVar;
                                        if (p70.q.H(gmVar.FN(), str5)) {
                                            continue;
                                        }
                                    }
                                } else {
                                    z = false;
                                }
                            }
                        }
                        if (!(jcVar instanceof jc)) {
                            if (str != null) {
                            }
                            arrayListB6 = bzVar.B6();
                            if (!arrayListB6.isEmpty()) {
                                size = arrayListB6.size();
                                i24 = 0;
                                while (true) {
                                    if (i24 < size) {
                                        obj = arrayListB6.get(i24);
                                        i24++;
                                        if (p70.q.H(((f88.dh) obj).B, str5)) {
                                        }
                                    }
                                }
                            }
                        } else if (mVar == null) {
                        }
                        if (dlVarW == null) {
                        }
                        if (bxVar4.D != null) {
                            while (r16.hasNext()) {
                                obj4.getClass();
                                bxVar = (bx) obj4;
                                if (p70.q.H(bxVar.D, bxVar4.D)) {
                                    bxVar.D = null;
                                }
                            }
                            bzVar.T(p52.v.S(new k32.cj(str5)));
                            return true;
                        }
                    }
                }
                return true;
            default:
                return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:65:0x011f  */
    /* JADX WARN: Code duplicated, block: B:96:0x01aa  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.Object, p52.b9] */
    /* JADX WARN: Type inference failed for: r10v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r10v6, types: [java.util.List] */
    public static final boolean C8(bl blVar, int i, cj cjVar, Throwable th) {
        f60.fc fcVarDD;
        List listB9;
        p52.bm bmVar;
        boolean z;
        p69.g lVar;
        c63.d dVar;
        f88.f1 f1VarM;
        ?? arrayList = p52.b9.CF;
        if (i != 22) {
            if (i == 136) {
                long jQ = blVar.Q();
                dl dlVarW = blVar.B() ? W(blVar, th) : null;
                p69.g gVar = (p69.g) cjVar.BP.remove(Long.valueOf(jQ));
                if (gVar != null) {
                    gVar.invoke(dlVarW);
                    return true;
                }
            } else {
                if (i == 144) {
                    cjVar.BD = blVar.L();
                    return true;
                }
                switch (i) {
                    case 128:
                        long jQ2 = blVar.Q();
                        int iP = blVar.P();
                        int i24 = 1;
                        if (iP != 0) {
                            i24 = 2;
                            if (iP != 1) {
                                i24 = 3;
                                if (iP != 2) {
                                    i24 = 4;
                                }
                            }
                        }
                        String strL = blVar.L();
                        int iD = blVar.D();
                        if (iD != 0) {
                            arrayList = new ArrayList(iD);
                            do {
                                arrayList.add(new p51.k(blVar.L(), blVar.L()));
                                iD--;
                            } while (iD > 0);
                        }
                        byte[] bArrC = blVar.C();
                        String str = cjVar.BG;
                        k32.d5 d5Var = str != null ? new k32.d5(str) : null;
                        if (i24 != 1) {
                            d5Var = null;
                        }
                        String str2 = d5Var != null ? d5Var.B : null;
                        if (str2 != null) {
                            List listS = p52.v.S(str2);
                            bm bmVar2 = new bm();
                            bmVar2.J(listS);
                            bArrC = cjVar.B.step(cjVar.BH, 21L, jQ2, cjVar.BW + cjVar.K().F, p52.t.CT(bmVar2.L(), bArrC));
                        }
                        g5 g5Var = new g5(i24, strL, arrayList, bArrC);
                        if (i24 == 2 && !cjVar.BR && p79.b5.BW(strL, "/PerformAction", false)) {
                            cjVar.BQ.add(Long.valueOf(jQ2));
                        }
                        if (cjVar.BQ.contains(Long.valueOf(jQ2))) {
                            cjVar.BV = jQ2;
                        }
                        if (i24 == 2) {
                            z = cjVar.B4.CJ.CG;
                        }
                        if (i24 == 1) {
                            f3 f3Var = cjVar.B8;
                            cb cbVar = new cb(cjVar, jQ2);
                            cj cjVar2 = (cj) f3Var.CF;
                            c63.d dVar2 = cjVar2.H.B4;
                            if (!cjVar2.J || cjVar2.C.K) {
                                dVar2 = null;
                            }
                            boolean z8 = false;
                            if (f3Var.CP.B == 1 && ((!cjVar2.G.B || f3Var.B6()) && f3Var.CH.L() && g36.s.F((g36.n) cjVar2.H.B.invoke()))) {
                                gf gfVar = (gf) f3Var.CG;
                                if (!gfVar.D3() && !((Boolean) gfVar.B1.getValue()).booleanValue() && ((f1VarM = gfVar.M()) == null || !f1VarM.B)) {
                                    z8 = true;
                                }
                            }
                            Long l = null;
                            if (dVar2 != null) {
                                if (z8) {
                                    dVar = dVar2;
                                    if (!((Boolean) cj.F((cj) f3Var.CF, Boolean.FALSE, new f91.bv(dVar2, f3Var, (byte) 21))).booleanValue()) {
                                        dVar = null;
                                    }
                                } else {
                                    dVar = null;
                                }
                                if (dVar != null) {
                                    l = 12000L;
                                }
                            }
                            lVar = new d98.m4(f3Var, g5Var, l, dVar2, cbVar, (byte) 9);
                        } else if (cjVar.M && p79.b5.BW(strL, "/PerformAction", false)) {
                            c6 c6Var = cjVar.B9;
                            kw kwVarT = c6Var.T();
                            ch6 ch6Var = (ch6) ch6.KM.H(bArrC);
                            d46 d46Var = ch6Var.CL;
                            ch6 ch6VarX = f04.fh.X(ch6.L(ch6Var, null, d46Var != null ? (d46) ((p69.g) p52.bk.B9(c6Var.CL, d46Var.CL)).invoke(d46Var) : null, null, null, null, null, null, -3, 134217727), kwVarT, c6Var.CP);
                            HashSet hashSet = c6Var.CM;
                            t8 t8Var = ch6VarX.K7;
                            lVar = new e81.d7(c6Var, ch6VarX, kwVarT, p52.b2.BQ(hashSet, t8Var != null ? t8Var.CJ : null), g5Var);
                        } else {
                            d6 d6Var = cjVar.B6;
                            f72.n nVar = new f72.n((Object) cjVar, (byte) 6);
                            List list = d6Var.CL;
                            d6Var.CL = null;
                            lVar = list == null ? new f65.l((Object) nVar, (Object) g5Var, (Object) d6Var, (byte) 4) : new d4(d6Var, list, nVar, g5Var);
                        }
                        cjVar.BN.put(Long.valueOf(jQ2), p90.b9.BF(cjVar.P, null, z ? 4 : 1, new cc(z, lVar, cjVar, i24, jQ2), 1));
                        return true;
                    case 129:
                        p90.c7 c7Var = (p90.c7) cjVar.BN.remove(Long.valueOf(blVar.Q()));
                        if (c7Var != null) {
                            c7Var.J(null);
                            return true;
                        }
                        break;
                    case 130:
                        long jQ3 = blVar.Q();
                        int iP2 = blVar.P();
                        char c = 1;
                        if (iP2 != 0) {
                            c = 2;
                            if (iP2 != 1) {
                                c = 3;
                                if (iP2 != 2) {
                                    c = 4;
                                }
                            }
                        }
                        long jQ4 = blVar.Q();
                        long jQ5 = blVar.Q();
                        boolean z10 = c == 1;
                        if (c == 2) {
                            cjVar.BS = jQ3;
                        }
                        cjVar.BN.put(Long.valueOf(jQ3), p90.b9.BF(cjVar.P, null, 1, new cd(z10, cjVar, jQ4, jQ5, !cjVar.B8.KH, jQ3), 1));
                        return true;
                    default:
                        return false;
                }
            }
            return true;
        }
        d89.fk fkVarL = L(blVar);
        int iD2 = blVar.D();
        dn dnVar = cjVar.B4;
        dnVar.CL = fkVarL;
        dnVar.CM = (f80.d) fkVarL.J;
        dnVar.B2();
        l88.cr crVar = cjVar.T.CK;
        List list2 = (List) crVar.CM;
        crVar.CM = arrayList;
        HashMap map = (HashMap) crVar.CJ;
        if (list2.isEmpty()) {
            crVar.CJ = new HashMap(iD2 * 2);
        }
        ArrayList arrayList2 = new ArrayList(list2.size() + iD2);
        for (int i39 = 0; i39 < iD2; i39++) {
            br brVarDG = crVar.DG(blVar, map);
            ((HashMap) crVar.CJ).put(brVarDG.B.B, brVarDG);
            arrayList2.add(brVarDG);
        }
        ((HashMap) crVar.CL).clear();
        p52.b7.BB(arrayList2, list2);
        g6 g6Var = (g6) crVar.CG;
        gf gfVar2 = (gf) g6Var.CG;
        ArrayList arrayList3 = new ArrayList(arrayList2.size());
        ArrayList arrayList4 = new ArrayList(arrayList2.size() * 2);
        LinkedHashMap linkedHashMap = g6Var.CN;
        ArrayList arrayListCZ = arrayList2;
        if (!linkedHashMap.isEmpty()) {
            Collection collectionValues = linkedHashMap.values();
            collectionValues.getClass();
            arrayListCZ = p52.b2.CZ(collectionValues, arrayList2);
        }
        int size = arrayListCZ.size();
        int i100 = 0;
        while (i100 < size) {
            Object obj = arrayListCZ.get(i100);
            i100++;
            br brVar = (br) obj;
            if (!brVar.F) {
                arrayList3.add(brVar.B);
                p52.b7.BB(arrayList4, g6Var.V(brVar));
            }
        }
        g04.f fVar = gfVar2.B;
        if (!fVar.C9().isEmpty()) {
            gm gmVar = ((cj) g6Var.CF).B0;
            gf gfVar3 = (gf) gmVar.CG;
            if (((cj) gmVar.CF).N.KX) {
                f88.dx dxVarC1 = gfVar3.B.C1();
                p83.l lVar2 = dxVarC1 != null ? dxVarC1.B : null;
                if (lVar2 == null || lVar2.isEmpty()) {
                    ArrayList arrayList5 = new ArrayList();
                    int size2 = arrayList2.size();
                    int i101 = 0;
                    while (i101 < size2) {
                        Object obj2 = arrayList2.get(i101);
                        i101++;
                        if (!((br) obj2).F) {
                            arrayList5.add(obj2);
                        }
                    }
                    ArrayList arrayList6 = new ArrayList(p52.b3.B5(arrayList5, 10));
                    int size3 = arrayList5.size();
                    int i102 = 0;
                    while (i102 < size3) {
                        Object obj3 = arrayList5.get(i102);
                        i102++;
                        arrayList6.add(((br) obj3).B);
                    }
                    k3 k3Var = (k3) p52.b2.CF(arrayList6);
                    f76.bj.N(gfVar3, arrayList6, k3Var != null ? k3Var.B : null);
                }
            }
            List listDK = p52.b2.DK(arrayList2, 64);
            ArrayList arrayList7 = new ArrayList();
            for (Object obj4 : listDK) {
                if (!((br) obj4).F) {
                    arrayList7.add(obj4);
                }
            }
            int size4 = arrayList7.size();
            int i103 = 0;
            while (i103 < size4) {
                Object obj5 = arrayList7.get(i103);
                i103++;
                br brVar2 = (br) obj5;
                k3 k3Var2 = (k3) d98.fq.H(gfVar3.BL().B, brVar2.B.B);
                if (k3Var2 != null && k3Var2.M) {
                    gfVar3.B.G.J(p52.v.B1(new k32.d5(brVar2.B.B)));
                }
                gmVar.B6(brVar2.B);
            }
            ListIterator listIterator = ((p84.b) gfVar3.B.C9()).listIterator(0);
            while (listIterator.hasNext()) {
                f88.kw kwVar = (f88.kw) listIterator.next();
                if (kwVar instanceof kt) {
                    kt ktVar = (kt) kwVar;
                    k3 k3Var3 = ktVar.CG;
                    m0 m0Var = ktVar.KB;
                    m0Var.getClass();
                    if (!(m0Var instanceof ks) && !m0Var.XT()) {
                        p52.bp bpVar = new p52.bp(arrayList2, (byte) 0);
                        if (!bpVar.isEmpty()) {
                            Iterator it = bpVar.iterator();
                            do {
                                bmVar = (p52.bm) it;
                                if (bmVar.CG.hasPrevious()) {
                                }
                            } while (!p70.q.H(((br) bmVar.CG.previous()).B.B, k3Var3.B));
                        }
                        ss.B0(k3Var3.B, gmVar.K5);
                        break;
                    }
                }
            }
        }
        k3 k3Var4 = (k3) p52.b2.CF(arrayList3);
        String str3 = null;
        if (k3Var4 != null) {
            k32.d5 d5Var2 = new k32.d5(k3Var4.B);
            if (linkedHashMap.containsKey(new k32.d5(d5Var2.B))) {
                d5Var2 = null;
            }
            if (d5Var2 != null) {
                str3 = d5Var2.B;
            }
        }
        f04.f0.BM(gfVar2, arrayList3, str3);
        HashSet hashSet2 = new HashSet();
        ListIterator listIterator2 = ((p84.b) fVar.C9()).listIterator(0);
        while (listIterator2.hasNext()) {
            f88.kw kwVar2 = (f88.kw) listIterator2.next();
            if (kwVar2 instanceof kt) {
                kt ktVar2 = (kt) kwVar2;
                m0 m0Var2 = ktVar2.KB;
                m0Var2.getClass();
                if (!(m0Var2 instanceof ks)) {
                    k3 k3Var5 = ktVar2.CF;
                    String str4 = k3Var5 != null ? k3Var5.B : null;
                    p52.b7.BB(hashSet2, p52.t.C0(new k32.d5[]{str4 != null ? new k32.d5(str4) : null, new k32.d5(ktVar2.CG.B)}));
                }
            }
        }
        f88.cg cgVar = fVar.D8().F;
        if (cgVar != null && (listB9 = cgVar.B9()) != null) {
            Iterator it2 = listB9.iterator();
            while (it2.hasNext()) {
                ss.B0(((k3) it2.next()).B, hashSet2);
            }
        }
        f88.dx dxVarC2 = fVar.C1();
        if (dxVarC2 != null) {
            Iterator it3 = dxVarC2.F.iterator();
            while (it3.hasNext()) {
                ss.B0(((k3) it3.next()).B, hashSet2);
            }
            Iterator it4 = hashSet2.iterator();
            while (it4.hasNext()) {
                if (d98.fq.B4(dxVarC2.B, ((k32.d5) it4.next()).B)) {
                    it4.remove();
                }
            }
        }
        f07.bb.CR(fVar.G, arrayList4, hashSet2);
        f3 f3Var2 = cjVar.B8;
        gf gfVar4 = (gf) f3Var2.CG;
        gb gbVar = f3Var2.CM;
        cj cjVar3 = gbVar.B;
        gbVar.R = cjVar3.B8.B6();
        cjVar3.L(new g8(gbVar, (byte) 2));
        gbVar.F();
        g7 g7Var = f3Var2.CJ;
        gf gfVar5 = g7Var.C;
        if (g7Var.F != null) {
            g7Var.F = null;
            g7Var.L = null;
            gfVar5.BV.setValue(null);
            h9.cj cjVar4 = gfVar5.C8;
            Boolean bool = Boolean.FALSE;
            cjVar4.setValue(bool);
            gfVar5.C7.setValue(bool);
        }
        if (!f3Var2.B6() && (fcVarDD = gfVar4.B.DD()) != null) {
            if (fcVarDD.F != null) {
                fcVarDD = null;
            }
            if (fcVarDD != null) {
                gfVar4.C6(f60.fc.B(fcVarDD, null, null, new f60.g0(true, p80.j.P(fcVarDD.B.B()), (d27.d) null, 12), 7));
            }
        }
        f3Var2.L2 = 3;
        f3Var2.K2 = null;
        f3Var2.KQ.Z();
        f3Var2.JX = true;
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:86:0x015a  */
    public static final boolean C9(bl blVar, int i, ct ctVar) {
        Object obj;
        boolean zBooleanValue;
        boolean z;
        k0 k0Var;
        cj cjVar = (cj) ctVar.CF;
        if (i != 51203) {
            return false;
        }
        long jQ = blVar.Q();
        boolean zB = blVar.B();
        boolean zB2 = blVar.B();
        boolean zB3 = blVar.B();
        boolean zB4 = blVar.B();
        boolean zB5 = blVar.B();
        int iP = blVar.P();
        int i24 = 1;
        if (iP != 0) {
            i24 = 2;
            if (iP != 1) {
                i24 = 3;
                if (iP != 2) {
                    i24 = 4;
                    if (iP != 3) {
                        i24 = 5;
                    }
                }
            }
        }
        h5 h5Var = new h5(jQ, zB, zB2, zB3, zB4, zB5, i24, blVar.K());
        gf gfVar = (gf) ctVar.CG;
        hp hpVar = hp.CF;
        hp hpVar2 = hpVar;
        if (zB) {
            hpVar2 = hp.CG;
        }
        f60.b1.C(gfVar, "hub call refused for a step-up", g04.b.BC("step_up", g04.b.B1(hpVar2)), new g59.b2("write", Boolean.valueOf(zB2)), new g59.b2("for_session", Boolean.valueOf(zB3)));
        boolean z8 = false;
        if (!zB2 && !zB5) {
            z8 = true;
        }
        boolean z10 = i24 == 1;
        p83.j jVarD = gfVar.D();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : jVarD) {
            k kVar = (k) obj2;
            if (kVar.C() == j.CH && !kVar.T.C) {
                arrayList.add(obj2);
            }
        }
        int size = arrayList.size();
        int i39 = 0;
        while (true) {
            obj = null;
            if (i39 >= size) {
                break;
            }
            obj = arrayList.get(i39);
            i39++;
            k kVar2 = (k) obj;
            if (i24 == 2) {
                if (kVar2.B != null || kVar2.F != null) {
                    break;
                }
            } else {
                if (i24 == 3 && kVar2.D != null) {
                    break;
                }
            }
        }
        k kVar3 = (k) obj;
        boolean z11 = false;
        if (kVar3 != null && (k0Var = kVar3.B) != null && !k0Var.L) {
            z11 = true;
        }
        String str = h5Var.H;
        if (str == null) {
            str = null;
        }
        f88.jl jlVar = str != null ? f88.jl.CG : zB2 ? f88.jl.CH : f88.jl.CF;
        boolean z12 = false;
        if (zB3 && h5Var.D) {
            z12 = true;
        }
        jm jmVar = new jm(hpVar2, jlVar, zB3, z12);
        if (str != null) {
            zBooleanValue = ((Boolean) cjVar.H.W.invoke()).booleanValue();
        } else {
            zBooleanValue = false;
            if (!z11 && ctVar.V()) {
                if (z8) {
                    f9 f9Var = cjVar.B8.CK;
                    f9Var.getClass();
                    try {
                        z = false;
                        if (((Boolean) f9Var.B.H.B0.invoke()).booleanValue() && f9Var.R.add(hpVar2)) {
                            z = true;
                        }
                        if (z) {
                            f9Var.S = hpVar2;
                        }
                    } catch (Exception e) {
                        f75.h.L("reading the flag for a page's step-up threw", e, p52.v.S("hub_older_page_step_up_flag_threw"));
                        z = false;
                    }
                    if (z) {
                        zBooleanValue = true;
                    }
                } else {
                    zBooleanValue = true;
                }
            }
        }
        if (zB5) {
            ctVar.K2.setValue(Boolean.valueOf(zBooleanValue));
        }
        if (zB5) {
            cjVar.B8.JX = true;
        }
        if (zB5 && zBooleanValue) {
            cjVar.B8.CK.R.add(hpVar2);
        }
        if (zB5 && hpVar2 == hpVar && cjVar.C.K) {
            f3 f3Var = cjVar.B8;
            f3Var.K8 = true;
            if (!f3Var.B6()) {
                ((cj) f3Var.CF).B(new b2(f3Var, (byte) 3));
            }
            f3Var.JX = true;
        }
        if (zB2 && !z11) {
            ctVar.W();
        }
        if (zB2) {
            ctVar.K0 = true;
        }
        if (str != null) {
            g04.b8.H(gfVar);
        }
        if (str != null) {
            ctVar.K1 = true;
        }
        if (z10) {
            ctVar.JX = f78.bm.CJ;
        }
        cjVar.BN.put(Long.valueOf(h5Var.B), p90.b9.BF(cjVar.P, null, 1, new cs(zBooleanValue, ctVar, z8, jlVar, hpVar2, h5Var, z11, str, jmVar, z10, kVar3), 1));
        return true;
    }

    public static final boolean CB(bl blVar, int i, d0 d0Var) {
        c22.c9 c9Var;
        Object objPrevious;
        h9.cj cjVar = d0Var.CK;
        cj cjVar2 = (cj) d0Var.CF;
        HashSet hashSet = d0Var.CM;
        ArrayList arrayList = d0Var.CJ;
        byte b = 1;
        if (i != 31) {
            if (i != 32) {
                return false;
            }
            String strL = blVar.L();
            boolean zB = blVar.B();
            if (p52.b7.BG(arrayList, new f53.d4(strL, (byte) 12), true)) {
                cjVar.setValue(p52.bk.BF(d0Var.V(), new k32.fm(strL)));
            }
            if (!zB) {
                return true;
            }
            hashSet.add(new k32.fm(strL));
            d0Var.K2.remove(new k32.fm(strL));
            cjVar.setValue(p52.bk.BF(d0Var.V(), new k32.fm(strL)));
            p90.c7 c7Var = (p90.c7) d0Var.K0.remove(new k32.fm(strL));
            if (c7Var != null) {
                c7Var.J(null);
            }
            cjVar2.B(new cw(d0Var, strL, b));
            return true;
        }
        String strL2 = blVar.L();
        int iP = blVar.P();
        if (iP != 0) {
            c9Var = iP != 1 ? c22.c9.CF : c22.c9.CH;
        } else {
            c9Var = c22.c9.CG;
        }
        String strL3 = blVar.L();
        String strL4 = blVar.L();
        String strL5 = blVar.L();
        String strL6 = blVar.L();
        String strK = blVar.K();
        String strK2 = blVar.K();
        if (hashSet.contains(new k32.fm(strL3)) || d0Var.CL.contains(new k32.fm(strL3))) {
            return true;
        }
        boolean z = true;
        if (!strL6.equals(cjVar2.B4.CK) && !cjVar2.B2.CJ.contains(strL6)) {
            z = false;
        }
        List list = d0Var.K1;
        ListIterator listIterator = list.listIterator(list.size());
        while (true) {
            objPrevious = null;
            if (!listIterator.hasPrevious()) {
                break;
            }
            objPrevious = listIterator.previous();
            p51.k kVar = (p51.k) objPrevious;
            if (z && p70.q.H(kVar.CF, strK)) {
                break;
            }
        }
        p51.k kVar2 = (p51.k) objPrevious;
        List list2 = kVar2 != null ? (List) kVar2.CG : null;
        p52.b7.BG(arrayList, new f53.d4(strL3, (byte) 11), true);
        arrayList.add(new cx(strL3, strL4, strL5, list2, c9Var, strK2 != null ? p79.b5.C9(p79.x.F5(strK2, '-', ""), 10) : null));
        cjVar.setValue(p52.bk.BL(d0Var.V(), new p51.k(new k32.fm(strL3), new k32.d5(strL2))));
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:235:0x0502  */
    /* JADX WARN: Code duplicated, block: B:288:0x0641  */
    /* JADX WARN: Code duplicated, block: B:402:0x0887  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v6, types: [p52.b9] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r5v14, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.lang.Iterable] */
    public static final boolean CC(bl blVar, int i, d8 d8Var) {
        boolean z;
        int i24;
        boolean z8;
        dl dlVar;
        g59.b2 b2VarBC;
        Throwable th;
        c72.c2 bvVar;
        b58.dv dvVar;
        cj cjVar = (cj) d8Var.CF;
        byte b = 1;
        if (i == 63) {
            int iP = blVar.P();
            int i39 = 4;
            if (iP != 0) {
                i39 = 2;
                if (iP != 1) {
                    i39 = 3;
                }
            }
            Long lJ = blVar.J();
            if (d8Var.CH == null) {
                d8Var.CH = new jh(i39, lJ, Long.valueOf(cjVar.K().B));
            }
        } else {
            if (i != 190) {
                return false;
            }
            gf gfVar = (gf) d8Var.CG;
            h9.cj cjVar2 = gfVar.BS;
            final g4 g4Var = d8Var.CJ;
            AtomicReference atomicReference = g4Var.Q;
            String str = g4Var.F;
            HashMap map = g4Var.K;
            gf gfVar2 = g4Var.G;
            cj cjVar3 = g4Var.B;
            Throwable th2 = cjVar.BX;
            gq gqVar = cjVar.W;
            f3 f3Var = cjVar.B8;
            int iP2 = blVar.P();
            if (iP2 == 24) {
                String strL = blVar.L();
                int iP3 = blVar.P();
                char c = 1;
                if (iP3 != 0) {
                    c = 2;
                    if (iP3 != 1) {
                        c = 3;
                        if (iP3 != 2) {
                            c = 4;
                        }
                    }
                }
                int iP4 = blVar.P();
                char c3 = 1;
                if (iP4 != 0) {
                    c3 = 2;
                    if (iP4 != 1) {
                        c3 = 3;
                    }
                }
                String strL2 = blVar.L();
                String strK = blVar.K();
                String strK2 = blVar.K();
                String strL3 = blVar.L();
                String strL4 = blVar.L();
                k09.nv.INSTANCE.getClass();
                boolean zBW = p79.b5.BW(strL4, "launch_extended_search_task", false);
                f11.l lVar = g4Var.D.F;
                tp tpVarH = f62.jd.H(gfVar2, strL, cjVar3.K().B);
                if (tpVarH != null) {
                    if (zBW && c != 4 && g4Var.R.add(new p51.k(new k32.d5(strL), strK))) {
                        Object bvVar2 = c == 1 ? new c72.bv(12, "api_error", false, "launch_failed") : (c == 2 || tpVarH.D()) ? f79.n.B : new c72.bv(12, "user_error", false, "not_started");
                        if (!f60.gz.J(gfVar2)) {
                            cjVar3.B(new b6(g4Var, bvVar2, (byte) 10));
                        }
                    }
                    if (c != 3 && ((c != 2 || c3 == 2) && strL2.length() != 0 && !f60.gz.J(gfVar2))) {
                        qc qcVarW = c3 == 3 ? qc.MCP_APP : f07.l.W(strL2, lVar);
                        Set set = c89.bd.B;
                        String strB = c68.q.B(strL2, qcVarW, p70.q.H(strK2, "first_party"), f07.l.M(strL2, lVar));
                        Boolean boolValueOf = Boolean.valueOf(c != 4);
                        if (qcVarW != qc.LOCAL) {
                            strL2 = strL3;
                            if (strL3.length() == 0) {
                                strL2 = "other";
                            }
                        }
                        g4Var.L(new lj(qcVarW, strB, strK, strL, str, boolValueOf, (Long) null, c70.m2.HUB, strL2));
                        return true;
                    }
                }
            } else if (iP2 != 25) {
                switch (iP2) {
                    case 0:
                        boolean zB = blVar.B();
                        long jH = g4Var.H();
                        bt3 bt3Var = g4Var.J;
                        int i100 = 0;
                        if (bt3Var != null) {
                            i100 = bt3Var.D + 1;
                            bt3Var.D = i100;
                        }
                        g4Var.H = new g1(jH, i100, zB);
                        f3Var.KX = false;
                        if (f3Var.KW == null && f3Var.CH.J() && ((i24 = f3Var.CP.B) == 1 || i24 == 6)) {
                            f3Var.KW = (f14.c4) cj.F((cj) f3Var.CF, null, new dx(f3Var, (byte) 2));
                            return true;
                        }
                        break;
                    case 1:
                        g1 g1Var = g4Var.H;
                        if (g1Var != null) {
                            g1Var.F = Long.valueOf(g4Var.H());
                            return true;
                        }
                        break;
                    case 2:
                        g1 g1Var2 = g4Var.H;
                        if (g1Var2 != null) {
                            g1Var2.G = Long.valueOf(g4Var.H());
                        }
                        g1 g1Var3 = g4Var.H;
                        f60.b1.C(gfVar2, "hub stream connected", new g59.b2("resume", g1Var3 != null ? Boolean.valueOf(g1Var3.D) : null), new g59.b2("after_loss", Boolean.valueOf(g4Var.J != null)));
                        bt3 bt3Var2 = g4Var.J;
                        if (bt3Var2 != null) {
                            g4Var.J = null;
                            f88.f1 f1VarM = gfVar2.M();
                            g4Var.L(new w7(str, f1VarM != null ? Boolean.valueOf(f1VarM.B) : null, bt3Var2.D, g4Var.H() - bt3Var2.B, bt3Var2.C));
                        }
                        f3Var.KX = true;
                        f3Var.BJ(new dv(b));
                        cjVar2.setValue(Boolean.FALSE);
                        return true;
                    case 3:
                        int i101 = 1;
                        switch (blVar.P()) {
                            case 0:
                                break;
                            case 1:
                                i101 = 2;
                                break;
                            case 2:
                                i101 = 3;
                                break;
                            case 3:
                                i101 = 4;
                                break;
                            case 4:
                                i101 = 5;
                                break;
                            case 5:
                                i101 = 6;
                                break;
                            case 6:
                                i101 = 7;
                                break;
                            default:
                                i101 = 8;
                                break;
                        }
                        dl dlVarW = blVar.B() ? W(blVar, th2) : null;
                        g4Var.K(i101, dlVarW);
                        cj cjVar4 = (cj) f3Var.CF;
                        if (i101 != 2) {
                            if (i101 == 3 || i101 == 4) {
                                cjVar4.P("streamEndedByServer", dq.CH);
                            }
                            if (dlVarW != null || !f3Var.KX) {
                                f3Var.BJ(new f75.f(f3Var, dlVarW, (byte) 29));
                            }
                            if (dlVarW != null && i101 == 5 && (((gf) f3Var.CG).B.CP() instanceof f60.fs)) {
                                int i102 = f3Var.KN + 1;
                                f3Var.KN = i102;
                                Integer numFV = cjVar4.F.FV();
                                if (i102 >= (numFV != null ? numFV.intValue() : Integer.MAX_VALUE)) {
                                    int i103 = f3Var.B2() ? 5 : 4;
                                    Throwable th3 = dlVarW.P;
                                    f3Var.B1(i103, th3 != null ? f70.v.BR(th3) : dlVarW.C());
                                    f3Var.JX = true;
                                }
                            }
                        }
                        cjVar2.setValue(Boolean.FALSE);
                        return true;
                    case 4:
                        long jG = blVar.G();
                        String strL5 = blVar.L();
                        String strK3 = blVar.K();
                        if (strK3 == null) {
                            strK3 = null;
                        }
                        gq gqVar2 = cjVar3.W;
                        gf gfVar3 = (gf) gqVar2.CG;
                        HashMap map2 = gqVar2.CL;
                        map2.put(Long.valueOf(jG), new gp(strL5, gqVar2.V()));
                        if (strL5.equals("stop")) {
                            g59.b2 b2Var = new g59.b2("version", Long.valueOf(jG));
                            String strCJ = gfVar3.B.CJ();
                            if (strCJ == null) {
                                strCJ = null;
                            }
                            f60.b1.C(gfVar3, "hub stop sent", b2Var, g04.b.BC("reply", strCJ != null ? new g59.m(strCJ) : null));
                        } else if (strL5.equals("send")) {
                            g59.b2 b2Var2 = new g59.b2("version", Long.valueOf(jG));
                            Collection collectionValues = map2.values();
                            collectionValues.getClass();
                            Collection collection = collectionValues;
                            int i104 = 0;
                            if (!collection.isEmpty()) {
                                Iterator it = collection.iterator();
                                while (it.hasNext()) {
                                    if (((gp) it.next()).B.equals(strL5) && (i104 = i104 + 1) < 0) {
                                        p52.v.B2();
                                        throw null;
                                    }
                                }
                            }
                            if (i104 <= 1) {
                                z8 = gfVar3.J().B() ? false : true;
                            }
                            f60.b1.C(gfVar3, "hub send dispatched", b2Var2, new g59.b2("queued", Boolean.valueOf(z8)));
                        } else {
                            f60.b1.C(gfVar3, "hub write made", new g59.b2("version", Long.valueOf(jG)), new g59.b2("kind", strL5));
                        }
                        g3 g3Var = new g3(strK3, strL5.equals("stop"));
                        map.put(Long.valueOf(jG), g3Var);
                        g4Var.L = g3Var.F;
                        if (strL5.equals("stop")) {
                            g4Var.N = jG;
                            b58.dv dvVar2 = g4Var.M;
                            if ((dvVar2 != null ? (d44.w) dvVar2.CF : null) == null) {
                                g4Var.D(new c72.bt("superseded"));
                                c09.b6 b6VarJ7 = cjVar3.F.J7();
                                b58.dv dvVar3 = new b58.dv(jG, b6VarJ7 != null ? new d44.w(b6VarJ7, gfVar2, cjVar3.K()) : null);
                                g4Var.M = dvVar3;
                                if (b6VarJ7 != null) {
                                    g4Var.P.BK(10000L, new f67.v(g4Var, (byte) 27));
                                }
                                cjVar3.B(new n(dvVar3, g4Var, b6VarJ7, (byte) 5));
                                return true;
                            }
                        }
                        break;
                    case 5:
                        long jG2 = blVar.G();
                        cjVar.H.M.B(blVar.L());
                        gq gqVar3 = cjVar3.W;
                        gp gpVar = (gp) gqVar3.CL.get(Long.valueOf(jG2));
                        if (gpVar != null) {
                            gpVar.D++;
                            gpVar.F = gqVar3.V();
                        }
                        g3 g3Var2 = (g3) map.get(Long.valueOf(jG2));
                        if (g3Var2 != null) {
                            g3Var2.F.B++;
                            String str2 = g3Var2.B;
                            if (str2 != null) {
                                int i105 = g3Var2.D;
                                if (i105 > 0) {
                                    g04.b8.B6(gfVar2, i105, false, cjVar3.K().B, null);
                                }
                                g3Var2.D++;
                                g04.b8.B4(gfVar2, str2, cjVar3.K().F);
                                return true;
                            }
                        }
                        break;
                    case 6:
                        long jG3 = blVar.G();
                        dl dlVarW2 = blVar.B() ? W(blVar, th2) : null;
                        gq gqVar4 = cjVar3.W;
                        gm gmVar = cjVar3.B0;
                        gp gpVar2 = (gp) gqVar4.CL.get(Long.valueOf(jG3));
                        if (gpVar2 != null) {
                            g59.m mVar = dlVarW2 == null ? new g59.m("delivered") : (dlVarW2.R != null || p70.q.H(dlVarW2.J, Boolean.TRUE)) ? new g59.m("retrying") : new g59.m("abandoned");
                            gf gfVar4 = (gf) gqVar4.CG;
                            g59.b2 b2Var3 = new g59.b2("kind", gpVar2.B);
                            g59.b2 b2Var4 = new g59.b2("version", Long.valueOf(jG3));
                            g59.b2 b2Var5 = new g59.b2("attempt", Integer.valueOf(gpVar2.D));
                            g59.b2 b2VarBC2 = g04.b.BC("outcome", mVar);
                            g59.b2 b2Var6 = new g59.b2("waited_ms", Long.valueOf(gpVar2.F - gpVar2.C));
                            g59.b2 b2Var7 = new g59.b2("attempt_ms", Long.valueOf(gqVar4.V() - gpVar2.F));
                            if (dlVarW2 == null || (th = dlVarW2.R) == null) {
                                String strL6 = dlVarW2 != null ? m.L(dlVarW2) : null;
                                b2VarBC = g04.b.BC("error", strL6 != null ? new g59.m(strL6) : null);
                            } else {
                                b2VarBC = g04.b.BH("error", th);
                            }
                            f60.b1.C(gfVar4, "hub mutation attempt", b2Var3, b2Var4, b2Var5, b2VarBC2, b2Var6, b2Var7, b2VarBC);
                        }
                        g3 g3Var3 = (g3) map.get(Long.valueOf(jG3));
                        if (g3Var3 != null) {
                            String str3 = g3Var3.B;
                            g3Var3.G = dlVarW2;
                            if (dlVarW2 == null && jG3 == g4Var.N) {
                                gmVar.K2.Z();
                                g04.b8.BG((gf) gmVar.CG, gmVar.JX, false);
                                b58.dv dvVar4 = g4Var.M;
                                if (dvVar4 != null) {
                                    ((h9.cj) dvVar4.CK).setValue(c72.cc.ACCEPTED);
                                }
                            }
                            if (str3 != null) {
                                d6 d6Var = cjVar3.B6;
                                if (dlVarW2 != null) {
                                    dlVar = dlVarW2;
                                    if (!d6Var.V(dlVarW2)) {
                                        dlVar = null;
                                    }
                                } else {
                                    dlVar = null;
                                }
                                d6Var.CN = dlVar;
                            }
                            g3Var3.F.C = dlVarW2 == null;
                            if (dlVarW2 == null && str3 != null) {
                                f89.p.CQ((gf) gmVar.CG, new f53.d4(str3, (byte) 13));
                                g04.b8.B5(gfVar2, str3, cjVar3.K().F);
                                if (g3Var3.D > 1) {
                                    g4Var.C = g3Var3;
                                    return true;
                                }
                            }
                        }
                        break;
                    case 7:
                        long jG4 = blVar.G();
                        int iP5 = blVar.P();
                        hb hbVar = hb.CF;
                        hb hbVar2 = hb.CG;
                        hb hbVar3 = hb.CH;
                        hb hbVar4 = hb.CJ;
                        hb hbVar5 = hb.CL;
                        hb hbVar6 = hbVar;
                        if (iP5 != 0) {
                            hbVar6 = hbVar2;
                            if (iP5 != 1) {
                                hbVar6 = hbVar3;
                                if (iP5 != 2) {
                                    hbVar6 = hbVar4;
                                    if (iP5 != 3) {
                                        hbVar6 = hbVar5;
                                        if (iP5 == 4) {
                                            hbVar6 = hb.CK;
                                        }
                                    }
                                }
                            }
                        }
                        dl dlVarW3 = blVar.B() ? W(blVar, th2) : null;
                        gq gqVar5 = cjVar3.W;
                        gf gfVar5 = (gf) gqVar5.CG;
                        gp gpVar3 = (gp) gqVar5.CL.remove(Long.valueOf(jG4));
                        if (gpVar3 != null) {
                            String str4 = gpVar3.B;
                            f60.b1.C(gfVar5, "hub write settled", new g59.b2("version", Long.valueOf(jG4)), new g59.b2("kind", str4), g04.b.BC("ending", g04.b.B1(hbVar6)), new g59.b2("attempts", Integer.valueOf(gpVar3.D)), new g59.b2("ms", Long.valueOf(gqVar5.V() - gpVar3.C)));
                            if (dlVarW3 != null) {
                                g59.b2 b2Var8 = new g59.b2("kind", str4);
                                b58.dv dvVar5 = dlVarW3.D;
                                String strC6 = f93.h.C6(dvVar5 != null ? (String) dvVar5.CF : null);
                                f60.b1.C(gfVar5, "hub mutation refused by the server", b2Var8, g04.b.BC("error_type", strC6 != null ? new g59.m(strC6) : null), new g59.b2("has_copy", Boolean.valueOf(dlVarW3.C != null)));
                            }
                        }
                        g3 g3Var4 = (g3) map.remove(Long.valueOf(jG4));
                        if (g3Var4 != null) {
                            if (hbVar6 == hbVar4 && g3Var4 == g4Var.C) {
                                g4Var.C = null;
                            }
                            if (hbVar6 == hbVar && g3Var4.B != null && g3Var4.D > 1 && !g3Var4.F.C) {
                                g4Var.C = g3Var4;
                            }
                            g3 g3Var5 = g4Var.C;
                            if (g3Var5 != null) {
                                g4Var.C = null;
                                g04.b8.D(gfVar2, lp.CH, cjVar3.K().B, g3Var5.B);
                            }
                            if (g3Var4.C) {
                                if (hbVar6 == hbVar && jG4 == g4Var.N) {
                                    gm gmVar2 = cjVar3.B0;
                                    if (gmVar2.K3) {
                                        gmVar2.B2();
                                    }
                                }
                                dl dlVar2 = dlVarW3;
                                if (dlVarW3 == null) {
                                    dlVar2 = g3Var4.G;
                                }
                                if (hbVar6 == hbVar || hbVar6 == hbVar3) {
                                    bvVar = c72.c1.CH;
                                } else if (hbVar6 == hbVar2) {
                                    bvVar = new c72.bt("nothing_stopped");
                                } else {
                                    bvVar = dlVar2 == null ? m.D : new c72.bv(12, c72.b.K(dlVar2.C()), false, m.L(dlVar2));
                                }
                                if (hbVar6 == hbVar5) {
                                    bvVar = null;
                                } else if ((bvVar instanceof c72.bv) && !g4Var.G()) {
                                    bvVar = new c72.bt("stop_failed_reply_ended");
                                } else if (hbVar6 == hbVar4) {
                                    String str5 = null;
                                    if (dlVarW3 != null && (dvVar = dlVarW3.D) != null) {
                                        str5 = (String) dvVar.CH;
                                    }
                                    if (str5 == null) {
                                        bvVar = new c72.bv(12, "api_error", false, "rejected");
                                    }
                                }
                                g4Var.J(jG4, bvVar);
                                return true;
                            }
                        }
                        break;
                    case 8:
                        f3Var.CK.Q = W(blVar, null);
                        return true;
                    case 9:
                        boolean zB2 = blVar.B();
                        dl dlVarW4 = W(blVar, null);
                        if (gqVar.CH.add(new p51.k(Boolean.valueOf(zB2), m.L(dlVarW4)))) {
                            String strL7 = m.L(dlVarW4);
                            g59.b2 b2VarBC3 = g04.b.BC("code", strL7 != null ? new g59.m(strL7) : null);
                            gf gfVar6 = (gf) gqVar.CG;
                            if (zB2) {
                                f60.b1.C(gfVar6, "hub viewer clear failed", b2VarBC3);
                                return true;
                            }
                            f60.b1.C(gfVar6, "hub viewer report failed", b2VarBC3);
                            return true;
                        }
                        break;
                    case 10:
                        boolean zB3 = blVar.B();
                        boolean z10 = d8Var.CM;
                        d8Var.CM = zB3;
                        if (zB3 && !z10 && cjVar.G.B) {
                            g04.b8.W(gfVar, cjVar.K());
                            return true;
                        }
                        break;
                    case 11:
                        String strK4 = blVar.K();
                        atomicReference.set(new g2(strK4, g4Var.H()));
                        g4Var.L(new c70.s(str, strK4, (byte) 2));
                        return true;
                    case 12:
                        final String strK5 = blVar.K();
                        int iP6 = blVar.P();
                        final int i106 = 2;
                        if (iP6 != 0) {
                            i106 = 3;
                            if (iP6 != 1) {
                                i106 = 4;
                                if (iP6 != 2) {
                                    i106 = 5;
                                    if (iP6 != 3) {
                                        i106 = 6;
                                        if (iP6 != 4) {
                                            i106 = 7;
                                        }
                                    }
                                }
                            }
                        }
                        final long jQ = blVar.Q();
                        final Long lValueOf = blVar.B() ? Long.valueOf(blVar.Q()) : null;
                        Integer numH = blVar.H();
                        final bn0 bn0VarX = null;
                        if (numH != null) {
                            bm9 bm9Var = bn0.CG;
                            bn0VarX = d89.cn.X(numH.intValue());
                        }
                        if (((g2) atomicReference.getAndSet(null)) != null) {
                            cjVar3.B(new b() { // from class: f92.g0
                                @Override // f92.b
                                public final void run() {
                                    g4 g4Var2 = g4Var;
                                    String str6 = g4Var2.F;
                                    int i107 = i106;
                                    long j = jQ;
                                    c70.gh ghVar = new c70.gh(i107, j, lValueOf, str6, strK5);
                                    g4Var2.D.C(ghVar, c72.h.WORKSPACE_UPGRADE, f75.b1.B(i107, bn0VarX, null), j, str6);
                                }
                            });
                            return true;
                        }
                        break;
                    default:
                        int i107 = 1;
                        switch (blVar.P()) {
                            case 0:
                                break;
                            case 1:
                                i107 = 2;
                                break;
                            case 2:
                                i107 = 3;
                                break;
                            case 3:
                                i107 = 4;
                                break;
                            case 4:
                                i107 = 5;
                                break;
                            case 5:
                                i107 = 6;
                                break;
                            case 6:
                                i107 = 7;
                                break;
                            case 7:
                                i107 = 8;
                                break;
                            case 8:
                                i107 = 9;
                                break;
                            case 9:
                                i107 = 10;
                                break;
                            case 10:
                                i107 = 11;
                                break;
                            default:
                                i107 = 12;
                                break;
                        }
                        int iG = (int) blVar.G();
                        boolean zB4 = blVar.B();
                        String strK6 = blVar.K();
                        cj cjVar5 = (cj) gqVar.CF;
                        gf gfVar7 = (gf) gqVar.CG;
                        switch (d2.fn.X(i107)) {
                            case 0:
                                if (gqVar.CH.add(Integer.valueOf(iG))) {
                                    b0.C(iG);
                                    return true;
                                }
                                break;
                            case 1:
                                f60.b1.C(gfVar7, "hub held events dropped with the stream", new g59.b2("count", Integer.valueOf(iG)));
                                return true;
                            case 2:
                                f60.b1.C(gfVar7, "hub held events released off the stream", new g59.b2("count", Integer.valueOf(iG)));
                                return true;
                            case 3:
                                g59.b2 b2Var9 = new g59.b2("held", Boolean.valueOf(zB4));
                                String strCJ2 = gfVar7.B.CJ();
                                if (strCJ2 == null) {
                                    strCJ2 = null;
                                }
                                f60.b1.C(gfVar7, "hub model switch arrived", b2Var9, g04.b.BC("openReply", strCJ2 != null ? new g59.m(strCJ2) : null), new g59.b2("connected", Boolean.valueOf(gfVar7.C0())));
                                return true;
                            case 4:
                                f60.b1.C(gfVar7, "hub session statement arrived", new g59.b2("held", Boolean.valueOf(zB4)));
                                return true;
                            case 5:
                            case 6:
                                f60.b1.C(gfVar7, "hub whole state received", new g59.b2("rows", Integer.valueOf(iG)), new g59.b2("partial", Boolean.valueOf(i107 == 7)), new g59.b2("held", Boolean.valueOf(zB4)));
                                return true;
                            case 7:
                                cjVar5.V.T("StrayOlderHistoryCursor", "hub whole state carried an older-history cursor without an oldest message; read as the whole conversation, the cursor ignored");
                                return true;
                            case 8:
                                boolean z11 = iG >= 3;
                                f60.b1.C(gfVar7, "hub partial history refused: its oldest message was not carried; not applied", new g59.b2("reattachQueued", Boolean.valueOf(!z11)), new g59.b2("reattachLimitReached", Boolean.valueOf(z11)));
                                if (z11) {
                                    cjVar5.V.T("MalformedPartialHistoryPastLimit", "hub partial histories kept naming an oldest message they did not carry past the re-attach limit; the view is no longer refreshed");
                                    return true;
                                }
                                break;
                            case 9:
                                gqVar.T(strK6, new g59.m("delta"), zB4);
                                return true;
                            case 10:
                                gqVar.T(strK6, new g59.m("whole state"), zB4);
                                return true;
                            default:
                                gqVar.T(strK6, new g59.m("degraded base"), zB4);
                                return true;
                        }
                        break;
                }
            } else {
                int iD = blVar.D();
                ?? arrayList = p52.b9.CF;
                ?? arrayList2 = arrayList;
                if (iD != 0) {
                    arrayList2 = new ArrayList(iD);
                    do {
                        arrayList2.add(blVar.C());
                        iD--;
                    } while (iD > 0);
                }
                boolean zB5 = blVar.B();
                int iD2 = blVar.D();
                if (iD2 != 0) {
                    arrayList = new ArrayList(iD2);
                    do {
                        arrayList.add(blVar.C());
                        iD2--;
                    } while (iD2 > 0);
                }
                d54.q qVar = d8Var.CL;
                if (qVar != null) {
                    int i108 = 0;
                    for (Object obj : arrayList2) {
                        int i109 = i108 + 1;
                        if (i108 < 0) {
                            p52.v.B3();
                            throw null;
                        }
                        f80.k kVar = (f80.k) qVar.CK;
                        kw kwVar = (kw) kw.M7.H((byte[]) obj);
                        if (i108 == 0) {
                            z = true;
                            if (!zB5) {
                                z = false;
                            }
                        } else {
                            z = false;
                        }
                        qVar.CK = kVar.B(kwVar, z);
                        i108 = i109;
                    }
                    ArrayList arrayList3 = new ArrayList(p52.b3.B5(arrayList, 10));
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        arrayList3.add((c68) c68.KX.H((byte[]) it2.next()));
                    }
                    HashMap map3 = (HashMap) qVar.CH;
                    int size = arrayList3.size();
                    int i110 = 0;
                    while (i110 < size) {
                        Object obj2 = arrayList3.get(i110);
                        i110++;
                        map3.put(new k32.d5(((c68) obj2).CK), obj2);
                    }
                    qVar.CN = null;
                    return true;
                }
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005d  */
    /* JADX WARN: Code duplicated, block: B:31:0x0075  */
    /* JADX WARN: Code duplicated, block: B:72:0x00ff A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:73:0x0101  */
    public static final boolean CF(bl blVar, int i, f3 f3Var, Throwable th) {
        boolean z;
        boolean z8;
        Long lValueOf;
        p90.cx cxVar;
        gf gfVar = (gf) f3Var.CG;
        h9.cj cjVar = gfVar.BW;
        byte b = 1;
        if (i == 139) {
            boolean zB = blVar.B();
            f3Var.JX = true;
            if (zB) {
                f3Var.BK();
            }
        } else {
            if (i != 150) {
                switch (i) {
                    case 133:
                        dl dlVarW = W(blVar, th);
                        f3Var.JX = true;
                        f3Var.K1 = dlVarW;
                        return true;
                    case 134:
                        dl dlVarW2 = W(blVar, th);
                        f3Var.JX = true;
                        f3Var.K1 = dlVarW2;
                        f3Var.K4 = true;
                        return true;
                    case 135:
                        String strL = blVar.L();
                        f3Var.JX = true;
                        k32.cm cmVar = k32.cm.B;
                        String strH = k32.cm.H(strL);
                        if (strH == null) {
                            strH = null;
                        }
                        gfVar.C3.setValue(strH != null ? new k32.bp(strH) : null);
                        return true;
                    default:
                        return false;
                }
            }
            d51.bl blVarZ = Z(blVar);
            e98.bn bnVar = f3Var.KS;
            cj cjVar2 = (cj) f3Var.CF;
            f3Var.JX = true;
            d51.bl blVar2 = f3Var.CP;
            int i24 = blVar2.B;
            if (i24 != 3) {
                z = i24 == 4;
            }
            int i39 = blVarZ.B;
            f3Var.CP = blVarZ;
            f9 f9Var = f3Var.CK;
            boolean z10 = blVar2.H;
            if (f9Var.K) {
                z8 = true;
            } else {
                z8 = false;
                if (f9Var.C().H && !z10) {
                    z8 = true;
                }
            }
            f9Var.K = z8;
            if (f9Var.D == f6.CF && z10 && !f9Var.C().H) {
                f9Var.B(f6.CG);
            }
            if (!f9Var.C().G) {
                f9Var.J = f9Var.C().F;
            }
            if (!blVar2.J && blVarZ.J) {
                gfVar.C2.setValue(Integer.valueOf(gfVar.B6() + 1));
            }
            byte b44 = 0;
            if (f3Var.CP.L) {
                f3Var.BF("hub frame did not decode, or its partial history named an oldest message it did not carry; not applied", new p51.k[0]);
            }
            if (d2.fn.C(i39, 4) <= 0) {
                f3Var.KH = d2.fn.C(i39, 3) >= 0;
            }
            if (i39 == 1) {
                cjVar2.B7.CJ.K(2, null);
            }
            if (i39 == 1) {
                f3Var.BJ(new dv(b44));
                f3Var.KW = null;
            }
            if (i39 != 6 && (cxVar = f3Var.KZ) != null) {
                cxVar.J(null);
            }
            if (i39 == 5) {
                f3Var.KG = false;
            }
            if (i39 != 3) {
                lValueOf = null;
                if (i39 != 4) {
                    cjVar.setValue(lValueOf);
                } else if (!z) {
                    lValueOf = Long.valueOf(f3Var.KB);
                    cjVar.setValue(lValueOf);
                }
            } else if (!z) {
                lValueOf = Long.valueOf(f3Var.KB);
                cjVar.setValue(lValueOf);
            }
            if (i39 == 2) {
                f3Var.KB = cjVar2.K().F;
            }
            if (gfVar.BV() == null) {
                bnVar.Z();
                f3Var.JZ = false;
            } else if (!z) {
                bnVar.BK(5000L, new dx(f3Var, b));
            }
            if (d2.fn.C(i39, 4) >= 0) {
                gfVar.C0.setValue(Boolean.FALSE);
            }
            if (i39 != 2 && i39 != 3) {
                f3Var.K0 = i39 == 5;
            }
            if (i39 == 4) {
                f3Var.K1 = null;
            }
            if (i39 != 6 && f3Var.BB()) {
                gfVar.C4.setValue(null);
                f3Var.K1 = null;
                gfVar.F7(gfVar.B.D8().C(null));
                return true;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x002c  */
    public static final boolean CG(bl blVar, int i, f9 f9Var) {
        f60.g8 g8Var;
        boolean z;
        b58.dv dvVar;
        cj cjVar = f9Var.B;
        f3 f3Var = cjVar.B8;
        if (i == 29) {
            int iP = blVar.P();
            if (iP != 0) {
                g8Var = iP != 1 ? f60.g8.CF : f60.g8.CH;
            } else {
                g8Var = f60.g8.CG;
            }
            f3Var.JX = true;
            f9Var.T = g8Var;
            return true;
        }
        if (i != 153) {
            return false;
        }
        int iP2 = blVar.P();
        char c = 3;
        if (iP2 != 0) {
            c = 4;
            if (iP2 != 1) {
                c = 2;
                if (iP2 != 2) {
                    c = 5;
                    if (iP2 != 3 && iP2 != 4) {
                        c = 1;
                    }
                }
            }
        }
        f3Var.JX = true;
        if (c != 2) {
            z = c == 4;
        }
        f9Var.V = z;
        if (z) {
            f9Var.X = null;
        }
        f9Var.P = c == 5;
        if (c == 2) {
            f9Var.B(f6.CF);
            return true;
        }
        f9Var.L = null;
        if (c != 3 && c != 4) {
            f9Var.R.clear();
            return true;
        }
        final boolean z8 = c == 3;
        if (z8) {
            f9Var.H(f6.CH);
        }
        cjVar.B(new b() { // from class: f92.f5
            @Override // f92.b
            public final void run() {
                f60.b1.D("hub page read failed", new g59.b2("refused", Boolean.valueOf(z8)));
            }
        });
        if (!z8) {
            dl dlVar = f9Var.Q;
            if (!p70.q.H(dlVar != null ? dlVar.B : null, "server_error")) {
                return true;
            }
        }
        p51.k kVar = new p51.k("refused", Boolean.valueOf(z8));
        dl dlVar2 = f9Var.Q;
        String str = null;
        if (dlVar2 != null && (dvVar = dlVar2.D) != null) {
            str = (String) dvVar.CH;
        }
        f3Var.BF("hub older-history page read failed", kVar, new p51.k("code", f93.h.C6(str)));
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.util.ArrayList] */
    public static final boolean CH(bl blVar, int i, g7 g7Var, db4 db4Var) {
        int iNextIndex;
        List list = p52.b9.CF;
        if (i != 43523) {
            return false;
        }
        boolean zB = blVar.B();
        List<String> listM = blVar.M();
        boolean zB2 = blVar.B();
        int iD = blVar.D();
        ?? arrayList = list;
        if (iD != 0) {
            arrayList = new ArrayList(iD);
            do {
                arrayList.add(B4(blVar, db4Var));
                iD--;
            } while (iD > 0);
        }
        ArrayList arrayList2 = new ArrayList(p52.b3.B5(arrayList, 10));
        for (br brVar : arrayList) {
            arrayList2.add(new k9(brVar.B, brVar.B()));
        }
        if (arrayList2.isEmpty()) {
            g7Var.B();
            return true;
        }
        if (!listM.isEmpty() || zB2) {
            List list2 = g7Var.M;
            ArrayList arrayList3 = new ArrayList(p52.b3.B5(listM, 10));
            for (String str : listM) {
                arrayList3.add(str.equals("self_harm_risk") ? c89.cb.B : str.equals("election") ? c89.c9.B : new c89.cc(str));
            }
            g7Var.M = p52.b2.CZ(list2, arrayList3);
            if (zB2) {
                g7Var.C.DB(true);
            }
            gf gfVar = g7Var.C;
            f88.f1 f1Var = (f88.f1) gfVar.BV.getValue();
            if (f1Var == null) {
                f1Var = new f88.f1(false, (String) null, (String) null, (String) null, (String) null, (n7) null, (Long) null, (String) null, false, false, (String) null, (String) null, (c84.c8) null, (vl) null, (String) null, (String) null, (p80.n) null, false, (l6) null, (String) null, (Long) null, (m3) null, 8388604);
            }
            gfVar.BV.setValue(g7Var.J(f1Var));
        }
        gf gfVar2 = g7Var.C;
        gfVar2.C2.setValue(Integer.valueOf(gfVar2.B6() + 1));
        if ((!zB || g7Var.F == null) && !g7Var.B.B8.B6() && !g7Var.D && g7Var.C.B.C9().isEmpty() && (g7Var.F == null || !g7Var.B.B8.B3())) {
            String str2 = ((k9) p52.b2.CC(arrayList2)).B.B;
            f88.dx dxVarC1 = g7Var.C.B.C1();
            String str3 = dxVarC1 != null ? dxVarC1.C : null;
            if (!(str3 != null ? p70.q.H(str2, str3) : false) || g7Var.C() != null) {
                g04.f fVar = g7Var.C.B;
                f88.f7 f7Var = fVar.G;
                f88.dx dxVarC2 = fVar.C1();
                List listC = dxVarC2 != null ? dxVarC2.C() : null;
                if (listC != null) {
                    list = listC;
                }
                ArrayList arrayListJ = f88.f8.J(f7Var, list);
                ListIterator listIterator = arrayListJ.listIterator(arrayListJ.size());
                while (true) {
                    iNextIndex = -1;
                    if (!listIterator.hasPrevious()) {
                        break;
                    }
                    k9 k9Var = (k9) listIterator.previous();
                    String str4 = k9Var.B.B;
                    String str5 = ((k9) p52.b2.C1(arrayList2)).B.C;
                    if ((str5 != null ? p70.q.H(str4, str5) : false) && k9Var.B.G) {
                        iNextIndex = listIterator.nextIndex();
                        break;
                    }
                }
                g7Var.L = arrayListJ;
                g7Var.H = iNextIndex >= 0;
                g7Var.C.C7.setValue(Boolean.valueOf(g7Var.F != null));
                f60.x xVar = g7Var.F;
                if (xVar == null) {
                    xVar = f60.x.CG;
                }
                g7Var.F = xVar;
                g7Var.D(p52.b2.CZ(p52.b2.DJ(arrayListJ, iNextIndex + 1), arrayList2));
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:161:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:164:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:181:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:210:0x0353  */
    /* JADX WARN: Code duplicated, block: B:222:0x0377  */
    /* JADX WARN: Code duplicated, block: B:225:0x0387  */
    /* JADX WARN: Code duplicated, block: B:229:0x0394  */
    /* JADX WARN: Code duplicated, block: B:230:0x0396  */
    /* JADX WARN: Code duplicated, block: B:232:0x039a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:233:0x039c  */
    /* JADX WARN: Code duplicated, block: B:235:0x039f  */
    /* JADX WARN: Code duplicated, block: B:238:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:241:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:243:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:244:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:246:0x03c6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:247:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:249:0x03cc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:251:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:253:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:254:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:256:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:259:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:260:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:264:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:267:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:270:0x0405  */
    /* JADX WARN: Code duplicated, block: B:271:0x0407  */
    /* JADX WARN: Code duplicated, block: B:285:0x0431  */
    /* JADX WARN: Code duplicated, block: B:287:0x043c  */
    /* JADX WARN: Code duplicated, block: B:289:0x0442  */
    /* JADX WARN: Code duplicated, block: B:291:0x0451  */
    /* JADX WARN: Code duplicated, block: B:294:0x045a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:295:0x045c  */
    /* JADX WARN: Code duplicated, block: B:297:0x0460  */
    /* JADX WARN: Code duplicated, block: B:300:0x0469  */
    /* JADX WARN: Code duplicated, block: B:302:0x0470  */
    /* JADX WARN: Code duplicated, block: B:305:0x047e  */
    /* JADX WARN: Code duplicated, block: B:307:0x048e  */
    /* JADX WARN: Code duplicated, block: B:310:0x04a2  */
    /* JADX WARN: Code duplicated, block: B:312:0x04ab  */
    /* JADX WARN: Code duplicated, block: B:315:0x04b5  */
    /* JADX WARN: Code duplicated, block: B:319:0x04c9  */
    /* JADX WARN: Code duplicated, block: B:321:0x04d0  */
    /* JADX WARN: Code duplicated, block: B:324:0x04d5  */
    /* JADX WARN: Code duplicated, block: B:328:0x04e1  */
    /* JADX WARN: Code duplicated, block: B:337:0x0510  */
    /* JADX WARN: Code duplicated, block: B:341:0x0522  */
    /* JADX WARN: Code duplicated, block: B:343:0x0525  */
    /* JADX WARN: Code duplicated, block: B:424:0x050a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:425:0x04c1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:426:0x04db A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:427:0x04db A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:429:0x04af A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:430:0x04af A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:233:0x039c, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:289:0x0442, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:319:0x04c9, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean CJ(bl blVar, int i, gm gmVar, Throwable th) {
        Map.Entry entryB4;
        tp tpVar;
        String str;
        b58.dv dvVar;
        k3 k3Var;
        f60.d6 d6Var;
        com.anthropic.claude.api.errors.b bVar;
        f60.d6 d6Var2;
        Collection collectionValues;
        Iterator it;
        tp tpVar2;
        f88.dx dxVarC1;
        p83.l lVar;
        k3 k3Var2;
        String str2;
        Map.Entry entryB5;
        String str3;
        k3 k3Var3;
        f88.dx dxVarC2;
        p83.l lVar2;
        k3 k3Var4;
        Map map;
        tp tpVar3;
        k7 k7VarF;
        String str4;
        Object objPrevious;
        boolean z;
        p83.l lVar3;
        k3 k3Var5;
        Object objPrevious2;
        k7 k7VarF2;
        k32.d5 d5Var;
        HashSet hashSet = gmVar.JZ;
        cj cjVar = (cj) gmVar.CF;
        gf gfVar = (gf) gmVar.CG;
        g04.f fVar = gfVar.B;
        byte b = 1;
        if (i == 26) {
            HashSet hashSet2 = gmVar.K5;
            Throwable th2 = cjVar.BX;
            dp dpVar = cjVar.Z;
            int iP = blVar.P();
            if (iP == 0) {
                gmVar.B9(null, false, false);
                return true;
            }
            if (iP == 1) {
                gk gkVarCM = CM(blVar);
                Integer numValueOf = blVar.B() ? Integer.valueOf(blVar.D()) : null;
                h9.cj cjVar2 = gfVar.K;
                if (numValueOf != null) {
                    g04.b8.B6(gfVar, numValueOf.intValue(), false, cjVar.K().B, null);
                }
                if (numValueOf != null) {
                    gfVar.H(new f60.gw(numValueOf.intValue(), false));
                } else {
                    g04.b8.H(gfVar);
                }
                Set setK = gfVar.K();
                g04.f fVar2 = gfVar.B;
                String str5 = gkVarCM.C;
                cjVar2.setValue(p52.bs.B5(setK, new k32.d5(str5)));
                if (gmVar.B7(gkVarCM) == null && !d98.fq.B4(gfVar.BL().B, str5)) {
                    Set setK2 = gfVar.K();
                    HashSet hashSet3 = new HashSet();
                    for (Object obj : setK2) {
                        k3 k3Var6 = (k3) d98.fq.H(gfVar.BL().B, ((k32.d5) obj).B);
                        String str6 = k3Var6 != null ? k3Var6.C : null;
                        if (!(str6 != null ? str6.equals(gkVarCM.B) : false)) {
                            hashSet3.add(obj);
                        }
                    }
                    cjVar2.setValue(hashSet3);
                }
                tp tpVar4 = (tp) d98.fq.H(fVar2.BC(), str5);
                if (tpVar4 != null) {
                    if (tpVar4.BV == 0) {
                        tpVar4 = null;
                    }
                    if (tpVar4 != null) {
                        hashSet2.remove(new k32.d5(str5));
                        gfVar.B3(fVar2.BC().BB(new k32.d5(str5), tp.B(tpVar4, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0, null, false, false, tpVar4.BV, 0, 0, null, null, null, false, null, null, null, null, null, null, -1103101953, 65531)));
                    }
                }
                gmVar.B9(gkVarCM, true, false);
                return true;
            }
            if (iP == 2) {
                gmVar.B9(CM(blVar), true, true);
                return true;
            }
            Map map2 = p52.bb.CF;
            if (iP == 3) {
                gk gkVarCM2 = CM(blVar);
                boolean zW = gmVar.W(gkVarCM2);
                gmVar.Z(gkVarCM2);
                if (zW) {
                    gmVar.B9(gkVarCM2, false, false);
                }
                if (zW && gfVar.J() == f60.dd.CF) {
                    f88.dx dxVarC3 = fVar.C1();
                    p83.l lVar4 = dxVarC3 != null ? dxVarC3.B : null;
                    if (lVar4 != null) {
                        map2 = lVar4;
                    }
                    if (map2.containsKey(new k32.d5(gkVarCM2.C))) {
                        dpVar.B();
                        gmVar.B();
                    }
                }
            } else if (iP != 4) {
                gk gkVarCM3 = CM(blVar);
                if (gmVar.W(gkVarCM3)) {
                    gmVar.B9(gkVarCM3, false, false);
                    return true;
                }
            } else {
                gk gkVarCM4 = CM(blVar);
                dl dlVarW = W(blVar, th2);
                boolean z8 = dlVarW.L;
                boolean zB = blVar.B();
                boolean zW2 = gmVar.W(gkVarCM4);
                f3 f3Var = cjVar.B8;
                String str7 = gkVarCM4.B;
                String str8 = gkVarCM4.C;
                gf gfVar2 = (gf) dpVar.CG;
                g04.f fVar3 = gfVar2.B;
                Iterator it2 = fVar3.BC().entrySet().iterator();
                Object obj2 = null;
                boolean z10 = false;
                while (true) {
                    if (!it2.hasNext()) {
                        if (!z10) {
                            break;
                        }
                        break;
                    }
                    Object next = it2.next();
                    Map.Entry entry = (Map.Entry) next;
                    k7 k7VarF3 = ((tp) entry.getValue()).F();
                    String str9 = k7VarF3 != null ? k7VarF3.JX : null;
                    if ((str9 != null ? str9.equals(str7) : false) && ((tp) entry.getValue()).BJ == null) {
                        obj2 = next;
                        if (!z10) {
                            z10 = true;
                        }
                    }
                    obj2 = null;
                    break;
                }
                Map.Entry entry2 = (Map.Entry) obj2;
                kq kqVar = kq.CH;
                if (entry2 != null) {
                    String str10 = ((k32.d5) entry2.getKey()).B;
                    tp tpVar5 = (tp) entry2.getValue();
                    f88.dx dxVarC4 = fVar3.C1();
                    if (dxVarC4 == null || (lVar3 = dxVarC4.B) == null || (k3Var5 = (k3) d98.fq.H(lVar3, str8)) == null) {
                        str4 = null;
                    } else {
                        String str11 = k3Var5.C;
                        if (!(str11 == null ? false : str11.equals(str7))) {
                            k3Var5 = null;
                        } else if (ss.B8(k3Var5.B, tpVar5.F)) {
                            k3Var5 = null;
                        }
                        if (k3Var5 != null) {
                            str4 = k3Var5.B;
                        } else {
                            str4 = null;
                        }
                    }
                    p83.j jVarC9 = fVar3.C9();
                    ListIterator listIterator = jVarC9.listIterator(((p52.b) jVarC9).B());
                    while (true) {
                        objPrevious = null;
                        if (!listIterator.hasPrevious()) {
                            break;
                        }
                        objPrevious = listIterator.previous();
                        f88.kw kwVar = (f88.kw) objPrevious;
                        if (kwVar instanceof kt) {
                            kt ktVar = (kt) kwVar;
                            if (p70.q.H(ktVar.CG.B, str10) && ktVar.KB.XP()) {
                                break;
                            }
                        }
                    }
                    kt ktVar2 = (kt) objPrevious;
                    if (str4 != null && !str4.equals(str10) && ktVar2 != null) {
                        z = ktVar2.K9;
                    }
                    if (z) {
                        f89.p.CR(gfVar2, kqVar, str10);
                    }
                    if (z || tpVar5.BV != 0) {
                        dpVar.T(str10, tpVar5, str4);
                    }
                }
                kt ktVarB7 = gmVar.B7(gkVarCM4);
                if (ktVarB7 == null) {
                    ktVarB7 = null;
                    if (zB) {
                        ktVarB7 = gmVar.B8(gkVarCM4);
                    }
                }
                if ((ktVarB7 != null ? ktVarB7.CF : null) == null || zB || z8 || !ss.B7(ktVarB7.CG.B, hashSet) || f3Var.CP.D) {
                    entryB4 = gmVar.B4(gkVarCM4);
                    if (entryB4 != null || (tpVar = (tp) entryB4.getValue()) == null || (k7VarF = tpVar.F()) == null || !k7VarF.K2) {
                        tpVar = null;
                    } else {
                        String str12 = gmVar.CP;
                        if (!(str12 != null ? str8.equals(str12) : false)) {
                            tpVar = null;
                        }
                    }
                    str = dlVarW.B;
                    dvVar = dlVarW.D;
                    if (str.equals("interrupted")) {
                        if (tpVar == null && !tpVar.D()) {
                            gmVar.Z(gkVarCM4);
                        } else if (ktVarB7 != null) {
                            k3Var3 = ktVarB7.CF;
                            if (zB || (k3Var3 == null && z8)) {
                                dxVarC2 = fVar.C1();
                                if (dxVarC2 != null) {
                                    lVar2 = dxVarC2.B;
                                } else {
                                    lVar2 = null;
                                }
                                if (lVar2 != null) {
                                    map2 = lVar2;
                                }
                                k3Var4 = ktVarB7.CG;
                                map = map2;
                                if (k3Var3 == null) {
                                    if (!z8 && !f3Var.BB()) {
                                        if (p70.q.H(dvVar != null ? (String) dvVar.CG : null, "StreamError") || map.containsKey(new k32.d5(str8))) {
                                        }
                                    }
                                    if (z8) {
                                        str3 = dlVarW.C;
                                        if (str3 == null) {
                                            str3 = "";
                                        }
                                        h4 h4VarBT = gfVar.BT();
                                        d6Var = com.anthropic.claude.conversation.bardhub.sends.b.DS(null, str3, h4VarBT != null ? h4VarBT.R : null, null);
                                    } else {
                                        d6Var = new f60.d6(dlVarW.F(), false);
                                    }
                                    bVar = gmVar.CL;
                                    d6Var2 = d6Var;
                                    if (bVar != null) {
                                        d6Var2 = new f60.d6(new f88.ct(bVar, false, 14), d6Var.CG);
                                    }
                                    if (!z8) {
                                        d6Var = d6Var2;
                                    }
                                    gfVar.L.setValue(d6Var);
                                    collectionValues = fVar.BC().values();
                                    if ((collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
                                        it = collectionValues.iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                tpVar2 = (tp) it.next();
                                                if (tpVar2.B instanceof tq) {
                                                    if (!p70.q.H(tpVar2.C, str8)) {
                                                        k7 k7VarF4 = tpVar2.F();
                                                        str2 = k7VarF4 != null ? k7VarF4.JX : null;
                                                        if (str2 != null ? str2.equals(str7) : false) {
                                                        }
                                                    }
                                                    dxVarC1 = fVar.C1();
                                                    if (dxVarC1 != null && (lVar = dxVarC1.B) != null && (k3Var2 = (k3) d98.fq.H(lVar, str8)) != null && !k3Var2.G) {
                                                        gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                        fVar.G.M(str8, new f84.cl((byte) 9));
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    entryB5 = gmVar.B4(gkVarCM4);
                                    if (entryB5 != null || !(((tp) entryB5.getValue()).B instanceof tq) || gmVar.B1(gkVarCM4)) {
                                        entryB5 = null;
                                    }
                                    if (entryB5 != null) {
                                        gmVar.B0(d6Var2, ((tp) entryB5.getValue()).C);
                                    }
                                } else if (z8 || !ss.B7(k3Var4.B, hashSet)) {
                                    if (!map.containsKey(new k32.d5(str7))) {
                                        if (f3Var.CP.D) {
                                            tpVar3 = (tp) d98.fq.H(fVar.BC(), k3Var4.B);
                                            if ((tpVar3 != null ? tpVar3.K : null) == null) {
                                            }
                                        }
                                    }
                                    if (z8) {
                                        str3 = dlVarW.C;
                                        if (str3 == null) {
                                            str3 = "";
                                        }
                                        h4 h4VarBT2 = gfVar.BT();
                                        d6Var = com.anthropic.claude.conversation.bardhub.sends.b.DS(null, str3, h4VarBT2 != null ? h4VarBT2.R : null, null);
                                    } else {
                                        d6Var = new f60.d6(dlVarW.F(), false);
                                    }
                                    bVar = gmVar.CL;
                                    d6Var2 = d6Var;
                                    if (bVar != null) {
                                        d6Var2 = new f60.d6(new f88.ct(bVar, false, 14), d6Var.CG);
                                    }
                                    if (!z8) {
                                        d6Var = d6Var2;
                                    }
                                    gfVar.L.setValue(d6Var);
                                    collectionValues = fVar.BC().values();
                                    if (collectionValues instanceof Collection) {
                                        it = collectionValues.iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                tpVar2 = (tp) it.next();
                                                if (tpVar2.B instanceof tq) {
                                                    if (!p70.q.H(tpVar2.C, str8)) {
                                                        k7 k7VarF5 = tpVar2.F();
                                                        if (k7VarF5 != null) {
                                                        }
                                                        if (str2 != null ? str2.equals(str7) : false) {
                                                        }
                                                    }
                                                    dxVarC1 = fVar.C1();
                                                    if (dxVarC1 != null) {
                                                        gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                        fVar.G.M(str8, new f84.cl((byte) 9));
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        it = collectionValues.iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                tpVar2 = (tp) it.next();
                                                if (tpVar2.B instanceof tq) {
                                                    if (!p70.q.H(tpVar2.C, str8)) {
                                                        k7 k7VarF6 = tpVar2.F();
                                                        if (k7VarF6 != null) {
                                                        }
                                                        if (str2 != null ? str2.equals(str7) : false) {
                                                        }
                                                    }
                                                    dxVarC1 = fVar.C1();
                                                    if (dxVarC1 != null) {
                                                        gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                        fVar.G.M(str8, new f84.cl((byte) 9));
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    entryB5 = gmVar.B4(gkVarCM4);
                                    if (entryB5 != null) {
                                        entryB5 = null;
                                    } else {
                                        entryB5 = null;
                                    }
                                    if (entryB5 != null) {
                                        gmVar.B0(d6Var2, ((tp) entryB5.getValue()).C);
                                    }
                                } else {
                                    if (!cjVar.M) {
                                        h4 h4VarBT3 = gfVar.BT();
                                        if (h4VarBT3 != null) {
                                            String str13 = h4VarBT3.L;
                                            if (!(str13 != null ? str13.equals(k3Var4.B) : false)) {
                                                String str14 = h4VarBT3.K;
                                                if (!(str14 != null ? str14.equals(str7) : false)) {
                                                    if (!map.containsKey(new k32.d5(str7))) {
                                                        if (f3Var.CP.D) {
                                                            tpVar3 = (tp) d98.fq.H(fVar.BC(), k3Var4.B);
                                                            if ((tpVar3 != null ? tpVar3.K : null) == null) {
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        } else if (!map.containsKey(new k32.d5(str7))) {
                                            if (f3Var.CP.D) {
                                                tpVar3 = (tp) d98.fq.H(fVar.BC(), k3Var4.B);
                                                if ((tpVar3 != null ? tpVar3.K : null) == null) {
                                                }
                                            }
                                        }
                                    }
                                    if (z8) {
                                        str3 = dlVarW.C;
                                        if (str3 == null) {
                                            str3 = "";
                                        }
                                        h4 h4VarBT4 = gfVar.BT();
                                        d6Var = com.anthropic.claude.conversation.bardhub.sends.b.DS(null, str3, h4VarBT4 != null ? h4VarBT4.R : null, null);
                                    } else {
                                        d6Var = new f60.d6(dlVarW.F(), false);
                                    }
                                    bVar = gmVar.CL;
                                    d6Var2 = d6Var;
                                    if (bVar != null) {
                                        d6Var2 = new f60.d6(new f88.ct(bVar, false, 14), d6Var.CG);
                                    }
                                    if (!z8) {
                                        d6Var = d6Var2;
                                    }
                                    gfVar.L.setValue(d6Var);
                                    collectionValues = fVar.BC().values();
                                    if (collectionValues instanceof Collection) {
                                        it = collectionValues.iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                tpVar2 = (tp) it.next();
                                                if (tpVar2.B instanceof tq) {
                                                    if (!p70.q.H(tpVar2.C, str8)) {
                                                        k7 k7VarF7 = tpVar2.F();
                                                        if (k7VarF7 != null) {
                                                        }
                                                        if (str2 != null ? str2.equals(str7) : false) {
                                                        }
                                                    }
                                                    dxVarC1 = fVar.C1();
                                                    if (dxVarC1 != null) {
                                                        gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                        fVar.G.M(str8, new f84.cl((byte) 9));
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        it = collectionValues.iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                tpVar2 = (tp) it.next();
                                                if (tpVar2.B instanceof tq) {
                                                    if (!p70.q.H(tpVar2.C, str8)) {
                                                        k7 k7VarF8 = tpVar2.F();
                                                        if (k7VarF8 != null) {
                                                        }
                                                        if (str2 != null ? str2.equals(str7) : false) {
                                                        }
                                                    }
                                                    dxVarC1 = fVar.C1();
                                                    if (dxVarC1 != null) {
                                                        gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                        fVar.G.M(str8, new f84.cl((byte) 9));
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    entryB5 = gmVar.B4(gkVarCM4);
                                    if (entryB5 != null) {
                                        entryB5 = null;
                                    } else {
                                        entryB5 = null;
                                    }
                                    if (entryB5 != null) {
                                        gmVar.B0(d6Var2, ((tp) entryB5.getValue()).C);
                                    }
                                }
                            }
                            gmVar.T(ktVarB7, dlVarW, null);
                        } else {
                            if (z8) {
                                str3 = dlVarW.C;
                                if (str3 == null) {
                                    str3 = "";
                                }
                                h4 h4VarBT5 = gfVar.BT();
                                d6Var = com.anthropic.claude.conversation.bardhub.sends.b.DS(null, str3, h4VarBT5 != null ? h4VarBT5.R : null, null);
                            } else {
                                d6Var = new f60.d6(dlVarW.F(), false);
                            }
                            bVar = gmVar.CL;
                            d6Var2 = d6Var;
                            if (bVar != null) {
                                d6Var2 = new f60.d6(new f88.ct(bVar, false, 14), d6Var.CG);
                            }
                            if (!z8) {
                                d6Var = d6Var2;
                            }
                            gfVar.L.setValue(d6Var);
                            collectionValues = fVar.BC().values();
                            if (collectionValues instanceof Collection) {
                                it = collectionValues.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        tpVar2 = (tp) it.next();
                                        if (tpVar2.B instanceof tq) {
                                            if (!p70.q.H(tpVar2.C, str8)) {
                                                k7 k7VarF9 = tpVar2.F();
                                                if (k7VarF9 != null) {
                                                }
                                                if (str2 != null ? str2.equals(str7) : false) {
                                                }
                                            }
                                            dxVarC1 = fVar.C1();
                                            if (dxVarC1 != null) {
                                                gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                fVar.G.M(str8, new f84.cl((byte) 9));
                                            }
                                        }
                                    }
                                }
                            } else {
                                it = collectionValues.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        tpVar2 = (tp) it.next();
                                        if (tpVar2.B instanceof tq) {
                                            if (!p70.q.H(tpVar2.C, str8)) {
                                                k7 k7VarF10 = tpVar2.F();
                                                if (k7VarF10 != null) {
                                                }
                                                if (str2 != null ? str2.equals(str7) : false) {
                                                }
                                            }
                                            dxVarC1 = fVar.C1();
                                            if (dxVarC1 != null) {
                                                gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                fVar.G.M(str8, new f84.cl((byte) 9));
                                            }
                                        }
                                    }
                                }
                            }
                            entryB5 = gmVar.B4(gkVarCM4);
                            if (entryB5 != null) {
                                entryB5 = null;
                            } else {
                                entryB5 = null;
                            }
                            if (entryB5 != null) {
                                gmVar.B0(d6Var2, ((tp) entryB5.getValue()).C);
                            }
                        }
                    } else if (!z8) {
                        if (ktVarB7 == null || zB) {
                            if (tpVar != null) {
                                if (p70.q.H(dvVar != null ? (String) dvVar.CG : null, "StreamError") || f3Var.BB()) {
                                }
                            }
                            if (ktVarB7 != null) {
                                k3Var3 = ktVarB7.CF;
                                if (zB) {
                                    dxVarC2 = fVar.C1();
                                    if (dxVarC2 != null) {
                                        lVar2 = dxVarC2.B;
                                    } else {
                                        lVar2 = null;
                                    }
                                    if (lVar2 != null) {
                                        map2 = lVar2;
                                    }
                                    k3Var4 = ktVarB7.CG;
                                    map = map2;
                                    if (k3Var3 == null) {
                                        if (!z8) {
                                            if (p70.q.H(dvVar != null ? (String) dvVar.CG : null, "StreamError")) {
                                            }
                                        }
                                        if (z8) {
                                            str3 = dlVarW.C;
                                            if (str3 == null) {
                                                str3 = "";
                                            }
                                            h4 h4VarBT6 = gfVar.BT();
                                            d6Var = com.anthropic.claude.conversation.bardhub.sends.b.DS(null, str3, h4VarBT6 != null ? h4VarBT6.R : null, null);
                                        } else {
                                            d6Var = new f60.d6(dlVarW.F(), false);
                                        }
                                        bVar = gmVar.CL;
                                        d6Var2 = d6Var;
                                        if (bVar != null) {
                                            d6Var2 = new f60.d6(new f88.ct(bVar, false, 14), d6Var.CG);
                                        }
                                        if (!z8) {
                                            d6Var = d6Var2;
                                        }
                                        gfVar.L.setValue(d6Var);
                                        collectionValues = fVar.BC().values();
                                        if (collectionValues instanceof Collection) {
                                            it = collectionValues.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    tpVar2 = (tp) it.next();
                                                    if (tpVar2.B instanceof tq) {
                                                        if (!p70.q.H(tpVar2.C, str8)) {
                                                            k7 k7VarF11 = tpVar2.F();
                                                            if (k7VarF11 != null) {
                                                            }
                                                            if (str2 != null ? str2.equals(str7) : false) {
                                                            }
                                                        }
                                                        dxVarC1 = fVar.C1();
                                                        if (dxVarC1 != null) {
                                                            gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                            fVar.G.M(str8, new f84.cl((byte) 9));
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            it = collectionValues.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    tpVar2 = (tp) it.next();
                                                    if (tpVar2.B instanceof tq) {
                                                        if (!p70.q.H(tpVar2.C, str8)) {
                                                            k7 k7VarF12 = tpVar2.F();
                                                            if (k7VarF12 != null) {
                                                            }
                                                            if (str2 != null ? str2.equals(str7) : false) {
                                                            }
                                                        }
                                                        dxVarC1 = fVar.C1();
                                                        if (dxVarC1 != null) {
                                                            gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                            fVar.G.M(str8, new f84.cl((byte) 9));
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        entryB5 = gmVar.B4(gkVarCM4);
                                        if (entryB5 != null) {
                                            entryB5 = null;
                                        } else {
                                            entryB5 = null;
                                        }
                                        if (entryB5 != null) {
                                            gmVar.B0(d6Var2, ((tp) entryB5.getValue()).C);
                                        }
                                    } else if (z8) {
                                        if (!map.containsKey(new k32.d5(str7))) {
                                            if (f3Var.CP.D) {
                                                tpVar3 = (tp) d98.fq.H(fVar.BC(), k3Var4.B);
                                                if ((tpVar3 != null ? tpVar3.K : null) == null) {
                                                }
                                            }
                                            gmVar.T(ktVarB7, dlVarW, null);
                                        }
                                        if (z8) {
                                            str3 = dlVarW.C;
                                            if (str3 == null) {
                                                str3 = "";
                                            }
                                            h4 h4VarBT7 = gfVar.BT();
                                            d6Var = com.anthropic.claude.conversation.bardhub.sends.b.DS(null, str3, h4VarBT7 != null ? h4VarBT7.R : null, null);
                                        } else {
                                            d6Var = new f60.d6(dlVarW.F(), false);
                                        }
                                        bVar = gmVar.CL;
                                        d6Var2 = d6Var;
                                        if (bVar != null) {
                                            d6Var2 = new f60.d6(new f88.ct(bVar, false, 14), d6Var.CG);
                                        }
                                        if (!z8) {
                                            d6Var = d6Var2;
                                        }
                                        gfVar.L.setValue(d6Var);
                                        collectionValues = fVar.BC().values();
                                        if (collectionValues instanceof Collection) {
                                            it = collectionValues.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    tpVar2 = (tp) it.next();
                                                    if (tpVar2.B instanceof tq) {
                                                        if (!p70.q.H(tpVar2.C, str8)) {
                                                            k7 k7VarF13 = tpVar2.F();
                                                            if (k7VarF13 != null) {
                                                            }
                                                            if (str2 != null ? str2.equals(str7) : false) {
                                                            }
                                                        }
                                                        dxVarC1 = fVar.C1();
                                                        if (dxVarC1 != null) {
                                                            gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                            fVar.G.M(str8, new f84.cl((byte) 9));
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            it = collectionValues.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    tpVar2 = (tp) it.next();
                                                    if (tpVar2.B instanceof tq) {
                                                        if (!p70.q.H(tpVar2.C, str8)) {
                                                            k7 k7VarF14 = tpVar2.F();
                                                            if (k7VarF14 != null) {
                                                            }
                                                            if (str2 != null ? str2.equals(str7) : false) {
                                                            }
                                                        }
                                                        dxVarC1 = fVar.C1();
                                                        if (dxVarC1 != null) {
                                                            gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                            fVar.G.M(str8, new f84.cl((byte) 9));
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        entryB5 = gmVar.B4(gkVarCM4);
                                        if (entryB5 != null) {
                                            entryB5 = null;
                                        } else {
                                            entryB5 = null;
                                        }
                                        if (entryB5 != null) {
                                            gmVar.B0(d6Var2, ((tp) entryB5.getValue()).C);
                                        }
                                    } else {
                                        if (!map.containsKey(new k32.d5(str7))) {
                                            if (f3Var.CP.D) {
                                                tpVar3 = (tp) d98.fq.H(fVar.BC(), k3Var4.B);
                                                if ((tpVar3 != null ? tpVar3.K : null) == null) {
                                                }
                                            }
                                            gmVar.T(ktVarB7, dlVarW, null);
                                        }
                                        if (z8) {
                                            str3 = dlVarW.C;
                                            if (str3 == null) {
                                                str3 = "";
                                            }
                                            h4 h4VarBT8 = gfVar.BT();
                                            d6Var = com.anthropic.claude.conversation.bardhub.sends.b.DS(null, str3, h4VarBT8 != null ? h4VarBT8.R : null, null);
                                        } else {
                                            d6Var = new f60.d6(dlVarW.F(), false);
                                        }
                                        bVar = gmVar.CL;
                                        d6Var2 = d6Var;
                                        if (bVar != null) {
                                            d6Var2 = new f60.d6(new f88.ct(bVar, false, 14), d6Var.CG);
                                        }
                                        if (!z8) {
                                            d6Var = d6Var2;
                                        }
                                        gfVar.L.setValue(d6Var);
                                        collectionValues = fVar.BC().values();
                                        if (collectionValues instanceof Collection) {
                                            it = collectionValues.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    tpVar2 = (tp) it.next();
                                                    if (tpVar2.B instanceof tq) {
                                                        if (!p70.q.H(tpVar2.C, str8)) {
                                                            k7 k7VarF15 = tpVar2.F();
                                                            if (k7VarF15 != null) {
                                                            }
                                                            if (str2 != null ? str2.equals(str7) : false) {
                                                            }
                                                        }
                                                        dxVarC1 = fVar.C1();
                                                        if (dxVarC1 != null) {
                                                            gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                            fVar.G.M(str8, new f84.cl((byte) 9));
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            it = collectionValues.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    tpVar2 = (tp) it.next();
                                                    if (tpVar2.B instanceof tq) {
                                                        if (!p70.q.H(tpVar2.C, str8)) {
                                                            k7 k7VarF16 = tpVar2.F();
                                                            if (k7VarF16 != null) {
                                                            }
                                                            if (str2 != null ? str2.equals(str7) : false) {
                                                            }
                                                        }
                                                        dxVarC1 = fVar.C1();
                                                        if (dxVarC1 != null) {
                                                            gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                            fVar.G.M(str8, new f84.cl((byte) 9));
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        entryB5 = gmVar.B4(gkVarCM4);
                                        if (entryB5 != null) {
                                            entryB5 = null;
                                        } else {
                                            entryB5 = null;
                                        }
                                        if (entryB5 != null) {
                                            gmVar.B0(d6Var2, ((tp) entryB5.getValue()).C);
                                        }
                                    }
                                } else {
                                    dxVarC2 = fVar.C1();
                                    if (dxVarC2 != null) {
                                        lVar2 = dxVarC2.B;
                                    } else {
                                        lVar2 = null;
                                    }
                                    if (lVar2 != null) {
                                        map2 = lVar2;
                                    }
                                    k3Var4 = ktVarB7.CG;
                                    map = map2;
                                    if (k3Var3 == null) {
                                        if (!z8) {
                                            if (p70.q.H(dvVar != null ? (String) dvVar.CG : null, "StreamError")) {
                                            }
                                        }
                                        if (z8) {
                                            str3 = dlVarW.C;
                                            if (str3 == null) {
                                                str3 = "";
                                            }
                                            h4 h4VarBT9 = gfVar.BT();
                                            d6Var = com.anthropic.claude.conversation.bardhub.sends.b.DS(null, str3, h4VarBT9 != null ? h4VarBT9.R : null, null);
                                        } else {
                                            d6Var = new f60.d6(dlVarW.F(), false);
                                        }
                                        bVar = gmVar.CL;
                                        d6Var2 = d6Var;
                                        if (bVar != null) {
                                            d6Var2 = new f60.d6(new f88.ct(bVar, false, 14), d6Var.CG);
                                        }
                                        if (!z8) {
                                            d6Var = d6Var2;
                                        }
                                        gfVar.L.setValue(d6Var);
                                        collectionValues = fVar.BC().values();
                                        if (collectionValues instanceof Collection) {
                                            it = collectionValues.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    tpVar2 = (tp) it.next();
                                                    if (tpVar2.B instanceof tq) {
                                                        if (!p70.q.H(tpVar2.C, str8)) {
                                                            k7 k7VarF17 = tpVar2.F();
                                                            if (k7VarF17 != null) {
                                                            }
                                                            if (str2 != null ? str2.equals(str7) : false) {
                                                            }
                                                        }
                                                        dxVarC1 = fVar.C1();
                                                        if (dxVarC1 != null) {
                                                            gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                            fVar.G.M(str8, new f84.cl((byte) 9));
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            it = collectionValues.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    tpVar2 = (tp) it.next();
                                                    if (tpVar2.B instanceof tq) {
                                                        if (!p70.q.H(tpVar2.C, str8)) {
                                                            k7 k7VarF18 = tpVar2.F();
                                                            if (k7VarF18 != null) {
                                                            }
                                                            if (str2 != null ? str2.equals(str7) : false) {
                                                            }
                                                        }
                                                        dxVarC1 = fVar.C1();
                                                        if (dxVarC1 != null) {
                                                            gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                            fVar.G.M(str8, new f84.cl((byte) 9));
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        entryB5 = gmVar.B4(gkVarCM4);
                                        if (entryB5 != null) {
                                            entryB5 = null;
                                        } else {
                                            entryB5 = null;
                                        }
                                        if (entryB5 != null) {
                                            gmVar.B0(d6Var2, ((tp) entryB5.getValue()).C);
                                        }
                                    } else if (z8) {
                                        if (!map.containsKey(new k32.d5(str7))) {
                                            if (f3Var.CP.D) {
                                                tpVar3 = (tp) d98.fq.H(fVar.BC(), k3Var4.B);
                                                if ((tpVar3 != null ? tpVar3.K : null) == null) {
                                                }
                                            }
                                            gmVar.T(ktVarB7, dlVarW, null);
                                        }
                                        if (z8) {
                                            str3 = dlVarW.C;
                                            if (str3 == null) {
                                                str3 = "";
                                            }
                                            h4 h4VarBT10 = gfVar.BT();
                                            d6Var = com.anthropic.claude.conversation.bardhub.sends.b.DS(null, str3, h4VarBT10 != null ? h4VarBT10.R : null, null);
                                        } else {
                                            d6Var = new f60.d6(dlVarW.F(), false);
                                        }
                                        bVar = gmVar.CL;
                                        d6Var2 = d6Var;
                                        if (bVar != null) {
                                            d6Var2 = new f60.d6(new f88.ct(bVar, false, 14), d6Var.CG);
                                        }
                                        if (!z8) {
                                            d6Var = d6Var2;
                                        }
                                        gfVar.L.setValue(d6Var);
                                        collectionValues = fVar.BC().values();
                                        if (collectionValues instanceof Collection) {
                                            it = collectionValues.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    tpVar2 = (tp) it.next();
                                                    if (tpVar2.B instanceof tq) {
                                                        if (!p70.q.H(tpVar2.C, str8)) {
                                                            k7 k7VarF19 = tpVar2.F();
                                                            if (k7VarF19 != null) {
                                                            }
                                                            if (str2 != null ? str2.equals(str7) : false) {
                                                            }
                                                        }
                                                        dxVarC1 = fVar.C1();
                                                        if (dxVarC1 != null) {
                                                            gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                            fVar.G.M(str8, new f84.cl((byte) 9));
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            it = collectionValues.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    tpVar2 = (tp) it.next();
                                                    if (tpVar2.B instanceof tq) {
                                                        if (!p70.q.H(tpVar2.C, str8)) {
                                                            k7 k7VarF110 = tpVar2.F();
                                                            if (k7VarF110 != null) {
                                                            }
                                                            if (str2 != null ? str2.equals(str7) : false) {
                                                            }
                                                        }
                                                        dxVarC1 = fVar.C1();
                                                        if (dxVarC1 != null) {
                                                            gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                            fVar.G.M(str8, new f84.cl((byte) 9));
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        entryB5 = gmVar.B4(gkVarCM4);
                                        if (entryB5 != null) {
                                            entryB5 = null;
                                        } else {
                                            entryB5 = null;
                                        }
                                        if (entryB5 != null) {
                                            gmVar.B0(d6Var2, ((tp) entryB5.getValue()).C);
                                        }
                                    } else {
                                        if (!map.containsKey(new k32.d5(str7))) {
                                            if (f3Var.CP.D) {
                                                tpVar3 = (tp) d98.fq.H(fVar.BC(), k3Var4.B);
                                                if ((tpVar3 != null ? tpVar3.K : null) == null) {
                                                }
                                            }
                                            gmVar.T(ktVarB7, dlVarW, null);
                                        }
                                        if (z8) {
                                            str3 = dlVarW.C;
                                            if (str3 == null) {
                                                str3 = "";
                                            }
                                            h4 h4VarBT11 = gfVar.BT();
                                            d6Var = com.anthropic.claude.conversation.bardhub.sends.b.DS(null, str3, h4VarBT11 != null ? h4VarBT11.R : null, null);
                                        } else {
                                            d6Var = new f60.d6(dlVarW.F(), false);
                                        }
                                        bVar = gmVar.CL;
                                        d6Var2 = d6Var;
                                        if (bVar != null) {
                                            d6Var2 = new f60.d6(new f88.ct(bVar, false, 14), d6Var.CG);
                                        }
                                        if (!z8) {
                                            d6Var = d6Var2;
                                        }
                                        gfVar.L.setValue(d6Var);
                                        collectionValues = fVar.BC().values();
                                        if (collectionValues instanceof Collection) {
                                            it = collectionValues.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    tpVar2 = (tp) it.next();
                                                    if (tpVar2.B instanceof tq) {
                                                        if (!p70.q.H(tpVar2.C, str8)) {
                                                            k7 k7VarF111 = tpVar2.F();
                                                            if (k7VarF111 != null) {
                                                            }
                                                            if (str2 != null ? str2.equals(str7) : false) {
                                                            }
                                                        }
                                                        dxVarC1 = fVar.C1();
                                                        if (dxVarC1 != null) {
                                                            gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                            fVar.G.M(str8, new f84.cl((byte) 9));
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            it = collectionValues.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    tpVar2 = (tp) it.next();
                                                    if (tpVar2.B instanceof tq) {
                                                        if (!p70.q.H(tpVar2.C, str8)) {
                                                            k7 k7VarF112 = tpVar2.F();
                                                            if (k7VarF112 != null) {
                                                            }
                                                            if (str2 != null ? str2.equals(str7) : false) {
                                                            }
                                                        }
                                                        dxVarC1 = fVar.C1();
                                                        if (dxVarC1 != null) {
                                                            gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                            fVar.G.M(str8, new f84.cl((byte) 9));
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        entryB5 = gmVar.B4(gkVarCM4);
                                        if (entryB5 != null) {
                                            entryB5 = null;
                                        } else {
                                            entryB5 = null;
                                        }
                                        if (entryB5 != null) {
                                            gmVar.B0(d6Var2, ((tp) entryB5.getValue()).C);
                                        }
                                    }
                                }
                            } else {
                                if (z8) {
                                    str3 = dlVarW.C;
                                    if (str3 == null) {
                                        str3 = "";
                                    }
                                    h4 h4VarBT12 = gfVar.BT();
                                    d6Var = com.anthropic.claude.conversation.bardhub.sends.b.DS(null, str3, h4VarBT12 != null ? h4VarBT12.R : null, null);
                                } else {
                                    d6Var = new f60.d6(dlVarW.F(), false);
                                }
                                bVar = gmVar.CL;
                                d6Var2 = d6Var;
                                if (bVar != null) {
                                    d6Var2 = new f60.d6(new f88.ct(bVar, false, 14), d6Var.CG);
                                }
                                if (!z8) {
                                    d6Var = d6Var2;
                                }
                                gfVar.L.setValue(d6Var);
                                collectionValues = fVar.BC().values();
                                if (collectionValues instanceof Collection) {
                                    it = collectionValues.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            tpVar2 = (tp) it.next();
                                            if (tpVar2.B instanceof tq) {
                                                if (!p70.q.H(tpVar2.C, str8)) {
                                                    k7 k7VarF113 = tpVar2.F();
                                                    if (k7VarF113 != null) {
                                                    }
                                                    if (str2 != null ? str2.equals(str7) : false) {
                                                    }
                                                }
                                                dxVarC1 = fVar.C1();
                                                if (dxVarC1 != null) {
                                                    gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                    fVar.G.M(str8, new f84.cl((byte) 9));
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    it = collectionValues.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            tpVar2 = (tp) it.next();
                                            if (tpVar2.B instanceof tq) {
                                                if (!p70.q.H(tpVar2.C, str8)) {
                                                    k7 k7VarF114 = tpVar2.F();
                                                    if (k7VarF114 != null) {
                                                    }
                                                    if (str2 != null ? str2.equals(str7) : false) {
                                                    }
                                                }
                                                dxVarC1 = fVar.C1();
                                                if (dxVarC1 != null) {
                                                    gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                    fVar.G.M(str8, new f84.cl((byte) 9));
                                                }
                                            }
                                        }
                                    }
                                }
                                entryB5 = gmVar.B4(gkVarCM4);
                                if (entryB5 != null) {
                                    entryB5 = null;
                                } else {
                                    entryB5 = null;
                                }
                                if (entryB5 != null) {
                                    gmVar.B0(d6Var2, ((tp) entryB5.getValue()).C);
                                }
                            }
                        }
                        if (ktVarB7 != null) {
                            k3Var = ktVarB7.CG;
                            if (tpVar != null) {
                                ss.B0(k3Var.B, hashSet2);
                            } else {
                                f89.p.CR(gfVar, kqVar, k3Var.B);
                            }
                        }
                        gmVar.CN = true;
                    } else if (ktVarB7 != null) {
                        k3Var3 = ktVarB7.CF;
                        if (zB) {
                            dxVarC2 = fVar.C1();
                            if (dxVarC2 != null) {
                                lVar2 = dxVarC2.B;
                            } else {
                                lVar2 = null;
                            }
                            if (lVar2 != null) {
                                map2 = lVar2;
                            }
                            k3Var4 = ktVarB7.CG;
                            map = map2;
                            if (k3Var3 == null) {
                                if (!z8) {
                                    if (p70.q.H(dvVar != null ? (String) dvVar.CG : null, "StreamError")) {
                                    }
                                }
                                if (z8) {
                                    str3 = dlVarW.C;
                                    if (str3 == null) {
                                        str3 = "";
                                    }
                                    h4 h4VarBT13 = gfVar.BT();
                                    d6Var = com.anthropic.claude.conversation.bardhub.sends.b.DS(null, str3, h4VarBT13 != null ? h4VarBT13.R : null, null);
                                } else {
                                    d6Var = new f60.d6(dlVarW.F(), false);
                                }
                                bVar = gmVar.CL;
                                d6Var2 = d6Var;
                                if (bVar != null) {
                                    d6Var2 = new f60.d6(new f88.ct(bVar, false, 14), d6Var.CG);
                                }
                                if (!z8) {
                                    d6Var = d6Var2;
                                }
                                gfVar.L.setValue(d6Var);
                                collectionValues = fVar.BC().values();
                                if (collectionValues instanceof Collection) {
                                    it = collectionValues.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            tpVar2 = (tp) it.next();
                                            if (tpVar2.B instanceof tq) {
                                                if (!p70.q.H(tpVar2.C, str8)) {
                                                    k7 k7VarF115 = tpVar2.F();
                                                    if (k7VarF115 != null) {
                                                    }
                                                    if (str2 != null ? str2.equals(str7) : false) {
                                                    }
                                                }
                                                dxVarC1 = fVar.C1();
                                                if (dxVarC1 != null) {
                                                    gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                    fVar.G.M(str8, new f84.cl((byte) 9));
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    it = collectionValues.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            tpVar2 = (tp) it.next();
                                            if (tpVar2.B instanceof tq) {
                                                if (!p70.q.H(tpVar2.C, str8)) {
                                                    k7 k7VarF116 = tpVar2.F();
                                                    if (k7VarF116 != null) {
                                                    }
                                                    if (str2 != null ? str2.equals(str7) : false) {
                                                    }
                                                }
                                                dxVarC1 = fVar.C1();
                                                if (dxVarC1 != null) {
                                                    gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                    fVar.G.M(str8, new f84.cl((byte) 9));
                                                }
                                            }
                                        }
                                    }
                                }
                                entryB5 = gmVar.B4(gkVarCM4);
                                if (entryB5 != null) {
                                    entryB5 = null;
                                } else {
                                    entryB5 = null;
                                }
                                if (entryB5 != null) {
                                    gmVar.B0(d6Var2, ((tp) entryB5.getValue()).C);
                                }
                            } else if (z8) {
                                if (!map.containsKey(new k32.d5(str7))) {
                                    if (f3Var.CP.D) {
                                        tpVar3 = (tp) d98.fq.H(fVar.BC(), k3Var4.B);
                                        if ((tpVar3 != null ? tpVar3.K : null) == null) {
                                        }
                                    }
                                    gmVar.T(ktVarB7, dlVarW, null);
                                }
                                if (z8) {
                                    str3 = dlVarW.C;
                                    if (str3 == null) {
                                        str3 = "";
                                    }
                                    h4 h4VarBT14 = gfVar.BT();
                                    d6Var = com.anthropic.claude.conversation.bardhub.sends.b.DS(null, str3, h4VarBT14 != null ? h4VarBT14.R : null, null);
                                } else {
                                    d6Var = new f60.d6(dlVarW.F(), false);
                                }
                                bVar = gmVar.CL;
                                d6Var2 = d6Var;
                                if (bVar != null) {
                                    d6Var2 = new f60.d6(new f88.ct(bVar, false, 14), d6Var.CG);
                                }
                                if (!z8) {
                                    d6Var = d6Var2;
                                }
                                gfVar.L.setValue(d6Var);
                                collectionValues = fVar.BC().values();
                                if (collectionValues instanceof Collection) {
                                    it = collectionValues.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            tpVar2 = (tp) it.next();
                                            if (tpVar2.B instanceof tq) {
                                                if (!p70.q.H(tpVar2.C, str8)) {
                                                    k7 k7VarF117 = tpVar2.F();
                                                    if (k7VarF117 != null) {
                                                    }
                                                    if (str2 != null ? str2.equals(str7) : false) {
                                                    }
                                                }
                                                dxVarC1 = fVar.C1();
                                                if (dxVarC1 != null) {
                                                    gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                    fVar.G.M(str8, new f84.cl((byte) 9));
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    it = collectionValues.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            tpVar2 = (tp) it.next();
                                            if (tpVar2.B instanceof tq) {
                                                if (!p70.q.H(tpVar2.C, str8)) {
                                                    k7 k7VarF118 = tpVar2.F();
                                                    if (k7VarF118 != null) {
                                                    }
                                                    if (str2 != null ? str2.equals(str7) : false) {
                                                    }
                                                }
                                                dxVarC1 = fVar.C1();
                                                if (dxVarC1 != null) {
                                                    gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                    fVar.G.M(str8, new f84.cl((byte) 9));
                                                }
                                            }
                                        }
                                    }
                                }
                                entryB5 = gmVar.B4(gkVarCM4);
                                if (entryB5 != null) {
                                    entryB5 = null;
                                } else {
                                    entryB5 = null;
                                }
                                if (entryB5 != null) {
                                    gmVar.B0(d6Var2, ((tp) entryB5.getValue()).C);
                                }
                            } else {
                                if (!map.containsKey(new k32.d5(str7))) {
                                    if (f3Var.CP.D) {
                                        tpVar3 = (tp) d98.fq.H(fVar.BC(), k3Var4.B);
                                        if ((tpVar3 != null ? tpVar3.K : null) == null) {
                                        }
                                    }
                                    gmVar.T(ktVarB7, dlVarW, null);
                                }
                                if (z8) {
                                    str3 = dlVarW.C;
                                    if (str3 == null) {
                                        str3 = "";
                                    }
                                    h4 h4VarBT15 = gfVar.BT();
                                    d6Var = com.anthropic.claude.conversation.bardhub.sends.b.DS(null, str3, h4VarBT15 != null ? h4VarBT15.R : null, null);
                                } else {
                                    d6Var = new f60.d6(dlVarW.F(), false);
                                }
                                bVar = gmVar.CL;
                                d6Var2 = d6Var;
                                if (bVar != null) {
                                    d6Var2 = new f60.d6(new f88.ct(bVar, false, 14), d6Var.CG);
                                }
                                if (!z8) {
                                    d6Var = d6Var2;
                                }
                                gfVar.L.setValue(d6Var);
                                collectionValues = fVar.BC().values();
                                if (collectionValues instanceof Collection) {
                                    it = collectionValues.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            tpVar2 = (tp) it.next();
                                            if (tpVar2.B instanceof tq) {
                                                if (!p70.q.H(tpVar2.C, str8)) {
                                                    k7 k7VarF119 = tpVar2.F();
                                                    if (k7VarF119 != null) {
                                                    }
                                                    if (str2 != null ? str2.equals(str7) : false) {
                                                    }
                                                }
                                                dxVarC1 = fVar.C1();
                                                if (dxVarC1 != null) {
                                                    gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                    fVar.G.M(str8, new f84.cl((byte) 9));
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    it = collectionValues.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            tpVar2 = (tp) it.next();
                                            if (tpVar2.B instanceof tq) {
                                                if (!p70.q.H(tpVar2.C, str8)) {
                                                    k7 k7VarF1110 = tpVar2.F();
                                                    if (k7VarF1110 != null) {
                                                    }
                                                    if (str2 != null ? str2.equals(str7) : false) {
                                                    }
                                                }
                                                dxVarC1 = fVar.C1();
                                                if (dxVarC1 != null) {
                                                    gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                    fVar.G.M(str8, new f84.cl((byte) 9));
                                                }
                                            }
                                        }
                                    }
                                }
                                entryB5 = gmVar.B4(gkVarCM4);
                                if (entryB5 != null) {
                                    entryB5 = null;
                                } else {
                                    entryB5 = null;
                                }
                                if (entryB5 != null) {
                                    gmVar.B0(d6Var2, ((tp) entryB5.getValue()).C);
                                }
                            }
                        } else {
                            dxVarC2 = fVar.C1();
                            if (dxVarC2 != null) {
                                lVar2 = dxVarC2.B;
                            } else {
                                lVar2 = null;
                            }
                            if (lVar2 != null) {
                                map2 = lVar2;
                            }
                            k3Var4 = ktVarB7.CG;
                            map = map2;
                            if (k3Var3 == null) {
                                if (!z8) {
                                    if (p70.q.H(dvVar != null ? (String) dvVar.CG : null, "StreamError")) {
                                    }
                                }
                                if (z8) {
                                    str3 = dlVarW.C;
                                    if (str3 == null) {
                                        str3 = "";
                                    }
                                    h4 h4VarBT16 = gfVar.BT();
                                    d6Var = com.anthropic.claude.conversation.bardhub.sends.b.DS(null, str3, h4VarBT16 != null ? h4VarBT16.R : null, null);
                                } else {
                                    d6Var = new f60.d6(dlVarW.F(), false);
                                }
                                bVar = gmVar.CL;
                                d6Var2 = d6Var;
                                if (bVar != null) {
                                    d6Var2 = new f60.d6(new f88.ct(bVar, false, 14), d6Var.CG);
                                }
                                if (!z8) {
                                    d6Var = d6Var2;
                                }
                                gfVar.L.setValue(d6Var);
                                collectionValues = fVar.BC().values();
                                if (collectionValues instanceof Collection) {
                                    it = collectionValues.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            tpVar2 = (tp) it.next();
                                            if (tpVar2.B instanceof tq) {
                                                if (!p70.q.H(tpVar2.C, str8)) {
                                                    k7 k7VarF1111 = tpVar2.F();
                                                    if (k7VarF1111 != null) {
                                                    }
                                                    if (str2 != null ? str2.equals(str7) : false) {
                                                    }
                                                }
                                                dxVarC1 = fVar.C1();
                                                if (dxVarC1 != null) {
                                                    gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                    fVar.G.M(str8, new f84.cl((byte) 9));
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    it = collectionValues.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            tpVar2 = (tp) it.next();
                                            if (tpVar2.B instanceof tq) {
                                                if (!p70.q.H(tpVar2.C, str8)) {
                                                    k7 k7VarF1112 = tpVar2.F();
                                                    if (k7VarF1112 != null) {
                                                    }
                                                    if (str2 != null ? str2.equals(str7) : false) {
                                                    }
                                                }
                                                dxVarC1 = fVar.C1();
                                                if (dxVarC1 != null) {
                                                    gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                    fVar.G.M(str8, new f84.cl((byte) 9));
                                                }
                                            }
                                        }
                                    }
                                }
                                entryB5 = gmVar.B4(gkVarCM4);
                                if (entryB5 != null) {
                                    entryB5 = null;
                                } else {
                                    entryB5 = null;
                                }
                                if (entryB5 != null) {
                                    gmVar.B0(d6Var2, ((tp) entryB5.getValue()).C);
                                }
                            } else if (z8) {
                                if (!map.containsKey(new k32.d5(str7))) {
                                    if (f3Var.CP.D) {
                                        tpVar3 = (tp) d98.fq.H(fVar.BC(), k3Var4.B);
                                        if ((tpVar3 != null ? tpVar3.K : null) == null) {
                                        }
                                    }
                                    gmVar.T(ktVarB7, dlVarW, null);
                                }
                                if (z8) {
                                    str3 = dlVarW.C;
                                    if (str3 == null) {
                                        str3 = "";
                                    }
                                    h4 h4VarBT17 = gfVar.BT();
                                    d6Var = com.anthropic.claude.conversation.bardhub.sends.b.DS(null, str3, h4VarBT17 != null ? h4VarBT17.R : null, null);
                                } else {
                                    d6Var = new f60.d6(dlVarW.F(), false);
                                }
                                bVar = gmVar.CL;
                                d6Var2 = d6Var;
                                if (bVar != null) {
                                    d6Var2 = new f60.d6(new f88.ct(bVar, false, 14), d6Var.CG);
                                }
                                if (!z8) {
                                    d6Var = d6Var2;
                                }
                                gfVar.L.setValue(d6Var);
                                collectionValues = fVar.BC().values();
                                if (collectionValues instanceof Collection) {
                                    it = collectionValues.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            tpVar2 = (tp) it.next();
                                            if (tpVar2.B instanceof tq) {
                                                if (!p70.q.H(tpVar2.C, str8)) {
                                                    k7 k7VarF1113 = tpVar2.F();
                                                    if (k7VarF1113 != null) {
                                                    }
                                                    if (str2 != null ? str2.equals(str7) : false) {
                                                    }
                                                }
                                                dxVarC1 = fVar.C1();
                                                if (dxVarC1 != null) {
                                                    gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                    fVar.G.M(str8, new f84.cl((byte) 9));
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    it = collectionValues.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            tpVar2 = (tp) it.next();
                                            if (tpVar2.B instanceof tq) {
                                                if (!p70.q.H(tpVar2.C, str8)) {
                                                    k7 k7VarF1114 = tpVar2.F();
                                                    if (k7VarF1114 != null) {
                                                    }
                                                    if (str2 != null ? str2.equals(str7) : false) {
                                                    }
                                                }
                                                dxVarC1 = fVar.C1();
                                                if (dxVarC1 != null) {
                                                    gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                    fVar.G.M(str8, new f84.cl((byte) 9));
                                                }
                                            }
                                        }
                                    }
                                }
                                entryB5 = gmVar.B4(gkVarCM4);
                                if (entryB5 != null) {
                                    entryB5 = null;
                                } else {
                                    entryB5 = null;
                                }
                                if (entryB5 != null) {
                                    gmVar.B0(d6Var2, ((tp) entryB5.getValue()).C);
                                }
                            } else {
                                if (!map.containsKey(new k32.d5(str7))) {
                                    if (f3Var.CP.D) {
                                        tpVar3 = (tp) d98.fq.H(fVar.BC(), k3Var4.B);
                                        if ((tpVar3 != null ? tpVar3.K : null) == null) {
                                        }
                                    }
                                    gmVar.T(ktVarB7, dlVarW, null);
                                }
                                if (z8) {
                                    str3 = dlVarW.C;
                                    if (str3 == null) {
                                        str3 = "";
                                    }
                                    h4 h4VarBT18 = gfVar.BT();
                                    d6Var = com.anthropic.claude.conversation.bardhub.sends.b.DS(null, str3, h4VarBT18 != null ? h4VarBT18.R : null, null);
                                } else {
                                    d6Var = new f60.d6(dlVarW.F(), false);
                                }
                                bVar = gmVar.CL;
                                d6Var2 = d6Var;
                                if (bVar != null) {
                                    d6Var2 = new f60.d6(new f88.ct(bVar, false, 14), d6Var.CG);
                                }
                                if (!z8) {
                                    d6Var = d6Var2;
                                }
                                gfVar.L.setValue(d6Var);
                                collectionValues = fVar.BC().values();
                                if (collectionValues instanceof Collection) {
                                    it = collectionValues.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            tpVar2 = (tp) it.next();
                                            if (tpVar2.B instanceof tq) {
                                                if (!p70.q.H(tpVar2.C, str8)) {
                                                    k7 k7VarF1115 = tpVar2.F();
                                                    if (k7VarF1115 != null) {
                                                    }
                                                    if (str2 != null ? str2.equals(str7) : false) {
                                                    }
                                                }
                                                dxVarC1 = fVar.C1();
                                                if (dxVarC1 != null) {
                                                    gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                    fVar.G.M(str8, new f84.cl((byte) 9));
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    it = collectionValues.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            tpVar2 = (tp) it.next();
                                            if (tpVar2.B instanceof tq) {
                                                if (!p70.q.H(tpVar2.C, str8)) {
                                                    k7 k7VarF1116 = tpVar2.F();
                                                    if (k7VarF1116 != null) {
                                                    }
                                                    if (str2 != null ? str2.equals(str7) : false) {
                                                    }
                                                }
                                                dxVarC1 = fVar.C1();
                                                if (dxVarC1 != null) {
                                                    gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                    fVar.G.M(str8, new f84.cl((byte) 9));
                                                }
                                            }
                                        }
                                    }
                                }
                                entryB5 = gmVar.B4(gkVarCM4);
                                if (entryB5 != null) {
                                    entryB5 = null;
                                } else {
                                    entryB5 = null;
                                }
                                if (entryB5 != null) {
                                    gmVar.B0(d6Var2, ((tp) entryB5.getValue()).C);
                                }
                            }
                        }
                    } else {
                        if (z8) {
                            str3 = dlVarW.C;
                            if (str3 == null) {
                                str3 = "";
                            }
                            h4 h4VarBT19 = gfVar.BT();
                            d6Var = com.anthropic.claude.conversation.bardhub.sends.b.DS(null, str3, h4VarBT19 != null ? h4VarBT19.R : null, null);
                        } else {
                            d6Var = new f60.d6(dlVarW.F(), false);
                        }
                        bVar = gmVar.CL;
                        d6Var2 = d6Var;
                        if (bVar != null) {
                            d6Var2 = new f60.d6(new f88.ct(bVar, false, 14), d6Var.CG);
                        }
                        if (!z8) {
                            d6Var = d6Var2;
                        }
                        gfVar.L.setValue(d6Var);
                        collectionValues = fVar.BC().values();
                        if (collectionValues instanceof Collection) {
                            it = collectionValues.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    tpVar2 = (tp) it.next();
                                    if (tpVar2.B instanceof tq) {
                                        if (!p70.q.H(tpVar2.C, str8)) {
                                            k7 k7VarF1117 = tpVar2.F();
                                            if (k7VarF1117 != null) {
                                            }
                                            if (str2 != null ? str2.equals(str7) : false) {
                                            }
                                        }
                                        dxVarC1 = fVar.C1();
                                        if (dxVarC1 != null) {
                                            gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                            fVar.G.M(str8, new f84.cl((byte) 9));
                                        }
                                    }
                                }
                            }
                        } else {
                            it = collectionValues.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    tpVar2 = (tp) it.next();
                                    if (tpVar2.B instanceof tq) {
                                        if (!p70.q.H(tpVar2.C, str8)) {
                                            k7 k7VarF1118 = tpVar2.F();
                                            if (k7VarF1118 != null) {
                                            }
                                            if (str2 != null ? str2.equals(str7) : false) {
                                            }
                                        }
                                        dxVarC1 = fVar.C1();
                                        if (dxVarC1 != null) {
                                            gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                            fVar.G.M(str8, new f84.cl((byte) 9));
                                        }
                                    }
                                }
                            }
                        }
                        entryB5 = gmVar.B4(gkVarCM4);
                        if (entryB5 != null) {
                            entryB5 = null;
                        } else {
                            entryB5 = null;
                        }
                        if (entryB5 != null) {
                            gmVar.B0(d6Var2, ((tp) entryB5.getValue()).C);
                        }
                    }
                } else {
                    f88.dx dxVarC5 = fVar.C1();
                    Map map3 = dxVarC5 != null ? dxVarC5.B : null;
                    if (map3 == null) {
                        map3 = map2;
                    }
                    if (map3.containsKey(new k32.d5(str7))) {
                        entryB4 = gmVar.B4(gkVarCM4);
                        if (entryB4 != null) {
                            tpVar = null;
                        } else {
                            tpVar = null;
                        }
                        str = dlVarW.B;
                        dvVar = dlVarW.D;
                        if (str.equals("interrupted")) {
                            if (tpVar == null) {
                                if (ktVarB7 != null) {
                                    k3Var3 = ktVarB7.CF;
                                    if (zB) {
                                        dxVarC2 = fVar.C1();
                                        if (dxVarC2 != null) {
                                            lVar2 = dxVarC2.B;
                                        } else {
                                            lVar2 = null;
                                        }
                                        if (lVar2 != null) {
                                            map2 = lVar2;
                                        }
                                        k3Var4 = ktVarB7.CG;
                                        map = map2;
                                        if (k3Var3 == null) {
                                            if (!z8) {
                                                if (p70.q.H(dvVar != null ? (String) dvVar.CG : null, "StreamError")) {
                                                }
                                            }
                                            if (z8) {
                                                str3 = dlVarW.C;
                                                if (str3 == null) {
                                                    str3 = "";
                                                }
                                                h4 h4VarBT110 = gfVar.BT();
                                                d6Var = com.anthropic.claude.conversation.bardhub.sends.b.DS(null, str3, h4VarBT110 != null ? h4VarBT110.R : null, null);
                                            } else {
                                                d6Var = new f60.d6(dlVarW.F(), false);
                                            }
                                            bVar = gmVar.CL;
                                            d6Var2 = d6Var;
                                            if (bVar != null) {
                                                d6Var2 = new f60.d6(new f88.ct(bVar, false, 14), d6Var.CG);
                                            }
                                            if (!z8) {
                                                d6Var = d6Var2;
                                            }
                                            gfVar.L.setValue(d6Var);
                                            collectionValues = fVar.BC().values();
                                            if (collectionValues instanceof Collection) {
                                                it = collectionValues.iterator();
                                                while (true) {
                                                    if (it.hasNext()) {
                                                        tpVar2 = (tp) it.next();
                                                        if (tpVar2.B instanceof tq) {
                                                            if (!p70.q.H(tpVar2.C, str8)) {
                                                                k7 k7VarF1119 = tpVar2.F();
                                                                if (k7VarF1119 != null) {
                                                                }
                                                                if (str2 != null ? str2.equals(str7) : false) {
                                                                }
                                                            }
                                                            dxVarC1 = fVar.C1();
                                                            if (dxVarC1 != null) {
                                                                gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                                fVar.G.M(str8, new f84.cl((byte) 9));
                                                            }
                                                        }
                                                    }
                                                }
                                            } else {
                                                it = collectionValues.iterator();
                                                while (true) {
                                                    if (it.hasNext()) {
                                                        tpVar2 = (tp) it.next();
                                                        if (tpVar2.B instanceof tq) {
                                                            if (!p70.q.H(tpVar2.C, str8)) {
                                                                k7 k7VarF11110 = tpVar2.F();
                                                                if (k7VarF11110 != null) {
                                                                }
                                                                if (str2 != null ? str2.equals(str7) : false) {
                                                                }
                                                            }
                                                            dxVarC1 = fVar.C1();
                                                            if (dxVarC1 != null) {
                                                                gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                                fVar.G.M(str8, new f84.cl((byte) 9));
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            entryB5 = gmVar.B4(gkVarCM4);
                                            if (entryB5 != null) {
                                                entryB5 = null;
                                            } else {
                                                entryB5 = null;
                                            }
                                            if (entryB5 != null) {
                                                gmVar.B0(d6Var2, ((tp) entryB5.getValue()).C);
                                            }
                                        } else if (z8) {
                                            if (!map.containsKey(new k32.d5(str7))) {
                                                if (f3Var.CP.D) {
                                                    tpVar3 = (tp) d98.fq.H(fVar.BC(), k3Var4.B);
                                                    if ((tpVar3 != null ? tpVar3.K : null) == null) {
                                                    }
                                                }
                                                gmVar.T(ktVarB7, dlVarW, null);
                                            }
                                            if (z8) {
                                                str3 = dlVarW.C;
                                                if (str3 == null) {
                                                    str3 = "";
                                                }
                                                h4 h4VarBT111 = gfVar.BT();
                                                d6Var = com.anthropic.claude.conversation.bardhub.sends.b.DS(null, str3, h4VarBT111 != null ? h4VarBT111.R : null, null);
                                            } else {
                                                d6Var = new f60.d6(dlVarW.F(), false);
                                            }
                                            bVar = gmVar.CL;
                                            d6Var2 = d6Var;
                                            if (bVar != null) {
                                                d6Var2 = new f60.d6(new f88.ct(bVar, false, 14), d6Var.CG);
                                            }
                                            if (!z8) {
                                                d6Var = d6Var2;
                                            }
                                            gfVar.L.setValue(d6Var);
                                            collectionValues = fVar.BC().values();
                                            if (collectionValues instanceof Collection) {
                                                it = collectionValues.iterator();
                                                while (true) {
                                                    if (it.hasNext()) {
                                                        tpVar2 = (tp) it.next();
                                                        if (tpVar2.B instanceof tq) {
                                                            if (!p70.q.H(tpVar2.C, str8)) {
                                                                k7 k7VarF11111 = tpVar2.F();
                                                                if (k7VarF11111 != null) {
                                                                }
                                                                if (str2 != null ? str2.equals(str7) : false) {
                                                                }
                                                            }
                                                            dxVarC1 = fVar.C1();
                                                            if (dxVarC1 != null) {
                                                                gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                                fVar.G.M(str8, new f84.cl((byte) 9));
                                                            }
                                                        }
                                                    }
                                                }
                                            } else {
                                                it = collectionValues.iterator();
                                                while (true) {
                                                    if (it.hasNext()) {
                                                        tpVar2 = (tp) it.next();
                                                        if (tpVar2.B instanceof tq) {
                                                            if (!p70.q.H(tpVar2.C, str8)) {
                                                                k7 k7VarF11112 = tpVar2.F();
                                                                if (k7VarF11112 != null) {
                                                                }
                                                                if (str2 != null ? str2.equals(str7) : false) {
                                                                }
                                                            }
                                                            dxVarC1 = fVar.C1();
                                                            if (dxVarC1 != null) {
                                                                gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                                fVar.G.M(str8, new f84.cl((byte) 9));
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            entryB5 = gmVar.B4(gkVarCM4);
                                            if (entryB5 != null) {
                                                entryB5 = null;
                                            } else {
                                                entryB5 = null;
                                            }
                                            if (entryB5 != null) {
                                                gmVar.B0(d6Var2, ((tp) entryB5.getValue()).C);
                                            }
                                        } else {
                                            if (!map.containsKey(new k32.d5(str7))) {
                                                if (f3Var.CP.D) {
                                                    tpVar3 = (tp) d98.fq.H(fVar.BC(), k3Var4.B);
                                                    if ((tpVar3 != null ? tpVar3.K : null) == null) {
                                                    }
                                                }
                                                gmVar.T(ktVarB7, dlVarW, null);
                                            }
                                            if (z8) {
                                                str3 = dlVarW.C;
                                                if (str3 == null) {
                                                    str3 = "";
                                                }
                                                h4 h4VarBT112 = gfVar.BT();
                                                d6Var = com.anthropic.claude.conversation.bardhub.sends.b.DS(null, str3, h4VarBT112 != null ? h4VarBT112.R : null, null);
                                            } else {
                                                d6Var = new f60.d6(dlVarW.F(), false);
                                            }
                                            bVar = gmVar.CL;
                                            d6Var2 = d6Var;
                                            if (bVar != null) {
                                                d6Var2 = new f60.d6(new f88.ct(bVar, false, 14), d6Var.CG);
                                            }
                                            if (!z8) {
                                                d6Var = d6Var2;
                                            }
                                            gfVar.L.setValue(d6Var);
                                            collectionValues = fVar.BC().values();
                                            if (collectionValues instanceof Collection) {
                                                it = collectionValues.iterator();
                                                while (true) {
                                                    if (it.hasNext()) {
                                                        tpVar2 = (tp) it.next();
                                                        if (tpVar2.B instanceof tq) {
                                                            if (!p70.q.H(tpVar2.C, str8)) {
                                                                k7 k7VarF11113 = tpVar2.F();
                                                                if (k7VarF11113 != null) {
                                                                }
                                                                if (str2 != null ? str2.equals(str7) : false) {
                                                                }
                                                            }
                                                            dxVarC1 = fVar.C1();
                                                            if (dxVarC1 != null) {
                                                                gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                                fVar.G.M(str8, new f84.cl((byte) 9));
                                                            }
                                                        }
                                                    }
                                                }
                                            } else {
                                                it = collectionValues.iterator();
                                                while (true) {
                                                    if (it.hasNext()) {
                                                        tpVar2 = (tp) it.next();
                                                        if (tpVar2.B instanceof tq) {
                                                            if (!p70.q.H(tpVar2.C, str8)) {
                                                                k7 k7VarF11114 = tpVar2.F();
                                                                if (k7VarF11114 != null) {
                                                                }
                                                                if (str2 != null ? str2.equals(str7) : false) {
                                                                }
                                                            }
                                                            dxVarC1 = fVar.C1();
                                                            if (dxVarC1 != null) {
                                                                gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                                fVar.G.M(str8, new f84.cl((byte) 9));
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            entryB5 = gmVar.B4(gkVarCM4);
                                            if (entryB5 != null) {
                                                entryB5 = null;
                                            } else {
                                                entryB5 = null;
                                            }
                                            if (entryB5 != null) {
                                                gmVar.B0(d6Var2, ((tp) entryB5.getValue()).C);
                                            }
                                        }
                                    } else {
                                        dxVarC2 = fVar.C1();
                                        if (dxVarC2 != null) {
                                            lVar2 = dxVarC2.B;
                                        } else {
                                            lVar2 = null;
                                        }
                                        if (lVar2 != null) {
                                            map2 = lVar2;
                                        }
                                        k3Var4 = ktVarB7.CG;
                                        map = map2;
                                        if (k3Var3 == null) {
                                            if (!z8) {
                                                if (p70.q.H(dvVar != null ? (String) dvVar.CG : null, "StreamError")) {
                                                }
                                            }
                                            if (z8) {
                                                str3 = dlVarW.C;
                                                if (str3 == null) {
                                                    str3 = "";
                                                }
                                                h4 h4VarBT113 = gfVar.BT();
                                                d6Var = com.anthropic.claude.conversation.bardhub.sends.b.DS(null, str3, h4VarBT113 != null ? h4VarBT113.R : null, null);
                                            } else {
                                                d6Var = new f60.d6(dlVarW.F(), false);
                                            }
                                            bVar = gmVar.CL;
                                            d6Var2 = d6Var;
                                            if (bVar != null) {
                                                d6Var2 = new f60.d6(new f88.ct(bVar, false, 14), d6Var.CG);
                                            }
                                            if (!z8) {
                                                d6Var = d6Var2;
                                            }
                                            gfVar.L.setValue(d6Var);
                                            collectionValues = fVar.BC().values();
                                            if (collectionValues instanceof Collection) {
                                                it = collectionValues.iterator();
                                                while (true) {
                                                    if (it.hasNext()) {
                                                        tpVar2 = (tp) it.next();
                                                        if (tpVar2.B instanceof tq) {
                                                            if (!p70.q.H(tpVar2.C, str8)) {
                                                                k7 k7VarF11115 = tpVar2.F();
                                                                if (k7VarF11115 != null) {
                                                                }
                                                                if (str2 != null ? str2.equals(str7) : false) {
                                                                }
                                                            }
                                                            dxVarC1 = fVar.C1();
                                                            if (dxVarC1 != null) {
                                                                gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                                fVar.G.M(str8, new f84.cl((byte) 9));
                                                            }
                                                        }
                                                    }
                                                }
                                            } else {
                                                it = collectionValues.iterator();
                                                while (true) {
                                                    if (it.hasNext()) {
                                                        tpVar2 = (tp) it.next();
                                                        if (tpVar2.B instanceof tq) {
                                                            if (!p70.q.H(tpVar2.C, str8)) {
                                                                k7 k7VarF11116 = tpVar2.F();
                                                                if (k7VarF11116 != null) {
                                                                }
                                                                if (str2 != null ? str2.equals(str7) : false) {
                                                                }
                                                            }
                                                            dxVarC1 = fVar.C1();
                                                            if (dxVarC1 != null) {
                                                                gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                                fVar.G.M(str8, new f84.cl((byte) 9));
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            entryB5 = gmVar.B4(gkVarCM4);
                                            if (entryB5 != null) {
                                                entryB5 = null;
                                            } else {
                                                entryB5 = null;
                                            }
                                            if (entryB5 != null) {
                                                gmVar.B0(d6Var2, ((tp) entryB5.getValue()).C);
                                            }
                                        } else if (z8) {
                                            if (!map.containsKey(new k32.d5(str7))) {
                                                if (f3Var.CP.D) {
                                                    tpVar3 = (tp) d98.fq.H(fVar.BC(), k3Var4.B);
                                                    if ((tpVar3 != null ? tpVar3.K : null) == null) {
                                                    }
                                                }
                                                gmVar.T(ktVarB7, dlVarW, null);
                                            }
                                            if (z8) {
                                                str3 = dlVarW.C;
                                                if (str3 == null) {
                                                    str3 = "";
                                                }
                                                h4 h4VarBT114 = gfVar.BT();
                                                d6Var = com.anthropic.claude.conversation.bardhub.sends.b.DS(null, str3, h4VarBT114 != null ? h4VarBT114.R : null, null);
                                            } else {
                                                d6Var = new f60.d6(dlVarW.F(), false);
                                            }
                                            bVar = gmVar.CL;
                                            d6Var2 = d6Var;
                                            if (bVar != null) {
                                                d6Var2 = new f60.d6(new f88.ct(bVar, false, 14), d6Var.CG);
                                            }
                                            if (!z8) {
                                                d6Var = d6Var2;
                                            }
                                            gfVar.L.setValue(d6Var);
                                            collectionValues = fVar.BC().values();
                                            if (collectionValues instanceof Collection) {
                                                it = collectionValues.iterator();
                                                while (true) {
                                                    if (it.hasNext()) {
                                                        tpVar2 = (tp) it.next();
                                                        if (tpVar2.B instanceof tq) {
                                                            if (!p70.q.H(tpVar2.C, str8)) {
                                                                k7 k7VarF11117 = tpVar2.F();
                                                                if (k7VarF11117 != null) {
                                                                }
                                                                if (str2 != null ? str2.equals(str7) : false) {
                                                                }
                                                            }
                                                            dxVarC1 = fVar.C1();
                                                            if (dxVarC1 != null) {
                                                                gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                                fVar.G.M(str8, new f84.cl((byte) 9));
                                                            }
                                                        }
                                                    }
                                                }
                                            } else {
                                                it = collectionValues.iterator();
                                                while (true) {
                                                    if (it.hasNext()) {
                                                        tpVar2 = (tp) it.next();
                                                        if (tpVar2.B instanceof tq) {
                                                            if (!p70.q.H(tpVar2.C, str8)) {
                                                                k7 k7VarF11118 = tpVar2.F();
                                                                if (k7VarF11118 != null) {
                                                                }
                                                                if (str2 != null ? str2.equals(str7) : false) {
                                                                }
                                                            }
                                                            dxVarC1 = fVar.C1();
                                                            if (dxVarC1 != null) {
                                                                gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                                fVar.G.M(str8, new f84.cl((byte) 9));
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            entryB5 = gmVar.B4(gkVarCM4);
                                            if (entryB5 != null) {
                                                entryB5 = null;
                                            } else {
                                                entryB5 = null;
                                            }
                                            if (entryB5 != null) {
                                                gmVar.B0(d6Var2, ((tp) entryB5.getValue()).C);
                                            }
                                        } else {
                                            if (!map.containsKey(new k32.d5(str7))) {
                                                if (f3Var.CP.D) {
                                                    tpVar3 = (tp) d98.fq.H(fVar.BC(), k3Var4.B);
                                                    if ((tpVar3 != null ? tpVar3.K : null) == null) {
                                                    }
                                                }
                                                gmVar.T(ktVarB7, dlVarW, null);
                                            }
                                            if (z8) {
                                                str3 = dlVarW.C;
                                                if (str3 == null) {
                                                    str3 = "";
                                                }
                                                h4 h4VarBT115 = gfVar.BT();
                                                d6Var = com.anthropic.claude.conversation.bardhub.sends.b.DS(null, str3, h4VarBT115 != null ? h4VarBT115.R : null, null);
                                            } else {
                                                d6Var = new f60.d6(dlVarW.F(), false);
                                            }
                                            bVar = gmVar.CL;
                                            d6Var2 = d6Var;
                                            if (bVar != null) {
                                                d6Var2 = new f60.d6(new f88.ct(bVar, false, 14), d6Var.CG);
                                            }
                                            if (!z8) {
                                                d6Var = d6Var2;
                                            }
                                            gfVar.L.setValue(d6Var);
                                            collectionValues = fVar.BC().values();
                                            if (collectionValues instanceof Collection) {
                                                it = collectionValues.iterator();
                                                while (true) {
                                                    if (it.hasNext()) {
                                                        tpVar2 = (tp) it.next();
                                                        if (tpVar2.B instanceof tq) {
                                                            if (!p70.q.H(tpVar2.C, str8)) {
                                                                k7 k7VarF11119 = tpVar2.F();
                                                                if (k7VarF11119 != null) {
                                                                }
                                                                if (str2 != null ? str2.equals(str7) : false) {
                                                                }
                                                            }
                                                            dxVarC1 = fVar.C1();
                                                            if (dxVarC1 != null) {
                                                                gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                                fVar.G.M(str8, new f84.cl((byte) 9));
                                                            }
                                                        }
                                                    }
                                                }
                                            } else {
                                                it = collectionValues.iterator();
                                                while (true) {
                                                    if (it.hasNext()) {
                                                        tpVar2 = (tp) it.next();
                                                        if (tpVar2.B instanceof tq) {
                                                            if (!p70.q.H(tpVar2.C, str8)) {
                                                                k7 k7VarF111110 = tpVar2.F();
                                                                if (k7VarF111110 != null) {
                                                                }
                                                                if (str2 != null ? str2.equals(str7) : false) {
                                                                }
                                                            }
                                                            dxVarC1 = fVar.C1();
                                                            if (dxVarC1 != null) {
                                                                gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                                fVar.G.M(str8, new f84.cl((byte) 9));
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            entryB5 = gmVar.B4(gkVarCM4);
                                            if (entryB5 != null) {
                                                entryB5 = null;
                                            } else {
                                                entryB5 = null;
                                            }
                                            if (entryB5 != null) {
                                                gmVar.B0(d6Var2, ((tp) entryB5.getValue()).C);
                                            }
                                        }
                                    }
                                } else {
                                    if (z8) {
                                        str3 = dlVarW.C;
                                        if (str3 == null) {
                                            str3 = "";
                                        }
                                        h4 h4VarBT116 = gfVar.BT();
                                        d6Var = com.anthropic.claude.conversation.bardhub.sends.b.DS(null, str3, h4VarBT116 != null ? h4VarBT116.R : null, null);
                                    } else {
                                        d6Var = new f60.d6(dlVarW.F(), false);
                                    }
                                    bVar = gmVar.CL;
                                    d6Var2 = d6Var;
                                    if (bVar != null) {
                                        d6Var2 = new f60.d6(new f88.ct(bVar, false, 14), d6Var.CG);
                                    }
                                    if (!z8) {
                                        d6Var = d6Var2;
                                    }
                                    gfVar.L.setValue(d6Var);
                                    collectionValues = fVar.BC().values();
                                    if (collectionValues instanceof Collection) {
                                        it = collectionValues.iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                tpVar2 = (tp) it.next();
                                                if (tpVar2.B instanceof tq) {
                                                    if (!p70.q.H(tpVar2.C, str8)) {
                                                        k7 k7VarF111111 = tpVar2.F();
                                                        if (k7VarF111111 != null) {
                                                        }
                                                        if (str2 != null ? str2.equals(str7) : false) {
                                                        }
                                                    }
                                                    dxVarC1 = fVar.C1();
                                                    if (dxVarC1 != null) {
                                                        gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                        fVar.G.M(str8, new f84.cl((byte) 9));
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        it = collectionValues.iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                tpVar2 = (tp) it.next();
                                                if (tpVar2.B instanceof tq) {
                                                    if (!p70.q.H(tpVar2.C, str8)) {
                                                        k7 k7VarF111112 = tpVar2.F();
                                                        if (k7VarF111112 != null) {
                                                        }
                                                        if (str2 != null ? str2.equals(str7) : false) {
                                                        }
                                                    }
                                                    dxVarC1 = fVar.C1();
                                                    if (dxVarC1 != null) {
                                                        gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                        fVar.G.M(str8, new f84.cl((byte) 9));
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    entryB5 = gmVar.B4(gkVarCM4);
                                    if (entryB5 != null) {
                                        entryB5 = null;
                                    } else {
                                        entryB5 = null;
                                    }
                                    if (entryB5 != null) {
                                        gmVar.B0(d6Var2, ((tp) entryB5.getValue()).C);
                                    }
                                }
                            } else if (ktVarB7 != null) {
                                k3Var3 = ktVarB7.CF;
                                if (zB) {
                                    dxVarC2 = fVar.C1();
                                    if (dxVarC2 != null) {
                                        lVar2 = dxVarC2.B;
                                    } else {
                                        lVar2 = null;
                                    }
                                    if (lVar2 != null) {
                                        map2 = lVar2;
                                    }
                                    k3Var4 = ktVarB7.CG;
                                    map = map2;
                                    if (k3Var3 == null) {
                                        if (!z8) {
                                            if (p70.q.H(dvVar != null ? (String) dvVar.CG : null, "StreamError")) {
                                            }
                                        }
                                        if (z8) {
                                            str3 = dlVarW.C;
                                            if (str3 == null) {
                                                str3 = "";
                                            }
                                            h4 h4VarBT117 = gfVar.BT();
                                            d6Var = com.anthropic.claude.conversation.bardhub.sends.b.DS(null, str3, h4VarBT117 != null ? h4VarBT117.R : null, null);
                                        } else {
                                            d6Var = new f60.d6(dlVarW.F(), false);
                                        }
                                        bVar = gmVar.CL;
                                        d6Var2 = d6Var;
                                        if (bVar != null) {
                                            d6Var2 = new f60.d6(new f88.ct(bVar, false, 14), d6Var.CG);
                                        }
                                        if (!z8) {
                                            d6Var = d6Var2;
                                        }
                                        gfVar.L.setValue(d6Var);
                                        collectionValues = fVar.BC().values();
                                        if (collectionValues instanceof Collection) {
                                            it = collectionValues.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    tpVar2 = (tp) it.next();
                                                    if (tpVar2.B instanceof tq) {
                                                        if (!p70.q.H(tpVar2.C, str8)) {
                                                            k7 k7VarF111113 = tpVar2.F();
                                                            if (k7VarF111113 != null) {
                                                            }
                                                            if (str2 != null ? str2.equals(str7) : false) {
                                                            }
                                                        }
                                                        dxVarC1 = fVar.C1();
                                                        if (dxVarC1 != null) {
                                                            gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                            fVar.G.M(str8, new f84.cl((byte) 9));
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            it = collectionValues.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    tpVar2 = (tp) it.next();
                                                    if (tpVar2.B instanceof tq) {
                                                        if (!p70.q.H(tpVar2.C, str8)) {
                                                            k7 k7VarF111114 = tpVar2.F();
                                                            if (k7VarF111114 != null) {
                                                            }
                                                            if (str2 != null ? str2.equals(str7) : false) {
                                                            }
                                                        }
                                                        dxVarC1 = fVar.C1();
                                                        if (dxVarC1 != null) {
                                                            gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                            fVar.G.M(str8, new f84.cl((byte) 9));
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        entryB5 = gmVar.B4(gkVarCM4);
                                        if (entryB5 != null) {
                                            entryB5 = null;
                                        } else {
                                            entryB5 = null;
                                        }
                                        if (entryB5 != null) {
                                            gmVar.B0(d6Var2, ((tp) entryB5.getValue()).C);
                                        }
                                    } else if (z8) {
                                        if (!map.containsKey(new k32.d5(str7))) {
                                            if (f3Var.CP.D) {
                                                tpVar3 = (tp) d98.fq.H(fVar.BC(), k3Var4.B);
                                                if ((tpVar3 != null ? tpVar3.K : null) == null) {
                                                }
                                            }
                                            gmVar.T(ktVarB7, dlVarW, null);
                                        }
                                        if (z8) {
                                            str3 = dlVarW.C;
                                            if (str3 == null) {
                                                str3 = "";
                                            }
                                            h4 h4VarBT118 = gfVar.BT();
                                            d6Var = com.anthropic.claude.conversation.bardhub.sends.b.DS(null, str3, h4VarBT118 != null ? h4VarBT118.R : null, null);
                                        } else {
                                            d6Var = new f60.d6(dlVarW.F(), false);
                                        }
                                        bVar = gmVar.CL;
                                        d6Var2 = d6Var;
                                        if (bVar != null) {
                                            d6Var2 = new f60.d6(new f88.ct(bVar, false, 14), d6Var.CG);
                                        }
                                        if (!z8) {
                                            d6Var = d6Var2;
                                        }
                                        gfVar.L.setValue(d6Var);
                                        collectionValues = fVar.BC().values();
                                        if (collectionValues instanceof Collection) {
                                            it = collectionValues.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    tpVar2 = (tp) it.next();
                                                    if (tpVar2.B instanceof tq) {
                                                        if (!p70.q.H(tpVar2.C, str8)) {
                                                            k7 k7VarF111115 = tpVar2.F();
                                                            if (k7VarF111115 != null) {
                                                            }
                                                            if (str2 != null ? str2.equals(str7) : false) {
                                                            }
                                                        }
                                                        dxVarC1 = fVar.C1();
                                                        if (dxVarC1 != null) {
                                                            gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                            fVar.G.M(str8, new f84.cl((byte) 9));
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            it = collectionValues.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    tpVar2 = (tp) it.next();
                                                    if (tpVar2.B instanceof tq) {
                                                        if (!p70.q.H(tpVar2.C, str8)) {
                                                            k7 k7VarF111116 = tpVar2.F();
                                                            if (k7VarF111116 != null) {
                                                            }
                                                            if (str2 != null ? str2.equals(str7) : false) {
                                                            }
                                                        }
                                                        dxVarC1 = fVar.C1();
                                                        if (dxVarC1 != null) {
                                                            gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                            fVar.G.M(str8, new f84.cl((byte) 9));
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        entryB5 = gmVar.B4(gkVarCM4);
                                        if (entryB5 != null) {
                                            entryB5 = null;
                                        } else {
                                            entryB5 = null;
                                        }
                                        if (entryB5 != null) {
                                            gmVar.B0(d6Var2, ((tp) entryB5.getValue()).C);
                                        }
                                    } else {
                                        if (!map.containsKey(new k32.d5(str7))) {
                                            if (f3Var.CP.D) {
                                                tpVar3 = (tp) d98.fq.H(fVar.BC(), k3Var4.B);
                                                if ((tpVar3 != null ? tpVar3.K : null) == null) {
                                                }
                                            }
                                            gmVar.T(ktVarB7, dlVarW, null);
                                        }
                                        if (z8) {
                                            str3 = dlVarW.C;
                                            if (str3 == null) {
                                                str3 = "";
                                            }
                                            h4 h4VarBT119 = gfVar.BT();
                                            d6Var = com.anthropic.claude.conversation.bardhub.sends.b.DS(null, str3, h4VarBT119 != null ? h4VarBT119.R : null, null);
                                        } else {
                                            d6Var = new f60.d6(dlVarW.F(), false);
                                        }
                                        bVar = gmVar.CL;
                                        d6Var2 = d6Var;
                                        if (bVar != null) {
                                            d6Var2 = new f60.d6(new f88.ct(bVar, false, 14), d6Var.CG);
                                        }
                                        if (!z8) {
                                            d6Var = d6Var2;
                                        }
                                        gfVar.L.setValue(d6Var);
                                        collectionValues = fVar.BC().values();
                                        if (collectionValues instanceof Collection) {
                                            it = collectionValues.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    tpVar2 = (tp) it.next();
                                                    if (tpVar2.B instanceof tq) {
                                                        if (!p70.q.H(tpVar2.C, str8)) {
                                                            k7 k7VarF111117 = tpVar2.F();
                                                            if (k7VarF111117 != null) {
                                                            }
                                                            if (str2 != null ? str2.equals(str7) : false) {
                                                            }
                                                        }
                                                        dxVarC1 = fVar.C1();
                                                        if (dxVarC1 != null) {
                                                            gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                            fVar.G.M(str8, new f84.cl((byte) 9));
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            it = collectionValues.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    tpVar2 = (tp) it.next();
                                                    if (tpVar2.B instanceof tq) {
                                                        if (!p70.q.H(tpVar2.C, str8)) {
                                                            k7 k7VarF111118 = tpVar2.F();
                                                            if (k7VarF111118 != null) {
                                                            }
                                                            if (str2 != null ? str2.equals(str7) : false) {
                                                            }
                                                        }
                                                        dxVarC1 = fVar.C1();
                                                        if (dxVarC1 != null) {
                                                            gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                            fVar.G.M(str8, new f84.cl((byte) 9));
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        entryB5 = gmVar.B4(gkVarCM4);
                                        if (entryB5 != null) {
                                            entryB5 = null;
                                        } else {
                                            entryB5 = null;
                                        }
                                        if (entryB5 != null) {
                                            gmVar.B0(d6Var2, ((tp) entryB5.getValue()).C);
                                        }
                                    }
                                } else {
                                    dxVarC2 = fVar.C1();
                                    if (dxVarC2 != null) {
                                        lVar2 = dxVarC2.B;
                                    } else {
                                        lVar2 = null;
                                    }
                                    if (lVar2 != null) {
                                        map2 = lVar2;
                                    }
                                    k3Var4 = ktVarB7.CG;
                                    map = map2;
                                    if (k3Var3 == null) {
                                        if (!z8) {
                                            if (p70.q.H(dvVar != null ? (String) dvVar.CG : null, "StreamError")) {
                                            }
                                        }
                                        if (z8) {
                                            str3 = dlVarW.C;
                                            if (str3 == null) {
                                                str3 = "";
                                            }
                                            h4 h4VarBT1110 = gfVar.BT();
                                            d6Var = com.anthropic.claude.conversation.bardhub.sends.b.DS(null, str3, h4VarBT1110 != null ? h4VarBT1110.R : null, null);
                                        } else {
                                            d6Var = new f60.d6(dlVarW.F(), false);
                                        }
                                        bVar = gmVar.CL;
                                        d6Var2 = d6Var;
                                        if (bVar != null) {
                                            d6Var2 = new f60.d6(new f88.ct(bVar, false, 14), d6Var.CG);
                                        }
                                        if (!z8) {
                                            d6Var = d6Var2;
                                        }
                                        gfVar.L.setValue(d6Var);
                                        collectionValues = fVar.BC().values();
                                        if (collectionValues instanceof Collection) {
                                            it = collectionValues.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    tpVar2 = (tp) it.next();
                                                    if (tpVar2.B instanceof tq) {
                                                        if (!p70.q.H(tpVar2.C, str8)) {
                                                            k7 k7VarF111119 = tpVar2.F();
                                                            if (k7VarF111119 != null) {
                                                            }
                                                            if (str2 != null ? str2.equals(str7) : false) {
                                                            }
                                                        }
                                                        dxVarC1 = fVar.C1();
                                                        if (dxVarC1 != null) {
                                                            gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                            fVar.G.M(str8, new f84.cl((byte) 9));
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            it = collectionValues.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    tpVar2 = (tp) it.next();
                                                    if (tpVar2.B instanceof tq) {
                                                        if (!p70.q.H(tpVar2.C, str8)) {
                                                            k7 k7VarF1111110 = tpVar2.F();
                                                            if (k7VarF1111110 != null) {
                                                            }
                                                            if (str2 != null ? str2.equals(str7) : false) {
                                                            }
                                                        }
                                                        dxVarC1 = fVar.C1();
                                                        if (dxVarC1 != null) {
                                                            gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                            fVar.G.M(str8, new f84.cl((byte) 9));
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        entryB5 = gmVar.B4(gkVarCM4);
                                        if (entryB5 != null) {
                                            entryB5 = null;
                                        } else {
                                            entryB5 = null;
                                        }
                                        if (entryB5 != null) {
                                            gmVar.B0(d6Var2, ((tp) entryB5.getValue()).C);
                                        }
                                    } else if (z8) {
                                        if (!map.containsKey(new k32.d5(str7))) {
                                            if (f3Var.CP.D) {
                                                tpVar3 = (tp) d98.fq.H(fVar.BC(), k3Var4.B);
                                                if ((tpVar3 != null ? tpVar3.K : null) == null) {
                                                }
                                            }
                                            gmVar.T(ktVarB7, dlVarW, null);
                                        }
                                        if (z8) {
                                            str3 = dlVarW.C;
                                            if (str3 == null) {
                                                str3 = "";
                                            }
                                            h4 h4VarBT1111 = gfVar.BT();
                                            d6Var = com.anthropic.claude.conversation.bardhub.sends.b.DS(null, str3, h4VarBT1111 != null ? h4VarBT1111.R : null, null);
                                        } else {
                                            d6Var = new f60.d6(dlVarW.F(), false);
                                        }
                                        bVar = gmVar.CL;
                                        d6Var2 = d6Var;
                                        if (bVar != null) {
                                            d6Var2 = new f60.d6(new f88.ct(bVar, false, 14), d6Var.CG);
                                        }
                                        if (!z8) {
                                            d6Var = d6Var2;
                                        }
                                        gfVar.L.setValue(d6Var);
                                        collectionValues = fVar.BC().values();
                                        if (collectionValues instanceof Collection) {
                                            it = collectionValues.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    tpVar2 = (tp) it.next();
                                                    if (tpVar2.B instanceof tq) {
                                                        if (!p70.q.H(tpVar2.C, str8)) {
                                                            k7 k7VarF1111111 = tpVar2.F();
                                                            if (k7VarF1111111 != null) {
                                                            }
                                                            if (str2 != null ? str2.equals(str7) : false) {
                                                            }
                                                        }
                                                        dxVarC1 = fVar.C1();
                                                        if (dxVarC1 != null) {
                                                            gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                            fVar.G.M(str8, new f84.cl((byte) 9));
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            it = collectionValues.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    tpVar2 = (tp) it.next();
                                                    if (tpVar2.B instanceof tq) {
                                                        if (!p70.q.H(tpVar2.C, str8)) {
                                                            k7 k7VarF1111112 = tpVar2.F();
                                                            if (k7VarF1111112 != null) {
                                                            }
                                                            if (str2 != null ? str2.equals(str7) : false) {
                                                            }
                                                        }
                                                        dxVarC1 = fVar.C1();
                                                        if (dxVarC1 != null) {
                                                            gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                            fVar.G.M(str8, new f84.cl((byte) 9));
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        entryB5 = gmVar.B4(gkVarCM4);
                                        if (entryB5 != null) {
                                            entryB5 = null;
                                        } else {
                                            entryB5 = null;
                                        }
                                        if (entryB5 != null) {
                                            gmVar.B0(d6Var2, ((tp) entryB5.getValue()).C);
                                        }
                                    } else {
                                        if (!map.containsKey(new k32.d5(str7))) {
                                            if (f3Var.CP.D) {
                                                tpVar3 = (tp) d98.fq.H(fVar.BC(), k3Var4.B);
                                                if ((tpVar3 != null ? tpVar3.K : null) == null) {
                                                }
                                            }
                                            gmVar.T(ktVarB7, dlVarW, null);
                                        }
                                        if (z8) {
                                            str3 = dlVarW.C;
                                            if (str3 == null) {
                                                str3 = "";
                                            }
                                            h4 h4VarBT1112 = gfVar.BT();
                                            d6Var = com.anthropic.claude.conversation.bardhub.sends.b.DS(null, str3, h4VarBT1112 != null ? h4VarBT1112.R : null, null);
                                        } else {
                                            d6Var = new f60.d6(dlVarW.F(), false);
                                        }
                                        bVar = gmVar.CL;
                                        d6Var2 = d6Var;
                                        if (bVar != null) {
                                            d6Var2 = new f60.d6(new f88.ct(bVar, false, 14), d6Var.CG);
                                        }
                                        if (!z8) {
                                            d6Var = d6Var2;
                                        }
                                        gfVar.L.setValue(d6Var);
                                        collectionValues = fVar.BC().values();
                                        if (collectionValues instanceof Collection) {
                                            it = collectionValues.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    tpVar2 = (tp) it.next();
                                                    if (tpVar2.B instanceof tq) {
                                                        if (!p70.q.H(tpVar2.C, str8)) {
                                                            k7 k7VarF1111113 = tpVar2.F();
                                                            if (k7VarF1111113 != null) {
                                                            }
                                                            if (str2 != null ? str2.equals(str7) : false) {
                                                            }
                                                        }
                                                        dxVarC1 = fVar.C1();
                                                        if (dxVarC1 != null) {
                                                            gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                            fVar.G.M(str8, new f84.cl((byte) 9));
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            it = collectionValues.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    tpVar2 = (tp) it.next();
                                                    if (tpVar2.B instanceof tq) {
                                                        if (!p70.q.H(tpVar2.C, str8)) {
                                                            k7 k7VarF1111114 = tpVar2.F();
                                                            if (k7VarF1111114 != null) {
                                                            }
                                                            if (str2 != null ? str2.equals(str7) : false) {
                                                            }
                                                        }
                                                        dxVarC1 = fVar.C1();
                                                        if (dxVarC1 != null) {
                                                            gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                            fVar.G.M(str8, new f84.cl((byte) 9));
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        entryB5 = gmVar.B4(gkVarCM4);
                                        if (entryB5 != null) {
                                            entryB5 = null;
                                        } else {
                                            entryB5 = null;
                                        }
                                        if (entryB5 != null) {
                                            gmVar.B0(d6Var2, ((tp) entryB5.getValue()).C);
                                        }
                                    }
                                }
                            } else {
                                if (z8) {
                                    str3 = dlVarW.C;
                                    if (str3 == null) {
                                        str3 = "";
                                    }
                                    h4 h4VarBT1113 = gfVar.BT();
                                    d6Var = com.anthropic.claude.conversation.bardhub.sends.b.DS(null, str3, h4VarBT1113 != null ? h4VarBT1113.R : null, null);
                                } else {
                                    d6Var = new f60.d6(dlVarW.F(), false);
                                }
                                bVar = gmVar.CL;
                                d6Var2 = d6Var;
                                if (bVar != null) {
                                    d6Var2 = new f60.d6(new f88.ct(bVar, false, 14), d6Var.CG);
                                }
                                if (!z8) {
                                    d6Var = d6Var2;
                                }
                                gfVar.L.setValue(d6Var);
                                collectionValues = fVar.BC().values();
                                if (collectionValues instanceof Collection) {
                                    it = collectionValues.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            tpVar2 = (tp) it.next();
                                            if (tpVar2.B instanceof tq) {
                                                if (!p70.q.H(tpVar2.C, str8)) {
                                                    k7 k7VarF1111115 = tpVar2.F();
                                                    if (k7VarF1111115 != null) {
                                                    }
                                                    if (str2 != null ? str2.equals(str7) : false) {
                                                    }
                                                }
                                                dxVarC1 = fVar.C1();
                                                if (dxVarC1 != null) {
                                                    gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                    fVar.G.M(str8, new f84.cl((byte) 9));
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    it = collectionValues.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            tpVar2 = (tp) it.next();
                                            if (tpVar2.B instanceof tq) {
                                                if (!p70.q.H(tpVar2.C, str8)) {
                                                    k7 k7VarF1111116 = tpVar2.F();
                                                    if (k7VarF1111116 != null) {
                                                    }
                                                    if (str2 != null ? str2.equals(str7) : false) {
                                                    }
                                                }
                                                dxVarC1 = fVar.C1();
                                                if (dxVarC1 != null) {
                                                    gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                    fVar.G.M(str8, new f84.cl((byte) 9));
                                                }
                                            }
                                        }
                                    }
                                }
                                entryB5 = gmVar.B4(gkVarCM4);
                                if (entryB5 != null) {
                                    entryB5 = null;
                                } else {
                                    entryB5 = null;
                                }
                                if (entryB5 != null) {
                                    gmVar.B0(d6Var2, ((tp) entryB5.getValue()).C);
                                }
                            }
                        } else if (!z8) {
                            if (ktVarB7 != null) {
                                k3Var3 = ktVarB7.CF;
                                if (zB) {
                                    dxVarC2 = fVar.C1();
                                    if (dxVarC2 != null) {
                                        lVar2 = dxVarC2.B;
                                    } else {
                                        lVar2 = null;
                                    }
                                    if (lVar2 != null) {
                                        map2 = lVar2;
                                    }
                                    k3Var4 = ktVarB7.CG;
                                    map = map2;
                                    if (k3Var3 == null) {
                                        if (!z8) {
                                            if (p70.q.H(dvVar != null ? (String) dvVar.CG : null, "StreamError")) {
                                            }
                                        }
                                        if (z8) {
                                            str3 = dlVarW.C;
                                            if (str3 == null) {
                                                str3 = "";
                                            }
                                            h4 h4VarBT1114 = gfVar.BT();
                                            d6Var = com.anthropic.claude.conversation.bardhub.sends.b.DS(null, str3, h4VarBT1114 != null ? h4VarBT1114.R : null, null);
                                        } else {
                                            d6Var = new f60.d6(dlVarW.F(), false);
                                        }
                                        bVar = gmVar.CL;
                                        d6Var2 = d6Var;
                                        if (bVar != null) {
                                            d6Var2 = new f60.d6(new f88.ct(bVar, false, 14), d6Var.CG);
                                        }
                                        if (!z8) {
                                            d6Var = d6Var2;
                                        }
                                        gfVar.L.setValue(d6Var);
                                        collectionValues = fVar.BC().values();
                                        if (collectionValues instanceof Collection) {
                                            it = collectionValues.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    tpVar2 = (tp) it.next();
                                                    if (tpVar2.B instanceof tq) {
                                                        if (!p70.q.H(tpVar2.C, str8)) {
                                                            k7 k7VarF1111117 = tpVar2.F();
                                                            if (k7VarF1111117 != null) {
                                                            }
                                                            if (str2 != null ? str2.equals(str7) : false) {
                                                            }
                                                        }
                                                        dxVarC1 = fVar.C1();
                                                        if (dxVarC1 != null) {
                                                            gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                            fVar.G.M(str8, new f84.cl((byte) 9));
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            it = collectionValues.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    tpVar2 = (tp) it.next();
                                                    if (tpVar2.B instanceof tq) {
                                                        if (!p70.q.H(tpVar2.C, str8)) {
                                                            k7 k7VarF1111118 = tpVar2.F();
                                                            if (k7VarF1111118 != null) {
                                                            }
                                                            if (str2 != null ? str2.equals(str7) : false) {
                                                            }
                                                        }
                                                        dxVarC1 = fVar.C1();
                                                        if (dxVarC1 != null) {
                                                            gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                            fVar.G.M(str8, new f84.cl((byte) 9));
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        entryB5 = gmVar.B4(gkVarCM4);
                                        if (entryB5 != null) {
                                            entryB5 = null;
                                        } else {
                                            entryB5 = null;
                                        }
                                        if (entryB5 != null) {
                                            gmVar.B0(d6Var2, ((tp) entryB5.getValue()).C);
                                        }
                                    } else if (z8) {
                                        if (!map.containsKey(new k32.d5(str7))) {
                                            if (f3Var.CP.D) {
                                                tpVar3 = (tp) d98.fq.H(fVar.BC(), k3Var4.B);
                                                if ((tpVar3 != null ? tpVar3.K : null) == null) {
                                                }
                                            }
                                            gmVar.T(ktVarB7, dlVarW, null);
                                        }
                                        if (z8) {
                                            str3 = dlVarW.C;
                                            if (str3 == null) {
                                                str3 = "";
                                            }
                                            h4 h4VarBT1115 = gfVar.BT();
                                            d6Var = com.anthropic.claude.conversation.bardhub.sends.b.DS(null, str3, h4VarBT1115 != null ? h4VarBT1115.R : null, null);
                                        } else {
                                            d6Var = new f60.d6(dlVarW.F(), false);
                                        }
                                        bVar = gmVar.CL;
                                        d6Var2 = d6Var;
                                        if (bVar != null) {
                                            d6Var2 = new f60.d6(new f88.ct(bVar, false, 14), d6Var.CG);
                                        }
                                        if (!z8) {
                                            d6Var = d6Var2;
                                        }
                                        gfVar.L.setValue(d6Var);
                                        collectionValues = fVar.BC().values();
                                        if (collectionValues instanceof Collection) {
                                            it = collectionValues.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    tpVar2 = (tp) it.next();
                                                    if (tpVar2.B instanceof tq) {
                                                        if (!p70.q.H(tpVar2.C, str8)) {
                                                            k7 k7VarF1111119 = tpVar2.F();
                                                            if (k7VarF1111119 != null) {
                                                            }
                                                            if (str2 != null ? str2.equals(str7) : false) {
                                                            }
                                                        }
                                                        dxVarC1 = fVar.C1();
                                                        if (dxVarC1 != null) {
                                                            gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                            fVar.G.M(str8, new f84.cl((byte) 9));
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            it = collectionValues.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    tpVar2 = (tp) it.next();
                                                    if (tpVar2.B instanceof tq) {
                                                        if (!p70.q.H(tpVar2.C, str8)) {
                                                            k7 k7VarF11111110 = tpVar2.F();
                                                            if (k7VarF11111110 != null) {
                                                            }
                                                            if (str2 != null ? str2.equals(str7) : false) {
                                                            }
                                                        }
                                                        dxVarC1 = fVar.C1();
                                                        if (dxVarC1 != null) {
                                                            gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                            fVar.G.M(str8, new f84.cl((byte) 9));
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        entryB5 = gmVar.B4(gkVarCM4);
                                        if (entryB5 != null) {
                                            entryB5 = null;
                                        } else {
                                            entryB5 = null;
                                        }
                                        if (entryB5 != null) {
                                            gmVar.B0(d6Var2, ((tp) entryB5.getValue()).C);
                                        }
                                    } else {
                                        if (!map.containsKey(new k32.d5(str7))) {
                                            if (f3Var.CP.D) {
                                                tpVar3 = (tp) d98.fq.H(fVar.BC(), k3Var4.B);
                                                if ((tpVar3 != null ? tpVar3.K : null) == null) {
                                                }
                                            }
                                            gmVar.T(ktVarB7, dlVarW, null);
                                        }
                                        if (z8) {
                                            str3 = dlVarW.C;
                                            if (str3 == null) {
                                                str3 = "";
                                            }
                                            h4 h4VarBT1116 = gfVar.BT();
                                            d6Var = com.anthropic.claude.conversation.bardhub.sends.b.DS(null, str3, h4VarBT1116 != null ? h4VarBT1116.R : null, null);
                                        } else {
                                            d6Var = new f60.d6(dlVarW.F(), false);
                                        }
                                        bVar = gmVar.CL;
                                        d6Var2 = d6Var;
                                        if (bVar != null) {
                                            d6Var2 = new f60.d6(new f88.ct(bVar, false, 14), d6Var.CG);
                                        }
                                        if (!z8) {
                                            d6Var = d6Var2;
                                        }
                                        gfVar.L.setValue(d6Var);
                                        collectionValues = fVar.BC().values();
                                        if (collectionValues instanceof Collection) {
                                            it = collectionValues.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    tpVar2 = (tp) it.next();
                                                    if (tpVar2.B instanceof tq) {
                                                        if (!p70.q.H(tpVar2.C, str8)) {
                                                            k7 k7VarF11111111 = tpVar2.F();
                                                            if (k7VarF11111111 != null) {
                                                            }
                                                            if (str2 != null ? str2.equals(str7) : false) {
                                                            }
                                                        }
                                                        dxVarC1 = fVar.C1();
                                                        if (dxVarC1 != null) {
                                                            gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                            fVar.G.M(str8, new f84.cl((byte) 9));
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            it = collectionValues.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    tpVar2 = (tp) it.next();
                                                    if (tpVar2.B instanceof tq) {
                                                        if (!p70.q.H(tpVar2.C, str8)) {
                                                            k7 k7VarF11111112 = tpVar2.F();
                                                            if (k7VarF11111112 != null) {
                                                            }
                                                            if (str2 != null ? str2.equals(str7) : false) {
                                                            }
                                                        }
                                                        dxVarC1 = fVar.C1();
                                                        if (dxVarC1 != null) {
                                                            gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                            fVar.G.M(str8, new f84.cl((byte) 9));
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        entryB5 = gmVar.B4(gkVarCM4);
                                        if (entryB5 != null) {
                                            entryB5 = null;
                                        } else {
                                            entryB5 = null;
                                        }
                                        if (entryB5 != null) {
                                            gmVar.B0(d6Var2, ((tp) entryB5.getValue()).C);
                                        }
                                    }
                                } else {
                                    dxVarC2 = fVar.C1();
                                    if (dxVarC2 != null) {
                                        lVar2 = dxVarC2.B;
                                    } else {
                                        lVar2 = null;
                                    }
                                    if (lVar2 != null) {
                                        map2 = lVar2;
                                    }
                                    k3Var4 = ktVarB7.CG;
                                    map = map2;
                                    if (k3Var3 == null) {
                                        if (!z8) {
                                            if (p70.q.H(dvVar != null ? (String) dvVar.CG : null, "StreamError")) {
                                            }
                                        }
                                        if (z8) {
                                            str3 = dlVarW.C;
                                            if (str3 == null) {
                                                str3 = "";
                                            }
                                            h4 h4VarBT1117 = gfVar.BT();
                                            d6Var = com.anthropic.claude.conversation.bardhub.sends.b.DS(null, str3, h4VarBT1117 != null ? h4VarBT1117.R : null, null);
                                        } else {
                                            d6Var = new f60.d6(dlVarW.F(), false);
                                        }
                                        bVar = gmVar.CL;
                                        d6Var2 = d6Var;
                                        if (bVar != null) {
                                            d6Var2 = new f60.d6(new f88.ct(bVar, false, 14), d6Var.CG);
                                        }
                                        if (!z8) {
                                            d6Var = d6Var2;
                                        }
                                        gfVar.L.setValue(d6Var);
                                        collectionValues = fVar.BC().values();
                                        if (collectionValues instanceof Collection) {
                                            it = collectionValues.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    tpVar2 = (tp) it.next();
                                                    if (tpVar2.B instanceof tq) {
                                                        if (!p70.q.H(tpVar2.C, str8)) {
                                                            k7 k7VarF11111113 = tpVar2.F();
                                                            if (k7VarF11111113 != null) {
                                                            }
                                                            if (str2 != null ? str2.equals(str7) : false) {
                                                            }
                                                        }
                                                        dxVarC1 = fVar.C1();
                                                        if (dxVarC1 != null) {
                                                            gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                            fVar.G.M(str8, new f84.cl((byte) 9));
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            it = collectionValues.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    tpVar2 = (tp) it.next();
                                                    if (tpVar2.B instanceof tq) {
                                                        if (!p70.q.H(tpVar2.C, str8)) {
                                                            k7 k7VarF11111114 = tpVar2.F();
                                                            if (k7VarF11111114 != null) {
                                                            }
                                                            if (str2 != null ? str2.equals(str7) : false) {
                                                            }
                                                        }
                                                        dxVarC1 = fVar.C1();
                                                        if (dxVarC1 != null) {
                                                            gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                            fVar.G.M(str8, new f84.cl((byte) 9));
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        entryB5 = gmVar.B4(gkVarCM4);
                                        if (entryB5 != null) {
                                            entryB5 = null;
                                        } else {
                                            entryB5 = null;
                                        }
                                        if (entryB5 != null) {
                                            gmVar.B0(d6Var2, ((tp) entryB5.getValue()).C);
                                        }
                                    } else if (z8) {
                                        if (!map.containsKey(new k32.d5(str7))) {
                                            if (f3Var.CP.D) {
                                                tpVar3 = (tp) d98.fq.H(fVar.BC(), k3Var4.B);
                                                if ((tpVar3 != null ? tpVar3.K : null) == null) {
                                                }
                                            }
                                            gmVar.T(ktVarB7, dlVarW, null);
                                        }
                                        if (z8) {
                                            str3 = dlVarW.C;
                                            if (str3 == null) {
                                                str3 = "";
                                            }
                                            h4 h4VarBT1118 = gfVar.BT();
                                            d6Var = com.anthropic.claude.conversation.bardhub.sends.b.DS(null, str3, h4VarBT1118 != null ? h4VarBT1118.R : null, null);
                                        } else {
                                            d6Var = new f60.d6(dlVarW.F(), false);
                                        }
                                        bVar = gmVar.CL;
                                        d6Var2 = d6Var;
                                        if (bVar != null) {
                                            d6Var2 = new f60.d6(new f88.ct(bVar, false, 14), d6Var.CG);
                                        }
                                        if (!z8) {
                                            d6Var = d6Var2;
                                        }
                                        gfVar.L.setValue(d6Var);
                                        collectionValues = fVar.BC().values();
                                        if (collectionValues instanceof Collection) {
                                            it = collectionValues.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    tpVar2 = (tp) it.next();
                                                    if (tpVar2.B instanceof tq) {
                                                        if (!p70.q.H(tpVar2.C, str8)) {
                                                            k7 k7VarF11111115 = tpVar2.F();
                                                            if (k7VarF11111115 != null) {
                                                            }
                                                            if (str2 != null ? str2.equals(str7) : false) {
                                                            }
                                                        }
                                                        dxVarC1 = fVar.C1();
                                                        if (dxVarC1 != null) {
                                                            gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                            fVar.G.M(str8, new f84.cl((byte) 9));
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            it = collectionValues.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    tpVar2 = (tp) it.next();
                                                    if (tpVar2.B instanceof tq) {
                                                        if (!p70.q.H(tpVar2.C, str8)) {
                                                            k7 k7VarF11111116 = tpVar2.F();
                                                            if (k7VarF11111116 != null) {
                                                            }
                                                            if (str2 != null ? str2.equals(str7) : false) {
                                                            }
                                                        }
                                                        dxVarC1 = fVar.C1();
                                                        if (dxVarC1 != null) {
                                                            gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                            fVar.G.M(str8, new f84.cl((byte) 9));
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        entryB5 = gmVar.B4(gkVarCM4);
                                        if (entryB5 != null) {
                                            entryB5 = null;
                                        } else {
                                            entryB5 = null;
                                        }
                                        if (entryB5 != null) {
                                            gmVar.B0(d6Var2, ((tp) entryB5.getValue()).C);
                                        }
                                    } else {
                                        if (!map.containsKey(new k32.d5(str7))) {
                                            if (f3Var.CP.D) {
                                                tpVar3 = (tp) d98.fq.H(fVar.BC(), k3Var4.B);
                                                if ((tpVar3 != null ? tpVar3.K : null) == null) {
                                                }
                                            }
                                            gmVar.T(ktVarB7, dlVarW, null);
                                        }
                                        if (z8) {
                                            str3 = dlVarW.C;
                                            if (str3 == null) {
                                                str3 = "";
                                            }
                                            h4 h4VarBT1119 = gfVar.BT();
                                            d6Var = com.anthropic.claude.conversation.bardhub.sends.b.DS(null, str3, h4VarBT1119 != null ? h4VarBT1119.R : null, null);
                                        } else {
                                            d6Var = new f60.d6(dlVarW.F(), false);
                                        }
                                        bVar = gmVar.CL;
                                        d6Var2 = d6Var;
                                        if (bVar != null) {
                                            d6Var2 = new f60.d6(new f88.ct(bVar, false, 14), d6Var.CG);
                                        }
                                        if (!z8) {
                                            d6Var = d6Var2;
                                        }
                                        gfVar.L.setValue(d6Var);
                                        collectionValues = fVar.BC().values();
                                        if (collectionValues instanceof Collection) {
                                            it = collectionValues.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    tpVar2 = (tp) it.next();
                                                    if (tpVar2.B instanceof tq) {
                                                        if (!p70.q.H(tpVar2.C, str8)) {
                                                            k7 k7VarF11111117 = tpVar2.F();
                                                            if (k7VarF11111117 != null) {
                                                            }
                                                            if (str2 != null ? str2.equals(str7) : false) {
                                                            }
                                                        }
                                                        dxVarC1 = fVar.C1();
                                                        if (dxVarC1 != null) {
                                                            gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                            fVar.G.M(str8, new f84.cl((byte) 9));
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            it = collectionValues.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    tpVar2 = (tp) it.next();
                                                    if (tpVar2.B instanceof tq) {
                                                        if (!p70.q.H(tpVar2.C, str8)) {
                                                            k7 k7VarF11111118 = tpVar2.F();
                                                            if (k7VarF11111118 != null) {
                                                            }
                                                            if (str2 != null ? str2.equals(str7) : false) {
                                                            }
                                                        }
                                                        dxVarC1 = fVar.C1();
                                                        if (dxVarC1 != null) {
                                                            gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                            fVar.G.M(str8, new f84.cl((byte) 9));
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        entryB5 = gmVar.B4(gkVarCM4);
                                        if (entryB5 != null) {
                                            entryB5 = null;
                                        } else {
                                            entryB5 = null;
                                        }
                                        if (entryB5 != null) {
                                            gmVar.B0(d6Var2, ((tp) entryB5.getValue()).C);
                                        }
                                    }
                                }
                            } else {
                                if (z8) {
                                    str3 = dlVarW.C;
                                    if (str3 == null) {
                                        str3 = "";
                                    }
                                    h4 h4VarBT11110 = gfVar.BT();
                                    d6Var = com.anthropic.claude.conversation.bardhub.sends.b.DS(null, str3, h4VarBT11110 != null ? h4VarBT11110.R : null, null);
                                } else {
                                    d6Var = new f60.d6(dlVarW.F(), false);
                                }
                                bVar = gmVar.CL;
                                d6Var2 = d6Var;
                                if (bVar != null) {
                                    d6Var2 = new f60.d6(new f88.ct(bVar, false, 14), d6Var.CG);
                                }
                                if (!z8) {
                                    d6Var = d6Var2;
                                }
                                gfVar.L.setValue(d6Var);
                                collectionValues = fVar.BC().values();
                                if (collectionValues instanceof Collection) {
                                    it = collectionValues.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            tpVar2 = (tp) it.next();
                                            if (tpVar2.B instanceof tq) {
                                                if (!p70.q.H(tpVar2.C, str8)) {
                                                    k7 k7VarF11111119 = tpVar2.F();
                                                    if (k7VarF11111119 != null) {
                                                    }
                                                    if (str2 != null ? str2.equals(str7) : false) {
                                                    }
                                                }
                                                dxVarC1 = fVar.C1();
                                                if (dxVarC1 != null) {
                                                    gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                    fVar.G.M(str8, new f84.cl((byte) 9));
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    it = collectionValues.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            tpVar2 = (tp) it.next();
                                            if (tpVar2.B instanceof tq) {
                                                if (!p70.q.H(tpVar2.C, str8)) {
                                                    k7 k7VarF111111110 = tpVar2.F();
                                                    if (k7VarF111111110 != null) {
                                                    }
                                                    if (str2 != null ? str2.equals(str7) : false) {
                                                    }
                                                }
                                                dxVarC1 = fVar.C1();
                                                if (dxVarC1 != null) {
                                                    gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                    fVar.G.M(str8, new f84.cl((byte) 9));
                                                }
                                            }
                                        }
                                    }
                                }
                                entryB5 = gmVar.B4(gkVarCM4);
                                if (entryB5 != null) {
                                    entryB5 = null;
                                } else {
                                    entryB5 = null;
                                }
                                if (entryB5 != null) {
                                    gmVar.B0(d6Var2, ((tp) entryB5.getValue()).C);
                                }
                            }
                        } else if (ktVarB7 == null) {
                            if (tpVar != null) {
                                if (p70.q.H(dvVar != null ? (String) dvVar.CG : null, "StreamError")) {
                                }
                                if (ktVarB7 != null) {
                                    k3Var = ktVarB7.CG;
                                    if (tpVar != null) {
                                        ss.B0(k3Var.B, hashSet2);
                                    } else {
                                        f89.p.CR(gfVar, kqVar, k3Var.B);
                                    }
                                }
                                gmVar.CN = true;
                            }
                            if (ktVarB7 != null) {
                                k3Var3 = ktVarB7.CF;
                                if (zB) {
                                    dxVarC2 = fVar.C1();
                                    if (dxVarC2 != null) {
                                        lVar2 = dxVarC2.B;
                                    } else {
                                        lVar2 = null;
                                    }
                                    if (lVar2 != null) {
                                        map2 = lVar2;
                                    }
                                    k3Var4 = ktVarB7.CG;
                                    map = map2;
                                    if (k3Var3 == null) {
                                        if (!z8) {
                                            if (p70.q.H(dvVar != null ? (String) dvVar.CG : null, "StreamError")) {
                                            }
                                        }
                                        if (z8) {
                                            str3 = dlVarW.C;
                                            if (str3 == null) {
                                                str3 = "";
                                            }
                                            h4 h4VarBT11111 = gfVar.BT();
                                            d6Var = com.anthropic.claude.conversation.bardhub.sends.b.DS(null, str3, h4VarBT11111 != null ? h4VarBT11111.R : null, null);
                                        } else {
                                            d6Var = new f60.d6(dlVarW.F(), false);
                                        }
                                        bVar = gmVar.CL;
                                        d6Var2 = d6Var;
                                        if (bVar != null) {
                                            d6Var2 = new f60.d6(new f88.ct(bVar, false, 14), d6Var.CG);
                                        }
                                        if (!z8) {
                                            d6Var = d6Var2;
                                        }
                                        gfVar.L.setValue(d6Var);
                                        collectionValues = fVar.BC().values();
                                        if (collectionValues instanceof Collection) {
                                            it = collectionValues.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    tpVar2 = (tp) it.next();
                                                    if (tpVar2.B instanceof tq) {
                                                        if (!p70.q.H(tpVar2.C, str8)) {
                                                            k7 k7VarF111111111 = tpVar2.F();
                                                            if (k7VarF111111111 != null) {
                                                            }
                                                            if (str2 != null ? str2.equals(str7) : false) {
                                                            }
                                                        }
                                                        dxVarC1 = fVar.C1();
                                                        if (dxVarC1 != null) {
                                                            gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                            fVar.G.M(str8, new f84.cl((byte) 9));
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            it = collectionValues.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    tpVar2 = (tp) it.next();
                                                    if (tpVar2.B instanceof tq) {
                                                        if (!p70.q.H(tpVar2.C, str8)) {
                                                            k7 k7VarF111111112 = tpVar2.F();
                                                            if (k7VarF111111112 != null) {
                                                            }
                                                            if (str2 != null ? str2.equals(str7) : false) {
                                                            }
                                                        }
                                                        dxVarC1 = fVar.C1();
                                                        if (dxVarC1 != null) {
                                                            gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                            fVar.G.M(str8, new f84.cl((byte) 9));
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        entryB5 = gmVar.B4(gkVarCM4);
                                        if (entryB5 != null) {
                                            entryB5 = null;
                                        } else {
                                            entryB5 = null;
                                        }
                                        if (entryB5 != null) {
                                            gmVar.B0(d6Var2, ((tp) entryB5.getValue()).C);
                                        }
                                    } else if (z8) {
                                        if (!map.containsKey(new k32.d5(str7))) {
                                            if (f3Var.CP.D) {
                                                tpVar3 = (tp) d98.fq.H(fVar.BC(), k3Var4.B);
                                                if ((tpVar3 != null ? tpVar3.K : null) == null) {
                                                }
                                            }
                                            gmVar.T(ktVarB7, dlVarW, null);
                                        }
                                        if (z8) {
                                            str3 = dlVarW.C;
                                            if (str3 == null) {
                                                str3 = "";
                                            }
                                            h4 h4VarBT11112 = gfVar.BT();
                                            d6Var = com.anthropic.claude.conversation.bardhub.sends.b.DS(null, str3, h4VarBT11112 != null ? h4VarBT11112.R : null, null);
                                        } else {
                                            d6Var = new f60.d6(dlVarW.F(), false);
                                        }
                                        bVar = gmVar.CL;
                                        d6Var2 = d6Var;
                                        if (bVar != null) {
                                            d6Var2 = new f60.d6(new f88.ct(bVar, false, 14), d6Var.CG);
                                        }
                                        if (!z8) {
                                            d6Var = d6Var2;
                                        }
                                        gfVar.L.setValue(d6Var);
                                        collectionValues = fVar.BC().values();
                                        if (collectionValues instanceof Collection) {
                                            it = collectionValues.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    tpVar2 = (tp) it.next();
                                                    if (tpVar2.B instanceof tq) {
                                                        if (!p70.q.H(tpVar2.C, str8)) {
                                                            k7 k7VarF111111113 = tpVar2.F();
                                                            if (k7VarF111111113 != null) {
                                                            }
                                                            if (str2 != null ? str2.equals(str7) : false) {
                                                            }
                                                        }
                                                        dxVarC1 = fVar.C1();
                                                        if (dxVarC1 != null) {
                                                            gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                            fVar.G.M(str8, new f84.cl((byte) 9));
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            it = collectionValues.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    tpVar2 = (tp) it.next();
                                                    if (tpVar2.B instanceof tq) {
                                                        if (!p70.q.H(tpVar2.C, str8)) {
                                                            k7 k7VarF111111114 = tpVar2.F();
                                                            if (k7VarF111111114 != null) {
                                                            }
                                                            if (str2 != null ? str2.equals(str7) : false) {
                                                            }
                                                        }
                                                        dxVarC1 = fVar.C1();
                                                        if (dxVarC1 != null) {
                                                            gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                            fVar.G.M(str8, new f84.cl((byte) 9));
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        entryB5 = gmVar.B4(gkVarCM4);
                                        if (entryB5 != null) {
                                            entryB5 = null;
                                        } else {
                                            entryB5 = null;
                                        }
                                        if (entryB5 != null) {
                                            gmVar.B0(d6Var2, ((tp) entryB5.getValue()).C);
                                        }
                                    } else {
                                        if (!map.containsKey(new k32.d5(str7))) {
                                            if (f3Var.CP.D) {
                                                tpVar3 = (tp) d98.fq.H(fVar.BC(), k3Var4.B);
                                                if ((tpVar3 != null ? tpVar3.K : null) == null) {
                                                }
                                            }
                                            gmVar.T(ktVarB7, dlVarW, null);
                                        }
                                        if (z8) {
                                            str3 = dlVarW.C;
                                            if (str3 == null) {
                                                str3 = "";
                                            }
                                            h4 h4VarBT11113 = gfVar.BT();
                                            d6Var = com.anthropic.claude.conversation.bardhub.sends.b.DS(null, str3, h4VarBT11113 != null ? h4VarBT11113.R : null, null);
                                        } else {
                                            d6Var = new f60.d6(dlVarW.F(), false);
                                        }
                                        bVar = gmVar.CL;
                                        d6Var2 = d6Var;
                                        if (bVar != null) {
                                            d6Var2 = new f60.d6(new f88.ct(bVar, false, 14), d6Var.CG);
                                        }
                                        if (!z8) {
                                            d6Var = d6Var2;
                                        }
                                        gfVar.L.setValue(d6Var);
                                        collectionValues = fVar.BC().values();
                                        if (collectionValues instanceof Collection) {
                                            it = collectionValues.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    tpVar2 = (tp) it.next();
                                                    if (tpVar2.B instanceof tq) {
                                                        if (!p70.q.H(tpVar2.C, str8)) {
                                                            k7 k7VarF111111115 = tpVar2.F();
                                                            if (k7VarF111111115 != null) {
                                                            }
                                                            if (str2 != null ? str2.equals(str7) : false) {
                                                            }
                                                        }
                                                        dxVarC1 = fVar.C1();
                                                        if (dxVarC1 != null) {
                                                            gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                            fVar.G.M(str8, new f84.cl((byte) 9));
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            it = collectionValues.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    tpVar2 = (tp) it.next();
                                                    if (tpVar2.B instanceof tq) {
                                                        if (!p70.q.H(tpVar2.C, str8)) {
                                                            k7 k7VarF111111116 = tpVar2.F();
                                                            if (k7VarF111111116 != null) {
                                                            }
                                                            if (str2 != null ? str2.equals(str7) : false) {
                                                            }
                                                        }
                                                        dxVarC1 = fVar.C1();
                                                        if (dxVarC1 != null) {
                                                            gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                            fVar.G.M(str8, new f84.cl((byte) 9));
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        entryB5 = gmVar.B4(gkVarCM4);
                                        if (entryB5 != null) {
                                            entryB5 = null;
                                        } else {
                                            entryB5 = null;
                                        }
                                        if (entryB5 != null) {
                                            gmVar.B0(d6Var2, ((tp) entryB5.getValue()).C);
                                        }
                                    }
                                } else {
                                    dxVarC2 = fVar.C1();
                                    if (dxVarC2 != null) {
                                        lVar2 = dxVarC2.B;
                                    } else {
                                        lVar2 = null;
                                    }
                                    if (lVar2 != null) {
                                        map2 = lVar2;
                                    }
                                    k3Var4 = ktVarB7.CG;
                                    map = map2;
                                    if (k3Var3 == null) {
                                        if (!z8) {
                                            if (p70.q.H(dvVar != null ? (String) dvVar.CG : null, "StreamError")) {
                                            }
                                        }
                                        if (z8) {
                                            str3 = dlVarW.C;
                                            if (str3 == null) {
                                                str3 = "";
                                            }
                                            h4 h4VarBT11114 = gfVar.BT();
                                            d6Var = com.anthropic.claude.conversation.bardhub.sends.b.DS(null, str3, h4VarBT11114 != null ? h4VarBT11114.R : null, null);
                                        } else {
                                            d6Var = new f60.d6(dlVarW.F(), false);
                                        }
                                        bVar = gmVar.CL;
                                        d6Var2 = d6Var;
                                        if (bVar != null) {
                                            d6Var2 = new f60.d6(new f88.ct(bVar, false, 14), d6Var.CG);
                                        }
                                        if (!z8) {
                                            d6Var = d6Var2;
                                        }
                                        gfVar.L.setValue(d6Var);
                                        collectionValues = fVar.BC().values();
                                        if (collectionValues instanceof Collection) {
                                            it = collectionValues.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    tpVar2 = (tp) it.next();
                                                    if (tpVar2.B instanceof tq) {
                                                        if (!p70.q.H(tpVar2.C, str8)) {
                                                            k7 k7VarF111111117 = tpVar2.F();
                                                            if (k7VarF111111117 != null) {
                                                            }
                                                            if (str2 != null ? str2.equals(str7) : false) {
                                                            }
                                                        }
                                                        dxVarC1 = fVar.C1();
                                                        if (dxVarC1 != null) {
                                                            gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                            fVar.G.M(str8, new f84.cl((byte) 9));
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            it = collectionValues.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    tpVar2 = (tp) it.next();
                                                    if (tpVar2.B instanceof tq) {
                                                        if (!p70.q.H(tpVar2.C, str8)) {
                                                            k7 k7VarF111111118 = tpVar2.F();
                                                            if (k7VarF111111118 != null) {
                                                            }
                                                            if (str2 != null ? str2.equals(str7) : false) {
                                                            }
                                                        }
                                                        dxVarC1 = fVar.C1();
                                                        if (dxVarC1 != null) {
                                                            gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                            fVar.G.M(str8, new f84.cl((byte) 9));
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        entryB5 = gmVar.B4(gkVarCM4);
                                        if (entryB5 != null) {
                                            entryB5 = null;
                                        } else {
                                            entryB5 = null;
                                        }
                                        if (entryB5 != null) {
                                            gmVar.B0(d6Var2, ((tp) entryB5.getValue()).C);
                                        }
                                    } else if (z8) {
                                        if (!map.containsKey(new k32.d5(str7))) {
                                            if (f3Var.CP.D) {
                                                tpVar3 = (tp) d98.fq.H(fVar.BC(), k3Var4.B);
                                                if ((tpVar3 != null ? tpVar3.K : null) == null) {
                                                }
                                            }
                                            gmVar.T(ktVarB7, dlVarW, null);
                                        }
                                        if (z8) {
                                            str3 = dlVarW.C;
                                            if (str3 == null) {
                                                str3 = "";
                                            }
                                            h4 h4VarBT11115 = gfVar.BT();
                                            d6Var = com.anthropic.claude.conversation.bardhub.sends.b.DS(null, str3, h4VarBT11115 != null ? h4VarBT11115.R : null, null);
                                        } else {
                                            d6Var = new f60.d6(dlVarW.F(), false);
                                        }
                                        bVar = gmVar.CL;
                                        d6Var2 = d6Var;
                                        if (bVar != null) {
                                            d6Var2 = new f60.d6(new f88.ct(bVar, false, 14), d6Var.CG);
                                        }
                                        if (!z8) {
                                            d6Var = d6Var2;
                                        }
                                        gfVar.L.setValue(d6Var);
                                        collectionValues = fVar.BC().values();
                                        if (collectionValues instanceof Collection) {
                                            it = collectionValues.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    tpVar2 = (tp) it.next();
                                                    if (tpVar2.B instanceof tq) {
                                                        if (!p70.q.H(tpVar2.C, str8)) {
                                                            k7 k7VarF111111119 = tpVar2.F();
                                                            if (k7VarF111111119 != null) {
                                                            }
                                                            if (str2 != null ? str2.equals(str7) : false) {
                                                            }
                                                        }
                                                        dxVarC1 = fVar.C1();
                                                        if (dxVarC1 != null) {
                                                            gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                            fVar.G.M(str8, new f84.cl((byte) 9));
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            it = collectionValues.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    tpVar2 = (tp) it.next();
                                                    if (tpVar2.B instanceof tq) {
                                                        if (!p70.q.H(tpVar2.C, str8)) {
                                                            k7 k7VarF1111111110 = tpVar2.F();
                                                            if (k7VarF1111111110 != null) {
                                                            }
                                                            if (str2 != null ? str2.equals(str7) : false) {
                                                            }
                                                        }
                                                        dxVarC1 = fVar.C1();
                                                        if (dxVarC1 != null) {
                                                            gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                            fVar.G.M(str8, new f84.cl((byte) 9));
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        entryB5 = gmVar.B4(gkVarCM4);
                                        if (entryB5 != null) {
                                            entryB5 = null;
                                        } else {
                                            entryB5 = null;
                                        }
                                        if (entryB5 != null) {
                                            gmVar.B0(d6Var2, ((tp) entryB5.getValue()).C);
                                        }
                                    } else {
                                        if (!map.containsKey(new k32.d5(str7))) {
                                            if (f3Var.CP.D) {
                                                tpVar3 = (tp) d98.fq.H(fVar.BC(), k3Var4.B);
                                                if ((tpVar3 != null ? tpVar3.K : null) == null) {
                                                }
                                            }
                                            gmVar.T(ktVarB7, dlVarW, null);
                                        }
                                        if (z8) {
                                            str3 = dlVarW.C;
                                            if (str3 == null) {
                                                str3 = "";
                                            }
                                            h4 h4VarBT11116 = gfVar.BT();
                                            d6Var = com.anthropic.claude.conversation.bardhub.sends.b.DS(null, str3, h4VarBT11116 != null ? h4VarBT11116.R : null, null);
                                        } else {
                                            d6Var = new f60.d6(dlVarW.F(), false);
                                        }
                                        bVar = gmVar.CL;
                                        d6Var2 = d6Var;
                                        if (bVar != null) {
                                            d6Var2 = new f60.d6(new f88.ct(bVar, false, 14), d6Var.CG);
                                        }
                                        if (!z8) {
                                            d6Var = d6Var2;
                                        }
                                        gfVar.L.setValue(d6Var);
                                        collectionValues = fVar.BC().values();
                                        if (collectionValues instanceof Collection) {
                                            it = collectionValues.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    tpVar2 = (tp) it.next();
                                                    if (tpVar2.B instanceof tq) {
                                                        if (!p70.q.H(tpVar2.C, str8)) {
                                                            k7 k7VarF1111111111 = tpVar2.F();
                                                            if (k7VarF1111111111 != null) {
                                                            }
                                                            if (str2 != null ? str2.equals(str7) : false) {
                                                            }
                                                        }
                                                        dxVarC1 = fVar.C1();
                                                        if (dxVarC1 != null) {
                                                            gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                            fVar.G.M(str8, new f84.cl((byte) 9));
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            it = collectionValues.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    tpVar2 = (tp) it.next();
                                                    if (tpVar2.B instanceof tq) {
                                                        if (!p70.q.H(tpVar2.C, str8)) {
                                                            k7 k7VarF1111111112 = tpVar2.F();
                                                            if (k7VarF1111111112 != null) {
                                                            }
                                                            if (str2 != null ? str2.equals(str7) : false) {
                                                            }
                                                        }
                                                        dxVarC1 = fVar.C1();
                                                        if (dxVarC1 != null) {
                                                            gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                            fVar.G.M(str8, new f84.cl((byte) 9));
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        entryB5 = gmVar.B4(gkVarCM4);
                                        if (entryB5 != null) {
                                            entryB5 = null;
                                        } else {
                                            entryB5 = null;
                                        }
                                        if (entryB5 != null) {
                                            gmVar.B0(d6Var2, ((tp) entryB5.getValue()).C);
                                        }
                                    }
                                }
                            } else {
                                if (z8) {
                                    str3 = dlVarW.C;
                                    if (str3 == null) {
                                        str3 = "";
                                    }
                                    h4 h4VarBT11117 = gfVar.BT();
                                    d6Var = com.anthropic.claude.conversation.bardhub.sends.b.DS(null, str3, h4VarBT11117 != null ? h4VarBT11117.R : null, null);
                                } else {
                                    d6Var = new f60.d6(dlVarW.F(), false);
                                }
                                bVar = gmVar.CL;
                                d6Var2 = d6Var;
                                if (bVar != null) {
                                    d6Var2 = new f60.d6(new f88.ct(bVar, false, 14), d6Var.CG);
                                }
                                if (!z8) {
                                    d6Var = d6Var2;
                                }
                                gfVar.L.setValue(d6Var);
                                collectionValues = fVar.BC().values();
                                if (collectionValues instanceof Collection) {
                                    it = collectionValues.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            tpVar2 = (tp) it.next();
                                            if (tpVar2.B instanceof tq) {
                                                if (!p70.q.H(tpVar2.C, str8)) {
                                                    k7 k7VarF1111111113 = tpVar2.F();
                                                    if (k7VarF1111111113 != null) {
                                                    }
                                                    if (str2 != null ? str2.equals(str7) : false) {
                                                    }
                                                }
                                                dxVarC1 = fVar.C1();
                                                if (dxVarC1 != null) {
                                                    gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                    fVar.G.M(str8, new f84.cl((byte) 9));
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    it = collectionValues.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            tpVar2 = (tp) it.next();
                                            if (tpVar2.B instanceof tq) {
                                                if (!p70.q.H(tpVar2.C, str8)) {
                                                    k7 k7VarF1111111114 = tpVar2.F();
                                                    if (k7VarF1111111114 != null) {
                                                    }
                                                    if (str2 != null ? str2.equals(str7) : false) {
                                                    }
                                                }
                                                dxVarC1 = fVar.C1();
                                                if (dxVarC1 != null) {
                                                    gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                    fVar.G.M(str8, new f84.cl((byte) 9));
                                                }
                                            }
                                        }
                                    }
                                }
                                entryB5 = gmVar.B4(gkVarCM4);
                                if (entryB5 != null) {
                                    entryB5 = null;
                                } else {
                                    entryB5 = null;
                                }
                                if (entryB5 != null) {
                                    gmVar.B0(d6Var2, ((tp) entryB5.getValue()).C);
                                }
                            }
                        } else {
                            if (tpVar != null) {
                                if (p70.q.H(dvVar != null ? (String) dvVar.CG : null, "StreamError")) {
                                }
                                if (ktVarB7 != null) {
                                    k3Var = ktVarB7.CG;
                                    if (tpVar != null) {
                                        ss.B0(k3Var.B, hashSet2);
                                    } else {
                                        f89.p.CR(gfVar, kqVar, k3Var.B);
                                    }
                                }
                                gmVar.CN = true;
                            }
                            if (ktVarB7 != null) {
                                k3Var3 = ktVarB7.CF;
                                if (zB) {
                                    dxVarC2 = fVar.C1();
                                    if (dxVarC2 != null) {
                                        lVar2 = dxVarC2.B;
                                    } else {
                                        lVar2 = null;
                                    }
                                    if (lVar2 != null) {
                                        map2 = lVar2;
                                    }
                                    k3Var4 = ktVarB7.CG;
                                    map = map2;
                                    if (k3Var3 == null) {
                                        if (!z8) {
                                            if (p70.q.H(dvVar != null ? (String) dvVar.CG : null, "StreamError")) {
                                            }
                                        }
                                        if (z8) {
                                            str3 = dlVarW.C;
                                            if (str3 == null) {
                                                str3 = "";
                                            }
                                            h4 h4VarBT11118 = gfVar.BT();
                                            d6Var = com.anthropic.claude.conversation.bardhub.sends.b.DS(null, str3, h4VarBT11118 != null ? h4VarBT11118.R : null, null);
                                        } else {
                                            d6Var = new f60.d6(dlVarW.F(), false);
                                        }
                                        bVar = gmVar.CL;
                                        d6Var2 = d6Var;
                                        if (bVar != null) {
                                            d6Var2 = new f60.d6(new f88.ct(bVar, false, 14), d6Var.CG);
                                        }
                                        if (!z8) {
                                            d6Var = d6Var2;
                                        }
                                        gfVar.L.setValue(d6Var);
                                        collectionValues = fVar.BC().values();
                                        if (collectionValues instanceof Collection) {
                                            it = collectionValues.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    tpVar2 = (tp) it.next();
                                                    if (tpVar2.B instanceof tq) {
                                                        if (!p70.q.H(tpVar2.C, str8)) {
                                                            k7 k7VarF1111111115 = tpVar2.F();
                                                            if (k7VarF1111111115 != null) {
                                                            }
                                                            if (str2 != null ? str2.equals(str7) : false) {
                                                            }
                                                        }
                                                        dxVarC1 = fVar.C1();
                                                        if (dxVarC1 != null) {
                                                            gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                            fVar.G.M(str8, new f84.cl((byte) 9));
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            it = collectionValues.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    tpVar2 = (tp) it.next();
                                                    if (tpVar2.B instanceof tq) {
                                                        if (!p70.q.H(tpVar2.C, str8)) {
                                                            k7 k7VarF1111111116 = tpVar2.F();
                                                            if (k7VarF1111111116 != null) {
                                                            }
                                                            if (str2 != null ? str2.equals(str7) : false) {
                                                            }
                                                        }
                                                        dxVarC1 = fVar.C1();
                                                        if (dxVarC1 != null) {
                                                            gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                            fVar.G.M(str8, new f84.cl((byte) 9));
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        entryB5 = gmVar.B4(gkVarCM4);
                                        if (entryB5 != null) {
                                            entryB5 = null;
                                        } else {
                                            entryB5 = null;
                                        }
                                        if (entryB5 != null) {
                                            gmVar.B0(d6Var2, ((tp) entryB5.getValue()).C);
                                        }
                                    } else if (z8) {
                                        if (!map.containsKey(new k32.d5(str7))) {
                                            if (f3Var.CP.D) {
                                                tpVar3 = (tp) d98.fq.H(fVar.BC(), k3Var4.B);
                                                if ((tpVar3 != null ? tpVar3.K : null) == null) {
                                                }
                                            }
                                            gmVar.T(ktVarB7, dlVarW, null);
                                        }
                                        if (z8) {
                                            str3 = dlVarW.C;
                                            if (str3 == null) {
                                                str3 = "";
                                            }
                                            h4 h4VarBT11119 = gfVar.BT();
                                            d6Var = com.anthropic.claude.conversation.bardhub.sends.b.DS(null, str3, h4VarBT11119 != null ? h4VarBT11119.R : null, null);
                                        } else {
                                            d6Var = new f60.d6(dlVarW.F(), false);
                                        }
                                        bVar = gmVar.CL;
                                        d6Var2 = d6Var;
                                        if (bVar != null) {
                                            d6Var2 = new f60.d6(new f88.ct(bVar, false, 14), d6Var.CG);
                                        }
                                        if (!z8) {
                                            d6Var = d6Var2;
                                        }
                                        gfVar.L.setValue(d6Var);
                                        collectionValues = fVar.BC().values();
                                        if (collectionValues instanceof Collection) {
                                            it = collectionValues.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    tpVar2 = (tp) it.next();
                                                    if (tpVar2.B instanceof tq) {
                                                        if (!p70.q.H(tpVar2.C, str8)) {
                                                            k7 k7VarF1111111117 = tpVar2.F();
                                                            if (k7VarF1111111117 != null) {
                                                            }
                                                            if (str2 != null ? str2.equals(str7) : false) {
                                                            }
                                                        }
                                                        dxVarC1 = fVar.C1();
                                                        if (dxVarC1 != null) {
                                                            gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                            fVar.G.M(str8, new f84.cl((byte) 9));
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            it = collectionValues.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    tpVar2 = (tp) it.next();
                                                    if (tpVar2.B instanceof tq) {
                                                        if (!p70.q.H(tpVar2.C, str8)) {
                                                            k7 k7VarF1111111118 = tpVar2.F();
                                                            if (k7VarF1111111118 != null) {
                                                            }
                                                            if (str2 != null ? str2.equals(str7) : false) {
                                                            }
                                                        }
                                                        dxVarC1 = fVar.C1();
                                                        if (dxVarC1 != null) {
                                                            gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                            fVar.G.M(str8, new f84.cl((byte) 9));
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        entryB5 = gmVar.B4(gkVarCM4);
                                        if (entryB5 != null) {
                                            entryB5 = null;
                                        } else {
                                            entryB5 = null;
                                        }
                                        if (entryB5 != null) {
                                            gmVar.B0(d6Var2, ((tp) entryB5.getValue()).C);
                                        }
                                    } else {
                                        if (!map.containsKey(new k32.d5(str7))) {
                                            if (f3Var.CP.D) {
                                                tpVar3 = (tp) d98.fq.H(fVar.BC(), k3Var4.B);
                                                if ((tpVar3 != null ? tpVar3.K : null) == null) {
                                                }
                                            }
                                            gmVar.T(ktVarB7, dlVarW, null);
                                        }
                                        if (z8) {
                                            str3 = dlVarW.C;
                                            if (str3 == null) {
                                                str3 = "";
                                            }
                                            h4 h4VarBT111110 = gfVar.BT();
                                            d6Var = com.anthropic.claude.conversation.bardhub.sends.b.DS(null, str3, h4VarBT111110 != null ? h4VarBT111110.R : null, null);
                                        } else {
                                            d6Var = new f60.d6(dlVarW.F(), false);
                                        }
                                        bVar = gmVar.CL;
                                        d6Var2 = d6Var;
                                        if (bVar != null) {
                                            d6Var2 = new f60.d6(new f88.ct(bVar, false, 14), d6Var.CG);
                                        }
                                        if (!z8) {
                                            d6Var = d6Var2;
                                        }
                                        gfVar.L.setValue(d6Var);
                                        collectionValues = fVar.BC().values();
                                        if (collectionValues instanceof Collection) {
                                            it = collectionValues.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    tpVar2 = (tp) it.next();
                                                    if (tpVar2.B instanceof tq) {
                                                        if (!p70.q.H(tpVar2.C, str8)) {
                                                            k7 k7VarF1111111119 = tpVar2.F();
                                                            if (k7VarF1111111119 != null) {
                                                            }
                                                            if (str2 != null ? str2.equals(str7) : false) {
                                                            }
                                                        }
                                                        dxVarC1 = fVar.C1();
                                                        if (dxVarC1 != null) {
                                                            gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                            fVar.G.M(str8, new f84.cl((byte) 9));
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            it = collectionValues.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    tpVar2 = (tp) it.next();
                                                    if (tpVar2.B instanceof tq) {
                                                        if (!p70.q.H(tpVar2.C, str8)) {
                                                            k7 k7VarF11111111110 = tpVar2.F();
                                                            if (k7VarF11111111110 != null) {
                                                            }
                                                            if (str2 != null ? str2.equals(str7) : false) {
                                                            }
                                                        }
                                                        dxVarC1 = fVar.C1();
                                                        if (dxVarC1 != null) {
                                                            gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                            fVar.G.M(str8, new f84.cl((byte) 9));
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        entryB5 = gmVar.B4(gkVarCM4);
                                        if (entryB5 != null) {
                                            entryB5 = null;
                                        } else {
                                            entryB5 = null;
                                        }
                                        if (entryB5 != null) {
                                            gmVar.B0(d6Var2, ((tp) entryB5.getValue()).C);
                                        }
                                    }
                                } else {
                                    dxVarC2 = fVar.C1();
                                    if (dxVarC2 != null) {
                                        lVar2 = dxVarC2.B;
                                    } else {
                                        lVar2 = null;
                                    }
                                    if (lVar2 != null) {
                                        map2 = lVar2;
                                    }
                                    k3Var4 = ktVarB7.CG;
                                    map = map2;
                                    if (k3Var3 == null) {
                                        if (!z8) {
                                            if (p70.q.H(dvVar != null ? (String) dvVar.CG : null, "StreamError")) {
                                            }
                                        }
                                        if (z8) {
                                            str3 = dlVarW.C;
                                            if (str3 == null) {
                                                str3 = "";
                                            }
                                            h4 h4VarBT111111 = gfVar.BT();
                                            d6Var = com.anthropic.claude.conversation.bardhub.sends.b.DS(null, str3, h4VarBT111111 != null ? h4VarBT111111.R : null, null);
                                        } else {
                                            d6Var = new f60.d6(dlVarW.F(), false);
                                        }
                                        bVar = gmVar.CL;
                                        d6Var2 = d6Var;
                                        if (bVar != null) {
                                            d6Var2 = new f60.d6(new f88.ct(bVar, false, 14), d6Var.CG);
                                        }
                                        if (!z8) {
                                            d6Var = d6Var2;
                                        }
                                        gfVar.L.setValue(d6Var);
                                        collectionValues = fVar.BC().values();
                                        if (collectionValues instanceof Collection) {
                                            it = collectionValues.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    tpVar2 = (tp) it.next();
                                                    if (tpVar2.B instanceof tq) {
                                                        if (!p70.q.H(tpVar2.C, str8)) {
                                                            k7 k7VarF11111111111 = tpVar2.F();
                                                            if (k7VarF11111111111 != null) {
                                                            }
                                                            if (str2 != null ? str2.equals(str7) : false) {
                                                            }
                                                        }
                                                        dxVarC1 = fVar.C1();
                                                        if (dxVarC1 != null) {
                                                            gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                            fVar.G.M(str8, new f84.cl((byte) 9));
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            it = collectionValues.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    tpVar2 = (tp) it.next();
                                                    if (tpVar2.B instanceof tq) {
                                                        if (!p70.q.H(tpVar2.C, str8)) {
                                                            k7 k7VarF11111111112 = tpVar2.F();
                                                            if (k7VarF11111111112 != null) {
                                                            }
                                                            if (str2 != null ? str2.equals(str7) : false) {
                                                            }
                                                        }
                                                        dxVarC1 = fVar.C1();
                                                        if (dxVarC1 != null) {
                                                            gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                            fVar.G.M(str8, new f84.cl((byte) 9));
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        entryB5 = gmVar.B4(gkVarCM4);
                                        if (entryB5 != null) {
                                            entryB5 = null;
                                        } else {
                                            entryB5 = null;
                                        }
                                        if (entryB5 != null) {
                                            gmVar.B0(d6Var2, ((tp) entryB5.getValue()).C);
                                        }
                                    } else if (z8) {
                                        if (!map.containsKey(new k32.d5(str7))) {
                                            if (f3Var.CP.D) {
                                                tpVar3 = (tp) d98.fq.H(fVar.BC(), k3Var4.B);
                                                if ((tpVar3 != null ? tpVar3.K : null) == null) {
                                                }
                                            }
                                            gmVar.T(ktVarB7, dlVarW, null);
                                        }
                                        if (z8) {
                                            str3 = dlVarW.C;
                                            if (str3 == null) {
                                                str3 = "";
                                            }
                                            h4 h4VarBT111112 = gfVar.BT();
                                            d6Var = com.anthropic.claude.conversation.bardhub.sends.b.DS(null, str3, h4VarBT111112 != null ? h4VarBT111112.R : null, null);
                                        } else {
                                            d6Var = new f60.d6(dlVarW.F(), false);
                                        }
                                        bVar = gmVar.CL;
                                        d6Var2 = d6Var;
                                        if (bVar != null) {
                                            d6Var2 = new f60.d6(new f88.ct(bVar, false, 14), d6Var.CG);
                                        }
                                        if (!z8) {
                                            d6Var = d6Var2;
                                        }
                                        gfVar.L.setValue(d6Var);
                                        collectionValues = fVar.BC().values();
                                        if (collectionValues instanceof Collection) {
                                            it = collectionValues.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    tpVar2 = (tp) it.next();
                                                    if (tpVar2.B instanceof tq) {
                                                        if (!p70.q.H(tpVar2.C, str8)) {
                                                            k7 k7VarF11111111113 = tpVar2.F();
                                                            if (k7VarF11111111113 != null) {
                                                            }
                                                            if (str2 != null ? str2.equals(str7) : false) {
                                                            }
                                                        }
                                                        dxVarC1 = fVar.C1();
                                                        if (dxVarC1 != null) {
                                                            gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                            fVar.G.M(str8, new f84.cl((byte) 9));
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            it = collectionValues.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    tpVar2 = (tp) it.next();
                                                    if (tpVar2.B instanceof tq) {
                                                        if (!p70.q.H(tpVar2.C, str8)) {
                                                            k7 k7VarF11111111114 = tpVar2.F();
                                                            if (k7VarF11111111114 != null) {
                                                            }
                                                            if (str2 != null ? str2.equals(str7) : false) {
                                                            }
                                                        }
                                                        dxVarC1 = fVar.C1();
                                                        if (dxVarC1 != null) {
                                                            gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                            fVar.G.M(str8, new f84.cl((byte) 9));
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        entryB5 = gmVar.B4(gkVarCM4);
                                        if (entryB5 != null) {
                                            entryB5 = null;
                                        } else {
                                            entryB5 = null;
                                        }
                                        if (entryB5 != null) {
                                            gmVar.B0(d6Var2, ((tp) entryB5.getValue()).C);
                                        }
                                    } else {
                                        if (!map.containsKey(new k32.d5(str7))) {
                                            if (f3Var.CP.D) {
                                                tpVar3 = (tp) d98.fq.H(fVar.BC(), k3Var4.B);
                                                if ((tpVar3 != null ? tpVar3.K : null) == null) {
                                                }
                                            }
                                            gmVar.T(ktVarB7, dlVarW, null);
                                        }
                                        if (z8) {
                                            str3 = dlVarW.C;
                                            if (str3 == null) {
                                                str3 = "";
                                            }
                                            h4 h4VarBT111113 = gfVar.BT();
                                            d6Var = com.anthropic.claude.conversation.bardhub.sends.b.DS(null, str3, h4VarBT111113 != null ? h4VarBT111113.R : null, null);
                                        } else {
                                            d6Var = new f60.d6(dlVarW.F(), false);
                                        }
                                        bVar = gmVar.CL;
                                        d6Var2 = d6Var;
                                        if (bVar != null) {
                                            d6Var2 = new f60.d6(new f88.ct(bVar, false, 14), d6Var.CG);
                                        }
                                        if (!z8) {
                                            d6Var = d6Var2;
                                        }
                                        gfVar.L.setValue(d6Var);
                                        collectionValues = fVar.BC().values();
                                        if (collectionValues instanceof Collection) {
                                            it = collectionValues.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    tpVar2 = (tp) it.next();
                                                    if (tpVar2.B instanceof tq) {
                                                        if (!p70.q.H(tpVar2.C, str8)) {
                                                            k7 k7VarF11111111115 = tpVar2.F();
                                                            if (k7VarF11111111115 != null) {
                                                            }
                                                            if (str2 != null ? str2.equals(str7) : false) {
                                                            }
                                                        }
                                                        dxVarC1 = fVar.C1();
                                                        if (dxVarC1 != null) {
                                                            gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                            fVar.G.M(str8, new f84.cl((byte) 9));
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            it = collectionValues.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    tpVar2 = (tp) it.next();
                                                    if (tpVar2.B instanceof tq) {
                                                        if (!p70.q.H(tpVar2.C, str8)) {
                                                            k7 k7VarF11111111116 = tpVar2.F();
                                                            if (k7VarF11111111116 != null) {
                                                            }
                                                            if (str2 != null ? str2.equals(str7) : false) {
                                                            }
                                                        }
                                                        dxVarC1 = fVar.C1();
                                                        if (dxVarC1 != null) {
                                                            gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                            fVar.G.M(str8, new f84.cl((byte) 9));
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        entryB5 = gmVar.B4(gkVarCM4);
                                        if (entryB5 != null) {
                                            entryB5 = null;
                                        } else {
                                            entryB5 = null;
                                        }
                                        if (entryB5 != null) {
                                            gmVar.B0(d6Var2, ((tp) entryB5.getValue()).C);
                                        }
                                    }
                                }
                            } else {
                                if (z8) {
                                    str3 = dlVarW.C;
                                    if (str3 == null) {
                                        str3 = "";
                                    }
                                    h4 h4VarBT111114 = gfVar.BT();
                                    d6Var = com.anthropic.claude.conversation.bardhub.sends.b.DS(null, str3, h4VarBT111114 != null ? h4VarBT111114.R : null, null);
                                } else {
                                    d6Var = new f60.d6(dlVarW.F(), false);
                                }
                                bVar = gmVar.CL;
                                d6Var2 = d6Var;
                                if (bVar != null) {
                                    d6Var2 = new f60.d6(new f88.ct(bVar, false, 14), d6Var.CG);
                                }
                                if (!z8) {
                                    d6Var = d6Var2;
                                }
                                gfVar.L.setValue(d6Var);
                                collectionValues = fVar.BC().values();
                                if (collectionValues instanceof Collection) {
                                    it = collectionValues.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            tpVar2 = (tp) it.next();
                                            if (tpVar2.B instanceof tq) {
                                                if (!p70.q.H(tpVar2.C, str8)) {
                                                    k7 k7VarF11111111117 = tpVar2.F();
                                                    if (k7VarF11111111117 != null) {
                                                    }
                                                    if (str2 != null ? str2.equals(str7) : false) {
                                                    }
                                                }
                                                dxVarC1 = fVar.C1();
                                                if (dxVarC1 != null) {
                                                    gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                    fVar.G.M(str8, new f84.cl((byte) 9));
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    it = collectionValues.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            tpVar2 = (tp) it.next();
                                            if (tpVar2.B instanceof tq) {
                                                if (!p70.q.H(tpVar2.C, str8)) {
                                                    k7 k7VarF11111111118 = tpVar2.F();
                                                    if (k7VarF11111111118 != null) {
                                                    }
                                                    if (str2 != null ? str2.equals(str7) : false) {
                                                    }
                                                }
                                                dxVarC1 = fVar.C1();
                                                if (dxVarC1 != null) {
                                                    gfVar.K.setValue(p52.bs.B9(gfVar.K(), new k32.d5(str8)));
                                                    fVar.G.M(str8, new f84.cl((byte) 9));
                                                }
                                            }
                                        }
                                    }
                                }
                                entryB5 = gmVar.B4(gkVarCM4);
                                if (entryB5 != null) {
                                    entryB5 = null;
                                } else {
                                    entryB5 = null;
                                }
                                if (entryB5 != null) {
                                    gmVar.B0(d6Var2, ((tp) entryB5.getValue()).C);
                                }
                            }
                        }
                    }
                }
                if (zW2) {
                    gmVar.B9(gkVarCM4, false, false);
                    return true;
                }
            }
        } else {
            if (i == 131) {
                gmVar.CK = blVar.B();
                return true;
            }
            if (i == 137) {
                gmVar.B2();
                return true;
            }
            if (i == 149) {
                gmVar.K1 = true;
                gmVar.K3 = false;
                return true;
            }
            if (i == 162) {
                String strL = blVar.L();
                tp tpVar6 = (tp) d98.fq.H(fVar.BC(), strL);
                if (!((tpVar6 != null ? tpVar6.BJ : null) instanceof f60.d4)) {
                    g04.b8.B9(gfVar, strL, cjVar.K());
                    return true;
                }
            } else if (i == 33) {
                String strL2 = blVar.L();
                dp dpVar2 = cjVar.Z;
                tp tpVar7 = (tp) d98.fq.H(((gf) dpVar2.CG).B.BC(), strL2);
                if (tpVar7 != null && (k7VarF2 = tpVar7.F()) != null && k7VarF2.K2) {
                    dpVar2.CJ = strL2;
                }
                p83.j jVarC10 = fVar.C9();
                ListIterator listIterator2 = jVarC10.listIterator(((p52.b) jVarC10).B());
                while (true) {
                    objPrevious2 = null;
                    if (!listIterator2.hasPrevious()) {
                        break;
                    }
                    objPrevious2 = listIterator2.previous();
                    f88.kw kwVar2 = (f88.kw) objPrevious2;
                    if (kwVar2 instanceof kt) {
                        kt ktVar3 = (kt) kwVar2;
                        m0 m0Var = ktVar3.KB;
                        m0Var.getClass();
                        if (!(m0Var instanceof ks) && p70.q.H(ktVar3.CG.B, strL2)) {
                            break;
                        }
                    }
                }
                kt ktVar4 = (kt) objPrevious2;
                gmVar.CP = strL2;
                hashSet.add(new k32.d5(strL2));
                p52.b7.BF(hashSet, new gl(gmVar, b), false);
                f89.p.CQ(gfVar, new f53.d4(strL2, (byte) 13));
                if (p70.q.H(ktVar4 != null ? ktVar4.KB : null, lw.CH)) {
                    f89.p.BQ(gfVar, strL2, null, null, false, (14 & 16) == 0, false);
                    return true;
                }
            } else if (i == 34) {
                gk gkVarCM5 = CM(blVar);
                dl dlVarW2 = W(blVar, th);
                String str15 = dlVarW2.C;
                kt ktVarB8 = gmVar.B7(gkVarCM5);
                if (ktVarB8 == null) {
                    ktVarB8 = gmVar.B8(gkVarCM5);
                }
                if (ktVarB8 != null) {
                    ClaudeApiError$OtherApiError claudeApiError$OtherApiErrorH = f70.bw.H(str15, dlVarW2.K, null, 12);
                    if (dlVarW2.D != null || str15 == null) {
                        claudeApiError$OtherApiErrorH = null;
                    }
                    gmVar.T(ktVarB8, dlVarW2, claudeApiError$OtherApiErrorH);
                    return true;
                }
            } else {
                if (i != 140) {
                    if (i != 141) {
                        return false;
                    }
                    fVar.G.M(blVar.L(), new f84.cl((byte) 9));
                    return true;
                }
                dl dlVarW3 = blVar.B() ? W(blVar, th) : null;
                boolean z11 = dlVarW3 != null;
                kv kvVarDS = fVar.DS();
                if (kvVarDS != null) {
                    if (!gmVar.CJ && !gmVar.K3 && !z11) {
                        kvVarDS = null;
                    }
                    if (kvVarDS != null) {
                        if (gmVar.K1) {
                            p83.l lVarBC = fVar.BC();
                            p51.k kVar = gmVar.K0;
                            String str16 = null;
                            if (kVar != null && (d5Var = (k32.d5) kVar.CF) != null) {
                                str16 = d5Var.B;
                            }
                            tp tpVar8 = (tp) lVarBC.get(str16 != null ? new k32.d5(str16) : null);
                            if (tpVar8 != null && tpVar8.BF == 1) {
                                gmVar.B5(false);
                            }
                        } else {
                            gmVar.K0 = null;
                            g04.b8.BQ(gfVar, kvVarDS.D);
                            if (!z11) {
                                g59.b2 b2VarBF = g04.b.BF("status", gfVar.J());
                                g59.b2 b2VarBC = g04.b.BC("target", kvVarDS.C ? new g59.m("turn") : new g59.m("reply"));
                                String str17 = kvVarDS.B;
                                if (str17 == null) {
                                    str17 = null;
                                }
                                f60.b1.C(gfVar, "hub stop timed out", b2VarBF, b2VarBC, g04.b.BC("reply", str17 != null ? new g59.m(str17) : null));
                            }
                        }
                    }
                }
                gmVar.K3 = false;
                if (dlVarW3 != null) {
                    cjVar.C(new f60.dk(dlVarW3.C()));
                    return true;
                }
            }
        }
        return true;
    }

    public static final f88.b8 CK(bl blVar) {
        switch (blVar.P()) {
            case 0:
                return f88.b8.CF;
            case 1:
                return f88.b8.CG;
            case 2:
                return f88.b8.CH;
            case 3:
                return f88.b8.CJ;
            case 4:
                return f88.b8.CK;
            case 5:
                return f88.b8.CL;
            case 6:
                return f88.b8.CM;
            case 7:
                return f88.b8.CN;
            case 8:
                return f88.b8.CP;
            case 9:
                return f88.b8.JX;
            case 10:
                return f88.b8.K2;
            case 11:
                return f88.b8.JZ;
            case 12:
                return f88.b8.K0;
            default:
                return f88.b8.K1;
        }
    }

    public static final t7 CL(bl blVar) {
        int iP = blVar.P();
        if (iP == 0) {
            return t7.CF;
        }
        if (iP == 1) {
            return t7.CG;
        }
        if (iP == 2) {
            return t7.CH;
        }
        if (iP != 3) {
            return iP != 4 ? t7.CK : t7.CL;
        }
        return t7.CJ;
    }

    public static final gk CM(bl blVar) {
        return new gk(blVar.L(), blVar.L());
    }

    public static final f88.dz CN(bl blVar) {
        switch (blVar.P()) {
            case 0:
                return f88.dz.CN;
            case 1:
                return f88.dz.CF;
            case 2:
                return f88.dz.CL;
            case 3:
                return f88.dz.CM;
            case 4:
                return f88.dz.JZ;
            case 5:
                return f88.dz.CP;
            case 6:
                return f88.dz.K1;
            case 7:
                return f88.dz.K2;
            case 8:
                return f88.dz.K3;
            case 9:
                return f88.dz.K4;
            case 10:
                return f88.dz.K6;
            case 11:
                return f88.dz.K8;
            case 12:
                return f88.dz.K7;
            case 13:
                return f88.dz.K0;
            case 14:
                return f88.dz.K9;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                return f88.dz.KG;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                return f88.dz.KF;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                return f88.dz.K5;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                return f88.dz.KD;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                return f88.dz.KC;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
            default:
                return f88.dz.KH;
            case 21:
                return f88.dz.CH;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                return f88.dz.CG;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                return f88.dz.JX;
            case 24:
                return f88.dz.CJ;
            case 25:
                return f88.dz.CK;
            case 26:
                return f88.dz.KB;
        }
    }

    public static final vl CP(bl blVar) {
        vk vkVar;
        int iP = blVar.P();
        if (iP == 0) {
            vkVar = vk.CF;
        } else if (iP != 1) {
            vkVar = iP != 2 ? vk.CH : vk.CG;
        } else {
            vkVar = vk.CJ;
        }
        String strV = k33.t.V(blVar.L());
        if (strV != null) {
            return new vl(vkVar, strV);
        }
        return null;
    }

    public static final jr D(bl blVar) {
        int iP = blVar.P();
        if (iP == 0) {
            return jr.CM;
        }
        if (iP == 1) {
            return jr.CF;
        }
        if (iP == 2) {
            return jr.CG;
        }
        if (iP == 3) {
            return jr.CH;
        }
        if (iP != 4) {
            return iP != 5 ? jr.CL : jr.CK;
        }
        return jr.CJ;
    }

    /* JADX WARN: Code duplicated, block: B:98:0x024f  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v7, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v0, types: [p52.b9] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v19, types: [java.util.ArrayList] */
    public static final mb F(bl blVar) {
        mb gVar;
        k27.l lVar;
        md mdVar;
        if (blVar.B()) {
            int iP = blVar.P();
            if (iP == 0) {
                gVar = new mb.g(blVar.L());
            } else if (iP != 1) {
                ?? arrayList = p52.b9.CF;
                if (iP == 2) {
                    int iD = blVar.D();
                    if (iD != 0) {
                        arrayList = new ArrayList(iD);
                        do {
                            int iP2 = blVar.P();
                            if (iP2 != 0) {
                                lVar = iP2 != 1 ? k27.l.EDIT_ENVIRONMENT : k27.l.MANAGE_CONNECTORS;
                            } else {
                                lVar = k27.l.CONNECT_GITHUB;
                            }
                            arrayList.add(lVar);
                            iD--;
                        } while (iD > 0);
                    }
                    gVar = new mb.d(arrayList, false);
                } else if (iP == 3) {
                    gVar = new mb.f(blVar.L(), blVar.L(), blVar.L(), blVar.M(), blVar.B(), blVar.B(), blVar.B(), blVar.B(), blVar.L(), blVar.L());
                } else if (iP != 4) {
                    String strL = blVar.L();
                    int iD2 = blVar.D();
                    ?? arrayList2 = arrayList;
                    if (iD2 != 0) {
                        arrayList2 = new ArrayList(iD2);
                        do {
                            String strL2 = blVar.L();
                            int iD3 = blVar.D();
                            ?? arrayList3 = arrayList;
                            if (iD3 != 0) {
                                arrayList3 = new ArrayList(iD3);
                                do {
                                    String strL3 = blVar.L();
                                    String strL4 = blVar.L();
                                    int iG = (int) blVar.G();
                                    int iP3 = blVar.P();
                                    if (iP3 != 0) {
                                        mdVar = iP3 != 1 ? md.CH : md.CG;
                                    } else {
                                        mdVar = md.CF;
                                    }
                                    Long lValueOf = null;
                                    if (blVar.B()) {
                                        long jF = p72.c.F(blVar.F() * 1000000.0d);
                                        long j = jF / 1000;
                                        if ((jF ^ 1000) < 0 && 1000 * j != jF) {
                                            j--;
                                        }
                                        lValueOf = Long.valueOf(j + 978307200000L);
                                    }
                                    arrayList3.add(new mb.h.c(strL3, strL4, iG, mdVar, lValueOf, blVar.K()));
                                    iD3--;
                                } while (iD3 > 0);
                            }
                            arrayList2.add(new mb.h.d(strL2, arrayList3));
                            iD2--;
                        } while (iD2 > 0);
                    }
                    mb.h.C0020h c0020h = null;
                    if (blVar.B()) {
                        String strL5 = blVar.L();
                        int iD4 = blVar.D();
                        ?? arrayList4 = arrayList;
                        if (iD4 != 0) {
                            arrayList4 = new ArrayList(iD4);
                            do {
                                arrayList4.add(new mb.h.b(blVar.L(), blVar.L(), blVar.L(), blVar.L()));
                                iD4--;
                            } while (iD4 > 0);
                        }
                        mb.h.f fVar = null;
                        if (blVar.B()) {
                            mb.h.g gVar2 = new mb.h.g(blVar.L(), blVar.M());
                            int iD5 = blVar.D();
                            if (iD5 != 0) {
                                arrayList = new ArrayList(iD5);
                                do {
                                    arrayList.add(new mb.h.g(blVar.L(), blVar.M()));
                                    iD5--;
                                } while (iD5 > 0);
                            }
                            fVar = new mb.h.f(gVar2, arrayList, blVar.B() ? new mb.h.g(blVar.L(), blVar.M()) : null);
                        }
                        c0020h = new mb.h.C0020h(strL5, arrayList4, fVar, blVar.L());
                    }
                    if (arrayList2.isEmpty() && c0020h == null) {
                        gVar = null;
                    } else {
                        gVar = new mb.h(strL, arrayList2, c0020h);
                    }
                } else {
                    String strL6 = blVar.L();
                    String strL7 = blVar.L();
                    String strL8 = blVar.L();
                    String strL9 = blVar.L();
                    int iD6 = blVar.D();
                    ?? arrayList5 = arrayList;
                    if (iD6 != 0) {
                        arrayList5 = new ArrayList(iD6);
                        do {
                            arrayList5.add(new mb.c.d(bp.B(blVar), (float) blVar.F()));
                            iD6--;
                        } while (iD6 > 0);
                    }
                    int iD7 = blVar.D();
                    ?? arrayList6 = arrayList;
                    if (iD7 != 0) {
                        arrayList6 = new ArrayList(iD7);
                        do {
                            arrayList6.add(new mb.c.C0019c(blVar.L(), bp.B(blVar), blVar.L(), blVar.L()));
                            iD7--;
                        } while (iD7 > 0);
                    }
                    int iD8 = blVar.D();
                    ?? r10 = arrayList;
                    if (iD8 != 0) {
                        ArrayList arrayList7 = new ArrayList(iD8);
                        do {
                            String strL10 = blVar.L();
                            String strL11 = blVar.L();
                            boolean zB = blVar.B();
                            int iD9 = blVar.D();
                            ?? arrayList8 = arrayList;
                            if (iD9 != 0) {
                                arrayList8 = new ArrayList(iD9);
                                do {
                                    arrayList8.add(new p51.k(blVar.L(), blVar.L()));
                                    iD9--;
                                } while (iD9 > 0);
                            }
                            arrayList7.add(new mb.c.b(strL10, strL11, arrayList8, zB));
                            iD8--;
                        } while (iD8 > 0);
                        r10 = arrayList7;
                    }
                    gVar = new mb.c(strL6, strL7, strL8, strL9, arrayList5, arrayList6, r10);
                }
            } else {
                gVar = new mb.j(blVar.L(), blVar.L());
            }
        } else {
            gVar = null;
        }
        return gVar == null ? blVar.B() ? new mb.b(blVar.L(), blVar.L(), blVar.B(), blVar.L(), blVar.L()) : null : gVar;
    }

    public static final q3.b G(bl blVar) {
        return new q3.b(blVar.K(), blVar.B(), blVar.B() ? Double.valueOf(blVar.F()) : null, blVar.B() ? Double.valueOf(blVar.F()) : null);
    }

    public static final f88.c6 H(bl blVar) {
        f88.c5 c2Var;
        String strL = blVar.L();
        String strK = blVar.K();
        int iP = blVar.P();
        if (iP == 0) {
            c2Var = f88.c1.CH;
        } else if (iP == 1) {
            c2Var = f88.c3.CH;
        } else if (iP == 2) {
            c2Var = new f88.c2(new f88.bz(B7(blVar), blVar.B() ? new f88.bx(blVar.G(), blVar.G()) : null, blVar.B() ? Long.valueOf(C6(blVar)) : null));
        } else if (iP != 3) {
            c2Var = f88.c4.CH;
        } else {
            int iP2 = blVar.P();
            int i = 4;
            if (iP2 != 0) {
                i = 1;
                if (iP2 != 1) {
                    i = 3;
                    if (iP2 == 2) {
                        i = 2;
                    }
                }
            }
            c2Var = new f88.c0(i, blVar.B() ? Long.valueOf(C6(blVar)) : null, B7(blVar));
        }
        return new f88.c6(strL, strK, c2Var, blVar.B(), blVar.M());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v3, types: [p52.b9] */
    public static final c85.b J(bl blVar) {
        c91.bp cwVar;
        String strK = blVar.K();
        String strK2 = blVar.K();
        ?? arrayList = 0;
        if (blVar.B()) {
            int iD = blVar.D();
            if (iD == 0) {
                arrayList = p52.b9.CF;
            } else {
                arrayList = new ArrayList(iD);
                do {
                    String strK3 = blVar.K();
                    String strK4 = blVar.K();
                    String strK5 = blVar.K();
                    String strK6 = blVar.K();
                    f88.z zVar = f.B;
                    arrayList.add(new c85.c(strK3, strK4, strK5, strK6));
                    iD--;
                } while (iD > 0);
            }
        }
        String strK7 = blVar.K();
        f88.z zVar2 = f.B;
        int iP = blVar.P();
        if (iP == 0) {
            String strK8 = blVar.K();
            String strK9 = blVar.K();
            String strK10 = blVar.K();
            if (strK8 == null) {
                strK8 = "";
            }
            cwVar = new c91.cw(strK9, strK10, strK8);
        } else if (iP != 1) {
            cwVar = null;
            if (iP == 2) {
                cwVar = new c91.q(blVar.L(), blVar.K());
            }
        } else {
            cwVar = new c91.n(blVar.K(), blVar.K(), blVar.K());
        }
        return new c85.b(strK, strK2, arrayList, Boolean.valueOf(blVar.B()), blVar.H(), blVar.H(), strK7, null, cwVar);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0039 A[EDGE_INSN: B:14:0x0039->B:15:0x003a BREAK  A[LOOP:0: B:6:0x001e->B:12:0x0032]] */
    public static final f88.cx K(bl blVar) {
        String strL = blVar.L();
        String strL2 = blVar.L();
        boolean zB = blVar.B();
        if (!p79.b5.C5(strL2, "/", false)) {
            strL2 = null;
            break;
        }
        int i = 0;
        if (!p79.b5.C5(strL2, "//", false)) {
            while (true) {
                if (i >= strL2.length()) {
                    k26.b8.B(strL2);
                    break;
                }
                char cCharAt = strL2.charAt(i);
                if (cCharAt == '\\' || Character.isISOControl(cCharAt)) {
                    strL2 = null;
                    break;
                }
                i++;
            }
        } else {
            strL2 = null;
            break;
        }
        if (strL2 == null || !f70.bw.D(k26.b8.C(strL2)) || p79.x.D1(strL)) {
            return null;
        }
        return new f88.cx(strL, strL2, zB ? 1 : 0);
    }

    public static final d89.fk L(bl blVar) {
        Long lB7 = B7(blVar);
        Long lB8 = B7(blVar);
        String strK = blVar.K();
        String strK2 = blVar.K();
        boolean zB = blVar.B();
        boolean zB2 = blVar.B();
        f80.d dVarN = N(blVar);
        String strK3 = blVar.K();
        d89.fk fkVar = new d89.fk();
        fkVar.D = lB7;
        fkVar.F = lB8;
        fkVar.G = strK;
        fkVar.H = strK2;
        fkVar.B = zB;
        fkVar.C = zB2;
        fkVar.J = dVarN;
        fkVar.K = strK3;
        return fkVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r4v2, types: [p52.b9] */
    public static final f88.f0 M(bl blVar) {
        ?? arrayList;
        f88.cl ckVar;
        int iD = blVar.D();
        if (iD == 0) {
            arrayList = p52.b9.CF;
        } else {
            arrayList = new ArrayList(iD);
            do {
                arrayList.add(CN(blVar));
                iD--;
            } while (iD > 0);
        }
        int iP = blVar.P();
        if (iP != 0) {
            ckVar = null;
            if (iP == 1) {
                ckVar = new f88.ck(blVar.L(), blVar.B());
            }
        } else {
            ckVar = f88.cj.CH;
        }
        return new f88.f0(p83.b.G(arrayList), ckVar, blVar.B() ? CP(blVar) : null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r9v2, types: [p52.b9] */
    public static final f80.d N(bl blVar) {
        String str;
        ?? arrayList;
        int iP = blVar.P();
        if (iP != 0) {
            str = null;
            if (iP == 1) {
                str = "light";
            }
        } else {
            str = "advanced";
        }
        String strK = blVar.K();
        String strK2 = blVar.K();
        int iD = blVar.D();
        if (iD == 0) {
            arrayList = p52.b9.CF;
        } else {
            arrayList = new ArrayList(iD);
            do {
                arrayList.add(new p51.k(new k32.d3(blVar.L()), Boolean.valueOf(blVar.B())));
                iD--;
            } while (iD > 0);
        }
        Boolean boolBX = BX(blVar);
        kx kxVarBB = BB(blVar);
        int iP2 = blVar.P();
        String str2 = null;
        if (iP2 != 0) {
            str2 = iP2 != 1 ? "disabled" : "enabled";
        }
        p51.k kVar = null;
        if (blVar.B()) {
            String strL = blVar.L();
            c89.cp cpVarB = b1.B(C3(blVar), B5(blVar), B5(blVar), null);
            if (cpVarB != null) {
                kVar = new p51.k(new k32.d5(strL), cpVarB);
            }
        }
        List listC0 = C0(blVar);
        boolean zB = blVar.B();
        boolean zB2 = blVar.B();
        Boolean boolBX2 = BX(blVar);
        Boolean boolBX3 = BX(blVar);
        Map mapBQ = zB2 ? p52.bk.BQ(arrayList) : null;
        if (strK == null) {
            strK = null;
        }
        if (strK2 == null) {
            strK2 = null;
        }
        c84.k kVar2 = new c84.k(mapBQ, boolBX2, boolBX, str, strK, strK2, boolBX3, str2);
        if (!zB) {
            kVar2 = null;
        }
        return new f80.d(kVar2, kxVarBB, listC0, kVar);
    }

    public static final qh P(bl blVar) {
        qg qgVar;
        String strV;
        String strL = blVar.L();
        int iP = blVar.P();
        if (iP != 0) {
            qgVar = iP != 1 ? qg.CH : qg.CG;
        } else {
            qgVar = qg.CF;
        }
        String strL2 = blVar.L();
        String strL3 = blVar.L();
        int iP2 = blVar.P();
        c84.c1 c1Var = null;
        if (iP2 != 0) {
            c1Var = iP2 != 1 ? c84.c1.CG : c84.c1.CF;
        }
        if (blVar.B()) {
            Iterator it = p52.v.T(blVar.L(), blVar.L()).iterator();
            while (it.hasNext()) {
                strV = k33.t.V((String) it.next());
                if (strV == null || k33.t.H(strV)) {
                    strV = null;
                }
                if (strV != null) {
                }
            }
            strV = null;
        } else {
            strV = null;
        }
        return new qh(strL, strL2, b0.D(strL3), c1Var, blVar.K(), blVar.K(), qgVar, strV);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v2, types: [p52.b9] */
    public static final qs.b Q(bl blVar) {
        ?? arrayList;
        qt qtVar;
        int iG = (int) blVar.G();
        int iG2 = (int) blVar.G();
        int iG3 = (int) blVar.G();
        int iG4 = (int) blVar.G();
        int iD = blVar.D();
        if (iD == 0) {
            arrayList = p52.b9.CF;
        } else {
            arrayList = new ArrayList(iD);
            do {
                int iP = blVar.P();
                if (iP != 0) {
                    qtVar = iP != 1 ? qt.CG : qt.CF;
                } else {
                    qtVar = qt.CH;
                }
                arrayList.add(new qs.c(qtVar, blVar.L()));
                iD--;
            } while (iD > 0);
        }
        return new qs.b(iG, iG2, iG3, iG4, arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v2, types: [p52.b9] */
    public static final f88.fd R(bl blVar) {
        ?? arrayList;
        String strL = blVar.L();
        String strK = blVar.K();
        String strL2 = blVar.B() ? blVar.L() : null;
        int iD = blVar.D();
        if (iD == 0) {
            arrayList = p52.b9.CF;
        } else {
            arrayList = new ArrayList(iD);
            do {
                arrayList.add(new f88.fd.b(blVar.L(), blVar.K(), blVar.K()));
                iD--;
            } while (iD > 0);
        }
        return new f88.fd(strL, strK, strL2, blVar.K(), (List) arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.util.ArrayList] */
    public static final f88.v S(bl blVar, String str) {
        int iG = (int) blVar.G();
        String strK = blVar.K();
        boolean zB = blVar.B();
        f88.z zVar = f.B;
        int iP = blVar.P();
        p83.j jVarB = p84.k.CG;
        p52.b9 b9Var = p52.b9.CF;
        if (iP == 0) {
            f88.z zVarT = T(blVar);
            String strL = blVar.L();
            int iD = blVar.D();
            ?? arrayList = b9Var;
            if (iD != 0) {
                arrayList = new ArrayList(iD);
                do {
                    arrayList.add(J(blVar));
                    iD--;
                } while (iD > 0);
            }
            if (strL.length() != 0) {
                jVarB = p83.b.B(strL);
            }
            return new f88.v(f.D(zVarT, str, iG, strK, zB), new f88.bd(jVarB, b0.c.CJ(zVarT, strL), p83.b.J(arrayList), p83.b.J(b9Var), 8));
        }
        if (iP != 1) {
            e98.bk bkVarV = V(blVar);
            return new f88.v(f.D((f88.bb) bkVarV.CF, str, iG, strK, zB), (f88.bd) bkVarV.CG);
        }
        f88.b0 b0Var = new f88.b0(blVar.J(), blVar.J());
        String strL2 = blVar.L();
        int iD2 = blVar.D();
        ?? arrayList2 = b9Var;
        if (iD2 != 0) {
            arrayList2 = new ArrayList(iD2);
            do {
                arrayList2.add(new c89.ds(blVar.L()));
                iD2--;
            } while (iD2 > 0);
        }
        if (strL2.length() != 0) {
            jVarB = p83.b.B(strL2);
        }
        return new f88.v(f.D(b0Var, str, iG, strK, zB), new f88.bd(jVarB, b0.c.CJ(b0Var, strL2), p83.b.J(b9Var), p83.b.J(arrayList2), 8));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v0, types: [p52.b9] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.util.ArrayList] */
    public static final f88.z T(bl blVar) {
        pt ptVar;
        boolean zB = blVar.B();
        int iP = blVar.P();
        if (iP != 0) {
            ptVar = null;
            if (iP == 1) {
                ptVar = pt.CG;
            }
        } else {
            ptVar = pt.CF;
        }
        boolean zB2 = blVar.B();
        int iD = blVar.D();
        ?? arrayList = p52.b9.CF;
        ?? arrayList2 = arrayList;
        if (iD != 0) {
            arrayList2 = new ArrayList(iD);
            do {
                arrayList2.add(new f88.h(blVar.D(), blVar.D(), blVar.D(), blVar.L()));
                iD--;
            } while (iD > 0);
        }
        int iD2 = blVar.D();
        if (iD2 != 0) {
            arrayList = new ArrayList(iD2);
            do {
                String strL = blVar.L();
                String strL2 = blVar.L();
                f88.z zVar = f.B;
                String strB = k33.h.B(strL2);
                f88.c9 c9Var = strB != null ? new f88.c9(strL, strB) : null;
                if (c9Var != null) {
                    arrayList.add(c9Var);
                }
                iD2--;
            } while (iD2 > 0);
        }
        f88.z zVar2 = f.B;
        return (!zB && ptVar == null && !zB2 && arrayList2.isEmpty() && arrayList.isEmpty()) ? f.B : new f88.z(zB, ptVar, null, zB2, arrayList2, null, arrayList, 36);
    }

    public static final dl W(bl blVar, Throwable th) {
        String strL = blVar.L();
        String strK = blVar.K();
        b58.dv dvVar = blVar.B() ? new b58.dv(blVar.L(), blVar.G(), blVar.K(), blVar.K(), blVar.K()) : null;
        int iP = blVar.P();
        int i = 1;
        if (iP != 0) {
            i = 2;
            if (iP != 1) {
                i = 3;
            }
        }
        return new dl(strL, strK != null ? k33.t.B5(strK) : null, dvVar, i, blVar.B() ? new p51.k(blVar.L(), blVar.K()) : null, blVar.M(), blVar.B() ? Boolean.valueOf(blVar.B()) : null, blVar.B() ? Boolean.valueOf(blVar.B()) : null, blVar.B(), blVar.B(), blVar.B(), blVar.C(), th);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r21v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [p52.b9] */
    public static final d14.b X(bl blVar) {
        d14.f fVar;
        ?? arrayList;
        String strL = blVar.L();
        String strL2 = blVar.L();
        String strK = blVar.K();
        boolean zB = blVar.B();
        d14.n nVar = null;
        if (blVar.B()) {
            String strL3 = blVar.L();
            String strK2 = blVar.K();
            String strK3 = blVar.K();
            d14.l lVar = blVar.P() == 0 ? d14.l.CF : null;
            int iD = blVar.D();
            if (iD == 0) {
                arrayList = p52.b9.CF;
            } else {
                arrayList = new ArrayList(iD);
                do {
                    arrayList.add(new d14.j(blVar.L(), X(blVar), blVar.K(), blVar.K(), blVar.K()));
                    iD--;
                } while (iD > 0);
            }
            nVar = new d14.n(strL3, strK2, strK3, lVar, arrayList);
        }
        if (strL2.length() == 0) {
            fVar = d14.f.CM;
        } else {
            q14.b bVar = q14.c.F;
            d14.g gVar = d14.g.G;
            q14.b9 b9VarD = q14.p.D(strL2);
            bVar.getClass();
            fVar = (d14.f) q15.b1.B0(bVar, b9VarD, gVar, null);
        }
        k26.b6 b6Var = zB ? k26.b6.CF : null;
        d14.p pVar = null;
        if (strK != null) {
            q14.b bVar2 = q14.c.F;
            d14.q qVar = d14.q.G;
            q14.b9 b9VarD2 = q14.p.D(strK);
            bVar2.getClass();
            pVar = (d14.p) q15.b1.B0(bVar2, b9VarD2, qVar, null);
        }
        return new d14.b(strL, fVar, null, null, null, null, false, b6Var, nVar, pVar, 1148);
    }

    public static final d51.bl Z(bl blVar) {
        int iP = blVar.P();
        int i = 1;
        if (iP != 0) {
            i = 4;
            if (iP != 1) {
                i = 3;
                if (iP != 2) {
                    i = 5;
                    if (iP != 3) {
                        i = 6;
                        if (iP == 4) {
                            i = 2;
                        }
                    }
                }
            }
        }
        return new d51.bl(i, blVar.B(), blVar.B(), blVar.B(), blVar.B(), blVar.B(), blVar.B(), blVar.B(), blVar.B() ? Boolean.valueOf(blVar.B()) : null, blVar.B(), blVar.B(), blVar.B(), blVar.B(), blVar.B(), blVar.B(), blVar.B());
    }

    /* JADX WARN: Code duplicated, block: B:106:0x01cb A[EDGE_INSN: B:106:0x01cb->B:107:0x01cc BREAK  A[LOOP:39: B:98:0x01b1->B:104:0x01c5]] */
    /* JADX WARN: Code duplicated, block: B:336:0x05d8  */
    /* JADX WARN: Code duplicated, block: B:432:0x079b  */
    /* JADX WARN: Code duplicated, block: B:579:0x0ab2  */
    /* JADX WARN: Code duplicated, block: B:581:0x0ab5  */
    /* JADX WARN: Code duplicated, block: B:605:0x0b27  */
    /* JADX WARN: Code duplicated, block: B:620:0x0b74 A[EDGE_INSN: B:620:0x0b74->B:621:0x0b75 BREAK  A[LOOP:34: B:612:0x0b59->B:618:0x0b6d]] */
    /* JADX WARN: Code duplicated, block: B:623:0x0b7e  */
    /* JADX WARN: Instruction removed from duplicated block: B:579:0x0ab2, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r14v8, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r19v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r20v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r21v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r22v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r25v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v25, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v34 */
    /* JADX WARN: Type inference failed for: r4v35, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r4v43, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v55 */
    /* JADX WARN: Type inference failed for: r4v56, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v57, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v62 */
    /* JADX WARN: Type inference failed for: r4v63, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r4v65, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v23, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v24, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v29, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v30, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v31 */
    /* JADX WARN: Type inference failed for: r5v32, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v33, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v35 */
    /* JADX WARN: Type inference failed for: r5v36, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v37, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v37 */
    /* JADX WARN: Type inference failed for: r6v38, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r6v39, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.lang.Iterable, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.Iterable, p52.b9] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v13, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v14, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v15, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r8v16, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v17, types: [java.lang.Iterable, java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r8v18, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v19, types: [java.lang.Iterable, java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v20, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v21, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r8v22, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v23, types: [java.lang.Iterable, java.util.List] */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v26, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r8v28, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v29, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v30 */
    /* JADX WARN: Type inference failed for: r8v31 */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v8, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v9, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r9v15, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.util.ArrayList] */
    public static final void C1(bl blVar, z zVar) {
        t0 swVar;
        rn.b bVar;
        r6.b bVar2;
        qd.b bVar3;
        String strH;
        String str;
        s2 s0Var;
        qp qmVar;
        Long lValueOf;
        q7 q5Var;
        Object fVar;
        qr qrVar;
        int iP = blVar.P();
        ?? arrayList = p52.b9.CF;
        if (iP == 0) {
            int iD = blVar.D();
            ?? arrayList2 = arrayList;
            if (iD != 0) {
                arrayList2 = new ArrayList(iD);
                do {
                    arrayList2.add(new f88.jq(blVar.K(), blVar.K(), blVar.K(), blVar.K(), blVar.K(), blVar.M(), blVar.B()));
                    iD--;
                } while (iD > 0);
            }
            boolean zB = blVar.B();
            boolean zB2 = blVar.B();
            boolean zB3 = blVar.B();
            if (zB) {
                zVar.D = new rz(arrayList2);
            } else if (!arrayList2.isEmpty()) {
                zVar.G = arrayList2;
                if (zB2) {
                    zVar.D = n8.C(arrayList2);
                }
                if (zB3) {
                    zVar.F = new t3(arrayList2);
                }
            }
        } else if (iP == 1) {
            int iD2 = blVar.D();
            ?? arrayList3 = arrayList;
            if (iD2 != 0) {
                arrayList3 = new ArrayList(iD2);
                do {
                    arrayList3.add(C4(blVar));
                    iD2--;
                } while (iD2 > 0);
            }
            zVar.F = new t4(arrayList3);
        } else if (iP == 2) {
            int iD3 = blVar.D();
            ?? arrayList4 = arrayList;
            if (iD3 != 0) {
                arrayList4 = new ArrayList(iD3);
                do {
                    arrayList4.add(P(blVar));
                    iD3--;
                } while (iD3 > 0);
            }
            int iD4 = blVar.D();
            ?? arrayList5 = arrayList;
            if (iD4 != 0) {
                arrayList5 = new ArrayList(iD4);
                do {
                    String strL = blVar.L();
                    String strL2 = blVar.L();
                    String strK = blVar.K();
                    boolean zB4 = blVar.B();
                    if (!p79.b5.C5(strL2, "/", false)) {
                        strL2 = null;
                        break;
                    }
                    int i = 0;
                    if (p79.b5.C5(strL2, "//", false)) {
                        strL2 = null;
                        break;
                    }
                    while (true) {
                        if (i < strL2.length()) {
                            char cCharAt = strL2.charAt(i);
                            if (cCharAt == '\\' || Character.isISOControl(cCharAt)) {
                                strL2 = null;
                                break;
                            }
                            i++;
                        } else {
                            k26.b8.B(strL2);
                            break;
                        }
                    }
                    rx rxVar = strL2 != null ? new rx(strL, strK, strL2, zB4) : null;
                    if (rxVar != null) {
                        arrayList5.add(rxVar);
                    }
                    iD4--;
                } while (iD4 > 0);
            }
            if (!arrayList5.isEmpty() || !arrayList4.isEmpty()) {
                zVar.D = new r9(arrayList5, arrayList4);
            }
        } else if (iP == 3) {
            qh qhVarP = blVar.B() ? P(blVar) : null;
            qs qsVar = null;
            if (blVar.B()) {
                int iD5 = blVar.D();
                ?? arrayList6 = arrayList;
                if (iD5 != 0) {
                    arrayList6 = new ArrayList(iD5);
                    do {
                        arrayList6.add(Q(blVar));
                        iD5--;
                    } while (iD5 > 0);
                }
                qs.d dVar = blVar.B() ? new qs.d((int) blVar.G(), (int) blVar.G()) : null;
                String strL3 = blVar.L();
                boolean zB5 = blVar.B();
                int iP2 = blVar.P();
                if (iP2 != 0) {
                    qrVar = null;
                    if (iP2 != 1) {
                        if (iP2 != 2) {
                            qrVar = iP2 != 3 ? qr.CF : qr.CH;
                        } else {
                            qrVar = qr.CG;
                        }
                    }
                } else {
                    qrVar = qr.CJ;
                }
                qsVar = new qs(strL3, (List) arrayList6, dVar, zB5, qrVar, false, (qh) null, 224);
            }
            qs qsVarB38 = null;
            if (qsVar != null) {
                if (qhVarP == null || qhVarP.J == qg.CH) {
                    qhVarP = null;
                }
                qsVarB38 = qs.B38(qsVar, null, null, false, null, qhVarP, 127);
            }
            zVar.D = qsVarB38;
        } else if (iP == 4) {
            String strK2 = blVar.K();
            String strL4 = blVar.L();
            String strK3 = blVar.K();
            String strK4 = blVar.K();
            String strK5 = blVar.K();
            int iP3 = blVar.P();
            f88.j jVar = iP3 != 0 ? iP3 != 1 ? iP3 != 2 ? f88.j.CH : f88.j.CG : f88.j.CF : null;
            Integer numH = blVar.H();
            if (strL4.length() == 0) {
                strL4 = strK2;
                if (strK2 == null) {
                    strL4 = "";
                }
            }
            if (strK4 == null || strK4.length() == 0) {
                strK4 = null;
            }
            f88.w wVar = new f88.w(strL4, strK4, strK3, strK5, jVar, strK2, Integer.valueOf(numH != null ? numH.intValue() : 0));
            String strL5 = blVar.L();
            int iD6 = blVar.D();
            ?? arrayList7 = arrayList;
            if (iD6 != 0) {
                arrayList7 = new ArrayList(iD6);
                do {
                    arrayList7.add(J(blVar));
                    iD6--;
                } while (iD6 > 0);
            }
            zVar.H = wVar;
            zVar.J = new f88.bd(strL5.length() == 0 ? p84.k.CG : p83.b.B(strL5), b0.c.CJ(wVar, strL5), p83.b.J(arrayList7), p83.b.J(arrayList), 8);
        } else if (iP == 5) {
            rc rcVar = null;
            if (blVar.B()) {
                String strL6 = blVar.L();
                String strL7 = blVar.L();
                k32.cm cmVar = k32.cm.B;
                if (k32.cm.H(strL6) != null && strL7.length() <= 128 && x.B(strL7)) {
                    rcVar = new rc(strL6, strL7);
                }
            }
            zVar.D = rcVar;
        }
        if (blVar.B()) {
            int iP4 = blVar.P();
            if (iP4 == 2) {
                String strL8 = blVar.L();
                String strL9 = blVar.L();
                String strL10 = blVar.L();
                String strL11 = blVar.L();
                String strL12 = blVar.L();
                if (!p79.b5.C5(strL10, "/", false)) {
                    strL10 = null;
                    break;
                }
                int i24 = 0;
                if (p79.b5.C5(strL10, "//", false)) {
                    strL10 = null;
                    break;
                }
                while (true) {
                    if (i24 < strL10.length()) {
                        char cCharAt2 = strL10.charAt(i24);
                        if (cCharAt2 == '\\' || Character.isISOControl(cCharAt2)) {
                            strL10 = null;
                            break;
                        }
                        i24++;
                    } else {
                        k26.b8.B(strL10);
                        break;
                    }
                }
                if (strL10 != null) {
                    swVar = new sw(strL12, strL8, strL10, strL9, strL11);
                } else {
                    swVar = null;
                }
            } else if (iP4 == 3) {
                swVar = BN(blVar);
            } else if (iP4 != 4) {
                switch (blVar.P()) {
                    case 1:
                        swVar = BN(blVar);
                        break;
                    case 2:
                        int iD7 = blVar.D();
                        if (iD7 != 0) {
                            arrayList = new ArrayList(iD7);
                            do {
                                List listM = blVar.M();
                                String strK6 = blVar.K();
                                String strK7 = blVar.K();
                                if (!listM.isEmpty()) {
                                    Iterator it = listM.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            if (((String) it.next()).length() > 0) {
                                            }
                                        } else if (strK6 == null) {
                                            if (strK7 != null) {
                                            }
                                        }
                                    }
                                } else if (strK6 == null) {
                                    bVar2 = strK7 != null ? new r6.b(strK6, strK7, listM) : null;
                                }
                                if (bVar2 != null) {
                                    arrayList.add(bVar2);
                                }
                                iD7--;
                            } while (iD7 > 0);
                        }
                        if (arrayList.isEmpty()) {
                            swVar = null;
                        } else {
                            swVar = new r6(arrayList);
                        }
                        break;
                    case 3:
                        int iD8 = blVar.D();
                        if (iD8 != 0) {
                            arrayList = new ArrayList(iD8);
                            do {
                                arrayList.add(new qx.b(blVar.H(), blVar.H(), blVar.H(), blVar.H(), blVar.K(), blVar.L(), blVar.K(), blVar.L(), blVar.L(), blVar.K(), blVar.B() ? blVar.L() : null));
                                iD8--;
                            } while (iD8 > 0);
                        }
                        swVar = new qx(arrayList);
                        break;
                    case 4:
                        int iD9 = blVar.D();
                        ?? arrayList8 = arrayList;
                        if (iD9 != 0) {
                            arrayList8 = new ArrayList(iD9);
                            do {
                                arrayList8.add(new rf.b((int) blVar.G(), blVar.K(), B1(blVar)));
                                iD9--;
                            } while (iD9 > 0);
                        }
                        ArrayList arrayListB1 = B1(blVar);
                        int iP5 = blVar.P();
                        rg rgVar = iP5 != 0 ? iP5 != 1 ? rg.CG : rg.CF : null;
                        String strK8 = blVar.K();
                        Boolean boolValueOf = blVar.B() ? Boolean.valueOf(blVar.B()) : null;
                        int iP6 = blVar.P();
                        rh rhVar = null;
                        if (iP6 != 0) {
                            if (iP6 == 1) {
                                rhVar = rh.CF;
                            } else if (iP6 != 2) {
                                rhVar = iP6 != 3 ? rh.CJ : rh.CH;
                            } else {
                                rhVar = rh.CG;
                            }
                        }
                        int iD10 = blVar.D();
                        ?? arrayList9 = arrayList;
                        if (iD10 != 0) {
                            arrayList9 = new ArrayList(iD10);
                            do {
                                String strL13 = blVar.L();
                                String strK9 = blVar.K();
                                String strK10 = blVar.K();
                                Double dValueOf = blVar.B() ? Double.valueOf(blVar.F()) : null;
                                Integer numH2 = blVar.H();
                                int iD11 = blVar.D();
                                ?? arrayList10 = arrayList;
                                if (iD11 != 0) {
                                    arrayList10 = new ArrayList(iD11);
                                    do {
                                        arrayList10.add(R(blVar));
                                        iD11--;
                                    } while (iD11 > 0);
                                }
                                arrayList9.add(new p51.k(strL13, new rf.d(strK9, dValueOf, numH2, blVar.H(), blVar.K(), blVar.K(), blVar.K(), blVar.M(), blVar.M(), arrayList10, strK10)));
                                iD10--;
                            } while (iD10 > 0);
                        }
                        if (arrayList8.isEmpty()) {
                            arrayList8 = arrayList;
                        } else {
                            Iterator it2 = arrayList8.iterator();
                            do {
                                if (!it2.hasNext()) {
                                    arrayList8 = arrayList;
                                }
                            } while (((rf.b) it2.next()).D.isEmpty());
                        }
                        HashMap map = new HashMap();
                        p52.bk.BM(map, arrayList9);
                        swVar = new rf(strK8, rgVar, rhVar, boolValueOf, arrayListB1, arrayList8, map);
                        break;
                    case 5:
                        int iP7 = blVar.P();
                        r7 r7Var = iP7 != 0 ? iP7 != 1 ? r7.CG : r7.CF : r7.CH;
                        String strK11 = blVar.K();
                        int iD12 = blVar.D();
                        if (iD12 != 0) {
                            arrayList = new ArrayList(iD12);
                            do {
                                arrayList.add(new r8.b(blVar.K(), blVar.K(), blVar.L()));
                                iD12--;
                            } while (iD12 > 0);
                        }
                        swVar = new r8(r7Var, strK11, arrayList);
                        break;
                    case 6:
                        int iD13 = blVar.D();
                        if (iD13 != 0) {
                            arrayList = new ArrayList(iD13);
                            do {
                                String strL14 = blVar.L();
                                List listM2 = blVar.M();
                                String strL15 = blVar.L();
                                boolean zB6 = blVar.B();
                                pw.b bVar4 = null;
                                if (!p79.x.D1(strL14)) {
                                    ArrayList arrayList11 = new ArrayList();
                                    for (Object obj : listM2) {
                                        if (!p79.x.D1((String) obj)) {
                                            arrayList11.add(obj);
                                        }
                                    }
                                    if (p79.x.D1(strL15)) {
                                        strL15 = null;
                                    }
                                    boolean z = false;
                                    if (arrayList11.isEmpty() && strL15 == null && !zB6) {
                                        z = true;
                                    }
                                    bVar4 = new pw.b(strL14, strL15, arrayList11, z);
                                }
                                if (bVar4 != null) {
                                    arrayList.add(bVar4);
                                }
                                iD13--;
                            } while (iD13 > 0);
                        }
                        if (arrayList.isEmpty()) {
                            swVar = null;
                        } else {
                            swVar = new pw(arrayList);
                        }
                        break;
                    case 7:
                        String strL16 = blVar.L();
                        String strK12 = blVar.K();
                        Integer numH3 = blVar.H();
                        int iD14 = blVar.D();
                        ?? arrayList12 = arrayList;
                        if (iD14 != 0) {
                            arrayList12 = new ArrayList(iD14);
                            do {
                                arrayList12.add(new rq.b(blVar.K(), blVar.K(), blVar.B() ? Double.valueOf(blVar.F()) : null, blVar.K(), blVar.B() ? new rq.b.C0021b(blVar.F(), blVar.K()) : null, blVar.B() ? new rq.b.C0021b(blVar.F(), blVar.K()) : null));
                                iD14--;
                            } while (iD14 > 0);
                        }
                        int iD15 = blVar.D();
                        ?? arrayList13 = arrayList;
                        if (iD15 != 0) {
                            arrayList13 = new ArrayList(iD15);
                            do {
                                arrayList13.add(new rq.c(blVar.H(), blVar.K(), blVar.K(), blVar.L()));
                                iD15--;
                            } while (iD15 > 0);
                        }
                        String strK13 = blVar.K();
                        int iD16 = blVar.D();
                        if (iD16 != 0) {
                            arrayList = new ArrayList(iD16);
                            do {
                                arrayList.add(R(blVar));
                                iD16--;
                            } while (iD16 > 0);
                        }
                        swVar = new rq(strL16, strK12, numH3, strK13, arrayList12, arrayList13, arrayList);
                        break;
                    case 8:
                        int iD17 = blVar.D();
                        if (iD17 != 0) {
                            arrayList = new ArrayList(iD17);
                            do {
                                String strL17 = blVar.L();
                                String strL18 = blVar.L();
                                String strL19 = blVar.L();
                                String strK14 = blVar.K();
                                String strK15 = blVar.K();
                                String strK16 = blVar.K();
                                String strB = k33.h.B(strL18);
                                if (strB != null) {
                                    String strB2 = k33.h.B(strL19);
                                    if (strK14 == null || !g65.b.B(strK14)) {
                                        strK14 = null;
                                    }
                                    k32.cm cmVar2 = k32.cm.B;
                                    String strH2 = k32.cm.H(strL17);
                                    if (strH2 == null) {
                                        bVar3 = null;
                                    } else {
                                        if (strK16 == null || (strH = k32.cm.H(strK16)) == null) {
                                            strH = null;
                                        }
                                        if (strK15 == null || !g65.b.B(strK15)) {
                                            strK15 = null;
                                        }
                                        bVar3 = new qd.b(strB, strB2, strK14, strH2, strH, strK15);
                                    }
                                } else {
                                    bVar3 = null;
                                }
                                if (bVar3 != null) {
                                    arrayList.add(bVar3);
                                }
                                iD17--;
                            } while (iD17 > 0);
                        }
                        if (arrayList.isEmpty()) {
                            swVar = null;
                        } else {
                            swVar = new qd(arrayList);
                        }
                        break;
                    case 9:
                        s4 s4Var = blVar.P() == 0 ? s4.CG : s4.CF;
                        String strK17 = blVar.K();
                        int iP8 = blVar.P();
                        s6 s6Var = iP8 != 0 ? iP8 != 1 ? s6.CH : s6.CG : s6.CF;
                        int iD18 = blVar.D();
                        if (iD18 != 0) {
                            arrayList = new ArrayList(iD18);
                            do {
                                arrayList.add(new s5.b(blVar.L(), blVar.L(), blVar.B(), blVar.K(), blVar.K()));
                                iD18--;
                            } while (iD18 > 0);
                        }
                        ArrayList arrayList14 = new ArrayList();
                        for (Object obj2 : arrayList) {
                            if (q33.k.BC(((s5.b) obj2).C)) {
                                arrayList14.add(obj2);
                            }
                        }
                        if (arrayList14.isEmpty()) {
                            arrayList14 = null;
                        }
                        if (arrayList14 != null) {
                            swVar = new s5(s4Var, strK17, s6Var, arrayList14);
                        } else {
                            swVar = null;
                        }
                        break;
                    case 10:
                        int iD19 = blVar.D();
                        if (iD19 != 0) {
                            arrayList = new ArrayList(iD19);
                            do {
                                String strL20 = blVar.L();
                                if (blVar.P() == 0) {
                                    s0Var = s1.INSTANCE;
                                } else {
                                    s0Var = new s0(blVar.L());
                                }
                                arrayList.add(new s3.b(strL20, s0Var, blVar.K(), blVar.K(), blVar.M()));
                                iD19--;
                            } while (iD19 > 0);
                        }
                        if (!arrayList.isEmpty()) {
                            Iterator it3 = arrayList.iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    s3.b bVar5 = (s3.b) it3.next();
                                    if (q33.k.BC(bVar5.B)) {
                                        s2 s2Var = bVar5.C;
                                        s0 s0Var2 = s2Var instanceof s0 ? (s0) s2Var : null;
                                        if (s0Var2 == null || (str = s0Var2.B) == null || q33.k.BC(str)) {
                                        }
                                    }
                                    b0.B(505);
                                    swVar = null;
                                    break;
                                }
                            }
                        }
                        swVar = new s3(arrayList);
                        break;
                    case 11:
                        int iD20 = blVar.D();
                        if (iD20 != 0) {
                            arrayList = new ArrayList(iD20);
                            do {
                                String strL21 = blVar.L();
                                int iP9 = blVar.P();
                                qk qkVar = iP9 != 0 ? iP9 != 1 ? qk.SLIDES : qk.SHEETS : qk.DOCS;
                                String strL22 = blVar.L();
                                int iP10 = blVar.P();
                                if (iP10 == 0) {
                                    qmVar = ql.INSTANCE;
                                } else if (iP10 != 1) {
                                    qmVar = null;
                                    if (iP10 == 2) {
                                        qmVar = qn.INSTANCE;
                                    }
                                } else {
                                    qmVar = new qm(blVar.L());
                                }
                                arrayList.add(new qj.b(strL21, qkVar, strL22, qmVar));
                                iD20--;
                            } while (iD20 > 0);
                        }
                        if (!arrayList.isEmpty()) {
                            Iterator it4 = arrayList.iterator();
                            while (true) {
                                if (it4.hasNext()) {
                                    if (!x.B(((qj.b) it4.next()).B)) {
                                        swVar = null;
                                        break;
                                    }
                                }
                            }
                        }
                        swVar = new qj(arrayList);
                        break;
                    case 12:
                        String strL23 = blVar.L();
                        String strK18 = blVar.K();
                        c91.bg bgVar = null;
                        if (blVar.B()) {
                            int iG = (int) blVar.G();
                            p80.n nVarB = null;
                            if (blVar.B()) {
                                long jG = blVar.G();
                                p80.n nVar = p80.n.CH;
                                nVarB = p80.h.B(jG);
                            }
                            p80.n nVarB2 = null;
                            if (blVar.B()) {
                                long jG2 = blVar.G();
                                p80.n nVar2 = p80.n.CH;
                                nVarB2 = p80.h.B(jG2);
                            }
                            String strK19 = blVar.K();
                            c91.b9 b9Var = null;
                            switch (blVar.P()) {
                                case 0:
                                    break;
                                case 1:
                                    b9Var = c91.b9.CG;
                                    break;
                                case 2:
                                    b9Var = c91.b9.CH;
                                    break;
                                case 3:
                                    b9Var = c91.b9.CK;
                                    break;
                                case 4:
                                    b9Var = c91.b9.CJ;
                                    break;
                                case 5:
                                    b9Var = c91.b9.CL;
                                    break;
                                case 6:
                                    b9Var = c91.b9.CM;
                                    break;
                                case 7:
                                    b9Var = c91.b9.JX;
                                    break;
                                case 8:
                                    b9Var = c91.b9.CN;
                                    break;
                                default:
                                    b9Var = c91.b9.CP;
                                    break;
                            }
                            int iD21 = blVar.D();
                            ?? arrayList15 = arrayList;
                            if (iD21 != 0) {
                                arrayList15 = new ArrayList(iD21);
                                do {
                                    String strK20 = blVar.K();
                                    String strL24 = blVar.L();
                                    int iG2 = (int) blVar.G();
                                    if (strK20 == null) {
                                        strK20 = "";
                                    }
                                    arrayList15.add(new c91.cp(strK20, strL24, iG2));
                                    iD21--;
                                } while (iD21 > 0);
                            }
                            int iD22 = blVar.D();
                            if (iD22 != 0) {
                                arrayList = new ArrayList(iD22);
                                do {
                                    String strL25 = blVar.L();
                                    List listM3 = blVar.M();
                                    int iG3 = (int) blVar.G();
                                    boolean zB7 = blVar.B();
                                    p80.n nVarB3 = null;
                                    if (blVar.B()) {
                                        long jG3 = blVar.G();
                                        p80.n nVar3 = p80.n.CH;
                                        nVarB3 = p80.h.B(jG3);
                                    }
                                    arrayList.add(new c91.bg.b(strL25, listM3, iG3, zB7, nVarB3));
                                    iD22--;
                                } while (iD22 > 0);
                            }
                            if (b9Var != null) {
                                boolean z8 = false;
                                switch (b9Var.ordinal()) {
                                    case 6:
                                    case 7:
                                    case 8:
                                    case 9:
                                        z8 = true;
                                        break;
                                }
                                if (nVarB != null && nVarB2 != null) {
                                    switch (b9Var.ordinal()) {
                                        case 6:
                                        case 7:
                                        case 8:
                                        case 9:
                                            long jB6 = p80.j.B6(nVarB2.F(nVarB), p80.m.SECONDS);
                                            if (jB6 < 0) {
                                                jB6 = 0;
                                            }
                                            lValueOf = Long.valueOf(jB6);
                                            break;
                                        default:
                                            lValueOf = null;
                                            break;
                                    }
                                } else {
                                    lValueOf = null;
                                }
                                bgVar = new c91.bg(strL23, z8, iG, nVarB, lValueOf, b9Var, strK19, arrayList15, p52.b2.DD(arrayList, new d88.d(new w(), (byte) 20)));
                            }
                        }
                        swVar = new rr(strL23, strK18, bgVar);
                        break;
                    case 13:
                        String strK21 = blVar.K();
                        int iD23 = blVar.D();
                        ?? r10 = arrayList;
                        if (iD23 != 0) {
                            ArrayList arrayList16 = new ArrayList(iD23);
                            do {
                                String strK22 = blVar.K();
                                String strK23 = blVar.K();
                                int iD24 = blVar.D();
                                ?? arrayList17 = arrayList;
                                if (iD24 != 0) {
                                    arrayList17 = new ArrayList(iD24);
                                    do {
                                        arrayList17.add(blVar.L());
                                        iD24--;
                                    } while (iD24 > 0);
                                }
                                String strK24 = blVar.K();
                                int iD25 = blVar.D();
                                ?? arrayList18 = arrayList;
                                if (iD25 != 0) {
                                    arrayList18 = new ArrayList(iD25);
                                    do {
                                        arrayList18.add(R(blVar));
                                        iD25--;
                                    } while (iD25 > 0);
                                }
                                qz qzVar = blVar.P() != 0 ? qz.CF : null;
                                ArrayList arrayList19 = new ArrayList();
                                for (Object obj3 : arrayList17) {
                                    if (((String) obj3).length() > 0) {
                                        arrayList19.add(obj3);
                                    }
                                }
                                String strB5 = null;
                                if (strK24 != null) {
                                    strB5 = k33.t.B5(strK24);
                                    if (strB5.length() == 0) {
                                        strB5 = null;
                                    }
                                }
                                arrayList16.add(new r0.b(strK22, strK23, arrayList19, strB5, arrayList18, qzVar));
                                iD23--;
                            } while (iD23 > 0);
                            r10 = arrayList16;
                        }
                        int iP11 = blVar.P();
                        r1 r1Var = r1.CF;
                        r1 r1Var2 = r1Var;
                        if (iP11 != 0) {
                            r1Var2 = iP11 != 1 ? iP11 != 2 ? r1.CJ : r1.CH : r1.CG;
                        }
                        String string = null;
                        if (blVar.B()) {
                            string = p79.x.FG(blVar.L() + " " + blVar.L()).toString();
                            if (string.length() == 0) {
                                string = null;
                            }
                        }
                        boolean zB8 = blVar.B();
                        boolean zB9 = blVar.B();
                        if (!r10.isEmpty()) {
                            ArrayList arrayList20 = new ArrayList();
                            for (Object obj4 : r10) {
                                r0.b bVar6 = (r0.b) obj4;
                                if (bVar6.B != null || bVar6.C != null || !bVar6.D.isEmpty()) {
                                    if (bVar6.F != null || r1Var2 != r1Var) {
                                        arrayList20.add(obj4);
                                    }
                                }
                            }
                            if (arrayList20.isEmpty()) {
                                swVar = null;
                            } else {
                                swVar = new r0(strK21, arrayList20, r1Var2, string, false, zB9, 16);
                            }
                        } else if (r1Var2 != r1Var) {
                            swVar = new r0(null, r10, r1Var2, null, zB8, false, 40);
                        } else {
                            swVar = null;
                        }
                        break;
                    case 14:
                        int iP12 = blVar.P();
                        int i39 = 1;
                        if (iP12 != 0) {
                            i39 = 3;
                            if (iP12 == 1) {
                                i39 = 2;
                            }
                        }
                        int iD26 = blVar.D();
                        ?? r11 = arrayList;
                        if (iD26 != 0) {
                            ArrayList arrayList21 = new ArrayList(iD26);
                            do {
                                String strK25 = blVar.K();
                                String strK26 = blVar.K();
                                if (blVar.P() == 0) {
                                    int iD27 = blVar.D();
                                    ?? arrayList22 = arrayList;
                                    if (iD27 != 0) {
                                        arrayList22 = new ArrayList(iD27);
                                        do {
                                            arrayList22.add(new q3.c(blVar.F(), blVar.F()));
                                            iD27--;
                                        } while (iD27 > 0);
                                    }
                                    fVar = new q3.d(strK25, strK26, arrayList22);
                                } else {
                                    int iD28 = blVar.D();
                                    ?? arrayList23 = arrayList;
                                    if (iD28 != 0) {
                                        arrayList23 = new ArrayList(iD28);
                                        do {
                                            arrayList23.add(blVar.B() ? Double.valueOf(blVar.F()) : null);
                                            iD28--;
                                        } while (iD28 > 0);
                                    }
                                    fVar = new q3.f(strK25, strK26, arrayList23);
                                }
                                arrayList21.add(fVar);
                                iD26--;
                            } while (iD26 > 0);
                            r11 = arrayList21;
                        }
                        String strK27 = blVar.K();
                        q3.b bVarG = blVar.B() ? G(blVar) : null;
                        q3.b bVarG2 = blVar.B() ? G(blVar) : null;
                        List listM4 = blVar.M();
                        ArrayList arrayList24 = new ArrayList();
                        for (Object obj5 : r11) {
                            if (obj5 instanceof q3.f) {
                                arrayList24.add(obj5);
                            }
                        }
                        if (arrayList24.isEmpty()) {
                            arrayList24 = null;
                        }
                        int iX = d2.fn.X(i39);
                        if (iX != 0) {
                            if (iX != 1) {
                                ArrayList arrayList25 = new ArrayList();
                                for (Object obj6 : r11) {
                                    if (obj6 instanceof q3.d) {
                                        arrayList25.add(obj6);
                                    }
                                }
                                if (arrayList25.isEmpty()) {
                                    swVar = null;
                                } else {
                                    q5Var = new q6(arrayList25);
                                    swVar = new q3(strK27, q5Var, bVarG, bVarG2);
                                }
                            } else if (arrayList24 != null) {
                                q5Var = new q4(arrayList24, listM4);
                                swVar = new q3(strK27, q5Var, bVarG, bVarG2);
                            } else {
                                swVar = null;
                            }
                        } else if (arrayList24 != null) {
                            q5Var = new q5(arrayList24, listM4);
                            swVar = new q3(strK27, q5Var, bVarG, bVarG2);
                        } else {
                            swVar = null;
                        }
                        break;
                    default:
                        int iD29 = blVar.D();
                        if (iD29 != 0) {
                            arrayList = new ArrayList(iD29);
                            do {
                                String strL26 = blVar.L();
                                int iP13 = blVar.P();
                                arrayList.add(new sm.b(strL26, iP13 != 0 ? iP13 != 1 ? sl.CH : sl.CG : sl.CF));
                                iD29--;
                            } while (iD29 > 0);
                        }
                        swVar = new sm(arrayList);
                        break;
                }
            } else {
                String strL27 = blVar.L();
                String strK28 = blVar.K();
                int iD30 = blVar.D();
                if (iD30 != 0) {
                    arrayList = new ArrayList(iD30);
                    do {
                        arrayList.add(new rn.c(blVar.L(), blVar.K(), blVar.B() ? blVar.L() : null));
                        iD30--;
                    } while (iD30 > 0);
                }
                if (blVar.B()) {
                    String strL28 = blVar.L();
                    String strL29 = blVar.L();
                    if (p79.x.D1(strL28) || p79.x.D1(strL29)) {
                        bVar = null;
                    } else {
                        bVar = new rn.b(strL28, strL29);
                    }
                } else {
                    bVar = null;
                }
                swVar = new rn(strL27, strK28, arrayList, bVar);
            }
        } else {
            swVar = null;
        }
        if (zVar.D == null) {
            zVar.D = swVar;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:264:0x0531  */
    /* JADX WARN: Code duplicated, block: B:310:0x05d0  */
    /* JADX WARN: Code duplicated, block: B:327:0x0619  */
    /* JADX WARN: Code duplicated, block: B:450:0x08e5  */
    /* JADX WARN: Code duplicated, block: B:461:0x090e  */
    /* JADX WARN: Code duplicated, block: B:484:0x0980  */
    /* JADX WARN: Code duplicated, block: B:78:0x01cf  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [p52.b9] */
    /* JADX WARN: Type inference failed for: r11v16, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r11v17, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r11v20, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v21, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v7, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r5v14, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r5v19, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r6v15, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v21, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v23, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v24, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v25, types: [java.util.ArrayList] */
    public static final boolean CD(bl blVar, int i, final dn dnVar) {
        Object dmVar;
        p80.n nVarB;
        c92.b9 b8Var;
        c92.bs bsVar;
        c92.v vVar;
        c92.r rVar;
        c92.bw bwVar;
        d14.b bVar;
        Object objD;
        boolean z;
        String str;
        p51.k kVar;
        k32.d5 d5Var;
        j9 j7Var;
        boolean zEquals;
        f60.jb jbVar;
        c84.c8 c8Var;
        f88.j9 j9VarB;
        js jsVar;
        p80.n nVarB2;
        Map.Entry entryB4;
        com.anthropic.claude.api.errors.b bVarB;
        f60.dd ddVar = f60.dd.CL;
        final f60.dd ddVar2 = f60.dd.CF;
        f60.dd ddVar3 = f60.dd.CH;
        f60.dd ddVar4 = f60.dd.CG;
        ?? arrayList = p52.b9.CF;
        gf gfVar = (gf) dnVar.CG;
        h9.cj cjVar = gfVar.BM;
        h9.cj cjVar2 = gfVar.W;
        h9.cj cjVar3 = gfVar.R;
        cj cjVar4 = (cj) dnVar.CF;
        switch (i) {
            case 64:
                dnVar.B2();
                return true;
            case 65:
                d89.fk fkVarL = L(blVar);
                dnVar.CL = fkVarL;
                dnVar.CM = (f80.d) fkVarL.J;
                dnVar.B2();
                return true;
            case 66:
                dnVar.CM = N(blVar);
                dnVar.B2();
                return true;
            case 67:
                d89.fk fkVarL2 = L(blVar);
                dnVar.CL = fkVarL2;
                dnVar.CM = (f80.d) fkVarL2.J;
                dnVar.B2();
                return true;
            case 68:
                f91.cz czVar = null;
                if (blVar.B()) {
                    int iP = blVar.P();
                    int i24 = 1;
                    if (iP != 0) {
                        i24 = 3;
                        if (iP == 1) {
                            i24 = 2;
                        }
                    }
                    f80.m mVar = new f80.m((Object) B7(blVar), (Object) BX(blVar), (Object) blVar.K(), (Object) blVar.H(), (Object) blVar.K(), (byte) 3);
                    d14.h hVar = null;
                    if (blVar.B()) {
                        String strK = blVar.K();
                        String strK2 = blVar.K();
                        int iP2 = blVar.P();
                        if (iP2 != 0) {
                            bVar = null;
                            if (iP2 == 1) {
                                bVar = X(blVar);
                            }
                        } else {
                            int iD = blVar.D();
                            ?? arrayList2 = arrayList;
                            if (iD != 0) {
                                arrayList2 = new ArrayList(iD);
                                do {
                                    String strL = blVar.L();
                                    if (blVar.P() == 0) {
                                        int iD2 = blVar.D();
                                        ?? arrayList3 = arrayList;
                                        if (iD2 != 0) {
                                            arrayList3 = new ArrayList(iD2);
                                            do {
                                                arrayList3.add(new p51.k(blVar.L(), q14.p.D(blVar.L())));
                                                iD2--;
                                            } while (iD2 > 0);
                                        }
                                        objD = new q14.b4(p52.bk.BQ(arrayList3));
                                    } else {
                                        objD = q14.p.D(blVar.L());
                                    }
                                    arrayList2.add(new p51.k(strL, objD));
                                    iD--;
                                } while (iD > 0);
                            }
                            bVar = new d14.b(blVar.L(), d14.f.CK, p52.v.S(new d00.d5(new q14.b4(p52.bk.BQ(arrayList2)), blVar.L(), true)), blVar.K(), blVar.K(), blVar.L(), blVar.B(), null, null, null, 1920);
                        }
                        hVar = new d14.h(strK, strK2, bVar, Boolean.valueOf(blVar.B()), blVar.K(), 80);
                    }
                    czVar = new f91.cz(i24, mVar, hVar, blVar.K(), blVar.B(), blVar.B());
                }
                c92.bv bvVar = null;
                if (blVar.B()) {
                    int iP3 = blVar.P();
                    if (iP3 == 0) {
                        bwVar = c92.bw.CJ;
                    } else if (iP3 == 1) {
                        bwVar = c92.bw.CF;
                    } else if (iP3 != 2) {
                        bwVar = c92.bw.CH;
                    } else {
                        bwVar = c92.bw.CG;
                    }
                    double dF = blVar.F();
                    double dF2 = blVar.F();
                    if (Math.abs(dF2) <= Double.MAX_VALUE) {
                        p80.n nVar = p80.n.CH;
                        bvVar = new c92.bv(bwVar, p80.h.B((long) Math.floor(((dF + 9.783072E8d) * 1000.0d) + 5.0E-4d)), dF2);
                    }
                }
                c92.br brVar = null;
                if (blVar.B()) {
                    int iP4 = blVar.P();
                    if (iP4 == 0) {
                        bsVar = c92.bs.CF;
                    } else if (iP4 != 1) {
                        bsVar = c92.bs.CH;
                    } else {
                        bsVar = c92.bs.CG;
                    }
                    int iG = (int) blVar.G();
                    int iP5 = blVar.P();
                    if (iP5 == 0) {
                        vVar = c92.v.CF;
                    } else if (iP5 != 1) {
                        vVar = c92.v.CH;
                    } else {
                        vVar = c92.v.CG;
                    }
                    Long lB7 = B7(blVar);
                    String strK3 = blVar.K();
                    int iP6 = blVar.P();
                    if (iP6 == 0) {
                        rVar = c92.r.CJ;
                    } else if (iP6 == 1) {
                        rVar = c92.r.CF;
                    } else if (iP6 != 2) {
                        rVar = c92.r.CH;
                    } else {
                        rVar = c92.r.CG;
                    }
                    p80.n nVarB3 = null;
                    if (lB7 != null) {
                        p80.n nVar2 = p80.n.CH;
                        nVarB3 = p80.h.B(lB7.longValue());
                    }
                    brVar = new c92.br(bsVar, new c92.br.b(iG, vVar, nVarB3, rVar, strK3 != null ? new c92.t(new c92.b0(strK3)) : null), blVar.B());
                }
                Long lJ = blVar.J();
                int iP7 = blVar.P();
                if (iP7 != 0) {
                    dmVar = null;
                    if (iP7 == 1) {
                        long jG = blVar.G();
                        long jG2 = blVar.G();
                        f88.ds dsVar = null;
                        if (blVar.B()) {
                            int iD3 = blVar.D();
                            if (iD3 != 0) {
                                arrayList = new ArrayList(iD3);
                                do {
                                    arrayList.add(new f88.dr(blVar.L(), blVar.G()));
                                    iD3--;
                                } while (iD3 > 0);
                            }
                            dsVar = new f88.ds(blVar.L(), m.J(arrayList));
                        }
                        dmVar = new f88.dm(jG, jG2, dsVar);
                    }
                } else {
                    dmVar = f88.dn.CH;
                }
                long j = cjVar4.K().B;
                p80.n nVar3 = p80.n.CH;
                p80.n nVarB4 = p80.h.B(j);
                if (lJ == null) {
                    nVarB = nVarB4;
                } else {
                    if (j - lJ.longValue() <= 300000) {
                        lJ = null;
                    }
                    if (lJ == null || (nVarB = p80.h.B(lJ.longValue())) == null) {
                        nVarB = nVarB4;
                    }
                }
                if (czVar != null) {
                    d14.h hVar2 = (d14.h) czVar.G;
                    f80.m mVar2 = (f80.m) czVar.F;
                    Long l = (Long) mVar2.CG;
                    p80.n nVarB5 = l != null ? p80.h.B(l.longValue()) : null;
                    String str2 = (String) mVar2.CJ;
                    if (str2 == null) {
                        str2 = null;
                    } else {
                        if (p79.x.D1(str2)) {
                            str2 = null;
                        }
                        if (str2 == null) {
                            str2 = null;
                        }
                    }
                    if (czVar.C && !czVar.D) {
                        b8Var = new c92.b8(hVar2, 2);
                        if (nVarB5 != null && nVarB5.K() <= j) {
                            b8Var = null;
                        }
                    } else {
                        int iX = d2.fn.X(czVar.B);
                        if (iX == 0) {
                            b8Var = new c92.b8(hVar2, 2);
                        } else if (iX != 1) {
                            b8Var = new c92.b6(nVarB5, (Boolean) mVar2.CH, str2, (String) czVar.H, (d14.h) czVar.G, false, null, 480);
                        } else {
                            Integer num = (Integer) mVar2.CK;
                            Boolean bool = (Boolean) mVar2.CH;
                            String str3 = (String) czVar.H;
                            d14.h hVar3 = (d14.h) czVar.G;
                            String str4 = (String) mVar2.CL;
                            if (str4 == null || p79.x.D1(str4)) {
                                str4 = null;
                            }
                            b8Var = new c92.b5(nVarB5, num, bool, str2, str3, hVar3, str4, 704);
                        }
                    }
                } else {
                    b8Var = null;
                }
                if ((czVar != null ? czVar.B : 0) == 1 && !czVar.C) {
                    f04.dp.C2(gfVar);
                }
                if (b8Var != null) {
                    f76.bj.BC(gfVar, b8Var);
                }
                if (dmVar != null) {
                    gfVar.BR.setValue(dmVar);
                }
                if (brVar != null) {
                    f04.dp.M(gfVar, new g04.x(new vg(brVar, nVarB4)));
                }
                if (bvVar != null) {
                    boolean z8 = false;
                    if (b8Var != null && c92.bb.D(b8Var)) {
                        z8 = true;
                    }
                    f04.dp.M(gfVar, new g04.l(new jj(bvVar, z8, nVarB)));
                    return true;
                }
                return true;
            case 69:
                c89.cp cpVarB = b1.B(C3(blVar), B5(blVar), B5(blVar), blVar.K());
                if (cpVarB != null) {
                    g59.m mVarB1 = dn.B1(dnVar);
                    Long lBV = gfVar.BV();
                    if (lBV != null) {
                        z = cjVar4.K().F - lBV.longValue() <= 5000;
                    }
                    f80.d dVar = dnVar.CM;
                    if (dVar == null || (kVar = (p51.k) dVar.CJ) == null) {
                        str = null;
                    } else {
                        String str5 = ((k32.d5) kVar.CF).B;
                        c89.cp cpVar = (c89.cp) kVar.CG;
                        if (!f76.bj.K(gfVar.BL(), str5) && (!z || (!p70.q.H(cpVar.B.B, cpVarB.B.B) && !p70.q.H(cpVar.C.B, cpVarB.C.B)))) {
                            kVar = null;
                        }
                        if (kVar == null || (d5Var = (k32.d5) kVar.CF) == null) {
                            str = null;
                        } else {
                            str = d5Var.B;
                        }
                    }
                    if (str == null || (f81.b9.BM(gfVar.BL(), str) && !f76.bj.B(gfVar.BL(), str))) {
                        if (str == null) {
                            h4 h4VarBT = gfVar.BT();
                            str = null;
                            if (h4VarBT != null) {
                                if (h4VarBT.B != ddVar4) {
                                    h4VarBT = null;
                                }
                                if (h4VarBT != null) {
                                    str = h4VarBT.M;
                                }
                            }
                        }
                        f04.dp.M(gfVar, new g04.q(cpVarB, str));
                        k5 k5Var = gfVar.BL().F().F;
                        if (k5Var != null) {
                            k32.d5 d5Var2 = new k32.d5(k5Var.C);
                            if (!f76.bj.B(gfVar.BL(), d5Var2.B)) {
                                d5Var2 = null;
                            }
                            String str6 = d5Var2 != null ? d5Var2.B : null;
                            if (str6 != null) {
                                f04.dp.M(gfVar, new g04.p(str6));
                            }
                        }
                    }
                    f60.b1.C(gfVar, "hub model switch noted", g04.b.BC("bannerBefore", mVarB1), g04.b.BC("banner", dn.B1(dnVar)));
                    return true;
                }
                c92.h hVar4 = c92.k.B;
                c92.k.B(c92.j.CJ, "ModelFallback", null);
                return true;
            case 70:
                cjVar4.C(f60.dp.CH);
                return true;
            case 71:
                int iP8 = blVar.P();
                if (iP8 == 0) {
                    j7Var = new j7(blVar.K());
                } else if (iP8 != 1 && iP8 != 2) {
                    j7Var = j8.CH;
                } else {
                    j7Var = j6.CH;
                }
                cjVar4.C(new f60.f3(j7Var));
                return true;
            case 72:
                String strL2 = blVar.L();
                boolean zB = blVar.B();
                if (!k32.cw.B.H(strL2)) {
                    strL2 = null;
                }
                String str7 = strL2;
                if (!zB) {
                    String strC = gfVar.C();
                    k32.c2 c2Var = strC != null ? new k32.c2(strC) : null;
                    String str8 = c2Var != null ? c2Var.B : null;
                    if (str8 == null) {
                        zEquals = true;
                        if (strL2 != null) {
                            zEquals = false;
                        }
                    } else if (strL2 != null) {
                        zEquals = str8.equals(strL2);
                    } else {
                        zEquals = false;
                    }
                    if (zEquals) {
                        c2Var = null;
                    }
                    str7 = null;
                    if (c2Var != null) {
                        str7 = c2Var.B;
                    }
                }
                gfVar.B5.setValue(str7 != null ? new k32.c2(str7) : null);
                if (zB) {
                    k32.c2 c2Var2 = (k32.c2) gfVar.B4.getValue();
                    String str9 = c2Var2 != null ? c2Var2.B : null;
                    boolean zEquals2 = false;
                    if (str9 == null) {
                        if (strL2 == null) {
                            zEquals2 = true;
                        }
                    } else if (strL2 != null) {
                        zEquals2 = str9.equals(strL2);
                    }
                    if (zEquals2) {
                        gfVar.C7(null);
                        return true;
                    }
                } else if (strL2 != null) {
                    gfVar.C7(strL2);
                    return true;
                }
                return true;
            case 73:
                String strK4 = blVar.K();
                if (strK4 != null) {
                    if (!k32.cw.B.H(strK4)) {
                        strK4 = null;
                    }
                    k32.c2 c2Var3 = strK4 != null ? new k32.c2(strK4) : null;
                    String str10 = c2Var3 != null ? c2Var3.B : null;
                    if (str10 != null) {
                        k32.c2 c2Var4 = (k32.c2) gfVar.B4.getValue();
                        String str11 = c2Var4 != null ? c2Var4.B : null;
                        if (str11 != null ? str11.equals(str10) : false) {
                            gfVar.C7(null);
                        }
                        cjVar4.C(new f60.ds(str10));
                        return true;
                    }
                }
                return true;
            case 74:
                b70.bb bbVar = blVar.B() ? new b70.bb(blVar.L(), blVar.B(), (byte) 5) : null;
                if (bbVar != null) {
                    boolean z10 = bbVar.C;
                    String str12 = bbVar.D;
                    if (z10) {
                        jbVar = new f60.jb(str12, null);
                    } else {
                        jbVar = new f60.jb(null, str12);
                    }
                } else {
                    jbVar = new f60.jb(null, null);
                }
                gfVar.BL.setValue(jbVar);
                return true;
            case 75:
                return true;
            case 76:
                int iP9 = blVar.P();
                final f60.dd ddVar5 = ddVar;
                if (iP9 != 0) {
                    ddVar5 = ddVar2;
                    if (iP9 != 1 && iP9 != 2) {
                        ddVar5 = ddVar4;
                        if (iP9 != 3) {
                            ddVar5 = ddVar3;
                            if (iP9 != 4) {
                                if (iP9 != 5) {
                                    ddVar5 = f60.dd.CK;
                                } else {
                                    ddVar5 = f60.dd.CJ;
                                }
                            }
                        }
                    }
                }
                boolean zB2 = blVar.B();
                boolean zB3 = blVar.B();
                boolean zB4 = blVar.B();
                boolean zB5 = blVar.B();
                boolean zB6 = blVar.B();
                boolean zB7 = blVar.B();
                String strK5 = blVar.K();
                String strK6 = blVar.K();
                String strL3 = blVar.B() ? blVar.L() : null;
                String strL4 = blVar.B() ? blVar.L() : null;
                String strL5 = blVar.B() ? blVar.L() : null;
                int iP10 = blVar.P();
                if (iP10 == 0) {
                    c8Var = c84.c8.CF;
                } else if (iP10 == 1) {
                    c8Var = c84.c8.CG;
                } else if (iP10 == 2 || iP10 == 3) {
                    c8Var = c84.c8.CH;
                } else if (iP10 != 4) {
                    c8Var = c84.c8.CK;
                } else {
                    c8Var = c84.c8.CJ;
                }
                p80.n nVarB8 = B8(blVar);
                p80.n nVarB9 = B8(blVar);
                bn0 bn0VarX = null;
                if (blVar.B()) {
                    int iG2 = (int) blVar.G();
                    bm9 bm9Var = bn0.CG;
                    bn0VarX = d89.cn.X(iG2);
                }
                final h4 h4Var = new h4(ddVar5, zB2, zB3, zB4, zB5, zB6, zB7, strK5, strK6, strL3, strL4, strL5, c8Var, nVarB8, nVarB9, bn0VarX);
                h4 h4VarBT2 = gfVar.BT();
                if (h4VarBT2 != null) {
                    ddVar2 = h4VarBT2.B;
                }
                boolean zEquals3 = p52.t.D9(new f60.dd[]{ddVar2, ddVar5}).equals(p52.t.D9(new f60.dd[]{ddVar4, ddVar3}));
                if (ddVar5 != ddVar2 && !zEquals3) {
                    cjVar4.B(new b() { // from class: f92.dm
                        /* JADX WARN: Code duplicated, block: B:15:0x003a  */
                        @Override // f92.b
                        public final void run() {
                            g59.m mVar3;
                            p83.l lVar;
                            String str13 = h4Var.M;
                            dn dnVar2 = dnVar;
                            f88.dx dxVarC1 = ((gf) dnVar2.CG).B.C1();
                            if (dxVarC1 == null || (lVar = dxVarC1.B) == null) {
                                mVar3 = new g59.m("absent");
                            } else {
                                k3 k3Var = (k3) lVar.get(str13 != null ? new k32.d5(str13) : null);
                                if (k3Var != null) {
                                    mVar3 = k3Var.G ? new g59.m("complete") : new g59.m("open");
                                } else {
                                    mVar3 = new g59.m("absent");
                                }
                            }
                            gf gfVar2 = (gf) dnVar2.CG;
                            g59.b2 b2VarBF = g04.b.BF("from", ddVar2);
                            g59.b2 b2VarBF2 = g04.b.BF("to", ddVar5);
                            g59.b2 b2VarBC = g04.b.BC("leafRow", mVar3);
                            if (str13 == null) {
                                str13 = null;
                            }
                            f60.b1.C(gfVar2, "hub status change", b2VarBF, b2VarBF2, b2VarBC, g04.b.BC("leaf", str13 != null ? new g59.m(str13) : null));
                        }
                    });
                }
                gfVar.T.setValue(h4Var);
                if (ddVar5 != ddVar) {
                    gfVar.V.setValue(Boolean.valueOf(zB6));
                }
                if (nVarB9 != null) {
                    long jK = nVarB9.K();
                    Long l52 = (Long) cjVar2.getValue();
                    long jLongValue = jK;
                    if (l52 != null) {
                        jLongValue = l52.longValue();
                    }
                    cjVar2.setValue(Long.valueOf(Math.max(jK, jLongValue)));
                }
                gfVar.F5(ddVar5);
                if (ddVar5 == ddVar4 && strL3 != null) {
                    cjVar.setValue(new k32.d5(strL3));
                }
                if (ddVar5.B()) {
                    cjVar.setValue(null);
                    gfVar.C7(null);
                }
                if (ddVar5 != ddVar) {
                    dnVar.K3 = zB2;
                }
                dnVar.B3();
                dnVar.B2();
                return true;
            case 77:
                int iD4 = blVar.D();
                ?? arrayList4 = arrayList;
                if (iD4 != 0) {
                    arrayList4 = new ArrayList(iD4);
                    do {
                        String strL6 = blVar.L();
                        jr jrVarD = D(blVar);
                        String strL7 = blVar.L();
                        boolean zB8 = blVar.B();
                        String strK7 = blVar.K();
                        String strL8 = blVar.B() ? blVar.L() : null;
                        p80.n nVarB10 = B8(blVar);
                        f88.k0 k0Var = null;
                        if (blVar.B()) {
                            int iD5 = blVar.D();
                            ?? arrayList5 = arrayList;
                            if (iD5 != 0) {
                                arrayList5 = new ArrayList(iD5);
                                do {
                                    arrayList5.add(new vq((int) blVar.G(), blVar.K()));
                                    iD5--;
                                } while (iD5 > 0);
                            }
                            p83.f fVarJ = m.J(arrayList5);
                            int iD6 = blVar.D();
                            ?? arrayList6 = arrayList;
                            if (iD6 != 0) {
                                arrayList6 = new ArrayList(iD6);
                                do {
                                    arrayList6.add(C5(blVar));
                                    iD6--;
                                } while (iD6 > 0);
                            }
                            k0Var = new f88.k0(blVar.K(), blVar.H(), m.J(arrayList6), fVarJ, (int) blVar.G(), (int) blVar.G(), blVar.J(), B8(blVar));
                        }
                        boolean zB9 = blVar.B();
                        boolean zB10 = blVar.B();
                        boolean zB11 = blVar.B();
                        boolean zB12 = blVar.B();
                        int iP11 = blVar.P();
                        if (iP11 == 0) {
                            jsVar = js.CF;
                        } else if (iP11 != 1) {
                            jsVar = js.CH;
                        } else {
                            jsVar = js.CG;
                        }
                        arrayList4.add(new jt(strL6, jrVarD, strL7, zB8, strK7, strL8, nVarB10, k0Var, zB9, zB12, jsVar, zB10, zB11));
                        iD4--;
                    } while (iD4 > 0);
                }
                int iD7 = blVar.D();
                if (iD7 != 0) {
                    arrayList = new ArrayList(iD7);
                    do {
                        f88.b3.f fVarC = blVar.B() ? C(blVar) : null;
                        String strK8 = blVar.K();
                        String strK9 = blVar.K();
                        boolean zB13 = blVar.B();
                        if (fVarC == null || (fVarC.D == f88.t.CJ && fVarC.G == null && !zB13)) {
                            j9VarB = null;
                        } else {
                            String str13 = fVarC.K;
                            if (str13 == null) {
                                str13 = fVarC.B;
                            }
                            if (strK8 == null) {
                                strK8 = null;
                            }
                            j9VarB = f88.f8.B(fVarC, str13, strK8, strK9, zB13);
                        }
                        if (j9VarB != null) {
                            arrayList.add(j9VarB);
                        }
                        iD7--;
                    } while (iD7 > 0);
                }
                gfVar.B2.setValue(p83.b.D(arrayList4));
                gfVar.B3.setValue(p83.b.D(arrayList));
                return true;
            case 78:
                Long lJ2 = blVar.J();
                String strK10 = blVar.K();
                if (lJ2 == null) {
                    nVarB2 = null;
                } else {
                    long jLongValue2 = lJ2.longValue();
                    p80.n nVar4 = p80.n.CH;
                    nVarB2 = p80.h.B((jLongValue2 * 1000) + cjVar4.K().B);
                }
                c92.b6 b6Var = new c92.b6(nVarB2, null, null, strK10, null, false, null, 502);
                Collection collectionValues = gfVar.B.BC().values();
                if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
                    Iterator it = collectionValues.iterator();
                    while (it.hasNext()) {
                        if (f60.d9.J((tp) it.next())) {
                            Set set = f76.bj.B;
                            kl klVar = gfVar.BL().D;
                            if (!(klVar.D instanceof c92.b6) && !(klVar.F instanceof c92.b6)) {
                                f76.bj.BC(gfVar, b6Var);
                                return true;
                            }
                        }
                    }
                }
                return true;
            case 79:
                gfVar.B1.setValue(Boolean.TRUE);
                return true;
            case 80:
                c98.g gVar = blVar.B() ? new c98.g(BX(blVar), 1) : null;
                dl dlVarW = W(blVar, null);
                gm gmVar = cjVar4.B0;
                gk gkVar = gmVar.CH;
                if (gkVar == null || (entryB4 = gmVar.B4(gkVar)) == null || !(((tp) entryB4.getValue()).B instanceof tq) || gmVar.B1(gkVar)) {
                    entryB4 = null;
                }
                if (entryB4 != null) {
                    if (gVar != null) {
                        String str14 = dlVarW.C;
                        bVarB = new ClaudeApiError$RateLimitApiError(str14, null, gVar, "rate_limit_error", str14, null, "credits_required", null, str14 != null ? "user_facing" : null, null, 5432);
                        if (!dlVarW.B.equals("usage_limit_reached")) {
                            bVarB = null;
                        }
                        if (bVarB == null) {
                            bVarB = dlVarW.B();
                        }
                    } else {
                        bVarB = dlVarW.B();
                    }
                    gmVar.CL = bVarB;
                    return true;
                }
                return true;
            case 81:
            case 85:
            default:
                return false;
            case 82:
                h3 h3VarBZ = BZ(blVar);
                gfVar.N.setValue(h3VarBZ);
                String str15 = h3VarBZ.H;
                if (str15 == null) {
                    str15 = (String) cjVar3.getValue();
                }
                cjVar3.setValue(str15);
                if (h3VarBZ.J) {
                    gfVar.S.setValue(Boolean.TRUE);
                    return true;
                }
                return true;
            case 83:
                dnVar.JX = blVar.G() > 0;
                return true;
            case 84:
                dnVar.CP = blVar.B() ? BW(blVar) : null;
                return true;
            case 86:
                int iD8 = blVar.D();
                if (iD8 != 0) {
                    arrayList = new ArrayList(iD8);
                    do {
                        String strL9 = blVar.L();
                        byte[] bArrC = blVar.C();
                        String strConcat = "type.googleapis.com/".concat(strL9);
                        int length = bArrC.length;
                        m90.jk.BL(bArrC.length, 0L, length);
                        arrayList.add(new p48.c(strConcat, new q41.p(p52.t.BN(bArrC, 0, length))));
                        iD8--;
                    } while (iD8 > 0);
                }
                dnVar.CN = arrayList;
                kw kwVar = new kw(null, arrayList, -129);
                b19.f fVar = (b19.f) cjVar4.T.CJ.CG;
                if (fVar != null) {
                    ArrayList arrayListR = f70.j.R(kwVar);
                    f70.l lVar = (f70.l) fVar.CH;
                    ArrayList arrayList7 = new ArrayList();
                    int size = arrayListR.size();
                    int i39 = 0;
                    while (i39 < size) {
                        Object obj = arrayListR.get(i39);
                        i39++;
                        f14.bs bsVar2 = (f14.bs) ((p69.g) lVar.D).invoke((j5) obj);
                        if (bsVar2 != null) {
                            arrayList7.add(bsVar2);
                        }
                    }
                    gfVar.P.setValue(arrayList7);
                    gfVar.Q.setValue(Boolean.valueOf(f70.j.H(kwVar)));
                }
                cjVar4.P("conversationStated", new d55.hc(kwVar, (byte) 19));
                return true;
            case 87:
                cjVar4.C(f60.f2.CH);
                return true;
            case 88:
                List listC0 = C0(blVar);
                bb bbVar2 = dnVar.CH;
                p83.j jVarD = bbVar2.C.D();
                ArrayList arrayList8 = new ArrayList();
                for (Object obj2 : jVarD) {
                    k kVar2 = (k) obj2;
                    if (kVar2.F != null && kVar2.C() == j.CF) {
                        arrayList8.add(obj2);
                    }
                }
                k kVar3 = (k) p52.b2.CF(arrayList8);
                if (p70.q.H(kVar3 != null ? kVar3.F : null, listC0)) {
                    f60.b1.D("hub staged spend tags dropped: the server left them off", new g59.b2[0]);
                    int size2 = arrayList8.size();
                    int i100 = 0;
                    while (i100 < size2) {
                        Object obj3 = arrayList8.get(i100);
                        i100++;
                        bbVar2.G((k) obj3, m.C);
                    }
                    bbVar2.B.C(new f60.dk(new d27.c(new SpendTagsNotSavedException())));
                    return true;
                }
                return true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:170:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:350:0x071e  */
    /* JADX WARN: Code duplicated, block: B:424:0x0818  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v159, types: [f88.st] */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r10v7, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r14v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v13, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r14v19 */
    /* JADX WARN: Type inference failed for: r14v20, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r14v21, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r19v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r20v8, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r21v9, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r25v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r39v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r41v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v32 */
    /* JADX WARN: Type inference failed for: r4v33, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v38 */
    /* JADX WARN: Type inference failed for: r4v39, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v40, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r50v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r5v14, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v25, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v26, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v29, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v37 */
    /* JADX WARN: Type inference failed for: r5v38, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v39, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v42 */
    /* JADX WARN: Type inference failed for: r5v43, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v44, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v22, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v23, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v33 */
    /* JADX WARN: Type inference failed for: r6v34, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v35, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v12, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.util.ArrayList] */
    public static final e98.bk V(bl blVar) {
        t0 qcVar;
        rw rwVar;
        sx sxVar;
        f88.b3.g gVar;
        t6 t1Var;
        int iIntValue;
        px pxVar;
        s8 s8Var;
        sh scVar;
        sj sjVar;
        qf.b bVar;
        boolean zBooleanValue;
        qv qvVar;
        String strL;
        t7 t7VarCL = CL(blVar);
        f88.b8 b8VarCK = CK(blVar);
        f88.z zVar = f.B;
        z zVar2 = new z(t7VarCL, b8VarCK);
        int iD = blVar.D() + blVar.C;
        try {
            C1(blVar, zVar2);
        } catch (Exception e) {
            c92.j[] jVarArr = b0.B;
            String strB4 = i3.b.B4(e);
            if (!b0.C.contains(strB4)) {
                b0.C = p52.bs.B9(b0.C, strB4);
                f75.h.L("a hub card could not be read", e, p52.v.T("hub_unmappable_block", strB4));
            }
            blVar.C = iD;
        }
        t0 t0Var = zVar2.D;
        t7 t7Var = t7.CJ;
        f88.b8 b8Var = f88.b8.CM;
        t7 t7Var2 = t7.CH;
        p52.b9 b9Var = p52.b9.CF;
        t7 t7Var3 = zVar2.B;
        f88.b8 b8Var2 = zVar2.C;
        if (t0Var == null && zVar2.F == null && zVar2.G.isEmpty() && b8Var2 == b8Var && t7Var3 != t7Var2 && t7Var3 != t7Var) {
            zVar2.D = new rz(b9Var);
        }
        int iD2 = blVar.D();
        if (iD2 != 0) {
            ArrayList arrayList = new ArrayList(iD2);
            do {
                String strL2 = blVar.L();
                String strK = blVar.K();
                f88.b2 b2Var = blVar.P() == 0 ? f88.b2.CG : f88.b2.CF;
                int iP = blVar.P();
                f88.b1 b1Var = iP != 0 ? iP != 1 ? f88.b1.CH : f88.b1.CG : f88.b1.CF;
                Integer numH = blVar.H();
                Boolean boolValueOf = blVar.B() ? Boolean.valueOf(blVar.B()) : null;
                String strK2 = blVar.K();
                boolean zB = blVar.B();
                boolean zB2 = blVar.B();
                if (strK != null && strK.length() != 0 && (boolValueOf == null || (zVar2.D instanceof s3))) {
                    if (!p70.q.H(boolValueOf, Boolean.TRUE)) {
                        numH = null;
                    }
                    List list = zVar2.K;
                    if (strK2 == null) {
                        strK2 = null;
                    }
                    zVar2.K = p52.b2.D0(list, new f88.b3.b(strL2, strK, b2Var, b1Var, numH, strK2, zB, zB2));
                }
                arrayList.add(p51.b2.B);
                iD2--;
            } while (iD2 > 0);
        }
        boolean zB3 = blVar.B();
        k16.s sVar = k16.s.LINK_PREVIEW;
        if (zB3) {
            Set set = h9.B;
            int iP2 = blVar.P();
            if (iP2 == 0) {
                String strK3 = blVar.K();
                boolean zB4 = blVar.B();
                if (strK3 != null) {
                    qcVar = new f88.qc(strK3, zB4 ? qb.CG : qb.CF);
                } else {
                    qcVar = null;
                }
            } else if (iP2 == 1) {
                String strL3 = blVar.L();
                int iD3 = blVar.D();
                ?? arrayList2 = b9Var;
                if (iD3 != 0) {
                    arrayList2 = new ArrayList(iD3);
                    do {
                        String strL4 = blVar.L();
                        int iP3 = blVar.P();
                        if (iP3 == 0) {
                            bVar = new qf.b(strL4, null, null, null, null, 30);
                        } else if (iP3 == 1) {
                            bVar = new qf.b(strL4, blVar.L(), null, null, null, 28);
                        } else if (iP3 == 2) {
                            bVar = new qf.b(strL4, null, Boolean.valueOf(blVar.B()), null, null, 26);
                        } else if (iP3 != 3) {
                            bVar = new qf.b(strL4, null, null, null, blVar.M(), 14);
                        } else {
                            double dF = blVar.F();
                            Double dValueOf = Double.valueOf(dF);
                            if (Math.abs(dF) > Double.MAX_VALUE) {
                                dValueOf = null;
                            }
                            bVar = new qf.b(strL4, null, null, dValueOf, null, 22);
                        }
                        arrayList2.add(bVar);
                        iD3--;
                    } while (iD3 > 0);
                }
                String strL5 = blVar.L();
                HashSet hashSet = new HashSet();
                ArrayList arrayList3 = new ArrayList(p52.b3.B5(arrayList2, 10));
                for (qf.b bVar2 : arrayList2) {
                    if (bVar2.B.length() <= 0 || !hashSet.add(bVar2.B)) {
                        bVar2 = new qf.b(bVar2.B, null, null, null, null, 30);
                    }
                    arrayList3.add(bVar2);
                }
                String strS = k33.t.S(k33.h.B(strL5));
                if (strS == null) {
                    strS = "";
                }
                qcVar = new qf(strL3, arrayList3, strS);
            } else if (iP2 == 2) {
                int iD4 = blVar.D();
                ?? arrayList4 = b9Var;
                if (iD4 != 0) {
                    arrayList4 = new ArrayList(iD4);
                    do {
                        int iG = (int) blVar.G();
                        String strL6 = blVar.L();
                        int iD5 = blVar.D();
                        ?? arrayList5 = b9Var;
                        if (iD5 != 0) {
                            arrayList5 = new ArrayList(iD5);
                            do {
                                k16.b6 b6VarB2 = B2(blVar);
                                if (b6VarB2 != null) {
                                    arrayList5.add(b6VarB2);
                                }
                                iD5--;
                            } while (iD5 > 0);
                        }
                        if (strL6.length() == 0) {
                            strL6 = null;
                        }
                        arrayList4.add(new k16.b1.b(strL6, arrayList5, iG));
                        iD4--;
                    } while (iD4 > 0);
                }
                int iD6 = blVar.D();
                ?? arrayList6 = b9Var;
                if (iD6 != 0) {
                    arrayList6 = new ArrayList(iD6);
                    do {
                        k16.b6 b6VarB3 = B2(blVar);
                        if (b6VarB3 != null) {
                            arrayList6.add(b6VarB3);
                        }
                        iD6--;
                    } while (iD6 > 0);
                }
                String strL7 = blVar.L();
                int iP4 = blVar.P();
                k16.b2 b2Var2 = k16.b2.CF;
                k16.b2 b2Var3 = k16.b2.CG;
                k16.b2 b2Var4 = null;
                if (iP4 != 0) {
                    b2Var4 = b2Var3;
                    if (iP4 == 1) {
                        b2Var4 = b2Var2;
                    }
                }
                Boolean boolValueOf2 = blVar.B() ? Boolean.valueOf(blVar.B()) : null;
                int iP5 = blVar.P();
                k16.cf cfVar = null;
                if (iP5 != 0) {
                    if (iP5 == 1) {
                        cfVar = k16.cf.CF;
                    } else if (iP5 != 2) {
                        cfVar = iP5 != 3 ? k16.cf.CJ : k16.cf.CH;
                    } else {
                        cfVar = k16.cf.CG;
                    }
                }
                k16.b9 b8Var3 = arrayList4.isEmpty() ? new k16.b8(arrayList6) : new k16.b7(arrayList4);
                if (b2Var4 != null) {
                    b2Var2 = b2Var4;
                } else if (!(b8Var3 instanceof k16.b8)) {
                    b2Var2 = b2Var3;
                }
                if (strL7.length() == 0) {
                    strL7 = null;
                }
                if (boolValueOf2 != null) {
                    zBooleanValue = boolValueOf2.booleanValue();
                } else {
                    zBooleanValue = false;
                    if (b2Var2 == b2Var3) {
                        zBooleanValue = true;
                    }
                }
                qcVar = new rd(new k16.b1(strL7, zBooleanValue, b8Var3, b2Var2, cfVar));
            } else if (iP2 == 3) {
                String strL8 = blVar.L();
                int iD7 = blVar.D();
                ?? arrayList7 = b9Var;
                if (iD7 != 0) {
                    arrayList7 = new ArrayList(iD7);
                    do {
                        String strL9 = blVar.L();
                        String strL10 = blVar.L();
                        String strL11 = blVar.L();
                        String strL12 = blVar.L();
                        String strL13 = blVar.L();
                        int iD8 = blVar.D();
                        ?? arrayList8 = b9Var;
                        if (iD8 != 0) {
                            arrayList8 = new ArrayList(iD8);
                            do {
                                arrayList8.add(new q2.b(blVar.L(), blVar.L(), blVar.B() ? new q2.c(blVar.L(), blVar.L(), blVar.L(), blVar.L()) : null));
                                iD8--;
                            } while (iD8 > 0);
                        }
                        arrayList7.add(new q2.d(strL9, strL10, strL11, strL12, strL13, arrayList8));
                        iD7--;
                    } while (iD7 > 0);
                }
                q2 q2Var = new q2(strL8, arrayList7);
                boolean zIsEmpty = q2Var.C.isEmpty();
                qcVar = q2Var;
                if (zIsEmpty) {
                    qcVar = null;
                }
            } else if (iP2 != 4) {
                switch (blVar.P()) {
                    case 0:
                        qcVar = null;
                        break;
                    case 1:
                        int iP6 = blVar.P();
                        ?? stVar = new st(iP6 != 0 ? iP6 != 1 ? sv.CG : sv.CF : null, blVar.B());
                        String strL14 = blVar.L();
                        String strL15 = blVar.L();
                        sq.f fVarF = null;
                        if (blVar.B()) {
                            double dF2 = blVar.F();
                            sr srVarBT = BT(blVar);
                            String strL16 = blVar.L();
                            boolean zB5 = blVar.B();
                            if (srVarBT == null) {
                                srVarBT = sr.K2;
                            }
                            fVarF = stVar.F(dF2, srVarBT, strL16, zB5);
                        }
                        int iD9 = blVar.D();
                        ?? arrayList9 = b9Var;
                        if (iD9 != 0) {
                            arrayList9 = new ArrayList(iD9);
                            do {
                                int iG2 = (int) blVar.G();
                                int iG3 = (int) blVar.G();
                                int iG4 = (int) blVar.G();
                                q02.s.Companion.getClass();
                                q02.s sVarC = q02.q.C(iG2, iG3, iG4);
                                if (sVarC == null || sVarC.CF.getYear() < 1) {
                                    sVarC = null;
                                }
                                double dF3 = blVar.F();
                                int iG5 = (int) blVar.G();
                                int iP7 = blVar.P();
                                f88.ss ssVar = null;
                                if (iP7 != 0) {
                                    if (iP7 == 1) {
                                        ssVar = f88.ss.CF;
                                    } else if (iP7 != 2) {
                                        ssVar = iP7 != 3 ? f88.ss.CJ : f88.ss.CH;
                                    } else {
                                        ssVar = f88.ss.CG;
                                    }
                                }
                                sr srVarBT2 = BT(blVar);
                                sq.d dVarC = null;
                                if (sVarC != null) {
                                    long epochDay = sVarC.CF.toEpochDay();
                                    sq.b bVar3 = null;
                                    if (1 <= iG5 && iG5 < 101) {
                                        if (ssVar == null) {
                                            ssVar = f88.ss.CK;
                                        }
                                        bVar3 = new sq.b(iG5, ssVar);
                                    }
                                    dVarC = stVar.C(epochDay, dF3, bVar3, srVarBT2);
                                }
                                if (dVarC != null) {
                                    arrayList9.add(dVarC);
                                }
                                iD9--;
                            } while (iD9 > 0);
                        }
                        int iD10 = blVar.D();
                        ?? arrayList10 = b9Var;
                        if (iD10 != 0) {
                            arrayList10 = new ArrayList(iD10);
                            do {
                                sq.c cVarB = st.B(blVar.L(), blVar.L());
                                if (cVarB != null) {
                                    arrayList10.add(cVarB);
                                }
                                iD10--;
                            } while (iD10 > 0);
                        }
                        qcVar = h9.C(t7VarCL, stVar.D(strL14, strL15, fVarF, arrayList9, arrayList10), null);
                        break;
                    case 2:
                        String strL17 = blVar.B() ? blVar.L() : null;
                        int iG6 = (int) blVar.G();
                        int iG7 = (int) blVar.G();
                        int iD11 = blVar.D();
                        ?? arrayList11 = b9Var;
                        if (iD11 != 0) {
                            arrayList11 = new ArrayList(iD11);
                            do {
                                if (blVar.P() == 0) {
                                    double dF4 = blVar.F();
                                    strL = "M" + dF4 + " " + blVar.F() + "H" + blVar.F() + "V" + blVar.F() + "H" + dF4 + "Z";
                                } else {
                                    strL = blVar.L();
                                }
                                arrayList11.add(new qv.c(strL, blVar.B(), blVar.B(), blVar.D()));
                                iD11--;
                            } while (iD11 > 0);
                        }
                        int iD12 = blVar.D();
                        ?? arrayList12 = b9Var;
                        if (iD12 != 0) {
                            arrayList12 = new ArrayList(iD12);
                            do {
                                arrayList12.add(new qv.b((int) blVar.G(), blVar.L()));
                                iD12--;
                            } while (iD12 > 0);
                        }
                        if (iG6 < 1 || iG7 < 1) {
                            qvVar = null;
                        } else {
                            String str = null;
                            if (strL17 != null) {
                                if (p79.b5.C5(strL17, "/", false)) {
                                    int i = 0;
                                    if (p79.b5.C5(strL17, "//", false)) {
                                        strL17 = null;
                                    } else {
                                        while (true) {
                                            if (i < strL17.length()) {
                                                char cCharAt = strL17.charAt(i);
                                                if (cCharAt == '\\' || Character.isISOControl(cCharAt)) {
                                                    strL17 = null;
                                                } else {
                                                    i++;
                                                }
                                            } else {
                                                k26.b8.B(strL17);
                                            }
                                        }
                                    }
                                } else {
                                    strL17 = null;
                                }
                                k26.b8 b8Var4 = strL17 != null ? new k26.b8(strL17) : null;
                                if (b8Var4 != null) {
                                    str = b8Var4.B;
                                }
                            }
                            qvVar = new qv(iG6, iG7, str, (List) arrayList12, (List) arrayList11);
                        }
                        qcVar = h9.C(t7VarCL, qvVar, null);
                        break;
                    case 3:
                        rm rmVarBF = BF(blVar);
                        rm rmVarBF2 = blVar.B() ? BF(blVar) : null;
                        qcVar = h9.C(t7VarCL, rmVarBF, rmVarBF2 != null ? rm.B38(rmVarBF2) : new q0(k16.s.QUIZ));
                        break;
                    case 4:
                        sn snVar = new sn(blVar.L(), blVar.L(), blVar.K(), blVar.K(), blVar.L(), blVar.L(), blVar.K());
                        sn snVar2 = blVar.B() ? new sn(blVar.L(), blVar.L(), blVar.K(), blVar.K(), blVar.L(), blVar.L(), blVar.K()) : null;
                        qcVar = h9.C(t7VarCL, snVar, snVar2 != null ? new sp(snVar2) : new q0(k16.s.TRANSLATION));
                        break;
                    case 5:
                        t0 q0Var = null;
                        if (blVar.B()) {
                            int iD13 = blVar.D();
                            ?? arrayList13 = b9Var;
                            if (iD13 != 0) {
                                arrayList13 = new ArrayList(iD13);
                                do {
                                    arrayList13.add(new f88.jq(blVar.K(), blVar.K(), blVar.K(), blVar.K(), blVar.K(), blVar.M(), blVar.B()));
                                    iD13--;
                                } while (iD13 > 0);
                            }
                            boolean zB6 = blVar.B();
                            r3 r3VarC = n8.C(arrayList13);
                            if (r3VarC != null) {
                                q0Var = new r4(r3VarC, zB6);
                            }
                        }
                        if (q0Var == null) {
                            q0Var = new q0(sVar);
                        }
                        qcVar = h9.C(t7VarCL, null, q0Var);
                        break;
                    case 6:
                        String strK4 = blVar.K();
                        int iD14 = blVar.D();
                        ?? arrayList14 = b9Var;
                        if (iD14 != 0) {
                            arrayList14 = new ArrayList(iD14);
                            do {
                                String strK5 = blVar.K();
                                int iD15 = blVar.D();
                                ?? arrayList15 = b9Var;
                                if (iD15 != 0) {
                                    arrayList15 = new ArrayList(iD15);
                                    do {
                                        arrayList15.add(new r2.c(blVar.L(), blVar.K(), blVar.K()));
                                        iD15--;
                                    } while (iD15 > 0);
                                }
                                r2.b bVar4 = arrayList15.isEmpty() ? null : new r2.b(strK5, arrayList15);
                                if (bVar4 != null) {
                                    arrayList14.add(bVar4);
                                }
                                iD14--;
                            } while (iD14 > 0);
                        }
                        qcVar = h9.C(t7VarCL, arrayList14.isEmpty() ? null : new r2(strK4, arrayList14), new q0(k16.s.ITINERARY));
                        break;
                    case 7:
                        qcVar = new q0(k16.s.FEATURED_CARD);
                        break;
                    case 8:
                        qcVar = new q0(k16.s.PRODUCT_CAROUSEL);
                        break;
                    case 9:
                        bh bhVarBC = BC(blVar);
                        List<f88.fk> list2 = bhVarBC.C;
                        ArrayList arrayList16 = new ArrayList(p52.b3.B5(list2, 10));
                        for (f88.fk fkVar : list2) {
                            arrayList16.add(new f88.fk(fkVar.B, fkVar.C, fkVar.D));
                        }
                        qcVar = h9.C(t7VarCL, arrayList16.isEmpty() ? null : new q9(arrayList16, bhVarBC.B), new q0(k16.s.COMPARISON_CARD));
                        break;
                    case 10:
                        List list3 = BC(blVar).C;
                        if (list3.isEmpty()) {
                            list3 = null;
                        }
                        qcVar = h9.C(t7VarCL, list3 != null ? nc.B(list3) : null, null);
                        break;
                    default:
                        List list4 = BC(blVar).C;
                        if (list4.isEmpty()) {
                            list4 = null;
                        }
                        qcVar = h9.C(t7VarCL, list4 != null ? nc.C(list4) : null, null);
                        break;
                }
            } else {
                String strL18 = blVar.L();
                String strL19 = blVar.L();
                String strK6 = blVar.K();
                if (strK6 != null) {
                    qcVar = new rk(strL18, strL19, strK6);
                } else {
                    qcVar = null;
                }
            }
        } else {
            qcVar = null;
        }
        if (blVar.B()) {
            Set set2 = h9.B;
            int iP8 = blVar.P();
            String str2 = null;
            if (iP8 != 0) {
                if (iP8 == 1) {
                    str2 = "low";
                } else if (iP8 == 2) {
                    str2 = "medium";
                } else if (iP8 != 3) {
                    str2 = iP8 != 4 ? "max" : "xhigh";
                } else {
                    str2 = "high";
                }
            }
            int iD16 = blVar.D();
            ?? arrayList17 = b9Var;
            if (iD16 != 0) {
                arrayList17 = new ArrayList(iD16);
                do {
                    String strL20 = blVar.L();
                    Integer numH2 = blVar.H();
                    String strL21 = blVar.L();
                    String strK7 = blVar.K();
                    if (strK7 == null || p79.x.D1(strK7)) {
                        strK7 = null;
                    }
                    String strK8 = blVar.K();
                    if (strK8 == null || p79.x.D1(strK8)) {
                        strK8 = null;
                    }
                    int iP9 = blVar.P();
                    rt rtVar = null;
                    if (iP9 != 0) {
                        rtVar = iP9 != 1 ? iP9 != 2 ? rt.CH : rt.CG : rt.CF;
                    }
                    int iP10 = blVar.P();
                    rv rvVar = iP10 != 0 ? iP10 != 1 ? rv.CG : rv.CF : null;
                    int iP11 = blVar.P();
                    rs rsVar = null;
                    if (iP11 != 0) {
                        rsVar = iP11 != 1 ? iP11 != 2 ? rs.CH : rs.CG : rs.CF;
                    }
                    arrayList17.add(new rw.b(strL20, numH2, strL21, strK8, rvVar, rsVar, rtVar, strK7, blVar.L(), blVar.L()));
                    iD16--;
                } while (iD16 > 0);
            }
            int iP12 = blVar.P();
            char c = 0;
            if (iP12 != 0) {
                c = 2;
                if (iP12 == 1) {
                    c = 1;
                }
            }
            String strL22 = blVar.L();
            ArrayList arrayList18 = new ArrayList();
            for (Object obj : arrayList17) {
                rw.b bVar5 = (rw.b) obj;
                if (!p79.x.D1(bVar5.B) && !p79.x.D1(bVar5.D)) {
                    arrayList18.add(obj);
                }
            }
            if (c == 0 || arrayList18.isEmpty() || !(t7VarCL == t7.CG || t7VarCL == t7Var2)) {
                rwVar = null;
            } else {
                rwVar = new rw(str2, strL22, arrayList18, c == 1);
            }
        } else {
            rwVar = null;
        }
        if (qcVar != null && (!(qcVar instanceof f88.qc) || !(zVar2.D instanceof rc))) {
            zVar2.D = qcVar;
        }
        if (rwVar != null) {
            zVar2.D = rwVar;
        }
        if (blVar.B()) {
            String strL23 = blVar.L();
            String strL24 = blVar.L();
            int iP13 = blVar.P();
            if (iP13 == 0) {
                s8Var = s8.CG;
            } else if (iP13 != 1) {
                s8Var = iP13 != 2 ? s8.CJ : s8.CF;
            } else {
                s8Var = s8.CH;
            }
            String strK9 = blVar.K();
            int iD17 = blVar.D();
            ?? arrayList19 = b9Var;
            if (iD17 != 0) {
                arrayList19 = new ArrayList(iD17);
                do {
                    String strL25 = blVar.L();
                    String strL26 = blVar.L();
                    int iP14 = blVar.P();
                    if (iP14 == 0) {
                        scVar = sg.INSTANCE;
                    } else if (iP14 == 1) {
                        scVar = sd.INSTANCE;
                    } else if (iP14 == 2) {
                        scVar = s9.INSTANCE;
                    } else if (iP14 == 3) {
                        scVar = new sc(blVar.L());
                    } else if (iP14 != 4) {
                        List listM = blVar.M();
                        int iD18 = blVar.D();
                        ?? arrayList20 = b9Var;
                        if (iD18 != 0) {
                            arrayList20 = new ArrayList(iD18);
                            do {
                                arrayList20.add(new s7.b(blVar.H(), blVar.L(), blVar.L()));
                                iD18--;
                            } while (iD18 > 0);
                        }
                        Integer numH3 = blVar.H();
                        int iP15 = blVar.P();
                        if (iP15 == 0) {
                            sjVar = sj.CG;
                        } else if (iP15 != 1) {
                            sjVar = iP15 != 2 ? sj.CJ : sj.CF;
                        } else {
                            sjVar = sj.CH;
                        }
                        int iP16 = blVar.P();
                        scVar = new sf(listM, arrayList20, numH3, sjVar, iP16 != 0 ? iP16 != 1 ? sk.CH : sk.CG : sk.CF, blVar.K(), blVar.B() ? new s7.c(blVar.L(), blVar.L(), blVar.H(), blVar.L(), blVar.K(), blVar.H(), blVar.H(), blVar.L(), blVar.L()) : null, blVar.K(), blVar.H(), blVar.K(), blVar.B(), blVar.H(), blVar.K());
                    } else {
                        scVar = new sb(blVar.B());
                    }
                    arrayList19.add(new s7.f(strL25, strL26, scVar));
                    iD17--;
                } while (iD17 > 0);
            }
            s7.d dVar = blVar.B() ? new s7.d(blVar.L(), blVar.G(), blVar.B()) : null;
            String strK10 = blVar.K();
            boolean zB7 = blVar.B();
            String strK11 = blVar.K();
            String strL27 = blVar.L();
            String strL28 = blVar.L();
            Set set3 = h9.B;
            s7 s7Var = new s7(strL23, strL24, arrayList19, strK11, zVar2.G, strK9, s8Var, strL27, strL28, dVar, strK10);
            if (zB7 && (!s7Var.G.isEmpty() || b8Var2 != b8Var || t7Var3 == t7Var2 || t7Var3 == t7Var)) {
                zVar2.D = s7Var;
                zVar2.F = null;
            } else {
                t0 t0Var2 = zVar2.D;
                if ((t0Var2 != null ? f07.b5.BF(t0Var2) : null) == sVar) {
                    zVar2.D = null;
                }
            }
        }
        int iP17 = blVar.P();
        if (iP17 == 0) {
            int iP18 = blVar.P();
            if (iP18 == 0) {
                sxVar = sx.CG;
            } else if (iP18 != 1) {
                sxVar = iP18 != 2 ? sx.CJ : sx.CH;
            } else {
                sxVar = sx.CF;
            }
            zVar2 = f.B(zVar2, new sz(sxVar));
        } else if (iP17 == 1) {
            zVar2 = f.B(zVar2, q8.INSTANCE);
        } else if (iP17 == 2) {
            z zVarB = f.B(zVar2, r5.INSTANCE);
            zVarB.K = zVar2.K;
            zVar2 = zVarB;
        } else if (iP17 == 3) {
            zVar2 = f.B(zVar2, null);
        } else if (iP17 == 4) {
            int iP19 = blVar.P();
            if (iP19 == 0) {
                pxVar = px.CF;
            } else if (iP19 == 1) {
                pxVar = px.CG;
            } else if (iP19 != 2) {
                pxVar = iP19 != 3 ? px.CJ : px.CK;
            } else {
                pxVar = px.CH;
            }
            zVar2 = f.B(zVar2, new pz(pxVar));
        }
        String strL29 = blVar.L();
        f88.b8 b8VarCK2 = CK(blVar);
        t7 t7VarCL2 = CL(blVar);
        String strL30 = blVar.B() ? blVar.L() : null;
        f88.b6 b6VarB4 = m.B2(blVar);
        String strK12 = blVar.K();
        int iP20 = blVar.P();
        f88.b9 b9Var2 = null;
        if (iP20 != 0) {
            b9Var2 = iP20 != 1 ? iP20 != 2 ? f88.b9.CH : f88.b9.CG : f88.b9.CF;
        }
        String strK13 = blVar.K();
        String strK14 = blVar.K();
        jp jpVar = null;
        if (blVar.B()) {
            String strL31 = blVar.L();
            jn jnVar = null;
            switch (blVar.P()) {
                case 0:
                    break;
                case 1:
                case 9:
                    jnVar = jn.CF;
                    break;
                case 2:
                    jnVar = jn.CG;
                    break;
                case 3:
                    jnVar = jn.CH;
                    break;
                case 4:
                    jnVar = jn.CJ;
                    break;
                case 5:
                    jnVar = jn.CK;
                    break;
                case 6:
                    jnVar = jn.CL;
                    break;
                case 7:
                    jnVar = jn.CM;
                    break;
                case 8:
                default:
                    jnVar = jn.CN;
                    break;
            }
            jpVar = new jp(strL31, jnVar);
        }
        f88.b7 b7Var = blVar.P() == 0 ? f88.b7.CF : f88.b7.CG;
        t4 t4Var = null;
        if (blVar.B()) {
            int iD19 = blVar.D();
            ?? arrayList21 = b9Var;
            if (iD19 != 0) {
                arrayList21 = new ArrayList(iD19);
                do {
                    arrayList21.add(C4(blVar));
                    iD19--;
                } while (iD19 > 0);
            }
            t4Var = new t4(arrayList21);
        }
        int iP21 = blVar.P();
        if (iP21 != 0) {
            gVar = null;
            if (iP21 == 1) {
                String strL32 = blVar.L();
                String strL33 = blVar.B() ? blVar.L() : null;
                String strK15 = blVar.K();
                String strK16 = blVar.K();
                String strK17 = blVar.K();
                String strK18 = blVar.K();
                String strK19 = blVar.K();
                f88.z zVar3 = f.B;
                gVar = new f88.b3.g(strL32, strL33, blVar.L(), blVar.K(), blVar.K(), strK15, strK18, strK17, c89.bd.F(strK19), strK16, blVar.K(), blVar.K(), null, 4096);
            }
        } else {
            gVar = new f88.b3.g(blVar.L(), blVar.L(), blVar.L(), blVar.K(), null, null, null, null, null, null, null, null, blVar.K(), 4080);
        }
        f88.z zVar4 = f.B;
        t0 t0Var3 = zVar2.D;
        List list5 = zVar2.K;
        int iP22 = blVar.P();
        if (iP22 != 0) {
            t1Var = iP22 != 1 ? t5.INSTANCE : t2.INSTANCE;
        } else {
            t1Var = new t1(blVar.K());
        }
        t6 t6Var = zVar2.F;
        if (t6Var != null) {
            t1Var = t6Var;
        }
        int iD20 = blVar.D();
        ?? arrayList22 = b9Var;
        if (iD20 != 0) {
            arrayList22 = new ArrayList(iD20);
            do {
                arrayList22.add(R(blVar));
                iD20--;
            } while (iD20 > 0);
        }
        int iD21 = blVar.D();
        ?? arrayList23 = b9Var;
        if (iD21 != 0) {
            arrayList23 = new ArrayList(iD21);
            do {
                arrayList23.add(new c84.fg(blVar.G(), (int) blVar.G(), blVar.H()));
                iD21--;
            } while (iD21 > 0);
        }
        String strK20 = blVar.K();
        Integer numH4 = blVar.H();
        String strK21 = blVar.K();
        boolean zB8 = blVar.B();
        boolean zB9 = blVar.B();
        boolean zB10 = blVar.B();
        f88.b3.h hVar = null;
        if (blVar.B()) {
            String strL34 = blVar.L();
            String strL35 = blVar.L();
            f88.z zVar5 = f.B;
            hVar = new f88.b3.h(strL34, strL35);
        }
        boolean zB11 = blVar.B();
        String strK22 = blVar.K();
        boolean zB12 = blVar.B();
        lh lhVar = null;
        if (blVar.B()) {
            switch (blVar.P()) {
                case 0:
                    lhVar = lh.CF;
                    break;
                case 1:
                    lhVar = lh.CG;
                    break;
                case 2:
                    lhVar = lh.CH;
                    break;
                case 3:
                    lhVar = lh.CJ;
                    break;
                case 4:
                    lhVar = lh.CK;
                    break;
                case 5:
                    lhVar = lh.CL;
                    break;
                case 6:
                    lhVar = lh.CM;
                    break;
                case 7:
                    lhVar = lh.CN;
                    break;
                case 8:
                    lhVar = lh.CP;
                    break;
                case 9:
                    lhVar = lh.JX;
                    break;
                case 10:
                    lhVar = lh.JZ;
                    break;
                case 11:
                    lhVar = lh.K0;
                    break;
                case 12:
                    lhVar = lh.K1;
                    break;
                case 13:
                    lhVar = lh.K2;
                    break;
                case 14:
                    lhVar = lh.K3;
                    break;
                case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                    lhVar = lh.K4;
                    break;
                case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                    lhVar = lh.K5;
                    break;
                case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                    lhVar = lh.K6;
                    break;
                default:
                    lhVar = lh.K7;
                    break;
            }
        }
        f88.b3.j jVar = null;
        if (blVar.B()) {
            String strL36 = blVar.L();
            String strL37 = blVar.L();
            Integer numH5 = blVar.H();
            f88.z zVar6 = f.B;
            String strB = g65.p.B(strL36);
            if (strB != null) {
                if (numH5 == null || 1 > (iIntValue = numH5.intValue()) || iIntValue >= 65536) {
                    numH5 = null;
                }
                jVar = new f88.b3.j(numH5, strB, strL37);
            }
        }
        f88.b3 b3Var = new f88.b3(strL29, strK12, jpVar, b6VarB4, t7VarCL2, t0Var3, t1Var, gVar, b9Var2, zB8, arrayList22, blVar.K(), list5, b8VarCK2, blVar.K(), blVar.K(), numH4, strL30, t4Var, arrayList23, blVar.B() ? new f88.b3.d((int) blVar.G(), blVar.G(), blVar.G()) : null, zB12, b7Var, lhVar, strK14, blVar.B() ? new f88.b3.c(blVar.L(), blVar.B()) : null, (int) blVar.G(), blVar.B() ? C(blVar) : null, strK21, zB9, zB10, strK13, strK22, null, blVar.B() ? new f88.b3.k(blVar.L(), blVar.K(), blVar.B()) : null, jVar, strK20, hVar, zB11, 0, 2);
        String strL38 = blVar.L();
        Object obj2 = zVar2.H;
        if (obj2 == null) {
            obj2 = b3Var;
        }
        f88.bd bdVar = zVar2.J;
        if (bdVar == null) {
            bdVar = new f88.bd(strL38.length() == 0 ? p84.k.CG : p83.b.B(strL38), b0.c.CJ(b3Var, strL38), p83.b.J(b9Var), p83.b.J(b9Var), 8);
        }
        return new e98.bk(obj2, bdVar);
    }
}
