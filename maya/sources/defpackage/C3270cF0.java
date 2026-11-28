package defpackage;

import java.util.Comparator;

/* renamed from: cF0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3270cF0 implements Comparator {
    public final /* synthetic */ int a;
    public final /* synthetic */ InterfaceC4273gF0 b;

    public /* synthetic */ C3270cF0(InterfaceC4273gF0 interfaceC4273gF0, int i) {
        this.a = i;
        this.b = interfaceC4273gF0;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                Object key = ((InterfaceC4775iF0) obj).getKey();
                InterfaceC4273gF0 interfaceC4273gF0 = this.b;
                return AbstractC6467p03.b(Integer.valueOf(interfaceC4273gF0.a(key)), Integer.valueOf(interfaceC4273gF0.a(((InterfaceC4775iF0) obj2).getKey())));
            case 1:
                Object key2 = ((InterfaceC4775iF0) obj).getKey();
                InterfaceC4273gF0 interfaceC4273gF02 = this.b;
                return AbstractC6467p03.b(Integer.valueOf(interfaceC4273gF02.a(key2)), Integer.valueOf(interfaceC4273gF02.a(((InterfaceC4775iF0) obj2).getKey())));
            case 2:
                Object key3 = ((InterfaceC4775iF0) obj2).getKey();
                InterfaceC4273gF0 interfaceC4273gF03 = this.b;
                return AbstractC6467p03.b(Integer.valueOf(interfaceC4273gF03.a(key3)), Integer.valueOf(interfaceC4273gF03.a(((InterfaceC4775iF0) obj).getKey())));
            default:
                Object key4 = ((InterfaceC4775iF0) obj2).getKey();
                InterfaceC4273gF0 interfaceC4273gF04 = this.b;
                return AbstractC6467p03.b(Integer.valueOf(interfaceC4273gF04.a(key4)), Integer.valueOf(interfaceC4273gF04.a(((InterfaceC4775iF0) obj).getKey())));
        }
    }
}
