package d71;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class dj implements p69.b {
    public final /* synthetic */ byte CF = 1;
    public final /* synthetic */ d64.bk CG;
    public final /* synthetic */ d64.dm CH;

    public /* synthetic */ dj(d64.bk bkVar, d64.dm dmVar) {
        this.CG = bkVar;
        this.CH = dmVar;
    }

    @Override // p69.b
    public final Object invoke() {
        byte b = this.CF;
        d64.dm dmVar = this.CH;
        d64.bk bkVar = this.CG;
        switch (b) {
            case 0:
                d64.bg bgVar = (d64.bg) dmVar.R.get(bkVar);
                if (bgVar == null) {
                    return null;
                }
                if (!(bkVar instanceof d64.bj) || !dmVar.L(bkVar)) {
                    bgVar = null;
                }
                if (bgVar != null) {
                    return bgVar.C;
                }
                return null;
            default:
                return bkVar instanceof d64.bh ? new h14.cn(false, new d55.h2(dmVar, bkVar, (byte) 25)) : h14.cq.CH;
        }
    }

    public /* synthetic */ dj(d64.dm dmVar, d64.bk bkVar) {
        this.CH = dmVar;
        this.CG = bkVar;
    }
}
