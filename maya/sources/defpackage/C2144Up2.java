package defpackage;

import java.nio.ByteBuffer;

/* renamed from: Up2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2144Up2 {
    public static final ThreadLocal d = new ThreadLocal();
    public final int a;
    public final C1476Oe2 b;
    public volatile int c = 0;

    public C2144Up2(C1476Oe2 c1476Oe2, int i) {
        this.b = c1476Oe2;
        this.a = i;
    }

    public final int a(int i) {
        E91 c = c();
        int a = c.a(16);
        if (a == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = (ByteBuffer) c.Q;
        int i2 = a + c.N;
        return byteBuffer.getInt((i * 4) + byteBuffer.getInt(i2) + i2 + 4);
    }

    public final int b() {
        E91 c = c();
        int a = c.a(16);
        if (a == 0) {
            return 0;
        }
        int i = a + c.N;
        return ((ByteBuffer) c.Q).getInt(((ByteBuffer) c.Q).getInt(i) + i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, MK] */
    public final E91 c() {
        ThreadLocal threadLocal = d;
        E91 e91 = (E91) threadLocal.get();
        E91 e912 = e91;
        if (e91 == null) {
            ?? mk = new MK(2);
            threadLocal.set(mk);
            e912 = mk;
        }
        F91 f91 = (F91) this.b.O;
        int a = f91.a(6);
        if (a != 0) {
            int i = a + f91.N;
            int i2 = (this.a * 4) + ((ByteBuffer) f91.Q).getInt(i) + i + 4;
            int i3 = ((ByteBuffer) f91.Q).getInt(i2) + i2;
            ByteBuffer byteBuffer = (ByteBuffer) f91.Q;
            e912.Q = byteBuffer;
            if (byteBuffer != null) {
                e912.N = i3;
                int i4 = i3 - byteBuffer.getInt(i3);
                e912.O = i4;
                e912.P = ((ByteBuffer) e912.Q).getShort(i4);
            } else {
                e912.N = 0;
                e912.O = 0;
                e912.P = 0;
            }
        }
        return e912;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        E91 c = c();
        int a = c.a(4);
        sb.append(Integer.toHexString(a != 0 ? ((ByteBuffer) c.Q).getInt(a + c.N) : 0));
        sb.append(", codepoints:");
        int b = b();
        for (int i = 0; i < b; i++) {
            sb.append(Integer.toHexString(a(i)));
            sb.append(" ");
        }
        return sb.toString();
    }
}
