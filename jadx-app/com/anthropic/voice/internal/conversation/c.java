package com.anthropic.voice.internal.conversation;

import j77.f5;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import l19.l2;
import l19.q;
import l28.v;
import p51.k;
import p52.bk;
import p69.g;

/* JADX INFO: loaded from: classes6.dex */
public final class c {
    public final Object B;
    public final Object C;
    public final /* synthetic */ l2 D;

    public c(l2 l2Var, Object obj, Object obj2) {
        this.D = l2Var;
        this.B = obj;
        this.C = obj2;
    }

    public final Object B(String str, g gVar) {
        q qVar;
        l2 l2Var = this.D;
        boolean z = l2Var.B;
        Object objInvoke = gVar.invoke(this.B);
        Object obj = this.C;
        if (obj != null) {
            AtomicBoolean atomicBoolean = l2Var.D;
            if (atomicBoolean.get()) {
                qVar = null;
            } else {
                try {
                    qVar = new q(gVar.invoke(obj));
                } catch (Throwable th) {
                    if (!atomicBoolean.getAndSet(true)) {
                        AtomicReference atomicReference = v.B;
                        v.C(2);
                        List listT = p52.v.T("turn_timing_failed", str);
                        Map mapSingletonMap = Collections.singletonMap("turn_timing_step", str);
                        mapSingletonMap.getClass();
                        f5.C5(th, "voice: the media library's turn timing failed, so the SDK's counts for the rest of this call", 2, mapSingletonMap, listT, 48);
                    }
                    qVar = null;
                }
            }
            if (qVar != null) {
                Object obj2 = qVar.CF;
                if (!p70.q.H(objInvoke, obj2) && !l2Var.F.getAndSet(true)) {
                    AtomicReference atomicReference2 = v.B;
                    v.C(2);
                    f5.C5(new TheTurnTimingsDiffer(), "voice: the SDK's and the media library's turn timing gave different answers. Reported once for each call.", 2, bk.BC(new k("turn_timing_step", str), new k("library_counts", Boolean.valueOf(z))), p52.v.T("turn_timing_differs", str), 32);
                }
                if (z) {
                    return obj2;
                }
            }
        }
        return objInvoke;
    }
}
