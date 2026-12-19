package n78;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import com.google.android.gms.fido.common.Transport;
import com.google.android.gms.internal.fido.zzhj;
import com.google.android.gms.internal.fido.zzho;
import java.nio.ByteBuffer;
import java.util.Arrays;
import n89.dh;
import n89.dm;
import n89.f3;
import n89.fj;
import n89.fl;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class g extends h {
    public static final Parcelable.Creator CREATOR = new c1();
    private final f3 CF;
    private final f3 CG;
    private final f3 CH;
    private final String[] CJ;

    public g(byte[] bArr, byte[] bArr2, byte[] bArr3, String[] strArr) {
        byte[] bArr4 = (byte[]) n65.b2.P(bArr);
        f3 f3Var = f3.CG;
        f3 f3VarQ = f3.Q(bArr4, 0, bArr4.length);
        byte[] bArr5 = (byte[]) n65.b2.P(bArr2);
        f3 f3VarQ2 = f3.Q(bArr5, 0, bArr5.length);
        byte[] bArr6 = (byte[]) n65.b2.P(bArr3);
        f3 f3VarQ3 = f3.Q(bArr6, 0, bArr6.length);
        this.CF = (f3) n65.b2.P(f3VarQ);
        this.CG = (f3) n65.b2.P(f3VarQ2);
        this.CH = (f3) n65.b2.P(f3VarQ3);
        this.CJ = (String[]) n65.b2.P(strArr);
    }

    public byte[] B4() {
        return this.CG.T();
    }

    @Deprecated
    public byte[] B5() {
        return this.CF.T();
    }

    public String[] BC() {
        return this.CJ;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0111  */
    /* JADX WARN: Code duplicated, block: B:41:0x0126 A[Catch: JSONException -> 0x001a, zzho -> 0x018f, TRY_LEAVE, TryCatch #2 {zzho -> 0x018f, blocks: (B:33:0x00f5, B:39:0x0114, B:41:0x0126, B:46:0x013a, B:49:0x015c, B:51:0x0172, B:53:0x0178, B:56:0x0192, B:57:0x0197, B:58:0x0198, B:59:0x019d, B:64:0x01a8, B:66:0x01b8, B:68:0x01c6, B:69:0x01d9, B:70:0x01de, B:71:0x01df, B:72:0x01e4, B:77:0x0203, B:78:0x0208), top: B:108:0x00f5, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x019e  */
    /* JADX WARN: Code duplicated, block: B:62:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:77:0x0203 A[Catch: JSONException -> 0x001a, zzho -> 0x018f, TRY_ENTER, TryCatch #2 {zzho -> 0x018f, blocks: (B:33:0x00f5, B:39:0x0114, B:41:0x0126, B:46:0x013a, B:49:0x015c, B:51:0x0172, B:53:0x0178, B:56:0x0192, B:57:0x0197, B:58:0x0198, B:59:0x019d, B:64:0x01a8, B:66:0x01b8, B:68:0x01c6, B:69:0x01d9, B:70:0x01de, B:71:0x01df, B:72:0x01e4, B:77:0x0203, B:78:0x0208), top: B:108:0x00f5, outer: #5 }] */
    public final JSONObject BG() {
        fl flVar;
        byte[] bArrB;
        try {
            JSONObject jSONObject = new JSONObject();
            if (this.CG != null) {
                jSONObject.put("clientDataJSON", n71.d.C(B4()));
            }
            if (this.CH != null) {
                jSONObject.put("attestationObject", n71.d.C(S()));
            }
            JSONArray jSONArray = new JSONArray();
            int i = 0;
            while (true) {
                String[] strArr = this.CJ;
                if (i >= strArr.length) {
                    break;
                }
                if (strArr[i].equals(Transport.HYBRID.toString())) {
                    jSONArray.put(i, "hybrid");
                } else {
                    jSONArray.put(i, this.CJ[i]);
                }
                i++;
            }
            jSONObject.put("transports", jSONArray);
            try {
                try {
                    fl flVar2 = (fl) fl.P(S()).M().R().get(fl.N("authData"));
                    if (flVar2 == null) {
                        throw new IllegalArgumentException("attestation object missing authData");
                    }
                    f3 f3VarR = flVar2.J().R();
                    ByteBuffer byteBufferM = f3VarR.M();
                    try {
                        byteBufferM.position(byteBufferM.position() + 32);
                        if ((byteBufferM.get() & 64) == 0) {
                            throw new IllegalArgumentException("authData does not include credential data");
                        }
                        byteBufferM.position(byteBufferM.position() + 4);
                        byteBufferM.position(byteBufferM.position() + 16);
                        byteBufferM.position(byteBufferM.position() + byteBufferM.getShort());
                        try {
                            fj fjVarM = fl.Q(f3VarR.K(byteBufferM.position(), f3VarR.G()).L()).M();
                            fl flVar3 = (fl) fjVarM.R().get(fl.L(3L));
                            fl flVar4 = (fl) fjVarM.R().get(fl.L(1L));
                            if (flVar3 == null || flVar4 == null) {
                                throw new IllegalArgumentException("COSE key missing required fields");
                            }
                            try {
                                long jR = flVar3.K().R();
                                long jR2 = flVar4.K().R();
                                if (jR2 == 1) {
                                    flVar = (fl) fjVarM.R().get(fl.L(-1L));
                                    if (flVar != null) {
                                        throw new IllegalArgumentException("COSE key missing required fields");
                                    }
                                    long jR3 = flVar.K().R();
                                    if (jR2 != 2 && jR3 == 1) {
                                        fl flVar5 = (fl) fjVarM.R().get(fl.L(-2L));
                                        fl flVar6 = (fl) fjVarM.R().get(fl.L(-3L));
                                        if (flVar5 == null || flVar6 == null) {
                                            throw new IllegalArgumentException("COSE key missing required fields");
                                        }
                                        f3 f3VarR2 = flVar5.J().R();
                                        f3 f3VarR3 = flVar6.J().R();
                                        if (f3VarR2.G() != 32 || f3VarR3.G() != 32) {
                                            throw new IllegalArgumentException("COSE coordinates are the wrong size");
                                        }
                                        bArrB = dm.B(Base64.decode("MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAE", 0), f3VarR2.T(), f3VarR3.T());
                                    } else if (jR2 == 1 || jR3 != 6) {
                                        bArrB = null;
                                    } else {
                                        fl flVar7 = (fl) fjVarM.R().get(fl.L(-2L));
                                        if (flVar7 == null) {
                                            throw new IllegalArgumentException("COSE key missing required fields");
                                        }
                                        f3 f3VarR4 = flVar7.J().R();
                                        if (f3VarR4.G() != 32) {
                                            throw new IllegalArgumentException("COSE coordinates are the wrong size");
                                        }
                                        bArrB = dm.B(Base64.decode("MCowBQYDK2VwAyEA", 0), f3VarR4.T());
                                    }
                                } else if (jR2 == 2) {
                                    jR2 = 2;
                                    flVar = (fl) fjVarM.R().get(fl.L(-1L));
                                    if (flVar != null) {
                                        throw new IllegalArgumentException("COSE key missing required fields");
                                    }
                                    long jR4 = flVar.K().R();
                                    if (jR2 != 2) {
                                        if (jR2 == 1) {
                                            bArrB = null;
                                        } else {
                                            bArrB = null;
                                        }
                                    } else if (jR2 == 1) {
                                        bArrB = null;
                                    } else {
                                        bArrB = null;
                                    }
                                } else {
                                    bArrB = null;
                                }
                                jSONObject.put("authenticatorData", n71.d.C(f3VarR.T()));
                                jSONObject.put("publicKeyAlgorithm", jR);
                                if (bArrB != null) {
                                    jSONObject.put("publicKey", n71.d.C(bArrB));
                                }
                                return jSONObject;
                            } catch (zzho e) {
                                throw new IllegalArgumentException("COSE key ill-formed", e);
                            }
                        } catch (zzhj e14) {
                            e = e14;
                            throw new IllegalArgumentException("failed to parse COSE key", e);
                        } catch (zzho e97) {
                            e = e97;
                            throw new IllegalArgumentException("failed to parse COSE key", e);
                        }
                    } catch (IllegalArgumentException e100) {
                        throw new IllegalArgumentException("ill-formed authenticator data", e100);
                    }
                } catch (zzho e101) {
                    throw new IllegalArgumentException("authData value has wrong type", e101);
                }
            } catch (zzhj e102) {
                e = e102;
                throw new IllegalArgumentException("failed to parse attestation object", e);
            } catch (zzho e103) {
                e = e103;
                throw new IllegalArgumentException("failed to parse attestation object", e);
            }
        } catch (JSONException e104) {
            f62.bs.L("Error encoding AuthenticatorAttestationResponse to JSON object", e104);
            return null;
        }
    }

    public byte[] S() {
        return this.CH.T();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return n65.b0.B(this.CF, gVar.CF) && n65.b0.B(this.CG, gVar.CG) && n65.b0.B(this.CH, gVar.CH);
    }

    public int hashCode() {
        return n65.b0.C(Integer.valueOf(n65.b0.C(this.CF)), Integer.valueOf(n65.b0.C(this.CG)), Integer.valueOf(n65.b0.C(this.CH)));
    }

    public String toString() {
        n89.bd bdVarB = n89.bf.B(this);
        dh dhVarF = dh.F();
        byte[] bArrB5 = B5();
        bdVarB.C("keyHandle", dhVarF.G(bArrB5, 0, bArrB5.length));
        dh dhVarF2 = dh.F();
        byte[] bArrB4 = B4();
        bdVarB.C("clientDataJSON", dhVarF2.G(bArrB4, 0, bArrB4.length));
        dh dhVarF3 = dh.F();
        byte[] bArrS = S();
        bdVarB.C("attestationObject", dhVarF3.G(bArrS, 0, bArrS.length));
        bdVarB.C("transports", Arrays.toString(this.CJ));
        return bdVarB.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iB = n66.c.B(parcel);
        n66.c.J(parcel, 2, B5(), false);
        n66.c.J(parcel, 3, B4(), false);
        n66.c.J(parcel, 4, S(), false);
        n66.c.B1(parcel, 5, BC(), false);
        n66.c.C(parcel, iB);
    }
}
