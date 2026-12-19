package d71;

/* JADX INFO: loaded from: classes5.dex */
public final class fr implements p69.k {
    public static final fr CG = new fr(0);
    public static final fr CH = new fr(1);
    public static final fr CJ = new fr(2);
    public final /* synthetic */ byte CF;

    public /* synthetic */ fr(byte b) {
        this.CF = b;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p69.k
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        k3.b1 b1VarV2;
        k3.b1 b1VarW;
        byte b = this.CF;
        g86.bk bkVar = g86.bk.CH;
        switch (b) {
            case 0:
                g86.bb bbVar = (g86.bb) obj;
                int iIntValue = ((Number) obj3).intValue();
                h9.bf bfVar = (h9.bf) ((h9.m) obj2);
                bfVar.CD(1159780262);
                if (g86.fk.F(bfVar)) {
                    bfVar.CD(-2142663344);
                    long jBC = f93.h.BC(bfVar);
                    bfVar.Z(false);
                    b1VarV2 = new k3.b1(jBC);
                } else {
                    bfVar.CD(-2142662184);
                    b1VarV2 = bkVar.V2(bbVar, bfVar, (iIntValue & 14) | 48);
                    bfVar.Z(false);
                }
                bfVar.Z(false);
                return b1VarV2;
            case 1:
                int iIntValue2 = ((Number) obj3).intValue();
                h9.bf bfVar2 = (h9.bf) ((h9.m) obj2);
                bfVar2.CD(631414661);
                return h0.ct.W(bfVar2, false, bkVar.QJ((g86.bb) obj, bfVar2, (iIntValue2 & 14) | 48));
            default:
                ((Number) obj3).intValue();
                h9.bf bfVar3 = (h9.bf) ((h9.m) obj2);
                bfVar3.CD(103049060);
                if (g86.fk.F(bfVar3)) {
                    bfVar3.CD(245900015);
                    b1VarW = g86.fk.S(bfVar3);
                    bfVar3.Z(false);
                } else {
                    bfVar3.CD(245901162);
                    j93.b3 b3Var = j93.b4.B;
                    b1VarW = h0.ct.W(bfVar3, false, j93.b4.B(bfVar3).DG);
                }
                bfVar3.Z(false);
                return b1VarW;
        }
    }
}
