package j10;

/* JADX INFO: loaded from: classes6.dex */
public final class hg extends p60.l implements p69.k {
    public Boolean CF;
    public boolean CG;
    public /* synthetic */ long CH;

    @Override // p69.k
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        long j = ((p80.j) obj).CF;
        hg hgVar = new hg(3, (p58.f) obj3);
        hgVar.CH = j;
        return hgVar.invokeSuspend(p51.b2.B);
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        long j = this.CH;
        p51.j.F(obj);
        if (this.CG) {
            return this.CF;
        }
        Boolean bool = Boolean.FALSE;
        this.CF = bool;
        this.CH = j;
        this.CG = true;
        Object objW = p90.b9.W(j, this);
        p59.b bVar = p59.b.CF;
        return objW == bVar ? bVar : bool;
    }
}
