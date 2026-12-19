package k67;

import android.view.View;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes6.dex */
public final class dc {
    public static final WeakHashMap H = new WeakHashMap();
    public d9 B;
    public View C;
    public boolean D;
    public boolean F;
    public q8.cd G;

    public final void B(View view) {
        dc dcVar;
        F();
        WeakHashMap weakHashMap = H;
        WeakReference weakReference = (WeakReference) weakHashMap.get(view);
        if (weakReference != null && (dcVar = (dc) weakReference.get()) != null) {
            dcVar.F();
        }
        this.C = view;
        weakHashMap.put(view, new WeakReference(this));
        if (this.B.H()) {
            D();
        }
    }

    public final boolean C(View view) {
        WeakReference weakReference = (WeakReference) H.get(view);
        return (weakReference != null ? (dc) weakReference.get() : null) == this;
    }

    public final void D() {
        View view = this.C;
        if (view != null) {
            if (!C(view) || this.D) {
                view = null;
            }
            if (view != null) {
                this.D = true;
                h29.c8 c8Var = new h29.c8((Object) this, (byte) 13);
                Field field = q8.bc_.B;
                q8.b2.C(view, c8Var);
                if (view.isAttachedToWindow()) {
                    view.requestApplyInsets();
                } else {
                    view.addOnAttachStateChangeListener(new db(view, (byte) 0));
                }
            }
        }
    }

    public final void F() {
        View view = this.C;
        if (view != null) {
            this.C = null;
            this.G = null;
            boolean z = this.F;
            this.F = false;
            boolean z8 = this.D;
            this.D = false;
            if (C(view)) {
                H.remove(view);
                if (z8) {
                    Field field = q8.bc_.B;
                    q8.b2.C(view, null);
                    if (z) {
                        if (view.isAttachedToWindow()) {
                            view.requestApplyInsets();
                        } else {
                            view.addOnAttachStateChangeListener(new db(view, (byte) 1));
                        }
                    }
                }
            }
        }
    }
}
