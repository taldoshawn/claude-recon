package l31;

import com.anthropic.voice.VoiceError;
import d54.ss;
import i13.cx;
import j77.f5;
import java.net.Proxy;
import java.net.URI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.net.SocketFactory;
import l09.ct;
import l09.h3;
import l09.ln;
import l09.lr;
import l19.gn;
import l20.bn;
import l25.dz;
import okhttp3.OkHttpClient;
import p79.b5;
import q20.b4;
import q20.bb;
import q20.bc_;
import q20.bd;
import q20.bf;
import q20.bq;
import q20.br;

/* JADX INFO: loaded from: classes6.dex */
public final class s implements ln, l24.b {
    public final lr B;
    public final OkHttpClient C;
    public final p69.g D;
    public final String F;
    public volatile boolean G;
    public final h3 H;
    public final p51.p J;
    public final AtomicBoolean K;

    public s(lr lrVar, OkHttpClient okHttpClient, int i) {
        okHttpClient = (i & 2) != 0 ? null : okHttpClient;
        cx cxVar = new cx((byte) 9);
        this.B = lrVar;
        this.C = okHttpClient;
        this.D = cxVar;
        if (!p80.j.M(lrVar.B, 0L)) {
            long jW = p80.l.W(1, p80.m.MILLISECONDS);
            long jW2 = p80.l.W(24, p80.m.HOURS);
            long j = lrVar.B;
            if (new p80.j(j).compareTo(new p80.j(jW)) < 0 || new p80.j(j).compareTo(new p80.j(jW2)) > 0) {
                p99.d.B3("closeWait must be zero or between 1 millisecond and 24 hours.");
                throw null;
            }
        }
        this.F = "websocket";
        h3 h3Var = lrVar.C;
        this.H = h3Var == null ? new h3() : h3Var;
        this.J = p51.j.D(new bn(this, (byte) 12));
        this.K = new AtomicBoolean(false);
    }

    @Override // l33.x
    public final boolean B(String str) {
        try {
            if (!L() && this.K.compareAndSet(false, true)) {
                f5.C5(new IllegalStateException(), "A voice call's WebSocket goes by the default network, not by the one that the call chose: the OkHttp client has its own DNS, proxy or socket factory", 2, null, null, 104);
            }
            ArrayList arrayList = new ArrayList(20);
            if (b5.C5(str, "ws:", true)) {
                str = "http:".concat(str.substring(3));
            } else if (b5.C5(str, "wss:", true)) {
                str = "https:".concat(str.substring(4));
            }
            bd bdVar = new bd();
            bdVar.H(null, str);
            bf bfVarC = bdVar.C();
            return M(bfVarC);
        } catch (IllegalArgumentException unused) {
            return false;
        }
    }

    @Override // l09.ln
    public final Object C(ct ctVar, p58.f fVar) {
        return J(ctVar, new dz(this, fVar, (byte) 1));
    }

    @Override // l24.bj
    public final h3 F() {
        return this.H;
    }

