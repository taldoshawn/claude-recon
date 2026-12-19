package f93;

import android.os.CancellationSignal;
import android.security.keystore.KeyGenParameterSpec;
import androidx.health.platform.client.proto.j;
import b05.b6;
import d98.mm;
import e92.bj;
import e99.t;
import g00.b5;
import g00.bs;
import g00.c3;
import g00.z;
import g02.c6;
import g39.b4;
import g56.b9;
import g8.bx;
import g90.fd;
import g92.bb;
import g92.bd;
import g94.v;
import h03.cz;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyStore;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Date;
import java.util.concurrent.CountDownLatch;
import javax.crypto.KeyGenerator;
import javax.crypto.Mac;
import javax.crypto.SecretKey;
import p51.b2;
import p52.b3;
import p70.n;
import p92.k;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class d extends n implements p69.b {
    public final /* synthetic */ byte CF;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Object obj, byte b) {
        super(0, obj, null, "", "acd5e2d2e0e1", 0);
        this.CF = b;
        switch (b) {
            case 1:
                super(0, obj, null, "", "b49d2a802f82", 0);
                break;
            case j.MAX_FIELD_NUMBER /* 17 */:
                super(0, obj, null, "", "c5de65c5c1c0", 0);
                break;
            case 21:
                super(0, obj, null, "", "4e02503cfc6a", 0);
                break;
            case 25:
                super(0, obj, null, "", "c3549469ff2f", 0);
                break;
            case 27:
                super(0, obj, null, "", "8dece1e8f81c", 0);
                break;
            case 28:
                super(0, obj, null, "", "5cc5fe259194", 0);
                break;
            default:
                break;
        }
    }

    @Override // p69.b
    public final Object invoke() throws NoSuchAlgorithmException, InvalidKeyException {
        Object objInvoke;
        switch (this.CF) {
            case 0:
                ((mm) this.receiver).B34();
                return b2.B;
            case 1:
                ((bj) this.receiver).B();
                return b2.B;
            case 2:
                com.anthropic.claude.conversation.sse.g gVar = (com.anthropic.claude.conversation.sse.g) this.receiver;
                gVar.D = ((Number) gVar.C.invoke()).longValue();
                return b2.B;
            case 3:
                z zVar = (z) this.receiver;
                zVar.BF();
                b6 b6Var = zVar.C.C;
                ArrayList arrayList = (ArrayList) zVar.F.F;
                ArrayList arrayList2 = new ArrayList(b3.B5(arrayList, 10));
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    arrayList2.add(((c3) obj).C);
                }
                ((t) b6Var.CG).H.H = arrayList2;
                return b2.B;
            case 4:
                bs bsVar = ((z) this.receiver).C;
                return Float.valueOf(bsVar.N() ? Math.max(1, bsVar.BT()) : 0.0f);
            case 5:
                return Boolean.valueOf(((b5) this.receiver).BC());
            case 6:
                return Boolean.valueOf(((b5) this.receiver).BC());
            case 7:
                return Boolean.valueOf(((b5) this.receiver).BC());
            case 8:
                return Float.valueOf(((z) this.receiver).B7());
            case 9:
                ((bs) this.receiver).CG();
                return b2.B;
            case 10:
                return Float.valueOf(((z) this.receiver).B7());
            case 11:
                ((bs) this.receiver).CG();
                return b2.B;
            case 12:
                k kVar = ((c6) this.receiver).N;
                b2 b2Var = b2.B;
                kVar.G(b2Var);
                return b2Var;
            case 13:
                ((CountDownLatch) this.receiver).countDown();
                return b2.B;
            case 14:
                ((CancellationSignal) this.receiver).cancel();
                return b2.B;
            case j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                ((CancellationSignal) this.receiver).cancel();
                return b2.B;
            case j.MIN_FIELD_NUMBER /* 16 */:
                ((CancellationSignal) this.receiver).cancel();
                return b2.B;
            case j.MAX_FIELD_NUMBER /* 17 */:
                return Boolean.valueOf(((g33.n) this.receiver).D());
            case j.AVG_FIELD_NUMBER /* 18 */:
                ((b4) this.receiver).getClass();
                try {
                    KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
                    keyStore.load(null);
                    Date creationDate = keyStore.getCreationDate("notification_organization_stamps");
                    if (creationDate != null) {
                        return Long.valueOf(creationDate.getTime());
                    }
                    return null;
                } catch (Exception unused) {
                    return null;
                }
            case j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                ((b4) this.receiver).getClass();
                Mac mac = Mac.getInstance("HmacSHA256");
                SecretKey secretKeyGenerateKey = b4.G;
                if (secretKeyGenerateKey == null) {
                    synchronized (b4.B) {
                        try {
                            secretKeyGenerateKey = b4.G;
                            if (secretKeyGenerateKey == null) {
                                KeyStore keyStore2 = KeyStore.getInstance("AndroidKeyStore");
                                keyStore2.load(null);
                                Key key = keyStore2.getKey("notification_organization_stamps", null);
                                secretKeyGenerateKey = key instanceof SecretKey ? (SecretKey) key : null;
                                if (secretKeyGenerateKey == null) {
                                    KeyGenerator keyGenerator = KeyGenerator.getInstance("HmacSHA256", "AndroidKeyStore");
                                    keyGenerator.init(new KeyGenParameterSpec.Builder("notification_organization_stamps", 4).build());
                                    secretKeyGenerateKey = keyGenerator.generateKey();
                                }
                                b4.G = secretKeyGenerateKey;
                                secretKeyGenerateKey.getClass();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                }
                mac.init(secretKeyGenerateKey);
                return mac;
            case j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                ((CountDownLatch) this.receiver).countDown();
                return b2.B;
            case 21:
                g78.b4 b4Var = (g78.b4) this.receiver;
                return p79.b5.BS(b4Var.C, 0, b4Var.C(), 4);
            case j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                bx bxVar = (bx) this.receiver;
                bxVar.C();
                bxVar.W();
                return b2.B;
            case j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                ((bx) this.receiver).Z();
                return b2.B;
            case 24:
                return ((b9) this.receiver).BJ();
            case 25:
                ((fd) this.receiver).F(null);
                return b2.B;
            case 26:
                bd bdVar = ((bb) this.receiver).B;
                boolean zBooleanValue = false;
                if (bdVar != null) {
                    if (!bdVar.K2) {
                        bdVar = null;
                    }
                    if (bdVar != null) {
                        zBooleanValue = ((Boolean) m3.d.F(bdVar, g92.b2.C)).booleanValue();
                    }
                }
                return Boolean.valueOf(zBooleanValue);
            case 27:
                v vVar = (v) this.receiver;
                if (vVar.C() || ((Boolean) vVar.D.invoke()).booleanValue() || (objInvoke = vVar.C.invoke()) == null) {
                    return null;
                }
                return new g90.n(vVar, objInvoke, (byte) 14);
            case 28:
                v vVar2 = (v) this.receiver;
                if (!vVar2.C() && vVar2.C.invoke() != null) {
                    vVar2.B();
                }
                return b2.B;
            default:
                ((cz) this.receiver).F(true);
                return b2.B;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(Object obj, boolean z, byte b) {
        super(0, obj, null, "", "e982e1059392", 0);
        this.CF = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(int i, Object obj, Class cls, String str, String str2, int i24, byte b) {
        super(i, obj, cls, str, str2, i24);
        this.CF = b;
    }
}
