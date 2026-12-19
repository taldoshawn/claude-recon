package e87;

import f15.ll;
import k08.bk;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends p60.d {
    public final /* synthetic */ byte CF;
    public boolean CG;
    public boolean CH;
    public Object CJ;
    public /* synthetic */ Object CK;
    public byte CL;
    public Object CM;
    public Object CN;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(Object obj, p58.f fVar, byte b) {
        super(fVar);
        this.CF = b;
        this.CN = obj;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        switch (this.CF) {
            case 0:
                this.CK = obj;
                return ((j) this.CN).B(null, null, false, this);
            case 1:
                this.CK = obj;
                return ((ll) this.CN).K(false, this);
            case 2:
                this.CK = obj;
                return h16.b6.C(null, null, null, false, null, false, null, this);
            case 3:
                this.CK = obj;
                return ((h80.v) this.CN).B(null, false, false, this);
            default:
                this.CK = obj;
                return ((bk) this.CN).F(false, false, null, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(p58.f fVar) {
        super(fVar);
        this.CF = (byte) 2;
    }
}
