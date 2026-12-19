package com.anthropic.claude.usage.navigation;

import com.anthropic.router.model.Destination;

/* JADX INFO: loaded from: classes2.dex */
public interface UsagePage extends Destination {
    public static final PlanUsage B = null;
    public static final PlanUsageTransactions C = null;
    public static final String a = "com.anthropic.claude.usage.navigation.UsagePage\nsm0m1";

    @Override // g32.j
    default int B() {
        return 3;
    }

    @Override // com.anthropic.router.model.Destination
    default int BD() {
        return 2;
    }
}
