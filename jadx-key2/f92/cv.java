package f92;

import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public abstract class cv {
    public static final Set B;
    public static final LinkedHashSet C;

    static {
        Set setD9 = p52.t.D9(new String[]{"park_device_reauth", "cowork_read_device_reauth"});
        B = setD9;
        C = p52.bs.B9(p52.bs.B9(setD9, "park_reauth"), "cowork_read_reauth");
    }
}
