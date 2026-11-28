package defpackage;

/* renamed from: Ia1, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C0836Ia1 extends Exception {
    public final int N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0836Ia1(String str, int i) {
        super(str);
        AbstractC8082vT2.j(str, "Provided message must not be empty.");
        this.N = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0836Ia1(String str, Exception exc) {
        super(str, exc);
        AbstractC8082vT2.j(str, "Provided message must not be empty.");
        this.N = 13;
    }
}
