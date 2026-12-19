package f92;

import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public abstract class b0 {
    public static final c92.j[] B = {c92.j.CF, c92.j.CG, c92.j.CH, c92.j.CJ};
    public static Set C = p52.bc_.CF;

    public static final void B(int i) {
        C((i * 4) + p52.t.CD(B, c92.j.CJ));
    }

    public static final void C(int i) {
        c92.h hVar = c92.k.B;
        c92.k.B(B[i % 4], "Hub#" + (i / 4), null);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002e A[EDGE_INSN: B:14:0x002e->B:15:0x002f BREAK  A[LOOP:0: B:6:0x0012->B:12:0x0026]] */
    public static final String D(String str) {
        String str2;
        if (!p79.b5.C5(str, "/", false)) {
            str2 = null;
            break;
        }
        int i = 0;
        if (!p79.b5.C5(str, "//", false)) {
            while (true) {
                if (i >= str.length()) {
                    k26.b8.B(str);
                    str2 = str;
                    break;
                }
                char cCharAt = str.charAt(i);
                if (cCharAt == '\\' || Character.isISOControl(cCharAt)) {
                    str2 = null;
                    break;
                }
                i++;
            }
        } else {
            str2 = null;
            break;
        }
        if (str2 != null) {
            return str2;
        }
        if (str.length() == 0) {
            return null;
        }
        B(506);
        return null;
    }
}
