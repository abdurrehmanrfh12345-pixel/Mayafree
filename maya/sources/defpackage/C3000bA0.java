package defpackage;

/* renamed from: bA0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C3000bA0 extends C1865Ry {
    public final C5004jA0 V;

    public C3000bA0(CS cs, C5004jA0 c5004jA0) {
        super(1, cs);
        this.V = c5004jA0;
    }

    @Override // defpackage.C1865Ry
    public final String D() {
        return "AwaitContinuation";
    }

    @Override // defpackage.C1865Ry
    public final Throwable s(C5004jA0 c5004jA0) {
        Throwable b;
        Object X = this.V.X();
        return (!(X instanceof C3501dA0) || (b = ((C3501dA0) X).b()) == null) ? X instanceof RL ? ((RL) X).a : c5004jA0.W() : b;
    }
}
