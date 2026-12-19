package f4;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Trace;
import android.util.Pair;
import com.anthropic.claude.mainactivity.MainActivity;
import com.google.firebase.FirebaseCommonRegistrar;
import d54.r3;
import io.sentry.android.core.ActivityLifecycleIntegration;
import io.sentry.fs;
import io.sentry.fw;
import io.sentry.hn;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d7 implements q4.k, fw, fs, hn, o09.d, o79.h {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;
    public final /* synthetic */ Object CH;

    public /* synthetic */ d7(Object obj, Object obj2, byte b) {
        this.CF = b;
        this.CG = obj;
        this.CH = obj2;
    }

    @Override // o79.h
    public Object B(o79.f fVar) {
        byte b = this.CF;
        Object obj = this.CH;
        String str = (String) this.CG;
        switch (b) {
            case 12:
                Context context = (Context) ((b64.q) fVar).B(Context.class);
                byte b44 = ((m00.d) obj).CF;
                String strValueOf = "";
                switch (b44) {
                    case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                        ApplicationInfo applicationInfo = context.getApplicationInfo();
                        if (applicationInfo != null) {
                            strValueOf = String.valueOf(applicationInfo.targetSdkVersion);
                        }
                        break;
                    case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                        ApplicationInfo applicationInfo2 = context.getApplicationInfo();
                        if (applicationInfo2 != null) {
                            strValueOf = String.valueOf(applicationInfo2.minSdkVersion);
                        }
                        break;
                    case 24:
                        if (context.getPackageManager().hasSystemFeature("android.hardware.type.television")) {
                            strValueOf = "tv";
                        } else if (context.getPackageManager().hasSystemFeature("android.hardware.type.watch")) {
                            strValueOf = "watch";
                        } else if (context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
                            strValueOf = "auto";
                        } else if (context.getPackageManager().hasSystemFeature("android.hardware.type.embedded")) {
                            strValueOf = "embedded";
                        }
                        break;
                    default:
                        String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
                        if (installerPackageName != null) {
                            strValueOf = FirebaseCommonRegistrar.B(installerPackageName);
                        }
                        break;
                }
                return new o98.b(str, strValueOf);
            default:
                o79.d dVar = (o79.d) obj;
                try {
                    Trace.beginSection(str);
                    return dVar.H.B(fVar);
                } finally {
                    Trace.endSection();
                }
        }
    }

    @Override // io.sentry.hn
    public io.sentry.j C(io.sentry.j jVar, io.sentry.bl blVar) {
        j07.br brVar = (j07.br) this.CG;
        c48.m mVar = (c48.m) this.CH;
        io.sentry.j jVarC = brVar.K.C(jVar, blVar);
        if (jVarC == null) {
            return null;
        }
        mVar.C(jVarC, blVar);
        String str = jVarC.CJ;
        if (str != null) {
            jVarC.CJ = g59.j.C(str);
        }
        if (p70.q.H(jVarC.CK, "http")) {
            jVarC.K(Boolean.TRUE, "redacted_v1");
        }
        return jVarC;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x003e  */
    @Override // q4.k
    public boolean D() {
        boolean z;
        MainActivity mainActivity = (MainActivity) this.CG;
        c66.k kVar = (c66.k) this.CH;
        int i = MainActivity.LM;
        if (((Boolean) ((h94.cn) mainActivity.K5.getValue()).F.getValue()).booleanValue()) {
            z = true;
        } else {
            z = false;
            if (kVar != null && kVar.B && !((Boolean) ((h94.cn) mainActivity.K5.getValue()).D.getValue()).booleanValue()) {
                z = true;
            }
        }
        if (!z) {
            boolean z8 = !((Boolean) ((h94.cn) mainActivity.K5.getValue()).C.getValue()).booleanValue();
            Boolean boolValueOf = j07.t.F;
            if (boolValueOf == null) {
                boolValueOf = Boolean.valueOf(z8);
            }
            j07.t.F = boolValueOf;
        }
        return z;
    }

    public void F() {
        switch (this.CF) {
            case 8:
                l39.p pVar = (l39.p) this.CG;
                p69.g gVar = (p69.g) this.CH;
                synchronized (pVar.B) {
                    pVar.F = p52.bs.B5(pVar.F, gVar);
                }
                return;
            default:
                r3 r3Var = (r3) this.CG;
                p69.g gVar2 = (p69.g) this.CH;
                synchronized (((io.sentry.util.k) r3Var.CG)) {
                    r3Var.CJ = p52.bk.BF((Map) r3Var.CJ, gVar2);
                }
                return;
        }
    }

    @Override // io.sentry.fs
    public void H(io.sentry.cm cmVar) {
        byte b = this.CF;
        Object obj = this.CH;
        Object obj2 = this.CG;
        switch (b) {
            case 4:
                io.sentry.c7 c7Var = (io.sentry.c7) obj;
                if (p70.q.H(cmVar, ((j07.b3) obj2).C)) {
                    c7Var.BX();
                }
                break;
            default:
                io.sentry.c7 c7Var2 = (io.sentry.c7) obj2;
                io.sentry.cm cmVar2 = (io.sentry.cm) obj;
                if (cmVar == null) {
                    c7Var2.BS(cmVar2);
                }
                break;
        }
    }

    @Override // o09.d
    public Object P(o09.m mVar) {
        switch (this.CF) {
            case 10:
                b64.q qVar = (b64.q) this.CG;
                ExecutorService executorService = (ExecutorService) this.CH;
                if (!mVar.V()) {
                    return o09.q.G(b64.q.B7(mVar));
                }
                String str = (String) ((Pair) mVar.Q()).first;
                String str2 = (String) ((Pair) mVar.Q()).second;
                o76.h hVar = (o76.h) qVar.CG;
                hVar.B();
                o76.k kVar = hVar.D;
                String str3 = kVar.B;
                hVar.B();
                return ((n60.d) qVar.CF).G(new n60.g(o96.p.C(hVar), kVar.C, str3, str, str2, "fcm-25.1.3")).K(executorService, new o96.m(str));
            default:
                m73.j jVar = (m73.j) this.CG;
                String str4 = (String) this.CH;
                synchronized (jVar) {
                    ((d0.j) jVar.CH).remove(str4);
                    break;
                }
                return mVar;
        }
    }

    @Override // io.sentry.fw
    public void R(io.sentry.c7 c7Var) {
        byte b = this.CF;
        Object obj = this.CH;
        Object obj2 = this.CG;
        switch (b) {
            case 3:
                c7Var.C7(new io.sentry.android.core.f((ActivityLifecycleIntegration) obj2, c7Var, (io.sentry.cm) obj));
                break;
            default:
                io.sentry.protocol.bg bgVar = new io.sentry.protocol.bg();
                bgVar.CG = (String) obj2;
                Map mapSingletonMap = Collections.singletonMap("current_organization_id", new k32.dg((String) obj).B);
                mapSingletonMap.getClass();
                bgVar.CM = io.sentry.util.c.Q(mapSingletonMap);
                c7Var.BB(bgVar);
                break;
        }
    }
}
