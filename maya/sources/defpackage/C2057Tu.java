package defpackage;

/* renamed from: Tu, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2057Tu {
    public final EnumC6938qu a;
    public final EnumC0710Gv b;

    public C2057Tu(EnumC6938qu enumC6938qu, EnumC0710Gv enumC0710Gv) {
        this.a = enumC6938qu;
        this.b = enumC0710Gv;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2057Tu)) {
            return false;
        }
        C2057Tu c2057Tu = (C2057Tu) obj;
        return this.a == c2057Tu.a && this.b == c2057Tu.b;
    }

    public final int hashCode() {
        EnumC6938qu enumC6938qu = this.a;
        return this.b.hashCode() + ((enumC6938qu == null ? 0 : enumC6938qu.hashCode()) * 31);
    }

    public final String toString() {
        return "Said(decision=" + this.a + ", speaker=" + this.b + ")";
    }
}
