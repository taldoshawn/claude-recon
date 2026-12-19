package d37;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d5 implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Activity CG;

    public /* synthetic */ d5(Activity activity, byte b) {
        this.CF = b;
        this.CG = activity;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        Object lVar;
        byte b = this.CF;
        Activity activity = this.CG;
        switch (b) {
            case 0:
                d3 d3Var = (d3) obj;
                Intent intentPutExtra = new Intent("android.intent.action.SEND").putExtra("android.intent.extra.EMAIL", new String[]{d3Var.B}).putExtra("android.intent.extra.SUBJECT", d3Var.C).putExtra("android.intent.extra.TEXT", d3Var.D);
                intentPutExtra.getClass();
                intentPutExtra.setSelector(new Intent("android.intent.action.SENDTO", Uri.parse("mailto:")));
                boolean z = false;
                if (activity != null) {
                    try {
                        activity.startActivity(intentPutExtra);
                        lVar = p51.b2.B;
                    } catch (Throwable th) {
                        lVar = new p51.l(th);
                    }
                    if (!(lVar instanceof p51.l)) {
                        z = true;
                    }
                    break;
                }
                return Boolean.valueOf(z);
            case 1:
                activity.setRequestedOrientation(12);
                return new ds((b00.x) obj, activity, (byte) 0);
            default:
                WeakReference weakReference = (WeakReference) obj;
                boolean z8 = true;
                if (weakReference.get() != null && !p70.q.H(weakReference.get(), activity)) {
                    z8 = false;
                }
                return Boolean.valueOf(z8);
        }
    }
}
