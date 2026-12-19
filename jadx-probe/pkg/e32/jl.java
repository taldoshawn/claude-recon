package e32;

import f33.cb4;

/* JADX INFO: loaded from: classes4.dex */
public final class jl extends p60.d {
    public final /* synthetic */ byte CF;
    public boolean CG;
    public int CH;
    public /* synthetic */ Object CJ;
    public byte CK;
    public final /* synthetic */ Object CL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jl(Object obj, p58.f fVar, byte b) {
        super(fVar);
        this.CF = b;
        this.CL = obj;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CF;
        Object obj2 = this.CL;
        switch (b) {
            case 0:
                this.CJ = obj;
                return ((k0) obj2).B14(false, this);
            case 1:
                this.CJ = obj;
                return ((cb4) obj2).L(false, this);
            case 2:
                this.CJ = obj;
                return ((k65.w) obj2).B(0, this);
            default:
                this.CJ = obj;
                return ((k69.l) obj2).D(this);
        }
    }
}
