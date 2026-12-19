package d37;

import android.content.Context;
import com.anthropic.claude.media.player.service.FilePlaybackService;
import com.anthropic.claude.widget.CodeShortcutsWidgetReceiver;
import d54.ss;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes5.dex */
public final class dp extends g51.f implements p69.j {
    public final /* synthetic */ byte CH;
    public final /* synthetic */ Context CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dp(Context context, CodeShortcutsWidgetReceiver codeShortcutsWidgetReceiver) {
        super(2, null);
        this.CH = (byte) 3;
        this.CJ = context;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        switch (this.CH) {
            case 0:
                p51.j.F(obj);
                int i = FilePlaybackService.KF;
                Context context = this.CJ;
                WeakReference weakReference = h02.g.D;
                if ((weakReference != null ? (FilePlaybackService) weakReference.get() : null) == null) {
                    new p4.bp(context).B.cancel(null, 1001);
                }
                return p51.b2.B;
            case 1:
                p51.j.F(obj);
                Context context2 = this.CJ;
                return context2.getApplicationContext().createConfigurationContext(context2.getResources().getConfiguration()).getExternalFilesDirs(null);
            case 2:
                p51.j.F(obj);
                try {
                    return new Integer(o03.j.B(this.CJ.getApplicationContext()));
                } catch (RuntimeException e) {
                    g59.b1 b1Var = g59.b1.B;
                    g59.b1.L(e, "The Maps SDK did not load in the background, so the map loads it on the main thread", g59.z.CG, 8);
                    return p51.b2.B;
                }
            default:
                p51.j.F(obj);
                Context context3 = this.CJ;
                k88.k3 k3Var = (k88.k3) ss.H(k88.k3.class, null);
                k92.c0 c0Var = (k92.c0) ss.H(k92.c0.class, null);
                if (k88.c4.D(context3, k3Var)) {
                    k92.bs bsVar = (k92.bs) c0Var;
                    bsVar.C(true);
                    bsVar.F();
                }
                return p51.b2.B;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dp(Context context, byte b) {
        super(2, null);
        this.CH = b;
        this.CJ = context;
    }
}
