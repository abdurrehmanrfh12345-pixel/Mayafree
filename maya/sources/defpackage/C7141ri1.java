package defpackage;

/* renamed from: ri1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7141ri1 extends AbstractC7391si1 {
    public final String a;

    public C7141ri1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7141ri1) && TX2.b(this.a, ((C7141ri1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Title(text="), this.a, ")");
    }
}
