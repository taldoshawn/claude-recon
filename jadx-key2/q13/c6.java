package q13;

import d2.fn;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import kotlinx.serialization.MissingFieldException;
import kotlinx.serialization.SerializationException;

/* JADX INFO: loaded from: classes6.dex */
public abstract class c6 {
    public static final Object B = new Object();

    public static final LinkedHashMap B(int i) {
        return new LinkedHashMap((int) Math.ceil(i / 0.75f));
    }

    public static final LinkedHashSet C(int i) {
        return new LinkedHashSet((int) Math.ceil(i / 0.75f));
    }

    public static final void D(int[] iArr, int[] iArr2, q11.g gVar) {
        ArrayList arrayList = new ArrayList();
        int length = iArr2.length;
        for (int i = 0; i < length; i++) {
            int i24 = iArr2[i] & (~iArr[i]);
            if (i24 != 0) {
                for (int i39 = 0; i39 < 32; i39++) {
                    if ((i24 & 1) != 0) {
                        arrayList.add(gVar.H((i * 32) + i39));
                    }
                    i24 >>>= 1;
                }
            }
        }
        throw new MissingFieldException(arrayList, gVar.DG());
    }

    public static final void F(int i, int i24, q11.g gVar) {
        ArrayList arrayList = new ArrayList();
        int i39 = i24 & (~i);
        for (int i100 = 0; i100 < 32; i100++) {
            if ((i39 & 1) != 0) {
                arrayList.add(gVar.H(i100));
            }
            i39 >>>= 1;
        }
        throw new MissingFieldException(arrayList, gVar.DG());
    }

    public static final void G(String str, p77.c cVar) {
        String string;
        StringBuilder sb = new StringBuilder("in the polymorphic scope of '");
        p70.h hVar = (p70.h) cVar;
        sb.append(hVar.D());
        sb.append('\'');
        String string2 = sb.toString();
        if (str == null) {
            string = z7.d.P("Class discriminator was missing and no default serializers were registered ", '.', string2);
        } else {
            StringBuilder sbP = fn.P("Serializer for subclass '", str, "' is not found ", string2, ".\nCheck if class with serial name '");
            fn.T(sbP, str, "' exists and serializer is registered in a corresponding SerializersModule.\nTo be registered automatically, class '", str, "' has to be '@Serializable', and the base class '");
            sbP.append(hVar.D());
            sbP.append("' has to be sealed and '@Serializable'.");
            string = sbP.toString();
        }
        throw new SerializationException(string);
    }
}
