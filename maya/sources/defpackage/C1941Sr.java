package defpackage;

/* renamed from: Sr, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1941Sr {
    public final float a = 40.0f;
    public final float b = 180.0f;
    public float c;

    public final float a(float f) {
        float k = BU2.k(f, 0.0f, 1.0f);
        float k2 = BU2.k(40.0f / ((k > this.c ? this.a : this.b) + 40.0f), 0.0f, 1.0f);
        float f2 = this.c;
        float c = AbstractC4244g8.c(k, f2, k2, f2);
        this.c = c;
        return c;
    }
}
