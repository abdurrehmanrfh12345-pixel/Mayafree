package defpackage;

/* renamed from: vV0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8088vV0 extends AbstractC8588xV0 {
    public final String a;

    public C8088vV0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8088vV0) && TX2.b(this.a, ((C8088vV0) obj).a);
    }

    public final int hashCode() {
        String str = this.a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("NotShown(why="), this.a, ")");
    }
}
