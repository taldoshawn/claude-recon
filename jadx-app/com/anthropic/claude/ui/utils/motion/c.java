package com.anthropic.claude.ui.utils.motion;

import android.os.Build;
import android.view.View;
import h47.d;
import h9.bf;
import h9.l;
import h9.m;
import j6.x;
import k67.dk;
import z9.v;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c {
    public static final boolean B(m mVar) {
        bf bfVar = (bf) mVar;
        bfVar.CD(362701132);
        if (Build.VERSION.SDK_INT >= 33) {
            boolean z = AnimatorScale.CF.BH() == 0.0f;
            bfVar.Z(false);
            return z;
        }
        v vVar = v.ON_RESUME;
        Object objBV = bfVar.BV();
        if (objBV == l.B) {
            objBV = new dk((byte) 16);
            bfVar.CQ(objBV);
        }
        d.M(vVar, null, (p69.b) objBV, bfVar, 390, 2);
        boolean z8 = k68.v.CF.BH() == 0.0f;
        bfVar.Z(false);
        return z8;
    }

    public static final x C(View view) {
        if (Build.VERSION.SDK_INT >= 33) {
            return AnimatorScale.CF;
        }
        k68.v vVar = k68.v.CF;
        vVar.C(view);
        return vVar;
    }
}
