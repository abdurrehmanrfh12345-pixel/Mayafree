package defpackage;

/* renamed from: qd, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6870qd extends AbstractC7869ud {
    public float a;

    public C6870qd(float f) {
        this.a = f;
    }

    @Override // defpackage.AbstractC7869ud
    public final float a(int i) {
        if (i == 0) {
            return this.a;
        }
        return 0.0f;
    }

    @Override // defpackage.AbstractC7869ud
    public final int b() {
        return 1;
    }

    @Override // defpackage.AbstractC7869ud
    public final AbstractC7869ud c() {
        return new C6870qd(0.0f);
    }

    @Override // defpackage.AbstractC7869ud
    public final void d() {
        this.a = 0.0f;
    }

    @Override // defpackage.AbstractC7869ud
    public final void e(float f, int i) {
        if (i == 0) {
            this.a = f;
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C6870qd) && ((C6870qd) obj).a == this.a;
    }

    public final int hashCode() {
        return Float.hashCode(this.a);
    }

    public final String toString() {
        return "AnimationVector1D: value = " + this.a;
    }
}
