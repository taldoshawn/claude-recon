package d71;

import android.view.View;

/* JADX INFO: loaded from: classes5.dex */
public final class kr implements h9.b5 {
    public final /* synthetic */ byte B;
    public final /* synthetic */ View C;
    public final /* synthetic */ int D;

    public /* synthetic */ kr(View view, int i, byte b) {
        this.B = b;
        this.C = view;
        this.D = i;
    }

    @Override // h9.b5
    public final void B() {
        byte b = this.B;
        int i = this.D;
        View view = this.C;
        switch (b) {
            case 0:
                view.setVisibility(i);
                break;
            case 1:
                view.setImportantForAutofill(i);
                break;
            default:
                view.setImportantForAccessibility(i);
                break;
        }
    }
}
