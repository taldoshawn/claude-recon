package j10;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public abstract class r0 {
    public static final ArrayList B;

    static {
        List listT = p52.v.T("thread", "channel", "mentions");
        ArrayList arrayList = new ArrayList(p52.b3.B5(listT, 10));
        Iterator it = listT.iterator();
        while (it.hasNext()) {
            arrayList.add("<event source=\"slack-" + ((String) it.next()) + "\"");
        }
        B = arrayList;
    }

    public static final b4 B(String str) {
        String str2;
        String string = p79.x.FG(str).toString();
        p61.c cVar = b5.CL;
        cVar.getClass();
        p52.d dVar = new p52.d(cVar, (byte) 0);
        while (dVar.hasNext()) {
            b5 b5Var = (b5) dVar.next();
            String str3 = b5Var.CF;
            if (str3 != null && (str2 = b5Var.CG) != null && p79.b5.C5(string, str3, false) && p79.b5.BW(string, str2, false)) {
                return new b4(b5Var, p79.x.FG(string.substring(str3.length(), string.length() - str2.length())).toString());
            }
        }
        return null;
    }

    public static final String C(String str) {
        String string = p79.x.FG(str).toString();
        if (p79.b5.C5(string, "<wake reason=\"external-event\"", false) && p79.b5.BW(string, "</wake>", false)) {
            String strDH = p79.x.DH(string, "</wake>");
            int iCW = p79.x.CW(strDH, '>', 0, 6);
            Integer numValueOf = Integer.valueOf(iCW);
            if (iCW < 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                String string2 = p79.x.FG(strDH.substring(numValueOf.intValue() + 1)).toString();
                if (p79.b5.C5(string2, "<event ", false) && p79.b5.BW(string2, "</event>", false) && p79.x.DR(string2, new String[]{"<event "}, 0, 6).size() == 2 && p79.x.DR(string2, new String[]{"</event>"}, 0, 6).size() == 2) {
                    return string2;
                }
            }
        }
        return null;
    }
}
