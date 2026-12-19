package com.anthropic.claude.code.remote.notification;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import b13.c4;
import c68.b1;
import c70.fl;
import c70.kw;
import com.anthropic.claude.core.telemetry.SilentException;
import d59.m;
import e71.d8;
import e98.bn;
import f07.l;
import f16.c69;
import f16.rj;
import f20.dp;
import f24.d;
import f24.n;
import f33.tv;
import g16.p;
import g42.bd;
import g42.br;
import g42.r;
import g59.z;
import j82.g;
import p51.h;
import p51.j;
import p52.b2;
import p52.t;
import p79.x;

/* JADX INFO: loaded from: classes4.dex */
public final class CCRPermissionActionReceiver extends BroadcastReceiver implements p {
    public static final /* synthetic */ int CK = 0;
    public final h CF = j.C(1, new d(this, 0));
    public final h CG = j.C(1, new d(this, 1));
    public final h CH = j.C(1, new d(this, 2));
    public final h CJ = j.C(1, new d(this, 3));

    /* JADX WARN: Code duplicated, block: B:103:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:58:0x0105  */
    public final void B(Context context, Intent intent, m mVar) {
        int i;
        boolean zBooleanValue;
        String string;
        String str;
        String str2;
        String str3;
        String str4;
        String action = intent.getAction();
        if (action != null) {
            int i24 = 3;
            switch (action.hashCode()) {
                case -1028129438:
                    if (!action.equals("com.anthropic.claude.action.CCR_PERMISSION_DENY_WITH_COMMENT_AND_PROMPT_TAP")) {
                        return;
                    }
                    break;
                case -349761064:
                    i24 = 2;
                    if (!action.equals("com.anthropic.claude.action.CCR_PERMISSION_DENY")) {
                        return;
                    }
                    break;
                case 1515043533:
                    if (!action.equals("com.anthropic.claude.action.CCR_PERMISSION_DENY_WITH_COMMENT")) {
                        return;
                    }
                    break;
                case 1807896545:
                    i24 = 1;
                    if (!action.equals("com.anthropic.claude.action.CCR_PERMISSION_APPROVE")) {
                        return;
                    }
                    break;
                default:
                    return;
            }
            f24.c cVarBH = l.BH(intent);
            h hVar = this.CF;
            h hVar2 = this.CG;
            h hVar3 = this.CJ;
            h hVar4 = this.CH;
            bn bnVar = new bn(hVar, hVar2, hVar3, hVar4);
            h hVar5 = (h) bnVar.CG;
            dp dpVar = new dp(0, context, null, "", "30bafcf6a06b", 1, (byte) 3);
            int i39 = cVarBH.L;
            c4 c4Var = new c4(this, context, i39);
            d8 d8Var = new d8(context, (byte) 2);
            boolean zF = rj.F(i24);
            if ((rj.D(i24) || rj.F(i24)) && ((Boolean) dpVar.invoke()).booleanValue()) {
                if (rj.F(i24)) {
                    try {
                        c4Var.BG(cVarBH.C);
                    } catch (Throwable unused) {
                    }
                }
                bnVar.BP(i24, cVarBH, 7);
                return;
            }
            String str5 = cVarBH.B;
            f24.b bVar = (str5 == null || (str2 = cVarBH.C) == null || (str3 = cVarBH.D) == null || (str4 = cVarBH.F) == null) ? null : new f24.b(str5, str2, str3, str4);
            z zVar = z.CG;
            if (bVar == null) {
                try {
                    c4Var.BG(cVarBH.C);
                } catch (Throwable unused2) {
                }
                try {
                    SilentException.B(new SilentException("CCRPermissionActionReceiver: missing extras: ".concat(b2.C9(t.C0(new String[]{cVarBH.B != null ? null : "session", cVarBH.C != null ? null : "request", cVarBH.D != null ? null : "account", cVarBH.F != null ? null : "organization"}), null, null, null, null, 63))), zVar, null, 6);
                } catch (Throwable unused3) {
                }
                bnVar.BP(i24, cVarBH, 5);
                return;
            }
            g42.h hVar6 = cVarBH.P;
            if (hVar6 == null) {
                i = 0;
            } else {
                long j = ((g62.c) hVar4.getValue()).F().CF;
                i = 12;
                if (j < hVar6.C) {
                    i = 13;
                    if (mVar.ordinal() == 2) {
                        i = 0;
                    }
                }
            }
            if (i != 0) {
                if (rj.F(i24)) {
                    try {
                        c4Var.BG(cVarBH.C);
                    } catch (Throwable unused4) {
                    }
                }
                bnVar.BP(i24, cVarBH, i);
                return;
            }
            p51.p pVarD = j.D(new c69(bnVar, bVar, (byte) 19));
            if (rj.D(i24) || rj.F(i24)) {
                int iOrdinal = mVar.ordinal();
                if (iOrdinal != 0) {
                    zBooleanValue = false;
                    if (iOrdinal != 1 && iOrdinal != 2) {
                        zBooleanValue = true;
                    }
                } else {
                    zBooleanValue = ((Boolean) pVarD.getValue()).booleanValue();
                }
                if (zBooleanValue) {
                    int i100 = ((Boolean) pVarD.getValue()).booleanValue() ? 11 : 5;
                    if (rj.F(i24)) {
                        try {
                            c4Var.BG(cVarBH.C);
                        } catch (Throwable unused5) {
                        }
                    }
                    bnVar.BP(i24, cVarBH, i100);
                    return;
                }
            }
            if (rj.D(i24) && hVar6 == null && !r.B(cVarBH.H)) {
                bnVar.BP(i24, cVarBH, 10);
                return;
            }
            if (zF) {
                CharSequence charSequenceN = g28.c.N(intent, "ccr_comment");
                string = charSequenceN != null ? charSequenceN.toString() : null;
                if (string == null || x.D1(string)) {
                    string = null;
                }
            } else {
                string = null;
            }
            boolean z = false;
            if (hVar6 == null && ((g53.m) hVar3.getValue()).BB(bVar.D, bVar.F)) {
                z = true;
            }
            try {
                String str6 = bVar.B;
                String str7 = bVar.C;
                String str8 = cVarBH.G;
                String str9 = str8;
                if (str8 == null) {
                    str9 = "";
                }
                String str10 = bVar.D;
                String str11 = bVar.F;
                boolean zD = rj.D(i24);
                String str12 = cVarBH.H;
                String str13 = cVarBH.J;
                String str14 = cVarBH.K;
                String str15 = cVarBH.N;
                n nVar = hVar6 != null ? new n(hVar6.B, cVarBH.L) : null;
                Integer numValueOf = Integer.valueOf(cVarBH.L);
                if (!z) {
                    numValueOf = null;
                }
                d8Var.invoke(new f24.l(str6, str7, str9, str10, str11, zD, string, str12, str13, str14, str15, nVar, numValueOf));
                if (hVar6 != null || z || zF) {
                    try {
                        String str16 = bVar.C;
                        boolean z8 = hVar6 == null;
                        Object obj = bd.B;
                        bd.B2(context, i39, str16, new tv((byte) 20, z8));
                    } catch (Throwable unused6) {
                    }
                } else {
                    String str17 = bVar.C;
                    Object obj2 = bd.B;
                    br brVarK = bd.K(context, i39, str17);
                    if (brVarK != null) {
                        g.BW((b1) hVar.getValue(), brVarK.B, brVarK.C);
                    }
                }
                c68.m.H((b1) hVar5.getValue(), new fl(bVar.F, bVar.D, bVar.B, cVarBH.J, cVarBH.K, rj.D(i24)));
                b1 b1Var = (b1) hVar5.getValue();
                String str18 = bVar.F;
                String str19 = cVarBH.M;
                if (i24 == 1) {
                    str = "CCR_APPROVE";
                } else if (i24 == 2) {
                    str = "CCR_DENY";
                } else {
                    if (i24 != 3) {
                        throw null;
                    }
                    str = "CCR_DENY_WITH_COMMENT";
                }
                c68.m.H(b1Var, new kw(str18, str19, str, cVarBH.K, (String) null, 3, 480));
            } catch (Exception e) {
                try {
                    c4Var.BG(bVar.C);
                } catch (Throwable unused7) {
                }
                try {
                    SilentException.B(new SilentException("CCRPermissionActionReceiver: enqueue failed", e), zVar, null, 6);
                } catch (Throwable unused8) {
                }
                bnVar.BP(i24, cVarBH, 8);
            }
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        B(context, intent, m.CF);
    }
}
