package j82;

import d54.ss;
import j18.b34;
import j18.bf5;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public final class d2 implements l55.c {
    public final b34 CF;
    public final Set CG;
    public final i52.f CH;
    public String CJ;
    public String CK;
    public String CL;
    public l58.n CM;
    public final ArrayList CN = new ArrayList();

    public d2(g73.b bVar, b34 b34Var, LinkedHashSet linkedHashSet, i52.f fVar) {
        this.CF = b34Var;
        this.CG = linkedHashSet;
        this.CH = fVar;
        this.CJ = bVar.B().D();
    }

    public static void B(int i, Throwable th) {
        String str;
        String strB4 = th != null ? i3.b.B4(th) : null;
        List listC0 = p52.t.C0(new String[]{"native_link", "screens_not_started", bf5.D(i), strB4});
        if (i == 1) {
            str = "no activity of this app handles the intent that opens them";
        } else if (i == 2) {
            str = "the intent that was made for them names no activity of this app, or has an action, so it was not sent";
        } else {
            if (i != 3) {
                throw null;
            }
            str = "our code or the provider's library threw an exception or an error while preparing the launch";
        }
        String strN = strB4 != null ? ss.N(" (", strB4, ")") : null;
        if (strN == null) {
            strN = "";
        }
        f04.dp.C8(listC0, g59.z.CH, ss.N("The bank-link provider's screens could not be started: ", str, strN), th, false, null, null, 232);
    }

    @Override // l55.c
    public final void onDestroy() {
        l58.n nVar = this.CM;
        if (nVar != null) {
            nVar.C("ProviderScreensInAnActivity");
        }
        this.CM = null;
        fp fpVar = (fp) this.CF.CG;
        if (fpVar.K == this) {
            fpVar.K = null;
        }
    }
}
