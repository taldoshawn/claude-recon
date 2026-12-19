package k67;

import android.content.Context;
import android.os.Build;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityManager$AccessibilityServicesStateChangeListener;

/* JADX INFO: loaded from: classes2.dex */
public final class c4 {
    public static c4 G;
    public final AccessibilityManager B;
    public final h9.cj C;
    public final k46.d D;
    public final b83.b F;

    /* JADX WARN: Type inference failed for: r0v7, types: [k67.c3] */
    public c4(AccessibilityManager accessibilityManager, Context context) {
        this.B = accessibilityManager;
        accessibilityManager.addTouchExplorationStateChangeListener(new k61.g(this, (byte) 1));
        accessibilityManager.addAccessibilityStateChangeListener(new AccessibilityManager.AccessibilityStateChangeListener() { // from class: k67.c2
            @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
            public final void onAccessibilityStateChanged(boolean z) {
                this.CF.C();
            }
        });
        if (Build.VERSION.SDK_INT >= 33) {
            accessibilityManager.addAccessibilityServicesStateChangeListener(context.getMainExecutor(), new AccessibilityManager$AccessibilityServicesStateChangeListener() { // from class: k67.c3
                public final void onAccessibilityServicesStateChanged(AccessibilityManager accessibilityManager2) {
                    this.B.C();
                }
            });
        }
        this.C = h9.j.BH(Boolean.valueOf(bc_.T(accessibilityManager)));
        this.D = new k46.d(this, (byte) 2);
        this.F = new b83.b(this, (byte) 5);
    }

    public final void B() {
        h9.cj cjVar = this.C;
        if (((Boolean) cjVar.getValue()).booleanValue() || !bc_.T(this.B)) {
            return;
        }
        cjVar.setValue(Boolean.TRUE);
    }

    public final void C() {
        this.C.setValue(Boolean.valueOf(bc_.T(this.B)));
    }
}
