package com.anthropic.claude.conversation.sse;

import f60.f1;
import f60.hf;
import f92.fc;
import f94.bc_;
import g04.b2;
import g04.bd;
import g51.l;
import p69.j;

/* JADX INFO: loaded from: classes5.dex */
public final class f extends l implements j {
    public boolean CF;
    public final /* synthetic */ bc_ CG;
    public final /* synthetic */ hf CH;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(bc_ bc_Var, hf hfVar, p58.f fVar) {
        super(2, fVar);
        this.CG = bc_Var;
        this.CH = hfVar;
    }

    @Override // p60.b
    public final p58.f create(Object obj, p58.f fVar) {
        return new f(this.CG, this.CH, fVar);
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        p51.j.F(obj);
        boolean z = this.CF;
        hf hfVar = this.CH;
        bc_ bc_Var = this.CG;
        if (!z) {
            b2 b2Var = bc_Var.KN;
            fc fcVar = new fc(bc_Var, hfVar, (byte) 6);
            this.CF = true;
            obj = b2Var.G(fcVar, this);
            p59.b bVar = p59.b.CF;
            if (obj == bVar) {
                return bVar;
            }
        }
        bd bdVar = (bd) obj;
        if (bdVar != null && bdVar != bd.CJ) {
            bc_Var.S(new d27.c(new SendRefusedException("send refused: " + bdVar)));
            bc_Var.KK.C(new f1(hfVar.FJ()));
        }
        return p51.b2.B;
    }
}
