package c17;

import c78.df;
import c78.ds;
import com.anthropic.claude.app.ClaudeAppOverlay;
import com.anthropic.claude.artifact.navigation.ArtifactDetailPage;
import com.anthropic.claude.artifact.navigation.ChatArtifactPage;
import com.anthropic.claude.chat.navigation.Chat;
import com.anthropic.router.model.Destination;
import com.anthropic.router.model.Overlay;
import d54.bn9;
import d54.bq8;
import d54.ss;
import d54.vk;
import d55.c4;
import d55.ff;
import d98.b50;
import h94.d9;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import k32.c2;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ String CG;

    public /* synthetic */ d(String str, byte b) {
        this.CF = b;
        this.CG = str;
    }

    /* JADX WARN: Code duplicated, block: B:162:0x027d  */
    /* JADX WARN: Code duplicated, block: B:176:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:20:0x004d  */
    @Override // p69.g
    public final Object invoke(Object obj) throws Exception {
        boolean z;
        boolean z8;
        c78.d dVar;
        b50 b50Var;
        boolean z10;
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        String str = this.CG;
        switch (b) {
            case 0:
                b87.d dVarGX = ((b87.b) obj).GX("SELECT COUNT(*)>0 FROM dependency WHERE prerequisite_id=?");
                try {
                    dVarGX.C2(1, str);
                    if (dVarGX.GS()) {
                        z = ((int) dVarGX.getLong(0)) != 0;
                    }
                    return Boolean.valueOf(z);
                } finally {
                    dVarGX.close();
                }
            case 1:
                b87.d dVarGX2 = ((b87.b) obj).GX("SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)");
                try {
                    dVarGX2.C2(1, str);
                    if (dVarGX2.GS()) {
                        z8 = ((int) dVarGX2.getLong(0)) != 0;
                    }
                    return Boolean.valueOf(z8);
                } finally {
                    dVarGX2.close();
                }
            case 2:
                b87.d dVarGX3 = ((b87.b) obj).GX("SELECT name FROM workname WHERE work_spec_id=?");
                try {
                    dVarGX3.C2(1, str);
                    ArrayList arrayList = new ArrayList();
                    while (dVarGX3.GS()) {
                        arrayList.add(dVarGX3.FX(0));
                    }
                    dVarGX3.close();
                    return arrayList;
                } catch (Throwable th) {
                    dVarGX3.close();
                    throw th;
                }
            case 3:
                b87.b bVar = (b87.b) obj;
                b87.d dVarGX4 = bVar.GX("UPDATE workspec SET stop_reason = CASE WHEN state=1 THEN 1 ELSE -256 END, state=5 WHERE id=?");
                try {
                    dVarGX4.C2(1, str);
                    dVarGX4.GS();
                    return Integer.valueOf(p6.f.BH(bVar));
                } finally {
                    dVarGX4.close();
                }
            case 4:
                b87.d dVarGX5 = ((b87.b) obj).GX("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM worktag WHERE tag=?)");
                try {
                    dVarGX5.C2(1, str);
                    ArrayList arrayList2 = new ArrayList();
                    while (dVarGX5.GS()) {
                        arrayList2.add(dVarGX5.FX(0));
                    }
                    dVarGX5.close();
                    return arrayList2;
                } catch (Throwable th2) {
                    dVarGX5.close();
                    throw th2;
                }
            case 5:
                b87.b bVar2 = (b87.b) obj;
                b87.d dVarGX6 = bVar2.GX("UPDATE workspec SET run_attempt_count=0 WHERE id=?");
                try {
                    dVarGX6.C2(1, str);
                    dVarGX6.GS();
                    return Integer.valueOf(p6.f.BH(bVar2));
                } finally {
                    dVarGX6.close();
                }
            case 6:
                b87.d dVarGX7 = ((b87.b) obj).GX("UPDATE workspec SET period_count=period_count+1 WHERE id=?");
                try {
                    dVarGX7.C2(1, str);
                    dVarGX7.GS();
                    return b2Var;
                } finally {
                    dVarGX7.close();
                }
            case 7:
                return ss.N("\\operatorname{", str, "}");
            case 8:
                return Boolean.valueOf(!p70.q.H((String) obj, str));
            case 9:
                return str;
            case 10:
                return Boolean.valueOf(d12.z.H(((d12.x) obj).B).equals(str));
            case 11:
                return Boolean.valueOf(d12.z.H(((d12.x) obj).B).equals(str));
            case 12:
                c78.j jVar = (c78.j) obj;
                q14.w wVar = g67.bd.C;
                ds dsVarB = g66.b3.B(jVar, str);
                String str2 = null;
                if (dsVarB != null && (dVar = dsVarB.W) != null) {
                    str2 = dVar.B;
                }
                c78.j jVar2 = jVar;
                if (!p70.q.H(str2, "app_access_blocked")) {
                    jVar2 = null;
                }
                if (jVar2 == null) {
                    return null;
                }
                List<df> list = jVar.J;
                ArrayList arrayList3 = new ArrayList(p52.b3.B5(list, 10));
                for (df dfVarB : list) {
                    if (p70.q.H(dfVarB.B.B, str)) {
                        dfVarB = df.B(dfVarB, ds.B(dfVarB.B, null, null, 8257535), null, 30);
                    }
                    arrayList3.add(dfVarB);
                }
                return c78.j.B(jVar2, null, null, arrayList3, null, false, 32703);
            case 13:
                n1.b6.B4(str, (n1.b9) obj);
                return b2Var;
            case 14:
                n1.b6.BG(str, (n1.b9) obj);
                return b2Var;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                n1.b6.B4(str, (n1.b9) obj);
                return b2Var;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                n1.b6.B4(str, (n1.b9) obj);
                return b2Var;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                n1.b6.B4(str, (n1.b9) obj);
                return b2Var;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                Destination destination = (Destination) obj;
                return Boolean.valueOf((destination instanceof ArtifactDetailPage) && c2.C(((ArtifactDetailPage) destination).B.ZL(), str));
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                Destination destination2 = (Destination) obj;
                return Boolean.valueOf((destination2 instanceof ChatArtifactPage) && p70.q.H(((ChatArtifactPage) destination2).B, str));
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                List list2 = d9.B;
                return Boolean.valueOf(d9.M((bn9) obj, str, "LinkSwitchAccountOffer"));
            case 21:
                n1.b6.BG(str, (n1.b9) obj);
                return b2Var;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                n1.b6.BG(str, (n1.b9) obj);
                return b2Var;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                Destination destination3 = (Destination) obj;
                Chat chat = destination3 instanceof Chat ? (Chat) destination3 : null;
                String strC = null;
                if (chat != null && (b50Var = chat.B) != null) {
                    strC = b50Var.C();
                }
                return Boolean.valueOf(strC != null ? strC.equals(str) : false);
            case 24:
                List list3 = d9.B;
                return Boolean.valueOf(d9.M((bn9) obj, str, "ShellDisplay.unroutedLink"));
            case 25:
                Set setKeySet = ((vk) obj).C.keySet();
                boolean z11 = false;
                if (!(setKeySet instanceof Collection) || !setKeySet.isEmpty()) {
                    Iterator it = setKeySet.iterator();
                    while (it.hasNext()) {
                        if (bq8.D((ClaudeAppOverlay.CodeArtifactViewer) it.next(), str)) {
                            z11 = true;
                        }
                    }
                }
                return Boolean.valueOf(z11);
            case 26:
                Destination destination4 = (Destination) obj;
                if (destination4 instanceof Chat) {
                    z10 = str != null ? p70.q.H(((Chat) destination4).B.C(), str) : false;
                }
                return Boolean.valueOf(z10);
            case 27:
                return Boolean.valueOf(com.anthropic.claude.app.k.B((Overlay) obj, str));
            case 28:
                return Boolean.valueOf(ff.N(((l04.bb) obj).C, str));
            default:
                String strD = c4.D((Destination) obj);
                return Boolean.valueOf(strD != null ? strD.equals(str) : false);
        }
    }
}
