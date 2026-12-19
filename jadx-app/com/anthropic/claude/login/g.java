package com.anthropic.claude.login;

import h75.df;
import h75.dx;
import l08.j;

/* JADX INFO: loaded from: classes2.dex */
public final class g {
    public final j B;
    public final j C;

    public g(j jVar, j jVar2) {
        this.B = jVar;
        this.C = jVar2;
    }

    public final p69.b B() {
        if (!(l01.b.K(this.C) instanceof OverlayScreens.None)) {
            return new df(this, (byte) 9);
        }
        if (((l51.b) this.B.CG.getValue()).C.isEmpty()) {
            return null;
        }
        return new df(this, (byte) 10);
    }

    public final boolean C() {
        j06.j jVar = ((l51.b) this.B.CG.getValue()).D;
        if (!jVar.isEmpty()) {
            p52.d dVar = new p52.d(jVar, (byte) 0);
            while (dVar.hasNext()) {
                LoginScreens loginScreens = (LoginScreens) ((l39.b) dVar.next()).B;
                loginScreens.getClass();
                if ((loginScreens instanceof LoginScreens.MinorBlocked) || (loginScreens instanceof LoginScreens.PlayAgeVerification)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean D() {
        return ((LoginScreens) l01.b.K(this.B)).D() && (l01.b.K(this.C) instanceof OverlayScreens.None);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002f  */
    public final void F(boolean z) {
        LoginScreens loginScreens;
        j jVar = this.B;
        if (z) {
            loginScreens = LoginScreens.MinorBlocked.INSTANCE;
        } else {
            j06.j jVar2 = ((l51.b) jVar.CG.getValue()).D;
            if (jVar2.isEmpty()) {
                loginScreens = LoginScreens.MinorBlocked.INSTANCE;
            } else {
                p52.d dVar = new p52.d(jVar2, (byte) 0);
                while (dVar.hasNext()) {
                    if (((l39.b) dVar.next()).B instanceof LoginScreens.PlayAgeVerification) {
                        loginScreens = LoginScreens.PlayAgeVerification.INSTANCE;
                    }
                }
                loginScreens = LoginScreens.MinorBlocked.INSTANCE;
            }
        }
        jVar.H(new dx((byte) 4), new f93.b(new LoginScreens[]{loginScreens}, (byte) 3));
    }
}
