package g79;

import com.anthropic.claude.core.telemetry.SilentException;
import d38.fs;
import d54.ss;
import d58.s;
import d98.t7;
import g16.v;
import g25.bl;
import g59.z;
import h80.d3;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import p51.b2;
import p79.x;
import q41.bf;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {
    public static final v B = new v(new g78.l((byte) 2));

    public static bf B(bf bfVar, String str) {
        boolean zH = p70.q.H(bf.CG, "\\");
        String strConcat = str.concat(".preferences_pb");
        if (k28.b.B7(str) && bl.F(strConcat, zH)) {
            return bfVar.L(strConcat);
        }
        p99.d.B3("A file's name must be a single path segment, with no drive letter (\"C:\") at its start, and on Windows with no ':' at all.");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00a3 A[RETURN] */
    public static Object C(d dVar, String str, long j, p69.b bVar, s sVar) {
        t1.j jVarB;
        Object objB6 = sVar.CH;
        p51.j.F(objB6);
        byte b = sVar.CJ;
        b2 b2Var = b2.B;
        p59.b bVar2 = p59.b.CF;
        if (b == 0) {
            if (!D(bVar, str)) {
                jVarB = dVar.B(str);
                p93.p data = jVarB.getData();
                sVar.CK = dVar;
                sVar.CL = str;
                sVar.CM = bVar;
                sVar.CN = jVarB;
                sVar.CG = j;
                sVar.CJ = (byte) 1;
                objB6 = p93.v.B6(data, sVar);
                if (objB6 != bVar2) {
                }
                return bVar2;
            }
            return b2Var;
        }
        if (b != 1) {
            return b2Var;
        }
        j = sVar.CG;
        jVarB = (t1.j) sVar.CN;
        bVar = (p69.b) sVar.CM;
        str = (String) sVar.CL;
        dVar = (d) sVar.CK;
        t5.b bVar3 = (t5.b) objB6;
        Long l = (Long) bVar3.F(h.B);
        if (l == null && p70.q.H(bVar3.F(h.C), Boolean.TRUE)) {
            fs fsVar = new fs(j, (byte) 2);
            sVar.CK = null;
            sVar.CL = null;
            sVar.CM = null;
            sVar.CN = null;
            sVar.CG = j;
            sVar.CJ = (byte) 2;
            if (t5.j.F(jVarB, fsVar, sVar) == bVar2) {
                return bVar2;
            }
            return b2Var;
        }
        if ((l == null || j - l.longValue() > p80.j.P(h.D)) && !D(bVar, str)) {
            sVar.CK = null;
            sVar.CL = null;
            sVar.CM = null;
            sVar.CN = null;
            sVar.CG = j;
            sVar.CJ = (byte) 3;
            if (dVar.D(str, sVar) == bVar2) {
                return bVar2;
            }
        }
        return b2Var;
    }

    public static final boolean D(p69.b bVar, String str) {
        Iterable iterable = (Iterable) bVar.invoke();
        if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                if (x.CF(str, ((k32.c) it.next()).B, false)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0, types: [h80.d3] */
    /* JADX WARN: Type inference failed for: r14v1, types: [p69.b] */
    /* JADX WARN: Type inference failed for: r14v2, types: [p69.b] */
    /* JADX WARN: Type inference failed for: r4v3, types: [p69.b] */
    public static Object F(d dVar, long j, d3 d3Var, t7 t7Var) {
        Iterator it;
        Object obj = t7Var.CH;
        boolean z = t7Var.CJ;
        z zVar = z.CG;
        if (z) {
            j = t7Var.CG;
            it = (Iterator) t7Var.CM;
            d3Var = t7Var.CL;
            dVar = (d) t7Var.CK;
            try {
                try {
                    p51.j.F(obj);
                } catch (CancellationException e) {
                    throw e;
                }
            } catch (Exception e14) {
                SilentException.B(new SilentException("A store kept through a sign-out could not be checked or deleted at app start (" + i3.b.B4(e14) + "); the next start tries again"), zVar, null, 6);
            }
        } else {
            p51.j.F(obj);
            try {
                List listJ = dVar.J();
                t5.d dVar2 = h.B;
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : listJ) {
                    if (h.B((String) obj2)) {
                        arrayList.add(obj2);
                    }
                }
                it = arrayList.iterator();
            } catch (CancellationException e97) {
                throw e97;
            } catch (Exception e100) {
                SilentException.B(new SilentException(ss.N("A store kept through a sign-out could not be checked or deleted at app start (", i3.b.B4(e100), "); the next start tries again")), zVar, null, 6);
            }
        }
        while (it.hasNext()) {
            String str = (String) it.next();
            try {
                t7Var.CK = dVar;
                t7Var.CL = d3Var;
                t7Var.CM = it;
                t7Var.CG = j;
                t7Var.CJ = true;
                Object objC = C(dVar, str, j, d3Var, new s(t7Var, (byte) 7));
                p59.b bVar = p59.b.CF;
                if (objC == bVar) {
                    return bVar;
                }
            } catch (Exception e101) {
                SilentException.B(new SilentException("A store kept through a sign-out could not be checked or deleted at app start (" + i3.b.B4(e101) + "); the next start tries again"), zVar, null, 6);
            }
        }
        return b2.B;
    }
}
