package e32;

/* JADX INFO: loaded from: classes4.dex */
public final class fp implements p93.q {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ k0 CG;

    public /* synthetic */ fp(k0 k0Var, byte b) {
        this.CF = b;
        this.CG = k0Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0029, code lost:
    
        if (r4.B62(new e32.hz(r4, r5, (byte) 8)) == r3) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object B(c67.s r5) {
        /*
            r4 = this;
            java.lang.Object r0 = r5.CG
            p51.j.F(r0)
            byte r0 = r5.CH
            p59.b r3 = p59.b.CF
            r2 = 1
            if (r0 == 0) goto Lf
            if (r0 == r2) goto L19
            goto L2c
        Lf:
            long r0 = e32.k1.C
            r5.CH = r2
            java.lang.Object r0 = p90.b9.W(r0, r5)
            if (r0 == r3) goto L2b
        L19:
            r0 = 2
            r5.CH = r0
            e32.hz r0 = new e32.hz
            e32.k0 r4 = r4.CG
            r1 = 8
            r0.<init>(r4, r5, r1)
            java.lang.Object r0 = r4.B62(r0)
            if (r0 != r3) goto L2c
        L2b:
            return r3
        L2c:
            p51.b2 r0 = p51.b2.B
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: e32.fp.B(c67.s):java.lang.Object");
    }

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
    @Override // p93.q
    public final Object emit(Object obj, p58.f fVar) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        k0 k0Var = this.CG;
        switch (b) {
            case 0:
                j73.bv bvVar = (j73.bv) obj;
                m06.d dVar = k0Var.NT;
                String string = p79.x.FG(bvVar.getText()).toString();
                if (string.length() != 0) {
                    j77.ff ffVarWQ = k0Var.WQ();
                    if (ffVarWQ != null) {
                        ffVarWQ.F();
                        ffVarWQ.S = string;
                        if (ffVarWQ.R == null) {
                            ffVarWQ.M(string);
                        }
                    } else {
                        h6 h6VarTP = k0Var.TP();
                        if (h6VarTP != null) {
                            h6 h6VarD = h6VarTP.D(k0Var.N3.G().CH.toString());
                            String str = h6VarD.F;
                            int iB38 = bvVar.B38();
                            if (!h6VarD.K || !string.equals(str)) {
                                h6 h6VarBD8 = k0Var.BD8(h6VarD, string, iB38, true);
                                if (h6VarBD8.K) {
                                    dVar.C9(iB38, h6VarBD8.M.D);
                                }
                            } else if (iB38 != h6VarD.L) {
                                String str2 = h6VarD.G;
                                String str3 = h6VarD.B;
                                long j = h6VarD.C;
                                long j30 = h6VarD.D;
                                boolean z = h6VarD.H;
                                String str4 = h6VarD.J;
                                boolean z8 = h6VarD.K;
                                h6 h6Var = new h6(str3, j, j30, str, str2, z, str4, z8, iB38);
                                k0Var.B77(h6Var);
                                if (z8) {
                                    dVar.C9(iB38, h6Var.M.D);
                                }
                            }
                        }
                    }
                }
                return b2Var;
            case 1:
                p51.k kVar = (p51.k) obj;
                e38.h0 h0Var = (e38.h0) kVar.CF;
                boolean zBooleanValue = ((Boolean) kVar.CG).booleanValue();
                mr mrVar = k0Var.L1;
                if (mrVar != null) {
                    mq mqVar = mq.CH;
                    if (!mrVar.equals(mqVar)) {
                        if (zBooleanValue) {
                            c9.B5(k0Var.RN(), k0Var.V4(), null, 6);
                            k0Var.L1 = mqVar;
                        } else {
                            mr mrVar2 = k0Var.L1;
                            if ((mrVar2 instanceof mn) && h0Var != null && !h0Var.equals(((mn) mrVar2).B)) {
                                c9.B5(k0Var.RN(), k0Var.V4(), h0Var, 4);
                                k0Var.L1 = new mn(h0Var);
                            }
                        }
                    }
                }
                return b2Var;
            default:
                return B(new c67.s(this, fVar, (byte) 16));
        }
    }
}
