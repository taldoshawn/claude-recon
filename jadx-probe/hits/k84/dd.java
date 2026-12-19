package k84;

import android.content.Context;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.webkit.WebSettings;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public class dd extends bn {
    public static final Set L7 = p52.t.D9(new Integer[]{19, 20, 92, 93, 62, 122, 123});
    public Long L5;
    public k73.gb L6;

    public dd(Context context, h6 h6Var, p69.g gVar) {
        super(context, h6Var, gVar);
        WebSettings settings = getSettings();
        settings.getClass();
        settings.setBuiltInZoomControls(true);
        settings.setDisplayZoomControls(false);
    }

    public final fs T() {
        return new fs(computeVerticalScrollOffset(), computeVerticalScrollRange(), computeVerticalScrollExtent(), getContentHeight());
    }

    @Override // k84.cg, android.webkit.WebView
    public final void destroy() {
        try {
            k73.gb gbVar = this.L6;
            if (gbVar != null) {
                gbVar.invoke();
            }
            this.L6 = null;
        } finally {
            super.destroy();
        }
    }

    @Override // k84.cg, android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 8) {
            this.L5 = Long.valueOf(motionEvent.getEventTime());
        }
        return super.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // k84.bn, k84.cg, android.webkit.WebView, android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0) {
            if (L7.contains(Integer.valueOf(keyEvent.getKeyCode())) && (keyEvent.hasNoModifiers() || keyEvent.hasModifiers(1))) {
                this.L5 = Long.valueOf(keyEvent.getEventTime());
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // k84.cg, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        Long lValueOf = null;
        if (actionMasked != 1 && actionMasked != 3) {
            lValueOf = Long.valueOf(motionEvent.getEventTime());
        }
        this.L5 = lValueOf;
        return super.dispatchTouchEvent(motionEvent);
    }
}
