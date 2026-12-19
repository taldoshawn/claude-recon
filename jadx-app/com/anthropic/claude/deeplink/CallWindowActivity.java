package com.anthropic.claude.deeplink;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Build;
import b6.s;
import d44.d7;
import d54.m5;
import d54.ss;
import d71.m4;
import d89.lf;
import d89.ln;
import g16.p;
import g16.q;
import g59.b1;
import g74.n;
import g81.d;
import h94.f;
import java.util.concurrent.CancellationException;
import p51.b2;
import p51.j;
import p51.l;
import p51.m;
import p70.b8;
import p90.b4;
import p90.b9;
import p90.cx;
import z9.c0;
import z9.c6;
import z9.c7;

/* JADX INFO: loaded from: classes5.dex */
public final class CallWindowActivity extends s implements p {
    public static final /* synthetic */ int CH = 0;
    public final c7 CF = new c7(b8.B(b.class), new d(this, (byte) 1), new d(this, (byte) 0), new d(this, (byte) 2));
    public cx CG;

    public static final class b extends c6 {
        public boolean C;
    }

    public static boolean L() {
        Object lVar;
        lf lfVar;
        f fVar;
        if (q.C != null) {
            try {
                lVar = (ln) p.J().J().G(ln.class, null);
            } catch (Throwable th) {
                lVar = new l(th);
            }
            if (lVar instanceof l) {
                lVar = null;
            }
            ln lnVar = (ln) lVar;
            if (lnVar != null && (((lfVar = lnVar.N) == null || lfVar.C.B) && (fVar = lnVar.X) != null && ((Boolean) fVar.invoke()).booleanValue())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0098  */
    public final void H(Intent intent, ActivityManager.AppTask appTask) {
        Object lVar;
        Object lVar2;
        boolean z;
        Object lVar3 = b2.B;
        if (q.C != null) {
            ((m5) ss.H(m5.class, null)).CF.B7();
        }
        Intent intentBB = g04.b.BB(intent, new ComponentName(this, "com.anthropic.claude.mainactivity.AppOnlyMainActivity"));
        if (appTask != null) {
            try {
                appTask.moveToFront();
                lVar = lVar3;
            } catch (Throwable th) {
                lVar = new l(th);
            }
            Throwable thB = m.B(lVar);
            if (thB != null) {
                b1 b1Var = b1.B;
                b1.C("CallWindow: couldn't use the call's window; letting Android pick the window", new g59.b2[]{new g59.b2("step", "bring it up"), g04.b.BH("error", thB)}, "Log");
            }
            boolean z8 = lVar instanceof l;
            if (Build.VERSION.SDK_INT >= 30) {
                try {
                    lVar2 = Boolean.valueOf(((d7) p.J().J().G(d7.class, null)).B);
                } catch (Throwable th2) {
                    lVar2 = new l(th2);
                }
                Throwable thB2 = m.B(lVar2);
                if (thB2 != null) {
                    b1 b1Var2 = b1.B;
                    b1.C("CallWindow: couldn't read link routing; starting the tap plainly", new g59.b2[]{g04.b.BH("error", thB2)}, "Log");
                }
                Boolean bool = Boolean.FALSE;
                if (lVar2 instanceof l) {
                    lVar2 = bool;
                }
                z = ((Boolean) lVar2).booleanValue();
            }
            if (!z8 && z) {
                try {
                    appTask.startActivity(this, intentBB, null);
                } catch (Throwable th3) {
                    lVar3 = new l(th3);
                }
                Throwable thB3 = m.B(lVar3);
                if (thB3 != null) {
                    b1 b1Var3 = b1.B;
                    b1.C("CallWindow: couldn't use the call's window; letting Android pick the window", new g59.b2[]{new g59.b2("step", "start in it"), g04.b.BH("error", thB3)}, "Log");
                }
                if (!(lVar3 instanceof l)) {
                    return;
                }
            }
        }
        startActivity(intentBB);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004c  */
    public final Object K(g36.q qVar) {
        Object lVar;
        g74.b1 b1Var;
        g74.b1 b1Var2;
        Object objBX = qVar.CG;
        p59.b bVar = p59.b.CF;
        try {
            if (qVar.CH) {
                j.F(objBX);
            } else {
                j.F(objBX);
                if (q.C == null) {
                    b1Var = null;
                } else {
                    try {
                        lf lfVar = ((ln) p.J().J().G(ln.class, null)).N;
                        if (lfVar == null || (b1Var2 = (g74.b1) lfVar.C.K) == null) {
                            lVar = null;
                        } else {
                            boolean zS = ((n) p.J().J().G(n.class, null)).S(b1Var2.B);
                            lVar = b1Var2;
                            if (!zS) {
                                lVar = null;
                            }
                        }
                    } catch (Throwable th) {
                        lVar = new l(th);
                    }
                    boolean z = lVar instanceof l;
                    Object obj = lVar;
                    if (z) {
                        obj = null;
                    }
                    b1Var = (g74.b1) obj;
                }
                if (b1Var == null) {
                    return null;
                }
                int i = b1Var.B;
                b4 b4VarC = ((g12.j) p.J().J().G(g12.j.class, null)).C();
                m4 m4Var = new m4((Object) this, i, (byte) 4);
                qVar.CH = true;
                objBX = b9.BX(b4VarC, m4Var, qVar);
                if (objBX == bVar) {
                    return bVar;
                }
            }
            return (ActivityManager.AppTask) objBX;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        if (this.CG != null) {
            return;
        }
        if (((b) this.CF.getValue()).C) {
            finish();
        } else {
            this.CG = b9.BF(c0.G(this), null, 0, new com.anthropic.claude.deeplink.b(this), 3);
        }
    }

    @Override // android.app.Activity
    public final void onStop() {
        super.onStop();
        cx cxVar = this.CG;
        if (cxVar != null) {
            cxVar.J(null);
        }
        if (isChangingConfigurations() || isFinishing()) {
            return;
        }
        finish();
    }
}
