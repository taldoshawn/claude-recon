package com.anthropic.claude.app.onboarding;

import b70.b4;
import b70.b5;
import d37.g7;
import d50.bq;
import d51.bl;
import d51.d3;
import d51.s;
import g66.bg;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p51.p;
import p52.b2;
import p52.t;
import p70.q;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements l55.c {
    public static final Set K5 = t.D9(new String[]{"permission", "grove"});
    public static final Set K6 = t.D9(new String[]{"intro", "name", "age"});
    public final bl CF;
    public final d3 CG;
    public final b4 CH;
    public final d51.t CJ;
    public final b5 CK;
    public final s CL;
    public final s CM;
    public final s CN;
    public final s CP;
    public final boolean JX;
    public final b72.g JZ;
    public final s K0;
    public final s K1;
    public final g7 K2;
    public final p K3;
    public final p K4 = p51.j.D(new b72.h(this, 27));

    public b(d51.n nVar, bl blVar, d3 d3Var, b4 b4Var, d51.t tVar, b5 b5Var, s sVar, s sVar2, s sVar3, s sVar4, b4 b4Var2, boolean z, b72.g gVar, s sVar5, s sVar6, g7 g7Var) throws Exception {
        this.CF = blVar;
        this.CG = d3Var;
        this.CH = b4Var;
        this.CJ = tVar;
        this.CK = b5Var;
        this.CL = sVar;
        this.CM = sVar2;
        this.CN = sVar3;
        this.CP = sVar4;
        this.JX = z;
        this.JZ = gVar;
        this.K0 = sVar5;
        this.K1 = sVar6;
        this.K2 = g7Var;
        this.K3 = p51.j.D(new bq(this, nVar, (byte) 1));
        if (z || !B().contains(OnboardingPage.JoinTeam.INSTANCE)) {
            return;
        }
        b4Var2.invoke();
    }

    public final List B() {
        return (List) this.K4.getValue();
    }

    public final OnboardingPage C(ArrayList arrayList) {
        Object obj;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            obj = null;
            if (i >= size) {
                break;
            }
            obj = arrayList.get(i);
            i++;
            OnboardingPage onboardingPage = (OnboardingPage) obj;
            if (q.H(onboardingPage, OnboardingPage.Phone.INSTANCE)) {
                bl blVar = this.CF;
                if (!blVar.M || ((bg) blVar.T).F()) {
                }
            }
            if (!q.H(onboardingPage, OnboardingPage.JoinTeam.INSTANCE) || D()) {
                break;
            }
        }
        OnboardingPage onboardingPage2 = (OnboardingPage) obj;
        return onboardingPage2 == null ? (OnboardingPage) b2.C3(arrayList) : onboardingPage2;
    }

    public final boolean D() {
        return ((Boolean) this.CN.invoke()).booleanValue() && ((Boolean) this.JZ.invoke()).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0054  */
    public final ArrayList F(OnboardingPage onboardingPage, List list) {
        boolean z;
        Iterator it = B().iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (((OnboardingPage) it.next()).getId().equals(onboardingPage.getId())) {
                break;
            }
            i++;
        }
        OnboardingPage.Grove grove = OnboardingPage.Grove.INSTANCE;
        if (!((Boolean) this.CM.invoke()).booleanValue()) {
            grove = null;
        }
        if (((Boolean) this.CP.invoke()).booleanValue()) {
            OnboardingPage.JoinTeam.INSTANCE.getClass();
            z = list.contains("join_team");
        }
        if (i != -1) {
            List listBT = b2.BT(B(), i + 1);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listBT) {
                OnboardingPage onboardingPage2 = (OnboardingPage) obj;
                if (!onboardingPage2.equals(grove) && (!z || !(onboardingPage2 instanceof OnboardingPage.Subscription))) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }
        List listB = B();
        ArrayList arrayList2 = new ArrayList();
        boolean z8 = false;
        for (Object obj2 : listB) {
            if (z8) {
                arrayList2.add(obj2);
            } else if (q.H((OnboardingPage) obj2, OnboardingPage.JoinTeam.INSTANCE)) {
                arrayList2.add(obj2);
                z8 = true;
            }
        }
        List listBT2 = b2.BT(arrayList2, 1);
        boolean z10 = true;
        if (!listBT2.isEmpty()) {
            Iterator it2 = listBT2.iterator();
            while (it2.hasNext()) {
                if (list.contains(((OnboardingPage) it2.next()).getId())) {
                    z10 = false;
                    break;
                }
            }
        }
        List listB2 = B();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : listB2) {
            OnboardingPage onboardingPage3 = (OnboardingPage) obj3;
            if (!list.contains(onboardingPage3.getId()) && !onboardingPage3.equals(grove) && (!z || !(onboardingPage3 instanceof OnboardingPage.Subscription))) {
                if (!onboardingPage3.equals(OnboardingPage.JoinTeam.INSTANCE) || z10) {
                    arrayList3.add(obj3);
                }
            }
        }
        return arrayList3;
    }
}
