package f41;

import c70.m0;
import c70.m2;
import d54.ss;
import e89.pk;
import f36.b74;
import f44.r5;
import f88.m3;
import f88.mp;
import f88.mv;
import f88.n0;
import f88.n1;
import f88.n2;
import f88.n3;
import f88.n5;
import f88.tp;
import f88.tt;
import j18.bq4;
import j18.d59;
import j18.df4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class f1 implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;
    public final /* synthetic */ Object CH;
    public final /* synthetic */ Object CJ;

    public /* synthetic */ f1(f92.bb bbVar, f92.b9 b9Var, n5 n5Var, String str) {
        this.CF = (byte) 28;
        this.CG = bbVar;
        this.CH = n5Var;
        this.CJ = str;
    }

    /* JADX WARN: Code duplicated, block: B:128:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:173:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:180:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:182:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:184:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:185:0x03fc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:186:0x03fe  */
    /* JADX WARN: Code duplicated, block: B:187:0x0401  */
    /* JADX WARN: Code duplicated, block: B:189:0x0406  */
    /* JADX WARN: Code duplicated, block: B:191:0x040a  */
    /* JADX WARN: Code duplicated, block: B:192:0x040d  */
    /* JADX WARN: Code duplicated, block: B:35:0x00f0  */
    /* JADX WARN: Instruction removed from duplicated block: B:187:0x0401, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p69.b
    public final Object invoke() throws Exception {
        bq4 bq4VarB3;
        e6.n nVarC8;
        boolean z;
        m4.dh dhVar;
        boolean z8;
        Long l;
        tt ttVar;
        c72.cc ccVar;
        boolean z10;
        boolean zG;
        m3 m3Var;
        boolean zEquals;
        int iC = 0;
        iC = 0;
        Class cls = null;
        boolean z11 = false;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        byte b = 7;
        byte b44 = 28;
        switch (this.CF) {
            case 0:
                hb hbVar = (hb) this.CG;
                p69.g gVar = (p69.g) this.CH;
                pk pkVar = (pk) this.CJ;
                hbVar.B.setValue(null);
                gVar.invoke(pkVar);
                return p51.b2.B;
            case 1:
                return cn.BF((l9) this.CG, (kh) this.CH, (jt) this.CJ);
            case 2:
                k5 k5Var = (k5) this.CG;
                String str = (String) this.CH;
                p69.b bVar = (p69.b) this.CJ;
                c68.m.H(k5Var.G, new c70.s(str, (String) null, 30));
                bVar.invoke();
                return p51.b2.B;
            case 3:
                l6 l6Var = (l6) this.CG;
                mv mvVar = (mv) this.CH;
                f88.ld ldVar = (f88.ld) this.CJ;
                String str2 = mvVar.JX;
                if (l6Var.K2.add(str2)) {
                    p90.b9.BF(l6Var.CG, null, 0, new f29.g(l6Var, str2, ldVar), 3);
                }
                return p51.b2.B;
            case 4:
                mp mpVar = (mp) this.CG;
                l6 l6Var2 = (l6) this.CH;
                mv mvVar2 = (mv) this.CJ;
                if (mpVar.N != 3) {
                    l6Var2.CL.invoke(mvVar2.JX);
                }
                return p51.b2.B;
            case 5:
                l9 l9Var = (l9) this.CG;
                j11.bq bqVar = (j11.bq) this.CH;
                f16.fz fzVar = (f16.fz) this.CJ;
                d59 d59VarD = l9Var.D();
                if (d59VarD != null && (bq4VarB3 = df4.B3(d59VarD, bqVar.C())) != null) {
                    g21.k kVar = fzVar.B;
                    f16.cw.C.getClass();
                    if (g21.p.C(kVar, f16.cw.F8())) {
                        return bq4VarB3;
                    }
                }
                return null;
            case 6:
                ((p69.j) this.CG).invoke((f44.l2) this.CH, (String) this.CJ);
                return p51.b2.B;
            case 7:
                h9.c5 c5Var = (h9.c5) this.CG;
                h9.c6 c6Var = (h9.c6) this.CH;
                e6.b8 b8Var = (e6.b8) this.CJ;
                float fC = c5Var.C();
                j4.l lVarB = j4.k.B();
                p69.g gVarG = lVarB != null ? lVarB.G() : null;
                j4.l lVarC = j4.k.C(lVarB);
                try {
                    if (((Boolean) c6Var.getValue()).booleanValue() && (nVarC8 = f44.fp.C8(b8Var)) != null) {
                        iC = nVarC8.C();
                    }
                    return Float.valueOf(fC - (b8Var.Z().G() + iC));
                } finally {
                    j4.k.F(lVarB, lVarC, gVarG);
                }
            case 8:
                h9.c6 c6Var2 = (h9.c6) this.CG;
                p70.b2 b2Var = (p70.b2) this.CH;
                e6.b8 b8Var2 = (e6.b8) this.CJ;
                if (c6Var2.getValue() != null) {
                    z = b2Var.CF;
                } else {
                    z = !b8Var2.N();
                    b2Var.CF = z;
                }
                return Boolean.valueOf(z);
            case 9:
                k61.cc ccVar2 = (k61.cc) this.CG;
                h9.c6 c6Var3 = (h9.c6) this.CH;
                h9.c6 c6Var4 = (h9.c6) this.CJ;
                if (!ccVar2.BD() && ((Boolean) ((p69.b) c6Var3.getValue()).invoke()).booleanValue() && (dhVar = (m4.dh) c6Var4.getValue()) != null) {
                    dhVar.DX();
                }
                return p51.b2.B;
            case 10:
                List list = (List) this.CG;
                h9.c6 c6Var5 = (h9.c6) this.CH;
                h9.c6 c6Var6 = (h9.c6) this.CJ;
                c6Var5.setValue(list);
                c6Var6.setValue(Boolean.TRUE);
                return p51.b2.B;
            case 11:
                ((p69.g) this.CH).invoke(p52.b2.C9(p52.t.C0(new String[]{((n4.l) this.CG).CG, (String) this.CJ}), " ", null, null, null, 62));
                return p51.b2.B;
            case 12:
                com.anthropic.claude.connector.auth.c cVar = (com.anthropic.claude.connector.auth.c) this.CG;
                p90.b0 b0Var = (p90.b0) this.CH;
                z9.x xVar = (z9.x) this.CJ;
                if (cVar.BD == null) {
                    b0Var.C5(null);
                } else {
                    p90.b9.BF(cVar.H, null, 0, new kp((Object) cVar, (Object) xVar, (Object) b0Var, (byte) 8), 3);
                }
                return p51.b2.B;
            case 13:
                com.anthropic.claude.connector.auth.c cVar2 = (com.anthropic.claude.connector.auth.c) this.CG;
                f52.s sVar = (f52.s) this.CH;
                f52.bl blVar = (f52.bl) this.CJ;
                cVar2.getClass();
                boolean z12 = false;
                if (sVar.K() && cVar2.B5 == null && !cVar2.W.J()) {
                    d08.c6 c6VarJ = cVar2.F.J(sVar.B);
                    boolean z13 = false;
                    if (c6VarJ != null && f04.fs.BP(c6VarJ)) {
                        z13 = true;
                    }
                    if (z13 == blVar.equals(f52.bf.CH)) {
                        z12 = true;
                    }
                }
                return Boolean.valueOf(z12);
            case 14:
                f50.b bVar2 = (f50.b) this.CG;
                f53.c8 c8Var = (f53.c8) this.CH;
                d08.c6 c6Var7 = (d08.c6) this.CJ;
                bVar2.B();
                ((com.anthropic.claude.connector.auth.c) c8Var.CK).D(c6Var7.B);
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                f53.bh bhVar = (f53.bh) this.CG;
                p69.g gVar2 = (p69.g) this.CH;
                String str3 = (String) this.CJ;
                c68.m.H(bhVar.C.CN, new m0(bhVar.B.B, (byte) 6));
                gVar2.invoke(str3);
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                k51.hp hpVar = (k51.hp) this.CG;
                d08.r rVar = (d08.r) this.CH;
                r5 r5Var = (r5) this.CJ;
                hpVar.B(rVar.name());
                r5Var.invoke(rVar);
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                e6.b8 b8Var3 = (e6.b8) this.CG;
                f53.d3 d3Var = (f53.d3) this.CH;
                h9.c6 c6Var8 = (h9.c6) this.CJ;
                f53.d3 d3Var2 = (f53.d3) c6Var8.getValue();
                if (d3Var2 != null && !d3Var2.equals(d3Var)) {
                    j3.n nVar = e6.b8.B5;
                    b8Var3.B(0, 0);
                }
                c6Var8.setValue(d3Var);
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                f61.q qVar = (f61.q) this.CG;
                String str4 = (String) this.CH;
                c72.c5 c5Var2 = (c72.c5) this.CJ;
                f60.db dbVar = qVar.S;
                if (dbVar == null) {
                    p70.q.M("observedState");
                    throw null;
                }
                tp tpVar = (tp) d98.fq.H(dbVar.BC(), str4);
                if (tpVar == null) {
                    return null;
                }
                if (f60.gz.K(dbVar)) {
                    tpVar = null;
                }
                if (tpVar == null) {
                    return null;
                }
                if (qVar.C(tpVar)) {
                    return c72.c5.B(c5Var2, qVar.T(tpVar).B, 0L, null, 4091);
                }
                if (tpVar.K == null && tpVar.M == null && tpVar.BR == null) {
                    f60.d8 d8Var = tpVar.BJ;
                    f60.d5 d5Var = d8Var instanceof f60.d5 ? (f60.d5) d8Var : null;
                    if (d5Var == null || !d5Var.D) {
                        z8 = false;
                        if (qVar.Q.JZ == m2.HUB && tpVar.H != null) {
                            z8 = true;
                        }
                    } else {
                        z8 = true;
                    }
                } else {
                    z8 = true;
                }
                if (!z8 || f60.dc.M(dbVar).isEmpty()) {
                    l = tpVar.N;
                    if (l == null) {
                        l = tpVar.V;
                    }
                    if (l != null) {
                        ccVar = c72.cc.MID_REPLY;
                    } else if (z8) {
                        ccVar = c72.cc.ACCEPTED;
                    } else {
                        ttVar = tpVar.BT;
                        if ((ttVar != null ? ttVar.B : null) != null) {
                            ccVar = c72.cc.RETRYING;
                        } else {
                            ccVar = c72.cc.UNCONFIRMED;
                        }
                    }
                } else if (ss.B7(tpVar.C, f60.dc.L(dbVar))) {
                    l = tpVar.N;
                    if (l == null) {
                        l = tpVar.V;
                    }
                    if (l != null) {
                        ccVar = c72.cc.MID_REPLY;
                    } else if (z8) {
                        ccVar = c72.cc.ACCEPTED;
                    } else {
                        ttVar = tpVar.BT;
                        if ((ttVar != null ? ttVar.B : null) != null) {
                            ccVar = c72.cc.RETRYING;
                        } else {
                            ccVar = c72.cc.UNCONFIRMED;
                        }
                    }
                } else {
                    ccVar = c72.cc.AWAITING_PERSON;
                }
                return c72.c5.B(c5Var2, null, 0L, ccVar, 3839);
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                g16.b2 b2Var2 = (g16.b2) this.CG;
                return f78.bd.G(b2Var2, (OkHttpClient) b2Var2.G(OkHttpClient.class, null), (q20.s) this.CH, new f53.cz(iC, (d32.b1) this.CJ, cls, "", "d410857c65a4", objArr == true ? 1 : 0, (byte) 17));
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                f81.bs bsVar = (f81.bs) this.CG;
                ArrayList arrayList = (ArrayList) this.CH;
                f81.c3 c3Var = (f81.c3) this.CJ;
                bsVar.B5(arrayList);
                bsVar.C.put(new f81.bp(c3Var.B, c3Var.C), c3Var);
                return p51.b2.B;
            case 21:
                List list2 = (List) this.CG;
                f81.bs bsVar2 = (f81.bs) this.CH;
                String str5 = (String) this.CJ;
                ArrayList arrayList2 = new ArrayList();
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    f81.c3 c3Var2 = (f81.c3) bsVar2.C.get(new f81.bp(str5, (String) it.next()));
                    if (c3Var2 != null) {
                        arrayList2.add(c3Var2);
                    }
                }
                ArrayList arrayList3 = new ArrayList(p52.b3.B5(arrayList2, 10));
                int size = arrayList2.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    f81.c3 c3Var3 = (f81.c3) obj;
                    arrayList3.add(new f81.cb(c3Var3.C, c3Var3.D, c3Var3.F));
                }
                return arrayList3;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                p90.c7 c7Var = (p90.c7) this.CG;
                f81.c9 c9Var = (f81.c9) this.CH;
                List list3 = (List) this.CJ;
                if (c7Var.F()) {
                    String str6 = c9Var != null ? c9Var.B : null;
                    z10 = str6 != null ? str6.equals(((f88.k9) p52.b2.CC(list3)).B.B) : false;
                }
                return Boolean.valueOf(z10);
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                f91.b1 b1Var = (f91.b1) this.CG;
                f91.b bVar3 = (f91.b) this.CH;
                f91.b bVar4 = (f91.b) this.CJ;
                if (b1Var.V == bVar3) {
                    synchronized (b1Var.N) {
                        b1Var.V = bVar4;
                    }
                    b1Var.T(true);
                    b1Var.C.invoke();
                }
                return p51.b2.B;
            case 24:
                f91.q qVar2 = (f91.q) this.CG;
                f91.r rVar2 = (f91.r) this.CH;
                List list4 = (List) this.CJ;
                ((h9.cj) qVar2.B).setValue(rVar2);
                Iterator it2 = list4.iterator();
                while (it2.hasNext()) {
                    ((f91.b6) it2.next()).F = rVar2.B;
                }
                return p51.b2.B;
            case 25:
                f91.cv cvVar = (f91.cv) this.CG;
                p70.b2 b2Var3 = (p70.b2) this.CH;
                p70.b2 b2Var4 = (p70.b2) this.CJ;
                e92.dg dgVar = cvVar.B;
                f91.b1 b1Var2 = cvVar.K;
                f60.db dbVarD = ((e92.f8) dgVar.CG).D();
                dbVarD.getText().F();
                byte b56 = 22;
                try {
                    zG = b1Var2.D.B.G(dbVarD, new f84.cl(b56));
                    break;
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception e14) {
                    int i24 = cvVar.Q;
                    cvVar.Q = i24 - 1;
                    if (i24 <= 0) {
                        throw e14;
                    }
                    f04.dp.C8(p52.v.T("message-list", "build"), g59.z.CH, "Reading or building a conversation's rows failed; building them again from scratch: ".concat(i3.b.B4(e14)), e14, true, null, null, 200);
                    b1Var2.V();
                    cvVar.N = null;
                    zG = b1Var2.D.B.G(dbVarD, new f84.cl(b56));
                }
                if (zG) {
                    b2Var3.CF = true;
                }
                f88.f1 f1VarM = dbVarD.M();
                boolean zH = false;
                if (f1VarM != null && (m3Var = f1VarM.B2) != null) {
                    zH = p70.q.H(m3Var.W, Boolean.TRUE);
                }
                boolean z14 = b2Var4.CF;
                if (zH != z14) {
                    b2Var4.CF = !z14;
                    cvVar.P = true;
                }
                return new Object();
            case 26:
                b14.k kVar2 = (b14.k) this.CG;
                f92.b3 b3Var = (f92.b3) this.CH;
                f60.jl jlVar = b3Var.B;
                List list5 = (List) this.CJ;
                p51.b2 b2Var5 = p51.b2.B;
                f92.cj cjVar = (f92.cj) kVar2.CH;
                e92.kl klVar = cjVar.G;
                f92.gf gfVar = (f92.gf) kVar2.CJ;
                if (cjVar.J && klVar.B && gfVar.Z() == null) {
                    cjVar.B(new f92.b2(kVar2, objArr3 == true ? 1 : 0));
                }
                if (!gfVar.B8()) {
                    f92.gd gdVar = cjVar.B3;
                    f92.dn dnVar = cjVar.B4;
                    f92.dv dvVar = new f92.dv((byte) 4);
                    f92.cj cjVar2 = gdVar.B;
                    if (cjVar2.F.MW()) {
                        p90.b9.BF(cjVar2.P, null, 0, new f92.gc(gdVar, dvVar, objArr2 == true ? 1 : 0), 3);
                    }
                    boolean z15 = false;
                    if (cjVar.C.K && klVar.B && gfVar.Z() == null && jlVar.D.Q) {
                        z15 = true;
                    }
                    dnVar.V(jlVar);
                    f60.k0 k0Var = b3Var.F;
                    if (k0Var != null) {
                        f92.cj cjVar3 = (f92.cj) dnVar.CF;
                        f92.bm bmVar = new f92.bm();
                        f92.m.B1(bmVar, k0Var);
                        f88.g6.H(50, 0L, bmVar.L(), cjVar3);
                    }
                    kVar2.CG = z15;
                    try {
                        f60.hb hbVar2 = b3Var.C;
                        d44.w wVar = b3Var.D;
                        if (z15) {
                            list5 = p52.b9.CF;
                        }
                        l88.cr crVar = new l88.cr(cjVar, jlVar, hbVar2, wVar, list5, (k26.b9) null, 32);
                        f92.bm bmVar2 = new f92.bm();
                        f92.m.N(bmVar2, crVar);
                        cjVar.M(new f92.s(0L, 14, bmVar2.L()));
                    } finally {
                        kVar2.CG = false;
                    }
                }
                return b2Var5;
            case 27:
                b14.k kVar3 = (b14.k) this.CG;
                p51.k kVar4 = (p51.k) this.CH;
                String str7 = (String) this.CJ;
                kVar3.CF = false;
                f92.gf gfVar2 = (f92.gf) kVar3.CJ;
                gfVar2.BD.setValue(Boolean.FALSE);
                if (kVar4 != null) {
                    gfVar2.BC.setValue(kVar4);
                }
                String str8 = (String) kVar3.CK;
                if (str7 == null) {
                    zEquals = true;
                    if (str8 != null) {
                        zEquals = false;
                    }
                } else if (str8 != null) {
                    zEquals = str7.equals(str8);
                } else {
                    zEquals = false;
                }
                if (!zEquals) {
                    kVar3.N();
                }
                return p51.b2.B;
            case 28:
                f92.bb bbVar = (f92.bb) this.CG;
                n5 n5Var = (n5) this.CH;
                String str9 = (String) this.CJ;
                f92.cj cjVar4 = bbVar.B;
                f92.h7 h7VarD = f92.b9.D(n5Var, str9, "");
                f91.db dbVar2 = new f91.db(b44);
                if (cjVar4.J().B8()) {
                    cjVar4.L(new b74(dbVar2, b));
                } else {
                    cjVar4.M(new f92.s(cjVar4.Q(dbVar2), 12, h7VarD.C));
                }
                return p51.b2.B;
            default:
                n3 n3Var = (n3) this.CG;
                f92.bb bbVar2 = (f92.bb) this.CH;
                n5 n5Var2 = (n5) this.CJ;
                int i39 = 1;
                if (!n3Var.equals(n2.CH)) {
                    i39 = 5;
                    if (!n3Var.equals(n0.CH)) {
                        if (!(n3Var instanceof n1)) {
                            o80.k.X();
                            return null;
                        }
                        int iOrdinal = ((n1) n3Var).JX.ordinal();
                        i39 = 2;
                        if (iOrdinal != 0) {
                            i39 = 3;
                            if (iOrdinal != 1) {
                                i39 = 4;
                            }
                        }
                    }
                }
                f92.cj cjVar5 = bbVar2.B;
                String str10 = n5Var2.B;
                String str11 = n5Var2.C;
                f92.bm bmVar3 = new f92.bm();
                bmVar3.M(14);
                bmVar3.H(str10);
                bmVar3.H(str11);
                bmVar3.M(d2.fn.X(i39));
                byte[] bArrL = bmVar3.L();
                f91.db dbVar3 = new f91.db(b44);
                if (cjVar5.J().B8()) {
                    cjVar5.L(new b74(dbVar3, b));
                } else {
                    f88.g6.H(12, cjVar5.Q(dbVar3), bArrL, cjVar5);
                }
                return p51.b2.B;
        }
    }

    public /* synthetic */ f1(p69.g gVar, n4.l lVar, String str) {
        this.CF = (byte) 11;
        this.CH = gVar;
        this.CG = lVar;
        this.CJ = str;
    }

    public /* synthetic */ f1(Object obj, Object obj2, Object obj3, byte b) {
        this.CF = b;
        this.CG = obj;
        this.CH = obj2;
        this.CJ = obj3;
    }
}
