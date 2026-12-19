package com.anthropic.claude.chat.bottomsheet;

import d38.gw;
import d98.bb2;
import d98.bg6;
import e81.jh;

/* JADX INFO: loaded from: classes4.dex */
public final class bg extends g51.f implements p69.j {
    public byte CH;
    public final /* synthetic */ ChatScreenFileSheetDestination CJ;
    public final /* synthetic */ boolean CK;
    public final /* synthetic */ bg6 CL;
    public final /* synthetic */ b09.t CM;
    public final /* synthetic */ ds CN;
    public final /* synthetic */ h35.c3 CP;
    public final /* synthetic */ p69.b JX;
    public final /* synthetic */ k51.bk JZ;
    public final /* synthetic */ h9.c6 K0;
    public final /* synthetic */ jh K1;
    public final /* synthetic */ bb2 K2;
    public final /* synthetic */ p69.g K3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bg(ChatScreenFileSheetDestination chatScreenFileSheetDestination, boolean z, bg6 bg6Var, b09.t tVar, ds dsVar, h35.c3 c3Var, p69.b bVar, k51.bk bkVar, h9.c6 c6Var, jh jhVar, bb2 bb2Var, p69.g gVar) {
        super(2, null);
        this.CJ = chatScreenFileSheetDestination;
        this.CK = z;
        this.CL = bg6Var;
        this.CM = tVar;
        this.CN = dsVar;
        this.CP = c3Var;
        this.JX = bVar;
        this.JZ = bkVar;
        this.K0 = c6Var;
        this.K1 = jhVar;
        this.K2 = bb2Var;
        this.K3 = gVar;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x005d A[RETURN] */
    @Override // p60.b
    public final Object invokeSuspend(Object obj) throws Throwable {
        p51.j.F(obj);
        byte b = this.CH;
        p51.b2 b2Var = p51.b2.B;
        if (b != 0) {
            return b2Var;
        }
        ChatScreenFileSheetDestination chatScreenFileSheetDestination = this.CJ;
        String str = ((ChatScreenFileSheetDestination.TextFile) chatScreenFileSheetDestination).G;
        if (str != null) {
            bb2 bb2Var = this.K2;
            p69.g gVar = this.K3;
            ds dsVar = this.CN;
            bg6 bg6Var = this.CL;
            bf bfVar = new bf(dsVar, bg6Var, this.CP, this.JX, this.JZ, this.K0, this.K1, bb2Var, chatScreenFileSheetDestination, gVar);
            boolean z = this.CK;
            p59.b bVar = p59.b.CF;
            if (z) {
                e64.w wVar = bg6Var.D;
                this.CH = (byte) 2;
                m06.d dVar = wVar.LC;
                dVar.getClass();
                Object objBL = dVar.BL(str, bfVar, this.CM, true, new gw(dVar, this, (byte) 6));
                if (objBL != bVar) {
                    objBL = b2Var;
                }
                if (objBL == bVar) {
                    return bVar;
                }
            } else {
                e64.w wVar2 = bg6Var.D;
                this.CH = (byte) 1;
                if (wVar2.P(str, bfVar, this.CM, this) == bVar) {
                    return bVar;
                }
            }
        }
        return b2Var;
    }
}
