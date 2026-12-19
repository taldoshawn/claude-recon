package d71;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: loaded from: classes3.dex */
public final class r2 implements PointerInputEventHandler {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ r5 CG;

    public /* synthetic */ r2(r5 r5Var, byte b) {
        this.CF = b;
        this.CG = r5Var;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(l8.b2 b2Var, p58.f fVar) {
        byte b = this.CF;
        p51.b2 b2Var2 = p51.b2.B;
        p59.b bVar = p59.b.CF;
        r5 r5Var = this.CG;
        switch (b) {
            case 0:
                Object objJ = r5.J(b2Var, new qz(r5Var, (byte) 3), new lc(r5Var, (byte) 3), fVar);
                return objJ == bVar ? objJ : b2Var2;
            case 1:
                Object objJ2 = r5.J(b2Var, new qs((byte) 11), new lc(r5Var, (byte) 4), fVar);
                return objJ2 == bVar ? objJ2 : b2Var2;
            default:
                qz qzVar = new qz(r5Var, (byte) 4);
                lc lcVar = new lc(r5Var, (byte) 5);
                r5Var.getClass();
                Object objJ3 = r5.J(b2Var, qzVar, lcVar, fVar);
                return objJ3 == bVar ? objJ3 : b2Var2;
        }
    }
}
