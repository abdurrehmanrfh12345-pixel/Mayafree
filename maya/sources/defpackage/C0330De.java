package defpackage;

/* renamed from: De, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0330De {
    public final boolean a;

    public C0330De(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0330De) && this.a == ((C0330De) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return "Open(sameVersionThere=" + this.a + ")";
    }
}
