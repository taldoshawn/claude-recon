package com.anthropic.claude.notification;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import c68.b1;
import c70.d5;
import c70.kw;
import c70.m2;
import com.anthropic.claude.core.telemetry.SilentException;
import d47.cp;
import d59.b6;
import d59.m;
import f88.j5;
import g02.c2;
import g16.p;
import g28.c;
import g39.t;
import g41.f;
import g42.bd;
import g59.z;
import h34.kf;
import h75.kt;
import i34.k;
import java.util.Set;
import k32.cj;
import p51.h;
import p69.j;
import p79.x;

/* JADX INFO: loaded from: classes5.dex */
public final class HubPermissionActionReceiver extends BroadcastReceiver implements p {
    public static final /* synthetic */ int CK = 0;
    public final j CF;
    public final h CG;
    public final h CH;
    public final h CJ;

    public HubPermissionActionReceiver(j jVar) {
        this.CF = jVar;
        this.CG = p51.j.C(1, new h45.h(this, (byte) 10));
        this.CH = p51.j.C(1, new h45.h(this, (byte) 11));
        this.CJ = p51.j.C(1, new h45.h(this, (byte) 12));
    }

    /* JADX WARN: Code duplicated, block: B:69:0x015c  */
    public final void B(Context context, Intent intent, m mVar) {
        int i;
        String str;
        k kVar;
        k kVar2;
        boolean zC;
        String string;
        String action = intent.getAction();
        if (action != null) {
            int iHashCode = action.hashCode();
            if (iHashCode == -1222704965) {
                i = 2;
                if (!action.equals("com.anthropic.claude.action.HUB_PERMISSION_DENY")) {
                    return;
                }
            } else if (iHashCode == 1892832458) {
                i = 3;
                if (!action.equals("com.anthropic.claude.action.HUB_PERMISSION_DENY_WITH_COMMENT")) {
                    return;
                }
            } else {
                if (iHashCode != 1963119134) {
                    return;
                }
                i = 1;
                if (!action.equals("com.anthropic.claude.action.HUB_PERMISSION_APPROVE")) {
                    return;
                }
            }
            boolean zK = kt.K(i);
            h hVar = this.CG;
            b1 b1Var = (b1) hVar.getValue();
            Set set = t.B;
            String strC = t.C(c.K(intent, "com.anthropic.claude.intent.extra.ORGANIZATION_ID"));
            if (strC == null) {
                strC = "";
            }
            String strC2 = t.C(c.Q(intent, "com.anthropic.claude.intent.extra.FEATURE_CATEGORY"));
            if (i == 1) {
                str = "HUB_APPROVE";
            } else if (i == 2) {
                str = "HUB_DENY";
            } else {
                if (i != 3) {
                    throw null;
                }
                str = "HUB_DENY_WITH_COMMENT";
            }
            c68.m.H(b1Var, new kw(strC, strC2, str, (String) null, (String) null, 3, 496));
            int iH = c.H(intent, "com.anthropic.claude.intent.extra.NOTIFICATION_ID", 0);
            b1 b1Var2 = (b1) hVar.getValue();
            i04.b bVar = new i04.b(0, context, null, "", "30bafcf6a06b", 1, (byte) 12);
            c2 c2Var = new c2((Object) intent, i, (Object) this, (byte) 7);
            if (((kt.D(i) || kt.K(i)) && ((Boolean) bVar.invoke()).booleanValue()) || (kVar2 = (k) c2Var.invoke()) == null) {
                kVar = null;
            } else {
                boolean zD = kt.D(i);
                String str2 = kVar2.J;
                if (!zK) {
                    str2 = null;
                }
                kVar = new k(kVar2.B, kVar2.C, kVar2.D, kVar2.F, kVar2.G, zD, str2, kVar2.K, kVar2.L, kVar2.M, kVar2.N, kVar2.P, kVar2.Q, kVar2.R, kVar2.S);
                if (kt.D(i) || kt.K(i)) {
                    int iOrdinal = mVar.ordinal();
                    if (iOrdinal != 0) {
                        zC = false;
                        if (iOrdinal != 1 && iOrdinal != 2) {
                            zC = true;
                        }
                    } else {
                        zC = ((cp) ((b6) this.CJ.getValue())).B.C();
                    }
                    if (zC) {
                        kVar = null;
                    }
                }
                try {
                    this.CF.invoke(context, kVar);
                    j5 j5Var = null;
                    if (!kVar.H) {
                        String str3 = kVar.J;
                        if (str3 == null || (string = x.FG(str3).toString()) == null) {
                            j5Var = j5.JX;
                        } else {
                            if (string.length() <= 0) {
                                string = null;
                            }
                            if (string != null) {
                                j5Var = new j5(string);
                            } else {
                                j5Var = j5.JX;
                            }
                        }
                    }
                    c68.m.H(b1Var2, new d5(kVar.B, kVar.F, m2.HUB, null, 1, j5Var == null ? 2 : 6, 3, null, kVar.D, Boolean.valueOf((j5Var != null ? j5Var.B : null) != null), null, null, null, 7304));
                } catch (Exception e) {
                    try {
                        SilentException.B(new SilentException("HubPermissionActionReceiver: enqueue failed", e), z.CG, null, 6);
                    } catch (Throwable unused) {
                    }
                    kVar = null;
                }
            }
            try {
                if (kVar != null) {
                    f fVar = f.B;
                    int i24 = 4;
                    Class cls = null;
                    int i39 = 0;
                    (zK ? new d51.t(i24, fVar, cls, "", "11f47f8bd9e9", i39, (byte) 14) : new d51.t(i24, fVar, cls, "", "18391de9e2e0", i39, (byte) 15)).invoke(context, kVar.B, new cj(kVar.F), kVar.G);
                    return;
                }
                if (zK) {
                    String strK = c.K(intent, "com.anthropic.claude.intent.extra.CHAT_ID");
                    String strK2 = c.K(intent, "com.anthropic.claude.intent.extra.HUB_ELICITATION_ID");
                    if (strK2 == null) {
                        strK2 = null;
                    }
                    String strK3 = c.K(intent, "com.anthropic.claude.intent.extra.HUB_ASK_NONCE");
                    if (strK == null || strK2 == null || strK3 == null || f.D(context, strK, strK2, strK3)) {
                        Object obj = bd.B;
                        bd.N(context, iH);
                    }
                }
            } catch (Throwable unused2) {
            }
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        B(context, intent, m.CF);
    }

    public HubPermissionActionReceiver() {
        this(new kf(2, HubPermissionActionWorker.K3, null, "", "17cbd25b5866", 0, (byte) 19));
    }
}
