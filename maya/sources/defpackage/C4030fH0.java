package defpackage;

/* renamed from: fH0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4030fH0 extends AbstractC5032jH0 {
    public final String a;

    public C4030fH0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4030fH0) && TX2.b(this.a, ((C4030fH0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("TrialOff(reason="), this.a, ")");
    }
}
