package com.anthropic.claude.project.knowledge;

import c26.b5;
import f36.g9;
import f84.cm;
import h9.cj;
import i75.cf;
import i79.b7;
import i79.b8;
import i79.bb;
import i79.bh;
import p51.b2;
import p90.b9;

/* JADX INFO: loaded from: classes5.dex */
public final class j extends g51.f implements p69.g {
    public boolean CH;
    public final /* synthetic */ b7 CJ;
    public final /* synthetic */ g36.r CK;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(b7 b7Var, g36.r rVar) {
        super(1, null);
        this.CJ = b7Var;
        this.CK = rVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        p51.j.F(obj);
        boolean z = this.CH;
        b2 b2Var = b2.B;
        if (!z) {
            this.CH = true;
            b7 b7Var = this.CJ;
            b7Var.getClass();
            g36.r rVar = this.CK;
            if (g36.s.G(rVar)) {
                cj cjVar = b7Var.CK;
                if (((bh) cjVar.getValue()) instanceof b8) {
                    cjVar.setValue(bb.CH);
                    b7Var.CM = b9.BF(b7Var.CF, null, 0, new g9((g06.t) b7Var, true, (byte) 18), 3);
                }
            }
            Object objJ = g36.s.J(rVar, new b5((byte) 13), new cm(b7Var, (byte) 29), new cf(0, b7Var, null, "", "bd93b868d299", 0, (byte) 7), this);
            p59.b bVar = p59.b.CF;
            if (objJ != bVar) {
                objJ = b2Var;
            }
            if (objJ == bVar) {
                return bVar;
            }
        }
        return b2Var;
    }
}
