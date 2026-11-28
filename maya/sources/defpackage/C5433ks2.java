package defpackage;

/* renamed from: ks2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5433ks2 {
    public final String a;

    public C5433ks2(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C5433ks2) {
            return TX2.b(this.a, ((C5433ks2) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AT0.j(new StringBuilder("UrlAnnotation(url="), this.a, ')');
    }
}
