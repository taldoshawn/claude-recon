package l19;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public abstract class xt {
    public static final q14.w B = l34.b.B();
    public static final p79.v C = new p79.v("\"flags\"\\s*:\\s*(null|\\[\\s*])");
    public static final hn D;
    public static final hn F;
    public static final xs G;
    public static final z7 H;
    public static final z7 J;
    public static final z7 K;
    public static final z7 L;
    public static final z7 M;
    public static final z7 N;
    public static final Map P;
    public static final Map Q;
    public static final Map R;
    public static final Map S;

    static {
        hn hnVar = new hn((byte) 20);
        D = hnVar;
        hn hnVar2 = new hn((byte) 23);
        hn hnVar3 = new hn((byte) 24);
        hn hnVar4 = new hn((byte) 25);
        hn hnVar5 = new hn((byte) 26);
        hn hnVar6 = new hn((byte) 27);
        hn hnVar7 = new hn((byte) 28);
        F = hnVar7;
        hn hnVar8 = new hn((byte) 29);
        final byte b = 0;
        xs xsVar = new xs((byte) 0);
        G = xsVar;
        H = new z7(new p51.k("sender!", hnVar), new p51.k("content!", new hn((byte) 21)));
        J = new z7(new p51.k("type!", hnVar), new p51.k("error_code", hnVar));
        K = new z7(new p51.k("uuid", hnVar), new p51.k("parent_uuid", hnVar));
        final z7 z7Var = new z7(new p51.k("model!", hnVar), new p51.k("thinking", hnVar7));
        p69.g gVar = new p69.g() { // from class: l19.xr
            @Override // p69.g
            public final Object invoke(Object obj) {
                boolean z;
                byte b44 = b;
                z7 z7Var2 = z7Var;
                Object obj2 = (q14.n) obj;
                switch (b44) {
                    case 0:
                        boolean z8 = false;
                        if ((obj2 instanceof q14.b4) && z7Var2.B((q14.b4) obj2)) {
                            z8 = true;
                        }
                        return Boolean.valueOf(z8);
                    default:
                        if (obj2 instanceof q14.f) {
                            Iterable<q14.n> iterable = (Iterable) obj2;
                            z = true;
                            if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                                for (q14.n nVar : iterable) {
                                    if (!(nVar instanceof q14.b4) || !z7Var2.B((q14.b4) nVar)) {
                                        z = false;
                                    }
                                }
                            }
                        } else {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                }
            }
        };
        p51.k kVar = new p51.k("category", hnVar);
        p51.k kVar2 = new p51.k("explanation", hnVar);
        p51.k kVar3 = new p51.k("learn_more_url", hnVar);
        final z7 z7Var2 = new z7(new p51.k("label!", hnVar), new p51.k("href!", hnVar));
        final byte b44 = 1;
        p51.k[] kVarArr = {kVar, kVar2, kVar3, new p51.k("urls?", new p69.g() { // from class: l19.xr
            @Override // p69.g
            public final Object invoke(Object obj) {
                boolean z;
                byte b410 = b44;
                z7 z7Var3 = z7Var2;
                Object obj2 = (q14.n) obj;
                switch (b410) {
                    case 0:
                        boolean z8 = false;
                        if ((obj2 instanceof q14.b4) && z7Var3.B((q14.b4) obj2)) {
                            z8 = true;
                        }
                        return Boolean.valueOf(z8);
                    default:
                        if (obj2 instanceof q14.f) {
                            Iterable<q14.n> iterable = (Iterable) obj2;
                            z = true;
                            if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                                for (q14.n nVar : iterable) {
                                    if (!(nVar instanceof q14.b4) || !z7Var3.B((q14.b4) nVar)) {
                                        z = false;
                                    }
                                }
                            }
                        } else {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                }
            }
        })};
        p51.k kVar4 = new p51.k("stop_reason", hnVar);
        p51.k kVar5 = new p51.k("stop_sequence", hnVar);
        c13.q qVar = new c13.q(2);
        qVar.B(new p51.k("retry_suggestion", gVar));
        qVar.C(kVarArr);
        ArrayList arrayList = qVar.B;
        final z7 z7Var3 = new z7((p51.k[]) arrayList.toArray(new p51.k[arrayList.size()]));
        final byte b56 = 0;
        L = new z7(kVar4, kVar5, new p51.k("stop_details", new p69.g() { // from class: l19.xr
            @Override // p69.g
            public final Object invoke(Object obj) {
                boolean z;
                byte b410 = b56;
                z7 z7Var4 = z7Var3;
                Object obj2 = (q14.n) obj;
                switch (b410) {
                    case 0:
                        boolean z8 = false;
                        if ((obj2 instanceof q14.b4) && z7Var4.B((q14.b4) obj2)) {
                            z8 = true;
                        }
                        return Boolean.valueOf(z8);
                    default:
                        if (obj2 instanceof q14.f) {
                            Iterable<q14.n> iterable = (Iterable) obj2;
                            z = true;
                            if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                                for (q14.n nVar : iterable) {
                                    if (!(nVar instanceof q14.b4) || !z7Var4.B((q14.b4) nVar)) {
                                        z = false;
                                    }
                                }
                            }
                        } else {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                }
            }
        }));
        p51.k kVar6 = new p51.k("title", hnVar);
        p51.k kVar7 = new p51.k("url", hnVar);
        p51.k kVar8 = new p51.k("start_index", hnVar4);
        p51.k kVar9 = new p51.k("end_index", hnVar4);
        final z7 z7Var4 = new z7(new p51.k("url", hnVar));
        final byte b78 = 1;
        final z7 z7Var5 = new z7(kVar6, kVar7, kVar8, kVar9, new p51.k("sources", new p69.g() { // from class: l19.xr
            @Override // p69.g
            public final Object invoke(Object obj) {
                boolean z;
                byte b410 = b78;
                z7 z7Var6 = z7Var4;
                Object obj2 = (q14.n) obj;
                switch (b410) {
                    case 0:
                        boolean z8 = false;
                        if ((obj2 instanceof q14.b4) && z7Var6.B((q14.b4) obj2)) {
                            z8 = true;
                        }
                        return Boolean.valueOf(z8);
                    default:
                        if (obj2 instanceof q14.f) {
                            Iterable<q14.n> iterable = (Iterable) obj2;
                            z = true;
                            if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                                for (q14.n nVar : iterable) {
                                    if (!(nVar instanceof q14.b4) || !z7Var6.B((q14.b4) nVar)) {
                                        z = false;
                                    }
                                }
                            }
                        } else {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                }
            }
        }));
        M = z7Var5;
        p51.k[] kVarArr2 = {new p51.k("message", hnVar), new p51.k("display_content", hnVar7), new p51.k("integration_name", hnVar), new p51.k("integration_icon_url", hnVar), new p51.k("icon_name", hnVar)};
        p51.k[] kVarArr3 = {new p51.k("approval_key", hnVar), new p51.k("approval_options", xsVar)};
        N = new z7(new p51.k("start_timestamp", hnVar6), new p51.k("stop_timestamp", hnVar6), new p51.k("flags", xsVar));
        P = p52.bk.BC(new p51.k("session_server_initialized", new z7(new p51.k("data", hnVar7))), new p51.k("message_sse", new z7(new p51.k("event!", hnVar7))), new p51.k("background_message_sse", new z7(new p51.k("event!", hnVar7))), new p51.k("message_complete", new z7(new p51.k("data!", hnVar7))), new p51.k("transcript_interim", new z7(new p51.k("text!", hnVar))), new p51.k("tts_word", new z7(new p51.k("text!", hnVar), new p51.k("pts_ms", hnVar3))), new p51.k("user_input_end", new z7(new p51.k("speech_end_offset_ms", hnVar3))), new p51.k("server_interrupt", new z7(new p51.k("redelivery", hnVar2))), new p51.k("error", new z7(new p51.k("data", hnVar7))), new p51.k("audio_capture_started", new z7(new p51.k("voice_session_uuid!", hnVar))), new p51.k("language_mismatch", new z7(new p51.k("language!", hnVar))), new p51.k("input_passed", new z7(new p51.k("message_uuid!", hnVar), new p51.k("passed!", hnVar2))), new p51.k("voice_audio_session_changed", new z7(new p51.k("new_language!", hnVar), new p51.k("new_voice", hnVar), new p51.k("scope", hnVar))));
        Q = p52.bk.BC(new p51.k("message_start", new z7(new p51.k("message!", hnVar7), new p51.k("discarded_parent_message_uuid", hnVar))), new p51.k("message_delta", new z7(new p51.k("delta", hnVar7))), new p51.k("message_limit", new z7(new p51.k("message_limit!", hnVar7))), new p51.k("message_stop", new z7(new p51.k[0])), new p51.k("content_block_start", new z7(new p51.k("index!", hnVar4), new p51.k("content_block!", hnVar7))), new p51.k("content_block_delta", new z7(new p51.k("index!", hnVar4), new p51.k("delta!", hnVar7))), new p51.k("content_block_stop", new z7(new p51.k("index!", hnVar4), new p51.k("stop_timestamp!", hnVar6), new p51.k("disposition", hnVar), new p51.k("collapsible", hnVar5), new p51.k("summary_pending", hnVar5))), new p51.k("content_block_retract", new z7(new p51.k("from_index", hnVar4))), new p51.k("conversation_ready", new z7(new p51.k("is_temporary", hnVar5))));
        p51.k kVar10 = new p51.k("text_delta", new z7(new p51.k("text!", hnVar)));
        p51.k kVar11 = new p51.k("input_json_delta", new z7(new p51.k("partial_json!", hnVar)));
        c13.q qVar2 = new c13.q(2);
        qVar2.C(kVarArr2);
        qVar2.C(kVarArr3);
        ArrayList arrayList2 = qVar2.B;
        R = p52.bk.BC(kVar10, kVar11, new p51.k("tool_use_block_update_delta", new z7((p51.k[]) arrayList2.toArray(new p51.k[arrayList2.size()]))), new p51.k("flag_delta", new z7(new p51.k[0])), new p51.k("citation_start_delta", new z7(new p51.k("citation!", new hn((byte) 22)))), new p51.k("citation_end_delta", new z7(new p51.k("citation_uuid!", hnVar))), new p51.k("thinking_delta", new z7(new p51.k("thinking!", hnVar))), new p51.k("thinking_summary_delta", new z7(new p51.k("summary!", hnVar7))));
        p51.k[] kVarArr4 = {new p51.k("name!", hnVar), new p51.k("tool_origin", hnVar), new p51.k("hidden_in_chat", hnVar5)};
        final byte b88 = 1;
        p51.k kVar12 = new p51.k("text", new z7(new p51.k("text!", hnVar), new p51.k("citations", new p69.g() { // from class: l19.xr
            @Override // p69.g
            public final Object invoke(Object obj) {
                boolean z;
                byte b410 = b88;
                z7 z7Var6 = z7Var5;
                Object obj2 = (q14.n) obj;
                switch (b410) {
                    case 0:
                        boolean z8 = false;
                        if ((obj2 instanceof q14.b4) && z7Var6.B((q14.b4) obj2)) {
                            z8 = true;
                        }
                        return Boolean.valueOf(z8);
                    default:
                        if (obj2 instanceof q14.f) {
                            Iterable<q14.n> iterable = (Iterable) obj2;
                            z = true;
                            if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                                for (q14.n nVar : iterable) {
                                    if (!(nVar instanceof q14.b4) || !z7Var6.B((q14.b4) nVar)) {
                                        z = false;
                                    }
                                }
                            }
                        } else {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                }
            }
        }), new p51.k("voice_spoken_chars", hnVar4)));
        c13.q qVar3 = new c13.q(5);
        qVar3.B(new p51.k("id", hnVar));
        qVar3.B(new p51.k("tool_identifier", hnVar));
        qVar3.C(kVarArr4);
        qVar3.C(kVarArr2);
        qVar3.C(kVarArr3);
        ArrayList arrayList3 = qVar3.B;
        p51.k kVar13 = new p51.k("tool_use", new z7((p51.k[]) arrayList3.toArray(new p51.k[arrayList3.size()])));
        c13.q qVar4 = new c13.q(7);
        qVar4.B(new p51.k("content!", hnVar8));
        qVar4.B(new p51.k("tool_use_id", hnVar));
        qVar4.B(new p51.k("is_error?", hnVar5));
        qVar4.B(new p51.k("structured_content", hnVar7));
        qVar4.B(new p51.k("meta", hnVar7));
        qVar4.C(kVarArr4);
        qVar4.C(kVarArr2);
        ArrayList arrayList4 = qVar4.B;
        S = p52.bk.BC(kVar12, kVar13, new p51.k("tool_result", new z7((p51.k[]) arrayList4.toArray(new p51.k[arrayList4.size()]))), new p51.k("thinking", new z7(new p51.k("thinking!", hnVar), new p51.k("summaries", hnVar8))), new p51.k("flag", new z7(new p51.k[0])));
    }

    /* JADX WARN: Code duplicated, block: B:75:0x0100  */
    public static final l09.k6 B(String str, q14.b4 b4Var) {
        q14.b4 b4Var2;
        Object obj = b4Var.get("event");
        q14.b4 b4Var3 = obj instanceof q14.b4 ? (q14.b4) obj : null;
        q14.n nVar = b4Var3 != null ? (q14.n) b4Var3.get("data") : null;
        q14.b4 b4Var4 = nVar instanceof q14.b4 ? (q14.b4) nVar : null;
        Object obj2 = b4Var.get("data");
        List listC = C(obj2 instanceof q14.b4 ? (q14.b4) obj2 : null, "content");
        q14.n nVar2 = b4Var4 != null ? (q14.n) b4Var4.get("message") : null;
        List listC2 = C(nVar2 instanceof q14.b4 ? (q14.b4) nVar2 : null, "content");
        q14.n nVar3 = b4Var3 != null ? (q14.n) b4Var3.get("type") : null;
        q14.b9 b9Var = nVar3 instanceof q14.b9 ? (q14.b9) nVar3 : null;
        String strB = null;
        if (b9Var != null) {
            if (!b9Var.equals(b4Var4 != null ? (q14.n) b4Var4.get("type") : null) || !b9Var.D()) {
                b9Var = null;
            }
            if (b9Var != null) {
                strB = b9Var.B();
            }
        }
        q14.n nVar4 = b4Var4 != null ? (q14.n) b4Var4.get("delta") : null;
        q14.b4 b4Var5 = nVar4 instanceof q14.b4 ? (q14.b4) nVar4 : null;
        List<q14.n> listV = listC;
        if (!str.equals("message_complete")) {
            if (p70.q.H(strB, "content_block_start")) {
                listV = p52.v.V(b4Var4 != null ? (q14.n) b4Var4.get("content_block") : null);
            } else {
                listV = listC2;
                if (!p70.q.H(strB, "message_start")) {
                    listV = p52.b9.CF;
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        for (q14.n nVar5 : listV) {
            p52.b7.BB(arrayList, C(nVar5 instanceof q14.b4 ? (q14.b4) nVar5 : null, "flags"));
        }
        q14.n nVar6 = null;
        if (b4Var5 != null) {
            if (p70.q.H(strB, "content_block_delta")) {
                b4Var2 = b4Var5;
                if (!p70.q.H(bd6.BK(b4Var5, "type"), "flag_delta")) {
                    b4Var2 = null;
                }
            } else {
                b4Var2 = null;
            }
            if (b4Var2 != null) {
                nVar6 = (q14.n) b4Var2.get("flag");
            }
        }
        ArrayList arrayListCZ = p52.b2.CZ(arrayList, p52.v.V(nVar6));
        ArrayList arrayListCZ2 = p52.b2.CZ(p52.b2.CZ(p52.t.C0(new q14.n[]{b4Var4, b4Var5, b4Var4 != null ? (q14.n) b4Var4.get("content_block") : null}), listC), listC2);
        ArrayList arrayList2 = new ArrayList();
        int size = arrayListCZ2.size();
        int i = 0;
        while (i < size) {
            Object obj3 = arrayListCZ2.get(i);
            i++;
            if (obj3 instanceof q14.b4) {
                arrayList2.add(obj3);
            }
        }
        if (!arrayList2.isEmpty()) {
            int size2 = arrayList2.size();
            int i24 = 0;
            while (i24 < size2) {
                Object obj4 = arrayList2.get(i24);
                i24++;
                q14.b4 b4Var6 = (q14.b4) obj4;
                if (p52.b2.BQ(p52.t.D9(new String[]{"flag", "flag_delta"}), bd6.BK(b4Var6, "type")) || !C(b4Var6, "flags").isEmpty()) {
                    ArrayList arrayList3 = new ArrayList();
                    int size3 = arrayListCZ.size();
                    int i39 = 0;
                    while (i39 < size3) {
                        Object obj5 = arrayListCZ.get(i39);
                        i39++;
                        q14.n nVar7 = (q14.n) obj5;
                        q14.b9 b9Var2 = nVar7 instanceof q14.b9 ? (q14.b9) nVar7 : null;
                        String strB2 = null;
                        if (b9Var2 != null) {
                            if (!b9Var2.D()) {
                                b9Var2 = null;
                            }
                            if (b9Var2 != null) {
                                strB2 = b9Var2.B();
                            }
                        }
                        if (strB2 != null) {
                            arrayList3.add(strB2);
                        }
                    }
                    return new l09.k6(p52.b2.BS(arrayList3), true);
                }
            }
        }
        return l09.k6.D;
    }

    public static final List C(q14.b4 b4Var, String str) {
        q14.n nVar = b4Var != null ? (q14.n) b4Var.get(str) : null;
        q14.f fVar = !(nVar instanceof q14.f) ? null : (q14.f) nVar;
        return fVar == null ? p52.b9.CF : fVar;
    }

    public static final String D(q14.b4 b4Var, String str) {
        String strBK = bd6.BK(b4Var, str);
        if (strBK != null) {
            return strBK;
        }
        p99.d.Q("Required value was null.");
        return null;
    }

    public static final l09.hp F(q14.b4 b4Var) {
        bd5 bd5VarF = f1.F(b4Var);
        bd3 bd3Var = bd5VarF instanceof bd3 ? (bd3) bd5VarF : null;
        if (bd3Var == null) {
            return null;
        }
        if (!bd3Var.CG) {
            bd3Var = null;
        }
        if (bd3Var != null) {
            return bd3Var.CF;
        }
        return null;
    }

    public static final String G(String str) {
        Object lVar;
        if (!p79.x.CF(str, "approval_key", false) && !p79.x.CF(str, "\\u", false)) {
            return str;
        }
        try {
            lVar = K(B.D(str));
        } catch (Throwable th) {
            lVar = new p51.l(th);
        }
        if (lVar instanceof p51.l) {
            lVar = "";
        }
        return (String) lVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final q14.n H(q14.n nVar) {
        if (nVar instanceof q14.b4) {
            Map mapBF = p52.bk.BF(p52.bk.BF((Map) nVar, "approval_key"), "approval_key_legacy");
            LinkedHashMap linkedHashMap = new LinkedHashMap(p52.bl.B7(mapBF.size()));
            for (Map.Entry entry : mapBF.entrySet()) {
                linkedHashMap.put(entry.getKey(), H((q14.n) entry.getValue()));
            }
            return new q14.b4(linkedHashMap);
        }
        if (!(nVar instanceof q14.f)) {
            if (nVar instanceof q14.b9) {
                return nVar;
            }
            o80.k.X();
            return null;
        }
        Iterable iterable = (Iterable) nVar;
        ArrayList arrayList = new ArrayList(p52.b3.B5(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(H((q14.n) it.next()));
        }
        return new q14.f(arrayList);
    }

    public static final ArrayList J(q14.b4 b4Var, String str) {
        Object obj = b4Var.get(str);
        q14.f fVar = obj instanceof q14.f ? (q14.f) obj : null;
        if (fVar == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (q14.n nVar : fVar.CF) {
            q14.b9 b9Var = nVar instanceof q14.b9 ? (q14.b9) nVar : null;
            String strB = null;
            if (b9Var != null) {
                if (!b9Var.D()) {
                    b9Var = null;
                }
                if (b9Var != null) {
                    strB = b9Var.B();
                }
            }
            if (strB != null) {
                arrayList.add(strB);
            }
        }
        return arrayList;
    }

    public static final String K(q14.n nVar) {
        String string = H(nVar).toString();
        if (p79.x.CF(string, "approval_key", false) || p79.x.CF(string, "\\\\u00", false)) {
            string = null;
        }
        return string == null ? "" : string;
    }

    public static final boolean L(q14.b4 b4Var, String str) {
        Object obj = b4Var.get(str);
        q14.b9 b9Var = obj instanceof q14.b9 ? (q14.b9) obj : null;
        if (b9Var != null) {
            return p70.q.H(q14.p.H(b9Var), Boolean.TRUE);
        }
        return false;
    }
}
