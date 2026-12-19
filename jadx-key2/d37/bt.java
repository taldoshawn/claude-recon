package d37;

/* JADX INFO: loaded from: classes.dex */
public final class bt extends g51.l implements p69.j {
    public final /* synthetic */ byte CF;
    public boolean CG;
    public final /* synthetic */ g16.b2 CH;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bt(g16.b2 b2Var, p58.f fVar, byte b) {
        super(2, fVar);
        this.CF = b;
        this.CH = b2Var;
    }

    @Override // p60.b
    public final p58.f create(Object obj, p58.f fVar) {
        switch (this.CF) {
            case 0:
                return new bt(this.CH, fVar, (byte) 0);
            case 1:
                return new bt(this.CH, fVar, (byte) 1);
            case 2:
                return new bt(this.CH, fVar, (byte) 2);
            default:
                return new bt(this.CH, fVar, (byte) 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:43:0x0108  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        Object objP;
        g68.k kVar;
        Object objC6;
        byte b = this.CF;
        g16.b2 b2Var = this.CH;
        p59.b bVar = p59.b.CF;
        p51.b2 b2Var2 = p51.b2.B;
        p58.f fVar = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        switch (b) {
            case 0:
                p51.j.F(obj);
                if (!this.CG) {
                    e81.hq hqVar = (e81.hq) b2Var.G(e81.hq.class, null);
                    this.CG = true;
                    if (hqVar.B == null) {
                        objP = b2Var2;
                    } else {
                        objP = p93.v.P(h9.j.BX(new e81.hp(hqVar, objArr2 == true ? 1 : 0)), new f5(hqVar, objArr == true ? 1 : 0, (byte) 7), this);
                        if (objP != bVar) {
                            objP = b2Var2;
                        }
                    }
                    if (objP == bVar) {
                        return bVar;
                    }
                }
                return b2Var2;
            case 1:
                p51.j.F(obj);
                if (this.CG) {
                    if (!b2Var.K()) {
                        ((d97.b) b2Var.G(d97.b.class, null)).B.B();
                    }
                } else if (!b2Var.K()) {
                    ((d97.d) b2Var.G(d97.d.class, null)).B();
                    ((p90.c7) ((g68.k) b2Var.G(g68.k.class, null)).H.getValue()).C4();
                    h80.ch chVar = (h80.ch) b2Var.G(h80.ch.class, null);
                    if (!chVar.P) {
                        chVar.P = true;
                        p90.b9.BF(chVar.J, chVar.K.C(), 0, new g66.k((Object) chVar, fVar, (byte) 18), 2);
                    }
                    d47.cg cgVar = new d47.cg((byte) 29);
                    this.CG = true;
                    if (h9.j.B7(getContext()).BT(cgVar, this) == bVar) {
                        return bVar;
                    }
                    if (!b2Var.K()) {
                        ((d97.b) b2Var.G(d97.b.class, null)).B.B();
                    }
                }
                return b2Var2;
            case 2:
                p51.j.F(obj);
                if (this.CG) {
                    o80.k.N();
                    return null;
                }
                if (b2Var.K()) {
                    return b2Var2;
                }
                h24.b4 b4Var = (h24.b4) b2Var.G(h24.b4.class, null);
                h75.kl klVar = (h75.kl) b2Var.G(h75.kl.class, null);
                String str = ((k32.c) b2Var.G(k32.c.class, null)).B;
                d45.bx bxVar = new d45.bx((Object) b4Var, (byte) 4);
                this.CG = true;
                klVar.B(str, bxVar, new c62.b4(klVar, this, (byte) 10));
                return bVar;
            default:
                p51.j.F(obj);
                if (!this.CG) {
                    if (b2Var == null || (kVar = (g68.k) b2Var.L(g68.k.class, null)) == null) {
                        return null;
                    }
                    this.CG = true;
                    p51.p pVar = kVar.H;
                    if (!pVar.C() || (objC6 = ((p90.c7) pVar.getValue()).C6(this)) != bVar) {
                        objC6 = b2Var2;
                    }
                    if (objC6 == bVar) {
                        return bVar;
                    }
                }
                return b2Var2;
        }
    }
}
