package d71;

import android.os.Build;
import android.view.ActionMode;
import android.view.textclassifier.TextClassifier;

/* JADX INFO: loaded from: classes3.dex */
public final class hd {
    public final fc B;
    public k84.b9 C;
    public ActionMode D;
    public boolean F;

    public hd(fc fcVar) {
        this.B = fcVar;
    }

    public static void B(k84.b9 b9Var, boolean z) {
        b9Var.getSettings().setDisabledActionModeMenuItems(z ? 7 : 0);
        if (Build.VERSION.SDK_INT >= 27) {
            b9Var.setTextClassifier(z ? TextClassifier.NO_OP : null);
        }
    }
}
