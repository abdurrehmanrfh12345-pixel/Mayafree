package defpackage;

import java.util.UUID;

/* renamed from: va1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8109va1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C9109za1 R;
    public final /* synthetic */ String S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8109va1(C9109za1 c9109za1, String str, CS cs) {
        super(2, cs);
        this.R = c9109za1;
        this.S = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8109va1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C8109va1(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        C5360ka1 c5360ka1;
        LX2.c(obj);
        C0628Ga1 c0628Ga1 = this.R.d;
        String str = this.S;
        synchronized (c0628Ga1) {
            c0628Ga1.c();
            String uuid = UUID.randomUUID().toString();
            String g = C0628Ga1.g(str);
            H30 h30 = H30.N;
            c5360ka1 = new C5360ka1(uuid, str, g, h30, "running", h30, "", System.currentTimeMillis(), null);
            M92 m92 = c0628Ga1.d;
            m92.getClass();
            m92.j(null, c5360ka1);
            c0628Ga1.h();
        }
        return c5360ka1;
    }
}
