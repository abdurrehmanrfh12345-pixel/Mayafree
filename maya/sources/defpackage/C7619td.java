package defpackage;

/* renamed from: td, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7619td extends AbstractC7869ud {
    public float a;
    public float b;
    public float c;
    public float d;

    public C7619td(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
    }

    @Override // defpackage.AbstractC7869ud
    public final float a(int i) {
        if (i == 0) {
            return this.a;
        }
        if (i == 1) {
            return this.b;
        }
        if (i == 2) {
            return this.c;
        }
        if (i != 3) {
            return 0.0f;
        }
        return this.d;
    }

    @Override // defpackage.AbstractC7869ud
    public final int b() {
        return 4;
    }

    @Override // defpackage.AbstractC7869ud
    public final AbstractC7869ud c() {
        return new C7619td(0.0f, 0.0f, 0.0f, 0.0f);
    }

    @Override // defpackage.AbstractC7869ud
    public final void d() {
        this.a = 0.0f;
        this.b = 0.0f;
        this.c = 0.0f;
        this.d = 0.0f;
    }

    @Override // defpackage.AbstractC7869ud
    public final void e(float f, int i) {
        if (i == 0) {
            this.a = f;
            return;
        }
        if (i == 1) {
            this.b = f;
        } else if (i == 2) {
            this.c = f;
        } else {
            if (i != 3) {
                return;
            }
            this.d = f;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C7619td) {
            C7619td c7619td = (C7619td) obj;
            if (c7619td.a == this.a && c7619td.b == this.b && c7619td.c == this.c && c7619td.d == this.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + AbstractC3830eU.g(this.c, AbstractC3830eU.g(this.b, Float.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        return "AnimationVector4D: v1 = " + this.a + ", v2 = " + this.b + ", v3 = " + this.c + ", v4 = " + this.d;
    }
}
