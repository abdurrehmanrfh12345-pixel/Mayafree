package defpackage;

/* renamed from: Rt, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1845Rt {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;

    public C1845Rt(float f, float f2, float f3, float f4, float f5) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C1845Rt)) {
            return false;
        }
        C1845Rt c1845Rt = (C1845Rt) obj;
        return LZ.a(this.a, c1845Rt.a) && LZ.a(this.b, c1845Rt.b) && LZ.a(this.c, c1845Rt.c) && LZ.a(this.d, c1845Rt.d) && LZ.a(this.e, c1845Rt.e);
    }

    public final int hashCode() {
        return Float.hashCode(this.e) + AbstractC3830eU.g(this.d, AbstractC3830eU.g(this.c, AbstractC3830eU.g(this.b, Float.hashCode(this.a) * 31, 31), 31), 31);
    }
}
