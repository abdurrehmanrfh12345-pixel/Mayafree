package defpackage;

/* renamed from: He, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0746He {
    public final String a;

    public C0746He(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0746He) && TX2.b(this.a, ((C0746He) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("NotApk(path="), this.a, ")");
    }
}
