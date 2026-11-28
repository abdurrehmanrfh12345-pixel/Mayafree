package defpackage;

/* renamed from: nI1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6038nI1 extends AI1 {
    public final String a;

    public C6038nI1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6038nI1) && TX2.b(this.a, ((C6038nI1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("BadImage(why="), this.a, ")");
    }
}
