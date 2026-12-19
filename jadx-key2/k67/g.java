package k67;

import android.view.accessibility.AccessibilityManager;

/* JADX INFO: loaded from: classes6.dex */
public final class g {
    public static g D;
    public final AccessibilityManager B;
    public final h9.cj C;

    public g(AccessibilityManager accessibilityManager) {
        this.B = accessibilityManager;
        h9.cj cjVarBH = h9.j.BH(Boolean.valueOf(accessibilityManager.isEnabled()));
        this.C = cjVarBH;
        accessibilityManager.addAccessibilityStateChangeListener(new f(this, (byte) 0));
        cjVarBH.setValue(Boolean.valueOf(accessibilityManager.isEnabled()));
    }

    public final h9.cj B() {
        return this.C;
    }
}
