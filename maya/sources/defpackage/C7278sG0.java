package defpackage;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/* renamed from: sG0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7278sG0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ BG0 R;
    public final /* synthetic */ C8683xt S;
    public final /* synthetic */ SimpleDateFormat T;
    public final /* synthetic */ long U;
    public final /* synthetic */ List V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7278sG0(BG0 bg0, C8683xt c8683xt, SimpleDateFormat simpleDateFormat, long j, ArrayList arrayList, CS cs) {
        super(2, cs);
        this.R = bg0;
        this.S = c8683xt;
        this.T = simpleDateFormat;
        this.U = j;
        this.V = arrayList;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C7278sG0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C7278sG0(this.R, this.S, this.T, this.U, (ArrayList) this.V, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C2848aZ c2848aZ = new C2848aZ(this.R.b);
        String k = AbstractC3830eU.k("Leads - ", AbstractC1564Pa2.p0(40, this.S.b), " ", this.T.format(new Date(this.U)));
        EO2.k(c2848aZ.b(k, "xlsx"), "Leads", this.V);
        return k;
    }
}
