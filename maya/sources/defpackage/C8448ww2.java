package defpackage;

/* renamed from: ww2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8448ww2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C3625df0 R;
    public final /* synthetic */ boolean S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8448ww2(C3625df0 c3625df0, boolean z, CS cs) {
        super(2, cs);
        this.R = c3625df0;
        this.S = z;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8448ww2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C8448ww2(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        C3124bf0 c;
        LX2.c(obj);
        C3625df0 c3625df0 = this.R;
        boolean z = this.S;
        c3625df0.getClass();
        synchronized (C3625df0.h) {
            c = c3625df0.c(z);
        }
        return c;
    }
}
