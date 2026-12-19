package e32;

import i97.vm;

/* JADX INFO: loaded from: classes4.dex */
public final class j9 extends p60.d {
    public final /* synthetic */ byte CF;
    public Object CG;
    public Object CH;
    public boolean CJ;
    public int CK;
    public Object CL;
    public byte CM;
    public Object CN;
    public Object CP;
    public final /* synthetic */ Object JX;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j9(Object obj, p58.f fVar, byte b) {
        super(fVar);
        this.CF = b;
        this.JX = obj;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CF;
        Object obj2 = this.JX;
        switch (b) {
            case 0:
                this.CP = obj;
                return ((k0) obj2).WZ(false, null, this);
            case 1:
                this.CL = obj;
                return ((e62.m) obj2).K(null, false, this);
            case 2:
                this.CH = obj;
                return ((d89.fb) obj2).C7(null, null, false, null, this);
            case 3:
                this.CH = obj;
                return ((i50.t) obj2).H(null, false, this);
            case 4:
                this.CH = obj;
                return ((vm) obj2).B6(false, this);
            default:
                this.CH = obj;
                return ((vm) obj2).BB(this);
        }
    }
}
