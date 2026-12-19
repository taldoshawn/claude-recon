package com.anthropic.claude.code.remote.bottomsheet;

import f16.b93;
import f16.b95;
import f16.nf;
import f16.p6;
import f19.ch;
import f36.mp;
import f36.n0;
import h9.c6;
import j10.l6;
import j18.bl1;
import j18.bl7;

/* JADX INFO: loaded from: classes4.dex */
public final class h implements n0 {
    public final /* synthetic */ CodeRemoteBottomSheetDestination.WorkspaceFile B;
    public final /* synthetic */ p6 C;
    public final /* synthetic */ String D;
    public final /* synthetic */ b95 F;
    public final /* synthetic */ mp G;
    public final /* synthetic */ c6 H;
    public final /* synthetic */ c6 J;
    public final /* synthetic */ h95.b9 K;
    public final /* synthetic */ g12.j L;
    public final /* synthetic */ p69.j M;
    public final /* synthetic */ g35.j N;
    public final /* synthetic */ p69.g P;

    public h(CodeRemoteBottomSheetDestination.WorkspaceFile workspaceFile, p6 p6Var, String str, b95 b95Var, mp mpVar, c6 c6Var, c6 c6Var2, h95.b9 b9Var, g12.j jVar, p69.j jVar2, g35.j jVar3, p69.g gVar) {
        this.B = workspaceFile;
        this.C = p6Var;
        this.D = str;
        this.F = b95Var;
        this.G = mpVar;
        this.H = c6Var;
        this.J = c6Var2;
        this.K = b9Var;
        this.L = jVar;
        this.M = jVar2;
        this.N = jVar3;
        this.P = gVar;
    }

    @Override // f36.n0
    public final Object B(f29.g gVar) {
        return C(new d62.s(this, gVar, (byte) 3));
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002a  */
    /* JADX WARN: Multi-variable type inference failed */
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
    public final Object C(d62.s sVar) {
        int i;
        Object objBN3 = sVar.CG;
        p51.j.F(objBN3);
        byte b = sVar.CH;
        b95 b95Var = this.F;
        c6 c6Var = this.J;
        c6 c6Var2 = this.H;
        CodeRemoteBottomSheetDestination.WorkspaceFile workspaceFile = this.B;
        Object obj = p59.b.CF;
        if (b == 0) {
            if (workspaceFile.K0) {
                i = ((Boolean) c6Var2.getValue()).booleanValue() ? 1 : 0;
            }
            p6 p6Var = this.C;
            boolean z = false;
            if (i != 0 && p6Var.RP()) {
                z = true;
            }
            c6Var.setValue(Boolean.valueOf(z));
            bl1 bl1Var = b95Var.C;
            sVar.CJ = i;
            sVar.CH = (byte) 1;
            boolean zH = p70.q.H(bl1Var, bl1.JX);
            String str = this.D;
            objBN3 = zH ? p6Var.BN3(str, 200000, false, i, new nf(p6Var, sVar, (byte) 0)) : ((l6) p6Var.WL.C.B).B4(str, null, null, bl1Var, i, sVar);
            if (objBN3 != obj) {
            }
        }
        i = sVar.CJ;
        if (b != 1) {
            return objBN3;
        }
        c6Var.setValue(Boolean.FALSE);
        workspaceFile.K0 = true;
        c6Var2.setValue(Boolean.TRUE);
        bl1 bl1Var2 = b95Var.C;
        p69.j jVar = this.M;
        String str2 = this.D;
        d39.b2 b2Var = new d39.b2(str2, this.K, this.L, jVar, (byte) 14);
        ch chVar = new ch(this.N, this.P, (byte) 0);
        sVar.CJ = i;
        sVar.CH = (byte) 2;
        Object objF = b93.F(str2, (bl7) objBN3, b2Var, this.G, chVar, bl1Var2, sVar);
        return objF == obj ? obj : objF;
    }
}
