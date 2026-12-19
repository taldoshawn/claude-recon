package d71;

import android.view.View;

/* JADX INFO: loaded from: classes6.dex */
public final class kk implements View.OnAttachStateChangeListener {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;

    public /* synthetic */ kk(Object obj, byte b) {
        this.CF = b;
        this.CG = obj;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        Object value;
        byte b = this.CF;
        Object obj = this.CG;
        switch (b) {
            case 0:
                p93.d1 d1Var = ((d70.c1) obj).L;
                do {
                    value = d1Var.getValue();
                } while (!d37.b5.B4((Number) value, 1, d1Var, value));
                break;
            case 1:
                k84.bd bdVar = (k84.bd) obj;
                bdVar.M++;
                if (bdVar.X == null) {
                    view.getViewTreeObserver().addOnGlobalFocusChangeListener(bdVar.B1);
                    if (bdVar.H) {
                        bdVar.H = false;
                        view.post(new k67.fr(bdVar, view, (byte) 2));
                    }
                }
                break;
            default:
                p69.g gVar = ((k86.bc_) obj).LS;
                if (gVar != null) {
                    gVar.invoke(Boolean.TRUE);
                }
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        Object value;
        byte b = this.CF;
        Object obj = this.CG;
        switch (b) {
            case 0:
                p93.d1 d1Var = ((d70.c1) obj).L;
                do {
                    value = d1Var.getValue();
                } while (!d1Var.P(value, Integer.valueOf(((Number) value).intValue() - 1)));
                break;
            case 1:
                k84.bd bdVar = (k84.bd) obj;
                view.getViewTreeObserver().removeOnGlobalFocusChangeListener(bdVar.B1);
                bdVar.H(false);
                if (!bdVar.G && !bdVar.B && view.hasFocus()) {
                    bdVar.G(true);
                    break;
                }
                break;
            default:
                p69.g gVar = ((k86.bc_) obj).LS;
                if (gVar != null) {
                    gVar.invoke(Boolean.FALSE);
                }
                break;
        }
    }
}
