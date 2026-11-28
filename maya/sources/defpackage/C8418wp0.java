package defpackage;

/* renamed from: wp0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C8418wp0 extends AbstractC5385kg2 {
    public final /* synthetic */ C0063Ap0 e;
    public final /* synthetic */ int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8418wp0(String str, C0063Ap0 c0063Ap0, int i, int i2) {
        super(str, true);
        this.e = c0063Ap0;
        this.f = i;
    }

    @Override // defpackage.AbstractC5385kg2
    public final long a() {
        this.e.Y.getClass();
        synchronized (this.e) {
            this.e.n0.remove(Integer.valueOf(this.f));
        }
        return -1L;
    }
}