    @Override // l33.x
    public final l33.w G(String str, Map map, l33.b1 b1Var, d44.w wVar) {
        bq bqVar;
        int iIntValue;
        OkHttpClient okHttpClient;
        g72.p pVarB = l11.v.B(str, "The address", this.G, "wss://", "by a transport that was handed to a client whose allowCleartextLoopback is true");
        try {
            q21.b bVar = q21.b.B;
            bb bbVar = new bb();
            if (b5.C5(str, "ws:", true)) {
                str = "http:".concat(str.substring(3));
            } else if (b5.C5(str, "wss:", true)) {
                str = "https:".concat(str.substring(4));
            }
            bd bdVar = new bd();
            bdVar.H(null, str);
            bf bfVarC = bdVar.C();
            q21.g.C(bbVar);
            bfVarC.N();
            for (Map.Entry entry : map.entrySet()) {
                String str2 = (String) entry.getKey();
                try {
                    bbVar.G(str2, (String) entry.getValue());
                } catch (IllegalArgumentException unused) {
                    p99.d.B3(ss.N("The header ", str2, " has a name or a value that HTTP does not allow."));
                    return null;
                }
            }
            bc_ bc_VarC = q21.g.C(bbVar);
            boolean zContains = l11.v.D.contains(bfVarC.N().getHost());
            gn gnVar = (gn) wVar.G;
            w wVar2 = null;
            if (gnVar != null) {
                if (!M(bfVarC)) {
                    gnVar = null;
                }
                if (gnVar != null) {
                    this.B.getClass();
                    wVar2 = new w(gnVar);
                }
            }
            c42.w wVar3 = null;
            if (this.C != null) {
                wVar3 = new c42.w();
                wVar3.CF = c.CH;
            }
            l28.n nVar = (l28.n) wVar.F;
            h hVar = nVar != null ? new h(nVar) : null;
            this.H.getClass();
            if (wVar3 == null) {
                bqVar = new bq();
                bqVar.B = bfVarC;
                bqVar.C = "GET";
                bqVar.F = null;
                bqVar.G = bVar;
                bqVar.D = q21.g.F(bc_VarC);
            } else {
                bqVar = new bq();
                bqVar.B = bfVarC;
                if (bc_VarC.B("Sec-WebSocket-Extensions") != null) {
                    p99.d.B3("The header Sec-WebSocket-Extensions is not allowed: OkHttp negotiates the extensions itself.");
                    return null;
                }
                bb bbVarF = q21.g.F(bc_VarC);
                Iterator it = p52.v.T("Upgrade", "Connection", "Sec-WebSocket-Key", "Sec-WebSocket-Version").iterator();
                while (it.hasNext()) {
                    bbVarF.F((String) it.next());
                }
                bqVar.G(k.class, new k(bfVarC, q21.g.C(bbVarF), zContains, wVar3, wVar2));
            }
            if (hVar != null) {
                bqVar.G(h.class, hVar);
            }
            br brVar = new br(bqVar);
            bf bfVar = brVar.B;
            if (bfVar.C.length() == 0 && bfVar.D.length() == 0 && p70.q.H(bfVar.N().getHost(), pVarB.B)) {
                int i = bfVar.G;
                Integer num = pVarB.C;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    String str3 = bfVar.B;
                    iIntValue = 80;
                    if (!str3.equals("http")) {
                        iIntValue = -1;
                        if (str3.equals("https")) {
                            iIntValue = 443;
                        }
                    }
                }
                if (i == iIntValue) {
                    l lVar = new l(b1Var, wVar3, hVar);
                    boolean z = wVar.C;
                    p80.j jVar = (p80.j) wVar.B;
                    this.B.getClass();
                    p80.j jVar2 = (p80.j) wVar.D;
                    if (jVar == null && jVar2 == null && !zContains && !z && wVar2 == null) {
                        okHttpClient = K();
                    } else {
                        q20.bn bnVarC = K().C();
                        if (wVar2 != null) {
                            bnVarC.D(wVar2);
                            bnVarC.H(wVar2.F);
                            bnVarC.C = wVar2.D;
                        }
                        if (jVar != null) {
                            bnVarC.B6 = q21.l.D(jVar.CF);
                        }
                        if (jVar2 != null) {
                            bnVarC.B7 = q21.l.D(jVar2.CF);
                        }
                        if (zContains) {
                            bnVarC.H(q.D);
                        }
                        if (z) {
                            bnVarC.H = false;
                        }
                        okHttpClient = new OkHttpClient(bnVarC);
                    }
                    okHttpClient.getClass();
                    q38.j jVar3 = new q38.j(okHttpClient.B9, brVar, lVar, new Random(), okHttpClient.B5, okHttpClient.B7, okHttpClient.B6);
                    jVar3.F(okHttpClient);
                    return new t(jVar3, lVar);
                }
            }
            p99.d.B3("The address can be read as naming another server than the one that is written.");
            return null;
        } catch (RuntimeException unused2) {
            p99.d.B3("The address is not well formed.");
            return null;
        }
    }

    @Override // l24.bk
    public final void H() {
        this.G = true;
    }

    public final Object J(ct ctVar, dz dzVar) throws VoiceError.Unsupported {
        b3 b3Var;
        Object obj = dzVar.CG;
        if (dzVar.CH) {
            b3Var = (b3) dzVar.CJ;
            try {
                p51.j.F(obj);
                return b3Var;
            } catch (CancellationException e) {
                e = e;
            }
        } else {
            p51.j.F(obj);
            b3Var = new b3();
            try {
                b3Var.B = G(ctVar.B, ctVar.C, b3Var, new d44.w(null, null, null, false, null, 31));
                try {
                    p90.b0 b0Var = b3Var.C;
                    dzVar.CJ = b3Var;
                    dzVar.CH = true;
                    Object objV = b0Var.V(dzVar);
                    p59.b bVar = p59.b.CF;
                    return objV == bVar ? bVar : b3Var;
                } catch (CancellationException e14) {
                    e = e14;
                }
            } catch (IllegalArgumentException e97) {
                String message = e97.getMessage();
                if (message == null) {
                    message = "";
                }
                throw l11.r.C(message);
            }
        }
        l33.w wVar = b3Var.B;
        if (wVar != null) {
            wVar.cancel();
            throw e;
        }
        p70.q.M("socket");
        throw null;
    }

    public final OkHttpClient K() {
        return (OkHttpClient) this.J.getValue();
    }

    public final boolean L() {
        if (K().N != b4.B) {
            return false;
        }
        K().getClass();
        OkHttpClient okHttpClient = this.C;
        if (okHttpClient == null) {
            return true;
        }
        Proxy proxy = Proxy.NO_PROXY;
        return p70.q.H(proxy, proxy) && okHttpClient.R == SocketFactory.getDefault();
    }

    public final boolean M(bf bfVar) {
        if (!L()) {
            return false;
        }
        try {
            URI uriN = bfVar.N();
            if (l11.v.D.contains(uriN.getHost())) {
                return false;
            }
            List<Proxy> listSelect = K().P.select(uriN);
            listSelect.getClass();
            if (listSelect.isEmpty()) {
                return true;
            }
            Iterator<T> it = listSelect.iterator();
            while (it.hasNext()) {
                if (((Proxy) it.next()).type() != Proxy.Type.DIRECT) {
                    return false;
                }
            }
            return true;
        } catch (RuntimeException unused) {
            return false;
        }
    }

    @Override // l09.ln
    public final String getName() {
        return this.F;
    }
}
