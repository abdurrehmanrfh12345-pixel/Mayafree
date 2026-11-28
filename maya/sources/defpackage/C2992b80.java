package defpackage;

/* renamed from: b80, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2992b80 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ EnumC7246s80 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2992b80(EnumC7246s80 enumC7246s80, CS cs) {
        super(2, cs);
        this.R = enumC7246s80;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C2992b80 c2992b80 = (C2992b80) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c2992b80.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2992b80(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        EnumC7246s80 enumC7246s80 = this.R;
        if (enumC7246s80 != null) {
            C8246w80.a.a(enumC7246s80.N);
        }
        return C0589Fq2.a;
    }
}
