package defpackage;

/* renamed from: sd, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7369sd extends AbstractC7869ud {
    public float a;
    public float b;
    public float c;

    public C7369sd(float f, float f2, float f3) {
        this.a = f;
        this.b = f2;
        this.c = f3;
    }

    @Override // defpackage.AbstractC7869ud
    public final float a(int i) {
        if (i == 0) {
            return this.a;
        }
        if (i == 1) {
            return this.b;
        }
        if (i != 2) {
            return 0.0f;
        }
        return this.c;
    }

    @Override // defpackage.AbstractC7869ud
    public final int b() {
        return 3;
    }

    @Override // defpackage.AbstractC7869ud
    public final AbstractC7869ud c() {
        return new C7369sd(0.0f, 0.0f, 0.0f);
    }

    @Override // defpackage.AbstractC7869ud
    public final void d() {
        this.a = 0.0f;
        this.b = 0.0f;
        this.c = 0.0f;
    }

    @Override // defpackage.AbstractC7869ud
    public final void e(float f, int i) {
        if (i == 0) {
            this.a = f;
        } else if (i == 1) {
            this.b = f;
        } else {
            if (i != 2) {
                return;
            }
            this.c = f;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C7369sd) {
            C7369sd c7369sd = (C7369sd) obj;
            if (c7369sd.a == this.a && c7369sd.b == this.b && c7369sd.c == this.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + AbstractC3830eU.g(this.b, Float.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return "AnimationVector3D: v1 = " + this.a + ", v2 = " + this.b + ", v3 = " + this.c;
    }
}
