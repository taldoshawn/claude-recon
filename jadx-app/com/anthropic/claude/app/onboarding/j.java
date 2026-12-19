package com.anthropic.claude.app.onboarding;

import d37.cr;
import d51.d3;
import d89.cn;

/* JADX INFO: loaded from: classes3.dex */
public abstract class j {
    public static final i9.d B(OnboardingPage onboardingPage, d3 d3Var) {
        if (onboardingPage.equals(OnboardingPage.Intro.INSTANCE)) {
            i9.d dVar = cn.B;
            if (dVar != null) {
                return dVar;
            }
            i9.d dVar2 = new i9.d(1390139118, new cr((byte) 7), false);
            cn.B = dVar2;
            return dVar2;
        }
        if (onboardingPage.equals(OnboardingPage.Name.INSTANCE)) {
            i9.d dVar3 = cn.C;
            if (dVar3 != null) {
                return dVar3;
            }
            i9.d dVar4 = new i9.d(1635694117, new cr((byte) 6), false);
            cn.C = dVar4;
            return dVar4;
        }
        if (onboardingPage.equals(OnboardingPage.Grove.INSTANCE)) {
            i9.d dVar5 = cn.D;
            if (dVar5 != null) {
                return dVar5;
            }
            i9.d dVar6 = new i9.d(-1693710362, new cr((byte) 3), false);
            cn.D = dVar6;
            return dVar6;
        }
        if (onboardingPage.equals(OnboardingPage.Age.INSTANCE)) {
            i9.d dVar7 = cn.F;
            if (dVar7 != null) {
                return dVar7;
            }
            i9.d dVar8 = new i9.d(-728147545, new cr((byte) 5), false);
            cn.F = dVar8;
            return dVar8;
        }
        if (onboardingPage.equals(OnboardingPage.Phone.INSTANCE)) {
            i9.d dVar9 = cn.G;
            if (dVar9 != null) {
                return dVar9;
            }
            i9.d dVar10 = new i9.d(237415272, new cr((byte) 2), false);
            cn.G = dVar10;
            return dVar10;
        }
        if (onboardingPage.equals(OnboardingPage.JoinTeam.INSTANCE)) {
            i9.d dVar11 = cn.H;
            if (dVar11 != null) {
                return dVar11;
            }
            i9.d dVar12 = new i9.d(1202978089, new cr((byte) 4), false);
            cn.H = dVar12;
            return dVar12;
        }
        if (onboardingPage instanceof OnboardingPage.Subscription) {
            return new i9.d(-2126426390, new d48.f(onboardingPage, (byte) 1), true);
        }
        if (onboardingPage.equals(OnboardingPage.Permission.INSTANCE)) {
            return ((d51.b) d3Var).B;
        }
        if (onboardingPage.equals(OnboardingPage.Connectors.INSTANCE)) {
            return null;
        }
        o80.k.X();
        return null;
    }
}
