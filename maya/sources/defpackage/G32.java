package defpackage;

/* loaded from: classes.dex */
public final class G32 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C42 R;
    public final /* synthetic */ C7728u32 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G32(C42 c42, C7728u32 c7728u32, CS cs) {
        super(2, cs);
        this.R = c42;
        this.S = c7728u32;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((G32) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new G32(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        boolean z;
        LX2.c(obj);
        C42 c42 = this.R;
        C7728u32 c7728u32 = this.S;
        synchronized (c42.b) {
            try {
                z = false;
                boolean z2 = c7728u32.a == null && TX2.b(c7728u32.b, new B42(0, 0));
                if (!c42.c || !z2) {
                    z = AbstractC4084fU2.j(c42.a, XZ2.d(c7728u32));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return Boolean.valueOf(z);
    }
}
