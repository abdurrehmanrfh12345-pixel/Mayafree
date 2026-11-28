package defpackage;

/* renamed from: uJ1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7791uJ1 extends FX2 {
    public final String a;

    public C7791uJ1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7791uJ1) && TX2.b(this.a, ((C7791uJ1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Use(chat="), this.a, ")");
    }
}
