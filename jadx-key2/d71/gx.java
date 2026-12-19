package d71;

/* JADX INFO: loaded from: classes3.dex */
public final class gx extends g51.g implements p69.j {
    public final /* synthetic */ byte CJ = 1;
    public boolean CK;
    public final /* synthetic */ float CL;
    public final /* synthetic */ Object CM;
    public final /* synthetic */ Object CN;
    public final /* synthetic */ Object CP;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gx(h9.c6 c6Var, float f, d5.dl dlVar, h9.c6 c6Var2) {
        super(2, null);
        this.CM = c6Var;
        this.CL = f;
        this.CN = dlVar;
        this.CP = c6Var2;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CJ;
        p51.b2 b2Var = p51.b2.B;
        Object obj2 = this.CP;
        Object obj3 = this.CN;
        Object obj4 = this.CM;
        p59.b bVar = p59.b.CF;
        switch (b) {
            case 0:
                p69.g gVar = (p69.g) obj4;
                k3.bd bdVar = (k3.bd) this.CH;
                p51.j.F(obj);
                if (!this.CK) {
                    if (bdVar == null) {
                        gVar.invoke(null);
                        return b2Var;
                    }
                    p90.b4 b4Var = ((g12.j) obj3).getDefault();
                    gw gwVar = new gw(this.CL, bdVar, (o6.d) obj2);
                    this.CH = bdVar;
                    this.CK = true;
                    obj = p90.b9.BX(b4Var, gwVar, this);
                    if (obj == bVar) {
                        return bVar;
                    }
                }
                Float f = (Float) obj;
                if (f == null) {
                    return b2Var;
                }
                gVar.invoke(new d68.l0(bdVar, f.floatValue()));
                return b2Var;
            default:
                p90.b8 b8Var = (p90.b8) this.CH;
                p51.j.F(obj);
                if (this.CK) {
                    return b2Var;
                }
                j6.x xVar = (j6.x) b8Var.CG().F0(j6.c.K4);
                p70.b2 b2Var2 = new p70.b2();
                p93.cg cgVarBX = h9.j.BX(new h13.x((h9.c6) obj4, (byte) 25));
                h23.cg cgVar = new h23.cg(b2Var2, this.CL, xVar, (d5.dl) obj3, (h9.c6) obj2);
                this.CH = null;
                this.CK = true;
                return p93.v.P(cgVarBX, cgVar, this) == bVar ? bVar : b2Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gx(p69.g gVar, g12.j jVar, float f, o6.d dVar) {
        super(2, null);
        this.CM = gVar;
        this.CN = jVar;
        this.CL = f;
        this.CP = dVar;
    }
}
