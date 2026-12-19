package d71;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d6 implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ nn CG;

    public /* synthetic */ d6(nn nnVar, byte b) {
        this.CF = b;
        this.CG = nnVar;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        nn nnVar = this.CG;
        switch (b) {
            case 0:
                nnVar.B((int) (((o6.q) obj).B & 4294967295L));
                return b2Var;
            case 1:
                return new d8(nnVar, (byte) 0);
            case 2:
                nnVar.B((int) (((o6.q) obj).B & 4294967295L));
                return b2Var;
            case 3:
                return new d8(nnVar, (byte) 1);
            case 4:
                nnVar.B((int) (((o6.q) obj).B & 4294967295L));
                return b2Var;
            case 5:
                return new d8(nnVar, (byte) 2);
            case 6:
                nnVar.D.P((int) (((o6.q) obj).B & 4294967295L));
                return b2Var;
            default:
                nnVar.C.P((int) (((o6.q) obj).B & 4294967295L));
                return b2Var;
        }
    }
}
