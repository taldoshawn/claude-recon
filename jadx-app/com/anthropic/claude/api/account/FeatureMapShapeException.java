package com.anthropic.claude.api.account;

import kotlinx.serialization.SerializationException;

/* JADX INFO: loaded from: classes3.dex */
public final class FeatureMapShapeException extends SerializationException {
    public FeatureMapShapeException(String str) {
        super("GrowthBook feature map must be a JSON object but was ".concat(str));
    }
}
