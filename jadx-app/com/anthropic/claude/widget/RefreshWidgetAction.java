package com.anthropic.claude.widget;

import android.content.Context;
import c68.b1;
import c70.x2;
import d54.ss;
import f04.dp;
import g16.p;
import g59.z;
import j82.fw;
import java.util.List;
import java.util.concurrent.CancellationException;
import k84.b5;
import k88.c3;
import k88.db;
import k88.f8;
import k88.fm;
import k88.fv;
import k88.n;
import p51.b2;
import p51.j;
import p52.bb;
import p52.v;
import p58.f;
import p60.l;
import u5.h;
import u6.m;
import u7.b;

/* JADX INFO: loaded from: classes6.dex */
public final class RefreshWidgetAction implements b, p {
    /* JADX WARN: Code duplicated, block: B:21:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:23:0x00bc  */
    public static Object C(m mVar, final h hVar, db dbVar) throws Throwable {
        fv fvVar;
        b1 b1Var;
        x2 x2VarB9;
        Object obj = dbVar.CG;
        boolean z = dbVar.CH;
        b2 b2Var = b2.B;
        z zVar = z.CG;
        final byte b = 1;
        final byte b44 = 0;
        if (z) {
            fvVar = (fv) dbVar.CK;
            hVar = (h) dbVar.CJ;
            try {
                j.F(obj);
                ((fm) fvVar).C();
                b1Var = (b1) p.J().J().G(b1.class, null);
                x2VarB9 = f8.B9(new fw(new b5(hVar, (byte) 9), new p69.j() { // from class: k88.kv
                    @Override // p69.j
                    public final Object invoke(Object obj2, Object obj3) {
                        byte b56 = b44;
                        u5.h hVar2 = hVar;
                        String str = (String) obj2;
                        switch (b56) {
                            case 0:
                                int iIntValue = ((Integer) obj3).intValue();
                                Integer num = (Integer) hVar2.B.get(new u5.d(str));
                                if (num != null) {
                                    iIntValue = num.intValue();
                                }
                                return Integer.valueOf(iIntValue);
                            default:
                                boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                                Boolean bool = (Boolean) hVar2.B.get(new u5.d(str));
                                if (bool != null) {
                                    zBooleanValue = bool.booleanValue();
                                }
                                return Boolean.valueOf(zBooleanValue);
                        }
                    }
                }, new p69.j() { // from class: k88.kv
                    @Override // p69.j
                    public final Object invoke(Object obj2, Object obj3) {
                        byte b56 = b;
                        u5.h hVar2 = hVar;
                        String str = (String) obj2;
                        switch (b56) {
                            case 0:
                                int iIntValue = ((Integer) obj3).intValue();
                                Integer num = (Integer) hVar2.B.get(new u5.d(str));
                                if (num != null) {
                                    iIntValue = num.intValue();
                                }
                                return Integer.valueOf(iIntValue);
                            default:
                                boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                                Boolean bool = (Boolean) hVar2.B.get(new u5.d(str));
                                if (bool != null) {
                                    zBooleanValue = bool.booleanValue();
                                }
                                return Boolean.valueOf(zBooleanValue);
                        }
                    }
                }));
                if (x2VarB9 == null) {
                    dp.C8(v.T("widget_analytics", "tapped"), zVar, "Widget analytics failed (tapped): refresh tap carried no readable attribution", null, false, null, null, 248);
                    return b2Var;
                }
                List listT = v.T("widget_analytics", "tapped");
                try {
                    c68.m.H(b1Var, x2VarB9);
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception e14) {
                    dp.C8(listT, zVar, ss.N("Widget analytics failed (tapped) (", i3.b.B4(e14), ")"), e14, false, bb.CF, null, 168);
                }
                return b2Var;
            } catch (Throwable th) {
                th = th;
                ((fm) fvVar).C();
                throw th;
            }
        }
        j.F(obj);
        fvVar = (fv) p.J().J().J(fv.class, null);
        if (fvVar == null) {
            g59.b1 b1Var2 = g59.b1.B;
            g59.b1.K(zVar, "Widget refresh tapped with no refresher bound", new g59.b2[0], null, null, 56);
            return b2Var;
        }
        try {
            c3 c3Var = (c3) p.J().J().G(c3.class, null);
            dbVar.CJ = hVar;
            dbVar.CK = fvVar;
            dbVar.CH = true;
            Object objN = c3Var.N("widget_show_refreshing", "Failed to show a widget refreshing", b2Var, new n(c3Var, mVar, (byte) 3), dbVar);
            p59.b bVar = p59.b.CF;
            if (objN != bVar) {
                objN = b2Var;
            }
            if (objN == bVar) {
                return bVar;
            }
            ((fm) fvVar).C();
            b1Var = (b1) p.J().J().G(b1.class, null);
            x2VarB9 = f8.B9(new fw(new b5(hVar, (byte) 9), new p69.j() { // from class: k88.kv
                @Override // p69.j
                public final Object invoke(Object obj2, Object obj3) {
                    byte b56 = b44;
                    u5.h hVar2 = hVar;
                    String str = (String) obj2;
                    switch (b56) {
                        case 0:
                            int iIntValue = ((Integer) obj3).intValue();
                            Integer num = (Integer) hVar2.B.get(new u5.d(str));
                            if (num != null) {
                                iIntValue = num.intValue();
                            }
                            return Integer.valueOf(iIntValue);
                        default:
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            Boolean bool = (Boolean) hVar2.B.get(new u5.d(str));
                            if (bool != null) {
                                zBooleanValue = bool.booleanValue();
                            }
                            return Boolean.valueOf(zBooleanValue);
                    }
                }
            }, new p69.j() { // from class: k88.kv
                @Override // p69.j
                public final Object invoke(Object obj2, Object obj3) {
                    byte b56 = b;
                    u5.h hVar2 = hVar;
                    String str = (String) obj2;
                    switch (b56) {
                        case 0:
                            int iIntValue = ((Integer) obj3).intValue();
                            Integer num = (Integer) hVar2.B.get(new u5.d(str));
                            if (num != null) {
                                iIntValue = num.intValue();
                            }
                            return Integer.valueOf(iIntValue);
                        default:
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            Boolean bool = (Boolean) hVar2.B.get(new u5.d(str));
                            if (bool != null) {
                                zBooleanValue = bool.booleanValue();
                            }
                            return Boolean.valueOf(zBooleanValue);
                    }
                }
            }));
            if (x2VarB9 == null) {
                dp.C8(v.T("widget_analytics", "tapped"), zVar, "Widget analytics failed (tapped): refresh tap carried no readable attribution", null, false, null, null, 248);
                return b2Var;
            }
            List listT2 = v.T("widget_analytics", "tapped");
            c68.m.H(b1Var, x2VarB9);
            return b2Var;
        } catch (Throwable th2) {
            th = th2;
            ((fm) fvVar).C();
            throw th;
        }
    }

    @Override // u7.b
    public final Object B(Context context, m mVar, h hVar, f fVar) {
        return C(mVar, hVar, new db(this, (l) fVar, (byte) 0));
    }
}
