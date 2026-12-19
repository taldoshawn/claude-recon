package com.anthropic.claude.chat.bottomsheet;

import d38.gw;
import d98.bg6;

/* JADX INFO: loaded from: classes4.dex */
public final class x extends g51.f implements p69.j {
    public byte CH;
    public final /* synthetic */ ChatScreenArtifactSheetDestination.ViewArtifact CJ;
    public final /* synthetic */ boolean CK;
    public final /* synthetic */ boolean CL;
    public final /* synthetic */ bg6 CM;
    public final /* synthetic */ b09.t CN;
    public final /* synthetic */ boolean CP;
    public final /* synthetic */ d77.h JX;
    public final /* synthetic */ h9.c6 JZ;
    public final /* synthetic */ l08.j K0;
    public final /* synthetic */ h9.c6 K1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(ChatScreenArtifactSheetDestination.ViewArtifact viewArtifact, boolean z, boolean z8, bg6 bg6Var, b09.t tVar, boolean z10, d77.h hVar, h9.c6 c6Var, l08.j jVar, h9.c6 c6Var2) {
        super(2, null);
        this.CJ = viewArtifact;
        this.CK = z;
        this.CL = z8;
        this.CM = bg6Var;
        this.CN = tVar;
        this.CP = z10;
        this.JX = hVar;
        this.JZ = c6Var;
        this.K0 = jVar;
        this.K1 = c6Var2;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x004c  */
    /* JADX WARN: Code duplicated, block: B:27:0x0067 A[RETURN] */
    @Override // p60.b
    public final Object invokeSuspend(Object obj) throws Throwable {
        String str;
        boolean z;
        p51.j.F(obj);
        byte b = this.CH;
        p51.b2 b2Var = p51.b2.B;
        if (b != 0) {
            return b2Var;
        }
        ChatScreenArtifactSheetDestination.ViewArtifact viewArtifact = this.CJ;
        d77.m mVar = viewArtifact.B;
        d77.m.b bVar = mVar instanceof d77.m.b ? (d77.m.b) mVar : null;
        if (bVar != null && (str = bVar.J) != null) {
            l08.j jVar = this.K0;
            h9.c6 c6Var = this.K1;
            bg6 bg6Var = this.CM;
            w wVar = new w(bg6Var, this.JX, this.JZ, jVar, viewArtifact, c6Var);
            boolean z8 = this.CK;
            boolean z10 = this.CL;
            p59.b bVar2 = p59.b.CF;
            if (!z8 || z10) {
                e64.w wVar2 = bg6Var.D;
                if (this.CP) {
                    z = z10 ? false : true;
                }
                this.CH = (byte) 2;
                m06.d dVar = wVar2.LC;
                dVar.getClass();
                Object objBL = dVar.BL(str, wVar, this.CN, z, new gw(dVar, this, (byte) 6));
                if (objBL != bVar2) {
                    objBL = b2Var;
                }
                if (objBL == bVar2) {
                    return bVar2;
                }
            } else {
                e64.w wVar3 = bg6Var.D;
                this.CH = (byte) 1;
                if (wVar3.P(str, wVar, this.CN, this) == bVar2) {
                    return bVar2;
                }
            }
        }
        return b2Var;
    }
}
