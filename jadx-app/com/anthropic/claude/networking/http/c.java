package com.anthropic.claude.networking.http;

import i22.bp;
import q41.bq;

/* JADX INFO: loaded from: classes5.dex */
public abstract class c {
    public static final b B(p69.b bVar) throws LocalSourceUnavailableException {
        try {
            bq bqVar = (bq) bVar.invoke();
            if (bqVar != null) {
                return new b(bqVar);
            }
            throw new LocalSourceUnavailableException(1, bp.ProviderReturnedNull, null);
        } catch (Exception e) {
            throw new LocalSourceUnavailableException(1, e);
        }
    }
}
