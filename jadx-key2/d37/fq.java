package d37;

import android.content.SharedPreferences;
import androidx.lifecycle.DefaultLifecycleObserver;

/* JADX INFO: loaded from: classes2.dex */
public abstract class fq implements d38.v, DefaultLifecycleObserver {
    public final i58.q CF;
    public final String CG;
    public final p69.b CH;
    public final p69.b CJ;

    public fq(i58.q qVar, String str, p69.b bVar, p69.b bVar2) {
        this.CF = qVar;
        this.CG = str;
        this.CH = bVar;
        this.CJ = bVar2;
    }

    @Override // d38.v
    public void C(g21.k kVar) {
        if (kVar.J()) {
            boolean zC = g21.p.C(kVar, (g21.n) this.CH.invoke());
            i58.q qVar = this.CF;
            SharedPreferences sharedPreferences = qVar.B;
            String str = this.CG;
            if (zC != sharedPreferences.getBoolean(str, false)) {
                b5.B0(qVar, str, zC);
            }
        }
    }

    public final boolean F(z9.x xVar) {
        if (!this.CF.B.getBoolean(this.CG, false)) {
            return false;
        }
        this.CJ.invoke();
        xVar.B(this);
        return true;
    }

    public void onStart(z9.b4 b4Var) {
        b4Var.getLifecycle().F(this);
        i58.q qVar = this.CF;
        SharedPreferences sharedPreferences = qVar.B;
        String str = this.CG;
        if (sharedPreferences.getBoolean(str, false)) {
            b5.B0(qVar, str, false);
        }
    }
}
