package j82;

import android.os.Handler;
import android.os.Looper;
import d09.sd;
import j18.b34;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class fm implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ fp CG;

    public /* synthetic */ fm(fp fpVar, byte b) {
        this.CF = b;
        this.CG = fpVar;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        fp fpVar = this.CG;
        switch (b) {
            case 0:
                new Handler(Looper.getMainLooper()).post(new h94.bv(fpVar, (p80.n) obj, (byte) 22));
                return b2Var;
            case 1:
                new Handler(Looper.getMainLooper()).post(new h94.bv(fpVar, (sd) obj, (byte) 23));
                return b2Var;
            default:
                g73.b bVar = fpVar.B;
                b34 b34Var = fpVar.L;
                LinkedHashSet linkedHashSet = fpVar.M;
                i52.f fVar = fpVar.C;
                d2 d2Var = new d2(bVar, b34Var, linkedHashSet, fVar);
                List list = (List) ((l01.bd) obj).B.D().G("ProviderScreensInAnActivity", new q13.g(q13.c5.B, (byte) 0));
                if (list != null) {
                    String str = (String) p52.b2.C3(list);
                    if (str != null) {
                        d2Var.CJ = str;
                    }
                    String str2 = (String) p52.b2.C4(list, 1);
                    if (str2 != null) {
                        LinkedHashMap linkedHashMap = i52.c.B;
                        i52.c.B.put(str2, p90.b9.B5(fVar.J.CF.CF));
                    } else {
                        str2 = null;
                    }
                    d2Var.CK = str2;
                }
                return d2Var;
        }
    }
}
