package d27;

/* JADX INFO: loaded from: classes3.dex */
public final class l extends g51.l implements p69.j {
    public boolean CF;
    public final /* synthetic */ int CG;
    public final /* synthetic */ s CH;
    public final /* synthetic */ p69.g CJ;
    public final /* synthetic */ Long CK;
    public final /* synthetic */ p74.f CL;
    public final /* synthetic */ p69.j CM;
    public final /* synthetic */ p69.g CN;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(int i, s sVar, p69.g gVar, Long l, p74.f fVar, p69.j jVar, p69.g gVar2, p58.f fVar2) {
        super(2, fVar2);
        this.CG = i;
        this.CH = sVar;
        this.CJ = gVar;
        this.CK = l;
        this.CL = fVar;
        this.CM = jVar;
        this.CN = gVar2;
    }

    @Override // p60.b
    public final p58.f create(Object obj, p58.f fVar) {
        return new l(this.CG, this.CH, this.CJ, this.CK, this.CL, this.CM, this.CN, fVar);
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        p51.j.F(obj);
        if (this.CF) {
            return obj;
        }
        this.CF = true;
        q qVar = n.B;
        Object objW = n.W(this.CG, this.CH, this.CJ, this.CK, this.CL, this.CM, this.CN, new j(this));
        p59.b bVar = p59.b.CF;
        return objW == bVar ? bVar : objW;
    }
}
