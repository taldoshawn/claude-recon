package d71;

/* JADX INFO: loaded from: classes3.dex */
public final class mc extends p60.l implements p69.k {
    public final /* synthetic */ byte CF;
    public /* synthetic */ boolean CG;
    public /* synthetic */ boolean CH;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mc(byte b) {
        super(3, null);
        this.CF = b;
    }

    @Override // p69.k
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        Boolean bool = (Boolean) obj;
        byte b44 = 3;
        switch (b) {
            case 0:
                boolean zBooleanValue = bool.booleanValue();
                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                mc mcVar = new mc((byte) 0, b44, (p58.f) obj3);
                mcVar.CG = zBooleanValue;
                mcVar.CH = zBooleanValue2;
                return mcVar.invokeSuspend(b2Var);
            case 1:
                boolean zBooleanValue3 = bool.booleanValue();
                boolean zBooleanValue4 = ((Boolean) obj2).booleanValue();
                mc mcVar2 = new mc((byte) 1, b44, (p58.f) obj3);
                mcVar2.CG = zBooleanValue3;
                mcVar2.CH = zBooleanValue4;
                return mcVar2.invokeSuspend(b2Var);
            case 2:
                boolean zBooleanValue5 = bool.booleanValue();
                boolean zBooleanValue6 = ((Boolean) obj2).booleanValue();
                mc mcVar3 = new mc((byte) 2, b44, (p58.f) obj3);
                mcVar3.CG = zBooleanValue5;
                mcVar3.CH = zBooleanValue6;
                return mcVar3.invokeSuspend(b2Var);
            case 3:
                boolean zBooleanValue7 = bool.booleanValue();
                boolean zBooleanValue8 = ((Boolean) obj2).booleanValue();
                mc mcVar4 = new mc(b44, b44, (p58.f) obj3);
                mcVar4.CG = zBooleanValue7;
                mcVar4.CH = zBooleanValue8;
                return mcVar4.invokeSuspend(b2Var);
            case 4:
                boolean zBooleanValue9 = bool.booleanValue();
                boolean zBooleanValue10 = ((Boolean) obj2).booleanValue();
                mc mcVar5 = new mc((byte) 4, b44, (p58.f) obj3);
                mcVar5.CG = zBooleanValue9;
                mcVar5.CH = zBooleanValue10;
                return mcVar5.invokeSuspend(b2Var);
            case 5:
                boolean zBooleanValue11 = bool.booleanValue();
                boolean zBooleanValue12 = ((Boolean) obj2).booleanValue();
                mc mcVar6 = new mc((byte) 5, b44, (p58.f) obj3);
                mcVar6.CG = zBooleanValue11;
                mcVar6.CH = zBooleanValue12;
                return mcVar6.invokeSuspend(b2Var);
            default:
                boolean zBooleanValue13 = bool.booleanValue();
                boolean zBooleanValue14 = ((Boolean) obj2).booleanValue();
                mc mcVar7 = new mc((byte) 6, b44, (p58.f) obj3);
                mcVar7.CG = zBooleanValue13;
                mcVar7.CH = zBooleanValue14;
                return mcVar7.invokeSuspend(b2Var);
        }
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        switch (this.CF) {
            case 0:
                boolean z = this.CG;
                boolean z8 = this.CH;
                p51.j.F(obj);
                boolean z10 = true;
                if (!z && !z8) {
                    z10 = false;
                }
                return Boolean.valueOf(z10);
            case 1:
                boolean z11 = this.CG;
                boolean z12 = this.CH;
                p51.j.F(obj);
                boolean z13 = false;
                if (z11 && !z12) {
                    z13 = true;
                }
                return Boolean.valueOf(z13);
            case 2:
                boolean z14 = this.CG;
                boolean z15 = this.CH;
                p51.j.F(obj);
                boolean z16 = false;
                if (z14 && !z15) {
                    z16 = true;
                }
                return Boolean.valueOf(z16);
            case 3:
                boolean z17 = this.CG;
                boolean z18 = this.CH;
                p51.j.F(obj);
                boolean z19 = false;
                if (z17 && !z18) {
                    z19 = true;
                }
                return Boolean.valueOf(z19);
            case 4:
                boolean z20 = this.CG;
                boolean z21 = this.CH;
                p51.j.F(obj);
                boolean z22 = false;
                if (!z20 && z21) {
                    z22 = true;
                }
                return Boolean.valueOf(z22);
            case 5:
                boolean z23 = this.CG;
                boolean z24 = this.CH;
                p51.j.F(obj);
                boolean z25 = false;
                if (!z23 && z24) {
                    z25 = true;
                }
                return Boolean.valueOf(z25);
            default:
                boolean z26 = this.CG;
                boolean z27 = this.CH;
                p51.j.F(obj);
                boolean z28 = true;
                if (!z26 && !z27) {
                    z28 = false;
                }
                return Boolean.valueOf(z28);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mc(byte b, int i, p58.f fVar) {
        super(i, fVar);
        this.CF = b;
    }
}
