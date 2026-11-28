package defpackage;

import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.util.ArrayList;

/* renamed from: Kp2, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC1105Kp2 {
    public final Object fromJson(Reader reader) {
        return read(new DA0(reader));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [DA0, GA0] */
    public final Object fromJsonTree(AbstractC8504xA0 abstractC8504xA0) {
        try {
            ?? da0 = new DA0(GA0.g0);
            da0.c0 = new Object[32];
            da0.d0 = 0;
            da0.e0 = new String[32];
            da0.f0 = new int[32];
            da0.A0(abstractC8504xA0);
            return read(da0);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public final AbstractC1105Kp2 nullSafe() {
        return new C1001Jp2(this);
    }

    public abstract Object read(DA0 da0);

    public final void toJson(Writer writer, Object obj) {
        write(new KA0(writer), obj);
    }

    public final AbstractC8504xA0 toJsonTree(Object obj) {
        try {
            IA0 ia0 = new IA0();
            write(ia0, obj);
            ArrayList arrayList = ia0.V;
            if (arrayList.isEmpty()) {
                return ia0.X;
            }
            throw new IllegalStateException("Expected one JSON element but was " + arrayList);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public abstract void write(KA0 ka0, Object obj);

    public final Object fromJson(String str) {
        return fromJson(new StringReader(str));
    }

    public final String toJson(Object obj) {
        StringWriter stringWriter = new StringWriter();
        try {
            toJson(stringWriter, obj);
            return stringWriter.toString();
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }
}
