package k59;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.PowerManager;
import c70.sz;
import com.anthropic.router.model.Overlay;
import d54.v7;
import j84.bb0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import k56.ml;
import okhttp3.OkHttpClient;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class bg implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;
    public final /* synthetic */ Object CH;

    public /* synthetic */ bg(Object obj, Object obj2, byte b) {
        this.CF = b;
        this.CG = obj;
        this.CH = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:116:0x0288  */
    /* JADX WARN: Code duplicated, block: B:135:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:57:0x0183  */
    /* JADX WARN: Code duplicated, block: B:68:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:72:0x01ad  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p69.b
    public final Object invoke() {
        boolean z;
        boolean z8;
        boolean z10;
        boolean z11;
        boolean z12;
        z9.x lifecycle;
        z9.w wVarC;
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        Object obj = this.CH;
        Object obj2 = this.CG;
        boolean z13 = false;
        switch (b) {
            case 0:
                bh bhVar = (bh) obj;
                bh bhVar2 = (bh) ((bj) obj2).F.get(bhVar.CF);
                if (bhVar2 != null) {
                    z = bhVar2 != bhVar;
                }
                return Boolean.valueOf(z);
            case 1:
                j5 j5Var = (j5) obj;
                fv fvVar = ((hs) obj2).T;
                if (fvVar.F == null || j5Var.K2 != null) {
                    return null;
                }
                List list = j5Var.JX.B;
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    p52.b7.BB(arrayList, ((l04.fq) it.next()).H);
                }
                return fvVar.F(arrayList);
            case 2:
                ((p69.g) obj2).invoke((Overlay) obj);
                return b2Var;
            case 3:
                d51.bv bvVar = (d51.bv) obj;
                if (((Boolean) ((kb) obj2).F.getValue()).booleanValue()) {
                    z8 = ((Boolean) bvVar.invoke()).booleanValue();
                }
                return Boolean.valueOf(z8);
            case 4:
                return Float.valueOf(((k60.k) obj2).K3.N() ? ((Number) ((n1.s) obj).B.invoke()).floatValue() : 0.0f);
            case 5:
                ((h9.cj) obj2).setValue(Boolean.FALSE);
                ((p70.b2) obj).CF = false;
                return b2Var;
            case 6:
                ((e6.b8) obj2).T.B.N((e8.x) obj);
                return b2Var;
            case 7:
                g8.c4 c4Var = (g8.c4) obj2;
                p69.b bVar = (p69.b) obj;
                boolean zF = k63.ch.F(c4Var, c4Var.D());
                if (zF) {
                    bVar.invoke();
                }
                return Boolean.valueOf(zF);
            case 8:
                m4.cg cgVar = (m4.cg) obj2;
                k63.d6 d6Var = (k63.d6) obj;
                boolean z14 = false;
                if (((cgVar instanceof k63.d) || (cgVar instanceof e83.b)) && (d6Var == null || !d6Var.C())) {
                    z14 = true;
                }
                return Boolean.valueOf(z14);
            case 9:
                ((Bitmap) obj2).recycle();
                ((p69.b) obj).invoke();
                return b2Var;
            case 10:
                Bitmap bitmap = (Bitmap) obj2;
                k3.g gVar = new k3.g(bitmap);
                bitmap.prepareToDraw();
                ((p69.g) obj).invoke(gVar);
                return b2Var;
            case 11:
                k67.cg cgVar2 = (k67.cg) obj2;
                return new p51.k(Boolean.valueOf(!k67.cd.N(cgVar2.B(), (k67.fb) obj)), Boolean.valueOf(cgVar2.C.M.G()));
            case 12:
                ((k67.dc) obj2).B = (k67.d9) obj;
                return b2Var;
            case 13:
                Activity activity = (Activity) obj;
                PowerManager powerManager = (PowerManager) ((Context) obj2).getSystemService(PowerManager.class);
                if (powerManager != null) {
                    z10 = powerManager.isInteractive() ? false : true;
                }
                z9.b4 b4Var = activity instanceof z9.b4 ? (z9.b4) activity : null;
                if (b4Var != null && (lifecycle = b4Var.getLifecycle()) != null && (wVarC = lifecycle.C()) != null) {
                    z11 = wVarC.B(z9.w.CJ) ? false : true;
                }
                if (activity != 0) {
                    z12 = activity.isFinishing();
                }
                if (z10) {
                    return k67.gp.CG;
                }
                return (!z11 || z12) ? k67.gp.CH : k67.gp.CF;
            case 14:
                ((n4.v) obj2).B((n4.t) ((n4.j) obj).B);
                return b2Var;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                ((k68.b4) obj2).CF.K6 = true;
                ((k6.f) obj).F1();
                return b2Var;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                k73.fz fzVar = (k73.fz) obj2;
                k73.c5 c5Var = fzVar.LD;
                Object obj3 = ((p70.b7) obj).CF;
                if (obj3 == null) {
                    p70.q.M("editor");
                    throw null;
                }
                if (c5Var == ((k73.c5) obj3)) {
                    fzVar.KB.G(new k42.g(new g35.h(R.string._0_resource_name_obfuscated_res_0x7f1427b8), null, null, null, 0, 30));
                    fzVar.CH.R();
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                c68.m.H(((k73.fz) obj2).JZ, new sz((byte) 26));
                ((m4.dm) obj).B(f88.g6.B(1));
                return b2Var;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                ((p69.g) obj2).invoke(((k75.bp) obj).JX);
                return b2Var;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                k76.d dVar = (k76.d) obj2;
                k76.q qVar = (k76.q) obj;
                dVar.C(qVar, false);
                p69.b bVar2 = (p69.b) dVar.C.get(qVar);
                if (bVar2 != null) {
                    bVar2.invoke();
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                ((p69.g) obj2).invoke(((k76.f) ((k76.m) obj)).B);
                return b2Var;
            case 21:
                g16.b2 b2Var2 = (g16.b2) obj2;
                p69.g gVar2 = (p69.g) obj;
                OkHttpClient okHttpClientC = k78.j.C((OkHttpClient) b2Var2.G(OkHttpClient.class, null), true, new bb0((Object) b2Var2, z13, (byte) 12));
                j82.fw fwVarBZ = j77.fc.BZ(b2Var2);
                if (fwVarBZ != null) {
                    okHttpClientC = fwVarBZ.F(okHttpClientC);
                }
                return l09.fx.B((Context) b2Var2.G(Context.class, null), new k73.gn(b2Var2, j78.k.B4(okHttpClientC, "api/ws/text_to_speech/text_stream"), new k69.h((byte) 20), new k39.b6((Object) gVar2, (Object) b2Var2, (Object) k78.r.CG, (byte) 29), (byte) 3));
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                ((k85.m) obj2).C = (String) obj;
                return b2Var;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                int i = k84.dw.P;
                return Boolean.valueOf(((k84.dw) obj2).L((String) obj));
            case 24:
                k85.f fVar = (k85.f) obj2;
                Context context = (Context) obj;
                h43.bv bvVar2 = fVar.B;
                k84.h6 h6Var = fVar.C;
                k85.j jVar = (k85.j) bvVar2.CH;
                if (jVar.K0) {
                    return new k84.b9(context, h6Var);
                }
                return jVar.K1 ? new k84.z(context, h6Var) : new k84.dd(context, h6Var, new k84.bp((byte) 3));
            case 25:
                q09.d dVarSerializer = c24.c.Companion.serializer();
                ((k86.j) obj2).getClass();
                q41.l lVar = new q41.l();
                m90.jk.BP(c21.g.B, dVarSerializer, (c24.c) obj, lVar);
                return lVar.GC();
            case 26:
                ((ml) obj2).invoke(((k87.cl) obj).B);
                return b2Var;
            case 27:
                ((p69.g) ((v7) obj2).CM).invoke((k87.c5) obj);
                return b2Var;
            case 28:
                ((p69.g) obj2).invoke((LinkedHashSet) obj);
                return b2Var;
            default:
                ((k87.ch) obj2).K4.invoke();
                ((k87.bj) obj).invoke();
                return b2Var;
        }
    }
}
