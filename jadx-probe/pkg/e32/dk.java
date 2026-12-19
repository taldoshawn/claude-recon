package e32;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class dk implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ j77.bl CG;

    public /* synthetic */ dk(j77.bl blVar, byte b) {
        this.CF = b;
        this.CG = blVar;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        byte b = this.CF;
        j77.bl blVar = this.CG;
        k2.d dVar = (k2.d) obj;
        switch (b) {
            case 0:
                m1.bh bhVar = blVar.F;
                if (bhVar == null) {
                    return null;
                }
                if (!bhVar.H()) {
                    bhVar = null;
                }
                if (bhVar != null) {
                    return new k2.d(bhVar.BT(dVar.B));
                }
                return null;
            default:
                m1.bh bhVar2 = blVar.F;
                if (bhVar2 == null) {
                    return null;
                }
                if (!bhVar2.H()) {
                    bhVar2 = null;
                }
                if (bhVar2 != null) {
                    return new k2.d(bhVar2.BT(dVar.B));
                }
                return null;
        }
    }
}
