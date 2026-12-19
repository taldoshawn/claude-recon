package d89;

import c70.s9;
import c70.t3;
import d98.bg6;
import d98.bx1;
import d98.bx2;
import d98.bz2;
import d98.cs5;
import d98.ct4;
import d98.d48;
import d98.pz;
import d98.x9;
import e89.z0;
import java.util.Iterator;
import java.util.List;
import l19.w2;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c1 implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;
    public final /* synthetic */ Object CH;

    public /* synthetic */ c1(Object obj, Object obj2, byte b) {
        this.CF = b;
        this.CG = obj;
        this.CH = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:142:0x0316  */
    /* JADX WARN: Code duplicated, block: B:149:0x0331  */
    /* JADX WARN: Code duplicated, block: B:179:0x03de  */
    /* JADX WARN: Code duplicated, block: B:202:0x0469  */
    /* JADX WARN: Code duplicated, block: B:8:0x0021  */
    @Override // p69.b
    public final Object invoke() {
        boolean z;
        int i;
        boolean z8;
        boolean z10;
        int i24;
        int i39;
        c84.cl clVar;
        boolean z11;
        byte b = 4;
        byte b44 = 3;
        boolean z12 = true;
        switch (this.CF) {
            case 0:
                lg lgVar = (lg) this.CG;
                ((h9.c6) this.CH).setValue(Boolean.TRUE);
                if (lgVar != null) {
                    d92.br brVar = (d92.br) lgVar;
                    if (!((Boolean) brVar.N9.getValue()).booleanValue()) {
                        if (brVar.BV().D && !brVar.Z().G) {
                            z = brVar.Z().F;
                        }
                        l19.mt mtVar = brVar.BV().Z.B.DK.F.B;
                        synchronized (mtVar.C0) {
                            try {
                                if (mtVar.Z()) {
                                    mtVar.CB = true;
                                    if (!mtVar.CC && (i = mtVar.F2) != 3 && i != 4) {
                                        mtVar.F2 = 2;
                                        w2 w2Var = mtVar.BM;
                                        synchronized (w2Var) {
                                            w2Var.KB = true;
                                            w2Var.HG(false);
                                        }
                                        int i100 = mtVar.CD + 1;
                                        mtVar.CD = i100;
                                        synchronized (mtVar.C0) {
                                            mtVar.BZ.H5(false);
                                            j77.f fVar = new j77.f((Object) mtVar, i100, (byte) 24);
                                            l19.f1 f1Var = l19.mt.F3;
                                            mtVar.BC(fVar);
                                        }
                                    }
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        if (z) {
                            brVar.K7.P("The user interrupted before this was done, so it was not done.");
                        }
                    } else if (!brVar.BJ()) {
                        brVar.BV().Z.B.DK.F(false);
                    }
                }
                return p51.b2.B;
            case 1:
                ((p69.g) this.CG).invoke(Float.valueOf(((h9.c5) this.CH).C()));
                return p51.b2.B;
            case 2:
                ((p69.g) this.CG).invoke((l09.g6) this.CH);
                return p51.b2.B;
            case 3:
                h7 h7Var = (h7) this.CG;
                h9.cj cjVar = h7Var.D;
                p69.j jVar = (p69.j) this.CH;
                h33.b bVar = (h33.b) h7Var.B.getValue();
                if (bVar == null) {
                    bVar = null;
                } else {
                    if (((Boolean) cjVar.getValue()).booleanValue()) {
                        bVar = null;
                    }
                    if (bVar == null) {
                        bVar = null;
                    } else {
                        cjVar.setValue(Boolean.TRUE);
                    }
                }
                if (bVar != null) {
                    jVar.invoke(bVar, h7Var.C.G().CH.toString());
                }
                return p51.b2.B;
            case 4:
                ((p69.g) this.CG).invoke((h33.b) this.CH);
                return p51.b2.B;
            case 5:
                hv hvVar = (hv) this.CG;
                hf hfVar = (hf) this.CH;
                hs hsVarD = hvVar.D();
                if (hsVarD == null || !hsVarD.C.equals(hfVar) || !((Boolean) hsVarD.G.getValue()).booleanValue()) {
                    hsVarD = null;
                }
                if (hsVarD != null) {
                    hvVar.C(hsVarD, 2, 0);
                    if (hfVar instanceof hc) {
                        p90.b9.BF(hvVar.L, null, 0, new d51.c2((Object) hvVar, (Object) hsVarD.B, z12, (byte) 5), 3);
                    }
                }
                return p51.b2.B;
            case 6:
                hv hvVar2 = (hv) this.CG;
                hvVar2.H.L((c70.mj) this.CH, hvVar2.K.B.KH);
                return p51.b2.B;
            case 7:
                ((p69.g) this.CG).invoke(Integer.valueOf(((mm.b) this.CH).B));
                return p51.b2.B;
            case 8:
                ((d92.br) this.CG).CF((j19.j) this.CH);
                return p51.b2.B;
            case 9:
                d92.bg bgVar = (d92.bg) this.CG;
                d92.br brVar2 = (d92.br) this.CH;
                if (!bgVar.B5) {
                    b23.b3 b3Var = d92.br.P1;
                    z8 = brVar2.BK() ? false : true;
                }
                return Boolean.valueOf(z8);
            case 10:
                x xVar = (x) this.CG;
                h9 h9Var = (h9) this.CH;
                if (xVar != null && xVar.Q) {
                    g21.k kVar = h9Var.B;
                    fx.C.getClass();
                    z10 = g21.p.C(kVar, fx.B3());
                }
                return Boolean.valueOf(z10);
            case 11:
                d92.l lVar = (d92.l) this.CG;
                l09.h3 h3Var = (l09.h3) ((p51.p) this.CH).getValue();
                d92.n nVar = (d92.n) lVar;
                p69.j jVar2 = nVar.F;
                OkHttpClient okHttpClient = (OkHttpClient) nVar.B.C.getValue();
                d32.b1 b1Var = nVar.C;
                if (b1Var != null) {
                    q20.bn bnVarC = okHttpClient.C();
                    bnVarC.D.add(new d92.s(b1Var, okHttpClient));
                    okHttpClient = new OkHttpClient(bnVarC);
                }
                return (l09.ln) jVar2.invoke(okHttpClient, h3Var);
            case 12:
                d92.l lVar2 = (d92.l) this.CG;
                h9 h9Var2 = (h9) this.CH;
                k78.n nVar2 = ((d92.n) lVar2).B;
                if (!((Boolean) nVar2.D.getValue()).booleanValue() || nVar2.G.get()) {
                    return null;
                }
                g21.k kVar2 = h9Var2.B;
                fx.C.getClass();
                kj kjVar = (kj) g21.p.J(kVar2, fx.DX(), g51.p.B(kj.class), g59.z.CG);
                if (kjVar == null || (i24 = kjVar.C) < 0 || i24 >= 1001 || (i39 = kjVar.D) < 0 || i39 >= 60001) {
                    kjVar = null;
                }
                if (kjVar == null) {
                    return null;
                }
                if (!kjVar.B) {
                    kjVar = null;
                }
                if (kjVar == null) {
                    return null;
                }
                p80.h hVar = p80.j.CG;
                int i101 = kjVar.C;
                p80.m mVar = p80.m.MILLISECONDS;
                return new l09.g0(p80.l.W(i101, mVar), p80.l.W(kjVar.D, mVar), new d92.x(lVar2, b44));
            case 13:
                return Boolean.valueOf(((g53.m) this.CG).T(((g66.bg) this.CH).D));
            case 14:
                g20.b bVar2 = (g20.b) this.CG;
                p69.b bVar3 = (p69.b) this.CH;
                if (bVar2.H(d01.c.THIRD_PARTY_ANALYTICS) == c78.ch.AVAILABLE) {
                    bVar3.invoke();
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                f0.d dVar = (f0.d) this.CG;
                h9.c6 c6Var = (h9.c6) this.CH;
                f3.l lVar3 = d93.br.B;
                Integer numValueOf = Integer.valueOf(((h9.cf) dVar.G.CH).N());
                if (dVar.P.G()) {
                    numValueOf = null;
                }
                d90.m mVar2 = (d90.m) c6Var.getValue();
                String str = mVar2.B;
                return new p51.k(numValueOf, mVar2);
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                return ((q41.bf) ((d94.n) this.CG).C.getValue()).L((String) this.CH);
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                p90.c7 c7Var = (p90.c7) this.CG;
                p69.b bVar4 = (p69.b) this.CH;
                if (c7Var.isCancelled()) {
                    return (t3) bVar4.invoke();
                }
                return null;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                return (g92.t) ((p69.g) this.CG).invoke((d98.dg) this.CH);
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                return d98.dm.F((bg6) this.CG, ((bx1) ((bx2) this.CH)).BW());
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                return Float.valueOf(((Number) ((d98.f5) this.CG).C.invoke((e6.b8) this.CH)).floatValue());
            case 21:
                d98.jc jcVar = (d98.jc) this.CG;
                p69.b bVar5 = (p69.b) this.CH;
                if (((Boolean) jcVar.invoke()).booleanValue()) {
                    bVar5.invoke();
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                d98.mm mmVar = (d98.mm) this.CG;
                x9 x9Var = (x9) this.CH;
                boolean z13 = true;
                if (mmVar.Q2.B() == null && !mmVar.WJ() && !mmVar.K8.C0(mmVar.RP) && !e32.k7.B2(mmVar.W6.F(), false) && !((Boolean) x9Var.invoke()).booleanValue() && !mmVar.WS() && mmVar.B57.C() == null && pz.V(mmVar) == null) {
                    z13 = false;
                }
                return Boolean.valueOf(z13);
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                return (Boolean) f60.dc.S(((ct4) this.CG).CF.F(), new d98.lg((String) this.CH, b));
            case 24:
                ((p69.g) this.CG).invoke(((z0) this.CH).L1());
                return p51.b2.B;
            case 25:
                d98.mm mmVar2 = (d98.mm) this.CG;
                cs5 cs5Var = (cs5) this.CH;
                List listTG = mmVar2.RZ().TG();
                boolean z14 = false;
                if (listTG == null || !listTG.isEmpty()) {
                    Iterator it = listTG.iterator();
                    while (it.hasNext()) {
                        e38.bq bqVar = ((e32.bn) it.next()).B;
                        e38.b9 b9Var = bqVar instanceof e38.b9 ? (e38.b9) bqVar : null;
                        String str2 = null;
                        if (b9Var != null && (clVar = b9Var.JZ) != null) {
                            str2 = clVar.X;
                        }
                        if (str2 != null) {
                            if (!((Boolean) cs5Var.V.invoke()).booleanValue() && !mmVar2.RZ().Z8() && !mmVar2.X6()) {
                                z14 = true;
                            }
                        }
                    }
                }
                return Boolean.valueOf(z14);
            case 26:
                f60.db dbVar = (f60.db) this.CG;
                p69.g gVar = (p69.g) this.CH;
                j4.l lVarB1 = j4.s.K().B1(null);
                try {
                    j4.l lVarN = lVarB1.N();
                    try {
                        bz2 bz2Var = (bz2) gVar.invoke(dbVar);
                        j4.l.W(lVarN);
                        lVarB1.D();
                        return bz2Var;
                    } catch (Throwable th2) {
                        j4.l.W(lVarN);
                        throw th2;
                    }
                } catch (Throwable th3) {
                    lVarB1.D();
                    throw th3;
                }
            case 27:
                d98.mm mmVar3 = (d98.mm) this.CG;
                d98.d9 d9Var = (d98.d9) this.CH;
                c68.m.H(mmVar3.W6.B, new c70.s("send_refusal", (String) null, 30));
                d9Var.B.invoke(s9.CHAT_SEND_REFUSED);
                return p51.b2.B;
            case 28:
                d98.mm mmVar4 = (d98.mm) this.CG;
                e92.l3 l3Var = (e92.l3) this.CH;
                e92.l4 l4Var = mmVar4.W6;
                boolean z15 = l4Var.BL != l3Var;
                l4Var.BL = l3Var;
                return Boolean.valueOf(z15);
            default:
                d98.mm mmVar5 = (d98.mm) this.CG;
                m4.dt dtVar = (m4.dt) this.CH;
                if (mmVar5.TW() instanceof d48) {
                    z11 = dtVar.C();
                }
                return Boolean.valueOf(z11);
        }
    }
}
