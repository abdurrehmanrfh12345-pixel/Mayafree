package defpackage;

/* renamed from: dp1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3665dp1 implements InterfaceC3916ep1 {
    public final J40 a;

    public C3665dp1(J40 j40) {
        this.a = j40;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3665dp1) && TX2.b(this.a, ((C3665dp1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Use(source=" + this.a + ")";
    }
}
