package e32;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: loaded from: classes.dex */
public final class f7 implements PointerInputEventHandler {
    public final /* synthetic */ k0 CF;
    public final /* synthetic */ e42.h CG;
    public final /* synthetic */ p69.b CH;
    public final /* synthetic */ k1.b2 CJ;
    public final /* synthetic */ m4.dh CK;
    public final /* synthetic */ p69.b CL;
    public final /* synthetic */ p69.b CM;
    public final /* synthetic */ h9.c6 CN;
    public final /* synthetic */ h9.c6 CP;

    public f7(k0 k0Var, e42.h hVar, p69.b bVar, k1.b2 b2Var, m4.dh dhVar, p69.b bVar2, p69.b bVar3, h9.c6 c6Var, h9.c6 c6Var2) {
        this.CF = k0Var;
        this.CG = hVar;
        this.CH = bVar;
        this.CJ = b2Var;
        this.CK = dhVar;
        this.CL = bVar2;
        this.CM = bVar3;
        this.CN = c6Var;
        this.CP = c6Var2;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(l8.b2 b2Var, p58.f fVar) {
        Object objG = e0.g6.G(b2Var, null, null, null, new d55.gb((Object) this.CF, (Object) this.CG, this.CH, (Object) this.CJ, (Object) this.CK, (Object) this.CL, this.CM, (Object) this.CN, (Object) this.CP, (byte) 2), fVar, 7);
        return objG == p59.b.CF ? objG : p51.b2.B;
    }
}
