package k08;

import i22.c5;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes2.dex */
public final class q extends g51.l implements p69.j {
    public boolean CF;
    public final /* synthetic */ s CG;
    public final /* synthetic */ String CH;
    public final /* synthetic */ boolean CJ;
    public final /* synthetic */ LinkedHashSet CK;
    public final /* synthetic */ p92.b0 CL;
    public final /* synthetic */ LinkedHashMap CM;
    public final /* synthetic */ p70.b2 CN;
    public final /* synthetic */ long CP;
    public final /* synthetic */ LinkedHashSet JX;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(s sVar, String str, boolean z, LinkedHashSet linkedHashSet, p92.b0 b0Var, LinkedHashMap linkedHashMap, p70.b2 b2Var, long j, LinkedHashSet linkedHashSet2, p58.f fVar) {
        super(2, fVar);
        this.CG = sVar;
        this.CH = str;
        this.CJ = z;
        this.CK = linkedHashSet;
        this.CL = b0Var;
        this.CM = linkedHashMap;
        this.CN = b2Var;
        this.CP = j;
        this.JX = linkedHashSet2;
    }

    @Override // p60.b
    public final p58.f create(Object obj, p58.f fVar) {
        return new q(this.CG, this.CH, this.CJ, this.CK, this.CL, this.CM, this.CN, this.CP, this.JX, fVar);
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        p51.j.F(obj);
        if (!this.CF) {
            s sVar = this.CG;
            c5 c5Var = sVar.B.C;
            i22.m mVar = new i22.m(i22.bh.CF, "organizations/{organization}/mcp/v2/bootstrap");
            if (this.CJ) {
                mVar.R = true;
            }
            mVar.N("organization", this.CH);
            mVar.H("Accept", "text/event-stream");
            p93.p pVarB = c5.B(c5Var, mVar.C(), null, 6);
            p pVar = new p(sVar, this.CJ, this.CK, this.CL, this.CM, this.CN, this.JX);
            this.CF = true;
            Object objB = pVarB.B(pVar, this);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }
}
