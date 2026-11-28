package defpackage;

/* renamed from: rt, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7183rt extends OX2 {
    public final C8683xt a;
    public final EnumC6934qt b;

    public C7183rt(C8683xt c8683xt, EnumC6934qt enumC6934qt) {
        this.a = c8683xt;
        this.b = enumC6934qt;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7183rt)) {
            return false;
        }
        C7183rt c7183rt = (C7183rt) obj;
        return TX2.b(this.a, c7183rt.a) && this.b == c7183rt.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Applied(profile=" + this.a + ", field=" + this.b + ")";
    }
}
