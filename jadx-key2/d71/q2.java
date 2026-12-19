package d71;

/* JADX INFO: loaded from: classes3.dex */
public final class q2 extends g51.f implements p69.j {
    public final /* synthetic */ byte CH;
    public boolean CJ;
    public final /* synthetic */ p69.b CK;
    public final /* synthetic */ p69.b CL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q2(p69.b bVar, p69.b bVar2, byte b) {
        super(2, null);
        this.CH = b;
        this.CK = bVar;
        this.CL = bVar2;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CH;
        p51.b2 b2Var = p51.b2.B;
        p69.b bVar = this.CL;
        p69.b bVar2 = this.CK;
        p59.b bVar3 = p59.b.CF;
        switch (b) {
            case 0:
                p51.j.F(obj);
                boolean z = this.CJ;
                while (((Boolean) bVar2.invoke()).booleanValue() && !((Boolean) bVar.invoke()).booleanValue()) {
                    fb fbVar = new fb((byte) 25);
                    this.CJ = true;
                    p58.k kVar = this.CG;
                    kVar.getClass();
                    if (h9.j.B7(kVar).BT(fbVar, this) == bVar3) {
                        return bVar3;
                    }
                }
                return b2Var;
            case 1:
                p51.j.F(obj);
                if (this.CJ) {
                    return obj;
                }
                i33.b5 b5Var = new i33.b5(h9.j.BX(new d45.c1(bVar2, bVar, (byte) 18)), (byte) 17);
                this.CJ = true;
                Object objB6 = p93.v.B6(b5Var, this);
                return objB6 == bVar3 ? bVar3 : objB6;
            case 2:
                try {
                    if (this.CJ) {
                        p51.j.F(obj);
                    } else {
                        p51.j.F(obj);
                        p93.cg cgVarBX = h9.j.BX(bVar2);
                        h48.g2 g2Var = new h48.g2((byte) 27, 2, null);
                        this.CJ = true;
                        obj = p93.v.B7(cgVarBX, g2Var, this);
                        if (obj == bVar3) {
                            return bVar3;
                        }
                    }
                    ((Boolean) obj).getClass();
                    bVar.invoke();
                    return b2Var;
                } catch (Throwable th) {
                    bVar.invoke();
                    throw th;
                }
            default:
                p51.j.F(obj);
                boolean z8 = this.CJ;
                while (((Boolean) bVar2.invoke()).booleanValue() && ((Boolean) bVar.invoke()).booleanValue()) {
                    j84.p1 p1Var = new j84.p1((byte) 3);
                    this.CJ = true;
                    p58.k kVar2 = this.CG;
                    kVar2.getClass();
                    if (h9.j.B7(kVar2).BT(p1Var, this) == bVar3) {
                        return bVar3;
                    }
                }
                return b2Var;
        }
    }
}
