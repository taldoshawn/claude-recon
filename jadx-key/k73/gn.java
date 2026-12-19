package k73;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.os.CancellationSignal;
import android.telecom.TelecomManager;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import androidx.credentials.playservices.controllers.identityauth.HiddenActivity;
import com.anthropic.voice.internal.support.SilentException;
import com.datadog.android.rum.internal.anr.ANRException;
import com.datadog.android.rum.internal.domain.scope.RumRawEvent;
import d54.bh7;
import j84.r4;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import l09.hf;
import l09.hj;
import l09.kv;
import l09.lr;
import l19.b15;
import l19.bd6;
import l19.k4;
import l19.lb;
import l19.pp;
import l19.q4;
import l19.q5;
import l19.qk;
import l19.qx;
import l19.xp;
import l19.xq;
import m90.l9;
import okhttp3.OkHttpClient;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class gn implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;
    public final /* synthetic */ Object CH;
    public final /* synthetic */ Object CJ;
    public final /* synthetic */ Object CK;

    public /* synthetic */ gn(Context context, TelecomManager telecomManager, AudioManager audioManager, b15 b15Var) {
        this.CF = (byte) 14;
        l28.p pVar = l28.p.B;
        this.CG = context;
        this.CH = telecomManager;
        this.CJ = audioManager;
        this.CK = b15Var;
    }

    /* JADX WARN: Code duplicated, block: B:157:0x0435  */
    /* JADX WARN: Code duplicated, block: B:159:0x043b  */
    /* JADX WARN: Code duplicated, block: B:160:0x043e  */
    /* JADX WARN: Code duplicated, block: B:162:0x0441  */
    /* JADX WARN: Code duplicated, block: B:163:0x0444  */
    /* JADX WARN: Code duplicated, block: B:167:0x044f A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:169:0x0451 A[Catch: all -> 0x0458, TRY_ENTER, TryCatch #4 {all -> 0x0458, blocks: (B:165:0x044b, B:169:0x0451, B:175:0x045c, B:178:0x0464, B:185:0x0474), top: B:419:0x044b }] */
    /* JADX WARN: Code duplicated, block: B:171:0x0455  */
    /* JADX WARN: Code duplicated, block: B:174:0x045b  */
    /* JADX WARN: Code duplicated, block: B:177:0x0462  */
    /* JADX WARN: Code duplicated, block: B:181:0x046e  */
    /* JADX WARN: Code duplicated, block: B:184:0x0472  */
    /* JADX WARN: Code duplicated, block: B:191:0x0482  */
    /* JADX WARN: Code duplicated, block: B:192:0x0489  */
    /* JADX WARN: Code duplicated, block: B:194:0x048c  */
    /* JADX WARN: Code duplicated, block: B:195:0x049c  */
    /* JADX WARN: Code duplicated, block: B:200:0x04bc  */
    /* JADX WARN: Code duplicated, block: B:202:0x04c0  */
    /* JADX WARN: Code duplicated, block: B:206:0x04ce  */
    /* JADX WARN: Code duplicated, block: B:209:0x04d8 A[Catch: IllegalArgumentException | StackOverflowError -> 0x055e, TryCatch #6 {IllegalArgumentException | StackOverflowError -> 0x055e, blocks: (B:204:0x04c4, B:207:0x04d0, B:209:0x04d8, B:212:0x04de, B:213:0x04f7, B:215:0x04fd, B:235:0x055a, B:218:0x0516, B:220:0x051a, B:221:0x051f, B:223:0x0528, B:224:0x052f, B:226:0x0538, B:228:0x0541, B:231:0x0549, B:233:0x0552), top: B:422:0x04c4 }] */
    /* JADX WARN: Code duplicated, block: B:210:0x04db  */
    /* JADX WARN: Code duplicated, block: B:212:0x04de A[Catch: IllegalArgumentException | StackOverflowError -> 0x055e, TryCatch #6 {IllegalArgumentException | StackOverflowError -> 0x055e, blocks: (B:204:0x04c4, B:207:0x04d0, B:209:0x04d8, B:212:0x04de, B:213:0x04f7, B:215:0x04fd, B:235:0x055a, B:218:0x0516, B:220:0x051a, B:221:0x051f, B:223:0x0528, B:224:0x052f, B:226:0x0538, B:228:0x0541, B:231:0x0549, B:233:0x0552), top: B:422:0x04c4 }] */
    /* JADX WARN: Code duplicated, block: B:215:0x04fd A[Catch: IllegalArgumentException | StackOverflowError -> 0x055e, TryCatch #6 {IllegalArgumentException | StackOverflowError -> 0x055e, blocks: (B:204:0x04c4, B:207:0x04d0, B:209:0x04d8, B:212:0x04de, B:213:0x04f7, B:215:0x04fd, B:235:0x055a, B:218:0x0516, B:220:0x051a, B:221:0x051f, B:223:0x0528, B:224:0x052f, B:226:0x0538, B:228:0x0541, B:231:0x0549, B:233:0x0552), top: B:422:0x04c4 }] */
    /* JADX WARN: Code duplicated, block: B:217:0x0514  */
    /* JADX WARN: Code duplicated, block: B:218:0x0516 A[Catch: IllegalArgumentException | StackOverflowError -> 0x055e, TryCatch #6 {IllegalArgumentException | StackOverflowError -> 0x055e, blocks: (B:204:0x04c4, B:207:0x04d0, B:209:0x04d8, B:212:0x04de, B:213:0x04f7, B:215:0x04fd, B:235:0x055a, B:218:0x0516, B:220:0x051a, B:221:0x051f, B:223:0x0528, B:224:0x052f, B:226:0x0538, B:228:0x0541, B:231:0x0549, B:233:0x0552), top: B:422:0x04c4 }] */
    /* JADX WARN: Code duplicated, block: B:220:0x051a A[Catch: IllegalArgumentException | StackOverflowError -> 0x055e, TryCatch #6 {IllegalArgumentException | StackOverflowError -> 0x055e, blocks: (B:204:0x04c4, B:207:0x04d0, B:209:0x04d8, B:212:0x04de, B:213:0x04f7, B:215:0x04fd, B:235:0x055a, B:218:0x0516, B:220:0x051a, B:221:0x051f, B:223:0x0528, B:224:0x052f, B:226:0x0538, B:228:0x0541, B:231:0x0549, B:233:0x0552), top: B:422:0x04c4 }] */
    /* JADX WARN: Code duplicated, block: B:221:0x051f A[Catch: IllegalArgumentException | StackOverflowError -> 0x055e, TryCatch #6 {IllegalArgumentException | StackOverflowError -> 0x055e, blocks: (B:204:0x04c4, B:207:0x04d0, B:209:0x04d8, B:212:0x04de, B:213:0x04f7, B:215:0x04fd, B:235:0x055a, B:218:0x0516, B:220:0x051a, B:221:0x051f, B:223:0x0528, B:224:0x052f, B:226:0x0538, B:228:0x0541, B:231:0x0549, B:233:0x0552), top: B:422:0x04c4 }] */
    /* JADX WARN: Code duplicated, block: B:223:0x0528 A[Catch: IllegalArgumentException | StackOverflowError -> 0x055e, TryCatch #6 {IllegalArgumentException | StackOverflowError -> 0x055e, blocks: (B:204:0x04c4, B:207:0x04d0, B:209:0x04d8, B:212:0x04de, B:213:0x04f7, B:215:0x04fd, B:235:0x055a, B:218:0x0516, B:220:0x051a, B:221:0x051f, B:223:0x0528, B:224:0x052f, B:226:0x0538, B:228:0x0541, B:231:0x0549, B:233:0x0552), top: B:422:0x04c4 }] */
    /* JADX WARN: Code duplicated, block: B:224:0x052f A[Catch: IllegalArgumentException | StackOverflowError -> 0x055e, TryCatch #6 {IllegalArgumentException | StackOverflowError -> 0x055e, blocks: (B:204:0x04c4, B:207:0x04d0, B:209:0x04d8, B:212:0x04de, B:213:0x04f7, B:215:0x04fd, B:235:0x055a, B:218:0x0516, B:220:0x051a, B:221:0x051f, B:223:0x0528, B:224:0x052f, B:226:0x0538, B:228:0x0541, B:231:0x0549, B:233:0x0552), top: B:422:0x04c4 }] */
    /* JADX WARN: Code duplicated, block: B:226:0x0538 A[Catch: IllegalArgumentException | StackOverflowError -> 0x055e, TryCatch #6 {IllegalArgumentException | StackOverflowError -> 0x055e, blocks: (B:204:0x04c4, B:207:0x04d0, B:209:0x04d8, B:212:0x04de, B:213:0x04f7, B:215:0x04fd, B:235:0x055a, B:218:0x0516, B:220:0x051a, B:221:0x051f, B:223:0x0528, B:224:0x052f, B:226:0x0538, B:228:0x0541, B:231:0x0549, B:233:0x0552), top: B:422:0x04c4 }] */
    /* JADX WARN: Code duplicated, block: B:228:0x0541 A[Catch: IllegalArgumentException | StackOverflowError -> 0x055e, TryCatch #6 {IllegalArgumentException | StackOverflowError -> 0x055e, blocks: (B:204:0x04c4, B:207:0x04d0, B:209:0x04d8, B:212:0x04de, B:213:0x04f7, B:215:0x04fd, B:235:0x055a, B:218:0x0516, B:220:0x051a, B:221:0x051f, B:223:0x0528, B:224:0x052f, B:226:0x0538, B:228:0x0541, B:231:0x0549, B:233:0x0552), top: B:422:0x04c4 }] */
    /* JADX WARN: Code duplicated, block: B:229:0x0546  */
    /* JADX WARN: Code duplicated, block: B:231:0x0549 A[Catch: IllegalArgumentException | StackOverflowError -> 0x055e, TryCatch #6 {IllegalArgumentException | StackOverflowError -> 0x055e, blocks: (B:204:0x04c4, B:207:0x04d0, B:209:0x04d8, B:212:0x04de, B:213:0x04f7, B:215:0x04fd, B:235:0x055a, B:218:0x0516, B:220:0x051a, B:221:0x051f, B:223:0x0528, B:224:0x052f, B:226:0x0538, B:228:0x0541, B:231:0x0549, B:233:0x0552), top: B:422:0x04c4 }] */
    /* JADX WARN: Code duplicated, block: B:234:0x0559 A[PHI: r12
      0x0559: PHI (r12v17 java.lang.Object) = (r12v16 java.lang.Object), (r12v21 java.lang.Object), (r12v24 java.lang.Object) binds: [B:225:0x0536, B:230:0x0547, B:232:0x0550] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:237:0x055e  */
    /* JADX WARN: Code duplicated, block: B:239:0x0561  */
    /* JADX WARN: Code duplicated, block: B:241:0x0574  */
    /* JADX WARN: Code duplicated, block: B:242:0x0580  */
    /* JADX WARN: Code duplicated, block: B:244:0x058a  */
    /* JADX WARN: Code duplicated, block: B:246:0x0590  */
    /* JADX WARN: Code duplicated, block: B:248:0x0593  */
    /* JADX WARN: Code duplicated, block: B:253:0x05bd A[Catch: all -> 0x05f6, TryCatch #1 {, blocks: (B:251:0x05b9, B:253:0x05bd, B:255:0x05c5, B:258:0x05ce), top: B:413:0x05b9 }] */
    /* JADX WARN: Code duplicated, block: B:269:0x05fd  */
    /* JADX WARN: Code duplicated, block: B:413:0x05b9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:419:0x044b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x0102 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x0104  */
    /* JADX WARN: Code duplicated, block: B:45:0x0110  */
    /* JADX WARN: Code duplicated, block: B:63:0x016c  */
    @Override // p69.g
    public final Object invoke(Object obj) {
        l15.d dVar;
        String str;
        p69.g b6Var;
        int i;
        int i24;
        l19.w wVar;
        l19.t tVar;
        String str2;
        HashSet hashSet;
        String str3;
        String str4;
        LinkedHashMap linkedHashMap;
        String str5;
        boolean z;
        p69.g gVar;
        q14.n nVarD;
        q14.b4 b4Var;
        q14.n nVar;
        Object objH;
        Object objB;
        q14.b9 b9Var;
        byte b = 3;
        byte b44 = 18;
        byte b56 = 2;
        int i39 = 0;
        int i100 = 0;
        z = false;
        z = false;
        z = false;
        boolean z8 = false;
        dx dxVarP0 = null;
        dxVarP0 = null;
        switch (this.CF) {
            case 0:
                fz fzVar = (fz) this.CG;
                p69.b bVar = (p69.b) this.CH;
                f9 f9Var = (f9) this.CK;
                p69.b bVar2 = (p69.b) this.CJ;
                dx dxVar = fzVar.LF;
                if (dxVar != null) {
                    if (!fzVar.LH) {
                        dxVar = null;
                    }
                    if (dxVar != null) {
                        fzVar.LH = false;
                        fzVar.PR(true);
                        dxVarP0 = dxVar;
                    }
                }
                if (dxVarP0 == null) {
                    bVar.invoke();
                    fzVar.LK = false;
                    ch chVar = fzVar.KD;
                    chVar.B4 = false;
                    chVar.B5 = false;
                    dxVarP0 = fzVar.P0(f9Var);
                }
                return new h4.b((Object) fzVar, bVar2, (Object) dxVarP0, b44);
            case 1:
                k76.d dVar2 = (k76.d) this.CG;
                k76.q qVar = (k76.q) this.CH;
                p69.g gVar2 = (p69.g) this.CJ;
                k76.j jVar = (k76.j) this.CK;
                if (dVar2.C(qVar, ((Boolean) obj).booleanValue())) {
                    gVar2.invoke(((k76.g) jVar).B);
                }
                return p51.b2.B;
            case 2:
                p51.b2 b2Var = p51.b2.B;
                g16.b2 b2Var2 = (g16.b2) this.CG;
                j73.t tVar2 = (j73.t) this.CH;
                String str6 = (String) this.CJ;
                g12.z zVar = (g12.z) this.CK;
                l09.df dfVar = (l09.df) obj;
                Context context = (Context) b2Var2.G(Context.class, null);
                k78.c cVar = new k78.c((g36.r) b2Var2.G(g36.r.class, null));
                d94.bt btVar = new d94.bt(str6, zVar, b56);
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getApplicationContext().getSystemService(ConnectivityManager.class);
                dfVar.L = new f80.m(cVar, connectivityManager != null ? new k07.fk(connectivityManager) : l23.bd.B, btVar);
                d83.l lVar = (d83.l) b2Var2.G(d83.l.class, null);
                if (lVar.equals(d83.j.CH)) {
                    dVar = (l15.d) b2Var2.G(l15.d.class, null);
                } else {
                    if (!lVar.equals(d83.k.CH)) {
                        o80.k.X();
                        return null;
                    }
                    l09.fm fmVar = new l09.fm();
                    fmVar.F = new d92.bx((byte) 2);
                    Set set = l15.b7.B;
                    dVar = new l15.d(fmVar);
                }
                dfVar.J = dVar;
                tVar2.invoke(dfVar);
                return b2Var;
            case 3:
                g16.b2 b2Var3 = (g16.b2) this.CG;
                OkHttpClient okHttpClient = (OkHttpClient) this.CH;
                p69.g gVar3 = (p69.g) this.CJ;
                p69.g gVar4 = (p69.g) this.CK;
                l09.cq cqVar = (l09.cq) obj;
                i17.b0 b0Var = (i17.b0) b2Var3.J(i17.b0.class, null);
                byte b78 = 28;
                if (b0Var == null) {
                    b6Var = new k69.h(b44);
                } else {
                    i17.m mVar = (i17.m) b2Var3.J(i17.m.class, null);
                    if (mVar != null) {
                        String str7 = (String) b2Var3.G(String.class, g16.b1.N);
                        q20.bd bdVar = new q20.bd();
                        bdVar.H(null, str7);
                        str = bdVar.C().F;
                    } else {
                        str = null;
                    }
                    b6Var = new k39.b6(str, mVar, b0Var, b78);
                }
                cqVar.B = (kv) b6Var.invoke(new l09.d8((q20.z) b2Var3.G(q20.z.class, null)));
                cqVar.F = ((g66.bg) b2Var3.G(g66.bg.class, null)).F;
                lr lrVar = new lr();
                gVar3.invoke(lrVar);
                cqVar.K = new l31.s(lrVar, okHttpClient, 28);
                String strDH = p79.x.DH(p79.x.FL((String) b2Var3.G(String.class, g16.b1.N), '/'), "/api");
                j82.fw fwVarBZ = j77.fc.BZ(b2Var3);
                cqVar.C = fwVarBZ != null ? (String) fwVarBZ.CH : strDH;
                cqVar.D = p79.b5.C5(strDH, "http://", false);
                if (((k78.h) b2Var3.J(k78.h.class, null)) != null) {
                    cqVar.T = (byte) 0;
                }
                cqVar.R = new l10.j(new k78.t());
                gVar4.invoke(cqVar);
                return p51.b2.B;
            case 4:
                return new bh7((k84.bd) this.CG, this.CH, (h9.c6) this.CJ, (h9.c6) this.CK);
            case 5:
                h9.c6 c6Var = (h9.c6) this.CG;
                k84.dk dkVar = (k84.dk) this.CJ;
                Boolean bool = (Boolean) this.CK;
                p69.b bVar3 = (p69.b) this.CH;
                if (!((Boolean) c6Var.getValue()).booleanValue()) {
                    c6Var.setValue(Boolean.TRUE);
                    c68.m.H(dkVar.C, new c70.c5(dkVar.B, bool.booleanValue(), (byte) 18));
                    bVar3.invoke();
                }
                return new k84.f2();
            case 6:
                com.anthropic.claude.widget.codesessions.q.b bVar4 = (com.anthropic.claude.widget.codesessions.q.b) this.CG;
                Context context2 = (Context) this.CH;
                p80.n nVar2 = (p80.n) this.CJ;
                Locale locale = (Locale) this.CK;
                v4.b bVar5 = (v4.b) obj;
                int iOrdinal = bVar4.G.ordinal();
                if (iOrdinal == 0) {
                    i = R.string._0_resource_name_obfuscated_res_0x7f140f56;
                } else if (iOrdinal == 1) {
                    i = R.string._0_resource_name_obfuscated_res_0x7f140f57;
                } else if (iOrdinal != 2) {
                    i = iOrdinal != 3 ? R.string._0_resource_name_obfuscated_res_0x7f140f53 : R.string._0_resource_name_obfuscated_res_0x7f140f54;
                } else {
                    i = R.string._0_resource_name_obfuscated_res_0x7f140ab3;
                }
                String strF = g35.f.F(context2, i);
                String strF2 = bVar4.C;
                if (strF2 == null) {
                    strF2 = g35.f.F(context2, R.string._0_resource_name_obfuscated_res_0x7f140f55);
                }
                String str8 = strF2;
                String str9 = bVar4.D;
                String str10 = bVar4.F;
                String strJ = g35.f.J(context2, R.string._0_resource_name_obfuscated_res_0x7f1427da, j77.cc.C0(context2, bVar4.H, nVar2, true, locale));
                int iOrdinal2 = bVar4.J.ordinal();
                if (iOrdinal2 == 0) {
                    i24 = R.string._0_resource_name_obfuscated_res_0x7f140f4e;
                } else if (iOrdinal2 != 1) {
                    i24 = iOrdinal2 != 2 ? R.string._0_resource_name_obfuscated_res_0x7f140f50 : R.string._0_resource_name_obfuscated_res_0x7f140f4f;
                } else {
                    i24 = R.string._0_resource_name_obfuscated_res_0x7f140f51;
                }
                v4.d.C(bVar5, j77.cc.CW(strF, str8, str9, str10, strJ, g35.f.F(context2, i24)));
                return p51.b2.B;
            case 7:
                k92.bc_ bc_Var = (k92.bc_) this.CG;
                Context context3 = (Context) this.CH;
                Locale locale2 = (Locale) this.CJ;
                v4.d.C((v4.b) obj, j77.cc.CW(j77.cc.CJ(j77.z.B5(bc_Var), context3), k92.t.Q(locale2, bc_Var.D), j77.cc.CX(context3, bc_Var.G, (p80.n) this.CK, locale2)));
                return p51.b2.B;
            case 8:
                List list = (List) this.CG;
                l02.fj fjVar = (l02.fj) this.CH;
                l02.ff ffVar = (l02.ff) this.CJ;
                p69.g gVar5 = (p69.g) this.CK;
                l02.cq cqVar2 = (l02.cq) l02.fw.J(list, ((o6.h) fjVar.invoke()).CF, ((Boolean) obj).booleanValue(), ffVar);
                if (cqVar2 != null) {
                    gVar5.invoke(cqVar2);
                }
                return p51.b2.B;
            case 9:
                l02.fv fvVar = (l02.fv) this.CG;
                l02.fq fqVar = (l02.fq) this.CK;
                p69.b bVar6 = (p69.b) this.CH;
                p69.b bVar7 = (p69.b) this.CJ;
                if (fvVar.M() == fqVar) {
                    fvVar.G.setValue(null);
                    fvVar.R(((o6.h) bVar6.invoke()).CF, ((o6.h) bVar7.invoke()).CF);
                }
                return p51.b2.B;
            case 10:
                l02.fv.D((m4.dj) this.CG, (h9.c6) this.CH, (h9.dq) this.CJ, (h9.c6) this.CK, (l02.x) obj);
                return p51.b2.B;
            case 11:
                String str11 = (String) this.CG;
                p69.b bVar8 = (p69.b) this.CH;
                p69.b bVar9 = (p69.b) this.CJ;
                p69.g gVar6 = (p69.g) this.CK;
                n1.b9 b9Var2 = (n1.b9) obj;
                n1.b6.B4(str11, b9Var2);
                float f = ((o6.h) bVar8.invoke()).CF;
                p76.h hVar = (p76.h) bVar9.invoke();
                n1.b6.BJ(b9Var2, new n1.q(f, 0, new p76.f(((o6.h) hVar.B6()).CF, ((o6.h) hVar.G()).CF)));
                n1.b6.BH(b9Var2, new r4(gVar6, (byte) 15));
                return p51.b2.B;
            case 12:
                p70.b7 b7Var = (p70.b7) this.CG;
                l08.j jVar2 = (l08.j) this.CH;
                l08.h hVar2 = (l08.h) this.CJ;
                Object obj2 = this.CK;
                List list2 = (List) obj;
                Integer numCP = j77.ck.CP(jVar2, hVar2, list2);
                b7Var.CF = numCP;
                if (numCP == null) {
                    return list2;
                }
                int iIntValue = numCP.intValue();
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : list2) {
                    int i101 = i39 + 1;
                    if (i39 < 0) {
                        p52.v.B3();
                        throw null;
                    }
                    if (i39 != iIntValue) {
                        arrayList.add(obj3);
                    }
                    i39 = i101;
                }
                return arrayList.contains(obj2) ? arrayList : p52.b2.CZ(p52.v.S(obj2), arrayList);
            case 13:
                p93.d1 d1Var = (p93.d1) this.CG;
                l28.m mVar2 = (l28.m) this.CH;
                p70.b7 b7Var2 = (p70.b7) this.CJ;
                ArrayList arrayList2 = (ArrayList) this.CK;
                l13.cv cvVar = (l13.cv) obj;
                d1Var.Q(cvVar.B);
                synchronized (mVar2) {
                    b7Var2.CF = cvVar;
                    if (arrayList2.size() < 7200) {
                        arrayList2.add(cvVar);
                    }
                    break;
                }
                return p51.b2.B;
            case 14:
                Context context4 = (Context) this.CG;
                TelecomManager telecomManager = (TelecomManager) this.CH;
                AudioManager audioManager = (AudioManager) this.CJ;
                b15 b15Var = (b15) this.CK;
                l28.p pVar = l28.p.B;
                String packageName = context4.getPackageName();
                packageName.getClass();
                return new l18.bs(packageName, telecomManager, audioManager, b15Var, (l18.b4) obj);
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                lb lbVar = (lb) this.CG;
                p93.d1 d1Var2 = (p93.d1) this.CH;
                p93.d1 d1Var3 = (p93.d1) this.CJ;
                l13.l lVar2 = (l13.l) this.CK;
                l20.g gVar7 = (l20.g) obj;
                if (lbVar.C1 && d1Var2.getValue() == null && d1Var3.P(Boolean.FALSE, Boolean.TRUE)) {
                    ((l19.cq) lVar2.CG).P(gVar7);
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                q5 q5Var = (q5) this.CG;
                xq xqVar = (xq) this.CH;
                p93.d1 d1Var4 = (p93.d1) this.CJ;
                l19.cq cqVar3 = (l19.cq) this.CK;
                qx qxVar = (qx) obj;
                if (q5Var != null) {
                    Integer num = (Integer) d1Var4.getValue();
                    int iIntValue2 = ((Number) cqVar3.BH.CF.getValue()).intValue();
                    if (num != null && num.intValue() == iIntValue2 && cqVar3.G()) {
                        wVar = qxVar.C;
                        if (wVar instanceof l19.t) {
                            tVar = (l19.t) wVar;
                        } else {
                            tVar = null;
                        }
                        if (tVar == null) {
                            z = false;
                        } else {
                            str2 = qxVar.B.C;
                            synchronized (xqVar.G) {
                                try {
                                    if (xqVar.P) {
                                        z = false;
                                    } else {
                                        hashSet = xqVar.J;
                                        if (str2 == null) {
                                            str3 = "";
                                        } else {
                                            str3 = str2;
                                        }
                                        if (!hashSet.add(str3)) {
                                            if (str2 != null || !xqVar.K.contains(str2)) {
                                                if (xqVar.B == null) {
                                                    AtomicReference atomicReference = l28.v.B;
                                                    l28.v.C(4);
                                                } else if (str2 == null) {
                                                    AtomicReference atomicReference2 = l28.v.B;
                                                    l28.v.C(5);
                                                    SilentException.C(new SilentException("voice: a server's request for a yes to a tool call has no id, and was handed to nobody"), 2, 2);
                                                } else if (xqVar.F == null && p79.x.D1(qxVar.F)) {
                                                    SilentException.C(new SilentException("voice: a server's request for a yes to a tool call ended with no input, and was handed to nobody"), 2, 2);
                                                    xqVar.F.invoke(l20.ft.B(5, str2));
                                                } else {
                                                    str4 = qxVar.D;
                                                    if (str4 == null) {
                                                        str4 = "";
                                                    }
                                                    int i102 = q4.D;
                                                    try {
                                                        q14.w wVarB = l34.b.B();
                                                        if (str4.length() == 0) {
                                                            str4 = "{}";
                                                        }
                                                        nVarD = wVarB.D(str4);
                                                        if (nVarD instanceof q14.b4) {
                                                            b4Var = (q14.b4) nVarD;
                                                        } else {
                                                            b4Var = null;
                                                        }
                                                        if (b4Var != null) {
                                                            Map map = b4Var.CF;
                                                            linkedHashMap = new LinkedHashMap(p52.bl.B7(map.size()));
                                                            for (Object obj4 : map.entrySet()) {
                                                                Object key = ((Map.Entry) obj4).getKey();
                                                                nVar = (q14.n) ((Map.Entry) obj4).getValue();
                                                                if (nVar instanceof q14.b1) {
                                                                    objB = null;
                                                                } else if (!(nVar instanceof q14.b9)) {
                                                                    objB = nVar.toString();
                                                                } else if (((q14.b9) nVar).D()) {
                                                                    objB = ((q14.b9) nVar).B();
                                                                } else {
                                                                    objH = q14.p.H((q14.b9) nVar);
                                                                    if (objH == null) {
                                                                        b9Var = (q14.b9) nVar;
                                                                        if (bd6.M(b9Var)) {
                                                                            objH = q14.p.R(b9Var);
                                                                        } else {
                                                                            objH = null;
                                                                        }
                                                                        if (objH == null || (objH = q14.p.K((q14.b9) nVar)) != null) {
                                                                            objB = objH;
                                                                        } else {
                                                                            objB = ((q14.b9) nVar).B();
                                                                        }
                                                                    } else {
                                                                        objB = objH;
                                                                    }
                                                                }
                                                                linkedHashMap.put(key, objB);
                                                            }
                                                        } else {
                                                            linkedHashMap = null;
                                                        }
                                                        break;
                                                    } catch (IllegalArgumentException | StackOverflowError unused) {
                                                    }
                                                    if (linkedHashMap == null) {
                                                        AtomicReference atomicReference3 = l28.v.B;
                                                        l28.v.C(5);
                                                        SilentException.C(new SilentException("voice: the input of a server's request for a yes to a tool call is no JSON object, and the request was handed to nobody"), 2, 2);
                                                        gVar = xqVar.F;
                                                        if (gVar != null) {
                                                        }
                                                    } else {
                                                        hf hfVarB39 = qxVar.B39(false);
                                                        str5 = qxVar.B.G;
                                                        if (str5 == null) {
                                                            String str12 = qxVar.B.B;
                                                        } else if ((p79.x.D1(str5) ? null : str5) == null) {
                                                            String str13 = qxVar.B.B;
                                                        }
                                                        l20.fw fwVar = qxVar.B;
                                                        String str14 = fwVar.D;
                                                        p70.q.H(fwVar.L, "first_party");
                                                        l20.fw fwVar2 = qxVar.B;
                                                        String str15 = fwVar2.H;
                                                        p70.q.H(fwVar2.L, "first_party");
                                                        xp xpVar = new xp(xqVar, str2, hfVarB39, qxVar.B.J);
                                                        synchronized (xqVar.G) {
                                                            if (xqVar.P && !xqVar.K.contains(str2) && xqVar.J.contains(str2)) {
                                                                xqVar.H.put(str2, xpVar);
                                                                xqVar.L.add(str2);
                                                                xpVar.J = p90.b9.BD(xqVar.C, xqVar.D, 2, new l19.df((Object) xqVar, (Object) xpVar, (byte) 22));
                                                                xqVar.F();
                                                                p90.cx cxVar = xpVar.J;
                                                                if (cxVar != null) {
                                                                    cxVar.C4();
                                                                }
                                                                z = true;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            z = false;
                                        } else if (str2 == null && xqVar.H.containsKey(str2)) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }
                        if (z) {
                            z8 = true;
                        }
                    }
                } else {
                    wVar = qxVar.C;
                    if (wVar instanceof l19.t) {
                        tVar = (l19.t) wVar;
                    } else {
                        tVar = null;
                    }
                    if (tVar == null) {
                        z = false;
                    } else {
                        str2 = qxVar.B.C;
                        synchronized (xqVar.G) {
                            if (xqVar.P) {
                                z = false;
                            } else {
                                hashSet = xqVar.J;
                                if (str2 == null) {
                                    str3 = "";
                                } else {
                                    str3 = str2;
                                }
                                if (!hashSet.add(str3)) {
                                    if (str2 != null) {
                                    }
                                    if (xqVar.B == null) {
                                        AtomicReference atomicReference4 = l28.v.B;
                                        l28.v.C(4);
                                    } else if (str2 == null) {
                                        AtomicReference atomicReference5 = l28.v.B;
                                        l28.v.C(5);
                                        SilentException.C(new SilentException("voice: a server's request for a yes to a tool call has no id, and was handed to nobody"), 2, 2);
                                    } else if (xqVar.F == null) {
                                        str4 = qxVar.D;
                                        if (str4 == null) {
                                            str4 = "";
                                        }
                                        int i103 = q4.D;
                                        q14.w wVarB2 = l34.b.B();
                                        if (str4.length() == 0) {
                                            str4 = "{}";
                                        }
                                        nVarD = wVarB2.D(str4);
                                        if (nVarD instanceof q14.b4) {
                                            b4Var = (q14.b4) nVarD;
                                        } else {
                                            b4Var = null;
                                        }
                                        if (b4Var != null) {
                                            Map map2 = b4Var.CF;
                                            linkedHashMap = new LinkedHashMap(p52.bl.B7(map2.size()));
                                            while (r3.hasNext()) {
                                                Object key2 = ((Map.Entry) obj4).getKey();
                                                nVar = (q14.n) ((Map.Entry) obj4).getValue();
                                                if (nVar instanceof q14.b1) {
                                                    objB = null;
                                                } else if (!(nVar instanceof q14.b9)) {
                                                    objB = nVar.toString();
                                                } else if (((q14.b9) nVar).D()) {
                                                    objB = ((q14.b9) nVar).B();
                                                } else {
                                                    objH = q14.p.H((q14.b9) nVar);
                                                    if (objH == null) {
                                                        b9Var = (q14.b9) nVar;
                                                        if (bd6.M(b9Var)) {
                                                            objH = q14.p.R(b9Var);
                                                        } else {
                                                            objH = null;
                                                        }
                                                        if (objH == null) {
                                                            objB = objH;
                                                        } else {
                                                            objB = objH;
                                                        }
                                                    } else {
                                                        objB = objH;
                                                    }
                                                }
                                                linkedHashMap.put(key2, objB);
                                            }
                                        } else {
                                            linkedHashMap = null;
                                        }
                                        if (linkedHashMap == null) {
                                            AtomicReference atomicReference6 = l28.v.B;
                                            l28.v.C(5);
                                            SilentException.C(new SilentException("voice: the input of a server's request for a yes to a tool call is no JSON object, and the request was handed to nobody"), 2, 2);
                                            gVar = xqVar.F;
                                            if (gVar != null) {
                                            }
                                        } else {
                                            hf hfVarB310 = qxVar.B39(false);
                                            str5 = qxVar.B.G;
                                            if (str5 == null) {
                                                String str16 = qxVar.B.B;
                                            } else if ((p79.x.D1(str5) ? null : str5) == null) {
                                                String str17 = qxVar.B.B;
                                            }
                                            l20.fw fwVar3 = qxVar.B;
                                            String str18 = fwVar3.D;
                                            p70.q.H(fwVar3.L, "first_party");
                                            l20.fw fwVar4 = qxVar.B;
                                            String str19 = fwVar4.H;
                                            p70.q.H(fwVar4.L, "first_party");
                                            xp xpVar2 = new xp(xqVar, str2, hfVarB310, qxVar.B.J);
                                            synchronized (xqVar.G) {
                                                if (xqVar.P) {
                                                }
                                            }
                                        }
                                    } else {
                                        str4 = qxVar.D;
                                        if (str4 == null) {
                                            str4 = "";
                                        }
                                        int i104 = q4.D;
                                        q14.w wVarB3 = l34.b.B();
                                        if (str4.length() == 0) {
                                            str4 = "{}";
                                        }
                                        nVarD = wVarB3.D(str4);
                                        if (nVarD instanceof q14.b4) {
                                            b4Var = (q14.b4) nVarD;
                                        } else {
                                            b4Var = null;
                                        }
                                        if (b4Var != null) {
                                            Map map3 = b4Var.CF;
                                            linkedHashMap = new LinkedHashMap(p52.bl.B7(map3.size()));
                                            while (r3.hasNext()) {
                                                Object key3 = ((Map.Entry) obj4).getKey();
                                                nVar = (q14.n) ((Map.Entry) obj4).getValue();
                                                if (nVar instanceof q14.b1) {
                                                    objB = null;
                                                } else if (!(nVar instanceof q14.b9)) {
                                                    objB = nVar.toString();
                                                } else if (((q14.b9) nVar).D()) {
                                                    objB = ((q14.b9) nVar).B();
                                                } else {
                                                    objH = q14.p.H((q14.b9) nVar);
                                                    if (objH == null) {
                                                        b9Var = (q14.b9) nVar;
                                                        if (bd6.M(b9Var)) {
                                                            objH = q14.p.R(b9Var);
                                                        } else {
                                                            objH = null;
                                                        }
                                                        if (objH == null) {
                                                            objB = objH;
                                                        } else {
                                                            objB = objH;
                                                        }
                                                    } else {
                                                        objB = objH;
                                                    }
                                                }
                                                linkedHashMap.put(key3, objB);
                                            }
                                        } else {
                                            linkedHashMap = null;
                                        }
                                        if (linkedHashMap == null) {
                                            AtomicReference atomicReference7 = l28.v.B;
                                            l28.v.C(5);
                                            SilentException.C(new SilentException("voice: the input of a server's request for a yes to a tool call is no JSON object, and the request was handed to nobody"), 2, 2);
                                            gVar = xqVar.F;
                                            if (gVar != null) {
                                            }
                                        } else {
                                            hf hfVarB311 = qxVar.B39(false);
                                            str5 = qxVar.B.G;
                                            if (str5 == null) {
                                                String str110 = qxVar.B.B;
                                            } else if ((p79.x.D1(str5) ? null : str5) == null) {
                                                String str111 = qxVar.B.B;
                                            }
                                            l20.fw fwVar5 = qxVar.B;
                                            String str112 = fwVar5.D;
                                            p70.q.H(fwVar5.L, "first_party");
                                            l20.fw fwVar6 = qxVar.B;
                                            String str113 = fwVar6.H;
                                            p70.q.H(fwVar6.L, "first_party");
                                            xp xpVar3 = new xp(xqVar, str2, hfVarB311, qxVar.B.J);
                                            synchronized (xqVar.G) {
                                                if (xqVar.P) {
                                                }
                                            }
                                        }
                                    }
                                    z = false;
                                    break;
                                } else if (str2 == null) {
                                    z = false;
                                } else {
                                    z = false;
                                }
                            }
                        }
                    }
                    if (z) {
                        z8 = true;
                    }
                }
                return Boolean.valueOf(z8);
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                p69.g gVar8 = (p69.g) this.CG;
                p70.b2 b2Var4 = (p70.b2) this.CJ;
                p69.b bVar10 = (p69.b) this.CH;
                l19.h1 h1Var = (l19.h1) this.CK;
                k4 k4Var = (k4) obj;
                if (((Boolean) gVar8.invoke(k4Var)).booleanValue()) {
                    return k4Var;
                }
                b2Var4.CF = true;
                bVar10.invoke();
                hj hjVar = k4Var.KJ;
                if (hjVar == null) {
                    hjVar = hj.CG;
                }
                k4 k4VarB38 = k4.B38(k4Var, true, false, false, false, false, false, false, false, false, false, false, false, false, 0, null, false, false, false, hjVar, 126008);
                return (h1Var.F && k4VarB38.K2) ? k4.B38(k4VarB38, false, false, false, false, false, false, false, false, false, false, false, false, false, 0, null, false, false, false, null, 524263) : k4VarB38;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                qk qkVar = (qk) this.CG;
                p69.g gVar9 = (p69.g) this.CH;
                q14.w wVar2 = (q14.w) this.CJ;
                l19.dp dpVar = (l19.dp) this.CK;
                Integer num2 = (Integer) obj;
                int iIntValue3 = num2.intValue();
                synchronized (qkVar.C) {
                    qkVar.D = Math.max(qkVar.D, iIntValue3);
                }
                return new pp((l33.b1) gVar9.invoke(num2), qkVar, iIntValue3, wVar2, dpVar);
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                p69.b bVar11 = (p69.b) this.CH;
                p90.cx cxVar2 = (p90.cx) this.CG;
                l21.bk bkVar = (l21.bk) this.CJ;
                l21.bm bmVar = (l21.bm) this.CK;
                bVar11.invoke();
                cxVar2.J(null);
                if (bkVar == bmVar.B5) {
                    bmVar.B3.R(null, Float.valueOf(0.0f));
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                return ((l33.x) this.CG).G((String) this.CH, (Map) obj, (l33.b1) this.CJ, (d44.w) this.CK);
            case 21:
                l94.b bVar12 = (l94.b) this.CG;
                m90.dq dqVar = (m90.dq) this.CH;
                m60.b bVar13 = (m60.b) this.CJ;
                l9 l9Var = (l9) this.CK;
                l94.c cVar2 = (l94.c) obj;
                bVar12.B(cVar2, dqVar, 2);
                if (bVar13.B.L().F() - l9Var.B < 14400000) {
                    bVar12.B(cVar2, m60.b.F(l9Var), 2);
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                m38.b bVar14 = (m38.b) this.CG;
                RumRawEvent.AddError addError = (RumRawEvent.AddError) this.CH;
                com.datadog.android.rum.internal.domain.scope.h hVar3 = (com.datadog.android.rum.internal.domain.scope.h) this.CJ;
                String str20 = (String) this.CK;
                m78.b bVar15 = (m78.b) obj;
                String str21 = bVar14.F;
                bVar15.M(str21 == null ? "" : str21, new m78.j(null, null));
                Throwable th2 = addError.D;
                long j = addError.K.B;
                if (th2 instanceof ANRException) {
                    long j30 = hVar3.BF;
                    l96.b bVar16 = hVar3.C;
                    long j60 = (j30 + j) - 5000;
                    m00.w feature = bVar16.getFeature("profiling");
                    if (feature != null) {
                        feature.B(new m36.b(str20, j60, new m36.j(bVar14.B, bVar14.C, str21, bVar14.G)));
                    }
                    bVar16.X(j);
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                String str22 = (String) this.CG;
                List list3 = (List) this.CH;
                String str23 = (String) this.CJ;
                Integer num3 = (Integer) this.CK;
                p26.bf bfVar = (p26.bf) obj;
                bfVar.B(str22 + "\u200e");
                for (Object obj5 : list3) {
                    int i105 = i100 + 1;
                    if (i100 < 0) {
                        p52.v.B3();
                        throw null;
                    }
                    p23.bc_ bc_Var2 = (p23.bc_) obj5;
                    if (i100 > 0) {
                        bfVar.B("\u200b");
                    }
                    String strBJ = bc_Var2.B;
                    if (strBJ.length() == 0) {
                        strBJ = "�";
                    }
                    if (num3 != null) {
                        strBJ = p23.s.BK(strBJ, num3.intValue());
                    }
                    if (i100 == p52.v.R(list3)) {
                        strBJ = p23.s.BJ(strBJ);
                    }
                    p23.s.L(bfVar, strBJ, new p23.bb(str23, i100, list3.size()), new f31.bw((Object) bc_Var2, (byte) 24), new i9.d(772691108, new k87.k((Object) str23, i100, (Object) bc_Var2, (byte) 12), true));
                    i100 = i105;
                }
                bfVar.B("\u200e");
                return p51.b2.B;
            case 24:
                p69.g gVar10 = (p69.g) this.CG;
                m3.cf cfVar = (m3.cf) this.CH;
                m3.cf cfVar2 = (m3.cf) this.CJ;
                h9.c6 c6Var2 = (h9.c6) this.CK;
                k2.d dVar3 = (k2.d) obj;
                String str24 = (String) gVar10.invoke(dVar3);
                if (str24 != null) {
                    String str25 = str24.equals(cfVar.B) ? str24 : null;
                    if (str25 != null) {
                        h9.b7 b7Var3 = p25.bw.B;
                        p25.f fVar = (p25.f) c6Var2.getValue();
                        m1.bh bhVar = (m1.bh) cfVar2.B;
                        fVar.D(bhVar != null ? bhVar.BT(dVar3.B) : dVar3.B, str25);
                    }
                }
                return p51.b2.B;
            case 25:
                p26.bb bbVar = (p26.bb) this.CG;
                List list4 = (List) this.CH;
                p69.g gVar11 = (p69.g) this.CJ;
                h9.c6 c6Var3 = (h9.c6) this.CK;
                n4.bn bnVar = (n4.bn) obj;
                n4.bn bnVar2 = bbVar.C;
                int iN = bnVar2 != null ? p26.p.N(bnVar, bnVar2) : 0;
                int iB7 = p52.bl.B7(p52.b3.B5(list4, 10));
                if (iB7 < 16) {
                    iB7 = 16;
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(iB7);
                for (Object obj6 : list4) {
                    p26.d dVar4 = (p26.d) obj6;
                    List listF = (List) bbVar.D.get(dVar4);
                    if (listF == null) {
                        listF = p26.p.F(bnVar, p52.v.S(dVar4), bbVar.B);
                    } else {
                        if (dVar4.C >= iN) {
                            listF = null;
                        }
                        if (listF == null) {
                            listF = p26.p.F(bnVar, p52.v.S(dVar4), bbVar.B);
                        }
                    }
                    linkedHashMap2.put(obj6, listF);
                }
                bbVar.D = linkedHashMap2;
                bbVar.C = bnVar;
                c6Var3.setValue(p52.b3.B6(linkedHashMap2.values()));
                gVar11.invoke(bnVar);
                return p51.b2.B;
            case 26:
                CancellationSignal cancellationSignal = (CancellationSignal) this.CG;
                s5.d dVar5 = (s5.d) this.CH;
                Context context5 = dVar5.F;
                Executor executor = (Executor) this.CJ;
                r4.m mVar3 = (r4.m) this.CK;
                n79.n nVar3 = (n79.n) obj;
                p51.b2 b2Var5 = p51.b2.B;
                PendingIntent pendingIntentB4 = nVar3.B4();
                n79.s sVarS = nVar3.S();
                if (pendingIntentB4 != null || sVarS != null) {
                    if (pendingIntentB4 != null) {
                        Intent intent = new Intent(context5, (Class<?>) HiddenActivity.class);
                        r9.c.B(dVar5.K, intent, "CREATE_PUBLIC_KEY_CREDENTIAL");
                        intent.putExtra("EXTRA_FLOW_PENDING_INTENT", pendingIntentB4);
                        try {
                            context5.startActivity(intent);
                        } catch (Exception unused2) {
                            CredentialProviderPlayServicesImpl.Companion.getClass();
                            if (!r8.l.B(cancellationSignal)) {
                                Executor executor2 = dVar5.H;
                                if (executor2 == null) {
                                    p70.q.M("executor");
                                    throw null;
                                }
                                executor2.execute(new s5.c(dVar5, (byte) 1));
                            }
                        }
                    }
                    if (sVarS != null) {
                        r4.d dVarM = l58.b.M(sVarS.B4(), sVarS.S());
                        if (dVarM instanceof r4.h) {
                            CredentialProviderPlayServicesImpl.Companion.getClass();
                            if (!r8.l.B(cancellationSignal)) {
                                executor.execute(new s4.c(mVar3, (r4.h) dVarM, b));
                            }
                        } else if (pendingIntentB4 == null) {
                            CredentialProviderPlayServicesImpl.Companion.getClass();
                            if (!r8.l.B(cancellationSignal)) {
                                executor.execute(new r8.c(mVar3, (byte) 9));
                            }
                        }
                    } else if (pendingIntentB4 == null) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!r8.l.B(cancellationSignal)) {
                            executor.execute(new r8.c(mVar3, (byte) 9));
                        }
                    }
                    break;
                } else {
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (!r8.l.B(cancellationSignal)) {
                        executor.execute(new r8.c(mVar3, (byte) 8));
                    }
                }
                return b2Var5;
            default:
                CancellationSignal cancellationSignal2 = (CancellationSignal) this.CG;
                s6.b bVar17 = (s6.b) this.CH;
                Context context6 = bVar17.F;
                Executor executor3 = (Executor) this.CJ;
                r4.m mVar4 = (r4.m) this.CK;
                n79.b7 b7Var4 = (n79.b7) obj;
                p51.b2 b2Var6 = p51.b2.B;
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!r8.l.B(cancellationSignal2)) {
                    Intent intent2 = new Intent(context6, (Class<?>) HiddenActivity.class);
                    r9.c.B(bVar17.K, intent2, "BEGIN_SIGN_IN");
                    intent2.putExtra("EXTRA_FLOW_PENDING_INTENT", b7Var4.S());
                    try {
                        context6.startActivity(intent2);
                    } catch (Exception unused3) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!r8.l.B(cancellationSignal2)) {
                            executor3.execute(new r8.c(mVar4, (byte) 10));
                        }
                    }
                    break;
                }
                return b2Var6;
        }
    }

    public /* synthetic */ gn(l02.fv fvVar, l02.fq fqVar, p69.b bVar, p69.b bVar2) {
        this.CF = (byte) 9;
        this.CG = fvVar;
        this.CK = fqVar;
        this.CH = bVar;
        this.CJ = bVar2;
    }

    public /* synthetic */ gn(p69.b bVar, p90.cx cxVar, l21.bk bkVar, l21.bm bmVar) {
        this.CF = (byte) 19;
        this.CH = bVar;
        this.CG = cxVar;
        this.CJ = bkVar;
        this.CK = bmVar;
    }

    public /* synthetic */ gn(p69.g gVar, p70.b2 b2Var, p69.b bVar, l19.h1 h1Var) {
        this.CF = (byte) 17;
        this.CG = gVar;
        this.CJ = b2Var;
        this.CH = bVar;
        this.CK = h1Var;
    }

    public /* synthetic */ gn(h9.c6 c6Var, k84.dk dkVar, Boolean bool, p69.b bVar) {
        this.CF = (byte) 5;
        this.CG = c6Var;
        this.CJ = dkVar;
        this.CK = bool;
        this.CH = bVar;
    }

    public /* synthetic */ gn(fz fzVar, p69.b bVar, f9 f9Var, p69.b bVar2) {
        this.CF = (byte) 0;
        this.CG = fzVar;
        this.CH = bVar;
        this.CK = f9Var;
        this.CJ = bVar2;
    }

    public /* synthetic */ gn(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.CF = b;
        this.CG = obj;
        this.CH = obj2;
        this.CJ = obj3;
        this.CK = obj4;
    }
}
