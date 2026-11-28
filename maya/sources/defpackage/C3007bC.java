package defpackage;

import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* renamed from: bC, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3007bC implements InterfaceC4146fk0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Iterable b;

    public /* synthetic */ C3007bC(int i, List list) {
        this.a = i;
        this.b = list;
    }

    @Override // defpackage.InterfaceC4146fk0
    public final Object a(Object obj) {
        switch (this.a) {
            case 0:
                return (EnumC3257cC) obj;
            case 1:
                return (String) obj;
            case 2:
                return ((C7571tR) obj).c.O;
            default:
                C2172Uw2 c2172Uw2 = C2172Uw2.a;
                return C2172Uw2.H((JSONObject) obj);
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
            default:
                return this.b.iterator();
        }
    }
}
