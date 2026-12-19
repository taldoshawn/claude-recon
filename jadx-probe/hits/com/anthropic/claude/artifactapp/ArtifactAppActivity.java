package com.anthropic.claude.artifactapp;

import android.content.Intent;
import android.os.Bundle;
import androidx.lifecycle.LifecycleDestroyedException;
import com.anthropic.claude.ui.composeactivity.b;
import d2.fs;
import d37.gm;
import d37.hw;
import d38.cl;
import d38.cn;
import d38.gf;
import d40.l;
import d54.ss;
import d70.bg;
import d72.px;
import d72.r5;
import d72.rf;
import d77.fr;
import d79.b3;
import d79.r;
import d79.s;
import f07.bv;
import g16.p;
import h59.c;
import h80.b1;
import h9.bf;
import h9.cf;
import h9.cj;
import h9.ct;
import i14.g;
import i51.m;
import i9.k;
import j83.h0;
import k56.n4;
import l01.bd;
import p51.b2;
import p51.h;
import p51.j;
import p80.n;
import p90.b4;
import p90.b9;
import p90.bm;
import p90.cx;
import p91.d;
import p96.q;
import p98.f;
import z9.c0;
import z9.w;
import z9.x;

/* JADX INFO: loaded from: classes3.dex */
public final class ArtifactAppActivity extends b implements p {
    public static final /* synthetic */ int KV = 0;
    public r KG;
    public n KH;
    public cx KJ;
    public b3 KL;
    public g33.n KM;
    public boolean KN;
    public h0 KQ;
    public final h K5 = j.C(1, new d79.j(this, 0));
    public final h K6 = j.C(1, new d79.j(this, 1));
    public final h K7 = j.C(1, new d79.j(this, 2));
    public final h K8 = j.C(1, new d79.j(this, 3));
    public final h K9 = j.C(1, new d79.j(this, 4));
    public final h KB = j.C(1, new d79.j(this, 5));
    public final h KC = j.C(1, new d79.j(this, 6));
    public final h KD = j.C(1, new d79.j(this, 7));
    public final cj KF = h9.j.BH(null);
    public final cf KK = new cf(0);
    public i14.j KP = g.B;
    public final cj KR = h9.j.BH(null);
    public final cj KS = h9.j.BH(null);
    public final cj KT = h9.j.BH(null);

