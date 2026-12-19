package com.anthropic.claude.networking.refusedcas;

import i26.c;
import i26.d;
import i26.f;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import p51.h;
import p52.b9;
import p69.j;

/* JADX INFO: loaded from: classes2.dex */
public final class b {
    public final j B;
    public final c C;
    public final h D;
    public final boolean F;
    public final boolean G;

    public b(j jVar, c cVar, h hVar, int i) {
        hVar = (i & 4) != 0 ? f.B : hVar;
        boolean z = (i & 8) == 0;
        boolean z8 = (i & 16) == 0;
        this.B = jVar;
        this.C = cVar;
        this.D = hVar;
        this.F = z;
        this.G = z8;
    }

    public final void B(String str, p69.b bVar) throws Throwable {
        boolean z;
        i26.b bVarC;
        c cVar = this.C;
        try {
            bVarC = C(bVar, str);
            z = true;
        } catch (Throwable th) {
            f.C(th);
            try {
                cVar.J(th);
            } catch (Throwable th2) {
                f.C(th2);
            }
            z = false;
            bVarC = null;
        }
        if (!z && this.F) {
            throw new SSLPeerUnverifiedException("Gave up the connection: the server's certificate chain could not be checked");
        }
        if (bVarC == null) {
            return;
        }
        try {
            cVar.B6(bVarC.B, bVarC.C, str);
        } catch (Throwable th3) {
            f.C(th3);
        }
        throw new RefusedCaException(bVarC.B);
    }

    public final i26.b C(p69.b bVar, String str) throws Throwable {
        String str2;
        String str3;
        Iterable iterable;
        String str4;
        String str5;
        d dVar = (d) this.D.getValue();
        Object[] objArr = (Object[]) bVar.invoke();
        ArrayList arrayList = new ArrayList();
        for (Object obj : objArr) {
            if (obj instanceof X509Certificate) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        int i = 0;
        do {
            str2 = null;
            if (i >= size) {
                break;
            }
            Object obj2 = arrayList.get(i);
            i++;
            try {
                String strB = f.B((X509Certificate) obj2);
                str2 = strB != null ? (String) dVar.B.get(strB) : null;
            } catch (Exception unused) {
            }
        } while (str2 == null);
        if (str2 != null) {
            return new i26.b(str2, "sent_key");
        }
        int size2 = arrayList.size();
        int i24 = 0;
        do {
            str3 = null;
            if (i24 >= size2) {
                break;
            }
            Object obj3 = arrayList.get(i24);
            i24++;
            try {
                str3 = (String) dVar.C.get(((X509Certificate) obj3).getIssuerX500Principal());
            } catch (Exception unused2) {
                str3 = null;
            }
        } while (str3 == null);
        if (str3 != null) {
            return new i26.b(str3, "issuer_name");
        }
        c cVar = this.C;
        try {
            iterable = (List) this.B.invoke(arrayList, str);
        } catch (Throwable th) {
            f.C(th);
            if (this.F && (this.G || !(th instanceof CertificateException))) {
                throw th;
            }
            try {
                cVar.B5(th);
            } catch (Throwable th2) {
                f.C(th2);
            }
            iterable = b9.CF;
        }
        Iterator it = iterable.iterator();
        do {
            str4 = null;
            if (!it.hasNext()) {
                break;
            }
            try {
                String strB2 = f.B((X509Certificate) it.next());
                str4 = strB2 != null ? (String) dVar.B.get(strB2) : null;
            } catch (Exception unused3) {
            }
        } while (str4 == null);
        if (str4 != null) {
            return new i26.b(str4, "built_key");
        }
        Iterator it2 = iterable.iterator();
        do {
            str5 = null;
            if (!it2.hasNext()) {
                break;
            }
            try {
                str5 = (String) dVar.C.get(((X509Certificate) it2.next()).getIssuerX500Principal());
            } catch (Exception unused4) {
                str5 = null;
            }
        } while (str5 == null);
        if (str5 != null) {
            return new i26.b(str5, "built_issuer");
        }
        return null;
    }
}
