package defpackage;

import java.util.ListIterator;

/* renamed from: Wi1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2323Wi1 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C3642dj1 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2323Wi1(C3642dj1 c3642dj1, int i) {
        super(1);
        this.O = i;
        this.P = c3642dj1;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        Object obj2;
        Object obj3;
        switch (this.O) {
            case 0:
                C3642dj1 c3642dj1 = this.P;
                C3886ei c3886ei = c3642dj1.b;
                ListIterator listIterator = c3886ei.listIterator(c3886ei.size());
                while (true) {
                    if (listIterator.hasPrevious()) {
                        obj2 = listIterator.previous();
                        if (((AbstractC2219Vi1) obj2).a) {
                        }
                    } else {
                        obj2 = null;
                    }
                }
                AbstractC2219Vi1 abstractC2219Vi1 = (AbstractC2219Vi1) obj2;
                if (c3642dj1.c != null) {
                    c3642dj1.c();
                }
                c3642dj1.c = abstractC2219Vi1;
                return C0589Fq2.a;
            default:
                C3642dj1 c3642dj12 = this.P;
                if (c3642dj12.c == null) {
                    C3886ei c3886ei2 = c3642dj12.b;
                    ListIterator listIterator2 = c3886ei2.listIterator(c3886ei2.size());
                    while (true) {
                        if (listIterator2.hasPrevious()) {
                            obj3 = listIterator2.previous();
                            if (((AbstractC2219Vi1) obj3).a) {
                            }
                        } else {
                            obj3 = null;
                        }
                    }
                }
                return C0589Fq2.a;
        }
    }
}
