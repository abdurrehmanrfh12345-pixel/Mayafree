package defpackage;

/* renamed from: y72, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8744y72 extends AbstractC7704ty0 {
    public int N;
    public final /* synthetic */ C8494x72 O;

    public C8744y72(C8494x72 c8494x72) {
        this.O = c8494x72;
    }

    @Override // defpackage.AbstractC7704ty0
    public final int a() {
        int i = this.N;
        this.N = i + 1;
        return this.O.e(i);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.N < this.O.g();
    }
}
