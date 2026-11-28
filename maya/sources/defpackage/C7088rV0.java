package defpackage;

/* renamed from: rV0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7088rV0 extends AbstractC7338sV0 {
    public final String a;

    public C7088rV0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7088rV0) && TX2.b(this.a, ((C7088rV0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("FillYourself(field="), this.a, ")");
    }
}
