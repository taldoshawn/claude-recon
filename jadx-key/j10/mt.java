package j10;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public interface mt {
    static i22.n F(mt mtVar, String str, List list, Boolean bool, String str2, ArrayList arrayList, List list2, String str3, int i) {
        if ((i & 2) != 0) {
            list = null;
        }
        if ((i & 4) != 0) {
            bool = null;
        }
        if ((i & 8) != 0) {
            str2 = null;
        }
        if ((i & 16) != 0) {
            arrayList = null;
        }
        if ((i & 64) != 0) {
            list2 = null;
        }
        if ((i & 128) != 0) {
            str3 = null;
        }
        i22.m mVar = new i22.m(i22.bh.CF, "v1/code/sessions/watch");
        mVar.H("Accept", "text/event-stream");
        mVar.S("resume_token", str);
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                mVar.S("tags", (String) it.next());
            }
        }
        mVar.R("include_trigger_sessions", bool);
        if (str2 == null) {
            str2 = null;
        }
        mVar.S("trigger_id", str2);
        if (arrayList != null) {
            int size = arrayList.size();
            int i24 = 0;
            while (i24 < size) {
                Object obj = arrayList.get(i24);
                i24++;
                mVar.S("session_ids", (String) obj);
            }
        }
        if (list2 != null) {
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                mVar.S("exclude_tags", (String) it2.next());
            }
        }
        mVar.S("notices", str3);
        return mVar.C();
    }
}
