package i29;

import c98.m;
import com.anthropic.claude.networking.sse.SseStreamException;
import d94.w;
import i00.v;
import i13.t;
import i22.n;
import j69.h;
import p79.b5;
import p80.j;
import p92.b0;
import p92.z;
import q20.br;
import q20.bx;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends l6.g {
    public boolean B;
    public final /* synthetic */ p69.g C;
    public final /* synthetic */ b0 D;
    public final /* synthetic */ p69.b F;
    public final /* synthetic */ m G;

    public b(p69.g gVar, b0 b0Var, p69.b bVar, m mVar) {
        this.C = gVar;
        this.D = b0Var;
        this.F = bVar;
        this.G = mVar;
    }

    @Override // l6.g
    public final void B4() {
        if (this.B) {
            this.F.invoke();
        }
        ((z) this.D).M(null);
    }

    @Override // l6.g
    public final void B5(String str, String str2, String str3) {
        ((z) this.D).G(new g(str, str2, str3, null));
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0078 A[PHI: r0
      0x0078: PHI (r0v19 java.lang.String) = (r0v14 java.lang.String), (r0v20 java.lang.String) binds: [B:35:0x0076, B:33:0x006f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:44:0x0091  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a7  */
    @Override // l6.g
    public final void B6(w wVar, Throwable th, bx bxVar) {
        d27.d cVar;
        boolean z;
        boolean z8;
        String strB;
        String message;
        if (this.B) {
            this.F.invoke();
        }
        boolean z10 = false;
        if (bxVar != null && bxVar.K5 && (th instanceof IllegalStateException) && (message = ((IllegalStateException) th).getMessage()) != null && b5.C5(message, "Invalid content-type", false)) {
            z10 = true;
        }
        if (bxVar == null || (bxVar.K5 && !z10)) {
            if (th == null) {
                th = new RuntimeException("SSE onFailure with null throwable");
            }
            cVar = new d27.c(th);
        } else {
            try {
                cVar = new d27.b(bxVar.CJ, h.B1(this.G, bxVar), (j) null, 12);
            } catch (Exception e) {
                cVar = new d27.c(e);
            }
        }
        br brVar = (br) wVar.CG;
        if (i30.b.F(brVar.B.H)) {
            z = true;
        } else {
            n nVar = (n) brVar.C(n.class);
            if (nVar == null || (strB6 = nVar.C) == null) {
                String strB6 = f93.h.B6(brVar);
                strB = strB6 != null ? i25.d.B(strB6) : null;
            }
            if (strB == null || !i30.b.G(strB)) {
                n nVar2 = (n) brVar.C(n.class);
                z = false;
                if (nVar2 != null && nVar2.N) {
                    z = true;
                }
            } else {
                z = true;
            }
        }
        if (brVar.C(t.class) == null) {
            n nVar3 = (n) brVar.C(n.class);
            z8 = false;
            if (nVar3 != null && nVar3.L) {
                z8 = true;
            }
        } else {
            z8 = true;
        }
        f93.h.C5(cVar, z, z8, new v(brVar, (byte) 17));
        ((z) this.D).M(new SseStreamException(cVar));
    }

    @Override // l6.g
    public final void B7(bx bxVar) {
        this.B = true;
        this.C.invoke(new f(bxVar));
    }
}
