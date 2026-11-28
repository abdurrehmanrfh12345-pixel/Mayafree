package defpackage;

/* renamed from: dt1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C3681dt1 extends AbstractC4210g0 implements InterfaceC6186nt1 {
    public static final C3681dt1 P = new C3681dt1(C6421op2.e, 0);
    public final C6421op2 N;
    public final int O;

    public C3681dt1(C6421op2 c6421op2, int i) {
        this.N = c6421op2;
        this.O = i;
    }

    @Override // defpackage.InterfaceC6186nt1
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public C4183ft1 g() {
        return new C4183ft1(this);
    }

    public final C3681dt1 b(Object obj, C4289gJ0 c4289gJ0) {
        C8155vm u = this.N.u(obj, obj != null ? obj.hashCode() : 0, 0, c4289gJ0);
        return u == null ? this : new C3681dt1((C6421op2) u.b, this.O + u.a);
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return this.N.d(obj, obj != null ? obj.hashCode() : 0, 0);
    }

    @Override // java.util.Map
    public Object get(Object obj) {
        return this.N.g(obj, obj != null ? obj.hashCode() : 0, 0);
    }
}
