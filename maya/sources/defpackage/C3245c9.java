package defpackage;

/* renamed from: c9, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3245c9 {
    public int a;

    public C3245c9(int i) {
        this.a = i;
    }

    public final boolean a() {
        return this.a != Integer.MIN_VALUE;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("{ location = ");
        return AbstractC5894mj.m(sb, this.a, " }");
    }
}
