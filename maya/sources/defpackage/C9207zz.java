package defpackage;

/* renamed from: zz, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9207zz {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;

    public C9207zz(float f, float f2, float f3, float f4, float f5, float f6) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = f6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C9207zz)) {
            return false;
        }
        C9207zz c9207zz = (C9207zz) obj;
        return LZ.a(this.a, c9207zz.a) && LZ.a(this.b, c9207zz.b) && LZ.a(this.c, c9207zz.c) && LZ.a(this.d, c9207zz.d) && LZ.a(this.e, c9207zz.e);
    }

    public final int hashCode() {
        return Float.hashCode(this.e) + AbstractC3830eU.g(this.d, AbstractC3830eU.g(this.c, AbstractC3830eU.g(this.b, Float.hashCode(this.a) * 31, 31), 31), 31);
    }
}
