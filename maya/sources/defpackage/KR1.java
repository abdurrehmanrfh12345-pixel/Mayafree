package defpackage;

/* loaded from: classes2.dex */
public final class KR1 {
    public final Object a;
    public final InterfaceC1063Kf0 b;
    public final InterfaceC1063Kf0 c;
    public final Object d;
    public final Object e;
    public final InterfaceC1063Kf0 f;
    public Object g;
    public int h = -1;
    public final /* synthetic */ MR1 i;

    public KR1(MR1 mr1, Object obj, InterfaceC1063Kf0 interfaceC1063Kf0, InterfaceC1063Kf0 interfaceC1063Kf02, Object obj2, AbstractC8122vd2 abstractC8122vd2, InterfaceC1063Kf0 interfaceC1063Kf03) {
        this.i = mr1;
        this.a = obj;
        this.b = interfaceC1063Kf0;
        this.c = interfaceC1063Kf02;
        this.d = obj2;
        this.e = abstractC8122vd2;
        this.f = interfaceC1063Kf03;
    }

    public final void a() {
        Object obj = this.g;
        if (obj instanceof GR1) {
            ((GR1) obj).h(this.h, this.i.N);
            return;
        }
        BY by = obj instanceof BY ? (BY) obj : null;
        if (by != null) {
            by.a();
        }
    }
}
