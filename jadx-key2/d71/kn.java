package d71;

import android.view.PointerIcon;
import android.view.View;
import android.view.ViewParent;
import android.view.Window;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class kn implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ View CG;

    public /* synthetic */ kn(View view, byte b) {
        this.CF = b;
        this.CG = view;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        Window window;
        byte b = this.CF;
        View view = this.CG;
        byte b44 = 0;
        switch (b) {
            case 0:
                if (view == null) {
                    return new k8((byte) 1);
                }
                int visibility = view.getVisibility();
                view.performAccessibilityAction(128, null);
                view.setVisibility(4);
                return new kr(view, visibility, (byte) 0);
            case 1:
                ViewParent parent = view.getParent();
                p0.z zVar = !(parent instanceof p0.z) ? null : (p0.z) parent;
                if (zVar != null && (window = zVar.getWindow()) != null) {
                    window.addFlags(131072);
                }
                return new g90.cg((byte) 3);
            case 2:
                int importantForAutofill = view.getImportantForAutofill();
                view.setImportantForAutofill(8);
                return new kr(view, importantForAutofill, (byte) 1);
            case 3:
                WeakHashMap weakHashMap = g90.gt.B;
                g90.gq gqVar = g90.gq.CF;
                weakHashMap.merge(view, 1, new d50.h((byte) 2));
                view.setAccessibilityDataSensitive(1);
                return new g90.gs(view, b44);
            case 4:
                PointerIcon pointerIcon = view.getPointerIcon();
                view.setPointerIcon(null);
                return new f39.j(view, pointerIcon, (byte) 24);
            case 5:
                view.post(new f9.d((p69.b) obj, (byte) 3));
                return p51.b2.B;
            default:
                q8.c cVarF = q8.bc_.F(view);
                if (cVarF != null) {
                    if (cVarF instanceof k61.bz) {
                        cVarF = null;
                    }
                    if (cVarF != null) {
                        k61.bz bzVar = new k61.bz(view, cVarF);
                        q8.bc_.P(view, bzVar);
                        return new h4.b((Object) view, (Object) bzVar, (Object) cVarF, (byte) 17);
                    }
                }
                return new k61.bw();
        }
    }
}
