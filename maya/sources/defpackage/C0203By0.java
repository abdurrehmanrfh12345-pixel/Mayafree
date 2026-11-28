package defpackage;

/* renamed from: By0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0203By0 {
    public int a;

    public C0203By0(int i) {
        this.a = i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("IntRef(element = ");
        sb.append(this.a);
        sb.append(")@");
        int hashCode = hashCode();
        AbstractC5857mZ2.a(16);
        sb.append(Integer.toString(hashCode, 16));
        return sb.toString();
    }
}
