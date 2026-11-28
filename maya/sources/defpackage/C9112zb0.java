package defpackage;

/* renamed from: zb0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9112zb0 {
    public final float a;
    public final float b;

    public C9112zb0(float f, PW pw) {
        this.a = f;
        float a = pw.a();
        float f2 = AbstractC0007Ab0.a;
        this.b = a * 386.0878f * 160.0f * 0.84f;
    }

    public final C8862yb0 a(float f) {
        double b = b(f);
        double d = AbstractC0007Ab0.a;
        double d2 = d - 1.0d;
        return new C8862yb0(f, (float) (Math.exp((d / d2) * b) * this.a * this.b), (long) (Math.exp(b / d2) * 1000.0d));
    }

    public final double b(float f) {
        float[] fArr = AbstractC2497Ya.a;
        return Math.log((Math.abs(f) * 0.35f) / (this.a * this.b));
    }
}
