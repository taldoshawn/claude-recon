package q21;

import dalvik.annotation.optimization.NeverInline;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import okhttp3.OkHttpClient;
import p52.b9;
import p52.t;
import p70.q;
import p79.x;
import q20.bc_;
import q20.bf;
import q20.bx;
import q41.bq;
import q41.n;
import q41.p;

/* JADX INFO: loaded from: classes2.dex */
public abstract class l {
    public static final TimeZone B;
    public static final String C;

    static {
        TimeZone timeZone = TimeZone.getTimeZone("GMT");
        timeZone.getClass();
        B = timeZone;
        C = x.DH(x.DF(OkHttpClient.class.getName(), "okhttp3."), "Client");
    }

    public static final boolean B(bf bfVar, bf bfVar2) {
        return q.H(bfVar.F, bfVar2.F) && bfVar.G == bfVar2.G && q.H(bfVar.B, bfVar2.B);
    }

    public static final int C(String str, long j, TimeUnit timeUnit) {
        if (j < 0) {
            p99.d.L(str.concat(" < 0"));
            return 0;
        }
        long millis = timeUnit.toMillis(j);
        if (millis > 2147483647L) {
            p99.d.B5(str.concat(" too large"));
            return 0;
        }
        if (millis != 0 || j <= 0) {
            return (int) millis;
        }
        p99.d.B5(str.concat(" too small"));
        return 0;
    }

    public static final int D(long j) {
        if (p80.j.Z(j)) {
            p99.d.L("duration < 0");
            return 0;
        }
        long jP = p80.j.P(j);
        if (jP > 2147483647L) {
            p99.d.B5("duration too large");
            return 0;
        }
        if (jP != 0 || !p80.j.B0(j)) {
            return (int) jP;
        }
        p99.d.B5("duration too small");
        return 0;
    }

    @NeverInline
    public static final void F(Socket socket) {
        try {
            socket.close();
        } catch (AssertionError e) {
            throw e;
        } catch (RuntimeException e14) {
            if (!q.H(e14.getMessage(), "bio == null")) {
                throw e14;
            }
        } catch (Exception unused) {
        }
    }

    @NeverInline
    public static final String G(String str, Object... objArr) {
        Locale locale = Locale.US;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        return String.format(locale, str, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
    }

    public static final long H(bx bxVar) {
        String strB = bxVar.CL.B("Content-Length");
        if (strB == null) {
            return -1L;
        }
        byte[] bArr = j.B;
        try {
            return Long.parseLong(strB);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    public static final Charset J(n nVar, Charset charset) {
        int iC1 = nVar.C1(j.C);
        if (iC1 == -1) {
            return charset;
        }
        if (iC1 == 0) {
            return p79.c.B;
        }
        if (iC1 == 1) {
            return p79.c.C;
        }
        if (iC1 == 2) {
            Charset charset2 = p79.c.B;
            Charset charset3 = p79.c.G;
            if (charset3 != null) {
                return charset3;
            }
            Charset charsetForName = Charset.forName("UTF-32LE");
            charsetForName.getClass();
            p79.c.G = charsetForName;
            return charsetForName;
        }
        if (iC1 == 3) {
            return p79.c.D;
        }
        if (iC1 != 4) {
            throw new AssertionError();
        }
        Charset charset4 = p79.c.B;
        Charset charset5 = p79.c.H;
        if (charset5 != null) {
            return charset5;
        }
        Charset charsetForName2 = Charset.forName("UTF-32BE");
        charsetForName2.getClass();
        p79.c.H = charsetForName2;
        return charsetForName2;
    }

    public static final boolean K(bq bqVar, int i) {
        long jNanoTime = System.nanoTime();
        long jG = bqVar.T().J() ? bqVar.T().G() - jNanoTime : Long.MAX_VALUE;
        bqVar.T().H(Math.min(jG, TimeUnit.MILLISECONDS.toNanos(i)) + jNanoTime);
        try {
            q41.l lVar = new q41.l();
            while (bqVar.CC(lVar, 8192L) != -1) {
                lVar.F();
            }
            if (jG == Long.MAX_VALUE) {
                bqVar.T().D();
                return true;
            }
            bqVar.T().H(jNanoTime + jG);
            return true;
        } catch (InterruptedIOException unused) {
            if (jG == Long.MAX_VALUE) {
                bqVar.T().D();
                return false;
            }
            bqVar.T().H(jNanoTime + jG);
            return false;
        } catch (Throwable th) {
            if (jG == Long.MAX_VALUE) {
                bqVar.T().D();
            } else {
                bqVar.T().H(jNanoTime + jG);
            }
            throw th;
        }
    }

    public static final bc_ L(List list) {
        ArrayList arrayList = new ArrayList(20);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            q29.c cVar = (q29.c) it.next();
            p pVar = cVar.B;
            p pVar2 = cVar.C;
            String strB3 = pVar.B3();
            String strB4 = pVar2.B3();
            arrayList.add(strB3);
            arrayList.add(x.FG(strB4).toString());
        }
        return new bc_((String[]) arrayList.toArray(new String[0]));
    }

    public static final String M(bf bfVar, boolean z) {
        int i = bfVar.G;
        String strP = bfVar.F;
        if (x.CF(strP, ":", false)) {
            strP = z7.d.P("[", ']', strP);
        }
        if (!z) {
            String str = bfVar.B;
            int i24 = 80;
            if (!str.equals("http")) {
                i24 = -1;
                if (str.equals("https")) {
                    i24 = 443;
                }
            }
            if (i == i24) {
                return strP;
            }
        }
        return strP + ':' + i;
    }

    public static final List N(List list) {
        if (list.isEmpty()) {
            return b9.CF;
        }
        if (list.size() == 1) {
            List listSingletonList = Collections.singletonList(list.get(0));
            listSingletonList.getClass();
            return listSingletonList;
        }
        Object[] array = list.toArray();
        array.getClass();
        List listUnmodifiableList = Collections.unmodifiableList(t.B5(array));
        listUnmodifiableList.getClass();
        return listUnmodifiableList;
    }

    public static final List P(Object[] objArr) {
        if (objArr == null || objArr.length == 0) {
            return b9.CF;
        }
        if (objArr.length == 1) {
            List listSingletonList = Collections.singletonList(objArr[0]);
            listSingletonList.getClass();
            return listSingletonList;
        }
        List listUnmodifiableList = Collections.unmodifiableList(t.B5((Object[]) objArr.clone()));
        listUnmodifiableList.getClass();
        return listUnmodifiableList;
    }
}
