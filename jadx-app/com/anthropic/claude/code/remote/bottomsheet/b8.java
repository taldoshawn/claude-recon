package com.anthropic.claude.code.remote.bottomsheet;

import f15.ns;
import f33.ct2;
import g67.bv;
import java.util.List;
import p93.cd;

/* JADX INFO: loaded from: classes3.dex */
public final class b8 extends g51.f implements p69.j {
    public boolean CH;
    public final /* synthetic */ bv CJ;
    public final /* synthetic */ ct2 CK;
    public final /* synthetic */ List CL;
    public final /* synthetic */ g36.h CM;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b8(bv bvVar, ct2 ct2Var, List list, g36.h hVar) {
        super(2, null);
        this.CJ = bvVar;
        this.CK = ct2Var;
        this.CL = list;
        this.CM = hVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        p51.j.F(obj);
        if (!this.CH) {
            cd cdVar = this.CJ.J;
            ns nsVar = new ns(this.CK, this.CL, this.CM, (byte) 10);
            this.CH = true;
            Object objB = cdVar.CF.B(nsVar, this);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        o80.k.N();
        return null;
    }
}
