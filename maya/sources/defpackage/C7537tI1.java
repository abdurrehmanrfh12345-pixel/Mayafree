package defpackage;

/* renamed from: tI1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7537tI1 extends AI1 {
    public final String a;

    public C7537tI1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7537tI1) && TX2.b(this.a, ((C7537tI1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("NotConfigured(why="), this.a, ")");
    }
}
