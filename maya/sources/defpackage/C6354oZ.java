package defpackage;

import java.util.Iterator;

/* renamed from: oZ, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6354oZ implements InterfaceC4146fk0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Iterable b;

    public /* synthetic */ C6354oZ(Iterable iterable, int i) {
        this.a = i;
        this.b = iterable;
    }

    @Override // defpackage.InterfaceC4146fk0
    public final Object a(Object obj) {
        switch (this.a) {
            case 0:
                return (String) obj;
            case 1:
                return ((C70) obj).b.a;
            case 2:
                return ((C7571tR) obj).n;
            case 3:
                String str = ((C2400Xb2) obj).d;
                return str.length() == 0 ? "other" : str;
            default:
                return Long.valueOf(((C4435gt2) obj).b);
        }
    }

    @Override // defpackage.InterfaceC4146fk0
    public final Iterator b() {
        switch (this.a) {
            case 0:
                return this.b.iterator();
            case 1:
                return this.b.iterator();
            case 2:
                return this.b.iterator();
            case 3:
                return this.b.iterator();
            default:
                return this.b.iterator();
        }
    }
}
