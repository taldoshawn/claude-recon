package com.anthropic.claude.widget.codesessions;

import android.content.Context;
import android.text.TextPaint;
import android.util.TypedValue;
import b05.b6;
import b23.b3;
import c70.x3;
import e90.bq;
import g51.r;
import h14.gq;
import h9.bf;
import h9.ct;
import j49.h3;
import j78.cf;
import j85.dw;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import k58.b4;
import k73.cw;
import k88.b5;
import k88.c4;
import k89.b7;
import k89.b8;
import k89.s;
import k92.cc;
import k92.cd;
import k92.t;
import org.chromium.net.R;
import p52.b2;
import p52.v;
import u4.x;
import v3.w;

/* JADX INFO: loaded from: classes6.dex */
public abstract class m {
    public static final cd B = new cd(R.drawable.claude_code_logotype, R.string._0_resource_name_obfuscated_res_0x7f140f4b, 1024, o6.p.D(91.4f, 14.0f));
    public static final cd C = new cd(R.drawable.claude_code_logotype, R.string._0_resource_name_obfuscated_res_0x7f140f4b, 56, o6.p.D(91.4f, 14.0f));
    public static final float D = 280.0f;
    public static final float F = 24.0f;
    public static final float G = 58.0f;
    public static final float H = 10.0f;
    public static final float J = 1.0f;
    public static final float K = 24.0f;
    public static final float L = 20.0f;
    public static final float M = 18.7f;
    public static final float N = 16.0f;
    public static final float P = 16.0f;
    public static final float Q = 4.0f;
    public static final float R = 10.0f;
    public static final float S = 8.0f;
    public static final float T = 8.0f;
    public static final long V = o6.p.T(13);
    public static final long W = o6.p.T(11);
    public static final long X = o6.p.T(15);
    public static final long Z = o6.p.T(13);

    static {
        p80.n nVar = p80.n.CH;
        p80.n nVarF = p80.h.F("2026-11-30T17:00:00Z");
        p80.h hVar = p80.j.CG;
        p80.m mVar = p80.m.MINUTES;
        p80.n nVarD = nVarF.D(p80.l.W(2, mVar));
        b8 b8Var = b8.CF;
        b7 b7Var = b7.CH;
        q.b bVar = new q.b("session_1", "Pick a cache policy for avatars", "birdhouse-web", null, b8Var, nVarD, b7Var);
        p80.n nVarD2 = nVarF.D(p80.l.W(9, mVar));
        b8 b8Var2 = b8.CG;
        b7 b7Var2 = b7.CF;
        q.b bVar2 = new q.b("session_2", "Speed up photo uploads", "birdhouse-ios", "upload-queue", b8Var2, nVarD2, b7Var2);
        p80.m mVar2 = p80.m.HOURS;
        q.b bVar3 = new q.b("session_3", "Move invoices to the new API", "birdhouse-api", "invoices-v2", b8.CJ, nVarF.D(p80.l.W(1, mVar2)), b7Var2);
        p80.n nVarD3 = nVarF.D(p80.l.W(3, mVar2));
        b8 b8Var3 = b8.CK;
        List listT = v.T(bVar, bVar2, bVar3, new q.b("session_4", "Add dark mode to Settings", "birdhouse-ios", "settings-dark", b8Var3, nVarD3, b7Var2), new q.b("session_5", "Write the spring release notes", "birdhouse-docs", "spring-notes", b8Var3, nVarF.D(p80.l.W(5, mVar2)), b7Var));
        nVarF.D(p80.l.W(5, mVar));
        nVarF.D(p80.l.W(5, mVar));
        v.T(q.b.B38((q.b) listT.get(2), 111), q.b.B38((q.b) listT.get(0), 123), q.b.B38((q.b) listT.get(4), 115));
    }

