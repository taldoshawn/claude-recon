package k08;

import com.anthropic.claude.core.telemetry.SilentException;
import d08.c7;
import d08.cd;
import d54.ss;
import d98.fq;
import j77.fg;
import java.io.EOFException;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlinx.serialization.SerializationException;

/* JADX INFO: loaded from: classes2.dex */
public final class s implements n {
    public final d08.bb B;
    public final q14.c C;
    public final i22.bn D;
    public final g12.j F;
    public final long G;
    public final d27.s H;
    public final p74.f J;
    public volatile Map K;

    public s(d08.bb bbVar, q14.c cVar, i22.bn bnVar, g12.j jVar) {
        p80.h hVar = p80.j.CG;
        long jW = p80.l.W(1, p80.m.MINUTES);
        d27.q qVar = new d27.q(2, 1000L, 4000L);
        p74.d dVar = p74.f.CF;
        this.B = bbVar;
        this.C = cVar;
        this.D = bnVar;
        this.F = jVar;
        this.G = jW;
        this.H = qVar;
        this.J = dVar;
        this.K = p52.bb.CF;
    }

    public static void C(String str, Throwable th, boolean z) {
        if (z) {
            return;
        }
        SilentException.B(new SilentException(fq.B5("Failed to parse MCP bootstrap SSE frame \"", str, "\" (", z7.d.T(th), ")")), g59.z.CG, null, 6);
    }

    public final Object B(i29.g gVar, g51.n nVar, boolean z, q41.p pVar) {
        q14.c cVar = this.C;
        c92.j jVar = c92.j.CJ;
        try {
            if (pVar != null ? c92.bb.L(pVar) : c92.bb.K(gVar.B(), 256)) {
                if (!z) {
                    c92.h hVar = c92.k.B;
                    c92.k.B(jVar, "McpBootstrapFrame.nesting", null);
                }
                throw new SerializationException("Nested deeper than 256 levels");
            }
            if (pVar == null) {
                return cVar.B(nVar, gVar.B());
            }
            i22.bn bnVar = this.D;
            q41.l lVar = new q41.l();
            lVar.F0(pVar);
            return bnVar.B(cVar, nVar, lVar);
        } catch (IOException e) {
            C(gVar.C, e, z);
            return null;
        } catch (StackOverflowError e14) {
            if (!z) {
                c92.h hVar2 = c92.k.B;
                c92.k.B(jVar, "McpBootstrapFrame.nesting", "StackOverflowError");
            }
            C(gVar.C, e14, z);
            return null;
        } catch (SerializationException e97) {
            C(gVar.C, e97, z);
            return null;
        }
    }

    public final bm D(i29.g gVar, boolean z) throws NoSuchAlgorithmException, EOFException {
        String strB;
        q41.p pVarC = gVar.C();
        if (pVarC != null) {
            q41.l lVar = new q41.l();
            lVar.F0(pVarC);
            i23.f fVar = new i23.f(1, lVar, null, "", "e0354eead0c2", 0, (byte) 16);
            ThreadLocal threadLocal = g18.c.B;
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            byte[] bArr = new byte[65536];
            while (true) {
                int iIntValue = ((Number) fVar.invoke(bArr)).intValue();
                if (iIntValue < 0) {
                    break;
                }
                messageDigest.update(bArr, 0, iIntValue);
            }
            byte[] bArrDigest = messageDigest.digest();
            bArrDigest.getClass();
            strB = p79.g.S(bArrDigest);
        } else {
            strB = g18.g.B(gVar.B());
        }
        bm bmVar = (bm) this.K.get(strB);
        if (bmVar != null) {
            return bmVar;
        }
        c0 c0Var = (c0) B(gVar, g51.p.B(c0.class), z, gVar.C());
        if (c0Var == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(c0Var.C.size());
        for (bx bxVar : c0Var.C) {
            if (bxVar == null) {
                o80.k.X();
                return null;
            }
            if (bxVar instanceof bw) {
                if (!z) {
                    SilentException.B(new SilentException(ss.N("Failed to parse a tool entry in MCP bootstrap SSE frame \"tools\" (", ((bw) bxVar).B(), ")")), g59.z.CG, null, 6);
                }
                arrayList = null;
                break;
            }
            arrayList.add(((bv) bxVar).B);
        }
        if (arrayList == null) {
            return new bm(c0Var.B, null, null);
        }
        q41.p pVarC2 = null;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                cd cdVar = ((c7) obj).L;
                String strB38 = null;
                if (cdVar != null) {
                    strB38 = cdVar.B38();
                }
                if (strB38 != null) {
                    pVarC2 = gVar.C();
                    if (pVarC2 != null) {
                        break;
                    }
                    q41.l lVar2 = new q41.l();
                    lVar2.G4(gVar.B());
                    pVarC2 = lVar2.DM(lVar2.CG);
                    break;
                }
            }
        }
        bm bmVar2 = new bm(c0Var.B, arrayList, pVarC2);
        Map map = this.K;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (!p70.q.H(((bm) entry.getValue()).B, bmVar2.B)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        this.K = p52.bk.BL(linkedHashMap, new p51.k(strB, bmVar2));
        return bmVar2;
    }

    public final String F(i29.g gVar, boolean z) {
        Object objB;
        q14.c cVar = this.C;
        try {
            q41.p pVarC = gVar.C();
            if (pVarC != null) {
                i22.bn bnVar = this.D;
                g51.n nVarBW = fg.BW();
                q41.l lVar = new q41.l();
                lVar.F0(pVarC);
                objB = bnVar.B(cVar, nVarBW, lVar);
            } else {
                objB = cVar.B(fg.BW(), gVar.B());
            }
            return ((c1) objB).B();
        } catch (IOException | SerializationException unused) {
            return null;
        } catch (StackOverflowError unused2) {
            if (z) {
                return null;
            }
            c92.h hVar = c92.k.B;
            c92.k.B(c92.j.CJ, "McpBootstrapFrame.nesting", "StackOverflowError");
            return null;
        }
    }
}
