package f9;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.os.Build;
import android.util.Log;
import android.view.View;
import d54.fs;
import d62.b0;
import e4.z;
import f04.fh;
import f39.b3;
import f44.pw;
import h9.bf;
import h9.bs;
import h9.c6;
import h9.cj;
import h9.cs;
import h9.ct;
import j6.w;
import m1.c7;
import m3.b9;
import p0.b8;

/* JADX INFO: loaded from: classes2.dex */
public abstract class l {
    public static final i9.d B = new i9.d(636288403, new fs((byte) 7), false);
    public static final i9.d C = new i9.d(-1357803046, new fs((byte) 8), false);

    public static final void B(int i, h9.m mVar, w wVar, p69.j jVar) {
        bf bfVar = (bf) mVar;
        bfVar.CG(790527681);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.L(wVar) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= bfVar.N(jVar) ? 32 : 16;
        }
        if (bfVar.C1((i24 & 19) != 18, i24 & 1)) {
            Object objBV = bfVar.BV();
            bs bsVar = h9.l.B;
            if (objBV == bsVar) {
                objBV = new cj(null, bs.CH);
                bfVar.CQ(objBV);
            }
            c6 c6Var = (c6) objBV;
            Object objBV2 = bfVar.BV();
            if (objBV2 == bsVar) {
                objBV2 = new pw(c6Var, (byte) 9);
                bfVar.CQ(objBV2);
            }
            p69.b bVar = (p69.b) objBV2;
            b8 b8Var = m.B;
            g1.f fVarZ = fh.Z(C, bfVar, 6);
            h9.j.D(new cs[]{g1.j.C.B(G(bVar, bfVar, 2)), g1.j.B.B(fVarZ)}, i9.k.G(1070596993, new b3((Object) wVar, (Object) c6Var, jVar, (Object) fVarZ, (Object) bVar, (byte) 5), bfVar), bfVar, 48);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new b0(wVar, (i9.d) jVar, i, (byte) 10);
        }
    }

    public static final void C(int i, h9.m mVar, w wVar, p69.j jVar) {
        bf bfVar = (bf) mVar;
        bfVar.CG(155925518);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.L(wVar) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= bfVar.N(jVar) ? 32 : 16;
        }
        if (bfVar.C1((i24 & 19) != 18, i24 & 1)) {
            boolean z = bfVar.Q(g1.j.B) != null;
            boolean z8 = bfVar.Q(g1.j.C) != null;
            if (z && z8) {
                bfVar.CD(-1977187922);
                c7 c7VarD = z.D(j6.c.CF, true);
                int iHashCode = Long.hashCode(bfVar.BV);
                i9.j jVarS = bfVar.S();
                w wVarD = j6.b.D(bfVar, wVar);
                m3.h.JN.getClass();
                bfVar.CJ();
                if (bfVar.BT) {
                    bfVar.R(b9.L4);
                } else {
                    bfVar.CT();
                }
                h9.j.BW(bfVar, c7VarD, m3.g.G);
                h9.j.BW(bfVar, jVarS, m3.g.F);
                h9.j.BW(bfVar, Integer.valueOf(iHashCode), m3.g.H);
                h9.j.BR(bfVar);
                h9.j.BW(bfVar, wVarD, m3.g.D);
                e8.l.B6((i9.d) jVar, bfVar, Integer.valueOf((i24 >> 3) & 14), true, false);
            } else if (z) {
                bfVar.CD(-1976997706);
                D(i24 & 126, bfVar, wVar, jVar);
                bfVar.Z(false);
            } else if (z8) {
                bfVar.CD(-1976846922);
                m.F(i24 & 126, bfVar, wVar, jVar);
                bfVar.Z(false);
            } else {
                bfVar.CD(-1976716505);
                B(i24 & 126, bfVar, wVar, jVar);
                bfVar.Z(false);
            }
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new b0(wVar, (i9.d) jVar, i, (byte) 9);
        }
    }

    public static final void D(int i, h9.m mVar, w wVar, p69.j jVar) {
        bf bfVar = (bf) mVar;
        bfVar.CG(2064964257);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.L(wVar) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= bfVar.N(jVar) ? 32 : 16;
        }
        if (bfVar.C1((i24 & 19) != 18, i24 & 1)) {
            F((i24 & 14) | 48 | ((i24 << 3) & 896), bfVar, wVar, jVar);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new b0(wVar, (i9.d) jVar, i, (byte) 6);
        }
    }

    public static final void F(int i, h9.m mVar, w wVar, p69.j jVar) {
        bf bfVar = (bf) mVar;
        bfVar.CG(771959668);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.L(wVar) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= bfVar.N(null) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i24 |= bfVar.N(jVar) ? 256 : 128;
        }
        if (bfVar.C1((i24 & 147) != 146, i24 & 1)) {
            Object objBV = bfVar.BV();
            bs bsVar = h9.l.B;
            if (objBV == bsVar) {
                objBV = new cj(null, bs.CH);
                bfVar.CQ(objBV);
            }
            c6 c6Var = (c6) objBV;
            Object objBV2 = bfVar.BV();
            if (objBV2 == bsVar) {
                objBV2 = new pw(c6Var, (byte) 8);
                bfVar.CQ(objBV2);
            }
            h9.j.C(g1.j.C.B(G((p69.b) objBV2, bfVar, 0)), i9.k.G(-291176396, new f53.l((Object) wVar, (Object) c6Var, jVar, (byte) 5), bfVar), bfVar, 48);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new b0(wVar, (i9.d) jVar, i, (byte) 7);
        }
    }

    public static final k G(p69.b bVar, h9.m mVar, int i) {
        bf bfVar = (bf) mVar;
        View view = (View) bfVar.Q(m4.bf.H);
        boolean zL = bfVar.L(view);
        Object objBV = bfVar.BV();
        bs bsVar = h9.l.B;
        if (zL || objBV == bsVar) {
            objBV = new k(view, null, bVar);
            bfVar.CQ(objBV);
        }
        k kVar = (k) objBV;
        boolean zN = bfVar.N(kVar);
        Object objBV2 = bfVar.BV();
        if (zN || objBV2 == bsVar) {
            objBV2 = new b(kVar, (byte) 3);
            bfVar.CQ(objBV2);
        }
        h9.j.J(kVar, (p69.g) objBV2, bfVar);
        return kVar;
    }

    public static void H(PendingIntent pendingIntent) {
        int i = Build.VERSION.SDK_INT;
        if (i < 34) {
            pendingIntent.send();
            return;
        }
        try {
            ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
            if (i >= 36) {
                activityOptionsMakeBasic.setPendingIntentBackgroundActivityStartMode(4);
            } else {
                activityOptionsMakeBasic.setPendingIntentBackgroundActivityStartMode(1);
            }
            pendingIntent.send(activityOptionsMakeBasic.toBundle());
        } catch (PendingIntent.CanceledException e) {
            Log.e("TextClassification", "error sending pendingIntent: " + pendingIntent + " error: " + e);
        }
    }
}
