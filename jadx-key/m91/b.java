package m91;

import android.content.Context;
import android.os.Build;
import android.security.keystore.KeyGenParameterSpec;
import android.view.View;
import c61.c96;
import c61.cw2;
import c61.d24;
import c61.d26;
import c84.d3;
import c84.f4;
import c89.cp;
import c92.b6;
import c92.bb;
import c92.br;
import c92.bv;
import com.google.firebase.components.ComponentRegistrar;
import d98.fq;
import f04.dp;
import f4.d7;
import f60.b1;
import f60.f2;
import f60.f3;
import f62.jc;
import f62.jd;
import f62.k0;
import f67.b7;
import f70.b4;
import f76.b8;
import f76.bd;
import f76.bj;
import f76.w;
import f81.b9;
import f88.dq;
import f88.dx;
import f88.jj;
import f88.k5;
import f88.kl;
import f88.vg;
import g04.b3;
import g04.bf;
import g04.l;
import g04.p;
import h9.cj;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.spec.ECGenParameterSpec;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import k32.d5;
import m90.l2;
import p52.b2;
import p70.q;
import p79.x;
import p80.n;
import z9.cg;

/* JADX INFO: loaded from: classes.dex */
public final class b implements p58.j, m01.b, l95.b, m62.d, c, o79.j, b02.c {
    public final /* synthetic */ byte CF;

    public b(int i, TimeUnit timeUnit) {
        this.CF = (byte) 12;
        timeUnit.toNanos(i);
        String lowerCase = timeUnit.name().toLowerCase(Locale.ROOT);
        if (i == 1) {
            lowerCase.substring(0, lowerCase.length() - 1);
        }
        new AtomicLong(System.nanoTime());
    }

    public static t5.d G(int i) {
        return new t5.d(z7.d.R("accounts_", i));
    }

    public static String Q(String str) {
        return str == null ? "list" : "file/".concat(g18.g.B(x.DF(str, "/")));
    }

    public static t5.d R(int i) {
        return new t5.d(z7.d.R("locked_at_leave_", i));
    }

    public static ArrayList S(byte[] bArr, boolean z) throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException, NoSuchProviderException, InvalidAlgorithmParameterException {
        KeyGenParameterSpec.Builder attestationChallenge = new KeyGenParameterSpec.Builder("sync_1", 4).setAlgorithmParameterSpec(new ECGenParameterSpec("secp256r1")).setDigests("SHA-256").setAttestationChallenge(bArr);
        if (z && Build.VERSION.SDK_INT >= 31) {
            attestationChallenge.setDevicePropertiesAttestationIncluded(true);
        }
        KeyGenParameterSpec keyGenParameterSpecBuild = attestationChallenge.build();
        keyGenParameterSpecBuild.getClass();
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("EC", "AndroidKeyStore");
        keyPairGenerator.initialize(keyGenParameterSpecBuild);
        keyPairGenerator.generateKeyPair();
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        Certificate[] certificateChain = keyStore.getCertificateChain("sync_1");
        if (certificateChain == null) {
            certificateChain = new Certificate[0];
        }
        ArrayList arrayList = new ArrayList(certificateChain.length);
        for (Certificate certificate : certificateChain) {
            arrayList.add(certificate.getEncoded());
        }
        return arrayList;
    }

    public static t5.d T(int i) {
        return new t5.d(z7.d.R("left_at_lock_", i));
    }

