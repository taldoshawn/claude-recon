package f92;

import android.content.Context;
import android.net.Uri;
import d54.ss;
import j78.l5;
import java.io.File;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.ArrayList;
import javax.crypto.AEADBadTagException;

/* JADX INFO: loaded from: classes6.dex */
public abstract class q implements l70.x {
    public Object CF;
    public final Object CG;

    public q(String str, int i) {
        this.CF = str;
        this.CG = new ArrayList();
        int iCW = 0;
        if (str.hashCode() != i) {
            p99.d.L(ss.N("The files of ", p70.b8.B(getClass()).D(), " come from different runs. Run python3 -m tools.codegen.protobuf.run_proto_codegen"));
            throw null;
        }
        while (iCW < ((String) this.CF).length()) {
            ArrayList arrayList = (ArrayList) this.CG;
            arrayList.add(new g50.g(this, arrayList.size(), iCW));
            iCW = p79.x.CW((String) this.CF, ';', iCW, 4) + 1;
        }
    }

    public static byte[] M(byte[] bArr, ByteBuffer byteBuffer) {
        int length = bArr.length % 16 == 0 ? bArr.length : (bArr.length + 16) - (bArr.length % 16);
        int iRemaining = byteBuffer.remaining();
        int i = iRemaining % 16;
        int i24 = iRemaining;
        if (i != 0) {
            i24 = (iRemaining + 16) - i;
        }
        int i39 = i24 + length;
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(i39 + 16).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.put(bArr);
        byteBufferOrder.position(length);
        byteBufferOrder.put(byteBuffer);
        byteBufferOrder.position(i39);
        byteBufferOrder.putLong(bArr.length);
        byteBufferOrder.putLong(iRemaining);
        return byteBufferOrder.array();
    }

    public void B() {
    }

    public void C() {
    }

    public void D() {
    }

    public byte[] F(ByteBuffer byteBuffer, byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (byteBuffer.remaining() < 16) {
            io.sentry.gc.B0("ciphertext too short");
            return null;
        }
        int iPosition = byteBuffer.position();
        byte[] bArr3 = new byte[16];
        byteBuffer.position(byteBuffer.limit() - 16);
        byteBuffer.get(bArr3);
        byteBuffer.position(iPosition);
        byteBuffer.limit(byteBuffer.limit() - 16);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        try {
            byte[] bArr4 = new byte[32];
            ((l5) this.CG).B(bArr, 0).get(bArr4);
            if (!MessageDigest.isEqual(l54.j.G(bArr4, M(bArr2, byteBuffer)), bArr3)) {
                throw new GeneralSecurityException("invalid MAC");
            }
            byteBuffer.position(iPosition);
            l5 l5Var = (l5) this.CF;
            l5Var.getClass();
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBuffer.remaining());
            l5Var.F(bArr, byteBufferAllocate, byteBuffer);
            return byteBufferAllocate.array();
        } catch (GeneralSecurityException e) {
            throw new AEADBadTagException(e.toString());
        }
    }

    public void G(ByteBuffer byteBuffer, byte[] bArr, byte[] bArr2, byte[] bArr3) throws GeneralSecurityException {
        if (byteBuffer.remaining() < bArr2.length + 16) {
            p99.d.B3("Given ByteBuffer output is too small");
            return;
        }
        int iPosition = byteBuffer.position();
        l5 l5Var = (l5) this.CF;
        l5Var.getClass();
        if (byteBuffer.remaining() < bArr2.length) {
            p99.d.B3("Given ByteBuffer output is too small");
            return;
        }
        l5Var.F(bArr, byteBuffer, ByteBuffer.wrap(bArr2));
        byteBuffer.position(iPosition);
        byteBuffer.limit(byteBuffer.limit() - 16);
        if (bArr3 == null) {
            bArr3 = new byte[0];
        }
        byte[] bArr4 = new byte[32];
        ((l5) this.CG).B(bArr, 0).get(bArr4);
        byte[] bArrG = l54.j.G(bArr4, M(bArr3, byteBuffer));
        byteBuffer.limit(byteBuffer.limit() + 16);
        byteBuffer.put(bArrG);
    }

    public abstract int[] H(int i);

    public int[] J(int i, int i24) {
        if (i < 0 || i24 < 0 || i == i24) {
            return null;
        }
        int[] iArr = (int[]) this.CG;
        iArr[0] = i;
        iArr[1] = i24;
        return iArr;
    }

    public String K() {
        String str = (String) this.CF;
        if (str != null) {
            return str;
        }
        p70.q.M("text");
        throw null;
    }

    public void L(String str) {
        this.CF = str;
    }

    public Object N(int i, g50.p pVar) {
        String strF0 = pVar.F0();
        Object objBT = pVar.BT();
        objBT.getClass();
        return new g50.b(strF0, (q41.p) objBT);
    }

    public abstract l5 P(byte[] bArr, int i);

    public void Q() {
    }

    public abstract int[] R(int i);

    public g50.g S(int i) {
        ArrayList arrayList = (ArrayList) this.CG;
        if (i >= arrayList.size()) {
            p99.d.Q("No such type");
            return null;
        }
        Object obj = arrayList.get(i);
        obj.getClass();
        return (g50.g) obj;
    }

    @Override // l70.x
    public l70.w X(l70.b3 b3Var) {
        Context context = (Context) this.CF;
        Class cls = (Class) this.CG;
        return new l71.f(context, b3Var.C(File.class, cls), b3Var.C(Uri.class, cls), cls);
    }

    public q(byte[] bArr) throws GeneralSecurityException {
        if (n31.c.C(1)) {
            this.CF = P(bArr, 1);
            this.CG = P(bArr, 0);
        } else {
            io.sentry.gc.B0("Can not use ChaCha20Poly1305 in FIPS-mode.");
            throw null;
        }
    }

    public q(cj cjVar) {
        this.CF = cjVar;
        this.CG = cjVar.J();
    }

    public q() {
        this.CG = new int[2];
    }

    public /* synthetic */ q(Object obj, Object obj2) {
        this.CF = obj;
        this.CG = obj2;
    }
}
