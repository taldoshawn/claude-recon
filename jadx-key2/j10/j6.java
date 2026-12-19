package j10;

import android.content.Context;
import android.util.Log;
import androidx.datastore.core.CorruptionException;
import io.sentry.SentryOptions;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class j6 implements j5, b67.f, f3.d, io.sentry.metrics.c, m08.d, m19.m, m88.b, t1.c {
    public final /* synthetic */ byte CF;

    public /* synthetic */ j6(byte b) {
        this.CF = b;
    }

    public static Set L(List list, List list2) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            ArrayList arrayList2 = new ArrayList(p52.b3.B5(list2, 10));
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(new c01.b(iIntValue, ((Number) it2.next()).intValue()));
            }
            p52.b7.BB(arrayList, arrayList2);
        }
        return p52.b2.DZ(arrayList);
    }

    public static String M(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            byte[] bytes = str.getBytes(p79.c.B);
            bytes.getClass();
            messageDigest.update(bytes);
            byte[] bArrDigest = messageDigest.digest();
            bArrDigest.getClass();
            return p52.t.CF(bArrDigest, "", new l98.b((byte) 5), 30);
        } catch (NoSuchAlgorithmException e) {
            l90.c.C(m23.d.B, 5, l90.d.CF, new l01.bh((byte) 29), e, false, null, 48);
            return null;
        }
    }

    private final void N(Context context) {
    }

    private final void P(Context context) {
    }

    @Override // io.sentry.metrics.c
    /* JADX INFO: renamed from: B */
    public io.sentry.metrics.b mo7B(SentryOptions sentryOptions, io.sentry.gf gfVar) {
        return new m06.d(sentryOptions, gfVar);
    }

    @Override // m08.d, m19.m
    public void C(Context context) {
        byte b = this.CF;
    }

    @Override // m88.b
    public boolean D(m88.c cVar) {
        return false;
    }

    @Override // f3.d
    public float F(long j, o6.d dVar) {
        return 0.0f;
    }

    @Override // m08.d
    public void G(Context context) {
    }

    @Override // t1.c
    public Object H(CorruptionException corruptionException) throws CorruptionException {
        throw corruptionException;
    }

    @Override // m19.m
    public m19.l J() {
        return new m19.l();
    }

    @Override // m08.d
    public l91.g K() {
        return new l91.g(0, null, null, null, null, null, null, 127);
    }

    @Override // b67.f
    public void R(int i, Object obj) {
        String str;
        switch (i) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i == 6 || i == 7 || i == 8) {
            Log.e("ProfileInstaller", str, (Throwable) obj);
        }
    }

    public String toString() {
        switch (this.CF) {
            case 3:
                return "ZeroCornerSize";
            default:
                return super.toString();
        }
    }
}