    public static final void B(q qVar, p80.n nVar, b6 b6Var, p69.j jVar, h9.m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(-494328642);
        if (g51.d.JC(bfVar, g51.d.GF(bfVar, jVar, i, g51.d.HB(bfVar, b6Var, i, g51.d.G7(bfVar, nVar, i, g51.d.G5(bfVar, qVar, i, i)))))) {
            long j = ((o6.k) bfVar.Q(u4.j.B)).B;
            Context context = (Context) bfVar.Q(u4.j.C);
            Locale locale = (Locale) bfVar.Q(t.F);
            boolean zBooleanValue = ((Boolean) bfVar.Q(b5.B)).booleanValue();
            float f = zBooleanValue ? 13.0f : 11.0f;
            float f22 = context.getResources().getConfiguration().fontScale;
            cc ccVar = new cc(f22 <= 1.5f ? f22 : 1.5f, f22, f);
            boolean z = o6.h.D(o6.k.D(j), D) >= 0;
            float f59 = zBooleanValue ? K : 16.0f;
            w.C(w.N(w.H(u4.n.B), f59, H, f59, 16.0f), 0, 0, i9.k.G(1147085492, new gq(zBooleanValue, qVar, b6Var, ccVar, j, f59, z, context, nVar, locale, jVar), bfVar), bfVar, 3072, 6);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new k73.gq((Object) qVar, (Object) nVar, (Object) b6Var, (Object) jVar, i, (byte) 7);
        }
    }

    public static final void C(s sVar, p80.n nVar, b6 b6Var, Locale locale, h9.m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(-219190684);
        int iBT = g51.d.BT(bfVar, locale, i, g51.d.HB(bfVar, b6Var, i, g51.d.G7(bfVar, nVar, i, g51.d.H4(bfVar, sVar, i, i))));
        if (g51.d.JC(bfVar, iBT)) {
            Context context = (Context) bfVar.Q(u4.j.C);
            D(sVar, nVar, b6Var, locale, u7.g.B(c4.Z(context, h59.c.CODE, x3.CODE_SESSIONS)), (p69.j) r.C(bfVar, bfVar.N(context), new d71.g(context, (byte) 2)), bfVar, (iBT & 7168) | (iBT & 126) | 512 | (iBT & 896));
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new k73.gq((Object) sVar, (Object) nVar, (Object) b6Var, (Object) locale, i, (byte) 6);
        }
    }

    public static final void D(s sVar, p80.n nVar, b6 b6Var, Locale locale, u7.d dVar, p69.j jVar, h9.m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(-348399180);
        if (g51.d.J5(bfVar, g51.d.GM(bfVar, jVar, i, g51.d.HJ(bfVar, dVar, i, g51.d.BT(bfVar, locale, i, g51.d.HB(bfVar, b6Var, i, g51.d.G7(bfVar, nVar, i, g51.d.H4(bfVar, sVar, i, i)))))))) {
            cf.G(0, true, i9.k.G(-2066645382, new h3((Object) dVar, (Object) locale, (Object) sVar, (Object) nVar, (Object) b6Var, (Object) jVar, (byte) 18), bfVar), bfVar, 432, 1);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new k16.w(sVar, nVar, b6Var, locale, dVar, jVar, i);
        }
    }

    public static final void F(q.b bVar, b3 b3Var, u4.q qVar, h9.m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(2004069723);
        int iBB = g51.d.BB(bfVar, qVar, i, g51.d.V(bfVar, b3Var, i, g51.d.G5(bfVar, bVar, i, i)));
        if (g51.d.JF(bfVar, iBB)) {
            w.D(qVar, 0, 1, i9.k.G(-1836358281, new cw(((Boolean) bfVar.Q(b5.B)).booleanValue(), bVar, b3Var), bfVar), bfVar, ((iBB >> 6) & 14) | 3072, 2);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new k89.d(bVar, b3Var, qVar, i, (byte) 0);
        }
    }

