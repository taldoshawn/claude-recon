package com.anthropic.claude.ui.composeactivity;

import android.app.ActivityManager;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.DragAndDropPermissions;
import android.view.DragEvent;
import android.view.KeyEvent;
import android.view.KeyboardShortcutGroup;
import android.view.Menu;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewOverlay;
import android.view.ViewStub;
import android.view.Window;
import b6.p;
import b6.s;
import c08.b7;
import c09.b6;
import d37.k2;
import d54.ss;
import f04.dp;
import f16.lh;
import g59.b1;
import g59.z;
import g72.l;
import g92.bl;
import i36.ds;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import k46.d;
import k46.f;
import k46.g;
import k46.k;
import k51.kx;
import k56.dh;
import k56.gw;
import k56.h5;
import k56.h7;
import k56.h8;
import k56.lx;
import k56.nk;
import k56.nm;
import k56.np;
import k56.nq;
import k56.pg;
import k56.pt;
import k56.q;
import k56.q0;
import p52.v;
import p70.b2;
import p70.b8;
import p79.b5;
import p80.h;
import p80.j;
import p80.t;
import q8.bc_;
import q8.bq;
import z9.b4;
import z9.c7;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b extends s {
    public final c7 CF;
    public k CK;
    public bl CL;
    public ActivityManager.TaskDescription CN;
    public Integer CP;
    public final k46.c JX;
    public final k46.c JZ;
    public final k46.c K0;
    public boolean K1;
    public boolean K2;
    public final d K3;
    public b4 CG = this;
    public final b6 CH = new b6((byte) 19);
    public final kx CJ = new kx();
    public boolean CM = true;
    public final p K4 = new p(this, 23);

    /* JADX WARN: Type inference failed for: r0v5, types: [k46.c] */
    /* JADX WARN: Type inference failed for: r0v6, types: [k46.c] */
    /* JADX WARN: Type inference failed for: r0v7, types: [k46.c] */
    public b() {
        final byte b = 0;
        final byte b44 = 1;
        this.CF = new c7(b8.B(g.class), new f(this, b), new k41.b((byte) 17), new f(this, b44));
        this.JX = new p69.g(this) { // from class: k46.c
            public final /* synthetic */ com.anthropic.claude.ui.composeactivity.b CG;

            {
                this.CG = this;
            }

            @Override // p69.g
            public final Object invoke(Object obj) {
                boolean zV;
                byte b56 = b;
                com.anthropic.claude.ui.composeactivity.b bVar = this.CG;
                MotionEvent motionEvent = (MotionEvent) obj;
                switch (b56) {
                    case 0:
                        zV = com.anthropic.claude.ui.composeactivity.b.V(bVar, motionEvent);
                        break;
                    case 1:
                        zV = com.anthropic.claude.ui.composeactivity.b.M(bVar, motionEvent);
                        break;
                    default:
                        zV = h8.N((h5) bVar.CH.CJ, motionEvent, bVar.JX, bVar.JZ);
                        break;
                }
                return Boolean.valueOf(zV);
            }
        };
        this.JZ = new p69.g(this) { // from class: k46.c
            public final /* synthetic */ com.anthropic.claude.ui.composeactivity.b CG;

            {
                this.CG = this;
            }

            @Override // p69.g
            public final Object invoke(Object obj) {
                boolean zV;
                byte b56 = b44;
                com.anthropic.claude.ui.composeactivity.b bVar = this.CG;
                MotionEvent motionEvent = (MotionEvent) obj;
                switch (b56) {
                    case 0:
                        zV = com.anthropic.claude.ui.composeactivity.b.V(bVar, motionEvent);
                        break;
                    case 1:
                        zV = com.anthropic.claude.ui.composeactivity.b.M(bVar, motionEvent);
                        break;
                    default:
                        zV = h8.N((h5) bVar.CH.CJ, motionEvent, bVar.JX, bVar.JZ);
                        break;
                }
                return Boolean.valueOf(zV);
            }
        };
        final byte b56 = 2;
        this.K0 = new p69.g(this) { // from class: k46.c
            public final /* synthetic */ com.anthropic.claude.ui.composeactivity.b CG;

            {
                this.CG = this;
            }

            @Override // p69.g
            public final Object invoke(Object obj) {
                boolean zV;
                byte b510 = b56;
                com.anthropic.claude.ui.composeactivity.b bVar = this.CG;
                MotionEvent motionEvent = (MotionEvent) obj;
                switch (b510) {
                    case 0:
                        zV = com.anthropic.claude.ui.composeactivity.b.V(bVar, motionEvent);
                        break;
                    case 1:
                        zV = com.anthropic.claude.ui.composeactivity.b.M(bVar, motionEvent);
                        break;
                    default:
                        zV = h8.N((h5) bVar.CH.CJ, motionEvent, bVar.JX, bVar.JZ);
                        break;
                }
                return Boolean.valueOf(zV);
            }
        };
        this.K3 = new d(this, b);
    }

    public static final boolean M(b bVar, MotionEvent motionEvent) {
        return super.dispatchGenericMotionEvent(motionEvent);
    }

    public static final void N(b bVar, int i, int i24, Intent intent) {
        super.onActivityResult(i, i24, intent);
    }

    public static final void Q(b2 b2Var, b bVar) {
        if (!b2Var.CF && !bVar.isDestroyed()) {
            try {
                super.reportFullyDrawn();
            } catch (SecurityException e) {
                List listT = v.T(Build.MANUFACTURER, Build.BRAND);
                boolean z = false;
                if (!listT.isEmpty()) {
                    Iterator it = listT.iterator();
                    while (it.hasNext()) {
                        if (b5.BX((String) it.next(), "samsung")) {
                            z = true;
                            break;
                        }
                    }
                }
                if (Build.VERSION.SDK_INT > 28 || !z) {
                    b1.M(b1.B, e, "Failed to call reportFullyDrawn", z.CG, null, null, 56);
                }
            }
        }
        b2Var.CF = true;
    }

    public static final void T(b bVar, Intent intent, int i, Bundle bundle) {
        super.startActivityForResult(intent, i, bundle);
    }

    public static final boolean V(b bVar, MotionEvent motionEvent) {
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void H() {
        if (this.K2) {
            View decorView = getWindow().getDecorView();
            p pVar = this.K4;
            decorView.removeCallbacks(pVar);
            getWindow().getDecorView().postDelayed(pVar, 1000L);
        }
    }

    public void K() {
    }

    public final boolean L() {
        bl blVar = this.CL;
        return blVar != null && blVar.C();
    }

    public void P(boolean z) {
    }

    public final Bundle R(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        int i = bundle.getInt("com.anthropic.claude.ui.composeactivity.VERSION_CODE", -1);
        K();
        if (i == 26121151) {
            return bundle;
        }
        return null;
    }

    public void S() {
        b6.z.C(this, null, null, 3);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        b6 b6Var = this.CH;
        h5 h5Var = (h5) b6Var.CJ;
        h5 h5Var2 = (h5) b6Var.CJ;
        h8.X(h5Var, motionEvent);
        if (motionEvent.isFromSource(2) && !L()) {
            nq nqVar = (nq) b6Var.CM;
            float x = motionEvent.getX();
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(motionEvent.getY())) & 4294967295L) | (Float.floatToRawIntBits(x) << 32);
            np npVarB = nqVar.B();
            if (npVarB != null && ((Boolean) npVarB.B.invoke(new k2.d(jFloatToRawIntBits))).booleanValue()) {
                MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                motionEventObtain.setAction(10);
                super.dispatchGenericMotionEvent(motionEventObtain);
                motionEventObtain.recycle();
                return true;
            }
        }
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        if (nk.J(h5Var2, motionEvent, decorView)) {
            return true;
        }
        return h8.M(h5Var2, motionEvent, this.JZ, getWindow().peekDecorView());
    }

    @Override // p4.f, android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean zL = L();
        b6 b6Var = this.CH;
        if (!zL) {
            g12.s sVar = ((h5) b6Var.CJ).G;
            View decorView = getWindow().getDecorView();
            decorView.getClass();
            if (h8.S(sVar, keyEvent, decorView)) {
                return true;
            }
        }
        if (zL) {
            h8.B1((h5) b6Var.CJ, keyEvent);
        } else {
            h8.B0((h5) b6Var.CJ, keyEvent);
        }
        if ((!zL && q0.F((pt) b6Var.CH, keyEvent, getCurrentFocus())) || super.dispatchKeyEvent(keyEvent)) {
            return true;
        }
        if (zL) {
            return false;
        }
        Window window = getWindow();
        window.getClass();
        return k51.b4.BL(window, keyEvent, this.CJ.CG, (h5) b6Var.CJ);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0035  */
    /* JADX WARN: Code duplicated, block: B:67:0x0107  */
    /* JADX WARN: Code duplicated, block: B:70:0x0119  */
    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        View decorView;
        t tVar;
        b6 b6Var = this.CH;
        h5 h5Var = (h5) b6Var.CJ;
        nq nqVar = (nq) b6Var.CM;
        Window window = getWindow();
        window.getClass();
        h8.B3(h5Var, motionEvent, window);
        h5 h5Var2 = (h5) b6Var.CJ;
        Window window2 = getWindow();
        window2.getClass();
        h8.B2(h5Var2, motionEvent, window2);
        int actionMasked = motionEvent.getActionMasked();
        boolean z8 = actionMasked == 0;
        boolean z10 = actionMasked == 3;
        if (actionMasked != 1) {
            z = z10;
        }
        if (z8) {
            View decorView2 = getWindow().getDecorView();
            decorView2.getClass();
            this.K1 = h8.BX(this, motionEvent, decorView2);
        }
        if (!this.K1) {
            if (L()) {
                decorView = getWindow().getDecorView();
                decorView.getClass();
                if (!nk.J(h5Var2, motionEvent, decorView)) {
                    return h8.M(h5Var2, motionEvent, this.K0, getWindow().peekDecorView());
                }
            } else {
                if (z8) {
                    t tVar2 = nqVar.C;
                    boolean z11 = false;
                    if (tVar2 != null && tVar2.F()) {
                        z11 = true;
                    }
                    nqVar.D = z11;
                    boolean z12 = false;
                    if (z11 && (tVar = nqVar.F) != null && tVar.F()) {
                        z12 = true;
                    }
                    nqVar.G = z12;
                }
                boolean z13 = nqVar.D;
                if (nqVar.G && (z8 || z)) {
                    h hVar = j.CG;
                    p80.z zVar = nqVar.B;
                    t tVar3 = nqVar.C;
                    long jB9 = tVar3 != null ? j.B9(tVar3.B()) : 0L;
                    if (j.J(0L, jB9) > 0) {
                        nqVar.C = zVar.B().D7(0L);
                    }
                    if (j.J(jB9, 0L) <= 0 && !nqVar.D) {
                        nqVar.F = null;
                    }
                    if (j.J(0L, 0L) > 0) {
                        nqVar.F = zVar.B().D7(0L);
                    }
                }
                if (z) {
                    nqVar.D = false;
                }
                if (!z13) {
                    long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(motionEvent.getY())) & 4294967295L) | (((long) Float.floatToRawIntBits(motionEvent.getX())) << 32);
                    if (z8) {
                        np npVarB = nqVar.B();
                        if (npVarB == null || !((Boolean) npVarB.B.invoke(new k2.d(jFloatToRawIntBits))).booleanValue()) {
                            npVarB = null;
                        }
                        nqVar.J = npVarB;
                    }
                    if (nqVar.J == null) {
                        decorView = getWindow().getDecorView();
                        decorView.getClass();
                        if (!nk.J(h5Var2, motionEvent, decorView)) {
                            return h8.M(h5Var2, motionEvent, this.K0, getWindow().peekDecorView());
                        }
                    } else if (z) {
                        nqVar.J = null;
                        return true;
                    }
                }
            }
        }
        return true;
    }

    public final void keepKeyboardPlaceOnReturn$Claude_ui_compose_activity(View view) {
        if (Build.VERSION.SDK_INT < 34 || this.CK != null) {
            return;
        }
        k kVar = new k(this, view, (gw) this.CH.CN);
        Field field = bc_.B;
        q8.b2.C(view, kVar);
        bq.B(view, kVar);
        getLifecycle().B(kVar);
        this.CK = kVar;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onActionModeFinished(ActionMode actionMode) {
        super.onActionModeFinished(actionMode);
        bl blVar = this.CL;
        if (blVar == null || actionMode != blVar.CG) {
            return;
        }
        blVar.CG = null;
    }

    @Override // b6.s, android.app.Activity
    public final void onActivityResult(int i, int i24, Intent intent) {
        l.F(new lh((Object) this, i, i24, (Object) intent, (byte) 3));
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        getWindow().getDecorView().getViewTreeObserver().addOnTouchModeChangeListener(this.CJ);
    }

    @Override // b6.s, p4.f, android.app.Activity
    public void onCreate(Bundle bundle) {
        Bundle bundle2;
        Bundle bundleR = R(bundle);
        if (bundleR == null) {
            bundleR = null;
        } else {
            g gVar = (g) this.CF.getValue();
            Bundle bundle3 = gVar.C;
            if (bundle3 != null) {
                gVar.C = null;
                Bundle bundle4 = new Bundle(bundleR);
                bundle4.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle3);
                bundleR = bundle4;
            }
        }
        if (Build.VERSION.SDK_INT <= 29 && bundleR != null && (bundle2 = bundleR.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key")) != null) {
            Iterator<String> it = bundle2.keySet().iterator();
            while (it.hasNext()) {
                Bundle bundle5 = bundle2.getBundle(it.next());
                if (bundle5 != null) {
                    bundle5.setClassLoader(getClassLoader());
                }
            }
        }
        super.onCreate(bundleR);
        addOnMultiWindowModeChangedListener(new ds(this, (byte) 1));
        S();
        this.CM = false;
        ActivityManager.TaskDescription taskDescription = this.CN;
        if (taskDescription != null) {
            setTaskDescription(taskDescription);
        }
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return str.equals("ViewStub") ? new ViewStub(context, attributeSet) : super.onCreateView(str, context, attributeSet);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        getWindow().getDecorView().getViewTreeObserver().removeOnTouchModeChangeListener(this.CJ);
        super.onDetachedFromWindow();
    }

    @Override // android.app.Activity
    public final void onEnterAnimationComplete() {
        super.onEnterAnimationComplete();
        ((pg) this.CH.CL).B.setValue(Boolean.FALSE);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        return (!L() && q.BK((dh) this.CH.CG, keyEvent)) || super.onKeyDown(i, keyEvent);
    }

    @Override // android.app.Activity
    public final boolean onKeyShortcut(int i, KeyEvent keyEvent) {
        b6 b6Var = this.CH;
        h5 h5Var = (h5) b6Var.CJ;
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        if (nk.D(h5Var, keyEvent, decorView)) {
            return true;
        }
        return (!L() && q0.G((pt) b6Var.CH, keyEvent)) || super.onKeyShortcut(i, keyEvent);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        return (!L() && q.BK((dh) this.CH.CG, keyEvent)) || super.onKeyUp(i, keyEvent);
    }

    @Override // android.app.Activity
    public void onPause() {
        b6 b6Var = this.CH;
        h5 h5Var = (h5) b6Var.CJ;
        Set set = h7.B;
        h5Var.C = null;
        h5Var.H = null;
        h5Var.L = null;
        h5Var.N = null;
        lx lxVar = h5Var.F;
        lxVar.B = null;
        lxVar.C = null;
        if (this.K2) {
            this.K2 = false;
            ((nm) b6Var.CK).B.setValue(Boolean.FALSE);
            P(false);
        }
        super.onPause();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onProvideKeyboardShortcuts(List list, Menu menu, int i) {
        super.onProvideKeyboardShortcuts(list, menu, i);
        if (L()) {
            return;
        }
        pt ptVar = (pt) this.CH.CH;
        CharSequence charSequenceLoadLabel = getApplicationInfo().loadLabel(getPackageManager());
        charSequenceLoadLabel.getClass();
        KeyboardShortcutGroup keyboardShortcutGroupD = q0.D(ptVar, charSequenceLoadLabel);
        if (keyboardShortcutGroupD != null) {
            list.add(keyboardShortcutGroupD);
        }
    }

    @Override // b6.s, android.app.Activity
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        p69.b bVar = k46.q.B;
        if (Thread.currentThread() instanceof k46.l) {
            throw new AnotherPromptIsOpen();
        }
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public final void onRestoreInstanceState(Bundle bundle) {
        Bundle bundleR = R(bundle);
        if (bundleR != null) {
            super.onRestoreInstanceState(bundleR);
        }
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        this.K2 = Build.VERSION.SDK_INT >= 37;
        H();
    }

    @Override // b6.s, p4.f, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        K();
        bundle.putInt("com.anthropic.claude.ui.composeactivity.VERSION_CODE", 26121151);
        c7 c7Var = this.CF;
        ((g) c7Var.getValue()).C = null;
        if (isChangingConfigurations()) {
            return;
        }
        j77.z.B1(bundle, (g) c7Var.getValue(), getClass().getSimpleName());
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        ((pg) this.CH.CL).B.setValue(Boolean.TRUE);
    }

    @Override // android.app.Activity
    public final void onTopResumedActivityChanged(boolean z) {
        super.onTopResumedActivityChanged(z);
        if (z && this.K2) {
            b1 b1Var = b1.B;
            b1.B("android", "in_front_from");
        }
        this.K2 = false;
        ((nm) this.CH.CK).B.setValue(Boolean.valueOf(z));
        P(z);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        k kVar;
        super.onWindowFocusChanged(z);
        if (z && Build.VERSION.SDK_INT >= 34 && (kVar = this.CK) != null) {
            if (!kVar.JX) {
                kVar.J(k.K4);
            }
            kVar.JZ = false;
            if (kVar.K0) {
                kVar.CJ.postDelayed(kVar.K1, j.P(k.K6));
            }
        }
        H();
    }

    @Override // b6.s, android.app.Activity
    public final void reportFullyDrawn() {
        ViewOverlay overlay = getWindow().getDecorView().getOverlay();
        b2 b2Var = new b2();
        k46.h hVar = new k46.h(new f04.bc_(b2Var, this));
        overlay.add(hVar);
        new Handler(Looper.getMainLooper()).post(new b7((Object) overlay, (Object) hVar, (Object) b2Var, (Object) this, (byte) 2));
    }

    @Override // android.app.Activity
    public final DragAndDropPermissions requestDragAndDropPermissions(DragEvent dragEvent) {
        DragAndDropPermissions dragAndDropPermissionsRequestDragAndDropPermissions;
        bl blVarBR;
        try {
            ClipData clipData = dragEvent.getClipData();
            if (clipData != null && (blVarBR = i3.b.BR(this)) != null) {
                if (blVarBR.CN) {
                    blVarBR = null;
                }
                if (blVarBR != null) {
                    blVarBR.D(clipData);
                }
            }
            bl blVarBR2 = i3.b.BR(this);
            if ((blVarBR2 != null && blVarBR2.CM) || (dragAndDropPermissionsRequestDragAndDropPermissions = super.requestDragAndDropPermissions(dragEvent)) == null) {
                return null;
            }
            bl blVarBR3 = i3.b.BR(this);
            if (blVarBR3 != null) {
                blVarBR3.CP = true;
            }
            return dragAndDropPermissionsRequestDragAndDropPermissions;
        } catch (RuntimeException e) {
            dp.C8(v.S("drop_grant_refused"), z.CG, ss.N("Android refused read permission for a content URI dropped from another app (", i3.b.B4(e), "); the drop is still delivered, without that permission"), e, false, null, null, 232);
            return null;
        }
    }

    @Override // android.app.Activity
    public final void setTaskDescription(ActivityManager.TaskDescription taskDescription) {
        if (this.CM) {
            this.CN = taskDescription;
        } else {
            super.setTaskDescription(taskDescription);
        }
    }

    @Override // b6.s, android.app.Activity
    public void startActivityForResult(Intent intent, int i, Bundle bundle) {
        if (p70.q.H(intent.getAction(), "android.intent.action.CREATE_DOCUMENT")) {
            this.CP = Integer.valueOf(i);
        }
        if (i < 0) {
            super.startActivityForResult(intent, i, bundle);
        } else {
            k46.q.B(this, new k2((Object) this, (Object) intent, i, (Object) bundle, (byte) 24), new k36.c((byte) 11));
        }
    }
}
