package defpackage;

/* renamed from: q52, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6737q52 extends V92 {
    public AbstractC5463l0 c;
    public int d;
    public int e;

    public C6737q52(AbstractC5463l0 abstractC5463l0) {
        this.c = abstractC5463l0;
    }

    @Override // defpackage.V92
    public final void a(V92 v92) {
        synchronized (AbstractC5567lP2.a) {
            this.c = ((C6737q52) v92).c;
            this.d = ((C6737q52) v92).d;
            this.e = ((C6737q52) v92).e;
        }
    }

    @Override // defpackage.V92
    public final V92 b() {
        return new C6737q52(this.c);
    }
}
