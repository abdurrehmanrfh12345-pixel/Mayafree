package defpackage;

/* renamed from: p61, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6490p61 implements InterfaceC1047Kb0 {
    public final /* synthetic */ int N;
    public final /* synthetic */ InterfaceC1047Kb0 O;
    public final /* synthetic */ Object P;

    public /* synthetic */ C6490p61(InterfaceC1047Kb0 interfaceC1047Kb0, Object obj, int i) {
        this.N = i;
        this.O = interfaceC1047Kb0;
        this.P = obj;
    }

    @Override // defpackage.InterfaceC1047Kb0
    public final Object a(InterfaceC1151Lb0 interfaceC1151Lb0, CS cs) {
        switch (this.N) {
            case 0:
                Object a = this.O.a(new C3112bc0(interfaceC1151Lb0, (E61) this.P, 3), cs);
                return a == EnumC7579tT.N ? a : C0589Fq2.a;
            case 1:
                Object a2 = this.O.a(new C3112bc0(interfaceC1151Lb0, (C0204By1) this.P, 5), cs);
                return a2 == EnumC7579tT.N ? a2 : C0589Fq2.a;
            default:
                Object a3 = this.O.a(new C3112bc0(interfaceC1151Lb0, (IW1) this.P, 9), cs);
                return a3 == EnumC7579tT.N ? a3 : C0589Fq2.a;
        }
    }
}
