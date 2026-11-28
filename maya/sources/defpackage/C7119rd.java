package defpackage;

/* renamed from: rd, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7119rd extends AbstractC7869ud {
    public float a;
    public float b;

    public C7119rd(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    @Override // defpackage.AbstractC7869ud
    public final float a(int i) {
        if (i == 0) {
            return this.a;
        }
        if (i != 1) {
            return 0.0f;
        }
        return this.b;
    }

    @Override // defpackage.AbstractC7869ud
    public final int b() {
        return 2;
    }

    @Override // defpackage.AbstractC7869ud
    public final AbstractC7869ud c() {
        return new C7119rd(0.0f, 0.0f);
    }

    @Override // defpackage.AbstractC7869ud
    public final void d() {
        this.a = 0.0f;
        this.b = 0.0f;
    }

    @Override // defpackage.AbstractC7869ud
    public final void e(float f, int i) {
        if (i == 0) {
            this.a = f;
        } else {
            if (i != 1) {
                return;
            }
            this.b = f;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C7119rd) {
            C7119rd c7119rd = (C7119rd) obj;
            if (c7119rd.a == this.a && c7119rd.b == this.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "AnimationVector2D: v1 = " + this.a + ", v2 = " + this.b;
    }
}
