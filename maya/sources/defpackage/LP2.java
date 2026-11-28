package defpackage;

import java.util.concurrent.Executor;

/* loaded from: classes2.dex */
public final class LP2 extends AbstractC1044Ka1 implements InterfaceC4161fo {
    public static final C4412go T = new Object();
    public final boolean S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Object, in1] */
    public LP2(C7836uU2 c7836uU2, Executor executor, C5221k13 c5221k13) {
        super(c7836uU2, executor);
        C4412go c4412go = T;
        boolean c = AbstractC8542xJ2.c();
        this.S = c;
        C6484p5 c6484p5 = new C6484p5(17, false);
        c6484p5.c = AbstractC8542xJ2.a(c4412go);
        OY2 oy2 = new OY2(c6484p5);
        ?? obj = new Object();
        obj.c = c ? AY2.TYPE_THICK : AY2.TYPE_THIN;
        obj.d = oy2;
        KP2.N.execute(new PB(c5221k13, new C3874ef((C4911in1) obj, 1), CY2.ON_DEVICE_BARCODE_CREATE, c5221k13.c()));
    }

    @Override // defpackage.InterfaceC6412on1
    public final C3605da0[] c() {
        return this.S ? AbstractC6662pn1.a : new C3605da0[]{AbstractC6662pn1.b};
    }

    @Override // defpackage.AbstractC1044Ka1, java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        super.close();
    }
}
