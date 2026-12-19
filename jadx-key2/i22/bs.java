package i22;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class bs {
    public final List B;
    public final String C;
    public final q41.p[] D;
    public final Long F;

    public bs(List list, String str) {
        Long lValueOf;
        this.B = list;
        this.C = "multipart/form-data; boundary=".concat(str);
        int size = list.size() + 1;
        q41.p[] pVarArr = new q41.p[size];
        for (int i = 0; i < size; i++) {
            q41.l lVar = new q41.l();
            if (i > 0) {
                lVar.G4("\r\n");
            }
            lVar.G4("--");
            lVar.G4(str);
            if (i == this.B.size()) {
                lVar.G4("--");
                lVar.G4("\r\n");
            } else {
                cc ccVar = (cc) this.B.get(i);
                lVar.G4("\r\n");
                lVar.G4("Content-Disposition: form-data; name=\"");
                lVar.G4(ccVar.B);
                lVar.G4("\"");
                String string = ccVar.C;
                if (string != null) {
                    lVar.G4("; filename=\"");
                    for (int i24 = 0; i24 < string.length(); i24++) {
                        char cCharAt = string.charAt(i24);
                        if (cCharAt == '\"' || cCharAt == '\r' || cCharAt == '\n') {
                            StringBuilder sb = new StringBuilder(string.length() + 8);
                            int length = string.length();
                            for (int i39 = 0; i39 < length; i39++) {
                                char cCharAt2 = string.charAt(i39);
                                if (cCharAt2 == '\n') {
                                    sb.append("%0A");
                                } else if (cCharAt2 == '\r') {
                                    sb.append("%0D");
                                } else if (cCharAt2 != '\"') {
                                    sb.append(cCharAt2);
                                } else {
                                    sb.append("%22");
                                }
                            }
                            string = sb.toString();
                            break;
                        }
                    }
                    lVar.G4(string);
                    lVar.G4("\"");
                }
                lVar.G4("\r\n");
                String str2 = ccVar.D.B;
                if (str2 != null) {
                    lVar.G4("Content-Type: ");
                    lVar.G4(str2);
                    lVar.G4("\r\n");
                }
                lVar.G4("\r\n");
            }
            pVarArr[i] = lVar.DM(lVar.CG);
        }
        this.D = pVarArr;
        long jLongValue = 0;
        for (int i100 = 0; i100 < size; i100++) {
            jLongValue += (long) pVarArr[i100].L();
        }
        Iterator it = this.B.iterator();
        while (it.hasNext()) {
            Long l = ((cc) it.next()).D.C;
            lValueOf = null;
            if (l == null) {
                this.F = lValueOf;
            }
            jLongValue += l.longValue();
        }
        lValueOf = Long.valueOf(jLongValue);
        this.F = lValueOf;
    }

    public final Long B() {
        return this.F;
    }

    public final String C() {
        return this.C;
    }
}
