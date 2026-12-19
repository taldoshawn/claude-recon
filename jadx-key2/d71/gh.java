package d71;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class gh implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ k7.c CG;

    public /* synthetic */ gh(k7.c cVar, byte b) {
        this.CF = b;
        this.CG = cVar;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        k7.c cVar = this.CG;
        switch (b) {
            case 0:
                k6.f fVar = (k6.f) obj;
                fVar.DM(o6.p.B2(fVar.J()), cVar, new d2.ct(fVar, (byte) 2));
                k26.b0.S(fVar, cVar);
                break;
            case 1:
                k6.f fVar2 = (k6.f) obj;
                fVar2.DM(o6.p.B2(fVar2.J()), cVar, new d2.ct(fVar2, (byte) 6));
                k26.b0.S(fVar2, cVar);
                break;
            case 2:
                k6.f fVar3 = (k6.f) obj;
                if (cVar != null) {
                    fVar3.DM(o6.p.B2(fVar3.J()), cVar, new d2.ct(fVar3, (byte) 15));
                } else {
                    fVar3.F1();
                }
                break;
            case 3:
                k26.b0.S((k6.h) obj, cVar);
                break;
            case 4:
                k6.f fVar4 = (k6.f) obj;
                fVar4.F1();
                k26.b0.S(fVar4, cVar);
                break;
            default:
                k6.f fVar5 = (k6.f) obj;
                fVar5.DM(o6.p.B2(fVar5.J()), cVar, new d2.ct(fVar5, (byte) 19));
                break;
        }
        return b2Var;
    }
}
