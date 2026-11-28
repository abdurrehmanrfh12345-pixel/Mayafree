package defpackage;

/* renamed from: Uj, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2117Uj extends AbstractC2221Vj {
    public final String a;

    public C2117Uj(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2117Uj) && TX2.b(this.a, ((C2117Uj) obj).a);
    }

    public final int hashCode() {
        String str = this.a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Text(raw="), this.a, ")");
    }
}
