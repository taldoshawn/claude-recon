package com.anthropic.claude.mainactivity;

import android.app.KeyguardManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import b00.b1;
import b6.bq;
import b6.br;
import b6.z;
import c70.vp;
import c70.w2;
import com.anthropic.claude.mainactivity.AssistantOverlayActivity;
import com.anthropic.claude.ui.composeactivity.b;
import d01.c;
import d37.bh;
import d37.dl;
import d37.gm;
import d38.cl;
import d38.cn;
import d54.ss;
import d68.fs;
import d72.nh;
import d89.fx;
import d89.h6;
import d89.h9;
import d89.ln;
import d89.mg;
import d89.mk;
import d92.bt;
import d98.b46;
import d98.b50;
import d98.b55;
import d98.b84;
import d98.cq2;
import d98.cq6;
import d98.cw;
import d98.d9;
import d98.db;
import d98.gd;
import d98.n2;
import d98.sp;
import d98.sq;
import e4.cx;
import e4.dn;
import e89.c2;
import e89.c5;
import f04.dr;
import f34.q5;
import f36.ts;
import f4.ct;
import g16.b2;
import g16.p;
import g51.d;
import g51.r;
import g53.q;
import g66.bg;
import h0.kt;
import h14.g6;
import h14.gk;
import h14.gz;
import h34.kf;
import h43.b5;
import h75.hb;
import h75.j3;
import h83.cv;
import h9.bf;
import h9.bs;
import h9.c6;
import h9.cj;
import h9.cs;
import h9.l;
import h9.m;
import h91.bn;
import h93.b4;
import h93.bj;
import h94.f;
import h94.s;
import h94.t;
import h94.v;
import h94.w;
import h94.x;
import i33.bx;
import i9.k;
import j78.cf;
import j93.b3;
import k32.bp;
import k54.bc_;
import k64.n;
import l01.bd;
import m4.cm;
import org.chromium.net.R;
import p51.h;
import p51.j;
import p69.g;
import p90.b9;
import z9.c0;

/* JADX INFO: loaded from: classes5.dex */
public final class AssistantOverlayActivity extends b implements p {
    public static final /* synthetic */ int KS = 0;
    public boolean KJ;
    public String KK;
    public boolean KL;
    public q KM;
    public dr KN;
    public boolean KP;
    public final h K5 = j.C(1, new x(this, 2));
    public final h K6 = j.C(1, new x(this, 3));
    public final h K7 = j.C(1, new x(this, 4));
    public final h K8 = j.C(1, new x(this, 5));
    public final h K9 = j.C(1, new x(this, 6));
    public final h KB = j.C(1, new x(this, 7));
    public final h KC = j.C(1, new x(this, 8));
    public final h KD = j.C(1, new x(this, 9));
    public final h KF = j.C(1, new x(this, 10));
    public final h KG = j.C(1, new x(this, 0));
    public final h KH = j.C(1, new x(this, 1));
    public final cj KQ = h9.j.BH(s.CH);
    public final f KR = new f(this, (byte) 0);

