package s3;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import android.util.Base64;
import androidx.credentials.exceptions.CreateCredentialUnknownException;
import androidx.credentials.exceptions.publickeycredential.CreatePublicKeyCredentialDomException;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import b59.b1;
import com.google.android.gms.fido.common.Transport;
import com.google.android.gms.fido.fido2.api.common.Attachment;
import com.google.android.gms.fido.fido2.api.common.AttestationConveyancePreference;
import com.google.android.gms.fido.fido2.api.common.COSEAlgorithmIdentifier;
import com.google.android.gms.fido.fido2.api.common.ResidentKeyRequirement;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.concurrent.Executor;
import n78.k;
import n78.l;
import n78.n;
import n78.p;
import n78.s;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p70.q;
import r4.m;

/* JADX INFO: loaded from: classes2.dex */
public final class g extends r9.c {
    public final Context F;
    public m G;
    public Executor H;
    public CancellationSignal J;
    public final b1 K = new b1(this, new Handler(Looper.getMainLooper()), 2);

    public g(Context context) {
        this.F = context;
    }

    public static r4.h F(n78.m mVar) throws CreateCredentialUnknownException {
        try {
            String strBM = mVar.BM();
            strBM.getClass();
            new Bundle().putString("androidx.credentials.BUNDLE_KEY_REGISTRATION_RESPONSE_JSON", strBM);
            return new r4.h(strBM);
        } catch (Throwable th) {
            throw new CreateCredentialUnknownException("The PublicKeyCredential response json had an unexpected exception when parsing: " + th.getMessage());
        }
    }

