package defpackage;

/* renamed from: Xx2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2488Xx2 extends AbstractC2951ay2 {
    public final C1531Os1 a;

    public C2488Xx2(C1531Os1 c1531Os1) {
        this.a = c1531Os1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2488Xx2) && TX2.b(this.a, ((C2488Xx2) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Ready(pending=" + this.a + ")";
    }
}
