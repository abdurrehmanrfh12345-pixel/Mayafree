package defpackage;

import java.util.List;

/* renamed from: Vz, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2285Vz extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C6758qB R;
    public final /* synthetic */ C0310Cz S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2285Vz(C6758qB c6758qB, C0310Cz c0310Cz, CS cs) {
        super(2, cs);
        this.R = c6758qB;
        this.S = c0310Cz;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2285Vz) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2285Vz(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        List list = C3504dB.a;
        return C3504dB.a(this.R, 1 - C2748aA.k.b, this.S.a, true);
    }
}
