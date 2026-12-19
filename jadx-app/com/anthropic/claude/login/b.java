package com.anthropic.claude.login;

import d48.w;
import g51.l;
import h75.df;
import h75.hc;
import p51.b2;
import p69.j;
import p93.cg;
import p93.q;

/* JADX INFO: loaded from: classes.dex */
public final class b extends l implements j {
    public boolean CF;
    public final /* synthetic */ g CG;
    public final /* synthetic */ hc CH;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(g gVar, hc hcVar, p58.f fVar) {
        super(2, fVar);
        this.CG = gVar;
        this.CH = hcVar;
    }

    @Override // p60.b
    public final p58.f create(Object obj, p58.f fVar) {
        return new b(this.CG, this.CH, fVar);
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        p51.j.F(obj);
        boolean z = this.CF;
        b2 b2Var = b2.B;
        if (!z) {
            cg cgVarBX = h9.j.BX(new df(this.CG, (byte) 8));
            w wVar = new w((byte) 19, 2, null);
            g4.j jVar = new g4.j(this.CH, (byte) 11);
            this.CF = true;
            Object objB = cgVarBX.B(new c69.j((Object) new p70.b2(), (q) jVar, (Object) wVar, (byte) 17), this);
            p59.b bVar = p59.b.CF;
            if (objB != bVar) {
                objB = b2Var;
            }
            if (objB == bVar) {
                return bVar;
            }
        }
        return b2Var;
    }
}
