package p93;

import kotlinx.coroutines.flow.internal.AbortFlowException;

/* JADX INFO: loaded from: classes2.dex */
public final class b5 implements p {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ p CG;
    public final /* synthetic */ p69.j CH;

    public b5(p pVar, p69.j jVar) {
        this.CF = (byte) 0;
        this.CH = jVar;
        this.CG = pVar;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0030  */
    /* JADX WARN: Code duplicated, block: B:30:0x0062  */
    /* JADX WARN: Code duplicated, block: B:33:0x006b  */
    /* JADX WARN: Code duplicated, block: B:43:0x0091  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v1, types: [p60.d] */
    /* JADX WARN: Type inference failed for: r4v3, types: [p60.d] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p93.p
    public final Object B(q qVar, p58.f fVar) {
        b4 b4Var;
        int i;
        bl blVar;
        bn bnVar;
        byte b = this.CF;
        ?? r6 = "call to 'resume' before 'invoke' with coroutine";
        p51.b2 b2Var = p51.b2.B;
        p59.b bVar = p59.b.CF;
        p69.j jVar = this.CH;
        p pVar = this.CG;
        switch (b) {
            case 0:
                if (fVar instanceof b4) {
                    b4Var = (b4) fVar;
                    int i24 = b4Var.CG;
                    if ((i24 & Integer.MIN_VALUE) != 0) {
                        b4Var.CG = i24 - Integer.MIN_VALUE;
                    } else {
                        b4Var = new b4(this, fVar);
                    }
                } else {
                    b4Var = new b4(this, fVar);
                }
                Object obj = b4Var.CF;
                int i39 = b4Var.CG;
                try {
                    if (i39 != 0) {
                        if (i39 == 1) {
                            i = b4Var.CL;
                            p94.x xVar = b4Var.CK;
                            qVar = b4Var.CJ;
                            p51.j.F(obj);
                            r6 = xVar;
                        } else {
                            if (i39 != 2) {
                                p99.d.Q("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            p51.j.F(obj);
                        }
                        return b2Var;
                    }
                    p51.j.F(obj);
                    p94.x xVar2 = new p94.x(qVar, b4Var.getContext());
                    b4Var.CJ = qVar;
                    b4Var.CK = xVar2;
                    b4Var.CL = 0;
                    b4Var.CG = 1;
                    Object objInvoke = jVar.invoke(xVar2, b4Var);
                    i = 0;
                    r6 = xVar2;
                    if (objInvoke == bVar) {
                        return bVar;
                    }
                    r6.releaseIntercepted();
                    b4Var.CJ = null;
                    b4Var.CK = null;
                    b4Var.CL = i;
                    b4Var.CG = 2;
                    if (pVar.B(qVar, b4Var) == bVar) {
                        return bVar;
                    }
                    return b2Var;
                } catch (Throwable th) {
                    r6.releaseIntercepted();
                    throw th;
                }
            case 1:
                Object objB = pVar.B(new c69.j((Object) new p70.b2(), qVar, (Object) jVar, (byte) 17), fVar);
                return objB == bVar ? objB : b2Var;
            case 2:
                if (fVar instanceof bl) {
                    blVar = (bl) fVar;
                    int i100 = blVar.CG;
                    if ((i100 & Integer.MIN_VALUE) != 0) {
                        blVar.CG = i100 - Integer.MIN_VALUE;
                    } else {
                        blVar = new bl(this, fVar);
                    }
                } else {
                    blVar = new bl(this, fVar);
                }
                Object obj2 = blVar.CF;
                int i101 = blVar.CG;
                if (i101 != 0) {
                    if (i101 != 1) {
                        p99.d.Q("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    bnVar = blVar.CJ;
                    try {
                        p51.j.F(obj2);
                    } catch (AbortFlowException e) {
                        e = e;
                        if (e.CF == bnVar) {
                            throw e;
                        }
                        p90.b9.X(blVar.getContext());
                    }
                    break;
                } else {
                    p51.j.F(obj2);
                    bnVar = new bn(jVar, qVar);
                    try {
                        blVar.CJ = bnVar;
                        blVar.CG = 1;
                        if (pVar.B(bnVar, blVar) == bVar) {
                            return bVar;
                        }
                    } catch (AbortFlowException e14) {
                        e = e14;
                        if (e.CF == bnVar) {
                            throw e;
                        }
                        p90.b9.X(blVar.getContext());
                    }
                }
                return b2Var;
            default:
                Object objB2 = pVar.B(new bn(qVar, jVar), fVar);
                return objB2 == bVar ? objB2 : b2Var;
        }
    }

    public /* synthetic */ b5(p pVar, p69.j jVar, byte b) {
        this.CF = b;
        this.CG = pVar;
        this.CH = jVar;
    }
}
