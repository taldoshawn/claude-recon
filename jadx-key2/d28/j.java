package d28;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class j implements q09.d {
    public static final j B = new j();
    public static final q11.g C = g51.p.B(k.class).getDescriptor();

    @Override // q09.c
    public final Object deserialize(q12.f fVar) {
        k kVar = (k) fVar.B2(g51.p.B(k.class));
        List listBX = p52.b2.BX(kVar.B);
        boolean z = kVar.C;
        boolean z8 = kVar.D;
        boolean z10 = kVar.F;
        boolean z11 = kVar.G;
        boolean z12 = kVar.H;
        List list = kVar.B;
        int i = 0;
        if (list == null || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((bg) it.next()) == null && (i = i + 1) < 0) {
                    p52.v.B2();
                    throw null;
                }
            }
        }
        return new b(listBX, z, z8, z10, z11, z12, i);
    }

    @Override // q09.j, q09.c
    public final q11.g getDescriptor() {
        return C;
    }

    @Override // q09.j
    public final void serialize(q12.g gVar, Object obj) {
        b bVar = (b) obj;
        gVar.B7(new k(bVar.B, bVar.C, bVar.D, bVar.F, bVar.G, bVar.H), g51.p.B(k.class));
    }
}
