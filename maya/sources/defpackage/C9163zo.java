package defpackage;

/* renamed from: zo, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9163zo {
    public float a;
    public float b;
    public boolean c;

    public final float a(float f) {
        float sqrt = (float) Math.sqrt(this.b);
        if (sqrt < 1.0E-4f) {
            return 0.0f;
        }
        return BU2.k((f - this.a) / sqrt, -3.0f, 3.0f);
    }
}
