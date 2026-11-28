package defpackage;

/* renamed from: ml, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5902ml {
    public final float a;
    public final float b;
    public final float c;
    public final float d;

    public C5902ml(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C5902ml)) {
            return false;
        }
        C5902ml c5902ml = (C5902ml) obj;
        return Float.floatToIntBits(this.a) == Float.floatToIntBits(c5902ml.a) && Float.floatToIntBits(this.b) == Float.floatToIntBits(c5902ml.b) && Float.floatToIntBits(this.c) == Float.floatToIntBits(c5902ml.c) && Float.floatToIntBits(this.d) == Float.floatToIntBits(c5902ml.d);
    }

    public final int hashCode() {
        return ((((((Float.floatToIntBits(this.a) ^ 1000003) * 1000003) ^ Float.floatToIntBits(this.b)) * 1000003) ^ Float.floatToIntBits(this.c)) * 1000003) ^ Float.floatToIntBits(this.d);
    }

    public final String toString() {
        return "ImmutableZoomState{zoomRatio=" + this.a + ", maxZoomRatio=" + this.b + ", minZoomRatio=" + this.c + ", linearZoom=" + this.d + "}";
    }
}
