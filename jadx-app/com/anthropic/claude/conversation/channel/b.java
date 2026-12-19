package com.anthropic.claude.conversation.channel;

import d27.g;
import d58.t;
import e99.q;
import f34.kp;
import f41.kn;
import f44.dp;
import p51.j;
import p90.b0;
import p90.b9;
import p90.cx;
import p99.h;

/* JADX INFO: loaded from: classes5.dex */
public final class b {
    public static final d27.c F = new d27.c(new StopAsk$UnansweredStopException());
    public final String B;
    public final long C;
    public final b0 D = b9.C();

    public b(String str, long j) {
        this.B = str;
        this.C = j;
    }

    public final Object B(p96.f fVar, kp kpVar, dp dpVar) throws Throwable {
        cx cxVarBF;
        Object objF = dpVar.CG;
        p58.f fVar2 = null;
        if (dpVar.CH) {
            cxVarBF = (cx) dpVar.CJ;
            try {
                j.F(objF);
            } catch (Throwable th) {
                th = th;
                cxVarBF.J(null);
                throw th;
            }
        } else {
            j.F(objF);
            b0 b0VarC = b9.C();
            cxVarBF = b9.BF(fVar, null, 0, new kn(b0VarC, kpVar), 3);
            try {
                h hVar = new h(dpVar.getContext());
                int i = 2;
                hVar.J(b0VarC.BL(), new q((byte) 24, i, fVar2));
                hVar.J(this.D.BL(), new t((byte) 26, i, fVar2));
                dpVar.CJ = cxVarBF;
                dpVar.CH = true;
                objF = h.F(hVar, dpVar);
                p59.b bVar = p59.b.CF;
                if (objF == bVar) {
                    return bVar;
                }
            } catch (Throwable th2) {
                th = th2;
                cxVarBF.J(null);
                throw th;
            }
        }
        g gVar = (g) objF;
        cxVarBF.J(null);
        return gVar;
    }
}
