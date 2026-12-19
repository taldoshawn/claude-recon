package q80;

import io.sentry.hl;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public abstract class c {
    public static final HashMap B;

    static {
        HashMap map = new HashMap();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(c.class.getResourceAsStream("/org/commonmark/internal/util/entities.txt"), StandardCharsets.UTF_8));
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        bufferedReader.close();
                        map.put("NewLine", "\n");
                        B = map;
                        return;
                    } else if (!line.isEmpty()) {
                        int iIndexOf = line.indexOf("=");
                        map.put(line.substring(0, iIndexOf), line.substring(iIndexOf + 1));
                    }
                } catch (Throwable th) {
                    try {
                        bufferedReader.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
                hl.J("Failed reading data for HTML named character references", e);
            }
        } catch (IOException e) {
            hl.J("Failed reading data for HTML named character references", e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0033  */
    public static String B(String str) {
        int i;
        if (str.startsWith("&") && str.endsWith(";")) {
            String strS = j7.b.S(1, 1, str);
            if (strS.startsWith("#")) {
                String strSubstring = strS.substring(1);
                if (strSubstring.startsWith("x")) {
                    strSubstring = strSubstring.substring(1);
                    i = 16;
                } else {
                    i = 10;
                    if (strSubstring.startsWith("X")) {
                        strSubstring = strSubstring.substring(1);
                        i = 16;
                    }
                }
                try {
                    int i24 = Integer.parseInt(strSubstring, i);
                    return i24 != 0 ? new String(Character.toChars(i24)) : "�";
                } catch (IllegalArgumentException unused) {
                    return "�";
                }
            }
            String str2 = (String) B.get(strS);
            if (str2 != null) {
                return str2;
            }
        }
        return str;
    }
}