    public static final void G(q.b bVar, p80.n nVar, b3 b3Var, float f, u4.q qVar, h9.m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(-411065737);
        int iCB = g51.d.CB(bfVar, qVar, i, g51.d.BQ(bfVar, f, i, g51.d.BB(bfVar, b3Var, i, g51.d.G7(bfVar, nVar, i, g51.d.G5(bfVar, bVar, i, i)))));
        if (g51.d.J8(bfVar, iCB)) {
            w.C(qVar, 1, 0, i9.k.G(1512183489, new k89.f(bVar, b3Var, nVar, f, (byte) 0), bfVar), bfVar, ((iCB >> 12) & 14) | 3072, 4);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new k89.g(bVar, nVar, b3Var, f, qVar, i, (byte) 0);
        }
    }

    public static final void H(q.b bVar, h9.m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(815053319);
        if (g51.d.J9(bfVar, g51.d.G5(bfVar, bVar, i, i))) {
            w.B(w.Q(L), v3.d.G, i9.k.G(673112805, new k89.h(bVar, (byte) 0), bfVar), bfVar, 384, 0);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new k89.j(bVar, i, (byte) 0);
        }
    }

    public static final void J(q.b bVar, h9.m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(1114964232);
        if (g51.d.J9(bfVar, g51.d.G5(bfVar, bVar, i, i))) {
            int iOrdinal = bVar.J.ordinal();
            int i24 = R.drawable.cds_icon_cloud;
            if (iOrdinal != 0) {
                i24 = R.drawable.cds_icon_organization;
                if (iOrdinal != 1) {
                    i24 = R.drawable.cds_icon_laptop;
                    if (iOrdinal != 2) {
                        i24 = R.drawable.cds_icon_laptop_slash;
                    }
                }
            }
            v2.b bVar2 = k91.d.B;
            boolean zN = bfVar.N(bVar);
            Object objBV = bfVar.BV();
            if (zN || objBV == h9.l.B) {
                objBV = new f(bVar);
                bfVar.CQ(objBV);
            }
            L(i24, k91.d.B(1.0f, (p69.g) objBV), P, bfVar, 384);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new k89.j(bVar, i, (byte) 2);
        }
    }

    public static final void K(q.b bVar, p80.n nVar, b3 b3Var, float f, u4.q qVar, h9.m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(-2104984523);
        int iCB = g51.d.CB(bfVar, qVar, i, g51.d.BQ(bfVar, f, i, g51.d.BB(bfVar, b3Var, i, g51.d.G7(bfVar, nVar, i, g51.d.G5(bfVar, bVar, i, i)))));
        if (g51.d.J8(bfVar, iCB)) {
            w.D(qVar, 0, 1, i9.k.G(-527159911, new k89.f(bVar, b3Var, nVar, f, (byte) 1), bfVar), bfVar, ((iCB >> 12) & 14) | 3072, 2);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new k89.g(bVar, nVar, b3Var, f, qVar, i, (byte) 1);
        }
    }

    public static final void L(int i, v2.b bVar, float f, h9.m mVar, int i24) {
        bf bfVar = (bf) mVar;
        bfVar.CG(1995599816);
        if (g51.d.JF(bfVar, g51.d.B7(bfVar, f, i24, g51.d.H7(bfVar, bVar, i24, g51.d.C(bfVar, i, i24, i24))))) {
            l6.f.B(new u4.b(i), null, w.Q(f), 0, new u4.g(new x(bVar)), bfVar, 32816, 8);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new dw(i, bVar, f, i24);
        }
    }

    public static final void M(q.b bVar, h9.m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(-26429466);
        if (g51.d.J9(bfVar, g51.d.G5(bfVar, bVar, i, i))) {
            w.B(w.Q(L), v3.d.G, i9.k.G(1367834692, new k89.h(bVar, (byte) 1), bfVar), bfVar, 384, 0);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new k89.j(bVar, i, (byte) 1);
        }
    }

