package i93;

import d54.ss;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes5.dex */
public final class c0 implements w {
    public final i86.v B;
    public final String C;
    public final OkHttpClient D;
    public final OkHttpClient F;

    public c0(OkHttpClient okHttpClient, i22.k kVar, String str) {
        q20.bn bnVarC = okHttpClient.C();
        bnVarC.N = new i17.v(okHttpClient.M);
        bnVarC.L = false;
        bnVarC.M = false;
        p80.h hVar = p80.j.CG;
        bnVarC.G(0L);
        OkHttpClient okHttpClient2 = new OkHttpClient(bnVarC);
        this.B = new i86.v(1, new i23.l(kVar, null, 6), null, "", "120382dacd99", 0, (byte) 5);
        this.C = str;
        q20.bn bnVarC2 = okHttpClient2.C();
        bnVarC2.L = false;
        bnVarC2.M = false;
        bnVarC2.B8 = Long.MAX_VALUE;
        OkHttpClient okHttpClient3 = new OkHttpClient(bnVarC2);
        OkHttpClient okHttpClient4 = okHttpClient3.R != SocketFactory.getDefault() ? null : okHttpClient3;
        if (okHttpClient4 != null) {
            q20.bn bnVarC3 = okHttpClient4.C();
            bnVarC3.H(dn.B);
            bnVarC3.C = new q20.s(0, 1L, TimeUnit.SECONDS);
            okHttpClient3 = new OkHttpClient(bnVarC3);
        }
        this.D = okHttpClient3;
        q20.bn bnVarC4 = okHttpClient3.C();
        bnVarC4.B3 = q21.l.D(p80.l.W(4, p80.m.SECONDS));
        this.F = new OkHttpClient(bnVarC4);
    }

    @Override // i93.w
    public final bx B(ck ckVar, cl clVar) {
        final bz bzVar = new bz(ckVar, clVar, this, (byte) 0);
        final String str = this.C;
        return new w() { // from class: i93.dm
            @Override // i93.w
            public final bx B(ck ckVar2, cl clVar2) {
                String str2 = str;
                bz bzVar2 = bzVar;
                if (clVar2 != null) {
                    int length = clVar2.B.length();
                    if (1 > length || length >= 8193) {
                        return null;
                    }
                    String str3 = clVar2.B;
                    for (int i = 0; i < str3.length(); i++) {
                        char cCharAt = str3.charAt(i);
                        if ('!' > cCharAt || cCharAt >= 127 || cCharAt == ',') {
                            return null;
                        }
                    }
                }
                i22.m mVar = new i22.m(i22.bh.CF, "api/ws/organizations/{organization_id}/remote_browser/watch");
                mVar.N("organization_id", str2);
                String strN = ckVar2.CF;
                if (clVar2 != null) {
                    strN = ss.N(strN, ", ", clVar2.B);
                }
                mVar.H("Sec-WebSocket-Protocol", strN);
                mVar.P = true;
                i22.n nVarC = mVar.C();
                try {
                    dl dlVar = new dl();
                    dlVar.F = (f34.g) bzVar2.invoke(ckVar2, nVarC, dlVar);
                    return dlVar;
                } catch (IOException | IllegalArgumentException unused) {
                    return null;
                }
            }
        }.B(ckVar, clVar);
    }
}
