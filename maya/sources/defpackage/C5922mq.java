package defpackage;

/* renamed from: mq, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5922mq extends AbstractC7171rq {
    public final String a;

    public C5922mq(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5922mq) && TX2.b(this.a, ((C5922mq) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Equation(text="), this.a, ")");
    }
}
