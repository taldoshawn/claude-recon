package j10;

/* JADX INFO: loaded from: classes5.dex */
public final class ks extends g51.f implements p69.j {
    public boolean CH;
    public final /* synthetic */ p90.z CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ks(p90.z zVar) {
        super(2, null);
        this.CJ = zVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        p51.j.F(obj);
        if (this.CH) {
            return obj;
        }
        this.CH = true;
        Object objV = ((p90.b0) this.CJ).V(this);
        p59.b bVar = p59.b.CF;
        return objV == bVar ? bVar : objV;
    }
}
