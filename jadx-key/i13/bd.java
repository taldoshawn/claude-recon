package i13;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class bd {
    public static final List B = p52.v.T("/chat_conversations_v2", "/recents", ".RecentsService/", "/conversations", "/conversation/search");
    public static final p79.v C = new p79.v("(?!.*/[/.])[/.][A-Za-z0-9/._-]*");
    public static final p79.v D = new p79.v("x-originResponse;dur=([0-9]{1,9})");

    /* JADX WARN: Code duplicated, block: B:29:0x006d  */
    /* JADX WARN: Code duplicated, block: B:35:0x0094  */
    /* JADX WARN: Code duplicated, block: B:56:0x007b A[EDGE_INSN: B:56:0x007b->B:31:0x007b BREAK  A[LOOP:1: B:27:0x0066->B:58:?], SYNTHETIC] */
    public static final Long B(i22.bl blVar, i22.bk bkVar, i43.b bVar) {
        Long lValueOf;
        String str;
        Iterator it;
        p79.s sVarC;
        String str2;
        String strB38 = bkVar.C.B38();
        List listG = blVar.G("Server-Timing");
        if (bVar == null || p70.q.H(bVar.V, Boolean.FALSE) || !(p79.b5.C5(strB38, "/api/", false) || p79.b5.C5(strB38, "/claudeai-rpc/", false))) {
            lValueOf = null;
        } else {
            p79.v vVar = C;
            if (vVar.H(strB38)) {
                List list = bVar != null ? bVar.W : null;
                if (list == null) {
                    list = p52.b9.CF;
                }
                ArrayList arrayListCZ = p52.b2.CZ(B, list);
                if (arrayListCZ.isEmpty()) {
                    it = listG.iterator();
                    do {
                        sVarC = null;
                        if (it.hasNext()) {
                            break;
                            break;
                        }
                        sVarC = D.C((String) it.next(), 0);
                    } while (sVarC == null);
                    if (sVarC == null) {
                        lValueOf = null;
                    } else {
                        lValueOf = null;
                    }
                } else {
                    int size = arrayListCZ.size();
                    int i = 0;
                    while (true) {
                        if (i < size) {
                            Object obj = arrayListCZ.get(i);
                            i++;
                            String str3 = (String) obj;
                            if (!vVar.H(str3) || p79.x.CF(strB38, str3, true)) {
                            }
                        } else {
                            it = listG.iterator();
                            do {
                                sVarC = null;
                                if (it.hasNext()) {
                                    break;
                                }
                                sVarC = D.C((String) it.next(), 0);
                            } while (sVarC == null);
                            if (sVarC == null && (str2 = (String) ((p52.bp) sVarC.C()).get(1)) != null) {
                                lValueOf = Long.valueOf(Long.parseLong(str2));
                            }
                        }
                        lValueOf = null;
                    }
                }
            } else {
                lValueOf = null;
            }
        }
        i22.b9 b9Var = bkVar.F;
        if (b9Var instanceof i22.bb) {
            str = ((i22.bb) b9Var).C;
        } else if (b9Var instanceof i22.bd) {
            str = ((i22.bd) b9Var).C;
        } else {
            if (!p70.q.H(b9Var, i22.bc_.C) && b9Var != null) {
                o80.k.X();
                return null;
            }
            str = "";
        }
        if (p79.b5.C5(str, "multipart/", true)) {
            return null;
        }
        return lValueOf;
    }
}
