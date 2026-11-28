package defpackage;

/* renamed from: ki2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5393ki2 extends AbstractC5643li2 {
    public final String a;

    public C5393ki2(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5393ki2) && TX2.b(this.a, ((C5393ki2) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Ready(uri="), this.a, ")");
    }
}
