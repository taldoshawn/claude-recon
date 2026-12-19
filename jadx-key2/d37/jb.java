package d37;

/* JADX INFO: loaded from: classes.dex */
public final class jb extends p60.l implements p69.k {
    public final /* synthetic */ byte CF;
    public /* synthetic */ boolean CG;
    public /* synthetic */ boolean CH;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jb(byte b, int i, p58.f fVar) {
        super(i, fVar);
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
                jb jbVar = new jb((byte) 0, b44, (p58.f) obj3);
                jbVar.CG = zBooleanValue;
                jbVar.CH = zBooleanValue2;
                return jbVar.invokeSuspend(b2Var);
            case 1:
                boolean zBooleanValue3 = bool.booleanValue();
                boolean zBooleanValue4 = ((Boolean) obj2).booleanValue();
                jb jbVar2 = new jb((byte) 1, b44, (p58.f) obj3);
                jbVar2.CG = zBooleanValue3;
                jbVar2.CH = zBooleanValue4;
                return jbVar2.invokeSuspend(b2Var);
            case 2:
                boolean zBooleanValue5 = bool.booleanValue();
                boolean zBooleanValue6 = ((Boolean) obj2).booleanValue();
                jb jbVar3 = new jb((byte) 2, b44, (p58.f) obj3);
                jbVar3.CG = zBooleanValue5;
                jbVar3.CH = zBooleanValue6;
                return jbVar3.invokeSuspend(b2Var);
            case 3:
                boolean zBooleanValue7 = bool.booleanValue();
                boolean zBooleanValue8 = ((Boolean) obj2).booleanValue();
                jb jbVar4 = new jb(b44, b44, (p58.f) obj3);
                jbVar4.CG = zBooleanValue7;
                jbVar4.CH = zBooleanValue8;
                return jbVar4.invokeSuspend(b2Var);
            case 4:
                boolean zBooleanValue9 = bool.booleanValue();
                boolean zBooleanValue10 = ((Boolean) obj2).booleanValue();
                jb jbVar5 = new jb((byte) 4, b44, (p58.f) obj3);
                jbVar5.CG = zBooleanValue9;
                jbVar5.CH = zBooleanValue10;
                return jbVar5.invokeSuspend(b2Var);
            default:
                boolean zBooleanValue11 = bool.booleanValue();
                boolean zBooleanValue12 = ((Boolean) obj2).booleanValue();
                jb jbVar6 = new jb((byte) 5, b44, (p58.f) obj3);
                jbVar6.CG = zBooleanValue11;
                jbVar6.CH = zBooleanValue12;
                return jbVar6.invokeSuspend(b2Var);
        }
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        boolean z = false;
        switch (this.CF) {
            case 0:
                boolean z8 = this.CG;
                boolean z10 = this.CH;
                p51.j.F(obj);
                if (z8 && !z10) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 1:
                boolean z11 = this.CG;
                boolean z12 = this.CH;
                p51.j.F(obj);
                if (z11 && z12) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 2:
                boolean z13 = this.CG;
                boolean z14 = this.CH;
                p51.j.F(obj);
                if (z13 && z14) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 3:
                boolean z15 = this.CG;
                boolean z16 = this.CH;
                p51.j.F(obj);
                if (z15 && z16) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 4:
                boolean z17 = this.CG;
                boolean z18 = this.CH;
                p51.j.F(obj);
                return Boolean.valueOf(z17 || z18);
            default:
                boolean z19 = this.CG;
                boolean z20 = this.CH;
                p51.j.F(obj);
                if (!z19 && z20) {
                    z = true;
                }
                return Boolean.valueOf(z);
        }
    }
}
