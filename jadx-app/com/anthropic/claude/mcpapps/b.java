package com.anthropic.claude.mcpapps;

import b58.cg;
import c68.p;
import c70.wq;
import c92.h;
import d03.b8;
import d08.c2;
import d08.c6;
import d27.f;
import d54.ss;
import d72.hd;
import e37.b1;
import e48.c1;
import e81.j3;
import f16.bz5;
import f62.bs;
import g37.j;
import g51.l;
import g59.z;
import h0.ct;
import h01.bv;
import h25.q;
import h42.n;
import h75.kt;
import h83.c5;
import h91.dv;
import h93.c0;
import i02.b3;
import i02.b4;
import i02.b6;
import i02.b7;
import i02.bd;
import i02.bj;
import i02.bw;
import i02.ch;
import i02.cj;
import i02.ck;
import i02.cl;
import i02.fg;
import i02.h2;
import i03.b0;
import i03.g;
import i03.r;
import i03.s;
import i03.t;
import i03.v;
import i03.x;
import i22.bh;
import i22.m;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import k08.bk;
import k32.cp;
import k32.cz;
import p52.b2;
import p52.b9;
import p52.bb;
import p78.b5;
import q00.d;
import q00.k;
import q14.c;

/* JADX INFO: loaded from: classes2.dex */
public final class b {
    public static final g V = new g();
    public static final t W = new t(new v(new b0(p52.v.S("text/html;profile=mcp-app"))));
    public static final Set X = p52.t.D9(new String[]{"BootstrapSessionRefused", "ShttpNoResponse", "JsonRpcNoResult"});
    public final h2 B;
    public final j C;
    public final String D;
    public final c F;
    public final b8 G;
    public final g12.j H;
    public final n J;
    public final cl K;
    public List L = b9.CF;
    public final d M = new d();
    public final k N = new k(4);
    public final AtomicReference P;
    public final AtomicReference Q;
    public final AutoCloseable R;
    public final AtomicInteger S;
    public final j3 T;

    public b(h2 h2Var, j jVar, String str, c cVar, b8 b8Var, g12.j jVar2, n nVar, cl clVar, q qVar) {
        this.B = h2Var;
        this.C = jVar;
        this.D = str;
        this.F = cVar;
        this.G = b8Var;
        this.H = jVar2;
        this.J = nVar;
        this.K = clVar;
        bb bbVar = bb.CF;
        this.P = new AtomicReference(bbVar);
        this.Q = new AtomicReference(bbVar);
        this.R = (AutoCloseable) qVar.invoke(new q(1, this, null, "", "ac48e155c521", 0, (byte) 20));
        this.S = new AtomicInteger(0);
        this.T = new j3((byte) 2);
    }

    public final Object B(String str, bd bdVar, l lVar) {
        e48.b8 b8Var = (e48.b8) b2.CF(this.L);
        if (b8Var == null) {
            p99.d.Q("MCP app authenticator not wired");
            return null;
        }
        Object objN = N(this.P, new cz(str), new bz5((Object) b8Var, (Object) str, (Object) bdVar, (Object) this, (byte) 25), lVar);
        p51.b2 b2Var = p51.b2.B;
        p59.b bVar = p59.b.CF;
        if (objN != bVar) {
            objN = b2Var;
        }
        return objN == bVar ? objN : b2Var;
    }

    public final b3 C(String str) {
        c92.j jVar = c92.j.CJ;
        c cVar = this.F;
        if (c92.bb.K(str, 256)) {
            h hVar = c92.k.B;
            c92.k.B(jVar, "McpJson.nesting", null);
            bs.H("Nested deeper than 256 levels");
            return null;
        }
        try {
            return new b3((s) cVar.B(h01.bs.CG(), str), str);
        } catch (StackOverflowError unused) {
            h hVar2 = c92.k.B;
            c92.k.B(jVar, "McpJson.nesting", "StackOverflowError");
            bs.H("Nested too deep to read");
            return null;
        }
    }

