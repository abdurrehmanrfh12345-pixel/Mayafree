package defpackage;

/* renamed from: b81, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2993b81 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ double O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2993b81(double d) {
        super(1);
        this.O = d;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        return Boolean.valueOf(((C2742a81) obj).b >= this.O - 0.001d);
    }
}
