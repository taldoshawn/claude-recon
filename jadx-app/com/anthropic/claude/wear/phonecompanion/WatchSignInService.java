package com.anthropic.claude.wear.phonecompanion;

import android.os.HandlerThread;
import android.os.Looper;
import g16.p;
import j83.xc;
import java.util.Collection;
import k81.s;
import k83.f;
import m90.jk;
import o10.x;
import o10.z;
import p51.j;
import p59.b;
import p70.q;
import p80.h;
import p80.l;
import p80.m;

/* JADX INFO: loaded from: classes5.dex */
public final class WatchSignInService extends z implements p {
    public static final long JX;
    public static final /* synthetic */ int JZ = 0;
    public final p51.p CP = j.D(new s((byte) 0));

    static {
        long j = f.B;
        h hVar = p80.j.CG;
        JX = p80.j.B1(j, l.W(8, m.SECONDS));
    }

    public final Object B9(String str, xc xcVar) {
        Object objBK = xcVar.CG;
        j.F(objBK);
        boolean z = true;
        if (xcVar.CH) {
            str = (String) xcVar.CJ;
        } else {
            o09.m mVarBP = x.D(this).BP();
            mVarBP.getClass();
            xcVar.CJ = str;
            xcVar.CH = true;
            objBK = jk.BK(mVarBP, null, xcVar);
            b bVar = b.CF;
            if (objBK == bVar) {
                return bVar;
            }
        }
        objBK.getClass();
        Iterable<o10.s> iterable = (Iterable) objBK;
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            z = false;
        } else {
            for (o10.s sVar : iterable) {
                if (!q.H(sVar.getId(), str) || !sVar.F()) {
                }
            }
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override // o10.z
    public final Looper G() {
        Looper looper = ((HandlerThread) this.CP.getValue()).getLooper();
        looper.getClass();
        return looper;
    }
}
