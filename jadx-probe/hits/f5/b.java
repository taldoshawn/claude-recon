package f5;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import d5.t;
import d54.fs;
import d71.r0;
import f04.fh;
import f45.bc_;
import java.util.List;
import n4.br;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b {
    public static final bc_ B = new bc_((byte) 27);
    public static final fs C = new fs((byte) 6);

    public static final void B(f6.b bVar, Context context, boolean z, CharSequence charSequence, long j) {
        if (!t.D || br.F(j) || charSequence.length() == 0) {
            return;
        }
        PackageManager packageManager = context.getPackageManager();
        List list = (List) B.invoke(context);
        if (list.isEmpty()) {
            return;
        }
        bVar.B();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ResolveInfo resolveInfo = (ResolveInfo) list.get(i);
            fh.BK(bVar, new f7.b(i), resolveInfo.loadLabel(packageManager).toString(), 0, new r0(context, resolveInfo, z, charSequence, j));
        }
        bVar.B();
    }
}
