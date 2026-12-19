package com.anthropic.claude.app;

import b6.bd;
import c70.m1;
import com.anthropic.claude.chat.navigation.Chat;
import com.anthropic.claude.project.navigation.ProjectDetails;
import com.anthropic.router.model.Destination;
import d37.jp;
import d37.jq;
import d37.js;
import d37.k9;
import d89.ln;
import e32.rs;
import j63.bb;
import j63.bm;
import j63.bn;
import j63.c0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class b5 {
    public final bb B;
    public final jp C;
    public final g20.b D;
    public final g56.b9 F;
    public final c68.b1 G;
    public final jq H;
    public final js J;

    public b5(bb bbVar, jp jpVar, g20.b bVar, g56.b9 b9Var, c68.b1 b1Var, jq jqVar, js jsVar) {
        this.B = bbVar;
        this.C = jpVar;
        this.D = bVar;
        this.F = b9Var;
        this.G = b1Var;
        this.H = jqVar;
        this.J = jsVar;
    }

    public final void B(j63.b9 b9Var, c09.b6 b6Var) {
        bb bbVar = this.B;
        synchronized (bbVar.D) {
            try {
                j4.x xVar = bbVar.G;
                int size = xVar.size();
                for (int i = 0; i < size; i++) {
                    j63.b3 b3VarJ = (j63.b3) xVar.get(i);
                    if (bbVar.Z(b3VarJ, b9Var) && !(b3VarJ.B47() instanceof bm)) {
                        b3VarJ = bb.J(b3VarJ);
                    }
                    xVar.set(i, b3VarJ);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!((Boolean) ((bd) b6Var.CL).invoke()).booleanValue() || b6Var.N()) {
            return;
        }
        ((p69.b) b6Var.CM).invoke();
    }

    public final boolean C() {
        return !((Boolean) this.D.F.getValue()).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0245  */
    /* JADX WARN: Code duplicated, block: B:111:0x025c A[Catch: all -> 0x027b, TryCatch #1 {all -> 0x027b, blocks: (B:108:0x0251, B:111:0x025c, B:113:0x0268, B:116:0x027d), top: B:142:0x0251 }] */
    /* JADX WARN: Code duplicated, block: B:113:0x0268 A[Catch: all -> 0x027b, TryCatch #1 {all -> 0x027b, blocks: (B:108:0x0251, B:111:0x025c, B:113:0x0268, B:116:0x027d), top: B:142:0x0251 }] */
    /* JADX WARN: Code duplicated, block: B:122:0x0287  */
    /* JADX WARN: Code duplicated, block: B:127:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:135:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:142:0x0251 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:42:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:46:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:94:0x0211  */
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
    public final Object D(c09.b6 b6Var, j63.b9 b9Var, c72.b9 b9Var2) {
        j63.b9 b9VarBP;
        j4.b6 b6Var2;
        boolean z;
        c0 c0VarB;
        bb bbVar;
        j4.x xVar;
        int size;
        int i;
        j63.b3 b3VarB38;
        jp jpVar;
        Object objInvoke = b9Var2.CH;
        p59.b bVar = p59.b.CF;
        p51.j.F(objInvoke);
        if (!b9Var2.CJ) {
            this.B.L((g74.b0) b6Var.CG);
            b9VarBP = this.B.BP((g74.b0) b6Var.CG);
            if (b9VarBP.F.isEmpty()) {
                return p51.b2.B;
            }
            bb bbVar2 = this.B;
            int i24 = bbVar2.W;
            j4.x xVar2 = bbVar2.G;
            ArrayList arrayList = new ArrayList(p52.b3.B5(xVar2, 10));
            ListIterator listIterator = xVar2.listIterator();
            while (true) {
                j4.b6 b6Var3 = (j4.b6) listIterator;
                if (!b6Var3.hasNext()) {
                    break;
                }
                arrayList.add(((j63.b3) b6Var3.next()).B42());
            }
            boolean zB6 = bbVar2.B6(arrayList);
            synchronized (bbVar2.D) {
                try {
                    if (i24 == bbVar2.W) {
                        j4.x xVar3 = bbVar2.G;
                        ArrayList arrayList2 = new ArrayList(p52.b3.B5(xVar3, 10));
                        ListIterator listIterator2 = xVar3.listIterator();
                        while (true) {
                            j4.b6 b6Var4 = (j4.b6) listIterator2;
                            if (!b6Var4.hasNext()) {
                                break;
                            }
                            arrayList2.add(((j63.b3) b6Var4.next()).B42());
                        }
                        bbVar2.S(arrayList2, zB6);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (C()) {
                List list = b9VarBP.F;
                if (list == null || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            jpVar = this.C;
                            if (!k9.F(jpVar.F, jpVar.G)) {
                                if (((Boolean) ((bd) b6Var.CL).invoke()).booleanValue()) {
                                    if (C()) {
                                        B(b9VarBP, b6Var);
                                    } else {
                                        B(b9VarBP, b6Var);
                                    }
                                }
                            }
                        } else if (((j63.x) it.next()) instanceof j63.m) {
                        }
                    }
                } else {
                    jpVar = this.C;
                    if (!k9.F(jpVar.F, jpVar.G)) {
                        if (((Boolean) ((bd) b6Var.CL).invoke()).booleanValue()) {
                            if (C()) {
                                B(b9VarBP, b6Var);
                            } else {
                                B(b9VarBP, b6Var);
                            }
                        }
                    }
                }
                this.B.BF(b9VarBP);
            } else if (((Boolean) ((bd) b6Var.CL).invoke()).booleanValue() && !p70.q.H(p52.b2.CF((List) ((p69.b) b6Var.CJ).invoke()), ClaudeAppOverlay.ShareTargetChooser.INSTANCE)) {
                if (C() || b9VarBP.G) {
                    B(b9VarBP, b6Var);
                } else if (!this.F.B3()) {
                    if (!b9VarBP.H && this.B.B9((g74.b0) b6Var.CG) == null && !b6Var.N() && (!((Collection) ((p69.b) b6Var.CJ).invoke()).isEmpty() || !((Boolean) ((p69.b) b6Var.CK).invoke()).booleanValue())) {
                        jp jpVar2 = this.C;
                        g74.b0 b0Var = (g74.b0) b6Var.CG;
                        g74.b1 b1Var = b0Var != null ? new g74.b1(b0Var.B) : null;
                        ln lnVar = jpVar2.K;
                        if (!((Boolean) lnVar.D.CF.getValue()).booleanValue() && !lnVar.F(b1Var) && !(((p69.b) b6Var.CH).invoke() instanceof ProjectDetails) && !((Boolean) this.H.invoke()).booleanValue()) {
                            bb bbVar3 = this.B;
                            j4.x xVar4 = bbVar3.G;
                            if (xVar4.isEmpty()) {
                                z = false;
                                break;
                            }
                            ListIterator listIterator3 = xVar4.listIterator();
                            do {
                                b6Var2 = (j4.b6) listIterator3;
                                if (!b6Var2.hasNext()) {
                                    z = false;
                                    break;
                                }
                                z = true;
                            } while (!bbVar3.Z((j63.b3) b6Var2.next(), b9Var));
                            Destination destination = (Destination) ((p69.b) b6Var.CH).invoke();
                            if (z || !((Collection) ((p69.b) b6Var.CJ).invoke()).isEmpty()) {
                                jp jpVar3 = this.C;
                                c0VarB = null;
                                if (destination instanceof Chat) {
                                    Chat chat = (Chat) destination;
                                    if (com.anthropic.claude.chat.navigation.f.N(chat, new c38.q(jpVar3.C, (byte) 4)) && chat.B.BW != rs.CG && !((Boolean) ((p69.b) b6Var.CK).invoke()).booleanValue()) {
                                        c0VarB = this.C.B(destination);
                                    }
                                }
                            } else {
                                c0VarB = this.C.B(destination);
                            }
                            Set set = b9VarBP.J;
                            if (!(set instanceof Collection) || !set.isEmpty()) {
                                Iterator it2 = set.iterator();
                                while (it2.hasNext()) {
                                    if (!p70.q.H((c0) it2.next(), c0VarB)) {
                                        B(b9VarBP, b6Var);
                                    }
                                }
                                if (c0VarB != null) {
                                    ((p69.b) b6Var.CN).invoke();
                                    bbVar = this.B;
                                    synchronized (bbVar.D) {
                                        try {
                                            xVar = bbVar.G;
                                            size = xVar.size();
                                            for (i = 0; i < size; i++) {
                                                b3VarB38 = (j63.b3) xVar.get(i);
                                                if (bbVar.Z(b3VarB38, b9VarBP)) {
                                                    b3VarB38 = j63.b3.B38(b3VarB38, null, new bn(c0VarB), null, null, 0L, null, null, 509);
                                                }
                                                xVar.set(i, b3VarB38);
                                            }
                                        } catch (Throwable th2) {
                                            throw th2;
                                        }
                                    }
                                } else {
                                    jp jpVar4 = this.C;
                                    if ((destination instanceof Chat) || !jpVar4.C.BW(((Chat) destination).B.C())) {
                                        this.B.B4(b9VarBP, true);
                                    } else {
                                        B(b9VarBP, b6Var);
                                    }
                                }
                            } else if (c0VarB != null) {
                                ((p69.b) b6Var.CN).invoke();
                                bbVar = this.B;
                                synchronized (bbVar.D) {
                                    xVar = bbVar.G;
                                    size = xVar.size();
                                    while (i < size) {
                                        b3VarB38 = (j63.b3) xVar.get(i);
                                        if (bbVar.Z(b3VarB38, b9VarBP)) {
                                            b3VarB38 = j63.b3.B38(b3VarB38, null, new bn(c0VarB), null, null, 0L, null, null, 509);
                                        }
                                        xVar.set(i, b3VarB38);
                                    }
                                }
                            } else {
                                jp jpVar5 = this.C;
                                if (destination instanceof Chat) {
                                    this.B.B4(b9VarBP, true);
                                } else {
                                    this.B.B4(b9VarBP, true);
                                }
                            }
                        }
                    }
                    js jsVar = this.J;
                    b9Var2.CG = b6Var;
                    b9Var2.CK = b9VarBP;
                    b9Var2.CJ = true;
                    objInvoke = jsVar.invoke(b9Var2);
                    if (objInvoke == bVar) {
                        return bVar;
                    }
                } else if (!b6Var.N()) {
                    c68.m.H(this.G, new m1((byte) 13));
                    this.B.B4(b9VarBP, false);
                }
            }
            return p51.b2.B;
        }
        b9VarBP = (j63.b9) b9Var2.CK;
        b6Var = (c09.b6) b9Var2.CG;
        if (((Boolean) objInvoke).booleanValue()) {
            this.B.BF(b9VarBP);
        } else {
            B(b9VarBP, b6Var);
        }
        return p51.b2.B;
    }
}
