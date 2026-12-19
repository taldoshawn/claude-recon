package com.anthropic.claude.widget;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import c68.b1;
import c70.wv;
import com.anthropic.claude.ui.composeactivity.b;
import d54.ss;
import f04.dp;
import g16.p;
import g28.c;
import g59.z;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.TreeMap;
import java.util.concurrent.CancellationException;
import k56.c2;
import k56.n4;
import k87.bj;
import k88.bd;
import k88.c4;
import k88.d3;
import k88.fc;
import k88.gd;
import k88.h7;
import k88.js;
import k88.k3;
import k88.v;
import org.chromium.net.R;
import p51.h;
import p51.j;
import p52.b3;
import p52.bb;
import p90.b9;
import u6.c6;
import u6.m;
import z9.c0;

/* JADX INFO: loaded from: classes6.dex */
public final class ClaudeWidgetConfigActivity extends b implements p {
    public static final /* synthetic */ int KJ = 0;
    public final h K5 = j.C(1, new v(this, (byte) 6));
    public final h K6 = j.C(1, new v(this, (byte) 7));
    public final h K7 = j.C(1, new v(this, (byte) 8));
    public final h K8 = j.C(1, new v(this, (byte) 9));
    public final h K9 = j.C(1, new v(this, (byte) 10));
    public final h KB = j.C(1, new v(this, (byte) 11));
    public final h KC = j.C(1, new v(this, (byte) 12));
    public final h KD = j.C(1, new v(this, (byte) 13));
    public final p51.p KF = j.D(new bj(this, (byte) 4));
    public bd KG;
    public boolean KH;

    @Override // com.anthropic.claude.ui.composeactivity.b
    public final void K() {
    }

    @Override // com.anthropic.claude.ui.composeactivity.b, b6.s, p4.f, android.app.Activity
    public final void onCreate(Bundle bundle) {
        m mVarC;
        String[] stringArray;
        String string;
        super.onCreate(bundle);
        c2 c2Var = n4.P;
        c2.J(this, false);
        bd bdVar = null;
        if (bundle != null && (stringArray = bundle.getStringArray("shown_seed")) != null && (string = bundle.getString("shown_seed_screen_key")) != null) {
            List list = fc.CJ;
            ArrayList arrayList = new ArrayList();
            for (String str : stringArray) {
                fc fcVarJ = c4.J(str);
                if (fcVarJ != null) {
                    arrayList.add(fcVarJ);
                }
            }
            bdVar = new bd(string, arrayList);
        }
        this.KG = bdVar;
        setResult(0);
        Intent intent = getIntent();
        int iH = intent != null ? c.H(intent, "appWidgetId", 0) : 0;
        if (iH == 0) {
            mVarC = null;
        } else {
            try {
                mVarC = new c6(this).C(iH);
            } catch (IllegalArgumentException unused) {
                mVarC = null;
            }
        }
        if (mVarC == null) {
            c2 c2Var2 = n4.P;
            c2.K(this);
            finish();
            return;
        }
        if (bundle == null) {
            List listT = p52.v.T("widget_analytics", "config_viewed");
            try {
                c68.m.H((b1) this.K5.getValue(), new wv((byte) 2));
            } catch (CancellationException e) {
                throw e;
            } catch (Exception e14) {
                dp.C8(listT, z.CG, ss.N("Widget analytics failed (config_viewed) (", i3.b.B4(e14), ")"), e14, false, bb.CF, null, 168);
            }
        }
        h7 h7Var = js.CH;
        d3 d3Var = (d3) this.K6.getValue();
        h7Var.getClass();
        k90.b.C.getClass();
        js jsVar = g21.p.C(d3Var, k90.b.J()) ? js.RESPONSIVE : js.FIXED;
        gd gdVar = gd.F;
        gd gdVarS = c4.S((k3) this.K7.getValue());
        Resources resources = getResources();
        resources.getClass();
        b9.BF(c0.G(this), null, 0, new k88.bj(this, mVarC, jsVar, gdVarS, jsVar.name() + ":" + new TreeMap(gdVarS.B), jsVar.ordinal() != 0 ? resources.getInteger(R.integer._0_resource_name_obfuscated_res_0x7f0c0009) : 4, iH), 3);
    }

    @Override // com.anthropic.claude.ui.composeactivity.b, b6.s, p4.f, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bd bdVar = this.KG;
        if (bdVar != null) {
            List list = bdVar.C;
            ArrayList arrayList = new ArrayList(b3.B5(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((fc) it.next()).name());
            }
            bundle.putStringArray("shown_seed", (String[]) arrayList.toArray(new String[0]));
            bundle.putString("shown_seed_screen_key", bdVar.B);
        }
    }
}
