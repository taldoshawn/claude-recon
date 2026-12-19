package d37;

import com.anthropic.claude.app.ClaudeAppOverlay;
import com.anthropic.claude.app.main.MainAppScreens;
import com.anthropic.claude.artifact.navigation.ArtifactDetailPage;
import d55.m9;
import d71.nn;
import d72.s4;
import h75.lp;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class bg implements p69.j {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;
    public final /* synthetic */ int CH;
    public final /* synthetic */ Object CJ;
    public final /* synthetic */ Object CK;
    public final /* synthetic */ Object CL;

    public /* synthetic */ bg(c97.c cVar, String str, ArrayList arrayList, int i, p69.g gVar) {
        this.CF = (byte) 8;
        this.CJ = cVar;
        this.CG = str;
        this.CK = arrayList;
        this.CH = i;
        this.CL = gVar;
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.CF;
        Object obj3 = this.CK;
        p51.b2 b2Var = p51.b2.B;
        int i = this.CH;
        Object obj4 = this.CL;
        Object obj5 = this.CG;
        Object obj6 = this.CJ;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                com.anthropic.claude.app.g.B((ClaudeAppOverlay.AuthenticatedWeb) obj6, (p69.b) obj5, (p69.j) obj3, (p69.j) obj4, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                ((ck) obj6).F((g90.g1) obj3, (p69.b) obj5, (p69.g) obj4, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                ((ck) obj6).C((String) obj3, (p69.b) obj5, (p69.b) obj4, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                com.anthropic.claude.app.b8.B((ClaudeAppOverlay.ZazzyCanyon) obj6, (p69.b) obj5, (n) obj3, (g66.bg) obj4, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 4:
                ((Integer) obj2).getClass();
                d45.cf.L((d45.ch) obj6, (d45.bh) obj3, (p69.b) obj5, (j6.w) obj4, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 5:
                ((Integer) obj2).getClass();
                com.anthropic.claude.app.main.h.C((MainAppScreens.LoggedIn) obj6, (l08.j) obj5, (lp) obj3, (j6.w) obj4, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 6:
                ((Integer) obj2).getClass();
                d47.q.B((g16.b2) obj6, (g53.m) obj5, this.CK, (i9.d) obj4, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 7:
                ((Integer) obj2).getClass();
                d50.bs.B((i70.cq) obj6, (p69.b) obj5, (p69.b) obj3, (c68.b1) obj4, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 8:
                c97.c cVar = (c97.c) obj6;
                String str = (String) obj5;
                ArrayList arrayList = (ArrayList) obj3;
                p69.g gVar = (p69.g) obj4;
                h9.m mVar = (h9.m) obj;
                if (!g51.d.J9(mVar, ((Integer) obj2).intValue())) {
                    ((h9.bf) mVar).C4();
                } else {
                    String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141815, mVar);
                    String strBH = k33.b1.BH(cVar.C);
                    if (strBH == null) {
                        strBH = "";
                    }
                    String strT = g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f141816, new Object[]{strBH}, mVar);
                    boolean zEquals = str != null ? str.equals(cVar.B) : false;
                    boolean z = str == null;
                    g86.b7 b7Var = g86.b7.H;
                    j6.w wVarL = k51.c0.L(j6.s.CF, (k51.bz) arrayList.get(i), mVar, 6);
                    h9.bf bfVar = (h9.bf) mVar;
                    g86.ds.B(strS, zEquals, wVarL, z, null, g86.bn.CH, b7Var, strT, null, null, 0, null, null, false, (p69.b) g51.r.C(bfVar, bfVar.L(gVar) | bfVar.L(cVar), new d50.bq(gVar, cVar, (byte) 10)), bfVar, 1769472, 0, 32400);
                }
                break;
            case 9:
                ((Integer) obj2).getClass();
                b96.b.K((d56.x) obj6, (p69.b) obj5, (j6.w) obj3, (j6.w) obj4, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 10:
                ((Integer) obj2).intValue();
                d54.kl.H((String) obj6, (p69.b) obj5, (p69.b) obj3, (p69.b) obj4, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 11:
                ((Integer) obj2).getClass();
                ((d55.c) obj6).B((k58.bb) obj5, (j6.w) obj3, (i9.d) obj4, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 12:
                ((Integer) obj2).getClass();
                ((d55.v) obj6).B((k58.bb) obj5, (j6.w) obj3, (i9.d) obj4, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 13:
                ((Integer) obj2).getClass();
                ((d55.b3) obj6).B((k58.bb) obj5, (String) obj3, (j6.w) obj4, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 14:
                ((Integer) obj2).getClass();
                ((m9) obj6).D((k51.bz) obj5, (j6.w) obj3, (i9.d) obj4, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                ((Integer) obj2).getClass();
                j82.g.B((d60.g) obj6, (p69.b) obj5, (p69.b) obj3, (j6.w) obj4, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                ((Integer) obj2).getClass();
                io.sentry.config.b.C((d64.b) obj6, (d64.cv) obj5, (d64.c) obj3, (p80.n) obj4, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                ((Integer) obj2).getClass();
                d68.g2.F((d68.hb) obj6, (d71.q) obj3, (p69.b) obj5, (j6.w) obj4, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                ((Integer) obj2).getClass();
                com.anthropic.claude.artifact.frame.ui.p.C((d69.fq) obj6, (d64.df) obj5, (d69.g1) obj3, (com.anthropic.claude.artifact.frame.ui.q) obj4, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                ((Integer) obj2).getClass();
                d71.hw.K((d71.q) obj6, (nn) obj5, (j6.w) obj3, (i9.d) obj4, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                ((Integer) obj2).getClass();
                d71.g3.K((d68.hb) obj6, (d68.gm) obj4, (p69.b) obj5, (p69.j) obj3, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 21:
                ((Integer) obj2).getClass();
                d71.g3.X((d68.l1) obj6, (d68.hb) obj3, (d71.q) obj4, (p69.b) obj5, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                ((Integer) obj2).getClass();
                d71.g3.B6((d68.hb) obj6, (d68.gm) obj5, (Set) obj3, (i9.d) obj4, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                ((Integer) obj2).getClass();
                i13.t.C((e7.b9) obj6, (e4.cz) obj5, (j6.w) obj3, (p69.g) obj4, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 24:
                ((Integer) obj2).getClass();
                d72.nn.B((List) obj6, (p69.g) obj5, (e4.cz) obj3, (j6.w) obj4, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 25:
                ((Integer) obj2).getClass();
                ((s4) obj6).B((String) obj3, (String) obj4, (p69.b) obj5, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 26:
                ((Integer) obj2).getClass();
                h47.d.B((k58.bb) obj6, (ArtifactDetailPage) obj5, (i9.d) obj3, (j6.w) obj4, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 27:
                ((Integer) obj2).getClass();
                d74.t.C((k58.bb) obj6, (j6.w) obj5, (k47.df) obj3, (p69.g) obj4, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 28:
                ((Integer) obj2).getClass();
                d75.j.G((n4.l) obj6, (n4.bs) obj5, (j6.w) obj3, (o6.t) obj4, (h9.m) obj, h9.j.C2(i | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                d75.j.D((d73.n) obj6, (p69.b) obj5, (j6.w) obj3, (g95.b) obj4, (h9.m) obj, h9.j.C2(i | 1));
                break;
        }
        return b2Var;
    }

    public /* synthetic */ bg(d68.hb hbVar, d68.gm gmVar, p69.b bVar, p69.j jVar, int i) {
        this.CF = (byte) 20;
        this.CJ = hbVar;
        this.CL = gmVar;
        this.CG = bVar;
        this.CK = jVar;
        this.CH = i;
    }

    public /* synthetic */ bg(Object obj, Object obj2, Object obj3, Object obj4, int i, byte b) {
        this.CF = b;
        this.CJ = obj;
        this.CG = obj2;
        this.CK = obj3;
        this.CL = obj4;
        this.CH = i;
    }

    public /* synthetic */ bg(Object obj, Object obj2, Object obj3, p69.b bVar, int i, byte b) {
        this.CF = b;
        this.CJ = obj;
        this.CK = obj2;
        this.CL = obj3;
        this.CG = bVar;
        this.CH = i;
    }

    public /* synthetic */ bg(Object obj, Object obj2, p69.b bVar, Object obj3, int i, byte b) {
        this.CF = b;
        this.CJ = obj;
        this.CK = obj2;
        this.CG = bVar;
        this.CL = obj3;
        this.CH = i;
    }
}