    public final Object D(String str, dv dvVar) {
        Object objG = dvVar.CG;
        p59.b bVar = p59.b.CF;
        p51.j.F(objG);
        if (dvVar.CH) {
            str = (String) dvVar.CJ;
        } else {
            b8 b8Var = this.G;
            String str2 = this.D;
            h98.l lVar = new h98.l((byte) 15);
            dvVar.CJ = str;
            dvVar.CH = true;
            objG = ((d03.b9) b8Var).B.G(wq.K(new m(bh.CF, "{organization}/files/{fileUuid}/preview"), "organization", str2, "fileUuid", str), lVar, dvVar);
            if (objG == bVar) {
                return bVar;
            }
        }
        d27.g gVar = (d27.g) objG;
        int iB2 = p.B2(gVar);
        if (iB2 == -1) {
            o80.k.X();
            return null;
        }
        if (iB2 == 0) {
            return (i02.b0) ((f) gVar).CG;
        }
        g31.j jVar = g31.j.CG;
        c48.m mVar = g31.l.B;
        if (mVar != null && mVar.H(jVar)) {
            mVar.J(jVar, "Claude", "fetchFilePreview failed: fileUuid=" + cp.D(str) + ", result=" + gVar);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x006d A[Catch: McpAppApi$ShttpException -> 0x0081, McpAppApi$McpAppBootstrapMissException -> 0x0083, TRY_LEAVE, TryCatch #8 {McpAppApi$McpAppBootstrapMissException -> 0x0083, McpAppApi$ShttpException -> 0x0081, blocks: (B:31:0x0069, B:33:0x006d, B:40:0x0085, B:41:0x008c, B:29:0x004f), top: B:63:0x004f }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0080 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x0085 A[Catch: McpAppApi$ShttpException -> 0x0081, McpAppApi$McpAppBootstrapMissException -> 0x0083, TRY_ENTER, TryCatch #8 {McpAppApi$McpAppBootstrapMissException -> 0x0083, McpAppApi$ShttpException -> 0x0081, blocks: (B:31:0x0069, B:33:0x006d, B:40:0x0085, B:41:0x008c, B:29:0x004f), top: B:63:0x004f }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:53:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:57:0x00df  */
    /* JADX WARN: Code duplicated, block: B:59:0x0108 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:60:0x0109 A[RETURN] */
    public final Object F(String str, n00.d dVar, boolean z, p69.k kVar, b1 b1Var) {
        bw bwVar;
        c6 c6Var;
        Object objInvoke;
        p51.k kVar2;
        IOException iOException;
        g59.b2[] b2VarArr;
        Object objF;
        Object objH = b1Var.CJ;
        byte b = b1Var.CL;
        p59.b bVar = p59.b.CF;
        if (b != 0) {
            z = b1Var.CH;
            if (b != 1) {
                if (b != 2) {
                    p51.j.F(objH);
                    return objH;
                }
                kVar = (p69.k) b1Var.CN;
                dVar = (n00.d) b1Var.CM;
                str = (String) b1Var.CP;
                try {
                    p51.j.F(objH);
                    return objH;
                } catch (McpAppApi$McpAppBootstrapMissException e) {
                    e = e;
                    kVar2 = new p51.k(e, e.CG);
                    iOException = (IOException) kVar2.CF;
                    Integer num = (Integer) kVar2.CG;
                    String strZ = bj.Z(iOException);
                    b2VarArr = new g59.b2[]{g04.b.BC("error_type", strZ != null ? new g59.m(strZ) : null), new g59.b2("error_code", num)};
                    if (!z) {
                        if (X.contains(((McpAppApi$McpAppBootstrapMissException) iOException).CF)) {
                            g59.b1 b1Var2 = g59.b1.B;
                            g59.b1.C("[McpAppSession] bootstrap refetch", (g59.b2[]) Arrays.copyOf(b2VarArr, 2), "Log");
                            b1Var.CP = null;
                            b1Var.CM = null;
                            b1Var.CN = null;
                            b1Var.CG = null;
                            b1Var.CH = z;
                            b1Var.CL = (byte) 3;
                            objF = F(str, dVar, true, kVar, new b1(this, b1Var, (byte) 13));
                            if (objF != bVar) {
                                return bVar;
                            }
                            return objF;
                        }
                    }
                    g59.b1 b1Var3 = g59.b1.B;
                    c13.q qVar = new c13.q(2);
                    qVar.B(new g59.b2("refetched", Boolean.valueOf(z)));
                    qVar.C(b2VarArr);
                    ArrayList arrayList = qVar.B;
                    g59.b1.C("[McpAppSession] bootstrap unusable; falling back to client handshake", (g59.b2[]) arrayList.toArray(new g59.b2[arrayList.size()]), "Log");
                    return null;
                } catch (McpAppApi$ShttpException e14) {
                    e = e14;
                    kVar2 = new p51.k(e, new Integer(e.CF));
                    iOException = (IOException) kVar2.CF;
                    Integer num2 = (Integer) kVar2.CG;
                    String strZ2 = bj.Z(iOException);
                    b2VarArr = new g59.b2[]{g04.b.BC("error_type", strZ2 != null ? new g59.m(strZ2) : null), new g59.b2("error_code", num2)};
                    if (!z) {
                        if (X.contains(((McpAppApi$McpAppBootstrapMissException) iOException).CF)) {
                            g59.b1 b1Var4 = g59.b1.B;
                            g59.b1.C("[McpAppSession] bootstrap refetch", (g59.b2[]) Arrays.copyOf(b2VarArr, 2), "Log");
                            b1Var.CP = null;
                            b1Var.CM = null;
                            b1Var.CN = null;
                            b1Var.CG = null;
                            b1Var.CH = z;
                            b1Var.CL = (byte) 3;
                            objF = F(str, dVar, true, kVar, new b1(this, b1Var, (byte) 13));
                            if (objF != bVar) {
                                return bVar;
                            }
                            return objF;
                        }
                    }
                    g59.b1 b1Var5 = g59.b1.B;
                    c13.q qVar2 = new c13.q(2);
                    qVar2.B(new g59.b2("refetched", Boolean.valueOf(z)));
                    qVar2.C(b2VarArr);
                    ArrayList arrayList2 = qVar2.B;
                    g59.b1.C("[McpAppSession] bootstrap unusable; falling back to client handshake", (g59.b2[]) arrayList2.toArray(new g59.b2[arrayList2.size()]), "Log");
                    return null;
                }
            }
            bwVar = (bw) b1Var.CG;
            kVar = (p69.k) b1Var.CN;
            dVar = (n00.d) b1Var.CM;
            str = (String) b1Var.CP;
            try {
                p51.j.F(objH);
                c6Var = (c6) objH;
                if (c6Var != null) {
                    throw new McpAppApi$McpAppBootstrapMissException(null, "ConnectorUnavailable");
                }
                b1Var.CP = str;
                b1Var.CM = dVar;
                b1Var.CN = kVar;
                b1Var.CG = null;
                b1Var.CH = z;
                b1Var.CL = (byte) 2;
                objInvoke = kVar.invoke(c6Var, bwVar, b1Var);
                if (objInvoke != bVar) {
                    return objInvoke;
                }
            } catch (McpAppApi$McpAppBootstrapMissException e97) {
                e = e97;
                kVar2 = new p51.k(e, e.CG);
                iOException = (IOException) kVar2.CF;
                Integer num3 = (Integer) kVar2.CG;
                String strZ3 = bj.Z(iOException);
                b2VarArr = new g59.b2[]{g04.b.BC("error_type", strZ3 != null ? new g59.m(strZ3) : null), new g59.b2("error_code", num3)};
                if (!z) {
                    if (X.contains(((McpAppApi$McpAppBootstrapMissException) iOException).CF)) {
                        g59.b1 b1Var6 = g59.b1.B;
                        g59.b1.C("[McpAppSession] bootstrap refetch", (g59.b2[]) Arrays.copyOf(b2VarArr, 2), "Log");
                        b1Var.CP = null;
                        b1Var.CM = null;
                        b1Var.CN = null;
                        b1Var.CG = null;
                        b1Var.CH = z;
                        b1Var.CL = (byte) 3;
                        objF = F(str, dVar, true, kVar, new b1(this, b1Var, (byte) 13));
                        if (objF != bVar) {
                            return objF;
                        }
                    }
                }
                g59.b1 b1Var7 = g59.b1.B;
                c13.q qVar3 = new c13.q(2);
                qVar3.B(new g59.b2("refetched", Boolean.valueOf(z)));
                qVar3.C(b2VarArr);
                ArrayList arrayList3 = qVar3.B;
                g59.b1.C("[McpAppSession] bootstrap unusable; falling back to client handshake", (g59.b2[]) arrayList3.toArray(new g59.b2[arrayList3.size()]), "Log");
                return null;
            } catch (McpAppApi$ShttpException e100) {
                e = e100;
                kVar2 = new p51.k(e, new Integer(e.CF));
                iOException = (IOException) kVar2.CF;
                Integer num4 = (Integer) kVar2.CG;
                String strZ4 = bj.Z(iOException);
                b2VarArr = new g59.b2[]{g04.b.BC("error_type", strZ4 != null ? new g59.m(strZ4) : null), new g59.b2("error_code", num4)};
                if (!z) {
                    if (X.contains(((McpAppApi$McpAppBootstrapMissException) iOException).CF)) {
                        g59.b1 b1Var8 = g59.b1.B;
                        g59.b1.C("[McpAppSession] bootstrap refetch", (g59.b2[]) Arrays.copyOf(b2VarArr, 2), "Log");
                        b1Var.CP = null;
                        b1Var.CM = null;
                        b1Var.CN = null;
                        b1Var.CG = null;
                        b1Var.CH = z;
                        b1Var.CL = (byte) 3;
                        objF = F(str, dVar, true, kVar, new b1(this, b1Var, (byte) 13));
                        if (objF != bVar) {
                            return objF;
                        }
                    }
                }
                g59.b1 b1Var9 = g59.b1.B;
                c13.q qVar4 = new c13.q(2);
                qVar4.B(new g59.b2("refetched", Boolean.valueOf(z)));
                qVar4.C(b2VarArr);
                ArrayList arrayList4 = qVar4.B;
                g59.b1.C("[McpAppSession] bootstrap unusable; falling back to client handshake", (g59.b2[]) arrayList4.toArray(new g59.b2[arrayList4.size()]), "Log");
                return null;
            }
            iOException = (IOException) kVar2.CF;
            Integer num5 = (Integer) kVar2.CG;
            String strZ5 = bj.Z(iOException);
            b2VarArr = new g59.b2[]{g04.b.BC("error_type", strZ5 != null ? new g59.m(strZ5) : null), new g59.b2("error_code", num5)};
            if (!z && (iOException instanceof McpAppApi$McpAppBootstrapMissException)) {
                if (X.contains(((McpAppApi$McpAppBootstrapMissException) iOException).CF)) {
                    g59.b1 b1Var10 = g59.b1.B;
                    g59.b1.C("[McpAppSession] bootstrap refetch", (g59.b2[]) Arrays.copyOf(b2VarArr, 2), "Log");
                    b1Var.CP = null;
                    b1Var.CM = null;
                    b1Var.CN = null;
                    b1Var.CG = null;
                    b1Var.CH = z;
                    b1Var.CL = (byte) 3;
                    objF = F(str, dVar, true, kVar, new b1(this, b1Var, (byte) 13));
                    if (objF != bVar) {
                        return objF;
                    }
                }
            }
            g59.b1 b1Var11 = g59.b1.B;
            c13.q qVar5 = new c13.q(2);
            qVar5.B(new g59.b2("refetched", Boolean.valueOf(z)));
            qVar5.C(b2VarArr);
            ArrayList arrayList5 = qVar5.B;
            g59.b1.C("[McpAppSession] bootstrap unusable; falling back to client handshake", (g59.b2[]) arrayList5.toArray(new g59.b2[arrayList5.size()]), "Log");
            return null;
        }
        p51.j.F(objH);
        bwVar = z ? bw.BootstrapRefetched : bw.BootstrapCached;
        try {
            b1Var.CP = str;
            b1Var.CM = dVar;
            try {
                b1Var.CN = kVar;
                b1Var.CG = bwVar;
                b1Var.CH = z;
                b1Var.CL = (byte) 1;
                bk bkVar = ((c1) dVar.CG).D;
                objH = bkVar.H(str, z, new e30.p(bkVar, b1Var, (byte) 2));
                if (objH != bVar) {
                    c6Var = (c6) objH;
                    if (c6Var != null) {
                        throw new McpAppApi$McpAppBootstrapMissException(null, "ConnectorUnavailable");
                    }
                    b1Var.CP = str;
                    b1Var.CM = dVar;
                    b1Var.CN = kVar;
                    b1Var.CG = null;
                    b1Var.CH = z;
                    b1Var.CL = (byte) 2;
                    objInvoke = kVar.invoke(c6Var, bwVar, b1Var);
                    if (objInvoke != bVar) {
                        return objInvoke;
                    }
                }
            } catch (McpAppApi$McpAppBootstrapMissException e101) {
                e = e101;
                kVar2 = new p51.k(e, e.CG);
                iOException = (IOException) kVar2.CF;
                Integer num6 = (Integer) kVar2.CG;
                String strZ6 = bj.Z(iOException);
                b2VarArr = new g59.b2[]{g04.b.BC("error_type", strZ6 != null ? new g59.m(strZ6) : null), new g59.b2("error_code", num6)};
                if (!z) {
                    if (X.contains(((McpAppApi$McpAppBootstrapMissException) iOException).CF)) {
                        g59.b1 b1Var12 = g59.b1.B;
                        g59.b1.C("[McpAppSession] bootstrap refetch", (g59.b2[]) Arrays.copyOf(b2VarArr, 2), "Log");
                        b1Var.CP = null;
                        b1Var.CM = null;
                        b1Var.CN = null;
                        b1Var.CG = null;
                        b1Var.CH = z;
                        b1Var.CL = (byte) 3;
                        objF = F(str, dVar, true, kVar, new b1(this, b1Var, (byte) 13));
                        if (objF != bVar) {
                            return objF;
                        }
                    }
                }
                g59.b1 b1Var13 = g59.b1.B;
                c13.q qVar6 = new c13.q(2);
                qVar6.B(new g59.b2("refetched", Boolean.valueOf(z)));
                qVar6.C(b2VarArr);
                ArrayList arrayList6 = qVar6.B;
                g59.b1.C("[McpAppSession] bootstrap unusable; falling back to client handshake", (g59.b2[]) arrayList6.toArray(new g59.b2[arrayList6.size()]), "Log");
                return null;
            } catch (McpAppApi$ShttpException e102) {
                e = e102;
                kVar2 = new p51.k(e, new Integer(e.CF));
                iOException = (IOException) kVar2.CF;
                Integer num7 = (Integer) kVar2.CG;
                String strZ7 = bj.Z(iOException);
                b2VarArr = new g59.b2[]{g04.b.BC("error_type", strZ7 != null ? new g59.m(strZ7) : null), new g59.b2("error_code", num7)};
                if (!z) {
                    if (X.contains(((McpAppApi$McpAppBootstrapMissException) iOException).CF)) {
                        g59.b1 b1Var14 = g59.b1.B;
                        g59.b1.C("[McpAppSession] bootstrap refetch", (g59.b2[]) Arrays.copyOf(b2VarArr, 2), "Log");
                        b1Var.CP = null;
                        b1Var.CM = null;
                        b1Var.CN = null;
                        b1Var.CG = null;
                        b1Var.CH = z;
                        b1Var.CL = (byte) 3;
                        objF = F(str, dVar, true, kVar, new b1(this, b1Var, (byte) 13));
                        if (objF != bVar) {
                            return objF;
                        }
                    }
                }
                g59.b1 b1Var15 = g59.b1.B;
                c13.q qVar7 = new c13.q(2);
                qVar7.B(new g59.b2("refetched", Boolean.valueOf(z)));
                qVar7.C(b2VarArr);
                ArrayList arrayList7 = qVar7.B;
                g59.b1.C("[McpAppSession] bootstrap unusable; falling back to client handshake", (g59.b2[]) arrayList7.toArray(new g59.b2[arrayList7.size()]), "Log");
                return null;
            }
        } catch (McpAppApi$McpAppBootstrapMissException e103) {
            e = e103;
        } catch (McpAppApi$ShttpException e104) {
            e = e104;
        }
        return bVar;
    }

    public final void G(String str) {
        AtomicReference atomicReference;
        Object obj;
        LinkedHashMap linkedHashMap;
        do {
            atomicReference = this.Q;
            obj = atomicReference.get();
            linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                if (!p70.q.H(((i02.b1) entry.getKey()).B38(), str)) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
        } while (!kt.R(atomicReference, obj, linkedHashMap));
    }

    public final b3 H(q41.p pVar, q14.b9 b9Var) {
        b3 b3VarC;
        Iterator it = new i22.c6(pVar, (byte) 0).iterator();
        Exception e = null;
        do {
            b5 b5Var = (b5) it;
            b3VarC = null;
            if (!b5Var.CF.hasNext()) {
                break;
            }
            q41.p pVar2 = (q41.p) b5Var.next();
            try {
                b3VarC = C(pVar2.B3());
            } catch (Exception e14) {
                e = e14;
                g31.j jVar = g31.j.CG;
                c48.m mVar = g31.l.B;
                if (mVar != null && mVar.H(jVar)) {
                    mVar.J(jVar, "McpAppApi", ct.Q(pVar2.L(), "Skipped SSE event that is not a JSON-RPC response (", " bytes): ", p.N(e)));
                }
            }
            if (b3VarC == null || !p70.q.H(b3VarC.B38().B39(), b9Var)) {
                b3VarC = null;
            }
        } while (b3VarC == null);
        if (b3VarC == null && e != null) {
            h hVar = c92.k.B;
            z7.d.B1(e, c92.j.CJ, "McpJson.sseEventSkipped");
        }
        return b3VarC;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:54:0x013c  */
    /* JADX WARN: Code duplicated, block: B:56:0x0143  */
    /* JADX WARN: Code duplicated, block: B:59:0x0167  */
    /* JADX WARN: Instruction removed from duplicated block: B:54:0x013c, please report this as an issue */
    public final Object J(c6 c6Var, String str, bw bwVar, i02.b2 b2Var, b21.j jVar, b6 b6Var) {
        cg cgVarC;
        String str2;
        q41.p pVar;
        i02.cp cpVarC;
        i02.cp cpVarC2;
        b21.j jVar2;
        c6 c6Var2 = c6Var;
        bw bwVar2 = bwVar;
        Object objJ = b6Var.CG;
        p59.b bVar = p59.b.CF;
        if (b6Var.CH) {
            jVar2 = (b21.j) b6Var.JZ;
            cpVarC = (i02.cp) b6Var.JX;
            pVar = (q41.p) b6Var.CP;
            str2 = (String) b6Var.CL;
            cgVarC = (cg) b6Var.CN;
            bwVar2 = (bw) b6Var.CM;
            str = (String) b6Var.CK;
            c6Var2 = (c6) b6Var.CJ;
            try {
                p51.j.F(objJ);
                b4 b4Var = (b4) objJ;
                cpVarC2 = this.T.C(c6Var2.B, cgVarC.C(), b4Var.C(), b4Var.B() != null, new c0(b4Var, this, (byte) 13));
                this.K.F(c6Var2.B, cgVarC.C(), cpVarC2, bj.K(b4Var.C()), jVar2);
            } catch (McpAppApi$McpAppBootstrapMissException e) {
                e = e;
                if (bwVar2 != bw.BootstrapRefetched) {
                    throw e;
                }
                g59.b1 b1Var = g59.b1.B;
                String str3 = e.CF;
                g59.b1.C("[McpAppSession] bootstrap unusable after refetch; handing over the record only", new g59.b2[]{g04.b.BC("error_type", str3 != null ? new g59.m(str3) : null), new g59.b2("error_code", e.CG)}, "Log");
                return fg.D(c6Var2, str, bwVar2);
            } catch (OutOfMemoryError e14) {
                e = e14;
                g59.b1 b1Var2 = g59.b1.B;
                g59.b1.P(z.CG, "Memory ran out while an MCP app's resource was read for its wrapper page", new g59.b2[0], p52.v.S("mcp_app_handoff_read_out_of_memory"), e, 32);
                return fg.D(c6Var2, str, bwVar2);
            }
        } else {
            p51.j.F(objJ);
            cgVarC = fg.C(c6Var, str);
            c2 c2Var = c6Var2.BJ;
            str2 = c2Var.B;
            if (str2 == null) {
                throw new McpAppApi$McpAppBootstrapMissException(null, "RawBootstrapMissing");
            }
            pVar = c2Var.C;
            if (pVar == null) {
                throw new McpAppApi$McpAppBootstrapMissException(null, "RawBootstrapMissing");
            }
            cl clVar = this.K;
            i02.cg cgVar = (i02.cg) ((ck) clVar.CH.get()).C.get(new ch(c6Var2.B, cgVarC.C()));
            if (cgVar == null) {
                cpVarC = null;
            } else if (p80.j.J(clVar.S(cgVar), 0L) > 0) {
                cpVarC = cgVar.C();
            } else {
                clVar.J(cj.CG, false, new h40.c2(cgVar, (byte) 20));
                cpVarC = null;
            }
            if (cpVarC != null) {
                g59.b1 b1Var3 = g59.b1.B;
                g59.b1.C("[McpAppSession] handoff read skipped: cached result re-used", new g59.b2[0], "Log");
            } else {
                cpVarC = null;
            }
            cpVarC2 = cpVarC;
            if (cpVarC == null) {
                try {
                    jVar2 = new b21.j(((Number) this.K.CG.invoke()).longValue(), jVar.D());
                    b6Var.CJ = c6Var2;
                    try {
                        b6Var.CK = str;
                        try {
                            b6Var.CM = bwVar2;
                            b6Var.CN = cgVarC;
                            b6Var.CL = str2;
                            b6Var.CP = pVar;
                            b6Var.JX = cpVarC2;
                            b6Var.JZ = jVar2;
                            b6Var.CH = true;
                            objJ = b2Var.J(c6Var2, cgVarC, b6Var);
                            if (objJ == bVar) {
                                return bVar;
                            }
                            b4 b4Var2 = (b4) objJ;
                            cpVarC2 = this.T.C(c6Var2.B, cgVarC.C(), b4Var2.C(), b4Var2.B() != null, new c0(b4Var2, this, (byte) 13));
                            this.K.F(c6Var2.B, cgVarC.C(), cpVarC2, bj.K(b4Var2.C()), jVar2);
                        } catch (McpAppApi$McpAppBootstrapMissException e97) {
                            e = e97;
                            if (bwVar2 != bw.BootstrapRefetched) {
                                throw e;
                            }
                            g59.b1 b1Var4 = g59.b1.B;
                            String str4 = e.CF;
                            g59.b1.C("[McpAppSession] bootstrap unusable after refetch; handing over the record only", new g59.b2[]{g04.b.BC("error_type", str4 != null ? new g59.m(str4) : null), new g59.b2("error_code", e.CG)}, "Log");
                            return fg.D(c6Var2, str, bwVar2);
                        } catch (OutOfMemoryError e100) {
                            e = e100;
                            g59.b1 b1Var5 = g59.b1.B;
                            g59.b1.P(z.CG, "Memory ran out while an MCP app's resource was read for its wrapper page", new g59.b2[0], p52.v.S("mcp_app_handoff_read_out_of_memory"), e, 32);
                            return fg.D(c6Var2, str, bwVar2);
                        }
                    } catch (McpAppApi$McpAppBootstrapMissException e101) {
                        e = e101;
                        if (bwVar2 != bw.BootstrapRefetched) {
                            throw e;
                        }
                        g59.b1 b1Var6 = g59.b1.B;
                        String str5 = e.CF;
                        g59.b1.C("[McpAppSession] bootstrap unusable after refetch; handing over the record only", new g59.b2[]{g04.b.BC("error_type", str5 != null ? new g59.m(str5) : null), new g59.b2("error_code", e.CG)}, "Log");
                        return fg.D(c6Var2, str, bwVar2);
                    } catch (OutOfMemoryError e102) {
                        e = e102;
                        g59.b1 b1Var7 = g59.b1.B;
                        g59.b1.P(z.CG, "Memory ran out while an MCP app's resource was read for its wrapper page", new g59.b2[0], p52.v.S("mcp_app_handoff_read_out_of_memory"), e, 32);
                        return fg.D(c6Var2, str, bwVar2);
                    }
                } catch (McpAppApi$McpAppBootstrapMissException e103) {
                    e = e103;
                } catch (OutOfMemoryError e104) {
                    e = e104;
                }
            }
        }
        g31.d dVar = g31.d.CG;
        c48.m mVar = g31.l.B;
        if (mVar != null && mVar.H(dVar)) {
            mVar.J(dVar, "McpAppApi", ss.N("loadWrapperHandoff (", bwVar2.B(), "): success"));
        }
        g59.b1 b1Var8 = g59.b1.B;
        g59.b1.C("[McpAppSession] initialize_source", new g59.b2[]{new g59.b2("source", bwVar2.B())}, "Log");
        return new i02.c6(str2, pVar, cgVarC.B(), bwVar2, new f11.b4(cpVarC2, ((Number) this.J.invoke()).longValue(), cpVarC != null));
    }

    public final Object K(c6 c6Var, cg cgVar, hd hdVar, String str, boolean z, c5 c5Var) {
        Object objBX = c5Var.CG;
        try {
            if (c5Var.CH) {
                p51.j.F(objBX);
            } else {
                p51.j.F(objBX);
                String str2 = c6Var.B;
                r rVarL = L(cgVar.C(), str);
                String strB = cgVar.B();
                c5Var.CH = true;
                objBX = p90.b9.BX(this.H.C(), new b7(rVarL, this, str2, strB, str, hdVar, z), c5Var);
                p59.b bVar = p59.b.CF;
                if (objBX == bVar) {
                    return bVar;
                }
            }
            b3 b3Var = (b3) objBX;
            if (b3Var == null) {
                throw new McpAppApi$McpAppBootstrapMissException(null, "ShttpNoResponse");
            }
            q14.b4 b4VarB40 = b3Var.B38().B40();
            if (b4VarB40 != null) {
                return new b4(b3Var.B39(), b4VarB40);
            }
            i03.h hVarB38 = b3Var.B38().B38();
            throw new McpAppApi$McpAppBootstrapMissException(hVarB38 != null ? new Integer(hVarB38.B38()) : null, "JsonRpcNoResult");
        } catch (McpAppApi$ShttpException e) {
            int i = e.CF;
            if (i == 401) {
                throw e;
            }
            throw new McpAppApi$McpAppBootstrapMissException(new Integer(i), "BootstrapSessionRefused");
        }
    }

    public final r L(String str, String str2) {
        return new r("resources/read", q14.p.P(q15.b1.B5(this.F, new i03.b5(str, str2 != null ? new x(str2, W) : null), bv.CQ())), q14.p.C(Integer.valueOf(this.S.getAndAdd(1))));
    }

    /* JADX WARN: Code duplicated, block: B:51:0x011c  */
    /* JADX WARN: Code duplicated, block: B:56:0x012d  */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00e4, code lost:
    
        if (r3 == r5) goto L38;
     */
    /* JADX WARN: Type inference failed for: r4v0, types: [boolean, byte] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object M(java.util.concurrent.atomic.AtomicReference r10, java.lang.Object r11, p69.g r12, e37.b1 r13) throws com.anthropic.claude.mcpapps.McpAppApi$LeaderCancelledException {
        /*
            Method dump skipped, instruction units count: 326
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.mcpapps.b.M(java.util.concurrent.atomic.AtomicReference, java.lang.Object, p69.g, e37.b1):java.lang.Object");
    }

    public final Object N(AtomicReference atomicReference, Object obj, p69.g gVar, p58.f fVar) {
        return M(atomicReference, obj, gVar, new b1(this, fVar, (byte) 14));
    }
}
