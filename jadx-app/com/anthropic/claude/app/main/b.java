package com.anthropic.claude.app.main;

import c09.b3;
import d37.cm;
import d38.g9;
import g66.b4;
import p51.b2;
import p93.cg;
import p93.v;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends g51.f implements p69.j {
    public boolean CH;
    public final /* synthetic */ boolean CJ;
    public final /* synthetic */ d45.g CK;
    public final /* synthetic */ p69.g CL;
    public final /* synthetic */ b4 CM;
    public final /* synthetic */ l08.j CN;
    public final /* synthetic */ g56.d CP;
    public final /* synthetic */ g9 JX;
    public final /* synthetic */ MainAppScreens.LoggedIn JZ;
    public final /* synthetic */ p69.b K0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(boolean z, d45.g gVar, p69.g gVar2, b4 b4Var, l08.j jVar, g56.d dVar, g9 g9Var, MainAppScreens.LoggedIn loggedIn, p69.b bVar) {
        super(2, null);
        this.CJ = z;
        this.CK = gVar;
        this.CL = gVar2;
        this.CM = b4Var;
        this.CN = jVar;
        this.CP = dVar;
        this.JX = g9Var;
        this.JZ = loggedIn;
        this.K0 = bVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        p51.j.F(obj);
        boolean z = this.CH;
        l08.j jVar = this.CN;
        if (!z) {
            cg cgVarBX = h9.j.BX(new b3(jVar, this.JZ, this.K0, (byte) 11));
            cm cmVar = new cm((byte) 8, 2, null);
            this.CH = true;
            Object objB7 = v.B7(cgVarBX, cmVar, this);
            p59.b bVar = p59.b.CF;
            if (objB7 == bVar) {
                return bVar;
            }
        }
        if (this.CJ) {
            this.CK.B();
        }
        p69.g gVar = this.CL;
        b4 b4Var = this.CM;
        gVar.invoke(b4Var.C);
        MainAppScreens.LoggedIn loggedInN = h.N(this.CP, ((k32.c) b4Var.C).B, this.JX);
        loggedInN.C(b4Var);
        jVar.H(new d47.c((byte) 0), new c08.g(new MainAppScreens[]{loggedInN}, (byte) 1));
        return b2.B;
    }
}
