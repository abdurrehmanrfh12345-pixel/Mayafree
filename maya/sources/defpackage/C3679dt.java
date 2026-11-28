package defpackage;

/* renamed from: dt, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C3679dt extends DS {
    public /* synthetic */ Object Q;
    public final /* synthetic */ C4181ft R;
    public int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3679dt(C4181ft c4181ft, CS cs) {
        super(cs);
        this.R = c4181ft;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        this.Q = obj;
        this.S |= Integer.MIN_VALUE;
        Object E = C4181ft.E(this.R, this);
        return E == EnumC7579tT.N ? E : new C9011zC(E);
    }
}
