package com.anthropic.claude.chat.bottomsheet;

import d98.bg6;
import d98.br7;
import d98.bw5;
import d98.bx2;
import d98.df5;

/* JADX INFO: loaded from: classes4.dex */
public final class w implements e64.b3 {
    public final /* synthetic */ bg6 B;
    public final /* synthetic */ d77.h C;
    public final /* synthetic */ h9.c6 D;
    public final /* synthetic */ l08.j F;
    public final /* synthetic */ ChatScreenArtifactSheetDestination.ViewArtifact G;
    public final /* synthetic */ h9.c6 H;

    public w(bg6 bg6Var, d77.h hVar, h9.c6 c6Var, l08.j jVar, ChatScreenArtifactSheetDestination.ViewArtifact viewArtifact, h9.c6 c6Var2) {
        this.B = bg6Var;
        this.C = hVar;
        this.D = c6Var;
        this.F = jVar;
        this.G = viewArtifact;
        this.H = c6Var2;
    }

    @Override // e64.b3
    public final Enum B(Object obj, p58.f fVar) {
        d73.h hVar = (d73.h) obj;
        e64.w wVar = this.B.D;
        df5 df5Var = new df5(this, hVar, (byte) 16);
        wVar.getClass();
        return wVar.W(hVar, df5Var, new e64.m(wVar, fVar, (byte) 0));
    }

    @Override // e64.b3
    public final d73.h C() {
        d77.m mVarPF = this.C.PF();
        d77.m.b bVar = mVarPF instanceof d77.m.b ? (d77.m.b) mVarPF : null;
        if (bVar != null) {
            return bVar.B;
        }
        return null;
    }

    @Override // e64.b3
    public final boolean D(br7 br7Var) {
        d73.h hVarC = C();
        if (hVarC == null) {
            return false;
        }
        p51.k kVarS = d98.dm.S(this.B, br7Var);
        d73.h hVar = (d73.h) kVarS.CF;
        if (!p70.q.H((bx2) kVarS.CG, bw5.CH)) {
            hVar = null;
        }
        return p70.q.H(hVar != null ? Boolean.valueOf(d74.x.BD(hVarC, hVar)) : null, Boolean.TRUE);
    }

    @Override // e64.b3
    public final boolean F() {
        return ((Boolean) ((p69.b) this.D.getValue()).invoke()).booleanValue() || ((Integer) this.C.KG.getValue()) != null;
    }

    @Override // e64.b3
    public final Object G(br7 br7Var) {
        p51.k kVarS = d98.dm.S(this.B, br7Var);
        d73.h hVar = (d73.h) kVarS.CF;
        if (p70.q.H((bx2) kVarS.CG, bw5.CH)) {
            return hVar;
        }
        return null;
    }

    @Override // e64.b3
    public final boolean H(Object obj) {
        d73.h hVar = (d73.h) obj;
        if (!p70.q.H(l01.b.K(this.F), this.G)) {
            return false;
        }
        d77.h hVar2 = this.C;
        hVar2.PX(hVar);
        hVar2.L2 = true;
        ((p69.g) this.H.getValue()).invoke(hVar.getFileName());
        return true;
    }
}
