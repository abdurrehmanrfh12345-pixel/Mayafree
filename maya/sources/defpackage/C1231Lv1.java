package defpackage;

/* renamed from: Lv1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1231Lv1 extends AbstractC6329oS2 {
    public final String a;

    public C1231Lv1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1231Lv1) && TX2.b(this.a, ((C1231Lv1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Token(value="), this.a, ")");
    }
}
