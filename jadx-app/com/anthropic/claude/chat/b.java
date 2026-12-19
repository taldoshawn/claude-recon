package com.anthropic.claude.chat;

import d2.fn;
import d93.l;
import d98.dr;
import f15.fc;
import f78.b3;
import f78.b4;
import g51.f;
import h50.bj;
import j11.m;
import j11.n;
import j11.p;
import o80.k;
import p69.j;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends f implements j {
    public final /* synthetic */ dr CH;
    public final /* synthetic */ String CJ;
    public final /* synthetic */ fc CK;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(dr drVar, String str, fc fcVar) {
        super(2, null);
        this.CH = drVar;
        this.CJ = str;
        this.CK = fcVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        Throwable chatHubDeviceSigner$DeviceBindingKeyWithoutId;
        p51.j.F(obj);
        p pVar = this.CH.C;
        fc fcVar = this.CK;
        n nVarB = ((j11.j) pVar).B(new bj(this.CJ, (String) fcVar.CG, (String) fcVar.CH, new l(fcVar, (byte) 5), (byte) 26));
        if (nVarB == null) {
            k.X();
            return null;
        }
        if (nVarB instanceof m) {
            m mVar = (m) nVarB;
            return new b4(mVar.CF, mVar.CG);
        }
        if (!(nVarB instanceof j11.l)) {
            return new b3(((j11.k) nVarB).B);
        }
        int iX = fn.X(((j11.l) nVarB).JX);
        if (iX != 0) {
            chatHubDeviceSigner$DeviceBindingKeyWithoutId = iX != 1 ? new ChatHubDeviceSigner$NoDeviceBindingKey("no device-binding key or key id on this device to sign with") : new ChatHubDeviceSigner$DeviceBindingIdWithoutKey("the device-binding key id is on file but the Android Keystore no longer holds the key");
        } else {
            chatHubDeviceSigner$DeviceBindingKeyWithoutId = new ChatHubDeviceSigner$DeviceBindingKeyWithoutId("the device-binding key is on this device but its server-assigned id is missing");
        }
        return new b3(chatHubDeviceSigner$DeviceBindingKeyWithoutId);
    }
}
