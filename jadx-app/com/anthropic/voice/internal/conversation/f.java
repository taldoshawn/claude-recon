package com.anthropic.voice.internal.conversation;

import b64.q;
import com.anthropic.voice.internal.support.SilentException;
import d55.p;
import f62.bs;
import i62.bg;
import j77.f5;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import k56.f7;
import k58.dz;
import kotlinx.serialization.json.JsonDecodingException;
import l19.bd6;
import l19.bd7;
import l19.bd8;
import l19.px;
import l19.rw;
import l19.sd;
import l20.dj;
import l28.bf;
import m90.kq;
import p51.b2;
import p51.l;
import p52.b9;
import p52.bc_;
import p69.g;
import p69.j;
import p69.k;
import p70.b8;
import p70.h;
import p79.b5;
import p90.b4;
import p93.cg;
import p93.d1;
import p93.v;
import q14.w;

/* JADX INFO: loaded from: classes6.dex */
public final class f {
    public static final w N;
    public static final q09.f P;
    public final b4 B;
    public final k C;
    public final j D;
    public final d1 F = v.D(b9.CF);
    public final d1 G;
    public final d1 H;
    public final d1 J;
    public final d1 K;
    public final d1 L;
    public final d1 M;

    static {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        HashMap map4 = new HashMap();
        HashMap map5 = new HashMap();
        h hVarB = b8.B(bd6.class);
        d dVar = new d();
        g gVar = (g) map5.get(hVarB);
        if (gVar != null && !gVar.equals(dVar)) {
            bs.J("Default deserializers provider for ", hVarB, " is already registered: ", gVar);
            return;
        }
        map5.put(hVarB, dVar);
        q qVar = new q(map, map2, map3, map4, map5);
        w wVar = l34.b.B;
        N = kq.B(q14.c.F, new rw((Object) qVar, (byte) 16));
        P = new q09.f(b8.B(bd6.class));
    }

    public f(b4 b4Var, dz dzVar, f7 f7Var) {
        this.B = b4Var;
        this.C = dzVar;
        this.D = f7Var;
        Boolean bool = Boolean.FALSE;
        this.G = v.D(bool);
        v.D(bool);
        this.H = v.D(bool);
        this.J = v.D(0);
        this.K = v.D(bc_.CF);
        this.L = v.D(bool);
        this.M = v.D(bool);
        new cg(new bg(this, (byte) 2));
    }

    public final Object B(int i, px pxVar) {
        p51.j.F(pxVar.CG);
        if (!pxVar.CH) {
            p pVar = new p(i, (byte) 5);
            pxVar.CH = true;
            Object objB7 = v.B7(this.K, pVar, pxVar);
            p59.b bVar = p59.b.CF;
            if (objB7 == bVar) {
                return bVar;
            }
        }
        return b2.B;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0077  */
    /* JADX WARN: Code duplicated, block: B:45:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:53:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final void C(dj djVar, int i) {
        sd sdVar;
        String str = djVar.B;
        List<bd8> list = (List) this.F.getValue();
        if (list.isEmpty() || ((Boolean) this.L.getValue()).booleanValue()) {
            return;
        }
        String str2 = "";
        try {
            try {
                try {
                    if (N.B(P, djVar.B) != null) {
                        throw new ClassCastException();
                    }
                } catch (JsonDecodingException e) {
                    Throwable cause = e.getCause();
                    if (cause == null) {
                        throw e;
                    }
                    throw cause;
                    if (str2 != null) {
                        str2 = null;
                    } else {
                        str2 = null;
                    }
                    if (str2 != null) {
                        bf bfVar = l28.bc_.B;
                        l28.bc_.G(new SilentException("It begins with sdk., as the SDK's own types do"), "A type of the server's is shown as sdk.unreadable on Wire.incoming", 2, null, null, 24);
                    }
                    if (str2 == null) {
                        str2 = "sdk.unreadable";
                    } else {
                        if (b5.C5(str2, "sdk.", true)) {
                            str2 = null;
                        }
                        if (str2 == null) {
                            str2 = "sdk.unreadable";
                        }
                    }
                    sdVar = new sd(str2, str, i);
                    for (bd8 bd8Var : list) {
                        synchronized (bd8Var) {
                            p92.k kVar = bd8Var.CK;
                            long j = bd8Var.CJ + 1;
                            bd8Var.CJ = j;
                            kVar.G(new bd7(j, sdVar));
                        }
                    }
                }
            } catch (WireTap$Chosen e14) {
                String str3 = e14.CF;
                if (str3 != null) {
                    str2 = str3;
                }
            }
        } catch (Throwable th) {
            if (!(th instanceof IllegalArgumentException) && !(th instanceof StackOverflowError) && this.G.P(Boolean.FALSE, Boolean.TRUE)) {
                f5.C5(th, "A message of the server could not be named on Wire.incoming", 2, null, null, 120);
            }
            str2 = null;
        }
        if (str2 != null || (djVar.B() instanceof l) || !str2.equals(djVar.C())) {
            str2 = null;
        }
        if (str2 != null && b5.C5(str2, "sdk.", true) && this.H.P(Boolean.FALSE, Boolean.TRUE)) {
            bf bfVar2 = l28.bc_.B;
            l28.bc_.G(new SilentException("It begins with sdk., as the SDK's own types do"), "A type of the server's is shown as sdk.unreadable on Wire.incoming", 2, null, null, 24);
        }
        if (str2 == null) {
            str2 = "sdk.unreadable";
        } else {
            if (b5.C5(str2, "sdk.", true)) {
                str2 = null;
            }
            if (str2 == null) {
                str2 = "sdk.unreadable";
            }
        }
        sdVar = new sd(str2, str, i);
        while (r11.hasNext()) {
            synchronized (bd8Var) {
                p92.k kVar2 = bd8Var.CK;
                long j30 = bd8Var.CJ + 1;
                bd8Var.CJ = j30;
                kVar2.G(new bd7(j30, sdVar));
            }
        }
    }

    public final void D(int i) {
        d1 d1Var;
        Object value;
        do {
            d1Var = this.K;
            value = d1Var.getValue();
        } while (!d1Var.P(value, p52.bs.B5((Set) value, Integer.valueOf(i))));
    }
}
