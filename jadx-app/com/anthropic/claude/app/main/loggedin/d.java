package com.anthropic.claude.app.main.loggedin;

import d47.bh;
import d48.b7;
import f75.q;
import h9.b3;
import h9.bs;
import h9.dl;
import k32.dg;

/* JADX INFO: loaded from: classes.dex */
public final class d implements p69.b {
    public final /* synthetic */ l08.j CF;
    public final /* synthetic */ b7 CG;

    public d(l08.j jVar, b7 b7Var) {
        this.CF = jVar;
        this.CG = b7Var;
    }

    @Override // p69.b
    public final Object invoke() {
        BootstrapScreen bootstrapScreen = (BootstrapScreen) ((l51.b) this.CF.CG.getValue()).B.B;
        String str = null;
        if (bootstrapScreen instanceof BootstrapScreen.Bootstrapped) {
            BootstrapScreen.Bootstrapped bootstrapped = (BootstrapScreen.Bootstrapped) bootstrapScreen;
            String str2 = bootstrapped.B;
            b7 b7Var = this.CG;
            b7Var.getClass();
            bs bsVar = bs.CL;
            bh bhVar = new bh(b7Var, str2, (byte) 11);
            q qVar = dl.B;
            if (((Boolean) new b3(bsVar, bhVar).getValue()).booleanValue()) {
                str = bootstrapped.B;
            }
        }
        if (str != null) {
            return new dg(str);
        }
        return null;
    }
}
