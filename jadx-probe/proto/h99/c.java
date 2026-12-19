package h99;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.webkit.GeolocationPermissions;
import b00.x;
import c22.bk;
import c22.cc;
import c70.kw;
import c70.ql;
import c70.qp;
import c70.qr;
import c70.qs;
import c70.r2;
import com.anthropic.claude.mainactivity.MainActivity;
import com.anthropic.claude.notification.AccessRequestAnswerWorker;
import com.anthropic.claude.notification.NotificationAnswerActivity;
import d56.bb;
import d68.fr;
import d98.b32;
import d98.fq;
import g02.c2;
import g39.t;
import g42.bd;
import g59.b1;
import h02.b7;
import h34.bj;
import h9.c6;
import h9.cf;
import h9.cj;
import i02.bf;
import i02.c1;
import i02.d7;
import i02.dl;
import i02.fm;
import i02.ft;
import i02.g9;
import i02.gk;
import i03.b3;
import i03.p;
import i05.b5;
import i05.c9;
import i05.cw;
import i05.dq;
import i05.f4;
import i05.fc;
import i21.s;
import i21.v;
import i22.bl;
import i22.c4;
import i22.c8;
import i22.m;
import i46.bp;
import i46.bv;
import i46.c0;
import i50.c5;
import i50.fw;
import i50.g5;
import i50.gb;
import i54.b0;
import i54.r;
import j78.dt;
import j78.m3;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import k32.dg;
import k56.cr;
import o6.q;
import p51.b2;
import p52.bs;
import q14.b4;
import q14.b9;
import q14.w;
import q41.n;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class c implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;
    public final /* synthetic */ Object CH;

    public /* synthetic */ c(i21.k kVar, String str, g65.c cVar) {
        this.CF = (byte) 18;
        this.CH = str;
        this.CG = cVar;
    }

    /* JADX WARN: Code duplicated, block: B:301:0x05e0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:303:0x05b4 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v11, types: [float] */
    /* JADX WARN: Type inference failed for: r2v91 */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5, types: [boolean] */
    @Override // p69.g
    public final Object invoke(Object obj) throws EOFException {
        String str;
        Object next;
        cc ccVar;
        Object lVar;
        String str2;
        String string;
        Integer numC7;
        Object lVar2;
        String strK;
        boolean zP0;
        bv bvVarP1;
        bv bvVarP2;
        bv bvVarP3;
        byte b = this.CF;
        b2 b2Var = b2.B;
        Object obj2 = this.CH;
        Object obj3 = this.CG;
        ?? r2 = 0;
        ?? r6 = 0;
        r6 = 0;
        byte b44 = 1;
        byte b56 = 2;
        byte b78 = 10;
        long j = 0;
        switch (b) {
            case 0:
                ((f) obj3).G.put((String) obj2, (q) obj);
                return b2Var;
            case 1:
                i01.c cVar = (i01.c) obj3;
                i01.f fVar = (i01.f) obj2;
                cj cjVar = cVar.J;
                cjVar.setValue(bs.B9((Set) cjVar.getValue(), fVar));
                return new h11.cc(cVar, fVar, (byte) 18);
            case 2:
                ((i02.h) obj3).M("mcp_app.keyboard_up_for_app", (ft) obj2, (Map) obj);
                return b2Var;
            case 3:
                ((GeolocationPermissions.Callback) obj3).invoke((String) obj2, ((Boolean) obj).booleanValue(), false);
                return b2Var;
            case 4:
                c1 c1Var = (c1) obj3;
                b9 b9Var = (b9) obj2;
                if (((Boolean) obj).booleanValue()) {
                    c1Var.F(b9Var, p.B);
                } else {
                    c1Var.F(b9Var, c1.H);
                }
                return b2Var;
            case 5:
                p69.b bVar = (p69.b) obj2;
                Boolean bool = (Boolean) obj;
                bool.getClass();
                p69.g gVar = ((bf) obj3).K;
                if (gVar != null) {
                    gVar.invoke(bool);
                }
                bVar.invoke();
                return b2Var;
            case 6:
                p69.g gVar2 = (p69.g) obj2;
                b3 b3Var = (b3) obj;
                return ((p70.q.H(b3Var.B, "inline") && !((ft) obj3).B0()) || gVar2 == null || (str = (String) gVar2.invoke(b3Var)) == null) ? "inline" : str;
            case 7:
                d7 d7Var = (d7) obj2;
                bk bkVar = (bk) obj;
                bj bjVar = ((ft) obj3).V;
                if (bjVar != null) {
                    List<String> list = fm.B;
                    ArrayList arrayList = new ArrayList();
                    for (String str3 : list) {
                        Iterator it = bkVar.B.iterator();
                        do {
                            next = null;
                            if (it.hasNext()) {
                                next = it.next();
                            }
                            ccVar = (cc) next;
                            if (ccVar != null) {
                                arrayList.add(ccVar);
                            }
                        } while (!p70.q.H(((cc) next).B, str3));
                        ccVar = (cc) next;
                        if (ccVar != null) {
                            arrayList.add(ccVar);
                        }
                    }
                    bk bkVar2 = new bk(arrayList, bkVar.C, bkVar.D, bkVar.F);
                    if (bkVar2.B.isEmpty()) {
                        bkVar2 = null;
                    }
                    bjVar.G = bkVar2;
                    b1 b1Var = b1.B;
                    if (bkVar2 == null) {
                        b1.C("[McpAppSession] view tools report: serves no tools", new g59.b2[0], "Log");
                    } else {
                        b1.C("[McpAppSession] view tools report: taken", new g59.b2[0], "Log");
                    }
                    bk bkVar3 = (bk) bjVar.G;
                    if (bkVar3 != null) {
                        ((p69.g) bjVar.F).invoke(bkVar3);
                    }
                }
                d7Var.BS(false);
                return b2Var;
            case 8:
                g9 g9Var = (g9) obj3;
                p90.b9.BF(g9Var.C, null, 0, new bb(((Boolean) obj).booleanValue(), (Object) g9Var, obj2, (byte) 13), 3);
                return b2Var;
            case 9:
                g9 g9Var2 = (g9) obj3;
                i02.bb bbVar = (i02.bb) obj2;
                gk gkVar = g9Var2.H;
                long j30 = bbVar.B;
                long j60 = bbVar.H;
                gkVar.B1 = Long.valueOf(j30);
                gkVar.B2 = Long.valueOf(j60);
                gkVar.B3 = ((Number) gkVar.B.invoke()).longValue();
                gkVar.B4 = (Boolean) obj;
                g9Var2.F(2);
                return b2Var;
            case 10:
                i04.f fVar2 = (i04.f) obj3;
                i04.h hVar = (i04.h) obj2;
                x xVar = (x) obj;
                fVar2.K = fVar2.C() ? 0 : fVar2.D[0];
                fVar2.J = 0L;
                hVar.start();
                return new b7.l(xVar, hVar, b78);
            case 11:
                dq dqVar = (dq) obj3;
                c6 c6Var = (c6) obj2;
                List list2 = ((l8.l) obj).B;
                if (list2 == null || !list2.isEmpty()) {
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        if (((l8.x) it2.next()).F) {
                            r6 = 1;
                        }
                    }
                }
                c6Var.setValue(Boolean.valueOf((boolean) r6));
                dqVar.C();
                return b2Var;
            case 12:
                f4 f4Var = (f4) obj2;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                if (!((Boolean) ((p69.b) obj3).invoke()).booleanValue() && f4Var != null) {
                    f4Var.F(zBooleanValue);
                }
                return b2Var;
            case 13:
                b5 b5Var = (b5) obj3;
                cw cwVar = (cw) obj2;
                b5Var.C.add(cwVar);
                return new h11.cc(b5Var, cwVar, (byte) 22);
            case 14:
                b5 b5Var2 = (b5) obj3;
                fc fcVar = (fc) obj2;
                b5Var2.C.add(fcVar);
                return new h11.cc(b5Var2, fcVar, (byte) 21);
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                b5 b5Var3 = (b5) obj3;
                c9 c9Var = (c9) obj2;
                b5Var3.K.add(c9Var);
                return new h11.cc(b5Var3, c9Var, (byte) 23);
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                MainActivity mainActivity = (MainActivity) obj3;
                c05.l lVar3 = new c05.l(mainActivity, (cf) obj2, b56);
                mainActivity.addOnConfigurationChangedListener(lVar3);
                return new h11.cc(mainActivity, lVar3, (byte) 24);
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                String str4 = (String) obj2;
                i21.k kVar = (i21.k) obj3;
                m mVar = (m) obj;
                if (str4 != null) {
                    mVar.H("Sec-Secure-Session-Id", b7.C7(str4));
                }
                String str5 = kVar.KT;
                if (str5 != null) {
                    mVar.H("Secure-Session-Response", b7.C7(str5));
                }
                mVar.P = true;
                p80.m mVar2 = p80.m.SECONDS;
                p80.h hVar2 = p80.j.CG;
                mVar.G(str4 == null ? p80.l.W(30, mVar2) : p80.l.W(10, mVar2));
                mVar.B0 = true;
                return b2Var;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                String str6 = (String) obj2;
                g65.c cVar2 = (g65.c) obj3;
                bl blVar = (bl) obj;
                n nVarF2 = blVar.F2();
                int iT = blVar.T();
                if (200 > iT || iT >= 300 || nVarF2.CR(65536L)) {
                    nVarF2 = null;
                }
                String strGC = nVarF2 != null ? nVarF2.GC() : null;
                try {
                    w wVar = s.B;
                    String str7 = strGC;
                    if (strGC == null) {
                        str7 = "";
                    }
                    q14.n nVarD = wVar.D(str7);
                    nVarD.getClass();
                    lVar = (b4) nVarD;
                    break;
                } catch (Throwable th) {
                    lVar = new p51.l(th);
                }
                if (lVar instanceof p51.l) {
                    lVar = null;
                }
                b4 b4Var = (b4) lVar;
                if (b4Var == null || (str6 != null && !p70.q.H(b4Var.get("session_identifier"), q14.p.D(str6)))) {
                    b4Var = null;
                }
                boolean zH = p70.q.H(b4Var != null ? (q14.n) b4Var.get("continue") : null, q14.p.B(Boolean.FALSE));
                v vVar = null;
                if (b4Var != null) {
                    if (zH) {
                        b4Var = null;
                    }
                    if (b4Var != null) {
                        try {
                            w wVar2 = s.B;
                            g51.n nVarB = g51.p.B(v.class);
                            wVar2.getClass();
                            lVar2 = ((v) q15.b1.B0(wVar2, b4Var, nVarB, null)).B(cVar2);
                        } catch (Throwable th2) {
                            lVar2 = new p51.l(th2);
                        }
                        if (lVar2 instanceof p51.l) {
                            lVar2 = null;
                        }
                        vVar = (v) lVar2;
                    }
                    break;
                }
                String strD = blVar.D("Retry-After");
                Integer numValueOf = null;
                if (strD != null && (string = p79.x.FG(strD).toString()) != null && (numC7 = p79.b5.C7(string, 10)) != null) {
                    numValueOf = Integer.valueOf(p76.v.K(numC7.intValue(), 0, 3600));
                }
                int iT2 = blVar.T();
                int iT3 = blVar.T();
                if (vVar != null && (str2 = vVar.B) != null) {
                    str6 = str2;
                }
                return new d27.f(iT2, new i21.c(iT3, i21.k.BH(blVar, str6), vVar, zH, p70.q.H(strGC, ""), numValueOf));
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                p69.b bVar2 = (p69.b) obj3;
                d25.p pVar = (d25.p) obj2;
                bl blVar2 = (bl) obj;
                int iT4 = blVar2.T();
                bl blVar3 = blVar2;
                if (200 <= iT4) {
                    blVar3 = blVar2;
                    if (iT4 < 300) {
                        String strD2 = blVar2.D("Content-Type");
                        blVar3 = blVar2;
                        if (strD2 != null) {
                            blVar3 = blVar2;
                            if (p79.b5.BX(p79.x.FG(p79.x.F2(strD2, ';', strD2)).toString(), "text/event-stream")) {
                                bVar2.invoke();
                                c8 c8Var = (c8) pVar.invoke(new c4(blVar2.F2(), j, 6));
                                blVar3 = c8Var;
                                if (c8Var == null) {
                                    throw new EOFException("event stream ended with no answer");
                                }
                            }
                        }
                    }
                }
                return blVar3;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                i34.b bVar3 = (i34.b) obj3;
                d59.m mVar3 = (d59.m) obj;
                int i = NotificationAnswerActivity.K2;
                Context applicationContext = ((NotificationAnswerActivity) obj2).getApplicationContext();
                applicationContext.getClass();
                c68.b1 b1Var2 = (c68.b1) bVar3.CG.getValue();
                Set set = t.B;
                Intent intent = bVar3.CF;
                String strC = t.C(g28.c.K(intent, "com.anthropic.claude.intent.extra.ORGANIZATION_ID"));
                c68.m.H(b1Var2, new kw(strC != null ? strC : "", "frame_access_request", bVar3.CJ ? "ARTIFACT_ACCESS_APPROVE" : "ARTIFACT_ACCESS_DECLINE", (String) null, (String) null, 3, 496));
                if (mVar3 == d59.m.CH) {
                    Set set2 = AccessRequestAnswerWorker.JX;
                    long jB = ((g62.c) bVar3.CH.getValue()).B();
                    String strK2 = g28.c.K(intent, "com.anthropic.claude.intent.extra.ACCOUNT_ID");
                    if (strK2 != null && (strK = g28.c.K(intent, "com.anthropic.claude.intent.extra.ORGANIZATION_ID")) != null) {
                        c08.b2 b2Var2 = new c08.b2(AccessRequestAnswerWorker.class);
                        List<String> listT = p52.v.T("com.anthropic.claude.intent.extra.ACCOUNT_ID", "com.anthropic.claude.intent.extra.ORGANIZATION_ID", "artifact_id", "artifact_access_requester", "artifact_access_request_id");
                        ArrayList arrayList2 = new ArrayList(p52.b3.B5(listT, 10));
                        for (String str8 : listT) {
                            fq.B1(str8, g28.c.K(intent, str8), arrayList2);
                        }
                        c13.q qVar = new c13.q(4);
                        qVar.C(arrayList2.toArray(new p51.k[0]));
                        qVar.B(new p51.k("com.anthropic.claude.intent.extra.NOTIFICATION_ID", Integer.valueOf(g28.c.H(intent, "com.anthropic.claude.intent.extra.NOTIFICATION_ID", 0))));
                        qVar.B(new p51.k("approve", Boolean.valueOf(p70.q.H(intent.getAction(), "com.anthropic.claude.action.ARTIFACT_ACCESS_APPROVE"))));
                        qVar.B(new p51.k("tapped_at", Long.valueOf(jB)));
                        ArrayList arrayList3 = qVar.B;
                        p51.k[] kVarArr = (p51.k[]) arrayList3.toArray(new p51.k[arrayList3.size()]);
                        byte b88 = 1;
                        b70.b3 b3Var2 = new b70.b3((byte) 1);
                        for (p51.k kVar2 : kVarArr) {
                            b3Var2.D((String) kVar2.CF, kVar2.CG);
                        }
                        c08.b2 b2Var3 = (c08.b2) ((c08.b2) ((c08.b2) ((c08.b2) b2Var2.M(b3Var2.C())).B("account:".concat(strK2).concat(":reply"))).B("account:".concat(strK2) + ":org:" + dg.C(strK))).G(2, 10000L, TimeUnit.MILLISECONDS);
                        if (Build.VERSION.SDK_INT >= 31) {
                            b2Var3.J();
                        }
                        try {
                            HashMap map = g40.c.B;
                            ((Boolean) bd.B8(new c2(applicationContext, g28.c.H(intent, "com.anthropic.claude.intent.extra.NOTIFICATION_ID", 0), new g04.g((byte) 23), b88))).booleanValue();
                            break;
                        } catch (Throwable unused) {
                        }
                        f07.l.T(applicationContext, (c08.b3) b2Var3.C(), null);
                    }
                }
                return b2Var;
            case 21:
                return new h11.cc((i36.j) obj3, obj2, (byte) 26);
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                byte[] bArr = (byte[]) obj;
                return Boolean.valueOf(((i41.d) ((i41.h) obj3).C.getValue()).C(new b46.j(bArr.length, bArr), ((i42.t) obj2).B));
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                return new c0((g12.j) obj2, ((i44.x) obj3).G);
            case 24:
                c0 c0Var = (c0) obj3;
                bp bpVar = (bp) obj2;
                c70.p pVar2 = (c70.p) obj;
                if ((pVar2 instanceof qs) && (bvVarP3 = c0Var.P1()) != null) {
                    bvVarP3.G.clear();
                    bvVarP3.L++;
                }
                if ((pVar2 instanceof r2) || (pVar2 instanceof ql)) {
                    zP0 = c0Var.P0(c0Var.P1(), new dt(pVar2));
                } else {
                    zP0 = true;
                    if (!(pVar2 instanceof qp) ? !(!(pVar2 instanceof qr) || ((bvVarP1 = c0Var.P1()) != null && bvVarP1.L == 0)) : !((bvVarP2 = c0Var.P1()) != null && bvVarP2.L == 0)) {
                        zP0 = false;
                    }
                }
                if (zP0) {
                    bpVar.D(pVar2);
                }
                return b2Var;
            case 25:
                m3 m3Var = (m3) obj3;
                l56.f fVar3 = (l56.f) obj2;
                m3Var.TW(fVar3.F().compareTo(l56.d.CJ) >= 0);
                return new b32(fVar3, k30.b.BC(fVar3, new i46.l(m3Var, b44), null, null, new i46.l(m3Var, b56), null, 45), (byte) 3);
            case 26:
                dl dlVar = (dl) obj3;
                i50.bv bvVar = (i50.bv) obj;
                ArrayList arrayList4 = g5.B((String) obj2, new i04.b(r2, bvVar.B, r6, "", "ebebac3f1bcc", 0, (byte) 23)).B;
                ArrayList arrayList5 = new ArrayList();
                int size = arrayList4.size();
                int i24 = 0;
                while (i24 < size) {
                    Object obj4 = arrayList4.get(i24);
                    i24++;
                    fw fwVar = (fw) obj4;
                    gb gbVarC4 = dlVar.C4(fwVar.C);
                    if (gbVarC4 != null && !c5.BN(gbVarC4)) {
                        p76.n nVarK = gbVarC4.K();
                        int i39 = nVarK.CF;
                        int i100 = nVarK.CG;
                        int i101 = fwVar.F;
                        if (i39 <= i101 && i101 <= i100) {
                            List listB = bvVar.B.B();
                            if (listB == null || !listB.isEmpty()) {
                                Iterator it3 = listB.iterator();
                                do {
                                    if (it3.hasNext()) {
                                    }
                                } while (!p70.q.H(((fw) it3.next()).C, fwVar.C));
                            }
                            arrayList5.add(obj4);
                        }
                        break;
                    }
                }
                bvVar.C(arrayList5);
                return b2Var;
            case 27:
                return Float.valueOf(cr.B1((d5.dl) obj3) - (((i50.dg) obj2).H() ? 0.0f : ((o6.d) obj).D9(28.0f)));
            case 28:
                i50.cj cjVar2 = (i50.cj) ((p51.k) obj).CF;
                Integer numValueOf2 = Integer.valueOf(cjVar2.D);
                int i102 = cjVar2.F;
                gb gbVarC5 = ((dl) obj3).C4(((fw) obj2).C);
                int iH = gbVarC5 != null ? gbVarC5.H() : 1;
                if (i102 > iH) {
                    i102 = iH;
                }
                return new p51.k(numValueOf2, Integer.valueOf(i102));
            default:
                ((b0) obj3).H.setValue(Boolean.TRUE);
                i54.b bVar4 = ((r) obj).B;
                fr.F((fr) obj2, bVar4.B, new d68.c2(true), bVar4.C, null, false, true, 80);
                return b2Var;
        }
    }

    public /* synthetic */ c(byte b, Object obj, String str) {
        this.CF = b;
        this.CH = str;
        this.CG = obj;
    }

    public /* synthetic */ c(Object obj, Object obj2, byte b) {
        this.CF = b;
        this.CG = obj;
        this.CH = obj2;
    }
}
