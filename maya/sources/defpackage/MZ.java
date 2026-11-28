package defpackage;

/* loaded from: classes.dex */
public final class MZ implements InterfaceC4830iT {
    public final float a;

    public MZ(float f) {
        this.a = f;
    }

    @Override // defpackage.InterfaceC4830iT
    public final float a(long j, PW pw) {
        return pw.B(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MZ) && LZ.a(this.a, ((MZ) obj).a);
    }

    public final int hashCode() {
        return Float.hashCode(this.a);
    }

    public final String toString() {
        return "CornerSize(size = " + this.a + ".dp)";
    }
}
