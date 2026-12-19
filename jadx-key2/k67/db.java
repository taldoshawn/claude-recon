package k67;

import android.view.View;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes6.dex */
public final class db implements View.OnAttachStateChangeListener {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ View CG;

    public /* synthetic */ db(View view, byte b) {
        this.CF = b;
        this.CG = view;
    }

    private final void B(View view) {
    }

    private final void C(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        byte b = this.CF;
        View view2 = this.CG;
        switch (b) {
            case 0:
                view2.removeOnAttachStateChangeListener(this);
                Field field = q8.bc_.B;
                view.requestApplyInsets();
                break;
            default:
                view2.removeOnAttachStateChangeListener(this);
                Field field2 = q8.bc_.B;
                view.requestApplyInsets();
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        byte b = this.CF;
    }
}
