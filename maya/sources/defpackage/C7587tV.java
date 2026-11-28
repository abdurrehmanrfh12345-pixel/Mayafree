package defpackage;

import android.os.Parcel;

/* renamed from: tV, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7587tV {
    public Parcel a;

    public long a() {
        Parcel parcel = this.a;
        byte readByte = parcel.readByte();
        long j = readByte == 1 ? 4294967296L : readByte == 2 ? 8589934592L : 0L;
        if (!C7654tl2.a(j, 0L)) {
            return UO2.g(parcel.readFloat(), j);
        }
        C7654tl2[] c7654tl2Arr = C7404sl2.b;
        return C7404sl2.c;
    }

    public void b(byte b) {
        this.a.writeByte(b);
    }

    public void c(float f) {
        this.a.writeFloat(f);
    }

    public void d(long j) {
        long b = C7404sl2.b(j);
        byte b2 = 0;
        if (!C7654tl2.a(b, 0L)) {
            if (C7654tl2.a(b, 4294967296L)) {
                b2 = 1;
            } else if (C7654tl2.a(b, 8589934592L)) {
                b2 = 2;
            }
        }
        b(b2);
        if (C7654tl2.a(C7404sl2.b(j), 0L)) {
            return;
        }
        c(C7404sl2.c(j));
    }
}
