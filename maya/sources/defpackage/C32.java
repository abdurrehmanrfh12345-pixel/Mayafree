package defpackage;

/* loaded from: classes.dex */
public final class C32 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C42 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C32(C42 c42, CS cs) {
        super(2, cs);
        this.R = c42;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C32) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C32(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        C7728u32 c7728u32;
        LX2.c(obj);
        C42 c42 = this.R;
        synchronized (c42.b) {
            try {
                C1074Ki c = T03.c(c42.a, RU1.c0);
                c42.c = T03.d(c);
                String str = c.a;
                if (str != null) {
                    c7728u32 = XZ2.c(str);
                    if (c7728u32 == null) {
                    }
                }
                c7728u32 = new C7728u32();
            } catch (Throwable th) {
                throw th;
            }
        }
        return c7728u32;
    }
}
