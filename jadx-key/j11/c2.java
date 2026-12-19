package j11;

import android.content.Context;
import android.hardware.biometrics.BiometricManager;
import android.os.Build;
import android.os.SystemClock;
import android.security.keystore.KeyGenParameterSpec;
import android.security.keystore.KeyInfo;
import android.security.keystore.KeyPermanentlyInvalidatedException;
import android.util.Base64;
import d54.ss;
import f04.dp;
import i50.dh;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyFactory;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.UnrecoverableKeyException;
import java.security.cert.Certificate;
import java.security.spec.ECGenParameterSpec;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class c2 implements cb {
    public static final byte[] K = p79.b5.BT("anthropic.device_binding_test.v1");
    public static final p79.v L = new p79.v("internal Keystore code: (-?[0-9]+)");
    public final Context B;
    public final ct C;
    public final int D;
    public final p51.p F;
    public final bl G;
    public final bl H;
    public final String J;

    public c2(Context context, String str, ct ctVar) {
        int i = Build.VERSION.SDK_INT;
        this.B = context;
        this.C = ctVar;
        this.D = i;
        this.F = p51.j.D(new dh((byte) 12));
        this.G = new bl("trusted_device_reattest_".concat(str), "trusted_device_binding_".concat(str));
        this.H = new bl("trusted_device_reattest_v2_".concat(str), "trusted_device_binding_v2_".concat(str));
        this.J = "trusted_device_binding_tee_".concat(str);
    }

    public static Signature B3(PrivateKey privateKey) throws NoSuchAlgorithmException, InvalidKeyException {
        Signature signature = Signature.getInstance(p70.q.H(privateKey.getAlgorithm(), "ML-DSA") ? "ML-DSA-65" : "SHA256withECDSA");
        signature.initSign(privateKey);
        return signature;
    }

    public static final boolean V(c2 c2Var, Exception exc, LinkedHashMap linkedHashMap, String str) {
        try {
            c2Var.J(str, false, null, false, false);
            return true;
        } catch (Exception e) {
            W("device_binding_test_sign_failed_no_tee_key", ss.N("New StrongBox device-binding key failed its test signature; no TEE key took its place (", i3.b.B4(e), ")"), exc, linkedHashMap);
            return false;
        }
    }

    public static void W(String str, String str2, Exception exc, Map map) {
        g31.c cVar = g31.c.CG;
        c48.m mVar = g31.l.B;
        if (mVar != null && mVar.H(cVar)) {
            mVar.J(cVar, "Claude", ss.N(str2, ": ", f07.bb.BN(exc)));
        }
        String strB4 = i3.b.B4(exc);
        dp.C8(p52.v.T(str, strB4), g59.z.CG, ss.N(str2, ": ", strB4), exc, false, map, null, 168);
    }

    public final void B() {
        for (bl blVar : p52.v.T(S(), this.H)) {
            try {
                R().deleteEntry(blVar.B);
            } catch (Throwable unused) {
            }
            try {
                R().deleteEntry(blVar.C);
            } catch (Throwable unused2) {
            }
        }
        try {
            R().deleteEntry(this.J);
        } catch (Throwable unused3) {
        }
    }

    public final byte[] B0(String str, byte[] bArr) throws NoSuchAlgorithmException, UnrecoverableKeyException, SignatureException, InvalidKeyException, KeyStoreException {
        Key key = R().getKey(str, null);
        PrivateKey privateKey = key instanceof PrivateKey ? (PrivateKey) key : null;
        if (privateKey == null) {
            if (R().containsAlias(str)) {
                throw new UnrecoverableKeyException("no private key under the alias");
            }
            return null;
        }
        Signature signatureB3 = B3(privateKey);
        if (p70.q.H(signatureB3.getAlgorithm(), "ML-DSA-65")) {
            ThreadLocal threadLocal = g18.c.B;
            bArr = MessageDigest.getInstance("SHA-384").digest(bArr);
            bArr.getClass();
        }
        signatureB3.update(bArr);
        byte[] bArrSign = signatureB3.sign();
        bArrSign.getClass();
        return bArrSign;
    }

    public final byte[] B1(String str, byte[] bArr) throws Exception {
        Object lVar;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            return B0(str, bArr);
        } catch (Exception e) {
            if (p70.q.H(H(e).get("keystore_error"), 12) || SystemClock.elapsedRealtime() - jElapsedRealtime >= 240000) {
                throw e;
            }
            try {
                lVar = B0(str, bArr);
            } catch (Throwable th) {
                lVar = new p51.l(th);
            }
            if (p51.m.B(lVar) != null) {
                throw e;
            }
            byte[] bArr2 = (byte[]) lVar;
            if (bArr2 == null) {
                return null;
            }
            W("device_binding_signed_on_second_try", "Device-binding sign passed on the second try, after", e, p52.bk.BJ(H(e), Z(L().C)));
            return bArr2;
        }
    }

    public final byte[] B2(byte[] bArr) {
        try {
            return B1(L().C, bArr);
        } catch (Exception e) {
            W("device_binding_sign_failed", "Device-binding sign failed", e, p52.bk.BJ(H(e), Z(L().C)));
            return null;
        }
    }

    public final void C() {
        try {
            R().deleteEntry(L().B);
        } catch (Throwable unused) {
        }
    }

    public final String D(String str, boolean z) throws Exception {
        if (!R().containsAlias(str)) {
            K(z, null, str);
        }
        Certificate certificate = R().getCertificate(str);
        if (certificate == null) {
            try {
                R().deleteEntry(str);
            } catch (Throwable unused) {
            }
            throw new KeyStoreException("No certificate for a trusted-device key; deleted the corrupted entry");
        }
        String strEncodeToString = Base64.encodeToString(certificate.getPublicKey().getEncoded(), 2);
        strEncodeToString.getClass();
        return strEncodeToString;
    }

    public final b8 F(bl blVar, boolean z) {
        boolean z8;
        String strD;
        boolean zM = M();
        if (!zM && !z) {
            return null;
        }
        boolean z10 = false;
        try {
            z8 = !R().containsAlias(blVar.C);
            try {
                boolean zContainsAlias = R().containsAlias(blVar.B);
                boolean z11 = zM && !zContainsAlias;
                try {
                    String strD2 = D(blVar.C, false);
                    if (zContainsAlias || zM) {
                        try {
                            strD = D(blVar.B, true);
                        } catch (Exception e) {
                            if (X(30) || !z11 || !z) {
                                throw e;
                            }
                            g31.j jVar = g31.j.CG;
                            c48.m mVar = g31.l.B;
                            if (mVar != null && mVar.H(jVar)) {
                                mVar.J(jVar, "Claude", "Reattest key could not be made; enrolling with the binding key alone: ".concat(f07.bb.BN(e)));
                            }
                            g59.b1 b1Var = g59.b1.B;
                            g59.b1.C("Enroll: the reattest key could not be made on Android 10; enrolling with the binding key alone", new g59.b2[0], "Log");
                            try {
                                R().deleteEntry(blVar.B);
                            } catch (Throwable unused) {
                            }
                            strD = null;
                        }
                    } else {
                        strD = null;
                    }
                    return new b8(strD2, strD);
                } catch (Exception e14) {
                    e = e14;
                    z10 = z11;
                    g31.c cVar = g31.c.CG;
                    c48.m mVar2 = g31.l.B;
                    if (mVar2 != null && mVar2.H(cVar)) {
                        ss.X(e, "ReattestKeyProvider.ensureKeys failed: ", mVar2, cVar, "Claude");
                    }
                    if (p70.q.H(blVar, this.H)) {
                        W("v2_keys_failed", "New v2 keys could not be made or failed their test signature; used v1 keys", e, H(e));
                    }
                    if (p70.q.H(blVar, new bl(S().B, this.J))) {
                        W("tee_binding_key_failed", "Keys with a TEE device-binding key could not be made or failed their test signature", e, H(e));
                    }
                    if (z10) {
                        try {
                            R().deleteEntry(blVar.B);
                        } catch (Throwable unused2) {
                        }
                    }
                    if (!z8) {
                        return null;
                    }
                    try {
                        R().deleteEntry(blVar.C);
                        return null;
                    } catch (Throwable unused3) {
                        return null;
                    }
                }
            } catch (Exception e97) {
                e = e97;
            }
        } catch (Exception e100) {
            e = e100;
            z8 = false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0047  */
    /* JADX WARN: Code duplicated, block: B:23:0x004a A[Catch: all -> 0x0023, TryCatch #0 {all -> 0x0023, blocks: (B:6:0x0006, B:8:0x000c, B:10:0x001c, B:14:0x0027, B:16:0x002d, B:20:0x0040, B:23:0x004a, B:25:0x005d, B:27:0x0064), top: B:32:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x005d A[Catch: all -> 0x0023, TryCatch #0 {all -> 0x0023, blocks: (B:6:0x0006, B:8:0x000c, B:10:0x001c, B:14:0x0027, B:16:0x002d, B:20:0x0040, B:23:0x004a, B:25:0x005d, B:27:0x0064), top: B:32:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0064 A[Catch: all -> 0x0023, TryCatch #0 {all -> 0x0023, blocks: (B:6:0x0006, B:8:0x000c, B:10:0x001c, B:14:0x0027, B:16:0x002d, B:20:0x0040, B:23:0x004a, B:25:0x005d, B:27:0x0064), top: B:32:0x0006 }] */
    public final synchronized b8 G(boolean z, boolean z8, boolean z10) {
        b8 b8VarF;
        b8 b8VarF2;
        b8 b8VarF3 = null;
        if (z8) {
            try {
                if (X(37) && this.B.getPackageManager().hasSystemFeature("android.hardware.hardware_keystore", 500)) {
                    b8VarF3 = F(this.H, z);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (b8VarF3 == null) {
            b8VarF = null;
            if (z10) {
                bl blVarS = S();
                b8VarF2 = F(new bl(blVarS.B, this.J), z);
                if (b8VarF2 != null) {
                    b8VarF = b8.B38(b8VarF2, 7);
                }
            }
            if (b8VarF == null) {
                b8VarF = F(S(), z);
            }
        } else {
            if (b8VarF3.B39() == null && R().containsAlias(L().B)) {
                b8VarF3 = null;
            }
            if (b8VarF3 != null) {
                b8VarF = b8.B38(b8VarF3, 11);
            } else {
                b8VarF = null;
                if (z10) {
                    bl blVarS2 = S();
                    b8VarF2 = F(new bl(blVarS2.B, this.J), z);
                    if (b8VarF2 != null) {
                        b8VarF = b8.B38(b8VarF2, 7);
                    }
                }
                if (b8VarF == null) {
                    b8VarF = F(S(), z);
                }
            }
        }
        return b8VarF;
    }

    public final Map H(Throwable th) {
        p79.s sVarC;
        String str;
        if (X(33)) {
            Throwable cause = th.getCause();
            android.security.KeyStoreException keyStoreExceptionL = b16.c.B5(cause) ? g56.m.L(cause) : null;
            if (keyStoreExceptionL != null) {
                String message = keyStoreExceptionL.getMessage();
                Integer numC7 = null;
                if (message != null && (sVarC = L.C(message, 0)) != null && (str = (String) ((p52.bp) sVarC.C()).get(1)) != null) {
                    numC7 = p79.b5.C7(str, 10);
                }
                return p52.bk.BK(p52.bk.BC(new p51.k("keystore_error", Integer.valueOf(keyStoreExceptionL.getNumericErrorCode())), new p51.k("keystore_error_is_transient", Boolean.valueOf(keyStoreExceptionL.isTransientFailure()))), p52.v.V(numC7 != null ? new p51.k("keystore_internal_error", Integer.valueOf(numC7.intValue())) : null));
            }
        }
        return p52.bb.CF;
    }

    public final void J(String str, boolean z, byte[] bArr, boolean z8, boolean z10) throws NoSuchAlgorithmException, NoSuchProviderException, InvalidAlgorithmParameterException {
        KeyGenParameterSpec.Builder builder = new KeyGenParameterSpec.Builder(str, 4);
        if (!z10) {
            builder.setAlgorithmParameterSpec(new ECGenParameterSpec("secp256r1"));
            builder.setDigests("SHA-256");
        }
        if (z8 && X(28)) {
            builder.setIsStrongBoxBacked(true);
        }
        if (bArr != null) {
            builder.setAttestationChallenge(bArr);
        }
        if (z) {
            builder.setUserAuthenticationRequired(true);
            if (X(30)) {
                builder.setUserAuthenticationParameters(0, 2);
            } else {
                builder.setUserAuthenticationValidityDurationSeconds(-1);
            }
            builder.setInvalidatedByBiometricEnrollment(true);
        }
        KeyGenParameterSpec keyGenParameterSpecBuild = builder.build();
        keyGenParameterSpecBuild.getClass();
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance(z10 ? "ML-DSA-65" : "EC", "AndroidKeyStore");
        keyPairGenerator.initialize(keyGenParameterSpecBuild);
        keyPairGenerator.generateKeyPair();
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0015  */
    public final void K(boolean z, byte[] bArr, String str) throws Exception {
        boolean z8;
        if (!p70.q.H(str, this.H.B)) {
            z8 = p70.q.H(str, this.H.C);
        }
        if (z8 || p70.q.H(str, this.J)) {
            J(str, z, bArr, false, z8);
            if (!z) {
                B1(str, K);
                return;
            }
            Key key = R().getKey(str, null);
            key.getClass();
            B3((PrivateKey) key);
            return;
        }
        if (!X(28) || !this.B.getPackageManager().hasSystemFeature("android.hardware.strongbox_keystore")) {
            J(str, z, bArr, false, false);
            return;
        }
        try {
            J(str, z, bArr, true, false);
            if (z) {
                return;
            }
            try {
                B1(str, K);
            } catch (Exception e) {
                LinkedHashMap linkedHashMapBJ = p52.bk.BJ(H(e), Z(L().C));
                boolean zV = V(this, e, linkedHashMapBJ, "trusted_device_tee_trial");
                try {
                    R().deleteEntry("trusted_device_tee_trial");
                } catch (Throwable unused) {
                }
                if (zV) {
                    if (V(this, e, linkedHashMapBJ, str)) {
                        W("device_binding_test_sign_failed", "New StrongBox device-binding key failed its test signature; fell back to TEE", e, linkedHashMapBJ);
                    } else {
                        J(str, false, null, true, false);
                    }
                }
            }
        } catch (Exception e14) {
            String str2 = z ? "reattest" : "device-binding";
            g31.j jVar = g31.j.CG;
            c48.m mVar = g31.l.B;
            if (mVar != null && mVar.H(jVar)) {
                mVar.J(jVar, "Claude", j7.b.V("StrongBox keygen failed for the ", str2, " key; falling back to TEE: ", f07.bb.BN(e14)));
            }
            J(str, z, bArr, false, false);
            g59.b1.M(g59.b1.B, e14, ss.N("StrongBox keygen failed for the ", str2, " key; fell back to TEE"), g59.z.CG, null, null, 56);
        }
    }

    public final bl L() {
        ct ctVar = this.C;
        i58.q qVarM = ctVar.M();
        if (qVarM != null && qVarM.B.getBoolean("uses_v2_keys", false)) {
            return this.H;
        }
        i58.q qVarM2 = ctVar.M();
        return (qVarM2 == null || !qVarM2.B.getBoolean("uses_tee_binding_key", false)) ? S() : new bl(S().B, this.J);
    }

    public final boolean M() {
        Long lN;
        return X(29) && (lN = N()) != null && lN.longValue() == 0;
    }

    public final Long N() {
        BiometricManager biometricManagerL;
        if (!X(29) || (biometricManagerL = b61.q.L(this.B.getSystemService(b61.q.T()))) == null) {
            return null;
        }
        return Long.valueOf(X(30) ? biometricManagerL.canAuthenticate(15) : biometricManagerL.canAuthenticate());
    }

    public final s P() {
        i58.q qVarM = this.C.M();
        if (qVarM == null || !qVarM.B.getBoolean("uses_v2_keys", false)) {
            return r.C;
        }
        c1 c1Var = c1.CF;
        return new q();
    }

    public final boolean Q() {
        return R().containsAlias(L().C);
    }

    public final KeyStore R() {
        return (KeyStore) this.F.getValue();
    }

    public final bl S() {
        i58.q qVarM = this.C.M();
        return (qVarM == null || !qVarM.B.getBoolean("uses_legacy_key_aliases", false)) ? this.G : bl.JX;
    }

    public final Signature T() {
        g31.j jVar = g31.j.CG;
        try {
            Key key = R().getKey(L().B, null);
            PrivateKey privateKey = key instanceof PrivateKey ? (PrivateKey) key : null;
            if (privateKey != null) {
                return B3(privateKey);
            }
        } catch (KeyPermanentlyInvalidatedException e) {
            c48.m mVar = g31.l.B;
            if (mVar != null && mVar.H(jVar)) {
                mVar.J(jVar, "Claude", "Reattest key invalidated by biometric enrollment change: ".concat(f07.bb.BN(e)));
            }
        } catch (UnrecoverableKeyException e14) {
            c48.m mVar2 = g31.l.B;
            if (mVar2 != null && mVar2.H(jVar)) {
                mVar2.J(jVar, "Claude", "Reattest key unrecoverable (treating as biometric-invalidated): ".concat(f07.bb.BN(e14)));
            }
        }
        return null;
    }

    public final boolean X(int i) {
        return this.D >= i;
    }

    public final Map Z(String str) {
        Object lVar;
        boolean zX = X(31);
        p52.bb bbVar = p52.bb.CF;
        if (!zX) {
            return bbVar;
        }
        try {
            Key key = R().getKey(str, null);
            lVar = Collections.singletonMap("keystore_security_level", Integer.valueOf(((KeyInfo) KeyFactory.getInstance(key.getAlgorithm(), "AndroidKeyStore").getKeySpec(key, KeyInfo.class)).getSecurityLevel()));
            lVar.getClass();
        } catch (Throwable th) {
            lVar = new p51.l(th);
        }
        Object obj = bbVar;
        if (!(lVar instanceof p51.l)) {
            obj = lVar;
        }
        return (Map) obj;
    }
}
