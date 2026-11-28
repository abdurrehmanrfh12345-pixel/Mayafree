package defpackage;

/* renamed from: bT1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3077bT1 implements InterfaceC3828eT1 {
    public final float a;
    public final C4079fT1 b;

    public C3077bT1(float f, C4079fT1 c4079fT1) {
        this.a = f;
        this.b = c4079fT1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3077bT1)) {
            return false;
        }
        C3077bT1 c3077bT1 = (C3077bT1) obj;
        return Float.compare(this.a, c3077bT1.a) == 0 && TX2.b(this.b, c3077bT1.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "Hold(progress=" + this.a + ", face=" + this.b + ")";
    }
}
