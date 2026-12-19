package j10;

import j18.d09;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public abstract class c {
    public static final q14.w B = m90.kq.B(q14.c.F, new j01.bq((byte) 24));

    public static final ArrayList B(q14.c cVar, q14.b4 b4Var) {
        List<j0> list = ((hz) q15.b1.B0(cVar, b4Var, g51.p.B(hz.class), null)).B;
        ArrayList arrayList = new ArrayList(p52.b3.B5(list, 10));
        for (j0 j0Var : list) {
            String str = j0Var.B;
            Long lValueOf = Long.valueOf(j0Var.C);
            boolean z = j0Var.D;
            String str2 = j0Var.F;
            String str3 = j0Var.G;
            if (str3 == null) {
                str3 = null;
            } else if (!j78.cf.BS(str3) && f89.p.F) {
                c92.h hVar = c92.k.B;
                c92.k.B(c92.j.CJ, "SendUserMessageResultAttachment.file_uuid", null);
                str3 = null;
            }
            arrayList.add(new b(str, lValueOf, z, str2, str3, j0Var.H instanceof q14.b4, j0Var.J, j0Var.K, false, 544));
        }
        return arrayList;
    }

    public static final boolean C(b bVar) {
        return bVar.D || g25.b4.G(bVar.getFileName());
    }

    public static final b D(d09 d09Var) {
        String str = d09Var.C;
        boolean z = d09Var.D;
        String str2 = d09Var.B;
        if (str2.length() == 0) {
            str2 = null;
        }
        return new b(str, (Long) null, z, (String) null, str2, false, (Integer) null, (Integer) null, d09Var.K0, 458);
    }
}
