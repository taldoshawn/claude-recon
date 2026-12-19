package d37;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class dw {
    public static final h9.b7 B = new h9.b7(new db((byte) 2), (byte) 1);

    public static final i44.d B(h9.m mVar) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CD(2037222174);
        n nVar = (n) g17.b.C(n.class, bfVar);
        g62.c cVar = (g62.c) g17.b.C(g62.c.class, bfVar);
        k56.q.C(0, 1, false, bfVar);
        g21.k kVar = nVar.B;
        k.C.getClass();
        boolean zN = g21.p.N(kVar, k.BL());
        i44.d dVar = i44.c.B;
        if (!zN) {
            bfVar.Z(false);
            return dVar;
        }
        j93.b3 b3Var = j93.b4.B;
        final int iB7 = k3.k.B7(j93.bh.N(j93.b4.B(bfVar)));
        final boolean zN2 = g21.p.N(nVar.B, k.BM());
        final View rootView = ((View) bfVar.Q(m4.bf.H)).getRootView();
        final gf gfVar = (gf) bfVar.Q(B);
        if (gfVar == null) {
            bfVar.CD(-1296621788);
            Object objBV = bfVar.BV();
            if (objBV == h9.l.B) {
                objBV = new gf();
                bfVar.CQ(objBV);
            }
            gfVar = (gf) objBV;
        } else {
            bfVar.CD(-734564224);
        }
        bfVar.Z(false);
        k56.q.B((k56.x) g51.r.C(bfVar, bfVar.N(rootView) | bfVar.N(gfVar) | bfVar.J(iB7) | bfVar.M(zN2), new k56.x() { // from class: d37.dv
            @Override // k56.x
            public final Drawable B(View view) {
                View view2 = rootView;
                gf gfVar2 = gfVar;
                int i = iB7;
                if (view == view2) {
                    if (!zN2) {
                        return new ColorDrawable(i);
                    }
                    gfVar2.getClass();
                    gj gjVar = new gj(view, i, new b72.h(gfVar2, (byte) 13), new b63.b(gfVar2, (byte) 17));
                    gfVar2.C = new WeakReference(gjVar);
                    return gjVar;
                }
                gfVar2.getClass();
                ColorDrawable colorDrawable = new ColorDrawable(i);
                ArrayList arrayList = gfVar2.D;
                p52.b7.BG(arrayList, new d2.w((byte) 6), true);
                arrayList.add(colorDrawable);
                gj gjVar2 = (gj) gfVar2.C.get();
                if (gjVar2 != null) {
                    gjVar2.invalidateSelf();
                }
                return colorDrawable;
            }
        }), cVar, false, false, bfVar, 0, 12);
        if (zN2) {
            dVar = gfVar;
        }
        bfVar.Z(false);
        return dVar;
    }
}
