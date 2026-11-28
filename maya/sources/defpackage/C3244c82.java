package defpackage;

/* renamed from: c82, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3244c82 {
    public boolean a;
    public long b;
    public long c;
    public float d;
    public long e;
    public float f;
    public float g;

    public final void a(float f) {
        float f2 = this.d;
        this.d = BU2.k(f < f2 ? AbstractC4244g8.c(f, f2, 0.25f, f2) : AbstractC4244g8.c(f, f2, 0.02f, f2), 0.002f, 0.08f);
    }

    public final boolean b(float f, long j, boolean z) {
        float min = Math.min(this.f, f);
        float max = Math.max(this.g, f);
        if (!z) {
            long j2 = this.e;
            if (j2 != 0 && max <= 1.6f * min) {
                this.f = min;
                this.g = max;
                long j3 = j2 + j;
                this.e = j3;
                return j3 >= 3000;
            }
        }
        this.e = j;
        this.f = f;
        this.g = f;
        return false;
    }
}
