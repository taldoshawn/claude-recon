package com.anthropic.claude.project.knowledge;

import e00.cd;
import h0.jh;
import h35.d5;
import p51.b2;
import p93.b5;

/* JADX INFO: loaded from: classes5.dex */
public final class m extends g51.f implements p69.j {
    public boolean CH;
    public final /* synthetic */ d5 CJ;
    public final /* synthetic */ jh CK;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(d5 d5Var, jh jhVar) {
        super(2, null);
        this.CJ = d5Var;
        this.CK = jhVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        p51.j.F(obj);
        if (!this.CH) {
            b5 b5Var = this.CJ.CH.D;
            cd cdVar = new cd(this.CK, (byte) 9);
            this.CH = true;
            Object objB = b5Var.B(cdVar, this);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return b2.B;
    }
}
