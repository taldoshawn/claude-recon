package com.anthropic.claude.ui.utils.motion;

import android.animation.ValueAnimator;
import h9.cf;
import j6.x;
import m90.jk;
import m90.jm;
import p58.h;
import p58.j;
import p58.k;

/* JADX INFO: loaded from: classes2.dex */
final class AnimatorScale implements x {
    public static final AnimatorScale CF = new AnimatorScale();
    public static final cf CG = new cf(0);
    private static final ValueAnimator.DurationScaleChangeListener listener;

    static {
        b bVar = new b();
        listener = bVar;
        ValueAnimator.registerDurationScaleChangeListener(bVar);
    }

    @Override // p58.k
    public final k B4(j jVar) {
        return jm.B6(this, jVar);
    }

    @Override // p58.k
    public final Object BC(Object obj, p69.j jVar) {
        return jVar.invoke(obj, this);
    }

    @Override // j6.x
    public final float BH() {
        CG.N();
        float durationScale = ValueAnimator.getDurationScale();
        if (durationScale >= 0.0f) {
            return durationScale;
        }
        return 1.0f;
    }

    @Override // p58.k
    public final k BV(k kVar) {
        return jk.C9(this, kVar);
    }

    @Override // p58.k
    public final h F0(j jVar) {
        return jm.V(this, jVar);
    }
}
