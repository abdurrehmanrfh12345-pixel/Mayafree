package defpackage;

/* renamed from: a80, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2741a80 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ EnumC7246s80[] R;
    public final /* synthetic */ EnumC7246s80 S;
    public final /* synthetic */ C7996v80 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2741a80(EnumC7246s80[] enumC7246s80Arr, EnumC7246s80 enumC7246s80, C7996v80 c7996v80, CS cs) {
        super(2, cs);
        this.R = enumC7246s80Arr;
        this.S = enumC7246s80;
        this.T = c7996v80;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C2741a80 c2741a80 = (C2741a80) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c2741a80.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2741a80(this.R, this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        EnumC7246s80[] enumC7246s80Arr = this.R;
        EnumC7246s80 enumC7246s80 = enumC7246s80Arr[0];
        EnumC7246s80 enumC7246s802 = this.S;
        if (enumC7246s80 != null && enumC7246s80 != enumC7246s802) {
            C8246w80.a.c(enumC7246s80.N, this.T.b());
        }
        enumC7246s80Arr[0] = enumC7246s802;
        if (enumC7246s802 != null) {
            C8246w80.a.a(enumC7246s802.N);
        }
        return C0589Fq2.a;
    }
}
