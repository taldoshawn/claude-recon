package k67;

/* JADX INFO: loaded from: classes6.dex */
public final class fv {
    public final j25.dg B;
    public final k59.gj C;
    public final k59.gj D;
    public final k59.gj F;
    public final h9.cj G = h9.j.BH(ft.CF);
    public final h9.cj H;

    public fv(j25.dg dgVar, boolean z, k59.gj gjVar, k59.gj gjVar2, k59.gj gjVar3) {
        this.B = dgVar;
        this.C = gjVar;
        this.D = gjVar2;
        this.F = gjVar3;
        this.H = h9.j.BH(Boolean.valueOf(z));
    }

    public final boolean B() {
        return ((ft) this.G.getValue()) != ft.CF && D();
    }

    public final boolean C() {
        if (B()) {
            return true;
        }
        return ((Boolean) this.D.invoke()).booleanValue() && !((Boolean) this.B.invoke()).booleanValue();
    }

    public final boolean D() {
        return (((Boolean) this.B.invoke()).booleanValue() || ((Boolean) this.F.invoke()).booleanValue()) ? false : true;
    }

    public final boolean F() {
        return (((Boolean) this.H.getValue()).booleanValue() || ((ft) this.G.getValue()) == ft.CG) && D();
    }

    public final void G() {
        this.H.setValue(Boolean.FALSE);
        h9.cj cjVar = this.G;
        if (((ft) cjVar.getValue()) == ft.CG) {
            cjVar.setValue(((Boolean) this.C.invoke()).booleanValue() ? ft.CH : ft.CF);
        }
    }

    public final x H() {
        if (!D()) {
            return v.CH;
        }
        this.H.setValue(Boolean.FALSE);
        h9.cj cjVar = this.G;
        ft ftVar = (ft) cjVar.getValue();
        ft ftVar2 = ft.CF;
        ft ftVar3 = ftVar2;
        if (ftVar == ftVar2) {
            ftVar3 = ft.CG;
        }
        cjVar.setValue(ftVar3);
        return new w(((ft) cjVar.getValue()) == ftVar2);
    }
}
