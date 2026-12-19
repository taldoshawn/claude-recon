package e32;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class dg implements p69.g {
    public final /* synthetic */ byte CF = 1;
    public final /* synthetic */ h9.c6 CG;
    public final /* synthetic */ h9.cf CH;

    public /* synthetic */ dg(h9.c6 c6Var, h9.cf cfVar) {
        this.CG = c6Var;
        this.CH = cfVar;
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
    @Override // p69.g
    public final Object invoke(Object obj) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        h9.cf cfVar = this.CH;
        h9.c6 c6Var = this.CG;
        o6.q qVar = (o6.q) obj;
        switch (b) {
            case 0:
                cfVar.P((int) (qVar.B >> 32));
                c6Var.setValue(Boolean.valueOf(((int) (qVar.B >> 32)) > 0));
                break;
            default:
                cfVar.P(((int) (qVar.B & 4294967295L)) > ((Number) c6Var.getValue()).intValue() ? (int) (qVar.B & 4294967295L) : 0);
                break;
        }
        return b2Var;
    }

    public /* synthetic */ dg(h9.cf cfVar, h9.c6 c6Var) {
        this.CH = cfVar;
        this.CG = c6Var;
    }
}
