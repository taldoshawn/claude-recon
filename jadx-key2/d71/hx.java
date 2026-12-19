package d71;

import android.content.SharedPreferences;
import android.net.Uri;
import android.webkit.CookieManager;
import android.webkit.ValueCallback;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class hx implements ValueCallback {
    public final /* synthetic */ byte B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ Object D;

    public /* synthetic */ hx(Object obj, Object obj2, byte b) {
        this.B = b;
        this.C = obj;
        this.D = obj2;
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        byte b = this.B;
        Object obj2 = this.D;
        Object obj3 = this.C;
        switch (b) {
            case 0:
                ((hz) obj3).G.invoke(Boolean.FALSE);
                ((ValueCallback) obj2).onReceiveValue((Uri[]) obj);
                break;
            case 1:
                k84.h8 h8Var = (k84.h8) obj3;
                if (h8Var.B0 == ((b09.b) obj2)) {
                    h8Var.B0("");
                }
                break;
            case 2:
                k84.h8 h8Var2 = (k84.h8) obj3;
                try {
                    h8Var2.L.execute(new k84.h3(h8Var2, (CookieManager) obj2, (byte) 1));
                } catch (LinkageError e) {
                    h8Var2.getClass();
                    k84.h8.X(e);
                    return;
                } catch (RuntimeException e14) {
                    h8Var2.getClass();
                    k84.h8.X(e14);
                    return;
                }
                break;
            case 3:
                SharedPreferences.Editor editorEdit = ((k84.h8) obj3).K().B.edit();
                editorEdit.getClass();
                editorEdit.remove((String) ((io.sentry.config.f) obj2).CH);
                editorEdit.apply();
                break;
            default:
                p70.b5 b5Var = (p70.b5) obj3;
                p69.b bVar = (p69.b) obj2;
                int i = b5Var.CF - 1;
                b5Var.CF = i;
                if (i == 0) {
                    bVar.invoke();
                }
                break;
        }
    }
}
