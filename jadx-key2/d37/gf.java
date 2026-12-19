package d37;

import android.graphics.drawable.Drawable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class gf implements i44.d {
    public final h9.cj B = h9.j.BH(null);
    public WeakReference C = new WeakReference(null);
    public final ArrayList D = new ArrayList();

    @Override // i44.d
    public final void B(Object obj, long j, int i, int i24, p69.g gVar) {
        gj gjVar = (gj) this.B.getValue();
        if (gjVar != null) {
            if (!C()) {
                gjVar = null;
            }
            if (gjVar != null) {
                gjVar.B(obj, j, i, i24, gVar);
                gjVar.C().post(new b19.bb(this, gjVar, (byte) 22));
            }
        }
    }

    @Override // i44.d
    public final boolean C() {
        gj gjVar = (gj) this.B.getValue();
        return ((gjVar != null ? gjVar.getCallback() : null) == null || D()) ? false : true;
    }

    public final boolean D() {
        ArrayList arrayList = this.D;
        if (arrayList.isEmpty()) {
            return false;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (((Drawable) obj).getCallback() != null) {
                return true;
            }
        }
        return false;
    }
}
