package f92;

import android.app.NotificationManager;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.Window;
import com.anthropic.claude.deeplink.DeepLinkActivity;
import com.anthropic.claude.firebase.fcm.AnthropicFirebaseMessagingService;
import d98.d03;
import d98.nv;
import f16.db4;
import f36.x6;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class gt implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;
    public final /* synthetic */ Object CH;

    public /* synthetic */ gt(Object obj, Object obj2, byte b) {
        this.CF = b;
        this.CG = obj;
        this.CH = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:135:0x0374  */
    @Override // p69.b
    public final Object invoke() {
        p25.ck ckVar;
        g02.f fVar;
        f91.bl blVar;
        String strBP;
        long jB2;
        long j;
        f4.d6 d6VarG;
        f4.cf cfVar;
        n4.l lVar;
        Intent intentM;
        long jC = 9205357640488583168L;
        boolean z = false;
        int i = 0;
        z = false;
        byte b = 1;
        switch (this.CF) {
            case 0:
                return (Boolean) ((cj) ((l88.cr) this.CG).CG).H.BC.invoke(Boolean.valueOf(((f88.f1) this.CH).B2.B6));
            case 1:
                ((f93.f) this.CG).D.invoke(new k32.d5(((d03) this.CH).B));
                return p51.b2.B;
            case 2:
                f94.bc_ bc_Var = (f94.bc_) this.CG;
                bc_Var.KN.C(new c17.b9(b, ((Number) ((nv) bc_Var.K2.CG).invoke()).longValue(), (String) this.CH));
                return p51.b2.B;
            case 3:
                ((m4.dm) this.CG).B(((f99.d) this.CH).D);
                return p51.b2.B;
            case 4:
                l4.c cVar = (l4.c) this.CG;
                k56.h5 h5Var = (k56.h5) this.CH;
                if (cVar.B() == 2 && (h5Var == null || h5Var.C == null)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 5:
                g00.c3 c3VarF = ((g00.c9) this.CG).C.F.F((String) this.CH);
                if (c3VarF != null) {
                    return c3VarF.D();
                }
                return null;
            case 6:
                return Boolean.valueOf(((g00.c9) this.CG).F != ((p90.c7) this.CH));
            case 7:
                ((p69.g) this.CG).invoke(((g01.b2) this.CH).B);
                return p51.b2.B;
            case 8:
                return (Map) ((Map) ((g01.b3) this.CG).B.invoke()).get((j18.h9) this.CH);
            case 9:
                g02.r rVar = (g02.r) this.CG;
                g02.cj cjVar = (g02.cj) this.CH;
                g02.bf bfVar = rVar.D;
                g02.b bVar = cjVar.R;
                d0.b4 b4Var = bfVar.K;
                if (bVar == null || (ckVar = (p25.ck) b4Var.F(bVar)) == null) {
                    ckVar = new p25.ck(0);
                    if (bVar != null) {
                        b4Var.G(bVar, ckVar);
                    }
                }
                return ckVar;
            case 10:
                g02.r rVar2 = (g02.r) this.CG;
                g02.h hVar = (g02.h) this.CH;
                g02.bf bfVar2 = rVar2.D;
                g02.b bVar2 = hVar.K;
                d0.b4 b4Var2 = bfVar2.J;
                if (bVar2 == null || (fVar = (g02.f) b4Var2.F(bVar2)) == null) {
                    fVar = new g02.f(0);
                    if (bVar2 != null) {
                        b4Var2.G(bVar2, fVar);
                    }
                }
                return fVar;
            case 11:
                g02.r rVar3 = (g02.r) this.CG;
                g02.h hVar2 = (g02.h) ((h9.c6) this.CH).getValue();
                f91.b6 b6Var = rVar3.B;
                if (hVar2.K == null) {
                    blVar = null;
                } else {
                    f91.bq bqVar = b6Var.L;
                    if (bqVar instanceof f91.bl) {
                        blVar = (f91.bl) bqVar;
                    } else {
                        blVar = null;
                    }
                }
                f91.d6 d6VarD = blVar != null ? blVar.D() : null;
                f91.d2 d2Var = d6VarD instanceof f91.d2 ? (f91.d2) d6VarD : null;
                return (d2Var == null || (strBP = p23.s.BP(g02.b8.J(d2Var.CF, blVar.C().CJ ^ true))) == null) ? p23.s.BP((String) hVar2.F.CF) : strBP;
            case 12:
                return Long.valueOf(((Number) ((p69.g) this.CG).invoke(((g02.r) this.CH).B)).longValue());
            case 13:
                ((g03.n) ((g03.q) this.CG)).CF.invoke(((g03.b) this.CH).JX, g03.m.CF);
                return p51.b2.B;
            case 14:
                return ((ContentResolver) ((m06.d) this.CG).CH).getType((Uri) this.CH);
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                ((Context) this.CG).unregisterReceiver((g36.f) this.CH);
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                g5.b7 b7Var = (g5.b7) this.CG;
                g4.cl clVar = (g4.cl) this.CH;
                if (!b7Var.K) {
                    d5.bs bsVar = clVar.KJ;
                    if (bsVar.K2) {
                        bsVar.K9.FX(7);
                    }
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                AnthropicFirebaseMessagingService anthropicFirebaseMessagingService = (AnthropicFirebaseMessagingService) this.CG;
                db4 db4Var = (db4) this.CH;
                NotificationManager notificationManager = (NotificationManager) anthropicFirebaseMessagingService.getSystemService(NotificationManager.class);
                if (notificationManager == null) {
                    return null;
                }
                g42.b6 b6Var2 = g42.b6.B;
                ArrayList arrayListQ = g42.b6.Q(g42.b6.B8(notificationManager), (String) db4Var.CF);
                ArrayList arrayList = new ArrayList();
                int size = arrayListQ.size();
                int i24 = 0;
                while (i24 < size) {
                    Object obj = arrayListQ.get(i24);
                    i24++;
                    if (p52.b2.BQ((Set) db4Var.CH, ((g42.b0) obj).K9)) {
                        arrayList.add(obj);
                    }
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                boolean z8 = !arrayList.isEmpty();
                ArrayList arrayList2 = new ArrayList();
                int size2 = arrayList.size();
                while (i < size2) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    Object obj3 = g42.bd.B;
                    g42.br brVarL = g42.bd.L(anthropicFirebaseMessagingService, ((g42.b0) obj2).JX, linkedHashSet);
                    if (brVarL != null) {
                        arrayList2.add(brVarL);
                    }
                }
                return new g42.z(arrayList2, z8);
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                try {
                    ((Window) this.CG).removeOnFrameMetricsAvailableListener((g45.bj) this.CH);
                    break;
                } catch (Throwable unused) {
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                g67.h hVar3 = (g67.h) this.CG;
                hVar3.G = g67.h.B2(hVar3.K(), (p69.g) this.CH);
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                ((g67.h) this.CG).J.remove((g67.d) this.CH);
                return p51.b2.B;
            case 21:
                ((p70.b7) this.CG).CF = m3.d.F((g7.j) this.CH, m1.d0.B);
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                ((m00.w) this.CH).C(p52.bc_.CF, new x6(new f93.d(0, (CountDownLatch) this.CG, null, "", "9d1381f003fe", 0, (byte) 20), (byte) 6));
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                g8.bx bxVar = (g8.bx) this.CG;
                long j30 = ((o6.q) ((h9.c6) this.CH).getValue()).B;
                g8.b3 b3VarR = bxVar.R();
                if (b3VarR == null) {
                    jB2 = k63.n.B2(9205357640488583168L, bxVar);
                } else {
                    f4.bz bzVarN = bxVar.N();
                    int i39 = bzVarN == null ? -1 : g8.bz.B[bzVarN.ordinal()];
                    if (i39 != -1) {
                        if (i39 == 1) {
                            jC = g8.c0.C(bxVar, j30, b3VarR.B);
                        } else {
                            if (i39 != 2) {
                                if (i39 != 3) {
                                    o80.k.X();
                                    return null;
                                }
                                p99.d.Q("SelectionContainer does not support cursor");
                                return null;
                            }
                            jC = g8.c0.C(bxVar, j30, b3VarR.C);
                        }
                    }
                    jB2 = k63.n.B2(jC, bxVar);
                }
                return new k2.d(jB2);
            case 24:
                g8.cq cqVar = (g8.cq) this.CG;
                long j60 = ((o6.q) ((h9.c6) this.CH).getValue()).B;
                k2.d dVarR = cqVar.R();
                if (dVarR != null) {
                    long j68 = dVarR.B;
                    n4.l lVarW = cqVar.W();
                    if (lVarW != null && lVarW.CG.length() != 0) {
                        f4.bz bzVar = (f4.bz) cqVar.X.getValue();
                        int i100 = bzVar == null ? -1 : g8.cs.B[bzVar.ordinal()];
                        if (i100 != -1) {
                            if (i100 == 1 || i100 == 2) {
                                long j90 = cqVar.X().C;
                                int i101 = n4.br.D;
                                j = j90 >> 32;
                            } else {
                                if (i100 != 3) {
                                    o80.k.X();
                                    return null;
                                }
                                long j100 = cqVar.X().C;
                                int i102 = n4.br.D;
                                j = j100 & 4294967295L;
                            }
                            int i103 = (int) j;
                            f4.cf cfVar2 = cqVar.F;
                            if (cfVar2 != null && (d6VarG = cfVar2.G()) != null && (cfVar = cqVar.F) != null && (lVar = (n4.l) cfVar.B.G) != null) {
                                int iK = p76.v.K(cqVar.C.S(i103), 0, lVar.CG.length());
                                float fIntBitsToFloat = Float.intBitsToFloat((int) (d6VarG.F(j68) >> 32));
                                n4.bn bnVar = d6VarG.B;
                                n4.w wVar = bnVar.C;
                                int iF = wVar.F(iK);
                                float fK = bnVar.K(iF);
                                float fL = bnVar.L(iF);
                                float fJ = p76.v.J(fIntBitsToFloat, Math.min(fK, fL), Math.max(fK, fL));
                                if (o6.q.C(j60, 0L) || Math.abs(fIntBitsToFloat - fJ) <= ((int) (j60 >> 32)) / 2) {
                                    float fH = wVar.H(iF);
                                    jC = (((long) Float.floatToRawIntBits(((wVar.C(iF) - fH) / 2.0f) + fH)) & 4294967295L) | (((long) Float.floatToRawIntBits(fJ)) << 32);
                                }
                            }
                        }
                    }
                }
                return new k2.d(jC);
            case 25:
                DeepLinkActivity deepLinkActivity = (DeepLinkActivity) this.CG;
                g81.g gVar = (g81.g) this.CH;
                int i104 = DeepLinkActivity.K1;
                Intent intent = deepLinkActivity.getIntent();
                intent.getClass();
                ComponentName component = intent.getComponent();
                if (p70.q.H(component != null ? component.getClassName() : null, "com.anthropic.claude.deeplink.OpenWithClaude")) {
                    i02.dl dlVar = gVar.D;
                    if (dlVar == null) {
                        p99.d.Q("Required value was null.");
                        return null;
                    }
                    intentM = deepLinkActivity.N(dlVar);
                } else {
                    intentM = deepLinkActivity.M();
                }
                deepLinkActivity.B6(intentM, gVar.C);
                deepLinkActivity.R();
                return p51.b2.B;
            case 26:
                DeepLinkActivity deepLinkActivity2 = (DeepLinkActivity) this.CG;
                Intent intent2 = (Intent) this.CH;
                int i105 = DeepLinkActivity.K1;
                return Boolean.valueOf(deepLinkActivity2.Z(intent2));
            case 27:
                g82.b2 b2Var = (g82.b2) this.CG;
                l4.c cVar2 = (l4.c) this.CH;
                Boolean bool = (Boolean) b2Var.H.getValue();
                bool.booleanValue();
                return new p51.q(bool, b2Var.C.F.getValue(), new l4.b(cVar2.B()));
            case 28:
                k67.d4 d4Var = (k67.d4) this.CG;
                h9.c6 c6Var = (h9.c6) this.CH;
                Set set = g82.fl.B;
                return Boolean.valueOf(!((Boolean) c6Var.getValue()).booleanValue() || ((h9.cf) d4Var.C.CG).N() > 0 || ((h9.cf) d4Var.F.CG).N() > 0);
            default:
                k56.br brVar = (k56.br) this.CG;
                p69.b bVar3 = (p69.b) this.CH;
                if (k56.bs.G(brVar)) {
                    bVar3.invoke();
                }
                return p51.b2.B;
        }
    }
}
