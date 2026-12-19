package com.anthropic.claude.chat.bottomsheet;

import d38.gw;
import d98.bb2;
import d98.bg6;
import e81.jh;

/* JADX INFO: loaded from: classes4.dex */
public final class bc_ extends g51.f implements p69.j {
    public byte CH;
    public final /* synthetic */ ChatScreenFileSheetDestination CJ;
    public final /* synthetic */ boolean CK;
    public final /* synthetic */ bg6 CL;
    public final /* synthetic */ b09.t CM;
    public final /* synthetic */ dr CN;
    public final /* synthetic */ p69.b CP;
    public final /* synthetic */ m4.dt JX;
    public final /* synthetic */ h35.c3 JZ;
    public final /* synthetic */ p69.b K0;
    public final /* synthetic */ k51.bk K1;
    public final /* synthetic */ h9.c6 K2;
    public final /* synthetic */ h9.c6 K3;
    public final /* synthetic */ h9.c6 K4;
    public final /* synthetic */ h9.c6 K5;
    public final /* synthetic */ jh K6;
    public final /* synthetic */ bb2 K7;
    public final /* synthetic */ p69.g K8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bc_(ChatScreenFileSheetDestination chatScreenFileSheetDestination, boolean z, bg6 bg6Var, b09.t tVar, dr drVar, p69.b bVar, m4.dt dtVar, h35.c3 c3Var, p69.b bVar2, k51.bk bkVar, h9.c6 c6Var, h9.c6 c6Var2, h9.c6 c6Var3, h9.c6 c6Var4, jh jhVar, bb2 bb2Var, p69.g gVar) {
        super(2, null);
        this.CJ = chatScreenFileSheetDestination;
        this.CK = z;
        this.CL = bg6Var;
        this.CM = tVar;
        this.CN = drVar;
        this.CP = bVar;
        this.JX = dtVar;
        this.JZ = c3Var;
        this.K0 = bVar2;
        this.K1 = bkVar;
        this.K2 = c6Var;
        this.K3 = c6Var2;
        this.K4 = c6Var3;
        this.K5 = c6Var4;
        this.K6 = jhVar;
        this.K7 = bb2Var;
        this.K8 = gVar;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x007a A[RETURN] */
    @Override // p60.b
    public final Object invokeSuspend(Object obj) throws Throwable {
        p51.j.F(obj);
        byte b = this.CH;
        p51.b2 b2Var = p51.b2.B;
        if (b != 0) {
            return b2Var;
        }
        ChatScreenFileSheetDestination chatScreenFileSheetDestination = this.CJ;
        String str = ((ChatScreenFileSheetDestination.OfficeFile) chatScreenFileSheetDestination).H;
        if (str != null) {
            bb2 bb2Var = this.K7;
            p69.g gVar = this.K8;
            dr drVar = this.CN;
            bg6 bg6Var = this.CL;
            bb bbVar = new bb(drVar, bg6Var, this.CP, this.JX, this.JZ, this.K0, this.K1, this.K2, this.K3, this.K4, this.K5, this.K6, bb2Var, chatScreenFileSheetDestination, gVar);
            boolean z = this.CK;
            p59.b bVar = p59.b.CF;
            if (z) {
                e64.w wVar = bg6Var.D;
                this.CH = (byte) 2;
                m06.d dVar = wVar.LC;
                dVar.getClass();
                Object objBL = dVar.BL(str, bbVar, this.CM, true, new gw(dVar, this, (byte) 6));
                if (objBL != bVar) {
                    objBL = b2Var;
                }
                if (objBL == bVar) {
                    return bVar;
                }
            } else {
                e64.w wVar2 = bg6Var.D;
                this.CH = (byte) 1;
                if (wVar2.P(str, bbVar, this.CM, this) == bVar) {
                    return bVar;
                }
            }
        }
        return b2Var;
    }
}
