package defpackage;

/* renamed from: at1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2930at1 extends C4183ft1 {
    public C3181bt1 T;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [dt1] */
    @Override // defpackage.C4183ft1, defpackage.InterfaceC5936mt1
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final C3181bt1 build() {
        C6421op2 c6421op2 = this.P;
        C3181bt1 c3181bt1 = this.T;
        C6421op2 c6421op22 = c3181bt1.N;
        C3181bt1 c3181bt12 = c3181bt1;
        if (c6421op2 != c6421op22) {
            this.O = new C2366Wt0(5);
            c3181bt12 = new C3681dt1(this.P, this.S);
        }
        this.T = c3181bt12;
        return c3181bt12;
    }

    @Override // defpackage.C4183ft1, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof PD1) {
            return super.containsKey((PD1) obj);
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof InterfaceC6687pt2) {
            return super.containsValue((InterfaceC6687pt2) obj);
        }
        return false;
    }

    @Override // defpackage.C4183ft1, java.util.AbstractMap, java.util.Map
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

    @Override // defpackage.C4183ft1, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object remove(Object obj) {
        if (obj instanceof PD1) {
            return (InterfaceC6687pt2) super.remove((PD1) obj);
        }
        return null;
    }
}
