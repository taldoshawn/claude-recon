package d37;

import android.app.NotificationManager;
import android.content.Context;
import android.content.SharedPreferences;
import d54.bd0;
import d54.q1;
import java.io.IOException;
import java.io.InputStream;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes.dex */
public final class g extends g51.l implements p69.j {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Context CG;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g(Context context, p58.f fVar, byte b) {
        super(2, fVar);
        this.CF = b;
        this.CG = context;
    }

    @Override // p60.b
    public final p58.f create(Object obj, p58.f fVar) {
        switch (this.CF) {
            case 0:
                return new g(this.CG, fVar, (byte) 0);
            case 1:
                return new g(this.CG, fVar, (byte) 1);
            default:
                return new g(this.CG, fVar, (byte) 2);
        }
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) throws IOException {
        switch (this.CF) {
            case 0:
                p51.j.F(obj);
                Context context = this.CG;
                Object obj2 = g42.bd.B;
                synchronized (g42.bd.B) {
                    NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
                    if (notificationManager != null) {
                        g42.b6 b6Var = g42.b6.B;
                        g42.b6.G(context, notificationManager, null);
                    }
                    break;
                }
                return p51.b2.B;
            case 1:
                p51.j.F(obj);
                c63.d dVarB1 = bd0.B1(this.CG);
                SharedPreferences sharedPreferences = (SharedPreferences) dVarB1.CF;
                String string = sharedPreferences.getString("tablet_sized_screen_seen_on", null);
                String str = (String) dVarB1.CG;
                if (!p70.q.H(string, str) && ((Boolean) ((q1) dVarB1.CH).invoke()).booleanValue()) {
                    SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                    editorEdit.getClass();
                    editorEdit.putString("tablet_sized_screen_seen_on", str);
                    editorEdit.apply();
                }
                return p51.b2.B;
            default:
                p51.j.F(obj);
                Context context2 = this.CG;
                h75.g7 g7Var = h75.g7.C;
                if (g7Var == null) {
                    InputStream inputStreamOpenRawResource = context2.getResources().openRawResource(R.raw.login_overview_frames);
                    try {
                        inputStreamOpenRawResource.getClass();
                        byte[] bArrF = p65.b.F(inputStreamOpenRawResource);
                        inputStreamOpenRawResource.close();
                        g7Var = new h75.g7(f89.t.V(bArrF));
                        h75.g7.C = g7Var;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            p65.b.B(inputStreamOpenRawResource, th);
                            throw th2;
                        }
                    }
                }
                return g7Var;
        }
    }
}