    public static final void N(h9.m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(102578932);
        if (bfVar.C1(i != 0, i & 1)) {
            v2.b bVar = k91.d.B;
            Object objBV = bfVar.BV();
            if (objBV == h9.l.B) {
                objBV = k89.k.CF;
                bfVar.CQ(objBV);
            }
            L(R.drawable.cds_icon_warning, k91.d.B(1.0f, (p69.g) objBV), M, bfVar, 384);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new b4(i, (byte) 14);
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0064  */
    /* JADX WARN: Code duplicated, block: B:12:0x0069  */
    /* JADX WARN: Code duplicated, block: B:14:0x006e  */
    /* JADX WARN: Code duplicated, block: B:16:0x0074  */
    /* JADX WARN: Code duplicated, block: B:32:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:8:0x005b  */
    public static final void P(v3.v vVar, q.b bVar, p80.n nVar, b3 b3Var, float f, h9.m mVar, int i) {
        int iOrdinal;
        int i24;
        String strF;
        boolean z;
        Object obj;
        long j = b3Var.C;
        bf bfVar = (bf) mVar;
        bfVar.CG(484871306);
        if (g51.d.J8(bfVar, g51.d.C7(bfVar, f, i, g51.d.BT(bfVar, b3Var, i, g51.d.GB(bfVar, nVar, i, g51.d.G7(bfVar, bVar, i, g51.d.H4(bfVar, vVar, i, i))))))) {
            Context context = (Context) bfVar.Q(u4.j.C);
            Locale locale = (Locale) bfVar.Q(t.F);
            boolean zBooleanValue = ((Boolean) bfVar.Q(b5.B)).booleanValue();
            b8 b8Var = bVar.G;
            if (b8Var != b8.CF) {
                strF = null;
                if (b8Var == b8.CH) {
                    iOrdinal = b8Var.ordinal();
                    i24 = R.string._0_resource_name_obfuscated_res_0x7f140f56;
                    if (iOrdinal != 0) {
                        i24 = R.string._0_resource_name_obfuscated_res_0x7f140f57;
                        if (iOrdinal != 1) {
                            i24 = R.string._0_resource_name_obfuscated_res_0x7f140ab3;
                            if (iOrdinal != 2) {
                                i24 = R.string._0_resource_name_obfuscated_res_0x7f140f54;
                                if (iOrdinal != 3) {
                                    i24 = R.string._0_resource_name_obfuscated_res_0x7f140f53;
                                }
                            }
                        }
                    }
                    strF = g35.f.F(context, i24);
                }
            } else {
                iOrdinal = b8Var.ordinal();
                i24 = R.string._0_resource_name_obfuscated_res_0x7f140f56;
                if (iOrdinal != 0) {
                    i24 = R.string._0_resource_name_obfuscated_res_0x7f140f57;
                    if (iOrdinal != 1) {
                        i24 = R.string._0_resource_name_obfuscated_res_0x7f140ab3;
                        if (iOrdinal != 2) {
                            i24 = R.string._0_resource_name_obfuscated_res_0x7f140f54;
                            if (iOrdinal != 3) {
                                i24 = R.string._0_resource_name_obfuscated_res_0x7f140f53;
                            }
                        }
                    }
                }
                strF = g35.f.F(context, i24);
            }
            List listC0 = p52.t.C0(new String[]{bVar.D, bVar.F});
            if (((ArrayList) listC0).isEmpty()) {
                listC0 = v.S(j77.cc.C0(context, bVar.H, nVar, false, locale));
            }
            List listS = zBooleanValue ? v.S(b2.DK(listC0, 1)) : b2.BS(v.T(listC0, b2.DJ(listC0, 1)));
            ArrayList arrayList = new ArrayList(p52.b3.B5(listS, 10));
            Iterator it = listS.iterator();
            while (it.hasNext()) {
                arrayList.add(b2.C9(b2.CZ(v.V(strF), (List) it.next()), " · ", null, null, null, 62));
            }
            if (((Boolean) bfVar.Q(b5.B)).booleanValue()) {
                z = bVar.J == b7.CJ;
            }
            TextPaint textPaint = new TextPaint();
            textPaint.setTextSize(TypedValue.applyDimension(2, o6.t.D(j), context.getResources().getDisplayMetrics()));
            float f22 = context.getResources().getDisplayMetrics().density;
            float f59 = P;
            float f83 = Q;
            float f100 = z ? (f83 + f59 + 0.0f) * f22 : 0.0f;
            int size = arrayList.size();
            int i39 = 0;
            do {
                obj = null;
                if (i39 >= size) {
                    break;
                }
                obj = arrayList.get(i39);
                i39++;
            } while (textPaint.measureText((String) obj) + f100 > f * f22);
            String str = (String) obj;
            String str2 = str == null ? (String) b2.CC(arrayList) : str;
            v2.b bVar2 = k91.d.B;
            Object objBV = bfVar.BV();
            if (objBV == h9.l.B) {
                objBV = k.CF;
                bfVar.CQ(objBV);
            }
            v7.g gVar = new v7.g(k91.d.B(1.0f, (p69.g) objBV), new o6.t(j), null, null, 124);
            u4.n nVar2 = u4.n.B;
            u4.q qVarB = nVar2;
            if (str == null) {
                qVarB = v3.v.B(nVar2);
            }
            l45.v.G(str2, qVarB, gVar, 1, bfVar, 3072, 0);
            if (z) {
                bfVar.CD(827038154);
                w.F(w.T(nVar2, f83), bfVar, 0);
                w.B(w.K(nVar2, f59 + 1.6f + 0.0f), v3.d.J, i9.k.G(908888515, new k89.h(bVar, (byte) 2), bfVar), bfVar, 384, 0);
                bfVar.Z(false);
            } else {
                bfVar.CD(827297624);
                bfVar.Z(false);
            }
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new bq((Object) vVar, (Object) bVar, (Object) nVar, (Object) b3Var, f, i, (byte) 11);
        }
    }

    public static final void Q(q.b bVar, b3 b3Var, u4.q qVar, h9.m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(-1991540640);
        int iBB = g51.d.BB(bfVar, qVar, i, g51.d.V(bfVar, b3Var, i, g51.d.G5(bfVar, bVar, i, i)));
        if (g51.d.JF(bfVar, iBB)) {
            String strF = bVar.C;
            if (strF == null) {
                bfVar.CD(1684863355);
                strF = g35.f.F((Context) bfVar.Q(u4.j.C), R.string._0_resource_name_obfuscated_res_0x7f140f55);
            } else {
                bfVar.CD(1684862301);
            }
            bfVar.Z(false);
            v2.b bVar2 = k91.d.B;
            float fR = R(bVar, bfVar);
            Object objBV = bfVar.BV();
            if (objBV == h9.l.B) {
                objBV = l.CF;
                bfVar.CQ(objBV);
            }
            l45.v.G(strF, qVar, new v7.g(k91.d.B(fR, (p69.g) objBV), new o6.t(b3Var.B), null, null, 124), 1, bfVar, ((iBB >> 3) & 112) | 3072, 0);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new k89.d(bVar, b3Var, qVar, i, (byte) 1);
        }
    }

    public static final float R(q.b bVar, h9.m mVar) {
        boolean z;
        if (bVar.G == b8.CK) {
            bf bfVar = (bf) mVar;
            bfVar.CD(-1086767542);
            z = !((Boolean) bfVar.Q(b5.B)).booleanValue();
            bfVar.Z(false);
        } else {
            bf bfVar2 = (bf) mVar;
            bfVar2.CD(669945803);
            bfVar2.Z(false);
            z = false;
        }
        return z ? 0.8f : 1.0f;
    }
}
