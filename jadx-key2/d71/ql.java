package d71;

import com.anthropic.claude.artifact.navigation.ChatArtifactPage;
import com.anthropic.claude.chat.navigation.Chat;
import d98.b55;
import d98.b85;
import d98.cf1;
import d98.cn7;
import d98.zw;
import java.util.List;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ql implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;
    public final /* synthetic */ Object CH;
    public final /* synthetic */ Object CJ;

    public /* synthetic */ ql(p69.b bVar, d77.d dVar, d43.k kVar) {
        this.CF = (byte) 9;
        this.CG = bVar;
        this.CH = dVar;
        this.CJ = kVar;
    }

    @Override // p69.b
    public final Object invoke() {
        f60.q qVar;
        byte b = 1;
        byte b44 = 0;
        switch (this.CF) {
            case 0:
                qk qkVar = (qk) this.CH;
                String str = (String) this.CJ;
                p69.b bVar = (p69.b) this.CG;
                k51.bz bzVarB = qkVar.B();
                if (bzVarB != null) {
                    bzVarB.Q(str, (6 & 2) == 0, (6 & 4) == 0, bVar);
                } else {
                    bVar.invoke();
                }
                return p51.b2.B;
            case 1:
                k65.bb bbVar = (k65.bb) this.CH;
                d72.rv rvVar = (d72.rv) this.CJ;
                p69.b bVar2 = (p69.b) this.CG;
                if (bbVar != null) {
                    k65.bb.B(bbVar, rvVar != null ? (k65.bd) rvVar.H.invoke() : null, false, 4);
                }
                bVar2.invoke();
                return p51.b2.B;
            case 2:
                ((p69.j) this.CH).invoke((d72.g8) this.CG, (String) this.CJ);
                return p51.b2.B;
            case 3:
                ((p69.j) this.CH).invoke((k51.bz) this.CG, (String) this.CJ);
                return p51.b2.B;
            case 4:
                return !((Boolean) ((d72.jg) this.CH).M3.getValue()).booleanValue() ? (h0.jh) this.CG : (h0.jh) this.CJ;
            case 5:
                ((k51.bz) this.CH).Q("", true, true, new d72.m2((d72.jg) this.CJ, (d00.b5) this.CG, b44));
                return p51.b2.B;
            case 6:
                k58.bb bbVar2 = (k58.bb) this.CH;
                d74.b bVar3 = (d74.b) this.CJ;
                ChatArtifactPage chatArtifactPage = (ChatArtifactPage) this.CG;
                bbVar2.L.invoke(d55.bh.H((l04.cp) bbVar2.B.D.getValue(), new Chat(b55.K(((d55.c) bVar3).B, chatArtifactPage.B, null, new d98.l(chatArtifactPage.D, c70.cp.CHAT_ROUTE), false, null, null, false, 120)), false));
                return p51.b2.B;
            case 7:
                d77.h hVar = (d77.h) this.CH;
                p69.b bVar4 = (p69.b) this.CG;
                p69.b bVar5 = (p69.b) this.CJ;
                d73.b bVarP2 = hVar.P2();
                if (bVarP2 != null) {
                    d77.bc_ bc_Var = (d77.bc_) bVar4.invoke();
                    boolean z = bc_Var.B3;
                    if (bc_Var.X != null) {
                        d77.bb bbVar3 = new d77.bb(bc_Var, bVar5, b44);
                        if (!bc_Var.B6 || z) {
                            return bbVar3;
                        }
                    } else if (bc_Var.D(bVarP2) && z) {
                        return new d77.b9(bc_Var, bVarP2, b);
                    }
                }
                return null;
            case 8:
                d77.bz bzVar = (d77.bz) this.CH;
                d77.bz bzVar2 = (d77.bz) this.CJ;
                p69.g gVar = (p69.g) this.CG;
                if (bzVar != bzVar2) {
                    gVar.invoke(bzVar);
                }
                return p51.b2.B;
            case 9:
                p69.b bVar6 = (p69.b) this.CG;
                d77.d dVar = (d77.d) this.CH;
                d43.k kVar = (d43.k) this.CJ;
                d73.b bVar7 = (d73.b) bVar6.invoke();
                if (bVar7 != null) {
                    d77.g9 g9Var = (d77.g9) kVar.invoke(bVar7);
                    d77.fs fsVar = dVar.B;
                    p90.b9.BF(fsVar.CF, null, 0, new d39.b4(bVar7, fsVar, null, g9Var, (byte) 4), 3);
                }
                return p51.b2.B;
            case 10:
                d77.d dVar2 = (d77.d) this.CH;
                String str2 = (String) this.CJ;
                String str3 = (String) this.CG;
                d77.fs fsVar2 = dVar2.B;
                p90.b9.BF(fsVar2.CF, null, 0, new d67.v(fsVar2, str2, str3, (byte) 24), 3);
                return p51.b2.B;
            case 11:
                l09.p pVar = (l09.p) this.CH;
                l09.p pVar2 = (l09.p) this.CJ;
                p69.g gVar2 = (p69.g) this.CG;
                if (!pVar.equals(pVar2)) {
                    gVar2.invoke(pVar);
                }
                return p51.b2.B;
            case 12:
                d89.lg lgVar = (d89.lg) this.CH;
                d89.l1 l1Var = (d89.l1) this.CJ;
                ((h9.c6) this.CG).setValue(Boolean.FALSE);
                if (lgVar != null) {
                    l19.mt mtVar = ((d92.br) lgVar).BV().Z.B.DK.F.B;
                    synchronized (mtVar.C0) {
                        mtVar.CB = false;
                        mtVar.CC = false;
                        if (mtVar.F2 == 2) {
                            mtVar.C6();
                        }
                        break;
                    }
                }
                l1Var.J(true);
                return p51.b2.B;
            case 13:
                d89.lg lgVar2 = (d89.lg) this.CH;
                k61.b8 b8Var = (k61.b8) this.CJ;
                k61.cc ccVar = (k61.cc) this.CG;
                if (lgVar2 != null && !((d92.br) lgVar2).CL()) {
                    b8Var.D(k61.b7.CG);
                }
                if ((lgVar2 != null ? ((d92.br) lgVar2).C7() : null) == l09.cf.K4) {
                    ccVar.J();
                }
                if (lgVar2 != null) {
                    lgVar2.J();
                }
                return p51.b2.B;
            case 14:
                return new p51.q(((d89.hp) this.CH).invoke(), ((d89.hp) this.CJ).invoke(), ((d89.hp) this.CG).invoke());
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                p90.b9.BF((p90.b8) this.CH, null, 0, new d77.fr((m4.cg) this.CJ, (d89.lg) this.CG, (byte) 7), 3);
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                ((d89.hv) this.CH).B((d89.hf) this.CJ, (p69.j) this.CG);
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                ((k51.bz) this.CH).Q("", true, true, new d89.c1((d89.hv) this.CJ, (d89.hf) this.CG, (byte) 5));
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                i35.f fVar = (i35.f) this.CH;
                p69.b bVar8 = (p69.b) this.CG;
                p69.g gVar3 = (p69.g) this.CJ;
                boolean zD = fVar.D();
                boolean z8 = true;
                if (!zD && !fVar.G() && fVar.F()) {
                    z8 = false;
                }
                bVar8.invoke();
                if (zD) {
                    fVar.B();
                } else {
                    i35.g.B(fVar);
                }
                if (z8) {
                    gVar3.invoke(Boolean.FALSE);
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                d92.l lVar = (d92.l) this.CH;
                d89.x xVar = (d89.x) this.CJ;
                d92.bv bvVar = new d92.bv((d89.h9) this.CG, (byte) 23);
                d92.n nVar = (d92.n) lVar;
                OkHttpClient okHttpClient = (OkHttpClient) nVar.B.C.getValue();
                k26.b bVar9 = xVar != null ? xVar.J : null;
                String str4 = (bVar9 == null || bVar9.ordinal() != 1) ? "unspecified" : "personal_finance";
                q20.bn bnVarC = okHttpClient.C();
                bnVarC.D.add(new d92.cb(bvVar, okHttpClient, str4, b44));
                OkHttpClient okHttpClient2 = new OkHttpClient(bnVarC);
                String strG2 = null;
                if (xVar != null && (qVar = xVar.V) != null) {
                    strG2 = qVar.G2();
                }
                if (strG2 != null) {
                    q20.bn bnVarC2 = okHttpClient2.C();
                    bnVarC2.D.add(new d92.s(okHttpClient2, strG2));
                    okHttpClient2 = new OkHttpClient(bnVarC2);
                }
                d32.b1 b1Var = nVar.C;
                if (b1Var != null) {
                    q20.bn bnVarC3 = okHttpClient2.C();
                    bnVarC3.D.add(new d92.s(b1Var, okHttpClient2));
                    okHttpClient2 = new OkHttpClient(bnVarC3);
                }
                return new d72.r5(nVar, okHttpClient2, (byte) 18);
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                Object obj = this.CH;
                Object obj2 = this.CJ;
                p69.g gVar4 = (p69.g) this.CG;
                if (!p70.q.H(obj, obj2)) {
                    gVar4.invoke(obj);
                }
                return p51.b2.B;
            case 21:
                cf1 cf1Var = (cf1) this.CH;
                k61.cm cmVar = (k61.cm) this.CJ;
                p69.b bVar10 = (p69.b) this.CG;
                boolean z10 = true;
                if ((!cf1Var.B.F() || cf1Var.B.N(cmVar)) && ((Boolean) cf1Var.C.invoke()).booleanValue() && !p70.q.H(bVar10.invoke(), Boolean.TRUE)) {
                    z10 = false;
                }
                return Boolean.valueOf(z10);
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                ((e6.b8) this.CH).B(((Number) ((p69.b) this.CG).invoke()).intValue() + 1, -((e6.n) this.CJ).getOffset());
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                d98.mm mmVar = (d98.mm) this.CH;
                String str5 = (String) this.CJ;
                c70.r rVar = (c70.r) this.CG;
                if (mmVar.RH.add(new k32.c2(str5))) {
                    mmVar.KL.L(rVar, new c68.b9(mmVar.CK.D, null));
                }
                return p51.b2.B;
            case 24:
                d98.mm mmVar2 = (d98.mm) this.CH;
                mmVar2.W8(g66.d.CF, (d98.h9) this.CJ, new d98.jg(mmVar2, (c70.mj) this.CG, (byte) 1));
                return p51.b2.B;
            case 25:
                ((d98.mm) this.CH).XG.put(new k32.fm((String) this.CJ), new f88.q((String) this.CG));
                return p51.b2.B;
            case 26:
                d98.mm mmVar3 = (d98.mm) this.CH;
                i66.k kVar2 = (i66.k) this.CJ;
                cn7 cn7Var = (cn7) this.CG;
                boolean z11 = false;
                if (!d98.n6.P(mmVar3) && !d98.pd.BG(mmVar3) && !mmVar3.LS.P() && kVar2.R(cn7Var.B, cn7Var.C)) {
                    z11 = true;
                }
                return Boolean.valueOf(z11);
            case 27:
                d98.mm mmVar4 = (d98.mm) this.CH;
                c92.b9 b9Var = (c92.b9) this.CJ;
                e75.m mVar = (e75.m) this.CG;
                e75.n nVar2 = mmVar4.MG;
                nVar2.getClass();
                String strH = c92.bb.H((c92.b5) b9Var);
                boolean z12 = false;
                if (strH != null && nVar2.F.add(new p51.k(strH, mVar))) {
                    z12 = true;
                }
                return Boolean.valueOf(z12);
            case 28:
                f07.br brVar = (f07.br) this.CH;
                String str6 = (String) this.CJ;
                List list = (List) this.CG;
                brVar.getClass();
                brVar.L.setValue(new f07.bj(str6, list));
                return p51.b2.B;
            default:
                zw zwVar = (zw) this.CH;
                k61.cc ccVar2 = (k61.cc) this.CJ;
                h9.c6 c6Var = (h9.c6) this.CG;
                boolean z13 = false;
                if (zwVar.BB.C != b85.CF && !((Boolean) ((p69.b) c6Var.getValue()).invoke()).booleanValue() && !ccVar2.BD()) {
                    z13 = true;
                }
                return Boolean.valueOf(z13);
        }
    }

    public /* synthetic */ ql(Object obj, Object obj2, Object obj3, byte b) {
        this.CF = b;
        this.CH = obj;
        this.CJ = obj2;
        this.CG = obj3;
    }

    public /* synthetic */ ql(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.CF = b;
        this.CH = obj;
        this.CG = obj2;
        this.CJ = obj3;
    }
}
