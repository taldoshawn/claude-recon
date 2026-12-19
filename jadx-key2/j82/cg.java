package j82;

import d09.s6;

/* JADX INFO: loaded from: classes6.dex */
public final class cg extends g51.f implements p69.g {
    public boolean CH;
    public final /* synthetic */ cj CJ;
    public final /* synthetic */ String CK;
    public final /* synthetic */ b10.l CL;
    public final /* synthetic */ s6 CM;
    public final /* synthetic */ p80.t CN;
    public final /* synthetic */ p69.g CP;
    public final /* synthetic */ b13.cj JX;
    public final /* synthetic */ int JZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cg(cj cjVar, String str, b10.l lVar, s6 s6Var, p80.t tVar, p69.g gVar, b13.cj cjVar2, int i) {
        super(1, null);
        this.CJ = cjVar;
        this.CK = str;
        this.CL = lVar;
        this.CM = s6Var;
        this.CN = tVar;
        this.CP = gVar;
        this.JX = cjVar2;
        this.JZ = i;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        p51.j.F(obj);
        if (this.CH) {
            return obj;
        }
        this.CH = true;
        cj cjVar = this.CJ;
        cjVar.getClass();
        Object objN = cjVar.N(this.CK, this.CL, this.CM, this.CN, this.CP, this.JX, this.JZ, new ch(cjVar, this));
        p59.b bVar = p59.b.CF;
        return objN == bVar ? bVar : objN;
    }
}
