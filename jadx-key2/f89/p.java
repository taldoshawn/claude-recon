package f89;

import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Process;
import android.view.View;
import android.window.OnBackInvokedDispatcher;
import b70.b0;
import c72.c3;
import c84.c8;
import c84.cd;
import c84.d0;
import c84.d7;
import c84.fj;
import com.anthropic.claude.deeplink.NewWindowActivity;
import com.anthropic.claude.mainactivity.MainActivity;
import d0.bt;
import d0.c2;
import d54.bc7;
import d54.bf2;
import d54.n8;
import d54.ss;
import d54.t5;
import d54.tb;
import d98.fq;
import e32.g0;
import e4.cx;
import e4.dz;
import e4.f4;
import e58.cz;
import f04.f2;
import f04.fx;
import f60.dc;
import f60.fb;
import f60.g5;
import f60.gz;
import f60.h0;
import f60.h2;
import f60.hc;
import f60.hd;
import f60.hf;
import f60.jc;
import f60.jk;
import f60.jp;
import f60.jq;
import f60.jr;
import f84.dl;
import f88.cg;
import f88.ch;
import f88.d2;
import f88.dw;
import f88.dx;
import f88.f0;
import f88.f1;
import f88.f7;
import f88.f8;
import f88.k3;
import f88.k7;
import f88.k8;
import f88.kb;
import f88.kg;
import f88.km;
import f88.kp;
import f88.kq;
import f88.ks;
import f88.kt;
import f88.kv;
import f88.kw;
import f88.l1;
import f88.l6;
import f88.ls;
import f88.lt;
import f88.lv;
import f88.lw;
import f88.lx;
import f88.lz;
import f88.m0;
import f88.m2;
import f88.m3;
import f88.m4;
import f88.m8;
import f88.m9;
import f88.n7;
import f88.pk;
import f88.t8;
import f88.t9;
import f88.tc;
import f88.td;
import f88.tp;
import f88.tq;
import f88.ts;
import f88.tx;
import f88.v1;
import f88.v5;
import f88.v9;
import f88.vc;
import f88.vf;
import f88.vl;
import f88.vv;
import f92.c5;
import g04.b3;
import g04.b8;
import g4.bl;
import g4.cv;
import g4.d1;
import g8.c0;
import g82.bh;
import g82.cj;
import h0.bg;
import h0.bw;
import h0.j9;
import h0.jh;
import h0.kl;
import h4.bn;
import h9.b7;
import h9.bf;
import h9.bs;
import h9.c6;
import h9.cf;
import h9.cs;
import h9.ct;
import h9.m;
import i05.bz;
import i13.cb;
import j4.p;
import j93.b4;
import j93.cq;
import java.util.ArrayList;
import java.util.Collection;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Set;
import java.util.SimpleTimeZone;
import java.util.WeakHashMap;
import k26.b9;
import k3.c1;
import k32.cp;
import k32.d5;
import k56.n4;
import m4.cm;
import m4.dt;
import m90.jm;
import org.chromium.net.R;
import p52.b2;
import p52.bc_;
import p52.bk;
import p79.b5;
import q20.bj;
import q20.br;
import q20.bv;

/* JADX INFO: loaded from: classes.dex */
public abstract class p {
    public static volatile i9.d B = null;
    public static volatile i9.d C = null;
    public static final float D = 48.0f;
    public static volatile boolean F = true;

    /* JADX WARN: Code duplicated, block: B:29:0x0056  */
    public static final void B(List list, i9.d dVar, h9.m mVar, int i) {
        boolean z;
        bf bfVar = (bf) mVar;
        bfVar.CG(-1221529657);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = ((i & 8) == 0 ? bfVar.L(list) : bfVar.N(list) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= bfVar.N(dVar) ? 32 : 16;
        }
        if (bfVar.C1((i24 & 19) != 18, i24 & 1)) {
            dt dtVar = (dt) bfVar.Q(cm.X);
            if ((i24 & 14) != 4) {
                z = false;
                if ((i24 & 8) != 0 && bfVar.N(list)) {
                    z = true;
                }
            } else {
                z = true;
            }
            boolean zL = bfVar.L(dtVar) | z;
            Object objBV = bfVar.BV();
            if (zL || objBV == h9.l.B) {
                objBV = new g25.g((Object) list, (Object) dtVar, (byte) 26);
                bfVar.CQ(objBV);
            }
            g86.r.G((p69.b) objBV, dVar, bfVar, i24 & 112);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new g0(list, dVar, i, (byte) 11);
        }
    }

