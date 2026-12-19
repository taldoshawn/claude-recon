package k67;

import android.view.accessibility.AccessibilityManager;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class f implements AccessibilityManager.AccessibilityStateChangeListener {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;

    public /* synthetic */ f(Object obj, byte b) {
        this.CF = b;
        this.CG = obj;
    }

    @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
    public final void onAccessibilityStateChanged(boolean z) {
        byte b = this.CF;
        Object obj = this.CG;
        switch (b) {
            case 0:
                ((g) obj).C.setValue(Boolean.valueOf(z));
                break;
            default:
                ((p92.z) ((p92.b0) obj)).G(p51.b2.B);
                break;
        }
    }
}
