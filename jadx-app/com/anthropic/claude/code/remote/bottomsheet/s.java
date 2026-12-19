package com.anthropic.claude.code.remote.bottomsheet;

import f16.bq5;
import f16.bq6;
import f16.bq7;
import f16.bq8;
import f33.z1;

/* JADX INFO: loaded from: classes4.dex */
public abstract class s {
    public static final PickerSheetDestination B(bq8 bq8Var) {
        boolean zEquals = bq8Var.equals(bq7.CH);
        z1 z1Var = z1.CH;
        if (zEquals) {
            return new PickerSheetDestination.RepositorySelection(z1Var);
        }
        if (bq8Var.equals(bq6.CH)) {
            return new PickerSheetDestination.EnvironmentSelection(z1Var);
        }
        if (bq8Var.equals(bq5.CH)) {
            return new PickerSheetDestination.ConnectGitHub(z1Var);
        }
        o80.k.X();
        return null;
    }
}
