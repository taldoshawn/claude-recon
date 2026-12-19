package i13;

import android.app.Activity;
import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.ActivityNotFoundException;
import android.content.ContentUris;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.CalendarContract;
import com.anthropic.claude.notification.AccessRequestAnswerWorker;
import d55.jq;
import d55.jr;
import d98.fw;
import f34.qh;
import f34.qk;
import f34.ql;
import f34.qv;
import h34.kf;
import i50.d5;
import i50.d6;
import i50.d7;
import i50.dw;
import i50.f1;
import i50.fk;
import i50.fl;
import i50.g6;
import i50.gb;
import j18.d15;
import j18.f01;
import j77.f3;
import j83.nw;
import java.util.ArrayList;
import java.util.List;
import k32.f2;
import k32.fq;
import m4.dm;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class bh implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;
    public final /* synthetic */ Object CH;

    public /* synthetic */ bh(Object obj, Object obj2, byte b) {
        this.CF = b;
        this.CG = obj;
        this.CH = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:114:0x0326  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r3v23, types: [java.util.ArrayList] */
    @Override // p69.b
    public final Object invoke() {
        boolean z;
        byte b = this.CF;
        List<k09.x> list = p52.b9.CF;
        p51.b2 b2Var = p51.b2.B;
        Object obj = this.CH;
        Object obj2 = this.CG;
        Class cls = null;
        int i = 0;
        switch (b) {
            case 0:
                q20.bn bnVarC = ((OkHttpClient) ((p51.p) obj2).getValue()).C();
                bnVarC.C = (q20.s) ((bl) obj).G.getValue();
                return new OkHttpClient(bnVarC);
            case 1:
                g18.f fVar = (g18.f) obj2;
                return Boolean.valueOf(p70.q.H(fVar != null ? fVar.B() : null, ((i23.t) obj).D.B("X-Served-File-MD5")));
            case 2:
                h9.c6 c6Var = (h9.c6) obj;
                if (!((i33.k) obj2).M8()) {
                    c6Var.setValue(Boolean.TRUE);
                }
                return b2Var;
            case 3:
                ((i33.b1) obj2).B.M((c75.j) obj);
                return b2Var;
            case 4:
                i33.b1 b1Var = (i33.b1) obj2;
                p69.b bVar = (p69.b) obj;
                c68.b1 b1Var2 = b1Var.B;
                String strP = b1Var2.P();
                if (strP != null ? strP.equals(b1Var.D) : false) {
                    String strC = b1Var2.C();
                    if (strC != null ? strC.equals(b1Var.F) : false) {
                        bVar.invoke();
                    }
                }
                return b2Var;
            case 5:
                ((i33.b1) obj2).B.D((c75.c) obj);
                return b2Var;
            case 6:
                p70.b2 b2Var2 = (p70.b2) obj2;
                i33.bx bxVar = (i33.bx) obj;
                if (!b2Var2.CF) {
                    b2Var2.CF = true;
                    bxVar.S.P(bxVar.S.N() - 1);
                }
                return b2Var;
            case 7:
                return Boolean.valueOf(((AccessRequestAnswerWorker) obj2).CM.V((String) obj));
            case 8:
                i38.t tVar = (i38.t) obj2;
                try {
                    List listC = g48.c.C(((c68.r) obj).CG);
                    if (listC != null) {
                        list = listC;
                    }
                    tVar.F(list);
                    break;
                } catch (Throwable unused) {
                }
                return b2Var;
            case 9:
                ((i41.h) ((i42.b0) obj2).C.getValue()).B(null);
                ((p70.b2) obj).CF = true;
                return b2Var;
            case 10:
                i42.b0 b0Var = (i42.b0) obj2;
                try {
                    b0Var.C(new i42.f(1, new i05.cl(obj, (byte) 9)));
                    break;
                } catch (Throwable th) {
                    b0Var.B.C(th);
                }
                return b2Var;
            case 11:
                return Boolean.valueOf(i45.b.B((g20.b) obj2, (i45.d) obj));
            case 12:
                fw fwVar = (fw) obj2;
                nw nwVar = (nw) obj;
                if (fwVar.B.J().contains("takes place PERSONAL_FINANCE") && fwVar.B()) {
                    String strP5 = nwVar.P5();
                    z = true;
                    if (strP5 != null && p52.b2.BT(fwVar.B.J(), 1).contains(strP5)) {
                        z = false;
                    }
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 13:
                i46.bp bpVar = (i46.bp) obj2;
                c70.p pVar = (c70.p) obj;
                bpVar.B.L(pVar, (p79.b5.C5(pVar.B(), "claudeai.money.", false) || p79.b5.C5(pVar.B(), "claudeai.mcp.institutions.", false)) ? new c68.b9(bpVar.C, null) : c68.bc_.CH);
                return b2Var;
            case 14:
                ((i46.bp) obj2).B.M((c75.j) obj);
                return b2Var;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                ((i46.bp) obj2).B.D((c75.c) obj);
                return b2Var;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                ((f3) obj2).B((String) obj);
                return b2Var;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                r4.n nVar = (r4.n) obj2;
                Context context = (Context) obj;
                Bundle bundle = ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(1).toBundle();
                try {
                    Intent intent = new Intent("android.settings.CREDENTIAL_PROVIDER");
                    StringBuilder sb = new StringBuilder("package:");
                    Context context2 = nVar.B;
                    sb.append(context2.getPackageName());
                    intent.setData(Uri.parse(sb.toString()));
                    PendingIntent activity = PendingIntent.getActivity(context2, 0, intent, 67108864);
                    activity.getClass();
                    activity.send(context, 0, null, null, null, null, bundle);
                    break;
                } catch (PendingIntent.CanceledException unused2) {
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                ((dm) obj2).B((String) ((p51.k) obj).CG);
                return b2Var;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                ((p69.g) obj2).invoke((gb) obj);
                return b2Var;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                i50.ct ctVar = (i50.ct) obj2;
                d15 d15Var = (d15) obj;
                ctVar.B(new f1(d15Var.B));
                jq jqVar = ctVar.B;
                jqVar.F.M((List) jqVar.G.invoke(new f2(d15Var.B)));
                return b2Var;
            case 21:
                e81.bf bfVar = (e81.bf) obj2;
                i50.ct ctVar2 = (i50.ct) obj;
                if (bfVar instanceof e81.b8) {
                    ctVar2.B(new f1(((e81.b8) bfVar).JX));
                }
                ((jr) ctVar2.B.D.getValue()).B.invoke(bfVar);
                return b2Var;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                ((p69.g) obj2).invoke(((dw) obj).B);
                return b2Var;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                kf kfVar = (kf) obj2;
                f01 f01Var = (f01) obj;
                fq fqVar = new fq(f01Var.B);
                String str = f01Var.C;
                if (str == null) {
                    str = "";
                }
                kfVar.invoke(fqVar, str);
                return b2Var;
            case 24:
                k09.x xVar = (k09.x) obj;
                j96.c cVar = (j96.c) ((fk) obj2).D;
                Intent intentAddFlags = new Intent("android.intent.action.VIEW", ContentUris.withAppendedId(CalendarContract.Events.CONTENT_URI, xVar.B)).putExtra("beginTime", xVar.D.K()).putExtra("endTime", xVar.F.K()).addFlags(268435456);
                intentAddFlags.getClass();
                try {
                    cVar.B.startActivity(intentAddFlags);
                    break;
                } catch (ActivityNotFoundException unused3) {
                    g59.b1 b1Var3 = g59.b1.B;
                    g59.b1.C("No app opens a calendar event", new g59.b2[0], "Log");
                }
                return b2Var;
            case 25:
                fk fkVarN = ((fl) obj2).N();
                kf kfVar2 = new kf(2, (jq) obj, cls, "", "721f0b6607f6", i, (byte) 21);
                h9.cj cjVar = fkVarN.M;
                p51.p pVar2 = fkVarN.J;
                ?? arrayList = list;
                if (((Boolean) cjVar.getValue()).booleanValue() && fkVarN.C()) {
                    List listW = ((qv) pVar2.getValue()).W();
                    arrayList = new ArrayList();
                    for (Object obj3 : listW) {
                        f01 f01Var2 = (f01) obj3;
                        if (f01Var2.F && !((qv) pVar2.getValue()).B0(f01Var2.B)) {
                            arrayList.add(obj3);
                        }
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                for (f01 f01Var3 : arrayList) {
                    p80.n nVar2 = f01Var3.G;
                    g6 g6Var = nVar2 != null ? new g6(f01Var3.B, f01Var3.C, nVar2, null, new bh(kfVar2, f01Var3, (byte) 23)) : null;
                    if (g6Var != null) {
                        arrayList2.add(g6Var);
                    }
                }
                List list2 = (List) fkVarN.R.getValue();
                if (fkVarN.B() != 3) {
                    list2 = null;
                }
                if (list2 != null) {
                    list = list2;
                }
                ArrayList arrayList3 = new ArrayList(p52.b3.B5(list, 10));
                for (k09.x xVar2 : list) {
                    arrayList3.add(new g6(xVar2.B + "@" + xVar2.D, xVar2.C, xVar2.D, xVar2.F, new bh(fkVarN, xVar2, (byte) 24)));
                }
                ArrayList arrayListCZ = p52.b2.CZ(arrayList2, arrayList3);
                ql qlVarT = null;
                if (((Boolean) fkVarN.M.getValue()).booleanValue() && fkVarN.C()) {
                    qlVarT = ((qv) pVar2.getValue()).T();
                }
                if (!arrayListCZ.isEmpty()) {
                    return new d5(p52.b2.DD(arrayListCZ, new i50.cr((byte) 2)));
                }
                if (qlVarT instanceof qh) {
                    return d7.CH;
                }
                return (((Boolean) fkVarN.Q.getValue()) == null || (fkVarN.C() && !p70.q.H(qlVarT, qk.CH))) ? d6.CH : new d5(arrayListCZ);
            case 26:
                ((Activity) ((f34.g) obj2).CF).getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback((i52.q) obj);
                return b2Var;
            case 27:
                p69.g gVar = (p69.g) obj2;
                i53.c cVar2 = (i53.c) obj;
                if (gVar != null) {
                    gVar.invoke(new k32.c2(cVar2.B));
                }
                return b2Var;
            case 28:
                return i54.c.B((List) ((d72.d1) obj2).invoke(), ((i54.bw.b) obj).F);
            default:
                i54.r rVar = (i54.r) obj2;
                i54.n nVar3 = (i54.n) obj;
                if (rVar.D) {
                    nVar3.D.invoke(rVar);
                } else {
                    nVar3.F.invoke(rVar);
                }
                return b2Var;
        }
    }
}
