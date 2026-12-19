package d37;

import i97.wb;

/* JADX INFO: loaded from: classes5.dex */
public final class hh extends p60.d {
    public final /* synthetic */ byte CF;
    public int CG;
    public boolean CH;
    public Object CJ;
    public byte CK;
    public Object CL;
    public Object CM;
    public Object CN;
    public final /* synthetic */ Object CP;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hh(Object obj, p58.f fVar, byte b) {
        super(fVar);
        this.CF = b;
        this.CP = obj;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CF;
        Object obj2 = this.CP;
        switch (b) {
            case 0:
                this.CJ = obj;
                return ((hk) obj2).F(false, this);
            case 1:
                this.CJ = obj;
                return ((h83.v) obj2).P(null, null, this);
            case 2:
                this.CJ = obj;
                return ((wb) obj2).Q(null, null, false, this);
            case 3:
                this.CJ = obj;
                return ((j11.cs) obj2).B3(null, null, false, this);
            case 4:
                this.CN = obj;
                return ((j83.gm) obj2).C5(null, null, false, false, this);
            default:
                this.CJ = obj;
                return ((l13.bd) obj2).B(null, false, this);
        }
    }
}
