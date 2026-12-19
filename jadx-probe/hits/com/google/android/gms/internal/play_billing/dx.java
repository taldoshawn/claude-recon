package com.google.android.gms.internal.play_billing;

import n96.fs;
import n96.ft;

/* JADX INFO: loaded from: classes5.dex */
public final class dx extends c4 implements n96.f1 {
    private static final dx zzb;
    private int zzd;
    private boolean zze;
    private boolean zzf;

    static {
        dx dxVar = new dx();
        zzb = dxVar;
        c4.M(dx.class, dxVar);
    }

    private dx() {
    }

    @Override // com.google.android.gms.internal.play_billing.c4
    public final Object T(int i, Object obj, Object obj2) {
        int i24 = i - 1;
        if (i24 == 0) {
            return (byte) 1;
        }
        if (i24 == 2) {
            return c4.B6(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i24 == 3) {
            return new dx();
        }
        ft ftVar = null;
        if (i24 == 4) {
            return new fs(ftVar);
        }
        if (i24 == 5) {
            return zzb;
        }
        throw null;
    }
}
