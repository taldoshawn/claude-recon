package j10;

import com.anthropic.claude.sessions.api.ScheduledTaskToolGrantSkipped;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public abstract class hq {
    public static final p79.v B = new p79.v("[a-z0-9_]{1,64}");

    public static final void B(d27.b bVar) {
        i93.m.BK(bVar, "Scheduled-task tool grant failed", null, 14);
    }

    public static final d27.c C(String str) {
        d27.c cVar = new d27.c(new ScheduledTaskToolGrantSkipped("scheduled-task tool grant skipped"));
        if (!B.H(str)) {
            str = null;
        }
        if (str == null) {
            str = "other";
        }
        Map mapSingletonMap = Collections.singletonMap("code", str);
        mapSingletonMap.getClass();
        i93.m.BK(cVar, "Scheduled-task tool grant failed", mapSingletonMap, 6);
        return cVar;
    }
}
