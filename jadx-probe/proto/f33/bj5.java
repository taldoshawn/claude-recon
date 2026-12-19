package f33;

import com.anthropic.claude.api.errors.ResponseJsonParseException;
import com.anthropic.claude.core.telemetry.SilentException;
import com.anthropic.claude.networking.sse.SseStreamException;
import j18.ds0;
import j18.ds2;
import j18.ds3;
import j18.ds8;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class bj5 {
    public static final p55.b F3 = p55.c.B(new b24(1), new b24(7), new b24(8));
    public static final long F4;
    public static final long F5;
    public static final long F6;
    public static final long F7;
    public static final long F8;
    public static final long F9;
    public static final long FB;
    public static final long FC;
    public static final long FD;
    public final g12.z B;
    public final f23.b7 B0;
    public final d50.bj B1;
    public final d72.gp B2;
    public final d20 B3;
    public final String B4;
    public final h9.b3 B5;
    public final h9.b3 B6;
    public final h9.b3 B7;
    public final h9.cj B8;
    public final h9.cj B9;
    public final h9.cf BB;
    public final sg BC;
    public final h9.cf BD;
    public final h9.cj BF;
    public final h9.cj BG;
    public final h9.cj BH;
    public p90.cx BJ;
    public final h9.cj BK;
    public final h9.b3 BL;
    public final h9.b3 BM;
    public final bd4 BN;
    public final h9.cj BP;
    public final h9.cj BQ;
    public final b74 BR;
    public final f16.db4 BS;
    public final h9.cj BT;
    public long BV;
    public boolean BW;
    public final h9.cj BX;
    public boolean BZ;
    public final df9 C;
    public int C0;
    public final h9.cj C1;
    public final LinkedHashSet C2;
    public boolean C3;
    public final h9.cj C4;
    public String C5;
    public int C6;
    public p90.bf C7;
    public int C8;
    public final h9.cj C9;
    public final h9.cj CB;
    public int CC;
    public int CD;
    public p90.cx CF;
    public boolean CG;
    public boolean CH;
    public final h9.cj CJ;
    public boolean CK;
    public p90.b0 CL;
    public Set CM;
    public boolean CN;
    public final LinkedHashSet CP;
    public long CQ;
    public final h9.cj CR;
    public final h9.cj CS;
    public boolean CT;
    public boolean CV;
    public p90.cx CW;
    public final h9.cj CX;
    public p90.cx CZ;
    public final j10.nw D;
    public Set D0;
    public Set D1;
    public final h9.cj D2;
    public final h9.b3 D3;
    public final h9.b3 D4;
    public final h9.b3 D5;
    public final h9.b3 D6;
    public final h9.b3 D7;
    public final h9.b3 D8;
    public final h9.cj D9;
    public boolean DB;
    public final String DC;
    public e98.bn DD;
    public final h9.cj DF;
    public final h9.cj DG;
    public int DH;
    public boolean DJ;
    public final h9.cj DK;
    public final h9.cj DL;
    public final dl8 DM;
    public final h9.cj DN;
    public final h9.cj DP;
    public final h9.cj DQ;
    public final ck5 DR;
    public final bh0 DS;
    public final bh2 DT;
    public final HashMap DV;
    public final h9.cj DW;
    public final h9.cj DX;
    public final l7 DZ;
    public final j10.c8 F;
    public p90.cx F0;
    public final HashMap F1;
    public int F2;
    public final j11.c G;
    public final g67.bv H;
    public final f16.c1 J;
    public final f34.sf K;
    public final g62.c L;
    public final g73.b M;
    public final String N;
    public final f31.k7 P;
    public final bj8 Q;
    public final bj8 R;
    public final c72.bb S;
    public final f31.k7 T;
    public final g36.r V;
    public final d30 W;
    public final dd X;
    public final d31 Z;

    static {
        p80.h hVar = p80.j.CG;
        p80.m mVar = p80.m.SECONDS;
        F4 = p80.l.W(60, mVar);
        F5 = p80.l.W(300, mVar);
        F6 = p80.l.W(15, mVar);
        F7 = p80.l.W(30, mVar);
        F8 = p80.l.W(10, mVar);
        F9 = p80.l.W(30, mVar);
        p80.m mVar2 = p80.m.MINUTES;
        FB = p80.l.W(5, mVar2);
        FC = p80.l.W(5, mVar2);
        FD = p80.l.W(10, mVar2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public bj5(g12.z zVar, df9 df9Var, j10.nw nwVar, j10.c8 c8Var, j11.c cVar, g67.bv bvVar, f16.c1 c1Var, f34.sf sfVar, g62.c cVar2, g73.b bVar, String str, f31.k7 k7Var, bj8 bj8Var, bj8 bj8Var2, c72.bb bbVar, f31.k7 k7Var2, g36.r rVar, d30 d30Var, dd ddVar, d31 d31Var, f23.b7 b7Var, d50.bj bjVar, d72.gp gpVar, d20 d20Var) {
        this.B = zVar;
        this.C = df9Var;
        this.D = nwVar;
        this.F = c8Var;
        this.G = cVar;
        this.H = bvVar;
        this.J = c1Var;
        this.K = sfVar;
        this.L = cVar2;
        this.M = bVar;
        this.N = str;
        this.P = k7Var;
        this.Q = bj8Var;
        this.R = bj8Var2;
        this.S = bbVar;
        this.T = k7Var2;
        this.V = rVar;
        this.W = d30Var;
        this.X = ddVar;
        this.Z = d31Var;
        this.B0 = b7Var;
        this.B1 = bjVar;
        this.B2 = gpVar;
        this.B3 = d20Var;
        this.B4 = f89.t.M(str);
        h9.bs bsVar = h9.bs.CL;
        f16.lg lgVar = new f16.lg(this, (byte) 10);
        f75.q qVar = h9.dl.B;
        this.B5 = new h9.b3(bsVar, lgVar);
        byte b = 8;
        this.B6 = new h9.b3(bsVar, new f16.bk2(this, b));
        this.B7 = new h9.b3(bsVar, new f16.lg(this, (byte) 15));
        Boolean bool = Boolean.FALSE;
        this.B8 = h9.j.BH(bool);
        this.B9 = h9.j.BH(null);
        this.BB = new h9.cf(0);
        this.BC = new sg(zVar);
        this.BD = new h9.cf(0);
        p52.bc_ bc_Var = p52.bc_.CF;
        this.BF = h9.j.BH(bc_Var);
        this.BG = h9.j.BH(bc_Var);
        this.BH = h9.j.BH(bool);
        h9.bs bsVar2 = h9.bs.CJ;
        p52.bb bbVar2 = p52.bb.CF;
        this.BK = new h9.cj(bbVar2, bsVar2);
        this.BL = h9.dl.C(new f16.lg(this, (byte) 3));
        this.BM = h9.dl.C(new f16.lg(this, (byte) 4));
        this.BN = new bd4(this, (byte) 0);
        this.BP = h9.j.BH(bool);
        p87.d dVar = p87.d.CL;
        dVar.getClass();
        this.BQ = h9.j.BH(dVar);
        this.BR = new b74(df9Var, zVar, new f16.lg(this, (byte) 5), new f16.lg(this, (byte) 6));
        f16.db4 db4Var = new f16.db4();
        db4Var.CF = k7Var;
        db4Var.CH = h9.j.BH(null);
        this.BS = db4Var;
        this.BT = h9.j.BH(null);
        this.BV = Long.MIN_VALUE;
        this.BX = h9.j.BH(null);
        this.C1 = h9.j.BH(null);
        this.C2 = new LinkedHashSet();
        this.C4 = h9.j.BH(vp.CF);
        this.C9 = h9.j.BH(bbVar2);
        this.CB = h9.j.BH(bbVar2);
        this.CJ = h9.j.BH(bool);
        this.CM = bc_Var;
        this.CP = new LinkedHashSet();
        this.CR = h9.j.BH(bool);
        this.CS = h9.j.BH(bool);
        this.CX = h9.j.BH(bool);
        this.F2 = 1;
        this.D0 = bc_Var;
        this.D1 = bc_Var;
        this.D2 = h9.j.BH(bbVar2);
        this.D3 = new h9.b3(bsVar, new f16.lg(this, (byte) 7));
        this.D4 = new h9.b3(bsVar, new f16.lg(this, b));
        this.D5 = new h9.b3(bsVar, new f16.lg(this, (byte) 9));
        this.D6 = new h9.b3(bsVar, new f16.lg(this, (byte) 11));
        this.D7 = new h9.b3(bsVar, new f16.lg(this, (byte) 12));
        this.D8 = new h9.b3(bsVar, new f16.lg(this, (byte) 13));
        this.D9 = h9.j.BH(bf8.CH);
        this.DC = df9Var instanceof df8 ? "channel-".concat(((df8) df9Var).B) : "thread-".concat(((df7) df9Var).C);
        this.DF = h9.j.BH(bc_Var);
        this.DG = h9.j.BH(bbVar2);
        this.DK = h9.j.BH(null);
        this.DL = h9.j.BH(bc_Var);
        this.DM = new dl8();
        this.DN = h9.j.BH(bc_Var);
        this.DP = h9.j.BH(bool);
        this.DQ = h9.j.BH(bc_Var);
        this.DR = new ck5(zVar, df9Var.B21(), nwVar, cVar, new f16.lg(this, (byte) 14), new f31.j8(1, this, null, "", "af17bf453032", 0, (byte) 18), new f31.j8(1, this, 0 == true ? 1 : 0, "", "726bc5631b82", 0, (byte) 19));
        this.DS = new bh0(this);
        this.DT = new bh2(this);
        this.DV = new HashMap();
        this.DW = h9.j.BH(bc_Var);
        this.DX = h9.j.BH(bbVar2);
        df7 df7Var = df9Var instanceof df7 ? (df7) df9Var : null;
        this.DZ = df7Var != null ? new l7(nwVar, df9Var.B21(), df7Var.C) : null;
        this.F1 = new HashMap();
        p90.b9.BF(zVar, null, 0, new cx(this, b), 3);
    }

    public static boolean BQ(j18.bj9 bj9Var, String str) {
        String str2 = bj9Var.JZ;
        j18.bc8 bc8Var = bj9Var.K2;
        if (p70.q.H(str2, str) || p70.q.H(bj9Var.JX, str)) {
            return true;
        }
        j18.bc7 bc7Var = bc8Var instanceof j18.bc7 ? (j18.bc7) bc8Var : null;
        String str3 = bc7Var != null ? bc7Var.B : null;
        if (str3 != null ? str3.equals(str) : false) {
            return true;
        }
        j18.bb3 bb3Var = bc8Var instanceof j18.bb3 ? (j18.bb3) bc8Var : null;
        String str4 = bb3Var != null ? bb3Var.B : null;
        return str4 != null ? str4.equals(str) : false;
    }

    public static boolean BS(Throwable th) {
        SseStreamException sseStreamException = th instanceof SseStreamException ? (SseStreamException) th : null;
        d27.d dVar = sseStreamException != null ? sseStreamException.CF : null;
        d27.b bVar = dVar instanceof d27.b ? (d27.b) dVar : null;
        if (bVar != null) {
            int i = bVar.CF;
            return 400 <= i && i < 500 && i != 429;
        }
        d27.c cVar = dVar instanceof d27.c ? (d27.c) dVar : null;
        Throwable th2 = cVar != null ? cVar.B : null;
        ResponseJsonParseException responseJsonParseException = th2 instanceof ResponseJsonParseException ? (ResponseJsonParseException) th2 : null;
        Integer num = responseJsonParseException != null ? responseJsonParseException.CG : null;
        if (num == null || num.intValue() != 404) {
            return num != null && num.intValue() == 410;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static p83.l BW(p83.l lVar, p69.g gVar) {
        Collection collectionValues = lVar.values();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (!((Boolean) gVar.invoke(obj)).booleanValue()) {
                arrayList.add(obj);
            }
        }
        HashSet hashSet = new HashSet();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            hashSet.add(new j18.h9(((j18.bj9) obj2).JX));
        }
        p83.k kVarBuilder = lVar.builder();
        p52.b7.BH(((p52.n) kVarBuilder).C(), hashSet);
        return kVarBuilder.build();
    }

    public static ArrayList C4(List list, List list2) {
        int iB7 = p52.bl.B7(p52.b3.B5(list2, 10));
        if (iB7 < 16) {
            iB7 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iB7);
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            j18.bc9 bc9Var = (j18.bc9) it.next();
            linkedHashMap.put(new k32.f5(bc9Var.B), bc9Var.F);
        }
        ArrayList arrayList = new ArrayList(p52.b3.B5(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            j18.bc9 bc9VarB38 = (j18.bc9) it2.next();
            if (bc9VarB38.F == null) {
                bc9VarB38 = j18.bc9.B38(bc9VarB38, (j18.d1) d54.dz.D(bc9VarB38.B, linkedHashMap), null, null, null, 4087);
            }
            arrayList.add(bc9VarB38);
        }
        ArrayList arrayListCZ = p52.b2.CZ(arrayList, list2);
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayListCZ.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListCZ.get(i);
            i++;
            if (hashSet.add(new k32.f5(((j18.bc9) obj).B))) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    public static d41 CS(j18.bj9 bj9Var, String str) {
        String str2 = bj9Var.JZ;
        if (str != null) {
            return new d37(str, str2);
        }
        if (bj9Var.K7 <= 0) {
            j18.bc8 bc8Var = bj9Var.K2;
            j18.bc4 bc4Var = bc8Var instanceof j18.bc4 ? (j18.bc4) bc8Var : null;
            if (bc4Var == null || bc4Var.H != null || bj9Var.LH) {
                return d40.CH;
            }
        }
        return new d39(str2);
    }

    public static void CW(bj5 bj5Var, e98.bn bnVar, int i) {
        if ((i & 1) != 0) {
            bnVar = null;
        }
        boolean z = (i & 2) != 0;
        bg1 bg1VarB8 = bj5Var.B8();
        bf7 bf7Var = !(bg1VarB8 instanceof bf7) ? null : (bf7) bg1VarB8;
        if (bf7Var == null) {
            return;
        }
        CZ(bj5Var, bf7Var.JZ, bf7Var.K1, bf7Var.K2, bf7Var.K3, bf7Var.K4, bnVar, bf7Var.K5, bf7Var.K7, bf7Var.K8, z, null, false, 3072);
    }

    public static boolean CZ(bj5 bj5Var, String str, List list, boolean z, List list2, String str2, e98.bn bnVar, dg3 dg3Var, c70.j0 j0Var, zp zpVar, boolean z8, String str3, boolean z10, int i) {
        boolean z11;
        String strConcat;
        boolean z12;
        p80.n nVar;
        j18.bj9 bj9VarCX;
        boolean z13;
        p90.z zVar;
        g12.z zVar2 = bj5Var.B;
        if ((i & 512) != 0) {
            z8 = true;
        }
        if ((i & 1024) != 0) {
            str3 = "";
        }
        if ((i & 2048) != 0) {
            z10 = false;
        }
        g73.b bVar = bj5Var.M;
        String string = p79.x.FG(str).toString();
        bg1 bg1VarB8 = bj5Var.B8();
        if (p70.q.H(bg1VarB8, bf8.CH) || (bg1VarB8 instanceof bf7)) {
            z11 = false;
        } else {
            if (!(bg1VarB8 instanceof bf9) && !(bg1VarB8 instanceof bf6)) {
                o80.k.X();
                return false;
            }
            z11 = true;
        }
        if ((string.length() == 0 && list.isEmpty()) || z11) {
            return false;
        }
        long jLongValue = ((Number) bj5Var.P.invoke()).longValue();
        boolean z14 = false;
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (!(((f16.bk) it.next()).F() instanceof f16.b9)) {
                    z14 = true;
                    break;
                }
            }
        }
        bg1 bg1VarB9 = bj5Var.B8();
        bf7 bf7Var = bg1VarB9 instanceof bf7 ? (bf7) bg1VarB9 : null;
        if (bf7Var == null || !p70.q.H(bf7Var.JZ, string) || !p70.q.H(bf7Var.K1, list) || !p70.q.H(bf7Var.K3, list2) || !p70.q.H(bf7Var.K5, dg3Var)) {
            bf7Var = null;
        }
        if (bf7Var == null || (strConcat = bf7Var.JX) == null) {
            strConcat = p79.x.CJ(bVar.B().D(), str3.length()).concat(str3);
        }
        if (bf7Var != null && (zVar = (p90.z) bj5Var.F1.remove(strConcat)) != null) {
            ((p90.b0) zVar).C5(c72.bw.CH);
        }
        bj5Var.DD = bnVar;
        String str4 = "local_" + bVar.B();
        df9 df9Var = bj5Var.C;
        df7 df7Var = df9Var instanceof df7 ? (df7) df9Var : null;
        String str5 = df7Var != null ? df7Var.C : null;
        dg1 dg1Var = dg3Var instanceof dg1 ? (dg1) dg3Var : null;
        String str6 = dg1Var != null ? dg1Var.B.B : null;
        String str7 = str6;
        if (str5 != null) {
            str7 = str5;
        }
        c6.k kVar = new c6.k((byte) 28);
        dg3 dg3Var2 = dg3Var;
        if ((dg3Var instanceof dg0) && (string.length() == 0 || p79.b5.C5(string, "/", false))) {
            dg3Var2 = dg2.CH;
        }
        kVar.CG = dg3Var2;
        if (bf7Var != null) {
            z12 = bf7Var.K9;
        } else {
            z12 = false;
            if (z10 && str7 == null) {
                z12 = true;
            }
        }
        Iterator it2 = bj5Var.B7().values().iterator();
        p80.n nVarD = null;
        if (it2.hasNext()) {
            nVarD = ((j18.bj9) it2.next()).K5;
            while (it2.hasNext()) {
                p80.n nVar2 = ((j18.bj9) it2.next()).K5;
                nVarD.getClass();
                if (nVarD.compareTo(nVar2) < 0) {
                    nVarD = nVar2;
                }
            }
        }
        if (str7 == null) {
            p90.cx cxVar = bj5Var.BJ;
            if (cxVar != null) {
                cxVar.J(null);
            }
            bj5Var.BH.setValue(Boolean.FALSE);
        }
        p83.l lVarB7 = bj5Var.B7();
        j18.h9 h9Var = new j18.h9(str4);
        ArrayList arrayList = new ArrayList();
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            f16.bj bjVarF = ((f16.bk) it3.next()).F();
            f16.b9 b9Var = bjVarF instanceof f16.b9 ? (f16.b9) bjVarF : null;
            j18.d09 d09Var = b9Var != null ? b9Var.B : null;
            if (d09Var != null) {
                arrayList.add(d09Var);
            }
        }
        p80.n nVarF = bj5Var.L.F();
        if (nVarD == null) {
            p80.n nVar3 = p80.n.CH;
            nVarD = p80.h.D();
        }
        p80.n nVar4 = (p80.n) p55.c.H(nVarF, nVarD);
        String str8 = str7;
        if (str7 == null) {
            str8 = str4;
        }
        bj5Var.D3(lVarB7.BB(h9Var, bj5Var.L(str4, string, arrayList, nVar4, str8, null)));
        if ((bf7Var != null ? bf7Var.K0 : null) instanceof bf3) {
            nVar = bf7Var.K6;
        } else {
            nVar = null;
            if (str7 != null && (bj9VarCX = bj5Var.CX(str7)) != null) {
                nVar = bj9VarCX.K8;
            }
        }
        bj5Var.C6(new bf9(strConcat, str4, list, str7, nVar, zpVar));
        bj5Var.DB = true;
        if (!list.isEmpty()) {
            Iterator it4 = list.iterator();
            do {
                if (!it4.hasNext()) {
                    z13 = true;
                    break;
                }
                z13 = false;
            } while (((f16.bk) it4.next()).F() instanceof f16.b9);
        } else {
            z13 = true;
            break;
        }
        bf7 bf7Var2 = new bf7(strConcat, string, z13 ? new bf3() : bf4.CH, list, z, list2, str2, (dg3) kVar.CG, nVar, j0Var, zpVar, z12, false);
        bj5Var.CD(bf7Var2);
        c72.bb bbVar = bj5Var.S;
        boolean z15 = str7 != null;
        int i24 = j17.h.C;
        p90.b9.BF(zVar2, null, 0, new bj1(bj5Var, list, bf7Var, c72.bb.K(bbVar, c72.h.CODE_CHANNEL_MESSAGE_SEND, zVar2, z15 ? "reply" : "root", str2 != null ? new c72.r(str2) : null, null, null, null, 488), (g29.j) bj5Var.T.invoke(), str4, bf7Var2, dg3Var, z14, jLongValue, list2, j0Var, z13, str5, z8, string, str7, str2, strConcat, str6, kVar, z12), 3);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01bd A[EDGE_INSN: B:101:0x01bd->B:102:0x01c1 BREAK  A[LOOP:6: B:96:0x01a3->B:208:?]] */
    /* JADX WARN: Code duplicated, block: B:66:0x0132  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v16, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Iterable, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Iterable, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r3v23, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r54v0, types: [f33.bj5, java.lang.Object] */
    public final void B(List list, boolean z, long j, boolean z8, String str, boolean z10, Set set, Set set2, Map map, Map map2) {
        Set setB8;
        boolean z11;
        p80.n nVar;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(new j18.h9(((j18.bj9) it.next()).JX));
        }
        p52.b9 b9Var = p52.b9.CF;
        LinkedHashSet linkedHashSet2 = this.C2;
        ?? arrayList = b9Var;
        if (z8) {
            Collection collectionValues = B7().values();
            arrayList = new ArrayList();
            for (Object obj : collectionValues) {
                j18.bj9 bj9Var = (j18.bj9) obj;
                if (BM(bj9Var) && !bj9Var.KG && (this.C3 || !linkedHashSet2.contains(new j18.h9(bj9Var.JX)))) {
                    arrayList.add(obj);
                }
            }
        }
        p52.b7.BH(linkedHashSet2, linkedHashSet);
        if (linkedHashSet.isEmpty()) {
            setB8 = this.CM;
        } else if (z8) {
            setB8 = p52.bs.B8(linkedHashSet, p52.bs.B6(this.CM, set));
        } else {
            setB8 = linkedHashSet;
            if (!z) {
                setB8 = p52.bs.B8(this.CM, linkedHashSet);
            }
        }
        this.CM = setB8;
        if (str == null || linkedHashSet.isEmpty() || arrayList.isEmpty()) {
            z11 = false;
        } else {
            if (!arrayList.isEmpty()) {
                Iterator it2 = arrayList.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (linkedHashSet.contains(new j18.h9(((j18.bj9) it2.next()).JX))) {
                            z11 = false;
                        }
                    }
                }
            }
            z11 = true;
        }
        byte b = 10;
        if (z11) {
            Iterator it3 = list.iterator();
            if (!it3.hasNext()) {
                o80.k.B1();
                return;
            }
            p80.n nVar2 = ((j18.bj9) it3.next()).K5;
            while (it3.hasNext()) {
                p80.n nVar3 = ((j18.bj9) it3.next()).K5;
                nVar2.getClass();
                if (nVar2.compareTo(nVar3) > 0) {
                    nVar2 = nVar3;
                }
            }
            p52.b7.BF(linkedHashSet2, new f23.b7(this, nVar2, b), false);
        }
        if (z10) {
            Iterator it4 = list.iterator();
            if (it4.hasNext()) {
                nVar = ((j18.bj9) it4.next()).K5;
                while (it4.hasNext()) {
                    p80.n nVar4 = ((j18.bj9) it4.next()).K5;
                    nVar.getClass();
                    if (nVar.compareTo(nVar4) > 0) {
                        nVar = nVar4;
                    }
                }
            } else {
                nVar = null;
            }
        } else {
            nVar = null;
        }
        HashSet hashSet = new HashSet();
        for (Object obj2 : set2) {
            String str2 = ((j18.h9) obj2).B;
            if (!linkedHashSet.contains(new j18.h9(str2))) {
                if (!z) {
                    boolean zH = false;
                    if (nVar != null) {
                        j18.bj9 bj9Var2 = (j18.bj9) e81.c9.F(B7(), str2);
                        zH = p70.q.H(bj9Var2 != null ? Boolean.valueOf(bj9Var2.K5.compareTo(nVar) > 0) : null, Boolean.TRUE);
                    }
                    if (zH) {
                    }
                }
                hashSet.add(obj2);
            }
        }
        p52.b7.BH(linkedHashSet2, hashSet);
        if (z8) {
            if (str == null) {
                this.C5 = null;
            } else {
                if (z11 || !X()) {
                    this.C5 = str;
                    break;
                }
                if (this.C5 == null) {
                    if (arrayList.isEmpty()) {
                        this.C5 = str;
                        break;
                    }
                    Iterator it5 = arrayList.iterator();
                    do {
                        if (!it5.hasNext()) {
                            this.C5 = str;
                            break;
                        }
                    } while (linkedHashSet.contains(new j18.h9(((j18.bj9) it5.next()).JX)));
                }
            }
            if (z11) {
                this.C6++;
                Map mapSingletonMap = Collections.singletonMap("rows_held", Integer.valueOf(B7().size()));
                mapSingletonMap.getClass();
                CQ("channel-timeline-window-replaced", "Timeline window replaced by a disjoint first page", mapSingletonMap);
            }
            p90.bf bfVar = this.C7;
            if (bfVar == null || this.C8 != this.C6) {
                bfVar = null;
            }
            if (bfVar == null || !bfVar.F()) {
                D2(this.C5 != null ? vp.CG : vp.CF);
            }
        }
        p83.l lVarBW = (z || z11) ? BW(B7(), new f31.kb(this, linkedHashSet, (byte) 13)) : z10 ? BW(B7(), new f16.c98(set, hashSet, this, linkedHashSet, (byte) 23)) : B7();
        String strW = W();
        ?? arrayList2 = list;
        if (strW != null) {
            arrayList2 = new ArrayList();
            for (Object obj3 : list) {
                if (!p70.q.H(((j18.bj9) obj3).JX, strW)) {
                    arrayList2.add(obj3);
                }
            }
        }
        this.W.B(bj6.F(arrayList2), j);
        ArrayList arrayList3 = new ArrayList(p52.b3.B5(arrayList2, 10));
        for (j18.bj9 bj9Var3 : arrayList2) {
            j18.bj9 bj9VarB38 = bj9Var3;
            if ((this.C instanceof df7) && bj9Var3.B57()) {
                List list2 = bj9Var3.KD;
                j18.bj9 bj9Var4 = (j18.bj9) e81.c9.F(B7(), bj9Var3.JX);
                List list3 = bj9Var4 != null ? bj9Var4.KD : null;
                if (list3 == null) {
                    list3 = b9Var;
                }
                bj9VarB38 = j18.bj9.B38(bj9Var3, null, null, 0L, null, null, false, C4(list2, list3), null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, false, false, null, null, null, null, null, null, null, null, null, null, null, -16385, -1, 4095);
            }
            p83.l lVarB7 = B7();
            String str3 = bj9VarB38.JX;
            j18.bj9 bj9Var5 = (j18.bj9) e81.c9.F(lVarB7, str3);
            if (bj9Var5 != null) {
                if (!map.containsKey(new j18.h9(str3))) {
                    bj9Var5 = null;
                }
                if (bj9Var5 != null) {
                    p80.n nVar5 = bj9Var5.KT;
                    if (!p70.q.H(nVar5, map.get(new j18.h9(str3))) && !p70.q.H(nVar5, bj9VarB38.KT)) {
                        this.BW = true;
                        bj9VarB38 = j18.bj9.B38(bj9VarB38, null, null, 0L, null, null, false, null, null, null, null, null, null, null, bj9Var5.KT, null, null, null, null, null, null, null, false, null, false, false, null, null, null, null, null, null, null, null, null, null, null, -134217729, -1, 4095);
                    }
                }
            }
            arrayList3.add(j18.bk4.J(bj9VarB38, (j18.bj9) e81.c9.D(bj9Var3.JX, map2), (j18.bj9) e81.c9.F(B7(), bj9Var3.JX)));
        }
        ArrayList arrayList4 = new ArrayList(p52.b3.B5(arrayList3, 10));
        int size = arrayList3.size();
        int i = 0;
        while (i < size) {
            Object obj4 = arrayList3.get(i);
            i++;
            j18.bj9 bj9VarK = (j18.bj9) obj4;
            j18.bj9 bj9Var6 = (j18.bj9) e81.c9.F(B7(), bj9VarK.JX);
            if (bj9Var6 != null) {
                bj9VarK = j18.bk4.K(bj9VarK, bj9Var6);
            }
            arrayList4.add(bj9VarK);
        }
        CJ(arrayList4);
        this.BR.C(arrayList4);
        p83.l lVarB8 = B7();
        D3(C5(lVarBW, arrayList4));
        p78.l lVarBR = p78.t.BR(new p52.b0(arrayList4, (byte) 1), new f31.kb(this, lVarB8, (byte) 14));
        f16.db4 db4Var = this.BS;
        f15.fc fcVar = (f15.fc) db4Var.CG;
        if (fcVar != null) {
            p78.k kVar = new p78.k(lVarBR);
            do {
                if (!kVar.hasNext()) {
                    fcVar = null;
                    break;
                }
            } while (!f16.db4.S(fcVar, (j18.bj9) kVar.next()));
            if (fcVar != null) {
                db4Var.B7(fcVar);
            }
        }
        H(arrayList4);
        CV();
    }

    public final boolean B0() {
        return !B2().isEmpty();
    }

    public final boolean B1() {
        ck5 ck5Var = this.DR;
        return !ck5Var.F().B.isEmpty() || ck5Var.F().F.values().contains(ck8.CH) || ck5Var.F().G.values().contains(cj7.CG) || ck5Var.F().H.values().contains(ck6.CF);
    }

    public final Set B2() {
        return (Set) this.DF.getValue();
    }

    public final d72 B3() {
        return (d72) this.B9.getValue();
    }

    public final List B4() {
        return (List) this.B5.getValue();
    }

    public final String B5() {
        df9 df9Var = this.C;
        df7 df7Var = df9Var instanceof df7 ? (df7) df9Var : null;
        if (df7Var != null) {
            return df7Var.C;
        }
        return null;
    }

    public final List B6() {
        return (List) this.D6.getValue();
    }

    public final p83.l B7() {
        return (p83.l) this.BQ.getValue();
    }

    public final bg1 B8() {
        return (bg1) this.D9.getValue();
    }

    public final Set B9() {
        return (Set) this.DL.getValue();
    }

    public final Map BB() {
        return (Map) this.BK.getValue();
    }

    public final int BC() {
        df9 df9Var = this.C;
        df7 df7Var = df9Var instanceof df7 ? (df7) df9Var : null;
        if (df7Var != null) {
            return this.DM.B(df7Var.C);
        }
        return 0;
    }

    public final Set BD() {
        return (Set) this.BF.getValue();
    }

    public final boolean BF(String str) {
        List listB4 = B4();
        if (listB4 != null && listB4.isEmpty()) {
            return false;
        }
        Iterator it = listB4.iterator();
        while (it.hasNext()) {
            if (p70.q.H(((j18.bj9) it.next()).JX, str)) {
                return true;
            }
        }
        return false;
    }

    public final j18.bj9 BG(String str) {
        j18.bj9 bj9VarD0 = D0(str);
        bg3 bg3Var = (bg3) S().get(new ds2(str));
        j18.bj9 bj9Var = bg3Var != null ? bg3Var.B : null;
        d30 d30Var = this.W;
        if (bj9Var == null) {
            j18.bj9 bj9VarCX = CX(str);
            if (bj9VarCX != null) {
                return d30Var.C(bj9VarCX);
            }
        } else if (bj9VarD0 == null) {
            return d30Var.C(bj9Var);
        }
        return bj9VarD0;
    }

    public final void BH() {
        p90.cx cxVar = this.BJ;
        byte b = 0;
        if (cxVar != null) {
            cxVar.J(null);
        }
        this.BH.setValue(Boolean.TRUE);
        this.BJ = p90.b9.BF(this.B, null, 0, new bh7(this, b), 3);
    }

    public final void BJ(String str, List list, j18.cm7 cm7Var, String str2) {
        if (e81.c9.F(B7(), cm7Var.B) != null) {
            return;
        }
        p83.l lVarB7 = B7();
        String str3 = cm7Var.B;
        j18.h9 h9Var = new j18.h9(str3);
        ArrayList arrayList = new ArrayList(p52.b3.B5(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            j18.k1 k1Var = (j18.k1) it.next();
            p51.p pVar = j18.bk4.B;
            String str4 = k1Var.B;
            String str5 = k1Var.C;
            String str6 = k1Var.D;
            arrayList.add(new j18.d09(str4, str5, str6 != null && p79.b5.C5(str6, "image/", false), k1Var.F, k1Var.G, null, null, false, null, null, 4064));
        }
        D3(lVarB7.BB(h9Var, L(str3, str, arrayList, cm7Var.D, cm7Var.C, str2)));
    }

    public final boolean BK() {
        return ((p90.z) this.BT.getValue()) != null;
    }

    public final boolean BL() {
        d72 d72Var;
        d27.d dVar;
        d64 d64Var = (d64) this.B7.getValue();
        d61 d61Var = d64Var instanceof d61 ? (d61) d64Var : null;
        if (d61Var == null || (d72Var = d61Var.B) == null || (dVar = d72Var.B) == null) {
            return false;
        }
        return this.C instanceof df7 ? f07.l.B4(dVar) : d27.n.T(dVar, "channel");
    }

    public final boolean BM(j18.bj9 bj9Var) {
        df9 df9Var = this.C;
        if (df9Var != null) {
            return df9Var instanceof df8 ? bj9Var.K0 : p70.q.H(bj9Var.JZ, ((df7) df9Var).C);
        }
        o80.k.X();
        return false;
    }

    public final boolean BN() {
        return ((Boolean) this.CS.getValue()).booleanValue() && ((List) this.D3.getValue()).isEmpty();
    }

    public final boolean BP(j18.bj9 bj9Var) {
        Set set = (Set) this.DQ.getValue();
        if ((set instanceof Collection) && set.isEmpty()) {
            return false;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (BQ(bj9Var, ((ds2) it.next()).B)) {
                return true;
            }
        }
        return false;
    }

    public final boolean BR(j18.bj9 bj9Var, String str) {
        return p70.q.H(bj9Var.KJ, str) && f07.t.C3(bj9Var, this.B4);
    }

    public final boolean BT() {
        return ((Boolean) this.BP.getValue()).booleanValue();
    }

    public final boolean BV(String str) {
        if (!d37.b5.B5(str, BD())) {
            return false;
        }
        bg2 bg2Var = (bg2) e8.l.N(str, R());
        return (bg2Var != null ? bg2Var.G : null) == null;
    }

    public final boolean BX(String str) {
        return ((Set) this.DQ.getValue()).contains(new ds2(str));
    }

    public final void BZ(j18.bj9 bj9Var) {
        CJ(p52.v.S(bj9Var));
        boolean zBM = BM(bj9Var);
        String str = bj9Var.JX;
        if (!zBM || B7().containsKey(new j18.h9(str))) {
            return;
        }
        this.C2.add(new j18.h9(str));
        D3(C5(B7(), p52.v.S(bj9Var)));
    }

    public final Object C(p69.g gVar, bg9 bg9Var) {
        p90.b0 b0Var;
        Object objB = bg9Var.CG;
        p51.j.F(objB);
        if (!bg9Var.CJ) {
            bg9Var.CJ = true;
            objB = this.G.B(gVar, bg9Var);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        if ((((d27.g) objB) instanceof d27.f) && (b0Var = this.CL) != null && b0Var.F()) {
            CL();
        }
        return objB;
    }

    public final void C0(String str, List list, List list2, boolean z) {
        Object next;
        String str2;
        String str3;
        ArrayList arrayList = new ArrayList();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            j18.b05 b05Var = (j18.b05) it.next();
            Iterator it2 = list.iterator();
            do {
                next = null;
                if (!it2.hasNext()) {
                    break;
                }
                next = it2.next();
                j18.b05 b05Var2 = (j18.b05) next;
                p51.p pVar = j18.bk4.B;
                str2 = b05Var2.F;
                if (str2 == null) {
                    str2 = b05Var2.B;
                }
                str3 = b05Var.F;
                if (str3 == null) {
                    str3 = b05Var.B;
                }
            } while (!p70.q.H(str2, str3));
            j18.b05 b05Var3 = (j18.b05) next;
            p51.p pVar2 = j18.bk4.B;
            String str4 = b05Var.F;
            if (str4 == null) {
                str4 = b05Var.B;
            }
            if ((b05Var3 != null && b05Var.C <= b05Var3.C) || (z && B2().contains(new bf2(str, str4)))) {
                str4 = null;
            }
            if (str4 != null) {
                arrayList.add(str4);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        this.DH++;
        h9.cj cjVar = this.DG;
        Map map = (Map) e81.c9.D(str, (Map) cjVar.getValue());
        if (map == null) {
            map = p52.bb.CF;
        }
        int iB7 = p52.bl.B7(p52.b3.B5(arrayList, 10));
        if (iB7 < 16) {
            iB7 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iB7);
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            linkedHashMap.put(obj, Integer.valueOf(this.DH));
        }
        cjVar.setValue(p52.bk.BQ(p52.b2.DK(p52.bk.BP(p52.bk.BL(p52.bk.BF((Map) cjVar.getValue(), new j18.h9(str)), new p51.k(new j18.h9(str), p52.bk.BJ(map, linkedHashMap)))), 16)));
    }

    public final void C1(p80.n nVar, String str) {
        j18.bj9 bj9VarCC = CC(str);
        if (bj9VarCC != null && !p70.q.H(bj9VarCC.KT, nVar)) {
            CB(j18.bj9.B38(bj9VarCC, null, null, 0L, null, null, false, null, null, null, null, null, null, null, nVar, null, null, null, null, null, null, null, false, null, false, false, null, null, null, null, null, null, null, null, null, null, null, -134217729, -1, 4095));
        }
        j18.bj9 bj9VarCX = CX(str);
        if (bj9VarCX == null || p70.q.H(bj9VarCX.KT, nVar)) {
            return;
        }
        D3(B7().BB(new j18.h9(bj9VarCX.JX), j18.bj9.B38(bj9VarCX, null, null, 0L, null, null, false, null, null, null, null, null, null, null, nVar, null, null, null, null, null, null, null, false, null, false, false, null, null, null, null, null, null, null, null, null, null, null, -134217729, -1, 4095)));
        if (BK()) {
            this.BW = true;
        }
    }

    public final void C2(j18.bj9 bj9Var) {
        j18.bj9 bj9VarD0;
        j18.bj9 bj9Var2;
        if (BP(bj9Var)) {
            return;
        }
        this.W.B(bj6.F(p52.v.S(bj9Var)), ((Number) this.P.invoke()).longValue());
        Map mapS = S();
        String str = bj9Var.JZ;
        String str2 = bj9Var.JX;
        bg3 bg3Var = (bg3) mapS.get(new ds2(str));
        if (bg3Var != null && (bj9Var2 = bg3Var.B) != null) {
            if (!p70.q.H(bj9Var2.JX, str2)) {
                bj9Var2 = null;
            }
            if (bj9Var2 != null) {
                CB(j18.bk4.W(bj9Var, bj9Var2));
            }
        }
        boolean z = this.C instanceof df8;
        if (z && !S().containsKey(new ds2(str)) && !B7().containsKey(new j18.h9(str2)) && (bj9VarD0 = D0(str)) != null) {
            if (!p70.q.H(bj9VarD0.JX, str2)) {
                bj9VarD0 = null;
            }
            if (bj9VarD0 != null) {
                CB(j18.bk4.W(bj9Var, bj9VarD0));
            }
        }
        j18.bj9 bj9Var3 = (j18.bj9) e81.c9.F(B7(), str2);
        if (bj9Var3 == null && z && bj9Var.B57() && p70.q.H(bj9Var.KR, Boolean.TRUE) && (!bj9Var.KD.isEmpty() || bj9Var.B54() != ds3.CN)) {
            this.X.K(str);
        }
        if (bj9Var3 == null && BK() && bj9Var.LJ) {
            this.BW = true;
        }
        if (bj9Var3 != null) {
            j18.bj9 bj9VarW = j18.bk4.W(bj9Var, bj9Var3);
            String str3 = bj9VarW.JX;
            if (bj9VarW.equals(bj9Var3)) {
                return;
            }
            if (bj9Var3.KG) {
                this.C2.add(new j18.h9(str3));
            }
            D3(B7().BB(new j18.h9(str3), bj9VarW));
        }
    }

    public final Object C3(int i, int i24, String str, p58.f fVar) {
        p90.bf bfVar = this.C7;
        if (bfVar == null || this.C8 != this.C6) {
            bfVar = null;
        }
        if (bfVar != null) {
            return bfVar.V(fVar);
        }
        if (!(this.C instanceof df8)) {
            D2(vp.CF);
            return Boolean.FALSE;
        }
        String str2 = this.C5;
        if (str2 == null) {
            return Boolean.FALSE;
        }
        int i39 = this.C6;
        p90.bf bfVarM = p90.b9.M(this.B, null, 0, new bh8(i39, this, str2, i, str, i24), 3);
        this.C7 = bfVarM;
        this.C8 = i39;
        bfVarM.BM(new f31.kb(this, bfVarM, (byte) 15));
        return bfVarM.V(fVar);
    }

    public final p83.l C5(p83.l lVar, List list) {
        int iB7 = p52.bl.B7(p52.b3.B5(list, 10));
        if (iB7 < 16) {
            iB7 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iB7);
        for (Object obj : list) {
            linkedHashMap.put(new j18.h9(((j18.bj9) obj).JX), obj);
        }
        p83.l lVarB7 = lVar.B7(linkedHashMap);
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                j18.bj9 bj9Var = (j18.bj9) it.next();
                if (!bj9Var.KD.isEmpty() || (bj9Var.K2 instanceof j18.bc6)) {
                    HashMap map = new HashMap();
                    for (j18.bj9 bj9Var2 : (p83.c) lVarB7.values()) {
                        j18.bc8 bc8Var = bj9Var2.K2;
                        j18.bc6 bc6Var = bc8Var instanceof j18.bc6 ? (j18.bc6) bc8Var : null;
                        if (bc6Var != null) {
                            p51.k kVar = new p51.k(new ds2(bj9Var2.JZ), new k32.f5(bc6Var.B));
                            j18.bj9 bj9Var3 = (j18.bj9) map.get(kVar);
                            if (bj9Var3 == null || bj9Var3.K5.compareTo(bj9Var2.K5) < 0) {
                                map.put(kVar, bj9Var2);
                            }
                        }
                    }
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    for (Map.Entry entry : map.entrySet()) {
                        j18.bc8 bc8Var2 = ((j18.bj9) entry.getValue()).K2;
                        bc8Var2.getClass();
                        if (((j18.bc6) bc8Var2).G) {
                            linkedHashMap2.put(entry.getKey(), entry.getValue());
                        }
                    }
                    Set setKeySet = linkedHashMap2.keySet();
                    if (!setKeySet.isEmpty()) {
                        Collection collectionValues = lVarB7.values();
                        ArrayList arrayList = new ArrayList();
                        for (Object obj2 : collectionValues) {
                            if (((j18.bj9) obj2).B57()) {
                                arrayList.add(obj2);
                            }
                        }
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj3 = arrayList.get(i);
                            i++;
                            j18.bj9 bj9Var4 = (j18.bj9) obj3;
                            List list2 = bj9Var4.KD;
                            ArrayList arrayList2 = new ArrayList();
                            for (Object obj4 : list2) {
                                if (!setKeySet.contains(new p51.k(new ds2(bj9Var4.JZ), new k32.f5(j77.z.C0(((j18.bc9) obj4).B))))) {
                                    arrayList2.add(obj4);
                                }
                            }
                            if (arrayList2.size() != bj9Var4.KD.size()) {
                                lVarB7 = lVarB7.BB(new j18.h9(bj9Var4.JX), j18.bj9.B38(bj9Var4, null, null, 0L, null, null, false, arrayList2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, false, false, null, null, null, null, null, null, null, null, null, null, null, -16385, -1, 4095));
                            }
                        }
                        break;
                    }
                    break;
                }
            }
        }
        bg1 bg1VarB8 = B8();
        bf9 bf9Var = !(bg1VarB8 instanceof bf9) ? null : (bf9) bg1VarB8;
        if (bf9Var == null || list.isEmpty()) {
            return lVarB7;
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            if (BR((j18.bj9) it2.next(), bf9Var.B)) {
                return lVarB7.B5(new j18.h9(bf9Var.C));
            }
        }
        return lVarB7;
    }

    public final void C6(bg1 bg1Var) {
        this.D9.setValue(bg1Var);
        if (bg1Var.equals(bf8.CH) || (bg1Var instanceof bf6)) {
            f34.sf sfVar = this.K;
            p90.b9.BF(sfVar.G, sfVar.P, 0, new f34.s7(sfVar, this.DC, (byte) 2), 2);
        }
    }

    public final Serializable C7(String str, bg9 bg9Var) {
        j18.bk0 bk0Var;
        Object objDJ = bg9Var.CG;
        p51.j.F(objDJ);
        if (!bg9Var.CJ) {
            String strB21 = this.C.B21();
            Integer num = new Integer(200);
            bg9Var.CJ = true;
            objDJ = j10.b6.DJ(this.D, strB21, str, num, null, false, true, bg9Var, 56);
            p59.b bVar = p59.b.CF;
            if (objDJ == bVar) {
                return bVar;
            }
        }
        d27.g gVar = (d27.g) objDJ;
        d27.f fVar = gVar instanceof d27.f ? (d27.f) gVar : null;
        List list = null;
        if (fVar != null && (bk0Var = (j18.bk0) fVar.CG) != null) {
            list = bk0Var.B;
        }
        if (list == null) {
            list = p52.b9.CF;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!((j18.bj9) obj).B57()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final j18.bj9 C8(j18.bj9 bj9Var, long j) {
        bg3 bg3Var = (bg3) S().get(new ds2(bj9Var.JZ));
        j18.bj9 bj9Var2 = null;
        if (bg3Var != null) {
            Long l = bg3Var.C;
            if ((l != null ? l.longValue() : Long.MIN_VALUE) <= j) {
                bg3Var = null;
            }
            if (bg3Var != null) {
                bj9Var2 = bg3Var.B;
            }
        }
        if (bj9Var2 != null) {
            String str = bj9Var2.KX;
            p80.n nVar = bj9Var2.KT;
            ds0 ds0Var = bj9Var2.MB;
            if (ds0Var == null) {
                ds0Var = bj9Var.MB;
            }
            bj9Var = j18.bj9.B38(bj9Var, null, null, 0L, null, null, false, C4(bj9Var2.KD, bj9Var.KD), null, null, null, null, null, null, nVar, null, null, str, null, null, null, null, false, null, false, false, null, null, null, null, null, null, null, null, null, ds0Var, null, -1207975937, -1, 3583);
        }
        return this.W.C(bj9Var);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002b  */
    /* JADX WARN: Code duplicated, block: B:14:0x002e  */
    /* JADX WARN: Code duplicated, block: B:19:0x0048  */
    /* JADX WARN: Code duplicated, block: B:29:0x0039 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x0039 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:? A[PHI: r6
      PHI (r6v1 java.lang.String) = (r6v0 java.lang.String), (r6v4 java.lang.String) binds: [B:3:0x0008, B:5:0x000e] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0021  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0055, code lost:
    
        if (r3 == r4) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object C9(java.lang.String r6, e90.bg r7) {
        /*
            r5 = this;
            java.lang.Object r3 = r7.CG
            p51.j.F(r3)
            byte r0 = r7.CH
            r2 = 1
            if (r0 == 0) goto L10
            java.lang.Object r6 = r7.CJ
            java.lang.String r6 = (java.lang.String) r6
            if (r0 != r2) goto L58
        L10:
            p83.l r0 = r5.B7()
            j18.h9 r1 = new j18.h9
            r1.<init>(r6)
            boolean r0 = r0.containsKey(r1)
            p59.b r4 = p59.b.CF
            if (r0 != 0) goto L39
            p90.bf r3 = r5.C7
            if (r3 == 0) goto L2b
            int r0 = r5.C8
            int r1 = r5.C6
            if (r0 == r1) goto L2c
        L2b:
            r3 = 0
        L2c:
            if (r3 == 0) goto L39
            r7.CJ = r6
            r7.CH = r2
            java.lang.Object r0 = r3.V(r7)
            if (r0 != r4) goto L10
            goto L57
        L39:
            p83.l r0 = r5.B7()
            j18.h9 r1 = new j18.h9
            r1.<init>(r6)
            boolean r0 = r0.containsKey(r1)
            if (r0 != 0) goto L70
            r7.CJ = r6
            r0 = 2
            r7.CH = r0
            r0 = 10
            r1 = 200(0xc8, float:2.8E-43)
            java.lang.Object r3 = r5.C3(r0, r1, r6, r7)
            if (r3 != r4) goto L58
        L57:
            return r4
        L58:
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r0 = r3.booleanValue()
            if (r0 == 0) goto L6f
            p83.l r5 = r5.B7()
            j18.h9 r0 = new j18.h9
            r0.<init>(r6)
            boolean r0 = r5.containsKey(r0)
            if (r0 != 0) goto L70
        L6f:
            r2 = 0
        L70:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: f33.bj5.C9(java.lang.String, e90.bg):java.lang.Object");
    }

    public final void CB(j18.bj9 bj9Var) {
        this.D2.setValue(p52.bk.BL(S(), new p51.k(new ds2(bj9Var.JZ), new bg3(bj9Var, (Long) this.P.invoke()))));
    }

    public final j18.bj9 CC(String str) {
        bg3 bg3Var = (bg3) S().get(new ds2(str));
        j18.bj9 bj9Var = bg3Var != null ? bg3Var.B : null;
        j18.bj9 bj9VarD0 = D0(str);
        if (bj9VarD0 == null) {
            return bj9Var;
        }
        if (!(this.C instanceof df8)) {
            bj9VarD0 = null;
        }
        if (bj9VarD0 == null) {
            return bj9Var;
        }
        List list = bj9VarD0.KD;
        List list2 = bj9Var != null ? bj9Var.KD : null;
        if (list2 == null) {
            list2 = p52.b9.CF;
        }
        return j18.bj9.B38(bj9VarD0, null, null, 0L, null, null, false, C4(list, list2), null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, false, false, null, null, null, null, null, null, null, null, null, null, null, -16385, -1, 4095);
    }

    public final void CD(bf7 bf7Var) {
        p51.k kVar;
        String str;
        f34.tn tnVar;
        sb sbVar;
        d90 d90Var;
        dg3 dg3Var = bf7Var.K5;
        if (p70.q.H(dg3Var, dg2.CH)) {
            kVar = new p51.k("new_root", null);
        } else if (dg3Var instanceof dg1) {
            kVar = new p51.k("in_thread", ((dg1) dg3Var).B.B);
        } else {
            if (!(dg3Var instanceof dg0)) {
                o80.k.X();
                return;
            }
            kVar = new p51.k("beside", ((dg0) dg3Var).B);
        }
        String str2 = (String) kVar.CF;
        String str3 = (String) kVar.CG;
        dg1 dg1Var = dg3Var instanceof dg1 ? (dg1) dg3Var : null;
        d50 d50Var = null;
        if (dg1Var != null && (d90Var = dg1Var.B) != null) {
            d50Var = d90Var.C;
        }
        String str4 = bf7Var.JX;
        String str5 = bf7Var.JZ;
        boolean z = bf7Var.K2;
        zp zpVar = bf7Var.K8;
        f34.tm tmVar = new f34.tm(zpVar.B, zpVar.C, zpVar.D, zpVar.F);
        List list = bf7Var.K3;
        dg0 dg0Var = dg3Var instanceof dg0 ? (dg0) dg3Var : null;
        String str6 = dg0Var != null ? dg0Var.C : null;
        if (p70.q.H(d50Var, d49.CH)) {
            str = "viewer";
        } else if (p70.q.H(d50Var, d47.CH)) {
            str = "claude";
        } else if (d50Var instanceof d48) {
            str = "member";
        } else {
            str = null;
            if (d50Var != null) {
                o80.k.X();
                return;
            }
        }
        d48 d48Var = d50Var instanceof d48 ? (d48) d50Var : null;
        String str7 = null;
        if (d48Var != null && (sbVar = d48Var.B) != null) {
            str7 = sbVar.JX;
        }
        List<f16.bk> list2 = bf7Var.K1;
        ArrayList arrayList = new ArrayList(p52.b3.B5(list2, 10));
        for (f16.bk bkVar : list2) {
            f16.bl blVarCK = f16.cm.CK(bkVar);
            if (blVarCK != null) {
                tnVar = new f34.tn(bkVar.C(), bkVar.G(), blVarCK.B, blVarCK.C, blVarCK.F, bkVar.Q, null, 64);
            } else {
                String strC = bkVar.C();
                boolean zG = bkVar.G();
                String str8 = bkVar.Q;
                f16.bj bjVarF = bkVar.F();
                f16.bf bfVar = bjVarF instanceof f16.bf ? (f16.bf) bjVarF : null;
                tnVar = new f34.tn(strC, zG, null, null, null, str8, bfVar != null ? Long.valueOf(bfVar.B) : null, 28);
            }
            arrayList.add(tnVar);
        }
        String str9 = bf7Var.K0 instanceof bf4 ? "upload" : "post";
        p80.n nVar = bf7Var.K6;
        f34.tf tfVar = new f34.tf(str4, str5, z, tmVar, list, str2, str3, str6, str, str7, arrayList, str9, nVar != null ? nVar.toString() : null, bf7Var.K4, bf7Var.K7.name(), bf7Var.K9);
        f34.sf sfVar = this.K;
        p90.b9.BF(sfVar.G, sfVar.P, 0, new f34.cr((Object) sfVar, (Object) this.DC, (Object) tfVar, (byte) 12), 2);
    }

    public final void CF() {
        if (X() || BK()) {
            return;
        }
        this.CG = false;
        this.CK = false;
        this.B9.setValue(null);
        this.BX.setValue(null);
        byte b = 1;
        if (((Boolean) this.R.invoke()).booleanValue()) {
            this.C0++;
            this.BZ = true;
        }
        this.CH = true;
        p90.b9.BF(this.B, null, 4, new bh7(this, b), 1);
    }

    public final Object CG(String str, bg9 bg9Var) {
        Object next;
        Object objDJ = bg9Var.CG;
        p51.j.F(objDJ);
        if (!bg9Var.CJ) {
            String strB21 = this.C.B21();
            Integer num = new Integer(1);
            bg9Var.CJ = true;
            objDJ = j10.b6.DJ(this.D, strB21, str, num, null, false, false, bg9Var, 120);
            p59.b bVar = p59.b.CF;
            if (objDJ == bVar) {
                return bVar;
            }
        }
        d27.g gVar = (d27.g) objDJ;
        if (gVar == null) {
            o80.k.X();
            return null;
        }
        if (!(gVar instanceof d27.f)) {
            return new d38((d27.d) gVar);
        }
        Iterator it = ((j18.bk0) ((d27.f) gVar).CG).B.iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            }
            next = it.next();
        } while (!((j18.bj9) next).B57());
        j18.bj9 bj9Var = (j18.bj9) next;
        if (bj9Var == null) {
            return d40.CH;
        }
        String strB42 = bj9Var.B42();
        if (strB42 == null) {
            j18.bj9 bj9VarBG = BG(bj9Var.JZ);
            strB42 = null;
            if (bj9VarBG != null) {
                strB42 = bj9VarBG.B42();
            }
        }
        return CS(bj9Var, strB42);
    }

    public final void CH() {
        j18.b76 b76VarP;
        l7 l7Var = this.DZ;
        if (l7Var != null) {
            String str = l7Var.D;
            j18.bj9 bj9Var = (j18.bj9) e81.c9.D(str, T());
            if (bj9Var == null || (b76VarP = d59.P(bj9Var)) == null || b76VarP.B42()) {
                j18.bj9 bj9Var2 = (j18.bj9) e81.c9.F(B7(), str);
                j18.bc8 bc8Var = bj9Var2 != null ? bj9Var2.K2 : null;
                j18.b99 b99Var = bc8Var instanceof j18.b99 ? (j18.b99) bc8Var : null;
                if ((b99Var != null ? b99Var.B : null) instanceof j18.b77) {
                    p90.cx cxVar = this.F0;
                    if (cxVar == null || !cxVar.F()) {
                        this.F0 = p90.b9.BF(this.B, null, 0, new f31.b4((Object) this, (Object) l7Var, (byte) 19), 3);
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0046  */
    public final void CJ(Iterable iterable) {
        boolean z;
        j18.bd5 bd5Var;
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            j18.bj9 bj9Var = (j18.bj9) it.next();
            j18.b76 b76VarP = d59.P(bj9Var);
            if (b76VarP != null) {
                j18.bj9 bj9Var2 = (j18.bj9) e81.c9.D(b76VarP.C, T());
                String str = bj9Var2 != null ? bj9Var2.JX : null;
                if ((str != null ? str.equals(bj9Var.JX) : false) && (bd5Var = b76VarP.H) != null) {
                    j18.b76 b76VarP2 = d59.P(bj9Var2);
                    z = bd5Var.equals(b76VarP2 != null ? b76VarP2.H : null) ? false : true;
                }
                if (bj9Var2 == null || z || p55.c.F(bj9Var2, bj9Var, F3.CF) > 0) {
                    this.DX.setValue(p52.bk.BL(T(), new p51.k(new j18.h9(b76VarP.C), bj9Var)));
                }
            }
        }
    }

    public final void CK(String str, p69.g gVar, p69.g gVar2) {
        if (T().containsKey(new j18.h9(str)) || e81.c9.H(str, V())) {
            return;
        }
        this.DW.setValue(p52.bs.B9(V(), new j18.h9(str)));
        p90.b9.BF(this.B, null, 0, new d38.c(this, gVar, str, gVar2, (byte) 21), 3);
    }

    public final void CL() {
        p90.b9.BF(this.B, null, 0, new bh7(this, (byte) 2), 3);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0052 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x0057 A[Catch: all -> 0x0014, TryCatch #0 {all -> 0x0014, blocks: (B:5:0x0010, B:22:0x0053, B:18:0x003f, B:24:0x0057, B:27:0x005f), top: B:38:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x005e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0073  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0050 -> B:22:0x0053). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:24:0x0057
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object CM(f33.dc r9) {
        /*
            r8 = this;
            java.lang.Object r6 = r9.CG
            boolean r0 = r9.CH
            h9.cj r4 = r8.BT
            p51.b2 r5 = p51.b2.B
            r2 = 1
            r7 = 0
            if (r0 == 0) goto L16
            java.lang.Object r3 = r9.CJ
            p90.z r3 = (p90.z) r3
            p51.j.F(r6)     // Catch: java.lang.Throwable -> L14
            goto L53
        L14:
            r0 = move-exception
            goto L7b
        L16:
            p51.j.F(r6)
            boolean r0 = r8.BK()
            if (r0 != 0) goto L84
            f33.bg1 r0 = r8.B8()
            r0.getClass()
            boolean r1 = r0 instanceof f33.bf9
            if (r1 == 0) goto L32
            f33.bf9 r0 = (f33.bf9) r0
            boolean r0 = r0.B38()
            if (r0 != 0) goto L84
        L32:
            java.lang.String r0 = r8.W()
            if (r0 != 0) goto L84
            p90.b0 r3 = p90.b9.C()
            r4.setValue(r3)
        L3f:
            r8.BW = r7     // Catch: java.lang.Throwable -> L14
            r9.CJ = r3     // Catch: java.lang.Throwable -> L14
            r9.CH = r2     // Catch: java.lang.Throwable -> L14
            f33.bh5 r0 = new f33.bh5     // Catch: java.lang.Throwable -> L14
            r0.<init>(r8, r9)     // Catch: java.lang.Throwable -> L14
            java.lang.Object r0 = r8.N(r0)     // Catch: java.lang.Throwable -> L14
            p59.b r1 = p59.b.CF
            if (r0 != r1) goto L53
            return r1
        L53:
            boolean r0 = r8.BW     // Catch: java.lang.Throwable -> L14
            if (r0 != 0) goto L3f
            f33.d72 r0 = r8.B3()     // Catch: java.lang.Throwable -> L14
            r1 = 1
            if (r0 == 0) goto L5f
            r1 = 0
        L5f:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)     // Catch: java.lang.Throwable -> L14
            r4.setValue(r7)
            p90.b0 r3 = (p90.b0) r3
            r3.C5(r0)
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L7a
            p90.b0 r8 = r8.CL
            if (r8 == 0) goto L7a
            r8.C5(r5)
        L7a:
            return r5
        L7b:
            r4.setValue(r7)
            p90.b0 r3 = (p90.b0) r3
            r3.C5(r7)
            throw r0
        L84:
            r8.BW = r2
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: f33.bj5.CM(f33.dc):java.lang.Object");
    }

    public final Object CN(p58.f fVar) {
        return CM(new dc(this, fVar, (byte) 21));
    }

    public final void CP() {
        df9 df9Var = this.C;
        df7 df7Var = df9Var instanceof df7 ? (df7) df9Var : null;
        if (df7Var != null) {
            p90.b9.BF(this.B, null, 0, new b04((Object) this, (Object) df7Var.C, (byte) 6), 3);
        }
    }

    public final void CQ(String str, String str2, Map map) {
        if (this.CP.add(str)) {
            g59.b1.M(g59.b1.B, new SilentException(str2), null, g59.z.CF, map, p52.v.S(str), 18);
        }
    }

    public final Object CR(String str, p58.f fVar) {
        j18.bj9 bj9VarCX = CX(str);
        if (bj9VarCX != null && !bj9VarCX.B57() && BM(bj9VarCX)) {
            return d40.CH;
        }
        if (bj9VarCX != null && bj9VarCX.B57()) {
            if (e81.c9.H(bj9VarCX.JX, this.CM) && !bj9VarCX.KG) {
                return CS(bj9VarCX, bj9VarCX.B42());
            }
        }
        return CG(str, new bg9(this, fVar, (byte) 3));
    }

    public final void CT(String str) {
        if (CX(str) != null) {
            this.BW = true;
        } else if (D0(str) == null) {
            D7();
        } else {
            p90.b9.BF(this.B, null, 0, new bh7(this, (byte) 4), 3);
        }
    }

    public final void CV() {
        bg1 bg1VarB8 = B8();
        bf7 bf7Var = bg1VarB8 instanceof bf7 ? (bf7) bg1VarB8 : null;
        if (bf7Var == null || !(bf7Var.K0 instanceof bf3)) {
            return;
        }
        dg3 dg3Var = bf7Var.K5;
        dg1 dg1Var = dg3Var instanceof dg1 ? (dg1) dg3Var : null;
        if (dg1Var != null) {
            String str = dg1Var.B.B;
            if (this.C instanceof df8) {
                p90.b9.BF(this.B, null, 0, new f31.b4(this, str), 3);
            }
        }
    }

    public final j18.bj9 CX(String str) {
        return (j18.bj9) e81.c9.F(B7(), str);
    }

    public final Object D(p69.g gVar, g51.f fVar) {
        return C(gVar, new bg9(this, fVar, (byte) 0));
    }

    public final j18.bj9 D0(String str) {
        j18.bj9 bj9VarC8;
        Object next;
        List listF = this.X.F();
        if (listF == null) {
            listF = p52.b9.CF;
        }
        Iterator it = listF.iterator();
        do {
            bj9VarC8 = null;
            if (!it.hasNext()) {
                break;
            }
            d5 d5Var = (d5) it.next();
            Iterator it2 = d5Var.C.C().iterator();
            do {
                next = null;
                if (!it2.hasNext()) {
                    break;
                }
                next = it2.next();
            } while (!p70.q.H(((j18.bj9) next).JZ, str));
            j18.bj9 bj9Var = (j18.bj9) next;
            if (bj9Var != null) {
                bj9VarC8 = C8(bj9Var, d5Var.C.H.N());
            }
        } while (bj9VarC8 == null);
        return bj9VarC8;
    }

    public final void D1(String str) {
        this.DK.setValue(str != null ? new j18.h9(str) : null);
    }

    public final void D2(vp vpVar) {
        this.C4.setValue(vpVar);
    }

    public final void D3(p83.l lVar) {
        this.BQ.setValue(lVar);
    }

    public final void D4(LinkedHashSet linkedHashSet) {
        this.DL.setValue(linkedHashSet);
    }

    public final j18.bj9 D5(String str) {
        j18.bj9 bj9VarCX = CX(str);
        if (bj9VarCX != null) {
            return bj9VarCX;
        }
        j18.bj9 bj9VarBG = BG(str);
        if (this.C instanceof df8) {
            return bj9VarBG;
        }
        return null;
    }

    public final void D6() {
        if (this.CF != null) {
            this.CG = true;
            this.C0++;
            this.BZ = false;
            this.BX.setValue(null);
        }
        dl8 dl8Var = this.DM;
        dl8Var.F = false;
        dl8Var.H++;
        p52.bc_ bc_Var = p52.bc_.CF;
        dl8Var.K = bc_Var;
        p90.cx cxVar = this.CF;
        if (cxVar != null) {
            cxVar.J(null);
        }
        this.CF = null;
        f16.db4 db4Var = this.BS;
        db4Var.CG = null;
        ((h9.cj) db4Var.CH).setValue(null);
        this.BR.D();
        h9.cj cjVar = this.C9;
        p52.bb bbVar = p52.bb.CF;
        cjVar.setValue(bbVar);
        this.BG.setValue(bc_Var);
        this.BF.setValue(bc_Var);
        this.BK.setValue(bbVar);
        Boolean bool = Boolean.FALSE;
        this.BP.setValue(bool);
        this.DP.setValue(bool);
    }

    public final void D7() {
        if (this.C instanceof df8) {
            p90.cx cxVar = this.CW;
            if (cxVar == null || !cxVar.F()) {
                if (this.CT) {
                    this.CV = true;
                } else {
                    this.CW = p90.b9.BF(this.B, null, 0, new bh7(this, (byte) 7), 3);
                }
            }
        }
    }

    public final void D8(Set set) {
        if (this.F2 == 2) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : set) {
                String str = ((k32.f5) obj).B;
                if (!d37.b5.B5(str, this.D0) && G(str) == null) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.isEmpty()) {
                return;
            }
            this.D1 = p52.bs.B8(this.D1, arrayList);
            this.F2 = 3;
            D7();
        }
    }

    public final void D9(f16.l7 l7Var) {
        if (this.C instanceof df8) {
            p90.cx cxVar = this.CZ;
            if (cxVar != null) {
                cxVar.J(null);
            }
            this.CZ = null;
            this.F2 = 1;
            if (p70.q.H(this.X.G(), c04.CH)) {
                D7();
            } else {
                this.CZ = p90.b9.BF(this.B, null, 0, new b04((Object) this, (Object) l7Var, (byte) 10), 3);
            }
        }
    }

    public final void DB() {
        Map mapR = R();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : mapR.entrySet()) {
            if (this.CC - ((bg2) entry.getValue()).D < 70) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            if (((bg2) entry2.getValue()).B) {
                linkedHashMap2.put(entry2.getKey(), entry2.getValue());
            }
        }
        Set setKeySet = linkedHashMap2.keySet();
        if ((this.C instanceof df8) && BT() && !((g29.j) this.T.invoke()).J4()) {
            Iterator it = p52.bs.B6(BD(), setKeySet).iterator();
            while (it.hasNext()) {
                String str = ((k32.f5) it.next()).B;
                bg2 bg2Var = (bg2) e8.l.N(str, R());
                if (bg2Var != null) {
                    if (!bg2Var.B || bg2Var.D < this.CD) {
                        bg2Var = null;
                    }
                    if (bg2Var != null) {
                        c72.bb.D(this.S, c72.h.CODE_CHANNEL_WORKING_STATE, new c72.bv(12, "client_error", false, "overview"), "cap_expired", null, Long.valueOf(p80.j.P(p80.j.B4(F7, this.CC - bg2Var.D))), null, new c72.r(str), null, null, null, null, null, null, null, 16296);
                    }
                }
            }
        }
        this.BF.setValue(setKeySet);
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Map.Entry entry3 : linkedHashMap.entrySet()) {
            if (((bg2) entry3.getValue()).H) {
                linkedHashMap3.put(entry3.getKey(), entry3.getValue());
            }
        }
        this.BG.setValue(linkedHashMap3.keySet());
    }

    public final void DC(String str) {
        boolean zBX = BX(str);
        P(str);
        if (zBX) {
            return;
        }
        this.B0.invoke(new ds2(str));
    }

    public final bg8 DD(String str, ds8 ds8Var, p69.g gVar) {
        if (B9().contains(new ds2(str))) {
            return bg5.CH;
        }
        if (BG(str) == null) {
            return bg7.CH;
        }
        D4(p52.bs.B9(B9(), new ds2(str)));
        p90.b9.BF(this.B, null, 0, new d38.c(this, str, gVar, ds8Var, (byte) 23), 3);
        return bg6.CH;
    }

    public final List DF(List list) {
        if (((Set) this.DQ.getValue()).isEmpty()) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!BP((j18.bj9) obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final LinkedHashSet DG(String str) {
        Set setBD = BD();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj : setBD) {
            bg2 bg2Var = (bg2) e8.l.N(((k32.f5) obj).B, R());
            String str2 = bg2Var != null ? bg2Var.G : null;
            boolean zEquals = false;
            if (str2 == null) {
                if (str == null) {
                    zEquals = true;
                }
            } else if (str != null) {
                zEquals = str2.equals(str);
            }
            if (zEquals) {
                linkedHashSet.add(obj);
            }
        }
        return linkedHashSet;
    }

    public final Object F(String str, bg9 bg9Var) {
        Object objBB = bg9Var.CG;
        p51.j.F(objBB);
        if (!bg9Var.CJ) {
            String strB21 = this.C.B21();
            Integer num = new Integer(200);
            bg9Var.CJ = true;
            objBB = j10.b6.BB(this.D, strB21, num, str, false, false, false, bg9Var, 496);
            p59.b bVar = p59.b.CF;
            if (objBB == bVar) {
                return bVar;
            }
        }
        d27.f fVar = objBB instanceof d27.f ? (d27.f) objBB : null;
        if (fVar != null) {
            return (j18.bk0) fVar.CG;
        }
        return null;
    }

    public final j18.bj9 G(String str) {
        return (j18.bj9) e8.l.N(str, (Map) this.D8.getValue());
    }

    public final boolean H(Collection collection) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : this.F1.entrySet()) {
            String str = (String) entry.getKey();
            Collection collection2 = collection;
            if (!(collection2 instanceof Collection) || !collection2.isEmpty()) {
                Iterator it = collection2.iterator();
                while (it.hasNext()) {
                    if (BR((j18.bj9) it.next(), str)) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                        break;
                    }
                }
            }
        }
        Iterator it2 = linkedHashMap.values().iterator();
        while (it2.hasNext()) {
            ((p90.b0) ((p90.z) it2.next())).C5(c72.c1.CH);
        }
        bg1 bg1VarB8 = B8();
        bf7 bf7Var = bg1VarB8 instanceof bf7 ? (bf7) bg1VarB8 : null;
        if (bf7Var == null) {
            return false;
        }
        Collection collection3 = collection;
        boolean z = false;
        if (!(collection3 instanceof Collection) || !collection3.isEmpty()) {
            Iterator it3 = collection3.iterator();
            while (it3.hasNext()) {
                if (BR((j18.bj9) it3.next(), bf7Var.JX)) {
                    z = true;
                    break;
                }
            }
        }
        if (z) {
            C6(new bf6(bf7Var));
        }
        return z;
    }

    public final Object J(String str, dc dcVar) {
        Integer num;
        Object objB = dcVar.CG;
        try {
            if (!dcVar.CH) {
                p51.j.F(objB);
                byte b = 0;
                if (B9().contains(new ds2(str))) {
                    return null;
                }
                D4(p52.bs.B9(B9(), new ds2(str)));
                j18.bj9 bj9VarBG = BG(str);
                List list = bj9VarBG != null ? bj9VarBG.KD : null;
                if (list == null) {
                    list = p52.b9.CF;
                }
                ArrayList arrayList = new ArrayList(p52.b3.B5(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(new k32.f5(((j18.bc9) it.next()).B));
                }
                if (arrayList.isEmpty()) {
                    num = new Integer(0);
                } else {
                    d31 d31Var = this.Z;
                    dcVar.CJ = str;
                    dcVar.CH = true;
                    dh7 dh7Var = (dh7) d31Var;
                    objB = dh7Var.B(arrayList, new dh6(dh7Var, dcVar, b));
                    p59.b bVar = p59.b.CF;
                    if (objB == bVar) {
                        return bVar;
                    }
                }
                D4(p52.bs.B5(B9(), new ds2(str)));
                return num;
            }
            str = (String) dcVar.CJ;
            p51.j.F(objB);
            num = (Integer) objB;
            D4(p52.bs.B5(B9(), new ds2(str)));
            return num;
        } catch (Throwable th) {
            D4(p52.bs.B5(B9(), new ds2(str)));
            throw th;
        }
    }

    public final bg8 K(String str, p69.g gVar, p69.j jVar) {
        if (B9().contains(new ds2(str))) {
            return bg5.CH;
        }
        boolean zBX = BX(str);
        bg6 bg6Var = bg6.CH;
        if (zBX) {
            jVar.invoke(bg4.CG, null);
            return bg6Var;
        }
        if (BG(str) == null) {
            return bg7.CH;
        }
        D4(p52.bs.B9(B9(), new ds2(str)));
        p90.b9.BF(this.B, null, 0, new d38.c(this, str, jVar, gVar, (byte) 20), 3);
        return bg6Var;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0015  */
    public final j18.bj9 L(String str, String str2, ArrayList arrayList, p80.n nVar, String str3, String str4) {
        boolean z;
        if (this.C instanceof df8) {
            z = p70.q.H(str3, str);
        }
        j18.b95 b95Var = new j18.b95(this.N);
        j18.bc4 bc4Var = new j18.bc4(str2, null, null, null, null, null, null, null, 254);
        boolean z8 = !arrayList.isEmpty();
        p52.b9 b9Var = p52.b9.CF;
        return new j18.bj9(str, str3, z, b95Var, bc4Var, z8, arrayList, nVar, null, 0L, null, b9Var, false, null, b9Var, null, null, str4, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, false, null, null, null, null, null, null, null, false, 0, false, null, false, null, null, null, false, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, null, null, null, -347904, -1, 4095);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0060 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x0065  */
    /* JADX WARN: Code duplicated, block: B:23:0x0067 A[Catch: all -> 0x001e, TRY_LEAVE, TryCatch #1 {all -> 0x001e, blocks: (B:5:0x001a, B:20:0x0061, B:23:0x0067), top: B:117:0x001a }] */
    /* JADX WARN: Code duplicated, block: B:26:0x0072 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x0074  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x005e -> B:20:0x0061). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object M(boolean r16, f33.bh4 r17) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 545
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f33.bj5.M(boolean, f33.bh4):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:119:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:272:0x03e1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:273:0x0423 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:274:? A[LOOP:2: B:117:0x03cc->B:274:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r36v0, types: [f33.bj5, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Iterable, java.util.List] */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.util.ArrayList] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:90:0x031e -> B:91:0x0320). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:119:0x03d2
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object N(f33.bh5 r37) {
        /*
            Method dump skipped, instruction units count: 1688
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f33.bj5.N(f33.bh5):java.lang.Object");
    }

    public final void P(String str) {
        h9.cj cjVar = this.DQ;
        cjVar.setValue(p52.bs.B9((Set) cjVar.getValue(), new ds2(str)));
        df9 df9Var = this.C;
        df7 df7Var = df9Var instanceof df7 ? (df7) df9Var : null;
        String str2 = df7Var != null ? df7Var.C : null;
        boolean zEquals = str2 != null ? str2.equals(str) : false;
        if (!zEquals) {
            D3(BW(B7(), new f25.b8(this, str)));
        }
        this.D2.setValue(p52.bk.BF(S(), new ds2(str)));
        bg1 bg1VarB8 = B8();
        bf7 bf7Var = bg1VarB8 instanceof bf7 ? (bf7) bg1VarB8 : null;
        if (bf7Var != null) {
            if (!zEquals) {
                dg3 dg3Var = bf7Var.K5;
                dg1 dg1Var = dg3Var instanceof dg1 ? (dg1) dg3Var : null;
                String str3 = dg1Var != null ? dg1Var.B.B : null;
                if (!(str3 != null ? str3.equals(str) : false)) {
                    return;
                }
            }
            C6(bf8.CH);
        }
    }

    public final Object Q(j18.kh khVar, dc dcVar) {
        p51.j.F(dcVar.CG);
        if (dcVar.CH) {
            khVar = (j18.kh) dcVar.CJ;
        } else {
            dcVar.CJ = khVar;
            dcVar.CH = true;
            Object objW = p90.b9.W(F8, dcVar);
            p59.b bVar = p59.b.CF;
            if (objW == bVar) {
                return bVar;
            }
        }
        Map mapBB = BB();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : mapBB.entrySet()) {
            if (((j18.kh) entry.getValue()) != khVar) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        this.BK.setValue(linkedHashMap);
        return p51.b2.B;
    }

    public final Map R() {
        return (Map) this.C9.getValue();
    }

    public final Map S() {
        return (Map) this.D2.getValue();
    }

    public final Map T() {
        return (Map) this.DX.getValue();
    }

    public final Set V() {
        return (Set) this.DW.getValue();
    }

    public final String W() {
        j18.h9 h9Var = (j18.h9) this.DK.getValue();
        if (h9Var != null) {
            return h9Var.B;
        }
        return null;
    }

    public final boolean X() {
        return ((Boolean) this.B8.getValue()).booleanValue();
    }

    public final boolean Z() {
        return X() && !B4().isEmpty();
    }
}
