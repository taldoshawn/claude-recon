package d37;

import c70.sm;
import c70.vh;
import com.anthropic.claude.app.ClaudeAppOverlay;
import com.anthropic.claude.artifact.navigation.ChatArtifactPage;
import d54.rl;
import d55.m9;
import d72.nw;
import d72.nx;
import d72.pf;
import d72.px;
import d72.rz;
import d98.b50;
import d98.b55;
import d98.bb2;
import d98.bg3;
import d98.c39;
import d98.c58;
import d98.d06;
import d98.d82;
import d98.mm;
import e89.qj;
import f88.p8;
import f88.s3;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ch implements p69.j {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;
    public final /* synthetic */ int CH;
    public final /* synthetic */ Object CJ;
    public final /* synthetic */ Object CK;
    public final /* synthetic */ Object CL;
    public final /* synthetic */ Object CM;
    public final /* synthetic */ Object CN;

    public /* synthetic */ ch(b55 b55Var, b50 b50Var, h70.x xVar, g74.b0 b0Var, k58.bb bbVar, int i, e59.h hVar) {
        this.CF = (byte) 20;
        this.CJ = b55Var;
        this.CK = b50Var;
        this.CL = xVar;
        this.CG = b0Var;
        this.CM = bbVar;
        this.CH = i;
        this.CN = hVar;
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.CF;
        int i = this.CH;
        p51.b2 b2Var = p51.b2.B;
        Object obj3 = this.CN;
        Object obj4 = this.CG;
        Object obj5 = this.CM;
        Object obj6 = this.CL;
        Object obj7 = this.CK;
        Object obj8 = this.CJ;
        Class cls = null;
        int i24 = 0;
        byte b44 = 0;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                ((ck) obj8).B((ArrayList) obj7, (String) obj6, (p69.b) obj4, (p69.b) obj5, (p69.b) obj3, (h9.m) obj, h9.j.C2(i | 1));
                return b2Var;
            case 1:
                ((Integer) obj2).getClass();
                ((rl) obj8).D((ClaudeAppOverlay.ShellPlacedViewer) obj7, (d54.l1) obj6, (p69.b) obj4, (l04.bf) obj5, (k51.bg) obj3, (h9.m) obj, h9.j.C2(i | 1));
                return b2Var;
            case 2:
                ((Integer) obj2).getClass();
                ((m9) obj8).C((h50.h) obj7, (p69.g) obj6, (List) obj4, (h03.b2) obj5, (j6.w) obj3, (h9.m) obj, h9.j.C2(i | 1));
                return b2Var;
            case 3:
                ((Integer) obj2).getClass();
                i13.t.B((d72.g8) obj8, (p80.n) obj7, (p69.b) obj4, (p69.b) obj5, (p69.b) obj3, (j6.w) obj6, (h9.m) obj, h9.j.C2(i | 1));
                return b2Var;
            case 4:
                ((Integer) obj2).getClass();
                d72.dz.B((e2.r) obj8, (d5.cc) obj7, (Boolean) obj6, (i9.d) obj4, (i9.d) obj5, (j6.w) obj3, (h9.m) obj, h9.j.C2(i | 1));
                return b2Var;
            case 5:
                d74.bj bjVar = (d74.bj) obj8;
                ChatArtifactPage chatArtifactPage = (ChatArtifactPage) obj7;
                d77.d dVar = (d77.d) obj6;
                l07.f fVar = (l07.f) obj5;
                p69.b bVar = (p69.b) obj4;
                List list = (List) obj3;
                h9.m mVar = (h9.m) obj;
                if (g51.d.J9(mVar, ((Integer) obj2).intValue())) {
                    h9.bf bfVar = (h9.bf) mVar;
                    boolean zL = bfVar.L(bjVar);
                    Object objBV = bfVar.BV();
                    h9.bs bsVar = h9.l.B;
                    byte b56 = 0;
                    if (zL || objBV == bsVar) {
                        objBV = new d77.m.c(chatArtifactPage.D, p76.v.L(i, p52.v.Q(list)), false);
                        bfVar.CQ(objBV);
                    }
                    d77.h hVarB = d77.k.B((d77.m.c) objBV, chatArtifactPage.B, bjVar, sm.UNSPECIFIED, c70.cp.CHAT_ROUTE, bfVar, 27648);
                    h9.j.L(bfVar, hVarB, (p69.j) g51.r.C(bfVar, bfVar.L(hVarB), new d74.bg(hVarB, b56)));
                    p69.b bVar2 = (p69.b) g51.r.C(bfVar, false, new db((byte) 26));
                    p69.g gVar = (p69.g) g51.r.C(bfVar, false, new d74.b7((byte) 2));
                    p69.b bVar3 = (p69.b) g51.r.C(bfVar, false, new px((byte) 4));
                    p69.b bVar4 = (p69.b) g51.r.C(bfVar, false, new px((byte) 5));
                    p69.b bVar5 = (p69.b) g51.r.C(bfVar, false, new px((byte) 6));
                    Object objBV2 = bfVar.BV();
                    if (objBV2 == bsVar) {
                        objBV2 = new h99.f(null, null, null, null);
                        bfVar.CQ(objBV2);
                    }
                    d77.c5.B(hVarB, bVar2, false, gVar, bVar3, bVar4, bVar5, (h99.f) objBV2, dVar, null, chatArtifactPage, fVar, bVar, (p69.g) g51.r.C(bfVar, false, new d74.b7((byte) 1)), null, null, null, null, null, null, null, null, null, null, bfVar, 823881136, 3072, 0, 16760832);
                } else {
                    ((h9.bf) mVar).C4();
                }
                return b2Var;
            case 6:
                ((Integer) obj2).getClass();
                bg3.F((mm) obj8, (bb2) obj7, (l08.j) obj6, (l08.j) obj3, (p69.b) obj4, (p69.b) obj5, (h9.m) obj, h9.j.C2(i | 1));
                return b2Var;
            case 7:
                ((Integer) obj2).getClass();
                c39.F((p69.b) obj4, (e6.b8) obj8, (k67.k) obj7, (d5.cz) obj6, (j6.w) obj5, (p69.g) obj3, (h9.m) obj, h9.j.C2(i | 1));
                return b2Var;
            case 8:
                ((Integer) obj2).getClass();
                d82.C((d06) obj8, (Set) obj7, (c68.b1) obj6, (p69.b) obj4, (p69.k) obj5, (p69.g) obj3, (h9.m) obj, h9.j.C2(i | 1));
                return b2Var;
            case 9:
                List list2 = (List) obj8;
                c58 c58Var = (c58) obj7;
                g62.c cVar = (g62.c) obj6;
                e52.dw dwVar = (e52.dw) obj4;
                e4.cz czVar = (e4.cz) obj5;
                p23.b8 b8Var = (p23.b8) obj3;
                h9.m mVar2 = (h9.m) obj;
                if (g51.d.J9(mVar2, ((Integer) obj2).intValue())) {
                    d82.K(list2, c58Var, cVar, dwVar, this.CH, czVar, null, b8Var, mVar2, 0);
                } else {
                    ((h9.bf) mVar2).C4();
                }
                return b2Var;
            case 10:
                ((Integer) obj2).getClass();
                nw.P((List) obj8, (String) obj6, (Map) obj7, (p69.g) obj4, (p69.j) obj5, (h14.fw) obj3, (h9.m) obj, h9.j.C2(i | 1));
                return b2Var;
            case 11:
                ((Integer) obj2).getClass();
                pf.B((e05.k) obj8, (e4.cz) obj7, (k61.b8) obj6, (j6.w) obj4, (h13.p) obj5, (h13.n) obj3, (h9.m) obj, h9.j.C2(i | 1));
                return b2Var;
            case 12:
                ((Integer) obj2).getClass();
                e05.s.F((List) obj8, (k51.hp) obj7, (h13.p) obj6, (h13.n) obj4, (e4.cz) obj5, (k61.b8) obj3, j6.s.CF, (h9.m) obj, h9.j.C2(i | 1));
                return b2Var;
            case 13:
                ((Integer) obj2).getClass();
                rz.B0((e07.g) obj8, (g3.w) obj7, (p69.g) obj6, (p69.b) obj4, (p69.b) obj5, (h14.fw) obj3, (h9.m) obj, h9.j.C2(i | 1));
                return b2Var;
            case 14:
                ((Integer) obj2).getClass();
                e29.p.D((e29.x) obj8, (g86.b8) obj7, (g86.bt) obj6, (p69.g) obj4, (j6.w) obj5, (j6.w) obj3, (h9.m) obj, h9.j.C2(i | 1));
                return b2Var;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                ((Integer) obj2).getClass();
                e36.dm.H((c86.b3) obj8, (p69.j) obj7, (String) obj6, (j6.w) obj5, (p90.b8) obj3, (p69.b) obj4, (h9.m) obj, h9.j.C2(i | 1));
                return b2Var;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                List<d14.j> list3 = (List) obj8;
                e36.dt dtVar = (e36.dt) obj7;
                c68.b1 b1Var = (c68.b1) obj6;
                vh vhVar = (vh) obj5;
                p69.b bVar6 = (p69.b) obj4;
                d14.h hVar = (d14.h) obj3;
                h9.m mVar3 = (h9.m) obj;
                if (g51.d.J9(mVar3, ((Integer) obj2).intValue())) {
                    for (d14.j jVar : list3) {
                        d14.b bVar7 = jVar.C;
                        String str = jVar.B;
                        int i39 = this.CH;
                        String strC = e19.cr.C(i39, str);
                        d14.f fVar2 = jVar.C.C;
                        d14.b bVar8 = hVar.D;
                        boolean z = true;
                        if (fVar2 == (bVar8 != null ? bVar8.C : null)) {
                            z = false;
                        }
                        e36.dm.B1(bVar7, i39, dtVar, b1Var, vhVar, null, strC, bVar6, z, mVar3, 0, 32);
                    }
                } else {
                    ((h9.bf) mVar3).C4();
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                ((Integer) obj2).getClass();
                e36.dm.B9((String) obj6, (List) obj8, (p69.b) obj4, (p69.b) obj5, (p69.b) obj3, (p69.b) obj7, (h9.m) obj, h9.j.C2(i | 1));
                return b2Var;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                ((Integer) obj2).getClass();
                e44.k.B((List) obj8, (List) obj7, (f0.d) obj6, (Set) obj5, (j6.w) obj3, (p69.b) obj4, (h9.m) obj, h9.j.C2(i | 1));
                return b2Var;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                ((Integer) obj2).getClass();
                d74.bm.BF((e58.d5) obj8, (mm) obj7, (b50) obj6, (k47.df) obj4, (e58.j) obj5, (e58.b7) obj3, (h9.m) obj, h9.j.C2(i | 1));
                return b2Var;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                b55 b55Var = (b55) obj8;
                k58.bb bbVar = (k58.bb) obj5;
                e59.h hVar2 = (e59.h) obj3;
                l04.cp cpVar = (l04.cp) obj;
                ((Boolean) obj2).getClass();
                b50 b50VarT = b55.T(b55Var, ((b50) obj7).C, null, false, null, false, false, null, false, null, false, null, null, null, null, null, false, com.anthropic.claude.chat.navigation.c.R((h70.x) obj6, (g74.b0) obj4), false, false, 1834974);
                String strC2 = b50VarT.C();
                e54.df dfVar = new e54.df(1, hVar2, cls, "", "0defab6f104f", 0, (byte) 29);
                int i100 = 1;
                Class cls2 = null;
                b50 b50VarH = b50VarT;
                if (com.anthropic.claude.chat.navigation.f.R(cpVar, strC2, dfVar, new e58.c6(i100, hVar2, cls2, "", "c4e0de73b208", i24, b44))) {
                    b50VarH = null;
                }
                if (b50VarH == null) {
                    b50VarH = b55Var.H(b50VarT);
                }
                return com.anthropic.claude.chat.navigation.c.P(bbVar, cpVar, com.anthropic.claude.chat.navigation.c.Q(cpVar, i), new e56.h(b50VarH, (byte) 5), b55Var, new db((byte) 26), new e54.df(i100, hVar2, cls2, "", "601e258b28ff", 1, (byte) 28));
            case 21:
                ((Integer) obj2).getClass();
                ((e58.d2) obj8).J((k58.bb) obj7, (String) obj6, (j6.w) obj5, (p69.b) obj4, (i9.d) obj3, (h9.m) obj, h9.j.C2(i | 1));
                return b2Var;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                ((Integer) obj2).getClass();
                d73.l.L((String) obj6, (String) obj8, (String) obj7, (p69.b) obj4, (p69.b) obj5, (j6.w) obj3, (h9.m) obj, h9.j.C2(i | 1));
                return b2Var;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                ((Integer) obj2).getClass();
                e88.f.D((s3.b) obj8, (List) obj7, (Set) obj6, (p69.b) obj4, (p69.g) obj5, (j6.w) obj3, (h9.m) obj, h9.j.C2(i | 1));
                return b2Var;
            case 24:
                ((Integer) obj2).intValue();
                e90.bt.C((List) obj8, (p8) obj7, (Map) obj6, (List) obj4, (Map) obj5, (j6.w) obj3, (h9.m) obj, h9.j.C2(i | 1));
                return b2Var;
            case 25:
                ((Integer) obj2).getClass();
                e99.b6.B0((e4.b7) obj8, (f91.r) obj7, (e83.h) obj6, (p69.g) obj4, (p69.g) obj5, (e99.dn) obj3, (h9.m) obj, h9.j.C2(i | 1));
                return b2Var;
            case 26:
                ((Integer) obj2).getClass();
                e99.b6.R((f91.bl) obj8, (e55.c9) obj7, (f91.r) obj6, (e99.dn) obj4, (j6.w) obj5, (e55.bv) obj3, (h9.m) obj, h9.j.C2(i | 1));
                return b2Var;
            case 27:
                ((Integer) obj2).intValue();
                nx.BC((String) obj6, (p69.b) obj4, (p69.g) obj8, (p69.b) obj5, (p69.b) obj3, (c68.b1) obj7, (h9.m) obj, h9.j.C2(i | 1));
                return b2Var;
            case 28:
                ((Integer) obj2).getClass();
                f04.d2.C((e57.k) obj8, (qj) obj7, (p69.b) obj4, (p69.g) obj6, (p69.b) obj5, (j6.w) obj3, (h9.m) obj, h9.j.C2(i | 1));
                return b2Var;
            default:
                ((Integer) obj2).getClass();
                d74.x.R((List) obj8, (p69.g) obj7, (p69.g) obj6, (j6.w) obj5, (p69.b) obj4, (j6.w) obj3, (h9.m) obj, h9.j.C2(i | 1));
                return b2Var;
        }
    }

    public /* synthetic */ ch(e57.k kVar, qj qjVar, p69.b bVar, p69.g gVar, p69.b bVar2, j6.w wVar, int i) {
        this.CF = (byte) 28;
        this.CJ = kVar;
        this.CK = qjVar;
        this.CG = bVar;
        this.CL = gVar;
        this.CM = bVar2;
        this.CN = wVar;
        this.CH = i;
    }

    public /* synthetic */ ch(String str, String str2, String str3, p69.b bVar, p69.b bVar2, j6.w wVar, int i) {
        this.CF = (byte) 22;
        this.CL = str;
        this.CJ = str2;
        this.CK = str3;
        this.CG = bVar;
        this.CM = bVar2;
        this.CN = wVar;
        this.CH = i;
    }

    public /* synthetic */ ch(String str, List list, p69.b bVar, p69.b bVar2, p69.b bVar3, p69.b bVar4, int i) {
        this.CF = (byte) 17;
        this.CL = str;
        this.CJ = list;
        this.CG = bVar;
        this.CM = bVar2;
        this.CN = bVar3;
        this.CK = bVar4;
        this.CH = i;
    }

    public /* synthetic */ ch(String str, p69.b bVar, p69.g gVar, p69.b bVar2, p69.b bVar3, c68.b1 b1Var, int i) {
        this.CF = (byte) 27;
        this.CL = str;
        this.CG = bVar;
        this.CJ = gVar;
        this.CM = bVar2;
        this.CN = bVar3;
        this.CK = b1Var;
        this.CH = i;
    }

    public /* synthetic */ ch(List list, int i, e36.dt dtVar, c68.b1 b1Var, vh vhVar, p69.b bVar, d14.h hVar) {
        this.CF = (byte) 16;
        this.CJ = list;
        this.CH = i;
        this.CK = dtVar;
        this.CL = b1Var;
        this.CM = vhVar;
        this.CG = bVar;
        this.CN = hVar;
    }

    public /* synthetic */ ch(List list, c58 c58Var, g62.c cVar, e52.dw dwVar, int i, e4.cz czVar, p23.b8 b8Var) {
        this.CF = (byte) 9;
        this.CJ = list;
        this.CK = c58Var;
        this.CL = cVar;
        this.CG = dwVar;
        this.CH = i;
        this.CM = czVar;
        this.CN = b8Var;
    }

    public /* synthetic */ ch(List list, String str, Map map, p69.g gVar, p69.j jVar, h14.fw fwVar, int i) {
        this.CF = (byte) 10;
        this.CJ = list;
        this.CL = str;
        this.CK = map;
        this.CG = gVar;
        this.CM = jVar;
        this.CN = fwVar;
        this.CH = i;
    }

    public /* synthetic */ ch(List list, k51.hp hpVar, h13.p pVar, h13.n nVar, e4.cz czVar, k61.b8 b8Var, int i) {
        this.CF = (byte) 12;
        this.CJ = list;
        this.CK = hpVar;
        this.CL = pVar;
        this.CG = nVar;
        this.CM = czVar;
        this.CN = b8Var;
        this.CH = i;
    }

    public /* synthetic */ ch(d72.g8 g8Var, p80.n nVar, p69.b bVar, p69.b bVar2, p69.b bVar3, j6.w wVar, int i) {
        this.CF = (byte) 3;
        this.CJ = g8Var;
        this.CK = nVar;
        this.CG = bVar;
        this.CM = bVar2;
        this.CN = bVar3;
        this.CL = wVar;
        this.CH = i;
    }

    public /* synthetic */ ch(d74.bj bjVar, ChatArtifactPage chatArtifactPage, d77.d dVar, l07.f fVar, p69.b bVar, int i, List list) {
        this.CF = (byte) 5;
        this.CJ = bjVar;
        this.CK = chatArtifactPage;
        this.CL = dVar;
        this.CM = fVar;
        this.CG = bVar;
        this.CH = i;
        this.CN = list;
    }

    public /* synthetic */ ch(mm mmVar, bb2 bb2Var, l08.j jVar, l08.j jVar2, p69.b bVar, p69.b bVar2, int i) {
        this.CF = (byte) 6;
        this.CJ = mmVar;
        this.CK = bb2Var;
        this.CL = jVar;
        this.CN = jVar2;
        this.CG = bVar;
        this.CM = bVar2;
        this.CH = i;
    }

    public /* synthetic */ ch(p69.b bVar, e6.b8 b8Var, k67.k kVar, d5.cz czVar, j6.w wVar, p69.g gVar, int i) {
        this.CF = (byte) 7;
        this.CG = bVar;
        this.CJ = b8Var;
        this.CK = kVar;
        this.CL = czVar;
        this.CM = wVar;
        this.CN = gVar;
        this.CH = i;
    }

    public /* synthetic */ ch(byte b, int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        this.CF = b;
        this.CJ = obj;
        this.CK = obj2;
        this.CL = obj3;
        this.CG = obj4;
        this.CM = obj5;
        this.CN = obj6;
        this.CH = i;
    }

    public /* synthetic */ ch(Object obj, Object obj2, Object obj3, j6.w wVar, p69.b bVar, Object obj4, int i, byte b) {
        this.CF = b;
        this.CJ = obj;
        this.CK = obj2;
        this.CL = obj3;
        this.CM = wVar;
        this.CG = bVar;
        this.CN = obj4;
        this.CH = i;
    }

    public /* synthetic */ ch(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, p69.b bVar, int i, byte b) {
        this.CF = b;
        this.CJ = obj;
        this.CK = obj2;
        this.CL = obj3;
        this.CM = obj4;
        this.CN = obj5;
        this.CG = bVar;
        this.CH = i;
    }
}
