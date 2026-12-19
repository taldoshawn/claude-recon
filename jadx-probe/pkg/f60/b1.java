package f60;

import com.anthropic.claude.core.telemetry.SilentException;
import d98.n9;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class b1 {
    public static final List B = p52.v.T("once", "always", "perChat", "labelled", "decline");

    public static final boolean B(db dbVar) {
        f88.f1 f1VarM;
        return dbVar.D3() || ((f1VarM = dbVar.M()) != null && f1VarM.B) || p70.q.H(dbVar.BP(), Boolean.TRUE);
    }

    public static final void C(db dbVar, String str, g59.b2... b2VarArr) {
        g59.b1 b1Var = g59.b1.B;
        c13.q qVar = new c13.q(2);
        qVar.C(b2VarArr);
        qVar.B(B(dbVar) ? new g59.b2("is_temporary_chat", Boolean.TRUE) : null);
        ArrayList arrayList = qVar.B;
        g59.b1.C(str, (g59.b2[]) arrayList.toArray(new g59.b2[arrayList.size()]), "conversation");
    }

    public static final void D(String str, g59.b2... b2VarArr) {
        g59.b1 b1Var = g59.b1.B;
        g59.b1.C(str, (g59.b2[]) Arrays.copyOf(b2VarArr, b2VarArr.length), "conversation");
    }

    public static final void F(List list) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : list) {
            g59.z zVar = ((g04.bd) obj).CF;
            Object arrayList = linkedHashMap.get(zVar);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(zVar, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            g59.z zVar2 = (g59.z) entry.getKey();
            List list2 = (List) entry.getValue();
            if (zVar2 != g59.z.CF) {
                g59.b1.M(g59.b1.B, new SilentException("conversation refused a frame: " + list2), null, zVar2, null, null, 58);
            }
        }
    }

    public static Object G(d2 d2Var, String str, fz fzVar, n9 n9Var) {
        p51.b2 b2Var;
        p51.j.F(n9Var.CG);
        if (n9Var.CH) {
            b2Var = p51.b2.B;
        } else {
            C(d2Var.F(), "intent select model", g04.b.BF("write", fzVar));
            bm bmVarT = d2Var.T();
            b2Var = null;
            if (bmVarT != null) {
                n9Var.CH = true;
                Object objB = bmVarT.B(str, fzVar, n9Var);
                p59.b bVar = p59.b.CF;
                if (objB == bVar) {
                    return bVar;
                }
                b2Var = p51.b2.B;
            }
        }
        return Boolean.valueOf(b2Var != null);
    }

    public static final Map H(db dbVar, Map map) {
        return B(dbVar) ? p52.bk.BL(map, new p51.k("is_temporary_chat", Boolean.TRUE)) : map;
    }
}
