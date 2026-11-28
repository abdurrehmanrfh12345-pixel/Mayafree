package defpackage;

/* renamed from: Et0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0495Et0 extends AbstractC0703Gt0 {
    public final String a;
    public final EnumC1430Nt0 b;

    public C0495Et0(String str, EnumC1430Nt0 enumC1430Nt0) {
        this.a = str;
        this.b = enumC1430Nt0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0495Et0)) {
            return false;
        }
        C0495Et0 c0495Et0 = (C0495Et0) obj;
        return TX2.b(this.a, c0495Et0.a) && this.b == c0495Et0.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Error(reason=" + this.a + ", trouble=" + this.b + ")";
    }
}
