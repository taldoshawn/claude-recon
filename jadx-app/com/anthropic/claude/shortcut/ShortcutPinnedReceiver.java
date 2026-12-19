package com.anthropic.claude.shortcut;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import c68.bc_;
import c68.bd;
import c70.cg;
import d79.v;
import f89.t;
import g12.b;
import g16.p;
import g28.c;
import g33.m;
import g56.b9;
import g56.g;
import g59.b2;
import g59.z;
import h34.km;
import h80.b1;
import p51.h;
import p51.j;
import z7.d;

/* JADX INFO: loaded from: classes5.dex */
public final class ShortcutPinnedReceiver extends BroadcastReceiver implements p {
    public static final /* synthetic */ int CM = 0;
    public final h CF = j.C(1, new h45.h(this, (byte) 20));
    public final h CG = j.C(1, new h45.h(this, (byte) 21));
    public final h CH = j.C(1, new h45.h(this, (byte) 22));
    public final h CJ = j.C(1, new h45.h(this, (byte) 23));
    public final h CK = j.C(1, new h45.h(this, (byte) 24));
    public final h CL = j.C(1, new h45.h(this, (byte) 25));

    /* JADX WARN: Code duplicated, block: B:8:0x0031  */
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Object next;
        cg cgVar;
        String str;
        bd b9Var;
        boolean z;
        String strK = c.K(intent, "com.anthropic.claude.intent.extra.ACCOUNT_ID");
        if (strK != null) {
            if (!((b1) ((m) this.CH.getValue())).D(strK).C) {
                z = d.B6(((b9) ((g) this.CG.getValue())).W(), strK) ? false : true;
            }
            p90.b9.BF((b) this.CK.getValue(), ((g12.j) this.CL.getValue()).C(), 0, new km(z, context, strK, this), 2).BM(new v(goAsync(), (byte) 3));
        }
        if (c.R(intent, "com.anthropic.claude.intent.extra.OPEN_DRAWER_TAB")) {
            return;
        }
        String strQ = c.Q(intent, "EXTRA_SHORTCUT_TYPE");
        boolean zD = c.D(intent, "EXTRA_ALREADY_PINNED", false);
        p52.d dVar = new p52.d(h69.m.CL, (byte) 0);
        do {
            next = null;
            if (!dVar.hasNext()) {
                break;
            } else {
                next = dVar.next();
            }
        } while (!((h69.m) next).CF.equals(strQ));
        h69.m mVar = (h69.m) next;
        if (mVar == null) {
            g59.b1 b1Var = g59.b1.B;
            String strC6 = null;
            if (strQ != null && (strC6 = f93.h.C6(strQ)) == null) {
                strC6 = "<redacted>";
            }
            g59.b1.K(z.CG, "Home-screen pin confirmed with unknown shortcut type", new b2[]{g04.b.BC("pin_type", strC6 != null ? new g59.m(strC6) : null)}, null, null, 56);
            cgVar = new cg((String) null, 1, (String) null, (String) null, 22, Boolean.valueOf(zD));
        } else {
            int iOrdinal = mVar.ordinal();
            if (iOrdinal == 0) {
                h56.d dVarCB = f89.p.CB(intent);
                cgVar = new cg(dVarCB != null ? dVarCB.CF : null, 2, (String) null, (String) null, 20, Boolean.valueOf(zD));
            } else if (iOrdinal == 1) {
                h56.d dVarCB2 = f89.p.CB(intent);
                cgVar = new cg(dVarCB2 != null ? dVarCB2.CF : null, 3, (String) null, (String) null, 20, Boolean.valueOf(zD));
            } else {
                if (iOrdinal != 2) {
                    return;
                }
                h57.c cVarBG = t.BG(intent);
                if (cVarBG == null || (str = cVarBG.B) == null) {
                    str = null;
                }
                cgVar = new cg((String) null, 4, str, (String) null, 18, Boolean.valueOf(zD));
            }
        }
        c68.b1 b1Var2 = (c68.b1) this.CF.getValue();
        String strK2 = c.K(intent, "com.anthropic.claude.intent.extra.ACCOUNT_ID");
        if (strK2 != null) {
            String strK3 = c.K(intent, "com.anthropic.claude.intent.extra.ORGANIZATION_ID");
            b9Var = null;
            if (strK3 != null) {
                b9Var = new c68.b9(strK2, strK3);
            }
        } else {
            b9Var = bc_.CH;
        }
        if (b9Var == null) {
            return;
        }
        b1Var2.L(cgVar, b9Var);
    }
}
