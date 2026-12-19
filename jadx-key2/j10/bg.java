package j10;

/* JADX INFO: loaded from: classes6.dex */
public final class bg extends p60.d {
    public final /* synthetic */ byte CF;
    public /* synthetic */ Object CG;
    public byte CH;
    public Object CJ;
    public Object CK;
    public Object CL;
    public Object CM;
    public Object CN;
    public Object CP;
    public Object JX;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bg(Object obj, p58.f fVar, byte b) {
        super(fVar);
        this.CF = b;
        this.JX = obj;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        switch (this.CF) {
            case 0:
                this.CG = obj;
                return ((bj) this.JX).B2(null, null, null, null, null, null, this);
            case 1:
                this.CG = obj;
                return ((p7) this.JX).K(null, null, null, this);
            case 2:
                this.CG = obj;
                return ((j83.qd) this.JX).J(null, null, null, this);
            case 3:
                this.CG = obj;
                return ((k03.h) this.JX).K(null, null, this);
            case 4:
                this.CG = obj;
                return k03.h.L(null, null, null, null, null, null, null, this);
            case 5:
                this.CG = obj;
                return ((k92.br) this.JX).D(null, null, null, null, null, this);
            default:
                this.CG = obj;
                return ((l19.c9) this.JX).D(null, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bg(k03.h hVar, p58.f fVar) {
        super(fVar);
        this.CF = (byte) 4;
    }
}
