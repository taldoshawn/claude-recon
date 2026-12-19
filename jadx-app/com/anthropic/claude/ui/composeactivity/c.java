package com.anthropic.claude.ui.composeactivity;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import com.anthropic.claude.mainactivity.MainActivity;
import d54.ss;
import f04.dp;
import g59.z;
import m90.kq;
import p52.v;
import p70.q;
import p79.x;

/* JADX INFO: loaded from: classes2.dex */
public final class c {
    public final ThreadLocal B = new ThreadLocal();

    /* JADX WARN: Code duplicated, block: B:20:0x0036  */
    /* JADX WARN: Code duplicated, block: B:22:0x0042  */
    /* JADX WARN: Code duplicated, block: B:25:0x006d  */
    public static void B(RuntimeException runtimeException, Activity activity, String[] strArr, int i) {
        if (runtimeException instanceof AnotherPromptIsOpen) {
            activity.onRequestPermissionsResult(i, new String[0], new int[0]);
            return;
        }
        if ((runtimeException instanceof NullPointerException) && (activity instanceof MainActivity) && ((MainActivity) activity).B9((NullPointerException) runtimeException)) {
            return;
        }
        if (runtimeException instanceof ActivityNotFoundException) {
            String message = runtimeException.getMessage();
            if (message == null) {
                message = "";
            }
            if (!x.CF(message, "android.content.pm.action.REQUEST_PERMISSIONS", false)) {
                if (q.H(runtimeException.getMessage(), "PermissionController is not found")) {
                    throw runtimeException;
                }
                kq.B0(activity).execute(new b08.x(activity, i, strArr, (byte) 4));
            }
        } else {
            if (q.H(runtimeException.getMessage(), "PermissionController is not found")) {
                throw runtimeException;
            }
            kq.B0(activity).execute(new b08.x(activity, i, strArr, (byte) 4));
        }
        dp.C8(v.S("permission_prompt_not_opened"), z.CG, ss.N("Android did not open its permission prompt (", i3.b.B4(runtimeException), ")"), runtimeException, false, null, null, 232);
    }
}
