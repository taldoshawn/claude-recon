package j10;

import d54.ss;
import java.util.LinkedHashMap;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public abstract class dl {
    public static final Set B = p52.t.D9(new String[]{"command-message", "command-name", "command-args", "skill-format"});

    /* JADX WARN: Code duplicated, block: B:32:0x0098  */
    public static final LinkedHashMap B(String str) {
        CharSequence charSequenceSubSequence;
        int iCX;
        CharSequence charSequenceSubSequence2;
        CharSequence charSequenceSubSequence3;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int length = str.length();
        int i = 0;
        while (true) {
            charSequenceSubSequence = "";
            if (i >= length) {
                break;
            }
            if (!C(str.charAt(i))) {
                charSequenceSubSequence = str.subSequence(i, str.length());
                break;
            }
            i++;
        }
        String string = charSequenceSubSequence.toString();
        while (string.length() > 0) {
            int iCW = p79.x.CW(string, '>', 0, 6);
            if (string.charAt(0) == '<' && iCW >= 0) {
                String strSubstring = string.substring(1, iCW);
                if (B.contains(strSubstring) && !linkedHashMap.containsKey(strSubstring)) {
                    String strSubstring2 = string.substring(iCW + 1);
                    String strN = ss.N("</", strSubstring, ">");
                    if (strSubstring.equals("command-args")) {
                        int length2 = strSubstring2.length() - 1;
                        if (length2 < 0) {
                            charSequenceSubSequence3 = "";
                            break;
                        }
                        while (true) {
                            int i24 = length2 - 1;
                            if (!C(strSubstring2.charAt(length2))) {
                                charSequenceSubSequence3 = strSubstring2.subSequence(0, length2 + 1);
                                break;
                            }
                            length2 = i24;
                            if (i24 < 0) {
                                charSequenceSubSequence3 = "";
                                break;
                            }
                        }
                        if (p79.b5.BW(charSequenceSubSequence3.toString(), strN, false)) {
                            iCX = p79.x.D4(strSubstring2, strN, 0, 6);
                        } else {
                            iCX = p79.x.CX(strSubstring2, strN, 0, false, 6);
                        }
                    } else {
                        iCX = p79.x.CX(strSubstring2, strN, 0, false, 6);
                    }
                    if (iCX >= 0) {
                        linkedHashMap.put(strSubstring, strSubstring2.substring(0, iCX));
                        String strSubstring3 = strSubstring2.substring(iCX + strN.length());
                        int length3 = strSubstring3.length();
                        int i39 = 0;
                        while (true) {
                            charSequenceSubSequence2 = "";
                            if (i39 >= length3) {
                                break;
                            }
                            if (!C(strSubstring3.charAt(i39))) {
                                charSequenceSubSequence2 = strSubstring3.subSequence(i39, strSubstring3.length());
                                break;
                            }
                            i39++;
                        }
                        string = charSequenceSubSequence2.toString();
                    }
                }
            }
            return null;
        }
        return linkedHashMap;
    }

    public static final boolean C(char c) {
        if (c != ' ') {
            return '\t' <= c && c < 14;
        }
        return true;
    }

    public static final String D(String str) {
        int length = str.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            int i24 = i;
            if (z) {
                i24 = length;
            }
            boolean zC = C(str.charAt(i24));
            if (z) {
                if (!zC) {
                    break;
                }
                length--;
            } else if (zC) {
                i++;
            } else {
                z = true;
            }
        }
        return d98.fq.J(length, 1, i, str);
    }
}
