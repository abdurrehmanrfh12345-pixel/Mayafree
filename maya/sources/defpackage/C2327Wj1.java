package defpackage;

/* renamed from: Wj1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2327Wj1 implements InterfaceC2639Zj1 {
    public final String a;
    public final InterfaceC8645xj1 b;

    public C2327Wj1(String str, InterfaceC8645xj1 interfaceC8645xj1) {
        this.a = str;
        this.b = interfaceC8645xj1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2327Wj1)) {
            return false;
        }
        C2327Wj1 c2327Wj1 = (C2327Wj1) obj;
        return TX2.b(this.a, c2327Wj1.a) && TX2.b(this.b, c2327Wj1.b);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        InterfaceC8645xj1 interfaceC8645xj1 = this.b;
        return hashCode + (interfaceC8645xj1 == null ? 0 : interfaceC8645xj1.hashCode());
    }

    public final String toString() {
        return "Failed(why=" + this.a + ", fault=" + this.b + ")";
    }
}
