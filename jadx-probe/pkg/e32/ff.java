package e32;

import android.view.KeyEvent;

/* JADX INFO: loaded from: classes.dex */
public final class ff implements p69.g {
    public final /* synthetic */ boolean CF;
    public final /* synthetic */ k53.f CG;
    public final /* synthetic */ k0 CH;
    public final /* synthetic */ p69.b CJ;
    public final /* synthetic */ p69.b CK;
    public final /* synthetic */ h9.c6 CL;
    public final /* synthetic */ p69.b CM;
    public final /* synthetic */ p69.b CN;

    public ff(boolean z, k53.f fVar, k0 k0Var, p69.b bVar, p69.b bVar2, h9.c6 c6Var, p69.b bVar3, p69.b bVar4) {
        this.CF = z;
        this.CG = fVar;
        this.CH = k0Var;
        this.CJ = bVar;
        this.CK = bVar2;
        this.CL = c6Var;
        this.CM = bVar3;
        this.CN = bVar4;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        boolean z;
        KeyEvent keyEventC = ((l6.d) obj).C();
        boolean z8 = false;
        if (this.CF && !((Boolean) this.CL.getValue()).booleanValue()) {
            z8 = true;
        }
        k0 k0Var = this.CH;
        r4 r4Var = (r4) k0Var.RG.getValue();
        fd fdVar = new fd((Object) k0Var, false, false, (byte) 0);
        k53.f fVar = this.CG;
        if (k7.B3(z8, fVar, r4Var, fdVar).isEmpty()) {
            z = false;
            if (!k0Var.XM()) {
                if (!((Boolean) this.CK.invoke()).booleanValue()) {
                    if (k56.q.B1(keyEventC) && !k0Var.XR() && (((k0Var.Z3() && !k0Var.S5().V()) || k0Var.Z4()) && k0Var.S5().Z() && ((Boolean) this.CM.invoke()).booleanValue())) {
                        if (!k0Var.ZB()) {
                            this.CN.invoke();
                        }
                    }
                }
            }
            return Boolean.valueOf(z);
        }
        fVar.B();
        if (k56.q.B1(keyEventC)) {
            this.CJ.invoke();
        }
        z = true;
        return Boolean.valueOf(z);
    }
}
