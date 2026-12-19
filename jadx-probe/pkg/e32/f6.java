package e32;

/* JADX INFO: loaded from: classes.dex */
public final class f6 extends g51.l implements p69.j {
    public final /* synthetic */ byte CF;
    public boolean CG;
    public final /* synthetic */ k0 CH;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f6(boolean z, k0 k0Var, p58.f fVar, byte b) {
        super(2, fVar);
        this.CF = b;
        this.CG = z;
        this.CH = k0Var;
    }

    @Override // p60.b
    public final p58.f create(Object obj, p58.f fVar) {
        byte b = this.CF;
        k0 k0Var = this.CH;
        switch (b) {
            case 0:
                return new f6(this.CG, k0Var, fVar, (byte) 0);
            case 1:
                return new f6(this.CG, k0Var, fVar, (byte) 1);
            case 2:
                return new f6(k0Var, fVar, (byte) 2);
            case 3:
                f6 f6Var = new f6(k0Var, fVar, (byte) 3);
                f6Var.CG = ((Boolean) obj).booleanValue();
                return f6Var;
            case 4:
                f6 f6Var2 = new f6(k0Var, fVar, (byte) 4);
                f6Var2.CG = ((Boolean) obj).booleanValue();
                return f6Var2;
            case 5:
                f6 f6Var3 = new f6(k0Var, fVar, (byte) 5);
                f6Var3.CG = ((Boolean) obj).booleanValue();
                return f6Var3;
            case 6:
                return new f6(k0Var, fVar, (byte) 6);
            case 7:
                f6 f6Var4 = new f6(k0Var, fVar, (byte) 7);
                f6Var4.CG = ((Boolean) obj).booleanValue();
                return f6Var4;
            case 8:
                return new f6(k0Var, fVar, (byte) 8);
            case 9:
                f6 f6Var5 = new f6(k0Var, fVar, (byte) 9);
                f6Var5.CG = ((Boolean) obj).booleanValue();
                return f6Var5;
            case 10:
                f6 f6Var6 = new f6(k0Var, fVar, (byte) 10);
                f6Var6.CG = ((Boolean) obj).booleanValue();
                return f6Var6;
            case 11:
                f6 f6Var7 = new f6(k0Var, fVar, (byte) 11);
                f6Var7.CG = ((Boolean) obj).booleanValue();
                return f6Var7;
            case 12:
                f6 f6Var8 = new f6(k0Var, fVar, (byte) 12);
                f6Var8.CG = ((Boolean) obj).booleanValue();
                return f6Var8;
            default:
                return new f6(k0Var, fVar, (byte) 13);
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x009c  */
    /* JADX WARN: Code duplicated, block: B:67:? A[RETURN, SYNTHETIC] */
    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CF;
        p59.b bVar = p59.b.CF;
        p51.b2 b2Var = p51.b2.B;
        k0 k0Var = this.CH;
        byte b44 = 0;
        switch (b) {
            case 0:
                p51.j.F(obj);
                if (this.CG) {
                    g21.k kVar = k0Var.JZ.B;
                    k2.C.getClass();
                    g21.p.C(kVar, k2.J());
                }
                return b2Var;
            case 1:
                p51.j.F(obj);
                if (this.CG) {
                    g21.k kVar2 = k0Var.JZ.B;
                    k2.C.getClass();
                    g21.p.C(kVar2, k2.BB());
                }
                return b2Var;
            case 2:
                p51.j.F(obj);
                if (!this.CG) {
                    d50.bm bmVar = new d50.bm(g10.b.F(new gg(k0Var, (byte) 9)), (byte) 7);
                    gm gmVar = new gm(k0Var, b44);
                    this.CG = true;
                    if (bmVar.B(gmVar, this) == bVar) {
                        return bVar;
                    }
                }
                return b2Var;
            case 3:
                boolean z = this.CG;
                p51.j.F(obj);
                e37.cc ccVar = k0Var.KG;
                String strTQ = k0Var.TQ();
                e59.h hVar = ccVar.B;
                if (hVar != null) {
                    e59.c.B(hVar.B4, new k32.bp(strTQ), k0Var, z);
                }
                return b2Var;
            case 4:
                boolean z8 = this.CG;
                p51.j.F(obj);
                k0Var.KG.H(k0Var, k0Var.TQ(), z8);
                return b2Var;
            case 5:
                boolean z10 = this.CG;
                p51.j.F(obj);
                e37.cc ccVar2 = k0Var.KG;
                String strTQ2 = k0Var.TQ();
                e59.h hVar2 = ccVar2.B;
                if (hVar2 != null) {
                    hVar2.BT(hVar2.BF, strTQ2, z10, false);
                }
                return b2Var;
            case 6:
                p51.j.F(obj);
                if (!this.CG) {
                    e81.ks ksVar = k0Var.JX;
                    this.CG = true;
                    ksVar.getClass();
                    if (ksVar.G(new c69.h(ksVar, this, (byte) 6)) == bVar) {
                        return bVar;
                    }
                }
                return b2Var;
            case 7:
                boolean z11 = this.CG;
                p51.j.F(obj);
                k0Var.RN().T(k0Var, z11);
                return b2Var;
            case 8:
                p51.j.F(obj);
                if (!this.CG) {
                    e37.j jVarPN = k0.PN(k0Var, k0Var.V6(), 2);
                    if (jVarPN == null) {
                        h3 h3VarS7 = k0Var.S7();
                        if ((h3VarS7 != null ? h3VarS7.C() : null) != null) {
                            this.CG = true;
                            if (k0Var.PG(jVarPN, false, new hz(k0Var, this, (byte) 0)) == bVar) {
                                return bVar;
                            }
                        }
                    } else {
                        this.CG = true;
                        if (k0Var.PG(jVarPN, false, new hz(k0Var, this, (byte) 0)) == bVar) {
                            return bVar;
                        }
                    }
                }
                return b2Var;
            case 9:
                boolean z12 = this.CG;
                p51.j.F(obj);
                k0Var.KG.F(k0Var, k0Var.TQ(), z12);
                return b2Var;
            case 10:
                boolean z13 = this.CG;
                p51.j.F(obj);
                e37.cc ccVar3 = k0Var.KG;
                String strTQ3 = k0Var.TQ();
                e59.h hVar3 = ccVar3.B;
                if (hVar3 != null) {
                    e59.c.C(hVar3.BK, new k32.bp(strTQ3), k0Var, z13);
                }
                return b2Var;
            case 11:
                boolean z14 = this.CG;
                p51.j.F(obj);
                k0Var.KG.F(k0Var.R4, k0Var.TQ(), z14);
                return b2Var;
            case 12:
                boolean z15 = this.CG;
                p51.j.F(obj);
                e37.cc ccVar4 = k0Var.KG;
                String strTQ4 = k0Var.TQ();
                e59.h hVar4 = ccVar4.B;
                if (hVar4 != null) {
                    e59.c.C(hVar4.BL, new k32.bp(strTQ4), k0Var, z15);
                }
                return b2Var;
            default:
                p51.j.F(obj);
                if (!this.CG) {
                    long jD = k1.D();
                    this.CG = true;
                    if (p90.b9.W(jD, this) == bVar) {
                        return bVar;
                    }
                }
                k0Var.LW.setValue(Boolean.TRUE);
                return b2Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f6(k0 k0Var, p58.f fVar, byte b) {
        super(2, fVar);
        this.CF = b;
        this.CH = k0Var;
    }
}
