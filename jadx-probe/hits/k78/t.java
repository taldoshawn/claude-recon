package k78;

import com.anthropic.claude.core.telemetry.ClaudeRegionUnavailableException;
import d2.fn;
import d37.b5;
import d54.fs;
import g59.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import l09.dt;
import p52.b2;
import p52.b3;
import p52.bk;
import p70.b8;
import p79.x;

/* JADX INFO: loaded from: classes6.dex */
public final class t implements dt {
    public static final Set CH = p52.t.D9(new String[]{"active_playback_usages", "held_active_playback_usages"});
    public static final Map CJ;
    public static final String CK;
    public static final Set CL;
    public final p69.m CF;
    public final p69.k CG;

    static {
        Map mapSingletonMap = Collections.singletonMap("call_terminal_connection_loss", "bell_terminal_connection_loss");
        mapSingletonMap.getClass();
        CJ = mapSingletonMap;
        CK = b8.B(ClaudeRegionUnavailableException.class).D();
        CL = p52.t.D9(new String[]{"UnknownHostException", "ConnectException", "NoRouteToHostException", "SocketTimeoutException", "SocketException", "InterruptedIOException", "EOFException", "SSLException", "SSLHandshakeException", "SSLPeerUnverifiedException", "StreamResetException", "ConnectionShutdownException"});
    }

    public t() {
        fs fsVar = new fs((byte) 12);
        s sVar = new s((byte) 0);
        this.CF = fsVar;
        this.CG = sVar;
    }

    @Override // l09.dt
    public final void B(b08.d dVar) {
        Set set = CL;
        List list = (List) dVar.CJ;
        if (b2.BQ(set, b2.C3(list)) || b2.BQ(list, CK)) {
            return;
        }
        int iX = fn.X(dVar.CF);
        z zVar = (iX == 0 || iX == 1) ? z.CF : iX != 2 ? z.CH : z.CG;
        Throwable th = (Throwable) dVar.CG;
        String str = (String) dVar.CH;
        Map mapT = b5.T("engine", "voice_sdk", bk.BD((Map) dVar.CK, CH));
        List<String> list2 = (List) dVar.CL;
        ArrayList arrayList = null;
        if (list2 != null) {
            arrayList = new ArrayList(b3.B5(list2, 10));
            for (String str2 : list2) {
                String str3 = (String) CJ.get(str2);
                if (str3 != null) {
                    str2 = str3;
                }
                arrayList.add(str2);
            }
        }
        this.CF.X5(th, str, zVar, mapT, arrayList);
    }

    @Override // l09.dt
    public final void C(String str, String str2, Map map) {
        this.CG.invoke(str, str2, bk.BD(map, CH));
    }

    @Override // l09.dt
    public final String D(String str) {
        ArrayList arrayList = v.B;
        if (x.CF(str, "Voice call: ", false)) {
            ArrayList arrayList2 = v.B;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                p51.k kVar = (p51.k) obj;
                String str2 = (String) kVar.CF;
                str = p79.b5.C1(str, "Voice call: " + str2, (String) kVar.CG, false);
            }
        }
        return str;
    }
}
