package e32;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class rm implements g3.j {
    public final /* synthetic */ byte B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ Object D;

    public /* synthetic */ rm(Object obj, Object obj2, byte b) {
        this.B = b;
        this.C = obj;
        this.D = obj2;
    }

    @Override // g3.j
    public final void B(g3.k kVar) {
        byte b = this.B;
        Object obj = this.D;
        Object obj2 = this.C;
        switch (b) {
            case 0:
                ((g3.j) obj2).B(kVar);
                ((g3.j) obj).B(kVar);
                break;
            default:
                n4.bh bhVar = (n4.bh) obj;
                g4.bs bsVar = kVar.CH;
                for (p76.n nVar : (List) ((p69.g) obj2).invoke(bsVar)) {
                    int i = nVar.CF;
                    int i24 = nVar.CG;
                    int i39 = i24 + 1;
                    kVar.B(bhVar, i, i39);
                    Character chCR = p79.x.CR(bsVar, i39);
                    if (chCR != null && chCR.charValue() == ' ') {
                        kVar.B(k47.h.B, i39, i24 + 2);
                    }
                }
                break;
        }
    }
}
