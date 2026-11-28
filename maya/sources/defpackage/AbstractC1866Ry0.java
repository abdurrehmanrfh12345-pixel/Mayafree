package defpackage;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* renamed from: Ry0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1866Ry0 {
    public static final Charset a;
    public static final byte[] b;

    static {
        Charset.forName("US-ASCII");
        a = Charset.forName("UTF-8");
        Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        b = bArr;
        ByteBuffer.wrap(bArr);
        try {
            new KK(bArr, 0, 0, false).i(0);
        } catch (C8958yz0 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static void a(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static int b(long j) {
        return (int) (j ^ (j >>> 32));
    }
}