    public static void B9(AssistantOverlayActivity assistantOverlayActivity, String str, Context context, int i) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            context = assistantOverlayActivity;
        }
        boolean z = (i & 4) == 0;
        assistantOverlayActivity.B3();
        context.startActivity(assistantOverlayActivity.BB(str, z));
        assistantOverlayActivity.finish();
    }

    public final void B0(String str, k54.p pVar, m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(-1904275207);
        if (d.JF(bfVar, d.GB(bfVar, this, i, d.H7(bfVar, pVar, i, d.F(bfVar, str, i, i))))) {
            g6 g6VarC4 = f93.h.C4(null, gz.CF, null, false, null, false, null, null, null, null, (p69.b) ((p70.m) r.C(bfVar, bfVar.N(this), new h94.p(0, this, null, "", "3ac0ab794763", 0, (byte) 2))), (p69.b) ((p70.m) r.C(bfVar, bfVar.N(this), new h94.p(0, this, null, "", "3ac0ab794763", 0, (byte) 3))), bfVar, 48, 0, 2045);
            gk.C(g6VarC4, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1402da, bfVar), null, null, null, 0, null, null, null, null, null, null, null, false, false, null, 0.0f, false, null, k.G(-172473396, new ct((Object) g6VarC4, (Object) this, (Object) str, (Object) pVar, (byte) 20), bfVar), bfVar, 1572872, 805306368, 524220);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new j3((Object) this, (Object) str, (Object) pVar, i, (byte) 9);
        }
    }

    public final void B1(String str, b2 b2Var, k54.p pVar, p69.b bVar, m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(-524573071);
        if (d.J8(bfVar, d.GJ(bfVar, this, i, d.GF(bfVar, bVar, i, d.HB(bfVar, pVar, i, d.G7(bfVar, b2Var, i, d.F(bfVar, str, i, i))))))) {
            Object objBV = bfVar.BV();
            if (objBV == l.B) {
                objBV = new w();
                bfVar.CQ(objBV);
            }
            w wVar = (w) objBV;
            h9.j.J(p51.b2.B, (g) r.C(bfVar, bfVar.N(wVar), new h83.f(wVar, (byte) 18)), bfVar);
            h9.j.D(new cs[]{g17.b.B.B(b2Var), b1.B.B(wVar)}, k.G(1564891569, new h94.j(this, pVar, str, bVar, (byte) 1), bfVar), bfVar, 48);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new ts(this, str, b2Var, pVar, bVar, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0037  */
    public final void B2(final k54.p pVar, p69.b bVar, p69.b bVar2, i9.d dVar, m mVar, int i) {
        boolean z;
        bf bfVar = (bf) mVar;
        bfVar.CG(629011761);
        final byte b = 0;
        int iGJ = d.GJ(bfVar, this, i, d.GF(bfVar, dVar, i, d.GD(bfVar, bVar2, i, 0, d.G9(bfVar, bVar, i, 0, d.H4(bfVar, pVar, i, i)))));
        if (d.J8(bfVar, iGJ)) {
            if ((iGJ & 14) != 4) {
                z = false;
                if ((iGJ & 8) != 0 && bfVar.L(pVar)) {
                    z = true;
                }
            } else {
                z = true;
            }
            Object objBV = bfVar.BV();
            byte b44 = 0;
            if (z || objBV == l.B) {
                final byte b56 = 1;
                final hb hbVar = new hb(b56, this, null, "", "dcebef2f9398", b44, (byte) 28);
                bc_ bc_Var = pVar.B;
                g gVar = new g() { // from class: k54.m
                    @Override // p69.g
                    public final Object invoke(Object obj) {
                        byte b78 = b;
                        final p pVar2 = pVar;
                        hb hbVar2 = hbVar;
                        final String str = (String) obj;
                        switch (b78) {
                            case 0:
                                final byte b88 = 1;
                                return (Boolean) hbVar2.invoke(new p69.b() { // from class: k54.n
                                    @Override // p69.b
                                    public final Object invoke() {
                                        byte b100 = b88;
                                        String str2 = str;
                                        p pVar3 = pVar2;
                                        switch (b100) {
                                            case 0:
                                                Boolean bool = (Boolean) pVar3.D.invoke(str2);
                                                bool.getClass();
                                                return bool;
                                            default:
                                                Boolean bool2 = (Boolean) pVar3.C.invoke(str2);
                                                bool2.getClass();
                                                return bool2;
                                        }
                                    }
                                });
                            default:
                                final byte b100 = 0;
                                return (Boolean) hbVar2.invoke(new p69.b() { // from class: k54.n
                                    @Override // p69.b
                                    public final Object invoke() {
                                        byte b101 = b100;
                                        String str2 = str;
                                        p pVar3 = pVar2;
                                        switch (b101) {
                                            case 0:
                                                Boolean bool = (Boolean) pVar3.D.invoke(str2);
                                                bool.getClass();
                                                return bool;
                                            default:
                                                Boolean bool2 = (Boolean) pVar3.C.invoke(str2);
                                                bool2.getClass();
                                                return bool2;
                                        }
                                    }
                                });
                        }
                    }
                };
                objBV = new k54.p(bc_Var, gVar, new g() { // from class: k54.m
                    @Override // p69.g
                    public final Object invoke(Object obj) {
                        byte b78 = b56;
                        final p pVar2 = pVar;
                        hb hbVar2 = hbVar;
                        final String str = (String) obj;
                        switch (b78) {
                            case 0:
                                final byte b88 = 1;
                                return (Boolean) hbVar2.invoke(new p69.b() { // from class: k54.n
                                    @Override // p69.b
                                    public final Object invoke() {
                                        byte b101 = b88;
                                        String str2 = str;
                                        p pVar3 = pVar2;
                                        switch (b101) {
                                            case 0:
                                                Boolean bool = (Boolean) pVar3.D.invoke(str2);
                                                bool.getClass();
                                                return bool;
                                            default:
                                                Boolean bool2 = (Boolean) pVar3.C.invoke(str2);
                                                bool2.getClass();
                                                return bool2;
                                        }
                                    }
                                });
                            default:
                                final byte b100 = 0;
                                return (Boolean) hbVar2.invoke(new p69.b() { // from class: k54.n
                                    @Override // p69.b
                                    public final Object invoke() {
                                        byte b101 = b100;
                                        String str2 = str;
                                        p pVar3 = pVar2;
                                        switch (b101) {
                                            case 0:
                                                Boolean bool = (Boolean) pVar3.D.invoke(str2);
                                                bool.getClass();
                                                return bool;
                                            default:
                                                Boolean bool2 = (Boolean) pVar3.C.invoke(str2);
                                                bool2.getClass();
                                                return bool2;
                                        }
                                    }
                                });
                        }
                    }
                }, null, gVar);
                bfVar.CQ(objBV);
            }
            h9.j.D(new cs[]{cm.V.B((k54.p) objBV), fs.C.B((p70.m) r.C(bfVar, bfVar.N(this), new h94.p(0, this, null, "", "711bc842f4cb", 0, (byte) 4)))}, k.G(1052387441, new h94.m(this, bVar2, bVar, dVar, b44), bfVar), bfVar, 48);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new ts(i, (Object) this, (Object) pVar, (Object) bVar, (Object) bVar2, (Object) dVar, (byte) 28);
        }
    }

    public final String B3() {
        this.KJ = true;
        dr drVar = this.KN;
        if (drVar == null) {
            return this.KK;
        }
        if (B7() == null) {
            v vVar = (v) this.KQ.getValue();
            t tVar = vVar instanceof t ? (t) vVar : null;
            b2 b2Var = tVar != null ? tVar.B : null;
            boolean zC = true;
            if (b2Var != null) {
                g53.f fVar = new g53.f(b2Var);
                if (b2Var.K()) {
                    fVar = null;
                }
                b2 b2Var2 = fVar != null ? fVar.B : null;
                if (b2Var2 != null) {
                    g21.k kVar = ((h9) b2Var2.G(h9.class, null)).B;
                    fx.C.getClass();
                    zC = g21.p.C(kVar, fx.DC());
                }
            }
            if (zC) {
                this.KP = true;
                drVar.D = true;
                e98.k kVar2 = drVar.C;
                if (kVar2 != null) {
                    kVar2.invoke();
                }
                return null;
            }
        }
        return this.KK;
    }

    public final void B4() {
        if (this.KP) {
            return;
        }
        this.KP = true;
        dr drVar = this.KN;
        if (drVar != null) {
            drVar.D = true;
            e98.k kVar = drVar.C;
            if (kVar != null) {
                kVar.invoke();
            }
        }
        BF(h94.r.CH);
        nh.C6(B8(), this, mk.NAVIGATED_AWAY);
        finish();
    }

    public final void B5(boolean z) {
        if (z) {
            B9(this, null, null, 7);
        } else {
            B4();
        }
    }

    public final boolean B6(p69.b bVar) {
        h hVar = this.K7;
        if (((d59.h) hVar.getValue()).G(true)) {
            bVar.invoke();
        } else {
            getLifecycle().B(new d47.v(this, bVar, (byte) 2));
        }
        return ((d59.h) hVar.getValue()).F();
    }

    public final String B7() {
        String str = this.KK;
        if (str == null) {
            return null;
        }
        bp bpVar = new bp(str);
        String str2 = bpVar.B;
        bp bpVar2 = (bp) B8().H.CF.getValue();
        String str3 = bpVar2 != null ? bpVar2.B : null;
        if (!(str3 != null ? p70.q.H(str2, str3) : false)) {
            bpVar = null;
        }
        if (bpVar != null) {
            return bpVar.B;
        }
        return null;
    }

    public final ln B8() {
        return (ln) this.KH.getValue();
    }

    public final Intent BB(String str, boolean z) {
        Intent component = new Intent().setComponent(new ComponentName(this, "com.anthropic.claude.mainactivity.AppOnlyMainActivity"));
        component.addFlags(335544320);
        if (str != null) {
            component.setAction("android.intent.action.MAIN");
            component.addCategory("android.intent.category.LAUNCHER");
            component.putExtra("com.anthropic.claude.intent.extra.START_CHAT_CHAT_ID", str);
            component.putExtra("com.anthropic.claude.intent.extra.START_CHAT_MODE", "BELL_MODE");
            component.putExtra("com.anthropic.claude.intent.extra.START_CHAT_VOICE_ENTRY_SOURCE", "APP_INTENT");
            bp bpVar = (bp) B8().H.CF.getValue();
            String str2 = bpVar != null ? bpVar.B : null;
            if (str2 != null ? str2.equals(str) : false) {
                component.putExtra("com.anthropic.claude.intent.extra.START_CHAT_CARRIES_ON_A_CALL", true);
                return component;
            }
        } else if (z) {
            component.putExtra("com.anthropic.claude.intent.extra.START_CHAT_MODE", "DEFAULT");
        }
        return component;
    }

    public final t BC(b2 b2Var) {
        ((cl) ((cn) b2Var.G(cn.class, null))).K();
        bg bgVar = (bg) b2Var.G(bg.class, null);
        i14.f fVar = (i14.f) b2Var.G(i14.f.class, null);
        b9.BF(c0.G(this), null, 0, new h75.h9((Object) new mg(fVar.M, fVar, this, bgVar, (byte) 5), (Object) this, (Object) bgVar, (byte) 17), 3);
        return new t(b2Var);
    }

    public final Object BD(b2 b2Var, p69.b bVar, b5 b5Var) {
        Object objF = b5Var.CG;
        j.F(objF);
        int i = 0;
        if (b5Var.CJ) {
            bVar = (p69.b) b5Var.CL;
            b2Var = (b2) b5Var.CK;
        } else {
            g20.b bVar2 = (g20.b) b2Var.G(g20.b.class, null);
            if (dl.H(bVar2, c.CHAT)) {
                BF(h94.q.CH);
            }
            kf kfVar = new kf(2, (cn) b2Var.G(cn.class, null), null, "", "c3babd7031d7", i, (byte) 11);
            b5Var.CK = b2Var;
            b5Var.CL = bVar;
            b5Var.CJ = true;
            objF = dl.F(bVar2, kfVar, new bh((p58.f) b5Var, (byte) 2));
            p59.b bVar3 = p59.b.CF;
            if (objF == bVar3) {
                return bVar3;
            }
        }
        g35.h hVar = (g35.h) objF;
        boolean zF = ((d59.h) this.K7.getValue()).F();
        h94.r rVar = h94.r.CH;
        if (!zF) {
            bg bgVar = (bg) b2Var.L(bg.class, null);
            if (bgVar == null || !((g53.m) this.K8.getValue()).BB(bgVar.D, bgVar.F)) {
                if (b2Var.K()) {
                    B4();
                    return rVar;
                }
                if (hVar != null) {
                    cf.CK((n) this.KG.getValue(), hVar.B, null, k64.k.CG, null, false, 26);
                    B4();
                    return rVar;
                }
                if (!isFinishing()) {
                    return BC(b2Var);
                }
            } else if (!isFinishing()) {
                bVar.invoke();
                return rVar;
            }
        } else if (!isFinishing()) {
            B9(this, null, null, 7);
            return rVar;
        }
        return rVar;
    }

    public final void BF(v vVar) {
        cj cjVar = this.KQ;
        if (((v) cjVar.getValue()) instanceof h94.r) {
            return;
        }
        cjVar.setValue(vVar);
    }

    public final void BG(String str) {
        if (isFinishing()) {
            return;
        }
        k30.b.B9(this, (k62.b) ss.H(k62.b.class, null), new i9.d(-1465216766, new h94.g(this, l01.b.J(this, this), str), true));
    }

    public final void BH(String str, boolean z, boolean z8) {
        if (z) {
            c68.b1 b1Var = (c68.b1) this.KD.getValue();
            if (str == null) {
                str = null;
            }
            c68.m.H(b1Var, new c70.q(z8, str, (byte) 0));
        }
    }

    @Override // com.anthropic.claude.ui.composeactivity.b
    public final void K() {
    }

    @Override // com.anthropic.claude.ui.composeactivity.b
    public final void P(boolean z) {
        if (z) {
            ((i51.m) this.KF.getValue()).H(this);
        }
    }

    @Override // com.anthropic.claude.ui.composeactivity.b
    public final void S() {
        int iB7 = k3.k.B7(0L);
        br brVar = new br(iB7, iB7, new bq((byte) 0), 2);
        int iB8 = k3.k.B7(0L);
        z.B(this, brVar, new br(iB8, iB8, new bq((byte) 0), 2));
    }

    public final void W(bd bdVar, String str, m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(967144324);
        if (d.JF(bfVar, d.GB(bfVar, this, i, d.V(bfVar, str, i, d.H4(bfVar, bdVar, i, i))))) {
            gm.D(null, (p69.b) r.C(bfVar, false, new b4((byte) 11)), null, k.G(-783647932, new h94.g(bdVar, this, str), bfVar), bfVar, 3126, 4);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new j3((Object) this, (Object) bdVar, (Object) str, i, (byte) 8);
        }
    }

    public final void X(String str, k54.p pVar, p69.b bVar, m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(-668550458);
        int iGF = d.GF(bfVar, this, i, d.GB(bfVar, bVar, i, d.H7(bfVar, pVar, i, d.F(bfVar, str, i, i))));
        if (d.JC(bfVar, iGF)) {
            v vVar = (v) this.KQ.getValue();
            boolean zH = p70.q.H(vVar, s.CH);
            h94.q qVar = h94.q.CH;
            byte b = 0;
            if (zH || p70.q.H(vVar, qVar)) {
                bfVar.CD(-1023091345);
                j6.k kVar = j6.c.K2;
                cx cxVar = e4.q.G;
                j6.s sVar = j6.s.CF;
                g51.h.B(bfVar, dn.F(sVar, 1.0f), e4.b5.B(cxVar, kVar, bfVar, 54));
                h02.m.B(null, h02.s.JX, 0L, false, false, bfVar, 48, 29);
                e4.q.F(dn.K(sVar, 16.0f), bfVar);
                j6.w wVarC = n1.x.C(sVar, false, (g) r.C(bfVar, false, new h94.k(b)));
                String strS = g35.f.S(p70.q.H(vVar, qVar) ? R.string._0_resource_name_obfuscated_res_0x7f1402d7 : R.string._0_resource_name_obfuscated_res_0x7f1402d9, bfVar);
                b3 b3Var = j93.b4.B;
                kt.C(strS, wVarC, j93.b4.B(bfVar).B.BQ(), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, j93.b4.D(bfVar).W.B.N, bfVar, 0, 0, 131064);
                bfVar = bfVar;
                bfVar.Z(true);
                bfVar.Z(false);
            } else if (vVar instanceof t) {
                bfVar.CD(1768149259);
                int i24 = (iGF & 14) | 512;
                int i39 = iGF << 3;
                B1(str, ((t) vVar).B, pVar, bVar, bfVar, i24 | (i39 & 896) | (i39 & 7168) | (i39 & 57344));
                bfVar.Z(false);
            } else {
                if (!(vVar instanceof h94.r)) {
                    throw d37.b5.W(1768108797, false, bfVar);
                }
                bfVar.CD(1768152714);
                bfVar.Z(false);
            }
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new bj(this, str, pVar, bVar, false, i, (byte) 5);
        }
    }

    public final void Z(final String str, p69.b bVar, m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(-1592687525);
        int iGB = d.GB(bfVar, this, i, d.G7(bfVar, bVar, i, d.F(bfVar, str, i, i)));
        if (d.JF(bfVar, iGB)) {
            b55 b55Var = (b55) g17.b.C(b55.class, bfVar);
            h64.n nVar = (h64.n) g17.b.C(h64.n.class, bfVar);
            boolean zD = r.D(iGB, 4);
            Object objBV = bfVar.BV();
            bs bsVar = l.B;
            if (zD || objBV == bsVar) {
                if (this.KL) {
                    b55Var.B0(str);
                }
                objBV = b50.B(b55.T(b55Var, null, null, false, null, false, false, str, false, null, false, null, null, null, null, null, false, null, false, false, 2097055), null, null, null, false, null, false, false, false, false, false, false, false, false, null, null, false, null, false, null, null, null, null, false, false, false, null, null, null, null, null, null, null, null, null, false, null, false, null, false, false, null, false, false, false, false, false, false, false, false, false, false, null, null, null, null, false, false, -1, -8193, 4095);
                bfVar.CQ(objBV);
            }
            b50 b50Var = (b50) objBV;
            c6 c6VarBS = h9.j.BS(bVar, bfVar);
            Object objBV2 = bfVar.BV();
            if (objBV2 == bsVar) {
                objBV2 = new dr(new h50.br(c6VarBS, (byte) 23));
                bfVar.CQ(objBV2);
            }
            dr drVar = (dr) objBV2;
            h9.j.J(drVar, (g) r.C(bfVar, bfVar.N(this), new cv(this, drVar, (byte) 21)), bfVar);
            boolean zD2 = r.D(iGB, 4) | bfVar.L(nVar);
            Object objBV3 = bfVar.BV();
            final byte b = 0;
            if (zD2 || objBV3 == bsVar) {
                g gVar = new g(this) { // from class: h94.d
                    public final /* synthetic */ AssistantOverlayActivity CG;

                    {
                        this.CG = this;
                    }

                    @Override // p69.g
                    public final Object invoke(Object obj) {
                        byte b44 = b;
                        p51.b2 b2Var = p51.b2.B;
                        String str2 = str;
                        AssistantOverlayActivity assistantOverlayActivity = this.CG;
                        switch (b44) {
                            case 0:
                                AssistantOverlayActivity.B9(assistantOverlayActivity, str2, null, 6);
                                break;
                            default:
                                AssistantOverlayActivity.B9(assistantOverlayActivity, str2, null, 6);
                                break;
                        }
                        return b2Var;
                    }
                };
                final byte b44 = 1;
                g gVar2 = new g(this) { // from class: h94.d
                    public final /* synthetic */ AssistantOverlayActivity CG;

                    {
                        this.CG = this;
                    }

                    @Override // p69.g
                    public final Object invoke(Object obj) {
                        byte b410 = b44;
                        p51.b2 b2Var = p51.b2.B;
                        String str2 = str;
                        AssistantOverlayActivity assistantOverlayActivity = this.CG;
                        switch (b410) {
                            case 0:
                                AssistantOverlayActivity.B9(assistantOverlayActivity, str2, null, 6);
                                break;
                            default:
                                AssistantOverlayActivity.B9(assistantOverlayActivity, str2, null, 6);
                                break;
                        }
                        return b2Var;
                    }
                };
                bn bnVar = new bn((byte) 28);
                b4 b4Var = new b4((byte) 10);
                h48.cs csVar = new h48.cs(c6VarBS, (byte) 12);
                h48.cs csVar2 = new h48.cs(c6VarBS, (byte) 13);
                h94.n nVar2 = h94.n.CG;
                h83.f fVar = new h83.f(nVar, (byte) 17);
                bt btVar = d98.cx.F;
                h6 h6Var = d98.cx.D;
                objBV3 = new d9(gVar, null, gVar2, bnVar, b4Var, csVar, null, csVar2, nVar2, null, null, null, c5.CH, c2.CH, fVar, null, f04.bt.CH, null, null, null, null, null, btVar, null, null, null, null, null, e89.ln.CH, null, null, null, h6Var, h6Var, null, db.CG, null, null, null, null, null, null, null, null, null, null, null);
                bfVar.CQ(objBV3);
            }
            d9 d9Var = (d9) objBV3;
            k26.g gVar3 = b50Var.B;
            byte b56 = -1;
            if (gVar3 != null) {
                b56 = 0;
                if (!(gVar3 instanceof k26.d)) {
                    b56 = 1;
                    if (!(gVar3 instanceof k26.c)) {
                        b56 = -2;
                        if (gVar3 instanceof k26.f) {
                            b56 = 2;
                        }
                    }
                }
            }
            if (b56 == -1) {
                o80.k.X();
                return;
            }
            b46 b46Var = b56 != 0 ? new b46(b50Var) : null;
            if (b46Var == null) {
                p99.d.Q("The voice overlay was opened on a session not created yet (ChatSubject.NewSession). ChatScreenParamsFactory.newChat should return only a chat.");
                return;
            }
            b84 b84Var = (b84) g17.b.C(b84.class, bfVar);
            sq sqVar = new sq(true, true, false, false, null, null, false, false, false, false, null, null, 1048548);
            k41.c cVar = k41.c.J;
            d37.db dbVar = d98.cx.B;
            cw cwVar = new cw(false, d98.cx.C, cVar, dbVar, dbVar, dbVar, false, null, p93.n.CF);
            l01.w wVar = l01.x.B;
            b84Var.B(b46Var, new sp(sqVar, d9Var, cwVar, new gd(wVar, wVar, wVar, wVar), new cq6(null), d98.gk.J), drVar, dn.F(j6.s.CF, 1.0f), n2.H(b46Var.B, bfVar, 0, 2), bfVar, 3456);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new j3((Object) this, (Object) str, (Object) bVar, i, (byte) 7);
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0062  */
    @Override // com.anthropic.claude.ui.composeactivity.b, b6.s, p4.f, android.app.Activity
    public final void onCreate(Bundle bundle) {
        boolean z;
        String string;
        String string2;
        String string3;
        String string4;
        Intent intent = getIntent();
        intent.getClass();
        g28.c.C(intent);
        super.onCreate(bundle);
        ((i51.m) this.KF.getValue()).C(this, new i51.r(new h94.p(0, this, null, "", "f2f9e91ad14e", 0, (byte) 5), new h94.p(0, this, null, "", "822f3c55c439", 0, (byte) 6)));
        boolean z8 = bundle == null;
        if (z8) {
            c68.m.H((c68.b1) this.KD.getValue(), new w2(vp.APP_INTENT));
        }
        KeyguardManager keyguardManager = (KeyguardManager) getSystemService(KeyguardManager.class);
        if (keyguardManager != null) {
            z = keyguardManager.isKeyguardLocked();
        }
        Intent intent2 = getIntent();
        intent2.getClass();
        ComponentName component = intent2.getComponent();
        if (!p70.q.H(component != null ? component.getClassName() : null, "com.anthropic.claude.mainactivity.AppOnlyAssistantOverlay")) {
            BH(null, z8, z);
            if (z) {
                finish();
                return;
            } else {
                B9(this, null, null, 7);
                return;
            }
        }
        h hVar = this.KB;
        q qVarD = ((g53.b) hVar.getValue()).D();
        q qVarB = ((g53.b) hVar.getValue()).B();
        if (qVarD == null && qVarB == null) {
            BH(null, z8, z);
            B9(this, null, null, 7);
            return;
        }
        if (qVarD != null) {
            String str = qVarD.CG;
            String str2 = qVarD.CF;
            if (qVarD.equals(qVarB)) {
                h hVar2 = this.K8;
                if (!((g53.m) hVar2.getValue()).BB(str2, str)) {
                    q qVar = (bundle == null || (string3 = bundle.getString("assistant_overlay_chat_account_id")) == null || (string4 = bundle.getString("assistant_overlay_chat_organization_id")) == null) ? null : new q(string3, string4);
                    if (qVar != null && !qVar.equals(qVarD)) {
                        B4();
                        return;
                    }
                    b2 b2VarB1 = ((g53.m) hVar2.getValue()).B1(qVarD);
                    if (b2VarB1 == null) {
                        if (bundle == null || (string = bundle.getString("assistant_overlay_chat_id")) == null) {
                            string = new bp(((g73.b) this.KC.getValue()).B().D()).B;
                            this.KL = true;
                        }
                        this.KK = string;
                        this.KM = qVarD;
                        BH(string, z8, z);
                        if (z) {
                            if (z8) {
                                finish();
                                return;
                            } else {
                                B4();
                                return;
                            }
                        }
                        g59.b1 b1Var = g59.b1.B;
                        g59.b1.C("AssistantOverlay: Starting cold start bootstrap", new g59.b2[0], "Log");
                        b9.BF(c0.G(this), null, 0, new c67.bh(this, str2, str, string, (byte) 9), 3);
                        BG(string);
                        return;
                    }
                    if (bundle == null || (string2 = bundle.getString("assistant_overlay_chat_id")) == null) {
                        string2 = new bp(((cq2) b2VarB1.G(cq2.class, null)).C(false)).B;
                        this.KL = true;
                    }
                    this.KK = string2;
                    this.KM = qVarD;
                    BH(string2, z8, z);
                    if (z) {
                        if (z8) {
                            finish();
                            return;
                        } else {
                            B4();
                            return;
                        }
                    }
                    if (!com.anthropic.claude.app.main.loggedin.p.B(b2VarB1)) {
                        g59.b1 b1Var2 = g59.b1.B;
                        g59.b1.C("AssistantOverlay: No voice sheet, the account is at verification or onboarding, or its session has closed", new g59.b2[0], "Log");
                        B5(z8);
                        return;
                    }
                    if (B6(new h94.c(this, z8, (byte) 0))) {
                        return;
                    }
                    g20.b bVar = (g20.b) b2VarB1.G(g20.b.class, null);
                    g35.h hVarD = dl.D(bVar);
                    if (hVarD == null && z8) {
                        bx bxVar = (bx) b2VarB1.G(bx.class, null);
                        if (bxVar.L() && i33.v.B(bxVar.D, bxVar.B)) {
                            B9(this, null, null, 3);
                            return;
                        }
                    }
                    if (hVarD == null) {
                        BF(BC(b2VarB1));
                        BG(string2);
                        return;
                    } else {
                        if (dl.H(bVar, c.CHAT)) {
                            BG(string2);
                            b9.BF(c0.G(this), null, 0, new q5((Object) this, (Object) b2VarB1, z8, (byte) 10), 3);
                            return;
                        }
                        cf.CK((n) this.KG.getValue(), hVarD.B, null, k64.k.CG, null, false, 26);
                        if (z8) {
                            finish();
                            return;
                        } else {
                            B4();
                            return;
                        }
                    }
                }
            }
        }
        g59.b1 b1Var3 = g59.b1.B;
        g59.b1.C("AssistantOverlay: a move hasn't finished or the organization is withheld, so the sheet doesn't open", new g59.b2[0], "Log");
        BH(null, z8, z);
        if (!z) {
            B5(z8);
        } else if (z8) {
            finish();
        } else {
            B4();
        }
    }

    @Override // com.anthropic.claude.ui.composeactivity.b, b6.s, p4.f, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        String str = this.KK;
        if (str != null) {
            bundle.putString("assistant_overlay_chat_id", str);
        }
        q qVar = this.KM;
        if (qVar != null) {
            bundle.putString("assistant_overlay_chat_account_id", qVar.CF);
            bundle.putString("assistant_overlay_chat_organization_id", qVar.CG);
        }
    }

    @Override // com.anthropic.claude.ui.composeactivity.b, android.app.Activity
    public final void onStart() {
        super.onStart();
        B8().X = this.KR;
    }

    @Override // android.app.Activity
    public final void onStop() {
        super.onStop();
        ln lnVarB8 = B8();
        if (lnVarB8.X == this.KR) {
            lnVarB8.X = null;
        }
        if (isChangingConfigurations() || this.KJ) {
            return;
        }
        B4();
    }
}
