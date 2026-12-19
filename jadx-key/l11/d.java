package l11;

import com.anthropic.voice.VoiceError;
import d54.ss;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import l09.lj;
import p52.b3;
import p52.bl;
import p79.b5;

/* JADX INFO: loaded from: classes6.dex */
public abstract class d {
    public static final p79.v B = new p79.v("[A-Za-z0-9-]+");
    public static final p79.v C = new p79.v("[\\x20-\\x7E]*");
    public static final LinkedHashMap D;
    public static final List F;
    public static final LinkedHashMap G;
    public static final LinkedHashMap H;

    static {
        List listT = p52.v.T("Host", "Connection", "Upgrade", "Origin", "Content-Length", "Transfer-Encoding", "TE", "Trailer", "Keep-Alive", "Expect");
        int iB7 = bl.B7(b3.B5(listT, 10));
        if (iB7 < 16) {
            iB7 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iB7);
        for (Object obj : listT) {
            String lowerCase = ((String) obj).toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            linkedHashMap.put(lowerCase, obj);
        }
        D = linkedHashMap;
        F = p52.v.T("Sec-", "Proxy-");
        List listT2 = p52.v.T("Accept-Language", "x-config-keyterms", "x-config-diarization");
        int iB8 = bl.B7(b3.B5(listT2, 10));
        if (iB8 < 16) {
            iB8 = 16;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iB8);
        for (Object obj2 : listT2) {
            String lowerCase2 = ((String) obj2).toLowerCase(Locale.ROOT);
            lowerCase2.getClass();
            linkedHashMap2.put(lowerCase2, obj2);
        }
        G = linkedHashMap2;
        List listT3 = p52.v.T("Cookie", "x-session-key", "x-api-key");
        int iB9 = bl.B7(b3.B5(listT3, 10));
        if (iB9 < 16) {
            iB9 = 16;
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(iB9);
        for (Object obj3 : listT3) {
            String lowerCase3 = ((String) obj3).toLowerCase(Locale.ROOT);
            lowerCase3.getClass();
            linkedHashMap3.put(lowerCase3, obj3);
        }
        H = linkedHashMap3;
        Pattern.compile("[\\x21-\\x7E]+").getClass();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x006d  */
    /* JADX WARN: Code duplicated, block: B:20:0x007a  */
    /* JADX WARN: Code duplicated, block: B:22:0x0086  */
    /* JADX WARN: Code duplicated, block: B:23:0x008b  */
    /* JADX WARN: Code duplicated, block: B:26:0x0098  */
    /* JADX WARN: Code duplicated, block: B:30:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:70:0x00ae A[EDGE_INSN: B:70:0x00ae->B:28:0x00ae BREAK  A[LOOP:1: B:24:0x0091->B:72:?], SYNTHETIC] */
    public static final LinkedHashMap B(Map map, lj ljVar, String str, boolean z) throws VoiceError.Unsupported {
        String str2;
        Iterator it;
        Object next;
        String str3;
        String strN;
        String lowerCase;
        String str4;
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        HashMap map2 = new HashMap();
        Set setEntrySet = linkedHashMap.entrySet();
        setEntrySet.getClass();
        int i = 0;
        for (Object obj : setEntrySet) {
            int i24 = i + 1;
            if (i < 0) {
                p52.v.B3();
                throw null;
            }
            Map.Entry entry = (Map.Entry) obj;
            entry.getClass();
            String str5 = (String) entry.getKey();
            String str6 = (String) entry.getValue();
            if (str5 == null || !B.H(str5)) {
                throw C(str, "a header, number " + i24 + " in the map's order, whose name is not one or more ASCII letters, digits and hyphens.");
            }
            String lowerCase2 = str5.toLowerCase(Locale.ROOT);
            lowerCase2.getClass();
            if (!z) {
                LinkedHashMap linkedHashMap2 = H;
                if (linkedHashMap2.containsKey(lowerCase2)) {
                    strN = linkedHashMap2.get(lowerCase2) + ". Credentials belong in the client's auth.";
                } else if (z && b5.BW(lowerCase2, "authorization", false)) {
                    strN = "every name that ends with Authorization. Credentials belong in the client's auth.";
                } else {
                    str2 = (String) D.get(lowerCase2);
                    if (str2 != null) {
                        strN = str2.concat(".");
                    } else {
                        it = F.iterator();
                        do {
                            next = null;
                            if (!it.hasNext()) {
                                break;
                            }
                            next = it.next();
                            lowerCase = ((String) next).toLowerCase(Locale.ROOT);
                            lowerCase.getClass();
                        } while (!b5.C5(lowerCase2, lowerCase, false));
                        str3 = (String) next;
                        strN = null;
                        if (str3 != null) {
                            strN = ss.N("every name that begins with ", str3, ".");
                        }
                    }
                }
            } else if (z) {
                str2 = (String) D.get(lowerCase2);
                if (str2 != null) {
                    strN = str2.concat(".");
                } else {
                    it = F.iterator();
                    do {
                        next = null;
                        if (!it.hasNext()) {
                            break;
                            break;
                        }
                        next = it.next();
                        lowerCase = ((String) next).toLowerCase(Locale.ROOT);
                        lowerCase.getClass();
                    } while (!b5.C5(lowerCase2, lowerCase, false));
                    str3 = (String) next;
                    strN = null;
                    if (str3 != null) {
                        strN = ss.N("every name that begins with ", str3, ".");
                    }
                }
            } else {
                str2 = (String) D.get(lowerCase2);
                if (str2 != null) {
                    strN = str2.concat(".");
                } else {
                    it = F.iterator();
                    do {
                        next = null;
                        if (!it.hasNext()) {
                            break;
                            break;
                        }
                        next = it.next();
                        lowerCase = ((String) next).toLowerCase(Locale.ROOT);
                        lowerCase.getClass();
                    } while (!b5.C5(lowerCase2, lowerCase, false));
                    str3 = (String) next;
                    strN = null;
                    if (str3 != null) {
                        strN = ss.N("every name that begins with ", str3, ".");
                    }
                }
            }
            if (strN != null) {
                throw C(str, "a refused header, number " + i24 + " in the map's order. Refused: " + strN);
            }
            if (ljVar == lj.CH && (str4 = (String) G.get(lowerCase2)) != null) {
                throw C(str, z7.d.M(i24, "a header, number ", " in the map's order, that is refused on a dictation's dial, where the server would read it as a setting of the speech recognizer: ", str4, ". Leave it out when the product is Dictation."));
            }
            Integer num = (Integer) map2.put(lowerCase2, Integer.valueOf(i24));
            if (num != null) {
                throw C(str, e8.l.V("two headers, numbers ", num.intValue(), i24, " and ", " in the map's order, whose names differ only in the case of their letters."));
            }
            if (str6 != null && C.H(str6) && !p79.x.DT(str6, ' ')) {
                i = i24;
                if (p79.x.CK(str6, ' ')) {
                }
            }
            throw C(str, "a header, number " + i24 + " in the map's order, whose value is missing, holds a character outside U+0020 to U+007E (printable ASCII), or begins or ends with a space.");
        }
        return linkedHashMap;
    }

    public static final VoiceError.Unsupported C(String str, String str2) {
        return r.C("The client's " + str + " returned " + str2);
    }
}
