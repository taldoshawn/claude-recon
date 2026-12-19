package e32;

/* JADX INFO: loaded from: classes.dex */
public final class fc extends g51.l implements p69.j {
    public boolean CF;
    public final /* synthetic */ h9.c6 CG;
    public final /* synthetic */ k0 CH;
    public final /* synthetic */ j77.dl CJ;
    public final /* synthetic */ e42.h CK;
    public final /* synthetic */ h9.c6 CL;
    public final /* synthetic */ k1.p CM;
    public final /* synthetic */ l7 CN;
    public final /* synthetic */ h9.c6 CP;
    public final /* synthetic */ h9.c6 JX;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fc(h9.c6 c6Var, k0 k0Var, j77.dl dlVar, e42.h hVar, h9.c6 c6Var2, k1.p pVar, l7 l7Var, h9.c6 c6Var3, h9.c6 c6Var4, p58.f fVar) {
        super(2, fVar);
        this.CG = c6Var;
        this.CH = k0Var;
        this.CJ = dlVar;
        this.CK = hVar;
        this.CL = c6Var2;
        this.CM = pVar;
        this.CN = l7Var;
        this.CP = c6Var3;
        this.JX = c6Var4;
    }

    @Override // p60.b
    public final p58.f create(Object obj, p58.f fVar) {
        return new fc(this.CG, this.CH, this.CJ, this.CK, this.CL, this.CM, this.CN, this.CP, this.JX, fVar);
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        p51.j.F(obj);
        boolean z = this.CF;
        p51.b2 b2Var = p51.b2.B;
        if (!z) {
            p93.cg cgVarBX = h9.j.BX(new e19.d1(this.CG, this.CH, (byte) 2));
            fb fbVar = new fb(this.CG, this.CJ, this.CK, this.CL, this.CH, this.CM, this.CN, this.CP, this.JX);
            this.CF = true;
            Object objB = cgVarBX.B(new j25.bg(fbVar, (byte) 21), this);
            p59.b bVar = p59.b.CF;
            if (objB != bVar) {
                objB = b2Var;
            }
            if (objB == bVar) {
                return bVar;
            }
        }
        return b2Var;
    }
}
