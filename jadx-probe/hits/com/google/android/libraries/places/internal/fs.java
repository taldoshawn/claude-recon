package com.google.android.libraries.places.internal;

import o23.kw;
import o23.mp;

/* JADX INFO: loaded from: classes7.dex */
public final class fs extends hx implements mp {
    private static final fs zzg;
    private int zzb;
    private kk zzd;
    private String zze = "";
    private kk zzf;

    static {
        fs fsVar = new fs();
        zzg = fsVar;
        hx.B2(fs.class, fsVar);
    }

    private fs() {
    }

    public static fs BW() {
        return zzg;
    }

    @Override // com.google.android.libraries.places.internal.hx
    public final Object BL(int i, Object obj, Object obj2) {
        int i24 = i - 1;
        if (i24 == 2) {
            return hx.B3(zzg, "\u0000\u0003\u0000\u0001\u0001\u0006\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0004Ȉ\u0006ဉ\u0003", new Object[]{"zzb", "zzd", "zze", "zzf"});
        }
        if (i24 == 3) {
            return new fs();
        }
        byte[] bArr = null;
        if (i24 == 4) {
            return new kw(bArr);
        }
        if (i24 == 5) {
            return zzg;
        }
        if (i24 != 6) {
            return null;
        }
        return hx.B0(fs.class);
    }

    public final boolean BP() {
        return (this.zzb & 1) != 0;
    }

    public final kk BQ() {
        kk kkVar = this.zzd;
        return kkVar == null ? kk.BR() : kkVar;
    }

    public final String BR() {
        return this.zze;
    }

    public final boolean BS() {
        return (this.zzb & 8) != 0;
    }

    public final kk BT() {
        kk kkVar = this.zzf;
        return kkVar == null ? kk.BR() : kkVar;
    }
}