    public static t5.d V(int i) {
        return new t5.d(z7.d.R("organizations_", i));
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002d  */
    public static void W(bf bfVar) {
        cp cpVar;
        c96 c96VarG;
        c96 c96VarF;
        bfVar.B();
        jc jcVar = (jc) bfVar.C;
        k0 k0VarFL = jcVar.FL();
        cj cjVar = jcVar.BK;
        d26 d26Var = k0VarFL.L;
        if (d26Var != null) {
            if (d26Var.equals((d26) cjVar.getValue())) {
                d26Var = null;
            }
            if (d26Var != null) {
                String str = d26Var.CJ;
                if (str == null) {
                    str = null;
                } else {
                    if (str.length() <= 0) {
                        str = null;
                    }
                    if (str == null) {
                        str = null;
                    }
                }
                dx dxVarBL = jcVar.BL();
                if (str == null || b9.BM(dxVarBL, str)) {
                    cjVar.setValue(d26Var);
                    if (str == null || bj.B(dxVarBL, str)) {
                        return;
                    }
                    b4 b4Var = b4.B;
                    List list = d26Var.CM;
                    d24 d24Var = (d24) b2.C3(list);
                    d3 d3VarB3 = null;
                    if (d24Var != null && (c96VarF = d24Var.F()) != null) {
                        d3VarB3 = b4.B3(c96VarF);
                    }
                    d24 d24Var2 = (d24) b2.CF(list);
                    d3 d3VarB4 = null;
                    if (d24Var2 != null && (c96VarG = d24Var2.G()) != null) {
                        d3VarB4 = b4.B3(c96VarG);
                    }
                    if (d3VarB3 == null || d3VarB4 == null) {
                        h47.d.CF("SafeguardFallbackState");
                        cpVar = null;
                    } else {
                        String strD = ((d24) b2.CC(list)).D();
                        if (strD == null || strD.length() <= 0) {
                            strD = null;
                        }
                        String str2 = d26Var.CK;
                        if (str2 == null || str2.length() <= 0) {
                            str2 = null;
                        }
                        String str3 = d26Var.CL;
                        if (str3 == null || str3.length() <= 0) {
                            str3 = null;
                        }
                        List list2 = d26Var.CN;
                        ArrayList arrayList = new ArrayList();
                        Iterator it = list2.iterator();
                        while (it.hasNext()) {
                            f4 f4VarV = b4.V((cw2) it.next());
                            if (f4VarV != null) {
                                arrayList.add(f4VarV);
                            }
                        }
                        cpVar = new cp(d3VarB3, d3VarB4, null, strD, str2, str3, arrayList);
                    }
                    if (cpVar != null) {
                        k5 k5Var = dxVarBL.F().F;
                        String str4 = k5Var != null ? k5Var.C : null;
                        if ((str4 != null ? str4.equals(str) : false) && q.H(((cp) k5Var.B).C.B38(), cpVar.C.B38())) {
                            return;
                        }
                        dp.M(jcVar, new g04.q(cpVar, str, 0));
                        b1.C(jcVar, "hub model switch raised from the row's record", new g59.b2("turn", str));
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:84:0x016a  */
    public static void X(bf bfVar, bd bdVar) {
        boolean z;
        String str;
        boolean z8;
        bfVar.B();
        jc jcVar = (jc) bfVar.C;
        switch (b7.B8(bdVar)) {
            case -1:
                o80.k.X();
                break;
            case 0:
                c92.b9 b9VarQ = ((b8) bdVar).Q();
                if (b9VarQ != null && jd.G(jcVar)) {
                    Set set = bj.B;
                    kl klVar = jcVar.BL().D;
                    if (!(klVar.D instanceof b6) && !(klVar.F instanceof b6)) {
                        bj.BC(jcVar, b9VarQ);
                        break;
                    }
                }
                break;
            case 1:
                w wVar = (w) bdVar;
                if (wVar.R()) {
                    dp.C2(jcVar);
                }
                c92.b9 b9VarS = wVar.S();
                if (b9VarS != null) {
                    bj.BC(jcVar, b9VarS);
                }
                bfVar.B();
                b3 b3Var = bfVar.F;
                if (wVar.B() != null || jcVar.BT().J) {
                    br brVarT = wVar.T();
                    if (brVarT != null) {
                        n nVar = n.CH;
                        bfVar.B();
                        dp.M(jcVar, new g04.x(new vg(brVarT, p80.h.B(b3Var.B))));
                    }
                    bv bvVarQ = wVar.Q();
                    if (bvVarQ != null) {
                        c92.b9 b9VarS2 = wVar.S();
                        if (b9VarS2 != null) {
                            z = bb.D(b9VarS2);
                        }
                        bfVar.B();
                        long jLongValue = b3Var.B;
                        Long L = wVar.L();
                        if (L != null) {
                            if (jLongValue - L.longValue() <= 300000) {
                                L = null;
                            }
                            if (L != null) {
                                jLongValue = L.longValue();
                            }
                        }
                        n nVar2 = n.CH;
                        dp.M(jcVar, new l(new jj(bvVarQ, z, p80.h.B(jLongValue))));
                    }
                }
                dq dqVarP = wVar.P();
                if (dqVarP != null) {
                    bfVar.B();
                    jcVar.BZ.setValue(dqVarP);
                }
                break;
            case 2:
                cp cpVarP = ((f76.x) bdVar).P();
                if (cpVarP != null) {
                    bfVar.B();
                    String str2 = jcVar.FL().C;
                    if (str2 == null) {
                        str2 = null;
                    }
                    Set set2 = bj.B;
                    d26 d26Var = jcVar.FL().L;
                    String str3 = null;
                    if (d26Var != null && (str = d26Var.CJ) != null) {
                        if (str.length() <= 0) {
                            str = null;
                        }
                        if (str != null) {
                            List list = d26Var.CM;
                            if (list.isEmpty()) {
                                z8 = false;
                            } else {
                                Iterator it = list.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        d24 d24Var = (d24) it.next();
                                        c96 c96VarF = d24Var.F();
                                        if (q.H(c96VarF != null ? c96VarF.D() : null, cpVarP.B.B38())) {
                                            c96 c96VarG = d24Var.G();
                                            z8 = true;
                                            if (q.H(c96VarG != null ? c96VarG.D() : null, cpVarP.C.B38())) {
                                            }
                                        }
                                    } else {
                                        z8 = false;
                                    }
                                }
                            }
                            d5 d5Var = new d5(str);
                            if ((!z8 || !jcVar.F1()) && !bj.K(jcVar.BL(), str)) {
                                d5Var = null;
                            }
                            if (d5Var != null) {
                                str3 = d5Var.B;
                            }
                        }
                    }
                    if (str3 == null || (b9.BM(jcVar.BL(), str3) && !bj.B(jcVar.BL(), str3))) {
                        if (str3 != null) {
                            str2 = str3;
                        }
                        dp.M(jcVar, new g04.q(cpVarP, str2, 0));
                        k5 k5Var = jcVar.BL().F().F;
                        String str4 = k5Var != null ? k5Var.C : null;
                        if (str4 != null && bj.B(jcVar.BL(), str4)) {
                            dp.M(jcVar, new p(str4, 0));
                            break;
                        }
                    }
                }
                break;
            case 3:
                bfVar.D(new f62.dq(f60.dp.CH));
                break;
            case 4:
                bfVar.D(new f62.dq(new f3(((f76.b6) bdVar).P())));
                break;
            case 5:
                bfVar.D(new f62.dq(f2.CH));
                break;
        }
    }

    @Override // m62.d
    public void B() {
    }

    @Override // m91.h
    public void C(Context context) {
    }

    @Override // o79.j
    public List D(ComponentRegistrar componentRegistrar) {
        ArrayList arrayList = new ArrayList();
        for (o79.d dVar : componentRegistrar.getComponents()) {
            String str = dVar.B;
            if (str != null) {
                d7 d7Var = new d7(str, dVar, (byte) 13);
                Set set = dVar.C;
                Set set2 = dVar.D;
                boolean z = dVar.F;
                boolean z8 = dVar.G;
                dVar = new o79.d(str, set, set2, z ? 1 : 0, z8 ? 1 : 0, d7Var, dVar.J);
            }
            arrayList.add(dVar);
        }
        return arrayList;
    }

    @Override // m62.d
    public m62.c F() {
        return new m64.b(null, null);
    }

    @Override // l95.b
    public void H() {
    }

    @Override // l95.b
    public void J(Object obj, m24.b bVar) {
    }

    @Override // l95.b
    public void K(j4.p pVar, m09.g gVar) {
    }

    @Override // m91.h
    public void L(l96.b bVar, Context context) {
    }

    @Override // m91.c
    public j M(View view, float f, float f22) {
        return null;
    }

    @Override // l95.b
    public void N() {
    }

    @Override // m91.c
    public j P(View view, float f, float f22) {
        return null;
    }

    public boolean equals(Object obj) {
        switch (this.CF) {
            case 0:
                if (this != obj) {
                    return b.class.equals(obj != null ? obj.getClass() : null);
                }
                return true;
            default:
                return super.equals(obj);
        }
    }

    public int hashCode() {
        switch (this.CF) {
            case 0:
                return b.class.hashCode();
            default:
                return super.hashCode();
        }
    }

    public String toString() {
        switch (this.CF) {
            case 14:
                int iHashCode = hashCode();
                l2.J(16);
                String string = Integer.toString(iHashCode, 16);
                string.getClass();
                return fq.B5("CreationExtras.Key@", string, "<", p70.b8.B(cg.class).D(), ">");
            default:
                return super.toString();
        }
    }

    public /* synthetic */ b(byte b) {
        this.CF = b;
    }
}
