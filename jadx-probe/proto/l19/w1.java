package l19;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public abstract class w1 {
    public static final Set B = p52.t.D9(new String[]{"message", "display_content", "integration_name", "integration_icon_url", "icon_name", "approval_options"});

    /* JADX WARN: Code duplicated, block: B:12:0x001f  */
    public static boolean B(q14.b4 b4Var) {
        boolean z;
        q14.n nVar = b4Var != null ? (q14.n) b4Var.get("approval_options") : null;
        q14.f fVar = !(nVar instanceof q14.f) ? null : (q14.f) nVar;
        if (fVar != null) {
            z = fVar.CF.isEmpty();
        }
        return !z;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [p52.b9] */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r12v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v24 */
    public static bb4 C(q14.b4 b4Var) {
        String strBK;
        String strBK2 = b4Var != null ? bd6.BK(b4Var, "type") : null;
        b98 bb3Var = b99.CH;
        ?? S = p52.b9.CF;
        if (strBK2 != null) {
            switch (strBK2.hashCode()) {
                case -983248288:
                    if (strBK2.equals("tool_use") && (strBK = bd6.BK(b4Var, "name")) != null) {
                        bb3Var = new bb3(strBK, bd6.BK(b4Var, "tool_identifier"), bd6.BK(b4Var, "tool_origin"), new b08.b2(b4Var), (q14.n) b4Var.get("input"), bd6.BS(b4Var));
                    }
                    break;
                case -371072860:
                    if (strBK2.equals("tool_result")) {
                        String strBK3 = bd6.BK(b4Var, "tool_use_id");
                        String strBK4 = bd6.BK(b4Var, "name");
                        Object obj = b4Var.get("is_error");
                        q14.b9 b9Var = obj instanceof q14.b9 ? (q14.b9) obj : null;
                        bb3Var = new bb2(strBK3, strBK4, b9Var != null ? p70.q.H(q14.p.H(b9Var), Boolean.TRUE) : false, bd6.BS(b4Var));
                    }
                    break;
                case 3556653:
                    if (strBK2.equals("text")) {
                        String strBK5 = bd6.BK(b4Var, "text");
                        if (strBK5 == null) {
                            strBK5 = "";
                        }
                        Object obj2 = b4Var.get("citations");
                        ?? r6 = obj2 instanceof q14.f ? (q14.f) obj2 : 0;
                        if (r6 == 0) {
                            r6 = S;
                        }
                        ArrayList arrayList = new ArrayList();
                        for (Object obj3 : r6) {
                            if (obj3 instanceof q14.b4) {
                                arrayList.add(obj3);
                            }
                        }
                        ArrayList arrayList2 = new ArrayList(p52.b3.B5(arrayList, 10));
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj4 = arrayList.get(i);
                            i++;
                            arrayList2.add(D((q14.b4) obj4));
                        }
                        bb3Var = new bb0(strBK5, arrayList2);
                    }
                    break;
                case 1224578480:
                    if (strBK2.equals("thinking")) {
                        bb3Var = bb1.CH;
                    }
                    break;
            }
        }
        q14.n nVar = b4Var != null ? (q14.n) b4Var.get("flags") : null;
        if (nVar == null || (nVar instanceof q14.b1)) {
            nVar = null;
        }
        if (nVar != null) {
            q14.f fVar = nVar instanceof q14.f ? (q14.f) nVar : null;
            if (fVar != null) {
                S = new ArrayList(p52.b3.B5(fVar, 10));
                Iterator it = fVar.CF.iterator();
                while (it.hasNext()) {
                    Map mapSingletonMap = Collections.singletonMap("flag", (q14.n) it.next());
                    mapSingletonMap.getClass();
                    S.add(f1.F(new q14.b4(mapSingletonMap)));
                }
            } else {
                S = p52.v.S(bd4.CH);
            }
        }
        return new bb4(strBK2, b4Var != null ? bd6.BK(b4Var, "id") : null, b4Var != null ? G(b4Var, "name") : null, b4Var != null ? G(b4Var, "id") : null, B(b4Var), S, bb3Var);
    }

    public static kh D(q14.b4 b4Var) {
        String strBK;
        String strBK2 = bd6.BK(b4Var, "title");
        Object obj = b4Var.get("sources");
        q14.f fVar = obj instanceof q14.f ? (q14.f) obj : null;
        q14.n nVar = fVar != null ? (q14.n) p52.b2.C3(fVar) : null;
        q14.b4 b4Var2 = !(nVar instanceof q14.b4) ? null : (q14.b4) nVar;
        if (b4Var2 == null || (strBK = bd6.BK(b4Var2, "url")) == null) {
            strBK = bd6.BK(b4Var, "url");
        }
        return new kh(strBK2, strBK, bd6.B3(b4Var, "start_index"), bd6.B3(b4Var, "end_index"), bd6.BS(b4Var));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:111:0x0205  */
    /* JADX WARN: Code duplicated, block: B:132:0x0249  */
    /* JADX WARN: Code duplicated, block: B:133:0x024b  */
    /* JADX WARN: Code duplicated, block: B:135:0x0253  */
    /* JADX WARN: Code duplicated, block: B:136:0x0256  */
    /* JADX WARN: Code duplicated, block: B:71:0x0164  */
    public static bc4 F(q14.b4 b4Var) {
        bc4 bc0Var;
        Object obj;
        q14.b4 b4Var2;
        String strBK = bd6.BK(b4Var, "type");
        if (strBK != null) {
            switch (strBK) {
                case "message_stop":
                    bc0Var = new bc3();
                    break;
                case "message_delta":
                    Object obj2 = b4Var.get("delta");
                    q14.b4 b4Var3 = obj2 instanceof q14.b4 ? (q14.b4) obj2 : null;
                    bc0Var = new bb8(b4Var3 != null ? bd6.BK(b4Var3, "stop_reason") : null);
                    break;
                case "message_limit":
                    bc0Var = new bb9((q14.n) b4Var.get("message_limit"));
                    break;
                case "message_start":
                    Object obj3 = b4Var.get("message");
                    q14.b4 b4Var4 = obj3 instanceof q14.b4 ? (q14.b4) obj3 : null;
                    bc0Var = new bc2(b4Var4 != null ? bd6.BK(b4Var4, "uuid") : null, b4Var4 != null ? bd6.BK(b4Var4, "parent_uuid") : null, b4Var4 != null ? G(b4Var4, "model") : null, b4Var4 != null ? G(b4Var4, "uuid") : null);
                    break;
                case "content_block_stop":
                    bc0Var = new bb7(bd6.B3(b4Var, "index"));
                    break;
                case "content_block_delta":
                    Object obj4 = b4Var.get("delta");
                    q14.b4 b4Var5 = obj4 instanceof q14.b4 ? (q14.b4) obj4 : null;
                    Integer numB3 = bd6.B3(b4Var, "index");
                    bd2 bc9Var = null;
                    if (b4Var5 != null) {
                        String strBK2 = bd6.BK(b4Var5, "type");
                        if (strBK2 != null) {
                            switch (strBK2) {
                                case "text_delta":
                                    bc9Var = new bc9(bd6.BK(b4Var5, "text"));
                                    break;
                                case "citation_start_delta":
                                    Object obj5 = b4Var5.get("citation");
                                    q14.b4 b4Var6 = obj5 instanceof q14.b4 ? (q14.b4) obj5 : null;
                                    bc9Var = new bc6(b4Var6 != null ? bd6.BK(b4Var6, "uuid") : null, b4Var6 != null ? D(b4Var6) : null);
                                    break;
                                case "input_json_delta":
                                    bc9Var = new bc8(bd6.BK(b4Var5, "partial_json"));
                                    break;
                                case "citation_end_delta":
                                    bc9Var = new bc5(bd6.BK(b4Var5, "citation_uuid"));
                                    break;
                                case "flag_delta":
                                    bc9Var = new bc7(f1.F(b4Var5));
                                    break;
                                case "tool_use_block_update_delta":
                                    b08.b2 b2Var = new b08.b2(b4Var5);
                                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                                    for (Map.Entry entry : b4Var5.CF.entrySet()) {
                                        String str = (String) entry.getKey();
                                        q14.n nVar = (q14.n) entry.getValue();
                                        if (B.contains(str) && !(nVar instanceof q14.b1)) {
                                            linkedHashMap.put(entry.getKey(), entry.getValue());
                                        }
                                    }
                                    bc9Var = new bd0(b2Var, new q14.b4(linkedHashMap));
                                    break;
                                default:
                                    bc9Var = bd1.CH;
                                    break;
                            }
                        } else {
                            bc9Var = bd1.CH;
                        }
                    }
                    bc0Var = new bb5(numB3, bc9Var, B(b4Var5));
                    break;
                case "content_block_start":
                    Integer numB4 = bd6.B3(b4Var, "index");
                    Object obj6 = b4Var.get("content_block");
                    bc0Var = new bb6(numB4, C(obj6 instanceof q14.b4 ? (q14.b4) obj6 : null));
                    break;
                case "content_block_retract":
                    q14.n nVar2 = (q14.n) b4Var.get("from_index");
                    boolean z = false;
                    if (nVar2 != null && !(nVar2 instanceof q14.b1)) {
                        z = true;
                    }
                    bc0Var = new bc1(bd6.B3(b4Var, "from_index"), bd6.B3(b4Var, "trim_block_index"), bd6.B3(b4Var, "trim_trailing_chars"), z);
                    break;
                default:
                    bc0Var = new bc0();
                    break;
            }
        } else {
            bc0Var = new bc0();
        }
        Object obj7 = b4Var.get("delta");
        q14.b4 b4Var7 = obj7 instanceof q14.b4 ? (q14.b4) obj7 : null;
        boolean z8 = false;
        if (b4Var7 == null) {
            obj = b4Var.get("content_block");
            if (obj instanceof q14.b4) {
                b4Var2 = (q14.b4) obj;
            } else {
                b4Var2 = null;
            }
            if (b4Var2 != null && f1.D(b4Var2)) {
                z8 = true;
            }
        } else {
            if (!p70.q.H(b4Var7.get("type"), q14.p.D("flag_delta"))) {
                b4Var7 = null;
            }
            if (b4Var7 != null) {
                Object obj8 = b4Var.get("index");
                q14.b9 b9Var = obj8 instanceof q14.b9 ? (q14.b9) obj8 : null;
                if ((b9Var != null ? bd6.T(b9Var) : null) == null || !f1.F(b4Var7).LC()) {
                    z8 = true;
                }
            } else {
                obj = b4Var.get("content_block");
                if (obj instanceof q14.b4) {
                    b4Var2 = (q14.b4) obj;
                } else {
                    b4Var2 = null;
                }
                if (b4Var2 != null) {
                    z8 = true;
                }
            }
        }
        bc0Var.B = z8;
        return bc0Var;
    }

    public static String G(q14.b4 b4Var, String str) {
        Object obj = b4Var.get(str);
        q14.b9 b9Var = obj instanceof q14.b9 ? (q14.b9) obj : null;
        if (b9Var != null) {
            return q14.p.J(b9Var);
        }
        return null;
    }
}
