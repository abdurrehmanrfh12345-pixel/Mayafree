package defpackage;

/* renamed from: Ot, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1533Ot implements InterfaceC1151Lb0 {
    public final /* synthetic */ int N;
    public final /* synthetic */ C6986r52 O;

    public /* synthetic */ C1533Ot(C6986r52 c6986r52, int i) {
        this.N = i;
        this.O = c6986r52;
    }

    @Override // defpackage.InterfaceC1151Lb0
    public final Object n(Object obj, CS cs) {
        switch (this.N) {
            case 0:
                InterfaceC1139Ky0 interfaceC1139Ky0 = (InterfaceC1139Ky0) obj;
                boolean z = interfaceC1139Ky0 instanceof C2138Uo0;
                C6986r52 c6986r52 = this.O;
                if (z) {
                    c6986r52.add(interfaceC1139Ky0);
                } else if (interfaceC1139Ky0 instanceof C2242Vo0) {
                    c6986r52.remove(((C2242Vo0) interfaceC1139Ky0).a);
                } else if (interfaceC1139Ky0 instanceof C0115Bc0) {
                    c6986r52.add(interfaceC1139Ky0);
                } else if (interfaceC1139Ky0 instanceof C0219Cc0) {
                    c6986r52.remove(((C0219Cc0) interfaceC1139Ky0).a);
                } else if (interfaceC1139Ky0 instanceof SB1) {
                    c6986r52.add(interfaceC1139Ky0);
                } else if (interfaceC1139Ky0 instanceof TB1) {
                    c6986r52.remove(((TB1) interfaceC1139Ky0).a);
                } else if (interfaceC1139Ky0 instanceof RB1) {
                    c6986r52.remove(((RB1) interfaceC1139Ky0).a);
                }
                return C0589Fq2.a;
            case 1:
                InterfaceC1139Ky0 interfaceC1139Ky02 = (InterfaceC1139Ky0) obj;
                boolean z2 = interfaceC1139Ky02 instanceof C2138Uo0;
                C6986r52 c6986r522 = this.O;
                if (z2) {
                    c6986r522.add(interfaceC1139Ky02);
                } else if (interfaceC1139Ky02 instanceof C2242Vo0) {
                    c6986r522.remove(((C2242Vo0) interfaceC1139Ky02).a);
                } else if (interfaceC1139Ky02 instanceof C0115Bc0) {
                    c6986r522.add(interfaceC1139Ky02);
                } else if (interfaceC1139Ky02 instanceof C0219Cc0) {
                    c6986r522.remove(((C0219Cc0) interfaceC1139Ky02).a);
                } else if (interfaceC1139Ky02 instanceof SB1) {
                    c6986r522.add(interfaceC1139Ky02);
                } else if (interfaceC1139Ky02 instanceof TB1) {
                    c6986r522.remove(((TB1) interfaceC1139Ky02).a);
                } else if (interfaceC1139Ky02 instanceof RB1) {
                    c6986r522.remove(((RB1) interfaceC1139Ky02).a);
                } else if (interfaceC1139Ky02 instanceof I00) {
                    c6986r522.add(interfaceC1139Ky02);
                } else if (interfaceC1139Ky02 instanceof J00) {
                    c6986r522.remove(((J00) interfaceC1139Ky02).a);
                } else if (interfaceC1139Ky02 instanceof H00) {
                    c6986r522.remove(((H00) interfaceC1139Ky02).a);
                }
                return C0589Fq2.a;
            default:
                InterfaceC1139Ky0 interfaceC1139Ky03 = (InterfaceC1139Ky0) obj;
                boolean z3 = interfaceC1139Ky03 instanceof SB1;
                C6986r52 c6986r523 = this.O;
                if (z3) {
                    c6986r523.add(interfaceC1139Ky03);
                } else if (interfaceC1139Ky03 instanceof TB1) {
                    c6986r523.remove(((TB1) interfaceC1139Ky03).a);
                } else if (interfaceC1139Ky03 instanceof RB1) {
                    c6986r523.remove(((RB1) interfaceC1139Ky03).a);
                } else if (interfaceC1139Ky03 instanceof I00) {
                    c6986r523.add(interfaceC1139Ky03);
                } else if (interfaceC1139Ky03 instanceof J00) {
                    c6986r523.remove(((J00) interfaceC1139Ky03).a);
                } else if (interfaceC1139Ky03 instanceof H00) {
                    c6986r523.remove(((H00) interfaceC1139Ky03).a);
                }
                return C0589Fq2.a;
        }
    }
}
