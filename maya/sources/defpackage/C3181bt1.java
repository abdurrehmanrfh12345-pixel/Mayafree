package defpackage;

/* renamed from: bt1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3181bt1 extends C3681dt1 implements InterfaceC3431ct1 {
    public static final C3181bt1 Q = new C3681dt1(C6421op2.e, 0);

    /* JADX WARN: Type inference failed for: r0v0, types: [ft1, at1] */
    @Override // defpackage.C3681dt1
    /* renamed from: a */
    public final C4183ft1 g() {
        ?? c4183ft1 = new C4183ft1(this);
        c4183ft1.T = this;
        return c4183ft1;
    }

    @Override // defpackage.C3681dt1, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof PD1) {
            return super.containsKey((PD1) obj);
        }
        return false;
    }

    @Override // defpackage.AbstractC4210g0, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof InterfaceC6687pt2) {
            return super.containsValue((InterfaceC6687pt2) obj);
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [ft1, mt1, at1] */
    @Override // defpackage.C3681dt1, defpackage.InterfaceC6186nt1
    public final InterfaceC5936mt1 g() {
        ?? c4183ft1 = new C4183ft1(this);
        c4183ft1.T = this;
        return c4183ft1;
    }

    @Override // defpackage.C3681dt1, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        if (obj instanceof PD1) {
            return (InterfaceC6687pt2) super.get((PD1) obj);
        }
        return null;
    }

    @Override // java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof PD1) ? obj2 : (InterfaceC6687pt2) super.getOrDefault((PD1) obj, (InterfaceC6687pt2) obj2);
    }
}
