package defpackage;

/* renamed from: od0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6371od0 implements InterfaceC7120rd0 {
    public final C8120vd0 a;

    public C6371od0(C8120vd0 c8120vd0) {
        this.a = c8120vd0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6371od0) && TX2.b(this.a, ((C6371od0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Busy(running=" + this.a + ")";
    }
}
