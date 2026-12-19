package com.anthropic.claude.login;

import d06.b8;
import g51.l;
import h34.jl;
import h75.gv;
import h75.m3;
import o80.k;
import p51.j;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends l implements p69.g {
    public boolean CF;
    public final /* synthetic */ m3 CG;
    public final /* synthetic */ LoginScreens CH;
    public final /* synthetic */ p69.g CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(m3 m3Var, LoginScreens loginScreens, p69.g gVar, p58.f fVar) {
        super(1, fVar);
        this.CG = m3Var;
        this.CH = loginScreens;
        this.CJ = gVar;
    }

    @Override // p60.b
    public final p58.f create(p58.f fVar) {
        return new d(this.CG, this.CH, this.CJ, fVar);
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        j.F(obj);
        boolean z = this.CF;
        LoginScreens loginScreens = this.CH;
        if (!z) {
            String str = ((LoginScreens.MagicLinkSent) loginScreens).B.B;
            this.CF = true;
            m3 m3Var = this.CG;
            obj = m3Var.PF(str, new jl(m3Var, this, (byte) 5));
            p59.b bVar = p59.b.CF;
            if (obj == bVar) {
                return bVar;
            }
        }
        d27.g gVar = (d27.g) obj;
        if (gVar == null) {
            k.X();
            return null;
        }
        if (gVar instanceof d27.f) {
            b8 b8Var = (b8) ((d27.f) gVar).CG;
            gv gvVar = ((LoginScreens.MagicLinkSent) loginScreens).B;
            this.CJ.invoke(new gv(gvVar.B, gvVar.C, gvVar.D, gvVar.F, b8Var.B39()));
        }
        return gVar;
    }
}
