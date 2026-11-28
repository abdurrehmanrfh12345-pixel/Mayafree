package defpackage;

/* renamed from: ki1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5392ki1 extends AbstractC5892mi1 {
    public final String a;

    public C5392ki1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5392ki1) && TX2.b(this.a, ((C5392ki1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Fetch(id="), this.a, ")");
    }
}
