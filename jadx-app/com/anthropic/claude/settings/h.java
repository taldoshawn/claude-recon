package com.anthropic.claude.settings;

import d71.dm;
import d72.d1;
import e00.gb;
import f89.t;
import g51.p;
import g8.c5;
import h0.ch;
import i99.cj;
import io.sentry.hl;
import j18.bk1;
import j20.br;
import j20.bx;
import j20.bz;
import j20.m;
import j20.n;
import j77.b0;
import j77.z;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import k07.fk;
import k47.v;
import k78.s;
import k87.cg;
import kotlinx.serialization.SerializationException;
import l01.bd;
import l01.bt;
import l04.b4;
import o80.k;
import p51.q;
import p52.b2;
import p52.b3;
import p52.b9;
import p70.b7;
import q13.b5;
import q13.bs;

/* JADX INFO: loaded from: classes6.dex */
public abstract class h {
    public static final SettingsAppScreen.ProfileScreen B = new SettingsAppScreen.ProfileScreen(true);

    public static final SettingsAppScreen B(SettingsAppScreen settingsAppScreen) {
        SettingsAppScreen.SettingsScreen settingsScreen = settingsAppScreen instanceof SettingsAppScreen.SettingsScreen ? (SettingsAppScreen.SettingsScreen) settingsAppScreen : null;
        if (settingsScreen != null) {
            return settingsScreen.C;
        }
        return null;
    }

    public static final boolean C(l06.b bVar) {
        SettingsAppScreen settingsAppScreen;
        SettingsAppScreen settingsAppScreen2;
        l05.b bVar2 = (l05.b) bVar.CG.getValue();
        l39.b bVar3 = (l39.b) b2.D9(bVar2.JZ);
        if (bVar3 == null || (settingsAppScreen = (SettingsAppScreen) bVar3.B) == null) {
            return false;
        }
        l39.b bVar4 = (l39.b) b2.CF(bVar2.JX);
        SettingsAppScreen settingsAppScreenB = null;
        if (bVar4 != null && (settingsAppScreen2 = (SettingsAppScreen) bVar4.B) != null) {
            settingsAppScreenB = B(settingsAppScreen2);
        }
        return settingsAppScreen.equals(settingsAppScreenB);
    }

    public static final boolean D(SettingsAppScreen settingsAppScreen) {
        if ((settingsAppScreen instanceof SettingsAppScreen.ProfileScreen) || settingsAppScreen.equals(SettingsAppScreen.BillingScreen.INSTANCE) || (settingsAppScreen instanceof SettingsAppScreen.UsageScreen) || settingsAppScreen.equals(SettingsAppScreen.CapabilitiesScreen.INSTANCE) || settingsAppScreen.equals(SettingsAppScreen.CodeSettingsScreen.INSTANCE) || (settingsAppScreen instanceof SettingsAppScreen.ConnectorsScreen) || settingsAppScreen.equals(SettingsAppScreen.VoiceSettingsScreen.INSTANCE) || (settingsAppScreen instanceof SettingsAppScreen.AppearanceScreen) || settingsAppScreen.equals(SettingsAppScreen.AppSettingsScreen.INSTANCE) || (settingsAppScreen instanceof SettingsAppScreen.YourClaudeScreen) || settingsAppScreen.equals(SettingsAppScreen.WellbeingScreen.INSTANCE) || settingsAppScreen.equals(SettingsAppScreen.NotificationSettingsScreen.INSTANCE) || (settingsAppScreen instanceof SettingsAppScreen.ReflectScreen) || settingsAppScreen.equals(SettingsAppScreen.TimeLimitsScreen.INSTANCE) || settingsAppScreen.equals(SettingsAppScreen.PrivacyScreen.INSTANCE) || settingsAppScreen.equals(SettingsAppScreen.BrowserAllowedSitesScreen.INSTANCE) || settingsAppScreen.equals(SettingsAppScreen.SharingScreen.INSTANCE) || settingsAppScreen.equals(SettingsAppScreen.ExternalLinksScreen.INSTANCE) || settingsAppScreen.equals(SettingsAppScreen.ThisComputerScreen.INSTANCE) || settingsAppScreen.equals(SettingsAppScreen.MobileAppFeedbackScreen.INSTANCE)) {
            return true;
        }
        if ((settingsAppScreen instanceof SettingsAppScreen.SettingsScreen) || (settingsAppScreen instanceof SettingsAppScreen.AddCustomConnectorWebScreen) || (settingsAppScreen instanceof SettingsAppScreen.ConnectDirectoryEntryWebScreen) || settingsAppScreen.equals(SettingsAppScreen.ConnectorDirectory.INSTANCE) || (settingsAppScreen instanceof SettingsAppScreen.ConnectorDirectoryDetail) || (settingsAppScreen instanceof SettingsAppScreen.ConnectorDirectoryDetailById) || (settingsAppScreen instanceof SettingsAppScreen.ConnectorDirectoryNames) || settingsAppScreen.equals(SettingsAppScreen.CalendarPermissionScreen.INSTANCE) || settingsAppScreen.equals(SettingsAppScreen.LocationPermissionScreen.INSTANCE) || settingsAppScreen.equals(SettingsAppScreen.HealthPermissionScreen.INSTANCE) || settingsAppScreen.equals(SettingsAppScreen.AppUsagePermissionScreen.INSTANCE) || settingsAppScreen.equals(SettingsAppScreen.LicensesScreen.INSTANCE) || (settingsAppScreen instanceof SettingsAppScreen.LicenseTextScreen) || settingsAppScreen.equals(SettingsAppScreen.SharedLinksScreen.INSTANCE) || (settingsAppScreen instanceof SettingsAppScreen.McpServerToolsScreen) || settingsAppScreen.equals(SettingsAppScreen.TrainingSettingWebScreen.INSTANCE) || settingsAppScreen.equals(SettingsAppScreen.UsageTransactionsScreen.INSTANCE) || settingsAppScreen.equals(SettingsAppScreen.TwoStepVerificationSetUpScreen.INSTANCE) || settingsAppScreen.equals(SettingsAppScreen.AccountPhoneScreen.INSTANCE) || (settingsAppScreen instanceof SettingsAppScreen.MemoryFilesScreen) || settingsAppScreen.equals(SettingsAppScreen.DomainAllowlistScreen.INSTANCE) || settingsAppScreen.equals(SettingsAppScreen.SavedLoginsScreen.INSTANCE) || settingsAppScreen.equals(SettingsAppScreen.PasskeysScreen.INSTANCE) || settingsAppScreen.equals(SettingsAppScreen.CloudEnvironmentsScreen.INSTANCE) || (settingsAppScreen instanceof SettingsAppScreen.MemoryFileDetailScreen)) {
            return false;
        }
        k.X();
        return false;
    }