    public final com.google.android.gms.fido.fido2.api.common.f D(r4.g gVar) throws JSONException, PackageManager.NameNotFoundException, CreatePublicKeyCredentialDomException {
        ArrayList arrayList;
        long longVersionCode;
        LinkedHashMap linkedHashMap = j.B;
        String str = gVar.G;
        n61.f fVarR = n61.f.R();
        Context context = this.F;
        int i = 0;
        if (fVarR.J(context) == 0) {
            PackageManager packageManager = context.getPackageManager();
            packageManager.getClass();
            if (Build.VERSION.SDK_INT >= 28) {
                PackageInfo packageInfo = packageManager.getPackageInfo("com.google.android.gms", 0);
                packageInfo.getClass();
                longVersionCode = packageInfo.getLongVersionCode();
            } else {
                longVersionCode = packageManager.getPackageInfo("com.google.android.gms", 0).versionCode;
            }
            if (longVersionCode > 241217000) {
                return new com.google.android.gms.fido.fido2.api.common.f(str);
            }
        }
        JSONObject jSONObject = new JSONObject(str);
        com.google.android.gms.fido.fido2.api.common.f.b bVar = new com.google.android.gms.fido.fido2.api.common.f.b();
        bVar.G(h.B(jSONObject));
        JSONObject jSONObject2 = jSONObject.getJSONObject("user");
        String string = jSONObject2.getString("id");
        string.getClass();
        int i24 = 11;
        byte[] bArrDecode = Base64.decode(string, 11);
        bArrDecode.getClass();
        String string2 = jSONObject2.getString("name");
        String string3 = jSONObject2.getString("displayName");
        String strOptString = jSONObject2.optString("icon", "");
        string3.getClass();
        if (string3.length() == 0) {
            throw new JSONException("PublicKeyCredentialCreationOptions UserEntity missing displayName or they are unexpectedly empty");
        }
        if (bArrDecode.length == 0) {
            throw new JSONException("PublicKeyCredentialCreationOptions UserEntity missing user id or they are unexpectedly empty");
        }
        string2.getClass();
        if (string2.length() == 0) {
            throw new JSONException("PublicKeyCredentialCreationOptions UserEntity missing user name or they are unexpectedly empty");
        }
        bVar.M(new p(bArrDecode, string2, strOptString, string3));
        JSONObject jSONObject3 = jSONObject.getJSONObject("rp");
        String string4 = jSONObject3.getString("id");
        String strOptString2 = jSONObject3.optString("name", "");
        String strOptString3 = jSONObject3.optString("icon", "");
        strOptString3.getClass();
        if (strOptString3.length() == 0) {
            strOptString3 = null;
        }
        strOptString2.getClass();
        if (strOptString2.length() == 0) {
            throw new JSONException("PublicKeyCredentialCreationOptions rp name is missing or unexpectedly empty");
        }
        string4.getClass();
        if (string4.length() == 0) {
            throw new JSONException("PublicKeyCredentialCreationOptions rp ID is missing or unexpectedly empty");
        }
        bVar.K(new n(string4, strOptString2, strOptString3));
        JSONArray jSONArray = jSONObject.getJSONArray("pubKeyCredParams");
        ArrayList arrayList2 = new ArrayList();
        int length = jSONArray.length();
        for (int i39 = 0; i39 < length; i39++) {
            JSONObject jSONObject4 = jSONArray.getJSONObject(i39);
            LinkedHashMap linkedHashMap2 = j.B;
            int i100 = (int) jSONObject4.getLong("alg");
            String strOptString4 = jSONObject4.optString("type", "");
            strOptString4.getClass();
            if (strOptString4.length() == 0) {
                throw new JSONException("PublicKeyCredentialCreationOptions PublicKeyCredentialParameter type missing or unexpectedly empty");
            }
            try {
                COSEAlgorithmIdentifier.B(i100);
                arrayList2.add(new com.google.android.gms.fido.fido2.api.common.h(strOptString4, i100));
            } catch (Throwable unused) {
            }
        }
        bVar.J(arrayList2);
        ArrayList arrayList3 = new ArrayList();
        LinkedHashMap linkedHashMap3 = j.B;
        if (jSONObject.has("excludeCredentials")) {
            JSONArray jSONArray2 = jSONObject.getJSONArray("excludeCredentials");
            int length2 = jSONArray2.length();
            int i101 = 0;
            while (i101 < length2) {
                JSONObject jSONObject5 = jSONArray2.getJSONObject(i101);
                LinkedHashMap linkedHashMap4 = j.B;
                String string5 = jSONObject5.getString("id");
                string5.getClass();
                byte[] bArrDecode2 = Base64.decode(string5, i24);
                bArrDecode2.getClass();
                String string6 = jSONObject5.getString("type");
                string6.getClass();
                if (string6.length() == 0) {
                    throw new JSONException("PublicKeyCredentialDescriptor type value is not found or unexpectedly empty");
                }
                if (bArrDecode2.length == 0) {
                    throw new JSONException("PublicKeyCredentialDescriptor id value is not found or unexpectedly empty");
                }
                if (jSONObject5.has("transports")) {
                    arrayList = new ArrayList();
                    JSONArray jSONArray3 = jSONObject5.getJSONArray("transports");
                    int length3 = jSONArray3.length();
                    for (int i102 = i; i102 < length3; i102++) {
                        try {
                            arrayList.add(Transport.B(jSONArray3.getString(i102)));
                        } catch (Transport.UnsupportedTransportException e) {
                            throw new CreatePublicKeyCredentialDomException(new r5.c((byte) 3), e.getMessage());
                        }
                    }
                } else {
                    arrayList = null;
                }
                arrayList3.add(new com.google.android.gms.fido.fido2.api.common.g(string6, bArrDecode2, arrayList));
                i101++;
                i = 0;
                i24 = 11;
            }
        }
        bVar.H(arrayList3);
        LinkedHashMap linkedHashMap5 = j.B;
        String strOptString5 = jSONObject.optString("attestation", "none");
        strOptString5.getClass();
        bVar.C(AttestationConveyancePreference.B(strOptString5.length() != 0 ? strOptString5 : "none"));
        if (jSONObject.has("timeout")) {
            bVar.L(Double.valueOf(jSONObject.getLong("timeout") / 1000.0d));
        }
        if (jSONObject.has("authenticatorSelection")) {
            JSONObject jSONObject6 = jSONObject.getJSONObject("authenticatorSelection");
            com.google.android.gms.fido.fido2.api.common.d.b bVar2 = new com.google.android.gms.fido.fido2.api.common.d.b();
            boolean zOptBoolean = jSONObject6.optBoolean("requireResidentKey", false);
            String strOptString6 = jSONObject6.optString("residentKey", "");
            strOptString6.getClass();
            bVar2.D(Boolean.valueOf(zOptBoolean)).F(strOptString6.length() > 0 ? ResidentKeyRequirement.B(strOptString6) : null);
            String strOptString7 = jSONObject6.optString("authenticatorAttachment", "");
            strOptString7.getClass();
            if (strOptString7.length() > 0) {
                bVar2.C(Attachment.B(strOptString7));
            }
            bVar.F(bVar2.B());
        }
        if (jSONObject.has("extensions")) {
            JSONObject jSONObject7 = jSONObject.getJSONObject("extensions");
            n78.b.C0035b c0035b = new n78.b.C0035b();
            String strOptString8 = jSONObject7.optString("appid", "");
            strOptString8.getClass();
            if (strOptString8.length() > 0) {
                c0035b.C(new k(strOptString8));
            }
            if (jSONObject7.optBoolean("thirdPartyPayment", false)) {
                c0035b.D(new l(true));
            }
            if (jSONObject7.optBoolean("uvm", false)) {
                c0035b.F(new s(true));
            }
            bVar.D(c0035b.B());
        }
        com.google.android.gms.fido.fido2.api.common.f fVarB = bVar.B();
        fVarB.getClass();
        return fVarB;
    }

    public final void G(r4.g gVar, m mVar, Executor executor, CancellationSignal cancellationSignal) {
        this.J = cancellationSignal;
        this.G = mVar;
        this.H = executor;
        try {
            com.google.android.gms.fido.fido2.api.common.f fVarD = D(gVar);
            CredentialProviderPlayServicesImpl.Companion.getClass();
            if (r8.l.B(cancellationSignal)) {
                return;
            }
            n76.b.B(this.F).BP(fVarD).J(new s0.c(new p42.b(cancellationSignal, this, (byte) 4), (byte) 3)).G(new i06.j(this, cancellationSignal, (byte) 23));
        } catch (JSONException e) {
            CredentialProviderPlayServicesImpl.Companion.getClass();
            if (r8.l.B(cancellationSignal)) {
                return;
            }
            Executor executor2 = this.H;
            if (executor2 != null) {
                executor2.execute(new b(this, e, (byte) 1));
            } else {
                q.M("executor");
                throw null;
            }
        } catch (Throwable th) {
            CredentialProviderPlayServicesImpl.Companion.getClass();
            if (r8.l.B(cancellationSignal)) {
                return;
            }
            Executor executor3 = this.H;
            if (executor3 != null) {
                executor3.execute(new c(this, th, (byte) 0));
            } else {
                q.M("executor");
                throw null;
            }
        }
    }
}
