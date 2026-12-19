package f92;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.anthropic.claude.firebase.fcm.AnthropicFirebaseMessagingService;
import d54.v7;
import d55.hc;
import d89.kg;
import f16.db4;
import f34.tv;
import f60.hf;
import f88.hn;
import f88.hr;
import f88.j4;
import f88.j6;
import f88.jf;
import f88.kl;
import f88.kt;
import f88.lj;
import f88.ln;
import f88.ls;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import k09.p1;
import k09.p2;
import k09.p4;
import k09.p5;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class fc implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;
    public final /* synthetic */ Object CH;

    public /* synthetic */ fc(f94.bc_ bc_Var, String str, d27.g gVar) {
        this.CF = (byte) 4;
        this.CG = str;
        this.CH = gVar;
    }

    /* JADX WARN: Code duplicated, block: B:255:0x05ff  */
    /* JADX WARN: Code duplicated, block: B:75:0x021f  */
    /* JADX WARN: Code duplicated, block: B:93:0x027c  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p69.g
    public final Object invoke(Object obj) {
        d08.c9 c9Var;
        boolean z;
        f94.c cVarFQ;
        p25.ck ckVar;
        g02.f fVar;
        Object lVar;
        boolean z8;
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        Object obj2 = this.CH;
        Object obj3 = this.CG;
        byte b44 = 15;
        p69.b bVar = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        byte b56 = 0;
        byte b78 = 4;
        int i = 0;
        switch (b) {
            case 0:
                fd fdVar = (fd) obj3;
                HashSet hashSet = (HashSet) obj2;
                dl dlVar = (dl) obj;
                if (dlVar != null && p70.q.H(((gf) fdVar.CG).F3(), hashSet)) {
                    ((gf) fdVar.CG).M.setValue(p52.bc_.CF);
                    ((cj) fdVar.CF).C(new f60.dk(dlVar.C()));
                }
                return b2Var;
            case 1:
                kt ktVar = (kt) obj;
                return !p70.q.H(ktVar.CG.B, (String) obj3) ? ktVar.CN : (ls) obj2;
            case 2:
                hr hrVar = (hr) obj3;
                j6 j6Var = (j6) obj2;
                g04.bf bfVar = (g04.bf) obj;
                bfVar.B();
                f94.cl clVar = (f94.cl) bfVar.C;
                h9.cj cjVar = clVar.G;
                h9.cj cjVar2 = clVar.T;
                h9.cj cjVar3 = clVar.S;
                hn hnVar = (hn) cjVar.getValue();
                String str = hnVar != null ? hnVar.B : null;
                hn hnVar2 = (hn) hrVar;
                boolean zEquals = str != null ? str.equals(hnVar2.B) : false;
                g04.bd bdVar = g04.bd.KJ;
                if (!zEquals) {
                    bfVar.C(bdVar);
                    throw null;
                }
                k32.cj cjVar4 = (k32.cj) cjVar3.getValue();
                String str2 = cjVar4 != null ? cjVar4.B : null;
                if ((str2 != null ? str2.equals(hnVar2.B) : false) && ((jf) cjVar2.getValue()) == null) {
                    bfVar.C(bdVar);
                    throw null;
                }
                String str3 = hnVar2.B;
                cjVar3.setValue(str3 != null ? new k32.cj(str3) : null);
                cjVar2.setValue(null);
                p5 p5VarMQ = j6Var.MQ();
                if (p5VarMQ instanceof p1) {
                    c9Var = ((p1) p5VarMQ).B;
                } else {
                    if (!(p5VarMQ instanceof p2) && !p70.q.H(p5VarMQ, p4.CH)) {
                        o80.k.X();
                        return null;
                    }
                    c9Var = null;
                }
                String str4 = hnVar2.B;
                String str5 = hnVar2.K;
                if (hnVar2.B45()) {
                    j4 j4Var = !(j6Var instanceof j4) ? null : (j4) j6Var;
                    if (j4Var != null) {
                        z = j4Var.F;
                    }
                }
                bfVar.D(new f94.c4(str4, str4, str5, c9Var, z));
                return b2Var;
            case 3:
                f94.bc_ bc_Var = (f94.bc_) obj3;
                g04.bf bfVar2 = (g04.bf) obj;
                String str6 = ((f94.bq) ((f94.bm) obj2)).B;
                bfVar2.B();
                f94.cl clVar2 = (f94.cl) bfVar2.C;
                k32.fm fmVar = (k32.fm) clVar2.P.getValue();
                String strG = fmVar != null ? fmVar.G() : null;
                if (strG != null ? p70.q.H(strG, str6) : false) {
                    bc_Var.CT("tool approval kept through the drop timed out", g04.b.BC("toolUseId", str6 != null ? new g59.m(str6) : null));
                    f04.dp.M(clVar2, g04.v.CH);
                }
                return b2Var;
            case 4:
                g04.bf bfVar3 = (g04.bf) obj;
                bfVar3.B();
                ((f94.cl) bfVar3.C).BS(new d56.b3(((d27.g) obj2) instanceof d27.f, (String) obj3, (byte) 24));
                return b2Var;
            case 5:
                String str7 = (String) obj3;
                c91.bg bgVar = (c91.bg) obj2;
                f88.dx dxVar = (f88.dx) obj;
                kl klVar = dxVar.D;
                lj ljVar = (lj) klVar.K.get(new k32.dx(str7));
                return ljVar != null ? f88.dx.B(dxVar, null, null, kl.B(klVar, null, null, null, null, null, null, null, klVar.K.BB(new k32.dx(str7), lj.B38(ljVar, bgVar, false, false, 30)), 127), null, 11) : dxVar;
            case 6:
                f94.bc_ bc_Var2 = (f94.bc_) obj3;
                hf hfVar = (hf) obj2;
                g04.bf bfVar4 = (g04.bf) obj;
                bfVar4.B();
                f94.cl clVar3 = (f94.cl) bfVar4.C;
                bfVar4.B();
                g04.b3 b3Var = bfVar4.F;
                g04.f fVar2 = clVar3.B;
                if (fVar2.CP() instanceof f60.fs) {
                    bfVar4.C(g04.bd.CH);
                    throw null;
                }
                if (fVar2.CP() instanceof f60.fq) {
                    bfVar4.C(g04.bd.CG);
                    throw null;
                }
                hf hfVar2 = f89.p.P(clVar3, hfVar, g04.b0.CG).B;
                f94.r rVarG = clVar3.G();
                f94.p pVar = rVarG instanceof f94.p ? (f94.p) rVarG : null;
                String str8 = null;
                if (pVar != null && (cVarFQ = pVar.FQ()) != null) {
                    str8 = cVarFQ.B;
                }
                if (str8 != null ? p70.q.H(hfVar2.FJ(), str8) : false) {
                    bfVar4.C(g04.bd.CJ);
                    throw null;
                }
                f60.hb hbVarS = f60.gz.S(clVar3.BL(), hfVar2, ((Boolean) clVar3.Z.getValue()).booleanValue());
                String str9 = fVar2.D8().C;
                f94.r rVarG2 = clVar3.G();
                if (rVarG2 instanceof f94.m) {
                    f07.bv.C6(clVar3, b3Var.B);
                } else if (rVarG2 instanceof f94.q) {
                    long j = b3Var.B;
                    f94.c cVar = ((f94.q) rVarG2).CF;
                    g04.b8.D(clVar3, ln.CH, j, cVar.F);
                    if (!cVar.G) {
                        bc_Var2.CX(bfVar4, f96.b.CH);
                    }
                    bc_Var2.D2(bfVar4);
                } else {
                    if (!p70.q.H(rVarG2, f94.n.CH)) {
                        o80.k.X();
                        return null;
                    }
                    if (f07.bv.CB(clVar3) != null) {
                        f07.bv.C6(clVar3, b3Var.B);
                    }
                }
                f89.p.B7(clVar3, hfVar2, b3Var, false, 12);
                f60.g5 g5VarBD = f04.fx.BD(hfVar2.CG());
                if (g5VarBD != null && !hfVar2.CG().N().Q) {
                    clVar3.L.setValue(k26.h.R(clVar3.BR(), new k32.fc(g5VarBD.D)));
                }
                if (str9 != null) {
                    f04.fh.B3(clVar3, str9);
                }
                if (p70.q.H(fVar2.CP(), f60.ft.CH)) {
                    clVar3.P(new f60.fr(null, false));
                }
                String strFJ = hfVar2.FJ();
                String str10 = hfVar2.CG().N().B;
                String strD = bc_Var2.K3.B().D();
                clVar3.R(new f94.m(new f94.c(strFJ, str10, strD, null, false, false, false), false, false, false));
                bfVar4.D(f94.bj.CH);
                ((p93.d1) bc_Var2.KV.N).R(null, Boolean.FALSE);
                f95.p.D(bfVar4, 3);
                bfVar4.D(new f94.bv(hfVar2, hbVarS, strD));
                return b2Var;
            case 7:
                m1.d1.B5((m1.d1) obj, (m1.d2) obj3, 0, 0, ((g00.k) obj2).K4, 4);
                return b2Var;
            case 8:
                g00.z zVar = (g00.z) obj3;
                int iD = ((g00.bs) obj2).B3 - p72.c.D(((Float) obj).floatValue());
                g00.c9 c9Var2 = zVar.L;
                if (c9Var2 != null) {
                    k61.cm cmVar = c9Var2.G;
                    if (cmVar == null || !c9Var2.B.BP(cmVar.B)) {
                        cmVar = null;
                    }
                    c9Var2.G = cmVar;
                }
                zVar.C.B3 = iD;
                zVar.B8();
                return b2Var;
            case 9:
                g00.c3 c3Var = (g00.c3) obj2;
                g00.z zVar2 = ((g00.c0) obj3).B;
                boolean zB = ((k1.b6) obj).B();
                g00.bs bsVar = zVar2.C;
                if (zB || zVar2.B5 == c3Var) {
                    if (!zB) {
                        c3Var = null;
                    }
                    zVar2.B5 = c3Var;
                    zVar2.CK = null;
                    b05.b6 b6Var = bsVar.C;
                    String str11 = c3Var != null ? c3Var.C : null;
                    e99.bq bqVar = ((e99.t) b6Var.CG).H;
                    bqVar.G = str11 != null ? bqVar.B.G.B6(str11) : null;
                    if (bsVar.C4()) {
                        zVar2.B8();
                    }
                }
                return b2Var;
            case 10:
                g00.c9 c9Var3 = (g00.c9) obj3;
                if (c9Var3.F == ((p90.c7) obj2)) {
                    c9Var3.H = null;
                    c9Var3.C.B4.setValue(null);
                }
                return b2Var;
            case 11:
                k3.bx bxVar = (k3.bx) obj;
                bxVar.B1((k3.c1) obj3);
                bxVar.H(!((Boolean) ((g01.b1) obj2).K.getValue()).booleanValue());
                return b2Var;
            case 12:
                return ((g02.g) obj3).B((String) obj2, (k39.br) obj);
            case 13:
                int iIntValue = ((Integer) obj).intValue();
                g02.bf bfVar5 = ((g02.r) obj3).D;
                g02.b bVar2 = ((g02.cj) obj2).R;
                d0.b4 b4Var = bfVar5.K;
                if (bVar2 == null || (ckVar = (p25.ck) b4Var.F(bVar2)) == null) {
                    ckVar = new p25.ck(iIntValue);
                    if (bVar2 != null) {
                        b4Var.G(bVar2, ckVar);
                    }
                }
                return ckVar;
            case 14:
                int iIntValue2 = ((Integer) obj).intValue();
                g02.bf bfVar6 = ((g02.r) obj3).D;
                g02.b bVar3 = ((g02.h) obj2).K;
                d0.b4 b4Var2 = bfVar6.J;
                if (bVar3 == null || (fVar = (g02.f) b4Var2.F(bVar3)) == null) {
                    fVar = new g02.f(iIntValue2);
                    if (bVar3 != null) {
                        b4Var2.G(bVar3, fVar);
                    }
                }
                return fVar;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                g02.cc ccVar = (g02.cc) obj3;
                m1.d2 d2Var = (m1.d2) obj2;
                m1.d1 d1Var = (m1.d1) obj;
                if (ccVar.K4) {
                    g02.c9 c9Var4 = ccVar.K3;
                    if (c9Var4.D != null) {
                        m1.d1.B5(d1Var, d2Var, 0, 0, c9Var4.V, 4);
                    } else {
                        d1Var.K(d2Var, 0, 0, 0.0f);
                    }
                } else {
                    d1Var.K(d2Var, 0, 0, 0.0f);
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                k6.h.DJ((k6.h) obj, ((f69.c) obj3).CF, 0L, 0L, 0.0f, null, null, 0, 126);
                ((k6.f) obj2).F1();
                return b2Var;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                p90.cx cxVar = (p90.cx) obj2;
                AtomicReference atomicReference = ((g19.b2) obj3).J;
                while (!atomicReference.compareAndSet(cxVar, null) && atomicReference.get() == cxVar) {
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                return p52.bk.BL((Map) obj, new p51.k((String) obj3, new c78.cv(null, (q14.n) obj2)));
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                g25.c7 c7Var = (g25.c7) obj3;
                p69.g gVar = (p69.g) obj2;
                q41.bf bfVar7 = (q41.bf) obj;
                try {
                    q41.v vVarBM = c7Var.CF.BM(bfVar7);
                    lVar = null;
                    if (vVarBM != null) {
                        lVar = vVarBM.H;
                    }
                    break;
                } catch (Throwable th) {
                    lVar = new p51.l(th);
                }
                if (lVar instanceof p51.l) {
                    lVar = null;
                }
                Long l = (Long) lVar;
                long jLongValue = l != null ? l.longValue() : 0L;
                if (jLongValue > 0 && ((Boolean) gVar.invoke(Long.valueOf(jLongValue))).booleanValue()) {
                    z8 = c7Var.B(bfVar7);
                }
                return Boolean.valueOf(z8);
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                g32.n nVar = (g32.n) obj3;
                g32.t tVar = (g32.t) obj2;
                nVar.K.add(tVar);
                return new f39.j(nVar, tVar, b44);
            case 21:
                g40.d dVar = (g40.d) obj3;
                db4 db4Var = (db4) obj2;
                Intent intent = (Intent) obj;
                intent.setData(dVar.D);
                intent.putExtra("com.anthropic.claude.intent.extra.ARTIFACT_OPENS_UNASKED", dVar.K);
                intent.putExtra("artifact_opens_share", dVar.L);
                String str12 = dVar.M;
                if (str12 != null) {
                    intent.putExtra("artifact_access_request_id", str12);
                }
                String str13 = dVar.J;
                if (str13 != null) {
                    intent.putExtra("ccr_notif_trace_id", str13);
                }
                String str14 = dVar.F;
                if (str14 != null) {
                    intent.putExtra("com.anthropic.claude.intent.extra.ACCOUNT_ID", str14);
                }
                String str15 = dVar.G;
                if (str15 != null) {
                    intent.putExtra("organization_uuid", str15);
                    intent.putExtra("com.anthropic.claude.intent.extra.ORGANIZATION_ID", str15);
                }
                if (db4Var != null) {
                    db4Var.X(intent);
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                Intent intent2 = (Intent) obj;
                Map map = (Map) ((v7) obj3).CN;
                intent2.setClassName((AnthropicFirebaseMessagingService) obj2, "com.anthropic.claude.mainactivity.MainActivity").setAction("android.intent.action.MAIN").setFlags(872415232);
                map.forEach(new d70.d(new tv(2, intent2, null, "", "334170837634", i, (byte) 23), (byte) 1));
                return b2Var;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                Uri uri = (Uri) obj3;
                g43.b bVar4 = (g43.b) obj2;
                Intent intent3 = (Intent) obj;
                if (uri != null) {
                    intent3.setData(uri);
                }
                String str16 = bVar4.K1;
                if (str16 != null) {
                    intent3.putExtra("itbl", str16);
                }
                return b2Var;
            case 24:
                g44.c cVar2 = (g44.c) obj3;
                db4 db4Var2 = (db4) obj2;
                Intent intent4 = (Intent) obj;
                intent4.putExtra(d2.fn.X(cVar2.JX) != 0 ? "com.anthropic.claude.intent.extra.ROUTINE_TRIGGER_ID" : "com.anthropic.claude.intent.extra.SCHEDULED_TASK_TRIGGER_ID", cVar2.JZ);
                intent4.putExtra("com.anthropic.claude.intent.extra.ACCOUNT_ID", cVar2.K0);
                intent4.putExtra("com.anthropic.claude.intent.extra.ORGANIZATION_ID", cVar2.K1);
                intent4.putExtra("com.anthropic.claude.intent.extra.FEATURE_CATEGORY", cVar2.K4.CF);
                String str17 = cVar2.K5;
                if (str17 != null) {
                    intent4.putExtra("com.anthropic.claude.intent.extra.CCR_NOTIF_TRACE_ID", str17);
                }
                if (db4Var2 != null) {
                    db4Var2.X(intent4);
                }
                return b2Var;
            case 25:
                c78.b8 b8Var = (c78.b8) obj;
                return c78.b8.B(b8Var, g67.v.L(b8Var, (c78.bp) obj3, (g67.v) obj2), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -5, 63);
            case 26:
                p90.b9.BF((p90.b8) obj3, null, 4, new b05.cr((m4.cg) obj2, (n4.l) obj, objArr == true ? 1 : 0, (byte) 23), 1);
                return b2Var;
            case 27:
                g8.b3 b3Var2 = (g8.b3) obj;
                ((g8.bx) obj3).B1(b3Var2);
                ((p69.g) obj2).invoke(b3Var2);
                return b2Var;
            case 28:
                g8.bx bxVar2 = (g8.bx) obj3;
                d8.p pVar2 = (d8.p) obj2;
                d8.j jVar = (d8.j) obj;
                f4.cq cqVar = f4.cq.CK;
                boolean zV = bxVar2.V();
                g8.b9 b9Var = new g8.b9(bxVar2, (byte) 7);
                if (zV) {
                    d8.j.C(jVar, new hc(cqVar, b44), null, new f4.bg(b9Var, pVar2, objArr2 == true ? 1 : 0), 14);
                }
                f4.cq cqVar2 = f4.cq.CM;
                boolean zS = bxVar2.S();
                g8.b9 b9Var2 = new g8.b9(bxVar2, (byte) 8);
                if (!zS) {
                    d8.j.C(jVar, new hc(cqVar2, b44), null, new f4.bg(b9Var2, pVar2, b56), 14);
                }
                p52.v.T(b2Var, b2Var);
                return b2Var;
            default:
                g8.bx bxVar3 = (g8.bx) obj3;
                Context context = (Context) obj2;
                f6.b bVar5 = (f6.b) obj;
                bVar5.B();
                f4.c8.Z(bVar5, context.getResources(), f4.cq.CK, bxVar3.V(), new kg(new g8.b9(bxVar3, (byte) 9), bVar, b78));
                f4.c8.Z(bVar5, context.getResources(), f4.cq.CM, !bxVar3.S(), new kg(new g8.b9(bxVar3, (byte) 11), new g8.b9(bxVar3, (byte) 10), b78));
                bVar5.B();
                return b2Var;
        }
    }

    public /* synthetic */ fc(Object obj, Object obj2, byte b) {
        this.CF = b;
        this.CG = obj;
        this.CH = obj2;
    }
}
