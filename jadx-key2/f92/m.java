package f92;

import c61.ch6;
import c61.d46;
import f60.hx;
import f60.j0;
import f60.j1;
import f60.jl;
import f60.jn;
import f60.jq;
import f60.jr;
import f60.k0;
import f88.k3;
import f88.k9;
import f88.kx;
import f88.l3;
import f88.l4;
import f88.l6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import m90.kq;
import m90.l2;

/* JADX INFO: loaded from: classes5.dex */
public abstract class m {
    public static final byte[] B = new byte[0];
    public static final f60.dg C = new f60.dg(null, null);
    public static final c72.bt D = new c72.bt("message_given_up");

    public static final k0 B(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            k0 k0Var = ((k) obj).B;
            if (k0Var != null) {
                arrayList2.add(k0Var);
            }
        }
        k0 k0Var2 = new k0((j1) null, (j1) null, (j1) null, (j1) null, (kx) null, (Boolean) null, (Map) null, (List) null, false, 1023);
        int size2 = arrayList2.size();
        int i24 = 0;
        while (i24 < size2) {
            Object obj2 = arrayList2.get(i24);
            i24++;
            k0 k0Var3 = (k0) obj2;
            k0Var2 = k0Var3.H != null ? k0.B(k0Var2, j0.CH, null, null, null, null, null, false, false, 1021) : H(k0Var2, k0Var3);
        }
        return k0Var2;
    }

    public static final d23.x B0(f04.f4 f4Var, String str, k26.bk bkVar, String str2, Boolean bool, Boolean bool2) {
        String str3 = (String) f4Var.F;
        p80.n nVarT = T((p80.n) f4Var.G, str2);
        p80.n nVar = (p80.n) f4Var.H;
        boolean z = f4Var.B;
        List list = (List) f4Var.J;
        boolean z8 = f4Var.C;
        d23.b8 b8Var = (d23.b8) f4Var.L;
        p80.n nVar2 = (p80.n) f4Var.M;
        Set setDZ = p52.b2.DZ((List) f4Var.K);
        d23.l lVar = (d23.l) f4Var.D;
        return new d23.x(str, bkVar, str3, nVarT, z8, lVar, lVar == d23.l.CH, lVar == d23.l.CF, z, list, nVar, b8Var, nVar2, bool, setDZ, bool2);
    }

    public static final void B1(bm bmVar, k0 k0Var) {
        j1 j1Var = k0Var.D;
        j1 j1Var2 = k0Var.C;
        j1 j1Var3 = k0Var.B;
        hx hxVar = hx.CH;
        String str = "";
        String str2 = "";
        if (!p70.q.H(j1Var3, hxVar)) {
            k32.fh fhVar = (k32.fh) f07.b5.BR(j1Var3, null);
            str2 = fhVar != null ? fhVar.B : null;
            if (str2 == null) {
                str2 = null;
            }
        }
        if (!p70.q.H(j1Var2, hxVar)) {
            k32.ff ffVar = (k32.ff) f07.b5.BR(j1Var2, null);
            str = ffVar != null ? ffVar.B : null;
            if (str == null) {
                str = null;
            }
        }
        Boolean boolValueOf = null;
        if (!p70.q.H(j1Var, j0.CH)) {
            k32.dt dtVar = (k32.dt) f07.b5.BR(j1Var, null);
            String str3 = dtVar != null ? dtVar.B : null;
            if (str3 == null) {
                str3 = "none";
            }
            boolValueOf = Boolean.valueOf(!str3.equals("none"));
        }
        Boolean bool = (Boolean) f07.b5.BR(k0Var.F, null);
        kx kxVar = k0Var.G;
        int i = 1;
        if (kxVar != null) {
            int iOrdinal = kxVar.ordinal();
            i = 3;
            if (iOrdinal != 0) {
                i = 4;
                if (iOrdinal != 1) {
                    i = 5;
                    if (iOrdinal != 2) {
                        i = 6;
                    }
                }
            }
        }
        bmVar.G(str2);
        bmVar.G(str);
        bmVar.M(boolValueOf == null ? 0 : 1);
        if (boolValueOf != null) {
            bmVar.M(boolValueOf.booleanValue() ? 1 : 0);
        }
        bmVar.M(bool == null ? 0 : 1);
        if (bool != null) {
            bmVar.M(bool.booleanValue() ? 1 : 0);
        }
        bmVar.M(d2.fn.X(i));
    }

    public static final f88.b6 B2(bl blVar) {
        int iP = blVar.P();
        if (iP == 0) {
            return null;
        }
        if (iP != 1) {
            String strK = blVar.K();
            if (strK != null) {
                return new f88.b5(strK);
            }
            return null;
        }
        String strK2 = blVar.K();
        if (strK2 != null) {
            return new f88.b4(strK2);
        }
        return null;
    }

    public static final dk C(cj cjVar) {
        cjVar.B8.CH.CH = true;
        dk dkVar = new dk(cjVar);
        p90.b9.BF((p96.f) cjVar.G.C, null, 0, new f52.b0((Object) dkVar, (Object) cjVar, (byte) 27), 3);
        return dkVar;
    }

    public static final void D(bm bmVar, cj cjVar) {
        f62.h3 h3Var = cjVar.H;
        Boolean bool = (Boolean) h3Var.K.get();
        int i = 1;
        if (!bool.equals(Boolean.FALSE)) {
            i = 2;
            if (!bool.equals(Boolean.TRUE)) {
                o80.k.X();
                return;
            }
        }
        String str = (String) cj.D("", h3Var.H, "asking the app");
        bmVar.M(d2.fn.X(i));
        bmVar.H(str);
    }

    public static final void F(Exception exc, String str) {
        if (exc instanceof CancellationException) {
            throw exc;
        }
        f75.h.L(str == null ? "a hub chat's read or write on the device failed" : str.concat(" read failed"), exc, p52.t.C0(new String[]{str == null ? "hub_device_fault" : "hub_opening_read_fault", str}));
    }

    public static final k9 G(k9 k9Var) {
        List list = k9Var.C;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!((f88.v) obj).B.G) {
                break;
            }
            arrayList.add(obj);
        }
        return k9.B38(k9Var, null, arrayList, 1);
    }

    public static final k0 H(k0 k0Var, k0 k0Var2) {
        j1 j1Var = k0Var2.B;
        j1 j1Var2 = k0Var.B;
        j0 j0Var = j0.CH;
        if (p70.q.H(j1Var, j0Var)) {
            j1Var = j1Var2;
        }
        j1 j1Var3 = k0Var2.C;
        j1 j1Var4 = k0Var.C;
        if (p70.q.H(j1Var3, j0Var)) {
            j1Var3 = j1Var4;
        }
        j1 j1Var5 = k0Var2.D;
        j1 j1Var6 = k0Var.D;
        if (p70.q.H(j1Var5, j0Var)) {
            j1Var5 = j1Var6;
        }
        j1 j1Var7 = k0Var2.F;
        j1 j1Var8 = k0Var.F;
        if (p70.q.H(j1Var7, j0Var)) {
            j1Var7 = j1Var8;
        }
        kx kxVar = k0Var2.G;
        if (kxVar == null) {
            kxVar = k0Var.G;
        }
        return new k0(j1Var, j1Var3, j1Var5, j1Var7, kxVar, (Boolean) null, (Map) null, (List) null, false, 992);
    }

    public static final p83.f J(List list) {
        return list.isEmpty() ? p84.k.CG : p83.b.D(list);
    }

    public static final Long K(dl dlVar) {
        b58.dv dvVar = dlVar.D;
        if (dvVar == null) {
            return null;
        }
        if (!((String) dvVar.CG).equals("ConnectError")) {
            dvVar = null;
        }
        if (dvVar != null) {
            return Long.valueOf(dvVar.CJ);
        }
        return null;
    }

    public static final String L(dl dlVar) {
        String strG;
        Throwable th = dlVar.R;
        if (th != null && (strG = c72.b.G(th)) != null) {
            return strG;
        }
        b58.dv dvVar = dlVar.D;
        String strC6 = f93.h.C6(dvVar != null ? (String) dvVar.CH : null);
        return strC6 == null ? f93.h.C6(dlVar.B) : strC6;
    }

    public static final f60.dj M(dl dlVar) {
        if (dlVar == null) {
            return f60.df.CH;
        }
        if (dlVar.C == null && dlVar.R == null && !dlVar.H()) {
            b58.dv dvVar = dlVar.D;
            if (!p70.q.H(dvVar != null ? (String) dvVar.CG : null, "ConnectError")) {
                return C;
            }
        }
        return dlVar.J() ? new f60.dg(dlVar.G(), dlVar.B()) : new f60.dg(dlVar.C(), null);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002d  */
    /* JADX WARN: Code duplicated, block: B:154:0x0281  */
    /* JADX WARN: Code duplicated, block: B:17:0x0054  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d5  */
    public static final void N(bm bmVar, l88.cr crVar) {
        f60.q mVar;
        String str;
        int i;
        boolean z;
        List listC;
        String str2;
        String str3;
        d44.w wVar = (d44.w) crVar.CK;
        cj cjVar = (cj) crVar.CG;
        jn jnVar = (jn) crVar.CH;
        f60.h6 h6VarN = jnVar.N();
        f60.g5 g5VarBD = f04.fx.BD(jnVar);
        String str4 = h6VarN.K;
        f60.n nVar = f60.n.CH;
        if (str4 != null) {
            mVar = new f60.m(str4);
        } else if (g5VarBD != null) {
            mVar = nVar;
            if (g5VarBD.M == null && !g5VarBD.N) {
                mVar = f60.p.CH;
            }
        } else {
            mVar = f60.p.CH;
        }
        String str5 = (String) cjVar.H.H.invoke();
        String strC0 = f07.bs.C0(cjVar.H.J.CG);
        boolean z8 = jnVar instanceof jl;
        int i24 = 3;
        if (z8) {
            k26.b9 b9Var = (k26.b9) crVar.CM;
            if (b9Var == null || b9Var.F) {
                i24 = 1;
                switch (((jl) jnVar).C.ordinal()) {
                    case 0:
                    case 1:
                    case 2:
                        break;
                    case 3:
                        i24 = 2;
                        break;
                    case 4:
                        i24 = 4;
                        break;
                    case 5:
                        i24 = 5;
                        break;
                    case 6:
                        i24 = 6;
                        break;
                    case 7:
                    default:
                        i24 = 10;
                        break;
                    case 8:
                        i24 = 9;
                        break;
                    case 9:
                        i24 = 8;
                        break;
                    case 10:
                    case 11:
                        i24 = 7;
                        break;
                }
            } else {
                i24 = 6;
            }
        }
        boolean z10 = h6VarN.Q;
        String str6 = (String) wVar.D;
        if (str6 == null) {
            str6 = null;
        }
        if (g5VarBD != null) {
            k32.fc fcVarBR = cjVar.J().BR();
            if (h6VarN.Q) {
                fcVarBR = null;
            }
            k32.fc fcVarR = k26.h.R(fcVarBR, new k32.fc(g5VarBD.D));
            String str7 = fcVarR != null ? fcVarR.B : null;
            k32.bs bsVar = str7 != null ? new k32.bs(str7) : null;
            if (bsVar != null) {
                str = bsVar.B;
            } else {
                str = null;
            }
        } else {
            str = null;
        }
        int i39 = 2;
        if (!(str != null ? str.equals("enabled") : false)) {
            i39 = 1;
            if (str != null ? str.equals("disabled") : false) {
                i39 = 3;
            }
        }
        k26.b bVar = g5VarBD != null ? g5VarBD.F : null;
        if (bVar != null) {
            int iOrdinal = bVar.ordinal();
            i = 2;
            if (iOrdinal != 0) {
                i = 6;
                if (iOrdinal == 2) {
                    i = 3;
                }
            }
        } else if (g5VarBD != null) {
            i = 5;
            if (!g5VarBD.H) {
                i = 1;
                if (g5VarBD != null && g5VarBD.G) {
                    i = 4;
                }
            }
        } else {
            i = 1;
            if (g5VarBD != null) {
                i = 4;
            }
        }
        String strG2 = mVar.G2();
        boolean zEquals = mVar.equals(nVar);
        String str8 = (String) wVar.B;
        List list = (List) crVar.CL;
        ArrayList arrayList = new ArrayList(p52.b3.B5(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((k32.cp) it.next()).B);
        }
        l6 l6Var = (l6) wVar.F;
        int i100 = 2;
        if (!p70.q.H(l6Var, l4.CH)) {
            i100 = 1;
            if (l6Var instanceof l3) {
                int iOrdinal2 = ((l3) l6Var).CF.ordinal();
                i100 = 3;
                if (iOrdinal2 != 0) {
                    i100 = 4;
                    if (iOrdinal2 != 1) {
                        i100 = 5;
                        if (iOrdinal2 != 2) {
                            i100 = 6;
                        }
                    }
                }
            }
        }
        boolean z11 = wVar.C;
        l88.cr crVar2 = g5VarBD != null ? crVar : null;
        bmVar.H(str5);
        bmVar.H(strC0);
        bmVar.M(d2.fn.X(i24));
        bmVar.M(z10 ? 1 : 0);
        bmVar.G(str6);
        bmVar.M(d2.fn.X(i39));
        bmVar.M(d2.fn.X(i));
        bmVar.G(strG2);
        bmVar.M(zEquals ? 1 : 0);
        bmVar.G(str8);
        bmVar.P(arrayList.size());
        int size = arrayList.size();
        int i101 = 0;
        while (i101 < size) {
            Object obj = arrayList.get(i101);
            i101++;
            bmVar.H((String) obj);
        }
        bmVar.M(d2.fn.X(i100));
        bmVar.M(z11 ? 1 : 0);
        bmVar.M(crVar2 != null ? 1 : 0);
        if (crVar2 != null) {
            jn jnVar2 = (jn) crVar2.CH;
            f60.g5 g5VarBD2 = f04.fx.BD(jnVar2);
            if (g5VarBD2 == null || (str2 = g5VarBD2.J) == null) {
                str2 = null;
            }
            f60.g5 g5VarBD3 = f04.fx.BD(jnVar2);
            if (g5VarBD3 == null || (str3 = g5VarBD3.M) == null) {
                str3 = null;
            }
            f60.g5 g5VarBD4 = f04.fx.BD(jnVar2);
            k26.bm bmVar2 = g5VarBD4 != null ? g5VarBD4.K : null;
            boolean z12 = jnVar2.N().G;
            String str9 = jnVar2.N().F;
            if (str9 == null) {
                str9 = null;
            }
            String str10 = jnVar2.N().D;
            if (str10 == null) {
                str10 = null;
            }
            List list2 = (List) ((d44.w) crVar2.CK).G;
            bmVar.G(str2);
            bmVar.G(str3);
            bmVar.M(bmVar2 != null ? 1 : 0);
            if (bmVar2 != null) {
                String str11 = bmVar2.B;
                String str12 = bmVar2.C;
                bmVar.H(str11);
                bmVar.H(str12);
            }
            bmVar.M(z12 ? 1 : 0);
            bmVar.G(str9);
            bmVar.G(str10);
            t.BV(bmVar, list2);
        }
        jl jlVar = z8 ? (jl) jnVar : null;
        jr jrVar = jlVar != null ? jlVar.B : null;
        jq jqVar = jrVar instanceof jq ? (jq) jrVar : null;
        String str13 = jqVar != null ? jqVar.CG : null;
        byte b = 0;
        if (str13 != null) {
            gf gfVarJ = cjVar.J();
            if (!((Boolean) gfVarJ.BZ.getValue()).booleanValue() || ((listC = gfVarJ.BL().C()) != null && listC.isEmpty())) {
                z = false;
            } else {
                Iterator it2 = listC.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (p70.q.H(((k3) it2.next()).B, str13)) {
                            f88.f1 f1VarZ = gfVarJ.Z();
                            if (f1VarZ != null) {
                                z = true;
                                if (!((Boolean) cj.F(cjVar, Boolean.FALSE, new gt(crVar, f1VarZ, b))).booleanValue()) {
                                }
                            }
                        }
                    }
                    z = false;
                }
            }
        } else {
            z = false;
        }
        f60.hb hbVar = (f60.hb) crVar.CJ;
        f60.h7 h7Var = hbVar instanceof f60.h7 ? (f60.h7) hbVar : null;
        String str14 = h7Var != null ? h7Var.CF : null;
        if (str14 == null) {
            str14 = "";
        }
        if (hbVar.equals(f60.h9.CH)) {
            bmVar.M(0);
            return;
        }
        if (str13 == null) {
            bmVar.M(2);
            bmVar.H(str14);
        } else if (z) {
            bmVar.M(1);
            bmVar.H(str13);
            bmVar.H(str14);
        } else {
            bmVar.M(3);
            bmVar.H(str13);
            bmVar.H(str14);
        }
    }

    public static final boolean P(f88.v vVar) {
        f88.bd bdVar = vVar.C;
        f88.bc_ bc_Var = vVar.B;
        return ((bc_Var.F instanceof f88.b0) && bc_Var.G && ((p52.b) bdVar.B).isEmpty() && ((p52.b) bdVar.G).isEmpty()) ? false : true;
    }

    public static final g5 Q(g5 g5Var, List list) {
        ch6 ch6Var;
        d46 d46Var;
        String str = g5Var.C;
        if (!list.isEmpty() && p79.b5.BW(str, "/PerformAction", false) && (d46Var = (ch6Var = (ch6) ch6.KM.H(g5Var.F)).CL) != null) {
            if (d46Var.L6.isEmpty()) {
                d46Var = null;
            }
            if (d46Var != null) {
                return new g5(g5Var.B, str, g5Var.D, ch6.L(ch6Var, null, d46.L(d46Var, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, list, null, null, -1, 2113929215), null, null, null, null, null, -3, 134217727).B());
            }
        }
        return g5Var;
    }

    public static final String R(f62.h3 h3Var) {
        p82.c cVarB = h3Var.F.B();
        String strB8 = e8.l.B8(p79.x.DB(kq.BK(cVarB.CF, 32), 13, '0'), p79.x.DB(kq.BK(cVarB.CG, 32), 13, '0'));
        ArrayList arrayList = new ArrayList(strB8.length());
        for (int i = 0; i < strB8.length(); i++) {
            arrayList.add(Character.valueOf("0123456789abcdefghjkmnpqrstvwxyz".charAt(l2.S(strB8.charAt(i), 32))));
        }
        return "mutsess_".concat(p52.b2.C9(arrayList, "", null, null, null, 62));
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002f A[EDGE_INSN: B:16:0x002f->B:17:0x0030 BREAK  A[LOOP:0: B:8:0x0014->B:14:0x0028]] */
    public static final String S(String str) {
        if (str != null) {
            if (!p79.b5.C5(str, "/", false)) {
                str = null;
                break;
            }
            int i = 0;
            if (!p79.b5.C5(str, "//", false)) {
                while (true) {
                    if (i >= str.length()) {
                        k26.b8.B(str);
                        break;
                    }
                    char cCharAt = str.charAt(i);
                    if (cCharAt == '\\' || Character.isISOControl(cCharAt)) {
                        str = null;
                        break;
                    }
                    i++;
                }
            } else {
                str = null;
                break;
            }
            k26.b8 b8Var = str != null ? new k26.b8(str) : null;
            String str2 = b8Var != null ? b8Var.B : null;
            if (str2 != null) {
                return str2;
            }
        }
        return null;
    }

    public static final p80.n T(p80.n nVar, String str) {
        if (nVar != null) {
            return nVar;
        }
        p80.n nVar2 = p80.n.CH;
        p80.n nVarB = p80.h.B(0L);
        X(str);
        return nVarB;
    }

    public static final Boolean V(bl blVar) {
        Boolean bool = Boolean.FALSE;
        Boolean bool2 = Boolean.TRUE;
        int iP = blVar.P();
        if (iP != 0) {
            return iP != 1 ? bool2 : bool;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r41v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v3, types: [p52.b9] */
    public static final d23.b1 W(bl blVar) {
        c84.bv bvVar;
        c84.dg dgVar;
        int iP = blVar.P();
        d23.b0 b0Var = d23.b0.CH;
        d23.b1 wVar = null;
        wVar = null;
        wVar = null;
        Map linkedHashMap = null;
        wVar = null;
        if (iP == 0) {
            c92.k.B(c92.j.CH, "RecentItem", null);
        } else if (iP == 1) {
            String strL = blVar.L();
            if (strL.length() != 0) {
                p80.n nVarBJ = blVar.B() ? t.BJ(blVar) : null;
                p80.n nVarBJ2 = blVar.B() ? t.BJ(blVar) : null;
                c84.db dbVar = blVar.B() ? new c84.db(blVar.L(), blVar.L()) : null;
                c84.b0 b0Var2 = null;
                if (blVar.B()) {
                    int iP2 = blVar.P();
                    b0Var2 = iP2 != 0 ? iP2 != 1 ? c84.b0.CG : c84.b0.CF : c84.b0.CH;
                }
                int iP3 = blVar.P();
                d23.b8 b8Var = null;
                if (iP3 != 0) {
                    if (iP3 == 1) {
                        b8Var = d23.b8.CF;
                    } else if (iP3 != 2) {
                        b8Var = iP3 != 3 ? d23.b8.CJ : d23.b8.CH;
                    } else {
                        b8Var = d23.b8.CG;
                    }
                }
                p80.n nVarBJ3 = blVar.B() ? t.BJ(blVar) : null;
                boolean zB = blVar.B();
                String strL2 = blVar.L();
                String strK = blVar.K();
                c84.k kVar = null;
                if (blVar.B()) {
                    if (blVar.B()) {
                        linkedHashMap = new LinkedHashMap();
                        int iD = blVar.D();
                        for (int i = 0; i < iD; i++) {
                            linkedHashMap.put(new k32.d3(blVar.L()), Boolean.valueOf(blVar.B()));
                        }
                        if (linkedHashMap.isEmpty()) {
                            linkedHashMap = p52.bb.CF;
                        }
                    }
                    Boolean boolV = V(blVar);
                    Boolean boolV2 = V(blVar);
                    Boolean boolV3 = V(blVar);
                    int iP4 = blVar.P();
                    String str = iP4 != 0 ? iP4 != 1 ? "light" : "advanced" : null;
                    String strK2 = blVar.K();
                    if (strK2 == null) {
                        strK2 = null;
                    }
                    String strK3 = blVar.K();
                    if (strK3 == null) {
                        strK3 = null;
                    }
                    String str2 = null;
                    if (blVar.B()) {
                        k32.bs bsVar = new k32.bs("enabled");
                        str2 = "disabled";
                        k32.bs bsVar2 = new k32.bs("disabled");
                        int iP5 = blVar.P();
                        if (iP5 == 0) {
                            bsVar = null;
                        } else if (iP5 != 1) {
                            bsVar = bsVar2;
                        }
                        String str3 = bsVar != null ? bsVar.B : null;
                        if (str3 == null) {
                            c92.k.B(c92.j.CF, "ConversationSettings.chat_memory_mode", null);
                        } else {
                            str2 = str3;
                        }
                    }
                    kVar = new c84.k(linkedHashMap, boolV, boolV2, str, strK2, strK3, boolV3, str2);
                }
                boolean zB2 = blVar.B();
                boolean zB3 = blVar.B();
                String strK4 = blVar.K();
                boolean zB4 = blVar.B();
                boolean zB5 = blVar.B();
                int iP6 = blVar.P();
                c84.bb bbVar = iP6 != 0 ? iP6 != 1 ? c84.bb.CG : c84.bb.CF : null;
                c84.dc dcVar = null;
                if (blVar.B()) {
                    int iP7 = blVar.P();
                    c84.dd ddVar = iP7 != 0 ? iP7 != 1 ? c84.dd.CG : c84.dd.CF : c84.dd.CH;
                    int iP8 = blVar.P();
                    if (iP8 == 0) {
                        dgVar = c84.dg.CJ;
                    } else if (iP8 != 1) {
                        dgVar = iP8 != 2 ? c84.dg.CH : c84.dg.CG;
                    } else {
                        dgVar = c84.dg.CF;
                    }
                    dcVar = new c84.dc(ddVar, dgVar);
                }
                boolean zB6 = blVar.B();
                String strK5 = blVar.K();
                ?? arrayList = 0;
                if (blVar.B()) {
                    int iD2 = blVar.D();
                    if (iD2 == 0) {
                        arrayList = p52.b9.CF;
                    } else {
                        arrayList = new ArrayList(iD2);
                        do {
                            int iP9 = blVar.P();
                            if (iP9 == 0) {
                                bvVar = c84.bv.CF;
                            } else if (iP9 != 1) {
                                bvVar = iP9 != 2 ? c84.bv.CJ : c84.bv.CH;
                            } else {
                                bvVar = c84.bv.CG;
                            }
                            arrayList.add(bvVar);
                            iD2--;
                        } while (iD2 > 0);
                    }
                }
                p80.n nVarT = T(nVarBJ, "RecentChat.created_at");
                p80.n nVarT2 = T(nVarBJ2, "RecentChat.updated_at");
                String str4 = dbVar != null ? dbVar.B : null;
                Boolean bool = Boolean.TRUE;
                Boolean bool2 = bool;
                if (b0Var2 == null) {
                    bool2 = null;
                }
                if (strK == null) {
                    strK = null;
                }
                if (kVar == null) {
                    kVar = new c84.k(255, null, null, null, null);
                }
                if (strK4 == null) {
                    strK4 = null;
                }
                c84.v vVar = zB4 ? c84.v.CF : null;
                if (!zB6) {
                    bool = null;
                }
                String str5 = null;
                if (strK5 != null) {
                    k32.cm cmVar = k32.cm.B;
                    String strF = k32.cm.F(strK5, "trig");
                    if (strF == null) {
                        strF = null;
                    }
                    if (strF == null) {
                        X("RecentChat.routine_run.trigger_id");
                        strF = null;
                    }
                    k32.fq fqVar = strF != null ? new k32.fq(strF) : null;
                    if (fqVar != null) {
                        str5 = fqVar.B;
                    }
                }
                wVar = new d23.w(new c84.m(strL, nVarT, nVarT2, strL2, strK, kVar, zB2, str4, dbVar, zB3, strK4, bool2, b0Var2, vVar, Boolean.valueOf(zB5), dcVar, bool, str5, arrayList, bbVar), b8Var, nVarBJ3, zB);
            }
            if (wVar == null) {
                X("RecentChat.uuid");
                wVar = null;
            }
        } else if (iP == 2) {
            String strL3 = blVar.L();
            f04.f4 f4VarBG = strL3.length() != 0 ? t.BG(blVar) : null;
            if (f4VarBG != null) {
                wVar = B0(f4VarBG, strL3, k26.bk.CF, "RecentCoworkSession.updated_at", null, null);
            } else {
                X("RecentCoworkSession.id");
                wVar = null;
            }
        } else if (iP == 3) {
            String strL4 = blVar.L();
            wVar = strL4.length() != 0 ? B0(t.BG(blVar), strL4, k26.bk.CG, "RecentCodeSession.updated_at", V(blVar), V(blVar)) : null;
            if (wVar == null) {
                X("RecentCodeSession.id");
                wVar = null;
            }
        } else if (iP == 4) {
            String strL5 = blVar.L();
            String strL6 = blVar.L();
            p80.n nVarBJ4 = blVar.B() ? t.BJ(blVar) : null;
            boolean zB7 = blVar.B();
            boolean zB8 = blVar.B();
            String strK6 = blVar.K();
            boolean zB9 = blVar.B();
            if (!k32.cw.B.H(strL5)) {
                strL5 = null;
            }
            if (strL5 == null) {
                X("RecentArtifact.uuid");
                wVar = null;
            } else {
                wVar = new d23.v(strL5, strL6, T(nVarBJ4, "RecentArtifact.updated_at"), zB7, zB8, strK6, zB9);
            }
        } else if (iP != 5) {
            wVar = null;
        } else {
            String strL7 = blVar.L();
            if (strL7.length() != 0) {
                String strL8 = blVar.L();
                if (strL8.length() != 0) {
                    String strL9 = blVar.L();
                    p80.n nVarBJ5 = blVar.B() ? t.BJ(blVar) : null;
                    int iP10 = blVar.P();
                    char c = 1;
                    if (iP10 != 0) {
                        c = 3;
                        if (iP10 == 1) {
                            c = 2;
                        }
                    }
                    boolean zB10 = blVar.B();
                    boolean zB11 = blVar.B();
                    if (p79.x.D1(strL9)) {
                        strL9 = null;
                    }
                    wVar = new d23.z(strL8, strL7, strL9, T(nVarBJ5, "RecentThread.updated_at"), k26.b4.BD(c == 3, c == 2, zB10, zB11));
                }
                if (wVar == null) {
                    X("RecentThread.channel_id");
                    wVar = b0Var;
                }
            }
            if (wVar == null) {
                X("RecentThread.id");
                wVar = null;
            }
        }
        return wVar == null ? b0Var : wVar;
    }

    public static void X(String str) {
        c92.k.B(c92.j.CJ, str, null);
    }

    public static final boolean Z(f88.dx dxVar, List list) {
        p83.l lVar = dxVar.B;
        k32.d5 d5Var = (k32.d5) p52.b2.C3(list);
        String str = d5Var != null ? d5Var.B : null;
        if (str == null) {
            return false;
        }
        k3 k3Var = (k3) d98.fq.H(lVar, str);
        String str2 = k3Var != null ? k3Var.C : null;
        k32.d5 d5Var2 = str2 != null ? new k32.d5(str2) : null;
        String str3 = d5Var2 != null ? d5Var2.B : null;
        if (str3 == null) {
            return false;
        }
        k3 k3Var2 = (k3) d98.fq.H(lVar, str3);
        return p70.q.H(k3Var2 != null ? Boolean.valueOf(k3Var2.M) : null, Boolean.TRUE);
    }
}