    public static final boolean B0(List list, String... strArr) {
        if (list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            for (String str2 : strArr) {
                if (p79.x.CF(str, str2, true)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static bt B1() {
        long[] jArr = c2.B;
        return new bt();
    }

    public static final boolean B2(dx dxVar, String str) {
        Collection<k3> collectionValues = dxVar.B.values();
        if ((collectionValues instanceof Collection) && collectionValues.isEmpty()) {
            return false;
        }
        for (k3 k3Var : collectionValues) {
            String str2 = k3Var.B4;
            if ((str2 != null ? str2.equals(str) : false) && (k3Var.M || k3Var.B5 == null)) {
                return true;
            }
        }
        return false;
    }

    public static final boolean B3(g04.h hVar, String str) {
        return B5(hVar, str, new g04.g((byte) 4)) != null;
    }

    public static final kt B4(g04.h hVar, String str, b3 b3Var) {
        kt ktVarB5 = B5(hVar, str, new g04.g((byte) 3));
        if (ktVarB5 == null) {
            return null;
        }
        CG(hVar, ktVarB5, b3Var);
        return ktVarB5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final kt B5(g04.h hVar, String str, p69.g gVar) {
        Object objPrevious;
        p83.j jVarC9 = hVar.C9();
        ListIterator listIterator = jVarC9.listIterator(((p52.b) jVarC9).B());
        while (true) {
            objPrevious = null;
            if (!listIterator.hasPrevious()) {
                break;
            }
            objPrevious = listIterator.previous();
            kw kwVar = (kw) objPrevious;
            if (kwVar instanceof kt) {
                kt ktVar = (kt) kwVar;
                if (((Boolean) gVar.invoke(ktVar.KB)).booleanValue()) {
                    k3 k3Var = ktVar.CF;
                    String str2 = k3Var != null ? k3Var.B : null;
                    if (str2 != null ? str2.equals(str) : false) {
                        break;
                    }
                } else {
                    continue;
                }
            }
        }
        kt ktVar2 = objPrevious instanceof kt ? (kt) objPrevious : null;
        if (ktVar2 == null) {
            return null;
        }
        CR(hVar, kp.CH, ktVar2.CG.B);
        return ktVar2;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0058  */
    /* JADX WARN: Code duplicated, block: B:85:0x01f4 A[PHI: r0
      0x01f4: PHI (r0v14 f88.k3) = (r0v13 f88.k3), (r0v22 f88.k3) binds: [B:76:0x01d5, B:84:0x01f2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:87:0x0200 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:88:0x0202  */
    /* JADX WARN: Code duplicated, block: B:90:0x0205  */
    /* JADX WARN: Code duplicated, block: B:92:0x020b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.util.Map, p83.l] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r3v13, types: [java.util.HashSet] */
    /* JADX WARN: Type inference failed for: r3v8, types: [p52.bc_] */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.util.Set] */
    public static final void B6(g04.h hVar, hf hfVar, b3 b3Var, Long l, boolean z) {
        d0 d0Var;
        Object objPrevious;
        Long lValueOf;
        tx txVar;
        tx txVar2;
        String str;
        ?? hashSet;
        Object next;
        fj fjVar;
        m3 m3Var;
        m3 m3Var2;
        ts tsVar;
        String strFJ = hfVar.FJ();
        List listC = hVar.BL().C();
        ListIterator listIterator = listC.listIterator(listC.size());
        while (true) {
            boolean zHasPrevious = listIterator.hasPrevious();
            d0Var = d0.CG;
            objPrevious = null;
            if (!zHasPrevious) {
                break;
            }
            objPrevious = listIterator.previous();
            k3 k3Var = (k3) objPrevious;
            if (k3Var.D == d0Var) {
                if (!k3Var.M) {
                    break;
                }
                tp tpVarCX = CX(hVar, k3Var.B);
                if ((tpVarCX != null ? tpVarCX.N : null) != null) {
                    break;
                }
            }
        }
        k3 k3Var2 = (k3) objPrevious;
        if (k3Var2 == null) {
            lValueOf = null;
        } else {
            lValueOf = k3Var2.K;
            if (lValueOf == null) {
                tp tpVarCX2 = CX(hVar, k3Var2.B);
                if (tpVarCX2 == null || (tsVar = tpVarCX2.B) == null) {
                    lValueOf = null;
                } else {
                    lValueOf = Long.valueOf(tsVar.B());
                }
            }
        }
        Long lValueOf2 = lValueOf != null ? Long.valueOf(b3Var.B - lValueOf.longValue()) : null;
        String str2 = null;
        ?? r2 = 0;
        hVar.X(null);
        hVar.F7(hVar.D8().C(null));
        int iB7 = f52.f.B7(hfVar);
        if (iB7 == -1) {
            o80.k.X();
            return;
        }
        String str3 = null;
        boolean z8 = false;
        boolean z10 = false;
        String str4 = null;
        String str5 = null;
        c8 c8Var = null;
        vl vlVar = null;
        String str6 = null;
        String str7 = null;
        boolean z11 = false;
        l6 l6Var = null;
        String str8 = null;
        Long l52 = null;
        if (iB7 != 0) {
            hc hcVar = (hc) hfVar;
            jr jrVarB39 = hcVar.B51().B39();
            String strJF = jrVarB39.JF();
            cd cdVarCF = hcVar.B51().CF();
            List listB40 = hcVar.B40();
            List listB39 = hcVar.B39();
            String strJF2 = jrVarB39.JF();
            if (strJF2 == null) {
                d5 d5Var = new d5("00000000-0000-4000-8000-000000000000");
                if (!hcVar.B43()) {
                    d5Var = null;
                }
                strJF2 = null;
                if (d5Var != null) {
                    strJF2 = d5Var.B;
                }
            }
            jk jkVarB50 = hcVar.B50();
            k8 k8Var = jkVarB50 != null ? new k8(jkVarB50.B39(), jkVarB50.B38(), 0) : null;
            List listB46 = hcVar.B46();
            Boolean boolB49 = hcVar.B49();
            boolean z12 = jrVarB39 instanceof jq;
            jq jqVar = z12 ? (jq) jrVarB39 : null;
            String strD = jqVar != null ? jqVar.D() : null;
            jq jqVar2 = z12 ? (jq) jrVarB39 : null;
            String strC = jqVar2 != null ? jqVar2.C() : null;
            m2 m2VarB47 = hcVar.B47();
            List listB42 = hcVar.B42();
            b9 b9VarB45 = hcVar.B45();
            k3 k3VarBF = BF(hVar, strFJ, strJF, cdVarCF, listB40, listB39, strJF2, k8Var, listB46, boolB49, strD, strC, m2VarB47, listB42, b9VarB45 != null ? b9VarB45.L() : null);
            List listS = p52.v.S(v5.B(f08.b.B4(strFJ, 0), strFJ, 0, hcVar.getText(), true, p52.b9.CF, false));
            String strPV = hcVar.PV();
            boolean z13 = hcVar.B51().B39() instanceof jq;
            Set setB44 = hcVar.B44();
            fb fbVarB41 = hcVar.B51().N().B41();
            lx lxVar = lx.CH;
            R(hVar, k3VarBF, listS, strPV, l, z13, setB44, lxVar, false, false, false, false, false, fbVarB41);
            if (z) {
                C0(hVar, hcVar.PV(), lxVar, lw.CH, 8);
            }
            hVar.BS(new g04.g((byte) 5));
        } else {
            hd hdVar = (hd) hfVar;
            k3 k3VarD = gz.D(hVar.BL(), hdVar);
            k3 k3VarQ = k3VarD != null ? gz.Q(hVar.BL(), k3VarD) : null;
            k3 k3Var3 = null;
            if (k3VarQ != null && (str = k3VarQ.C) != null) {
                k3Var3 = (k3) fq.H(hVar.BL().B, str);
            }
            h2 h2VarB39 = hdVar.B39();
            h0 h0Var = h2VarB39 instanceof h0 ? (h0) h2VarB39 : null;
            String strFJ2 = h0Var != null ? h0Var.FJ() : null;
            k3 k3Var4 = k3Var3;
            if (k3Var3 == null) {
                ?? r10 = hVar.BL().B;
                String strB38 = strFJ2;
                if (strFJ2 == null) {
                    strB38 = hdVar.B38();
                }
                k3Var4 = (k3) r10.get(strB38 != null ? new d5(strB38) : null);
                if (k3Var4 != null) {
                    String strPV2 = hdVar.PV();
                    String str9 = k3Var4.B;
                    int i = k3Var4.F + 1;
                    if (k3VarQ == null) {
                        txVar = tx.D;
                    } else {
                        if (k3Var3 == null) {
                            k3VarQ = null;
                        }
                        if (k3VarQ != null) {
                            txVar2 = k3VarQ.B6;
                            txVar = txVar2;
                            if (txVar2 == null) {
                                txVar = tx.D;
                            }
                        } else {
                            txVar = tx.D;
                        }
                    }
                    k3 k3Var5 = new k3(strPV2, str9, d0Var, i, false, false, null, null, null, null, cd.CH, null, false, false, null, null, null, null, null, null, null, null, null, null, null, txVar, false, null, null, null, false, null, null, false, null, false, null, null, null, false, null, false, null, false, false, false, false, false, null, null, null, false, false, null, false, -67111456, Integer.MAX_VALUE);
                    hVar.BS(new g04.g((byte) 7));
                    CF(hVar, new kt(null, k3Var5, strFJ2, l, false, null, false, false, false, false, false, null, null, 4194280));
                }
            } else {
                String strPV3 = hdVar.PV();
                String str10 = k3Var4.B;
                int i24 = k3Var4.F + 1;
                if (k3VarQ == null) {
                    txVar = tx.D;
                } else {
                    if (k3Var3 == null) {
                        k3VarQ = null;
                    }
                    if (k3VarQ != null) {
                        txVar2 = k3VarQ.B6;
                        txVar = txVar2;
                        if (txVar2 == null) {
                            txVar = tx.D;
                        }
                    } else {
                        txVar = tx.D;
                    }
                }
                k3 k3Var6 = new k3(strPV3, str10, d0Var, i24, false, false, null, null, null, null, cd.CH, null, false, false, null, null, null, null, null, null, null, null, null, null, null, txVar, false, null, null, null, false, null, null, false, null, false, null, null, null, false, null, false, null, false, false, false, false, false, null, null, null, false, false, null, false, -67111456, Integer.MAX_VALUE);
                hVar.BS(new g04.g((byte) 7));
                CF(hVar, new kt(null, k3Var6, strFJ2, l, false, null, false, false, false, false, false, null, null, 4194280));
            }
        }
        hVar.BS(new g04.g((byte) 6));
        g5 g5VarBD = fx.BD(hfVar.CG());
        if (g5VarBD != null) {
            boolean zB47 = hfVar.CG().N().B47();
            String strD2 = g5VarBD.D();
            f1 f1VarM = hVar.M();
            boolean zQ = true;
            if (f1VarM != null && (m3Var2 = f1VarM.B2) != null) {
                zQ = m3Var2.Q();
            }
            f1 f1VarM2 = hVar.M();
            if (f1VarM2 == null || (m3Var = f1VarM2.B2) == null || (fjVar = m3Var.B3()) == null) {
                fjVar = new fj(null, str2, false, 126, false, false);
            }
            hVar.D2(new f1(zB47, strD2, (String) null, (String) null, (String) null, (n7) null, (Long) null, str3, z8, z10, str4, str5, c8Var, vlVar, str6, str7, (p80.n) null, z11, l6Var, str8, l52, new m3((kb) null, (vv) null, (m9) null, 0, false, false, (v1) null, zQ, false, false, fjVar, (p83.n) null, (d2) null, (f0) null, (d7) null, (Boolean) null, (Boolean) null, (pk) null, (Boolean) null, (l1) null, (p83.f) null, (p83.f) null, (p83.f) null, 0, (vf) null, (m4) null, false, false, false, (p83.l) null, false, false, false, false, false, (m8) null, -2305, 63), 4194300));
        }
        String strPV4 = hfVar.PV();
        k7 intent = hfVar.getIntent();
        int i39 = b8.C;
        if (intent.B53()) {
            dx dxVarBL = hVar.BL();
            String strFJ3 = intent.FJ();
            Collection collectionValues = dxVarBL.B.values();
            ArrayList arrayList = new ArrayList();
            for (Object obj : collectionValues) {
                k3 k3Var7 = (k3) obj;
                if (!k3Var7.M && k3Var7.D == d0Var) {
                    Iterator it = p78.t.BQ(new dw(dxVarBL, k3Var7.B, (byte) (r2 == true ? 1 : 0)), 1).iterator();
                    do {
                        next = null;
                        if (!it.hasNext()) {
                            break;
                        } else {
                            next = it.next();
                        }
                    } while (((k3) next).D == d0Var);
                    k3 k3Var8 = (k3) next;
                    String str11 = k3Var8 != null ? k3Var8.B : null;
                    if (str11 != null ? str11.equals(strFJ3) : false) {
                        arrayList.add(obj);
                    }
                }
            }
            hashSet = new HashSet();
            int size = arrayList.size();
            int i100 = 0;
            while (i100 < size) {
                Object obj2 = arrayList.get(i100);
                i100++;
                ss.B0(((k3) obj2).B, hashSet);
            }
        } else {
            hashSet = bc_.CF;
        }
        hVar.B3(hVar.BC().BB(new d5(strPV4), new tp(new tq(intent, b3Var.B, b3Var.F, b3Var.C, lValueOf2), strPV4, hashSet, -12)));
        tp tpVar = (tp) bk.B9(hVar.BC(), new d5(strPV4));
        kv kvVarG = dc.G(hVar);
        if (kvVarG != null) {
            if (!(hVar instanceof jc) || p70.q.H(((dl) ((jc) hVar)).G2(tpVar), kvVarG.N)) {
                b8.J(hVar);
            }
        }
    }

    public static /* synthetic */ void B7(g04.h hVar, hf hfVar, b3 b3Var, boolean z, int i) {
        if ((i & 8) != 0) {
            z = false;
        }
        B6(hVar, hfVar, b3Var, null, z);
    }

    public static long B8(int i, int i24, int i39, int i100, int i101, int i102, int i103, int i104) {
        long j = i - (i24 <= 2 ? 1 : 0);
        long jB0 = t.B0(j, 400L);
        int i105 = (int) (j - (400 * jB0));
        return (((((((((long) ((((((((i24 > 2 ? -3 : 9) + i24) * 153) + 2) / 5) + i39) - 1) + (((i105 * 365) + (i105 / 4)) - (i105 / 100)))) + (jB0 * 146097)) - 719468) * 86400000) + (((long) i100) * 3600000)) + (((long) i101) * 60000)) + (((long) i102) * 1000)) + ((long) i103)) - ((long) i104);
    }

    public static long B9(int i, int i24, int i39, int i100, int i101, int i102, int i103, int i104) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar(new SimpleTimeZone(i104, "GMT"));
        gregorianCalendar.setLenient(false);
        gregorianCalendar.set(1, i);
        gregorianCalendar.set(2, i24 - 1);
        gregorianCalendar.set(5, i39);
        gregorianCalendar.set(11, i100);
        gregorianCalendar.set(12, i101);
        gregorianCalendar.set(13, i102);
        gregorianCalendar.set(14, i103);
        return gregorianCalendar.getTimeInMillis();
    }

    public static final j6.w BB(j6.w wVar, c1 c1Var, e2.r rVar, h9.m mVar, int i, int i24) {
        boolean z;
        boolean z8;
        bf bfVar = (bf) mVar;
        bfVar.CD(1359671626);
        bfVar.CD(140974519);
        bfVar.Z(false);
        if (rVar == null) {
            bfVar.CD(141077553);
            bfVar.Z(false);
            z = true;
        } else {
            bfVar.CD(974382951);
            z = !((Boolean) bfVar.Q(cq.B)).booleanValue();
            bfVar.Z(false);
        }
        if (z) {
            bfVar.Z(false);
            return wVar;
        }
        boolean zBooleanValue = ((Boolean) h47.d.BN(rVar, bfVar, (i >> 6) & 14).getValue()).booleanValue();
        int i39 = (i & 14) | ((i << 3) & 896);
        bfVar.CD(-1487097312);
        if (zBooleanValue) {
            bfVar.CD(1123595912);
            z8 = !((dt) bfVar.Q(cm.X)).C();
            bfVar.Z(false);
        } else {
            bfVar.CD(471725161);
            bfVar.Z(false);
            z8 = true;
        }
        if (!z8) {
            j93.b3 b3Var = b4.B;
            j93.q qVar = b4.B(bfVar).DT;
            float f = 1.0f;
            boolean zH = bfVar.H(1.0f);
            boolean z10 = true;
            if ((((i39 & 896) ^ 384) <= 256 || !bfVar.L(c1Var)) && (i39 & 384) != 256) {
                z10 = false;
            }
            wVar = k0.l.H(wVar, (p69.g) g51.r.C(bfVar, bfVar.L(qVar) | z10 | zH, new bc7(f, (Object) c1Var, (Object) qVar, (byte) 15)));
        }
        bfVar.Z(false);
        bfVar.Z(false);
        return wVar;
    }

    public static String BC(long j) {
        if (j < -12219292800000L) {
            GregorianCalendar gregorianCalendar = new GregorianCalendar(new SimpleTimeZone(0, "UTC"));
            gregorianCalendar.setTimeInMillis(j);
            StringBuilder sb = new StringBuilder(24);
            C7(sb, gregorianCalendar.get(1), 4);
            sb.append('-');
            C7(sb, gregorianCalendar.get(2) + 1, 2);
            sb.append('-');
            C7(sb, gregorianCalendar.get(5), 2);
            sb.append('T');
            C7(sb, gregorianCalendar.get(11), 2);
            sb.append(':');
            C7(sb, gregorianCalendar.get(12), 2);
            sb.append(':');
            C7(sb, gregorianCalendar.get(13), 2);
            sb.append('.');
            C7(sb, gregorianCalendar.get(14), 3);
            sb.append('Z');
            return sb.toString();
        }
        long jB0 = t.B0(j, 86400000L);
        int iB0 = (int) (j - (t.B0(j, 86400000L) * 86400000));
        long j30 = jB0 + 719468;
        long jB1 = t.B0(j30, 146097L);
        int i = (int) (j30 - (146097 * jB1));
        int i24 = (((i - (i / 1460)) + (i / 36524)) - (i / 146096)) / 365;
        int i39 = (int) (((long) i24) + (jB1 * 400));
        int i100 = i - (((i24 * 365) + (i24 / 4)) - (i24 / 100));
        int i101 = ((i100 * 5) + 2) / 153;
        int i102 = (i100 - (((i101 * 153) + 2) / 5)) + 1;
        int i103 = i101 < 10 ? i101 + 3 : i101 - 9;
        int[] iArr = {(i103 > 2 ? 0 : 1) + i39, i103, i102};
        int i104 = iB0 / 3600000;
        int i105 = iB0 - (3600000 * i104);
        int i106 = i105 / 60000;
        int i107 = i105 - (60000 * i106);
        int i108 = i107 / 1000;
        StringBuilder sb2 = new StringBuilder(24);
        C7(sb2, iArr[0], 4);
        sb2.append('-');
        C7(sb2, iArr[1], 2);
        sb2.append('-');
        C7(sb2, iArr[2], 2);
        sb2.append('T');
        C7(sb2, i104, 2);
        sb2.append(':');
        C7(sb2, i106, 2);
        sb2.append(':');
        C7(sb2, i108, 2);
        sb2.append('.');
        C7(sb2, i107 - (i108 * 1000), 3);
        sb2.append('Z');
        return sb2.toString();
    }

    public static g37.j BD(String str) {
        g37.f fVar = g37.f.H;
        if (str.equals("https://claude.ai")) {
            return fVar;
        }
        g37.g gVar = g37.g.H;
        if (str.equals("https://claude-ai.staging.ant.dev")) {
            return gVar;
        }
        g37.h hVar = g37.h.H;
        if (str.equals("https://api-staging.anthropic.com")) {
            return hVar;
        }
        g37.b bVar = g37.b.H;
        if (str.equals("http://10.0.2.2:8000")) {
            return bVar;
        }
        return str.equals("http://localhost:8000") ? g37.d.H : new g37.c(str);
    }

    public static final k3 BF(g04.h hVar, String str, String str2, cd cdVar, List list, List list2, String str3, k8 k8Var, List list3, Boolean bool, String str4, String str5, m2 m2Var, List list4, String str6) {
        k3 k3Var;
        int i = -1;
        if (str2 != null && (k3Var = (k3) fq.H(hVar.BL().B, str2)) != null) {
            i = k3Var.F;
        }
        return new k3(str, str2, d0.CF, i + 1, false, false, null, null, null, str3, cdVar, bool, m2Var == m2.CG, m2Var == m2.CH, cdVar == cd.CN ? new km(str6, 0) : null, list4, str4, str5, p83.b.D(list2), p83.b.D(list), null, null, null, null, null, null, false, null, null, null, false, null, null, m2Var == m2.CF, null, false, null, null, null, false, k8Var, false, p83.b.D(list3), false, !list3.isEmpty(), false, false, false, null, null, null, false, false, null, false, -2096656, 2147401211);
    }

    public static final int BG(int i, int i24) {
        return (i >> i24) & 31;
    }

    public static final boolean BH(n1.v vVar) {
        n1.b8 b8Var = n1.b4.X;
        bt btVar = vVar.CF;
        Object objJ = btVar.J(b8Var);
        if (objJ == null) {
            objJ = null;
        }
        if (p70.q.H(objJ, j7.l.B)) {
            return false;
        }
        return btVar.C(n1.t.J) || btVar.C(n1.t.K);
    }

    public static final boolean BJ(br brVar) {
        bj bjVarC;
        bv bvVar = brVar.F;
        return bvVar != null && (bjVarC = bvVar.C()) != null && bjVarC.C.equals("application") && b5.C5(bjVarC.D, "connect+", false);
    }

    public static final boolean BK(Intent intent) {
        return p70.q.H(intent.getAction(), "android.intent.action.MAIN") && intent.hasCategory("android.intent.category.LAUNCHER") && intent.getData() == null && (intent.getFlags() & 402653184) == 402653184 && !g28.c.D(intent, "com.anthropic.claude.intent.extra.NEW_WINDOW", false) && !h94.b.H(intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void BL(g04.h hVar, String str) {
        int iNextIndex;
        p83.j jVarC9 = hVar.C9();
        ListIterator listIterator = jVarC9.listIterator(((p52.b) jVarC9).B());
        while (true) {
            iNextIndex = -1;
            if (!listIterator.hasPrevious()) {
                break;
            }
            kw kwVar = (kw) listIterator.previous();
            if (kwVar instanceof kt) {
                kt ktVar = (kt) kwVar;
                if (ktVar.KB.isOpen() && p70.q.H(ktVar.CG.B, str)) {
                    iNextIndex = listIterator.nextIndex();
                    break;
                }
            }
        }
        if (iNextIndex >= 0) {
            p83.j jVarC10 = hVar.C9();
            Object obj = hVar.C9().get(iNextIndex);
            obj.getClass();
            hVar.BZ(((p84.b) jVarC10).set(iNextIndex, (Object) kt.B((kt) obj, null, null, null, false, null, null, false, null, null, false, false, true, false, false, null, 4128767)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void BM(g04.h hVar, String str) {
        int iNextIndex;
        p83.j jVarC9 = hVar.C9();
        ListIterator listIterator = jVarC9.listIterator(((p52.b) jVarC9).B());
        while (true) {
            iNextIndex = -1;
            if (!listIterator.hasPrevious()) {
                break;
            }
            kw kwVar = (kw) listIterator.previous();
            if (kwVar instanceof kt) {
                kt ktVar = (kt) kwVar;
                if (ktVar.K0 && p70.q.H(ktVar.KB, lv.CH) && p70.q.H(ktVar.CG.B, str)) {
                    iNextIndex = listIterator.nextIndex();
                    break;
                }
            }
        }
        if (iNextIndex < 0) {
            return;
        }
        Object obj = hVar.C9().get(iNextIndex);
        obj.getClass();
        kt ktVar2 = (kt) obj;
        p83.j jVarC10 = hVar.C9();
        hVar.BZ(((p84.b) jVarC10).set(iNextIndex, (Object) kt.B(ktVar2, null, null, null, false, null, null, true, null, null, false, false, false, false, false, new lt(new kg(v9.INSTANCE), ktVar2.CP), 2096127)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void BN(g04.h hVar, String str) {
        int iNextIndex;
        p83.j jVarC9 = hVar.C9();
        ListIterator listIterator = jVarC9.listIterator(((p52.b) jVarC9).B());
        while (true) {
            iNextIndex = -1;
            if (!listIterator.hasPrevious()) {
                break;
            }
            kw kwVar = (kw) listIterator.previous();
            if (kwVar instanceof kt) {
                kt ktVar = (kt) kwVar;
                if (ktVar.G() && p70.q.H(ktVar.CG.B, str)) {
                    iNextIndex = listIterator.nextIndex();
                    break;
                }
            }
        }
        if (iNextIndex < 0) {
            return;
        }
        p83.j jVarC10 = hVar.C9();
        Object obj = hVar.C9().get(iNextIndex);
        obj.getClass();
        hVar.BZ(((p84.b) jVarC10).set(iNextIndex, (Object) kt.B((kt) obj, null, null, null, false, null, null, false, null, null, false, true, false, false, true, lv.CH, 1015807)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean BP(g04.h hVar, String str) {
        int iNextIndex;
        p83.j jVarC9 = hVar.C9();
        ListIterator listIterator = jVarC9.listIterator(((p52.b) jVarC9).B());
        while (true) {
            iNextIndex = -1;
            if (!listIterator.hasPrevious()) {
                break;
            }
            kw kwVar = (kw) listIterator.previous();
            if (kwVar instanceof kt) {
                kt ktVar = (kt) kwVar;
                if (p70.q.H(ktVar.KB, lx.CH) && p70.q.H(ktVar.CG.B, str) && !ktVar.CM) {
                    iNextIndex = listIterator.nextIndex();
                    break;
                }
            }
        }
        if (iNextIndex < 0) {
            return false;
        }
        p83.j jVarC10 = hVar.C9();
        Object obj = hVar.C9().get(iNextIndex);
        obj.getClass();
        hVar.BZ(((p84.b) jVarC10).set(iNextIndex, (Object) kt.B((kt) obj, null, null, null, false, null, null, false, null, null, false, false, false, false, false, null, 4194239)));
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0064  */
    /* JADX WARN: Code duplicated, block: B:21:0x006a  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void BQ(g04.h hVar, String str, String str2, Integer num, boolean z, boolean z8, boolean z10) {
        int iNextIndex;
        boolean z11;
        boolean z12;
        lw lwVar = lw.CH;
        lv lvVar = lv.CH;
        C0(hVar, str, lwVar, lvVar, 24);
        C0(hVar, str, lx.CH, lvVar, 24);
        p83.j jVarC9 = hVar.C9();
        ListIterator listIterator = jVarC9.listIterator(((p52.b) jVarC9).B());
        while (true) {
            iNextIndex = -1;
            if (!listIterator.hasPrevious()) {
                break;
            }
            kw kwVar = (kw) listIterator.previous();
            if (kwVar instanceof kt) {
                kt ktVar = (kt) kwVar;
                if (p70.q.H(ktVar.KB, lvVar) && p70.q.H(ktVar.CG.B, str)) {
                    iNextIndex = listIterator.nextIndex();
                    break;
                }
            }
        }
        if (iNextIndex >= 0) {
            Object obj = hVar.C9().get(iNextIndex);
            obj.getClass();
            kt ktVar2 = (kt) obj;
            boolean z13 = ktVar2.K4;
            boolean z14 = ktVar2.K9;
            if (!z14) {
                z11 = z8;
            }
            if (!z13) {
                z12 = z10;
            }
            if (p70.q.H(ktVar2.K1, str2) && p70.q.H(ktVar2.K2, num) && ktVar2.K3 == z && z14 == z11 && z13 == z12) {
                return;
            }
            hVar.BZ(((p84.b) hVar.C9()).set(iNextIndex, (Object) kt.B(ktVar2, null, null, null, false, null, null, false, str2, num, z, z12, false, false, z11, null, 3084287)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void BS(g04.h hVar, String str, String str2) {
        int iNextIndex;
        p83.j jVarC9 = hVar.C9();
        ListIterator listIterator = jVarC9.listIterator(((p52.b) jVarC9).B());
        while (true) {
            iNextIndex = -1;
            if (!listIterator.hasPrevious()) {
                break;
            }
            kw kwVar = (kw) listIterator.previous();
            if (kwVar instanceof kt) {
                kt ktVar = (kt) kwVar;
                if (ktVar.KB.isOpen()) {
                    k3 k3Var = ktVar.CF;
                    String str3 = k3Var != null ? k3Var.B : null;
                    if (str3 != null ? str3.equals(str2) : false) {
                        iNextIndex = listIterator.nextIndex();
                        break;
                    }
                } else {
                    continue;
                }
            }
        }
        if (iNextIndex < 0) {
            return;
        }
        Object obj = hVar.C9().get(iNextIndex);
        obj.getClass();
        kt ktVar2 = (kt) obj;
        if (ktVar2.KB instanceof lt) {
            CR(hVar, kq.CH, ktVar2.CG.B);
            return;
        }
        k3 k3Var2 = (k3) fq.H(hVar.BL().B, str);
        p83.j jVarC10 = hVar.C9();
        k3 k3Var3 = ktVar2.CG;
        hVar.BZ(((p84.b) jVarC10).set(iNextIndex, (Object) kt.B(ktVar2, null, k3.B(k3Var3, null, str, null, k3Var2 != null ? k3Var2.F + 1 : k3Var3.F, false, null, null, false, null, null, null, null, null, null, null, null, null, false, k3Var2 != null ? k3Var2.BP : k3Var3.BP, false, null, false, false, null, false, false, null, null, null, null, null, -11, 2147483135), str, false, null, null, false, null, null, false, false, false, false, false, null, 4194264)));
    }

    /* JADX WARN: Code duplicated, block: B:35:0x009a  */
    public static final void BT(g04.h hVar, String str, b3 b3Var) {
        boolean z;
        tp tpVar;
        boolean z8;
        p83.j jVarC9 = hVar.C9();
        if (jVarC9 != null && jVarC9.isEmpty()) {
            z = false;
            break;
        }
        Iterator<E> it = jVarC9.iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            kw kwVar = (kw) it.next();
            if (kwVar instanceof kt) {
                kt ktVar = (kt) kwVar;
                if (p70.q.H(ktVar.CG.B, str)) {
                    z = true;
                    if (ktVar.K9) {
                        break;
                    }
                } else {
                    continue;
                }
            }
        }
        if ((C0(hVar, str, lw.CH, lx.CH, 16) || C0(hVar, str, lv.CH, lz.CH, 16)) && (tpVar = (tp) fq.H(hVar.BC(), str)) != null) {
            ts tsVar = tpVar.B;
            tq tqVar = tsVar instanceof tq ? (tq) tsVar : null;
            if (tqVar == null) {
                return;
            }
            p83.l lVarBC = hVar.BC();
            d5 d5Var = new d5(str);
            long j = b3Var.B;
            long j30 = b3Var.F;
            long j60 = b3Var.C;
            Long lH = tqVar.H();
            Long lValueOf = Long.valueOf((lH != null ? lH.longValue() : 0L) + (b3Var.B - tqVar.D()));
            if (!tqVar.J()) {
                z8 = z;
            }
            hVar.B3(lVarBC.BB(d5Var, tp.B(tpVar, tq.C(tqVar, null, j, j30, j60, lValueOf, z8, 65), null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0, null, false, false, 0, 0, 0, null, null, null, false, null, null, null, null, null, null, -2, 65535)));
        }
    }

    public static final void BV(g04.h hVar, p69.g gVar) {
        int i = 0;
        for (kw kwVar : hVar.C9()) {
            int i24 = i + 1;
            if ((kwVar instanceof kt) && ((Boolean) gVar.invoke(kwVar)).booleanValue()) {
                hVar.BZ(((p84.b) hVar.C9()).set(i, (Object) kt.B((kt) kwVar, null, null, null, false, null, null, false, null, null, false, false, false, false, false, null, 3932159)));
            }
            i = i24;
        }
    }

    public static final void BW(g04.h hVar, String str) {
        C0(hVar, str, lx.CH, lz.CH, 24);
    }

    public static final void BX(g04.h hVar) {
        p83.j<kw> jVarC9 = hVar.C9();
        if (jVarC9 == null || !jVarC9.isEmpty()) {
            for (kw kwVar : jVarC9) {
                if (kwVar instanceof kt) {
                    kt ktVar = (kt) kwVar;
                    if (ktVar.KB.isOpen() && !ktVar.CJ) {
                        p84.f fVarBuilder = hVar.C9().builder();
                        int iB = fVarBuilder.B();
                        for (int i = 0; i < iB; i++) {
                            Object obj = fVarBuilder.get(i);
                            kt ktVar2 = obj instanceof kt ? (kt) obj : null;
                            if (ktVar2 != null && ktVar2.KB.isOpen() && !ktVar2.CJ) {
                                fVarBuilder.set(i, kt.B(ktVar2, null, null, null, true, null, null, false, null, null, false, false, false, false, false, null, 4194295));
                            }
                        }
                        hVar.BZ(fVarBuilder.G());
                        return;
                    }
                }
            }
        }
    }

    public static List BZ(i2.n nVar, int i, i2.n nVar2, boolean z, boolean z8, boolean z10) {
        List list;
        int iB0 = nVar.B0(i);
        int i24 = i + iB0;
        int iJ = nVar.J(i);
        int iJ2 = nVar.J(i24);
        int i39 = iJ2 - iJ;
        boolean z11 = false;
        if (i >= 0 && (nVar.C[(nVar.W(i) * 5) + 1] & 201326592) != 0) {
            z11 = true;
        }
        nVar2.B2(iB0);
        nVar2.B3(i39, nVar2.Z);
        if (nVar.J < i24) {
            nVar.B7(i24);
        }
        if (nVar.N < iJ2) {
            nVar.B8(iJ2, i24);
        }
        int[] iArr = nVar2.C;
        int i100 = nVar2.Z;
        int i101 = i100 * 5;
        p52.t.BF(nVar.C, iArr, i101, i * 5, i24 * 5);
        Object[] objArr = nVar2.D;
        int i102 = nVar2.L;
        System.arraycopy(nVar.D, iJ, objArr, i102, i39);
        int i103 = nVar2.B1;
        iArr[i101 + 2] = i103;
        int i104 = i100 - i;
        int i105 = i100 + iB0;
        int iK = i102 - nVar2.K(iArr, i100);
        int i106 = nVar2.Q;
        int i107 = nVar2.P;
        int length = objArr.length;
        int i108 = i100;
        while (i108 < i105) {
            if (i108 != i100) {
                int i109 = (i108 * 5) + 2;
                iArr[i109] = iArr[i109] + i104;
            }
            iArr[(i108 * 5) + 4] = i2.n.M(nVar2.K(iArr, i108) + iK, i106 >= i108 ? nVar2.N : 0, i107, length);
            if (i108 == i106) {
                i106++;
            }
            i108++;
        }
        nVar2.Q = i106;
        int iC = i2.m.C(nVar.F, i, nVar.T());
        int iC2 = i2.m.C(nVar.F, i24, nVar.T());
        if (iC < iC2) {
            ArrayList arrayList = nVar.F;
            ArrayList arrayList2 = new ArrayList(iC2 - iC);
            for (int i110 = iC; i110 < iC2; i110++) {
                i2.c cVar = (i2.c) arrayList.get(i110);
                cVar.B += i104;
                arrayList2.add(cVar);
            }
            nVar2.F.addAll(i2.m.C(nVar2.F, nVar2.Z, nVar2.T()), arrayList2);
            arrayList.subList(iC, iC2).clear();
            list = arrayList2;
        } else {
            list = p52.b9.CF;
        }
        if (!list.isEmpty()) {
            HashMap map = nVar.G;
            HashMap map2 = nVar2.G;
            if (map != null && map2 != null) {
                int size = list.size();
                for (int i111 = 0; i111 < size; i111++) {
                }
            }
        }
        int i112 = nVar2.B1;
        nVar2.BQ(i103);
        int iBD = nVar.BD(nVar.C, i);
        boolean zBJ = false;
        if (z10) {
            if (z) {
                boolean z12 = iBD >= 0;
                if (z12) {
                    nVar.BR();
                    nVar.B(iBD - nVar.Z);
                    nVar.BR();
                }
                nVar.B(i - nVar.Z);
                zBJ = nVar.BH();
                if (z12) {
                    nVar.BN();
                    nVar.N();
                    nVar.BN();
                    nVar.N();
                }
            } else {
                zBJ = nVar.BJ(i, iB0);
                nVar.BK(iJ, i39, i - 1);
            }
        }
        if (zBJ) {
            h9.p.B("Unexpectedly removed anchors");
        }
        int i113 = nVar2.S;
        int i114 = iArr[i101 + 1];
        nVar2.S = ((1073741824 & i114) != 0 ? 1 : i114 & 67108863) + i113;
        if (z8) {
            nVar2.Z = i105;
            nVar2.L = i39 + i102;
        }
        if (z11) {
            nVar2.BX(i103);
        }
        return list;
    }

    public static final void C(boolean z, e2.r rVar, kl klVar, c1 c1Var, h9.m mVar, int i) {
        boolean zBooleanValue;
        boolean z8;
        bf bfVar = (bf) mVar;
        bfVar.CG(271661131);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.M(z) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= bfVar.M(false) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i24 |= bfVar.L(rVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i24 |= bfVar.L(klVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i24 |= bfVar.L(c1Var) ? 16384 : 8192;
        }
        if (bfVar.C1((i24 & 9363) != 9362, i24 & 1)) {
            bfVar.CD(-926653108);
            long j = klVar.P;
            j93.b3 b3Var = b4.B;
            boolean zB = p51.w.B(j, b4.B(bfVar).DT.B);
            bfVar.Z(false);
            bfVar.CD(-926649801);
            if (zB) {
                bfVar.CD(-926648878);
                zBooleanValue = ((Boolean) bfVar.Q(cq.B)).booleanValue();
                bfVar.Z(false);
            } else {
                bfVar.CD(1338657091);
                bfVar.Z(false);
                zBooleanValue = false;
            }
            if (zBooleanValue) {
                bfVar.CD(-926648499);
                z8 = !b4.B(bfVar).D1;
                bfVar.Z(false);
            } else {
                bfVar.CD(1338668840);
                bfVar.Z(false);
                z8 = false;
            }
            bfVar.Z(false);
            bg bgVar = bg.C;
            j6.w wVarBB = j6.s.CF;
            if (zB) {
                bfVar.CD(-926641663);
                wVarBB = BB(wVarBB, c1Var, rVar, bfVar, ((i24 << 6) & 7168) | ((i24 >> 9) & 112) | 6 | (i24 & 896), 0);
            } else {
                bfVar.CD(-926639789);
            }
            bfVar.Z(false);
            bgVar.C(z, false, rVar, wVarBB, klVar, c1Var, z8 ? 1.0f : 2.0f, 0.0f, bfVar, (i24 & 14) | 100663296 | (i24 & 112) | (i24 & 896) | ((i24 << 3) & 458752), 128);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new n8(z, rVar, klVar, c1Var, i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean C0(g04.h hVar, String str, m0 m0Var, m0 m0Var2, int i) {
        int iNextIndex;
        Boolean bool = Boolean.FALSE;
        Boolean bool2 = Boolean.TRUE;
        if ((i & 8) != 0) {
            bool = null;
        }
        if ((i & 16) != 0) {
            bool2 = null;
        }
        p83.j jVarC9 = hVar.C9();
        ListIterator listIterator = jVarC9.listIterator(((p52.b) jVarC9).B());
        while (true) {
            iNextIndex = -1;
            if (!listIterator.hasPrevious()) {
                break;
            }
            kw kwVar = (kw) listIterator.previous();
            if (kwVar instanceof kt) {
                kt ktVar = (kt) kwVar;
                if (p70.q.H(ktVar.KB, m0Var) && p70.q.H(ktVar.CG.B, str)) {
                    iNextIndex = listIterator.nextIndex();
                    break;
                }
            }
        }
        if (iNextIndex < 0) {
            return false;
        }
        Object obj = hVar.C9().get(iNextIndex);
        obj.getClass();
        kt ktVar2 = (kt) obj;
        hVar.BZ(((p84.b) hVar.C9()).set(iNextIndex, (Object) kt.B(ktVar2, null, null, null, bool != null ? bool.booleanValue() : ktVar2.CJ, null, null, false, null, null, false, false, false, false, bool2 != null ? bool2.booleanValue() : ktVar2.K9, m0Var2, 1048567)));
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x000d  */
    public static final Intent C1(b6.s sVar, Intent intent) {
        boolean z;
        if (sVar.isInMultiWindowMode()) {
            z = k54.b.G(sVar);
        }
        Intent intentPutExtra = C3(sVar, z).putExtra("com.anthropic.claude.intent.extra.NEW_WINDOW_OPENS_ON", intent.getExtras());
        intentPutExtra.getClass();
        return intentPutExtra;
    }

    public static final int C2(MainActivity mainActivity) {
        String host;
        Intent intent = mainActivity.getIntent();
        byte b = 0;
        g81.t tVar = new g81.t(mainActivity, b);
        g81.v vVar = new g81.v(mainActivity, b);
        if (intent != null && (g28.c.R(intent, "android.intent.extra.REFERRER") || g28.c.R(intent, "android.intent.extra.REFERRER_NAME"))) {
            return 1;
        }
        Uri uri = (Uri) tVar.invoke();
        if (uri == null) {
            return 3;
        }
        if (!p70.q.H(uri.getScheme(), "android-app")) {
            uri = null;
        }
        if (uri == null || (host = uri.getHost()) == null) {
            return 3;
        }
        Boolean bool = (Boolean) vVar.invoke(host);
        if (p70.q.H(bool, Boolean.TRUE)) {
            return 2;
        }
        if (p70.q.H(bool, Boolean.FALSE)) {
            return 4;
        }
        if (bool == null) {
            return 1;
        }
        o80.k.X();
        return 0;
    }

    public static final Intent C3(b6.s sVar, boolean z) {
        boolean z8 = false;
        if (z && Build.VERSION.SDK_INT >= 33) {
            k56.c2 c2Var = n4.P;
            if (!k56.c2.D(sVar)) {
                z8 = true;
            }
        }
        int i = 262144;
        if (Build.VERSION.SDK_INT >= 30 && bz.B(sVar)) {
            i = 0;
        }
        Intent intentAddFlags = new Intent(sVar, (Class<?>) NewWindowActivity.class).addFlags((z8 ? i | 4096 : 0) | 402653184);
        intentAddFlags.getClass();
        return intentAddFlags;
    }

    public static final void C4(i42.p pVar) {
        String strCD = ((i38.c) pVar).S().contains("exits.s0") ? CD(pVar) : "";
        if (strCD.length() == 0) {
            strCD = "- 0 0 0";
        }
        CN(pVar, ((Object) strCD) + " " + Process.myPid());
    }

    public static q C5(p83.j jVar, p83.j jVar2) {
        p86.c cVar = new p86.c(p86.b.CH);
        ListIterator listIterator = ((p84.b) jVar).listIterator(0);
        while (listIterator.hasNext()) {
            cVar.add(new d5(((b) listIterator.next()).C()));
        }
        ListIterator listIterator2 = ((p84.b) jVar2).listIterator(0);
        while (listIterator2.hasNext()) {
            cVar.add(new d5(((b) listIterator2.next()).C()));
        }
        return new q(jVar, jVar2, cVar.build());
    }

    public static i27.b C6(String str, String str2) {
        Locale locale = Locale.ROOT;
        String lowerCase = str.toLowerCase(locale);
        lowerCase.getClass();
        String lowerCase2 = str2.toLowerCase(locale);
        lowerCase2.getClass();
        if (c68.p.B0(lowerCase, locale, i27.b.CF)) {
            return (lowerCase2.equals("http") || lowerCase2.equals("https")) ? i27.b.CH : i27.b.CL;
        }
        if (!lowerCase2.equals("https")) {
            return i27.b.CL;
        }
        List list = i27.b.CG;
        if (list == null || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (g65.j.J(lowerCase, (String) it.next())) {
                    return i27.b.CJ;
                }
            }
        }
        return g65.j.J(lowerCase, "claude.ai") ? i27.b.CK : i27.b.CL;
    }

    public static void C7(StringBuilder sb, int i, int i24) {
        if (i < 0) {
            sb.append('-');
            C7(sb, -i, i24);
            return;
        }
        String string = Integer.toString(i);
        for (int length = i24 - string.length(); length > 0; length--) {
            sb.append('0');
        }
        sb.append(string);
    }

    public static int C8(String str, int i, int i24) {
        if (i < 0 || i24 > str.length() || i >= i24) {
            throw new NumberFormatException(str);
        }
        int i39 = 0;
        for (int i100 = i; i100 < i24; i100++) {
            char cCharAt = str.charAt(i100);
            if (cCharAt < '0' || cCharAt > '9') {
                throw new NumberFormatException("Invalid number: ".concat(str.substring(i, i24)));
            }
            i39 = ((i39 * 10) + cCharAt) - 48;
        }
        return i39;
    }

    public static long C9(String str) {
        int i;
        int i24;
        boolean z;
        char cCharAt;
        int i39;
        int i100;
        boolean z8;
        int length = str.length();
        int iC8 = C8(str, 0, 4);
        int i101 = W(str, 4, '-') ? 5 : 4;
        int i102 = i101 + 2;
        int iC9 = C8(str, i101, i102);
        if (W(str, i102, '-')) {
            i102 = i101 + 3;
        }
        int i103 = i102 + 2;
        int iC10 = C8(str, i102, i103);
        if (!W(str, i103, 'T')) {
            if (i103 == length) {
                return new GregorianCalendar(iC8, iC9 - 1, iC10).getTimeInMillis();
            }
            char cCharAt2 = str.charAt(i103);
            if (cCharAt2 != 'Z' && cCharAt2 != '+' && cCharAt2 != '-') {
                p99.d.B3("Invalid date separator");
                return 0L;
            }
            char cCharAt3 = str.charAt(i103);
            if (cCharAt3 == 'Z') {
                i39 = i102 + 3;
                z8 = true;
                i100 = 0;
            } else {
                if (cCharAt3 != '+' && cCharAt3 != '-') {
                    p99.d.B3("Invalid time zone indicator");
                    return 0L;
                }
                int i104 = cCharAt3 == '+' ? 1 : -1;
                int i105 = i102 + 5;
                int iC11 = C8(str, i102 + 3, i105);
                if (W(str, i105, ':')) {
                    i105 = i102 + 6;
                }
                i39 = i105 + 2;
                int iC12 = 0;
                if (length >= i39) {
                    iC12 = C8(str, i105, i39);
                } else {
                    i39 = i105;
                }
                if (iC11 < 0 || iC11 > 23 || iC12 < 0 || iC12 > 59) {
                    p99.d.B3("Invalid time zone");
                    return 0L;
                }
                i100 = i104 * ((int) ((((long) iC12) * 60000) + (((long) iC11) * 3600000)));
                z8 = false;
            }
            if (!z8 && i39 != length) {
                p99.d.B3("Invalid trailing characters");
                return 0L;
            }
            if (iC8 < 1582 || (iC8 == 1582 && (iC9 < 10 || (iC9 == 10 && iC10 < 15)))) {
                return B9(iC8, iC9, iC10, 0, 0, 0, 0, i100);
            }
            CZ(iC8, iC9, iC10);
            return B8(iC8, iC9, iC10, 0, 0, 0, 0, i100);
        }
        CZ(iC8, iC9, iC10);
        int i106 = i102 + 5;
        int iC13 = C8(str, i102 + 3, i106);
        if (W(str, i106, ':')) {
            i106 = i102 + 6;
        }
        int i107 = i106 + 2;
        int iC14 = C8(str, i106, i107);
        if (W(str, i107, ':')) {
            i107 = i106 + 3;
        }
        int length2 = i107;
        int iC15 = 0;
        int iC16 = 0;
        if (length > i107 && (cCharAt = str.charAt(i107)) != 'Z' && cCharAt != '+' && cCharAt != '-') {
            length2 = i107 + 2;
            iC15 = C8(str, i107, length2);
            if (iC15 > 59 && iC15 < 63) {
                iC15 = 59;
            }
            if (W(str, length2, '.')) {
                int i108 = i107 + 3;
                length2 = i108;
                while (true) {
                    if (length2 >= str.length()) {
                        length2 = str.length();
                        break;
                    }
                    char cCharAt4 = str.charAt(length2);
                    if (cCharAt4 < '0' || cCharAt4 > '9') {
                        break;
                    }
                    length2++;
                }
                if (length2 == i108) {
                    p99.d.B3("Missing millisecond digits");
                    return 0L;
                }
                int iMin = Math.min(length2, i107 + 6);
                iC16 = C8(str, i108, iMin);
                int i109 = iMin - i108;
                if (i109 == 1) {
                    iC16 *= 100;
                } else if (i109 == 2) {
                    iC16 *= 10;
                }
            }
        }
        if (iC13 < 0 || iC13 > 23 || iC14 < 0 || iC14 > 59 || iC15 < 0 || iC15 > 59 || iC16 < 0 || iC16 > 999) {
            p99.d.B3("Invalid time");
            return 0L;
        }
        if (length <= length2) {
            p99.d.B3("No time zone indicator");
            return 0L;
        }
        char cCharAt5 = str.charAt(length2);
        if (cCharAt5 == 'Z') {
            i = length2 + 1;
            i24 = 0;
            z = true;
        } else {
            if (cCharAt5 != '+' && cCharAt5 != '-') {
                p99.d.B3("Invalid time zone indicator");
                return 0L;
            }
            int i110 = cCharAt5 == '+' ? 1 : -1;
            int i111 = length2 + 3;
            int iC17 = C8(str, length2 + 1, i111);
            if (W(str, i111, ':')) {
                i111 = length2 + 4;
            }
            i = i111 + 2;
            int iC18 = 0;
            if (length >= i) {
                iC18 = C8(str, i111, i);
            } else {
                i = i111;
            }
            if (iC17 < 0 || iC17 > 23 || iC18 < 0 || iC18 > 59) {
                p99.d.B3("Invalid time zone");
                return 0L;
            }
            i24 = ((int) ((((long) iC18) * 60000) + (((long) iC17) * 3600000))) * i110;
            z = false;
        }
        if (z || i == length) {
            return (iC8 < 1582 || (iC8 == 1582 && (iC9 < 10 || (iC9 == 10 && iC10 < 15)))) ? B9(iC8, iC9, iC10, iC13, iC14, iC15, iC16, i24) : B8(iC8, iC9, iC10, iC13, iC14, iC15, iC16, i24);
        }
        p99.d.B3("Invalid trailing characters");
        return 0L;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0087  */
    /* JADX WARN: Code duplicated, block: B:6:0x000e  */
    public static final h56.d CB(Intent intent) {
        boolean z;
        g39.s sVarJ;
        Uri data = intent.getData();
        if (data != null) {
            z = f2.BM(data);
        }
        String strQ = g28.c.Q(intent, "com.anthropic.claude.intent.extra.CHAT_ID");
        if (strQ == null || z) {
            strQ = null;
        }
        if (strQ == null) {
            return null;
        }
        k32.cm cmVar = k32.cm.B;
        if (!k32.cm.C(strQ)) {
            strQ = null;
        }
        if (strQ == null) {
            strQ = null;
        }
        if (strQ == null) {
            return null;
        }
        String strQ2 = g28.c.Q(intent, "com.anthropic.claude.intent.extra.SOURCE");
        String strQ3 = g28.c.Q(intent, "com.anthropic.claude.intent.extra.ARTIFACT_IDENTIFIER");
        String strQ4 = g28.c.Q(intent, "com.anthropic.claude.intent.extra.FEATURE_CATEGORY");
        String strB = null;
        if (strQ4 != null && (sVarJ = g39.b5.J(strQ4)) != null) {
            strB = sVarJ.B();
        }
        String strK = g28.c.K(intent, "com.anthropic.claude.intent.extra.ACCOUNT_ID");
        if (strK == null) {
            strK = null;
        }
        String strK2 = g28.c.K(intent, "com.anthropic.claude.intent.extra.ORGANIZATION_ID");
        if (strK2 == null) {
            strK2 = null;
        }
        String strK3 = g28.c.K(intent, "com.anthropic.claude.intent.extra.PROJECT_ID");
        if (strK3 == null) {
            strK3 = null;
        }
        if (strQ2 == null) {
            strQ2 = null;
        }
        if (strQ3 == null) {
            strQ3 = null;
        }
        String strQ5 = g28.c.Q(intent, "com.anthropic.claude.intent.extra.MESSAGE_ID");
        if (strQ5 == null) {
            strQ5 = null;
        } else {
            if (p79.x.D1(strQ5) || !p70.q.H(strB, g39.s.COMPLETION.B())) {
                strQ5 = null;
            }
            if (strQ5 == null) {
                strQ5 = null;
            }
        }
        return new h56.d(strQ, strK, strK2, strK3, strQ2, strQ3, strB, strQ5);
    }

    public static final i41.m CC(i42.p pVar) {
        byte b = 0;
        try {
            List listDQ = p79.x.DQ(CD(pVar), new char[]{' '}, 0, 6);
            String str = (String) listDQ.get(0);
            i41.j jVar = new i41.j(p79.x.CJ(str, 1), p79.x.D2(str), Long.parseLong((String) listDQ.get(1)), Long.parseLong((String) listDQ.get(2)), Long.parseLong((String) listDQ.get(3)));
            List listBT = b2.BT(listDQ, 4);
            ArrayList arrayList = new ArrayList(p52.b3.B5(listBT, 10));
            Iterator it = listBT.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(Integer.parseInt((String) it.next())));
            }
            return new i41.m(jVar, arrayList, b);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static final String CD(i42.p pVar) {
        String strBQ = b5.BQ(((i38.c) pVar).Z("exits.s0", 2048));
        return p79.x.FG(p79.x.F3(strBQ, "  ", strBQ)).toString();
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0071  */
    /* JADX WARN: Code duplicated, block: B:35:0x007c  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void CF(g04.h hVar, kt ktVar) {
        boolean z;
        boolean z8;
        k3 k3Var = ktVar.CF;
        int iNextIndex = -1;
        if (k3Var != null) {
            String str = k3Var.B;
            p83.j jVarC9 = hVar.C9();
            ListIterator listIterator = jVarC9.listIterator(((p52.b) jVarC9).B());
            while (listIterator.hasPrevious()) {
                kw kwVar = (kw) listIterator.previous();
                if (kwVar instanceof kt) {
                    kt ktVar2 = (kt) kwVar;
                    if (ktVar2.KB instanceof lt) {
                        k3 k3Var2 = ktVar2.CF;
                        String str2 = k3Var2 != null ? k3Var2.B : null;
                        if (str2 != null ? str2.equals(str) : false) {
                            iNextIndex = listIterator.nextIndex();
                            break;
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
        kt ktVar3 = null;
        if (iNextIndex >= 0) {
            Object obj = hVar.C9().get(iNextIndex);
            obj.getClass();
            ktVar3 = (kt) obj;
        }
        kt ktVarB = ktVar;
        if (ktVar3 != null) {
            if (!ktVar.JZ && !ktVar3.JZ) {
                m0 m0Var = ktVar3.KB;
                m0Var.getClass();
                z = f07.b5.BC(((lt) m0Var).B39());
            }
            if (!ktVar.K5) {
                z8 = ktVar3.K5;
            }
            ktVarB = kt.B(ktVar, null, null, null, false, null, null, z, null, null, false, false, z8, false, false, null, 4127743);
        }
        hVar.BZ(((p84.b) ((p84.b) (iNextIndex >= 0 ? ((p84.b) hVar.C9()).C3(iNextIndex) : hVar.C9())).add((Object) ktVarB)).BS(new g04.g((byte) 8)));
        hVar.F7(hVar.D8().G(p52.t.C0(new k3[]{k3Var, ktVar.CG})));
    }

    public static final void CG(g04.h hVar, kt ktVar, b3 b3Var) {
        p83.l lVarBC = hVar.BC();
        k3 k3Var = ktVar.CG;
        tp tpVar = (tp) fq.H(lVarBC, k3Var.B);
        if (tpVar == null) {
            return;
        }
        p83.l lVarBC2 = hVar.BC();
        d5 d5Var = new d5(k3Var.B);
        long j = b3Var.B;
        long j30 = b3Var.C;
        hVar.B3(lVarBC2.BB(d5Var, tp.B(tpVar, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, Long.valueOf(j), Long.valueOf(j30), b3Var.D, null, null, null, Long.valueOf(j), 0, null, false, false, 0, 0, 0, null, null, null, false, null, null, null, null, null, null, -297795585, 65535)));
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001f  */
    /* JADX WARN: Code duplicated, block: B:22:0x0049  */
    public static final h19.cm CH(p69.b bVar, p69.g gVar, h9.m mVar, int i, int i24) {
        boolean z;
        boolean z8;
        boolean z10 = (i24 & 4) != 0;
        p58.f fVar = null;
        Object[] objArr = new Object[0];
        if (((i & 896) ^ 384) <= 256 || !((bf) mVar).M(z10)) {
            z = (i & 384) == 256;
        }
        bf bfVar = (bf) mVar;
        Object objBV = bfVar.BV();
        bs bsVar = h9.l.B;
        if (z || objBV == bsVar) {
            objBV = new e19.cm((byte) 1, z10);
            bfVar.CQ(objBV);
        }
        p69.j jVar = (p69.j) objBV;
        int i39 = (i & 14) ^ 6;
        if (i39 <= 4 || !bfVar.L(bVar)) {
            z8 = (i & 6) == 4;
        }
        Object objBV2 = bfVar.BV();
        if (z8 || objBV2 == bsVar) {
            objBV2 = new b0(bVar, (byte) 20);
            bfVar.CQ(objBV2);
        }
        j3.n nVar = new j3.n(jVar, (p69.g) objBV2);
        boolean z11 = true;
        if ((i39 <= 4 || !bfVar.L(bVar)) && (i & 6) != 4) {
            z11 = false;
        }
        Object objBV3 = bfVar.BV();
        if (z11 || objBV3 == bsVar) {
            objBV3 = new cj(bVar, (byte) 2);
            bfVar.CQ(objBV3);
        }
        g3.w wVar = (g3.w) j3.b.G(objArr, nVar, (p69.b) objBV3, bfVar, 0);
        c6 c6VarBS = h9.j.BS(bVar, bfVar);
        c6 c6VarBS2 = h9.j.BS(gVar, bfVar);
        Object objBV4 = bfVar.BV();
        if (objBV4 == bsVar) {
            objBV4 = new h19.cm(wVar, c6VarBS, c6VarBS2);
            bfVar.CQ(objBV4);
        }
        h19.cm cmVar = (h19.cm) objBV4;
        Object objBV5 = bfVar.BV();
        if (objBV5 == bsVar) {
            objBV5 = new g66.k((Object) cmVar, fVar, (byte) 7);
            bfVar.CQ(objBV5);
        }
        h9.j.L(bfVar, cmVar, (p69.j) objBV5);
        return cmVar;
    }

    public static final boolean CJ(bt btVar, Object obj, Object obj2) {
        Object objJ = btVar.J(obj);
        if (objJ == null) {
            return false;
        }
        if (!(objJ instanceof d0.bv)) {
            if (!objJ.equals(obj2)) {
                return false;
            }
            btVar.N(obj);
            return true;
        }
        d0.bv bvVar = (d0.bv) objJ;
        boolean zP = bvVar.P(obj2);
        if (zP && bvVar.J()) {
            btVar.N(obj);
        }
        return zP;
    }

    public static final void CK(bt btVar, Object obj) {
        boolean zJ;
        long[] jArr = btVar.B;
        int length = jArr.length - 2;
        int i = 0;
        if (length < 0) {
            return;
        }
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i24 = 8 - ((~(i - length)) >>> 31);
                for (int i39 = 0; i39 < i24; i39++) {
                    if ((255 & j) < 128) {
                        int i100 = (i << 3) + i39;
                        Object obj2 = btVar.C[i100];
                        Object obj3 = btVar.D[i100];
                        if (obj3 instanceof d0.bv) {
                            d0.bv bvVar = (d0.bv) obj3;
                            bvVar.P(obj);
                            zJ = bvVar.J();
                        } else {
                            zJ = true;
                            if (obj3 != obj) {
                                zJ = false;
                            }
                        }
                        if (zJ) {
                            btVar.P(i100);
                        }
                    }
                    j >>= 8;
                }
                if (i24 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    public static final void CL(g04.h hVar, Set set, p69.g gVar) {
        if (set.isEmpty()) {
            return;
        }
        p83.j<kw> jVarC9 = hVar.C9();
        if (jVarC9 == null || !jVarC9.isEmpty()) {
            for (kw kwVar : jVarC9) {
                if ((kwVar instanceof kt) && ((kt) kwVar).KB.isOpen()) {
                    p84.f fVarBuilder = hVar.C9().builder();
                    int iB = fVarBuilder.B();
                    for (int i = 0; i < iB; i++) {
                        Object obj = fVarBuilder.get(i);
                        kt ktVar = obj instanceof kt ? (kt) obj : null;
                        if (ktVar != null) {
                            m0 m0Var = ktVar.KB;
                            if (m0Var.isOpen() && (!(m0Var instanceof lt) || !ktVar.CP)) {
                                k3 k3Var = ktVar.CF;
                                k3 k3VarB = k3Var != null ? k3.B(k3Var, null, CM(k3Var.C, set, gVar), null, 0, false, null, null, false, CM(k3Var.N, set, gVar), null, null, null, null, null, null, null, null, false, null, false, null, false, false, null, false, false, null, null, null, null, null, -1027, Integer.MAX_VALUE) : null;
                                k3 k3Var2 = ktVar.CG;
                                kt ktVarB = kt.B(ktVar, k3VarB, k3.B(k3Var2, null, CM(k3Var2.C, set, gVar), null, 0, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, false, null, false, false, null, false, false, null, null, null, null, null, -3, Integer.MAX_VALUE), CM(ktVar.CH, set, gVar), false, null, null, false, null, null, false, false, false, false, false, null, 4194296);
                                if (!ktVarB.equals(ktVar)) {
                                    fVarBuilder.set(i, ktVarB);
                                }
                            }
                        }
                    }
                    hVar.BZ(fVarBuilder.G());
                    return;
                }
            }
        }
    }

    public static final String CM(String str, Set set, p69.g gVar) {
        if (str != null && ss.B8(str, set)) {
            d5 d5Var = (d5) fq.F(str, gVar);
            str = null;
            if (d5Var != null) {
                return d5Var.B;
            }
        }
        return str;
    }

    public static final void CN(i42.p pVar, String str) {
        ((i38.c) pVar).W("exits.s0", b5.BT(p79.x.D9(p79.x.F8(str, 2048), 2048, ' ')));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void CP(g04.h hVar, String str, boolean z) {
        int iNextIndex;
        p83.j jVarC9 = hVar.C9();
        ListIterator listIterator = jVarC9.listIterator(((p52.b) jVarC9).B());
        while (true) {
            iNextIndex = -1;
            if (!listIterator.hasPrevious()) {
                break;
            }
            kw kwVar = (kw) listIterator.previous();
            if ((kwVar instanceof kt) && p70.q.H(((kt) kwVar).CG.B, str)) {
                iNextIndex = listIterator.nextIndex();
                break;
            }
        }
        if (iNextIndex >= 0) {
            p83.j jVarC10 = hVar.C9();
            Object obj = hVar.C9().get(iNextIndex);
            obj.getClass();
            hVar.BZ(((p84.b) jVarC10).set(iNextIndex, (Object) kt.B((kt) obj, null, null, null, false, null, null, false, null, null, false, false, false, z, false, null, 4063231)));
        }
    }

    public static final void CQ(g04.h hVar, p69.g gVar) {
        int i = 0;
        for (kw kwVar : hVar.C9()) {
            int i24 = i + 1;
            if (kwVar instanceof kt) {
                kt ktVar = (kt) kwVar;
                m0 m0Var = ktVar.KB;
                ls lsVar = (p70.q.H(m0Var, lx.CH) || p70.q.H(m0Var, lw.CH)) ? (ls) gVar.invoke(kwVar) : ls.CF;
                if (lsVar != ktVar.CN) {
                    hVar.BZ(((p84.b) hVar.C9()).set(i, (Object) kt.B(ktVar, null, null, null, false, null, lsVar, false, null, null, false, false, false, false, false, null, 4194175)));
                }
            }
            i = i24;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void CR(g04.h hVar, ks ksVar, String str) {
        int iNextIndex;
        p83.l lVar;
        p83.j jVarC9 = hVar.C9();
        ListIterator listIterator = jVarC9.listIterator(((p52.b) jVarC9).B());
        while (true) {
            iNextIndex = -1;
            if (!listIterator.hasPrevious()) {
                break;
            }
            kw kwVar = (kw) listIterator.previous();
            if (kwVar instanceof kt) {
                kt ktVar = (kt) kwVar;
                if (ktVar.KB.isOpen() && p70.q.H(ktVar.CG.B, str)) {
                    iNextIndex = listIterator.nextIndex();
                    break;
                }
            }
        }
        if (iNextIndex < 0) {
            return;
        }
        Object obj = hVar.C9().get(iNextIndex);
        obj.getClass();
        kt ktVar2 = (kt) obj;
        hVar.BZ(((p84.b) hVar.C9()).set(iNextIndex, (Object) kt.B(ktVar2, null, null, null, false, null, null, false, null, null, false, false, false, false, false, ksVar, 2097151)));
        dx dxVarC1 = hVar.C1();
        if (dxVarC1 == null || (lVar = dxVarC1.B) == null) {
            lVar = dx.J.B;
        }
        f7 f7VarCL = hVar.CL();
        k3 k3Var = ktVar2.CF;
        String str2 = k3Var != null ? k3Var.B : null;
        List listC0 = p52.t.C0(new d5[]{str2 != null ? new d5(str2) : null, new d5(ktVar2.CG.B)});
        HashSet hashSet = new HashSet();
        ArrayList arrayList = (ArrayList) listC0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            if (!fq.B4(lVar, ((d5) obj2).B)) {
                hashSet.add(obj2);
            }
        }
        f7VarCL.J(hashSet);
        CS(hVar, ktVar2);
    }

    public static final void CS(g04.h hVar, kt ktVar) {
        ch chVarJ;
        p83.l lVar;
        cg cgVar = hVar.D8().F;
        if (cgVar != null) {
            dx dxVarC1 = hVar.C1();
            if (dxVarC1 == null || (lVar = dxVarC1.B) == null || !fq.B4(lVar, ktVar.CG.B)) {
                String str = ktVar.CG.B;
                String strGZ = cgVar.GZ();
                if (strGZ != null ? p70.q.H(str, strGZ) : false) {
                    ch chVarD8 = hVar.D8();
                    dx dxVarC2 = hVar.C1();
                    chVarJ = chVarD8.H(dxVarC2 != null ? dxVarC2.C : null);
                } else {
                    k3 k3Var = (k3) b2.C3(cgVar.B9());
                    String str2 = k3Var != null ? k3Var.C : null;
                    if (!(str2 != null ? p70.q.H(str, str2) : false)) {
                        return;
                    }
                    ch chVarD9 = hVar.D8();
                    dx dxVarC3 = hVar.C1();
                    chVarJ = chVarD9.J(dxVarC3 != null ? dxVarC3.C : null);
                }
                hVar.F7(chVarJ);
                f2.CG(hVar);
            }
        }
    }

    public static Object CT(p69.b bVar, h16.b4 b4Var, p58.f fVar) {
        return h16.b9.B.C(b4Var, new c3((byte) 16), new f34.kp(bVar, b4Var, (byte) 28), fVar);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static Object CV(p69.b bVar, String str, String str2, tb tbVar, p58.f fVar, int i) {
        if ((i & 4) != 0) {
            str2 = null;
        }
        boolean z = (i & 8) == 0;
        int i24 = i & 16;
        j9 j9Var = j9.CG;
        if (i24 != 0 && str2 == null) {
            j9Var = j9.CF;
        }
        p69.b c3Var = tbVar;
        if ((i & 32) != 0) {
            c3Var = new c3((byte) 16);
        }
        h16.b3 b3Var = new h16.b3(str, str2, z, j9Var);
        return h16.b9.B.C(b3Var, c3Var, new f34.kp(bVar, b3Var, (byte) 28), fVar);
    }

    public static final g80.f CW(c84.m mVar, q14.c cVar) {
        return new g80.f(mVar.B, cVar.C(g51.p.B(c84.m.class), c84.g.D(mVar)), mVar.D);
    }

    public static final tp CX(g04.h hVar, String str) {
        Object next;
        tp tpVar = (tp) fq.H(hVar.BC(), str);
        if (tpVar != null) {
            return tpVar;
        }
        Iterator it = hVar.BC().values().iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            }
            next = it.next();
        } while (!b8.BB((tp) next, str));
        return (tp) next;
    }

    public static void CZ(int i, int i24, int i39) {
        int i100;
        if (i >= 1 && i24 >= 1 && i24 <= 12 && i39 >= 1) {
            if (i24 != 2) {
                i100 = 30;
                if (i24 != 4 && i24 != 6 && i24 != 9 && i24 != 11) {
                    i100 = 31;
                }
            } else {
                i100 = 28;
                if (i % 4 == 0 && (i % 100 != 0 || i % 400 == 0)) {
                    i100 = 29;
                }
            }
            if (i39 <= i100) {
                return;
            }
        }
        p99.d.B3("Invalid date");
    }

    public static final void D(p92.p pVar, jh jhVar, h9.m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(1959491605);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = ((i & 8) == 0 ? bfVar.L(pVar) : bfVar.N(pVar) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= bfVar.L(jhVar) ? 32 : 16;
        }
        if (bfVar.C1((i24 & 19) != 18, i24 & 1)) {
            boolean z = (i24 & 112) == 32;
            Object objBV = bfVar.BV();
            if (z || objBV == h9.l.B) {
                objBV = new bf2(jhVar, (byte) 8);
                bfVar.CQ(objBV);
            }
            F(pVar, (p69.b) objBV, bfVar, i24 & 14);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new h0.cj(pVar, jhVar, i, (byte) 15);
        }
    }

    public static final void D0(g04.h hVar, kt ktVar, b3 b3Var) {
        CR(hVar, kp.CH, ktVar.CG.B);
        CG(hVar, ktVar, b3Var);
    }

    public static final void D1(h56.d dVar, Intent intent) {
        intent.putExtra("com.anthropic.claude.intent.extra.CHAT_ID", dVar.CF);
        String str = dVar.CG;
        if (str != null) {
            intent.putExtra("com.anthropic.claude.intent.extra.ACCOUNT_ID", str);
        }
        String str2 = dVar.CH;
        if (str2 != null) {
            intent.putExtra("com.anthropic.claude.intent.extra.ORGANIZATION_ID", str2);
        }
        String str3 = dVar.CJ;
        if (str3 != null) {
            intent.putExtra("com.anthropic.claude.intent.extra.PROJECT_ID", str3);
        }
        String str4 = dVar.CK;
        if (str4 != null) {
            intent.putExtra("com.anthropic.claude.intent.extra.SOURCE", str4);
        }
        String str5 = dVar.CL;
        if (str5 != null) {
            intent.putExtra("com.anthropic.claude.intent.extra.ARTIFACT_IDENTIFIER", str5);
        }
        String str6 = dVar.CM;
        if (str6 != null) {
            intent.putExtra("com.anthropic.claude.intent.extra.FEATURE_CATEGORY", str6);
        }
        String str7 = dVar.CN;
        if (str7 != null) {
            intent.putExtra("com.anthropic.claude.intent.extra.MESSAGE_ID", str7);
        }
    }

    public static final void F(p92.p pVar, p69.b bVar, h9.m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(1561135145);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = ((i & 8) == 0 ? bfVar.L(pVar) : bfVar.N(pVar) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= bfVar.N(bVar) ? 32 : 16;
        }
        if (bfVar.C1((i24 & 19) != 18, i24 & 1)) {
            p69.b bVarC = h16.w.C(bVar, bfVar, (i24 >> 3) & 14);
            z9.x lifecycle = k44.q.B(bfVar).getLifecycle();
            boolean zL = bfVar.L(bVarC);
            Object objBV = bfVar.BV();
            if (zL || objBV == h9.l.B) {
                objBV = new t5((Object) bVarC, (byte) 6);
                bfVar.CQ(objBV);
            }
            i3.b.L(pVar, lifecycle, (p69.j) objBV, bfVar, i24 & 14);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new g0(pVar, bVar, i, (byte) 12);
        }
    }

    public static final void G(p92.p pVar, p69.b bVar, p69.b bVar2, h9.m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(1754431285);
        int iGB = g51.d.GB(bfVar, bVar2, i, g51.d.G7(bfVar, bVar, i, g51.d.H4(bfVar, pVar, i, i)));
        if (g51.d.JF(bfVar, iGB)) {
            H(pVar, bVar, (p69.b) g51.r.B(bfVar, new h14.fb((byte) 19)), bVar2, bfVar, ((iGB << 3) & 7168) | (iGB & 14) | 384 | (iGB & 112));
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new h06.h((Object) pVar, (Object) bVar, (Object) bVar2, i, (byte) 10);
        }
    }

    public static final void H(p92.p pVar, p69.b bVar, p69.b bVar2, p69.b bVar3, h9.m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(-609773759);
        int iGF = g51.d.GF(bfVar, bVar3, i, g51.d.GB(bfVar, bVar2, i, g51.d.G7(bfVar, bVar, i, g51.d.H4(bfVar, pVar, i, i))));
        if (g51.d.JC(bfVar, iGF)) {
            p69.b bVarB = h16.w.B(bVar, bVar3, bfVar, ((iGF >> 3) & 14) | ((iGF >> 6) & 112));
            c6 c6VarBS = h9.j.BS(bVar2, bfVar);
            i3.b.L(pVar, k44.q.B(bfVar).getLifecycle(), (p69.j) g51.r.C(bfVar, bfVar.L(c6VarBS) | bfVar.L(bVarB), new c5(bVarB, c6VarBS, (byte) 6)), bfVar, iGF & 14);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new f53.n((byte) 12, i, (Object) pVar, (Object) bVar3, bVar, bVar2);
        }
    }

    public static final void J(final j4.p pVar, h9.m mVar, final int i, final int i24) {
        int i39;
        b65.f fVar;
        b65.d navigationEventDispatcher;
        bf bfVar = (bf) mVar;
        bfVar.CG(-1685165302);
        int i100 = i24 & 1;
        if (i100 != 0) {
            i39 = i | 6;
        } else {
            i39 = i;
            if ((i & 6) == 0) {
                i39 = ((i & 8) == 0 ? bfVar.L(pVar) : bfVar.N(pVar) ? 4 : 2) | i;
            }
        }
        final byte b = 2;
        if (bfVar.C1((i39 & 3) != 2, i39 & 1)) {
            if (i100 != 0) {
                pVar = null;
            }
            final byte b44 = 0;
            boolean z = false;
            if (Build.VERSION.SDK_INT < 33) {
                ct ctVarB5 = bfVar.B5();
                if (ctVarB5 != null) {
                    ctVarB5.F = new p69.j() { // from class: g84.j
                        @Override // p69.j
                        public final Object invoke(Object obj, Object obj2) {
                            byte b56 = b44;
                            p51.b2 b2Var = p51.b2.B;
                            boolean z8 = i24;
                            int i101 = i;
                            p pVar2 = pVar;
                            m mVar2 = (m) obj;
                            ((Integer) obj2).getClass();
                            switch (b56) {
                                case 0:
                                    f89.p.J(pVar2, mVar2, h9.j.C2(i101 | 1), z8 ? 1 : 0);
                                    break;
                                case 1:
                                    f89.p.J(pVar2, mVar2, h9.j.C2(i101 | 1), z8 ? 1 : 0);
                                    break;
                                case 2:
                                    f89.p.J(pVar2, mVar2, h9.j.C2(i101 | 1), z8 ? 1 : 0);
                                    break;
                                default:
                                    f89.p.J(pVar2, mVar2, h9.j.C2(i101 | 1), z8 ? 1 : 0);
                                    break;
                            }
                            return b2Var;
                        }
                    };
                    return;
                }
                return;
            }
            View view = (View) bfVar.Q(m4.bf.H);
            View view2 = view;
            while (true) {
                fVar = null;
                if (view2 == null) {
                    break;
                }
                Object tag = view2.getTag(R.id.view_tree_navigation_event_dispatcher_owner);
                fVar = tag instanceof b65.f ? (b65.f) tag : null;
                if (fVar != null) {
                    break;
                }
                Object objB1 = m90.kq.B1(view2);
                view2 = objB1 instanceof View ? (View) objB1 : null;
            }
            if (fVar == null || (navigationEventDispatcher = fVar.getNavigationEventDispatcher()) == null) {
                ct ctVarB6 = bfVar.B5();
                if (ctVarB6 != null) {
                    final byte b56 = 1;
                    ctVarB6.F = new p69.j() { // from class: g84.j
                        @Override // p69.j
                        public final Object invoke(Object obj, Object obj2) {
                            byte b510 = b56;
                            p51.b2 b2Var = p51.b2.B;
                            boolean z8 = i24;
                            int i101 = i;
                            p pVar2 = pVar;
                            m mVar2 = (m) obj;
                            ((Integer) obj2).getClass();
                            switch (b510) {
                                case 0:
                                    f89.p.J(pVar2, mVar2, h9.j.C2(i101 | 1), z8 ? 1 : 0);
                                    break;
                                case 1:
                                    f89.p.J(pVar2, mVar2, h9.j.C2(i101 | 1), z8 ? 1 : 0);
                                    break;
                                case 2:
                                    f89.p.J(pVar2, mVar2, h9.j.C2(i101 | 1), z8 ? 1 : 0);
                                    break;
                                default:
                                    f89.p.J(pVar2, mVar2, h9.j.C2(i101 | 1), z8 ? 1 : 0);
                                    break;
                            }
                            return b2Var;
                        }
                    };
                    return;
                }
                return;
            }
            OnBackInvokedDispatcher onBackInvokedDispatcherFindOnBackInvokedDispatcher = view.findOnBackInvokedDispatcher();
            if (onBackInvokedDispatcherFindOnBackInvokedDispatcher == null) {
                ct ctVarB7 = bfVar.B5();
                if (ctVarB7 != null) {
                    ctVarB7.F = new p69.j() { // from class: g84.j
                        @Override // p69.j
                        public final Object invoke(Object obj, Object obj2) {
                            byte b510 = b;
                            p51.b2 b2Var = p51.b2.B;
                            boolean z8 = i24;
                            int i101 = i;
                            p pVar2 = pVar;
                            m mVar2 = (m) obj;
                            ((Integer) obj2).getClass();
                            switch (b510) {
                                case 0:
                                    f89.p.J(pVar2, mVar2, h9.j.C2(i101 | 1), z8 ? 1 : 0);
                                    break;
                                case 1:
                                    f89.p.J(pVar2, mVar2, h9.j.C2(i101 | 1), z8 ? 1 : 0);
                                    break;
                                case 2:
                                    f89.p.J(pVar2, mVar2, h9.j.C2(i101 | 1), z8 ? 1 : 0);
                                    break;
                                default:
                                    f89.p.J(pVar2, mVar2, h9.j.C2(i101 | 1), z8 ? 1 : 0);
                                    break;
                            }
                            return b2Var;
                        }
                    };
                    return;
                }
                return;
            }
            Object objBV = bfVar.BV();
            bs bsVar = h9.l.B;
            Object obj = objBV;
            if (objBV == bsVar) {
                h9.cj cjVarBH = h9.j.BH(Boolean.FALSE);
                bfVar.CQ(cjVarBH);
                obj = cjVarBH;
            }
            c6 c6Var = (c6) obj;
            Object objBV2 = bfVar.BV();
            Object obj2 = objBV2;
            if (objBV2 == bsVar) {
                bh bhVar = new bh(c6Var, b);
                bfVar.CQ(bhVar);
                obj2 = bhVar;
            }
            p69.b bVar = (p69.b) obj2;
            c6 c6VarBS = h9.j.BS(bfVar.Q(cm.S), bfVar);
            boolean zL = bfVar.L(onBackInvokedDispatcherFindOnBackInvokedDispatcher);
            Object objBV3 = bfVar.BV();
            Object obj3 = objBV3;
            if (zL || objBV3 == bsVar) {
                g84.h hVar = new g84.h(onBackInvokedDispatcherFindOnBackInvokedDispatcher, bVar, new g25.g((Object) view, (Object) c6VarBS, (byte) 20));
                bfVar.CQ(hVar);
                obj3 = hVar;
            }
            g84.h hVar2 = (g84.h) obj3;
            Object objBV4 = bfVar.BV();
            Object obj4 = objBV4;
            if (objBV4 == bsVar) {
                g84.b bVar2 = new g84.b();
                bfVar.CQ(bVar2);
                obj4 = bVar2;
            }
            g84.b bVar3 = (g84.b) obj4;
            boolean zN = bfVar.N(navigationEventDispatcher) | bfVar.N(bVar3) | bfVar.N(hVar2);
            Object objBV5 = bfVar.BV();
            Object obj5 = objBV5;
            if (zN || objBV5 == bsVar) {
                cz czVar = new cz((Object) navigationEventDispatcher, (Object) bVar3, (Object) hVar2, (byte) 18);
                bfVar.CQ(czVar);
                obj5 = czVar;
            }
            h9.j.H(navigationEventDispatcher, hVar2, (p69.g) obj5, bfVar);
            WeakHashMap weakHashMap = f4.B4;
            boolean z8 = false;
            if (cx.F(bfVar).D.K()) {
                bfVar.CD(-241150931);
                dz dzVar = cx.F(bfVar).Z;
                z8 = dzVar.J().F > 0;
                bfVar.Z(false);
            } else {
                bfVar.CD(1114256968);
                bfVar.Z(false);
            }
            boolean z10 = false;
            if (((Boolean) bVar3.D.getValue()).booleanValue() && z8) {
                z10 = true;
            }
            c6 c6VarBS2 = h9.j.BS(Boolean.valueOf(z10), bfVar);
            Integer numValueOf = Integer.valueOf(bVar3.F.N());
            boolean zL2 = bfVar.L(c6VarBS2) | bfVar.N(bVar3);
            Object objBV6 = bfVar.BV();
            Object obj6 = objBV6;
            if (zL2 || objBV6 == bsVar) {
                c72.l lVar = new c72.l(bVar3, c6VarBS2, c6Var, null, (byte) 18);
                bfVar.CQ(lVar);
                obj6 = lVar;
            }
            h9.j.L(bfVar, numValueOf, (p69.j) obj6);
            Boolean bool = (Boolean) c6VarBS2.getValue();
            bool.getClass();
            boolean zL3 = bfVar.L(c6VarBS2);
            Object objBV7 = bfVar.BV();
            Object obj7 = objBV7;
            if (zL3 || objBV7 == bsVar) {
                e54.cx cxVar = new e54.cx(c6VarBS2, c6Var, z ? 1 : 0, (byte) 1);
                bfVar.CQ(cxVar);
                obj7 = cxVar;
            }
            h9.j.L(bfVar, bool, (p69.j) obj7);
            boolean z11 = false;
            if (pVar != null && ((cf) pVar.CG).N() > 0) {
                z11 = true;
            }
            Boolean bool2 = (Boolean) c6Var.getValue();
            bool2.getClass();
            Boolean bool3 = (Boolean) c6VarBS2.getValue();
            bool3.getClass();
            Boolean boolValueOf = Boolean.valueOf(z11);
            boolean zN2 = bfVar.N(hVar2) | bfVar.L(c6VarBS2) | bfVar.M(z11);
            Object objBV8 = bfVar.BV();
            Object obj8 = objBV8;
            if (zN2 || objBV8 == bsVar) {
                g63.d dVar = new g63.d(hVar2, z11, c6Var, c6VarBS2, (p58.f) null);
                bfVar.CQ(dVar);
                obj8 = dVar;
            }
            h9.j.M(hVar2, bool2, bool3, boolValueOf, (p69.j) obj8, bfVar);
        } else {
            bfVar.C4();
        }
        ct ctVarB8 = bfVar.B5();
        if (ctVarB8 != null) {
            final byte b78 = 3;
            ctVarB8.F = new p69.j() { // from class: g84.j
                @Override // p69.j
                public final Object invoke(Object obj9, Object obj10) {
                    byte b510 = b78;
                    p51.b2 b2Var = p51.b2.B;
                    boolean z12 = i24;
                    int i101 = i;
                    p pVar2 = pVar;
                    m mVar2 = (m) obj9;
                    ((Integer) obj10).getClass();
                    switch (b510) {
                        case 0:
                            f89.p.J(pVar2, mVar2, h9.j.C2(i101 | 1), z12 ? 1 : 0);
                            break;
                        case 1:
                            f89.p.J(pVar2, mVar2, h9.j.C2(i101 | 1), z12 ? 1 : 0);
                            break;
                        case 2:
                            f89.p.J(pVar2, mVar2, h9.j.C2(i101 | 1), z12 ? 1 : 0);
                            break;
                        default:
                            f89.p.J(pVar2, mVar2, h9.j.C2(i101 | 1), z12 ? 1 : 0);
                            break;
                    }
                    return b2Var;
                }
            };
        }
    }

    public static final void K(long j, n4.bs bsVar, p69.j jVar, h9.m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(-684938728);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.K(j) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= bfVar.L(bsVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i24 |= bfVar.N(jVar) ? 256 : 128;
        }
        if (bfVar.C1((i24 & 147) != 146, i24 & 1)) {
            b7 b7Var = h0.kt.B;
            h9.j.D(new cs[]{e8.l.L(j, bw.B), b7Var.B(((n4.bs) bfVar.Q(b7Var)).H(bsVar))}, jVar, bfVar, (i24 >> 3) & 112);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new bn(j, bsVar, jVar, i, (byte) 0);
        }
    }

    public static final p92.k L(int i) {
        return jm.B(i, 2, null, 4);
    }

    public static final void M(bt btVar, Object obj, Object obj2) {
        int iH = btVar.H(obj);
        boolean z = iH < 0;
        Object obj3 = z ? null : btVar.D[iH];
        if (obj3 != null) {
            if (obj3 instanceof d0.bv) {
                ((d0.bv) obj3).B(obj2);
            } else if (obj3 != obj2) {
                d0.bv bvVar = new d0.bv();
                bvVar.B(obj3);
                bvVar.B(obj2);
                obj2 = bvVar;
            }
            obj2 = obj3;
        }
        if (!z) {
            btVar.D[iH] = obj2;
            return;
        }
        int i = ~iH;
        btVar.C[i] = obj;
        btVar.D[i] = obj2;
    }

    public static final q20.z N(g16.b2 b2Var, q20.z zVar) {
        i17.m mVar = (i17.m) b2Var.J(i17.m.class, null);
        return mVar == null ? zVar : new i17.n(zVar, t.T(((g37.j) b2Var.G(g37.j.class, null)).B()).F, mVar);
    }

    /* JADX WARN: Code duplicated, block: B:148:0x0277  */
    public static final g04.b7 P(g04.h hVar, hf hfVar, p69.g gVar) {
        boolean z;
        boolean zEquals;
        Boolean boolB49;
        boolean zEquals2;
        cd cdVar;
        if (!(hfVar instanceof hc)) {
            return new g04.b7(hfVar);
        }
        List list = hVar.BL().F;
        if (list != null && list.isEmpty()) {
            z = false;
            break;
        }
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            k3 k3Var = (k3) it.next();
            hc hcVar = (hc) hfVar;
            z = true;
            if (p70.q.H(k3Var.B, hcVar.FJ())) {
                break;
            }
            String str = k3Var.B4;
            String strFJ = hcVar.FJ();
            zEquals = false;
            if (str != null) {
                zEquals = str.equals(strFJ);
            }
        } while (!zEquals);
        List<k3> list2 = hVar.BL().F;
        ArrayList arrayList = new ArrayList();
        for (k3 k3Var2 : list2) {
            td tdVarB8 = b0.c.B8(k3Var2);
            p51.k kVar = null;
            if (tdVarB8 != null) {
                if (p70.q.H(k3Var2.B, ((hc) hfVar).FJ())) {
                    tdVarB8 = null;
                }
                if (tdVarB8 != null) {
                    kVar = new p51.k(k3Var2, tdVarB8);
                }
            }
            if (kVar != null) {
                arrayList.add(kVar);
            }
        }
        if (arrayList.isEmpty()) {
            return new g04.b7(hfVar);
        }
        tc tcVarV = hVar.V();
        if (p70.q.H(tcVarV, t8.CH)) {
            return new g04.b7(hfVar);
        }
        if (tcVarV instanceof t9) {
            int iB38 = ((t9) tcVarV).B38() - 1;
            if (iB38 < 0) {
                iB38 = 0;
            }
            Iterator it2 = b2.BV(arrayList, iB38).iterator();
            while (it2.hasNext()) {
                B3(hVar, ((k3) ((p51.k) it2.next()).CF).B);
            }
            return new g04.b7(hfVar);
        }
        if (!p70.q.H(tcVarV, f88.tb.CH)) {
            o80.k.X();
            return null;
        }
        if (z) {
            return new g04.b7(hfVar);
        }
        hc hcVar2 = (hc) hfVar;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            k3 k3Var3 = (k3) ((p51.k) obj).CF;
            String str2 = k3Var3.B;
            p83.j jVarC9 = hVar.C9();
            if (jVarC9 == null || !jVarC9.isEmpty()) {
                Iterator<E> it3 = jVarC9.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        kw kwVar = (kw) it3.next();
                        if (kwVar instanceof kt) {
                            kt ktVar = (kt) kwVar;
                            if (ktVar.KB.isOpen()) {
                                k3 k3Var4 = ktVar.CF;
                                String str3 = k3Var4 != null ? k3Var4.B : null;
                                if ((str3 != null ? str3.equals(str2) : false) && ktVar.K5) {
                                    if (!((Boolean) fq.F(k3Var3.B, gVar)).booleanValue()) {
                                        break;
                                    }
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                }
            }
            arrayList2.add(obj);
        }
        if (!(hcVar2.B51().B39() instanceof jp)) {
            return new g04.b7(hcVar2);
        }
        cd cdVarCF = hcVar2.B51().CF();
        if (c00.h.L(cdVarCF) || c00.h.R(cdVarCF)) {
            return new g04.b7(hcVar2);
        }
        if (hcVar2.B46().isEmpty() && hcVar2.B51().N().B41() == null && hcVar2.B42().isEmpty() && hcVar2.B47() != m2.CH) {
            String strJF = ((jp) hcVar2.B51().B39()).JF();
            ArrayList arrayList3 = new ArrayList();
            int size2 = arrayList2.size();
            int i24 = 0;
            while (i24 < size2) {
                Object obj2 = arrayList2.get(i24);
                i24++;
                p51.k kVar2 = (p51.k) obj2;
                k3 k3Var5 = (k3) kVar2.CF;
                td tdVar = (td) kVar2.CG;
                boolean z8 = k3Var5.S;
                String str4 = k3Var5.B;
                if (!z8 && k3Var5.V.isEmpty() && !tdVar.G() && b0.c.B5(tdVar) && !tdVar.F() && !f07.b5.BC(tdVar.B()) && !p70.q.H(v5.D(tdVar.B()), vc.INSTANCE) && tdVar.D() == null) {
                    p83.j jVarC10 = hVar.C9();
                    if (jVarC10 == null || !jVarC10.isEmpty()) {
                        Iterator<E> it4 = jVarC10.iterator();
                        while (true) {
                            if (it4.hasNext()) {
                                kw kwVar2 = (kw) it4.next();
                                if (kwVar2 instanceof kt) {
                                    kt ktVar2 = (kt) kwVar2;
                                    if (ktVar2.KB.isOpen()) {
                                        k3 k3Var6 = ktVar2.CF;
                                        String str5 = k3Var6 != null ? k3Var6.B : null;
                                        if (!(str5 != null ? str5.equals(str4) : false) || !ktVar2.K7) {
                                        }
                                    } else {
                                        continue;
                                    }
                                }
                            }
                        }
                    }
                    String str6 = k3Var5.C;
                    if (str6 == null) {
                        zEquals2 = true;
                        if (strJF != null) {
                            zEquals2 = false;
                        }
                    } else if (strJF != null) {
                        zEquals2 = str6.equals(strJF);
                    } else {
                        zEquals2 = false;
                    }
                    if (zEquals2) {
                        k8 k8Var = k3Var5.BP;
                        jk jkVarB50 = hcVar2.B50();
                        if (p70.q.H(k8Var, jkVarB50 != null ? new k8(jkVarB50.B39(), jkVarB50.B38(), 0) : null) && ((cdVar = k3Var5.P) == null || (!c00.h.L(cdVar) && !c00.h.R(cdVar)))) {
                            if (!k3Var5.BX && (hcVar2.B51().N().B47() || !gz.B0(hVar, str4))) {
                                if (!gz.B1(hVar, str4)) {
                                    arrayList3.add(obj2);
                                }
                            }
                        }
                    }
                }
            }
            if (arrayList3.isEmpty()) {
                return new g04.b7(hcVar2);
            }
            ArrayList arrayList4 = new ArrayList(p52.b3.B5(arrayList3, 10));
            int size3 = arrayList3.size();
            int i39 = 0;
            while (i39 < size3) {
                Object obj3 = arrayList3.get(i39);
                i39++;
                arrayList4.add(f8.L(hVar.CL(), ((k3) ((p51.k) obj3).CF).B));
            }
            ArrayList arrayListD0 = b2.D0(arrayList4, hcVar2.getText());
            ArrayList arrayList5 = new ArrayList();
            int size4 = arrayList3.size();
            int i100 = 0;
            while (i100 < size4) {
                Object obj4 = arrayList3.get(i100);
                i100++;
                Iterable iterable = ((k3) ((p51.k) obj4).CF).B0;
                if (iterable == null) {
                    iterable = p52.b9.CF;
                }
                p52.b7.BB(arrayList5, iterable);
            }
            ArrayList arrayListCZ = b2.CZ(arrayList5, hcVar2.B40());
            HashSet hashSet = new HashSet();
            ArrayList arrayList6 = new ArrayList();
            int size5 = arrayListCZ.size();
            int i101 = 0;
            while (i101 < size5) {
                Object obj5 = arrayListCZ.get(i101);
                i101++;
                if (hashSet.add(cp.B(((c84.cq) obj5).MB()))) {
                    arrayList6.add(obj5);
                }
            }
            ArrayList arrayList7 = new ArrayList();
            int size6 = arrayList3.size();
            int i102 = 0;
            while (i102 < size6) {
                Object obj6 = arrayList3.get(i102);
                i102++;
                p52.b7.BB(arrayList7, ((k3) ((p51.k) obj6).CF).Z);
            }
            ArrayList arrayListCZ2 = b2.CZ(arrayList7, hcVar2.B39());
            HashSet hashSet2 = new HashSet();
            int size7 = arrayList3.size();
            int i103 = 0;
            while (i103 < size7) {
                Object obj7 = arrayList3.get(i103);
                i103++;
                p52.b7.BB(hashSet2, ((td) ((p51.k) obj7).CG).C());
            }
            LinkedHashSet linkedHashSetB8 = p52.bs.B8(hashSet2, hcVar2.B44());
            int size8 = arrayList3.size();
            int i104 = 0;
            while (i104 < size8) {
                Object obj8 = arrayList3.get(i104);
                i104++;
                B3(hVar, ((k3) ((p51.k) obj8).CF).B);
            }
            ArrayList arrayList8 = new ArrayList();
            int size9 = arrayListD0.size();
            int i105 = 0;
            while (i105 < size9) {
                Object obj9 = arrayListD0.get(i105);
                i105++;
                if (!p79.x.D1((String) obj9)) {
                    arrayList8.add(obj9);
                }
            }
            int i106 = 0;
            String strC9 = b2.C9(arrayList8, "\n\n", null, null, null, 62);
            List listBV = b2.BV(arrayListD0, 1);
            if (listBV.isEmpty()) {
                boolB49 = hcVar2.B49();
                break;
            }
            Iterator it5 = listBV.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    boolB49 = hcVar2.B49();
                    break;
                }
                if (!p79.x.D1((String) it5.next())) {
                    boolB49 = Boolean.FALSE;
                    break;
                }
            }
            hc hcVarB38 = hc.B38(hcVar2, hcVar2.getIntent().B55(strC9, arrayList6, arrayListCZ2, boolB49), strC9, arrayList6, arrayListCZ2, linkedHashSetB8, null, null, boolB49, false, false, null, null, null, null, null, 1011335);
            HashSet hashSet3 = new HashSet();
            int size10 = arrayList3.size();
            while (i106 < size10) {
                Object obj10 = arrayList3.get(i106);
                i106++;
                ss.B0(((k3) ((p51.k) obj10).CF).B, hashSet3);
            }
            return new g04.b7(hcVarB38, hashSet3);
        }
        return new g04.b7(hcVar2);
    }

    public static final cb Q(g35.j jVar) {
        return new cb((Object) jVar, (byte) 11);
    }

    public static final void R(g04.h hVar, k3 k3Var, List list, String str, Long l, boolean z, Set set, m0 m0Var, boolean z8, boolean z10, boolean z11, boolean z12, boolean z13, fb fbVar) {
        k3 k3Var2 = new k3(str, k3Var.B, d0.CG, k3Var.F + 1, false, false, null, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, false, null, null, false, null, false, null, null, null, false, k3Var.BP, false, null, false, false, false, false, false, null, null, null, false, false, null, false, -544, 2147483135);
        hVar.CL().Q(list);
        CF(hVar, new kt(k3Var, k3Var2, null, l, z, set, z10, z8, z11, z12, z13, fbVar, m0Var, 1110252));
    }

    public static final long S(byte[] bArr, int i, int i24) {
        long j = 0;
        for (int i39 = 0; i39 < i24; i39++) {
            j |= (((long) bArr[i + i39]) & 255) << (i39 * 8);
        }
        return j;
    }

    public static final long T(d1 d1Var, g5.b7 b7Var, cv cvVar, long j) {
        long j30;
        long jZ = b7Var.Z();
        if ((9223372034707292159L & jZ) != 9205357640488583168L && d1Var.H().CH.length() != 0) {
            long j60 = d1Var.H().CJ;
            f4.bz bzVarW = b7Var.W();
            int i = bzVarW != null ? g5.h.B[bzVarW.ordinal()] : -1;
            if (i != -1) {
                if (i == 1 || i == 2) {
                    int i24 = n4.br.D;
                    j30 = j60 >> 32;
                } else {
                    if (i != 3) {
                        o80.k.X();
                        return 0L;
                    }
                    int i39 = n4.br.D;
                    j30 = j60 & 4294967295L;
                }
                int i100 = (int) j30;
                n4.bn bnVarF = cvVar.F();
                if (bnVarF != null) {
                    n4.w wVar = bnVarF.C;
                    float fIntBitsToFloat = Float.intBitsToFloat((int) (jZ >> 32));
                    int iF = wVar.F(i100);
                    float fK = bnVarF.K(iF);
                    float fL = bnVarF.L(iF);
                    float fJ = p76.v.J(fIntBitsToFloat, Math.min(fK, fL), Math.max(fK, fL));
                    if (o6.q.C(j, 0L) || Math.abs(fIntBitsToFloat - fJ) <= ((int) (j >> 32)) / 2) {
                        float fH = wVar.H(iF);
                        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fH + ((wVar.C(iF) - fH) / 2.0f))) & 4294967295L) | (((long) Float.floatToRawIntBits(fJ)) << 32);
                        m1.bh bhVarH = cvVar.H();
                        if (bhVarH != null) {
                            if (!bhVarH.H()) {
                                bhVarH = null;
                            }
                            if (bhVarH != null) {
                                jFloatToRawIntBits = bl.H(jFloatToRawIntBits, c0.D(bhVarH));
                            }
                        }
                        return bl.T(cvVar, jFloatToRawIntBits);
                    }
                }
            }
        }
        return 9205357640488583168L;
    }

    public static final void V(int i, int i24) {
        if (i < 0 || i >= i24) {
            o80.k.W(e8.l.Q(i, "index: ", ", size: ", i24));
        }
    }

    public static boolean W(String str, int i, char c) {
        return i < str.length() && str.charAt(i) == c;
    }

    public static final void X(int i, int i24) {
        if (i < 0 || i > i24) {
            o80.k.W(e8.l.Q(i, "index: ", ", size: ", i24));
        }
    }

    public static final void Z(int i, int i24, int i39) {
        if (i < 0 || i24 > i39) {
            p99.d.Z(i39, c68.p.R("fromIndex: ", i, i24, ", toIndex: ", ", size: "));
        } else {
            if (i <= i24) {
                return;
            }
            p99.d.B3(e8.l.Q(i, "fromIndex: ", " > toIndex: ", i24));
        }
    }
}
