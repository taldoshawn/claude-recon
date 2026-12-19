package f4;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: loaded from: classes.dex */
public final class x implements PointerInputEventHandler {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ g5.b7 CG;

    public /* synthetic */ x(g5.b7 b7Var, byte b) {
        this.CF = b;
        this.CG = b7Var;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(l8.b2 b2Var, p58.f fVar) {
        byte b = this.CF;
        p51.b2 b2Var2 = p51.b2.B;
        p59.b bVar = p59.b.CF;
        g5.b7 b7Var = this.CG;
        switch (b) {
            case 0:
                Object objL = b7Var.L(b2Var, fVar);
                return objL == bVar ? objL : b2Var2;
            case 1:
                Object objB9 = b7Var.B9(b2Var, true, fVar);
                return objB9 == bVar ? objB9 : b2Var2;
            default:
                Object objB10 = b7Var.B9(b2Var, false, fVar);
                return objB10 == bVar ? objB10 : b2Var2;
        }
    }
}
