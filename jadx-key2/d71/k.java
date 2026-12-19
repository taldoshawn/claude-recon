package d71;

import android.webkit.ValueCallback;

/* JADX INFO: loaded from: classes3.dex */
public final class k implements ValueCallback {
    public final /* synthetic */ byte B;
    public final /* synthetic */ p90.s C;

    public /* synthetic */ k(p90.s sVar, byte b) {
        this.B = b;
        this.C = sVar;
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        byte b = this.B;
        p90.s sVar = this.C;
        switch (b) {
            case 0:
                sVar.resumeWith(Boolean.valueOf(p70.q.H((String) obj, "true")));
                break;
            case 1:
                if (sVar.W() instanceof p90.ct) {
                    sVar.resumeWith(p51.b2.B);
                }
                break;
            case 2:
                String str = (String) obj;
                if (sVar.W() instanceof p90.ct) {
                    if (str == null) {
                        str = "null";
                    }
                    sVar.resumeWith(str);
                }
                break;
            default:
                sVar.resumeWith((String) obj);
                break;
        }
    }
}
