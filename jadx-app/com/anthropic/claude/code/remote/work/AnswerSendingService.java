package com.anthropic.claude.code.remote.work;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import b61.g;
import c09.b0;
import c17.bd;
import e99.q;
import f36.lc;
import f36.v0;
import f37.b;
import g16.p;
import java.util.List;
import java.util.UUID;
import m90.jm;
import o58.b4;
import p51.b2;
import p51.j;
import p52.v;
import p80.h;
import p80.l;
import p80.m;
import p82.c;
import p90.b8;
import p90.b9;
import p93.b3;
import z7.d;

/* JADX INFO: loaded from: classes4.dex */
public final class AnswerSendingService extends Service implements p {
    public static final long CJ;
    public static final long CK;
    public static final /* synthetic */ int CL = 0;
    public final p51.p CF = j.D(new v0(this));
    public int CG;
    public int CH;

    static {
        h hVar = p80.j.CG;
        m mVar = m.SECONDS;
        CJ = l.W(150, mVar);
        CK = l.W(2, mVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object B(String str, lc lcVar) {
        c cVarBM;
        j.F(lcVar.CG);
        if (!lcVar.CH) {
            Context applicationContext = getApplicationContext();
            applicationContext.getClass();
            b0 b0VarJ = b0.J(applicationContext);
            b0VarJ.getClass();
            int length = str.length();
            byte b = 0;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            if (length == 32) {
                cVarBM = jm.BM(str);
            } else {
                if (length != 36) {
                    b4.L(jm.BL(str), str.length());
                    return null;
                }
                cVarBM = jm.BN(str);
            }
            UUID uuid = new UUID(cVarBM.CF, cVarBM.CG);
            bd bdVarB2 = b0VarJ.D.B2();
            List listS = v.S(String.valueOf(uuid));
            StringBuilder sbV = d.V("SELECT id, state, output, run_attempt_count, generation, required_network_type, required_network_request, requires_charging, requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason, worker_class_name FROM workspec WHERE id IN (");
            h47.d.BG(listS.size(), sbV);
            sbV.append(")");
            b3 b3Var = new b3(p93.v.B0(new c17.b4(h47.d.BP(bdVarB2.B, true, new String[]{"WorkTag", "WorkProgress", "workspec"}, new g((Object) sbV.toString(), (Object) listS, (Object) bdVarB2, (byte) 1)))), new b(b, 3, objArr2 == true ? 1 : 0), (byte) 1);
            q qVar = new q((byte) 15, 2, objArr == true ? 1 : 0);
            lcVar.CH = true;
            Object objB9 = p93.v.B9(b3Var, qVar, lcVar);
            p59.b bVar = p59.b.CF;
            if (objB9 == bVar) {
                return bVar;
            }
        }
        return b2.B;
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final void onDestroy() {
        b9.Q((b8) this.CF.getValue(), null);
        super.onDestroy();
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x003b, code lost:
    
        if (r6.CG > 0) goto L20;
     */
    @Override // android.app.Service
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int onStartCommand(android.content.Intent r7, int r8, int r9) {
        /*
            r6 = this;
            r6.CH = r9
            r3 = 0
            if (r7 == 0) goto Lb
            java.lang.String r0 = "work_id"
            java.lang.String r3 = g28.c.Q(r7, r0)
        Lb:
            if (r3 == 0) goto L58
            int r4 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Exception -> L35
            r1 = 34
            r5 = 2048(0x800, float:2.87E-42)
            if (r4 >= r1) goto L16
            r5 = 0
        L16:
            android.content.Context r0 = r6.getApplicationContext()     // Catch: java.lang.Exception -> L35
            r0.getClass()     // Catch: java.lang.Exception -> L35
            android.app.Notification r0 = g39.b5.G(r0)     // Catch: java.lang.Exception -> L35
            r2 = 503(0x1f7, float:7.05E-43)
            if (r4 < r1) goto L29
            b18.s.Z(r6, r2, r0, r5)     // Catch: java.lang.Exception -> L35
            goto L3d
        L29:
            r1 = 29
            if (r4 < r1) goto L31
            b18.s.X(r6, r2, r0, r5)     // Catch: java.lang.Exception -> L35
            goto L3d
        L31:
            r6.startForeground(r2, r0)     // Catch: java.lang.Exception -> L35
            goto L3d
        L35:
            r0 = move-exception
            f07.l.BW(r0)
            int r0 = r6.CG
            if (r0 <= 0) goto L58
        L3d:
            int r0 = r6.CG
            int r0 = r0 + 1
            r6.CG = r0
            p51.p r0 = r6.CF
            java.lang.Object r0 = r0.getValue()
            p90.b8 r0 = (p90.b8) r0
            e92.d2 r1 = new e92.d2
            r2 = 23
            r1.<init>(r6, r3, r2)
            r2 = 0
            r3 = 3
            p90.b9.BF(r0, r2, r2, r1, r3)
            goto L61
        L58:
            int r0 = r6.CG
            if (r0 != 0) goto L61
            int r0 = r6.CH
            r6.stopSelf(r0)
        L61:
            r0 = 2
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.code.remote.work.AnswerSendingService.onStartCommand(android.content.Intent, int, int):int");
    }

    @Override // android.app.Service
    public final void onTimeout(int i) {
        stopSelf();
    }
}
