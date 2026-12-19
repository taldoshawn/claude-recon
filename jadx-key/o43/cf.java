package o43;

import android.os.Bundle;
import com.google.android.gms.common.api.ApiException;
import com.google.android.play.core.integrity.StandardIntegrityException;

/* JADX INFO: loaded from: classes7.dex */
public final class cf implements cg {
    @Override // o43.cg
    public final ApiException B(Bundle bundle) {
        int i = bundle.getInt("error");
        if (i == 0) {
            return null;
        }
        return new StandardIntegrityException(i, bundle.getBoolean("is.error.remediable"), null);
    }
}
