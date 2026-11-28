package defpackage;

/* renamed from: Jn0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0991Jn0 implements InterfaceC1199Ln0 {
    public final String a;
    public final boolean b;

    public C0991Jn0(String str, boolean z) {
        this.a = str;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0991Jn0)) {
            return false;
        }
        C0991Jn0 c0991Jn0 = (C0991Jn0) obj;
        return TX2.b(this.a, c0991Jn0.a) && this.b == c0991Jn0.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Ok(key=" + this.a + ", passwordDefault=" + this.b + ")";
    }
}
