package j10;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public abstract class hp {
    public static final p79.v B = k33.b1.BF("[\\s\\p{Z}\\uFEFF_-]+", p52.bc_.CF);
    public static final HashSet C;
    public static final HashSet D;
    public static final String F;
    public static final HashSet G;
    public static final ArrayList H;

    static {
        Set setD9 = p52.t.D9(new String[]{"claude-code-remote", "bf7c680d-5fdc-5ef4-b4a0-abadb619bf0a", "ccr-slack-thread", "cowork", "projects", "remote-devices", "slackbot"});
        HashSet hashSet = new HashSet();
        Iterator it = setD9.iterator();
        while (it.hasNext()) {
            hashSet.add(B((String) it.next()));
        }
        C = hashSet;
        Set setD10 = p52.t.D9(new String[]{"claude-browser", "claude-in-chrome"});
        HashSet hashSet2 = new HashSet();
        Iterator it2 = setD10.iterator();
        while (it2.hasNext()) {
            hashSet2.add(B((String) it2.next()));
        }
        D = hashSet2;
        F = B("scheduled-tasks");
        Set setD11 = p52.t.D9(new String[]{"create-scheduled-task", "update-scheduled-task"});
        HashSet hashSet3 = new HashSet();
        Iterator it3 = setD11.iterator();
        while (it3.hasNext()) {
            hashSet3.add(B((String) it3.next()));
        }
        G = hashSet3;
        List listT = p52.v.T("create", "update", "delete", "fire");
        ArrayList arrayList = new ArrayList(p52.b3.B5(listT, 10));
        Iterator it4 = listT.iterator();
        while (it4.hasNext()) {
            arrayList.add(B(((String) it4.next()) + "-trigger"));
        }
        H = arrayList;
    }

    public static final String B(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return B.K(lowerCase, "");
    }
}
