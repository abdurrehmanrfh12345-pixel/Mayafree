package defpackage;

/* renamed from: md, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5870md {
    public final C6620pd a;
    public final int b;

    public C5870md(int i, C6620pd c6620pd) {
        this.a = c6620pd;
        this.b = i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AnimationResult(endReason=");
        int i = this.b;
        sb.append(i != 1 ? i != 2 ? "null" : "Finished" : "BoundReached");
        sb.append(", endState=");
        sb.append(this.a);
        sb.append(')');
        return sb.toString();
    }
}