    public final Object B0(r rVar, d79.g gVar) {
        Object objBX = gVar.CH;
        j.F(objBX);
        if (gVar.CK) {
            rVar = gVar.CG;
        } else {
            b4 b4VarC = ((g12.j) this.K7.getValue()).C();
            fr frVar = new fr(this, rVar, (byte) 3);
            gVar.CG = rVar;
            gVar.CK = true;
            objBX = b9.BX(b4VarC, frVar, gVar);
            p59.b bVar = p59.b.CF;
            if (objBX == bVar) {
                return bVar;
            }
        }
        boolean z = false;
        if (((Boolean) objBX).booleanValue() && !((b1) this.K9.getValue()).D(rVar.C).C) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public final void B1() {
        if (getLifecycle().C().B(w.CJ)) {
            B2(null);
        } else {
            this.KN = true;
            finishAndRemoveTask();
        }
    }

    public final void B2(r rVar) {
        if (isFinishing()) {
            return;
        }
        if (rVar == null) {
            startActivity(bv.R(this));
        } else {
            Intent intentPutExtra = h69.p.D(this, c.ARTIFACTS, rVar.C, rVar.D).putExtra("com.anthropic.claude.artifactapp.extra.PIN", d79.p.M(rVar));
            intentPutExtra.getClass();
            startActivity(intentPutExtra.addFlags(268435456));
        }
        this.KN = true;
        finishAndRemoveTask();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003c  */
    /* JADX WARN: Code duplicated, block: B:15:0x004e A[RETURN] */
    public final Object B3(r rVar, bg bgVar) {
        Object objBZ;
        p59.b bVar;
        j.F(bgVar.CG);
        if (!bgVar.CH) {
            x lifecycle = getLifecycle();
            f fVar = bm.B;
            d dVar = q.B.CK;
            boolean zFD = dVar.FD(bgVar.getContext());
            w wVar = w.CJ;
            if (zFD) {
                gf gfVar = new gf(this, rVar, (byte) 7);
                bgVar.CH = true;
                objBZ = l58.b.BZ(lifecycle, wVar, zFD, dVar, gfVar, bgVar);
                bVar = p59.b.CF;
                if (objBZ == bVar) {
                    return bVar;
                }
            } else {
                if (lifecycle.C() == w.CF) {
                    throw new LifecycleDestroyedException(null);
                }
                if (lifecycle.C().compareTo(wVar) >= 0) {
                    B2(rVar);
                } else {
                    gf gfVar2 = new gf(this, rVar, (byte) 7);
                    bgVar.CH = true;
                    objBZ = l58.b.BZ(lifecycle, wVar, zFD, dVar, gfVar2, bgVar);
                    bVar = p59.b.CF;
                    if (objBZ == bVar) {
                        return bVar;
                    }
                }
            }
        }
        return b2.B;
    }

    public final void B4(g16.b2 b2Var, r rVar, boolean z) {
        cx cxVar = this.KJ;
        if ((cxVar == null || !cxVar.F()) && rVar.F) {
            this.KJ = b9.BF(c0.G(this), null, 0, new hw((Object) b2Var, (Object) rVar, (Object) this, z, (byte) 5), 3);
        }
    }

    public final void B5(g16.b2 b2Var) {
        this.KF.setValue(b2Var != null ? new g53.f(b2Var) : null);
    }

    public final void B6(Intent intent) {
        r rVarBF = rf.BF(intent.getData());
        String strQ = g28.c.Q(intent, "com.anthropic.claude.artifactapp.extra.LABEL");
        s sVar = (rVarBF == null || strQ == null) ? null : new s(rVarBF, strQ, g28.c.Q(intent, "com.anthropic.claude.artifactapp.extra.ICON"), g28.c.Q(intent, "com.anthropic.claude.artifactapp.extra.TINT"), g28.c.Q(intent, "com.anthropic.claude.artifactapp.extra.SHAPE"));
        if (sVar == null) {
            return;
        }
        Bundle extras = intent.getExtras();
        intent.replaceExtras((Bundle) null);
        b9.BF(c0.G(this), null, 0, new l((Object) this, (Object) intent, (Object) extras, (Object) sVar, (byte) 22), 3);
    }

    @Override // com.anthropic.claude.ui.composeactivity.b
    public final void P(boolean z) {
        if (z) {
            ((m) this.KB.getValue()).H(this);
        }
    }

    public final void W(bd bdVar, r rVar, h9.m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(1650664828);
        if (g51.d.JF(bfVar, g51.d.GB(bfVar, this, i, g51.d.H7(bfVar, rVar, i, g51.d.H4(bfVar, bdVar, i, i))))) {
            gm.D(null, (p69.b) g51.r.C(bfVar, false, new px((byte) 20)), null, k.G(1713915324, new d79.c(bdVar, this, rVar), bfVar), bfVar, 3126, 4);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new b00.q((Object) this, (Object) bdVar, (Object) rVar, i, (byte) 28);
        }
    }

    public final g16.b2 X() {
        g53.f fVar = (g53.f) this.KF.getValue();
        if (fVar != null) {
            return fVar.B;
        }
        return null;
    }

    public final Object Z(r rVar, d79.g gVar) {
        Object objBX = gVar.CH;
        j.F(objBX);
        if (gVar.CK) {
            rVar = gVar.CG;
        } else {
            b4 b4VarC = ((g12.j) this.K7.getValue()).C();
            d77.p pVar = new d77.p(this, rVar, (byte) 3);
            gVar.CG = rVar;
            gVar.CK = true;
            objBX = b9.BX(b4VarC, pVar, gVar);
            p59.b bVar = p59.b.CF;
            if (objBX == bVar) {
                return bVar;
            }
        }
        boolean z = false;
        if (((Boolean) objBX).booleanValue() && !((b1) this.K9.getValue()).D(rVar.C).C) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x005e  */
    /* JADX WARN: Code duplicated, block: B:20:0x0077  */
    @Override // com.anthropic.claude.ui.composeactivity.b, b6.s, p4.f, android.app.Activity
    public final void onCreate(Bundle bundle) {
        boolean z;
        boolean z8;
        super.onCreate(bundle);
        n4.P.G(this).C();
        boolean z10 = false;
        if (g16.q.C == null) {
            B2(null);
            return;
        }
        ((m) this.KB.getValue()).C(this, i51.s.CH);
        r rVarBF = rf.BF(getIntent().getData());
        if (rVarBF == null) {
            B2(null);
            return;
        }
        this.KG = rVarBF;
        h0 h0Var = new h0((c68.b1) this.KC.getValue(), new fs(this, z10, (byte) 15), (byte) 28);
        this.KQ = h0Var;
        if (bundle == null) {
            z = (getIntent().getFlags() & 1048576) == 0;
        }
        if (z) {
            h0Var.CJ = Boolean.FALSE;
        }
        if (z) {
            Intent intent = getIntent();
            intent.getClass();
            z8 = g28.c.R(intent, "com.anthropic.claude.artifactapp.extra.PIN") ? false : true;
        }
        Intent intent2 = getIntent();
        intent2.getClass();
        B6(intent2);
        c00.h.F(getOnBackPressedDispatcher(), this, new r5(rVarBF, this, (byte) 9), 2);
        b9.BF(c0.G(this), null, 0, new d79.h(this, rVarBF, h0Var, z8), 3);
        k30.b.B9(this, (k62.b) ss.H(k62.b.class, null), new i9.d(-1211728056, new d79.c(this, l01.b.J(this, this.CG), rVarBF), true));
    }

    @Override // b6.s, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        h0 h0Var = this.KQ;
        if (h0Var != null) {
            h0Var.CJ = Boolean.valueOf(X() != null);
        }
        B6(intent);
    }

    @Override // com.anthropic.claude.ui.composeactivity.b, android.app.Activity
    public final void onPause() {
        super.onPause();
        r rVar = this.KG;
        if (rVar != null) {
            g33.n nVar = this.KM;
            boolean zD = nVar != null ? nVar.D() : ((b1) this.K9.getValue()).D(rVar.C).C;
            if (isFinishing() && !this.KN && zD) {
                startActivity(bv.R(this));
            }
        }
    }

    @Override // com.anthropic.claude.ui.composeactivity.b, android.app.Activity
    public final void onResume() {
        g16.b2 b2VarX;
        r rVar;
        b3 b3Var;
        super.onResume();
        if (isFinishing() || ((d59.h) this.K8.getValue()).F() || (b2VarX = X()) == null) {
            return;
        }
        g53.f fVar = new g53.f(b2VarX);
        if (b2VarX.K()) {
            fVar = null;
        }
        g16.b2 b2Var = fVar != null ? fVar.B : null;
        if (b2Var == null || (rVar = this.KG) == null || (b3Var = this.KL) == null || !b3Var.D(rVar)) {
            return;
        }
        h0 h0Var = this.KQ;
        if (h0Var != null) {
            h0Var.BK(rVar);
        }
        ((cl) ((cn) b2Var.G(cn.class, null))).K();
        B4(b2Var, rVar, false);
    }

    @Override // com.anthropic.claude.ui.composeactivity.b, android.app.Activity
    public final void onStart() {
        g16.b2 b2VarX;
        b3 b3Var;
        super.onStart();
        r rVar = this.KG;
        if (rVar == null || (b2VarX = X()) == null) {
            return;
        }
        if (b2VarX.K() || !d79.p.C(rVar, this, (g56.b9) this.K6.getValue()) || ((b1) this.K9.getValue()).D(rVar.C).C || !((b3Var = this.KL) == null || b3Var.D(rVar))) {
            B5(null);
            B2(null);
        }
    }

    @Override // android.app.Activity
    public final void onStop() {
        super.onStop();
        h0 h0Var = this.KQ;
        if (h0Var != null) {
            h0Var.CJ = null;
        }
    }
}
