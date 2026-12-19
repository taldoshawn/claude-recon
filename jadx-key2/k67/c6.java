package k67;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class c6 implements h9.d6 {
    public e6.b8 CF;
    public final p51.k CG;
    public final e6.b8 CH;
    public final /* synthetic */ c8 CJ;

    public c6(c8 c8Var) {
        e6.b8 b8VarC;
        this.CJ = c8Var;
        ArrayList arrayList = c8Var.H;
        e6.b8 b8VarC2 = arrayList.isEmpty() ? null : c8Var.C();
        this.CF = b8VarC2;
        p51.k kVarS = null;
        if (b8VarC2 != null) {
            if (fq.R(b8VarC2) && !((Boolean) c8Var.C.invoke(b8VarC2)).booleanValue()) {
                b8VarC2 = null;
            }
            if (b8VarC2 != null) {
                kVarS = fq.S(b8VarC2);
            }
        }
        this.CG = kVarS;
        if (this.CF == null) {
            b8VarC = c8Var.C();
        } else {
            p69.j jVar = c8Var.D;
            b8VarC = kVarS == null ? (e6.b8) jVar.invoke(Integer.MAX_VALUE, 0) : (e6.b8) jVar.invoke(kVarS.CF, kVarS.CG);
        }
        this.CH = b8VarC;
        arrayList.add(this);
    }

    @Override // h9.d6
    public final void K() {
        c8 c8Var = this.CJ;
        e6.b8 b8VarC = c8Var.C();
        ArrayList arrayList = c8Var.J;
        e6.b8 b8Var = this.CH;
        arrayList.add(b8Var);
        c8Var.G.setValue(b8Var);
        c7 c7VarB = c8Var.B();
        if ((c7VarB != null ? c7VarB.C : null) != b8Var) {
            c8Var.H(null);
        }
        if (b8Var != b8VarC) {
            c8Var.F.invoke(b8VarC, b8Var);
        }
    }

    @Override // h9.d6
    public final void M() {
        c8 c8Var = this.CJ;
        c8Var.H.remove(this);
        c8Var.J();
    }

    @Override // h9.d6
    public final void Q() {
        c8 c8Var = this.CJ;
        ArrayList arrayList = c8Var.H;
        arrayList.remove(this);
        ArrayList arrayList2 = c8Var.J;
        e6.b8 b8Var = this.CH;
        arrayList2.remove(b8Var);
        e6.b8 b8Var2 = (e6.b8) p52.b2.CF(arrayList2);
        if (b8Var2 == null) {
            b8Var2 = b8Var;
        }
        c8Var.G.setValue(b8Var2);
        c7 c7VarB = c8Var.B();
        if ((c7VarB != null ? c7VarB.C : null) != c8Var.C()) {
            c8Var.H(null);
        }
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (((c6) obj).CF == b8Var) {
                arrayList3.add(obj);
            }
        }
        int size2 = arrayList3.size();
        int i24 = 0;
        while (i24 < size2) {
            Object obj2 = arrayList3.get(i24);
            i24++;
            c6 c6Var = (c6) obj2;
            c6Var.CF = null;
            e6.b8 b8Var3 = c6Var.CH;
            p51.k kVar = c6Var.CG;
            if (kVar != null) {
                p51.k kVarS = fq.S(b8Var);
                c48.d dVar = b8Var.G;
                if (!kVarS.equals(kVar) && b8Var3.Z().C() == 0) {
                    b8Var3.B(((h9.cf) dVar.C).N(), ((h9.cf) dVar.D).N());
                }
            }
        }
        if (c8Var.C() != b8Var) {
            c8Var.F.invoke(b8Var, c8Var.C());
        } else {
            c8Var.J();
        }
    }
}
