package defpackage;

/* renamed from: zJ0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9040zJ0 extends CJ0 {
    public final C9083zU a = C9083zU.b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C9040zJ0.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((C9040zJ0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode() + (C9040zJ0.class.getName().hashCode() * 31);
    }

    public final String toString() {
        return "Failure {mOutputData=" + this.a + '}';
    }
}