    public static final void F(bd bdVar) {
        l55.b bVarB = bdVar.B.B();
        n nVar = n.CH;
        if (bVarB.C(nVar) == null) {
            bVarB.D(nVar, nVar);
        }
    }

    public static final void G(l06.b bVar) {
        bd bdVar;
        l39.b bVar2 = (l39.b) b2.CF(((l05.b) bVar.CG.getValue()).JZ);
        if (bVar2 == null || (bdVar = (bd) bVar2.C) == null) {
            return;
        }
        F(bdVar);
    }

    public static final ArrayList H(br brVar) {
        List list = brVar.JX;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!(((SettingsAppScreen) obj) instanceof SettingsAppScreen.SettingsScreen)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static final void J(bd bdVar, br brVar) throws IllegalAccessException {
        ArrayList arrayListH = H(brVar);
        if (arrayListH.isEmpty() || brVar.JZ) {
            M(bdVar, brVar);
            return;
        }
        boolean z = brVar.K1;
        l05.c cVar = l05.c.CF;
        if (z) {
            List list = ((l05.b) K(bdVar, cVar).CG.getValue()).JZ;
            ArrayList arrayList = new ArrayList(b3.B5(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add((SettingsAppScreen) ((l39.b) it.next()).B);
            }
            if (arrayListH.equals(arrayList)) {
                return;
            }
        }
        P(K(bdVar, cVar));
        if (arrayListH.contains(SettingsAppScreen.ConnectorDirectory.INSTANCE)) {
            b0.BN(K(bdVar, cVar), new bk1((byte) 12));
        }
        b0.BN(K(bdVar, cVar), new c5(arrayListH, (byte) 8));
        G(K(bdVar, cVar));
    }

    public static final l06.b K(bd bdVar, l05.c cVar) throws IllegalAccessException {
        q09.d dVar;
        q09.d dVar2;
        q09.d dVar3;
        cj cjVar = new cj((Object) cVar, (byte) 17);
        bz bzVar = bz.CF;
        HashMap map = bdVar.C;
        l06.b bVar = (l06.b) map.get("SettingsApp.panes.router");
        if (bVar != null) {
            return bVar;
        }
        fk fkVar = new fk((byte) 9);
        b7 b7Var = new b7();
        d1 d1Var = new d1(b7Var, (byte) 9);
        b4 b4Var = new b4((byte) 3);
        b4 b4Var2 = new b4((byte) 4);
        b4 b4Var3 = new b4((byte) 5);
        byte b = 1;
        b4 b4Var4 = new b4(b);
        try {
            q09.d dVarC = p.C(SettingsAppScreen.class);
            if (dVarC instanceof q09.f) {
                dVarC = null;
            }
            dVar = dVarC;
        } catch (SerializationException unused) {
            dVar = null;
        }
        try {
            q09.d dVarC2 = p.C(SettingsAppScreen.class);
            if (dVarC2 instanceof q09.f) {
                dVarC2 = null;
            }
            dVar2 = dVarC2;
        } catch (SerializationException unused2) {
            dVar2 = null;
        }
        try {
            q09.d dVarC3 = p.C(SettingsAppScreen.class);
            if (dVarC3 instanceof q09.f) {
                dVarC3 = null;
            }
            dVar3 = dVarC3;
        } catch (SerializationException unused3) {
            dVar3 = null;
        }
        q qVar = null;
        if (dVar != null && dVar2 != null && dVar3 != null) {
            qVar = new q(dVar, dVar2, dVar3);
        }
        p51.k kVar = null;
        if (qVar != null) {
            final q09.d dVar4 = (q09.d) qVar.CF;
            final q09.d dVar5 = (q09.d) qVar.CG;
            final q09.d dVar6 = (q09.d) qVar.CH;
            p51.h[] hVarArr = l05.n.K2;
            kVar = new p51.k(new b5() { // from class: l05.m
                private final q11.g descriptor;

                {
                    bs bsVar = new bs("com.anthropic.router.panes.Panes", this, 4);
                    bsVar.N("main", false);
                    bsVar.N("details", true);
                    bsVar.N("extra", true);
                    bsVar.N("mode", true);
                    this.descriptor = bsVar;
                }

                @Override // q13.b5
                public final q09.d[] B() {
                    return new q09.d[]{dVar4, dVar5, dVar6};
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // q13.b5
                public final q09.d[] childSerializers() {
                    return new q09.d[]{new q13.g(dVar4, (byte) 0), new q13.g(dVar5, (byte) 0), new q13.g(dVar6, (byte) 0), n.K2[3].getValue()};
                }

                @Override // q09.c
                public final Object deserialize(q12.f fVar) {
                    q11.g gVar = this.descriptor;
                    q12.c cVarC = fVar.C(gVar);
                    p51.h[] hVarArr2 = n.K2;
                    cVarC.getClass();
                    int i = 0;
                    List list = null;
                    List list2 = null;
                    List list3 = null;
                    c cVar2 = null;
                    boolean z = true;
                    while (z) {
                        int iR = cVarC.R(gVar);
                        if (iR == -1) {
                            z = false;
                        } else if (iR == 0) {
                            list = (List) cVarC.BF(gVar, 0, new q13.g(dVar4, (byte) 0), list);
                            i |= 1;
                        } else if (iR == 1) {
                            list2 = (List) cVarC.BF(gVar, 1, new q13.g(dVar5, (byte) 0), list2);
                            i |= 2;
                        } else if (iR == 2) {
                            list3 = (List) cVarC.BF(gVar, 2, new q13.g(dVar6, (byte) 0), list3);
                            i |= 4;
                        } else {
                            if (iR != 3) {
                                hl.D(iR);
                                return null;
                            }
                            cVar2 = (c) cVarC.BF(gVar, 3, (q09.c) hVarArr2[3].getValue(), cVar2);
                            i |= 8;
                        }
                    }
                    cVarC.B5(gVar);
                    return new n(i, list, list2, list3, cVar2);
                }

                @Override // q09.j, q09.c
                public final q11.g getDescriptor() {
                    return this.descriptor;
                }

                @Override // q09.j
                public final void serialize(q12.g gVar, Object obj) {
                    n nVar = (n) obj;
                    q11.g gVar2 = this.descriptor;
                    q12.d dVarC4 = gVar.C(gVar2);
                    p51.h[] hVarArr2 = n.K2;
                    q13.g gVar3 = new q13.g(dVar4, (byte) 0);
                    List list = nVar.JX;
                    c cVar2 = nVar.K1;
                    List list2 = nVar.K0;
                    List list3 = nVar.JZ;
                    dVarC4.K(gVar2, 0, gVar3, list);
                    boolean zBB = dVarC4.BB();
                    b9 b9Var = b9.CF;
                    if (zBB || !p70.q.H(list3, b9Var)) {
                        dVarC4.K(gVar2, 1, new q13.g(dVar5, (byte) 0), list3);
                    }
                    if (dVarC4.BB() || !p70.q.H(list2, b9Var)) {
                        dVarC4.K(gVar2, 2, new q13.g(dVar6, (byte) 0), list2);
                    }
                    if (dVarC4.BB() || cVar2 != c.CF) {
                        dVarC4.K(gVar2, 3, (q09.j) hVarArr2[3].getValue(), cVar2);
                    }
                    dVarC4.F();
                }
            }, dVar4);
        }
        byte b44 = 2;
        l06.b bVar2 = new l06.b(fkVar, t.N(k26.b0.Q(bdVar, fkVar, "SettingsApp.panes.router", new cg((Object) bzVar, (Object) cjVar, (byte) 27), new k84.b5((Object) new ch(kVar, b), (byte) 20), new k84.b5((Object) new ch(kVar, b44), (byte) 21), new dm(bzVar, (byte) 24), new b4(b44), new g94.n(b4Var4, (byte) 28), new s((byte) 3), new gb((p69.g) bzVar, (p69.b) d1Var, (byte) 15), new v((Object) b4Var, (Object) b4Var2, (Object) b4Var3, (byte) 23)), bdVar.B.getLifecycle()));
        b7Var.CF = bVar2;
        map.put("SettingsApp.panes.router", bVar2);
        return bVar2;
    }

    public static final void M(bd bdVar, br brVar) throws IllegalAccessException {
        l06.b bVarK = K(bdVar, l05.c.CF);
        l05.c cVar = brVar.K0;
        byte b = 1;
        if (cVar != null) {
            bVarK.H(new b4(b), new bx(cVar, (byte) 2));
        }
        ArrayList arrayListH = H(brVar);
        bVarK.H(new b4(b), new k84.b5((Object) new SettingsAppScreen.SettingsScreen(), (byte) 22));
        if (brVar.JZ || !arrayListH.isEmpty()) {
            b0.BN(bVarK, new j10.d((Object) brVar, (Object) arrayListH, (byte) 14));
            if (arrayListH.isEmpty()) {
                return;
            }
            G(bVarK);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.List, p52.b9] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.util.ArrayList] */
    public static final List N(l06.b bVar, List list, p69.b bVar2) {
        Object value = bVar.CG.getValue();
        l05.b bVar3 = (l05.b) value;
        l05.c cVar = bVar3.K1;
        List list2 = bVar3.JX;
        if (!z.B9(cVar) || list2.isEmpty() || B((SettingsAppScreen) ((l39.b) b2.CC(list2)).B) != null) {
            value = null;
        }
        l05.b bVar4 = (l05.b) value;
        List list3 = bVar4 != null ? bVar4.JZ : null;
        ?? DT = b9.CF;
        ?? r2 = list3;
        if (list3 == null) {
            r2 = DT;
        }
        if (r2.size() < 2 || !list.contains(((l39.b) b2.CC(r2)).D) || !((Boolean) bVar2.invoke()).booleanValue()) {
            return DT;
        }
        List listBV = b2.BV(r2, 1);
        if (!listBV.isEmpty()) {
            ListIterator listIterator = listBV.listIterator(listBV.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    DT = b2.DT(listBV);
                    break;
                }
                bd bdVar = (bd) ((l39.b) listIterator.previous()).C;
                if (bdVar.B.B().C(m.CH) == null || bt.D(bdVar)) {
                    listIterator.next();
                    int size = listBV.size() - listIterator.nextIndex();
                    if (size == 0) {
                        break;
                    }
                    DT = new ArrayList(size);
                    while (listIterator.hasNext()) {
                        DT.add(listIterator.next());
                    }
                    break;
                }
            }
        }
        ArrayList arrayList = new ArrayList(b3.B5(DT, 10));
        Iterator it = DT.iterator();
        while (it.hasNext()) {
            arrayList.add(((l39.b) it.next()).D);
        }
        return arrayList;
    }

    public static final void P(l06.b bVar) {
        List list = ((l05.b) bVar.CG.getValue()).JX;
        if (list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (B((SettingsAppScreen) ((l39.b) it.next()).B) != null) {
                b0.BN(bVar, new bk1((byte) 13));
                return;
            }
        }
    }

    public static final void Q(l06.b bVar, l05.c cVar) {
        if (C(bVar)) {
            b0.BN(bVar, new bx(cVar, (byte) 0));
        } else {
            P(bVar);
        }
    }

    public static final void R(l06.b bVar, l05.c cVar) {
        Q(bVar, cVar);
        l39.b bVar2 = (l39.b) b2.D9(((l05.b) bVar.CG.getValue()).JZ);
        if (bVar2 == null || !z.B9(cVar) || !p70.q.H(bVar2.B, B) || bt.D((bd) bVar2.C)) {
            return;
        }
        b0.BN(bVar, new bx(cVar, (byte) 1));
    }

    public static final List S(List list, List list2) {
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            SettingsAppScreen settingsAppScreen = (SettingsAppScreen) it.next();
            int iLastIndexOf = list.lastIndexOf(settingsAppScreen);
            list = iLastIndexOf >= 0 ? b2.D0(b2.CZ(b2.DJ(list, iLastIndexOf), b2.BT(list, iLastIndexOf + 1)), list.get(iLastIndexOf)) : b2.D0(list, settingsAppScreen);
        }
        return list;
    }
}
