package defpackage;

/* renamed from: pB2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6511pB2 extends AbstractC7510tB2 {
    public final String a;

    public C6511pB2(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6511pB2) && TX2.b(this.a, ((C6511pB2) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("NotHtml(contentType="), this.a, ")");
    }
}
