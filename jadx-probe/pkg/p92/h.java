package p92;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends p60.d {
    public /* synthetic */ Object CF;
    public final /* synthetic */ k CG;
    public int CH;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(k kVar, p58.f fVar) {
        super(fVar);
        this.CG = kVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        this.CF = obj;
        this.CH |= Integer.MIN_VALUE;
        Object objBH = k.BH(this.CG, this);
        return objBH == p59.b.CF ? objBH : new t(objBH);
    }
}
