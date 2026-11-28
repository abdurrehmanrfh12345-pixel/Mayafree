package defpackage;

/* renamed from: ga2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4359ga2 extends AbstractC4861ia2 {
    public final String a;

    public C4359ga2(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4359ga2) && TX2.b(this.a, ((C4359ga2) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Reasoner(note="), this.a, ")");
    }
}
