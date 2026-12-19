package d71;

import android.app.ActivityManager;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProviderInfo;
import android.content.ComponentName;
import com.anthropic.claude.deeplink.CallWindowActivity;
import com.anthropic.claude.madewidget.ui.WidgetPickerActivity;
import j84.cs8;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class m4 extends g51.f implements p69.j {
    public final /* synthetic */ byte CH;
    public final /* synthetic */ int CJ;
    public final /* synthetic */ Object CK;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m4(int i, Object obj, byte b) {
        super(2, null);
        this.CH = b;
        this.CJ = i;
        this.CK = obj;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        Object next;
        AppWidgetProviderInfo appWidgetInfo;
        switch (this.CH) {
            case 0:
                p51.j.F(obj);
                d55.fc.N(this.CJ, (p69.g) ((b2) this.CK).B);
                return p51.b2.B;
            case 1:
                p51.j.F(obj);
                d89.lg lgVar = (d89.lg) this.CK;
                if (lgVar != null) {
                    int i = this.CJ;
                    d92.br brVar = (d92.br) lgVar;
                    if (!brVar.BK()) {
                        b16.b9 b9Var = brVar.BV().S;
                        synchronized (((o88.f) b9Var.CK)) {
                            if (!b9Var.CF) {
                                b9Var.CF = true;
                                ((d89.lb) b9Var.CJ).invoke(new c70.h1((byte) 9, i, (String) b9Var.CG, (String) b9Var.CH));
                            }
                        }
                    }
                    break;
                }
                return p51.b2.B;
            case 2:
                p51.j.F(obj);
                e28.b9 b9Var2 = (e28.b9) this.CK;
                int i24 = this.CJ;
                d3.ck ckVarB6 = d3.h.B6(0.0f, 0.0f, null, 7);
                p90.cx cxVar = b9Var2.D;
                if (cxVar != null) {
                    cxVar.J(null);
                }
                b9Var2.D = p90.b9.BF(b9Var2.C, null, 0, new e28.b8(b9Var2, i24, ckVarB6), 3);
                return p51.b2.B;
            case 3:
                p51.j.F(obj);
                String str = (String) this.CK;
                int i39 = this.CJ;
                h9.b7 b7Var = f44.qp.B;
                List listDQ = p79.x.DQ(str, new char[]{'\n'}, 0, 6);
                return i39 >= 0 ? p52.b2.DJ(listDQ, i39) : listDQ;
            case 4:
                p51.j.F(obj);
                CallWindowActivity callWindowActivity = (CallWindowActivity) this.CK;
                int i100 = this.CJ;
                int i101 = CallWindowActivity.CH;
                p51.k kVarB2 = g28.c.B2(g28.c.B(callWindowActivity), i100);
                if (kVarB2 != null) {
                    return (ActivityManager.AppTask) kVarB2.CF;
                }
                return null;
            case 5:
                p51.j.F(obj);
                return ((h80.br) this.CK).G.C(this.CJ);
            case 6:
                p51.j.F(obj);
                WidgetPickerActivity widgetPickerActivity = (WidgetPickerActivity) this.CK;
                int i102 = WidgetPickerActivity.KC;
                h82.f9 f9Var = (h82.f9) widgetPickerActivity.K6.getValue();
                int i103 = this.CJ;
                AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(f9Var.B);
                ComponentName componentName = null;
                if (appWidgetManager != null && (appWidgetInfo = appWidgetManager.getAppWidgetInfo(i103)) != null) {
                    componentName = appWidgetInfo.provider;
                }
                Iterator it = h88.dq.CP.iterator();
                do {
                    next = null;
                    if (it.hasNext()) {
                        next = it.next();
                    }
                    return (h88.dq) next;
                } while (!f9Var.M((h88.dq) next).equals(componentName));
                return (h88.dq) next;
            case 7:
                p51.j.F(obj);
                return Boolean.valueOf(((j78.m3) this.CK).RS != this.CJ);
            case 8:
                p51.b2 b2Var = p51.b2.B;
                p51.j.F(obj);
                j78.gk gkVar = (j78.gk) this.CK;
                Integer numP8 = gkVar.P8(this.CJ);
                if (numP8 != null) {
                    j78.f5 f5Var = (j78.f5) gkVar.CL.get(numP8.intValue());
                    if (f5Var.H()) {
                        f5Var.JZ.G(b2Var);
                    }
                }
                return b2Var;
            case 9:
                p51.j.F(obj);
                cs8 cs8Var = (cs8) this.CK;
                int i104 = this.CJ;
                cs8Var.B.setValue(null);
                cs8Var.C.P(i104);
                cs8Var.D.P(0);
                cs8Var.F.P(i104);
                cs8Var.G.P(0);
                return p51.b2.B;
            case 10:
                p51.j.F(obj);
                if (this.CJ > 0) {
                    ((j85.l) this.CK).CL = null;
                }
                return p51.b2.B;
            case 11:
                p51.j.F(obj);
                k07.d7 d7Var = (k07.d7) ((k07.d8) this.CK);
                d7Var.CG.invoke(new Integer(this.CJ), new i57.d(d7Var.CF, null, null));
                return p51.b2.B;
            default:
                p51.j.F(obj);
                int i105 = this.CJ;
                k54.bm bmVar = (k54.bm) this.CK;
                if (i105 == bmVar.H) {
                    bmVar.J = k54.bm.K;
                }
                return p51.b2.B;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m4(Object obj, int i, byte b) {
        super(2, null);
        this.CH = b;
        this.CK = obj;
        this.CJ = i;
    }
}
