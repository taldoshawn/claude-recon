package f47;

import j77.f5;
import java.io.IOException;
import java.net.ProxySelector;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import javax.net.SocketFactory;
import m90.kb;
import q20.bw;
import q20.bx;

/* JADX INFO: loaded from: classes5.dex */
public final class w implements q20.bh {
    public final /* synthetic */ byte B;
    public final Object C;

    public /* synthetic */ w(Object obj, byte b) {
        this.B = b;
        this.C = obj;
    }

    @Override // q20.bh
    public final bx intercept(q20.bg bgVar) throws IOException {
        q20.b4 b4Var;
        SocketFactory socketFactory;
        switch (this.B) {
            case 0:
                q27.j jVar = (q27.j) bgVar;
                AtomicReference atomicReference = jVar.B.K9;
                q20.br brVar = jVar.G;
                if (!i13.bs.D(g04.b.T(brVar), (q20.bf) this.C)) {
                    p70.h hVarB = p70.b8.B(v.class);
                    v vVar = null;
                    while (true) {
                        q21.d dVar = (q21.d) atomicReference.get();
                        if (dVar.B(hVarB) == null) {
                            if (vVar == null) {
                                vVar = v.B;
                            }
                            q21.d dVarC = dVar.C(hVarB, vVar);
                            while (true) {
                                if (!atomicReference.compareAndSet(dVar, dVarC)) {
                                    if (atomicReference.get() != dVar) {
                                    }
                                }
                            }
                        }
                    }
                }
                p70.h hVarB2 = p70.b8.B(v.class);
                if (kb.T(hVarB2).cast(((q21.d) atomicReference.get()).B(hVarB2)) == null) {
                    return jVar.C(brVar);
                }
                Set setD = brVar.D.D();
                ArrayList arrayList = new ArrayList();
                for (Object obj : setD) {
                    if (!c68.p.B0((String) obj, Locale.ROOT, b.B)) {
                        arrayList.add(obj);
                    }
                }
                q20.bq bqVarB = brVar.B();
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    bqVarB.F((String) obj2);
                }
                bw bwVarJ = jVar.C(new q20.br(bqVarB)).J();
                bwVarJ.H.F("Set-Cookie");
                return bwVarJ.B();
            case 1:
                q27.j jVar2 = (q27.j) bgVar;
                q20.br brVar2 = jVar2.G;
                String str = f78.bd.D(brVar2.D.B("Cookie")) ? (String) ((p69.b) this.C).invoke() : null;
                if (str == null) {
                    return jVar2.C(brVar2);
                }
                q20.bq bqVarB2 = brVar2.B();
                bqVarB2.D.G("X-Trusted-Device-Token", str);
                bw bwVarJ2 = jVar2.C(new q20.br(bqVarB2)).J();
                bwVarJ2.B = brVar2;
                return bwVarJ2.B();
            case 2:
                q27.j jVar3 = (q27.j) bgVar;
                q20.br brVar3 = jVar3.G;
                ((com.anthropic.claude.madewidget.scriptapi.c) this.C).B(brVar3.B.F);
                return jVar3.C(brVar3);
            case 3:
                l31.k kVar = (l31.k) ((q27.j) bgVar).B.CG.C(l31.k.class);
                if (kVar != null) {
                    kVar.F.CF = l31.c.CH;
                }
                return ((q20.bh) this.C).intercept(bgVar);
            default:
                q27.j jVar4 = (q27.j) bgVar;
                q20.br brVar4 = jVar4.G;
                l31.k kVar2 = (l31.k) jVar4.B.CG.C(l31.k.class);
                if (kVar2 == null) {
                    IOException iOException = new IOException("This client is for the voice transport's own dials.");
                    f5.C5(iOException, "A call without the voice transport's tag was made on its client", 0, null, null, 124);
                    throw iOException;
                }
                if (brVar4.C(l31.k.class) != kVar2 || !p70.q.H(brVar4.B.B, kVar2.B.B) || !p70.q.H(brVar4.B.F, kVar2.B.F) || brVar4.B.G != kVar2.B.G) {
                    kVar2.F.CF = new l31.b();
                    p99.d.B7("An interceptor of the host's OkHttpClient changed the scheme, host or port of the voice connection's address, or built its request anew. Nothing was dialled. Hand over a client whose interceptors change only the path, the query or the headers of that request.");
                    return null;
                }
                kVar2.F.CF = l31.d.CH;
                l31.x.B(jVar4.B);
                q20.q qVar = ((l31.s) this.C).K().J;
                if (jVar4.F != null) {
                    p99.d.Q("authenticator can't be adjusted in a network interceptor");
                    return null;
                }
                q27.j jVarB = q27.j.B(jVar4, 0, null, null, 0, 0, 0, qVar, null, null, null, null, null, null, null, 2097087);
                q20.z zVar = ((l31.s) this.C).K().M;
                if (jVarB.F != null) {
                    p99.d.Q("cookieJar can't be adjusted in a network interceptor");
                    return null;
                }
                q27.j jVarB2 = q27.j.B(jVarB, 0, null, null, 0, 0, 0, null, null, null, zVar, null, null, null, null, 2096127);
                ((l31.s) this.C).K().getClass();
                if (jVarB2.F != null) {
                    p99.d.Q("cache can't be adjusted in a network interceptor");
                    return null;
                }
                q27.j jVarB3 = q27.j.B(jVarB2, 0, null, null, 0, 0, 0, null, null, null, null, null, null, null, null, 2097023);
                ((l31.s) this.C).K().getClass();
                if (jVarB3.F != null) {
                    p99.d.Q("proxy can't be adjusted in a network interceptor");
                    return null;
                }
                q27.j jVarB4 = q27.j.B(jVarB3, 0, null, null, 0, 0, 0, null, null, null, null, null, null, null, null, 2088959);
                ProxySelector proxySelector = ((l31.s) this.C).K().P;
                if (jVarB4.F != null) {
                    p99.d.Q("proxySelector can't be adjusted in a network interceptor");
                    return null;
                }
                q27.j jVarB5 = q27.j.B(jVarB4, 0, null, null, 0, 0, 0, null, null, null, null, null, null, proxySelector, null, 2064383);
                q20.c cVar = ((l31.s) this.C).K().Q;
                if (jVarB5.F != null) {
                    p99.d.Q("proxyAuthenticator can't be adjusted in a network interceptor");
                    return null;
                }
                q27.j jVarB6 = q27.j.B(jVarB5, 0, null, null, 0, 0, 0, null, null, null, null, null, cVar, null, null, 2080767);
                if (kVar2.D) {
                    b4Var = l31.n.C;
                } else {
                    b4Var = kVar2.G;
                    if (b4Var == null) {
                        b4Var = ((l31.s) this.C).K().N;
                    }
                }
                if (jVarB6.F != null) {
                    p99.d.Q("dns can't be adjusted in a network interceptor");
                    return null;
                }
                q27.j jVarB7 = q27.j.B(jVarB6, 0, null, null, 0, 0, 0, null, null, null, null, b4Var, null, null, null, 2095103);
                if (kVar2.D) {
                    socketFactory = l31.q.D;
                } else {
                    l31.w wVar = kVar2.G;
                    if (wVar == null || (socketFactory = wVar.F) == null) {
                        socketFactory = ((l31.s) this.C).K().R;
                    }
                }
                if (jVarB7.F != null) {
                    p99.d.Q("socketFactory can't be adjusted in a network interceptor");
                    return null;
                }
                q27.j jVarB8 = q27.j.B(jVarB7, 0, null, null, 0, 0, 0, null, null, null, null, null, null, null, socketFactory, 1966079);
                l31.w wVar2 = kVar2.G;
                if (wVar2 != null) {
                    q20.s sVar = wVar2.D;
                    if (jVarB8.F != null) {
                        p99.d.Q("connectionPool can't be adjusted in a network interceptor");
                        return null;
                    }
                    jVarB8 = q27.j.B(jVarB8, 0, null, null, 0, 0, 0, null, null, sVar, null, null, null, null, null, 2096639);
                }
                int i24 = ((l31.s) this.C).K().B2;
                if (jVarB8.F != null) {
                    p99.d.Q("Timeouts can't be adjusted in a network interceptor");
                    return null;
                }
                q27.j jVarF = q27.j.B(jVarB8, 0, null, null, q21.l.C("connectTimeout", i24, TimeUnit.MILLISECONDS), 0, 0, null, null, null, null, null, null, null, null, 2097143).D(((l31.s) this.C).K().B3).F(((l31.s) this.C).K().B4);
                try {
                    q20.bq bqVarB3 = brVar4.B();
                    Iterator it = kVar2.C.iterator();
                    while (true) {
                        p52.d dVar2 = (p52.d) it;
                        if (!dVar2.hasNext()) {
                            try {
                                bx bxVarC = jVarF.C(new q20.br(bqVarB3));
                                l33.b3 b3Var = new l33.b3(bxVarC.CJ, j78.bx.C3(bxVarC));
                                if (b3Var.B() == null) {
                                    b3Var = null;
                                }
                                if (b3Var != null) {
                                    kVar2.F.CF = new l31.f(b3Var);
                                }
                                bw bwVarJ3 = bxVarC.J();
                                bwVarJ3.B = brVar4;
                                bx bxVar = bxVarC.CP;
                                bx bxVarB = null;
                                if (bxVar != null) {
                                    bw bwVarJ4 = bxVar.J();
                                    bwVarJ4.B = brVar4;
                                    bxVarB = bwVarJ4.B();
                                }
                                bw.C(bxVarB, "networkResponse");
                                bwVarJ3.L = bxVarB;
                                bwVarJ3.N = null;
                                return bwVarJ3.B();
                            } catch (SecurityException e) {
                                UnknownHostException unknownHostException = new UnknownHostException("The system keeps the app off the network.");
                                unknownHostException.initCause(e);
                                throw unknownHostException;
                            }
                        }
                        p51.k kVar3 = (p51.k) dVar2.next();
                        bqVarB3.C((String) kVar3.CF, (String) kVar3.CG);
                    }
                } catch (IOException e14) {
                    kVar2.F.CF = l31.c.CH;
                    throw e14;
                }
                break;
        }
    }
}
