package d71;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class gs extends g51.l implements p69.j {
    public long CF;
    public boolean CG;
    public /* synthetic */ boolean CH;
    public final /* synthetic */ d68.fq CJ;
    public final /* synthetic */ String CK;
    public final /* synthetic */ h9.c6 CL;
    public final /* synthetic */ h9.c6 CM;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gs(d68.fq fqVar, String str, h9.c6 c6Var, h9.c6 c6Var2, p58.f fVar) {
        super(2, fVar);
        this.CJ = fqVar;
        this.CK = str;
        this.CL = c6Var;
        this.CM = c6Var2;
    }

    @Override // p60.b
    public final p58.f create(Object obj, p58.f fVar) {
        gs gsVar = new gs(this.CJ, this.CK, this.CL, this.CM, fVar);
        gsVar.CH = ((Boolean) obj).booleanValue();
        return gsVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        long jC;
        boolean z = this.CH;
        p51.j.F(obj);
        boolean z8 = this.CG;
        p51.b2 b2Var = p51.b2.B;
        String str = this.CK;
        d68.fq fqVar = this.CJ;
        h9.c6 c6Var = this.CL;
        if (!z8) {
            if (z) {
                List list = h0.D;
                if (!((Boolean) c6Var.getValue()).booleanValue()) {
                    jC = p80.s.C();
                    long j = h0.G;
                    d67.v vVar = new d67.v(fqVar, str, c6Var, (byte) 11);
                    this.CH = z;
                    this.CF = jC;
                    this.CG = true;
                    Object objC2 = p90.b9.C2(j, vVar, this);
                    p59.b bVar = p59.b.CF;
                    if (objC2 == bVar) {
                        return bVar;
                    }
                }
            }
            return b2Var;
        }
        jC = this.CF;
        List list2 = h0.D;
        if (((Boolean) c6Var.getValue()).booleanValue() && !fqVar.V.contains(new k32.c2(str)) && !fqVar.T.contains(new k32.c2(str))) {
            ((p69.g) this.CM.getValue()).invoke(new Long(p80.j.P(p80.v.K(jC))));
        }
        return b2Var;
    }
}
