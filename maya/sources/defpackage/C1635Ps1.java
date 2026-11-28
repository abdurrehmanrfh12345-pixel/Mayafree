package defpackage;

/* renamed from: Ps1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1635Ps1 implements InterfaceC4830iT {
    public final float a;

    public C1635Ps1(float f) {
        this.a = f;
        if (f < 0.0f || f > 100.0f) {
            throw new IllegalArgumentException("The percent should be in the range of [0, 100]");
        }
    }

    @Override // defpackage.InterfaceC4830iT
    public final float a(long j, PW pw) {
        return (this.a / 100.0f) * C5716m02.c(j);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1635Ps1) && Float.compare(this.a, ((C1635Ps1) obj).a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.a);
    }

    public final String toString() {
        return "CornerSize(size = " + this.a + "%)";
    }
}
