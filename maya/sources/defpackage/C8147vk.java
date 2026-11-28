package defpackage;

/* renamed from: vk, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8147vk {
    public final EnumC7647tk a;
    public final String b;

    public C8147vk(EnumC7647tk enumC7647tk, String str) {
        this.a = enumC7647tk;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8147vk)) {
            return false;
        }
        C8147vk c8147vk = (C8147vk) obj;
        return this.a == c8147vk.a && TX2.b(this.b, c8147vk.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Who(by=");
        sb.append(this.a);
        sb.append(", model=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
