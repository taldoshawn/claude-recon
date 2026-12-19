package d37;

import android.os.Build;

/* JADX INFO: loaded from: classes2.dex */
public final class dz implements d38.v {
    public static final dz CF = new dz();
    public static boolean CG;

    @Override // d38.v
    public final void C(g21.k kVar) {
        if (Build.VERSION.SDK_INT <= 37) {
            if (!CG || kVar.J()) {
                CG = true;
                q.C.getClass();
                if (g21.p.C(kVar, q.C0())) {
                    System.setProperty("jdk.tls.namedGroups", "X25519MLKEM768,secp384r1,secp256r1,x25519");
                } else {
                    System.clearProperty("jdk.tls.namedGroups");
                }
            }
        }
    }
}
