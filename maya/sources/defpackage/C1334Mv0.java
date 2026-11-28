package defpackage;

/* renamed from: Mv0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1334Mv0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C1438Nv0 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1334Mv0(C1438Nv0 c1438Nv0, CS cs) {
        super(2, cs);
        this.R = c1438Nv0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1334Mv0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C1334Mv0(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        return C1438Nv0.e(this.R);
    }
}
