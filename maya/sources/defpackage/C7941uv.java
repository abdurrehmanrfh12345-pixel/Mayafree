package defpackage;

/* renamed from: uv, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7941uv extends AbstractC8191vv {
    public final String a;

    public C7941uv(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7941uv) && TX2.b(this.a, ((C7941uv) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("NoNotification(otherApps="), this.a, ")");
    }
}
