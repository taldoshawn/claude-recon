package k67;

import android.app.Activity;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class cn implements q7.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Activity CG;
    public final /* synthetic */ Object CH;

    public /* synthetic */ cn(c66.h hVar, Activity activity) {
        this.CF = (byte) 2;
        this.CH = hVar;
        this.CG = activity;
    }

    @Override // q7.b
    public final void accept(Object obj) {
        byte b = this.CF;
        Activity activity = this.CG;
        Object obj2 = this.CH;
        switch (b) {
            case 0:
                h9.c6 c6Var = (h9.c6) obj2;
                p4.h hVar = (p4.h) obj;
                if (!activity.isInPictureInPictureMode()) {
                    c6Var.setValue(Boolean.valueOf(hVar.B()));
                }
                break;
            case 1:
                h9.c6 c6Var2 = (h9.c6) obj2;
                if (!((p4.bt) obj).B()) {
                    c6Var2.setValue(Boolean.valueOf(activity.isInMultiWindowMode()));
                }
                break;
            default:
                c66.h hVar2 = (c66.h) obj2;
                boolean zB = ((p4.bt) obj).B();
                LinkedHashSet linkedHashSet = hVar2.CJ;
                if (zB) {
                    linkedHashSet.add(activity);
                } else {
                    linkedHashSet.remove(activity);
                }
                hVar2.B();
                break;
        }
    }

    public /* synthetic */ cn(Activity activity, h9.c6 c6Var, byte b) {
        this.CF = b;
        this.CG = activity;
        this.CH = c6Var;
    }
}
