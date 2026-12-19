package h24;

import android.os.Build;
import android.security.keystore.KeyGenParameterSpec;
import android.security.keystore.KeyInfo;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyFactory;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.UnrecoverableKeyException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.spec.ECGenParameterSpec;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class b {
    public final void B(byte[] bArr) throws NoSuchAlgorithmException, NoSuchProviderException, InvalidAlgorithmParameterException {
        KeyGenParameterSpec keyGenParameterSpecBuild = new KeyGenParameterSpec.Builder("sync_2", 4).setAlgorithmParameterSpec(new ECGenParameterSpec("secp256r1")).setDigests("SHA-256").setAttestationChallenge(bArr).build();
        keyGenParameterSpecBuild.getClass();
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("EC", "AndroidKeyStore");
        keyPairGenerator.initialize(keyGenParameterSpecBuild);
        keyPairGenerator.generateKeyPair();
    }

    /* JADX WARN: Code duplicated, block: B:9:0x003e  */
    public final d06.l.b C(byte[] bArr, boolean z) throws NoSuchAlgorithmException, UnrecoverableKeyException, SignatureException, IOException, InvalidKeyException, KeyStoreException, CertificateException {
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        Key key = keyStore.getKey("sync_2", null);
        key.getClass();
        PrivateKey privateKey = (PrivateKey) key;
        Certificate[] certificateChain = keyStore.getCertificateChain("sync_2");
        KeyInfo keyInfo = (KeyInfo) KeyFactory.getInstance(privateKey.getAlgorithm(), "AndroidKeyStore").getKeySpec(privateKey, KeyInfo.class);
        int i = 4;
        if (Build.VERSION.SDK_INT >= 31) {
            int securityLevel = keyInfo.getSecurityLevel();
            if (securityLevel == 0) {
                i = 5;
            } else if (securityLevel != 1) {
                i = 3;
                if (securityLevel != 2) {
                    i = 0;
                }
            }
        } else if (!keyInfo.isInsideSecureHardware()) {
            i = 5;
        }
        p66.b bVar = p66.c.H;
        certificateChain.getClass();
        byte[] encoded = ((Certificate) p52.t.C3(certificateChain)).getPublicKey().getEncoded();
        encoded.getClass();
        String strC = bVar.C(encoded, 0, encoded.length);
        Signature signature = Signature.getInstance("SHA256withECDSA");
        signature.initSign(privateKey);
        signature.update(bArr);
        byte[] bArrSign = signature.sign();
        bArrSign.getClass();
        String strC2 = bVar.C(bArrSign, 0, bArrSign.length);
        if (certificateChain.length <= 1) {
            certificateChain = null;
        }
        ArrayList arrayList = null;
        if (certificateChain != null) {
            arrayList = new ArrayList(certificateChain.length);
            for (Certificate certificate : certificateChain) {
                p66.b bVar2 = p66.c.H;
                byte[] encoded2 = certificate.getEncoded();
                encoded2.getClass();
                arrayList.add(bVar2.C(encoded2, 0, encoded2.length));
            }
        }
        return new d06.l.b(i, strC, strC2, z, arrayList, null, 64);
    }
}
