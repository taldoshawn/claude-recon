package com.anthropic.claude.settings;

import g16.b2;
import h9.bf;
import h9.bs;
import h9.l;
import h9.m;
import j20.bk;
import j20.br;
import j20.bt;
import j20.bv;
import j20.bw;
import j20.c1;
import j20.t;
import java.util.ArrayList;
import java.util.List;
import org.chromium.net.R;
import p52.b3;

/* JADX INFO: loaded from: classes6.dex */
public abstract class g {
    public static final SettingsAppScreen B(c1 c1Var) {
        switch (c1Var.ordinal()) {
            case 0:
                return new SettingsAppScreen.ProfileScreen(false);
            case 1:
                return SettingsAppScreen.BillingScreen.INSTANCE;
            case 2:
                return new SettingsAppScreen.UsageScreen(false);
            case 3:
                return SettingsAppScreen.NotificationSettingsScreen.INSTANCE;
            case 4:
                return new SettingsAppScreen.ReflectScreen(t.CF);
            case 5:
                return SettingsAppScreen.TimeLimitsScreen.INSTANCE;
            case 6:
                return SettingsAppScreen.PrivacyScreen.INSTANCE;
            case 7:
                return SettingsAppScreen.BrowserAllowedSitesScreen.INSTANCE;
            case 8:
                return SettingsAppScreen.SharingScreen.INSTANCE;
            case 9:
                return new SettingsAppScreen.YourClaudeScreen(3);
            case 10:
                return SettingsAppScreen.WellbeingScreen.INSTANCE;
            case 11:
                return SettingsAppScreen.CapabilitiesScreen.INSTANCE;
            case 12:
                return SettingsAppScreen.CodeSettingsScreen.INSTANCE;
            case 13:
                return SettingsAppScreen.ConnectorsScreen.INSTANCE;
            case 14:
                return SettingsAppScreen.VoiceSettingsScreen.INSTANCE;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                return new SettingsAppScreen.AppearanceScreen(false);
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                return SettingsAppScreen.AppSettingsScreen.INSTANCE;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                return new SettingsAppScreen.AppearanceScreen(true);
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                return SettingsAppScreen.ExternalLinksScreen.INSTANCE;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                return SettingsAppScreen.ThisComputerScreen.INSTANCE;
            default:
                return SettingsAppScreen.MobileAppFeedbackScreen.INSTANCE;
        }
    }

    public static final List C(m mVar) {
        g35.h hVar;
        String strS;
        bf bfVar = (bf) mVar;
        b2 b2Var = (b2) bfVar.Q(g17.b.B);
        boolean zL = bfVar.L(b2Var);
        Object objBV = bfVar.BV();
        bs bsVar = l.B;
        if (zL || objBV == bsVar) {
            objBV = new bk(bt.B(b2Var));
            bfVar.CQ(objBV);
        }
        bk bkVar = (bk) objBV;
        ((g14.b) g17.b.C(g14.b.class, bfVar)).getClass();
        bfVar.CD(1098890668);
        p61.c cVar = c1.KG;
        ArrayList arrayList = new ArrayList();
        cVar.getClass();
        p52.d dVar = new p52.d(cVar, (byte) 0);
        while (dVar.hasNext()) {
            Object next = dVar.next();
            if (bkVar.D((c1) next, true)) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList(b3.B5(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            c1 c1Var = (c1) obj;
            c1 c1Var2 = c1.K0;
            int iB = R.string._0_resource_name_obfuscated_res_0x7f14233d;
            if (c1Var != c1Var2) {
                iB = bkVar.CF.B(c1Var);
            }
            String strName = c1Var.name();
            String strS2 = g35.f.S(iB, bfVar);
            g98.d dVar2 = c1Var.CF;
            bkVar.getClass();
            bw bwVar = bkVar.CF;
            c1 c1Var3 = c1.JX;
            if (c1Var != c1Var3 || bwVar.D(c1Var3, true)) {
                hVar = (c1Var == c1.K7 && bwVar.D(c1.K4, true)) ? new g35.h(R.string._0_resource_name_obfuscated_res_0x7f14133d) : c1Var.CH;
            } else {
                hVar = c1Var2.CH;
            }
            if (hVar == null) {
                bfVar.CD(569546931);
                bfVar.Z(false);
                strS = null;
            } else {
                bfVar.CD(569546932);
                strS = g35.f.S(hVar.B, bfVar);
                bfVar.Z(false);
            }
            c1 c1VarC = bkVar.C(c1Var);
            SettingsAppScreen settingsAppScreenB = c1VarC != null ? B(c1VarC) : null;
            Object objD9 = p52.b2.D9(bkVar.F(c1Var));
            if (c1Var != c1.K2) {
                objD9 = null;
            }
            c1 c1Var4 = (c1) objD9;
            if (c1Var4 != null) {
                c1Var = c1Var4;
            }
            SettingsAppScreen settingsAppScreenB2 = B(c1Var);
            if (settingsAppScreenB2 instanceof SettingsAppScreen.ReflectScreen) {
                settingsAppScreenB2 = new SettingsAppScreen.ReflectScreen(t.CH);
            }
            SettingsAppScreen settingsAppScreen = null;
            if (settingsAppScreenB != null && settingsAppScreenB.getClass() != settingsAppScreenB2.getClass()) {
                settingsAppScreen = settingsAppScreenB;
            }
            arrayList2.add(new bv(strName, strS2, dVar2, strS, new br(30, p52.t.C0(new SettingsAppScreen[]{settingsAppScreen, settingsAppScreenB2}), false)));
        }
        bfVar.Z(false);
        boolean zL2 = bfVar.L(arrayList2);
        Object objBV2 = bfVar.BV();
        if (zL2 || objBV2 == bsVar) {
            bfVar.CQ(arrayList2);
            objBV2 = arrayList2;
        }
        return (List) objBV2;
    }
}
