package defpackage;

import java.nio.ByteBuffer;

/* renamed from: Ys, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2569Ys {
    public final int a;
    public final int b;
    public final ByteBuffer c;
    public long d;

    public C2569Ys(ByteBuffer byteBuffer, C1601Pk c1601Pk, int i, int i2) {
        byteBuffer.rewind();
        int limit = byteBuffer.limit() - byteBuffer.position();
        if (limit != c1601Pk.a) {
            StringBuilder h = AbstractC1815Rl1.h("Byte buffer size is not match with packet info: ", limit, " != ");
            h.append(c1601Pk.a);
            throw new IllegalStateException(h.toString());
        }
        this.a = i;
        this.b = i2;
        this.c = byteBuffer;
        this.d = c1601Pk.b;
    }

    public final C1601Pk a(ByteBuffer byteBuffer) {
        int remaining;
        long j = this.d;
        ByteBuffer byteBuffer2 = this.c;
        int position = byteBuffer2.position();
        int position2 = byteBuffer.position();
        if (byteBuffer2.remaining() > byteBuffer.remaining()) {
            remaining = byteBuffer.remaining();
            this.d += AbstractC6087nU2.a(this.b, AbstractC6087nU2.c(this.a, remaining));
            ByteBuffer duplicate = byteBuffer2.duplicate();
            duplicate.position(position).limit(position + remaining);
            byteBuffer.put(duplicate).limit(position2 + remaining).position(position2);
        } else {
            remaining = byteBuffer2.remaining();
            byteBuffer.put(byteBuffer2).limit(position2 + remaining).position(position2);
        }
        byteBuffer2.position(position + remaining);
        return new C1601Pk(remaining, j);
    }
}
