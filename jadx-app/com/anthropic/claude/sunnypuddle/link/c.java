package com.anthropic.claude.sunnypuddle.link;

import android.content.ActivityNotFoundException;
import d09.sg;
import j82.d0;
import j82.d2;
import j82.fp;
import j82.g8;
import java.util.Set;
import l79.k;
import p52.b2;
import p69.l;
import p70.n;
import p70.q;
import p80.j;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c extends n implements l {
    public final Boolean B(String str, String str2, j jVar, boolean z) throws Exception {
        d2 d2Var = (d2) this.receiver;
        String str3 = d2Var.CK;
        String str4 = d2Var.CL;
        d2Var.CK = str2;
        d2Var.CL = null;
        Set set = d2Var.CG;
        set.add(str2);
        d2Var.CH.Q = new k(str2, jVar, z, (byte) 24);
        boolean z8 = true;
        try {
            c0.j jVar2 = ((d0) b2.CC(d2Var.CN)).G;
            if (jVar2 == null) {
                q.M("launcher");
                throw null;
            }
            jVar2.B(new sg(str), null);
            if (z8) {
                fp fpVar = (fp) d2Var.CF.CG;
                if (fpVar.J) {
                    fpVar.K = d2Var;
                }
            } else {
                set.remove(str2);
                d2Var.CK = str3;
                d2Var.CL = str4;
            }
            return Boolean.valueOf(z8);
        } catch (ActivityNotFoundException unused) {
            d2.B(1, null);
            z8 = false;
        } catch (NotSent e) {
            d2.B(e.CF, e.CG);
            z8 = false;
        }
    }

    @Override // p69.l
    public final /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        return B(((sg) obj).B, ((g8) obj2).B, (j) obj3, ((Boolean) obj4).booleanValue());
    }
}
