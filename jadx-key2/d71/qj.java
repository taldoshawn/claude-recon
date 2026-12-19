package d71;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.RenderNode;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes3.dex */
public final class qj implements View.OnAttachStateChangeListener, ViewTreeObserver.OnPreDrawListener {
    public static final Handler CK = new Handler(Looper.getMainLooper());
    public static final ExecutorService CL = Executors.newSingleThreadExecutor();
    public static final p51.p CM = p51.j.D(new h6((byte) 10));
    public static boolean CN;
    public final k84.b9 CF;
    public Set CG = p52.bc_.CF;
    public final RenderNode CH = b61.q.K();
    public boolean CJ;

    public qj(k84.b9 b9Var) {
        this.CF = b9Var;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0053  */
    /* JADX WARN: Code duplicated, block: B:32:0x0098 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x0099  */
    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        Future future;
        Rect rect = new Rect();
        k84.b9 b9Var = this.CF;
        if (!b9Var.JZ && b9Var.isShown() && b9Var.getGlobalVisibleRect(rect) && rect.width() == b9Var.getRootView().getWidth()) {
            Set set = this.CG;
            if ((set instanceof Collection) && set.isEmpty()) {
                if (CN) {
                    CN = false;
                    k68.b3.CG = CL.submit(new b61.r((byte) 2));
                }
                if (!this.CJ) {
                    Object parent = b9Var.getParent();
                    parent.getClass();
                    View view = (View) parent;
                    this.CJ = true;
                    view.draw(this.CH.beginRecording(view.getWidth(), view.getHeight()));
                    this.CH.endRecording();
                }
                if (k28.b.N()) {
                    return false;
                }
                this.CJ = false;
                CN = true;
                CK.postAtFrontOfQueue(new b61.r((byte) 1));
            } else {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    if (g3.BJ((View) it.next())) {
                    }
                }
                if (CN) {
                    CN = false;
                    k68.b3.CG = CL.submit(new b61.r((byte) 2));
                }
                if (!this.CJ && (future = k68.b3.CG) != null && !future.isDone()) {
                    Object parent2 = b9Var.getParent();
                    parent2.getClass();
                    View view2 = (View) parent2;
                    this.CJ = true;
                    view2.draw(this.CH.beginRecording(view2.getWidth(), view2.getHeight()));
                    this.CH.endRecording();
                }
                if (k28.b.N()) {
                    return false;
                }
                this.CJ = false;
                CN = true;
                CK.postAtFrontOfQueue(new b61.r((byte) 1));
            }
        }
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        Window window;
        k84.b9 b9Var = this.CF;
        View rootView = b9Var.getRootView();
        Context context = b9Var.getContext();
        context.getClass();
        b6.s sVarB7 = k67.fq.B7(context);
        View decorView = null;
        if (sVarB7 != null && (window = sVarB7.getWindow()) != null) {
            decorView = window.getDecorView();
        }
        Set setBD = p52.bs.BD(rootView, decorView);
        this.CG = setBD;
        Iterator it = setBD.iterator();
        while (it.hasNext()) {
            ((View) it.next()).getViewTreeObserver().addOnPreDrawListener(this);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        Iterator it = this.CG.iterator();
        while (it.hasNext()) {
            ((View) it.next()).getViewTreeObserver().removeOnPreDrawListener(this);
        }
        this.CG = p52.bc_.CF;
    }
}
